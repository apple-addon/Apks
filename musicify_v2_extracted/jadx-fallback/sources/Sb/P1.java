package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum P1 extends java.lang.Enum<Sb.P1> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.P1[] $VALUES = null;
    public static final Sb.P1 Pause = null;
    public static final Sb.P1 Start = null;

    static {
            Sb.P1 r0 = new Sb.P1
            java.lang.String r1 = "Start"
            r2 = 0
            r0.<init>(r1, r2)
            Sb.P1.Start = r0
            Sb.P1 r1 = new Sb.P1
            java.lang.String r2 = "Pause"
            r3 = 1
            r1.<init>(r2, r3)
            Sb.P1.Pause = r1
            Sb.P1[] r0 = new Sb.P1[]{r0, r1}
            Sb.P1.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.P1.$ENTRIES = r0
            return
    }

    public P1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Sb.P1 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.P1> r0 = Sb.P1.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.P1 r1 = (Sb.P1) r1
            return r1
    }

    public static Sb.P1[] values() {
            Sb.P1[] r0 = Sb.P1.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.P1[] r0 = (Sb.P1[]) r0
            return r0
    }
}
