package Q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum e extends java.lang.Enum<Q0.e> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Q0.e[] $VALUES = null;
    public static final Q0.e VIEW_APPEAR = null;
    public static final Q0.e VIEW_DISAPPEAR = null;

    static {
            Q0.e r0 = new Q0.e
            java.lang.String r1 = "VIEW_APPEAR"
            r2 = 0
            r0.<init>(r1, r2)
            Q0.e.VIEW_APPEAR = r0
            Q0.e r1 = new Q0.e
            java.lang.String r2 = "VIEW_DISAPPEAR"
            r3 = 1
            r1.<init>(r2, r3)
            Q0.e.VIEW_DISAPPEAR = r1
            Q0.e[] r0 = new Q0.e[]{r0, r1}
            Q0.e.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Q0.e.$ENTRIES = r0
            return
    }

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Q0.e valueOf(java.lang.String r1) {
            java.lang.Class<Q0.e> r0 = Q0.e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Q0.e r1 = (Q0.e) r1
            return r1
    }

    public static Q0.e[] values() {
            Q0.e[] r0 = Q0.e.$VALUES
            java.lang.Object r0 = r0.clone()
            Q0.e[] r0 = (Q0.e[]) r0
            return r0
    }
}
