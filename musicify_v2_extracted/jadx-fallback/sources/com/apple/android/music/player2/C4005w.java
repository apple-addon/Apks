package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4005w implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.EnumC3996m[] f47479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<com.apple.android.music.player2.l0, java.lang.Integer, kotlin.Unit> f47480b;

    public C4005w(com.apple.android.music.player2.EnumC3996m[] r1, p308oi.p<? super com.apple.android.music.player2.l0, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.f47479a = r1
            r0.f47480b = r2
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
            goto L13c
        L41:
            com.apple.android.music.player2.m[] r1 = r0.f47479a
            r1 = r1[r2]
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r9 = S.C2062f1.e(r2, r3)
            r2 = 1673868896(0x63c53660, float:7.2758534E21)
            r8.P(r2)
            oi.p<com.apple.android.music.player2.l0, java.lang.Integer, kotlin.Unit> r0 = r0.f47480b
            boolean r2 = r8.O(r0)
            boolean r3 = r8.O(r1)
            r2 = r2 | r3
            java.lang.Object r3 = r8.A()
            if (r2 != 0) goto L68
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L71
        L68:
            L1.i r3 = new L1.i
            r2 = 3
            r3.<init>(r0, r2, r1)
            r8.t(r3)
        L71:
            r13 = r3
            oi.a r13 = (p308oi.a) r13
            r8.J()
            r11 = 0
            r14 = 15
            r10 = 0
            r12 = 0
            O0.i r0 = K.U.c(r9, r10, r11, r12, r13, r14)
            S.e$h r2 = S.C2057e.f18737g
            O0.e$b r3 = O0.c.a.f14349k
            r4 = 54
            S.a1 r2 = S.Y0.a(r2, r3, r8, r4)
            long r3 = r8.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r8.q()
            O0.i r0 = O0.h.c(r0, r8)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r8.k()
            if (r6 == 0) goto L13f
            r8.G()
            boolean r6 = r8.g()
            if (r6 == 0) goto Lb4
            r8.H(r5)
            goto Lb7
        Lb4:
            r8.r()
        Lb7:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r5, r8)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r8)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r2, r8)
            int r0 = r1.getTitle()
            java.lang.String r3 = O1.q.s(r8, r0)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r8.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.l
            z1.X r23 = r0.d(r8)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r2 = r8.y(r0)
            bc.a r2 = (p036bc.a) r2
            long r5 = r2.f35667z
            r26 = 0
            r27 = 131066(0x1fffa, float:1.83663E-40)
            r4 = 0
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
            int r2 = r1.e()
            r3 = 6
            b1.d r3 = p411u1.f.b(r2, r8, r3)
            int r1 = r1.getTitle()
            java.lang.String r4 = O1.q.s(r8, r1)
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r6 = r0.f35667z
            r5 = 0
            r9 = 0
            r10 = 4
            p446w0.R1.c(r3, r4, r5, r6, r8, r9, r10)
            r24 = r8
            r24.u()
        L13c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L13f:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
