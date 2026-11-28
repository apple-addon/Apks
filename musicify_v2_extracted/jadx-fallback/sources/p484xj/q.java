package p484xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum q extends java.lang.Enum<p484xj.q> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p484xj.q[] $VALUES = null;
    public static final p484xj.q IN = null;
    public static final p484xj.q INV = null;
    public static final p484xj.q OUT = null;
    private final java.lang.String presentation;

    static {
            xj.q r0 = new xj.q
            java.lang.String r1 = "in"
            java.lang.String r2 = "IN"
            r3 = 0
            r0.<init>(r2, r3, r1)
            p484xj.q.IN = r0
            xj.q r1 = new xj.q
            java.lang.String r2 = "out"
            java.lang.String r3 = "OUT"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p484xj.q.OUT = r1
            xj.q r2 = new xj.q
            java.lang.String r3 = ""
            java.lang.String r4 = "INV"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p484xj.q.INV = r2
            xj.q[] r0 = new p484xj.q[]{r0, r1, r2}
            p484xj.q.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p484xj.q.$ENTRIES = r0
            return
    }

    public q(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.presentation = r3
            return
    }

    public static p484xj.q valueOf(java.lang.String r1) {
            java.lang.Class<xj.q> r0 = p484xj.q.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            xj.q r1 = (p484xj.q) r1
            return r1
    }

    public static p484xj.q[] values() {
            xj.q[] r0 = p484xj.q.$VALUES
            java.lang.Object r0 = r0.clone()
            xj.q[] r0 = (p484xj.q[]) r0
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.presentation
            return r0
    }
}
