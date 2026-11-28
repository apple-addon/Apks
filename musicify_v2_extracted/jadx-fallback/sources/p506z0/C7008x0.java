package p506z0;

/* JADX INFO: renamed from: z0.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7008x0<N> implements p506z0.InterfaceC6959c<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.InterfaceC6959c<N> f86209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86211c;

    public C7008x0(p506z0.InterfaceC6959c<N> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f86209a = r1
            r0.f86210b = r2
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void a(java.lang.Object r1, p308oi.p r2) {
            r0 = this;
            z0.c<N> r0 = r0.f86209a
            r0.a(r1, r2)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final N b() {
            r0 = this;
            z0.c<N> r0 = r0.f86209a
            java.lang.Object r0 = r0.b()
            return r0
    }

    @Override // p506z0.InterfaceC6959c
    public final void c(int r2, int r3, int r4) {
            r1 = this;
            int r0 = r1.f86211c
            if (r0 != 0) goto L7
            int r0 = r1.f86210b
            goto L8
        L7:
            r0 = 0
        L8:
            int r2 = r2 + r0
            int r3 = r3 + r0
            z0.c<N> r1 = r1.f86209a
            r1.c(r2, r3, r4)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void d(int r2, int r3) {
            r1 = this;
            int r0 = r1.f86211c
            if (r0 != 0) goto L7
            int r0 = r1.f86210b
            goto L8
        L7:
            r0 = 0
        L8:
            int r2 = r2 + r0
            z0.c<N> r1 = r1.f86209a
            r1.d(r2, r3)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void e(int r2, N r3) {
            r1 = this;
            int r0 = r1.f86211c
            if (r0 != 0) goto L7
            int r0 = r1.f86210b
            goto L8
        L7:
            r0 = 0
        L8:
            int r2 = r2 + r0
            z0.c<N> r1 = r1.f86209a
            r1.e(r2, r3)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void i(int r2, N r3) {
            r1 = this;
            int r0 = r1.f86211c
            if (r0 != 0) goto L7
            int r0 = r1.f86210b
            goto L8
        L7:
            r0 = 0
        L8:
            int r2 = r2 + r0
            z0.c<N> r1 = r1.f86209a
            r1.i(r2, r3)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void j(N r2) {
            r1 = this;
            int r0 = r1.f86211c
            int r0 = r0 + 1
            r1.f86211c = r0
            z0.c<N> r1 = r1.f86209a
            r1.j(r2)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void k() {
            r0 = this;
            z0.c<N> r0 = r0.f86209a
            r0.k()
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void l() {
            r1 = this;
            int r0 = r1.f86211c
            if (r0 <= 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 != 0) goto Le
            java.lang.String r0 = "OffsetApplier up called with no corresponding down"
            p506z0.C7003v.a(r0)
        Le:
            int r0 = r1.f86211c
            int r0 = r0 + (-1)
            r1.f86211c = r0
            z0.c<N> r1 = r1.f86209a
            r1.l()
            return
    }
}
