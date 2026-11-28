package Pi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Hi.X implements Pi.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final Pi.e.a f15493i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Pi.e.b f15494j0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Pi.e.c f15495g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f15496h0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Ei.InterfaceC1068a.InterfaceC0042a<Ei.n0> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Ei.InterfaceC1068a.InterfaceC0042a<java.lang.Boolean> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Pi.e.c> {
        private static final /* synthetic */ Pi.e.c[] $VALUES = null;
        public static final Pi.e.c NON_STABLE_DECLARED = null;
        public static final Pi.e.c NON_STABLE_SYNTHESIZED = null;
        public static final Pi.e.c STABLE_DECLARED = null;
        public static final Pi.e.c STABLE_SYNTHESIZED = null;
        public final boolean isStable;
        public final boolean isSynthesized;

        static {
                Pi.e$c r0 = new Pi.e$c
                java.lang.String r1 = "NON_STABLE_DECLARED"
                r2 = 0
                r0.<init>(r2, r1, r2, r2)
                Pi.e.c.NON_STABLE_DECLARED = r0
                Pi.e$c r1 = new Pi.e$c
                java.lang.String r3 = "STABLE_DECLARED"
                r4 = 1
                r1.<init>(r4, r3, r4, r2)
                Pi.e.c.STABLE_DECLARED = r1
                Pi.e$c r3 = new Pi.e$c
                java.lang.String r5 = "NON_STABLE_SYNTHESIZED"
                r6 = 2
                r3.<init>(r6, r5, r2, r4)
                Pi.e.c.NON_STABLE_SYNTHESIZED = r3
                Pi.e$c r2 = new Pi.e$c
                java.lang.String r5 = "STABLE_SYNTHESIZED"
                r6 = 3
                r2.<init>(r6, r5, r4, r4)
                Pi.e.c.STABLE_SYNTHESIZED = r2
                Pi.e$c[] r0 = new Pi.e.c[]{r0, r1, r3, r2}
                Pi.e.c.$VALUES = r0
                return
        }

        public c(int r1, java.lang.String r2, boolean r3, boolean r4) {
                r0 = this;
                r0.<init>(r2, r1)
                r0.isStable = r3
                r0.isSynthesized = r4
                return
        }

        public static Pi.e.c valueOf(java.lang.String r1) {
                java.lang.Class<Pi.e$c> r0 = Pi.e.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Pi.e$c r1 = (Pi.e.c) r1
                return r1
        }

        public static Pi.e.c[] values() {
                Pi.e$c[] r0 = Pi.e.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Pi.e$c[] r0 = (Pi.e.c[]) r0
                return r0
        }
    }

    static {
            Pi.e$a r0 = new Pi.e$a
            r0.<init>()
            Pi.e.f15493i0 = r0
            Pi.e$b r0 = new Pi.e$b
            r0.<init>()
            Pi.e.f15494j0 = r0
            return
    }

    public e(Ei.InterfaceC1078k r2, Ei.a0 r3, Fi.g r4, p087dj.f r5, Ei.InterfaceC1069b.a r6, Ei.b0 r7, boolean r8) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L27
            if (r4 == 0) goto L22
            if (r5 == 0) goto L1d
            if (r6 == 0) goto L18
            if (r7 == 0) goto L13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r1.f15495g0 = r0
            r1.f15496h0 = r8
            return
        L13:
            r1 = 4
            I0(r1)
            throw r0
        L18:
            r1 = 3
            I0(r1)
            throw r0
        L1d:
            r1 = 2
            I0(r1)
            throw r0
        L22:
            r1 = 1
            I0(r1)
            throw r0
        L27:
            r1 = 0
            I0(r1)
            throw r0
    }

    public static /* synthetic */ void I0(int r11) {
            r0 = 21
            r1 = 18
            r2 = 13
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
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor"
            r7 = 0
            switch(r11) {
                case 1: goto L5d;
                case 2: goto L58;
                case 3: goto L53;
                case 4: goto L4e;
                case 5: goto L23;
                case 6: goto L5d;
                case 7: goto L58;
                case 8: goto L4e;
                case 9: goto L49;
                case 10: goto L44;
                case 11: goto L3f;
                case 12: goto L3a;
                case 13: goto L37;
                case 14: goto L32;
                case 15: goto L53;
                case 16: goto L5d;
                case 17: goto L4e;
                case 18: goto L37;
                case 19: goto L2d;
                case 20: goto L28;
                case 21: goto L37;
                default: goto L23;
            }
        L23:
            java.lang.String r8 = "containingDeclaration"
            r5[r7] = r8
            goto L61
        L28:
            java.lang.String r8 = "enhancedReturnType"
            r5[r7] = r8
            goto L61
        L2d:
            java.lang.String r8 = "enhancedValueParameterTypes"
            r5[r7] = r8
            goto L61
        L32:
            java.lang.String r8 = "newOwner"
            r5[r7] = r8
            goto L61
        L37:
            r5[r7] = r6
            goto L61
        L3a:
            java.lang.String r8 = "visibility"
            r5[r7] = r8
            goto L61
        L3f:
            java.lang.String r8 = "unsubstitutedValueParameters"
            r5[r7] = r8
            goto L61
        L44:
            java.lang.String r8 = "typeParameters"
            r5[r7] = r8
            goto L61
        L49:
            java.lang.String r8 = "contextReceiverParameters"
            r5[r7] = r8
            goto L61
        L4e:
            java.lang.String r8 = "source"
            r5[r7] = r8
            goto L61
        L53:
            java.lang.String r8 = "kind"
            r5[r7] = r8
            goto L61
        L58:
            java.lang.String r8 = "name"
            r5[r7] = r8
            goto L61
        L5d:
            java.lang.String r8 = "annotations"
            r5[r7] = r8
        L61:
            java.lang.String r7 = "initialize"
            java.lang.String r8 = "createSubstitutedCopy"
            java.lang.String r9 = "enhance"
            r10 = 1
            if (r11 == r2) goto L77
            if (r11 == r1) goto L74
            if (r11 == r0) goto L71
            r5[r10] = r6
            goto L79
        L71:
            r5[r10] = r9
            goto L79
        L74:
            r5[r10] = r8
            goto L79
        L77:
            r5[r10] = r7
        L79:
            switch(r11) {
                case 5: goto L8a;
                case 6: goto L8a;
                case 7: goto L8a;
                case 8: goto L8a;
                case 9: goto L87;
                case 10: goto L87;
                case 11: goto L87;
                case 12: goto L87;
                case 13: goto L8e;
                case 14: goto L84;
                case 15: goto L84;
                case 16: goto L84;
                case 17: goto L84;
                case 18: goto L8e;
                case 19: goto L81;
                case 20: goto L81;
                case 21: goto L8e;
                default: goto L7c;
            }
        L7c:
            java.lang.String r6 = "<init>"
            r5[r4] = r6
            goto L8e
        L81:
            r5[r4] = r9
            goto L8e
        L84:
            r5[r4] = r8
            goto L8e
        L87:
            r5[r4] = r7
            goto L8e
        L8a:
            java.lang.String r6 = "createJavaMethod"
            r5[r4] = r6
        L8e:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r11 == r2) goto L9e
            if (r11 == r1) goto L9e
            if (r11 == r0) goto L9e
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>(r3)
            goto La3
        L9e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>(r3)
        La3:
            throw r11
    }

    public static Pi.e b1(Ei.InterfaceC1078k r9, Qi.f r10, p087dj.f r11, Ti.a r12, boolean r13) {
            r0 = 0
            if (r9 == 0) goto L20
            if (r11 == 0) goto L1b
            if (r12 == 0) goto L15
            Pi.e r1 = new Pi.e
            r3 = 0
            Ei.b$a r6 = Ei.InterfaceC1069b.a.DECLARATION
            r2 = r9
            r4 = r10
            r5 = r11
            r7 = r12
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
        L15:
            r9 = 8
            I0(r9)
            throw r0
        L1b:
            r9 = 7
            I0(r9)
            throw r0
        L20:
            r9 = 5
            I0(r9)
            throw r0
    }

    @Override // Hi.X, Hi.D
    public final Hi.D N0(Ei.InterfaceC1069b.a r10, Ei.InterfaceC1078k r11, Ei.InterfaceC1088v r12, Ei.b0 r13, Fi.g r14, p087dj.f r15) {
            r9 = this;
            r0 = 0
            if (r11 == 0) goto L34
            if (r10 == 0) goto L2e
            if (r14 == 0) goto L28
            Pi.e r1 = new Pi.e
            r3 = r12
            Ei.a0 r3 = (Ei.a0) r3
            if (r15 == 0) goto L10
        Le:
            r5 = r15
            goto L15
        L10:
            dj.f r15 = r9.getName()
            goto Le
        L15:
            boolean r8 = r9.f15496h0
            r6 = r10
            r2 = r11
            r7 = r13
            r4 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            Pi.e$c r9 = r9.f15495g0
            boolean r10 = r9.isStable
            boolean r9 = r9.isSynthesized
            r1.c1(r10, r9)
            return r1
        L28:
            r9 = 16
            I0(r9)
            throw r0
        L2e:
            r9 = 15
            I0(r9)
            throw r0
        L34:
            r9 = 14
            I0(r9)
            throw r0
    }

    @Override // Hi.X
    public final Hi.X a1(Hi.W r2, Ei.X r3, java.util.List r4, java.util.List r5, java.util.List r6, p426uj.AbstractC6333z r7, Ei.B r8, Ei.r r9, java.util.Map r10) {
            r1 = this;
            r0 = 0
            if (r4 == 0) goto La0
            if (r5 == 0) goto L9a
            if (r6 == 0) goto L94
            if (r9 == 0) goto L8e
            super.a1(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            Aj.v r2 = Aj.v.f537a
            r2.getClass()
            java.util.List<Aj.k> r2 = Aj.v.f538b
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L87
            java.lang.Object r3 = r2.next()
            Aj.k r3 = (Aj.k) r3
            r3.getClass()
            dj.f r4 = r3.f518a
            if (r4 == 0) goto L35
            dj.f r5 = r1.getName()
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 != 0) goto L35
            goto L17
        L35:
            Gj.n r4 = r3.f519b
            if (r4 == 0) goto L4d
            dj.f r5 = r1.getName()
            java.lang.String r5 = r5.e()
            java.lang.String r6 = "asString(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            boolean r4 = r4.e(r5)
            if (r4 != 0) goto L4d
            goto L17
        L4d:
            java.util.Collection<dj.f> r4 = r3.f520c
            if (r4 == 0) goto L5c
            dj.f r5 = r1.getName()
            boolean r4 = r4.contains(r5)
            if (r4 != 0) goto L5c
            goto L17
        L5c:
            Aj.f[] r2 = r3.f522e
            int r4 = r2.length
            r5 = 0
            r6 = r5
        L61:
            if (r6 >= r4) goto L74
            r7 = r2[r6]
            java.lang.String r7 = r7.a(r1)
            if (r7 == 0) goto L71
            Aj.g$b r2 = new Aj.g$b
            r2.<init>(r5)
            goto L89
        L71:
            int r6 = r6 + 1
            goto L61
        L74:
            oi.l<Ei.v, java.lang.String> r2 = r3.f521d
            java.lang.Object r2 = r2.invoke(r1)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L84
            Aj.g$b r2 = new Aj.g$b
            r2.<init>(r5)
            goto L89
        L84:
            Aj.g$c r2 = Aj.g.c.f514b
            goto L89
        L87:
            Aj.g$a r2 = Aj.g.a.f513b
        L89:
            boolean r2 = r2.f512a
            r1.f6359y = r2
            return r1
        L8e:
            r1 = 12
            I0(r1)
            throw r0
        L94:
            r1 = 11
            I0(r1)
            throw r0
        L9a:
            r1 = 10
            I0(r1)
            throw r0
        La0:
            r1 = 9
            I0(r1)
            throw r0
    }

    public final void c1(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 == 0) goto L7
            Pi.e$c r1 = Pi.e.c.STABLE_SYNTHESIZED
            goto L11
        L7:
            Pi.e$c r1 = Pi.e.c.STABLE_DECLARED
            goto L11
        La:
            if (r2 == 0) goto Lf
            Pi.e$c r1 = Pi.e.c.NON_STABLE_SYNTHESIZED
            goto L11
        Lf:
            Pi.e$c r1 = Pi.e.c.NON_STABLE_DECLARED
        L11:
            if (r1 == 0) goto L16
            r0.f15495g0 = r1
            return
        L16:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null"
            r0.<init>(r1)
            throw r0
    }

    @Override // Hi.D, Ei.InterfaceC1068a
    public final boolean e0() {
            r0 = this;
            Pi.e$c r0 = r0.f15495g0
            boolean r0 = r0.isSynthesized
            return r0
    }

    @Override // Pi.a
    public final Pi.a u0(p426uj.AbstractC6333z r3, java.util.ArrayList r4, p426uj.AbstractC6333z r5, kotlin.Pair r6) {
            r2 = this;
            java.util.List r0 = r2.g()
            java.util.ArrayList r4 = com.google.android.gms.internal.measurement.C4609h0.d(r4, r0, r2)
            r0 = 0
            if (r3 != 0) goto Ld
            r3 = r0
            goto L13
        Ld:
            Fi.g$a$a r1 = Fi.g.a.f4448a
            Hi.W r3 = p151gj.g.h(r2, r3, r1)
        L13:
            uj.k0 r1 = p426uj.k0.f77061b
            Hi.D$a r2 = r2.R0(r1)
            r2.f6366g = r4
            r2.f6370k = r5
            r2.f6368i = r3
            r3 = 1
            r2.f6374p = r3
            r2.f6373o = r3
            Hi.D r3 = r2.f6381x
            Hi.D r2 = r3.O0(r2)
            Pi.e r2 = (Pi.e) r2
            if (r6 == 0) goto L3b
            java.lang.Object r3 = r6.getFirst()
            Ei.a$a r3 = (Ei.InterfaceC1068a.InterfaceC0042a) r3
            java.lang.Object r4 = r6.getSecond()
            r2.S0(r3, r4)
        L3b:
            if (r2 == 0) goto L3e
            return r2
        L3e:
            r2 = 21
            I0(r2)
            throw r0
    }
}
