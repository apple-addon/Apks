package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<H0.r> f5964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f5965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f5966c;

    public p() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            H0.r r1 = H0.q.f5967a
            r0.<init>(r1)
            r2.f5964a = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f5965b = r0
            return
    }

    public final T a() {
            r4 = this;
            long r0 = F2.a.e()
            long r2 = H0.s.f5971a
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Ld
            T r4 = r4.f5966c
            return r4
        Ld:
            java.util.concurrent.atomic.AtomicReference<H0.r> r4 = r4.f5964a
            java.lang.Object r4 = r4.get()
            H0.r r4 = (H0.r) r4
            int r0 = r4.a(r0)
            if (r0 < 0) goto L20
            java.lang.Object[] r4 = r4.f5970c
            r4 = r4[r0]
            return r4
        L20:
            r4 = 0
            return r4
    }

    public final void b(T r6) {
            r5 = this;
            long r0 = F2.a.e()
            long r2 = H0.s.f5971a
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Ld
            r5.f5966c = r6
            return
        Ld:
            java.lang.Object r2 = r5.f5965b
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicReference<H0.r> r3 = r5.f5964a     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L2b
            H0.r r3 = (H0.r) r3     // Catch: java.lang.Throwable -> L2b
            int r4 = r3.a(r0)     // Catch: java.lang.Throwable -> L2b
            if (r4 >= 0) goto L2d
            java.util.concurrent.atomic.AtomicReference<H0.r> r5 = r5.f5964a     // Catch: java.lang.Throwable -> L2b
            H0.r r6 = r3.b(r0, r6)     // Catch: java.lang.Throwable -> L2b
            r5.set(r6)     // Catch: java.lang.Throwable -> L2b
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r2)
            return
        L2b:
            r5 = move-exception
            goto L33
        L2d:
            java.lang.Object[] r5 = r3.f5970c     // Catch: java.lang.Throwable -> L2b
            r5[r4] = r6     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r2)
            return
        L33:
            monitor-exit(r2)
            throw r5
    }
}
