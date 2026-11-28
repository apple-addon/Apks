package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum D extends java.lang.Enum<T4.D> {
    private static final /* synthetic */ T4.D[] $VALUES = null;
    public static final T4.D APPEND = null;
    public static final T4.D PREPEND = null;
    public static final T4.D REFRESH = null;

    static {
            T4.D r0 = new T4.D
            java.lang.String r1 = "REFRESH"
            r2 = 0
            r0.<init>(r1, r2)
            T4.D.REFRESH = r0
            T4.D r1 = new T4.D
            java.lang.String r2 = "PREPEND"
            r3 = 1
            r1.<init>(r2, r3)
            T4.D.PREPEND = r1
            T4.D r2 = new T4.D
            java.lang.String r3 = "APPEND"
            r4 = 2
            r2.<init>(r3, r4)
            T4.D.APPEND = r2
            T4.D[] r0 = new T4.D[]{r0, r1, r2}
            T4.D.$VALUES = r0
            return
    }

    public D() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static T4.D valueOf(java.lang.String r1) {
            java.lang.Class<T4.D> r0 = T4.D.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            T4.D r1 = (T4.D) r1
            return r1
    }

    public static T4.D[] values() {
            T4.D[] r0 = T4.D.$VALUES
            java.lang.Object r0 = r0.clone()
            T4.D[] r0 = (T4.D[]) r0
            return r0
    }
}
