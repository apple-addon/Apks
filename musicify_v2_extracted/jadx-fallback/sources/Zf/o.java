package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<V> implements Zf.q<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Zf.o f28426b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.logging.Logger f28427c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f28428a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> extends Zf.b.i<V> {
    }

    static {
            Zf.o r0 = new Zf.o
            r1 = 0
            r0.<init>(r1)
            Zf.o.f28426b = r0
            java.lang.Class<Zf.o> r0 = Zf.o.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            Zf.o.f28427c = r0
            return
    }

    public o(V r1) {
            r0 = this;
            r0.<init>()
            r0.f28428a = r1
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final V get() {
            r0 = this;
            V r0 = r0.f28428a
            return r0
    }

    @Override // java.util.concurrent.Future
    public final V get(long r1, java.util.concurrent.TimeUnit r3) throws java.util.concurrent.ExecutionException {
            r0 = this;
            r3.getClass()
            V r0 = r0.f28428a
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Zf.q
    public final void o(java.lang.Runnable r4, java.util.concurrent.Executor r5) {
            r3 = this;
            java.lang.String r3 = "Executor was null."
            F3.m.u(r5, r3)
            r5.execute(r4)     // Catch: java.lang.RuntimeException -> L9
            return
        L9:
            r3 = move-exception
            java.util.logging.Level r0 = java.util.logging.Level.SEVERE
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            int r1 = r4.length()
            int r1 = r1 + 57
            int r2 = r5.length()
            int r2 = r2 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            java.lang.String r2 = "RuntimeException while executing runnable "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = " with executor "
            r1.append(r4)
            r1.append(r5)
            java.lang.String r4 = r1.toString()
            java.util.logging.Logger r5 = Zf.o.f28427c
            r5.log(r0, r4, r3)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            V r3 = r3.f28428a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1 = 27
            int r1 = A.c.c(r1, r0)
            int r2 = r3.length()
            int r2 = r2 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "[status=SUCCESS, result=["
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = "]]"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
