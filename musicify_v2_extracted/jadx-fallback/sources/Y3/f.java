package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static java.util.ArrayList<Y3.e.a> a(C3.K r30) {
            r0 = r30
            int r1 = r0.A()
            r2 = 0
            if (r1 == 0) goto Ld
        L9:
            r20 = r2
            goto L1bc
        Ld:
            r1 = 7
            r0.O(r1)
            int r3 = r0.m()
            r4 = 1684433976(0x64666c38, float:1.7002196E22)
            r5 = 1
            if (r3 != r4) goto L39
            C3.K r3 = new C3.K
            r3.<init>()
            java.util.zip.Inflater r4 = new java.util.zip.Inflater
            r4.<init>(r5)
            boolean r0 = C3.d0.G(r0, r3, r4)     // Catch: java.lang.Throwable -> L34
            if (r0 != 0) goto L2f
            r4.end()
            return r2
        L2f:
            r4.end()
            r0 = r3
            goto L3f
        L34:
            r0 = move-exception
            r4.end()
            throw r0
        L39:
            r4 = 1918990112(0x72617720, float:4.465801E30)
            if (r3 == r4) goto L3f
            goto L9
        L3f:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r0.f1639b
            int r6 = r0.f1640c
        L48:
            if (r4 >= r6) goto L1bd
            int r7 = r0.m()
            int r7 = r7 + r4
            if (r7 <= r4) goto L9
            if (r7 <= r6) goto L54
            goto L9
        L54:
            int r4 = r0.m()
            r8 = 1835365224(0x6d657368, float:4.438224E27)
            if (r4 != r8) goto L1a6
            int r4 = r0.m()
            r8 = 10000(0x2710, float:1.4013E-41)
            if (r4 <= r8) goto L70
        L65:
            r16 = r1
            r1 = r2
            r20 = r1
            r17 = r5
            r24 = r6
            goto L19f
        L70:
            float[] r8 = new float[r4]
            r10 = 0
        L73:
            if (r10 >= r4) goto L82
            int r11 = r0.m()
            float r11 = java.lang.Float.intBitsToFloat(r11)
            r8[r10] = r11
            int r10 = r10 + 1
            goto L73
        L82:
            int r10 = r0.m()
            r11 = 32000(0x7d00, float:4.4842E-41)
            if (r10 <= r11) goto L8b
            goto L65
        L8b:
            r11 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r13 = java.lang.Math.log(r11)
            r16 = r1
            r15 = r2
            double r1 = (double) r4
            double r1 = r1 * r11
            double r1 = java.lang.Math.log(r1)
            double r1 = r1 / r13
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            C3.I r2 = new C3.I
            r17 = r5
            byte[] r5 = r0.f1638a
            int r9 = r5.length
            r2.<init>(r5, r9)
            int r5 = r0.f1639b
            r9 = 8
            int r5 = r5 * r9
            r2.m(r5)
            int r5 = r10 * 5
            float[] r5 = new float[r5]
            r18 = r11
            r11 = 5
            int[] r12 = new int[r11]
            r20 = r15
            r15 = 0
            r21 = 0
        Lc0:
            if (r15 >= r10) goto Lf3
            r9 = 0
        Lc3:
            if (r9 >= r11) goto Led
            r22 = r12[r9]
            int r23 = r2.g(r1)
            int r24 = r23 >> 1
            r11 = r23 & 1
            int r11 = -r11
            r11 = r24 ^ r11
            int r11 = r11 + r22
            if (r11 >= r4) goto Le7
            if (r11 >= 0) goto Ld9
            goto Le7
        Ld9:
            int r22 = r21 + 1
            r23 = r8[r11]
            r5[r21] = r23
            r12[r9] = r11
            int r9 = r9 + 1
            r21 = r22
            r11 = 5
            goto Lc3
        Le7:
            r24 = r6
        Le9:
            r1 = r20
            goto L19f
        Led:
            int r15 = r15 + 1
            r9 = 8
            r11 = 5
            goto Lc0
        Lf3:
            int r1 = r2.e()
            int r1 = r1 + 7
            r1 = r1 & (-8)
            r2.m(r1)
            r1 = 32
            int r4 = r2.g(r1)
            Y3.e$b[] r8 = new Y3.e.b[r4]
            r9 = 0
        L107:
            if (r9 >= r4) goto L198
            r11 = 8
            int r12 = r2.g(r11)
            int r15 = r2.g(r11)
            int r11 = r2.g(r1)
            r1 = 128000(0x1f400, float:1.79366E-40)
            if (r11 <= r1) goto L11d
            goto Le7
        L11d:
            r22 = r4
            r1 = r5
            double r4 = (double) r10
            double r4 = r4 * r18
            double r4 = java.lang.Math.log(r4)
            double r4 = r4 / r13
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            int r5 = r11 * 3
            float[] r5 = new float[r5]
            r23 = r1
            int r1 = r11 * 2
            float[] r1 = new float[r1]
            r24 = r6
            r6 = 0
            r25 = 0
        L13c:
            if (r6 >= r11) goto L181
            int r26 = r2.g(r4)
            int r27 = r26 >> 1
            r28 = r2
            r2 = r26 & 1
            int r2 = -r2
            r2 = r27 ^ r2
            int r2 = r2 + r25
            if (r2 < 0) goto Le9
            if (r2 < r10) goto L152
            goto Le9
        L152:
            int r25 = r6 * 3
            int r26 = r2 * 5
            r27 = r23[r26]
            r5[r25] = r27
            int r27 = r25 + 1
            int r29 = r26 + 1
            r29 = r23[r29]
            r5[r27] = r29
            int r25 = r25 + 2
            int r27 = r26 + 2
            r27 = r23[r27]
            r5[r25] = r27
            int r25 = r6 * 2
            int r27 = r26 + 3
            r27 = r23[r27]
            r1[r25] = r27
            int r25 = r25 + 1
            int r26 = r26 + 4
            r26 = r23[r26]
            r1[r25] = r26
            int r6 = r6 + 1
            r25 = r2
            r2 = r28
            goto L13c
        L181:
            r28 = r2
            Y3.e$b r2 = new Y3.e$b
            r2.<init>(r12, r5, r1, r15)
            r8[r9] = r2
            int r9 = r9 + 1
            r4 = r22
            r5 = r23
            r6 = r24
            r2 = r28
            r1 = 32
            goto L107
        L198:
            r24 = r6
            Y3.e$a r1 = new Y3.e$a
            r1.<init>(r8)
        L19f:
            if (r1 != 0) goto L1a2
            goto L1bc
        L1a2:
            r3.add(r1)
            goto L1ae
        L1a6:
            r16 = r1
            r20 = r2
            r17 = r5
            r24 = r6
        L1ae:
            r0.N(r7)
            r4 = r7
            r1 = r16
            r5 = r17
            r2 = r20
            r6 = r24
            goto L48
        L1bc:
            return r20
        L1bd:
            return r3
    }
}
