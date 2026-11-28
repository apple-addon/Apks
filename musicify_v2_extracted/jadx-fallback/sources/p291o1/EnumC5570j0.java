package p291o1;

/* JADX INFO: renamed from: o1.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5570j0 extends java.lang.Enum<p291o1.EnumC5570j0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p291o1.EnumC5570j0[] $VALUES = null;
    public static final p291o1.EnumC5570j0 Height = null;
    public static final p291o1.EnumC5570j0 Width = null;

    static {
            o1.j0 r0 = new o1.j0
            java.lang.String r1 = "Width"
            r2 = 0
            r0.<init>(r1, r2)
            p291o1.EnumC5570j0.Width = r0
            o1.j0 r1 = new o1.j0
            java.lang.String r2 = "Height"
            r3 = 1
            r1.<init>(r2, r3)
            p291o1.EnumC5570j0.Height = r1
            o1.j0[] r0 = new p291o1.EnumC5570j0[]{r0, r1}
            p291o1.EnumC5570j0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p291o1.EnumC5570j0.$ENTRIES = r0
            return
    }

    public EnumC5570j0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p291o1.EnumC5570j0 valueOf(java.lang.String r1) {
            java.lang.Class<o1.j0> r0 = p291o1.EnumC5570j0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            o1.j0 r1 = (p291o1.EnumC5570j0) r1
            return r1
    }

    public static p291o1.EnumC5570j0[] values() {
            o1.j0[] r0 = p291o1.EnumC5570j0.$VALUES
            java.lang.Object r0 = r0.clone()
            o1.j0[] r0 = (p291o1.EnumC5570j0[]) r0
            return r0
    }
}
