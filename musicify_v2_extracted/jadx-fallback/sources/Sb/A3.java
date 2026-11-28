package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum A3 extends java.lang.Enum<Sb.A3> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.A3[] $VALUES = null;
    public static final Sb.A3 FavoriteIcon = null;
    public static final Sb.A3 None = null;
    public static final Sb.A3 PopularityIcon = null;

    static {
            Sb.A3 r0 = new Sb.A3
            java.lang.String r1 = "None"
            r2 = 0
            r0.<init>(r1, r2)
            Sb.A3.None = r0
            Sb.A3 r1 = new Sb.A3
            java.lang.String r2 = "PopularityIcon"
            r3 = 1
            r1.<init>(r2, r3)
            Sb.A3.PopularityIcon = r1
            Sb.A3 r2 = new Sb.A3
            java.lang.String r3 = "FavoriteIcon"
            r4 = 2
            r2.<init>(r3, r4)
            Sb.A3.FavoriteIcon = r2
            Sb.A3[] r0 = new Sb.A3[]{r0, r1, r2}
            Sb.A3.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.A3.$ENTRIES = r0
            return
    }

    public A3() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Sb.A3 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.A3> r0 = Sb.A3.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.A3 r1 = (Sb.A3) r1
            return r1
    }

    public static Sb.A3[] values() {
            Sb.A3[] r0 = Sb.A3.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.A3[] r0 = (Sb.A3[]) r0
            return r0
    }
}
