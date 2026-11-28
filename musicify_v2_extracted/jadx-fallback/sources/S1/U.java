package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum U extends java.lang.Enum<S1.U> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ S1.U[] $VALUES = null;
    public static final S1.U Inherit = null;
    public static final S1.U SecureOff = null;
    public static final S1.U SecureOn = null;

    static {
            S1.U r0 = new S1.U
            java.lang.String r1 = "Inherit"
            r2 = 0
            r0.<init>(r1, r2)
            S1.U.Inherit = r0
            S1.U r1 = new S1.U
            java.lang.String r2 = "SecureOn"
            r3 = 1
            r1.<init>(r2, r3)
            S1.U.SecureOn = r1
            S1.U r2 = new S1.U
            java.lang.String r3 = "SecureOff"
            r4 = 2
            r2.<init>(r3, r4)
            S1.U.SecureOff = r2
            S1.U[] r0 = new S1.U[]{r0, r1, r2}
            S1.U.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            S1.U.$ENTRIES = r0
            return
    }

    public U() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static S1.U valueOf(java.lang.String r1) {
            java.lang.Class<S1.U> r0 = S1.U.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            S1.U r1 = (S1.U) r1
            return r1
    }

    public static S1.U[] values() {
            S1.U[] r0 = S1.U.$VALUES
            java.lang.Object r0 = r0.clone()
            S1.U[] r0 = (S1.U[]) r0
            return r0
    }
}
