package S;

/* JADX INFO: renamed from: S.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC2098w0 extends java.lang.Enum<S.EnumC2098w0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ S.EnumC2098w0[] $VALUES = null;
    public static final S.EnumC2098w0 Horizontal = null;
    public static final S.EnumC2098w0 Vertical = null;

    static {
            S.w0 r0 = new S.w0
            java.lang.String r1 = "Horizontal"
            r2 = 0
            r0.<init>(r1, r2)
            S.EnumC2098w0.Horizontal = r0
            S.w0 r1 = new S.w0
            java.lang.String r2 = "Vertical"
            r3 = 1
            r1.<init>(r2, r3)
            S.EnumC2098w0.Vertical = r1
            S.w0[] r0 = new S.EnumC2098w0[]{r0, r1}
            S.EnumC2098w0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            S.EnumC2098w0.$ENTRIES = r0
            return
    }

    public EnumC2098w0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static S.EnumC2098w0 valueOf(java.lang.String r1) {
            java.lang.Class<S.w0> r0 = S.EnumC2098w0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            S.w0 r1 = (S.EnumC2098w0) r1
            return r1
    }

    public static S.EnumC2098w0[] values() {
            S.w0[] r0 = S.EnumC2098w0.$VALUES
            java.lang.Object r0 = r0.clone()
            S.w0[] r0 = (S.EnumC2098w0[]) r0
            return r0
    }
}
