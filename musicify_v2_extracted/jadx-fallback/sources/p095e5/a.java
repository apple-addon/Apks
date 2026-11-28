package p095e5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w.f f57113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f57114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f57115c;

    public a(androidx.room.w.f r2) {
            r1 = this;
            r1.<init>()
            r1.f57113a = r2
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r0 = 0
            r2.<init>(r0)
            r1.f57114b = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r2.<init>(r0)
            r1.f57115c = r2
            return
    }

    public final boolean a() {
            r1 = this;
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f57115c     // Catch: java.lang.Throwable -> L14
            boolean r0 = r0.get()     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto Lc
            monitor-exit(r1)
            r1 = 0
            return r1
        Lc:
            java.util.concurrent.atomic.AtomicInteger r0 = r1.f57114b     // Catch: java.lang.Throwable -> L14
            r0.incrementAndGet()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            r1 = 1
            return r1
        L14:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public final void b() {
            r2 = this;
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicInteger r0 = r2.f57114b     // Catch: java.lang.Throwable -> L12
            r0.decrementAndGet()     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicInteger r0 = r2.f57114b     // Catch: java.lang.Throwable -> L12
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L14
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)
            return
        L12:
            r0 = move-exception
            goto L1c
        L14:
            java.lang.String r0 = "Unbalanced call to unblock() detected."
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r1     // Catch: java.lang.Throwable -> L12
        L1c:
            monitor-exit(r2)
            throw r0
    }
}
