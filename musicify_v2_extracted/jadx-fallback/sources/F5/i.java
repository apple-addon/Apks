package F5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum i extends java.lang.Enum<F5.i> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ F5.i[] $VALUES = null;
    public static final F5.i LOG = null;
    public static final F5.i QUIET = null;
    public static final F5.i STRICT = null;

    static {
            F5.i r0 = new F5.i
            java.lang.String r1 = "STRICT"
            r2 = 0
            r0.<init>(r1, r2)
            F5.i.STRICT = r0
            F5.i r1 = new F5.i
            java.lang.String r2 = "LOG"
            r3 = 1
            r1.<init>(r2, r3)
            F5.i.LOG = r1
            F5.i r2 = new F5.i
            java.lang.String r3 = "QUIET"
            r4 = 2
            r2.<init>(r3, r4)
            F5.i.QUIET = r2
            F5.i[] r0 = new F5.i[]{r0, r1, r2}
            F5.i.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            F5.i.$ENTRIES = r0
            return
    }

    public i() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static F5.i valueOf(java.lang.String r1) {
            java.lang.Class<F5.i> r0 = F5.i.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            F5.i r1 = (F5.i) r1
            return r1
    }

    public static F5.i[] values() {
            F5.i[] r0 = F5.i.$VALUES
            java.lang.Object r0 = r0.clone()
            F5.i[] r0 = (F5.i[]) r0
            return r0
    }
}
