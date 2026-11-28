package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u0004\u0018\u00010\tJ\b\u0010\r\u001a\u0004\u0018\u00010\tJ\b\u0010\u000e\u001a\u0004\u0018\u00010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;", "", "searchResultsResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "<init>", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V", "getSearchResultsResponse", "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "getResponseOfType", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "type", "", "getSharedPlaylist", "getSharedTop", "getTop", "ResultDisplayDetails", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppSearchResultsResponse {
    public static final int $stable = 8;
    private final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse searchResultsResponse;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;", "", "", "tag", "Lz9/f;", "searchSectionType", "title", "", "hideInAddMusicMode", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lz9/f;Ljava/lang/String;Z)V", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "Lz9/f;", "getSearchSectionType", "()Lz9/f;", "getTitle", "Z", "getHideInAddMusicMode", "()Z", "Companion", "TOP", "ARTIST", "ALBUM", "SONG", "PLAYLIST", "RADIO_SHOW", "RADIO_EPISODE", "STATIONS", "MUSIC_VIDEOS", "CATEGORIES", "CURATOR", "VIDEO_EXTRAS", "RECORD_LABEL", "PROFILES", "TV_MOVIES", "COMPOSER", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ResultDisplayDetails extends java.lang.Enum<com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails[] $VALUES = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails ALBUM = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails ARTIST = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails CATEGORIES = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails COMPOSER = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails CURATOR = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.Companion Companion = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails MUSIC_VIDEOS = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails PLAYLIST = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails PROFILES = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails RADIO_EPISODE = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails RADIO_SHOW = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails RECORD_LABEL = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails SONG = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails STATIONS = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails TOP = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails TV_MOVIES = null;
        public static final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails VIDEO_EXTRAS = null;
        private final boolean hideInAddMusicMode;
        private final p515z9.f searchSectionType;
        private final java.lang.String tag;
        private final java.lang.String title;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0011\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails$Companion;", "", "<init>", "()V", "getResultDetailsByName", "Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;", "displayName", "", "getDefaultOrder", "", "()[Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final java.lang.String[] getDefaultOrder() {
                    r5 = this;
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails[] r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.values()
                    int r1 = r0.length
                    r2 = 0
                    r3 = r2
                Lc:
                    if (r3 >= r1) goto L1a
                    r4 = r0[r3]
                    java.lang.String r4 = r4.getTag()
                    r5.add(r4)
                    int r3 = r3 + 1
                    goto Lc
                L1a:
                    java.lang.String[] r0 = new java.lang.String[r2]
                    java.lang.Object[] r5 = r5.toArray(r0)
                    java.lang.String[] r5 = (java.lang.String[]) r5
                    return r5
            }

            public final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails getResultDetailsByName(java.lang.String r5) {
                    r4 = this;
                    java.lang.String r4 = "displayName"
                    kotlin.jvm.internal.l.g(r5, r4)
                    com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails[] r4 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.values()
                    int r0 = r4.length
                    r1 = 0
                Lb:
                    if (r1 >= r0) goto L1d
                    r2 = r4[r1]
                    java.lang.String r3 = r2.getTag()
                    boolean r3 = r5.equals(r3)
                    if (r3 == 0) goto L1a
                    return r2
                L1a:
                    int r1 = r1 + 1
                    goto Lb
                L1d:
                    r4 = 0
                    return r4
            }
        }

        private static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails[] $values() {
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r1 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.TOP
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r2 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.ARTIST
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r3 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.ALBUM
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r4 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.SONG
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r5 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.PLAYLIST
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r6 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RADIO_SHOW
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r7 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RADIO_EPISODE
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.STATIONS
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r9 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.MUSIC_VIDEOS
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r10 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.CATEGORIES
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r11 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.CURATOR
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r12 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.VIDEO_EXTRAS
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r13 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RECORD_LABEL
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r14 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.PROFILES
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r15 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.TV_MOVIES
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r16 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.COMPOSER
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails[] r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r4 = p515z9.f.TOP_RESULTS
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                r1 = 2132019979(0x7f140b0b, float:1.9678308E38)
                java.lang.String r7 = "getString(...)"
                java.lang.String r5 = J3.r.e(r1, r7)
                r2 = 0
                java.lang.String r3 = "top"
                java.lang.String r1 = "TOP"
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.TOP = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r12 = p515z9.f.ARTISTS
                r0 = 2132019967(0x7f140aff, float:1.9678284E38)
                java.lang.String r13 = J3.r.e(r0, r7)
                r10 = 1
                java.lang.String r11 = "artist"
                java.lang.String r9 = "ARTIST"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.ARTIST = r8
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r4 = p515z9.f.ALBUMS
                r1 = 2132019966(0x7f140afe, float:1.9678282E38)
                java.lang.String r5 = J3.r.e(r1, r7)
                r2 = 2
                java.lang.String r3 = "album"
                java.lang.String r1 = "ALBUM"
                r0.<init>(r1, r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.ALBUM = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r12 = p515z9.f.SONGS
                r0 = 2132019977(0x7f140b09, float:1.9678304E38)
                java.lang.String r13 = J3.r.e(r0, r7)
                r10 = 3
                java.lang.String r11 = "song"
                java.lang.String r9 = "SONG"
                r8.<init>(r9, r10, r11, r12, r13, r14)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.SONG = r8
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r4 = p515z9.f.PLAYLISTS
                r1 = 2132019974(0x7f140b06, float:1.9678298E38)
                java.lang.String r5 = J3.r.e(r1, r7)
                r2 = 4
                java.lang.String r3 = "playlist"
                java.lang.String r1 = "PLAYLIST"
                r0.<init>(r1, r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.PLAYLIST = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r12 = p515z9.f.RADIO_SHOWS
                r0 = 2132019289(0x7f140859, float:1.9676909E38)
                java.lang.String r13 = J3.r.e(r0, r7)
                r10 = 5
                java.lang.String r11 = "radio_show"
                java.lang.String r9 = "RADIO_SHOW"
                r14 = 1
                r8.<init>(r9, r10, r11, r12, r13, r14)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RADIO_SHOW = r8
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r4 = p515z9.f.RADIO_EPISODES
                r1 = 2132019279(0x7f14084f, float:1.9676888E38)
                java.lang.String r5 = J3.r.e(r1, r7)
                r2 = 6
                java.lang.String r3 = "radio_episode"
                java.lang.String r1 = "RADIO_EPISODE"
                r6 = 1
                r0.<init>(r1, r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RADIO_EPISODE = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r12 = p515z9.f.STATIONS
                r0 = 2132019978(0x7f140b0a, float:1.9678306E38)
                java.lang.String r13 = J3.r.e(r0, r7)
                r10 = 7
                java.lang.String r11 = "station"
                java.lang.String r9 = "STATIONS"
                r8.<init>(r9, r10, r11, r12, r13, r14)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.STATIONS = r8
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r4 = p515z9.f.MUSIC_VIDEOS
                r1 = 2132019972(0x7f140b04, float:1.9678294E38)
                java.lang.String r5 = J3.r.e(r1, r7)
                r2 = 8
                java.lang.String r3 = "music_video"
                java.lang.String r1 = "MUSIC_VIDEOS"
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.MUSIC_VIDEOS = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r12 = p515z9.f.CATEGORIES
                r0 = 2132019970(0x7f140b02, float:1.967829E38)
                java.lang.String r13 = J3.r.e(r0, r7)
                r10 = 9
                java.lang.String r11 = "category"
                java.lang.String r9 = "CATEGORIES"
                r8.<init>(r9, r10, r11, r12, r13, r14)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.CATEGORIES = r8
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r4 = p515z9.f.CURATORS
                r1 = 2132019969(0x7f140b01, float:1.9678288E38)
                java.lang.String r5 = J3.r.e(r1, r7)
                r2 = 10
                java.lang.String r3 = "curator"
                java.lang.String r1 = "CURATOR"
                r6 = 1
                r0.<init>(r1, r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.CURATOR = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r12 = p515z9.f.VIDEO_EXTRAS
                r0 = 2132020173(0x7f140bcd, float:1.9678702E38)
                java.lang.String r13 = J3.r.e(r0, r7)
                r10 = 11
                java.lang.String r11 = "video_extra"
                java.lang.String r9 = "VIDEO_EXTRAS"
                r8.<init>(r9, r10, r11, r12, r13, r14)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.VIDEO_EXTRAS = r8
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r4 = p515z9.f.RECORD_LABELS
                r1 = 2132019971(0x7f140b03, float:1.9678292E38)
                java.lang.String r5 = J3.r.e(r1, r7)
                r2 = 12
                java.lang.String r3 = "record_label"
                java.lang.String r1 = "RECORD_LABEL"
                r0.<init>(r1, r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RECORD_LABEL = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r12 = p515z9.f.PROFILES
                r0 = 2132019582(0x7f14097e, float:1.9677503E38)
                java.lang.String r13 = J3.r.e(r0, r7)
                r10 = 13
                java.lang.String r11 = "profile"
                java.lang.String r9 = "PROFILES"
                r8.<init>(r9, r10, r11, r12, r13, r14)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.PROFILES = r8
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r4 = p515z9.f.TV_MOVIES
                r1 = 2132019720(0x7f140a08, float:1.9677783E38)
                java.lang.String r5 = J3.r.e(r1, r7)
                r2 = 14
                java.lang.String r3 = "tv_movies"
                java.lang.String r1 = "TV_MOVIES"
                r0.<init>(r1, r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.TV_MOVIES = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r8 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails
                z9.f r12 = p515z9.f.COMPOSERS
                r0 = 2132018026(0x7f14036a, float:1.9674347E38)
                java.lang.String r13 = J3.r.e(r0, r7)
                r10 = 15
                java.lang.String r11 = "composer"
                java.lang.String r9 = "COMPOSER"
                r8.<init>(r9, r10, r11, r12, r13, r14)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.COMPOSER = r8
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails[] r0 = $values()
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.$ENTRIES = r0
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails$Companion r0 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.Companion = r0
                return
        }

        private ResultDisplayDetails(java.lang.String r1, int r2, java.lang.String r3, p515z9.f r4, java.lang.String r5, boolean r6) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.tag = r3
                r0.searchSectionType = r4
                r0.title = r5
                r0.hideInAddMusicMode = r6
                return
        }

        public static p169hi.a<com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails> r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r1 = (com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails[] values() {
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails[] r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails[] r0 = (com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails[]) r0
                return r0
        }

        public final boolean getHideInAddMusicMode() {
                r0 = this;
                boolean r0 = r0.hideInAddMusicMode
                return r0
        }

        public final p515z9.f getSearchSectionType() {
                r0 = this;
                z9.f r0 = r0.searchSectionType
                return r0
        }

        public final java.lang.String getTag() {
                r0 = this;
                java.lang.String r0 = r0.tag
                return r0
        }

        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.title
                return r0
        }
    }

    public AppSearchResultsResponse(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1) {
            r0 = this;
            r0.<init>()
            r0.searchResultsResponse = r1
            return
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getResponseOfType(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.TOP
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            r1 = 0
            if (r0 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L1b
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTop()
            return r2
        L1b:
            return r1
        L1c:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.ARTIST
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L32
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L31
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getArtist()
            return r2
        L31:
            return r1
        L32:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.ALBUM
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L48
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L47
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getAlbum()
            return r2
        L47:
            return r1
        L48:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.SONG
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L5e
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L5d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getSong()
            return r2
        L5d:
            return r1
        L5e:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.PLAYLIST
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L74
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L73
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getPlaylist()
            return r2
        L73:
            return r1
        L74:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RADIO_EPISODE
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L8a
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L89
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRadio_episode()
            return r2
        L89:
            return r1
        L8a:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RADIO_SHOW
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La0
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L9f
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRadio_show()
            return r2
        L9f:
            return r1
        La0:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.STATIONS
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb6
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto Lb5
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getStation()
            return r2
        Lb5:
            return r1
        Lb6:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.MUSIC_VIDEOS
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lcc
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto Lcb
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getMusic_video()
            return r2
        Lcb:
            return r1
        Lcc:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.CATEGORIES
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Le2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto Le1
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getCategory()
            return r2
        Le1:
            return r1
        Le2:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.CURATOR
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lf8
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto Lf7
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getCurator()
            return r2
        Lf7:
            return r1
        Lf8:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.VIDEO_EXTRAS
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L10e
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L10d
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getVideo_extra()
            return r2
        L10d:
            return r1
        L10e:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.RECORD_LABEL
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L124
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L123
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRecord_label()
            return r2
        L123:
            return r1
        L124:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.PROFILES
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L13a
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L139
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getProfile()
            return r2
        L139:
            return r1
        L13a:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.TV_MOVIES
            java.lang.String r0 = r0.getTag()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L150
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L14f
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTv_movies()
            return r2
        L14f:
            return r1
        L150:
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse$ResultDisplayDetails r0 = com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse.ResultDisplayDetails.COMPOSER
            java.lang.String r0 = r0.getTag()
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L165
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.searchResultsResponse
            if (r2 == 0) goto L165
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getComposer()
            return r2
        L165:
            return r1
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse getSearchResultsResponse() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r0.searchResultsResponse
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getSharedPlaylist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r0.searchResultsResponse
            if (r0 == 0) goto L9
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.getShared_playlist()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getSharedTop() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r0.searchResultsResponse
            if (r0 == 0) goto L9
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.getShared_top()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getTop() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r0.searchResultsResponse
            if (r0 == 0) goto L9
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.getTop()
            return r0
        L9:
            r0 = 0
            return r0
    }
}
