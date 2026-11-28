package R8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum a extends java.lang.Enum<R8.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ R8.a[] $VALUES = null;
    public static final R8.a Failed = null;
    public static final R8.a SessionInvalid = null;
    public static final R8.a Success = null;
    public static final R8.a UnexpectedState = null;

    static {
            R8.a r0 = new R8.a
            java.lang.String r1 = "Success"
            r2 = 0
            r0.<init>(r1, r2)
            R8.a.Success = r0
            R8.a r1 = new R8.a
            java.lang.String r2 = "Failed"
            r3 = 1
            r1.<init>(r2, r3)
            R8.a.Failed = r1
            R8.a r2 = new R8.a
            java.lang.String r3 = "SessionInvalid"
            r4 = 2
            r2.<init>(r3, r4)
            R8.a.SessionInvalid = r2
            R8.a r3 = new R8.a
            java.lang.String r4 = "UnexpectedState"
            r5 = 3
            r3.<init>(r4, r5)
            R8.a.UnexpectedState = r3
            R8.a[] r0 = new R8.a[]{r0, r1, r2, r3}
            R8.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            R8.a.$ENTRIES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static R8.a valueOf(java.lang.String r1) {
            java.lang.Class<R8.a> r0 = R8.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            R8.a r1 = (R8.a) r1
            return r1
    }

    public static R8.a[] values() {
            R8.a[] r0 = R8.a.$VALUES
            java.lang.Object r0 = r0.clone()
            R8.a[] r0 = (R8.a[]) r0
            return r0
    }
}
