package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum d extends java.lang.Enum<Fi.d> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Fi.d[] $VALUES = null;
    public static final Fi.d CONSTRUCTOR_PARAMETER = null;
    public static final Fi.d FIELD = null;
    public static final Fi.d FILE = null;
    public static final Fi.d PROPERTY = null;
    public static final Fi.d PROPERTY_DELEGATE_FIELD = null;
    public static final Fi.d PROPERTY_GETTER = null;
    public static final Fi.d PROPERTY_SETTER = null;
    public static final Fi.d RECEIVER = null;
    public static final Fi.d SETTER_PARAMETER = null;
    private final java.lang.String renderName;

    static {
            Fi.d r0 = new Fi.d
            java.lang.String r1 = "FIELD"
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3)
            Fi.d.FIELD = r0
            Fi.d r1 = new Fi.d
            java.lang.String r2 = "FILE"
            r4 = 1
            r1.<init>(r2, r4, r3)
            Fi.d.FILE = r1
            Fi.d r2 = new Fi.d
            java.lang.String r4 = "PROPERTY"
            r5 = 2
            r2.<init>(r4, r5, r3)
            Fi.d.PROPERTY = r2
            r4 = r3
            Fi.d r3 = new Fi.d
            java.lang.String r5 = "get"
            java.lang.String r6 = "PROPERTY_GETTER"
            r7 = 3
            r3.<init>(r6, r7, r5)
            Fi.d.PROPERTY_GETTER = r3
            r5 = r4
            Fi.d r4 = new Fi.d
            java.lang.String r6 = "set"
            java.lang.String r7 = "PROPERTY_SETTER"
            r8 = 4
            r4.<init>(r7, r8, r6)
            Fi.d.PROPERTY_SETTER = r4
            r6 = r5
            Fi.d r5 = new Fi.d
            java.lang.String r7 = "RECEIVER"
            r8 = 5
            r5.<init>(r7, r8, r6)
            Fi.d.RECEIVER = r5
            Fi.d r6 = new Fi.d
            java.lang.String r7 = "param"
            java.lang.String r8 = "CONSTRUCTOR_PARAMETER"
            r9 = 6
            r6.<init>(r8, r9, r7)
            Fi.d.CONSTRUCTOR_PARAMETER = r6
            Fi.d r7 = new Fi.d
            java.lang.String r8 = "setparam"
            java.lang.String r9 = "SETTER_PARAMETER"
            r10 = 7
            r7.<init>(r9, r10, r8)
            Fi.d.SETTER_PARAMETER = r7
            Fi.d r8 = new Fi.d
            java.lang.String r9 = "delegate"
            java.lang.String r10 = "PROPERTY_DELEGATE_FIELD"
            r11 = 8
            r8.<init>(r10, r11, r9)
            Fi.d.PROPERTY_DELEGATE_FIELD = r8
            Fi.d[] r0 = new Fi.d[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            Fi.d.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Fi.d.$ENTRIES = r0
            return
    }

    public d(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            if (r3 != 0) goto Ld
            java.lang.String r1 = r0.name()
            java.lang.String r3 = Bj.a.o(r1)
        Ld:
            r0.renderName = r3
            return
    }

    public static Fi.d valueOf(java.lang.String r1) {
            java.lang.Class<Fi.d> r0 = Fi.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Fi.d r1 = (Fi.d) r1
            return r1
    }

    public static Fi.d[] values() {
            Fi.d[] r0 = Fi.d.$VALUES
            java.lang.Object r0 = r0.clone()
            Fi.d[] r0 = (Fi.d[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.renderName
            return r0
    }
}
