package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum g extends java.lang.Enum<Oa.g> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Oa.g[] $VALUES = null;
    public static final Oa.g CELLULAR = null;
    public static final Oa.g UNKNOWN = null;
    public static final Oa.g WIFI = null;
    public static final Oa.g WIRED = null;

    static {
            Oa.g r0 = new Oa.g
            java.lang.String r1 = "UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2)
            Oa.g.UNKNOWN = r0
            Oa.g r1 = new Oa.g
            java.lang.String r2 = "WIFI"
            r3 = 1
            r1.<init>(r2, r3)
            Oa.g.WIFI = r1
            Oa.g r2 = new Oa.g
            java.lang.String r3 = "CELLULAR"
            r4 = 2
            r2.<init>(r3, r4)
            Oa.g.CELLULAR = r2
            Oa.g r3 = new Oa.g
            java.lang.String r4 = "WIRED"
            r5 = 3
            r3.<init>(r4, r5)
            Oa.g.WIRED = r3
            Oa.g[] r0 = new Oa.g[]{r0, r1, r2, r3}
            Oa.g.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Oa.g.$ENTRIES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Oa.g valueOf(java.lang.String r1) {
            java.lang.Class<Oa.g> r0 = Oa.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Oa.g r1 = (Oa.g) r1
            return r1
    }

    public static Oa.g[] values() {
            Oa.g[] r0 = Oa.g.$VALUES
            java.lang.Object r0 = r0.clone()
            Oa.g[] r0 = (Oa.g[]) r0
            return r0
    }
}
