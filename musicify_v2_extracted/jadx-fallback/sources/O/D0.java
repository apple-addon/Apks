package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum D0 extends java.lang.Enum<O.D0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ O.D0[] $VALUES = null;
    public static final O.D0 Horizontal = null;
    public static final O.D0 Vertical = null;

    static {
            O.D0 r0 = new O.D0
            java.lang.String r1 = "Vertical"
            r2 = 0
            r0.<init>(r1, r2)
            O.D0.Vertical = r0
            O.D0 r1 = new O.D0
            java.lang.String r2 = "Horizontal"
            r3 = 1
            r1.<init>(r2, r3)
            O.D0.Horizontal = r1
            O.D0[] r0 = new O.D0[]{r0, r1}
            O.D0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            O.D0.$ENTRIES = r0
            return
    }

    public D0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static O.D0 valueOf(java.lang.String r1) {
            java.lang.Class<O.D0> r0 = O.D0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            O.D0 r1 = (O.D0) r1
            return r1
    }

    public static O.D0[] values() {
            O.D0[] r0 = O.D0.$VALUES
            java.lang.Object r0 = r0.clone()
            O.D0[] r0 = (O.D0[]) r0
            return r0
    }
}
