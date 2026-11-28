package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class i<E> extends Nj.AbstractC1687a<kotlin.Unit> implements Pj.h<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pj.c f15544d;

    public i(p108ei.e r2, Pj.c r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r0)
            r1.f15544d = r3
            return
    }

    @Override // Pj.v
    public final Yj.c A() {
            r0 = this;
            Pj.c r0 = r0.f15544d
            Yj.c r0 = r0.A()
            return r0
    }

    @Override // Pj.v
    public final java.lang.Object B() {
            r0 = this;
            Pj.c r0 = r0.f15544d
            java.lang.Object r0 = r0.B()
            return r0
    }

    @Override // Pj.w
    public final void D(Pj.r.b r1) {
            r0 = this;
            Pj.c r0 = r0.f15544d
            r0.D(r1)
            return
    }

    @Override // Pj.v
    public final java.lang.Object F(kotlin.coroutines.Continuation<? super E> r1) {
            r0 = this;
            Pj.c r0 = r0.f15544d
            java.lang.Object r0 = r0.F(r1)
            return r0
    }

    @Override // Pj.w
    public final boolean H(java.lang.Throwable r2) {
            r1 = this;
            Pj.c r1 = r1.f15544d
            r0 = 0
            boolean r1 = r1.h(r2, r0)
            return r1
    }

    @Override // Pj.w
    public final java.lang.Object I(E r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.c r0 = r0.f15544d
            java.lang.Object r0 = r0.I(r1, r2)
            return r0
    }

    @Override // Pj.w
    public final boolean J() {
            r0 = this;
            Pj.c r0 = r0.f15544d
            boolean r0 = r0.J()
            return r0
    }

    @Override // Nj.C1733x0
    public final void Q(java.util.concurrent.CancellationException r3) {
            r2 = this;
            Pj.c r0 = r2.f15544d
            r1 = 1
            r0.h(r3, r1)
            r2.P(r3)
            return
    }

    @Override // Nj.C1733x0, Nj.InterfaceC1721r0
    public final void a(java.util.concurrent.CancellationException r3) {
            r2 = this;
            boolean r0 = r2.e0()
            if (r0 == 0) goto L7
            return
        L7:
            if (r3 != 0) goto L13
            Nj.s0 r3 = new Nj.s0
            java.lang.String r0 = r2.T()
            r1 = 0
            r3.<init>(r0, r1, r2)
        L13:
            r2.Q(r3)
            return
    }

    @Override // Pj.w
    public final java.lang.Object e(E r1) {
            r0 = this;
            Pj.c r0 = r0.f15544d
            java.lang.Object r0 = r0.e(r1)
            return r0
    }

    @Override // Pj.v
    public final Pj.j<E> iterator() {
            r1 = this;
            Pj.c r1 = r1.f15544d
            r1.getClass()
            Pj.c$a r0 = new Pj.c$a
            r0.<init>(r1)
            return r0
    }

    @Override // Pj.v
    public final java.lang.Object s(Rj.n.a r1) {
            r0 = this;
            Pj.c r0 = r0.f15544d
            r0.getClass()
            java.lang.Object r0 = Pj.c.C(r0, r1)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            return r0
    }

    @Override // Pj.v
    public final Yj.c y() {
            r0 = this;
            Pj.c r0 = r0.f15544d
            Yj.c r0 = r0.y()
            return r0
    }
}
