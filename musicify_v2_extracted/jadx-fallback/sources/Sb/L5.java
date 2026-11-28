package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum L5 extends java.lang.Enum<Sb.L5> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.L5[] $VALUES = null;
    public static final Sb.L5 Divider = null;
    public static final Sb.L5 Leading = null;
    public static final Sb.L5 Main = null;
    public static final Sb.L5 Trailing = null;

    static {
            Sb.L5 r0 = new Sb.L5
            java.lang.String r1 = "Leading"
            r2 = 0
            r0.<init>(r1, r2)
            Sb.L5.Leading = r0
            Sb.L5 r1 = new Sb.L5
            java.lang.String r2 = "Main"
            r3 = 1
            r1.<init>(r2, r3)
            Sb.L5.Main = r1
            Sb.L5 r2 = new Sb.L5
            java.lang.String r3 = "Trailing"
            r4 = 2
            r2.<init>(r3, r4)
            Sb.L5.Trailing = r2
            Sb.L5 r3 = new Sb.L5
            java.lang.String r4 = "Divider"
            r5 = 3
            r3.<init>(r4, r5)
            Sb.L5.Divider = r3
            Sb.L5[] r0 = new Sb.L5[]{r0, r1, r2, r3}
            Sb.L5.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.L5.$ENTRIES = r0
            return
    }

    public L5() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Sb.L5 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.L5> r0 = Sb.L5.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.L5 r1 = (Sb.L5) r1
            return r1
    }

    public static Sb.L5[] values() {
            Sb.L5[] r0 = Sb.L5.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.L5[] r0 = (Sb.L5[]) r0
            return r0
    }
}
