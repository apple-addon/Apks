package p130fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum B extends java.lang.Enum<p130fj.B> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p130fj.B[] $VALUES = null;
    public static final p130fj.B DEBUG = null;
    public static final p130fj.B NONE = null;
    public static final p130fj.B PRETTY = null;

    static {
            fj.B r0 = new fj.B
            java.lang.String r1 = "PRETTY"
            r2 = 0
            r0.<init>(r1, r2)
            p130fj.B.PRETTY = r0
            fj.B r1 = new fj.B
            java.lang.String r2 = "DEBUG"
            r3 = 1
            r1.<init>(r2, r3)
            p130fj.B.DEBUG = r1
            fj.B r2 = new fj.B
            java.lang.String r3 = "NONE"
            r4 = 2
            r2.<init>(r3, r4)
            p130fj.B.NONE = r2
            fj.B[] r0 = new p130fj.B[]{r0, r1, r2}
            p130fj.B.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p130fj.B.$ENTRIES = r0
            return
    }

    public B() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p130fj.B valueOf(java.lang.String r1) {
            java.lang.Class<fj.B> r0 = p130fj.B.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            fj.B r1 = (p130fj.B) r1
            return r1
    }

    public static p130fj.B[] values() {
            fj.B[] r0 = p130fj.B.$VALUES
            java.lang.Object r0 = r0.clone()
            fj.B[] r0 = (p130fj.B[]) r0
            return r0
    }
}
