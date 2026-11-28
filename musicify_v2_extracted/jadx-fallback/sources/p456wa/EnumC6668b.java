package p456wa;

/* JADX INFO: renamed from: wa.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC6668b extends java.lang.Enum<p456wa.EnumC6668b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p456wa.EnumC6668b[] $VALUES = null;
    public static final p456wa.EnumC6668b DARK = null;
    public static final p456wa.EnumC6668b LIGHT = null;
    private final java.lang.String value;

    static {
            wa.b r0 = new wa.b
            java.lang.String r1 = "dark"
            java.lang.String r2 = "DARK"
            r3 = 0
            r0.<init>(r2, r3, r1)
            p456wa.EnumC6668b.DARK = r0
            wa.b r1 = new wa.b
            java.lang.String r2 = "light"
            java.lang.String r3 = "LIGHT"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p456wa.EnumC6668b.LIGHT = r1
            wa.b[] r0 = new p456wa.EnumC6668b[]{r0, r1}
            p456wa.EnumC6668b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p456wa.EnumC6668b.$ENTRIES = r0
            return
    }

    public EnumC6668b(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p456wa.EnumC6668b valueOf(java.lang.String r1) {
            java.lang.Class<wa.b> r0 = p456wa.EnumC6668b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            wa.b r1 = (p456wa.EnumC6668b) r1
            return r1
    }

    public static p456wa.EnumC6668b[] values() {
            wa.b[] r0 = p456wa.EnumC6668b.$VALUES
            java.lang.Object r0 = r0.clone()
            wa.b[] r0 = (p456wa.EnumC6668b[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }
}
