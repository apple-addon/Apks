package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum n extends java.lang.Enum<O1.n> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ O1.n[] $VALUES = null;
    public static final O1.n Ltr = null;
    public static final O1.n Rtl = null;

    static {
            O1.n r0 = new O1.n
            java.lang.String r1 = "Ltr"
            r2 = 0
            r0.<init>(r1, r2)
            O1.n.Ltr = r0
            O1.n r1 = new O1.n
            java.lang.String r2 = "Rtl"
            r3 = 1
            r1.<init>(r2, r3)
            O1.n.Rtl = r1
            O1.n[] r0 = new O1.n[]{r0, r1}
            O1.n.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            O1.n.$ENTRIES = r0
            return
    }

    public n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static O1.n valueOf(java.lang.String r1) {
            java.lang.Class<O1.n> r0 = O1.n.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            O1.n r1 = (O1.n) r1
            return r1
    }

    public static O1.n[] values() {
            O1.n[] r0 = O1.n.$VALUES
            java.lang.Object r0 = r0.clone()
            O1.n[] r0 = (O1.n[]) r0
            return r0
    }
}
