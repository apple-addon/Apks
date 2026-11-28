package p522zh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum a extends java.lang.Enum<p522zh.a> {
    private static final /* synthetic */ p522zh.a[] $VALUES = null;
    public static final p522zh.a BUFFER = null;
    public static final p522zh.a DROP = null;
    public static final p522zh.a ERROR = null;
    public static final p522zh.a LATEST = null;
    public static final p522zh.a MISSING = null;

    static {
            zh.a r0 = new zh.a
            java.lang.String r1 = "MISSING"
            r2 = 0
            r0.<init>(r1, r2)
            p522zh.a.MISSING = r0
            zh.a r1 = new zh.a
            java.lang.String r2 = "ERROR"
            r3 = 1
            r1.<init>(r2, r3)
            p522zh.a.ERROR = r1
            zh.a r2 = new zh.a
            java.lang.String r3 = "BUFFER"
            r4 = 2
            r2.<init>(r3, r4)
            p522zh.a.BUFFER = r2
            zh.a r3 = new zh.a
            java.lang.String r4 = "DROP"
            r5 = 3
            r3.<init>(r4, r5)
            p522zh.a.DROP = r3
            zh.a r4 = new zh.a
            java.lang.String r5 = "LATEST"
            r6 = 4
            r4.<init>(r5, r6)
            p522zh.a.LATEST = r4
            zh.a[] r0 = new p522zh.a[]{r0, r1, r2, r3, r4}
            p522zh.a.$VALUES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p522zh.a valueOf(java.lang.String r1) {
            java.lang.Class<zh.a> r0 = p522zh.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            zh.a r1 = (p522zh.a) r1
            return r1
    }

    public static p522zh.a[] values() {
            zh.a[] r0 = p522zh.a.$VALUES
            java.lang.Object r0 = r0.clone()
            zh.a[] r0 = (p522zh.a[]) r0
            return r0
    }
}
