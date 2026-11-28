package Ph;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<T, U, V> extends E0.x implements p522zh.f<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f15476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f15477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Yh.a f15478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nh.a f15479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f15480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f15481g;

    public d(Yh.a r2, Nh.a r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            r1.f15476b = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r1.f15477c = r0
            r1.f15478d = r2
            r1.f15479e = r3
            return
    }

    public abstract void r(Yh.a r1, java.lang.Object r2);

    public final boolean t() {
            r0 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f15476b
            int r0 = r0.getAndIncrement()
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public final void u(java.lang.Object r8, Ah.b r9) {
            r7 = this;
            Yh.a r0 = r7.f15478d
            Nh.a r1 = r7.f15479e
            java.util.concurrent.atomic.AtomicInteger r2 = r7.f15476b
            int r3 = r2.get()
            if (r3 != 0) goto L57
            r3 = 0
            r4 = 1
            boolean r2 = r2.compareAndSet(r3, r4)
            if (r2 == 0) goto L57
            java.util.concurrent.atomic.AtomicLong r2 = r7.f15477c
            long r2 = r2.get()
            r5 = 0
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 == 0) goto L47
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L43
            r7.r(r0, r8)
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 == 0) goto L39
            java.util.concurrent.atomic.AtomicLong r8 = r7.f15477c
            r2 = -1
            r8.addAndGet(r2)
        L39:
            java.util.concurrent.atomic.AtomicInteger r8 = r7.f15476b
            r2 = -1
            int r8 = r8.addAndGet(r2)
            if (r8 != 0) goto L61
            goto L60
        L43:
            r1.offer(r8)
            goto L61
        L47:
            r7.f15480f = r4
            r9.dispose()
            Bh.c r7 = new Bh.c
            java.lang.String r8 = "Could not emit value due to lack of requests"
            r7.<init>(r8)
            r0.onError(r7)
            return
        L57:
            r1.offer(r8)
            boolean r8 = r7.t()
            if (r8 != 0) goto L61
        L60:
            return
        L61:
            Qd.b.f(r1, r0, r9, r7)
            return
    }
}
