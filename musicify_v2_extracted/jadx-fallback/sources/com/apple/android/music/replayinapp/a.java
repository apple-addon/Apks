package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum a extends java.lang.Enum<com.apple.android.music.replayinapp.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.replayinapp.a[] $VALUES = null;
    public static final com.apple.android.music.replayinapp.a AllTimeSummary = null;
    public static final com.apple.android.music.replayinapp.a AllTimeTopAlbum = null;
    public static final com.apple.android.music.replayinapp.a AllTimeTopArtist = null;
    public static final com.apple.android.music.replayinapp.a AllTimeTopSong = null;
    public static final com.apple.android.music.replayinapp.a.C0564a Companion = null;
    public static final com.apple.android.music.replayinapp.a Milestone = null;
    public static final com.apple.android.music.replayinapp.a MonthlySummary = null;
    public static final com.apple.android.music.replayinapp.a MonthlyTopAlbums = null;
    public static final com.apple.android.music.replayinapp.a MonthlyTopArtists = null;
    public static final com.apple.android.music.replayinapp.a MonthlyTopSongs = null;
    public static final com.apple.android.music.replayinapp.a TopAlbumByMonth = null;
    public static final com.apple.android.music.replayinapp.a TopArtistByMonth = null;
    public static final com.apple.android.music.replayinapp.a TopSongByMonth = null;
    public static final com.apple.android.music.replayinapp.a YearSummaryAlbumComparison = null;
    public static final com.apple.android.music.replayinapp.a YearSummaryArtistComparison = null;
    public static final com.apple.android.music.replayinapp.a YearSummarySongComparison = null;
    public static final com.apple.android.music.replayinapp.a YearlySummary = null;
    public static final com.apple.android.music.replayinapp.a YearlyTopAlbums = null;
    public static final com.apple.android.music.replayinapp.a YearlyTopArtists = null;
    public static final com.apple.android.music.replayinapp.a YearlyTopGenres = null;
    public static final com.apple.android.music.replayinapp.a YearlyTopSongs = null;
    private final java.lang.String kind;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0564a {
        public static com.apple.android.music.replayinapp.a a(java.lang.String r1) {
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto Lf
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.AllTimeTopArtist
                return r1
            Lf:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L1e
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.AllTimeTopSong
                return r1
            L1e:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L2d
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.AllTimeTopAlbum
                return r1
            L2d:
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.AllTimeSummary
                return r1
        }

        public static com.apple.android.music.replayinapp.a b(java.lang.String r1) {
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto Lf
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.MonthlyTopArtists
                return r1
            Lf:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.MONTHLY_SONG_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L1e
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.MonthlyTopSongs
                return r1
            L1e:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L2d
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.MonthlyTopAlbums
                return r1
            L2d:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES
                java.lang.String r0 = r0.getType()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L3c
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.Milestone
                return r1
            L3c:
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.MonthlySummary
                return r1
        }

        public static com.apple.android.music.replayinapp.a c(java.lang.String r1, boolean r2) {
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L14
                if (r2 == 0) goto L11
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearSummaryArtistComparison
                return r1
            L11:
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearlyTopArtists
                return r1
            L14:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L28
                if (r2 == 0) goto L25
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearSummarySongComparison
                return r1
            L25:
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearlyTopSongs
                return r1
            L28:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES
                java.lang.String r0 = r0.getType()
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L3c
                if (r2 == 0) goto L39
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearSummaryAlbumComparison
                return r1
            L39:
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearlyTopAlbums
                return r1
            L3c:
                com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES
                java.lang.String r2 = r2.getType()
                boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
                if (r2 == 0) goto L4b
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.Milestone
                return r1
            L4b:
                com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ARTISTS
                java.lang.String r2 = r2.getType()
                boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
                if (r2 == 0) goto L5a
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.TopArtistByMonth
                return r1
            L5a:
                com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONGS
                java.lang.String r2 = r2.getType()
                boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
                if (r2 == 0) goto L69
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.TopSongByMonth
                return r1
            L69:
                com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ALBUMS
                java.lang.String r2 = r2.getType()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L78
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.TopAlbumByMonth
                return r1
            L78:
                com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearlySummary
                return r1
        }
    }

    static {
            com.apple.android.music.replayinapp.a r1 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "monthly-summary"
            java.lang.String r2 = "MonthlySummary"
            r3 = 0
            r1.<init>(r2, r3, r0)
            com.apple.android.music.replayinapp.a.MonthlySummary = r1
            com.apple.android.music.replayinapp.a r2 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "monthly-top-artists"
            java.lang.String r3 = "MonthlyTopArtists"
            r4 = 1
            r2.<init>(r3, r4, r0)
            com.apple.android.music.replayinapp.a.MonthlyTopArtists = r2
            com.apple.android.music.replayinapp.a r3 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "monthly-top-songs"
            java.lang.String r4 = "MonthlyTopSongs"
            r5 = 2
            r3.<init>(r4, r5, r0)
            com.apple.android.music.replayinapp.a.MonthlyTopSongs = r3
            com.apple.android.music.replayinapp.a r4 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "monthly-top-albums"
            java.lang.String r5 = "MonthlyTopAlbums"
            r6 = 3
            r4.<init>(r5, r6, r0)
            com.apple.android.music.replayinapp.a.MonthlyTopAlbums = r4
            com.apple.android.music.replayinapp.a r5 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "yearly-summary"
            java.lang.String r6 = "YearlySummary"
            r7 = 4
            r5.<init>(r6, r7, r0)
            com.apple.android.music.replayinapp.a.YearlySummary = r5
            com.apple.android.music.replayinapp.a r6 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "yearly-top-artists"
            java.lang.String r7 = "YearlyTopArtists"
            r8 = 5
            r6.<init>(r7, r8, r0)
            com.apple.android.music.replayinapp.a.YearlyTopArtists = r6
            com.apple.android.music.replayinapp.a r7 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "yearly-top-songs"
            java.lang.String r8 = "YearlyTopSongs"
            r9 = 6
            r7.<init>(r8, r9, r0)
            com.apple.android.music.replayinapp.a.YearlyTopSongs = r7
            com.apple.android.music.replayinapp.a r8 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "yearly-top-albums"
            java.lang.String r9 = "YearlyTopAlbums"
            r10 = 7
            r8.<init>(r9, r10, r0)
            com.apple.android.music.replayinapp.a.YearlyTopAlbums = r8
            com.apple.android.music.replayinapp.a r9 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "yearly-top-genres"
            java.lang.String r10 = "YearlyTopGenres"
            r11 = 8
            r9.<init>(r10, r11, r0)
            com.apple.android.music.replayinapp.a.YearlyTopGenres = r9
            com.apple.android.music.replayinapp.a r10 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "top-artist-by-month"
            java.lang.String r11 = "TopArtistByMonth"
            r12 = 9
            r10.<init>(r11, r12, r0)
            com.apple.android.music.replayinapp.a.TopArtistByMonth = r10
            com.apple.android.music.replayinapp.a r11 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "top-song-by-month"
            java.lang.String r12 = "TopSongByMonth"
            r13 = 10
            r11.<init>(r12, r13, r0)
            com.apple.android.music.replayinapp.a.TopSongByMonth = r11
            com.apple.android.music.replayinapp.a r12 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "top-album-by-month"
            java.lang.String r13 = "TopAlbumByMonth"
            r14 = 11
            r12.<init>(r13, r14, r0)
            com.apple.android.music.replayinapp.a.TopAlbumByMonth = r12
            com.apple.android.music.replayinapp.a r13 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "year-summary-artist-comparison"
            java.lang.String r14 = "YearSummaryArtistComparison"
            r15 = 12
            r13.<init>(r14, r15, r0)
            com.apple.android.music.replayinapp.a.YearSummaryArtistComparison = r13
            com.apple.android.music.replayinapp.a r14 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "year-summary-album-comparison"
            java.lang.String r15 = "YearSummaryAlbumComparison"
            r16 = r1
            r1 = 13
            r14.<init>(r15, r1, r0)
            com.apple.android.music.replayinapp.a.YearSummaryAlbumComparison = r14
            com.apple.android.music.replayinapp.a r15 = new com.apple.android.music.replayinapp.a
            java.lang.String r0 = "year-summary-song-comparison"
            java.lang.String r1 = "YearSummarySongComparison"
            r17 = r2
            r2 = 14
            r15.<init>(r1, r2, r0)
            com.apple.android.music.replayinapp.a.YearSummarySongComparison = r15
            com.apple.android.music.replayinapp.a r0 = new com.apple.android.music.replayinapp.a
            java.lang.String r1 = "all-time-summary"
            java.lang.String r2 = "AllTimeSummary"
            r18 = r3
            r3 = 15
            r0.<init>(r2, r3, r1)
            com.apple.android.music.replayinapp.a.AllTimeSummary = r0
            com.apple.android.music.replayinapp.a r1 = new com.apple.android.music.replayinapp.a
            java.lang.String r2 = "all-time-top-artists"
            java.lang.String r3 = "AllTimeTopArtist"
            r19 = r0
            r0 = 16
            r1.<init>(r3, r0, r2)
            com.apple.android.music.replayinapp.a.AllTimeTopArtist = r1
            com.apple.android.music.replayinapp.a r0 = new com.apple.android.music.replayinapp.a
            java.lang.String r2 = "all-time-top-songs"
            java.lang.String r3 = "AllTimeTopSong"
            r20 = r1
            r1 = 17
            r0.<init>(r3, r1, r2)
            com.apple.android.music.replayinapp.a.AllTimeTopSong = r0
            com.apple.android.music.replayinapp.a r1 = new com.apple.android.music.replayinapp.a
            java.lang.String r2 = "all-time-top-albums"
            java.lang.String r3 = "AllTimeTopAlbum"
            r21 = r0
            r0 = 18
            r1.<init>(r3, r0, r2)
            com.apple.android.music.replayinapp.a.AllTimeTopAlbum = r1
            com.apple.android.music.replayinapp.a r0 = new com.apple.android.music.replayinapp.a
            java.lang.String r2 = "milestone"
            java.lang.String r3 = "Milestone"
            r22 = r1
            r1 = 19
            r0.<init>(r3, r1, r2)
            com.apple.android.music.replayinapp.a.Milestone = r0
            r1 = r16
            r2 = r17
            r3 = r18
            r16 = r19
            r17 = r20
            r18 = r21
            r19 = r22
            r20 = r0
            com.apple.android.music.replayinapp.a[] r0 = new com.apple.android.music.replayinapp.a[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20}
            com.apple.android.music.replayinapp.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.replayinapp.a.$ENTRIES = r0
            com.apple.android.music.replayinapp.a$a r0 = new com.apple.android.music.replayinapp.a$a
            r0.<init>()
            com.apple.android.music.replayinapp.a.Companion = r0
            return
    }

    public a(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.kind = r3
            return
    }

    public static com.apple.android.music.replayinapp.a valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.replayinapp.a> r0 = com.apple.android.music.replayinapp.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.replayinapp.a r1 = (com.apple.android.music.replayinapp.a) r1
            return r1
    }

    public static com.apple.android.music.replayinapp.a[] values() {
            com.apple.android.music.replayinapp.a[] r0 = com.apple.android.music.replayinapp.a.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.replayinapp.a[] r0 = (com.apple.android.music.replayinapp.a[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }
}
