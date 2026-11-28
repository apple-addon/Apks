package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum f extends java.lang.Enum<Z5.f> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Z5.f[] $VALUES = null;
    public static final Z5.f DISK = null;
    public static final Z5.f MEMORY = null;
    public static final Z5.f MEMORY_CACHE = null;
    public static final Z5.f NETWORK = null;

    static {
            Z5.f r0 = new Z5.f
            java.lang.String r1 = "MEMORY_CACHE"
            r2 = 0
            r0.<init>(r1, r2)
            Z5.f.MEMORY_CACHE = r0
            Z5.f r1 = new Z5.f
            java.lang.String r2 = "MEMORY"
            r3 = 1
            r1.<init>(r2, r3)
            Z5.f.MEMORY = r1
            Z5.f r2 = new Z5.f
            java.lang.String r3 = "DISK"
            r4 = 2
            r2.<init>(r3, r4)
            Z5.f.DISK = r2
            Z5.f r3 = new Z5.f
            java.lang.String r4 = "NETWORK"
            r5 = 3
            r3.<init>(r4, r5)
            Z5.f.NETWORK = r3
            Z5.f[] r0 = new Z5.f[]{r0, r1, r2, r3}
            Z5.f.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Z5.f.$ENTRIES = r0
            return
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Z5.f valueOf(java.lang.String r1) {
            java.lang.Class<Z5.f> r0 = Z5.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Z5.f r1 = (Z5.f) r1
            return r1
    }

    public static Z5.f[] values() {
            Z5.f[] r0 = Z5.f.$VALUES
            java.lang.Object r0 = r0.clone()
            Z5.f[] r0 = (Z5.f[]) r0
            return r0
    }
}
