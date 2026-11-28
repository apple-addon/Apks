package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.NavTabsViewModel f41579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f41581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O4.H f41582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F7.p f41583e;

    public o(com.apple.android.music.common.NavTabsViewModel r1, com.apple.android.music.common.fragment.MusicContentFragment r2, p506z0.InterfaceC7000t0 r3, O4.H r4, F7.p r5) {
            r0 = this;
            r0.<init>()
            r0.f41579a = r1
            r0.f41580b = r2
            r0.f41581c = r3
            r0.f41582d = r4
            r0.f41583e = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r17 = this;
            r0 = r17
            r5 = r18
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            r1 = r19
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = 3
            r1 = r1 & r2
            r3 = 2
            if (r1 != r3) goto L1f
            boolean r1 = r5.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r5.I()
            goto L1dc
        L1f:
            Ba.j0 r1 = Ba.j0.f1143a
            O0.i$a r1 = O0.i.a.f14365a
            r3 = 0
            O0.i r1 = S.C2062f1.w(r1, r3, r2)
            r2 = -1959433268(0xffffffff8b356bcc, float:-3.494043E-32)
            r5.P(r2)
            com.apple.android.music.common.NavTabsViewModel r2 = r0.f41579a
            boolean r4 = r5.C(r2)
            com.apple.android.music.common.fragment.MusicContentFragment r6 = r0.f41580b
            boolean r7 = r5.C(r6)
            r4 = r4 | r7
            java.lang.Object r7 = r5.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != 0) goto L45
            if (r7 != r8) goto L4e
        L45:
            com.apple.android.music.collection.mediaapi.fragment.k0 r7 = new com.apple.android.music.collection.mediaapi.fragment.k0
            r4 = 1
            r7.<init>(r2, r4, r6)
            r5.t(r7)
        L4e:
            oi.l r7 = (p308oi.l) r7
            r5.J()
            O0.i r1 = p252m1.C5460n0.a(r1, r7)
            r4 = 2131165592(0x7f070198, float:1.7945405E38)
            float r4 = E1.M.f(r5, r4)
            z0.E1 r7 = Rb.n.f17011f
            java.lang.Object r9 = r5.y(r7)
            bc.f r9 = (p036bc.f) r9
            a0.g r9 = r9.f35686k
            O0.i r1 = com.apple.android.music.utils.ExtensionsKt.d(r1, r4, r9)
            z0.t0 r9 = r0.f41581c
            java.lang.Object r4 = r9.getValue()
            Ba.l0 r4 = (Ba.l0) r4
            r10 = 2131165398(0x7f0700d6, float:1.7945012E38)
            float r10 = E1.M.f(r5, r10)
            float r10 = com.apple.android.music.utils.ExtensionsKt.B(r10, r5)
            int r11 = java.lang.Float.floatToRawIntBits(r10)
            long r11 = (long) r11
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r13 = (long) r10
            r10 = 32
            long r10 = r11 << r10
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r13 & r15
            long r10 = r10 | r12
            java.lang.String r12 = "$this$applyColorSchemeRoundRect"
            kotlin.jvm.internal.l.g(r1, r12)
            if (r4 == 0) goto Lad
            Ba.l0 r12 = Ba.l0.f1160c
            boolean r12 = r4.equals(r12)
            if (r12 != 0) goto Lad
            Ba.h0 r12 = new Ba.h0
            r12.<init>(r4, r10)
            O0.i r1 = S0.l.a(r1, r12)
        Lad:
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r10 = r5.y(r4)
            bc.a r10 = (p036bc.a) r10
            long r10 = r10.f35632S
            java.lang.Object r12 = r5.y(r7)
            bc.f r12 = (p036bc.f) r12
            a0.g r12 = r12.f35686k
            O0.i r1 = K.C1565w.b(r1, r10, r12)
            r10 = 2131165282(0x7f070062, float:1.7944777E38)
            float r10 = E1.M.f(r5, r10)
            java.lang.Object r4 = r5.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r11 = r4.f35633T
            java.lang.Object r4 = r5.y(r7)
            bc.f r4 = (p036bc.f) r4
            a0.g r4 = r4.f35686k
            O0.i r1 = K.E.a(r10, r11, r1, r4)
            S.e$k r4 = S.C2057e.f18731a
            O0.e$b r7 = O0.c.a.f14348j
            r10 = 0
            S.a1 r4 = S.Y0.a(r4, r7, r5, r10)
            long r11 = r5.m()
            int r7 = java.lang.Long.hashCode(r11)
            z0.J0 r11 = r5.q()
            O0.i r1 = O0.h.c(r1, r5)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r13 = r5.k()
            if (r13 == 0) goto L1df
            r5.G()
            boolean r3 = r5.g()
            if (r3 == 0) goto L111
            r5.H(r12)
            goto L114
        L111:
            r5.r()
        L114:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r3, r5)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r3, r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r3, r5)
            r6.f1(r5, r10)
            androidx.lifecycle.H r1 = r2.getGetBottomTabsLiveData()
            z0.t0 r1 = com.apple.android.music.library3.librarypin.j.g(r1, r5)
            r3 = -1608173542(0xffffffffa025381a, float:-1.3994606E-19)
            r5.P(r3)
            boolean r3 = r5.C(r2)
            boolean r4 = r5.C(r6)
            r3 = r3 | r4
            O4.H r4 = r0.f41582d
            boolean r7 = r5.C(r4)
            r3 = r3 | r7
            F7.p r0 = r0.f41583e
            boolean r7 = r5.O(r0)
            r3 = r3 | r7
            java.lang.Object r7 = r5.A()
            if (r3 != 0) goto L161
            if (r7 != r8) goto L169
        L161:
            com.apple.android.music.common.fragment.n r7 = new com.apple.android.music.common.fragment.n
            r7.<init>(r2, r6, r4, r0)
            r5.t(r7)
        L169:
            r4 = r7
            oi.l r4 = (p308oi.l) r4
            r5.J()
            r0 = 2131099724(0x7f06004c, float:1.781181E38)
            long r7 = p411u1.a.a(r5, r0)
            java.lang.Object r0 = r1.getValue()
            java.util.List r0 = (java.util.List) r0
            r1 = -1608148561(0xffffffffa02599af, float:-1.4026893E-19)
            r5.P(r1)
            if (r0 != 0) goto L185
            goto L1d6
        L185:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r10 = r0.iterator()
        L18b:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L1d6
            java.lang.Object r0 = r10.next()
            r1 = r0
            com.apple.android.music.common.y r1 = (com.apple.android.music.common.C3569y) r1
            java.lang.Object r0 = r9.getValue()
            Ba.l0 r0 = (Ba.l0) r0
            Ba.l0 r2 = Ba.l0.f1160c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L1a9
            r2 = r7
        L1a7:
            r0 = r6
            goto L1d0
        L1a9:
            int r0 = F3.m.L(r7)
            java.lang.Object r2 = r9.getValue()
            Ba.l0 r2 = (Ba.l0) r2
            oi.a<java.lang.Integer> r2 = r2.f1162b
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r3 = r9.getValue()
            Ba.l0 r3 = (Ba.l0) r3
            boolean r3 = r3.f1161a
            int r0 = com.apple.android.music.utils.F.a(r0, r2, r3)
            long r2 = F3.m.c(r0)
            goto L1a7
        L1d0:
            r6 = 0
            r0.g1(r1, r2, r4, r5, r6)
            r6 = r0
            goto L18b
        L1d6:
            r5.J()
            r5.u()
        L1dc:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1df:
            Nj.K.g()
            throw r3
    }
}
