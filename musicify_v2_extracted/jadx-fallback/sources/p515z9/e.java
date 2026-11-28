package p515z9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum e extends java.lang.Enum<p515z9.e> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p515z9.e[] $VALUES = null;
    public static final p515z9.e ALBUMS = null;
    public static final p515z9.e DOLBY_ATMOS_ALBUMS = null;
    public static final p515z9.e HIGH_QUALITY_ALBUMS = null;
    public static final p515z9.e MIXES = null;
    public static final p515z9.e NONE = null;
    public static final p515z9.e PLAYLISTS = null;
    public static final p515z9.e SONGS = null;

    static {
            z9.e r0 = new z9.e
            java.lang.String r1 = "SONGS"
            r2 = 0
            r0.<init>(r1, r2)
            p515z9.e.SONGS = r0
            z9.e r1 = new z9.e
            java.lang.String r2 = "ALBUMS"
            r3 = 1
            r1.<init>(r2, r3)
            p515z9.e.ALBUMS = r1
            z9.e r2 = new z9.e
            java.lang.String r3 = "HIGH_QUALITY_ALBUMS"
            r4 = 2
            r2.<init>(r3, r4)
            p515z9.e.HIGH_QUALITY_ALBUMS = r2
            z9.e r3 = new z9.e
            java.lang.String r4 = "DOLBY_ATMOS_ALBUMS"
            r5 = 3
            r3.<init>(r4, r5)
            p515z9.e.DOLBY_ATMOS_ALBUMS = r3
            z9.e r4 = new z9.e
            java.lang.String r5 = "PLAYLISTS"
            r6 = 4
            r4.<init>(r5, r6)
            p515z9.e.PLAYLISTS = r4
            z9.e r5 = new z9.e
            java.lang.String r6 = "MIXES"
            r7 = 5
            r5.<init>(r6, r7)
            p515z9.e.MIXES = r5
            z9.e r6 = new z9.e
            java.lang.String r7 = "NONE"
            r8 = 6
            r6.<init>(r7, r8)
            p515z9.e.NONE = r6
            z9.e[] r0 = new p515z9.e[]{r0, r1, r2, r3, r4, r5, r6}
            p515z9.e.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p515z9.e.$ENTRIES = r0
            return
    }

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p515z9.e valueOf(java.lang.String r1) {
            java.lang.Class<z9.e> r0 = p515z9.e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            z9.e r1 = (p515z9.e) r1
            return r1
    }

    public static p515z9.e[] values() {
            z9.e[] r0 = p515z9.e.$VALUES
            java.lang.Object r0 = r0.clone()
            z9.e[] r0 = (p515z9.e[]) r0
            return r0
    }
}
