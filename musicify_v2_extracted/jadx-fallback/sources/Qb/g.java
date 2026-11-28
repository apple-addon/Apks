package Qb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum g extends java.lang.Enum<Qb.g> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Qb.g[] $VALUES = null;
    public static final Qb.g CANCELLED = null;
    public static final Qb.g FAILED = null;
    public static final Qb.g SUCCESS = null;

    static {
            Qb.g r0 = new Qb.g
            java.lang.String r1 = "SUCCESS"
            r2 = 0
            r0.<init>(r1, r2)
            Qb.g.SUCCESS = r0
            Qb.g r1 = new Qb.g
            java.lang.String r2 = "FAILED"
            r3 = 1
            r1.<init>(r2, r3)
            Qb.g.FAILED = r1
            Qb.g r2 = new Qb.g
            java.lang.String r3 = "CANCELLED"
            r4 = 2
            r2.<init>(r3, r4)
            Qb.g.CANCELLED = r2
            Qb.g[] r0 = new Qb.g[]{r0, r1, r2}
            Qb.g.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Qb.g.$ENTRIES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Qb.g valueOf(java.lang.String r1) {
            java.lang.Class<Qb.g> r0 = Qb.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Qb.g r1 = (Qb.g) r1
            return r1
    }

    public static Qb.g[] values() {
            Qb.g[] r0 = Qb.g.$VALUES
            java.lang.Object r0 = r0.clone()
            Qb.g[] r0 = (Qb.g[]) r0
            return r0
    }
}
