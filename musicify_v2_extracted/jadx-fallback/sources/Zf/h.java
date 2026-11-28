package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum h extends java.lang.Enum<Zf.h> implements java.util.concurrent.Executor {
    private static final /* synthetic */ Zf.h[] $VALUES = null;
    public static final Zf.h INSTANCE = null;

    static {
            Zf.h r0 = new Zf.h
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            Zf.h.INSTANCE = r0
            Zf.h[] r0 = new Zf.h[]{r0}
            Zf.h.$VALUES = r0
            return
    }

    public h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Zf.h valueOf(java.lang.String r1) {
            java.lang.Class<Zf.h> r0 = Zf.h.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Zf.h r1 = (Zf.h) r1
            return r1
    }

    public static Zf.h[] values() {
            Zf.h[] r0 = Zf.h.$VALUES
            java.lang.Object r0 = r0.clone()
            Zf.h[] r0 = (Zf.h[]) r0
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
            java.lang.String r0 = "MoreExecutors.directExecutor()"
            return r0
    }
}
