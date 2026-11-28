package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum O1 extends java.lang.Enum<Sb.O1> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.O1[] $VALUES = null;
    public static final Sb.O1 ExternalSurface = null;
    public static final Sb.O1 PlainTexture = null;

    static {
            Sb.O1 r0 = new Sb.O1
            java.lang.String r1 = "ExternalSurface"
            r2 = 0
            r0.<init>(r1, r2)
            Sb.O1.ExternalSurface = r0
            Sb.O1 r1 = new Sb.O1
            java.lang.String r2 = "PlainTexture"
            r3 = 1
            r1.<init>(r2, r3)
            Sb.O1.PlainTexture = r1
            Sb.O1[] r0 = new Sb.O1[]{r0, r1}
            Sb.O1.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.O1.$ENTRIES = r0
            return
    }

    public O1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Sb.O1 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.O1> r0 = Sb.O1.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.O1 r1 = (Sb.O1) r1
            return r1
    }

    public static Sb.O1[] values() {
            Sb.O1[] r0 = Sb.O1.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.O1[] r0 = (Sb.O1[]) r0
            return r0
    }
}
