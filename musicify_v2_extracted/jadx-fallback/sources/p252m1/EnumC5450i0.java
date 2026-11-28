package p252m1;

/* JADX INFO: renamed from: m1.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5450i0 extends java.lang.Enum<p252m1.EnumC5450i0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p252m1.EnumC5450i0[] $VALUES = null;
    public static final p252m1.EnumC5450i0 Height = null;
    public static final p252m1.EnumC5450i0 Width = null;

    static {
            m1.i0 r0 = new m1.i0
            java.lang.String r1 = "Width"
            r2 = 0
            r0.<init>(r1, r2)
            p252m1.EnumC5450i0.Width = r0
            m1.i0 r1 = new m1.i0
            java.lang.String r2 = "Height"
            r3 = 1
            r1.<init>(r2, r3)
            p252m1.EnumC5450i0.Height = r1
            m1.i0[] r0 = new p252m1.EnumC5450i0[]{r0, r1}
            p252m1.EnumC5450i0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p252m1.EnumC5450i0.$ENTRIES = r0
            return
    }

    public EnumC5450i0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p252m1.EnumC5450i0 valueOf(java.lang.String r1) {
            java.lang.Class<m1.i0> r0 = p252m1.EnumC5450i0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            m1.i0 r1 = (p252m1.EnumC5450i0) r1
            return r1
    }

    public static p252m1.EnumC5450i0[] values() {
            m1.i0[] r0 = p252m1.EnumC5450i0.$VALUES
            java.lang.Object r0 = r0.clone()
            m1.i0[] r0 = (p252m1.EnumC5450i0[]) r0
            return r0
    }
}
