package p253m2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f65030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f65031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f65032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f65033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f65034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f65035f;

    public a(float r1, float r2, float r3, float r4, float r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.f65030a = r1
            r0.f65031b = r2
            r0.f65032c = r3
            r0.f65033d = r4
            r0.f65034e = r5
            r0.f65035f = r6
            return
    }

    public static p253m2.a a(int r10) {
            r0 = 7
            float[] r0 = new float[r0]
            r1 = 3
            float[] r1 = new float[r1]
            m2.j r2 = p253m2.j.f65067k
            b(r10, r2, r0, r1)
            m2.a r3 = new m2.a
            r10 = 0
            r4 = r1[r10]
            r2 = 1
            r5 = r1[r2]
            r6 = r0[r10]
            r10 = 4
            r7 = r0[r10]
            r10 = 5
            r8 = r0[r10]
            r10 = 6
            r9 = r0[r10]
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
    }

    public static void b(int r24, p253m2.j r25, float[] r26, float[] r27) {
            r0 = r25
            int r1 = android.graphics.Color.red(r24)
            float r1 = p253m2.b.c(r1)
            int r2 = android.graphics.Color.green(r24)
            float r2 = p253m2.b.c(r2)
            int r3 = android.graphics.Color.blue(r24)
            float r3 = p253m2.b.c(r3)
            float[][] r4 = p253m2.b.f65039d
            r5 = 0
            r6 = r4[r5]
            r7 = r6[r5]
            float r7 = r7 * r1
            r8 = 1
            r9 = r6[r8]
            float r9 = r9 * r2
            float r9 = r9 + r7
            r7 = 2
            r6 = r6[r7]
            float r6 = r6 * r3
            float r6 = r6 + r9
            r27[r5] = r6
            r9 = r4[r8]
            r10 = r9[r5]
            float r10 = r10 * r1
            r11 = r9[r8]
            float r11 = r11 * r2
            float r11 = r11 + r10
            r9 = r9[r7]
            float r9 = r9 * r3
            float r9 = r9 + r11
            r27[r8] = r9
            r4 = r4[r7]
            r10 = r4[r5]
            float r1 = r1 * r10
            r10 = r4[r8]
            float r2 = r2 * r10
            float r2 = r2 + r1
            r1 = r4[r7]
            float r3 = r3 * r1
            float r3 = r3 + r2
            r27[r7] = r3
            float[][] r1 = p253m2.b.f65036a
            r2 = r1[r5]
            r4 = r2[r5]
            float r4 = r4 * r6
            r10 = r2[r8]
            float r10 = r10 * r9
            float r10 = r10 + r4
            r2 = r2[r7]
            float r2 = r2 * r3
            float r2 = r2 + r10
            r4 = r1[r8]
            r10 = r4[r5]
            float r10 = r10 * r6
            r11 = r4[r8]
            float r11 = r11 * r9
            float r11 = r11 + r10
            r4 = r4[r7]
            float r4 = r4 * r3
            float r4 = r4 + r11
            r1 = r1[r7]
            r10 = r1[r5]
            float r6 = r6 * r10
            r10 = r1[r8]
            float r9 = r9 * r10
            float r9 = r9 + r6
            r1 = r1[r7]
            float r3 = r3 * r1
            float r3 = r3 + r9
            float[] r1 = r0.f65074g
            r6 = r1[r5]
            float r6 = r6 * r2
            r2 = r1[r8]
            float r2 = r2 * r4
            r1 = r1[r7]
            float r1 = r1 * r3
            float r3 = java.lang.Math.abs(r6)
            float r4 = r0.f65075h
            float r3 = r3 * r4
            double r9 = (double) r3
            r11 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r9 = r9 / r11
            r13 = 4601237667291888353(0x3fdae147ae147ae1, double:0.42)
            double r9 = java.lang.Math.pow(r9, r13)
            float r3 = (float) r9
            float r9 = java.lang.Math.abs(r2)
            float r9 = r9 * r4
            double r9 = (double) r9
            double r9 = r9 / r11
            double r9 = java.lang.Math.pow(r9, r13)
            float r9 = (float) r9
            float r10 = java.lang.Math.abs(r1)
            float r10 = r10 * r4
            r24 = r5
            r4 = r6
            double r5 = (double) r10
            double r5 = r5 / r11
            double r5 = java.lang.Math.pow(r5, r13)
            float r5 = (float) r5
            float r4 = java.lang.Math.signum(r4)
            r6 = 1137180672(0x43c80000, float:400.0)
            float r4 = r4 * r6
            float r4 = r4 * r3
            r10 = 1104742973(0x41d90a3d, float:27.13)
            float r3 = r3 + r10
            float r4 = r4 / r3
            float r2 = java.lang.Math.signum(r2)
            float r2 = r2 * r6
            float r2 = r2 * r9
            float r9 = r9 + r10
            float r2 = r2 / r9
            float r1 = java.lang.Math.signum(r1)
            float r1 = r1 * r6
            float r1 = r1 * r5
            float r5 = r5 + r10
            float r1 = r1 / r5
            r5 = 4622382067542392832(0x4026000000000000, double:11.0)
            double r9 = (double) r4
            double r9 = r9 * r5
            r5 = -4600427019358961664(0xc028000000000000, double:-12.0)
            double r13 = (double) r2
            double r13 = r13 * r5
            double r13 = r13 + r9
            double r5 = (double) r1
            double r13 = r13 + r5
            float r3 = (float) r13
            r9 = 1093664768(0x41300000, float:11.0)
            float r3 = r3 / r9
            float r9 = r4 + r2
            double r9 = (double) r9
            r13 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r5 = r5 * r13
            double r9 = r9 - r5
            float r5 = (float) r9
            r6 = 1091567616(0x41100000, float:9.0)
            float r5 = r5 / r6
            r6 = 1101004800(0x41a00000, float:20.0)
            float r9 = r4 * r6
            float r2 = r2 * r6
            float r9 = r9 + r2
            r10 = 1101529088(0x41a80000, float:21.0)
            float r10 = r10 * r1
            float r10 = r10 + r9
            float r10 = r10 / r6
            r9 = 1109393408(0x42200000, float:40.0)
            float r4 = r4 * r9
            float r4 = r4 + r2
            float r4 = r4 + r1
            float r4 = r4 / r6
            double r1 = (double) r5
            r9 = r7
            r6 = r8
            double r7 = (double) r3
            double r1 = java.lang.Math.atan2(r1, r7)
            float r1 = (float) r1
            r2 = 1127481344(0x43340000, float:180.0)
            float r1 = r1 * r2
            r7 = 1078530011(0x40490fdb, float:3.1415927)
            float r1 = r1 / r7
            r8 = 0
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            r15 = 1135869952(0x43b40000, float:360.0)
            if (r8 >= 0) goto L111
            float r1 = r1 + r15
            goto L116
        L111:
            int r8 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r8 < 0) goto L116
            float r1 = r1 - r15
        L116:
            float r7 = r7 * r1
            float r7 = r7 / r2
            float r2 = r0.f65069b
            float r4 = r4 * r2
            float r2 = r0.f65068a
            float r4 = r4 / r2
            r16 = r9
            r8 = r10
            double r9 = (double) r4
            float r4 = r0.f65077j
            r17 = r6
            float r6 = r0.f65071d
            float r4 = r4 * r6
            r18 = r11
            double r11 = (double) r4
            double r9 = java.lang.Math.pow(r9, r11)
            float r4 = (float) r9
            r9 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 * r9
            r10 = 1082130432(0x40800000, float:4.0)
            float r11 = r10 / r6
            float r9 = r4 / r9
            r12 = r10
            r20 = r11
            double r10 = (double) r9
            double r9 = java.lang.Math.sqrt(r10)
            float r9 = (float) r9
            float r11 = r20 * r9
            float r2 = r2 + r12
            float r11 = r11 * r2
            float r9 = r0.f65076i
            float r11 = r11 * r9
            r20 = r13
            double r13 = (double) r1
            r22 = 4626362123713081508(0x403423d70a3d70a4, double:20.14)
            int r10 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r10 >= 0) goto L158
            float r15 = r15 + r1
            goto L159
        L158:
            r15 = r1
        L159:
            double r12 = (double) r15
            r14 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r12 = r12 * r14
            r14 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r12 = r12 / r14
            double r12 = r12 + r20
            double r12 = java.lang.Math.cos(r12)
            r14 = 4615739258092021350(0x400e666666666666, double:3.8)
            double r12 = r12 + r14
            float r10 = (float) r12
            r12 = 1048576000(0x3e800000, float:0.25)
            float r10 = r10 * r12
            r12 = 1164993142(0x45706276, float:3846.1538)
            float r10 = r10 * r12
            float r12 = r0.f65072e
            float r10 = r10 * r12
            float r12 = r0.f65070c
            float r10 = r10 * r12
            float r3 = r3 * r3
            float r5 = r5 * r5
            float r5 = r5 + r3
            double r12 = (double) r5
            double r12 = java.lang.Math.sqrt(r12)
            float r3 = (float) r12
            float r10 = r10 * r3
            r3 = 1050421494(0x3e9c28f6, float:0.305)
            float r3 = r3 + r8
            float r10 = r10 / r3
            float r0 = r0.f65073f
            double r12 = (double) r0
            r14 = 4598895795485655695(0x3fd28f5c28f5c28f, double:0.29)
            double r12 = java.lang.Math.pow(r14, r12)
            r14 = 4610064722561534525(0x3ffa3d70a3d70a3d, double:1.64)
            double r14 = r14 - r12
            r12 = 4604750475001237340(0x3fe75c28f5c28f5c, double:0.73)
            double r12 = java.lang.Math.pow(r14, r12)
            float r0 = (float) r12
            double r12 = (double) r10
            r14 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r12 = java.lang.Math.pow(r12, r14)
            float r3 = (float) r12
            float r0 = r0 * r3
            double r12 = (double) r4
            double r12 = r12 / r18
            double r12 = java.lang.Math.sqrt(r12)
            float r3 = (float) r12
            float r3 = r3 * r0
            float r9 = r9 * r3
            float r0 = r0 * r6
            float r0 = r0 / r2
            double r5 = (double) r0
            double r5 = java.lang.Math.sqrt(r5)
            float r0 = (float) r5
            r2 = 1112014848(0x42480000, float:50.0)
            float r0 = r0 * r2
            r2 = 1071225242(0x3fd9999a, float:1.7)
            float r2 = r2 * r4
            r5 = 1004888130(0x3be56042, float:0.007)
            float r5 = r5 * r4
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 + r6
            float r2 = r2 / r5
            r5 = 1018873617(0x3cbac711, float:0.0228)
            float r5 = r5 * r9
            float r5 = r5 + r6
            double r5 = (double) r5
            double r5 = java.lang.Math.log(r5)
            float r5 = (float) r5
            r6 = 1110405192(0x422f7048, float:43.85965)
            float r5 = r5 * r6
            double r6 = (double) r7
            double r12 = java.lang.Math.cos(r6)
            float r8 = (float) r12
            float r8 = r8 * r5
            double r6 = java.lang.Math.sin(r6)
            float r6 = (float) r6
            float r5 = r5 * r6
            r27[r24] = r1
            r27[r17] = r3
            if (r26 == 0) goto L20c
            r26[r24] = r4
            r26[r17] = r11
            r26[r16] = r9
            r1 = 3
            r26[r1] = r0
            r0 = 4
            r26[r0] = r2
            r0 = 5
            r26[r0] = r8
            r0 = 6
            r26[r0] = r5
        L20c:
            return
    }

    public static p253m2.a c(float r12, float r13, float r14) {
            m2.j r0 = p253m2.j.f65067k
            float r1 = r0.f65071d
            double r1 = (double) r12
            r3 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r1 = r1 / r3
            java.lang.Math.sqrt(r1)
            float r3 = r0.f65068a
            r4 = 1082130432(0x40800000, float:4.0)
            float r3 = r3 + r4
            float r4 = r0.f65076i
            float r4 = r4 * r13
            double r1 = java.lang.Math.sqrt(r1)
            float r1 = (float) r1
            float r1 = r13 / r1
            float r0 = r0.f65071d
            float r1 = r1 * r0
            float r1 = r1 / r3
            double r0 = (double) r1
            java.lang.Math.sqrt(r0)
            r0 = 1078530011(0x40490fdb, float:3.1415927)
            float r0 = r0 * r14
            r1 = 1127481344(0x43340000, float:180.0)
            float r0 = r0 / r1
            r1 = 1071225242(0x3fd9999a, float:1.7)
            float r1 = r1 * r12
            r2 = 1004888130(0x3be56042, float:0.007)
            float r2 = r2 * r12
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 + r3
            float r9 = r1 / r2
            r1 = 4582228873984682964(0x3f9758e219652bd4, double:0.0228)
            double r3 = (double) r4
            double r3 = r3 * r1
            r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r1
            double r1 = java.lang.Math.log(r3)
            float r1 = (float) r1
            r2 = 1110405192(0x422f7048, float:43.85965)
            float r1 = r1 * r2
            double r2 = (double) r0
            double r4 = java.lang.Math.cos(r2)
            float r0 = (float) r4
            float r10 = r1 * r0
            double r2 = java.lang.Math.sin(r2)
            float r0 = (float) r2
            float r11 = r1 * r0
            m2.a r5 = new m2.a
            r8 = r12
            r7 = r13
            r6 = r14
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
    }

    public static int d(float r21, float r22, float r23) {
            r0 = r21
            m2.j r1 = p253m2.j.f65067k
            r2 = r22
            double r3 = (double) r2
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L12b
            int r3 = java.lang.Math.round(r23)
            double r3 = (double) r3
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L12b
            int r3 = java.lang.Math.round(r23)
            double r3 = (double) r3
            r5 = 4636737291354636288(0x4059000000000000, double:100.0)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L25
            goto L12b
        L25:
            r3 = 0
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 >= 0) goto L2c
            r0 = r3
            goto L32
        L2c:
            r4 = 1135869952(0x43b40000, float:360.0)
            float r0 = java.lang.Math.min(r4, r0)
        L32:
            r5 = 1
            r7 = r3
            r6 = r5
            r8 = 0
            r5 = r2
        L37:
            float r9 = r7 - r2
            float r9 = java.lang.Math.abs(r9)
            r10 = 1053609165(0x3ecccccd, float:0.4)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 < 0) goto L11f
            r9 = 1120403456(0x42c80000, float:100.0)
            r10 = 1148846080(0x447a0000, float:1000.0)
            r12 = r3
            r11 = r10
            r13 = 0
        L4b:
            float r14 = r12 - r9
            float r14 = java.lang.Math.abs(r14)
            r15 = 1008981770(0x3c23d70a, float:0.01)
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            r15 = 1073741824(0x40000000, float:2.0)
            if (r14 <= 0) goto Led
            float r14 = r9 - r12
            float r14 = r14 / r15
            float r14 = r14 + r12
            r16 = r3
            m2.a r3 = c(r14, r5, r0)
            m2.j r4 = p253m2.j.f65067k
            int r3 = r3.e(r4)
            float r4 = p253m2.b.b(r3)
            float r17 = r23 - r4
            float r17 = java.lang.Math.abs(r17)
            r18 = 1045220557(0x3e4ccccd, float:0.2)
            int r18 = (r17 > r18 ? 1 : (r17 == r18 ? 0 : -1))
            if (r18 >= 0) goto Lcb
            m2.a r3 = a(r3)
            r22 = r15
            float r15 = r3.f65032c
            r18 = r2
            float r2 = r3.f65031b
            m2.a r2 = c(r15, r2, r0)
            float r15 = r3.f65033d
            r19 = r0
            float r0 = r2.f65033d
            float r15 = r15 - r0
            float r0 = r3.f65034e
            r20 = r0
            float r0 = r2.f65034e
            float r0 = r20 - r0
            r20 = r0
            float r0 = r3.f65035f
            float r2 = r2.f65035f
            float r0 = r0 - r2
            float r15 = r15 * r15
            float r2 = r20 * r20
            float r2 = r2 + r15
            float r0 = r0 * r0
            float r0 = r0 + r2
            r15 = r3
            double r2 = (double) r0
            double r2 = java.lang.Math.sqrt(r2)
            r20 = r4
            r0 = r5
            r4 = 4603849755075763241(0x3fe428f5c28f5c29, double:0.63)
            double r2 = java.lang.Math.pow(r2, r4)
            r4 = 4609028894647239311(0x3ff68f5c28f5c28f, double:1.41)
            double r2 = r2 * r4
            float r2 = (float) r2
            r3 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 > 0) goto Ld4
            r11 = r2
            r13 = r15
            r10 = r17
            goto Ld4
        Lcb:
            r19 = r0
            r18 = r2
            r20 = r4
            r0 = r5
            r22 = r15
        Ld4:
            int r2 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r2 != 0) goto Ldd
            int r2 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r2 != 0) goto Ldd
            goto Lf6
        Ldd:
            int r2 = (r20 > r23 ? 1 : (r20 == r23 ? 0 : -1))
            if (r2 >= 0) goto Le3
            r12 = r14
            goto Le4
        Le3:
            r9 = r14
        Le4:
            r5 = r0
            r3 = r16
            r2 = r18
            r0 = r19
            goto L4b
        Led:
            r19 = r0
            r18 = r2
            r16 = r3
            r0 = r5
            r22 = r15
        Lf6:
            if (r6 == 0) goto L10e
            if (r13 == 0) goto Lff
            int r0 = r13.e(r1)
            return r0
        Lff:
            float r2 = r18 - r7
            float r2 = r2 / r22
            float r5 = r2 + r7
            r6 = 0
            r3 = r16
            r2 = r18
        L10a:
            r0 = r19
            goto L37
        L10e:
            if (r13 != 0) goto L112
            r2 = r0
            goto L116
        L112:
            r7 = r0
            r8 = r13
            r2 = r18
        L116:
            float r0 = r2 - r7
            float r0 = r0 / r22
            float r5 = r0 + r7
            r3 = r16
            goto L10a
        L11f:
            if (r8 != 0) goto L126
            int r0 = p253m2.b.a(r23)
            return r0
        L126:
            int r0 = r8.e(r1)
            return r0
        L12b:
            int r0 = p253m2.b.a(r23)
            return r0
    }

    public final int e(p253m2.j r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            float r2 = r0.f65031b
            double r3 = (double) r2
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r7 = 4636737291354636288(0x4059000000000000, double:100.0)
            float r4 = r0.f65032c
            if (r3 == 0) goto L1f
            double r9 = (double) r4
            int r3 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r3 != 0) goto L17
            goto L1f
        L17:
            double r9 = r9 / r7
            double r9 = java.lang.Math.sqrt(r9)
            float r3 = (float) r9
            float r2 = r2 / r3
            goto L20
        L1f:
            r2 = 0
        L20:
            double r2 = (double) r2
            float r9 = r1.f65073f
            double r9 = (double) r9
            r11 = 4598895795485655695(0x3fd28f5c28f5c28f, double:0.29)
            double r9 = java.lang.Math.pow(r11, r9)
            r11 = 4610064722561534525(0x3ffa3d70a3d70a3d, double:1.64)
            double r11 = r11 - r9
            r9 = 4604750475001237340(0x3fe75c28f5c28f5c, double:0.73)
            double r9 = java.lang.Math.pow(r11, r9)
            double r2 = r2 / r9
            r9 = 4607682818758614130(0x3ff1c71c71c71c72, double:1.1111111111111112)
            double r2 = java.lang.Math.pow(r2, r9)
            float r2 = (float) r2
            r3 = 1078530011(0x40490fdb, float:3.1415927)
            float r0 = r0.f65030a
            float r0 = r0 * r3
            r3 = 1127481344(0x43340000, float:180.0)
            float r0 = r0 / r3
            double r9 = (double) r0
            r11 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r11 = r11 + r9
            double r11 = java.lang.Math.cos(r11)
            r13 = 4615739258092021350(0x400e666666666666, double:3.8)
            double r11 = r11 + r13
            float r0 = (float) r11
            r3 = 1048576000(0x3e800000, float:0.25)
            float r0 = r0 * r3
            double r3 = (double) r4
            double r3 = r3 / r7
            float r7 = r1.f65071d
            double r7 = (double) r7
            r11 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r11 = r11 / r7
            float r7 = r1.f65077j
            double r7 = (double) r7
            double r11 = r11 / r7
            double r3 = java.lang.Math.pow(r3, r11)
            float r3 = (float) r3
            float r4 = r1.f65068a
            float r4 = r4 * r3
            r3 = 1164993142(0x45706276, float:3846.1538)
            float r0 = r0 * r3
            float r3 = r1.f65072e
            float r0 = r0 * r3
            float r3 = r1.f65070c
            float r0 = r0 * r3
            float r3 = r1.f65069b
            float r4 = r4 / r3
            double r7 = java.lang.Math.sin(r9)
            float r3 = (float) r7
            double r7 = java.lang.Math.cos(r9)
            float r7 = (float) r7
            r8 = 1050421494(0x3e9c28f6, float:0.305)
            float r8 = r8 + r4
            r9 = 1102577664(0x41b80000, float:23.0)
            float r8 = r8 * r9
            float r8 = r8 * r2
            float r0 = r0 * r9
            r9 = 1093664768(0x41300000, float:11.0)
            float r9 = r9 * r2
            float r9 = r9 * r7
            float r9 = r9 + r0
            r0 = 1121452032(0x42d80000, float:108.0)
            float r2 = r2 * r0
            float r2 = r2 * r3
            float r2 = r2 + r9
            float r8 = r8 / r2
            float r7 = r7 * r8
            float r8 = r8 * r3
            r0 = 1139146752(0x43e60000, float:460.0)
            float r4 = r4 * r0
            r0 = 1138851840(0x43e18000, float:451.0)
            float r0 = r0 * r7
            float r0 = r0 + r4
            r2 = 1133510656(0x43900000, float:288.0)
            float r2 = r2 * r8
            float r2 = r2 + r0
            r0 = 1152344064(0x44af6000, float:1403.0)
            float r2 = r2 / r0
            r3 = 1147060224(0x445ec000, float:891.0)
            float r3 = r3 * r7
            float r3 = r4 - r3
            r9 = 1132625920(0x43828000, float:261.0)
            float r9 = r9 * r8
            float r3 = r3 - r9
            float r3 = r3 / r0
            r9 = 1130102784(0x435c0000, float:220.0)
            float r7 = r7 * r9
            float r4 = r4 - r7
            r7 = 1170530304(0x45c4e000, float:6300.0)
            float r8 = r8 * r7
            float r4 = r4 - r8
            float r4 = r4 / r0
            float r0 = java.lang.Math.abs(r2)
            double r7 = (double) r0
            r9 = 4628329633800288993(0x403b2147ae147ae1, double:27.13)
            double r7 = r7 * r9
            float r0 = java.lang.Math.abs(r2)
            double r11 = (double) r0
            r13 = 4645744490609377280(0x4079000000000000, double:400.0)
            double r11 = r13 - r11
            double r7 = r7 / r11
            double r7 = java.lang.Math.max(r5, r7)
            float r0 = (float) r7
            float r2 = java.lang.Math.signum(r2)
            r7 = 1120403456(0x42c80000, float:100.0)
            float r8 = r1.f65075h
            float r7 = r7 / r8
            float r2 = r2 * r7
            double r11 = (double) r0
            r15 = r9
            r9 = 4612543846927839427(0x40030c30c30c30c3, double:2.380952380952381)
            double r11 = java.lang.Math.pow(r11, r9)
            float r0 = (float) r11
            float r2 = r2 * r0
            float r0 = java.lang.Math.abs(r3)
            double r11 = (double) r0
            double r11 = r11 * r15
            float r0 = java.lang.Math.abs(r3)
            r17 = r13
            double r13 = (double) r0
            double r13 = r17 - r13
            double r11 = r11 / r13
            double r11 = java.lang.Math.max(r5, r11)
            float r0 = (float) r11
            float r3 = java.lang.Math.signum(r3)
            float r3 = r3 * r7
            double r11 = (double) r0
            double r11 = java.lang.Math.pow(r11, r9)
            float r0 = (float) r11
            float r3 = r3 * r0
            float r0 = java.lang.Math.abs(r4)
            double r11 = (double) r0
            double r11 = r11 * r15
            float r0 = java.lang.Math.abs(r4)
            double r13 = (double) r0
            double r13 = r17 - r13
            double r11 = r11 / r13
            double r5 = java.lang.Math.max(r5, r11)
            float r0 = (float) r5
            float r4 = java.lang.Math.signum(r4)
            float r4 = r4 * r7
            double r5 = (double) r0
            double r5 = java.lang.Math.pow(r5, r9)
            float r0 = (float) r5
            float r4 = r4 * r0
            float[] r0 = r1.f65074g
            r1 = 0
            r5 = r0[r1]
            float r2 = r2 / r5
            r5 = 1
            r6 = r0[r5]
            float r3 = r3 / r6
            r6 = 2
            r0 = r0[r6]
            float r4 = r4 / r0
            float[][] r0 = p253m2.b.f65037b
            r7 = r0[r1]
            r8 = r7[r1]
            float r8 = r8 * r2
            r9 = r7[r5]
            float r9 = r9 * r3
            float r9 = r9 + r8
            r7 = r7[r6]
            float r7 = r7 * r4
            float r7 = r7 + r9
            r8 = r0[r5]
            r9 = r8[r1]
            float r9 = r9 * r2
            r10 = r8[r5]
            float r10 = r10 * r3
            float r10 = r10 + r9
            r8 = r8[r6]
            float r8 = r8 * r4
            float r8 = r8 + r10
            r0 = r0[r6]
            r1 = r0[r1]
            float r2 = r2 * r1
            r1 = r0[r5]
            float r3 = r3 * r1
            float r3 = r3 + r2
            r0 = r0[r6]
            float r4 = r4 * r0
            float r4 = r4 + r3
            double r9 = (double) r7
            double r11 = (double) r8
            double r13 = (double) r4
            int r0 = p272n2.a.b(r9, r11, r13)
            return r0
    }
}
