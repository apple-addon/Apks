package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum C4 extends java.lang.Enum<Sb.C4> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.C4[] $VALUES = null;
    public static final Sb.C4 End = null;
    public static final Sb.C4 Neutral = null;
    public static final Sb.C4 Start = null;

    static {
            Sb.C4 r0 = new Sb.C4
            java.lang.String r1 = "Start"
            r2 = 0
            r0.<init>(r1, r2)
            Sb.C4.Start = r0
            Sb.C4 r1 = new Sb.C4
            java.lang.String r2 = "Neutral"
            r3 = 1
            r1.<init>(r2, r3)
            Sb.C4.Neutral = r1
            Sb.C4 r2 = new Sb.C4
            java.lang.String r3 = "End"
            r4 = 2
            r2.<init>(r3, r4)
            Sb.C4.End = r2
            Sb.C4[] r0 = new Sb.C4[]{r0, r1, r2}
            Sb.C4.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.C4.$ENTRIES = r0
            return
    }

    public C4() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Sb.C4 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.C4> r0 = Sb.C4.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.C4 r1 = (Sb.C4) r1
            return r1
    }

    public static Sb.C4[] values() {
            Sb.C4[] r0 = Sb.C4.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.C4[] r0 = (Sb.C4[]) r0
            return r0
    }
}
