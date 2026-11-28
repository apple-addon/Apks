package Rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum e extends java.lang.Enum<Rh.e> {
    private static final /* synthetic */ Rh.e[] $VALUES = null;
    public static final Rh.e BOUNDARY = null;
    public static final Rh.e END = null;
    public static final Rh.e IMMEDIATE = null;

    static {
            Rh.e r0 = new Rh.e
            java.lang.String r1 = "IMMEDIATE"
            r2 = 0
            r0.<init>(r1, r2)
            Rh.e.IMMEDIATE = r0
            Rh.e r1 = new Rh.e
            java.lang.String r2 = "BOUNDARY"
            r3 = 1
            r1.<init>(r2, r3)
            Rh.e.BOUNDARY = r1
            Rh.e r2 = new Rh.e
            java.lang.String r3 = "END"
            r4 = 2
            r2.<init>(r3, r4)
            Rh.e.END = r2
            Rh.e[] r0 = new Rh.e[]{r0, r1, r2}
            Rh.e.$VALUES = r0
            return
    }

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Rh.e valueOf(java.lang.String r1) {
            java.lang.Class<Rh.e> r0 = Rh.e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Rh.e r1 = (Rh.e) r1
            return r1
    }

    public static Rh.e[] values() {
            Rh.e[] r0 = Rh.e.$VALUES
            java.lang.Object r0 = r0.clone()
            Rh.e[] r0 = (Rh.e[]) r0
            return r0
    }
}
