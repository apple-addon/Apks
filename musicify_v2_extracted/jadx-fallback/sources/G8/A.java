package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum A extends java.lang.Enum<G8.A> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ G8.A[] $VALUES = null;
    public static final G8.A DOWNLOADED = null;
    public static final G8.A DOWNLOADING = null;
    public static final G8.A IDLE = null;
    public static final G8.A NONE = null;
    public static final G8.A PAUSED = null;
    public static final G8.A PREPARED = null;
    private final int state;

    static {
            G8.A r0 = new G8.A
            java.lang.String r1 = "NONE"
            r2 = 0
            r3 = -1
            r0.<init>(r1, r2, r3)
            G8.A.NONE = r0
            G8.A r1 = new G8.A
            java.lang.String r3 = "IDLE"
            r4 = 1
            r1.<init>(r3, r4, r2)
            G8.A.IDLE = r1
            G8.A r2 = new G8.A
            java.lang.String r3 = "PREPARED"
            r5 = 2
            r2.<init>(r3, r5, r4)
            G8.A.PREPARED = r2
            G8.A r3 = new G8.A
            java.lang.String r4 = "DOWNLOADING"
            r6 = 3
            r3.<init>(r4, r6, r5)
            G8.A.DOWNLOADING = r3
            G8.A r4 = new G8.A
            java.lang.String r5 = "DOWNLOADED"
            r7 = 4
            r4.<init>(r5, r7, r6)
            G8.A.DOWNLOADED = r4
            G8.A r5 = new G8.A
            java.lang.String r6 = "PAUSED"
            r8 = 5
            r5.<init>(r6, r8, r7)
            G8.A.PAUSED = r5
            G8.A[] r0 = new G8.A[]{r0, r1, r2, r3, r4, r5}
            G8.A.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            G8.A.$ENTRIES = r0
            return
    }

    public A(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.state = r3
            return
    }

    public static G8.A valueOf(java.lang.String r1) {
            java.lang.Class<G8.A> r0 = G8.A.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            G8.A r1 = (G8.A) r1
            return r1
    }

    public static G8.A[] values() {
            G8.A[] r0 = G8.A.$VALUES
            java.lang.Object r0 = r0.clone()
            G8.A[] r0 = (G8.A[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.state
            return r0
    }
}
