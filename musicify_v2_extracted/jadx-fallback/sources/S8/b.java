package S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum b extends java.lang.Enum<S8.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ S8.b[] $VALUES = null;
    public static final S8.b Basic = null;
    public static final S8.b Full = null;
    private final int value;

    static {
            S8.b r0 = new S8.b
            r1 = 1379922824(0x523ff388, float:2.0610613E11)
            java.lang.String r2 = "Full"
            r3 = 0
            r0.<init>(r2, r3, r1)
            S8.b.Full = r0
            S8.b r1 = new S8.b
            r2 = 1011340354(0x3c47d442, float:0.012196602)
            java.lang.String r3 = "Basic"
            r4 = 1
            r1.<init>(r3, r4, r2)
            S8.b.Basic = r1
            S8.b[] r0 = new S8.b[]{r0, r1}
            S8.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            S8.b.$ENTRIES = r0
            return
    }

    public b(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static S8.b valueOf(java.lang.String r1) {
            java.lang.Class<S8.b> r0 = S8.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            S8.b r1 = (S8.b) r1
            return r1
    }

    public static S8.b[] values() {
            S8.b[] r0 = S8.b.$VALUES
            java.lang.Object r0 = r0.clone()
            S8.b[] r0 = (S8.b[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
