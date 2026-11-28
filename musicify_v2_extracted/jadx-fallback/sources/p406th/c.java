package p406th;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Ee.f implements p406th.g {
    @Override // p406th.g
    public final java.lang.Object a(java.lang.Object r19) throws p406th.i {
            r18 = this;
            r0 = r19
            byte[] r0 = (byte[]) r0
            java.lang.String r1 = "byte array argument cannot be null"
            E1.M.n(r0, r1)
            r1 = r18
            java.lang.Object r1 = r1.f3372a
            th.a r1 = (p406th.a) r1
            r1.getClass()
            java.lang.String r2 = new java.lang.String
            int r3 = r0.length
            r4 = 0
            if (r3 != 0) goto L1c
            char[] r0 = new char[r4]
            goto Lc1
        L1c:
            int r5 = r3 / 3
            int r5 = r5 * 3
            int r6 = r3 - r5
            r7 = 1
            int r3 = r3 - r7
            int r8 = r3 / 3
            int r8 = r8 + r7
            r9 = 2
            int r8 = r8 << r9
            if (r6 != r9) goto L2d
            r10 = r7
            goto L32
        L2d:
            if (r6 != r7) goto L31
            r10 = r9
            goto L32
        L31:
            r10 = r4
        L32:
            boolean r11 = r1.f76290a
            if (r11 == 0) goto L39
            int r10 = r8 - r10
            goto L3a
        L39:
            r10 = r8
        L3a:
            char[] r10 = new char[r10]
            r12 = r4
            r13 = r12
        L3e:
            char[] r14 = r1.f76291b
            if (r12 >= r5) goto L82
            int r15 = r12 + 1
            r4 = r0[r12]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 16
            int r16 = r12 + 2
            r15 = r0[r15]
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r15 = r15 << 8
            r4 = r4 | r15
            int r12 = r12 + 3
            r15 = r0[r16]
            r15 = r15 & 255(0xff, float:3.57E-43)
            r4 = r4 | r15
            int r15 = r13 + 1
            int r16 = r4 >>> 18
            r16 = r16 & 63
            char r16 = r14[r16]
            r10[r13] = r16
            int r16 = r13 + 2
            int r17 = r4 >>> 12
            r17 = r17 & 63
            char r17 = r14[r17]
            r10[r15] = r17
            int r15 = r13 + 3
            int r17 = r4 >>> 6
            r17 = r17 & 63
            char r17 = r14[r17]
            r10[r16] = r17
            int r13 = r13 + 4
            r4 = r4 & 63
            char r4 = r14[r4]
            r10[r15] = r4
            r4 = 0
            goto L3e
        L82:
            if (r6 <= 0) goto Lc0
            r1 = r0[r5]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 10
            if (r6 != r9) goto L93
            r0 = r0[r3]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r4 = r0 << 2
            goto L94
        L93:
            r4 = 0
        L94:
            r0 = r1 | r4
            int r1 = r8 + (-4)
            int r3 = r0 >> 12
            char r3 = r14[r3]
            r10[r1] = r3
            int r1 = r8 + (-3)
            int r3 = r0 >>> 6
            r3 = r3 & 63
            char r3 = r14[r3]
            r10[r1] = r3
            r1 = 61
            if (r6 != r9) goto Lb5
            int r3 = r8 + (-2)
            r0 = r0 & 63
            char r0 = r14[r0]
            r10[r3] = r0
            goto Lbb
        Lb5:
            if (r11 != 0) goto Lbb
            int r0 = r8 + (-2)
            r10[r0] = r1
        Lbb:
            if (r11 != 0) goto Lc0
            int r8 = r8 - r7
            r10[r8] = r1
        Lc0:
            r0 = r10
        Lc1:
            r2.<init>(r0)
            return r2
    }
}
