package p130fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract enum C extends java.lang.Enum<p130fj.C> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p130fj.C[] $VALUES = null;
    public static final p130fj.C HTML = null;
    public static final p130fj.C PLAIN = null;



    static {
            fj.C$b r0 = new fj.C$b
            r0.<init>()
            p130fj.C.PLAIN = r0
            fj.C$a r1 = new fj.C$a
            r1.<init>()
            p130fj.C.HTML = r1
            r2 = 2
            fj.C[] r2 = new p130fj.C[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            p130fj.C.$VALUES = r2
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r2)
            p130fj.C.$ENTRIES = r0
            return
    }

    public C() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p130fj.C valueOf(java.lang.String r1) {
            java.lang.Class<fj.C> r0 = p130fj.C.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            fj.C r1 = (p130fj.C) r1
            return r1
    }

    public static p130fj.C[] values() {
            fj.C[] r0 = p130fj.C.$VALUES
            java.lang.Object r0 = r0.clone()
            fj.C[] r0 = (p130fj.C[]) r0
            return r0
    }

    public abstract java.lang.String a(java.lang.String r1);
}
