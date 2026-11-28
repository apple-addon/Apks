package p406th;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b extends Ee.f {
    public final java.lang.Object c(java.lang.String r17) throws p406th.f {
            r16 = this;
            java.lang.String r0 = "String argument cannot be null"
            r1 = r17
            E1.M.n(r1, r0)
            char[] r0 = r1.toCharArray()
            r1 = r16
            java.lang.Object r1 = r1.f3372a
            th.a r1 = (p406th.a) r1
            r1.getClass()
            r2 = 0
            if (r0 == 0) goto L19
            int r3 = r0.length
            goto L1a
        L19:
            r3 = r2
        L1a:
            if (r3 != 0) goto L1f
            byte[] r0 = new byte[r2]
            return r0
        L1f:
            int r4 = r3 + (-1)
            r5 = r2
        L22:
            int[] r6 = r1.f76292c
            if (r5 >= r4) goto L2f
            char r7 = r0[r5]
            r7 = r6[r7]
            if (r7 >= 0) goto L2f
            int r5 = r5 + 1
            goto L22
        L2f:
            if (r4 <= 0) goto L3a
            char r7 = r0[r4]
            r7 = r6[r7]
            if (r7 >= 0) goto L3a
            int r4 = r4 + (-1)
            goto L2f
        L3a:
            char r6 = r0[r4]
            r7 = 1
            r8 = 61
            if (r6 != r8) goto L4b
            int r6 = r4 + (-1)
            char r6 = r0[r6]
            if (r6 != r8) goto L49
            r6 = 2
            goto L4c
        L49:
            r6 = r7
            goto L4c
        L4b:
            r6 = r2
        L4c:
            int r8 = r4 - r5
            int r8 = r8 + r7
            r9 = 76
            if (r3 <= r9) goto L5f
            char r3 = r0[r9]
            r9 = 13
            if (r3 != r9) goto L5c
            int r3 = r8 / 78
            goto L5d
        L5c:
            r3 = r2
        L5d:
            int r3 = r3 << r7
            goto L60
        L5f:
            r3 = r2
        L60:
            int r8 = r8 - r3
            int r8 = r8 * 6
            int r8 = r8 >> 3
            int r8 = r8 - r6
            byte[] r9 = new byte[r8]
            int r10 = r8 / 3
            int r10 = r10 * 3
            r11 = r2
            r12 = r11
        L6e:
            if (r11 >= r10) goto Lbf
            int r13 = r5 + 1
            char r14 = r0[r5]
            int r14 = r1.a(r14)
            int r14 = r14 << 18
            int r15 = r5 + 2
            char r13 = r0[r13]
            int r13 = r1.a(r13)
            int r13 = r13 << 12
            r13 = r13 | r14
            int r14 = r5 + 3
            char r15 = r0[r15]
            int r15 = r1.a(r15)
            int r15 = r15 << 6
            r13 = r13 | r15
            int r15 = r5 + 4
            char r14 = r0[r14]
            int r14 = r1.a(r14)
            r13 = r13 | r14
            int r14 = r11 + 1
            int r2 = r13 >> 16
            byte r2 = (byte) r2
            r9[r11] = r2
            int r2 = r11 + 2
            r17 = r7
            int r7 = r13 >> 8
            byte r7 = (byte) r7
            r9[r14] = r7
            int r11 = r11 + 3
            byte r7 = (byte) r13
            r9[r2] = r7
            if (r3 <= 0) goto Lba
            int r12 = r12 + 1
            r2 = 19
            if (r12 != r2) goto Lba
            int r5 = r5 + 6
            r12 = 0
            goto Lbb
        Lba:
            r5 = r15
        Lbb:
            r7 = r17
            r2 = 0
            goto L6e
        Lbf:
            r17 = r7
            if (r11 >= r8) goto Lea
            r2 = 0
            r3 = 0
        Lc5:
            int r7 = r4 - r6
            if (r5 > r7) goto Ldb
            int r7 = r5 + 1
            char r5 = r0[r5]
            int r5 = r1.a(r5)
            int r10 = r3 * 6
            int r10 = 18 - r10
            int r5 = r5 << r10
            r2 = r2 | r5
            int r3 = r3 + 1
            r5 = r7
            goto Lc5
        Ldb:
            r0 = 16
        Ldd:
            if (r11 >= r8) goto Lea
            int r1 = r11 + 1
            int r3 = r2 >> r0
            byte r3 = (byte) r3
            r9[r11] = r3
            int r0 = r0 + (-8)
            r11 = r1
            goto Ldd
        Lea:
            return r9
    }
}
