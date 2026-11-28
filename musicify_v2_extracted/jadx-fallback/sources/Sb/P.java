package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum P extends java.lang.Enum<Sb.P> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.P[] $VALUES = null;
    public static final Sb.P DolbyAtmos = null;
    public static final Sb.P HiResLossless = null;
    public static final Sb.P Lossless = null;
    private final int audioVariant;
    private final int contentDescription;
    private final int iconRes;
    private final java.lang.Integer labelRes;

    static {
            Sb.P r0 = new Sb.P
            r3 = 2131232303(0x7f08062f, float:1.8080711E38)
            r4 = 0
            java.lang.String r1 = "DolbyAtmos"
            r2 = 0
            r5 = 4
            r6 = 2132017716(0x7f140234, float:1.9673718E38)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Sb.P.DolbyAtmos = r0
            Sb.P r1 = new Sb.P
            r2 = 2132019177(0x7f1407e9, float:1.9676682E38)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r3 = 1
            r4 = 2131232304(0x7f080630, float:1.8080713E38)
            java.lang.String r2 = "Lossless"
            r6 = 2
            r7 = 2132017727(0x7f14023f, float:1.967374E38)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            Sb.P.Lossless = r1
            Sb.P r2 = new Sb.P
            r3 = 2132019176(0x7f1407e8, float:1.967668E38)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            r4 = 2
            r5 = 2131232304(0x7f080630, float:1.8080713E38)
            java.lang.String r3 = "HiResLossless"
            r7 = 3
            r8 = 2132017726(0x7f14023e, float:1.9673739E38)
            r2.<init>(r3, r4, r5, r6, r7, r8)
            Sb.P.HiResLossless = r2
            Sb.P[] r0 = new Sb.P[]{r0, r1, r2}
            Sb.P.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.P.$ENTRIES = r0
            return
    }

    public P(java.lang.String r1, int r2, int r3, java.lang.Integer r4, int r5, int r6) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.iconRes = r3
            r0.labelRes = r4
            r0.audioVariant = r5
            r0.contentDescription = r6
            return
    }

    public static Sb.P valueOf(java.lang.String r1) {
            java.lang.Class<Sb.P> r0 = Sb.P.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.P r1 = (Sb.P) r1
            return r1
    }

    public static Sb.P[] values() {
            Sb.P[] r0 = Sb.P.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.P[] r0 = (Sb.P[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.audioVariant
            return r0
    }

    public final int e() {
            r0 = this;
            int r0 = r0.contentDescription
            return r0
    }

    public final int g() {
            r0 = this;
            int r0 = r0.iconRes
            return r0
    }

    public final java.lang.Integer n() {
            r0 = this;
            java.lang.Integer r0 = r0.labelRes
            return r0
    }
}
