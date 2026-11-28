package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum f extends java.lang.Enum<p457wb.f> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p457wb.f[] $VALUES = null;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public static final p457wb.f f82253V1 = null;
    public static final p457wb.f V1_5_Allways = null;
    public static final p457wb.f V1_5_Automatic = null;

    /* JADX INFO: renamed from: V3, reason: collision with root package name */
    public static final p457wb.f f82254V3 = null;

    static {
            wb.f r0 = new wb.f
            java.lang.String r1 = "V1"
            r2 = 0
            r0.<init>(r1, r2)
            p457wb.f.f82253V1 = r0
            wb.f r1 = new wb.f
            java.lang.String r2 = "V1_5_Allways"
            r3 = 1
            r1.<init>(r2, r3)
            p457wb.f.V1_5_Allways = r1
            wb.f r2 = new wb.f
            java.lang.String r3 = "V1_5_Automatic"
            r4 = 2
            r2.<init>(r3, r4)
            p457wb.f.V1_5_Automatic = r2
            wb.f r3 = new wb.f
            java.lang.String r4 = "V3"
            r5 = 3
            r3.<init>(r4, r5)
            p457wb.f.f82254V3 = r3
            wb.f[] r0 = new p457wb.f[]{r0, r1, r2, r3}
            p457wb.f.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p457wb.f.$ENTRIES = r0
            return
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p457wb.f valueOf(java.lang.String r1) {
            java.lang.Class<wb.f> r0 = p457wb.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            wb.f r1 = (p457wb.f) r1
            return r1
    }

    public static p457wb.f[] values() {
            wb.f[] r0 = p457wb.f.$VALUES
            java.lang.Object r0 = r0.clone()
            wb.f[] r0 = (p457wb.f[]) r0
            return r0
    }
}
