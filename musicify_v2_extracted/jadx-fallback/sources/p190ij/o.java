package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum o extends java.lang.Enum<p190ij.o> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p190ij.o[] $VALUES = null;
    public static final p190ij.o COMMON_SUPER_TYPE = null;
    public static final p190ij.o INTERSECTION_TYPE = null;

    static {
            ij.o r0 = new ij.o
            java.lang.String r1 = "COMMON_SUPER_TYPE"
            r2 = 0
            r0.<init>(r1, r2)
            p190ij.o.COMMON_SUPER_TYPE = r0
            ij.o r1 = new ij.o
            java.lang.String r2 = "INTERSECTION_TYPE"
            r3 = 1
            r1.<init>(r2, r3)
            p190ij.o.INTERSECTION_TYPE = r1
            ij.o[] r0 = new p190ij.o[]{r0, r1}
            p190ij.o.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p190ij.o.$ENTRIES = r0
            return
    }

    public o() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p190ij.o valueOf(java.lang.String r1) {
            java.lang.Class<ij.o> r0 = p190ij.o.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ij.o r1 = (p190ij.o) r1
            return r1
    }

    public static p190ij.o[] values() {
            ij.o[] r0 = p190ij.o.$VALUES
            java.lang.Object r0 = r0.clone()
            ij.o[] r0 = (p190ij.o[]) r0
            return r0
    }
}
