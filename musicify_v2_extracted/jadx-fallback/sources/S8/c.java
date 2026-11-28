package S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum c extends java.lang.Enum<S8.c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ S8.c[] $VALUES = null;
    public static final S8.c None = null;
    public static final S8.c Twenty = null;
    private final int value;

    static {
            S8.c r0 = new S8.c
            java.lang.String r1 = "None"
            r2 = 0
            r0.<init>(r1, r2, r2)
            S8.c.None = r0
            S8.c r1 = new S8.c
            r2 = 20
            java.lang.String r3 = "Twenty"
            r4 = 1
            r1.<init>(r3, r4, r2)
            S8.c.Twenty = r1
            S8.c[] r0 = new S8.c[]{r0, r1}
            S8.c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            S8.c.$ENTRIES = r0
            return
    }

    public c(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static S8.c valueOf(java.lang.String r1) {
            java.lang.Class<S8.c> r0 = S8.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            S8.c r1 = (S8.c) r1
            return r1
    }

    public static S8.c[] values() {
            S8.c[] r0 = S8.c.$VALUES
            java.lang.Object r0 = r0.clone()
            S8.c[] r0 = (S8.c[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
