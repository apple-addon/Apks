package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum F extends java.lang.Enum<Ni.F> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ni.F[] $VALUES = null;
    public static final Ni.F.a Companion = null;
    public static final Ni.F IGNORE = null;
    public static final Ni.F STRICT = null;
    public static final Ni.F WARN = null;
    private final java.lang.String description;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            Ni.F r0 = new Ni.F
            java.lang.String r1 = "ignore"
            java.lang.String r2 = "IGNORE"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Ni.F.IGNORE = r0
            Ni.F r1 = new Ni.F
            java.lang.String r2 = "warn"
            java.lang.String r3 = "WARN"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Ni.F.WARN = r1
            Ni.F r2 = new Ni.F
            java.lang.String r3 = "strict"
            java.lang.String r4 = "STRICT"
            r5 = 2
            r2.<init>(r4, r5, r3)
            Ni.F.STRICT = r2
            Ni.F[] r0 = new Ni.F[]{r0, r1, r2}
            Ni.F.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ni.F.$ENTRIES = r0
            Ni.F$a r0 = new Ni.F$a
            r0.<init>()
            Ni.F.Companion = r0
            return
    }

    public F(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.description = r3
            return
    }

    public static Ni.F valueOf(java.lang.String r1) {
            java.lang.Class<Ni.F> r0 = Ni.F.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ni.F r1 = (Ni.F) r1
            return r1
    }

    public static Ni.F[] values() {
            Ni.F[] r0 = Ni.F.$VALUES
            java.lang.Object r0 = r0.clone()
            Ni.F[] r0 = (Ni.F[]) r0
            return r0
    }

    public final java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.description
            return r0
    }
}
