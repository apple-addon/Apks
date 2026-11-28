package p252m1;

/* JADX INFO: renamed from: m1.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5478x extends java.lang.Enum<p252m1.EnumC5478x> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p252m1.EnumC5478x[] $VALUES = null;
    public static final p252m1.EnumC5478x Height = null;
    public static final p252m1.EnumC5478x Width = null;

    static {
            m1.x r0 = new m1.x
            java.lang.String r1 = "Width"
            r2 = 0
            r0.<init>(r1, r2)
            p252m1.EnumC5478x.Width = r0
            m1.x r1 = new m1.x
            java.lang.String r2 = "Height"
            r3 = 1
            r1.<init>(r2, r3)
            p252m1.EnumC5478x.Height = r1
            m1.x[] r0 = new p252m1.EnumC5478x[]{r0, r1}
            p252m1.EnumC5478x.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p252m1.EnumC5478x.$ENTRIES = r0
            return
    }

    public EnumC5478x() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p252m1.EnumC5478x valueOf(java.lang.String r1) {
            java.lang.Class<m1.x> r0 = p252m1.EnumC5478x.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            m1.x r1 = (p252m1.EnumC5478x) r1
            return r1
    }

    public static p252m1.EnumC5478x[] values() {
            m1.x[] r0 = p252m1.EnumC5478x.$VALUES
            java.lang.Object r0 = r0.clone()
            m1.x[] r0 = (p252m1.EnumC5478x[]) r0
            return r0
    }
}
