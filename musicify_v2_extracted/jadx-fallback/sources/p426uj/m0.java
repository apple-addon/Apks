package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wj.i f77065a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wj.i f77066b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final uj.m0.a f77067c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final uj.m0.a f77068d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p426uj.AbstractC6323o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f77069b;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f77069b = r1
                return
        }

        public static /* synthetic */ void T0(int r9) {
                r0 = 4
                r1 = 1
                if (r9 == r1) goto L9
                if (r9 == r0) goto L9
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto Lb
            L9:
                java.lang.String r2 = "@NotNull method %s.%s must not return null"
            Lb:
                r3 = 3
                r4 = 2
                if (r9 == r1) goto L13
                if (r9 == r0) goto L13
                r5 = r3
                goto L14
            L13:
                r5 = r4
            L14:
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType"
                r7 = 0
                if (r9 == r1) goto L30
                if (r9 == r4) goto L2b
                if (r9 == r3) goto L26
                if (r9 == r0) goto L30
                java.lang.String r8 = "newAttributes"
                r5[r7] = r8
                goto L32
            L26:
                java.lang.String r8 = "kotlinTypeRefiner"
                r5[r7] = r8
                goto L32
            L2b:
                java.lang.String r8 = "delegate"
                r5[r7] = r8
                goto L32
            L30:
                r5[r7] = r6
            L32:
                java.lang.String r7 = "refine"
                if (r9 == r1) goto L3e
                if (r9 == r0) goto L3b
                r5[r1] = r6
                goto L42
            L3b:
                r5[r1] = r7
                goto L42
            L3e:
                java.lang.String r6 = "toString"
                r5[r1] = r6
            L42:
                if (r9 == r1) goto L56
                if (r9 == r4) goto L52
                if (r9 == r3) goto L4f
                if (r9 == r0) goto L56
                java.lang.String r3 = "replaceAttributes"
                r5[r4] = r3
                goto L56
            L4f:
                r5[r4] = r7
                goto L56
            L52:
                java.lang.String r3 = "replaceDelegate"
                r5[r4] = r3
            L56:
                java.lang.String r2 = java.lang.String.format(r2, r5)
                if (r9 == r1) goto L64
                if (r9 == r0) goto L64
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                r9.<init>(r2)
                goto L69
            L64:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>(r2)
            L69:
                throw r9
        }

        @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
        public final p426uj.AbstractC6333z J0(vj.g r1) {
                r0 = this;
                if (r1 == 0) goto L3
                return r0
            L3:
                r0 = 3
                T0(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.H, p426uj.o0
        public final /* bridge */ /* synthetic */ p426uj.o0 L0(boolean r1) {
                r0 = this;
                r0.O0(r1)
                r0 = 0
                throw r0
        }

        @Override // p426uj.AbstractC6323o, p426uj.o0
        public final p426uj.o0 M0(vj.g r1) {
                r0 = this;
                if (r1 == 0) goto L3
                return r0
            L3:
                r0 = 3
                T0(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.H, p426uj.o0
        public final /* bridge */ /* synthetic */ p426uj.o0 N0(p426uj.W r1) {
                r0 = this;
                r0.P0(r1)
                r0 = 0
                throw r0
        }

        @Override // p426uj.H
        public final p426uj.H O0(boolean r1) {
                r0 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.f77069b
                r1.<init>(r0)
                throw r1
        }

        @Override // p426uj.H
        public final p426uj.H P0(p426uj.W r1) {
                r0 = this;
                if (r1 != 0) goto L8
                r0 = 0
                T0(r0)
                r0 = 0
                throw r0
            L8:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.f77069b
                r1.<init>(r0)
                throw r1
        }

        @Override // p426uj.AbstractC6323o
        public final p426uj.H Q0() {
                r1 = this;
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = r1.f77069b
                r0.<init>(r1)
                throw r0
        }

        @Override // p426uj.AbstractC6323o
        public final p426uj.H R0(vj.g r1) {
                r0 = this;
                if (r1 == 0) goto L3
                return r0
            L3:
                r0 = 3
                T0(r0)
                r0 = 0
                throw r0
        }

        @Override // p426uj.AbstractC6323o
        public final p426uj.AbstractC6323o S0(p426uj.H r1) {
                r0 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.f77069b
                r1.<init>(r0)
                throw r1
        }

        @Override // p426uj.H
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.f77069b
                if (r0 == 0) goto L5
                return r0
            L5:
                r0 = 1
                T0(r0)
                r0 = 0
                throw r0
        }
    }

    static {
            wj.k r0 = wj.k.DONT_CARE
            r1 = 0
            java.lang.String[] r2 = new java.lang.String[r1]
            wj.i r0 = wj.l.c(r0, r2)
            p426uj.m0.f77065a = r0
            wj.k r0 = wj.k.UNINFERRED_LAMBDA_PARAMETER_TYPE
            java.lang.String[] r1 = new java.lang.String[r1]
            wj.i r0 = wj.l.c(r0, r1)
            p426uj.m0.f77066b = r0
            uj.m0$a r0 = new uj.m0$a
            java.lang.String r1 = "NO_EXPECTED_TYPE"
            r0.<init>(r1)
            p426uj.m0.f77067c = r0
            uj.m0$a r0 = new uj.m0$a
            java.lang.String r1 = "UNIT_EXPECTED_TYPE"
            r0.<init>(r1)
            p426uj.m0.f77068d = r0
            return
    }

    public static /* synthetic */ void a(int r27) {
            r0 = r27
            r1 = 7
            r2 = 6
            r3 = 53
            r4 = 48
            r5 = 35
            r6 = 26
            r7 = 19
            r8 = 17
            r9 = 15
            r10 = 11
            r11 = 9
            r12 = 4
            if (r0 == r12) goto L35
            if (r0 == r11) goto L35
            if (r0 == r10) goto L35
            if (r0 == r9) goto L35
            if (r0 == r8) goto L35
            if (r0 == r7) goto L35
            if (r0 == r6) goto L35
            if (r0 == r5) goto L35
            if (r0 == r4) goto L35
            if (r0 == r3) goto L35
            if (r0 == r2) goto L35
            if (r0 == r1) goto L35
            switch(r0) {
                case 56: goto L35;
                case 57: goto L35;
                case 58: goto L35;
                case 59: goto L35;
                default: goto L32;
            }
        L32:
            java.lang.String r13 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L37
        L35:
            java.lang.String r13 = "@NotNull method %s.%s must not return null"
        L37:
            r14 = 2
            if (r0 == r12) goto L55
            if (r0 == r11) goto L55
            if (r0 == r10) goto L55
            if (r0 == r9) goto L55
            if (r0 == r8) goto L55
            if (r0 == r7) goto L55
            if (r0 == r6) goto L55
            if (r0 == r5) goto L55
            if (r0 == r4) goto L55
            if (r0 == r3) goto L55
            if (r0 == r2) goto L55
            if (r0 == r1) goto L55
            switch(r0) {
                case 56: goto L55;
                case 57: goto L55;
                case 58: goto L55;
                case 59: goto L55;
                default: goto L53;
            }
        L53:
            r15 = 3
            goto L56
        L55:
            r15 = r14
        L56:
            java.lang.Object[] r15 = new java.lang.Object[r15]
            java.lang.String r16 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils"
            r17 = 0
            switch(r0) {
                case 4: goto Ld7;
                case 5: goto L5f;
                case 6: goto Ld7;
                case 7: goto Ld7;
                case 8: goto L5f;
                case 9: goto Ld7;
                case 10: goto L5f;
                case 11: goto Ld7;
                case 12: goto Ld2;
                case 13: goto Lcd;
                case 14: goto Lc8;
                case 15: goto Ld7;
                case 16: goto Lc3;
                case 17: goto Ld7;
                case 18: goto L5f;
                case 19: goto Ld7;
                case 20: goto Lbe;
                case 21: goto Lb9;
                case 22: goto Lb4;
                case 23: goto L5f;
                case 24: goto Laf;
                case 25: goto L5f;
                case 26: goto Ld7;
                case 27: goto L5f;
                case 28: goto L5f;
                case 29: goto L5f;
                case 30: goto L5f;
                case 31: goto Laa;
                case 32: goto La5;
                case 33: goto Laa;
                case 34: goto La0;
                case 35: goto Ld7;
                case 36: goto L9b;
                case 37: goto L96;
                case 38: goto L5f;
                case 39: goto L91;
                case 40: goto L5f;
                case 41: goto L8c;
                case 42: goto L87;
                case 43: goto L82;
                case 44: goto L82;
                case 45: goto L7d;
                case 46: goto L7d;
                case 47: goto L77;
                case 48: goto Ld7;
                case 49: goto L71;
                case 50: goto L71;
                case 51: goto L77;
                case 52: goto L6b;
                case 53: goto Ld7;
                case 54: goto L65;
                case 55: goto L6b;
                case 56: goto Ld7;
                case 57: goto Ld7;
                case 58: goto Ld7;
                case 59: goto Ld7;
                default: goto L5f;
            }
        L5f:
            java.lang.String r18 = "type"
            r15[r17] = r18
            goto Ld9
        L65:
            java.lang.String r18 = "literalTypeConstructor"
            r15[r17] = r18
            goto Ld9
        L6b:
            java.lang.String r18 = "expectedType"
            r15[r17] = r18
            goto Ld9
        L71:
            java.lang.String r18 = "supertypes"
            r15[r17] = r18
            goto Ld9
        L77:
            java.lang.String r18 = "numberValueTypeConstructor"
            r15[r17] = r18
            goto Ld9
        L7d:
            java.lang.String r18 = "parameterDescriptor"
            r15[r17] = r18
            goto Ld9
        L82:
            java.lang.String r18 = "isSpecialType"
            r15[r17] = r18
            goto Ld9
        L87:
            java.lang.String r18 = "specialType"
            r15[r17] = r18
            goto Ld9
        L8c:
            java.lang.String r18 = "typeParameterConstructors"
            r15[r17] = r18
            goto Ld9
        L91:
            java.lang.String r18 = "typeParameters"
            r15[r17] = r18
            goto Ld9
        L96:
            java.lang.String r18 = "b"
            r15[r17] = r18
            goto Ld9
        L9b:
            java.lang.String r18 = "a"
            r15[r17] = r18
            goto Ld9
        La0:
            java.lang.String r18 = "projections"
            r15[r17] = r18
            goto Ld9
        La5:
            java.lang.String r18 = "typeArguments"
            r15[r17] = r18
            goto Ld9
        Laa:
            java.lang.String r18 = "clazz"
            r15[r17] = r18
            goto Ld9
        Laf:
            java.lang.String r18 = "result"
            r15[r17] = r18
            goto Ld9
        Lb4:
            java.lang.String r18 = "substitutor"
            r15[r17] = r18
            goto Ld9
        Lb9:
            java.lang.String r18 = "superType"
            r15[r17] = r18
            goto Ld9
        Lbe:
            java.lang.String r18 = "subType"
            r15[r17] = r18
            goto Ld9
        Lc3:
            java.lang.String r18 = "parameters"
            r15[r17] = r18
            goto Ld9
        Lc8:
            java.lang.String r18 = "refinedTypeFactory"
            r15[r17] = r18
            goto Ld9
        Lcd:
            java.lang.String r18 = "unsubstitutedMemberScope"
            r15[r17] = r18
            goto Ld9
        Ld2:
            java.lang.String r18 = "typeConstructor"
            r15[r17] = r18
            goto Ld9
        Ld7:
            r15[r17] = r16
        Ld9:
            java.lang.String r17 = "makeNullableAsSpecified"
            java.lang.String r18 = "makeNullableIfNeeded"
            java.lang.String r19 = "makeUnsubstitutedType"
            java.lang.String r20 = "getDefaultTypeProjections"
            java.lang.String r21 = "getImmediateSupertypes"
            java.lang.String r22 = "getAllSupertypes"
            java.lang.String r23 = "substituteProjectionsForParameters"
            java.lang.String r24 = "getDefaultPrimitiveNumberType"
            java.lang.String r25 = "getPrimitiveNumberType"
            r26 = 1
            if (r0 == r12) goto L123
            if (r0 == r11) goto L120
            if (r0 == r10) goto L11d
            if (r0 == r9) goto L11d
            if (r0 == r8) goto L11a
            if (r0 == r7) goto L117
            if (r0 == r6) goto L114
            if (r0 == r5) goto L111
            if (r0 == r4) goto L10e
            if (r0 == r3) goto L10b
            if (r0 == r2) goto L120
            if (r0 == r1) goto L120
            switch(r0) {
                case 56: goto L10b;
                case 57: goto L10b;
                case 58: goto L10b;
                case 59: goto L10b;
                default: goto L108;
            }
        L108:
            r15[r26] = r16
            goto L125
        L10b:
            r15[r26] = r25
            goto L125
        L10e:
            r15[r26] = r24
            goto L125
        L111:
            r15[r26] = r23
            goto L125
        L114:
            r15[r26] = r22
            goto L125
        L117:
            r15[r26] = r21
            goto L125
        L11a:
            r15[r26] = r20
            goto L125
        L11d:
            r15[r26] = r19
            goto L125
        L120:
            r15[r26] = r18
            goto L125
        L123:
            r15[r26] = r17
        L125:
            switch(r0) {
                case 1: goto L1b0;
                case 2: goto L1ab;
                case 3: goto L1a8;
                case 4: goto L1b4;
                case 5: goto L1a5;
                case 6: goto L1b4;
                case 7: goto L1b4;
                case 8: goto L1a5;
                case 9: goto L1b4;
                case 10: goto L1a0;
                case 11: goto L1b4;
                case 12: goto L19d;
                case 13: goto L19d;
                case 14: goto L19d;
                case 15: goto L1b4;
                case 16: goto L19a;
                case 17: goto L1b4;
                case 18: goto L197;
                case 19: goto L1b4;
                case 20: goto L192;
                case 21: goto L192;
                case 22: goto L192;
                case 23: goto L18d;
                case 24: goto L18d;
                case 25: goto L18a;
                case 26: goto L1b4;
                case 27: goto L185;
                case 28: goto L180;
                case 29: goto L17b;
                case 30: goto L176;
                case 31: goto L171;
                case 32: goto L171;
                case 33: goto L16e;
                case 34: goto L16e;
                case 35: goto L1b4;
                case 36: goto L169;
                case 37: goto L169;
                case 38: goto L164;
                case 39: goto L164;
                case 40: goto L15f;
                case 41: goto L15f;
                case 42: goto L15a;
                case 43: goto L15a;
                case 44: goto L15a;
                case 45: goto L154;
                case 46: goto L154;
                case 47: goto L150;
                case 48: goto L1b4;
                case 49: goto L150;
                case 50: goto L14a;
                case 51: goto L146;
                case 52: goto L146;
                case 53: goto L1b4;
                case 54: goto L146;
                case 55: goto L146;
                case 56: goto L1b4;
                case 57: goto L1b4;
                case 58: goto L1b4;
                case 59: goto L1b4;
                case 60: goto L140;
                case 61: goto L13a;
                case 62: goto L134;
                case 63: goto L12e;
                default: goto L128;
            }
        L128:
            java.lang.String r16 = "noExpectedType"
            r15[r14] = r16
            goto L1b4
        L12e:
            java.lang.String r16 = "getTypeParameterDescriptorOrNull"
            r15[r14] = r16
            goto L1b4
        L134:
            java.lang.String r16 = "isNonReifiedTypeParameter"
            r15[r14] = r16
            goto L1b4
        L13a:
            java.lang.String r16 = "isReifiedTypeParameter"
            r15[r14] = r16
            goto L1b4
        L140:
            java.lang.String r16 = "isTypeParameter"
            r15[r14] = r16
            goto L1b4
        L146:
            r15[r14] = r25
            goto L1b4
        L14a:
            java.lang.String r16 = "findByFqName"
            r15[r14] = r16
            goto L1b4
        L150:
            r15[r14] = r24
            goto L1b4
        L154:
            java.lang.String r16 = "makeStarProjection"
            r15[r14] = r16
            goto L1b4
        L15a:
            java.lang.String r16 = "contains"
            r15[r14] = r16
            goto L1b4
        L15f:
            java.lang.String r16 = "dependsOnTypeConstructors"
            r15[r14] = r16
            goto L1b4
        L164:
            java.lang.String r16 = "dependsOnTypeParameters"
            r15[r14] = r16
            goto L1b4
        L169:
            java.lang.String r16 = "equalTypes"
            r15[r14] = r16
            goto L1b4
        L16e:
            r15[r14] = r23
            goto L1b4
        L171:
            java.lang.String r16 = "substituteParameters"
            r15[r14] = r16
            goto L1b4
        L176:
            java.lang.String r16 = "getClassDescriptor"
            r15[r14] = r16
            goto L1b4
        L17b:
            java.lang.String r16 = "hasNullableSuperType"
            r15[r14] = r16
            goto L1b4
        L180:
            java.lang.String r16 = "acceptsNullable"
            r15[r14] = r16
            goto L1b4
        L185:
            java.lang.String r16 = "isNullableType"
            r15[r14] = r16
            goto L1b4
        L18a:
            r15[r14] = r22
            goto L1b4
        L18d:
            java.lang.String r16 = "collectAllSupertypes"
            r15[r14] = r16
            goto L1b4
        L192:
            java.lang.String r16 = "createSubstitutedSupertype"
            r15[r14] = r16
            goto L1b4
        L197:
            r15[r14] = r21
            goto L1b4
        L19a:
            r15[r14] = r20
            goto L1b4
        L19d:
            r15[r14] = r19
            goto L1b4
        L1a0:
            java.lang.String r16 = "canHaveSubtypes"
            r15[r14] = r16
            goto L1b4
        L1a5:
            r15[r14] = r18
            goto L1b4
        L1a8:
            r15[r14] = r17
            goto L1b4
        L1ab:
            java.lang.String r16 = "makeNotNullable"
            r15[r14] = r16
            goto L1b4
        L1b0:
            java.lang.String r16 = "makeNullable"
            r15[r14] = r16
        L1b4:
            java.lang.String r13 = java.lang.String.format(r13, r15)
            if (r0 == r12) goto L1d9
            if (r0 == r11) goto L1d9
            if (r0 == r10) goto L1d9
            if (r0 == r9) goto L1d9
            if (r0 == r8) goto L1d9
            if (r0 == r7) goto L1d9
            if (r0 == r6) goto L1d9
            if (r0 == r5) goto L1d9
            if (r0 == r4) goto L1d9
            if (r0 == r3) goto L1d9
            if (r0 == r2) goto L1d9
            if (r0 == r1) goto L1d9
            switch(r0) {
                case 56: goto L1d9;
                case 57: goto L1d9;
                case 58: goto L1d9;
                case 59: goto L1d9;
                default: goto L1d3;
            }
        L1d3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            goto L1de
        L1d9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r13)
        L1de:
            throw r0
    }

    public static boolean b(p426uj.AbstractC6333z r1) {
            if (r1 == 0) goto L21
            boolean r0 = r1.I0()
            if (r0 == 0) goto L9
            goto L1d
        L9:
            boolean r0 = L0.a.n(r1)
            if (r0 == 0) goto L1f
            uj.o0 r1 = r1.K0()
            uj.t r1 = (p426uj.AbstractC6327t) r1
            uj.H r1 = r1.f77078c
            boolean r1 = b(r1)
            if (r1 == 0) goto L1f
        L1d:
            r1 = 1
            return r1
        L1f:
            r1 = 0
            return r1
        L21:
            r1 = 28
            a(r1)
            r1 = 0
            throw r1
    }

    public static boolean c(p426uj.AbstractC6333z r3, p308oi.l<p426uj.o0, java.lang.Boolean> r4, Dj.e<p426uj.AbstractC6333z> r5) {
            if (r3 != 0) goto L4
            goto Lb0
        L4:
            uj.o0 r0 = r3.K0()
            boolean r1 = m(r3)
            if (r1 == 0) goto L19
            java.lang.Object r3 = r4.invoke(r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
        L19:
            if (r5 == 0) goto L23
            boolean r1 = r5.contains(r3)
            if (r1 == 0) goto L23
            goto Lb0
        L23:
            java.lang.Object r1 = r4.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L31
            goto Lae
        L31:
            if (r5 != 0) goto L38
            Dj.e r5 = new Dj.e
            r5.<init>()
        L38:
            r5.add(r3)
            boolean r1 = r0 instanceof p426uj.AbstractC6327t
            if (r1 == 0) goto L43
            r1 = r0
            uj.t r1 = (p426uj.AbstractC6327t) r1
            goto L44
        L43:
            r1 = 0
        L44:
            if (r1 == 0) goto L57
            uj.H r2 = r1.f77077b
            boolean r2 = c(r2, r4, r5)
            if (r2 != 0) goto Lae
            uj.H r1 = r1.f77078c
            boolean r1 = c(r1, r4, r5)
            if (r1 == 0) goto L57
            goto Lae
        L57:
            boolean r1 = r0 instanceof p426uj.C6322n
            if (r1 == 0) goto L66
            uj.n r0 = (p426uj.C6322n) r0
            uj.H r0 = r0.f77070b
            boolean r0 = c(r0, r4, r5)
            if (r0 == 0) goto L66
            goto Lae
        L66:
            uj.Y r0 = r3.n0()
            boolean r1 = r0 instanceof p426uj.C6332y
            if (r1 == 0) goto L89
            uj.y r0 = (p426uj.C6332y) r0
            java.util.LinkedHashSet<uj.z> r3 = r0.f77086b
            java.util.Iterator r3 = r3.iterator()
        L76:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r3.next()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            boolean r0 = c(r0, r4, r5)
            if (r0 == 0) goto L76
            goto Lae
        L89:
            java.util.List r3 = r3.y()
            java.util.Iterator r3 = r3.iterator()
        L91:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r3.next()
            uj.d0 r0 = (p426uj.d0) r0
            boolean r1 = r0.b()
            if (r1 == 0) goto La4
            goto L91
        La4:
            uj.z r0 = r0.getType()
            boolean r0 = c(r0, r4, r5)
            if (r0 == 0) goto L91
        Lae:
            r3 = 1
            return r3
        Lb0:
            r3 = 0
            return r3
    }

    public static java.util.List<p426uj.d0> d(java.util.List<Ei.g0> r3) {
            if (r3 == 0) goto L2d
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.size()
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r3.next()
            Ei.g0 r1 = (Ei.g0) r1
            uj.f0 r2 = new uj.f0
            uj.H r1 = r1.m()
            r2.<init>(r1)
            r0.add(r2)
            goto Lf
        L28:
            java.util.List r3 = p042bi.v.M0(r0)
            return r3
        L2d:
            r3 = 16
            a(r3)
            r3 = 0
            throw r3
    }

    public static boolean e(p426uj.AbstractC6333z r6) {
            r0 = 0
            if (r6 == 0) goto Ld3
            boolean r1 = r6.I0()
            if (r1 == 0) goto Lb
            goto Lcc
        Lb:
            boolean r1 = L0.a.n(r6)
            if (r1 == 0) goto L21
            uj.o0 r1 = r6.K0()
            uj.t r1 = (p426uj.AbstractC6327t) r1
            uj.H r1 = r1.f77078c
            boolean r1 = e(r1)
            if (r1 == 0) goto L21
            goto Lcc
        L21:
            uj.o0 r1 = r6.K0()
            boolean r1 = r1 instanceof p426uj.C6322n
            if (r1 == 0) goto L2b
            goto Lce
        L2b:
            boolean r1 = f(r6)
            if (r1 == 0) goto La6
            r0 = 0
            if (r6 == 0) goto La0
            uj.Y r1 = r6.n0()
            Ei.h r1 = r1.d()
            boolean r1 = r1 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto L41
            goto L9e
        L41:
            uj.k0 r1 = p426uj.k0.d(r6)
            uj.Y r2 = r6.n0()
            java.util.Collection r2 = r2.b()
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L5a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L86
            java.lang.Object r4 = r2.next()
            uj.z r4 = (p426uj.AbstractC6333z) r4
            if (r4 == 0) goto L80
            uj.p0 r5 = p426uj.p0.INVARIANT
            uj.z r4 = r1.j(r4, r5)
            if (r4 == 0) goto L79
            boolean r5 = r6.I0()
            uj.z r4 = h(r4, r5)
            goto L7a
        L79:
            r4 = r0
        L7a:
            if (r4 == 0) goto L5a
            r3.add(r4)
            goto L5a
        L80:
            r6 = 21
            a(r6)
            throw r0
        L86:
            java.util.Iterator r6 = r3.iterator()
        L8a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r6.next()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            boolean r0 = e(r0)
            if (r0 == 0) goto L8a
            r6 = 1
            goto L9f
        L9e:
            r6 = 0
        L9f:
            return r6
        La0:
            r6 = 29
            a(r6)
            throw r0
        La6:
            boolean r1 = r6 instanceof p426uj.AbstractC6312d
            if (r1 != 0) goto Ld0
            uj.Y r6 = r6.n0()
            boolean r0 = r6 instanceof p426uj.C6332y
            if (r0 == 0) goto Lce
            uj.y r6 = (p426uj.C6332y) r6
            java.util.LinkedHashSet<uj.z> r6 = r6.f77086b
            java.util.Iterator r6 = r6.iterator()
        Lba:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r0 = r6.next()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            boolean r0 = e(r0)
            if (r0 == 0) goto Lba
        Lcc:
            r6 = 1
            return r6
        Lce:
            r6 = 0
            return r6
        Ld0:
            uj.d r6 = (p426uj.AbstractC6312d) r6
            throw r0
        Ld3:
            r6 = 27
            a(r6)
            throw r0
    }

    public static boolean f(p426uj.AbstractC6333z r2) {
            r0 = 0
            if (r2 == 0) goto L28
            uj.Y r1 = r2.n0()
            Ei.h r1 = r1.d()
            boolean r1 = r1 instanceof Ei.g0
            if (r1 == 0) goto L19
            uj.Y r0 = r2.n0()
            Ei.h r0 = r0.d()
            Ei.g0 r0 = (Ei.g0) r0
        L19:
            if (r0 != 0) goto L26
            uj.Y r2 = r2.n0()
            boolean r2 = r2 instanceof vj.p
            if (r2 == 0) goto L24
            goto L26
        L24:
            r2 = 0
            return r2
        L26:
            r2 = 1
            return r2
        L28:
            r2 = 60
            a(r2)
            throw r0
    }

    public static p426uj.o0 g(p426uj.AbstractC6333z r1, boolean r2) {
            r0 = 0
            if (r1 == 0) goto L13
            uj.o0 r1 = r1.K0()
            uj.o0 r1 = r1.L0(r2)
            if (r1 == 0) goto Le
            return r1
        Le:
            r1 = 4
            a(r1)
            throw r0
        L13:
            r1 = 3
            a(r1)
            throw r0
    }

    public static p426uj.AbstractC6333z h(p426uj.AbstractC6333z r0, boolean r1) {
            if (r0 == 0) goto La
            if (r1 == 0) goto L9
            r1 = 1
            uj.o0 r0 = g(r0, r1)
        L9:
            return r0
        La:
            r0 = 8
            a(r0)
            r0 = 0
            throw r0
    }

    public static p426uj.H i(p426uj.H r1, boolean r2) {
            r0 = 0
            if (r1 == 0) goto L1a
            if (r2 == 0) goto L12
            r2 = 1
            uj.H r1 = r1.O0(r2)
            if (r1 == 0) goto Ld
            return r1
        Ld:
            r1 = 6
            a(r1)
            throw r0
        L12:
            if (r1 == 0) goto L15
            return r1
        L15:
            r1 = 7
            a(r1)
            throw r0
        L1a:
            r1 = 5
            a(r1)
            throw r0
    }

    public static p426uj.O j(Ei.g0 r1) {
            if (r1 == 0) goto L8
            uj.O r0 = new uj.O
            r0.<init>(r1)
            return r0
        L8:
            r1 = 45
            a(r1)
            r1 = 0
            throw r1
    }

    public static p426uj.e0 k(Ei.g0 r1, Si.a r2) {
            if (r1 == 0) goto L18
            uj.l0 r2 = r2.f20655b
            uj.l0 r0 = p426uj.l0.SUPERTYPE
            if (r2 != r0) goto L12
            uj.f0 r2 = new uj.f0
            uj.z r1 = O2.j.l(r1)
            r2.<init>(r1)
            return r2
        L12:
            uj.O r2 = new uj.O
            r2.<init>(r1)
            return r2
        L18:
            r1 = 46
            a(r1)
            r1 = 0
            throw r1
    }

    public static p426uj.H l(p426uj.Y r7, p288nj.l r8, p308oi.l<vj.g, p426uj.H> r9) {
            r0 = 0
            if (r7 == 0) goto L23
            if (r8 == 0) goto L1d
            java.util.List r0 = r7.getParameters()
            java.util.List r3 = d(r0)
            uj.W$a r0 = p426uj.W.f77019b
            r0.getClass()
            uj.W r1 = p426uj.W.f77020c
            r4 = 0
            r2 = r7
            r5 = r8
            r6 = r9
            uj.H r7 = p426uj.C.e(r1, r2, r3, r4, r5, r6)
            return r7
        L1d:
            r7 = 13
            a(r7)
            throw r0
        L23:
            r7 = 12
            a(r7)
            throw r0
    }

    public static boolean m(p426uj.AbstractC6333z r2) {
            r0 = 0
            if (r2 == 0) goto Lf
            uj.m0$a r1 = p426uj.m0.f77067c
            if (r2 == r1) goto Ld
            uj.m0$a r1 = p426uj.m0.f77068d
            if (r2 != r1) goto Lc
            goto Ld
        Lc:
            return r0
        Ld:
            r2 = 1
            return r2
        Lf:
            a(r0)
            r2 = 0
            throw r2
    }
}
