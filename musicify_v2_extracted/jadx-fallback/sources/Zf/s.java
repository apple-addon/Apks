package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.Executor f28432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.i.a f28433b;

    public s(java.util.concurrent.Executor r1, Zf.i.a r2) {
            r0 = this;
            r0.<init>()
            r0.f28432a = r1
            r0.f28433b = r2
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r2) {
            r1 = this;
            java.util.concurrent.Executor r0 = r1.f28432a     // Catch: java.util.concurrent.RejectedExecutionException -> L6
            r0.execute(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> L6
            return
        L6:
            r2 = move-exception
            Zf.i$a r1 = r1.f28433b
            r1.m(r2)
            return
    }
}
