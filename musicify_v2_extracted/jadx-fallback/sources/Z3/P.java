package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String[] f28010a;

        public a(java.lang.String[] r1) {
                r0 = this;
                r0.<init>()
                r0.f28010a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f28011a;

        public b(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f28011a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f28015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f28016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f28017f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f28018g;

        public c(int r1, int r2, int r3, int r4, int r5, int r6, byte[] r7) {
                r0 = this;
                r0.<init>()
                r0.f28012a = r1
                r0.f28013b = r2
                r0.f28014c = r3
                r0.f28015d = r4
                r0.f28016e = r5
                r0.f28017f = r6
                r0.f28018g = r7
                return
        }
    }

    public static int a(int r1) {
            r0 = 0
        L1:
            if (r1 <= 0) goto L8
            int r0 = r0 + 1
            int r1 = r1 >>> 1
            goto L1
        L8:
            return r0
    }

    public static p509z3.z b(java.util.List<java.lang.String> r8) {
            r0 = 1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r3 = r2
        L8:
            int r4 = r8.size()
            if (r3 >= r4) goto L5c
            java.lang.Object r4 = r8.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            int r5 = C3.d0.f1720a
            java.lang.String r5 = "="
            r6 = 2
            java.lang.String[] r5 = r4.split(r5, r6)
            int r7 = r5.length
            if (r7 == r6) goto L2a
            java.lang.String r5 = "Failed to parse Vorbis comment: "
            java.lang.String r4 = r5.concat(r4)
            C3.C1005x.g(r4)
            goto L5a
        L2a:
            r4 = r5[r2]
            java.lang.String r6 = "METADATA_BLOCK_PICTURE"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L4e
            r4 = r5[r0]     // Catch: java.lang.RuntimeException -> L47
            byte[] r4 = android.util.Base64.decode(r4, r2)     // Catch: java.lang.RuntimeException -> L47
            C3.K r5 = new C3.K     // Catch: java.lang.RuntimeException -> L47
            r5.<init>(r4)     // Catch: java.lang.RuntimeException -> L47
            l4.a r4 = p237l4.a.b(r5)     // Catch: java.lang.RuntimeException -> L47
            r1.add(r4)     // Catch: java.lang.RuntimeException -> L47
            goto L5a
        L47:
            r4 = move-exception
            java.lang.String r5 = "Failed to parse vorbis picture"
            C3.C1005x.h(r5, r4)
            goto L5a
        L4e:
            q4.a r4 = new q4.a
            r6 = r5[r2]
            r5 = r5[r0]
            r4.<init>(r6, r5)
            r1.add(r4)
        L5a:
            int r3 = r3 + r0
            goto L8
        L5c:
            boolean r8 = r1.isEmpty()
            if (r8 == 0) goto L64
            r8 = 0
            goto L69
        L64:
            z3.z r8 = new z3.z
            r8.<init>(r1)
        L69:
            return r8
    }

    public static Z3.P.a c(C3.K r5, boolean r6, boolean r7) throws p509z3.B {
            r0 = 0
            if (r6 == 0) goto L7
            r6 = 3
            d(r6, r5, r0)
        L7:
            long r1 = r5.r()
            int r6 = (int) r1
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            r5.y(r6, r1)
            long r1 = r5.r()
            int r6 = (int) r1
            java.lang.String[] r6 = new java.lang.String[r6]
        L18:
            long r3 = (long) r0
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 >= 0) goto L2d
            long r3 = r5.r()
            int r3 = (int) r3
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r3 = r5.y(r3, r4)
            r6[r0] = r3
            int r0 = r0 + 1
            goto L18
        L2d:
            if (r7 == 0) goto L40
            int r5 = r5.A()
            r5 = r5 & 1
            if (r5 == 0) goto L38
            goto L40
        L38:
            java.lang.String r5 = "framing bit expected to be set"
            r6 = 0
            z3.B r5 = p509z3.B.a(r6, r5)
            throw r5
        L40:
            Z3.P$a r5 = new Z3.P$a
            r5.<init>(r6)
            return r5
    }

    public static boolean d(int r3, C3.K r4, boolean r5) throws p509z3.B {
            int r0 = r4.a()
            r1 = 7
            r2 = 0
            if (r0 >= r1) goto L22
            if (r5 == 0) goto Lb
            goto L77
        Lb:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "too short header: "
            r3.<init>(r5)
            int r4 = r4.a()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            z3.B r3 = p509z3.B.a(r2, r3)
            throw r3
        L22:
            int r0 = r4.A()
            if (r0 == r3) goto L42
            if (r5 == 0) goto L2b
            goto L77
        L2b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "expected header type "
            r4.<init>(r5)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            z3.B r3 = p509z3.B.a(r2, r3)
            throw r3
        L42:
            int r3 = r4.A()
            r0 = 118(0x76, float:1.65E-43)
            if (r3 != r0) goto L75
            int r3 = r4.A()
            r0 = 111(0x6f, float:1.56E-43)
            if (r3 != r0) goto L75
            int r3 = r4.A()
            r0 = 114(0x72, float:1.6E-43)
            if (r3 != r0) goto L75
            int r3 = r4.A()
            r0 = 98
            if (r3 != r0) goto L75
            int r3 = r4.A()
            r0 = 105(0x69, float:1.47E-43)
            if (r3 != r0) goto L75
            int r3 = r4.A()
            r4 = 115(0x73, float:1.61E-43)
            if (r3 == r4) goto L73
            goto L75
        L73:
            r3 = 1
            return r3
        L75:
            if (r5 == 0) goto L79
        L77:
            r3 = 0
            return r3
        L79:
            java.lang.String r3 = "expected characters 'vorbis'"
            z3.B r3 = p509z3.B.a(r2, r3)
            throw r3
    }
}
