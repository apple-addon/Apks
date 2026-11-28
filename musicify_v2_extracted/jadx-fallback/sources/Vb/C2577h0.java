package Vb;

/* JADX INFO: renamed from: Vb.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2577h0 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p199j7.a f23935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f23936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p003a0.g f23937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V0.C2558y f23938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f23939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f23940f;

    public C2577h0(p199j7.a r1, java.lang.String r2, p003a0.g r3, V0.C2558y r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f23935a = r1
            r0.f23936b = r2
            r0.f23937c = r3
            r0.f23938d = r4
            r0.f23939e = r5
            r0.f23940f = r6
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r36, p506z0.InterfaceC6988n r37, java.lang.Integer r38) {
            r35 = this;
            r0 = r35
            r1 = r36
            S.A r1 = (S.A) r1
            r14 = r37
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r2 = r38
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$Card"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r14.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r14.I()
            goto L267
        L29:
            O0.i$a r1 = O0.i.a.f14365a
            O0.e r2 = O0.c.a.f14339a
            r3 = 0
            m1.a0 r2 = S.C2076l.d(r2, r3)
            long r4 = r14.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r14.q()
            O0.i r6 = O0.h.c(r1, r14)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r14.k()
            r18 = 0
            if (r8 == 0) goto L276
            r14.G()
            boolean r8 = r14.g()
            if (r8 == 0) goto L5e
            r14.H(r7)
            goto L61
        L5e:
            r14.r()
        L61:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r8, r14)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r14)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r4)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r9, r14)
            S.q r6 = S.C2086q.f18836a
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.d(r1, r10)
            O0.e$a r12 = O0.c.a.f14351n
            S.e$l r13 = S.C2057e.f18733c
            r15 = 48
            S.z r3 = S.C2099x.a(r13, r12, r14, r15)
            long r16 = r14.m()
            int r15 = java.lang.Long.hashCode(r16)
            z0.J0 r10 = r14.q()
            O0.i r11 = O0.h.c(r11, r14)
            z0.c r16 = r14.k()
            if (r16 == 0) goto L272
            r14.G()
            boolean r16 = r14.g()
            if (r16 == 0) goto Lb3
            r14.H(r7)
            goto Lb6
        Lb3:
            r14.r()
        Lb6:
            p506z0.H1.c(r3, r8, r14)
            p506z0.H1.c(r10, r2, r14)
            F9.k.e(r15, r14, r5, r14, r4)
            p506z0.H1.c(r11, r9, r14)
            r3 = 1065353216(0x3f800000, float:1.0)
            double r10 = (double) r3
            r15 = 0
            int r10 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r10 <= 0) goto Lcc
            goto Ld1
        Lcc:
            java.lang.String r10 = "invalid weight; must be greater than zero"
            T.a.a(r10)
        Ld1:
            S.x0 r10 = new S.x0
            r11 = 1
            r10.<init>(r3, r11)
            O0.e r3 = O0.c.a.f14343e
            r11 = 0
            m1.a0 r3 = S.C2076l.d(r3, r11)
            long r15 = r14.m()
            int r11 = java.lang.Long.hashCode(r15)
            z0.J0 r15 = r14.q()
            O0.i r10 = O0.h.c(r10, r14)
            z0.c r16 = r14.k()
            if (r16 == 0) goto L26e
            r14.G()
            boolean r16 = r14.g()
            if (r16 == 0) goto L101
            r14.H(r7)
            goto L104
        L101:
            r14.r()
        L104:
            p506z0.H1.c(r3, r8, r14)
            p506z0.H1.c(r15, r2, r14)
            F9.k.e(r11, r14, r5, r14, r4)
            p506z0.H1.c(r10, r9, r14)
            float r3 = Vb.C2581j0.f23969c
            O0.i r3 = S.C2062f1.n(r1, r3)
            j7.a r10 = r0.f23935a
            java.lang.String r10 = r10.a()
            r16 = 0
            r17 = 3844(0xf04, float:5.387E-42)
            r11 = r2
            r2 = r3
            java.lang.String r3 = r0.f23936b
            r15 = r4
            r4 = 0
            r19 = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r20 = r6
            a0.g r6 = r0.f23937c
            r21 = r7
            r7 = 0
            r22 = r9
            V0.y r9 = r0.f23938d
            r23 = r8
            r8 = r10
            r10 = 0
            r24 = r11
            r11 = 0
            r25 = r12
            r12 = 0
            r26 = r13
            r13 = 0
            r27 = r15
            r15 = 199686(0x30c06, float:2.7982E-40)
            r30 = r19
            r0 = r20
            r32 = r22
            r28 = r23
            r29 = r24
            r33 = r25
            r34 = r26
            r31 = r27
            Sb.G1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r14.u()
            float r2 = Vb.C2581j0.f23967a
            O0.i r2 = S.C2062f1.f(r1, r2)
            E1.M.c(r2, r14)
            r14.u()
            float r6 = Vb.C2581j0.f23968b
            r3 = 0
            r7 = 7
            r4 = 0
            r5 = 0
            r2 = r1
            O0.i r1 = S.O0.j(r2, r3, r4, r5, r6, r7)
            O0.e r2 = O0.c.a.f14346h
            O0.i r0 = r0.a(r1, r2)
            r1 = r33
            r2 = r34
            r3 = 48
            S.z r1 = S.C2099x.a(r2, r1, r14, r3)
            long r2 = r14.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r14.q()
            O0.i r0 = O0.h.c(r0, r14)
            z0.c r4 = r14.k()
            if (r4 == 0) goto L26a
            r14.G()
            boolean r4 = r14.g()
            if (r4 == 0) goto L1ab
            r4 = r21
            r14.H(r4)
        L1a8:
            r4 = r28
            goto L1af
        L1ab:
            r14.r()
            goto L1a8
        L1af:
            p506z0.H1.c(r1, r4, r14)
            r11 = r29
            p506z0.H1.c(r3, r11, r14)
            r1 = r30
            r15 = r31
            F9.k.e(r2, r14, r1, r14, r15)
            r1 = r32
            p506z0.H1.c(r0, r1, r14)
            r0 = -1968512060(0xffffffff8aaae3c4, float:-1.645608E-32)
            r14.P(r0)
            r0 = 3
            r1 = r35
            java.lang.String r2 = r1.f23939e
            if (r2 == 0) goto L210
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r14.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r4 = r3.f35667z
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r14.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35717u
            z1.X r22 = r3.d(r14)
            r23 = r14
            K1.h r14 = new K1.h
            r14.<init>(r0)
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 109562(0x1abfa, float:1.53529E-40)
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 2
            r20 = 0
            r21 = 0
            r24 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r14 = r23
        L210:
            r14.J()
            r2 = -1968497565(0xffffffff8aab1c63, float:-1.6477379E-32)
            r14.P(r2)
            java.lang.String r2 = r1.f23940f
            if (r2 == 0) goto L25c
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r14.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r4 = r1.f35667z
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r14.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.w
            z1.X r22 = r1.d(r14)
            r23 = r14
            K1.h r14 = new K1.h
            r14.<init>(r0)
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 109562(0x1abfa, float:1.53529E-40)
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 1
            r20 = 0
            r21 = 0
            r24 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            goto L25e
        L25c:
            r23 = r14
        L25e:
            r23.J()
            r23.u()
            r23.u()
        L267:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L26a:
            Nj.K.g()
            throw r18
        L26e:
            Nj.K.g()
            throw r18
        L272:
            Nj.K.g()
            throw r18
        L276:
            Nj.K.g()
            throw r18
    }
}
