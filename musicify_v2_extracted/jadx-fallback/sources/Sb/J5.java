package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum J5 extends java.lang.Enum<Sb.J5> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.J5[] $VALUES = null;
    public static final Sb.J5 Highlighted = null;
    public static final Sb.J5 Regular = null;
    public static final Sb.J5 Selected = null;

    static {
            Sb.J5 r0 = new Sb.J5
            java.lang.String r1 = "Regular"
            r2 = 0
            r0.<init>(r1, r2)
            Sb.J5.Regular = r0
            Sb.J5 r1 = new Sb.J5
            java.lang.String r2 = "Highlighted"
            r3 = 1
            r1.<init>(r2, r3)
            Sb.J5.Highlighted = r1
            Sb.J5 r2 = new Sb.J5
            java.lang.String r3 = "Selected"
            r4 = 2
            r2.<init>(r3, r4)
            Sb.J5.Selected = r2
            Sb.J5[] r0 = new Sb.J5[]{r0, r1, r2}
            Sb.J5.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.J5.$ENTRIES = r0
            return
    }

    public J5() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Sb.J5 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.J5> r0 = Sb.J5.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.J5 r1 = (Sb.J5) r1
            return r1
    }

    public static Sb.J5[] values() {
            Sb.J5[] r0 = Sb.J5.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.J5[] r0 = (Sb.J5[]) r0
            return r0
    }
}
