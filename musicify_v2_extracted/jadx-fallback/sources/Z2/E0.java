package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum E0 extends java.lang.Enum<Z2.E0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Z2.E0[] $VALUES = null;
    public static final Z2.E0 Expand = null;
    public static final Z2.E0 Fixed = null;
    public static final Z2.E0 MatchParent = null;
    public static final Z2.E0 Wrap = null;

    static {
            Z2.E0 r0 = new Z2.E0
            java.lang.String r1 = "Wrap"
            r2 = 0
            r0.<init>(r1, r2)
            Z2.E0.Wrap = r0
            Z2.E0 r1 = new Z2.E0
            java.lang.String r2 = "Fixed"
            r3 = 1
            r1.<init>(r2, r3)
            Z2.E0.Fixed = r1
            Z2.E0 r2 = new Z2.E0
            java.lang.String r3 = "Expand"
            r4 = 2
            r2.<init>(r3, r4)
            Z2.E0.Expand = r2
            Z2.E0 r3 = new Z2.E0
            java.lang.String r4 = "MatchParent"
            r5 = 3
            r3.<init>(r4, r5)
            Z2.E0.MatchParent = r3
            Z2.E0[] r0 = new Z2.E0[]{r0, r1, r2, r3}
            Z2.E0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Z2.E0.$ENTRIES = r0
            return
    }

    public E0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Z2.E0 valueOf(java.lang.String r1) {
            java.lang.Class<Z2.E0> r0 = Z2.E0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Z2.E0 r1 = (Z2.E0) r1
            return r1
    }

    public static Z2.E0[] values() {
            Z2.E0[] r0 = Z2.E0.$VALUES
            java.lang.Object r0 = r0.clone()
            Z2.E0[] r0 = (Z2.E0[]) r0
            return r0
    }
}
