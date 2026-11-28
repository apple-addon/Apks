package W3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.ExecutorService f24736a;

    public a(java.util.concurrent.ExecutorService r1, Hd.b r2) {
            r0 = this;
            r0.<init>()
            r0.f24736a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f24736a
            r0.execute(r1)
            return
    }
}
