package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> implements androidx.glance.appwidget.protobuf.g0<T> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f31240p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final sun.misc.Unsafe f31241q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f31242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f31243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.S f31246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f31249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f31250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f31251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.X f31252k;
    public final androidx.glance.appwidget.protobuf.F l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.m0<?, ?> f31253m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.AbstractC2894q<?> f31254n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.glance.appwidget.protobuf.M f31255o;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            androidx.glance.appwidget.protobuf.V.f31240p = r0
            sun.misc.Unsafe r0 = androidx.glance.appwidget.protobuf.p0.j()
            androidx.glance.appwidget.protobuf.V.f31241q = r0
            return
    }

    public V(int[] r1, java.lang.Object[] r2, int r3, int r4, androidx.glance.appwidget.protobuf.S r5, int[] r6, int r7, int r8, androidx.glance.appwidget.protobuf.X r9, androidx.glance.appwidget.protobuf.F r10, androidx.glance.appwidget.protobuf.m0 r11, androidx.glance.appwidget.protobuf.AbstractC2894q r12, androidx.glance.appwidget.protobuf.M r13) {
            r0 = this;
            r0.<init>()
            r0.f31242a = r1
            r0.f31243b = r2
            r0.f31244c = r3
            r0.f31245d = r4
            boolean r1 = r5 instanceof androidx.glance.appwidget.protobuf.AbstractC2900x
            r0.f31248g = r1
            if (r12 == 0) goto L19
            boolean r1 = r12.e(r5)
            if (r1 == 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            r0.f31247f = r1
            r0.f31249h = r6
            r0.f31250i = r7
            r0.f31251j = r8
            r0.f31252k = r9
            r0.l = r10
            r0.f31253m = r11
            r0.f31254n = r12
            r0.f31246e = r5
            r0.f31255o = r13
            return
    }

    public static <T> androidx.glance.appwidget.protobuf.V<T> B(androidx.glance.appwidget.protobuf.f0 r35, androidx.glance.appwidget.protobuf.X r36, androidx.glance.appwidget.protobuf.F r37, androidx.glance.appwidget.protobuf.m0<?, ?> r38, androidx.glance.appwidget.protobuf.AbstractC2894q<?> r39, androidx.glance.appwidget.protobuf.M r40) {
            r0 = r35
            java.lang.String r1 = r0.f31279b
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
            int[] r7 = androidx.glance.appwidget.protobuf.V.f31240p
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
            sun.misc.Unsafe r14 = androidx.glance.appwidget.protobuf.V.f31241q
            androidx.glance.appwidget.protobuf.S r3 = r0.f31278a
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
            java.lang.Object[] r7 = r0.f31280c
            r32 = r7
            r7 = 51
            if (r4 < r7) goto L2ad
            int r7 = r6 + 1
            char r6 = r1.charAt(r6)
            r28 = r7
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r7) goto L21f
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r7 = r28
            r28 = 13
        L200:
            int r33 = r7 + 1
            char r7 = r1.charAt(r7)
            r34 = r6
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r6) goto L218
            r6 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r28
            r6 = r34 | r6
            int r28 = r28 + 13
            r7 = r33
            goto L200
        L218:
            int r6 = r7 << r28
            r6 = r34 | r6
            r7 = r33
            goto L221
        L21f:
            r7 = r28
        L221:
            r28 = r6
            int r6 = r4 + (-51)
            r33 = r7
            r7 = 9
            if (r6 == r7) goto L22f
            r7 = 17
            if (r6 != r7) goto L234
        L22f:
            r34 = r8
            r7 = 1
            r8 = 2
            goto L260
        L234:
            r7 = 12
            if (r6 != r7) goto L249
            androidx.glance.appwidget.protobuf.c0 r6 = r0.c()
            androidx.glance.appwidget.protobuf.c0 r7 = androidx.glance.appwidget.protobuf.c0.PROTO2
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L24e
            r6 = r2 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L249
            goto L24e
        L249:
            r34 = r8
            r7 = 1
            r8 = 2
            goto L26c
        L24e:
            r6 = 3
            r34 = r8
            r7 = 1
            r8 = 2
            int r6 = J3.J.b(r5, r6, r8, r7)
            int r19 = r10 + 1
            r10 = r32[r10]
            r11[r6] = r10
            r10 = r19
            goto L26c
        L260:
            r6 = 3
            int r6 = J3.J.b(r5, r6, r8, r7)
            int r7 = r10 + 1
            r10 = r32[r10]
            r11[r6] = r10
            r10 = r7
        L26c:
            int r6 = r28 * 2
            r7 = r32[r6]
            boolean r8 = r7 instanceof java.lang.reflect.Field
            if (r8 == 0) goto L277
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            goto L27f
        L277:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.reflect.Field r7 = N(r3, r7)
            r32[r6] = r7
        L27f:
            long r7 = r14.objectFieldOffset(r7)
            int r7 = (int) r7
            int r6 = r6 + 1
            r8 = r32[r6]
            r28 = r6
            boolean r6 = r8 instanceof java.lang.reflect.Field
            if (r6 == 0) goto L293
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
        L290:
            r28 = r7
            goto L29c
        L293:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = N(r3, r8)
            r32[r28] = r8
            goto L290
        L29c:
            long r6 = r14.objectFieldOffset(r8)
            int r6 = (int) r6
            r29 = r9
            r7 = r28
            r28 = r33
            r21 = 2
            r9 = r6
            r6 = 0
            goto L3be
        L2ad:
            r34 = r8
            int r7 = r10 + 1
            r8 = r32[r10]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = N(r3, r8)
            r28 = r7
            r7 = 9
            if (r4 == r7) goto L2c3
            r7 = 17
            if (r4 != r7) goto L2c9
        L2c3:
            r29 = r9
            r9 = 1
            r10 = 2
            goto L343
        L2c9:
            r7 = 27
            if (r4 == r7) goto L2d1
            r7 = 49
            if (r4 != r7) goto L2d8
        L2d1:
            r29 = r9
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
            int r29 = r10 + 2
            r28 = r32[r28]
            r11[r22] = r28
            r30 = r7
            r7 = r2 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L30c
            int r22 = r22 + 1
            int r7 = r10 + 3
            r10 = r32[r29]
            r11[r22] = r10
            r29 = r9
            r22 = r30
            goto L350
        L30c:
            r7 = r29
            r22 = r30
            r29 = r9
            goto L350
        L313:
            r29 = r9
        L315:
            r9 = 1
            goto L34e
        L317:
            androidx.glance.appwidget.protobuf.c0 r7 = r0.c()
            r29 = r9
            androidx.glance.appwidget.protobuf.c0 r9 = androidx.glance.appwidget.protobuf.c0.PROTO2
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
            r21 = r32[r28]
            r11[r7] = r21
        L334:
            r7 = r19
            goto L350
        L337:
            r7 = 3
            int r7 = J3.J.b(r5, r7, r10, r9)
            int r19 = r19 + 2
            r21 = r32[r28]
            r11[r7] = r21
            goto L334
        L343:
            r7 = 3
            int r7 = J3.J.b(r5, r7, r10, r9)
            java.lang.Class r10 = r8.getType()
            r11[r7] = r10
        L34e:
            r7 = r28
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
            int r28 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r10) goto L37e
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r25
            r6 = r6 | r9
            int r25 = r25 + 13
            r9 = r28
            goto L36c
        L37e:
            int r9 = r9 << r25
            r6 = r6 | r9
        L381:
            r21 = 2
            goto L387
        L384:
            r28 = r9
            goto L381
        L387:
            int r9 = r26 * 2
            int r25 = r6 / 32
            int r25 = r25 + r9
            r9 = r32[r25]
            boolean r10 = r9 instanceof java.lang.reflect.Field
            if (r10 == 0) goto L396
            java.lang.reflect.Field r9 = (java.lang.reflect.Field) r9
            goto L39e
        L396:
            java.lang.String r9 = (java.lang.String) r9
            java.lang.reflect.Field r9 = N(r3, r9)
            r32[r25] = r9
        L39e:
            long r9 = r14.objectFieldOffset(r9)
            int r9 = (int) r9
            int r6 = r6 % 32
            goto L3ae
        L3a6:
            r21 = 2
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r28 = r6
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
            r34[r5] = r24
            int r24 = r5 + 2
            r25 = r1
            r1 = r2 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L3cd
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L3ce
        L3cd:
            r1 = 0
        L3ce:
            r31 = r1
            r1 = r2 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3d7
            r1 = 268435456(0x10000000, float:2.524355E-29)
            goto L3d8
        L3d7:
            r1 = 0
        L3d8:
            r1 = r31 | r1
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
            r34[r8] = r1
            int r5 = r5 + 3
            int r1 = r6 << 20
            r1 = r1 | r9
            r34[r24] = r1
            r1 = r25
            r7 = r26
            r2 = r27
            r4 = r28
            r9 = r29
            r8 = r34
            r6 = 55296(0xd800, float:7.7486E-41)
            goto L179
        L401:
            r34 = r8
            r29 = r9
            androidx.glance.appwidget.protobuf.V r9 = new androidx.glance.appwidget.protobuf.V
            r0.c()
            androidx.glance.appwidget.protobuf.S r14 = r0.f31278a
            r18 = r36
            r19 = r37
            r20 = r38
            r21 = r39
            r22 = r40
            r17 = r29
            r10 = r34
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r9
    }

    public static long C(int r2) {
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r0
            long r0 = (long) r2
            return r0
    }

    public static int D(long r1, java.lang.Object r3) {
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r1 = r0.i(r1, r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            return r1
    }

    public static long E(long r1, java.lang.Object r3) {
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r1 = r0.i(r1, r3)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            return r1
    }

    public static java.lang.reflect.Field N(java.lang.Class<?> r5, java.lang.String r6) {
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

    public static int T(int r1) {
            r0 = 267386880(0xff00000, float:2.3665827E-29)
            r1 = r1 & r0
            int r1 = r1 >>> 20
            return r1
    }

    public static void X(int r1, java.lang.Object r2, androidx.glance.appwidget.protobuf.t0 r3) throws java.io.IOException {
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto Le
            java.lang.String r2 = (java.lang.String) r2
            androidx.glance.appwidget.protobuf.m r3 = (androidx.glance.appwidget.protobuf.C2890m) r3
            androidx.glance.appwidget.protobuf.l r3 = r3.f31345a
            r3.x(r1, r2)
            return
        Le:
            androidx.glance.appwidget.protobuf.i r2 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r2
            androidx.glance.appwidget.protobuf.m r3 = (androidx.glance.appwidget.protobuf.C2890m) r3
            r3.a(r1, r2)
            return
    }

    public static void l(java.lang.Object r2) {
            boolean r0 = t(r2)
            if (r0 == 0) goto L7
            return
        L7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Mutating immutable message: "
            java.lang.String r2 = G4.A.b(r2, r1)
            r0.<init>(r2)
            throw r0
    }

    public static androidx.glance.appwidget.protobuf.n0 q(java.lang.Object r2) {
            androidx.glance.appwidget.protobuf.x r2 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r2
            androidx.glance.appwidget.protobuf.n0 r0 = r2.unknownFields
            androidx.glance.appwidget.protobuf.n0 r1 = androidx.glance.appwidget.protobuf.n0.f31348f
            if (r0 != r1) goto Lf
            androidx.glance.appwidget.protobuf.n0 r0 = new androidx.glance.appwidget.protobuf.n0
            r0.<init>()
            r2.unknownFields = r0
        Lf:
            return r0
    }

    public static boolean t(java.lang.Object r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            boolean r0 = r1 instanceof androidx.glance.appwidget.protobuf.AbstractC2900x
            if (r0 == 0) goto Lf
            androidx.glance.appwidget.protobuf.x r1 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r1
            boolean r1 = r1.m()
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final java.lang.Object A(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            androidx.glance.appwidget.protobuf.g0 r0 = r3.p(r5)
            boolean r4 = r3.u(r4, r5, r6)
            if (r4 != 0) goto Lf
            java.lang.Object r3 = r0.d()
            return r3
        Lf:
            sun.misc.Unsafe r4 = androidx.glance.appwidget.protobuf.V.f31241q
            int r3 = r3.U(r5)
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r5
            long r1 = (long) r3
            java.lang.Object r3 = r4.getObject(r6, r1)
            boolean r4 = t(r3)
            if (r4 == 0) goto L25
            return r3
        L25:
            java.lang.Object r4 = r0.d()
            if (r3 == 0) goto L2e
            r0.a(r4, r3)
        L2e:
            return r4
    }

    public final void F(java.lang.Object r4, byte[] r5, int r6, int r7, int r8, long r9, androidx.glance.appwidget.protobuf.C2882e.a r11) throws java.io.IOException {
            r3 = this;
            sun.misc.Unsafe r0 = androidx.glance.appwidget.protobuf.V.f31241q
            java.lang.Object r8 = r3.o(r8)
            java.lang.Object r1 = r0.getObject(r4, r9)
            androidx.glance.appwidget.protobuf.M r3 = r3.f31255o
            boolean r2 = r3.g(r1)
            if (r2 == 0) goto L1d
            androidx.glance.appwidget.protobuf.L r2 = r3.h()
            r3.a(r2, r1)
            r0.putObject(r4, r9, r2)
            r1 = r2
        L1d:
            r3.b(r8)
            r3.c(r1)
            int r3 = androidx.glance.appwidget.protobuf.C2882e.g(r5, r6, r11)
            int r4 = r11.f31268a
            if (r4 < 0) goto L31
            int r7 = r7 - r3
            if (r4 <= r7) goto L2f
            goto L31
        L2f:
            r3 = 0
            throw r3
        L31:
            androidx.glance.appwidget.protobuf.A r3 = androidx.glance.appwidget.protobuf.A.g()
            throw r3
    }

    public final int G(T r28, byte[] r29, int r30, int r31, int r32, androidx.glance.appwidget.protobuf.C2882e.a r33) throws java.io.IOException {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r4 = r31
            r15 = r32
            r5 = r33
            l(r1)
            sun.misc.Unsafe r9 = androidx.glance.appwidget.protobuf.V.f31241q
            r3 = r30
            r6 = -1
            r7 = 0
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r13 = 0
            r14 = 0
        L1a:
            if (r3 >= r4) goto L51e
            int r14 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L28
            int r14 = androidx.glance.appwidget.protobuf.C2882e.f(r3, r2, r14, r5)
            int r3 = r5.f31268a
        L28:
            r26 = r14
            r14 = r3
            r3 = r26
            r16 = 1048575(0xfffff, float:1.469367E-39)
            int r10 = r14 >>> 3
            r17 = r7
            r7 = r14 & 7
            int r12 = r0.f31245d
            int r11 = r0.f31244c
            r2 = 3
            if (r10 <= r6) goto L4c
            int r6 = r17 / 3
            if (r10 < r11) goto L48
            if (r10 > r12) goto L48
            int r6 = r0.Q(r10, r6)
            goto L49
        L48:
            r6 = -1
        L49:
            r11 = 0
        L4a:
            r12 = r6
            goto L59
        L4c:
            if (r10 < r11) goto L56
            if (r10 > r12) goto L56
            r11 = 0
            int r6 = r0.Q(r10, r11)
            goto L4a
        L56:
            r11 = 0
            r6 = -1
            goto L4a
        L59:
            r17 = 0
            r6 = -1
            if (r12 != r6) goto L6d
            r2 = r3
            r18 = r6
            r16 = r8
            r25 = r9
            r6 = r10
            r7 = r11
            r19 = r7
            r8 = r0
            r9 = r1
            goto L4b3
        L6d:
            int r18 = r12 + 1
            int[] r6 = r0.f31242a
            r11 = r6[r18]
            int r2 = T(r11)
            r20 = r3
            r3 = r11 & r16
            long r3 = (long) r3
            r21 = r3
            r3 = 17
            if (r2 > r3) goto L3ba
            int r3 = r12 + 2
            r3 = r6[r3]
            int r6 = r3 >>> 20
            r4 = 1
            int r23 = r4 << r6
            r3 = r3 & r16
            r6 = r16
            if (r3 == r8) goto La4
            if (r8 == r6) goto L97
            long r4 = (long) r8
            r9.putInt(r1, r4, r13)
        L97:
            if (r3 != r6) goto L9b
            r4 = 0
            goto La0
        L9b:
            long r4 = (long) r3
            int r4 = r9.getInt(r1, r4)
        La0:
            r13 = r3
            r24 = r4
            goto La7
        La4:
            r24 = r13
            r13 = r8
        La7:
            r3 = 5
            switch(r2) {
                case 0: goto L377;
                case 1: goto L357;
                case 2: goto L327;
                case 3: goto L327;
                case 4: goto L301;
                case 5: goto L2c6;
                case 6: goto L2a7;
                case 7: goto L278;
                case 8: goto L218;
                case 9: goto L1d7;
                case 10: goto L1af;
                case 11: goto L301;
                case 12: goto L14e;
                case 13: goto L2a7;
                case 14: goto L2c6;
                case 15: goto L12a;
                case 16: goto Lf3;
                case 17: goto Lb8;
                default: goto Lab;
            }
        Lab:
            r8 = r33
            r18 = r6
            r7 = r9
            r11 = r20
            r19 = -1
        Lb4:
            r9 = r29
            goto L3a8
        Lb8:
            r2 = 3
            if (r7 != r2) goto Le9
            java.lang.Object r2 = r0.z(r12, r1)
            int r3 = r10 << 3
            r7 = r3 | 4
            androidx.glance.appwidget.protobuf.g0 r3 = r0.p(r12)
            r4 = r29
            r8 = r33
            r18 = r6
            r5 = r20
            r19 = -1
            r6 = r31
            int r3 = androidx.glance.appwidget.protobuf.C2882e.j(r2, r3, r4, r5, r6, r7, r8)
            r11 = r8
            r8 = r4
            r0.R(r1, r12, r2)
            r2 = r24 | r23
        Lde:
            r4 = r13
            r13 = r2
            r2 = r8
            r8 = r4
            r4 = r31
        Le4:
            r6 = r10
            r5 = r11
        Le6:
            r7 = r12
            goto L1a
        Le9:
            r18 = r6
            r19 = -1
            r8 = r33
            r7 = r9
            r11 = r20
            goto Lb4
        Lf3:
            r8 = r29
            r11 = r33
            r18 = r6
            r3 = r20
            r19 = -1
            if (r7 != 0) goto L11e
            int r7 = androidx.glance.appwidget.protobuf.C2882e.i(r8, r3, r11)
            long r2 = r11.f31269b
            long r5 = androidx.glance.appwidget.protobuf.AbstractC2887j.c(r2)
            r2 = r1
            r1 = r9
            r3 = r21
            r1.putLong(r2, r3, r5)
            r9 = r2
            r2 = r24 | r23
            r3 = r9
            r9 = r1
            r1 = r3
            r3 = r13
            r13 = r2
            r2 = r8
            r8 = r3
            r4 = r31
            r3 = r7
            goto Le4
        L11e:
            r26 = r9
            r9 = r1
            r1 = r26
        L123:
            r7 = r1
            r1 = r9
            r9 = r8
            r8 = r11
            r11 = r3
            goto L3a8
        L12a:
            r3 = r9
            r9 = r1
            r1 = r3
            r8 = r29
            r11 = r33
            r18 = r6
            r3 = r20
            r4 = r21
            r19 = -1
            if (r7 != 0) goto L123
            int r3 = androidx.glance.appwidget.protobuf.C2882e.g(r8, r3, r11)
            int r2 = r11.f31268a
            int r2 = androidx.glance.appwidget.protobuf.AbstractC2887j.b(r2)
            r1.putInt(r9, r4, r2)
            r2 = r24 | r23
            r4 = r9
            r9 = r1
            r1 = r4
            goto Lde
        L14e:
            r3 = r9
            r9 = r1
            r1 = r3
            r8 = r29
            r18 = r6
            r3 = r20
            r4 = r21
            r19 = -1
            r6 = r33
            if (r7 != 0) goto L1a8
            int r3 = androidx.glance.appwidget.protobuf.C2882e.g(r8, r3, r6)
            int r2 = r6.f31268a
            androidx.glance.appwidget.protobuf.z$c r7 = r0.n(r12)
            r16 = -2147483648(0xffffffff80000000, float:-0.0)
            r11 = r11 & r16
            if (r11 == 0) goto L177
            if (r7 == 0) goto L177
            boolean r7 = r7.a()
            if (r7 == 0) goto L179
        L177:
            r7 = r3
            goto L195
        L179:
            androidx.glance.appwidget.protobuf.n0 r4 = q(r9)
            r7 = r3
            long r2 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r4.c(r14, r2)
            r2 = r9
            r9 = r1
            r1 = r2
            r4 = r31
            r5 = r6
            r3 = r7
            r2 = r8
            r6 = r10
            r7 = r12
            r8 = r13
            r13 = r24
            goto L1a
        L195:
            r1.putInt(r9, r4, r2)
            r2 = r24 | r23
            r3 = r9
            r9 = r1
            r1 = r3
            r3 = r13
            r13 = r2
            r2 = r8
            r8 = r3
        L1a1:
            r4 = r31
            r5 = r6
            r3 = r7
        L1a5:
            r6 = r10
            goto Le6
        L1a8:
            r7 = r1
            r11 = r3
            r1 = r9
            r9 = r8
        L1ac:
            r8 = r6
            goto L3a8
        L1af:
            r2 = r9
            r9 = r1
            r1 = r2
            r8 = r29
            r18 = r6
            r3 = r20
            r4 = r21
            r2 = 2
            r19 = -1
            r6 = r33
            if (r7 != r2) goto L1a8
            int r3 = androidx.glance.appwidget.protobuf.C2882e.a(r8, r3, r6)
            java.lang.Object r2 = r6.f31270c
            r1.putObject(r9, r4, r2)
            r2 = r24 | r23
            r4 = r9
            r9 = r1
            r1 = r4
            r4 = r13
            r13 = r2
            r2 = r8
            r8 = r4
        L1d3:
            r4 = r31
            r5 = r6
            goto L1a5
        L1d7:
            r2 = r9
            r9 = r1
            r1 = r2
            r8 = r29
            r18 = r6
            r3 = r20
            r2 = 2
            r19 = -1
            r6 = r33
            if (r7 != r2) goto L20d
            r2 = r1
            java.lang.Object r1 = r0.z(r12, r9)
            r4 = r2
            androidx.glance.appwidget.protobuf.g0 r2 = r0.p(r12)
            r5 = r4
            r4 = r3
            r3 = r8
            r8 = r5
            r5 = r31
            int r2 = androidx.glance.appwidget.protobuf.C2882e.k(r1, r2, r3, r4, r5, r6)
            r26 = r3
            r3 = r1
            r1 = r26
            r0.R(r9, r12, r3)
            r3 = r24 | r23
            r4 = r2
            r2 = r1
            r1 = r9
            r9 = r8
            r8 = r13
            r13 = r3
            r3 = r4
            goto L1d3
        L20d:
            r26 = r8
            r8 = r1
            r1 = r26
        L212:
            r7 = r9
            r9 = r1
            r1 = r7
            r11 = r3
        L216:
            r7 = r8
            goto L1ac
        L218:
            r18 = r6
            r8 = r9
            r3 = r20
            r4 = r21
            r2 = 2
            r19 = -1
            r6 = r33
            r9 = r1
            r1 = r29
            if (r7 != r2) goto L212
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r2 = r2 & r11
            java.lang.String r7 = ""
            if (r2 == 0) goto L24d
            int r2 = androidx.glance.appwidget.protobuf.C2882e.g(r1, r3, r6)
            int r3 = r6.f31268a
            if (r3 < 0) goto L248
            if (r3 != 0) goto L23d
            r6.f31270c = r7
            goto L246
        L23d:
            androidx.glance.appwidget.protobuf.q0$b r7 = androidx.glance.appwidget.protobuf.q0.f31368a
            java.lang.String r7 = r7.a(r1, r2, r3)
            r6.f31270c = r7
        L245:
            int r2 = r2 + r3
        L246:
            r3 = r2
            goto L264
        L248:
            androidx.glance.appwidget.protobuf.A r0 = androidx.glance.appwidget.protobuf.A.e()
            throw r0
        L24d:
            int r2 = androidx.glance.appwidget.protobuf.C2882e.g(r1, r3, r6)
            int r3 = r6.f31268a
            if (r3 < 0) goto L273
            if (r3 != 0) goto L25a
            r6.f31270c = r7
            goto L246
        L25a:
            java.lang.String r7 = new java.lang.String
            java.nio.charset.Charset r11 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            r7.<init>(r1, r2, r3, r11)
            r6.f31270c = r7
            goto L245
        L264:
            java.lang.Object r2 = r6.f31270c
            r8.putObject(r9, r4, r2)
        L269:
            r2 = r24 | r23
            r4 = r2
            r2 = r1
            r1 = r9
            r9 = r8
            r8 = r13
            r13 = r4
            goto L1d3
        L273:
            androidx.glance.appwidget.protobuf.A r0 = androidx.glance.appwidget.protobuf.A.e()
            throw r0
        L278:
            r18 = r6
            r8 = r9
            r3 = r20
            r4 = r21
            r19 = -1
            r6 = r33
            r9 = r1
            r1 = r29
            if (r7 != 0) goto L212
            int r3 = androidx.glance.appwidget.protobuf.C2882e.i(r1, r3, r6)
            r7 = r3
            long r2 = r6.f31269b
            r20 = 0
            int r2 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r2 == 0) goto L297
            r2 = 1
            goto L298
        L297:
            r2 = 0
        L298:
            androidx.glance.appwidget.protobuf.p0$e r3 = androidx.glance.appwidget.protobuf.p0.f31362c
            r3.k(r2, r4, r9)
            r2 = r24 | r23
            r3 = r2
            r2 = r1
            r1 = r9
            r9 = r8
            r8 = r13
            r13 = r3
            goto L1a1
        L2a7:
            r18 = r6
            r8 = r9
            r11 = r20
            r4 = r21
            r19 = -1
            r6 = r33
            r9 = r1
            r1 = r29
            if (r7 != r3) goto L2c1
            int r2 = androidx.glance.appwidget.protobuf.C2882e.b(r11, r1)
            r8.putInt(r9, r4, r2)
            int r3 = r11 + 4
            goto L269
        L2c1:
            r7 = r9
            r9 = r1
            r1 = r7
            goto L216
        L2c6:
            r18 = r6
            r8 = r9
            r11 = r20
            r4 = r21
            r2 = 1
            r19 = -1
            r6 = r33
            r9 = r1
            r1 = r29
            if (r7 != r2) goto L2f9
            r3 = r4
            long r5 = androidx.glance.appwidget.protobuf.C2882e.c(r11, r1)
            r2 = r9
            r9 = r1
            r1 = r8
            r8 = r33
            r1.putLong(r2, r3, r5)
            r26 = r2
            r2 = r1
            r1 = r26
            int r3 = r11 + 8
        L2eb:
            r4 = r24 | r23
            r5 = r9
            r9 = r2
            r2 = r5
            r5 = r8
            r6 = r10
            r7 = r12
            r8 = r13
            r13 = r4
            r4 = r31
            goto L1a
        L2f9:
            r2 = r9
            r9 = r1
            r1 = r2
            r2 = r8
            r8 = r6
        L2fe:
            r7 = r2
            goto L3a8
        L301:
            r8 = r33
            r18 = r6
            r2 = r9
            r11 = r20
            r3 = r21
            r19 = -1
            r9 = r29
            if (r7 != 0) goto L2fe
            int r5 = androidx.glance.appwidget.protobuf.C2882e.g(r9, r11, r8)
            int r6 = r8.f31268a
            r2.putInt(r1, r3, r6)
            r3 = r24 | r23
            r4 = r9
            r9 = r2
            r2 = r4
            r4 = r13
            r13 = r3
            r3 = r5
            r5 = r8
            r8 = r4
            r4 = r31
            goto L1a5
        L327:
            r8 = r33
            r18 = r6
            r2 = r9
            r11 = r20
            r3 = r21
            r19 = -1
            r9 = r29
            if (r7 != 0) goto L2fe
            int r7 = androidx.glance.appwidget.protobuf.C2882e.i(r9, r11, r8)
            long r5 = r8.f31269b
            r26 = r2
            r2 = r1
            r1 = r26
            r1.putLong(r2, r3, r5)
            r26 = r2
            r2 = r1
            r1 = r26
            r3 = r24 | r23
            r4 = r9
            r9 = r2
            r2 = r4
            r4 = r31
            r5 = r8
            r6 = r10
            r8 = r13
            r13 = r3
            r3 = r7
            goto Le6
        L357:
            r8 = r33
            r18 = r6
            r2 = r9
            r11 = r20
            r4 = r21
            r19 = -1
            r9 = r29
            if (r7 != r3) goto L2fe
            int r3 = androidx.glance.appwidget.protobuf.C2882e.b(r11, r9)
            float r3 = java.lang.Float.intBitsToFloat(r3)
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            r6.n(r1, r4, r3)
            int r3 = r11 + 4
            goto L2eb
        L377:
            r8 = r33
            r18 = r6
            r2 = r9
            r11 = r20
            r4 = r21
            r3 = 1
            r19 = -1
            r9 = r29
            if (r7 != r3) goto L2fe
            long r6 = androidx.glance.appwidget.protobuf.C2882e.c(r11, r9)
            double r6 = java.lang.Double.longBitsToDouble(r6)
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            r3 = r4
            r5 = r6
            r7 = r2
            r2 = r28
            r1.m(r2, r3, r5)
            r1 = r2
            int r3 = r11 + 8
            r2 = r24 | r23
            r4 = r31
            r5 = r8
            r6 = r10
            r8 = r13
            r13 = r2
            r2 = r9
            r9 = r7
            goto Le6
        L3a8:
            r9 = r1
            r25 = r7
            r5 = r8
            r6 = r10
            r2 = r11
            r7 = r12
            r16 = r13
            r18 = r19
            r13 = r24
            r19 = 0
            r8 = r0
            goto L4b3
        L3ba:
            r3 = r9
            r18 = r16
            r5 = r21
            r19 = -1
            r9 = r29
            r4 = 27
            if (r2 != r4) goto L417
            r4 = 2
            if (r7 != r4) goto L408
            java.lang.Object r2 = r3.getObject(r1, r5)
            androidx.glance.appwidget.protobuf.z$e r2 = (androidx.glance.appwidget.protobuf.C2902z.e) r2
            boolean r4 = r2.j()
            if (r4 != 0) goto L3e8
            int r4 = r2.size()
            if (r4 != 0) goto L3df
            r4 = 10
            goto L3e1
        L3df:
            int r4 = r4 * 2
        L3e1:
            androidx.glance.appwidget.protobuf.z$e r2 = r2.k(r4)
            r3.putObject(r1, r5, r2)
        L3e8:
            r6 = r2
            androidx.glance.appwidget.protobuf.g0 r1 = r0.p(r12)
            r2 = r9
            r9 = r3
            r3 = r2
            r5 = r31
            r7 = r33
            r2 = r14
            r4 = r20
            int r1 = androidx.glance.appwidget.protobuf.C2882e.d(r1, r2, r3, r4, r5, r6, r7)
            r2 = r29
            r4 = r31
            r5 = r33
            r3 = r1
            r6 = r10
            r7 = r12
            r1 = r28
            goto L1a
        L408:
            r9 = r3
            r16 = r8
            r25 = r9
            r24 = r13
            r18 = r19
            r3 = r20
            r19 = 0
            goto L476
        L417:
            r9 = r3
            r3 = r20
            r1 = 49
            if (r2 > r1) goto L463
            r4 = r5
            r1 = r9
            r6 = r10
            long r9 = (long) r11
            r25 = r1
            r11 = r2
            r16 = r8
            r8 = r12
            r24 = r13
            r18 = r19
            r19 = 0
            r1 = r28
            r2 = r29
            r12 = r4
            r5 = r14
            r4 = r31
            r14 = r33
            int r7 = r0.I(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            r14 = r5
            r9 = r6
            r12 = r8
            if (r7 == r3) goto L456
            r0 = r27
            r1 = r28
            r2 = r29
            r4 = r31
            r5 = r33
            r3 = r7
            r6 = r9
        L44d:
            r7 = r12
            r8 = r16
            r13 = r24
        L452:
            r9 = r25
            goto L1a
        L456:
            r8 = r27
            r5 = r33
            r2 = r7
            r6 = r9
            r7 = r12
            r13 = r24
            r9 = r28
            goto L4b3
        L463:
            r4 = r5
            r16 = r8
            r25 = r9
            r24 = r13
            r18 = r19
            r19 = 0
            r9 = r2
            r0 = 50
            if (r9 != r0) goto L492
            r2 = 2
            if (r7 == r2) goto L482
        L476:
            r8 = r27
            r9 = r28
            r5 = r33
            r2 = r3
            r6 = r10
        L47e:
            r7 = r12
            r13 = r24
            goto L4b3
        L482:
            r0 = r27
            r1 = r28
            r2 = r29
            r8 = r33
            r6 = r4
            r5 = r12
            r4 = r31
            r0.F(r1, r2, r3, r4, r5, r6, r8)
            throw r17
        L492:
            r0 = r27
            r1 = r28
            r2 = r29
            r13 = r33
            r6 = r10
            r8 = r11
            r10 = r4
            r5 = r14
            r4 = r31
            int r7 = r0.H(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            r8 = r0
            r9 = r1
            r5 = r13
            if (r7 == r3) goto L4b1
            r2 = r29
            r4 = r31
            r3 = r7
            r0 = r8
            r1 = r9
            goto L44d
        L4b1:
            r2 = r7
            goto L47e
        L4b3:
            if (r14 != r15) goto L4c1
            if (r15 == 0) goto L4c1
            r10 = r31
            r6 = r2
        L4ba:
            r0 = r16
            r1 = 1048575(0xfffff, float:1.469367E-39)
            goto L529
        L4c1:
            boolean r0 = r8.f31247f
            if (r0 == 0) goto L502
            androidx.glance.appwidget.protobuf.p r0 = androidx.glance.appwidget.protobuf.C2893p.a()
            androidx.glance.appwidget.protobuf.p r1 = r5.f31271d
            if (r1 == r0) goto L502
            r1.getClass()
            androidx.glance.appwidget.protobuf.p$a r0 = new androidx.glance.appwidget.protobuf.p$a
            androidx.glance.appwidget.protobuf.S r3 = r8.f31246e
            r0.<init>(r6, r3)
            java.util.Map<androidx.glance.appwidget.protobuf.p$a, androidx.glance.appwidget.protobuf.x$e<?, ?>> r1 = r1.f31357a
            java.lang.Object r0 = r1.get(r0)
            androidx.glance.appwidget.protobuf.x$e r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x.e) r0
            if (r0 != 0) goto L4f2
            androidx.glance.appwidget.protobuf.n0 r4 = q(r9)
            r1 = r29
            r3 = r31
            r0 = r14
            int r2 = androidx.glance.appwidget.protobuf.C2882e.e(r0, r1, r2, r3, r4, r5)
            r10 = r31
        L4f0:
            r3 = r2
            goto L513
        L4f2:
            r0 = r9
            androidx.glance.appwidget.protobuf.x$c r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x.c) r0
            androidx.glance.appwidget.protobuf.t<androidx.glance.appwidget.protobuf.x$d> r1 = r0.extensions
            boolean r2 = r1.f31374b
            if (r2 == 0) goto L501
            androidx.glance.appwidget.protobuf.t r1 = r1.a()
            r0.extensions = r1
        L501:
            throw r17
        L502:
            androidx.glance.appwidget.protobuf.n0 r4 = q(r9)
            r1 = r29
            r3 = r31
            r5 = r33
            r0 = r14
            int r2 = androidx.glance.appwidget.protobuf.C2882e.e(r0, r1, r2, r3, r4, r5)
            r10 = r3
            goto L4f0
        L513:
            r2 = r29
            r5 = r33
            r0 = r8
            r1 = r9
            r4 = r10
            r8 = r16
            goto L452
        L51e:
            r10 = r4
            r16 = r8
            r25 = r9
            r24 = r13
            r8 = r0
            r9 = r1
            r6 = r3
            goto L4ba
        L529:
            if (r0 == r1) goto L531
            long r0 = (long) r0
            r2 = r25
            r2.putInt(r9, r0, r13)
        L531:
            int r0 = r8.f31250i
            r7 = r0
        L534:
            int r0 = r8.f31251j
            if (r7 >= r0) goto L54d
            int[] r0 = r8.f31249h
            r2 = r0[r7]
            androidx.glance.appwidget.protobuf.m0<?, ?> r4 = r8.f31253m
            r3 = 0
            r5 = r28
            r0 = r8
            r1 = r9
            r0.m(r1, r2, r3, r4, r5)
            int r7 = r7 + 1
            r8 = r27
            r9 = r28
            goto L534
        L54d:
            if (r15 != 0) goto L557
            if (r6 != r10) goto L552
            goto L55b
        L552:
            androidx.glance.appwidget.protobuf.A r0 = androidx.glance.appwidget.protobuf.A.f()
            throw r0
        L557:
            if (r6 > r10) goto L55c
            if (r14 != r15) goto L55c
        L55b:
            return r6
        L55c:
            androidx.glance.appwidget.protobuf.A r0 = androidx.glance.appwidget.protobuf.A.f()
            throw r0
    }

    public final int H(T r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21, long r22, int r24, androidx.glance.appwidget.protobuf.C2882e.a r25) throws java.io.IOException {
            r12 = this;
            r7 = r18
            r1 = r19
            r2 = r22
            r8 = r24
            sun.misc.Unsafe r4 = androidx.glance.appwidget.protobuf.V.f31241q
            int r5 = r8 + 2
            int[] r6 = r12.f31242a
            r5 = r6[r5]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r6
            long r5 = (long) r5
            r9 = 2
            r10 = 5
            r11 = 1
            switch(r21) {
                case 51: goto L184;
                case 52: goto L16d;
                case 53: goto L158;
                case 54: goto L158;
                case 55: goto L143;
                case 56: goto L130;
                case 57: goto L11d;
                case 58: goto L100;
                case 59: goto Lc9;
                case 60: goto Lb0;
                case 61: goto L9f;
                case 62: goto L143;
                case 63: goto L6e;
                case 64: goto L11d;
                case 65: goto L130;
                case 66: goto L55;
                case 67: goto L3c;
                case 68: goto L1d;
                default: goto L1b;
            }
        L1b:
            goto L19b
        L1d:
            r2 = 3
            if (r1 != r2) goto L19b
            r9 = r17
            java.lang.Object r0 = r12.A(r7, r8, r13)
            r1 = r9 & (-8)
            r5 = r1 | 4
            androidx.glance.appwidget.protobuf.g0 r1 = r12.p(r8)
            r2 = r14
            r3 = r15
            r4 = r16
            r6 = r25
            int r1 = androidx.glance.appwidget.protobuf.C2882e.j(r0, r1, r2, r3, r4, r5, r6)
            r12.S(r7, r8, r13, r0)
            return r1
        L3c:
            r11 = r25
            if (r1 != 0) goto L19b
            int r12 = androidx.glance.appwidget.protobuf.C2882e.i(r14, r15, r11)
            long r0 = r11.f31269b
            long r0 = androidx.glance.appwidget.protobuf.AbstractC2887j.c(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.putObject(r13, r2, r0)
            r4.putInt(r13, r5, r7)
            return r12
        L55:
            r11 = r25
            if (r1 != 0) goto L19b
            int r12 = androidx.glance.appwidget.protobuf.C2882e.g(r14, r15, r11)
            int r0 = r11.f31268a
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2887j.b(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.putObject(r13, r2, r0)
            r4.putInt(r13, r5, r7)
            return r12
        L6e:
            r9 = r17
            r11 = r25
            if (r1 != 0) goto L19b
            int r0 = androidx.glance.appwidget.protobuf.C2882e.g(r14, r15, r11)
            int r1 = r11.f31268a
            androidx.glance.appwidget.protobuf.z$c r12 = r12.n(r8)
            if (r12 == 0) goto L94
            boolean r12 = r12.a()
            if (r12 == 0) goto L87
            goto L94
        L87:
            androidx.glance.appwidget.protobuf.n0 r12 = q(r13)
            long r1 = (long) r1
            java.lang.Long r13 = java.lang.Long.valueOf(r1)
            r12.c(r9, r13)
            return r0
        L94:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            r4.putObject(r13, r2, r12)
            r4.putInt(r13, r5, r7)
            return r0
        L9f:
            r11 = r25
            if (r1 != r9) goto L19b
            int r12 = androidx.glance.appwidget.protobuf.C2882e.a(r14, r15, r11)
            java.lang.Object r0 = r11.f31270c
            r4.putObject(r13, r2, r0)
            r4.putInt(r13, r5, r7)
            return r12
        Lb0:
            r11 = r25
            if (r1 != r9) goto L19b
            java.lang.Object r0 = r12.A(r7, r8, r13)
            androidx.glance.appwidget.protobuf.g0 r1 = r12.p(r8)
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r11
            int r1 = androidx.glance.appwidget.protobuf.C2882e.k(r0, r1, r2, r3, r4, r5)
            r12.S(r7, r8, r13, r0)
            return r1
        Lc9:
            r8 = r25
            if (r1 != r9) goto L19b
            int r0 = androidx.glance.appwidget.protobuf.C2882e.g(r14, r15, r8)
            int r1 = r8.f31268a
            if (r1 != 0) goto Ldb
            java.lang.String r12 = ""
            r4.putObject(r13, r2, r12)
            goto Lfc
        Ldb:
            r8 = 536870912(0x20000000, float:1.0842022E-19)
            r8 = r20 & r8
            if (r8 == 0) goto Lf1
            int r8 = r0 + r1
            androidx.glance.appwidget.protobuf.q0$b r9 = androidx.glance.appwidget.protobuf.q0.f31368a
            int r8 = r9.c(r14, r0, r8)
            if (r8 != 0) goto Lec
            goto Lf1
        Lec:
            androidx.glance.appwidget.protobuf.A r12 = androidx.glance.appwidget.protobuf.A.b()
            throw r12
        Lf1:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            r8.<init>(r14, r0, r1, r9)
            r4.putObject(r13, r2, r8)
            int r0 = r0 + r1
        Lfc:
            r4.putInt(r13, r5, r7)
            return r0
        L100:
            r8 = r25
            if (r1 != 0) goto L19b
            int r12 = androidx.glance.appwidget.protobuf.C2882e.i(r14, r15, r8)
            long r0 = r8.f31269b
            r8 = 0
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 == 0) goto L111
            goto L112
        L111:
            r11 = 0
        L112:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            r4.putObject(r13, r2, r0)
            r4.putInt(r13, r5, r7)
            return r12
        L11d:
            if (r1 != r10) goto L19b
            int r12 = androidx.glance.appwidget.protobuf.C2882e.b(r15, r14)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r4.putObject(r13, r2, r12)
            int r12 = r15 + 4
            r4.putInt(r13, r5, r7)
            return r12
        L130:
            if (r1 != r11) goto L19b
            long r8 = androidx.glance.appwidget.protobuf.C2882e.c(r15, r14)
            java.lang.Long r12 = java.lang.Long.valueOf(r8)
            r4.putObject(r13, r2, r12)
            int r12 = r15 + 8
            r4.putInt(r13, r5, r7)
            return r12
        L143:
            r8 = r25
            if (r1 != 0) goto L19b
            int r12 = androidx.glance.appwidget.protobuf.C2882e.g(r14, r15, r8)
            int r0 = r8.f31268a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.putObject(r13, r2, r0)
            r4.putInt(r13, r5, r7)
            return r12
        L158:
            r8 = r25
            if (r1 != 0) goto L19b
            int r12 = androidx.glance.appwidget.protobuf.C2882e.i(r14, r15, r8)
            long r0 = r8.f31269b
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.putObject(r13, r2, r0)
            r4.putInt(r13, r5, r7)
            return r12
        L16d:
            if (r1 != r10) goto L19b
            int r12 = androidx.glance.appwidget.protobuf.C2882e.b(r15, r14)
            float r12 = java.lang.Float.intBitsToFloat(r12)
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            r4.putObject(r13, r2, r12)
            int r12 = r15 + 4
            r4.putInt(r13, r5, r7)
            return r12
        L184:
            if (r1 != r11) goto L19b
            long r8 = androidx.glance.appwidget.protobuf.C2882e.c(r15, r14)
            double r8 = java.lang.Double.longBitsToDouble(r8)
            java.lang.Double r12 = java.lang.Double.valueOf(r8)
            r4.putObject(r13, r2, r12)
            int r12 = r15 + 8
            r4.putInt(r13, r5, r7)
            return r12
        L19b:
            return r15
    }

    public final int I(T r12, byte[] r13, int r14, int r15, int r16, int r17, int r18, int r19, long r20, int r22, long r23, androidx.glance.appwidget.protobuf.C2882e.a r25) throws java.io.IOException {
            r11 = this;
            r0 = r16
            r1 = r18
            r6 = r19
            r2 = r23
            sun.misc.Unsafe r4 = androidx.glance.appwidget.protobuf.V.f31241q
            java.lang.Object r5 = r4.getObject(r12, r2)
            androidx.glance.appwidget.protobuf.z$e r5 = (androidx.glance.appwidget.protobuf.C2902z.e) r5
            boolean r7 = r5.j()
            r8 = 2
            if (r7 != 0) goto L28
            int r7 = r5.size()
            if (r7 != 0) goto L20
            r7 = 10
            goto L21
        L20:
            int r7 = r7 * r8
        L21:
            androidx.glance.appwidget.protobuf.z$e r5 = r5.k(r7)
            r4.putObject(r12, r2, r5)
        L28:
            r4 = r5
            r2 = 1
            r9 = 0
            r3 = 5
            switch(r22) {
                case 18: goto L460;
                case 19: goto L40f;
                case 20: goto L3ca;
                case 21: goto L3ca;
                case 22: goto L395;
                case 23: goto L350;
                case 24: goto L30b;
                case 25: goto L2b0;
                case 26: goto L1f2;
                case 27: goto L1d6;
                case 28: goto L179;
                case 29: goto L395;
                case 30: goto L137;
                case 31: goto L30b;
                case 32: goto L350;
                case 33: goto Le6;
                case 34: goto L95;
                case 35: goto L460;
                case 36: goto L40f;
                case 37: goto L3ca;
                case 38: goto L3ca;
                case 39: goto L395;
                case 40: goto L350;
                case 41: goto L30b;
                case 42: goto L2b0;
                case 43: goto L395;
                case 44: goto L137;
                case 45: goto L30b;
                case 46: goto L350;
                case 47: goto Le6;
                case 48: goto L95;
                case 49: goto L32;
                default: goto L30;
            }
        L30:
            goto L4b1
        L32:
            r12 = 3
            if (r1 != r12) goto L4b1
            androidx.glance.appwidget.protobuf.g0 r11 = r11.p(r6)
            r12 = r0 & (-8)
            r12 = r12 | 4
            java.lang.Object r1 = r11.d()
            r18 = r11
            r22 = r12
            r19 = r13
            r20 = r14
            r21 = r15
            r23 = r25
            r17 = r1
            int r11 = androidx.glance.appwidget.protobuf.C2882e.j(r17, r18, r19, r20, r21, r22, r23)
            r6 = r17
            r12 = r18
            r3 = r21
            r2 = r22
            r5 = r23
            r12.b(r6)
            r5.f31270c = r6
            r4.add(r6)
        L65:
            if (r11 >= r3) goto L94
            int r6 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r11, r5)
            int r7 = r5.f31268a
            if (r0 == r7) goto L70
            goto L94
        L70:
            java.lang.Object r11 = r12.d()
            r17 = r11
            r18 = r12
            r19 = r13
            r22 = r2
            r21 = r3
            r23 = r5
            r20 = r6
            int r11 = androidx.glance.appwidget.protobuf.C2882e.j(r17, r18, r19, r20, r21, r22, r23)
            r6 = r17
            r1 = r22
            r12.b(r6)
            r5.f31270c = r6
            r4.add(r6)
            r2 = r1
            goto L65
        L94:
            return r11
        L95:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto Lbb
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r12 = r5.f31268a
            int r12 = r12 + r11
        La3:
            if (r11 >= r12) goto Lb3
            int r11 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r11, r5)
            long r0 = r5.f31269b
            long r0 = androidx.glance.appwidget.protobuf.AbstractC2887j.c(r0)
            r4.e(r0)
            goto La3
        Lb3:
            if (r11 != r12) goto Lb6
            return r11
        Lb6:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        Lbb:
            if (r1 != 0) goto L4b1
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r14, r5)
            long r6 = r5.f31269b
            long r6 = androidx.glance.appwidget.protobuf.AbstractC2887j.c(r6)
            r4.e(r6)
        Lcc:
            if (r11 >= r3) goto Le5
            int r12 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r11, r5)
            int r1 = r5.f31268a
            if (r0 == r1) goto Ld7
            goto Le5
        Ld7:
            int r11 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r12, r5)
            long r6 = r5.f31269b
            long r6 = androidx.glance.appwidget.protobuf.AbstractC2887j.c(r6)
            r4.e(r6)
            goto Lcc
        Le5:
            return r11
        Le6:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto L10c
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r12 = r5.f31268a
            int r12 = r12 + r11
        Lf4:
            if (r11 >= r12) goto L104
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r11, r5)
            int r0 = r5.f31268a
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2887j.b(r0)
            r4.e(r0)
            goto Lf4
        L104:
            if (r11 != r12) goto L107
            return r11
        L107:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L10c:
            if (r1 != 0) goto L4b1
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r12 = r5.f31268a
            int r12 = androidx.glance.appwidget.protobuf.AbstractC2887j.b(r12)
            r4.e(r12)
        L11d:
            if (r11 >= r3) goto L136
            int r12 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r11, r5)
            int r1 = r5.f31268a
            if (r0 == r1) goto L128
            goto L136
        L128:
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r12, r5)
            int r12 = r5.f31268a
            int r12 = androidx.glance.appwidget.protobuf.AbstractC2887j.b(r12)
            r4.e(r12)
            goto L11d
        L136:
            return r11
        L137:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto L15a
            r0 = r4
            androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
            int r1 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r3 = r5.f31268a
            int r3 = r3 + r1
        L146:
            if (r1 >= r3) goto L152
            int r1 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r7 = r5.f31268a
            r0.e(r7)
            goto L146
        L152:
            if (r1 != r3) goto L155
            goto L162
        L155:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L15a:
            if (r1 != 0) goto L4b1
            r1 = r13
            r2 = r14
            int r1 = androidx.glance.appwidget.protobuf.C2882e.h(r0, r1, r2, r3, r4, r5)
        L162:
            androidx.glance.appwidget.protobuf.z$c r0 = r11.n(r6)
            r2 = 0
            androidx.glance.appwidget.protobuf.m0<?, ?> r11 = r11.f31253m
            r23 = r11
            r18 = r12
            r19 = r17
            r21 = r0
            r22 = r2
            r20 = r4
            androidx.glance.appwidget.protobuf.h0.j(r18, r19, r20, r21, r22, r23)
            return r1
        L179:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto L4b1
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r1 = r5.f31268a
            if (r1 < 0) goto L1d1
            int r2 = r13.length
            int r2 = r2 - r11
            if (r1 > r2) goto L1cc
            if (r1 != 0) goto L192
            androidx.glance.appwidget.protobuf.i$f r1 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
            r4.add(r1)
            goto L19a
        L192:
            androidx.glance.appwidget.protobuf.i$f r2 = androidx.glance.appwidget.protobuf.AbstractC2886i.f(r13, r11, r1)
            r4.add(r2)
        L199:
            int r11 = r11 + r1
        L19a:
            if (r11 >= r3) goto L1cb
            int r1 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r11, r5)
            int r2 = r5.f31268a
            if (r0 == r2) goto L1a5
            goto L1cb
        L1a5:
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r1 = r5.f31268a
            if (r1 < 0) goto L1c6
            int r2 = r13.length
            int r2 = r2 - r11
            if (r1 > r2) goto L1c1
            if (r1 != 0) goto L1b9
            androidx.glance.appwidget.protobuf.i$f r1 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
            r4.add(r1)
            goto L19a
        L1b9:
            androidx.glance.appwidget.protobuf.i$f r2 = androidx.glance.appwidget.protobuf.AbstractC2886i.f(r13, r11, r1)
            r4.add(r2)
            goto L199
        L1c1:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L1c6:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.e()
            throw r11
        L1cb:
            return r11
        L1cc:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L1d1:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.e()
            throw r11
        L1d6:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto L4b1
            androidx.glance.appwidget.protobuf.g0 r11 = r11.p(r6)
            r17 = r11
            r19 = r13
            r20 = r14
            r18 = r0
            r21 = r3
            r22 = r4
            r23 = r5
            int r11 = androidx.glance.appwidget.protobuf.C2882e.d(r17, r18, r19, r20, r21, r22, r23)
            return r11
        L1f2:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L4b1
            r1 = 536870912(0x20000000, double:2.65249474E-315)
            long r1 = r20 & r1
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            java.lang.String r2 = ""
            if (r1 != 0) goto L24a
            int r1 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r3 = r5.f31268a
            if (r3 < 0) goto L245
            if (r3 != 0) goto L210
            r4.add(r2)
            goto L21b
        L210:
            java.lang.String r6 = new java.lang.String
            java.nio.charset.Charset r7 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            r6.<init>(r13, r1, r3, r7)
            r4.add(r6)
        L21a:
            int r1 = r1 + r3
        L21b:
            if (r1 >= r11) goto L244
            int r3 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r6 = r5.f31268a
            if (r0 == r6) goto L226
            goto L244
        L226:
            int r1 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r3, r5)
            int r3 = r5.f31268a
            if (r3 < 0) goto L23f
            if (r3 != 0) goto L234
            r4.add(r2)
            goto L21b
        L234:
            java.lang.String r6 = new java.lang.String
            java.nio.charset.Charset r7 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            r6.<init>(r13, r1, r3, r7)
            r4.add(r6)
            goto L21a
        L23f:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.e()
            throw r11
        L244:
            return r1
        L245:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.e()
            throw r11
        L24a:
            int r1 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r3 = r5.f31268a
            if (r3 < 0) goto L2ab
            if (r3 != 0) goto L258
            r4.add(r2)
            goto L26d
        L258:
            int r6 = r1 + r3
            androidx.glance.appwidget.protobuf.q0$b r7 = androidx.glance.appwidget.protobuf.q0.f31368a
            int r7 = r7.c(r13, r1, r6)
            if (r7 != 0) goto L2a6
            java.lang.String r7 = new java.lang.String
            java.nio.charset.Charset r8 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            r7.<init>(r13, r1, r3, r8)
            r4.add(r7)
        L26c:
            r1 = r6
        L26d:
            if (r1 >= r11) goto L2a5
            int r3 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r6 = r5.f31268a
            if (r0 == r6) goto L278
            goto L2a5
        L278:
            int r1 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r3, r5)
            int r3 = r5.f31268a
            if (r3 < 0) goto L2a0
            if (r3 != 0) goto L286
            r4.add(r2)
            goto L26d
        L286:
            int r6 = r1 + r3
            androidx.glance.appwidget.protobuf.q0$b r7 = androidx.glance.appwidget.protobuf.q0.f31368a
            int r7 = r7.c(r13, r1, r6)
            if (r7 != 0) goto L29b
            java.lang.String r7 = new java.lang.String
            java.nio.charset.Charset r8 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            r7.<init>(r13, r1, r3, r8)
            r4.add(r7)
            goto L26c
        L29b:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.b()
            throw r11
        L2a0:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.e()
            throw r11
        L2a5:
            return r1
        L2a6:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.b()
            throw r11
        L2ab:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.e()
            throw r11
        L2b0:
            r11 = r15
            r5 = r25
            r3 = 0
            if (r1 != r8) goto L2da
            androidx.glance.appwidget.protobuf.f r4 = (androidx.glance.appwidget.protobuf.C2883f) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r0 = r5.f31268a
            int r0 = r0 + r11
        L2bf:
            if (r11 >= r0) goto L2d2
            int r11 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r11, r5)
            long r6 = r5.f31269b
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 == 0) goto L2cd
            r1 = r2
            goto L2ce
        L2cd:
            r1 = r3
        L2ce:
            r4.e(r1)
            goto L2bf
        L2d2:
            if (r11 != r0) goto L2d5
            return r11
        L2d5:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L2da:
            if (r1 != 0) goto L4b1
            androidx.glance.appwidget.protobuf.f r4 = (androidx.glance.appwidget.protobuf.C2883f) r4
            int r1 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r14, r5)
            long r6 = r5.f31269b
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L2ea
            r6 = r2
            goto L2eb
        L2ea:
            r6 = r3
        L2eb:
            r4.e(r6)
        L2ee:
            if (r1 >= r11) goto L30a
            int r6 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r7 = r5.f31268a
            if (r0 == r7) goto L2f9
            goto L30a
        L2f9:
            int r1 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r6, r5)
            long r6 = r5.f31269b
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L305
            r6 = r2
            goto L306
        L305:
            r6 = r3
        L306:
            r4.e(r6)
            goto L2ee
        L30a:
            return r1
        L30b:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L32d
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r0 = r5.f31268a
            int r0 = r0 + r11
        L319:
            if (r11 >= r0) goto L325
            int r1 = androidx.glance.appwidget.protobuf.C2882e.b(r11, r13)
            r4.e(r1)
            int r11 = r11 + 4
            goto L319
        L325:
            if (r11 != r0) goto L328
            return r11
        L328:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L32d:
            if (r1 != r3) goto L4b1
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            int r1 = androidx.glance.appwidget.protobuf.C2882e.b(r14, r13)
            r4.e(r1)
            int r1 = r14 + 4
        L33a:
            if (r1 >= r11) goto L34f
            int r2 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r3 = r5.f31268a
            if (r0 == r3) goto L345
            goto L34f
        L345:
            int r1 = androidx.glance.appwidget.protobuf.C2882e.b(r2, r13)
            r4.e(r1)
            int r1 = r2 + 4
            goto L33a
        L34f:
            return r1
        L350:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L372
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r0 = r5.f31268a
            int r0 = r0 + r11
        L35e:
            if (r11 >= r0) goto L36a
            long r1 = androidx.glance.appwidget.protobuf.C2882e.c(r11, r13)
            r4.e(r1)
            int r11 = r11 + 8
            goto L35e
        L36a:
            if (r11 != r0) goto L36d
            return r11
        L36d:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L372:
            if (r1 != r2) goto L4b1
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            long r1 = androidx.glance.appwidget.protobuf.C2882e.c(r14, r13)
            r4.e(r1)
            int r1 = r14 + 8
        L37f:
            if (r1 >= r11) goto L394
            int r2 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r3 = r5.f31268a
            if (r0 == r3) goto L38a
            goto L394
        L38a:
            long r6 = androidx.glance.appwidget.protobuf.C2882e.c(r2, r13)
            r4.e(r6)
            int r1 = r2 + 8
            goto L37f
        L394:
            return r1
        L395:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L3b7
            androidx.glance.appwidget.protobuf.y r4 = (androidx.glance.appwidget.protobuf.C2901y) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r0 = r5.f31268a
            int r0 = r0 + r11
        L3a3:
            if (r11 >= r0) goto L3af
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r11, r5)
            int r1 = r5.f31268a
            r4.e(r1)
            goto L3a3
        L3af:
            if (r11 != r0) goto L3b2
            return r11
        L3b2:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L3b7:
            if (r1 != 0) goto L4b1
            r20 = r11
            r18 = r13
            r19 = r14
            r17 = r0
            r21 = r4
            r22 = r5
            int r11 = androidx.glance.appwidget.protobuf.C2882e.h(r17, r18, r19, r20, r21, r22)
            return r11
        L3ca:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L3ec
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r0 = r5.f31268a
            int r0 = r0 + r11
        L3d8:
            if (r11 >= r0) goto L3e4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r11, r5)
            long r1 = r5.f31269b
            r4.e(r1)
            goto L3d8
        L3e4:
            if (r11 != r0) goto L3e7
            return r11
        L3e7:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L3ec:
            if (r1 != 0) goto L4b1
            androidx.glance.appwidget.protobuf.I r4 = (androidx.glance.appwidget.protobuf.I) r4
            int r1 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r14, r5)
            long r2 = r5.f31269b
            r4.e(r2)
        L3f9:
            if (r1 >= r11) goto L40e
            int r2 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r3 = r5.f31268a
            if (r0 == r3) goto L404
            goto L40e
        L404:
            int r1 = androidx.glance.appwidget.protobuf.C2882e.i(r13, r2, r5)
            long r2 = r5.f31269b
            r4.e(r2)
            goto L3f9
        L40e:
            return r1
        L40f:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L435
            androidx.glance.appwidget.protobuf.v r4 = (androidx.glance.appwidget.protobuf.C2898v) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r0 = r5.f31268a
            int r0 = r0 + r11
        L41d:
            if (r11 >= r0) goto L42d
            int r1 = androidx.glance.appwidget.protobuf.C2882e.b(r11, r13)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r4.e(r1)
            int r11 = r11 + 4
            goto L41d
        L42d:
            if (r11 != r0) goto L430
            return r11
        L430:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L435:
            if (r1 != r3) goto L4b1
            androidx.glance.appwidget.protobuf.v r4 = (androidx.glance.appwidget.protobuf.C2898v) r4
            int r1 = androidx.glance.appwidget.protobuf.C2882e.b(r14, r13)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r4.e(r1)
            int r1 = r14 + 4
        L446:
            if (r1 >= r11) goto L45f
            int r2 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r3 = r5.f31268a
            if (r0 == r3) goto L451
            goto L45f
        L451:
            int r1 = androidx.glance.appwidget.protobuf.C2882e.b(r2, r13)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r4.e(r1)
            int r1 = r2 + 4
            goto L446
        L45f:
            return r1
        L460:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L486
            androidx.glance.appwidget.protobuf.n r4 = (androidx.glance.appwidget.protobuf.C2891n) r4
            int r11 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r14, r5)
            int r0 = r5.f31268a
            int r0 = r0 + r11
        L46e:
            if (r11 >= r0) goto L47e
            long r1 = androidx.glance.appwidget.protobuf.C2882e.c(r11, r13)
            double r1 = java.lang.Double.longBitsToDouble(r1)
            r4.e(r1)
            int r11 = r11 + 8
            goto L46e
        L47e:
            if (r11 != r0) goto L481
            return r11
        L481:
            androidx.glance.appwidget.protobuf.A r11 = androidx.glance.appwidget.protobuf.A.g()
            throw r11
        L486:
            if (r1 != r2) goto L4b1
            androidx.glance.appwidget.protobuf.n r4 = (androidx.glance.appwidget.protobuf.C2891n) r4
            long r1 = androidx.glance.appwidget.protobuf.C2882e.c(r14, r13)
            double r1 = java.lang.Double.longBitsToDouble(r1)
            r4.e(r1)
            int r1 = r14 + 8
        L497:
            if (r1 >= r11) goto L4b0
            int r2 = androidx.glance.appwidget.protobuf.C2882e.g(r13, r1, r5)
            int r3 = r5.f31268a
            if (r0 == r3) goto L4a2
            goto L4b0
        L4a2:
            long r6 = androidx.glance.appwidget.protobuf.C2882e.c(r2, r13)
            double r6 = java.lang.Double.longBitsToDouble(r6)
            r4.e(r6)
            int r1 = r2 + 8
            goto L497
        L4b0:
            return r1
        L4b1:
            return r14
    }

    public final void J(java.lang.Object r1, long r2, androidx.glance.appwidget.protobuf.C2888k r4, androidx.glance.appwidget.protobuf.g0 r5, androidx.glance.appwidget.protobuf.C2893p r6) throws java.io.IOException {
            r0 = this;
            androidx.glance.appwidget.protobuf.F r0 = r0.l
            androidx.glance.appwidget.protobuf.z$e r0 = r0.a(r2, r1)
            int r1 = r4.f31332b
            r2 = r1 & 7
            r3 = 3
            if (r2 != r3) goto L30
        Ld:
            java.lang.Object r2 = r5.d()
            r4.b(r2, r5, r6)
            r5.b(r2)
            r0.add(r2)
            androidx.glance.appwidget.protobuf.j r2 = r4.f31331a
            boolean r3 = r2.e()
            if (r3 != 0) goto L2f
            int r3 = r4.f31334d
            if (r3 == 0) goto L27
            goto L2f
        L27:
            int r2 = r2.w()
            if (r2 == r1) goto Ld
            r4.f31334d = r2
        L2f:
            return
        L30:
            androidx.glance.appwidget.protobuf.A$a r0 = androidx.glance.appwidget.protobuf.A.c()
            throw r0
    }

    public final void K(java.lang.Object r3, int r4, androidx.glance.appwidget.protobuf.C2888k r5, androidx.glance.appwidget.protobuf.g0 r6, androidx.glance.appwidget.protobuf.C2893p r7) throws java.io.IOException {
            r2 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r0
            long r0 = (long) r4
            androidx.glance.appwidget.protobuf.F r2 = r2.l
            androidx.glance.appwidget.protobuf.z$e r2 = r2.a(r0, r3)
            int r3 = r5.f31332b
            r4 = r3 & 7
            r0 = 2
            if (r4 != r0) goto L35
        L12:
            java.lang.Object r4 = r6.d()
            r5.c(r4, r6, r7)
            r6.b(r4)
            r2.add(r4)
            androidx.glance.appwidget.protobuf.j r4 = r5.f31331a
            boolean r0 = r4.e()
            if (r0 != 0) goto L34
            int r0 = r5.f31334d
            if (r0 == 0) goto L2c
            goto L34
        L2c:
            int r4 = r4.w()
            if (r4 == r3) goto L12
            r5.f31334d = r4
        L34:
            return
        L35:
            androidx.glance.appwidget.protobuf.A$a r2 = androidx.glance.appwidget.protobuf.A.c()
            throw r2
    }

    public final void L(int r4, androidx.glance.appwidget.protobuf.C2888k r5, java.lang.Object r6) throws java.io.IOException {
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
            r5.v(r1)
            androidx.glance.appwidget.protobuf.j r5 = r5.f31331a
            java.lang.String r5 = r5.v()
            androidx.glance.appwidget.protobuf.p0.p(r3, r6, r5)
            return
        L1e:
            boolean r3 = r3.f31248g
            if (r3 == 0) goto L32
            r3 = r4 & r2
            long r3 = (long) r3
            r5.v(r1)
            androidx.glance.appwidget.protobuf.j r5 = r5.f31331a
            java.lang.String r5 = r5.u()
            androidx.glance.appwidget.protobuf.p0.p(r3, r6, r5)
            return
        L32:
            r3 = r4 & r2
            long r3 = (long) r3
            androidx.glance.appwidget.protobuf.i r5 = r5.e()
            androidx.glance.appwidget.protobuf.p0.p(r3, r6, r5)
            return
    }

    public final void M(int r5, androidx.glance.appwidget.protobuf.C2888k r6, java.lang.Object r7) throws java.io.IOException {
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
            androidx.glance.appwidget.protobuf.F r4 = r4.l
            if (r0 == 0) goto L1b
            r5 = r5 & r3
            long r0 = (long) r5
            androidx.glance.appwidget.protobuf.z$e r4 = r4.a(r0, r7)
            r6.r(r4, r2)
            return
        L1b:
            r5 = r5 & r3
            long r2 = (long) r5
            androidx.glance.appwidget.protobuf.z$e r4 = r4.a(r2, r7)
            r6.r(r4, r1)
            return
    }

    public final void O(int r5, java.lang.Object r6) {
            r4 = this;
            int r5 = r5 + 2
            int[] r4 = r4.f31242a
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
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r5 = r5.g(r0, r6)
            r4 = r4 | r5
            androidx.glance.appwidget.protobuf.p0.n(r4, r0, r6)
            return
    }

    public final void P(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f31242a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            androidx.glance.appwidget.protobuf.p0.n(r3, r0, r5)
            return
    }

    public final int Q(int r5, int r6) {
            r4 = this;
            int[] r4 = r4.f31242a
            int r0 = r4.length
            int r0 = r0 / 3
            int r0 = r0 + (-1)
        L7:
            if (r6 > r0) goto L1e
            int r1 = r0 + r6
            int r1 = r1 >>> 1
            int r2 = r1 * 3
            r3 = r4[r2]
            if (r5 != r3) goto L14
            return r2
        L14:
            if (r5 >= r3) goto L1a
            int r1 = r1 + (-1)
            r0 = r1
            goto L7
        L1a:
            int r1 = r1 + 1
            r6 = r1
            goto L7
        L1e:
            r4 = -1
            return r4
    }

    public final void R(T r4, int r5, java.lang.Object r6) {
            r3 = this;
            sun.misc.Unsafe r0 = androidx.glance.appwidget.protobuf.V.f31241q
            int r1 = r3.U(r5)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            r0.putObject(r4, r1, r6)
            r3.O(r5, r4)
            return
    }

    public final void S(int r4, int r5, java.lang.Object r6, java.lang.Object r7) {
            r3 = this;
            sun.misc.Unsafe r0 = androidx.glance.appwidget.protobuf.V.f31241q
            int r1 = r3.U(r5)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            r0.putObject(r6, r1, r7)
            r3.P(r4, r5, r6)
            return
    }

    public final int U(int r1) {
            r0 = this;
            int r1 = r1 + 1
            int[] r0 = r0.f31242a
            r0 = r0[r1]
            return r0
    }

    public final void V(T r25, androidx.glance.appwidget.protobuf.t0 r26) throws java.io.IOException {
            r24 = this;
            r0 = r24
            r1 = r25
            r6 = r26
            boolean r2 = r0.f31247f
            androidx.glance.appwidget.protobuf.q<?> r7 = r0.f31254n
            if (r2 == 0) goto L24
            androidx.glance.appwidget.protobuf.t r2 = r7.c(r1)
            androidx.glance.appwidget.protobuf.i0 r3 = r2.f31373a
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L24
            java.util.Iterator r2 = r2.f()
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            r9 = r2
            goto L25
        L24:
            r9 = 0
        L25:
            int[] r10 = r0.f31242a
            int r11 = r10.length
            sun.misc.Unsafe r12 = androidx.glance.appwidget.protobuf.V.f31241q
            r2 = 0
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = 0
        L2f:
            if (r2 >= r11) goto L5a6
            int r5 = r0.U(r2)
            r15 = r10[r2]
            r16 = 0
            int r8 = T(r5)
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
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.glance.appwidget.protobuf.g0 r8 = r0.p(r2)
            r13 = r6
            androidx.glance.appwidget.protobuf.m r13 = (androidx.glance.appwidget.protobuf.C2890m) r13
            r13.b(r15, r5, r8)
            goto L85
        L9e:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = E(r13, r1)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            long r21 = r13 << r19
            long r13 = r13 >> r20
            long r13 = r21 ^ r13
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.B(r15, r13)
            goto L85
        Lb7:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = D(r13, r1)
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            int r13 = r5 << 1
            int r5 = r5 >> 31
            r5 = r5 ^ r13
            androidx.glance.appwidget.protobuf.l r8 = r8.f31345a
            r8.z(r15, r5)
            goto L85
        Lcf:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = E(r13, r1)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.q(r15, r13)
            goto L85
        Le2:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = D(r13, r1)
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            androidx.glance.appwidget.protobuf.l r8 = r8.f31345a
            r8.o(r15, r5)
            goto L85
        Lf5:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = D(r13, r1)
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            androidx.glance.appwidget.protobuf.l r8 = r8.f31345a
            r8.s(r15, r5)
            goto L85
        L109:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = D(r13, r1)
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            androidx.glance.appwidget.protobuf.l r8 = r8.f31345a
            r8.z(r15, r5)
            goto L85
        L11d:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.glance.appwidget.protobuf.i r5 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r5
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            r8.a(r15, r5)
            goto L85
        L131:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.glance.appwidget.protobuf.g0 r8 = r0.p(r2)
            r13 = r6
            androidx.glance.appwidget.protobuf.m r13 = (androidx.glance.appwidget.protobuf.C2890m) r13
            androidx.glance.appwidget.protobuf.l r13 = r13.f31345a
            androidx.glance.appwidget.protobuf.S r5 = (androidx.glance.appwidget.protobuf.S) r5
            r13.u(r15, r5, r8)
            goto L85
        L14b:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r12.getObject(r1, r13)
            X(r15, r5, r6)
            goto L85
        L15a:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r5.i(r13, r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            androidx.glance.appwidget.protobuf.l r8 = r8.f31345a
            r8.m(r15, r5)
            goto L85
        L176:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = D(r13, r1)
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            androidx.glance.appwidget.protobuf.l r8 = r8.f31345a
            r8.o(r15, r5)
            goto L85
        L18a:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = E(r13, r1)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.q(r15, r13)
            goto L85
        L19e:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            int r5 = D(r13, r1)
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            androidx.glance.appwidget.protobuf.l r8 = r8.f31345a
            r8.s(r15, r5)
            goto L85
        L1b2:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = E(r13, r1)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.B(r15, r13)
            goto L85
        L1c6:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            long r13 = E(r13, r1)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.B(r15, r13)
            goto L85
        L1da:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r5.i(r13, r1)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r8 = r6
            androidx.glance.appwidget.protobuf.m r8 = (androidx.glance.appwidget.protobuf.C2890m) r8
            androidx.glance.appwidget.protobuf.l r8 = r8.f31345a
            r8.getClass()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r8.o(r15, r5)
            goto L85
        L1fd:
            boolean r5 = r0.u(r15, r2, r1)
            if (r5 == 0) goto L85
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r5.i(r13, r1)
            java.lang.Double r5 = (java.lang.Double) r5
            double r13 = r5.doubleValue()
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.getClass()
            long r13 = java.lang.Double.doubleToRawLongBits(r13)
            r5.q(r15, r13)
            goto L85
        L220:
            java.lang.Object r5 = r12.getObject(r1, r13)
            r0.W(r6, r15, r5, r2)
            goto L85
        L229:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.g0 r13 = r0.p(r2)
            androidx.glance.appwidget.protobuf.h0.u(r5, r8, r6, r13)
            goto L85
        L23a:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r15 = r19
            androidx.glance.appwidget.protobuf.h0.B(r5, r8, r6, r15)
            goto L85
        L249:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.A(r5, r8, r6, r15)
            goto L85
        L258:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.z(r5, r8, r6, r15)
            goto L85
        L267:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.y(r5, r8, r6, r15)
            goto L85
        L276:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.q(r5, r8, r6, r15)
            goto L85
        L285:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.D(r5, r8, r6, r15)
            goto L85
        L294:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.n(r5, r8, r6, r15)
            goto L85
        L2a3:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.r(r5, r8, r6, r15)
            goto L85
        L2b2:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.s(r5, r8, r6, r15)
            goto L85
        L2c1:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.v(r5, r8, r6, r15)
            goto L85
        L2d0:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.E(r5, r8, r6, r15)
            goto L85
        L2df:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.w(r5, r8, r6, r15)
            goto L85
        L2ee:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.t(r5, r8, r6, r15)
            goto L85
        L2fd:
            r15 = r19
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.p(r5, r8, r6, r15)
            goto L85
        L30c:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r15 = 0
            androidx.glance.appwidget.protobuf.h0.B(r5, r8, r6, r15)
        L318:
            r17 = r15
            goto L5a2
        L31c:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.A(r5, r8, r6, r15)
            goto L318
        L329:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.z(r5, r8, r6, r15)
            goto L318
        L336:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.y(r5, r8, r6, r15)
            goto L318
        L343:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.q(r5, r8, r6, r15)
            goto L318
        L350:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.D(r5, r8, r6, r15)
            goto L318
        L35d:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.o(r5, r8, r6)
            goto L85
        L36a:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.g0 r13 = r0.p(r2)
            androidx.glance.appwidget.protobuf.h0.x(r5, r8, r6, r13)
            goto L85
        L37b:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.C(r5, r8, r6)
            goto L85
        L388:
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r15 = 0
            androidx.glance.appwidget.protobuf.h0.n(r5, r8, r6, r15)
            goto L318
        L395:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.r(r5, r8, r6, r15)
            goto L318
        L3a3:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.s(r5, r8, r6, r15)
            goto L318
        L3b1:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.v(r5, r8, r6, r15)
            goto L318
        L3bf:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.E(r5, r8, r6, r15)
            goto L318
        L3cd:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.w(r5, r8, r6, r15)
            goto L318
        L3db:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.t(r5, r8, r6, r15)
            goto L318
        L3e9:
            r15 = 0
            r5 = r10[r2]
            java.lang.Object r8 = r12.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            androidx.glance.appwidget.protobuf.h0.p(r5, r8, r6, r15)
            goto L318
        L3f7:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a2
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.glance.appwidget.protobuf.g0 r8 = r0.p(r2)
            r13 = r6
            androidx.glance.appwidget.protobuf.m r13 = (androidx.glance.appwidget.protobuf.C2890m) r13
            r13.b(r15, r5, r8)
            goto L5a2
        L40f:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.glance.appwidget.protobuf.m r0 = (androidx.glance.appwidget.protobuf.C2890m) r0
            r19 = 1
            long r21 = r13 << r19
            long r13 = r13 >> r20
            long r13 = r21 ^ r13
            androidx.glance.appwidget.protobuf.l r0 = r0.f31345a
            r0.B(r15, r13)
        L42b:
            r0 = r24
            goto L5a2
        L42f:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            int r8 = r0 << 1
            int r0 = r0 >> 31
            r0 = r0 ^ r8
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.z(r15, r0)
            goto L42b
        L449:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.glance.appwidget.protobuf.m r0 = (androidx.glance.appwidget.protobuf.C2890m) r0
            androidx.glance.appwidget.protobuf.l r0 = r0.f31345a
            r0.q(r15, r13)
            goto L42b
        L45e:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.o(r15, r0)
            goto L42b
        L473:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.s(r15, r0)
            goto L42b
        L488:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.z(r15, r0)
            goto L42b
        L49d:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            java.lang.Object r0 = r12.getObject(r1, r13)
            androidx.glance.appwidget.protobuf.i r0 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r0
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            r5.a(r15, r0)
            goto L42b
        L4b3:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a2
            java.lang.Object r5 = r12.getObject(r1, r13)
            androidx.glance.appwidget.protobuf.g0 r8 = r0.p(r2)
            r13 = r6
            androidx.glance.appwidget.protobuf.m r13 = (androidx.glance.appwidget.protobuf.C2890m) r13
            androidx.glance.appwidget.protobuf.l r13 = r13.f31345a
            androidx.glance.appwidget.protobuf.S r5 = (androidx.glance.appwidget.protobuf.S) r5
            r13.u(r15, r5, r8)
            goto L5a2
        L4cf:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            java.lang.Object r0 = r12.getObject(r1, r13)
            X(r15, r0, r6)
            goto L42b
        L4e0:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            boolean r0 = r0.c(r13, r1)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.m(r15, r0)
            goto L42b
        L4f8:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.o(r15, r0)
            goto L42b
        L50e:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.glance.appwidget.protobuf.m r0 = (androidx.glance.appwidget.protobuf.C2890m) r0
            androidx.glance.appwidget.protobuf.l r0 = r0.f31345a
            r0.q(r15, r13)
            goto L42b
        L524:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            int r0 = r12.getInt(r1, r13)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.s(r15, r0)
            goto L42b
        L53a:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.glance.appwidget.protobuf.m r0 = (androidx.glance.appwidget.protobuf.C2890m) r0
            androidx.glance.appwidget.protobuf.l r0 = r0.f31345a
            r0.B(r15, r13)
            goto L42b
        L550:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            long r13 = r12.getLong(r1, r13)
            r0 = r6
            androidx.glance.appwidget.protobuf.m r0 = (androidx.glance.appwidget.protobuf.C2890m) r0
            androidx.glance.appwidget.protobuf.l r0 = r0.f31345a
            r0.B(r15, r13)
            goto L42b
        L566:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L42b
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            float r0 = r0.f(r13, r1)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.getClass()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r5.o(r15, r0)
            goto L42b
        L585:
            r17 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a2
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            double r13 = r5.e(r13, r1)
            r5 = r6
            androidx.glance.appwidget.protobuf.m r5 = (androidx.glance.appwidget.protobuf.C2890m) r5
            androidx.glance.appwidget.protobuf.l r5 = r5.f31345a
            r5.getClass()
            long r13 = java.lang.Double.doubleToRawLongBits(r13)
            r5.q(r15, r13)
        L5a2:
            int r2 = r2 + 3
            goto L2f
        L5a6:
            r16 = 0
            if (r9 != 0) goto L5b4
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r0.f31253m
            androidx.glance.appwidget.protobuf.n0 r1 = r0.g(r1)
            r0.r(r1, r6)
            return
        L5b4:
            r7.j(r9)
            throw r16
    }

    public final <K, V> void W(androidx.glance.appwidget.protobuf.t0 r1, int r2, java.lang.Object r3, int r4) throws java.io.IOException {
            r0 = this;
            if (r3 == 0) goto L37
            java.lang.Object r4 = r0.o(r4)
            androidx.glance.appwidget.protobuf.M r0 = r0.f31255o
            r0.b(r4)
            androidx.glance.appwidget.protobuf.L r0 = r0.d(r3)
            androidx.glance.appwidget.protobuf.m r1 = (androidx.glance.appwidget.protobuf.C2890m) r1
            androidx.glance.appwidget.protobuf.l r1 = r1.f31345a
            r1.getClass()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r3 = r0.hasNext()
            if (r3 != 0) goto L25
            goto L37
        L25:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r3 = 2
            r1.y(r2, r3)
            r0.getKey()
            r0.getValue()
            r0 = 0
            throw r0
        L37:
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void a(T r11, T r12) {
            r10 = this;
            l(r11)
            r12.getClass()
            r0 = 0
        L7:
            int[] r1 = r10.f31242a
            int r2 = r1.length
            if (r0 >= r2) goto L1b6
            int r2 = r10.U(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            long r6 = (long) r3
            r1 = r1[r0]
            int r2 = T(r2)
            switch(r2) {
                case 0: goto L19e;
                case 1: goto L18a;
                case 2: goto L176;
                case 3: goto L162;
                case 4: goto L14e;
                case 5: goto L13a;
                case 6: goto L126;
                case 7: goto L112;
                case 8: goto Lfe;
                case 9: goto Lf9;
                case 10: goto Le5;
                case 11: goto Ld1;
                case 12: goto Lbd;
                case 13: goto La9;
                case 14: goto L95;
                case 15: goto L82;
                case 16: goto L6f;
                case 17: goto L6b;
                case 18: goto L65;
                case 19: goto L65;
                case 20: goto L65;
                case 21: goto L65;
                case 22: goto L65;
                case 23: goto L65;
                case 24: goto L65;
                case 25: goto L65;
                case 26: goto L65;
                case 27: goto L65;
                case 28: goto L65;
                case 29: goto L65;
                case 30: goto L65;
                case 31: goto L65;
                case 32: goto L65;
                case 33: goto L65;
                case 34: goto L65;
                case 35: goto L65;
                case 36: goto L65;
                case 37: goto L65;
                case 38: goto L65;
                case 39: goto L65;
                case 40: goto L65;
                case 41: goto L65;
                case 42: goto L65;
                case 43: goto L65;
                case 44: goto L65;
                case 45: goto L65;
                case 46: goto L65;
                case 47: goto L65;
                case 48: goto L65;
                case 49: goto L65;
                case 50: goto L4f;
                case 51: goto L3c;
                case 52: goto L3c;
                case 53: goto L3c;
                case 54: goto L3c;
                case 55: goto L3c;
                case 56: goto L3c;
                case 57: goto L3c;
                case 58: goto L3c;
                case 59: goto L3c;
                case 60: goto L38;
                case 61: goto L25;
                case 62: goto L25;
                case 63: goto L25;
                case 64: goto L25;
                case 65: goto L25;
                case 66: goto L25;
                case 67: goto L25;
                case 68: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L22
        L1f:
            r10.y(r11, r0, r12)
        L22:
            r5 = r11
            goto L1b1
        L25:
            boolean r2 = r10.u(r1, r0, r12)
            if (r2 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r2 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r2 = r2.i(r6, r12)
            androidx.glance.appwidget.protobuf.p0.p(r6, r11, r2)
            r10.P(r1, r0, r11)
            goto L22
        L38:
            r10.y(r11, r0, r12)
            goto L22
        L3c:
            boolean r2 = r10.u(r1, r0, r12)
            if (r2 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r2 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r2 = r2.i(r6, r12)
            androidx.glance.appwidget.protobuf.p0.p(r6, r11, r2)
            r10.P(r1, r0, r11)
            goto L22
        L4f:
            java.lang.Class<?> r1 = androidx.glance.appwidget.protobuf.h0.f31285a
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r2 = r1.i(r6, r11)
            java.lang.Object r1 = r1.i(r6, r12)
            androidx.glance.appwidget.protobuf.M r3 = r10.f31255o
            androidx.glance.appwidget.protobuf.L r1 = r3.a(r2, r1)
            androidx.glance.appwidget.protobuf.p0.p(r6, r11, r1)
            goto L22
        L65:
            androidx.glance.appwidget.protobuf.F r1 = r10.l
            r1.b(r6, r11, r12)
            goto L22
        L6b:
            r10.x(r11, r0, r12)
            goto L22
        L6f:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r1 = r1.h(r6, r12)
            androidx.glance.appwidget.protobuf.p0.o(r11, r6, r1)
            r10.O(r0, r11)
            goto L22
        L82:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r1 = r1.g(r6, r12)
            androidx.glance.appwidget.protobuf.p0.n(r1, r6, r11)
            r10.O(r0, r11)
            goto L22
        L95:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r1 = r1.h(r6, r12)
            androidx.glance.appwidget.protobuf.p0.o(r11, r6, r1)
            r10.O(r0, r11)
            goto L22
        La9:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r1 = r1.g(r6, r12)
            androidx.glance.appwidget.protobuf.p0.n(r1, r6, r11)
            r10.O(r0, r11)
            goto L22
        Lbd:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r1 = r1.g(r6, r12)
            androidx.glance.appwidget.protobuf.p0.n(r1, r6, r11)
            r10.O(r0, r11)
            goto L22
        Ld1:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r1 = r1.g(r6, r12)
            androidx.glance.appwidget.protobuf.p0.n(r1, r6, r11)
            r10.O(r0, r11)
            goto L22
        Le5:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r1 = r1.i(r6, r12)
            androidx.glance.appwidget.protobuf.p0.p(r6, r11, r1)
            r10.O(r0, r11)
            goto L22
        Lf9:
            r10.x(r11, r0, r12)
            goto L22
        Lfe:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r1 = r1.i(r6, r12)
            androidx.glance.appwidget.protobuf.p0.p(r6, r11, r1)
            r10.O(r0, r11)
            goto L22
        L112:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            boolean r2 = r1.c(r6, r12)
            r1.k(r2, r6, r11)
            r10.O(r0, r11)
            goto L22
        L126:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r1 = r1.g(r6, r12)
            androidx.glance.appwidget.protobuf.p0.n(r1, r6, r11)
            r10.O(r0, r11)
            goto L22
        L13a:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r1 = r1.h(r6, r12)
            androidx.glance.appwidget.protobuf.p0.o(r11, r6, r1)
            r10.O(r0, r11)
            goto L22
        L14e:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r1 = r1.g(r6, r12)
            androidx.glance.appwidget.protobuf.p0.n(r1, r6, r11)
            r10.O(r0, r11)
            goto L22
        L162:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r1 = r1.h(r6, r12)
            androidx.glance.appwidget.protobuf.p0.o(r11, r6, r1)
            r10.O(r0, r11)
            goto L22
        L176:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r1 = r1.h(r6, r12)
            androidx.glance.appwidget.protobuf.p0.o(r11, r6, r1)
            r10.O(r0, r11)
            goto L22
        L18a:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c
            float r2 = r1.f(r6, r12)
            r1.n(r11, r6, r2)
            r10.O(r0, r11)
            goto L22
        L19e:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L22
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            double r8 = r4.e(r6, r12)
            r5 = r11
            r4.m(r5, r6, r8)
            r10.O(r0, r5)
        L1b1:
            int r0 = r0 + 3
            r11 = r5
            goto L7
        L1b6:
            r5 = r11
            java.lang.Class<?> r11 = androidx.glance.appwidget.protobuf.h0.f31285a
            androidx.glance.appwidget.protobuf.m0<?, ?> r11 = r10.f31253m
            androidx.glance.appwidget.protobuf.n0 r0 = r11.g(r5)
            androidx.glance.appwidget.protobuf.n0 r1 = r11.g(r12)
            androidx.glance.appwidget.protobuf.n0 r0 = r11.k(r0, r1)
            r11.o(r5, r0)
            boolean r11 = r10.f31247f
            if (r11 == 0) goto L1d3
            androidx.glance.appwidget.protobuf.q<?> r10 = r10.f31254n
            androidx.glance.appwidget.protobuf.h0.k(r10, r5, r12)
        L1d3:
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void b(T r9) {
            r8 = this;
            boolean r0 = t(r9)
            if (r0 != 0) goto L8
            goto L8f
        L8:
            boolean r0 = r9 instanceof androidx.glance.appwidget.protobuf.AbstractC2900x
            r1 = 0
            if (r0 == 0) goto L1b
            r0 = r9
            androidx.glance.appwidget.protobuf.x r0 = (androidx.glance.appwidget.protobuf.AbstractC2900x) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.g(r2)
            r0.memoizedHashCode = r1
            r0.n()
        L1b:
            int[] r0 = r8.f31242a
            int r2 = r0.length
        L1e:
            if (r1 >= r2) goto L81
            int r3 = r8.U(r1)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            long r4 = (long) r4
            int r3 = T(r3)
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
            sun.misc.Unsafe r3 = androidx.glance.appwidget.protobuf.V.f31241q
            java.lang.Object r6 = r3.getObject(r9, r4)
            if (r6 == 0) goto L7e
            androidx.glance.appwidget.protobuf.M r7 = r8.f31255o
            java.lang.Object r6 = r7.e(r6)
            r3.putObject(r9, r4, r6)
            goto L7e
        L4f:
            androidx.glance.appwidget.protobuf.F r3 = r8.l
            r3.c(r4, r9)
            goto L7e
        L55:
            r3 = r0[r1]
            boolean r3 = r8.u(r3, r1, r9)
            if (r3 == 0) goto L7e
            androidx.glance.appwidget.protobuf.g0 r3 = r8.p(r1)
            sun.misc.Unsafe r6 = androidx.glance.appwidget.protobuf.V.f31241q
            java.lang.Object r4 = r6.getObject(r9, r4)
            r3.b(r4)
            goto L7e
        L6b:
            boolean r3 = r8.r(r1, r9)
            if (r3 == 0) goto L7e
            androidx.glance.appwidget.protobuf.g0 r3 = r8.p(r1)
            sun.misc.Unsafe r6 = androidx.glance.appwidget.protobuf.V.f31241q
            java.lang.Object r4 = r6.getObject(r9, r4)
            r3.b(r4)
        L7e:
            int r1 = r1 + 3
            goto L1e
        L81:
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r8.f31253m
            r0.j(r9)
            boolean r0 = r8.f31247f
            if (r0 == 0) goto L8f
            androidx.glance.appwidget.protobuf.q<?> r8 = r8.f31254n
            r8.f(r9)
        L8f:
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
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
            int r4 = r0.f31250i
            r5 = 1
            if (r8 >= r4) goto Leb
            int[] r4 = r0.f31249h
            r4 = r4[r8]
            int[] r9 = r0.f31242a
            r10 = r9[r4]
            int r11 = r0.U(r4)
            int r12 = r4 + 2
            r9 = r9[r12]
            r12 = r9 & r6
            int r9 = r9 >>> 20
            int r5 = r5 << r9
            if (r12 == r2) goto L34
            if (r12 == r6) goto L30
            sun.misc.Unsafe r2 = androidx.glance.appwidget.protobuf.V.f31241q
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
            boolean r9 = r0.s(r1, r2, r3, r4, r5)
            if (r9 != 0) goto L45
            goto Le4
        L45:
            int r9 = T(r11)
            r12 = 9
            if (r9 == r12) goto Lcb
            r12 = 17
            if (r9 == r12) goto Lcb
            r5 = 27
            if (r9 == r5) goto La0
            r5 = 60
            if (r9 == r5) goto L86
            r5 = 68
            if (r9 == r5) goto L86
            r5 = 49
            if (r9 == r5) goto La0
            r5 = 50
            if (r9 == r5) goto L67
            goto Le5
        L67:
            r5 = r11 & r6
            long r9 = (long) r5
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r5.i(r9, r1)
            androidx.glance.appwidget.protobuf.M r9 = r0.f31255o
            androidx.glance.appwidget.protobuf.L r5 = r9.d(r5)
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L7d
            goto Le5
        L7d:
            java.lang.Object r0 = r0.o(r2)
            r9.b(r0)
            r0 = 0
            throw r0
        L86:
            boolean r5 = r0.u(r10, r2, r1)
            if (r5 == 0) goto Le5
            androidx.glance.appwidget.protobuf.g0 r2 = r0.p(r2)
            r5 = r11 & r6
            long r9 = (long) r5
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r5.i(r9, r1)
            boolean r2 = r2.c(r5)
            if (r2 != 0) goto Le5
            goto Le4
        La0:
            r5 = r11 & r6
            long r9 = (long) r5
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r5.i(r9, r1)
            java.util.List r5 = (java.util.List) r5
            boolean r9 = r5.isEmpty()
            if (r9 == 0) goto Lb2
            goto Le5
        Lb2:
            androidx.glance.appwidget.protobuf.g0 r2 = r0.p(r2)
            r9 = r7
        Lb7:
            int r10 = r5.size()
            if (r9 >= r10) goto Le5
            java.lang.Object r10 = r5.get(r9)
            boolean r10 = r2.c(r10)
            if (r10 != 0) goto Lc8
            goto Le4
        Lc8:
            int r9 = r9 + 1
            goto Lb7
        Lcb:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto Le5
            androidx.glance.appwidget.protobuf.g0 r2 = r0.p(r2)
            r5 = r11 & r6
            long r9 = (long) r5
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r5.i(r9, r1)
            boolean r2 = r2.c(r5)
            if (r2 != 0) goto Le5
        Le4:
            return r7
        Le5:
            int r8 = r8 + 1
            r2 = r3
            r3 = r4
            goto Lb
        Leb:
            boolean r2 = r0.f31247f
            if (r2 == 0) goto Lf8
            androidx.glance.appwidget.protobuf.q<?> r0 = r0.f31254n
            androidx.glance.appwidget.protobuf.t r0 = r0.c(r1)
            r0.d()
        Lf8:
            return r5
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final T d() {
            r1 = this;
            androidx.glance.appwidget.protobuf.X r0 = r1.f31252k
            androidx.glance.appwidget.protobuf.S r1 = r1.f31246e
            androidx.glance.appwidget.protobuf.x r1 = r0.a(r1)
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void e(java.lang.Object r7, androidx.glance.appwidget.protobuf.C2888k r8, androidx.glance.appwidget.protobuf.C2893p r9) throws java.io.IOException {
            r6 = this;
            r9.getClass()
            l(r7)
            androidx.glance.appwidget.protobuf.m0<?, ?> r1 = r6.f31253m
            androidx.glance.appwidget.protobuf.q<?> r2 = r6.f31254n
            r0 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            r0.v(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void f(T r19, androidx.glance.appwidget.protobuf.t0 r20) throws java.io.IOException {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r2
            androidx.glance.appwidget.protobuf.m r3 = (androidx.glance.appwidget.protobuf.C2890m) r3
            r3.getClass()
            androidx.glance.appwidget.protobuf.t0$a r4 = androidx.glance.appwidget.protobuf.t0.a.ASCENDING
            androidx.glance.appwidget.protobuf.t0$a r5 = androidx.glance.appwidget.protobuf.t0.a.DESCENDING
            if (r4 != r5) goto L600
            androidx.glance.appwidget.protobuf.m0<?, ?> r4 = r0.f31253m
            androidx.glance.appwidget.protobuf.n0 r5 = r4.g(r1)
            r4.r(r5, r2)
            boolean r4 = r0.f31247f
            androidx.glance.appwidget.protobuf.q<?> r5 = r0.f31254n
            r6 = 0
            if (r4 == 0) goto L6e
            androidx.glance.appwidget.protobuf.t r4 = r5.c(r1)
            androidx.glance.appwidget.protobuf.i0 r7 = r4.f31373a
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L6e
            androidx.glance.appwidget.protobuf.i0 r7 = r4.f31373a
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L3b
            java.util.Iterator r4 = java.util.Collections.emptyIterator()
            goto L67
        L3b:
            boolean r4 = r4.f31375c
            if (r4 == 0) goto L56
            androidx.glance.appwidget.protobuf.C$b r4 = new androidx.glance.appwidget.protobuf.C$b
            androidx.glance.appwidget.protobuf.j0<K, V>$b r8 = r7.f31318f
            if (r8 != 0) goto L4c
            androidx.glance.appwidget.protobuf.j0$b r8 = new androidx.glance.appwidget.protobuf.j0$b
            r8.<init>(r7)
            r7.f31318f = r8
        L4c:
            androidx.glance.appwidget.protobuf.j0<K, V>$b r7 = r7.f31318f
            java.util.Iterator r7 = r7.iterator()
            r4.<init>(r7)
            goto L67
        L56:
            androidx.glance.appwidget.protobuf.j0<K, V>$b r4 = r7.f31318f
            if (r4 != 0) goto L61
            androidx.glance.appwidget.protobuf.j0$b r4 = new androidx.glance.appwidget.protobuf.j0$b
            r4.<init>(r7)
            r7.f31318f = r4
        L61:
            androidx.glance.appwidget.protobuf.j0<K, V>$b r4 = r7.f31318f
            java.util.Iterator r4 = r4.iterator()
        L67:
            java.lang.Object r4 = r4.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            goto L6f
        L6e:
            r4 = r6
        L6f:
            int[] r7 = r0.f31242a
            int r8 = r7.length
            int r8 = r8 + (-3)
        L74:
            if (r8 < 0) goto L5f9
            int r9 = r0.U(r8)
            r10 = r7[r8]
            if (r4 == 0) goto L88
            r5.a(r4)
            if (r10 < 0) goto L84
            goto L88
        L84:
            r5.j(r4)
            throw r6
        L88:
            int r11 = T(r9)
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
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r8)
            r3.b(r10, r9, r11)
            goto L5f5
        Laf:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r14 = (long) r9
            long r14 = E(r14, r1)
            long r16 = r14 << r13
            long r11 = r14 >> r12
            long r11 = r16 ^ r11
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.B(r10, r11)
            goto L5f5
        Lc8:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = D(r11, r1)
            int r11 = r9 << 1
            int r9 = r9 >> 31
            r9 = r9 ^ r11
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.z(r10, r9)
            goto L5f5
        Le0:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            long r11 = E(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.q(r10, r11)
            goto L5f5
        Lf3:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = D(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.o(r10, r9)
            goto L5f5
        L106:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = D(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.s(r10, r9)
            goto L5f5
        L119:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = D(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.z(r10, r9)
            goto L5f5
        L12c:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            androidx.glance.appwidget.protobuf.i r9 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r9
            r3.a(r10, r9)
            goto L5f5
        L141:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r8)
            androidx.glance.appwidget.protobuf.l r12 = r3.f31345a
            androidx.glance.appwidget.protobuf.S r9 = (androidx.glance.appwidget.protobuf.S) r9
            r12.u(r10, r9, r11)
            goto L5f5
        L15c:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            X(r10, r9, r2)
            goto L5f5
        L16f:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.m(r10, r9)
            goto L5f5
        L18a:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = D(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.o(r10, r9)
            goto L5f5
        L19d:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            long r11 = E(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.q(r10, r11)
            goto L5f5
        L1b0:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            int r9 = D(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.s(r10, r9)
            goto L5f5
        L1c3:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            long r11 = E(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.B(r10, r11)
            goto L5f5
        L1d6:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            long r11 = E(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.B(r10, r11)
            goto L5f5
        L1e9:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.getClass()
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            r11.o(r10, r9)
            goto L5f5
        L20b:
            boolean r11 = r0.u(r10, r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.lang.Double r9 = (java.lang.Double) r9
            double r11 = r9.doubleValue()
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.getClass()
            long r11 = java.lang.Double.doubleToRawLongBits(r11)
            r9.q(r10, r11)
            goto L5f5
        L22d:
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            r0.W(r2, r10, r9, r8)
            goto L5f5
        L23a:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r8)
            androidx.glance.appwidget.protobuf.h0.u(r10, r9, r2, r11)
            goto L5f5
        L24f:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.B(r10, r9, r2, r13)
            goto L5f5
        L260:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.A(r10, r9, r2, r13)
            goto L5f5
        L271:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.z(r10, r9, r2, r13)
            goto L5f5
        L282:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.y(r10, r9, r2, r13)
            goto L5f5
        L293:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.q(r10, r9, r2, r13)
            goto L5f5
        L2a4:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.D(r10, r9, r2, r13)
            goto L5f5
        L2b5:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.n(r10, r9, r2, r13)
            goto L5f5
        L2c6:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.r(r10, r9, r2, r13)
            goto L5f5
        L2d7:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.s(r10, r9, r2, r13)
            goto L5f5
        L2e8:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.v(r10, r9, r2, r13)
            goto L5f5
        L2f9:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.E(r10, r9, r2, r13)
            goto L5f5
        L30a:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.w(r10, r9, r2, r13)
            goto L5f5
        L31b:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.t(r10, r9, r2, r13)
            goto L5f5
        L32c:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.p(r10, r9, r2, r13)
            goto L5f5
        L33d:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.B(r10, r9, r2, r14)
            goto L5f5
        L34e:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.A(r10, r9, r2, r14)
            goto L5f5
        L35f:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.z(r10, r9, r2, r14)
            goto L5f5
        L370:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.y(r10, r9, r2, r14)
            goto L5f5
        L381:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.q(r10, r9, r2, r14)
            goto L5f5
        L392:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.D(r10, r9, r2, r14)
            goto L5f5
        L3a3:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.o(r10, r9, r2)
            goto L5f5
        L3b4:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r8)
            androidx.glance.appwidget.protobuf.h0.x(r10, r9, r2, r11)
            goto L5f5
        L3c9:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.C(r10, r9, r2)
            goto L5f5
        L3da:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.n(r10, r9, r2, r14)
            goto L5f5
        L3eb:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.r(r10, r9, r2, r14)
            goto L5f5
        L3fc:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.s(r10, r9, r2, r14)
            goto L5f5
        L40d:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.v(r10, r9, r2, r14)
            goto L5f5
        L41e:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.E(r10, r9, r2, r14)
            goto L5f5
        L42f:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.w(r10, r9, r2, r14)
            goto L5f5
        L440:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.t(r10, r9, r2, r14)
            goto L5f5
        L451:
            r10 = r7[r8]
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            java.util.List r9 = (java.util.List) r9
            androidx.glance.appwidget.protobuf.h0.p(r10, r9, r2, r14)
            goto L5f5
        L462:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r8)
            r3.b(r10, r9, r11)
            goto L5f5
        L479:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r14 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r14 = r9.h(r14, r1)
            long r16 = r14 << r13
            long r11 = r14 >> r12
            long r11 = r16 ^ r11
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.B(r10, r11)
            goto L5f5
        L494:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r9 = r9.g(r11, r1)
            int r11 = r9 << 1
            int r9 = r9 >> 31
            r9 = r9 ^ r11
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.z(r10, r9)
            goto L5f5
        L4ae:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r11 = r9.h(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.q(r10, r11)
            goto L5f5
        L4c3:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r9 = r9.g(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.o(r10, r9)
            goto L5f5
        L4d8:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r9 = r9.g(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.s(r10, r9)
            goto L5f5
        L4ed:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r9 = r9.g(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.z(r10, r9)
            goto L5f5
        L502:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            androidx.glance.appwidget.protobuf.i r9 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r9
            r3.a(r10, r9)
            goto L5f5
        L517:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r8)
            androidx.glance.appwidget.protobuf.l r12 = r3.f31345a
            androidx.glance.appwidget.protobuf.S r9 = (androidx.glance.appwidget.protobuf.S) r9
            r12.u(r10, r9, r11)
            goto L5f5
        L532:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r9 = r9.i(r11, r1)
            X(r10, r9, r2)
            goto L5f5
        L545:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            boolean r9 = r9.c(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.m(r10, r9)
            goto L5f5
        L55a:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r9 = r9.g(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.o(r10, r9)
            goto L5f5
        L56f:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r11 = r9.h(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.q(r10, r11)
            goto L5f5
        L584:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r9 = r9.g(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.s(r10, r9)
            goto L5f5
        L598:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r11 = r9.h(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.B(r10, r11)
            goto L5f5
        L5ac:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r11 = r9.h(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.B(r10, r11)
            goto L5f5
        L5c0:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            float r9 = r9.f(r11, r1)
            androidx.glance.appwidget.protobuf.l r11 = r3.f31345a
            r11.getClass()
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            r11.o(r10, r9)
            goto L5f5
        L5db:
            boolean r11 = r0.r(r8, r1)
            if (r11 == 0) goto L5f5
            r9 = r9 & r15
            long r11 = (long) r9
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            double r11 = r9.e(r11, r1)
            androidx.glance.appwidget.protobuf.l r9 = r3.f31345a
            r9.getClass()
            long r11 = java.lang.Double.doubleToRawLongBits(r11)
            r9.q(r10, r11)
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
            r18.V(r19, r20)
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final int g(androidx.glance.appwidget.protobuf.AbstractC2900x r12) {
            r11 = this;
            int[] r0 = r11.f31242a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r2 >= r1) goto L27c
            int r4 = r11.U(r2)
            r5 = r0[r2]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r4
            long r6 = (long) r6
            int r4 = T(r4)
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
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
        L33:
            int r4 = r4 + r3
            r3 = r4
            goto L278
        L37:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L48:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L33
        L55:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L66:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L33
        L73:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L33
        L80:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L33
        L8d:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        La0:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
            goto L33
        Lb3:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L33
        Lc9:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.nio.charset.Charset r5 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            if (r4 == 0) goto Le2
        Le1:
            r8 = r9
        Le2:
            int r8 = r8 + r3
            r3 = r8
            goto L278
        Le6:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L33
        Lf4:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L106:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = D(r6, r12)
            goto L33
        L114:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L126:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = E(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L138:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L33
        L152:
            boolean r4 = r11.u(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.Double r4 = (java.lang.Double) r4
            double r4 = r4.doubleValue()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L170:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L17e:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L18c:
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            if (r4 == 0) goto L198
            int r10 = r4.hashCode()
        L198:
            int r3 = r3 * 53
            int r3 = r3 + r10
            goto L278
        L19d:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r4 = r4.h(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L1ab:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r4 = r4.g(r6, r12)
            goto L33
        L1b5:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r4 = r4.h(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L1c3:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r4 = r4.g(r6, r12)
            goto L33
        L1cd:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r4 = r4.g(r6, r12)
            goto L33
        L1d7:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r4 = r4.g(r6, r12)
            goto L33
        L1e1:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L1ef:
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            if (r4 == 0) goto L198
            int r10 = r4.hashCode()
            goto L198
        L1fc:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L33
        L20c:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            boolean r4 = r4.c(r6, r12)
            java.nio.charset.Charset r5 = androidx.glance.appwidget.protobuf.C2902z.f31389a
            if (r4 == 0) goto Le2
            goto Le1
        L21a:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r4 = r4.g(r6, r12)
            goto L33
        L224:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r4 = r4.h(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L232:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r4 = r4.g(r6, r12)
            goto L33
        L23c:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r4 = r4.h(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L24a:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r4 = r4.h(r6, r12)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L258:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            float r4 = r4.f(r6, r12)
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L33
        L266:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            double r4 = r4.e(r6, r12)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = androidx.glance.appwidget.protobuf.C2902z.b(r4)
            goto L33
        L278:
            int r2 = r2 + 3
            goto L5
        L27c:
            int r3 = r3 * 53
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r11.f31253m
            androidx.glance.appwidget.protobuf.n0 r0 = r0.g(r12)
            int r0 = r0.hashCode()
            int r0 = r0 + r3
            boolean r1 = r11.f31247f
            if (r1 == 0) goto L29d
            int r0 = r0 * 53
            androidx.glance.appwidget.protobuf.q<?> r11 = r11.f31254n
            androidx.glance.appwidget.protobuf.t r11 = r11.c(r12)
            androidx.glance.appwidget.protobuf.i0 r11 = r11.f31373a
            int r11 = r11.hashCode()
            int r11 = r11 + r0
            return r11
        L29d:
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void h(T r8, byte[] r9, int r10, int r11, androidx.glance.appwidget.protobuf.C2882e.a r12) throws java.io.IOException {
            r7 = this;
            r5 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r12
            r0.G(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final int i(androidx.glance.appwidget.protobuf.AbstractC2878a r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            r6 = 1
            sun.misc.Unsafe r7 = androidx.glance.appwidget.protobuf.V.f31241q
            r8 = 0
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r8
            r4 = r2
            r10 = r4
            r3 = r9
        Lf:
            int[] r5 = r0.f31242a
            int r11 = r5.length
            if (r2 >= r11) goto L715
            int r11 = r0.U(r2)
            int r12 = T(r11)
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
            androidx.glance.appwidget.protobuf.u r11 = androidx.glance.appwidget.protobuf.EnumC2897u.DOUBLE_LIST_PACKED
            int r11 = r11.a()
            if (r12 < r11) goto L4b
            androidx.glance.appwidget.protobuf.u r11 = androidx.glance.appwidget.protobuf.EnumC2897u.SINT64_LIST_PACKED
            int r11 = r11.a()
        L4b:
            switch(r12) {
                case 0: goto L6ff;
                case 1: goto L6f1;
                case 2: goto L6db;
                case 3: goto L6c5;
                case 4: goto L6ae;
                case 5: goto L6a0;
                case 6: goto L692;
                case 7: goto L682;
                case 8: goto L65c;
                case 9: goto L624;
                case 10: goto L611;
                case 11: goto L5fc;
                case 12: goto L5e6;
                case 13: goto L5d7;
                case 14: goto L5c2;
                case 15: goto L5ab;
                case 16: goto L591;
                case 17: goto L570;
                case 18: goto L562;
                case 19: goto L554;
                case 20: goto L532;
                case 21: goto L516;
                case 22: goto L4fa;
                case 23: goto L4ec;
                case 24: goto L4de;
                case 25: goto L4c2;
                case 26: goto L469;
                case 27: goto L425;
                case 28: goto L3f9;
                case 29: goto L3df;
                case 30: goto L3c5;
                case 31: goto L3b8;
                case 32: goto L3a9;
                case 33: goto L38f;
                case 34: goto L370;
                case 35: goto L354;
                case 36: goto L338;
                case 37: goto L320;
                case 38: goto L308;
                case 39: goto L2f0;
                case 40: goto L2d4;
                case 41: goto L2b8;
                case 42: goto L29e;
                case 43: goto L287;
                case 44: goto L270;
                case 45: goto L255;
                case 46: goto L23a;
                case 47: goto L223;
                case 48: goto L208;
                case 49: goto L1cd;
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
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.glance.appwidget.protobuf.S r5 = (androidx.glance.appwidget.protobuf.S) r5
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r2)
            int r12 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r12 = r12 * 2
            androidx.glance.appwidget.protobuf.a r5 = (androidx.glance.appwidget.protobuf.AbstractC2878a) r5
            int r5 = r5.e(r11)
            int r5 = r5 + r12
        L6c:
            int r10 = r10 + r5
        L6d:
            r18 = r6
            goto L70f
        L71:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            long r11 = E(r14, r1)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.f(r11)
        L83:
            int r11 = r11 + r5
            int r10 = r10 + r11
            goto L6d
        L86:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = D(r14, r1)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.e(r5)
        L98:
            int r5 = r5 + r11
            goto L6c
        L9a:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
        La4:
            int r5 = r5 + 8
            goto L6c
        La7:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
        Lb1:
            int r5 = r5 + 4
            goto L6c
        Lb4:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = D(r14, r1)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            long r12 = (long) r5
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r12)
            goto L98
        Lc8:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = D(r14, r1)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L98
        Ldb:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.glance.appwidget.protobuf.i r5 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r5
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.b(r13, r5)
            goto L6c
        Lec:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r2)
            java.lang.Class<?> r12 = androidx.glance.appwidget.protobuf.h0.f31285a
            boolean r12 = r5 instanceof androidx.glance.appwidget.protobuf.D
            if (r12 == 0) goto L10b
            androidx.glance.appwidget.protobuf.D r5 = (androidx.glance.appwidget.protobuf.D) r5
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.d(r5)
            goto L98
        L10b:
            androidx.glance.appwidget.protobuf.S r5 = (androidx.glance.appwidget.protobuf.S) r5
            int r12 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            androidx.glance.appwidget.protobuf.a r5 = (androidx.glance.appwidget.protobuf.AbstractC2878a) r5
            int r5 = r5.e(r11)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            int r11 = r11 + r5
            int r5 = r11 + r12
            goto L6c
        L120:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r7.getObject(r1, r14)
            boolean r11 = r5 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i
            if (r11 == 0) goto L138
            androidx.glance.appwidget.protobuf.i r5 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r5
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.b(r13, r5)
        L134:
            int r5 = r5 + r10
            r10 = r5
            goto L6d
        L138:
            java.lang.String r5 = (java.lang.String) r5
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.g(r5)
            int r5 = r5 + r11
            goto L134
        L144:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = r5 + r6
            goto L6c
        L151:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto Lb1
        L15d:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto La4
        L169:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = D(r14, r1)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            long r12 = (long) r5
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r12)
            goto L98
        L17e:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            long r11 = E(r14, r1)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r11)
            goto L83
        L192:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            long r11 = E(r14, r1)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r11)
            goto L83
        L1a6:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto Lb1
        L1b2:
            boolean r5 = r0.u(r13, r2, r1)
            if (r5 == 0) goto L6d
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto La4
        L1be:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.lang.Object r11 = r0.o(r2)
            androidx.glance.appwidget.protobuf.M r12 = r0.f31255o
            r12.f(r5, r13, r11)
            goto L6d
        L1cd:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            androidx.glance.appwidget.protobuf.g0 r11 = r0.p(r2)
            java.lang.Class<?> r12 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r12 = r5.size()
            if (r12 != 0) goto L1e3
            r15 = r8
        L1e0:
            r18 = r6
            goto L205
        L1e3:
            r14 = r8
            r15 = r14
        L1e5:
            if (r14 >= r12) goto L1e0
            java.lang.Object r16 = r5.get(r14)
            androidx.glance.appwidget.protobuf.S r16 = (androidx.glance.appwidget.protobuf.S) r16
            int r17 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r17 = r17 * 2
            r18 = r6
            r6 = r16
            androidx.glance.appwidget.protobuf.a r6 = (androidx.glance.appwidget.protobuf.AbstractC2878a) r6
            int r6 = r6.e(r11)
            int r6 = r6 + r17
            int r15 = r15 + r6
            int r14 = r14 + 1
            r6 = r18
            goto L1e5
        L205:
            int r10 = r10 + r15
            goto L70f
        L208:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.g(r5)
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
        L21e:
            int r11 = r11 + r6
            int r11 = r11 + r5
            int r10 = r10 + r11
            goto L70f
        L223:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.f(r5)
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L23a:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r5 = r5.size()
            int r5 = r5 * 8
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L255:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r5 = r5.size()
            int r5 = r5 * 4
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L270:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.a(r5)
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L287:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.h(r5)
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L29e:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r5 = r5.size()
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L2b8:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r5 = r5.size()
            int r5 = r5 * 4
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L2d4:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r5 = r5.size()
            int r5 = r5 * 8
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L2f0:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.d(r5)
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L308:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.i(r5)
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L320:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.e(r5)
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L338:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r5 = r5.size()
            int r5 = r5 * 4
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L354:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r5 = r5.size()
            int r5 = r5 * 8
            if (r5 <= 0) goto L70f
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            goto L21e
        L370:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L382
        L380:
            r11 = r8
            goto L38c
        L382:
            int r5 = androidx.glance.appwidget.protobuf.h0.g(r5)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
        L38a:
            int r11 = r11 * r6
            int r11 = r11 + r5
        L38c:
            int r10 = r10 + r11
            goto L70f
        L38f:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L3a0
            goto L380
        L3a0:
            int r5 = androidx.glance.appwidget.protobuf.h0.f(r5)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto L38a
        L3a9:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.c(r13, r5)
        L3b5:
            int r10 = r10 + r5
            goto L70f
        L3b8:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.b(r13, r5)
            goto L3b5
        L3c5:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L3d6
            goto L380
        L3d6:
            int r5 = androidx.glance.appwidget.protobuf.h0.a(r5)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto L38a
        L3df:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L3f0
            goto L380
        L3f0:
            int r5 = androidx.glance.appwidget.protobuf.h0.h(r5)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto L38a
        L3f9:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L40b
            goto L380
        L40b:
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = r11 * r6
            r6 = r8
        L411:
            int r12 = r5.size()
            if (r6 >= r12) goto L38c
            java.lang.Object r12 = r5.get(r6)
            androidx.glance.appwidget.protobuf.i r12 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r12
            int r12 = androidx.glance.appwidget.protobuf.AbstractC2889l.c(r12)
            int r11 = r11 + r12
            int r6 = r6 + 1
            goto L411
        L425:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            androidx.glance.appwidget.protobuf.g0 r6 = r0.p(r2)
            java.lang.Class<?> r11 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r11 = r5.size()
            if (r11 != 0) goto L43b
            r12 = r8
            goto L466
        L43b:
            int r12 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r12 = r12 * r11
            r13 = r8
        L441:
            if (r13 >= r11) goto L466
            java.lang.Object r14 = r5.get(r13)
            boolean r15 = r14 instanceof androidx.glance.appwidget.protobuf.D
            if (r15 == 0) goto L454
            androidx.glance.appwidget.protobuf.D r14 = (androidx.glance.appwidget.protobuf.D) r14
            int r14 = androidx.glance.appwidget.protobuf.AbstractC2889l.d(r14)
            int r14 = r14 + r12
            r12 = r14
            goto L463
        L454:
            androidx.glance.appwidget.protobuf.S r14 = (androidx.glance.appwidget.protobuf.S) r14
            androidx.glance.appwidget.protobuf.a r14 = (androidx.glance.appwidget.protobuf.AbstractC2878a) r14
            int r14 = r14.e(r6)
            int r15 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r14)
            int r15 = r15 + r14
            int r15 = r15 + r12
            r12 = r15
        L463:
            int r13 = r13 + 1
            goto L441
        L466:
            int r10 = r10 + r12
            goto L70f
        L469:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L47b
            goto L380
        L47b:
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = r11 * r6
            boolean r12 = r5 instanceof androidx.glance.appwidget.protobuf.E
            if (r12 == 0) goto L4a4
            androidx.glance.appwidget.protobuf.E r5 = (androidx.glance.appwidget.protobuf.E) r5
            r12 = r8
        L487:
            if (r12 >= r6) goto L38c
            java.lang.Object r13 = r5.w()
            boolean r14 = r13 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i
            if (r14 == 0) goto L49a
            androidx.glance.appwidget.protobuf.i r13 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r13
            int r13 = androidx.glance.appwidget.protobuf.AbstractC2889l.c(r13)
        L497:
            int r13 = r13 + r11
            r11 = r13
            goto L4a1
        L49a:
            java.lang.String r13 = (java.lang.String) r13
            int r13 = androidx.glance.appwidget.protobuf.AbstractC2889l.g(r13)
            goto L497
        L4a1:
            int r12 = r12 + 1
            goto L487
        L4a4:
            r12 = r8
        L4a5:
            if (r12 >= r6) goto L38c
            java.lang.Object r13 = r5.get(r12)
            boolean r14 = r13 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i
            if (r14 == 0) goto L4b8
            androidx.glance.appwidget.protobuf.i r13 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r13
            int r13 = androidx.glance.appwidget.protobuf.AbstractC2889l.c(r13)
        L4b5:
            int r13 = r13 + r11
            r11 = r13
            goto L4bf
        L4b8:
            java.lang.String r13 = (java.lang.String) r13
            int r13 = androidx.glance.appwidget.protobuf.AbstractC2889l.g(r13)
            goto L4b5
        L4bf:
            int r12 = r12 + 1
            goto L4a5
        L4c2:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r5 = r5.size()
            if (r5 != 0) goto L4d4
            r6 = r8
            goto L4db
        L4d4:
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r6 = r6 + 1
            int r6 = r6 * r5
        L4db:
            int r10 = r10 + r6
            goto L70f
        L4de:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.b(r13, r5)
            goto L3b5
        L4ec:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.c(r13, r5)
            goto L3b5
        L4fa:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L50c
            goto L380
        L50c:
            int r5 = androidx.glance.appwidget.protobuf.h0.d(r5)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto L38a
        L516:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L528
            goto L380
        L528:
            int r5 = androidx.glance.appwidget.protobuf.h0.i(r5)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto L38a
        L532:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = androidx.glance.appwidget.protobuf.h0.f31285a
            int r6 = r5.size()
            if (r6 != 0) goto L544
            goto L380
        L544:
            int r6 = androidx.glance.appwidget.protobuf.h0.e(r5)
            int r5 = r5.size()
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = r11 * r5
            int r11 = r11 + r6
            goto L38c
        L554:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.b(r13, r5)
            goto L3b5
        L562:
            r18 = r6
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = androidx.glance.appwidget.protobuf.h0.c(r13, r5)
            goto L3b5
        L570:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L70f
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.glance.appwidget.protobuf.S r5 = (androidx.glance.appwidget.protobuf.S) r5
            androidx.glance.appwidget.protobuf.g0 r6 = r0.p(r2)
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r11 = r11 * 2
            androidx.glance.appwidget.protobuf.a r5 = (androidx.glance.appwidget.protobuf.AbstractC2878a) r5
            int r5 = r5.e(r6)
            int r5 = r5 + r11
            goto L3b5
        L591:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            long r5 = r7.getLong(r1, r14)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.f(r5)
        L5a5:
            int r5 = r5 + r0
            int r10 = r10 + r5
        L5a7:
            r0 = r19
            goto L70f
        L5ab:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            int r0 = r7.getInt(r1, r14)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.e(r0)
        L5bf:
            int r0 = r0 + r5
        L5c0:
            int r10 = r10 + r0
            goto L5a7
        L5c2:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d1
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
        L5ce:
            int r0 = r0 + 8
        L5d0:
            int r10 = r10 + r0
        L5d1:
            r0 = r19
            r1 = r20
            goto L70f
        L5d7:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d1
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
        L5e3:
            int r0 = r0 + 4
            goto L5d0
        L5e6:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            int r0 = r7.getInt(r1, r14)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            long r11 = (long) r0
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r11)
            goto L5bf
        L5fc:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            int r0 = r7.getInt(r1, r14)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r0)
            goto L5bf
        L611:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            java.lang.Object r0 = r7.getObject(r1, r14)
            androidx.glance.appwidget.protobuf.i r0 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r0
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.b(r13, r0)
            goto L5c0
        L624:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L70f
            java.lang.Object r5 = r7.getObject(r1, r14)
            androidx.glance.appwidget.protobuf.g0 r6 = r0.p(r2)
            java.lang.Class<?> r11 = androidx.glance.appwidget.protobuf.h0.f31285a
            boolean r11 = r5 instanceof androidx.glance.appwidget.protobuf.D
            if (r11 == 0) goto L647
            androidx.glance.appwidget.protobuf.D r5 = (androidx.glance.appwidget.protobuf.D) r5
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.d(r5)
            int r5 = r5 + r6
            goto L3b5
        L647:
            androidx.glance.appwidget.protobuf.S r5 = (androidx.glance.appwidget.protobuf.S) r5
            int r11 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            androidx.glance.appwidget.protobuf.a r5 = (androidx.glance.appwidget.protobuf.AbstractC2878a) r5
            int r5 = r5.e(r6)
            int r6 = androidx.glance.appwidget.protobuf.AbstractC2889l.i(r5)
            int r6 = r6 + r5
            int r5 = r6 + r11
            goto L3b5
        L65c:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            java.lang.Object r0 = r7.getObject(r1, r14)
            boolean r5 = r0 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i
            if (r5 == 0) goto L676
            androidx.glance.appwidget.protobuf.i r0 = (androidx.glance.appwidget.protobuf.AbstractC2886i) r0
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.b(r13, r0)
        L672:
            int r0 = r0 + r10
            r10 = r0
            goto L5a7
        L676:
            java.lang.String r0 = (java.lang.String) r0
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.g(r0)
            int r0 = r0 + r5
            goto L672
        L682:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d1
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r0 = r0 + 1
            goto L5d0
        L692:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d1
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto L5e3
        L6a0:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d1
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto L5ce
        L6ae:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            int r0 = r7.getInt(r1, r14)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            long r11 = (long) r0
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r11)
            goto L5bf
        L6c5:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            long r5 = r7.getLong(r1, r14)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r5)
            goto L5a5
        L6db:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5a7
            long r5 = r7.getLong(r1, r14)
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.j(r5)
            goto L5a5
        L6f1:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d1
            int r0 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            goto L5e3
        L6ff:
            r18 = r6
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L70f
            int r5 = androidx.glance.appwidget.protobuf.AbstractC2889l.h(r13)
            int r5 = r5 + 8
            goto L3b5
        L70f:
            int r2 = r2 + 3
            r6 = r18
            goto Lf
        L715:
            r18 = r6
            androidx.glance.appwidget.protobuf.m0<?, ?> r2 = r0.f31253m
            androidx.glance.appwidget.protobuf.n0 r3 = r2.g(r1)
            int r2 = r2.h(r3)
            int r2 = r2 + r10
            boolean r3 = r0.f31247f
            if (r3 == 0) goto L772
            androidx.glance.appwidget.protobuf.q<?> r0 = r0.f31254n
            androidx.glance.appwidget.protobuf.t r0 = r0.c(r1)
            androidx.glance.appwidget.protobuf.i0 r0 = r0.f31373a
            java.util.List<androidx.glance.appwidget.protobuf.j0<K, V>$c> r1 = r0.f31313a
            int r1 = r1.size()
            r3 = r8
        L735:
            if (r8 >= r1) goto L74d
            java.util.Map$Entry r4 = r0.c(r8)
            java.lang.Object r5 = r4.getKey()
            androidx.glance.appwidget.protobuf.t$b r5 = (androidx.glance.appwidget.protobuf.C2896t.b) r5
            java.lang.Object r4 = r4.getValue()
            int r4 = androidx.glance.appwidget.protobuf.C2896t.b(r5, r4)
            int r3 = r3 + r4
            int r8 = r8 + 1
            goto L735
        L74d:
            java.util.Set r0 = r0.d()
            java.util.Iterator r0 = r0.iterator()
        L755:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L771
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r4 = r1.getKey()
            androidx.glance.appwidget.protobuf.t$b r4 = (androidx.glance.appwidget.protobuf.C2896t.b) r4
            java.lang.Object r1 = r1.getValue()
            int r1 = androidx.glance.appwidget.protobuf.C2896t.b(r4, r1)
            int r3 = r3 + r1
            goto L755
        L771:
            int r2 = r2 + r3
        L772:
            return r2
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final boolean j(androidx.glance.appwidget.protobuf.AbstractC2900x r12, androidx.glance.appwidget.protobuf.AbstractC2900x r13) {
            r11 = this;
            int[] r0 = r11.f31242a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            r4 = 1
            if (r3 >= r1) goto L1f5
            int r5 = r11.U(r3)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r5 & r6
            long r7 = (long) r7
            int r5 = T(r5)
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
            androidx.glance.appwidget.protobuf.p0$e r9 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r10 = r9.g(r5, r12)
            int r5 = r9.g(r5, r13)
            if (r10 != r5) goto L3d
            java.lang.Object r5 = r9.i(r7, r12)
            java.lang.Object r6 = r9.i(r7, r13)
            boolean r5 = androidx.glance.appwidget.protobuf.h0.l(r5, r6)
            if (r5 == 0) goto L3d
            goto L1ee
        L3d:
            r4 = r2
            goto L1ee
        L40:
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r4.i(r7, r12)
            java.lang.Object r4 = r4.i(r7, r13)
            boolean r4 = androidx.glance.appwidget.protobuf.h0.l(r5, r4)
            goto L1ee
        L50:
            androidx.glance.appwidget.protobuf.p0$e r4 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r4.i(r7, r12)
            java.lang.Object r4 = r4.i(r7, r13)
            boolean r4 = androidx.glance.appwidget.protobuf.h0.l(r5, r4)
            goto L1ee
        L60:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r6 = r5.i(r7, r12)
            java.lang.Object r5 = r5.i(r7, r13)
            boolean r5 = androidx.glance.appwidget.protobuf.h0.l(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L78:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L8e:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        La2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        Lb8:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Lcc:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Le0:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Lf4:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r6 = r5.i(r7, r12)
            java.lang.Object r5 = r5.i(r7, r13)
            boolean r5 = androidx.glance.appwidget.protobuf.h0.l(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L10c:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r6 = r5.i(r7, r12)
            java.lang.Object r5 = r5.i(r7, r13)
            boolean r5 = androidx.glance.appwidget.protobuf.h0.l(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L124:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r6 = r5.i(r7, r12)
            java.lang.Object r5 = r5.i(r7, r13)
            boolean r5 = androidx.glance.appwidget.protobuf.h0.l(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L13c:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            boolean r6 = r5.c(r7, r12)
            boolean r5 = r5.c(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L150:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L164:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L17a:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L18d:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L1a2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L1b7:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            float r6 = r5.f(r7, r12)
            int r6 = java.lang.Float.floatToIntBits(r6)
            float r5 = r5.f(r7, r13)
            int r5 = java.lang.Float.floatToIntBits(r5)
            if (r6 != r5) goto L3d
            goto L1ee
        L1d2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            double r9 = r5.e(r7, r12)
            long r9 = java.lang.Double.doubleToLongBits(r9)
            double r5 = r5.e(r7, r13)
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
            androidx.glance.appwidget.protobuf.m0<?, ?> r0 = r11.f31253m
            androidx.glance.appwidget.protobuf.n0 r1 = r0.g(r12)
            androidx.glance.appwidget.protobuf.n0 r0 = r0.g(r13)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L206
        L205:
            return r2
        L206:
            boolean r0 = r11.f31247f
            if (r0 == 0) goto L219
            androidx.glance.appwidget.protobuf.q<?> r11 = r11.f31254n
            androidx.glance.appwidget.protobuf.t r12 = r11.c(r12)
            androidx.glance.appwidget.protobuf.t r11 = r11.c(r13)
            boolean r11 = r12.equals(r11)
            return r11
        L219:
            return r4
    }

    public final boolean k(androidx.glance.appwidget.protobuf.AbstractC2900x r1, androidx.glance.appwidget.protobuf.AbstractC2900x r2, int r3) {
            r0 = this;
            boolean r1 = r0.r(r3, r1)
            boolean r0 = r0.r(r3, r2)
            if (r1 != r0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final void m(java.lang.Object r4, int r5, java.lang.Object r6, androidx.glance.appwidget.protobuf.m0 r7, java.lang.Object r8) {
            r3 = this;
            int[] r0 = r3.f31242a
            r0 = r0[r5]
            int r0 = r3.U(r5)
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r1
            long r0 = (long) r0
            androidx.glance.appwidget.protobuf.p0$e r2 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r4 = r2.i(r0, r4)
            if (r4 != 0) goto L16
            goto L5a
        L16:
            androidx.glance.appwidget.protobuf.z$c r0 = r3.n(r5)
            if (r0 != 0) goto L1d
            goto L5a
        L1d:
            androidx.glance.appwidget.protobuf.M r1 = r3.f31255o
            androidx.glance.appwidget.protobuf.L r4 = r1.c(r4)
            java.lang.Object r3 = r3.o(r5)
            r1.b(r3)
            java.util.Set r3 = r4.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L32:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            boolean r5 = r0.a()
            if (r5 != 0) goto L32
            if (r6 != 0) goto L52
            r7.f(r8)
        L52:
            r4.getKey()
            r4.getValue()
            r3 = 0
            throw r3
        L5a:
            return
    }

    public final androidx.glance.appwidget.protobuf.C2902z.c n(int r4) {
            r3 = this;
            r0 = 3
            r1 = 2
            r2 = 1
            int r4 = J3.J.b(r4, r0, r1, r2)
            java.lang.Object[] r3 = r3.f31243b
            r3 = r3[r4]
            androidx.glance.appwidget.protobuf.z$c r3 = (androidx.glance.appwidget.protobuf.C2902z.c) r3
            return r3
    }

    public final java.lang.Object o(int r1) {
            r0 = this;
            int r1 = r1 / 3
            int r1 = r1 * 2
            java.lang.Object[] r0 = r0.f31243b
            r0 = r0[r1]
            return r0
    }

    public final androidx.glance.appwidget.protobuf.g0 p(int r3) {
            r2 = this;
            int r3 = r3 / 3
            int r3 = r3 * 2
            java.lang.Object[] r2 = r2.f31243b
            r0 = r2[r3]
            androidx.glance.appwidget.protobuf.g0 r0 = (androidx.glance.appwidget.protobuf.g0) r0
            if (r0 == 0) goto Ld
            return r0
        Ld:
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            int r1 = r3 + 1
            r1 = r2[r1]
            java.lang.Class r1 = (java.lang.Class) r1
            androidx.glance.appwidget.protobuf.g0 r0 = r0.a(r1)
            r2[r3] = r0
            return r0
    }

    public final boolean r(int r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r7 + 2
            int[] r1 = r6.f31242a
            r0 = r1[r0]
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0 & r1
            long r2 = (long) r2
            r4 = 1048575(0xfffff, double:5.18065E-318)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L106
            int r6 = r6.U(r7)
            r7 = r6 & r1
            long r0 = (long) r7
            int r6 = T(r6)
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
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r6 = r6.i(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L34:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r6 = r6.h(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        L40:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r6.g(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L4a:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r6 = r6.h(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        L56:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r6.g(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L60:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r6.g(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L6a:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r6.g(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L74:
            androidx.glance.appwidget.protobuf.i$f r6 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
            androidx.glance.appwidget.protobuf.p0$e r7 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r7 = r7.i(r0, r8)
            boolean r6 = r6.equals(r7)
            r6 = r6 ^ r5
            return r6
        L82:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r6 = r6.i(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        L8c:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r6 = r6.i(r0, r8)
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto L9e
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r5
            return r6
        L9e:
            boolean r7 = r6 instanceof androidx.glance.appwidget.protobuf.AbstractC2886i
            if (r7 == 0) goto Laa
            androidx.glance.appwidget.protobuf.i$f r7 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
            boolean r6 = r7.equals(r6)
            r6 = r6 ^ r5
            return r6
        Laa:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        Lb0:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            boolean r6 = r6.c(r0, r8)
            return r6
        Lb7:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r6.g(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        Lc0:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r6 = r6.h(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        Lcb:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r6 = r6.g(r0, r8)
            if (r6 == 0) goto L114
            goto L113
        Ld4:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r6 = r6.h(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        Ldf:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            long r6 = r6.h(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        Lea:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            float r6 = r6.f(r0, r8)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            if (r6 == 0) goto L114
            goto L113
        Lf7:
            androidx.glance.appwidget.protobuf.p0$e r6 = androidx.glance.appwidget.protobuf.p0.f31362c
            double r6 = r6.e(r0, r8)
            long r6 = java.lang.Double.doubleToRawLongBits(r6)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L114
            goto L113
        L106:
            int r6 = r0 >>> 20
            int r6 = r5 << r6
            androidx.glance.appwidget.protobuf.p0$e r7 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r7 = r7.g(r2, r8)
            r6 = r6 & r7
            if (r6 == 0) goto L114
        L113:
            return r5
        L114:
            r6 = 0
            return r6
    }

    public final boolean s(T r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            if (r4 != r0) goto La
            boolean r1 = r1.r(r3, r2)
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

    public final boolean u(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f31242a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            androidx.glance.appwidget.protobuf.p0$e r2 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r2 = r2.g(r0, r5)
            if (r2 != r3) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final void v(androidx.glance.appwidget.protobuf.m0 r21, androidx.glance.appwidget.protobuf.AbstractC2894q r22, java.lang.Object r23, androidx.glance.appwidget.protobuf.C2888k r24, androidx.glance.appwidget.protobuf.C2893p r25) throws java.io.IOException {
            r20 = this;
            r1 = r20
            r0 = r22
            r4 = r24
            r6 = r25
            int[] r8 = r1.f31249h
            int r9 = r1.f31251j
            int r10 = r1.f31250i
            r11 = 0
            r5 = r11
        L10:
            int r2 = r4.a()     // Catch: java.lang.Throwable -> L86d
            int r3 = r1.f31244c     // Catch: java.lang.Throwable -> L86a
            r12 = 0
            if (r2 < r3) goto L29
            int r3 = r1.f31245d     // Catch: java.lang.Throwable -> L86a
            if (r2 > r3) goto L29
            int r3 = r1.Q(r2, r12)     // Catch: java.lang.Throwable -> L86a
        L21:
            r7 = r3
            goto L2b
        L23:
            r15 = r21
            r2 = r23
            r13 = r5
            goto L73
        L29:
            r3 = -1
            goto L21
        L2b:
            if (r7 >= 0) goto La7
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r3) goto L52
        L32:
            if (r10 >= r9) goto L46
            r3 = r8[r10]
            r6 = r23
            r2 = r23
            r4 = r5
            r5 = r21
            r1.m(r2, r3, r4, r5, r6)
            r3 = r2
            r13 = r4
            int r10 = r10 + 1
            r5 = r13
            goto L32
        L46:
            r3 = r23
            r13 = r5
            r5 = r21
            if (r13 == 0) goto L85c
            r5.n(r3, r13)
            goto L85c
        L52:
            r3 = r23
            r13 = r5
            r5 = r21
            boolean r7 = r1.f31247f     // Catch: java.lang.Throwable -> L70
            if (r7 != 0) goto L5d
            r2 = r11
            goto L63
        L5d:
            androidx.glance.appwidget.protobuf.S r7 = r1.f31246e     // Catch: java.lang.Throwable -> L70
            androidx.glance.appwidget.protobuf.x$e r2 = r0.b(r6, r7, r2)     // Catch: java.lang.Throwable -> L70
        L63:
            if (r2 != 0) goto La0
            r5.getClass()     // Catch: java.lang.Throwable -> L70
            if (r13 != 0) goto L78
            androidx.glance.appwidget.protobuf.n0 r2 = r5.f(r3)     // Catch: java.lang.Throwable -> L70
            r13 = r2
            goto L78
        L70:
            r0 = move-exception
            r2 = r3
            r15 = r5
        L73:
            r19 = r10
        L75:
            r4 = r13
            goto L870
        L78:
            boolean r2 = r5.l(r12, r4, r13)     // Catch: java.lang.Throwable -> L98
            if (r2 == 0) goto L80
            r5 = r13
            goto L10
        L80:
            if (r10 >= r9) goto L90
            r3 = r8[r10]
            r6 = r23
            r2 = r23
            r4 = r13
            r1.m(r2, r3, r4, r5, r6)
            r3 = r2
            int r10 = r10 + 1
            goto L80
        L90:
            r4 = r13
            if (r4 == 0) goto L85c
            r5.n(r3, r4)
            goto L85c
        L98:
            r0 = move-exception
            r4 = r13
            r2 = r3
            r15 = r5
        L9c:
            r19 = r10
            goto L870
        La0:
            r22.d(r23)     // Catch: java.lang.Throwable -> L70
            r0.g(r2)     // Catch: java.lang.Throwable -> L70
            throw r11     // Catch: java.lang.Throwable -> L70
        La7:
            r3 = r23
            r13 = r5
            r5 = r21
            int r14 = r1.U(r7)     // Catch: java.lang.Throwable -> L70
            int r15 = T(r14)     // Catch: java.lang.Throwable -> L81d androidx.glance.appwidget.protobuf.A.a -> L825
            r16 = r11
            androidx.glance.appwidget.protobuf.j r11 = r4.f31331a
            androidx.glance.appwidget.protobuf.F r12 = r1.l
            switch(r15) {
                case 0: goto L7fe;
                case 1: goto L7e0;
                case 2: goto L7c4;
                case 3: goto L7a7;
                case 4: goto L78a;
                case 5: goto L76d;
                case 6: goto L750;
                case 7: goto L731;
                case 8: goto L721;
                case 9: goto L704;
                case 10: goto L6ec;
                case 11: goto L6cf;
                case 12: goto L69e;
                case 13: goto L681;
                case 14: goto L664;
                case 15: goto L647;
                case 16: goto L62a;
                case 17: goto L60d;
                case 18: goto L5f8;
                case 19: goto L5e3;
                case 20: goto L5ce;
                case 21: goto L5b9;
                case 22: goto L5a4;
                case 23: goto L58f;
                case 24: goto L57a;
                case 25: goto L565;
                case 26: goto L558;
                case 27: goto L53d;
                case 28: goto L52b;
                case 29: goto L50f;
                case 30: goto L4d7;
                case 31: goto L4c4;
                case 32: goto L4b1;
                case 33: goto L49e;
                case 34: goto L48b;
                case 35: goto L478;
                case 36: goto L465;
                case 37: goto L453;
                case 38: goto L441;
                case 39: goto L42f;
                case 40: goto L41d;
                case 41: goto L40b;
                case 42: goto L3f9;
                case 43: goto L3d9;
                case 44: goto L39b;
                case 45: goto L38a;
                case 46: goto L379;
                case 47: goto L368;
                case 48: goto L352;
                case 49: goto L31c;
                case 50: goto L311;
                case 51: goto L2f5;
                case 52: goto L2d9;
                case 53: goto L2bd;
                case 54: goto L2a1;
                case 55: goto L285;
                case 56: goto L269;
                case 57: goto L24d;
                case 58: goto L231;
                case 59: goto L226;
                case 60: goto L20d;
                case 61: goto L1fa;
                case 62: goto L1de;
                case 63: goto L1ab;
                case 64: goto L190;
                case 65: goto L175;
                case 66: goto L15a;
                case 67: goto L12f;
                case 68: goto L10b;
                default: goto Lbd;
            }
        Lbd:
            if (r13 != 0) goto Lc4
            androidx.glance.appwidget.protobuf.n0 r2 = r5.f(r3)     // Catch: java.lang.Throwable -> L70 androidx.glance.appwidget.protobuf.A.a -> Lc6
            r13 = r2
        Lc4:
            r2 = 0
            goto Ld0
        Lc6:
            r2 = r3
            r11 = r4
            r15 = r5
        Lc9:
            r14 = r6
            r19 = r10
            r5 = r13
        Lcd:
            r10 = r1
            goto L830
        Ld0:
            boolean r2 = r5.l(r2, r4, r13)     // Catch: java.lang.Throwable -> Lfd androidx.glance.appwidget.protobuf.A.a -> L103
            if (r2 != 0) goto Lf3
        Ld6:
            if (r10 >= r9) goto Lea
            r3 = r8[r10]
            r6 = r23
            r2 = r23
            r4 = r13
            r1.m(r2, r3, r4, r5, r6)
            r3 = r2
            r15 = r5
            r5 = r4
            int r10 = r10 + 1
            r13 = r5
            r5 = r15
            goto Ld6
        Lea:
            r15 = r5
            r5 = r13
            if (r5 == 0) goto L85c
            r15.n(r3, r5)
            goto L85c
        Lf3:
            r15 = r5
            r5 = r13
            r2 = r3
            r11 = r4
            r14 = r6
            r19 = r10
            r10 = r1
            goto L85e
        Lfd:
            r0 = move-exception
            r15 = r5
            r5 = r13
            r2 = r3
            r4 = r5
            goto L9c
        L103:
            r15 = r5
            r5 = r13
            r2 = r3
            r11 = r4
            r14 = r6
            r19 = r10
            goto Lcd
        L10b:
            r15 = r5
            java.lang.Object r5 = r1.A(r2, r7, r3)     // Catch: java.lang.Throwable -> L128 androidx.glance.appwidget.protobuf.A.a -> L12c
            androidx.glance.appwidget.protobuf.S r5 = (androidx.glance.appwidget.protobuf.S) r5     // Catch: java.lang.Throwable -> L128 androidx.glance.appwidget.protobuf.A.a -> L12c
            androidx.glance.appwidget.protobuf.g0 r11 = r1.p(r7)     // Catch: java.lang.Throwable -> L128 androidx.glance.appwidget.protobuf.A.a -> L12c
            r12 = 3
            r4.v(r12)     // Catch: java.lang.Throwable -> L128 androidx.glance.appwidget.protobuf.A.a -> L12c
            r4.b(r5, r11, r6)     // Catch: java.lang.Throwable -> L128 androidx.glance.appwidget.protobuf.A.a -> L12c
            r1.S(r2, r7, r3, r5)     // Catch: java.lang.Throwable -> L128 androidx.glance.appwidget.protobuf.A.a -> L12c
            r2 = r3
            r11 = r4
            r14 = r6
            r19 = r10
            r10 = r1
            goto L81b
        L128:
            r0 = move-exception
            r2 = r3
            goto L73
        L12c:
            r2 = r3
            r11 = r4
            goto Lc9
        L12f:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 0
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            long r17 = r5.t()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Long r5 = java.lang.Long.valueOf(r17)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
        L149:
            r10 = r1
            r2 = r3
            r11 = r4
            r14 = r6
            goto L81b
        L14f:
            r0 = move-exception
        L150:
            r2 = r3
            goto L75
        L153:
            r10 = r1
            r2 = r3
        L155:
            r11 = r4
            r14 = r6
        L157:
            r5 = r13
            goto L830
        L15a:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 0
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            int r5 = r5.s()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L175:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 1
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            long r17 = r5.r()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Long r5 = java.lang.Long.valueOf(r17)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L190:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 5
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            int r5 = r5.q()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L1ab:
            r15 = r5
            r19 = r10
            r5 = r11
            r12 = 0
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            int r5 = r5.k()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.z$c r10 = r1.n(r7)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            if (r10 == 0) goto L1ce
            boolean r10 = r10.a()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            if (r10 == 0) goto L1c4
            goto L1ce
        L1c4:
            java.lang.Object r5 = androidx.glance.appwidget.protobuf.h0.m(r3, r2, r5, r13, r15)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r10 = r1
            r2 = r3
            r11 = r4
            r14 = r6
            goto L85e
        L1ce:
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L1de:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 0
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            int r5 = r5.x()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L1fa:
            r15 = r5
            r19 = r10
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.i r5 = r4.e()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L20d:
            r15 = r5
            r19 = r10
            java.lang.Object r5 = r1.A(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.S r5 = (androidx.glance.appwidget.protobuf.S) r5     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.g0 r10 = r1.p(r7)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r11 = 2
            r4.v(r11)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r4.c(r5, r10, r6)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.S(r2, r7, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L226:
            r15 = r5
            r19 = r10
            r1.L(r14, r4, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L231:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 0
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            boolean r5 = r5.h()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L24d:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 5
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            int r5 = r5.l()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L269:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 1
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            long r17 = r5.m()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Long r5 = java.lang.Long.valueOf(r17)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L285:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 0
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            int r5 = r5.o()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L2a1:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 0
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            long r17 = r5.y()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Long r5 = java.lang.Long.valueOf(r17)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L2bd:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 0
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            long r17 = r5.p()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Long r5 = java.lang.Long.valueOf(r17)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L2d9:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 5
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            float r5 = r5.n()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Float r5 = java.lang.Float.valueOf(r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L2f5:
            r15 = r5
            r19 = r10
            r5 = r11
            long r10 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r12 = 1
            r4.v(r12)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            double r17 = r5.j()     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            java.lang.Double r5 = java.lang.Double.valueOf(r17)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            androidx.glance.appwidget.protobuf.p0.p(r10, r3, r5)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.P(r2, r7, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            goto L149
        L311:
            r15 = r5
            r19 = r10
            java.lang.Object r2 = r1.o(r7)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            r1.w(r3, r7, r2, r4)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
            throw r16     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L153
        L31c:
            r15 = r5
            r19 = r10
            long r3 = C(r14)     // Catch: java.lang.Throwable -> L343 androidx.glance.appwidget.protobuf.A.a -> L349
            androidx.glance.appwidget.protobuf.g0 r6 = r1.p(r7)     // Catch: java.lang.Throwable -> L343 androidx.glance.appwidget.protobuf.A.a -> L349
            r2 = r23
            r5 = r24
            r7 = r25
            r1.J(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L338 androidx.glance.appwidget.protobuf.A.a -> L33d
            r10 = r1
            r3 = r2
            r11 = r5
        L333:
            r14 = r25
            r2 = r3
            goto L81b
        L338:
            r0 = move-exception
            r10 = r1
            r3 = r2
            goto L150
        L33d:
            r14 = r25
            r10 = r1
            r11 = r5
            goto L157
        L343:
            r0 = move-exception
            r3 = r23
            r10 = r1
            goto L150
        L349:
            r2 = r23
            r11 = r24
            r14 = r25
            r10 = r1
            goto L157
        L352:
            r11 = r4
            r15 = r5
            r19 = r10
            r10 = r1
            long r1 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r1, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            r11.q(r1)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            goto L333
        L363:
            r14 = r25
            r2 = r3
            goto L157
        L368:
            r11 = r4
            r15 = r5
            r19 = r10
            r10 = r1
            long r1 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r1, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            r11.p(r1)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            goto L333
        L379:
            r11 = r4
            r15 = r5
            r19 = r10
            r10 = r1
            long r1 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r1, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            r11.o(r1)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            goto L333
        L38a:
            r11 = r4
            r15 = r5
            r19 = r10
            r10 = r1
            long r1 = C(r14)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r1, r3)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            r11.n(r1)     // Catch: java.lang.Throwable -> L14f androidx.glance.appwidget.protobuf.A.a -> L363
            goto L333
        L39b:
            r11 = r4
            r15 = r5
            r19 = r10
            r10 = r1
            long r4 = C(r14)     // Catch: java.lang.Throwable -> L3cd androidx.glance.appwidget.protobuf.A.a -> L3d1
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r4, r3)     // Catch: java.lang.Throwable -> L3cd androidx.glance.appwidget.protobuf.A.a -> L3d1
            r11.h(r1)     // Catch: java.lang.Throwable -> L3cd androidx.glance.appwidget.protobuf.A.a -> L3d1
            androidx.glance.appwidget.protobuf.z$c r4 = r10.n(r7)     // Catch: java.lang.Throwable -> L3cd androidx.glance.appwidget.protobuf.A.a -> L3d1
            r5 = r3
            r3 = r1
            r1 = r5
            r5 = r13
            r6 = r15
            java.lang.Object r5 = androidx.glance.appwidget.protobuf.h0.j(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L3bf androidx.glance.appwidget.protobuf.A.a -> L3c6
            r2 = r1
            r15 = r21
        L3bb:
            r14 = r25
            goto L85e
        L3bf:
            r0 = move-exception
            r2 = r1
        L3c1:
            r15 = r21
        L3c3:
            r4 = r5
            goto L870
        L3c6:
            r15 = r21
        L3c8:
            r14 = r25
            r2 = r1
            goto L830
        L3cd:
            r0 = move-exception
            r2 = r3
            r5 = r13
            goto L3c1
        L3d1:
            r5 = r13
            r15 = r21
            r14 = r25
            r2 = r3
            goto L830
        L3d9:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.s(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
        L3ea:
            r15 = r21
            r14 = r25
            r13 = r5
            goto L81b
        L3f1:
            r15 = r21
        L3f3:
            r14 = r25
            goto L830
        L3f7:
            r0 = move-exception
            goto L3c1
        L3f9:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.d(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L40b:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.i(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L41d:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.j(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L42f:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.l(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L441:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.t(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L453:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.m(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L465:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.k(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L478:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.g(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L48b:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.q(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L49e:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.p(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L4b1:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.o(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L4c4:
            r2 = r3
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            r11.n(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L3f1 java.lang.Throwable -> L3f7
            goto L3ea
        L4d7:
            r11 = r4
            r19 = r10
            r5 = r13
            r10 = r1
            r1 = r2
            r2 = r3
            long r3 = C(r14)     // Catch: java.lang.Throwable -> L504 androidx.glance.appwidget.protobuf.A.a -> L50a
            androidx.glance.appwidget.protobuf.z$e r3 = r12.a(r3, r2)     // Catch: java.lang.Throwable -> L504 androidx.glance.appwidget.protobuf.A.a -> L50a
            r11.h(r3)     // Catch: java.lang.Throwable -> L504 androidx.glance.appwidget.protobuf.A.a -> L50a
            androidx.glance.appwidget.protobuf.z$c r4 = r10.n(r7)     // Catch: java.lang.Throwable -> L504 androidx.glance.appwidget.protobuf.A.a -> L50a
            r6 = r2
            r2 = r1
            r1 = r6
            r6 = r21
            java.lang.Object r5 = androidx.glance.appwidget.protobuf.h0.j(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4fa androidx.glance.appwidget.protobuf.A.a -> L500
            r2 = r1
            r15 = r6
            goto L3bb
        L4fa:
            r0 = move-exception
            r2 = r1
            r13 = r5
            r15 = r6
            goto L75
        L500:
            r13 = r5
            r15 = r6
            goto L3c8
        L504:
            r0 = move-exception
            r15 = r21
            r13 = r5
            goto L75
        L50a:
            r15 = r21
            r13 = r5
            goto L3f3
        L50f:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L524 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L524 java.lang.Throwable -> L528
            r11.s(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L524 java.lang.Throwable -> L528
        L520:
            r14 = r25
            goto L81b
        L524:
            r14 = r25
            goto L157
        L528:
            r0 = move-exception
            goto L75
        L52b:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r10 = r1
            long r3 = C(r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L524 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L524 java.lang.Throwable -> L528
            r11.f(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L524 java.lang.Throwable -> L528
            goto L520
        L53d:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r10 = r1
            androidx.glance.appwidget.protobuf.g0 r5 = r10.p(r7)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L524 java.lang.Throwable -> L528
            r6 = r25
            r3 = r14
            r1.K(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L552 androidx.glance.appwidget.protobuf.A.a -> L555
            r10 = r1
            r11 = r4
            r14 = r6
            goto L81b
        L552:
            r0 = move-exception
            goto L822
        L555:
            r10 = r1
            goto L155
        L558:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            r10.M(r3, r11, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L565:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.d(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L57a:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.i(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L58f:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.j(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L5a4:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.l(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L5b9:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.t(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L5ce:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.m(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L5e3:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.k(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L5f8:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$e r1 = r12.a(r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.g(r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L60d:
            r2 = r3
            r11 = r4
            r15 = r5
            r14 = r6
            r19 = r10
            r10 = r1
            java.lang.Object r1 = r10.z(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.S r1 = (androidx.glance.appwidget.protobuf.S) r1     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.g0 r3 = r10.p(r7)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 3
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.b(r1, r3, r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.R(r2, r7, r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L62a:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 0
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            long r5 = r5.t()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.o(r2, r3, r5)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L647:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 0
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            int r1 = r5.s()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.n(r1, r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L664:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 1
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            long r5 = r5.r()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.o(r2, r3, r5)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L681:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 5
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            int r1 = r5.q()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.n(r1, r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L69e:
            r15 = r5
            r19 = r10
            r5 = r11
            r12 = 0
            r10 = r1
            r1 = r2
            r2 = r3
            r11 = r4
            r3 = r14
            r14 = r6
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            int r4 = r5.k()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.z$c r5 = r10.n(r7)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            if (r5 == 0) goto L6c3
            boolean r5 = r5.a()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            if (r5 == 0) goto L6bd
            goto L6c3
        L6bd:
            java.lang.Object r5 = androidx.glance.appwidget.protobuf.h0.m(r2, r1, r4, r13, r15)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L85e
        L6c3:
            long r5 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.n(r4, r5, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L6cf:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 0
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            int r1 = r5.x()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.n(r1, r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L6ec:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.i r1 = r11.e()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.p(r3, r2, r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L704:
            r2 = r3
            r11 = r4
            r15 = r5
            r14 = r6
            r19 = r10
            r10 = r1
            java.lang.Object r1 = r10.z(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.S r1 = (androidx.glance.appwidget.protobuf.S) r1     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.g0 r3 = r10.p(r7)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r4 = 2
            r11.v(r4)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r11.c(r1, r3, r14)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.R(r2, r7, r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L721:
            r2 = r3
            r11 = r4
            r15 = r5
            r19 = r10
            r3 = r14
            r10 = r1
            r14 = r6
            r10.L(r3, r11, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L731:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 0
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            boolean r1 = r5.h()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r5.k(r1, r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L750:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 5
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            int r1 = r5.l()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.n(r1, r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L76d:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 1
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            long r5 = r5.m()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.o(r2, r3, r5)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L78a:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 0
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            int r1 = r5.o()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.n(r1, r3, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L7a7:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 0
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            long r5 = r5.y()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.o(r2, r3, r5)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L7c4:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 0
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            long r5 = r5.p()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0.o(r2, r3, r5)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L7e0:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 5
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            float r1 = r5.n()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r5.n(r2, r3, r1)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            goto L81b
        L7fe:
            r2 = r3
            r15 = r5
            r19 = r10
            r5 = r11
            r3 = r14
            r10 = r1
            r11 = r4
            r14 = r6
            long r3 = C(r3)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r12 = 1
            r11.v(r12)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            double r5 = r5.j()     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            androidx.glance.appwidget.protobuf.p0$e r1 = androidx.glance.appwidget.protobuf.p0.f31362c     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r1.m(r2, r3, r5)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
            r10.O(r7, r2)     // Catch: androidx.glance.appwidget.protobuf.A.a -> L157 java.lang.Throwable -> L528
        L81b:
            r5 = r13
            goto L85e
        L81d:
            r0 = move-exception
            r2 = r3
            r15 = r5
            r19 = r10
        L822:
            r10 = r1
            goto L75
        L825:
            r2 = r3
            r15 = r5
            r14 = r6
            r19 = r10
            r16 = r11
            r10 = r1
            r11 = r4
            goto L157
        L830:
            r15.getClass()     // Catch: java.lang.Throwable -> L83c
            if (r5 != 0) goto L839
            androidx.glance.appwidget.protobuf.n0 r5 = r15.f(r2)     // Catch: java.lang.Throwable -> L83c
        L839:
            r4 = r5
            r12 = 0
            goto L83f
        L83c:
            r0 = move-exception
            goto L3c3
        L83f:
            boolean r1 = r15.l(r12, r11, r4)     // Catch: java.lang.Throwable -> L868
            if (r1 != 0) goto L85d
            r0 = r19
        L847:
            if (r0 >= r9) goto L857
            r3 = r8[r0]
            r6 = r23
            r1 = r10
            r5 = r15
            r1.m(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            r10 = r20
            goto L847
        L857:
            if (r4 == 0) goto L85c
            r15.n(r2, r4)
        L85c:
            return
        L85d:
            r5 = r4
        L85e:
            r1 = r20
            r4 = r11
            r6 = r14
            r11 = r16
            r10 = r19
            goto L10
        L868:
            r0 = move-exception
            goto L870
        L86a:
            r0 = move-exception
            goto L23
        L86d:
            r0 = move-exception
            goto L23
        L870:
            r10 = r19
        L872:
            if (r10 >= r9) goto L881
            r3 = r8[r10]
            r6 = r23
            r1 = r20
            r5 = r15
            r1.m(r2, r3, r4, r5, r6)
            int r10 = r10 + 1
            goto L872
        L881:
            r5 = r15
            if (r4 == 0) goto L887
            r5.n(r2, r4)
        L887:
            throw r0
    }

    public final void w(java.lang.Object r4, int r5, java.lang.Object r6, androidx.glance.appwidget.protobuf.C2888k r7) throws java.io.IOException {
            r3 = this;
            int r5 = r3.U(r5)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r0
            long r0 = (long) r5
            androidx.glance.appwidget.protobuf.p0$e r5 = androidx.glance.appwidget.protobuf.p0.f31362c
            java.lang.Object r5 = r5.i(r0, r4)
            androidx.glance.appwidget.protobuf.M r3 = r3.f31255o
            if (r5 == 0) goto L25
            boolean r2 = r3.g(r5)
            if (r2 == 0) goto L2c
            androidx.glance.appwidget.protobuf.L r2 = r3.h()
            r3.a(r2, r5)
            androidx.glance.appwidget.protobuf.p0.p(r0, r4, r2)
            r5 = r2
            goto L2c
        L25:
            androidx.glance.appwidget.protobuf.L r5 = r3.h()
            androidx.glance.appwidget.protobuf.p0.p(r0, r4, r5)
        L2c:
            r3.c(r5)
            r3.b(r6)
            r3 = 2
            r7.v(r3)
            androidx.glance.appwidget.protobuf.j r3 = r7.f31331a
            int r4 = r3.x()
            r3.g(r4)
            r3 = 0
            throw r3
    }

    public final void x(java.lang.Object r6, int r7, java.lang.Object r8) {
            r5 = this;
            boolean r0 = r5.r(r7, r8)
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r5.U(r7)
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r1
            long r0 = (long) r0
            sun.misc.Unsafe r2 = androidx.glance.appwidget.protobuf.V.f31241q
            java.lang.Object r3 = r2.getObject(r8, r0)
            if (r3 == 0) goto L53
            androidx.glance.appwidget.protobuf.g0 r8 = r5.p(r7)
            boolean r4 = r5.r(r7, r6)
            if (r4 != 0) goto L3a
            boolean r4 = t(r3)
            if (r4 != 0) goto L2c
            r2.putObject(r6, r0, r3)
            goto L36
        L2c:
            java.lang.Object r4 = r8.d()
            r8.a(r4, r3)
            r2.putObject(r6, r0, r4)
        L36:
            r5.O(r7, r6)
            return
        L3a:
            java.lang.Object r5 = r2.getObject(r6, r0)
            boolean r7 = t(r5)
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
            int[] r5 = r5.f31242a
            r5 = r5[r7]
            r0.append(r5)
            java.lang.String r5 = " is present but null: "
            r0.append(r5)
            r0.append(r8)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
    }

    public final void y(java.lang.Object r7, int r8, java.lang.Object r9) {
            r6 = this;
            int[] r0 = r6.f31242a
            r1 = r0[r8]
            boolean r2 = r6.u(r1, r8, r9)
            if (r2 != 0) goto Lb
            return
        Lb:
            int r2 = r6.U(r8)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r3
            long r2 = (long) r2
            sun.misc.Unsafe r4 = androidx.glance.appwidget.protobuf.V.f31241q
            java.lang.Object r5 = r4.getObject(r9, r2)
            if (r5 == 0) goto L57
            androidx.glance.appwidget.protobuf.g0 r9 = r6.p(r8)
            boolean r0 = r6.u(r1, r8, r7)
            if (r0 != 0) goto L3e
            boolean r0 = t(r5)
            if (r0 != 0) goto L30
            r4.putObject(r7, r2, r5)
            goto L3a
        L30:
            java.lang.Object r0 = r9.d()
            r9.a(r0, r5)
            r4.putObject(r7, r2, r0)
        L3a:
            r6.P(r1, r8, r7)
            return
        L3e:
            java.lang.Object r6 = r4.getObject(r7, r2)
            boolean r8 = t(r6)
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

    public final java.lang.Object z(int r4, java.lang.Object r5) {
            r3 = this;
            androidx.glance.appwidget.protobuf.g0 r0 = r3.p(r4)
            int r1 = r3.U(r4)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            boolean r3 = r3.r(r4, r5)
            if (r3 != 0) goto L18
            java.lang.Object r3 = r0.d()
            return r3
        L18:
            sun.misc.Unsafe r3 = androidx.glance.appwidget.protobuf.V.f31241q
            java.lang.Object r3 = r3.getObject(r5, r1)
            boolean r4 = t(r3)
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
