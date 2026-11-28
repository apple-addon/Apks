package p506z0;

import p308oi.p;

/* JADX INFO: renamed from: z0.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7008x0<N> implements InterfaceC6959c<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC6959c<N> f86209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86211c;

    public C7008x0(InterfaceC6959c<N> interfaceC6959c, int i10) {
        this.f86209a = interfaceC6959c;
        this.f86210b = i10;
    }

    @Override // p506z0.InterfaceC6959c
    public final void a(Object obj, p pVar) {
        this.f86209a.a(obj, pVar);
    }

    @Override // p506z0.InterfaceC6959c
    public final N b() {
        return this.f86209a.b();
    }

    @Override // p506z0.InterfaceC6959c
    public final void c(int i10, int i11, int i12) {
        int i13 = this.f86211c == 0 ? this.f86210b : 0;
        this.f86209a.c(i10 + i13, i11 + i13, i12);
    }

    @Override // p506z0.InterfaceC6959c
    public final void d(int i10, int i11) {
        this.f86209a.d(i10 + (this.f86211c == 0 ? this.f86210b : 0), i11);
    }

    @Override // p506z0.InterfaceC6959c
    public final void e(int i10, N n10) {
        this.f86209a.e(i10 + (this.f86211c == 0 ? this.f86210b : 0), n10);
    }

    @Override // p506z0.InterfaceC6959c
    public final void i(int i10, N n10) {
        this.f86209a.i(i10 + (this.f86211c == 0 ? this.f86210b : 0), n10);
    }

    @Override // p506z0.InterfaceC6959c
    public final void j(N n10) {
        this.f86211c++;
        this.f86209a.j(n10);
    }

    @Override // p506z0.InterfaceC6959c
    public final void k() {
        this.f86209a.k();
    }

    @Override // p506z0.InterfaceC6959c
    public final void l() {
        if (!(this.f86211c > 0)) {
            C7003v.a("OffsetApplier up called with no corresponding down");
        }
        this.f86211c--;
        this.f86209a.l();
    }
}
