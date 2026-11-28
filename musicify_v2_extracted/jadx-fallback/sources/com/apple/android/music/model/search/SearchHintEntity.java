package com.apple.android.music.model.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum SearchHintEntity extends java.lang.Enum<com.apple.android.music.model.search.SearchHintEntity> {
    private static final /* synthetic */ com.apple.android.music.model.search.SearchHintEntity[] $VALUES = null;
    public static final com.apple.android.music.model.search.SearchHintEntity ALBUM = null;
    public static final com.apple.android.music.model.search.SearchHintEntity ARTIST = null;
    public static final com.apple.android.music.model.search.SearchHintEntity EPISODE = null;
    public static final com.apple.android.music.model.search.SearchHintEntity LYRICS = null;
    public static final com.apple.android.music.model.search.SearchHintEntity PEOPLE = null;
    public static final com.apple.android.music.model.search.SearchHintEntity PLAYLIST = null;
    public static final com.apple.android.music.model.search.SearchHintEntity SEARCH_GENRE = null;
    public static final com.apple.android.music.model.search.SearchHintEntity SONG = null;
    public static final com.apple.android.music.model.search.SearchHintEntity USER_PLAYLIST = null;
    private final java.lang.String hintKey;

    private static /* synthetic */ com.apple.android.music.model.search.SearchHintEntity[] $values() {
            com.apple.android.music.model.search.SearchHintEntity r0 = com.apple.android.music.model.search.SearchHintEntity.PEOPLE
            com.apple.android.music.model.search.SearchHintEntity r1 = com.apple.android.music.model.search.SearchHintEntity.USER_PLAYLIST
            com.apple.android.music.model.search.SearchHintEntity r2 = com.apple.android.music.model.search.SearchHintEntity.ARTIST
            com.apple.android.music.model.search.SearchHintEntity r3 = com.apple.android.music.model.search.SearchHintEntity.ALBUM
            com.apple.android.music.model.search.SearchHintEntity r4 = com.apple.android.music.model.search.SearchHintEntity.SONG
            com.apple.android.music.model.search.SearchHintEntity r5 = com.apple.android.music.model.search.SearchHintEntity.PLAYLIST
            com.apple.android.music.model.search.SearchHintEntity r6 = com.apple.android.music.model.search.SearchHintEntity.SEARCH_GENRE
            com.apple.android.music.model.search.SearchHintEntity r7 = com.apple.android.music.model.search.SearchHintEntity.EPISODE
            com.apple.android.music.model.search.SearchHintEntity r8 = com.apple.android.music.model.search.SearchHintEntity.LYRICS
            com.apple.android.music.model.search.SearchHintEntity[] r0 = new com.apple.android.music.model.search.SearchHintEntity[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            return r0
    }

    static {
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            r1 = 0
            java.lang.String r2 = "user"
            java.lang.String r3 = "PEOPLE"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.search.SearchHintEntity.PEOPLE = r0
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            r1 = 1
            java.lang.String r2 = "userPlaylist"
            java.lang.String r3 = "USER_PLAYLIST"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.search.SearchHintEntity.USER_PLAYLIST = r0
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            r1 = 2
            java.lang.String r2 = "musicalArtist"
            java.lang.String r3 = "ARTIST"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.search.SearchHintEntity.ARTIST = r0
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            r1 = 3
            java.lang.String r2 = "album"
            java.lang.String r3 = "ALBUM"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.search.SearchHintEntity.ALBUM = r0
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            java.lang.String r1 = "SONG"
            r2 = 4
            java.lang.String r3 = "song"
            r0.<init>(r1, r2, r3)
            com.apple.android.music.model.search.SearchHintEntity.SONG = r0
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            r1 = 5
            java.lang.String r2 = "musicPlaylist"
            java.lang.String r4 = "PLAYLIST"
            r0.<init>(r4, r1, r2)
            com.apple.android.music.model.search.SearchHintEntity.PLAYLIST = r0
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            r1 = 6
            java.lang.String r2 = "musicGenre"
            java.lang.String r4 = "SEARCH_GENRE"
            r0.<init>(r4, r1, r2)
            com.apple.android.music.model.search.SearchHintEntity.SEARCH_GENRE = r0
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            r1 = 7
            java.lang.String r2 = "tvEpisode"
            java.lang.String r4 = "EPISODE"
            r0.<init>(r4, r1, r2)
            com.apple.android.music.model.search.SearchHintEntity.EPISODE = r0
            com.apple.android.music.model.search.SearchHintEntity r0 = new com.apple.android.music.model.search.SearchHintEntity
            java.lang.String r1 = "LYRICS"
            r2 = 8
            r0.<init>(r1, r2, r3)
            com.apple.android.music.model.search.SearchHintEntity.LYRICS = r0
            com.apple.android.music.model.search.SearchHintEntity[] r0 = $values()
            com.apple.android.music.model.search.SearchHintEntity.$VALUES = r0
            return
    }

    private SearchHintEntity(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.hintKey = r3
            return
    }

    public static com.apple.android.music.model.search.SearchHintEntity valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.search.SearchHintEntity> r0 = com.apple.android.music.model.search.SearchHintEntity.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.search.SearchHintEntity r1 = (com.apple.android.music.model.search.SearchHintEntity) r1
            return r1
    }

    public static com.apple.android.music.model.search.SearchHintEntity[] values() {
            com.apple.android.music.model.search.SearchHintEntity[] r0 = com.apple.android.music.model.search.SearchHintEntity.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.search.SearchHintEntity[] r0 = (com.apple.android.music.model.search.SearchHintEntity[]) r0
            return r0
    }

    public java.lang.String getKey() {
            r0 = this;
            java.lang.String r0 = r0.hintKey
            return r0
    }
}
