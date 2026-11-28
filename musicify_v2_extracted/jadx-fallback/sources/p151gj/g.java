package p151gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Hi.C1216o {
    }

    public static /* synthetic */ void a(int r11) {
            r0 = 25
            r1 = 23
            r2 = 12
            if (r11 == r2) goto Lf
            if (r11 == r1) goto Lf
            if (r11 == r0) goto Lf
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L11
        Lf:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        L11:
            r4 = 2
            if (r11 == r2) goto L1a
            if (r11 == r1) goto L1a
            if (r11 == r0) goto L1a
            r5 = 3
            goto L1b
        L1a:
            r5 = r4
        L1b:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory"
            r7 = 0
            switch(r11) {
                case 1: goto L53;
                case 2: goto L4e;
                case 3: goto L23;
                case 4: goto L53;
                case 5: goto L4e;
                case 6: goto L49;
                case 7: goto L23;
                case 8: goto L53;
                case 9: goto L4e;
                case 10: goto L44;
                case 11: goto L49;
                case 12: goto L41;
                case 13: goto L23;
                case 14: goto L53;
                case 15: goto L23;
                case 16: goto L53;
                case 17: goto L23;
                case 18: goto L53;
                case 19: goto L49;
                case 20: goto L3c;
                case 21: goto L37;
                case 22: goto L32;
                case 23: goto L41;
                case 24: goto L32;
                case 25: goto L41;
                case 26: goto L32;
                case 27: goto L2d;
                case 28: goto L2d;
                case 29: goto L2d;
                case 30: goto L28;
                case 31: goto L53;
                case 32: goto L28;
                case 33: goto L53;
                case 34: goto L28;
                case 35: goto L53;
                default: goto L23;
            }
        L23:
            java.lang.String r8 = "propertyDescriptor"
            r5[r7] = r8
            goto L57
        L28:
            java.lang.String r8 = "owner"
            r5[r7] = r8
            goto L57
        L2d:
            java.lang.String r8 = "descriptor"
            r5[r7] = r8
            goto L57
        L32:
            java.lang.String r8 = "enumClass"
            r5[r7] = r8
            goto L57
        L37:
            java.lang.String r8 = "source"
            r5[r7] = r8
            goto L57
        L3c:
            java.lang.String r8 = "containingClass"
            r5[r7] = r8
            goto L57
        L41:
            r5[r7] = r6
            goto L57
        L44:
            java.lang.String r8 = "visibility"
            r5[r7] = r8
            goto L57
        L49:
            java.lang.String r8 = "sourceElement"
            r5[r7] = r8
            goto L57
        L4e:
            java.lang.String r8 = "parameterAnnotations"
            r5[r7] = r8
            goto L57
        L53:
            java.lang.String r8 = "annotations"
            r5[r7] = r8
        L57:
            java.lang.String r7 = "createSetter"
            java.lang.String r8 = "createEnumValuesMethod"
            java.lang.String r9 = "createEnumValueOfMethod"
            r10 = 1
            if (r11 == r2) goto L6d
            if (r11 == r1) goto L6a
            if (r11 == r0) goto L67
            r5[r10] = r6
            goto L6f
        L67:
            r5[r10] = r9
            goto L6f
        L6a:
            r5[r10] = r8
            goto L6f
        L6d:
            r5[r10] = r7
        L6f:
            switch(r11) {
                case 3: goto Laf;
                case 4: goto Laf;
                case 5: goto Laf;
                case 6: goto Laf;
                case 7: goto Laf;
                case 8: goto Laf;
                case 9: goto Laf;
                case 10: goto Laf;
                case 11: goto Laf;
                case 12: goto Lb1;
                case 13: goto Laa;
                case 14: goto Laa;
                case 15: goto La5;
                case 16: goto La5;
                case 17: goto La5;
                case 18: goto La5;
                case 19: goto La5;
                case 20: goto La0;
                case 21: goto La0;
                case 22: goto L9d;
                case 23: goto Lb1;
                case 24: goto L9a;
                case 25: goto Lb1;
                case 26: goto L95;
                case 27: goto L90;
                case 28: goto L8b;
                case 29: goto L86;
                case 30: goto L81;
                case 31: goto L81;
                case 32: goto L7c;
                case 33: goto L7c;
                case 34: goto L77;
                case 35: goto L77;
                default: goto L72;
            }
        L72:
            java.lang.String r6 = "createDefaultSetter"
            r5[r4] = r6
            goto Lb1
        L77:
            java.lang.String r6 = "createContextReceiverParameterForClass"
            r5[r4] = r6
            goto Lb1
        L7c:
            java.lang.String r6 = "createContextReceiverParameterForCallable"
            r5[r4] = r6
            goto Lb1
        L81:
            java.lang.String r6 = "createExtensionReceiverParameterForCallable"
            r5[r4] = r6
            goto Lb1
        L86:
            java.lang.String r6 = "isEnumSpecialMethod"
            r5[r4] = r6
            goto Lb1
        L8b:
            java.lang.String r6 = "isEnumValueOfMethod"
            r5[r4] = r6
            goto Lb1
        L90:
            java.lang.String r6 = "isEnumValuesMethod"
            r5[r4] = r6
            goto Lb1
        L95:
            java.lang.String r6 = "createEnumEntriesProperty"
            r5[r4] = r6
            goto Lb1
        L9a:
            r5[r4] = r9
            goto Lb1
        L9d:
            r5[r4] = r8
            goto Lb1
        La0:
            java.lang.String r6 = "createPrimaryConstructorForObject"
            r5[r4] = r6
            goto Lb1
        La5:
            java.lang.String r6 = "createGetter"
            r5[r4] = r6
            goto Lb1
        Laa:
            java.lang.String r6 = "createDefaultGetter"
            r5[r4] = r6
            goto Lb1
        Laf:
            r5[r4] = r7
        Lb1:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r11 == r2) goto Lc1
            if (r11 == r1) goto Lc1
            if (r11 == r0) goto Lc1
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>(r3)
            goto Lc6
        Lc1:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>(r3)
        Lc6:
            throw r11
    }

    public static Hi.W b(Ei.InterfaceC1068a r3, p426uj.AbstractC6333z r4, p087dj.f r5, Fi.g r6, int r7) {
            r0 = 0
            if (r6 == 0) goto L2d
            if (r4 != 0) goto L6
            return r0
        L6:
            Hi.W r1 = new Hi.W
            oj.b r2 = new oj.b
            r2.<init>(r3, r4, r5, r0)
            Gj.n r4 = p087dj.g.f56907a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = p087dj.g.f56908b
            r4.append(r5)
            r5 = 95
            r4.append(r5)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            dj.f r4 = p087dj.f.o(r4)
            r1.<init>(r3, r2, r6, r4)
            return r1
        L2d:
            r3 = 33
            a(r3)
            throw r0
    }

    public static Hi.U c(Ei.U r2, Fi.g r3) {
            Ei.b0 r0 = r2.h()
            r1 = 1
            Hi.U r2 = i(r2, r3, r1, r0)
            return r2
    }

    public static Hi.V d(Ei.U r6, Fi.g r7) {
            Fi.g$a$a r2 = Fi.g.a.f4448a
            Ei.b0 r5 = r6.h()
            if (r5 == 0) goto L14
            Ei.r r4 = r6.getVisibility()
            r3 = 1
            r0 = r6
            r1 = r7
            Hi.V r6 = j(r0, r1, r2, r3, r4, r5)
            return r6
        L14:
            r6 = 6
            a(r6)
            r6 = 0
            throw r6
    }

    public static Hi.T e(Hi.AbstractC1205d r18) {
            r0 = 0
            if (r18 == 0) goto L86
            Ei.D r1 = p151gj.h.d(r18)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r1, r2)
            Ei.C r2 = p151gj.t.f58891a
            java.lang.Object r2 = r1.i0(r2)
            gj.s r2 = (p151gj.s) r2
            if (r2 != 0) goto L18
            gj.c r2 = p151gj.c.f58868a
        L18:
            Ei.e r1 = r2.a(r1)
            if (r1 != 0) goto L1f
            return r0
        L1f:
            Fi.g$a$a r4 = Fi.g.a.f4448a
            Ei.B r5 = Ei.B.FINAL
            Ei.q$h r6 = Ei.C1084q.f3456e
            dj.f r9 = Bi.s.f1478b
            Ei.b$a r10 = Ei.InterfaceC1069b.a.SYNTHESIZED
            Ei.b0 r11 = r18.h()
            r8 = 0
            r7 = r6
            r6 = r5
            r5 = r18
            Hi.T r3 = Hi.T.O0(r5, r6, r7, r8, r9, r10, r11)
            r5 = r6
            r6 = r7
            Hi.U r2 = new Hi.U
            Ei.b0 r12 = r18.h()
            r9 = 0
            r7 = 0
            r11 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r3.Q0(r2, r0, r0, r0)
            uj.W$a r4 = p426uj.W.f77019b
            r4.getClass()
            uj.W r4 = p426uj.W.f77020c
            uj.Y r1 = r1.i()
            uj.f0 r5 = new uj.f0
            uj.H r6 = r18.m()
            r5.<init>(r6)
            java.util.List r5 = java.util.Collections.singletonList(r5)
            java.lang.String r6 = "attributes"
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.String r6 = "constructor"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "arguments"
            kotlin.jvm.internal.l.g(r5, r6)
            r6 = 0
            uj.H r13 = p426uj.C.c(r4, r1, r5, r6, r0)
            java.util.List r14 = java.util.Collections.EMPTY_LIST
            r15 = 0
            r16 = 0
            r17 = r14
            r12 = r3
            r12.S0(r13, r14, r15, r16, r17)
            uj.z r0 = r3.getReturnType()
            r2.P0(r0)
            return r3
        L86:
            r1 = 26
            a(r1)
            throw r0
    }

    public static Hi.X f(Hi.AbstractC1205d r14) {
            if (r14 == 0) goto L44
            Fi.g$a$a r4 = Fi.g.a.f4448a
            dj.f r0 = Bi.s.f1479c
            Ei.b$a r1 = Ei.InterfaceC1069b.a.SYNTHESIZED
            Ei.b0 r2 = r14.h()
            Hi.X r1 = Hi.X.X0(r14, r0, r1, r2)
            Hi.e0 r0 = new Hi.e0
            java.lang.String r2 = "value"
            dj.f r5 = p087dj.f.o(r2)
            Bi.m r2 = p232kj.d.e(r14)
            uj.H r6 = r2.v()
            Ei.b0 r11 = r14.h()
            r8 = 0
            r9 = 0
            r2 = 0
            r3 = 0
            r7 = 0
            r10 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            java.util.List r10 = java.util.Collections.singletonList(r0)
            uj.H r11 = r14.m()
            Ei.B r12 = Ei.B.FINAL
            Ei.q$h r13 = Ei.C1084q.f3456e
            r6 = 0
            r7 = 0
            r9 = r8
            r5 = r1
            Hi.X r14 = r5.Z0(r6, r7, r8, r9, r10, r11, r12, r13)
            return r14
        L44:
            r14 = 24
            a(r14)
            r14 = 0
            throw r14
    }

    public static Hi.X g(Hi.AbstractC1205d r12) {
            if (r12 == 0) goto L2b
            dj.f r0 = Bi.s.f1477a
            Ei.b$a r1 = Ei.InterfaceC1069b.a.SYNTHESIZED
            Ei.b0 r2 = r12.h()
            Hi.X r3 = Hi.X.X0(r12, r0, r1, r2)
            java.util.List r6 = java.util.Collections.EMPTY_LIST
            Bi.m r0 = p232kj.d.e(r12)
            uj.p0 r1 = p426uj.p0.INVARIANT
            uj.H r12 = r12.m()
            uj.H r9 = r0.i(r1, r12)
            Ei.B r10 = Ei.B.FINAL
            Ei.q$h r11 = Ei.C1084q.f3456e
            r4 = 0
            r5 = 0
            r7 = r6
            r8 = r6
            Hi.X r12 = r3.Z0(r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        L2b:
            r12 = 22
            a(r12)
            r12 = 0
            throw r12
    }

    public static Hi.W h(Ei.InterfaceC1068a r3, p426uj.AbstractC6333z r4, Fi.g r5) {
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            Hi.W r1 = new Hi.W
            oj.c r2 = new oj.c
            r2.<init>(r3, r4, r0)
            r1.<init>(r3, r2, r5)
            return r1
    }

    public static Hi.U i(Ei.U r12, Fi.g r13, boolean r14, Ei.b0 r15) {
            r0 = 0
            if (r13 == 0) goto L22
            if (r15 == 0) goto L1c
            Hi.U r1 = new Hi.U
            Ei.B r4 = r12.p()
            Ei.r r5 = r12.getVisibility()
            Ei.b$a r9 = Ei.InterfaceC1069b.a.DECLARATION
            r10 = 0
            r7 = 0
            r8 = 0
            r2 = r12
            r3 = r13
            r6 = r14
            r11 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r1
        L1c:
            r12 = 19
            a(r12)
            throw r0
        L22:
            r12 = 18
            a(r12)
            throw r0
    }

    public static Hi.V j(Ei.U r12, Fi.g r13, Fi.g r14, boolean r15, Ei.r r16, Ei.b0 r17) {
            r0 = 0
            if (r13 == 0) goto L3b
            if (r14 == 0) goto L35
            if (r16 == 0) goto L2f
            if (r17 == 0) goto L29
            Hi.V r1 = new Hi.V
            Ei.B r4 = r12.p()
            Ei.b$a r9 = Ei.InterfaceC1069b.a.DECLARATION
            r10 = 0
            r7 = 0
            r8 = 0
            r2 = r12
            r3 = r13
            r6 = r15
            r5 = r16
            r11 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            uj.z r12 = r12.getType()
            Hi.e0 r12 = Hi.V.O0(r1, r12, r14)
            r1.f6462y = r12
            return r1
        L29:
            r12 = 11
            a(r12)
            throw r0
        L2f:
            r12 = 10
            a(r12)
            throw r0
        L35:
            r12 = 9
            a(r12)
            throw r0
        L3b:
            r12 = 8
            a(r12)
            throw r0
    }

    public static boolean k(Ei.InterfaceC1088v r2) {
            Ei.b$a r0 = r2.getKind()
            Ei.b$a r1 = Ei.InterfaceC1069b.a.SYNTHESIZED
            if (r0 != r1) goto L18
            Ei.k r2 = r2.d()
            int r0 = p151gj.h.f58874a
            Ei.f r0 = Ei.EnumC1073f.ENUM_CLASS
            boolean r2 = p151gj.h.n(r2, r0)
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }
}
