package Dg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum e extends java.lang.Enum<Dg.e> {
    private static final /* synthetic */ Dg.e[] $VALUES = null;
    public static final Dg.e IGNORE_CACHE_EXPIRATION = null;
    public static final Dg.e SKIP_CACHE_LOOKUP = null;
    public static final Dg.e USE_CACHE = null;

    static {
            Dg.e r0 = new Dg.e
            java.lang.String r1 = "USE_CACHE"
            r2 = 0
            r0.<init>(r1, r2)
            Dg.e.USE_CACHE = r0
            Dg.e r1 = new Dg.e
            java.lang.String r2 = "SKIP_CACHE_LOOKUP"
            r3 = 1
            r1.<init>(r2, r3)
            Dg.e.SKIP_CACHE_LOOKUP = r1
            Dg.e r2 = new Dg.e
            java.lang.String r3 = "IGNORE_CACHE_EXPIRATION"
            r4 = 2
            r2.<init>(r3, r4)
            Dg.e.IGNORE_CACHE_EXPIRATION = r2
            Dg.e[] r0 = new Dg.e[]{r0, r1, r2}
            Dg.e.$VALUES = r0
            return
    }

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Dg.e valueOf(java.lang.String r1) {
            java.lang.Class<Dg.e> r0 = Dg.e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Dg.e r1 = (Dg.e) r1
            return r1
    }

    public static Dg.e[] values() {
            Dg.e[] r0 = Dg.e.$VALUES
            java.lang.Object r0 = r0.clone()
            Dg.e[] r0 = (Dg.e[]) r0
            return r0
    }
}
