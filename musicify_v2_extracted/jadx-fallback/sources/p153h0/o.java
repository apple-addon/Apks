package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p291o1.AbstractC5575m implements p291o1.InterfaceC5565h, p172i0.h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p153h0.q f58998Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p150gi.i f58999T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p150gi.i f59000U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p308oi.l<? super p252m1.A, U0.d> f59001V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Nj.J0 f59002W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p506z0.M f59003X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public U0.d f59004Y;

    public o(p153h0.q r1, p308oi.l<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, p308oi.l<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, p308oi.l<? super p252m1.A, U0.d> r4) {
            r0 = this;
            r0.<init>()
            r0.f58998Q = r1
            gi.i r2 = (p150gi.i) r2
            r0.f58999T = r2
            gi.i r3 = (p150gi.i) r3
            r0.f59000U = r3
            r0.f59001V = r4
            I.Q r1 = new I.Q
            r2 = 9
            r1.<init>(r0, r2)
            z0.M r1 = C4.f.f(r1)
            r0.f59003X = r1
            U0.d r1 = U0.d.f21744e
            r0.f59004Y = r1
            return
    }

    @Override // p172i0.h
    public final U0.d I(p252m1.A r2) {
            r1 = this;
            boolean r0 = r1.f14366H
            if (r0 != 0) goto L7
            U0.d r1 = r1.f59004Y
            return r1
        L7:
            oi.l<? super m1.A, U0.d> r0 = r1.f59001V
            java.lang.Object r2 = r0.invoke(r2)
            U0.d r2 = (U0.d) r2
            if (r2 != 0) goto L14
            U0.d r1 = r1.f59004Y
            return r1
        L14:
            r1.f59004Y = r2
            return r2
    }

    @Override // p172i0.h
    public final long N(p252m1.A r1) {
            r0 = this;
            U0.d r0 = r0.I(r1)
            long r0 = r0.f()
            return r0
    }

    @Override // p172i0.h
    public final p090e0.c Y() {
            r0 = this;
            z0.M r0 = r0.f59003X
            java.lang.Object r0 = r0.getValue()
            e0.c r0 = (p090e0.c) r0
            return r0
    }

    @Override // O0.i.c
    public final void j2() {
            r2 = this;
            h0.q r0 = r2.f58998Q
            h0.p r1 = p153h0.p.Attached
            r0.f59006b = r1
            r0.f59005a = r2
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r1 = this;
            h0.q r1 = r1.f58998Q
            h0.p r0 = p153h0.p.Detached
            r1.f59006b = r0
            r0 = 0
            r1.f59005a = r0
            return
    }
}
