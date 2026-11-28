package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T<T> implements com.google.crypto.tink.shaded.protobuf.f0<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f55393q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final sun.misc.Unsafe f55394r = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f55395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f55396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.P f55399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f55400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f55402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f55403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f55404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f55405k;
    public final com.google.crypto.tink.shaded.protobuf.V l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.F f55406m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.l0<?, ?> f55407n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4865p<?> f55408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.K f55409p;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            com.google.crypto.tink.shaded.protobuf.T.f55393q = r0
            sun.misc.Unsafe r0 = com.google.crypto.tink.shaded.protobuf.p0.i()
            com.google.crypto.tink.shaded.protobuf.T.f55394r = r0
            return
    }

    public T(int[] r1, java.lang.Object[] r2, int r3, int r4, com.google.crypto.tink.shaded.protobuf.P r5, boolean r6, int[] r7, int r8, int r9, com.google.crypto.tink.shaded.protobuf.V r10, com.google.crypto.tink.shaded.protobuf.F r11, com.google.crypto.tink.shaded.protobuf.l0 r12, com.google.crypto.tink.shaded.protobuf.AbstractC4865p r13, com.google.crypto.tink.shaded.protobuf.K r14) {
            r0 = this;
            r0.<init>()
            r0.f55395a = r1
            r0.f55396b = r2
            r0.f55397c = r3
            r0.f55398d = r4
            boolean r1 = r5 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4871w
            r0.f55401g = r1
            r0.f55402h = r6
            if (r13 == 0) goto L1b
            boolean r1 = r13.e(r5)
            if (r1 == 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            r0.f55400f = r1
            r0.f55403i = r7
            r0.f55404j = r8
            r0.f55405k = r9
            r0.l = r10
            r0.f55406m = r11
            r0.f55407n = r12
            r0.f55408o = r13
            r0.f55399e = r5
            r0.f55409p = r14
            return
    }

    public static <T> com.google.crypto.tink.shaded.protobuf.T<T> A(com.google.crypto.tink.shaded.protobuf.d0 r36, com.google.crypto.tink.shaded.protobuf.V r37, com.google.crypto.tink.shaded.protobuf.F r38, com.google.crypto.tink.shaded.protobuf.l0<?, ?> r39, com.google.crypto.tink.shaded.protobuf.AbstractC4865p<?> r40, com.google.crypto.tink.shaded.protobuf.K r41) {
            r0 = r36
            com.google.crypto.tink.shaded.protobuf.a0 r1 = r0.c()
            com.google.crypto.tink.shaded.protobuf.a0 r2 = com.google.crypto.tink.shaded.protobuf.a0.PROTO3
            r3 = 0
            if (r1 != r2) goto Ld
            r11 = 1
            goto Le
        Ld:
            r11 = r3
        Le:
            java.lang.String r1 = r0.f55426b
            int r2 = r1.length()
            char r5 = r1.charAt(r3)
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r7) goto L35
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r8 = 1
            r9 = 13
        L22:
            int r10 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r7) goto L32
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r9
            r5 = r5 | r8
            int r9 = r9 + 13
            r8 = r10
            goto L22
        L32:
            int r8 = r8 << r9
            r5 = r5 | r8
            goto L36
        L35:
            r10 = 1
        L36:
            int r8 = r10 + 1
            char r9 = r1.charAt(r10)
            if (r9 < r7) goto L55
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L42:
            int r12 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r7) goto L52
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r10
            r9 = r9 | r8
            int r10 = r10 + 13
            r8 = r12
            goto L42
        L52:
            int r8 = r8 << r10
            r9 = r9 | r8
            r8 = r12
        L55:
            if (r9 != 0) goto L62
            int[] r9 = com.google.crypto.tink.shaded.protobuf.T.f55393q
            r6 = r3
            r10 = r6
            r13 = r10
            r14 = r13
            r15 = r14
            r12 = r9
            r9 = r15
            goto L17e
        L62:
            int r9 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r7) goto L81
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L6e:
            int r12 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r7) goto L7e
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r8 = r8 | r9
            int r10 = r10 + 13
            r9 = r12
            goto L6e
        L7e:
            int r9 = r9 << r10
            r8 = r8 | r9
            r9 = r12
        L81:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r7) goto La0
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L8d:
            int r13 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r7) goto L9d
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r12
            r9 = r9 | r10
            int r12 = r12 + 13
            r10 = r13
            goto L8d
        L9d:
            int r10 = r10 << r12
            r9 = r9 | r10
            r10 = r13
        La0:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r7) goto Lbf
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        Lac:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r7) goto Lbc
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r10 = r10 | r12
            int r13 = r13 + 13
            r12 = r14
            goto Lac
        Lbc:
            int r12 = r12 << r13
            r10 = r10 | r12
            r12 = r14
        Lbf:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r7) goto Lde
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        Lcb:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r7) goto Ldb
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto Lcb
        Ldb:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        Lde:
            int r14 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r7) goto Lff
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        Lea:
            int r16 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r7) goto Lfb
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto Lea
        Lfb:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        Lff:
            int r15 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r7) goto L122
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L10b:
            int r17 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r7) goto L11d
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L10b
        L11d:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L122:
            int r16 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r7) goto L148
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            r3 = r16
            r16 = 13
        L130:
            int r18 = r3 + 1
            char r3 = r1.charAt(r3)
            if (r3 < r7) goto L142
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            int r3 = r3 << r16
            r15 = r15 | r3
            int r16 = r16 + 13
            r3 = r18
            goto L130
        L142:
            int r3 = r3 << r16
            r15 = r15 | r3
            r3 = r18
            goto L14a
        L148:
            r3 = r16
        L14a:
            int r16 = r3 + 1
            char r3 = r1.charAt(r3)
            if (r3 < r7) goto L16f
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r6 = r16
            r16 = 13
        L158:
            int r19 = r6 + 1
            char r6 = r1.charAt(r6)
            if (r6 < r7) goto L16a
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r16
            r3 = r3 | r6
            int r16 = r16 + 13
            r6 = r19
            goto L158
        L16a:
            int r6 = r6 << r16
            r3 = r3 | r6
            r16 = r19
        L16f:
            int r6 = r3 + r14
            int r6 = r6 + r15
            int[] r6 = new int[r6]
            int r15 = r8 * 2
            int r15 = r15 + r9
            r9 = r12
            r12 = r6
            r6 = r13
            r13 = r3
            r3 = r8
            r8 = r16
        L17e:
            sun.misc.Unsafe r4 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            com.google.crypto.tink.shaded.protobuf.P r7 = r0.f55425a
            java.lang.Class r7 = r7.getClass()
            r20 = r3
            int r3 = r6 * 3
            int[] r3 = new int[r3]
            r21 = r3
            r3 = 2
            int r6 = r6 * r3
            java.lang.Object[] r6 = new java.lang.Object[r6]
            int r14 = r14 + r13
            r24 = r13
            r25 = r14
            r3 = 0
            r22 = 0
        L19a:
            if (r8 >= r2) goto L427
            int r26 = r8 + 1
            char r8 = r1.charAt(r8)
            r27 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r8 < r2) goto L1ce
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r2 = r26
            r26 = 13
        L1af:
            int r28 = r2 + 1
            char r2 = r1.charAt(r2)
            r29 = r5
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r5) goto L1c8
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r26
            r8 = r8 | r2
            int r26 = r26 + 13
            r2 = r28
            r5 = r29
            goto L1af
        L1c8:
            int r2 = r2 << r26
            r8 = r8 | r2
            r2 = r28
            goto L1d2
        L1ce:
            r29 = r5
            r2 = r26
        L1d2:
            int r5 = r2 + 1
            char r2 = r1.charAt(r2)
            r26 = r5
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r5) goto L204
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            r5 = r26
            r26 = 13
        L1e5:
            int r28 = r5 + 1
            char r5 = r1.charAt(r5)
            r30 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r2) goto L1fd
            r2 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r26
            r2 = r30 | r2
            int r26 = r26 + 13
            r5 = r28
            goto L1e5
        L1fd:
            int r2 = r5 << r26
            r2 = r30 | r2
            r5 = r28
            goto L206
        L204:
            r5 = r26
        L206:
            r26 = r6
            r6 = r2 & 255(0xff, float:3.57E-43)
            r28 = r8
            r8 = r2 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L216
            int r8 = r22 + 1
            r12[r22] = r3
            r22 = r8
        L216:
            java.lang.Object[] r8 = r0.f55427c
            r33 = r8
            r8 = 51
            if (r6 < r8) goto L2d5
            int r8 = r5 + 1
            char r5 = r1.charAt(r5)
            r30 = r8
            r8 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r8) goto L250
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r8 = r30
            r30 = 13
        L231:
            int r34 = r8 + 1
            char r8 = r1.charAt(r8)
            r35 = r5
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r8 < r5) goto L249
            r5 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r5 = r5 << r30
            r5 = r35 | r5
            int r30 = r30 + 13
            r8 = r34
            goto L231
        L249:
            int r5 = r8 << r30
            r5 = r35 | r5
            r8 = r34
            goto L252
        L250:
            r8 = r30
        L252:
            r30 = r5
            int r5 = r6 + (-51)
            r34 = r8
            r8 = 9
            if (r5 == r8) goto L260
            r8 = 17
            if (r5 != r8) goto L265
        L260:
            r35 = r9
            r8 = 1
            r9 = 2
            goto L285
        L265:
            r8 = 12
            if (r5 != r8) goto L283
            r5 = r29 & 1
            r8 = 1
            if (r5 != r8) goto L27f
            r5 = 3
            r35 = r9
            r9 = 2
            int r5 = J3.J.b(r3, r5, r9, r8)
            int r16 = r15 + 1
            r15 = r33[r15]
            r26[r5] = r15
            r15 = r16
            goto L291
        L27f:
            r35 = r9
            r9 = 2
            goto L291
        L283:
            r8 = 1
            goto L27f
        L285:
            r5 = 3
            int r5 = J3.J.b(r3, r5, r9, r8)
            int r8 = r15 + 1
            r15 = r33[r15]
            r26[r5] = r15
            r15 = r8
        L291:
            int r5 = r30 * 2
            r8 = r33[r5]
            boolean r9 = r8 instanceof java.lang.reflect.Field
            if (r9 == 0) goto L29c
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            goto L2a4
        L29c:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = N(r7, r8)
            r33[r5] = r8
        L2a4:
            long r8 = r4.objectFieldOffset(r8)
            int r8 = (int) r8
            int r5 = r5 + 1
            r9 = r33[r5]
            r30 = r5
            boolean r5 = r9 instanceof java.lang.reflect.Field
            if (r5 == 0) goto L2b7
            java.lang.reflect.Field r9 = (java.lang.reflect.Field) r9
        L2b5:
            r5 = r8
            goto L2c0
        L2b7:
            java.lang.String r9 = (java.lang.String) r9
            java.lang.reflect.Field r9 = N(r7, r9)
            r33[r30] = r9
            goto L2b5
        L2c0:
            long r8 = r4.objectFieldOffset(r9)
            int r8 = (int) r8
            r31 = r10
            r16 = r11
            r30 = r15
            r10 = r34
            r23 = 2
            r15 = r7
            r7 = r8
            r8 = r5
            r5 = 0
            goto L3ed
        L2d5:
            r35 = r9
            int r8 = r15 + 1
            r9 = r33[r15]
            java.lang.String r9 = (java.lang.String) r9
            java.lang.reflect.Field r9 = N(r7, r9)
            r30 = r8
            r8 = 9
            if (r6 == r8) goto L2eb
            r8 = 17
            if (r6 != r8) goto L2f3
        L2eb:
            r31 = r10
            r16 = r11
            r10 = 1
            r11 = 2
            goto L36e
        L2f3:
            r8 = 27
            if (r6 == r8) goto L2fb
            r8 = 49
            if (r6 != r8) goto L303
        L2fb:
            r31 = r10
            r16 = r11
            r10 = 1
            r11 = 2
            goto L362
        L303:
            r8 = 12
            if (r6 == r8) goto L348
            r8 = 30
            if (r6 == r8) goto L348
            r8 = 44
            if (r6 != r8) goto L310
            goto L348
        L310:
            r8 = 50
            if (r6 != r8) goto L342
            int r8 = r24 + 1
            r12[r24] = r3
            int r24 = r3 / 3
            r23 = 2
            int r24 = r24 * 2
            int r31 = r15 + 2
            r30 = r33[r30]
            r26[r24] = r30
            r32 = r8
            r8 = r2 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L339
            int r24 = r24 + 1
            int r8 = r15 + 3
            r15 = r33[r31]
            r26[r24] = r15
            r31 = r10
            r16 = r11
            r24 = r32
            goto L37b
        L339:
            r16 = r11
            r8 = r31
            r24 = r32
            r31 = r10
            goto L37b
        L342:
            r31 = r10
            r16 = r11
            r10 = 1
            goto L379
        L348:
            r8 = r29 & 1
            r31 = r10
            r10 = 1
            if (r8 != r10) goto L35f
            r8 = 3
            r16 = r11
            r11 = 2
            int r8 = J3.J.b(r3, r8, r11, r10)
            int r15 = r15 + 2
            r23 = r33[r30]
            r26[r8] = r23
        L35d:
            r8 = r15
            goto L37b
        L35f:
            r16 = r11
            goto L379
        L362:
            r8 = 3
            int r8 = J3.J.b(r3, r8, r11, r10)
            int r15 = r15 + 2
            r23 = r33[r30]
            r26[r8] = r23
            goto L35d
        L36e:
            r8 = 3
            int r8 = J3.J.b(r3, r8, r11, r10)
            java.lang.Class r11 = r9.getType()
            r26[r8] = r11
        L379:
            r8 = r30
        L37b:
            long r10 = r4.objectFieldOffset(r9)
            int r9 = (int) r10
            r10 = r29 & 1
            r15 = 1
            if (r10 != r15) goto L3d5
            r10 = 17
            if (r6 > r10) goto L3d5
            int r10 = r5 + 1
            char r5 = r1.charAt(r5)
            r11 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r11) goto L3af
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r19 = 13
        L398:
            int r30 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r11) goto L3aa
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r19
            r5 = r5 | r10
            int r19 = r19 + 13
            r10 = r30
            goto L398
        L3aa:
            int r10 = r10 << r19
            r5 = r5 | r10
            r10 = r30
        L3af:
            r23 = 2
            int r19 = r20 * 2
            int r30 = r5 / 32
            int r30 = r30 + r19
            r11 = r33[r30]
            boolean r15 = r11 instanceof java.lang.reflect.Field
            if (r15 == 0) goto L3c3
            java.lang.reflect.Field r11 = (java.lang.reflect.Field) r11
        L3bf:
            r15 = r7
            r30 = r8
            goto L3cc
        L3c3:
            java.lang.String r11 = (java.lang.String) r11
            java.lang.reflect.Field r11 = N(r7, r11)
            r33[r30] = r11
            goto L3bf
        L3cc:
            long r7 = r4.objectFieldOffset(r11)
            int r7 = (int) r7
            int r5 = r5 % 32
            r8 = r7
            goto L3dd
        L3d5:
            r15 = r7
            r30 = r8
            r23 = 2
            r10 = r5
            r5 = 0
            r8 = 0
        L3dd:
            r7 = 18
            if (r6 < r7) goto L3eb
            r7 = 49
            if (r6 > r7) goto L3eb
            int r7 = r25 + 1
            r12[r25] = r9
            r25 = r7
        L3eb:
            r7 = r8
            r8 = r9
        L3ed:
            int r9 = r3 + 1
            r21[r3] = r28
            int r11 = r3 + 2
            r28 = r1
            r1 = r2 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L3fc
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L3fd
        L3fc:
            r1 = 0
        L3fd:
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L404
            r2 = 268435456(0x10000000, float:2.524355E-29)
            goto L405
        L404:
            r2 = 0
        L405:
            r1 = r1 | r2
            int r2 = r6 << 20
            r1 = r1 | r2
            r1 = r1 | r8
            r21[r9] = r1
            int r3 = r3 + 3
            int r1 = r5 << 20
            r1 = r1 | r7
            r21[r11] = r1
            r8 = r10
            r7 = r15
            r11 = r16
            r6 = r26
            r2 = r27
            r1 = r28
            r5 = r29
            r15 = r30
            r10 = r31
            r9 = r35
            goto L19a
        L427:
            r26 = r6
            r35 = r9
            r31 = r10
            r16 = r11
            com.google.crypto.tink.shaded.protobuf.T r5 = new com.google.crypto.tink.shaded.protobuf.T
            com.google.crypto.tink.shaded.protobuf.P r10 = r0.f55425a
            r15 = r37
            r17 = r39
            r18 = r40
            r19 = r41
            r11 = r16
            r6 = r21
            r7 = r26
            r8 = r31
            r9 = r35
            r16 = r38
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r5
    }

    public static long B(int r2) {
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r0
            long r0 = (long) r2
            return r0
    }

    public static int C(long r1, java.lang.Object r3) {
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r1 = r0.i(r1, r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            return r1
    }

    public static long D(long r1, java.lang.Object r3) {
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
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

    public static int R(int r1) {
            r0 = 267386880(0xff00000, float:2.3665827E-29)
            r1 = r1 & r0
            int r1 = r1 >>> 20
            return r1
    }

    public static void V(int r1, java.lang.Object r2, com.google.crypto.tink.shaded.protobuf.t0 r3) throws java.io.IOException {
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto Le
            java.lang.String r2 = (java.lang.String) r2
            com.google.crypto.tink.shaded.protobuf.l r3 = (com.google.crypto.tink.shaded.protobuf.C4861l) r3
            com.google.crypto.tink.shaded.protobuf.k$a r3 = r3.f55490a
            r3.G1(r1, r2)
            return
        Le:
            com.google.crypto.tink.shaded.protobuf.h r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r2
            com.google.crypto.tink.shaded.protobuf.l r3 = (com.google.crypto.tink.shaded.protobuf.C4861l) r3
            r3.b(r1, r2)
            return
    }

    public static com.google.crypto.tink.shaded.protobuf.m0 p(java.lang.Object r2) {
            com.google.crypto.tink.shaded.protobuf.w r2 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r2
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r2.unknownFields
            com.google.crypto.tink.shaded.protobuf.m0 r1 = com.google.crypto.tink.shaded.protobuf.m0.f55493f
            if (r0 != r1) goto Lf
            com.google.crypto.tink.shaded.protobuf.m0 r0 = new com.google.crypto.tink.shaded.protobuf.m0
            r0.<init>()
            r2.unknownFields = r0
        Lf:
            return r0
    }

    public static java.util.List u(com.google.crypto.tink.shaded.protobuf.AbstractC4850a r1, long r2) {
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r1 = r0.i(r2, r1)
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    public static com.google.crypto.tink.shaded.protobuf.T z(com.google.crypto.tink.shaded.protobuf.N r1, com.google.crypto.tink.shaded.protobuf.V r2, com.google.crypto.tink.shaded.protobuf.F r3, com.google.crypto.tink.shaded.protobuf.l0 r4, com.google.crypto.tink.shaded.protobuf.AbstractC4865p r5, com.google.crypto.tink.shaded.protobuf.K r6) {
            boolean r0 = r1 instanceof com.google.crypto.tink.shaded.protobuf.d0
            if (r0 == 0) goto Lb
            com.google.crypto.tink.shaded.protobuf.d0 r1 = (com.google.crypto.tink.shaded.protobuf.d0) r1
            com.google.crypto.tink.shaded.protobuf.T r1 = A(r1, r2, r3, r4, r5, r6)
            return r1
        Lb:
            com.google.crypto.tink.shaded.protobuf.j0 r1 = (com.google.crypto.tink.shaded.protobuf.j0) r1
            r1 = 0
            throw r1
    }

    public final void E(java.lang.Object r4, byte[] r5, int r6, int r7, int r8, long r9, com.google.crypto.tink.shaded.protobuf.C4854e.a r11) throws java.io.IOException {
            r3 = this;
            sun.misc.Unsafe r0 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            java.lang.Object r8 = r3.n(r8)
            java.lang.Object r1 = r0.getObject(r4, r9)
            com.google.crypto.tink.shaded.protobuf.K r3 = r3.f55409p
            boolean r2 = r3.g(r1)
            if (r2 == 0) goto L1d
            com.google.crypto.tink.shaded.protobuf.J r2 = r3.h()
            r3.a(r2, r1)
            r0.putObject(r4, r9, r2)
            r1 = r2
        L1d:
            r3.b(r8)
            r3.c(r1)
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r5, r6, r11)
            int r4 = r11.f55429a
            if (r4 < 0) goto L31
            int r7 = r7 - r3
            if (r4 <= r7) goto L2f
            goto L31
        L2f:
            r3 = 0
            throw r3
        L31:
            com.google.crypto.tink.shaded.protobuf.z r3 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r3
    }

    public final int F(T r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, com.google.crypto.tink.shaded.protobuf.C4854e.a r29) throws java.io.IOException {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r21
            r8 = r22
            r3 = r23
            r9 = r26
            r4 = r28
            sun.misc.Unsafe r11 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            int r5 = r4 + 2
            int[] r6 = r0.f55395a
            r5 = r6[r5]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r6
            long r12 = (long) r5
            r5 = 2
            r6 = 5
            r14 = 0
            r7 = 1
            switch(r25) {
                case 51: goto L1e7;
                case 52: goto L1cc;
                case 53: goto L1b3;
                case 54: goto L1b3;
                case 55: goto L19a;
                case 56: goto L183;
                case 57: goto L16c;
                case 58: goto L14b;
                case 59: goto L110;
                case 60: goto Ldf;
                case 61: goto Lca;
                case 62: goto L19a;
                case 63: goto L97;
                case 64: goto L16c;
                case 65: goto L183;
                case 66: goto L7a;
                case 67: goto L5d;
                case 68: goto L26;
                default: goto L22;
            }
        L22:
            r15 = r19
            goto L202
        L26:
            r5 = 3
            if (r3 != r5) goto L22
            r2 = r2 & (-8)
            r6 = r2 | 4
            com.google.crypto.tink.shaded.protobuf.f0 r2 = r0.o(r4)
            r3 = r18
            r4 = r19
            r5 = r20
            r7 = r29
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.d(r2, r3, r4, r5, r6, r7)
            r6 = r7
            int r2 = r11.getInt(r1, r12)
            if (r2 != r8) goto L48
            java.lang.Object r14 = r11.getObject(r1, r9)
        L48:
            if (r14 != 0) goto L50
            java.lang.Object r2 = r6.f55431c
            r11.putObject(r1, r9, r2)
            goto L59
        L50:
            java.lang.Object r2 = r6.f55431c
            com.google.crypto.tink.shaded.protobuf.w r2 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r14, r2)
            r11.putObject(r1, r9, r2)
        L59:
            r11.putInt(r1, r12, r8)
            return r0
        L5d:
            r7 = r18
            r15 = r19
            r6 = r29
            if (r3 != 0) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r7, r15, r6)
            long r2 = r6.f55430b
            long r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.c(r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r11.putObject(r1, r9, r2)
            r11.putInt(r1, r12, r8)
            return r0
        L7a:
            r7 = r18
            r15 = r19
            r6 = r29
            if (r3 != 0) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r7, r15, r6)
            int r2 = r6.f55429a
            int r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.b(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r11.putObject(r1, r9, r2)
            r11.putInt(r1, r12, r8)
            return r0
        L97:
            r7 = r18
            r15 = r19
            r6 = r29
            if (r3 != 0) goto L202
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r7, r15, r6)
            int r5 = r6.f55429a
            com.google.crypto.tink.shaded.protobuf.y$c r0 = r0.m(r4)
            if (r0 == 0) goto Lbf
            boolean r0 = r0.a()
            if (r0 == 0) goto Lb2
            goto Lbf
        Lb2:
            com.google.crypto.tink.shaded.protobuf.m0 r0 = p(r1)
            long r4 = (long) r5
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r0.b(r2, r1)
            return r3
        Lbf:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r11.putObject(r1, r9, r0)
            r11.putInt(r1, r12, r8)
            return r3
        Lca:
            r7 = r18
            r15 = r19
            r6 = r29
            if (r3 != r5) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.a(r7, r15, r6)
            java.lang.Object r2 = r6.f55431c
            r11.putObject(r1, r9, r2)
            r11.putInt(r1, r12, r8)
            return r0
        Ldf:
            r7 = r18
            r15 = r19
            r6 = r29
            if (r3 != r5) goto L202
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.o(r4)
            r5 = r20
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.e(r0, r7, r15, r5, r6)
            int r2 = r11.getInt(r1, r12)
            if (r2 != r8) goto Lfb
            java.lang.Object r14 = r11.getObject(r1, r9)
        Lfb:
            if (r14 != 0) goto L103
            java.lang.Object r2 = r6.f55431c
            r11.putObject(r1, r9, r2)
            goto L10c
        L103:
            java.lang.Object r2 = r6.f55431c
            com.google.crypto.tink.shaded.protobuf.w r2 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r14, r2)
            r11.putObject(r1, r9, r2)
        L10c:
            r11.putInt(r1, r12, r8)
            return r0
        L110:
            r7 = r18
            r15 = r19
            r6 = r29
            if (r3 != r5) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r7, r15, r6)
            int r2 = r6.f55429a
            if (r2 != 0) goto L126
            java.lang.String r2 = ""
            r11.putObject(r1, r9, r2)
            goto L147
        L126:
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            r3 = r24 & r3
            if (r3 == 0) goto L13c
            int r3 = r0 + r2
            com.google.crypto.tink.shaded.protobuf.q0$b r4 = com.google.crypto.tink.shaded.protobuf.q0.f55518a
            boolean r3 = r4.c(r7, r0, r3)
            if (r3 == 0) goto L137
            goto L13c
        L137:
            com.google.crypto.tink.shaded.protobuf.z r0 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
            throw r0
        L13c:
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r3.<init>(r7, r0, r2, r4)
            r11.putObject(r1, r9, r3)
            int r0 = r0 + r2
        L147:
            r11.putInt(r1, r12, r8)
            return r0
        L14b:
            r0 = r18
            r15 = r19
            r6 = r29
            if (r3 != 0) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r0, r15, r6)
            long r2 = r6.f55430b
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L160
            goto L161
        L160:
            r7 = 0
        L161:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r7)
            r11.putObject(r1, r9, r2)
            r11.putInt(r1, r12, r8)
            return r0
        L16c:
            r0 = r18
            r15 = r19
            if (r3 != r6) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r15, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.putObject(r1, r9, r0)
            int r0 = r15 + 4
            r11.putInt(r1, r12, r8)
            return r0
        L183:
            r0 = r18
            r15 = r19
            if (r3 != r7) goto L202
            long r2 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r15, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r11.putObject(r1, r9, r0)
            int r0 = r15 + 8
            r11.putInt(r1, r12, r8)
            return r0
        L19a:
            r0 = r18
            r15 = r19
            r6 = r29
            if (r3 != 0) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r0, r15, r6)
            int r2 = r6.f55429a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r11.putObject(r1, r9, r2)
            r11.putInt(r1, r12, r8)
            return r0
        L1b3:
            r0 = r18
            r15 = r19
            r6 = r29
            if (r3 != 0) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r0, r15, r6)
            long r2 = r6.f55430b
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r11.putObject(r1, r9, r2)
            r11.putInt(r1, r12, r8)
            return r0
        L1cc:
            r0 = r18
            r15 = r19
            if (r3 != r6) goto L202
            int r0 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r15, r0)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r11.putObject(r1, r9, r0)
            int r0 = r15 + 4
            r11.putInt(r1, r12, r8)
            return r0
        L1e7:
            r0 = r18
            r15 = r19
            if (r3 != r7) goto L202
            long r2 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r15, r0)
            double r2 = java.lang.Double.longBitsToDouble(r2)
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            r11.putObject(r1, r9, r0)
            int r0 = r15 + 8
            r11.putInt(r1, r12, r8)
            return r0
        L202:
            return r15
    }

    public final int G(T r25, byte[] r26, int r27, int r28, int r29, com.google.crypto.tink.shaded.protobuf.C4854e.a r30) throws java.io.IOException {
            r24 = this;
            r0 = r24
            r2 = r25
            r1 = r26
            r4 = r28
            r5 = r30
            sun.misc.Unsafe r9 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            r3 = r27
            r6 = -1
            r7 = 0
            r8 = -1
            r12 = 0
            r13 = 0
        L13:
            if (r3 >= r4) goto L467
            int r13 = r3 + 1
            r3 = r1[r3]
            if (r3 >= 0) goto L21
            int r13 = com.google.crypto.tink.shaded.protobuf.C4854e.j(r3, r1, r13, r5)
            int r3 = r5.f55429a
        L21:
            r22 = r13
            r13 = r3
            r3 = r22
            int r14 = r13 >>> 3
            r16 = r7
            r7 = r13 & 7
            int r10 = r0.f55398d
            int r11 = r0.f55397c
            r1 = 3
            if (r14 <= r6) goto L43
            int r6 = r16 / 3
            if (r14 < r11) goto L3e
            if (r14 > r10) goto L3e
            int r6 = r0.Q(r14, r6)
            goto L3f
        L3e:
            r6 = -1
        L3f:
            r10 = 0
        L40:
            r11 = r6
            r6 = -1
            goto L50
        L43:
            if (r14 < r11) goto L4d
            if (r14 > r10) goto L4d
            r10 = 0
            int r6 = r0.Q(r14, r10)
            goto L40
        L4d:
            r10 = 0
            r6 = -1
            goto L40
        L50:
            if (r11 != r6) goto L65
            r16 = r9
            r7 = r10
            r17 = r7
            r21 = r12
            r6 = r14
            r15 = 0
            r10 = r29
            r9 = r2
            r2 = r3
            r14 = r5
            r12 = r8
            r5 = r13
            r8 = r0
            goto L3f9
        L65:
            int r6 = r11 + 1
            int[] r10 = r0.f55395a
            r6 = r10[r6]
            int r1 = R(r6)
            r18 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r3
            r3 = r6 & r18
            r20 = r14
            long r14 = (long) r3
            r3 = 17
            if (r1 > r3) goto L2f2
            int r3 = r11 + 2
            r3 = r10[r3]
            int r10 = r3 >>> 20
            r4 = 1
            int r10 = r4 << r10
            r3 = r3 & r18
            r18 = r10
            r10 = -1
            if (r3 == r8) goto L9c
            if (r8 == r10) goto L93
            long r4 = (long) r8
            r9.putInt(r2, r4, r12)
        L93:
            long r4 = (long) r3
            int r4 = r9.getInt(r2, r4)
            r12 = r3
            r21 = r4
            goto L9f
        L9c:
            r21 = r12
            r12 = r8
        L9f:
            r3 = 5
            switch(r1) {
                case 0: goto L2bf;
                case 1: goto L29c;
                case 2: goto L27a;
                case 3: goto L27a;
                case 4: goto L256;
                case 5: goto L235;
                case 6: goto L21b;
                case 7: goto L1f6;
                case 8: goto L1c4;
                case 9: goto L196;
                case 10: goto L17f;
                case 11: goto L256;
                case 12: goto L144;
                case 13: goto L21b;
                case 14: goto L235;
                case 15: goto L11d;
                case 16: goto Lec;
                case 17: goto Laf;
                default: goto La3;
            }
        La3:
            r8 = r26
            r14 = r30
            r15 = r11
            r10 = r19
            r11 = r9
            r9 = r28
            goto L2e2
        Laf:
            r1 = 3
            if (r7 != r1) goto La3
            int r1 = r20 << 3
            r7 = r1 | 4
            com.google.crypto.tink.shaded.protobuf.f0 r3 = r0.o(r11)
            r4 = r26
            r6 = r28
            r8 = r30
            r5 = r19
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.d(r3, r4, r5, r6, r7, r8)
            r1 = r8
            r8 = r4
            r4 = r21 & r18
            if (r4 != 0) goto Ld2
            java.lang.Object r4 = r1.f55431c
            r9.putObject(r2, r14, r4)
            goto Ldf
        Ld2:
            java.lang.Object r4 = r9.getObject(r2, r14)
            java.lang.Object r5 = r1.f55431c
            com.google.crypto.tink.shaded.protobuf.w r4 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r4, r5)
            r9.putObject(r2, r14, r4)
        Ldf:
            r4 = r21 | r18
            r5 = r1
            r1 = r8
            r7 = r11
            r8 = r12
            r6 = r20
            r12 = r4
            r4 = r28
            goto L13
        Lec:
            r8 = r26
            r1 = r30
            r4 = r19
            if (r7 != 0) goto L114
            int r7 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r8, r4, r1)
            long r3 = r1.f55430b
            long r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.c(r3)
            r3 = r14
            r14 = r1
            r1 = r9
            r9 = r28
            r1.putLong(r2, r3, r5)
            r3 = r21 | r18
            r4 = r9
            r5 = r14
            r6 = r20
            r9 = r1
            r1 = r8
            r8 = r12
            r12 = r3
            r3 = r7
            r7 = r11
            goto L13
        L114:
            r14 = r1
            r1 = r9
            r9 = r28
        L118:
            r10 = r4
            r15 = r11
        L11a:
            r11 = r1
            goto L2e2
        L11d:
            r8 = r26
            r1 = r9
            r5 = r14
            r4 = r19
            r9 = r28
            r14 = r30
            if (r7 != 0) goto L118
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r8, r4, r14)
            int r4 = r14.f55429a
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.b(r4)
            r1.putInt(r2, r5, r4)
        L136:
            r4 = r21 | r18
            r5 = r9
            r9 = r1
            r1 = r8
            r8 = r12
            r12 = r4
            r4 = r5
            r7 = r11
            r5 = r14
        L140:
            r6 = r20
            goto L13
        L144:
            r8 = r26
            r1 = r9
            r5 = r14
            r4 = r19
            r9 = r28
            r14 = r30
            if (r7 != 0) goto L118
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r8, r4, r14)
            int r4 = r14.f55429a
            com.google.crypto.tink.shaded.protobuf.y$c r7 = r0.m(r11)
            if (r7 == 0) goto L17b
            boolean r7 = r7.a()
            if (r7 == 0) goto L163
            goto L17b
        L163:
            com.google.crypto.tink.shaded.protobuf.m0 r5 = p(r2)
            long r6 = (long) r4
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r5.b(r13, r4)
            r4 = r9
            r7 = r11
            r5 = r14
            r6 = r20
            r9 = r1
            r1 = r8
            r8 = r12
        L177:
            r12 = r21
            goto L13
        L17b:
            r1.putInt(r2, r5, r4)
            goto L136
        L17f:
            r8 = r26
            r1 = r9
            r5 = r14
            r4 = r19
            r3 = 2
            r9 = r28
            r14 = r30
            if (r7 != r3) goto L118
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.a(r8, r4, r14)
            java.lang.Object r4 = r14.f55431c
            r1.putObject(r2, r5, r4)
            goto L136
        L196:
            r8 = r26
            r1 = r9
            r5 = r14
            r4 = r19
            r3 = 2
            r9 = r28
            r14 = r30
            if (r7 != r3) goto L118
            com.google.crypto.tink.shaded.protobuf.f0 r3 = r0.o(r11)
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.e(r3, r8, r4, r9, r14)
            r4 = r21 & r18
            if (r4 != 0) goto L1b5
            java.lang.Object r4 = r14.f55431c
            r1.putObject(r2, r5, r4)
            goto L136
        L1b5:
            java.lang.Object r4 = r1.getObject(r2, r5)
            java.lang.Object r7 = r14.f55431c
            com.google.crypto.tink.shaded.protobuf.w r4 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r4, r7)
            r1.putObject(r2, r5, r4)
            goto L136
        L1c4:
            r3 = r14
            r15 = r11
            r10 = r3
            r8 = r26
            r14 = r30
            r1 = r9
            r4 = r19
            r3 = 2
            r9 = r28
            if (r7 != r3) goto L1f2
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            r3 = r3 & r6
            if (r3 != 0) goto L1dd
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.g(r8, r4, r14)
            goto L1e1
        L1dd:
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.h(r8, r4, r14)
        L1e1:
            java.lang.Object r4 = r14.f55431c
            r1.putObject(r2, r10, r4)
        L1e6:
            r4 = r21 | r18
            r5 = r9
            r9 = r1
            r1 = r8
            r8 = r12
            r12 = r4
            r4 = r5
        L1ee:
            r5 = r14
            r7 = r15
            goto L140
        L1f2:
            r11 = r1
            r10 = r4
            goto L2e2
        L1f6:
            r22 = r14
            r15 = r11
            r10 = r22
            r8 = r26
            r14 = r30
            r1 = r9
            r4 = r19
            r9 = r28
            if (r7 != 0) goto L1f2
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r8, r4, r14)
            long r4 = r14.f55430b
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L214
            r4 = 1
            goto L215
        L214:
            r4 = 0
        L215:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r5.k(r4, r10, r2)
            goto L1e6
        L21b:
            r22 = r14
            r15 = r11
            r10 = r22
            r8 = r26
            r14 = r30
            r1 = r9
            r4 = r19
            r9 = r28
            if (r7 != r3) goto L1f2
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r4, r8)
            r1.putInt(r2, r10, r3)
            int r3 = r4 + 4
            goto L1e6
        L235:
            r3 = r14
            r15 = r11
            r10 = r3
            r8 = r26
            r14 = r30
            r1 = r9
            r4 = r19
            r3 = 1
            r9 = r28
            if (r7 != r3) goto L253
            long r5 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r4, r8)
            r22 = r10
            r10 = r4
            r3 = r22
            r1.putLong(r2, r3, r5)
            int r3 = r10 + 8
            goto L1e6
        L253:
            r10 = r4
            goto L11a
        L256:
            r8 = r26
            r1 = r9
            r3 = r14
            r10 = r19
            r9 = r28
            r14 = r30
            r15 = r11
            if (r7 != 0) goto L11a
            int r5 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r8, r10, r14)
            int r6 = r14.f55429a
            r1.putInt(r2, r3, r6)
            r3 = r21 | r18
            r4 = r9
            r7 = r15
            r6 = r20
            r9 = r1
            r1 = r8
            r8 = r12
            r12 = r3
            r3 = r5
            r5 = r14
            goto L13
        L27a:
            r8 = r26
            r1 = r9
            r3 = r14
            r10 = r19
            r9 = r28
            r14 = r30
            r15 = r11
            if (r7 != 0) goto L11a
            int r7 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r8, r10, r14)
            long r5 = r14.f55430b
            r1.putLong(r2, r3, r5)
            r11 = r1
            r1 = r21 | r18
            r3 = r12
            r12 = r1
            r1 = r8
            r8 = r3
            r3 = r7
        L298:
            r4 = r9
            r9 = r11
            goto L1ee
        L29c:
            r8 = r26
            r5 = r14
            r10 = r19
            r14 = r30
            r15 = r11
            r11 = r9
            r9 = r28
            if (r7 != r3) goto L2e2
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r10, r8)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            com.google.crypto.tink.shaded.protobuf.p0$e r3 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r3.n(r2, r5, r1)
            int r3 = r10 + 4
        L2b8:
            r1 = r21 | r18
            r4 = r12
            r12 = r1
            r1 = r8
            r8 = r4
            goto L298
        L2bf:
            r8 = r26
            r5 = r14
            r10 = r19
            r3 = 1
            r14 = r30
            r15 = r11
            r11 = r9
            r9 = r28
            if (r7 != r3) goto L2e2
            long r3 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r10, r8)
            double r3 = java.lang.Double.longBitsToDouble(r3)
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r22 = r5
            r5 = r3
            r3 = r22
            r1.m(r2, r3, r5)
            int r3 = r10 + 8
            goto L2b8
        L2e2:
            r8 = r0
            r9 = r2
            r2 = r10
            r16 = r11
            r5 = r13
            r7 = r15
            r6 = r20
            r15 = 0
            r17 = 0
            r10 = r29
            goto L3f9
        L2f2:
            r3 = r14
            r10 = r19
            r14 = r5
            r15 = r11
            r11 = r9
            r9 = r28
            r5 = 27
            if (r1 != r5) goto L34c
            r5 = 2
            if (r7 != r5) goto L33f
            java.lang.Object r1 = r11.getObject(r2, r3)
            com.google.crypto.tink.shaded.protobuf.y$d r1 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r1
            boolean r5 = r1.j()
            if (r5 != 0) goto L31f
            int r5 = r1.size()
            if (r5 != 0) goto L316
            r5 = 10
            goto L318
        L316:
            int r5 = r5 * 2
        L318:
            com.google.crypto.tink.shaded.protobuf.y$d r1 = r1.k(r5)
            r11.putObject(r2, r3, r1)
        L31f:
            r6 = r1
            com.google.crypto.tink.shaded.protobuf.f0 r1 = r0.o(r15)
            r3 = r26
            r5 = r9
            r4 = r10
            r2 = r13
            r7 = r14
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.f(r1, r2, r3, r4, r5, r6, r7)
            r5 = r2
            r2 = r25
            r4 = r28
            r3 = r1
            r13 = r5
            r9 = r11
            r7 = r15
            r6 = r20
            r1 = r26
        L33b:
            r5 = r30
            goto L13
        L33f:
            r27 = r8
            r3 = r10
            r16 = r11
            r21 = r12
            r12 = r15
            r15 = 0
            r17 = 0
            goto L3b1
        L34c:
            r5 = r13
            r2 = 49
            if (r1 > r2) goto L399
            r19 = r10
            long r9 = (long) r6
            r2 = r26
            r14 = r30
            r27 = r8
            r16 = r11
            r21 = r12
            r8 = r15
            r6 = r20
            r15 = 0
            r17 = 0
            r11 = r1
            r12 = r3
            r3 = r19
            r1 = r25
            r4 = r28
            int r7 = r0.I(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            r13 = r5
            r12 = r8
            if (r7 == r3) goto L388
            r0 = r24
            r2 = r25
            r1 = r26
            r8 = r27
            r4 = r28
            r5 = r30
            r3 = r7
            r7 = r12
            r9 = r16
            r6 = r20
            goto L177
        L388:
            r8 = r24
            r9 = r25
            r10 = r29
            r14 = r30
            r2 = r7
        L391:
            r7 = r12
            r5 = r13
            r6 = r20
        L395:
            r12 = r27
            goto L3f9
        L399:
            r9 = r1
            r13 = r5
            r27 = r8
            r16 = r11
            r21 = r12
            r12 = r15
            r15 = 0
            r17 = 0
            r22 = r3
            r3 = r10
            r10 = r22
            r0 = 50
            if (r9 != r0) goto L3cb
            r5 = 2
            if (r7 == r5) goto L3bb
        L3b1:
            r8 = r24
            r9 = r25
            r10 = r29
            r14 = r30
            r2 = r3
            goto L391
        L3bb:
            r0 = r24
            r1 = r25
            r2 = r26
            r4 = r28
            r8 = r30
            r6 = r10
            r5 = r12
            r0.E(r1, r2, r3, r4, r5, r6, r8)
            throw r15
        L3cb:
            r0 = r24
            r1 = r25
            r2 = r26
            r4 = r28
            r8 = r6
            r5 = r13
            r6 = r20
            r13 = r30
            int r7 = r0.F(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            r8 = r0
            r9 = r1
            r14 = r13
            if (r7 == r3) goto L3f4
            r1 = r26
            r4 = r28
            r13 = r5
            r3 = r7
            r0 = r8
            r2 = r9
            r7 = r12
            r5 = r14
            r9 = r16
            r12 = r21
            r8 = r27
            goto L13
        L3f4:
            r10 = r29
            r2 = r7
            r7 = r12
            goto L395
        L3f9:
            if (r5 != r10) goto L406
            if (r10 == 0) goto L406
            r4 = r28
            r3 = r2
            r13 = r5
        L401:
            r0 = r21
            r6 = -1
            goto L475
        L406:
            boolean r0 = r8.f55400f
            if (r0 == 0) goto L449
            com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
            com.google.crypto.tink.shaded.protobuf.o r1 = r14.f55432d
            if (r1 == r0) goto L449
            r1.getClass()
            com.google.crypto.tink.shaded.protobuf.o$a r0 = new com.google.crypto.tink.shaded.protobuf.o$a
            com.google.crypto.tink.shaded.protobuf.P r3 = r8.f55399e
            r0.<init>(r3, r6)
            java.util.Map<com.google.crypto.tink.shaded.protobuf.o$a, com.google.crypto.tink.shaded.protobuf.w$e<?, ?>> r1 = r1.f55502a
            java.lang.Object r0 = r1.get(r0)
            com.google.crypto.tink.shaded.protobuf.w$e r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.e) r0
            if (r0 != 0) goto L439
            com.google.crypto.tink.shaded.protobuf.m0 r4 = p(r9)
            r1 = r26
            r3 = r28
            r0 = r5
            r5 = r14
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.i(r0, r1, r2, r3, r4, r5)
            r5 = r0
            r4 = r28
        L437:
            r3 = r2
            goto L45b
        L439:
            r0 = r9
            com.google.crypto.tink.shaded.protobuf.w$c r0 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w.c) r0
            com.google.crypto.tink.shaded.protobuf.s<com.google.crypto.tink.shaded.protobuf.w$d> r1 = r0.extensions
            boolean r2 = r1.f55523b
            if (r2 == 0) goto L448
            com.google.crypto.tink.shaded.protobuf.s r1 = r1.a()
            r0.extensions = r1
        L448:
            throw r15
        L449:
            com.google.crypto.tink.shaded.protobuf.m0 r4 = p(r9)
            r1 = r26
            r3 = r28
            r0 = r5
            r5 = r30
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.i(r0, r1, r2, r3, r4, r5)
            r5 = r0
            r4 = r3
            goto L437
        L45b:
            r1 = r26
            r13 = r5
            r0 = r8
            r2 = r9
            r8 = r12
            r9 = r16
            r12 = r21
            goto L33b
        L467:
            r10 = r29
            r27 = r8
            r16 = r9
            r21 = r12
            r15 = 0
            r8 = r0
            r9 = r2
            r12 = r27
            goto L401
        L475:
            if (r12 == r6) goto L47d
            long r1 = (long) r12
            r11 = r16
            r11.putInt(r9, r1, r0)
        L47d:
            int r0 = r8.f55404j
        L47f:
            int r1 = r8.f55405k
            if (r0 >= r1) goto L48f
            int[] r1 = r8.f55403i
            r1 = r1[r0]
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r2 = r8.f55407n
            r8.l(r9, r1, r15, r2)
            int r0 = r0 + 1
            goto L47f
        L48f:
            if (r10 != 0) goto L499
            if (r3 != r4) goto L494
            goto L49d
        L494:
            com.google.crypto.tink.shaded.protobuf.z r0 = com.google.crypto.tink.shaded.protobuf.C4874z.e()
            throw r0
        L499:
            if (r3 > r4) goto L49e
            if (r13 != r10) goto L49e
        L49d:
            return r3
        L49e:
            com.google.crypto.tink.shaded.protobuf.z r0 = com.google.crypto.tink.shaded.protobuf.C4874z.e()
            throw r0
    }

    public final void H(java.lang.Object r24, byte[] r25, int r26, int r27, com.google.crypto.tink.shaded.protobuf.C4854e.a r28) throws java.io.IOException {
            r23 = this;
            r0 = r23
            r7 = r25
            r8 = r27
            r13 = r28
            sun.misc.Unsafe r1 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            r15 = -1
            r9 = 0
            r2 = r26
            r4 = r9
            r3 = r15
        L10:
            if (r2 >= r8) goto L2b1
            int r5 = r2 + 1
            r2 = r7[r2]
            if (r2 >= 0) goto L1e
            int r5 = com.google.crypto.tink.shaded.protobuf.C4854e.j(r2, r7, r5, r13)
            int r2 = r13.f55429a
        L1e:
            r10 = r5
            r5 = r2
            int r11 = r5 >>> 3
            r2 = r5 & 7
            int r6 = r0.f55398d
            int r12 = r0.f55397c
            if (r11 <= r3) goto L38
            int r4 = r4 / 3
            if (r11 < r12) goto L35
            if (r11 > r6) goto L35
            int r3 = r0.Q(r11, r4)
            goto L36
        L35:
            r3 = r15
        L36:
            r12 = r3
            goto L41
        L38:
            if (r11 < r12) goto L35
            if (r11 > r6) goto L35
            int r3 = r0.Q(r11, r9)
            goto L36
        L41:
            if (r12 != r15) goto L4b
            r15 = r1
            r12 = r9
            r16 = r12
            r2 = r10
            r14 = r11
            goto L294
        L4b:
            int r3 = r12 + 1
            int[] r4 = r0.f55395a
            r3 = r4[r3]
            r14 = r11
            int r11 = R(r3)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            r26 = r10
            long r9 = (long) r4
            r4 = 17
            r6 = 2
            if (r11 > r4) goto L1db
            r4 = 1
            r15 = 5
            switch(r11) {
                case 0: goto L1b7;
                case 1: goto L19f;
                case 2: goto L185;
                case 3: goto L185;
                case 4: goto L170;
                case 5: goto L156;
                case 6: goto L141;
                case 7: goto L121;
                case 8: goto Lfb;
                case 9: goto Ld5;
                case 10: goto Lc3;
                case 11: goto L170;
                case 12: goto Lb1;
                case 13: goto L141;
                case 14: goto L156;
                case 15: goto L97;
                case 16: goto L6f;
                default: goto L67;
            }
        L67:
            r4 = r26
            r15 = r1
            r9 = r5
            r16 = 0
            goto L265
        L6f:
            if (r2 != 0) goto L8c
            r11 = r26
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r7, r11, r13)
            long r2 = r13.f55430b
            long r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.c(r2)
            r2 = r24
            r3 = r9
            r1.putLong(r2, r3, r5)
            r9 = r1
            r1 = r2
            r1 = r9
            r2 = r11
        L87:
            r4 = r12
            r3 = r14
            r9 = 0
        L8a:
            r15 = -1
            goto L10
        L8c:
            r9 = r1
            r1 = r24
            r4 = r26
            r15 = r9
        L92:
            r16 = 0
            r9 = r5
            goto L265
        L97:
            r11 = r26
            r3 = r9
            r9 = r1
            r1 = r24
            if (r2 != 0) goto Lae
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r7, r11, r13)
            int r5 = r13.f55429a
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.b(r5)
            r9.putInt(r1, r3, r5)
        Lac:
            r1 = r9
            goto L87
        Lae:
            r15 = r9
            r4 = r11
            goto L92
        Lb1:
            r11 = r26
            r3 = r9
            r9 = r1
            r1 = r24
            if (r2 != 0) goto Lae
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r7, r11, r13)
            int r5 = r13.f55429a
            r9.putInt(r1, r3, r5)
            goto Lac
        Lc3:
            r11 = r26
            r3 = r9
            r9 = r1
            r1 = r24
            if (r2 != r6) goto Lae
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.a(r7, r11, r13)
            java.lang.Object r5 = r13.f55431c
            r9.putObject(r1, r3, r5)
            goto Lac
        Ld5:
            r11 = r26
            r3 = r9
            r9 = r1
            r1 = r24
            if (r2 != r6) goto Lae
            com.google.crypto.tink.shaded.protobuf.f0 r2 = r0.o(r12)
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.e(r2, r7, r11, r8, r13)
            java.lang.Object r5 = r9.getObject(r1, r3)
            if (r5 != 0) goto Lf1
            java.lang.Object r5 = r13.f55431c
            r9.putObject(r1, r3, r5)
            goto Lac
        Lf1:
            java.lang.Object r6 = r13.f55431c
            com.google.crypto.tink.shaded.protobuf.w r5 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r5, r6)
            r9.putObject(r1, r3, r5)
            goto Lac
        Lfb:
            r11 = r26
            r26 = r5
            r4 = r9
            r9 = r1
            r1 = r24
            if (r2 != r6) goto L119
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r2 = r2 & r3
            if (r2 != 0) goto L10f
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.g(r7, r11, r13)
            goto L113
        L10f:
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.h(r7, r11, r13)
        L113:
            java.lang.Object r3 = r13.f55431c
            r9.putObject(r1, r4, r3)
            goto Lac
        L119:
            r15 = r9
            r4 = r11
        L11b:
            r16 = 0
            r9 = r26
            goto L265
        L121:
            r11 = r26
            r3 = r4
            r26 = r5
            r4 = r9
            r9 = r1
            r1 = r24
            if (r2 != 0) goto L119
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r7, r11, r13)
            long r10 = r13.f55430b
            r17 = 0
            int r6 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r6 == 0) goto L139
            goto L13a
        L139:
            r3 = 0
        L13a:
            com.google.crypto.tink.shaded.protobuf.p0$e r6 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r6.k(r3, r4, r1)
            goto Lac
        L141:
            r11 = r26
            r26 = r5
            r4 = r9
            r9 = r1
            r1 = r24
            if (r2 != r15) goto L119
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r11, r7)
            r9.putInt(r1, r4, r2)
        L152:
            int r2 = r11 + 4
            goto Lac
        L156:
            r11 = r26
            r3 = r4
            r26 = r5
            r4 = r9
            r9 = r1
            r1 = r24
            if (r2 != r3) goto L119
            r3 = r4
            long r5 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r11, r7)
            r2 = r1
            r1 = r9
            r1.putLong(r2, r3, r5)
            r1 = r2
        L16c:
            int r2 = r11 + 8
            goto Lac
        L170:
            r11 = r26
            r26 = r5
            r3 = r9
            r9 = r1
            r1 = r24
            if (r2 != 0) goto L119
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r7, r11, r13)
            int r5 = r13.f55429a
            r9.putInt(r1, r3, r5)
            goto Lac
        L185:
            r11 = r26
            r26 = r5
            r3 = r9
            r9 = r1
            r1 = r24
            if (r2 != 0) goto L119
            int r10 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r7, r11, r13)
            long r5 = r13.f55430b
            r2 = r1
            r1 = r9
            r1.putLong(r2, r3, r5)
            r1 = r2
            r1 = r9
            r2 = r10
            goto L87
        L19f:
            r11 = r26
            r26 = r5
            r4 = r9
            r9 = r1
            r1 = r24
            if (r2 != r15) goto L119
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r11, r7)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            com.google.crypto.tink.shaded.protobuf.p0$e r3 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r3.n(r1, r4, r2)
            goto L152
        L1b7:
            r11 = r26
            r3 = r4
            r26 = r5
            r4 = r9
            r9 = r1
            r1 = r24
            if (r2 != r3) goto L1d8
            long r2 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r11, r7)
            double r2 = java.lang.Double.longBitsToDouble(r2)
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r21 = r4
            r5 = r2
            r3 = r21
            r2 = r24
            r1.m(r2, r3, r5)
            r10 = r2
            goto L16c
        L1d8:
            r10 = r1
            goto L119
        L1db:
            r4 = r26
            r26 = r5
            r19 = r9
            r10 = r24
            r9 = r1
            r1 = 27
            if (r11 != r1) goto L223
            if (r2 != r6) goto L220
            r1 = r19
            java.lang.Object r3 = r9.getObject(r10, r1)
            com.google.crypto.tink.shaded.protobuf.y$d r3 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r3
            boolean r5 = r3.j()
            if (r5 != 0) goto L20a
            int r5 = r3.size()
            if (r5 != 0) goto L201
            r5 = 10
            goto L203
        L201:
            int r5 = r5 * 2
        L203:
            com.google.crypto.tink.shaded.protobuf.y$d r3 = r3.k(r5)
            r9.putObject(r10, r1, r3)
        L20a:
            r6 = r3
            com.google.crypto.tink.shaded.protobuf.f0 r1 = r0.o(r12)
            r2 = r26
            r3 = r7
            r5 = r8
            r7 = r13
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.f(r1, r2, r3, r4, r5, r6, r7)
            r7 = r25
            r8 = r27
            r13 = r28
            goto Lac
        L220:
            r15 = r9
            goto L11b
        L223:
            r5 = r26
            r1 = 49
            if (r11 > r1) goto L25a
            r1 = r9
            long r9 = (long) r3
            r15 = r1
            r7 = r2
            r3 = r4
            r8 = r12
            r6 = r14
            r12 = r19
            r16 = 0
            r1 = r24
            r2 = r25
            r4 = r27
            r14 = r28
            int r7 = r0.I(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            r4 = r3
            r9 = r5
            r14 = r6
            r12 = r8
            if (r7 == r4) goto L257
        L246:
            r0 = r23
            r8 = r27
            r13 = r28
            r2 = r7
            r4 = r12
            r3 = r14
            r1 = r15
            r9 = r16
            r15 = -1
            r7 = r25
            goto L10
        L257:
            r2 = r7
        L258:
            r5 = r9
            goto L294
        L25a:
            r7 = r2
            r15 = r9
            r16 = 0
            r9 = r5
            r0 = 50
            if (r11 != r0) goto L27a
            if (r7 == r6) goto L267
        L265:
            r2 = r4
            goto L258
        L267:
            r0 = r23
            r1 = r24
            r2 = r25
            r8 = r28
            r3 = r4
            r5 = r12
            r6 = r19
            r4 = r27
            r0.E(r1, r2, r3, r4, r5, r6, r8)
            r0 = 0
            throw r0
        L27a:
            r0 = r23
            r1 = r24
            r2 = r25
            r13 = r28
            r8 = r3
            r3 = r4
            r5 = r9
            r9 = r11
            r6 = r14
            r10 = r19
            r4 = r27
            int r7 = r0.F(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            r4 = r3
            if (r7 == r4) goto L293
            goto L246
        L293:
            r2 = r7
        L294:
            com.google.crypto.tink.shaded.protobuf.m0 r4 = p(r24)
            r1 = r25
            r3 = r27
            r0 = r5
            r5 = r28
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.i(r0, r1, r2, r3, r4, r5)
            r0 = r23
            r7 = r25
            r13 = r28
            r8 = r3
            r4 = r12
            r3 = r14
            r1 = r15
            r9 = r16
            goto L8a
        L2b1:
            r4 = r8
            if (r2 != r4) goto L2b5
            return
        L2b5:
            com.google.crypto.tink.shaded.protobuf.z r0 = com.google.crypto.tink.shaded.protobuf.C4874z.e()
            throw r0
    }

    public final int I(T r12, byte[] r13, int r14, int r15, int r16, int r17, int r18, int r19, long r20, int r22, long r23, com.google.crypto.tink.shaded.protobuf.C4854e.a r25) throws java.io.IOException {
            r11 = this;
            r0 = r16
            r1 = r18
            r6 = r19
            r2 = r23
            sun.misc.Unsafe r4 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            java.lang.Object r5 = r4.getObject(r12, r2)
            com.google.crypto.tink.shaded.protobuf.y$d r5 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r5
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
            com.google.crypto.tink.shaded.protobuf.y$d r5 = r5.k(r7)
            r4.putObject(r12, r2, r5)
        L28:
            r4 = r5
            r2 = 1
            r9 = 0
            r3 = 5
            switch(r22) {
                case 18: goto L44f;
                case 19: goto L3fe;
                case 20: goto L3b9;
                case 21: goto L3b9;
                case 22: goto L384;
                case 23: goto L33f;
                case 24: goto L2fa;
                case 25: goto L29f;
                case 26: goto L1e1;
                case 27: goto L1c5;
                case 28: goto L168;
                case 29: goto L384;
                case 30: goto L121;
                case 31: goto L2fa;
                case 32: goto L33f;
                case 33: goto Ld0;
                case 34: goto L7f;
                case 35: goto L44f;
                case 36: goto L3fe;
                case 37: goto L3b9;
                case 38: goto L3b9;
                case 39: goto L384;
                case 40: goto L33f;
                case 41: goto L2fa;
                case 42: goto L29f;
                case 43: goto L384;
                case 44: goto L121;
                case 45: goto L2fa;
                case 46: goto L33f;
                case 47: goto Ld0;
                case 48: goto L7f;
                case 49: goto L32;
                default: goto L30;
            }
        L30:
            goto L4a0
        L32:
            r12 = 3
            if (r1 != r12) goto L4a0
            com.google.crypto.tink.shaded.protobuf.f0 r11 = r11.o(r6)
            r12 = r0 & (-8)
            r12 = r12 | 4
            r17 = r11
            r21 = r12
            r18 = r13
            r19 = r14
            r20 = r15
            r22 = r25
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.d(r17, r18, r19, r20, r21, r22)
            r12 = r17
            r3 = r20
            r2 = r21
            r5 = r22
            java.lang.Object r6 = r5.f55431c
            r4.add(r6)
        L5a:
            if (r11 >= r3) goto L7e
            int r6 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r11, r5)
            int r7 = r5.f55429a
            if (r0 == r7) goto L65
            goto L7e
        L65:
            r17 = r12
            r18 = r13
            r21 = r2
            r20 = r3
            r22 = r5
            r19 = r6
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.d(r17, r18, r19, r20, r21, r22)
            r1 = r21
            java.lang.Object r6 = r5.f55431c
            r4.add(r6)
            r2 = r1
            goto L5a
        L7e:
            return r11
        L7f:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto La5
            com.google.crypto.tink.shaded.protobuf.G r4 = (com.google.crypto.tink.shaded.protobuf.G) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r12 = r5.f55429a
            int r12 = r12 + r11
        L8d:
            if (r11 >= r12) goto L9d
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r11, r5)
            long r0 = r5.f55430b
            long r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.c(r0)
            r4.e(r0)
            goto L8d
        L9d:
            if (r11 != r12) goto La0
            return r11
        La0:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        La5:
            if (r1 != 0) goto L4a0
            com.google.crypto.tink.shaded.protobuf.G r4 = (com.google.crypto.tink.shaded.protobuf.G) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r14, r5)
            long r6 = r5.f55430b
            long r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.c(r6)
            r4.e(r6)
        Lb6:
            if (r11 >= r3) goto Lcf
            int r12 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r11, r5)
            int r1 = r5.f55429a
            if (r0 == r1) goto Lc1
            goto Lcf
        Lc1:
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r12, r5)
            long r6 = r5.f55430b
            long r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.c(r6)
            r4.e(r6)
            goto Lb6
        Lcf:
            return r11
        Ld0:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto Lf6
            com.google.crypto.tink.shaded.protobuf.x r4 = (com.google.crypto.tink.shaded.protobuf.C4872x) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r12 = r5.f55429a
            int r12 = r12 + r11
        Lde:
            if (r11 >= r12) goto Lee
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r11, r5)
            int r0 = r5.f55429a
            int r0 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.b(r0)
            r4.e(r0)
            goto Lde
        Lee:
            if (r11 != r12) goto Lf1
            return r11
        Lf1:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        Lf6:
            if (r1 != 0) goto L4a0
            com.google.crypto.tink.shaded.protobuf.x r4 = (com.google.crypto.tink.shaded.protobuf.C4872x) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r12 = r5.f55429a
            int r12 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.b(r12)
            r4.e(r12)
        L107:
            if (r11 >= r3) goto L120
            int r12 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r11, r5)
            int r1 = r5.f55429a
            if (r0 == r1) goto L112
            goto L120
        L112:
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r12, r5)
            int r12 = r5.f55429a
            int r12 = com.google.crypto.tink.shaded.protobuf.AbstractC4858i.b(r12)
            r4.e(r12)
            goto L107
        L120:
            return r11
        L121:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto L144
            r0 = r4
            com.google.crypto.tink.shaded.protobuf.x r0 = (com.google.crypto.tink.shaded.protobuf.C4872x) r0
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r3 = r5.f55429a
            int r3 = r3 + r1
        L130:
            if (r1 >= r3) goto L13c
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r7 = r5.f55429a
            r0.e(r7)
            goto L130
        L13c:
            if (r1 != r3) goto L13f
            goto L14c
        L13f:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L144:
            if (r1 != 0) goto L4a0
            r1 = r13
            r2 = r14
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.l(r0, r1, r2, r3, r4, r5)
        L14c:
            com.google.crypto.tink.shaded.protobuf.w r12 = (com.google.crypto.tink.shaded.protobuf.AbstractC4871w) r12
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r12.unknownFields
            com.google.crypto.tink.shaded.protobuf.m0 r2 = com.google.crypto.tink.shaded.protobuf.m0.f55493f
            if (r0 != r2) goto L155
            r0 = 0
        L155:
            com.google.crypto.tink.shaded.protobuf.y$c r2 = r11.m(r6)
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r11 = r11.f55407n
            r3 = r17
            java.lang.Object r11 = com.google.crypto.tink.shaded.protobuf.g0.w(r3, r4, r2, r0, r11)
            com.google.crypto.tink.shaded.protobuf.m0 r11 = (com.google.crypto.tink.shaded.protobuf.m0) r11
            if (r11 == 0) goto L167
            r12.unknownFields = r11
        L167:
            return r1
        L168:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto L4a0
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r1 = r5.f55429a
            if (r1 < 0) goto L1c0
            int r2 = r13.length
            int r2 = r2 - r11
            if (r1 > r2) goto L1bb
            if (r1 != 0) goto L181
            com.google.crypto.tink.shaded.protobuf.h$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            r4.add(r1)
            goto L189
        L181:
            com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r13, r11, r1)
            r4.add(r2)
        L188:
            int r11 = r11 + r1
        L189:
            if (r11 >= r3) goto L1ba
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r11, r5)
            int r2 = r5.f55429a
            if (r0 == r2) goto L194
            goto L1ba
        L194:
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r1 = r5.f55429a
            if (r1 < 0) goto L1b5
            int r2 = r13.length
            int r2 = r2 - r11
            if (r1 > r2) goto L1b0
            if (r1 != 0) goto L1a8
            com.google.crypto.tink.shaded.protobuf.h$f r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            r4.add(r1)
            goto L189
        L1a8:
            com.google.crypto.tink.shaded.protobuf.h$f r2 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f(r13, r11, r1)
            r4.add(r2)
            goto L188
        L1b0:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L1b5:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r11
        L1ba:
            return r11
        L1bb:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L1c0:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r11
        L1c5:
            r3 = r15
            r5 = r25
            if (r1 != r8) goto L4a0
            com.google.crypto.tink.shaded.protobuf.f0 r11 = r11.o(r6)
            r17 = r11
            r19 = r13
            r20 = r14
            r18 = r0
            r21 = r3
            r22 = r4
            r23 = r5
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.f(r17, r18, r19, r20, r21, r22, r23)
            return r11
        L1e1:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L4a0
            r1 = 536870912(0x20000000, double:2.65249474E-315)
            long r1 = r20 & r1
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            java.lang.String r2 = ""
            if (r1 != 0) goto L239
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r3 = r5.f55429a
            if (r3 < 0) goto L234
            if (r3 != 0) goto L1ff
            r4.add(r2)
            goto L20a
        L1ff:
            java.lang.String r6 = new java.lang.String
            java.nio.charset.Charset r7 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r6.<init>(r13, r1, r3, r7)
            r4.add(r6)
        L209:
            int r1 = r1 + r3
        L20a:
            if (r1 >= r11) goto L233
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r6 = r5.f55429a
            if (r0 == r6) goto L215
            goto L233
        L215:
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r3, r5)
            int r3 = r5.f55429a
            if (r3 < 0) goto L22e
            if (r3 != 0) goto L223
            r4.add(r2)
            goto L20a
        L223:
            java.lang.String r6 = new java.lang.String
            java.nio.charset.Charset r7 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r6.<init>(r13, r1, r3, r7)
            r4.add(r6)
            goto L209
        L22e:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r11
        L233:
            return r1
        L234:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r11
        L239:
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r3 = r5.f55429a
            if (r3 < 0) goto L29a
            if (r3 != 0) goto L247
            r4.add(r2)
            goto L25c
        L247:
            int r6 = r1 + r3
            com.google.crypto.tink.shaded.protobuf.q0$b r7 = com.google.crypto.tink.shaded.protobuf.q0.f55518a
            boolean r7 = r7.c(r13, r1, r6)
            if (r7 == 0) goto L295
            java.lang.String r7 = new java.lang.String
            java.nio.charset.Charset r8 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r7.<init>(r13, r1, r3, r8)
            r4.add(r7)
        L25b:
            r1 = r6
        L25c:
            if (r1 >= r11) goto L294
            int r3 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r6 = r5.f55429a
            if (r0 == r6) goto L267
            goto L294
        L267:
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r3, r5)
            int r3 = r5.f55429a
            if (r3 < 0) goto L28f
            if (r3 != 0) goto L275
            r4.add(r2)
            goto L25c
        L275:
            int r6 = r1 + r3
            com.google.crypto.tink.shaded.protobuf.q0$b r7 = com.google.crypto.tink.shaded.protobuf.q0.f55518a
            boolean r7 = r7.c(r13, r1, r6)
            if (r7 == 0) goto L28a
            java.lang.String r7 = new java.lang.String
            java.nio.charset.Charset r8 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            r7.<init>(r13, r1, r3, r8)
            r4.add(r7)
            goto L25b
        L28a:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
            throw r11
        L28f:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r11
        L294:
            return r1
        L295:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
            throw r11
        L29a:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.d()
            throw r11
        L29f:
            r11 = r15
            r5 = r25
            r3 = 0
            if (r1 != r8) goto L2c9
            com.google.crypto.tink.shaded.protobuf.f r4 = (com.google.crypto.tink.shaded.protobuf.C4855f) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r0 = r5.f55429a
            int r0 = r0 + r11
        L2ae:
            if (r11 >= r0) goto L2c1
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r11, r5)
            long r6 = r5.f55430b
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 == 0) goto L2bc
            r1 = r2
            goto L2bd
        L2bc:
            r1 = r3
        L2bd:
            r4.e(r1)
            goto L2ae
        L2c1:
            if (r11 != r0) goto L2c4
            return r11
        L2c4:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L2c9:
            if (r1 != 0) goto L4a0
            com.google.crypto.tink.shaded.protobuf.f r4 = (com.google.crypto.tink.shaded.protobuf.C4855f) r4
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r14, r5)
            long r6 = r5.f55430b
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L2d9
            r6 = r2
            goto L2da
        L2d9:
            r6 = r3
        L2da:
            r4.e(r6)
        L2dd:
            if (r1 >= r11) goto L2f9
            int r6 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r7 = r5.f55429a
            if (r0 == r7) goto L2e8
            goto L2f9
        L2e8:
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r6, r5)
            long r6 = r5.f55430b
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L2f4
            r6 = r2
            goto L2f5
        L2f4:
            r6 = r3
        L2f5:
            r4.e(r6)
            goto L2dd
        L2f9:
            return r1
        L2fa:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L31c
            com.google.crypto.tink.shaded.protobuf.x r4 = (com.google.crypto.tink.shaded.protobuf.C4872x) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r0 = r5.f55429a
            int r0 = r0 + r11
        L308:
            if (r11 >= r0) goto L314
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r11, r13)
            r4.e(r1)
            int r11 = r11 + 4
            goto L308
        L314:
            if (r11 != r0) goto L317
            return r11
        L317:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L31c:
            if (r1 != r3) goto L4a0
            com.google.crypto.tink.shaded.protobuf.x r4 = (com.google.crypto.tink.shaded.protobuf.C4872x) r4
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r14, r13)
            r4.e(r1)
            int r1 = r14 + 4
        L329:
            if (r1 >= r11) goto L33e
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r3 = r5.f55429a
            if (r0 == r3) goto L334
            goto L33e
        L334:
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r2, r13)
            r4.e(r1)
            int r1 = r2 + 4
            goto L329
        L33e:
            return r1
        L33f:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L361
            com.google.crypto.tink.shaded.protobuf.G r4 = (com.google.crypto.tink.shaded.protobuf.G) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r0 = r5.f55429a
            int r0 = r0 + r11
        L34d:
            if (r11 >= r0) goto L359
            long r1 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r11, r13)
            r4.e(r1)
            int r11 = r11 + 8
            goto L34d
        L359:
            if (r11 != r0) goto L35c
            return r11
        L35c:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L361:
            if (r1 != r2) goto L4a0
            com.google.crypto.tink.shaded.protobuf.G r4 = (com.google.crypto.tink.shaded.protobuf.G) r4
            long r1 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r14, r13)
            r4.e(r1)
            int r1 = r14 + 8
        L36e:
            if (r1 >= r11) goto L383
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r3 = r5.f55429a
            if (r0 == r3) goto L379
            goto L383
        L379:
            long r6 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r2, r13)
            r4.e(r6)
            int r1 = r2 + 8
            goto L36e
        L383:
            return r1
        L384:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L3a6
            com.google.crypto.tink.shaded.protobuf.x r4 = (com.google.crypto.tink.shaded.protobuf.C4872x) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r0 = r5.f55429a
            int r0 = r0 + r11
        L392:
            if (r11 >= r0) goto L39e
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r11, r5)
            int r1 = r5.f55429a
            r4.e(r1)
            goto L392
        L39e:
            if (r11 != r0) goto L3a1
            return r11
        L3a1:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L3a6:
            if (r1 != 0) goto L4a0
            r20 = r11
            r18 = r13
            r19 = r14
            r17 = r0
            r21 = r4
            r22 = r5
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.l(r17, r18, r19, r20, r21, r22)
            return r11
        L3b9:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L3db
            com.google.crypto.tink.shaded.protobuf.G r4 = (com.google.crypto.tink.shaded.protobuf.G) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r0 = r5.f55429a
            int r0 = r0 + r11
        L3c7:
            if (r11 >= r0) goto L3d3
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r11, r5)
            long r1 = r5.f55430b
            r4.e(r1)
            goto L3c7
        L3d3:
            if (r11 != r0) goto L3d6
            return r11
        L3d6:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L3db:
            if (r1 != 0) goto L4a0
            com.google.crypto.tink.shaded.protobuf.G r4 = (com.google.crypto.tink.shaded.protobuf.G) r4
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r14, r5)
            long r2 = r5.f55430b
            r4.e(r2)
        L3e8:
            if (r1 >= r11) goto L3fd
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r3 = r5.f55429a
            if (r0 == r3) goto L3f3
            goto L3fd
        L3f3:
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.m(r13, r2, r5)
            long r2 = r5.f55430b
            r4.e(r2)
            goto L3e8
        L3fd:
            return r1
        L3fe:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L424
            com.google.crypto.tink.shaded.protobuf.u r4 = (com.google.crypto.tink.shaded.protobuf.C4869u) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r0 = r5.f55429a
            int r0 = r0 + r11
        L40c:
            if (r11 >= r0) goto L41c
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r11, r13)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r4.e(r1)
            int r11 = r11 + 4
            goto L40c
        L41c:
            if (r11 != r0) goto L41f
            return r11
        L41f:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L424:
            if (r1 != r3) goto L4a0
            com.google.crypto.tink.shaded.protobuf.u r4 = (com.google.crypto.tink.shaded.protobuf.C4869u) r4
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r14, r13)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r4.e(r1)
            int r1 = r14 + 4
        L435:
            if (r1 >= r11) goto L44e
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r3 = r5.f55429a
            if (r0 == r3) goto L440
            goto L44e
        L440:
            int r1 = com.google.crypto.tink.shaded.protobuf.C4854e.b(r2, r13)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r4.e(r1)
            int r1 = r2 + 4
            goto L435
        L44e:
            return r1
        L44f:
            r11 = r15
            r5 = r25
            if (r1 != r8) goto L475
            com.google.crypto.tink.shaded.protobuf.m r4 = (com.google.crypto.tink.shaded.protobuf.C4862m) r4
            int r11 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r14, r5)
            int r0 = r5.f55429a
            int r0 = r0 + r11
        L45d:
            if (r11 >= r0) goto L46d
            long r1 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r11, r13)
            double r1 = java.lang.Double.longBitsToDouble(r1)
            r4.e(r1)
            int r11 = r11 + 8
            goto L45d
        L46d:
            if (r11 != r0) goto L470
            return r11
        L470:
            com.google.crypto.tink.shaded.protobuf.z r11 = com.google.crypto.tink.shaded.protobuf.C4874z.f()
            throw r11
        L475:
            if (r1 != r2) goto L4a0
            com.google.crypto.tink.shaded.protobuf.m r4 = (com.google.crypto.tink.shaded.protobuf.C4862m) r4
            long r1 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r14, r13)
            double r1 = java.lang.Double.longBitsToDouble(r1)
            r4.e(r1)
            int r1 = r14 + 8
        L486:
            if (r1 >= r11) goto L49f
            int r2 = com.google.crypto.tink.shaded.protobuf.C4854e.k(r13, r1, r5)
            int r3 = r5.f55429a
            if (r0 == r3) goto L491
            goto L49f
        L491:
            long r6 = com.google.crypto.tink.shaded.protobuf.C4854e.c(r2, r13)
            double r6 = java.lang.Double.longBitsToDouble(r6)
            r4.e(r6)
            int r1 = r2 + 8
            goto L486
        L49f:
            return r1
        L4a0:
            return r14
    }

    public final <E> void J(java.lang.Object r1, long r2, com.google.crypto.tink.shaded.protobuf.e0 r4, com.google.crypto.tink.shaded.protobuf.f0<E> r5, com.google.crypto.tink.shaded.protobuf.C4864o r6) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.F r0 = r0.f55406m
            java.util.List r0 = r0.c(r2, r1)
            r4.M(r0, r5, r6)
            return
    }

    public final <E> void K(java.lang.Object r3, int r4, com.google.crypto.tink.shaded.protobuf.e0 r5, com.google.crypto.tink.shaded.protobuf.f0<E> r6, com.google.crypto.tink.shaded.protobuf.C4864o r7) throws java.io.IOException {
            r2 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r0
            long r0 = (long) r4
            com.google.crypto.tink.shaded.protobuf.F r2 = r2.f55406m
            java.util.List r2 = r2.c(r0, r3)
            r5.K(r2, r6, r7)
            return
    }

    public final void L(java.lang.Object r3, int r4, com.google.crypto.tink.shaded.protobuf.e0 r5) throws java.io.IOException {
            r2 = this;
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r4
            if (r0 == 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            r1 = 1048575(0xfffff, float:1.469367E-39)
            if (r0 == 0) goto L18
            r2 = r4 & r1
            long r0 = (long) r2
            java.lang.String r2 = r5.I()
            com.google.crypto.tink.shaded.protobuf.p0.o(r0, r3, r2)
            return
        L18:
            boolean r2 = r2.f55401g
            if (r2 == 0) goto L27
            r2 = r4 & r1
            long r0 = (long) r2
            java.lang.String r2 = r5.z()
            com.google.crypto.tink.shaded.protobuf.p0.o(r0, r3, r2)
            return
        L27:
            r2 = r4 & r1
            long r0 = (long) r2
            com.google.crypto.tink.shaded.protobuf.h r2 = r5.o()
            com.google.crypto.tink.shaded.protobuf.p0.o(r0, r3, r2)
            return
    }

    public final void M(java.lang.Object r3, int r4, com.google.crypto.tink.shaded.protobuf.e0 r5) throws java.io.IOException {
            r2 = this;
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r4
            if (r0 == 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            r1 = 1048575(0xfffff, float:1.469367E-39)
            com.google.crypto.tink.shaded.protobuf.F r2 = r2.f55406m
            if (r0 == 0) goto L19
            r4 = r4 & r1
            long r0 = (long) r4
            java.util.List r2 = r2.c(r0, r3)
            r5.n(r2)
            return
        L19:
            r4 = r4 & r1
            long r0 = (long) r4
            java.util.List r2 = r2.c(r0, r3)
            r5.B(r2)
            return
    }

    public final void O(int r3, java.lang.Object r4) {
            r2 = this;
            boolean r0 = r2.f55402h
            if (r0 == 0) goto L5
            return
        L5:
            int r3 = r3 + 2
            int[] r2 = r2.f55395a
            r2 = r2[r3]
            int r3 = r2 >>> 20
            r0 = 1
            int r3 = r0 << r3
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r0
            long r0 = (long) r2
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r2 = r2.g(r0, r4)
            r2 = r2 | r3
            com.google.crypto.tink.shaded.protobuf.p0.m(r2, r0, r4)
            return
    }

    public final void P(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f55395a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            com.google.crypto.tink.shaded.protobuf.p0.m(r3, r0, r5)
            return
    }

    public final int Q(int r5, int r6) {
            r4 = this;
            int[] r4 = r4.f55395a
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

    public final int S(int r1) {
            r0 = this;
            int r1 = r1 + 1
            int[] r0 = r0.f55395a
            r0 = r0[r1]
            return r0
    }

    public final void T(T r22, com.google.crypto.tink.shaded.protobuf.t0 r23) throws java.io.IOException {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            boolean r3 = r0.f55400f
            com.google.crypto.tink.shaded.protobuf.p<?> r4 = r0.f55408o
            if (r3 == 0) goto L23
            com.google.crypto.tink.shaded.protobuf.s r3 = r4.c(r1)
            com.google.crypto.tink.shaded.protobuf.h0 r6 = r3.f55522a
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L23
            java.util.Iterator r3 = r3.f()
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            goto L24
        L23:
            r3 = 0
        L24:
            int[] r6 = r0.f55395a
            int r7 = r6.length
            sun.misc.Unsafe r8 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            r10 = -1
            r11 = 0
            r12 = 0
        L2c:
            if (r11 >= r7) goto L4db
            int r13 = r0.S(r11)
            r14 = r6[r11]
            int r15 = R(r13)
            r16 = 0
            boolean r5 = r0.f55402h
            r17 = 1048575(0xfffff, float:1.469367E-39)
            if (r5 != 0) goto L5e
            r5 = 17
            if (r15 > r5) goto L5e
            int r5 = r11 + 2
            r5 = r6[r5]
            r18 = 1
            r9 = r5 & r17
            r20 = r5
            r19 = r6
            if (r9 == r10) goto L59
            long r5 = (long) r9
            int r12 = r8.getInt(r1, r5)
            r10 = r9
        L59:
            int r5 = r20 >>> 20
            int r5 = r18 << r5
            goto L63
        L5e:
            r19 = r6
            r18 = 1
            r5 = 0
        L63:
            if (r3 == 0) goto L6f
            r4.a(r3)
            if (r14 >= 0) goto L6b
            goto L6f
        L6b:
            r4.j(r3)
            throw r16
        L6f:
            r6 = r13 & r17
            r9 = r5
            long r5 = (long) r6
            switch(r15) {
                case 0: goto L4c5;
                case 1: goto L4b4;
                case 2: goto L4a5;
                case 3: goto L496;
                case 4: goto L487;
                case 5: goto L478;
                case 6: goto L469;
                case 7: goto L457;
                case 8: goto L44a;
                case 9: goto L436;
                case 10: goto L424;
                case 11: goto L414;
                case 12: goto L404;
                case 13: goto L3f4;
                case 14: goto L3e4;
                case 15: goto L3d4;
                case 16: goto L3c4;
                case 17: goto L3b0;
                case 18: goto L3a2;
                case 19: goto L394;
                case 20: goto L386;
                case 21: goto L378;
                case 22: goto L36a;
                case 23: goto L35c;
                case 24: goto L34e;
                case 25: goto L340;
                case 26: goto L333;
                case 27: goto L322;
                case 28: goto L315;
                case 29: goto L307;
                case 30: goto L2f9;
                case 31: goto L2eb;
                case 32: goto L2dd;
                case 33: goto L2cf;
                case 34: goto L2c1;
                case 35: goto L2b2;
                case 36: goto L2a3;
                case 37: goto L294;
                case 38: goto L285;
                case 39: goto L276;
                case 40: goto L267;
                case 41: goto L258;
                case 42: goto L249;
                case 43: goto L23a;
                case 44: goto L22b;
                case 45: goto L21c;
                case 46: goto L20d;
                case 47: goto L1fe;
                case 48: goto L1ef;
                case 49: goto L1de;
                case 50: goto L1d5;
                case 51: goto L1bb;
                case 52: goto L1a1;
                case 53: goto L18f;
                case 54: goto L17d;
                case 55: goto L16b;
                case 56: goto L159;
                case 57: goto L147;
                case 58: goto L12d;
                case 59: goto L11e;
                case 60: goto L108;
                case 61: goto Lf4;
                case 62: goto Le3;
                case 63: goto Ld2;
                case 64: goto Lc1;
                case 65: goto Lb0;
                case 66: goto L9f;
                case 67: goto L8e;
                case 68: goto L79;
                default: goto L76;
            }
        L76:
            r13 = 0
            goto L4d5
        L79:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            java.lang.Object r5 = r8.getObject(r1, r5)
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r0.o(r11)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.h(r14, r5, r6)
            goto L76
        L8e:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            long r5 = D(r5, r1)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.p(r14, r5)
            goto L76
        L9f:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            int r5 = C(r5, r1)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.o(r14, r5)
            goto L76
        Lb0:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            long r5 = D(r5, r1)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.n(r14, r5)
            goto L76
        Lc1:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            int r5 = C(r5, r1)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.m(r14, r5)
            goto L76
        Ld2:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            int r5 = C(r5, r1)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.d(r14, r5)
            goto L76
        Le3:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            int r5 = C(r5, r1)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.q(r14, r5)
            goto L76
        Lf4:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            java.lang.Object r5 = r8.getObject(r1, r5)
            com.google.crypto.tink.shaded.protobuf.h r5 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r5
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.b(r14, r5)
            goto L76
        L108:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            java.lang.Object r5 = r8.getObject(r1, r5)
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r0.o(r11)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.k(r14, r5, r6)
            goto L76
        L11e:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            java.lang.Object r5 = r8.getObject(r1, r5)
            V(r14, r5, r2)
            goto L76
        L12d:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            com.google.crypto.tink.shaded.protobuf.p0$e r9 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r9.i(r5, r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.a(r14, r5)
            goto L76
        L147:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            int r5 = C(r5, r1)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.e(r14, r5)
            goto L76
        L159:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            long r5 = D(r5, r1)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.f(r14, r5)
            goto L76
        L16b:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            int r5 = C(r5, r1)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.i(r14, r5)
            goto L76
        L17d:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            long r5 = D(r5, r1)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.r(r14, r5)
            goto L76
        L18f:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            long r5 = D(r5, r1)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.j(r14, r5)
            goto L76
        L1a1:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            com.google.crypto.tink.shaded.protobuf.p0$e r9 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r9.i(r5, r1)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.g(r5, r14)
            goto L76
        L1bb:
            boolean r9 = r0.t(r14, r11, r1)
            if (r9 == 0) goto L76
            com.google.crypto.tink.shaded.protobuf.p0$e r9 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r9.i(r5, r1)
            java.lang.Double r5 = (java.lang.Double) r5
            double r5 = r5.doubleValue()
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.c(r14, r5)
            goto L76
        L1d5:
            java.lang.Object r5 = r8.getObject(r1, r5)
            r0.U(r2, r14, r5, r11)
            goto L76
        L1de:
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r0.o(r11)
            com.google.crypto.tink.shaded.protobuf.g0.I(r9, r5, r2, r6)
            goto L76
        L1ef:
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            r13 = r18
            com.google.crypto.tink.shaded.protobuf.g0.P(r9, r5, r2, r13)
            goto L76
        L1fe:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.O(r9, r5, r2, r13)
            goto L76
        L20d:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.N(r9, r5, r2, r13)
            goto L76
        L21c:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.M(r9, r5, r2, r13)
            goto L76
        L22b:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.E(r9, r5, r2, r13)
            goto L76
        L23a:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.R(r9, r5, r2, r13)
            goto L76
        L249:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.B(r9, r5, r2, r13)
            goto L76
        L258:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.F(r9, r5, r2, r13)
            goto L76
        L267:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.G(r9, r5, r2, r13)
            goto L76
        L276:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.J(r9, r5, r2, r13)
            goto L76
        L285:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.S(r9, r5, r2, r13)
            goto L76
        L294:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.K(r9, r5, r2, r13)
            goto L76
        L2a3:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.H(r9, r5, r2, r13)
            goto L76
        L2b2:
            r13 = r18
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.D(r9, r5, r2, r13)
            goto L76
        L2c1:
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            r13 = 0
            com.google.crypto.tink.shaded.protobuf.g0.P(r9, r5, r2, r13)
            goto L4d5
        L2cf:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.O(r9, r5, r2, r13)
            goto L4d5
        L2dd:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.N(r9, r5, r2, r13)
            goto L4d5
        L2eb:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.M(r9, r5, r2, r13)
            goto L4d5
        L2f9:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.E(r9, r5, r2, r13)
            goto L4d5
        L307:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.R(r9, r5, r2, r13)
            goto L4d5
        L315:
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.C(r9, r5, r2)
            goto L76
        L322:
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r0.o(r11)
            com.google.crypto.tink.shaded.protobuf.g0.L(r9, r5, r2, r6)
            goto L76
        L333:
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.Q(r9, r5, r2)
            goto L76
        L340:
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            r13 = 0
            com.google.crypto.tink.shaded.protobuf.g0.B(r9, r5, r2, r13)
            goto L4d5
        L34e:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.F(r9, r5, r2, r13)
            goto L4d5
        L35c:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.G(r9, r5, r2, r13)
            goto L4d5
        L36a:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.J(r9, r5, r2, r13)
            goto L4d5
        L378:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.S(r9, r5, r2, r13)
            goto L4d5
        L386:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.K(r9, r5, r2, r13)
            goto L4d5
        L394:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.H(r9, r5, r2, r13)
            goto L4d5
        L3a2:
            r13 = 0
            r9 = r19[r11]
            java.lang.Object r5 = r8.getObject(r1, r5)
            java.util.List r5 = (java.util.List) r5
            com.google.crypto.tink.shaded.protobuf.g0.D(r9, r5, r2, r13)
            goto L4d5
        L3b0:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            java.lang.Object r5 = r8.getObject(r1, r5)
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r0.o(r11)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.h(r14, r5, r6)
            goto L4d5
        L3c4:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            long r5 = r8.getLong(r1, r5)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.p(r14, r5)
            goto L4d5
        L3d4:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            int r5 = r8.getInt(r1, r5)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.o(r14, r5)
            goto L4d5
        L3e4:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            long r5 = r8.getLong(r1, r5)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.n(r14, r5)
            goto L4d5
        L3f4:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            int r5 = r8.getInt(r1, r5)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.m(r14, r5)
            goto L4d5
        L404:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            int r5 = r8.getInt(r1, r5)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.d(r14, r5)
            goto L4d5
        L414:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            int r5 = r8.getInt(r1, r5)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.q(r14, r5)
            goto L4d5
        L424:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            java.lang.Object r5 = r8.getObject(r1, r5)
            com.google.crypto.tink.shaded.protobuf.h r5 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r5
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.b(r14, r5)
            goto L4d5
        L436:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            java.lang.Object r5 = r8.getObject(r1, r5)
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r0.o(r11)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.k(r14, r5, r6)
            goto L4d5
        L44a:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            java.lang.Object r5 = r8.getObject(r1, r5)
            V(r14, r5, r2)
            goto L4d5
        L457:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            com.google.crypto.tink.shaded.protobuf.p0$e r9 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            boolean r5 = r9.c(r5, r1)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.a(r14, r5)
            goto L4d5
        L469:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            int r5 = r8.getInt(r1, r5)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.e(r14, r5)
            goto L4d5
        L478:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            long r5 = r8.getLong(r1, r5)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.f(r14, r5)
            goto L4d5
        L487:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            int r5 = r8.getInt(r1, r5)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.i(r14, r5)
            goto L4d5
        L496:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            long r5 = r8.getLong(r1, r5)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.r(r14, r5)
            goto L4d5
        L4a5:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            long r5 = r8.getLong(r1, r5)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.j(r14, r5)
            goto L4d5
        L4b4:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            com.google.crypto.tink.shaded.protobuf.p0$e r9 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            float r5 = r9.f(r5, r1)
            r6 = r2
            com.google.crypto.tink.shaded.protobuf.l r6 = (com.google.crypto.tink.shaded.protobuf.C4861l) r6
            r6.g(r5, r14)
            goto L4d5
        L4c5:
            r13 = 0
            r9 = r9 & r12
            if (r9 == 0) goto L4d5
            com.google.crypto.tink.shaded.protobuf.p0$e r9 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            double r5 = r9.e(r5, r1)
            r9 = r2
            com.google.crypto.tink.shaded.protobuf.l r9 = (com.google.crypto.tink.shaded.protobuf.C4861l) r9
            r9.c(r14, r5)
        L4d5:
            int r11 = r11 + 3
            r6 = r19
            goto L2c
        L4db:
            r16 = 0
            if (r3 != 0) goto L4e9
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r0.f55407n
            com.google.crypto.tink.shaded.protobuf.m0 r1 = r0.g(r1)
            r0.r(r1, r2)
            return
        L4e9:
            r4.j(r3)
            throw r16
    }

    public final <K, V> void U(com.google.crypto.tink.shaded.protobuf.t0 r1, int r2, java.lang.Object r3, int r4) throws java.io.IOException {
            r0 = this;
            if (r3 == 0) goto L37
            java.lang.Object r4 = r0.n(r4)
            com.google.crypto.tink.shaded.protobuf.K r0 = r0.f55409p
            r0.b(r4)
            com.google.crypto.tink.shaded.protobuf.J r0 = r0.d(r3)
            com.google.crypto.tink.shaded.protobuf.l r1 = (com.google.crypto.tink.shaded.protobuf.C4861l) r1
            com.google.crypto.tink.shaded.protobuf.k$a r1 = r1.f55490a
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
            r1.H1(r2, r3)
            r0.getKey()
            r0.getValue()
            r0 = 0
            throw r0
        L37:
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void a(T r9, byte[] r10, int r11, int r12, com.google.crypto.tink.shaded.protobuf.C4854e.a r13) throws java.io.IOException {
            r8 = this;
            boolean r0 = r8.f55402h
            if (r0 == 0) goto L8
            r8.H(r9, r10, r11, r12, r13)
            return
        L8:
            r6 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r7 = r13
            r1.G(r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void b(T r7) {
            r6 = this;
            int r0 = r6.f55404j
        L2:
            int[] r1 = r6.f55403i
            int r2 = r6.f55405k
            if (r0 >= r2) goto L28
            r1 = r1[r0]
            int r1 = r6.S(r1)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            com.google.crypto.tink.shaded.protobuf.p0$e r3 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r3 = r3.i(r1, r7)
            if (r3 != 0) goto L1c
            goto L25
        L1c:
            com.google.crypto.tink.shaded.protobuf.K r4 = r6.f55409p
            java.lang.Object r3 = r4.e(r3)
            com.google.crypto.tink.shaded.protobuf.p0.o(r1, r7, r3)
        L25:
            int r0 = r0 + 1
            goto L2
        L28:
            int r0 = r1.length
        L29:
            if (r2 >= r0) goto L36
            r3 = r1[r2]
            long r3 = (long) r3
            com.google.crypto.tink.shaded.protobuf.F r5 = r6.f55406m
            r5.a(r3, r7)
            int r2 = r2 + 1
            goto L29
        L36:
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r6.f55407n
            r0.j(r7)
            boolean r0 = r6.f55400f
            if (r0 == 0) goto L44
            com.google.crypto.tink.shaded.protobuf.p<?> r6 = r6.f55408o
            r6.f(r7)
        L44:
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final boolean c(T r15) {
            r14 = this;
            r0 = -1
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            int r4 = r14.f55404j
            r5 = 1
            if (r2 >= r4) goto Lf6
            int[] r4 = r14.f55403i
            r4 = r4[r2]
            int[] r6 = r14.f55395a
            r7 = r6[r4]
            int r8 = r14.S(r4)
            r9 = 1048575(0xfffff, float:1.469367E-39)
            boolean r10 = r14.f55402h
            if (r10 != 0) goto L31
            int r11 = r4 + 2
            r6 = r6[r11]
            r11 = r6 & r9
            int r6 = r6 >>> 20
            int r6 = r5 << r6
            if (r11 == r0) goto L32
            sun.misc.Unsafe r0 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            long r12 = (long) r11
            int r3 = r0.getInt(r15, r12)
            r0 = r11
            goto L32
        L31:
            r6 = r1
        L32:
            r11 = 268435456(0x10000000, float:2.524355E-29)
            r11 = r11 & r8
            if (r11 == 0) goto L49
            if (r10 == 0) goto L3e
            boolean r11 = r14.s(r4, r15)
            goto L45
        L3e:
            r11 = r3 & r6
            if (r11 == 0) goto L44
            r11 = r5
            goto L45
        L44:
            r11 = r1
        L45:
            if (r11 != 0) goto L49
            goto Lf1
        L49:
            int r11 = R(r8)
            r12 = 9
            if (r11 == r12) goto Ld0
            r12 = 17
            if (r11 == r12) goto Ld0
            r5 = 27
            if (r11 == r5) goto La5
            r5 = 60
            if (r11 == r5) goto L8b
            r5 = 68
            if (r11 == r5) goto L8b
            r5 = 49
            if (r11 == r5) goto La5
            r5 = 50
            if (r11 == r5) goto L6b
            goto Lf2
        L6b:
            r5 = r8 & r9
            long r5 = (long) r5
            com.google.crypto.tink.shaded.protobuf.p0$e r7 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r7.i(r5, r15)
            com.google.crypto.tink.shaded.protobuf.K r6 = r14.f55409p
            com.google.crypto.tink.shaded.protobuf.J r5 = r6.d(r5)
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L82
            goto Lf2
        L82:
            java.lang.Object r14 = r14.n(r4)
            r6.b(r14)
            r14 = 0
            throw r14
        L8b:
            boolean r5 = r14.t(r7, r4, r15)
            if (r5 == 0) goto Lf2
            com.google.crypto.tink.shaded.protobuf.f0 r4 = r14.o(r4)
            r5 = r8 & r9
            long r5 = (long) r5
            com.google.crypto.tink.shaded.protobuf.p0$e r7 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r7.i(r5, r15)
            boolean r4 = r4.c(r5)
            if (r4 != 0) goto Lf2
            goto Lf1
        La5:
            r5 = r8 & r9
            long r5 = (long) r5
            com.google.crypto.tink.shaded.protobuf.p0$e r7 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r7.i(r5, r15)
            java.util.List r5 = (java.util.List) r5
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto Lb7
            goto Lf2
        Lb7:
            com.google.crypto.tink.shaded.protobuf.f0 r4 = r14.o(r4)
            r6 = r1
        Lbc:
            int r7 = r5.size()
            if (r6 >= r7) goto Lf2
            java.lang.Object r7 = r5.get(r6)
            boolean r7 = r4.c(r7)
            if (r7 != 0) goto Lcd
            goto Lf1
        Lcd:
            int r6 = r6 + 1
            goto Lbc
        Ld0:
            if (r10 == 0) goto Ld7
            boolean r5 = r14.s(r4, r15)
            goto Ldc
        Ld7:
            r6 = r6 & r3
            if (r6 == 0) goto Ldb
            goto Ldc
        Ldb:
            r5 = r1
        Ldc:
            if (r5 == 0) goto Lf2
            com.google.crypto.tink.shaded.protobuf.f0 r4 = r14.o(r4)
            r5 = r8 & r9
            long r5 = (long) r5
            com.google.crypto.tink.shaded.protobuf.p0$e r7 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r7.i(r5, r15)
            boolean r4 = r4.c(r5)
            if (r4 != 0) goto Lf2
        Lf1:
            return r1
        Lf2:
            int r2 = r2 + 1
            goto L4
        Lf6:
            boolean r0 = r14.f55400f
            if (r0 == 0) goto L103
            com.google.crypto.tink.shaded.protobuf.p<?> r14 = r14.f55408o
            com.google.crypto.tink.shaded.protobuf.s r14 = r14.c(r15)
            r14.d()
        L103:
            return r5
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final T d() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.V r0 = r1.l
            com.google.crypto.tink.shaded.protobuf.P r1 = r1.f55399e
            java.lang.Object r1 = r0.a(r1)
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void e(T r7, com.google.crypto.tink.shaded.protobuf.e0 r8, com.google.crypto.tink.shaded.protobuf.C4864o r9) throws java.io.IOException {
            r6 = this;
            r9.getClass()
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r1 = r6.f55407n
            com.google.crypto.tink.shaded.protobuf.p<?> r2 = r6.f55408o
            r0 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            r0.v(r1, r2, r3, r4, r5)
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final boolean f(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r12, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r13) {
            r11 = this;
            int[] r0 = r11.f55395a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            r4 = 1
            if (r3 >= r1) goto L1f5
            int r5 = r11.S(r3)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r5 & r6
            long r7 = (long) r7
            int r5 = R(r5)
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
            com.google.crypto.tink.shaded.protobuf.p0$e r9 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r10 = r9.g(r5, r12)
            int r5 = r9.g(r5, r13)
            if (r10 != r5) goto L3d
            java.lang.Object r5 = r9.i(r7, r12)
            java.lang.Object r6 = r9.i(r7, r13)
            boolean r5 = com.google.crypto.tink.shaded.protobuf.g0.z(r5, r6)
            if (r5 == 0) goto L3d
            goto L1ee
        L3d:
            r4 = r2
            goto L1ee
        L40:
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r4.i(r7, r12)
            java.lang.Object r4 = r4.i(r7, r13)
            boolean r4 = com.google.crypto.tink.shaded.protobuf.g0.z(r5, r4)
            goto L1ee
        L50:
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r4.i(r7, r12)
            java.lang.Object r4 = r4.i(r7, r13)
            boolean r4 = com.google.crypto.tink.shaded.protobuf.g0.z(r5, r4)
            goto L1ee
        L60:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r6 = r5.i(r7, r12)
            java.lang.Object r5 = r5.i(r7, r13)
            boolean r5 = com.google.crypto.tink.shaded.protobuf.g0.z(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L78:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L8e:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        La2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        Lb8:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Lcc:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Le0:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        Lf4:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r6 = r5.i(r7, r12)
            java.lang.Object r5 = r5.i(r7, r13)
            boolean r5 = com.google.crypto.tink.shaded.protobuf.g0.z(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L10c:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r6 = r5.i(r7, r12)
            java.lang.Object r5 = r5.i(r7, r13)
            boolean r5 = com.google.crypto.tink.shaded.protobuf.g0.z(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L124:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r6 = r5.i(r7, r12)
            java.lang.Object r5 = r5.i(r7, r13)
            boolean r5 = com.google.crypto.tink.shaded.protobuf.g0.z(r6, r5)
            if (r5 == 0) goto L3d
            goto L1ee
        L13c:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            boolean r6 = r5.c(r7, r12)
            boolean r5 = r5.c(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L150:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L164:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L17a:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r6 = r5.g(r7, r12)
            int r5 = r5.g(r7, r13)
            if (r6 != r5) goto L3d
            goto L1ee
        L18d:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L1a2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r9 = r5.h(r7, r12)
            long r5 = r5.h(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            goto L1ee
        L1b7:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            float r6 = r5.f(r7, r12)
            int r6 = java.lang.Float.floatToIntBits(r6)
            float r5 = r5.f(r7, r13)
            int r5 = java.lang.Float.floatToIntBits(r5)
            if (r6 != r5) goto L3d
            goto L1ee
        L1d2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L3d
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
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
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r11.f55407n
            com.google.crypto.tink.shaded.protobuf.m0 r1 = r0.g(r12)
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r0.g(r13)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L206
        L205:
            return r2
        L206:
            boolean r0 = r11.f55400f
            if (r0 == 0) goto L219
            com.google.crypto.tink.shaded.protobuf.p<?> r11 = r11.f55408o
            com.google.crypto.tink.shaded.protobuf.s r12 = r11.c(r12)
            com.google.crypto.tink.shaded.protobuf.s r11 = r11.c(r13)
            boolean r11 = r12.equals(r11)
            return r11
        L219:
            return r4
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final int g(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r12) {
            r11 = this;
            int[] r0 = r11.f55395a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r2 >= r1) goto L27c
            int r4 = r11.S(r2)
            r5 = r0[r2]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r4
            long r6 = (long) r6
            int r4 = R(r4)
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
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
        L33:
            int r4 = r4 + r3
            r3 = r4
            goto L278
        L37:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = D(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L48:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = C(r6, r12)
            goto L33
        L55:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = D(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L66:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = C(r6, r12)
            goto L33
        L73:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = C(r6, r12)
            goto L33
        L80:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = C(r6, r12)
            goto L33
        L8d:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        La0:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
            goto L33
        Lb3:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L33
        Lc9:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.nio.charset.Charset r5 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            if (r4 == 0) goto Le2
        Le1:
            r8 = r9
        Le2:
            int r8 = r8 + r3
            r3 = r8
            goto L278
        Le6:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = C(r6, r12)
            goto L33
        Lf4:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = D(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L106:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            int r4 = C(r6, r12)
            goto L33
        L114:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = D(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L126:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            long r4 = D(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L138:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L33
        L152:
            boolean r4 = r11.t(r5, r2, r12)
            if (r4 == 0) goto L278
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.Double r4 = (java.lang.Double) r4
            double r4 = r4.doubleValue()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L170:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L17e:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L18c:
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            if (r4 == 0) goto L198
            int r10 = r4.hashCode()
        L198:
            int r3 = r3 * 53
            int r3 = r3 + r10
            goto L278
        L19d:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r4 = r4.h(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L1ab:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r4 = r4.g(r6, r12)
            goto L33
        L1b5:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r4 = r4.h(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L1c3:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r4 = r4.g(r6, r12)
            goto L33
        L1cd:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r4 = r4.g(r6, r12)
            goto L33
        L1d7:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r4 = r4.g(r6, r12)
            goto L33
        L1e1:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            int r4 = r4.hashCode()
            goto L33
        L1ef:
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            if (r4 == 0) goto L198
            int r10 = r4.hashCode()
            goto L198
        L1fc:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L33
        L20c:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            boolean r4 = r4.c(r6, r12)
            java.nio.charset.Charset r5 = com.google.crypto.tink.shaded.protobuf.C4873y.f55538a
            if (r4 == 0) goto Le2
            goto Le1
        L21a:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r4 = r4.g(r6, r12)
            goto L33
        L224:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r4 = r4.h(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L232:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r4 = r4.g(r6, r12)
            goto L33
        L23c:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r4 = r4.h(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L24a:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r4 = r4.h(r6, r12)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L258:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            float r4 = r4.f(r6, r12)
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L33
        L266:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            double r4 = r4.e(r6, r12)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = com.google.crypto.tink.shaded.protobuf.C4873y.b(r4)
            goto L33
        L278:
            int r2 = r2 + 3
            goto L5
        L27c:
            int r3 = r3 * 53
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r0 = r11.f55407n
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r0.g(r12)
            int r0 = r0.hashCode()
            int r0 = r0 + r3
            boolean r1 = r11.f55400f
            if (r1 == 0) goto L29d
            int r0 = r0 * 53
            com.google.crypto.tink.shaded.protobuf.p<?> r11 = r11.f55408o
            com.google.crypto.tink.shaded.protobuf.s r11 = r11.c(r12)
            com.google.crypto.tink.shaded.protobuf.h0 r11 = r11.f55522a
            int r11 = r11.hashCode()
            int r11 = r11 + r0
            return r11
        L29d:
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void h(T r19, com.google.crypto.tink.shaded.protobuf.t0 r20) throws java.io.IOException {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r2
            com.google.crypto.tink.shaded.protobuf.l r3 = (com.google.crypto.tink.shaded.protobuf.C4861l) r3
            r3.getClass()
            com.google.crypto.tink.shaded.protobuf.t0$a r4 = com.google.crypto.tink.shaded.protobuf.t0.a.ASCENDING
            com.google.crypto.tink.shaded.protobuf.t0$a r5 = com.google.crypto.tink.shaded.protobuf.t0.a.DESCENDING
            int[] r6 = r0.f55395a
            com.google.crypto.tink.shaded.protobuf.p<?> r7 = r0.f55408o
            boolean r8 = r0.f55400f
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r9 = r0.f55407n
            r10 = 0
            r11 = 1048575(0xfffff, float:1.469367E-39)
            r12 = 1
            r13 = 0
            if (r4 != r5) goto L57f
            com.google.crypto.tink.shaded.protobuf.m0 r4 = r9.g(r1)
            r9.r(r4, r2)
            if (r8 == 0) goto L6a
            com.google.crypto.tink.shaded.protobuf.s r4 = r7.c(r1)
            com.google.crypto.tink.shaded.protobuf.h0 r5 = r4.f55522a
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L6a
            boolean r5 = r4.f55524c
            com.google.crypto.tink.shaded.protobuf.h0 r4 = r4.f55522a
            if (r5 == 0) goto L52
            com.google.crypto.tink.shaded.protobuf.B$b r5 = new com.google.crypto.tink.shaded.protobuf.B$b
            com.google.crypto.tink.shaded.protobuf.i0<K, V>$b r8 = r4.f55465g
            if (r8 != 0) goto L48
            com.google.crypto.tink.shaded.protobuf.i0$b r8 = new com.google.crypto.tink.shaded.protobuf.i0$b
            r8.<init>(r4)
            r4.f55465g = r8
        L48:
            com.google.crypto.tink.shaded.protobuf.i0<K, V>$b r4 = r4.f55465g
            java.util.Iterator r4 = r4.iterator()
            r5.<init>(r4)
            goto L63
        L52:
            com.google.crypto.tink.shaded.protobuf.i0<K, V>$b r5 = r4.f55465g
            if (r5 != 0) goto L5d
            com.google.crypto.tink.shaded.protobuf.i0$b r5 = new com.google.crypto.tink.shaded.protobuf.i0$b
            r5.<init>(r4)
            r4.f55465g = r5
        L5d:
            com.google.crypto.tink.shaded.protobuf.i0<K, V>$b r4 = r4.f55465g
            java.util.Iterator r5 = r4.iterator()
        L63:
            java.lang.Object r4 = r5.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            goto L6b
        L6a:
            r4 = r10
        L6b:
            int r5 = r6.length
            int r5 = r5 + (-3)
        L6e:
            if (r5 < 0) goto L578
            int r8 = r0.S(r5)
            r9 = r6[r5]
            if (r4 == 0) goto L82
            r7.a(r4)
            if (r9 < 0) goto L7e
            goto L82
        L7e:
            r7.j(r4)
            throw r10
        L82:
            int r14 = R(r8)
            switch(r14) {
                case 0: goto L563;
                case 1: goto L551;
                case 2: goto L53f;
                case 3: goto L52d;
                case 4: goto L51b;
                case 5: goto L509;
                case 6: goto L4f7;
                case 7: goto L4e4;
                case 8: goto L4d1;
                case 9: goto L4ba;
                case 10: goto L4a5;
                case 11: goto L492;
                case 12: goto L47f;
                case 13: goto L46c;
                case 14: goto L459;
                case 15: goto L446;
                case 16: goto L433;
                case 17: goto L41c;
                case 18: goto L40b;
                case 19: goto L3fa;
                case 20: goto L3e9;
                case 21: goto L3d8;
                case 22: goto L3c7;
                case 23: goto L3b6;
                case 24: goto L3a5;
                case 25: goto L394;
                case 26: goto L383;
                case 27: goto L36e;
                case 28: goto L35d;
                case 29: goto L34c;
                case 30: goto L33b;
                case 31: goto L32a;
                case 32: goto L319;
                case 33: goto L308;
                case 34: goto L2f7;
                case 35: goto L2e6;
                case 36: goto L2d5;
                case 37: goto L2c4;
                case 38: goto L2b3;
                case 39: goto L2a2;
                case 40: goto L291;
                case 41: goto L280;
                case 42: goto L26f;
                case 43: goto L25e;
                case 44: goto L24d;
                case 45: goto L23c;
                case 46: goto L22b;
                case 47: goto L21a;
                case 48: goto L209;
                case 49: goto L1f4;
                case 50: goto L1e7;
                case 51: goto L1ce;
                case 52: goto L1b5;
                case 53: goto L1a4;
                case 54: goto L193;
                case 55: goto L182;
                case 56: goto L171;
                case 57: goto L160;
                case 58: goto L147;
                case 59: goto L134;
                case 60: goto L11d;
                case 61: goto L108;
                case 62: goto Lf7;
                case 63: goto Le6;
                case 64: goto Ld5;
                case 65: goto Lc4;
                case 66: goto Lb3;
                case 67: goto La2;
                case 68: goto L8b;
                default: goto L89;
            }
        L89:
            goto L574
        L8b:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            com.google.crypto.tink.shaded.protobuf.f0 r14 = r0.o(r5)
            r3.h(r9, r8, r14)
            goto L574
        La2:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            long r14 = D(r14, r1)
            r3.p(r9, r14)
            goto L574
        Lb3:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            int r8 = C(r14, r1)
            r3.o(r9, r8)
            goto L574
        Lc4:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            long r14 = D(r14, r1)
            r3.n(r9, r14)
            goto L574
        Ld5:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            int r8 = C(r14, r1)
            r3.m(r9, r8)
            goto L574
        Le6:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            int r8 = C(r14, r1)
            r3.d(r9, r8)
            goto L574
        Lf7:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            int r8 = C(r14, r1)
            r3.q(r9, r8)
            goto L574
        L108:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            com.google.crypto.tink.shaded.protobuf.h r8 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r8
            r3.b(r9, r8)
            goto L574
        L11d:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            com.google.crypto.tink.shaded.protobuf.f0 r14 = r0.o(r5)
            r3.k(r9, r8, r14)
            goto L574
        L134:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            V(r9, r8, r2)
            goto L574
        L147:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r3.a(r9, r8)
            goto L574
        L160:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            int r8 = C(r14, r1)
            r3.e(r9, r8)
            goto L574
        L171:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            long r14 = D(r14, r1)
            r3.f(r9, r14)
            goto L574
        L182:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            int r8 = C(r14, r1)
            r3.i(r9, r8)
            goto L574
        L193:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            long r14 = D(r14, r1)
            r3.r(r9, r14)
            goto L574
        L1a4:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            long r14 = D(r14, r1)
            r3.j(r9, r14)
            goto L574
        L1b5:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.lang.Float r8 = (java.lang.Float) r8
            float r8 = r8.floatValue()
            r3.g(r8, r9)
            goto L574
        L1ce:
            boolean r14 = r0.t(r9, r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.lang.Double r8 = (java.lang.Double) r8
            double r14 = r8.doubleValue()
            r3.c(r9, r14)
            goto L574
        L1e7:
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            r0.U(r2, r9, r8, r5)
            goto L574
        L1f4:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.f0 r14 = r0.o(r5)
            com.google.crypto.tink.shaded.protobuf.g0.I(r9, r8, r2, r14)
            goto L574
        L209:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.P(r9, r8, r2, r12)
            goto L574
        L21a:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.O(r9, r8, r2, r12)
            goto L574
        L22b:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.N(r9, r8, r2, r12)
            goto L574
        L23c:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.M(r9, r8, r2, r12)
            goto L574
        L24d:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.E(r9, r8, r2, r12)
            goto L574
        L25e:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.R(r9, r8, r2, r12)
            goto L574
        L26f:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.B(r9, r8, r2, r12)
            goto L574
        L280:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.F(r9, r8, r2, r12)
            goto L574
        L291:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.G(r9, r8, r2, r12)
            goto L574
        L2a2:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.J(r9, r8, r2, r12)
            goto L574
        L2b3:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.S(r9, r8, r2, r12)
            goto L574
        L2c4:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.K(r9, r8, r2, r12)
            goto L574
        L2d5:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.H(r9, r8, r2, r12)
            goto L574
        L2e6:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.D(r9, r8, r2, r12)
            goto L574
        L2f7:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.P(r9, r8, r2, r13)
            goto L574
        L308:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.O(r9, r8, r2, r13)
            goto L574
        L319:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.N(r9, r8, r2, r13)
            goto L574
        L32a:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.M(r9, r8, r2, r13)
            goto L574
        L33b:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.E(r9, r8, r2, r13)
            goto L574
        L34c:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.R(r9, r8, r2, r13)
            goto L574
        L35d:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.C(r9, r8, r2)
            goto L574
        L36e:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.f0 r14 = r0.o(r5)
            com.google.crypto.tink.shaded.protobuf.g0.L(r9, r8, r2, r14)
            goto L574
        L383:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.Q(r9, r8, r2)
            goto L574
        L394:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.B(r9, r8, r2, r13)
            goto L574
        L3a5:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.F(r9, r8, r2, r13)
            goto L574
        L3b6:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.G(r9, r8, r2, r13)
            goto L574
        L3c7:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.J(r9, r8, r2, r13)
            goto L574
        L3d8:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.S(r9, r8, r2, r13)
            goto L574
        L3e9:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.K(r9, r8, r2, r13)
            goto L574
        L3fa:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.H(r9, r8, r2, r13)
            goto L574
        L40b:
            r9 = r6[r5]
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            java.util.List r8 = (java.util.List) r8
            com.google.crypto.tink.shaded.protobuf.g0.D(r9, r8, r2, r13)
            goto L574
        L41c:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            com.google.crypto.tink.shaded.protobuf.f0 r14 = r0.o(r5)
            r3.h(r9, r8, r14)
            goto L574
        L433:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r14 = r8.h(r14, r1)
            r3.p(r9, r14)
            goto L574
        L446:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r8 = r8.g(r14, r1)
            r3.o(r9, r8)
            goto L574
        L459:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r14 = r8.h(r14, r1)
            r3.n(r9, r14)
            goto L574
        L46c:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r8 = r8.g(r14, r1)
            r3.m(r9, r8)
            goto L574
        L47f:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r8 = r8.g(r14, r1)
            r3.d(r9, r8)
            goto L574
        L492:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r8 = r8.g(r14, r1)
            r3.q(r9, r8)
            goto L574
        L4a5:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            com.google.crypto.tink.shaded.protobuf.h r8 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r8
            r3.b(r9, r8)
            goto L574
        L4ba:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            com.google.crypto.tink.shaded.protobuf.f0 r14 = r0.o(r5)
            r3.k(r9, r8, r14)
            goto L574
        L4d1:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r8 = r8.i(r14, r1)
            V(r9, r8, r2)
            goto L574
        L4e4:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            boolean r8 = r8.c(r14, r1)
            r3.a(r9, r8)
            goto L574
        L4f7:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r8 = r8.g(r14, r1)
            r3.e(r9, r8)
            goto L574
        L509:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r14 = r8.h(r14, r1)
            r3.f(r9, r14)
            goto L574
        L51b:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r8 = r8.g(r14, r1)
            r3.i(r9, r8)
            goto L574
        L52d:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r14 = r8.h(r14, r1)
            r3.r(r9, r14)
            goto L574
        L53f:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r14 = r8.h(r14, r1)
            r3.j(r9, r14)
            goto L574
        L551:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            float r8 = r8.f(r14, r1)
            r3.g(r8, r9)
            goto L574
        L563:
            boolean r14 = r0.s(r5, r1)
            if (r14 == 0) goto L574
            r8 = r8 & r11
            long r14 = (long) r8
            com.google.crypto.tink.shaded.protobuf.p0$e r8 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            double r14 = r8.e(r14, r1)
            r3.c(r9, r14)
        L574:
            int r5 = r5 + (-3)
            goto L6e
        L578:
            if (r4 != 0) goto L57b
            return
        L57b:
            r7.j(r4)
            throw r10
        L57f:
            boolean r4 = r0.f55402h
            if (r4 == 0) goto Lc1b
            if (r8 == 0) goto L59c
            com.google.crypto.tink.shaded.protobuf.s r4 = r7.c(r1)
            com.google.crypto.tink.shaded.protobuf.h0 r5 = r4.f55522a
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L59c
            java.util.Iterator r4 = r4.f()
            java.lang.Object r4 = r4.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            goto L59d
        L59c:
            r4 = r10
        L59d:
            int r5 = r6.length
            r8 = r13
        L59f:
            if (r8 >= r5) goto Lc0b
            int r14 = r0.S(r8)
            r15 = r6[r8]
            if (r4 == 0) goto L5b3
            r7.a(r4)
            if (r15 >= 0) goto L5af
            goto L5b3
        L5af:
            r7.j(r4)
            throw r10
        L5b3:
            int r16 = R(r14)
            switch(r16) {
                case 0: goto Lbed;
                case 1: goto Lbd6;
                case 2: goto Lbbf;
                case 3: goto Lba8;
                case 4: goto Lb91;
                case 5: goto Lb79;
                case 6: goto Lb61;
                case 7: goto Lb49;
                case 8: goto Lb31;
                case 9: goto Lb15;
                case 10: goto Lafb;
                case 11: goto Lae3;
                case 12: goto Lacb;
                case 13: goto Lab3;
                case 14: goto La9b;
                case 15: goto La83;
                case 16: goto La6b;
                case 17: goto La4f;
                case 18: goto La39;
                case 19: goto La23;
                case 20: goto La0d;
                case 21: goto L9f7;
                case 22: goto L9e1;
                case 23: goto L9cb;
                case 24: goto L9b5;
                case 25: goto L99f;
                case 26: goto L989;
                case 27: goto L96f;
                case 28: goto L959;
                case 29: goto L943;
                case 30: goto L92d;
                case 31: goto L917;
                case 32: goto L901;
                case 33: goto L8eb;
                case 34: goto L8d5;
                case 35: goto L8bf;
                case 36: goto L8a9;
                case 37: goto L893;
                case 38: goto L87d;
                case 39: goto L867;
                case 40: goto L851;
                case 41: goto L83b;
                case 42: goto L825;
                case 43: goto L80f;
                case 44: goto L7f9;
                case 45: goto L7e3;
                case 46: goto L7cd;
                case 47: goto L7b7;
                case 48: goto L7a1;
                case 49: goto L787;
                case 50: goto L775;
                case 51: goto L757;
                case 52: goto L739;
                case 53: goto L723;
                case 54: goto L70d;
                case 55: goto L6f7;
                case 56: goto L6e1;
                case 57: goto L6cb;
                case 58: goto L6ad;
                case 59: goto L695;
                case 60: goto L679;
                case 61: goto L65f;
                case 62: goto L649;
                case 63: goto L633;
                case 64: goto L61d;
                case 65: goto L607;
                case 66: goto L5f1;
                case 67: goto L5db;
                case 68: goto L5c0;
                default: goto L5ba;
            }
        L5ba:
            r16 = r10
            r17 = r11
            goto Lc03
        L5c0:
            boolean r16 = r0.t(r15, r8, r1)
            if (r16 == 0) goto L5ba
            r14 = r14 & r11
            r16 = r10
            r17 = r11
            long r10 = (long) r14
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            com.google.crypto.tink.shaded.protobuf.f0 r11 = r0.o(r8)
            r3.h(r15, r10, r11)
            goto Lc03
        L5db:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            long r10 = D(r10, r1)
            r3.p(r15, r10)
            goto Lc03
        L5f1:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            int r10 = C(r10, r1)
            r3.o(r15, r10)
            goto Lc03
        L607:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            long r10 = D(r10, r1)
            r3.n(r15, r10)
            goto Lc03
        L61d:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            int r10 = C(r10, r1)
            r3.m(r15, r10)
            goto Lc03
        L633:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            int r10 = C(r10, r1)
            r3.d(r15, r10)
            goto Lc03
        L649:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            int r10 = C(r10, r1)
            r3.q(r15, r10)
            goto Lc03
        L65f:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            com.google.crypto.tink.shaded.protobuf.h r10 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r10
            r3.b(r15, r10)
            goto Lc03
        L679:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            com.google.crypto.tink.shaded.protobuf.f0 r11 = r0.o(r8)
            r3.k(r15, r10, r11)
            goto Lc03
        L695:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            V(r15, r10, r2)
            goto Lc03
        L6ad:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r3.a(r15, r10)
            goto Lc03
        L6cb:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            int r10 = C(r10, r1)
            r3.e(r15, r10)
            goto Lc03
        L6e1:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            long r10 = D(r10, r1)
            r3.f(r15, r10)
            goto Lc03
        L6f7:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            int r10 = C(r10, r1)
            r3.i(r15, r10)
            goto Lc03
        L70d:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            long r10 = D(r10, r1)
            r3.r(r15, r10)
            goto Lc03
        L723:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            long r10 = D(r10, r1)
            r3.j(r15, r10)
            goto Lc03
        L739:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            java.lang.Float r10 = (java.lang.Float) r10
            float r10 = r10.floatValue()
            r3.g(r10, r15)
            goto Lc03
        L757:
            r16 = r10
            r17 = r11
            boolean r10 = r0.t(r15, r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            java.lang.Double r10 = (java.lang.Double) r10
            double r10 = r10.doubleValue()
            r3.c(r15, r10)
            goto Lc03
        L775:
            r16 = r10
            r17 = r11
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            r0.U(r2, r15, r10, r8)
            goto Lc03
        L787:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.f0 r14 = r0.o(r8)
            com.google.crypto.tink.shaded.protobuf.g0.I(r10, r11, r2, r14)
            goto Lc03
        L7a1:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.P(r10, r11, r2, r12)
            goto Lc03
        L7b7:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.O(r10, r11, r2, r12)
            goto Lc03
        L7cd:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.N(r10, r11, r2, r12)
            goto Lc03
        L7e3:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.M(r10, r11, r2, r12)
            goto Lc03
        L7f9:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.E(r10, r11, r2, r12)
            goto Lc03
        L80f:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.R(r10, r11, r2, r12)
            goto Lc03
        L825:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.B(r10, r11, r2, r12)
            goto Lc03
        L83b:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.F(r10, r11, r2, r12)
            goto Lc03
        L851:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.G(r10, r11, r2, r12)
            goto Lc03
        L867:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.J(r10, r11, r2, r12)
            goto Lc03
        L87d:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.S(r10, r11, r2, r12)
            goto Lc03
        L893:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.K(r10, r11, r2, r12)
            goto Lc03
        L8a9:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.H(r10, r11, r2, r12)
            goto Lc03
        L8bf:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.D(r10, r11, r2, r12)
            goto Lc03
        L8d5:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.P(r10, r11, r2, r13)
            goto Lc03
        L8eb:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.O(r10, r11, r2, r13)
            goto Lc03
        L901:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.N(r10, r11, r2, r13)
            goto Lc03
        L917:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.M(r10, r11, r2, r13)
            goto Lc03
        L92d:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.E(r10, r11, r2, r13)
            goto Lc03
        L943:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.R(r10, r11, r2, r13)
            goto Lc03
        L959:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.C(r10, r11, r2)
            goto Lc03
        L96f:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.f0 r14 = r0.o(r8)
            com.google.crypto.tink.shaded.protobuf.g0.L(r10, r11, r2, r14)
            goto Lc03
        L989:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.Q(r10, r11, r2)
            goto Lc03
        L99f:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.B(r10, r11, r2, r13)
            goto Lc03
        L9b5:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.F(r10, r11, r2, r13)
            goto Lc03
        L9cb:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.G(r10, r11, r2, r13)
            goto Lc03
        L9e1:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.J(r10, r11, r2, r13)
            goto Lc03
        L9f7:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.S(r10, r11, r2, r13)
            goto Lc03
        La0d:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.K(r10, r11, r2, r13)
            goto Lc03
        La23:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.H(r10, r11, r2, r13)
            goto Lc03
        La39:
            r16 = r10
            r17 = r11
            r10 = r6[r8]
            r11 = r14 & r17
            long r14 = (long) r11
            com.google.crypto.tink.shaded.protobuf.p0$e r11 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r11 = r11.i(r14, r1)
            java.util.List r11 = (java.util.List) r11
            com.google.crypto.tink.shaded.protobuf.g0.D(r10, r11, r2, r13)
            goto Lc03
        La4f:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            com.google.crypto.tink.shaded.protobuf.f0 r11 = r0.o(r8)
            r3.h(r15, r10, r11)
            goto Lc03
        La6b:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r10 = r14.h(r10, r1)
            r3.p(r15, r10)
            goto Lc03
        La83:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r10 = r14.g(r10, r1)
            r3.o(r15, r10)
            goto Lc03
        La9b:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r10 = r14.h(r10, r1)
            r3.n(r15, r10)
            goto Lc03
        Lab3:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r10 = r14.g(r10, r1)
            r3.m(r15, r10)
            goto Lc03
        Lacb:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r10 = r14.g(r10, r1)
            r3.d(r15, r10)
            goto Lc03
        Lae3:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r10 = r14.g(r10, r1)
            r3.q(r15, r10)
            goto Lc03
        Lafb:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            com.google.crypto.tink.shaded.protobuf.h r10 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r10
            r3.b(r15, r10)
            goto Lc03
        Lb15:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            com.google.crypto.tink.shaded.protobuf.f0 r11 = r0.o(r8)
            r3.k(r15, r10, r11)
            goto Lc03
        Lb31:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r10 = r14.i(r10, r1)
            V(r15, r10, r2)
            goto Lc03
        Lb49:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            boolean r10 = r14.c(r10, r1)
            r3.a(r15, r10)
            goto Lc03
        Lb61:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r10 = r14.g(r10, r1)
            r3.e(r15, r10)
            goto Lc03
        Lb79:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r10 = r14.h(r10, r1)
            r3.f(r15, r10)
            goto Lc03
        Lb91:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r10 = r14.g(r10, r1)
            r3.i(r15, r10)
            goto Lc03
        Lba8:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r10 = r14.h(r10, r1)
            r3.r(r15, r10)
            goto Lc03
        Lbbf:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r10 = r14.h(r10, r1)
            r3.j(r15, r10)
            goto Lc03
        Lbd6:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            float r10 = r14.f(r10, r1)
            r3.g(r10, r15)
            goto Lc03
        Lbed:
            r16 = r10
            r17 = r11
            boolean r10 = r0.s(r8, r1)
            if (r10 == 0) goto Lc03
            r10 = r14 & r17
            long r10 = (long) r10
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            double r10 = r14.e(r10, r1)
            r3.c(r15, r10)
        Lc03:
            int r8 = r8 + 3
            r10 = r16
            r11 = r17
            goto L59f
        Lc0b:
            r16 = r10
            if (r4 != 0) goto Lc17
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r9.g(r1)
            r9.r(r0, r2)
            return
        Lc17:
            r7.j(r4)
            throw r16
        Lc1b:
            r18.T(r19, r20)
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final int i(com.google.crypto.tink.shaded.protobuf.AbstractC4850a r2) {
            r1 = this;
            boolean r0 = r1.f55402h
            if (r0 == 0) goto L9
            int r1 = r1.r(r2)
            return r1
        L9:
            int r1 = r1.q(r2)
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void j(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r11, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r12) {
            r10 = this;
            r12.getClass()
            r0 = 0
        L4:
            int[] r1 = r10.f55395a
            int r2 = r1.length
            if (r0 >= r2) goto L1b3
            int r2 = r10.S(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            long r6 = (long) r3
            r1 = r1[r0]
            int r2 = R(r2)
            switch(r2) {
                case 0: goto L19b;
                case 1: goto L187;
                case 2: goto L173;
                case 3: goto L15f;
                case 4: goto L14b;
                case 5: goto L137;
                case 6: goto L123;
                case 7: goto L10f;
                case 8: goto Lfb;
                case 9: goto Lf6;
                case 10: goto Le2;
                case 11: goto Lce;
                case 12: goto Lba;
                case 13: goto La6;
                case 14: goto L92;
                case 15: goto L7f;
                case 16: goto L6c;
                case 17: goto L68;
                case 18: goto L62;
                case 19: goto L62;
                case 20: goto L62;
                case 21: goto L62;
                case 22: goto L62;
                case 23: goto L62;
                case 24: goto L62;
                case 25: goto L62;
                case 26: goto L62;
                case 27: goto L62;
                case 28: goto L62;
                case 29: goto L62;
                case 30: goto L62;
                case 31: goto L62;
                case 32: goto L62;
                case 33: goto L62;
                case 34: goto L62;
                case 35: goto L62;
                case 36: goto L62;
                case 37: goto L62;
                case 38: goto L62;
                case 39: goto L62;
                case 40: goto L62;
                case 41: goto L62;
                case 42: goto L62;
                case 43: goto L62;
                case 44: goto L62;
                case 45: goto L62;
                case 46: goto L62;
                case 47: goto L62;
                case 48: goto L62;
                case 49: goto L62;
                case 50: goto L4c;
                case 51: goto L39;
                case 52: goto L39;
                case 53: goto L39;
                case 54: goto L39;
                case 55: goto L39;
                case 56: goto L39;
                case 57: goto L39;
                case 58: goto L39;
                case 59: goto L39;
                case 60: goto L35;
                case 61: goto L22;
                case 62: goto L22;
                case 63: goto L22;
                case 64: goto L22;
                case 65: goto L22;
                case 66: goto L22;
                case 67: goto L22;
                case 68: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L1f
        L1c:
            r10.y(r11, r12, r0)
        L1f:
            r5 = r11
            goto L1ae
        L22:
            boolean r2 = r10.t(r1, r0, r12)
            if (r2 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r2 = r2.i(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.o(r6, r11, r2)
            r10.P(r1, r0, r11)
            goto L1f
        L35:
            r10.y(r11, r12, r0)
            goto L1f
        L39:
            boolean r2 = r10.t(r1, r0, r12)
            if (r2 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r2 = r2.i(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.o(r6, r11, r2)
            r10.P(r1, r0, r11)
            goto L1f
        L4c:
            java.lang.Class<?> r1 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r2 = r1.i(r6, r11)
            java.lang.Object r1 = r1.i(r6, r12)
            com.google.crypto.tink.shaded.protobuf.K r3 = r10.f55409p
            com.google.crypto.tink.shaded.protobuf.J r1 = r3.a(r2, r1)
            com.google.crypto.tink.shaded.protobuf.p0.o(r6, r11, r1)
            goto L1f
        L62:
            com.google.crypto.tink.shaded.protobuf.F r1 = r10.f55406m
            r1.b(r11, r12, r6)
            goto L1f
        L68:
            r10.x(r11, r12, r0)
            goto L1f
        L6c:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r1 = r1.h(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.n(r11, r6, r1)
            r10.O(r0, r11)
            goto L1f
        L7f:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r1 = r1.g(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.m(r1, r6, r11)
            r10.O(r0, r11)
            goto L1f
        L92:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r1 = r1.h(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.n(r11, r6, r1)
            r10.O(r0, r11)
            goto L1f
        La6:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r1 = r1.g(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.m(r1, r6, r11)
            r10.O(r0, r11)
            goto L1f
        Lba:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r1 = r1.g(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.m(r1, r6, r11)
            r10.O(r0, r11)
            goto L1f
        Lce:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r1 = r1.g(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.m(r1, r6, r11)
            r10.O(r0, r11)
            goto L1f
        Le2:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r1 = r1.i(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.o(r6, r11, r1)
            r10.O(r0, r11)
            goto L1f
        Lf6:
            r10.x(r11, r12, r0)
            goto L1f
        Lfb:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r1 = r1.i(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.o(r6, r11, r1)
            r10.O(r0, r11)
            goto L1f
        L10f:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            boolean r2 = r1.c(r6, r12)
            r1.k(r2, r6, r11)
            r10.O(r0, r11)
            goto L1f
        L123:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r1 = r1.g(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.m(r1, r6, r11)
            r10.O(r0, r11)
            goto L1f
        L137:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r1 = r1.h(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.n(r11, r6, r1)
            r10.O(r0, r11)
            goto L1f
        L14b:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r1 = r1.g(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.m(r1, r6, r11)
            r10.O(r0, r11)
            goto L1f
        L15f:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r1 = r1.h(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.n(r11, r6, r1)
            r10.O(r0, r11)
            goto L1f
        L173:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r1 = r1.h(r6, r12)
            com.google.crypto.tink.shaded.protobuf.p0.n(r11, r6, r1)
            r10.O(r0, r11)
            goto L1f
        L187:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            float r2 = r1.f(r6, r12)
            r1.n(r11, r6, r2)
            r10.O(r0, r11)
            goto L1f
        L19b:
            boolean r1 = r10.s(r0, r12)
            if (r1 == 0) goto L1f
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            double r8 = r4.e(r6, r12)
            r5 = r11
            r4.m(r5, r6, r8)
            r10.O(r0, r5)
        L1ae:
            int r0 = r0 + 3
            r11 = r5
            goto L4
        L1b3:
            r5 = r11
            java.lang.Class<?> r11 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r11 = r10.f55407n
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r11.g(r5)
            com.google.crypto.tink.shaded.protobuf.m0 r1 = r11.g(r12)
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r11.k(r0, r1)
            r11.o(r5, r0)
            boolean r11 = r10.f55400f
            if (r11 == 0) goto L1d0
            com.google.crypto.tink.shaded.protobuf.p<?> r10 = r10.f55408o
            com.google.crypto.tink.shaded.protobuf.g0.y(r10, r5, r12)
        L1d0:
            return
    }

    public final boolean k(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r1, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r2, int r3) {
            r0 = this;
            boolean r1 = r0.s(r3, r1)
            boolean r0 = r0.s(r3, r2)
            if (r1 != r0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final void l(java.lang.Object r4, int r5, java.lang.Object r6, com.google.crypto.tink.shaded.protobuf.l0 r7) {
            r3 = this;
            int[] r0 = r3.f55395a
            r0 = r0[r5]
            int r0 = r3.S(r5)
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r1
            long r0 = (long) r0
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r2.i(r0, r4)
            if (r4 != 0) goto L16
            goto L5a
        L16:
            com.google.crypto.tink.shaded.protobuf.y$c r0 = r3.m(r5)
            if (r0 != 0) goto L1d
            goto L5a
        L1d:
            com.google.crypto.tink.shaded.protobuf.K r1 = r3.f55409p
            com.google.crypto.tink.shaded.protobuf.J r4 = r1.c(r4)
            java.lang.Object r3 = r3.n(r5)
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
            r7.m()
        L52:
            r4.getKey()
            r4.getValue()
            r3 = 0
            throw r3
        L5a:
            return
    }

    public final com.google.crypto.tink.shaded.protobuf.C4873y.c m(int r4) {
            r3 = this;
            r0 = 3
            r1 = 2
            r2 = 1
            int r4 = J3.J.b(r4, r0, r1, r2)
            java.lang.Object[] r3 = r3.f55396b
            r3 = r3[r4]
            com.google.crypto.tink.shaded.protobuf.y$c r3 = (com.google.crypto.tink.shaded.protobuf.C4873y.c) r3
            return r3
    }

    public final java.lang.Object n(int r1) {
            r0 = this;
            int r1 = r1 / 3
            int r1 = r1 * 2
            java.lang.Object[] r0 = r0.f55396b
            r0 = r0[r1]
            return r0
    }

    public final com.google.crypto.tink.shaded.protobuf.f0 o(int r3) {
            r2 = this;
            int r3 = r3 / 3
            int r3 = r3 * 2
            java.lang.Object[] r2 = r2.f55396b
            r0 = r2[r3]
            com.google.crypto.tink.shaded.protobuf.f0 r0 = (com.google.crypto.tink.shaded.protobuf.f0) r0
            if (r0 == 0) goto Ld
            return r0
        Ld:
            com.google.crypto.tink.shaded.protobuf.b0 r0 = com.google.crypto.tink.shaded.protobuf.b0.f55416c
            int r1 = r3 + 1
            r1 = r2[r1]
            java.lang.Class r1 = (java.lang.Class) r1
            com.google.crypto.tink.shaded.protobuf.f0 r0 = r0.a(r1)
            r2[r3] = r0
            return r0
    }

    public final int q(com.google.crypto.tink.shaded.protobuf.AbstractC4850a r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            sun.misc.Unsafe r3 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            r5 = -1
            r6 = 0
            r7 = 0
            r8 = 0
        Lb:
            int[] r9 = r0.f55395a
            int r10 = r9.length
            if (r6 >= r10) goto L4f2
            int r10 = r0.S(r6)
            r11 = r9[r6]
            int r12 = R(r10)
            r13 = 17
            r14 = 1048575(0xfffff, float:1.469367E-39)
            if (r12 > r13) goto L34
            int r13 = r6 + 2
            r9 = r9[r13]
            r13 = r9 & r14
            int r9 = r9 >>> 20
            int r9 = r2 << r9
            if (r13 == r5) goto L35
            long r4 = (long) r13
            int r8 = r3.getInt(r1, r4)
            r5 = r13
            goto L35
        L34:
            r9 = 0
        L35:
            r4 = r10 & r14
            long r13 = (long) r4
            r10 = 4
            r16 = 63
            r4 = 8
            switch(r12) {
                case 0: goto L4e7;
                case 1: goto L4de;
                case 2: goto L4cc;
                case 3: goto L4ba;
                case 4: goto L4a8;
                case 5: goto L49e;
                case 6: goto L494;
                case 7: goto L48b;
                case 8: goto L46b;
                case 9: goto L459;
                case 10: goto L449;
                case 11: goto L43b;
                case 12: goto L429;
                case 13: goto L41f;
                case 14: goto L416;
                case 15: goto L3ff;
                case 16: goto L3e8;
                case 17: goto L3d4;
                case 18: goto L3c8;
                case 19: goto L3bc;
                case 20: goto L3b0;
                case 21: goto L3a4;
                case 22: goto L398;
                case 23: goto L38c;
                case 24: goto L380;
                case 25: goto L367;
                case 26: goto L35b;
                case 27: goto L34b;
                case 28: goto L33f;
                case 29: goto L333;
                case 30: goto L327;
                case 31: goto L31b;
                case 32: goto L30f;
                case 33: goto L303;
                case 34: goto L2f7;
                case 35: goto L2e1;
                case 36: goto L2cb;
                case 37: goto L2b5;
                case 38: goto L29f;
                case 39: goto L289;
                case 40: goto L273;
                case 41: goto L25d;
                case 42: goto L245;
                case 43: goto L22f;
                case 44: goto L219;
                case 45: goto L203;
                case 46: goto L1ed;
                case 47: goto L1d7;
                case 48: goto L1c1;
                case 49: goto L199;
                case 50: goto L189;
                case 51: goto L17d;
                case 52: goto L171;
                case 53: goto L15d;
                case 54: goto L149;
                case 55: goto L135;
                case 56: goto L129;
                case 57: goto L11d;
                case 58: goto L111;
                case 59: goto Led;
                case 60: goto Ld9;
                case 61: goto Lc7;
                case 62: goto Lb8;
                case 63: goto La5;
                case 64: goto L99;
                case 65: goto L8d;
                case 66: goto L74;
                case 67: goto L59;
                case 68: goto L42;
                default: goto L40;
            }
        L40:
            goto L4ee
        L42:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            java.lang.Object r4 = r3.getObject(r1, r13)
            com.google.crypto.tink.shaded.protobuf.P r4 = (com.google.crypto.tink.shaded.protobuf.P) r4
            com.google.crypto.tink.shaded.protobuf.f0 r9 = r0.o(r6)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.l1(r11, r4, r9)
        L56:
            int r7 = r7 + r4
            goto L4ee
        L59:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            long r9 = D(r13, r1)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            long r11 = r9 << r2
            long r9 = r9 >> r16
            long r9 = r9 ^ r11
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r9)
        L70:
            int r9 = r9 + r4
        L71:
            int r7 = r7 + r9
            goto L4ee
        L74:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r4 = C(r13, r1)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r10 = r4 << 1
            int r4 = r4 >> 31
            r4 = r4 ^ r10
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r4)
        L8b:
            int r4 = r4 + r9
            goto L56
        L8d:
            boolean r9 = r0.t(r11, r6, r1)
            if (r9 == 0) goto L4ee
            int r7 = A3.f.a(r11, r4, r7)
            goto L4ee
        L99:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r7 = A3.f.a(r11, r10, r7)
            goto L4ee
        La5:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r4 = C(r13, r1)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r4)
            goto L8b
        Lb8:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r4 = C(r13, r1)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.r1(r11, r4)
            goto L56
        Lc7:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            java.lang.Object r4 = r3.getObject(r1, r13)
            com.google.crypto.tink.shaded.protobuf.h r4 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.h1(r11, r4)
            goto L56
        Ld9:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            java.lang.Object r4 = r3.getObject(r1, r13)
            com.google.crypto.tink.shaded.protobuf.f0 r9 = r0.o(r6)
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.l(r11, r4, r9)
            goto L56
        Led:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            java.lang.Object r4 = r3.getObject(r1, r13)
            boolean r9 = r4 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r9 == 0) goto L105
            com.google.crypto.tink.shaded.protobuf.h r4 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.h1(r11, r4)
        L101:
            int r4 = r4 + r7
            r7 = r4
            goto L4ee
        L105:
            java.lang.String r4 = (java.lang.String) r4
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.o1(r4)
        L10f:
            int r4 = r4 + r9
            goto L101
        L111:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r7 = A3.f.a(r11, r2, r7)
            goto L4ee
        L11d:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.j1(r11)
            goto L56
        L129:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.k1(r11)
            goto L56
        L135:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r4 = C(r13, r1)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r4)
            goto L8b
        L149:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            long r9 = D(r13, r1)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r9)
            goto L70
        L15d:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            long r9 = D(r13, r1)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r9)
            goto L70
        L171:
            boolean r4 = r0.t(r11, r6, r1)
            if (r4 == 0) goto L4ee
            int r7 = A3.f.a(r11, r10, r7)
            goto L4ee
        L17d:
            boolean r9 = r0.t(r11, r6, r1)
            if (r9 == 0) goto L4ee
            int r7 = A3.f.a(r11, r4, r7)
            goto L4ee
        L189:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.lang.Object r9 = r0.n(r6)
            com.google.crypto.tink.shaded.protobuf.K r10 = r0.f55409p
            int r4 = r10.f(r4, r11, r9)
            goto L56
        L199:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            com.google.crypto.tink.shaded.protobuf.f0 r9 = r0.o(r6)
            java.lang.Class<?> r10 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            int r10 = r4.size()
            if (r10 != 0) goto L1ad
            r13 = 0
            goto L1be
        L1ad:
            r12 = 0
            r13 = 0
        L1af:
            if (r12 >= r10) goto L1be
            java.lang.Object r14 = r4.get(r12)
            com.google.crypto.tink.shaded.protobuf.P r14 = (com.google.crypto.tink.shaded.protobuf.P) r14
            int r14 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.l1(r11, r14, r9)
            int r13 = r13 + r14
            int r12 = r12 + r2
            goto L1af
        L1be:
            int r7 = r7 + r13
            goto L4ee
        L1c1:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.q(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L1d7:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.o(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L1ed:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.g(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L203:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.e(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L219:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.c(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L22f:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.t(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L245:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            java.lang.Class<?> r9 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            int r4 = r4.size()
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L25d:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.e(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L273:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.g(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L289:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.i(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L29f:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.v(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L2b5:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.k(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L2cb:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.e(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L2e1:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.g(r4)
            if (r4 <= 0) goto L4ee
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r7 = Hd.a.a(r4, r9, r4, r7)
            goto L4ee
        L2f7:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.p(r11, r4)
            goto L56
        L303:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.n(r11, r4)
            goto L56
        L30f:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.f(r11, r4)
            goto L56
        L31b:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.d(r11, r4)
            goto L56
        L327:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.b(r11, r4)
            goto L56
        L333:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.s(r11, r4)
            goto L56
        L33f:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.a(r11, r4)
            goto L56
        L34b:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            com.google.crypto.tink.shaded.protobuf.f0 r9 = r0.o(r6)
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.m(r11, r4, r9)
            goto L56
        L35b:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.r(r11, r4)
            goto L56
        L367:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            java.lang.Class<?> r9 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            int r4 = r4.size()
            if (r4 != 0) goto L378
            r9 = 0
            goto L71
        L378:
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r9 = r9 + r2
            int r9 = r9 * r4
            goto L71
        L380:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.d(r11, r4)
            goto L56
        L38c:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.f(r11, r4)
            goto L56
        L398:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.h(r11, r4)
            goto L56
        L3a4:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.u(r11, r4)
            goto L56
        L3b0:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.j(r11, r4)
            goto L56
        L3bc:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.d(r11, r4)
            goto L56
        L3c8:
            java.lang.Object r4 = r3.getObject(r1, r13)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.f(r11, r4)
            goto L56
        L3d4:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            java.lang.Object r4 = r3.getObject(r1, r13)
            com.google.crypto.tink.shaded.protobuf.P r4 = (com.google.crypto.tink.shaded.protobuf.P) r4
            com.google.crypto.tink.shaded.protobuf.f0 r9 = r0.o(r6)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.l1(r11, r4, r9)
            goto L56
        L3e8:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            long r9 = r3.getLong(r1, r13)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            long r11 = r9 << r2
            long r9 = r9 >> r16
            long r9 = r9 ^ r11
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r9)
            goto L70
        L3ff:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r4 = r3.getInt(r1, r13)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r10 = r4 << 1
            int r4 = r4 >> 31
            r4 = r4 ^ r10
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r4)
            goto L8b
        L416:
            r9 = r9 & r8
            if (r9 == 0) goto L4ee
            int r7 = A3.f.a(r11, r4, r7)
            goto L4ee
        L41f:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r7 = A3.f.a(r11, r10, r7)
            goto L4ee
        L429:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r4 = r3.getInt(r1, r13)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r4)
            goto L8b
        L43b:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r4 = r3.getInt(r1, r13)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.r1(r11, r4)
            goto L56
        L449:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            java.lang.Object r4 = r3.getObject(r1, r13)
            com.google.crypto.tink.shaded.protobuf.h r4 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.h1(r11, r4)
            goto L56
        L459:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            java.lang.Object r4 = r3.getObject(r1, r13)
            com.google.crypto.tink.shaded.protobuf.f0 r9 = r0.o(r6)
            int r4 = com.google.crypto.tink.shaded.protobuf.g0.l(r11, r4, r9)
            goto L56
        L46b:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            java.lang.Object r4 = r3.getObject(r1, r13)
            boolean r9 = r4 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r9 == 0) goto L47f
            com.google.crypto.tink.shaded.protobuf.h r4 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r4
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.h1(r11, r4)
            goto L101
        L47f:
            java.lang.String r4 = (java.lang.String) r4
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.o1(r4)
            goto L10f
        L48b:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r7 = A3.f.a(r11, r2, r7)
            goto L4ee
        L494:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.j1(r11)
            goto L56
        L49e:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.k1(r11)
            goto L56
        L4a8:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r4 = r3.getInt(r1, r13)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r4)
            goto L8b
        L4ba:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            long r9 = r3.getLong(r1, r13)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r9)
            goto L70
        L4cc:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            long r9 = r3.getLong(r1, r13)
            int r4 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r11)
            int r9 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r9)
            goto L70
        L4de:
            r4 = r8 & r9
            if (r4 == 0) goto L4ee
            int r7 = A3.f.a(r11, r10, r7)
            goto L4ee
        L4e7:
            r9 = r9 & r8
            if (r9 == 0) goto L4ee
            int r7 = A3.f.a(r11, r4, r7)
        L4ee:
            int r6 = r6 + 3
            goto Lb
        L4f2:
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r3 = r0.f55407n
            com.google.crypto.tink.shaded.protobuf.m0 r4 = r3.g(r1)
            int r3 = r3.h(r4)
            int r3 = r3 + r7
            boolean r4 = r0.f55400f
            if (r4 == 0) goto L54d
            com.google.crypto.tink.shaded.protobuf.p<?> r0 = r0.f55408o
            com.google.crypto.tink.shaded.protobuf.s r0 = r0.c(r1)
            r4 = 0
            r15 = 0
        L509:
            com.google.crypto.tink.shaded.protobuf.h0 r1 = r0.f55522a
            java.util.List<com.google.crypto.tink.shaded.protobuf.i0<K, V>$d> r5 = r1.f55460b
            int r5 = r5.size()
            if (r4 >= r5) goto L528
            java.util.Map$Entry r1 = r1.c(r4)
            java.lang.Object r5 = r1.getKey()
            com.google.crypto.tink.shaded.protobuf.s$b r5 = (com.google.crypto.tink.shaded.protobuf.C4867s.b) r5
            java.lang.Object r1 = r1.getValue()
            int r1 = com.google.crypto.tink.shaded.protobuf.C4867s.b(r5, r1)
            int r15 = r15 + r1
            int r4 = r4 + r2
            goto L509
        L528:
            java.lang.Iterable r0 = r1.d()
            java.util.Iterator r0 = r0.iterator()
        L530:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L54c
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.google.crypto.tink.shaded.protobuf.s$b r2 = (com.google.crypto.tink.shaded.protobuf.C4867s.b) r2
            java.lang.Object r1 = r1.getValue()
            int r1 = com.google.crypto.tink.shaded.protobuf.C4867s.b(r2, r1)
            int r15 = r15 + r1
            goto L530
        L54c:
            int r3 = r3 + r15
        L54d:
            return r3
    }

    public final int r(com.google.crypto.tink.shaded.protobuf.AbstractC4850a r13) {
            r12 = this;
            r0 = 1
            sun.misc.Unsafe r1 = com.google.crypto.tink.shaded.protobuf.T.f55394r
            r2 = 0
            r3 = r2
            r4 = r3
        L6:
            int[] r5 = r12.f55395a
            int r6 = r5.length
            if (r3 >= r6) goto L509
            int r6 = r12.S(r3)
            int r7 = R(r6)
            r8 = r5[r3]
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r9
            long r9 = (long) r6
            com.google.crypto.tink.shaded.protobuf.t r6 = com.google.crypto.tink.shaded.protobuf.EnumC4868t.DOUBLE_LIST_PACKED
            int r6 = r6.a()
            if (r7 < r6) goto L2e
            com.google.crypto.tink.shaded.protobuf.t r6 = com.google.crypto.tink.shaded.protobuf.EnumC4868t.SINT64_LIST_PACKED
            int r6 = r6.a()
            if (r7 > r6) goto L2e
            int r6 = r3 + 2
            r5 = r5[r6]
        L2e:
            r5 = 63
            r6 = 4
            r11 = 8
            switch(r7) {
                case 0: goto L4fb;
                case 1: goto L4f0;
                case 2: goto L4da;
                case 3: goto L4c4;
                case 4: goto L4ae;
                case 5: goto L4a2;
                case 6: goto L496;
                case 7: goto L48a;
                case 8: goto L466;
                case 9: goto L450;
                case 10: goto L43c;
                case 11: goto L42a;
                case 12: goto L414;
                case 13: goto L408;
                case 14: goto L3fc;
                case 15: goto L3e1;
                case 16: goto L3c6;
                case 17: goto L3ae;
                case 18: goto L3a4;
                case 19: goto L39a;
                case 20: goto L390;
                case 21: goto L386;
                case 22: goto L37c;
                case 23: goto L372;
                case 24: goto L368;
                case 25: goto L351;
                case 26: goto L347;
                case 27: goto L339;
                case 28: goto L32f;
                case 29: goto L325;
                case 30: goto L31b;
                case 31: goto L311;
                case 32: goto L307;
                case 33: goto L2fd;
                case 34: goto L2f3;
                case 35: goto L2dd;
                case 36: goto L2c7;
                case 37: goto L2b1;
                case 38: goto L29b;
                case 39: goto L285;
                case 40: goto L26f;
                case 41: goto L259;
                case 42: goto L241;
                case 43: goto L22b;
                case 44: goto L215;
                case 45: goto L1ff;
                case 46: goto L1e9;
                case 47: goto L1d3;
                case 48: goto L1bd;
                case 49: goto L197;
                case 50: goto L185;
                case 51: goto L179;
                case 52: goto L16d;
                case 53: goto L15a;
                case 54: goto L145;
                case 55: goto L131;
                case 56: goto L125;
                case 57: goto L119;
                case 58: goto L10d;
                case 59: goto Le7;
                case 60: goto Ld1;
                case 61: goto Lbd;
                case 62: goto Lae;
                case 63: goto L9b;
                case 64: goto L8f;
                case 65: goto L83;
                case 66: goto L6a;
                case 67: goto L51;
                case 68: goto L38;
                default: goto L36;
            }
        L36:
            goto L505
        L38:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            com.google.crypto.tink.shaded.protobuf.P r5 = (com.google.crypto.tink.shaded.protobuf.P) r5
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r12.o(r3)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.l1(r8, r5, r6)
        L4e:
            int r4 = r4 + r5
            goto L505
        L51:
            boolean r6 = r12.t(r8, r3, r13)
            if (r6 == 0) goto L505
            long r6 = D(r9, r13)
            int r8 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            long r9 = r6 << r0
            long r5 = r6 >> r5
            long r5 = r5 ^ r9
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r5)
        L68:
            int r5 = r5 + r8
            goto L4e
        L6a:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r5 = C(r9, r13)
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r7 = r5 << 1
            int r5 = r5 >> 31
            r5 = r5 ^ r7
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r5)
        L81:
            int r5 = r5 + r6
            goto L4e
        L83:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r11, r4)
            goto L505
        L8f:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r6, r4)
            goto L505
        L9b:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r5 = C(r9, r13)
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r5)
            goto L81
        Lae:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r5 = C(r9, r13)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.r1(r8, r5)
            goto L4e
        Lbd:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            com.google.crypto.tink.shaded.protobuf.h r5 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.h1(r8, r5)
            goto L4e
        Ld1:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r12.o(r3)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.l(r8, r5, r6)
            goto L4e
        Le7:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            boolean r6 = r5 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r6 == 0) goto L101
            com.google.crypto.tink.shaded.protobuf.h r5 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.h1(r8, r5)
        Lfd:
            int r5 = r5 + r4
            r4 = r5
            goto L505
        L101:
            java.lang.String r5 = (java.lang.String) r5
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.o1(r5)
        L10b:
            int r5 = r5 + r6
            goto Lfd
        L10d:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r0, r4)
            goto L505
        L119:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.j1(r8)
            goto L4e
        L125:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.k1(r8)
            goto L4e
        L131:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r5 = C(r9, r13)
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r5)
            goto L81
        L145:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            long r5 = D(r9, r13)
            int r7 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r5)
        L157:
            int r5 = r5 + r7
            goto L4e
        L15a:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            long r5 = D(r9, r13)
            int r7 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r5)
            goto L157
        L16d:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r6, r4)
            goto L505
        L179:
            boolean r5 = r12.t(r8, r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r11, r4)
            goto L505
        L185:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            java.lang.Object r6 = r12.n(r3)
            com.google.crypto.tink.shaded.protobuf.K r7 = r12.f55409p
            int r5 = r7.f(r5, r8, r6)
            goto L4e
        L197:
            java.util.List r5 = u(r13, r9)
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r12.o(r3)
            java.lang.Class<?> r7 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            int r7 = r5.size()
            if (r7 != 0) goto L1a9
            r10 = r2
            goto L1ba
        L1a9:
            r9 = r2
            r10 = r9
        L1ab:
            if (r9 >= r7) goto L1ba
            java.lang.Object r11 = r5.get(r9)
            com.google.crypto.tink.shaded.protobuf.P r11 = (com.google.crypto.tink.shaded.protobuf.P) r11
            int r11 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.l1(r8, r11, r6)
            int r10 = r10 + r11
            int r9 = r9 + r0
            goto L1ab
        L1ba:
            int r4 = r4 + r10
            goto L505
        L1bd:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.q(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L1d3:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.o(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L1e9:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.g(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L1ff:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.e(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L215:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.c(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L22b:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.t(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L241:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            java.lang.Class<?> r6 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            int r5 = r5.size()
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L259:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.e(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L26f:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.g(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L285:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.i(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L29b:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.v(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L2b1:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.k(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L2c7:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.e(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L2dd:
            java.lang.Object r5 = r1.getObject(r13, r9)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.g(r5)
            if (r5 <= 0) goto L505
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r4 = Hd.a.a(r5, r6, r5, r4)
            goto L505
        L2f3:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.p(r8, r5)
            goto L4e
        L2fd:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.n(r8, r5)
            goto L4e
        L307:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.f(r8, r5)
            goto L4e
        L311:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.d(r8, r5)
            goto L4e
        L31b:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.b(r8, r5)
            goto L4e
        L325:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.s(r8, r5)
            goto L4e
        L32f:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.a(r8, r5)
            goto L4e
        L339:
            java.util.List r5 = u(r13, r9)
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r12.o(r3)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.m(r8, r5, r6)
            goto L4e
        L347:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.r(r8, r5)
            goto L4e
        L351:
            java.util.List r5 = u(r13, r9)
            java.lang.Class<?> r6 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            int r5 = r5.size()
            if (r5 != 0) goto L35f
            r6 = r2
            goto L365
        L35f:
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r6 = r6 + r0
            int r6 = r6 * r5
        L365:
            int r4 = r4 + r6
            goto L505
        L368:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.d(r8, r5)
            goto L4e
        L372:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.f(r8, r5)
            goto L4e
        L37c:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.h(r8, r5)
            goto L4e
        L386:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.u(r8, r5)
            goto L4e
        L390:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.j(r8, r5)
            goto L4e
        L39a:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.d(r8, r5)
            goto L4e
        L3a4:
            java.util.List r5 = u(r13, r9)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.f(r8, r5)
            goto L4e
        L3ae:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            com.google.crypto.tink.shaded.protobuf.P r5 = (com.google.crypto.tink.shaded.protobuf.P) r5
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r12.o(r3)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.l1(r8, r5, r6)
            goto L4e
        L3c6:
            boolean r6 = r12.s(r3, r13)
            if (r6 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r6 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r6 = r6.h(r9, r13)
            int r8 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            long r9 = r6 << r0
            long r5 = r6 >> r5
            long r5 = r5 ^ r9
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r5)
            goto L68
        L3e1:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r9, r13)
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r7 = r5 << 1
            int r5 = r5 >> 31
            r5 = r5 ^ r7
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.t1(r5)
            goto L81
        L3fc:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r11, r4)
            goto L505
        L408:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r6, r4)
            goto L505
        L414:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r9, r13)
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r5)
            goto L81
        L42a:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r9, r13)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.r1(r8, r5)
            goto L4e
        L43c:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            com.google.crypto.tink.shaded.protobuf.h r5 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.h1(r8, r5)
            goto L4e
        L450:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r12.o(r3)
            int r5 = com.google.crypto.tink.shaded.protobuf.g0.l(r8, r5, r6)
            goto L4e
        L466:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r9, r13)
            boolean r6 = r5 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r6 == 0) goto L47e
            com.google.crypto.tink.shaded.protobuf.h r5 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r5
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.h1(r8, r5)
            goto Lfd
        L47e:
            java.lang.String r5 = (java.lang.String) r5
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.o1(r5)
            goto L10b
        L48a:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r0, r4)
            goto L505
        L496:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.j1(r8)
            goto L4e
        L4a2:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.k1(r8)
            goto L4e
        L4ae:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r9, r13)
            int r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.m1(r5)
            goto L81
        L4c4:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r5 = r5.h(r9, r13)
            int r7 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r5)
            goto L157
        L4da:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r5 = r5.h(r9, r13)
            int r7 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.q1(r8)
            int r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4860k.u1(r5)
            goto L157
        L4f0:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r6, r4)
            goto L505
        L4fb:
            boolean r5 = r12.s(r3, r13)
            if (r5 == 0) goto L505
            int r4 = A3.f.a(r8, r11, r4)
        L505:
            int r3 = r3 + 3
            goto L6
        L509:
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r12 = r12.f55407n
            com.google.crypto.tink.shaded.protobuf.m0 r13 = r12.g(r13)
            int r12 = r12.h(r13)
            int r12 = r12 + r4
            return r12
    }

    public final boolean s(int r6, java.lang.Object r7) {
            r5 = this;
            boolean r0 = r5.f55402h
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = 1
            if (r0 == 0) goto Lf7
            int r5 = r5.S(r6)
            r6 = r5 & r1
            long r0 = (long) r6
            int r5 = R(r5)
            r3 = 0
            switch(r5) {
                case 0: goto Lea;
                case 1: goto Lde;
                case 2: goto Ld3;
                case 3: goto Lc8;
                case 4: goto Lbf;
                case 5: goto Lb4;
                case 6: goto Lab;
                case 7: goto La4;
                case 8: goto L80;
                case 9: goto L76;
                case 10: goto L68;
                case 11: goto L5e;
                case 12: goto L54;
                case 13: goto L4a;
                case 14: goto L3e;
                case 15: goto L34;
                case 16: goto L28;
                case 17: goto L1e;
                default: goto L18;
            }
        L18:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        L1e:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r0, r7)
            if (r5 == 0) goto L10d
            goto L10c
        L28:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r5 = r5.h(r0, r7)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L10d
            goto L10c
        L34:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r0, r7)
            if (r5 == 0) goto L10d
            goto L10c
        L3e:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r5 = r5.h(r0, r7)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L10d
            goto L10c
        L4a:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r0, r7)
            if (r5 == 0) goto L10d
            goto L10c
        L54:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r0, r7)
            if (r5 == 0) goto L10d
            goto L10c
        L5e:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r0, r7)
            if (r5 == 0) goto L10d
            goto L10c
        L68:
            com.google.crypto.tink.shaded.protobuf.h$f r5 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            com.google.crypto.tink.shaded.protobuf.p0$e r6 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r6 = r6.i(r0, r7)
            boolean r5 = r5.equals(r6)
            r5 = r5 ^ r2
            return r5
        L76:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r0, r7)
            if (r5 == 0) goto L10d
            goto L10c
        L80:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r5 = r5.i(r0, r7)
            boolean r6 = r5 instanceof java.lang.String
            if (r6 == 0) goto L92
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r2
            return r5
        L92:
            boolean r6 = r5 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            if (r6 == 0) goto L9e
            com.google.crypto.tink.shaded.protobuf.h$f r6 = com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f55442b
            boolean r5 = r6.equals(r5)
            r5 = r5 ^ r2
            return r5
        L9e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        La4:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            boolean r5 = r5.c(r0, r7)
            return r5
        Lab:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r0, r7)
            if (r5 == 0) goto L10d
            goto L10c
        Lb4:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r5 = r5.h(r0, r7)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L10d
            goto L10c
        Lbf:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r0, r7)
            if (r5 == 0) goto L10d
            goto L10c
        Lc8:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r5 = r5.h(r0, r7)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L10d
            goto L10c
        Ld3:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            long r5 = r5.h(r0, r7)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L10d
            goto L10c
        Lde:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            float r5 = r5.f(r0, r7)
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 == 0) goto L10d
            goto L10c
        Lea:
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            double r5 = r5.e(r0, r7)
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L10d
            goto L10c
        Lf7:
            int r6 = r6 + 2
            int[] r5 = r5.f55395a
            r5 = r5[r6]
            int r6 = r5 >>> 20
            int r6 = r2 << r6
            r5 = r5 & r1
            long r0 = (long) r5
            com.google.crypto.tink.shaded.protobuf.p0$e r5 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r5.g(r0, r7)
            r5 = r5 & r6
            if (r5 == 0) goto L10d
        L10c:
            return r2
        L10d:
            r5 = 0
            return r5
    }

    public final boolean t(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f55395a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r2 = r2.g(r0, r5)
            if (r2 != r3) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.C4867s.b<ET>> void v(com.google.crypto.tink.shaded.protobuf.l0<UT, UB> r19, com.google.crypto.tink.shaded.protobuf.AbstractC4865p<ET> r20, T r21, com.google.crypto.tink.shaded.protobuf.e0 r22, com.google.crypto.tink.shaded.protobuf.C4864o r23) throws java.io.IOException {
            r18 = this;
            r1 = r18
            r8 = r19
            r0 = r20
            r2 = r21
            r4 = r22
            r5 = r23
            int[] r9 = r1.f55403i
            int r10 = r1.f55405k
            int r11 = r1.f55404j
            r12 = 0
            r13 = r12
        L14:
            int r3 = r4.A()     // Catch: java.lang.Throwable -> L6fa
            int r6 = r1.f55397c     // Catch: java.lang.Throwable -> L6fa
            if (r3 < r6) goto L29
            int r6 = r1.f55398d     // Catch: java.lang.Throwable -> L6fa
            if (r3 > r6) goto L29
            r6 = 0
            int r6 = r1.Q(r3, r6)     // Catch: java.lang.Throwable -> L6fa
            goto L2a
        L26:
            r7 = r1
            goto L6fd
        L29:
            r6 = -1
        L2a:
            if (r6 >= 0) goto L74
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 != r6) goto L42
        L31:
            if (r11 >= r10) goto L3b
            r0 = r9[r11]
            r1.l(r2, r0, r13, r8)
            int r11 = r11 + 1
            goto L31
        L3b:
            if (r13 == 0) goto L6f1
        L3d:
            r8.n(r2, r13)
            goto L6f1
        L42:
            boolean r6 = r1.f55400f     // Catch: java.lang.Throwable -> L6fa
            if (r6 != 0) goto L48
            r3 = r12
            goto L4e
        L48:
            com.google.crypto.tink.shaded.protobuf.P r6 = r1.f55399e     // Catch: java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.w$e r3 = r0.b(r5, r6, r3)     // Catch: java.lang.Throwable -> L6fa
        L4e:
            if (r3 != 0) goto L6d
            r8.getClass()     // Catch: java.lang.Throwable -> L6fa
            if (r13 != 0) goto L59
            com.google.crypto.tink.shaded.protobuf.m0 r13 = r8.f(r2)     // Catch: java.lang.Throwable -> L6fa
        L59:
            boolean r3 = r8.l(r13, r4)     // Catch: java.lang.Throwable -> L6fa
            if (r3 == 0) goto L60
            goto L14
        L60:
            if (r11 >= r10) goto L6a
            r0 = r9[r11]
            r1.l(r2, r0, r13, r8)
            int r11 = r11 + 1
            goto L60
        L6a:
            if (r13 == 0) goto L6f1
            goto L3d
        L6d:
            r20.d(r21)     // Catch: java.lang.Throwable -> L6fa
            r0.g(r3)     // Catch: java.lang.Throwable -> L6fa
            throw r12     // Catch: java.lang.Throwable -> L6fa
        L74:
            int r7 = r1.S(r6)     // Catch: java.lang.Throwable -> L6fa
            int r14 = R(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.F r15 = r1.f55406m
            switch(r14) {
                case 0: goto L6bb;
                case 1: goto L6a3;
                case 2: goto L68d;
                case 3: goto L676;
                case 4: goto L65f;
                case 5: goto L648;
                case 6: goto L631;
                case 7: goto L618;
                case 8: goto L609;
                case 9: goto L5c9;
                case 10: goto L5b2;
                case 11: goto L59b;
                case 12: goto L571;
                case 13: goto L55a;
                case 14: goto L543;
                case 15: goto L52c;
                case 16: goto L515;
                case 17: goto L4d2;
                case 18: goto L4bf;
                case 19: goto L4ac;
                case 20: goto L499;
                case 21: goto L486;
                case 22: goto L473;
                case 23: goto L460;
                case 24: goto L44d;
                case 25: goto L43a;
                case 26: goto L42f;
                case 27: goto L412;
                case 28: goto L403;
                case 29: goto L3f4;
                case 30: goto L3dc;
                case 31: goto L3cd;
                case 32: goto L3be;
                case 33: goto L3af;
                case 34: goto L3a0;
                case 35: goto L392;
                case 36: goto L384;
                case 37: goto L376;
                case 38: goto L368;
                case 39: goto L35a;
                case 40: goto L34c;
                case 41: goto L33e;
                case 42: goto L330;
                case 43: goto L31f;
                case 44: goto L2fb;
                case 45: goto L2ea;
                case 46: goto L2d9;
                case 47: goto L2c8;
                case 48: goto L2b7;
                case 49: goto L29a;
                case 50: goto L27e;
                case 51: goto L266;
                case 52: goto L24e;
                case 53: goto L236;
                case 54: goto L21e;
                case 55: goto L206;
                case 56: goto L1ee;
                case 57: goto L1d6;
                case 58: goto L1be;
                case 59: goto L1b2;
                case 60: goto L173;
                case 61: goto L160;
                case 62: goto L149;
                case 63: goto L102;
                case 64: goto Lef;
                case 65: goto Ldc;
                case 66: goto Lc9;
                case 67: goto Lb6;
                case 68: goto L9e;
                default: goto L81;
            }
        L81:
            if (r13 != 0) goto L8e
            com.google.crypto.tink.shaded.protobuf.m0 r13 = r8.m()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            goto L8e
        L88:
            r7 = r1
            r14 = r4
            r17 = r12
            goto L6d3
        L8e:
            boolean r3 = r8.l(r13, r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            if (r3 != 0) goto Lb0
        L94:
            if (r11 >= r10) goto L3d
            r0 = r9[r11]
            r1.l(r2, r0, r13, r8)
            int r11 = r11 + 1
            goto L94
        L9e:
            long r14 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.f0 r7 = r1.o(r6)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            java.lang.Object r7 = r4.J(r7, r5)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.p0.o(r14, r2, r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            r1.P(r3, r6, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
        Lb0:
            r7 = r1
            r14 = r4
            r17 = r12
            goto L6f2
        Lb6:
            long r14 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            long r16 = r4.y()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            java.lang.Long r7 = java.lang.Long.valueOf(r16)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.p0.o(r14, r2, r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            r1.P(r3, r6, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            goto Lb0
        Lc9:
            long r14 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            int r7 = r4.l()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.p0.o(r14, r2, r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            r1.P(r3, r6, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            goto Lb0
        Ldc:
            long r14 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            long r16 = r4.e()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            java.lang.Long r7 = java.lang.Long.valueOf(r16)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.p0.o(r14, r2, r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            r1.P(r3, r6, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            goto Lb0
        Lef:
            long r14 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            int r7 = r4.E()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.p0.o(r14, r2, r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            r1.P(r3, r6, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            goto Lb0
        L102:
            int r14 = r4.k()     // Catch: java.lang.Throwable -> L13c com.google.crypto.tink.shaded.protobuf.C4874z.a -> L141
            com.google.crypto.tink.shaded.protobuf.y$c r15 = r1.m(r6)     // Catch: java.lang.Throwable -> L13c com.google.crypto.tink.shaded.protobuf.C4874z.a -> L141
            if (r15 == 0) goto L112
            boolean r15 = r15.a()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            if (r15 == 0) goto L117
        L112:
            r17 = r12
            r16 = r13
            goto L11c
        L117:
            java.lang.Object r13 = com.google.crypto.tink.shaded.protobuf.g0.A(r3, r14, r13, r8)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L88 java.lang.Throwable -> L6fa
            goto Lb0
        L11c:
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Integer r7 = java.lang.Integer.valueOf(r14)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
        L12a:
            r7 = r1
            r14 = r4
            r13 = r16
            goto L6f2
        L130:
            r0 = move-exception
        L131:
            r7 = r1
            r13 = r16
            goto L6fd
        L136:
            r7 = r1
            r14 = r4
        L138:
            r13 = r16
            goto L6d3
        L13c:
            r0 = move-exception
            r16 = r13
            goto L26
        L141:
            r17 = r12
            r16 = r13
        L145:
            r7 = r1
            r14 = r4
            goto L6d3
        L149:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            int r7 = r4.g()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L160:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.h r7 = r4.o()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L173:
            r17 = r12
            r16 = r13
            boolean r12 = r1.t(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            if (r12 == 0) goto L19b
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0$e r14 = com.google.crypto.tink.shaded.protobuf.p0.f55511d     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Object r12 = r14.i(r12, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.f0 r13 = r1.o(r6)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Object r13 = r4.L(r13, r5)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.w r12 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r12, r13)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            long r13 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r13, r2, r12)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L1ad
        L19b:
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.f0 r7 = r1.o(r6)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Object r7 = r4.L(r7, r5)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.O(r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
        L1ad:
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L1b2:
            r17 = r12
            r16 = r13
            r1.L(r2, r7, r4)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L1be:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            boolean r7 = r4.d()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L1d6:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            int r7 = r4.u()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L1ee:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            long r14 = r4.a()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Long r7 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L206:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            int r7 = r4.p()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L21e:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            long r14 = r4.s()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Long r7 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L236:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            long r14 = r4.H()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Long r7 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L24e:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            float r7 = r4.readFloat()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Float r7 = java.lang.Float.valueOf(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L266:
            r17 = r12
            r16 = r13
            long r12 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            double r14 = r4.readDouble()     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.lang.Double r7 = java.lang.Double.valueOf(r14)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            com.google.crypto.tink.shaded.protobuf.p0.o(r12, r2, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r1.P(r3, r6, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L27e:
            r17 = r12
            r16 = r13
            java.lang.Object r4 = r1.n(r6)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L291 java.lang.Throwable -> L298
            r3 = r6
            r6 = r22
            r1.w(r2, r3, r4, r5, r6)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L291 java.lang.Throwable -> L298
            throw r17     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L291 java.lang.Throwable -> L298
        L28d:
            r2 = r21
            goto L131
        L291:
            r2 = r21
            r14 = r22
            r7 = r1
            goto L138
        L298:
            r0 = move-exception
            goto L28d
        L29a:
            r17 = r12
            r16 = r13
            r12 = r6
            long r3 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L291 java.lang.Throwable -> L298
            com.google.crypto.tink.shaded.protobuf.f0 r6 = r1.o(r12)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L291 java.lang.Throwable -> L298
            r2 = r21
            r5 = r22
            r7 = r23
            r1.J(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L2b3
            r4 = r5
            goto L12a
        L2b3:
            r7 = r1
            r14 = r5
            goto L138
        L2b7:
            r17 = r12
            r16 = r13
            long r5 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.util.List r3 = r15.c(r5, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r4.c(r3)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L2c8:
            r17 = r12
            r16 = r13
            long r5 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.util.List r3 = r15.c(r5, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r4.r(r3)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L2d9:
            r17 = r12
            r16 = r13
            long r5 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.util.List r3 = r15.c(r5, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r4.v(r3)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L2ea:
            r17 = r12
            r16 = r13
            long r5 = B(r7)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            java.util.List r3 = r15.c(r5, r2)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            r4.b(r3)     // Catch: java.lang.Throwable -> L130 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L136
            goto L12a
        L2fb:
            r17 = r12
            r16 = r13
            r12 = r6
            long r5 = B(r7)     // Catch: java.lang.Throwable -> L316 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L31b
            java.util.List r5 = r15.c(r5, r2)     // Catch: java.lang.Throwable -> L316 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L31b
            r4.j(r5)     // Catch: java.lang.Throwable -> L316 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L31b
            com.google.crypto.tink.shaded.protobuf.y$c r6 = r1.m(r12)     // Catch: java.lang.Throwable -> L316 com.google.crypto.tink.shaded.protobuf.C4874z.a -> L31b
            r13 = r16
            java.lang.Object r13 = com.google.crypto.tink.shaded.protobuf.g0.w(r3, r5, r6, r13, r8)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L316:
            r0 = move-exception
            r13 = r16
            goto L26
        L31b:
            r13 = r16
            goto L145
        L31f:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.t(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
        L32c:
            r7 = r1
            r14 = r4
            goto L6f2
        L330:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.m(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L33e:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.x(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L34c:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.q(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L35a:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.w(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L368:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.f(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L376:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.i(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L384:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.C(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L392:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.G(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L3a0:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.c(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L3af:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.r(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L3be:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.v(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L3cd:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.b(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L3dc:
            r17 = r12
            r12 = r6
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r5 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.j(r5)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            com.google.crypto.tink.shaded.protobuf.y$c r6 = r1.m(r12)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.lang.Object r13 = com.google.crypto.tink.shaded.protobuf.g0.w(r3, r5, r6, r13, r8)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L3f4:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.t(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L403:
            r17 = r12
            long r5 = B(r7)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            java.util.List r3 = r15.c(r5, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            r4.F(r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L145 java.lang.Throwable -> L6fa
            goto L32c
        L412:
            r17 = r12
            r12 = r6
            com.google.crypto.tink.shaded.protobuf.f0 r5 = r1.o(r12)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L429 java.lang.Throwable -> L6fa
            r6 = r23
            r3 = r7
            r1.K(r2, r3, r4, r5, r6)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z.a -> L424 java.lang.Throwable -> L6fa
            r7 = r1
            r14 = r4
            r1 = r6
            goto L6f2
        L424:
            r7 = r1
            r14 = r4
            r1 = r6
            goto L6d3
        L429:
            r7 = r1
            r14 = r4
            r1 = r23
            goto L6d3
        L42f:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r7.M(r2, r4, r14)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L43a:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.util.List r3 = r15.c(r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r14.m(r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L44d:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.util.List r3 = r15.c(r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r14.x(r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L460:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.util.List r3 = r15.c(r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r14.q(r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L473:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.util.List r3 = r15.c(r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r14.w(r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L486:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.util.List r3 = r15.c(r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r14.f(r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L499:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.util.List r3 = r15.c(r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r14.i(r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L4ac:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.util.List r3 = r15.c(r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r14.C(r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L4bf:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.util.List r3 = r15.c(r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r14.G(r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L4d2:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            boolean r3 = r7.s(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            if (r3 == 0) goto L501
            long r5 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0$e r3 = com.google.crypto.tink.shaded.protobuf.p0.f55511d     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.lang.Object r3 = r3.i(r5, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.f0 r5 = r7.o(r12)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.lang.Object r5 = r14.J(r5, r1)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.w r3 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            long r4 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.o(r4, r2, r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L4fe:
            r0 = move-exception
            goto L6fd
        L501:
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.f0 r5 = r7.o(r12)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.lang.Object r5 = r14.J(r5, r1)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.o(r3, r2, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L515:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            long r5 = r14.y()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.n(r2, r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L52c:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            int r5 = r14.l()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.m(r5, r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L543:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            long r5 = r14.e()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.n(r2, r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L55a:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            int r5 = r14.E()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.m(r5, r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L571:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            int r5 = r14.k()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.y$c r6 = r7.m(r12)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            if (r6 == 0) goto L58f
            boolean r6 = r6.a()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            if (r6 == 0) goto L589
            goto L58f
        L589:
            java.lang.Object r13 = com.google.crypto.tink.shaded.protobuf.g0.A(r3, r5, r13, r8)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L58f:
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.m(r5, r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L59b:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            int r5 = r14.g()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.m(r5, r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L5b2:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.h r5 = r14.o()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.o(r3, r2, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L5c9:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            boolean r3 = r7.s(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            if (r3 == 0) goto L5f5
            long r5 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0$e r3 = com.google.crypto.tink.shaded.protobuf.p0.f55511d     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.lang.Object r3 = r3.i(r5, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.f0 r5 = r7.o(r12)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.lang.Object r5 = r14.L(r5, r1)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.w r3 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            long r4 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.o(r4, r2, r3)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L5f5:
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.f0 r5 = r7.o(r12)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            java.lang.Object r5 = r14.L(r5, r1)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.o(r3, r2, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L609:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            r7.L(r2, r4, r14)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L618:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            boolean r5 = r14.d()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0$e r6 = com.google.crypto.tink.shaded.protobuf.p0.f55511d     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r6.k(r5, r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L631:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            int r5 = r14.u()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.m(r5, r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L648:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            long r5 = r14.a()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.n(r2, r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L65f:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            int r5 = r14.p()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.m(r5, r3, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L676:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            long r5 = r14.s()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.n(r2, r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L68d:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            long r5 = r14.H()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0.n(r2, r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L6a3:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            float r5 = r14.readFloat()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0$e r6 = com.google.crypto.tink.shaded.protobuf.p0.f55511d     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r6.n(r2, r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L6bb:
            r14 = r4
            r4 = r7
            r17 = r12
            r7 = r1
            r1 = r5
            r12 = r6
            long r3 = B(r4)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            double r5 = r14.readDouble()     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r1.m(r2, r3, r5)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            r7.O(r12, r2)     // Catch: java.lang.Throwable -> L4fe com.google.crypto.tink.shaded.protobuf.C4874z.a -> L6d3
            goto L6f2
        L6d3:
            r8.getClass()     // Catch: java.lang.Throwable -> L4fe
            if (r13 != 0) goto L6dd
            com.google.crypto.tink.shaded.protobuf.m0 r1 = r8.f(r2)     // Catch: java.lang.Throwable -> L4fe
            r13 = r1
        L6dd:
            boolean r1 = r8.l(r13, r14)     // Catch: java.lang.Throwable -> L4fe
            if (r1 != 0) goto L6f2
        L6e3:
            if (r11 >= r10) goto L6ed
            r0 = r9[r11]
            r7.l(r2, r0, r13, r8)
            int r11 = r11 + 1
            goto L6e3
        L6ed:
            if (r13 == 0) goto L6f1
            goto L3d
        L6f1:
            return
        L6f2:
            r5 = r23
            r1 = r7
            r4 = r14
            r12 = r17
            goto L14
        L6fa:
            r0 = move-exception
            goto L26
        L6fd:
            if (r11 >= r10) goto L707
            r1 = r9[r11]
            r7.l(r2, r1, r13, r8)
            int r11 = r11 + 1
            goto L6fd
        L707:
            if (r13 == 0) goto L70c
            r8.n(r2, r13)
        L70c:
            throw r0
    }

    public final <K, V> void w(java.lang.Object r3, int r4, java.lang.Object r5, com.google.crypto.tink.shaded.protobuf.C4864o r6, com.google.crypto.tink.shaded.protobuf.e0 r7) throws java.io.IOException {
            r2 = this;
            int r4 = r2.S(r4)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r6
            long r0 = (long) r4
            com.google.crypto.tink.shaded.protobuf.p0$e r4 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r4.i(r0, r3)
            com.google.crypto.tink.shaded.protobuf.K r2 = r2.f55409p
            if (r4 == 0) goto L25
            boolean r6 = r2.g(r4)
            if (r6 == 0) goto L2c
            com.google.crypto.tink.shaded.protobuf.J r6 = r2.h()
            r2.a(r6, r4)
            com.google.crypto.tink.shaded.protobuf.p0.o(r0, r3, r6)
            r4 = r6
            goto L2c
        L25:
            com.google.crypto.tink.shaded.protobuf.J r4 = r2.h()
            com.google.crypto.tink.shaded.protobuf.p0.o(r0, r3, r4)
        L2c:
            r2.c(r4)
            r2.b(r5)
            r7.h()
            r2 = 0
            throw r2
    }

    public final void x(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r5, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r6, int r7) {
            r4 = this;
            int r0 = r4.S(r7)
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r1
            long r0 = (long) r0
            boolean r2 = r4.s(r7, r6)
            if (r2 != 0) goto L10
            goto L31
        L10:
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r3 = r2.i(r0, r5)
            java.lang.Object r6 = r2.i(r0, r6)
            if (r3 == 0) goto L29
            if (r6 == 0) goto L29
            com.google.crypto.tink.shaded.protobuf.w r6 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r3, r6)
            com.google.crypto.tink.shaded.protobuf.p0.o(r0, r5, r6)
            r4.O(r7, r5)
            return
        L29:
            if (r6 == 0) goto L31
            com.google.crypto.tink.shaded.protobuf.p0.o(r0, r5, r6)
            r4.O(r7, r5)
        L31:
            return
    }

    public final void y(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r6, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r7, int r8) {
            r5 = this;
            int r0 = r5.S(r8)
            int[] r1 = r5.f55395a
            r1 = r1[r8]
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r2
            long r2 = (long) r0
            boolean r0 = r5.t(r1, r8, r7)
            if (r0 != 0) goto L14
            goto L35
        L14:
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            java.lang.Object r4 = r0.i(r2, r6)
            java.lang.Object r7 = r0.i(r2, r7)
            if (r4 == 0) goto L2d
            if (r7 == 0) goto L2d
            com.google.crypto.tink.shaded.protobuf.w r7 = com.google.crypto.tink.shaded.protobuf.C4873y.c(r4, r7)
            com.google.crypto.tink.shaded.protobuf.p0.o(r2, r6, r7)
            r5.P(r1, r8, r6)
            return
        L2d:
            if (r7 == 0) goto L35
            com.google.crypto.tink.shaded.protobuf.p0.o(r2, r6, r7)
            r5.P(r1, r8, r6)
        L35:
            return
    }
}
