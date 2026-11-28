package Ph;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.f<T>, zk.c {
    private static final long serialVersionUID = -4945028590049415624L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.f f15482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rh.c f15483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f15484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<zk.c> f15485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f15486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f15487f;

    public e(p522zh.f r1) {
            r0 = this;
            r0.<init>()
            r0.f15482a = r1
            Rh.c r1 = new Rh.c
            r1.<init>()
            r0.f15483b = r1
            java.util.concurrent.atomic.AtomicLong r1 = new java.util.concurrent.atomic.AtomicLong
            r1.<init>()
            r0.f15484c = r1
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            r0.f15485d = r1
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r1.<init>()
            r0.f15486e = r1
            return
    }

    @Override // zk.b
    public final void b() {
            r2 = this;
            r0 = 1
            r2.f15487f = r0
            zh.f r0 = r2.f15482a
            Rh.c r1 = r2.f15483b
            int r2 = r2.getAndIncrement()
            if (r2 != 0) goto L10
            r1.f(r0)
        L10:
            return
    }

    @Override // zk.b
    public final void c(T r3) {
            r2 = this;
            int r0 = r2.get()
            if (r0 != 0) goto L1f
            r0 = 1
            r1 = 0
            boolean r0 = r2.compareAndSet(r1, r0)
            if (r0 == 0) goto L1f
            zh.f r0 = r2.f15482a
            r0.c(r3)
            int r3 = r2.decrementAndGet()
            if (r3 != 0) goto L1a
            goto L1f
        L1a:
            Rh.c r2 = r2.f15483b
            r2.f(r0)
        L1f:
            return
    }

    @Override // zk.c
    public final void cancel() {
            r1 = this;
            boolean r0 = r1.f15487f
            if (r0 != 0) goto L9
            java.util.concurrent.atomic.AtomicReference<zk.c> r1 = r1.f15485d
            Qh.g.a(r1)
        L9:
            return
    }

    @Override // zk.b
    public final void d(zk.c r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.f15486e
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L27
            zh.f r0 = r4.f15482a
            r0.d(r4)
            java.util.concurrent.atomic.AtomicReference<zk.c> r0 = r4.f15485d
            java.util.concurrent.atomic.AtomicLong r4 = r4.f15484c
            boolean r0 = Qh.g.e(r0, r5)
            if (r0 == 0) goto L26
            r0 = 0
            long r2 = r4.getAndSet(r0)
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L26
            r5.s(r2)
        L26:
            return
        L27:
            r5.cancel()
            r4.cancel()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "§2.12 violated: onSubscribe must be called at most once"
            r5.<init>(r0)
            r4.onError(r5)
            return
    }

    @Override // zk.b
    public final void onError(java.lang.Throwable r3) {
            r2 = this;
            r0 = 1
            r2.f15487f = r0
            zh.f r0 = r2.f15482a
            Rh.c r1 = r2.f15483b
            boolean r3 = r1.c(r3)
            if (r3 == 0) goto L16
            int r2 = r2.getAndIncrement()
            if (r2 != 0) goto L16
            r1.f(r0)
        L16:
            return
    }

    @Override // zk.c
    public final void s(long r5) {
            r4 = this;
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 > 0) goto L18
            r4.cancel()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "§3.9 violated: positive request amount required but it was "
            java.lang.String r5 = C3.J.b(r5, r1)
            r0.<init>(r5)
            r4.onError(r0)
            return
        L18:
            java.util.concurrent.atomic.AtomicReference<zk.c> r2 = r4.f15485d
            java.util.concurrent.atomic.AtomicLong r4 = r4.f15484c
            java.lang.Object r3 = r2.get()
            zk.c r3 = (zk.c) r3
            if (r3 == 0) goto L28
            r3.s(r5)
            return
        L28:
            boolean r3 = Qh.g.g(r5)
            if (r3 == 0) goto L44
            com.apple.android.music.library3.librarypin.q.d(r4, r5)
            java.lang.Object r5 = r2.get()
            zk.c r5 = (zk.c) r5
            if (r5 == 0) goto L44
            long r2 = r4.getAndSet(r0)
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L44
            r5.s(r2)
        L44:
            return
    }
}
