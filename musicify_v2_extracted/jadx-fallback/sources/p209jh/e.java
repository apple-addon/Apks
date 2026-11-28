package p209jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p128fh.d f61258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p188ih.a f61259d;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61260a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f61261b = null;

        static {
                ih.b[] r0 = p188ih.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                jh.e.a.f61261b = r0
                r1 = 1
                ih.b r2 = p188ih.b.KANJI     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = jh.e.a.f61261b     // Catch: java.lang.NoSuchFieldError -> L1d
                ih.b r3 = p188ih.b.ALPHANUMERIC     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                r2 = 3
                int[] r3 = jh.e.a.f61261b     // Catch: java.lang.NoSuchFieldError -> L28
                ih.b r4 = p188ih.b.NUMERIC     // Catch: java.lang.NoSuchFieldError -> L28
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r3 = jh.e.a.f61261b     // Catch: java.lang.NoSuchFieldError -> L33
                ih.b r4 = p188ih.b.BYTE     // Catch: java.lang.NoSuchFieldError -> L33
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r5 = 4
                r3[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r3 = jh.e.a.f61261b     // Catch: java.lang.NoSuchFieldError -> L3e
                ih.b r4 = p188ih.b.ECI     // Catch: java.lang.NoSuchFieldError -> L3e
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r5 = 5
                r3[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                jh.e$d[] r3 = jh.e.d.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                jh.e.a.f61260a = r3
                jh.e$d r4 = jh.e.d.SMALL     // Catch: java.lang.NoSuchFieldError -> L4f
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4f
                r3[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L4f
            L4f:
                int[] r1 = jh.e.a.f61260a     // Catch: java.lang.NoSuchFieldError -> L59
                jh.e$d r3 = jh.e.d.MEDIUM     // Catch: java.lang.NoSuchFieldError -> L59
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r1[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                int[] r0 = jh.e.a.f61260a     // Catch: java.lang.NoSuchFieldError -> L63
                jh.e$d r1 = jh.e.d.LARGE     // Catch: java.lang.NoSuchFieldError -> L63
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L63
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L63
            L63:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p188ih.b f61262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final jh.e.b f61266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f61267f;

        public b(p209jh.e r6, p188ih.b r7, int r8, int r9, int r10, jh.e.b r11, p188ih.c r12) {
                r5 = this;
                r5.<init>()
                r5.f61262a = r7
                r5.f61263b = r8
                ih.b r0 = p188ih.b.BYTE
                if (r7 == r0) goto L11
                if (r11 != 0) goto Le
                goto L11
            Le:
                int r1 = r11.f61264c
                goto L12
            L11:
                r1 = r9
            L12:
                r5.f61264c = r1
                r5.f61265d = r10
                r5.f61266e = r11
                r2 = 0
                if (r11 == 0) goto L1e
                int r3 = r11.f61267f
                goto L1f
            L1e:
                r3 = r2
            L1f:
                r4 = 1
                if (r7 != r0) goto L26
                if (r11 != 0) goto L26
                if (r1 != 0) goto L2c
            L26:
                if (r11 == 0) goto L2d
                int r0 = r11.f61264c
                if (r1 == r0) goto L2d
            L2c:
                r2 = r4
            L2d:
                r0 = 4
                if (r11 == 0) goto L36
                ih.b r11 = r11.f61262a
                if (r7 != r11) goto L36
                if (r2 == 0) goto L3c
            L36:
                int r11 = r7.e(r12)
                int r11 = r11 + r0
                int r3 = r3 + r11
            L3c:
                int[] r11 = jh.e.a.f61261b
                int r7 = r7.ordinal()
                r7 = r11[r7]
                if (r7 == r4) goto L80
                r11 = 2
                if (r7 == r11) goto L78
                r12 = 3
                if (r7 == r12) goto L6d
                if (r7 == r0) goto L4f
                goto L82
            L4f:
                fh.d r7 = r6.f61258c
                int r10 = r10 + r8
                java.lang.String r6 = r6.f61256a
                java.lang.String r6 = r6.substring(r8, r10)
                java.nio.charset.CharsetEncoder[] r7 = r7.f58165a
                r7 = r7[r9]
                java.nio.charset.Charset r7 = r7.charset()
                byte[] r6 = r6.getBytes(r7)
                int r6 = r6.length
                int r6 = r6 * 8
                int r3 = r3 + r6
                if (r2 == 0) goto L82
                int r3 = r3 + 12
                goto L82
            L6d:
                if (r10 != r4) goto L70
                goto L76
            L70:
                if (r10 != r11) goto L74
                r0 = 7
                goto L76
            L74:
                r0 = 10
            L76:
                int r3 = r3 + r0
                goto L82
            L78:
                if (r10 != r4) goto L7c
                r6 = 6
                goto L7e
            L7c:
                r6 = 11
            L7e:
                int r3 = r3 + r6
                goto L82
            L80:
                int r3 = r3 + 13
            L82:
                r5.f61267f = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f61268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p188ih.c f61269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p209jh.e f61270c;

        /* JADX INFO: compiled from: MusicApp */
        public final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p188ih.b f61271a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f61272b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f61273c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final int f61274d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ jh.e.c f61275e;

            public a(jh.e.c r1, p188ih.b r2, int r3, int r4, int r5) {
                    r0 = this;
                    r0.<init>()
                    r0.f61275e = r1
                    r0.f61271a = r2
                    r0.f61272b = r3
                    r0.f61273c = r4
                    r0.f61274d = r5
                    return
            }

            public final int a() {
                    r4 = this;
                    ih.b r0 = p188ih.b.BYTE
                    ih.b r1 = r4.f61271a
                    int r2 = r4.f61274d
                    if (r1 != r0) goto L27
                    jh.e$c r0 = r4.f61275e
                    jh.e r0 = r0.f61270c
                    fh.d r1 = r0.f61258c
                    int r3 = r4.f61272b
                    int r2 = r2 + r3
                    java.lang.String r0 = r0.f61256a
                    java.lang.String r0 = r0.substring(r3, r2)
                    java.nio.charset.CharsetEncoder[] r1 = r1.f58165a
                    int r4 = r4.f61273c
                    r4 = r1[r4]
                    java.nio.charset.Charset r4 = r4.charset()
                    byte[] r4 = r0.getBytes(r4)
                    int r4 = r4.length
                    return r4
                L27:
                    return r2
            }

            public final java.lang.String toString() {
                    r5 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    ih.b r1 = r5.f61271a
                    r0.append(r1)
                    r2 = 40
                    r0.append(r2)
                    ih.b r2 = p188ih.b.ECI
                    jh.e$c r3 = r5.f61275e
                    if (r1 != r2) goto L2b
                    jh.e r1 = r3.f61270c
                    fh.d r1 = r1.f61258c
                    java.nio.charset.CharsetEncoder[] r1 = r1.f58165a
                    int r5 = r5.f61273c
                    r5 = r1[r5]
                    java.nio.charset.Charset r5 = r5.charset()
                    java.lang.String r5 = r5.displayName()
                    r0.append(r5)
                    goto L6c
                L2b:
                    jh.e r1 = r3.f61270c
                    java.lang.String r1 = r1.f61256a
                    int r2 = r5.f61272b
                    int r5 = r5.f61274d
                    int r5 = r5 + r2
                    java.lang.String r5 = r1.substring(r2, r5)
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    r2 = 0
                L3e:
                    int r3 = r5.length()
                    if (r2 >= r3) goto L65
                    char r3 = r5.charAt(r2)
                    r4 = 32
                    if (r3 < r4) goto L5d
                    char r3 = r5.charAt(r2)
                    r4 = 126(0x7e, float:1.77E-43)
                    if (r3 <= r4) goto L55
                    goto L5d
                L55:
                    char r3 = r5.charAt(r2)
                    r1.append(r3)
                    goto L62
                L5d:
                    r3 = 46
                    r1.append(r3)
                L62:
                    int r2 = r2 + 1
                    goto L3e
                L65:
                    java.lang.String r5 = r1.toString()
                    r0.append(r5)
                L6c:
                    r5 = 41
                    r0.append(r5)
                    java.lang.String r5 = r0.toString()
                    return r5
            }
        }

        public c(p209jh.e r14, p188ih.c r15, jh.e.b r16) {
                r13 = this;
                r6 = r15
                r13.<init>()
                r13.f61270c = r14
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r13.f61268a = r0
                r7 = 0
                r8 = r16
                r0 = r7
                r2 = r0
            L12:
                r9 = 1
                if (r8 == 0) goto L66
                int r3 = r8.f61265d
                int r5 = r0 + r3
                ih.b r0 = p188ih.b.BYTE
                int r4 = r8.f61264c
                jh.e$b r10 = r8.f61266e
                r3 = r2
                ih.b r2 = r8.f61262a
                if (r2 != r0) goto L28
                if (r10 != 0) goto L28
                if (r4 != 0) goto L2e
            L28:
                if (r10 == 0) goto L30
                int r0 = r10.f61264c
                if (r4 == r0) goto L30
            L2e:
                r11 = r9
                goto L31
            L30:
                r11 = r7
            L31:
                if (r11 == 0) goto L34
                goto L35
            L34:
                r9 = r3
            L35:
                if (r10 == 0) goto L40
                ih.b r0 = r10.f61262a
                if (r0 != r2) goto L40
                if (r11 == 0) goto L3e
                goto L40
            L3e:
                r12 = r5
                goto L4e
            L40:
                java.util.ArrayList r12 = r13.f61268a
                jh.e$c$a r0 = new jh.e$c$a
                int r3 = r8.f61263b
                r1 = r13
                r0.<init>(r1, r2, r3, r4, r5)
                r12.add(r7, r0)
                r12 = r7
            L4e:
                if (r11 == 0) goto L62
                java.util.ArrayList r11 = r13.f61268a
                jh.e$c$a r0 = new jh.e$c$a
                ih.b r2 = p188ih.b.ECI
                int r3 = r8.f61263b
                int r4 = r8.f61264c
                r5 = 0
                r1 = r13
                r0.<init>(r1, r2, r3, r4, r5)
                r11.add(r7, r0)
            L62:
                r2 = r9
                r8 = r10
                r0 = r12
                goto L12
            L66:
                r3 = r2
                boolean r0 = r14.f61257b
                if (r0 == 0) goto Lab
                java.util.ArrayList r0 = r13.f61268a
                java.lang.Object r0 = r0.get(r7)
                jh.e$c$a r0 = (jh.e.c.a) r0
                if (r0 == 0) goto L8b
                ih.b r2 = p188ih.b.ECI
                ih.b r0 = r0.f61271a
                if (r0 == r2) goto L8b
                if (r3 == 0) goto L8b
                java.util.ArrayList r8 = r13.f61268a
                jh.e$c$a r0 = new jh.e$c$a
                r5 = 0
                r3 = 0
                r4 = 0
                r1 = r13
                r0.<init>(r1, r2, r3, r4, r5)
                r8.add(r7, r0)
            L8b:
                java.util.ArrayList r0 = r13.f61268a
                java.lang.Object r0 = r0.get(r7)
                jh.e$c$a r0 = (jh.e.c.a) r0
                java.util.ArrayList r8 = r13.f61268a
                ih.b r0 = r0.f61271a
                ih.b r2 = p188ih.b.ECI
                if (r0 == r2) goto L9c
                goto L9d
            L9c:
                r7 = r9
            L9d:
                jh.e$c$a r0 = new jh.e$c$a
                ih.b r2 = p188ih.b.FNC1_FIRST_POSITION
                r5 = 0
                r3 = 0
                r4 = 0
                r1 = r13
                r0.<init>(r1, r2, r3, r4, r5)
                r8.add(r7, r0)
            Lab:
                int r0 = r6.f59892a
                int[] r2 = jh.e.a.f61260a
                r3 = 26
                r4 = 9
                if (r0 > r4) goto Lb8
                jh.e$d r5 = jh.e.d.SMALL
                goto Lbf
            Lb8:
                if (r0 > r3) goto Lbd
                jh.e$d r5 = jh.e.d.MEDIUM
                goto Lbf
            Lbd:
                jh.e$d r5 = jh.e.d.LARGE
            Lbf:
                int r5 = r5.ordinal()
                r2 = r2[r5]
                if (r2 == r9) goto Ld2
                r4 = 2
                if (r2 == r4) goto Lcf
                r9 = 27
                r3 = 40
                goto Ld3
            Lcf:
                r9 = 10
                goto Ld3
            Ld2:
                r3 = r4
            Ld3:
                int r2 = r13.a(r15)
            Ld7:
                ih.a r4 = r14.f61259d
                if (r0 >= r3) goto Le8
                ih.c r5 = p188ih.c.a(r0)
                boolean r5 = p209jh.c.c(r2, r5, r4)
                if (r5 != 0) goto Le8
                int r0 = r0 + 1
                goto Ld7
            Le8:
                if (r0 <= r9) goto Lf9
                int r3 = r0 + (-1)
                ih.c r3 = p188ih.c.a(r3)
                boolean r3 = p209jh.c.c(r2, r3, r4)
                if (r3 == 0) goto Lf9
                int r0 = r0 + (-1)
                goto Le8
            Lf9:
                ih.c r0 = p188ih.c.a(r0)
                r13.f61269b = r0
                return
        }

        public final int a(p188ih.c r12) {
                r11 = this;
                java.util.ArrayList r11 = r11.f61268a
                java.util.Iterator r11 = r11.iterator()
                r0 = 0
                r1 = r0
            L8:
                boolean r2 = r11.hasNext()
                if (r2 == 0) goto L6b
                java.lang.Object r2 = r11.next()
                jh.e$c$a r2 = (jh.e.c.a) r2
                ih.b r3 = r2.f61271a
                int r4 = r3.e(r12)
                int r5 = r4 + 4
                int[] r6 = jh.e.a.f61261b
                int r3 = r3.ordinal()
                r3 = r6[r3]
                int r6 = r2.f61274d
                r7 = 1
                if (r3 == r7) goto L66
                r8 = 2
                if (r3 == r8) goto L55
                r9 = 4
                r10 = 3
                if (r3 == r10) goto L41
                if (r3 == r9) goto L39
                r2 = 5
                if (r3 == r2) goto L36
                goto L69
            L36:
                int r5 = r4 + 12
                goto L69
            L39:
                int r2 = r2.a()
                int r2 = r2 * 8
                int r5 = r5 + r2
                goto L69
            L41:
                r2 = 3
                r3 = 10
                int r2 = J3.J.b(r6, r2, r3, r5)
                int r6 = r6 % 3
                if (r6 != r7) goto L4d
                goto L52
            L4d:
                if (r6 != r8) goto L51
                r9 = 7
                goto L52
            L51:
                r9 = r0
            L52:
                int r5 = r2 + r9
                goto L69
            L55:
                r2 = 2
                r3 = 11
                int r2 = J3.J.b(r6, r2, r3, r5)
                int r6 = r6 % 2
                if (r6 != r7) goto L62
                r3 = 6
                goto L63
            L62:
                r3 = r0
            L63:
                int r5 = r2 + r3
                goto L69
            L66:
                int r6 = r6 * 13
                int r5 = r5 + r6
            L69:
                int r1 = r1 + r5
                goto L8
            L6b:
                return r1
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.util.ArrayList r3 = r3.f61268a
                java.util.Iterator r3 = r3.iterator()
                r1 = 0
            Lc:
                boolean r2 = r3.hasNext()
                if (r2 == 0) goto L28
                java.lang.Object r2 = r3.next()
                jh.e$c$a r2 = (jh.e.c.a) r2
                if (r1 == 0) goto L1f
                java.lang.String r1 = ","
                r0.append(r1)
            L1f:
                java.lang.String r1 = r2.toString()
                r0.append(r1)
                r1 = r2
                goto Lc
            L28:
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<jh.e.d> {
        private static final /* synthetic */ jh.e.d[] $VALUES = null;
        public static final jh.e.d LARGE = null;
        public static final jh.e.d MEDIUM = null;
        public static final jh.e.d SMALL = null;
        private final java.lang.String description;

        static {
                jh.e$d r0 = new jh.e$d
                java.lang.String r1 = "version 1-9"
                java.lang.String r2 = "SMALL"
                r3 = 0
                r0.<init>(r2, r3, r1)
                jh.e.d.SMALL = r0
                jh.e$d r1 = new jh.e$d
                java.lang.String r2 = "version 10-26"
                java.lang.String r3 = "MEDIUM"
                r4 = 1
                r1.<init>(r3, r4, r2)
                jh.e.d.MEDIUM = r1
                jh.e$d r2 = new jh.e$d
                java.lang.String r3 = "version 27-40"
                java.lang.String r4 = "LARGE"
                r5 = 2
                r2.<init>(r4, r5, r3)
                jh.e.d.LARGE = r2
                jh.e$d[] r0 = new jh.e.d[]{r0, r1, r2}
                jh.e.d.$VALUES = r0
                return
        }

        public d(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.description = r3
                return
        }

        public static jh.e.d valueOf(java.lang.String r1) {
                java.lang.Class<jh.e$d> r0 = jh.e.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                jh.e$d r1 = (jh.e.d) r1
                return r1
        }

        public static jh.e.d[] values() {
                jh.e$d[] r0 = jh.e.d.$VALUES
                java.lang.Object r0 = r0.clone()
                jh.e$d[] r0 = (jh.e.d[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.description
                return r0
        }
    }

    public e(java.lang.String r1, java.nio.charset.Charset r2, boolean r3, p188ih.a r4) {
            r0 = this;
            r0.<init>()
            r0.f61256a = r1
            r0.f61257b = r3
            fh.d r3 = new fh.d
            r3.<init>(r1, r2)
            r0.f61258c = r3
            r0.f61259d = r4
            return
    }

    public static void a(jh.e.b[][][] r3, int r4, jh.e.b r5) {
            int r0 = r5.f61265d
            int r4 = r4 + r0
            r3 = r3[r4]
            int r4 = r5.f61264c
            r3 = r3[r4]
            ih.b r4 = r5.f61262a
            r0 = 0
            if (r4 != 0) goto Lf
            goto L39
        Lf:
            int[] r1 = jh.e.a.f61261b
            int r2 = r4.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L39
            r0 = 2
            if (r1 == r0) goto L23
            r2 = 3
            if (r1 == r2) goto L39
            r0 = 4
            if (r1 != r0) goto L25
        L23:
            r0 = r2
            goto L39
        L25:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Illegal mode "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
        L39:
            r4 = r3[r0]
            if (r4 == 0) goto L45
            int r1 = r5.f61267f
            int r4 = r4.f61267f
            if (r4 <= r1) goto L44
            goto L45
        L44:
            return
        L45:
            r3[r0] = r5
            return
    }

    public static boolean c(p188ih.b r2, char r3) {
            int[] r0 = jh.e.a.f61261b
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L30
            r1 = 2
            if (r2 == r1) goto L1e
            r1 = 3
            if (r2 == r1) goto L15
            r3 = 4
            if (r2 == r3) goto L2d
            goto L2e
        L15:
            r2 = 48
            if (r3 < r2) goto L2e
            r2 = 57
            if (r3 > r2) goto L2e
            goto L2d
        L1e:
            r2 = 96
            r1 = -1
            if (r3 >= r2) goto L28
            int[] r2 = p209jh.c.f61249a
            r2 = r2[r3]
            goto L2b
        L28:
            int[] r2 = p209jh.c.f61249a
            r2 = r1
        L2b:
            if (r2 == r1) goto L2e
        L2d:
            return r0
        L2e:
            r2 = 0
            return r2
        L30:
            java.lang.String r2 = java.lang.String.valueOf(r3)
            boolean r2 = p209jh.c.b(r2)
            return r2
    }

    public static p188ih.c e(jh.e.d r1) {
            int[] r0 = jh.e.a.f61260a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L1c
            r0 = 2
            if (r1 == r0) goto L15
            r1 = 40
            ih.c r1 = p188ih.c.a(r1)
            return r1
        L15:
            r1 = 26
            ih.c r1 = p188ih.c.a(r1)
            return r1
        L1c:
            r1 = 9
            ih.c r1 = p188ih.c.a(r1)
            return r1
    }

    public final void b(p188ih.c r13, jh.e.b[][][] r14, int r15, jh.e.b r16) {
            r12 = this;
            r3 = r15
            fh.d r0 = r12.f61258c
            java.nio.charset.CharsetEncoder[] r2 = r0.f58165a
            int r2 = r2.length
            java.lang.String r8 = ""
            java.nio.charset.CharsetEncoder[] r9 = r0.f58165a
            int r0 = r0.f58166b
            java.lang.String r10 = r12.f61256a
            if (r0 < 0) goto L2c
            char r4 = r10.charAt(r15)
            r5 = r9[r0]
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r8)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            boolean r4 = r5.canEncode(r4)
            if (r4 == 0) goto L2c
            int r2 = r0 + 1
        L2a:
            r11 = r2
            goto L2e
        L2c:
            r0 = 0
            goto L2a
        L2e:
            r4 = r0
        L2f:
            if (r4 >= r11) goto L5b
            char r0 = r10.charAt(r15)
            r2 = r9[r4]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r8)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            boolean r0 = r2.canEncode(r0)
            if (r0 == 0) goto L58
            jh.e$b r0 = new jh.e$b
            ih.b r2 = p188ih.b.BYTE
            r5 = 1
            r1 = r12
            r7 = r13
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            a(r14, r15, r0)
        L58:
            int r4 = r4 + 1
            goto L2f
        L5b:
            ih.b r2 = p188ih.b.KANJI
            char r0 = r10.charAt(r15)
            boolean r0 = c(r2, r0)
            if (r0 == 0) goto L75
            jh.e$b r0 = new jh.e$b
            r5 = 1
            r4 = 0
            r1 = r12
            r7 = r13
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            a(r14, r15, r0)
        L75:
            int r8 = r10.length()
            ih.b r2 = p188ih.b.ALPHANUMERIC
            char r0 = r10.charAt(r15)
            boolean r0 = c(r2, r0)
            r9 = 2
            r11 = 1
            if (r0 == 0) goto La6
            jh.e$b r0 = new jh.e$b
            int r1 = r3 + 1
            if (r1 >= r8) goto L9a
            char r1 = r10.charAt(r1)
            boolean r1 = c(r2, r1)
            if (r1 != 0) goto L98
            goto L9a
        L98:
            r5 = r9
            goto L9b
        L9a:
            r5 = r11
        L9b:
            r4 = 0
            r1 = r12
            r7 = r13
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            a(r14, r15, r0)
        La6:
            ih.b r2 = p188ih.b.NUMERIC
            char r0 = r10.charAt(r15)
            boolean r0 = c(r2, r0)
            if (r0 == 0) goto Le1
            jh.e$b r0 = new jh.e$b
            int r1 = r3 + 1
            if (r1 >= r8) goto Ld5
            char r1 = r10.charAt(r1)
            boolean r1 = c(r2, r1)
            if (r1 != 0) goto Lc3
            goto Ld5
        Lc3:
            int r1 = r3 + 2
            if (r1 >= r8) goto Ld3
            char r1 = r10.charAt(r1)
            boolean r1 = c(r2, r1)
            if (r1 != 0) goto Ld2
            goto Ld3
        Ld2:
            r9 = 3
        Ld3:
            r5 = r9
            goto Ld6
        Ld5:
            r5 = r11
        Ld6:
            r4 = 0
            r1 = r12
            r7 = r13
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            a(r14, r15, r0)
        Le1:
            return
    }

    public final jh.e.c d(p188ih.c r13) throws E8.i {
            r12 = this;
            java.lang.String r0 = r12.f61256a
            int r1 = r0.length()
            int r2 = r1 + 1
            fh.d r3 = r12.f61258c
            java.nio.charset.CharsetEncoder[] r4 = r3.f58165a
            int r4 = r4.length
            r5 = 3
            int[] r5 = new int[r5]
            r6 = 2
            r7 = 4
            r5[r6] = r7
            r6 = 1
            r5[r6] = r4
            r4 = 0
            r5[r4] = r2
            java.lang.Class<jh.e$b> r2 = jh.e.b.class
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r2, r5)
            jh.e$b[][][] r2 = (jh.e.b[][][]) r2
            r5 = 0
            r12.b(r13, r2, r4, r5)
        L26:
            java.nio.charset.CharsetEncoder[] r5 = r3.f58165a
            if (r6 > r1) goto L47
            r8 = r4
        L2b:
            int r9 = r5.length
            if (r8 >= r9) goto L44
            r9 = r4
        L2f:
            if (r9 >= r7) goto L41
            r10 = r2[r6]
            r10 = r10[r8]
            r10 = r10[r9]
            if (r10 == 0) goto L3e
            if (r6 >= r1) goto L3e
            r12.b(r13, r2, r6, r10)
        L3e:
            int r9 = r9 + 1
            goto L2f
        L41:
            int r8 = r8 + 1
            goto L2b
        L44:
            int r6 = r6 + 1
            goto L26
        L47:
            r3 = -1
            r6 = 2147483647(0x7fffffff, float:NaN)
            r9 = r4
            r8 = r6
            r6 = r3
        L4e:
            int r10 = r5.length
            if (r9 >= r10) goto L69
            r10 = r4
        L52:
            if (r10 >= r7) goto L66
            r11 = r2[r1]
            r11 = r11[r9]
            r11 = r11[r10]
            if (r11 == 0) goto L63
            int r11 = r11.f61267f
            if (r11 >= r8) goto L63
            r3 = r9
            r6 = r10
            r8 = r11
        L63:
            int r10 = r10 + 1
            goto L52
        L66:
            int r9 = r9 + 1
            goto L4e
        L69:
            if (r3 < 0) goto L77
            jh.e$c r0 = new jh.e$c
            r1 = r2[r1]
            r1 = r1[r3]
            r1 = r1[r6]
            r0.<init>(r12, r13, r1)
            return r0
        L77:
            E8.i r12 = new E8.i
            java.lang.String r13 = "Internal error: failed to encode \""
            java.lang.String r1 = "\""
            java.lang.String r13 = F9.j.c(r13, r0, r1)
            r12.<init>(r13)
            throw r12
    }
}
