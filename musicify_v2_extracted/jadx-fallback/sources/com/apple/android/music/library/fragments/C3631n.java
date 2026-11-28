package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3631n implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Oa.d> f44026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Aa.m f44027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Oa.d f44028c;

    public C3631n(java.util.List r1, Aa.m r2, Oa.d r3) {
            r0 = this;
            r0.<init>()
            r0.f44026a = r1
            r0.f44027b = r2
            r0.f44028c = r3
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r29, java.lang.Integer r30, p506z0.InterfaceC6988n r31, java.lang.Integer r32) {
            r28 = this;
            r0 = r28
            r1 = r29
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r30
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r8 = r31
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r3 = r32
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$items"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 48
            if (r1 != 0) goto L2f
            boolean r1 = r8.e(r2)
            if (r1 == 0) goto L2c
            r1 = 32
            goto L2e
        L2c:
            r1 = 16
        L2e:
            r3 = r3 | r1
        L2f:
            r1 = r3 & 145(0x91, float:2.03E-43)
            r3 = 144(0x90, float:2.02E-43)
            if (r1 != r3) goto L41
            boolean r1 = r8.j()
            if (r1 != 0) goto L3c
            goto L41
        L3c:
            r8.I()
            goto L18f
        L41:
            java.util.List<Oa.d> r1 = r0.f44026a
            java.lang.Object r1 = r1.get(r2)
            Oa.d r1 = (Oa.d) r1
            O0.i$a r2 = O0.i.a.f14365a
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r2, r11)
            float r4 = com.apple.android.music.ui.modal.H.f50681b
            O0.i r12 = S.C2062f1.f(r3, r4)
            r3 = -236460385(0xfffffffff1e7e69f, float:-2.2966349E30)
            r8.P(r3)
            Aa.m r3 = r0.f44027b
            boolean r4 = r8.O(r3)
            boolean r5 = r8.O(r1)
            r4 = r4 | r5
            java.lang.Object r5 = r8.A()
            if (r4 != 0) goto L72
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r4) goto L7b
        L72:
            Sa.q r5 = new Sa.q
            r4 = 3
            r5.<init>(r3, r4, r1)
            r8.t(r5)
        L7b:
            r16 = r5
            oi.a r16 = (p308oi.a) r16
            r8.J()
            r14 = 0
            r17 = 15
            r13 = 0
            r15 = 0
            O0.i r3 = K.U.c(r12, r13, r14, r15, r16, r17)
            S.e$k r4 = S.C2057e.f18731a
            O0.e$b r5 = O0.c.a.f14349k
            r6 = 54
            S.a1 r4 = S.Y0.a(r4, r5, r8, r6)
            long r9 = r8.m()
            int r5 = java.lang.Long.hashCode(r9)
            z0.J0 r7 = r8.q()
            O0.i r3 = O0.h.c(r3, r8)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r8.k()
            if (r10 == 0) goto L192
            r8.G()
            boolean r10 = r8.g()
            if (r10 == 0) goto Lbf
            r8.H(r9)
            goto Lc2
        Lbf:
            r8.r()
        Lc2:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r9, r8)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r4, r8)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r8)
            z0.E1 r3 = p312p1.C5675o0.f67966h
            java.lang.Object r3 = r8.y(r3)
            O1.c r3 = (O1.c) r3
            float r3 = r3.y1()
            int r4 = r1.a()
            java.lang.String r4 = O1.q.s(r8, r4)
            Oa.d r0 = r0.f44028c
            r12 = 0
            if (r0 != r1) goto Lfa
            r0 = 1
            goto Lfb
        Lfa:
            r0 = r12
        Lfb:
            float r1 = com.apple.android.music.ui.modal.H.f50686g
            float r1 = r1 * r3
            O0.i r13 = S.C2062f1.f(r2, r1)
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r8.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35822g
            r14 = 0
            r18 = 11
            r15 = 0
            r17 = 0
            r16 = r1
            O0.i r5 = S.O0.j(r13, r14, r15, r16, r17, r18)
            r1 = 2131231945(0x7f0804c9, float:1.8079985E38)
            b1.d r3 = p411u1.f.b(r1, r8, r6)
            r1 = -134895525(0xfffffffff7f5a85b, float:-9.965058E33)
            r8.P(r1)
            if (r0 == 0) goto L133
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35667z
        L131:
            r6 = r0
            goto L136
        L133:
            long r0 = V0.C2558y.f23310h
            goto L131
        L136:
            r8.J()
            r9 = 0
            r10 = 0
            p446w0.R1.c(r3, r4, r5, r6, r8, r9, r10)
            r3 = r4
            double r0 = (double) r11
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L147
            goto L14c
        L147:
            java.lang.String r0 = "invalid weight; must be greater than zero"
            T.a.a(r0)
        L14c:
            S.x0 r4 = new S.x0
            r4.<init>(r11, r12)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r8.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.l
            z1.X r23 = r0.d(r8)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r5 = r0.f35667z
            r26 = 0
            r27 = 131064(0x1fff8, float:1.8366E-40)
            r24 = r8
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 0
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            r8.u()
        L18f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L192:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
