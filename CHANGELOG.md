# Changelog

## 1.1.2

- Fixed: *Save log* could save an empty log, because Android no longer had the lines. The log is now kept in a file of its own, 1 MB at most, and also survives a restart of the app. Its size is shown next to *Save log*, and *Delete everything* deletes it as well.
- Fixed: the list of artists you follow was only read once a day. It is now read again right after you follow or unfollow somebody, when the app starts, when you come back to it after an hour, and when you open the settings of Artist Fix. Artists you have just followed are checked right away, and the number in the settings counts up while you watch.
- Fixed: after *Delete everything*, it could take hours until the artists you follow were known again.

## 1.1.1

- Fixed: two different artists of the same name could be listed as one in the search if both have an album of the same title. Track count and date now tell them apart, and if that is not enough, both stay in the list. What earlier versions had noted for the search is looked up again.
- Fixed: the same mix-up on a page that several artists share, if the two albums also have the same length. Each album is now offered with the right artist.
- Fixed: if you chose an artist while the page was still being checked, the result of that check could replace your choice. It no longer counts, and the page is completed for what you chose. Artists for whom you have chosen something are checked once more after the update, in case this happened before.
- Fixed: if two profiles of the same name were checked at the same time, you could be asked which artist is meant although the other check had just found out.
- Fixed: a page did not refresh by itself if a check hid or added other releases than before, but just as many.
- Fixed: a profile that was empty once stayed hidden in the search for good. It is now looked at again after 30 days.

## 1.1.0

**New releases are noticed by themselves**

- When you open an artist, TIDAL is asked in the background whether there is anything new: on the artist's page, on other profiles of the same name, and on profiles that did not exist before. If there is, only then the artist is checked and the page is completed a moment later. For artists you follow, this happens once a day.
- A new album that TIDAL files under the wrong profile now shows up the same day. Until now that could take up to two weeks, or a month for artists without a correction.
- A new release that Apple does not have yet is shown, and looked at again once a day until it is clear whose it is.
- Fixed: something new on a profile where the artist had only been a guest was never found.

**Repeated checks are quicker**

- What Apple has said about a release is remembered for two months, so another check only looks up what is new. That takes less than half the calls to Apple, which are what everything waits for.

**Log**

- The detailed log is off now. Turn it on under *Settings → Artist Fix → If something goes wrong*. Problems are always logged.
- *Save log* writes it to a file, so you do not need a computer to report a problem.

**Smaller things**

- Fixed: songs by a namesake stayed on a page although their titles are in writing the artist never uses, if Apple listed them for both.
- The list of releases to choose from keeps its order.

## 1.0.0

The first version of its own. Until now this was part of a fork of MaterialTidal.

- **Works on its own.** One patch for the plain TIDAL app, or together with MaterialTidal and other patches.
- **Its own settings** in TIDAL under *Settings → Artist Fix*.
- **Export and import** of your choices and switches, to keep them or to take them to another phone.
- **Takes over** results and choices from the fork when the app first starts.
- Fixed: after a choice for one artist, the page of another artist of the same name could be handed over to the first one, although it clearly belongs to somebody else.
- Fixed: a few songs of a namesake stayed on the page when Apple has many releases of that namesake.
- Fixed: when the connection was lost during checks in the background, artists were stored as incomplete and had to be checked again.
