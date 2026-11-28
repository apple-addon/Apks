package Ca;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum d extends java.lang.Enum<Ca.d> {
    private static final /* synthetic */ Ca.d[] $VALUES = null;
    public static final Ca.d NO_SUBSCRIPTION = null;
    public static final Ca.d SUBSCRIPTION_EXPIRED = null;
    public static final Ca.d TOKEN_FETCH_ERROR = null;
    public static final Ca.d UNKNOWN = null;
    public static final Ca.d USER_CANCELLED = null;
    private final int errorCode;

    static {
            Ca.d r0 = new Ca.d
            java.lang.String r1 = "USER_CANCELLED"
            r2 = 0
            r0.<init>(r1, r2, r2)
            Ca.d.USER_CANCELLED = r0
            Ca.d r1 = new Ca.d
            java.lang.String r2 = "NO_SUBSCRIPTION"
            r3 = 1
            r1.<init>(r2, r3, r3)
            Ca.d.NO_SUBSCRIPTION = r1
            Ca.d r2 = new Ca.d
            java.lang.String r3 = "SUBSCRIPTION_EXPIRED"
            r4 = 2
            r2.<init>(r3, r4, r4)
            Ca.d.SUBSCRIPTION_EXPIRED = r2
            Ca.d r3 = new Ca.d
            java.lang.String r4 = "TOKEN_FETCH_ERROR"
            r5 = 3
            r3.<init>(r4, r5, r5)
            Ca.d.TOKEN_FETCH_ERROR = r3
            Ca.d r4 = new Ca.d
            java.lang.String r5 = "UNKNOWN"
            r6 = 4
            r4.<init>(r5, r6, r6)
            Ca.d.UNKNOWN = r4
            Ca.d[] r0 = new Ca.d[]{r0, r1, r2, r3, r4}
            Ca.d.$VALUES = r0
            return
    }

    public d(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.errorCode = r3
            return
    }

    public static Ca.d valueOf(java.lang.String r1) {
            java.lang.Class<Ca.d> r0 = Ca.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ca.d r1 = (Ca.d) r1
            return r1
    }

    public static Ca.d[] values() {
            Ca.d[] r0 = Ca.d.$VALUES
            java.lang.Object r0 = r0.clone()
            Ca.d[] r0 = (Ca.d[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }
}
