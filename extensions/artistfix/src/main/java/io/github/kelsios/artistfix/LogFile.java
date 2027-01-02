package io.github.kelsios.artistfix;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * The last lines of the log, in two files that take turns. Android has a log as well, but all apps share it, and
 * on some phones the lines are gone by the time the user wants to save them. Pure Java.
 */
final class LogFile {

    /** Of each file. When one is full, the older one goes. */
    static final int MOST_BYTES = 512 * 1024;

    private final File dir;
    private final File file;
    private final File older;
    private final int mostBytes;
    private final SimpleDateFormat time = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.ROOT);
    /** Everything happens on this one, so nobody who logs has to wait for the storage. */
    private final ThreadPoolExecutor writer = new ThreadPoolExecutor(1, 1, 20, TimeUnit.SECONDS, new LinkedBlockingQueue<>(), r -> {
        Thread t = new Thread(r, "TidalArtistFix-Log");
        t.setDaemon(true);
        return t;
    });

    LogFile(File dir, int mostBytes) {
        this.dir = dir;
        this.mostBytes = mostBytes;
        file = new File(dir, "log.txt");
        older = new File(dir, "log-older.txt");
        writer.allowCoreThreadTimeOut(true);
    }

    void add(long atMs, String line) {
        writer.execute(() -> {
            byte[] bytes = (time.format(new Date(atMs)) + " " + line + "\n").getBytes(StandardCharsets.UTF_8);
            if (file.length() + bytes.length > mostBytes) {
                older.delete();
                if (!file.renameTo(older)) {
                    file.delete();
                }
            }
            dir.mkdirs();
            try (OutputStream out = new FileOutputStream(file, true)) {
                out.write(bytes);
            } catch (IOException full) {
                // Then this line is missing.
            }
        });
    }

    /** Writes everything there is so far to a stream, the oldest first. */
    void copyTo(OutputStream out) throws IOException {
        try {
            writer.submit(() -> {
                copy(older, out);
                copy(file, out);
                return null;
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException(e);
        } catch (ExecutionException e) {
            throw new IOException(e.getCause());
        }
    }

    long bytes() {
        return older.length() + file.length();
    }

    void clear() {
        writer.execute(() -> {
            older.delete();
            file.delete();
        });
    }

    private static void copy(File from, OutputStream out) throws IOException {
        if (!from.exists()) {
            return;
        }
        try (InputStream in = new FileInputStream(from)) {
            byte[] part = new byte[16 * 1024];
            for (int n = in.read(part); n >= 0; n = in.read(part)) {
                out.write(part, 0, n);
            }
        }
    }
}
