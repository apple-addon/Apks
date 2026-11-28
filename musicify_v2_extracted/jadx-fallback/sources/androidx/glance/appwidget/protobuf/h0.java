package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Class<?> f31285a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.m0<?, ?> f31286b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.o0 f31287c = null;

    static {
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            r0 = 0
            java.lang.String r1 = "androidx.glance.appwidget.protobuf.GeneratedMessage"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> La
            goto Lb
        La:
            r1 = r0
        Lb:
            androidx.glance.appwidget.protobuf.h0.f31285a = r1
            androidx.glance.appwidget.protobuf.d0 r1 = androidx.glance.appwidget.protobuf.d0.f31265c     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = "androidx.glance.appwidget.protobuf.UnknownFieldSetSchema"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L16
            goto L17
        L16:
            r1 = r0
        L17:
            if (r1 != 0) goto L1a
            goto L2a
        L1a:
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L2a
            java.lang.reflect.Constructor r1 = r1.getConstructor(r3)     // Catch: java.lang.Throwable -> L2a
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r1 = r1.newInstance(r2)     // Catch: java.lang.Throwable -> L2a
            androidx.glance.appwidget.protobuf.m0 r1 = (androidx.glance.appwidget.protobuf.m0) r1     // Catch: java.lang.Throwable -> L2a
            r0 = r1
        L2a:
            androidx.glance.appwidget.protobuf.h0.f31286b = r0
            androidx.glance.appwidget.protobuf.o0 r0 = new androidx.glance.appwidget.protobuf.o0
            r0.<init>()
            androidx.glance.appwidget.protobuf.h0.f31287c = r0
            return
    }

    public static void A(int r3, java.util.List<java.lang.Integer> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto Laf
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Laf
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L57
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            if (r6 == 0) goto L44
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31388c
            if (r3 >= r0) goto L2e
            int r0 = r4.g(r3)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.e(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2e:
            r5.A(r6)
        L31:
            int r3 = r4.f31388c
            if (r2 >= r3) goto Laf
            int r3 = r4.g(r2)
            int r6 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r6
            r5.A(r3)
            int r2 = r2 + 1
            goto L31
        L44:
            int r6 = r4.f31388c
            if (r2 >= r6) goto Laf
            int r6 = r4.g(r2)
            int r0 = r6 << 1
            int r6 = r6 >> 31
            r6 = r6 ^ r0
            r5.z(r3, r6)
            int r2 = r2 + 1
            goto L44
        L57:
            if (r6 == 0) goto L94
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L5e:
            int r0 = r4.size()
            if (r3 >= r0) goto L76
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.e(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L5e
        L76:
            r5.A(r6)
        L79:
            int r3 = r4.size()
            if (r2 >= r3) goto Laf
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r6 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r6
            r5.A(r3)
            int r2 = r2 + 1
            goto L79
        L94:
            int r6 = r4.size()
            if (r2 >= r6) goto Laf
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r0 = r6 << 1
            int r6 = r6 >> 31
            r6 = r6 ^ r0
            r5.z(r3, r6)
            int r2 = r2 + 1
            goto L94
        Laf:
            return
    }

    public static void B(int r9, java.util.List<java.lang.Long> r10, androidx.glance.appwidget.protobuf.t0 r11, boolean r12) throws java.io.IOException {
            if (r10 == 0) goto Lae
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Lae
            androidx.glance.appwidget.protobuf.m r11 = (androidx.glance.appwidget.protobuf.C2890m) r11
            r11.getClass()
            boolean r0 = r10 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 63
            r2 = 1
            r3 = 2
            androidx.glance.appwidget.protobuf.l r11 = r11.f31345a
            r4 = 0
            if (r0 == 0) goto L58
            androidx.glance.appwidget.protobuf.I r10 = (androidx.glance.appwidget.protobuf.I) r10
            if (r12 == 0) goto L46
            r11.y(r9, r3)
            r9 = r4
            r12 = r9
        L21:
            int r0 = r10.f31230c
            if (r9 >= r0) goto L31
            long r5 = r10.g(r9)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f(r5)
            int r12 = r12 + r0
            int r9 = r9 + 1
            goto L21
        L31:
            r11.A(r12)
        L34:
            int r9 = r10.f31230c
            if (r4 >= r9) goto Lae
            long r5 = r10.g(r4)
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            r11.C(r5)
            int r4 = r4 + 1
            goto L34
        L46:
            int r12 = r10.f31230c
            if (r4 >= r12) goto Lae
            long r5 = r10.g(r4)
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            r11.B(r9, r5)
            int r4 = r4 + 1
            goto L46
        L58:
            if (r12 == 0) goto L94
            r11.y(r9, r3)
            r9 = r4
            r12 = r9
        L5f:
            int r0 = r10.size()
            if (r9 >= r0) goto L77
            java.lang.Object r0 = r10.get(r9)
            java.lang.Long r0 = (java.lang.Long) r0
            long r5 = r0.longValue()
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f(r5)
            int r12 = r12 + r0
            int r9 = r9 + 1
            goto L5f
        L77:
            r11.A(r12)
        L7a:
            int r9 = r10.size()
            if (r4 >= r9) goto Lae
            java.lang.Object r9 = r10.get(r4)
            java.lang.Long r9 = (java.lang.Long) r9
            long r5 = r9.longValue()
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            r11.C(r5)
            int r4 = r4 + 1
            goto L7a
        L94:
            int r12 = r10.size()
            if (r4 >= r12) goto Lae
            java.lang.Object r12 = r10.get(r4)
            java.lang.Long r12 = (java.lang.Long) r12
            long r5 = r12.longValue()
            long r7 = r5 << r2
            long r5 = r5 >> r1
            long r5 = r5 ^ r7
            r11.B(r9, r5)
            int r4 = r4 + 1
            goto L94
        Lae:
            return
    }

    public static void C(int r4, java.util.List<java.lang.String> r5, androidx.glance.appwidget.protobuf.t0 r6) throws java.io.IOException {
            if (r5 == 0) goto L45
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L45
            androidx.glance.appwidget.protobuf.m r6 = (androidx.glance.appwidget.protobuf.C2890m) r6
            r6.getClass()
            boolean r0 = r5 instanceof androidx.glance.appwidget.protobuf.E
            androidx.glance.appwidget.protobuf.l r6 = r6.f31345a
            r1 = 0
            if (r0 == 0) goto L33
            r0 = r5
            androidx.glance.appwidget.protobuf.E r0 = (androidx.glance.appwidget.protobuf.E) r0
        L17:
            int r2 = r5.size()
            if (r1 >= r2) goto L45
            java.lang.Object r2 = r0.w()
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L2b
            java.lang.String r2 = (java.lang.String) r2
            r6.x(r4, r2)
            goto L30
        L2b:
            androidx.glance.appwidget.protobuf.i r2 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r2
            r6.n(r4, r2)
        L30:
            int r1 = r1 + 1
            goto L17
        L33:
            int r0 = r5.size()
            if (r1 >= r0) goto L45
            java.lang.Object r0 = r5.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r6.x(r4, r0)
            int r1 = r1 + 1
            goto L33
        L45:
            return
    }

    public static void D(int r3, java.util.List<java.lang.Integer> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9b
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4d
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            if (r6 == 0) goto L3f
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31388c
            if (r3 >= r0) goto L2e
            int r0 = r4.g(r3)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2e:
            r5.A(r6)
        L31:
            int r3 = r4.f31388c
            if (r2 >= r3) goto L9b
            int r3 = r4.g(r2)
            r5.A(r3)
            int r2 = r2 + 1
            goto L31
        L3f:
            int r6 = r4.f31388c
            if (r2 >= r6) goto L9b
            int r6 = r4.g(r2)
            r5.z(r3, r6)
            int r2 = r2 + 1
            goto L3f
        L4d:
            if (r6 == 0) goto L85
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L54:
            int r0 = r4.size()
            if (r3 >= r0) goto L6c
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L54
        L6c:
            r5.A(r6)
        L6f:
            int r3 = r4.size()
            if (r2 >= r3) goto L9b
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.A(r3)
            int r2 = r2 + 1
            goto L6f
        L85:
            int r6 = r4.size()
            if (r2 >= r6) goto L9b
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.z(r3, r6)
            int r2 = r2 + 1
            goto L85
        L9b:
            return
    }

    public static void E(int r3, java.util.List<java.lang.Long> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9b
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4d
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            if (r6 == 0) goto L3f
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31230c
            if (r3 >= r0) goto L2e
            long r0 = r4.g(r3)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2e:
            r5.A(r6)
        L31:
            int r3 = r4.f31230c
            if (r2 >= r3) goto L9b
            long r0 = r4.g(r2)
            r5.C(r0)
            int r2 = r2 + 1
            goto L31
        L3f:
            int r6 = r4.f31230c
            if (r2 >= r6) goto L9b
            long r0 = r4.g(r2)
            r5.B(r3, r0)
            int r2 = r2 + 1
            goto L3f
        L4d:
            if (r6 == 0) goto L85
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L54:
            int r0 = r4.size()
            if (r3 >= r0) goto L6c
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L54
        L6c:
            r5.A(r6)
        L6f:
            int r3 = r4.size()
            if (r2 >= r3) goto L9b
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.C(r0)
            int r2 = r2 + 1
            goto L6f
        L85:
            int r6 = r4.size()
            if (r2 >= r6) goto L9b
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.B(r3, r0)
            int r2 = r2 + 1
            goto L85
        L9b:
            return
    }

    public static int a(java.util.List<java.lang.Integer> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof androidx.glance.appwidget.protobuf.C2901y
            if (r2 == 0) goto L1f
            androidx.glance.appwidget.protobuf.y r5 = (androidx.glance.appwidget.protobuf.C2901y) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1e
            int r3 = r5.g(r1)
            long r3 = (long) r3
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1e:
            return r2
        L1f:
            r2 = r1
        L20:
            if (r1 >= r0) goto L35
            java.lang.Object r3 = r5.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            long r3 = (long) r3
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L20
        L35:
            return r2
    }

    public static int b(int r0, java.util.List r1) {
            int r1 = r1.size()
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r0)
            int r0 = r0 + 4
            int r0 = r0 * r1
            return r0
    }

    public static int c(int r0, java.util.List r1) {
            int r1 = r1.size()
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r0)
            int r0 = r0 + 8
            int r0 = r0 * r1
            return r0
    }

    public static int d(java.util.List<java.lang.Integer> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof androidx.glance.appwidget.protobuf.C2901y
            if (r2 == 0) goto L1f
            androidx.glance.appwidget.protobuf.y r5 = (androidx.glance.appwidget.protobuf.C2901y) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1e
            int r3 = r5.g(r1)
            long r3 = (long) r3
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1e:
            return r2
        L1f:
            r2 = r1
        L20:
            if (r1 >= r0) goto L35
            java.lang.Object r3 = r5.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            long r3 = (long) r3
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L20
        L35:
            return r2
    }

    public static int e(java.util.List<java.lang.Long> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof androidx.glance.appwidget.protobuf.I
            if (r2 == 0) goto L1e
            androidx.glance.appwidget.protobuf.I r5 = (androidx.glance.appwidget.protobuf.I) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.g(r1)
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r5.get(r1)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int f(java.util.List<java.lang.Integer> r4) {
            int r0 = r4.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            if (r2 == 0) goto L1e
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            int r3 = r4.g(r1)
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.e(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.e(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int g(java.util.List<java.lang.Long> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof androidx.glance.appwidget.protobuf.I
            if (r2 == 0) goto L1e
            androidx.glance.appwidget.protobuf.I r5 = (androidx.glance.appwidget.protobuf.I) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.g(r1)
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.f(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r5.get(r1)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.f(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int h(java.util.List<java.lang.Integer> r4) {
            int r0 = r4.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            if (r2 == 0) goto L1e
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            int r3 = r4.g(r1)
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static int i(java.util.List<java.lang.Long> r5) {
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof androidx.glance.appwidget.protobuf.I
            if (r2 == 0) goto L1e
            androidx.glance.appwidget.protobuf.I r5 = (androidx.glance.appwidget.protobuf.I) r5
            r2 = r1
        Lf:
            if (r1 >= r0) goto L1d
            long r3 = r5.g(r1)
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto Lf
        L1d:
            return r2
        L1e:
            r2 = r1
        L1f:
            if (r1 >= r0) goto L33
            java.lang.Object r3 = r5.get(r1)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r3 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L1f
        L33:
            return r2
    }

    public static <UT, UB> UB j(java.lang.Object r6, int r7, java.util.List<java.lang.Integer> r8, androidx.glance.appwidget.protobuf.C2902z.c r9, UB r10, androidx.glance.appwidget.protobuf.m0<UT, UB> r11) {
            if (r9 != 0) goto L3
            return r10
        L3:
            boolean r0 = r8 instanceof java.util.RandomAccess
            if (r0 == 0) goto L38
            int r0 = r8.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r1 >= r0) goto L2e
            java.lang.Object r3 = r8.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r4 = r3.intValue()
            boolean r5 = r9.a()
            if (r5 == 0) goto L27
            if (r1 == r2) goto L24
            r8.set(r2, r3)
        L24:
            int r2 = r2 + 1
            goto L2b
        L27:
            java.lang.Object r10 = m(r6, r7, r4, r10, r11)
        L2b:
            int r1 = r1 + 1
            goto Ld
        L2e:
            if (r2 == r0) goto L37
            java.util.List r6 = r8.subList(r2, r0)
            r6.clear()
        L37:
            return r10
        L38:
            java.util.Iterator r8 = r8.iterator()
        L3c:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r8.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            boolean r1 = r9.a()
            if (r1 != 0) goto L3c
            java.lang.Object r10 = m(r6, r7, r0, r10, r11)
            r8.remove()
            goto L3c
        L5a:
            return r10
    }

    public static <T, FT extends androidx.glance.appwidget.protobuf.C2896t.b<FT>> void k(androidx.glance.appwidget.protobuf.AbstractC2894q<FT> r1, T r2, T r3) {
            androidx.glance.appwidget.protobuf.t r3 = r1.c(r3)
            androidx.glance.appwidget.protobuf.i0 r0 = r3.f31373a
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L40
            androidx.glance.appwidget.protobuf.t r1 = r1.d(r2)
            r1.getClass()
            androidx.glance.appwidget.protobuf.i0 r2 = r3.f31373a
            java.util.List<androidx.glance.appwidget.protobuf.j0<K, V>$c> r3 = r2.f31313a
            int r3 = r3.size()
            r0 = 0
            if (r3 > 0) goto L37
            java.util.Set r2 = r2.d()
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L2d
            goto L40
        L2d:
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            r1.h(r2)
            throw r0
        L37:
            r3 = 0
            java.util.Map$Entry r2 = r2.c(r3)
            r1.h(r2)
            throw r0
        L40:
            return
    }

    public static boolean l(java.lang.Object r0, java.lang.Object r1) {
            if (r0 == r1) goto Ld
            if (r0 == 0) goto Lb
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            return r0
        Ld:
            r0 = 1
            return r0
    }

    public static <UT, UB> UB m(java.lang.Object r2, int r3, int r4, UB r5, androidx.glance.appwidget.protobuf.m0<UT, UB> r6) {
            if (r5 != 0) goto L6
            androidx.glance.appwidget.protobuf.n0 r5 = r6.f(r2)
        L6:
            long r0 = (long) r4
            r6.e(r3, r0, r5)
            return r5
    }

    public static void n(int r3, java.util.List<java.lang.Boolean> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto La3
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto La3
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2883f
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L56
            androidx.glance.appwidget.protobuf.f r4 = (androidx.glance.appwidget.protobuf.C2883f) r4
            if (r6 == 0) goto L45
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31277c
            if (r3 >= r0) goto L30
            r4.f(r3)
            boolean[] r0 = r4.f31276b
            boolean r0 = r0[r3]
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 1
            int r3 = r3 + 1
            goto L1e
        L30:
            r5.A(r6)
        L33:
            int r3 = r4.f31277c
            if (r2 >= r3) goto La3
            r4.f(r2)
            boolean[] r3 = r4.f31276b
            boolean r3 = r3[r2]
            byte r3 = (byte) r3
            r5.l(r3)
            int r2 = r2 + 1
            goto L33
        L45:
            int r6 = r4.f31277c
            if (r2 >= r6) goto La3
            r4.f(r2)
            boolean[] r6 = r4.f31276b
            boolean r6 = r6[r2]
            r5.m(r3, r6)
            int r2 = r2 + 1
            goto L45
        L56:
            if (r6 == 0) goto L8d
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L5d:
            int r0 = r4.size()
            if (r3 >= r0) goto L73
            java.lang.Object r0 = r4.get(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 1
            int r3 = r3 + 1
            goto L5d
        L73:
            r5.A(r6)
        L76:
            int r3 = r4.size()
            if (r2 >= r3) goto La3
            java.lang.Object r3 = r4.get(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            byte r3 = (byte) r3
            r5.l(r3)
            int r2 = r2 + 1
            goto L76
        L8d:
            int r6 = r4.size()
            if (r2 >= r6) goto La3
            java.lang.Object r6 = r4.get(r2)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r5.m(r3, r6)
            int r2 = r2 + 1
            goto L8d
        La3:
            return
    }

    public static void o(int r3, java.util.List<androidx.glance.appwidget.protobuf.AbstractC2886i> r4, androidx.glance.appwidget.protobuf.t0 r5) throws java.io.IOException {
            if (r4 == 0) goto L22
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L22
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            r0 = 0
        Le:
            int r1 = r4.size()
            if (r0 >= r1) goto L22
            java.lang.Object r1 = r4.get(r0)
            androidx.glance.appwidget.protobuf.i r1 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r1
            androidx.glance.appwidget.protobuf.l r2 = r5.f31345a
            r2.n(r3, r1)
            int r0 = r0 + 1
            goto Le
        L22:
            return
    }

    public static void p(int r3, java.util.List<java.lang.Double> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto Lb7
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lb7
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2891n
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L60
            androidx.glance.appwidget.protobuf.n r4 = (androidx.glance.appwidget.protobuf.C2891n) r4
            if (r6 == 0) goto L48
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31347c
            if (r3 >= r0) goto L30
            r4.f(r3)
            double[] r0 = r4.f31346b
            r0 = r0[r3]
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L1e
        L30:
            r5.A(r6)
        L33:
            int r3 = r4.f31347c
            if (r2 >= r3) goto Lb7
            r4.f(r2)
            double[] r3 = r4.f31346b
            r0 = r3[r2]
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.r(r0)
            int r2 = r2 + 1
            goto L33
        L48:
            int r6 = r4.f31347c
            if (r2 >= r6) goto Lb7
            r4.f(r2)
            double[] r6 = r4.f31346b
            r0 = r6[r2]
            r5.getClass()
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.q(r3, r0)
            int r2 = r2 + 1
            goto L48
        L60:
            if (r6 == 0) goto L9a
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L67:
            int r0 = r4.size()
            if (r3 >= r0) goto L7d
            java.lang.Object r0 = r4.get(r3)
            java.lang.Double r0 = (java.lang.Double) r0
            r0.getClass()
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L67
        L7d:
            r5.A(r6)
        L80:
            int r3 = r4.size()
            if (r2 >= r3) goto Lb7
            java.lang.Object r3 = r4.get(r2)
            java.lang.Double r3 = (java.lang.Double) r3
            double r0 = r3.doubleValue()
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.r(r0)
            int r2 = r2 + 1
            goto L80
        L9a:
            int r6 = r4.size()
            if (r2 >= r6) goto Lb7
            java.lang.Object r6 = r4.get(r2)
            java.lang.Double r6 = (java.lang.Double) r6
            double r0 = r6.doubleValue()
            r5.getClass()
            long r0 = java.lang.Double.doubleToRawLongBits(r0)
            r5.q(r3, r0)
            int r2 = r2 + 1
            goto L9a
        Lb7:
            return
    }

    public static void q(int r3, java.util.List<java.lang.Integer> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9d
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9d
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4e
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            if (r6 == 0) goto L40
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31388c
            if (r3 >= r0) goto L2f
            int r0 = r4.g(r3)
            long r0 = (long) r0
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2f:
            r5.A(r6)
        L32:
            int r3 = r4.f31388c
            if (r2 >= r3) goto L9d
            int r3 = r4.g(r2)
            r5.t(r3)
            int r2 = r2 + 1
            goto L32
        L40:
            int r6 = r4.f31388c
            if (r2 >= r6) goto L9d
            int r6 = r4.g(r2)
            r5.s(r3, r6)
            int r2 = r2 + 1
            goto L40
        L4e:
            if (r6 == 0) goto L87
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L55:
            int r0 = r4.size()
            if (r3 >= r0) goto L6e
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L55
        L6e:
            r5.A(r6)
        L71:
            int r3 = r4.size()
            if (r2 >= r3) goto L9d
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.t(r3)
            int r2 = r2 + 1
            goto L71
        L87:
            int r6 = r4.size()
            if (r2 >= r6) goto L9d
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.s(r3, r6)
            int r2 = r2 + 1
            goto L87
        L9d:
            return
    }

    public static void r(int r3, java.util.List<java.lang.Integer> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L97
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L97
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4b
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            if (r6 == 0) goto L3d
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31388c
            if (r3 >= r0) goto L2c
            r4.g(r3)
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L1e
        L2c:
            r5.A(r6)
        L2f:
            int r3 = r4.f31388c
            if (r2 >= r3) goto L97
            int r3 = r4.g(r2)
            r5.p(r3)
            int r2 = r2 + 1
            goto L2f
        L3d:
            int r6 = r4.f31388c
            if (r2 >= r6) goto L97
            int r6 = r4.g(r2)
            r5.o(r3, r6)
            int r2 = r2 + 1
            goto L3d
        L4b:
            if (r6 == 0) goto L81
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L52:
            int r0 = r4.size()
            if (r3 >= r0) goto L68
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L52
        L68:
            r5.A(r6)
        L6b:
            int r3 = r4.size()
            if (r2 >= r3) goto L97
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.p(r3)
            int r2 = r2 + 1
            goto L6b
        L81:
            int r6 = r4.size()
            if (r2 >= r6) goto L97
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.o(r3, r6)
            int r2 = r2 + 1
            goto L81
        L97:
            return
    }

    public static void s(int r3, java.util.List<java.lang.Long> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L97
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L97
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4b
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            if (r6 == 0) goto L3d
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31230c
            if (r3 >= r0) goto L2c
            r4.g(r3)
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L1e
        L2c:
            r5.A(r6)
        L2f:
            int r3 = r4.f31230c
            if (r2 >= r3) goto L97
            long r0 = r4.g(r2)
            r5.r(r0)
            int r2 = r2 + 1
            goto L2f
        L3d:
            int r6 = r4.f31230c
            if (r2 >= r6) goto L97
            long r0 = r4.g(r2)
            r5.q(r3, r0)
            int r2 = r2 + 1
            goto L3d
        L4b:
            if (r6 == 0) goto L81
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L52:
            int r0 = r4.size()
            if (r3 >= r0) goto L68
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            r0.getClass()
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L52
        L68:
            r5.A(r6)
        L6b:
            int r3 = r4.size()
            if (r2 >= r3) goto L97
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.r(r0)
            int r2 = r2 + 1
            goto L6b
        L81:
            int r6 = r4.size()
            if (r2 >= r6) goto L97
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.q(r3, r0)
            int r2 = r2 + 1
            goto L81
        L97:
            return
    }

    public static void t(int r3, java.util.List<java.lang.Float> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto Lb7
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lb7
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2898v
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L60
            androidx.glance.appwidget.protobuf.v r4 = (androidx.glance.appwidget.protobuf.C2898v) r4
            if (r6 == 0) goto L48
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31382c
            if (r3 >= r0) goto L30
            r4.f(r3)
            float[] r0 = r4.f31381b
            r0 = r0[r3]
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L1e
        L30:
            r5.A(r6)
        L33:
            int r3 = r4.f31382c
            if (r2 >= r3) goto Lb7
            r4.f(r2)
            float[] r3 = r4.f31381b
            r3 = r3[r2]
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            r5.p(r3)
            int r2 = r2 + 1
            goto L33
        L48:
            int r6 = r4.f31382c
            if (r2 >= r6) goto Lb7
            r4.f(r2)
            float[] r6 = r4.f31381b
            r6 = r6[r2]
            r5.getClass()
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            r5.o(r3, r6)
            int r2 = r2 + 1
            goto L48
        L60:
            if (r6 == 0) goto L9a
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L67:
            int r0 = r4.size()
            if (r3 >= r0) goto L7d
            java.lang.Object r0 = r4.get(r3)
            java.lang.Float r0 = (java.lang.Float) r0
            r0.getClass()
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L67
        L7d:
            r5.A(r6)
        L80:
            int r3 = r4.size()
            if (r2 >= r3) goto Lb7
            java.lang.Object r3 = r4.get(r2)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            r5.p(r3)
            int r2 = r2 + 1
            goto L80
        L9a:
            int r6 = r4.size()
            if (r2 >= r6) goto Lb7
            java.lang.Object r6 = r4.get(r2)
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            r5.getClass()
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            r5.o(r3, r6)
            int r2 = r2 + 1
            goto L9a
        Lb7:
            return
    }

    public static void u(int r2, java.util.List<?> r3, androidx.glance.appwidget.protobuf.t0 r4, androidx.glance.appwidget.protobuf.g0 r5) throws java.io.IOException {
            if (r3 == 0) goto L1e
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1e
            androidx.glance.appwidget.protobuf.m r4 = (androidx.glance.appwidget.protobuf.C2890m) r4
            r4.getClass()
            r0 = 0
        Le:
            int r1 = r3.size()
            if (r0 >= r1) goto L1e
            java.lang.Object r1 = r3.get(r0)
            r4.b(r2, r1, r5)
            int r0 = r0 + 1
            goto Le
        L1e:
            return
    }

    public static void v(int r3, java.util.List<java.lang.Integer> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9d
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9d
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4e
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            if (r6 == 0) goto L40
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31388c
            if (r3 >= r0) goto L2f
            int r0 = r4.g(r3)
            long r0 = (long) r0
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2f:
            r5.A(r6)
        L32:
            int r3 = r4.f31388c
            if (r2 >= r3) goto L9d
            int r3 = r4.g(r2)
            r5.t(r3)
            int r2 = r2 + 1
            goto L32
        L40:
            int r6 = r4.f31388c
            if (r2 >= r6) goto L9d
            int r6 = r4.g(r2)
            r5.s(r3, r6)
            int r2 = r2 + 1
            goto L40
        L4e:
            if (r6 == 0) goto L87
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L55:
            int r0 = r4.size()
            if (r3 >= r0) goto L6e
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            long r0 = (long) r0
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L55
        L6e:
            r5.A(r6)
        L71:
            int r3 = r4.size()
            if (r2 >= r3) goto L9d
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.t(r3)
            int r2 = r2 + 1
            goto L71
        L87:
            int r6 = r4.size()
            if (r2 >= r6) goto L9d
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.s(r3, r6)
            int r2 = r2 + 1
            goto L87
        L9d:
            return
    }

    public static void w(int r3, java.util.List<java.lang.Long> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L9b
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L9b
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4d
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            if (r6 == 0) goto L3f
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31230c
            if (r3 >= r0) goto L2e
            long r0 = r4.g(r3)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L1e
        L2e:
            r5.A(r6)
        L31:
            int r3 = r4.f31230c
            if (r2 >= r3) goto L9b
            long r0 = r4.g(r2)
            r5.C(r0)
            int r2 = r2 + 1
            goto L31
        L3f:
            int r6 = r4.f31230c
            if (r2 >= r6) goto L9b
            long r0 = r4.g(r2)
            r5.B(r3, r0)
            int r2 = r2 + 1
            goto L3f
        L4d:
            if (r6 == 0) goto L85
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L54:
            int r0 = r4.size()
            if (r3 >= r0) goto L6c
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r0)
            int r6 = r6 + r0
            int r3 = r3 + 1
            goto L54
        L6c:
            r5.A(r6)
        L6f:
            int r3 = r4.size()
            if (r2 >= r3) goto L9b
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.C(r0)
            int r2 = r2 + 1
            goto L6f
        L85:
            int r6 = r4.size()
            if (r2 >= r6) goto L9b
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.B(r3, r0)
            int r2 = r2 + 1
            goto L85
        L9b:
            return
    }

    public static void x(int r3, java.util.List<?> r4, androidx.glance.appwidget.protobuf.t0 r5, androidx.glance.appwidget.protobuf.g0 r6) throws java.io.IOException {
            if (r4 == 0) goto L22
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L22
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            r0 = 0
        Le:
            int r1 = r4.size()
            if (r0 >= r1) goto L22
            java.lang.Object r1 = r4.get(r0)
            androidx.glance.appwidget.protobuf.l r2 = r5.f31345a
            androidx.glance.appwidget.protobuf.S r1 = (androidx.glance.appwidget.protobuf.S) r1
            r2.u(r3, r1, r6)
            int r0 = r0 + 1
            goto Le
        L22:
            return
    }

    public static void y(int r3, java.util.List<java.lang.Integer> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L97
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L97
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.C2901y
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4b
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            if (r6 == 0) goto L3d
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31388c
            if (r3 >= r0) goto L2c
            r4.g(r3)
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L1e
        L2c:
            r5.A(r6)
        L2f:
            int r3 = r4.f31388c
            if (r2 >= r3) goto L97
            int r3 = r4.g(r2)
            r5.p(r3)
            int r2 = r2 + 1
            goto L2f
        L3d:
            int r6 = r4.f31388c
            if (r2 >= r6) goto L97
            int r6 = r4.g(r2)
            r5.o(r3, r6)
            int r2 = r2 + 1
            goto L3d
        L4b:
            if (r6 == 0) goto L81
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L52:
            int r0 = r4.size()
            if (r3 >= r0) goto L68
            java.lang.Object r0 = r4.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.getClass()
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 4
            int r3 = r3 + 1
            goto L52
        L68:
            r5.A(r6)
        L6b:
            int r3 = r4.size()
            if (r2 >= r3) goto L97
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.p(r3)
            int r2 = r2 + 1
            goto L6b
        L81:
            int r6 = r4.size()
            if (r2 >= r6) goto L97
            java.lang.Object r6 = r4.get(r2)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.o(r3, r6)
            int r2 = r2 + 1
            goto L81
        L97:
            return
    }

    public static void z(int r3, java.util.List<java.lang.Long> r4, androidx.glance.appwidget.protobuf.t0 r5, boolean r6) throws java.io.IOException {
            if (r4 == 0) goto L97
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L97
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.getClass()
            boolean r0 = r4 instanceof androidx.glance.appwidget.protobuf.I
            r1 = 2
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r2 = 0
            if (r0 == 0) goto L4b
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            if (r6 == 0) goto L3d
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L1e:
            int r0 = r4.f31230c
            if (r3 >= r0) goto L2c
            r4.g(r3)
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L1e
        L2c:
            r5.A(r6)
        L2f:
            int r3 = r4.f31230c
            if (r2 >= r3) goto L97
            long r0 = r4.g(r2)
            r5.r(r0)
            int r2 = r2 + 1
            goto L2f
        L3d:
            int r6 = r4.f31230c
            if (r2 >= r6) goto L97
            long r0 = r4.g(r2)
            r5.q(r3, r0)
            int r2 = r2 + 1
            goto L3d
        L4b:
            if (r6 == 0) goto L81
            r5.y(r3, r1)
            r3 = r2
            r6 = r3
        L52:
            int r0 = r4.size()
            if (r3 >= r0) goto L68
            java.lang.Object r0 = r4.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            r0.getClass()
            java.util.logging.Logger r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b
            int r6 = r6 + 8
            int r3 = r3 + 1
            goto L52
        L68:
            r5.A(r6)
        L6b:
            int r3 = r4.size()
            if (r2 >= r3) goto L97
            java.lang.Object r3 = r4.get(r2)
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            r5.r(r0)
            int r2 = r2 + 1
            goto L6b
        L81:
            int r6 = r4.size()
            if (r2 >= r6) goto L97
            java.lang.Object r6 = r4.get(r2)
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            r5.q(r3, r0)
            int r2 = r2 + 1
            goto L81
        L97:
            return
    }
}
