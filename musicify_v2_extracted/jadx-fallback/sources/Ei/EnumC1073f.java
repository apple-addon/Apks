package Ei;

/* JADX INFO: renamed from: Ei.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC1073f extends java.lang.Enum<Ei.EnumC1073f> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ei.EnumC1073f[] $VALUES = null;
    public static final Ei.EnumC1073f ANNOTATION_CLASS = null;
    public static final Ei.EnumC1073f CLASS = null;
    public static final Ei.EnumC1073f ENUM_CLASS = null;
    public static final Ei.EnumC1073f ENUM_ENTRY = null;
    public static final Ei.EnumC1073f INTERFACE = null;
    public static final Ei.EnumC1073f OBJECT = null;
    private final java.lang.String codeRepresentation;

    static {
            Ei.f r0 = new Ei.f
            java.lang.String r1 = "class"
            java.lang.String r2 = "CLASS"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Ei.EnumC1073f.CLASS = r0
            Ei.f r1 = new Ei.f
            java.lang.String r2 = "interface"
            java.lang.String r3 = "INTERFACE"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Ei.EnumC1073f.INTERFACE = r1
            Ei.f r2 = new Ei.f
            java.lang.String r3 = "enum class"
            java.lang.String r4 = "ENUM_CLASS"
            r5 = 2
            r2.<init>(r4, r5, r3)
            Ei.EnumC1073f.ENUM_CLASS = r2
            Ei.f r3 = new Ei.f
            r4 = 0
            java.lang.String r5 = "ENUM_ENTRY"
            r6 = 3
            r3.<init>(r5, r6, r4)
            Ei.EnumC1073f.ENUM_ENTRY = r3
            Ei.f r4 = new Ei.f
            java.lang.String r5 = "annotation class"
            java.lang.String r6 = "ANNOTATION_CLASS"
            r7 = 4
            r4.<init>(r6, r7, r5)
            Ei.EnumC1073f.ANNOTATION_CLASS = r4
            Ei.f r5 = new Ei.f
            java.lang.String r6 = "object"
            java.lang.String r7 = "OBJECT"
            r8 = 5
            r5.<init>(r7, r8, r6)
            Ei.EnumC1073f.OBJECT = r5
            Ei.f[] r0 = new Ei.EnumC1073f[]{r0, r1, r2, r3, r4, r5}
            Ei.EnumC1073f.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ei.EnumC1073f.$ENTRIES = r0
            return
    }

    public EnumC1073f(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.codeRepresentation = r3
            return
    }

    public static Ei.EnumC1073f valueOf(java.lang.String r1) {
            java.lang.Class<Ei.f> r0 = Ei.EnumC1073f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ei.f r1 = (Ei.EnumC1073f) r1
            return r1
    }

    public static Ei.EnumC1073f[] values() {
            Ei.f[] r0 = Ei.EnumC1073f.$VALUES
            java.lang.Object r0 = r0.clone()
            Ei.f[] r0 = (Ei.EnumC1073f[]) r0
            return r0
    }

    public final boolean a() {
            r1 = this;
            Ei.f r0 = Ei.EnumC1073f.OBJECT
            if (r1 == r0) goto Lb
            Ei.f r0 = Ei.EnumC1073f.ENUM_ENTRY
            if (r1 != r0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }
}
