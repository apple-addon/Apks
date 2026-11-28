package Hh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T, R> implements p522zh.k<T>, Th.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.k<? super R> f6310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ah.b f6311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Th.b<T> f6312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6313d;

    public a(p522zh.k<? super R> r1) {
            r0 = this;
            r0.<init>()
            r0.f6310a = r1
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            Ah.b r0 = r1.f6311b
            boolean r0 = Eh.b.p(r0, r2)
            if (r0 == 0) goto L17
            r1.f6311b = r2
            boolean r0 = r2 instanceof Th.b
            if (r0 == 0) goto L12
            Th.b r2 = (Th.b) r2
            r1.f6312c = r2
        L12:
            zh.k<? super R> r2 = r1.f6310a
            r2.a(r1)
        L17:
            return
    }

    @Override // p522zh.k
    public final void b() {
            r1 = this;
            boolean r0 = r1.f6313d
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r1.f6313d = r0
            zh.k<? super R> r1 = r1.f6310a
            r1.b()
            return
    }

    @Override // Th.g
    public final void clear() {
            r0 = this;
            Th.b<T> r0 = r0.f6312c
            r0.clear()
            return
    }

    @Override // Ah.b
    public final void dispose() {
            r0 = this;
            Ah.b r0 = r0.f6311b
            r0.dispose()
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            Ah.b r0 = r0.f6311b
            boolean r0 = r0.e()
            return r0
    }

    @Override // Th.g
    public final boolean isEmpty() {
            r0 = this;
            Th.b<T> r0 = r0.f6312c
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

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            boolean r0 = r1.f6313d
            if (r0 == 0) goto L8
            Vh.a.a(r2)
            return
        L8:
            r0 = 1
            r1.f6313d = r0
            zh.k<? super R> r1 = r1.f6310a
            r1.onError(r2)
            return
    }
}
