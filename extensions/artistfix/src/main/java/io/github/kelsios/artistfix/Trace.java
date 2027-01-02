package io.github.kelsios.artistfix;

import android.util.Log;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * The log. The details are off unless the user turns them on, and then the long parts are not even put together.
 * Problems are always logged, but there are hardly any. Everything goes to Android's log and to a file of its own.
 */
final class Trace {

    private static final String TAG = "TidalArtistFix";

    private static volatile LogFile file;

    private Trace() {
    }

    /** @param dir for the file. Not the one for the results, which tells whether there are any yet. */
    static void init(File dir) {
        file = new LogFile(dir, LogFile.MOST_BYTES);
    }

    /** To be asked before anything that takes more than a few words. */
    static boolean isOn() {
        return Prefs.isOn(Prefs.LOG);
    }

    static void i(String message) {
        if (isOn()) {
            always(message);
        }
    }

    /** For the little that is worth knowing even without the details. */
    static void always(String message) {
        Log.i(TAG, message);
        keep('I', message);
    }

    static void w(String problem) {
        Log.w(TAG, problem);
        keep('W', problem);
    }

    static void w(String problem, Throwable cause) {
        Log.w(TAG, problem, cause);
        keep('W', problem + "\n" + textOf(cause));
    }

    private static void keep(char level, String message) {
        LogFile to = file;
        if (to != null) {
            to.add(System.currentTimeMillis(), Thread.currentThread().getId() + " " + level + " " + message);
        }
    }

    private static String textOf(Throwable cause) {
        StringWriter out = new StringWriter();
        cause.printStackTrace(new PrintWriter(out, true));
        return out.toString().trim();
    }

    /** Writes what there is to a stream. */
    static void save(OutputStream out) throws IOException {
        LogFile from = file;
        if (from != null) {
            from.copyTo(out);
        }
    }

    static long bytes() {
        LogFile from = file;
        return from == null ? 0L : from.bytes();
    }

    static void clear() {
        LogFile from = file;
        if (from != null) {
            from.clear();
        }
    }
}
