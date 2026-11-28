package com.apple.android.music.library.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryStateInterpretor {

    /* JADX INFO: compiled from: MusicApp */
    public static class State {
        boolean isAddMusicMode;
        boolean isDownloadMode;
        boolean isLibraryPinsEditMode;
        boolean isLibrarySectionEditMode;

        public State() {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean isAddMusicMode() {
                r0 = this;
                boolean r0 = r0.isAddMusicMode
                return r0
        }

        public boolean isDownloadMode() {
                r0 = this;
                boolean r0 = r0.isDownloadMode
                return r0
        }

        public boolean isLibraryPinsEditMode() {
                r0 = this;
                boolean r0 = r0.isLibraryPinsEditMode
                return r0
        }

        public boolean isLibrarySectionEditMode() {
                r0 = this;
                boolean r0 = r0.isLibrarySectionEditMode
                return r0
        }

        public void setAddMusicMode(boolean r1) {
                r0 = this;
                r0.isAddMusicMode = r1
                return
        }

        public void setDownloadMode(boolean r1) {
                r0 = this;
                r0.isDownloadMode = r1
                return
        }

        public void setLibraryPinsEditMode(boolean r1) {
                r0 = this;
                r0.isLibraryPinsEditMode = r1
                return
        }

        public void setLibrarySectionEditMode(boolean r1) {
                r0 = this;
                r0.isLibrarySectionEditMode = r1
                return
        }
    }

    public LibraryStateInterpretor() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.apple.android.music.library.model.LibraryStateInterpretor.State generateState(com.apple.android.music.library.model.LibraryState r3) {
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = new com.apple.android.music.library.model.LibraryStateInterpretor$State
            r0.<init>()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r2 = 1
            if (r3 != r1) goto Ld
            r0.isLibrarySectionEditMode = r2
            return r0
        Ld:
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            if (r3 != r1) goto L14
            r0.isLibraryPinsEditMode = r2
            return r0
        L14:
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r3 != r1) goto L1d
            r0.isAddMusicMode = r2
            r0.isDownloadMode = r2
            return r0
        L1d:
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            if (r3 != r1) goto L24
            r0.isAddMusicMode = r2
            return r0
        L24:
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r3 != r1) goto L2a
            r0.isDownloadMode = r2
        L2a:
            return r0
    }

    public static com.apple.android.music.library.model.LibraryState interpretState(com.apple.android.music.library.model.LibraryStateInterpretor.State r2) {
            boolean r0 = r2.isDownloadMode
            boolean r1 = r2.isAddMusicMode
            boolean r2 = r2.isLibrarySectionEditMode
            com.apple.android.music.library.model.LibraryState r2 = interpretState(r0, r1, r2)
            return r2
    }

    public static com.apple.android.music.library.model.LibraryState interpretState(boolean r0, boolean r1, boolean r2) {
            if (r2 == 0) goto L5
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            return r0
        L5:
            if (r1 == 0) goto Lf
            if (r0 == 0) goto Lc
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            return r0
        Lc:
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            return r0
        Lf:
            if (r0 == 0) goto L14
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            return r0
        L14:
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
            return r0
    }
}
