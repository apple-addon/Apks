package p151gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.List<p151gj.i> f58876d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p151gj.l f58877e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final gj.l.a f58878f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vj.g.a f58879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vj.e.a f58880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vj.d.a f58881c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements vj.d.a {
        public static /* synthetic */ void b(int r3) {
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                if (r3 == r2) goto Lc
                java.lang.String r3 = "a"
                r0[r1] = r3
                goto L10
            Lc:
                java.lang.String r3 = "b"
                r0[r1] = r3
            L10:
                java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1"
                r0[r2] = r3
                r3 = 2
                java.lang.String r1 = "equals"
                r0[r3] = r1
                java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r3 = java.lang.String.format(r3, r0)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r3)
                throw r0
        }

        @Override // vj.d.a
        public final boolean a(p426uj.Y r1, p426uj.Y r2) {
                r0 = this;
                r0 = 0
                if (r1 == 0) goto Lf
                if (r2 == 0) goto La
                boolean r0 = r1.equals(r2)
                return r0
            La:
                r1 = 1
                b(r1)
                throw r0
            Lf:
                r1 = 0
                b(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58882a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f58883b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f58884c = null;

        static {
                Ei.B[] r0 = Ei.B.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                gj.l.b.f58884c = r0
                r1 = 1
                Ei.B r2 = Ei.B.FINAL     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = gj.l.b.f58884c     // Catch: java.lang.NoSuchFieldError -> L1d
                Ei.B r3 = Ei.B.SEALED     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                r2 = 3
                int[] r3 = gj.l.b.f58884c     // Catch: java.lang.NoSuchFieldError -> L28
                Ei.B r4 = Ei.B.OPEN     // Catch: java.lang.NoSuchFieldError -> L28
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r3 = gj.l.b.f58884c     // Catch: java.lang.NoSuchFieldError -> L33
                Ei.B r4 = Ei.B.ABSTRACT     // Catch: java.lang.NoSuchFieldError -> L33
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r5 = 4
                r3[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                gj.l$c$a[] r3 = gj.l.c.a.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                gj.l.b.f58883b = r3
                gj.l$c$a r4 = gj.l.c.a.OVERRIDABLE     // Catch: java.lang.NoSuchFieldError -> L44
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r3[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                int[] r3 = gj.l.b.f58883b     // Catch: java.lang.NoSuchFieldError -> L4e
                gj.l$c$a r4 = gj.l.c.a.CONFLICT     // Catch: java.lang.NoSuchFieldError -> L4e
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r3[r4] = r0     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r3 = gj.l.b.f58883b     // Catch: java.lang.NoSuchFieldError -> L58
                gj.l$c$a r4 = gj.l.c.a.INCOMPATIBLE     // Catch: java.lang.NoSuchFieldError -> L58
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L58
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L58
            L58:
                gj.i$b[] r3 = gj.i.b.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                gj.l.b.f58882a = r3
                gj.i$b r4 = gj.i.b.OVERRIDABLE     // Catch: java.lang.NoSuchFieldError -> L69
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L69
                r3[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L69
            L69:
                int[] r1 = gj.l.b.f58882a     // Catch: java.lang.NoSuchFieldError -> L73
                gj.i$b r3 = gj.i.b.INCOMPATIBLE     // Catch: java.lang.NoSuchFieldError -> L73
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L73
                r1[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L73
            L73:
                int[] r0 = gj.l.b.f58882a     // Catch: java.lang.NoSuchFieldError -> L7d
                gj.i$b r1 = gj.i.b.UNKNOWN     // Catch: java.lang.NoSuchFieldError -> L7d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7d
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L7d
            L7d:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final gj.l.c f58885c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final gj.l.c.a f58886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f58887b;

        /* JADX INFO: compiled from: MusicApp */
        public static final enum a extends java.lang.Enum<gj.l.c.a> {
            private static final /* synthetic */ gj.l.c.a[] $VALUES = null;
            public static final gj.l.c.a CONFLICT = null;
            public static final gj.l.c.a INCOMPATIBLE = null;
            public static final gj.l.c.a OVERRIDABLE = null;

            static {
                    gj.l$c$a r0 = new gj.l$c$a
                    java.lang.String r1 = "OVERRIDABLE"
                    r2 = 0
                    r0.<init>(r1, r2)
                    gj.l.c.a.OVERRIDABLE = r0
                    gj.l$c$a r1 = new gj.l$c$a
                    java.lang.String r2 = "INCOMPATIBLE"
                    r3 = 1
                    r1.<init>(r2, r3)
                    gj.l.c.a.INCOMPATIBLE = r1
                    gj.l$c$a r2 = new gj.l$c$a
                    java.lang.String r3 = "CONFLICT"
                    r4 = 2
                    r2.<init>(r3, r4)
                    gj.l.c.a.CONFLICT = r2
                    gj.l$c$a[] r0 = new gj.l.c.a[]{r0, r1, r2}
                    gj.l.c.a.$VALUES = r0
                    return
            }

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static gj.l.c.a valueOf(java.lang.String r1) {
                    java.lang.Class<gj.l$c$a> r0 = gj.l.c.a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    gj.l$c$a r1 = (gj.l.c.a) r1
                    return r1
            }

            public static gj.l.c.a[] values() {
                    gj.l$c$a[] r0 = gj.l.c.a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    gj.l$c$a[] r0 = (gj.l.c.a[]) r0
                    return r0
            }
        }

        static {
                gj.l$c r0 = new gj.l$c
                gj.l$c$a r1 = gj.l.c.a.OVERRIDABLE
                java.lang.String r2 = "SUCCESS"
                r0.<init>(r1, r2)
                gj.l.c.f58885c = r0
                return
        }

        public c(gj.l.c.a r1, java.lang.String r2) {
                r0 = this;
                if (r1 == 0) goto La
                r0.<init>()
                r0.f58886a = r1
                r0.f58887b = r2
                return
            La:
                r0 = 3
                a(r0)
                r0 = 0
                throw r0
        }

        public static /* synthetic */ void a(int r10) {
                r0 = 4
                r1 = 3
                r2 = 2
                r3 = 1
                if (r10 == r3) goto Lf
                if (r10 == r2) goto Lf
                if (r10 == r1) goto Lf
                if (r10 == r0) goto Lf
                java.lang.String r4 = "@NotNull method %s.%s must not return null"
                goto L11
            Lf:
                java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            L11:
                if (r10 == r3) goto L1b
                if (r10 == r2) goto L1b
                if (r10 == r1) goto L1b
                if (r10 == r0) goto L1b
                r5 = r2
                goto L1c
            L1b:
                r5 = r1
            L1c:
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "success"
                java.lang.String r7 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo"
                r8 = 0
                if (r10 == r3) goto L31
                if (r10 == r2) goto L31
                if (r10 == r1) goto L2e
                if (r10 == r0) goto L31
                r5[r8] = r7
                goto L35
            L2e:
                r5[r8] = r6
                goto L35
            L31:
                java.lang.String r9 = "debugMessage"
                r5[r8] = r9
            L35:
                switch(r10) {
                    case 1: goto L45;
                    case 2: goto L45;
                    case 3: goto L45;
                    case 4: goto L45;
                    case 5: goto L40;
                    case 6: goto L3b;
                    default: goto L38;
                }
            L38:
                r5[r3] = r6
                goto L47
            L3b:
                java.lang.String r6 = "getDebugMessage"
                r5[r3] = r6
                goto L47
            L40:
                java.lang.String r6 = "getResult"
                r5[r3] = r6
                goto L47
            L45:
                r5[r3] = r7
            L47:
                if (r10 == r3) goto L5a
                if (r10 == r2) goto L55
                if (r10 == r1) goto L50
                if (r10 == r0) goto L50
                goto L5e
            L50:
                java.lang.String r6 = "<init>"
                r5[r2] = r6
                goto L5e
            L55:
                java.lang.String r6 = "conflict"
                r5[r2] = r6
                goto L5e
            L5a:
                java.lang.String r6 = "incompatible"
                r5[r2] = r6
            L5e:
                java.lang.String r4 = java.lang.String.format(r4, r5)
                if (r10 == r3) goto L70
                if (r10 == r2) goto L70
                if (r10 == r1) goto L70
                if (r10 == r0) goto L70
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                r10.<init>(r4)
                goto L75
            L70:
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
                r10.<init>(r4)
            L75:
                throw r10
        }

        public static gj.l.c c(java.lang.String r2) {
                gj.l$c r0 = new gj.l$c
                gj.l$c$a r1 = gj.l.c.a.INCOMPATIBLE
                r0.<init>(r1, r2)
                return r0
        }

        public final gj.l.c.a b() {
                r0 = this;
                gj.l$c$a r0 = r0.f58886a
                if (r0 == 0) goto L5
                return r0
            L5:
                r0 = 5
                a(r0)
                r0 = 0
                throw r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                gj.l$c$a r1 = r2.f58886a
                r0.append(r1)
                java.lang.String r1 = ": "
                r0.append(r1)
                java.lang.String r2 = r2.f58887b
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            java.lang.Class<gj.i> r0 = p151gj.i.class
            java.lang.ClassLoader r1 = r0.getClassLoader()
            java.util.ServiceLoader r0 = java.util.ServiceLoader.load(r0, r1)
            java.util.List r0 = p042bi.v.M0(r0)
            p151gj.l.f58876d = r0
            gj.l$a r0 = new gj.l$a
            r0.<init>()
            p151gj.l.f58878f = r0
            gj.l r1 = new gj.l
            vj.g$a r2 = vj.g.a.f77905a
            vj.e$a r3 = vj.e.a.f77904b
            r1.<init>(r0, r2, r3)
            p151gj.l.f58877e = r1
            return
    }

    public l(vj.d.a r2, vj.g.a r3, vj.e.a r4) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L1b
            if (r3 == 0) goto L16
            if (r4 == 0) goto L11
            r1.<init>()
            r1.f58881c = r2
            r1.f58879a = r3
            r1.f58880b = r4
            return
        L11:
            r1 = 7
            a(r1)
            throw r0
        L16:
            r1 = 6
            a(r1)
            throw r0
        L1b:
            r1 = 5
            a(r1)
            throw r0
    }

    public static /* synthetic */ void a(int r25) {
            r0 = r25
            r1 = 43
            r2 = 42
            r3 = 101(0x65, float:1.42E-43)
            r4 = 96
            r5 = 93
            r6 = 21
            r7 = 16
            r8 = 12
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
                case 24: goto L35;
                case 25: goto L35;
                case 26: goto L35;
                case 27: goto L35;
                default: goto L29;
            }
        L29:
            switch(r0) {
                case 30: goto L35;
                case 31: goto L35;
                case 32: goto L35;
                case 33: goto L35;
                case 34: goto L35;
                case 35: goto L35;
                case 36: goto L35;
                case 37: goto L35;
                default: goto L2c;
            }
        L2c:
            switch(r0) {
                case 78: goto L35;
                case 79: goto L35;
                case 80: goto L35;
                case 81: goto L35;
                case 82: goto L35;
                default: goto L2f;
            }
        L2f:
            switch(r0) {
                case 88: goto L35;
                case 89: goto L35;
                case 90: goto L35;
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
                case 24: goto L58;
                case 25: goto L58;
                case 26: goto L58;
                case 27: goto L58;
                default: goto L4d;
            }
        L4d:
            switch(r0) {
                case 30: goto L58;
                case 31: goto L58;
                case 32: goto L58;
                case 33: goto L58;
                case 34: goto L58;
                case 35: goto L58;
                case 36: goto L58;
                case 37: goto L58;
                default: goto L50;
            }
        L50:
            switch(r0) {
                case 78: goto L58;
                case 79: goto L58;
                case 80: goto L58;
                case 81: goto L58;
                case 82: goto L58;
                default: goto L53;
            }
        L53:
            switch(r0) {
                case 88: goto L58;
                case 89: goto L58;
                case 90: goto L58;
                default: goto L56;
            }
        L56:
            r12 = 3
            goto L59
        L58:
            r12 = r11
        L59:
            java.lang.Object[] r12 = new java.lang.Object[r12]
            java.lang.String r13 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil"
            r14 = 0
            switch(r0) {
                case 1: goto L155;
                case 2: goto L150;
                case 3: goto L61;
                case 4: goto L14b;
                case 5: goto L146;
                case 6: goto L61;
                case 7: goto L155;
                case 8: goto L141;
                case 9: goto L141;
                case 10: goto L13c;
                case 11: goto L139;
                case 12: goto L139;
                case 13: goto L134;
                case 14: goto L12f;
                case 15: goto L12a;
                case 16: goto L139;
                case 17: goto L12a;
                case 18: goto L125;
                case 19: goto L120;
                case 20: goto L11b;
                case 21: goto L139;
                case 22: goto L120;
                case 23: goto L11b;
                case 24: goto L139;
                case 25: goto L139;
                case 26: goto L139;
                case 27: goto L139;
                case 28: goto L120;
                case 29: goto L11b;
                case 30: goto L139;
                case 31: goto L139;
                case 32: goto L139;
                case 33: goto L139;
                case 34: goto L139;
                case 35: goto L139;
                case 36: goto L139;
                case 37: goto L139;
                case 38: goto L120;
                case 39: goto L11b;
                case 40: goto L116;
                case 41: goto L111;
                case 42: goto L139;
                case 43: goto L139;
                case 44: goto L10c;
                case 45: goto L107;
                case 46: goto L102;
                case 47: goto Lfd;
                case 48: goto Lf7;
                case 49: goto L102;
                case 50: goto Lf1;
                case 51: goto Leb;
                case 52: goto Le5;
                case 53: goto Ldf;
                case 54: goto Ld9;
                case 55: goto Ld3;
                case 56: goto Lcd;
                case 57: goto Lc7;
                case 58: goto Lc1;
                case 59: goto Ldf;
                case 60: goto Ld9;
                case 61: goto Lbb;
                case 62: goto Ldf;
                case 63: goto Lbb;
                case 64: goto Ld9;
                case 65: goto Lb5;
                case 66: goto Laf;
                case 67: goto Lb5;
                case 68: goto Laf;
                case 69: goto La9;
                case 70: goto La3;
                case 71: goto Lb5;
                case 72: goto L9d;
                case 73: goto Laf;
                case 74: goto L97;
                case 75: goto L102;
                case 76: goto L91;
                case 77: goto L8b;
                case 78: goto L139;
                case 79: goto L139;
                case 80: goto L139;
                case 81: goto L139;
                case 82: goto L139;
                case 83: goto L91;
                case 84: goto Ldf;
                case 85: goto Ld9;
                case 86: goto La3;
                case 87: goto Ldf;
                case 88: goto L139;
                case 89: goto L139;
                case 90: goto L139;
                case 91: goto La3;
                case 92: goto L85;
                case 93: goto L139;
                case 94: goto Ldf;
                case 95: goto L7f;
                case 96: goto L139;
                case 97: goto L79;
                case 98: goto L73;
                case 99: goto L8b;
                case 100: goto L6d;
                case 101: goto L139;
                case 102: goto L79;
                case 103: goto L73;
                case 104: goto Ld9;
                case 105: goto L67;
                case 106: goto L67;
                case 107: goto La3;
                default: goto L61;
            }
        L61:
            java.lang.String r15 = "kotlinTypeRefiner"
            r12[r14] = r15
            goto L159
        L67:
            java.lang.String r15 = "memberDescriptor"
            r12[r14] = r15
            goto L159
        L6d:
            java.lang.String r15 = "onConflict"
            r12[r14] = r15
            goto L159
        L73:
            java.lang.String r15 = "extractFrom"
            r12[r14] = r15
            goto L159
        L79:
            java.lang.String r15 = "overrider"
            r12[r14] = r15
            goto L159
        L7f:
            java.lang.String r15 = "toFilter"
            r12[r14] = r15
            goto L159
        L85:
            java.lang.String r15 = "classModality"
            r12[r14] = r15
            goto L159
        L8b:
            java.lang.String r15 = "descriptorByHandle"
            r12[r14] = r15
            goto L159
        L91:
            java.lang.String r15 = "overridables"
            r12[r14] = r15
            goto L159
        L97:
            java.lang.String r15 = "bReturnType"
            r12[r14] = r15
            goto L159
        L9d:
            java.lang.String r15 = "aReturnType"
            r12[r14] = r15
            goto L159
        La3:
            java.lang.String r15 = "descriptors"
            r12[r14] = r15
            goto L159
        La9:
            java.lang.String r15 = "candidate"
            r12[r14] = r15
            goto L159
        Laf:
            java.lang.String r15 = "b"
            r12[r14] = r15
            goto L159
        Lb5:
            java.lang.String r15 = "a"
            r12[r14] = r15
            goto L159
        Lbb:
            java.lang.String r15 = "notOverridden"
            r12[r14] = r15
            goto L159
        Lc1:
            java.lang.String r15 = "descriptorsFromSuper"
            r12[r14] = r15
            goto L159
        Lc7:
            java.lang.String r15 = "fromCurrent"
            r12[r14] = r15
            goto L159
        Lcd:
            java.lang.String r15 = "fromSuper"
            r12[r14] = r15
            goto L159
        Ld3:
            java.lang.String r15 = "overriding"
            r12[r14] = r15
            goto L159
        Ld9:
            java.lang.String r15 = "strategy"
            r12[r14] = r15
            goto L159
        Ldf:
            java.lang.String r15 = "current"
            r12[r14] = r15
            goto L159
        Le5:
            java.lang.String r15 = "membersFromCurrent"
            r12[r14] = r15
            goto L159
        Leb:
            java.lang.String r15 = "membersFromSupertypes"
            r12[r14] = r15
            goto L159
        Lf1:
            java.lang.String r15 = "name"
            r12[r14] = r15
            goto L159
        Lf7:
            java.lang.String r15 = "subTypeParameter"
            r12[r14] = r15
            goto L159
        Lfd:
            java.lang.String r15 = "superTypeParameter"
            r12[r14] = r15
            goto L159
        L102:
            java.lang.String r15 = "typeCheckerState"
            r12[r14] = r15
            goto L159
        L107:
            java.lang.String r15 = "typeInSub"
            r12[r14] = r15
            goto L159
        L10c:
            java.lang.String r15 = "typeInSuper"
            r12[r14] = r15
            goto L159
        L111:
            java.lang.String r15 = "secondParameters"
            r12[r14] = r15
            goto L159
        L116:
            java.lang.String r15 = "firstParameters"
            r12[r14] = r15
            goto L159
        L11b:
            java.lang.String r15 = "subDescriptor"
            r12[r14] = r15
            goto L159
        L120:
            java.lang.String r15 = "superDescriptor"
            r12[r14] = r15
            goto L159
        L125:
            java.lang.String r15 = "result"
            r12[r14] = r15
            goto L159
        L12a:
            java.lang.String r15 = "descriptor"
            r12[r14] = r15
            goto L159
        L12f:
            java.lang.String r15 = "g"
            r12[r14] = r15
            goto L159
        L134:
            java.lang.String r15 = "f"
            r12[r14] = r15
            goto L159
        L139:
            r12[r14] = r13
            goto L159
        L13c:
            java.lang.String r15 = "transformFirst"
            r12[r14] = r15
            goto L159
        L141:
            java.lang.String r15 = "candidateSet"
            r12[r14] = r15
            goto L159
        L146:
            java.lang.String r15 = "axioms"
            r12[r14] = r15
            goto L159
        L14b:
            java.lang.String r15 = "equalityAxioms"
            r12[r14] = r15
            goto L159
        L150:
            java.lang.String r15 = "customSubtype"
            r12[r14] = r15
            goto L159
        L155:
            java.lang.String r15 = "kotlinTypePreparator"
            r12[r14] = r15
        L159:
            java.lang.String r14 = "filterOverrides"
            java.lang.String r15 = "getOverriddenDeclarations"
            java.lang.String r16 = "isOverridableBy"
            java.lang.String r17 = "isOverridableByWithoutExternalConditions"
            java.lang.String r18 = "createTypeCheckerState"
            java.lang.String r19 = "selectMostSpecificMember"
            java.lang.String r20 = "determineModalityForFakeOverride"
            java.lang.String r21 = "getMinimalModality"
            java.lang.String r22 = "filterVisibleFakeOverrides"
            java.lang.String r23 = "extractMembersOverridableInBothWays"
            r24 = 1
            if (r0 == r9) goto L1ab
            if (r0 == r8) goto L1ab
            if (r0 == r7) goto L1a8
            if (r0 == r6) goto L1a5
            if (r0 == r5) goto L1a2
            if (r0 == r4) goto L19f
            if (r0 == r3) goto L19c
            if (r0 == r2) goto L199
            if (r0 == r1) goto L199
            switch(r0) {
                case 24: goto L1a5;
                case 25: goto L1a5;
                case 26: goto L1a5;
                case 27: goto L1a5;
                default: goto L184;
            }
        L184:
            switch(r0) {
                case 30: goto L196;
                case 31: goto L196;
                case 32: goto L196;
                case 33: goto L196;
                case 34: goto L196;
                case 35: goto L196;
                case 36: goto L196;
                case 37: goto L196;
                default: goto L187;
            }
        L187:
            switch(r0) {
                case 78: goto L193;
                case 79: goto L193;
                case 80: goto L193;
                case 81: goto L193;
                case 82: goto L193;
                default: goto L18a;
            }
        L18a:
            switch(r0) {
                case 88: goto L190;
                case 89: goto L190;
                case 90: goto L190;
                default: goto L18d;
            }
        L18d:
            r12[r24] = r13
            goto L1ad
        L190:
            r12[r24] = r20
            goto L1ad
        L193:
            r12[r24] = r19
            goto L1ad
        L196:
            r12[r24] = r17
            goto L1ad
        L199:
            r12[r24] = r18
            goto L1ad
        L19c:
            r12[r24] = r23
            goto L1ad
        L19f:
            r12[r24] = r22
            goto L1ad
        L1a2:
            r12[r24] = r21
            goto L1ad
        L1a5:
            r12[r24] = r16
            goto L1ad
        L1a8:
            r12[r24] = r15
            goto L1ad
        L1ab:
            r12[r24] = r14
        L1ad:
            switch(r0) {
                case 1: goto L249;
                case 2: goto L249;
                case 3: goto L244;
                case 4: goto L244;
                case 5: goto L23f;
                case 6: goto L23f;
                case 7: goto L23f;
                case 8: goto L23a;
                case 9: goto L237;
                case 10: goto L237;
                case 11: goto L24d;
                case 12: goto L24d;
                case 13: goto L232;
                case 14: goto L232;
                case 15: goto L22f;
                case 16: goto L24d;
                case 17: goto L22a;
                case 18: goto L22a;
                case 19: goto L227;
                case 20: goto L227;
                case 21: goto L24d;
                case 22: goto L227;
                case 23: goto L227;
                case 24: goto L24d;
                case 25: goto L24d;
                case 26: goto L24d;
                case 27: goto L24d;
                case 28: goto L224;
                case 29: goto L224;
                case 30: goto L24d;
                case 31: goto L24d;
                case 32: goto L24d;
                case 33: goto L24d;
                case 34: goto L24d;
                case 35: goto L24d;
                case 36: goto L24d;
                case 37: goto L24d;
                case 38: goto L21f;
                case 39: goto L21f;
                case 40: goto L21c;
                case 41: goto L21c;
                case 42: goto L24d;
                case 43: goto L24d;
                case 44: goto L217;
                case 45: goto L217;
                case 46: goto L217;
                case 47: goto L212;
                case 48: goto L212;
                case 49: goto L212;
                case 50: goto L20d;
                case 51: goto L20d;
                case 52: goto L20d;
                case 53: goto L20d;
                case 54: goto L20d;
                case 55: goto L208;
                case 56: goto L208;
                case 57: goto L203;
                case 58: goto L203;
                case 59: goto L203;
                case 60: goto L203;
                case 61: goto L1fe;
                case 62: goto L1f9;
                case 63: goto L1f9;
                case 64: goto L1f9;
                case 65: goto L1f4;
                case 66: goto L1f4;
                case 67: goto L1ee;
                case 68: goto L1ee;
                case 69: goto L1e8;
                case 70: goto L1e8;
                case 71: goto L1e2;
                case 72: goto L1e2;
                case 73: goto L1e2;
                case 74: goto L1e2;
                case 75: goto L1e2;
                case 76: goto L1de;
                case 77: goto L1de;
                case 78: goto L24d;
                case 79: goto L24d;
                case 80: goto L24d;
                case 81: goto L24d;
                case 82: goto L24d;
                case 83: goto L1d8;
                case 84: goto L1d8;
                case 85: goto L1d8;
                case 86: goto L1d4;
                case 87: goto L1d4;
                case 88: goto L24d;
                case 89: goto L24d;
                case 90: goto L24d;
                case 91: goto L1d0;
                case 92: goto L1d0;
                case 93: goto L24d;
                case 94: goto L1cc;
                case 95: goto L1cc;
                case 96: goto L24d;
                case 97: goto L1c8;
                case 98: goto L1c8;
                case 99: goto L1c8;
                case 100: goto L1c8;
                case 101: goto L24d;
                case 102: goto L1c8;
                case 103: goto L1c8;
                case 104: goto L1c8;
                case 105: goto L1c2;
                case 106: goto L1bc;
                case 107: goto L1b6;
                default: goto L1b0;
            }
        L1b0:
            java.lang.String r13 = "createWithTypeRefiner"
            r12[r11] = r13
            goto L24d
        L1b6:
            java.lang.String r13 = "findMaxVisibility"
            r12[r11] = r13
            goto L24d
        L1bc:
            java.lang.String r13 = "computeVisibilityToInherit"
            r12[r11] = r13
            goto L24d
        L1c2:
            java.lang.String r13 = "resolveUnknownVisibilityForMember"
            r12[r11] = r13
            goto L24d
        L1c8:
            r12[r11] = r23
            goto L24d
        L1cc:
            r12[r11] = r22
            goto L24d
        L1d0:
            r12[r11] = r21
            goto L24d
        L1d4:
            r12[r11] = r20
            goto L24d
        L1d8:
            java.lang.String r13 = "createAndBindFakeOverride"
            r12[r11] = r13
            goto L24d
        L1de:
            r12[r11] = r19
            goto L24d
        L1e2:
            java.lang.String r13 = "isReturnTypeMoreSpecific"
            r12[r11] = r13
            goto L24d
        L1e8:
            java.lang.String r13 = "isMoreSpecificThenAllOf"
            r12[r11] = r13
            goto L24d
        L1ee:
            java.lang.String r13 = "isVisibilityMoreSpecific"
            r12[r11] = r13
            goto L24d
        L1f4:
            java.lang.String r13 = "isMoreSpecific"
            r12[r11] = r13
            goto L24d
        L1f9:
            java.lang.String r13 = "createAndBindFakeOverrides"
            r12[r11] = r13
            goto L24d
        L1fe:
            java.lang.String r13 = "allHasSameContainingDeclaration"
            r12[r11] = r13
            goto L24d
        L203:
            java.lang.String r13 = "extractAndBindOverridesForMember"
            r12[r11] = r13
            goto L24d
        L208:
            java.lang.String r13 = "isVisibleForOverride"
            r12[r11] = r13
            goto L24d
        L20d:
            java.lang.String r13 = "generateOverridesInFunctionGroup"
            r12[r11] = r13
            goto L24d
        L212:
            java.lang.String r13 = "areTypeParametersEquivalent"
            r12[r11] = r13
            goto L24d
        L217:
            java.lang.String r13 = "areTypesEquivalent"
            r12[r11] = r13
            goto L24d
        L21c:
            r12[r11] = r18
            goto L24d
        L21f:
            java.lang.String r13 = "getBasicOverridabilityProblem"
            r12[r11] = r13
            goto L24d
        L224:
            r12[r11] = r17
            goto L24d
        L227:
            r12[r11] = r16
            goto L24d
        L22a:
            java.lang.String r13 = "collectOverriddenDeclarations"
            r12[r11] = r13
            goto L24d
        L22f:
            r12[r11] = r15
            goto L24d
        L232:
            java.lang.String r13 = "overrides"
            r12[r11] = r13
            goto L24d
        L237:
            r12[r11] = r14
            goto L24d
        L23a:
            java.lang.String r13 = "filterOutOverridden"
            r12[r11] = r13
            goto L24d
        L23f:
            java.lang.String r13 = "<init>"
            r12[r11] = r13
            goto L24d
        L244:
            java.lang.String r13 = "create"
            r12[r11] = r13
            goto L24d
        L249:
            java.lang.String r13 = "createWithTypePreparatorAndCustomSubtype"
            r12[r11] = r13
        L24d:
            java.lang.String r10 = java.lang.String.format(r10, r12)
            if (r0 == r9) goto L275
            if (r0 == r8) goto L275
            if (r0 == r7) goto L275
            if (r0 == r6) goto L275
            if (r0 == r5) goto L275
            if (r0 == r4) goto L275
            if (r0 == r3) goto L275
            if (r0 == r2) goto L275
            if (r0 == r1) goto L275
            switch(r0) {
                case 24: goto L275;
                case 25: goto L275;
                case 26: goto L275;
                case 27: goto L275;
                default: goto L266;
            }
        L266:
            switch(r0) {
                case 30: goto L275;
                case 31: goto L275;
                case 32: goto L275;
                case 33: goto L275;
                case 34: goto L275;
                case 35: goto L275;
                case 36: goto L275;
                case 37: goto L275;
                default: goto L269;
            }
        L269:
            switch(r0) {
                case 78: goto L275;
                case 79: goto L275;
                case 80: goto L275;
                case 81: goto L275;
                case 82: goto L275;
                default: goto L26c;
            }
        L26c:
            switch(r0) {
                case 88: goto L275;
                case 89: goto L275;
                case 90: goto L275;
                default: goto L26f;
            }
        L26f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r10)
            goto L27a
        L275:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r10)
        L27a:
            throw r0
    }

    public static boolean b(p426uj.AbstractC6333z r1, p426uj.AbstractC6333z r2, p426uj.X r3) {
            r0 = 0
            if (r1 == 0) goto L26
            if (r2 == 0) goto L20
            boolean r0 = p133g1.c.l(r1)
            if (r0 == 0) goto L13
            boolean r0 = p133g1.c.l(r2)
            if (r0 == 0) goto L13
            r1 = 1
            return r1
        L13:
            uj.o0 r1 = r1.K0()
            uj.o0 r2 = r2.K0()
            boolean r1 = p426uj.C6313e.e(r3, r1, r2)
            return r1
        L20:
            r1 = 45
            a(r1)
            throw r0
        L26:
            r1 = 44
            a(r1)
            throw r0
    }

    public static void c(Ei.InterfaceC1069b r2, java.util.LinkedHashSet r3) {
            if (r2 == 0) goto L48
            Ei.b$a r0 = r2.getKind()
            r0.getClass()
            Ei.b$a r1 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            if (r0 == r1) goto L11
            r3.add(r2)
            return
        L11:
            java.util.Collection r0 = r2.k()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L34
            java.util.Collection r2 = r2.k()
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r2.next()
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            c(r0, r3)
            goto L23
        L33:
            return
        L34:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No overridden descriptors found for (fake override) "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
        L48:
            r2 = 17
            a(r2)
            r2 = 0
            throw r2
    }

    public static java.util.ArrayList d(Ei.InterfaceC1068a r2) {
            Ei.X r0 = r2.O()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r0 == 0) goto L12
            uj.z r0 = r0.getType()
            r1.add(r0)
        L12:
            java.util.List r2 = r2.g()
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            Ei.n0 r0 = (Ei.n0) r0
            uj.z r0 = r0.getType()
            r1.add(r0)
            goto L1a
        L2e:
            return r1
    }

    public static void e(java.util.Collection r10, Ei.InterfaceC1072e r11, p082de.AbstractC4927f r12) {
            r0 = 0
            if (r10 == 0) goto L1df
            if (r11 == 0) goto L1d9
            r1 = r10
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L11:
            boolean r3 = r1.hasNext()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L4e
            java.lang.Object r3 = r1.next()
            r6 = r3
            Ei.b r6 = (Ei.InterfaceC1069b) r6
            Ei.r r7 = r6.getVisibility()
            boolean r7 = Ei.C1084q.e(r7)
            if (r7 != 0) goto L47
            r7 = 0
            if (r6 == 0) goto L42
            if (r11 == 0) goto L3d
            Ei.q$b r7 = Ei.C1084q.f3464n
            Ei.o r6 = Ei.C1084q.c(r7, r6, r11)
            if (r6 != 0) goto L39
            r6 = 1
            goto L3a
        L39:
            r6 = 0
        L3a:
            if (r6 == 0) goto L47
            goto L48
        L3d:
            r10 = 3
            Ei.C1084q.a(r10)
            throw r7
        L42:
            r10 = 2
            Ei.C1084q.a(r10)
            throw r7
        L47:
            r4 = r5
        L48:
            if (r4 == 0) goto L11
            r2.add(r3)
            goto L11
        L4e:
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L55
            goto L56
        L55:
            r10 = r2
        L56:
            java.util.Iterator r2 = r10.iterator()
            r3 = r5
            r6 = r3
        L5c:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto La4
            java.lang.Object r7 = r2.next()
            Ei.b r7 = (Ei.InterfaceC1069b) r7
            int[] r8 = gj.l.b.f58884c
            Ei.B r9 = r7.p()
            int r9 = r9.ordinal()
            r8 = r8[r9]
            if (r8 == r4) goto L98
            r9 = 2
            if (r8 == r9) goto L84
            r7 = 3
            if (r8 == r7) goto L82
            r7 = 4
            if (r8 == r7) goto L80
            goto L5c
        L80:
            r6 = r4
            goto L5c
        L82:
            r3 = r4
            goto L5c
        L84:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Member cannot have SEALED modality: "
            r11.<init>(r12)
            r11.append(r7)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L98:
            Ei.B r2 = Ei.B.FINAL
            if (r2 == 0) goto L9e
            goto L1ae
        L9e:
            r10 = 88
            a(r10)
            throw r0
        La4:
            boolean r2 = r11.h0()
            if (r2 == 0) goto Lbb
            Ei.B r2 = r11.p()
            Ei.B r7 = Ei.B.ABSTRACT
            if (r2 == r7) goto Lbb
            Ei.B r2 = r11.p()
            Ei.B r7 = Ei.B.SEALED
            if (r2 == r7) goto Lbb
            r5 = r4
        Lbb:
            if (r3 == 0) goto Lcb
            if (r6 != 0) goto Lcb
            Ei.B r2 = Ei.B.OPEN
            if (r2 == 0) goto Lc5
            goto L1ae
        Lc5:
            r10 = 89
            a(r10)
            throw r0
        Lcb:
            if (r3 != 0) goto Le2
            if (r6 == 0) goto Le2
            if (r5 == 0) goto Ld6
            Ei.B r2 = r11.p()
            goto Ld8
        Ld6:
            Ei.B r2 = Ei.B.ABSTRACT
        Ld8:
            if (r2 == 0) goto Ldc
            goto L1ae
        Ldc:
            r10 = 90
            a(r10)
            throw r0
        Le2:
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.Iterator r3 = r10.iterator()
        Leb:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L10b
            java.lang.Object r6 = r3.next()
            Ei.b r6 = (Ei.InterfaceC1069b) r6
            if (r6 == 0) goto L105
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            c(r6, r7)
            r2.addAll(r7)
            goto Leb
        L105:
            r10 = 15
            a(r10)
            throw r0
        L10b:
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L127
            java.util.Iterator r3 = r2.iterator()
            java.lang.Object r3 = r3.next()
            Ei.k r3 = (Ei.InterfaceC1078k) r3
            Ei.D r3 = p232kj.d.j(r3)
            Ei.C r6 = vj.h.f77906a
            java.lang.Object r3 = r3.i0(r6)
            vj.q r3 = (vj.q) r3
        L127:
            int r3 = r2.size()
            if (r3 > r4) goto L12e
            goto L17b
        L12e:
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L137:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L17a
            java.lang.Object r4 = r2.next()
            java.util.Iterator r6 = r3.iterator()
        L145:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L176
            java.lang.Object r7 = r6.next()
            r8 = r4
            Ei.a r8 = (Ei.InterfaceC1068a) r8
            Ei.a r7 = (Ei.InterfaceC1068a) r7
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r8, r7)
            java.lang.Object r7 = r9.component1()
            Ei.a r7 = (Ei.InterfaceC1068a) r7
            java.lang.Object r8 = r9.component2()
            Ei.a r8 = (Ei.InterfaceC1068a) r8
            boolean r9 = q(r7, r8)
            if (r9 == 0) goto L16f
            r6.remove()
            goto L145
        L16f:
            boolean r7 = q(r8, r7)
            if (r7 == 0) goto L145
            goto L137
        L176:
            r3.add(r4)
            goto L137
        L17a:
            r2 = r3
        L17b:
            Ei.B r3 = r11.p()
            if (r3 == 0) goto L1d3
            Ei.B r4 = Ei.B.ABSTRACT
            java.util.Iterator r2 = r2.iterator()
        L187:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L1ab
            java.lang.Object r6 = r2.next()
            Ei.b r6 = (Ei.InterfaceC1069b) r6
            if (r5 == 0) goto L19f
            Ei.B r7 = r6.p()
            Ei.B r8 = Ei.B.ABSTRACT
            if (r7 != r8) goto L19f
            r6 = r3
            goto L1a3
        L19f:
            Ei.B r6 = r6.p()
        L1a3:
            int r7 = r6.compareTo(r4)
            if (r7 >= 0) goto L187
            r4 = r6
            goto L187
        L1ab:
            if (r4 == 0) goto L1cd
            r2 = r4
        L1ae:
            if (r1 == 0) goto L1b3
            Ei.q$k r0 = Ei.C1084q.f3459h
            goto L1b5
        L1b3:
            Ei.q$j r0 = Ei.C1084q.f3458g
        L1b5:
            gj.m r1 = new gj.m
            r1.<init>()
            java.lang.Object r1 = s(r10, r1)
            Ei.b r1 = (Ei.InterfaceC1069b) r1
            Ei.b$a r3 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            Ei.b r11 = r1.E(r11, r2, r0, r3)
            r12.c1(r11, r10)
            r12.E0(r11)
            return
        L1cd:
            r10 = 93
            a(r10)
            throw r0
        L1d3:
            r10 = 92
            a(r10)
            throw r0
        L1d9:
            r10 = 84
            a(r10)
            throw r0
        L1df:
            r10 = 83
            a(r10)
            throw r0
    }

    public static java.util.ArrayList g(java.lang.Object r5, java.util.LinkedList r6, p308oi.l r7, p308oi.l r8) {
            if (r5 == 0) goto L45
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r5)
            java.lang.Object r1 = r7.invoke(r5)
            Ei.a r1 = (Ei.InterfaceC1068a) r1
            java.util.Iterator r6 = r6.iterator()
        L14:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L44
            java.lang.Object r2 = r6.next()
            java.lang.Object r3 = r7.invoke(r2)
            Ei.a r3 = (Ei.InterfaceC1068a) r3
            if (r5 != r2) goto L2a
            r6.remove()
            goto L14
        L2a:
            gj.l$c$a r3 = j(r1, r3)
            gj.l$c$a r4 = gj.l.c.a.OVERRIDABLE
            if (r3 != r4) goto L39
            r0.add(r2)
            r6.remove()
            goto L14
        L39:
            gj.l$c$a r4 = gj.l.c.a.CONFLICT
            if (r3 != r4) goto L14
            r8.invoke(r2)
            r6.remove()
            goto L14
        L44:
            return r0
        L45:
            r5 = 97
            a(r5)
            r5 = 0
            throw r5
    }

    public static gj.l.c i(Ei.InterfaceC1068a r5, Ei.InterfaceC1068a r6) {
            r0 = 0
            if (r5 == 0) goto L89
            if (r6 == 0) goto L83
            boolean r1 = r5 instanceof Ei.InterfaceC1088v
            if (r1 == 0) goto Ld
            boolean r2 = r6 instanceof Ei.InterfaceC1088v
            if (r2 == 0) goto L15
        Ld:
            boolean r2 = r5 instanceof Ei.U
            if (r2 == 0) goto L1c
            boolean r3 = r6 instanceof Ei.U
            if (r3 != 0) goto L1c
        L15:
            java.lang.String r5 = "Member kind mismatch"
            gj.l$c r5 = gj.l.c.c(r5)
            return r5
        L1c:
            if (r1 != 0) goto L35
            if (r2 == 0) goto L21
            goto L35
        L21:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "This type of CallableDescriptor cannot be checked for overridability: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        L35:
            dj.f r1 = r5.getName()
            dj.f r2 = r6.getName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4a
            java.lang.String r5 = "Name mismatch"
            gj.l$c r5 = gj.l.c.c(r5)
            return r5
        L4a:
            Ei.X r1 = r5.O()
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L54
            r1 = r3
            goto L55
        L54:
            r1 = r2
        L55:
            Ei.X r4 = r6.O()
            if (r4 != 0) goto L5c
            r2 = r3
        L5c:
            if (r1 == r2) goto L65
            java.lang.String r5 = "Receiver presence mismatch"
            gj.l$c r5 = gj.l.c.c(r5)
            goto L7f
        L65:
            java.util.List r5 = r5.g()
            int r5 = r5.size()
            java.util.List r6 = r6.g()
            int r6 = r6.size()
            if (r5 == r6) goto L7e
            java.lang.String r5 = "Value parameter number mismatch"
            gj.l$c r5 = gj.l.c.c(r5)
            goto L7f
        L7e:
            r5 = r0
        L7f:
            if (r5 == 0) goto L82
            return r5
        L82:
            return r0
        L83:
            r5 = 39
            a(r5)
            throw r0
        L89:
            r5 = 38
            a(r5)
            throw r0
    }

    public static gj.l.c.a j(Ei.InterfaceC1068a r4, Ei.InterfaceC1068a r5) {
            gj.l r0 = p151gj.l.f58877e
            r1 = 0
            gj.l$c r2 = r0.l(r5, r4, r1)
            gj.l$c$a r2 = r2.b()
            r3 = 0
            gj.l$c r4 = r0.m(r4, r5, r1, r3)
            gj.l$c$a r4 = r4.b()
            gj.l$c$a r5 = gj.l.c.a.OVERRIDABLE
            if (r2 != r5) goto L1b
            if (r4 != r5) goto L1b
            return r5
        L1b:
            gj.l$c$a r5 = gj.l.c.a.CONFLICT
            if (r2 == r5) goto L25
            if (r4 != r5) goto L22
            goto L25
        L22:
            gj.l$c$a r4 = gj.l.c.a.INCOMPATIBLE
            return r4
        L25:
            return r5
    }

    public static boolean k(Ei.InterfaceC1068a r8, Ei.InterfaceC1068a r9) {
            r0 = 0
            if (r8 == 0) goto L98
            if (r9 == 0) goto L92
            uj.z r0 = r8.getReturnType()
            uj.z r1 = r9.getReturnType()
            boolean r2 = p(r8, r9)
            if (r2 != 0) goto L14
            goto L78
        L14:
            java.util.List r2 = r8.getTypeParameters()
            java.util.List r3 = r9.getTypeParameters()
            gj.l r4 = p151gj.l.f58877e
            uj.X r2 = r4.f(r2, r3)
            boolean r3 = r8 instanceof Ei.InterfaceC1088v
            if (r3 == 0) goto L2b
            boolean r8 = o(r8, r0, r9, r1, r2)
            return r8
        L2b:
            boolean r3 = r8 instanceof Ei.U
            if (r3 == 0) goto L7a
            r3 = r8
            Ei.U r3 = (Ei.U) r3
            r4 = r9
            Ei.U r4 = (Ei.U) r4
            Ei.W r5 = r3.e()
            Ei.W r6 = r4.e()
            r7 = 1
            if (r5 == 0) goto L48
            if (r6 != 0) goto L43
            goto L48
        L43:
            boolean r5 = p(r5, r6)
            goto L49
        L48:
            r5 = r7
        L49:
            if (r5 != 0) goto L4c
            goto L78
        L4c:
            boolean r5 = r3.N()
            if (r5 == 0) goto L65
            boolean r5 = r4.N()
            if (r5 == 0) goto L65
            uj.o0 r8 = r0.K0()
            uj.o0 r9 = r1.K0()
            boolean r8 = p426uj.C6313e.e(r2, r8, r9)
            return r8
        L65:
            boolean r3 = r3.N()
            if (r3 != 0) goto L71
            boolean r3 = r4.N()
            if (r3 != 0) goto L78
        L71:
            boolean r8 = o(r8, r0, r9, r1, r2)
            if (r8 == 0) goto L78
            return r7
        L78:
            r8 = 0
            return r8
        L7a:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected callable: "
            r0.<init>(r1)
            java.lang.Class r8 = r8.getClass()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r9.<init>(r8)
            throw r9
        L92:
            r8 = 66
            a(r8)
            throw r0
        L98:
            r8 = 65
            a(r8)
            throw r0
    }

    public static boolean o(Ei.InterfaceC1068a r1, p426uj.AbstractC6333z r2, Ei.InterfaceC1068a r3, p426uj.AbstractC6333z r4, p426uj.X r5) {
            r0 = 0
            if (r1 == 0) goto L2a
            if (r2 == 0) goto L24
            if (r3 == 0) goto L1e
            if (r4 == 0) goto L18
            uj.e r1 = p426uj.C6313e.f77044a
            uj.o0 r2 = r2.K0()
            uj.o0 r3 = r4.K0()
            boolean r1 = p426uj.C6313e.i(r1, r5, r2, r3)
            return r1
        L18:
            r1 = 74
            a(r1)
            throw r0
        L1e:
            r1 = 73
            a(r1)
            throw r0
        L24:
            r1 = 72
            a(r1)
            throw r0
        L2a:
            r1 = 71
            a(r1)
            throw r0
    }

    public static boolean p(Ei.InterfaceC1068a r1, Ei.InterfaceC1068a r2) {
            r0 = 0
            if (r1 == 0) goto L24
            if (r2 == 0) goto L1e
            Ei.r r1 = r1.getVisibility()
            Ei.r r2 = r2.getVisibility()
            java.lang.Integer r1 = Ei.C1084q.b(r1, r2)
            if (r1 == 0) goto L1c
            int r1 = r1.intValue()
            if (r1 < 0) goto L1a
            goto L1c
        L1a:
            r1 = 0
            return r1
        L1c:
            r1 = 1
            return r1
        L1e:
            r1 = 68
            a(r1)
            throw r0
        L24:
            r1 = 67
            a(r1)
            throw r0
    }

    public static boolean q(Ei.InterfaceC1068a r4, Ei.InterfaceC1068a r5) {
            r0 = 0
            if (r4 == 0) goto L4e
            if (r5 == 0) goto L48
            boolean r0 = r4.equals(r5)
            gj.f r1 = p151gj.f.f58873a
            r2 = 0
            if (r0 != 0) goto L1d
            Ei.a r0 = r4.a()
            Ei.a r3 = r5.a()
            boolean r0 = r1.a(r0, r3, r2)
            if (r0 == 0) goto L1d
            goto L45
        L1d:
            Ei.a r5 = r5.a()
            int r0 = p151gj.h.f58874a
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            Ei.a r4 = r4.a()
            p151gj.h.b(r4, r0)
            java.util.Iterator r4 = r0.iterator()
        L33:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r4.next()
            Ei.a r0 = (Ei.InterfaceC1068a) r0
            boolean r0 = r1.a(r5, r0, r2)
            if (r0 == 0) goto L33
        L45:
            r4 = 1
            return r4
        L47:
            return r2
        L48:
            r4 = 14
            a(r4)
            throw r0
        L4e:
            r4 = 13
            a(r4)
            throw r0
    }

    public static void r(Ei.InterfaceC1069b r6, Oi.a.C0159a r7) {
            r0 = 0
            if (r6 == 0) goto L120
            java.util.Collection r1 = r6.k()
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L23
            java.lang.Object r2 = r1.next()
            Ei.b r2 = (Ei.InterfaceC1069b) r2
            Ei.r r3 = r2.getVisibility()
            Ei.q$j r4 = Ei.C1084q.f3458g
            if (r3 != r4) goto Lb
            r(r2, r7)
            goto Lb
        L23:
            Ei.r r1 = r6.getVisibility()
            Ei.q$j r2 = Ei.C1084q.f3458g
            if (r1 == r2) goto L2d
            goto L119
        L2d:
            java.util.Collection r1 = r6.k()
            if (r1 == 0) goto L11a
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L3c
            Ei.q$h r2 = Ei.C1084q.l
            goto L89
        L3c:
            java.util.Iterator r2 = r1.iterator()
        L40:
            r3 = r0
        L41:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L63
            java.lang.Object r4 = r2.next()
            Ei.b r4 = (Ei.InterfaceC1069b) r4
            Ei.r r4 = r4.getVisibility()
            if (r3 != 0) goto L55
        L53:
            r3 = r4
            goto L41
        L55:
            java.lang.Integer r5 = Ei.C1084q.b(r4, r3)
            if (r5 != 0) goto L5c
            goto L40
        L5c:
            int r5 = r5.intValue()
            if (r5 <= 0) goto L41
            goto L53
        L63:
            if (r3 != 0) goto L67
        L65:
            r2 = r0
            goto L89
        L67:
            java.util.Iterator r2 = r1.iterator()
        L6b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L88
            java.lang.Object r4 = r2.next()
            Ei.b r4 = (Ei.InterfaceC1069b) r4
            Ei.r r4 = r4.getVisibility()
            java.lang.Integer r4 = Ei.C1084q.b(r3, r4)
            if (r4 == 0) goto L65
            int r4 = r4.intValue()
            if (r4 >= 0) goto L6b
            goto L65
        L88:
            r2 = r3
        L89:
            if (r2 != 0) goto L8d
        L8b:
            r2 = r0
            goto Lbc
        L8d:
            Ei.b$a r3 = r6.getKind()
            Ei.b$a r4 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            if (r3 != r4) goto Lb8
            java.util.Iterator r1 = r1.iterator()
        L99:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lbc
            java.lang.Object r3 = r1.next()
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            Ei.B r4 = r3.p()
            Ei.B r5 = Ei.B.ABSTRACT
            if (r4 == r5) goto L99
            Ei.r r3 = r3.getVisibility()
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L99
            goto L8b
        Lb8:
            Ei.r r2 = r2.d()
        Lbc:
            if (r2 != 0) goto Lc6
            if (r7 == 0) goto Lc3
            r7.invoke(r6)
        Lc3:
            Ei.q$h r1 = Ei.C1084q.f3456e
            goto Lc7
        Lc6:
            r1 = r2
        Lc7:
            boolean r3 = r6 instanceof Hi.T
            if (r3 == 0) goto Lf7
            r3 = r6
            Hi.T r3 = (Hi.T) r3
            if (r1 == 0) goto Lf1
            r3.f6445k = r1
            Ei.U r6 = (Ei.U) r6
            java.util.ArrayList r6 = r6.v()
            java.util.Iterator r6 = r6.iterator()
        Ldc:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L119
            java.lang.Object r1 = r6.next()
            Ei.T r1 = (Ei.T) r1
            if (r2 != 0) goto Lec
            r3 = r0
            goto Led
        Lec:
            r3 = r7
        Led:
            r(r1, r3)
            goto Ldc
        Lf1:
            r6 = 20
            Hi.T.I0(r6)
            throw r0
        Lf7:
            boolean r7 = r6 instanceof Hi.D
            if (r7 == 0) goto L108
            Hi.D r6 = (Hi.D) r6
            if (r1 == 0) goto L102
            r6.f6358x = r1
            return
        L102:
            r6 = 10
            Hi.D.I0(r6)
            throw r0
        L108:
            Hi.S r6 = (Hi.S) r6
            r6.l = r1
            Ei.U r7 = r6.V()
            Ei.r r7 = r7.getVisibility()
            if (r1 == r7) goto L119
            r7 = 0
            r6.f6424e = r7
        L119:
            return
        L11a:
            r6 = 107(0x6b, float:1.5E-43)
            a(r6)
            throw r0
        L120:
            r6 = 105(0x69, float:1.47E-43)
            a(r6)
            throw r0
    }

    public static <H> H s(java.util.Collection<H> r10, p308oi.l<H, Ei.InterfaceC1068a> r11) {
            int r0 = r10.size()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L15
            java.lang.Object r10 = p042bi.v.a0(r10)
            if (r10 == 0) goto Lf
            return r10
        Lf:
            r10 = 78
            a(r10)
            throw r1
        L15:
            java.util.ArrayList r0 = new java.util.ArrayList
            r3 = 2
            r0.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r10, r4)
            r3.<init>(r4)
            java.util.Iterator r4 = r10.iterator()
        L2a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L3c
            java.lang.Object r5 = r4.next()
            java.lang.Object r5 = r11.invoke(r5)
            r3.add(r5)
            goto L2a
        L3c:
            java.lang.Object r4 = p042bi.v.a0(r10)
            java.lang.Object r5 = r11.invoke(r4)
            Ei.a r5 = (Ei.InterfaceC1068a) r5
            java.util.Iterator r10 = r10.iterator()
        L4a:
            boolean r6 = r10.hasNext()
            if (r6 == 0) goto L8a
            java.lang.Object r6 = r10.next()
            java.lang.Object r7 = r11.invoke(r6)
            Ei.a r7 = (Ei.InterfaceC1068a) r7
            if (r7 == 0) goto L84
            java.util.Iterator r8 = r3.iterator()
        L60:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L73
            java.lang.Object r9 = r8.next()
            Ei.a r9 = (Ei.InterfaceC1068a) r9
            boolean r9 = k(r7, r9)
            if (r9 != 0) goto L60
            goto L76
        L73:
            r0.add(r6)
        L76:
            boolean r8 = k(r7, r5)
            if (r8 == 0) goto L4a
            boolean r7 = k(r5, r7)
            if (r7 != 0) goto L4a
            r4 = r6
            goto L4a
        L84:
            r10 = 69
            a(r10)
            throw r1
        L8a:
            boolean r10 = r0.isEmpty()
            if (r10 == 0) goto L99
            if (r4 == 0) goto L93
            return r4
        L93:
            r10 = 79
            a(r10)
            throw r1
        L99:
            int r10 = r0.size()
            if (r10 != r2) goto Lac
            java.lang.Object r10 = p042bi.v.a0(r0)
            if (r10 == 0) goto La6
            return r10
        La6:
            r10 = 80
            a(r10)
            throw r1
        Lac:
            java.util.Iterator r10 = r0.iterator()
        Lb0:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto Lcb
            java.lang.Object r2 = r10.next()
            java.lang.Object r3 = r11.invoke(r2)
            Ei.a r3 = (Ei.InterfaceC1068a) r3
            uj.z r3 = r3.getReturnType()
            boolean r3 = L0.a.n(r3)
            if (r3 != 0) goto Lb0
            goto Lcc
        Lcb:
            r2 = r1
        Lcc:
            if (r2 == 0) goto Lcf
            return r2
        Lcf:
            java.lang.Object r10 = p042bi.v.a0(r0)
            if (r10 == 0) goto Ld6
            return r10
        Ld6:
            r10 = 82
            a(r10)
            throw r1
    }

    public final p426uj.X f(java.util.List<Ei.g0> r11, java.util.List<Ei.g0> r12) {
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L67
            if (r12 == 0) goto L61
            boolean r1 = r11.isEmpty()
            java.lang.String r2 = "kotlinTypeRefiner"
            java.lang.String r3 = "kotlinTypePreparator"
            vj.g$a r9 = r10.f58879a
            vj.d$a r4 = r10.f58881c
            vj.e$a r8 = r10.f58880b
            if (r1 == 0) goto L28
            gj.o r7 = new gj.o
            r7.<init>(r0, r4, r9, r8)
            kotlin.jvm.internal.l.g(r8, r3)
            kotlin.jvm.internal.l.g(r9, r2)
            uj.X r4 = new uj.X
            r5 = 1
            r6 = 1
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        L28:
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            r0 = 0
        L2e:
            int r1 = r11.size()
            if (r0 >= r1) goto L4e
            java.lang.Object r1 = r11.get(r0)
            Ei.g0 r1 = (Ei.g0) r1
            uj.Y r1 = r1.i()
            java.lang.Object r5 = r12.get(r0)
            Ei.g0 r5 = (Ei.g0) r5
            uj.Y r5 = r5.i()
            r10.put(r1, r5)
            int r0 = r0 + 1
            goto L2e
        L4e:
            gj.o r7 = new gj.o
            r7.<init>(r10, r4, r9, r8)
            kotlin.jvm.internal.l.g(r8, r3)
            kotlin.jvm.internal.l.g(r9, r2)
            uj.X r4 = new uj.X
            r5 = 1
            r6 = 1
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        L61:
            r10 = 41
            a(r10)
            throw r0
        L67:
            r10 = 40
            a(r10)
            throw r0
    }

    public final void h(p087dj.f r18, java.util.Collection r19, java.util.Collection r20, Ei.InterfaceC1072e r21, p082de.AbstractC4927f r22) {
            r17 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = 0
            if (r18 == 0) goto L140
            if (r0 == 0) goto L13a
            if (r20 == 0) goto L134
            if (r1 == 0) goto L12e
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>(r0)
            java.util.Iterator r5 = r20.iterator()
        L18:
            boolean r6 = r5.hasNext()
            r7 = 2
            if (r6 == 0) goto L93
            java.lang.Object r6 = r5.next()
            Ei.b r6 = (Ei.InterfaceC1069b) r6
            if (r6 == 0) goto L8d
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = r0.size()
            r8.<init>(r9)
            Dj.e r9 = new Dj.e
            r9.<init>()
            java.util.Iterator r10 = r0.iterator()
        L39:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L84
            java.lang.Object r11 = r10.next()
            Ei.b r11 = (Ei.InterfaceC1069b) r11
            r12 = r17
            gj.l$c r13 = r12.l(r11, r6, r1)
            gj.l$c$a r13 = r13.b()
            Ei.r r14 = r11.getVisibility()
            boolean r14 = Ei.C1084q.e(r14)
            r15 = 1
            if (r14 != 0) goto L64
            Ei.q$b r14 = Ei.C1084q.f3464n
            Ei.o r14 = Ei.C1084q.c(r14, r11, r6)
            if (r14 != 0) goto L64
            r14 = r15
            goto L65
        L64:
            r14 = 0
        L65:
            int[] r16 = gj.l.b.f58883b
            int r13 = r13.ordinal()
            r13 = r16[r13]
            if (r13 == r15) goto L7b
            if (r13 == r7) goto L72
            goto L39
        L72:
            if (r14 == 0) goto L77
            r2.G0(r11, r6)
        L77:
            r8.add(r11)
            goto L39
        L7b:
            if (r14 == 0) goto L80
            r9.add(r11)
        L80:
            r8.add(r11)
            goto L39
        L84:
            r12 = r17
            r2.c1(r6, r9)
            r4.removeAll(r8)
            goto L18
        L8d:
            r0 = 57
            a(r0)
            throw r3
        L93:
            int r0 = r4.size()
            if (r0 >= r7) goto L9b
            goto L115
        L9b:
            java.util.Iterator r0 = r4.iterator()
            java.lang.Object r0 = r0.next()
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            Ei.k r0 = r0.d()
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto Lb0
            goto L115
        Lb0:
            java.util.Iterator r5 = r4.iterator()
        Lb4:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L115
            java.lang.Object r6 = r5.next()
            Ei.b r6 = (Ei.InterfaceC1069b) r6
            Ei.k r6 = r6.d()
            if (r6 != r0) goto Lc7
            goto Lb4
        Lc7:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>(r4)
        Lcc:
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L12d
            r0.isEmpty()
            java.util.Iterator r4 = r0.iterator()
            r5 = r3
        Lda:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Lff
            java.lang.Object r6 = r4.next()
            Ei.b r6 = (Ei.InterfaceC1069b) r6
            if (r5 != 0) goto Le9
            goto Lfd
        Le9:
            Ei.r r7 = r5.getVisibility()
            Ei.r r8 = r6.getVisibility()
            java.lang.Integer r7 = Ei.C1084q.b(r7, r8)
            if (r7 == 0) goto Lda
            int r7 = r7.intValue()
            if (r7 >= 0) goto Lda
        Lfd:
            r5 = r6
            goto Lda
        Lff:
            kotlin.jvm.internal.l.d(r5)
            gj.n r4 = new gj.n
            r4.<init>()
            com.apple.android.music.navigation.deeplink.F r6 = new com.apple.android.music.navigation.deeplink.F
            r7 = 2
            r6.<init>(r2, r7, r5)
            java.util.ArrayList r4 = g(r5, r0, r4, r6)
            e(r4, r1, r2)
            goto Lcc
        L115:
            java.util.Iterator r0 = r4.iterator()
        L119:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L12d
            java.lang.Object r3 = r0.next()
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            java.util.Set r3 = java.util.Collections.singleton(r3)
            e(r3, r1, r2)
            goto L119
        L12d:
            return
        L12e:
            r0 = 53
            a(r0)
            throw r3
        L134:
            r0 = 52
            a(r0)
            throw r3
        L13a:
            r0 = 51
            a(r0)
            throw r3
        L140:
            r0 = 50
            a(r0)
            throw r3
    }

    public final gj.l.c l(Ei.InterfaceC1068a r2, Ei.InterfaceC1068a r3, Ei.InterfaceC1072e r4) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L11
            if (r3 == 0) goto Lb
            r0 = 0
            gj.l$c r1 = r1.m(r2, r3, r4, r0)
            return r1
        Lb:
            r1 = 20
            a(r1)
            throw r0
        L11:
            r1 = 19
            a(r1)
            throw r0
    }

    public final gj.l.c m(Ei.InterfaceC1068a r11, Ei.InterfaceC1068a r12, Ei.InterfaceC1072e r13, boolean r14) {
            r10 = this;
            r0 = 0
            if (r11 == 0) goto Lb9
            if (r12 == 0) goto Lb3
            gj.l$c r10 = r10.n(r11, r12, r14)
            gj.l$c$a r14 = r10.b()
            gj.l$c$a r1 = gj.l.c.a.OVERRIDABLE
            r2 = 0
            r3 = 1
            if (r14 != r1) goto L15
            r14 = r3
            goto L16
        L15:
            r14 = r2
        L16:
            java.util.List<gj.i> r1 = p151gj.l.f58876d
            java.util.Iterator r4 = r1.iterator()
        L1c:
            boolean r5 = r4.hasNext()
            java.lang.String r6 = "External condition"
            r7 = 2
            if (r5 == 0) goto L57
            java.lang.Object r5 = r4.next()
            gj.i r5 = (p151gj.i) r5
            gj.i$a r8 = r5.a()
            gj.i$a r9 = gj.i.a.CONFLICTS_ONLY
            if (r8 != r9) goto L34
            goto L1c
        L34:
            if (r14 == 0) goto L3f
            gj.i$a r8 = r5.a()
            gj.i$a r9 = gj.i.a.SUCCESS_ONLY
            if (r8 != r9) goto L3f
            goto L1c
        L3f:
            gj.i$b r5 = r5.b(r11, r12, r13)
            int[] r8 = gj.l.b.f58882a
            int r5 = r5.ordinal()
            r5 = r8[r5]
            if (r5 == r3) goto L55
            if (r5 == r7) goto L50
            goto L1c
        L50:
            gj.l$c r10 = gj.l.c.c(r6)
            return r10
        L55:
            r14 = r3
            goto L1c
        L57:
            if (r14 != 0) goto L5a
            return r10
        L5a:
            java.util.Iterator r10 = r1.iterator()
        L5e:
            boolean r14 = r10.hasNext()
            if (r14 == 0) goto Laa
            java.lang.Object r14 = r10.next()
            gj.i r14 = (p151gj.i) r14
            gj.i$a r1 = r14.a()
            gj.i$a r4 = gj.i.a.CONFLICTS_ONLY
            if (r1 == r4) goto L73
            goto L5e
        L73:
            gj.i$b r1 = r14.b(r11, r12, r13)
            int[] r4 = gj.l.b.f58882a
            int r1 = r1.ordinal()
            r1 = r4[r1]
            if (r1 == r3) goto L89
            if (r1 == r7) goto L84
            goto L5e
        L84:
            gj.l$c r10 = gj.l.c.c(r6)
            return r10
        L89:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Contract violation in "
            r11.<init>(r12)
            java.lang.Class r12 = r14.getClass()
            java.lang.String r12 = r12.getName()
            r11.append(r12)
            java.lang.String r12 = " condition. It's not supposed to end with success"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        Laa:
            gj.l$c r10 = gj.l.c.f58885c
            if (r10 == 0) goto Laf
            return r10
        Laf:
            gj.l.c.a(r2)
            throw r0
        Lb3:
            r10 = 23
            a(r10)
            throw r0
        Lb9:
            r10 = 22
            a(r10)
            throw r0
    }

    public final gj.l.c n(Ei.InterfaceC1068a r13, Ei.InterfaceC1068a r14, boolean r15) {
            r12 = this;
            r0 = 0
            if (r13 == 0) goto L14f
            if (r14 == 0) goto L149
            gj.l$c r1 = i(r13, r14)
            if (r1 == 0) goto Lc
            return r1
        Lc:
            java.util.ArrayList r1 = d(r13)
            java.util.ArrayList r2 = d(r14)
            java.util.List r3 = r13.getTypeParameters()
            java.util.List r4 = r14.getTypeParameters()
            int r5 = r3.size()
            int r6 = r4.size()
            r7 = 0
            if (r5 == r6) goto L53
        L27:
            int r12 = r1.size()
            java.lang.String r13 = "Type parameter number mismatch"
            if (r7 >= r12) goto L4b
            vj.o r12 = vj.d.f77903a
            java.lang.Object r14 = r1.get(r7)
            uj.z r14 = (p426uj.AbstractC6333z) r14
            java.lang.Object r15 = r2.get(r7)
            uj.z r15 = (p426uj.AbstractC6333z) r15
            boolean r12 = r12.c(r14, r15)
            if (r12 != 0) goto L48
            gj.l$c r12 = gj.l.c.c(r13)
            return r12
        L48:
            int r7 = r7 + 1
            goto L27
        L4b:
            gj.l$c r12 = new gj.l$c
            gj.l$c$a r14 = gj.l.c.a.CONFLICT
            r12.<init>(r14, r13)
            return r12
        L53:
            uj.X r12 = r12.f(r3, r4)
            r5 = r7
        L58:
            int r6 = r3.size()
            if (r5 >= r6) goto Lc6
            java.lang.Object r6 = r3.get(r5)
            Ei.g0 r6 = (Ei.g0) r6
            java.lang.Object r8 = r4.get(r5)
            Ei.g0 r8 = (Ei.g0) r8
            if (r6 == 0) goto Lc0
            if (r8 == 0) goto Lba
            java.util.List r6 = r6.getUpperBounds()
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.List r8 = r8.getUpperBounds()
            r9.<init>(r8)
            int r8 = r6.size()
            int r10 = r9.size()
            if (r8 == r10) goto L86
            goto Lb0
        L86:
            java.util.Iterator r6 = r6.iterator()
        L8a:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto Lb7
            java.lang.Object r8 = r6.next()
            uj.z r8 = (p426uj.AbstractC6333z) r8
            java.util.ListIterator r10 = r9.listIterator()
        L9a:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto Lb0
            java.lang.Object r11 = r10.next()
            uj.z r11 = (p426uj.AbstractC6333z) r11
            boolean r11 = b(r8, r11, r12)
            if (r11 == 0) goto L9a
            r10.remove()
            goto L8a
        Lb0:
            java.lang.String r12 = "Type parameter bounds mismatch"
            gj.l$c r12 = gj.l.c.c(r12)
            return r12
        Lb7:
            int r5 = r5 + 1
            goto L58
        Lba:
            r12 = 48
            a(r12)
            throw r0
        Lc0:
            r12 = 47
            a(r12)
            throw r0
        Lc6:
            r3 = r7
        Lc7:
            int r4 = r1.size()
            if (r3 >= r4) goto Le9
            java.lang.Object r4 = r1.get(r3)
            uj.z r4 = (p426uj.AbstractC6333z) r4
            java.lang.Object r5 = r2.get(r3)
            uj.z r5 = (p426uj.AbstractC6333z) r5
            boolean r4 = b(r4, r5, r12)
            if (r4 != 0) goto Le6
            java.lang.String r12 = "Value parameter type mismatch"
            gj.l$c r12 = gj.l.c.c(r12)
            return r12
        Le6:
            int r3 = r3 + 1
            goto Lc7
        Le9:
            boolean r1 = r13 instanceof Ei.InterfaceC1088v
            if (r1 == 0) goto L10b
            boolean r1 = r14 instanceof Ei.InterfaceC1088v
            if (r1 == 0) goto L10b
            r1 = r13
            Ei.v r1 = (Ei.InterfaceC1088v) r1
            boolean r1 = r1.isSuspend()
            r2 = r14
            Ei.v r2 = (Ei.InterfaceC1088v) r2
            boolean r2 = r2.isSuspend()
            if (r1 == r2) goto L10b
            gj.l$c r12 = new gj.l$c
            gj.l$c$a r13 = gj.l.c.a.CONFLICT
            java.lang.String r14 = "Incompatible suspendability"
            r12.<init>(r13, r14)
            return r12
        L10b:
            if (r15 == 0) goto L140
            uj.z r13 = r13.getReturnType()
            uj.z r14 = r14.getReturnType()
            if (r13 == 0) goto L140
            if (r14 == 0) goto L140
            boolean r15 = p133g1.c.l(r14)
            if (r15 == 0) goto L126
            boolean r15 = p133g1.c.l(r13)
            if (r15 == 0) goto L126
            goto L140
        L126:
            uj.e r15 = p426uj.C6313e.f77044a
            uj.o0 r14 = r14.K0()
            uj.o0 r13 = r13.K0()
            boolean r12 = p426uj.C6313e.i(r15, r12, r14, r13)
            if (r12 != 0) goto L140
            gj.l$c r12 = new gj.l$c
            gj.l$c$a r13 = gj.l.c.a.CONFLICT
            java.lang.String r14 = "Return type mismatch"
            r12.<init>(r13, r14)
            return r12
        L140:
            gj.l$c r12 = gj.l.c.f58885c
            if (r12 == 0) goto L145
            return r12
        L145:
            gj.l.c.a(r7)
            throw r0
        L149:
            r12 = 29
            a(r12)
            throw r0
        L14f:
            r12 = 28
            a(r12)
            throw r0
    }
}
