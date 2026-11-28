package U;

/* JADX INFO: renamed from: U.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2407g implements W.InterfaceC2657p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.L f21662a;

    public C2407g(U.L r1) {
            r0 = this;
            r0.<init>()
            r0.f21662a = r1
            return
    }

    @Override // W.InterfaceC2657p
    public final int a() {
            r4 = this;
            U.L r4 = r4.f21662a
            U.w r0 = r4.j()
            java.util.List r0 = r0.h()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            r4 = 0
            return r4
        L12:
            U.w r0 = r4.j()
            O.D0 r1 = r0.a()
            O.D0 r2 = O.D0.Vertical
            if (r1 != r2) goto L2a
            long r0 = r0.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
        L28:
            int r0 = (int) r0
            goto L32
        L2a:
            long r0 = r0.c()
            r2 = 32
            long r0 = r0 >> r2
            goto L28
        L32:
            U.w r4 = r4.j()
            int r4 = Bh.b.l(r4)
            r1 = 1
            if (r4 != 0) goto L3e
            goto L41
        L3e:
            int r0 = r0 / r4
            if (r0 >= r1) goto L42
        L41:
            return r1
        L42:
            return r0
    }

    @Override // W.InterfaceC2657p
    public final boolean b() {
            r0 = this;
            U.L r0 = r0.f21662a
            U.w r0 = r0.j()
            java.util.List r0 = r0.h()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    @Override // W.InterfaceC2657p
    public final int c() {
            r1 = this;
            U.L r1 = r1.f21662a
            int r1 = r1.h()
            r0 = 0
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    @Override // W.InterfaceC2657p
    public final int d() {
            r1 = this;
            int r0 = r1.getItemCount()
            int r0 = r0 + (-1)
            U.L r1 = r1.f21662a
            U.w r1 = r1.j()
            java.util.List r1 = r1.h()
            java.lang.Object r1 = p042bi.v.l0(r1)
            U.l r1 = (U.InterfaceC2412l) r1
            int r1 = r1.getIndex()
            int r1 = java.lang.Math.min(r0, r1)
            return r1
    }

    @Override // W.InterfaceC2657p
    public final int getItemCount() {
            r0 = this;
            U.L r0 = r0.f21662a
            U.w r0 = r0.j()
            int r0 = r0.k()
            return r0
    }
}
