package K6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum a extends java.lang.Enum<K6.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ K6.a[] $VALUES = null;
    public static final K6.a ANTHEM_INIT = null;
    public static final K6.a ANTHEM_NETWORK = null;
    public static final K6.a ANTHEM_QUERY = null;
    public static final K6.a ANTHEM_QUICK_ACTION_ADD = null;
    public static final K6.a ANTHEM_QUICK_ACTION_REFRESH = null;
    public static final K6.a ANTHEM_QUICK_ACTION_REORDER = null;
    public static final K6.a ANTHEM_QUICK_ACTION_TITLE = null;
    public static final K6.a SESSION = null;
    private final int errorType;

    static {
            K6.a r0 = new K6.a
            java.lang.String r1 = "SESSION"
            r2 = 0
            r0.<init>(r1, r2, r2)
            K6.a.SESSION = r0
            K6.a r1 = new K6.a
            java.lang.String r2 = "ANTHEM_NETWORK"
            r3 = 1
            r1.<init>(r2, r3, r3)
            K6.a.ANTHEM_NETWORK = r1
            K6.a r2 = new K6.a
            java.lang.String r3 = "ANTHEM_INIT"
            r4 = 2
            r2.<init>(r3, r4, r4)
            K6.a.ANTHEM_INIT = r2
            K6.a r3 = new K6.a
            java.lang.String r4 = "ANTHEM_QUERY"
            r5 = 3
            r3.<init>(r4, r5, r5)
            K6.a.ANTHEM_QUERY = r3
            K6.a r4 = new K6.a
            java.lang.String r5 = "ANTHEM_QUICK_ACTION_ADD"
            r6 = 4
            r4.<init>(r5, r6, r6)
            K6.a.ANTHEM_QUICK_ACTION_ADD = r4
            K6.a r5 = new K6.a
            java.lang.String r6 = "ANTHEM_QUICK_ACTION_REFRESH"
            r7 = 5
            r5.<init>(r6, r7, r7)
            K6.a.ANTHEM_QUICK_ACTION_REFRESH = r5
            K6.a r6 = new K6.a
            java.lang.String r7 = "ANTHEM_QUICK_ACTION_REORDER"
            r8 = 6
            r6.<init>(r7, r8, r8)
            K6.a.ANTHEM_QUICK_ACTION_REORDER = r6
            K6.a r7 = new K6.a
            java.lang.String r8 = "ANTHEM_QUICK_ACTION_TITLE"
            r9 = 7
            r7.<init>(r8, r9, r9)
            K6.a.ANTHEM_QUICK_ACTION_TITLE = r7
            K6.a[] r0 = new K6.a[]{r0, r1, r2, r3, r4, r5, r6, r7}
            K6.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            K6.a.$ENTRIES = r0
            return
    }

    public a(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.errorType = r3
            return
    }

    public static K6.a valueOf(java.lang.String r1) {
            java.lang.Class<K6.a> r0 = K6.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            K6.a r1 = (K6.a) r1
            return r1
    }

    public static K6.a[] values() {
            K6.a[] r0 = K6.a.$VALUES
            java.lang.Object r0 = r0.clone()
            K6.a[] r0 = (K6.a[]) r0
            return r0
    }
}
