package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum A extends java.lang.Enum<M5.A> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ M5.A[] $VALUES = null;
    public static final M5.A DROP_WORK_REQUEST = null;
    public static final M5.A RUN_AS_NON_EXPEDITED_WORK_REQUEST = null;

    static {
            M5.A r0 = new M5.A
            java.lang.String r1 = "RUN_AS_NON_EXPEDITED_WORK_REQUEST"
            r2 = 0
            r0.<init>(r1, r2)
            M5.A.RUN_AS_NON_EXPEDITED_WORK_REQUEST = r0
            M5.A r1 = new M5.A
            java.lang.String r2 = "DROP_WORK_REQUEST"
            r3 = 1
            r1.<init>(r2, r3)
            M5.A.DROP_WORK_REQUEST = r1
            M5.A[] r0 = new M5.A[]{r0, r1}
            M5.A.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            M5.A.$ENTRIES = r0
            return
    }

    public A() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static M5.A valueOf(java.lang.String r1) {
            java.lang.Class<M5.A> r0 = M5.A.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            M5.A r1 = (M5.A) r1
            return r1
    }

    public static M5.A[] values() {
            M5.A[] r0 = M5.A.$VALUES
            java.lang.Object r0 = r0.clone()
            M5.A[] r0 = (M5.A[]) r0
            return r0
    }
}
