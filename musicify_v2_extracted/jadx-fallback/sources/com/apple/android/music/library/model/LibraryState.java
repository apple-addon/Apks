package com.apple.android.music.library.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum LibraryState extends java.lang.Enum<com.apple.android.music.library.model.LibraryState> {
    private static final /* synthetic */ com.apple.android.music.library.model.LibraryState[] $VALUES = null;
    public static final com.apple.android.music.library.model.LibraryState ADD_MUSIC_TO_PLAYLIST = null;
    public static final com.apple.android.music.library.model.LibraryState ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC = null;
    public static final com.apple.android.music.library.model.LibraryState DOWNLOADED_MUSIC = null;
    public static final com.apple.android.music.library.model.LibraryState LIBRARY_EDIT_CATEGORIES = null;
    public static final com.apple.android.music.library.model.LibraryState LIBRARY_EDIT_PINS = null;
    public static final com.apple.android.music.library.model.LibraryState NORMAL = null;

    private static /* synthetic */ com.apple.android.music.library.model.LibraryState[] $values() {
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            com.apple.android.music.library.model.LibraryState[] r0 = new com.apple.android.music.library.model.LibraryState[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.android.music.library.model.LibraryState r0 = new com.apple.android.music.library.model.LibraryState
            java.lang.String r1 = "NORMAL"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.library.model.LibraryState.NORMAL = r0
            com.apple.android.music.library.model.LibraryState r0 = new com.apple.android.music.library.model.LibraryState
            java.lang.String r1 = "ADD_MUSIC_TO_PLAYLIST"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST = r0
            com.apple.android.music.library.model.LibraryState r0 = new com.apple.android.music.library.model.LibraryState
            java.lang.String r1 = "DOWNLOADED_MUSIC"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC = r0
            com.apple.android.music.library.model.LibraryState r0 = new com.apple.android.music.library.model.LibraryState
            java.lang.String r1 = "ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC = r0
            com.apple.android.music.library.model.LibraryState r0 = new com.apple.android.music.library.model.LibraryState
            java.lang.String r1 = "LIBRARY_EDIT_CATEGORIES"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES = r0
            com.apple.android.music.library.model.LibraryState r0 = new com.apple.android.music.library.model.LibraryState
            java.lang.String r1 = "LIBRARY_EDIT_PINS"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS = r0
            com.apple.android.music.library.model.LibraryState[] r0 = $values()
            com.apple.android.music.library.model.LibraryState.$VALUES = r0
            return
    }

    private LibraryState(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static com.apple.android.music.library.model.LibraryState valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.library.model.LibraryState> r0 = com.apple.android.music.library.model.LibraryState.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.library.model.LibraryState r1 = (com.apple.android.music.library.model.LibraryState) r1
            return r1
    }

    public static com.apple.android.music.library.model.LibraryState[] values() {
            com.apple.android.music.library.model.LibraryState[] r0 = com.apple.android.music.library.model.LibraryState.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.library.model.LibraryState[] r0 = (com.apple.android.music.library.model.LibraryState[]) r0
            return r0
    }
}
