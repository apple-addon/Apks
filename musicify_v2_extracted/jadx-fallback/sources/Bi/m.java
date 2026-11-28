package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p087dj.f f1460e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hi.N f1461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.i<Bi.m.a> f1462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.g<p087dj.f, Ei.InterfaceC1072e> f1463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.c f1464d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.EnumMap f1465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.HashMap f1466b;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public a(java.util.EnumMap r1, java.util.HashMap r2, java.util.HashMap r3) {
                r0 = this;
                r0.<init>()
                r0.f1465a = r1
                r0.f1466b = r3
                return
        }
    }

    static {
            java.lang.String r0 = "<built-ins module>"
            dj.f r0 = p087dj.f.q(r0)
            Bi.m.f1460e = r0
            return
    }

    public m(p408tj.c r3) {
            r2 = this;
            r2.<init>()
            r2.f1464d = r3
            Bi.j r0 = new Bi.j
            r1 = 0
            r0.<init>(r2, r1)
            r3.c(r0)
            Bi.k r0 = new Bi.k
            r0.<init>(r2)
            tj.c$h r1 = new tj.c$h
            r1.<init>(r3, r0)
            r2.f1462b = r1
            Bi.l r0 = new Bi.l
            r1 = 0
            r0.<init>(r2, r1)
            tj.c$k r3 = r3.e(r0)
            r2.f1463c = r3
            return
    }

    public static boolean A(Ei.InterfaceC1078k r2) {
            if (r2 == 0) goto Le
            java.lang.Class<Bi.c> r0 = Bi.c.class
            r1 = 0
            Ei.k r2 = p151gj.h.i(r2, r0, r1)
            if (r2 == 0) goto Ld
            r2 = 1
            return r2
        Ld:
            return r1
        Le:
            r2 = 9
            a(r2)
            r2 = 0
            throw r2
    }

    public static boolean B(p426uj.AbstractC6333z r1, p087dj.d r2) {
            r0 = 0
            if (r1 == 0) goto L14
            if (r2 == 0) goto Le
            uj.Y r1 = r1.n0()
            boolean r1 = J(r1, r2)
            return r1
        Le:
            r1 = 98
            a(r1)
            throw r0
        L14:
            r1 = 97
            a(r1)
            throw r0
    }

    public static boolean C(p426uj.AbstractC6333z r0, p087dj.d r1) {
            if (r1 == 0) goto L12
            boolean r1 = B(r0, r1)
            if (r1 == 0) goto L10
            boolean r0 = r0.I0()
            if (r0 != 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
        L12:
            r0 = 135(0x87, float:1.89E-43)
            a(r0)
            r0 = 0
            throw r0
    }

    public static boolean D(Ei.InterfaceC1088v r2) {
            Ei.k r0 = r2.a()
            Fi.g r0 = r0.getAnnotations()
            dj.c r1 = Bi.s.a.f1534m
            boolean r0 = r0.c0(r1)
            if (r0 == 0) goto L11
            goto L35
        L11:
            boolean r0 = r2 instanceof Ei.U
            if (r0 == 0) goto L37
            Ei.U r2 = (Ei.U) r2
            boolean r0 = r2.N()
            Hi.U r1 = r2.getGetter()
            Ei.W r2 = r2.e()
            if (r1 == 0) goto L37
            boolean r1 = D(r1)
            if (r1 == 0) goto L37
            if (r0 == 0) goto L35
            if (r2 == 0) goto L37
            boolean r2 = D(r2)
            if (r2 == 0) goto L37
        L35:
            r2 = 1
            return r2
        L37:
            r2 = 0
            return r2
    }

    public static boolean E(p426uj.AbstractC6333z r1, p087dj.d r2) {
            if (r2 == 0) goto L12
            boolean r0 = r1.I0()
            if (r0 != 0) goto L10
            boolean r1 = B(r1, r2)
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
        L12:
            r1 = 106(0x6a, float:1.49E-43)
            a(r1)
            r1 = 0
            throw r1
    }

    public static boolean F(p426uj.AbstractC6333z r1) {
            r0 = 0
            if (r1 == 0) goto L1d
            if (r1 == 0) goto L17
            dj.d r0 = Bi.s.a.f1521b
            boolean r0 = B(r1, r0)
            if (r0 == 0) goto L15
            boolean r1 = p426uj.m0.e(r1)
            if (r1 != 0) goto L15
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
        L17:
            r1 = 138(0x8a, float:1.93E-43)
            a(r1)
            throw r0
        L1d:
            r1 = 136(0x88, float:1.9E-43)
            a(r1)
            throw r0
    }

    public static boolean G(p426uj.AbstractC6333z r0) {
            if (r0 == 0) goto L16
            uj.Y r0 = r0.n0()
            Ei.h r0 = r0.d()
            if (r0 == 0) goto L14
            Bi.p r0 = s(r0)
            if (r0 == 0) goto L14
            r0 = 1
            return r0
        L14:
            r0 = 0
            return r0
        L16:
            r0 = 91
            a(r0)
            r0 = 0
            throw r0
    }

    public static boolean H(p426uj.AbstractC6333z r2) {
            r0 = 0
            if (r2 == 0) goto L29
            boolean r1 = r2.I0()
            if (r1 != 0) goto L27
            uj.Y r2 = r2.n0()
            Ei.h r2 = r2.d()
            boolean r1 = r2 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto L27
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            if (r2 == 0) goto L21
            Bi.p r2 = u(r2)
            if (r2 == 0) goto L27
            r2 = 1
            return r2
        L21:
            r2 = 96
            a(r2)
            throw r0
        L27:
            r2 = 0
            return r2
        L29:
            r2 = 94
            a(r2)
            throw r0
    }

    public static boolean I(p426uj.AbstractC6333z r1) {
            dj.d r0 = Bi.s.a.f1528f
            boolean r1 = E(r1, r0)
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public static boolean J(p426uj.Y r1, p087dj.d r2) {
            r0 = 0
            if (r1 == 0) goto L1f
            if (r2 == 0) goto L19
            Ei.h r1 = r1.d()
            boolean r0 = r1 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L17
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            boolean r1 = b(r1, r2)
            if (r1 == 0) goto L17
            r1 = 1
            return r1
        L17:
            r1 = 0
            return r1
        L19:
            r1 = 102(0x66, float:1.43E-43)
            a(r1)
            throw r0
        L1f:
            r1 = 101(0x65, float:1.42E-43)
            a(r1)
            throw r0
    }

    public static boolean K(Ei.InterfaceC1075h r1) {
            if (r1 == 0) goto L1c
        L2:
            if (r1 == 0) goto L1a
            boolean r0 = r1 instanceof Ei.I
            if (r0 == 0) goto L15
            Ei.I r1 = (Ei.I) r1
            dj.c r1 = r1.c()
            dj.f r0 = Bi.s.f1487k
            boolean r1 = r1.c(r0)
            return r1
        L15:
            Ei.k r1 = r1.d()
            goto L2
        L1a:
            r1 = 0
            return r1
        L1c:
            r1 = 10
            a(r1)
            r1 = 0
            throw r1
    }

    public static /* synthetic */ void a(int r23) {
            r0 = r23
            r1 = 87
            r2 = 86
            r3 = 84
            r4 = 81
            r5 = 74
            r6 = 69
            r7 = 15
            r8 = 13
            r9 = 11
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
                case 3: goto L35;
                case 4: goto L35;
                case 5: goto L35;
                case 6: goto L35;
                case 7: goto L35;
                case 8: goto L35;
                default: goto L29;
            }
        L29:
            switch(r0) {
                case 18: goto L35;
                case 19: goto L35;
                case 20: goto L35;
                case 21: goto L35;
                case 22: goto L35;
                case 23: goto L35;
                case 24: goto L35;
                case 25: goto L35;
                case 26: goto L35;
                case 27: goto L35;
                case 28: goto L35;
                case 29: goto L35;
                case 30: goto L35;
                case 31: goto L35;
                case 32: goto L35;
                case 33: goto L35;
                case 34: goto L35;
                case 35: goto L35;
                case 36: goto L35;
                case 37: goto L35;
                case 38: goto L35;
                case 39: goto L35;
                case 40: goto L35;
                case 41: goto L35;
                case 42: goto L35;
                case 43: goto L35;
                case 44: goto L35;
                case 45: goto L35;
                case 46: goto L35;
                default: goto L2c;
            }
        L2c:
            switch(r0) {
                case 48: goto L35;
                case 49: goto L35;
                case 50: goto L35;
                case 51: goto L35;
                case 52: goto L35;
                case 53: goto L35;
                default: goto L2f;
            }
        L2f:
            switch(r0) {
                case 55: goto L35;
                case 56: goto L35;
                case 57: goto L35;
                case 58: goto L35;
                case 59: goto L35;
                case 60: goto L35;
                case 61: goto L35;
                case 62: goto L35;
                case 63: goto L35;
                case 64: goto L35;
                case 65: goto L35;
                case 66: goto L35;
                case 67: goto L35;
                default: goto L32;
            }
        L32:
            java.lang.String r10 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L37
        L35:
            java.lang.String r10 = "@NotNull method %s.%s must not return null"
        L37:
            r11 = 2
            if (r0 == r9) goto L58
            if (r0 == r8) goto L58
            if (r0 == r7) goto L58
            if (r0 == r6) goto L58
            if (r0 == r5) goto L58
            if (r0 == r4) goto L58
            if (r0 == r3) goto L58
            if (r0 == r2) goto L58
            if (r0 == r1) goto L58
            switch(r0) {
                case 3: goto L58;
                case 4: goto L58;
                case 5: goto L58;
                case 6: goto L58;
                case 7: goto L58;
                case 8: goto L58;
                default: goto L4d;
            }
        L4d:
            switch(r0) {
                case 18: goto L58;
                case 19: goto L58;
                case 20: goto L58;
                case 21: goto L58;
                case 22: goto L58;
                case 23: goto L58;
                case 24: goto L58;
                case 25: goto L58;
                case 26: goto L58;
                case 27: goto L58;
                case 28: goto L58;
                case 29: goto L58;
                case 30: goto L58;
                case 31: goto L58;
                case 32: goto L58;
                case 33: goto L58;
                case 34: goto L58;
                case 35: goto L58;
                case 36: goto L58;
                case 37: goto L58;
                case 38: goto L58;
                case 39: goto L58;
                case 40: goto L58;
                case 41: goto L58;
                case 42: goto L58;
                case 43: goto L58;
                case 44: goto L58;
                case 45: goto L58;
                case 46: goto L58;
                default: goto L50;
            }
        L50:
            switch(r0) {
                case 48: goto L58;
                case 49: goto L58;
                case 50: goto L58;
                case 51: goto L58;
                case 52: goto L58;
                case 53: goto L58;
                default: goto L53;
            }
        L53:
            switch(r0) {
                case 55: goto L58;
                case 56: goto L58;
                case 57: goto L58;
                case 58: goto L58;
                case 59: goto L58;
                case 60: goto L58;
                case 61: goto L58;
                case 62: goto L58;
                case 63: goto L58;
                case 64: goto L58;
                case 65: goto L58;
                case 66: goto L58;
                case 67: goto L58;
                default: goto L56;
            }
        L56:
            r12 = 3
            goto L59
        L58:
            r12 = r11
        L59:
            java.lang.Object[] r12 = new java.lang.Object[r12]
            java.lang.String r13 = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns"
            r14 = 0
            switch(r0) {
                case 1: goto Lb9;
                case 2: goto Lb4;
                case 3: goto Lb1;
                case 4: goto Lb1;
                case 5: goto Lb1;
                case 6: goto Lb1;
                case 7: goto Lb1;
                case 8: goto Lb1;
                case 9: goto Lac;
                case 10: goto Lac;
                case 11: goto Lb1;
                case 12: goto La7;
                case 13: goto Lb1;
                case 14: goto La2;
                case 15: goto Lb1;
                case 16: goto L9d;
                case 17: goto L9d;
                case 18: goto Lb1;
                case 19: goto Lb1;
                case 20: goto Lb1;
                case 21: goto Lb1;
                case 22: goto Lb1;
                case 23: goto Lb1;
                case 24: goto Lb1;
                case 25: goto Lb1;
                case 26: goto Lb1;
                case 27: goto Lb1;
                case 28: goto Lb1;
                case 29: goto Lb1;
                case 30: goto Lb1;
                case 31: goto Lb1;
                case 32: goto Lb1;
                case 33: goto Lb1;
                case 34: goto Lb1;
                case 35: goto Lb1;
                case 36: goto Lb1;
                case 37: goto Lb1;
                case 38: goto Lb1;
                case 39: goto Lb1;
                case 40: goto Lb1;
                case 41: goto Lb1;
                case 42: goto Lb1;
                case 43: goto Lb1;
                case 44: goto Lb1;
                case 45: goto Lb1;
                case 46: goto Lb1;
                case 47: goto L98;
                case 48: goto Lb1;
                case 49: goto Lb1;
                case 50: goto Lb1;
                case 51: goto Lb1;
                case 52: goto Lb1;
                case 53: goto Lb1;
                case 54: goto L9d;
                case 55: goto Lb1;
                case 56: goto Lb1;
                case 57: goto Lb1;
                case 58: goto Lb1;
                case 59: goto Lb1;
                case 60: goto Lb1;
                case 61: goto Lb1;
                case 62: goto Lb1;
                case 63: goto Lb1;
                case 64: goto Lb1;
                case 65: goto Lb1;
                case 66: goto Lb1;
                case 67: goto Lb1;
                case 68: goto L93;
                case 69: goto Lb1;
                case 70: goto L93;
                case 71: goto L8e;
                case 72: goto Lb9;
                case 73: goto L89;
                case 74: goto Lb1;
                case 75: goto L84;
                case 76: goto Lac;
                case 77: goto Lac;
                case 78: goto L7f;
                case 79: goto L7a;
                case 80: goto L75;
                case 81: goto Lb1;
                case 82: goto L7f;
                case 83: goto L7a;
                case 84: goto Lb1;
                case 85: goto L7a;
                case 86: goto Lb1;
                case 87: goto Lb1;
                case 88: goto L9d;
                case 89: goto Lac;
                case 90: goto L9d;
                case 91: goto L9d;
                case 92: goto L9d;
                case 93: goto L9d;
                case 94: goto L9d;
                case 95: goto L9d;
                case 96: goto Lac;
                case 97: goto L9d;
                case 98: goto La7;
                case 99: goto L9d;
                case 100: goto La7;
                case 101: goto L70;
                case 102: goto La7;
                case 103: goto Lac;
                case 104: goto La7;
                case 105: goto L9d;
                case 106: goto La7;
                case 107: goto Lac;
                case 108: goto Lac;
                case 109: goto L9d;
                case 110: goto L9d;
                case 111: goto L9d;
                case 112: goto L6b;
                case 113: goto L9d;
                case 114: goto L9d;
                case 115: goto L9d;
                case 116: goto L9d;
                case 117: goto L9d;
                case 118: goto L9d;
                case 119: goto L9d;
                case 120: goto L9d;
                case 121: goto L9d;
                case 122: goto L9d;
                case 123: goto L9d;
                case 124: goto L9d;
                case 125: goto L9d;
                case 126: goto L9d;
                case 127: goto L9d;
                case 128: goto L9d;
                case 129: goto L9d;
                case 130: goto L9d;
                case 131: goto L9d;
                case 132: goto L9d;
                case 133: goto L9d;
                case 134: goto L9d;
                case 135: goto La7;
                case 136: goto L9d;
                case 137: goto L9d;
                case 138: goto L9d;
                case 139: goto L9d;
                case 140: goto L9d;
                case 141: goto L9d;
                case 142: goto L9d;
                case 143: goto Lac;
                case 144: goto L9d;
                case 145: goto L9d;
                case 146: goto Lac;
                case 147: goto Lac;
                case 148: goto L9d;
                case 149: goto Lac;
                case 150: goto L9d;
                case 151: goto L9d;
                case 152: goto L9d;
                case 153: goto L9d;
                case 154: goto L9d;
                case 155: goto L9d;
                case 156: goto L9d;
                case 157: goto Lac;
                case 158: goto Lac;
                case 159: goto Lac;
                case 160: goto Lac;
                case 161: goto L66;
                case 162: goto L9d;
                default: goto L61;
            }
        L61:
            java.lang.String r15 = "storageManager"
            r12[r14] = r15
            goto Lbd
        L66:
            java.lang.String r15 = "declarationDescriptor"
            r12[r14] = r15
            goto Lbd
        L6b:
            java.lang.String r15 = "classDescriptor"
            r12[r14] = r15
            goto Lbd
        L70:
            java.lang.String r15 = "typeConstructor"
            r12[r14] = r15
            goto Lbd
        L75:
            java.lang.String r15 = "annotations"
            r12[r14] = r15
            goto Lbd
        L7a:
            java.lang.String r15 = "argument"
            r12[r14] = r15
            goto Lbd
        L7f:
            java.lang.String r15 = "projectionType"
            r12[r14] = r15
            goto Lbd
        L84:
            java.lang.String r15 = "kotlinType"
            r12[r14] = r15
            goto Lbd
        L89:
            java.lang.String r15 = "primitiveType"
            r12[r14] = r15
            goto Lbd
        L8e:
            java.lang.String r15 = "notNullArrayType"
            r12[r14] = r15
            goto Lbd
        L93:
            java.lang.String r15 = "arrayType"
            r12[r14] = r15
            goto Lbd
        L98:
            java.lang.String r15 = "classSimpleName"
            r12[r14] = r15
            goto Lbd
        L9d:
            java.lang.String r15 = "type"
            r12[r14] = r15
            goto Lbd
        La2:
            java.lang.String r15 = "simpleName"
            r12[r14] = r15
            goto Lbd
        La7:
            java.lang.String r15 = "fqName"
            r12[r14] = r15
            goto Lbd
        Lac:
            java.lang.String r15 = "descriptor"
            r12[r14] = r15
            goto Lbd
        Lb1:
            r12[r14] = r13
            goto Lbd
        Lb4:
            java.lang.String r15 = "computation"
            r12[r14] = r15
            goto Lbd
        Lb9:
            java.lang.String r15 = "module"
            r12[r14] = r15
        Lbd:
            java.lang.String r14 = "getBuiltInClassByFqName"
            java.lang.String r15 = "getBuiltInClassByName"
            java.lang.String r16 = "getBuiltInTypeByClassName"
            java.lang.String r17 = "getPrimitiveKotlinType"
            java.lang.String r18 = "getArrayElementType"
            java.lang.String r19 = "getPrimitiveArrayKotlinType"
            java.lang.String r20 = "getArrayType"
            java.lang.String r21 = "getEnumType"
            r22 = 1
            if (r0 == r9) goto L23c
            if (r0 == r8) goto L239
            if (r0 == r7) goto L236
            if (r0 == r6) goto L233
            if (r0 == r5) goto L230
            if (r0 == r4) goto L22d
            if (r0 == r3) goto L22d
            if (r0 == r2) goto L22a
            if (r0 == r1) goto L225
            switch(r0) {
                case 3: goto L220;
                case 4: goto L21b;
                case 5: goto L216;
                case 6: goto L211;
                case 7: goto L20c;
                case 8: goto L207;
                default: goto Le4;
            }
        Le4:
            switch(r0) {
                case 18: goto L202;
                case 19: goto L1fd;
                case 20: goto L1f8;
                case 21: goto L1f3;
                case 22: goto L1ee;
                case 23: goto L1e9;
                case 24: goto L1e3;
                case 25: goto L1dd;
                case 26: goto L1d7;
                case 27: goto L1d1;
                case 28: goto L1cb;
                case 29: goto L1c5;
                case 30: goto L1bf;
                case 31: goto L1b9;
                case 32: goto L1b3;
                case 33: goto L1ad;
                case 34: goto L1a7;
                case 35: goto L1a1;
                case 36: goto L19b;
                case 37: goto L195;
                case 38: goto L18f;
                case 39: goto L189;
                case 40: goto L183;
                case 41: goto L17d;
                case 42: goto L177;
                case 43: goto L171;
                case 44: goto L16b;
                case 45: goto L165;
                case 46: goto L15f;
                default: goto Le7;
            }
        Le7:
            switch(r0) {
                case 48: goto L15b;
                case 49: goto L155;
                case 50: goto L14f;
                case 51: goto L149;
                case 52: goto L143;
                case 53: goto L13d;
                default: goto Lea;
            }
        Lea:
            switch(r0) {
                case 55: goto L139;
                case 56: goto L133;
                case 57: goto L12d;
                case 58: goto L127;
                case 59: goto L121;
                case 60: goto L11b;
                case 61: goto L115;
                case 62: goto L10f;
                case 63: goto L109;
                case 64: goto L103;
                case 65: goto Lfd;
                case 66: goto Lf7;
                case 67: goto Lf1;
                default: goto Led;
            }
        Led:
            r12[r22] = r13
            goto L240
        Lf1:
            java.lang.String r13 = "getIterableType"
            r12[r22] = r13
            goto L240
        Lf7:
            java.lang.String r13 = "getStringType"
            r12[r22] = r13
            goto L240
        Lfd:
            java.lang.String r13 = "getUnitType"
            r12[r22] = r13
            goto L240
        L103:
            java.lang.String r13 = "getBooleanType"
            r12[r22] = r13
            goto L240
        L109:
            java.lang.String r13 = "getCharType"
            r12[r22] = r13
            goto L240
        L10f:
            java.lang.String r13 = "getDoubleType"
            r12[r22] = r13
            goto L240
        L115:
            java.lang.String r13 = "getFloatType"
            r12[r22] = r13
            goto L240
        L11b:
            java.lang.String r13 = "getLongType"
            r12[r22] = r13
            goto L240
        L121:
            java.lang.String r13 = "getIntType"
            r12[r22] = r13
            goto L240
        L127:
            java.lang.String r13 = "getShortType"
            r12[r22] = r13
            goto L240
        L12d:
            java.lang.String r13 = "getByteType"
            r12[r22] = r13
            goto L240
        L133:
            java.lang.String r13 = "getNumberType"
            r12[r22] = r13
            goto L240
        L139:
            r12[r22] = r17
            goto L240
        L13d:
            java.lang.String r13 = "getDefaultBound"
            r12[r22] = r13
            goto L240
        L143:
            java.lang.String r13 = "getNullableAnyType"
            r12[r22] = r13
            goto L240
        L149:
            java.lang.String r13 = "getAnyType"
            r12[r22] = r13
            goto L240
        L14f:
            java.lang.String r13 = "getNullableNothingType"
            r12[r22] = r13
            goto L240
        L155:
            java.lang.String r13 = "getNothingType"
            r12[r22] = r13
            goto L240
        L15b:
            r12[r22] = r16
            goto L240
        L15f:
            java.lang.String r13 = "getMutableListIterator"
            r12[r22] = r13
            goto L240
        L165:
            java.lang.String r13 = "getListIterator"
            r12[r22] = r13
            goto L240
        L16b:
            java.lang.String r13 = "getMutableMapEntry"
            r12[r22] = r13
            goto L240
        L171:
            java.lang.String r13 = "getMapEntry"
            r12[r22] = r13
            goto L240
        L177:
            java.lang.String r13 = "getMutableMap"
            r12[r22] = r13
            goto L240
        L17d:
            java.lang.String r13 = "getMap"
            r12[r22] = r13
            goto L240
        L183:
            java.lang.String r13 = "getMutableSet"
            r12[r22] = r13
            goto L240
        L189:
            java.lang.String r13 = "getSet"
            r12[r22] = r13
            goto L240
        L18f:
            java.lang.String r13 = "getMutableList"
            r12[r22] = r13
            goto L240
        L195:
            java.lang.String r13 = "getList"
            r12[r22] = r13
            goto L240
        L19b:
            java.lang.String r13 = "getMutableCollection"
            r12[r22] = r13
            goto L240
        L1a1:
            java.lang.String r13 = "getCollection"
            r12[r22] = r13
            goto L240
        L1a7:
            java.lang.String r13 = "getMutableIterator"
            r12[r22] = r13
            goto L240
        L1ad:
            java.lang.String r13 = "getMutableIterable"
            r12[r22] = r13
            goto L240
        L1b3:
            java.lang.String r13 = "getIterable"
            r12[r22] = r13
            goto L240
        L1b9:
            java.lang.String r13 = "getIterator"
            r12[r22] = r13
            goto L240
        L1bf:
            java.lang.String r13 = "getKMutableProperty2"
            r12[r22] = r13
            goto L240
        L1c5:
            java.lang.String r13 = "getKMutableProperty1"
            r12[r22] = r13
            goto L240
        L1cb:
            java.lang.String r13 = "getKMutableProperty0"
            r12[r22] = r13
            goto L240
        L1d1:
            java.lang.String r13 = "getKProperty2"
            r12[r22] = r13
            goto L240
        L1d7:
            java.lang.String r13 = "getKProperty1"
            r12[r22] = r13
            goto L240
        L1dd:
            java.lang.String r13 = "getKProperty0"
            r12[r22] = r13
            goto L240
        L1e3:
            java.lang.String r13 = "getKProperty"
            r12[r22] = r13
            goto L240
        L1e9:
            java.lang.String r13 = "getKCallable"
            r12[r22] = r13
            goto L240
        L1ee:
            java.lang.String r13 = "getKType"
            r12[r22] = r13
            goto L240
        L1f3:
            java.lang.String r13 = "getKClass"
            r12[r22] = r13
            goto L240
        L1f8:
            java.lang.String r13 = "getKSuspendFunction"
            r12[r22] = r13
            goto L240
        L1fd:
            java.lang.String r13 = "getKFunction"
            r12[r22] = r13
            goto L240
        L202:
            java.lang.String r13 = "getSuspendFunction"
            r12[r22] = r13
            goto L240
        L207:
            java.lang.String r13 = "getBuiltInPackagesImportedByDefault"
            r12[r22] = r13
            goto L240
        L20c:
            java.lang.String r13 = "getBuiltInsModule"
            r12[r22] = r13
            goto L240
        L211:
            java.lang.String r13 = "getStorageManager"
            r12[r22] = r13
            goto L240
        L216:
            java.lang.String r13 = "getClassDescriptorFactories"
            r12[r22] = r13
            goto L240
        L21b:
            java.lang.String r13 = "getPlatformDependentDeclarationFilter"
            r12[r22] = r13
            goto L240
        L220:
            java.lang.String r13 = "getAdditionalClassPartsProvider"
            r12[r22] = r13
            goto L240
        L225:
            java.lang.String r13 = "getAnnotationType"
            r12[r22] = r13
            goto L240
        L22a:
            r12[r22] = r21
            goto L240
        L22d:
            r12[r22] = r20
            goto L240
        L230:
            r12[r22] = r19
            goto L240
        L233:
            r12[r22] = r18
            goto L240
        L236:
            r12[r22] = r15
            goto L240
        L239:
            r12[r22] = r14
            goto L240
        L23c:
            java.lang.String r13 = "getBuiltInsPackageScope"
            r12[r22] = r13
        L240:
            switch(r0) {
                case 1: goto L405;
                case 2: goto L400;
                case 3: goto L409;
                case 4: goto L409;
                case 5: goto L409;
                case 6: goto L409;
                case 7: goto L409;
                case 8: goto L409;
                case 9: goto L3fb;
                case 10: goto L3f6;
                case 11: goto L409;
                case 12: goto L3f3;
                case 13: goto L409;
                case 14: goto L3f0;
                case 15: goto L409;
                case 16: goto L3eb;
                case 17: goto L3e6;
                case 18: goto L409;
                case 19: goto L409;
                case 20: goto L409;
                case 21: goto L409;
                case 22: goto L409;
                case 23: goto L409;
                case 24: goto L409;
                case 25: goto L409;
                case 26: goto L409;
                case 27: goto L409;
                case 28: goto L409;
                case 29: goto L409;
                case 30: goto L409;
                case 31: goto L409;
                case 32: goto L409;
                case 33: goto L409;
                case 34: goto L409;
                case 35: goto L409;
                case 36: goto L409;
                case 37: goto L409;
                case 38: goto L409;
                case 39: goto L409;
                case 40: goto L409;
                case 41: goto L409;
                case 42: goto L409;
                case 43: goto L409;
                case 44: goto L409;
                case 45: goto L409;
                case 46: goto L409;
                case 47: goto L3e3;
                case 48: goto L409;
                case 49: goto L409;
                case 50: goto L409;
                case 51: goto L409;
                case 52: goto L409;
                case 53: goto L409;
                case 54: goto L3e0;
                case 55: goto L409;
                case 56: goto L409;
                case 57: goto L409;
                case 58: goto L409;
                case 59: goto L409;
                case 60: goto L409;
                case 61: goto L409;
                case 62: goto L409;
                case 63: goto L409;
                case 64: goto L409;
                case 65: goto L409;
                case 66: goto L409;
                case 67: goto L409;
                case 68: goto L3dd;
                case 69: goto L409;
                case 70: goto L3d8;
                case 71: goto L3d3;
                case 72: goto L3d3;
                case 73: goto L3d0;
                case 74: goto L409;
                case 75: goto L3cb;
                case 76: goto L3c6;
                case 77: goto L3c1;
                case 78: goto L3be;
                case 79: goto L3be;
                case 80: goto L3be;
                case 81: goto L409;
                case 82: goto L3be;
                case 83: goto L3be;
                case 84: goto L409;
                case 85: goto L3bb;
                case 86: goto L409;
                case 87: goto L409;
                case 88: goto L3b6;
                case 89: goto L3b1;
                case 90: goto L3b1;
                case 91: goto L3ab;
                case 92: goto L3a5;
                case 93: goto L3c6;
                case 94: goto L39f;
                case 95: goto L399;
                case 96: goto L393;
                case 97: goto L38d;
                case 98: goto L38d;
                case 99: goto L38d;
                case 100: goto L38d;
                case 101: goto L387;
                case 102: goto L387;
                case 103: goto L381;
                case 104: goto L381;
                case 105: goto L37b;
                case 106: goto L37b;
                case 107: goto L375;
                case 108: goto L36f;
                case 109: goto L36f;
                case 110: goto L369;
                case 111: goto L363;
                case 112: goto L369;
                case 113: goto L35d;
                case 114: goto L357;
                case 115: goto L351;
                case 116: goto L34b;
                case 117: goto L345;
                case 118: goto L33f;
                case 119: goto L339;
                case 120: goto L333;
                case 121: goto L32d;
                case 122: goto L327;
                case 123: goto L321;
                case 124: goto L31b;
                case 125: goto L315;
                case 126: goto L30f;
                case 127: goto L309;
                case 128: goto L303;
                case 129: goto L2fd;
                case 130: goto L2f7;
                case 131: goto L2f1;
                case 132: goto L2eb;
                case 133: goto L2e5;
                case 134: goto L2df;
                case 135: goto L2df;
                case 136: goto L2d9;
                case 137: goto L2d3;
                case 138: goto L2cd;
                case 139: goto L2c7;
                case 140: goto L2c1;
                case 141: goto L2bb;
                case 142: goto L2b5;
                case 143: goto L2af;
                case 144: goto L2a9;
                case 145: goto L2a3;
                case 146: goto L29d;
                case 147: goto L297;
                case 148: goto L297;
                case 149: goto L291;
                case 150: goto L291;
                case 151: goto L28b;
                case 152: goto L285;
                case 153: goto L27f;
                case 154: goto L279;
                case 155: goto L273;
                case 156: goto L26d;
                case 157: goto L267;
                case 158: goto L261;
                case 159: goto L25b;
                case 160: goto L255;
                case 161: goto L24f;
                case 162: goto L249;
                default: goto L243;
            }
        L243:
            java.lang.String r13 = "<init>"
            r12[r11] = r13
            goto L409
        L249:
            java.lang.String r13 = "isNotNullOrNullableFunctionSupertype"
            r12[r11] = r13
            goto L409
        L24f:
            java.lang.String r13 = "isDeprecated"
            r12[r11] = r13
            goto L409
        L255:
            java.lang.String r13 = "isCloneable"
            r12[r11] = r13
            goto L409
        L25b:
            java.lang.String r13 = "isNonPrimitiveArray"
            r12[r11] = r13
            goto L409
        L261:
            java.lang.String r13 = "isKClass"
            r12[r11] = r13
            goto L409
        L267:
            java.lang.String r13 = "isThrowable"
            r12[r11] = r13
            goto L409
        L26d:
            java.lang.String r13 = "isThrowableOrNullableThrowable"
            r12[r11] = r13
            goto L409
        L273:
            java.lang.String r13 = "isIterableOrNullableIterable"
            r12[r11] = r13
            goto L409
        L279:
            java.lang.String r13 = "isMapOrNullableMap"
            r12[r11] = r13
            goto L409
        L27f:
            java.lang.String r13 = "isSetOrNullableSet"
            r12[r11] = r13
            goto L409
        L285:
            java.lang.String r13 = "isListOrNullableList"
            r12[r11] = r13
            goto L409
        L28b:
            java.lang.String r13 = "isCollectionOrNullableCollection"
            r12[r11] = r13
            goto L409
        L291:
            java.lang.String r13 = "isComparable"
            r12[r11] = r13
            goto L409
        L297:
            java.lang.String r13 = "isEnum"
            r12[r11] = r13
            goto L409
        L29d:
            java.lang.String r13 = "isMemberOfAny"
            r12[r11] = r13
            goto L409
        L2a3:
            java.lang.String r13 = "isBooleanOrSubtype"
            r12[r11] = r13
            goto L409
        L2a9:
            java.lang.String r13 = "isUnitOrNullableUnit"
            r12[r11] = r13
            goto L409
        L2af:
            java.lang.String r13 = "mayReturnNonUnitValue"
            r12[r11] = r13
            goto L409
        L2b5:
            java.lang.String r13 = "isUnit"
            r12[r11] = r13
            goto L409
        L2bb:
            java.lang.String r13 = "isDefaultBound"
            r12[r11] = r13
            goto L409
        L2c1:
            java.lang.String r13 = "isNullableAny"
            r12[r11] = r13
            goto L409
        L2c7:
            java.lang.String r13 = "isAnyOrNullableAny"
            r12[r11] = r13
            goto L409
        L2cd:
            java.lang.String r13 = "isNothingOrNullableNothing"
            r12[r11] = r13
            goto L409
        L2d3:
            java.lang.String r13 = "isNullableNothing"
            r12[r11] = r13
            goto L409
        L2d9:
            java.lang.String r13 = "isNothing"
            r12[r11] = r13
            goto L409
        L2df:
            java.lang.String r13 = "isConstructedFromGivenClassAndNotNullable"
            r12[r11] = r13
            goto L409
        L2e5:
            java.lang.String r13 = "isDoubleOrNullableDouble"
            r12[r11] = r13
            goto L409
        L2eb:
            java.lang.String r13 = "isUnsignedArrayType"
            r12[r11] = r13
            goto L409
        L2f1:
            java.lang.String r13 = "isULongArray"
            r12[r11] = r13
            goto L409
        L2f7:
            java.lang.String r13 = "isUIntArray"
            r12[r11] = r13
            goto L409
        L2fd:
            java.lang.String r13 = "isUShortArray"
            r12[r11] = r13
            goto L409
        L303:
            java.lang.String r13 = "isUByteArray"
            r12[r11] = r13
            goto L409
        L309:
            java.lang.String r13 = "isULong"
            r12[r11] = r13
            goto L409
        L30f:
            java.lang.String r13 = "isUInt"
            r12[r11] = r13
            goto L409
        L315:
            java.lang.String r13 = "isUShort"
            r12[r11] = r13
            goto L409
        L31b:
            java.lang.String r13 = "isUByte"
            r12[r11] = r13
            goto L409
        L321:
            java.lang.String r13 = "isDouble"
            r12[r11] = r13
            goto L409
        L327:
            java.lang.String r13 = "isFloatOrNullableFloat"
            r12[r11] = r13
            goto L409
        L32d:
            java.lang.String r13 = "isFloat"
            r12[r11] = r13
            goto L409
        L333:
            java.lang.String r13 = "isShort"
            r12[r11] = r13
            goto L409
        L339:
            java.lang.String r13 = "isLongOrNullableLong"
            r12[r11] = r13
            goto L409
        L33f:
            java.lang.String r13 = "isLong"
            r12[r11] = r13
            goto L409
        L345:
            java.lang.String r13 = "isByte"
            r12[r11] = r13
            goto L409
        L34b:
            java.lang.String r13 = "isInt"
            r12[r11] = r13
            goto L409
        L351:
            java.lang.String r13 = "isCharOrNullableChar"
            r12[r11] = r13
            goto L409
        L357:
            java.lang.String r13 = "isChar"
            r12[r11] = r13
            goto L409
        L35d:
            java.lang.String r13 = "isNumber"
            r12[r11] = r13
            goto L409
        L363:
            java.lang.String r13 = "isBooleanOrNullableBoolean"
            r12[r11] = r13
            goto L409
        L369:
            java.lang.String r13 = "isBoolean"
            r12[r11] = r13
            goto L409
        L36f:
            java.lang.String r13 = "isAny"
            r12[r11] = r13
            goto L409
        L375:
            java.lang.String r13 = "isSpecialClassWithNoSupertypes"
            r12[r11] = r13
            goto L409
        L37b:
            java.lang.String r13 = "isNotNullConstructedFromGivenClass"
            r12[r11] = r13
            goto L409
        L381:
            java.lang.String r13 = "classFqNameEquals"
            r12[r11] = r13
            goto L409
        L387:
            java.lang.String r13 = "isTypeConstructorForGivenClass"
            r12[r11] = r13
            goto L409
        L38d:
            java.lang.String r13 = "isConstructedFromGivenClass"
            r12[r11] = r13
            goto L409
        L393:
            java.lang.String r13 = "isPrimitiveClass"
            r12[r11] = r13
            goto L409
        L399:
            java.lang.String r13 = "isPrimitiveTypeOrNullablePrimitiveType"
            r12[r11] = r13
            goto L409
        L39f:
            java.lang.String r13 = "isPrimitiveType"
            r12[r11] = r13
            goto L409
        L3a5:
            java.lang.String r13 = "getPrimitiveArrayElementType"
            r12[r11] = r13
            goto L409
        L3ab:
            java.lang.String r13 = "isPrimitiveArray"
            r12[r11] = r13
            goto L409
        L3b1:
            java.lang.String r13 = "isArrayOrPrimitiveArray"
            r12[r11] = r13
            goto L409
        L3b6:
            java.lang.String r13 = "isArray"
            r12[r11] = r13
            goto L409
        L3bb:
            r12[r11] = r21
            goto L409
        L3be:
            r12[r11] = r20
            goto L409
        L3c1:
            java.lang.String r13 = "getPrimitiveArrayType"
            r12[r11] = r13
            goto L409
        L3c6:
            java.lang.String r13 = "getPrimitiveType"
            r12[r11] = r13
            goto L409
        L3cb:
            java.lang.String r13 = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType"
            r12[r11] = r13
            goto L409
        L3d0:
            r12[r11] = r19
            goto L409
        L3d3:
            java.lang.String r13 = "getElementTypeForUnsignedArray"
            r12[r11] = r13
            goto L409
        L3d8:
            java.lang.String r13 = "getArrayElementTypeOrNull"
            r12[r11] = r13
            goto L409
        L3dd:
            r12[r11] = r18
            goto L409
        L3e0:
            r12[r11] = r17
            goto L409
        L3e3:
            r12[r11] = r16
            goto L409
        L3e6:
            java.lang.String r13 = "getPrimitiveArrayClassDescriptor"
            r12[r11] = r13
            goto L409
        L3eb:
            java.lang.String r13 = "getPrimitiveClassDescriptor"
            r12[r11] = r13
            goto L409
        L3f0:
            r12[r11] = r15
            goto L409
        L3f3:
            r12[r11] = r14
            goto L409
        L3f6:
            java.lang.String r13 = "isUnderKotlinPackage"
            r12[r11] = r13
            goto L409
        L3fb:
            java.lang.String r13 = "isBuiltIn"
            r12[r11] = r13
            goto L409
        L400:
            java.lang.String r13 = "setPostponedBuiltinsModuleComputation"
            r12[r11] = r13
            goto L409
        L405:
            java.lang.String r13 = "setBuiltInsModule"
            r12[r11] = r13
        L409:
            java.lang.String r10 = java.lang.String.format(r10, r12)
            if (r0 == r9) goto L431
            if (r0 == r8) goto L431
            if (r0 == r7) goto L431
            if (r0 == r6) goto L431
            if (r0 == r5) goto L431
            if (r0 == r4) goto L431
            if (r0 == r3) goto L431
            if (r0 == r2) goto L431
            if (r0 == r1) goto L431
            switch(r0) {
                case 3: goto L431;
                case 4: goto L431;
                case 5: goto L431;
                case 6: goto L431;
                case 7: goto L431;
                case 8: goto L431;
                default: goto L422;
            }
        L422:
            switch(r0) {
                case 18: goto L431;
                case 19: goto L431;
                case 20: goto L431;
                case 21: goto L431;
                case 22: goto L431;
                case 23: goto L431;
                case 24: goto L431;
                case 25: goto L431;
                case 26: goto L431;
                case 27: goto L431;
                case 28: goto L431;
                case 29: goto L431;
                case 30: goto L431;
                case 31: goto L431;
                case 32: goto L431;
                case 33: goto L431;
                case 34: goto L431;
                case 35: goto L431;
                case 36: goto L431;
                case 37: goto L431;
                case 38: goto L431;
                case 39: goto L431;
                case 40: goto L431;
                case 41: goto L431;
                case 42: goto L431;
                case 43: goto L431;
                case 44: goto L431;
                case 45: goto L431;
                case 46: goto L431;
                default: goto L425;
            }
        L425:
            switch(r0) {
                case 48: goto L431;
                case 49: goto L431;
                case 50: goto L431;
                case 51: goto L431;
                case 52: goto L431;
                case 53: goto L431;
                default: goto L428;
            }
        L428:
            switch(r0) {
                case 55: goto L431;
                case 56: goto L431;
                case 57: goto L431;
                case 58: goto L431;
                case 59: goto L431;
                case 60: goto L431;
                case 61: goto L431;
                case 62: goto L431;
                case 63: goto L431;
                case 64: goto L431;
                case 65: goto L431;
                case 66: goto L431;
                case 67: goto L431;
                default: goto L42b;
            }
        L42b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r10)
            goto L436
        L431:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r10)
        L436:
            throw r0
    }

    public static boolean b(Ei.InterfaceC1072e r2, p087dj.d r3) {
            r0 = 0
            if (r2 == 0) goto L27
            if (r3 == 0) goto L21
            dj.f r0 = r2.getName()
            dj.f r1 = r3.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1f
            dj.d r2 = p151gj.h.g(r2)
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L1f
            r2 = 1
            return r2
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 104(0x68, float:1.46E-43)
            a(r2)
            throw r0
        L27:
            r2 = 103(0x67, float:1.44E-43)
            a(r2)
            throw r0
    }

    public static Bi.p s(Ei.InterfaceC1075h r3) {
            r0 = 0
            if (r3 == 0) goto L1d
            java.util.HashSet r1 = Bi.s.a.f1522b0
            dj.f r2 = r3.getName()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L1c
            java.util.HashMap r0 = Bi.s.a.f1526d0
            dj.d r3 = p151gj.h.g(r3)
            java.lang.Object r3 = r0.get(r3)
            Bi.p r3 = (Bi.p) r3
            return r3
        L1c:
            return r0
        L1d:
            r3 = 77
            a(r3)
            throw r0
    }

    public static Bi.p u(Ei.InterfaceC1072e r3) {
            r0 = 0
            if (r3 == 0) goto L1d
            java.util.HashSet r1 = Bi.s.a.f1520a0
            dj.f r2 = r3.getName()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L1c
            java.util.HashMap r0 = Bi.s.a.f1524c0
            dj.d r3 = p151gj.h.g(r3)
            java.lang.Object r3 = r0.get(r3)
            Bi.p r3 = (Bi.p) r3
            return r3
        L1c:
            return r0
        L1d:
            r3 = 76
            a(r3)
            throw r0
    }

    public static boolean y(p426uj.AbstractC6333z r1) {
            if (r1 == 0) goto L9
            dj.d r0 = Bi.s.a.f1519a
            boolean r1 = B(r1, r0)
            return r1
        L9:
            r1 = 139(0x8b, float:1.95E-43)
            a(r1)
            r1 = 0
            throw r1
    }

    public static boolean z(p426uj.AbstractC6333z r1) {
            if (r1 == 0) goto L9
            dj.d r0 = Bi.s.a.f1529g
            boolean r1 = B(r1, r0)
            return r1
        L9:
            r1 = 88
            a(r1)
            r1 = 0
            throw r1
    }

    public final void c(boolean r11) {
            r10 = this;
            Hi.N r0 = new Hi.N
            dj.f r1 = Bi.m.f1460e
            java.lang.String r2 = "moduleName"
            kotlin.jvm.internal.l.g(r1, r2)
            tj.c r4 = r10.f1464d
            r2 = 48
            r0.<init>(r1, r4, r10, r2)
            r10.f1461a = r0
            Bi.b$a r1 = Bi.b.f1448a
            r1.getClass()
            java.lang.Object r1 = Bi.b.a.f1450b
            java.lang.Object r1 = r1.getValue()
            r3 = r1
            Bi.b r3 = (Bi.b) r3
            Hi.N r5 = r10.f1461a
            java.lang.Iterable r6 = r10.m()
            Gi.c r7 = r10.q()
            Gi.a r8 = r10.d()
            r9 = r11
            Ei.M r11 = r3.a(r4, r5, r6, r7, r8, r9)
            r0.f6409h = r11
            Hi.N r10 = r10.f1461a
            Hi.N[] r11 = new Hi.N[]{r10}
            r10.getClass()
            java.util.List r11 = p042bi.n.m0(r11)
            Hi.K r0 = new Hi.K
            r1 = 0
            r0.<init>(r11, r1)
            r10.f6408g = r0
            return
    }

    public Gi.a d() {
            r0 = this;
            Gi.a$a r0 = Gi.a.C0059a.f5507a
            return r0
    }

    public final p426uj.H e() {
            r1 = this;
            java.lang.String r0 = "Any"
            Ei.e r1 = r1.k(r0)
            uj.H r1 = r1.m()
            if (r1 == 0) goto Ld
            return r1
        Ld:
            r1 = 51
            a(r1)
            r1 = 0
            throw r1
    }

    public final p426uj.AbstractC6333z f(p426uj.AbstractC6333z r3) {
            r2 = this;
            if (r3 == 0) goto L1d
            uj.z r2 = r2.g(r3)
            if (r2 == 0) goto L9
            return r2
        L9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "not array: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L1d:
            r2 = 68
            a(r2)
            r2 = 0
            throw r2
    }

    public final p426uj.AbstractC6333z g(p426uj.AbstractC6333z r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L92
            boolean r1 = z(r4)
            r2 = 0
            if (r1 == 0) goto L26
            java.util.List r3 = r4.y()
            int r3 = r3.size()
            r1 = 1
            if (r3 == r1) goto L17
            goto L91
        L17:
            java.util.List r3 = r4.y()
            java.lang.Object r3 = r3.get(r2)
            uj.d0 r3 = (p426uj.d0) r3
            uj.z r3 = r3.getType()
            return r3
        L26:
            uj.o0 r4 = p426uj.m0.g(r4, r2)
            tj.i<Bi.m$a> r3 = r3.f1462b
            java.lang.Object r3 = r3.invoke()
            Bi.m$a r3 = (Bi.m.a) r3
            java.util.HashMap r3 = r3.f1466b
            java.lang.Object r3 = r3.get(r4)
            uj.z r3 = (p426uj.AbstractC6333z) r3
            if (r3 == 0) goto L3d
            return r3
        L3d:
            int r3 = p151gj.h.f58874a
            uj.Y r3 = r4.n0()
            Ei.h r3 = r3.d()
            if (r3 != 0) goto L4b
            r3 = r0
            goto L4f
        L4b:
            Ei.D r3 = p151gj.h.e(r3)
        L4f:
            if (r3 == 0) goto L91
            uj.Y r4 = r4.n0()
            Ei.h r4 = r4.d()
            if (r4 != 0) goto L5d
        L5b:
            r3 = r0
            goto L8e
        L5d:
            java.util.Set<dj.f> r1 = Bi.w.f1548a
            dj.f r1 = r4.getName()
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r1, r2)
            java.util.LinkedHashSet r2 = Bi.w.f1552e
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L71
            goto L5b
        L71:
            dj.b r4 = p232kj.d.f(r4)
            if (r4 != 0) goto L78
            goto L5b
        L78:
            java.util.HashMap<dj.b, dj.b> r1 = Bi.w.f1550c
            java.lang.Object r4 = r1.get(r4)
            dj.b r4 = (p087dj.b) r4
            if (r4 != 0) goto L83
            goto L5b
        L83:
            Ei.e r3 = Ei.C1087u.a(r3, r4)
            if (r3 != 0) goto L8a
            goto L5b
        L8a:
            uj.H r3 = r3.m()
        L8e:
            if (r3 == 0) goto L91
            return r3
        L91:
            return r0
        L92:
            r3 = 70
            a(r3)
            throw r0
    }

    public final p426uj.H h(p426uj.p0 r2, p426uj.AbstractC6333z r3, Fi.g r4) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L23
            if (r3 == 0) goto L1d
            uj.f0 r0 = new uj.f0
            r0.<init>(r3, r2)
            java.util.List r2 = java.util.Collections.singletonList(r0)
            uj.W r3 = Gj.p.i(r4)
            java.lang.String r4 = "Array"
            Ei.e r1 = r1.k(r4)
            uj.H r1 = p426uj.C.b(r3, r1, r2)
            return r1
        L1d:
            r1 = 79
            a(r1)
            throw r0
        L23:
            r1 = 78
            a(r1)
            throw r0
    }

    public final p426uj.H i(p426uj.p0 r2, p426uj.o0 r3) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L12
            if (r3 == 0) goto Lc
            Fi.g$a$a r0 = Fi.g.a.f4448a
            uj.H r1 = r1.h(r2, r3, r0)
            return r1
        Lc:
            r1 = 83
            a(r1)
            throw r0
        L12:
            r1 = 82
            a(r1)
            throw r0
    }

    public final Ei.InterfaceC1072e j(p087dj.c r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L16
            Hi.N r2 = r2.l()
            Mi.c r1 = Mi.c.FROM_BUILTINS
            Ei.e r2 = Bj.a.n(r2, r3, r1)
            if (r2 == 0) goto L10
            return r2
        L10:
            r2 = 13
            a(r2)
            throw r0
        L16:
            r2 = 12
            a(r2)
            throw r0
    }

    public final Ei.InterfaceC1072e k(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto L11
            dj.f r1 = p087dj.f.o(r1)
            tj.g<dj.f, Ei.e> r0 = r0.f1463c
            tj.c$k r0 = (tj.c.k) r0
            java.lang.Object r0 = r0.invoke(r1)
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            return r0
        L11:
            r0 = 14
            a(r0)
            r0 = 0
            throw r0
    }

    public final Hi.N l() {
            r1 = this;
            Hi.N r0 = r1.f1461a
            r0.getClass()
            Hi.N r1 = r1.f1461a
            if (r1 == 0) goto La
            return r1
        La:
            r1 = 7
            a(r1)
            r1 = 0
            throw r1
    }

    public java.lang.Iterable<Gi.b> m() {
            r2 = this;
            Ci.a r0 = new Ci.a
            tj.c r1 = r2.f1464d
            Hi.N r2 = r2.l()
            r0.<init>(r1, r2)
            java.util.List r2 = java.util.Collections.singletonList(r0)
            if (r2 == 0) goto L12
            return r2
        L12:
            r2 = 5
            a(r2)
            r2 = 0
            throw r2
    }

    public final p426uj.H n() {
            r0 = this;
            uj.H r0 = r0.p()
            if (r0 == 0) goto L7
            return r0
        L7:
            r0 = 53
            a(r0)
            r0 = 0
            throw r0
    }

    public final p426uj.H o() {
            r1 = this;
            java.lang.String r0 = "Nothing"
            Ei.e r1 = r1.k(r0)
            uj.H r1 = r1.m()
            if (r1 == 0) goto Ld
            return r1
        Ld:
            r1 = 49
            a(r1)
            r1 = 0
            throw r1
    }

    public final p426uj.H p() {
            r1 = this;
            uj.H r1 = r1.e()
            r0 = 1
            uj.H r1 = r1.O0(r0)
            if (r1 == 0) goto Lc
            return r1
        Lc:
            r1 = 52
            a(r1)
            r1 = 0
            throw r1
    }

    public Gi.c q() {
            r0 = this;
            Gi.c$b r0 = Gi.c.b.f5509a
            return r0
    }

    public final p426uj.H r(Bi.p r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L1c
            tj.i<Bi.m$a> r1 = r1.f1462b
            java.lang.Object r1 = r1.invoke()
            Bi.m$a r1 = (Bi.m.a) r1
            java.util.EnumMap r1 = r1.f1465a
            java.lang.Object r1 = r1.get(r2)
            uj.H r1 = (p426uj.H) r1
            if (r1 == 0) goto L16
            return r1
        L16:
            r1 = 74
            a(r1)
            throw r0
        L1c:
            r1 = 73
            a(r1)
            throw r0
    }

    public final p426uj.H t(Bi.p r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L1c
            dj.f r2 = r2.p()
            java.lang.String r2 = r2.e()
            Ei.e r1 = r1.k(r2)
            uj.H r1 = r1.m()
            if (r1 == 0) goto L16
            return r1
        L16:
            r1 = 55
            a(r1)
            throw r0
        L1c:
            r1 = 54
            a(r1)
            throw r0
    }

    public final p426uj.H v() {
            r1 = this;
            java.lang.String r0 = "String"
            Ei.e r1 = r1.k(r0)
            uj.H r1 = r1.m()
            if (r1 == 0) goto Ld
            return r1
        Ld:
            r1 = 66
            a(r1)
            r1 = 0
            throw r1
    }

    public final Ei.InterfaceC1072e w(int r4) {
            r3 = this;
            dj.c r0 = Bi.s.f1482f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            Ci.f$d r2 = Ci.f.d.f2189c
            java.lang.String r2 = r2.f2185b
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            dj.f r4 = p087dj.f.o(r4)
            dj.c r4 = r0.a(r4)
            Ei.e r3 = r3.j(r4)
            return r3
    }

    public final p426uj.H x() {
            r1 = this;
            java.lang.String r0 = "Unit"
            Ei.e r1 = r1.k(r0)
            uj.H r1 = r1.m()
            if (r1 == 0) goto Ld
            return r1
        Ld:
            r1 = 65
            a(r1)
            r1 = 0
            throw r1
    }
}
