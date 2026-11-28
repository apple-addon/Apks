package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum g extends java.lang.Enum<K1.g> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ K1.g[] $VALUES = null;
    public static final K1.g Ltr = null;
    public static final K1.g Rtl = null;

    static {
            K1.g r0 = new K1.g
            java.lang.String r1 = "Ltr"
            r2 = 0
            r0.<init>(r1, r2)
            K1.g.Ltr = r0
            K1.g r1 = new K1.g
            java.lang.String r2 = "Rtl"
            r3 = 1
            r1.<init>(r2, r3)
            K1.g.Rtl = r1
            K1.g[] r0 = new K1.g[]{r0, r1}
            K1.g.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            K1.g.$ENTRIES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static K1.g valueOf(java.lang.String r1) {
            java.lang.Class<K1.g> r0 = K1.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            K1.g r1 = (K1.g) r1
            return r1
    }

    public static K1.g[] values() {
            K1.g[] r0 = K1.g.$VALUES
            java.lang.Object r0 = r0.clone()
            K1.g[] r0 = (K1.g[]) r0
            return r0
    }
}
