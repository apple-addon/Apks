package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X<T> extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p466x0.C6752v<T> f82567L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p308oi.p<? super O1.l, ? super O1.a, ? extends kotlin.Pair<? extends p466x0.V<T>, ? extends T>> f82568M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O.D0 f82569Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f82570T;

    public X() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // O0.i.c
    public final void k2() {
            r1 = this;
            r0 = 0
            r1.f82570T = r0
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r7, p252m1.Z r8, long r9) {
            r6 = this;
            m1.y0 r8 = r8.z(r9)
            boolean r0 = r7.k0()
            if (r0 == 0) goto Le
            boolean r0 = r6.f82570T
            if (r0 != 0) goto L7f
        Le:
            int r0 = r8.f65019a
            int r1 = r8.f65020b
            long r2 = (long) r0
            r0 = 32
            long r2 = r2 << r0
            long r0 = (long) r1
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            oi.p<? super O1.l, ? super O1.a, ? extends kotlin.Pair<? extends x0.V<T>, ? extends T>> r2 = r6.f82568M
            O1.l r3 = new O1.l
            r3.<init>(r0)
            O1.a r0 = new O1.a
            r0.<init>(r9)
            java.lang.Object r9 = r2.invoke(r3, r0)
            kotlin.Pair r9 = (kotlin.Pair) r9
            x0.v<T> r10 = r6.f82567L
            java.lang.Object r0 = r9.getFirst()
            x0.V r0 = (p466x0.V) r0
            java.lang.Object r9 = r9.getSecond()
            x0.V r1 = r10.e()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 != 0) goto L7f
            z0.C0 r1 = r10.f82720m
            r1.setValue(r0)
            x0.d0 r0 = r10.f82713e
            Zj.c r0 = r0.f82594b
            boolean r1 = r0.f()
            if (r1 == 0) goto L7a
            r2 = 0
            x0.s r3 = r10.f82721n     // Catch: java.lang.Throwable -> L75
            x0.V r4 = r10.e()     // Catch: java.lang.Throwable -> L75
            float r4 = r4.c(r9)     // Catch: java.lang.Throwable -> L75
            boolean r5 = java.lang.Float.isNaN(r4)     // Catch: java.lang.Throwable -> L75
            if (r5 != 0) goto L6c
            p466x0.InterfaceC6738i.b(r3, r4)     // Catch: java.lang.Throwable -> L75
            r10.i(r2)     // Catch: java.lang.Throwable -> L75
        L6c:
            r10.h(r9)     // Catch: java.lang.Throwable -> L75
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L75
            r0.b(r2)
            goto L7a
        L75:
            r6 = move-exception
            r0.b(r2)
            throw r6
        L7a:
            if (r1 != 0) goto L7f
            r10.i(r9)
        L7f:
            boolean r9 = r7.k0()
            if (r9 != 0) goto L8c
            boolean r9 = r6.f82570T
            if (r9 == 0) goto L8a
            goto L8c
        L8a:
            r9 = 0
            goto L8d
        L8c:
            r9 = 1
        L8d:
            r6.f82570T = r9
            int r9 = r8.f65019a
            int r10 = r8.f65020b
            b0.w1 r0 = new b0.w1
            r1 = 2
            r0.<init>(r7, r6, r8, r1)
            bi.y r6 = p042bi.y.f36259a
            m1.b0 r6 = r7.G0(r9, r10, r6, r0)
            return r6
    }
}
