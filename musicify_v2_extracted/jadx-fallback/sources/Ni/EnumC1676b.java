package Ni;

/* JADX INFO: renamed from: Ni.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC1676b extends java.lang.Enum<Ni.EnumC1676b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ni.EnumC1676b[] $VALUES = null;
    public static final Ni.EnumC1676b FIELD = null;
    public static final Ni.EnumC1676b METHOD_RETURN_TYPE = null;
    public static final Ni.EnumC1676b TYPE_PARAMETER = null;
    public static final Ni.EnumC1676b TYPE_PARAMETER_BOUNDS = null;
    public static final Ni.EnumC1676b TYPE_USE = null;
    public static final Ni.EnumC1676b VALUE_PARAMETER = null;
    private final java.lang.String javaTarget;

    static {
            Ni.b r0 = new Ni.b
            java.lang.String r1 = "METHOD"
            java.lang.String r2 = "METHOD_RETURN_TYPE"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Ni.EnumC1676b.METHOD_RETURN_TYPE = r0
            Ni.b r1 = new Ni.b
            java.lang.String r2 = "PARAMETER"
            java.lang.String r3 = "VALUE_PARAMETER"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Ni.EnumC1676b.VALUE_PARAMETER = r1
            Ni.b r2 = new Ni.b
            java.lang.String r3 = "FIELD"
            r4 = 2
            r2.<init>(r3, r4, r3)
            Ni.EnumC1676b.FIELD = r2
            Ni.b r3 = new Ni.b
            java.lang.String r4 = "TYPE_USE"
            r5 = 3
            r3.<init>(r4, r5, r4)
            Ni.EnumC1676b.TYPE_USE = r3
            r5 = r4
            Ni.b r4 = new Ni.b
            java.lang.String r6 = "TYPE_PARAMETER_BOUNDS"
            r7 = 4
            r4.<init>(r6, r7, r5)
            Ni.EnumC1676b.TYPE_PARAMETER_BOUNDS = r4
            Ni.b r5 = new Ni.b
            java.lang.String r6 = "TYPE_PARAMETER"
            r7 = 5
            r5.<init>(r6, r7, r6)
            Ni.EnumC1676b.TYPE_PARAMETER = r5
            Ni.b[] r0 = new Ni.EnumC1676b[]{r0, r1, r2, r3, r4, r5}
            Ni.EnumC1676b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ni.EnumC1676b.$ENTRIES = r0
            return
    }

    public EnumC1676b(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.javaTarget = r3
            return
    }

    public static Ni.EnumC1676b valueOf(java.lang.String r1) {
            java.lang.Class<Ni.b> r0 = Ni.EnumC1676b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ni.b r1 = (Ni.EnumC1676b) r1
            return r1
    }

    public static Ni.EnumC1676b[] values() {
            Ni.b[] r0 = Ni.EnumC1676b.$VALUES
            java.lang.Object r0 = r0.clone()
            Ni.b[] r0 = (Ni.EnumC1676b[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.javaTarget
            return r0
    }
}
