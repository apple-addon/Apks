package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l7<T> implements com.google.android.gms.internal.cast.r7<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f53190i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final sun.misc.Unsafe f53191j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f53192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f53193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.i7 f53194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f53196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f53197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.B1 f53198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4558z6 f53199h;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            com.google.android.gms.internal.cast.l7.f53190i = r0
            sun.misc.Unsafe r0 = com.google.android.gms.internal.cast.C4416i.k()
            com.google.android.gms.internal.cast.l7.f53191j = r0
            return
    }

    public l7(int[] r1, java.lang.Object[] r2, com.google.android.gms.internal.cast.i7 r3, int[] r4, int r5, com.google.android.gms.internal.cast.B1 r6, com.google.android.gms.internal.cast.C4558z6 r7) {
            r0 = this;
            r0.<init>()
            r0.f53192a = r1
            r0.f53193b = r2
            r1 = 0
            if (r7 == 0) goto Lf
            boolean r2 = r3 instanceof com.google.android.gms.internal.cast.I6
            if (r2 == 0) goto Lf
            r1 = 1
        Lf:
            r0.f53195d = r1
            r0.f53196e = r4
            r0.f53197f = r5
            r0.f53198g = r6
            r0.f53199h = r7
            r0.f53194c = r3
            return
    }

    public static com.google.android.gms.internal.cast.l7 l(com.google.android.gms.internal.cast.g7 r29, com.google.android.gms.internal.cast.B1 r30, com.google.android.gms.internal.cast.C4558z6 r31) {
            r0 = r29
            boolean r1 = r0 instanceof com.google.android.gms.internal.cast.q7
            if (r1 == 0) goto L3da
            com.google.android.gms.internal.cast.q7 r0 = (com.google.android.gms.internal.cast.q7) r0
            java.lang.String r1 = r0.f53255b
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
            if (r7 != 0) goto L4f
            int[] r7 = com.google.android.gms.internal.cast.l7.f53190i
            r9 = r3
            r10 = r9
            r11 = r10
            r14 = r11
            r13 = r7
            r7 = r14
            goto L13c
        L4f:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L6e
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L5b:
            int r10 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L6b
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r4 = r4 | r7
            int r9 = r9 + 13
            r7 = r10
            goto L5b
        L6b:
            int r7 = r7 << r9
            r4 = r4 | r7
            r7 = r10
        L6e:
            int r9 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L8d
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L7a:
            int r11 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L8a
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r7 = r7 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L7a
        L8a:
            int r9 = r9 << r10
            r7 = r7 | r9
            r9 = r11
        L8d:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto La0
        L95:
            int r9 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto L9f
            r10 = r9
            goto L95
        L9f:
            r10 = r9
        La0:
            int r9 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto Lb3
        La8:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto Lb2
            r9 = r10
            goto La8
        Lb2:
            r9 = r10
        Lb3:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto Ld2
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        Lbf:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto Lcf
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto Lbf
        Lcf:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        Ld2:
            int r11 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto Lf1
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        Lde:
            int r13 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto Lee
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto Lde
        Lee:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        Lf1:
            int r12 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto L110
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        Lfd:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L10d
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto Lfd
        L10d:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L110:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L12f
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L11c:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L12c
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L11c
        L12c:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L12f:
            int r14 = r12 + r10
            int r14 = r14 + r11
            int r11 = r4 + r4
            int r11 = r11 + r7
            int[] r7 = new int[r14]
            r14 = r7
            r7 = r4
            r4 = r13
            r13 = r14
            r14 = r12
        L13c:
            sun.misc.Unsafe r12 = com.google.android.gms.internal.cast.l7.f53191j
            com.google.android.gms.internal.cast.i7 r15 = r0.f53254a
            java.lang.Class r15 = r15.getClass()
            int r10 = r10 + r14
            int r3 = r9 + r9
            int r9 = r9 * 3
            int[] r9 = new int[r9]
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r18 = r14
            r16 = 0
            r17 = 0
        L153:
            if (r4 >= r2) goto L3c8
            int r19 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L17b
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r8 = r19
            r19 = 13
        L163:
            int r20 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r6) goto L175
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r19
            r4 = r4 | r8
            int r19 = r19 + 13
            r8 = r20
            goto L163
        L175:
            int r8 = r8 << r19
            r4 = r4 | r8
            r8 = r20
            goto L17d
        L17b:
            r8 = r19
        L17d:
            int r19 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r6) goto L1a3
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r5 = r19
            r19 = 13
        L18b:
            int r21 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r6) goto L19d
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r5 = r5 << r19
            r8 = r8 | r5
            int r19 = r19 + 13
            r5 = r21
            goto L18b
        L19d:
            int r5 = r5 << r19
            r8 = r8 | r5
            r5 = r21
            goto L1a5
        L1a3:
            r5 = r19
        L1a5:
            r6 = r8 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L1af
            int r6 = r16 + 1
            r13[r16] = r17
            r16 = r6
        L1af:
            r6 = r8 & 255(0xff, float:3.57E-43)
            r21 = r2
            r2 = r8 & 2048(0x800, float:2.87E-42)
            r22 = r2
            java.lang.Object[] r2 = r0.f53256c
            r23 = r2
            r2 = 51
            if (r6 < r2) goto L273
            int r2 = r5 + 1
            char r5 = r1.charAt(r5)
            r24 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r2) goto L1f3
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r27 = r24
            r24 = r5
            r5 = r27
            r27 = 13
        L1d6:
            int r28 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r2) goto L1ec
            r2 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r27
            r24 = r24 | r2
            int r27 = r27 + 13
            r5 = r28
            r2 = 55296(0xd800, float:7.7486E-41)
            goto L1d6
        L1ec:
            int r2 = r5 << r27
            r5 = r24 | r2
            r2 = r28
            goto L1f5
        L1f3:
            r2 = r24
        L1f5:
            r24 = r2
            int r2 = r6 + (-51)
            r27 = r3
            r3 = 9
            if (r2 == r3) goto L203
            r3 = 17
            if (r2 != r3) goto L205
        L203:
            r3 = 1
            goto L225
        L205:
            r3 = 12
            if (r2 != r3) goto L222
            int r2 = r0.c()
            r3 = 1
            if (r2 == r3) goto L215
            if (r22 == 0) goto L213
            goto L215
        L213:
            r2 = 0
            goto L232
        L215:
            int r2 = r11 + 1
            int r20 = r17 / 3
            int r20 = r20 + r20
            int r20 = r20 + 1
            r11 = r23[r11]
            r27[r20] = r11
        L221:
            r11 = r2
        L222:
            r2 = r22
            goto L232
        L225:
            int r2 = r11 + 1
            int r20 = r17 / 3
            int r20 = r20 + r20
            int r25 = r20 + 1
            r3 = r23[r11]
            r27[r25] = r3
            goto L221
        L232:
            int r5 = r5 + r5
            r3 = r23[r5]
            r22 = r2
            boolean r2 = r3 instanceof java.lang.reflect.Field
            if (r2 == 0) goto L23e
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            goto L246
        L23e:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.reflect.Field r3 = m(r15, r3)
            r23[r5] = r3
        L246:
            long r2 = r12.objectFieldOffset(r3)
            int r2 = (int) r2
            int r5 = r5 + 1
            r3 = r23[r5]
            r25 = r2
            boolean r2 = r3 instanceof java.lang.reflect.Field
            if (r2 == 0) goto L258
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            goto L260
        L258:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.reflect.Field r3 = m(r15, r3)
            r23[r5] = r3
        L260:
            long r2 = r12.objectFieldOffset(r3)
            int r2 = (int) r2
            r26 = r1
            r1 = r2
            r2 = r22
            r5 = r24
            r3 = r25
            r25 = r4
            r4 = 0
            goto L38e
        L273:
            r27 = r3
            int r2 = r11 + 1
            r3 = r23[r11]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.reflect.Field r3 = m(r15, r3)
            r24 = r2
            r2 = 9
            if (r6 == r2) goto L289
            r2 = 17
            if (r6 != r2) goto L28e
        L289:
            r25 = r4
            r4 = 1
            goto L309
        L28e:
            r2 = 27
            if (r6 == r2) goto L2fb
            r2 = 49
            if (r6 != r2) goto L29d
            int r11 = r11 + 2
            r25 = r4
            r4 = 1
            goto L300
        L29d:
            r2 = 12
            if (r6 == r2) goto L2da
            r2 = 30
            if (r6 == r2) goto L2da
            r2 = 44
            if (r6 != r2) goto L2aa
            goto L2da
        L2aa:
            r2 = 50
            if (r6 != r2) goto L2d6
            int r2 = r11 + 2
            int r25 = r18 + 1
            r13[r18] = r17
            int r18 = r17 / 3
            r24 = r23[r24]
            int r18 = r18 + r18
            r27[r18] = r24
            if (r22 == 0) goto L2cf
            int r18 = r18 + 1
            int r11 = r11 + 3
            r2 = r23[r2]
            r27[r18] = r2
            r20 = r5
            r2 = r22
            r18 = r25
        L2cc:
            r25 = r4
            goto L319
        L2cf:
            r11 = r2
            r20 = r5
            r18 = r25
            r2 = 0
            goto L2cc
        L2d6:
            r25 = r4
            r4 = 1
            goto L313
        L2da:
            int r2 = r0.c()
            r25 = r4
            r4 = 1
            if (r2 == r4) goto L2ec
            if (r22 == 0) goto L2e6
            goto L2ec
        L2e6:
            r20 = r5
            r11 = r24
            r2 = 0
            goto L319
        L2ec:
            int r11 = r11 + 2
            int r2 = r17 / 3
            int r2 = r2 + r2
            int r2 = r2 + r4
            r20 = r23[r24]
            r27[r2] = r20
        L2f6:
            r20 = r5
            r2 = r22
            goto L319
        L2fb:
            r25 = r4
            r4 = 1
            int r11 = r11 + 2
        L300:
            int r2 = r17 / 3
            int r2 = r2 + r2
            int r2 = r2 + r4
            r20 = r23[r24]
            r27[r2] = r20
            goto L2f6
        L309:
            int r2 = r17 / 3
            int r2 = r2 + r2
            int r2 = r2 + r4
            java.lang.Class r11 = r3.getType()
            r27[r2] = r11
        L313:
            r20 = r5
            r2 = r22
            r11 = r24
        L319:
            long r4 = r12.objectFieldOffset(r3)
            int r3 = (int) r4
            r4 = r8 & 4096(0x1000, float:5.74E-42)
            r5 = 1048575(0xfffff, float:1.469367E-39)
            if (r4 == 0) goto L375
            r4 = 17
            if (r6 > r4) goto L375
            int r5 = r20 + 1
            r4 = r20
            char r4 = r1.charAt(r4)
            r20 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r2) goto L353
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r19 = 13
        L33c:
            int r24 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r2) goto L34e
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r5 = r5 << r19
            r4 = r4 | r5
            int r19 = r19 + 13
            r5 = r24
            goto L33c
        L34e:
            int r5 = r5 << r19
            r4 = r4 | r5
            r5 = r24
        L353:
            int r19 = r7 + r7
            int r24 = r4 / 32
            int r24 = r24 + r19
            r2 = r23[r24]
            r26 = r1
            boolean r1 = r2 instanceof java.lang.reflect.Field
            if (r1 == 0) goto L364
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            goto L36c
        L364:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.reflect.Field r2 = m(r15, r2)
            r23[r24] = r2
        L36c:
            long r1 = r12.objectFieldOffset(r2)
            int r1 = (int) r1
            int r4 = r4 % 32
            r2 = r1
            goto L37e
        L375:
            r26 = r1
            r4 = r20
            r20 = r2
            r2 = r5
            r5 = r4
            r4 = 0
        L37e:
            r1 = 18
            if (r6 < r1) goto L38b
            r1 = 49
            if (r6 > r1) goto L38b
            int r1 = r10 + 1
            r13[r10] = r3
            r10 = r1
        L38b:
            r1 = r2
            r2 = r20
        L38e:
            int r20 = r17 + 1
            r9[r17] = r25
            int r23 = r17 + 2
            r24 = r1
            r1 = r8 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L39d
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L39e
        L39d:
            r1 = 0
        L39e:
            r8 = r8 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L3a5
            r8 = 268435456(0x10000000, float:2.524355E-29)
            goto L3a6
        L3a5:
            r8 = 0
        L3a6:
            if (r2 == 0) goto L3ab
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L3ac
        L3ab:
            r2 = 0
        L3ac:
            int r6 = r6 << 20
            r1 = r1 | r8
            r1 = r1 | r2
            r1 = r1 | r6
            r1 = r1 | r3
            r9[r20] = r1
            int r17 = r17 + 3
            int r1 = r4 << 20
            r1 = r1 | r24
            r9[r23] = r1
            r4 = r5
            r2 = r21
            r1 = r26
            r3 = r27
            r6 = 55296(0xd800, float:7.7486E-41)
            goto L153
        L3c8:
            r27 = r3
            com.google.android.gms.internal.cast.l7 r1 = new com.google.android.gms.internal.cast.l7
            com.google.android.gms.internal.cast.i7 r12 = r0.f53254a
            r15 = r30
            r16 = r31
            r10 = r9
            r11 = r27
            r9 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            return r9
        L3da:
            com.google.android.gms.internal.cast.c r0 = (com.google.android.gms.internal.cast.C4368c) r0
            r0 = 0
            throw r0
    }

    public static java.lang.reflect.Field m(java.lang.Class r6, java.lang.String r7) {
            java.lang.reflect.Field r6 = r6.getDeclaredField(r7)     // Catch: java.lang.NoSuchFieldException -> L5
            return r6
        L5:
            r0 = move-exception
            java.lang.reflect.Field[] r1 = r6.getDeclaredFields()
            int r2 = r1.length
            r3 = 0
        Lc:
            if (r3 >= r2) goto L1e
            r4 = r1[r3]
            java.lang.String r5 = r4.getName()
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L1b
            return r4
        L1b:
            int r3 = r3 + 1
            goto Lc
        L1e:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r6 = r6.getName()
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r3 = 11
            int r3 = A.c.c(r3, r7)
            int r4 = r6.length()
            java.lang.String r5 = java.lang.String.valueOf(r1)
            int r3 = r3 + r4
            int r3 = r3 + 29
            int r4 = r5.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r3 = r3 + r4
            r5.<init>(r3)
            java.lang.String r3 = "Field "
            java.lang.String r4 = " for "
            G4.A.c(r5, r3, r7, r4, r6)
            java.lang.String r6 = " not found. Known fields are "
            java.lang.String r6 = J3.B.a(r5, r6, r1)
            r2.<init>(r6, r0)
            throw r2
    }

    public static int r(int r0) {
            int r0 = r0 >>> 20
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    public static boolean s(java.lang.Object r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            boolean r0 = r1 instanceof com.google.android.gms.internal.cast.K6
            if (r0 == 0) goto Lf
            com.google.android.gms.internal.cast.K6 r1 = (com.google.android.gms.internal.cast.K6) r1
            boolean r1 = r1.m()
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public static int t(long r0, java.lang.Object r2) {
            java.lang.Object r0 = com.google.android.gms.internal.cast.C4416i.i(r0, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            return r0
    }

    public static long u(long r0, java.lang.Object r2) {
            java.lang.Object r0 = com.google.android.gms.internal.cast.C4416i.i(r0, r2)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            return r0
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final com.google.android.gms.internal.cast.K6 a() {
            r2 = this;
            com.google.android.gms.internal.cast.i7 r2 = r2.f53194c
            com.google.android.gms.internal.cast.K6 r2 = (com.google.android.gms.internal.cast.K6) r2
            r0 = 4
            r1 = 0
            java.lang.Object r2 = r2.l(r0, r1)
            com.google.android.gms.internal.cast.K6 r2 = (com.google.android.gms.internal.cast.K6) r2
            return r2
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final boolean b(com.google.android.gms.internal.cast.K6 r8, com.google.android.gms.internal.cast.K6 r9) {
            r7 = this;
            r0 = 0
            r1 = r0
        L2:
            int[] r2 = r7.f53192a
            int r3 = r2.length
            if (r1 >= r3) goto L1cb
            int r3 = r7.q(r1)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r3 & r4
            int r3 = r(r3)
            long r5 = (long) r5
            switch(r3) {
                case 0: goto L1ab;
                case 1: goto L190;
                case 2: goto L17d;
                case 3: goto L16a;
                case 4: goto L159;
                case 5: goto L145;
                case 6: goto L133;
                case 7: goto L11f;
                case 8: goto L109;
                case 9: goto Lf3;
                case 10: goto Ldd;
                case 11: goto Lcb;
                case 12: goto Lb9;
                case 13: goto La7;
                case 14: goto L93;
                case 15: goto L81;
                case 16: goto L6d;
                case 17: goto L57;
                case 18: goto L47;
                case 19: goto L47;
                case 20: goto L47;
                case 21: goto L47;
                case 22: goto L47;
                case 23: goto L47;
                case 24: goto L47;
                case 25: goto L47;
                case 26: goto L47;
                case 27: goto L47;
                case 28: goto L47;
                case 29: goto L47;
                case 30: goto L47;
                case 31: goto L47;
                case 32: goto L47;
                case 33: goto L47;
                case 34: goto L47;
                case 35: goto L47;
                case 36: goto L47;
                case 37: goto L47;
                case 38: goto L47;
                case 39: goto L47;
                case 40: goto L47;
                case 41: goto L47;
                case 42: goto L47;
                case 43: goto L47;
                case 44: goto L47;
                case 45: goto L47;
                case 46: goto L47;
                case 47: goto L47;
                case 48: goto L47;
                case 49: goto L47;
                case 50: goto L3a;
                case 51: goto L1a;
                case 52: goto L1a;
                case 53: goto L1a;
                case 54: goto L1a;
                case 55: goto L1a;
                case 56: goto L1a;
                case 57: goto L1a;
                case 58: goto L1a;
                case 59: goto L1a;
                case 60: goto L1a;
                case 61: goto L1a;
                case 62: goto L1a;
                case 63: goto L1a;
                case 64: goto L1a;
                case 65: goto L1a;
                case 66: goto L1a;
                case 67: goto L1a;
                case 68: goto L1a;
                default: goto L18;
            }
        L18:
            goto L1c7
        L1a:
            int r3 = r1 + 2
            r2 = r2[r3]
            r2 = r2 & r4
            long r2 = (long) r2
            int r4 = com.google.android.gms.internal.cast.C4416i.e(r2, r8)
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r2, r9)
            if (r4 != r2) goto L1d5
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r5, r8)
            java.lang.Object r3 = com.google.android.gms.internal.cast.C4416i.i(r5, r9)
            boolean r2 = com.google.android.gms.internal.cast.s7.a(r2, r3)
            if (r2 != 0) goto L1c7
            goto L1d5
        L3a:
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r5, r8)
            java.lang.Object r3 = com.google.android.gms.internal.cast.C4416i.i(r5, r9)
            boolean r2 = com.google.android.gms.internal.cast.s7.a(r2, r3)
            goto L53
        L47:
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r5, r8)
            java.lang.Object r3 = com.google.android.gms.internal.cast.C4416i.i(r5, r9)
            boolean r2 = com.google.android.gms.internal.cast.s7.a(r2, r3)
        L53:
            if (r2 != 0) goto L1c7
            goto L1d5
        L57:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r5, r8)
            java.lang.Object r3 = com.google.android.gms.internal.cast.C4416i.i(r5, r9)
            boolean r2 = com.google.android.gms.internal.cast.s7.a(r2, r3)
            if (r2 == 0) goto L1d5
            goto L1c7
        L6d:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r5, r8)
            long r4 = com.google.android.gms.internal.cast.C4416i.g(r5, r9)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1d5
            goto L1c7
        L81:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r5, r8)
            int r3 = com.google.android.gms.internal.cast.C4416i.e(r5, r9)
            if (r2 != r3) goto L1d5
            goto L1c7
        L93:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r5, r8)
            long r4 = com.google.android.gms.internal.cast.C4416i.g(r5, r9)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1d5
            goto L1c7
        La7:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r5, r8)
            int r3 = com.google.android.gms.internal.cast.C4416i.e(r5, r9)
            if (r2 != r3) goto L1d5
            goto L1c7
        Lb9:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r5, r8)
            int r3 = com.google.android.gms.internal.cast.C4416i.e(r5, r9)
            if (r2 != r3) goto L1d5
            goto L1c7
        Lcb:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r5, r8)
            int r3 = com.google.android.gms.internal.cast.C4416i.e(r5, r9)
            if (r2 != r3) goto L1d5
            goto L1c7
        Ldd:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r5, r8)
            java.lang.Object r3 = com.google.android.gms.internal.cast.C4416i.i(r5, r9)
            boolean r2 = com.google.android.gms.internal.cast.s7.a(r2, r3)
            if (r2 == 0) goto L1d5
            goto L1c7
        Lf3:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r5, r8)
            java.lang.Object r3 = com.google.android.gms.internal.cast.C4416i.i(r5, r9)
            boolean r2 = com.google.android.gms.internal.cast.s7.a(r2, r3)
            if (r2 == 0) goto L1d5
            goto L1c7
        L109:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r5, r8)
            java.lang.Object r3 = com.google.android.gms.internal.cast.C4416i.i(r5, r9)
            boolean r2 = com.google.android.gms.internal.cast.s7.a(r2, r3)
            if (r2 == 0) goto L1d5
            goto L1c7
        L11f:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            com.google.android.gms.internal.cast.h r2 = com.google.android.gms.internal.cast.C4416i.f53152c
            boolean r3 = r2.b(r5, r8)
            boolean r2 = r2.b(r5, r9)
            if (r3 != r2) goto L1d5
            goto L1c7
        L133:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r5, r8)
            int r3 = com.google.android.gms.internal.cast.C4416i.e(r5, r9)
            if (r2 != r3) goto L1d5
            goto L1c7
        L145:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r5, r8)
            long r4 = com.google.android.gms.internal.cast.C4416i.g(r5, r9)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1d5
            goto L1c7
        L159:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r5, r8)
            int r3 = com.google.android.gms.internal.cast.C4416i.e(r5, r9)
            if (r2 != r3) goto L1d5
            goto L1c7
        L16a:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r5, r8)
            long r4 = com.google.android.gms.internal.cast.C4416i.g(r5, r9)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1d5
            goto L1c7
        L17d:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r5, r8)
            long r4 = com.google.android.gms.internal.cast.C4416i.g(r5, r9)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L1d5
            goto L1c7
        L190:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            com.google.android.gms.internal.cast.h r2 = com.google.android.gms.internal.cast.C4416i.f53152c
            float r3 = r2.d(r5, r8)
            int r3 = java.lang.Float.floatToIntBits(r3)
            float r2 = r2.d(r5, r9)
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r3 != r2) goto L1d5
            goto L1c7
        L1ab:
            boolean r2 = r7.v(r8, r9, r1)
            if (r2 == 0) goto L1d5
            com.google.android.gms.internal.cast.h r2 = com.google.android.gms.internal.cast.C4416i.f53152c
            double r3 = r2.f(r5, r8)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            double r5 = r2.f(r5, r9)
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 != 0) goto L1d5
        L1c7:
            int r1 = r1 + 3
            goto L2
        L1cb:
            com.google.android.gms.internal.cast.d r1 = r8.zzc
            com.google.android.gms.internal.cast.d r2 = r9.zzc
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1d6
        L1d5:
            return r0
        L1d6:
            boolean r7 = r7.f53195d
            if (r7 == 0) goto L1e7
            com.google.android.gms.internal.cast.I6 r8 = (com.google.android.gms.internal.cast.I6) r8
            com.google.android.gms.internal.cast.C6 r7 = r8.zzb
            com.google.android.gms.internal.cast.I6 r9 = (com.google.android.gms.internal.cast.I6) r9
            com.google.android.gms.internal.cast.C6 r8 = r9.zzb
            boolean r7 = r7.equals(r8)
            return r7
        L1e7:
            r7 = 1
            return r7
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void c(java.lang.Object r13, java.lang.Object r14) {
            r12 = this;
            boolean r0 = s(r13)
            if (r0 == 0) goto L216
            r14.getClass()
            r0 = 0
        La:
            int[] r1 = r12.f53192a
            int r2 = r1.length
            if (r0 >= r2) goto L1fb
            int r2 = r12.q(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r2 & r3
            int r2 = r(r2)
            r5 = r1[r0]
            long r8 = (long) r4
            switch(r2) {
                case 0: goto L1e3;
                case 1: goto L1cf;
                case 2: goto L1bd;
                case 3: goto L1ab;
                case 4: goto L199;
                case 5: goto L187;
                case 6: goto L175;
                case 7: goto L161;
                case 8: goto L14f;
                case 9: goto L14a;
                case 10: goto L138;
                case 11: goto L126;
                case 12: goto L114;
                case 13: goto L102;
                case 14: goto Lf0;
                case 15: goto Lde;
                case 16: goto Lcc;
                case 17: goto Lc7;
                case 18: goto L98;
                case 19: goto L98;
                case 20: goto L98;
                case 21: goto L98;
                case 22: goto L98;
                case 23: goto L98;
                case 24: goto L98;
                case 25: goto L98;
                case 26: goto L98;
                case 27: goto L98;
                case 28: goto L98;
                case 29: goto L98;
                case 30: goto L98;
                case 31: goto L98;
                case 32: goto L98;
                case 33: goto L98;
                case 34: goto L98;
                case 35: goto L98;
                case 36: goto L98;
                case 37: goto L98;
                case 38: goto L98;
                case 39: goto L98;
                case 40: goto L98;
                case 41: goto L98;
                case 42: goto L98;
                case 43: goto L98;
                case 44: goto L98;
                case 45: goto L98;
                case 46: goto L98;
                case 47: goto L98;
                case 48: goto L98;
                case 49: goto L98;
                case 50: goto L5b;
                case 51: goto L44;
                case 52: goto L44;
                case 53: goto L44;
                case 54: goto L44;
                case 55: goto L44;
                case 56: goto L44;
                case 57: goto L44;
                case 58: goto L44;
                case 59: goto L44;
                case 60: goto L40;
                case 61: goto L29;
                case 62: goto L29;
                case 63: goto L29;
                case 64: goto L29;
                case 65: goto L29;
                case 66: goto L29;
                case 67: goto L29;
                case 68: goto L25;
                default: goto L22;
            }
        L22:
            r7 = r13
            goto L1f6
        L25:
            r12.o(r13, r0, r14)
            goto L22
        L29:
            boolean r2 = r12.k(r5, r0, r14)
            if (r2 == 0) goto L22
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r8, r14)
            com.google.android.gms.internal.cast.C4416i.j(r8, r13, r2)
            int r2 = r0 + 2
            r1 = r1[r2]
            r1 = r1 & r3
            long r1 = (long) r1
            com.google.android.gms.internal.cast.C4416i.f(r5, r1, r13)
            goto L22
        L40:
            r12.o(r13, r0, r14)
            goto L22
        L44:
            boolean r2 = r12.k(r5, r0, r14)
            if (r2 == 0) goto L22
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r8, r14)
            com.google.android.gms.internal.cast.C4416i.j(r8, r13, r2)
            int r2 = r0 + 2
            r1 = r1[r2]
            r1 = r1 & r3
            long r1 = (long) r1
            com.google.android.gms.internal.cast.C4416i.f(r5, r1, r13)
            goto L22
        L5b:
            com.google.android.gms.internal.cast.B1 r1 = com.google.android.gms.internal.cast.s7.f53288a
            java.lang.Object r1 = com.google.android.gms.internal.cast.C4416i.i(r8, r13)
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r8, r14)
            com.google.android.gms.internal.cast.d7 r1 = (com.google.android.gms.internal.cast.d7) r1
            com.google.android.gms.internal.cast.d7 r2 = (com.google.android.gms.internal.cast.d7) r2
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L94
            boolean r3 = r1.f53116a
            if (r3 != 0) goto L88
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L7f
            com.google.android.gms.internal.cast.d7 r1 = new com.google.android.gms.internal.cast.d7
            r1.<init>()
            goto L88
        L7f:
            com.google.android.gms.internal.cast.d7 r3 = new com.google.android.gms.internal.cast.d7
            r3.<init>(r1)
            r1 = 1
            r3.f53116a = r1
            r1 = r3
        L88:
            r1.b()
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L94
            r1.putAll(r2)
        L94:
            com.google.android.gms.internal.cast.C4416i.j(r8, r13, r1)
            goto L22
        L98:
            java.lang.Object r1 = com.google.android.gms.internal.cast.C4416i.i(r8, r13)
            com.google.android.gms.internal.cast.P6 r1 = (com.google.android.gms.internal.cast.P6) r1
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r8, r14)
            com.google.android.gms.internal.cast.P6 r2 = (com.google.android.gms.internal.cast.P6) r2
            int r3 = r1.size()
            int r4 = r2.size()
            if (r3 <= 0) goto Lbe
            if (r4 <= 0) goto Lbe
            boolean r5 = r1.a()
            if (r5 != 0) goto Lbb
            int r4 = r4 + r3
            com.google.android.gms.internal.cast.P6 r1 = r1.m(r4)
        Lbb:
            r1.addAll(r2)
        Lbe:
            if (r3 > 0) goto Lc1
            goto Lc2
        Lc1:
            r2 = r1
        Lc2:
            com.google.android.gms.internal.cast.C4416i.j(r8, r13, r2)
            goto L22
        Lc7:
            r12.n(r13, r0, r14)
            goto L22
        Lcc:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.cast.C4416i.g(r8, r14)
            com.google.android.gms.internal.cast.C4416i.h(r13, r8, r1)
            r12.j(r0, r13)
            goto L22
        Lde:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.cast.C4416i.e(r8, r14)
            com.google.android.gms.internal.cast.C4416i.f(r1, r8, r13)
            r12.j(r0, r13)
            goto L22
        Lf0:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.cast.C4416i.g(r8, r14)
            com.google.android.gms.internal.cast.C4416i.h(r13, r8, r1)
            r12.j(r0, r13)
            goto L22
        L102:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.cast.C4416i.e(r8, r14)
            com.google.android.gms.internal.cast.C4416i.f(r1, r8, r13)
            r12.j(r0, r13)
            goto L22
        L114:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.cast.C4416i.e(r8, r14)
            com.google.android.gms.internal.cast.C4416i.f(r1, r8, r13)
            r12.j(r0, r13)
            goto L22
        L126:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.cast.C4416i.e(r8, r14)
            com.google.android.gms.internal.cast.C4416i.f(r1, r8, r13)
            r12.j(r0, r13)
            goto L22
        L138:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            java.lang.Object r1 = com.google.android.gms.internal.cast.C4416i.i(r8, r14)
            com.google.android.gms.internal.cast.C4416i.j(r8, r13, r1)
            r12.j(r0, r13)
            goto L22
        L14a:
            r12.n(r13, r0, r14)
            goto L22
        L14f:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            java.lang.Object r1 = com.google.android.gms.internal.cast.C4416i.i(r8, r14)
            com.google.android.gms.internal.cast.C4416i.j(r8, r13, r1)
            r12.j(r0, r13)
            goto L22
        L161:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            com.google.android.gms.internal.cast.h r1 = com.google.android.gms.internal.cast.C4416i.f53152c
            boolean r2 = r1.b(r8, r14)
            r1.c(r2, r8, r13)
            r12.j(r0, r13)
            goto L22
        L175:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.cast.C4416i.e(r8, r14)
            com.google.android.gms.internal.cast.C4416i.f(r1, r8, r13)
            r12.j(r0, r13)
            goto L22
        L187:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.cast.C4416i.g(r8, r14)
            com.google.android.gms.internal.cast.C4416i.h(r13, r8, r1)
            r12.j(r0, r13)
            goto L22
        L199:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.cast.C4416i.e(r8, r14)
            com.google.android.gms.internal.cast.C4416i.f(r1, r8, r13)
            r12.j(r0, r13)
            goto L22
        L1ab:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.cast.C4416i.g(r8, r14)
            com.google.android.gms.internal.cast.C4416i.h(r13, r8, r1)
            r12.j(r0, r13)
            goto L22
        L1bd:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.cast.C4416i.g(r8, r14)
            com.google.android.gms.internal.cast.C4416i.h(r13, r8, r1)
            r12.j(r0, r13)
            goto L22
        L1cf:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            com.google.android.gms.internal.cast.h r1 = com.google.android.gms.internal.cast.C4416i.f53152c
            float r2 = r1.d(r8, r14)
            r1.e(r13, r8, r2)
            r12.j(r0, r13)
            goto L22
        L1e3:
            boolean r1 = r12.i(r0, r14)
            if (r1 == 0) goto L22
            com.google.android.gms.internal.cast.h r6 = com.google.android.gms.internal.cast.C4416i.f53152c
            double r10 = r6.f(r8, r14)
            r7 = r13
            r6.g(r7, r8, r10)
            r12.j(r0, r7)
        L1f6:
            int r0 = r0 + 3
            r13 = r7
            goto La
        L1fb:
            r7 = r13
            com.google.android.gms.internal.cast.s7.b(r7, r14)
            boolean r12 = r12.f53195d
            if (r12 == 0) goto L215
            com.google.android.gms.internal.cast.I6 r14 = (com.google.android.gms.internal.cast.I6) r14
            com.google.android.gms.internal.cast.C6 r12 = r14.zzb
            com.google.android.gms.internal.cast.t7 r12 = r12.f52878a
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L210
            goto L215
        L210:
            r13 = r7
            com.google.android.gms.internal.cast.I6 r13 = (com.google.android.gms.internal.cast.I6) r13
            r12 = 0
            throw r12
        L215:
            return
        L216:
            r7 = r13
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = java.lang.String.valueOf(r7)
            java.lang.String r14 = "Mutating immutable message: "
            java.lang.String r13 = r14.concat(r13)
            r12.<init>(r13)
            throw r12
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final int d(com.google.android.gms.internal.cast.K6 r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r6 = 1
            sun.misc.Unsafe r7 = com.google.android.gms.internal.cast.l7.f53191j
            r8 = 0
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r8
            r4 = r2
            r10 = r4
            r3 = r9
        Lf:
            int[] r5 = r0.f53192a
            int r11 = r5.length
            if (r2 >= r11) goto L72d
            int r11 = r0.q(r2)
            int r13 = r(r11)
            r14 = r5[r2]
            int r15 = r2 + 2
            r5 = r5[r15]
            r15 = r5 & r9
            r16 = 0
            r12 = 17
            if (r13 > r12) goto L3c
            if (r15 == r3) goto L37
            if (r15 != r9) goto L30
            r4 = r8
            goto L36
        L30:
            long r3 = (long) r15
            int r3 = r7.getInt(r1, r3)
            r4 = r3
        L36:
            r3 = r15
        L37:
            int r5 = r5 >>> 20
            int r5 = r6 << r5
            goto L3d
        L3c:
            r5 = r8
        L3d:
            r11 = r11 & r9
            com.google.android.gms.internal.cast.D6 r12 = com.google.android.gms.internal.cast.D6.zzJ
            int r12 = r12.a()
            if (r13 < r12) goto L4b
            com.google.android.gms.internal.cast.D6 r12 = com.google.android.gms.internal.cast.D6.zzW
            r12.getClass()
        L4b:
            long r11 = (long) r11
            r15 = 8
            r9 = 4
            r17 = 63
            switch(r13) {
                case 0: goto L71a;
                case 1: goto L70c;
                case 2: goto L6f6;
                case 3: goto L6e0;
                case 4: goto L6c9;
                case 5: goto L6bb;
                case 6: goto L6ad;
                case 7: goto L69f;
                case 8: goto L674;
                case 9: goto L660;
                case 10: goto L641;
                case 11: goto L62c;
                case 12: goto L616;
                case 13: goto L609;
                case 14: goto L5f7;
                case 15: goto L5dd;
                case 16: goto L5be;
                case 17: goto L59d;
                case 18: goto L591;
                case 19: goto L585;
                case 20: goto L565;
                case 21: goto L549;
                case 22: goto L52d;
                case 23: goto L521;
                case 24: goto L515;
                case 25: goto L4fa;
                case 26: goto L49d;
                case 27: goto L45d;
                case 28: goto L42f;
                case 29: goto L415;
                case 30: goto L3fb;
                case 31: goto L3ef;
                case 32: goto L3e3;
                case 33: goto L3c9;
                case 34: goto L3aa;
                case 35: goto L38f;
                case 36: goto L374;
                case 37: goto L35c;
                case 38: goto L344;
                case 39: goto L32c;
                case 40: goto L311;
                case 41: goto L2f6;
                case 42: goto L2dc;
                case 43: goto L2c4;
                case 44: goto L2ac;
                case 45: goto L291;
                case 46: goto L276;
                case 47: goto L25e;
                case 48: goto L246;
                case 49: goto L212;
                case 50: goto L1e0;
                case 51: goto L1d2;
                case 52: goto L1c4;
                case 53: goto L1ae;
                case 54: goto L198;
                case 55: goto L181;
                case 56: goto L173;
                case 57: goto L165;
                case 58: goto L157;
                case 59: goto L12c;
                case 60: goto L118;
                case 61: goto Lf9;
                case 62: goto Le3;
                case 63: goto Lcd;
                case 64: goto Lbf;
                case 65: goto Lb1;
                case 66: goto L96;
                case 67: goto L79;
                case 68: goto L56;
                default: goto L54;
            }
        L54:
            goto L726
        L56:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            java.lang.Object r5 = r7.getObject(r1, r11)
            com.google.android.gms.internal.cast.i7 r5 = (com.google.android.gms.internal.cast.i7) r5
            com.google.android.gms.internal.cast.r7 r9 = r0.p(r2)
            com.google.android.gms.internal.cast.B1 r11 = com.google.android.gms.internal.cast.s7.f53288a
            int r11 = r14 << 3
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            int r11 = r11 + r11
            com.google.android.gms.internal.cast.j6 r5 = (com.google.android.gms.internal.cast.AbstractC4431j6) r5
            int r5 = r5.d(r9)
        L75:
            int r5 = r5 + r11
        L76:
            int r10 = r10 + r5
            goto L726
        L79:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            long r11 = u(r11, r1)
            long r13 = r11 + r11
            long r11 = r11 >> r17
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            long r11 = r11 ^ r13
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
        L92:
            int r9 = r9 + r5
            int r10 = r10 + r9
            goto L726
        L96:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r9 = t(r11, r1)
            int r11 = r9 + r9
            int r9 = r9 >> 31
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            r9 = r9 ^ r11
            int r10 = J3.C1362t.c(r9, r5, r10)
            goto L726
        Lb1:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r10 = J3.C1362t.c(r5, r15, r10)
            goto L726
        Lbf:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r10 = J3.C1362t.c(r5, r9, r10)
            goto L726
        Lcd:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r9 = t(r11, r1)
            long r11 = (long) r9
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
            goto L92
        Le3:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r9 = t(r11, r1)
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            int r10 = J3.C1362t.c(r9, r5, r10)
            goto L726
        Lf9:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            java.lang.Object r9 = r7.getObject(r1, r11)
            com.google.android.gms.internal.cast.s6 r9 = (com.google.android.gms.internal.cast.AbstractC4502s6) r9
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            int r9 = r9.f()
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
        L113:
            int r11 = r11 + r9
            int r11 = r11 + r5
            int r10 = r10 + r11
            goto L726
        L118:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            java.lang.Object r5 = r7.getObject(r1, r11)
            com.google.android.gms.internal.cast.r7 r9 = r0.p(r2)
            int r5 = com.google.android.gms.internal.cast.s7.z(r14, r5, r9)
            goto L76
        L12c:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            java.lang.Object r9 = r7.getObject(r1, r11)
            boolean r11 = r9 instanceof com.google.android.gms.internal.cast.AbstractC4502s6
            if (r11 == 0) goto L14b
            com.google.android.gms.internal.cast.s6 r9 = (com.google.android.gms.internal.cast.AbstractC4502s6) r9
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            int r9 = r9.f()
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            goto L113
        L14b:
            java.lang.String r9 = (java.lang.String) r9
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.d(r9)
            goto L92
        L157:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r10 = J3.C1362t.c(r5, r6, r10)
            goto L726
        L165:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r10 = J3.C1362t.c(r5, r9, r10)
            goto L726
        L173:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r10 = J3.C1362t.c(r5, r15, r10)
            goto L726
        L181:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r9 = t(r11, r1)
            long r11 = (long) r9
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
            goto L92
        L198:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            long r11 = u(r11, r1)
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
            goto L92
        L1ae:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            long r11 = u(r11, r1)
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
            goto L92
        L1c4:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r10 = J3.C1362t.c(r5, r9, r10)
            goto L726
        L1d2:
            boolean r5 = r0.k(r14, r2, r1)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r10 = J3.C1362t.c(r5, r15, r10)
            goto L726
        L1e0:
            java.lang.Object r5 = r7.getObject(r1, r11)
            int r9 = r2 / 3
            java.lang.Object[] r11 = r0.f53193b
            int r9 = r9 + r9
            r9 = r11[r9]
            com.google.android.gms.internal.cast.d7 r5 = (com.google.android.gms.internal.cast.d7) r5
            com.google.android.gms.internal.cast.c7 r9 = (com.google.android.gms.internal.cast.c7) r9
            boolean r9 = r5.isEmpty()
            if (r9 != 0) goto L726
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            boolean r9 = r5.hasNext()
            if (r9 != 0) goto L205
            goto L726
        L205:
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r0.getKey()
            r0.getValue()
            throw r16
        L212:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.r7 r9 = r0.p(r2)
            com.google.android.gms.internal.cast.B1 r11 = com.google.android.gms.internal.cast.s7.f53288a
            int r11 = r5.size()
            if (r11 != 0) goto L226
            r13 = r8
            goto L243
        L226:
            r12 = r8
            r13 = r12
        L228:
            if (r12 >= r11) goto L243
            java.lang.Object r15 = r5.get(r12)
            com.google.android.gms.internal.cast.i7 r15 = (com.google.android.gms.internal.cast.i7) r15
            int r16 = r14 << 3
            int r16 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r16)
            int r16 = r16 + r16
            com.google.android.gms.internal.cast.j6 r15 = (com.google.android.gms.internal.cast.AbstractC4431j6) r15
            int r15 = r15.d(r9)
            int r15 = r15 + r16
            int r13 = r13 + r15
            int r12 = r12 + r6
            goto L228
        L243:
            int r10 = r10 + r13
            goto L726
        L246:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.s(r5)
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L25e:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.w(r5)
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L276:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r5 = r5.size()
            int r5 = r5 * r15
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L291:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r11 = com.google.android.gms.internal.cast.s7.f53288a
            int r5 = r5.size()
            int r5 = r5 * r9
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L2ac:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.t(r5)
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L2c4:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.v(r5)
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L2dc:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r5 = r5.size()
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L2f6:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r11 = com.google.android.gms.internal.cast.s7.f53288a
            int r5 = r5.size()
            int r5 = r5 * r9
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L311:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r5 = r5.size()
            int r5 = r5 * r15
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L32c:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.u(r5)
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L344:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.r(r5)
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L35c:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.q(r5)
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L374:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r11 = com.google.android.gms.internal.cast.s7.f53288a
            int r5 = r5.size()
            int r5 = r5 * r9
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L38f:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r5 = r5.size()
            int r5 = r5 * r15
            if (r5 <= 0) goto L726
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L113
        L3aa:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L3ba
        L3b8:
            r11 = r8
            goto L3c6
        L3ba:
            int r11 = r14 << 3
            int r5 = com.google.android.gms.internal.cast.s7.s(r5)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
        L3c4:
            int r11 = r11 * r9
            int r11 = r11 + r5
        L3c6:
            int r10 = r10 + r11
            goto L726
        L3c9:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L3d8
            goto L3b8
        L3d8:
            int r11 = r14 << 3
            int r5 = com.google.android.gms.internal.cast.s7.w(r5)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            goto L3c4
        L3e3:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.y(r14, r5)
            goto L76
        L3ef:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.x(r14, r5)
            goto L76
        L3fb:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L40a
            goto L3b8
        L40a:
            int r11 = r14 << 3
            int r5 = com.google.android.gms.internal.cast.s7.t(r5)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            goto L3c4
        L415:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L424
            goto L3b8
        L424:
            int r11 = r14 << 3
            int r5 = com.google.android.gms.internal.cast.s7.v(r5)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            goto L3c4
        L42f:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L43f
            goto L3b8
        L43f:
            int r11 = r14 << 3
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            int r11 = r11 * r9
            r9 = r8
        L447:
            int r12 = r5.size()
            if (r9 >= r12) goto L3c6
            java.lang.Object r12 = r5.get(r9)
            com.google.android.gms.internal.cast.s6 r12 = (com.google.android.gms.internal.cast.AbstractC4502s6) r12
            int r12 = r12.f()
            int r11 = J3.C1362t.c(r12, r12, r11)
            int r9 = r9 + r6
            goto L447
        L45d:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.r7 r9 = r0.p(r2)
            com.google.android.gms.internal.cast.B1 r11 = com.google.android.gms.internal.cast.s7.f53288a
            int r11 = r5.size()
            if (r11 != 0) goto L471
            r12 = r8
            goto L49a
        L471:
            int r12 = r14 << 3
            int r12 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r12)
            int r12 = r12 * r11
            r13 = r8
        L479:
            if (r13 >= r11) goto L49a
            java.lang.Object r14 = r5.get(r13)
            boolean r15 = r14 instanceof com.google.android.gms.internal.cast.W6
            if (r15 == 0) goto L48e
            com.google.android.gms.internal.cast.W6 r14 = (com.google.android.gms.internal.cast.W6) r14
            int r14 = r14.a()
            int r12 = J3.C1362t.c(r14, r14, r12)
            goto L498
        L48e:
            com.google.android.gms.internal.cast.j6 r14 = (com.google.android.gms.internal.cast.AbstractC4431j6) r14
            int r14 = r14.d(r9)
            int r12 = J3.C1362t.c(r14, r14, r12)
        L498:
            int r13 = r13 + r6
            goto L479
        L49a:
            int r10 = r10 + r12
            goto L726
        L49d:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L4ad
            goto L3b8
        L4ad:
            int r11 = r14 << 3
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            int r11 = r11 * r9
            boolean r12 = r5 instanceof com.google.android.gms.internal.cast.X6
            if (r12 == 0) goto L4da
            com.google.android.gms.internal.cast.X6 r5 = (com.google.android.gms.internal.cast.X6) r5
            r12 = r8
        L4bb:
            if (r12 >= r9) goto L3c6
            java.lang.Object r13 = r5.a()
            boolean r14 = r13 instanceof com.google.android.gms.internal.cast.AbstractC4502s6
            if (r14 == 0) goto L4d0
            com.google.android.gms.internal.cast.s6 r13 = (com.google.android.gms.internal.cast.AbstractC4502s6) r13
            int r13 = r13.f()
            int r11 = J3.C1362t.c(r13, r13, r11)
            goto L4d8
        L4d0:
            java.lang.String r13 = (java.lang.String) r13
            int r13 = com.google.android.gms.internal.cast.AbstractC4526v6.d(r13)
            int r13 = r13 + r11
            r11 = r13
        L4d8:
            int r12 = r12 + r6
            goto L4bb
        L4da:
            r12 = r8
        L4db:
            if (r12 >= r9) goto L3c6
            java.lang.Object r13 = r5.get(r12)
            boolean r14 = r13 instanceof com.google.android.gms.internal.cast.AbstractC4502s6
            if (r14 == 0) goto L4f0
            com.google.android.gms.internal.cast.s6 r13 = (com.google.android.gms.internal.cast.AbstractC4502s6) r13
            int r13 = r13.f()
            int r11 = J3.C1362t.c(r13, r13, r11)
            goto L4f8
        L4f0:
            java.lang.String r13 = (java.lang.String) r13
            int r13 = com.google.android.gms.internal.cast.AbstractC4526v6.d(r13)
            int r13 = r13 + r11
            r11 = r13
        L4f8:
            int r12 = r12 + r6
            goto L4db
        L4fa:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r5 = r5.size()
            if (r5 != 0) goto L50a
        L508:
            r9 = r8
            goto L512
        L50a:
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r9 = r9 + r6
            int r9 = r9 * r5
        L512:
            int r10 = r10 + r9
            goto L726
        L515:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.x(r14, r5)
            goto L76
        L521:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.y(r14, r5)
            goto L76
        L52d:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L53d
            goto L3b8
        L53d:
            int r11 = r14 << 3
            int r5 = com.google.android.gms.internal.cast.s7.u(r5)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            goto L3c4
        L549:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L559
            goto L3b8
        L559:
            int r11 = r14 << 3
            int r5 = com.google.android.gms.internal.cast.s7.r(r5)
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            goto L3c4
        L565:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            int r9 = r5.size()
            if (r9 != 0) goto L574
            goto L508
        L574:
            int r9 = r14 << 3
            int r11 = com.google.android.gms.internal.cast.s7.q(r5)
            int r5 = r5.size()
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r9)
            int r9 = r9 * r5
            int r9 = r9 + r11
            goto L512
        L585:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.x(r14, r5)
            goto L76
        L591:
            java.lang.Object r5 = r7.getObject(r1, r11)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.cast.s7.y(r14, r5)
            goto L76
        L59d:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L726
            java.lang.Object r5 = r7.getObject(r1, r11)
            com.google.android.gms.internal.cast.i7 r5 = (com.google.android.gms.internal.cast.i7) r5
            com.google.android.gms.internal.cast.r7 r9 = r0.p(r2)
            com.google.android.gms.internal.cast.B1 r11 = com.google.android.gms.internal.cast.s7.f53288a
            int r11 = r14 << 3
            int r11 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r11)
            int r11 = r11 + r11
            com.google.android.gms.internal.cast.j6 r5 = (com.google.android.gms.internal.cast.AbstractC4431j6) r5
            int r5 = r5.d(r9)
            goto L75
        L5be:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            long r11 = r7.getLong(r1, r11)
            long r13 = r11 + r11
            long r11 = r11 >> r17
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            long r11 = r11 ^ r13
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
        L5d7:
            int r5 = r5 + r0
            int r10 = r10 + r5
        L5d9:
            r0 = r18
            goto L726
        L5dd:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            int r5 = r7.getInt(r1, r11)
            int r9 = r5 + r5
            int r5 = r5 >> 31
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            r5 = r5 ^ r9
            int r10 = J3.C1362t.c(r5, r0, r10)
            goto L5d9
        L5f7:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L603
            int r0 = r14 << 3
            int r10 = J3.C1362t.c(r0, r15, r10)
        L603:
            r0 = r18
            r1 = r19
            goto L726
        L609:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L603
            int r0 = r14 << 3
            int r10 = J3.C1362t.c(r0, r9, r10)
            goto L603
        L616:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            int r5 = r7.getInt(r1, r11)
            long r11 = (long) r5
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
            goto L5d7
        L62c:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            int r5 = r7.getInt(r1, r11)
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r10 = J3.C1362t.c(r5, r0, r10)
            goto L5d9
        L641:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            java.lang.Object r5 = r7.getObject(r1, r11)
            com.google.android.gms.internal.cast.s6 r5 = (com.google.android.gms.internal.cast.AbstractC4502s6) r5
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r5 = r5.f()
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
        L65b:
            int r9 = r9 + r5
            int r9 = r9 + r0
            int r10 = r10 + r9
            goto L5d9
        L660:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L726
            java.lang.Object r5 = r7.getObject(r1, r11)
            com.google.android.gms.internal.cast.r7 r9 = r0.p(r2)
            int r5 = com.google.android.gms.internal.cast.s7.z(r14, r5, r9)
            goto L76
        L674:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            java.lang.Object r5 = r7.getObject(r1, r11)
            boolean r9 = r5 instanceof com.google.android.gms.internal.cast.AbstractC4502s6
            if (r9 == 0) goto L693
            com.google.android.gms.internal.cast.s6 r5 = (com.google.android.gms.internal.cast.AbstractC4502s6) r5
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r5 = r5.f()
            int r9 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r5)
            goto L65b
        L693:
            java.lang.String r5 = (java.lang.String) r5
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.d(r5)
            goto L5d7
        L69f:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L603
            int r0 = r14 << 3
            int r10 = J3.C1362t.c(r0, r6, r10)
            goto L603
        L6ad:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L603
            int r0 = r14 << 3
            int r10 = J3.C1362t.c(r0, r9, r10)
            goto L603
        L6bb:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L603
            int r0 = r14 << 3
            int r10 = J3.C1362t.c(r0, r15, r10)
            goto L603
        L6c9:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            int r5 = r7.getInt(r1, r11)
            long r11 = (long) r5
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
            goto L5d7
        L6e0:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            long r11 = r7.getLong(r1, r11)
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
            goto L5d7
        L6f6:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L5d9
            int r0 = r14 << 3
            long r11 = r7.getLong(r1, r11)
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r5 = com.google.android.gms.internal.cast.AbstractC4526v6.c(r11)
            goto L5d7
        L70c:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L603
            int r0 = r14 << 3
            int r10 = J3.C1362t.c(r0, r9, r10)
            goto L603
        L71a:
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L726
            int r5 = r14 << 3
            int r10 = J3.C1362t.c(r5, r15, r10)
        L726:
            int r2 = r2 + 3
            r9 = 1048575(0xfffff, float:1.469367E-39)
            goto Lf
        L72d:
            r16 = 0
            com.google.android.gms.internal.cast.d r2 = r1.zzc
            int r3 = r2.f53098c
            r4 = -1
            if (r3 != r4) goto L739
            r2.f53098c = r8
            r3 = r8
        L739:
            int r3 = r3 + r10
            boolean r0 = r0.f53195d
            if (r0 == 0) goto L779
            r0 = r1
            com.google.android.gms.internal.cast.I6 r0 = (com.google.android.gms.internal.cast.I6) r0
            com.google.android.gms.internal.cast.C6 r0 = r0.zzb
            com.google.android.gms.internal.cast.t7 r0 = r0.f52878a
            int r1 = r0.f53369b
            if (r1 > 0) goto L76b
            java.util.Set r0 = r0.c()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L758
            goto L779
        L758:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.google.android.gms.internal.cast.B6 r1 = (com.google.android.gms.internal.cast.B6) r1
            r0.getValue()
            r1.b()
            throw r16
        L76b:
            com.google.android.gms.internal.cast.u7 r0 = r0.b(r8)
            java.lang.Comparable r1 = r0.f53328a
            com.google.android.gms.internal.cast.B6 r1 = (com.google.android.gms.internal.cast.B6) r1
            java.lang.Object r0 = r0.f53329b
            r1.b()
            throw r16
        L779:
            return r3
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final int e(com.google.android.gms.internal.cast.K6 r11) {
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            int[] r2 = r10.f53192a
            int r3 = r2.length
            if (r0 >= r3) goto L23e
            int r3 = r10.q(r0)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            int r3 = r(r3)
            r2 = r2[r0]
            long r4 = (long) r4
            r6 = 1237(0x4d5, float:1.733E-42)
            r7 = 1231(0x4cf, float:1.725E-42)
            r8 = 37
            r9 = 32
            switch(r3) {
                case 0: goto L22a;
                case 1: goto L21c;
                case 2: goto L212;
                case 3: goto L208;
                case 4: goto L200;
                case 5: goto L1f6;
                case 6: goto L1ee;
                case 7: goto L1e0;
                case 8: goto L1d2;
                case 9: goto L1c5;
                case 10: goto L1b9;
                case 11: goto L1b1;
                case 12: goto L1a9;
                case 13: goto L1a1;
                case 14: goto L197;
                case 15: goto L18f;
                case 16: goto L185;
                case 17: goto L176;
                case 18: goto L16a;
                case 19: goto L16a;
                case 20: goto L16a;
                case 21: goto L16a;
                case 22: goto L16a;
                case 23: goto L16a;
                case 24: goto L16a;
                case 25: goto L16a;
                case 26: goto L16a;
                case 27: goto L16a;
                case 28: goto L16a;
                case 29: goto L16a;
                case 30: goto L16a;
                case 31: goto L16a;
                case 32: goto L16a;
                case 33: goto L16a;
                case 34: goto L16a;
                case 35: goto L16a;
                case 36: goto L16a;
                case 37: goto L16a;
                case 38: goto L16a;
                case 39: goto L16a;
                case 40: goto L16a;
                case 41: goto L16a;
                case 42: goto L16a;
                case 43: goto L16a;
                case 44: goto L16a;
                case 45: goto L16a;
                case 46: goto L16a;
                case 47: goto L16a;
                case 48: goto L16a;
                case 49: goto L16a;
                case 50: goto L15e;
                case 51: goto L144;
                case 52: goto L12c;
                case 53: goto L11c;
                case 54: goto L10c;
                case 55: goto Lfe;
                case 56: goto Lee;
                case 57: goto Le0;
                case 58: goto Lc5;
                case 59: goto Lb1;
                case 60: goto La0;
                case 61: goto L8f;
                case 62: goto L82;
                case 63: goto L75;
                case 64: goto L68;
                case 65: goto L59;
                case 66: goto L4c;
                case 67: goto L37;
                case 68: goto L23;
                default: goto L21;
            }
        L21:
            goto L23a
        L23:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            int r2 = r2.hashCode()
        L33:
            int r2 = r2 + r1
            r1 = r2
            goto L23a
        L37:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            long r2 = u(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
        L45:
            long r4 = r2 >>> r9
            long r2 = r2 ^ r4
            int r2 = (int) r2
            int r1 = r1 + r2
            goto L23a
        L4c:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            int r2 = t(r4, r11)
            goto L33
        L59:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            long r2 = u(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L68:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            int r2 = t(r4, r11)
            goto L33
        L75:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            int r2 = t(r4, r11)
            goto L33
        L82:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            int r2 = t(r4, r11)
            goto L33
        L8f:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            int r2 = r2.hashCode()
            goto L33
        La0:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            int r2 = r2.hashCode()
            goto L33
        Lb1:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.hashCode()
            goto L33
        Lc5:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.nio.charset.Charset r3 = com.google.android.gms.internal.cast.Q6.f52973a
            if (r2 == 0) goto Ldc
        Ldb:
            r6 = r7
        Ldc:
            int r6 = r6 + r1
            r1 = r6
            goto L23a
        Le0:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            int r2 = t(r4, r11)
            goto L33
        Lee:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            long r2 = u(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        Lfe:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            int r2 = t(r4, r11)
            goto L33
        L10c:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            long r2 = u(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L11c:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            long r2 = u(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L12c:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L33
        L144:
            boolean r2 = r10.k(r2, r0, r11)
            if (r2 == 0) goto L23a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            java.lang.Double r2 = (java.lang.Double) r2
            double r2 = r2.doubleValue()
            long r2 = java.lang.Double.doubleToLongBits(r2)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L15e:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            int r2 = r2.hashCode()
            goto L33
        L16a:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            int r2 = r2.hashCode()
            goto L33
        L176:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            if (r2 == 0) goto L182
            int r8 = r2.hashCode()
        L182:
            int r1 = r1 + r8
            goto L23a
        L185:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L18f:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r4, r11)
            goto L33
        L197:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L1a1:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r4, r11)
            goto L33
        L1a9:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r4, r11)
            goto L33
        L1b1:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r4, r11)
            goto L33
        L1b9:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            int r2 = r2.hashCode()
            goto L33
        L1c5:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            if (r2 == 0) goto L182
            int r8 = r2.hashCode()
            goto L182
        L1d2:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r11)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.hashCode()
            goto L33
        L1e0:
            int r1 = r1 * 53
            com.google.android.gms.internal.cast.h r2 = com.google.android.gms.internal.cast.C4416i.f53152c
            boolean r2 = r2.b(r4, r11)
            java.nio.charset.Charset r3 = com.google.android.gms.internal.cast.Q6.f52973a
            if (r2 == 0) goto Ldc
            goto Ldb
        L1ee:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r4, r11)
            goto L33
        L1f6:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L200:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r4, r11)
            goto L33
        L208:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L212:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.cast.C4416i.g(r4, r11)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L21c:
            int r1 = r1 * 53
            com.google.android.gms.internal.cast.h r2 = com.google.android.gms.internal.cast.C4416i.f53152c
            float r2 = r2.d(r4, r11)
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L33
        L22a:
            int r1 = r1 * 53
            com.google.android.gms.internal.cast.h r2 = com.google.android.gms.internal.cast.C4416i.f53152c
            double r2 = r2.f(r4, r11)
            long r2 = java.lang.Double.doubleToLongBits(r2)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.cast.Q6.f52973a
            goto L45
        L23a:
            int r0 = r0 + 3
            goto L2
        L23e:
            int r1 = r1 * 53
            com.google.android.gms.internal.cast.d r0 = r11.zzc
            r0.getClass()
            r0 = 506991(0x7bc6f, float:7.10446E-40)
            int r1 = r1 + r0
            boolean r10 = r10.f53195d
            if (r10 == 0) goto L25b
            int r1 = r1 * 53
            com.google.android.gms.internal.cast.I6 r11 = (com.google.android.gms.internal.cast.I6) r11
            com.google.android.gms.internal.cast.C6 r10 = r11.zzb
            com.google.android.gms.internal.cast.t7 r10 = r10.f52878a
            int r10 = r10.hashCode()
            int r10 = r10 + r1
            return r10
        L25b:
            return r1
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void f(java.lang.Object r23, com.google.android.gms.internal.cast.C4534w6 r24) throws java.io.IOException {
            r22 = this;
            r0 = r22
            r1 = r23
            r6 = r24
            r7 = 3
            boolean r2 = r0.f53195d
            if (r2 == 0) goto L24
            r2 = r1
            com.google.android.gms.internal.cast.I6 r2 = (com.google.android.gms.internal.cast.I6) r2
            com.google.android.gms.internal.cast.C6 r2 = r2.zzb
            com.google.android.gms.internal.cast.t7 r3 = r2.f52878a
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L24
            java.util.Iterator r2 = r2.b()
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            r10 = r2
            goto L25
        L24:
            r10 = 0
        L25:
            sun.misc.Unsafe r11 = com.google.android.gms.internal.cast.l7.f53191j
            r12 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r12
            r2 = 0
            r4 = 0
        L2d:
            int[] r5 = r0.f53192a
            int r14 = r5.length
            if (r2 >= r14) goto L599
            int r14 = r0.q(r2)
            int r15 = r(r14)
            r16 = 0
            r9 = r5[r2]
            r13 = 17
            if (r15 > r13) goto L61
            int r13 = r2 + 2
            r13 = r5[r13]
            r17 = 1
            r8 = r13 & r12
            if (r8 == r3) goto L57
            if (r8 != r12) goto L50
            r4 = 0
            goto L56
        L50:
            long r3 = (long) r8
            int r3 = r11.getInt(r1, r3)
            r4 = r3
        L56:
            r3 = r8
        L57:
            int r8 = r13 >>> 20
            int r8 = r17 << r8
            r21 = r8
            r8 = r5
            r5 = r21
            goto L65
        L61:
            r17 = 1
            r8 = r5
            r5 = 0
        L65:
            if (r10 != 0) goto L592
            r13 = r14 & r12
            long r13 = (long) r13
            r18 = 63
            com.google.android.gms.internal.cast.t6 r12 = r6.f53357a
            switch(r15) {
                case 0: goto L576;
                case 1: goto L561;
                case 2: goto L552;
                case 3: goto L543;
                case 4: goto L534;
                case 5: goto L525;
                case 6: goto L516;
                case 7: goto L504;
                case 8: goto L4e7;
                case 9: goto L4d3;
                case 10: goto L4c1;
                case 11: goto L4b1;
                case 12: goto L4a1;
                case 13: goto L491;
                case 14: goto L481;
                case 15: goto L46c;
                case 16: goto L456;
                case 17: goto L439;
                case 18: goto L42b;
                case 19: goto L41d;
                case 20: goto L40f;
                case 21: goto L401;
                case 22: goto L3f3;
                case 23: goto L3e5;
                case 24: goto L3d7;
                case 25: goto L3c9;
                case 26: goto L377;
                case 27: goto L34e;
                case 28: goto L325;
                case 29: goto L318;
                case 30: goto L30b;
                case 31: goto L2fe;
                case 32: goto L2f1;
                case 33: goto L2e4;
                case 34: goto L2d3;
                case 35: goto L2c4;
                case 36: goto L2b5;
                case 37: goto L2a6;
                case 38: goto L297;
                case 39: goto L288;
                case 40: goto L279;
                case 41: goto L26a;
                case 42: goto L25b;
                case 43: goto L24c;
                case 44: goto L23d;
                case 45: goto L22e;
                case 46: goto L21f;
                case 47: goto L210;
                case 48: goto L201;
                case 49: goto L1d1;
                case 50: goto L1c0;
                case 51: goto L1a7;
                case 52: goto L18e;
                case 53: goto L17f;
                case 54: goto L170;
                case 55: goto L161;
                case 56: goto L152;
                case 57: goto L143;
                case 58: goto L12e;
                case 59: goto L112;
                case 60: goto Lff;
                case 61: goto Lee;
                case 62: goto Le0;
                case 63: goto Ld2;
                case 64: goto Lc4;
                case 65: goto Lb6;
                case 66: goto La3;
                case 67: goto L8f;
                case 68: goto L74;
                default: goto L71;
            }
        L71:
            r15 = 0
            goto L58a
        L74:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            java.lang.Object r5 = r11.getObject(r1, r13)
            com.google.android.gms.internal.cast.r7 r8 = r0.p(r2)
            com.google.android.gms.internal.cast.j6 r5 = (com.google.android.gms.internal.cast.AbstractC4431j6) r5
            r12.e(r9, r7)
            r8.f(r5, r6)
            r5 = 4
            r12.e(r9, r5)
            goto L71
        L8f:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            long r13 = u(r13, r1)
            long r19 = r13 + r13
            long r13 = r13 >> r18
            long r13 = r19 ^ r13
            r12.i(r9, r13)
            goto L71
        La3:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            int r5 = t(r13, r1)
            int r8 = r5 + r5
            int r5 = r5 >> 31
            r5 = r5 ^ r8
            r12.g(r9, r5)
            goto L71
        Lb6:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            long r13 = u(r13, r1)
            r12.j(r9, r13)
            goto L71
        Lc4:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            int r5 = t(r13, r1)
            r12.h(r9, r5)
            goto L71
        Ld2:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            int r5 = t(r13, r1)
            r12.f(r9, r5)
            goto L71
        Le0:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            int r5 = t(r13, r1)
            r12.g(r9, r5)
            goto L71
        Lee:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            java.lang.Object r5 = r11.getObject(r1, r13)
            com.google.android.gms.internal.cast.s6 r5 = (com.google.android.gms.internal.cast.AbstractC4502s6) r5
            r12.m(r9, r5)
            goto L71
        Lff:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            java.lang.Object r5 = r11.getObject(r1, r13)
            com.google.android.gms.internal.cast.r7 r8 = r0.p(r2)
            r6.a(r9, r5, r8)
            goto L71
        L112:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            java.lang.Object r5 = r11.getObject(r1, r13)
            boolean r8 = r5 instanceof java.lang.String
            if (r8 == 0) goto L127
            java.lang.String r5 = (java.lang.String) r5
            r12.l(r9, r5)
            goto L71
        L127:
            com.google.android.gms.internal.cast.s6 r5 = (com.google.android.gms.internal.cast.AbstractC4502s6) r5
            r12.m(r9, r5)
            goto L71
        L12e:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            java.lang.Object r5 = com.google.android.gms.internal.cast.C4416i.i(r13, r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r12.k(r9, r5)
            goto L71
        L143:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            int r5 = t(r13, r1)
            r12.h(r9, r5)
            goto L71
        L152:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            long r13 = u(r13, r1)
            r12.j(r9, r13)
            goto L71
        L161:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            int r5 = t(r13, r1)
            r12.f(r9, r5)
            goto L71
        L170:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            long r13 = u(r13, r1)
            r12.i(r9, r13)
            goto L71
        L17f:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            long r13 = u(r13, r1)
            r12.i(r9, r13)
            goto L71
        L18e:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            java.lang.Object r5 = com.google.android.gms.internal.cast.C4416i.i(r13, r1)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r12.h(r9, r5)
            goto L71
        L1a7:
            boolean r5 = r0.k(r9, r2, r1)
            if (r5 == 0) goto L71
            java.lang.Object r5 = com.google.android.gms.internal.cast.C4416i.i(r13, r1)
            java.lang.Double r5 = (java.lang.Double) r5
            double r13 = r5.doubleValue()
            long r13 = java.lang.Double.doubleToRawLongBits(r13)
            r12.j(r9, r13)
            goto L71
        L1c0:
            java.lang.Object r5 = r11.getObject(r1, r13)
            if (r5 != 0) goto L1c8
            goto L71
        L1c8:
            int r2 = r2 / r7
            java.lang.Object[] r0 = r0.f53193b
            int r2 = r2 + r2
            r0 = r0[r2]
            com.google.android.gms.internal.cast.c7 r0 = (com.google.android.gms.internal.cast.c7) r0
            throw r16
        L1d1:
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.r7 r9 = r0.p(r2)
            com.google.android.gms.internal.cast.B1 r13 = com.google.android.gms.internal.cast.s7.f53288a
            if (r8 == 0) goto L71
            boolean r13 = r8.isEmpty()
            if (r13 != 0) goto L71
            r13 = 0
        L1e8:
            int r14 = r8.size()
            if (r13 >= r14) goto L71
            java.lang.Object r14 = r8.get(r13)
            com.google.android.gms.internal.cast.j6 r14 = (com.google.android.gms.internal.cast.AbstractC4431j6) r14
            r12.e(r5, r7)
            r9.f(r14, r6)
            r14 = 4
            r12.e(r5, r14)
            int r13 = r13 + 1
            goto L1e8
        L201:
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r9 = r17
            com.google.android.gms.internal.cast.s7.g(r5, r8, r6, r9)
            goto L71
        L210:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.l(r5, r8, r6, r9)
            goto L71
        L21f:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.i(r5, r8, r6, r9)
            goto L71
        L22e:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.n(r5, r8, r6, r9)
            goto L71
        L23d:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.o(r5, r8, r6, r9)
            goto L71
        L24c:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.k(r5, r8, r6, r9)
            goto L71
        L25b:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.p(r5, r8, r6, r9)
            goto L71
        L26a:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.m(r5, r8, r6, r9)
            goto L71
        L279:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.h(r5, r8, r6, r9)
            goto L71
        L288:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.j(r5, r8, r6, r9)
            goto L71
        L297:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.f(r5, r8, r6, r9)
            goto L71
        L2a6:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.e(r5, r8, r6, r9)
            goto L71
        L2b5:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.d(r5, r8, r6, r9)
            goto L71
        L2c4:
            r9 = r17
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.c(r5, r8, r6, r9)
            goto L71
        L2d3:
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r9 = 0
            com.google.android.gms.internal.cast.s7.g(r5, r8, r6, r9)
        L2df:
            r15 = r9
        L2e0:
            r17 = 1
            goto L58a
        L2e4:
            r9 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.l(r5, r8, r6, r9)
            goto L2df
        L2f1:
            r9 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.i(r5, r8, r6, r9)
            goto L2df
        L2fe:
            r9 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.n(r5, r8, r6, r9)
            goto L2df
        L30b:
            r9 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.o(r5, r8, r6, r9)
            goto L2df
        L318:
            r9 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.k(r5, r8, r6, r9)
            goto L2df
        L325:
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            if (r8 == 0) goto L34c
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto L34c
            r9 = 0
        L338:
            int r13 = r8.size()
            if (r9 >= r13) goto L34c
            java.lang.Object r13 = r8.get(r9)
            com.google.android.gms.internal.cast.s6 r13 = (com.google.android.gms.internal.cast.AbstractC4502s6) r13
            r12.m(r5, r13)
            r17 = 1
            int r9 = r9 + 1
            goto L338
        L34c:
            r15 = 0
            goto L2e0
        L34e:
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.r7 r9 = r0.p(r2)
            com.google.android.gms.internal.cast.B1 r12 = com.google.android.gms.internal.cast.s7.f53288a
            if (r8 == 0) goto L34c
            boolean r12 = r8.isEmpty()
            if (r12 != 0) goto L34c
            r12 = 0
        L365:
            int r13 = r8.size()
            if (r12 >= r13) goto L34c
            java.lang.Object r13 = r8.get(r12)
            r6.a(r5, r13, r9)
            r17 = 1
            int r12 = r12 + 1
            goto L365
        L377:
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.B1 r9 = com.google.android.gms.internal.cast.s7.f53288a
            if (r8 == 0) goto L3c5
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto L3c5
            boolean r9 = r8 instanceof com.google.android.gms.internal.cast.X6
            if (r9 == 0) goto L3b0
            r9 = r8
            com.google.android.gms.internal.cast.X6 r9 = (com.google.android.gms.internal.cast.X6) r9
            r13 = 0
        L391:
            int r14 = r8.size()
            if (r13 >= r14) goto L3c5
            java.lang.Object r14 = r9.a()
            boolean r15 = r14 instanceof java.lang.String
            if (r15 == 0) goto L3a7
            java.lang.String r14 = (java.lang.String) r14
            r12.l(r5, r14)
        L3a4:
            r17 = 1
            goto L3ad
        L3a7:
            com.google.android.gms.internal.cast.s6 r14 = (com.google.android.gms.internal.cast.AbstractC4502s6) r14
            r12.m(r5, r14)
            goto L3a4
        L3ad:
            int r13 = r13 + 1
            goto L391
        L3b0:
            r17 = 1
            r9 = 0
        L3b3:
            int r13 = r8.size()
            if (r9 >= r13) goto L71
            java.lang.Object r13 = r8.get(r9)
            java.lang.String r13 = (java.lang.String) r13
            r12.l(r5, r13)
            int r9 = r9 + 1
            goto L3b3
        L3c5:
            r17 = 1
            goto L71
        L3c9:
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            r15 = 0
            com.google.android.gms.internal.cast.s7.p(r5, r8, r6, r15)
            goto L58a
        L3d7:
            r15 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.m(r5, r8, r6, r15)
            goto L58a
        L3e5:
            r15 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.h(r5, r8, r6, r15)
            goto L58a
        L3f3:
            r15 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.j(r5, r8, r6, r15)
            goto L58a
        L401:
            r15 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.f(r5, r8, r6, r15)
            goto L58a
        L40f:
            r15 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.e(r5, r8, r6, r15)
            goto L58a
        L41d:
            r15 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.d(r5, r8, r6, r15)
            goto L58a
        L42b:
            r15 = 0
            r5 = r8[r2]
            java.lang.Object r8 = r11.getObject(r1, r13)
            java.util.List r8 = (java.util.List) r8
            com.google.android.gms.internal.cast.s7.c(r5, r8, r6, r15)
            goto L58a
        L439:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            java.lang.Object r5 = r11.getObject(r1, r13)
            com.google.android.gms.internal.cast.r7 r8 = r0.p(r2)
            com.google.android.gms.internal.cast.j6 r5 = (com.google.android.gms.internal.cast.AbstractC4431j6) r5
            r12.e(r9, r7)
            r8.f(r5, r6)
            r14 = 4
            r12.e(r9, r14)
            goto L58a
        L456:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            long r13 = r11.getLong(r1, r13)
            long r19 = r13 + r13
            long r13 = r13 >> r18
            long r13 = r19 ^ r13
            r12.i(r9, r13)
            goto L58a
        L46c:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            int r0 = r11.getInt(r1, r13)
            int r5 = r0 + r0
            int r0 = r0 >> 31
            r0 = r0 ^ r5
            r12.g(r9, r0)
            goto L58a
        L481:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            long r13 = r11.getLong(r1, r13)
            r12.j(r9, r13)
            goto L58a
        L491:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            int r0 = r11.getInt(r1, r13)
            r12.h(r9, r0)
            goto L58a
        L4a1:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            int r0 = r11.getInt(r1, r13)
            r12.f(r9, r0)
            goto L58a
        L4b1:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            int r0 = r11.getInt(r1, r13)
            r12.g(r9, r0)
            goto L58a
        L4c1:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            java.lang.Object r0 = r11.getObject(r1, r13)
            com.google.android.gms.internal.cast.s6 r0 = (com.google.android.gms.internal.cast.AbstractC4502s6) r0
            r12.m(r9, r0)
            goto L58a
        L4d3:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            java.lang.Object r5 = r11.getObject(r1, r13)
            com.google.android.gms.internal.cast.r7 r8 = r0.p(r2)
            r6.a(r9, r5, r8)
            goto L58a
        L4e7:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            java.lang.Object r0 = r11.getObject(r1, r13)
            boolean r5 = r0 instanceof java.lang.String
            if (r5 == 0) goto L4fd
            java.lang.String r0 = (java.lang.String) r0
            r12.l(r9, r0)
            goto L58a
        L4fd:
            com.google.android.gms.internal.cast.s6 r0 = (com.google.android.gms.internal.cast.AbstractC4502s6) r0
            r12.m(r9, r0)
            goto L58a
        L504:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            boolean r0 = r0.b(r13, r1)
            r12.k(r9, r0)
            goto L58a
        L516:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            int r0 = r11.getInt(r1, r13)
            r12.h(r9, r0)
            goto L58a
        L525:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            long r13 = r11.getLong(r1, r13)
            r12.j(r9, r13)
            goto L58a
        L534:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            int r0 = r11.getInt(r1, r13)
            r12.f(r9, r0)
            goto L58a
        L543:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            long r13 = r11.getLong(r1, r13)
            r12.i(r9, r13)
            goto L58a
        L552:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            long r13 = r11.getLong(r1, r13)
            r12.i(r9, r13)
            goto L58a
        L561:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            float r0 = r0.d(r13, r1)
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r12.h(r9, r0)
            goto L58a
        L576:
            r15 = 0
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L58a
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            double r13 = r0.f(r13, r1)
            long r13 = java.lang.Double.doubleToRawLongBits(r13)
            r12.j(r9, r13)
        L58a:
            int r2 = r2 + r7
            r12 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r22
            goto L2d
        L592:
            java.lang.Object r0 = r10.getKey()
            com.google.android.gms.internal.cast.J6 r0 = (com.google.android.gms.internal.cast.J6) r0
            throw r16
        L599:
            r16 = 0
            if (r10 != 0) goto L5a3
            r0 = r1
            com.google.android.gms.internal.cast.K6 r0 = (com.google.android.gms.internal.cast.K6) r0
            com.google.android.gms.internal.cast.d r0 = r0.zzc
            return
        L5a3:
            java.lang.Object r0 = r10.getKey()
            com.google.android.gms.internal.cast.J6 r0 = (com.google.android.gms.internal.cast.J6) r0
            throw r16
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final boolean g(java.lang.Object r15) {
            r14 = this;
            r6 = 0
            r7 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r6
            r8 = r3
            r2 = r7
        L7:
            int r4 = r14.f53197f
            r5 = 1
            if (r8 >= r4) goto Lde
            int[] r4 = r14.f53196e
            r4 = r4[r8]
            int[] r9 = r14.f53192a
            r10 = r9[r4]
            int r11 = r14.q(r4)
            int r12 = r4 + 2
            r9 = r9[r12]
            r12 = r9 & r7
            int r9 = r9 >>> 20
            int r5 = r5 << r9
            if (r12 == r2) goto L30
            if (r12 == r7) goto L2c
            long r2 = (long) r12
            sun.misc.Unsafe r9 = com.google.android.gms.internal.cast.l7.f53191j
            int r3 = r9.getInt(r15, r2)
        L2c:
            r2 = r4
            r4 = r3
            r3 = r12
            goto L34
        L30:
            r13 = r3
            r3 = r2
            r2 = r4
            r4 = r13
        L34:
            r9 = 268435456(0x10000000, float:2.524355E-29)
            r9 = r9 & r11
            if (r9 == 0) goto L41
            r0 = r14
            r1 = r15
            boolean r9 = r0.w(r1, r2, r3, r4, r5)
            if (r9 == 0) goto Ld7
        L41:
            int r9 = r(r11)
            r12 = 9
            if (r9 == r12) goto Lbe
            r12 = 17
            if (r9 == r12) goto Lbe
            r5 = 27
            if (r9 == r5) goto L96
            r5 = 60
            if (r9 == r5) goto L7e
            r5 = 68
            if (r9 == r5) goto L7e
            r5 = 49
            if (r9 == r5) goto L96
            r5 = 50
            if (r9 == r5) goto L63
            goto Ld8
        L63:
            r5 = r11 & r7
            long r9 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.cast.C4416i.i(r9, r15)
            com.google.android.gms.internal.cast.d7 r5 = (com.google.android.gms.internal.cast.d7) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L73
            goto Ld8
        L73:
            int r4 = r2 / 3
            java.lang.Object[] r0 = r14.f53193b
            int r4 = r4 + r4
            r0 = r0[r4]
            com.google.android.gms.internal.cast.c7 r0 = (com.google.android.gms.internal.cast.c7) r0
            r0 = 0
            throw r0
        L7e:
            boolean r5 = r14.k(r10, r2, r15)
            if (r5 == 0) goto Ld8
            com.google.android.gms.internal.cast.r7 r2 = r14.p(r2)
            r5 = r11 & r7
            long r9 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.cast.C4416i.i(r9, r15)
            boolean r2 = r2.g(r5)
            if (r2 != 0) goto Ld8
            goto Ld7
        L96:
            r5 = r11 & r7
            long r9 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.cast.C4416i.i(r9, r15)
            java.util.List r5 = (java.util.List) r5
            boolean r9 = r5.isEmpty()
            if (r9 != 0) goto Ld8
            com.google.android.gms.internal.cast.r7 r2 = r14.p(r2)
            r9 = r6
        Laa:
            int r10 = r5.size()
            if (r9 >= r10) goto Ld8
            java.lang.Object r10 = r5.get(r9)
            boolean r10 = r2.g(r10)
            if (r10 != 0) goto Lbb
            goto Ld7
        Lbb:
            int r9 = r9 + 1
            goto Laa
        Lbe:
            r0 = r14
            r1 = r15
            boolean r5 = r0.w(r1, r2, r3, r4, r5)
            if (r5 == 0) goto Ld8
            com.google.android.gms.internal.cast.r7 r2 = r14.p(r2)
            r5 = r11 & r7
            long r9 = (long) r5
            java.lang.Object r5 = com.google.android.gms.internal.cast.C4416i.i(r9, r15)
            boolean r2 = r2.g(r5)
            if (r2 != 0) goto Ld8
        Ld7:
            return r6
        Ld8:
            int r8 = r8 + 1
            r2 = r3
            r3 = r4
            goto L7
        Lde:
            boolean r0 = r14.f53195d
            if (r0 == 0) goto Lea
            r0 = r15
            com.google.android.gms.internal.cast.I6 r0 = (com.google.android.gms.internal.cast.I6) r0
            com.google.android.gms.internal.cast.C6 r0 = r0.zzb
            r0.c()
        Lea:
            return r5
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void h(java.lang.Object r8) {
            r7 = this;
            boolean r0 = s(r8)
            if (r0 != 0) goto L8
            goto La2
        L8:
            boolean r0 = r8 instanceof com.google.android.gms.internal.cast.K6
            r1 = 0
            if (r0 == 0) goto L18
            r0 = r8
            com.google.android.gms.internal.cast.K6 r0 = (com.google.android.gms.internal.cast.K6) r0
            r0.g()
            r0.zza = r1
            r0.n()
        L18:
            r0 = r1
        L19:
            int[] r2 = r7.f53192a
            int r3 = r2.length
            if (r0 >= r3) goto L82
            int r3 = r7.q(r0)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            int r3 = r(r3)
            long r4 = (long) r4
            r6 = 9
            if (r3 == r6) goto L6c
            r6 = 60
            if (r3 == r6) goto L56
            r6 = 68
            if (r3 == r6) goto L56
            switch(r3) {
                case 17: goto L6c;
                case 18: goto L4c;
                case 19: goto L4c;
                case 20: goto L4c;
                case 21: goto L4c;
                case 22: goto L4c;
                case 23: goto L4c;
                case 24: goto L4c;
                case 25: goto L4c;
                case 26: goto L4c;
                case 27: goto L4c;
                case 28: goto L4c;
                case 29: goto L4c;
                case 30: goto L4c;
                case 31: goto L4c;
                case 32: goto L4c;
                case 33: goto L4c;
                case 34: goto L4c;
                case 35: goto L4c;
                case 36: goto L4c;
                case 37: goto L4c;
                case 38: goto L4c;
                case 39: goto L4c;
                case 40: goto L4c;
                case 41: goto L4c;
                case 42: goto L4c;
                case 43: goto L4c;
                case 44: goto L4c;
                case 45: goto L4c;
                case 46: goto L4c;
                case 47: goto L4c;
                case 48: goto L4c;
                case 49: goto L4c;
                case 50: goto L3b;
                default: goto L3a;
            }
        L3a:
            goto L7f
        L3b:
            sun.misc.Unsafe r2 = com.google.android.gms.internal.cast.l7.f53191j
            java.lang.Object r3 = r2.getObject(r8, r4)
            if (r3 == 0) goto L7f
            r6 = r3
            com.google.android.gms.internal.cast.d7 r6 = (com.google.android.gms.internal.cast.d7) r6
            r6.f53116a = r1
            r2.putObject(r8, r4, r3)
            goto L7f
        L4c:
            java.lang.Object r2 = com.google.android.gms.internal.cast.C4416i.i(r4, r8)
            com.google.android.gms.internal.cast.P6 r2 = (com.google.android.gms.internal.cast.P6) r2
            r2.b()
            goto L7f
        L56:
            r2 = r2[r0]
            boolean r2 = r7.k(r2, r0, r8)
            if (r2 == 0) goto L7f
            com.google.android.gms.internal.cast.r7 r2 = r7.p(r0)
            sun.misc.Unsafe r3 = com.google.android.gms.internal.cast.l7.f53191j
            java.lang.Object r3 = r3.getObject(r8, r4)
            r2.h(r3)
            goto L7f
        L6c:
            boolean r2 = r7.i(r0, r8)
            if (r2 == 0) goto L7f
            com.google.android.gms.internal.cast.r7 r2 = r7.p(r0)
            sun.misc.Unsafe r3 = com.google.android.gms.internal.cast.l7.f53191j
            java.lang.Object r3 = r3.getObject(r8, r4)
            r2.h(r3)
        L7f:
            int r0 = r0 + 3
            goto L19
        L82:
            com.google.android.gms.internal.cast.B1 r0 = r7.f53198g
            r0.getClass()
            r0 = r8
            com.google.android.gms.internal.cast.K6 r0 = (com.google.android.gms.internal.cast.K6) r0
            com.google.android.gms.internal.cast.d r0 = r0.zzc
            boolean r2 = r0.f53099d
            if (r2 == 0) goto L92
            r0.f53099d = r1
        L92:
            boolean r0 = r7.f53195d
            if (r0 == 0) goto La2
            com.google.android.gms.internal.cast.z6 r7 = r7.f53199h
            r7.getClass()
            com.google.android.gms.internal.cast.I6 r8 = (com.google.android.gms.internal.cast.I6) r8
            com.google.android.gms.internal.cast.C6 r7 = r8.zzb
            r7.a()
        La2:
            return
    }

    public final boolean i(int r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r7 + 2
            int[] r1 = r6.f53192a
            r0 = r1[r0]
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0 & r1
            long r2 = (long) r2
            r4 = 1048575(0xfffff, double:5.18065E-318)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto Led
            int r6 = r6.q(r7)
            r7 = r6 & r1
            int r6 = r(r6)
            long r0 = (long) r7
            r2 = 0
            switch(r6) {
                case 0: goto Lde;
                case 1: goto Ld1;
                case 2: goto Lc8;
                case 3: goto Lbf;
                case 4: goto Lb8;
                case 5: goto Laf;
                case 6: goto La8;
                case 7: goto La1;
                case 8: goto L7c;
                case 9: goto L74;
                case 10: goto L66;
                case 11: goto L5e;
                case 12: goto L56;
                case 13: goto L4e;
                case 14: goto L44;
                case 15: goto L3c;
                case 16: goto L32;
                case 17: goto L2a;
                default: goto L24;
            }
        L24:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        L2a:
            java.lang.Object r6 = com.google.android.gms.internal.cast.C4416i.i(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L32:
            long r6 = com.google.android.gms.internal.cast.C4416i.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        L3c:
            int r6 = com.google.android.gms.internal.cast.C4416i.e(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L44:
            long r6 = com.google.android.gms.internal.cast.C4416i.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        L4e:
            int r6 = com.google.android.gms.internal.cast.C4416i.e(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L56:
            int r6 = com.google.android.gms.internal.cast.C4416i.e(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L5e:
            int r6 = com.google.android.gms.internal.cast.C4416i.e(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L66:
            com.google.android.gms.internal.cast.r6 r6 = com.google.android.gms.internal.cast.AbstractC4502s6.f53286b
            java.lang.Object r7 = com.google.android.gms.internal.cast.C4416i.i(r0, r8)
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto Lf9
            goto Lf8
        L74:
            java.lang.Object r6 = com.google.android.gms.internal.cast.C4416i.i(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L7c:
            java.lang.Object r6 = com.google.android.gms.internal.cast.C4416i.i(r0, r8)
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto L8e
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto Lf9
            goto Lf8
        L8e:
            boolean r7 = r6 instanceof com.google.android.gms.internal.cast.AbstractC4502s6
            if (r7 == 0) goto L9b
            com.google.android.gms.internal.cast.r6 r7 = com.google.android.gms.internal.cast.AbstractC4502s6.f53286b
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto Lf9
            goto Lf8
        L9b:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        La1:
            com.google.android.gms.internal.cast.h r6 = com.google.android.gms.internal.cast.C4416i.f53152c
            boolean r6 = r6.b(r0, r8)
            return r6
        La8:
            int r6 = com.google.android.gms.internal.cast.C4416i.e(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        Laf:
            long r6 = com.google.android.gms.internal.cast.C4416i.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        Lb8:
            int r6 = com.google.android.gms.internal.cast.C4416i.e(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        Lbf:
            long r6 = com.google.android.gms.internal.cast.C4416i.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        Lc8:
            long r6 = com.google.android.gms.internal.cast.C4416i.g(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        Ld1:
            com.google.android.gms.internal.cast.h r6 = com.google.android.gms.internal.cast.C4416i.f53152c
            float r6 = r6.d(r0, r8)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            if (r6 == 0) goto Lf9
            goto Lf8
        Lde:
            com.google.android.gms.internal.cast.h r6 = com.google.android.gms.internal.cast.C4416i.f53152c
            double r6 = r6.f(r0, r8)
            long r6 = java.lang.Double.doubleToRawLongBits(r6)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        Led:
            int r6 = r0 >>> 20
            int r6 = r5 << r6
            int r7 = com.google.android.gms.internal.cast.C4416i.e(r2, r8)
            r6 = r6 & r7
            if (r6 == 0) goto Lf9
        Lf8:
            return r5
        Lf9:
            r6 = 0
            return r6
    }

    public final void j(int r5, java.lang.Object r6) {
            r4 = this;
            int r5 = r5 + 2
            int[] r4 = r4.f53192a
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
            int r5 = com.google.android.gms.internal.cast.C4416i.e(r0, r6)
            r2 = 1
            int r4 = r2 << r4
            r4 = r4 | r5
            com.google.android.gms.internal.cast.C4416i.f(r4, r0, r6)
            return
    }

    public final boolean k(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f53192a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            int r2 = com.google.android.gms.internal.cast.C4416i.e(r0, r5)
            if (r2 != r3) goto L13
            r2 = 1
            return r2
        L13:
            r2 = 0
            return r2
    }

    public final void n(java.lang.Object r6, int r7, java.lang.Object r8) {
            r5 = this;
            boolean r0 = r5.i(r7, r8)
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r5.q(r7)
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r1
            sun.misc.Unsafe r1 = com.google.android.gms.internal.cast.l7.f53191j
            long r2 = (long) r0
            java.lang.Object r0 = r1.getObject(r8, r2)
            if (r0 == 0) goto L53
            com.google.android.gms.internal.cast.r7 r8 = r5.p(r7)
            boolean r4 = r5.i(r7, r6)
            if (r4 != 0) goto L3a
            boolean r4 = s(r0)
            if (r4 != 0) goto L2c
            r1.putObject(r6, r2, r0)
            goto L36
        L2c:
            com.google.android.gms.internal.cast.K6 r4 = r8.a()
            r8.c(r4, r0)
            r1.putObject(r6, r2, r4)
        L36:
            r5.j(r7, r6)
            return
        L3a:
            java.lang.Object r5 = r1.getObject(r6, r2)
            boolean r7 = s(r5)
            if (r7 != 0) goto L4f
            com.google.android.gms.internal.cast.K6 r7 = r8.a()
            r8.c(r7, r5)
            r1.putObject(r6, r2, r7)
            r5 = r7
        L4f:
            r8.c(r5, r0)
            return
        L53:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            int[] r5 = r5.f53192a
            r5 = r5[r7]
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = java.lang.String.valueOf(r5)
            int r8 = r8.length()
            int r8 = r8 + 38
            int r0 = r7.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r8 = r8 + r0
            r1.<init>(r8)
            java.lang.String r8 = "Source subfield "
            r1.append(r8)
            r1.append(r5)
            java.lang.String r5 = " is present but null: "
            r1.append(r5)
            r1.append(r7)
            java.lang.String r5 = r1.toString()
            r6.<init>(r5)
            throw r6
    }

    public final void o(java.lang.Object r8, int r9, java.lang.Object r10) {
            r7 = this;
            int[] r0 = r7.f53192a
            r1 = r0[r9]
            boolean r2 = r7.k(r1, r9, r10)
            if (r2 != 0) goto Lb
            return
        Lb:
            int r2 = r7.q(r9)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r3
            sun.misc.Unsafe r4 = com.google.android.gms.internal.cast.l7.f53191j
            long r5 = (long) r2
            java.lang.Object r2 = r4.getObject(r10, r5)
            if (r2 == 0) goto L5d
            com.google.android.gms.internal.cast.r7 r10 = r7.p(r9)
            boolean r7 = r7.k(r1, r9, r8)
            if (r7 != 0) goto L44
            boolean r7 = s(r2)
            if (r7 != 0) goto L30
            r4.putObject(r8, r5, r2)
            goto L3a
        L30:
            com.google.android.gms.internal.cast.K6 r7 = r10.a()
            r10.c(r7, r2)
            r4.putObject(r8, r5, r7)
        L3a:
            int r9 = r9 + 2
            r7 = r0[r9]
            r7 = r7 & r3
            long r9 = (long) r7
            com.google.android.gms.internal.cast.C4416i.f(r1, r9, r8)
            return
        L44:
            java.lang.Object r7 = r4.getObject(r8, r5)
            boolean r9 = s(r7)
            if (r9 != 0) goto L59
            com.google.android.gms.internal.cast.K6 r9 = r10.a()
            r10.c(r9, r7)
            r4.putObject(r8, r5, r9)
            r7 = r9
        L59:
            r10.c(r7, r2)
            return
        L5d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r8 = r0[r9]
            java.lang.String r9 = r10.toString()
            java.lang.String r10 = java.lang.String.valueOf(r8)
            int r10 = r10.length()
            int r10 = r10 + 38
            int r0 = r9.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r10 = r10 + r0
            r1.<init>(r10)
            java.lang.String r10 = "Source subfield "
            r1.append(r10)
            r1.append(r8)
            java.lang.String r8 = " is present but null: "
            r1.append(r8)
            r1.append(r9)
            java.lang.String r8 = r1.toString()
            r7.<init>(r8)
            throw r7
    }

    public final com.google.android.gms.internal.cast.r7 p(int r3) {
            r2 = this;
            int r3 = r3 / 3
            int r3 = r3 + r3
            java.lang.Object[] r2 = r2.f53193b
            r0 = r2[r3]
            com.google.android.gms.internal.cast.r7 r0 = (com.google.android.gms.internal.cast.r7) r0
            if (r0 == 0) goto Lc
            return r0
        Lc:
            int r0 = r3 + 1
            com.google.android.gms.internal.cast.o7 r1 = com.google.android.gms.internal.cast.o7.f53234c
            r0 = r2[r0]
            java.lang.Class r0 = (java.lang.Class) r0
            com.google.android.gms.internal.cast.r7 r0 = r1.a(r0)
            r2[r3] = r0
            return r0
    }

    public final int q(int r1) {
            r0 = this;
            int r1 = r1 + 1
            int[] r0 = r0.f53192a
            r0 = r0[r1]
            return r0
    }

    public final boolean v(com.google.android.gms.internal.cast.K6 r1, com.google.android.gms.internal.cast.K6 r2, int r3) {
            r0 = this;
            boolean r1 = r0.i(r3, r1)
            boolean r0 = r0.i(r3, r2)
            if (r1 != r0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final boolean w(java.lang.Object r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            if (r4 != r0) goto La
            boolean r1 = r1.i(r3, r2)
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
}
