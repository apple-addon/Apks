package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2882e {

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f31269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Object f31270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.glance.appwidget.protobuf.C2893p f31271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31272e;

        public a(androidx.glance.appwidget.protobuf.C2893p r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f31271d = r1
                return
        }
    }

    public static int a(byte[] r2, int r3, androidx.glance.appwidget.protobuf.C2882e.a r4) throws androidx.glance.appwidget.protobuf.A {
            int r3 = g(r2, r3, r4)
            int r0 = r4.f31268a
            if (r0 < 0) goto L20
            int r1 = r2.length
            int r1 = r1 - r3
            if (r0 > r1) goto L1b
            if (r0 != 0) goto L13
            androidx.glance.appwidget.protobuf.i$f r2 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
            r4.f31270c = r2
            return r3
        L13:
            androidx.glance.appwidget.protobuf.i$f r2 = androidx.glance.appwidget.protobuf.AbstractC2886i.f(r2, r3, r0)
            r4.f31270c = r2
            int r3 = r3 + r0
            return r3
        L1b:
            androidx.glance.appwidget.protobuf.A r2 = androidx.glance.appwidget.protobuf.A.g()
            throw r2
        L20:
            androidx.glance.appwidget.protobuf.A r2 = androidx.glance.appwidget.protobuf.A.e()
            throw r2
    }

    public static int b(int r2, byte[] r3) {
            r0 = r3[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r1 = r2 + 1
            r1 = r3[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            int r1 = r2 + 2
            r1 = r3[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = r0 | r1
            int r2 = r2 + 3
            r2 = r3[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 24
            r2 = r2 | r0
            return r2
    }

    public static long c(int r7, byte[] r8) {
            r0 = r8[r7]
            long r0 = (long) r0
            r2 = 255(0xff, double:1.26E-321)
            long r0 = r0 & r2
            int r4 = r7 + 1
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 8
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 2
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 16
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 3
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 24
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 4
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 32
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 5
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 40
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r7 + 6
            r4 = r8[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 48
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r7 = r7 + 7
            r7 = r8[r7]
            long r7 = (long) r7
            long r7 = r7 & r2
            r2 = 56
            long r7 = r7 << r2
            long r7 = r7 | r0
            return r7
    }

    public static int d(androidx.glance.appwidget.protobuf.g0<?> r7, int r8, byte[] r9, int r10, int r11, androidx.glance.appwidget.protobuf.C2902z.e<?> r12, androidx.glance.appwidget.protobuf.C2882e.a r13) throws java.io.IOException {
            java.lang.Object r0 = r7.d()
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            int r7 = k(r0, r1, r2, r3, r4, r5)
            r1.b(r0)
            r5.f31270c = r0
            r12.add(r0)
        L15:
            if (r7 >= r4) goto L3a
            r6 = r5
            r5 = r4
            int r4 = g(r2, r7, r6)
            int r9 = r6.f31268a
            if (r8 == r9) goto L22
            goto L3a
        L22:
            r3 = r2
            r2 = r1
            java.lang.Object r1 = r2.d()
            int r7 = k(r1, r2, r3, r4, r5, r6)
            r9 = r1
            r1 = r2
            r2 = r3
            r4 = r5
            r5 = r6
            r1.b(r9)
            r5.f31270c = r9
            r12.add(r9)
            goto L15
        L3a:
            return r7
    }

    public static int e(int r8, byte[] r9, int r10, int r11, androidx.glance.appwidget.protobuf.n0 r12, androidx.glance.appwidget.protobuf.C2882e.a r13) throws androidx.glance.appwidget.protobuf.A {
            int r0 = r8 >>> 3
            if (r0 == 0) goto Lb2
            r0 = r8 & 7
            if (r0 == 0) goto La2
            r1 = 1
            if (r0 == r1) goto L93
            r2 = 2
            if (r0 == r2) goto L6a
            r2 = 3
            if (r0 == r2) goto L27
            r11 = 5
            if (r0 != r11) goto L22
            int r9 = b(r10, r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r12.c(r8, r9)
            int r10 = r10 + 4
            return r10
        L22:
            androidx.glance.appwidget.protobuf.A r8 = androidx.glance.appwidget.protobuf.A.a()
            throw r8
        L27:
            androidx.glance.appwidget.protobuf.n0 r6 = new androidx.glance.appwidget.protobuf.n0
            r6.<init>()
            r0 = r8 & (-8)
            r0 = r0 | 4
            int r2 = r13.f31272e
            int r2 = r2 + r1
            r13.f31272e = r2
            r3 = 100
            if (r2 >= r3) goto L62
            r2 = 0
        L3a:
            if (r10 >= r11) goto L45
            int r4 = g(r9, r10, r13)
            int r2 = r13.f31268a
            if (r2 != r0) goto L48
            r10 = r4
        L45:
            r5 = r11
            r7 = r13
            goto L50
        L48:
            r3 = r9
            r5 = r11
            r7 = r13
            int r10 = e(r2, r3, r4, r5, r6, r7)
            goto L3a
        L50:
            int r9 = r7.f31272e
            int r9 = r9 - r1
            r7.f31272e = r9
            if (r10 > r5) goto L5d
            if (r2 != r0) goto L5d
            r12.c(r8, r6)
            return r10
        L5d:
            androidx.glance.appwidget.protobuf.A r8 = androidx.glance.appwidget.protobuf.A.f()
            throw r8
        L62:
            androidx.glance.appwidget.protobuf.A r8 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r9 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r8.<init>(r9)
            throw r8
        L6a:
            r3 = r9
            r7 = r13
            int r9 = g(r3, r10, r7)
            int r10 = r7.f31268a
            if (r10 < 0) goto L8e
            int r11 = r3.length
            int r11 = r11 - r9
            if (r10 > r11) goto L89
            if (r10 != 0) goto L80
            androidx.glance.appwidget.protobuf.i$f r11 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
            r12.c(r8, r11)
            goto L87
        L80:
            androidx.glance.appwidget.protobuf.i$f r11 = androidx.glance.appwidget.protobuf.AbstractC2886i.f(r3, r9, r10)
            r12.c(r8, r11)
        L87:
            int r9 = r9 + r10
            return r9
        L89:
            androidx.glance.appwidget.protobuf.A r8 = androidx.glance.appwidget.protobuf.A.g()
            throw r8
        L8e:
            androidx.glance.appwidget.protobuf.A r8 = androidx.glance.appwidget.protobuf.A.e()
            throw r8
        L93:
            r3 = r9
            long r0 = c(r10, r3)
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            r12.c(r8, r9)
            int r10 = r10 + 8
            return r10
        La2:
            r3 = r9
            r7 = r13
            int r9 = i(r3, r10, r7)
            long r10 = r7.f31269b
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            r12.c(r8, r10)
            return r9
        Lb2:
            androidx.glance.appwidget.protobuf.A r8 = androidx.glance.appwidget.protobuf.A.a()
            throw r8
    }

    public static int f(int r2, byte[] r3, int r4, androidx.glance.appwidget.protobuf.C2882e.a r5) {
            r2 = r2 & 127(0x7f, float:1.78E-43)
            int r0 = r4 + 1
            r1 = r3[r4]
            if (r1 < 0) goto Le
            int r3 = r1 << 7
            r2 = r2 | r3
            r5.f31268a = r2
            return r0
        Le:
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r1 = r1 << 7
            r2 = r2 | r1
            int r1 = r4 + 2
            r0 = r3[r0]
            if (r0 < 0) goto L1f
            int r3 = r0 << 14
            r2 = r2 | r3
            r5.f31268a = r2
            return r1
        L1f:
            r0 = r0 & 127(0x7f, float:1.78E-43)
            int r0 = r0 << 14
            r2 = r2 | r0
            int r0 = r4 + 3
            r1 = r3[r1]
            if (r1 < 0) goto L30
            int r3 = r1 << 21
            r2 = r2 | r3
            r5.f31268a = r2
            return r0
        L30:
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r1 = r1 << 21
            r2 = r2 | r1
            int r4 = r4 + 4
            r0 = r3[r0]
            if (r0 < 0) goto L41
            int r3 = r0 << 28
            r2 = r2 | r3
            r5.f31268a = r2
            return r4
        L41:
            r0 = r0 & 127(0x7f, float:1.78E-43)
            int r0 = r0 << 28
            r2 = r2 | r0
        L46:
            int r0 = r4 + 1
            r4 = r3[r4]
            if (r4 >= 0) goto L4e
            r4 = r0
            goto L46
        L4e:
            r5.f31268a = r2
            return r0
    }

    public static int g(byte[] r1, int r2, androidx.glance.appwidget.protobuf.C2882e.a r3) {
            int r0 = r2 + 1
            r2 = r1[r2]
            if (r2 < 0) goto L9
            r3.f31268a = r2
            return r0
        L9:
            int r1 = f(r2, r1, r0, r3)
            return r1
    }

    public static int h(int r2, byte[] r3, int r4, int r5, androidx.glance.appwidget.protobuf.C2902z.e<?> r6, androidx.glance.appwidget.protobuf.C2882e.a r7) {
            androidx.glance.appwidget.protobuf.y r6 = (androidx.glance.appwidget.protobuf.C2901y) r6
            int r4 = g(r3, r4, r7)
            int r0 = r7.f31268a
            r6.e(r0)
        Lb:
            if (r4 >= r5) goto L20
            int r0 = g(r3, r4, r7)
            int r1 = r7.f31268a
            if (r2 == r1) goto L16
            goto L20
        L16:
            int r4 = g(r3, r0, r7)
            int r0 = r7.f31268a
            r6.e(r0)
            goto Lb
        L20:
            return r4
    }

    public static int i(byte[] r9, int r10, androidx.glance.appwidget.protobuf.C2882e.a r11) {
            int r0 = r10 + 1
            r1 = r9[r10]
            long r1 = (long) r1
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto Le
            r11.f31269b = r1
            return r0
        Le:
            r3 = 127(0x7f, double:6.27E-322)
            long r1 = r1 & r3
            int r10 = r10 + 2
            r0 = r9[r0]
            r3 = r0 & 127(0x7f, float:1.78E-43)
            long r3 = (long) r3
            r5 = 7
            long r3 = r3 << r5
            long r1 = r1 | r3
            r3 = r5
        L1c:
            if (r0 >= 0) goto L2c
            int r0 = r10 + 1
            r10 = r9[r10]
            int r3 = r3 + r5
            r4 = r10 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r4
            long r6 = r6 << r3
            long r1 = r1 | r6
            r8 = r0
            r0 = r10
            r10 = r8
            goto L1c
        L2c:
            r11.f31269b = r1
            return r10
    }

    public static int j(java.lang.Object r3, androidx.glance.appwidget.protobuf.g0 r4, byte[] r5, int r6, int r7, int r8, androidx.glance.appwidget.protobuf.C2882e.a r9) throws java.io.IOException {
            androidx.glance.appwidget.protobuf.V r4 = (androidx.glance.appwidget.protobuf.V) r4
            int r0 = r9.f31272e
            int r0 = r0 + 1
            r9.f31272e = r0
            r1 = 100
            if (r0 >= r1) goto L1c
            r2 = r4
            r4 = r3
            r3 = r2
            int r3 = r3.G(r4, r5, r6, r7, r8, r9)
            int r5 = r9.f31272e
            int r5 = r5 + (-1)
            r9.f31272e = r5
            r9.f31270c = r4
            return r3
        L1c:
            androidx.glance.appwidget.protobuf.A r3 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r4 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r3.<init>(r4)
            throw r3
    }

    public static int k(java.lang.Object r6, androidx.glance.appwidget.protobuf.g0 r7, byte[] r8, int r9, int r10, androidx.glance.appwidget.protobuf.C2882e.a r11) throws java.io.IOException {
            int r0 = r9 + 1
            r9 = r8[r9]
            if (r9 >= 0) goto Lc
            int r0 = f(r9, r8, r0, r11)
            int r9 = r11.f31268a
        Lc:
            r3 = r0
            if (r9 < 0) goto L36
            int r10 = r10 - r3
            if (r9 > r10) goto L36
            int r10 = r11.f31272e
            int r10 = r10 + 1
            r11.f31272e = r10
            r0 = 100
            if (r10 >= r0) goto L2e
            int r4 = r3 + r9
            r1 = r6
            r0 = r7
            r2 = r8
            r5 = r11
            r0.h(r1, r2, r3, r4, r5)
            int r6 = r5.f31272e
            int r6 = r6 + (-1)
            r5.f31272e = r6
            r5.f31270c = r1
            return r4
        L2e:
            androidx.glance.appwidget.protobuf.A r6 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r7 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r6.<init>(r7)
            throw r6
        L36:
            androidx.glance.appwidget.protobuf.A r6 = androidx.glance.appwidget.protobuf.A.g()
            throw r6
    }

    public static int l(int r2, byte[] r3, int r4, int r5, androidx.glance.appwidget.protobuf.C2882e.a r6) throws androidx.glance.appwidget.protobuf.A {
            int r0 = r2 >>> 3
            if (r0 == 0) goto L4b
            r0 = r2 & 7
            if (r0 == 0) goto L46
            r1 = 1
            if (r0 == r1) goto L43
            r1 = 2
            if (r0 == r1) goto L3b
            r1 = 3
            if (r0 == r1) goto L1c
            r2 = 5
            if (r0 != r2) goto L17
            int r4 = r4 + 4
            return r4
        L17:
            androidx.glance.appwidget.protobuf.A r2 = androidx.glance.appwidget.protobuf.A.a()
            throw r2
        L1c:
            r2 = r2 & (-8)
            r2 = r2 | 4
            r0 = 0
        L21:
            if (r4 >= r5) goto L31
            int r4 = g(r3, r4, r6)
            int r0 = r6.f31268a
            if (r0 != r2) goto L2c
            goto L31
        L2c:
            int r4 = l(r0, r3, r4, r5, r6)
            goto L21
        L31:
            if (r4 > r5) goto L36
            if (r0 != r2) goto L36
            return r4
        L36:
            androidx.glance.appwidget.protobuf.A r2 = androidx.glance.appwidget.protobuf.A.f()
            throw r2
        L3b:
            int r2 = g(r3, r4, r6)
            int r3 = r6.f31268a
            int r2 = r2 + r3
            return r2
        L43:
            int r4 = r4 + 8
            return r4
        L46:
            int r2 = i(r3, r4, r6)
            return r2
        L4b:
            androidx.glance.appwidget.protobuf.A r2 = androidx.glance.appwidget.protobuf.A.a()
            throw r2
    }
}
