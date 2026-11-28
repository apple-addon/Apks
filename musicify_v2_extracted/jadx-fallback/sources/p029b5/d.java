package p029b5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum d extends java.lang.Enum<p029b5.d> {
    private static final /* synthetic */ p029b5.d[] $VALUES = null;
    public static final p029b5.d AGGREGATION_COUNT = null;
    public static final p029b5.d CLASSES = null;
    public static final p029b5.d DEX_FILES = null;
    public static final p029b5.d EXTRA_DESCRIPTORS = null;
    public static final p029b5.d METHODS = null;
    private final long mValue;

    static {
            b5.d r0 = new b5.d
            r1 = 0
            java.lang.String r3 = "DEX_FILES"
            r4 = 0
            r0.<init>(r4, r1, r3)
            p029b5.d.DEX_FILES = r0
            b5.d r1 = new b5.d
            r2 = 1
            java.lang.String r4 = "EXTRA_DESCRIPTORS"
            r5 = 1
            r1.<init>(r5, r2, r4)
            p029b5.d.EXTRA_DESCRIPTORS = r1
            b5.d r2 = new b5.d
            r3 = 2
            java.lang.String r5 = "CLASSES"
            r6 = 2
            r2.<init>(r6, r3, r5)
            p029b5.d.CLASSES = r2
            b5.d r3 = new b5.d
            r4 = 3
            java.lang.String r6 = "METHODS"
            r7 = 3
            r3.<init>(r7, r4, r6)
            p029b5.d.METHODS = r3
            b5.d r4 = new b5.d
            r5 = 4
            java.lang.String r7 = "AGGREGATION_COUNT"
            r8 = 4
            r4.<init>(r8, r5, r7)
            p029b5.d.AGGREGATION_COUNT = r4
            b5.d[] r0 = new p029b5.d[]{r0, r1, r2, r3, r4}
            p029b5.d.$VALUES = r0
            return
    }

    public d(int r1, long r2, java.lang.String r4) {
            r0 = this;
            r0.<init>(r4, r1)
            r0.mValue = r2
            return
    }

    public static p029b5.d valueOf(java.lang.String r1) {
            java.lang.Class<b5.d> r0 = p029b5.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            b5.d r1 = (p029b5.d) r1
            return r1
    }

    public static p029b5.d[] values() {
            b5.d[] r0 = p029b5.d.$VALUES
            java.lang.Object r0 = r0.clone()
            b5.d[] r0 = (p029b5.d[]) r0
            return r0
    }

    public final long a() {
            r2 = this;
            long r0 = r2.mValue
            return r0
    }
}
