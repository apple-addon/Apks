package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Q9.n> f15767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f15768b;

    public l(java.util.List<Q9.n> r1, java.lang.Integer r2) {
            r0 = this;
            r0.<init>()
            r0.f15767a = r1
            r0.f15768b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2095v r31, p506z0.InterfaceC6988n r32, java.lang.Integer r33) {
            r30 = this;
            r0 = r30
            r1 = 0
            r2 = 1
            r3 = 6
            r4 = r31
            S.v r4 = (S.InterfaceC2095v) r4
            r5 = r32
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            r6 = r33
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.String r7 = "$this$BoxWithConstraints"
            kotlin.jvm.internal.l.g(r4, r7)
            r7 = r6 & 6
            r8 = 2
            if (r7 != 0) goto L29
            boolean r7 = r5.O(r4)
            if (r7 == 0) goto L27
            r7 = 4
            goto L28
        L27:
            r7 = r8
        L28:
            r6 = r6 | r7
        L29:
            r6 = r6 & 19
            r7 = 18
            if (r6 != r7) goto L3b
            boolean r6 = r5.j()
            if (r6 != 0) goto L36
            goto L3b
        L36:
            r5.I()
            goto L1eb
        L3b:
            float r4 = r4.e()
            K.p1 r6 = K.i1.b(r5)
            r7 = -1425714339(0xffffffffab05535d, float:-4.736678E-13)
            r5.P(r7)
            java.lang.Object r7 = r5.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r9) goto L5d
            N5.Q r7 = new N5.Q
            r7.<init>(r6, r2)
            z0.M r7 = C4.f.f(r7)
            r5.t(r7)
        L5d:
            z0.D1 r7 = (p506z0.D1) r7
            r5.J()
            r10 = -1425690764(0xffffffffab05af74, float:-4.749458E-13)
            r5.P(r10)
            java.lang.Object r10 = r7.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            O0.i$a r11 = O0.i.a.f14365a
            if (r10 == 0) goto La3
            r17 = 0
            r18 = 458751(0x6ffff, float:6.42847E-40)
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            O0.i r10 = V0.L.c(r11, r12, r13, r14, r15, r16, r17, r18)
            r12 = -1425680625(0xffffffffab05d70f, float:-4.7549546E-13)
            r5.P(r12)
            java.lang.Object r12 = r5.A()
            if (r12 != r9) goto L99
            Q9.k r12 = new Q9.k
            r12.<init>(r1)
            r5.t(r12)
        L99:
            oi.l r12 = (p308oi.l) r12
            r5.J()
            O0.i r9 = S0.l.c(r10, r12)
            goto La4
        La3:
            r9 = r11
        La4:
            r5.J()
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto Lbf
            float r15 = Q9.c.f15742h
            r12 = 0
            r16 = 7
            r13 = 0
            r14 = 0
            O0.i r7 = S.O0.j(r11, r12, r13, r14, r15, r16)
            goto Lc0
        Lbf:
            r7 = r11
        Lc0:
            O0.i r2 = K.i1.c(r9, r6, r2, r2)
            r6 = 0
            O0.i r2 = S.C2062f1.h(r2, r4, r6, r8)
            O0.i r2 = r2.d1(r7)
            java.util.List<Q9.n> r4 = r0.f15767a
            boolean r6 = r4.isEmpty()
            if (r6 == 0) goto Ld8
            S.e$c r6 = S.C2057e.f18735e
            goto Lda
        Ld8:
            S.e$l r6 = S.C2057e.f18733c
        Lda:
            O0.e$a r7 = O0.c.a.f14351n
            r8 = 48
            S.z r6 = S.C2099x.a(r6, r7, r5, r8)
            long r7 = r5.m()
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r5.q()
            O0.i r2 = O0.h.c(r2, r5)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r5.k()
            if (r10 == 0) goto L1ee
            r5.G()
            boolean r10 = r5.g()
            if (r10 == 0) goto L10c
            r5.H(r9)
            goto L10f
        L10c:
            r5.r()
        L10f:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r9, r5)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r6, r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r6, r5)
            r2 = r4
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L160
            r0 = -1313448174(0xffffffffb1b65f12, float:-5.3077054E-9)
            r5.P(r0)
            float r13 = Q9.c.f15738d
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r2 = r5.y(r0)
            bc.l r2 = (p036bc.l) r2
            float r12 = r2.f35817b
            java.lang.Object r0 = r5.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r14 = r0.f35817b
            r15 = 0
            r16 = 8
            O0.i r0 = S.O0.j(r11, r12, r13, r14, r15, r16)
            Q9.q.b(r1, r0, r4, r5)
            r5.J()
            r26 = r5
            goto L1e8
        L160:
            r1 = -1312981872(0xffffffffb1bd7c90, float:-5.514785E-9)
            r5.P(r1)
            float r1 = Q9.c.f15735a
            O0.i r1 = S.C2062f1.n(r11, r1)
            Q9.a.a(r1, r5, r3)
            r1 = 2132020208(0x7f140bf0, float:1.9678773E38)
            r2 = 3
            Q9.m.a(r1, r2, r5, r3)
            java.lang.Integer r0 = r0.f15768b
            int r0 = r0.intValue()
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r11, r1)
            float r14 = Q9.c.f15737c
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r3 = r5.y(r1)
            bc.l r3 = (p036bc.l) r3
            float r13 = r3.f35817b
            java.lang.Object r1 = r5.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r15 = r1.f35817b
            r16 = 0
            r17 = 8
            O0.i r6 = S.O0.j(r12, r13, r14, r15, r16, r17)
            java.lang.String r0 = O1.q.s(r5, r0)
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r5.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35702e
            z1.X r25 = r1.d(r5)
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r5.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r7 = r1.f35614A
            K1.h r1 = new K1.h
            r1.<init>(r2)
            r28 = 0
            r29 = 130040(0x1fbf8, float:1.82225E-40)
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r27 = 0
            r17 = r1
            r26 = r5
            r5 = r0
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r26.J()
        L1e8:
            r26.u()
        L1eb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1ee:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
