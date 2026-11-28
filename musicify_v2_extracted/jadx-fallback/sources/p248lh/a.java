package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p248lh.h f64478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p248lh.b f64479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f64480c;

    public a(p248lh.b r1) {
            r0 = this;
            r0.<init>()
            r0.f64479b = r1
            lh.h r1 = new lh.h
            r1.<init>()
            r0.f64478a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
        L0:
            r0 = 0
            lh.h r1 = r4.f64478a     // Catch: java.lang.Throwable -> L2d java.lang.InterruptedException -> L37
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L2d java.lang.InterruptedException -> L37
            lh.g r2 = r1.f64513a     // Catch: java.lang.Throwable -> Lf
            if (r2 != 0) goto L11
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2     // Catch: java.lang.Throwable -> Lf
            r1.wait(r2)     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r2 = move-exception
            goto L35
        L11:
            lh.g r2 = r1.b()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2d java.lang.InterruptedException -> L37
            if (r2 != 0) goto L2f
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L2d java.lang.InterruptedException -> L37
            lh.h r1 = r4.f64478a     // Catch: java.lang.Throwable -> L27
            lh.g r2 = r1.b()     // Catch: java.lang.Throwable -> L27
            if (r2 != 0) goto L29
            r4.f64480c = r0     // Catch: java.lang.Throwable -> L27
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            r4.f64480c = r0
            return
        L27:
            r1 = move-exception
            goto L2b
        L29:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            goto L2f
        L2b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            throw r1     // Catch: java.lang.Throwable -> L2d java.lang.InterruptedException -> L37
        L2d:
            r1 = move-exception
            goto L41
        L2f:
            lh.b r1 = r4.f64479b     // Catch: java.lang.Throwable -> L2d java.lang.InterruptedException -> L37
            r1.c(r2)     // Catch: java.lang.Throwable -> L2d java.lang.InterruptedException -> L37
            goto L0
        L35:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L2d java.lang.InterruptedException -> L37
        L37:
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2d
            r1.getName()     // Catch: java.lang.Throwable -> L2d
            r4.f64480c = r0
            return
        L41:
            r4.f64480c = r0
            throw r1
    }
}
