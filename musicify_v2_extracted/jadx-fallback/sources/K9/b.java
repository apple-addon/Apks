package K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum b extends java.lang.Enum<K9.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ K9.b[] $VALUES = null;
    public static final K9.b IDEAS = null;
    public static final K9.b INITIALIZE = null;
    public static final K9.b MOVE = null;
    public static final K9.b QUERY = null;
    public static final K9.b REDO = null;
    public static final K9.b UNDO = null;

    static {
            K9.b r0 = new K9.b
            java.lang.String r1 = "INITIALIZE"
            r2 = 0
            r0.<init>(r1, r2)
            K9.b.INITIALIZE = r0
            K9.b r1 = new K9.b
            java.lang.String r2 = "IDEAS"
            r3 = 1
            r1.<init>(r2, r3)
            K9.b.IDEAS = r1
            K9.b r2 = new K9.b
            java.lang.String r3 = "QUERY"
            r4 = 2
            r2.<init>(r3, r4)
            K9.b.QUERY = r2
            K9.b r3 = new K9.b
            java.lang.String r4 = "UNDO"
            r5 = 3
            r3.<init>(r4, r5)
            K9.b.UNDO = r3
            K9.b r4 = new K9.b
            java.lang.String r5 = "REDO"
            r6 = 4
            r4.<init>(r5, r6)
            K9.b.REDO = r4
            K9.b r5 = new K9.b
            java.lang.String r6 = "MOVE"
            r7 = 5
            r5.<init>(r6, r7)
            K9.b.MOVE = r5
            K9.b[] r0 = new K9.b[]{r0, r1, r2, r3, r4, r5}
            K9.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            K9.b.$ENTRIES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static K9.b valueOf(java.lang.String r1) {
            java.lang.Class<K9.b> r0 = K9.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            K9.b r1 = (K9.b) r1
            return r1
    }

    public static K9.b[] values() {
            K9.b[] r0 = K9.b.$VALUES
            java.lang.Object r0 = r0.clone()
            K9.b[] r0 = (K9.b[]) r0
            return r0
    }
}
