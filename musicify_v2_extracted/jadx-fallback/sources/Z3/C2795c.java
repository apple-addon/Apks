package Z3;

/* JADX INFO: renamed from: Z3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2795c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28030a = null;

    /* JADX INFO: renamed from: Z3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f28031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f28032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f28033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f28034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f28035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f28036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f28037g;
    }

    /* JADX INFO: renamed from: Z3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28040c;

        public b(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f28038a = r1
                r0.f28039b = r2
                r0.f28040c = r3
                return
        }
    }

    static {
            r0 = 14
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048} // fill-array
            Z3.C2795c.f28030a = r0
            return
    }

    public static void a(int r2, C3.K r3) {
            r0 = 7
            r3.K(r0)
            byte[] r3 = r3.f1638a
            r0 = 0
            r1 = -84
            r3[r0] = r1
            r0 = 1
            r1 = 64
            r3[r0] = r1
            r0 = 2
            r1 = -1
            r3[r0] = r1
            r0 = 3
            r3[r0] = r1
            int r0 = r2 >> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            byte r0 = (byte) r0
            r1 = 4
            r3[r1] = r0
            int r0 = r2 >> 8
            r0 = r0 & 255(0xff, float:3.57E-43)
            byte r0 = (byte) r0
            r1 = 5
            r3[r1] = r0
            r2 = r2 & 255(0xff, float:3.57E-43)
            byte r2 = (byte) r2
            r0 = 6
            r3[r0] = r2
            return
    }

    public static Z3.C2795c.b b(C3.I r9) {
            r0 = 16
            int r1 = r9.g(r0)
            int r0 = r9.g(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r9.g(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r1 = 2
            int r2 = r9.g(r1)
            r4 = 3
            if (r2 != r4) goto L32
        L29:
            r9.g(r1)
            boolean r2 = r9.f()
            if (r2 != 0) goto L29
        L32:
            r2 = 10
            int r2 = r9.g(r2)
            boolean r5 = r9.f()
            if (r5 == 0) goto L47
            int r5 = r9.g(r4)
            if (r5 <= 0) goto L47
            r9.o(r1)
        L47:
            boolean r5 = r9.f()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r5 == 0) goto L55
            r5 = r7
            goto L56
        L55:
            r5 = r6
        L56:
            int r9 = r9.g(r3)
            int[] r8 = Z3.C2795c.f28030a
            if (r5 != r6) goto L65
            r6 = 13
            if (r9 != r6) goto L65
            r9 = r8[r9]
            goto L93
        L65:
            if (r5 != r7) goto L92
            r6 = 14
            if (r9 >= r6) goto L92
            r6 = r8[r9]
            int r2 = r2 % 5
            r7 = 1
            r8 = 8
            if (r2 == r7) goto L8b
            r7 = 11
            if (r2 == r1) goto L86
            if (r2 == r4) goto L8b
            if (r2 == r3) goto L7d
            goto L90
        L7d:
            if (r9 == r4) goto L83
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
        L83:
            int r9 = r6 + 1
            goto L93
        L86:
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
            goto L83
        L8b:
            if (r9 == r4) goto L83
            if (r9 != r8) goto L90
            goto L83
        L90:
            r9 = r6
            goto L93
        L92:
            r9 = 0
        L93:
            Z3.c$b r1 = new Z3.c$b
            r1.<init>(r5, r0, r9)
            return r1
    }

    public static void c(C3.I r4, Z3.C2795c.a r5) throws p509z3.B {
            r0 = 5
            int r1 = r4.g(r0)
            r2 = 2
            r4.o(r2)
            boolean r2 = r4.f()
            if (r2 == 0) goto L12
            r4.o(r0)
        L12:
            r0 = 7
            if (r1 < r0) goto L1c
            r0 = 10
            if (r1 > r0) goto L1c
            r4.n()
        L1c:
            boolean r0 = r4.f()
            if (r0 == 0) goto L42
            r0 = 3
            int r0 = r4.g(r0)
            int r2 = r5.f28032b
            r3 = -1
            if (r2 != r3) goto L39
            if (r1 < 0) goto L39
            r2 = 15
            if (r1 > r2) goto L39
            if (r0 == 0) goto L37
            r2 = 1
            if (r0 != r2) goto L39
        L37:
            r5.f28032b = r1
        L39:
            boolean r5 = r4.f()
            if (r5 == 0) goto L42
            e(r4)
        L42:
            return
    }

    public static void d(C3.I r6, Z3.C2795c.a r7) throws p509z3.B {
            r0 = 2
            r6.o(r0)
            boolean r1 = r6.f()
            r2 = 8
            int r2 = r6.g(r2)
            r3 = 0
        Lf:
            if (r3 >= r2) goto L45
            r6.o(r0)
            boolean r4 = r6.f()
            if (r4 == 0) goto L1e
            r4 = 5
            r6.o(r4)
        L1e:
            if (r1 == 0) goto L26
            r4 = 24
            r6.o(r4)
            goto L42
        L26:
            boolean r4 = r6.f()
            r5 = 4
            if (r4 == 0) goto L3f
            boolean r4 = r6.f()
            if (r4 != 0) goto L36
            r6.o(r5)
        L36:
            r4 = 6
            int r4 = r6.g(r4)
            int r4 = r4 + 1
            r7.f28033c = r4
        L3f:
            r6.o(r5)
        L42:
            int r3 = r3 + 1
            goto Lf
        L45:
            boolean r7 = r6.f()
            if (r7 == 0) goto L58
            r7 = 3
            r6.o(r7)
            boolean r7 = r6.f()
            if (r7 == 0) goto L58
            e(r6)
        L58:
            return
    }

    public static void e(C3.I r2) throws p509z3.B {
            r0 = 6
            int r0 = r2.g(r0)
            r1 = 2
            if (r0 < r1) goto L12
            r1 = 42
            if (r0 > r1) goto L12
            int r0 = r0 * 8
            r2.o(r0)
            return
        L12:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r0 = "Invalid language tag bytes number: %d. Must be between 2 and 42."
            java.lang.String r2 = java.lang.String.format(r0, r2)
            z3.B r2 = p509z3.B.c(r2)
            throw r2
    }
}
