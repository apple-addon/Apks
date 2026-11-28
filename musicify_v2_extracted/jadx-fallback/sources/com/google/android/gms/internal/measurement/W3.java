package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W3<T> implements com.google.android.gms.internal.measurement.InterfaceC4599f4<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f53635k = null;
    public static final sun.misc.Unsafe l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f53636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f53637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.T3 f53640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f53642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f53643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f53644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4633k3 f53645j;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            com.google.android.gms.internal.measurement.W3.f53635k = r0
            sun.misc.Unsafe r0 = com.google.android.gms.internal.measurement.C4676q4.e()
            com.google.android.gms.internal.measurement.W3.l = r0
            return
    }

    public W3(int[] r1, java.lang.Object[] r2, int r3, int r4, com.google.android.gms.internal.measurement.T3 r5, int[] r6, int r7, int r8, com.google.android.gms.internal.measurement.C4633k3 r9) {
            r0 = this;
            r0.<init>()
            r0.f53636a = r1
            r0.f53637b = r2
            r0.f53638c = r3
            r0.f53639d = r4
            boolean r1 = r5 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3
            if (r9 == 0) goto L15
            boolean r1 = r5 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3.d
            if (r1 == 0) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            r0.f53641f = r1
            r0.f53642g = r6
            r0.f53643h = r7
            r0.f53644i = r8
            r0.f53645j = r9
            r0.f53640e = r5
            return
    }

    public static long B(long r0, java.lang.Object r2) {
            java.lang.Object r0 = com.google.android.gms.internal.measurement.C4676q4.j(r0, r2)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            return r0
    }

    public static boolean F(java.lang.Object r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            boolean r0 = r1 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3
            if (r0 == 0) goto Lf
            com.google.android.gms.internal.measurement.t3 r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r1
            boolean r1 = r1.s()
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public static com.google.android.gms.internal.measurement.W3 l(com.google.android.gms.internal.measurement.S3 r31, com.google.android.gms.internal.measurement.C4633k3 r32) {
            r0 = r31
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4592e4
            if (r1 == 0) goto L40d
            com.google.android.gms.internal.measurement.e4 r0 = (com.google.android.gms.internal.measurement.C4592e4) r0
            java.lang.String r1 = r0.f53729b
            int r2 = r1.length()
            r3 = 0
            char r4 = r1.charAt(r3)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r6) goto L23
            r4 = 1
        L19:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L24
            r4 = r7
            goto L19
        L23:
            r7 = 1
        L24:
            int r4 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L43
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L30:
            int r10 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L40
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r9
            r7 = r7 | r4
            int r9 = r9 + 13
            r4 = r10
            goto L30
        L40:
            int r4 = r4 << r9
            r7 = r7 | r4
            r4 = r10
        L43:
            if (r7 != 0) goto L53
            int[] r7 = com.google.android.gms.internal.measurement.W3.f53635k
            r9 = r3
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r16 = r13
            r15 = r7
            r7 = r16
            goto L166
        L53:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L72
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L5f:
            int r10 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L6f
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r4 = r4 | r7
            int r9 = r9 + 13
            r7 = r10
            goto L5f
        L6f:
            int r7 = r7 << r9
            r4 = r4 | r7
            r7 = r10
        L72:
            int r9 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L91
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L7e:
            int r11 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L8e
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r7 = r7 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L7e
        L8e:
            int r9 = r9 << r10
            r7 = r7 | r9
            r9 = r11
        L91:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto Lb0
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L9d:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto Lad
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L9d
        Lad:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        Lb0:
            int r11 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto Lcf
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        Lbc:
            int r13 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto Lcc
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto Lbc
        Lcc:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        Lcf:
            int r12 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto Lee
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        Ldb:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto Leb
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto Ldb
        Leb:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        Lee:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L10d
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        Lfa:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L10a
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto Lfa
        L10a:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L10d:
            int r14 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L12e
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L119:
            int r16 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L12a
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L119
        L12a:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L12e:
            int r15 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L151
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L13a:
            int r17 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r6) goto L14c
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L13a
        L14c:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L151:
            int r16 = r14 + r12
            int r13 = r16 + r13
            int[] r13 = new int[r13]
            int r16 = r4 << 1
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
        L166:
            sun.misc.Unsafe r14 = com.google.android.gms.internal.measurement.W3.l
            com.google.android.gms.internal.measurement.T3 r3 = r0.f53728a
            java.lang.Class r3 = r3.getClass()
            r17 = 1
            int r5 = r11 * 3
            int[] r5 = new int[r5]
            int r11 = r11 << 1
            java.lang.Object[] r11 = new java.lang.Object[r11]
            int r9 = r16 + r9
            r21 = r9
            r20 = r16
            r18 = 0
            r19 = 0
        L182:
            if (r4 >= r2) goto L3fc
            int r22 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L1aa
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r8 = r22
            r22 = 13
        L192:
            int r23 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r6) goto L1a4
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r22
            r4 = r4 | r8
            int r22 = r22 + 13
            r8 = r23
            goto L192
        L1a4:
            int r8 = r8 << r22
            r4 = r4 | r8
            r8 = r23
            goto L1ac
        L1aa:
            r8 = r22
        L1ac:
            int r22 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r6) goto L1d9
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r6 = r22
            r22 = 13
        L1ba:
            int r24 = r6 + 1
            char r6 = r1.charAt(r6)
            r25 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r2) goto L1d3
            r2 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r22
            r8 = r8 | r2
            int r22 = r22 + 13
            r6 = r24
            r2 = r25
            goto L1ba
        L1d3:
            int r2 = r6 << r22
            r8 = r8 | r2
            r2 = r24
            goto L1dd
        L1d9:
            r25 = r2
            r2 = r22
        L1dd:
            r6 = r8 & 255(0xff, float:3.57E-43)
            r22 = r4
            r4 = r8 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L1eb
            int r4 = r19 + 1
            r15[r19] = r18
            r19 = r4
        L1eb:
            java.lang.Object[] r4 = r0.f53730c
            r24 = r4
            r4 = 51
            if (r6 < r4) goto L2a8
            int r4 = r2 + 1
            char r2 = r1.charAt(r2)
            r26 = r4
            r4 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r4) goto L225
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            r4 = r26
            r26 = 13
        L206:
            int r29 = r4 + 1
            char r4 = r1.charAt(r4)
            r30 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r2) goto L21e
            r2 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r26
            r2 = r30 | r2
            int r26 = r26 + 13
            r4 = r29
            goto L206
        L21e:
            int r2 = r4 << r26
            r2 = r30 | r2
            r4 = r29
            goto L227
        L225:
            r4 = r26
        L227:
            r26 = r2
            int r2 = r6 + (-51)
            r29 = r4
            r4 = 9
            if (r2 == r4) goto L258
            r4 = 17
            if (r2 != r4) goto L236
            goto L258
        L236:
            r4 = 12
            if (r2 != r4) goto L265
            com.google.android.gms.internal.measurement.a4 r2 = r0.b()
            com.google.android.gms.internal.measurement.a4 r4 = com.google.android.gms.internal.measurement.EnumC4564a4.zza
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L24a
            r2 = r8 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L265
        L24a:
            int r2 = r18 / 3
            int r2 = r2 << 1
            int r2 = r2 + 1
            int r4 = r10 + 1
            r10 = r24[r10]
            r11[r2] = r10
        L256:
            r10 = r4
            goto L265
        L258:
            int r2 = r18 / 3
            int r2 = r2 << 1
            int r2 = r2 + 1
            int r4 = r10 + 1
            r10 = r24[r10]
            r11[r2] = r10
            goto L256
        L265:
            int r2 = r26 << 1
            r4 = r24[r2]
            r26 = r2
            boolean r2 = r4 instanceof java.lang.reflect.Field
            if (r2 == 0) goto L274
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4
        L271:
            r30 = r5
            goto L27d
        L274:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.reflect.Field r4 = o(r3, r4)
            r24[r26] = r4
            goto L271
        L27d:
            long r4 = r14.objectFieldOffset(r4)
            int r2 = (int) r4
            int r4 = r26 + 1
            r5 = r24[r4]
            r26 = r2
            boolean r2 = r5 instanceof java.lang.reflect.Field
            if (r2 == 0) goto L28f
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            goto L297
        L28f:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.reflect.Field r5 = o(r3, r5)
            r24[r4] = r5
        L297:
            long r4 = r14.objectFieldOffset(r5)
            int r2 = (int) r4
            r28 = r1
            r4 = r2
            r27 = r7
            r2 = r26
            r5 = r29
            r1 = 0
            goto L3bc
        L2a8:
            r30 = r5
            int r4 = r10 + 1
            r5 = r24[r10]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.reflect.Field r5 = o(r3, r5)
            r26 = r4
            r4 = 9
            if (r6 == r4) goto L2be
            r4 = 17
            if (r6 != r4) goto L2c2
        L2be:
            r27 = r7
            goto L335
        L2c2:
            r4 = 27
            if (r6 == r4) goto L2ca
            r4 = 49
            if (r6 != r4) goto L2cd
        L2ca:
            r27 = r7
            goto L328
        L2cd:
            r4 = 12
            if (r6 == r4) goto L30c
            r4 = 30
            if (r6 == r4) goto L30c
            r4 = 44
            if (r6 != r4) goto L2da
            goto L30c
        L2da:
            r4 = 50
            if (r6 != r4) goto L309
            int r4 = r20 + 1
            r15[r20] = r18
            int r20 = r18 / 3
            int r20 = r20 << 1
            int r27 = r10 + 2
            r26 = r24[r26]
            r11[r20] = r26
            r28 = r4
            r4 = r8 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L300
            int r20 = r20 + 1
            int r4 = r10 + 3
            r10 = r24[r27]
            r11[r20] = r10
            r27 = r7
            r20 = r28
            r7 = r4
            goto L343
        L300:
            r20 = r27
            r27 = r7
            r7 = r20
            r20 = r28
            goto L343
        L309:
            r27 = r7
            goto L341
        L30c:
            com.google.android.gms.internal.measurement.a4 r4 = r0.b()
            r27 = r7
            com.google.android.gms.internal.measurement.a4 r7 = com.google.android.gms.internal.measurement.EnumC4564a4.zza
            if (r4 == r7) goto L31a
            r4 = r8 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L341
        L31a:
            int r4 = r18 / 3
            int r4 = r4 << 1
            int r4 = r4 + 1
            int r10 = r10 + 2
            r7 = r24[r26]
            r11[r4] = r7
        L326:
            r7 = r10
            goto L343
        L328:
            int r4 = r18 / 3
            int r4 = r4 << 1
            int r4 = r4 + 1
            int r10 = r10 + 2
            r7 = r24[r26]
            r11[r4] = r7
            goto L326
        L335:
            int r4 = r18 / 3
            int r4 = r4 << 1
            int r4 = r4 + 1
            java.lang.Class r7 = r5.getType()
            r11[r4] = r7
        L341:
            r7 = r26
        L343:
            long r4 = r14.objectFieldOffset(r5)
            int r4 = (int) r4
            r5 = r8 & 4096(0x1000, float:5.74E-42)
            if (r5 == 0) goto L39a
            r5 = 17
            if (r6 > r5) goto L39a
            int r5 = r2 + 1
            char r2 = r1.charAt(r2)
            r10 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r10) goto L376
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            r23 = 13
        L35f:
            int r26 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r10) goto L371
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r5 = r5 << r23
            r2 = r2 | r5
            int r23 = r23 + 13
            r5 = r26
            goto L35f
        L371:
            int r5 = r5 << r23
            r2 = r2 | r5
            r5 = r26
        L376:
            int r23 = r27 << 1
            int r26 = r2 / 32
            int r26 = r26 + r23
            r10 = r24[r26]
            r28 = r1
            boolean r1 = r10 instanceof java.lang.reflect.Field
            if (r1 == 0) goto L389
            java.lang.reflect.Field r10 = (java.lang.reflect.Field) r10
        L386:
            r24 = r2
            goto L392
        L389:
            java.lang.String r10 = (java.lang.String) r10
            java.lang.reflect.Field r10 = o(r3, r10)
            r24[r26] = r10
            goto L386
        L392:
            long r1 = r14.objectFieldOffset(r10)
            int r1 = (int) r1
            int r2 = r24 % 32
            goto L3a1
        L39a:
            r28 = r1
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r2
            r2 = 0
        L3a1:
            r10 = 18
            if (r6 < r10) goto L3b7
            r10 = 49
            if (r6 > r10) goto L3b7
            int r10 = r21 + 1
            r15[r21] = r4
            r21 = r4
            r4 = r1
            r1 = r2
            r2 = r21
            r21 = r10
        L3b5:
            r10 = r7
            goto L3bc
        L3b7:
            r10 = r4
            r4 = r1
            r1 = r2
            r2 = r10
            goto L3b5
        L3bc:
            int r7 = r18 + 1
            r30[r18] = r22
            int r22 = r18 + 2
            r24 = r1
            r1 = r8 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L3cb
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L3cc
        L3cb:
            r1 = 0
        L3cc:
            r26 = r1
            r1 = r8 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L3d5
            r1 = 268435456(0x10000000, float:2.524355E-29)
            goto L3d6
        L3d5:
            r1 = 0
        L3d6:
            r1 = r26 | r1
            r8 = r8 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L3df
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L3e0
        L3df:
            r8 = 0
        L3e0:
            r1 = r1 | r8
            int r6 = r6 << 20
            r1 = r1 | r6
            r1 = r1 | r2
            r30[r7] = r1
            int r18 = r18 + 3
            int r1 = r24 << 20
            r1 = r1 | r4
            r30[r22] = r1
            r4 = r5
            r2 = r25
            r7 = r27
            r1 = r28
            r5 = r30
            r6 = 55296(0xd800, float:7.7486E-41)
            goto L182
        L3fc:
            r30 = r5
            com.google.android.gms.internal.measurement.W3 r1 = new com.google.android.gms.internal.measurement.W3
            com.google.android.gms.internal.measurement.T3 r14 = r0.f53728a
            r18 = r32
            r17 = r9
            r10 = r30
            r9 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r9
        L40d:
            com.google.android.gms.internal.measurement.m4 r0 = (com.google.android.gms.internal.measurement.C4648m4) r0
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
    }

    public static java.lang.reflect.Field o(java.lang.Class<?> r5, java.lang.String r6) {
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
            java.lang.String r5 = r5.getName()
            java.lang.String r0 = java.util.Arrays.toString(r0)
            java.lang.String r2 = "Field "
            java.lang.String r3 = " for "
            java.lang.String r4 = " not found. Known fields are "
            java.lang.StringBuilder r5 = A6.m.b(r2, r6, r3, r5, r4)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            throw r1
    }

    public static int w(long r0, java.lang.Object r2) {
            java.lang.Object r0 = com.google.android.gms.internal.measurement.C4676q4.j(r0, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            return r0
    }

    public static com.google.android.gms.internal.measurement.C4662o4 x(java.lang.Object r2) {
            com.google.android.gms.internal.measurement.t3 r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r2
            com.google.android.gms.internal.measurement.o4 r0 = r2.zzb
            com.google.android.gms.internal.measurement.o4 r1 = com.google.android.gms.internal.measurement.C4662o4.f53832f
            if (r0 != r1) goto Lf
            com.google.android.gms.internal.measurement.o4 r0 = new com.google.android.gms.internal.measurement.o4
            r0.<init>()
            r2.zzb = r0
        Lf:
            return r0
    }

    public final boolean A(com.google.android.gms.internal.measurement.AbstractC4695t3 r1, com.google.android.gms.internal.measurement.AbstractC4695t3 r2, int r3) {
            r0 = this;
            boolean r1 = r0.z(r3, r1)
            boolean r0 = r0.z(r3, r2)
            if (r1 != r0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final com.google.android.gms.internal.measurement.InterfaceC4723x3 C(int r1) {
            r0 = this;
            int r1 = r1 / 3
            int r1 = r1 << 1
            int r1 = r1 + 1
            java.lang.Object[] r0 = r0.f53637b
            r0 = r0[r1]
            com.google.android.gms.internal.measurement.x3 r0 = (com.google.android.gms.internal.measurement.InterfaceC4723x3) r0
            return r0
    }

    public final com.google.android.gms.internal.measurement.InterfaceC4599f4 D(int r3) {
            r2 = this;
            int r3 = r3 / 3
            int r3 = r3 << 1
            java.lang.Object[] r2 = r2.f53637b
            r0 = r2[r3]
            com.google.android.gms.internal.measurement.f4 r0 = (com.google.android.gms.internal.measurement.InterfaceC4599f4) r0
            if (r0 == 0) goto Ld
            return r0
        Ld:
            com.google.android.gms.internal.measurement.d4 r0 = com.google.android.gms.internal.measurement.C4585d4.f53712c
            int r1 = r3 + 1
            r1 = r2[r1]
            java.lang.Class r1 = (java.lang.Class) r1
            com.google.android.gms.internal.measurement.f4 r0 = r0.a(r1)
            r2[r3] = r0
            return r0
    }

    public final java.lang.Object E(int r1) {
            r0 = this;
            int r1 = r1 / 3
            int r1 = r1 << 1
            java.lang.Object[] r0 = r0.f53637b
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final com.google.android.gms.internal.measurement.AbstractC4695t3 a() {
            r1 = this;
            com.google.android.gms.internal.measurement.T3 r1 = r1.f53640e
            com.google.android.gms.internal.measurement.t3 r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r1
            r0 = 4
            java.lang.Object r1 = r1.l(r0)
            com.google.android.gms.internal.measurement.t3 r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r1
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final boolean b(T r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = 0
            r2 = r6
            r3 = r7
            r8 = r3
        Lb:
            int r4 = r0.f53643h
            r5 = 1
            if (r8 >= r4) goto Le2
            int[] r4 = r0.f53642g
            r4 = r4[r8]
            int[] r9 = r0.f53636a
            r10 = r9[r4]
            int r11 = r0.v(r4)
            int r12 = r4 + 2
            r9 = r9[r12]
            r12 = r9 & r6
            int r9 = r9 >>> 20
            int r5 = r5 << r9
            if (r12 == r2) goto L34
            if (r12 == r6) goto L30
            sun.misc.Unsafe r2 = com.google.android.gms.internal.measurement.W3.l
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
            goto Ldb
        L45:
            r9 = 267386880(0xff00000, float:2.3665827E-29)
            r9 = r9 & r11
            int r9 = r9 >>> 20
            r12 = 9
            if (r9 == r12) goto Lc4
            r12 = 17
            if (r9 == r12) goto Lc4
            r5 = 27
            if (r9 == r5) goto L9c
            r5 = 60
            if (r9 == r5) goto L84
            r5 = 68
            if (r9 == r5) goto L84
            r5 = 49
            if (r9 == r5) goto L9c
            r5 = 50
            if (r9 == r5) goto L68
            goto Ldc
        L68:
            r5 = r11 & r6
            long r9 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r9, r1)
            com.google.android.gms.internal.measurement.Q3 r5 = (com.google.android.gms.internal.measurement.Q3) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L78
            goto Ldc
        L78:
            java.lang.Object r0 = r0.E(r2)
            com.google.android.gms.internal.measurement.P3 r0 = (com.google.android.gms.internal.measurement.P3) r0
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L84:
            boolean r5 = r0.y(r10, r2, r1)
            if (r5 == 0) goto Ldc
            com.google.android.gms.internal.measurement.f4 r2 = r0.D(r2)
            r5 = r11 & r6
            long r9 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r9, r1)
            boolean r2 = r2.b(r5)
            if (r2 != 0) goto Ldc
            goto Ldb
        L9c:
            r5 = r11 & r6
            long r9 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r9, r1)
            java.util.List r5 = (java.util.List) r5
            boolean r9 = r5.isEmpty()
            if (r9 != 0) goto Ldc
            com.google.android.gms.internal.measurement.f4 r2 = r0.D(r2)
            r9 = r7
        Lb0:
            int r10 = r5.size()
            if (r9 >= r10) goto Ldc
            java.lang.Object r10 = r5.get(r9)
            boolean r10 = r2.b(r10)
            if (r10 != 0) goto Lc1
            goto Ldb
        Lc1:
            int r9 = r9 + 1
            goto Lb0
        Lc4:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto Ldc
            com.google.android.gms.internal.measurement.f4 r2 = r0.D(r2)
            r5 = r11 & r6
            long r9 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r9, r1)
            boolean r2 = r2.b(r5)
            if (r2 != 0) goto Ldc
        Ldb:
            return r7
        Ldc:
            int r8 = r8 + 1
            r2 = r3
            r3 = r4
            goto Lb
        Le2:
            boolean r2 = r0.f53641f
            if (r2 == 0) goto Lf3
            com.google.android.gms.internal.measurement.k3 r0 = r0.f53645j
            r0.getClass()
            r0 = r1
            com.google.android.gms.internal.measurement.t3$d r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r0
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r0 = r0.zzc
            r0.f()
        Lf3:
            return r5
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void c(T r10) {
            r9 = this;
            boolean r0 = F(r10)
            if (r0 != 0) goto L8
            goto La1
        L8:
            boolean r0 = r10 instanceof com.google.android.gms.internal.measurement.AbstractC4695t3
            r1 = 0
            if (r0 == 0) goto L1b
            r0 = r10
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.h(r2)
            r0.zza = r1
            r0.r()
        L1b:
            int[] r0 = r9.f53636a
            int r2 = r0.length
            r3 = r1
        L1f:
            if (r3 >= r2) goto L86
            int r4 = r9.v(r3)
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r4
            long r5 = (long) r5
            r7 = 267386880(0xff00000, float:2.3665827E-29)
            r4 = r4 & r7
            int r4 = r4 >>> 20
            r7 = 9
            if (r4 == r7) goto L70
            r7 = 60
            if (r4 == r7) goto L5a
            r7 = 68
            if (r4 == r7) goto L5a
            switch(r4) {
                case 17: goto L70;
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
                case 50: goto L3f;
                default: goto L3e;
            }
        L3e:
            goto L83
        L3f:
            sun.misc.Unsafe r4 = com.google.android.gms.internal.measurement.W3.l
            java.lang.Object r7 = r4.getObject(r10, r5)
            if (r7 == 0) goto L83
            r8 = r7
            com.google.android.gms.internal.measurement.Q3 r8 = (com.google.android.gms.internal.measurement.Q3) r8
            r8.f53585a = r1
            r4.putObject(r10, r5, r7)
            goto L83
        L50:
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r5, r10)
            com.google.android.gms.internal.measurement.C3 r4 = (com.google.android.gms.internal.measurement.C3) r4
            r4.b()
            goto L83
        L5a:
            r4 = r0[r3]
            boolean r4 = r9.y(r4, r3, r10)
            if (r4 == 0) goto L83
            com.google.android.gms.internal.measurement.f4 r4 = r9.D(r3)
            sun.misc.Unsafe r7 = com.google.android.gms.internal.measurement.W3.l
            java.lang.Object r5 = r7.getObject(r10, r5)
            r4.c(r5)
            goto L83
        L70:
            boolean r4 = r9.z(r3, r10)
            if (r4 == 0) goto L83
            com.google.android.gms.internal.measurement.f4 r4 = r9.D(r3)
            sun.misc.Unsafe r7 = com.google.android.gms.internal.measurement.W3.l
            java.lang.Object r5 = r7.getObject(r10, r5)
            r4.c(r5)
        L83:
            int r3 = r3 + 3
            goto L1f
        L86:
            r0 = r10
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            com.google.android.gms.internal.measurement.o4 r0 = r0.zzb
            boolean r2 = r0.f53837e
            if (r2 == 0) goto L91
            r0.f53837e = r1
        L91:
            boolean r0 = r9.f53641f
            if (r0 == 0) goto La1
            com.google.android.gms.internal.measurement.k3 r9 = r9.f53645j
            r9.getClass()
            com.google.android.gms.internal.measurement.t3$d r10 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r10
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r9 = r10.zzc
            r9.e()
        La1:
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final int d(com.google.android.gms.internal.measurement.AbstractC4695t3 r12) {
            r11 = this;
            int[] r0 = r11.f53636a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r2 >= r1) goto L263
            int r4 = r11.v(r2)
            r5 = r0[r2]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r4
            long r6 = (long) r6
            r8 = 267386880(0xff00000, float:2.3665827E-29)
            r4 = r4 & r8
            int r4 = r4 >>> 20
            r8 = 1237(0x4d5, float:1.733E-42)
            r9 = 1231(0x4cf, float:1.725E-42)
            r10 = 37
            switch(r4) {
                case 0: goto L24d;
                case 1: goto L23f;
                case 2: goto L231;
                case 3: goto L223;
                case 4: goto L219;
                case 5: goto L20b;
                case 6: goto L201;
                case 7: goto L1f3;
                case 8: goto L1e5;
                case 9: goto L1da;
                case 10: goto L1ce;
                case 11: goto L1c4;
                case 12: goto L1ba;
                case 13: goto L1b0;
                case 14: goto L1a2;
                case 15: goto L198;
                case 16: goto L18a;
                case 17: goto L17b;
                case 18: goto L16f;
                case 19: goto L16f;
                case 20: goto L16f;
                case 21: goto L16f;
                case 22: goto L16f;
                case 23: goto L16f;
                case 24: goto L16f;
                case 25: goto L16f;
                case 26: goto L16f;
                case 27: goto L16f;
                case 28: goto L16f;
                case 29: goto L16f;
                case 30: goto L16f;
                case 31: goto L16f;
                case 32: goto L16f;
                case 33: goto L16f;
                case 34: goto L16f;
                case 35: goto L16f;
                case 36: goto L16f;
                case 37: goto L16f;
                case 38: goto L16f;
                case 39: goto L16f;
                case 40: goto L16f;
                case 41: goto L16f;
                case 42: goto L16f;
                case 43: goto L16f;
                case 44: goto L16f;
                case 45: goto L16f;
                case 46: goto L16f;
                case 47: goto L16f;
                case 48: goto L16f;
                case 49: goto L16f;
                case 50: goto L163;
                case 51: goto L147;
                case 52: goto L12f;
                case 53: goto L11d;
                case 54: goto L10b;
                case 55: goto Lfd;
                case 56: goto Leb;
                case 57: goto Ldd;
                case 58: goto Lc2;
                case 59: goto Lae;
                case 60: goto L9d;
                case 61: goto L8c;
                case 62: goto L7f;
                case 63: goto L72;
                case 64: goto L65;
                case 65: goto L54;
                case 66: goto L47;
                case 67: goto L36;
                case 68: goto L22;
                default: goto L20;
            }
        L20:
            goto L25f
        L22:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
        L32:
            int r4 = r4 + r3
            r3 = r4
            goto L25f
        L36:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L47:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            int r4 = w(r6, r12)
            goto L32
        L54:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L65:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            int r4 = w(r6, r12)
            goto L32
        L72:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            int r4 = w(r6, r12)
            goto L32
        L7f:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            int r4 = w(r6, r12)
            goto L32
        L8c:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            int r4 = r4.hashCode()
            goto L32
        L9d:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
            goto L32
        Lae:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L32
        Lc2:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.nio.charset.Charset r5 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            if (r4 == 0) goto Ld9
        Ld8:
            r8 = r9
        Ld9:
            int r8 = r8 + r3
            r3 = r8
            goto L25f
        Ldd:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            int r4 = w(r6, r12)
            goto L32
        Leb:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        Lfd:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            int r4 = w(r6, r12)
            goto L32
        L10b:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L11d:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            long r4 = B(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L12f:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L32
        L147:
            boolean r4 = r11.y(r5, r2, r12)
            if (r4 == 0) goto L25f
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            java.lang.Double r4 = (java.lang.Double) r4
            double r4 = r4.doubleValue()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L163:
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            int r4 = r4.hashCode()
            goto L32
        L16f:
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            int r4 = r4.hashCode()
            goto L32
        L17b:
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            if (r4 == 0) goto L185
            int r10 = r4.hashCode()
        L185:
            int r3 = r3 * 53
            int r3 = r3 + r10
            goto L25f
        L18a:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r4 = r4.k(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L198:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r4 = r4.j(r6, r12)
            goto L32
        L1a2:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r4 = r4.k(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L1b0:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r4 = r4.j(r6, r12)
            goto L32
        L1ba:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r4 = r4.j(r6, r12)
            goto L32
        L1c4:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r4 = r4.j(r6, r12)
            goto L32
        L1ce:
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            int r4 = r4.hashCode()
            goto L32
        L1da:
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            if (r4 == 0) goto L185
            int r10 = r4.hashCode()
            goto L185
        L1e5:
            int r3 = r3 * 53
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L32
        L1f3:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            boolean r4 = r4.i(r6, r12)
            java.nio.charset.Charset r5 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            if (r4 == 0) goto Ld9
            goto Ld8
        L201:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r4 = r4.j(r6, r12)
            goto L32
        L20b:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r4 = r4.k(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L219:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r4 = r4.j(r6, r12)
            goto L32
        L223:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r4 = r4.k(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L231:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r4 = r4.k(r6, r12)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L23f:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            float r4 = r4.h(r6, r12)
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L32
        L24d:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.q4$b r4 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            double r4 = r4.a(r6, r12)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = com.google.android.gms.internal.measurement.C4709v3.a(r4)
            goto L32
        L25f:
            int r2 = r2 + 3
            goto L5
        L263:
            int r3 = r3 * 53
            com.google.android.gms.internal.measurement.o4 r0 = r12.zzb
            int r0 = r0.hashCode()
            int r0 = r0 + r3
            boolean r1 = r11.f53641f
            if (r1 == 0) goto L283
            int r0 = r0 * 53
            com.google.android.gms.internal.measurement.k3 r11 = r11.f53645j
            r11.getClass()
            com.google.android.gms.internal.measurement.t3$d r12 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r12
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r11 = r12.zzc
            com.google.android.gms.internal.measurement.i4 r11 = r11.f53821a
            int r11 = r11.hashCode()
            int r11 = r11 + r0
            return r11
        L283:
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final int e(com.google.android.gms.internal.measurement.Q2 r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            sun.misc.Unsafe r6 = com.google.android.gms.internal.measurement.W3.l
            r7 = 0
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r7
            r4 = r2
            r9 = r4
            r3 = r8
        Le:
            int[] r5 = r0.f53636a
            int r10 = r5.length
            if (r2 >= r10) goto L71d
            int r10 = r0.v(r2)
            r11 = 267386880(0xff00000, float:2.3665827E-29)
            r11 = r11 & r10
            int r11 = r11 >>> 20
            r12 = r5[r2]
            int r13 = r2 + 2
            r5 = r5[r13]
            r13 = r5 & r8
            r14 = 17
            r15 = 1
            if (r11 > r14) goto L3b
            if (r13 == r3) goto L36
            if (r13 != r8) goto L2f
            r4 = r7
            goto L35
        L2f:
            long r3 = (long) r13
            int r3 = r6.getInt(r1, r3)
            r4 = r3
        L35:
            r3 = r13
        L36:
            int r5 = r5 >>> 20
            int r5 = r15 << r5
            goto L3c
        L3b:
            r5 = r7
        L3c:
            r10 = r10 & r8
            long r13 = (long) r10
            com.google.android.gms.internal.measurement.n3 r10 = com.google.android.gms.internal.measurement.EnumC4654n3.zza
            int r10 = r10.a()
            if (r11 < r10) goto L4c
            com.google.android.gms.internal.measurement.n3 r10 = com.google.android.gms.internal.measurement.EnumC4654n3.zzb
            int r10 = r10.a()
        L4c:
            r8 = 4
            r16 = 63
            r10 = 8
            switch(r11) {
                case 0: goto L708;
                case 1: goto L6fa;
                case 2: goto L6e4;
                case 3: goto L6ce;
                case 4: goto L6b7;
                case 5: goto L6a9;
                case 6: goto L69b;
                case 7: goto L68d;
                case 8: goto L66b;
                case 9: goto L633;
                case 10: goto L622;
                case 11: goto L613;
                case 12: goto L5fb;
                case 13: goto L5ee;
                case 14: goto L5e1;
                case 15: goto L5c7;
                case 16: goto L5a8;
                case 17: goto L592;
                case 18: goto L57b;
                case 19: goto L564;
                case 20: goto L546;
                case 21: goto L52e;
                case 22: goto L516;
                case 23: goto L4ff;
                case 24: goto L4e8;
                case 25: goto L4cf;
                case 26: goto L474;
                case 27: goto L432;
                case 28: goto L407;
                case 29: goto L3f1;
                case 30: goto L3db;
                case 31: goto L3c2;
                case 32: goto L3a9;
                case 33: goto L393;
                case 34: goto L378;
                case 35: goto L360;
                case 36: goto L348;
                case 37: goto L332;
                case 38: goto L31c;
                case 39: goto L306;
                case 40: goto L2ee;
                case 41: goto L2d6;
                case 42: goto L2c0;
                case 43: goto L2ab;
                case 44: goto L296;
                case 45: goto L27f;
                case 46: goto L268;
                case 47: goto L253;
                case 48: goto L23a;
                case 49: goto L213;
                case 50: goto L1dd;
                case 51: goto L1cf;
                case 52: goto L1c1;
                case 53: goto L1ab;
                case 54: goto L195;
                case 55: goto L17e;
                case 56: goto L170;
                case 57: goto L162;
                case 58: goto L154;
                case 59: goto L131;
                case 60: goto Lf9;
                case 61: goto Le7;
                case 62: goto Ld8;
                case 63: goto Lc1;
                case 64: goto Lb3;
                case 65: goto La5;
                case 66: goto L8a;
                case 67: goto L6d;
                case 68: goto L56;
                default: goto L54;
            }
        L54:
            goto L714
        L56:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            java.lang.Object r5 = r6.getObject(r1, r13)
            com.google.android.gms.internal.measurement.T3 r5 = (com.google.android.gms.internal.measurement.T3) r5
            com.google.android.gms.internal.measurement.f4 r8 = r0.D(r2)
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.h1(r12, r5, r8)
        L6a:
            int r9 = r9 + r5
            goto L714
        L6d:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            long r10 = B(r13, r1)
            int r5 = r12 << 3
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            long r12 = r10 << r15
            long r10 = r10 >> r16
            long r10 = r10 ^ r12
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
        L86:
            int r8 = r8 + r5
        L87:
            int r9 = r9 + r8
            goto L714
        L8a:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = w(r13, r1)
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            int r10 = r5 << 1
            int r5 = r5 >> 31
            r5 = r5 ^ r10
            int r9 = J3.C1342i.a(r5, r8, r9)
            goto L714
        La5:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = r12 << 3
            int r9 = J3.C1342i.a(r5, r10, r9)
            goto L714
        Lb3:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = r12 << 3
            int r9 = J3.C1342i.a(r5, r8, r9)
            goto L714
        Lc1:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = w(r13, r1)
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            long r10 = (long) r5
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
        Ld6:
            int r5 = r5 + r8
            goto L6a
        Ld8:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = w(r13, r1)
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.n1(r12, r5)
            goto L6a
        Le7:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            java.lang.Object r5 = r6.getObject(r1, r13)
            com.google.android.gms.internal.measurement.X2 r5 = (com.google.android.gms.internal.measurement.X2) r5
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.j1(r12, r5)
            goto L6a
        Lf9:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            java.lang.Object r5 = r6.getObject(r1, r13)
            com.google.android.gms.internal.measurement.f4 r8 = r0.D(r2)
            boolean r10 = r5 instanceof com.google.android.gms.internal.measurement.J3
            if (r10 == 0) goto L11d
            com.google.android.gms.internal.measurement.J3 r5 = (com.google.android.gms.internal.measurement.J3) r5
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            int r5 = r5.a()
            int r5 = J3.C1342i.a(r5, r5, r8)
            goto L6a
        L11d:
            com.google.android.gms.internal.measurement.T3 r5 = (com.google.android.gms.internal.measurement.T3) r5
            int r10 = r12 << 3
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r10)
            com.google.android.gms.internal.measurement.Q2 r5 = (com.google.android.gms.internal.measurement.Q2) r5
            int r5 = r5.d(r8)
            int r5 = J3.C1342i.a(r5, r5, r10)
            goto L6a
        L131:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            java.lang.Object r5 = r6.getObject(r1, r13)
            boolean r8 = r5 instanceof com.google.android.gms.internal.measurement.X2
            if (r8 == 0) goto L147
            com.google.android.gms.internal.measurement.X2 r5 = (com.google.android.gms.internal.measurement.X2) r5
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.j1(r12, r5)
            goto L6a
        L147:
            java.lang.String r5 = (java.lang.String) r5
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.i1(r5)
            goto Ld6
        L154:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = r12 << 3
            int r9 = J3.C1342i.a(r5, r15, r9)
            goto L714
        L162:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = r12 << 3
            int r9 = J3.C1342i.a(r5, r8, r9)
            goto L714
        L170:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = r12 << 3
            int r9 = J3.C1342i.a(r5, r10, r9)
            goto L714
        L17e:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = w(r13, r1)
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            long r10 = (long) r5
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
            goto Ld6
        L195:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            long r10 = B(r13, r1)
            int r5 = r12 << 3
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
            goto L86
        L1ab:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            long r10 = B(r13, r1)
            int r5 = r12 << 3
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
            goto L86
        L1c1:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = r12 << 3
            int r9 = J3.C1342i.a(r5, r8, r9)
            goto L714
        L1cf:
            boolean r5 = r0.y(r12, r2, r1)
            if (r5 == 0) goto L714
            int r5 = r12 << 3
            int r9 = J3.C1342i.a(r5, r10, r9)
            goto L714
        L1dd:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.lang.Object r8 = r0.E(r2)
            com.google.android.gms.internal.measurement.Q3 r5 = (com.google.android.gms.internal.measurement.Q3) r5
            com.google.android.gms.internal.measurement.P3 r8 = (com.google.android.gms.internal.measurement.P3) r8
            boolean r8 = r5.isEmpty()
            if (r8 == 0) goto L1f1
            goto L714
        L1f1:
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            boolean r8 = r5.hasNext()
            if (r8 != 0) goto L201
            goto L714
        L201:
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r0.getKey()
            r0.getValue()
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L213:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.f4 r8 = r0.D(r2)
            int r10 = r5.size()
            if (r10 != 0) goto L225
            r13 = r7
            goto L237
        L225:
            r11 = r7
            r13 = r11
        L227:
            if (r11 >= r10) goto L237
            java.lang.Object r14 = r5.get(r11)
            com.google.android.gms.internal.measurement.T3 r14 = (com.google.android.gms.internal.measurement.T3) r14
            int r14 = com.google.android.gms.internal.measurement.AbstractC4591e3.h1(r12, r14, r8)
            int r13 = r13 + r14
            int r11 = r11 + 1
            goto L227
        L237:
            int r9 = r9 + r13
            goto L714
        L23a:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.C4613h4.o(r5)
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
        L24e:
            int r10 = r10 + r8
            int r10 = r10 + r5
        L250:
            int r9 = r9 + r10
            goto L714
        L253:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.C4613h4.m(r5)
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L268:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            int r5 = r5 << 3
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L27f:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            int r5 = r5 << 2
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L296:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.C4613h4.e(r5)
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L2ab:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.C4613h4.q(r5)
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L2c0:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L2d6:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            int r5 = r5 << 2
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L2ee:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            int r5 = r5 << 3
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L306:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.C4613h4.i(r5)
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L31c:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.C4613h4.s(r5)
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L332:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.C4613h4.k(r5)
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L348:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            int r5 = r5 << 2
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L360:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            int r5 = r5 << 3
            if (r5 <= 0) goto L714
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            goto L24e
        L378:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L386
        L384:
            r10 = r7
            goto L390
        L386:
            int r5 = com.google.android.gms.internal.measurement.C4613h4.o(r5)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
        L38e:
            int r10 = r10 * r8
            int r10 = r10 + r5
        L390:
            int r9 = r9 + r10
            goto L714
        L393:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L3a0
            goto L384
        L3a0:
            int r5 = com.google.android.gms.internal.measurement.C4613h4.m(r5)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            goto L38e
        L3a9:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 != 0) goto L3b8
        L3b5:
            r8 = r7
            goto L87
        L3b8:
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            int r8 = r8 + r10
        L3bf:
            int r8 = r8 * r5
            goto L87
        L3c2:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 != 0) goto L3d1
        L3ce:
            r10 = r7
            goto L250
        L3d1:
            int r10 = r12 << 3
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r10)
            int r10 = r10 + r8
        L3d8:
            int r10 = r10 * r5
            goto L250
        L3db:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L3e8
            goto L384
        L3e8:
            int r5 = com.google.android.gms.internal.measurement.C4613h4.e(r5)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            goto L38e
        L3f1:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L3fe
            goto L384
        L3fe:
            int r5 = com.google.android.gms.internal.measurement.C4613h4.q(r5)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            goto L38e
        L407:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L415
            goto L384
        L415:
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = r10 * r8
            r8 = r7
        L41b:
            int r11 = r5.size()
            if (r8 >= r11) goto L390
            java.lang.Object r11 = r5.get(r8)
            com.google.android.gms.internal.measurement.X2 r11 = (com.google.android.gms.internal.measurement.X2) r11
            int r11 = r11.r()
            int r10 = J3.C1342i.a(r11, r11, r10)
            int r8 = r8 + 1
            goto L41b
        L432:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.f4 r8 = r0.D(r2)
            int r10 = r5.size()
            if (r10 != 0) goto L444
            r11 = r7
            goto L471
        L444:
            int r11 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r11 = r11 * r10
            r12 = r7
        L44a:
            if (r12 >= r10) goto L471
            java.lang.Object r13 = r5.get(r12)
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.J3
            if (r14 == 0) goto L462
            com.google.android.gms.internal.measurement.J3 r13 = (com.google.android.gms.internal.measurement.J3) r13
            int r13 = r13.a()
            int r14 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r13)
            int r14 = r14 + r13
            int r14 = r14 + r11
            r11 = r14
            goto L46e
        L462:
            com.google.android.gms.internal.measurement.T3 r13 = (com.google.android.gms.internal.measurement.T3) r13
            com.google.android.gms.internal.measurement.Q2 r13 = (com.google.android.gms.internal.measurement.Q2) r13
            int r13 = r13.d(r8)
            int r11 = J3.C1342i.a(r13, r13, r11)
        L46e:
            int r12 = r12 + 1
            goto L44a
        L471:
            int r9 = r9 + r11
            goto L714
        L474:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L482
            goto L384
        L482:
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = r10 * r8
            boolean r11 = r5 instanceof com.google.android.gms.internal.measurement.I3
            if (r11 == 0) goto L4ae
            com.google.android.gms.internal.measurement.I3 r5 = (com.google.android.gms.internal.measurement.I3) r5
            r11 = r7
        L48e:
            if (r11 >= r8) goto L390
            java.lang.Object r12 = r5.a()
            boolean r13 = r12 instanceof com.google.android.gms.internal.measurement.X2
            if (r13 == 0) goto L4a3
            com.google.android.gms.internal.measurement.X2 r12 = (com.google.android.gms.internal.measurement.X2) r12
            int r12 = r12.r()
            int r10 = J3.C1342i.a(r12, r12, r10)
            goto L4ab
        L4a3:
            java.lang.String r12 = (java.lang.String) r12
            int r12 = com.google.android.gms.internal.measurement.AbstractC4591e3.i1(r12)
            int r12 = r12 + r10
            r10 = r12
        L4ab:
            int r11 = r11 + 1
            goto L48e
        L4ae:
            r11 = r7
        L4af:
            if (r11 >= r8) goto L390
            java.lang.Object r12 = r5.get(r11)
            boolean r13 = r12 instanceof com.google.android.gms.internal.measurement.X2
            if (r13 == 0) goto L4c4
            com.google.android.gms.internal.measurement.X2 r12 = (com.google.android.gms.internal.measurement.X2) r12
            int r12 = r12.r()
            int r10 = J3.C1342i.a(r12, r12, r10)
            goto L4cc
        L4c4:
            java.lang.String r12 = (java.lang.String) r12
            int r12 = com.google.android.gms.internal.measurement.AbstractC4591e3.i1(r12)
            int r12 = r12 + r10
            r10 = r12
        L4cc:
            int r11 = r11 + 1
            goto L4af
        L4cf:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 != 0) goto L4dd
            r8 = r7
            goto L4e5
        L4dd:
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            int r8 = r8 + r15
            int r8 = r8 * r5
        L4e5:
            int r9 = r9 + r8
            goto L714
        L4e8:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 != 0) goto L4f6
            goto L3ce
        L4f6:
            int r10 = r12 << 3
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r10)
            int r10 = r10 + r8
            goto L3d8
        L4ff:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 != 0) goto L50d
            goto L3b5
        L50d:
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            int r8 = r8 + r10
            goto L3bf
        L516:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L524
            goto L384
        L524:
            int r5 = com.google.android.gms.internal.measurement.C4613h4.i(r5)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            goto L38e
        L52e:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L53c
            goto L384
        L53c:
            int r5 = com.google.android.gms.internal.measurement.C4613h4.s(r5)
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            goto L38e
        L546:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r8 = r5.size()
            if (r8 != 0) goto L554
            goto L384
        L554:
            int r8 = com.google.android.gms.internal.measurement.C4613h4.k(r5)
            int r5 = r5.size()
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.l1(r12)
            int r10 = r10 * r5
            int r10 = r10 + r8
            goto L390
        L564:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 != 0) goto L572
            goto L3ce
        L572:
            int r10 = r12 << 3
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r10)
            int r10 = r10 + r8
            goto L3d8
        L57b:
            java.lang.Object r5 = r6.getObject(r1, r13)
            java.util.List r5 = (java.util.List) r5
            int r5 = r5.size()
            if (r5 != 0) goto L589
            goto L3b5
        L589:
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            int r8 = r8 + r10
            goto L3bf
        L592:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L714
            java.lang.Object r5 = r6.getObject(r1, r13)
            com.google.android.gms.internal.measurement.T3 r5 = (com.google.android.gms.internal.measurement.T3) r5
            com.google.android.gms.internal.measurement.f4 r8 = r0.D(r2)
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.h1(r12, r5, r8)
            goto L6a
        L5a8:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            long r10 = r6.getLong(r1, r13)
            int r0 = r12 << 3
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)
            long r12 = r10 << r15
            long r10 = r10 >> r16
            long r10 = r10 ^ r12
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
        L5c1:
            int r5 = r5 + r0
            int r9 = r9 + r5
        L5c3:
            r0 = r17
            goto L714
        L5c7:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r6.getInt(r1, r13)
            int r5 = r12 << 3
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            int r8 = r0 << 1
            int r0 = r0 >> 31
            r0 = r0 ^ r8
            int r9 = J3.C1342i.a(r0, r5, r9)
            goto L5c3
        L5e1:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r12 << 3
            int r9 = J3.C1342i.a(r0, r10, r9)
            goto L5c3
        L5ee:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r12 << 3
            int r9 = J3.C1342i.a(r0, r8, r9)
            goto L5c3
        L5fb:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r6.getInt(r1, r13)
            int r5 = r12 << 3
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            long r10 = (long) r0
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
        L610:
            int r0 = r0 + r5
        L611:
            int r9 = r9 + r0
            goto L5c3
        L613:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r6.getInt(r1, r13)
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.n1(r12, r0)
            goto L611
        L622:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            java.lang.Object r0 = r6.getObject(r1, r13)
            com.google.android.gms.internal.measurement.X2 r0 = (com.google.android.gms.internal.measurement.X2) r0
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.j1(r12, r0)
            goto L611
        L633:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L714
            java.lang.Object r5 = r6.getObject(r1, r13)
            com.google.android.gms.internal.measurement.f4 r8 = r0.D(r2)
            boolean r10 = r5 instanceof com.google.android.gms.internal.measurement.J3
            if (r10 == 0) goto L657
            com.google.android.gms.internal.measurement.J3 r5 = (com.google.android.gms.internal.measurement.J3) r5
            int r8 = r12 << 3
            int r8 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r8)
            int r5 = r5.a()
            int r5 = J3.C1342i.a(r5, r5, r8)
            goto L6a
        L657:
            com.google.android.gms.internal.measurement.T3 r5 = (com.google.android.gms.internal.measurement.T3) r5
            int r10 = r12 << 3
            int r10 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r10)
            com.google.android.gms.internal.measurement.Q2 r5 = (com.google.android.gms.internal.measurement.Q2) r5
            int r5 = r5.d(r8)
            int r5 = J3.C1342i.a(r5, r5, r10)
            goto L6a
        L66b:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            java.lang.Object r0 = r6.getObject(r1, r13)
            boolean r5 = r0 instanceof com.google.android.gms.internal.measurement.X2
            if (r5 == 0) goto L680
            com.google.android.gms.internal.measurement.X2 r0 = (com.google.android.gms.internal.measurement.X2) r0
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.j1(r12, r0)
            goto L611
        L680:
            java.lang.String r0 = (java.lang.String) r0
            int r5 = r12 << 3
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.i1(r0)
            goto L610
        L68d:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r12 << 3
            int r9 = J3.C1342i.a(r0, r15, r9)
            goto L5c3
        L69b:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r12 << 3
            int r9 = J3.C1342i.a(r0, r8, r9)
            goto L5c3
        L6a9:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r12 << 3
            int r9 = J3.C1342i.a(r0, r10, r9)
            goto L5c3
        L6b7:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r6.getInt(r1, r13)
            int r5 = r12 << 3
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r5)
            long r10 = (long) r0
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
            goto L610
        L6ce:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            long r10 = r6.getLong(r1, r13)
            int r0 = r12 << 3
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
            goto L5c1
        L6e4:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            long r10 = r6.getLong(r1, r13)
            int r0 = r12 << 3
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)
            int r5 = com.google.android.gms.internal.measurement.AbstractC4591e3.k1(r10)
            goto L5c1
        L6fa:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5c3
            int r0 = r12 << 3
            int r9 = J3.C1342i.a(r0, r8, r9)
            goto L5c3
        L708:
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L714
            int r1 = r12 << 3
            int r9 = J3.C1342i.a(r1, r10, r9)
        L714:
            int r2 = r2 + 3
            r1 = r18
            r8 = 1048575(0xfffff, float:1.469367E-39)
            goto Le
        L71d:
            r1 = r18
            com.google.android.gms.internal.measurement.t3 r1 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r1
            com.google.android.gms.internal.measurement.o4 r1 = r1.zzb
            int r1 = r1.a()
            int r1 = r1 + r9
            boolean r2 = r0.f53641f
            if (r2 == 0) goto L76e
            com.google.android.gms.internal.measurement.k3 r0 = r0.f53645j
            r0.getClass()
            r0 = r18
            com.google.android.gms.internal.measurement.t3$d r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r0
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r0 = r0.zzc
            com.google.android.gms.internal.measurement.i4 r0 = r0.f53821a
            int r2 = r0.f53757b
            r3 = 0
            if (r2 > 0) goto L760
            java.util.Set r0 = r0.f()
            java.util.Iterator r0 = r0.iterator()
            boolean r2 = r0.hasNext()
            if (r2 != 0) goto L74d
            goto L76e
        L74d:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.google.android.gms.internal.measurement.o3 r1 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r1
            r0.getValue()
            r1.b()
            throw r3
        L760:
            com.google.android.gms.internal.measurement.j4 r0 = r0.b(r7)
            java.lang.Comparable r1 = r0.f53789a
            com.google.android.gms.internal.measurement.o3 r1 = (com.google.android.gms.internal.measurement.InterfaceC4661o3) r1
            java.lang.Object r0 = r0.f53790b
            r1.b()
            throw r3
        L76e:
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void f(T r25, com.google.android.gms.internal.measurement.D4 r26) throws java.io.IOException {
            r24 = this;
            r0 = r24
            r1 = r25
            r6 = r26
            r6.getClass()
            boolean r2 = r0.f53641f
            com.google.android.gms.internal.measurement.k3 r7 = r0.f53645j
            if (r2 == 0) goto L2b
            r7.getClass()
            r2 = r1
            com.google.android.gms.internal.measurement.t3$d r2 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r2
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r2 = r2.zzc
            com.google.android.gms.internal.measurement.i4 r3 = r2.f53821a
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L2b
            java.util.Iterator r2 = r2.d()
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
        L29:
            r8 = r2
            goto L2d
        L2b:
            r2 = 0
            goto L29
        L2d:
            int[] r9 = r0.f53636a
            int r10 = r9.length
            sun.misc.Unsafe r11 = com.google.android.gms.internal.measurement.W3.l
            r2 = 0
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = 0
        L37:
            if (r2 >= r10) goto L6b1
            int r5 = r0.v(r2)
            r14 = r9[r2]
            r15 = 267386880(0xff00000, float:2.3665827E-29)
            r15 = r15 & r5
            int r15 = r15 >>> 20
            r12 = 17
            r17 = 1048575(0xfffff, float:1.469367E-39)
            if (r15 > r12) goto L6f
            int r12 = r2 + 2
            r12 = r9[r12]
            r18 = 1
            r13 = r12 & r17
            if (r13 == r3) goto L63
            r3 = r17
            if (r13 != r3) goto L5b
            r4 = 0
            goto L61
        L5b:
            long r3 = (long) r13
            int r3 = r11.getInt(r1, r3)
            r4 = r3
        L61:
            r3 = r13
            goto L65
        L63:
            r19 = r3
        L65:
            int r12 = r12 >>> 20
            int r12 = r18 << r12
            r23 = r12
            r12 = r5
            r5 = r23
            goto L75
        L6f:
            r19 = r3
            r18 = 1
            r12 = r5
            r5 = 0
        L75:
            if (r8 != 0) goto L6a0
            r17 = 1048575(0xfffff, float:1.469367E-39)
            r12 = r12 & r17
            long r12 = (long) r12
            r19 = 63
            r20 = r7
            r7 = 2
            switch(r15) {
                case 0: goto L67c;
                case 1: goto L65f;
                case 2: goto L64b;
                case 3: goto L637;
                case 4: goto L623;
                case 5: goto L60e;
                case 6: goto L5f9;
                case 7: goto L5e2;
                case 8: goto L5bb;
                case 9: goto L590;
                case 10: goto L579;
                case 11: goto L564;
                case 12: goto L54f;
                case 13: goto L53a;
                case 14: goto L525;
                case 15: goto L50b;
                case 16: goto L4ef;
                case 17: goto L4d8;
                case 18: goto L4c9;
                case 19: goto L4ba;
                case 20: goto L4ab;
                case 21: goto L49c;
                case 22: goto L48d;
                case 23: goto L47e;
                case 24: goto L46f;
                case 25: goto L45d;
                case 26: goto L40f;
                case 27: goto L3c7;
                case 28: goto L39f;
                case 29: goto L392;
                case 30: goto L385;
                case 31: goto L378;
                case 32: goto L36b;
                case 33: goto L35e;
                case 34: goto L34f;
                case 35: goto L340;
                case 36: goto L331;
                case 37: goto L322;
                case 38: goto L313;
                case 39: goto L304;
                case 40: goto L2f5;
                case 41: goto L2e6;
                case 42: goto L2d7;
                case 43: goto L2c8;
                case 44: goto L2b9;
                case 45: goto L2aa;
                case 46: goto L29b;
                case 47: goto L28c;
                case 48: goto L27d;
                case 49: goto L255;
                case 50: goto L241;
                case 51: goto L220;
                case 52: goto L1ff;
                case 53: goto L1eb;
                case 54: goto L1d7;
                case 55: goto L1c3;
                case 56: goto L1af;
                case 57: goto L19b;
                case 58: goto L181;
                case 59: goto L15b;
                case 60: goto L132;
                case 61: goto L11c;
                case 62: goto L108;
                case 63: goto Lf4;
                case 64: goto Le1;
                case 65: goto Lce;
                case 66: goto Lb6;
                case 67: goto L9d;
                case 68: goto L88;
                default: goto L85;
            }
        L85:
            r7 = 0
            goto L698
        L88:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r11.getObject(r1, r12)
            com.google.android.gms.internal.measurement.f4 r7 = r0.D(r2)
            r12 = r6
            com.google.android.gms.internal.measurement.g3 r12 = (com.google.android.gms.internal.measurement.C4605g3) r12
            r12.a(r14, r5, r7)
            goto L85
        L9d:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            long r12 = B(r12, r1)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            long r21 = r12 << r18
            long r12 = r12 >> r19
            long r12 = r21 ^ r12
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.C1(r14, r12)
            goto L85
        Lb6:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            int r5 = w(r12, r1)
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            int r12 = r5 << 1
            int r5 = r5 >> 31
            r5 = r5 ^ r12
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.G1(r14, r5)
            goto L85
        Lce:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            long r12 = B(r12, r1)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.u1(r14, r12)
            goto L85
        Le1:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            int r5 = w(r12, r1)
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.t1(r14, r5)
            goto L85
        Lf4:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            int r5 = w(r12, r1)
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.B1(r14, r5)
            goto L85
        L108:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            int r5 = w(r12, r1)
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.G1(r14, r5)
            goto L85
        L11c:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r11.getObject(r1, r12)
            com.google.android.gms.internal.measurement.X2 r5 = (com.google.android.gms.internal.measurement.X2) r5
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.v1(r14, r5)
            goto L85
        L132:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r11.getObject(r1, r12)
            com.google.android.gms.internal.measurement.f4 r12 = r0.D(r2)
            r13 = r6
            com.google.android.gms.internal.measurement.g3 r13 = (com.google.android.gms.internal.measurement.C4605g3) r13
            com.google.android.gms.internal.measurement.T3 r5 = (com.google.android.gms.internal.measurement.T3) r5
            com.google.android.gms.internal.measurement.e3$a r13 = r13.f53754a
            r13.F1(r14, r7)
            r7 = r5
            com.google.android.gms.internal.measurement.Q2 r7 = (com.google.android.gms.internal.measurement.Q2) r7
            int r7 = r7.d(r12)
            r13.E1(r7)
            com.google.android.gms.internal.measurement.g3 r7 = r13.f53724b
            r12.f(r5, r7)
            goto L85
        L15b:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = r11.getObject(r1, r12)
            boolean r7 = r5 instanceof java.lang.String
            if (r7 == 0) goto L175
            java.lang.String r5 = (java.lang.String) r5
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.w1(r14, r5)
            goto L85
        L175:
            com.google.android.gms.internal.measurement.X2 r5 = (com.google.android.gms.internal.measurement.X2) r5
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.v1(r14, r5)
            goto L85
        L181:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r12, r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.x1(r14, r5)
            goto L85
        L19b:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            int r5 = w(r12, r1)
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.t1(r14, r5)
            goto L85
        L1af:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            long r12 = B(r12, r1)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.u1(r14, r12)
            goto L85
        L1c3:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            int r5 = w(r12, r1)
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.B1(r14, r5)
            goto L85
        L1d7:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            long r12 = B(r12, r1)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.C1(r14, r12)
            goto L85
        L1eb:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            long r12 = B(r12, r1)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.C1(r14, r12)
            goto L85
        L1ff:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r12, r1)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r7 = r6
            com.google.android.gms.internal.measurement.g3 r7 = (com.google.android.gms.internal.measurement.C4605g3) r7
            com.google.android.gms.internal.measurement.e3$a r7 = r7.f53754a
            r7.getClass()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r7.t1(r14, r5)
            goto L85
        L220:
            boolean r5 = r0.y(r14, r2, r1)
            if (r5 == 0) goto L85
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r12, r1)
            java.lang.Double r5 = (java.lang.Double) r5
            double r12 = r5.doubleValue()
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.getClass()
            long r12 = java.lang.Double.doubleToRawLongBits(r12)
            r5.u1(r14, r12)
            goto L85
        L241:
            java.lang.Object r5 = r11.getObject(r1, r12)
            if (r5 != 0) goto L249
            goto L85
        L249:
            java.lang.Object r0 = r0.E(r2)
            com.google.android.gms.internal.measurement.P3 r0 = (com.google.android.gms.internal.measurement.P3) r0
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L255:
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.f4 r12 = r0.D(r2)
            if (r7 == 0) goto L85
            boolean r13 = r7.isEmpty()
            if (r13 != 0) goto L85
            r13 = r6
            com.google.android.gms.internal.measurement.g3 r13 = (com.google.android.gms.internal.measurement.C4605g3) r13
            r14 = 0
        L26d:
            int r15 = r7.size()
            if (r14 >= r15) goto L85
            java.lang.Object r15 = r7.get(r14)
            r13.a(r5, r15, r12)
            int r14 = r14 + 1
            goto L26d
        L27d:
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            r14 = r18
            com.google.android.gms.internal.measurement.C4613h4.v(r5, r7, r6, r14)
            goto L85
        L28c:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.u(r5, r7, r6, r14)
            goto L85
        L29b:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.t(r5, r7, r6, r14)
            goto L85
        L2aa:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.r(r5, r7, r6, r14)
            goto L85
        L2b9:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.g(r5, r7, r6, r14)
            goto L85
        L2c8:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.w(r5, r7, r6, r14)
            goto L85
        L2d7:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.a(r5, r7, r6, r14)
            goto L85
        L2e6:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.h(r5, r7, r6, r14)
            goto L85
        L2f5:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.j(r5, r7, r6, r14)
            goto L85
        L304:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.n(r5, r7, r6, r14)
            goto L85
        L313:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.x(r5, r7, r6, r14)
            goto L85
        L322:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.p(r5, r7, r6, r14)
            goto L85
        L331:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.l(r5, r7, r6, r14)
            goto L85
        L340:
            r14 = r18
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.f(r5, r7, r6, r14)
            goto L85
        L34f:
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            r14 = 0
            com.google.android.gms.internal.measurement.C4613h4.v(r5, r7, r6, r14)
        L35b:
            r7 = r14
            goto L698
        L35e:
            r14 = 0
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.u(r5, r7, r6, r14)
            goto L35b
        L36b:
            r14 = 0
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.t(r5, r7, r6, r14)
            goto L35b
        L378:
            r14 = 0
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.r(r5, r7, r6, r14)
            goto L35b
        L385:
            r14 = 0
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.g(r5, r7, r6, r14)
            goto L35b
        L392:
            r14 = 0
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.C4613h4.w(r5, r7, r6, r14)
            goto L35b
        L39f:
            r5 = r9[r2]
            java.lang.Object r7 = r11.getObject(r1, r12)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L85
            boolean r12 = r7.isEmpty()
            if (r12 != 0) goto L85
            r12 = r6
            com.google.android.gms.internal.measurement.g3 r12 = (com.google.android.gms.internal.measurement.C4605g3) r12
            r14 = 0
        L3b3:
            int r13 = r7.size()
            if (r14 >= r13) goto L85
            java.lang.Object r13 = r7.get(r14)
            com.google.android.gms.internal.measurement.X2 r13 = (com.google.android.gms.internal.measurement.X2) r13
            com.google.android.gms.internal.measurement.e3$a r15 = r12.f53754a
            r15.v1(r5, r13)
            int r14 = r14 + 1
            goto L3b3
        L3c7:
            r5 = r9[r2]
            java.lang.Object r12 = r11.getObject(r1, r12)
            java.util.List r12 = (java.util.List) r12
            com.google.android.gms.internal.measurement.f4 r13 = r0.D(r2)
            if (r12 == 0) goto L409
            boolean r14 = r12.isEmpty()
            if (r14 != 0) goto L409
            r14 = r6
            com.google.android.gms.internal.measurement.g3 r14 = (com.google.android.gms.internal.measurement.C4605g3) r14
            r15 = 0
        L3df:
            int r7 = r12.size()
            if (r15 >= r7) goto L409
            java.lang.Object r7 = r12.get(r15)
            com.google.android.gms.internal.measurement.T3 r7 = (com.google.android.gms.internal.measurement.T3) r7
            com.google.android.gms.internal.measurement.e3$a r0 = r14.f53754a
            r21 = r2
            r2 = 2
            r0.F1(r5, r2)
            r2 = r7
            com.google.android.gms.internal.measurement.Q2 r2 = (com.google.android.gms.internal.measurement.Q2) r2
            int r2 = r2.d(r13)
            r0.E1(r2)
            com.google.android.gms.internal.measurement.g3 r0 = r0.f53724b
            r13.f(r7, r0)
            int r15 = r15 + 1
            r0 = r24
            r2 = r21
            goto L3df
        L409:
            r21 = r2
        L40b:
            r2 = r21
            goto L85
        L40f:
            r21 = r2
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L40b
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto L40b
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            boolean r7 = r2 instanceof com.google.android.gms.internal.measurement.I3
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            if (r7 == 0) goto L44a
            r7 = r2
            com.google.android.gms.internal.measurement.I3 r7 = (com.google.android.gms.internal.measurement.I3) r7
            r14 = 0
        L42e:
            int r12 = r2.size()
            if (r14 >= r12) goto L40b
            java.lang.Object r12 = r7.a()
            boolean r13 = r12 instanceof java.lang.String
            if (r13 == 0) goto L442
            java.lang.String r12 = (java.lang.String) r12
            r5.w1(r0, r12)
            goto L447
        L442:
            com.google.android.gms.internal.measurement.X2 r12 = (com.google.android.gms.internal.measurement.X2) r12
            r5.v1(r0, r12)
        L447:
            int r14 = r14 + 1
            goto L42e
        L44a:
            r14 = 0
        L44b:
            int r7 = r2.size()
            if (r14 >= r7) goto L40b
            java.lang.Object r7 = r2.get(r14)
            java.lang.String r7 = (java.lang.String) r7
            r5.w1(r0, r7)
            int r14 = r14 + 1
            goto L44b
        L45d:
            r21 = r2
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            r7 = 0
            com.google.android.gms.internal.measurement.C4613h4.a(r0, r2, r6, r7)
        L46b:
            r2 = r21
            goto L698
        L46f:
            r21 = r2
            r7 = 0
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            com.google.android.gms.internal.measurement.C4613h4.h(r0, r2, r6, r7)
            goto L46b
        L47e:
            r21 = r2
            r7 = 0
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            com.google.android.gms.internal.measurement.C4613h4.j(r0, r2, r6, r7)
            goto L46b
        L48d:
            r21 = r2
            r7 = 0
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            com.google.android.gms.internal.measurement.C4613h4.n(r0, r2, r6, r7)
            goto L46b
        L49c:
            r21 = r2
            r7 = 0
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            com.google.android.gms.internal.measurement.C4613h4.x(r0, r2, r6, r7)
            goto L46b
        L4ab:
            r21 = r2
            r7 = 0
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            com.google.android.gms.internal.measurement.C4613h4.p(r0, r2, r6, r7)
            goto L46b
        L4ba:
            r21 = r2
            r7 = 0
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            com.google.android.gms.internal.measurement.C4613h4.l(r0, r2, r6, r7)
            goto L46b
        L4c9:
            r21 = r2
            r7 = 0
            r0 = r9[r21]
            java.lang.Object r2 = r11.getObject(r1, r12)
            java.util.List r2 = (java.util.List) r2
            com.google.android.gms.internal.measurement.C4613h4.f(r0, r2, r6, r7)
            goto L46b
        L4d8:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            java.lang.Object r5 = r11.getObject(r1, r12)
            com.google.android.gms.internal.measurement.f4 r12 = r0.D(r2)
            r13 = r6
            com.google.android.gms.internal.measurement.g3 r13 = (com.google.android.gms.internal.measurement.C4605g3) r13
            r13.a(r14, r5, r12)
            goto L698
        L4ef:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            long r12 = r11.getLong(r1, r12)
            r0 = r6
            com.google.android.gms.internal.measurement.g3 r0 = (com.google.android.gms.internal.measurement.C4605g3) r0
            r18 = 1
            long r15 = r12 << r18
            long r12 = r12 >> r19
            long r12 = r12 ^ r15
            com.google.android.gms.internal.measurement.e3$a r0 = r0.f53754a
            r0.C1(r14, r12)
            goto L698
        L50b:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            int r0 = r11.getInt(r1, r12)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            int r12 = r0 << 1
            int r0 = r0 >> 31
            r0 = r0 ^ r12
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.G1(r14, r0)
            goto L698
        L525:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            long r12 = r11.getLong(r1, r12)
            r0 = r6
            com.google.android.gms.internal.measurement.g3 r0 = (com.google.android.gms.internal.measurement.C4605g3) r0
            com.google.android.gms.internal.measurement.e3$a r0 = r0.f53754a
            r0.u1(r14, r12)
            goto L698
        L53a:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            int r0 = r11.getInt(r1, r12)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.t1(r14, r0)
            goto L698
        L54f:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            int r0 = r11.getInt(r1, r12)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.B1(r14, r0)
            goto L698
        L564:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            int r0 = r11.getInt(r1, r12)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.G1(r14, r0)
            goto L698
        L579:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            java.lang.Object r0 = r11.getObject(r1, r12)
            com.google.android.gms.internal.measurement.X2 r0 = (com.google.android.gms.internal.measurement.X2) r0
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.v1(r14, r0)
            goto L698
        L590:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            java.lang.Object r5 = r11.getObject(r1, r12)
            com.google.android.gms.internal.measurement.f4 r12 = r0.D(r2)
            r13 = r6
            com.google.android.gms.internal.measurement.g3 r13 = (com.google.android.gms.internal.measurement.C4605g3) r13
            com.google.android.gms.internal.measurement.T3 r5 = (com.google.android.gms.internal.measurement.T3) r5
            com.google.android.gms.internal.measurement.e3$a r13 = r13.f53754a
            r15 = 2
            r13.F1(r14, r15)
            r14 = r5
            com.google.android.gms.internal.measurement.Q2 r14 = (com.google.android.gms.internal.measurement.Q2) r14
            int r14 = r14.d(r12)
            r13.E1(r14)
            com.google.android.gms.internal.measurement.g3 r13 = r13.f53724b
            r12.f(r5, r13)
            goto L698
        L5bb:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            java.lang.Object r0 = r11.getObject(r1, r12)
            boolean r5 = r0 instanceof java.lang.String
            if (r5 == 0) goto L5d6
            java.lang.String r0 = (java.lang.String) r0
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.w1(r14, r0)
            goto L698
        L5d6:
            com.google.android.gms.internal.measurement.X2 r0 = (com.google.android.gms.internal.measurement.X2) r0
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.v1(r14, r0)
            goto L698
        L5e2:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            boolean r0 = r0.i(r12, r1)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.x1(r14, r0)
            goto L698
        L5f9:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            int r0 = r11.getInt(r1, r12)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.t1(r14, r0)
            goto L698
        L60e:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            long r12 = r11.getLong(r1, r12)
            r0 = r6
            com.google.android.gms.internal.measurement.g3 r0 = (com.google.android.gms.internal.measurement.C4605g3) r0
            com.google.android.gms.internal.measurement.e3$a r0 = r0.f53754a
            r0.u1(r14, r12)
            goto L698
        L623:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            int r0 = r11.getInt(r1, r12)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.B1(r14, r0)
            goto L698
        L637:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            long r12 = r11.getLong(r1, r12)
            r0 = r6
            com.google.android.gms.internal.measurement.g3 r0 = (com.google.android.gms.internal.measurement.C4605g3) r0
            com.google.android.gms.internal.measurement.e3$a r0 = r0.f53754a
            r0.C1(r14, r12)
            goto L698
        L64b:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            long r12 = r11.getLong(r1, r12)
            r0 = r6
            com.google.android.gms.internal.measurement.g3 r0 = (com.google.android.gms.internal.measurement.C4605g3) r0
            com.google.android.gms.internal.measurement.e3$a r0 = r0.f53754a
            r0.C1(r14, r12)
            goto L698
        L65f:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            float r0 = r0.h(r12, r1)
            r5 = r6
            com.google.android.gms.internal.measurement.g3 r5 = (com.google.android.gms.internal.measurement.C4605g3) r5
            com.google.android.gms.internal.measurement.e3$a r5 = r5.f53754a
            r5.getClass()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r5.t1(r14, r0)
            goto L698
        L67c:
            r7 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L698
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            double r12 = r0.a(r12, r1)
            r0 = r6
            com.google.android.gms.internal.measurement.g3 r0 = (com.google.android.gms.internal.measurement.C4605g3) r0
            com.google.android.gms.internal.measurement.e3$a r0 = r0.f53754a
            r0.getClass()
            long r12 = java.lang.Double.doubleToRawLongBits(r12)
            r0.u1(r14, r12)
        L698:
            int r2 = r2 + 3
            r0 = r24
            r7 = r20
            goto L37
        L6a0:
            r20 = r7
            r20.getClass()
            java.lang.Object r0 = r8.getKey()
            com.google.android.gms.internal.measurement.t3$c r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.c) r0
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L6b1:
            r20 = r7
            if (r8 != 0) goto L6be
            r0 = r1
            com.google.android.gms.internal.measurement.t3 r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r0
            com.google.android.gms.internal.measurement.o4 r0 = r0.zzb
            r0.d(r6)
            return
        L6be:
            r20.getClass()
            java.lang.Object r0 = r8.getKey()
            com.google.android.gms.internal.measurement.t3$c r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.c) r0
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void g(T r8, byte[] r9, int r10, int r11, com.google.android.gms.internal.measurement.W2 r12) throws java.io.IOException {
            r7 = this;
            r5 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r12
            r0.k(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final boolean h(com.google.android.gms.internal.measurement.AbstractC4695t3 r12, com.google.android.gms.internal.measurement.AbstractC4695t3 r13) {
            r11 = this;
            int[] r0 = r11.f53636a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            r4 = 1
            if (r3 >= r1) goto L1ea
            int r5 = r11.v(r3)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r5 & r6
            long r7 = (long) r7
            r9 = 267386880(0xff00000, float:2.3665827E-29)
            r5 = r5 & r9
            int r5 = r5 >>> 20
            switch(r5) {
                case 0: goto L1c5;
                case 1: goto L1a9;
                case 2: goto L193;
                case 3: goto L17d;
                case 4: goto L169;
                case 5: goto L153;
                case 6: goto L13f;
                case 7: goto L12b;
                case 8: goto L115;
                case 9: goto Lff;
                case 10: goto Le9;
                case 11: goto Ld5;
                case 12: goto Lc1;
                case 13: goto Lad;
                case 14: goto L98;
                case 15: goto L85;
                case 16: goto L70;
                case 17: goto L5b;
                case 18: goto L4d;
                case 19: goto L4d;
                case 20: goto L4d;
                case 21: goto L4d;
                case 22: goto L4d;
                case 23: goto L4d;
                case 24: goto L4d;
                case 25: goto L4d;
                case 26: goto L4d;
                case 27: goto L4d;
                case 28: goto L4d;
                case 29: goto L4d;
                case 30: goto L4d;
                case 31: goto L4d;
                case 32: goto L4d;
                case 33: goto L4d;
                case 34: goto L4d;
                case 35: goto L4d;
                case 36: goto L4d;
                case 37: goto L4d;
                case 38: goto L4d;
                case 39: goto L4d;
                case 40: goto L4d;
                case 41: goto L4d;
                case 42: goto L4d;
                case 43: goto L4d;
                case 44: goto L4d;
                case 45: goto L4d;
                case 46: goto L4d;
                case 47: goto L4d;
                case 48: goto L4d;
                case 49: goto L4d;
                case 50: goto L3f;
                case 51: goto L1c;
                case 52: goto L1c;
                case 53: goto L1c;
                case 54: goto L1c;
                case 55: goto L1c;
                case 56: goto L1c;
                case 57: goto L1c;
                case 58: goto L1c;
                case 59: goto L1c;
                case 60: goto L1c;
                case 61: goto L1c;
                case 62: goto L1c;
                case 63: goto L1c;
                case 64: goto L1c;
                case 65: goto L1c;
                case 66: goto L1c;
                case 67: goto L1c;
                case 68: goto L1c;
                default: goto L1a;
            }
        L1a:
            goto L1e3
        L1c:
            int r5 = r3 + 2
            r5 = r0[r5]
            r5 = r5 & r6
            long r5 = (long) r5
            com.google.android.gms.internal.measurement.q4$b r9 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r10 = r9.j(r5, r12)
            int r5 = r9.j(r5, r13)
            if (r10 != r5) goto L3c
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            boolean r5 = com.google.android.gms.internal.measurement.C4613h4.d(r5, r6)
            if (r5 != 0) goto L1e3
        L3c:
            r4 = r2
            goto L1e3
        L3f:
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            boolean r4 = com.google.android.gms.internal.measurement.C4613h4.d(r4, r5)
            goto L1e3
        L4d:
            java.lang.Object r4 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            boolean r4 = com.google.android.gms.internal.measurement.C4613h4.d(r4, r5)
            goto L1e3
        L5b:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            boolean r5 = com.google.android.gms.internal.measurement.C4613h4.d(r5, r6)
            if (r5 != 0) goto L1e3
            goto L3c
        L70:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r12)
            long r5 = r5.k(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 == 0) goto L1e3
            goto L3c
        L85:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r5.j(r7, r12)
            int r5 = r5.j(r7, r13)
            if (r6 == r5) goto L1e3
            goto L3c
        L98:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r12)
            long r5 = r5.k(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 == 0) goto L1e3
            goto L3c
        Lad:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r5.j(r7, r12)
            int r5 = r5.j(r7, r13)
            if (r6 == r5) goto L1e3
            goto L3c
        Lc1:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r5.j(r7, r12)
            int r5 = r5.j(r7, r13)
            if (r6 == r5) goto L1e3
            goto L3c
        Ld5:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r5.j(r7, r12)
            int r5 = r5.j(r7, r13)
            if (r6 == r5) goto L1e3
            goto L3c
        Le9:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            boolean r5 = com.google.android.gms.internal.measurement.C4613h4.d(r5, r6)
            if (r5 != 0) goto L1e3
            goto L3c
        Lff:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            boolean r5 = com.google.android.gms.internal.measurement.C4613h4.d(r5, r6)
            if (r5 != 0) goto L1e3
            goto L3c
        L115:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            java.lang.Object r5 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            boolean r5 = com.google.android.gms.internal.measurement.C4613h4.d(r5, r6)
            if (r5 != 0) goto L1e3
            goto L3c
        L12b:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            boolean r6 = r5.i(r7, r12)
            boolean r5 = r5.i(r7, r13)
            if (r6 == r5) goto L1e3
            goto L3c
        L13f:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r5.j(r7, r12)
            int r5 = r5.j(r7, r13)
            if (r6 == r5) goto L1e3
            goto L3c
        L153:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r12)
            long r5 = r5.k(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 == 0) goto L1e3
            goto L3c
        L169:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r5.j(r7, r12)
            int r5 = r5.j(r7, r13)
            if (r6 == r5) goto L1e3
            goto L3c
        L17d:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r12)
            long r5 = r5.k(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 == 0) goto L1e3
            goto L3c
        L193:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r12)
            long r5 = r5.k(r7, r13)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 == 0) goto L1e3
            goto L3c
        L1a9:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            float r6 = r5.h(r7, r12)
            int r6 = java.lang.Float.floatToIntBits(r6)
            float r5 = r5.h(r7, r13)
            int r5 = java.lang.Float.floatToIntBits(r5)
            if (r6 == r5) goto L1e3
            goto L3c
        L1c5:
            boolean r5 = r11.A(r12, r13, r3)
            if (r5 == 0) goto L3c
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            double r9 = r5.a(r7, r12)
            long r9 = java.lang.Double.doubleToLongBits(r9)
            double r5 = r5.a(r7, r13)
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 == 0) goto L1e3
            goto L3c
        L1e3:
            if (r4 != 0) goto L1e6
            goto L1f4
        L1e6:
            int r3 = r3 + 3
            goto L5
        L1ea:
            com.google.android.gms.internal.measurement.o4 r0 = r12.zzb
            com.google.android.gms.internal.measurement.o4 r1 = r13.zzb
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1f5
        L1f4:
            return r2
        L1f5:
            boolean r0 = r11.f53641f
            if (r0 == 0) goto L20e
            com.google.android.gms.internal.measurement.k3 r11 = r11.f53645j
            r11.getClass()
            com.google.android.gms.internal.measurement.t3$d r12 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r12
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r12 = r12.zzc
            r11.getClass()
            com.google.android.gms.internal.measurement.t3$d r13 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r13
            com.google.android.gms.internal.measurement.m3<com.google.android.gms.internal.measurement.t3$c> r11 = r13.zzc
            boolean r11 = r12.equals(r11)
            return r11
        L20e:
            return r4
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4599f4
    public final void i(T r12, T r13) {
            r11 = this;
            boolean r0 = F(r12)
            if (r0 == 0) goto L228
            r13.getClass()
            r0 = 0
        La:
            int[] r1 = r11.f53636a
            int r2 = r1.length
            if (r0 >= r2) goto L21a
            int r2 = r11.v(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r2 & r3
            long r7 = (long) r4
            r4 = r1[r0]
            r5 = 267386880(0xff00000, float:2.3665827E-29)
            r2 = r2 & r5
            int r2 = r2 >>> 20
            switch(r2) {
                case 0: goto L202;
                case 1: goto L1ee;
                case 2: goto L1da;
                case 3: goto L1c6;
                case 4: goto L1b2;
                case 5: goto L19e;
                case 6: goto L189;
                case 7: goto L174;
                case 8: goto L161;
                case 9: goto L15b;
                case 10: goto L148;
                case 11: goto L133;
                case 12: goto L11e;
                case 13: goto L109;
                case 14: goto Lf4;
                case 15: goto Ldf;
                case 16: goto Lca;
                case 17: goto Lc5;
                case 18: goto L97;
                case 19: goto L97;
                case 20: goto L97;
                case 21: goto L97;
                case 22: goto L97;
                case 23: goto L97;
                case 24: goto L97;
                case 25: goto L97;
                case 26: goto L97;
                case 27: goto L97;
                case 28: goto L97;
                case 29: goto L97;
                case 30: goto L97;
                case 31: goto L97;
                case 32: goto L97;
                case 33: goto L97;
                case 34: goto L97;
                case 35: goto L97;
                case 36: goto L97;
                case 37: goto L97;
                case 38: goto L97;
                case 39: goto L97;
                case 40: goto L97;
                case 41: goto L97;
                case 42: goto L97;
                case 43: goto L97;
                case 44: goto L97;
                case 45: goto L97;
                case 46: goto L97;
                case 47: goto L97;
                case 48: goto L97;
                case 49: goto L97;
                case 50: goto L5c;
                case 51: goto L45;
                case 52: goto L45;
                case 53: goto L45;
                case 54: goto L45;
                case 55: goto L45;
                case 56: goto L45;
                case 57: goto L45;
                case 58: goto L45;
                case 59: goto L45;
                case 60: goto L41;
                case 61: goto L2a;
                case 62: goto L2a;
                case 63: goto L2a;
                case 64: goto L2a;
                case 65: goto L2a;
                case 66: goto L2a;
                case 67: goto L2a;
                case 68: goto L26;
                default: goto L23;
            }
        L23:
            r6 = r12
            goto L215
        L26:
            r11.u(r12, r0, r13)
            goto L23
        L2a:
            boolean r2 = r11.y(r4, r0, r13)
            if (r2 == 0) goto L23
            java.lang.Object r2 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.c(r7, r12, r2)
            int r2 = r0 + 2
            r1 = r1[r2]
            r1 = r1 & r3
            long r1 = (long) r1
            com.google.android.gms.internal.measurement.C4676q4.b(r4, r1, r12)
            goto L23
        L41:
            r11.u(r12, r0, r13)
            goto L23
        L45:
            boolean r2 = r11.y(r4, r0, r13)
            if (r2 == 0) goto L23
            java.lang.Object r2 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.c(r7, r12, r2)
            int r2 = r0 + 2
            r1 = r1[r2]
            r1 = r1 & r3
            long r1 = (long) r1
            com.google.android.gms.internal.measurement.C4676q4.b(r4, r1, r12)
            goto L23
        L5c:
            java.lang.Object r1 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            java.lang.Object r2 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            com.google.android.gms.internal.measurement.Q3 r1 = (com.google.android.gms.internal.measurement.Q3) r1
            com.google.android.gms.internal.measurement.Q3 r2 = (com.google.android.gms.internal.measurement.Q3) r2
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L93
            boolean r3 = r1.f53585a
            if (r3 != 0) goto L87
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L7e
            com.google.android.gms.internal.measurement.Q3 r1 = new com.google.android.gms.internal.measurement.Q3
            r1.<init>()
            goto L87
        L7e:
            com.google.android.gms.internal.measurement.Q3 r3 = new com.google.android.gms.internal.measurement.Q3
            r3.<init>(r1)
            r1 = 1
            r3.f53585a = r1
            r1 = r3
        L87:
            r1.b()
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L93
            r1.putAll(r2)
        L93:
            com.google.android.gms.internal.measurement.C4676q4.c(r7, r12, r1)
            goto L23
        L97:
            java.lang.Object r1 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r12)
            com.google.android.gms.internal.measurement.C3 r1 = (com.google.android.gms.internal.measurement.C3) r1
            java.lang.Object r2 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            com.google.android.gms.internal.measurement.C3 r2 = (com.google.android.gms.internal.measurement.C3) r2
            int r3 = r1.size()
            int r4 = r2.size()
            if (r3 <= 0) goto Lbd
            if (r4 <= 0) goto Lbd
            boolean r5 = r1.c()
            if (r5 != 0) goto Lba
            int r4 = r4 + r3
            com.google.android.gms.internal.measurement.C3 r1 = r1.l(r4)
        Lba:
            r1.addAll(r2)
        Lbd:
            if (r3 <= 0) goto Lc0
            r2 = r1
        Lc0:
            com.google.android.gms.internal.measurement.C4676q4.c(r7, r12, r2)
            goto L23
        Lc5:
            r11.r(r12, r13, r0)
            goto L23
        Lca:
            boolean r1 = r11.z(r0, r13)
            if (r1 == 0) goto L23
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r13)
            r6 = r12
            r5.f(r6, r7, r9)
            r11.t(r0, r6)
            goto L215
        Ldf:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r12 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r12 = r12.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.b(r12, r7, r6)
            r11.t(r0, r6)
            goto L215
        Lf4:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r13)
            r5.f(r6, r7, r9)
            r11.t(r0, r6)
            goto L215
        L109:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r12 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r12 = r12.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.b(r12, r7, r6)
            r11.t(r0, r6)
            goto L215
        L11e:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r12 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r12 = r12.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.b(r12, r7, r6)
            r11.t(r0, r6)
            goto L215
        L133:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r12 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r12 = r12.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.b(r12, r7, r6)
            r11.t(r0, r6)
            goto L215
        L148:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            java.lang.Object r12 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.c(r7, r6, r12)
            r11.t(r0, r6)
            goto L215
        L15b:
            r6 = r12
            r11.r(r6, r13, r0)
            goto L215
        L161:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            java.lang.Object r12 = com.google.android.gms.internal.measurement.C4676q4.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.c(r7, r6, r12)
            r11.t(r0, r6)
            goto L215
        L174:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r12 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            boolean r1 = r12.i(r7, r13)
            r12.g(r1, r7, r6)
            r11.t(r0, r6)
            goto L215
        L189:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r12 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r12 = r12.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.b(r12, r7, r6)
            r11.t(r0, r6)
            goto L215
        L19e:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r13)
            r5.f(r6, r7, r9)
            r11.t(r0, r6)
            goto L215
        L1b2:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r12 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r12 = r12.j(r7, r13)
            com.google.android.gms.internal.measurement.C4676q4.b(r12, r7, r6)
            r11.t(r0, r6)
            goto L215
        L1c6:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r13)
            r5.f(r6, r7, r9)
            r11.t(r0, r6)
            goto L215
        L1da:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r9 = r5.k(r7, r13)
            r5.f(r6, r7, r9)
            r11.t(r0, r6)
            goto L215
        L1ee:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r12 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            float r1 = r12.h(r7, r13)
            r12.e(r6, r7, r1)
            r11.t(r0, r6)
            goto L215
        L202:
            r6 = r12
            boolean r12 = r11.z(r0, r13)
            if (r12 == 0) goto L215
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            double r9 = r5.a(r7, r13)
            r5.d(r6, r7, r9)
            r11.t(r0, r6)
        L215:
            int r0 = r0 + 3
            r12 = r6
            goto La
        L21a:
            r6 = r12
            com.google.android.gms.internal.measurement.C4613h4.c(r6, r13)
            boolean r12 = r11.f53641f
            if (r12 == 0) goto L227
            com.google.android.gms.internal.measurement.k3 r11 = r11.f53645j
            com.google.android.gms.internal.measurement.C4613h4.b(r11, r6, r13)
        L227:
            return
        L228:
            r6 = r12
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = java.lang.String.valueOf(r6)
            java.lang.String r13 = "Mutating immutable message: "
            java.lang.String r12 = r13.concat(r12)
            r11.<init>(r12)
            throw r11
    }

    public final int j(int r5, int r6) {
            r4 = this;
            int[] r4 = r4.f53636a
            int r0 = r4.length
            int r0 = r0 / 3
            int r0 = r0 + (-1)
        L7:
            if (r6 > r0) goto L1c
            int r1 = r0 + r6
            int r1 = r1 >>> 1
            int r2 = r1 * 3
            r3 = r4[r2]
            if (r5 != r3) goto L14
            return r2
        L14:
            if (r5 >= r3) goto L19
            int r0 = r1 + (-1)
            goto L7
        L19:
            int r6 = r1 + 1
            goto L7
        L1c:
            r4 = -1
            return r4
    }

    public final int k(T r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.measurement.W2 r37) throws java.io.IOException {
            r31 = this;
            r0 = r31
            r2 = r32
            r3 = r33
            r5 = r35
            r6 = r37
            boolean r1 = F(r2)
            if (r1 == 0) goto L1064
            sun.misc.Unsafe r1 = com.google.android.gms.internal.measurement.W3.l
            r4 = r34
            r7 = -1
            r8 = 0
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r14 = 0
            r15 = 0
        L1b:
            r16 = 1048575(0xfffff, float:1.469367E-39)
        L1e:
            int[] r12 = r0.f53636a
            if (r4 >= r5) goto L100c
            int r15 = r4 + 1
            r4 = r3[r4]
            if (r4 >= 0) goto L2e
            int r15 = com.google.android.gms.internal.measurement.T2.d(r4, r3, r15, r6)
            int r4 = r6.f53630a
        L2e:
            r30 = r15
            r15 = r4
            r4 = r30
            int r13 = r15 >>> 3
            r11 = r15 & 7
            r34 = 3
            int r3 = r0.f53639d
            r19 = r4
            int r4 = r0.f53638c
            if (r13 <= r7) goto L4f
            int r8 = r8 / 3
            if (r13 < r4) goto L4c
            if (r13 > r3) goto L4c
            int r3 = r0.j(r13, r8)
            goto L4d
        L4c:
            r3 = -1
        L4d:
            r4 = -1
            goto L5c
        L4f:
            if (r13 < r4) goto L59
            if (r13 > r3) goto L59
            r3 = 0
            int r4 = r0.j(r13, r3)
            goto L5a
        L59:
            r4 = -1
        L5a:
            r3 = r4
            goto L4d
        L5c:
            if (r3 != r4) goto L74
            r3 = r33
            r10 = r36
            r28 = r1
            r17 = r4
            r20 = r9
            r1 = r15
            r4 = r19
            r8 = 0
            r18 = 0
            r9 = r6
            r19 = r12
            r12 = r2
            goto Lf92
        L74:
            int r7 = r3 + 1
            r7 = r12[r7]
            r8 = 267386880(0xff00000, float:2.3665827E-29)
            r8 = r8 & r7
            int r8 = r8 >>> 20
            r4 = r7 & r16
            long r4 = (long) r4
            r20 = r4
            java.lang.String r4 = ""
            r23 = 1
            r5 = 17
            r24 = 536870912(0x20000000, float:1.0842022E-19)
            r25 = 0
            if (r8 > r5) goto L562
            int r5 = r3 + 2
            r5 = r12[r5]
            int r27 = r5 >>> 20
            int r27 = r23 << r27
            r5 = r5 & r16
            if (r5 == r9) goto Lb4
            r6 = r16
            r28 = r7
            if (r9 == r6) goto La7
            long r6 = (long) r9
            r1.putInt(r2, r6, r14)
            r6 = 1048575(0xfffff, float:1.469367E-39)
        La7:
            if (r5 != r6) goto Lab
            r6 = 0
            goto Lb0
        Lab:
            long r6 = (long) r5
            int r6 = r1.getInt(r2, r6)
        Lb0:
            r14 = r5
            r29 = r6
            goto Lb9
        Lb4:
            r28 = r7
            r29 = r14
            r14 = r9
        Lb9:
            switch(r8) {
                case 0: goto L51f;
                case 1: goto L4f1;
                case 2: goto L4c5;
                case 3: goto L4c5;
                case 4: goto L495;
                case 5: goto L45a;
                case 6: goto L438;
                case 7: goto L40d;
                case 8: goto L22a;
                case 9: goto L1d7;
                case 10: goto L1bc;
                case 11: goto L495;
                case 12: goto L176;
                case 13: goto L438;
                case 14: goto L45a;
                case 15: goto L150;
                case 16: goto L117;
                case 17: goto Ld1;
                default: goto Lbc;
            }
        Lbc:
            r34 = r19
            r19 = r12
            r12 = r34
            r7 = r33
            r9 = r37
            r20 = r3
            r34 = r14
            r8 = 0
            r17 = -1
        Lcd:
            r14 = r1
        Lce:
            r1 = r2
            goto L550
        Ld1:
            r4 = r34
            if (r11 != r4) goto L105
            java.lang.Object r4 = r0.n(r3, r2)
            int r5 = r13 << 3
            r8 = r5 | 4
            r5 = r4
            com.google.android.gms.internal.measurement.f4 r4 = r0.D(r3)
            r7 = r35
            r9 = r37
            r11 = r3
            r3 = r5
            r6 = r19
            r17 = -1
            r5 = r33
            int r4 = com.google.android.gms.internal.measurement.T2.e(r3, r4, r5, r6, r7, r8, r9)
            r7 = r5
            r0.q(r2, r11, r3)
            r3 = r29 | r27
            r5 = r35
            r6 = r9
            r8 = r11
        Lfc:
            r9 = r14
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r14 = r3
            r3 = r7
            r7 = r13
            goto L1e
        L105:
            r17 = -1
            r34 = r19
            r19 = r12
            r12 = r34
            r7 = r33
            r9 = r37
            r20 = r3
            r34 = r14
            r8 = 0
            goto Lcd
        L117:
            r7 = r33
            r9 = r37
            r8 = r3
            r4 = r19
            r17 = -1
            if (r11 != 0) goto L140
            int r11 = com.google.android.gms.internal.measurement.T2.k(r7, r4, r9)
            long r3 = r9.f53631b
            long r5 = com.google.android.gms.internal.measurement.AbstractC4584d3.b(r3)
            r3 = r20
            r1.putLong(r2, r3, r5)
            r30 = r2
            r2 = r1
            r1 = r30
            r3 = r29 | r27
            r4 = r2
            r2 = r1
            r1 = r4
            r5 = r35
            r6 = r9
            r4 = r11
            goto Lfc
        L140:
            r30 = r2
            r2 = r1
            r1 = r30
        L145:
            r20 = r8
            r19 = r12
            r34 = r14
            r8 = 0
            r14 = r2
            r12 = r4
            goto L550
        L150:
            r4 = r2
            r2 = r1
            r1 = r4
            r7 = r33
            r9 = r37
            r8 = r3
            r4 = r19
            r5 = r20
            r17 = -1
            if (r11 != 0) goto L145
            int r4 = com.google.android.gms.internal.measurement.T2.j(r7, r4, r9)
            int r3 = r9.f53630a
            int r3 = com.google.android.gms.internal.measurement.AbstractC4584d3.a(r3)
            r2.putInt(r1, r5, r3)
        L16d:
            r3 = r29 | r27
            r5 = r2
            r2 = r1
            r1 = r5
            r5 = r35
            r6 = r9
            goto Lfc
        L176:
            r4 = r2
            r2 = r1
            r1 = r4
            r7 = r33
            r9 = r37
            r8 = r3
            r4 = r19
            r5 = r20
            r17 = -1
            if (r11 != 0) goto L145
            int r4 = com.google.android.gms.internal.measurement.T2.j(r7, r4, r9)
            int r3 = r9.f53630a
            com.google.android.gms.internal.measurement.x3 r11 = r0.C(r8)
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            r12 = r28 & r12
            if (r12 == 0) goto L1b8
            if (r11 == 0) goto L1b8
            boolean r11 = r11.l(r3)
            if (r11 == 0) goto L19f
            goto L1b8
        L19f:
            com.google.android.gms.internal.measurement.o4 r5 = x(r1)
            long r11 = (long) r3
            java.lang.Long r3 = java.lang.Long.valueOf(r11)
            r5.c(r15, r3)
            r3 = r2
            r2 = r1
            r1 = r3
            r5 = r35
            r3 = r7
            r6 = r9
            r7 = r13
            r9 = r14
            r14 = r29
            goto L1b
        L1b8:
            r2.putInt(r1, r5, r3)
            goto L16d
        L1bc:
            r4 = r2
            r2 = r1
            r1 = r4
            r7 = r33
            r9 = r37
            r8 = r3
            r4 = r19
            r5 = r20
            r3 = 2
            r17 = -1
            if (r11 != r3) goto L145
            int r4 = com.google.android.gms.internal.measurement.T2.g(r7, r4, r9)
            java.lang.Object r3 = r9.f53632c
            r2.putObject(r1, r5, r3)
            goto L16d
        L1d7:
            r4 = r2
            r2 = r1
            r1 = r4
            r7 = r33
            r9 = r37
            r8 = r3
            r4 = r19
            r3 = 2
            r17 = -1
            if (r11 != r3) goto L20f
            r3 = r1
            java.lang.Object r1 = r0.n(r8, r3)
            r5 = r2
            com.google.android.gms.internal.measurement.f4 r2 = r0.D(r8)
            r6 = r7
            r7 = r3
            r3 = r6
            r6 = r9
            r9 = r5
            r5 = r35
            int r4 = com.google.android.gms.internal.measurement.T2.f(r1, r2, r3, r4, r5, r6)
            r2 = r3
            r3 = r1
            r1 = r2
            r2 = r6
            r0.q(r7, r8, r3)
            r3 = r29 | r27
            r5 = r3
            r3 = r1
            r1 = r9
            r9 = r14
            r14 = r5
            r5 = r35
            r2 = r7
            r7 = r13
            goto L1b
        L20f:
            r30 = r7
            r7 = r1
            r1 = r30
            r30 = r9
            r9 = r2
            r2 = r30
            r34 = r7
            r7 = r1
            r1 = r34
            r20 = r8
            r19 = r12
            r34 = r14
            r8 = 0
            r12 = r4
        L226:
            r14 = r9
            r9 = r2
            goto L550
        L22a:
            r5 = r19
            r19 = r12
            r12 = r5
            r9 = r1
            r7 = r2
            r8 = r3
            r5 = r20
            r3 = 2
            r17 = -1
            r1 = r33
            r2 = r37
            if (r11 != r3) goto L403
            r3 = r28 & r24
            if (r3 == 0) goto L3ca
            int r3 = com.google.android.gms.internal.measurement.T2.j(r1, r12, r2)
            int r11 = r2.f53630a
            if (r11 < 0) goto L3c5
            if (r11 != 0) goto L254
            r2.f53632c = r4
            r20 = r8
            r34 = r14
            r8 = 0
            goto L3a6
        L254:
            com.google.android.gms.internal.measurement.t4 r4 = com.google.android.gms.internal.measurement.C4689s4.f53878a
            r4.getClass()
            r4 = r3 | r11
            int r12 = r1.length
            int r12 = r12 - r3
            int r12 = r12 - r11
            r4 = r4 | r12
            if (r4 < 0) goto L3a8
            int r4 = r3 + r11
            char[] r11 = new char[r11]
            r12 = 0
        L266:
            r19 = r3
            if (r3 >= r4) goto L27a
            r3 = r1[r19]
            if (r3 < 0) goto L27a
            int r19 = r19 + 1
            int r20 = r12 + 1
            char r3 = (char) r3
            r11[r12] = r3
            r3 = r19
            r12 = r20
            goto L266
        L27a:
            r3 = r19
        L27c:
            if (r3 >= r4) goto L396
            r19 = r3
            int r3 = r19 + 1
            r20 = r8
            r8 = r1[r19]
            if (r8 < 0) goto L2a5
            int r19 = r12 + 1
            char r8 = (char) r8
            r11[r12] = r8
        L28d:
            if (r3 >= r4) goto L29d
            r8 = r1[r3]
            if (r8 < 0) goto L29d
            int r3 = r3 + 1
            int r12 = r19 + 1
            char r8 = (char) r8
            r11[r19] = r8
            r19 = r12
            goto L28d
        L29d:
            r23 = r4
            r34 = r14
            r12 = r19
            goto L387
        L2a5:
            r34 = r14
            r14 = -32
            if (r8 >= r14) goto L2db
            if (r3 >= r4) goto L2d6
            int r14 = r19 + 2
            r3 = r1[r3]
            int r19 = r12 + 1
            r21 = r3
            r3 = -62
            if (r8 < r3) goto L2d1
            boolean r3 = p378s7.x.g(r21)
            if (r3 != 0) goto L2d1
            r3 = r8 & 31
            int r3 = r3 << 6
            r8 = r21 & 63
            r3 = r3 | r8
            char r3 = (char) r3
            r11[r12] = r3
            r3 = r14
            r12 = r19
            r8 = r20
            r14 = r34
            goto L27c
        L2d1:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        L2d6:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        L2db:
            r14 = -16
            if (r8 >= r14) goto L330
            int r14 = r4 + (-1)
            if (r3 >= r14) goto L32b
            int r14 = r19 + 2
            r3 = r1[r3]
            int r19 = r19 + 3
            r14 = r1[r14]
            int r22 = r12 + 1
            boolean r23 = p378s7.x.g(r3)
            if (r23 != 0) goto L326
            r23 = r4
            r4 = -96
            r24 = r14
            r14 = -32
            if (r8 != r14) goto L2ff
            if (r3 < r4) goto L326
        L2ff:
            r14 = -19
            if (r8 != r14) goto L305
            if (r3 >= r4) goto L326
        L305:
            boolean r4 = p378s7.x.g(r24)
            if (r4 != 0) goto L326
            r4 = r8 & 15
            int r4 = r4 << 12
            r3 = r3 & 63
            int r3 = r3 << 6
            r3 = r3 | r4
            r4 = r24 & 63
            r3 = r3 | r4
            char r3 = (char) r3
            r11[r12] = r3
            r14 = r34
            r3 = r19
            r8 = r20
            r12 = r22
        L322:
            r4 = r23
            goto L27c
        L326:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        L32b:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        L330:
            r23 = r4
            int r4 = r23 + (-2)
            if (r3 >= r4) goto L391
            int r4 = r19 + 2
            r3 = r1[r3]
            int r14 = r19 + 3
            r4 = r1[r4]
            int r19 = r19 + 4
            r14 = r1[r14]
            int r21 = r12 + 1
            boolean r22 = p378s7.x.g(r3)
            if (r22 != 0) goto L38c
            int r22 = r8 << 28
            int r24 = r3 + 112
            int r24 = r24 + r22
            int r22 = r24 >> 30
            if (r22 != 0) goto L38c
            boolean r22 = p378s7.x.g(r4)
            if (r22 != 0) goto L38c
            boolean r22 = p378s7.x.g(r14)
            if (r22 != 0) goto L38c
            r8 = r8 & 7
            int r8 = r8 << 18
            r3 = r3 & 63
            int r3 = r3 << 12
            r3 = r3 | r8
            r4 = r4 & 63
            int r4 = r4 << 6
            r3 = r3 | r4
            r4 = r14 & 63
            r3 = r3 | r4
            int r4 = r3 >>> 10
            r8 = 55232(0xd7c0, float:7.7397E-41)
            int r4 = r4 + r8
            char r4 = (char) r4
            r11[r12] = r4
            r3 = r3 & 1023(0x3ff, float:1.434E-42)
            r4 = 56320(0xdc00, float:7.8921E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            r11[r21] = r3
            int r12 = r12 + 2
            r3 = r19
        L387:
            r14 = r34
            r8 = r20
            goto L322
        L38c:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        L391:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        L396:
            r23 = r4
            r20 = r8
            r34 = r14
            java.lang.String r3 = new java.lang.String
            r8 = 0
            r3.<init>(r11, r8, r12)
            r2.f53632c = r3
            r3 = r23
        L3a6:
            r4 = r3
            goto L3e7
        L3a8:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            int r1 = r1.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r2 = "buffer length=%d, index=%d, size=%d"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.<init>(r1)
            throw r0
        L3c5:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()
            throw r0
        L3ca:
            r20 = r8
            r34 = r14
            r8 = 0
            int r3 = com.google.android.gms.internal.measurement.T2.j(r1, r12, r2)
            int r11 = r2.f53630a
            if (r11 < 0) goto L3fe
            if (r11 != 0) goto L3dc
            r2.f53632c = r4
            goto L3a6
        L3dc:
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r12 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r4.<init>(r1, r3, r11, r12)
            r2.f53632c = r4
            int r3 = r3 + r11
            goto L3a6
        L3e7:
            java.lang.Object r3 = r2.f53632c
            r9.putObject(r7, r5, r3)
        L3ec:
            r14 = r29 | r27
            r5 = r35
            r3 = r1
            r6 = r2
            r2 = r7
            r1 = r9
        L3f4:
            r7 = r13
            r8 = r20
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r34
            goto L1e
        L3fe:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()
            throw r0
        L403:
            r20 = r8
            r34 = r14
            r8 = 0
        L408:
            r14 = r7
            r7 = r1
            r1 = r14
            goto L226
        L40d:
            r34 = r19
            r19 = r12
            r12 = r34
            r9 = r1
            r7 = r2
            r34 = r14
            r5 = r20
            r8 = 0
            r17 = -1
            r1 = r33
            r2 = r37
            r20 = r3
            if (r11 != 0) goto L408
            int r4 = com.google.android.gms.internal.measurement.T2.k(r1, r12, r2)
            long r11 = r2.f53631b
            int r3 = (r11 > r25 ? 1 : (r11 == r25 ? 0 : -1))
            if (r3 == 0) goto L431
            r3 = r23
            goto L432
        L431:
            r3 = r8
        L432:
            com.google.android.gms.internal.measurement.q4$b r11 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            r11.g(r3, r5, r7)
            goto L3ec
        L438:
            r34 = r19
            r19 = r12
            r12 = r34
            r9 = r1
            r7 = r2
            r34 = r14
            r5 = r20
            r8 = 0
            r17 = -1
            r1 = r33
            r2 = r37
            r20 = r3
            r3 = 5
            if (r11 != r3) goto L408
            int r3 = com.google.android.gms.internal.measurement.T2.i(r12, r1)
            r9.putInt(r7, r5, r3)
            int r4 = r12 + 4
            goto L3ec
        L45a:
            r34 = r19
            r19 = r12
            r12 = r34
            r9 = r1
            r7 = r2
            r34 = r14
            r5 = r20
            r8 = 0
            r17 = -1
            r1 = r33
            r2 = r37
            r20 = r3
            r3 = r23
            if (r11 != r3) goto L48c
            r3 = r5
            long r5 = com.google.android.gms.internal.measurement.T2.l(r12, r1)
            r30 = r7
            r7 = r1
            r1 = r9
            r9 = r2
            r2 = r30
            r1.putLong(r2, r3, r5)
            int r4 = r12 + 8
            r14 = r29 | r27
        L486:
            r5 = r35
            r3 = r7
            r6 = r9
            goto L3f4
        L48c:
            r30 = r7
            r7 = r1
            r1 = r9
            r9 = r2
            r2 = r30
            goto Lcd
        L495:
            r7 = r20
            r20 = r3
            r3 = r7
            r34 = r19
            r19 = r12
            r12 = r34
            r7 = r33
            r9 = r37
            r34 = r14
            r8 = 0
            r17 = -1
            if (r11 != 0) goto Lcd
            int r5 = com.google.android.gms.internal.measurement.T2.j(r7, r12, r9)
            int r6 = r9.f53630a
            r1.putInt(r2, r3, r6)
            r14 = r29 | r27
            r4 = r5
            r3 = r7
            r6 = r9
            r7 = r13
            r8 = r20
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r34
            r5 = r35
            goto L1e
        L4c5:
            r7 = r20
            r20 = r3
            r3 = r7
            r34 = r19
            r19 = r12
            r12 = r34
            r7 = r33
            r9 = r37
            r34 = r14
            r8 = 0
            r17 = -1
            if (r11 != 0) goto Lcd
            int r11 = com.google.android.gms.internal.measurement.T2.k(r7, r12, r9)
            long r5 = r9.f53631b
            r1.putLong(r2, r3, r5)
            r14 = r1
            r1 = r29 | r27
            r3 = r14
            r14 = r1
            r1 = r3
            r5 = r35
            r3 = r7
            r6 = r9
            r4 = r11
            goto L3f4
        L4f1:
            r7 = r20
            r20 = r3
            r3 = r7
            r34 = r19
            r19 = r12
            r12 = r34
            r7 = r33
            r9 = r37
            r34 = r14
            r8 = 0
            r17 = -1
            r14 = r1
            r1 = 5
            if (r11 != r1) goto Lce
            int r1 = com.google.android.gms.internal.measurement.T2.i(r12, r7)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            r5.e(r2, r3, r1)
            int r4 = r12 + 4
            r1 = r29 | r27
            r3 = r14
            r14 = r1
            r1 = r3
            goto L486
        L51f:
            r7 = r20
            r20 = r3
            r3 = r7
            r34 = r19
            r19 = r12
            r12 = r34
            r7 = r33
            r9 = r37
            r34 = r14
            r8 = 0
            r17 = -1
            r14 = r1
            r1 = r23
            if (r11 != r1) goto Lce
            long r5 = com.google.android.gms.internal.measurement.T2.l(r12, r7)
            double r5 = java.lang.Double.longBitsToDouble(r5)
            com.google.android.gms.internal.measurement.q4$b r1 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            r1.d(r2, r3, r5)
            r1 = r2
            int r4 = r12 + 8
            r2 = r29 | r27
            r3 = r2
            r2 = r1
            r1 = r14
            r14 = r3
            goto L486
        L550:
            r10 = r36
            r3 = r7
            r18 = r8
            r4 = r12
            r28 = r14
            r8 = r20
            r14 = r29
            r20 = r34
            r12 = r1
            r1 = r15
            goto Lf92
        L562:
            r5 = r2
            r2 = r1
            r1 = r5
            r5 = r19
            r19 = r12
            r12 = r5
            r28 = r7
            r5 = r20
            r17 = -1
            r18 = 0
            r7 = 27
            r20 = r9
            if (r8 != r7) goto L5cd
            r7 = 2
            if (r11 != r7) goto L5bc
            java.lang.Object r4 = r2.getObject(r1, r5)
            com.google.android.gms.internal.measurement.C3 r4 = (com.google.android.gms.internal.measurement.C3) r4
            boolean r7 = r4.c()
            if (r7 != 0) goto L599
            int r7 = r4.size()
            if (r7 != 0) goto L590
            r9 = 10
            goto L592
        L590:
            int r9 = r7 << 1
        L592:
            com.google.android.gms.internal.measurement.C3 r4 = r4.l(r9)
            r2.putObject(r1, r5, r4)
        L599:
            r6 = r4
            com.google.android.gms.internal.measurement.f4 r1 = r0.D(r3)
            r4 = r15
            r15 = r2
            r2 = r4
            r5 = r35
            r7 = r37
            r11 = r3
            r4 = r12
            r12 = r32
            r3 = r33
            int r4 = com.google.android.gms.internal.measurement.T2.h(r1, r2, r3, r4, r5, r6, r7)
            r1 = r2
            r2 = r15
            r15 = r1
            r1 = r2
            r6 = r37
            r8 = r11
            r2 = r12
            r7 = r13
            r9 = r20
            goto L1b
        L5bc:
            r11 = r3
            r3 = r12
            r12 = r1
            r1 = r35
            r9 = r37
            r28 = r2
            r2 = r3
            r27 = r14
            r3 = r33
            r14 = r11
            goto Ld9a
        L5cd:
            r30 = r12
            r12 = r1
            r1 = r15
            r15 = r2
            r2 = r3
            r3 = r30
            r7 = 49
            if (r8 > r7) goto Ld23
            r7 = r28
            long r9 = (long) r7
            sun.misc.Unsafe r7 = com.google.android.gms.internal.measurement.W3.l
            java.lang.Object r24 = r7.getObject(r12, r5)
            r27 = r1
            r1 = r24
            com.google.android.gms.internal.measurement.C3 r1 = (com.google.android.gms.internal.measurement.C3) r1
            boolean r24 = r1.c()
            if (r24 != 0) goto L601
            int r24 = r1.size()
            r28 = r3
            r23 = 1
            int r3 = r24 << 1
            com.google.android.gms.internal.measurement.C3 r1 = r1.l(r3)
            r7.putObject(r12, r5, r1)
        L5ff:
            r5 = r1
            goto L604
        L601:
            r28 = r3
            goto L5ff
        L604:
            switch(r8) {
                case 18: goto Lc65;
                case 19: goto Lbbc;
                case 20: goto Lb67;
                case 21: goto Lb67;
                case 22: goto Lb20;
                case 23: goto La84;
                case 24: goto L9e8;
                case 25: goto L978;
                case 26: goto L8a7;
                case 27: goto L881;
                case 28: goto L80c;
                case 29: goto Lb20;
                case 30: goto L73f;
                case 31: goto L9e8;
                case 32: goto La84;
                case 33: goto L6e4;
                case 34: goto L67a;
                case 35: goto Lc65;
                case 36: goto Lbbc;
                case 37: goto Lb67;
                case 38: goto Lb67;
                case 39: goto Lb20;
                case 40: goto La84;
                case 41: goto L9e8;
                case 42: goto L978;
                case 43: goto Lb20;
                case 44: goto L73f;
                case 45: goto L9e8;
                case 46: goto La84;
                case 47: goto L6e4;
                case 48: goto L67a;
                case 49: goto L619;
                default: goto L607;
            }
        L607:
            r1 = r14
            r14 = r2
            r2 = r28
            r28 = r15
            r15 = r27
            r27 = r1
            r3 = r33
            r1 = r35
            r9 = r37
            goto Ld0b
        L619:
            r4 = 3
            if (r11 != r4) goto L607
            r11 = r2
            com.google.android.gms.internal.measurement.f4 r2 = r0.D(r11)
            r1 = r27 & (-8)
            r6 = r1 | 4
            com.google.android.gms.internal.measurement.t3 r1 = r2.a()
            r3 = r33
            r7 = r37
            r10 = r5
            r9 = r11
            r8 = r27
            r4 = r28
            r5 = r35
            int r11 = com.google.android.gms.internal.measurement.T2.e(r1, r2, r3, r4, r5, r6, r7)
            r30 = r7
            r7 = r1
            r1 = r6
            r6 = r30
            r2.c(r7)
            r6.f53632c = r7
            r10.add(r7)
        L647:
            if (r11 >= r5) goto L66e
            r28 = r4
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r11, r6)
            int r7 = r6.f53630a
            if (r8 != r7) goto L66c
            r6 = r1
            com.google.android.gms.internal.measurement.t3 r1 = r2.a()
            r7 = r37
            int r11 = com.google.android.gms.internal.measurement.T2.e(r1, r2, r3, r4, r5, r6, r7)
            r4 = r1
            r1 = r6
            r6 = r7
            r2.c(r4)
            r6.f53632c = r4
            r10.add(r4)
            r4 = r28
            goto L647
        L66c:
            r4 = r28
        L66e:
            r2 = r4
            r1 = r5
            r4 = r11
        L671:
            r27 = r14
            r28 = r15
            r15 = r8
        L676:
            r14 = r9
        L677:
            r9 = r6
            goto Ld0c
        L67a:
            r3 = r33
            r6 = r37
            r9 = r2
            r10 = r5
            r8 = r27
            r4 = r28
            r7 = 2
            r5 = r35
            if (r11 != r7) goto L6af
            r1 = r10
            com.google.android.gms.internal.measurement.L3 r1 = (com.google.android.gms.internal.measurement.L3) r1
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r7 = r6.f53630a
            int r7 = r7 + r2
        L693:
            if (r2 >= r7) goto L6a3
            int r2 = com.google.android.gms.internal.measurement.T2.k(r3, r2, r6)
            long r10 = r6.f53631b
            long r10 = com.google.android.gms.internal.measurement.AbstractC4584d3.b(r10)
            r1.d(r10)
            goto L693
        L6a3:
            if (r2 != r7) goto L6aa
        L6a5:
            r1 = r4
            r4 = r2
            r2 = r1
            r1 = r5
            goto L671
        L6aa:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        L6af:
            if (r11 != 0) goto L6d9
            r1 = r10
            com.google.android.gms.internal.measurement.L3 r1 = (com.google.android.gms.internal.measurement.L3) r1
            int r2 = com.google.android.gms.internal.measurement.T2.k(r3, r4, r6)
            long r10 = r6.f53631b
            long r10 = com.google.android.gms.internal.measurement.AbstractC4584d3.b(r10)
            r1.d(r10)
        L6c1:
            if (r2 >= r5) goto L6a5
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r2, r6)
            int r10 = r6.f53630a
            if (r8 != r10) goto L6a5
            int r2 = com.google.android.gms.internal.measurement.T2.k(r3, r7, r6)
            long r10 = r6.f53631b
            long r10 = com.google.android.gms.internal.measurement.AbstractC4584d3.b(r10)
            r1.d(r10)
            goto L6c1
        L6d9:
            r2 = r4
            r1 = r5
            r27 = r14
            r28 = r15
        L6df:
            r15 = r8
        L6e0:
            r14 = r9
        L6e1:
            r9 = r6
            goto Ld0b
        L6e4:
            r3 = r33
            r6 = r37
            r9 = r2
            r10 = r5
            r8 = r27
            r4 = r28
            r7 = 2
            r5 = r35
            if (r11 != r7) goto L715
            r1 = r10
            com.google.android.gms.internal.measurement.w3 r1 = (com.google.android.gms.internal.measurement.C4716w3) r1
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r7 = r6.f53630a
            int r7 = r7 + r2
        L6fd:
            if (r2 >= r7) goto L70d
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r2, r6)
            int r10 = r6.f53630a
            int r10 = com.google.android.gms.internal.measurement.AbstractC4584d3.a(r10)
            r1.f(r10)
            goto L6fd
        L70d:
            if (r2 != r7) goto L710
            goto L6a5
        L710:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        L715:
            if (r11 != 0) goto L6d9
            r1 = r10
            com.google.android.gms.internal.measurement.w3 r1 = (com.google.android.gms.internal.measurement.C4716w3) r1
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r7 = r6.f53630a
            int r7 = com.google.android.gms.internal.measurement.AbstractC4584d3.a(r7)
            r1.f(r7)
        L727:
            if (r2 >= r5) goto L6a5
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r2, r6)
            int r10 = r6.f53630a
            if (r8 != r10) goto L6a5
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r7, r6)
            int r7 = r6.f53630a
            int r7 = com.google.android.gms.internal.measurement.AbstractC4584d3.a(r7)
            r1.f(r7)
            goto L727
        L73f:
            r3 = r33
            r6 = r37
            r9 = r2
            r10 = r5
            r8 = r27
            r4 = r28
            r7 = 2
            r5 = r35
            if (r11 != r7) goto L76d
            r1 = r10
            com.google.android.gms.internal.measurement.w3 r1 = (com.google.android.gms.internal.measurement.C4716w3) r1
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r7 = r6.f53630a
            int r7 = r7 + r2
        L758:
            if (r2 >= r7) goto L764
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r2, r6)
            int r11 = r6.f53630a
            r1.f(r11)
            goto L758
        L764:
            if (r2 != r7) goto L768
            r1 = r8
            goto L77c
        L768:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        L76d:
            if (r11 != 0) goto L804
            r2 = r3
            r3 = r4
            r4 = r5
            r1 = r8
            r5 = r10
            int r7 = com.google.android.gms.internal.measurement.T2.b(r1, r2, r3, r4, r5, r6)
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r7
        L77c:
            com.google.android.gms.internal.measurement.x3 r7 = r0.C(r9)
            if (r7 != 0) goto L78a
            r34 = r2
            r27 = r14
            r28 = r15
            goto L7fc
        L78a:
            int r8 = r10.size()
            r11 = 0
            r34 = r2
            r21 = r11
            r2 = r18
            r11 = r2
        L796:
            if (r11 >= r8) goto L7ef
            java.lang.Object r22 = r10.get(r11)
            r27 = r14
            r14 = r22
            java.lang.Integer r14 = (java.lang.Integer) r14
            r28 = r15
            int r15 = r14.intValue()
            boolean r22 = r7.l(r15)
            if (r22 == 0) goto L7ba
            if (r11 == r2) goto L7b3
            r10.set(r2, r14)
        L7b3:
            int r2 = r2 + 1
            r22 = r7
            r23 = r11
            goto L7e6
        L7ba:
            if (r21 != 0) goto L7d5
            r14 = r12
            com.google.android.gms.internal.measurement.t3 r14 = (com.google.android.gms.internal.measurement.AbstractC4695t3) r14
            r22 = r7
            com.google.android.gms.internal.measurement.o4 r7 = r14.zzb
            r23 = r11
            com.google.android.gms.internal.measurement.o4 r11 = com.google.android.gms.internal.measurement.C4662o4.f53832f
            if (r7 != r11) goto L7d0
            com.google.android.gms.internal.measurement.o4 r7 = new com.google.android.gms.internal.measurement.o4
            r7.<init>()
            r14.zzb = r7
        L7d0:
            r21 = r7
        L7d2:
            r7 = r21
            goto L7da
        L7d5:
            r22 = r7
            r23 = r11
            goto L7d2
        L7da:
            long r14 = (long) r15
            int r11 = r13 << 3
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            r7.c(r11, r14)
            r21 = r7
        L7e6:
            int r11 = r23 + 1
            r7 = r22
            r14 = r27
            r15 = r28
            goto L796
        L7ef:
            r27 = r14
            r28 = r15
            if (r2 == r8) goto L7fc
            java.util.List r2 = r10.subList(r2, r8)
            r2.clear()
        L7fc:
            r15 = r1
            r2 = r4
            r1 = r5
            r14 = r9
            r4 = r34
            goto L677
        L804:
            r27 = r14
            r28 = r15
            r2 = r4
            r1 = r5
            goto L6df
        L80c:
            r3 = r33
            r6 = r37
            r9 = r2
            r10 = r5
            r1 = r27
            r4 = r28
            r7 = 2
            r5 = r35
            r27 = r14
            r28 = r15
            if (r11 != r7) goto L87c
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r7 = r6.f53630a
            if (r7 < 0) goto L877
            int r8 = r3.length
            int r8 = r8 - r2
            if (r7 > r8) goto L872
            if (r7 != 0) goto L833
            com.google.android.gms.internal.measurement.c3 r7 = com.google.android.gms.internal.measurement.X2.f53652b
            r10.add(r7)
            goto L83b
        L833:
            com.google.android.gms.internal.measurement.c3 r8 = com.google.android.gms.internal.measurement.X2.g(r3, r2, r7)
            r10.add(r8)
        L83a:
            int r2 = r2 + r7
        L83b:
            if (r2 >= r5) goto L86b
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r2, r6)
            int r8 = r6.f53630a
            if (r1 != r8) goto L86b
            int r2 = com.google.android.gms.internal.measurement.T2.j(r3, r7, r6)
            int r7 = r6.f53630a
            if (r7 < 0) goto L866
            int r8 = r3.length
            int r8 = r8 - r2
            if (r7 > r8) goto L861
            if (r7 != 0) goto L859
            com.google.android.gms.internal.measurement.c3 r7 = com.google.android.gms.internal.measurement.X2.f53652b
            r10.add(r7)
            goto L83b
        L859:
            com.google.android.gms.internal.measurement.c3 r8 = com.google.android.gms.internal.measurement.X2.g(r3, r2, r7)
            r10.add(r8)
            goto L83a
        L861:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        L866:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()
            throw r0
        L86b:
            r14 = r4
            r4 = r2
            r2 = r14
            r15 = r1
            r1 = r5
            goto L676
        L872:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        L877:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()
            throw r0
        L87c:
            r15 = r1
            r2 = r4
            r1 = r5
            goto L6e0
        L881:
            r3 = r33
            r6 = r37
            r9 = r2
            r10 = r5
            r1 = r27
            r4 = r28
            r7 = 2
            r5 = r35
            r27 = r14
            r28 = r15
            if (r11 != r7) goto L87c
            r2 = r1
            com.google.android.gms.internal.measurement.f4 r1 = r0.D(r9)
            r7 = r6
            r6 = r10
            int r1 = com.google.android.gms.internal.measurement.T2.h(r1, r2, r3, r4, r5, r6, r7)
            r15 = r2
            r2 = r4
            r14 = r9
            r4 = r1
            r1 = r5
            r9 = r7
            goto Ld0c
        L8a7:
            r1 = r14
            r14 = r2
            r2 = r27
            r27 = r1
            r1 = r28
            r28 = r15
            r15 = r1
            r3 = r33
            r6 = r37
            r1 = r5
            r7 = 2
            r5 = r35
            if (r11 != r7) goto L972
            r7 = 536870912(0x20000000, double:2.65249474E-315)
            long r7 = r7 & r9
            int r7 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r7 != 0) goto L912
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r15, r6)
            int r8 = r6.f53630a
            if (r8 < 0) goto L90d
            if (r8 != 0) goto L8d2
            r1.add(r4)
            goto L8dd
        L8d2:
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r9.<init>(r3, r7, r8, r10)
            r1.add(r9)
        L8dc:
            int r7 = r7 + r8
        L8dd:
            if (r7 >= r5) goto L905
            int r8 = com.google.android.gms.internal.measurement.T2.j(r3, r7, r6)
            int r9 = r6.f53630a
            if (r2 != r9) goto L905
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r8, r6)
            int r8 = r6.f53630a
            if (r8 < 0) goto L900
            if (r8 != 0) goto L8f5
            r1.add(r4)
            goto L8dd
        L8f5:
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r9.<init>(r3, r7, r8, r10)
            r1.add(r9)
            goto L8dc
        L900:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()
            throw r0
        L905:
            r1 = r15
            r15 = r2
            r2 = r1
            r1 = r5
            r9 = r6
            r4 = r7
            goto Ld0c
        L90d:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()
            throw r0
        L912:
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r15, r6)
            int r8 = r6.f53630a
            if (r8 < 0) goto L96d
            if (r8 != 0) goto L920
            r1.add(r4)
            goto L933
        L920:
            int r9 = r7 + r8
            boolean r10 = com.google.android.gms.internal.measurement.C4689s4.d(r3, r7, r9)
            if (r10 == 0) goto L968
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r11 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r10.<init>(r3, r7, r8, r11)
            r1.add(r10)
        L932:
            r7 = r9
        L933:
            if (r7 >= r5) goto L905
            int r8 = com.google.android.gms.internal.measurement.T2.j(r3, r7, r6)
            int r9 = r6.f53630a
            if (r2 != r9) goto L905
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r8, r6)
            int r8 = r6.f53630a
            if (r8 < 0) goto L963
            if (r8 != 0) goto L94b
            r1.add(r4)
            goto L933
        L94b:
            int r9 = r7 + r8
            boolean r10 = com.google.android.gms.internal.measurement.C4689s4.d(r3, r7, r9)
            if (r10 == 0) goto L95e
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r11 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r10.<init>(r3, r7, r8, r11)
            r1.add(r10)
            goto L932
        L95e:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        L963:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()
            throw r0
        L968:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        L96d:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.b()
            throw r0
        L972:
            r1 = r15
            r15 = r2
            r2 = r1
            r1 = r5
            goto L6e1
        L978:
            r1 = r14
            r14 = r2
            r2 = r27
            r27 = r1
            r1 = r28
            r28 = r15
            r15 = r1
            r3 = r33
            r6 = r37
            r1 = r5
            r7 = 2
            r5 = r35
            if (r11 != r7) goto L9b7
            com.google.android.gms.internal.measurement.V2 r1 = (com.google.android.gms.internal.measurement.V2) r1
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r15, r6)
            int r7 = r6.f53630a
            int r7 = r7 + r4
        L996:
            if (r4 >= r7) goto L9aa
            int r4 = com.google.android.gms.internal.measurement.T2.k(r3, r4, r6)
            long r8 = r6.f53631b
            int r8 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            if (r8 == 0) goto L9a4
            r8 = 1
            goto L9a6
        L9a4:
            r8 = r18
        L9a6:
            r1.d(r8)
            goto L996
        L9aa:
            if (r4 != r7) goto L9b2
        L9ac:
            r1 = r15
            r15 = r2
            r2 = r1
            r1 = r5
            goto L677
        L9b2:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        L9b7:
            if (r11 != 0) goto L972
            com.google.android.gms.internal.measurement.V2 r1 = (com.google.android.gms.internal.measurement.V2) r1
            int r4 = com.google.android.gms.internal.measurement.T2.k(r3, r15, r6)
            long r7 = r6.f53631b
            int r7 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r7 == 0) goto L9c7
            r7 = 1
            goto L9c9
        L9c7:
            r7 = r18
        L9c9:
            r1.d(r7)
        L9cc:
            if (r4 >= r5) goto L9ac
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r8 = r6.f53630a
            if (r2 != r8) goto L9ac
            int r4 = com.google.android.gms.internal.measurement.T2.k(r3, r7, r6)
            long r7 = r6.f53631b
            int r7 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r7 == 0) goto L9e2
            r7 = 1
            goto L9e4
        L9e2:
            r7 = r18
        L9e4:
            r1.d(r7)
            goto L9cc
        L9e8:
            r1 = r14
            r14 = r2
            r2 = r27
            r27 = r1
            r1 = r28
            r28 = r15
            r15 = r1
            r3 = r33
            r6 = r37
            r1 = r5
            r7 = 2
            r5 = r35
            if (r11 != r7) goto La62
            com.google.android.gms.internal.measurement.w3 r1 = (com.google.android.gms.internal.measurement.C4716w3) r1
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r15, r6)
            int r7 = r6.f53630a
            int r8 = r4 + r7
            int r9 = r3.length
            if (r8 > r9) goto La5d
            int r9 = r1.f53916c
            int r7 = r7 / 4
            int r7 = r7 + r9
            int[] r9 = r1.f53915b
            int r10 = r9.length
            if (r7 > r10) goto La17
        La14:
            r34 = r4
            goto La46
        La17:
            int r10 = r9.length
            if (r10 != 0) goto La25
            r10 = 10
            int r7 = java.lang.Math.max(r7, r10)
            int[] r7 = new int[r7]
            r1.f53915b = r7
            goto La14
        La25:
            r10 = 10
            int r9 = r9.length
        La28:
            if (r9 >= r7) goto La3c
            r11 = 3
            r34 = r4
            r24 = r7
            r4 = 2
            r7 = 1
            int r9 = J3.C1346k.a(r9, r11, r4, r7, r10)
            r4 = r34
            r7 = r24
            r10 = 10
            goto La28
        La3c:
            r34 = r4
            int[] r4 = r1.f53915b
            int[] r4 = java.util.Arrays.copyOf(r4, r9)
            r1.f53915b = r4
        La46:
            r4 = r34
        La48:
            if (r4 >= r8) goto La54
            int r7 = com.google.android.gms.internal.measurement.T2.i(r4, r3)
            r1.f(r7)
            int r4 = r4 + 4
            goto La48
        La54:
            if (r4 != r8) goto La58
            goto L9ac
        La58:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        La5d:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        La62:
            r4 = 5
            if (r11 != r4) goto L972
            com.google.android.gms.internal.measurement.w3 r1 = (com.google.android.gms.internal.measurement.C4716w3) r1
            int r4 = com.google.android.gms.internal.measurement.T2.i(r15, r3)
            r1.f(r4)
            int r4 = r15 + 4
        La70:
            if (r4 >= r5) goto L9ac
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r8 = r6.f53630a
            if (r2 != r8) goto L9ac
            int r4 = com.google.android.gms.internal.measurement.T2.i(r7, r3)
            r1.f(r4)
            int r4 = r7 + 4
            goto La70
        La84:
            r1 = r14
            r14 = r2
            r2 = r27
            r27 = r1
            r1 = r28
            r28 = r15
            r15 = r1
            r3 = r33
            r6 = r37
            r1 = r5
            r7 = 2
            r5 = r35
            if (r11 != r7) goto Lafe
            com.google.android.gms.internal.measurement.L3 r1 = (com.google.android.gms.internal.measurement.L3) r1
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r15, r6)
            int r7 = r6.f53630a
            int r8 = r4 + r7
            int r9 = r3.length
            if (r8 > r9) goto Laf9
            int r9 = r1.f53550c
            int r7 = r7 / 8
            int r7 = r7 + r9
            long[] r9 = r1.f53549b
            int r10 = r9.length
            if (r7 > r10) goto Lab3
        Lab0:
            r34 = r4
            goto Lae2
        Lab3:
            int r10 = r9.length
            if (r10 != 0) goto Lac1
            r10 = 10
            int r7 = java.lang.Math.max(r7, r10)
            long[] r7 = new long[r7]
            r1.f53549b = r7
            goto Lab0
        Lac1:
            r10 = 10
            int r9 = r9.length
        Lac4:
            if (r9 >= r7) goto Lad8
            r11 = 3
            r34 = r4
            r24 = r7
            r4 = 2
            r7 = 1
            int r9 = J3.C1346k.a(r9, r11, r4, r7, r10)
            r4 = r34
            r7 = r24
            r10 = 10
            goto Lac4
        Lad8:
            r34 = r4
            long[] r4 = r1.f53549b
            long[] r4 = java.util.Arrays.copyOf(r4, r9)
            r1.f53549b = r4
        Lae2:
            r4 = r34
        Lae4:
            if (r4 >= r8) goto Laf0
            long r9 = com.google.android.gms.internal.measurement.T2.l(r4, r3)
            r1.d(r9)
            int r4 = r4 + 8
            goto Lae4
        Laf0:
            if (r4 != r8) goto Laf4
            goto L9ac
        Laf4:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        Laf9:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        Lafe:
            r7 = 1
            if (r11 != r7) goto L972
            com.google.android.gms.internal.measurement.L3 r1 = (com.google.android.gms.internal.measurement.L3) r1
            long r7 = com.google.android.gms.internal.measurement.T2.l(r15, r3)
            r1.d(r7)
            int r4 = r15 + 8
        Lb0c:
            if (r4 >= r5) goto L9ac
            int r7 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r8 = r6.f53630a
            if (r2 != r8) goto L9ac
            long r8 = com.google.android.gms.internal.measurement.T2.l(r7, r3)
            r1.d(r8)
            int r4 = r7 + 8
            goto Lb0c
        Lb20:
            r1 = r14
            r14 = r2
            r2 = r27
            r27 = r1
            r1 = r28
            r28 = r15
            r15 = r1
            r3 = r33
            r6 = r37
            r1 = r5
            r7 = 2
            r5 = r35
            if (r11 != r7) goto Lb53
            com.google.android.gms.internal.measurement.w3 r1 = (com.google.android.gms.internal.measurement.C4716w3) r1
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r15, r6)
            int r7 = r6.f53630a
            int r7 = r7 + r4
        Lb3e:
            if (r4 >= r7) goto Lb4a
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r6)
            int r8 = r6.f53630a
            r1.f(r8)
            goto Lb3e
        Lb4a:
            if (r4 != r7) goto Lb4e
            goto L9ac
        Lb4e:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        Lb53:
            if (r11 != 0) goto L972
            r4 = r5
            r5 = r1
            r1 = r2
            r2 = r3
            r3 = r15
            int r5 = com.google.android.gms.internal.measurement.T2.b(r1, r2, r3, r4, r5, r6)
            r9 = r3
            r3 = r2
            r2 = r9
            r15 = r1
            r1 = r4
            r9 = r6
            r4 = r5
            goto Ld0c
        Lb67:
            r1 = r14
            r14 = r2
            r2 = r28
            r28 = r15
            r15 = r27
            r27 = r1
            r3 = r33
            r1 = r35
            r9 = r37
            r10 = r5
            r7 = 2
            if (r11 != r7) goto Lb9a
            r5 = r10
            com.google.android.gms.internal.measurement.L3 r5 = (com.google.android.gms.internal.measurement.L3) r5
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r2, r9)
            int r6 = r9.f53630a
            int r6 = r6 + r4
        Lb85:
            if (r4 >= r6) goto Lb91
            int r4 = com.google.android.gms.internal.measurement.T2.k(r3, r4, r9)
            long r7 = r9.f53631b
            r5.d(r7)
            goto Lb85
        Lb91:
            if (r4 != r6) goto Lb95
            goto Ld0c
        Lb95:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        Lb9a:
            if (r11 != 0) goto Ld0b
            r5 = r10
            com.google.android.gms.internal.measurement.L3 r5 = (com.google.android.gms.internal.measurement.L3) r5
            int r4 = com.google.android.gms.internal.measurement.T2.k(r3, r2, r9)
            long r6 = r9.f53631b
            r5.d(r6)
        Lba8:
            if (r4 >= r1) goto Ld0c
            int r6 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r9)
            int r7 = r9.f53630a
            if (r15 != r7) goto Ld0c
            int r4 = com.google.android.gms.internal.measurement.T2.k(r3, r6, r9)
            long r6 = r9.f53631b
            r5.d(r6)
            goto Lba8
        Lbbc:
            r1 = r14
            r14 = r2
            r2 = r28
            r28 = r15
            r15 = r27
            r27 = r1
            r3 = r33
            r1 = r35
            r9 = r37
            r10 = r5
            r7 = 2
            if (r11 != r7) goto Lc3a
            r5 = r10
            com.google.android.gms.internal.measurement.s3 r5 = (com.google.android.gms.internal.measurement.C4688s3) r5
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r2, r9)
            int r6 = r9.f53630a
            int r7 = r4 + r6
            int r8 = r3.length
            if (r7 > r8) goto Lc35
            int r8 = r5.f53877c
            int r6 = r6 / 4
            int r6 = r6 + r8
            float[] r8 = r5.f53876b
            int r10 = r8.length
            if (r6 > r10) goto Lbeb
        Lbe8:
            r34 = r4
            goto Lc1a
        Lbeb:
            int r10 = r8.length
            if (r10 != 0) goto Lbf9
            r10 = 10
            int r6 = java.lang.Math.max(r6, r10)
            float[] r6 = new float[r6]
            r5.f53876b = r6
            goto Lbe8
        Lbf9:
            r10 = 10
            int r8 = r8.length
        Lbfc:
            if (r8 >= r6) goto Lc10
            r11 = 3
            r34 = r4
            r24 = r6
            r4 = 2
            r6 = 1
            int r8 = J3.C1346k.a(r8, r11, r4, r6, r10)
            r4 = r34
            r6 = r24
            r10 = 10
            goto Lbfc
        Lc10:
            r34 = r4
            float[] r4 = r5.f53876b
            float[] r4 = java.util.Arrays.copyOf(r4, r8)
            r5.f53876b = r4
        Lc1a:
            r4 = r34
        Lc1c:
            if (r4 >= r7) goto Lc2c
            int r6 = com.google.android.gms.internal.measurement.T2.i(r4, r3)
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r5.d(r6)
            int r4 = r4 + 4
            goto Lc1c
        Lc2c:
            if (r4 != r7) goto Lc30
            goto Ld0c
        Lc30:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        Lc35:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        Lc3a:
            r4 = 5
            if (r11 != r4) goto Ld0b
            r5 = r10
            com.google.android.gms.internal.measurement.s3 r5 = (com.google.android.gms.internal.measurement.C4688s3) r5
            int r4 = com.google.android.gms.internal.measurement.T2.i(r2, r3)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r5.d(r4)
            int r4 = r2 + 4
        Lc4d:
            if (r4 >= r1) goto Ld0c
            int r6 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r9)
            int r7 = r9.f53630a
            if (r15 != r7) goto Ld0c
            int r4 = com.google.android.gms.internal.measurement.T2.i(r6, r3)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r5.d(r4)
            int r4 = r6 + 4
            goto Lc4d
        Lc65:
            r1 = r14
            r14 = r2
            r2 = r28
            r28 = r15
            r15 = r27
            r27 = r1
            r3 = r33
            r1 = r35
            r9 = r37
            r10 = r5
            r7 = 2
            if (r11 != r7) goto Lce0
            r5 = r10
            com.google.android.gms.internal.measurement.f3 r5 = (com.google.android.gms.internal.measurement.C4598f3) r5
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r2, r9)
            int r6 = r9.f53630a
            int r7 = r4 + r6
            int r8 = r3.length
            if (r7 > r8) goto Lcdb
            int r8 = r5.f53742c
            int r6 = r6 / 8
            int r6 = r6 + r8
            double[] r8 = r5.f53741b
            int r10 = r8.length
            if (r6 > r10) goto Lc94
        Lc91:
            r34 = r4
            goto Lcc1
        Lc94:
            int r10 = r8.length
            if (r10 != 0) goto Lca2
            r10 = 10
            int r6 = java.lang.Math.max(r6, r10)
            double[] r6 = new double[r6]
            r5.f53741b = r6
            goto Lc91
        Lca2:
            r10 = 10
            int r8 = r8.length
        Lca5:
            if (r8 >= r6) goto Lcb7
            r11 = 3
            r34 = r4
            r21 = r6
            r4 = 2
            r6 = 1
            int r8 = J3.C1346k.a(r8, r11, r4, r6, r10)
            r4 = r34
            r6 = r21
            goto Lca5
        Lcb7:
            r34 = r4
            double[] r4 = r5.f53741b
            double[] r4 = java.util.Arrays.copyOf(r4, r8)
            r5.f53741b = r4
        Lcc1:
            r4 = r34
        Lcc3:
            if (r4 >= r7) goto Lcd3
            long r10 = com.google.android.gms.internal.measurement.T2.l(r4, r3)
            double r10 = java.lang.Double.longBitsToDouble(r10)
            r5.d(r10)
            int r4 = r4 + 8
            goto Lcc3
        Lcd3:
            if (r4 != r7) goto Lcd6
            goto Ld0c
        Lcd6:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        Lcdb:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.d()
            throw r0
        Lce0:
            r7 = 1
            if (r11 != r7) goto Ld0b
            r5 = r10
            com.google.android.gms.internal.measurement.f3 r5 = (com.google.android.gms.internal.measurement.C4598f3) r5
            long r6 = com.google.android.gms.internal.measurement.T2.l(r2, r3)
            double r6 = java.lang.Double.longBitsToDouble(r6)
            r5.d(r6)
            int r4 = r2 + 8
        Lcf3:
            if (r4 >= r1) goto Ld0c
            int r6 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r9)
            int r7 = r9.f53630a
            if (r15 != r7) goto Ld0c
            long r7 = com.google.android.gms.internal.measurement.T2.l(r6, r3)
            double r7 = java.lang.Double.longBitsToDouble(r7)
            r5.d(r7)
            int r4 = r6 + 8
            goto Lcf3
        Ld0b:
            r4 = r2
        Ld0c:
            if (r4 != r2) goto Ld16
            r10 = r36
        Ld10:
            r8 = r14
            r1 = r15
        Ld12:
            r14 = r27
            goto Lf92
        Ld16:
            r5 = r1
            r6 = r9
            r2 = r12
            r7 = r13
            r8 = r14
            r9 = r20
        Ld1d:
            r14 = r27
            r1 = r28
            goto L1b
        Ld23:
            r9 = r37
            r27 = r14
            r7 = r28
            r14 = r2
            r2 = r3
            r28 = r15
            r3 = r33
            r15 = r1
            r1 = r35
            r10 = 50
            if (r8 != r10) goto Ld9f
            r10 = 2
            if (r11 != r10) goto Ld9a
            sun.misc.Unsafe r1 = com.google.android.gms.internal.measurement.W3.l
            java.lang.Object r0 = r0.E(r14)
            java.lang.Object r2 = r1.getObject(r12, r5)
            r3 = r2
            com.google.android.gms.internal.measurement.Q3 r3 = (com.google.android.gms.internal.measurement.Q3) r3
            boolean r3 = r3.f53585a
            if (r3 != 0) goto Ld92
            com.google.android.gms.internal.measurement.Q3<?, ?> r3 = com.google.android.gms.internal.measurement.Q3.f53584b
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto Ld58
            com.google.android.gms.internal.measurement.Q3 r3 = new com.google.android.gms.internal.measurement.Q3
            r3.<init>()
            goto Ld61
        Ld58:
            com.google.android.gms.internal.measurement.Q3 r4 = new com.google.android.gms.internal.measurement.Q3
            r4.<init>(r3)
            r7 = 1
            r4.f53585a = r7
            r3 = r4
        Ld61:
            com.google.android.gms.internal.measurement.Q3 r2 = (com.google.android.gms.internal.measurement.Q3) r2
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto Ld8f
            boolean r4 = r3.f53585a
            if (r4 != 0) goto Ld82
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto Ld79
            com.google.android.gms.internal.measurement.Q3 r4 = new com.google.android.gms.internal.measurement.Q3
            r4.<init>()
            goto Ld83
        Ld79:
            com.google.android.gms.internal.measurement.Q3 r4 = new com.google.android.gms.internal.measurement.Q3
            r4.<init>(r3)
            r7 = 1
            r4.f53585a = r7
            goto Ld83
        Ld82:
            r4 = r3
        Ld83:
            r4.b()
            boolean r7 = r2.isEmpty()
            if (r7 != 0) goto Ld8f
            r4.putAll(r2)
        Ld8f:
            r1.putObject(r12, r5, r3)
        Ld92:
            com.google.android.gms.internal.measurement.P3 r0 = (com.google.android.gms.internal.measurement.P3) r0
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        Ld9a:
            r10 = r36
            r4 = r2
            goto Ld10
        Ld9f:
            sun.misc.Unsafe r10 = com.google.android.gms.internal.measurement.W3.l
            int r21 = r14 + 2
            r21 = r19[r21]
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r21 & r16
            r21 = r2
            long r1 = (long) r1
            switch(r8) {
                case 51: goto Lf6b;
                case 52: goto Lf4e;
                case 53: goto Lf36;
                case 54: goto Lf36;
                case 55: goto Lf1e;
                case 56: goto Lf04;
                case 57: goto Leea;
                case 58: goto Lec8;
                case 59: goto Le8e;
                case 60: goto Le68;
                case 61: goto Le55;
                case 62: goto Lf1e;
                case 63: goto Le25;
                case 64: goto Leea;
                case 65: goto Lf04;
                case 66: goto Le04;
                case 67: goto Ldd9;
                case 68: goto Ldb7;
                default: goto Ldb0;
            }
        Ldb0:
            r8 = r15
            r7 = r21
            r21 = r14
            goto Lf88
        Ldb7:
            r4 = 3
            if (r11 != r4) goto Ldb0
            java.lang.Object r1 = r0.m(r13, r14, r12)
            r2 = r15 & (-8)
            r6 = r2 | 4
            com.google.android.gms.internal.measurement.f4 r2 = r0.D(r14)
            r5 = r35
            r7 = r9
            r4 = r21
            int r2 = com.google.android.gms.internal.measurement.T2.e(r1, r2, r3, r4, r5, r6, r7)
            r0.p(r13, r14, r12, r1)
            r21 = r14
            r8 = r15
            r7 = r4
        Ldd6:
            r4 = r2
            goto Lf89
        Ldd9:
            r7 = r9
            r4 = r21
            if (r11 != 0) goto Ldfd
            int r8 = com.google.android.gms.internal.measurement.T2.k(r3, r4, r7)
            r34 = r8
            long r8 = r7.f53631b
            long r8 = com.google.android.gms.internal.measurement.AbstractC4584d3.b(r8)
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r10.putObject(r12, r5, r8)
            r10.putInt(r12, r1, r13)
            r9 = r7
            r21 = r14
            r8 = r15
            r7 = r4
            r4 = r34
            goto Lf89
        Ldfd:
            r9 = r7
            r21 = r14
            r8 = r15
            r7 = r4
            goto Lf88
        Le04:
            r7 = r9
            r4 = r21
            if (r11 != 0) goto Ldfd
            int r8 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r7)
            int r9 = r7.f53630a
            int r9 = com.google.android.gms.internal.measurement.AbstractC4584d3.a(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r10.putObject(r12, r5, r9)
            r10.putInt(r12, r1, r13)
        Le1d:
            r9 = r7
            r21 = r14
            r7 = r4
        Le21:
            r4 = r8
            r8 = r15
            goto Lf89
        Le25:
            r7 = r9
            r4 = r21
            if (r11 != 0) goto Ldfd
            int r8 = com.google.android.gms.internal.measurement.T2.j(r3, r4, r7)
            int r9 = r7.f53630a
            com.google.android.gms.internal.measurement.x3 r11 = r0.C(r14)
            if (r11 == 0) goto Le4a
            boolean r11 = r11.l(r9)
            if (r11 == 0) goto Le3d
            goto Le4a
        Le3d:
            com.google.android.gms.internal.measurement.o4 r1 = x(r12)
            long r5 = (long) r9
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            r1.c(r15, r2)
            goto Le1d
        Le4a:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r10.putObject(r12, r5, r9)
            r10.putInt(r12, r1, r13)
            goto Le1d
        Le55:
            r7 = r9
            r4 = r21
            r8 = 2
            if (r11 != r8) goto Ldfd
            int r8 = com.google.android.gms.internal.measurement.T2.g(r3, r4, r7)
            java.lang.Object r9 = r7.f53632c
            r10.putObject(r12, r5, r9)
            r10.putInt(r12, r1, r13)
            goto Le1d
        Le68:
            r7 = r9
            r4 = r21
            r8 = 2
            if (r11 != r8) goto Le87
            java.lang.Object r1 = r0.m(r13, r14, r12)
            com.google.android.gms.internal.measurement.f4 r2 = r0.D(r14)
            r5 = r35
            r6 = r7
            int r2 = com.google.android.gms.internal.measurement.T2.f(r1, r2, r3, r4, r5, r6)
            r9 = r6
            r0.p(r13, r14, r12, r1)
            r7 = r4
            r21 = r14
            r8 = r15
            goto Ldd6
        Le87:
            r9 = r7
            r7 = r4
        Le89:
            r21 = r14
        Le8b:
            r8 = r15
            goto Lf88
        Le8e:
            r8 = r21
            r21 = r7
            r7 = r8
            r8 = 2
            if (r11 != r8) goto Le89
            int r8 = com.google.android.gms.internal.measurement.T2.j(r3, r7, r9)
            int r11 = r9.f53630a
            if (r11 != 0) goto Lea4
            r10.putObject(r12, r5, r4)
            r21 = r14
            goto Lec3
        Lea4:
            r4 = r21 & r24
            if (r4 == 0) goto Leb6
            int r4 = r8 + r11
            boolean r4 = com.google.android.gms.internal.measurement.C4689s4.d(r3, r8, r4)
            if (r4 == 0) goto Leb1
            goto Leb6
        Leb1:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.a()
            throw r0
        Leb6:
            java.lang.String r4 = new java.lang.String
            r21 = r14
            java.nio.charset.Charset r14 = com.google.android.gms.internal.measurement.C4709v3.f53901a
            r4.<init>(r3, r8, r11, r14)
            r10.putObject(r12, r5, r4)
            int r8 = r8 + r11
        Lec3:
            r10.putInt(r12, r1, r13)
            goto Le21
        Lec8:
            r7 = r21
            r21 = r14
            if (r11 != 0) goto Le8b
            int r4 = com.google.android.gms.internal.measurement.T2.k(r3, r7, r9)
            r8 = r15
            long r14 = r9.f53631b
            int r11 = (r14 > r25 ? 1 : (r14 == r25 ? 0 : -1))
            if (r11 == 0) goto Ledc
            r23 = 1
            goto Lede
        Ledc:
            r23 = r18
        Lede:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r23)
            r10.putObject(r12, r5, r11)
            r10.putInt(r12, r1, r13)
            goto Lf89
        Leea:
            r8 = r15
            r7 = r21
            r4 = 5
            r21 = r14
            if (r11 != r4) goto Lf88
            int r4 = com.google.android.gms.internal.measurement.T2.i(r7, r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r10.putObject(r12, r5, r4)
            int r4 = r7 + 4
            r10.putInt(r12, r1, r13)
            goto Lf89
        Lf04:
            r8 = r15
            r7 = r21
            r4 = 1
            r21 = r14
            if (r11 != r4) goto Lf88
            long r14 = com.google.android.gms.internal.measurement.T2.l(r7, r3)
            java.lang.Long r4 = java.lang.Long.valueOf(r14)
            r10.putObject(r12, r5, r4)
            int r4 = r7 + 8
            r10.putInt(r12, r1, r13)
            goto Lf89
        Lf1e:
            r8 = r15
            r7 = r21
            r21 = r14
            if (r11 != 0) goto Lf88
            int r4 = com.google.android.gms.internal.measurement.T2.j(r3, r7, r9)
            int r11 = r9.f53630a
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r10.putObject(r12, r5, r11)
            r10.putInt(r12, r1, r13)
            goto Lf89
        Lf36:
            r8 = r15
            r7 = r21
            r21 = r14
            if (r11 != 0) goto Lf88
            int r4 = com.google.android.gms.internal.measurement.T2.k(r3, r7, r9)
            long r14 = r9.f53631b
            java.lang.Long r11 = java.lang.Long.valueOf(r14)
            r10.putObject(r12, r5, r11)
            r10.putInt(r12, r1, r13)
            goto Lf89
        Lf4e:
            r8 = r15
            r7 = r21
            r4 = 5
            r21 = r14
            if (r11 != r4) goto Lf88
            int r4 = com.google.android.gms.internal.measurement.T2.i(r7, r3)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r10.putObject(r12, r5, r4)
            int r4 = r7 + 4
            r10.putInt(r12, r1, r13)
            goto Lf89
        Lf6b:
            r8 = r15
            r7 = r21
            r4 = 1
            r21 = r14
            if (r11 != r4) goto Lf88
            long r14 = com.google.android.gms.internal.measurement.T2.l(r7, r3)
            double r14 = java.lang.Double.longBitsToDouble(r14)
            java.lang.Double r4 = java.lang.Double.valueOf(r14)
            r10.putObject(r12, r5, r4)
            int r4 = r7 + 8
            r10.putInt(r12, r1, r13)
            goto Lf89
        Lf88:
            r4 = r7
        Lf89:
            r10 = r36
            r1 = r8
            if (r4 != r7) goto Lffd
            r8 = r21
            goto Ld12
        Lf92:
            if (r1 != r10) goto Lfa3
            if (r10 != 0) goto Lf97
            goto Lfa3
        Lf97:
            r5 = r35
            r15 = r1
            r1 = r28
            r9 = r20
        Lf9e:
            r6 = 1048575(0xfffff, float:1.469367E-39)
            goto L1016
        Lfa3:
            boolean r2 = r0.f53641f
            if (r2 == 0) goto Lfe1
            com.google.android.gms.internal.measurement.h3 r2 = com.google.android.gms.internal.measurement.C4612h3.f53773c
            com.google.android.gms.internal.measurement.h3 r5 = r9.f53633d
            if (r5 == r2) goto Lfe1
            com.google.android.gms.internal.measurement.T3 r2 = r0.f53640e
            com.google.android.gms.internal.measurement.t3$f r2 = r5.a(r2, r13)
            if (r2 != 0) goto Lfd5
            com.google.android.gms.internal.measurement.o4 r5 = x(r12)
            r2 = r3
            r3 = r4
            r6 = r9
            r4 = r35
            int r3 = com.google.android.gms.internal.measurement.T2.c(r1, r2, r3, r4, r5, r6)
            r5 = r35
            r6 = r37
            r15 = r1
            r4 = r3
            r2 = r12
            r7 = r13
            r9 = r20
            r1 = r28
            r16 = 1048575(0xfffff, float:1.469367E-39)
        Lfd1:
            r3 = r33
            goto L1e
        Lfd5:
            r0 = r12
            com.google.android.gms.internal.measurement.t3$d r0 = (com.google.android.gms.internal.measurement.AbstractC4695t3.d) r0
            r0.t()
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        Lfe1:
            r3 = r4
            com.google.android.gms.internal.measurement.o4 r5 = x(r12)
            r2 = r33
            r4 = r35
            r6 = r37
            int r3 = com.google.android.gms.internal.measurement.T2.c(r1, r2, r3, r4, r5, r6)
            r15 = r1
            r5 = r4
            r2 = r12
            r7 = r13
            r9 = r20
            r1 = r28
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r3
            goto Lfd1
        Lffd:
            r3 = r33
            r5 = r35
            r6 = r37
            r15 = r1
            r2 = r12
            r7 = r13
            r9 = r20
            r8 = r21
            goto Ld1d
        L100c:
            r10 = r36
            r20 = r9
            r19 = r12
            r27 = r14
            r12 = r2
            goto Lf9e
        L1016:
            if (r9 == r6) goto L101c
            long r2 = (long) r9
            r1.putInt(r12, r2, r14)
        L101c:
            int r1 = r0.f53643h
        L101e:
            int r2 = r0.f53644i
            if (r1 >= r2) goto L1050
            int[] r2 = r0.f53642g
            r2 = r2[r1]
            r3 = r19[r2]
            int r3 = r0.v(r2)
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r16
            long r6 = (long) r3
            java.lang.Object r3 = com.google.android.gms.internal.measurement.C4676q4.j(r6, r12)
            if (r3 != 0) goto L1039
            goto L103f
        L1039:
            com.google.android.gms.internal.measurement.x3 r6 = r0.C(r2)
            if (r6 != 0) goto L1042
        L103f:
            int r1 = r1 + 1
            goto L101e
        L1042:
            com.google.android.gms.internal.measurement.Q3 r3 = (com.google.android.gms.internal.measurement.Q3) r3
            java.lang.Object r0 = r0.E(r2)
            com.google.android.gms.internal.measurement.P3 r0 = (com.google.android.gms.internal.measurement.P3) r0
            java.lang.NoSuchMethodError r0 = new java.lang.NoSuchMethodError
            r0.<init>()
            throw r0
        L1050:
            if (r10 != 0) goto L105a
            if (r4 != r5) goto L1055
            goto L105e
        L1055:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.c()
            throw r0
        L105a:
            if (r4 > r5) goto L105f
            if (r15 != r10) goto L105f
        L105e:
            return r4
        L105f:
            com.google.android.gms.internal.measurement.B3 r0 = com.google.android.gms.internal.measurement.B3.c()
            throw r0
        L1064:
            r12 = r2
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r12)
            java.lang.String r2 = "Mutating immutable message: "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object m(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            com.google.android.gms.internal.measurement.f4 r0 = r3.D(r5)
            boolean r4 = r3.y(r4, r5, r6)
            if (r4 != 0) goto Lf
            com.google.android.gms.internal.measurement.t3 r3 = r0.a()
            return r3
        Lf:
            sun.misc.Unsafe r4 = com.google.android.gms.internal.measurement.W3.l
            int r3 = r3.v(r5)
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r5
            long r1 = (long) r3
            java.lang.Object r3 = r4.getObject(r6, r1)
            boolean r4 = F(r3)
            if (r4 == 0) goto L25
            return r3
        L25:
            com.google.android.gms.internal.measurement.t3 r4 = r0.a()
            if (r3 == 0) goto L2e
            r0.i(r4, r3)
        L2e:
            return r4
    }

    public final java.lang.Object n(int r4, java.lang.Object r5) {
            r3 = this;
            com.google.android.gms.internal.measurement.f4 r0 = r3.D(r4)
            int r1 = r3.v(r4)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            boolean r3 = r3.z(r4, r5)
            if (r3 != 0) goto L18
            com.google.android.gms.internal.measurement.t3 r3 = r0.a()
            return r3
        L18:
            sun.misc.Unsafe r3 = com.google.android.gms.internal.measurement.W3.l
            java.lang.Object r3 = r3.getObject(r5, r1)
            boolean r4 = F(r3)
            if (r4 == 0) goto L25
            return r3
        L25:
            com.google.android.gms.internal.measurement.t3 r4 = r0.a()
            if (r3 == 0) goto L2e
            r0.i(r4, r3)
        L2e:
            return r4
    }

    public final void p(int r6, int r7, java.lang.Object r8, java.lang.Object r9) {
            r5 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.measurement.W3.l
            int r1 = r5.v(r7)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r3 = (long) r1
            r0.putObject(r8, r3, r9)
            int r7 = r7 + 2
            int[] r5 = r5.f53636a
            r5 = r5[r7]
            r5 = r5 & r2
            long r0 = (long) r5
            com.google.android.gms.internal.measurement.C4676q4.b(r6, r0, r8)
            return
    }

    public final void q(T r4, int r5, java.lang.Object r6) {
            r3 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.measurement.W3.l
            int r1 = r3.v(r5)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            r0.putObject(r4, r1, r6)
            r3.t(r5, r4)
            return
    }

    public final void r(T r6, T r7, int r8) {
            r5 = this;
            boolean r0 = r5.z(r8, r7)
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r5.v(r8)
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r1
            long r0 = (long) r0
            sun.misc.Unsafe r2 = com.google.android.gms.internal.measurement.W3.l
            java.lang.Object r3 = r2.getObject(r7, r0)
            if (r3 == 0) goto L53
            com.google.android.gms.internal.measurement.f4 r7 = r5.D(r8)
            boolean r4 = r5.z(r8, r6)
            if (r4 != 0) goto L3a
            boolean r4 = F(r3)
            if (r4 != 0) goto L2c
            r2.putObject(r6, r0, r3)
            goto L36
        L2c:
            com.google.android.gms.internal.measurement.t3 r4 = r7.a()
            r7.i(r4, r3)
            r2.putObject(r6, r0, r4)
        L36:
            r5.t(r8, r6)
            return
        L3a:
            java.lang.Object r5 = r2.getObject(r6, r0)
            boolean r8 = F(r5)
            if (r8 != 0) goto L4f
            com.google.android.gms.internal.measurement.t3 r8 = r7.a()
            r7.i(r8, r5)
            r2.putObject(r6, r0, r8)
            r5 = r8
        L4f:
            r7.i(r5, r3)
            return
        L53:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            int[] r5 = r5.f53636a
            r5 = r5[r8]
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Source subfield "
            r8.<init>(r0)
            r8.append(r5)
            java.lang.String r5 = " is present but null: "
            r8.append(r5)
            r8.append(r7)
            java.lang.String r5 = r8.toString()
            r6.<init>(r5)
            throw r6
    }

    public final boolean s(T r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            if (r4 != r0) goto La
            boolean r1 = r1.z(r3, r2)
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

    public final void t(int r5, java.lang.Object r6) {
            r4 = this;
            int r5 = r5 + 2
            int[] r4 = r4.f53636a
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
            com.google.android.gms.internal.measurement.q4$b r5 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r5 = r5.j(r0, r6)
            r4 = r4 | r5
            com.google.android.gms.internal.measurement.C4676q4.b(r4, r0, r6)
            return
    }

    public final void u(java.lang.Object r8, int r9, java.lang.Object r10) {
            r7 = this;
            int[] r0 = r7.f53636a
            r1 = r0[r9]
            boolean r2 = r7.y(r1, r9, r10)
            if (r2 != 0) goto Lb
            return
        Lb:
            int r2 = r7.v(r9)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r3
            long r4 = (long) r2
            sun.misc.Unsafe r2 = com.google.android.gms.internal.measurement.W3.l
            java.lang.Object r6 = r2.getObject(r10, r4)
            if (r6 == 0) goto L5d
            com.google.android.gms.internal.measurement.f4 r10 = r7.D(r9)
            boolean r7 = r7.y(r1, r9, r8)
            if (r7 != 0) goto L44
            boolean r7 = F(r6)
            if (r7 != 0) goto L30
            r2.putObject(r8, r4, r6)
            goto L3a
        L30:
            com.google.android.gms.internal.measurement.t3 r7 = r10.a()
            r10.i(r7, r6)
            r2.putObject(r8, r4, r7)
        L3a:
            int r9 = r9 + 2
            r7 = r0[r9]
            r7 = r7 & r3
            long r9 = (long) r7
            com.google.android.gms.internal.measurement.C4676q4.b(r1, r9, r8)
            return
        L44:
            java.lang.Object r7 = r2.getObject(r8, r4)
            boolean r9 = F(r7)
            if (r9 != 0) goto L59
            com.google.android.gms.internal.measurement.t3 r9 = r10.a()
            r10.i(r9, r7)
            r2.putObject(r8, r4, r9)
            r7 = r9
        L59:
            r10.i(r7, r6)
            return
        L5d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r8 = r0[r9]
            java.lang.String r9 = java.lang.String.valueOf(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Source subfield "
            r10.<init>(r0)
            r10.append(r8)
            java.lang.String r8 = " is present but null: "
            r10.append(r8)
            r10.append(r9)
            java.lang.String r8 = r10.toString()
            r7.<init>(r8)
            throw r7
    }

    public final int v(int r1) {
            r0 = this;
            int r1 = r1 + 1
            int[] r0 = r0.f53636a
            r0 = r0[r1]
            return r0
    }

    public final boolean y(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f53636a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            com.google.android.gms.internal.measurement.q4$b r2 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r2 = r2.j(r0, r5)
            if (r2 != r3) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final boolean z(int r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r7 + 2
            int[] r1 = r6.f53636a
            r0 = r1[r0]
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0 & r1
            long r2 = (long) r2
            r4 = 1048575(0xfffff, double:5.18065E-318)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L105
            int r6 = r6.v(r7)
            r7 = r6 & r1
            long r0 = (long) r7
            r7 = 267386880(0xff00000, float:2.3665827E-29)
            r6 = r6 & r7
            int r6 = r6 >>> 20
            r2 = 0
            switch(r6) {
                case 0: goto Lf6;
                case 1: goto Le9;
                case 2: goto Lde;
                case 3: goto Ld3;
                case 4: goto Lca;
                case 5: goto Lbf;
                case 6: goto Lb6;
                case 7: goto Laf;
                case 8: goto L89;
                case 9: goto L81;
                case 10: goto L73;
                case 11: goto L69;
                case 12: goto L5f;
                case 13: goto L55;
                case 14: goto L49;
                case 15: goto L3f;
                case 16: goto L33;
                case 17: goto L2b;
                default: goto L25;
            }
        L25:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        L2b:
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4676q4.j(r0, r8)
            if (r6 == 0) goto L113
            goto L112
        L33:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r6 = r6.k(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L113
            goto L112
        L3f:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r6.j(r0, r8)
            if (r6 == 0) goto L113
            goto L112
        L49:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r6 = r6.k(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L113
            goto L112
        L55:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r6.j(r0, r8)
            if (r6 == 0) goto L113
            goto L112
        L5f:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r6.j(r0, r8)
            if (r6 == 0) goto L113
            goto L112
        L69:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r6.j(r0, r8)
            if (r6 == 0) goto L113
            goto L112
        L73:
            com.google.android.gms.internal.measurement.c3 r6 = com.google.android.gms.internal.measurement.X2.f53652b
            java.lang.Object r7 = com.google.android.gms.internal.measurement.C4676q4.j(r0, r8)
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L113
            goto L112
        L81:
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4676q4.j(r0, r8)
            if (r6 == 0) goto L113
            goto L112
        L89:
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4676q4.j(r0, r8)
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto L9b
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L113
            goto L112
        L9b:
            boolean r7 = r6 instanceof com.google.android.gms.internal.measurement.X2
            if (r7 == 0) goto La9
            com.google.android.gms.internal.measurement.c3 r7 = com.google.android.gms.internal.measurement.X2.f53652b
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L113
            goto L112
        La9:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        Laf:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            boolean r6 = r6.i(r0, r8)
            return r6
        Lb6:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r6.j(r0, r8)
            if (r6 == 0) goto L113
            goto L112
        Lbf:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r6 = r6.k(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L113
            goto L112
        Lca:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r6 = r6.j(r0, r8)
            if (r6 == 0) goto L113
            goto L112
        Ld3:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r6 = r6.k(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L113
            goto L112
        Lde:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            long r6 = r6.k(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L113
            goto L112
        Le9:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            float r6 = r6.h(r0, r8)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            if (r6 == 0) goto L113
            goto L112
        Lf6:
            com.google.android.gms.internal.measurement.q4$b r6 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            double r6 = r6.a(r0, r8)
            long r6 = java.lang.Double.doubleToRawLongBits(r6)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L113
            goto L112
        L105:
            int r6 = r0 >>> 20
            int r6 = r5 << r6
            com.google.android.gms.internal.measurement.q4$b r7 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r7 = r7.j(r2, r8)
            r6 = r6 & r7
            if (r6 == 0) goto L113
        L112:
            return r5
        L113:
            r6 = 0
            return r6
    }
}
