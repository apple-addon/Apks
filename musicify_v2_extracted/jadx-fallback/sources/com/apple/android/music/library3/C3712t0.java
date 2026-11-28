package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3712t0 extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f44780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.n f44781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U5.C2449x f44783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.U0 f44785f;

    public C3712t0(p506z0.InterfaceC7000t0 r1, U1.n r2, p308oi.a r3, U5.C2449x r4, Q7.e r5, com.apple.android.music.collection.mediaapi.fragment.U0 r6) {
            r0 = this;
            r0.f44780a = r1
            r0.f44781b = r2
            r0.f44782c = r3
            r0.f44783d = r4
            r0.f44784e = r5
            r0.f44785f = r6
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r50, java.lang.Integer r51) {
            r49 = this;
            r0 = r49
            r1 = 2
            r2 = 0
            r3 = 1
            r8 = r50
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r4 = r51
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r11 = 3
            r4 = r4 & r11
            if (r4 != r1) goto L21
            boolean r4 = r8.j()
            if (r4 != 0) goto L1c
            goto L21
        L1c:
            r8.I()
            goto L4ef
        L21:
            z0.t0 r4 = r0.f44780a
            kotlin.Unit r5 = kotlin.Unit.f62964a
            r4.setValue(r5)
            U1.n r12 = r0.f44781b
            int r13 = r12.f21798b
            r12.n()
            r4 = -543272489(0xffffffffdf9e51d7, float:-2.2816271E19)
            r8.P(r4)
            r4 = 2131166703(0x7f0705ef, float:1.7947659E38)
            float r5 = E1.M.f(r8, r4)
            U1.j$b r5 = r12.f(r5)
            float r4 = E1.M.f(r8, r4)
            U1.j$b r16 = r12.d(r4)
            r14 = 2131166706(0x7f0705f2, float:1.7947665E38)
            float r4 = E1.M.f(r8, r14)
            U1.j$a r15 = r12.g(r4)
            float r4 = E1.M.f(r8, r14)
            U1.j$a r4 = r12.c(r4)
            U1.n$b r6 = r12.m()
            U1.n r6 = r6.f21816a
            U1.g r7 = r6.l()
            U1.g r9 = r6.l()
            U1.g r10 = r6.l()
            r23 = r13
            U1.g r13 = r6.l()
            r50 = r13
            U1.g r13 = r6.l()
            U1.g r21 = r6.l()
            U1.D[] r6 = new U1.D[r1]
            r6[r2] = r50
            r6[r3] = r10
            float r14 = (float) r2
            r17 = r3
            U1.E r3 = new U1.E
            int r18 = r12.h()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r18)
            r3.<init>(r11)
            Y1.a r11 = new Y1.a
            char[] r1 = new char[r2]
            r11.<init>(r1)
            r1 = r2
        L9b:
            r2 = 2
            if (r1 >= r2) goto Lb2
            r2 = r6[r1]
            java.lang.Object r2 = r2.a()
            java.lang.String r2 = r2.toString()
            Y1.h r2 = Y1.h.s(r2)
            r11.s(r2)
            int r1 = r1 + 1
            goto L9b
        Lb2:
            Y1.f r1 = r12.b(r3)
            java.lang.String r2 = "type"
            r19 = r6
            java.lang.String r6 = "barrier"
            r1.R(r2, r6)
            java.lang.String r2 = "direction"
            java.lang.String r6 = "bottom"
            r1.R(r2, r6)
            java.lang.String r2 = "margin"
            r1.Q(r2, r14)
            java.lang.String r2 = "contains"
            r1.P(r2, r11)
            r1 = 15
            r12.j(r1)
            r1 = 0
            r2 = 2
        Ld7:
            if (r1 >= r2) goto Le5
            r6 = r19[r1]
            int r6 = r6.hashCode()
            r12.j(r6)
            int r1 = r1 + 1
            goto Ld7
        Le5:
            int r1 = java.lang.Float.hashCode(r14)
            r12.j(r1)
            U1.j$a r1 = new U1.j$a
            java.lang.Object r2 = r3.f21758a
            r6 = 0
            r1.<init>(r2, r6, r3)
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 0
            r11 = 3
            O0.i r29 = S.C2062f1.w(r2, r3, r11)
            r6 = -987332070(0xffffffffc526821a, float:-2664.1313)
            r8.P(r6)
            U5.x r6 = r0.f44783d
            boolean r14 = r8.O(r6)
            java.lang.Object r11 = r8.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != 0) goto L112
            if (r11 != r3) goto L11c
        L112:
            Ri.j r11 = new Ri.j
            r14 = r17
            r11.<init>(r6, r14)
            r8.t(r11)
        L11c:
            r33 = r11
            oi.a r33 = (p308oi.a) r33
            r8.J()
            r31 = 0
            r34 = 15
            r30 = 0
            r32 = 0
            O0.i r6 = K.U.c(r29, r30, r31, r32, r33, r34)
            r11 = -987328815(0xffffffffc5268ed1, float:-2664.926)
            r8.P(r11)
            java.lang.Object r11 = r8.A()
            if (r11 != r3) goto L140
            com.apple.android.music.library3.j0 r11 = com.apple.android.music.library3.C3693j0.f44646a
            r8.t(r11)
        L140:
            oi.l r11 = (p308oi.l) r11
            r8.J()
            O0.i r6 = U1.n.k(r6, r7, r11)
            r11 = 0
            com.apple.android.music.library3.C3716v0.a(r6, r8, r11)
            Q7.e r11 = r0.f44784e
            int r6 = r11.f15700c
            r14 = 6
            b1.d r6 = p411u1.f.b(r6, r8, r14)
            r14 = 2131166712(0x7f0705f8, float:1.7947677E38)
            r17 = r6
            float r6 = E1.M.f(r8, r14)
            O0.i r6 = S.C2062f1.f(r2, r6)
            float r14 = E1.M.f(r8, r14)
            O0.i r6 = S.C2062f1.s(r6, r14)
            r14 = -987312978(0xffffffffc526ccae, float:-2668.7925)
            r8.P(r14)
            boolean r14 = r8.O(r5)
            boolean r18 = r8.O(r15)
            r14 = r14 | r18
            boolean r18 = r8.O(r4)
            r14 = r14 | r18
            r19 = r7
            java.lang.Object r7 = r8.A()
            if (r14 != 0) goto L18b
            if (r7 != r3) goto L193
        L18b:
            com.apple.android.music.library3.k0 r7 = new com.apple.android.music.library3.k0
            r7.<init>(r5, r15, r4)
            r8.t(r7)
        L193:
            oi.l r7 = (p308oi.l) r7
            r8.J()
            O0.i r6 = U1.n.k(r6, r9, r7)
            r5 = 2131100658(0x7f0603f2, float:1.7813704E38)
            r7 = r4
            long r4 = p411u1.a.a(r8, r5)
            r14 = r7
            V0.r r7 = new V0.r
            r25 = r12
            r12 = 5
            r7.<init>(r4, r12)
            r18 = r9
            r9 = 24624(0x6030, float:3.4506E-41)
            r4 = r10
            r10 = 40
            java.lang.String r5 = ""
            r27 = r13
            r28 = r14
            r13 = r18
            r12 = r19
            r0 = r21
            r14 = r4
            r4 = r17
            K.A0.b(r4, r5, r6, r7, r8, r9, r10)
            r4 = 2131166705(0x7f0705f1, float:1.7947663E38)
            float r4 = E1.M.f(r8, r4)
            java.lang.String r5 = r11.f15699b
            java.lang.String r29 = ""
            if (r5 != 0) goto L1d5
            r5 = r29
        L1d5:
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r7 = r8.y(r6)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.f35710n
            z1.X r7 = r7.d(r8)
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r10 = r8.y(r9)
            bc.a r10 = (p036bc.a) r10
            r30 = r5
            r31 = r6
            long r5 = r10.f35667z
            r10 = -987280002(0xffffffffc5274d7e, float:-2676.8433)
            r8.P(r10)
            boolean r10 = r8.O(r13)
            boolean r17 = r8.O(r12)
            r10 = r10 | r17
            boolean r17 = r8.d(r4)
            r10 = r10 | r17
            boolean r17 = r8.O(r15)
            r10 = r10 | r17
            boolean r17 = r8.O(r1)
            r10 = r10 | r17
            r22 = r1
            java.lang.Object r1 = r8.A()
            if (r10 != 0) goto L223
            if (r1 != r3) goto L21e
            goto L223
        L21e:
            r19 = r4
            r18 = r13
            goto L237
        L223:
            com.apple.android.music.library3.l0 r17 = new com.apple.android.music.library3.l0
            r20 = r4
            r19 = r12
            r18 = r13
            r21 = r15
            r17.<init>(r18, r19, r20, r21, r22)
            r1 = r17
            r19 = r20
            r8.t(r1)
        L237:
            oi.l r1 = (p308oi.l) r1
            r8.J()
            O0.i r1 = U1.n.k(r2, r14, r1)
            K1.h r4 = new K1.h
            r10 = 5
            r4.<init>(r10)
            r12 = r27
            r27 = 384(0x180, float:5.38E-43)
            r13 = r28
            r28 = 125944(0x1ebf8, float:1.76485E-40)
            r17 = r9
            r15 = r25
            r25 = r8
            r8 = 0
            r26 = r10
            r10 = 0
            r20 = r11
            r11 = 0
            r21 = r12
            r12 = 0
            r32 = r13
            r33 = r14
            r13 = 0
            r34 = r15
            r15 = 0
            r36 = r17
            r35 = r18
            r17 = 0
            r37 = r19
            r19 = 2
            r38 = r20
            r20 = 0
            r39 = r21
            r21 = 0
            r40 = r22
            r22 = 0
            r41 = r23
            r23 = 0
            r42 = r26
            r26 = 0
            r24 = r31
            r31 = r0
            r0 = r24
            r46 = r50
            r50 = r2
            r24 = r7
            r45 = r32
            r2 = r33
            r43 = r34
            r48 = r37
            r47 = r39
            r44 = r41
            r32 = r3
            r6 = r5
            r33 = r16
            r3 = r36
            r5 = r1
            r16 = r4
            r4 = r30
            r1 = r38
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r8 = r25
            r4 = -987263213(0xffffffffc5278f13, float:-2680.9421)
            r8.P(r4)
            java.lang.String r4 = r1.f15701d
            if (r4 == 0) goto L2c2
            int r4 = r4.length()
            if (r4 != 0) goto L2d2
        L2c2:
            r38 = r1
            r34 = r32
            r2 = r35
            r3 = r48
            r1 = r50
            r32 = r0
            r0 = r40
            goto L397
        L2d2:
            java.lang.Object r4 = r8.y(r0)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35716t
            z1.X r24 = r4.d(r8)
            java.lang.Object r3 = r8.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r6 = r3.f35614A
            r3 = -987252395(0xffffffffc527b955, float:-2683.5833)
            r8.P(r3)
            boolean r3 = r8.O(r2)
            r4 = r40
            boolean r5 = r8.O(r4)
            r3 = r3 | r5
            r13 = r35
            boolean r5 = r8.O(r13)
            r3 = r3 | r5
            r5 = r33
            boolean r9 = r8.O(r5)
            r3 = r3 | r9
            r9 = r48
            boolean r10 = r8.d(r9)
            r3 = r3 | r10
            java.lang.Object r10 = r8.A()
            if (r3 != 0) goto L31f
            r3 = r32
            if (r10 != r3) goto L317
            goto L321
        L317:
            r22 = r4
            r2 = r5
            r19 = r9
            r18 = r13
            goto L339
        L31f:
            r3 = r32
        L321:
            com.apple.android.music.library3.m0 r14 = new com.apple.android.music.library3.m0
            r15 = r2
            r16 = r4
            r18 = r5
            r19 = r9
            r17 = r13
            r14.<init>(r15, r16, r17, r18, r19)
            r22 = r16
            r2 = r18
            r18 = r17
            r8.t(r14)
            r10 = r14
        L339:
            oi.l r10 = (p308oi.l) r10
            r8.J()
            r5 = r50
            r4 = r46
            O0.i r4 = U1.n.k(r5, r4, r10)
            r27 = 0
            r28 = 131064(0x1fff8, float:1.8366E-40)
            r9 = r5
            r5 = r4
            java.lang.String r4 = r1.f15701d
            r25 = r8
            r10 = r9
            r8 = 0
            r11 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r15 = r13
            r13 = 0
            r16 = r15
            r15 = 0
            r17 = r16
            r16 = 0
            r20 = r17
            r35 = r18
            r17 = 0
            r48 = r19
            r19 = 0
            r21 = r20
            r20 = 0
            r23 = r21
            r21 = 0
            r40 = r22
            r22 = 0
            r26 = r23
            r23 = 0
            r32 = r26
            r26 = 0
            r38 = r1
            r33 = r2
            r34 = r3
            r1 = r32
            r2 = r35
            r3 = r48
            r32 = r0
            r0 = r40
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r8 = r25
        L397:
            r8.J()
            r4 = 2131166706(0x7f0705f2, float:1.7947665E38)
            float r4 = E1.M.f(r8, r4)
            r5 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r5 = E1.M.f(r8, r5)
            O0.i r5 = S.C2062f1.f(r1, r5)
            r6 = 2131100690(0x7f060412, float:1.7813769E38)
            long r6 = p411u1.a.a(r8, r6)
            V0.a0$a r9 = V0.a0.f23213a
            O0.i r5 = K.C1565w.b(r5, r6, r9)
            r6 = -987224044(0xffffffffc5282814, float:-2690.505)
            r8.P(r6)
            boolean r6 = r8.O(r2)
            boolean r7 = r8.d(r3)
            r6 = r6 | r7
            boolean r7 = r8.O(r0)
            r6 = r6 | r7
            r7 = r31
            boolean r9 = r8.O(r7)
            r6 = r6 | r9
            boolean r9 = r8.d(r4)
            r6 = r6 | r9
            java.lang.Object r9 = r8.A()
            if (r6 != 0) goto L3e8
            r6 = r34
            if (r9 != r6) goto L3e4
            goto L3ea
        L3e4:
            r13 = r2
            r2 = r4
            r0 = r7
            goto L404
        L3e8:
            r6 = r34
        L3ea:
            com.apple.android.music.library3.n0 r17 = new com.apple.android.music.library3.n0
            r20 = r0
            r18 = r2
            r19 = r3
            r22 = r4
            r21 = r7
            r17.<init>(r18, r19, r20, r21, r22)
            r9 = r17
            r13 = r18
            r0 = r21
            r2 = r22
            r8.t(r9)
        L404:
            oi.l r9 = (p308oi.l) r9
            r8.J()
            r12 = r47
            O0.i r4 = U1.n.k(r5, r12, r9)
            E1.M.c(r4, r8)
            r4 = r38
            java.lang.String r4 = r4.f15702e
            if (r4 != 0) goto L41a
            r4 = r29
        L41a:
            r5 = r32
            java.lang.Object r5 = r8.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.l
            z1.X r24 = r5.d(r8)
            r5 = 2131099777(0x7f060081, float:1.7811917E38)
            long r9 = p411u1.a.a(r8, r5)
            r5 = 0
            r11 = 3
            O0.i r1 = S.C2062f1.w(r1, r5, r11)
            r5 = -987194192(0xffffffffc5289cb0, float:-2697.793)
            r8.P(r5)
            boolean r5 = r8.O(r13)
            r7 = r33
            boolean r11 = r8.O(r7)
            r5 = r5 | r11
            boolean r11 = r8.d(r3)
            r5 = r5 | r11
            boolean r11 = r8.O(r12)
            r5 = r5 | r11
            r14 = r45
            boolean r11 = r8.O(r14)
            r5 = r5 | r11
            boolean r11 = r8.d(r2)
            r5 = r5 | r11
            java.lang.Object r11 = r8.A()
            if (r5 != 0) goto L464
            if (r11 != r6) goto L47a
        L464:
            r45 = r14
            com.apple.android.music.library3.o0 r14 = new com.apple.android.music.library3.o0
            r20 = r2
            r17 = r3
            r16 = r7
            r18 = r12
            r15 = r13
            r19 = r45
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r8.t(r14)
            r11 = r14
        L47a:
            oi.l r11 = (p308oi.l) r11
            r8.J()
            O0.i r12 = U1.n.k(r1, r0, r11)
            r0 = -987174629(0xffffffffc528e91b, float:-2702.569)
            r8.P(r0)
            r0 = r49
            com.apple.android.music.collection.mediaapi.fragment.U0 r1 = r0.f44785f
            boolean r2 = r8.O(r1)
            java.lang.Object r3 = r8.A()
            if (r2 != 0) goto L499
            if (r3 != r6) goto L4a2
        L499:
            com.apple.android.music.library3.p0 r3 = new com.apple.android.music.library3.p0
            r6 = 0
            r3.<init>(r1, r6)
            r8.t(r3)
        L4a2:
            r16 = r3
            oi.a r16 = (p308oi.a) r16
            r8.J()
            r14 = 0
            r17 = 15
            r13 = 0
            r15 = 0
            O0.i r5 = K.U.c(r12, r13, r14, r15, r16, r17)
            K1.h r1 = new K1.h
            r2 = 5
            r1.<init>(r2)
            r27 = 0
            r28 = 130040(0x1fbf8, float:1.82225E-40)
            r25 = r8
            r6 = r9
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r26 = 0
            r16 = r1
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r8 = r25
            r8.J()
            r15 = r43
            int r1 = r15.f21798b
            r2 = r44
            if (r1 == r2) goto L4ef
            z0.S r1 = p506z0.V.f85954a
            oi.a r0 = r0.f44782c
            r8.D(r0)
        L4ef:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
