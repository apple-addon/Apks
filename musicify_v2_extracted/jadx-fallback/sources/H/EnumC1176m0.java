package H;

/* JADX INFO: renamed from: H.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC1176m0 extends java.lang.Enum<H.EnumC1176m0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ H.EnumC1176m0[] $VALUES = null;
    public static final H.EnumC1176m0 PostExit = null;
    public static final H.EnumC1176m0 PreEnter = null;
    public static final H.EnumC1176m0 Visible = null;

    static {
            H.m0 r0 = new H.m0
            java.lang.String r1 = "PreEnter"
            r2 = 0
            r0.<init>(r1, r2)
            H.EnumC1176m0.PreEnter = r0
            H.m0 r1 = new H.m0
            java.lang.String r2 = "Visible"
            r3 = 1
            r1.<init>(r2, r3)
            H.EnumC1176m0.Visible = r1
            H.m0 r2 = new H.m0
            java.lang.String r3 = "PostExit"
            r4 = 2
            r2.<init>(r3, r4)
            H.EnumC1176m0.PostExit = r2
            H.m0[] r0 = new H.EnumC1176m0[]{r0, r1, r2}
            H.EnumC1176m0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            H.EnumC1176m0.$ENTRIES = r0
            return
    }

    public EnumC1176m0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static H.EnumC1176m0 valueOf(java.lang.String r1) {
            java.lang.Class<H.m0> r0 = H.EnumC1176m0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            H.m0 r1 = (H.EnumC1176m0) r1
            return r1
    }

    public static H.EnumC1176m0[] values() {
            H.m0[] r0 = H.EnumC1176m0.$VALUES
            java.lang.Object r0 = r0.clone()
            H.m0[] r0 = (H.EnumC1176m0[]) r0
            return r0
    }
}
