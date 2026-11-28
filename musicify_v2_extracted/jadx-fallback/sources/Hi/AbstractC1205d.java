package Hi;

/* JADX INFO: renamed from: Hi.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1205d extends Hi.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.f f6483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.i<p426uj.H> f6484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.i<p288nj.l> f6485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i<Ei.X> f6486d;

    public AbstractC1205d(p408tj.c r2, p087dj.f r3) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L37
            if (r3 == 0) goto L32
            r1.<init>()
            r1.f6483a = r3
            H.h0 r3 = new H.h0
            r0 = 1
            r3.<init>(r1, r0)
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f6484b = r0
            Hi.b r3 = new Hi.b
            r0 = 0
            r3.<init>(r1, r0)
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f6485c = r0
            Hi.c r3 = new Hi.c
            r0 = 0
            r3.<init>(r1, r0)
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f6486d = r0
            return
        L32:
            r1 = 1
            u(r1)
            throw r0
        L37:
            r1 = 0
            u(r1)
            throw r0
    }

    public static /* synthetic */ void u(int r19) {
            r0 = r19
            r1 = 20
            r2 = 19
            r3 = 17
            r4 = 16
            r5 = 14
            r6 = 12
            r7 = 9
            r8 = 6
            r9 = 5
            r10 = 4
            r11 = 3
            r12 = 2
            if (r0 == r12) goto L30
            if (r0 == r11) goto L30
            if (r0 == r10) goto L30
            if (r0 == r9) goto L30
            if (r0 == r8) goto L30
            if (r0 == r7) goto L30
            if (r0 == r6) goto L30
            if (r0 == r5) goto L30
            if (r0 == r4) goto L30
            if (r0 == r3) goto L30
            if (r0 == r2) goto L30
            if (r0 == r1) goto L30
            java.lang.String r13 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L32
        L30:
            java.lang.String r13 = "@NotNull method %s.%s must not return null"
        L32:
            if (r0 == r12) goto L4c
            if (r0 == r11) goto L4c
            if (r0 == r10) goto L4c
            if (r0 == r9) goto L4c
            if (r0 == r8) goto L4c
            if (r0 == r7) goto L4c
            if (r0 == r6) goto L4c
            if (r0 == r5) goto L4c
            if (r0 == r4) goto L4c
            if (r0 == r3) goto L4c
            if (r0 == r2) goto L4c
            if (r0 == r1) goto L4c
            r14 = r11
            goto L4d
        L4c:
            r14 = r12
        L4d:
            java.lang.Object[] r14 = new java.lang.Object[r14]
            java.lang.String r15 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor"
            r16 = 0
            switch(r0) {
                case 1: goto L72;
                case 2: goto L6f;
                case 3: goto L6f;
                case 4: goto L6f;
                case 5: goto L6f;
                case 6: goto L6f;
                case 7: goto L6a;
                case 8: goto L65;
                case 9: goto L6f;
                case 10: goto L60;
                case 11: goto L65;
                case 12: goto L6f;
                case 13: goto L6a;
                case 14: goto L6f;
                case 15: goto L60;
                case 16: goto L6f;
                case 17: goto L6f;
                case 18: goto L5b;
                case 19: goto L6f;
                case 20: goto L6f;
                default: goto L56;
            }
        L56:
            java.lang.String r17 = "storageManager"
            r14[r16] = r17
            goto L76
        L5b:
            java.lang.String r17 = "substitutor"
            r14[r16] = r17
            goto L76
        L60:
            java.lang.String r17 = "typeSubstitution"
            r14[r16] = r17
            goto L76
        L65:
            java.lang.String r17 = "kotlinTypeRefiner"
            r14[r16] = r17
            goto L76
        L6a:
            java.lang.String r17 = "typeArguments"
            r14[r16] = r17
            goto L76
        L6f:
            r14[r16] = r15
            goto L76
        L72:
            java.lang.String r17 = "name"
            r14[r16] = r17
        L76:
            java.lang.String r16 = "getMemberScope"
            java.lang.String r17 = "substitute"
            r18 = 1
            if (r0 == r12) goto Lbb
            if (r0 == r11) goto Lb6
            if (r0 == r10) goto Lb1
            if (r0 == r9) goto Lac
            if (r0 == r8) goto La7
            if (r0 == r7) goto La4
            if (r0 == r6) goto La4
            if (r0 == r5) goto La4
            if (r0 == r4) goto La4
            if (r0 == r3) goto L9f
            if (r0 == r2) goto L9c
            if (r0 == r1) goto L97
            r14[r18] = r15
            goto Lbf
        L97:
            java.lang.String r15 = "getDefaultType"
            r14[r18] = r15
            goto Lbf
        L9c:
            r14[r18] = r17
            goto Lbf
        L9f:
            java.lang.String r15 = "getUnsubstitutedMemberScope"
            r14[r18] = r15
            goto Lbf
        La4:
            r14[r18] = r16
            goto Lbf
        La7:
            java.lang.String r15 = "getContextReceivers"
            r14[r18] = r15
            goto Lbf
        Lac:
            java.lang.String r15 = "getThisAsReceiverParameter"
            r14[r18] = r15
            goto Lbf
        Lb1:
            java.lang.String r15 = "getUnsubstitutedInnerClassesScope"
            r14[r18] = r15
            goto Lbf
        Lb6:
            java.lang.String r15 = "getOriginal"
            r14[r18] = r15
            goto Lbf
        Lbb:
            java.lang.String r15 = "getName"
            r14[r18] = r15
        Lbf:
            switch(r0) {
                case 2: goto Lcc;
                case 3: goto Lcc;
                case 4: goto Lcc;
                case 5: goto Lcc;
                case 6: goto Lcc;
                case 7: goto Lca;
                case 8: goto Lca;
                case 9: goto Lcc;
                case 10: goto Lca;
                case 11: goto Lca;
                case 12: goto Lcc;
                case 13: goto Lca;
                case 14: goto Lcc;
                case 15: goto Lca;
                case 16: goto Lcc;
                case 17: goto Lcc;
                case 18: goto Lc7;
                case 19: goto Lcc;
                case 20: goto Lcc;
                default: goto Lc2;
            }
        Lc2:
            java.lang.String r15 = "<init>"
            r14[r12] = r15
            goto Lcc
        Lc7:
            r14[r12] = r17
            goto Lcc
        Lca:
            r14[r12] = r16
        Lcc:
            java.lang.String r13 = java.lang.String.format(r13, r14)
            if (r0 == r12) goto Lee
            if (r0 == r11) goto Lee
            if (r0 == r10) goto Lee
            if (r0 == r9) goto Lee
            if (r0 == r8) goto Lee
            if (r0 == r7) goto Lee
            if (r0 == r6) goto Lee
            if (r0 == r5) goto Lee
            if (r0 == r4) goto Lee
            if (r0 == r3) goto Lee
            if (r0 == r2) goto Lee
            if (r0 == r1) goto Lee
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            goto Lf3
        Lee:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r13)
        Lf3:
            throw r0
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.b(r0, r2)
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.X H0() {
            r0 = this;
            tj.i<Ei.X> r0 = r0.f6486d
            java.lang.Object r0 = r0.invoke()
            Ei.X r0 = (Ei.X) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 5
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l K(p426uj.g0 r2) {
            r1 = this;
            Ei.D r0 = p151gj.h.d(r1)
            vj.g$a r0 = p232kj.d.i(r0)
            nj.l r1 = r1.o(r2, r0)
            if (r1 == 0) goto Lf
            return r1
        Lf:
            r1 = 16
            u(r1)
            r1 = 0
            throw r1
    }

    @Override // Ei.InterfaceC1072e
    public p288nj.l S() {
            r0 = this;
            tj.i<nj.l> r0 = r0.f6485c
            java.lang.Object r0 = r0.invoke()
            nj.l r0 = (p288nj.l) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 4
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public p288nj.l W() {
            r1 = this;
            Ei.D r0 = p151gj.h.d(r1)
            vj.g$a r0 = p232kj.d.i(r0)
            nj.l r1 = r1.t(r0)
            if (r1 == 0) goto Lf
            return r1
        Lf:
            r1 = 17
            u(r1)
            r1 = 0
            throw r1
    }

    @Override // Ei.InterfaceC1072e
    public java.util.List<Ei.X> Y() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 6
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.J, Ei.InterfaceC1072e, Ei.InterfaceC1078k
    public final Ei.InterfaceC1072e a() {
            r0 = this;
            return r0
    }

    @Override // Hi.J, Ei.InterfaceC1072e, Ei.InterfaceC1078k
    public final Ei.InterfaceC1075h a() {
            r0 = this;
            return r0
    }

    @Override // Hi.J, Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k a() {
            r0 = this;
            return r0
    }

    @Override // Ei.d0
    public /* bridge */ /* synthetic */ Ei.InterfaceC1079l b(p426uj.k0 r1) {
            r0 = this;
            Ei.e r0 = r0.y(r1)
            return r0
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
            r0 = this;
            dj.f r0 = r0.f6483a
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 2
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1075h
    public final p426uj.H m() {
            r0 = this;
            tj.i<uj.H> r0 = r0.f6484b
            java.lang.Object r0 = r0.invoke()
            uj.H r0 = (p426uj.H) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 20
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.J
    public p288nj.l o(p426uj.g0 r3, vj.g r4) {
            r2 = this;
            r0 = 0
            if (r4 == 0) goto L24
            boolean r1 = r3.e()
            if (r1 == 0) goto L16
            nj.l r2 = r2.t(r4)
            if (r2 == 0) goto L10
            return r2
        L10:
            r2 = 12
            u(r2)
            throw r0
        L16:
            uj.k0 r3 = p426uj.k0.e(r3)
            nj.s r0 = new nj.s
            nj.l r2 = r2.t(r4)
            r0.<init>(r2, r3)
            return r0
        L24:
            r2 = 11
            u(r2)
            throw r0
    }

    public Ei.InterfaceC1072e y(p426uj.k0 r2) {
            r1 = this;
            if (r2 == 0) goto L11
            uj.g0 r0 = r2.f77062a
            boolean r0 = r0.e()
            if (r0 == 0) goto Lb
            return r1
        Lb:
            Hi.I r0 = new Hi.I
            r0.<init>(r1, r2)
            return r0
        L11:
            r1 = 18
            u(r1)
            r1 = 0
            throw r1
    }
}
