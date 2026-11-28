package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f28121a;
    }

    public static boolean a(C3.K r21, Z3.v r22, int r23, Z3.s.a r24) {
            r0 = r21
            r1 = r22
            r2 = 10
            r3 = 1
            int r4 = r0.f1639b
            long r5 = r0.C()
            r7 = 16
            long r7 = r5 >>> r7
            r9 = r23
            long r9 = (long) r9
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L1b
            goto L11f
        L1b:
            r11 = 1
            long r7 = r7 & r11
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 != 0) goto L24
            r7 = r3
            goto L25
        L24:
            r7 = r10
        L25:
            r8 = 12
            long r13 = r5 >> r8
            r15 = 15
            long r13 = r13 & r15
            int r9 = (int) r13
            r13 = 8
            long r13 = r5 >> r13
            long r13 = r13 & r15
            int r13 = (int) r13
            r14 = 4
            long r17 = r5 >> r14
            long r14 = r17 & r15
            int r14 = (int) r14
            long r15 = r5 >> r3
            r17 = 7
            r19 = r3
            r20 = r4
            long r3 = r15 & r17
            int r3 = (int) r3
            long r4 = r5 & r11
            int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r4 != 0) goto L4d
            r4 = r19
            goto L4e
        L4d:
            r4 = r10
        L4e:
            r5 = 2
            r6 = 7
            if (r14 > r6) goto L59
            int r11 = r1.f28130g
            int r11 = r11 + (-1)
            if (r14 != r11) goto L11f
            goto L5f
        L59:
            if (r14 > r2) goto L11f
            int r11 = r1.f28130g
            if (r11 != r5) goto L11f
        L5f:
            if (r3 != 0) goto L62
            goto L66
        L62:
            int r11 = r1.f28132i
            if (r3 != r11) goto L11f
        L66:
            if (r4 != 0) goto L11f
            long r3 = r0.I()     // Catch: java.lang.NumberFormatException -> L11f
            if (r7 == 0) goto L6f
            goto L73
        L6f:
            int r7 = r1.f28125b
            long r11 = (long) r7
            long r3 = r3 * r11
        L73:
            long r11 = r1.f28133j
            r14 = 0
            int r7 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r7 == 0) goto L81
            int r7 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r7 <= 0) goto L81
            goto L11f
        L81:
            r7 = r24
            r7.f28121a = r3
            int r7 = b(r9, r0)
            long r11 = r1.f28133j
            int r9 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r9 == 0) goto L98
            long r14 = (long) r7
            long r3 = r3 + r14
            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r3 < 0) goto L96
            goto L98
        L96:
            r3 = r10
            goto L9a
        L98:
            r3 = r19
        L9a:
            r4 = -1
            if (r7 == r4) goto L11f
            if (r3 != 0) goto La3
            int r3 = r1.f28124a
            if (r7 < r3) goto L11f
        La3:
            int r3 = r1.f28125b
            if (r7 > r3) goto L11f
            if (r13 != 0) goto Laa
            goto Lcd
        Laa:
            r3 = 11
            if (r13 > r3) goto Lb3
            int r1 = r1.f28129f
            if (r13 != r1) goto L11f
            goto Lcd
        Lb3:
            int r1 = r1.f28128e
            if (r13 != r8) goto Lc0
            int r2 = r0.A()
            int r2 = r2 * 1000
            if (r2 != r1) goto L11f
            goto Lcd
        Lc0:
            r3 = 14
            if (r13 > r3) goto L11f
            int r4 = r0.H()
            if (r13 != r3) goto Lcb
            int r4 = r4 * r2
        Lcb:
            if (r4 != r1) goto L11f
        Lcd:
            int r1 = r0.A()
            int r2 = r0.f1639b
            byte[] r3 = r0.f1638a
            int r2 = r2 + (-1)
            int r4 = C3.d0.f1720a
            r7 = r10
            r4 = r20
        Ldc:
            if (r4 >= r2) goto Lea
            r8 = r3[r4]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r7 = r7 ^ r8
            int[] r8 = C3.d0.f1734p
            r7 = r8[r7]
            int r4 = r4 + 1
            goto Ldc
        Lea:
            if (r1 != r7) goto L11f
            int r1 = r0.a()
            if (r1 != 0) goto Lf3
            goto L11e
        Lf3:
            int r0 = r0.j()
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto Lfc
            goto L11f
        Lfc:
            r0 = r0 & 126(0x7e, float:1.77E-43)
            int r0 = r0 >> 1
            if (r0 < r5) goto L104
            if (r0 <= r6) goto L10c
        L104:
            r1 = 13
            if (r0 < r1) goto L11e
            r1 = 31
            if (r0 > r1) goto L11e
        L10c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Ignoring frame where first subframe has a reserved type: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            C3.C1005x.f(r0)
            return r10
        L11e:
            return r19
        L11f:
            return r10
    }

    public static int b(int r0, C3.K r1) {
            switch(r0) {
                case 1: goto L21;
                case 2: goto L1a;
                case 3: goto L1a;
                case 4: goto L1a;
                case 5: goto L1a;
                case 6: goto L13;
                case 7: goto Lc;
                case 8: goto L5;
                case 9: goto L5;
                case 10: goto L5;
                case 11: goto L5;
                case 12: goto L5;
                case 13: goto L5;
                case 14: goto L5;
                case 15: goto L5;
                default: goto L3;
            }
        L3:
            r0 = -1
            return r0
        L5:
            int r0 = r0 + (-8)
            r1 = 256(0x100, float:3.59E-43)
            int r0 = r1 << r0
            return r0
        Lc:
            int r0 = r1.H()
            int r0 = r0 + 1
            return r0
        L13:
            int r0 = r1.A()
            int r0 = r0 + 1
            return r0
        L1a:
            int r0 = r0 + (-2)
            r1 = 576(0x240, float:8.07E-43)
            int r0 = r1 << r0
            return r0
        L21:
            r0 = 192(0xc0, float:2.69E-43)
            return r0
    }
}
