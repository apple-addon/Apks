package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f82179a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f82180b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f82181c = null;

    static {
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "fields[music-summaries]"
            java.lang.String r2 = "year,period,name"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "period"
            java.lang.String r3 = "year,all-time"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "omit[resource]"
            java.lang.String r4 = "autos"
            r2.<init>(r3, r4)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "with"
            java.lang.String r7 = "emptyCurrentYear"
            r5.<init>(r6, r7)
            java.lang.String r6 = a()
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "timezone"
            r7.<init>(r8, r6)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r5, r7}
            java.util.Map r0 = p042bi.H.s(r0)
            p456wa.t0.f82179a = r0
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "views"
            java.lang.String r2 = "top-albums,top-artists,top-songs"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "limit[top-albums]"
            java.lang.String r5 = "10"
            r1.<init>(r2, r5)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r6 = "limit[top-artists]"
            r2.<init>(r6, r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "limit[top-songs]"
            java.lang.String r7 = "12"
            r5.<init>(r6, r7)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r5}
            java.util.Map r0 = p042bi.H.s(r0)
            p456wa.t0.f82180b = r0
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r0 = "art[url]"
            java.lang.String r1 = "c,f"
            r5.<init>(r0, r1)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r0 = "include[song-period-summaries]"
            java.lang.String r1 = "song"
            r6.<init>(r0, r1)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r0 = "include[playlist-period-summaries]"
            java.lang.String r2 = "playlist"
            r7.<init>(r0, r2)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r0 = "include[station-period-summaries]"
            java.lang.String r9 = "station"
            r8.<init>(r0, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r0 = "include[monthly-song-period-summaries]"
            r9.<init>(r0, r1)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r0 = "include[album-period-summaries]"
            java.lang.String r1 = "album"
            r10.<init>(r0, r1)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r0 = "include[artist-period-summaries]"
            java.lang.String r1 = "artist"
            r11.<init>(r0, r1)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r0 = "include[music-summaries]"
            r12.<init>(r0, r2)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r0 = "extend"
            java.lang.String r1 = "editorialArtwork,editorialVideo,hero"
            r13.<init>(r0, r1)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r0 = "extend[playlists]"
            java.lang.String r1 = "artistNames"
            r14.<init>(r0, r1)
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r3, r4)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}
            java.util.Map r0 = p042bi.H.s(r0)
            p456wa.t0.f82181c = r0
            return
    }

    public static java.lang.String a() {
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            java.util.TimeZone r0 = r0.getTimeZone()
            int r0 = r0.getRawOffset()
            long r0 = (long) r0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MINUTES
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r2 = r2.convert(r0, r3)
            long r2 = java.lang.Math.abs(r2)
            r4 = 60
            long r4 = (long) r4
            long r6 = r2 / r4
            double r6 = (double) r6
            double r6 = java.lang.Math.floor(r6)
            int r6 = (int) r6
            long r2 = r2 % r4
            int r2 = (int) r2
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r5 = 1
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r5)
            java.lang.String r6 = "%02d"
            java.lang.String r3 = java.lang.String.format(r3, r6, r4)
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r5)
            java.lang.String r2 = java.lang.String.format(r4, r6, r2)
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            java.lang.String r1 = ":"
            if (r0 < 0) goto L60
            java.lang.String r0 = "+"
        L5b:
            java.lang.String r0 = J4.C1480w1.d(r0, r3, r1, r2)
            return r0
        L60:
            java.lang.String r0 = "-"
            goto L5b
    }
}
