package Ph;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends java.util.concurrent.atomic.AtomicReference<zk.c> implements p522zh.f<T>, zk.c {
    private static final long serialVersionUID = 22876611072430776L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ih.d.a f15469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Th.g<T> f15472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f15473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f15474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15475g;

    public c(Ih.d.a r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f15469a = r1
            r0.f15470b = r2
            r0.f15471c = r2
            return
    }

    @Override // zk.b
    public final void b() {
            r2 = this;
            Ih.d$a r0 = r2.f15469a
            r0.getClass()
            r1 = 1
            r2.f15473e = r1
            r0.e()
            return
    }

    @Override // zk.b
    public final void c(T r3) {
            r2 = this;
            int r0 = r2.f15475g
            if (r0 != 0) goto L39
            Ih.d$a r0 = r2.f15469a
            r0.getClass()
            Th.g<T> r1 = r2.f15472d
            boolean r3 = r1.offer(r3)
            if (r3 == 0) goto L15
            r0.e()
            return
        L15:
            Qh.g.a(r2)
            Bh.c r3 = new Bh.c
            java.lang.String r1 = "Could not emit value due to lack of requests"
            r3.<init>(r1)
            Rh.c r1 = r0.f7679f
            boolean r3 = r1.c(r3)
            if (r3 == 0) goto L38
            r3 = 1
            r2.f15473e = r3
            Rh.e r2 = r0.f7678e
            Rh.e r3 = Rh.e.END
            if (r2 == r3) goto L35
            zk.c r2 = r0.f7682j
            r2.cancel()
        L35:
            r0.e()
        L38:
            return
        L39:
            Ih.d$a r2 = r2.f15469a
            r2.e()
            return
    }

    @Override // zk.c
    public final void cancel() {
            r0 = this;
            Qh.g.a(r0)
            return
    }

    @Override // zk.b
    public final void d(zk.c r6) {
            r5 = this;
            boolean r0 = Qh.g.e(r5, r6)
            if (r0 == 0) goto L57
            boolean r0 = r6 instanceof Th.d
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 == 0) goto L3c
            r0 = r6
            Th.d r0 = (Th.d) r0
            r3 = 3
            int r3 = r0.g(r3)
            r4 = 1
            if (r3 != r4) goto L2b
            r5.f15475g = r3
            r5.f15472d = r0
            r5.f15473e = r4
            Ih.d$a r6 = r5.f15469a
            r6.getClass()
            r5.f15473e = r4
            r6.e()
            return
        L2b:
            r4 = 2
            if (r3 != r4) goto L3c
            r5.f15475g = r3
            r5.f15472d = r0
            int r5 = r5.f15470b
            if (r5 >= 0) goto L37
            goto L38
        L37:
            long r1 = (long) r5
        L38:
            r6.s(r1)
            return
        L3c:
            int r0 = r5.f15470b
            if (r0 >= 0) goto L47
            Th.i r3 = new Th.i
            int r0 = -r0
            r3.<init>(r0)
            goto L4c
        L47:
            Th.h r3 = new Th.h
            r3.<init>(r0)
        L4c:
            r5.f15472d = r3
            int r5 = r5.f15470b
            if (r5 >= 0) goto L53
            goto L54
        L53:
            long r1 = (long) r5
        L54:
            r6.s(r1)
        L57:
            return
    }

    @Override // zk.b
    public final void onError(java.lang.Throwable r3) {
            r2 = this;
            Ih.d$a r0 = r2.f15469a
            Rh.c r1 = r0.f7679f
            boolean r3 = r1.c(r3)
            if (r3 == 0) goto L1b
            r3 = 1
            r2.f15473e = r3
            Rh.e r2 = r0.f7678e
            Rh.e r3 = Rh.e.END
            if (r2 == r3) goto L18
            zk.c r2 = r0.f7682j
            r2.cancel()
        L18:
            r0.e()
        L1b:
            return
    }

    @Override // zk.c
    public final void s(long r3) {
            r2 = this;
            int r0 = r2.f15475g
            r1 = 1
            if (r0 == r1) goto L1f
            long r0 = r2.f15474f
            long r0 = r0 + r3
            int r3 = r2.f15471c
            long r3 = (long) r3
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 < 0) goto L1d
            r3 = 0
            r2.f15474f = r3
            java.lang.Object r2 = r2.get()
            zk.c r2 = (zk.c) r2
            r2.s(r0)
            return
        L1d:
            r2.f15474f = r0
        L1f:
            return
    }
}
