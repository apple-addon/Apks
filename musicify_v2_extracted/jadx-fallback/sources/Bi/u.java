package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum u extends java.lang.Enum<Bi.u> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Bi.u[] $VALUES = null;
    public static final Bi.u UBYTEARRAY = null;
    public static final Bi.u UINTARRAY = null;
    public static final Bi.u ULONGARRAY = null;
    public static final Bi.u USHORTARRAY = null;
    private final p087dj.b classId;
    private final p087dj.f typeName;

    static {
            Bi.u r0 = new Bi.u
            java.lang.String r1 = "kotlin/UByteArray"
            r2 = 0
            dj.b r1 = dj.b.a.a(r1, r2)
            java.lang.String r3 = "UBYTEARRAY"
            r0.<init>(r3, r2, r1)
            Bi.u.UBYTEARRAY = r0
            Bi.u r1 = new Bi.u
            java.lang.String r3 = "kotlin/UShortArray"
            dj.b r3 = dj.b.a.a(r3, r2)
            java.lang.String r4 = "USHORTARRAY"
            r5 = 1
            r1.<init>(r4, r5, r3)
            Bi.u.USHORTARRAY = r1
            Bi.u r3 = new Bi.u
            java.lang.String r4 = "kotlin/UIntArray"
            dj.b r4 = dj.b.a.a(r4, r2)
            java.lang.String r5 = "UINTARRAY"
            r6 = 2
            r3.<init>(r5, r6, r4)
            Bi.u.UINTARRAY = r3
            Bi.u r4 = new Bi.u
            java.lang.String r5 = "kotlin/ULongArray"
            dj.b r2 = dj.b.a.a(r5, r2)
            java.lang.String r5 = "ULONGARRAY"
            r6 = 3
            r4.<init>(r5, r6, r2)
            Bi.u.ULONGARRAY = r4
            Bi.u[] r0 = new Bi.u[]{r0, r1, r3, r4}
            Bi.u.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Bi.u.$ENTRIES = r0
            return
    }

    public u(java.lang.String r1, int r2, p087dj.b r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.classId = r3
            dj.f r1 = r3.f()
            r0.typeName = r1
            return
    }

    public static Bi.u valueOf(java.lang.String r1) {
            java.lang.Class<Bi.u> r0 = Bi.u.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Bi.u r1 = (Bi.u) r1
            return r1
    }

    public static Bi.u[] values() {
            Bi.u[] r0 = Bi.u.$VALUES
            java.lang.Object r0 = r0.clone()
            Bi.u[] r0 = (Bi.u[]) r0
            return r0
    }

    public final p087dj.f a() {
            r0 = this;
            dj.f r0 = r0.typeName
            return r0
    }
}
