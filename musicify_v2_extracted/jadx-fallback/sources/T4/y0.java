package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum y0 extends java.lang.Enum<T4.y0> {
    private static final /* synthetic */ T4.y0[] $VALUES = null;
    public static final T4.y0 FULLY_COMPLETE = null;
    public static final T4.y0 SOURCE_COMPLETE = null;

    static {
            T4.y0 r0 = new T4.y0
            java.lang.String r1 = "FULLY_COMPLETE"
            r2 = 0
            r0.<init>(r1, r2)
            T4.y0.FULLY_COMPLETE = r0
            T4.y0 r1 = new T4.y0
            java.lang.String r2 = "SOURCE_COMPLETE"
            r3 = 1
            r1.<init>(r2, r3)
            T4.y0.SOURCE_COMPLETE = r1
            T4.y0[] r0 = new T4.y0[]{r0, r1}
            T4.y0.$VALUES = r0
            return
    }

    public y0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static T4.y0 valueOf(java.lang.String r1) {
            java.lang.Class<T4.y0> r0 = T4.y0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            T4.y0 r1 = (T4.y0) r1
            return r1
    }

    public static T4.y0[] values() {
            T4.y0[] r0 = T4.y0.$VALUES
            java.lang.Object r0 = r0.clone()
            T4.y0[] r0 = (T4.y0[]) r0
            return r0
    }
}
