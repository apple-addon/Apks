package Qi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qi.i f15872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f15873c;

    public b(Qi.i r2, Fi.g r3) {
            r1 = this;
            r0 = 0
            r1.f15871a = r0
            r1.<init>()
            r1.f15872b = r2
            r1.f15873c = r3
            return
    }

    public b(Qi.i r2, Ri.C2042v r3) {
            r1 = this;
            r0 = 1
            r1.f15871a = r0
            r1.<init>()
            r1.f15873c = r3
            r1.f15872b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r27 = this;
            r0 = r27
            int r1 = r0.f15871a
            switch(r1) {
                case 0: goto L2fe;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r0.f15873c
            r2 = r1
            Ri.v r2 = (Ri.C2042v) r2
            Ui.g r1 = r2.f18434o
            java.util.Collection r1 = r1.f()
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r1.size()
            r3.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r4 = r1.hasNext()
            r9 = 0
            Qi.i r10 = r2.f18337b
            Ei.e r11 = r2.f18433n
            if (r4 == 0) goto Lbf
            java.lang.Object r4 = r1.next()
            Ui.k r4 = (Ui.k) r4
            Qi.f r5 = D1.v.i(r10, r4)
            Qi.c r6 = r10.f15907a
            Ji.k r7 = r6.f15883j
            Ji.k$a r7 = r7.a(r4)
            Pi.b r5 = Pi.b.a1(r11, r5, r9, r7)
            java.util.List r7 = r11.n()
            int r7 = r7.size()
            java.lang.Object r8 = r10.f15909c
            Qi.j r12 = new Qi.j
            r12.<init>(r10, r5, r4, r7)
            Qi.i r7 = new Qi.i
            r7.<init>(r6, r12, r8)
            java.util.List r6 = r4.g()
            Ri.L$b r6 = Ri.L.u(r7, r5, r6)
            java.util.List r8 = r11.n()
            java.lang.String r10 = "getDeclaredTypeParameters(...)"
            kotlin.jvm.internal.l.f(r8, r10)
            java.util.Collection r8 = (java.util.Collection) r8
            java.util.ArrayList r10 = r4.getTypeParameters()
            java.util.ArrayList r12 = new java.util.ArrayList
            r13 = 10
            int r13 = p042bi.p.A(r10, r13)
            r12.<init>(r13)
            java.util.Iterator r10 = r10.iterator()
        L7a:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto L93
            java.lang.Object r13 = r10.next()
            Ui.x r13 = (Ui.x) r13
            Qi.k r14 = r7.f15908b
            Ei.g0 r13 = r14.a(r13)
            kotlin.jvm.internal.l.d(r13)
            r12.add(r13)
            goto L7a
        L93:
            java.util.ArrayList r8 = p042bi.v.u0(r12, r8)
            Ei.q0 r4 = r4.getVisibility()
            Ei.r r4 = Ni.L.a(r4)
            java.util.List<Ei.n0> r10 = r6.f18351a
            r5.Z0(r10, r4, r8)
            r5.T0(r9)
            boolean r4 = r6.f18352b
            r5.U0(r4)
            uj.H r4 = r11.m()
            r5.V0(r4)
            Qi.c r4 = r7.f15907a
            Oi.j$a r4 = r4.f15880g
            r4.getClass()
            r3.add(r5)
            goto L1f
        Lbf:
            Ui.g r1 = r2.f18434o
            boolean r4 = r1.l()
            Fi.g$a$a r5 = Fi.g.a.f4448a
            java.lang.String r6 = "PROTECTED_AND_PACKAGE"
            java.lang.String r7 = "getVisibility(...)"
            r8 = 0
            r12 = 6
            r13 = 1
            Qi.i r0 = r0.f15872b
            r22 = 0
            if (r4 == 0) goto L1af
            Qi.c r4 = r10.f15907a
            Ji.k r4 = r4.f15883j
            Ji.k$a r4 = r4.a(r1)
            Pi.b r4 = Pi.b.a1(r11, r5, r13, r4)
            java.util.ArrayList r14 = r1.h()
            java.util.ArrayList r15 = new java.util.ArrayList
            int r13 = r14.size()
            r15.<init>(r13)
            uj.l0 r13 = p426uj.l0.COMMON
            Si.a r13 = com.apple.android.music.library3.X0.h(r13, r9, r8, r12)
            java.util.Iterator r24 = r14.iterator()
            r14 = r15
            r15 = r9
        Lf9:
            boolean r17 = r24.hasNext()
            if (r17 == 0) goto L14c
            int r25 = r15 + 1
            java.lang.Object r17 = r24.next()
            r12 = r17
            Ui.v r12 = (Ui.v) r12
            Ui.w r8 = r12.getType()
            Si.d r9 = r10.f15910d
            uj.z r8 = r9.d(r8, r13)
            Qi.c r9 = r10.f15907a
            Hi.e0 r17 = new Hi.e0
            r19 = r17
            dj.f r17 = r12.getName()
            Ji.k r9 = r9.f15883j
            Ji.k$a r23 = r9.a(r12)
            r20 = 0
            r21 = 0
            r9 = r14
            r14 = 0
            r12 = r19
            r19 = 0
            r16 = r5
            r18 = r8
            r5 = r9
            r8 = r13
            r9 = 1
            r13 = r4
            r4 = 6
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r15 = r12
            r14 = r13
            r13 = r16
            r12 = r22
            r5.add(r15)
            r15 = r25
            r9 = 0
            r12 = r4
            r4 = r14
            r14 = r5
            r5 = r13
            r13 = r8
            r8 = 0
            goto Lf9
        L14c:
            r13 = r5
            r15 = r9
            r5 = r14
            r9 = 1
            r14 = r4
            r4 = r12
            r12 = r22
            r14.U0(r15)
            Ei.r r8 = r11.getVisibility()
            kotlin.jvm.internal.l.f(r8, r7)
            Ni.s$b r15 = Ni.s.f13534b
            boolean r15 = r8.equals(r15)
            if (r15 == 0) goto L16b
            Ni.s$c r8 = Ni.s.f13535c
            kotlin.jvm.internal.l.f(r8, r6)
        L16b:
            r14.Y0(r5, r8)
            r15 = 0
            r14.T0(r15)
            uj.H r5 = r11.m()
            r14.V0(r5)
            r5 = 2
            java.lang.String r8 = Wi.y.a(r14, r5)
            boolean r15 = r3.isEmpty()
            if (r15 == 0) goto L185
            goto L1a4
        L185:
            java.util.Iterator r15 = r3.iterator()
        L189:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L1a4
            java.lang.Object r16 = r15.next()
            r12 = r16
            Ei.d r12 = (Ei.InterfaceC1071d) r12
            java.lang.String r12 = Wi.y.a(r12, r5)
            boolean r12 = kotlin.jvm.internal.l.c(r12, r8)
            if (r12 == 0) goto L1a2
            goto L1b2
        L1a2:
            r12 = 0
            goto L189
        L1a4:
            r3.add(r14)
            Qi.c r5 = r0.f15907a
            Oi.j$a r5 = r5.f15880g
            r5.getClass()
            goto L1b2
        L1af:
            r4 = r12
            r9 = r13
            r13 = r5
        L1b2:
            Qi.c r5 = r0.f15907a
            lj.d r5 = r5.f15895x
            r5.g(r11, r3, r0)
            Qi.c r12 = r0.f15907a
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L2f3
            boolean r3 = r1.j()
            r1.D()
            if (r3 != 0) goto L1ce
            r22 = 0
            goto L2ec
        L1ce:
            Qi.c r5 = r10.f15907a
            Ji.k r5 = r5.f15883j
            Ji.k$a r5 = r5.a(r1)
            Pi.b r5 = Pi.b.a1(r11, r13, r9, r5)
            if (r3 == 0) goto L2b8
            java.util.Collection r1 = r1.v()
            java.util.ArrayList r3 = new java.util.ArrayList
            int r8 = r1.size()
            r3.<init>(r8)
            uj.l0 r8 = p426uj.l0.COMMON
            r13 = 0
            Si.a r13 = com.apple.android.music.library3.X0.h(r8, r9, r13, r4)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r1 = r1.iterator()
        L200:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L222
            java.lang.Object r14 = r1.next()
            r15 = r14
            Ui.q r15 = (Ui.q) r15
            dj.f r15 = r15.getName()
            dj.f r9 = Ni.B.f13454b
            boolean r9 = kotlin.jvm.internal.l.c(r15, r9)
            if (r9 == 0) goto L21d
            r4.add(r14)
            goto L220
        L21d:
            r8.add(r14)
        L220:
            r9 = 1
            goto L200
        L222:
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r4, r8)
            java.lang.Object r4 = r1.component1()
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r1 = r1.component2()
            java.util.List r1 = (java.util.List) r1
            r4.size()
            java.lang.Object r4 = p042bi.v.d0(r4)
            Ui.q r4 = (Ui.q) r4
            Si.d r9 = r10.f15910d
            if (r4 == 0) goto L284
            Ki.G r8 = r4.y()
            boolean r14 = r8 instanceof Ui.f
            if (r14 == 0) goto L25f
            kotlin.Pair r14 = new kotlin.Pair
            Ui.f r8 = (Ui.f) r8
            r27 = r1
            r15 = 1
            uj.o0 r1 = r9.c(r8, r13, r15)
            Ki.G r8 = r8.u()
            uj.z r8 = r9.d(r8, r13)
            r14.<init>(r1, r8)
            goto L26b
        L25f:
            r27 = r1
            kotlin.Pair r14 = new kotlin.Pair
            uj.z r1 = r9.d(r8, r13)
            r8 = 0
            r14.<init>(r1, r8)
        L26b:
            java.lang.Object r1 = r14.component1()
            uj.z r1 = (p426uj.AbstractC6333z) r1
            java.lang.Object r8 = r14.component2()
            uj.z r8 = (p426uj.AbstractC6333z) r8
            r14 = r6
            r6 = r4
            r4 = r5
            r5 = 0
            r26 = r7
            r7 = r1
            r1 = r26
            r2.v(r3, r4, r5, r6, r7, r8)
            goto L28a
        L284:
            r27 = r1
            r14 = r6
            r1 = r7
            r6 = r4
            r4 = r5
        L28a:
            if (r6 == 0) goto L28e
            r15 = 1
            goto L28f
        L28e:
            r15 = 0
        L28f:
            r5 = r27
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r17 = r5.iterator()
            r5 = 0
        L298:
            boolean r6 = r17.hasNext()
            if (r6 == 0) goto L2b6
            int r18 = r5 + 1
            java.lang.Object r6 = r17.next()
            Ui.q r6 = (Ui.q) r6
            Ki.G r7 = r6.y()
            uj.z r7 = r9.d(r7, r13)
            int r5 = r5 + r15
            r8 = 0
            r2.v(r3, r4, r5, r6, r7, r8)
            r5 = r18
            goto L298
        L2b6:
            r15 = 0
            goto L2be
        L2b8:
            r4 = r5
            r14 = r6
            r1 = r7
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            goto L2b6
        L2be:
            r4.U0(r15)
            Ei.r r2 = r11.getVisibility()
            kotlin.jvm.internal.l.f(r2, r1)
            Ni.s$b r1 = Ni.s.f13534b
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2d5
            Ni.s$c r2 = Ni.s.f13535c
            kotlin.jvm.internal.l.f(r2, r14)
        L2d5:
            r4.Y0(r3, r2)
            r15 = 1
            r4.T0(r15)
            uj.H r1 = r11.m()
            r4.V0(r1)
            Qi.c r1 = r10.f15907a
            Oi.j$a r1 = r1.f15880g
            r1.getClass()
            r22 = r4
        L2ec:
            java.util.List r1 = p042bi.o.u(r22)
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
        L2f3:
            Vi.Y r1 = r12.f15890r
            java.util.ArrayList r0 = r1.c(r0, r3)
            java.util.List r0 = p042bi.v.M0(r0)
            return r0
        L2fe:
            java.lang.String r1 = "<this>"
            Qi.i r2 = r0.f15872b
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "additionalAnnotations"
            java.lang.Object r0 = r0.f15873c
            Fi.g r0 = (Fi.g) r0
            kotlin.jvm.internal.l.g(r0, r1)
            Qi.c r1 = r2.f15907a
            java.lang.Object r2 = r2.f15909c
            java.lang.Object r2 = r2.getValue()
            Ni.x r2 = (Ni.x) r2
            Ni.c r1 = r1.f15889q
            Ni.x r0 = r1.b(r2, r0)
            return r0
    }
}
