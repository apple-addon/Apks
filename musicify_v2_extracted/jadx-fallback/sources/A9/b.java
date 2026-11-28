package A9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum b extends java.lang.Enum<A9.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ A9.b[] $VALUES = null;
    public static final A9.b OFF = null;
    public static final A9.b ON_PAGE_LOADED = null;
    public static final A9.b ON_PAGE_LOADING = null;
    public static final A9.b ON_PAGE_LOADING_ERROR = null;

    static {
            A9.b r0 = new A9.b
            java.lang.String r1 = "OFF"
            r2 = 0
            r0.<init>(r1, r2)
            A9.b.OFF = r0
            A9.b r1 = new A9.b
            java.lang.String r2 = "ON_PAGE_LOADING"
            r3 = 1
            r1.<init>(r2, r3)
            A9.b.ON_PAGE_LOADING = r1
            A9.b r2 = new A9.b
            java.lang.String r3 = "ON_PAGE_LOADED"
            r4 = 2
            r2.<init>(r3, r4)
            A9.b.ON_PAGE_LOADED = r2
            A9.b r3 = new A9.b
            java.lang.String r4 = "ON_PAGE_LOADING_ERROR"
            r5 = 3
            r3.<init>(r4, r5)
            A9.b.ON_PAGE_LOADING_ERROR = r3
            A9.b[] r0 = new A9.b[]{r0, r1, r2, r3}
            A9.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            A9.b.$ENTRIES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static A9.b valueOf(java.lang.String r1) {
            java.lang.Class<A9.b> r0 = A9.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            A9.b r1 = (A9.b) r1
            return r1
    }

    public static A9.b[] values() {
            A9.b[] r0 = A9.b.$VALUES
            java.lang.Object r0 = r0.clone()
            A9.b[] r0 = (A9.b[]) r0
            return r0
    }
}
