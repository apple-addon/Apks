package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum p0 extends java.lang.Enum<p426uj.p0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p426uj.p0[] $VALUES = null;
    public static final p426uj.p0 INVARIANT = null;
    public static final p426uj.p0 IN_VARIANCE = null;
    public static final p426uj.p0 OUT_VARIANCE = null;
    private final boolean allowsInPosition;
    private final boolean allowsOutPosition;
    private final java.lang.String label;
    private final int superpositionFactor;

    static {
            uj.p0 r0 = new uj.p0
            java.lang.String r3 = ""
            r4 = 1
            java.lang.String r1 = "INVARIANT"
            r2 = 0
            r5 = 1
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            p426uj.p0.INVARIANT = r0
            uj.p0 r1 = new uj.p0
            java.lang.String r4 = "in"
            java.lang.String r2 = "IN_VARIANCE"
            r3 = 1
            r7 = -1
            r1.<init>(r2, r3, r4, r5, r6, r7)
            p426uj.p0.IN_VARIANCE = r1
            uj.p0 r2 = new uj.p0
            java.lang.String r5 = "out"
            java.lang.String r3 = "OUT_VARIANCE"
            r4 = 2
            r7 = 1
            r8 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            p426uj.p0.OUT_VARIANCE = r2
            uj.p0[] r0 = new p426uj.p0[]{r0, r1, r2}
            p426uj.p0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p426uj.p0.$ENTRIES = r0
            return
    }

    public p0(java.lang.String r1, int r2, java.lang.String r3, boolean r4, boolean r5, int r6) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.label = r3
            r0.allowsInPosition = r4
            r0.allowsOutPosition = r5
            r0.superpositionFactor = r6
            return
    }

    public static p426uj.p0 valueOf(java.lang.String r1) {
            java.lang.Class<uj.p0> r0 = p426uj.p0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            uj.p0 r1 = (p426uj.p0) r1
            return r1
    }

    public static p426uj.p0[] values() {
            uj.p0[] r0 = p426uj.p0.$VALUES
            java.lang.Object r0 = r0.clone()
            uj.p0[] r0 = (p426uj.p0[]) r0
            return r0
    }

    public final boolean a() {
            r0 = this;
            boolean r0 = r0.allowsOutPosition
            return r0
    }

    public final java.lang.String getLabel() {
            r0 = this;
            java.lang.String r0 = r0.label
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.label
            return r0
    }
}
