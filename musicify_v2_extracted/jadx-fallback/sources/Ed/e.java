package Ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum e extends java.lang.Enum<Ed.e> {
    private static final /* synthetic */ Ed.e[] $VALUES = null;
    public static final Ed.e DEFAULT = null;
    public static final Ed.e HIGHEST = null;
    public static final Ed.e VERY_LOW = null;

    static {
            Ed.e r0 = new Ed.e
            java.lang.String r1 = "DEFAULT"
            r2 = 0
            r0.<init>(r1, r2)
            Ed.e.DEFAULT = r0
            Ed.e r1 = new Ed.e
            java.lang.String r2 = "VERY_LOW"
            r3 = 1
            r1.<init>(r2, r3)
            Ed.e.VERY_LOW = r1
            Ed.e r2 = new Ed.e
            java.lang.String r3 = "HIGHEST"
            r4 = 2
            r2.<init>(r3, r4)
            Ed.e.HIGHEST = r2
            Ed.e[] r0 = new Ed.e[]{r0, r1, r2}
            Ed.e.$VALUES = r0
            return
    }

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ed.e valueOf(java.lang.String r1) {
            java.lang.Class<Ed.e> r0 = Ed.e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ed.e r1 = (Ed.e) r1
            return r1
    }

    public static Ed.e[] values() {
            Ed.e[] r0 = Ed.e.$VALUES
            java.lang.Object r0 = r0.clone()
            Ed.e[] r0 = (Ed.e[]) r0
            return r0
    }
}
