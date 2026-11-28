package gk;

/* JADX INFO: renamed from: gk.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC5004b extends java.lang.Enum<gk.EnumC5004b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ gk.EnumC5004b[] $VALUES = null;
    public static final gk.EnumC5004b ARRAY_WRAPPED = null;
    public static final gk.EnumC5004b AUTO_DETECT = null;
    public static final gk.EnumC5004b WHITESPACE_SEPARATED = null;

    static {
            gk.b r0 = new gk.b
            java.lang.String r1 = "WHITESPACE_SEPARATED"
            r2 = 0
            r0.<init>(r1, r2)
            gk.EnumC5004b.WHITESPACE_SEPARATED = r0
            gk.b r1 = new gk.b
            java.lang.String r2 = "ARRAY_WRAPPED"
            r3 = 1
            r1.<init>(r2, r3)
            gk.EnumC5004b.ARRAY_WRAPPED = r1
            gk.b r2 = new gk.b
            java.lang.String r3 = "AUTO_DETECT"
            r4 = 2
            r2.<init>(r3, r4)
            gk.EnumC5004b.AUTO_DETECT = r2
            gk.b[] r0 = new gk.EnumC5004b[]{r0, r1, r2}
            gk.EnumC5004b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            gk.EnumC5004b.$ENTRIES = r0
            return
    }

    public EnumC5004b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static gk.EnumC5004b valueOf(java.lang.String r1) {
            java.lang.Class<gk.b> r0 = gk.EnumC5004b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            gk.b r1 = (gk.EnumC5004b) r1
            return r1
    }

    public static gk.EnumC5004b[] values() {
            gk.b[] r0 = gk.EnumC5004b.$VALUES
            java.lang.Object r0 = r0.clone()
            gk.b[] r0 = (gk.EnumC5004b[]) r0
            return r0
    }
}
