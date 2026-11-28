package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum a extends java.lang.Enum<Pj.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Pj.a[] $VALUES = null;
    public static final Pj.a DROP_LATEST = null;
    public static final Pj.a DROP_OLDEST = null;
    public static final Pj.a SUSPEND = null;

    static {
            Pj.a r0 = new Pj.a
            java.lang.String r1 = "SUSPEND"
            r2 = 0
            r0.<init>(r1, r2)
            Pj.a.SUSPEND = r0
            Pj.a r1 = new Pj.a
            java.lang.String r2 = "DROP_OLDEST"
            r3 = 1
            r1.<init>(r2, r3)
            Pj.a.DROP_OLDEST = r1
            Pj.a r2 = new Pj.a
            java.lang.String r3 = "DROP_LATEST"
            r4 = 2
            r2.<init>(r3, r4)
            Pj.a.DROP_LATEST = r2
            Pj.a[] r0 = new Pj.a[]{r0, r1, r2}
            Pj.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Pj.a.$ENTRIES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Pj.a valueOf(java.lang.String r1) {
            java.lang.Class<Pj.a> r0 = Pj.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Pj.a r1 = (Pj.a) r1
            return r1
    }

    public static Pj.a[] values() {
            Pj.a[] r0 = Pj.a.$VALUES
            java.lang.Object r0 = r0.clone()
            Pj.a[] r0 = (Pj.a[]) r0
            return r0
    }
}
