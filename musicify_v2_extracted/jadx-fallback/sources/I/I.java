package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements I.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.C1248k0 f6612b;

    public I(float r4, float r5, float r6) {
            r3 = this;
            r3.<init>()
            r3.f6611a = r6
            I.k0 r6 = new I.k0
            r6.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r6.f6789a = r0
            r1 = 4632233691727265792(0x4049000000000000, double:50.0)
            double r1 = java.lang.Math.sqrt(r1)
            r6.f6790b = r1
            r6.f6791c = r0
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 >= 0) goto L22
            java.lang.String r1 = "Damping ratio must be non-negative"
            I.C1240g0.a(r1)
        L22:
            r6.f6791c = r4
            double r1 = r6.f6790b
            double r1 = r1 * r1
            float r4 = (float) r1
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L31
            java.lang.String r4 = "Spring stiffness constant must be positive."
            I.C1240g0.a(r4)
        L31:
            double r4 = (double) r5
            double r4 = java.lang.Math.sqrt(r4)
            r6.f6790b = r4
            r3.f6612b = r6
            return
    }

    @Override // I.F
    public final float b(float r1, float r2, float r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // I.F
    public final float c(long r3, float r5, float r6, float r7) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            I.k0 r2 = r2.f6612b
            r2.f6789a = r6
            long r2 = r2.a(r5, r7, r3)
            r4 = 32
            long r2 = r2 >> r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    @Override // I.F
    public final float d(long r3, float r5, float r6, float r7) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            I.k0 r2 = r2.f6612b
            r2.f6789a = r6
            long r2 = r2.a(r5, r7, r3)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    @Override // I.F
    public final long e(float r32, float r33, float r34) {
            r31 = this;
            r0 = r31
            I.k0 r1 = r0.f6612b
            double r2 = r1.f6790b
            double r2 = r2 * r2
            float r2 = (float) r2
            float r1 = r1.f6791c
            float r3 = r32 - r33
            float r0 = r0.f6611a
            float r3 = r3 / r0
            float r0 = r34 / r0
            r4 = 0
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 != 0) goto L1d
            r0 = 9223372036854(0x8637bd05af6, double:4.5569512622224E-311)
            goto L249
        L1d:
            double r4 = (double) r2
            double r1 = (double) r1
            double r6 = (double) r0
            double r8 = (double) r3
            r0 = 1065353216(0x3f800000, float:1.0)
            double r10 = (double) r0
            r12 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r14 = r1 * r12
            double r16 = java.lang.Math.sqrt(r4)
            double r14 = r14 * r16
            double r16 = r14 * r14
            r18 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r4 = r4 * r18
            double r16 = r16 - r4
            r3 = 0
            int r0 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r0 >= 0) goto L3f
            r18 = r3
            goto L43
        L3f:
            double r18 = java.lang.Math.sqrt(r16)
        L43:
            if (r0 >= 0) goto L4e
            double r16 = java.lang.Math.abs(r16)
            double r16 = java.lang.Math.sqrt(r16)
            goto L50
        L4e:
            r16 = r3
        L50:
            double r14 = -r14
            double r20 = r14 + r18
            r22 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r20 = r20 * r22
            double r16 = r16 * r22
            double r14 = r14 - r18
            double r14 = r14 * r22
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 != 0) goto L69
            int r5 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r5 != 0) goto L69
            r0 = 0
            goto L249
        L69:
            if (r0 >= 0) goto L6c
            double r6 = -r6
        L6c:
            double r8 = java.lang.Math.abs(r8)
            r18 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            r22 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            r24 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            r26 = 0
            r27 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            r29 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 <= 0) goto L16b
            double r0 = r20 * r8
            double r0 = r0 - r6
            double r6 = r20 - r14
            double r0 = r0 / r6
            double r8 = r8 - r0
            double r12 = r10 / r8
            double r12 = java.lang.Math.abs(r12)
            double r12 = java.lang.Math.log(r12)
            double r12 = r12 / r20
            double r16 = r10 / r0
            double r16 = java.lang.Math.abs(r16)
            double r16 = java.lang.Math.log(r16)
            r31 = r3
            double r3 = r16 / r14
            long r16 = java.lang.Double.doubleToRawLongBits(r12)
            long r16 = r16 & r29
            int r2 = (r16 > r27 ? 1 : (r16 == r27 ? 0 : -1))
            if (r2 >= 0) goto Lc3
            long r16 = java.lang.Double.doubleToRawLongBits(r3)
            long r16 = r16 & r29
            int r2 = (r16 > r27 ? 1 : (r16 == r27 ? 0 : -1))
            if (r2 >= 0) goto Lc4
            double r12 = java.lang.Math.max(r12, r3)
            goto Lc4
        Lc3:
            r12 = r3
        Lc4:
            double r2 = r8 * r20
            r16 = r6
            double r5 = -r0
            double r5 = r5 * r14
            double r4 = r2 / r5
            double r4 = java.lang.Math.log(r4)
            double r6 = r14 - r20
            double r4 = r4 / r6
            boolean r6 = java.lang.Double.isNaN(r4)
            if (r6 != 0) goto Lff
            int r6 = (r4 > r31 ? 1 : (r4 == r31 ? 0 : -1))
            if (r6 > 0) goto Lde
            goto Lff
        Lde:
            int r6 = (r4 > r31 ? 1 : (r4 == r31 ? 0 : -1))
            if (r6 <= 0) goto L101
            double r6 = r20 * r4
            double r6 = java.lang.Math.exp(r6)
            double r6 = r6 * r8
            double r4 = r4 * r14
            double r4 = java.lang.Math.exp(r4)
            double r4 = r4 * r0
            double r4 = r4 + r6
            double r4 = -r4
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L101
            int r4 = (r0 > r31 ? 1 : (r0 == r31 ? 0 : -1))
            if (r4 <= 0) goto Lff
            int r4 = (r8 > r31 ? 1 : (r8 == r31 ? 0 : -1))
            if (r4 >= 0) goto Lff
            r12 = r31
        Lff:
            double r10 = -r10
            goto L10e
        L101:
            double r4 = r0 * r14
            double r4 = r4 * r14
            double r4 = -r4
            double r6 = r2 * r20
            double r4 = r4 / r6
            double r4 = java.lang.Math.log(r4)
            double r12 = r4 / r16
        L10e:
            double r4 = r20 * r12
            double r4 = java.lang.Math.exp(r4)
            double r4 = r4 * r2
            double r6 = r0 * r14
            double r16 = r14 * r12
            double r16 = java.lang.Math.exp(r16)
            double r16 = r16 * r6
            double r16 = r16 + r4
            double r4 = java.lang.Math.abs(r16)
            r16 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 >= 0) goto L130
            goto L242
        L130:
            r4 = r26
        L132:
            int r5 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r5 <= 0) goto L242
            r5 = 100
            if (r4 >= r5) goto L242
            int r4 = r4 + 1
            double r16 = r20 * r12
            double r18 = java.lang.Math.exp(r16)
            double r18 = r18 * r8
            double r24 = r14 * r12
            double r26 = java.lang.Math.exp(r24)
            double r26 = r26 * r0
            double r26 = r26 + r18
            double r26 = r26 + r10
            double r16 = java.lang.Math.exp(r16)
            double r16 = r16 * r2
            double r18 = java.lang.Math.exp(r24)
            double r18 = r18 * r6
            double r18 = r18 + r16
            double r26 = r26 / r18
            double r16 = r12 - r26
            double r12 = r12 - r16
            double r24 = java.lang.Math.abs(r12)
            r12 = r16
            goto L132
        L16b:
            r31 = r3
            int r0 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r0 >= 0) goto L186
            double r0 = r20 * r8
            double r6 = r6 - r0
            double r6 = r6 / r16
            double r8 = r8 * r8
            double r6 = r6 * r6
            double r6 = r6 + r8
            double r0 = java.lang.Math.sqrt(r6)
            double r10 = r10 / r0
            double r0 = java.lang.Math.log(r10)
            double r12 = r0 / r20
            goto L242
        L186:
            double r0 = r20 * r8
            double r6 = r6 - r0
            double r2 = r10 / r8
            double r2 = java.lang.Math.abs(r2)
            double r2 = java.lang.Math.log(r2)
            double r2 = r2 / r20
            double r4 = r10 / r6
            double r4 = java.lang.Math.abs(r4)
            double r4 = java.lang.Math.log(r4)
            r15 = r4
            r17 = r12
            r14 = r26
        L1a4:
            r12 = 6
            if (r14 >= r12) goto L1b6
            double r15 = r15 / r20
            double r12 = java.lang.Math.abs(r15)
            double r12 = java.lang.Math.log(r12)
            double r15 = r4 - r12
            int r14 = r14 + 1
            goto L1a4
        L1b6:
            double r4 = r15 / r20
            long r12 = java.lang.Double.doubleToRawLongBits(r2)
            long r12 = r12 & r29
            int r12 = (r12 > r27 ? 1 : (r12 == r27 ? 0 : -1))
            if (r12 >= 0) goto L1d1
            long r12 = java.lang.Double.doubleToRawLongBits(r4)
            long r12 = r12 & r29
            int r12 = (r12 > r27 ? 1 : (r12 == r27 ? 0 : -1))
            if (r12 >= 0) goto L1d2
            double r2 = java.lang.Math.max(r2, r4)
            goto L1d2
        L1d1:
            r2 = r4
        L1d2:
            double r4 = r0 + r6
            double r4 = -r4
            double r12 = r20 * r6
            double r4 = r4 / r12
            double r12 = r20 * r4
            double r14 = java.lang.Math.exp(r12)
            double r14 = r14 * r8
            double r27 = r6 * r4
            double r12 = java.lang.Math.exp(r12)
            double r12 = r12 * r27
            double r12 = r12 + r14
            boolean r14 = java.lang.Double.isNaN(r4)
            if (r14 != 0) goto L212
            int r14 = (r4 > r31 ? 1 : (r4 == r31 ? 0 : -1))
            if (r14 > 0) goto L1f3
            goto L212
        L1f3:
            int r4 = (r4 > r31 ? 1 : (r4 == r31 ? 0 : -1))
            if (r4 <= 0) goto L20b
            double r4 = -r12
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L20b
            int r4 = (r6 > r31 ? 1 : (r6 == r31 ? 0 : -1))
            if (r4 >= 0) goto L207
            int r4 = (r8 > r31 ? 1 : (r8 == r31 ? 0 : -1))
            if (r4 <= 0) goto L207
            r3 = r31
            goto L208
        L207:
            r3 = r2
        L208:
            double r10 = -r10
            r2 = r3
            goto L213
        L20b:
            double r12 = r17 / r20
            double r2 = -r12
            double r4 = r8 / r6
            double r2 = r2 - r4
            goto L213
        L212:
            double r10 = -r10
        L213:
            r12 = r2
            r2 = r26
        L216:
            int r3 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r3 <= 0) goto L242
            r5 = 100
            if (r2 >= r5) goto L242
            int r2 = r2 + 1
            double r3 = r6 * r12
            double r3 = r3 + r8
            double r14 = r20 * r12
            double r16 = java.lang.Math.exp(r14)
            double r16 = r16 * r3
            double r16 = r16 + r10
            r3 = 1
            double r3 = (double) r3
            double r3 = r3 + r14
            double r3 = r3 * r6
            double r3 = r3 + r0
            double r14 = java.lang.Math.exp(r14)
            double r14 = r14 * r3
            double r16 = r16 / r14
            double r3 = r12 - r16
            double r12 = r12 - r3
            double r24 = java.lang.Math.abs(r12)
            r12 = r3
            goto L216
        L242:
            r0 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r12 = r12 * r0
            long r0 = (long) r12
        L249:
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r2
            return r0
    }
}
