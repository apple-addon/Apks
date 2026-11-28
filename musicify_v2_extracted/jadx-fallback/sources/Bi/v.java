package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum v extends java.lang.Enum<Bi.v> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Bi.v[] $VALUES = null;
    public static final Bi.v UBYTE = null;
    public static final Bi.v UINT = null;
    public static final Bi.v ULONG = null;
    public static final Bi.v USHORT = null;
    private final p087dj.b arrayClassId;
    private final p087dj.b classId;
    private final p087dj.f typeName;

    static {
            Bi.v r0 = new Bi.v
            java.lang.String r1 = "kotlin/UByte"
            r2 = 0
            dj.b r1 = dj.b.a.a(r1, r2)
            java.lang.String r3 = "UBYTE"
            r0.<init>(r3, r2, r1)
            Bi.v.UBYTE = r0
            Bi.v r1 = new Bi.v
            java.lang.String r3 = "kotlin/UShort"
            dj.b r3 = dj.b.a.a(r3, r2)
            java.lang.String r4 = "USHORT"
            r5 = 1
            r1.<init>(r4, r5, r3)
            Bi.v.USHORT = r1
            Bi.v r3 = new Bi.v
            java.lang.String r4 = "kotlin/UInt"
            dj.b r4 = dj.b.a.a(r4, r2)
            java.lang.String r5 = "UINT"
            r6 = 2
            r3.<init>(r5, r6, r4)
            Bi.v.UINT = r3
            Bi.v r4 = new Bi.v
            java.lang.String r5 = "kotlin/ULong"
            dj.b r2 = dj.b.a.a(r5, r2)
            java.lang.String r5 = "ULONG"
            r6 = 3
            r4.<init>(r5, r6, r2)
            Bi.v.ULONG = r4
            Bi.v[] r0 = new Bi.v[]{r0, r1, r3, r4}
            Bi.v.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Bi.v.$ENTRIES = r0
            return
    }

    public v(java.lang.String r2, int r3, p087dj.b r4) {
            r1 = this;
            r1.<init>(r2, r3)
            r1.classId = r4
            dj.f r2 = r4.f()
            r1.typeName = r2
            dj.b r3 = new dj.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r2.e()
            r0.append(r2)
            java.lang.String r2 = "Array"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            dj.f r2 = p087dj.f.o(r2)
            dj.c r4 = r4.f56893a
            r3.<init>(r4, r2)
            r1.arrayClassId = r3
            return
    }

    public static Bi.v valueOf(java.lang.String r1) {
            java.lang.Class<Bi.v> r0 = Bi.v.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Bi.v r1 = (Bi.v) r1
            return r1
    }

    public static Bi.v[] values() {
            Bi.v[] r0 = Bi.v.$VALUES
            java.lang.Object r0 = r0.clone()
            Bi.v[] r0 = (Bi.v[]) r0
            return r0
    }

    public final p087dj.b a() {
            r0 = this;
            dj.b r0 = r0.arrayClassId
            return r0
    }

    public final p087dj.b e() {
            r0 = this;
            dj.b r0 = r0.classId
            return r0
    }

    public final p087dj.f g() {
            r0 = this;
            dj.f r0 = r0.typeName
            return r0
    }
}
