package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.K f50668a;

    public F(com.apple.android.music.ui.modal.K r1) {
            r0 = this;
            r0.<init>()
            r0.f50668a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r25, p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r24 = this;
            r0 = 1
            r1 = r25
            U.d r1 = (U.InterfaceC2404d) r1
            r6 = r26
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r27
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L22
            boolean r1 = r6.j()
            if (r1 != 0) goto L25
        L22:
            r1 = r24
            goto L2a
        L25:
            r6.I()
            goto L1ef
        L2a:
            com.apple.android.music.ui.modal.K r1 = r1.f50668a
            r9 = 0
            com.apple.android.music.ui.modal.Z r2 = r1.f50709d
            if (r2 == 0) goto L34
            com.apple.android.music.ui.modal.c0 r2 = r2.f50833c
            goto L35
        L34:
            r2 = r9
        L35:
            r3 = -399862873(0xffffffffe82a93a7, float:-3.222104E24)
            r6.P(r3)
            O0.i$a r10 = O0.i.a.f14365a
            r11 = 0
            if (r2 != 0) goto L41
            goto L60
        L41:
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r3 = r6.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35822g
            O0.i r3 = S.C2062f1.f(r10, r3)
            E1.M.c(r3, r6)
            com.apple.android.music.ui.modal.C4089b0.a(r2, r6, r11)
            r2 = 6
            float r2 = (float) r2
            O0.i r2 = S.C2062f1.f(r10, r2)
            E1.M.c(r2, r6)
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L60:
            r6.J()
            O0.i r2 = Bh.b.g(r10)
            float r3 = com.apple.android.music.ui.modal.H.f50690k
            r4 = 0
            r5 = 2
            O0.i r2 = S.O0.h(r2, r3, r4, r5)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            S.z r3 = S.C2099x.a(r3, r4, r6, r11)
            long r4 = r6.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r6.q()
            O0.i r2 = O0.h.c(r2, r6)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r6.k()
            if (r8 == 0) goto L1f2
            r6.G()
            boolean r8 = r6.g()
            if (r8 == 0) goto La1
            r6.H(r7)
            goto La4
        La1:
            r6.r()
        La4:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r6)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r6)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r6)
            r2 = 1679401024(0x6419a040, float:1.1335596E22)
            r6.P(r2)
            java.util.ArrayList r2 = r1.f50706a
            java.util.Iterator r12 = r2.iterator()
            r2 = r11
        Lce:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L1e9
            java.lang.Object r3 = r12.next()
            int r13 = r2 + 1
            if (r2 < 0) goto L1e5
            com.apple.android.music.ui.modal.Z r3 = (com.apple.android.music.ui.modal.Z) r3
            com.apple.android.music.ui.modal.c0 r2 = r3.f50833c
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r10, r2)
            float r4 = com.apple.android.music.ui.modal.H.f50691m
            O0.i r14 = S.C2062f1.f(r2, r4)
            int r2 = r1.f50708c
            int r4 = r3.f50835e
            if (r4 != r2) goto Lf4
            r15 = r0
            goto Lf5
        Lf4:
            r15 = r11
        Lf5:
            w1.l r5 = new w1.l
            r7 = 3
            r5.<init>(r7)
            r7 = -542727076(0xffffffffdfa6a45c, float:-2.4015647E19)
            r6.P(r7)
            boolean r7 = r6.C(r3)
            java.lang.Object r8 = r6.A()
            if (r7 != 0) goto L10f
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r7) goto L118
        L10f:
            I.q0 r8 = new I.q0
            r7 = 7
            r8.<init>(r3, r7)
            r6.t(r8)
        L118:
            r18 = r8
            oi.a r18 = (p308oi.a) r18
            r6.J()
            r16 = 0
            r19 = 10
            r17 = r5
            O0.i r5 = Z.c.b(r14, r15, r16, r17, r18, r19)
            O0.e$b r7 = O0.c.a.f14349k
            S.e$k r8 = S.C2057e.f18731a
            float r8 = com.apple.android.music.ui.modal.H.l
            S.e$j r8 = S.C2057e.g(r8)
            r14 = 54
            S.a1 r7 = S.Y0.a(r8, r7, r6, r14)
            long r14 = r6.m()
            int r8 = java.lang.Long.hashCode(r14)
            z0.J0 r14 = r6.q()
            O0.i r5 = O0.h.c(r5, r6)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r16 = r6.k()
            if (r16 == 0) goto L1e1
            r6.G()
            boolean r16 = r6.g()
            if (r16 == 0) goto L163
            r6.H(r15)
            goto L166
        L163:
            r6.r()
        L166:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r15, r6)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r7, r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r7, r6)
            r5 = -1977128061(0xffffffff8a276b83, float:-8.060978E-33)
            r6.P(r5)
            com.apple.android.music.ui.modal.c0 r14 = r3.f50833c
            if (r14 == 0) goto L1d3
            if (r4 != r2) goto L191
            r2 = r0
            goto L192
        L191:
            r2 = r11
        L192:
            w0.x3 r15 = new w0.x3
            com.apple.android.music.ui.modal.X r3 = r3.f50832b
            if (r3 == 0) goto L19d
            long r3 = r3.f50813e
        L19a:
            r16 = r3
            goto L1a0
        L19d:
            long r3 = V0.C2558y.f23308f
            goto L19a
        L1a0:
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r4 = r6.y(r3)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35642b
            java.lang.Object r7 = r6.y(r3)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35642b
            java.lang.Object r3 = r6.y(r3)
            bc.a r3 = (p036bc.a) r3
            r24 = r1
            long r0 = r3.f35642b
            r22 = r0
            r18 = r4
            r20 = r7
            r15.<init>(r16, r18, r20, r22)
            r7 = 48
            r8 = 44
            r3 = 0
            r4 = 0
            r5 = r15
            p446w0.C6543z3.a(r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.ui.modal.C4089b0.b(r14, r6, r11)
            goto L1d5
        L1d3:
            r24 = r1
        L1d5:
            r6.J()
            r6.u()
            r1 = r24
            r2 = r13
            r0 = 1
            goto Lce
        L1e1:
            Nj.K.g()
            throw r9
        L1e5:
            p042bi.o.z()
            throw r9
        L1e9:
            r6.J()
            r6.u()
        L1ef:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1f2:
            Nj.K.g()
            throw r9
    }
}
