package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends W0.c {
    @Override // W0.c
    public final float[] a(float[] r12) {
            r11 = this;
            r11 = 0
            r0 = r12[r11]
            float[] r1 = W0.j.f24697e
            r2 = r1[r11]
            float r0 = r0 / r2
            r2 = 1
            r3 = r12[r2]
            r4 = r1[r2]
            float r3 = r3 / r4
            r4 = 2
            r5 = r12[r4]
            r1 = r1[r4]
            float r5 = r5 / r1
            r1 = 1007753895(0x3c111aa7, float:0.008856452)
            int r6 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r7 = 1041055179(0x3e0d3dcb, float:0.13793103)
            r8 = 1090072424(0x40f92f68, float:7.787037)
            if (r6 <= 0) goto L28
            double r9 = (double) r0
            double r9 = java.lang.Math.cbrt(r9)
            float r0 = (float) r9
            goto L2a
        L28:
            float r0 = r0 * r8
            float r0 = r0 + r7
        L2a:
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 <= 0) goto L35
            double r9 = (double) r3
            double r9 = java.lang.Math.cbrt(r9)
            float r3 = (float) r9
            goto L37
        L35:
            float r3 = r3 * r8
            float r3 = r3 + r7
        L37:
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 <= 0) goto L42
            double r5 = (double) r5
            double r5 = java.lang.Math.cbrt(r5)
            float r1 = (float) r5
            goto L45
        L42:
            float r5 = r5 * r8
            float r1 = r5 + r7
        L45:
            r5 = 1122500608(0x42e80000, float:116.0)
            float r5 = r5 * r3
            r6 = 1098907648(0x41800000, float:16.0)
            float r5 = r5 - r6
            r6 = 1140457472(0x43fa0000, float:500.0)
            float r0 = r0 - r3
            float r0 = r0 * r6
            r6 = 1128792064(0x43480000, float:200.0)
            float r3 = r3 - r1
            float r3 = r3 * r6
            r1 = 0
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 >= 0) goto L59
            r5 = r1
        L59:
            r1 = 1120403456(0x42c80000, float:100.0)
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 <= 0) goto L60
            r5 = r1
        L60:
            r12[r11] = r5
            r11 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r1 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r1 >= 0) goto L69
            r0 = r11
        L69:
            r1 = 1124073472(0x43000000, float:128.0)
            int r5 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r5 <= 0) goto L70
            r0 = r1
        L70:
            r12[r2] = r0
            int r0 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r0 >= 0) goto L77
            r3 = r11
        L77:
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 <= 0) goto L7c
            goto L7d
        L7c:
            r1 = r3
        L7d:
            r12[r4] = r1
            return r12
    }

    @Override // W0.c
    public final float b(int r1) {
            r0 = this;
            if (r1 != 0) goto L5
            r0 = 1120403456(0x42c80000, float:100.0)
            return r0
        L5:
            r0 = 1124073472(0x43000000, float:128.0)
            return r0
    }

    @Override // W0.c
    public final float c(int r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            r0 = -1023410176(0xffffffffc3000000, float:-128.0)
            return r0
    }

    @Override // W0.c
    public final long e(float r3, float r4, float r5) {
            r2 = this;
            r2 = 0
            int r5 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r5 >= 0) goto L6
            r3 = r2
        L6:
            r2 = 1120403456(0x42c80000, float:100.0)
            int r5 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r5 <= 0) goto Ld
            r3 = r2
        Ld:
            r2 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 >= 0) goto L14
            r4 = r2
        L14:
            r2 = 1124073472(0x43000000, float:128.0)
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 <= 0) goto L1b
            r4 = r2
        L1b:
            r2 = 1098907648(0x41800000, float:16.0)
            float r3 = r3 + r2
            r2 = 1122500608(0x42e80000, float:116.0)
            float r3 = r3 / r2
            r2 = 990057071(0x3b03126f, float:0.002)
            float r4 = r4 * r2
            float r4 = r4 + r3
            r2 = 1045683377(0x3e53dcb1, float:0.20689656)
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r0 = 1041055179(0x3e0d3dcb, float:0.13793103)
            r1 = 1040416807(0x3e038027, float:0.12841855)
            if (r5 <= 0) goto L37
            float r5 = r4 * r4
            float r5 = r5 * r4
            goto L3a
        L37:
            float r4 = r4 - r0
            float r5 = r4 * r1
        L3a:
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 <= 0) goto L42
            float r2 = r3 * r3
            float r2 = r2 * r3
            goto L45
        L42:
            float r3 = r3 - r0
            float r2 = r3 * r1
        L45:
            float[] r3 = W0.j.f24697e
            r4 = 0
            r4 = r3[r4]
            float r5 = r5 * r4
            r4 = 1
            r3 = r3[r4]
            float r2 = r2 * r3
            int r3 = java.lang.Float.floatToRawIntBits(r5)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r0 = (long) r2
            r2 = 32
            long r2 = r3 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            return r2
    }

    @Override // W0.c
    public final float[] f(float[] r10) {
            r9 = this;
            r9 = 0
            r0 = r10[r9]
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto L9
            r0 = r1
        L9:
            r1 = 1120403456(0x42c80000, float:100.0)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L10
            r0 = r1
        L10:
            r10[r9] = r0
            r1 = 1
            r2 = r10[r1]
            r3 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 >= 0) goto L1c
            r2 = r3
        L1c:
            r4 = 1124073472(0x43000000, float:128.0)
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 <= 0) goto L23
            r2 = r4
        L23:
            r10[r1] = r2
            r5 = 2
            r6 = r10[r5]
            int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r7 >= 0) goto L2d
            goto L2e
        L2d:
            r3 = r6
        L2e:
            int r6 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r6 <= 0) goto L33
            goto L34
        L33:
            r4 = r3
        L34:
            r10[r5] = r4
            r3 = 1098907648(0x41800000, float:16.0)
            float r0 = r0 + r3
            r3 = 1122500608(0x42e80000, float:116.0)
            float r0 = r0 / r3
            r3 = 990057071(0x3b03126f, float:0.002)
            float r2 = r2 * r3
            float r2 = r2 + r0
            r3 = 1000593162(0x3ba3d70a, float:0.005)
            float r4 = r4 * r3
            float r3 = r0 - r4
            r4 = 1045683377(0x3e53dcb1, float:0.20689656)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r7 = 1041055179(0x3e0d3dcb, float:0.13793103)
            r8 = 1040416807(0x3e038027, float:0.12841855)
            if (r6 <= 0) goto L58
            float r6 = r2 * r2
            float r6 = r6 * r2
            goto L5b
        L58:
            float r2 = r2 - r7
            float r6 = r2 * r8
        L5b:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L63
            float r2 = r0 * r0
            float r2 = r2 * r0
            goto L66
        L63:
            float r0 = r0 - r7
            float r2 = r0 * r8
        L66:
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 <= 0) goto L6e
            float r0 = r3 * r3
            float r0 = r0 * r3
            goto L71
        L6e:
            float r3 = r3 - r7
            float r0 = r3 * r8
        L71:
            float[] r3 = W0.j.f24697e
            r4 = r3[r9]
            float r6 = r6 * r4
            r10[r9] = r6
            r9 = r3[r1]
            float r2 = r2 * r9
            r10[r1] = r2
            r9 = r3[r5]
            float r0 = r0 * r9
            r10[r5] = r0
            return r10
    }

    @Override // W0.c
    public final float g(float r1, float r2, float r3) {
            r0 = this;
            r0 = 0
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 >= 0) goto L6
            r1 = r0
        L6:
            r0 = 1120403456(0x42c80000, float:100.0)
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto Ld
            r1 = r0
        Ld:
            r0 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 >= 0) goto L14
            r3 = r0
        L14:
            r0 = 1124073472(0x43000000, float:128.0)
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 <= 0) goto L1b
            r3 = r0
        L1b:
            r0 = 1098907648(0x41800000, float:16.0)
            float r1 = r1 + r0
            r0 = 1122500608(0x42e80000, float:116.0)
            float r1 = r1 / r0
            r0 = 1000593162(0x3ba3d70a, float:0.005)
            float r3 = r3 * r0
            float r1 = r1 - r3
            r0 = 1045683377(0x3e53dcb1, float:0.20689656)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L31
            float r0 = r1 * r1
            float r0 = r0 * r1
            goto L39
        L31:
            r0 = 1041055179(0x3e0d3dcb, float:0.13793103)
            float r1 = r1 - r0
            r0 = 1040416807(0x3e038027, float:0.12841855)
            float r0 = r0 * r1
        L39:
            float[] r1 = W0.j.f24697e
            r2 = 2
            r1 = r1[r2]
            float r0 = r0 * r1
            return r0
    }

    @Override // W0.c
    public final long h(float r6, float r7, float r8, float r9, W0.c r10) {
            r5 = this;
            float[] r5 = W0.j.f24697e
            r0 = 0
            r0 = r5[r0]
            float r6 = r6 / r0
            r0 = 1
            r0 = r5[r0]
            float r7 = r7 / r0
            r0 = 2
            r5 = r5[r0]
            float r8 = r8 / r5
            r5 = 1007753895(0x3c111aa7, float:0.008856452)
            int r0 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            r1 = 1041055179(0x3e0d3dcb, float:0.13793103)
            r2 = 1090072424(0x40f92f68, float:7.787037)
            if (r0 <= 0) goto L22
            double r3 = (double) r6
            double r3 = java.lang.Math.cbrt(r3)
            float r6 = (float) r3
            goto L24
        L22:
            float r6 = r6 * r2
            float r6 = r6 + r1
        L24:
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 <= 0) goto L2f
            double r3 = (double) r7
            double r3 = java.lang.Math.cbrt(r3)
            float r7 = (float) r3
            goto L31
        L2f:
            float r7 = r7 * r2
            float r7 = r7 + r1
        L31:
            int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r5 <= 0) goto L3c
            double r0 = (double) r8
            double r0 = java.lang.Math.cbrt(r0)
            float r5 = (float) r0
            goto L3f
        L3c:
            float r8 = r8 * r2
            float r5 = r8 + r1
        L3f:
            r8 = 1122500608(0x42e80000, float:116.0)
            float r8 = r8 * r7
            r0 = 1098907648(0x41800000, float:16.0)
            float r8 = r8 - r0
            r0 = 1140457472(0x43fa0000, float:500.0)
            float r6 = r6 - r7
            float r6 = r6 * r0
            r0 = 1128792064(0x43480000, float:200.0)
            float r7 = r7 - r5
            float r7 = r7 * r0
            r5 = 0
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 >= 0) goto L53
            r8 = r5
        L53:
            r5 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 <= 0) goto L5a
            r8 = r5
        L5a:
            r5 = -1023410176(0xffffffffc3000000, float:-128.0)
            int r0 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r0 >= 0) goto L61
            r6 = r5
        L61:
            r0 = 1124073472(0x43000000, float:128.0)
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 <= 0) goto L68
            r6 = r0
        L68:
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 >= 0) goto L6d
            r7 = r5
        L6d:
            int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r5 <= 0) goto L72
            goto L73
        L72:
            r0 = r7
        L73:
            long r5 = F3.m.b(r8, r6, r0, r9, r10)
            return r5
    }
}
