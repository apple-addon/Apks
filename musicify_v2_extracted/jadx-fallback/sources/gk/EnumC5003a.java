package gk;

/* JADX INFO: renamed from: gk.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC5003a extends java.lang.Enum<gk.EnumC5003a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ gk.EnumC5003a[] $VALUES = null;
    public static final gk.EnumC5003a ALL_JSON_OBJECTS = null;
    public static final gk.EnumC5003a NONE = null;
    public static final gk.EnumC5003a POLYMORPHIC = null;

    static {
            gk.a r0 = new gk.a
            java.lang.String r1 = "NONE"
            r2 = 0
            r0.<init>(r1, r2)
            gk.EnumC5003a.NONE = r0
            gk.a r1 = new gk.a
            java.lang.String r2 = "ALL_JSON_OBJECTS"
            r3 = 1
            r1.<init>(r2, r3)
            gk.EnumC5003a.ALL_JSON_OBJECTS = r1
            gk.a r2 = new gk.a
            java.lang.String r3 = "POLYMORPHIC"
            r4 = 2
            r2.<init>(r3, r4)
            gk.EnumC5003a.POLYMORPHIC = r2
            gk.a[] r0 = new gk.EnumC5003a[]{r0, r1, r2}
            gk.EnumC5003a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            gk.EnumC5003a.$ENTRIES = r0
            return
    }

    public EnumC5003a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static gk.EnumC5003a valueOf(java.lang.String r1) {
            java.lang.Class<gk.a> r0 = gk.EnumC5003a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            gk.a r1 = (gk.EnumC5003a) r1
            return r1
    }

    public static gk.EnumC5003a[] values() {
            gk.a[] r0 = gk.EnumC5003a.$VALUES
            java.lang.Object r0 = r0.clone()
            gk.a[] r0 = (gk.EnumC5003a[]) r0
            return r0
    }
}
