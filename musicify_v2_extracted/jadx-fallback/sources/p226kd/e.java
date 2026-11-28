package p226kd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p226kd.b {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final char[] f62847U = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public char[] f62848H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f62849L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f62850M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f62851Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public char[] f62852T;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.io.Writer f62853x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final char f62854y;

    static {
            char[] r0 = p205jd.a.f61092a
            java.lang.Object r0 = r0.clone()
            char[] r0 = (char[]) r0
            p226kd.e.f62847U = r0
            return
    }

    public e(p174i2.a r3, int r4, p303od.p r5, java.io.Writer r6) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            r4 = 34
            r2.f62854y = r4
            r2.f62853x = r6
            java.lang.Object r4 = r3.f59554d
            char[] r4 = (char[]) r4
            if (r4 != 0) goto L34
            java.lang.Object r4 = r3.f59551a
            nd.a r4 = (p282nd.a) r4
            int[] r5 = p282nd.a.f65857d
            r6 = 1
            r5 = r5[r6]
            if (r5 <= 0) goto L1b
            goto L1c
        L1b:
            r5 = 0
        L1c:
            char[][] r4 = r4.f65859b
            r0 = r4[r6]
            if (r0 == 0) goto L2a
            int r1 = r0.length
            if (r1 >= r5) goto L26
            goto L2a
        L26:
            r5 = 0
            r4[r6] = r5
            goto L2c
        L2a:
            char[] r0 = new char[r5]
        L2c:
            r3.f59554d = r0
            r2.f62848H = r0
            int r3 = r0.length
            r2.f62851Q = r3
            return
        L34:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Trying to call same allocXxx() method second time"
            r2.<init>(r3)
            throw r2
    }

    public static int V0(Bd.f r3, byte[] r4, int r5, int r6, int r7) throws java.io.IOException {
            r0 = 0
        L1:
            if (r5 >= r6) goto Le
            int r1 = r0 + 1
            int r2 = r5 + 1
            r5 = r4[r5]
            r4[r0] = r5
            r0 = r1
            r5 = r2
            goto L1
        Le:
            int r5 = r4.length
            int r5 = java.lang.Math.min(r7, r5)
        L13:
            int r6 = r5 - r0
            if (r6 != 0) goto L18
            goto L1e
        L18:
            int r6 = r3.read(r4, r0, r6)
            if (r6 >= 0) goto L1f
        L1e:
            return r0
        L1f:
            int r0 = r0 + r6
            r6 = 3
            if (r0 < r6) goto L13
            return r0
    }

    @Override // com.fasterxml.jackson.core.f
    public final void C(short r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "write a number"
            r4.L0(r0)
            boolean r0 = r4.f59780c
            int r1 = r4.f62851Q
            if (r0 == 0) goto L2d
            int r0 = r4.f62850M
            int r0 = r0 + 8
            if (r0 < r1) goto L14
            r4.S0()
        L14:
            char[] r0 = r4.f62848H
            int r1 = r4.f62850M
            int r2 = r1 + 1
            r4.f62850M = r2
            char r3 = r4.f62854y
            r0[r1] = r3
            int r5 = p205jd.d.h(r0, r5, r2)
            char[] r0 = r4.f62848H
            int r1 = r5 + 1
            r4.f62850M = r1
            r0[r5] = r3
            return
        L2d:
            int r0 = r4.f62850M
            int r0 = r0 + 6
            if (r0 < r1) goto L36
            r4.S0()
        L36:
            char[] r0 = r4.f62848H
            int r1 = r4.f62850M
            int r5 = p205jd.d.h(r0, r5, r1)
            r4.f62850M = r5
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void G(char r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f62850M
            int r1 = r3.f62851Q
            if (r0 < r1) goto L9
            r3.S0()
        L9:
            char[] r0 = r3.f62848H
            int r1 = r3.f62850M
            int r2 = r1 + 1
            r3.f62850M = r2
            r0[r1] = r4
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void L(java.lang.String r7) throws java.io.IOException {
            r6 = this;
            int r0 = r7.length()
            int r1 = r6.f62850M
            int r2 = r6.f62851Q
            int r1 = r2 - r1
            if (r1 != 0) goto L13
            r6.S0()
            int r1 = r6.f62850M
            int r1 = r2 - r1
        L13:
            r3 = 0
            if (r1 < r0) goto L23
            char[] r1 = r6.f62848H
            int r2 = r6.f62850M
            r7.getChars(r3, r0, r1, r2)
            int r7 = r6.f62850M
            int r7 = r7 + r0
            r6.f62850M = r7
            return
        L23:
            int r0 = r6.f62850M
            int r1 = r2 - r0
            char[] r4 = r6.f62848H
            r7.getChars(r3, r1, r4, r0)
            int r0 = r6.f62850M
            int r0 = r0 + r1
            r6.f62850M = r0
            r6.S0()
            int r0 = r7.length()
            int r0 = r0 - r1
        L39:
            if (r0 <= r2) goto L4c
            int r4 = r1 + r2
            char[] r5 = r6.f62848H
            r7.getChars(r1, r4, r5, r3)
            r6.f62849L = r3
            r6.f62850M = r2
            r6.S0()
            int r0 = r0 - r2
            r1 = r4
            goto L39
        L4c:
            int r2 = r1 + r0
            char[] r4 = r6.f62848H
            r7.getChars(r1, r2, r4, r3)
            r6.f62849L = r3
            r6.f62850M = r0
            return
    }

    @Override // p185id.a
    public final void L0(java.lang.String r4) throws java.io.IOException {
            r3 = this;
            kd.c r0 = r3.f59781d
            int r0 = r0.e()
            com.fasterxml.jackson.core.m r1 = r3.f52471a
            if (r1 == 0) goto Le
            r3.O0(r0, r4)
            return
        Le:
            r1 = 1
            if (r0 == r1) goto L2d
            r1 = 2
            if (r0 == r1) goto L2a
            r1 = 3
            if (r0 == r1) goto L20
            r1 = 5
            if (r0 == r1) goto L1b
            goto L29
        L1b:
            r3.N0(r4)
            r3 = 0
            throw r3
        L20:
            jd.e r4 = r3.f62826j
            if (r4 == 0) goto L29
            java.lang.String r4 = r4.f61106a
            r3.L(r4)
        L29:
            return
        L2a:
            r4 = 58
            goto L2f
        L2d:
            r4 = 44
        L2f:
            int r0 = r3.f62850M
            int r1 = r3.f62851Q
            if (r0 < r1) goto L38
            r3.S0()
        L38:
            char[] r0 = r3.f62848H
            int r1 = r3.f62850M
            int r2 = r1 + 1
            r3.f62850M = r2
            r0[r1] = r4
            return
    }

    public final char[] Q0() {
            r5 = this;
            r0 = 14
            char[] r0 = new char[r0]
            r1 = 0
            r2 = 92
            r0[r1] = r2
            r1 = 2
            r0[r1] = r2
            r1 = 3
            r3 = 117(0x75, float:1.64E-43)
            r0[r1] = r3
            r1 = 4
            r4 = 48
            r0[r1] = r4
            r1 = 5
            r0[r1] = r4
            r1 = 8
            r0[r1] = r2
            r1 = 9
            r0[r1] = r3
            r5.f62852T = r0
            return r0
    }

    public final void R0(char r7, int r8) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r6 = this;
            int r0 = r6.f62851Q
            r1 = 92
            if (r8 < 0) goto L21
            int r7 = r6.f62850M
            int r7 = r7 + 2
            if (r7 <= r0) goto Lf
            r6.S0()
        Lf:
            char[] r7 = r6.f62848H
            int r0 = r6.f62850M
            int r2 = r0 + 1
            r6.f62850M = r2
            r7[r0] = r1
            int r0 = r0 + 2
            r6.f62850M = r0
            char r6 = (char) r8
            r7[r2] = r6
            return
        L21:
            r2 = -2
            if (r8 == r2) goto L76
            int r8 = r6.f62850M
            int r8 = r8 + 5
            if (r8 < r0) goto L2d
            r6.S0()
        L2d:
            int r8 = r6.f62850M
            char[] r0 = r6.f62848H
            int r2 = r8 + 1
            r0[r8] = r1
            int r1 = r8 + 2
            r3 = 117(0x75, float:1.64E-43)
            r0[r2] = r3
            r2 = 255(0xff, float:3.57E-43)
            char[] r3 = p226kd.e.f62847U
            if (r7 <= r2) goto L59
            int r2 = r7 >> 8
            r4 = r2 & 255(0xff, float:3.57E-43)
            int r5 = r8 + 3
            int r4 = r4 >> 4
            char r4 = r3[r4]
            r0[r1] = r4
            int r8 = r8 + 4
            r1 = r2 & 15
            char r1 = r3[r1]
            r0[r5] = r1
            r7 = r7 & 255(0xff, float:3.57E-43)
            char r7 = (char) r7
            goto L63
        L59:
            int r2 = r8 + 3
            r4 = 48
            r0[r1] = r4
            int r8 = r8 + 4
            r0[r2] = r4
        L63:
            int r1 = r8 + 1
            int r2 = r7 >> 4
            char r2 = r3[r2]
            r0[r8] = r2
            int r8 = r8 + 2
            r7 = r7 & 15
            char r7 = r3[r7]
            r0[r1] = r7
            r6.f62850M = r8
            return
        L76:
            r6 = 0
            throw r6
    }

    @Override // com.fasterxml.jackson.core.f
    public final void S(p205jd.e r1) throws java.io.IOException {
            r0 = this;
            java.lang.String r1 = r1.f61106a
            r0.L(r1)
            return
    }

    public final void S0() throws java.io.IOException {
            r3 = this;
            int r0 = r3.f62850M
            int r1 = r3.f62849L
            int r0 = r0 - r1
            if (r0 <= 0) goto L13
            r2 = 0
            r3.f62849L = r2
            r3.f62850M = r2
            java.io.Writer r2 = r3.f62853x
            char[] r3 = r3.f62848H
            r2.write(r3, r1, r0)
        L13:
            return
    }

    public final int T0(char[] r7, int r8, int r9, char r10, int r11) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r6 = this;
            r0 = 2
            r1 = 92
            java.io.Writer r2 = r6.f62853x
            if (r11 < 0) goto L26
            r10 = 1
            if (r8 <= r10) goto L16
            if (r8 >= r9) goto L16
            int r6 = r8 + (-2)
            r7[r6] = r1
            int r8 = r8 + (-1)
            char r9 = (char) r11
            r7[r8] = r9
            return r6
        L16:
            char[] r7 = r6.f62852T
            if (r7 != 0) goto L1e
            char[] r7 = r6.Q0()
        L1e:
            char r6 = (char) r11
            r7[r10] = r6
            r6 = 0
            r2.write(r7, r6, r0)
            return r8
        L26:
            r3 = -2
            if (r11 == r3) goto Lbd
            r11 = 255(0xff, float:3.57E-43)
            r4 = 5
            char[] r5 = p226kd.e.f62847U
            if (r8 <= r4) goto L71
            if (r8 >= r9) goto L71
            int r6 = r8 + (-6)
            int r9 = r8 + (-5)
            r7[r6] = r1
            int r6 = r8 + (-4)
            r0 = 117(0x75, float:1.64E-43)
            r7[r9] = r0
            if (r10 <= r11) goto L57
            int r9 = r10 >> 8
            r11 = r9 & 255(0xff, float:3.57E-43)
            int r0 = r8 + (-3)
            int r11 = r11 >> 4
            char r11 = r5[r11]
            r7[r6] = r11
            int r8 = r8 + r3
            r6 = r9 & 15
            char r6 = r5[r6]
            r7[r0] = r6
            r6 = r10 & 255(0xff, float:3.57E-43)
            char r10 = (char) r6
            goto L60
        L57:
            int r9 = r8 + (-3)
            r11 = 48
            r7[r6] = r11
            int r8 = r8 + r3
            r7[r9] = r11
        L60:
            int r6 = r8 + 1
            int r9 = r10 >> 4
            char r9 = r5[r9]
            r7[r8] = r9
            r9 = r10 & 15
            char r9 = r5[r9]
            r7[r6] = r9
            int r8 = r8 + (-4)
            return r8
        L71:
            char[] r7 = r6.f62852T
            if (r7 != 0) goto L79
            char[] r7 = r6.Q0()
        L79:
            int r9 = r6.f62850M
            r6.f62849L = r9
            r6 = 6
            if (r10 <= r11) goto Lac
            int r9 = r10 >> 8
            r11 = r9 & 255(0xff, float:3.57E-43)
            r0 = r10 & 255(0xff, float:3.57E-43)
            int r11 = r11 >> 4
            char r11 = r5[r11]
            r1 = 10
            r7[r1] = r11
            r9 = r9 & 15
            char r9 = r5[r9]
            r11 = 11
            r7[r11] = r9
            int r9 = r0 >> 4
            char r9 = r5[r9]
            r11 = 12
            r7[r11] = r9
            r9 = r10 & 15
            char r9 = r5[r9]
            r10 = 13
            r7[r10] = r9
            r9 = 8
            r2.write(r7, r9, r6)
            return r8
        Lac:
            int r9 = r10 >> 4
            char r9 = r5[r9]
            r7[r6] = r9
            r9 = r10 & 15
            char r9 = r5[r9]
            r10 = 7
            r7[r10] = r9
            r2.write(r7, r0, r6)
            return r8
        Lbd:
            r6 = 0
            throw r6
    }

    public final void U0(char r7, int r8) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r6 = this;
            r0 = 92
            java.io.Writer r1 = r6.f62853x
            r2 = 2
            if (r8 < 0) goto L2d
            int r7 = r6.f62850M
            r3 = 1
            if (r7 < r2) goto L19
            int r1 = r7 + (-2)
            r6.f62849L = r1
            char[] r6 = r6.f62848H
            int r7 = r7 - r3
            r6[r1] = r0
            char r8 = (char) r8
            r6[r7] = r8
            return
        L19:
            char[] r7 = r6.f62852T
            if (r7 != 0) goto L21
            char[] r7 = r6.Q0()
        L21:
            int r0 = r6.f62850M
            r6.f62849L = r0
            char r6 = (char) r8
            r7[r3] = r6
            r6 = 0
            r1.write(r7, r6, r2)
            return
        L2d:
            r3 = -2
            if (r8 == r3) goto Lc6
            int r8 = r6.f62850M
            r3 = 6
            r4 = 255(0xff, float:3.57E-43)
            char[] r5 = p226kd.e.f62847U
            if (r8 < r3) goto L7b
            char[] r1 = r6.f62848H
            int r3 = r8 + (-6)
            r6.f62849L = r3
            r1[r3] = r0
            int r6 = r8 + (-5)
            r0 = 117(0x75, float:1.64E-43)
            r1[r6] = r0
            if (r7 <= r4) goto L61
            int r6 = r7 >> 8
            r0 = r6 & 255(0xff, float:3.57E-43)
            int r3 = r8 + (-4)
            int r0 = r0 >> 4
            char r0 = r5[r0]
            r1[r3] = r0
            int r8 = r8 + (-3)
            r6 = r6 & 15
            char r6 = r5[r6]
            r1[r8] = r6
            r6 = r7 & 255(0xff, float:3.57E-43)
            char r7 = (char) r6
            goto L6b
        L61:
            int r6 = r8 + (-4)
            r0 = 48
            r1[r6] = r0
            int r8 = r8 + (-3)
            r1[r8] = r0
        L6b:
            int r6 = r8 + 1
            int r0 = r7 >> 4
            char r0 = r5[r0]
            r1[r6] = r0
            int r8 = r8 + r2
            r6 = r7 & 15
            char r6 = r5[r6]
            r1[r8] = r6
            return
        L7b:
            char[] r8 = r6.f62852T
            if (r8 != 0) goto L83
            char[] r8 = r6.Q0()
        L83:
            int r0 = r6.f62850M
            r6.f62849L = r0
            if (r7 <= r4) goto Lb5
            int r6 = r7 >> 8
            r0 = r6 & 255(0xff, float:3.57E-43)
            r2 = r7 & 255(0xff, float:3.57E-43)
            int r0 = r0 >> 4
            char r0 = r5[r0]
            r4 = 10
            r8[r4] = r0
            r6 = r6 & 15
            char r6 = r5[r6]
            r0 = 11
            r8[r0] = r6
            int r6 = r2 >> 4
            char r6 = r5[r6]
            r0 = 12
            r8[r0] = r6
            r6 = r7 & 15
            char r6 = r5[r6]
            r7 = 13
            r8[r7] = r6
            r6 = 8
            r1.write(r8, r6, r3)
            return
        Lb5:
            int r6 = r7 >> 4
            char r6 = r5[r6]
            r8[r3] = r6
            r6 = r7 & 15
            char r6 = r5[r6]
            r7 = 7
            r8[r7] = r6
            r1.write(r8, r2, r3)
            return
        Lc6:
            r6 = 0
            throw r6
    }

    public final int W0(com.fasterxml.jackson.core.a r13, Bd.f r14, byte[] r15) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r12 = this;
            int r0 = r12.f62851Q
            int r0 = r0 + (-6)
            int r1 = r13.f52458g
            r2 = 2
            int r1 = r1 >> r2
            r3 = 0
            r4 = -3
            r5 = r3
            r6 = r5
            r7 = r6
        Ld:
            r8 = 3
            if (r5 <= r4) goto L3f
            int r4 = r15.length
            int r6 = V0(r14, r15, r5, r6, r4)
            if (r6 >= r8) goto L3c
            if (r6 <= 0) goto L3b
            int r14 = r12.f62850M
            if (r14 <= r0) goto L20
            r12.S0()
        L20:
            r14 = r15[r3]
            int r14 = r14 << 16
            r0 = 1
            if (r0 >= r6) goto L2f
            r15 = r15[r0]
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r15 = r15 << 8
            r14 = r14 | r15
            goto L30
        L2f:
            r2 = r0
        L30:
            int r7 = r7 + r2
            char[] r15 = r12.f62848H
            int r0 = r12.f62850M
            int r13 = r13.d(r14, r2, r0, r15)
            r12.f62850M = r13
        L3b:
            return r7
        L3c:
            int r4 = r6 + (-3)
            r5 = r3
        L3f:
            int r9 = r12.f62850M
            if (r9 <= r0) goto L46
            r12.S0()
        L46:
            int r9 = r5 + 1
            r10 = r15[r5]
            int r10 = r10 << 8
            int r11 = r5 + 2
            r9 = r15[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r9 | r10
            int r9 = r9 << 8
            int r5 = r5 + r8
            r8 = r15[r11]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r8 | r9
            int r7 = r7 + 3
            char[] r9 = r12.f62848H
            int r10 = r12.f62850M
            int r8 = r13.b(r9, r8, r10)
            r12.f62850M = r8
            int r1 = r1 + (-1)
            if (r1 > 0) goto Ld
            char[] r1 = r12.f62848H
            int r9 = r8 + 1
            r12.f62850M = r9
            r10 = 92
            r1[r8] = r10
            int r8 = r8 + 2
            r12.f62850M = r8
            r8 = 110(0x6e, float:1.54E-43)
            r1[r9] = r8
            int r1 = r13.f52458g
            int r1 = r1 >> r2
            goto Ld
    }

    public final int X0(com.fasterxml.jackson.core.a r12, Bd.f r13, byte[] r14, int r15) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r11 = this;
            int r0 = r11.f62851Q
            int r0 = r0 + (-6)
            int r1 = r12.f52458g
            r2 = 2
            int r1 = r1 >> r2
            r3 = -3
            r4 = 0
            r5 = r4
            r6 = r5
        Lc:
            if (r15 <= r2) goto L5e
            r7 = 3
            if (r5 <= r3) goto L1c
            int r6 = V0(r13, r14, r5, r6, r15)
            if (r6 >= r7) goto L19
            r5 = r4
            goto L5e
        L19:
            int r3 = r6 + (-3)
            r5 = r4
        L1c:
            int r8 = r11.f62850M
            if (r8 <= r0) goto L23
            r11.S0()
        L23:
            int r8 = r5 + 1
            r9 = r14[r5]
            int r9 = r9 << 8
            int r10 = r5 + 2
            r8 = r14[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r8 | r9
            int r8 = r8 << 8
            int r5 = r5 + r7
            r7 = r14[r10]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r7 = r7 | r8
            int r15 = r15 + (-3)
            char[] r8 = r11.f62848H
            int r9 = r11.f62850M
            int r7 = r12.b(r8, r7, r9)
            r11.f62850M = r7
            int r1 = r1 + (-1)
            if (r1 > 0) goto Lc
            char[] r1 = r11.f62848H
            int r8 = r7 + 1
            r11.f62850M = r8
            r9 = 92
            r1[r7] = r9
            int r7 = r7 + 2
            r11.f62850M = r7
            r7 = 110(0x6e, float:1.54E-43)
            r1[r8] = r7
            int r1 = r12.f52458g
            int r1 = r1 >> r2
            goto Lc
        L5e:
            if (r15 <= 0) goto L88
            int r13 = V0(r13, r14, r5, r6, r15)
            if (r13 <= 0) goto L88
            int r1 = r11.f62850M
            if (r1 <= r0) goto L6d
            r11.S0()
        L6d:
            r0 = r14[r4]
            int r0 = r0 << 16
            r1 = 1
            if (r1 >= r13) goto L7c
            r13 = r14[r1]
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 8
            r0 = r0 | r13
            goto L7d
        L7c:
            r2 = r1
        L7d:
            char[] r13 = r11.f62848H
            int r14 = r11.f62850M
            int r12 = r12.d(r0, r2, r14, r13)
            r11.f62850M = r12
            int r15 = r15 - r2
        L88:
            return r15
    }

    public final void Y0() throws java.io.IOException {
            r4 = this;
            int r0 = r4.f62850M
            int r0 = r0 + 4
            int r1 = r4.f62851Q
            if (r0 < r1) goto Lb
            r4.S0()
        Lb:
            int r0 = r4.f62850M
            char[] r1 = r4.f62848H
            r2 = 110(0x6e, float:1.54E-43)
            r1[r0] = r2
            int r2 = r0 + 1
            r3 = 117(0x75, float:1.64E-43)
            r1[r2] = r3
            int r2 = r0 + 2
            r3 = 108(0x6c, float:1.51E-43)
            r1[r2] = r3
            int r2 = r0 + 3
            r1[r2] = r3
            int r0 = r0 + 4
            r4.f62850M = r0
            return
    }

    public final void Z0(java.lang.String r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.f62850M
            int r1 = r4.f62851Q
            if (r0 < r1) goto L9
            r4.S0()
        L9:
            char[] r0 = r4.f62848H
            int r2 = r4.f62850M
            int r3 = r2 + 1
            r4.f62850M = r3
            char r3 = r4.f62854y
            r0[r2] = r3
            r4.L(r5)
            int r5 = r4.f62850M
            if (r5 < r1) goto L1f
            r4.S0()
        L1f:
            char[] r5 = r4.f62848H
            int r0 = r4.f62850M
            int r1 = r0 + 1
            r4.f62850M = r1
            r5[r0] = r3
            return
    }

    public final void a1(java.lang.String r19) throws java.io.IOException {
            r18 = this;
            r0 = r18
            r6 = r19
            int r1 = r6.length()
            r8 = 0
            java.io.Writer r9 = r0.f62853x
            int r10 = r0.f62851Q
            if (r1 <= r10) goto La3
            r0.S0()
            int r11 = r6.length()
            r1 = r8
        L17:
            int r2 = r1 + r10
            if (r2 <= r11) goto L1f
            int r2 = r11 - r1
            r3 = r2
            goto L20
        L1f:
            r3 = r10
        L20:
            int r12 = r1 + r3
            char[] r2 = r0.f62848H
            r6.getChars(r1, r12, r2, r8)
            int r13 = r0.f62825h
            if (r13 == 0) goto L6b
            int[] r14 = r0.f62824g
            int r1 = r14.length
            int r2 = r13 + 1
            int r15 = java.lang.Math.min(r1, r2)
            r1 = r8
            r2 = r1
            r4 = r2
        L37:
            if (r1 >= r3) goto L9c
        L39:
            char[] r5 = r0.f62848H
            r16 = r4
            char r4 = r5[r1]
            if (r4 >= r15) goto L46
            r16 = r14[r4]
            if (r16 == 0) goto L4b
            goto L4f
        L46:
            if (r4 <= r13) goto L4b
            r16 = -1
            goto L4f
        L4b:
            int r1 = r1 + 1
            if (r1 < r3) goto L68
        L4f:
            int r7 = r1 - r2
            if (r7 <= 0) goto L59
            r9.write(r5, r2, r7)
            if (r1 < r3) goto L59
            goto L9c
        L59:
            int r2 = r1 + 1
            char[] r1 = r0.f62848H
            r5 = r16
            int r1 = r0.T0(r1, r2, r3, r4, r5)
            r4 = r2
            r2 = r1
            r1 = r4
            r4 = r5
            goto L37
        L68:
            r4 = r16
            goto L39
        L6b:
            int[] r7 = r0.f62824g
            int r13 = r7.length
            r1 = r8
            r2 = r1
        L70:
            if (r1 >= r3) goto L9c
        L72:
            char[] r4 = r0.f62848H
            char r5 = r4[r1]
            if (r5 >= r13) goto L7d
            r14 = r7[r5]
            if (r14 == 0) goto L7d
            goto L81
        L7d:
            int r1 = r1 + 1
            if (r1 < r3) goto L72
        L81:
            int r14 = r1 - r2
            if (r14 <= 0) goto L8b
            r9.write(r4, r2, r14)
            if (r1 < r3) goto L8b
            goto L9c
        L8b:
            int r2 = r1 + 1
            char[] r1 = r0.f62848H
            r4 = r5
            r5 = r7[r4]
            int r1 = r0.T0(r1, r2, r3, r4, r5)
            r17 = r2
            r2 = r1
            r1 = r17
            goto L70
        L9c:
            if (r12 < r11) goto La0
            goto L123
        La0:
            r1 = r12
            goto L17
        La3:
            int r2 = r0.f62850M
            int r2 = r2 + r1
            if (r2 <= r10) goto Lab
            r0.S0()
        Lab:
            char[] r2 = r0.f62848H
            int r3 = r0.f62850M
            r6.getChars(r8, r1, r2, r3)
            int r2 = r0.f62825h
            if (r2 == 0) goto Lef
            int r3 = r0.f62850M
            int r3 = r3 + r1
            int[] r1 = r0.f62824g
            int r4 = r1.length
            int r5 = r2 + 1
            int r4 = java.lang.Math.min(r4, r5)
        Lc2:
            int r5 = r0.f62850M
            if (r5 >= r3) goto L123
        Lc6:
            char[] r5 = r0.f62848H
            int r6 = r0.f62850M
            char r7 = r5[r6]
            if (r7 >= r4) goto Ld3
            r8 = r1[r7]
            if (r8 == 0) goto Le8
            goto Ld6
        Ld3:
            if (r7 <= r2) goto Le8
            r8 = -1
        Ld6:
            int r10 = r0.f62849L
            int r6 = r6 - r10
            if (r6 <= 0) goto Lde
            r9.write(r5, r10, r6)
        Lde:
            int r5 = r0.f62850M
            int r5 = r5 + 1
            r0.f62850M = r5
            r0.U0(r7, r8)
            goto Lc2
        Le8:
            int r6 = r6 + 1
            r0.f62850M = r6
            if (r6 < r3) goto Lc6
            goto L123
        Lef:
            int r2 = r0.f62850M
            int r2 = r2 + r1
            int[] r1 = r0.f62824g
            int r3 = r1.length
        Lf5:
            int r4 = r0.f62850M
            if (r4 >= r2) goto L123
        Lf9:
            char[] r4 = r0.f62848H
            int r5 = r0.f62850M
            char r6 = r4[r5]
            if (r6 >= r3) goto L11d
            r6 = r1[r6]
            if (r6 == 0) goto L11d
            int r6 = r0.f62849L
            int r5 = r5 - r6
            if (r5 <= 0) goto L10d
            r9.write(r4, r6, r5)
        L10d:
            char[] r4 = r0.f62848H
            int r5 = r0.f62850M
            int r6 = r5 + 1
            r0.f62850M = r6
            char r4 = r4[r5]
            r5 = r1[r4]
            r0.U0(r4, r5)
            goto Lf5
        L11d:
            int r5 = r5 + 1
            r0.f62850M = r5
            if (r5 < r2) goto Lf9
        L123:
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void c0(char[] r4, int r5) throws java.io.IOException {
            r3 = this;
            r0 = 32
            r1 = 0
            if (r5 >= r0) goto L1c
            int r0 = r3.f62851Q
            int r2 = r3.f62850M
            int r0 = r0 - r2
            if (r5 <= r0) goto Lf
            r3.S0()
        Lf:
            char[] r0 = r3.f62848H
            int r2 = r3.f62850M
            java.lang.System.arraycopy(r4, r1, r0, r2, r5)
            int r4 = r3.f62850M
            int r4 = r4 + r5
            r3.f62850M = r4
            return
        L1c:
            r3.S0()
            java.io.Writer r3 = r3.f62853x
            r3.write(r4, r1, r5)
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r5 = this;
            char[] r0 = r5.f62848H
            r1 = 1
            if (r0 == 0) goto L1e
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.AUTO_CLOSE_JSON_CONTENT
            boolean r0 = r5.M0(r0)
            if (r0 == 0) goto L1e
        Ld:
            kd.c r0 = r5.f59781d
            int r0 = r0.f52475a
            if (r0 != r1) goto L17
            r5.l()
            goto Ld
        L17:
            r2 = 2
            if (r0 != r2) goto L1e
            r5.m()
            goto Ld
        L1e:
            r5.S0()
            r0 = 0
            r5.f62849L = r0
            r5.f62850M = r0
            i2.a r0 = r5.f62823f
            java.io.Writer r2 = r5.f62853x
            if (r2 == 0) goto L46
            r0.getClass()
            com.fasterxml.jackson.core.f$b r3 = com.fasterxml.jackson.core.f.b.AUTO_CLOSE_TARGET
            boolean r3 = r5.M0(r3)
            if (r3 == 0) goto L3b
            r2.close()
            goto L46
        L3b:
            com.fasterxml.jackson.core.f$b r3 = com.fasterxml.jackson.core.f.b.FLUSH_PASSED_TO_STREAM
            boolean r3 = r5.M0(r3)
            if (r3 == 0) goto L46
            r2.flush()
        L46:
            char[] r2 = r5.f62848H
            if (r2 == 0) goto L6a
            r3 = 0
            r5.f62848H = r3
            java.lang.Object r5 = r0.f59554d
            char[] r5 = (char[]) r5
            if (r2 == r5) goto L60
            int r4 = r2.length
            int r5 = r5.length
            if (r4 < r5) goto L58
            goto L60
        L58:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Trying to release buffer smaller than original"
            r5.<init>(r0)
            throw r5
        L60:
            r0.f59554d = r3
            java.lang.Object r5 = r0.f59551a
            nd.a r5 = (p282nd.a) r5
            char[][] r5 = r5.f65859b
            r5[r1] = r2
        L6a:
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void e0() throws java.io.IOException {
            r5 = this;
            java.lang.String r0 = "start an array"
            r5.L0(r0)
            kd.c r0 = r5.f59781d
            kd.c r1 = r0.f62830e
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L21
            kd.c r1 = new kd.c
            kd.a r4 = r0.f62829d
            if (r4 != 0) goto L14
            goto L1b
        L14:
            kd.a r3 = new kd.a
            kd.b r4 = r4.f62819a
            r3.<init>(r4)
        L1b:
            r1.<init>(r2, r0, r3)
            r0.f62830e = r1
            goto L37
        L21:
            r1.f52475a = r2
            r0 = -1
            r1.f52476b = r0
            r1.f62831f = r3
            r0 = 0
            r1.f62833h = r0
            r1.f62832g = r3
            kd.a r0 = r1.f62829d
            if (r0 == 0) goto L37
            r0.f62820b = r3
            r0.f62821c = r3
            r0.f62822d = r3
        L37:
            r5.f59781d = r1
            com.fasterxml.jackson.core.m r0 = r5.f52471a
            if (r0 == 0) goto L41
            r0.i(r5)
            return
        L41:
            int r0 = r5.f62850M
            int r1 = r5.f62851Q
            if (r0 < r1) goto L4a
            r5.S0()
        L4a:
            char[] r0 = r5.f62848H
            int r1 = r5.f62850M
            int r2 = r1 + 1
            r5.f62850M = r2
            r5 = 91
            r0[r1] = r5
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void f0() throws java.io.IOException {
            r3 = this;
            java.lang.String r0 = "start an object"
            r3.L0(r0)
            kd.c r0 = r3.f59781d
            kd.c r0 = r0.c()
            r3.f59781d = r0
            com.fasterxml.jackson.core.m r0 = r3.f52471a
            if (r0 == 0) goto L15
            r0.d(r3)
            return
        L15:
            int r0 = r3.f62850M
            int r1 = r3.f62851Q
            if (r0 < r1) goto L1e
            r3.S0()
        L1e:
            char[] r0 = r3.f62848H
            int r1 = r3.f62850M
            int r2 = r1 + 1
            r3.f62850M = r2
            r3 = 123(0x7b, float:1.72E-43)
            r0[r1] = r3
            return
    }

    @Override // java.io.Flushable
    public final void flush() throws java.io.IOException {
            r2 = this;
            r2.S0()
            java.io.Writer r0 = r2.f62853x
            if (r0 == 0) goto L12
            com.fasterxml.jackson.core.f$b r1 = com.fasterxml.jackson.core.f.b.FLUSH_PASSED_TO_STREAM
            boolean r2 = r2.M0(r1)
            if (r2 == 0) goto L12
            r0.flush()
        L12:
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final int i(com.fasterxml.jackson.core.a r7, Bd.f r8, int r9) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r6 = this;
            java.lang.String r0 = "Too few bytes available: missing "
            java.lang.String r1 = "write a binary value"
            r6.L0(r1)
            int r1 = r6.f62850M
            int r2 = r6.f62851Q
            if (r1 < r2) goto L10
            r6.S0()
        L10:
            char[] r1 = r6.f62848H
            int r3 = r6.f62850M
            int r4 = r3 + 1
            r6.f62850M = r4
            char r4 = r6.f62854y
            r1[r3] = r4
            i2.a r1 = r6.f62823f
            java.lang.Object r3 = r1.f59553c
            byte[] r3 = (byte[]) r3
            if (r3 != 0) goto L74
            java.lang.Object r3 = r1.f59551a
            nd.a r3 = (p282nd.a) r3
            r5 = 3
            byte[] r3 = r3.a(r5)
            r1.f59553c = r3
            if (r9 >= 0) goto L36
            int r9 = r6.W0(r7, r8, r3)     // Catch: java.lang.Throwable -> L6f
            goto L3c
        L36:
            int r7 = r6.X0(r7, r8, r3, r9)     // Catch: java.lang.Throwable -> L6f
            if (r7 > 0) goto L51
        L3c:
            r1.b(r3)
            int r7 = r6.f62850M
            if (r7 < r2) goto L46
            r6.S0()
        L46:
            char[] r7 = r6.f62848H
            int r8 = r6.f62850M
            int r0 = r8 + 1
            r6.f62850M = r0
            r7[r8] = r4
            return r9
        L51:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            r8.append(r7)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r7 = " bytes (out of "
            r8.append(r7)     // Catch: java.lang.Throwable -> L6f
            r8.append(r9)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r7 = ")"
            r8.append(r7)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Throwable -> L6f
            r6.a(r7)     // Catch: java.lang.Throwable -> L6f
            r6 = 0
            throw r6     // Catch: java.lang.Throwable -> L6f
        L6f:
            r6 = move-exception
            r1.b(r3)
            throw r6
        L74:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Trying to call same allocXxx() method second time"
            r6.<init>(r7)
            throw r6
    }

    @Override // com.fasterxml.jackson.core.f
    public final void j(com.fasterxml.jackson.core.a r10, byte[] r11, int r12, int r13) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r9 = this;
            java.lang.String r0 = "write a binary value"
            r9.L0(r0)
            int r0 = r9.f62850M
            int r1 = r9.f62851Q
            if (r0 < r1) goto Le
            r9.S0()
        Le:
            char[] r0 = r9.f62848H
            int r2 = r9.f62850M
            int r3 = r2 + 1
            r9.f62850M = r3
            char r3 = r9.f62854y
            r0[r2] = r3
            int r13 = r13 + r12
            int r0 = r13 + (-3)
            int r2 = r1 + (-6)
            int r4 = r10.f52458g
            r5 = 2
        L22:
            int r4 = r4 >> r5
        L23:
            if (r12 > r0) goto L65
            int r6 = r9.f62850M
            if (r6 <= r2) goto L2c
            r9.S0()
        L2c:
            int r6 = r12 + 1
            r7 = r11[r12]
            int r7 = r7 << 8
            int r8 = r12 + 2
            r6 = r11[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r6 | r7
            int r6 = r6 << 8
            int r12 = r12 + 3
            r7 = r11[r8]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r6 = r6 | r7
            char[] r7 = r9.f62848H
            int r8 = r9.f62850M
            int r6 = r10.b(r7, r6, r8)
            r9.f62850M = r6
            int r4 = r4 + (-1)
            if (r4 > 0) goto L23
            char[] r4 = r9.f62848H
            int r7 = r6 + 1
            r9.f62850M = r7
            r8 = 92
            r4[r6] = r8
            int r6 = r6 + 2
            r9.f62850M = r6
            r6 = 110(0x6e, float:1.54E-43)
            r4[r7] = r6
            int r4 = r10.f52458g
            goto L22
        L65:
            int r13 = r13 - r12
            if (r13 <= 0) goto L88
            int r0 = r9.f62850M
            if (r0 <= r2) goto L6f
            r9.S0()
        L6f:
            int r0 = r12 + 1
            r12 = r11[r12]
            int r12 = r12 << 16
            if (r13 != r5) goto L7e
            r11 = r11[r0]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 8
            r12 = r12 | r11
        L7e:
            char[] r11 = r9.f62848H
            int r0 = r9.f62850M
            int r10 = r10.d(r12, r13, r0, r11)
            r9.f62850M = r10
        L88:
            int r10 = r9.f62850M
            if (r10 < r1) goto L8f
            r9.S0()
        L8f:
            char[] r10 = r9.f62848H
            int r11 = r9.f62850M
            int r12 = r11 + 1
            r9.f62850M = r12
            r10[r11] = r3
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void k(boolean r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "write a boolean value"
            r4.L0(r0)
            int r0 = r4.f62850M
            int r0 = r0 + 5
            int r1 = r4.f62851Q
            if (r0 < r1) goto L10
            r4.S0()
        L10:
            int r0 = r4.f62850M
            char[] r1 = r4.f62848H
            r2 = 101(0x65, float:1.42E-43)
            if (r5 == 0) goto L2d
            r5 = 116(0x74, float:1.63E-43)
            r1[r0] = r5
            int r5 = r0 + 1
            r3 = 114(0x72, float:1.6E-43)
            r1[r5] = r3
            int r5 = r0 + 2
            r3 = 117(0x75, float:1.64E-43)
            r1[r5] = r3
            int r0 = r0 + 3
            r1[r0] = r2
            goto L47
        L2d:
            r5 = 102(0x66, float:1.43E-43)
            r1[r0] = r5
            int r5 = r0 + 1
            r3 = 97
            r1[r5] = r3
            int r5 = r0 + 2
            r3 = 108(0x6c, float:1.51E-43)
            r1[r5] = r3
            int r5 = r0 + 3
            r3 = 115(0x73, float:1.61E-43)
            r1[r5] = r3
            int r0 = r0 + 4
            r1[r0] = r2
        L47:
            int r0 = r0 + 1
            r4.f62850M = r0
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void l() throws java.io.IOException {
            r4 = this;
            kd.c r0 = r4.f59781d
            int r1 = r0.f52475a
            r2 = 1
            if (r1 != r2) goto L9
            r1 = r2
            goto La
        L9:
            r1 = 0
        La:
            r3 = 0
            if (r1 == 0) goto L36
            com.fasterxml.jackson.core.m r1 = r4.f52471a
            if (r1 == 0) goto L18
            int r0 = r0.f52476b
            int r0 = r0 + r2
            r1.h(r4, r0)
            goto L2d
        L18:
            int r0 = r4.f62850M
            int r1 = r4.f62851Q
            if (r0 < r1) goto L21
            r4.S0()
        L21:
            char[] r0 = r4.f62848H
            int r1 = r4.f62850M
            int r2 = r1 + 1
            r4.f62850M = r2
            r2 = 93
            r0[r1] = r2
        L2d:
            kd.c r0 = r4.f59781d
            r0.f62832g = r3
            kd.c r0 = r0.f62828c
            r4.f59781d = r0
            return
        L36:
            java.lang.String r0 = r0.b()
            java.lang.String r1 = "Current context not Array but "
            java.lang.String r0 = r1.concat(r0)
            r4.a(r0)
            throw r3
    }

    @Override // com.fasterxml.jackson.core.f
    public final void l0(java.lang.Object r3) throws java.io.IOException {
            r2 = this;
            java.lang.String r0 = "start an object"
            r2.L0(r0)
            kd.c r0 = r2.f59781d
            kd.c r0 = r0.c()
            r2.f59781d = r0
            if (r3 == 0) goto L11
            r0.f62832g = r3
        L11:
            com.fasterxml.jackson.core.m r3 = r2.f52471a
            if (r3 == 0) goto L19
            r3.d(r2)
            return
        L19:
            int r3 = r2.f62850M
            int r0 = r2.f62851Q
            if (r3 < r0) goto L22
            r2.S0()
        L22:
            char[] r3 = r2.f62848H
            int r0 = r2.f62850M
            int r1 = r0 + 1
            r2.f62850M = r1
            r2 = 123(0x7b, float:1.72E-43)
            r3[r0] = r2
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void m() throws java.io.IOException {
            r4 = this;
            kd.c r0 = r4.f59781d
            int r1 = r0.f52475a
            r2 = 2
            r3 = 1
            if (r1 != r2) goto La
            r1 = r3
            goto Lb
        La:
            r1 = 0
        Lb:
            r2 = 0
            if (r1 == 0) goto L37
            com.fasterxml.jackson.core.m r1 = r4.f52471a
            if (r1 == 0) goto L19
            int r0 = r0.f52476b
            int r0 = r0 + r3
            r1.f(r4, r0)
            goto L2e
        L19:
            int r0 = r4.f62850M
            int r1 = r4.f62851Q
            if (r0 < r1) goto L22
            r4.S0()
        L22:
            char[] r0 = r4.f62848H
            int r1 = r4.f62850M
            int r3 = r1 + 1
            r4.f62850M = r3
            r3 = 125(0x7d, float:1.75E-43)
            r0[r1] = r3
        L2e:
            kd.c r0 = r4.f59781d
            r0.f62832g = r2
            kd.c r0 = r0.f62828c
            r4.f59781d = r0
            return
        L37:
            java.lang.String r0 = r0.b()
            java.lang.String r1 = "Current context not Object but "
            java.lang.String r0 = r1.concat(r0)
            r4.a(r0)
            throw r2
    }

    @Override // com.fasterxml.jackson.core.f
    public final void n(java.lang.String r6) throws java.io.IOException {
            r5 = this;
            kd.c r0 = r5.f59781d
            int r0 = r0.d(r6)
            r1 = 4
            if (r0 == r1) goto L8b
            r1 = 1
            if (r0 != r1) goto Le
            r0 = r1
            goto Lf
        Le:
            r0 = 0
        Lf:
            com.fasterxml.jackson.core.m r2 = r5.f52471a
            char r3 = r5.f62854y
            int r4 = r5.f62851Q
            if (r2 == 0) goto L4e
            if (r0 == 0) goto L1d
            r2.e(r5)
            goto L20
        L1d:
            r2.c(r5)
        L20:
            boolean r0 = r5.f62827k
            if (r0 == 0) goto L28
            r5.a1(r6)
            return
        L28:
            int r0 = r5.f62850M
            if (r0 < r4) goto L2f
            r5.S0()
        L2f:
            char[] r0 = r5.f62848H
            int r1 = r5.f62850M
            int r2 = r1 + 1
            r5.f62850M = r2
            r0[r1] = r3
            r5.a1(r6)
            int r6 = r5.f62850M
            if (r6 < r4) goto L43
            r5.S0()
        L43:
            char[] r6 = r5.f62848H
            int r0 = r5.f62850M
            int r1 = r0 + 1
            r5.f62850M = r1
            r6[r0] = r3
            return
        L4e:
            int r2 = r5.f62850M
            int r2 = r2 + r1
            if (r2 < r4) goto L56
            r5.S0()
        L56:
            if (r0 == 0) goto L64
            char[] r0 = r5.f62848H
            int r1 = r5.f62850M
            int r2 = r1 + 1
            r5.f62850M = r2
            r2 = 44
            r0[r1] = r2
        L64:
            boolean r0 = r5.f62827k
            if (r0 == 0) goto L6c
            r5.a1(r6)
            return
        L6c:
            char[] r0 = r5.f62848H
            int r1 = r5.f62850M
            int r2 = r1 + 1
            r5.f62850M = r2
            r0[r1] = r3
            r5.a1(r6)
            int r6 = r5.f62850M
            if (r6 < r4) goto L80
            r5.S0()
        L80:
            char[] r6 = r5.f62848H
            int r0 = r5.f62850M
            int r1 = r0 + 1
            r5.f62850M = r1
            r6[r0] = r3
            return
        L8b:
            java.lang.String r6 = "Can not write a field name, expecting a value"
            r5.a(r6)
            r5 = 0
            throw r5
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o(p205jd.e r9) throws java.io.IOException {
            r8 = this;
            kd.c r0 = r8.f59781d
            java.lang.String r1 = r9.e()
            int r0 = r0.d(r1)
            r1 = 4
            if (r0 == r1) goto Lb0
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L13
            r0 = r1
            goto L14
        L13:
            r0 = r2
        L14:
            com.fasterxml.jackson.core.m r3 = r8.f52471a
            char r4 = r8.f62854y
            int r5 = r8.f62851Q
            if (r3 == 0) goto L59
            if (r0 == 0) goto L22
            r3.e(r8)
            goto L25
        L22:
            r3.c(r8)
        L25:
            char[] r9 = r9.b()
            boolean r0 = r8.f62827k
            if (r0 == 0) goto L32
            int r0 = r9.length
            r8.c0(r9, r0)
            return
        L32:
            int r0 = r8.f62850M
            if (r0 < r5) goto L39
            r8.S0()
        L39:
            char[] r0 = r8.f62848H
            int r1 = r8.f62850M
            int r2 = r1 + 1
            r8.f62850M = r2
            r0[r1] = r4
            int r0 = r9.length
            r8.c0(r9, r0)
            int r9 = r8.f62850M
            if (r9 < r5) goto L4e
            r8.S0()
        L4e:
            char[] r9 = r8.f62848H
            int r0 = r8.f62850M
            int r1 = r0 + 1
            r8.f62850M = r1
            r9[r0] = r4
            return
        L59:
            int r3 = r8.f62850M
            int r3 = r3 + r1
            if (r3 < r5) goto L61
            r8.S0()
        L61:
            if (r0 == 0) goto L6f
            char[] r0 = r8.f62848H
            int r3 = r8.f62850M
            int r6 = r3 + 1
            r8.f62850M = r6
            r6 = 44
            r0[r3] = r6
        L6f:
            char[] r9 = r9.b()
            boolean r0 = r8.f62827k
            if (r0 == 0) goto L7c
            int r0 = r9.length
            r8.c0(r9, r0)
            return
        L7c:
            char[] r0 = r8.f62848H
            int r3 = r8.f62850M
            int r6 = r3 + 1
            r8.f62850M = r6
            r0[r3] = r4
            int r3 = r9.length
            int r7 = r6 + r3
            int r7 = r7 + r1
            if (r7 < r5) goto La1
            r8.c0(r9, r3)
            int r9 = r8.f62850M
            if (r9 < r5) goto L96
            r8.S0()
        L96:
            char[] r9 = r8.f62848H
            int r0 = r8.f62850M
            int r1 = r0 + 1
            r8.f62850M = r1
            r9[r0] = r4
            return
        La1:
            java.lang.System.arraycopy(r9, r2, r0, r6, r3)
            int r9 = r8.f62850M
            int r9 = r9 + r3
            char[] r0 = r8.f62848H
            int r1 = r9 + 1
            r8.f62850M = r1
            r0[r9] = r4
            return
        Lb0:
            java.lang.String r9 = "Can not write a field name, expecting a value"
            r8.a(r9)
            r8 = 0
            throw r8
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o0(java.lang.String r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "write a string"
            r4.L0(r0)
            if (r5 != 0) goto Lb
            r4.Y0()
            return
        Lb:
            int r0 = r4.f62850M
            int r1 = r4.f62851Q
            if (r0 < r1) goto L14
            r4.S0()
        L14:
            char[] r0 = r4.f62848H
            int r2 = r4.f62850M
            int r3 = r2 + 1
            r4.f62850M = r3
            char r3 = r4.f62854y
            r0[r2] = r3
            r4.a1(r5)
            int r5 = r4.f62850M
            if (r5 < r1) goto L2a
            r4.S0()
        L2a:
            char[] r5 = r4.f62848H
            int r0 = r4.f62850M
            int r1 = r0 + 1
            r4.f62850M = r1
            r5[r0] = r3
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void p() throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "write a null"
            r1.L0(r0)
            r1.Y0()
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void r(double r2) throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.f59780c
            if (r0 != 0) goto L26
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.QUOTE_NON_NUMERIC_NUMBERS
            boolean r0 = r1.M0(r0)
            if (r0 == 0) goto L19
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 != 0) goto L26
            boolean r0 = java.lang.Double.isInfinite(r2)
            if (r0 == 0) goto L19
            goto L26
        L19:
            java.lang.String r0 = "write a number"
            r1.L0(r0)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.L(r2)
            return
        L26:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.o0(r2)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void t(float r2) throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.f59780c
            if (r0 != 0) goto L26
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.QUOTE_NON_NUMERIC_NUMBERS
            boolean r0 = r1.M0(r0)
            if (r0 == 0) goto L19
            boolean r0 = java.lang.Float.isNaN(r2)
            if (r0 != 0) goto L26
            boolean r0 = java.lang.Float.isInfinite(r2)
            if (r0 == 0) goto L19
            goto L26
        L19:
            java.lang.String r0 = "write a number"
            r1.L0(r0)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.L(r2)
            return
        L26:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.o0(r2)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void u(int r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "write a number"
            r4.L0(r0)
            boolean r0 = r4.f59780c
            int r1 = r4.f62851Q
            if (r0 == 0) goto L2d
            int r0 = r4.f62850M
            int r0 = r0 + 13
            if (r0 < r1) goto L14
            r4.S0()
        L14:
            char[] r0 = r4.f62848H
            int r1 = r4.f62850M
            int r2 = r1 + 1
            r4.f62850M = r2
            char r3 = r4.f62854y
            r0[r1] = r3
            int r5 = p205jd.d.h(r0, r5, r2)
            char[] r0 = r4.f62848H
            int r1 = r5 + 1
            r4.f62850M = r1
            r0[r5] = r3
            return
        L2d:
            int r0 = r4.f62850M
            int r0 = r0 + 11
            if (r0 < r1) goto L36
            r4.S0()
        L36:
            char[] r0 = r4.f62848H
            int r1 = r4.f62850M
            int r5 = p205jd.d.h(r0, r5, r1)
            r4.f62850M = r5
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v(long r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "write a number"
            r4.L0(r0)
            boolean r0 = r4.f59780c
            int r1 = r4.f62851Q
            if (r0 == 0) goto L2d
            int r0 = r4.f62850M
            int r0 = r0 + 23
            if (r0 < r1) goto L14
            r4.S0()
        L14:
            char[] r0 = r4.f62848H
            int r1 = r4.f62850M
            int r2 = r1 + 1
            r4.f62850M = r2
            char r3 = r4.f62854y
            r0[r1] = r3
            int r5 = p205jd.d.j(r5, r0, r2)
            char[] r6 = r4.f62848H
            int r0 = r5 + 1
            r4.f62850M = r0
            r6[r5] = r3
            return
        L2d:
            int r0 = r4.f62850M
            int r0 = r0 + 21
            if (r0 < r1) goto L36
            r4.S0()
        L36:
            char[] r0 = r4.f62848H
            int r1 = r4.f62850M
            int r5 = p205jd.d.j(r5, r0, r1)
            r4.f62850M = r5
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v0(p205jd.e r7) throws java.io.IOException {
            r6 = this;
            java.lang.String r0 = "write a string"
            r6.L0(r0)
            int r0 = r6.f62850M
            int r1 = r6.f62851Q
            if (r0 < r1) goto Le
            r6.S0()
        Le:
            char[] r0 = r6.f62848H
            int r2 = r6.f62850M
            int r3 = r2 + 1
            r6.f62850M = r3
            char r3 = r6.f62854y
            r0[r2] = r3
            char[] r7 = r7.b()
            int r0 = r7.length
            r2 = 32
            r4 = 0
            if (r0 >= r2) goto L3a
            int r2 = r6.f62850M
            int r2 = r1 - r2
            if (r0 <= r2) goto L2d
            r6.S0()
        L2d:
            char[] r2 = r6.f62848H
            int r5 = r6.f62850M
            java.lang.System.arraycopy(r7, r4, r2, r5, r0)
            int r7 = r6.f62850M
            int r7 = r7 + r0
            r6.f62850M = r7
            goto L42
        L3a:
            r6.S0()
            java.io.Writer r2 = r6.f62853x
            r2.write(r7, r4, r0)
        L42:
            int r7 = r6.f62850M
            if (r7 < r1) goto L49
            r6.S0()
        L49:
            char[] r7 = r6.f62848H
            int r0 = r6.f62850M
            int r1 = r0 + 1
            r6.f62850M = r1
            r7[r0] = r3
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void w(java.lang.String r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "write a number"
            r1.L0(r0)
            boolean r0 = r1.f59780c
            if (r0 == 0) goto Ld
            r1.Z0(r2)
            return
        Ld:
            r1.L(r2)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void x(java.math.BigDecimal r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "write a number"
            r1.L0(r0)
            if (r2 != 0) goto Lb
            r1.Y0()
            return
        Lb:
            boolean r0 = r1.f59780c
            if (r0 == 0) goto L17
            java.lang.String r2 = r1.D0(r2)
            r1.Z0(r2)
            return
        L17:
            java.lang.String r2 = r1.D0(r2)
            r1.L(r2)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void z(java.math.BigInteger r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "write a number"
            r1.L0(r0)
            if (r2 != 0) goto Lb
            r1.Y0()
            return
        Lb:
            boolean r0 = r1.f59780c
            if (r0 == 0) goto L17
            java.lang.String r2 = r2.toString()
            r1.Z0(r2)
            return
        L17:
            java.lang.String r2 = r2.toString()
            r1.L(r2)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void z0(char[] r17, int r18, int r19) throws java.io.IOException {
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = "write a string"
            r0.L0(r2)
            int r2 = r0.f62850M
            int r3 = r0.f62851Q
            if (r2 < r3) goto L12
            r0.S0()
        L12:
            char[] r2 = r0.f62848H
            int r4 = r0.f62850M
            int r5 = r4 + 1
            r0.f62850M = r5
            char r5 = r0.f62854y
            r2[r4] = r5
            int r2 = r0.f62825h
            java.io.Writer r4 = r0.f62853x
            r6 = 32
            if (r2 == 0) goto L75
            int r7 = r19 + r18
            int[] r8 = r0.f62824g
            int r9 = r8.length
            int r10 = r2 + 1
            int r9 = java.lang.Math.min(r9, r10)
            r10 = 0
            r11 = r10
            r10 = r18
        L35:
            if (r10 >= r7) goto Lbc
            r12 = r10
        L38:
            char r13 = r1[r12]
            if (r13 >= r9) goto L41
            r11 = r8[r13]
            if (r11 == 0) goto L45
            goto L49
        L41:
            if (r13 <= r2) goto L45
            r11 = -1
            goto L49
        L45:
            int r12 = r12 + 1
            if (r12 < r7) goto L38
        L49:
            int r14 = r12 - r10
            if (r14 >= r6) goto L64
            int r15 = r0.f62850M
            int r15 = r15 + r14
            if (r15 <= r3) goto L55
            r0.S0()
        L55:
            if (r14 <= 0) goto L6a
            char[] r15 = r0.f62848H
            int r6 = r0.f62850M
            java.lang.System.arraycopy(r1, r10, r15, r6, r14)
            int r6 = r0.f62850M
            int r6 = r6 + r14
            r0.f62850M = r6
            goto L6a
        L64:
            r0.S0()
            r4.write(r1, r10, r14)
        L6a:
            if (r12 < r7) goto L6d
            goto Lbc
        L6d:
            int r10 = r12 + 1
            r0.R0(r13, r11)
            r6 = 32
            goto L35
        L75:
            int r2 = r19 + r18
            int[] r6 = r0.f62824g
            int r7 = r6.length
            r8 = r18
        L7c:
            if (r8 >= r2) goto Lbc
            r9 = r8
        L7f:
            char r10 = r1[r9]
            if (r10 >= r7) goto L88
            r10 = r6[r10]
            if (r10 == 0) goto L88
            goto L8c
        L88:
            int r9 = r9 + 1
            if (r9 < r2) goto L7f
        L8c:
            int r10 = r9 - r8
            r11 = 32
            if (r10 >= r11) goto La9
            int r12 = r0.f62850M
            int r12 = r12 + r10
            if (r12 <= r3) goto L9a
            r0.S0()
        L9a:
            if (r10 <= 0) goto Laf
            char[] r12 = r0.f62848H
            int r13 = r0.f62850M
            java.lang.System.arraycopy(r1, r8, r12, r13, r10)
            int r8 = r0.f62850M
            int r8 = r8 + r10
            r0.f62850M = r8
            goto Laf
        La9:
            r0.S0()
            r4.write(r1, r8, r10)
        Laf:
            if (r9 < r2) goto Lb2
            goto Lbc
        Lb2:
            int r8 = r9 + 1
            char r9 = r1[r9]
            r10 = r6[r9]
            r0.R0(r9, r10)
            goto L7c
        Lbc:
            int r1 = r0.f62850M
            if (r1 < r3) goto Lc3
            r0.S0()
        Lc3:
            char[] r1 = r0.f62848H
            int r2 = r0.f62850M
            int r3 = r2 + 1
            r0.f62850M = r3
            r1[r2] = r5
            return
    }
}
