package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p426uj.k0 f77061b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.g0 f77062a;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77063a = null;

        static {
                uj.k0$c[] r0 = uj.k0.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                uj.k0.a.f77063a = r0
                uj.k0$c r1 = uj.k0.c.OUT_IN_IN_POSITION     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = uj.k0.a.f77063a     // Catch: java.lang.NoSuchFieldError -> L1d
                uj.k0$c r1 = uj.k0.c.IN_IN_OUT_POSITION     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = uj.k0.a.f77063a     // Catch: java.lang.NoSuchFieldError -> L28
                uj.k0$c r1 = uj.k0.c.NO_CONFLICT     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends java.lang.Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<uj.k0.c> {
        private static final /* synthetic */ uj.k0.c[] $VALUES = null;
        public static final uj.k0.c IN_IN_OUT_POSITION = null;
        public static final uj.k0.c NO_CONFLICT = null;
        public static final uj.k0.c OUT_IN_IN_POSITION = null;

        static {
                uj.k0$c r0 = new uj.k0$c
                java.lang.String r1 = "NO_CONFLICT"
                r2 = 0
                r0.<init>(r1, r2)
                uj.k0.c.NO_CONFLICT = r0
                uj.k0$c r1 = new uj.k0$c
                java.lang.String r2 = "IN_IN_OUT_POSITION"
                r3 = 1
                r1.<init>(r2, r3)
                uj.k0.c.IN_IN_OUT_POSITION = r1
                uj.k0$c r2 = new uj.k0$c
                java.lang.String r3 = "OUT_IN_IN_POSITION"
                r4 = 2
                r2.<init>(r3, r4)
                uj.k0.c.OUT_IN_IN_POSITION = r2
                uj.k0$c[] r0 = new uj.k0.c[]{r0, r1, r2}
                uj.k0.c.$VALUES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static uj.k0.c valueOf(java.lang.String r1) {
                java.lang.Class<uj.k0$c> r0 = uj.k0.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                uj.k0$c r1 = (uj.k0.c) r1
                return r1
        }

        public static uj.k0.c[] values() {
                uj.k0$c[] r0 = uj.k0.c.$VALUES
                java.lang.Object r0 = r0.clone()
                uj.k0$c[] r0 = (uj.k0.c[]) r0
                return r0
        }
    }

    static {
            uj.g0$a r0 = p426uj.g0.f77052a
            uj.k0 r0 = e(r0)
            p426uj.k0.f77061b = r0
            return
    }

    public k0(p426uj.g0 r1) {
            r0 = this;
            if (r1 == 0) goto L8
            r0.<init>()
            r0.f77062a = r1
            return
        L8:
            r0 = 7
            a(r0)
            r0 = 0
            throw r0
    }

    public static /* synthetic */ void a(int r13) {
            r0 = 37
            r1 = 34
            r2 = 8
            r3 = 1
            r4 = 2
            if (r13 == r3) goto L21
            if (r13 == r4) goto L21
            if (r13 == r2) goto L21
            if (r13 == r1) goto L21
            if (r13 == r0) goto L21
            switch(r13) {
                case 11: goto L21;
                case 12: goto L21;
                case 13: goto L21;
                default: goto L15;
            }
        L15:
            switch(r13) {
                case 19: goto L21;
                case 20: goto L21;
                case 21: goto L21;
                case 22: goto L21;
                case 23: goto L21;
                case 24: goto L21;
                case 25: goto L21;
                default: goto L18;
            }
        L18:
            switch(r13) {
                case 29: goto L21;
                case 30: goto L21;
                case 31: goto L21;
                case 32: goto L21;
                default: goto L1b;
            }
        L1b:
            switch(r13) {
                case 40: goto L21;
                case 41: goto L21;
                case 42: goto L21;
                default: goto L1e;
            }
        L1e:
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L23
        L21:
            java.lang.String r5 = "@NotNull method %s.%s must not return null"
        L23:
            if (r13 == r3) goto L3b
            if (r13 == r4) goto L3b
            if (r13 == r2) goto L3b
            if (r13 == r1) goto L3b
            if (r13 == r0) goto L3b
            switch(r13) {
                case 11: goto L3b;
                case 12: goto L3b;
                case 13: goto L3b;
                default: goto L30;
            }
        L30:
            switch(r13) {
                case 19: goto L3b;
                case 20: goto L3b;
                case 21: goto L3b;
                case 22: goto L3b;
                case 23: goto L3b;
                case 24: goto L3b;
                case 25: goto L3b;
                default: goto L33;
            }
        L33:
            switch(r13) {
                case 29: goto L3b;
                case 30: goto L3b;
                case 31: goto L3b;
                case 32: goto L3b;
                default: goto L36;
            }
        L36:
            switch(r13) {
                case 40: goto L3b;
                case 41: goto L3b;
                case 42: goto L3b;
                default: goto L39;
            }
        L39:
            r6 = 3
            goto L3c
        L3b:
            r6 = r4
        L3c:
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r7 = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor"
            r8 = 0
            switch(r13) {
                case 1: goto L8a;
                case 2: goto L8a;
                case 3: goto L85;
                case 4: goto L80;
                case 5: goto L7b;
                case 6: goto L76;
                case 7: goto L44;
                case 8: goto L8a;
                case 9: goto L71;
                case 10: goto L6c;
                case 11: goto L8a;
                case 12: goto L8a;
                case 13: goto L8a;
                case 14: goto L71;
                case 15: goto L6c;
                case 16: goto L67;
                case 17: goto L67;
                case 18: goto L62;
                case 19: goto L8a;
                case 20: goto L8a;
                case 21: goto L8a;
                case 22: goto L8a;
                case 23: goto L8a;
                case 24: goto L8a;
                case 25: goto L8a;
                case 26: goto L5d;
                case 27: goto L58;
                case 28: goto L62;
                case 29: goto L8a;
                case 30: goto L8a;
                case 31: goto L8a;
                case 32: goto L8a;
                case 33: goto L53;
                case 34: goto L8a;
                case 35: goto L4e;
                case 36: goto L67;
                case 37: goto L8a;
                case 38: goto L4e;
                case 39: goto L49;
                case 40: goto L8a;
                case 41: goto L8a;
                case 42: goto L8a;
                default: goto L44;
            }
        L44:
            java.lang.String r9 = "substitution"
            r6[r8] = r9
            goto L8c
        L49:
            java.lang.String r9 = "projectionKind"
            r6[r8] = r9
            goto L8c
        L4e:
            java.lang.String r9 = "typeParameterVariance"
            r6[r8] = r9
            goto L8c
        L53:
            java.lang.String r9 = "annotations"
            r6[r8] = r9
            goto L8c
        L58:
            java.lang.String r9 = "substituted"
            r6[r8] = r9
            goto L8c
        L5d:
            java.lang.String r9 = "originalType"
            r6[r8] = r9
            goto L8c
        L62:
            java.lang.String r9 = "originalProjection"
            r6[r8] = r9
            goto L8c
        L67:
            java.lang.String r9 = "typeProjection"
            r6[r8] = r9
            goto L8c
        L6c:
            java.lang.String r9 = "howThisTypeIsUsed"
            r6[r8] = r9
            goto L8c
        L71:
            java.lang.String r9 = "type"
            r6[r8] = r9
            goto L8c
        L76:
            java.lang.String r9 = "context"
            r6[r8] = r9
            goto L8c
        L7b:
            java.lang.String r9 = "substitutionContext"
            r6[r8] = r9
            goto L8c
        L80:
            java.lang.String r9 = "second"
            r6[r8] = r9
            goto L8c
        L85:
            java.lang.String r9 = "first"
            r6[r8] = r9
            goto L8c
        L8a:
            r6[r8] = r7
        L8c:
            java.lang.String r8 = "safeSubstitute"
            java.lang.String r9 = "unsafeSubstitute"
            java.lang.String r10 = "projectedTypeForConflictedTypeWithUnsafeVariance"
            java.lang.String r11 = "filterOutUnsafeVariance"
            java.lang.String r12 = "combine"
            if (r13 == r3) goto Lc8
            if (r13 == r4) goto Lc3
            if (r13 == r2) goto Lbe
            if (r13 == r1) goto Lbb
            if (r13 == r0) goto Lb8
            switch(r13) {
                case 11: goto Lb5;
                case 12: goto Lb5;
                case 13: goto Lb5;
                default: goto La3;
            }
        La3:
            switch(r13) {
                case 19: goto Lb2;
                case 20: goto Lb2;
                case 21: goto Lb2;
                case 22: goto Lb2;
                case 23: goto Lb2;
                case 24: goto Lb2;
                case 25: goto Lb2;
                default: goto La6;
            }
        La6:
            switch(r13) {
                case 29: goto Laf;
                case 30: goto Laf;
                case 31: goto Laf;
                case 32: goto Laf;
                default: goto La9;
            }
        La9:
            switch(r13) {
                case 40: goto Lb8;
                case 41: goto Lb8;
                case 42: goto Lb8;
                default: goto Lac;
            }
        Lac:
            r6[r3] = r7
            goto Lcc
        Laf:
            r6[r3] = r10
            goto Lcc
        Lb2:
            r6[r3] = r9
            goto Lcc
        Lb5:
            r6[r3] = r8
            goto Lcc
        Lb8:
            r6[r3] = r12
            goto Lcc
        Lbb:
            r6[r3] = r11
            goto Lcc
        Lbe:
            java.lang.String r7 = "getSubstitution"
            r6[r3] = r7
            goto Lcc
        Lc3:
            java.lang.String r7 = "replaceWithContravariantApproximatingSubstitution"
            r6[r3] = r7
            goto Lcc
        Lc8:
            java.lang.String r7 = "replaceWithNonApproximatingSubstitution"
            r6[r3] = r7
        Lcc:
            switch(r13) {
                case 1: goto Lf6;
                case 2: goto Lf6;
                case 3: goto Lf2;
                case 4: goto Lf2;
                case 5: goto Lcf;
                case 6: goto Lcf;
                case 7: goto Led;
                case 8: goto Lf6;
                case 9: goto Lea;
                case 10: goto Lea;
                case 11: goto Lf6;
                case 12: goto Lf6;
                case 13: goto Lf6;
                case 14: goto Le5;
                case 15: goto Le5;
                case 16: goto Le5;
                case 17: goto Le0;
                case 18: goto Ldd;
                case 19: goto Lf6;
                case 20: goto Lf6;
                case 21: goto Lf6;
                case 22: goto Lf6;
                case 23: goto Lf6;
                case 24: goto Lf6;
                case 25: goto Lf6;
                case 26: goto Lda;
                case 27: goto Lda;
                case 28: goto Lda;
                case 29: goto Lf6;
                case 30: goto Lf6;
                case 31: goto Lf6;
                case 32: goto Lf6;
                case 33: goto Ld7;
                case 34: goto Lf6;
                case 35: goto Ld4;
                case 36: goto Ld4;
                case 37: goto Lf6;
                case 38: goto Ld4;
                case 39: goto Ld4;
                case 40: goto Lf6;
                case 41: goto Lf6;
                case 42: goto Lf6;
                default: goto Lcf;
            }
        Lcf:
            java.lang.String r7 = "create"
            r6[r4] = r7
            goto Lf6
        Ld4:
            r6[r4] = r12
            goto Lf6
        Ld7:
            r6[r4] = r11
            goto Lf6
        Lda:
            r6[r4] = r10
            goto Lf6
        Ldd:
            r6[r4] = r9
            goto Lf6
        Le0:
            java.lang.String r7 = "substituteWithoutApproximation"
            r6[r4] = r7
            goto Lf6
        Le5:
            java.lang.String r7 = "substitute"
            r6[r4] = r7
            goto Lf6
        Lea:
            r6[r4] = r8
            goto Lf6
        Led:
            java.lang.String r7 = "<init>"
            r6[r4] = r7
            goto Lf6
        Lf2:
            java.lang.String r7 = "createChainedSubstitutor"
            r6[r4] = r7
        Lf6:
            java.lang.String r5 = java.lang.String.format(r5, r6)
            if (r13 == r3) goto L116
            if (r13 == r4) goto L116
            if (r13 == r2) goto L116
            if (r13 == r1) goto L116
            if (r13 == r0) goto L116
            switch(r13) {
                case 11: goto L116;
                case 12: goto L116;
                case 13: goto L116;
                default: goto L107;
            }
        L107:
            switch(r13) {
                case 19: goto L116;
                case 20: goto L116;
                case 21: goto L116;
                case 22: goto L116;
                case 23: goto L116;
                case 24: goto L116;
                case 25: goto L116;
                default: goto L10a;
            }
        L10a:
            switch(r13) {
                case 29: goto L116;
                case 30: goto L116;
                case 31: goto L116;
                case 32: goto L116;
                default: goto L10d;
            }
        L10d:
            switch(r13) {
                case 40: goto L116;
                case 41: goto L116;
                case 42: goto L116;
                default: goto L110;
            }
        L110:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            r13.<init>(r5)
            goto L11b
        L116:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r5)
        L11b:
            throw r13
    }

    public static p426uj.p0 b(p426uj.p0 r3, p426uj.p0 r4) {
            r0 = 0
            if (r3 == 0) goto L4f
            if (r4 == 0) goto L49
            uj.p0 r1 = p426uj.p0.INVARIANT
            if (r3 != r1) goto L12
            if (r4 == 0) goto Lc
            return r4
        Lc:
            r3 = 40
            a(r3)
            throw r0
        L12:
            if (r4 != r1) goto L1d
            if (r3 == 0) goto L17
            return r3
        L17:
            r3 = 41
            a(r3)
            throw r0
        L1d:
            if (r3 != r4) goto L28
            if (r4 == 0) goto L22
            return r4
        L22:
            r3 = 42
            a(r3)
            throw r0
        L28:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Variance conflict: type parameter variance '"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = "' and projection kind '"
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = "' cannot be combined"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L49:
            r3 = 39
            a(r3)
            throw r0
        L4f:
            r3 = 38
            a(r3)
            throw r0
    }

    public static uj.k0.c c(p426uj.p0 r2, p426uj.p0 r3) {
            uj.p0 r0 = p426uj.p0.IN_VARIANCE
            if (r2 != r0) goto Lb
            uj.p0 r1 = p426uj.p0.OUT_VARIANCE
            if (r3 != r1) goto Lb
            uj.k0$c r2 = uj.k0.c.OUT_IN_IN_POSITION
            return r2
        Lb:
            uj.p0 r1 = p426uj.p0.OUT_VARIANCE
            if (r2 != r1) goto L14
            if (r3 != r0) goto L14
            uj.k0$c r2 = uj.k0.c.IN_IN_OUT_POSITION
            return r2
        L14:
            uj.k0$c r2 = uj.k0.c.NO_CONFLICT
            return r2
    }

    public static p426uj.k0 d(p426uj.AbstractC6333z r2) {
            if (r2 == 0) goto L15
            uj.Y r0 = r2.n0()
            java.util.List r2 = r2.y()
            uj.a0$a r1 = p426uj.a0.f77035b
            uj.g0 r2 = r1.a(r0, r2)
            uj.k0 r2 = e(r2)
            return r2
        L15:
            r2 = 6
            a(r2)
            r2 = 0
            throw r2
    }

    public static p426uj.k0 e(p426uj.g0 r1) {
            if (r1 == 0) goto L8
            uj.k0 r0 = new uj.k0
            r0.<init>(r1)
            return r0
        L8:
            r1 = 0
            a(r1)
            r1 = 0
            throw r1
    }

    public static p426uj.k0 f(p426uj.g0 r1, p426uj.g0 r2) {
            r0 = 0
            if (r1 == 0) goto L26
            if (r2 == 0) goto L21
            int r0 = p426uj.C6325q.f77073d
            boolean r0 = r1.e()
            if (r0 == 0) goto Lf
            r1 = r2
            goto L1c
        Lf:
            boolean r0 = r2.e()
            if (r0 == 0) goto L16
            goto L1c
        L16:
            uj.q r0 = new uj.q
            r0.<init>(r1, r2)
            r1 = r0
        L1c:
            uj.k0 r1 = e(r1)
            return r1
        L21:
            r1 = 4
            a(r1)
            throw r0
        L26:
            r1 = 3
            a(r1)
            throw r0
    }

    public static java.lang.String i(java.lang.Object r2) {
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L5
            return r2
        L5:
            r2 = move-exception
            boolean r0 = N5.b0.h(r2)
            if (r0 != 0) goto L20
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[Exception while computing toString(): "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L20:
            java.lang.RuntimeException r2 = (java.lang.RuntimeException) r2
            throw r2
    }

    public final p426uj.g0 g() {
            r0 = this;
            uj.g0 r0 = r0.f77062a
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 8
            a(r0)
            r0 = 0
            throw r0
    }

    public final p426uj.AbstractC6333z h(p426uj.AbstractC6333z r3, p426uj.p0 r4) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L3b
            if (r4 == 0) goto L35
            uj.g0 r1 = r2.f77062a
            boolean r1 = r1.e()
            if (r1 == 0) goto Le
            return r3
        Le:
            uj.f0 r1 = new uj.f0     // Catch: uj.k0.b -> L25
            r1.<init>(r3, r4)     // Catch: uj.k0.b -> L25
            r3 = 0
            uj.d0 r2 = r2.k(r1, r0, r3)     // Catch: uj.k0.b -> L25
            uj.z r2 = r2.getType()     // Catch: uj.k0.b -> L25
            if (r2 == 0) goto L1f
            return r2
        L1f:
            r2 = 12
            a(r2)
            throw r0
        L25:
            r2 = move-exception
            wj.k r3 = wj.k.UNABLE_TO_SUBSTITUTE_TYPE
            java.lang.String r2 = r2.getMessage()
            java.lang.String[] r2 = new java.lang.String[]{r2}
            wj.i r2 = wj.l.c(r3, r2)
            return r2
        L35:
            r2 = 10
            a(r2)
            throw r0
        L3b:
            r2 = 9
            a(r2)
            throw r0
    }

    public final p426uj.AbstractC6333z j(p426uj.AbstractC6333z r5, p426uj.p0 r6) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L9f
            if (r6 == 0) goto L99
            uj.f0 r1 = new uj.f0
            uj.g0 r2 = r4.g()
            uj.z r5 = r2.f(r5, r6)
            r1.<init>(r5, r6)
            uj.g0 r5 = r4.f77062a
            boolean r6 = r5.e()
            r2 = 0
            if (r6 == 0) goto L1c
            goto L22
        L1c:
            uj.d0 r1 = r4.k(r1, r0, r2)     // Catch: uj.k0.b -> L21
            goto L22
        L21:
            r1 = r0
        L22:
            boolean r4 = r5.a()
            if (r4 != 0) goto L2f
            boolean r4 = r5.b()
            if (r4 != 0) goto L2f
            goto L91
        L2f:
            boolean r4 = r5.b()
            if (r1 != 0) goto L37
        L35:
            r1 = r0
            goto L91
        L37:
            boolean r5 = r1.b()
            if (r5 == 0) goto L3e
            goto L91
        L3e:
            uj.z r5 = r1.getType()
            java.lang.String r6 = "getType(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            zj.b r6 = p524zj.b.f87583a
            boolean r6 = p426uj.m0.c(r5, r6, r0)
            if (r6 != 0) goto L50
            goto L91
        L50:
            uj.p0 r6 = r1.c()
            java.lang.String r3 = "getProjectionKind(...)"
            kotlin.jvm.internal.l.f(r6, r3)
            uj.p0 r3 = p426uj.p0.OUT_VARIANCE
            if (r6 != r3) goto L6b
            zj.a r4 = p524zj.c.a(r5)
            uj.f0 r1 = new uj.f0
            T r4 = r4.f87582b
            uj.z r4 = (p426uj.AbstractC6333z) r4
            r1.<init>(r4, r6)
            goto L91
        L6b:
            if (r4 == 0) goto L7b
            zj.a r4 = p524zj.c.a(r5)
            T r4 = r4.f87581a
            uj.z r4 = (p426uj.AbstractC6333z) r4
            uj.f0 r1 = new uj.f0
            r1.<init>(r4, r6)
            goto L91
        L7b:
            zj.d r4 = new zj.d
            r4.<init>()
            uj.k0 r4 = e(r4)
            uj.g0 r5 = r4.f77062a
            boolean r5 = r5.e()
            if (r5 == 0) goto L8d
            goto L91
        L8d:
            uj.d0 r1 = r4.k(r1, r0, r2)     // Catch: uj.k0.b -> L35
        L91:
            if (r1 != 0) goto L94
            return r0
        L94:
            uj.z r4 = r1.getType()
            return r4
        L99:
            r4 = 15
            a(r4)
            throw r0
        L9f:
            r4 = 14
            a(r4)
            throw r0
    }

    public final p426uj.d0 k(p426uj.d0 r19, Ei.g0 r20, int r21) throws uj.k0.b {
            r18 = this;
            r0 = r18
            r1 = r20
            r2 = r21
            r3 = 2
            r4 = 0
            r5 = 1
            r6 = 0
            if (r19 == 0) goto L31c
            r7 = 100
            uj.g0 r8 = r0.f77062a
            if (r2 > r7) goto L2f8
            boolean r7 = r19.b()
            if (r7 == 0) goto L1a
            goto L2f7
        L1a:
            uj.z r7 = r19.getType()
            boolean r9 = r7 instanceof p426uj.n0
            if (r9 == 0) goto L5f
            uj.n0 r7 = (p426uj.n0) r7
            uj.o0 r3 = r7.getOrigin()
            uj.z r4 = r7.t()
            uj.f0 r6 = new uj.f0
            uj.p0 r7 = r19.c()
            r6.<init>(r3, r7)
            int r2 = r2 + r5
            uj.d0 r1 = r0.k(r6, r1, r2)
            boolean r2 = r1.b()
            if (r2 == 0) goto L41
            return r1
        L41:
            uj.p0 r2 = r19.c()
            uj.z r0 = r0.j(r4, r2)
            uj.z r2 = r1.getType()
            uj.o0 r2 = r2.K0()
            uj.o0 r0 = P0.o.p(r2, r0)
            uj.f0 r2 = new uj.f0
            uj.p0 r1 = r1.c()
            r2.<init>(r0, r1)
            return r2
        L5f:
            boolean r9 = p426uj.C6326s.a(r7)
            if (r9 != 0) goto L2f7
            uj.o0 r9 = r7.K0()
            boolean r9 = r9 instanceof Si.i
            if (r9 == 0) goto L6f
            goto L2f7
        L6f:
            uj.d0 r9 = r8.d(r7)
            if (r9 == 0) goto Lc4
            Fi.g r10 = r7.getAnnotations()
            dj.c r11 = Bi.s.a.f1545y
            boolean r10 = r10.c0(r11)
            if (r10 != 0) goto L82
            goto Lc5
        L82:
            uj.z r10 = r9.getType()
            uj.Y r10 = r10.n0()
            boolean r11 = r10 instanceof vj.m
            if (r11 != 0) goto L8f
            goto Lc5
        L8f:
            vj.m r10 = (vj.m) r10
            uj.d0 r10 = r10.f77917a
            uj.p0 r11 = r10.c()
            uj.p0 r12 = r19.c()
            uj.k0$c r12 = c(r12, r11)
            uj.k0$c r13 = uj.k0.c.OUT_IN_IN_POSITION
            if (r12 != r13) goto Lad
            uj.f0 r9 = new uj.f0
            uj.z r10 = r10.getType()
            r9.<init>(r10)
            goto Lc5
        Lad:
            if (r1 != 0) goto Lb0
            goto Lc5
        Lb0:
            uj.p0 r12 = r1.B()
            uj.k0$c r11 = c(r12, r11)
            if (r11 != r13) goto Lc5
            uj.f0 r9 = new uj.f0
            uj.z r10 = r10.getType()
            r9.<init>(r10)
            goto Lc5
        Lc4:
            r9 = r6
        Lc5:
            uj.p0 r10 = r19.c()
            if (r9 != 0) goto L130
            boolean r11 = L0.a.n(r7)
            if (r11 == 0) goto L130
            uj.o0 r11 = r7.K0()
            boolean r12 = r11 instanceof p426uj.InterfaceC6320l
            if (r12 == 0) goto Ldc
            uj.l r11 = (p426uj.InterfaceC6320l) r11
            goto Ldd
        Ldc:
            r11 = r6
        Ldd:
            if (r11 == 0) goto Le4
            boolean r11 = r11.u()
            goto Le5
        Le4:
            r11 = r4
        Le5:
            if (r11 != 0) goto L130
            uj.o0 r3 = r7.K0()
            uj.t r3 = (p426uj.AbstractC6327t) r3
            uj.f0 r4 = new uj.f0
            uj.H r6 = r3.f77077b
            r4.<init>(r6, r10)
            int r2 = r2 + r5
            uj.d0 r4 = r0.k(r4, r1, r2)
            uj.f0 r5 = new uj.f0
            uj.H r3 = r3.f77078c
            r5.<init>(r3, r10)
            uj.d0 r0 = r0.k(r5, r1, r2)
            uj.p0 r1 = r4.c()
            uj.z r2 = r4.getType()
            if (r2 != r6) goto L116
            uj.z r2 = r0.getType()
            if (r2 != r3) goto L116
            goto L2f7
        L116:
            uj.z r2 = r4.getType()
            uj.H r2 = p426uj.i0.a(r2)
            uj.z r0 = r0.getType()
            uj.H r0 = p426uj.i0.a(r0)
            uj.o0 r0 = p426uj.C.a(r2, r0)
            uj.f0 r2 = new uj.f0
            r2.<init>(r0, r1)
            return r2
        L130:
            boolean r1 = Bi.m.F(r7)
            if (r1 != 0) goto L2f7
            boolean r1 = p133g1.c.l(r7)
            if (r1 == 0) goto L13e
            goto L2f7
        L13e:
            if (r9 == 0) goto L201
            uj.p0 r0 = r9.c()
            uj.k0$c r0 = c(r10, r0)
            uj.Y r1 = r7.n0()
            boolean r1 = r1 instanceof p170hj.b
            if (r1 != 0) goto L179
            int[] r1 = uj.k0.a.f77063a
            int r2 = r0.ordinal()
            r1 = r1[r2]
            if (r1 == r5) goto L171
            if (r1 == r3) goto L15d
            goto L179
        L15d:
            uj.f0 r0 = new uj.f0
            uj.p0 r1 = p426uj.p0.OUT_VARIANCE
            uj.Y r2 = r7.n0()
            Bi.m r2 = r2.j()
            uj.H r2 = r2.p()
            r0.<init>(r2, r1)
            return r0
        L171:
            uj.k0$b r0 = new uj.k0$b
            java.lang.String r1 = "Out-projection in in-position"
            r0.<init>(r1)
            throw r0
        L179:
            uj.o0 r1 = r7.K0()
            boolean r2 = r1 instanceof p426uj.InterfaceC6320l
            if (r2 == 0) goto L184
            uj.l r1 = (p426uj.InterfaceC6320l) r1
            goto L185
        L184:
            r1 = r6
        L185:
            if (r1 == 0) goto L18e
            boolean r2 = r1.u()
            if (r2 == 0) goto L18e
            goto L18f
        L18e:
            r1 = r6
        L18f:
            boolean r2 = r9.b()
            if (r2 == 0) goto L196
            return r9
        L196:
            if (r1 == 0) goto L1a1
            uj.z r2 = r9.getType()
            uj.o0 r1 = r1.o(r2)
            goto L1ad
        L1a1:
            uj.z r1 = r9.getType()
            boolean r2 = r7.I0()
            uj.z r1 = p426uj.m0.h(r1, r2)
        L1ad:
            Fi.g r2 = r7.getAnnotations()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L1ef
            Fi.g r2 = r7.getAnnotations()
            Fi.g r2 = r8.c(r2)
            if (r2 == 0) goto L1e9
            dj.c r6 = Bi.s.a.f1545y
            boolean r6 = r2.c0(r6)
            if (r6 != 0) goto L1ca
            goto L1d5
        L1ca:
            Fi.o r6 = new Fi.o
            uj.j0 r7 = new uj.j0
            r7.<init>()
            r6.<init>(r2, r7)
            r2 = r6
        L1d5:
            Fi.n r6 = new Fi.n
            Fi.g r7 = r1.getAnnotations()
            Fi.g[] r3 = new Fi.g[r3]
            r3[r4] = r7
            r3[r5] = r2
            r6.<init>(r3)
            uj.z r1 = D1.c.u(r1, r6)
            goto L1ef
        L1e9:
            r0 = 33
            a(r0)
            throw r6
        L1ef:
            uj.k0$c r2 = uj.k0.c.NO_CONFLICT
            if (r0 != r2) goto L1fb
            uj.p0 r0 = r9.c()
            uj.p0 r10 = b(r10, r0)
        L1fb:
            uj.f0 r0 = new uj.f0
            r0.<init>(r1, r10)
            return r0
        L201:
            uj.z r1 = r19.getType()
            uj.p0 r7 = r19.c()
            uj.Y r9 = r1.n0()
            Ei.h r9 = r9.d()
            boolean r9 = r9 instanceof Ei.g0
            if (r9 == 0) goto L217
            goto L2f7
        L217:
            uj.o0 r9 = r1.K0()
            boolean r10 = r9 instanceof p426uj.C6309a
            if (r10 == 0) goto L222
            uj.a r9 = (p426uj.C6309a) r9
            goto L223
        L222:
            r9 = r6
        L223:
            if (r9 == 0) goto L228
            uj.H r9 = r9.f77034c
            goto L229
        L228:
            r9 = r6
        L229:
            if (r9 == 0) goto L24f
            boolean r6 = r8 instanceof p426uj.C6330w
            if (r6 == 0) goto L248
            boolean r6 = r8.b()
            if (r6 != 0) goto L236
            goto L248
        L236:
            uj.k0 r6 = new uj.k0
            uj.w r10 = new uj.w
            r11 = r8
            uj.w r11 = (p426uj.C6330w) r11
            uj.d0[] r12 = r11.f77082c
            Ei.g0[] r11 = r11.f77081b
            r10.<init>(r11, r12, r4)
            r6.<init>(r10)
            goto L249
        L248:
            r6 = r0
        L249:
            uj.p0 r10 = p426uj.p0.INVARIANT
            uj.z r6 = r6.j(r9, r10)
        L24f:
            uj.Y r9 = r1.n0()
            java.util.List r9 = r9.getParameters()
            java.util.List r10 = r1.y()
            java.util.ArrayList r11 = new java.util.ArrayList
            int r12 = r9.size()
            r11.<init>(r12)
            r12 = r4
        L265:
            int r13 = r9.size()
            if (r4 >= r13) goto L2c6
            java.lang.Object r13 = r9.get(r4)
            Ei.g0 r13 = (Ei.g0) r13
            java.lang.Object r14 = r10.get(r4)
            uj.d0 r14 = (p426uj.d0) r14
            int r15 = r2 + 1
            uj.d0 r15 = r0.k(r14, r13, r15)
            int[] r16 = uj.k0.a.f77063a
            uj.p0 r3 = r13.B()
            uj.p0 r5 = r15.c()
            uj.k0$c r3 = c(r3, r5)
            int r3 = r3.ordinal()
            r3 = r16[r3]
            r5 = 1
            if (r3 == r5) goto L2b4
            r5 = 2
            if (r3 == r5) goto L2b4
            r5 = 3
            if (r3 == r5) goto L29b
            goto L2b8
        L29b:
            uj.p0 r3 = r13.B()
            uj.p0 r5 = p426uj.p0.INVARIANT
            if (r3 == r5) goto L2b8
            boolean r3 = r15.b()
            if (r3 != 0) goto L2b8
            uj.f0 r3 = new uj.f0
            uj.z r13 = r15.getType()
            r3.<init>(r13, r5)
            r15 = r3
            goto L2b8
        L2b4:
            uj.O r15 = p426uj.m0.j(r13)
        L2b8:
            if (r15 == r14) goto L2bb
            r12 = 1
        L2bb:
            r11.add(r15)
            r17 = 1
            int r4 = r4 + 1
            r5 = r17
            r3 = 2
            goto L265
        L2c6:
            if (r12 != 0) goto L2c9
            goto L2ca
        L2c9:
            r10 = r11
        L2ca:
            Fi.g r0 = r1.getAnnotations()
            Fi.g r0 = r8.c(r0)
            java.lang.String r2 = "newArguments"
            kotlin.jvm.internal.l.g(r10, r2)
            java.lang.String r2 = "newAnnotations"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = 4
            uj.z r0 = p426uj.i0.c(r1, r10, r0, r2)
            boolean r1 = r0 instanceof p426uj.H
            if (r1 == 0) goto L2f1
            boolean r1 = r6 instanceof p426uj.H
            if (r1 == 0) goto L2f1
            uj.H r0 = (p426uj.H) r0
            uj.H r6 = (p426uj.H) r6
            uj.H r0 = p426uj.L.c(r0, r6)
        L2f1:
            uj.f0 r1 = new uj.f0
            r1.<init>(r0, r7)
            return r1
        L2f7:
            return r19
        L2f8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Recursion too deep. Most likely infinite loop while substituting "
            r1.<init>(r2)
            java.lang.String r2 = i(r19)
            r1.append(r2)
            java.lang.String r2 = "; substitution: "
            r1.append(r2)
            java.lang.String r2 = i(r8)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L31c:
            r0 = 18
            a(r0)
            throw r6
    }
}
