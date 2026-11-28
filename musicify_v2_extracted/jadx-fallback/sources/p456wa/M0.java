package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M0 implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<android.graphics.Bitmap> f81952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f81953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f81954d;

    public M0(int r1, java.util.List r2, p308oi.a r3, java.util.ArrayList r4) {
            r0 = this;
            r0.<init>()
            r0.f81951a = r1
            r0.f81952b = r2
            r0.f81953c = r3
            r0.f81954d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r39, p506z0.InterfaceC6988n r40, java.lang.Integer r41) {
            r38 = this;
            r0 = r38
            r1 = r39
            S.A r1 = (S.A) r1
            r7 = r40
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            r2 = r41
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$Card"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r7.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r7.I()
            goto L280
        L29:
            O0.i$a r1 = O0.i.a.f14365a
            O0.e r2 = O0.c.a.f14339a
            r3 = 0
            m1.a0 r4 = S.C2076l.d(r2, r3)
            long r5 = r7.m()
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r7.q()
            O0.i r8 = O0.h.c(r1, r7)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r7.k()
            r27 = 0
            if (r10 == 0) goto L287
            r7.G()
            boolean r10 = r7.g()
            if (r10 == 0) goto L5e
            r7.H(r9)
            goto L61
        L5e:
            r7.r()
        L61:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r10, r7)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r4, r7)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r5)
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r11, r7)
            S.q r8 = S.C2086q.f18836a
            r12 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.d(r1, r12)
            java.util.List<android.graphics.Bitmap> r14 = r0.f81952b
            r15 = 6
            int r12 = r0.f81951a
            p456wa.J0.a(r13, r12, r14, r7, r15)
            O0.i r2 = r8.a(r1, r2)
            S.e$l r13 = S.C2057e.f18733c
            O0.e$a r14 = O0.c.a.f14350m
            S.z r13 = S.C2099x.a(r13, r14, r7, r3)
            long r14 = r7.m()
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r7.q()
            O0.i r2 = O0.h.c(r2, r7)
            z0.c r16 = r7.k()
            if (r16 == 0) goto L283
            r7.G()
            boolean r16 = r7.g()
            if (r16 == 0) goto Lbd
            r7.H(r9)
            goto Lc0
        Lbd:
            r7.r()
        Lc0:
            p506z0.H1.c(r13, r10, r7)
            p506z0.H1.c(r15, r4, r7)
            F9.k.e(r14, r7, r6, r7, r5)
            p506z0.H1.c(r2, r11, r7)
            java.util.ArrayList r2 = r0.f81954d
            r4 = 5
            java.util.List r28 = p042bi.v.G0(r2, r4)
            r2 = 2002748858(0x775f85ba, float:4.5335723E33)
            r7.P(r2)
            r2 = r28
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r29 = r2.iterator()
            r2 = r3
        Le2:
            boolean r5 = r29.hasNext()
            if (r5 == 0) goto L1ce
            java.lang.Object r5 = r29.next()
            int r30 = r2 + 1
            if (r2 < 0) goto L1ca
            java.lang.String r5 = (java.lang.String) r5
            r6 = 2002749651(0x775f88d3, float:4.5338177E33)
            r7.P(r6)
            if (r2 != 0) goto L10b
            z0.E1 r6 = Rb.n.f17008c
            java.lang.Object r6 = r7.y(r6)
            bc.l r6 = (p036bc.l) r6
            float r6 = r6.f35817b
            O0.i r6 = S.C2062f1.f(r1, r6)
            E1.M.c(r6, r7)
        L10b:
            r7.J()
            z0.E1 r6 = Rb.n.f17008c
            java.lang.Object r9 = r7.y(r6)
            bc.l r9 = (p036bc.l) r9
            float r9 = r9.f35817b
            r10 = 2
            r11 = 0
            O0.i r9 = S.O0.h(r1, r9, r11, r10)
            java.util.List<java.lang.Float> r10 = p456wa.O0.f81965c
            java.lang.Object r10 = r10.get(r2)
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            O0.i r9 = R6.b.d(r9, r10)
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r9 = S.C2062f1.e(r9, r10)
            z0.E1 r11 = Rb.n.f17010e
            java.lang.Object r11 = r7.y(r11)
            bc.g r11 = (p036bc.g) r11
            g8.a r11 = r11.f35699b
            z1.X r22 = r11.d(r7)
            z0.E1 r11 = Rb.n.f17009d
            java.lang.Object r11 = r7.y(r11)
            bc.a r11 = (p036bc.a) r11
            long r13 = r11.f35667z
            r15 = r13
            K1.h r14 = new K1.h
            r14.<init>(r4)
            r25 = 24576(0x6000, float:3.4438E-41)
            r26 = 113656(0x1bbf8, float:1.59266E-40)
            r11 = r6
            r23 = r7
            r6 = 0
            r13 = r8
            r8 = 0
            r17 = r3
            r3 = r9
            r9 = 0
            r18 = r10
            r10 = 0
            r20 = r11
            r19 = r12
            r11 = 0
            r21 = r13
            r13 = 0
            r31 = r2
            r24 = r4
            r2 = r5
            r4 = r15
            r15 = 0
            r32 = r17
            r17 = 0
            r33 = r18
            r18 = 0
            r34 = r19
            r19 = 2
            r35 = r20
            r20 = 0
            r36 = r21
            r21 = 0
            r37 = r24
            r24 = 0
            r39 = r1
            r0 = r31
            r1 = r35
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r7 = r23
            r2 = 2002775717(0x775feea5, float:4.5418847E33)
            r7.P(r2)
            int r2 = p042bi.o.s(r28)
            if (r0 != r2) goto L1b7
            java.lang.Object r0 = r7.y(r1)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            r8 = r39
            O0.i r0 = S.C2062f1.f(r8, r0)
            E1.M.c(r0, r7)
            goto L1b9
        L1b7:
            r8 = r39
        L1b9:
            r7.J()
            r0 = r38
            r1 = r8
            r2 = r30
            r12 = r34
            r8 = r36
            r4 = r37
            r3 = 0
            goto Le2
        L1ca:
            p042bi.o.z()
            throw r27
        L1ce:
            r36 = r8
            r34 = r12
            r8 = r1
            r7.J()
            r7.u()
            java.lang.String r0 = java.lang.String.valueOf(r34)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2132019363(0x7f1408a3, float:1.9677059E38)
            java.lang.String r0 = O1.q.r(r1, r0, r7)
            float r12 = p456wa.O0.f81964b
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r7.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r11 = r1.f35817b
            r10 = 0
            r13 = 3
            r9 = 0
            O0.i r1 = S.O0.j(r8, r9, r10, r11, r12, r13)
            float r2 = p456wa.O0.f81963a
            O0.i r1 = S.C2062f1.n(r1, r2)
            O0.e r2 = O0.c.a.f14347i
            r13 = r36
            O0.i r14 = r13.a(r1, r2)
            r1 = -2142918483(0xffffffff8045a8ad, float:-6.397159E-39)
            r7.P(r1)
            r1 = r38
            oi.a<kotlin.Unit> r1 = r1.f81953c
            boolean r2 = r7.O(r1)
            java.lang.Object r3 = r7.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L221
            if (r3 != r4) goto L22a
        L221:
            k8.v1 r3 = new k8.v1
            r2 = 1
            r3.<init>(r2, r1)
            r7.t(r3)
        L22a:
            r18 = r3
            oi.a r18 = (p308oi.a) r18
            r7.J()
            r16 = 0
            r19 = 15
            r15 = 0
            r17 = 0
            O0.i r1 = K.U.c(r14, r15, r16, r17, r18, r19)
            r2 = -2142915159(0xffffffff8045b5a9, float:-6.401817E-39)
            r7.P(r2)
            boolean r2 = r7.O(r0)
            java.lang.Object r3 = r7.A()
            if (r2 != 0) goto L24e
            if (r3 != r4) goto L257
        L24e:
            U5.p r3 = new U5.p
            r2 = 3
            r3.<init>(r0, r2)
            r7.t(r3)
        L257:
            oi.l r3 = (p308oi.l) r3
            r7.J()
            r0 = 0
            O0.i r4 = p447w1.v.b(r1, r0, r3)
            r0 = 2131231957(0x7f0804d5, float:1.808001E38)
            r1 = 54
            b1.d r2 = p411u1.f.b(r0, r7, r1)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r7.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r5 = r0.f35667z
            r3 = 0
            r8 = 48
            r9 = 0
            p446w0.R1.c(r2, r3, r4, r5, r7, r8, r9)
            r23 = r7
            r23.u()
        L280:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L283:
            Nj.K.g()
            throw r27
        L287:
            Nj.K.g()
            throw r27
    }
}
