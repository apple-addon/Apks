package p188ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum a extends java.lang.Enum<p188ih.a> {
    private static final /* synthetic */ p188ih.a[] $VALUES = null;
    private static final p188ih.a[] FOR_BITS = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final p188ih.a f59887H = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final p188ih.a f59888L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final p188ih.a f59889M = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final p188ih.a f59890Q = null;
    private final int bits;

    static {
            ih.a r0 = new ih.a
            java.lang.String r1 = "L"
            r2 = 0
            r3 = 1
            r0.<init>(r1, r2, r3)
            p188ih.a.f59888L = r0
            ih.a r1 = new ih.a
            java.lang.String r4 = "M"
            r1.<init>(r4, r3, r2)
            p188ih.a.f59889M = r1
            ih.a r2 = new ih.a
            java.lang.String r3 = "Q"
            r4 = 2
            r5 = 3
            r2.<init>(r3, r4, r5)
            p188ih.a.f59890Q = r2
            ih.a r3 = new ih.a
            java.lang.String r6 = "H"
            r3.<init>(r6, r5, r4)
            p188ih.a.f59887H = r3
            ih.a[] r4 = new p188ih.a[]{r0, r1, r2, r3}
            p188ih.a.$VALUES = r4
            ih.a[] r0 = new p188ih.a[]{r1, r0, r3, r2}
            p188ih.a.FOR_BITS = r0
            return
    }

    public a(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.bits = r3
            return
    }

    public static p188ih.a valueOf(java.lang.String r1) {
            java.lang.Class<ih.a> r0 = p188ih.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ih.a r1 = (p188ih.a) r1
            return r1
    }

    public static p188ih.a[] values() {
            ih.a[] r0 = p188ih.a.$VALUES
            java.lang.Object r0 = r0.clone()
            ih.a[] r0 = (p188ih.a[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.bits
            return r0
    }
}
