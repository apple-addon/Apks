package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements J4.C1391e1.c, C3.InterfaceC0997o, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8193b;

    public /* synthetic */ N(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8192a = r1
            r0.f8193b = r2
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r7) {
            r6 = this;
            J4.n4 r7 = (J4.n4) r7
            java.lang.Object r0 = r6.f8192a
            J4.i4 r0 = (J4.i4) r0
            r0.getClass()
            java.lang.Object r6 = r6.f8193b
            z3.P r6 = (p509z3.P) r6
            Uf.G<z3.N, z3.O> r1 = r6.f86605H
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L16
            goto L5d
        L16:
            z3.P$b r6 = r6.a()
            z3.P$b r6 = r6.c()
            Uf.C r1 = r1.i()
            Uf.z0 r1 = r1.r()
        L26:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L59
            java.lang.Object r2 = r1.next()
            z3.O r2 = (p509z3.O) r2
            z3.N r3 = r2.f86557a
            Uf.k0 r4 = r0.f8628j
            Uf.k0<V, K> r4 = r4.f22819h
            java.lang.String r3 = r3.f86551b
            java.lang.Object r3 = r4.get(r3)
            z3.N r3 = (p509z3.N) r3
            if (r3 == 0) goto L55
            z3.N r4 = r2.f86557a
            int r4 = r4.f86550a
            int r5 = r3.f86550a
            if (r4 != r5) goto L55
            z3.O r4 = new z3.O
            Uf.E<java.lang.Integer> r2 = r2.f86558b
            r4.<init>(r3, r2)
            r6.a(r4)
            goto L26
        L55:
            r6.a(r2)
            goto L26
        L59:
            z3.P r6 = r6.b()
        L5d:
            r7.M(r6)
            return
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3) {
            r1 = this;
            com.apple.android.music.F0 r2 = (com.apple.android.music.F0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f8193b
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r0
            java.lang.Object r1 = r1.f8192a
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.profiles.BaseProfileEpoxyController.f(r1, r0, r2, r3)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r8, int r9) {
            r7 = this;
            r0 = 1
            java.lang.Object r1 = r7.f8192a
            J4.e1 r1 = (J4.C1391e1) r1
            r1.getClass()
            z3.i r2 = new z3.i
            Uf.E$b r3 = Uf.E.f22670b
            Uf.E$a r3 = new Uf.E$a
            r3.<init>()
            r4 = 0
        L12:
            java.lang.Object r5 = r7.f8193b
            java.util.List r5 = (java.util.List) r5
            int r6 = r5.size()
            if (r4 >= r6) goto L2f
            java.lang.Object r5 = r5.get(r4)
            z3.w r5 = (p509z3.C7059w) r5
            int r6 = r1.x0()
            android.os.Bundle r5 = r5.d(r6, r0)
            r3.c(r5)
            int r4 = r4 + r0
            goto L12
        L2f:
            Uf.l0 r7 = r3.g()
            r2.<init>(r7)
            J4.z1 r7 = r1.f8499c
            r8.Y(r7, r9, r2)
            return
    }
}
