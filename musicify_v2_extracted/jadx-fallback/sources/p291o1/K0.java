package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum K0 extends java.lang.Enum<p291o1.K0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p291o1.K0[] $VALUES = null;
    public static final p291o1.K0 CancelTraversal = null;
    public static final p291o1.K0 ContinueTraversal = null;
    public static final p291o1.K0 SkipSubtreeAndContinueTraversal = null;

    static {
            o1.K0 r0 = new o1.K0
            java.lang.String r1 = "ContinueTraversal"
            r2 = 0
            r0.<init>(r1, r2)
            p291o1.K0.ContinueTraversal = r0
            o1.K0 r1 = new o1.K0
            java.lang.String r2 = "SkipSubtreeAndContinueTraversal"
            r3 = 1
            r1.<init>(r2, r3)
            p291o1.K0.SkipSubtreeAndContinueTraversal = r1
            o1.K0 r2 = new o1.K0
            java.lang.String r3 = "CancelTraversal"
            r4 = 2
            r2.<init>(r3, r4)
            p291o1.K0.CancelTraversal = r2
            o1.K0[] r0 = new p291o1.K0[]{r0, r1, r2}
            p291o1.K0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p291o1.K0.$ENTRIES = r0
            return
    }

    public K0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p291o1.K0 valueOf(java.lang.String r1) {
            java.lang.Class<o1.K0> r0 = p291o1.K0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            o1.K0 r1 = (p291o1.K0) r1
            return r1
    }

    public static p291o1.K0[] values() {
            o1.K0[] r0 = p291o1.K0.$VALUES
            java.lang.Object r0 = r0.clone()
            o1.K0[] r0 = (p291o1.K0[]) r0
            return r0
    }
}
