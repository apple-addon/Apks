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

        public boolean isAddMusicMode() {
            return this.isAddMusicMode;
        }

        public boolean isDownloadMode() {
            return this.isDownloadMode;
        }

        public boolean isLibraryPinsEditMode() {
            return this.isLibraryPinsEditMode;
        }

        public boolean isLibrarySectionEditMode() {
            return this.isLibrarySectionEditMode;
        }

        public void setAddMusicMode(boolean z10) {
            this.isAddMusicMode = z10;
        }

        public void setDownloadMode(boolean z10) {
            this.isDownloadMode = z10;
        }

        public void setLibraryPinsEditMode(boolean z10) {
            this.isLibraryPinsEditMode = z10;
        }

        public void setLibrarySectionEditMode(boolean z10) {
            this.isLibrarySectionEditMode = z10;
        }
    }

    public static State generateState(LibraryState libraryState) {
        State state = new State();
        if (libraryState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            state.isLibrarySectionEditMode = true;
            return state;
        }
        if (libraryState == LibraryState.LIBRARY_EDIT_PINS) {
            state.isLibraryPinsEditMode = true;
            return state;
        }
        if (libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            state.isAddMusicMode = true;
            state.isDownloadMode = true;
            return state;
        }
        if (libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST) {
            state.isAddMusicMode = true;
            return state;
        }
        if (libraryState == LibraryState.DOWNLOADED_MUSIC) {
            state.isDownloadMode = true;
        }
        return state;
    }

    public static LibraryState interpretState(State state) {
        return interpretState(state.isDownloadMode, state.isAddMusicMode, state.isLibrarySectionEditMode);
    }

    public static LibraryState interpretState(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return LibraryState.LIBRARY_EDIT_CATEGORIES;
        }
        if (z11) {
            return z10 ? LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC : LibraryState.ADD_MUSIC_TO_PLAYLIST;
        }
        return z10 ? LibraryState.DOWNLOADED_MUSIC : LibraryState.NORMAL;
    }
}
