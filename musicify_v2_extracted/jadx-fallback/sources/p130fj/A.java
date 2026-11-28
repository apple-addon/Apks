package p130fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum A extends java.lang.Enum<p130fj.A> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p130fj.A[] $VALUES = null;
    public static final p130fj.A ALL = null;
    public static final p130fj.A NONE = null;
    public static final p130fj.A ONLY_NON_SYNTHESIZED = null;

    static {
            fj.A r0 = new fj.A
            java.lang.String r1 = "ALL"
            r2 = 0
            r0.<init>(r1, r2)
            p130fj.A.ALL = r0
            fj.A r1 = new fj.A
            java.lang.String r2 = "ONLY_NON_SYNTHESIZED"
            r3 = 1
            r1.<init>(r2, r3)
            p130fj.A.ONLY_NON_SYNTHESIZED = r1
            fj.A r2 = new fj.A
            java.lang.String r3 = "NONE"
            r4 = 2
            r2.<init>(r3, r4)
            p130fj.A.NONE = r2
            fj.A[] r0 = new p130fj.A[]{r0, r1, r2}
            p130fj.A.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p130fj.A.$ENTRIES = r0
            return
    }

    public A() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p130fj.A valueOf(java.lang.String r1) {
            java.lang.Class<fj.A> r0 = p130fj.A.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            fj.A r1 = (p130fj.A) r1
            return r1
    }

    public static p130fj.A[] values() {
            fj.A[] r0 = p130fj.A.$VALUES
            java.lang.Object r0 = r0.clone()
            fj.A[] r0 = (p130fj.A[]) r0
            return r0
    }
}
