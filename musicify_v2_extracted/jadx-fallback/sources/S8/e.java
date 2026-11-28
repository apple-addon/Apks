package S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum e extends java.lang.Enum<S8.e> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ S8.e[] $VALUES = null;
    public static final S8.e Daemon = null;
    public static final S8.e Stub = null;
    private final int value;

    static {
            S8.e r0 = new S8.e
            r1 = 1453005652(0x569b1b54, float:8.527084E13)
            java.lang.String r2 = "Stub"
            r3 = 0
            r0.<init>(r2, r3, r1)
            S8.e.Stub = r0
            S8.e r1 = new S8.e
            r2 = -1500155138(0xffffffffa69572fe, float:-1.0370121E-15)
            java.lang.String r3 = "Daemon"
            r4 = 1
            r1.<init>(r3, r4, r2)
            S8.e.Daemon = r1
            S8.e[] r0 = new S8.e[]{r0, r1}
            S8.e.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            S8.e.$ENTRIES = r0
            return
    }

    public e(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static S8.e valueOf(java.lang.String r1) {
            java.lang.Class<S8.e> r0 = S8.e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            S8.e r1 = (S8.e) r1
            return r1
    }

    public static S8.e[] values() {
            S8.e[] r0 = S8.e.$VALUES
            java.lang.Object r0 = r0.clone()
            S8.e[] r0 = (S8.e[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
