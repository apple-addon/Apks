package Ph;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T, R> implements Th.a<T>, Th.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Th.a<? super R> f15459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zk.c f15460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Th.d<T> f15461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15463e;

    public a(Th.a<? super R> r1) {
            r0 = this;
            r0.<init>()
            r0.f15459a = r1
            return
    }

    @Override // zk.b
    public final void b() {
            r1 = this;
            boolean r0 = r1.f15462d
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r1.f15462d = r0
            Th.a<? super R> r1 = r1.f15459a
            r1.b()
            return
    }

    @Override // zk.c
    public final void cancel() {
            r0 = this;
            zk.c r0 = r0.f15460b
            r0.cancel()
            return
    }

    @Override // Th.g
    public final void clear() {
            r0 = this;
            Th.d<T> r0 = r0.f15461c
            r0.clear()
            return
    }

    @Override // zk.b
    public final void d(zk.c r2) {
            r1 = this;
            zk.c r0 = r1.f15460b
            boolean r0 = Qh.g.n(r0, r2)
            if (r0 == 0) goto L17
            r1.f15460b = r2
            boolean r0 = r2 instanceof Th.d
            if (r0 == 0) goto L12
            Th.d r2 = (Th.d) r2
            r1.f15461c = r2
        L12:
            Th.a<? super R> r2 = r1.f15459a
            r2.d(r1)
        L17:
            return
    }

    @Override // Th.c
    public int g(int r3) {
            r2 = this;
            Th.d<T> r0 = r2.f15461c
            if (r0 == 0) goto L11
            r1 = r3 & 4
            if (r1 != 0) goto L11
            int r3 = r0.g(r3)
            if (r3 == 0) goto L12
            r2.f15463e = r3
            goto L12
        L11:
            r3 = 0
        L12:
            return r3
    }

    @Override // Th.g
    public final boolean isEmpty() {
            r0 = this;
            Th.d<T> r0 = r0.f15461c
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // Th.g
    public final boolean offer(R r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Should not be called!"
            r0.<init>(r1)
            throw r0
    }

    @Override // zk.b
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            boolean r0 = r1.f15462d
            if (r0 == 0) goto L8
            Vh.a.a(r2)
            return
        L8:
            r0 = 1
            r1.f15462d = r0
            Th.a<? super R> r1 = r1.f15459a
            r1.onError(r2)
            return
    }

    @Override // zk.c
    public final void s(long r1) {
            r0 = this;
            zk.c r0 = r0.f15460b
            r0.s(r1)
            return
    }
}
