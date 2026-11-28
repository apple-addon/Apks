package T1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum d extends java.lang.Enum<T1.d> implements java.util.concurrent.Executor {
    private static final /* synthetic */ T1.d[] $VALUES = null;
    public static final T1.d INSTANCE = null;

    static {
            T1.d r0 = new T1.d
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            T1.d.INSTANCE = r0
            T1.d[] r0 = new T1.d[]{r0}
            T1.d.$VALUES = r0
            return
    }

    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static T1.d valueOf(java.lang.String r1) {
            java.lang.Class<T1.d> r0 = T1.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            T1.d r1 = (T1.d) r1
            return r1
    }

    public static T1.d[] values() {
            T1.d[] r0 = T1.d.$VALUES
            java.lang.Object r0 = r0.clone()
            T1.d[] r0 = (T1.d[]) r0
            return r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            r1.run()
            return
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "DirectExecutor"
            return r0
    }
}
