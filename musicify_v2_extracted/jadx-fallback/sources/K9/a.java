package K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum a extends java.lang.Enum<K9.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ K9.a[] $VALUES = null;
    public static final K9.a ADD = null;
    public static final K9.a INIT = null;
    public static final K9.a QUERY = null;
    public static final K9.a REFRESH = null;
    public static final K9.a REORDER = null;
    public static final K9.a TITLE = null;
    private final java.lang.String title;

    static {
            K9.a r0 = new K9.a
            java.lang.String r1 = "query"
            java.lang.String r2 = "QUERY"
            r3 = 0
            r0.<init>(r2, r3, r1)
            K9.a.QUERY = r0
            K9.a r1 = new K9.a
            java.lang.String r2 = "add-tracks"
            java.lang.String r3 = "ADD"
            r4 = 1
            r1.<init>(r3, r4, r2)
            K9.a.ADD = r1
            K9.a r2 = new K9.a
            java.lang.String r3 = "refresh-tracks"
            java.lang.String r4 = "REFRESH"
            r5 = 2
            r2.<init>(r4, r5, r3)
            K9.a.REFRESH = r2
            K9.a r3 = new K9.a
            java.lang.String r4 = "reorder-tracks"
            java.lang.String r5 = "REORDER"
            r6 = 3
            r3.<init>(r5, r6, r4)
            K9.a.REORDER = r3
            K9.a r4 = new K9.a
            java.lang.String r5 = "generate-title"
            java.lang.String r6 = "TITLE"
            r7 = 4
            r4.<init>(r6, r7, r5)
            K9.a.TITLE = r4
            K9.a r5 = new K9.a
            java.lang.String r6 = ""
            java.lang.String r7 = "INIT"
            r8 = 5
            r5.<init>(r7, r8, r6)
            K9.a.INIT = r5
            K9.a[] r0 = new K9.a[]{r0, r1, r2, r3, r4, r5}
            K9.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            K9.a.$ENTRIES = r0
            return
    }

    public a(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.title = r3
            return
    }

    public static K9.a valueOf(java.lang.String r1) {
            java.lang.Class<K9.a> r0 = K9.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            K9.a r1 = (K9.a) r1
            return r1
    }

    public static K9.a[] values() {
            K9.a[] r0 = K9.a.$VALUES
            java.lang.Object r0 = r0.clone()
            K9.a[] r0 = (K9.a[]) r0
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }
}
