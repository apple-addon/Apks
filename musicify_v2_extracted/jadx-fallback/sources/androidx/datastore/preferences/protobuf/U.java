package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U<T> implements androidx.datastore.preferences.protobuf.f0<T> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f30624p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final sun.misc.Unsafe f30625q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f30626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f30627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.AbstractC2849w f30630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f30633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f30634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f30635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.W f30636k;
    public final androidx.datastore.preferences.protobuf.E l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.l0<?, ?> f30637m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.AbstractC2843p<?> f30638n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.L f30639o;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            androidx.datastore.preferences.protobuf.U.f30624p = r0
            sun.misc.Unsafe r0 = androidx.datastore.preferences.protobuf.o0.i()
            androidx.datastore.preferences.protobuf.U.f30625q = r0
            return
    }

    public U(int[] r1, java.lang.Object[] r2, int r3, int r4, androidx.datastore.preferences.protobuf.AbstractC2849w r5, int[] r6, int r7, int r8, androidx.datastore.preferences.protobuf.W r9, androidx.datastore.preferences.protobuf.E r10, androidx.datastore.preferences.protobuf.l0 r11, androidx.datastore.preferences.protobuf.AbstractC2843p r12, androidx.datastore.preferences.protobuf.L r13) {
            r0 = this;
            r0.<init>()
            r0.f30626a = r1
            r0.f30627b = r2
            r0.f30628c = r3
            r0.f30629d = r4
            boolean r1 = java.util.Objects.nonNull(r5)
            r0.f30632g = r1
            if (r12 == 0) goto L1b
            boolean r1 = r12.e(r5)
            if (r1 == 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            r0.f30631f = r1
            r0.f30633h = r6
            r0.f30634i = r7
            r0.f30635j = r8
            r0.f30636k = r9
            r0.l = r10
            r0.f30637m = r11
            r0.f30638n = r12
            r0.f30630e = r5
            r0.f30639o = r13
            return
    }

    public static int A(long r1, java.lang.Object r3) {
            androidx.datastore.preferences.protobuf.o0$e r0 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r1 = r0.h(r1, r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            return r1
    }

    public static long B(long r1, java.lang.Object r3) {
            androidx.datastore.preferences.protobuf.o0$e r0 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r1 = r0.h(r1, r3)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            return r1
    }

    public static java.lang.reflect.Field H(java.lang.Class<?> r5, java.lang.String r6) {
            java.lang.reflect.Field r5 = r5.getDeclaredField(r6)     // Catch: java.lang.NoSuchFieldException -> L5
            return r5
        L5:
            java.lang.reflect.Field[] r0 = r5.getDeclaredFields()
            int r1 = r0.length
            r2 = 0
        Lb:
            if (r2 >= r1) goto L1d
            r3 = r0[r2]
            java.lang.String r4 = r3.getName()
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L1a
            return r3
        L1a:
            int r2 = r2 + 1
            goto Lb
        L1d:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Field "
            java.lang.String r3 = " for "
            java.lang.StringBuilder r6 = H.C1151a.h(r2, r6, r3)
            java.lang.String r2 = " not found. Known fields are "
            J3.I.b(r5, r6, r2)
            java.lang.String r5 = java.util.Arrays.toString(r0)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r1.<init>(r5)
            throw r1
    }

    public static int M(int r1) {
            r0 = 267386880(0xff00000, float:2.3665827E-29)
            r1 = r1 & r0
            int r1 = r1 >>> 20
            return r1
    }

    public static void Q(int r1, java.lang.Object r2, androidx.datastore.preferences.protobuf.s0 r3) throws java.io.IOException {
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto Le
            java.lang.String r2 = (java.lang.String) r2
            androidx.datastore.preferences.protobuf.l r3 = (androidx.datastore.preferences.protobuf.C2839l) r3
            androidx.datastore.preferences.protobuf.k r3 = r3.f30725a
            r3.A(r1, r2)
            return
        Le:
            androidx.datastore.preferences.protobuf.h r2 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r2
            androidx.datastore.preferences.protobuf.l r3 = (androidx.datastore.preferences.protobuf.C2839l) r3
            r3.a(r1, r2)
            return
    }

    public static boolean q(java.lang.Object r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            boolean r0 = r1 instanceof androidx.datastore.preferences.protobuf.AbstractC2849w
            if (r0 == 0) goto Lf
            androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
            boolean r1 = r1.j()
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public static <T> androidx.datastore.preferences.protobuf.U<T> y(androidx.datastore.preferences.protobuf.e0 r34, androidx.datastore.preferences.protobuf.W r35, androidx.datastore.preferences.protobuf.E r36, androidx.datastore.preferences.protobuf.l0<?, ?> r37, androidx.datastore.preferences.protobuf.AbstractC2843p<?> r38, androidx.datastore.preferences.protobuf.L r39) {
            r0 = r34
            java.lang.String r1 = r0.f30658b
            int r2 = r1.length()
            r3 = 0
            char r4 = r1.charAt(r3)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r6) goto L1d
            r4 = 1
        L13:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L1e
            r4 = r7
            goto L13
        L1d:
            r7 = 1
        L1e:
            int r4 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L3d
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L2a:
            int r10 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L3a
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r9
            r7 = r7 | r4
            int r9 = r9 + 13
            r4 = r10
            goto L2a
        L3a:
            int r4 = r4 << r9
            r7 = r7 | r4
            r4 = r10
        L3d:
            if (r7 != 0) goto L4d
            int[] r7 = androidx.datastore.preferences.protobuf.U.f30624p
            r9 = r3
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r16 = r13
            r15 = r7
            r7 = r16
            goto L160
        L4d:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L6c
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L59:
            int r10 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L69
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r4 = r4 | r7
            int r9 = r9 + 13
            r7 = r10
            goto L59
        L69:
            int r7 = r7 << r9
            r4 = r4 | r7
            r7 = r10
        L6c:
            int r9 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L8b
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L78:
            int r11 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L88
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r7 = r7 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L78
        L88:
            int r9 = r9 << r10
            r7 = r7 | r9
            r9 = r11
        L8b:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto Laa
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L97:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto La7
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L97
        La7:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        Laa:
            int r11 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto Lc9
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        Lb6:
            int r13 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto Lc6
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto Lb6
        Lc6:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        Lc9:
            int r12 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto Le8
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        Ld5:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto Le5
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto Ld5
        Le5:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        Le8:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L107
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        Lf4:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L104
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto Lf4
        L104:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L107:
            int r14 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L128
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L113:
            int r16 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L124
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L113
        L124:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L128:
            int r15 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L14b
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L134:
            int r17 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r6) goto L146
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L134
        L146:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L14b:
            int r16 = r14 + r12
            int r13 = r16 + r13
            int[] r13 = new int[r13]
            int r16 = r4 * 2
            int r16 = r16 + r7
            r7 = r12
            r12 = r9
            r9 = r7
            r7 = r4
            r4 = r15
            r15 = r13
            r13 = r10
            r10 = r16
            r16 = r14
        L160:
            sun.misc.Unsafe r14 = androidx.datastore.preferences.protobuf.U.f30625q
            androidx.datastore.preferences.protobuf.w r3 = r0.f30657a
            java.lang.Class r3 = r3.getClass()
            int r8 = r11 * 3
            int[] r8 = new int[r8]
            r5 = 2
            int r11 = r11 * r5
            java.lang.Object[] r11 = new java.lang.Object[r11]
            int r9 = r16 + r9
            r23 = r9
            r22 = r16
            r5 = 0
            r20 = 0
        L179:
            if (r4 >= r2) goto L401
            int r24 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L1a8
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r6 = r24
            r24 = 13
        L189:
            int r26 = r6 + 1
            char r6 = r1.charAt(r6)
            r27 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r2) goto L1a2
            r2 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r24
            r4 = r4 | r2
            int r24 = r24 + 13
            r6 = r26
            r2 = r27
            goto L189
        L1a2:
            int r2 = r6 << r24
            r4 = r4 | r2
            r2 = r26
            goto L1ac
        L1a8:
            r27 = r2
            r2 = r24
        L1ac:
            int r6 = r2 + 1
            char r2 = r1.charAt(r2)
            r24 = r4
            r4 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r4) goto L1d7
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            r26 = 13
        L1bd:
            int r28 = r6 + 1
            char r6 = r1.charAt(r6)
            if (r6 < r4) goto L1d2
            r4 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r26
            r2 = r2 | r4
            int r26 = r26 + 13
            r6 = r28
            r4 = 55296(0xd800, float:7.7486E-41)
            goto L1bd
        L1d2:
            int r4 = r6 << r26
            r2 = r2 | r4
            r6 = r28
        L1d7:
            r4 = r2 & 255(0xff, float:3.57E-43)
            r26 = r7
            r7 = r2 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L1e5
            int r7 = r20 + 1
            r15[r20] = r5
            r20 = r7
        L1e5:
            java.lang.Object[] r7 = r0.f30659c
            r28 = r7
            r7 = 51
            if (r4 < r7) goto L2ad
            int r7 = r6 + 1
            char r6 = r1.charAt(r6)
            r29 = r7
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r7) goto L21f
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r7 = r29
            r29 = 13
        L200:
            int r32 = r7 + 1
            char r7 = r1.charAt(r7)
            r33 = r6
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r6) goto L218
            r6 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r29
            r6 = r33 | r6
            int r29 = r29 + 13
            r7 = r32
            goto L200
        L218:
            int r6 = r7 << r29
            r6 = r33 | r6
            r7 = r32
            goto L221
        L21f:
            r7 = r29
        L221:
            r29 = r6
            int r6 = r4 + (-51)
            r32 = r7
            r7 = 9
            if (r6 == r7) goto L22f
            r7 = 17
            if (r6 != r7) goto L234
        L22f:
            r33 = r8
            r7 = 1
            r8 = 2
            goto L260
        L234:
            r7 = 12
            if (r6 != r7) goto L249
            androidx.datastore.preferences.protobuf.b0 r6 = r0.c()
            androidx.datastore.preferences.protobuf.b0 r7 = androidx.datastore.preferences.protobuf.b0.PROTO2
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L24e
            r6 = r2 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L249
            goto L24e
        L249:
            r33 = r8
            r7 = 1
            r8 = 2
            goto L26c
        L24e:
            r6 = 3
            r33 = r8
            r7 = 1
            r8 = 2
            int r6 = J3.J.b(r5, r6, r8, r7)
            int r19 = r10 + 1
            r10 = r28[r10]
            r11[r6] = r10
            r10 = r19
            goto L26c
        L260:
            r6 = 3
            int r6 = J3.J.b(r5, r6, r8, r7)
            int r7 = r10 + 1
            r10 = r28[r10]
            r11[r6] = r10
            r10 = r7
        L26c:
            int r6 = r29 * 2
            r7 = r28[r6]
            boolean r8 = r7 instanceof java.lang.reflect.Field
            if (r8 == 0) goto L277
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            goto L27f
        L277:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.reflect.Field r7 = H(r3, r7)
            r28[r6] = r7
        L27f:
            long r7 = r14.objectFieldOffset(r7)
            int r7 = (int) r7
            int r6 = r6 + 1
            r8 = r28[r6]
            r29 = r6
            boolean r6 = r8 instanceof java.lang.reflect.Field
            if (r6 == 0) goto L293
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
        L290:
            r29 = r7
            goto L29c
        L293:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = H(r3, r8)
            r28[r29] = r8
            goto L290
        L29c:
            long r6 = r14.objectFieldOffset(r8)
            int r6 = (int) r6
            r30 = r9
            r7 = r29
            r29 = r32
            r21 = 2
            r9 = r6
            r6 = 0
            goto L3be
        L2ad:
            r33 = r8
            int r7 = r10 + 1
            r8 = r28[r10]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = H(r3, r8)
            r29 = r7
            r7 = 9
            if (r4 == r7) goto L2c3
            r7 = 17
            if (r4 != r7) goto L2c9
        L2c3:
            r30 = r9
            r9 = 1
            r10 = 2
            goto L343
        L2c9:
            r7 = 27
            if (r4 == r7) goto L2d1
            r7 = 49
            if (r4 != r7) goto L2d8
        L2d1:
            r30 = r9
            r19 = r10
            r9 = 1
            r10 = 2
            goto L337
        L2d8:
            r7 = 12
            if (r4 == r7) goto L317
            r7 = 30
            if (r4 == r7) goto L317
            r7 = 44
            if (r4 != r7) goto L2e5
            goto L317
        L2e5:
            r7 = 50
            if (r4 != r7) goto L313
            int r7 = r22 + 1
            r15[r22] = r5
            int r22 = r5 / 3
            r21 = 2
            int r22 = r22 * 2
            int r30 = r10 + 2
            r29 = r28[r29]
            r11[r22] = r29
            r31 = r7
            r7 = r2 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L30c
            int r22 = r22 + 1
            int r7 = r10 + 3
            r10 = r28[r30]
            r11[r22] = r10
            r30 = r9
            r22 = r31
            goto L350
        L30c:
            r7 = r30
            r22 = r31
            r30 = r9
            goto L350
        L313:
            r30 = r9
        L315:
            r9 = 1
            goto L34e
        L317:
            androidx.datastore.preferences.protobuf.b0 r7 = r0.c()
            r30 = r9
            androidx.datastore.preferences.protobuf.b0 r9 = androidx.datastore.preferences.protobuf.b0.PROTO2
            if (r7 == r9) goto L325
            r7 = r2 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L315
        L325:
            r7 = 3
            r19 = r10
            r9 = 1
            r10 = 2
            int r7 = J3.J.b(r5, r7, r10, r9)
            int r19 = r19 + 2
            r21 = r28[r29]
            r11[r7] = r21
        L334:
            r7 = r19
            goto L350
        L337:
            r7 = 3
            int r7 = J3.J.b(r5, r7, r10, r9)
            int r19 = r19 + 2
            r21 = r28[r29]
            r11[r7] = r21
            goto L334
        L343:
            r7 = 3
            int r7 = J3.J.b(r5, r7, r10, r9)
            java.lang.Class r10 = r8.getType()
            r11[r7] = r10
        L34e:
            r7 = r29
        L350:
            long r9 = r14.objectFieldOffset(r8)
            int r8 = (int) r9
            r9 = r2 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L3a6
            r9 = 17
            if (r4 > r9) goto L3a6
            int r9 = r6 + 1
            char r6 = r1.charAt(r6)
            r10 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r10) goto L384
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r25 = 13
        L36c:
            int r29 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r10) goto L37e
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r25
            r6 = r6 | r9
            int r25 = r25 + 13
            r9 = r29
            goto L36c
        L37e:
            int r9 = r9 << r25
            r6 = r6 | r9
        L381:
            r21 = 2
            goto L387
        L384:
            r29 = r9
            goto L381
        L387:
            int r9 = r26 * 2
            int r25 = r6 / 32
            int r25 = r25 + r9
            r9 = r28[r25]
            boolean r10 = r9 instanceof java.lang.reflect.Field
            if (r10 == 0) goto L396
            java.lang.reflect.Field r9 = (java.lang.reflect.Field) r9
            goto L39e
        L396:
            java.lang.String r9 = (java.lang.String) r9
            java.lang.reflect.Field r9 = H(r3, r9)
            r28[r25] = r9
        L39e:
            long r9 = r14.objectFieldOffset(r9)
            int r9 = (int) r9
            int r6 = r6 % 32
            goto L3ae
        L3a6:
            r21 = 2
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r29 = r6
            r6 = 0
        L3ae:
            r10 = 18
            if (r4 < r10) goto L3bc
            r10 = 49
            if (r4 > r10) goto L3bc
            int r10 = r23 + 1
            r15[r23] = r8
            r23 = r10
        L3bc:
            r10 = r7
            r7 = r8
        L3be:
            int r8 = r5 + 1
            r33[r5] = r24
            int r24 = r5 + 2
            r25 = r1
            r1 = r2 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L3cd
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L3ce
        L3cd:
            r1 = 0
        L3ce:
            r28 = r1
            r1 = r2 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3d7
            r1 = 268435456(0x10000000, float:2.524355E-29)
            goto L3d8
        L3d7:
            r1 = 0
        L3d8:
            r1 = r28 | r1
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L3e1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L3e2
        L3e1:
            r2 = 0
        L3e2:
            r1 = r1 | r2
            int r2 = r4 << 20
            r1 = r1 | r2
            r1 = r1 | r7
            r33[r8] = r1
            int r5 = r5 + 3
            int r1 = r6 << 20
            r1 = r1 | r9
            r33[r24] = r1
            r1 = r25
            r7 = r26
            r2 = r27
            r4 = r29
            r9 = r30
            r8 = r33
            r6 = 55296(0xd800, float:7.7486E-41)
            goto L179
        L401:
            r33 = r8
            r30 = r9
            androidx.datastore.preferences.protobuf.U r9 = new androidx.datastore.preferences.protobuf.U
            r0.c()
            androidx.datastore.preferences.protobuf.w r14 = r0.f30657a
            r18 = r35
            r19 = r36
            r20 = r37
            r21 = r38
            r22 = r39
            r17 = r30
            r10 = r33
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r9
    }

    public static long z(int r2) {
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r0
            long r0 = (long) r2
            return r0
    }

    public final int C(int r7) {
            r6 = this;
            int r0 = r6.f30628c
            r1 = -1
            if (r7 < r0) goto L28
            int r0 = r6.f30629d
            if (r7 > r0) goto L28
            int[] r6 = r6.f30626a
            int r0 = r6.length
            int r0 = r0 / 3
            int r0 = r0 + (-1)
            r2 = 0
        L11:
            if (r2 > r0) goto L28
            int r3 = r0 + r2
            int r3 = r3 >>> 1
            int r4 = r3 * 3
            r5 = r6[r4]
            if (r7 != r5) goto L1e
            return r4
        L1e:
            if (r7 >= r5) goto L24
            int r3 = r3 + (-1)
            r0 = r3
            goto L11
        L24:
            int r3 = r3 + 1
            r2 = r3
            goto L11
        L28:
            return r1
    }

    public final void D(java.lang.Object r1, long r2, androidx.datastore.preferences.protobuf.C2837j r4, androidx.datastore.preferences.protobuf.f0 r5, androidx.datastore.preferences.protobuf.C2842o r6) throws java.io.IOException {
            r0 = this;
            androidx.datastore.preferences.protobuf.E r0 = r0.l
            androidx.datastore.preferences.protobuf.y$c r0 = r0.a(r2, r1)
            int r1 = r4.f30711b
            r2 = r1 & 7
            r3 = 3
            if (r2 != r3) goto L30
        Ld:
            java.lang.Object r2 = r5.d()
            r4.b(r2, r5, r6)
            r5.b(r2)
            r0.add(r2)
            androidx.datastore.preferences.protobuf.i r2 = r4.f30710a
            boolean r3 = r2.c()
            if (r3 != 0) goto L2f
            int r3 = r4.f30713d
            if (r3 == 0) goto L27
            goto L2f
        L27:
            int r2 = r2.u()
            if (r2 == r1) goto Ld
            r4.f30713d = r2
        L2f:
            return
        L30:
            androidx.datastore.preferences.protobuf.z$a r0 = androidx.datastore.preferences.protobuf.C2852z.b()
            throw r0
    }

    public final void E(java.lang.Object r3, int r4, androidx.datastore.preferences.protobuf.C2837j r5, androidx.datastore.preferences.protobuf.f0 r6, androidx.datastore.preferences.protobuf.C2842o r7) throws java.io.IOException {
            r2 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r0
            long r0 = (long) r4
            androidx.datastore.preferences.protobuf.E r2 = r2.l
            androidx.datastore.preferences.protobuf.y$c r2 = r2.a(r0, r3)
            int r3 = r5.f30711b
            r4 = r3 & 7
            r0 = 2
            if (r4 != r0) goto L35
        L12:
            java.lang.Object r4 = r6.d()
            r5.c(r4, r6, r7)
            r6.b(r4)
            r2.add(r4)
            androidx.datastore.preferences.protobuf.i r4 = r5.f30710a
            boolean r0 = r4.c()
            if (r0 != 0) goto L34
            int r0 = r5.f30713d
            if (r0 == 0) goto L2c
            goto L34
        L2c:
            int r4 = r4.u()
            if (r4 == r3) goto L12
            r5.f30713d = r4
        L34:
            return
        L35:
            androidx.datastore.preferences.protobuf.z$a r2 = androidx.datastore.preferences.protobuf.C2852z.b()
            throw r2
    }

    public final void F(int r4, androidx.datastore.preferences.protobuf.C2837j r5, java.lang.Object r6) throws java.io.IOException {
            r3 = this;
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r4
            if (r0 == 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            r1 = 2
            r2 = 1048575(0xfffff, float:1.469367E-39)
            if (r0 == 0) goto L1e
            r3 = r4 & r2
            long r3 = (long) r3
            r5.w(r1)
            androidx.datastore.preferences.protobuf.i r5 = r5.f30710a
            java.lang.String r5 = r5.t()
            androidx.datastore.preferences.protobuf.o0.o(r3, r6, r5)
            return
        L1e:
            boolean r3 = r3.f30632g
            if (r3 == 0) goto L32
            r3 = r4 & r2
            long r3 = (long) r3
            r5.w(r1)
            androidx.datastore.preferences.protobuf.i r5 = r5.f30710a
            java.lang.String r5 = r5.s()
            androidx.datastore.preferences.protobuf.o0.o(r3, r6, r5)
            return
        L32:
            r3 = r4 & r2
            long r3 = (long) r3
            androidx.datastore.preferences.protobuf.h r5 = r5.e()
            androidx.datastore.preferences.protobuf.o0.o(r3, r6, r5)
            return
    }

    public final void G(int r5, androidx.datastore.preferences.protobuf.C2837j r6, java.lang.Object r7) throws java.io.IOException {
            r4 = this;
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r5
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L9
            r0 = r2
            goto La
        L9:
            r0 = r1
        La:
            r3 = 1048575(0xfffff, float:1.469367E-39)
            androidx.datastore.preferences.protobuf.E r4 = r4.l
            if (r0 == 0) goto L1b
            r5 = r5 & r3
            long r0 = (long) r5
            androidx.datastore.preferences.protobuf.y$c r4 = r4.a(r0, r7)
            r6.s(r4, r2)
            return
        L1b:
            r5 = r5 & r3
            long r2 = (long) r5
            androidx.datastore.preferences.protobuf.y$c r4 = r4.a(r2, r7)
            r6.s(r4, r1)
            return
    }

    public final void I(int r5, java.lang.Object r6) {
            r4 = this;
            int r5 = r5 + 2
            int[] r4 = r4.f30626a
            r4 = r4[r5]
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r4
            long r0 = (long) r5
            r2 = 1048575(0xfffff, double:5.18065E-318)
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L13
            return
        L13:
            int r4 = r4 >>> 20
            r5 = 1
            int r4 = r5 << r4
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r5 = r5.f(r0, r6)
            r4 = r4 | r5
            androidx.datastore.preferences.protobuf.o0.m(r4, r0, r6)
            return
    }

    public final void J(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f30626a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            androidx.datastore.preferences.protobuf.o0.m(r3, r0, r5)
            return
    }

    public final void K(java.lang.Object r4, int r5, androidx.datastore.preferences.protobuf.Q r6) {
            r3 = this;
            sun.misc.Unsafe r0 = androidx.datastore.preferences.protobuf.U.f30625q
            int r1 = r3.N(r5)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            r0.putObject(r4, r1, r6)
            r3.I(r5, r4)
            return
    }

    public final void L(java.lang.Object r4, int r5, int r6, androidx.datastore.preferences.protobuf.Q r7) {
            r3 = this;
            sun.misc.Unsafe r0 = androidx.datastore.preferences.protobuf.U.f30625q
            int r1 = r3.N(r6)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            r0.putObject(r4, r1, r7)
            r3.J(r5, r6, r4)
            return
    }

    public final int N(int r1) {
            r0 = this;
            int r1 = r1 + 1
            int[] r0 = r0.f30626a
            r0 = r0[r1]
            return r0
    }

    public final void O(T r25, androidx.datastore.preferences.protobuf.s0 r26) throws java.io.IOException {
            r24 = this;
            r0 = r24
            r1 = r25
            r6 = r26
            boolean r2 = r0.f30631f
            androidx.datastore.preferences.protobuf.p<?> r7 = r0.f30638n
            if (r2 == 0) goto L24
            androidx.datastore.preferences.protobuf.s r2 = r7.c(r1)
            androidx.datastore.preferences.protobuf.h0 r3 = r2.f30753a
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L24
            java.util.Iterator r2 = r2.g()
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            r9 = r2
            goto L25
        L24:
            r9 = 0
        L25:
            int[] r10 = r0.f30626a
            int r11 = r10.length
            sun.misc.Unsafe r12 = androidx.datastore.preferences.protobuf.U.f30625q
            r2 = 0
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = 0
        L2f:
            if (r2 >= r11) goto L5a6
            int r5 = r0.N(r2)
            r15 = r10[r2]
            r16 = 0
            int r8 = M(r5)
            r14 = 17
            r18 = 1048575(0xfffff, float:1.469367E-39)
            if (r8 > r14) goto L68
            int r14 = r2 + 2
            r14 = r10[r14]
            r19 = 1
            r13 = r14 & r18
            if (r13 == r3) goto L5c
            r3 = r18
            if (r13 != r3) goto L54
            r4 = 0
            goto L5a
        L54:
            long r3 = (long) r13
            int r3 = r12.getInt(r1, r3)
            r4 = r3
        L5a:
            r3 = r13
            goto L5e
        L5c:
            r20 = r3
        L5e:
            int r13 = r14 >>> 20
            int r13 = r19 << r13
            r23 = r13
            r13 = r5
            r5 = r23
            goto L6e
        L68:
            r20 = r3
            r19 = 1
            r13 = r5
            r5 = 0
        L6e:
            if (r9 == 0) goto L75
            r7.a(r9)
            if (r15 >= 0) goto L79
        L75:
            r18 = 1048575(0xfffff, float:1.469367E-39)
            goto L7d
        L79:
            r7.j(r9)
            throw r16
        L7d:
            r13 = r13 & r18
            long r13 = (long) r13
            r20 = 63
            switch(r8) {
                case 0: goto L585;
                case 1: goto L566;
                case 2: goto L550;
                case 3: goto L53a;
                case 4: goto L524;
                case 5: goto L50e;
                case 6: goto L4f8;
                case 7: goto L4e0;
                case 8: goto L4cf;
                case 9: goto L4b3;
                case 10: goto L49d;
                case 11: goto L488;
                case 12: goto L473;
                case 13: goto L45e;
                case 14: goto L449;
                case 15: goto L42f;
                case 16: goto L40f;
                case 17: goto L3f7;
                case 18: goto L3e9;
                case 19: goto L3db;
                case 20: goto L3cd;
                case 21: goto L3bf;
                case 22: goto L3b1;
                case 23: goto L3a3;
                case 24: goto L395;
                case 25: goto L388;
                case 26: goto L37b;
                case 27: goto L36a;
                case 28: goto L35d;
                case 29: goto L350;
                case 30: goto L343;
                case 31: goto L336;
                case 32: goto L329;
                case 33: goto L31c;
                case 34: goto L30c;
                case 35: goto L2fd;
                case 36: goto L2ee;
                case 37: goto L2df;
                case 38: goto L2d0;
                case 39: goto L2c1;
                case 40: goto L2b2;
                case 41: goto L2a3;
                case 42: goto L294;
                case 43: goto L285;
                case 44: goto L276;
                case 45: goto L267;
                case 46: goto L258;
                case 47: goto L249;
                case 48: goto L23a;
                case 49: goto L229;
                case 50: goto L220;
                case 51: goto L1fd;
                case 52: goto L1da;
                case 53: goto L1c6;
                case 54: goto L1b2;
                case 55: goto L19e;
                case 56: goto L18a;
                case 57: goto L176;
                case 58: goto L15a;
                case 59: goto L14b;
                case 60: goto L131;
                case 61: goto L11d;
                case 62: goto L109;
                case 63: goto Lf5;
                case 64: goto Le2;
                case 65: goto Lcf;
                case 66: goto Lb7;
                case 67: goto L9e;
                case 68: goto L89;
                default: goto L85;
            }
        L85:
            r17 = 0
            goto L5a2
        L89:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.datastore.preferences.protobuf.f0 r8 = r0.n(r2)
            r13 = r6
            androidx.datastore.preferences.protobuf.l r13 = (androidx.datastore.preferences.protobuf.C2839l) r13
            r13.b(r15, r5, r8)
            goto L85
        L9e:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = B(r13, r1)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            long r21 = r13 << r19
            long r13 = r13 >> r20
            long r13 = r21 ^ r13
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.F(r15, r13)
            goto L85
        Lb7:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = A(r13, r1)
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            int r13 = r5 << 1
            int r5 = r5 >> 31
            r5 = r5 ^ r13
            androidx.datastore.preferences.protobuf.k r8 = r8.f30725a
            r8.D(r15, r5)
            goto L85
        Lcf:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = B(r13, r1)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.s(r15, r13)
            goto L85
        Le2:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = A(r13, r1)
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            androidx.datastore.preferences.protobuf.k r8 = r8.f30725a
            r8.q(r15, r5)
            goto L85
        Lf5:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = A(r13, r1)
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            androidx.datastore.preferences.protobuf.k r8 = r8.f30725a
            r8.u(r15, r5)
            goto L85
        L109:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = A(r13, r1)
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            androidx.datastore.preferences.protobuf.k r8 = r8.f30725a
            r8.D(r15, r5)
            goto L85
        L11d:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.datastore.preferences.protobuf.h r5 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r5
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            r8.a(r15, r5)
            goto L85
        L131:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.datastore.preferences.protobuf.f0 r8 = r0.n(r2)
            r13 = r6
            androidx.datastore.preferences.protobuf.l r13 = (androidx.datastore.preferences.protobuf.C2839l) r13
            androidx.datastore.preferences.protobuf.k r13 = r13.f30725a
            androidx.datastore.preferences.protobuf.Q r5 = (androidx.datastore.preferences.protobuf.Q) r5
            r13.w(r15, r5, r8)
            goto L85
        L14b:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r12.getObject(r1, r13)
            Q(r15, r5, r6)
            goto L85
        L15a:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r5.h(r13, r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            androidx.datastore.preferences.protobuf.k r8 = r8.f30725a
            r8.m(r15, r5)
            goto L85
        L176:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = A(r13, r1)
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            androidx.datastore.preferences.protobuf.k r8 = r8.f30725a
            r8.q(r15, r5)
            goto L85
        L18a:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = B(r13, r1)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.s(r15, r13)
            goto L85
        L19e:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = A(r13, r1)
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            androidx.datastore.preferences.protobuf.k r8 = r8.f30725a
            r8.u(r15, r5)
            goto L85
        L1b2:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = B(r13, r1)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.F(r15, r13)
            goto L85
        L1c6:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = B(r13, r1)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.F(r15, r13)
            goto L85
        L1da:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r5.h(r13, r1)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r8 = r6
            androidx.datastore.preferences.protobuf.l r8 = (androidx.datastore.preferences.protobuf.C2839l) r8
            androidx.datastore.preferences.protobuf.k r8 = r8.f30725a
            r8.getClass()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r8.q(r15, r5)
            goto L85
        L1fd:
            boolean r5 = r0.r(r15, r2, r1)
            if (r5 == 0) goto L85
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r5.h(r13, r1)
            java.lang.Double r5 = (java.lang.Double) r5
            double r13 = r5.doubleValue()
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.getClass()
            long r13 = java.lang.Double.doubleToRawLongBits(r13)
            r5.s(r15, r13)
            goto L85
        L220:
            java.lang.Object r5 = r12.getObject(r1, r13)
            r0.P(r6, r15, r5, r2)
            goto L85
        L229:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.f0 r13 = r0.n(r2)
            androidx.datastore.preferences.protobuf.g0.u(r5, r8, r6, r13)
            goto L85
        L23a:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r15 = r19
            androidx.datastore.preferences.protobuf.g0.B(r5, r8, r6, r15)
            goto L85
        L249:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.A(r5, r8, r6, r15)
            goto L85
        L258:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.z(r5, r8, r6, r15)
            goto L85
        L267:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.y(r5, r8, r6, r15)
            goto L85
        L276:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.q(r5, r8, r6, r15)
            goto L85
        L285:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.D(r5, r8, r6, r15)
            goto L85
        L294:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.n(r5, r8, r6, r15)
            goto L85
        L2a3:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.r(r5, r8, r6, r15)
            goto L85
        L2b2:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.s(r5, r8, r6, r15)
            goto L85
        L2c1:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.v(r5, r8, r6, r15)
            goto L85
        L2d0:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.E(r5, r8, r6, r15)
            goto L85
        L2df:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.w(r5, r8, r6, r15)
            goto L85
        L2ee:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.t(r5, r8, r6, r15)
            goto L85
        L2fd:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.p(r5, r8, r6, r15)
            goto L85
        L30c:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r15 = 0
            androidx.datastore.preferences.protobuf.g0.B(r5, r8, r6, r15)
        L318:
            r17 = r15
            goto L5a2
        L31c:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.A(r5, r8, r6, r15)
            goto L318
        L329:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.z(r5, r8, r6, r15)
            goto L318
        L336:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.y(r5, r8, r6, r15)
            goto L318
        L343:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.q(r5, r8, r6, r15)
            goto L318
        L350:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.D(r5, r8, r6, r15)
            goto L318
        L35d:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.o(r5, r8, r6)
            goto L85
        L36a:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.f0 r13 = r0.n(r2)
            androidx.datastore.preferences.protobuf.g0.x(r5, r8, r6, r13)
            goto L85
        L37b:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.C(r5, r8, r6)
            goto L85
        L388:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r15 = 0
            androidx.datastore.preferences.protobuf.g0.n(r5, r8, r6, r15)
            goto L318
        L395:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.r(r5, r8, r6, r15)
            goto L318
        L3a3:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.s(r5, r8, r6, r15)
            goto L318
        L3b1:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.v(r5, r8, r6, r15)
            goto L318
        L3bf:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.E(r5, r8, r6, r15)
            goto L318
        L3cd:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.w(r5, r8, r6, r15)
            goto L318
        L3db:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.t(r5, r8, r6, r15)
            goto L318
        L3e9:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.datastore.preferences.protobuf.g0.p(r5, r8, r6, r15)
            goto L318
        L3f7:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a2
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.datastore.preferences.protobuf.f0 r8 = r0.n(r2)
            r13 = r6
            androidx.datastore.preferences.protobuf.l r13 = (androidx.datastore.preferences.protobuf.C2839l) r13
            r13.b(r15, r5, r8)
            goto L5a2
        L40f:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.datastore.preferences.protobuf.l r0 = (androidx.datastore.preferences.protobuf.C2839l) r0
            r19 = 1
            long r21 = r13 << r19
            long r13 = r13 >> r20
            long r13 = r21 ^ r13
            androidx.datastore.preferences.protobuf.k r0 = r0.f30725a
            r0.F(r15, r13)
        L42b:
            r0 = r24
            goto L5a2
        L42f:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            int r8 = r0 << 1
            int r0 = r0 >> 31
            r0 = r0 ^ r8
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.D(r15, r0)
            goto L42b
        L449:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.datastore.preferences.protobuf.l r0 = (androidx.datastore.preferences.protobuf.C2839l) r0
            androidx.datastore.preferences.protobuf.k r0 = r0.f30725a
            r0.s(r15, r13)
            goto L42b
        L45e:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.q(r15, r0)
            goto L42b
        L473:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.u(r15, r0)
            goto L42b
        L488:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.D(r15, r0)
            goto L42b
        L49d:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            java.lang.Object r0 = r12.getObject(r1, r13)
            androidx.datastore.preferences.protobuf.h r0 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r0
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            r5.a(r15, r0)
            goto L42b
        L4b3:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a2
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.datastore.preferences.protobuf.f0 r8 = r0.n(r2)
            r13 = r6
            androidx.datastore.preferences.protobuf.l r13 = (androidx.datastore.preferences.protobuf.C2839l) r13
            androidx.datastore.preferences.protobuf.k r13 = r13.f30725a
            androidx.datastore.preferences.protobuf.Q r5 = (androidx.datastore.preferences.protobuf.Q) r5
            r13.w(r15, r5, r8)
            goto L5a2
        L4cf:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            java.lang.Object r0 = r12.getObject(r1, r13)
            Q(r15, r0, r6)
            goto L42b
        L4e0:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            androidx.datastore.preferences.protobuf.o0$e r0 = androidx.datastore.preferences.protobuf.o0.f30742c
            boolean r0 = r0.c(r13, r1)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.m(r15, r0)
            goto L42b
        L4f8:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.q(r15, r0)
            goto L42b
        L50e:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.datastore.preferences.protobuf.l r0 = (androidx.datastore.preferences.protobuf.C2839l) r0
            androidx.datastore.preferences.protobuf.k r0 = r0.f30725a
            r0.s(r15, r13)
            goto L42b
        L524:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.u(r15, r0)
            goto L42b
        L53a:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.datastore.preferences.protobuf.l r0 = (androidx.datastore.preferences.protobuf.C2839l) r0
            androidx.datastore.preferences.protobuf.k r0 = r0.f30725a
            r0.F(r15, r13)
            goto L42b
        L550:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.datastore.preferences.protobuf.l r0 = (androidx.datastore.preferences.protobuf.C2839l) r0
            androidx.datastore.preferences.protobuf.k r0 = r0.f30725a
            r0.F(r15, r13)
            goto L42b
        L566:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            androidx.datastore.preferences.protobuf.o0$e r0 = androidx.datastore.preferences.protobuf.o0.f30742c
            float r0 = r0.e(r13, r1)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.getClass()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r5.q(r15, r0)
            goto L42b
        L585:
            r17 = 0
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a2
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            double r13 = r5.d(r13, r1)
            r5 = r6
            androidx.datastore.preferences.protobuf.l r5 = (androidx.datastore.preferences.protobuf.C2839l) r5
            androidx.datastore.preferences.protobuf.k r5 = r5.f30725a
            r5.getClass()
            long r13 = java.lang.Double.doubleToRawLongBits(r13)
            r5.s(r15, r13)
        L5a2:
            int r2 = r2 + 3
            goto L2f
        L5a6:
            r16 = 0
            if (r9 != 0) goto L5b4
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r0.f30637m
            androidx.datastore.preferences.protobuf.m0 r1 = r0.g(r1)
            r0.r(r1, r6)
            return
        L5b4:
            r7.j(r9)
            throw r16
    }

    public final <K, V> void P(androidx.datastore.preferences.protobuf.s0 r3, int r4, java.lang.Object r5, int r6) throws java.io.IOException {
            r2 = this;
            if (r5 == 0) goto L4a
            java.lang.Object r6 = r2.m(r6)
            androidx.datastore.preferences.protobuf.L r2 = r2.f30639o
            androidx.datastore.preferences.protobuf.J$a r6 = r2.b(r6)
            androidx.datastore.preferences.protobuf.K r2 = r2.d(r5)
            androidx.datastore.preferences.protobuf.l r3 = (androidx.datastore.preferences.protobuf.C2839l) r3
            androidx.datastore.preferences.protobuf.k r3 = r3.f30725a
            r3.getClass()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L1f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L4a
            java.lang.Object r5 = r2.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            r0 = 2
            r3.C(r4, r0)
            java.lang.Object r0 = r5.getKey()
            java.lang.Object r1 = r5.getValue()
            int r0 = androidx.datastore.preferences.protobuf.J.a(r6, r0, r1)
            r3.E(r0)
            java.lang.Object r0 = r5.getKey()
            java.lang.Object r5 = r5.getValue()
            androidx.datastore.preferences.protobuf.J.b(r3, r6, r0, r5)
            goto L1f
        L4a:
            return
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void a(T r11, T r12) {
            r10 = this;
            boolean r0 = q(r11)
            if (r0 == 0) goto L1d7
            r12.getClass()
            r0 = 0
        La:
            int[] r1 = r10.f30626a
            int r2 = r1.length
            if (r0 >= r2) goto L1b9
            int r2 = r10.N(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            long r6 = (long) r3
            r1 = r1[r0]
            int r2 = M(r2)
            switch(r2) {
                case 0: goto L1a1;
                case 1: goto L18d;
                case 2: goto L179;
                case 3: goto L165;
                case 4: goto L151;
                case 5: goto L13d;
                case 6: goto L129;
                case 7: goto L115;
                case 8: goto L101;
                case 9: goto Lfc;
                case 10: goto Le8;
                case 11: goto Ld4;
                case 12: goto Lc0;
                case 13: goto Lac;
                case 14: goto L98;
                case 15: goto L85;
                case 16: goto L72;
                case 17: goto L6e;
                case 18: goto L68;
                case 19: goto L68;
                case 20: goto L68;
                case 21: goto L68;
                case 22: goto L68;
                case 23: goto L68;
                case 24: goto L68;
                case 25: goto L68;
                case 26: goto L68;
                case 27: goto L68;
                case 28: goto L68;
                case 29: goto L68;
                case 30: goto L68;
                case 31: goto L68;
                case 32: goto L68;
                case 33: goto L68;
                case 34: goto L68;
                case 35: goto L68;
                case 36: goto L68;
                case 37: goto L68;
                case 38: goto L68;
                case 39: goto L68;
                case 40: goto L68;
                case 41: goto L68;
                case 42: goto L68;
                case 43: goto L68;
                case 44: goto L68;
                case 45: goto L68;
                case 46: goto L68;
                case 47: goto L68;
                case 48: goto L68;
                case 49: goto L68;
                case 50: goto L52;
                case 51: goto L3f;
                case 52: goto L3f;
                case 53: goto L3f;
                case 54: goto L3f;
                case 55: goto L3f;
                case 56: goto L3f;
                case 57: goto L3f;
                case 58: goto L3f;
                case 59: goto L3f;
                case 60: goto L3b;
                case 61: goto L28;
                case 62: goto L28;
                case 63: goto L28;
                case 64: goto L28;
                case 65: goto L28;
                case 66: goto L28;
                case 67: goto L28;
                case 68: goto L22;
                default: goto L21;
            }
        L21:
            goto L25
        L22:
            r10.v(r11, r0, r12)
        L25:
            r5 = r11
            goto L1b4
        L28:
            boolean r2 = r10.r(r1, r0, r12)
            if (r2 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r2 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r2 = r2.h(r6, r12)
            androidx.datastore.preferences.protobuf.o0.o(r6, r11, r2)
            r10.J(r1, r0, r11)
            goto L25
        L3b:
            r10.v(r11, r0, r12)
            goto L25
        L3f:
            boolean r2 = r10.r(r1, r0, r12)
            if (r2 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r2 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r2 = r2.h(r6, r12)
            androidx.datastore.preferences.protobuf.o0.o(r6, r11, r2)
            r10.J(r1, r0, r11)
            goto L25
        L52:
            java.lang.Class<?> r1 = androidx.datastore.preferences.protobuf.g0.f30664a
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r2 = r1.h(r6, r11)
            java.lang.Object r1 = r1.h(r6, r12)
            androidx.datastore.preferences.protobuf.L r3 = r10.f30639o
            androidx.datastore.preferences.protobuf.K r1 = r3.a(r2, r1)
            androidx.datastore.preferences.protobuf.o0.o(r6, r11, r1)
            goto L25
        L68:
            androidx.datastore.preferences.protobuf.E r1 = r10.l
            r1.b(r6, r11, r12)
            goto L25
        L6e:
            r10.u(r11, r0, r12)
            goto L25
        L72:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r1 = r1.g(r6, r12)
            androidx.datastore.preferences.protobuf.o0.n(r11, r6, r1)
            r10.I(r0, r11)
            goto L25
        L85:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r1 = r1.f(r6, r12)
            androidx.datastore.preferences.protobuf.o0.m(r1, r6, r11)
            r10.I(r0, r11)
            goto L25
        L98:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r1 = r1.g(r6, r12)
            androidx.datastore.preferences.protobuf.o0.n(r11, r6, r1)
            r10.I(r0, r11)
            goto L25
        Lac:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r1 = r1.f(r6, r12)
            androidx.datastore.preferences.protobuf.o0.m(r1, r6, r11)
            r10.I(r0, r11)
            goto L25
        Lc0:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r1 = r1.f(r6, r12)
            androidx.datastore.preferences.protobuf.o0.m(r1, r6, r11)
            r10.I(r0, r11)
            goto L25
        Ld4:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r1 = r1.f(r6, r12)
            androidx.datastore.preferences.protobuf.o0.m(r1, r6, r11)
            r10.I(r0, r11)
            goto L25
        Le8:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r1 = r1.h(r6, r12)
            androidx.datastore.preferences.protobuf.o0.o(r6, r11, r1)
            r10.I(r0, r11)
            goto L25
        Lfc:
            r10.u(r11, r0, r12)
            goto L25
        L101:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r1 = r1.h(r6, r12)
            androidx.datastore.preferences.protobuf.o0.o(r6, r11, r1)
            r10.I(r0, r11)
            goto L25
        L115:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            boolean r2 = r1.c(r6, r12)
            r1.j(r2, r6, r11)
            r10.I(r0, r11)
            goto L25
        L129:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r1 = r1.f(r6, r12)
            androidx.datastore.preferences.protobuf.o0.m(r1, r6, r11)
            r10.I(r0, r11)
            goto L25
        L13d:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r1 = r1.g(r6, r12)
            androidx.datastore.preferences.protobuf.o0.n(r11, r6, r1)
            r10.I(r0, r11)
            goto L25
        L151:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r1 = r1.f(r6, r12)
            androidx.datastore.preferences.protobuf.o0.m(r1, r6, r11)
            r10.I(r0, r11)
            goto L25
        L165:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r1 = r1.g(r6, r12)
            androidx.datastore.preferences.protobuf.o0.n(r11, r6, r1)
            r10.I(r0, r11)
            goto L25
        L179:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r1 = r1.g(r6, r12)
            androidx.datastore.preferences.protobuf.o0.n(r11, r6, r1)
            r10.I(r0, r11)
            goto L25
        L18d:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c
            float r2 = r1.e(r6, r12)
            r1.m(r11, r6, r2)
            r10.I(r0, r11)
            goto L25
        L1a1:
            boolean r1 = r10.o(r0, r12)
            if (r1 == 0) goto L25
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            double r8 = r4.d(r6, r12)
            r5 = r11
            r4.l(r5, r6, r8)
            r10.I(r0, r5)
        L1b4:
            int r0 = r0 + 3
            r11 = r5
            goto La
        L1b9:
            r5 = r11
            java.lang.Class<?> r11 = androidx.datastore.preferences.protobuf.g0.f30664a
            androidx.datastore.preferences.protobuf.l0<?, ?> r11 = r10.f30637m
            androidx.datastore.preferences.protobuf.m0 r0 = r11.g(r5)
            androidx.datastore.preferences.protobuf.m0 r1 = r11.g(r12)
            androidx.datastore.preferences.protobuf.m0 r0 = r11.k(r0, r1)
            r11.o(r5, r0)
            boolean r11 = r10.f30631f
            if (r11 == 0) goto L1d6
            androidx.datastore.preferences.protobuf.p<?> r10 = r10.f30638n
            androidx.datastore.preferences.protobuf.g0.k(r10, r5, r12)
        L1d6:
            return
        L1d7:
            r5 = r11
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Mutating immutable message: "
            java.lang.String r11 = G4.A.b(r5, r11)
            r10.<init>(r11)
            throw r10
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void b(T r9) {
            r8 = this;
            boolean r0 = q(r9)
            if (r0 != 0) goto L8
            goto L8f
        L8:
            boolean r0 = r9 instanceof androidx.datastore.preferences.protobuf.AbstractC2849w
            r1 = 0
            if (r0 == 0) goto L1b
            r0 = r9
            androidx.datastore.preferences.protobuf.w r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.e(r2)
            r0.memoizedHashCode = r1
            r0.k()
        L1b:
            int[] r0 = r8.f30626a
            int r2 = r0.length
        L1e:
            if (r1 >= r2) goto L81
            int r3 = r8.N(r1)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            long r4 = (long) r4
            int r3 = M(r3)
            r6 = 9
            if (r3 == r6) goto L6b
            r6 = 60
            if (r3 == r6) goto L55
            r6 = 68
            if (r3 == r6) goto L55
            switch(r3) {
                case 17: goto L6b;
                case 18: goto L4f;
                case 19: goto L4f;
                case 20: goto L4f;
                case 21: goto L4f;
                case 22: goto L4f;
                case 23: goto L4f;
                case 24: goto L4f;
                case 25: goto L4f;
                case 26: goto L4f;
                case 27: goto L4f;
                case 28: goto L4f;
                case 29: goto L4f;
                case 30: goto L4f;
                case 31: goto L4f;
                case 32: goto L4f;
                case 33: goto L4f;
                case 34: goto L4f;
                case 35: goto L4f;
                case 36: goto L4f;
                case 37: goto L4f;
                case 38: goto L4f;
                case 39: goto L4f;
                case 40: goto L4f;
                case 41: goto L4f;
                case 42: goto L4f;
                case 43: goto L4f;
                case 44: goto L4f;
                case 45: goto L4f;
                case 46: goto L4f;
                case 47: goto L4f;
                case 48: goto L4f;
                case 49: goto L4f;
                case 50: goto L3d;
                default: goto L3c;
            }
        L3c:
            goto L7e
        L3d:
            sun.misc.Unsafe r3 = androidx.datastore.preferences.protobuf.U.f30625q
            java.lang.Object r6 = r3.getObject(r9, r4)
            if (r6 == 0) goto L7e
            androidx.datastore.preferences.protobuf.L r7 = r8.f30639o
            java.lang.Object r6 = r7.e(r6)
            r3.putObject(r9, r4, r6)
            goto L7e
        L4f:
            androidx.datastore.preferences.protobuf.E r3 = r8.l
            r3.c(r4, r9)
            goto L7e
        L55:
            r3 = r0[r1]
            boolean r3 = r8.r(r3, r1, r9)
            if (r3 == 0) goto L7e
            androidx.datastore.preferences.protobuf.f0 r3 = r8.n(r1)
            sun.misc.Unsafe r6 = androidx.datastore.preferences.protobuf.U.f30625q
            java.lang.Object r4 = r6.getObject(r9, r4)
            r3.b(r4)
            goto L7e
        L6b:
            boolean r3 = r8.o(r1, r9)
            if (r3 == 0) goto L7e
            androidx.datastore.preferences.protobuf.f0 r3 = r8.n(r1)
            sun.misc.Unsafe r6 = androidx.datastore.preferences.protobuf.U.f30625q
            java.lang.Object r4 = r6.getObject(r9, r4)
            r3.b(r4)
        L7e:
            int r1 = r1 + 3
            goto L1e
        L81:
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r8.f30637m
            r0.j(r9)
            boolean r0 = r8.f30631f
            if (r0 == 0) goto L8f
            androidx.datastore.preferences.protobuf.p<?> r8 = r8.f30638n
            r8.f(r9)
        L8f:
            return
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean c(T r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = 0
            r2 = r6
            r3 = r7
            r8 = r3
        Lb:
            int r4 = r0.f30634i
            r5 = 1
            if (r8 >= r4) goto L11d
            int[] r4 = r0.f30633h
            r4 = r4[r8]
            int[] r9 = r0.f30626a
            r10 = r9[r4]
            int r11 = r0.N(r4)
            int r12 = r4 + 2
            r9 = r9[r12]
            r12 = r9 & r6
            int r9 = r9 >>> 20
            int r5 = r5 << r9
            if (r12 == r2) goto L34
            if (r12 == r6) goto L30
            sun.misc.Unsafe r2 = androidx.datastore.preferences.protobuf.U.f30625q
            long r13 = (long) r12
            int r3 = r2.getInt(r1, r13)
        L30:
            r2 = r4
            r4 = r3
            r3 = r12
            goto L38
        L34:
            r15 = r3
            r3 = r2
            r2 = r4
            r4 = r15
        L38:
            r9 = 268435456(0x10000000, float:2.524355E-29)
            r9 = r9 & r11
            if (r9 == 0) goto L45
            boolean r9 = r0.p(r1, r2, r3, r4, r5)
            if (r9 != 0) goto L45
            goto L116
        L45:
            int r9 = M(r11)
            r12 = 9
            if (r9 == r12) goto Lfd
            r12 = 17
            if (r9 == r12) goto Lfd
            r5 = 27
            if (r9 == r5) goto Ld2
            r5 = 60
            if (r9 == r5) goto Lb8
            r5 = 68
            if (r9 == r5) goto Lb8
            r5 = 49
            if (r9 == r5) goto Ld2
            r5 = 50
            if (r9 == r5) goto L67
            goto L117
        L67:
            r5 = r11 & r6
            long r9 = (long) r5
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r5.h(r9, r1)
            androidx.datastore.preferences.protobuf.L r9 = r0.f30639o
            androidx.datastore.preferences.protobuf.K r5 = r9.d(r5)
            boolean r10 = r5.isEmpty()
            if (r10 == 0) goto L7e
            goto L117
        L7e:
            java.lang.Object r2 = r0.m(r2)
            androidx.datastore.preferences.protobuf.J$a r2 = r9.b(r2)
            androidx.datastore.preferences.protobuf.q0 r2 = r2.f30617b
            androidx.datastore.preferences.protobuf.r0 r2 = r2.a()
            androidx.datastore.preferences.protobuf.r0 r9 = androidx.datastore.preferences.protobuf.r0.MESSAGE
            if (r2 == r9) goto L92
            goto L117
        L92:
            java.util.Collection r2 = r5.values()
            java.util.Iterator r2 = r2.iterator()
            r5 = 0
        L9b:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L117
            java.lang.Object r9 = r2.next()
            if (r5 != 0) goto Lb1
            androidx.datastore.preferences.protobuf.c0 r5 = androidx.datastore.preferences.protobuf.c0.f30647c
            java.lang.Class r10 = r9.getClass()
            androidx.datastore.preferences.protobuf.f0 r5 = r5.a(r10)
        Lb1:
            boolean r9 = r5.c(r9)
            if (r9 != 0) goto L9b
            goto L116
        Lb8:
            boolean r5 = r0.r(r10, r2, r1)
            if (r5 == 0) goto L117
            androidx.datastore.preferences.protobuf.f0 r2 = r0.n(r2)
            r5 = r11 & r6
            long r9 = (long) r5
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r5.h(r9, r1)
            boolean r2 = r2.c(r5)
            if (r2 != 0) goto L117
            goto L116
        Ld2:
            r5 = r11 & r6
            long r9 = (long) r5
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r5.h(r9, r1)
            java.util.List r5 = (java.util.List) r5
            boolean r9 = r5.isEmpty()
            if (r9 == 0) goto Le4
            goto L117
        Le4:
            androidx.datastore.preferences.protobuf.f0 r2 = r0.n(r2)
            r9 = r7
        Le9:
            int r10 = r5.size()
            if (r9 >= r10) goto L117
            java.lang.Object r10 = r5.get(r9)
            boolean r10 = r2.c(r10)
            if (r10 != 0) goto Lfa
            goto L116
        Lfa:
            int r9 = r9 + 1
            goto Le9
        Lfd:
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L117
            androidx.datastore.preferences.protobuf.f0 r2 = r0.n(r2)
            r5 = r11 & r6
            long r9 = (long) r5
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r5.h(r9, r1)
            boolean r2 = r2.c(r5)
            if (r2 != 0) goto L117
        L116:
            return r7
        L117:
            int r8 = r8 + 1
            r2 = r3
            r3 = r4
            goto Lb
        L11d:
            boolean r2 = r0.f30631f
            if (r2 == 0) goto L12a
            androidx.datastore.preferences.protobuf.p<?> r0 = r0.f30638n
            androidx.datastore.preferences.protobuf.s r0 = r0.c(r1)
            r0.e()
        L12a:
            return r5
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final T d() {
            r1 = this;
            androidx.datastore.preferences.protobuf.W r0 = r1.f30636k
            androidx.datastore.preferences.protobuf.w r1 = r1.f30630e
            androidx.datastore.preferences.protobuf.w r1 = r0.a(r1)
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final int e(androidx.datastore.preferences.protobuf.AbstractC2828a r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            r6 = 1
            sun.misc.Unsafe r7 = androidx.datastore.preferences.protobuf.U.f30625q
            r8 = 0
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r8
            r4 = r2
            r10 = r4
            r3 = r9
        Lf:
            int[] r5 = r0.f30626a
            int r11 = r5.length
            if (r2 >= r11) goto L716
            int r11 = r0.N(r2)
            int r12 = M(r11)
            r13 = r5[r2]
            int r14 = r2 + 2
            r5 = r5[r14]
            r14 = r5 & r9
            r15 = 17
            if (r12 > r15) goto L3a
            if (r14 == r3) goto L35
            if (r14 != r9) goto L2e
            r4 = r8
            goto L34
        L2e:
            long r3 = (long) r14
            int r3 = r7.getInt(r1, r3)
            r4 = r3
        L34:
            r3 = r14
        L35:
            int r5 = r5 >>> 20
            int r5 = r6 << r5
            goto L3b
        L3a:
            r5 = r8
        L3b:
            r11 = r11 & r9
            long r14 = (long) r11
            androidx.datastore.preferences.protobuf.t r11 = androidx.datastore.preferences.protobuf.EnumC2846t.DOUBLE_LIST_PACKED
            int r11 = r11.a()
            if (r12 < r11) goto L4b
            androidx.datastore.preferences.protobuf.t r11 = androidx.datastore.preferences.protobuf.EnumC2846t.SINT64_LIST_PACKED
            int r11 = r11.a()
        L4b:
            switch(r12) {
                case 0: goto L700;
                case 1: goto L6f2;
                case 2: goto L6dc;
                case 3: goto L6c6;
                case 4: goto L6af;
                case 5: goto L6a1;
                case 6: goto L693;
                case 7: goto L683;
                case 8: goto L65d;
                case 9: goto L625;
                case 10: goto L612;
                case 11: goto L5fd;
                case 12: goto L5e7;
                case 13: goto L5d8;
                case 14: goto L5c3;
                case 15: goto L5ac;
                case 16: goto L592;
                case 17: goto L571;
                case 18: goto L563;
                case 19: goto L555;
                case 20: goto L533;
                case 21: goto L517;
                case 22: goto L4fb;
                case 23: goto L4ed;
                case 24: goto L4df;
                case 25: goto L4c3;
                case 26: goto L46a;
                case 27: goto L426;
                case 28: goto L3fa;
                case 29: goto L3e0;
                case 30: goto L3c6;
                case 31: goto L3b9;
                case 32: goto L3aa;
                case 33: goto L390;
                case 34: goto L371;
                case 35: goto L355;
                case 36: goto L339;
                case 37: goto L321;
                case 38: goto L309;
                case 39: goto L2f1;
                case 40: goto L2d5;
                case 41: goto L2b9;
                case 42: goto L29f;
                case 43: goto L288;
                case 44: goto L271;
                case 45: goto L256;
                case 46: goto L23b;
                case 47: goto L224;
                case 48: goto L209;
                case 49: goto L1ce;
                case 50: goto L1be;
                case 51: goto L1b2;
                case 52: goto L1a6;
                case 53: goto L192;
                case 54: goto L17e;
                case 55: goto L169;
                case 56: goto L15d;
                case 57: goto L151;
                case 58: goto L144;
                case 59: goto L120;
                case 60: goto Lec;
                case 61: goto Ldb;
                case 62: goto Lc8;
                case 63: goto Lb4;
                case 64: goto La7;
                case 65: goto L9a;
                case 66: goto L86;
                case 67: goto L71;
                case 68: goto L4f;
                default: goto L4e;
            }
        L4e:
            goto L6d
        L4f:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.datastore.preferences.protobuf.Q r5 = (androidx.datastore.preferences.protobuf.Q) r5
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r2)
            int r12 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r12 = r12 * 2
            androidx.datastore.preferences.protobuf.a r5 = (androidx.datastore.preferences.protobuf.AbstractC2828a) r5
            int r5 = r5.d(r11)
            int r5 = r5 + r12
        L6c:
            int r10 = r10 + r5
        L6d:
            r18 = r6
            goto L710
        L71:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            long r11 = B(r14, r1)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.f(r11)
        L83:
            int r11 = r11 + r5
            int r10 = r10 + r11
            goto L6d
        L86:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = A(r14, r1)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.e(r5)
        L98:
            int r5 = r5 + r11
            goto L6c
        L9a:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
        La4:
            int r5 = r5 + 8
            goto L6c
        La7:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
        Lb1:
            int r5 = r5 + 4
            goto L6c
        Lb4:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = A(r14, r1)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            long r12 = (long) r5
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r12)
            goto L98
        Lc8:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = A(r14, r1)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L98
        Ldb:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.datastore.preferences.protobuf.h r5 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r5
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.b(r13, r5)
            goto L6c
        Lec:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r2)
            java.lang.Class<?> r12 = androidx.datastore.preferences.protobuf.g0.f30664a
            boolean r12 = r5 instanceof androidx.datastore.preferences.protobuf.C
            if (r12 == 0) goto L10b
            androidx.datastore.preferences.protobuf.C r5 = (androidx.datastore.preferences.protobuf.C) r5
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.d(r5)
            goto L98
        L10b:
            androidx.datastore.preferences.protobuf.Q r5 = (androidx.datastore.preferences.protobuf.Q) r5
            int r12 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            androidx.datastore.preferences.protobuf.a r5 = (androidx.datastore.preferences.protobuf.AbstractC2828a) r5
            int r5 = r5.d(r11)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            int r11 = r11 + r5
            int r5 = r11 + r12
            goto L6c
        L120:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r7.getObject(r1, r14)
            boolean r11 = r5 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            if (r11 == 0) goto L138
            androidx.datastore.preferences.protobuf.h r5 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r5
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.b(r13, r5)
        L134:
            int r5 = r5 + r10
            r10 = r5
            goto L6d
        L138:
            java.lang.String r5 = (java.lang.String) r5
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.g(r5)
            int r5 = r5 + r11
            goto L134
        L144:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = r5 + r6
            goto L6c
        L151:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto Lb1
        L15d:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto La4
        L169:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = A(r14, r1)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            long r12 = (long) r5
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r12)
            goto L98
        L17e:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            long r11 = B(r14, r1)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r11)
            goto L83
        L192:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            long r11 = B(r14, r1)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r11)
            goto L83
        L1a6:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto Lb1
        L1b2:
            boolean r5 = r0.r(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto La4
        L1be:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.lang.Object r11 = r0.m(r2)
            androidx.datastore.preferences.protobuf.L r12 = r0.f30639o
            int r5 = r12.f(r5, r13, r11)
            goto L6c
        L1ce:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r2)
            java.lang.Class<?> r12 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r12 = r5.size()
            if (r12 != 0) goto L1e4
            r15 = r8
        L1e1:
            r18 = r6
            goto L206
        L1e4:
            r14 = r8
            r15 = r14
        L1e6:
            if (r14 >= r12) goto L1e1
            java.lang.Object r16 = r5.get(r14)
            androidx.datastore.preferences.protobuf.Q r16 = (androidx.datastore.preferences.protobuf.Q) r16
            int r17 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r17 = r17 * 2
            r18 = r6
            r6 = r16
            androidx.datastore.preferences.protobuf.a r6 = (androidx.datastore.preferences.protobuf.AbstractC2828a) r6
            int r6 = r6.d(r11)
            int r6 = r6 + r17
            int r15 = r15 + r6
            int r14 = r14 + 1
            r6 = r18
            goto L1e6
        L206:
            int r10 = r10 + r15
            goto L710
        L209:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.g(r5)
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
        L21f:
            int r11 = r11 + r6
            int r11 = r11 + r5
            int r10 = r10 + r11
            goto L710
        L224:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.f(r5)
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L23b:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r5 = r5.size()
            int r5 = r5 * 8
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L256:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r5 = r5.size()
            int r5 = r5 * 4
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L271:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.a(r5)
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L288:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.h(r5)
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L29f:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r5 = r5.size()
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L2b9:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r5 = r5.size()
            int r5 = r5 * 4
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L2d5:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r5 = r5.size()
            int r5 = r5 * 8
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L2f1:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.d(r5)
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L309:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.i(r5)
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L321:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.e(r5)
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L339:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r5 = r5.size()
            int r5 = r5 * 4
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L355:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r5 = r5.size()
            int r5 = r5 * 8
            if (r5 <= 0) goto L710
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            goto L21f
        L371:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L383
        L381:
            r11 = r8
            goto L38d
        L383:
            int r5 = androidx.datastore.preferences.protobuf.g0.g(r5)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
        L38b:
            int r11 = r11 * r6
            int r11 = r11 + r5
        L38d:
            int r10 = r10 + r11
            goto L710
        L390:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L3a1
            goto L381
        L3a1:
            int r5 = androidx.datastore.preferences.protobuf.g0.f(r5)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto L38b
        L3aa:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.c(r13, r5)
        L3b6:
            int r10 = r10 + r5
            goto L710
        L3b9:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.b(r13, r5)
            goto L3b6
        L3c6:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L3d7
            goto L381
        L3d7:
            int r5 = androidx.datastore.preferences.protobuf.g0.a(r5)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto L38b
        L3e0:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L3f1
            goto L381
        L3f1:
            int r5 = androidx.datastore.preferences.protobuf.g0.h(r5)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto L38b
        L3fa:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L40c
            goto L381
        L40c:
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = r11 * r6
            r6 = r8
        L412:
            int r12 = r5.size()
            if (r6 >= r12) goto L38d
            java.lang.Object r12 = r5.get(r6)
            androidx.datastore.preferences.protobuf.h r12 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r12
            int r12 = androidx.datastore.preferences.protobuf.AbstractC2838k.c(r12)
            int r11 = r11 + r12
            int r6 = r6 + 1
            goto L412
        L426:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            androidx.datastore.preferences.protobuf.f0 r6 = r0.n(r2)
            java.lang.Class<?> r11 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r11 = r5.size()
            if (r11 != 0) goto L43c
            r12 = r8
            goto L467
        L43c:
            int r12 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r12 = r12 * r11
            r13 = r8
        L442:
            if (r13 >= r11) goto L467
            java.lang.Object r14 = r5.get(r13)
            boolean r15 = r14 instanceof androidx.datastore.preferences.protobuf.C
            if (r15 == 0) goto L455
            androidx.datastore.preferences.protobuf.C r14 = (androidx.datastore.preferences.protobuf.C) r14
            int r14 = androidx.datastore.preferences.protobuf.AbstractC2838k.d(r14)
            int r14 = r14 + r12
            r12 = r14
            goto L464
        L455:
            androidx.datastore.preferences.protobuf.Q r14 = (androidx.datastore.preferences.protobuf.Q) r14
            androidx.datastore.preferences.protobuf.a r14 = (androidx.datastore.preferences.protobuf.AbstractC2828a) r14
            int r14 = r14.d(r6)
            int r15 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r14)
            int r15 = r15 + r14
            int r15 = r15 + r12
            r12 = r15
        L464:
            int r13 = r13 + 1
            goto L442
        L467:
            int r10 = r10 + r12
            goto L710
        L46a:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L47c
            goto L381
        L47c:
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = r11 * r6
            boolean r12 = r5 instanceof androidx.datastore.preferences.protobuf.D
            if (r12 == 0) goto L4a5
            androidx.datastore.preferences.protobuf.D r5 = (androidx.datastore.preferences.protobuf.D) r5
            r12 = r8
        L488:
            if (r12 >= r6) goto L38d
            java.lang.Object r13 = r5.w()
            boolean r14 = r13 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            if (r14 == 0) goto L49b
            androidx.datastore.preferences.protobuf.h r13 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r13
            int r13 = androidx.datastore.preferences.protobuf.AbstractC2838k.c(r13)
        L498:
            int r13 = r13 + r11
            r11 = r13
            goto L4a2
        L49b:
            java.lang.String r13 = (java.lang.String) r13
            int r13 = androidx.datastore.preferences.protobuf.AbstractC2838k.g(r13)
            goto L498
        L4a2:
            int r12 = r12 + 1
            goto L488
        L4a5:
            r12 = r8
        L4a6:
            if (r12 >= r6) goto L38d
            java.lang.Object r13 = r5.get(r12)
            boolean r14 = r13 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            if (r14 == 0) goto L4b9
            androidx.datastore.preferences.protobuf.h r13 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r13
            int r13 = androidx.datastore.preferences.protobuf.AbstractC2838k.c(r13)
        L4b6:
            int r13 = r13 + r11
            r11 = r13
            goto L4c0
        L4b9:
            java.lang.String r13 = (java.lang.String) r13
            int r13 = androidx.datastore.preferences.protobuf.AbstractC2838k.g(r13)
            goto L4b6
        L4c0:
            int r12 = r12 + 1
            goto L4a6
        L4c3:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r5 = r5.size()
            if (r5 != 0) goto L4d5
            r6 = r8
            goto L4dc
        L4d5:
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r6 = r6 + 1
            int r6 = r6 * r5
        L4dc:
            int r10 = r10 + r6
            goto L710
        L4df:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.b(r13, r5)
            goto L3b6
        L4ed:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.c(r13, r5)
            goto L3b6
        L4fb:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L50d
            goto L381
        L50d:
            int r5 = androidx.datastore.preferences.protobuf.g0.d(r5)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto L38b
        L517:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L529
            goto L381
        L529:
            int r5 = androidx.datastore.preferences.protobuf.g0.i(r5)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto L38b
        L533:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.datastore.preferences.protobuf.g0.f30664a
            int r6 = r5.size()
            if (r6 != 0) goto L545
            goto L381
        L545:
            int r6 = androidx.datastore.preferences.protobuf.g0.e(r5)
            int r5 = r5.size()
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = r11 * r5
            int r11 = r11 + r6
            goto L38d
        L555:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.b(r13, r5)
            goto L3b6
        L563:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.datastore.preferences.protobuf.g0.c(r13, r5)
            goto L3b6
        L571:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L710
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.datastore.preferences.protobuf.Q r5 = (androidx.datastore.preferences.protobuf.Q) r5
            androidx.datastore.preferences.protobuf.f0 r6 = r0.n(r2)
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r11 = r11 * 2
            androidx.datastore.preferences.protobuf.a r5 = (androidx.datastore.preferences.protobuf.AbstractC2828a) r5
            int r5 = r5.d(r6)
            int r5 = r5 + r11
            goto L3b6
        L592:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            long r5 = r7.getLong(r1, r14)
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.f(r5)
        L5a6:
            int r5 = r5 + r0
            int r10 = r10 + r5
        L5a8:
            r0 = r19
            goto L710
        L5ac:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            int r0 = r7.getInt(r1, r14)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.e(r0)
        L5c0:
            int r0 = r0 + r5
        L5c1:
            int r10 = r10 + r0
            goto L5a8
        L5c3:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d2
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
        L5cf:
            int r0 = r0 + 8
        L5d1:
            int r10 = r10 + r0
        L5d2:
            r0 = r19
            r1 = r20
            goto L710
        L5d8:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d2
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
        L5e4:
            int r0 = r0 + 4
            goto L5d1
        L5e7:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            int r0 = r7.getInt(r1, r14)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            long r11 = (long) r0
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r11)
            goto L5c0
        L5fd:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            int r0 = r7.getInt(r1, r14)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r0)
            goto L5c0
        L612:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            java.lang.Object r0 = r7.getObject(r1, r14)
            androidx.datastore.preferences.protobuf.h r0 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r0
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.b(r13, r0)
            goto L5c1
        L625:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L710
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.datastore.preferences.protobuf.f0 r6 = r0.n(r2)
            java.lang.Class<?> r11 = androidx.datastore.preferences.protobuf.g0.f30664a
            boolean r11 = r5 instanceof androidx.datastore.preferences.protobuf.C
            if (r11 == 0) goto L648
            androidx.datastore.preferences.protobuf.C r5 = (androidx.datastore.preferences.protobuf.C) r5
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.d(r5)
            int r5 = r5 + r6
            goto L3b6
        L648:
            androidx.datastore.preferences.protobuf.Q r5 = (androidx.datastore.preferences.protobuf.Q) r5
            int r11 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            androidx.datastore.preferences.protobuf.a r5 = (androidx.datastore.preferences.protobuf.AbstractC2828a) r5
            int r5 = r5.d(r6)
            int r6 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r5)
            int r6 = r6 + r5
            int r5 = r6 + r11
            goto L3b6
        L65d:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            java.lang.Object r0 = r7.getObject(r1, r14)
            boolean r5 = r0 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            if (r5 == 0) goto L677
            androidx.datastore.preferences.protobuf.h r0 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r0
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.b(r13, r0)
        L673:
            int r0 = r0 + r10
            r10 = r0
            goto L5a8
        L677:
            java.lang.String r0 = (java.lang.String) r0
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.g(r0)
            int r0 = r0 + r5
            goto L673
        L683:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d2
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r0 = r0 + 1
            goto L5d1
        L693:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d2
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto L5e4
        L6a1:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d2
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto L5cf
        L6af:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            int r0 = r7.getInt(r1, r14)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            long r11 = (long) r0
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r11)
            goto L5c0
        L6c6:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            long r5 = r7.getLong(r1, r14)
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r5)
            goto L5a6
        L6dc:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a8
            long r5 = r7.getLong(r1, r14)
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r5)
            goto L5a6
        L6f2:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d2
            int r0 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            goto L5e4
        L700:
            r18 = r6
            boolean r5 = r0.p(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L710
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r13)
            int r5 = r5 + 8
            goto L3b6
        L710:
            int r2 = r2 + 3
            r6 = r18
            goto Lf
        L716:
            r18 = r6
            androidx.datastore.preferences.protobuf.l0<?, ?> r2 = r0.f30637m
            androidx.datastore.preferences.protobuf.m0 r3 = r2.g(r1)
            int r2 = r2.h(r3)
            int r2 = r2 + r10
            boolean r3 = r0.f30631f
            if (r3 == 0) goto L773
            androidx.datastore.preferences.protobuf.p<?> r0 = r0.f30638n
            androidx.datastore.preferences.protobuf.s r0 = r0.c(r1)
            androidx.datastore.preferences.protobuf.h0 r0 = r0.f30753a
            java.util.List<androidx.datastore.preferences.protobuf.i0<K, V>$c> r1 = r0.f30692a
            int r1 = r1.size()
            r3 = r8
        L736:
            if (r8 >= r1) goto L74e
            java.util.Map$Entry r4 = r0.c(r8)
            java.lang.Object r5 = r4.getKey()
            androidx.datastore.preferences.protobuf.s$b r5 = (androidx.datastore.preferences.protobuf.C2845s.b) r5
            java.lang.Object r4 = r4.getValue()
            int r4 = androidx.datastore.preferences.protobuf.C2845s.c(r5, r4)
            int r3 = r3 + r4
            int r8 = r8 + 1
            goto L736
        L74e:
            java.util.Set r0 = r0.d()
            java.util.Iterator r0 = r0.iterator()
        L756:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L772
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r4 = r1.getKey()
            androidx.datastore.preferences.protobuf.s$b r4 = (androidx.datastore.preferences.protobuf.C2845s.b) r4
            java.lang.Object r1 = r1.getValue()
            int r1 = androidx.datastore.preferences.protobuf.C2845s.c(r4, r1)
            int r3 = r3 + r1
            goto L756
        L772:
            int r2 = r2 + r3
        L773:
            return r2
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void f(java.lang.Object r8, androidx.datastore.preferences.protobuf.C2837j r9, androidx.datastore.preferences.protobuf.C2842o r10) throws java.io.IOException {
            r7 = this;
            r10.getClass()
            boolean r0 = q(r8)
            if (r0 == 0) goto L15
            androidx.datastore.preferences.protobuf.l0<?, ?> r2 = r7.f30637m
            androidx.datastore.preferences.protobuf.p<?> r3 = r7.f30638n
            r1 = r7
            r4 = r8
            r5 = r9
            r6 = r10
            r1.s(r2, r3, r4, r5, r6)
            return
        L15:
            r4 = r8
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Mutating immutable message: "
            java.lang.String r8 = G4.A.b(r4, r8)
            r7.<init>(r8)
            throw r7
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final int g(androidx.datastore.preferences.protobuf.AbstractC2849w r12) {
            r11 = this;
            int[] r0 = r11.f30626a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r2 >= r1) goto L27c
            int r4 = r11.N(r2)
            r5 = r0[r2]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r4
            long r6 = (long) r6
            int r4 = M(r4)
            r8 = 1237(0x4d5, float:1.733E-42)
            r9 = 1231(0x4cf, float:1.725E-42)
            r10 = 37
            switch(r4) {
                case 0: goto L266;
                case 1: goto L258;
                case 2: goto L24a;
                case 3: goto L23c;
                case 4: goto L232;
                case 5: goto L224;
                case 6: goto L21a;
                case 7: goto L20c;
                case 8: goto L1fc;
                case 9: goto L1ef;
                case 10: goto L1e1;
                case 11: goto L1d7;
                case 12: goto L1cd;
                case 13: goto L1c3;
                case 14: goto L1b5;
                case 15: goto L1ab;
                case 16: goto L19d;
                case 17: goto L18c;
                case 18: goto L17e;
                case 19: goto L17e;
                case 20: goto L17e;
                case 21: goto L17e;
                case 22: goto L17e;
                case 23: goto L17e;
                case 24: goto L17e;
                case 25: goto L17e;
                case 26: goto L17e;
                case 27: goto L17e;
                case 28: goto L17e;
                case 29: goto L17e;
                case 30: goto L17e;
                case 31: goto L17e;
                case 32: goto L17e;
                case 33: goto L17e;
                case 34: goto L17e;
                case 35: goto L17e;
                case 36: goto L17e;
                case 37: goto L17e;
                case 38: goto L17e;
                case 39: goto L17e;
                case 40: goto L17e;
                case 41: goto L17e;
                case 42: goto L17e;
                case 43: goto L17e;
                case 44: goto L17e;
                case 45: goto L17e;
                case 46: goto L17e;
                case 47: goto L17e;
                case 48: goto L17e;
                case 49: goto L17e;
                case 50: goto L170;
                case 51: goto L152;
                case 52: goto L138;
                case 53: goto L126;
                case 54: goto L114;
                case 55: goto L106;
                case 56: goto Lf4;
                case 57: goto Le6;
                case 58: goto Lc9;
                case 59: goto Lb3;
                case 60: goto La0;
                case 61: goto L8d;
                case 62: goto L80;
                case 63: goto L73;
                case 64: goto L66;
                case 65: goto L55;
                case 66: goto L48;
                case 67: goto L37;
                case 68: goto L21;
                default: goto L1f;
            }
        L1f:
            goto L278
        L21:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
        L33:
            int r4 = r4 + r3
            r3 = r4
            goto L278
        L37:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L48:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = A(r6, r12)
            goto L33
        L55:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L66:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = A(r6, r12)
            goto L33
        L73:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = A(r6, r12)
            goto L33
        L80:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = A(r6, r12)
            goto L33
        L8d:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        La0:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
            goto L33
        Lb3:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L33
        Lc9:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.nio.charset.Charset r5 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            if (r4 == 0) goto Le2
        Le1:
            r8 = r9
        Le2:
            int r8 = r8 + r3
            r3 = r8
            goto L278
        Le6:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = A(r6, r12)
            goto L33
        Lf4:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L106:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = A(r6, r12)
            goto L33
        L114:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L126:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L138:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L33
        L152:
            boolean r4 = r11.r(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.Double r4 = (java.lang.Double) r4
            double r4 = r4.doubleValue()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L170:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L17e:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L18c:
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            if (r4 == 0) goto L198
            int r10 = r4.hashCode()
        L198:
            int r3 = r3 * 53
            int r3 = r3 + r10
            goto L278
        L19d:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L1ab:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r4 = r4.f(r6, r12)
            goto L33
        L1b5:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L1c3:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r4 = r4.f(r6, r12)
            goto L33
        L1cd:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r4 = r4.f(r6, r12)
            goto L33
        L1d7:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r4 = r4.f(r6, r12)
            goto L33
        L1e1:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L1ef:
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            if (r4 == 0) goto L198
            int r10 = r4.hashCode()
            goto L198
        L1fc:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r4 = r4.h(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L33
        L20c:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            boolean r4 = r4.c(r6, r12)
            java.nio.charset.Charset r5 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            if (r4 == 0) goto Le2
            goto Le1
        L21a:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r4 = r4.f(r6, r12)
            goto L33
        L224:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L232:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r4 = r4.f(r6, r12)
            goto L33
        L23c:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L24a:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r4 = r4.g(r6, r12)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L258:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            float r4 = r4.e(r6, r12)
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L33
        L266:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            double r4 = r4.d(r6, r12)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = androidx.datastore.preferences.protobuf.C2851y.b(r4)
            goto L33
        L278:
            int r2 = r2 + 3
            goto L5
        L27c:
            int r3 = r3 * 53
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r11.f30637m
            androidx.datastore.preferences.protobuf.m0 r0 = r0.g(r12)
            int r0 = r0.hashCode()
            int r0 = r0 + r3
            boolean r1 = r11.f30631f
            if (r1 == 0) goto L29d
            int r0 = r0 * 53
            androidx.datastore.preferences.protobuf.p<?> r11 = r11.f30638n
            androidx.datastore.preferences.protobuf.s r11 = r11.c(r12)
            androidx.datastore.preferences.protobuf.h0 r11 = r11.f30753a
            int r11 = r11.hashCode()
            int r11 = r11 + r0
            return r11
        L29d:
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void h(T r19, androidx.datastore.preferences.protobuf.s0 r20) throws java.io.IOException {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r2
            androidx.datastore.preferences.protobuf.l r3 = (androidx.datastore.preferences.protobuf.C2839l) r3
            r3.getClass()
            androidx.datastore.preferences.protobuf.s0$a r4 = androidx.datastore.preferences.protobuf.s0.a.ASCENDING
            androidx.datastore.preferences.protobuf.s0$a r5 = androidx.datastore.preferences.protobuf.s0.a.DESCENDING
            if (r4 != r5) goto L600
            androidx.datastore.preferences.protobuf.l0<?, ?> r4 = r0.f30637m
            androidx.datastore.preferences.protobuf.m0 r5 = r4.g(r1)
            r4.r(r5, r2)
            boolean r4 = r0.f30631f
            androidx.datastore.preferences.protobuf.p<?> r5 = r0.f30638n
            r6 = 0
            if (r4 == 0) goto L6e
            androidx.datastore.preferences.protobuf.s r4 = r5.c(r1)
            androidx.datastore.preferences.protobuf.h0 r7 = r4.f30753a
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L6e
            androidx.datastore.preferences.protobuf.h0 r7 = r4.f30753a
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L3b
            java.util.Iterator r4 = java.util.Collections.emptyIterator()
            goto L67
        L3b:
            boolean r4 = r4.f30755c
            if (r4 == 0) goto L56
            androidx.datastore.preferences.protobuf.B$b r4 = new androidx.datastore.preferences.protobuf.B$b
            androidx.datastore.preferences.protobuf.i0<K, V>$b r8 = r7.f30697f
            if (r8 != 0) goto L4c
            androidx.datastore.preferences.protobuf.i0$b r8 = new androidx.datastore.preferences.protobuf.i0$b
            r8.<init>(r7)
            r7.f30697f = r8
        L4c:
            androidx.datastore.preferences.protobuf.i0<K, V>$b r7 = r7.f30697f
            java.util.Iterator r7 = r7.iterator()
            r4.<init>(r7)
            goto L67
        L56:
            androidx.datastore.preferences.protobuf.i0<K, V>$b r4 = r7.f30697f
            if (r4 != 0) goto L61
            androidx.datastore.preferences.protobuf.i0$b r4 = new androidx.datastore.preferences.protobuf.i0$b
            r4.<init>(r7)
            r7.f30697f = r4
        L61:
            androidx.datastore.preferences.protobuf.i0<K, V>$b r4 = r7.f30697f
            java.util.Iterator r4 = r4.iterator()
        L67:
            java.lang.Object r4 = r4.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            goto L6f
        L6e:
            r4 = r6
        L6f:
            int[] r7 = r0.f30626a
            int r8 = r7.length
            int r8 = r8 + (-3)
        L74:
            if (r8 < 0) goto L5f9
            int r9 = r0.N(r8)
            r10 = r7[r8]
            if (r4 == 0) goto L88
            r5.a(r4)
            if (r10 < 0) goto L84
            goto L88
        L84:
            r5.j(r4)
            throw r6
        L88:
            int r11 = M(r9)
            r12 = 63
            r13 = 1
            r14 = 0
            r15 = 1048575(0xfffff, float:1.469367E-39)
            switch(r11) {
                case 0: goto L5db;
                case 1: goto L5c0;
                case 2: goto L5ac;
                case 3: goto L598;
                case 4: goto L584;
                case 5: goto L56f;
                case 6: goto L55a;
                case 7: goto L545;
                case 8: goto L532;
                case 9: goto L517;
                case 10: goto L502;
                case 11: goto L4ed;
                case 12: goto L4d8;
                case 13: goto L4c3;
                case 14: goto L4ae;
                case 15: goto L494;
                case 16: goto L479;
                case 17: goto L462;
                case 18: goto L451;
                case 19: goto L440;
                case 20: goto L42f;
                case 21: goto L41e;
                case 22: goto L40d;
                case 23: goto L3fc;
                case 24: goto L3eb;
                case 25: goto L3da;
                case 26: goto L3c9;
                case 27: goto L3b4;
                case 28: goto L3a3;
                case 29: goto L392;
                case 30: goto L381;
                case 31: goto L370;
                case 32: goto L35f;
                case 33: goto L34e;
                case 34: goto L33d;
                case 35: goto L32c;
                case 36: goto L31b;
                case 37: goto L30a;
                case 38: goto L2f9;
                case 39: goto L2e8;
                case 40: goto L2d7;
                case 41: goto L2c6;
                case 42: goto L2b5;
                case 43: goto L2a4;
                case 44: goto L293;
                case 45: goto L282;
                case 46: goto L271;
                case 47: goto L260;
                case 48: goto L24f;
                case 49: goto L23a;
                case 50: goto L22d;
                case 51: goto L20b;
                case 52: goto L1e9;
                case 53: goto L1d6;
                case 54: goto L1c3;
                case 55: goto L1b0;
                case 56: goto L19d;
                case 57: goto L18a;
                case 58: goto L16f;
                case 59: goto L15c;
                case 60: goto L141;
                case 61: goto L12c;
                case 62: goto L119;
                case 63: goto L106;
                case 64: goto Lf3;
                case 65: goto Le0;
                case 66: goto Lc8;
                case 67: goto Laf;
                case 68: goto L98;
                default: goto L96;
            }
        L96:
            goto L5f5
        L98:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r8)
            r3.b(r10, r9, r11)
            goto L5f5
        Laf:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r14 = (long) r9
            long r14 = B(r14, r1)
            long r16 = r14 << r13
            long r11 = r14 >> r12
            long r11 = r16 ^ r11
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.F(r10, r11)
            goto L5f5
        Lc8:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = A(r11, r1)
            int r11 = r9 << 1
            int r9 = r9 >> 31
            r9 = r9 ^ r11
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.D(r10, r9)
            goto L5f5
        Le0:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            long r11 = B(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.s(r10, r11)
            goto L5f5
        Lf3:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = A(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.q(r10, r9)
            goto L5f5
        L106:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = A(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.u(r10, r9)
            goto L5f5
        L119:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = A(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.D(r10, r9)
            goto L5f5
        L12c:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            androidx.datastore.preferences.protobuf.h r9 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r9
            r3.a(r10, r9)
            goto L5f5
        L141:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r8)
            androidx.datastore.preferences.protobuf.k r12 = r3.f30725a
            androidx.datastore.preferences.protobuf.Q r9 = (androidx.datastore.preferences.protobuf.Q) r9
            r12.w(r10, r9, r11)
            goto L5f5
        L15c:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            Q(r10, r9, r2)
            goto L5f5
        L16f:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.m(r10, r9)
            goto L5f5
        L18a:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = A(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.q(r10, r9)
            goto L5f5
        L19d:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            long r11 = B(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.s(r10, r11)
            goto L5f5
        L1b0:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = A(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.u(r10, r9)
            goto L5f5
        L1c3:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            long r11 = B(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.F(r10, r11)
            goto L5f5
        L1d6:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            long r11 = B(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.F(r10, r11)
            goto L5f5
        L1e9:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.getClass()
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            r11.q(r10, r9)
            goto L5f5
        L20b:
            boolean r11 = r0.r(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.lang.Double r9 = (java.lang.Double) r9
            double r11 = r9.doubleValue()
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.getClass()
            long r11 = java.lang.Double.doubleToRawLongBits(r11)
            r9.s(r10, r11)
            goto L5f5
        L22d:
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            r0.P(r2, r10, r9, r8)
            goto L5f5
        L23a:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r8)
            androidx.datastore.preferences.protobuf.g0.u(r10, r9, r2, r11)
            goto L5f5
        L24f:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.B(r10, r9, r2, r13)
            goto L5f5
        L260:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.A(r10, r9, r2, r13)
            goto L5f5
        L271:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.z(r10, r9, r2, r13)
            goto L5f5
        L282:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.y(r10, r9, r2, r13)
            goto L5f5
        L293:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.q(r10, r9, r2, r13)
            goto L5f5
        L2a4:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.D(r10, r9, r2, r13)
            goto L5f5
        L2b5:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.n(r10, r9, r2, r13)
            goto L5f5
        L2c6:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.r(r10, r9, r2, r13)
            goto L5f5
        L2d7:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.s(r10, r9, r2, r13)
            goto L5f5
        L2e8:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.v(r10, r9, r2, r13)
            goto L5f5
        L2f9:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.E(r10, r9, r2, r13)
            goto L5f5
        L30a:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.w(r10, r9, r2, r13)
            goto L5f5
        L31b:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.t(r10, r9, r2, r13)
            goto L5f5
        L32c:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.p(r10, r9, r2, r13)
            goto L5f5
        L33d:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.B(r10, r9, r2, r14)
            goto L5f5
        L34e:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.A(r10, r9, r2, r14)
            goto L5f5
        L35f:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.z(r10, r9, r2, r14)
            goto L5f5
        L370:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.y(r10, r9, r2, r14)
            goto L5f5
        L381:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.q(r10, r9, r2, r14)
            goto L5f5
        L392:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.D(r10, r9, r2, r14)
            goto L5f5
        L3a3:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.o(r10, r9, r2)
            goto L5f5
        L3b4:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r8)
            androidx.datastore.preferences.protobuf.g0.x(r10, r9, r2, r11)
            goto L5f5
        L3c9:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.C(r10, r9, r2)
            goto L5f5
        L3da:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.n(r10, r9, r2, r14)
            goto L5f5
        L3eb:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.r(r10, r9, r2, r14)
            goto L5f5
        L3fc:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.s(r10, r9, r2, r14)
            goto L5f5
        L40d:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.v(r10, r9, r2, r14)
            goto L5f5
        L41e:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.E(r10, r9, r2, r14)
            goto L5f5
        L42f:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.w(r10, r9, r2, r14)
            goto L5f5
        L440:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.t(r10, r9, r2, r14)
            goto L5f5
        L451:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.datastore.preferences.protobuf.g0.p(r10, r9, r2, r14)
            goto L5f5
        L462:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r8)
            r3.b(r10, r9, r11)
            goto L5f5
        L479:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r14 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r14 = r9.g(r14, r1)
            long r16 = r14 << r13
            long r11 = r14 >> r12
            long r11 = r16 ^ r11
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.F(r10, r11)
            goto L5f5
        L494:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r9 = r9.f(r11, r1)
            int r11 = r9 << 1
            int r9 = r9 >> 31
            r9 = r9 ^ r11
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.D(r10, r9)
            goto L5f5
        L4ae:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r11 = r9.g(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.s(r10, r11)
            goto L5f5
        L4c3:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r9 = r9.f(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.q(r10, r9)
            goto L5f5
        L4d8:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r9 = r9.f(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.u(r10, r9)
            goto L5f5
        L4ed:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r9 = r9.f(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.D(r10, r9)
            goto L5f5
        L502:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            androidx.datastore.preferences.protobuf.h r9 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r9
            r3.a(r10, r9)
            goto L5f5
        L517:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            androidx.datastore.preferences.protobuf.f0 r11 = r0.n(r8)
            androidx.datastore.preferences.protobuf.k r12 = r3.f30725a
            androidx.datastore.preferences.protobuf.Q r9 = (androidx.datastore.preferences.protobuf.Q) r9
            r12.w(r10, r9, r11)
            goto L5f5
        L532:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r11, r1)
            Q(r10, r9, r2)
            goto L5f5
        L545:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            boolean r9 = r9.c(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.m(r10, r9)
            goto L5f5
        L55a:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r9 = r9.f(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.q(r10, r9)
            goto L5f5
        L56f:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r11 = r9.g(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.s(r10, r11)
            goto L5f5
        L584:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r9 = r9.f(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.u(r10, r9)
            goto L5f5
        L598:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r11 = r9.g(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.F(r10, r11)
            goto L5f5
        L5ac:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r11 = r9.g(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.F(r10, r11)
            goto L5f5
        L5c0:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            float r9 = r9.e(r11, r1)
            androidx.datastore.preferences.protobuf.k r11 = r3.f30725a
            r11.getClass()
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            r11.q(r10, r9)
            goto L5f5
        L5db:
            boolean r11 = r0.o(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            double r11 = r9.d(r11, r1)
            androidx.datastore.preferences.protobuf.k r9 = r3.f30725a
            r9.getClass()
            long r11 = java.lang.Double.doubleToRawLongBits(r11)
            r9.s(r10, r11)
        L5f5:
            int r8 = r8 + (-3)
            goto L74
        L5f9:
            if (r4 != 0) goto L5fc
            return
        L5fc:
            r5.j(r4)
            throw r6
        L600:
            r18.O(r19, r20)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean i(androidx.datastore.preferences.protobuf.AbstractC2849w r12, androidx.datastore.preferences.protobuf.AbstractC2849w r13) {
            r11 = this;
            int[] r0 = r11.f30626a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            r4 = 1
            if (r3 >= r1) goto L1f5
            int r5 = r11.N(r3)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r5 & r6
            long r7 = (long) r7
            int r5 = M(r5)
            switch(r5) {
                case 0: goto L1d2;
                case 1: goto L1b7;
                case 2: goto L1a2;
                case 3: goto L18d;
                case 4: goto L17a;
                case 5: goto L164;
                case 6: goto L150;
                case 7: goto L13c;
                case 8: goto L124;
                case 9: goto L10c;
                case 10: goto Lf4;
                case 11: goto Le0;
                case 12: goto Lcc;
                case 13: goto Lb8;
                case 14: goto La2;
                case 15: goto L8e;
                case 16: goto L78;
                case 17: goto L60;
                case 18: goto L50;
                case 19: goto L50;
                case 20: goto L50;
                case 21: goto L50;
                case 22: goto L50;
                case 23: goto L50;
                case 24: goto L50;
                case 25: goto L50;
                case 26: goto L50;
                case 27: goto L50;
                case 28: goto L50;
                case 29: goto L50;
                case 30: goto L50;
                case 31: goto L50;
                case 32: goto L50;
                case 33: goto L50;
                case 34: goto L50;
                case 35: goto L50;
                case 36: goto L50;
                case 37: goto L50;
                case 38: goto L50;
                case 39: goto L50;
                case 40: goto L50;
                case 41: goto L50;
                case 42: goto L50;
                case 43: goto L50;
                case 44: goto L50;
                case 45: goto L50;
                case 46: goto L50;
                case 47: goto L50;
                case 48: goto L50;
                case 49: goto L50;
                case 50: goto L40;
                case 51: goto L1b;
                case 52: goto L1b;
                case 53: goto L1b;
                case 54: goto L1b;
                case 55: goto L1b;
                case 56: goto L1b;
                case 57: goto L1b;
                case 58: goto L1b;
                case 59: goto L1b;
                case 60: goto L1b;
                case 61: goto L1b;
                case 62: goto L1b;
                case 63: goto L1b;
                case 64: goto L1b;
                case 65: goto L1b;
                case 66: goto L1b;
                case 67: goto L1b;
                case 68: goto L1b;
                default: goto L19;
            }
        L19:
            goto L1ee
        L1b:
            int r5 = r3 + 2
            r5 = r0[r5]
            r5 = r5 & r6
            long r5 = (long) r5
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r10 = r9.f(r5, r12)
            int r5 = r9.f(r5, r13)
            if (r10 != r5) goto L3d
            java.lang.Object r5 = r9.h(r7, r12)
            java.lang.Object r6 = r9.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.g0.l(r5, r6)
            if (r5 == 0) goto L3d
            goto L1ee
        L3d:
            r4 = r2
            goto L1ee
        L40:
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r4.h(r7, r12)
            java.lang.Object r4 = r4.h(r7, r13)
            boolean r4 = androidx.datastore.preferences.protobuf.g0.l(r5, r4)
            goto L1ee
        L50:
            androidx.datastore.preferences.protobuf.o0$e r4 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r5 = r4.h(r7, r12)
            java.lang.Object r4 = r4.h(r7, r13)
            boolean r4 = androidx.datastore.preferences.protobuf.g0.l(r5, r4)
            goto L1ee
        L60:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r6 = r5.h(r7, r12)
            java.lang.Object r5 = r5.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.g0.l(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L78:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L8e:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        La2:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        Lb8:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Lcc:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Le0:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Lf4:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r6 = r5.h(r7, r12)
            java.lang.Object r5 = r5.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.g0.l(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L10c:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r6 = r5.h(r7, r12)
            java.lang.Object r5 = r5.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.g0.l(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L124:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r6 = r5.h(r7, r12)
            java.lang.Object r5 = r5.h(r7, r13)
            boolean r5 = androidx.datastore.preferences.protobuf.g0.l(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L13c:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            boolean r6 = r5.c(r7, r12)
            boolean r5 = r5.c(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L150:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L164:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L17a:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r5.f(r7, r12)
            int r5 = r5.f(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L18d:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L1a2:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r9 = r5.g(r7, r12)
            long r5 = r5.g(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L1b7:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            float r6 = r5.e(r7, r12)
            int r6 = java.lang.Float.floatToIntBits(r6)
            float r5 = r5.e(r7, r13)
            int r5 = java.lang.Float.floatToIntBits(r5)
            if (r6 != r5) goto L3d
            goto L1ee
        L1d2:
            boolean r5 = r11.j(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.datastore.preferences.protobuf.o0$e r5 = androidx.datastore.preferences.protobuf.o0.f30742c
            double r9 = r5.d(r7, r12)
            long r9 = java.lang.Double.doubleToLongBits(r9)
            double r5 = r5.d(r7, r13)
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
        L1ee:
            if (r4 != 0) goto L1f1
            goto L205
        L1f1:
            int r3 = r3 + 3
            goto L5
        L1f5:
            androidx.datastore.preferences.protobuf.l0<?, ?> r0 = r11.f30637m
            androidx.datastore.preferences.protobuf.m0 r1 = r0.g(r12)
            androidx.datastore.preferences.protobuf.m0 r0 = r0.g(r13)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L206
        L205:
            return r2
        L206:
            boolean r0 = r11.f30631f
            if (r0 == 0) goto L219
            androidx.datastore.preferences.protobuf.p<?> r11 = r11.f30638n
            androidx.datastore.preferences.protobuf.s r12 = r11.c(r12)
            androidx.datastore.preferences.protobuf.s r11 = r11.c(r13)
            boolean r11 = r12.equals(r11)
            return r11
        L219:
            return r4
    }

    public final boolean j(androidx.datastore.preferences.protobuf.AbstractC2849w r1, androidx.datastore.preferences.protobuf.AbstractC2849w r2, int r3) {
            r0 = this;
            boolean r1 = r0.o(r3, r1)
            boolean r0 = r0.o(r3, r2)
            if (r1 != r0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final <UT, UB> UB k(java.lang.Object r6, int r7, UB r8, androidx.datastore.preferences.protobuf.l0<UT, UB> r9, java.lang.Object r10) {
            r5 = this;
            int[] r0 = r5.f30626a
            r0 = r0[r7]
            int r1 = r5.N(r7)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            androidx.datastore.preferences.protobuf.o0$e r3 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r6 = r3.h(r1, r6)
            if (r6 != 0) goto L16
            goto L1c
        L16:
            androidx.datastore.preferences.protobuf.y$b r1 = r5.l(r7)
            if (r1 != 0) goto L1d
        L1c:
            return r8
        L1d:
            androidx.datastore.preferences.protobuf.L r2 = r5.f30639o
            androidx.datastore.preferences.protobuf.K r6 = r2.c(r6)
            java.lang.Object r5 = r5.m(r7)
            androidx.datastore.preferences.protobuf.J$a r5 = r2.b(r5)
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L33:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L96
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r2 = r7.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            boolean r2 = r1.a()
            if (r2 != 0) goto L33
            if (r8 != 0) goto L54
            androidx.datastore.preferences.protobuf.m0 r8 = r9.f(r10)
        L54:
            java.lang.Object r2 = r7.getKey()
            java.lang.Object r3 = r7.getValue()
            int r2 = androidx.datastore.preferences.protobuf.J.a(r5, r2, r3)
            byte[] r3 = new byte[r2]
            java.util.logging.Logger r4 = androidx.datastore.preferences.protobuf.AbstractC2838k.f30715b
            androidx.datastore.preferences.protobuf.k$b r4 = new androidx.datastore.preferences.protobuf.k$b
            r4.<init>(r3, r2)
            java.lang.Object r2 = r7.getKey()     // Catch: java.io.IOException -> L8f
            java.lang.Object r7 = r7.getValue()     // Catch: java.io.IOException -> L8f
            androidx.datastore.preferences.protobuf.J.b(r4, r5, r2, r7)     // Catch: java.io.IOException -> L8f
            int r7 = r4.f30722e
            int r2 = r4.f30723f
            int r7 = r7 - r2
            if (r7 != 0) goto L87
            androidx.datastore.preferences.protobuf.h$f r7 = new androidx.datastore.preferences.protobuf.h$f
            r7.<init>(r3)
            r9.d(r8, r0, r7)
            r6.remove()
            goto L33
        L87:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Did not write as much data as expected."
            r5.<init>(r6)
            throw r5
        L8f:
            r5 = move-exception
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            r6.<init>(r5)
            throw r6
        L96:
            return r8
    }

    public final androidx.datastore.preferences.protobuf.C2851y.b l(int r4) {
            r3 = this;
            r0 = 3
            r1 = 2
            r2 = 1
            int r4 = J3.J.b(r4, r0, r1, r2)
            java.lang.Object[] r3 = r3.f30627b
            r3 = r3[r4]
            androidx.datastore.preferences.protobuf.y$b r3 = (androidx.datastore.preferences.protobuf.C2851y.b) r3
            return r3
    }

    public final java.lang.Object m(int r1) {
            r0 = this;
            int r1 = r1 / 3
            int r1 = r1 * 2
            java.lang.Object[] r0 = r0.f30627b
            r0 = r0[r1]
            return r0
    }

    public final androidx.datastore.preferences.protobuf.f0 n(int r3) {
            r2 = this;
            int r3 = r3 / 3
            int r3 = r3 * 2
            java.lang.Object[] r2 = r2.f30627b
            r0 = r2[r3]
            androidx.datastore.preferences.protobuf.f0 r0 = (androidx.datastore.preferences.protobuf.f0) r0
            if (r0 == 0) goto Ld
            return r0
        Ld:
            androidx.datastore.preferences.protobuf.c0 r0 = androidx.datastore.preferences.protobuf.c0.f30647c
            int r1 = r3 + 1
            r1 = r2[r1]
            java.lang.Class r1 = (java.lang.Class) r1
            androidx.datastore.preferences.protobuf.f0 r0 = r0.a(r1)
            r2[r3] = r0
            return r0
    }

    public final boolean o(int r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r7 + 2
            int[] r1 = r6.f30626a
            r0 = r1[r0]
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0 & r1
            long r2 = (long) r2
            r4 = 1048575(0xfffff, double:5.18065E-318)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L106
            int r6 = r6.N(r7)
            r7 = r6 & r1
            long r0 = (long) r7
            int r6 = M(r6)
            r2 = 0
            switch(r6) {
                case 0: goto Lf7;
                case 1: goto Lea;
                case 2: goto Ldf;
                case 3: goto Ld4;
                case 4: goto Lcb;
                case 5: goto Lc0;
                case 6: goto Lb7;
                case 7: goto Lb0;
                case 8: goto L8c;
                case 9: goto L82;
                case 10: goto L74;
                case 11: goto L6a;
                case 12: goto L60;
                case 13: goto L56;
                case 14: goto L4a;
                case 15: goto L40;
                case 16: goto L34;
                case 17: goto L2a;
                default: goto L24;
            }
        L24:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        L2a:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r6 = r6.h(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L34:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r6 = r6.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        L40:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r6.f(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L4a:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r6 = r6.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        L56:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r6.f(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L60:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r6.f(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L6a:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r6.f(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L74:
            androidx.datastore.preferences.protobuf.h$f r6 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
            androidx.datastore.preferences.protobuf.o0$e r7 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r7 = r7.h(r0, r8)
            boolean r6 = r6.equals(r7)
            r6 = r6 ^ r5
            return r6
        L82:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r6 = r6.h(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L8c:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r6 = r6.h(r0, r8)
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto L9e
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r5
            return r6
        L9e:
            boolean r7 = r6 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            if (r7 == 0) goto Laa
            androidx.datastore.preferences.protobuf.h$f r7 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
            boolean r6 = r7.equals(r6)
            r6 = r6 ^ r5
            return r6
        Laa:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        Lb0:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            boolean r6 = r6.c(r0, r8)
            return r6
        Lb7:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r6.f(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        Lc0:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r6 = r6.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        Lcb:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r6 = r6.f(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        Ld4:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r6 = r6.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        Ldf:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            long r6 = r6.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        Lea:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            float r6 = r6.e(r0, r8)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            if (r6 == 0) goto L114
            goto L113
        Lf7:
            androidx.datastore.preferences.protobuf.o0$e r6 = androidx.datastore.preferences.protobuf.o0.f30742c
            double r6 = r6.d(r0, r8)
            long r6 = java.lang.Double.doubleToRawLongBits(r6)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        L106:
            int r6 = r0 >>> 20
            int r6 = r5 << r6
            androidx.datastore.preferences.protobuf.o0$e r7 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r7 = r7.f(r2, r8)
            r6 = r6 & r7
            if (r6 == 0) goto L114
        L113:
            return r5
        L114:
            r6 = 0
            return r6
    }

    public final boolean p(T r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            if (r4 != r0) goto La
            boolean r1 = r1.o(r3, r2)
            return r1
        La:
            r1 = r5 & r6
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public final boolean r(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f30626a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            androidx.datastore.preferences.protobuf.o0$e r2 = androidx.datastore.preferences.protobuf.o0.f30742c
            int r2 = r2.f(r0, r5)
            if (r2 != r3) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final void s(androidx.datastore.preferences.protobuf.l0 r19, androidx.datastore.preferences.protobuf.AbstractC2843p r20, java.lang.Object r21, androidx.datastore.preferences.protobuf.C2837j r22, androidx.datastore.preferences.protobuf.C2842o r23) throws java.io.IOException {
            r18 = this;
            r1 = r18
            r0 = r20
            r4 = r22
            r5 = r23
            int[] r8 = r1.f30633h
            int r9 = r1.f30635j
            int r10 = r1.f30634i
            r11 = 0
            r12 = r11
        L10:
            int r2 = r4.a()     // Catch: java.lang.Throwable -> L7d4
            int r3 = r1.C(r2)     // Catch: java.lang.Throwable -> L7d4
            r13 = 0
            if (r3 >= 0) goto L95
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r3) goto L3f
            r4 = r12
        L21:
            if (r10 >= r9) goto L34
            r3 = r8[r10]
            r6 = r21
            r5 = r19
            r2 = r21
            java.lang.Object r4 = r1.k(r2, r3, r4, r5, r6)
            r3 = r2
            r6 = r5
            int r10 = r10 + 1
            goto L21
        L34:
            r6 = r19
            r3 = r21
            if (r4 == 0) goto L7ca
            r6.n(r3, r4)
            goto L7ca
        L3f:
            r6 = r19
            r3 = r21
            boolean r7 = r1.f30631f     // Catch: java.lang.Throwable -> L92
            if (r7 != 0) goto L49
            r2 = r11
            goto L4f
        L49:
            androidx.datastore.preferences.protobuf.w r7 = r1.f30630e     // Catch: java.lang.Throwable -> L92
            androidx.datastore.preferences.protobuf.w$e r2 = r0.b(r5, r7, r2)     // Catch: java.lang.Throwable -> L92
        L4f:
            if (r2 != 0) goto L88
            r6.getClass()     // Catch: java.lang.Throwable -> L92
            if (r12 != 0) goto L61
            androidx.datastore.preferences.protobuf.m0 r12 = r6.f(r3)     // Catch: java.lang.Throwable -> L5b
            goto L61
        L5b:
            r0 = move-exception
            r2 = r3
            r5 = r6
        L5e:
            r13 = r10
            goto L7db
        L61:
            boolean r2 = r6.l(r13, r4, r12)     // Catch: java.lang.Throwable -> L92
            if (r2 == 0) goto L68
            goto L10
        L68:
            r4 = r12
        L69:
            if (r10 >= r9) goto L7d
            r3 = r8[r10]
            r6 = r21
            r5 = r19
            r2 = r21
            java.lang.Object r4 = r1.k(r2, r3, r4, r5, r6)
            r7 = r2
            r6 = r5
            int r10 = r10 + 1
            r3 = r7
            goto L69
        L7d:
            r7 = r3
            if (r4 == 0) goto L7ca
            r6.n(r7, r4)
            goto L7ca
        L85:
            r5 = r6
            r2 = r7
            goto L5e
        L88:
            r7 = r3
            r20.d(r21)     // Catch: java.lang.Throwable -> L90
            r0.g(r2)     // Catch: java.lang.Throwable -> L90
            throw r11     // Catch: java.lang.Throwable -> L90
        L90:
            r0 = move-exception
            goto L85
        L92:
            r0 = move-exception
            r7 = r3
            goto L85
        L95:
            r6 = r19
            r7 = r21
            int r14 = r1.N(r3)     // Catch: java.lang.Throwable -> L90
            int r15 = M(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lb0 java.lang.Throwable -> L79b
            androidx.datastore.preferences.protobuf.i r11 = r4.f30710a
            androidx.datastore.preferences.protobuf.E r13 = r1.l
            switch(r15) {
                case 0: goto L778;
                case 1: goto L759;
                case 2: goto L73c;
                case 3: goto L71f;
                case 4: goto L702;
                case 5: goto L6e5;
                case 6: goto L6c8;
                case 7: goto L6a9;
                case 8: goto L699;
                case 9: goto L67d;
                case 10: goto L665;
                case 11: goto L649;
                case 12: goto L617;
                case 13: goto L5fb;
                case 14: goto L5df;
                case 15: goto L5c2;
                case 16: goto L59f;
                case 17: goto L583;
                case 18: goto L56f;
                case 19: goto L55b;
                case 20: goto L547;
                case 21: goto L533;
                case 22: goto L520;
                case 23: goto L50d;
                case 24: goto L4fa;
                case 25: goto L4e4;
                case 26: goto L4d9;
                case 27: goto L4a8;
                case 28: goto L496;
                case 29: goto L482;
                case 30: goto L458;
                case 31: goto L447;
                case 32: goto L436;
                case 33: goto L425;
                case 34: goto L414;
                case 35: goto L403;
                case 36: goto L3f3;
                case 37: goto L3e3;
                case 38: goto L3d3;
                case 39: goto L3c3;
                case 40: goto L3b3;
                case 41: goto L3a3;
                case 42: goto L393;
                case 43: goto L37b;
                case 44: goto L330;
                case 45: goto L320;
                case 46: goto L310;
                case 47: goto L300;
                case 48: goto L2e8;
                case 49: goto L2bc;
                case 50: goto L29b;
                case 51: goto L282;
                case 52: goto L269;
                case 53: goto L250;
                case 54: goto L237;
                case 55: goto L21e;
                case 56: goto L205;
                case 57: goto L1ec;
                case 58: goto L1d4;
                case 59: goto L1cc;
                case 60: goto L1b6;
                case 61: goto L1a6;
                case 62: goto L18e;
                case 63: goto L162;
                case 64: goto L14a;
                case 65: goto L132;
                case 66: goto L11a;
                case 67: goto L102;
                case 68: goto Le7;
                default: goto La8;
            }
        La8:
            if (r12 != 0) goto Lae
            androidx.datastore.preferences.protobuf.m0 r12 = r6.f(r7)     // Catch: java.lang.Throwable -> L90 androidx.datastore.preferences.protobuf.C2852z.a -> Lb0
        Lae:
            r2 = 0
            goto Lb7
        Lb0:
            r14 = r1
            r15 = r6
        Lb2:
            r2 = r7
        Lb3:
            r13 = r10
            r10 = r4
            goto L7a0
        Lb7:
            boolean r2 = r6.l(r2, r4, r12)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lb0 java.lang.Throwable -> Ldf
            if (r2 != 0) goto Ld8
            r4 = r12
        Lbe:
            if (r10 >= r9) goto Ld0
            r3 = r8[r10]
            r6 = r21
            r5 = r19
            r2 = r7
            java.lang.Object r4 = r1.k(r2, r3, r4, r5, r6)
            r15 = r5
            int r10 = r10 + 1
            r6 = r15
            goto Lbe
        Ld0:
            r15 = r6
            if (r4 == 0) goto L7ca
            r15.n(r7, r4)
            goto L7ca
        Ld8:
            r14 = r1
            r15 = r6
        Lda:
            r2 = r7
            r13 = r10
            r10 = r4
            goto L799
        Ldf:
            r0 = move-exception
            goto L79d
        Le2:
            r2 = r7
        Le3:
            r13 = r10
        Le4:
            r5 = r15
            goto L7db
        Le7:
            r15 = r6
            java.lang.Object r6 = r1.x(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.Q r6 = (androidx.datastore.preferences.protobuf.Q) r6     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.f0 r11 = r1.n(r3)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r13 = 3
            r4.w(r13)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r4.b(r6, r11, r5)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.L(r7, r2, r3, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        Lfe:
            r14 = r1
            goto Lb2
        L100:
            r0 = move-exception
            goto Le2
        L102:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 0
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            long r16 = r11.r()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Long r6 = java.lang.Long.valueOf(r16)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L11a:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 0
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            int r6 = r11.q()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L132:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 1
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            long r16 = r11.p()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Long r6 = java.lang.Long.valueOf(r16)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L14a:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 5
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            int r6 = r11.o()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L162:
            r15 = r6
            r6 = 0
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            int r6 = r11.i()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.y$b r11 = r1.l(r3)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            if (r11 == 0) goto L17f
            boolean r11 = r11.a()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            if (r11 == 0) goto L178
            goto L17f
        L178:
            java.lang.Object r12 = androidx.datastore.preferences.protobuf.g0.m(r7, r2, r6, r12, r15)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
        L17c:
            r14 = r1
            goto Lda
        L17f:
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L18e:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 0
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            int r6 = r11.v()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L1a6:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.h r6 = r4.e()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L1b6:
            r15 = r6
            java.lang.Object r6 = r1.x(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.Q r6 = (androidx.datastore.preferences.protobuf.Q) r6     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.f0 r11 = r1.n(r3)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r13 = 2
            r4.w(r13)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r4.c(r6, r11, r5)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.L(r7, r2, r3, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L1cc:
            r15 = r6
            r1.F(r14, r4, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L1d4:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 0
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            boolean r6 = r11.f()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L1ec:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 5
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            int r6 = r11.j()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L205:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 1
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            long r16 = r11.k()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Long r6 = java.lang.Long.valueOf(r16)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L21e:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 0
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            int r6 = r11.m()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L237:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 0
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            long r16 = r11.w()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Long r6 = java.lang.Long.valueOf(r16)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L250:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 0
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            long r16 = r11.n()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Long r6 = java.lang.Long.valueOf(r16)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L269:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 5
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            float r6 = r11.l()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Float r6 = java.lang.Float.valueOf(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L282:
            r15 = r6
            long r13 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r6 = 1
            r4.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            double r16 = r11.h()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            java.lang.Double r6 = java.lang.Double.valueOf(r16)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            androidx.datastore.preferences.protobuf.o0.o(r13, r7, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            r1.J(r2, r3, r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> Lfe java.lang.Throwable -> L100
            goto L17c
        L29b:
            r15 = r6
            java.lang.Object r4 = r1.m(r3)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2b2 java.lang.Throwable -> L2ba
            r6 = r22
            r2 = r7
            r1.t(r2, r3, r4, r5, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2b2 java.lang.Throwable -> L2ba
            r2 = r21
            r14 = r1
            r13 = r10
            r10 = r22
            goto L799
        L2ae:
            r2 = r21
            goto Le3
        L2b2:
            r2 = r21
            r14 = r1
            r13 = r10
        L2b6:
            r10 = r22
            goto L7a0
        L2ba:
            r0 = move-exception
            goto L2ae
        L2bc:
            r7 = r3
            r15 = r6
            long r3 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2b2 java.lang.Throwable -> L2e3
            androidx.datastore.preferences.protobuf.f0 r6 = r1.n(r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2b2 java.lang.Throwable -> L2e3
            r2 = r21
            r5 = r22
            r7 = r23
            r1.D(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L2d8 androidx.datastore.preferences.protobuf.C2852z.a -> L2de
            r11 = r1
            r1 = r2
            r3 = r5
        L2d2:
            r2 = r1
            r13 = r10
            r14 = r11
            r10 = r3
            goto L799
        L2d8:
            r0 = move-exception
            r11 = r1
            r1 = r2
        L2db:
            r2 = r1
            goto Le3
        L2de:
            r14 = r1
            r13 = r10
            r10 = r5
            goto L7a0
        L2e3:
            r0 = move-exception
            r11 = r1
            r1 = r21
            goto L2db
        L2e8:
            r11 = r1
            r3 = r4
            r15 = r6
            r1 = r7
            long r4 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r4, r1)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            r3.r(r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            goto L2d2
        L2f8:
            r2 = r1
            r13 = r10
            r14 = r11
            r10 = r3
            goto L7a0
        L2fe:
            r0 = move-exception
            goto L2db
        L300:
            r11 = r1
            r3 = r4
            r15 = r6
            r1 = r7
            long r4 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r4, r1)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            r3.q(r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            goto L2d2
        L310:
            r11 = r1
            r3 = r4
            r15 = r6
            r1 = r7
            long r4 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r4, r1)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            r3.p(r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            goto L2d2
        L320:
            r11 = r1
            r3 = r4
            r15 = r6
            r1 = r7
            long r4 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r4, r1)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            r3.o(r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2f8 java.lang.Throwable -> L2fe
            goto L2d2
        L330:
            r11 = r1
            r15 = r6
            r1 = r7
            r7 = r3
            r3 = r4
            long r4 = z(r14)     // Catch: java.lang.Throwable -> L367 androidx.datastore.preferences.protobuf.C2852z.a -> L376
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r1)     // Catch: java.lang.Throwable -> L367 androidx.datastore.preferences.protobuf.C2852z.a -> L376
            r3.h(r4)     // Catch: java.lang.Throwable -> L373 androidx.datastore.preferences.protobuf.C2852z.a -> L376
            r3 = r4
            androidx.datastore.preferences.protobuf.y$b r4 = r11.l(r7)     // Catch: java.lang.Throwable -> L367 androidx.datastore.preferences.protobuf.C2852z.a -> L36b
            r5 = r12
            r6 = r15
            r12 = r22
            java.lang.Object r2 = androidx.datastore.preferences.protobuf.g0.j(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r15 = r19
        L34f:
            r13 = r10
            r14 = r11
            r10 = r12
            r12 = r2
            r2 = r1
            goto L799
        L356:
            r0 = move-exception
        L357:
            r2 = r1
            r12 = r5
        L359:
            r13 = r10
            r5 = r19
            goto L7db
        L35e:
            r15 = r19
        L360:
            r2 = r1
            r13 = r10
            r14 = r11
            r10 = r12
            r12 = r5
            goto L7a0
        L367:
            r0 = move-exception
            r5 = r12
            r2 = r1
            goto L359
        L36b:
            r5 = r12
            r15 = r19
            r2 = r1
            r13 = r10
            r14 = r11
            goto L2b6
        L373:
            r0 = move-exception
            r5 = r12
            goto L357
        L376:
            r5 = r12
            r15 = r19
            goto L2f8
        L37b:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.t(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
        L38a:
            r15 = r19
        L38c:
            r2 = r1
            r13 = r10
            r14 = r11
            r10 = r12
            r12 = r5
            goto L799
        L393:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.d(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L3a3:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.j(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L3b3:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.k(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L3c3:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.m(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L3d3:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.u(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L3e3:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.n(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L3f3:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.l(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L403:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.g(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L414:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.r(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L425:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.q(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L436:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.p(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L447:
            r11 = r1
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            r12.o(r2)     // Catch: java.lang.Throwable -> L356 androidx.datastore.preferences.protobuf.C2852z.a -> L35e
            goto L38a
        L458:
            r11 = r1
            r1 = r7
            r5 = r12
            r7 = r3
            r12 = r4
            long r3 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L35e java.lang.Throwable -> L47e
            androidx.datastore.preferences.protobuf.y$c r3 = r13.a(r3, r1)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L35e java.lang.Throwable -> L47e
            r12.h(r3)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L35e java.lang.Throwable -> L47e
            androidx.datastore.preferences.protobuf.y$b r4 = r11.l(r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L35e java.lang.Throwable -> L47e
            r6 = r19
            java.lang.Object r2 = androidx.datastore.preferences.protobuf.g0.j(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L475 androidx.datastore.preferences.protobuf.C2852z.a -> L47b
            r15 = r6
            goto L34f
        L475:
            r0 = move-exception
            r15 = r6
        L477:
            r2 = r1
            r12 = r5
            goto Le3
        L47b:
            r15 = r6
            goto L360
        L47e:
            r0 = move-exception
            r15 = r19
            goto L477
        L482:
            r11 = r1
            r15 = r6
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L360 java.lang.Throwable -> L494
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L360 java.lang.Throwable -> L494
            r12.t(r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L360 java.lang.Throwable -> L494
            goto L38c
        L494:
            r0 = move-exception
            goto L477
        L496:
            r11 = r1
            r15 = r6
            r1 = r7
            r5 = r12
            r12 = r4
            long r2 = z(r14)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L360 java.lang.Throwable -> L494
            androidx.datastore.preferences.protobuf.y$c r2 = r13.a(r2, r1)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L360 java.lang.Throwable -> L494
            r12.f(r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L360 java.lang.Throwable -> L494
            goto L38c
        L4a8:
            r11 = r1
            r15 = r6
            r1 = r7
            r2 = r12
            r7 = r3
            r12 = r4
            androidx.datastore.preferences.protobuf.f0 r5 = r11.n(r7)     // Catch: java.lang.Throwable -> L4c9 androidx.datastore.preferences.protobuf.C2852z.a -> L4ce
            r6 = r23
            r3 = r14
            r12 = r2
            r2 = r1
            r1 = r11
            r1.E(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4c1 androidx.datastore.preferences.protobuf.C2852z.a -> L4c5
            r14 = r1
            r1 = r4
            r3 = r6
        L4be:
            r13 = r10
            goto L63b
        L4c1:
            r0 = move-exception
            r14 = r1
            goto Le3
        L4c5:
            r14 = r1
            r3 = r6
            goto Lb3
        L4c9:
            r0 = move-exception
            r12 = r2
            r14 = r11
            goto L2db
        L4ce:
            r3 = r2
            r2 = r1
            r1 = r12
            r12 = r3
            r3 = r23
            r14 = r11
        L4d5:
            r13 = r10
        L4d6:
            r10 = r1
            goto L7a0
        L4d9:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            r14.G(r4, r1, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L4e4:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.d(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L4f7:
            r0 = move-exception
            goto Le3
        L4fa:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.j(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L50d:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.k(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L520:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.m(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L533:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.u(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L547:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.n(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L55b:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.l(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L56f:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r3 = r5
            r15 = r6
            r2 = r7
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.y$c r4 = r13.a(r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.g(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L583:
            r14 = r1
            r1 = r4
            r15 = r6
            r2 = r7
            r7 = r3
            r3 = r5
            java.lang.Object r4 = r14.w(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.Q r4 = (androidx.datastore.preferences.protobuf.Q) r4     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            androidx.datastore.preferences.protobuf.f0 r5 = r14.n(r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r13 = 3
            r1.w(r13)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r1.b(r4, r5, r3)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r14.K(r2, r7, r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            goto L4be
        L59f:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L4f7
            r6 = 0
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d5 java.lang.Throwable -> L5bf
            r13 = r10
            long r10 = r11.r()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.n(r2, r4, r10)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L5bc:
            r0 = move-exception
            goto Le4
        L5bf:
            r0 = move-exception
            goto Le3
        L5c2:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 0
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            int r6 = r11.q()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.m(r6, r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L5df:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 1
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            long r10 = r11.p()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.n(r2, r4, r10)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L5fb:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 5
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            int r6 = r11.o()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.m(r6, r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L617:
            r13 = r14
            r14 = r1
            r1 = r4
            r4 = r13
            r13 = r5
            r5 = r2
            r2 = r7
            r7 = r3
            r3 = r13
            r15 = r6
            r13 = r10
            r6 = 0
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            int r6 = r11.i()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.y$b r10 = r14.l(r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            if (r10 == 0) goto L63e
            boolean r10 = r10.a()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            if (r10 == 0) goto L637
            goto L63e
        L637:
            java.lang.Object r12 = androidx.datastore.preferences.protobuf.g0.m(r2, r5, r6, r12, r15)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
        L63b:
            r10 = r1
            goto L799
        L63e:
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.m(r6, r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L649:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 0
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            int r6 = r11.v()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.m(r6, r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L665:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.h r6 = r1.e()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.o(r4, r2, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L67d:
            r14 = r1
            r1 = r4
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            java.lang.Object r4 = r14.w(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.Q r4 = (androidx.datastore.preferences.protobuf.Q) r4     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.f0 r5 = r14.n(r7)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 2
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r1.c(r4, r5, r3)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.K(r2, r7, r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L699:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            r14.F(r4, r1, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L6a9:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 0
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            boolean r6 = r11.f()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0$e r10 = androidx.datastore.preferences.protobuf.o0.f30742c     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r10.j(r6, r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L6c8:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 5
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            int r6 = r11.j()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.m(r6, r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L6e5:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 1
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            long r10 = r11.k()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.n(r2, r4, r10)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L702:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 0
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            int r6 = r11.m()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.m(r6, r4, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L71f:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 0
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            long r10 = r11.w()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.n(r2, r4, r10)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L73c:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 0
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            long r10 = r11.n()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0.n(r2, r4, r10)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L759:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 5
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            float r6 = r11.l()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0$e r10 = androidx.datastore.preferences.protobuf.o0.f30742c     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r10.m(r2, r4, r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r14.I(r7, r2)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            goto L63b
        L778:
            r2 = r14
            r14 = r1
            r1 = r4
            r4 = r2
            r15 = r6
            r2 = r7
            r13 = r10
            r7 = r3
            r3 = r5
            long r4 = z(r4)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            r6 = 1
            r1.w(r6)     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            double r10 = r11.h()     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L4d6 java.lang.Throwable -> L5bc
            androidx.datastore.preferences.protobuf.o0$e r1 = androidx.datastore.preferences.protobuf.o0.f30742c     // Catch: androidx.datastore.preferences.protobuf.C2852z.a -> L2b6 java.lang.Throwable -> L5bc
            r3 = r4
            r5 = r10
            r10 = r22
            r1.l(r2, r3, r5)     // Catch: java.lang.Throwable -> L5bc androidx.datastore.preferences.protobuf.C2852z.a -> L7a0
            r14.I(r7, r2)     // Catch: java.lang.Throwable -> L5bc androidx.datastore.preferences.protobuf.C2852z.a -> L7a0
        L799:
            r5 = r15
            goto L7cb
        L79b:
            r0 = move-exception
            r14 = r1
        L79d:
            r15 = r6
            goto Le2
        L7a0:
            r15.getClass()     // Catch: java.lang.Throwable -> L5bc
            if (r12 != 0) goto L7aa
            androidx.datastore.preferences.protobuf.m0 r1 = r15.f(r2)     // Catch: java.lang.Throwable -> L5bc
            r12 = r1
        L7aa:
            r6 = 0
            boolean r1 = r15.l(r6, r10, r12)     // Catch: java.lang.Throwable -> L5bc
            if (r1 != 0) goto L799
            r4 = r12
            r10 = r13
        L7b3:
            if (r10 >= r9) goto L7c4
            r3 = r8[r10]
            r6 = r21
            r1 = r14
            r5 = r15
            java.lang.Object r4 = r1.k(r2, r3, r4, r5, r6)
            int r10 = r10 + 1
            r14 = r18
            goto L7b3
        L7c4:
            r5 = r15
            if (r4 == 0) goto L7ca
            r5.n(r2, r4)
        L7ca:
            return
        L7cb:
            r1 = r18
            r5 = r23
            r4 = r10
            r10 = r13
            r11 = 0
            goto L10
        L7d4:
            r0 = move-exception
            r5 = r19
            r2 = r21
            goto L5e
        L7db:
            r4 = r12
            r10 = r13
        L7dd:
            if (r10 >= r9) goto L7ec
            r3 = r8[r10]
            r6 = r21
            r1 = r18
            java.lang.Object r4 = r1.k(r2, r3, r4, r5, r6)
            int r10 = r10 + 1
            goto L7dd
        L7ec:
            if (r4 == 0) goto L7f1
            r5.n(r2, r4)
        L7f1:
            throw r0
    }

    public final void t(java.lang.Object r8, int r9, java.lang.Object r10, androidx.datastore.preferences.protobuf.C2842o r11, androidx.datastore.preferences.protobuf.C2837j r12) throws java.io.IOException {
            r7 = this;
            int r9 = r7.N(r9)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r9 & r0
            long r0 = (long) r9
            androidx.datastore.preferences.protobuf.o0$e r9 = androidx.datastore.preferences.protobuf.o0.f30742c
            java.lang.Object r9 = r9.h(r0, r8)
            androidx.datastore.preferences.protobuf.L r7 = r7.f30639o
            if (r9 != 0) goto L1b
            androidx.datastore.preferences.protobuf.K r9 = r7.h()
            androidx.datastore.preferences.protobuf.o0.o(r0, r8, r9)
            goto L2c
        L1b:
            boolean r2 = r7.g(r9)
            if (r2 == 0) goto L2c
            androidx.datastore.preferences.protobuf.K r2 = r7.h()
            r7.a(r2, r9)
            androidx.datastore.preferences.protobuf.o0.o(r0, r8, r2)
            r9 = r2
        L2c:
            androidx.datastore.preferences.protobuf.K r8 = r7.c(r9)
            androidx.datastore.preferences.protobuf.J$a r7 = r7.b(r10)
            r9 = 2
            r12.w(r9)
            androidx.datastore.preferences.protobuf.i r10 = r12.f30710a
            int r0 = r10.v()
            int r0 = r10.e(r0)
            r7.getClass()
            java.lang.String r1 = ""
            N2.g r2 = r7.f30618c
            r3 = r2
        L4a:
            int r4 = r12.a()     // Catch: java.lang.Throwable -> L6e
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L90
            boolean r5 = r10.c()     // Catch: java.lang.Throwable -> L6e
            if (r5 == 0) goto L5a
            goto L90
        L5a:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L7b
            if (r4 == r9) goto L70
            boolean r4 = r12.x()     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
            if (r4 == 0) goto L68
            goto L4a
        L68:
            androidx.datastore.preferences.protobuf.z r4 = new androidx.datastore.preferences.protobuf.z     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
            throw r4     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
        L6e:
            r7 = move-exception
            goto L97
        L70:
            androidx.datastore.preferences.protobuf.q0 r4 = r7.f30617b     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
            java.lang.Class r5 = r2.getClass()     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
            java.lang.Object r3 = r12.i(r4, r5, r11)     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
            goto L4a
        L7b:
            androidx.datastore.preferences.protobuf.q0 r4 = r7.f30616a     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
            r5 = 0
            java.lang.Object r1 = r12.i(r4, r5, r5)     // Catch: java.lang.Throwable -> L6e androidx.datastore.preferences.protobuf.C2852z.a -> L83
            goto L4a
        L83:
            boolean r4 = r12.x()     // Catch: java.lang.Throwable -> L6e
            if (r4 == 0) goto L8a
            goto L4a
        L8a:
            androidx.datastore.preferences.protobuf.z r7 = new androidx.datastore.preferences.protobuf.z     // Catch: java.lang.Throwable -> L6e
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L6e
            throw r7     // Catch: java.lang.Throwable -> L6e
        L90:
            r8.put(r1, r3)     // Catch: java.lang.Throwable -> L6e
            r10.d(r0)
            return
        L97:
            r10.d(r0)
            throw r7
    }

    public final void u(java.lang.Object r6, int r7, java.lang.Object r8) {
            r5 = this;
            boolean r0 = r5.o(r7, r8)
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r5.N(r7)
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r1
            long r0 = (long) r0
            sun.misc.Unsafe r2 = androidx.datastore.preferences.protobuf.U.f30625q
            java.lang.Object r3 = r2.getObject(r8, r0)
            if (r3 == 0) goto L53
            androidx.datastore.preferences.protobuf.f0 r8 = r5.n(r7)
            boolean r4 = r5.o(r7, r6)
            if (r4 != 0) goto L3a
            boolean r4 = q(r3)
            if (r4 != 0) goto L2c
            r2.putObject(r6, r0, r3)
            goto L36
        L2c:
            java.lang.Object r4 = r8.d()
            r8.a(r4, r3)
            r2.putObject(r6, r0, r4)
        L36:
            r5.I(r7, r6)
            return
        L3a:
            java.lang.Object r5 = r2.getObject(r6, r0)
            boolean r7 = q(r5)
            if (r7 != 0) goto L4f
            java.lang.Object r7 = r8.d()
            r8.a(r7, r5)
            r2.putObject(r6, r0, r7)
            r5 = r7
        L4f:
            r8.a(r5, r3)
            return
        L53:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Source subfield "
            r0.<init>(r1)
            int[] r5 = r5.f30626a
            r5 = r5[r7]
            r0.append(r5)
            java.lang.String r5 = " is present but null: "
            r0.append(r5)
            r0.append(r8)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
    }

    public final void v(java.lang.Object r7, int r8, java.lang.Object r9) {
            r6 = this;
            int[] r0 = r6.f30626a
            r1 = r0[r8]
            boolean r2 = r6.r(r1, r8, r9)
            if (r2 != 0) goto Lb
            return
        Lb:
            int r2 = r6.N(r8)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r3
            long r2 = (long) r2
            sun.misc.Unsafe r4 = androidx.datastore.preferences.protobuf.U.f30625q
            java.lang.Object r5 = r4.getObject(r9, r2)
            if (r5 == 0) goto L57
            androidx.datastore.preferences.protobuf.f0 r9 = r6.n(r8)
            boolean r0 = r6.r(r1, r8, r7)
            if (r0 != 0) goto L3e
            boolean r0 = q(r5)
            if (r0 != 0) goto L30
            r4.putObject(r7, r2, r5)
            goto L3a
        L30:
            java.lang.Object r0 = r9.d()
            r9.a(r0, r5)
            r4.putObject(r7, r2, r0)
        L3a:
            r6.J(r1, r8, r7)
            return
        L3e:
            java.lang.Object r6 = r4.getObject(r7, r2)
            boolean r8 = q(r6)
            if (r8 != 0) goto L53
            java.lang.Object r8 = r9.d()
            r9.a(r8, r6)
            r4.putObject(r7, r2, r8)
            r6 = r8
        L53:
            r9.a(r6, r5)
            return
        L57:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "Source subfield "
            r7.<init>(r1)
            r8 = r0[r8]
            r7.append(r8)
            java.lang.String r8 = " is present but null: "
            r7.append(r8)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public final java.lang.Object w(int r4, java.lang.Object r5) {
            r3 = this;
            androidx.datastore.preferences.protobuf.f0 r0 = r3.n(r4)
            int r1 = r3.N(r4)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            boolean r3 = r3.o(r4, r5)
            if (r3 != 0) goto L18
            java.lang.Object r3 = r0.d()
            return r3
        L18:
            sun.misc.Unsafe r3 = androidx.datastore.preferences.protobuf.U.f30625q
            java.lang.Object r3 = r3.getObject(r5, r1)
            boolean r4 = q(r3)
            if (r4 == 0) goto L25
            return r3
        L25:
            java.lang.Object r4 = r0.d()
            if (r3 == 0) goto L2e
            r0.a(r4, r3)
        L2e:
            return r4
    }

    public final java.lang.Object x(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            androidx.datastore.preferences.protobuf.f0 r0 = r3.n(r5)
            boolean r4 = r3.r(r4, r5, r6)
            if (r4 != 0) goto Lf
            java.lang.Object r3 = r0.d()
            return r3
        Lf:
            sun.misc.Unsafe r4 = androidx.datastore.preferences.protobuf.U.f30625q
            int r3 = r3.N(r5)
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r5
            long r1 = (long) r3
            java.lang.Object r3 = r4.getObject(r6, r1)
            boolean r4 = q(r3)
            if (r4 == 0) goto L25
            return r3
        L25:
            java.lang.Object r4 = r0.d()
            if (r3 == 0) goto L2e
            r0.a(r4, r3)
        L2e:
            return r4
    }
}
