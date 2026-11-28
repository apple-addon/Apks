package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ve.k f24216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.x f24217b;

    public w(Ve.x r1, Ve.k r2) {
            r0 = this;
            r0.<init>()
            r0.f24216a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f24217b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Ve.x r0 = r2.f24217b
            java.lang.Object r1 = r0.f24219b
            monitor-enter(r1)
            Ve.f r0 = r0.f24220c     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L18
            Ve.k r2 = r2.f24216a     // Catch: java.lang.Throwable -> L16
            java.lang.Exception r2 = r2.j()     // Catch: java.lang.Throwable -> L16
            p283ne.C5538m.h(r2)     // Catch: java.lang.Throwable -> L16
            r0.onFailure(r2)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r2 = move-exception
            goto L1a
        L18:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L16
            return
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L16
            throw r2
    }
}
