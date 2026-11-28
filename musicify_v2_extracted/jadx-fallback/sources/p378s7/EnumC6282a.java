package p378s7;

/* JADX INFO: renamed from: s7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum EnumC6282a extends java.lang.Enum<p378s7.EnumC6282a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p378s7.EnumC6282a[] $VALUES = null;
    public static final p378s7.EnumC6282a Overlay = null;
    public static final p378s7.EnumC6282a Stacked = null;

    static {
            s7.a r0 = new s7.a
            java.lang.String r1 = "Stacked"
            r2 = 0
            r0.<init>(r1, r2)
            p378s7.EnumC6282a.Stacked = r0
            s7.a r1 = new s7.a
            java.lang.String r2 = "Overlay"
            r3 = 1
            r1.<init>(r2, r3)
            p378s7.EnumC6282a.Overlay = r1
            s7.a[] r0 = new p378s7.EnumC6282a[]{r0, r1}
            p378s7.EnumC6282a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p378s7.EnumC6282a.$ENTRIES = r0
            return
    }

    public EnumC6282a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p378s7.EnumC6282a valueOf(java.lang.String r1) {
            java.lang.Class<s7.a> r0 = p378s7.EnumC6282a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            s7.a r1 = (p378s7.EnumC6282a) r1
            return r1
    }

    public static p378s7.EnumC6282a[] values() {
            s7.a[] r0 = p378s7.EnumC6282a.$VALUES
            java.lang.Object r0 = r0.clone()
            s7.a[] r0 = (p378s7.EnumC6282a[]) r0
            return r0
    }
}
