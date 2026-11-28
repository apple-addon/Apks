package Ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum a extends java.lang.Enum<Ub.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ub.a[] $VALUES = null;
    public static final Ub.a REVEAL = null;
    public static final Ub.a SHIMMER = null;
    public static final Ub.a STATIC = null;

    static {
            Ub.a r0 = new Ub.a
            java.lang.String r1 = "STATIC"
            r2 = 0
            r0.<init>(r1, r2)
            Ub.a.STATIC = r0
            Ub.a r1 = new Ub.a
            java.lang.String r2 = "SHIMMER"
            r3 = 1
            r1.<init>(r2, r3)
            Ub.a.SHIMMER = r1
            Ub.a r2 = new Ub.a
            java.lang.String r3 = "REVEAL"
            r4 = 2
            r2.<init>(r3, r4)
            Ub.a.REVEAL = r2
            Ub.a[] r0 = new Ub.a[]{r0, r1, r2}
            Ub.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ub.a.$ENTRIES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ub.a valueOf(java.lang.String r1) {
            java.lang.Class<Ub.a> r0 = Ub.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ub.a r1 = (Ub.a) r1
            return r1
    }

    public static Ub.a[] values() {
            Ub.a[] r0 = Ub.a.$VALUES
            java.lang.Object r0 = r0.clone()
            Ub.a[] r0 = (Ub.a[]) r0
            return r0
    }
}
