package Pi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f extends Hi.T implements Pi.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f15497c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final kotlin.Pair<Ei.InterfaceC1068a.InterfaceC0042a<?>, ?> f15498d0;

    public f(Ei.InterfaceC1078k r16, Fi.g r17, Ei.B r18, Ei.r r19, boolean r20, p087dj.f r21, Ei.b0 r22, Ei.U r23, Ei.InterfaceC1069b.a r24, boolean r25, kotlin.Pair<Ei.InterfaceC1068a.InterfaceC0042a<?>, ?> r26) {
            r15 = this;
            r0 = 0
            if (r16 == 0) goto L51
            if (r17 == 0) goto L4c
            if (r18 == 0) goto L47
            if (r19 == 0) goto L42
            if (r21 == 0) goto L3d
            if (r22 == 0) goto L38
            if (r24 == 0) goto L33
            r11 = 0
            r12 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r0 = r15
            r1 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r9 = r22
            r2 = r23
            r8 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1 = r25
            r15.f15497c0 = r1
            r1 = r26
            r15.f15498d0 = r1
            return
        L33:
            r1 = 6
            I0(r1)
            throw r0
        L38:
            r1 = 5
            I0(r1)
            throw r0
        L3d:
            r1 = 4
            I0(r1)
            throw r0
        L42:
            r1 = 3
            I0(r1)
            throw r0
        L47:
            r1 = 2
            I0(r1)
            throw r0
        L4c:
            r1 = 1
            I0(r1)
            throw r0
        L51:
            r1 = 0
            I0(r1)
            throw r0
    }

    public static /* synthetic */ void I0(int r7) {
            r0 = 21
            if (r7 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 2
            if (r7 == r0) goto Le
            r3 = 3
            goto Lf
        Le:
            r3 = r2
        Lf:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor"
            r5 = 0
            switch(r7) {
                case 1: goto L5b;
                case 2: goto L56;
                case 3: goto L51;
                case 4: goto L4c;
                case 5: goto L47;
                case 6: goto L42;
                case 7: goto L17;
                case 8: goto L5b;
                case 9: goto L56;
                case 10: goto L51;
                case 11: goto L4c;
                case 12: goto L47;
                case 13: goto L3d;
                case 14: goto L38;
                case 15: goto L33;
                case 16: goto L42;
                case 17: goto L2e;
                case 18: goto L47;
                case 19: goto L29;
                case 20: goto L24;
                case 21: goto L21;
                case 22: goto L1c;
                default: goto L17;
            }
        L17:
            java.lang.String r6 = "containingDeclaration"
            r3[r5] = r6
            goto L5f
        L1c:
            java.lang.String r6 = "inType"
            r3[r5] = r6
            goto L5f
        L21:
            r3[r5] = r4
            goto L5f
        L24:
            java.lang.String r6 = "enhancedReturnType"
            r3[r5] = r6
            goto L5f
        L29:
            java.lang.String r6 = "enhancedValueParameterTypes"
            r3[r5] = r6
            goto L5f
        L2e:
            java.lang.String r6 = "newName"
            r3[r5] = r6
            goto L5f
        L33:
            java.lang.String r6 = "newVisibility"
            r3[r5] = r6
            goto L5f
        L38:
            java.lang.String r6 = "newModality"
            r3[r5] = r6
            goto L5f
        L3d:
            java.lang.String r6 = "newOwner"
            r3[r5] = r6
            goto L5f
        L42:
            java.lang.String r6 = "kind"
            r3[r5] = r6
            goto L5f
        L47:
            java.lang.String r6 = "source"
            r3[r5] = r6
            goto L5f
        L4c:
            java.lang.String r6 = "name"
            r3[r5] = r6
            goto L5f
        L51:
            java.lang.String r6 = "visibility"
            r3[r5] = r6
            goto L5f
        L56:
            java.lang.String r6 = "modality"
            r3[r5] = r6
            goto L5f
        L5b:
            java.lang.String r6 = "annotations"
            r3[r5] = r6
        L5f:
            java.lang.String r5 = "enhance"
            r6 = 1
            if (r7 == r0) goto L67
            r3[r6] = r4
            goto L69
        L67:
            r3[r6] = r5
        L69:
            switch(r7) {
                case 7: goto L7e;
                case 8: goto L7e;
                case 9: goto L7e;
                case 10: goto L7e;
                case 11: goto L7e;
                case 12: goto L7e;
                case 13: goto L79;
                case 14: goto L79;
                case 15: goto L79;
                case 16: goto L79;
                case 17: goto L79;
                case 18: goto L79;
                case 19: goto L76;
                case 20: goto L76;
                case 21: goto L82;
                case 22: goto L71;
                default: goto L6c;
            }
        L6c:
            java.lang.String r4 = "<init>"
            r3[r2] = r4
            goto L82
        L71:
            java.lang.String r4 = "setInType"
            r3[r2] = r4
            goto L82
        L76:
            r3[r2] = r5
            goto L82
        L79:
            java.lang.String r4 = "createSubstitutedCopy"
            r3[r2] = r4
            goto L82
        L7e:
            java.lang.String r4 = "create"
            r3[r2] = r4
        L82:
            java.lang.String r1 = java.lang.String.format(r1, r3)
            if (r7 == r0) goto L8e
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r1)
            goto L93
        L8e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
        L93:
            throw r7
    }

    public static Pi.f T0(Ei.InterfaceC1078k r13, Qi.f r14, Ei.B r15, Ei.r r16, boolean r17, p087dj.f r18, Ti.a r19, boolean r20) {
            r0 = 0
            if (r13 == 0) goto L32
            if (r15 == 0) goto L2c
            if (r18 == 0) goto L26
            if (r19 == 0) goto L20
            Pi.f r1 = new Pi.f
            Ei.b$a r10 = Ei.InterfaceC1069b.a.DECLARATION
            r12 = 0
            r9 = 0
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r11 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r1
        L20:
            r13 = 12
            I0(r13)
            throw r0
        L26:
            r13 = 11
            I0(r13)
            throw r0
        L2c:
            r13 = 9
            I0(r13)
            throw r0
        L32:
            r13 = 7
            I0(r13)
            throw r0
    }

    @Override // Hi.T
    public final Hi.T P0(Ei.InterfaceC1078k r13, Ei.B r14, Ei.r r15, Ei.U r16, Ei.InterfaceC1069b.a r17, p087dj.f r18) {
            r12 = this;
            Ei.b0$a r7 = Ei.b0.f3431a
            r0 = 0
            if (r13 == 0) goto L3e
            if (r14 == 0) goto L38
            if (r15 == 0) goto L32
            if (r17 == 0) goto L2c
            if (r18 == 0) goto L26
            Pi.f r0 = new Pi.f
            Fi.g r2 = r12.getAnnotations()
            kotlin.Pair<Ei.a$a<?>, ?> r11 = r12.f15498d0
            boolean r5 = r12.f6498f
            boolean r10 = r12.f15497c0
            r1 = r13
            r3 = r14
            r4 = r15
            r8 = r16
            r9 = r17
            r6 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L26:
            r12 = 17
            I0(r12)
            throw r0
        L2c:
            r12 = 16
            I0(r12)
            throw r0
        L32:
            r12 = 15
            I0(r12)
            throw r0
        L38:
            r12 = 14
            I0(r12)
            throw r0
        L3e:
            r12 = 13
            I0(r12)
            throw r0
    }

    @Override // Hi.T
    public final void R0(p426uj.AbstractC6333z r1) {
            r0 = this;
            return
    }

    @Override // Hi.f0, Ei.InterfaceC1068a
    public final boolean e0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.T, Ei.InterfaceC1068a
    public final <V> V g0(Ei.InterfaceC1068a.InterfaceC0042a<V> r2) {
            r1 = this;
            kotlin.Pair<Ei.a$a<?>, ?> r1 = r1.f15498d0
            if (r1 == 0) goto L15
            java.lang.Object r0 = r1.getFirst()
            Ei.a$a r0 = (Ei.InterfaceC1068a.InterfaceC0042a) r0
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L15
            java.lang.Object r1 = r1.getSecond()
            return r1
        L15:
            r1 = 0
            return r1
    }

    @Override // Hi.T, Ei.o0
    public final boolean isConst() {
            r2 = this;
            uj.z r0 = r2.getType()
            boolean r2 = r2.f15497c0
            if (r2 == 0) goto L3c
            java.lang.String r2 = "type"
            kotlin.jvm.internal.l.g(r0, r2)
            boolean r2 = Bi.m.H(r0)
            if (r2 != 0) goto L19
            boolean r2 = Bi.w.a(r0)
            if (r2 == 0) goto L1f
        L19:
            boolean r2 = p426uj.m0.e(r0)
            if (r2 == 0) goto L25
        L1f:
            boolean r2 = Bi.m.I(r0)
            if (r2 == 0) goto L3c
        L25:
            Vi.f r2 = Vi.d0.f24305a
            dj.c r2 = Ni.B.f13467p
            java.lang.String r1 = "ENHANCED_NULLABILITY_ANNOTATION"
            kotlin.jvm.internal.l.f(r2, r1)
            boolean r2 = vj.b.a.t(r0, r2)
            if (r2 == 0) goto L3a
            boolean r2 = Bi.m.I(r0)
            if (r2 == 0) goto L3c
        L3a:
            r2 = 1
            return r2
        L3c:
            r2 = 0
            return r2
    }

    @Override // Pi.a
    public final Pi.a u0(p426uj.AbstractC6333z r25, java.util.ArrayList r26, p426uj.AbstractC6333z r27, kotlin.Pair r28) {
            r24 = this;
            r0 = r24
            r1 = r25
            Ei.U r2 = r0.a()
            r3 = 0
            if (r2 != r0) goto Ld
            r12 = r3
            goto L12
        Ld:
            Ei.U r2 = r0.a()
            r12 = r2
        L12:
            Pi.f r14 = new Pi.f
            Ei.k r5 = r0.d()
            Fi.g r6 = r0.getAnnotations()
            Ei.B r7 = r0.p()
            Ei.r r8 = r0.getVisibility()
            dj.f r10 = r0.getName()
            Ei.b0 r11 = r0.h()
            Ei.b$a r13 = r0.getKind()
            r4 = r14
            boolean r14 = r0.f15497c0
            boolean r9 = r0.f6498f
            r15 = r28
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            Hi.U r2 = r0.f6440Y
            if (r2 == 0) goto L79
            Hi.U r13 = new Hi.U
            Fi.g r15 = r2.getAnnotations()
            Ei.B r16 = r2.p()
            Ei.r r17 = r2.getVisibility()
            boolean r5 = r2.f6424e
            Ei.b$a r21 = r0.getKind()
            if (r12 != 0) goto L57
            r22 = r3
            goto L5d
        L57:
            Hi.U r6 = r12.getGetter()
            r22 = r6
        L5d:
            Ei.b0 r23 = r2.h()
            boolean r6 = r2.f6425f
            boolean r7 = r2.f6428j
            r14 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            Ei.v r2 = r2.f6430x
            r13.f6430x = r2
            r5 = r27
            r13.f6460y = r5
            r2 = r13
            goto L7c
        L79:
            r5 = r27
            r2 = r3
        L7c:
            Hi.V r6 = r0.f6441Z
            if (r6 == 0) goto Lca
            Hi.V r13 = new Hi.V
            Fi.g r15 = r6.getAnnotations()
            Ei.B r16 = r6.p()
            Ei.r r17 = r6.getVisibility()
            boolean r7 = r6.f6424e
            Ei.b$a r21 = r0.getKind()
            if (r12 != 0) goto L99
            r22 = r3
            goto L9f
        L99:
            Ei.W r8 = r12.e()
            r22 = r8
        L9f:
            Ei.b0 r23 = r6.h()
            boolean r8 = r6.f6425f
            boolean r9 = r6.f6428j
            r14 = r4
            r18 = r7
            r19 = r8
            r20 = r9
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            Ei.v r7 = r13.f6430x
            r13.f6430x = r7
            java.util.List r6 = r6.g()
            r7 = 0
            java.lang.Object r6 = r6.get(r7)
            Ei.n0 r6 = (Ei.n0) r6
            if (r6 == 0) goto Lc5
            r13.f6462y = r6
            goto Lcb
        Lc5:
            r0 = 6
            Hi.V.I0(r0)
            throw r3
        Lca:
            r13 = r3
        Lcb:
            Hi.A r6 = r0.f6442a0
            Hi.A r7 = r0.f6443b0
            r4.Q0(r2, r13, r6, r7)
            oi.a<tj.j<ij.g<?>>> r2 = r0.f6500h
            if (r2 == 0) goto Ldb
            tj.j<ij.g<?>> r6 = r0.f6499g
            r4.M0(r6, r2)
        Ldb:
            java.util.Collection r2 = r0.k()
            r4.C0(r2)
            if (r1 != 0) goto Le6
        Le4:
            r8 = r3
            goto Led
        Le6:
            Fi.g$a$a r2 = Fi.g.a.f4448a
            Hi.W r3 = p151gj.g.h(r0, r1, r2)
            goto Le4
        Led:
            java.util.List r6 = r0.getTypeParameters()
            Ei.X r7 = r0.f6437V
            bi.x r9 = p042bi.x.f36258a
            r4.S0(r5, r6, r7, r8, r9)
            return r4
    }
}
