package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends java.lang.Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.os.ConditionVariable f4618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G3.r f4619b;

    public q(G3.r r1, android.os.ConditionVariable r2) {
            r0 = this;
            r0.f4619b = r1
            r0.f4618a = r2
            java.lang.String r1 = "ExoPlayer:SimpleCacheInit"
            r0.<init>(r1)
            return
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
            r2 = this;
            G3.r r0 = r2.f4619b
            monitor-enter(r0)
            android.os.ConditionVariable r1 = r2.f4618a     // Catch: java.lang.Throwable -> L16
            r1.open()     // Catch: java.lang.Throwable -> L16
            G3.r r1 = r2.f4619b     // Catch: java.lang.Throwable -> L16
            G3.r.e(r1)     // Catch: java.lang.Throwable -> L16
            G3.r r2 = r2.f4619b     // Catch: java.lang.Throwable -> L16
            G3.o r2 = r2.f4622b     // Catch: java.lang.Throwable -> L16
            r2.getClass()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L16:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r2
    }
}
