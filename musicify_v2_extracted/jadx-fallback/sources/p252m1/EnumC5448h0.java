package p252m1;

/* JADX INFO: renamed from: m1.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5448h0 extends java.lang.Enum<p252m1.EnumC5448h0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p252m1.EnumC5448h0[] $VALUES = null;
    public static final p252m1.EnumC5448h0 Max = null;
    public static final p252m1.EnumC5448h0 Min = null;

    static {
            m1.h0 r0 = new m1.h0
            java.lang.String r1 = "Min"
            r2 = 0
            r0.<init>(r1, r2)
            p252m1.EnumC5448h0.Min = r0
            m1.h0 r1 = new m1.h0
            java.lang.String r2 = "Max"
            r3 = 1
            r1.<init>(r2, r3)
            p252m1.EnumC5448h0.Max = r1
            m1.h0[] r0 = new p252m1.EnumC5448h0[]{r0, r1}
            p252m1.EnumC5448h0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p252m1.EnumC5448h0.$ENTRIES = r0
            return
    }

    public EnumC5448h0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p252m1.EnumC5448h0 valueOf(java.lang.String r1) {
            java.lang.Class<m1.h0> r0 = p252m1.EnumC5448h0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            m1.h0 r1 = (p252m1.EnumC5448h0) r1
            return r1
    }

    public static p252m1.EnumC5448h0[] values() {
            m1.h0[] r0 = p252m1.EnumC5448h0.$VALUES
            java.lang.Object r0 = r0.clone()
            m1.h0[] r0 = (p252m1.EnumC5448h0[]) r0
            return r0
    }
}
