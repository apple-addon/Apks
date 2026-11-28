package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum F extends java.lang.Enum<p164hd.F> {
    private static final /* synthetic */ p164hd.F[] $VALUES = null;
    public static final p164hd.F AS_EMPTY = null;
    public static final p164hd.F DEFAULT = null;
    public static final p164hd.F FAIL = null;
    public static final p164hd.F SET = null;
    public static final p164hd.F SKIP = null;

    static {
            hd.F r0 = new hd.F
            java.lang.String r1 = "SET"
            r2 = 0
            r0.<init>(r1, r2)
            p164hd.F.SET = r0
            hd.F r1 = new hd.F
            java.lang.String r2 = "SKIP"
            r3 = 1
            r1.<init>(r2, r3)
            p164hd.F.SKIP = r1
            hd.F r2 = new hd.F
            java.lang.String r3 = "FAIL"
            r4 = 2
            r2.<init>(r3, r4)
            p164hd.F.FAIL = r2
            hd.F r3 = new hd.F
            java.lang.String r4 = "AS_EMPTY"
            r5 = 3
            r3.<init>(r4, r5)
            p164hd.F.AS_EMPTY = r3
            hd.F r4 = new hd.F
            java.lang.String r5 = "DEFAULT"
            r6 = 4
            r4.<init>(r5, r6)
            p164hd.F.DEFAULT = r4
            hd.F[] r0 = new p164hd.F[]{r0, r1, r2, r3, r4}
            p164hd.F.$VALUES = r0
            return
    }

    public F() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p164hd.F valueOf(java.lang.String r1) {
            java.lang.Class<hd.F> r0 = p164hd.F.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            hd.F r1 = (p164hd.F) r1
            return r1
    }

    public static p164hd.F[] values() {
            hd.F[] r0 = p164hd.F.$VALUES
            java.lang.Object r0 = r0.clone()
            hd.F[] r0 = (p164hd.F[]) r0
            return r0
    }
}
