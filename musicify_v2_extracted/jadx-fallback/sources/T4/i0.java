package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum i0 extends java.lang.Enum<T4.i0> {
    private static final /* synthetic */ T4.i0[] $VALUES = null;
    public static final T4.i0 LAUNCH_INITIAL_REFRESH = null;
    public static final T4.i0 SKIP_INITIAL_REFRESH = null;

    static {
            T4.i0 r0 = new T4.i0
            java.lang.String r1 = "LAUNCH_INITIAL_REFRESH"
            r2 = 0
            r0.<init>(r1, r2)
            T4.i0.LAUNCH_INITIAL_REFRESH = r0
            T4.i0 r1 = new T4.i0
            java.lang.String r2 = "SKIP_INITIAL_REFRESH"
            r3 = 1
            r1.<init>(r2, r3)
            T4.i0.SKIP_INITIAL_REFRESH = r1
            T4.i0[] r0 = new T4.i0[]{r0, r1}
            T4.i0.$VALUES = r0
            return
    }

    public i0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static T4.i0 valueOf(java.lang.String r1) {
            java.lang.Class<T4.i0> r0 = T4.i0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            T4.i0 r1 = (T4.i0) r1
            return r1
    }

    public static T4.i0[] values() {
            T4.i0[] r0 = T4.i0.$VALUES
            java.lang.Object r0 = r0.clone()
            T4.i0[] r0 = (T4.i0[]) r0
            return r0
    }
}
