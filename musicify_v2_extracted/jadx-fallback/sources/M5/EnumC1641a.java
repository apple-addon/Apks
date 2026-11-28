package M5;

/* JADX INFO: renamed from: M5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC1641a extends java.lang.Enum<M5.EnumC1641a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ M5.EnumC1641a[] $VALUES = null;
    public static final M5.EnumC1641a EXPONENTIAL = null;
    public static final M5.EnumC1641a LINEAR = null;

    static {
            M5.a r0 = new M5.a
            java.lang.String r1 = "EXPONENTIAL"
            r2 = 0
            r0.<init>(r1, r2)
            M5.EnumC1641a.EXPONENTIAL = r0
            M5.a r1 = new M5.a
            java.lang.String r2 = "LINEAR"
            r3 = 1
            r1.<init>(r2, r3)
            M5.EnumC1641a.LINEAR = r1
            M5.a[] r0 = new M5.EnumC1641a[]{r0, r1}
            M5.EnumC1641a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            M5.EnumC1641a.$ENTRIES = r0
            return
    }

    public EnumC1641a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static M5.EnumC1641a valueOf(java.lang.String r1) {
            java.lang.Class<M5.a> r0 = M5.EnumC1641a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            M5.a r1 = (M5.EnumC1641a) r1
            return r1
    }

    public static M5.EnumC1641a[] values() {
            M5.a[] r0 = M5.EnumC1641a.$VALUES
            java.lang.Object r0 = r0.clone()
            M5.a[] r0 = (M5.EnumC1641a[]) r0
            return r0
    }
}
