package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O1<T> implements com.google.android.gms.internal.play_billing.T1<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f53990j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final sun.misc.Unsafe f53991k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f53992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f53993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.L1 f53996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f53998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f53999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f54000i;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            com.google.android.gms.internal.play_billing.O1.f53990j = r0
            sun.misc.Unsafe r0 = com.google.android.gms.internal.play_billing.C4783k2.e()
            com.google.android.gms.internal.play_billing.O1.f53991k = r0
            return
    }

    public O1(int[] r1, java.lang.Object[] r2, int r3, int r4, com.google.android.gms.internal.play_billing.L1 r5, int[] r6, int r7, int r8, Gj.r r9, com.google.android.gms.internal.play_billing.C4758e1 r10) {
            r0 = this;
            r0.<init>()
            r0.f53992a = r1
            r0.f53993b = r2
            r0.f53994c = r3
            r0.f53995d = r4
            r1 = 0
            if (r10 == 0) goto L13
            boolean r2 = r5 instanceof com.google.android.gms.internal.play_billing.AbstractC4790m1
            if (r2 == 0) goto L13
            r1 = 1
        L13:
            r0.f53997f = r1
            r0.f53998g = r6
            r0.f53999h = r7
            r0.f54000i = r8
            r0.f53996e = r5
            return
    }

    public static long B(long r0, java.lang.Object r2) {
            java.lang.Object r0 = com.google.android.gms.internal.play_billing.C4783k2.d(r0, r2)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            return r0
    }

    public static java.lang.reflect.Field G(java.lang.Class r6, java.lang.String r7) {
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
            java.lang.String r3 = "Field "
            java.lang.String r4 = " for "
            java.lang.String r5 = " not found. Known fields are "
            java.lang.StringBuilder r6 = A6.m.b(r3, r7, r4, r6, r5)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            r2.<init>(r6, r0)
            throw r2
    }

    public static boolean r(java.lang.Object r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            boolean r0 = r1 instanceof com.google.android.gms.internal.play_billing.AbstractC4802p1
            if (r0 == 0) goto Lf
            com.google.android.gms.internal.play_billing.p1 r1 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r1
            boolean r1 = r1.g()
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public static final int t(byte[] r6, int r7, int r8, com.google.android.gms.internal.play_billing.EnumC4810r2 r9, java.lang.Class r10, com.google.android.gms.internal.play_billing.N0 r11) throws java.io.IOException {
            com.google.android.gms.internal.play_billing.r2 r0 = com.google.android.gms.internal.play_billing.EnumC4810r2.zza
            int r9 = r9.ordinal()
            switch(r9) {
                case 0: goto Lc5;
                case 1: goto Lb1;
                case 2: goto La1;
                case 3: goto La1;
                case 4: goto L91;
                case 5: goto L81;
                case 6: goto L71;
                case 7: goto L58;
                case 8: goto L50;
                case 9: goto L9;
                case 10: goto L38;
                case 11: goto L33;
                case 12: goto L91;
                case 13: goto L91;
                case 14: goto L71;
                case 15: goto L81;
                case 16: goto L22;
                case 17: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "unsupported field type."
            r6.<init>(r7)
            throw r6
        L11:
            int r6 = com.google.android.gms.internal.play_billing.O0.j(r6, r7, r11)
            long r7 = r11.f53981b
            long r7 = com.google.android.gms.internal.play_billing.V0.b(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r11.f53982c = r7
            return r6
        L22:
            int r6 = com.google.android.gms.internal.play_billing.O0.g(r6, r7, r11)
            int r7 = r11.f53980a
            int r7 = com.google.android.gms.internal.play_billing.V0.a(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r11.f53982c = r7
            return r6
        L33:
            int r6 = com.google.android.gms.internal.play_billing.O0.a(r6, r7, r11)
            return r6
        L38:
            com.google.android.gms.internal.play_billing.Q1 r9 = com.google.android.gms.internal.play_billing.Q1.f54018b
            com.google.android.gms.internal.play_billing.T1 r1 = r9.a(r10)
            com.google.android.gms.internal.play_billing.p1 r0 = r1.d()
            r2 = r6
            r3 = r7
            r4 = r8
            r5 = r11
            int r6 = com.google.android.gms.internal.play_billing.O0.l(r0, r1, r2, r3, r4, r5)
            r1.a(r0)
            r5.f53982c = r0
            return r6
        L50:
            r2 = r6
            r3 = r7
            r5 = r11
            int r6 = com.google.android.gms.internal.play_billing.O0.e(r2, r3, r5)
            return r6
        L58:
            r2 = r6
            r3 = r7
            r5 = r11
            int r6 = com.google.android.gms.internal.play_billing.O0.j(r2, r3, r5)
            long r7 = r5.f53981b
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L69
            r7 = 1
            goto L6a
        L69:
            r7 = 0
        L6a:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r5.f53982c = r7
            return r6
        L71:
            r2 = r6
            r3 = r7
            r5 = r11
            int r7 = r3 + 4
            int r6 = com.google.android.gms.internal.play_billing.O0.b(r3, r2)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.f53982c = r6
            return r7
        L81:
            r2 = r6
            r3 = r7
            r5 = r11
            int r7 = r3 + 8
            long r8 = com.google.android.gms.internal.play_billing.O0.n(r3, r2)
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            r5.f53982c = r6
            return r7
        L91:
            r2 = r6
            r3 = r7
            r5 = r11
            int r6 = com.google.android.gms.internal.play_billing.O0.g(r2, r3, r5)
            int r7 = r5.f53980a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.f53982c = r7
            return r6
        La1:
            r2 = r6
            r3 = r7
            r5 = r11
            int r6 = com.google.android.gms.internal.play_billing.O0.j(r2, r3, r5)
            long r7 = r5.f53981b
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r5.f53982c = r7
            return r6
        Lb1:
            r2 = r6
            r3 = r7
            r5 = r11
            int r7 = r3 + 4
            int r6 = com.google.android.gms.internal.play_billing.O0.b(r3, r2)
            float r6 = java.lang.Float.intBitsToFloat(r6)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r5.f53982c = r6
            return r7
        Lc5:
            r2 = r6
            r3 = r7
            r5 = r11
            int r7 = r3 + 8
            long r8 = com.google.android.gms.internal.play_billing.O0.n(r3, r2)
            double r8 = java.lang.Double.longBitsToDouble(r8)
            java.lang.Double r6 = java.lang.Double.valueOf(r8)
            r5.f53982c = r6
            return r7
    }

    public static com.google.android.gms.internal.play_billing.C4763f2 v(java.lang.Object r2) {
            com.google.android.gms.internal.play_billing.p1 r2 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r2
            com.google.android.gms.internal.play_billing.f2 r0 = r2.zzc
            com.google.android.gms.internal.play_billing.f2 r1 = com.google.android.gms.internal.play_billing.C4763f2.f54101f
            if (r0 != r1) goto Le
            com.google.android.gms.internal.play_billing.f2 r0 = com.google.android.gms.internal.play_billing.C4763f2.b()
            r2.zzc = r0
        Le:
            return r0
    }

    public static com.google.android.gms.internal.play_billing.O1 w(com.google.android.gms.internal.play_billing.K1 r32, Gj.r r33, com.google.android.gms.internal.play_billing.C4758e1 r34) {
            r0 = r32
            sun.misc.Unsafe r1 = com.google.android.gms.internal.play_billing.O1.f53991k
            if (r1 == 0) goto L3f7
            boolean r2 = r0 instanceof com.google.android.gms.internal.play_billing.S1
            if (r2 == 0) goto L3f3
            com.google.android.gms.internal.play_billing.S1 r0 = (com.google.android.gms.internal.play_billing.S1) r0
            java.lang.String r2 = r0.f54028b
            int r3 = r2.length()
            r4 = 0
            char r5 = r2.charAt(r4)
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r7) goto L27
            r5 = 1
        L1d:
            int r8 = r5 + 1
            char r5 = r2.charAt(r5)
            if (r5 < r7) goto L28
            r5 = r8
            goto L1d
        L27:
            r8 = 1
        L28:
            int r5 = r8 + 1
            char r8 = r2.charAt(r8)
            if (r8 < r7) goto L47
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L34:
            int r11 = r5 + 1
            char r5 = r2.charAt(r5)
            if (r5 < r7) goto L44
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r5 = r5 << r10
            r8 = r8 | r5
            int r10 = r10 + 13
            r5 = r11
            goto L34
        L44:
            int r5 = r5 << r10
            r8 = r8 | r5
            r5 = r11
        L47:
            if (r8 != 0) goto L57
            int[] r8 = com.google.android.gms.internal.play_billing.O1.f53990j
            r10 = r4
            r12 = r10
            r13 = r12
            r14 = r13
            r17 = r14
            r16 = r8
            r8 = r17
            goto L15f
        L57:
            int r8 = r5 + 1
            char r5 = r2.charAt(r5)
            if (r5 < r7) goto L76
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L63:
            int r11 = r8 + 1
            char r8 = r2.charAt(r8)
            if (r8 < r7) goto L73
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r10
            r5 = r5 | r8
            int r10 = r10 + 13
            r8 = r11
            goto L63
        L73:
            int r8 = r8 << r10
            r5 = r5 | r8
            r8 = r11
        L76:
            int r10 = r8 + 1
            char r8 = r2.charAt(r8)
            if (r8 < r7) goto L95
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L82:
            int r12 = r10 + 1
            char r10 = r2.charAt(r10)
            if (r10 < r7) goto L92
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r8 = r8 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L82
        L92:
            int r10 = r10 << r11
            r8 = r8 | r10
            r10 = r12
        L95:
            int r11 = r10 + 1
            char r10 = r2.charAt(r10)
            if (r10 < r7) goto Lb4
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        La1:
            int r13 = r11 + 1
            char r11 = r2.charAt(r11)
            if (r11 < r7) goto Lb1
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto La1
        Lb1:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        Lb4:
            int r12 = r11 + 1
            char r11 = r2.charAt(r11)
            if (r11 < r7) goto Ld3
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        Lc0:
            int r14 = r12 + 1
            char r12 = r2.charAt(r12)
            if (r12 < r7) goto Ld0
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto Lc0
        Ld0:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        Ld3:
            int r13 = r12 + 1
            char r12 = r2.charAt(r12)
            if (r12 < r7) goto Lf2
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        Ldf:
            int r15 = r13 + 1
            char r13 = r2.charAt(r13)
            if (r13 < r7) goto Lef
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto Ldf
        Lef:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        Lf2:
            int r14 = r13 + 1
            char r13 = r2.charAt(r13)
            if (r13 < r7) goto L113
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        Lfe:
            int r16 = r14 + 1
            char r14 = r2.charAt(r14)
            if (r14 < r7) goto L10f
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto Lfe
        L10f:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L113:
            int r15 = r14 + 1
            char r14 = r2.charAt(r14)
            if (r14 < r7) goto L126
        L11b:
            int r14 = r15 + 1
            char r15 = r2.charAt(r15)
            if (r15 < r7) goto L125
            r15 = r14
            goto L11b
        L125:
            r15 = r14
        L126:
            int r14 = r15 + 1
            char r15 = r2.charAt(r15)
            if (r15 < r7) goto L149
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L132:
            int r17 = r14 + 1
            char r14 = r2.charAt(r14)
            if (r14 < r7) goto L144
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r16
            r15 = r15 | r14
            int r16 = r16 + 13
            r14 = r17
            goto L132
        L144:
            int r14 = r14 << r16
            r15 = r15 | r14
            r14 = r17
        L149:
            int r16 = r15 + r13
            int r4 = r16 + r5
            int r16 = r5 + r5
            int r16 = r16 + r8
            int[] r8 = new int[r4]
            r4 = r16
            r16 = r8
            r8 = r13
            r13 = r10
            r10 = r4
            r4 = r5
            r5 = r14
            r17 = r15
            r14 = r11
        L15f:
            com.google.android.gms.internal.play_billing.L1 r11 = r0.f54027a
            java.lang.Class r11 = r11.getClass()
            int r18 = r17 + r8
            int r8 = r12 + r12
            int r12 = r12 * 3
            int[] r12 = new int[r12]
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r21 = r17
            r20 = r18
            r15 = 0
            r19 = 0
        L176:
            if (r5 >= r3) goto L3e5
            int r22 = r5 + 1
            char r5 = r2.charAt(r5)
            if (r5 < r7) goto L19e
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r9 = r22
            r22 = 13
        L186:
            int r23 = r9 + 1
            char r9 = r2.charAt(r9)
            if (r9 < r7) goto L198
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r22
            r5 = r5 | r9
            int r22 = r22 + 13
            r9 = r23
            goto L186
        L198:
            int r9 = r9 << r22
            r5 = r5 | r9
            r9 = r23
            goto L1a0
        L19e:
            r9 = r22
        L1a0:
            int r22 = r9 + 1
            char r9 = r2.charAt(r9)
            if (r9 < r7) goto L1c6
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r6 = r22
            r22 = 13
        L1ae:
            int r24 = r6 + 1
            char r6 = r2.charAt(r6)
            if (r6 < r7) goto L1c0
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r22
            r9 = r9 | r6
            int r22 = r22 + 13
            r6 = r24
            goto L1ae
        L1c0:
            int r6 = r6 << r22
            r9 = r9 | r6
            r6 = r24
            goto L1c8
        L1c6:
            r6 = r22
        L1c8:
            r7 = r9 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L1d1
            int r7 = r15 + 1
            r16[r15] = r19
            r15 = r7
        L1d1:
            r7 = r9 & 255(0xff, float:3.57E-43)
            r24 = r3
            r3 = r9 & 2048(0x800, float:2.87E-42)
            r25 = r3
            java.lang.Object[] r3 = r0.f54029c
            r29 = r3
            r3 = 51
            if (r7 < r3) goto L299
            int r3 = r6 + 1
            char r6 = r2.charAt(r6)
            r26 = r3
            r3 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r3) goto L215
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r30 = r26
            r26 = r6
            r6 = r30
            r30 = 13
        L1f8:
            int r31 = r6 + 1
            char r6 = r2.charAt(r6)
            if (r6 < r3) goto L20e
            r3 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r3 = r3 << r30
            r26 = r26 | r3
            int r30 = r30 + 13
            r6 = r31
            r3 = 55296(0xd800, float:7.7486E-41)
            goto L1f8
        L20e:
            int r3 = r6 << r30
            r6 = r26 | r3
            r3 = r31
            goto L217
        L215:
            r3 = r26
        L217:
            r26 = r3
            int r3 = r7 + (-51)
            r30 = r4
            r4 = 9
            if (r3 == r4) goto L225
            r4 = 17
            if (r3 != r4) goto L227
        L225:
            r4 = 1
            goto L247
        L227:
            r4 = 12
            if (r3 != r4) goto L244
            int r3 = r0.c()
            r4 = 1
            if (r3 == r4) goto L237
            if (r25 == 0) goto L235
            goto L237
        L235:
            r3 = 0
            goto L254
        L237:
            int r3 = r10 + 1
            int r23 = r19 / 3
            int r23 = r23 + r23
            int r23 = r23 + 1
            r10 = r29[r10]
            r8[r23] = r10
        L243:
            r10 = r3
        L244:
            r3 = r25
            goto L254
        L247:
            int r3 = r10 + 1
            int r23 = r19 / 3
            int r23 = r23 + r23
            int r27 = r23 + 1
            r4 = r29[r10]
            r8[r27] = r4
            goto L243
        L254:
            int r6 = r6 + r6
            r4 = r29[r6]
            r25 = r3
            boolean r3 = r4 instanceof java.lang.reflect.Field
            if (r3 == 0) goto L260
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4
            goto L26e
        L260:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.reflect.Field r4 = G(r11, r4)
            r29[r6] = r4
            int r3 = r20 + 1
            r16[r20] = r19
            r20 = r3
        L26e:
            long r3 = r1.objectFieldOffset(r4)
            int r3 = (int) r3
            int r6 = r6 + 1
            r4 = r29[r6]
            r27 = r3
            boolean r3 = r4 instanceof java.lang.reflect.Field
            if (r3 == 0) goto L280
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4
            goto L288
        L280:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.reflect.Field r4 = G(r11, r4)
            r29[r6] = r4
        L288:
            long r3 = r1.objectFieldOffset(r4)
            int r3 = (int) r3
            r28 = r2
            r6 = r3
            r3 = r25
            r4 = r27
            r27 = r5
        L296:
            r5 = 0
            goto L3a9
        L299:
            r30 = r4
            int r3 = r10 + 1
            r4 = r29[r10]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.reflect.Field r4 = G(r11, r4)
            r26 = r3
            r3 = 9
            if (r7 == r3) goto L2af
            r3 = 17
            if (r7 != r3) goto L2b4
        L2af:
            r27 = r5
            r5 = 1
            goto L32f
        L2b4:
            r3 = 27
            if (r7 == r3) goto L321
            r3 = 49
            if (r7 != r3) goto L2c3
            int r10 = r10 + 2
            r27 = r5
            r5 = 1
            goto L326
        L2c3:
            r3 = 12
            if (r7 == r3) goto L300
            r3 = 30
            if (r7 == r3) goto L300
            r3 = 44
            if (r7 != r3) goto L2d0
            goto L300
        L2d0:
            r3 = 50
            if (r7 != r3) goto L2fc
            int r3 = r10 + 2
            int r27 = r21 + 1
            r16[r21] = r19
            int r21 = r19 / 3
            r26 = r29[r26]
            int r21 = r21 + r21
            r8[r21] = r26
            if (r25 == 0) goto L2f5
            int r21 = r21 + 1
            int r10 = r10 + 3
            r3 = r29[r3]
            r8[r21] = r3
            r23 = r6
            r3 = r25
            r21 = r27
        L2f2:
            r27 = r5
            goto L33f
        L2f5:
            r10 = r3
            r23 = r6
            r21 = r27
            r3 = 0
            goto L2f2
        L2fc:
            r27 = r5
            r5 = 1
            goto L339
        L300:
            int r3 = r0.c()
            r27 = r5
            r5 = 1
            if (r3 == r5) goto L312
            if (r25 == 0) goto L30c
            goto L312
        L30c:
            r23 = r6
            r10 = r26
            r3 = 0
            goto L33f
        L312:
            int r10 = r10 + 2
            int r3 = r19 / 3
            int r3 = r3 + r3
            int r3 = r3 + r5
            r23 = r29[r26]
            r8[r3] = r23
        L31c:
            r23 = r6
            r3 = r25
            goto L33f
        L321:
            r27 = r5
            r5 = 1
            int r10 = r10 + 2
        L326:
            int r3 = r19 / 3
            int r3 = r3 + r3
            int r3 = r3 + r5
            r23 = r29[r26]
            r8[r3] = r23
            goto L31c
        L32f:
            int r3 = r19 / 3
            int r3 = r3 + r3
            int r3 = r3 + r5
            java.lang.Class r10 = r4.getType()
            r8[r3] = r10
        L339:
            r23 = r6
            r3 = r25
            r10 = r26
        L33f:
            long r5 = r1.objectFieldOffset(r4)
            int r4 = (int) r5
            r5 = r9 & 4096(0x1000, float:5.74E-42)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            if (r5 == 0) goto L39f
            r5 = 17
            if (r7 > r5) goto L39f
            int r6 = r23 + 1
            r5 = r23
            char r5 = r2.charAt(r5)
            r23 = r3
            r3 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r3) goto L379
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r22 = 13
        L362:
            int r26 = r6 + 1
            char r6 = r2.charAt(r6)
            if (r6 < r3) goto L374
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r22
            r5 = r5 | r6
            int r22 = r22 + 13
            r6 = r26
            goto L362
        L374:
            int r6 = r6 << r22
            r5 = r5 | r6
            r6 = r26
        L379:
            int r22 = r30 + r30
            int r26 = r5 / 32
            int r26 = r26 + r22
            r3 = r29[r26]
            r28 = r2
            boolean r2 = r3 instanceof java.lang.reflect.Field
            if (r2 == 0) goto L38a
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            goto L392
        L38a:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.reflect.Field r3 = G(r11, r3)
            r29[r26] = r3
        L392:
            long r2 = r1.objectFieldOffset(r3)
            int r3 = (int) r2
            int r5 = r5 % 32
            r26 = r6
            r6 = r3
            r3 = r23
            goto L3a9
        L39f:
            r28 = r2
            r5 = r23
            r23 = r3
            r26 = r5
            goto L296
        L3a9:
            int r2 = r19 + 1
            r12[r19] = r27
            int r23 = r19 + 2
            r27 = r1
            r1 = r9 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L3b8
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L3b9
        L3b8:
            r1 = 0
        L3b9:
            r9 = r9 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L3c0
            r9 = 268435456(0x10000000, float:2.524355E-29)
            goto L3c1
        L3c0:
            r9 = 0
        L3c1:
            if (r3 == 0) goto L3c6
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L3c7
        L3c6:
            r3 = 0
        L3c7:
            int r7 = r7 << 20
            r1 = r1 | r9
            r1 = r1 | r3
            r1 = r1 | r7
            r1 = r1 | r4
            r12[r2] = r1
            int r19 = r19 + 3
            int r1 = r5 << 20
            r1 = r1 | r6
            r12[r23] = r1
            r3 = r24
            r5 = r26
            r1 = r27
            r2 = r28
            r4 = r30
            r7 = 55296(0xd800, float:7.7486E-41)
            goto L176
        L3e5:
            com.google.android.gms.internal.play_billing.O1 r10 = new com.google.android.gms.internal.play_billing.O1
            com.google.android.gms.internal.play_billing.L1 r15 = r0.f54027a
            r19 = r33
            r20 = r34
            r11 = r12
            r12 = r8
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r10
        L3f3:
            com.google.android.gms.internal.play_billing.d2 r0 = (com.google.android.gms.internal.play_billing.C4755d2) r0
            r0 = 0
            throw r0
        L3f7:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode."
            r0.<init>(r1)
            throw r0
    }

    public static int x(long r0, java.lang.Object r2) {
            java.lang.Object r0 = com.google.android.gms.internal.play_billing.C4783k2.d(r0, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            return r0
    }

    public static int z(int r0) {
            int r0 = r0 >>> 20
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    public final int A(int r1) {
            r0 = this;
            int r1 = r1 + 1
            int[] r0 = r0.f53992a
            r0 = r0[r1]
            return r0
    }

    public final com.google.android.gms.internal.play_billing.InterfaceC4813s1 C(int r1) {
            r0 = this;
            int r1 = r1 / 3
            int r1 = r1 + r1
            int r1 = r1 + 1
            java.lang.Object[] r0 = r0.f53993b
            r0 = r0[r1]
            com.google.android.gms.internal.play_billing.s1 r0 = (com.google.android.gms.internal.play_billing.InterfaceC4813s1) r0
            return r0
    }

    public final com.google.android.gms.internal.play_billing.T1 D(int r3) {
            r2 = this;
            int r3 = r3 / 3
            int r3 = r3 + r3
            java.lang.Object[] r2 = r2.f53993b
            r0 = r2[r3]
            com.google.android.gms.internal.play_billing.T1 r0 = (com.google.android.gms.internal.play_billing.T1) r0
            if (r0 == 0) goto Lc
            return r0
        Lc:
            int r0 = r3 + 1
            com.google.android.gms.internal.play_billing.Q1 r1 = com.google.android.gms.internal.play_billing.Q1.f54018b
            r0 = r2[r0]
            java.lang.Class r0 = (java.lang.Class) r0
            com.google.android.gms.internal.play_billing.T1 r0 = r1.a(r0)
            r2[r3] = r0
            return r0
    }

    public final java.lang.Object E(int r4, java.lang.Object r5) {
            r3 = this;
            com.google.android.gms.internal.play_billing.T1 r0 = r3.D(r4)
            int r1 = r3.A(r4)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            boolean r3 = r3.p(r4, r5)
            if (r3 != 0) goto L17
            com.google.android.gms.internal.play_billing.p1 r3 = r0.d()
            return r3
        L17:
            long r3 = (long) r1
            sun.misc.Unsafe r1 = com.google.android.gms.internal.play_billing.O1.f53991k
            java.lang.Object r3 = r1.getObject(r5, r3)
            boolean r4 = r(r3)
            if (r4 == 0) goto L25
            return r3
        L25:
            com.google.android.gms.internal.play_billing.p1 r4 = r0.d()
            if (r3 == 0) goto L2e
            r0.b(r4, r3)
        L2e:
            return r4
    }

    public final java.lang.Object F(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            com.google.android.gms.internal.play_billing.T1 r0 = r3.D(r5)
            boolean r4 = r3.s(r4, r5, r6)
            if (r4 != 0) goto Lf
            com.google.android.gms.internal.play_billing.p1 r3 = r0.d()
            return r3
        Lf:
            sun.misc.Unsafe r4 = com.google.android.gms.internal.play_billing.O1.f53991k
            int r3 = r3.A(r5)
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r5
            long r1 = (long) r3
            java.lang.Object r3 = r4.getObject(r6, r1)
            boolean r4 = r(r3)
            if (r4 == 0) goto L25
            return r3
        L25:
            com.google.android.gms.internal.play_billing.p1 r4 = r0.d()
            if (r3 == 0) goto L2e
            r0.b(r4, r3)
        L2e:
            return r4
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void a(java.lang.Object r8) {
            r7 = this;
            boolean r0 = r(r8)
            if (r0 != 0) goto L8
            goto L98
        L8:
            boolean r0 = r8 instanceof com.google.android.gms.internal.play_billing.AbstractC4802p1
            r1 = 0
            if (r0 == 0) goto L18
            r0 = r8
            com.google.android.gms.internal.play_billing.p1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r0
            r0.f()
            r0.zza = r1
            r0.d()
        L18:
            r0 = r1
        L19:
            int[] r2 = r7.f53992a
            int r3 = r2.length
            if (r0 >= r3) goto L82
            int r3 = r7.A(r0)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            int r3 = z(r3)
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
            sun.misc.Unsafe r2 = com.google.android.gms.internal.play_billing.O1.f53991k
            java.lang.Object r3 = r2.getObject(r8, r4)
            if (r3 == 0) goto L7f
            r6 = r3
            com.google.android.gms.internal.play_billing.I1 r6 = (com.google.android.gms.internal.play_billing.I1) r6
            r6.f53964a = r1
            r2.putObject(r8, r4, r3)
            goto L7f
        L4c:
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r4, r8)
            com.google.android.gms.internal.play_billing.u1 r2 = (com.google.android.gms.internal.play_billing.InterfaceC4821u1) r2
            r2.b()
            goto L7f
        L56:
            r2 = r2[r0]
            boolean r2 = r7.s(r2, r0, r8)
            if (r2 == 0) goto L7f
            com.google.android.gms.internal.play_billing.T1 r2 = r7.D(r0)
            sun.misc.Unsafe r3 = com.google.android.gms.internal.play_billing.O1.f53991k
            java.lang.Object r3 = r3.getObject(r8, r4)
            r2.a(r3)
            goto L7f
        L6c:
            boolean r2 = r7.p(r0, r8)
            if (r2 == 0) goto L7f
            com.google.android.gms.internal.play_billing.T1 r2 = r7.D(r0)
            sun.misc.Unsafe r3 = com.google.android.gms.internal.play_billing.O1.f53991k
            java.lang.Object r3 = r3.getObject(r8, r4)
            r2.a(r3)
        L7f:
            int r0 = r0 + 3
            goto L19
        L82:
            r0 = r8
            com.google.android.gms.internal.play_billing.p1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r0
            com.google.android.gms.internal.play_billing.f2 r0 = r0.zzc
            boolean r2 = r0.f54106e
            if (r2 == 0) goto L8d
            r0.f54106e = r1
        L8d:
            boolean r7 = r7.f53997f
            if (r7 == 0) goto L98
            com.google.android.gms.internal.play_billing.m1 r8 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r8
            com.google.android.gms.internal.play_billing.h1 r7 = r8.zzb
            r7.c()
        L98:
            return
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void b(java.lang.Object r13, java.lang.Object r14) {
            r12 = this;
            boolean r0 = r(r13)
            if (r0 == 0) goto L1e9
            r14.getClass()
            r0 = 0
        La:
            int[] r1 = r12.f53992a
            int r2 = r1.length
            if (r0 >= r2) goto L1ce
            int r2 = r12.A(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r2 & r3
            int r2 = z(r2)
            r5 = r1[r0]
            long r8 = (long) r4
            switch(r2) {
                case 0: goto L1b6;
                case 1: goto L1a2;
                case 2: goto L190;
                case 3: goto L17e;
                case 4: goto L16c;
                case 5: goto L15a;
                case 6: goto L148;
                case 7: goto L134;
                case 8: goto L122;
                case 9: goto L11d;
                case 10: goto L10b;
                case 11: goto Lf9;
                case 12: goto Le7;
                case 13: goto Ld5;
                case 14: goto Lc3;
                case 15: goto Lb1;
                case 16: goto L9f;
                case 17: goto L9b;
                case 18: goto L6d;
                case 19: goto L6d;
                case 20: goto L6d;
                case 21: goto L6d;
                case 22: goto L6d;
                case 23: goto L6d;
                case 24: goto L6d;
                case 25: goto L6d;
                case 26: goto L6d;
                case 27: goto L6d;
                case 28: goto L6d;
                case 29: goto L6d;
                case 30: goto L6d;
                case 31: goto L6d;
                case 32: goto L6d;
                case 33: goto L6d;
                case 34: goto L6d;
                case 35: goto L6d;
                case 36: goto L6d;
                case 37: goto L6d;
                case 38: goto L6d;
                case 39: goto L6d;
                case 40: goto L6d;
                case 41: goto L6d;
                case 42: goto L6d;
                case 43: goto L6d;
                case 44: goto L6d;
                case 45: goto L6d;
                case 46: goto L6d;
                case 47: goto L6d;
                case 48: goto L6d;
                case 49: goto L6d;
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
            goto L1c9
        L25:
            r12.k(r13, r0, r14)
            goto L22
        L29:
            boolean r2 = r12.s(r5, r0, r14)
            if (r2 == 0) goto L22
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.j(r8, r13, r2)
            int r2 = r0 + 2
            r1 = r1[r2]
            r1 = r1 & r3
            long r1 = (long) r1
            com.google.android.gms.internal.play_billing.C4783k2.h(r5, r1, r13)
            goto L22
        L40:
            r12.k(r13, r0, r14)
            goto L22
        L44:
            boolean r2 = r12.s(r5, r0, r14)
            if (r2 == 0) goto L22
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.j(r8, r13, r2)
            int r2 = r0 + 2
            r1 = r1[r2]
            r1 = r1 & r3
            long r1 = (long) r1
            com.google.android.gms.internal.play_billing.C4783k2.h(r5, r1, r13)
            goto L22
        L5b:
            Gj.r r1 = com.google.android.gms.internal.play_billing.U1.f54041a
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r13)
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r14)
            com.google.android.gms.internal.play_billing.I1 r1 = com.google.android.gms.internal.play_billing.J1.a(r1, r2)
            com.google.android.gms.internal.play_billing.C4783k2.j(r8, r13, r1)
            goto L22
        L6d:
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r13)
            com.google.android.gms.internal.play_billing.u1 r1 = (com.google.android.gms.internal.play_billing.InterfaceC4821u1) r1
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r14)
            com.google.android.gms.internal.play_billing.u1 r2 = (com.google.android.gms.internal.play_billing.InterfaceC4821u1) r2
            int r3 = r1.size()
            int r4 = r2.size()
            if (r3 <= 0) goto L93
            if (r4 <= 0) goto L93
            boolean r5 = r1.c()
            if (r5 != 0) goto L90
            int r4 = r4 + r3
            com.google.android.gms.internal.play_billing.u1 r1 = r1.p(r4)
        L90:
            r1.addAll(r2)
        L93:
            if (r3 > 0) goto L96
            goto L97
        L96:
            r2 = r1
        L97:
            com.google.android.gms.internal.play_billing.C4783k2.j(r8, r13, r2)
            goto L22
        L9b:
            r12.j(r13, r0, r14)
            goto L22
        L9f:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.play_billing.C4783k2.b(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.i(r13, r8, r1)
            r12.l(r0, r13)
            goto L22
        Lb1:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.play_billing.C4783k2.a(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.h(r1, r8, r13)
            r12.l(r0, r13)
            goto L22
        Lc3:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.play_billing.C4783k2.b(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.i(r13, r8, r1)
            r12.l(r0, r13)
            goto L22
        Ld5:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.play_billing.C4783k2.a(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.h(r1, r8, r13)
            r12.l(r0, r13)
            goto L22
        Le7:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.play_billing.C4783k2.a(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.h(r1, r8, r13)
            r12.l(r0, r13)
            goto L22
        Lf9:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.play_billing.C4783k2.a(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.h(r1, r8, r13)
            r12.l(r0, r13)
            goto L22
        L10b:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.j(r8, r13, r1)
            r12.l(r0, r13)
            goto L22
        L11d:
            r12.j(r13, r0, r14)
            goto L22
        L122:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            java.lang.Object r1 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.j(r8, r13, r1)
            r12.l(r0, r13)
            goto L22
        L134:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            com.google.android.gms.internal.play_billing.j2 r1 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            boolean r2 = r1.f(r8, r14)
            r1.c(r2, r8, r13)
            r12.l(r0, r13)
            goto L22
        L148:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.play_billing.C4783k2.a(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.h(r1, r8, r13)
            r12.l(r0, r13)
            goto L22
        L15a:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.play_billing.C4783k2.b(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.i(r13, r8, r1)
            r12.l(r0, r13)
            goto L22
        L16c:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            int r1 = com.google.android.gms.internal.play_billing.C4783k2.a(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.h(r1, r8, r13)
            r12.l(r0, r13)
            goto L22
        L17e:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.play_billing.C4783k2.b(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.i(r13, r8, r1)
            r12.l(r0, r13)
            goto L22
        L190:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            long r1 = com.google.android.gms.internal.play_billing.C4783k2.b(r8, r14)
            com.google.android.gms.internal.play_billing.C4783k2.i(r13, r8, r1)
            r12.l(r0, r13)
            goto L22
        L1a2:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            com.google.android.gms.internal.play_billing.j2 r1 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            float r2 = r1.b(r8, r14)
            r1.e(r13, r8, r2)
            r12.l(r0, r13)
            goto L22
        L1b6:
            boolean r1 = r12.p(r0, r14)
            if (r1 == 0) goto L22
            com.google.android.gms.internal.play_billing.j2 r6 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            double r10 = r6.a(r8, r14)
            r7 = r13
            r6.d(r7, r8, r10)
            r12.l(r0, r7)
        L1c9:
            int r0 = r0 + 3
            r13 = r7
            goto La
        L1ce:
            r7 = r13
            com.google.android.gms.internal.play_billing.U1.o(r7, r14)
            boolean r12 = r12.f53997f
            if (r12 == 0) goto L1e8
            com.google.android.gms.internal.play_billing.m1 r14 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r14
            com.google.android.gms.internal.play_billing.h1 r12 = r14.zzb
            com.google.android.gms.internal.play_billing.V1 r12 = r12.f54110a
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L1e3
            goto L1e8
        L1e3:
            r13 = r7
            com.google.android.gms.internal.play_billing.m1 r13 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r13
            r12 = 0
            throw r12
        L1e8:
            return
        L1e9:
            r7 = r13
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = java.lang.String.valueOf(r7)
            java.lang.String r14 = "Mutating immutable message: "
            java.lang.String r13 = r14.concat(r13)
            r12.<init>(r13)
            throw r12
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final boolean c(com.google.android.gms.internal.play_billing.AbstractC4802p1 r10, com.google.android.gms.internal.play_billing.AbstractC4802p1 r11) {
            r9 = this;
            r0 = 0
            r1 = r0
        L2:
            int[] r2 = r9.f53992a
            int r3 = r2.length
            r4 = 1048575(0xfffff, float:1.469367E-39)
            if (r1 >= r3) goto L1d5
            int r3 = r9.A(r1)
            int r5 = z(r3)
            r6 = 50
            if (r5 <= r6) goto L1c
            r6 = 69
            if (r5 >= r6) goto L1c
            goto L1d1
        L1c:
            r3 = r3 & r4
            long r6 = (long) r3
            switch(r5) {
                case 0: goto L1b5;
                case 1: goto L19a;
                case 2: goto L187;
                case 3: goto L174;
                case 4: goto L163;
                case 5: goto L14f;
                case 6: goto L13d;
                case 7: goto L129;
                case 8: goto L113;
                case 9: goto Lfd;
                case 10: goto Le7;
                case 11: goto Ld5;
                case 12: goto Lc3;
                case 13: goto Lb1;
                case 14: goto L9d;
                case 15: goto L8b;
                case 16: goto L77;
                case 17: goto L61;
                case 18: goto L51;
                case 19: goto L51;
                case 20: goto L51;
                case 21: goto L51;
                case 22: goto L51;
                case 23: goto L51;
                case 24: goto L51;
                case 25: goto L51;
                case 26: goto L51;
                case 27: goto L51;
                case 28: goto L51;
                case 29: goto L51;
                case 30: goto L51;
                case 31: goto L51;
                case 32: goto L51;
                case 33: goto L51;
                case 34: goto L51;
                case 35: goto L51;
                case 36: goto L51;
                case 37: goto L51;
                case 38: goto L51;
                case 39: goto L51;
                case 40: goto L51;
                case 41: goto L51;
                case 42: goto L51;
                case 43: goto L51;
                case 44: goto L51;
                case 45: goto L51;
                case 46: goto L51;
                case 47: goto L51;
                case 48: goto L51;
                case 49: goto L51;
                case 50: goto L44;
                case 51: goto L23;
                case 52: goto L23;
                case 53: goto L23;
                case 54: goto L23;
                case 55: goto L23;
                case 56: goto L23;
                case 57: goto L23;
                case 58: goto L23;
                case 59: goto L23;
                case 60: goto L23;
                case 61: goto L23;
                case 62: goto L23;
                case 63: goto L23;
                case 64: goto L23;
                case 65: goto L23;
                case 66: goto L23;
                case 67: goto L23;
                case 68: goto L23;
                default: goto L21;
            }
        L21:
            goto L1d1
        L23:
            int r3 = r1 + 2
            r2 = r2[r3]
            r2 = r2 & r4
            long r2 = (long) r2
            int r4 = com.google.android.gms.internal.play_billing.C4783k2.a(r2, r10)
            int r2 = com.google.android.gms.internal.play_billing.C4783k2.a(r2, r11)
            if (r4 != r2) goto L43
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r10)
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r11)
            boolean r2 = com.google.android.gms.internal.play_billing.U1.e(r2, r3)
            if (r2 == 0) goto L21d
            goto L1d1
        L43:
            return r0
        L44:
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r10)
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r11)
            boolean r2 = com.google.android.gms.internal.play_billing.U1.e(r2, r3)
            goto L5d
        L51:
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r10)
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r11)
            boolean r2 = com.google.android.gms.internal.play_billing.U1.e(r2, r3)
        L5d:
            if (r2 != 0) goto L1d1
            goto L21d
        L61:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r10)
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r11)
            boolean r2 = com.google.android.gms.internal.play_billing.U1.e(r2, r3)
            if (r2 == 0) goto L21d
            goto L1d1
        L77:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            long r2 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r10)
            long r4 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r11)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L21d
            goto L1d1
        L8b:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            int r2 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r10)
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r11)
            if (r2 != r3) goto L21d
            goto L1d1
        L9d:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            long r2 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r10)
            long r4 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r11)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L21d
            goto L1d1
        Lb1:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            int r2 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r10)
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r11)
            if (r2 != r3) goto L21d
            goto L1d1
        Lc3:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            int r2 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r10)
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r11)
            if (r2 != r3) goto L21d
            goto L1d1
        Ld5:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            int r2 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r10)
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r11)
            if (r2 != r3) goto L21d
            goto L1d1
        Le7:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r10)
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r11)
            boolean r2 = com.google.android.gms.internal.play_billing.U1.e(r2, r3)
            if (r2 == 0) goto L21d
            goto L1d1
        Lfd:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r10)
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r11)
            boolean r2 = com.google.android.gms.internal.play_billing.U1.e(r2, r3)
            if (r2 == 0) goto L21d
            goto L1d1
        L113:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            java.lang.Object r2 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r10)
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r6, r11)
            boolean r2 = com.google.android.gms.internal.play_billing.U1.e(r2, r3)
            if (r2 == 0) goto L21d
            goto L1d1
        L129:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            com.google.android.gms.internal.play_billing.j2 r2 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            boolean r3 = r2.f(r6, r10)
            boolean r2 = r2.f(r6, r11)
            if (r3 != r2) goto L21d
            goto L1d1
        L13d:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            int r2 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r10)
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r11)
            if (r2 != r3) goto L21d
            goto L1d1
        L14f:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            long r2 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r10)
            long r4 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r11)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L21d
            goto L1d1
        L163:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            int r2 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r10)
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r6, r11)
            if (r2 != r3) goto L21d
            goto L1d1
        L174:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            long r2 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r10)
            long r4 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r11)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L21d
            goto L1d1
        L187:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            long r2 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r10)
            long r4 = com.google.android.gms.internal.play_billing.C4783k2.b(r6, r11)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L21d
            goto L1d1
        L19a:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            com.google.android.gms.internal.play_billing.j2 r2 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            float r3 = r2.b(r6, r10)
            int r3 = java.lang.Float.floatToIntBits(r3)
            float r2 = r2.b(r6, r11)
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r3 != r2) goto L21d
            goto L1d1
        L1b5:
            boolean r2 = r9.o(r10, r11, r1)
            if (r2 == 0) goto L21d
            com.google.android.gms.internal.play_billing.j2 r2 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            double r3 = r2.a(r6, r10)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            double r5 = r2.a(r6, r11)
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 != 0) goto L21d
        L1d1:
            int r1 = r1 + 3
            goto L2
        L1d5:
            int r1 = r9.f54000i
        L1d7:
            int[] r3 = r9.f53998g
            int r5 = r3.length
            r6 = 1
            if (r1 >= r5) goto L213
            r3 = r3[r1]
            int r5 = r3 + 2
            r5 = r2[r5]
            r5 = r5 & r4
            long r7 = (long) r5
            int r5 = com.google.android.gms.internal.play_billing.C4783k2.a(r7, r10)
            int r7 = com.google.android.gms.internal.play_billing.C4783k2.a(r7, r11)
            if (r5 != r7) goto L1f0
            goto L1f1
        L1f0:
            r6 = r0
        L1f1:
            if (r6 != 0) goto L1f4
            goto L21d
        L1f4:
            boolean r5 = r9.s(r0, r3, r10)
            if (r5 == 0) goto L1fb
            goto L210
        L1fb:
            int r3 = r9.A(r3)
            r3 = r3 & r4
            long r5 = (long) r3
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r5, r10)
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.C4783k2.d(r5, r11)
            boolean r3 = com.google.android.gms.internal.play_billing.U1.e(r3, r5)
            if (r3 != 0) goto L210
            goto L21d
        L210:
            int r1 = r1 + 1
            goto L1d7
        L213:
            com.google.android.gms.internal.play_billing.f2 r1 = r10.zzc
            com.google.android.gms.internal.play_billing.f2 r2 = r11.zzc
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L21e
        L21d:
            return r0
        L21e:
            boolean r9 = r9.f53997f
            if (r9 == 0) goto L22f
            com.google.android.gms.internal.play_billing.m1 r10 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r10
            com.google.android.gms.internal.play_billing.h1 r9 = r10.zzb
            com.google.android.gms.internal.play_billing.m1 r11 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r11
            com.google.android.gms.internal.play_billing.h1 r10 = r11.zzb
            boolean r9 = r9.equals(r10)
            return r9
        L22f:
            return r6
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final com.google.android.gms.internal.play_billing.AbstractC4802p1 d() {
            r0 = this;
            com.google.android.gms.internal.play_billing.L1 r0 = r0.f53996e
            com.google.android.gms.internal.play_billing.p1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r0
            com.google.android.gms.internal.play_billing.p1 r0 = r0.o()
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final boolean e(java.lang.Object r15) {
            r14 = this;
            r0 = 0
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0
            r4 = r2
            r3 = r1
        L7:
            int r5 = r14.f53999h
            r6 = 1
            if (r2 >= r5) goto L10f
            int[] r5 = r14.f53998g
            r9 = r5[r2]
            int r5 = r14.A(r9)
            int r7 = r9 + 2
            int[] r13 = r14.f53992a
            r7 = r13[r7]
            r8 = r7 & r1
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L2e
            if (r8 == r1) goto L2b
            long r3 = (long) r8
            sun.misc.Unsafe r6 = com.google.android.gms.internal.play_billing.O1.f53991k
            int r4 = r6.getInt(r15, r3)
        L2b:
            r11 = r4
            r10 = r8
            goto L30
        L2e:
            r10 = r3
            r11 = r4
        L30:
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r3 = r3 & r5
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L3f
            boolean r14 = r7.q(r8, r9, r10, r11, r12)
            if (r14 != 0) goto L3f
            goto L106
        L3f:
            int r14 = z(r5)
            r15 = 9
            if (r14 == r15) goto Lef
            r15 = 17
            if (r14 == r15) goto Lef
            r15 = 27
            if (r14 == r15) goto Lc7
            r15 = 60
            if (r14 == r15) goto Lad
            r15 = 68
            if (r14 == r15) goto Lad
            r15 = 49
            if (r14 == r15) goto Lc7
            r15 = 50
            if (r14 == r15) goto L61
            goto L107
        L61:
            r14 = r5 & r1
            long r14 = (long) r14
            java.lang.Object r14 = com.google.android.gms.internal.play_billing.C4783k2.d(r14, r8)
            com.google.android.gms.internal.play_billing.I1 r14 = (com.google.android.gms.internal.play_billing.I1) r14
            boolean r15 = r14.isEmpty()
            if (r15 != 0) goto L107
            int r9 = r9 / 3
            java.lang.Object[] r15 = r7.f53993b
            int r9 = r9 + r9
            r15 = r15[r9]
            com.google.android.gms.internal.play_billing.H1 r15 = (com.google.android.gms.internal.play_billing.H1) r15
            Ad.c r15 = r15.f53960a
            java.lang.Object r15 = r15.f428c
            com.google.android.gms.internal.play_billing.r2 r15 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r15
            com.google.android.gms.internal.play_billing.s2 r15 = r15.e()
            com.google.android.gms.internal.play_billing.s2 r3 = com.google.android.gms.internal.play_billing.EnumC4814s2.zzi
            if (r15 != r3) goto L107
            java.util.Collection r14 = r14.values()
            java.util.Iterator r14 = r14.iterator()
            r15 = 0
        L90:
            boolean r3 = r14.hasNext()
            if (r3 == 0) goto L107
            java.lang.Object r3 = r14.next()
            if (r15 != 0) goto La6
            com.google.android.gms.internal.play_billing.Q1 r15 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r4 = r3.getClass()
            com.google.android.gms.internal.play_billing.T1 r15 = r15.a(r4)
        La6:
            boolean r3 = r15.e(r3)
            if (r3 != 0) goto L90
            goto L106
        Lad:
            r14 = r13[r9]
            boolean r14 = r7.s(r14, r9, r8)
            if (r14 == 0) goto L107
            com.google.android.gms.internal.play_billing.T1 r14 = r7.D(r9)
            r15 = r5 & r1
            long r3 = (long) r15
            java.lang.Object r15 = com.google.android.gms.internal.play_billing.C4783k2.d(r3, r8)
            boolean r14 = r14.e(r15)
            if (r14 != 0) goto L107
            goto L106
        Lc7:
            r14 = r5 & r1
            long r14 = (long) r14
            java.lang.Object r14 = com.google.android.gms.internal.play_billing.C4783k2.d(r14, r8)
            java.util.List r14 = (java.util.List) r14
            boolean r15 = r14.isEmpty()
            if (r15 != 0) goto L107
            com.google.android.gms.internal.play_billing.T1 r15 = r7.D(r9)
            r3 = r0
        Ldb:
            int r4 = r14.size()
            if (r3 >= r4) goto L107
            java.lang.Object r4 = r14.get(r3)
            boolean r4 = r15.e(r4)
            if (r4 != 0) goto Lec
            goto L106
        Lec:
            int r3 = r3 + 1
            goto Ldb
        Lef:
            boolean r14 = r7.q(r8, r9, r10, r11, r12)
            if (r14 == 0) goto L107
            com.google.android.gms.internal.play_billing.T1 r14 = r7.D(r9)
            r15 = r5 & r1
            long r3 = (long) r15
            java.lang.Object r15 = com.google.android.gms.internal.play_billing.C4783k2.d(r3, r8)
            boolean r14 = r14.e(r15)
            if (r14 != 0) goto L107
        L106:
            return r0
        L107:
            int r2 = r2 + 1
            r14 = r7
            r15 = r8
            r3 = r10
            r4 = r11
            goto L7
        L10f:
            r7 = r14
            r8 = r15
            boolean r14 = r7.f53997f
            if (r14 == 0) goto L11d
            r15 = r8
            com.google.android.gms.internal.play_billing.m1 r15 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r15
            com.google.android.gms.internal.play_billing.h1 r14 = r15.zzb
            r14.e()
        L11d:
            return r6
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void f(java.lang.Object r24, com.google.android.gms.internal.play_billing.Y0 r25) throws java.io.IOException {
            r23 = this;
            r0 = r23
            r1 = r24
            r6 = r25
            r7 = 2
            boolean r2 = r0.f53997f
            if (r2 == 0) goto L24
            r2 = r1
            com.google.android.gms.internal.play_billing.m1 r2 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r2
            com.google.android.gms.internal.play_billing.h1 r2 = r2.zzb
            com.google.android.gms.internal.play_billing.V1 r3 = r2.f54110a
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L24
            java.util.Iterator r2 = r2.b()
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            r11 = r2
            goto L25
        L24:
            r11 = 0
        L25:
            sun.misc.Unsafe r12 = com.google.android.gms.internal.play_billing.O1.f53991k
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r13
            r2 = 0
            r4 = 0
        L2d:
            int[] r5 = r0.f53992a
            int r15 = r5.length
            if (r2 >= r15) goto L687
            int r15 = r0.A(r2)
            r16 = 0
            int r10 = z(r15)
            r14 = r5[r2]
            r17 = 1
            r9 = 17
            if (r10 > r9) goto L61
            int r9 = r2 + 2
            r9 = r5[r9]
            r7 = r9 & r13
            if (r7 == r3) goto L57
            if (r7 != r13) goto L50
            r4 = 0
            goto L56
        L50:
            long r3 = (long) r7
            int r3 = r12.getInt(r1, r3)
            r4 = r3
        L56:
            r3 = r7
        L57:
            int r7 = r9 >>> 20
            int r7 = r17 << r7
            r22 = r7
            r7 = r5
            r5 = r22
            goto L63
        L61:
            r7 = r5
            r5 = 0
        L63:
            if (r11 != 0) goto L680
            r9 = r15 & r13
            long r8 = (long) r9
            r18 = 63
            r13 = 4
            com.google.android.gms.internal.play_billing.W0 r15 = r6.f54059a
            switch(r10) {
                case 0: goto L660;
                case 1: goto L649;
                case 2: goto L638;
                case 3: goto L627;
                case 4: goto L616;
                case 5: goto L605;
                case 6: goto L5f4;
                case 7: goto L5e1;
                case 8: goto L5c3;
                case 9: goto L5ae;
                case 10: goto L59b;
                case 11: goto L58a;
                case 12: goto L579;
                case 13: goto L568;
                case 14: goto L557;
                case 15: goto L541;
                case 16: goto L52a;
                case 17: goto L50c;
                case 18: goto L4fb;
                case 19: goto L4ea;
                case 20: goto L4d9;
                case 21: goto L4c8;
                case 22: goto L4b7;
                case 23: goto L4a6;
                case 24: goto L495;
                case 25: goto L481;
                case 26: goto L42b;
                case 27: goto L3fe;
                case 28: goto L3d3;
                case 29: goto L3c2;
                case 30: goto L3b1;
                case 31: goto L3a0;
                case 32: goto L38f;
                case 33: goto L37e;
                case 34: goto L36a;
                case 35: goto L357;
                case 36: goto L344;
                case 37: goto L331;
                case 38: goto L31e;
                case 39: goto L30b;
                case 40: goto L2f8;
                case 41: goto L2e5;
                case 42: goto L2d3;
                case 43: goto L2c1;
                case 44: goto L2af;
                case 45: goto L29d;
                case 46: goto L28b;
                case 47: goto L279;
                case 48: goto L264;
                case 49: goto L22d;
                case 50: goto L1c1;
                case 51: goto L1a8;
                case 52: goto L18f;
                case 53: goto L180;
                case 54: goto L171;
                case 55: goto L162;
                case 56: goto L153;
                case 57: goto L144;
                case 58: goto L12f;
                case 59: goto L113;
                case 60: goto L100;
                case 61: goto Lef;
                case 62: goto Le1;
                case 63: goto Ld3;
                case 64: goto Lc5;
                case 65: goto Lb7;
                case 66: goto La4;
                case 67: goto L91;
                case 68: goto L76;
                default: goto L70;
            }
        L70:
            r7 = 2
        L71:
            r10 = 0
        L72:
            r19 = 3
            goto L677
        L76:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            java.lang.Object r5 = r12.getObject(r1, r8)
            com.google.android.gms.internal.play_billing.T1 r7 = r0.D(r2)
            com.google.android.gms.internal.play_billing.K0 r5 = (com.google.android.gms.internal.play_billing.K0) r5
            r8 = 3
            r15.q(r14, r8)
            r7.f(r5, r6)
            r15.q(r14, r13)
            goto L70
        L91:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            long r7 = B(r8, r1)
            long r9 = r7 + r7
            long r7 = r7 >> r18
            long r7 = r7 ^ r9
            r15.t(r14, r7)
            goto L70
        La4:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            int r5 = x(r8, r1)
            int r7 = r5 + r5
            int r5 = r5 >> 31
            r5 = r5 ^ r7
            r15.r(r14, r5)
            goto L70
        Lb7:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            long r7 = B(r8, r1)
            r15.j(r14, r7)
            goto L70
        Lc5:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            int r5 = x(r8, r1)
            r15.h(r14, r5)
            goto L70
        Ld3:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            int r5 = x(r8, r1)
            r15.l(r14, r5)
            goto L70
        Le1:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            int r5 = x(r8, r1)
            r15.r(r14, r5)
            goto L70
        Lef:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            java.lang.Object r5 = r12.getObject(r1, r8)
            com.google.android.gms.internal.play_billing.U0 r5 = (com.google.android.gms.internal.play_billing.U0) r5
            r15.f(r14, r5)
            goto L70
        L100:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            java.lang.Object r5 = r12.getObject(r1, r8)
            com.google.android.gms.internal.play_billing.T1 r7 = r0.D(r2)
            r6.a(r14, r5, r7)
            goto L70
        L113:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            java.lang.Object r5 = r12.getObject(r1, r8)
            boolean r7 = r5 instanceof java.lang.String
            if (r7 == 0) goto L128
            java.lang.String r5 = (java.lang.String) r5
            r15.o(r14, r5)
            goto L70
        L128:
            com.google.android.gms.internal.play_billing.U0 r5 = (com.google.android.gms.internal.play_billing.U0) r5
            r15.f(r14, r5)
            goto L70
        L12f:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r1)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r15.e(r14, r5)
            goto L70
        L144:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            int r5 = x(r8, r1)
            r15.h(r14, r5)
            goto L70
        L153:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            long r7 = B(r8, r1)
            r15.j(r14, r7)
            goto L70
        L162:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            int r5 = x(r8, r1)
            r15.l(r14, r5)
            goto L70
        L171:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            long r7 = B(r8, r1)
            r15.t(r14, r7)
            goto L70
        L180:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            long r7 = B(r8, r1)
            r15.t(r14, r7)
            goto L70
        L18f:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r1)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r15.h(r14, r5)
            goto L70
        L1a8:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L70
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.C4783k2.d(r8, r1)
            java.lang.Double r5 = (java.lang.Double) r5
            double r7 = r5.doubleValue()
            long r7 = java.lang.Double.doubleToRawLongBits(r7)
            r15.j(r14, r7)
            goto L70
        L1c1:
            java.lang.Object r5 = r12.getObject(r1, r8)
            if (r5 == 0) goto L227
            r19 = 3
            int r7 = r2 / 3
            java.lang.Object[] r8 = r0.f53993b
            int r7 = r7 + r7
            r7 = r8[r7]
            com.google.android.gms.internal.play_billing.H1 r7 = (com.google.android.gms.internal.play_billing.H1) r7
            Ad.c r7 = r7.f53960a
            com.google.android.gms.internal.play_billing.I1 r5 = (com.google.android.gms.internal.play_billing.I1) r5
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L1de:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L227
            java.lang.Object r8 = r5.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            r10 = 2
            r15.q(r14, r10)
            java.lang.Object r9 = r8.getKey()
            java.lang.Object r13 = r8.getValue()
            java.lang.Object r10 = r7.f427b
            com.google.android.gms.internal.play_billing.r2 r10 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r10
            r20 = r3
            r3 = r17
            int r9 = com.google.android.gms.internal.play_billing.C4770h1.a(r10, r3, r9)
            java.lang.Object r3 = r7.f428c
            com.google.android.gms.internal.play_billing.r2 r3 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r3
            r18 = r7
            r7 = 2
            int r13 = com.google.android.gms.internal.play_billing.C4770h1.a(r3, r7, r13)
            int r13 = r13 + r9
            r15.s(r13)
            java.lang.Object r9 = r8.getKey()
            java.lang.Object r8 = r8.getValue()
            r13 = 1
            com.google.android.gms.internal.play_billing.C4770h1.d(r15, r10, r13, r9)
            com.google.android.gms.internal.play_billing.C4770h1.d(r15, r3, r7, r8)
            r7 = r18
            r3 = r20
            r17 = 1
            goto L1de
        L227:
            r7 = 2
        L228:
            r10 = 0
        L229:
            r17 = 1
            goto L72
        L22d:
            r20 = r3
            r3 = r7
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.T1 r8 = r0.D(r2)
            Gj.r r9 = com.google.android.gms.internal.play_billing.U1.f54041a
            if (r5 == 0) goto L261
            boolean r9 = r5.isEmpty()
            if (r9 != 0) goto L261
            r9 = 0
        L248:
            int r10 = r5.size()
            if (r9 >= r10) goto L261
            java.lang.Object r10 = r5.get(r9)
            com.google.android.gms.internal.play_billing.K0 r10 = (com.google.android.gms.internal.play_billing.K0) r10
            r14 = 3
            r15.q(r3, r14)
            r8.f(r10, r6)
            r15.q(r3, r13)
            r10 = 1
            int r9 = r9 + r10
            goto L248
        L261:
            r3 = r20
            goto L228
        L264:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.b(r3, r5, r6, r10)
        L275:
            r3 = r20
            goto L71
        L279:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.a(r3, r5, r6, r10)
            goto L275
        L28b:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.y(r3, r5, r6, r10)
            goto L275
        L29d:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.x(r3, r5, r6, r10)
            goto L275
        L2af:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.r(r3, r5, r6, r10)
            goto L275
        L2c1:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.c(r3, r5, r6, r10)
            goto L275
        L2d3:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.p(r3, r5, r6, r10)
            goto L275
        L2e5:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.s(r3, r5, r6, r10)
            goto L275
        L2f8:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.t(r3, r5, r6, r10)
            goto L275
        L30b:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.v(r3, r5, r6, r10)
            goto L275
        L31e:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.d(r3, r5, r6, r10)
            goto L275
        L331:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.w(r3, r5, r6, r10)
            goto L275
        L344:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.u(r3, r5, r6, r10)
            goto L275
        L357:
            r20 = r3
            r3 = r7
            r10 = r17
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.q(r3, r5, r6, r10)
            goto L275
        L36a:
            r20 = r3
            r3 = r7
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            r10 = 0
            com.google.android.gms.internal.play_billing.U1.b(r3, r5, r6, r10)
        L37a:
            r3 = r20
            goto L229
        L37e:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.a(r3, r5, r6, r10)
            goto L37a
        L38f:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.y(r3, r5, r6, r10)
            goto L37a
        L3a0:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.x(r3, r5, r6, r10)
            goto L37a
        L3b1:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.r(r3, r5, r6, r10)
            goto L37a
        L3c2:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.c(r3, r5, r6, r10)
            goto L37a
        L3d3:
            r20 = r3
            r3 = r7
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            Gj.r r8 = com.google.android.gms.internal.play_billing.U1.f54041a
            if (r5 == 0) goto L261
            boolean r8 = r5.isEmpty()
            if (r8 != 0) goto L261
            r10 = 0
        L3ea:
            int r8 = r5.size()
            if (r10 >= r8) goto L261
            java.lang.Object r8 = r5.get(r10)
            com.google.android.gms.internal.play_billing.U0 r8 = (com.google.android.gms.internal.play_billing.U0) r8
            r15.f(r3, r8)
            r17 = 1
            int r10 = r10 + 1
            goto L3ea
        L3fe:
            r20 = r3
            r3 = r7
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.T1 r8 = r0.D(r2)
            Gj.r r9 = com.google.android.gms.internal.play_billing.U1.f54041a
            if (r5 == 0) goto L261
            boolean r9 = r5.isEmpty()
            if (r9 != 0) goto L261
            r10 = 0
        L419:
            int r9 = r5.size()
            if (r10 >= r9) goto L261
            java.lang.Object r9 = r5.get(r10)
            r6.a(r3, r9, r8)
            r17 = 1
            int r10 = r10 + 1
            goto L419
        L42b:
            r20 = r3
            r3 = r7
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            Gj.r r8 = com.google.android.gms.internal.play_billing.U1.f54041a
            if (r5 == 0) goto L47d
            boolean r8 = r5.isEmpty()
            if (r8 != 0) goto L47d
            boolean r8 = r5 instanceof com.google.android.gms.internal.play_billing.D1
            if (r8 == 0) goto L468
            r8 = r5
            com.google.android.gms.internal.play_billing.D1 r8 = (com.google.android.gms.internal.play_billing.D1) r8
            r10 = 0
        L449:
            int r9 = r5.size()
            if (r10 >= r9) goto L47d
            java.lang.Object r9 = r8.a()
            boolean r13 = r9 instanceof java.lang.String
            if (r13 == 0) goto L45f
            java.lang.String r9 = (java.lang.String) r9
            r15.o(r3, r9)
        L45c:
            r17 = 1
            goto L465
        L45f:
            com.google.android.gms.internal.play_billing.U0 r9 = (com.google.android.gms.internal.play_billing.U0) r9
            r15.f(r3, r9)
            goto L45c
        L465:
            int r10 = r10 + 1
            goto L449
        L468:
            r17 = 1
            r10 = 0
        L46b:
            int r8 = r5.size()
            if (r10 >= r8) goto L275
            java.lang.Object r8 = r5.get(r10)
            java.lang.String r8 = (java.lang.String) r8
            r15.o(r3, r8)
            int r10 = r10 + 1
            goto L46b
        L47d:
            r17 = 1
            goto L275
        L481:
            r20 = r3
            r3 = r7
            r7 = 2
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            r10 = 0
            com.google.android.gms.internal.play_billing.U1.p(r3, r5, r6, r10)
        L491:
            r3 = r20
            goto L72
        L495:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.s(r3, r5, r6, r10)
            goto L491
        L4a6:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.t(r3, r5, r6, r10)
            goto L491
        L4b7:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.v(r3, r5, r6, r10)
            goto L491
        L4c8:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.d(r3, r5, r6, r10)
            goto L491
        L4d9:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.w(r3, r5, r6, r10)
            goto L491
        L4ea:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.u(r3, r5, r6, r10)
            goto L491
        L4fb:
            r20 = r3
            r3 = r7
            r7 = 2
            r10 = 0
            r3 = r3[r2]
            java.lang.Object r5 = r12.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.play_billing.U1.q(r3, r5, r6, r10)
            goto L491
        L50c:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            java.lang.Object r5 = r12.getObject(r1, r8)
            com.google.android.gms.internal.play_billing.T1 r8 = r0.D(r2)
            com.google.android.gms.internal.play_billing.K0 r5 = (com.google.android.gms.internal.play_billing.K0) r5
            r9 = 3
            r15.q(r14, r9)
            r8.f(r5, r6)
            r15.q(r14, r13)
            goto L72
        L52a:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            long r8 = r12.getLong(r1, r8)
            long r20 = r8 + r8
            long r8 = r8 >> r18
            long r8 = r20 ^ r8
            r15.t(r14, r8)
            goto L72
        L541:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            int r0 = r12.getInt(r1, r8)
            int r5 = r0 + r0
            int r0 = r0 >> 31
            r0 = r0 ^ r5
            r15.r(r14, r0)
            goto L72
        L557:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            long r8 = r12.getLong(r1, r8)
            r15.j(r14, r8)
            goto L72
        L568:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            int r0 = r12.getInt(r1, r8)
            r15.h(r14, r0)
            goto L72
        L579:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            int r0 = r12.getInt(r1, r8)
            r15.l(r14, r0)
            goto L72
        L58a:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            int r0 = r12.getInt(r1, r8)
            r15.r(r14, r0)
            goto L72
        L59b:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            java.lang.Object r0 = r12.getObject(r1, r8)
            com.google.android.gms.internal.play_billing.U0 r0 = (com.google.android.gms.internal.play_billing.U0) r0
            r15.f(r14, r0)
            goto L72
        L5ae:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            java.lang.Object r5 = r12.getObject(r1, r8)
            com.google.android.gms.internal.play_billing.T1 r8 = r0.D(r2)
            r6.a(r14, r5, r8)
            goto L72
        L5c3:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            java.lang.Object r0 = r12.getObject(r1, r8)
            boolean r5 = r0 instanceof java.lang.String
            if (r5 == 0) goto L5da
            java.lang.String r0 = (java.lang.String) r0
            r15.o(r14, r0)
            goto L72
        L5da:
            com.google.android.gms.internal.play_billing.U0 r0 = (com.google.android.gms.internal.play_billing.U0) r0
            r15.f(r14, r0)
            goto L72
        L5e1:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            boolean r0 = r0.f(r8, r1)
            r15.e(r14, r0)
            goto L72
        L5f4:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            int r0 = r12.getInt(r1, r8)
            r15.h(r14, r0)
            goto L72
        L605:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            long r8 = r12.getLong(r1, r8)
            r15.j(r14, r8)
            goto L72
        L616:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            int r0 = r12.getInt(r1, r8)
            r15.l(r14, r0)
            goto L72
        L627:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            long r8 = r12.getLong(r1, r8)
            r15.t(r14, r8)
            goto L72
        L638:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            long r8 = r12.getLong(r1, r8)
            r15.t(r14, r8)
            goto L72
        L649:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            float r0 = r0.b(r8, r1)
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r15.h(r14, r0)
            goto L72
        L660:
            r7 = 2
            r10 = 0
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L72
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            double r8 = r0.a(r8, r1)
            long r8 = java.lang.Double.doubleToRawLongBits(r8)
            r15.j(r14, r8)
            goto L72
        L677:
            int r2 = r2 + 3
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r23
            goto L2d
        L680:
            java.lang.Object r0 = r11.getKey()
            com.google.android.gms.internal.play_billing.n1 r0 = (com.google.android.gms.internal.play_billing.C4794n1) r0
            throw r16
        L687:
            r16 = 0
            if (r11 != 0) goto L694
            r0 = r1
            com.google.android.gms.internal.play_billing.p1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r0
            com.google.android.gms.internal.play_billing.f2 r0 = r0.zzc
            r0.d(r6)
            return
        L694:
            java.lang.Object r0 = r11.getKey()
            com.google.android.gms.internal.play_billing.n1 r0 = (com.google.android.gms.internal.play_billing.C4794n1) r0
            throw r16
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final int g(com.google.android.gms.internal.play_billing.AbstractC4802p1 r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r6 = 2
            r7 = 1
            sun.misc.Unsafe r8 = com.google.android.gms.internal.play_billing.O1.f53991k
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r10
            r2 = 0
            r4 = 0
            r11 = 0
        Lf:
            int[] r5 = r0.f53992a
            int r12 = r5.length
            if (r2 >= r12) goto L7fb
            int r12 = r0.A(r2)
            int r13 = z(r12)
            r14 = r5[r2]
            int r15 = r2 + 2
            r5 = r5[r15]
            r15 = r5 & r10
            r9 = 17
            if (r13 > r9) goto L3a
            if (r15 == r3) goto L35
            if (r15 != r10) goto L2e
            r4 = 0
            goto L34
        L2e:
            long r3 = (long) r15
            int r3 = r8.getInt(r1, r3)
            r4 = r3
        L34:
            r3 = r15
        L35:
            int r5 = r5 >>> 20
            int r5 = r7 << r5
            goto L3b
        L3a:
            r5 = 0
        L3b:
            r9 = r12 & r10
            com.google.android.gms.internal.play_billing.i1 r12 = com.google.android.gms.internal.play_billing.EnumC4774i1.zzJ
            int r12 = r12.a()
            if (r13 < r12) goto L4a
            com.google.android.gms.internal.play_billing.i1 r12 = com.google.android.gms.internal.play_billing.EnumC4774i1.zzW
            r12.getClass()
        L4a:
            long r6 = (long) r9
            r9 = 8
            r10 = 4
            r16 = 63
            switch(r13) {
                case 0: goto L7e4;
                case 1: goto L7d5;
                case 2: goto L7be;
                case 3: goto L7a7;
                case 4: goto L78c;
                case 5: goto L77d;
                case 6: goto L76e;
                case 7: goto L758;
                case 8: goto L725;
                case 9: goto L702;
                case 10: goto L6e5;
                case 11: goto L6cf;
                case 12: goto L6b8;
                case 13: goto L6aa;
                case 14: goto L697;
                case 15: goto L67c;
                case 16: goto L65b;
                case 17: goto L637;
                case 18: goto L628;
                case 19: goto L619;
                case 20: goto L5f5;
                case 21: goto L5d6;
                case 22: goto L5b7;
                case 23: goto L5a8;
                case 24: goto L599;
                case 25: goto L57a;
                case 26: goto L50e;
                case 27: goto L4db;
                case 28: goto L4a9;
                case 29: goto L48c;
                case 30: goto L46f;
                case 31: goto L461;
                case 32: goto L451;
                case 33: goto L434;
                case 34: goto L412;
                case 35: goto L3f4;
                case 36: goto L3d6;
                case 37: goto L3bb;
                case 38: goto L3a0;
                case 39: goto L385;
                case 40: goto L367;
                case 41: goto L349;
                case 42: goto L32c;
                case 43: goto L311;
                case 44: goto L2f6;
                case 45: goto L2d8;
                case 46: goto L2ba;
                case 47: goto L2a0;
                case 48: goto L286;
                case 49: goto L251;
                case 50: goto L1ee;
                case 51: goto L1e0;
                case 52: goto L1d2;
                case 53: goto L1bc;
                case 54: goto L1a6;
                case 55: goto L18f;
                case 56: goto L181;
                case 57: goto L173;
                case 58: goto L164;
                case 59: goto L132;
                case 60: goto L110;
                case 61: goto Lf4;
                case 62: goto Ldf;
                case 63: goto Lc9;
                case 64: goto Lbc;
                case 65: goto Laf;
                case 66: goto L95;
                case 67: goto L79;
                case 68: goto L54;
                default: goto L53;
            }
        L53:
            goto L75
        L54:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            java.lang.Object r5 = r8.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.L1 r5 = (com.google.android.gms.internal.play_billing.L1) r5
            com.google.android.gms.internal.play_billing.T1 r6 = r0.D(r2)
            Gj.r r7 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r7 = r14 << 3
            int r7 = com.google.android.gms.internal.play_billing.W0.v(r7)
            int r7 = r7 + r7
            com.google.android.gms.internal.play_billing.K0 r5 = (com.google.android.gms.internal.play_billing.K0) r5
            int r5 = r5.c(r6)
            int r5 = r5 + r7
            int r11 = r11 + r5
        L75:
            r12 = 2
        L76:
            r15 = 1
            goto L7f2
        L79:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            long r6 = B(r6, r1)
            long r9 = r6 + r6
            long r6 = r6 >> r16
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            long r6 = r6 ^ r9
            int r6 = com.google.android.gms.internal.play_billing.W0.w(r6)
        L92:
            int r6 = r6 + r5
            int r11 = r11 + r6
            goto L75
        L95:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r6 = x(r6, r1)
            int r7 = r6 + r6
            int r6 = r6 >> 31
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            r6 = r6 ^ r7
            int r11 = C3.C0993k.a(r6, r5, r11)
            goto L75
        Laf:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r11 = C3.C0993k.a(r5, r9, r11)
            goto L75
        Lbc:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r11 = C3.C0993k.a(r5, r10, r11)
            goto L75
        Lc9:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r6 = x(r6, r1)
            long r6 = (long) r6
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r6 = com.google.android.gms.internal.play_billing.W0.w(r6)
            goto L92
        Ldf:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r6 = x(r6, r1)
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = C3.C0993k.a(r6, r5, r11)
            goto L75
        Lf4:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            java.lang.Object r6 = r8.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.U0 r6 = (com.google.android.gms.internal.play_billing.U0) r6
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r6 = r6.f()
            int r11 = A.b.a(r6, r6, r5, r11)
            goto L75
        L110:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            java.lang.Object r6 = r8.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.T1 r7 = r0.D(r2)
            Gj.r r9 = com.google.android.gms.internal.play_billing.U1.f54041a
            com.google.android.gms.internal.play_billing.K0 r6 = (com.google.android.gms.internal.play_billing.K0) r6
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r6 = r6.c(r7)
            int r11 = A.b.a(r6, r6, r5, r11)
            goto L75
        L132:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            java.lang.Object r6 = r8.getObject(r1, r6)
            boolean r7 = r6 instanceof com.google.android.gms.internal.play_billing.U0
            if (r7 == 0) goto L152
            com.google.android.gms.internal.play_billing.U0 r6 = (com.google.android.gms.internal.play_billing.U0) r6
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r6 = r6.f()
            int r11 = A.b.a(r6, r6, r5, r11)
            goto L75
        L152:
            java.lang.String r6 = (java.lang.String) r6
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r7 = com.google.android.gms.internal.play_billing.C4799o2.f54154a
            int r6 = com.google.android.gms.internal.play_billing.C4787l2.a(r6)
            int r11 = A.b.a(r6, r6, r5, r11)
            goto L75
        L164:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            r15 = 1
            int r11 = C3.C0993k.a(r5, r15, r11)
            goto L75
        L173:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r11 = C3.C0993k.a(r5, r10, r11)
            goto L75
        L181:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r11 = C3.C0993k.a(r5, r9, r11)
            goto L75
        L18f:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r6 = x(r6, r1)
            long r6 = (long) r6
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r6 = com.google.android.gms.internal.play_billing.W0.w(r6)
            goto L92
        L1a6:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            long r6 = B(r6, r1)
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r6 = com.google.android.gms.internal.play_billing.W0.w(r6)
            goto L92
        L1bc:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            long r6 = B(r6, r1)
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r6 = com.google.android.gms.internal.play_billing.W0.w(r6)
            goto L92
        L1d2:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r11 = C3.C0993k.a(r5, r10, r11)
            goto L75
        L1e0:
            boolean r5 = r0.s(r14, r2, r1)
            if (r5 == 0) goto L75
            int r5 = r14 << 3
            int r11 = C3.C0993k.a(r5, r9, r11)
            goto L75
        L1ee:
            java.lang.Object r5 = r8.getObject(r1, r6)
            int r6 = r2 / 3
            java.lang.Object[] r7 = r0.f53993b
            int r6 = r6 + r6
            r6 = r7[r6]
            com.google.android.gms.internal.play_billing.I1 r5 = (com.google.android.gms.internal.play_billing.I1) r5
            com.google.android.gms.internal.play_billing.H1 r6 = (com.google.android.gms.internal.play_billing.H1) r6
            boolean r7 = r5.isEmpty()
            if (r7 == 0) goto L208
            r7 = 0
        L204:
            r17 = r3
            r12 = 2
            goto L24c
        L208:
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r7 = 0
        L211:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L204
            java.lang.Object r9 = r5.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getKey()
            java.lang.Object r9 = r9.getValue()
            r6.getClass()
            int r13 = r14 << 3
            int r13 = com.google.android.gms.internal.play_billing.W0.v(r13)
            Ad.c r12 = r6.f53960a
            java.lang.Object r15 = r12.f427b
            com.google.android.gms.internal.play_billing.r2 r15 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r15
            r17 = r3
            r3 = 1
            int r10 = com.google.android.gms.internal.play_billing.C4770h1.a(r15, r3, r10)
            java.lang.Object r3 = r12.f428c
            com.google.android.gms.internal.play_billing.r2 r3 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r3
            r12 = 2
            int r3 = com.google.android.gms.internal.play_billing.C4770h1.a(r3, r12, r9)
            int r3 = r3 + r10
            int r7 = A.b.a(r3, r3, r13, r7)
            r3 = r17
            goto L211
        L24c:
            int r11 = r11 + r7
        L24d:
            r3 = r17
            goto L76
        L251:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.play_billing.T1 r5 = r0.D(r2)
            Gj.r r6 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r6 = r3.size()
            if (r6 != 0) goto L268
            r9 = 0
            goto L284
        L268:
            r7 = 0
            r9 = 0
        L26a:
            if (r7 >= r6) goto L284
            java.lang.Object r10 = r3.get(r7)
            com.google.android.gms.internal.play_billing.L1 r10 = (com.google.android.gms.internal.play_billing.L1) r10
            int r13 = r14 << 3
            int r13 = com.google.android.gms.internal.play_billing.W0.v(r13)
            int r13 = r13 + r13
            com.google.android.gms.internal.play_billing.K0 r10 = (com.google.android.gms.internal.play_billing.K0) r10
            int r10 = r10.c(r5)
            int r10 = r10 + r13
            int r9 = r9 + r10
            r15 = 1
            int r7 = r7 + r15
            goto L26a
        L284:
            int r11 = r11 + r9
            goto L24d
        L286:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.l(r3)
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L2a0:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.k(r3)
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L2ba:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r3.size()
            int r3 = r3 * r9
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L2d8:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r3.size()
            int r3 = r3 * r10
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L2f6:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.f(r3)
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L311:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.m(r3)
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L32c:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r3.size()
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L349:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r3.size()
            int r3 = r3 * r10
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L367:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r3.size()
            int r3 = r3 * r9
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L385:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.i(r3)
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L3a0:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.n(r3)
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L3bb:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.j(r3)
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L3d6:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r3.size()
            int r3 = r3 * r10
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L3f4:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r3.size()
            int r3 = r3 * r9
            if (r3 <= 0) goto L24d
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r11 = A.b.a(r3, r5, r3, r11)
            goto L24d
        L412:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L425
        L423:
            r6 = 0
            goto L431
        L425:
            int r6 = r14 << 3
            int r3 = com.google.android.gms.internal.play_billing.U1.l(r3)
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
        L42f:
            int r6 = r6 * r5
            int r6 = r6 + r3
        L431:
            int r11 = r11 + r6
            goto L24d
        L434:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L446
            goto L423
        L446:
            int r6 = r14 << 3
            int r3 = com.google.android.gms.internal.play_billing.U1.k(r3)
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
            goto L42f
        L451:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.h(r14, r3)
        L45e:
            int r11 = r11 + r3
            goto L24d
        L461:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.g(r14, r3)
            goto L45e
        L46f:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L481
            goto L423
        L481:
            int r6 = r14 << 3
            int r3 = com.google.android.gms.internal.play_billing.U1.f(r3)
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
            goto L42f
        L48c:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L49e
            goto L423
        L49e:
            int r6 = r14 << 3
            int r3 = com.google.android.gms.internal.play_billing.U1.m(r3)
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
            goto L42f
        L4a9:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L4bc
            goto L423
        L4bc:
            int r6 = r14 << 3
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
            int r6 = r6 * r5
            r5 = 0
        L4c4:
            int r7 = r3.size()
            if (r5 >= r7) goto L431
            java.lang.Object r7 = r3.get(r5)
            com.google.android.gms.internal.play_billing.U0 r7 = (com.google.android.gms.internal.play_billing.U0) r7
            int r7 = r7.f()
            int r6 = C3.C0993k.a(r7, r7, r6)
            r15 = 1
            int r5 = r5 + r15
            goto L4c4
        L4db:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.play_billing.T1 r5 = r0.D(r2)
            Gj.r r6 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r6 = r3.size()
            if (r6 != 0) goto L4f3
            r7 = 0
            goto L24c
        L4f3:
            int r7 = r14 << 3
            int r7 = com.google.android.gms.internal.play_billing.W0.v(r7)
            int r7 = r7 * r6
            r9 = 0
        L4fb:
            if (r9 >= r6) goto L24c
            java.lang.Object r10 = r3.get(r9)
            com.google.android.gms.internal.play_billing.K0 r10 = (com.google.android.gms.internal.play_billing.K0) r10
            int r10 = r10.c(r5)
            int r7 = C3.C0993k.a(r10, r10, r7)
            r15 = 1
            int r9 = r9 + r15
            goto L4fb
        L50e:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L521
            goto L423
        L521:
            int r6 = r14 << 3
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
            int r6 = r6 * r5
            boolean r7 = r3 instanceof com.google.android.gms.internal.play_billing.D1
            if (r7 == 0) goto L554
            com.google.android.gms.internal.play_billing.D1 r3 = (com.google.android.gms.internal.play_billing.D1) r3
            r7 = 0
        L52f:
            if (r7 >= r5) goto L431
            java.lang.Object r9 = r3.a()
            boolean r10 = r9 instanceof com.google.android.gms.internal.play_billing.U0
            if (r10 == 0) goto L545
            com.google.android.gms.internal.play_billing.U0 r9 = (com.google.android.gms.internal.play_billing.U0) r9
            int r9 = r9.f()
            int r6 = C3.C0993k.a(r9, r9, r6)
        L543:
            r15 = 1
            goto L552
        L545:
            java.lang.String r9 = (java.lang.String) r9
            int r10 = com.google.android.gms.internal.play_billing.C4799o2.f54154a
            int r9 = com.google.android.gms.internal.play_billing.C4787l2.a(r9)
            int r6 = C3.C0993k.a(r9, r9, r6)
            goto L543
        L552:
            int r7 = r7 + r15
            goto L52f
        L554:
            r7 = 0
        L555:
            if (r7 >= r5) goto L431
            java.lang.Object r9 = r3.get(r7)
            boolean r10 = r9 instanceof com.google.android.gms.internal.play_billing.U0
            if (r10 == 0) goto L56b
            com.google.android.gms.internal.play_billing.U0 r9 = (com.google.android.gms.internal.play_billing.U0) r9
            int r9 = r9.f()
            int r6 = C3.C0993k.a(r9, r9, r6)
        L569:
            r15 = 1
            goto L578
        L56b:
            java.lang.String r9 = (java.lang.String) r9
            int r10 = com.google.android.gms.internal.play_billing.C4799o2.f54154a
            int r9 = com.google.android.gms.internal.play_billing.C4787l2.a(r9)
            int r6 = C3.C0993k.a(r9, r9, r6)
            goto L569
        L578:
            int r7 = r7 + r15
            goto L555
        L57a:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r3 = r3.size()
            if (r3 != 0) goto L58d
        L58b:
            r5 = 0
            goto L596
        L58d:
            int r5 = r14 << 3
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            r15 = 1
            int r5 = r5 + r15
            int r5 = r5 * r3
        L596:
            int r11 = r11 + r5
            goto L24d
        L599:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.g(r14, r3)
            goto L45e
        L5a8:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.h(r14, r3)
            goto L45e
        L5b7:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L5ca
            goto L423
        L5ca:
            int r6 = r14 << 3
            int r3 = com.google.android.gms.internal.play_billing.U1.i(r3)
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
            goto L42f
        L5d6:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L5e9
            goto L423
        L5e9:
            int r6 = r14 << 3
            int r3 = com.google.android.gms.internal.play_billing.U1.n(r3)
            int r6 = com.google.android.gms.internal.play_billing.W0.v(r6)
            goto L42f
        L5f5:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            Gj.r r5 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r5 = r3.size()
            if (r5 != 0) goto L607
            goto L58b
        L607:
            int r5 = r14 << 3
            int r6 = com.google.android.gms.internal.play_billing.U1.j(r3)
            int r3 = r3.size()
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r5 = r5 * r3
            int r5 = r5 + r6
            goto L596
        L619:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.g(r14, r3)
            goto L45e
        L628:
            r17 = r3
            r12 = 2
            java.lang.Object r3 = r8.getObject(r1, r6)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.play_billing.U1.h(r14, r3)
            goto L45e
        L637:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L76
            java.lang.Object r5 = r8.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.L1 r5 = (com.google.android.gms.internal.play_billing.L1) r5
            com.google.android.gms.internal.play_billing.T1 r6 = r0.D(r2)
            Gj.r r7 = com.google.android.gms.internal.play_billing.U1.f54041a
            int r7 = r14 << 3
            int r7 = com.google.android.gms.internal.play_billing.W0.v(r7)
            int r7 = r7 + r7
            com.google.android.gms.internal.play_billing.K0 r5 = (com.google.android.gms.internal.play_billing.K0) r5
            int r5 = r5.c(r6)
            int r5 = r5 + r7
            int r11 = r11 + r5
            goto L76
        L65b:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L677
            int r0 = r14 << 3
            long r5 = r8.getLong(r1, r6)
            long r9 = r5 + r5
            long r5 = r5 >> r16
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            long r5 = r5 ^ r9
            int r5 = com.google.android.gms.internal.play_billing.W0.w(r5)
        L675:
            int r5 = r5 + r0
            int r11 = r11 + r5
        L677:
            r15 = 1
        L678:
            r0 = r18
            goto L7f2
        L67c:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L677
            int r0 = r14 << 3
            int r5 = r8.getInt(r1, r6)
            int r6 = r5 + r5
            int r5 = r5 >> 31
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            r5 = r5 ^ r6
            int r11 = C3.C0993k.a(r5, r0, r11)
            goto L677
        L697:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L6a4
            int r0 = r14 << 3
            int r11 = C3.C0993k.a(r0, r9, r11)
        L6a4:
            r0 = r18
            r1 = r19
            goto L76
        L6aa:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L6a4
            int r0 = r14 << 3
            int r11 = C3.C0993k.a(r0, r10, r11)
            goto L6a4
        L6b8:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L677
            int r0 = r14 << 3
            int r5 = r8.getInt(r1, r6)
            long r5 = (long) r5
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r5 = com.google.android.gms.internal.play_billing.W0.w(r5)
            goto L675
        L6cf:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L677
            int r0 = r14 << 3
            int r5 = r8.getInt(r1, r6)
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r11 = C3.C0993k.a(r5, r0, r11)
            goto L677
        L6e5:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L677
            int r0 = r14 << 3
            java.lang.Object r5 = r8.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.U0 r5 = (com.google.android.gms.internal.play_billing.U0) r5
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r5 = r5.f()
            int r11 = A.b.a(r5, r5, r0, r11)
            goto L677
        L702:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L76
            int r5 = r14 << 3
            java.lang.Object r6 = r8.getObject(r1, r6)
            com.google.android.gms.internal.play_billing.T1 r7 = r0.D(r2)
            Gj.r r9 = com.google.android.gms.internal.play_billing.U1.f54041a
            com.google.android.gms.internal.play_billing.K0 r6 = (com.google.android.gms.internal.play_billing.K0) r6
            int r5 = com.google.android.gms.internal.play_billing.W0.v(r5)
            int r6 = r6.c(r7)
            int r11 = A.b.a(r6, r6, r5, r11)
            goto L76
        L725:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L677
            int r0 = r14 << 3
            java.lang.Object r5 = r8.getObject(r1, r6)
            boolean r6 = r5 instanceof com.google.android.gms.internal.play_billing.U0
            if (r6 == 0) goto L746
            com.google.android.gms.internal.play_billing.U0 r5 = (com.google.android.gms.internal.play_billing.U0) r5
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r5 = r5.f()
            int r11 = A.b.a(r5, r5, r0, r11)
            goto L677
        L746:
            java.lang.String r5 = (java.lang.String) r5
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r6 = com.google.android.gms.internal.play_billing.C4799o2.f54154a
            int r5 = com.google.android.gms.internal.play_billing.C4787l2.a(r5)
            int r11 = A.b.a(r5, r5, r0, r11)
            goto L677
        L758:
            r12 = 2
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L76c
            int r0 = r14 << 3
            r15 = 1
            int r11 = C3.C0993k.a(r0, r15, r11)
        L766:
            r0 = r18
            r1 = r19
            goto L7f2
        L76c:
            r15 = 1
            goto L766
        L76e:
            r12 = 2
            r15 = 1
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L766
            int r0 = r14 << 3
            int r11 = C3.C0993k.a(r0, r10, r11)
            goto L766
        L77d:
            r12 = 2
            r15 = 1
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L766
            int r0 = r14 << 3
            int r11 = C3.C0993k.a(r0, r9, r11)
            goto L766
        L78c:
            r12 = 2
            r15 = 1
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L678
            int r0 = r14 << 3
            int r5 = r8.getInt(r1, r6)
            long r5 = (long) r5
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r5 = com.google.android.gms.internal.play_billing.W0.w(r5)
        L7a3:
            int r5 = r5 + r0
            int r11 = r11 + r5
            goto L678
        L7a7:
            r12 = 2
            r15 = 1
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L678
            int r0 = r14 << 3
            long r5 = r8.getLong(r1, r6)
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r5 = com.google.android.gms.internal.play_billing.W0.w(r5)
            goto L7a3
        L7be:
            r12 = 2
            r15 = 1
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L678
            int r0 = r14 << 3
            long r5 = r8.getLong(r1, r6)
            int r0 = com.google.android.gms.internal.play_billing.W0.v(r0)
            int r5 = com.google.android.gms.internal.play_billing.W0.w(r5)
            goto L7a3
        L7d5:
            r12 = 2
            r15 = 1
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L766
            int r0 = r14 << 3
            int r11 = C3.C0993k.a(r0, r10, r11)
            goto L766
        L7e4:
            r12 = 2
            r15 = 1
            boolean r5 = r0.q(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L7f2
            int r5 = r14 << 3
            int r11 = C3.C0993k.a(r5, r9, r11)
        L7f2:
            int r2 = r2 + 3
            r6 = r12
            r7 = r15
            r10 = 1048575(0xfffff, float:1.469367E-39)
            goto Lf
        L7fb:
            com.google.android.gms.internal.play_billing.f2 r2 = r1.zzc
            int r2 = r2.a()
            int r2 = r2 + r11
            boolean r0 = r0.f53997f
            if (r0 == 0) goto L841
            r0 = r1
            com.google.android.gms.internal.play_billing.m1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r0
            com.google.android.gms.internal.play_billing.h1 r0 = r0.zzb
            com.google.android.gms.internal.play_billing.V1 r0 = r0.f54110a
            int r1 = r0.f54066b
            r3 = 0
            if (r1 > 0) goto L834
            java.util.Set r0 = r0.b()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L821
            goto L841
        L821:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.google.android.gms.internal.play_billing.g1 r1 = (com.google.android.gms.internal.play_billing.InterfaceC4766g1) r1
            r0.getValue()
            r1.b()
            throw r3
        L834:
            r1 = 0
            com.google.android.gms.internal.play_billing.W1 r0 = r0.d(r1)
            com.google.android.gms.internal.play_billing.g1 r1 = r0.f54052a
            java.lang.Object r0 = r0.f54053b
            r1.b()
            throw r3
        L841:
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final int h(com.google.android.gms.internal.play_billing.AbstractC4802p1 r9) {
            r8 = this;
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            int[] r3 = r8.f53992a
            int r3 = r3.length
            r4 = 1048575(0xfffff, float:1.469367E-39)
            if (r1 >= r3) goto L109
            int r3 = r8.A(r1)
            int r5 = z(r3)
            r6 = 50
            if (r5 <= r6) goto L1b
            r6 = 69
            if (r5 < r6) goto L105
        L1b:
            r3 = r3 & r4
            long r3 = (long) r3
            r6 = 37
            r7 = 32
            switch(r5) {
                case 0: goto Lf5;
                case 1: goto Le7;
                case 2: goto Ldd;
                case 3: goto Ld3;
                case 4: goto Lcb;
                case 5: goto Lc2;
                case 6: goto Lba;
                case 7: goto La6;
                case 8: goto L99;
                case 9: goto L8c;
                case 10: goto L81;
                case 11: goto L7a;
                case 12: goto L73;
                case 13: goto L6c;
                case 14: goto L63;
                case 15: goto L5c;
                case 16: goto L4d;
                case 17: goto L3e;
                case 18: goto L33;
                case 19: goto L33;
                case 20: goto L33;
                case 21: goto L33;
                case 22: goto L33;
                case 23: goto L33;
                case 24: goto L33;
                case 25: goto L33;
                case 26: goto L33;
                case 27: goto L33;
                case 28: goto L33;
                case 29: goto L33;
                case 30: goto L33;
                case 31: goto L33;
                case 32: goto L33;
                case 33: goto L33;
                case 34: goto L33;
                case 35: goto L33;
                case 36: goto L33;
                case 37: goto L33;
                case 38: goto L33;
                case 39: goto L33;
                case 40: goto L33;
                case 41: goto L33;
                case 42: goto L33;
                case 43: goto L33;
                case 44: goto L33;
                case 45: goto L33;
                case 46: goto L33;
                case 47: goto L33;
                case 48: goto L33;
                case 49: goto L33;
                case 50: goto L26;
                default: goto L24;
            }
        L24:
            goto L105
        L26:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r3, r9)
            int r3 = r3.hashCode()
        L30:
            int r2 = r2 + r3
            goto L105
        L33:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r3, r9)
            int r3 = r3.hashCode()
            goto L30
        L3e:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r3, r9)
            if (r3 == 0) goto L4a
            int r6 = r3.hashCode()
        L4a:
            int r2 = r2 + r6
            goto L105
        L4d:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.play_billing.C4783k2.b(r3, r9)
            byte[] r5 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
        L55:
            long r5 = r3 >>> r7
            long r3 = r3 ^ r5
            int r3 = (int) r3
            int r2 = r2 + r3
            goto L105
        L5c:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r3, r9)
            goto L30
        L63:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.play_billing.C4783k2.b(r3, r9)
            byte[] r5 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            goto L55
        L6c:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r3, r9)
            goto L30
        L73:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r3, r9)
            goto L30
        L7a:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r3, r9)
            goto L30
        L81:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r3, r9)
            int r3 = r3.hashCode()
            goto L30
        L8c:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r3, r9)
            if (r3 == 0) goto L4a
            int r6 = r3.hashCode()
            goto L4a
        L99:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r3, r9)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L30
        La6:
            int r2 = r2 * 53
            com.google.android.gms.internal.play_billing.j2 r5 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            boolean r3 = r5.f(r3, r9)
            byte[] r4 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            if (r3 == 0) goto Lb6
            r3 = 1231(0x4cf, float:1.725E-42)
            goto L30
        Lb6:
            r3 = 1237(0x4d5, float:1.733E-42)
            goto L30
        Lba:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r3, r9)
            goto L30
        Lc2:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.play_billing.C4783k2.b(r3, r9)
            byte[] r5 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            goto L55
        Lcb:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.play_billing.C4783k2.a(r3, r9)
            goto L30
        Ld3:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.play_billing.C4783k2.b(r3, r9)
            byte[] r5 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            goto L55
        Ldd:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.play_billing.C4783k2.b(r3, r9)
            byte[] r5 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            goto L55
        Le7:
            int r2 = r2 * 53
            com.google.android.gms.internal.play_billing.j2 r5 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            float r3 = r5.b(r3, r9)
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L30
        Lf5:
            int r2 = r2 * 53
            com.google.android.gms.internal.play_billing.j2 r5 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            double r3 = r5.a(r3, r9)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            byte[] r5 = com.google.android.gms.internal.play_billing.C4825v1.f54174a
            goto L55
        L105:
            int r1 = r1 + 3
            goto L3
        L109:
            int r1 = r8.f54000i
        L10b:
            int[] r3 = r8.f53998g
            int r5 = r3.length
            if (r1 >= r5) goto L12d
            r3 = r3[r1]
            boolean r5 = r8.s(r0, r3, r9)
            if (r5 != 0) goto L12a
            int r2 = r2 * 53
            int r3 = r8.A(r3)
            r3 = r3 & r4
            long r5 = (long) r3
            java.lang.Object r3 = com.google.android.gms.internal.play_billing.C4783k2.d(r5, r9)
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            r2 = r3
        L12a:
            int r1 = r1 + 1
            goto L10b
        L12d:
            int r2 = r2 * 53
            com.google.android.gms.internal.play_billing.f2 r0 = r9.zzc
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            boolean r8 = r8.f53997f
            if (r8 == 0) goto L148
            int r0 = r0 * 53
            com.google.android.gms.internal.play_billing.m1 r9 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r9
            com.google.android.gms.internal.play_billing.h1 r8 = r9.zzb
            com.google.android.gms.internal.play_billing.V1 r8 = r8.f54110a
            int r8 = r8.hashCode()
            int r8 = r8 + r0
            return r8
        L148:
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.T1
    public final void i(java.lang.Object r8, byte[] r9, int r10, int r11, com.google.android.gms.internal.play_billing.N0 r12) throws java.io.IOException {
            r7 = this;
            r5 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r12
            r0.u(r1, r2, r3, r4, r5, r6)
            return
    }

    public final void j(java.lang.Object r6, int r7, java.lang.Object r8) {
            r5 = this;
            boolean r0 = r5.p(r7, r8)
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r5.A(r7)
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r1
            sun.misc.Unsafe r1 = com.google.android.gms.internal.play_billing.O1.f53991k
            long r2 = (long) r0
            java.lang.Object r0 = r1.getObject(r8, r2)
            if (r0 == 0) goto L53
            com.google.android.gms.internal.play_billing.T1 r8 = r5.D(r7)
            boolean r4 = r5.p(r7, r6)
            if (r4 != 0) goto L3a
            boolean r4 = r(r0)
            if (r4 != 0) goto L2c
            r1.putObject(r6, r2, r0)
            goto L36
        L2c:
            com.google.android.gms.internal.play_billing.p1 r4 = r8.d()
            r8.b(r4, r0)
            r1.putObject(r6, r2, r4)
        L36:
            r5.l(r7, r6)
            return
        L3a:
            java.lang.Object r5 = r1.getObject(r6, r2)
            boolean r7 = r(r5)
            if (r7 != 0) goto L4f
            com.google.android.gms.internal.play_billing.p1 r7 = r8.d()
            r8.b(r7, r5)
            r1.putObject(r6, r2, r7)
            r5 = r7
        L4f:
            r8.b(r5, r0)
            return
        L53:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            int[] r5 = r5.f53992a
            r5 = r5[r7]
            java.lang.String r7 = r8.toString()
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

    public final void k(java.lang.Object r8, int r9, java.lang.Object r10) {
            r7 = this;
            int[] r0 = r7.f53992a
            r1 = r0[r9]
            boolean r2 = r7.s(r1, r9, r10)
            if (r2 != 0) goto Lb
            return
        Lb:
            int r2 = r7.A(r9)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r3
            sun.misc.Unsafe r4 = com.google.android.gms.internal.play_billing.O1.f53991k
            long r5 = (long) r2
            java.lang.Object r2 = r4.getObject(r10, r5)
            if (r2 == 0) goto L5d
            com.google.android.gms.internal.play_billing.T1 r10 = r7.D(r9)
            boolean r7 = r7.s(r1, r9, r8)
            if (r7 != 0) goto L44
            boolean r7 = r(r2)
            if (r7 != 0) goto L30
            r4.putObject(r8, r5, r2)
            goto L3a
        L30:
            com.google.android.gms.internal.play_billing.p1 r7 = r10.d()
            r10.b(r7, r2)
            r4.putObject(r8, r5, r7)
        L3a:
            int r9 = r9 + 2
            r7 = r0[r9]
            r7 = r7 & r3
            long r9 = (long) r7
            com.google.android.gms.internal.play_billing.C4783k2.h(r1, r9, r8)
            return
        L44:
            java.lang.Object r7 = r4.getObject(r8, r5)
            boolean r9 = r(r7)
            if (r9 != 0) goto L59
            com.google.android.gms.internal.play_billing.p1 r9 = r10.d()
            r10.b(r9, r7)
            r4.putObject(r8, r5, r9)
            r7 = r9
        L59:
            r10.b(r7, r2)
            return
        L5d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r8 = r0[r9]
            java.lang.String r9 = r10.toString()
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

    public final void l(int r5, java.lang.Object r6) {
            r4 = this;
            int r5 = r5 + 2
            int[] r4 = r4.f53992a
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
            int r5 = com.google.android.gms.internal.play_billing.C4783k2.a(r0, r6)
            r2 = 1
            int r4 = r2 << r4
            r4 = r4 | r5
            com.google.android.gms.internal.play_billing.C4783k2.h(r4, r0, r6)
            return
    }

    public final void m(java.lang.Object r4, int r5, java.lang.Object r6) {
            r3 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.play_billing.O1.f53991k
            int r1 = r3.A(r5)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r1 = (long) r1
            r0.putObject(r4, r1, r6)
            r3.l(r5, r4)
            return
    }

    public final void n(int r6, int r7, java.lang.Object r8, java.lang.Object r9) {
            r5 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.play_billing.O1.f53991k
            int r1 = r5.A(r7)
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r1 = r1 & r2
            long r3 = (long) r1
            r0.putObject(r8, r3, r9)
            int r7 = r7 + 2
            int[] r5 = r5.f53992a
            r5 = r5[r7]
            r5 = r5 & r2
            long r0 = (long) r5
            com.google.android.gms.internal.play_billing.C4783k2.h(r6, r0, r8)
            return
    }

    public final boolean o(com.google.android.gms.internal.play_billing.AbstractC4802p1 r1, com.google.android.gms.internal.play_billing.AbstractC4802p1 r2, int r3) {
            r0 = this;
            boolean r1 = r0.p(r3, r1)
            boolean r0 = r0.p(r3, r2)
            if (r1 != r0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public final boolean p(int r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r7 + 2
            int[] r1 = r6.f53992a
            r0 = r1[r0]
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0 & r1
            long r2 = (long) r2
            r4 = 1048575(0xfffff, double:5.18065E-318)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto Led
            int r6 = r6.A(r7)
            r7 = r6 & r1
            int r6 = z(r6)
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
            java.lang.Object r6 = com.google.android.gms.internal.play_billing.C4783k2.d(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L32:
            long r6 = com.google.android.gms.internal.play_billing.C4783k2.b(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        L3c:
            int r6 = com.google.android.gms.internal.play_billing.C4783k2.a(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L44:
            long r6 = com.google.android.gms.internal.play_billing.C4783k2.b(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        L4e:
            int r6 = com.google.android.gms.internal.play_billing.C4783k2.a(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L56:
            int r6 = com.google.android.gms.internal.play_billing.C4783k2.a(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L5e:
            int r6 = com.google.android.gms.internal.play_billing.C4783k2.a(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L66:
            com.google.android.gms.internal.play_billing.T0 r6 = com.google.android.gms.internal.play_billing.U0.f54039b
            java.lang.Object r7 = com.google.android.gms.internal.play_billing.C4783k2.d(r0, r8)
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto Lf9
            goto Lf8
        L74:
            java.lang.Object r6 = com.google.android.gms.internal.play_billing.C4783k2.d(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        L7c:
            java.lang.Object r6 = com.google.android.gms.internal.play_billing.C4783k2.d(r0, r8)
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto L8e
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto Lf9
            goto Lf8
        L8e:
            boolean r7 = r6 instanceof com.google.android.gms.internal.play_billing.U0
            if (r7 == 0) goto L9b
            com.google.android.gms.internal.play_billing.T0 r7 = com.google.android.gms.internal.play_billing.U0.f54039b
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto Lf9
            goto Lf8
        L9b:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
        La1:
            com.google.android.gms.internal.play_billing.j2 r6 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            boolean r6 = r6.f(r0, r8)
            return r6
        La8:
            int r6 = com.google.android.gms.internal.play_billing.C4783k2.a(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        Laf:
            long r6 = com.google.android.gms.internal.play_billing.C4783k2.b(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        Lb8:
            int r6 = com.google.android.gms.internal.play_billing.C4783k2.a(r0, r8)
            if (r6 == 0) goto Lf9
            goto Lf8
        Lbf:
            long r6 = com.google.android.gms.internal.play_billing.C4783k2.b(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        Lc8:
            long r6 = com.google.android.gms.internal.play_billing.C4783k2.b(r0, r8)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        Ld1:
            com.google.android.gms.internal.play_billing.j2 r6 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            float r6 = r6.b(r0, r8)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            if (r6 == 0) goto Lf9
            goto Lf8
        Lde:
            com.google.android.gms.internal.play_billing.j2 r6 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            double r6 = r6.a(r0, r8)
            long r6 = java.lang.Double.doubleToRawLongBits(r6)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto Lf9
            goto Lf8
        Led:
            int r6 = r0 >>> 20
            int r6 = r5 << r6
            int r7 = com.google.android.gms.internal.play_billing.C4783k2.a(r2, r8)
            r6 = r6 & r7
            if (r6 == 0) goto Lf9
        Lf8:
            return r5
        Lf9:
            r6 = 0
            return r6
    }

    public final boolean q(java.lang.Object r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            if (r4 != r0) goto La
            boolean r1 = r1.p(r3, r2)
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

    public final boolean s(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            int r4 = r4 + 2
            int[] r2 = r2.f53992a
            r2 = r2[r4]
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r2 & r4
            long r0 = (long) r2
            int r2 = com.google.android.gms.internal.play_billing.C4783k2.a(r0, r5)
            if (r2 != r3) goto L13
            r2 = 1
            return r2
        L13:
            r2 = 0
            return r2
    }

    public final int u(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, com.google.android.gms.internal.play_billing.N0 r43) throws java.io.IOException {
            r37 = this;
            r0 = r37
            r2 = r38
            r3 = r39
            r5 = r41
            r6 = r43
            boolean r1 = r(r2)
            if (r1 == 0) goto L1204
            sun.misc.Unsafe r1 = com.google.android.gms.internal.play_billing.O1.f53991k
            r7 = r40
            r8 = -1
            r9 = 0
            r11 = 0
            r12 = 1048575(0xfffff, float:1.469367E-39)
            r16 = 1
            r17 = 2
            r18 = 0
        L20:
            r19 = 3
        L22:
            int[] r13 = r0.f53992a
            r20 = 1048575(0xfffff, float:1.469367E-39)
            java.lang.Object[] r4 = r0.f53993b
            com.google.android.gms.internal.play_billing.f2 r15 = com.google.android.gms.internal.play_billing.C4763f2.f54101f
            java.lang.String r14 = "Failed to parse the message."
            r23 = 0
            if (r7 >= r5) goto L10d9
            r40 = r4
            int r4 = r7 + 1
            r7 = r3[r7]
            if (r7 >= 0) goto L3f
            int r4 = com.google.android.gms.internal.play_billing.O0.h(r7, r3, r4, r6)
            int r7 = r6.f53980a
        L3f:
            r18 = r7
            int r7 = r18 >>> 3
            int r3 = r0.f53995d
            r24 = r4
            int r4 = r0.f53994c
            if (r7 <= r8) goto L5b
            int r9 = r9 / 3
            if (r7 < r4) goto L56
            if (r7 > r3) goto L56
            int r3 = r0.y(r7, r9)
            goto L57
        L56:
            r3 = -1
        L57:
            r4 = r3
            r3 = 0
        L59:
            r8 = -1
            goto L68
        L5b:
            if (r7 < r4) goto L65
            if (r7 > r3) goto L65
            r3 = 0
            int r4 = r0.y(r7, r3)
            goto L59
        L65:
            r3 = 0
            r4 = -1
            goto L59
        L68:
            if (r4 != r8) goto L87
            r25 = r40
            r10 = r42
            r0 = r2
            r9 = r3
            r22 = r9
            r5 = r6
            r21 = r8
            r32 = r13
            r31 = r15
            r33 = r20
            r3 = r24
            r15 = r1
            r13 = r7
            r20 = r14
            r7 = r18
            r1 = r39
            goto L1075
        L87:
            r9 = r18 & 7
            int r21 = r4 + 1
            r3 = r13[r21]
            int r8 = z(r3)
            r5 = r3 & r20
            long r5 = (long) r5
            r25 = r5
            r5 = 17
            r27 = 536870912(0x20000000, float:1.0842022E-19)
            r28 = 0
            java.lang.String r6 = ""
            r30 = r7
            java.lang.String r7 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            if (r8 > r5) goto L499
            int r5 = r4 + 2
            r5 = r13[r5]
            int r31 = r5 >>> 20
            int r31 = r16 << r31
            r5 = r5 & r20
            r32 = r13
            r13 = r20
            r20 = r14
            if (r5 == r12) goto Lc9
            if (r12 == r13) goto Lbf
            long r13 = (long) r12
            r1.putInt(r2, r13, r11)
            r13 = 1048575(0xfffff, float:1.469367E-39)
        Lbf:
            if (r5 != r13) goto Lc3
            r11 = 0
            goto Lc8
        Lc3:
            long r11 = (long) r5
            int r11 = r1.getInt(r2, r11)
        Lc8:
            r12 = r5
        Lc9:
            switch(r8) {
                case 0: goto L43e;
                case 1: goto L3fd;
                case 2: goto L3cc;
                case 3: goto L3cc;
                case 4: goto L39a;
                case 5: goto L353;
                case 6: goto L329;
                case 7: goto L2f5;
                case 8: goto L28b;
                case 9: goto L232;
                case 10: goto L200;
                case 11: goto L39a;
                case 12: goto L1ae;
                case 13: goto L329;
                case 14: goto L353;
                case 15: goto L16a;
                case 16: goto L120;
                default: goto Lcc;
            }
        Lcc:
            r5 = r19
            if (r9 != r5) goto L106
            r11 = r11 | r31
            java.lang.Object r3 = r0.E(r4, r2)
            int r6 = r30 << 3
            r8 = r6 | 4
            r5 = r4
            com.google.android.gms.internal.play_billing.T1 r4 = r0.D(r5)
            r7 = r41
            r9 = r43
            r15 = r5
            r33 = r13
            r14 = r18
            r6 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r5 = r39
            int r4 = com.google.android.gms.internal.play_billing.O0.k(r3, r4, r5, r6, r7, r8, r9)
            r7 = r5
            r8 = r9
            r0.m(r2, r15, r3)
            r5 = r41
            r3 = r7
            r6 = r8
            r8 = r13
            r9 = r15
            r19 = 3
        L103:
            r7 = r4
            goto L22
        L106:
            r33 = r13
            r13 = r30
            r21 = -1
            r22 = 0
            r8 = r11
            r11 = r1
            r1 = r2
            r2 = r24
            r24 = r8
            r10 = r39
            r8 = r43
            r14 = r4
            r25 = r18
            r18 = r12
            goto L485
        L120:
            r7 = r39
            r8 = r43
            r5 = r4
            r33 = r13
            r14 = r18
            r4 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            if (r9 != 0) goto L159
            r11 = r11 | r31
            int r9 = com.google.android.gms.internal.play_billing.O0.j(r7, r4, r8)
            long r3 = r8.f53981b
            long r3 = com.google.android.gms.internal.play_billing.V0.b(r3)
            r15 = r5
            r5 = r3
            r3 = r25
            r1.putLong(r2, r3, r5)
            r36 = r2
            r2 = r1
            r1 = r36
            r3 = r2
            r2 = r1
            r1 = r3
            r5 = r41
            r3 = r7
            r6 = r8
            r7 = r9
            r8 = r13
            r18 = r14
            r9 = r15
            goto L20
        L159:
            r36 = r2
            r2 = r1
            r1 = r36
            r10 = r7
            r24 = r11
            r18 = r12
            r25 = r14
            r11 = r2
            r2 = r4
        L167:
            r14 = r5
            goto L485
        L16a:
            r5 = r2
            r2 = r1
            r1 = r5
            r7 = r39
            r8 = r43
            r5 = r4
            r33 = r13
            r14 = r18
            r4 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r24 = r11
            r18 = r12
            r11 = r25
            if (r9 != 0) goto L1a8
            r3 = r24 | r31
            int r4 = com.google.android.gms.internal.play_billing.O0.g(r7, r4, r8)
            int r6 = r8.f53980a
            int r6 = com.google.android.gms.internal.play_billing.V0.a(r6)
            r2.putInt(r1, r11, r6)
        L195:
            r6 = r2
            r2 = r1
            r1 = r6
            r11 = r3
            r9 = r5
        L19a:
            r3 = r7
            r6 = r8
            r8 = r13
            r12 = r18
        L19f:
            r19 = 3
            r5 = r41
            r7 = r4
            r18 = r14
            goto L22
        L1a8:
            r11 = r2
            r2 = r4
            r10 = r7
            r25 = r14
            goto L167
        L1ae:
            r5 = r2
            r2 = r1
            r1 = r5
            r7 = r39
            r8 = r43
            r5 = r4
            r33 = r13
            r14 = r18
            r4 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r24 = r11
            r18 = r12
            r11 = r25
            if (r9 != 0) goto L1a8
            int r4 = com.google.android.gms.internal.play_billing.O0.g(r7, r4, r8)
            int r6 = r8.f53980a
            com.google.android.gms.internal.play_billing.s1 r9 = r0.C(r5)
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r15
            if (r3 == 0) goto L1fa
            if (r9 == 0) goto L1fa
            boolean r3 = r9.l(r6)
            if (r3 == 0) goto L1e2
            goto L1fa
        L1e2:
            com.google.android.gms.internal.play_billing.f2 r3 = v(r1)
            long r11 = (long) r6
            java.lang.Long r6 = java.lang.Long.valueOf(r11)
            r3.c(r14, r6)
            r3 = r2
            r2 = r1
            r1 = r3
            r9 = r5
            r3 = r7
            r6 = r8
            r8 = r13
            r12 = r18
            r11 = r24
            goto L19f
        L1fa:
            r3 = r24 | r31
            r2.putInt(r1, r11, r6)
            goto L195
        L200:
            r3 = r2
            r2 = r1
            r1 = r3
            r7 = r39
            r8 = r43
            r5 = r4
            r33 = r13
            r3 = r17
            r14 = r18
            r4 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r24 = r11
            r18 = r12
            r11 = r25
            if (r9 != r3) goto L1a8
            r6 = r24 | r31
            int r4 = com.google.android.gms.internal.play_billing.O0.a(r7, r4, r8)
            java.lang.Object r9 = r8.f53982c
            r2.putObject(r1, r11, r9)
            r9 = r2
            r2 = r1
            r1 = r9
            r17 = r3
            r9 = r5
            r11 = r6
            goto L19a
        L232:
            r3 = r2
            r2 = r1
            r1 = r3
            r7 = r39
            r8 = r43
            r5 = r4
            r33 = r13
            r3 = r17
            r14 = r18
            r4 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r24 = r11
            r18 = r12
            if (r9 != r3) goto L27e
            r11 = r24 | r31
            r6 = r1
            java.lang.Object r1 = r0.E(r5, r6)
            r9 = r2
            com.google.android.gms.internal.play_billing.T1 r2 = r0.D(r5)
            r17 = r8
            r8 = r6
            r6 = r17
            r17 = r3
            r3 = r7
            r7 = r5
            r5 = r41
            int r2 = com.google.android.gms.internal.play_billing.O0.l(r1, r2, r3, r4, r5, r6)
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
            r0.m(r8, r7, r3)
            r3 = r1
            r1 = r9
            r12 = r18
            r19 = 3
            r9 = r7
            r18 = r14
            r7 = r2
            r2 = r8
            r8 = r13
            goto L22
        L27e:
            r9 = r2
            r2 = r4
            r4 = r8
            r8 = r1
            r1 = r7
            r10 = r1
            r1 = r8
            r11 = r9
            r25 = r14
            r8 = r4
            goto L167
        L28b:
            r5 = r1
            r8 = r2
            r14 = r4
            r33 = r13
            r10 = r17
            r2 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r1 = r39
            r4 = r43
            r24 = r11
            r36 = r18
            r18 = r12
            r11 = r25
            r25 = r36
            if (r9 != r10) goto L2ef
            r3 = r3 & r27
            if (r3 == 0) goto L2b6
            r3 = r24 | r31
            int r2 = com.google.android.gms.internal.play_billing.O0.e(r1, r2, r4)
        L2b4:
            r7 = r2
            goto L2d1
        L2b6:
            int r2 = com.google.android.gms.internal.play_billing.O0.g(r1, r2, r4)
            int r3 = r4.f53980a
            if (r3 < 0) goto L2e9
            r7 = r24 | r31
            if (r3 != 0) goto L2c6
            r4.f53982c = r6
        L2c4:
            r3 = r7
            goto L2b4
        L2c6:
            java.lang.String r6 = new java.lang.String
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.UTF_8
            r6.<init>(r1, r2, r3, r9)
            r4.f53982c = r6
            int r2 = r2 + r3
            goto L2c4
        L2d1:
            java.lang.Object r2 = r4.f53982c
            r5.putObject(r8, r11, r2)
        L2d6:
            r11 = r3
            r6 = r4
            r2 = r8
            r8 = r13
            r9 = r14
            r12 = r18
            r18 = r25
            r17 = 2
            r19 = 3
            r3 = r1
            r1 = r5
        L2e5:
            r5 = r41
            goto L22
        L2e9:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L2ef:
            r10 = r1
            r11 = r5
            r1 = r8
            r8 = r4
            goto L485
        L2f5:
            r5 = r1
            r8 = r2
            r14 = r4
            r33 = r13
            r2 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r1 = r39
            r4 = r43
            r24 = r11
            r36 = r18
            r18 = r12
            r11 = r25
            r25 = r36
            if (r9 != 0) goto L2ef
            r3 = r24 | r31
            int r7 = com.google.android.gms.internal.play_billing.O0.j(r1, r2, r4)
            long r9 = r4.f53981b
            int r2 = (r9 > r28 ? 1 : (r9 == r28 ? 0 : -1))
            if (r2 == 0) goto L321
            r2 = r16
            goto L323
        L321:
            r2 = r22
        L323:
            com.google.android.gms.internal.play_billing.j2 r6 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            r6.c(r2, r11, r8)
            goto L2d6
        L329:
            r5 = r1
            r8 = r2
            r14 = r4
            r33 = r13
            r2 = r24
            r13 = r30
            r3 = 5
            r21 = -1
            r22 = 0
            r1 = r39
            r4 = r43
            r24 = r11
            r36 = r18
            r18 = r12
            r11 = r25
            r25 = r36
            if (r9 != r3) goto L2ef
            int r7 = r2 + 4
            r3 = r24 | r31
            int r2 = com.google.android.gms.internal.play_billing.O0.b(r2, r1)
            r5.putInt(r8, r11, r2)
            goto L2d6
        L353:
            r5 = r1
            r8 = r2
            r14 = r4
            r33 = r13
            r3 = r16
            r2 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r1 = r39
            r4 = r43
            r24 = r11
            r36 = r18
            r18 = r12
            r11 = r25
            r25 = r36
            if (r9 != r3) goto L394
            int r7 = r2 + 8
            r9 = r24 | r31
            r3 = r5
            long r5 = com.google.android.gms.internal.play_billing.O0.n(r2, r1)
            r10 = r1
            r1 = r3
            r2 = r8
            r8 = r4
            r3 = r11
            r1.putLong(r2, r3, r5)
            r5 = r41
            r6 = r8
            r11 = r9
        L387:
            r3 = r10
            r8 = r13
            r9 = r14
            r12 = r18
        L38c:
            r18 = r25
        L38e:
            r16 = 1
            r17 = 2
            goto L20
        L394:
            r10 = r1
            r1 = r8
            r8 = r4
            r11 = r5
            goto L485
        L39a:
            r10 = r39
            r8 = r43
            r3 = r1
            r1 = r2
            r14 = r4
            r33 = r13
            r2 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r24 = r11
            r36 = r18
            r18 = r12
            r11 = r25
            r25 = r36
            if (r9 != 0) goto L3c9
            r4 = r24 | r31
            int r7 = com.google.android.gms.internal.play_billing.O0.g(r10, r2, r8)
            int r2 = r8.f53980a
            r3.putInt(r1, r11, r2)
            r5 = r41
            r2 = r1
            r1 = r3
            r11 = r4
            r6 = r8
            goto L387
        L3c9:
            r11 = r3
            goto L485
        L3cc:
            r10 = r39
            r8 = r43
            r3 = r1
            r1 = r2
            r14 = r4
            r33 = r13
            r2 = r24
            r13 = r30
            r21 = -1
            r22 = 0
            r24 = r11
            r36 = r18
            r18 = r12
            r11 = r25
            r25 = r36
            if (r9 != 0) goto L3c9
            r7 = r24 | r31
            int r9 = com.google.android.gms.internal.play_billing.O0.j(r10, r2, r8)
            long r5 = r8.f53981b
            r2 = r1
            r1 = r3
            r3 = r11
            r1.putLong(r2, r3, r5)
            r5 = r41
            r11 = r7
            r6 = r8
            r7 = r9
            goto L387
        L3fd:
            r3 = r11
            r11 = r1
            r1 = r2
            r2 = r24
            r24 = r3
            r10 = r39
            r8 = r43
            r14 = r4
            r33 = r13
            r3 = r25
            r13 = r30
            r5 = 5
            r21 = -1
            r22 = 0
            r25 = r18
            r18 = r12
            if (r9 != r5) goto L485
            int r7 = r2 + 4
            r5 = r24 | r31
            int r2 = com.google.android.gms.internal.play_billing.O0.b(r2, r10)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            com.google.android.gms.internal.play_billing.j2 r6 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            r6.e(r1, r3, r2)
            r2 = r1
            r6 = r8
            r3 = r10
            r1 = r11
            r8 = r13
            r9 = r14
            r12 = r18
            r18 = r25
            r16 = 1
            r17 = 2
            r19 = 3
            r11 = r5
            goto L2e5
        L43e:
            r3 = r11
            r11 = r1
            r1 = r2
            r2 = r24
            r24 = r3
            r10 = r39
            r8 = r43
            r14 = r4
            r33 = r13
            r5 = r16
            r3 = r25
            r13 = r30
            r21 = -1
            r22 = 0
            r25 = r18
            r18 = r12
            if (r9 != r5) goto L485
            int r7 = r2 + 8
            r9 = r24 | r31
            long r5 = com.google.android.gms.internal.play_billing.O0.n(r2, r10)
            double r5 = java.lang.Double.longBitsToDouble(r5)
            com.google.android.gms.internal.play_billing.j2 r1 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            r2 = r38
            r1.d(r2, r3, r5)
            r1 = r2
            r5 = r41
            r2 = r1
            r6 = r8
            r3 = r10
            r1 = r11
            r8 = r13
            r12 = r18
            r18 = r25
            r16 = 1
            r17 = 2
            r19 = 3
            r11 = r9
            r9 = r14
            goto L22
        L485:
            r0 = r1
            r3 = r2
            r5 = r8
            r1 = r10
            r9 = r14
            r31 = r15
            r12 = r18
            r7 = r25
            r25 = r40
            r10 = r42
            r15 = r11
            r11 = r24
            goto L1075
        L499:
            r32 = r13
            r33 = r20
            r13 = r30
            r21 = -1
            r22 = 0
            r20 = r14
            r14 = r4
            r4 = r1
            r1 = r2
            r2 = r24
            r24 = r11
            r10 = r25
            r25 = r18
            r5 = 27
            r18 = r2
            if (r8 != r5) goto L50f
            r5 = 2
            if (r9 != r5) goto L4f7
            java.lang.Object r3 = r4.getObject(r1, r10)
            com.google.android.gms.internal.play_billing.u1 r3 = (com.google.android.gms.internal.play_billing.InterfaceC4821u1) r3
            boolean r5 = r3.c()
            if (r5 != 0) goto L4d7
            int r5 = r3.size()
            if (r5 != 0) goto L4ce
            r2 = 10
            goto L4d0
        L4ce:
            int r2 = r5 + r5
        L4d0:
            com.google.android.gms.internal.play_billing.u1 r3 = r3.p(r2)
            r4.putObject(r1, r10, r3)
        L4d7:
            r6 = r3
            com.google.android.gms.internal.play_billing.T1 r1 = r0.D(r14)
            r3 = r39
            r5 = r41
            r7 = r43
            r9 = r4
            r4 = r18
            r2 = r25
            int r1 = com.google.android.gms.internal.play_billing.O0.c(r1, r2, r3, r4, r5, r6, r7)
            r2 = r38
            r6 = r43
            r7 = r1
            r1 = r9
            r8 = r13
            r9 = r14
            r11 = r24
            goto L38c
        L4f7:
            r9 = r4
            r7 = r38
            r1 = r39
            r5 = r41
            r4 = r43
            r30 = r12
            r31 = r15
            r0 = r18
            r18 = r25
            r25 = r40
            r15 = r9
        L50b:
            r12 = r20
            goto Ldef
        L50f:
            r5 = r4
            r4 = r18
            r2 = 49
            r26 = r4
            java.lang.String r4 = "Protocol message had invalid UTF-8."
            r30 = r12
            java.lang.String r12 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            if (r8 > r2) goto Lcd4
            long r2 = (long) r3
            java.lang.Object r27 = r5.getObject(r1, r10)
            r34 = r2
            r2 = r27
            com.google.android.gms.internal.play_billing.u1 r2 = (com.google.android.gms.internal.play_billing.InterfaceC4821u1) r2
            boolean r3 = r2.c()
            if (r3 != 0) goto L53b
            int r3 = r2.size()
            int r3 = r3 + r3
            com.google.android.gms.internal.play_billing.u1 r2 = r2.p(r3)
            r5.putObject(r1, r10, r2)
        L53b:
            r10 = r2
            switch(r8) {
                case 18: goto Lbfa;
                case 19: goto Lb49;
                case 20: goto Lae2;
                case 21: goto Lae2;
                case 22: goto Lab6;
                case 23: goto La14;
                case 24: goto L962;
                case 25: goto L8e3;
                case 26: goto L805;
                case 27: goto L7d4;
                case 28: goto L765;
                case 29: goto Lab6;
                case 30: goto L6a0;
                case 31: goto L962;
                case 32: goto La14;
                case 33: goto L633;
                case 34: goto L5aa;
                case 35: goto Lbfa;
                case 36: goto Lb49;
                case 37: goto Lae2;
                case 38: goto Lae2;
                case 39: goto Lab6;
                case 40: goto La14;
                case 41: goto L962;
                case 42: goto L8e3;
                case 43: goto Lab6;
                case 44: goto L6a0;
                case 45: goto L962;
                case 46: goto La14;
                case 47: goto L633;
                case 48: goto L5aa;
                default: goto L53f;
            }
        L53f:
            r2 = 3
            if (r9 != r2) goto L597
            r2 = r25 & (-8)
            r6 = r2 | 4
            com.google.android.gms.internal.play_billing.T1 r2 = r0.D(r14)
            com.google.android.gms.internal.play_billing.p1 r1 = r2.d()
            r3 = r39
            r7 = r43
            r11 = r5
            r8 = r25
            r4 = r26
            r25 = r40
            r5 = r41
            int r9 = com.google.android.gms.internal.play_billing.O0.k(r1, r2, r3, r4, r5, r6, r7)
            r4 = r1
            r1 = r6
            r6 = r7
            r2.a(r4)
            r6.f53982c = r4
            r10.add(r4)
        L56a:
            if (r9 >= r5) goto L58b
            int r4 = com.google.android.gms.internal.play_billing.O0.g(r3, r9, r6)
            int r7 = r6.f53980a
            if (r8 != r7) goto L58b
            r6 = r1
            com.google.android.gms.internal.play_billing.p1 r1 = r2.d()
            r7 = r43
            int r9 = com.google.android.gms.internal.play_billing.O0.k(r1, r2, r3, r4, r5, r6, r7)
            r4 = r1
            r1 = r6
            r6 = r7
            r2.a(r4)
            r6.f53982c = r4
            r10.add(r4)
            goto L56a
        L58b:
            r2 = r3
            r1 = r6
            r7 = r9
            r31 = r15
            r3 = r26
            r15 = r8
            r26 = r11
            goto Lca9
        L597:
            r8 = r25
            r25 = r40
            r2 = r39
            r1 = r43
            r31 = r15
            r3 = r26
            r26 = r5
            r15 = r8
            r5 = r41
            goto Lca8
        L5aa:
            r3 = r39
            r6 = r43
            r11 = r5
            r8 = r25
            r4 = r26
            r1 = 2
            r25 = r40
            r5 = r41
            if (r9 != r1) goto L5fe
            com.google.android.gms.internal.play_billing.G1 r10 = (com.google.android.gms.internal.play_billing.G1) r10
            int r1 = com.google.android.gms.internal.play_billing.O0.g(r3, r4, r6)
            int r2 = r6.f53980a
            if (r2 < 0) goto L5f8
            int r7 = r3.length
            int r7 = r7 - r1
            if (r2 > r7) goto L5f2
            int r2 = r2 + r1
        L5c9:
            if (r1 >= r2) goto L5df
            int r1 = com.google.android.gms.internal.play_billing.O0.j(r3, r1, r6)
            r40 = r1
            long r0 = r6.f53981b
            long r0 = com.google.android.gms.internal.play_billing.V0.b(r0)
            r10.e(r0)
            r0 = r37
            r1 = r40
            goto L5c9
        L5df:
            if (r1 != r2) goto L5ec
            r7 = r1
        L5e2:
            r2 = r3
            r3 = r4
            r1 = r6
            r26 = r11
            r31 = r15
            r15 = r8
            goto Lca9
        L5ec:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L5f2:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L5f8:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L5fe:
            if (r9 != 0) goto L629
            com.google.android.gms.internal.play_billing.G1 r10 = (com.google.android.gms.internal.play_billing.G1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.j(r3, r4, r6)
            long r1 = r6.f53981b
            long r1 = com.google.android.gms.internal.play_billing.V0.b(r1)
            r10.e(r1)
        L60f:
            if (r0 >= r5) goto L627
            int r1 = com.google.android.gms.internal.play_billing.O0.g(r3, r0, r6)
            int r2 = r6.f53980a
            if (r8 != r2) goto L627
            int r0 = com.google.android.gms.internal.play_billing.O0.j(r3, r1, r6)
            long r1 = r6.f53981b
            long r1 = com.google.android.gms.internal.play_billing.V0.b(r1)
            r10.e(r1)
            goto L60f
        L627:
            r7 = r0
            goto L5e2
        L629:
            r2 = r3
            r3 = r4
            r1 = r6
            r26 = r11
            r31 = r15
            r15 = r8
            goto Lca8
        L633:
            r3 = r39
            r6 = r43
            r11 = r5
            r8 = r25
            r4 = r26
            r1 = 2
            r25 = r40
            r5 = r41
            if (r9 != r1) goto L677
            com.google.android.gms.internal.play_billing.q1 r10 = (com.google.android.gms.internal.play_billing.C4806q1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r4, r6)
            int r1 = r6.f53980a
            if (r1 < 0) goto L671
            int r2 = r3.length
            int r2 = r2 - r0
            if (r1 > r2) goto L66b
            int r1 = r1 + r0
        L652:
            if (r0 >= r1) goto L662
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r0, r6)
            int r2 = r6.f53980a
            int r2 = com.google.android.gms.internal.play_billing.V0.a(r2)
            r10.f(r2)
            goto L652
        L662:
            if (r0 != r1) goto L665
            goto L627
        L665:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L66b:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L671:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L677:
            if (r9 != 0) goto L629
            com.google.android.gms.internal.play_billing.q1 r10 = (com.google.android.gms.internal.play_billing.C4806q1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r4, r6)
            int r1 = r6.f53980a
            int r1 = com.google.android.gms.internal.play_billing.V0.a(r1)
            r10.f(r1)
        L688:
            if (r0 >= r5) goto L627
            int r1 = com.google.android.gms.internal.play_billing.O0.g(r3, r0, r6)
            int r2 = r6.f53980a
            if (r8 != r2) goto L627
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r1, r6)
            int r1 = r6.f53980a
            int r1 = com.google.android.gms.internal.play_billing.V0.a(r1)
            r10.f(r1)
            goto L688
        L6a0:
            r3 = r39
            r6 = r43
            r11 = r5
            r8 = r25
            r4 = r26
            r1 = 2
            r25 = r40
            r5 = r41
            if (r9 != r1) goto L6b9
            int r0 = com.google.android.gms.internal.play_billing.O0.d(r3, r4, r10, r6)
            r1 = r8
            r2 = r10
        L6b6:
            r8 = r37
            goto L6cc
        L6b9:
            if (r9 != 0) goto L758
            r2 = r3
            r3 = r4
            r4 = r5
            r1 = r8
            r5 = r10
            int r0 = com.google.android.gms.internal.play_billing.O0.i(r1, r2, r3, r4, r5, r6)
            r36 = r3
            r3 = r2
            r2 = r5
            r5 = r4
            r4 = r36
            goto L6b6
        L6cc:
            com.google.android.gms.internal.play_billing.s1 r7 = r8.C(r14)
            Gj.r r9 = com.google.android.gms.internal.play_billing.U1.f54041a
            if (r7 == 0) goto L74a
            int r9 = r2.size()
            r10 = r22
            r12 = r10
            r18 = r23
        L6dd:
            if (r10 >= r9) goto L73c
            java.lang.Object r26 = r2.get(r10)
            r40 = r0
            r0 = r26
            java.lang.Integer r0 = (java.lang.Integer) r0
            r26 = r11
            int r11 = r0.intValue()
            boolean r27 = r7.l(r11)
            if (r27 == 0) goto L707
            if (r10 == r12) goto L6fa
            r2.set(r12, r0)
        L6fa:
            r16 = 1
            int r12 = r12 + 1
            r27 = r7
            r0 = r18
            r18 = r10
        L704:
            r16 = 1
            goto L731
        L707:
            if (r18 != 0) goto L71f
            r0 = r38
            com.google.android.gms.internal.play_billing.p1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r0
            r27 = r7
            com.google.android.gms.internal.play_billing.f2 r7 = r0.zzc
            if (r7 != r15) goto L719
            com.google.android.gms.internal.play_billing.f2 r7 = com.google.android.gms.internal.play_billing.C4763f2.b()
            r0.zzc = r7
        L719:
            r18 = r7
        L71b:
            r7 = r10
            r0 = r18
            goto L722
        L71f:
            r27 = r7
            goto L71b
        L722:
            long r10 = (long) r11
            r18 = r7
            r19 = 3
            int r7 = r13 << 3
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            r0.c(r7, r10)
            goto L704
        L731:
            int r10 = r18 + 1
            r18 = r0
            r11 = r26
            r7 = r27
            r0 = r40
            goto L6dd
        L73c:
            r40 = r0
            r26 = r11
            if (r12 == r9) goto L74e
            java.util.List r0 = r2.subList(r12, r9)
            r0.clear()
            goto L74e
        L74a:
            r40 = r0
            r26 = r11
        L74e:
            r7 = r40
        L750:
            r2 = r3
            r3 = r4
            r31 = r15
            r15 = r1
            r1 = r6
            goto Lca9
        L758:
            r1 = r8
            r26 = r11
            r8 = r37
        L75d:
            r2 = r3
            r3 = r4
            r31 = r15
            r15 = r1
            r1 = r6
            goto Lca8
        L765:
            r3 = r39
            r6 = r43
            r8 = r0
            r2 = r10
            r1 = r25
            r4 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto L75d
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r4, r6)
            int r9 = r6.f53980a
            if (r9 < 0) goto L7ce
            int r10 = r3.length
            int r10 = r10 - r0
            if (r9 > r10) goto L7c8
            if (r9 != 0) goto L78c
            com.google.android.gms.internal.play_billing.T0 r9 = com.google.android.gms.internal.play_billing.U0.f54039b
            r2.add(r9)
            goto L794
        L78c:
            com.google.android.gms.internal.play_billing.T0 r10 = com.google.android.gms.internal.play_billing.U0.u(r3, r0, r9)
            r2.add(r10)
        L793:
            int r0 = r0 + r9
        L794:
            if (r0 >= r5) goto L7c6
            int r9 = com.google.android.gms.internal.play_billing.O0.g(r3, r0, r6)
            int r10 = r6.f53980a
            if (r1 != r10) goto L7c6
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r9, r6)
            int r9 = r6.f53980a
            if (r9 < 0) goto L7c0
            int r10 = r3.length
            int r10 = r10 - r0
            if (r9 > r10) goto L7ba
            if (r9 != 0) goto L7b2
            com.google.android.gms.internal.play_billing.T0 r9 = com.google.android.gms.internal.play_billing.U0.f54039b
            r2.add(r9)
            goto L794
        L7b2:
            com.google.android.gms.internal.play_billing.T0 r10 = com.google.android.gms.internal.play_billing.U0.u(r3, r0, r9)
            r2.add(r10)
            goto L793
        L7ba:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L7c0:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L7c6:
            r7 = r0
            goto L750
        L7c8:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L7ce:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L7d4:
            r3 = r39
            r6 = r43
            r8 = r0
            r2 = r10
            r1 = r25
            r4 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto L7fc
            r6 = r2
            r2 = r1
            com.google.android.gms.internal.play_billing.T1 r1 = r8.D(r14)
            r7 = r43
            int r0 = com.google.android.gms.internal.play_billing.O0.c(r1, r2, r3, r4, r5, r6, r7)
            r1 = r7
            r31 = r15
            r7 = r0
            r15 = r2
            r2 = r3
            r3 = r4
            goto Lca9
        L7fc:
            r2 = r1
            r1 = r6
            r31 = r15
            r15 = r2
            r2 = r3
            r3 = r4
            goto Lca8
        L805:
            r3 = r39
            r1 = r43
            r8 = r0
            r0 = r10
            r2 = r25
            r11 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto L8dc
            r9 = 536870912(0x20000000, double:2.65249474E-315)
            long r9 = r34 & r9
            int r9 = (r9 > r28 ? 1 : (r9 == r28 ? 0 : -1))
            if (r9 != 0) goto L871
            int r4 = com.google.android.gms.internal.play_billing.O0.g(r3, r11, r1)
            int r9 = r1.f53980a
            if (r9 < 0) goto L86b
            if (r9 != 0) goto L82f
            r0.add(r6)
            goto L83a
        L82f:
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r12 = java.nio.charset.StandardCharsets.UTF_8
            r10.<init>(r3, r4, r9, r12)
            r0.add(r10)
        L839:
            int r4 = r4 + r9
        L83a:
            if (r4 >= r5) goto L863
            int r9 = com.google.android.gms.internal.play_billing.O0.g(r3, r4, r1)
            int r10 = r1.f53980a
            if (r2 != r10) goto L863
            int r4 = com.google.android.gms.internal.play_billing.O0.g(r3, r9, r1)
            int r9 = r1.f53980a
            if (r9 < 0) goto L85d
            if (r9 != 0) goto L852
            r0.add(r6)
            goto L83a
        L852:
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r12 = java.nio.charset.StandardCharsets.UTF_8
            r10.<init>(r3, r4, r9, r12)
            r0.add(r10)
            goto L839
        L85d:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L863:
            r7 = r4
        L864:
            r31 = r15
        L866:
            r15 = r2
            r2 = r3
        L868:
            r3 = r11
            goto Lca9
        L86b:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L871:
            int r9 = com.google.android.gms.internal.play_billing.O0.g(r3, r11, r1)
            int r10 = r1.f53980a
            if (r10 < 0) goto L8d6
            if (r10 != 0) goto L87f
            r0.add(r6)
            goto L895
        L87f:
            int r12 = r9 + r10
            boolean r18 = com.google.android.gms.internal.play_billing.C4799o2.b(r3, r9, r12)
            if (r18 == 0) goto L8d0
            java.lang.String r8 = new java.lang.String
            r40 = r12
            java.nio.charset.Charset r12 = java.nio.charset.StandardCharsets.UTF_8
            r8.<init>(r3, r9, r10, r12)
            r0.add(r8)
        L893:
            r9 = r40
        L895:
            if (r9 >= r5) goto L8ce
            int r8 = com.google.android.gms.internal.play_billing.O0.g(r3, r9, r1)
            int r10 = r1.f53980a
            if (r2 != r10) goto L8ce
            int r9 = com.google.android.gms.internal.play_billing.O0.g(r3, r8, r1)
            int r8 = r1.f53980a
            if (r8 < 0) goto L8c8
            if (r8 != 0) goto L8ad
            r0.add(r6)
            goto L895
        L8ad:
            int r10 = r9 + r8
            boolean r12 = com.google.android.gms.internal.play_billing.C4799o2.b(r3, r9, r10)
            if (r12 == 0) goto L8c2
            java.lang.String r12 = new java.lang.String
            r40 = r10
            java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
            r12.<init>(r3, r9, r8, r10)
            r0.add(r12)
            goto L893
        L8c2:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r4)
            throw r0
        L8c8:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L8ce:
            r7 = r9
            goto L864
        L8d0:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r4)
            throw r0
        L8d6:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L8dc:
            r31 = r15
        L8de:
            r15 = r2
            r2 = r3
            r3 = r11
            goto Lca8
        L8e3:
            r3 = r39
            r1 = r43
            r0 = r10
            r2 = r25
            r11 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto L930
            r10 = r0
            com.google.android.gms.internal.play_billing.P0 r10 = (com.google.android.gms.internal.play_billing.P0) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r11, r1)
            int r4 = r1.f53980a
            if (r4 < 0) goto L92a
            int r6 = r3.length
            int r6 = r6 - r0
            if (r4 > r6) goto L924
            int r4 = r4 + r0
        L905:
            if (r0 >= r4) goto L919
            int r0 = com.google.android.gms.internal.play_billing.O0.j(r3, r0, r1)
            long r6 = r1.f53981b
            int r6 = (r6 > r28 ? 1 : (r6 == r28 ? 0 : -1))
            if (r6 == 0) goto L913
            r6 = 1
            goto L915
        L913:
            r6 = r22
        L915:
            r10.d(r6)
            goto L905
        L919:
            if (r0 != r4) goto L91e
        L91b:
            r7 = r0
            goto L864
        L91e:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L924:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L92a:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L930:
            if (r9 != 0) goto L8dc
            r10 = r0
            com.google.android.gms.internal.play_billing.P0 r10 = (com.google.android.gms.internal.play_billing.P0) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.j(r3, r11, r1)
            long r6 = r1.f53981b
            int r4 = (r6 > r28 ? 1 : (r6 == r28 ? 0 : -1))
            if (r4 == 0) goto L941
            r4 = 1
            goto L943
        L941:
            r4 = r22
        L943:
            r10.d(r4)
        L946:
            if (r0 >= r5) goto L91b
            int r4 = com.google.android.gms.internal.play_billing.O0.g(r3, r0, r1)
            int r6 = r1.f53980a
            if (r2 != r6) goto L91b
            int r0 = com.google.android.gms.internal.play_billing.O0.j(r3, r4, r1)
            long r6 = r1.f53981b
            int r4 = (r6 > r28 ? 1 : (r6 == r28 ? 0 : -1))
            if (r4 == 0) goto L95c
            r4 = 1
            goto L95e
        L95c:
            r4 = r22
        L95e:
            r10.d(r4)
            goto L946
        L962:
            r3 = r39
            r1 = r43
            r0 = r10
            r2 = r25
            r11 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto L9ea
            r10 = r0
            com.google.android.gms.internal.play_billing.q1 r10 = (com.google.android.gms.internal.play_billing.C4806q1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r11, r1)
            int r4 = r1.f53980a
            if (r4 < 0) goto L9e4
            int r6 = r3.length
            int r6 = r6 - r0
            if (r4 > r6) goto L9de
            int r6 = r0 + r4
            int r7 = r10.f54161c
            r8 = 2
            int r4 = r4 >> r8
            int r7 = r7 + r4
            int[] r4 = r10.f54160b
            int r4 = r4.length
            if (r7 > r4) goto L994
            r40 = r0
            r31 = r15
            goto L9c5
        L994:
            if (r4 == 0) goto L9b7
        L996:
            if (r4 >= r7) goto L9aa
            r40 = r0
            r31 = r15
            r0 = 3
            r9 = 10
            r15 = 1
            int r4 = J3.C1346k.a(r4, r0, r8, r15, r9)
            r0 = r40
            r15 = r31
            r8 = 2
            goto L996
        L9aa:
            r40 = r0
            r31 = r15
            int[] r0 = r10.f54160b
            int[] r0 = java.util.Arrays.copyOf(r0, r4)
            r10.f54160b = r0
            goto L9c5
        L9b7:
            r40 = r0
            r31 = r15
            r9 = 10
            int r0 = java.lang.Math.max(r7, r9)
            int[] r0 = new int[r0]
            r10.f54160b = r0
        L9c5:
            r0 = r40
        L9c7:
            if (r0 >= r6) goto L9d3
            int r4 = com.google.android.gms.internal.play_billing.O0.b(r0, r3)
            r10.f(r4)
            int r0 = r0 + 4
            goto L9c7
        L9d3:
            if (r0 != r6) goto L9d8
        L9d5:
            r7 = r0
            goto L866
        L9d8:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L9de:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L9e4:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        L9ea:
            r31 = r15
            r4 = 5
            if (r9 != r4) goto L8de
            int r4 = r11 + 4
            r10 = r0
            com.google.android.gms.internal.play_billing.q1 r10 = (com.google.android.gms.internal.play_billing.C4806q1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.b(r11, r3)
            r10.f(r0)
        L9fb:
            if (r4 >= r5) goto La0f
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r4, r1)
            int r6 = r1.f53980a
            if (r2 != r6) goto La0f
            int r4 = com.google.android.gms.internal.play_billing.O0.b(r0, r3)
            r10.f(r4)
            int r4 = r0 + 4
            goto L9fb
        La0f:
            r15 = r2
            r2 = r3
            r7 = r4
            goto L868
        La14:
            r3 = r39
            r1 = r43
            r0 = r10
            r31 = r15
            r2 = r25
            r11 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto La93
            r10 = r0
            com.google.android.gms.internal.play_billing.G1 r10 = (com.google.android.gms.internal.play_billing.G1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r11, r1)
            int r4 = r1.f53980a
            if (r4 < 0) goto La8d
            int r6 = r3.length
            int r6 = r6 - r0
            if (r4 > r6) goto La87
            int r6 = r0 + r4
            int r7 = r10.f53956c
            r8 = 3
            int r4 = r4 >> r8
            int r7 = r7 + r4
            long[] r4 = r10.f53955b
            int r4 = r4.length
            if (r7 > r4) goto La46
            r40 = r0
            goto La6f
        La46:
            if (r4 == 0) goto La63
        La48:
            if (r4 >= r7) goto La58
            r40 = r0
            r0 = 2
            r9 = 10
            r15 = 1
            int r4 = J3.C1346k.a(r4, r8, r0, r15, r9)
            r0 = r40
            r8 = 3
            goto La48
        La58:
            r40 = r0
            long[] r0 = r10.f53955b
            long[] r0 = java.util.Arrays.copyOf(r0, r4)
            r10.f53955b = r0
            goto La6f
        La63:
            r40 = r0
            r9 = 10
            int r0 = java.lang.Math.max(r7, r9)
            long[] r0 = new long[r0]
            r10.f53955b = r0
        La6f:
            r0 = r40
        La71:
            if (r0 >= r6) goto La7d
            long r7 = com.google.android.gms.internal.play_billing.O0.n(r0, r3)
            r10.e(r7)
            int r0 = r0 + 8
            goto La71
        La7d:
            if (r0 != r6) goto La81
            goto L9d5
        La81:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        La87:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        La8d:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        La93:
            r15 = 1
            if (r9 != r15) goto L8de
            int r4 = r11 + 8
            r10 = r0
            com.google.android.gms.internal.play_billing.G1 r10 = (com.google.android.gms.internal.play_billing.G1) r10
            long r6 = com.google.android.gms.internal.play_billing.O0.n(r11, r3)
            r10.e(r6)
        Laa2:
            if (r4 >= r5) goto La0f
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r3, r4, r1)
            int r6 = r1.f53980a
            if (r2 != r6) goto La0f
            long r6 = com.google.android.gms.internal.play_billing.O0.n(r0, r3)
            r10.e(r6)
            int r4 = r0 + 8
            goto Laa2
        Lab6:
            r3 = r39
            r1 = r43
            r0 = r10
            r31 = r15
            r2 = r25
            r11 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto Lad0
            int r0 = com.google.android.gms.internal.play_billing.O0.d(r3, r11, r0, r1)
            goto L9d5
        Lad0:
            if (r9 != 0) goto L8de
            r6 = r1
            r1 = r2
            r2 = r3
            r4 = r5
            r3 = r11
            r5 = r0
            int r0 = com.google.android.gms.internal.play_billing.O0.i(r1, r2, r3, r4, r5, r6)
            r15 = r1
            r5 = r4
            r1 = r6
        Ladf:
            r7 = r0
            goto Lca9
        Lae2:
            r2 = r39
            r1 = r43
            r6 = r10
            r31 = r15
            r15 = r25
            r3 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto Lb27
            r10 = r6
            com.google.android.gms.internal.play_billing.G1 r10 = (com.google.android.gms.internal.play_billing.G1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r2, r3, r1)
            int r4 = r1.f53980a
            if (r4 < 0) goto Lb21
            int r6 = r2.length
            int r6 = r6 - r0
            if (r4 > r6) goto Lb1b
            int r4 = r4 + r0
        Lb06:
            if (r0 >= r4) goto Lb12
            int r0 = com.google.android.gms.internal.play_billing.O0.j(r2, r0, r1)
            long r6 = r1.f53981b
            r10.e(r6)
            goto Lb06
        Lb12:
            if (r0 != r4) goto Lb15
        Lb14:
            goto Ladf
        Lb15:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        Lb1b:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        Lb21:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        Lb27:
            if (r9 != 0) goto Lca8
            r10 = r6
            com.google.android.gms.internal.play_billing.G1 r10 = (com.google.android.gms.internal.play_billing.G1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.j(r2, r3, r1)
            long r6 = r1.f53981b
            r10.e(r6)
        Lb35:
            if (r0 >= r5) goto Ladf
            int r4 = com.google.android.gms.internal.play_billing.O0.g(r2, r0, r1)
            int r6 = r1.f53980a
            if (r15 != r6) goto Ladf
            int r0 = com.google.android.gms.internal.play_billing.O0.j(r2, r4, r1)
            long r6 = r1.f53981b
            r10.e(r6)
            goto Lb35
        Lb49:
            r2 = r39
            r1 = r43
            r6 = r10
            r31 = r15
            r15 = r25
            r3 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto Lbcc
            r10 = r6
            com.google.android.gms.internal.play_billing.j1 r10 = (com.google.android.gms.internal.play_billing.C4778j1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r2, r3, r1)
            int r4 = r1.f53980a
            if (r4 < 0) goto Lbc6
            int r6 = r2.length
            int r6 = r6 - r0
            if (r4 > r6) goto Lbc0
            int r6 = r0 + r4
            int r7 = r10.f54117c
            r8 = 2
            int r4 = r4 >> r8
            int r7 = r7 + r4
            float[] r4 = r10.f54116b
            int r4 = r4.length
            if (r7 > r4) goto Lb7b
            r40 = r0
            goto Lba4
        Lb7b:
            if (r4 == 0) goto Lb98
        Lb7d:
            if (r4 >= r7) goto Lb8d
            r40 = r0
            r0 = 1
            r9 = 10
            r11 = 3
            int r4 = J3.C1346k.a(r4, r11, r8, r0, r9)
            r0 = r40
            r8 = 2
            goto Lb7d
        Lb8d:
            r40 = r0
            float[] r0 = r10.f54116b
            float[] r0 = java.util.Arrays.copyOf(r0, r4)
            r10.f54116b = r0
            goto Lba4
        Lb98:
            r40 = r0
            r9 = 10
            int r0 = java.lang.Math.max(r7, r9)
            float[] r0 = new float[r0]
            r10.f54116b = r0
        Lba4:
            r0 = r40
        Lba6:
            if (r0 >= r6) goto Lbb6
            int r4 = com.google.android.gms.internal.play_billing.O0.b(r0, r2)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r10.d(r4)
            int r0 = r0 + 4
            goto Lba6
        Lbb6:
            if (r0 != r6) goto Lbba
            goto Lb14
        Lbba:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        Lbc0:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        Lbc6:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        Lbcc:
            r4 = 5
            if (r9 != r4) goto Lca8
            int r4 = r3 + 4
            r10 = r6
            com.google.android.gms.internal.play_billing.j1 r10 = (com.google.android.gms.internal.play_billing.C4778j1) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.b(r3, r2)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r10.d(r0)
        Lbdf:
            if (r4 >= r5) goto Lbf7
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r2, r4, r1)
            int r6 = r1.f53980a
            if (r15 != r6) goto Lbf7
            int r4 = com.google.android.gms.internal.play_billing.O0.b(r0, r2)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r10.d(r4)
            int r4 = r0 + 4
            goto Lbdf
        Lbf7:
            r7 = r4
            goto Lca9
        Lbfa:
            r2 = r39
            r1 = r43
            r6 = r10
            r31 = r15
            r15 = r25
            r3 = r26
            r10 = 2
            r25 = r40
            r26 = r5
            r5 = r41
            if (r9 != r10) goto Lc7d
            r10 = r6
            com.google.android.gms.internal.play_billing.Z0 r10 = (com.google.android.gms.internal.play_billing.Z0) r10
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r2, r3, r1)
            int r4 = r1.f53980a
            if (r4 < 0) goto Lc77
            int r6 = r2.length
            int r6 = r6 - r0
            if (r4 > r6) goto Lc71
            int r6 = r0 + r4
            int r7 = r10.f54063c
            r11 = 3
            int r4 = r4 >> r11
            int r7 = r7 + r4
            double[] r4 = r10.f54062b
            int r4 = r4.length
            if (r7 > r4) goto Lc2c
            r40 = r0
            goto Lc55
        Lc2c:
            if (r4 == 0) goto Lc49
        Lc2e:
            if (r4 >= r7) goto Lc3e
            r40 = r0
            r0 = 2
            r8 = 1
            r9 = 10
            int r4 = J3.C1346k.a(r4, r11, r0, r8, r9)
            r0 = r40
            r11 = 3
            goto Lc2e
        Lc3e:
            r40 = r0
            double[] r0 = r10.f54062b
            double[] r0 = java.util.Arrays.copyOf(r0, r4)
            r10.f54062b = r0
            goto Lc55
        Lc49:
            r40 = r0
            r9 = 10
            int r0 = java.lang.Math.max(r7, r9)
            double[] r0 = new double[r0]
            r10.f54062b = r0
        Lc55:
            r0 = r40
        Lc57:
            if (r0 >= r6) goto Lc67
            long r7 = com.google.android.gms.internal.play_billing.O0.n(r0, r2)
            double r7 = java.lang.Double.longBitsToDouble(r7)
            r10.d(r7)
            int r0 = r0 + 8
            goto Lc57
        Lc67:
            if (r0 != r6) goto Lc6b
            goto Lb14
        Lc6b:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        Lc71:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        Lc77:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r7)
            throw r0
        Lc7d:
            r0 = 1
            if (r9 != r0) goto Lca8
            int r4 = r3 + 8
            r10 = r6
            com.google.android.gms.internal.play_billing.Z0 r10 = (com.google.android.gms.internal.play_billing.Z0) r10
            long r6 = com.google.android.gms.internal.play_billing.O0.n(r3, r2)
            double r6 = java.lang.Double.longBitsToDouble(r6)
            r10.d(r6)
        Lc90:
            if (r4 >= r5) goto Lbf7
            int r0 = com.google.android.gms.internal.play_billing.O0.g(r2, r4, r1)
            int r6 = r1.f53980a
            if (r15 != r6) goto Lbf7
            long r6 = com.google.android.gms.internal.play_billing.O0.n(r0, r2)
            double r6 = java.lang.Double.longBitsToDouble(r6)
            r10.d(r6)
            int r4 = r0 + 8
            goto Lc90
        Lca8:
            r7 = r3
        Lca9:
            if (r7 == r3) goto Lcc3
            r0 = r37
            r6 = r1
            r3 = r2
            r8 = r13
            r9 = r14
            r18 = r15
            r11 = r24
            r1 = r26
            r12 = r30
            r16 = 1
            r17 = 2
            r19 = 3
            r2 = r38
            goto L22
        Lcc3:
            r0 = r38
            r10 = r42
            r5 = r1
            r1 = r2
            r3 = r7
            r9 = r14
            r7 = r15
            r11 = r24
            r15 = r26
        Lcd0:
            r12 = r30
            goto L1075
        Lcd4:
            r2 = r39
            r7 = r1
            r31 = r15
            r18 = r25
            r0 = r26
            r25 = r40
            r1 = r43
            r40 = r3
            r15 = r5
            r5 = r41
            r3 = 50
            if (r8 != r3) goto Ldfd
            r3 = 2
            if (r9 != r3) goto Ldeb
            r19 = 3
            int r4 = r14 / 3
            int r4 = r4 + r4
            r3 = r25[r4]
            java.lang.Object r4 = r15.getObject(r7, r10)
            r8 = r4
            com.google.android.gms.internal.play_billing.I1 r8 = (com.google.android.gms.internal.play_billing.I1) r8
            boolean r8 = r8.f53964a
            if (r8 != 0) goto Ld0c
            com.google.android.gms.internal.play_billing.I1 r8 = com.google.android.gms.internal.play_billing.I1.f53963b
            com.google.android.gms.internal.play_billing.I1 r8 = r8.a()
            com.google.android.gms.internal.play_billing.J1.a(r8, r4)
            r15.putObject(r7, r10, r8)
            r4 = r8
        Ld0c:
            com.google.android.gms.internal.play_billing.H1 r3 = (com.google.android.gms.internal.play_billing.H1) r3
            Ad.c r8 = r3.f53960a
            r9 = r4
            com.google.android.gms.internal.play_billing.I1 r9 = (com.google.android.gms.internal.play_billing.I1) r9
            int r3 = com.google.android.gms.internal.play_billing.O0.g(r2, r0, r1)
            int r4 = r1.f53980a
            if (r4 < 0) goto Lde5
            int r10 = r5 - r3
            if (r4 > r10) goto Lde5
            int r10 = r3 + r4
            java.lang.Object r4 = r8.f429d
            r11 = r4
            com.google.android.gms.internal.play_billing.q2 r11 = (com.google.android.gms.internal.play_billing.C4807q2) r11
            r12 = r6
            r4 = r11
        Ld28:
            if (r3 >= r10) goto Ldb3
            r16 = 1
            int r6 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto Ld38
            int r6 = com.google.android.gms.internal.play_billing.O0.h(r3, r2, r6, r1)
            int r3 = r1.f53980a
        Ld38:
            r19 = 3
            int r1 = r3 >>> 3
            r2 = r3 & 7
            r40 = r4
            r4 = r16
            if (r1 == r4) goto Ld79
            r4 = 2
            if (r1 == r4) goto Ld4f
            r1 = r39
            r2 = r40
        Ld4b:
            r4 = r43
            goto Lda7
        Ld4f:
            java.lang.Object r1 = r8.f428c
            r4 = r1
            com.google.android.gms.internal.play_billing.r2 r4 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r4
            int r1 = r4.a()
            if (r2 != r1) goto Ld72
            java.lang.Class r5 = r11.getClass()
            r1 = r39
            r3 = r41
            r2 = r6
            r6 = r43
            int r2 = t(r1, r2, r3, r4, r5, r6)
            java.lang.Object r4 = r6.f53982c
            r5 = r41
            r3 = r2
            r1 = r6
            r2 = r39
            goto Ld28
        Ld72:
            r1 = r39
            r2 = r40
            r5 = r41
            goto Ld4b
        Ld79:
            r1 = r6
            r6 = r43
            java.lang.Object r4 = r8.f427b
            com.google.android.gms.internal.play_billing.r2 r4 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r4
            int r5 = r4.a()
            if (r2 != r5) goto Ld9f
            r5 = 0
            r12 = r40
            r3 = r41
            r2 = r1
            r1 = r39
            int r2 = t(r1, r2, r3, r4, r5, r6)
            r5 = r3
            r4 = r6
            java.lang.Object r3 = r4.f53982c
            r36 = r2
            r2 = r1
            r1 = r4
            r4 = r12
            r12 = r3
            r3 = r36
            goto Ld28
        Ld9f:
            r2 = r40
            r5 = r41
            r4 = r6
            r6 = r1
            r1 = r39
        Lda7:
            int r3 = com.google.android.gms.internal.play_billing.O0.m(r3, r1, r6, r5, r4)
            r36 = r2
            r2 = r1
            r1 = r4
            r4 = r36
            goto Ld28
        Ldb3:
            r36 = r4
            r4 = r1
            r1 = r2
            r2 = r36
            if (r3 != r10) goto Lddd
            r9.put(r12, r2)
            if (r10 == r0) goto Ldcf
            r0 = r37
            r3 = r1
            r6 = r4
            r2 = r7
            r7 = r10
            r8 = r13
            r9 = r14
            r1 = r15
            r11 = r24
            r12 = r30
            goto L38e
        Ldcf:
            r5 = r4
            r0 = r7
            r3 = r10
            r9 = r14
            r7 = r18
            r11 = r24
            r12 = r30
            r10 = r42
            goto L1075
        Lddd:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r12 = r20
            r0.<init>(r12)
            throw r0
        Lde5:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        Ldeb:
            r4 = r1
            r1 = r2
            goto L50b
        Ldef:
            r10 = r42
            r3 = r0
            r5 = r4
            r0 = r7
            r20 = r12
            r9 = r14
            r7 = r18
        Ldf9:
            r11 = r24
            goto Lcd0
        Ldfd:
            r1 = r2
            r12 = r20
            r17 = 2
            int r2 = r14 + 2
            r2 = r32[r2]
            r2 = r2 & r33
            long r2 = (long) r2
            switch(r8) {
                case 51: goto L102f;
                case 52: goto L100c;
                case 53: goto Lfee;
                case 54: goto Lfee;
                case 55: goto Lfcf;
                case 56: goto Lfaf;
                case 57: goto Lf8f;
                case 58: goto Lf66;
                case 59: goto Lf23;
                case 60: goto Lefb;
                case 61: goto Led6;
                case 62: goto Lfcf;
                case 63: goto Le99;
                case 64: goto Lf8f;
                case 65: goto Lfaf;
                case 66: goto Le7e;
                case 67: goto Le55;
                case 68: goto Le19;
                default: goto Le0c;
            }
        Le0c:
            r5 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r5
            r5 = r43
            r20 = r12
            goto L1052
        Le19:
            r11 = 3
            if (r9 != r11) goto Le46
            r2 = r18 & (-8)
            r6 = r2 | 4
            r8 = r37
            java.lang.Object r1 = r8.F(r13, r14, r7)
            com.google.android.gms.internal.play_billing.T1 r2 = r8.D(r14)
            r3 = r39
            r4 = r0
            r0 = r7
            r7 = r43
            int r2 = com.google.android.gms.internal.play_billing.O0.k(r1, r2, r3, r4, r5, r6, r7)
            r6 = r3
            r3 = r1
            r1 = r6
            r6 = r7
            r8.n(r13, r14, r0, r3)
            r5 = r6
            r20 = r12
            r7 = r18
        Le40:
            r18 = r14
            r14 = r4
            r4 = r2
            goto L1053
        Le46:
            r8 = r37
            r4 = r0
            r0 = r7
            r5 = r43
        Le4c:
            r20 = r12
            r7 = r18
        Le50:
            r18 = r14
            r14 = r4
            goto L1052
        Le55:
            r8 = r37
            r6 = r43
            r4 = r0
            r0 = r7
            if (r9 != 0) goto Le7c
            int r5 = com.google.android.gms.internal.play_billing.O0.j(r1, r4, r6)
            long r7 = r6.f53981b
            long r7 = com.google.android.gms.internal.play_billing.V0.b(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r15.putObject(r0, r10, r7)
            r15.putInt(r0, r2, r13)
        Le71:
            r20 = r12
            r7 = r18
        Le75:
            r18 = r14
            r14 = r4
            r4 = r5
            r5 = r6
            goto L1053
        Le7c:
            r5 = r6
            goto Le4c
        Le7e:
            r6 = r43
            r4 = r0
            r0 = r7
            if (r9 != 0) goto Le7c
            int r5 = com.google.android.gms.internal.play_billing.O0.g(r1, r4, r6)
            int r7 = r6.f53980a
            int r7 = com.google.android.gms.internal.play_billing.V0.a(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r15.putObject(r0, r10, r7)
            r15.putInt(r0, r2, r13)
            goto Le71
        Le99:
            r6 = r43
            r4 = r0
            r0 = r7
            if (r9 != 0) goto Led3
            int r5 = com.google.android.gms.internal.play_billing.O0.g(r1, r4, r6)
            int r7 = r6.f53980a
            r8 = r37
            com.google.android.gms.internal.play_billing.s1 r9 = r8.C(r14)
            if (r9 == 0) goto Leb3
            boolean r9 = r9.l(r7)
            if (r9 == 0) goto Leb6
        Leb3:
            r9 = r18
            goto Lec5
        Leb6:
            com.google.android.gms.internal.play_billing.f2 r2 = v(r0)
            long r9 = (long) r7
            java.lang.Long r3 = java.lang.Long.valueOf(r9)
            r9 = r18
            r2.c(r9, r3)
            goto Lecf
        Lec5:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r15.putObject(r0, r10, r7)
            r15.putInt(r0, r2, r13)
        Lecf:
            r7 = r9
            r20 = r12
            goto Le75
        Led3:
            r8 = r37
            goto Le7c
        Led6:
            r8 = r37
            r6 = r43
            r4 = r0
            r0 = r7
            r7 = r18
            r5 = 2
            if (r9 != r5) goto Lef6
            int r9 = com.google.android.gms.internal.play_billing.O0.a(r1, r4, r6)
            java.lang.Object r5 = r6.f53982c
            r15.putObject(r0, r10, r5)
            r15.putInt(r0, r2, r13)
            r5 = r6
            r20 = r12
            r18 = r14
            r14 = r4
        Lef3:
            r4 = r9
            goto L1053
        Lef6:
            r5 = r6
            r20 = r12
            goto Le50
        Lefb:
            r8 = r37
            r6 = r43
            r4 = r0
            r0 = r7
            r7 = r18
            r10 = 2
            if (r9 != r10) goto Lef6
            java.lang.Object r1 = r8.F(r13, r14, r0)
            com.google.android.gms.internal.play_billing.T1 r2 = r8.D(r14)
            r3 = r39
            r5 = r41
            r17 = r10
            int r2 = com.google.android.gms.internal.play_billing.O0.l(r1, r2, r3, r4, r5, r6)
            r5 = r3
            r3 = r1
            r1 = r5
            r5 = r6
            r8.n(r13, r14, r0, r3)
            r20 = r12
            goto Le40
        Lf23:
            r5 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r5
            r8 = r37
            r5 = r43
            r20 = r12
            r12 = 2
            if (r9 != r12) goto L1052
            int r9 = com.google.android.gms.internal.play_billing.O0.g(r1, r14, r5)
            int r12 = r5.f53980a
            if (r12 != 0) goto Lf3f
            r15.putObject(r0, r10, r6)
            goto Lf62
        Lf3f:
            r6 = r40 & r27
            r40 = r6
            int r6 = r9 + r12
            if (r40 == 0) goto Lf54
            boolean r26 = com.google.android.gms.internal.play_billing.C4799o2.b(r1, r9, r6)
            if (r26 == 0) goto Lf4e
            goto Lf54
        Lf4e:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r4)
            throw r0
        Lf54:
            java.lang.String r4 = new java.lang.String
            r40 = r6
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            r4.<init>(r1, r9, r12, r6)
            r15.putObject(r0, r10, r4)
            r9 = r40
        Lf62:
            r15.putInt(r0, r2, r13)
            goto Lef3
        Lf66:
            r5 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r5
            r8 = r37
            r5 = r43
            r20 = r12
            if (r9 != 0) goto L1052
            int r4 = com.google.android.gms.internal.play_billing.O0.j(r1, r14, r5)
            long r8 = r5.f53981b
            int r6 = (r8 > r28 ? 1 : (r8 == r28 ? 0 : -1))
            if (r6 == 0) goto Lf81
            r6 = 1
            goto Lf83
        Lf81:
            r6 = r22
        Lf83:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r15.putObject(r0, r10, r6)
            r15.putInt(r0, r2, r13)
            goto L1053
        Lf8f:
            r4 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r4
            r5 = r43
            r20 = r12
            r4 = 5
            if (r9 != r4) goto L1052
            int r4 = r14 + 4
            int r6 = com.google.android.gms.internal.play_billing.O0.b(r14, r1)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r15.putObject(r0, r10, r6)
            r15.putInt(r0, r2, r13)
            goto L1053
        Lfaf:
            r4 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r4
            r5 = r43
            r20 = r12
            r4 = 1
            if (r9 != r4) goto L1052
            int r4 = r14 + 8
            long r8 = com.google.android.gms.internal.play_billing.O0.n(r14, r1)
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            r15.putObject(r0, r10, r6)
            r15.putInt(r0, r2, r13)
            goto L1053
        Lfcf:
            r5 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r5
            r5 = r43
            r20 = r12
            if (r9 != 0) goto L1052
            int r4 = com.google.android.gms.internal.play_billing.O0.g(r1, r14, r5)
            int r6 = r5.f53980a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r15.putObject(r0, r10, r6)
            r15.putInt(r0, r2, r13)
            goto L1053
        Lfee:
            r5 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r5
            r5 = r43
            r20 = r12
            if (r9 != 0) goto L1052
            int r4 = com.google.android.gms.internal.play_billing.O0.j(r1, r14, r5)
            long r8 = r5.f53981b
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            r15.putObject(r0, r10, r6)
            r15.putInt(r0, r2, r13)
            goto L1053
        L100c:
            r4 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r4
            r5 = r43
            r20 = r12
            r4 = 5
            if (r9 != r4) goto L1052
            int r4 = r14 + 4
            int r6 = com.google.android.gms.internal.play_billing.O0.b(r14, r1)
            float r6 = java.lang.Float.intBitsToFloat(r6)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r15.putObject(r0, r10, r6)
            r15.putInt(r0, r2, r13)
            goto L1053
        L102f:
            r4 = r14
            r14 = r0
            r0 = r7
            r7 = r18
            r18 = r4
            r5 = r43
            r20 = r12
            r4 = 1
            if (r9 != r4) goto L1052
            int r4 = r14 + 8
            long r8 = com.google.android.gms.internal.play_billing.O0.n(r14, r1)
            double r8 = java.lang.Double.longBitsToDouble(r8)
            java.lang.Double r6 = java.lang.Double.valueOf(r8)
            r15.putObject(r0, r10, r6)
            r15.putInt(r0, r2, r13)
            goto L1053
        L1052:
            r4 = r14
        L1053:
            if (r4 == r14) goto L106e
            r2 = r0
            r3 = r1
            r6 = r5
            r8 = r13
            r1 = r15
            r9 = r18
            r11 = r24
            r12 = r30
            r16 = 1
            r17 = 2
            r19 = 3
            r0 = r37
            r5 = r41
            r18 = r7
            goto L103
        L106e:
            r10 = r42
            r3 = r4
            r9 = r18
            goto Ldf9
        L1075:
            if (r7 != r10) goto L1083
            if (r10 == 0) goto L1083
            r8 = r37
            r5 = r41
            r1 = r7
            r7 = r3
        L107f:
            r13 = r33
            goto L10ef
        L1083:
            r8 = r37
            boolean r2 = r8.f53997f
            if (r2 == 0) goto L10bc
            com.google.android.gms.internal.play_billing.c1 r2 = com.google.android.gms.internal.play_billing.C4750c1.f54086b
            int r2 = com.google.android.gms.internal.play_billing.M0.f53976a
            com.google.android.gms.internal.play_billing.c1 r2 = com.google.android.gms.internal.play_billing.C4750c1.f54086b
            com.google.android.gms.internal.play_billing.c1 r4 = r5.f53983d
            if (r4 == r2) goto L10bc
            r4.getClass()
            com.google.android.gms.internal.play_billing.b1 r2 = new com.google.android.gms.internal.play_billing.b1
            com.google.android.gms.internal.play_billing.L1 r6 = r8.f53996e
            r2.<init>(r6, r13)
            java.util.Map r4 = r4.f54087a
            java.lang.Object r2 = r4.get(r2)
            com.google.android.gms.internal.play_billing.o1 r2 = (com.google.android.gms.internal.play_billing.C4798o1) r2
            if (r2 != 0) goto L10b9
            com.google.android.gms.internal.play_billing.f2 r5 = v(r0)
            r4 = r41
            r6 = r43
            r2 = r1
            r1 = r7
            int r3 = com.google.android.gms.internal.play_billing.O0.f(r1, r2, r3, r4, r5, r6)
            r5 = r41
        L10b7:
            r7 = r3
            goto L10cd
        L10b9:
            com.google.android.gms.internal.play_billing.m1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4790m1) r0
            throw r23
        L10bc:
            r1 = r7
            com.google.android.gms.internal.play_billing.f2 r5 = v(r0)
            r2 = r39
            r4 = r41
            r6 = r43
            int r3 = com.google.android.gms.internal.play_billing.O0.f(r1, r2, r3, r4, r5, r6)
            r5 = r4
            goto L10b7
        L10cd:
            r3 = r39
            r6 = r43
            r2 = r0
            r18 = r1
            r0 = r8
            r8 = r13
            r1 = r15
            goto L38e
        L10d9:
            r10 = r42
            r8 = r0
            r0 = r2
            r25 = r4
            r24 = r11
            r30 = r12
            r32 = r13
            r31 = r15
            r33 = r20
            r15 = r1
            r20 = r14
            r1 = r18
            goto L107f
        L10ef:
            if (r12 == r13) goto L10f5
            long r2 = (long) r12
            r15.putInt(r0, r2, r11)
        L10f5:
            int r2 = r8.f53999h
            r3 = r23
        L10f9:
            int r4 = r8.f54000i
            if (r2 >= r4) goto L11e2
            int[] r4 = r8.f53998g
            r4 = r4[r2]
            r6 = r32[r4]
            int r9 = r8.A(r4)
            r33 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r9 & r33
            long r11 = (long) r9
            java.lang.Object r9 = com.google.android.gms.internal.play_billing.C4783k2.d(r11, r0)
            if (r9 != 0) goto L1114
            goto L111a
        L1114:
            com.google.android.gms.internal.play_billing.s1 r11 = r8.C(r4)
            if (r11 != 0) goto L1125
        L111a:
            r18 = r2
            r14 = r31
            r0 = 2
            r16 = 1
            r19 = 3
            goto L11da
        L1125:
            com.google.android.gms.internal.play_billing.I1 r9 = (com.google.android.gms.internal.play_billing.I1) r9
            r19 = 3
            int r4 = r4 / 3
            int r4 = r4 + r4
            r4 = r25[r4]
            com.google.android.gms.internal.play_billing.H1 r4 = (com.google.android.gms.internal.play_billing.H1) r4
            Ad.c r4 = r4.f53960a
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
        L113a:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L11d1
            java.lang.Object r12 = r9.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r12.getValue()
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            boolean r13 = r11.l(r13)
            if (r13 != 0) goto L11cb
            if (r3 != 0) goto L1169
            r3 = r0
            com.google.android.gms.internal.play_billing.p1 r3 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r3
            com.google.android.gms.internal.play_billing.f2 r13 = r3.zzc
            r14 = r31
            if (r13 != r14) goto L1167
            com.google.android.gms.internal.play_billing.f2 r13 = com.google.android.gms.internal.play_billing.C4763f2.b()
            r3.zzc = r13
        L1167:
            r3 = r13
            goto L116b
        L1169:
            r14 = r31
        L116b:
            java.lang.Object r13 = r12.getKey()
            java.lang.Object r15 = r12.getValue()
            java.lang.Object r0 = r4.f427b
            com.google.android.gms.internal.play_billing.r2 r0 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r0
            r18 = r2
            r2 = 1
            int r13 = com.google.android.gms.internal.play_billing.C4770h1.a(r0, r2, r13)
            java.lang.Object r2 = r4.f428c
            com.google.android.gms.internal.play_billing.r2 r2 = (com.google.android.gms.internal.play_billing.EnumC4810r2) r2
            r21 = r4
            r4 = 2
            int r15 = com.google.android.gms.internal.play_billing.C4770h1.a(r2, r4, r15)
            int r15 = r15 + r13
            com.google.android.gms.internal.play_billing.T0 r4 = com.google.android.gms.internal.play_billing.U0.f54039b
            byte[] r4 = new byte[r15]
            com.google.android.gms.internal.play_billing.W0 r13 = new com.google.android.gms.internal.play_billing.W0
            r13.<init>(r4, r15)
            java.lang.Object r15 = r12.getKey()     // Catch: java.io.IOException -> L11c4
            java.lang.Object r12 = r12.getValue()     // Catch: java.io.IOException -> L11c4
            r39 = r6
            r6 = 1
            com.google.android.gms.internal.play_billing.C4770h1.d(r13, r0, r6, r15)     // Catch: java.io.IOException -> L11c4
            r0 = 2
            com.google.android.gms.internal.play_billing.C4770h1.d(r13, r2, r0, r12)     // Catch: java.io.IOException -> L11c4
            r13.a()
            com.google.android.gms.internal.play_billing.T0 r2 = new com.google.android.gms.internal.play_billing.T0
            r2.<init>(r4)
            r19 = 3
            int r4 = r39 << 3
            r4 = r4 | r0
            r3.c(r4, r2)
            r9.remove()
            r0 = r38
            r6 = r39
            r31 = r14
            r2 = r18
            r4 = r21
            goto L113a
        L11c4:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L11cb:
            r19 = 3
            r0 = r38
            goto L113a
        L11d1:
            r18 = r2
            r14 = r31
            r0 = 2
            r19 = 3
            r16 = 1
        L11da:
            int r2 = r18 + 1
            r0 = r38
            r31 = r14
            goto L10f9
        L11e2:
            if (r3 == 0) goto L11ea
            r0 = r38
            com.google.android.gms.internal.play_billing.p1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r0
            r0.zzc = r3
        L11ea:
            if (r10 != 0) goto L11f7
            if (r7 != r5) goto L11ef
            goto L11fd
        L11ef:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r12 = r20
            r0.<init>(r12)
            throw r0
        L11f7:
            r12 = r20
            if (r7 > r5) goto L11fe
            if (r1 != r10) goto L11fe
        L11fd:
            return r7
        L11fe:
            com.google.android.gms.internal.play_billing.B1 r0 = new com.google.android.gms.internal.play_billing.B1
            r0.<init>(r12)
            throw r0
        L1204:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r38)
            java.lang.String r2 = "Mutating immutable message: "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
    }

    public final int y(int r6, int r7) {
            r5 = this;
            int[] r5 = r5.f53992a
            int r0 = r5.length
            int r0 = r0 / 3
            r1 = -1
            int r0 = r0 + r1
        L7:
            if (r7 > r0) goto L1c
            int r2 = r0 + r7
            int r2 = r2 >>> 1
            int r3 = r2 * 3
            r4 = r5[r3]
            if (r6 != r4) goto L14
            return r3
        L14:
            if (r6 >= r4) goto L19
            int r0 = r2 + (-1)
            goto L7
        L19:
            int r7 = r2 + 1
            goto L7
        L1c:
            return r1
    }
}
