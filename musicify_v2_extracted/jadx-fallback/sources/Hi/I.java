package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends Hi.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hi.J f6393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.k0 f6394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p426uj.k0 f6395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.ArrayList f6396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.ArrayList f6397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p426uj.C6318j f6398f;

    public I(Hi.J r1, p426uj.k0 r2) {
            r0 = this;
            r0.<init>()
            r0.f6393a = r1
            r0.f6394b = r2
            return
    }

    public static /* synthetic */ void u(int r15) {
            r0 = 23
            r1 = 13
            r2 = 10
            r3 = 8
            r4 = 6
            r5 = 5
            r6 = 3
            r7 = 2
            if (r15 == r7) goto L1f
            if (r15 == r6) goto L1f
            if (r15 == r5) goto L1f
            if (r15 == r4) goto L1f
            if (r15 == r3) goto L1f
            if (r15 == r2) goto L1f
            if (r15 == r1) goto L1f
            if (r15 == r0) goto L1f
            java.lang.String r8 = "@NotNull method %s.%s must not return null"
            goto L21
        L1f:
            java.lang.String r8 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
        L21:
            if (r15 == r7) goto L33
            if (r15 == r6) goto L33
            if (r15 == r5) goto L33
            if (r15 == r4) goto L33
            if (r15 == r3) goto L33
            if (r15 == r2) goto L33
            if (r15 == r1) goto L33
            if (r15 == r0) goto L33
            r9 = r7
            goto L34
        L33:
            r9 = r6
        L34:
            java.lang.Object[] r9 = new java.lang.Object[r9]
            java.lang.String r10 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor"
            r11 = 0
            if (r15 == r7) goto L5b
            if (r15 == r6) goto L56
            if (r15 == r5) goto L51
            if (r15 == r4) goto L56
            if (r15 == r3) goto L5b
            if (r15 == r2) goto L51
            if (r15 == r1) goto L56
            if (r15 == r0) goto L4c
            r9[r11] = r10
            goto L5f
        L4c:
            java.lang.String r12 = "substitutor"
            r9[r11] = r12
            goto L5f
        L51:
            java.lang.String r12 = "typeSubstitution"
            r9[r11] = r12
            goto L5f
        L56:
            java.lang.String r12 = "kotlinTypeRefiner"
            r9[r11] = r12
            goto L5f
        L5b:
            java.lang.String r12 = "typeArguments"
            r9[r11] = r12
        L5f:
            java.lang.String r11 = "getMemberScope"
            java.lang.String r12 = "getUnsubstitutedMemberScope"
            java.lang.String r13 = "substitute"
            r14 = 1
            switch(r15) {
                case 2: goto Lc2;
                case 3: goto Lc2;
                case 4: goto Lbf;
                case 5: goto Lc2;
                case 6: goto Lc2;
                case 7: goto Lbf;
                case 8: goto Lc2;
                case 9: goto Lbf;
                case 10: goto Lc2;
                case 11: goto Lbf;
                case 12: goto Lbc;
                case 13: goto Lc2;
                case 14: goto Lbc;
                case 15: goto Lb7;
                case 16: goto Lb2;
                case 17: goto Lad;
                case 18: goto La8;
                case 19: goto La3;
                case 20: goto L9e;
                case 21: goto L99;
                case 22: goto L94;
                case 23: goto Lc2;
                case 24: goto L91;
                case 25: goto L8c;
                case 26: goto L87;
                case 27: goto L82;
                case 28: goto L7d;
                case 29: goto L78;
                case 30: goto L73;
                case 31: goto L6e;
                default: goto L69;
            }
        L69:
            java.lang.String r10 = "getTypeConstructor"
            r9[r14] = r10
            goto Lc4
        L6e:
            java.lang.String r10 = "getSealedSubclasses"
            r9[r14] = r10
            goto Lc4
        L73:
            java.lang.String r10 = "getDeclaredTypeParameters"
            r9[r14] = r10
            goto Lc4
        L78:
            java.lang.String r10 = "getSource"
            r9[r14] = r10
            goto Lc4
        L7d:
            java.lang.String r10 = "getUnsubstitutedInnerClassesScope"
            r9[r14] = r10
            goto Lc4
        L82:
            java.lang.String r10 = "getVisibility"
            r9[r14] = r10
            goto Lc4
        L87:
            java.lang.String r10 = "getModality"
            r9[r14] = r10
            goto Lc4
        L8c:
            java.lang.String r10 = "getKind"
            r9[r14] = r10
            goto Lc4
        L91:
            r9[r14] = r13
            goto Lc4
        L94:
            java.lang.String r10 = "getContainingDeclaration"
            r9[r14] = r10
            goto Lc4
        L99:
            java.lang.String r10 = "getOriginal"
            r9[r14] = r10
            goto Lc4
        L9e:
            java.lang.String r10 = "getName"
            r9[r14] = r10
            goto Lc4
        La3:
            java.lang.String r10 = "getAnnotations"
            r9[r14] = r10
            goto Lc4
        La8:
            java.lang.String r10 = "getConstructors"
            r9[r14] = r10
            goto Lc4
        Lad:
            java.lang.String r10 = "getContextReceivers"
            r9[r14] = r10
            goto Lc4
        Lb2:
            java.lang.String r10 = "getDefaultType"
            r9[r14] = r10
            goto Lc4
        Lb7:
            java.lang.String r10 = "getStaticScope"
            r9[r14] = r10
            goto Lc4
        Lbc:
            r9[r14] = r12
            goto Lc4
        Lbf:
            r9[r14] = r11
            goto Lc4
        Lc2:
            r9[r14] = r10
        Lc4:
            if (r15 == r7) goto Ldb
            if (r15 == r6) goto Ldb
            if (r15 == r5) goto Ldb
            if (r15 == r4) goto Ldb
            if (r15 == r3) goto Ldb
            if (r15 == r2) goto Ldb
            if (r15 == r1) goto Ld8
            if (r15 == r0) goto Ld5
            goto Ldd
        Ld5:
            r9[r7] = r13
            goto Ldd
        Ld8:
            r9[r7] = r12
            goto Ldd
        Ldb:
            r9[r7] = r11
        Ldd:
            java.lang.String r8 = java.lang.String.format(r8, r9)
            if (r15 == r7) goto Lf7
            if (r15 == r6) goto Lf7
            if (r15 == r5) goto Lf7
            if (r15 == r4) goto Lf7
            if (r15 == r3) goto Lf7
            if (r15 == r2) goto Lf7
            if (r15 == r1) goto Lf7
            if (r15 == r0) goto Lf7
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            r15.<init>(r8)
            goto Lfc
        Lf7:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            r15.<init>(r8)
        Lfc:
            throw r15
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.A()
            return r0
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.b(r0, r2)
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1071d F() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            Ei.d r0 = r0.F()
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.G0()
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.X H0() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l K(p426uj.g0 r2) {
            r1 = this;
            Ei.D r0 = p151gj.h.d(r1)
            vj.g$a r0 = p232kj.d.i(r0)
            nj.l r1 = r1.o(r2, r0)
            return r1
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l S() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            nj.l r0 = r0.S()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 28
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.l0<p426uj.H> T() {
            r7 = this;
            Hi.J r0 = r7.f6393a
            Ei.l0 r0 = r0.T()
            if (r0 != 0) goto La
            r7 = 0
            return r7
        La:
            boolean r1 = r0 instanceof Ei.C1089w
            uj.k0 r2 = r7.f6394b
            if (r1 == 0) goto L36
            Ei.w r1 = new Ei.w
            Ei.w r0 = (Ei.C1089w) r0
            Type extends xj.g r3 = r0.f3475b
            uj.H r3 = (p426uj.H) r3
            if (r3 == 0) goto L30
            uj.g0 r2 = r2.f77062a
            boolean r2 = r2.e()
            if (r2 == 0) goto L23
            goto L30
        L23:
            uj.k0 r7 = r7.y()
            uj.p0 r2 = p426uj.p0.INVARIANT
            uj.z r7 = r7.j(r3, r2)
            r3 = r7
            uj.H r3 = (p426uj.H) r3
        L30:
            dj.f r7 = r0.f3474a
            r1.<init>(r7, r3)
            return r1
        L36:
            boolean r1 = r0 instanceof Ei.E
            if (r1 == 0) goto L8d
            Ei.E r0 = (Ei.E) r0
            java.util.ArrayList r0 = r0.f3399a
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L4d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L87
            java.lang.Object r3 = r0.next()
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r4 = r3.component1()
            dj.f r4 = (p087dj.f) r4
            java.lang.Object r3 = r3.component2()
            xj.g r3 = (p484xj.g) r3
            uj.H r3 = (p426uj.H) r3
            if (r3 == 0) goto L7e
            uj.g0 r5 = r2.f77062a
            boolean r5 = r5.e()
            if (r5 == 0) goto L72
            goto L7e
        L72:
            uj.k0 r5 = r7.y()
            uj.p0 r6 = p426uj.p0.INVARIANT
            uj.z r3 = r5.j(r3, r6)
            uj.H r3 = (p426uj.H) r3
        L7e:
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r4, r3)
            r1.add(r5)
            goto L4d
        L87:
            Ei.E r7 = new Ei.E
            r7.<init>(r1)
            return r7
        L8d:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l W() {
            r1 = this;
            Hi.J r0 = r1.f6393a
            Ei.D r0 = p151gj.h.d(r0)
            vj.g$a r0 = p232kj.d.i(r0)
            nj.l r1 = r1.t(r0)
            if (r1 == 0) goto L11
            return r1
        L11:
            r1 = 12
            u(r1)
            r1 = 0
            throw r1
    }

    @Override // Ei.A
    public final boolean X() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.X()
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.List<Ei.X> Y() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 17
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.Z()
            return r0
    }

    @Override // Hi.J, Ei.InterfaceC1072e, Ei.InterfaceC1078k
    public final Ei.InterfaceC1072e a() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            Ei.e r0 = r0.a()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 21
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.J, Ei.InterfaceC1072e, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1075h a() {
            r0 = this;
            Ei.e r0 = r0.a()
            return r0
    }

    @Override // Hi.J, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Ei.e r0 = r0.a()
            return r0
    }

    @Override // Ei.d0
    public final Ei.InterfaceC1079l b(p426uj.k0 r3) {
            r2 = this;
            if (r3 == 0) goto L21
            uj.g0 r0 = r3.f77062a
            boolean r0 = r0.e()
            if (r0 == 0) goto Lb
            return r2
        Lb:
            Hi.I r0 = new Hi.I
            uj.g0 r3 = r3.g()
            uj.k0 r1 = r2.y()
            uj.g0 r1 = r1.g()
            uj.k0 r3 = p426uj.k0.f(r3, r1)
            r0.<init>(r2, r3)
            return r0
        L21:
            r2 = 23
            u(r2)
            r2 = 0
            throw r2
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.c0()
            return r0
    }

    @Override // Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k d() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            Ei.k r0 = r0.d()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 22
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1071d> f() {
            r5 = this;
            Hi.J r0 = r5.f6393a
            java.util.Collection r0 = r0.f()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L59
            java.lang.Object r2 = r0.next()
            Ei.d r2 = (Ei.InterfaceC1071d) r2
            Ei.v$a r3 = r2.F0()
            Ei.d r4 = r2.a()
            Ei.v$a r3 = r3.i(r4)
            Ei.B r4 = r2.p()
            Ei.v$a r3 = r3.q(r4)
            Ei.r r4 = r2.getVisibility()
            Ei.v$a r3 = r3.p(r4)
            Ei.b$a r2 = r2.getKind()
            Ei.v$a r2 = r3.h(r2)
            Ei.v$a r2 = r2.c()
            Ei.v r2 = r2.build()
            Ei.d r2 = (Ei.InterfaceC1071d) r2
            uj.k0 r3 = r5.y()
            Ei.d r2 = r2.b(r3)
            r1.add(r2)
            goto L13
        L59:
            return r1
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            Fi.g r0 = r0.getAnnotations()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 19
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.EnumC1073f getKind() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            Ei.f r0 = r0.getKind()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 25
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            dj.f r0 = r0.getName()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 20
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            Ei.r r0 = r0.getVisibility()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 27
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1081n
    public final Ei.b0 h() {
            r0 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            return r0
    }

    @Override // Ei.A
    public final boolean h0() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.h0()
            return r0
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
            r6 = this;
            Hi.J r0 = r6.f6393a
            uj.Y r0 = r0.i()
            uj.k0 r1 = r6.f6394b
            uj.g0 r1 = r1.f77062a
            boolean r1 = r1.e()
            r2 = 0
            if (r1 == 0) goto L19
            if (r0 == 0) goto L14
            return r0
        L14:
            r6 = 0
            u(r6)
            throw r2
        L19:
            uj.j r1 = r6.f6398f
            if (r1 != 0) goto L53
            uj.k0 r1 = r6.y()
            java.util.Collection r0 = r0.b()
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0.size()
            r3.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L32:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L48
            java.lang.Object r4 = r0.next()
            uj.z r4 = (p426uj.AbstractC6333z) r4
            uj.p0 r5 = p426uj.p0.INVARIANT
            uj.z r4 = r1.j(r4, r5)
            r3.add(r4)
            goto L32
        L48:
            uj.j r0 = new uj.j
            java.util.ArrayList r1 = r6.f6396d
            tj.c$a r4 = p408tj.c.f76299e
            r0.<init>(r6, r1, r3, r4)
            r6.f6398f = r0
        L53:
            uj.j r6 = r6.f6398f
            if (r6 == 0) goto L58
            return r6
        L58:
            r6 = 1
            u(r6)
            throw r2
    }

    @Override // Ei.A
    public final boolean isExternal() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.isExternal()
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.isInline()
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            nj.l r0 = r0.j0()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 15
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1072e k0() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            Ei.e r0 = r0.k0()
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1075h
    public final p426uj.H m() {
            r4 = this;
            uj.Y r0 = r4.i()
            java.util.List r0 = r0.getParameters()
            java.util.List r0 = p426uj.m0.d(r0)
            Fi.g r1 = r4.getAnnotations()
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L1e
            uj.W$a r1 = p426uj.W.f77019b
            r1.getClass()
            uj.W r1 = p426uj.W.f77020c
            goto L30
        L1e:
            uj.W$a r2 = p426uj.W.f77019b
            uj.h r3 = new uj.h
            r3.<init>(r1)
            java.util.List r1 = Bd.c.l(r3)
            r2.getClass()
            uj.W r1 = uj.W.a.j(r1)
        L30:
            uj.Y r2 = r4.i()
            nj.l r4 = r4.W()
            r3 = 0
            uj.H r4 = p426uj.C.d(r0, r4, r1, r2, r3)
            return r4
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final java.util.List<Ei.g0> n() {
            r0 = this;
            r0.y()
            java.util.ArrayList r0 = r0.f6397e
            if (r0 == 0) goto L8
            return r0
        L8:
            r0 = 30
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.J
    public final p288nj.l o(p426uj.g0 r3, vj.g r4) {
            r2 = this;
            r0 = 0
            if (r4 == 0) goto L25
            Hi.J r1 = r2.f6393a
            nj.l r3 = r1.o(r3, r4)
            uj.k0 r4 = r2.f6394b
            uj.g0 r4 = r4.f77062a
            boolean r4 = r4.e()
            if (r4 == 0) goto L1b
            if (r3 == 0) goto L16
            return r3
        L16:
            r2 = 7
            u(r2)
            throw r0
        L1b:
            nj.s r4 = new nj.s
            uj.k0 r2 = r2.y()
            r4.<init>(r3, r2)
            return r4
        L25:
            r2 = 6
            u(r2)
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            Ei.B r0 = r0.p()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 26
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            boolean r0 = r0.q()
            return r0
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L26
            Hi.J r1 = r2.f6393a
            nj.l r3 = r1.t(r3)
            uj.k0 r1 = r2.f6394b
            uj.g0 r1 = r1.f77062a
            boolean r1 = r1.e()
            if (r1 == 0) goto L1c
            if (r3 == 0) goto L16
            return r3
        L16:
            r2 = 14
            u(r2)
            throw r0
        L1c:
            nj.s r0 = new nj.s
            uj.k0 r2 = r2.y()
            r0.<init>(r3, r2)
            return r0
        L26:
            r2 = 13
            u(r2)
            throw r0
    }

    public final p426uj.k0 y() {
            r4 = this;
            uj.k0 r0 = r4.f6395c
            if (r0 != 0) goto L5b
            uj.k0 r0 = r4.f6394b
            uj.g0 r1 = r0.f77062a
            boolean r1 = r1.e()
            if (r1 == 0) goto L11
            r4.f6395c = r0
            goto L5b
        L11:
            Hi.J r1 = r4.f6393a
            uj.Y r1 = r1.i()
            java.util.List r1 = r1.getParameters()
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            r2.<init>(r3)
            r4.f6396d = r2
            uj.g0 r0 = r0.g()
            java.util.ArrayList r2 = r4.f6396d
            uj.k0 r0 = com.apple.android.music.library3.N0.i(r1, r0, r4, r2)
            r4.f6395c = r0
            java.util.ArrayList r0 = r4.f6396d
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L42:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L59
            java.lang.Object r2 = r0.next()
            r3 = r2
            Ei.g0 r3 = (Ei.g0) r3
            boolean r3 = r3.Q()
            if (r3 != 0) goto L42
            r1.add(r2)
            goto L42
        L59:
            r4.f6397e = r1
        L5b:
            uj.k0 r4 = r4.f6395c
            return r4
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1072e> z() {
            r0 = this;
            Hi.J r0 = r0.f6393a
            java.util.Collection r0 = r0.z()
            if (r0 == 0) goto L9
            return r0
        L9:
            r0 = 31
            u(r0)
            r0 = 0
            throw r0
    }
}
