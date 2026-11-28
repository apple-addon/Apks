package F8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum h extends java.lang.Enum<F8.h> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ F8.h[] $VALUES = null;
    public static final F8.h CANCEL_BATCH = null;
    public static final F8.h FREE_SPACE_CONSTRAINT_ERROR = null;
    public static final F8.h IGNORE = null;
    public static final F8.h NETWORK_CONSTRAINT_ERROR = null;
    public static final F8.h RETRY_DIFFERENT_FLAVOR = null;
    public static final F8.h RETRY_ITEM = null;
    public static final F8.h STORE_ERROR = null;

    static {
            F8.h r0 = new F8.h
            java.lang.String r1 = "IGNORE"
            r2 = 0
            r0.<init>(r1, r2)
            F8.h.IGNORE = r0
            F8.h r1 = new F8.h
            java.lang.String r2 = "RETRY_ITEM"
            r3 = 1
            r1.<init>(r2, r3)
            F8.h.RETRY_ITEM = r1
            F8.h r2 = new F8.h
            java.lang.String r3 = "STORE_ERROR"
            r4 = 2
            r2.<init>(r3, r4)
            F8.h.STORE_ERROR = r2
            F8.h r3 = new F8.h
            java.lang.String r4 = "NETWORK_CONSTRAINT_ERROR"
            r5 = 3
            r3.<init>(r4, r5)
            F8.h.NETWORK_CONSTRAINT_ERROR = r3
            F8.h r4 = new F8.h
            java.lang.String r5 = "FREE_SPACE_CONSTRAINT_ERROR"
            r6 = 4
            r4.<init>(r5, r6)
            F8.h.FREE_SPACE_CONSTRAINT_ERROR = r4
            F8.h r5 = new F8.h
            java.lang.String r6 = "RETRY_DIFFERENT_FLAVOR"
            r7 = 5
            r5.<init>(r6, r7)
            F8.h.RETRY_DIFFERENT_FLAVOR = r5
            F8.h r6 = new F8.h
            java.lang.String r7 = "CANCEL_BATCH"
            r8 = 6
            r6.<init>(r7, r8)
            F8.h.CANCEL_BATCH = r6
            F8.h[] r0 = new F8.h[]{r0, r1, r2, r3, r4, r5, r6}
            F8.h.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            F8.h.$ENTRIES = r0
            return
    }

    public h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static F8.h valueOf(java.lang.String r1) {
            java.lang.Class<F8.h> r0 = F8.h.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            F8.h r1 = (F8.h) r1
            return r1
    }

    public static F8.h[] values() {
            F8.h[] r0 = F8.h.$VALUES
            java.lang.Object r0 = r0.clone()
            F8.h[] r0 = (F8.h[]) r0
            return r0
    }
}
