package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5¨\u00066"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Type;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "ALBUMS", "LIBRARY_ALBUM", "ARTISTS", "PLAYLISTS", "LIBRARY_PLAYLISTS", "SONGS", "LIBRARY_SONGS", "MUSIC_VIDEOS", "CURATORS", "APPLE_CURATORS", "GENRES", "STATIONS", "PERSONAL_RECOMMENDATIONS", "EDITORIAL_ITEMS", "UPLOADED_VIDEOS", "MOVIES", "SOCIAL_PROFILES", "TVSHOWS", "TVEPISODE", "TV_SEASONS", "RECORD_LABEL", "MARKETING_ITEMS", "WORKS", "OFFLINE_ENTITY", "COLLABORATORS", "REACTIONS", "ROLE_CATEGORIES", "PLAYLIST_COLLABORATIONS", "MUSIC_SUMMARIES", "GENERATIVE_MIX_SUGGESTIONS", "MULTI_ROOMS", "ARTIST_PERIOD_SUMMARIES", "PLAYLIST_PERIOD_SUMMARIES", "SONG_PERIOD_SUMMARIES", "MONTHLY_SONG_PERIOD_SUMMARIES", "STATION_PERIOD_SUMMARIES", "ALBUM_PERIOD_SUMMARIES", "GENRE_PERIOD_SUMMARIES", "MUSIC_SUMMARIES_MILESTONES", "CONCERTS", "VENUES", "CANVAS_SHELVES_HEADER", "CANVAS_SHELVES_GROUP", "CANVAS_SHELVES_COLLECTION", "CANVAS_SHELVES_TEXT", "CANVAS_SHELVES_CLIENT_MARKER", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum Type extends java.lang.Enum<com.apple.android.music.mediaapi.models.Type> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.models.Type[] $VALUES = null;
    public static final com.apple.android.music.mediaapi.models.Type ALBUMS = null;
    public static final com.apple.android.music.mediaapi.models.Type ALBUM_PERIOD_SUMMARIES = null;
    public static final com.apple.android.music.mediaapi.models.Type APPLE_CURATORS = null;
    public static final com.apple.android.music.mediaapi.models.Type ARTISTS = null;
    public static final com.apple.android.music.mediaapi.models.Type ARTIST_PERIOD_SUMMARIES = null;
    public static final com.apple.android.music.mediaapi.models.Type CANVAS_SHELVES_CLIENT_MARKER = null;
    public static final com.apple.android.music.mediaapi.models.Type CANVAS_SHELVES_COLLECTION = null;
    public static final com.apple.android.music.mediaapi.models.Type CANVAS_SHELVES_GROUP = null;
    public static final com.apple.android.music.mediaapi.models.Type CANVAS_SHELVES_HEADER = null;
    public static final com.apple.android.music.mediaapi.models.Type CANVAS_SHELVES_TEXT = null;
    public static final com.apple.android.music.mediaapi.models.Type COLLABORATORS = null;
    public static final com.apple.android.music.mediaapi.models.Type CONCERTS = null;
    public static final com.apple.android.music.mediaapi.models.Type CURATORS = null;
    public static final com.apple.android.music.mediaapi.models.Type EDITORIAL_ITEMS = null;
    public static final com.apple.android.music.mediaapi.models.Type GENERATIVE_MIX_SUGGESTIONS = null;
    public static final com.apple.android.music.mediaapi.models.Type GENRES = null;
    public static final com.apple.android.music.mediaapi.models.Type GENRE_PERIOD_SUMMARIES = null;
    public static final com.apple.android.music.mediaapi.models.Type LIBRARY_ALBUM = null;
    public static final com.apple.android.music.mediaapi.models.Type LIBRARY_PLAYLISTS = null;
    public static final com.apple.android.music.mediaapi.models.Type LIBRARY_SONGS = null;
    public static final com.apple.android.music.mediaapi.models.Type MARKETING_ITEMS = null;
    public static final com.apple.android.music.mediaapi.models.Type MONTHLY_SONG_PERIOD_SUMMARIES = null;
    public static final com.apple.android.music.mediaapi.models.Type MOVIES = null;
    public static final com.apple.android.music.mediaapi.models.Type MULTI_ROOMS = null;
    public static final com.apple.android.music.mediaapi.models.Type MUSIC_SUMMARIES = null;
    public static final com.apple.android.music.mediaapi.models.Type MUSIC_SUMMARIES_MILESTONES = null;
    public static final com.apple.android.music.mediaapi.models.Type MUSIC_VIDEOS = null;
    public static final com.apple.android.music.mediaapi.models.Type OFFLINE_ENTITY = null;
    public static final com.apple.android.music.mediaapi.models.Type PERSONAL_RECOMMENDATIONS = null;
    public static final com.apple.android.music.mediaapi.models.Type PLAYLISTS = null;
    public static final com.apple.android.music.mediaapi.models.Type PLAYLIST_COLLABORATIONS = null;
    public static final com.apple.android.music.mediaapi.models.Type PLAYLIST_PERIOD_SUMMARIES = null;
    public static final com.apple.android.music.mediaapi.models.Type REACTIONS = null;
    public static final com.apple.android.music.mediaapi.models.Type RECORD_LABEL = null;
    public static final com.apple.android.music.mediaapi.models.Type ROLE_CATEGORIES = null;
    public static final com.apple.android.music.mediaapi.models.Type SOCIAL_PROFILES = null;
    public static final com.apple.android.music.mediaapi.models.Type SONGS = null;
    public static final com.apple.android.music.mediaapi.models.Type SONG_PERIOD_SUMMARIES = null;
    public static final com.apple.android.music.mediaapi.models.Type STATIONS = null;
    public static final com.apple.android.music.mediaapi.models.Type STATION_PERIOD_SUMMARIES = null;
    public static final com.apple.android.music.mediaapi.models.Type TVEPISODE = null;
    public static final com.apple.android.music.mediaapi.models.Type TVSHOWS = null;
    public static final com.apple.android.music.mediaapi.models.Type TV_SEASONS = null;
    public static final com.apple.android.music.mediaapi.models.Type UPLOADED_VIDEOS = null;
    public static final com.apple.android.music.mediaapi.models.Type VENUES = null;
    public static final com.apple.android.music.mediaapi.models.Type WORKS = null;
    private final java.lang.String type;

    private static final /* synthetic */ com.apple.android.music.mediaapi.models.Type[] $values() {
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            com.apple.android.music.mediaapi.models.Type r5 = com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS
            com.apple.android.music.mediaapi.models.Type r6 = com.apple.android.music.mediaapi.models.Type.SONGS
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.LIBRARY_SONGS
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.CURATORS
            com.apple.android.music.mediaapi.models.Type r10 = com.apple.android.music.mediaapi.models.Type.APPLE_CURATORS
            com.apple.android.music.mediaapi.models.Type r11 = com.apple.android.music.mediaapi.models.Type.GENRES
            com.apple.android.music.mediaapi.models.Type r12 = com.apple.android.music.mediaapi.models.Type.STATIONS
            com.apple.android.music.mediaapi.models.Type r13 = com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS
            com.apple.android.music.mediaapi.models.Type r14 = com.apple.android.music.mediaapi.models.Type.EDITORIAL_ITEMS
            com.apple.android.music.mediaapi.models.Type r15 = com.apple.android.music.mediaapi.models.Type.UPLOADED_VIDEOS
            com.apple.android.music.mediaapi.models.Type r16 = com.apple.android.music.mediaapi.models.Type.MOVIES
            com.apple.android.music.mediaapi.models.Type r17 = com.apple.android.music.mediaapi.models.Type.SOCIAL_PROFILES
            com.apple.android.music.mediaapi.models.Type r18 = com.apple.android.music.mediaapi.models.Type.TVSHOWS
            com.apple.android.music.mediaapi.models.Type r19 = com.apple.android.music.mediaapi.models.Type.TVEPISODE
            com.apple.android.music.mediaapi.models.Type r20 = com.apple.android.music.mediaapi.models.Type.TV_SEASONS
            com.apple.android.music.mediaapi.models.Type r21 = com.apple.android.music.mediaapi.models.Type.RECORD_LABEL
            com.apple.android.music.mediaapi.models.Type r22 = com.apple.android.music.mediaapi.models.Type.MARKETING_ITEMS
            com.apple.android.music.mediaapi.models.Type r23 = com.apple.android.music.mediaapi.models.Type.WORKS
            com.apple.android.music.mediaapi.models.Type r24 = com.apple.android.music.mediaapi.models.Type.OFFLINE_ENTITY
            com.apple.android.music.mediaapi.models.Type r25 = com.apple.android.music.mediaapi.models.Type.COLLABORATORS
            com.apple.android.music.mediaapi.models.Type r26 = com.apple.android.music.mediaapi.models.Type.REACTIONS
            com.apple.android.music.mediaapi.models.Type r27 = com.apple.android.music.mediaapi.models.Type.ROLE_CATEGORIES
            com.apple.android.music.mediaapi.models.Type r28 = com.apple.android.music.mediaapi.models.Type.PLAYLIST_COLLABORATIONS
            com.apple.android.music.mediaapi.models.Type r29 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES
            com.apple.android.music.mediaapi.models.Type r30 = com.apple.android.music.mediaapi.models.Type.GENERATIVE_MIX_SUGGESTIONS
            com.apple.android.music.mediaapi.models.Type r31 = com.apple.android.music.mediaapi.models.Type.MULTI_ROOMS
            com.apple.android.music.mediaapi.models.Type r32 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
            com.apple.android.music.mediaapi.models.Type r33 = com.apple.android.music.mediaapi.models.Type.PLAYLIST_PERIOD_SUMMARIES
            com.apple.android.music.mediaapi.models.Type r34 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            com.apple.android.music.mediaapi.models.Type r35 = com.apple.android.music.mediaapi.models.Type.MONTHLY_SONG_PERIOD_SUMMARIES
            com.apple.android.music.mediaapi.models.Type r36 = com.apple.android.music.mediaapi.models.Type.STATION_PERIOD_SUMMARIES
            com.apple.android.music.mediaapi.models.Type r37 = com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES
            com.apple.android.music.mediaapi.models.Type r38 = com.apple.android.music.mediaapi.models.Type.GENRE_PERIOD_SUMMARIES
            com.apple.android.music.mediaapi.models.Type r39 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES
            com.apple.android.music.mediaapi.models.Type r40 = com.apple.android.music.mediaapi.models.Type.CONCERTS
            com.apple.android.music.mediaapi.models.Type r41 = com.apple.android.music.mediaapi.models.Type.VENUES
            com.apple.android.music.mediaapi.models.Type r42 = com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_HEADER
            com.apple.android.music.mediaapi.models.Type r43 = com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_GROUP
            com.apple.android.music.mediaapi.models.Type r44 = com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_COLLECTION
            com.apple.android.music.mediaapi.models.Type r45 = com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_TEXT
            com.apple.android.music.mediaapi.models.Type r46 = com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_CLIENT_MARKER
            com.apple.android.music.mediaapi.models.Type[] r0 = new com.apple.android.music.mediaapi.models.Type[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "albums"
            java.lang.String r2 = "ALBUMS"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.ALBUMS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "library-albums"
            java.lang.String r2 = "LIBRARY_ALBUM"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "artists"
            java.lang.String r2 = "ARTISTS"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.ARTISTS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "playlists"
            java.lang.String r2 = "PLAYLISTS"
            r3 = 3
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.PLAYLISTS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "library-playlists"
            java.lang.String r2 = "LIBRARY_PLAYLISTS"
            r3 = 4
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "songs"
            java.lang.String r2 = "SONGS"
            r3 = 5
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.SONGS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "library-songs"
            java.lang.String r2 = "LIBRARY_SONGS"
            r3 = 6
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.LIBRARY_SONGS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "music-videos"
            java.lang.String r2 = "MUSIC_VIDEOS"
            r3 = 7
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "curators"
            java.lang.String r2 = "CURATORS"
            r3 = 8
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.CURATORS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "apple-curators"
            java.lang.String r2 = "APPLE_CURATORS"
            r3 = 9
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.APPLE_CURATORS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "genres"
            java.lang.String r2 = "GENRES"
            r3 = 10
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.GENRES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "stations"
            java.lang.String r2 = "STATIONS"
            r3 = 11
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.STATIONS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "personal-recommendation"
            java.lang.String r2 = "PERSONAL_RECOMMENDATIONS"
            r3 = 12
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "editorial-items"
            java.lang.String r2 = "EDITORIAL_ITEMS"
            r3 = 13
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.EDITORIAL_ITEMS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "uploaded-videos"
            java.lang.String r2 = "UPLOADED_VIDEOS"
            r3 = 14
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.UPLOADED_VIDEOS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "music-movies"
            java.lang.String r2 = "MOVIES"
            r3 = 15
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.MOVIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "social-profiles"
            java.lang.String r2 = "SOCIAL_PROFILES"
            r3 = 16
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.SOCIAL_PROFILES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "tv-show"
            java.lang.String r2 = "TVSHOWS"
            r3 = 17
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.TVSHOWS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "tv-episodes"
            java.lang.String r2 = "TVEPISODE"
            r3 = 18
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.TVEPISODE = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "tv-seasons"
            java.lang.String r2 = "TV_SEASONS"
            r3 = 19
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.TV_SEASONS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "record-labels"
            java.lang.String r2 = "RECORD_LABEL"
            r3 = 20
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.RECORD_LABEL = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "marketing-items"
            java.lang.String r2 = "MARKETING_ITEMS"
            r3 = 21
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.MARKETING_ITEMS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "works"
            java.lang.String r2 = "WORKS"
            r3 = 22
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.WORKS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "offline_entity"
            java.lang.String r2 = "OFFLINE_ENTITY"
            r3 = 23
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.OFFLINE_ENTITY = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "collaborators"
            java.lang.String r2 = "COLLABORATORS"
            r3 = 24
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.COLLABORATORS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "reactions"
            java.lang.String r2 = "REACTIONS"
            r3 = 25
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.REACTIONS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "role-categories"
            java.lang.String r2 = "ROLE_CATEGORIES"
            r3 = 26
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.ROLE_CATEGORIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "playlist-collaborations"
            java.lang.String r2 = "PLAYLIST_COLLABORATIONS"
            r3 = 27
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.PLAYLIST_COLLABORATIONS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "music-summaries"
            java.lang.String r2 = "MUSIC_SUMMARIES"
            r3 = 28
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "generative-mix-suggestions"
            java.lang.String r2 = "GENERATIVE_MIX_SUGGESTIONS"
            r3 = 29
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.GENERATIVE_MIX_SUGGESTIONS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "multirooms"
            java.lang.String r2 = "MULTI_ROOMS"
            r3 = 30
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.MULTI_ROOMS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "artist-period-summaries"
            java.lang.String r2 = "ARTIST_PERIOD_SUMMARIES"
            r3 = 31
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "playlist-period-summaries"
            java.lang.String r2 = "PLAYLIST_PERIOD_SUMMARIES"
            r3 = 32
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.PLAYLIST_PERIOD_SUMMARIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "song-period-summaries"
            java.lang.String r2 = "SONG_PERIOD_SUMMARIES"
            r3 = 33
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "monthly-song-period-summaries"
            java.lang.String r2 = "MONTHLY_SONG_PERIOD_SUMMARIES"
            r3 = 34
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.MONTHLY_SONG_PERIOD_SUMMARIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "station-period-summaries"
            java.lang.String r2 = "STATION_PERIOD_SUMMARIES"
            r3 = 35
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.STATION_PERIOD_SUMMARIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "album-period-summaries"
            java.lang.String r2 = "ALBUM_PERIOD_SUMMARIES"
            r3 = 36
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "genre-period-summaries"
            java.lang.String r2 = "GENRE_PERIOD_SUMMARIES"
            r3 = 37
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.GENRE_PERIOD_SUMMARIES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "music-summaries-milestones"
            java.lang.String r2 = "MUSIC_SUMMARIES_MILESTONES"
            r3 = 38
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "concerts"
            java.lang.String r2 = "CONCERTS"
            r3 = 39
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.CONCERTS = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "venues"
            java.lang.String r2 = "VENUES"
            r3 = 40
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.VENUES = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "canvas-shelves-header"
            java.lang.String r2 = "CANVAS_SHELVES_HEADER"
            r3 = 41
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_HEADER = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "canvas-shelves-group"
            java.lang.String r2 = "CANVAS_SHELVES_GROUP"
            r3 = 42
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_GROUP = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "canvas-shelves-collection"
            java.lang.String r2 = "CANVAS_SHELVES_COLLECTION"
            r3 = 43
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_COLLECTION = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "canvas-shelves-text"
            java.lang.String r2 = "CANVAS_SHELVES_TEXT"
            r3 = 44
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_TEXT = r0
            com.apple.android.music.mediaapi.models.Type r0 = new com.apple.android.music.mediaapi.models.Type
            java.lang.String r1 = "canvas-shelves-client-marker"
            java.lang.String r2 = "CANVAS_SHELVES_CLIENT_MARKER"
            r3 = 45
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.Type.CANVAS_SHELVES_CLIENT_MARKER = r0
            com.apple.android.music.mediaapi.models.Type[] r0 = $values()
            com.apple.android.music.mediaapi.models.Type.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.models.Type.$ENTRIES = r0
            return
    }

    private Type(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.type = r3
            return
    }

    public static p169hi.a<com.apple.android.music.mediaapi.models.Type> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.models.Type.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.models.Type valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.models.Type> r0 = com.apple.android.music.mediaapi.models.Type.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.models.Type r1 = (com.apple.android.music.mediaapi.models.Type) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.models.Type[] values() {
            com.apple.android.music.mediaapi.models.Type[] r0 = com.apple.android.music.mediaapi.models.Type.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.models.Type[] r0 = (com.apple.android.music.mediaapi.models.Type[]) r0
            return r0
    }

    public final java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }
}
