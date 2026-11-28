package androidx.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/work/Worker;", "Landroidx/work/c;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "()Landroidx/work/c$a;", "LZf/q;", "startWork", "()LZf/q;", "LM5/k;", "getForegroundInfoAsync", "getForegroundInfo", "()LM5/k;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Worker extends androidx.work.c {
    public Worker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workerParams"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            return
    }

    public static /* synthetic */ M5.k e(androidx.work.Worker r0) {
            M5.k r0 = getForegroundInfoAsync$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ androidx.work.c.a f(androidx.work.Worker r0) {
            androidx.work.c$a r0 = startWork$lambda$0(r0)
            return r0
    }

    private static final M5.k getForegroundInfoAsync$lambda$1(androidx.work.Worker r0) {
            M5.k r0 = r0.getForegroundInfo()
            return r0
    }

    private static final androidx.work.c.a startWork$lambda$0(androidx.work.Worker r0) {
            androidx.work.c$a r0 = r0.doWork()
            return r0
    }

    public abstract androidx.work.c.a doWork();

    public M5.k getForegroundInfo() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`"
            r1.<init>(r0)
            throw r1
    }

    @Override // androidx.work.c
    public Zf.q<M5.k> getForegroundInfoAsync() {
            r3 = this;
            java.util.concurrent.Executor r0 = r3.getBackgroundExecutor()
            java.lang.String r1 = "getBackgroundExecutor(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            F7.g r1 = new F7.g
            r2 = 1
            r1.<init>(r3, r2)
            M5.H r3 = new M5.H
            r3.<init>(r0, r1)
            T1.c$d r3 = T1.c.a(r3)
            return r3
    }

    @Override // androidx.work.c
    public final Zf.q<androidx.work.c.a> startWork() {
            r3 = this;
            java.util.concurrent.Executor r0 = r3.getBackgroundExecutor()
            java.lang.String r1 = "getBackgroundExecutor(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            F7.f r1 = new F7.f
            r2 = 1
            r1.<init>(r3, r2)
            M5.H r3 = new M5.H
            r3.<init>(r0, r1)
            T1.c$d r3 = T1.c.a(r3)
            return r3
    }
}
