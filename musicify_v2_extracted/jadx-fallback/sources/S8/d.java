package S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum d extends java.lang.Enum<S8.d> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ S8.d[] $VALUES = null;
    public static final S8.d High = null;
    public static final S8.d Low = null;
    public static final S8.d Medium = null;
    private final int value;

    static {
            S8.d r0 = new S8.d
            r1 = 1379922824(0x523ff388, float:2.0610613E11)
            java.lang.String r2 = "Low"
            r3 = 0
            r0.<init>(r2, r3, r1)
            S8.d.Low = r0
            S8.d r1 = new S8.d
            r2 = 724506826(0x2b2f18ca, float:6.220689E-13)
            java.lang.String r3 = "Medium"
            r4 = 1
            r1.<init>(r3, r4, r2)
            S8.d.Medium = r1
            S8.d r2 = new S8.d
            r3 = 1011340354(0x3c47d442, float:0.012196602)
            java.lang.String r4 = "High"
            r5 = 2
            r2.<init>(r4, r5, r3)
            S8.d.High = r2
            S8.d[] r0 = new S8.d[]{r0, r1, r2}
            S8.d.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            S8.d.$ENTRIES = r0
            return
    }

    public d(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static S8.d valueOf(java.lang.String r1) {
            java.lang.Class<S8.d> r0 = S8.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            S8.d r1 = (S8.d) r1
            return r1
    }

    public static S8.d[] values() {
            S8.d[] r0 = S8.d.$VALUES
            java.lang.Object r0 = r0.clone()
            S8.d[] r0 = (S8.d[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
