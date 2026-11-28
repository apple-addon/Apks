package p226kd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p226kd.b {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final byte[] f62834W = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final byte[] f62835X = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final byte[] f62836Y = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final byte[] f62837Z = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public byte[] f62838H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f62839L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f62840M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f62841Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public char[] f62842T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f62843U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f62844V;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p282nd.c f62845x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final byte f62846y;

    static {
            r0 = 4
            byte[] r1 = p205jd.a.f61093b
            java.lang.Object r1 = r1.clone()
            byte[] r1 = (byte[]) r1
            p226kd.d.f62834W = r1
            byte[] r1 = new byte[r0]
            r1 = {x0022: FILL_ARRAY_DATA , data: [110, 117, 108, 108} // fill-array
            p226kd.d.f62835X = r1
            byte[] r0 = new byte[r0]
            r0 = {x0028: FILL_ARRAY_DATA , data: [116, 114, 117, 101} // fill-array
            p226kd.d.f62836Y = r0
            r0 = 5
            byte[] r0 = new byte[r0]
            r0 = {x002e: FILL_ARRAY_DATA , data: [102, 97, 108, 115, 101} // fill-array
            p226kd.d.f62837Z = r0
            return
    }

    public d(p174i2.a r3, int r4, p303od.p r5, p282nd.c r6) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            r4 = 34
            r2.f62846y = r4
            r2.f62845x = r6
            r4 = 1
            r2.f62844V = r4
            java.lang.Object r5 = r3.f59552b
            byte[] r5 = (byte[]) r5
            java.lang.String r6 = "Trying to call same allocXxx() method second time"
            if (r5 != 0) goto L5f
            java.lang.Object r5 = r3.f59551a
            nd.a r5 = (p282nd.a) r5
            byte[] r0 = r5.a(r4)
            r3.f59552b = r0
            r2.f62838H = r0
            int r0 = r0.length
            r2.f62840M = r0
            int r0 = r0 >> 3
            r2.f62841Q = r0
            java.lang.Object r0 = r3.f59554d
            char[] r0 = (char[]) r0
            if (r0 != 0) goto L59
            int[] r6 = p282nd.a.f65857d
            r6 = r6[r4]
            if (r6 <= 0) goto L34
            goto L35
        L34:
            r6 = 0
        L35:
            char[][] r5 = r5.f65859b
            r0 = r5[r4]
            if (r0 == 0) goto L43
            int r1 = r0.length
            if (r1 >= r6) goto L3f
            goto L43
        L3f:
            r6 = 0
            r5[r4] = r6
            goto L45
        L43:
            char[] r0 = new char[r6]
        L45:
            r3.f59554d = r0
            r2.f62842T = r0
            int r3 = r0.length
            r2.f62843U = r3
            com.fasterxml.jackson.core.f$b r3 = com.fasterxml.jackson.core.f.b.ESCAPE_NON_ASCII
            boolean r3 = r2.M0(r3)
            if (r3 == 0) goto L58
            r3 = 127(0x7f, float:1.78E-43)
            r2.f62825h = r3
        L58:
            return
        L59:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>(r6)
            throw r2
        L5f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>(r6)
            throw r2
    }

    public static int T0(Bd.f r3, byte[] r4, int r5, int r6, int r7) throws java.io.IOException {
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
            int r0 = r4.f62839L
            int r0 = r0 + 6
            int r1 = r4.f62840M
            if (r0 < r1) goto L10
            r4.Q0()
        L10:
            boolean r0 = r4.f59780c
            if (r0 == 0) goto L36
            int r0 = r4.f62839L
            int r0 = r0 + 8
            if (r0 < r1) goto L1d
            r4.Q0()
        L1d:
            byte[] r0 = r4.f62838H
            int r1 = r4.f62839L
            int r2 = r1 + 1
            r4.f62839L = r2
            byte r3 = r4.f62846y
            r0[r1] = r3
            int r5 = p205jd.d.g(r0, r5, r2)
            byte[] r0 = r4.f62838H
            int r1 = r5 + 1
            r4.f62839L = r1
            r0[r5] = r3
            return
        L36:
            byte[] r0 = r4.f62838H
            int r1 = r4.f62839L
            int r5 = p205jd.d.g(r0, r5, r1)
            r4.f62839L = r5
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void G(char r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.f62839L
            int r0 = r0 + 3
            int r1 = r4.f62840M
            if (r0 < r1) goto Lb
            r4.Q0()
        Lb:
            byte[] r0 = r4.f62838H
            r1 = 127(0x7f, float:1.78E-43)
            if (r5 > r1) goto L1b
            int r1 = r4.f62839L
            int r2 = r1 + 1
            r4.f62839L = r2
            byte r4 = (byte) r5
            r0[r1] = r4
            return
        L1b:
            r1 = 2048(0x800, float:2.87E-42)
            if (r5 >= r1) goto L38
            int r1 = r4.f62839L
            int r2 = r1 + 1
            r4.f62839L = r2
            int r3 = r5 >> 6
            r3 = r3 | 192(0xc0, float:2.69E-43)
            byte r3 = (byte) r3
            r0[r1] = r3
            int r1 = r1 + 2
            r4.f62839L = r1
            r4 = r5 & 63
            r4 = r4 | 128(0x80, float:1.8E-43)
            byte r4 = (byte) r4
            r0[r2] = r4
            return
        L38:
            r0 = 0
            r1 = 0
            r4.S0(r5, r1, r1, r0)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void L(java.lang.String r15) throws java.io.IOException {
            r14 = this;
            int r0 = r15.length()
            char[] r1 = r14.f62842T
            int r2 = r1.length
            r3 = 0
            if (r0 > r2) goto L11
            r15.getChars(r3, r0, r1, r3)
            r14.c0(r1, r0)
            return
        L11:
            int r2 = r1.length
            if (r0 > r2) goto L1b
            r15.getChars(r3, r0, r1, r3)
            r14.c0(r1, r0)
            return
        L1b:
            int r4 = r14.f62840M
            int r5 = r4 >> 2
            int r6 = r4 >> 4
            int r5 = r5 + r6
            int r2 = java.lang.Math.min(r2, r5)
            int r5 = r2 * 3
            r6 = r3
        L29:
            if (r0 <= 0) goto L90
            int r7 = java.lang.Math.min(r2, r0)
            int r8 = r6 + r7
            r15.getChars(r6, r8, r1, r3)
            int r8 = r14.f62839L
            int r8 = r8 + r5
            if (r8 <= r4) goto L3c
            r14.Q0()
        L3c:
            r8 = 1
            if (r7 <= r8) goto L4f
            int r8 = r7 + (-1)
            char r8 = r1[r8]
            r9 = 55296(0xd800, float:7.7486E-41)
            if (r8 < r9) goto L4f
            r9 = 56319(0xdbff, float:7.892E-41)
            if (r8 > r9) goto L4f
            int r7 = r7 + (-1)
        L4f:
            r8 = r3
        L50:
            if (r8 >= r7) goto L8d
        L52:
            char r9 = r1[r8]
            r10 = 127(0x7f, float:1.78E-43)
            if (r9 <= r10) goto L7e
            int r8 = r8 + 1
            r10 = 2048(0x800, float:2.87E-42)
            if (r9 >= r10) goto L79
            byte[] r10 = r14.f62838H
            int r11 = r14.f62839L
            int r12 = r11 + 1
            r14.f62839L = r12
            int r13 = r9 >> 6
            r13 = r13 | 192(0xc0, float:2.69E-43)
            byte r13 = (byte) r13
            r10[r11] = r13
            int r11 = r11 + 2
            r14.f62839L = r11
            r9 = r9 & 63
            r9 = r9 | 128(0x80, float:1.8E-43)
            byte r9 = (byte) r9
            r10[r12] = r9
            goto L50
        L79:
            int r8 = r14.S0(r9, r8, r7, r1)
            goto L50
        L7e:
            byte[] r10 = r14.f62838H
            int r11 = r14.f62839L
            int r12 = r11 + 1
            r14.f62839L = r12
            byte r9 = (byte) r9
            r10[r11] = r9
            int r8 = r8 + 1
            if (r8 < r7) goto L52
        L8d:
            int r6 = r6 + r7
            int r0 = r0 - r7
            goto L29
        L90:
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
            if (r0 == r1) goto L32
            r1 = 2
            if (r0 == r1) goto L2f
            r1 = 3
            if (r0 == r1) goto L20
            r1 = 5
            if (r0 == r1) goto L1b
            goto L2e
        L1b:
            r3.N0(r4)
            r3 = 0
            throw r3
        L20:
            jd.e r4 = r3.f62826j
            if (r4 == 0) goto L2e
            byte[] r4 = r4.d()
            int r0 = r4.length
            if (r0 <= 0) goto L2e
            r3.W0(r4)
        L2e:
            return
        L2f:
            r4 = 58
            goto L34
        L32:
            r4 = 44
        L34:
            int r0 = r3.f62839L
            int r1 = r3.f62840M
            if (r0 < r1) goto L3d
            r3.Q0()
        L3d:
            byte[] r0 = r3.f62838H
            int r1 = r3.f62839L
            int r2 = r1 + 1
            r3.f62839L = r2
            r0[r1] = r4
            return
    }

    public final void Q0() throws java.io.IOException {
            r3 = this;
            int r0 = r3.f62839L
            if (r0 <= 0) goto Le
            r1 = 0
            r3.f62839L = r1
            nd.c r2 = r3.f62845x
            byte[] r3 = r3.f62838H
            r2.write(r3, r1, r0)
        Le:
            return
    }

    public final int R0(int r5, int r6) throws java.io.IOException {
            r4 = this;
            byte[] r4 = r4.f62838H
            r0 = 55296(0xd800, float:7.7486E-41)
            if (r5 < r0) goto L41
            r0 = 57343(0xdfff, float:8.0355E-41)
            if (r5 > r0) goto L41
            int r0 = r6 + 1
            r1 = 92
            r4[r6] = r1
            int r1 = r6 + 2
            r2 = 117(0x75, float:1.64E-43)
            r4[r0] = r2
            int r0 = r6 + 3
            int r2 = r5 >> 12
            r2 = r2 & 15
            byte[] r3 = p226kd.d.f62834W
            r2 = r3[r2]
            r4[r1] = r2
            int r1 = r6 + 4
            int r2 = r5 >> 8
            r2 = r2 & 15
            r2 = r3[r2]
            r4[r0] = r2
            int r0 = r6 + 5
            int r2 = r5 >> 4
            r2 = r2 & 15
            r2 = r3[r2]
            r4[r1] = r2
            int r6 = r6 + 6
            r5 = r5 & 15
            r5 = r3[r5]
            r4[r0] = r5
            return r6
        L41:
            int r0 = r6 + 1
            int r1 = r5 >> 12
            r1 = r1 | 224(0xe0, float:3.14E-43)
            byte r1 = (byte) r1
            r4[r6] = r1
            int r1 = r6 + 2
            int r2 = r5 >> 6
            r2 = r2 & 63
            r2 = r2 | 128(0x80, float:1.8E-43)
            byte r2 = (byte) r2
            r4[r0] = r2
            int r6 = r6 + 3
            r5 = r5 & 63
            r5 = r5 | 128(0x80, float:1.8E-43)
            byte r5 = (byte) r5
            r4[r1] = r5
            return r6
    }

    @Override // com.fasterxml.jackson.core.f
    public final void S(p205jd.e r2) throws java.io.IOException {
            r1 = this;
            byte[] r2 = r2.d()
            int r0 = r2.length
            if (r0 <= 0) goto La
            r1.W0(r2)
        La:
            return
    }

    public final int S0(int r4, int r5, int r6, char[] r7) throws java.io.IOException {
            r3 = this;
            r0 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r0) goto L96
            r1 = 57343(0xdfff, float:8.0355E-41)
            if (r4 > r1) goto L96
            r2 = 0
            if (r5 >= r6) goto L84
            if (r7 == 0) goto L84
            char r6 = r7[r5]
            r7 = 56320(0xdc00, float:7.8921E-41)
            if (r6 < r7) goto L62
            if (r6 > r1) goto L62
            int r4 = r4 - r0
            int r4 = r4 << 10
            r0 = 65536(0x10000, float:9.1835E-41)
            int r4 = r4 + r0
            int r6 = r6 - r7
            int r6 = r6 + r4
            int r4 = r3.f62839L
            int r4 = r4 + 4
            int r7 = r3.f62840M
            if (r4 <= r7) goto L2b
            r3.Q0()
        L2b:
            byte[] r4 = r3.f62838H
            int r7 = r3.f62839L
            int r0 = r7 + 1
            r3.f62839L = r0
            int r1 = r6 >> 18
            r1 = r1 | 240(0xf0, float:3.36E-43)
            byte r1 = (byte) r1
            r4[r7] = r1
            int r1 = r7 + 2
            r3.f62839L = r1
            int r2 = r6 >> 12
            r2 = r2 & 63
            r2 = r2 | 128(0x80, float:1.8E-43)
            byte r2 = (byte) r2
            r4[r0] = r2
            int r0 = r7 + 3
            r3.f62839L = r0
            int r2 = r6 >> 6
            r2 = r2 & 63
            r2 = r2 | 128(0x80, float:1.8E-43)
            byte r2 = (byte) r2
            r4[r1] = r2
            int r7 = r7 + 4
            r3.f62839L = r7
            r3 = r6 & 63
            r3 = r3 | 128(0x80, float:1.8E-43)
            byte r3 = (byte) r3
            r4[r0] = r3
            int r5 = r5 + 1
            return r5
        L62:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Incomplete surrogate pair: first char 0x"
            r5.<init>(r7)
            java.lang.String r4 = java.lang.Integer.toHexString(r4)
            r5.append(r4)
            java.lang.String r4 = ", second 0x"
            r5.append(r4)
            java.lang.String r4 = java.lang.Integer.toHexString(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.a(r4)
            throw r2
        L84:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "Split surrogate on writeRaw() input (last character): first character 0x%4x"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            r3.a(r4)
            throw r2
        L96:
            byte[] r6 = r3.f62838H
            int r7 = r3.f62839L
            int r0 = r7 + 1
            r3.f62839L = r0
            int r1 = r4 >> 12
            r1 = r1 | 224(0xe0, float:3.14E-43)
            byte r1 = (byte) r1
            r6[r7] = r1
            int r1 = r7 + 2
            r3.f62839L = r1
            int r2 = r4 >> 6
            r2 = r2 & 63
            r2 = r2 | 128(0x80, float:1.8E-43)
            byte r2 = (byte) r2
            r6[r0] = r2
            int r7 = r7 + 3
            r3.f62839L = r7
            r3 = r4 & 63
            r3 = r3 | 128(0x80, float:1.8E-43)
            byte r3 = (byte) r3
            r6[r1] = r3
            return r5
    }

    public final int U0(com.fasterxml.jackson.core.a r13, Bd.f r14, byte[] r15) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r12 = this;
            int r0 = r12.f62840M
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
            int r6 = T0(r14, r15, r5, r6, r4)
            if (r6 >= r8) goto L3c
            if (r6 <= 0) goto L3b
            int r14 = r12.f62839L
            if (r14 <= r0) goto L20
            r12.Q0()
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
            byte[] r15 = r12.f62838H
            int r0 = r12.f62839L
            int r13 = r13.c(r14, r2, r0, r15)
            r12.f62839L = r13
        L3b:
            return r7
        L3c:
            int r4 = r6 + (-3)
            r5 = r3
        L3f:
            int r9 = r12.f62839L
            if (r9 <= r0) goto L46
            r12.Q0()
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
            byte[] r9 = r12.f62838H
            int r10 = r12.f62839L
            int r8 = r13.a(r9, r8, r10)
            r12.f62839L = r8
            int r1 = r1 + (-1)
            if (r1 > 0) goto Ld
            byte[] r1 = r12.f62838H
            int r9 = r8 + 1
            r12.f62839L = r9
            r10 = 92
            r1[r8] = r10
            int r8 = r8 + 2
            r12.f62839L = r8
            r8 = 110(0x6e, float:1.54E-43)
            r1[r9] = r8
            int r1 = r13.f52458g
            int r1 = r1 >> r2
            goto Ld
    }

    public final int V0(com.fasterxml.jackson.core.a r12, Bd.f r13, byte[] r14, int r15) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r11 = this;
            int r0 = r11.f62840M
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
            int r6 = T0(r13, r14, r5, r6, r15)
            if (r6 >= r7) goto L19
            r5 = r4
            goto L5e
        L19:
            int r3 = r6 + (-3)
            r5 = r4
        L1c:
            int r8 = r11.f62839L
            if (r8 <= r0) goto L23
            r11.Q0()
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
            byte[] r8 = r11.f62838H
            int r9 = r11.f62839L
            int r7 = r12.a(r8, r7, r9)
            r11.f62839L = r7
            int r1 = r1 + (-1)
            if (r1 > 0) goto Lc
            byte[] r1 = r11.f62838H
            int r8 = r7 + 1
            r11.f62839L = r8
            r9 = 92
            r1[r7] = r9
            int r7 = r7 + 2
            r11.f62839L = r7
            r7 = 110(0x6e, float:1.54E-43)
            r1[r8] = r7
            int r1 = r12.f52458g
            int r1 = r1 >> r2
            goto Lc
        L5e:
            if (r15 <= 0) goto L88
            int r13 = T0(r13, r14, r5, r6, r15)
            if (r13 <= 0) goto L88
            int r1 = r11.f62839L
            if (r1 <= r0) goto L6d
            r11.Q0()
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
            byte[] r13 = r11.f62838H
            int r14 = r11.f62839L
            int r12 = r12.c(r0, r2, r14, r13)
            r11.f62839L = r12
            int r15 = r15 - r2
        L88:
            return r15
    }

    public final void W0(byte[] r5) throws java.io.IOException {
            r4 = this;
            int r0 = r5.length
            int r1 = r4.f62839L
            int r1 = r1 + r0
            int r2 = r4.f62840M
            r3 = 0
            if (r1 <= r2) goto L16
            r4.Q0()
            r1 = 512(0x200, float:7.17E-43)
            if (r0 <= r1) goto L16
            nd.c r4 = r4.f62845x
            r4.write(r5, r3, r0)
            return
        L16:
            byte[] r1 = r4.f62838H
            int r2 = r4.f62839L
            java.lang.System.arraycopy(r5, r3, r1, r2, r0)
            int r5 = r4.f62839L
            int r5 = r5 + r0
            r4.f62839L = r5
            return
    }

    public final int X0(int r6, int r7) throws java.io.IOException {
            r5 = this;
            byte[] r5 = r5.f62838H
            int r0 = r7 + 1
            r1 = 92
            r5[r7] = r1
            int r1 = r7 + 2
            r2 = 117(0x75, float:1.64E-43)
            r5[r0] = r2
            r0 = 255(0xff, float:3.57E-43)
            byte[] r2 = p226kd.d.f62834W
            if (r6 <= r0) goto L2b
            int r0 = r6 >> 8
            r3 = r0 & 255(0xff, float:3.57E-43)
            int r4 = r7 + 3
            int r3 = r3 >> 4
            r3 = r2[r3]
            r5[r1] = r3
            int r7 = r7 + 4
            r0 = r0 & 15
            r0 = r2[r0]
            r5[r4] = r0
            r6 = r6 & 255(0xff, float:3.57E-43)
            goto L35
        L2b:
            int r0 = r7 + 3
            r3 = 48
            r5[r1] = r3
            int r7 = r7 + 4
            r5[r0] = r3
        L35:
            int r0 = r7 + 1
            int r1 = r6 >> 4
            r1 = r2[r1]
            r5[r7] = r1
            int r7 = r7 + 2
            r6 = r6 & 15
            r6 = r2[r6]
            r5[r0] = r6
            return r7
    }

    public final void Y0() throws java.io.IOException {
            r5 = this;
            int r0 = r5.f62839L
            r1 = 4
            int r0 = r0 + r1
            int r2 = r5.f62840M
            if (r0 < r2) goto Lb
            r5.Q0()
        Lb:
            byte[] r0 = r5.f62838H
            int r2 = r5.f62839L
            byte[] r3 = p226kd.d.f62835X
            r4 = 0
            java.lang.System.arraycopy(r3, r4, r0, r2, r1)
            int r0 = r5.f62839L
            int r0 = r0 + r1
            r5.f62839L = r0
            return
    }

    public final void Z0(java.lang.String r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.f62839L
            int r1 = r4.f62840M
            if (r0 < r1) goto L9
            r4.Q0()
        L9:
            byte[] r0 = r4.f62838H
            int r2 = r4.f62839L
            int r3 = r2 + 1
            r4.f62839L = r3
            byte r3 = r4.f62846y
            r0[r2] = r3
            r4.L(r5)
            int r5 = r4.f62839L
            if (r5 < r1) goto L1f
            r4.Q0()
        L1f:
            byte[] r5 = r4.f62838H
            int r0 = r4.f62839L
            int r1 = r0 + 1
            r4.f62839L = r1
            r5[r0] = r3
            return
    }

    public final void a1(int r11, int r12, java.lang.String r13) throws java.io.IOException {
            r10 = this;
            int r12 = r12 + r11
            int r0 = r10.f62839L
            byte[] r1 = r10.f62838H
            int[] r2 = r10.f62824g
        L7:
            r3 = 127(0x7f, float:1.78E-43)
            if (r11 >= r12) goto L1f
            char r4 = r13.charAt(r11)
            if (r4 > r3) goto L1f
            r5 = r2[r4]
            if (r5 == 0) goto L16
            goto L1f
        L16:
            int r3 = r0 + 1
            byte r4 = (byte) r4
            r1[r0] = r4
            int r11 = r11 + 1
            r0 = r3
            goto L7
        L1f:
            r10.f62839L = r0
            if (r11 >= r12) goto Le1
            int r1 = r10.f62825h
            r2 = 2047(0x7ff, float:2.868E-42)
            r4 = 92
            int r5 = r10.f62840M
            if (r1 != 0) goto L83
            int r1 = r12 - r11
            int r1 = r1 * 6
            int r1 = r1 + r0
            if (r1 <= r5) goto L37
            r10.Q0()
        L37:
            int r0 = r10.f62839L
            byte[] r1 = r10.f62838H
            int[] r5 = r10.f62824g
        L3d:
            if (r11 >= r12) goto L80
            int r6 = r11 + 1
            char r11 = r13.charAt(r11)
            if (r11 > r3) goto L65
            r7 = r5[r11]
            if (r7 != 0) goto L53
            int r7 = r0 + 1
            byte r11 = (byte) r11
            r1[r0] = r11
            r11 = r6
            r0 = r7
            goto L3d
        L53:
            if (r7 <= 0) goto L60
            int r11 = r0 + 1
            r1[r0] = r4
            int r0 = r0 + 2
            byte r7 = (byte) r7
            r1[r11] = r7
        L5e:
            r11 = r6
            goto L3d
        L60:
            int r0 = r10.X0(r11, r0)
            goto L5e
        L65:
            if (r11 > r2) goto L7a
            int r7 = r0 + 1
            int r8 = r11 >> 6
            r8 = r8 | 192(0xc0, float:2.69E-43)
            byte r8 = (byte) r8
            r1[r0] = r8
            int r0 = r0 + 2
            r11 = r11 & 63
            r11 = r11 | 128(0x80, float:1.8E-43)
            byte r11 = (byte) r11
            r1[r7] = r11
            goto L5e
        L7a:
            int r11 = r10.R0(r11, r0)
            r0 = r11
            goto L5e
        L80:
            r10.f62839L = r0
            return
        L83:
            int r1 = r12 - r11
            int r1 = r1 * 6
            int r1 = r1 + r0
            if (r1 <= r5) goto L8d
            r10.Q0()
        L8d:
            int r0 = r10.f62839L
            byte[] r1 = r10.f62838H
            int[] r5 = r10.f62824g
            int r6 = r10.f62825h
        L95:
            if (r11 >= r12) goto Ldf
            int r7 = r11 + 1
            char r11 = r13.charAt(r11)
            if (r11 > r3) goto Lbd
            r8 = r5[r11]
            if (r8 != 0) goto Lab
            int r8 = r0 + 1
            byte r11 = (byte) r11
            r1[r0] = r11
            r11 = r7
            r0 = r8
            goto L95
        Lab:
            if (r8 <= 0) goto Lb8
            int r11 = r0 + 1
            r1[r0] = r4
            int r0 = r0 + 2
            byte r8 = (byte) r8
            r1[r11] = r8
        Lb6:
            r11 = r7
            goto L95
        Lb8:
            int r0 = r10.X0(r11, r0)
            goto Lb6
        Lbd:
            if (r11 <= r6) goto Lc4
            int r0 = r10.X0(r11, r0)
            goto Lb6
        Lc4:
            if (r11 > r2) goto Ld9
            int r8 = r0 + 1
            int r9 = r11 >> 6
            r9 = r9 | 192(0xc0, float:2.69E-43)
            byte r9 = (byte) r9
            r1[r0] = r9
            int r0 = r0 + 2
            r11 = r11 & 63
            r11 = r11 | 128(0x80, float:1.8E-43)
            byte r11 = (byte) r11
            r1[r8] = r11
            goto Lb6
        Ld9:
            int r11 = r10.R0(r11, r0)
            r0 = r11
            goto Lb6
        Ldf:
            r10.f62839L = r0
        Le1:
            return
    }

    public final void b1(char[] r11, int r12, int r13) throws java.io.IOException {
            r10 = this;
            int r13 = r13 + r12
            int r0 = r10.f62839L
            byte[] r1 = r10.f62838H
            int[] r2 = r10.f62824g
        L7:
            r3 = 127(0x7f, float:1.78E-43)
            if (r12 >= r13) goto L1d
            char r4 = r11[r12]
            if (r4 > r3) goto L1d
            r5 = r2[r4]
            if (r5 == 0) goto L14
            goto L1d
        L14:
            int r3 = r0 + 1
            byte r4 = (byte) r4
            r1[r0] = r4
            int r12 = r12 + 1
            r0 = r3
            goto L7
        L1d:
            r10.f62839L = r0
            if (r12 >= r13) goto Ldb
            int r1 = r10.f62825h
            r2 = 2047(0x7ff, float:2.868E-42)
            r4 = 92
            int r5 = r10.f62840M
            if (r1 != 0) goto L7f
            int r1 = r13 - r12
            int r1 = r1 * 6
            int r1 = r1 + r0
            if (r1 <= r5) goto L35
            r10.Q0()
        L35:
            int r0 = r10.f62839L
            byte[] r1 = r10.f62838H
            int[] r5 = r10.f62824g
        L3b:
            if (r12 >= r13) goto L7c
            int r6 = r12 + 1
            char r12 = r11[r12]
            if (r12 > r3) goto L61
            r7 = r5[r12]
            if (r7 != 0) goto L4f
            int r7 = r0 + 1
            byte r12 = (byte) r12
            r1[r0] = r12
            r12 = r6
            r0 = r7
            goto L3b
        L4f:
            if (r7 <= 0) goto L5c
            int r12 = r0 + 1
            r1[r0] = r4
            int r0 = r0 + 2
            byte r7 = (byte) r7
            r1[r12] = r7
        L5a:
            r12 = r6
            goto L3b
        L5c:
            int r0 = r10.X0(r12, r0)
            goto L5a
        L61:
            if (r12 > r2) goto L76
            int r7 = r0 + 1
            int r8 = r12 >> 6
            r8 = r8 | 192(0xc0, float:2.69E-43)
            byte r8 = (byte) r8
            r1[r0] = r8
            int r0 = r0 + 2
            r12 = r12 & 63
            r12 = r12 | 128(0x80, float:1.8E-43)
            byte r12 = (byte) r12
            r1[r7] = r12
            goto L5a
        L76:
            int r12 = r10.R0(r12, r0)
            r0 = r12
            goto L5a
        L7c:
            r10.f62839L = r0
            return
        L7f:
            int r1 = r13 - r12
            int r1 = r1 * 6
            int r1 = r1 + r0
            if (r1 <= r5) goto L89
            r10.Q0()
        L89:
            int r0 = r10.f62839L
            byte[] r1 = r10.f62838H
            int[] r5 = r10.f62824g
            int r6 = r10.f62825h
        L91:
            if (r12 >= r13) goto Ld9
            int r7 = r12 + 1
            char r12 = r11[r12]
            if (r12 > r3) goto Lb7
            r8 = r5[r12]
            if (r8 != 0) goto La5
            int r8 = r0 + 1
            byte r12 = (byte) r12
            r1[r0] = r12
            r12 = r7
            r0 = r8
            goto L91
        La5:
            if (r8 <= 0) goto Lb2
            int r12 = r0 + 1
            r1[r0] = r4
            int r0 = r0 + 2
            byte r8 = (byte) r8
            r1[r12] = r8
        Lb0:
            r12 = r7
            goto L91
        Lb2:
            int r0 = r10.X0(r12, r0)
            goto Lb0
        Lb7:
            if (r12 <= r6) goto Lbe
            int r0 = r10.X0(r12, r0)
            goto Lb0
        Lbe:
            if (r12 > r2) goto Ld3
            int r8 = r0 + 1
            int r9 = r12 >> 6
            r9 = r9 | 192(0xc0, float:2.69E-43)
            byte r9 = (byte) r9
            r1[r0] = r9
            int r0 = r0 + 2
            r12 = r12 & 63
            r12 = r12 | 128(0x80, float:1.8E-43)
            byte r12 = (byte) r12
            r1[r8] = r12
            goto Lb0
        Ld3:
            int r12 = r10.R0(r12, r0)
            r0 = r12
            goto Lb0
        Ld9:
            r10.f62839L = r0
        Ldb:
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void c0(char[] r10, int r11) throws java.io.IOException {
            r9 = this;
            int r0 = r11 + r11
            int r0 = r0 + r11
            int r1 = r9.f62839L
            int r1 = r1 + r0
            r2 = 0
            r3 = 2048(0x800, float:2.87E-42)
            r4 = 128(0x80, float:1.8E-43)
            int r5 = r9.f62840M
            if (r1 <= r5) goto L5e
            if (r5 >= r0) goto L5b
            byte[] r0 = r9.f62838H
        L13:
            if (r2 >= r11) goto L99
        L15:
            char r1 = r10[r2]
            if (r1 < r4) goto L46
            int r1 = r9.f62839L
            int r1 = r1 + 3
            if (r1 < r5) goto L22
            r9.Q0()
        L22:
            int r1 = r2 + 1
            char r2 = r10[r2]
            if (r2 >= r3) goto L41
            int r6 = r9.f62839L
            int r7 = r6 + 1
            r9.f62839L = r7
            int r8 = r2 >> 6
            r8 = r8 | 192(0xc0, float:2.69E-43)
            byte r8 = (byte) r8
            r0[r6] = r8
            int r6 = r6 + 2
            r9.f62839L = r6
            r2 = r2 & 63
            r2 = r2 | r4
            byte r2 = (byte) r2
            r0[r7] = r2
        L3f:
            r2 = r1
            goto L13
        L41:
            int r1 = r9.S0(r2, r1, r11, r10)
            goto L3f
        L46:
            int r6 = r9.f62839L
            if (r6 < r5) goto L4d
            r9.Q0()
        L4d:
            int r6 = r9.f62839L
            int r7 = r6 + 1
            r9.f62839L = r7
            byte r1 = (byte) r1
            r0[r6] = r1
            int r2 = r2 + 1
            if (r2 < r11) goto L15
            goto L99
        L5b:
            r9.Q0()
        L5e:
            if (r2 >= r11) goto L99
        L60:
            char r0 = r10[r2]
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 <= r1) goto L8a
            int r2 = r2 + 1
            if (r0 >= r3) goto L84
            byte[] r1 = r9.f62838H
            int r5 = r9.f62839L
            int r6 = r5 + 1
            r9.f62839L = r6
            int r7 = r0 >> 6
            r7 = r7 | 192(0xc0, float:2.69E-43)
            byte r7 = (byte) r7
            r1[r5] = r7
            int r5 = r5 + 2
            r9.f62839L = r5
            r0 = r0 & 63
            r0 = r0 | r4
            byte r0 = (byte) r0
            r1[r6] = r0
            goto L5e
        L84:
            int r0 = r9.S0(r0, r2, r11, r10)
            r2 = r0
            goto L5e
        L8a:
            byte[] r1 = r9.f62838H
            int r5 = r9.f62839L
            int r6 = r5 + 1
            r9.f62839L = r6
            byte r0 = (byte) r0
            r1[r5] = r0
            int r2 = r2 + 1
            if (r2 < r11) goto L60
        L99:
            return
    }

    public final void c1(java.lang.String r7, boolean r8) throws java.io.IOException {
            r6 = this;
            byte r0 = r6.f62846y
            int r1 = r6.f62840M
            if (r8 == 0) goto L17
            int r2 = r6.f62839L
            if (r2 < r1) goto Ld
            r6.Q0()
        Ld:
            byte[] r2 = r6.f62838H
            int r3 = r6.f62839L
            int r4 = r3 + 1
            r6.f62839L = r4
            r2[r3] = r0
        L17:
            int r2 = r7.length()
            r3 = 0
        L1c:
            if (r2 <= 0) goto L32
            int r4 = r6.f62841Q
            int r4 = java.lang.Math.min(r4, r2)
            int r5 = r6.f62839L
            int r5 = r5 + r4
            if (r5 <= r1) goto L2c
            r6.Q0()
        L2c:
            r6.a1(r3, r4, r7)
            int r3 = r3 + r4
            int r2 = r2 - r4
            goto L1c
        L32:
            if (r8 == 0) goto L45
            int r7 = r6.f62839L
            if (r7 < r1) goto L3b
            r6.Q0()
        L3b:
            byte[] r7 = r6.f62838H
            int r8 = r6.f62839L
            int r1 = r8 + 1
            r6.f62839L = r1
            r7[r8] = r0
        L45:
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r7 = this;
            byte[] r0 = r7.f62838H
            r1 = 1
            if (r0 == 0) goto L1e
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.AUTO_CLOSE_JSON_CONTENT
            boolean r0 = r7.M0(r0)
            if (r0 == 0) goto L1e
        Ld:
            kd.c r0 = r7.f59781d
            int r0 = r0.f52475a
            if (r0 != r1) goto L17
            r7.l()
            goto Ld
        L17:
            r2 = 2
            if (r0 != r2) goto L1e
            r7.m()
            goto Ld
        L1e:
            r7.Q0()
            r0 = 0
            r7.f62839L = r0
            nd.c r0 = r7.f62845x
            i2.a r2 = r7.f62823f
            if (r0 == 0) goto L3b
            r2.getClass()
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.AUTO_CLOSE_TARGET
            boolean r0 = r7.M0(r0)
            if (r0 == 0) goto L36
            goto L3b
        L36:
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.FLUSH_PASSED_TO_STREAM
            r7.M0(r0)
        L3b:
            byte[] r0 = r7.f62838H
            java.lang.String r3 = "Trying to release buffer smaller than original"
            r4 = 0
            if (r0 == 0) goto L63
            boolean r5 = r7.f62844V
            if (r5 == 0) goto L63
            r7.f62838H = r4
            java.lang.Object r5 = r2.f59552b
            byte[] r5 = (byte[]) r5
            if (r0 == r5) goto L59
            int r6 = r0.length
            int r5 = r5.length
            if (r6 < r5) goto L53
            goto L59
        L53:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r3)
            throw r7
        L59:
            r2.f59552b = r4
            java.lang.Object r5 = r2.f59551a
            nd.a r5 = (p282nd.a) r5
            byte[][] r5 = r5.f65858a
            r5[r1] = r0
        L63:
            char[] r0 = r7.f62842T
            if (r0 == 0) goto L84
            r7.f62842T = r4
            java.lang.Object r7 = r2.f59554d
            char[] r7 = (char[]) r7
            if (r0 == r7) goto L7a
            int r5 = r0.length
            int r7 = r7.length
            if (r5 < r7) goto L74
            goto L7a
        L74:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r3)
            throw r7
        L7a:
            r2.f59554d = r4
            java.lang.Object r7 = r2.f59551a
            nd.a r7 = (p282nd.a) r7
            char[][] r7 = r7.f65859b
            r7[r1] = r0
        L84:
            return
    }

    public final void d1(char[] r4, int r5, int r6) throws java.io.IOException {
            r3 = this;
        L0:
            int r0 = r3.f62841Q
            int r0 = java.lang.Math.min(r0, r6)
            int r1 = r3.f62839L
            int r1 = r1 + r0
            int r2 = r3.f62840M
            if (r1 <= r2) goto L10
            r3.Q0()
        L10:
            r3.b1(r4, r5, r0)
            int r5 = r5 + r0
            int r6 = r6 - r0
            if (r6 > 0) goto L0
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
            int r0 = r5.f62839L
            int r1 = r5.f62840M
            if (r0 < r1) goto L4a
            r5.Q0()
        L4a:
            byte[] r0 = r5.f62838H
            int r1 = r5.f62839L
            int r2 = r1 + 1
            r5.f62839L = r2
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
            int r0 = r3.f62839L
            int r1 = r3.f62840M
            if (r0 < r1) goto L1e
            r3.Q0()
        L1e:
            byte[] r0 = r3.f62838H
            int r1 = r3.f62839L
            int r2 = r1 + 1
            r3.f62839L = r2
            r3 = 123(0x7b, float:1.72E-43)
            r0[r1] = r3
            return
    }

    @Override // java.io.Flushable
    public final void flush() throws java.io.IOException {
            r1 = this;
            r1.Q0()
            nd.c r0 = r1.f62845x
            if (r0 == 0) goto Lc
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.FLUSH_PASSED_TO_STREAM
            r1.M0(r0)
        Lc:
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final int i(com.fasterxml.jackson.core.a r7, Bd.f r8, int r9) throws java.io.IOException, com.fasterxml.jackson.core.e {
            r6 = this;
            java.lang.String r0 = "Too few bytes available: missing "
            java.lang.String r1 = "write a binary value"
            r6.L0(r1)
            int r1 = r6.f62839L
            int r2 = r6.f62840M
            if (r1 < r2) goto L10
            r6.Q0()
        L10:
            byte[] r1 = r6.f62838H
            int r3 = r6.f62839L
            int r4 = r3 + 1
            r6.f62839L = r4
            byte r4 = r6.f62846y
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
            int r9 = r6.U0(r7, r8, r3)     // Catch: java.lang.Throwable -> L6f
            goto L3c
        L36:
            int r7 = r6.V0(r7, r8, r3, r9)     // Catch: java.lang.Throwable -> L6f
            if (r7 > 0) goto L51
        L3c:
            r1.b(r3)
            int r7 = r6.f62839L
            if (r7 < r2) goto L46
            r6.Q0()
        L46:
            byte[] r7 = r6.f62838H
            int r8 = r6.f62839L
            int r0 = r8 + 1
            r6.f62839L = r0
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
            int r0 = r9.f62839L
            int r1 = r9.f62840M
            if (r0 < r1) goto Le
            r9.Q0()
        Le:
            byte[] r0 = r9.f62838H
            int r2 = r9.f62839L
            int r3 = r2 + 1
            r9.f62839L = r3
            byte r3 = r9.f62846y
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
            int r6 = r9.f62839L
            if (r6 <= r2) goto L2c
            r9.Q0()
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
            byte[] r7 = r9.f62838H
            int r8 = r9.f62839L
            int r6 = r10.a(r7, r6, r8)
            r9.f62839L = r6
            int r4 = r4 + (-1)
            if (r4 > 0) goto L23
            byte[] r4 = r9.f62838H
            int r7 = r6 + 1
            r9.f62839L = r7
            r8 = 92
            r4[r6] = r8
            int r6 = r6 + 2
            r9.f62839L = r6
            r6 = 110(0x6e, float:1.54E-43)
            r4[r7] = r6
            int r4 = r10.f52458g
            goto L22
        L65:
            int r13 = r13 - r12
            if (r13 <= 0) goto L88
            int r0 = r9.f62839L
            if (r0 <= r2) goto L6f
            r9.Q0()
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
            byte[] r11 = r9.f62838H
            int r0 = r9.f62839L
            int r10 = r10.c(r12, r13, r0, r11)
            r9.f62839L = r10
        L88:
            int r10 = r9.f62839L
            if (r10 < r1) goto L8f
            r9.Q0()
        L8f:
            byte[] r10 = r9.f62838H
            int r11 = r9.f62839L
            int r12 = r11 + 1
            r9.f62839L = r12
            r10[r11] = r3
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void k(boolean r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "write a boolean value"
            r4.L0(r0)
            int r0 = r4.f62839L
            int r0 = r0 + 5
            int r1 = r4.f62840M
            if (r0 < r1) goto L10
            r4.Q0()
        L10:
            if (r5 == 0) goto L15
            byte[] r5 = p226kd.d.f62836Y
            goto L17
        L15:
            byte[] r5 = p226kd.d.f62837Z
        L17:
            int r0 = r5.length
            byte[] r1 = r4.f62838H
            int r2 = r4.f62839L
            r3 = 0
            java.lang.System.arraycopy(r5, r3, r1, r2, r0)
            int r5 = r4.f62839L
            int r5 = r5 + r0
            r4.f62839L = r5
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
            int r0 = r4.f62839L
            int r1 = r4.f62840M
            if (r0 < r1) goto L21
            r4.Q0()
        L21:
            byte[] r0 = r4.f62838H
            int r1 = r4.f62839L
            int r2 = r1 + 1
            r4.f62839L = r2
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
            int r3 = r2.f62839L
            int r0 = r2.f62840M
            if (r3 < r0) goto L22
            r2.Q0()
        L22:
            byte[] r3 = r2.f62838H
            int r0 = r2.f62839L
            int r1 = r0 + 1
            r2.f62839L = r1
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
            int r0 = r4.f62839L
            int r1 = r4.f62840M
            if (r0 < r1) goto L22
            r4.Q0()
        L22:
            byte[] r0 = r4.f62838H
            int r1 = r4.f62839L
            int r3 = r1 + 1
            r4.f62839L = r3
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
    public final void n(java.lang.String r11) throws java.io.IOException {
            r10 = this;
            com.fasterxml.jackson.core.m r0 = r10.f52471a
            byte r1 = r10.f62846y
            r2 = 0
            java.lang.String r3 = "Can not write a field name, expecting a value"
            int r4 = r10.f62843U
            r5 = 4
            int r6 = r10.f62841Q
            r7 = 0
            int r8 = r10.f62840M
            r9 = 1
            if (r0 == 0) goto L7a
            kd.c r0 = r10.f59781d
            int r0 = r0.d(r11)
            if (r0 == r5) goto L76
            if (r0 != r9) goto L22
            com.fasterxml.jackson.core.m r0 = r10.f52471a
            r0.e(r10)
            goto L27
        L22:
            com.fasterxml.jackson.core.m r0 = r10.f52471a
            r0.c(r10)
        L27:
            boolean r0 = r10.f62827k
            if (r0 == 0) goto L2f
            r10.c1(r11, r7)
            return
        L2f:
            int r0 = r11.length()
            if (r0 <= r4) goto L39
            r10.c1(r11, r9)
            return
        L39:
            int r2 = r10.f62839L
            if (r2 < r8) goto L40
            r10.Q0()
        L40:
            byte[] r2 = r10.f62838H
            int r3 = r10.f62839L
            int r4 = r3 + 1
            r10.f62839L = r4
            r2[r3] = r1
            char[] r2 = r10.f62842T
            r11.getChars(r7, r0, r2, r7)
            if (r0 > r6) goto L5f
            int r11 = r10.f62839L
            int r11 = r11 + r0
            if (r11 <= r8) goto L59
            r10.Q0()
        L59:
            char[] r11 = r10.f62842T
            r10.b1(r11, r7, r0)
            goto L64
        L5f:
            char[] r11 = r10.f62842T
            r10.d1(r11, r7, r0)
        L64:
            int r11 = r10.f62839L
            if (r11 < r8) goto L6b
            r10.Q0()
        L6b:
            byte[] r11 = r10.f62838H
            int r0 = r10.f62839L
            int r2 = r0 + 1
            r10.f62839L = r2
            r11[r0] = r1
            return
        L76:
            r10.a(r3)
            throw r2
        L7a:
            kd.c r0 = r10.f59781d
            int r0 = r0.d(r11)
            if (r0 == r5) goto Leb
            if (r0 != r9) goto L97
            int r0 = r10.f62839L
            if (r0 < r8) goto L8b
            r10.Q0()
        L8b:
            byte[] r0 = r10.f62838H
            int r2 = r10.f62839L
            int r3 = r2 + 1
            r10.f62839L = r3
            r3 = 44
            r0[r2] = r3
        L97:
            boolean r0 = r10.f62827k
            if (r0 == 0) goto L9f
            r10.c1(r11, r7)
            return
        L9f:
            int r0 = r11.length()
            if (r0 <= r4) goto La9
            r10.c1(r11, r9)
            return
        La9:
            int r2 = r10.f62839L
            if (r2 < r8) goto Lb0
            r10.Q0()
        Lb0:
            byte[] r2 = r10.f62838H
            int r3 = r10.f62839L
            int r4 = r3 + 1
            r10.f62839L = r4
            r2[r3] = r1
            if (r0 > r6) goto Lc6
            int r4 = r4 + r0
            if (r4 <= r8) goto Lc2
            r10.Q0()
        Lc2:
            r10.a1(r7, r0, r11)
            goto Ld9
        Lc6:
            int r2 = java.lang.Math.min(r6, r0)
            int r3 = r10.f62839L
            int r3 = r3 + r2
            if (r3 <= r8) goto Ld2
            r10.Q0()
        Ld2:
            r10.a1(r7, r2, r11)
            int r7 = r7 + r2
            int r0 = r0 - r2
            if (r0 > 0) goto Lc6
        Ld9:
            int r11 = r10.f62839L
            if (r11 < r8) goto Le0
            r10.Q0()
        Le0:
            byte[] r11 = r10.f62838H
            int r0 = r10.f62839L
            int r2 = r0 + 1
            r10.f62839L = r2
            r11[r0] = r1
            return
        Leb:
            r10.a(r3)
            throw r2
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o(p205jd.e r9) throws java.io.IOException {
            r8 = this;
            com.fasterxml.jackson.core.m r0 = r8.f52471a
            byte r1 = r8.f62846y
            r2 = 0
            java.lang.String r3 = "Can not write a field name, expecting a value"
            r4 = 4
            int r5 = r8.f62840M
            r6 = 1
            if (r0 == 0) goto L5a
            kd.c r0 = r8.f59781d
            java.lang.String r7 = r9.e()
            int r0 = r0.d(r7)
            if (r0 == r4) goto L56
            if (r0 != r6) goto L21
            com.fasterxml.jackson.core.m r0 = r8.f52471a
            r0.e(r8)
            goto L26
        L21:
            com.fasterxml.jackson.core.m r0 = r8.f52471a
            r0.c(r8)
        L26:
            boolean r0 = r8.f62827k
            if (r0 != 0) goto L3b
            int r2 = r8.f62839L
            if (r2 < r5) goto L31
            r8.Q0()
        L31:
            byte[] r2 = r8.f62838H
            int r3 = r8.f62839L
            int r4 = r3 + 1
            r8.f62839L = r4
            r2[r3] = r1
        L3b:
            byte[] r9 = r9.c()
            r8.W0(r9)
            if (r0 != 0) goto L55
            int r9 = r8.f62839L
            if (r9 < r5) goto L4b
            r8.Q0()
        L4b:
            byte[] r9 = r8.f62838H
            int r0 = r8.f62839L
            int r2 = r0 + 1
            r8.f62839L = r2
            r9[r0] = r1
        L55:
            return
        L56:
            r8.a(r3)
            throw r2
        L5a:
            kd.c r0 = r8.f59781d
            java.lang.String r7 = r9.e()
            int r0 = r0.d(r7)
            if (r0 == r4) goto Lcd
            if (r0 != r6) goto L7b
            int r0 = r8.f62839L
            if (r0 < r5) goto L6f
            r8.Q0()
        L6f:
            byte[] r0 = r8.f62838H
            int r2 = r8.f62839L
            int r3 = r2 + 1
            r8.f62839L = r3
            r3 = 44
            r0[r2] = r3
        L7b:
            boolean r0 = r8.f62827k
            if (r0 == 0) goto L97
            byte[] r0 = r8.f62838H
            int r1 = r8.f62839L
            int r0 = r9.a(r1, r0)
            if (r0 >= 0) goto L91
            byte[] r9 = r9.c()
            r8.W0(r9)
            return
        L91:
            int r9 = r8.f62839L
            int r9 = r9 + r0
            r8.f62839L = r9
            return
        L97:
            int r0 = r8.f62839L
            if (r0 < r5) goto L9e
            r8.Q0()
        L9e:
            byte[] r0 = r8.f62838H
            int r2 = r8.f62839L
            int r3 = r2 + 1
            r8.f62839L = r3
            r0[r2] = r1
            int r0 = r9.a(r3, r0)
            if (r0 >= 0) goto Lb6
            byte[] r9 = r9.c()
            r8.W0(r9)
            goto Lbb
        Lb6:
            int r9 = r8.f62839L
            int r9 = r9 + r0
            r8.f62839L = r9
        Lbb:
            int r9 = r8.f62839L
            if (r9 < r5) goto Lc2
            r8.Q0()
        Lc2:
            byte[] r9 = r8.f62838H
            int r0 = r8.f62839L
            int r2 = r0 + 1
            r8.f62839L = r2
            r9[r0] = r1
            return
        Lcd:
            r8.a(r3)
            throw r2
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o0(java.lang.String r6) throws java.io.IOException {
            r5 = this;
            java.lang.String r0 = "write a string"
            r5.L0(r0)
            if (r6 != 0) goto Lb
            r5.Y0()
            return
        Lb:
            int r0 = r6.length()
            int r1 = r5.f62841Q
            if (r0 <= r1) goto L18
            r0 = 1
            r5.c1(r6, r0)
            return
        L18:
            int r1 = r5.f62839L
            int r1 = r1 + r0
            int r2 = r5.f62840M
            if (r1 < r2) goto L22
            r5.Q0()
        L22:
            byte[] r1 = r5.f62838H
            int r3 = r5.f62839L
            int r4 = r3 + 1
            r5.f62839L = r4
            byte r4 = r5.f62846y
            r1[r3] = r4
            r1 = 0
            r5.a1(r1, r0, r6)
            int r6 = r5.f62839L
            if (r6 < r2) goto L39
            r5.Q0()
        L39:
            byte[] r6 = r5.f62838H
            int r0 = r5.f62839L
            int r1 = r0 + 1
            r5.f62839L = r1
            r6[r0] = r4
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
    public final void r(double r3) throws java.io.IOException {
            r2 = this;
            boolean r0 = r2.f59780c
            if (r0 != 0) goto L28
            boolean r0 = java.lang.Double.isNaN(r3)
            if (r0 != 0) goto L10
            boolean r0 = java.lang.Double.isInfinite(r3)
            if (r0 == 0) goto L1b
        L10:
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.QUOTE_NON_NUMERIC_NUMBERS
            int r1 = r2.f59779b
            boolean r0 = r0.e(r1)
            if (r0 == 0) goto L1b
            goto L28
        L1b:
            java.lang.String r0 = "write a number"
            r2.L0(r0)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.L(r3)
            return
        L28:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.o0(r3)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void t(float r3) throws java.io.IOException {
            r2 = this;
            boolean r0 = r2.f59780c
            if (r0 != 0) goto L28
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 != 0) goto L10
            boolean r0 = java.lang.Float.isInfinite(r3)
            if (r0 == 0) goto L1b
        L10:
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.QUOTE_NON_NUMERIC_NUMBERS
            int r1 = r2.f59779b
            boolean r0 = r0.e(r1)
            if (r0 == 0) goto L1b
            goto L28
        L1b:
            java.lang.String r0 = "write a number"
            r2.L0(r0)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.L(r3)
            return
        L28:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.o0(r3)
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void u(int r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "write a number"
            r4.L0(r0)
            int r0 = r4.f62839L
            int r0 = r0 + 11
            int r1 = r4.f62840M
            if (r0 < r1) goto L10
            r4.Q0()
        L10:
            boolean r0 = r4.f59780c
            if (r0 == 0) goto L36
            int r0 = r4.f62839L
            int r0 = r0 + 13
            if (r0 < r1) goto L1d
            r4.Q0()
        L1d:
            byte[] r0 = r4.f62838H
            int r1 = r4.f62839L
            int r2 = r1 + 1
            r4.f62839L = r2
            byte r3 = r4.f62846y
            r0[r1] = r3
            int r5 = p205jd.d.g(r0, r5, r2)
            byte[] r0 = r4.f62838H
            int r1 = r5 + 1
            r4.f62839L = r1
            r0[r5] = r3
            return
        L36:
            byte[] r0 = r4.f62838H
            int r1 = r4.f62839L
            int r5 = p205jd.d.g(r0, r5, r1)
            r4.f62839L = r5
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v(long r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "write a number"
            r4.L0(r0)
            boolean r0 = r4.f59780c
            int r1 = r4.f62840M
            if (r0 == 0) goto L2d
            int r0 = r4.f62839L
            int r0 = r0 + 23
            if (r0 < r1) goto L14
            r4.Q0()
        L14:
            byte[] r0 = r4.f62838H
            int r1 = r4.f62839L
            int r2 = r1 + 1
            r4.f62839L = r2
            byte r3 = r4.f62846y
            r0[r1] = r3
            int r5 = p205jd.d.i(r5, r0, r2)
            byte[] r6 = r4.f62838H
            int r0 = r5 + 1
            r4.f62839L = r0
            r6[r5] = r3
            return
        L2d:
            int r0 = r4.f62839L
            int r0 = r0 + 21
            if (r0 < r1) goto L36
            r4.Q0()
        L36:
            byte[] r0 = r4.f62838H
            int r1 = r4.f62839L
            int r5 = p205jd.d.i(r5, r0, r1)
            r4.f62839L = r5
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v0(p205jd.e r6) throws java.io.IOException {
            r5 = this;
            java.lang.String r0 = "write a string"
            r5.L0(r0)
            int r0 = r5.f62839L
            int r1 = r5.f62840M
            if (r0 < r1) goto Le
            r5.Q0()
        Le:
            byte[] r0 = r5.f62838H
            int r2 = r5.f62839L
            int r3 = r2 + 1
            r5.f62839L = r3
            byte r4 = r5.f62846y
            r0[r2] = r4
            int r0 = r6.a(r3, r0)
            if (r0 >= 0) goto L28
            byte[] r6 = r6.c()
            r5.W0(r6)
            goto L2d
        L28:
            int r6 = r5.f62839L
            int r6 = r6 + r0
            r5.f62839L = r6
        L2d:
            int r6 = r5.f62839L
            if (r6 < r1) goto L34
            r5.Q0()
        L34:
            byte[] r6 = r5.f62838H
            int r0 = r5.f62839L
            int r1 = r0 + 1
            r5.f62839L = r1
            r6[r0] = r4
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
    public final void z0(char[] r6, int r7, int r8) throws java.io.IOException {
            r5 = this;
            java.lang.String r0 = "write a string"
            r5.L0(r0)
            int r0 = r5.f62839L
            int r1 = r5.f62840M
            if (r0 < r1) goto Le
            r5.Q0()
        Le:
            byte[] r0 = r5.f62838H
            int r2 = r5.f62839L
            int r3 = r2 + 1
            r5.f62839L = r3
            byte r4 = r5.f62846y
            r0[r2] = r4
            int r0 = r5.f62841Q
            if (r8 > r0) goto L28
            int r3 = r3 + r8
            if (r3 <= r1) goto L24
            r5.Q0()
        L24:
            r5.b1(r6, r7, r8)
            goto L2b
        L28:
            r5.d1(r6, r7, r8)
        L2b:
            int r6 = r5.f62839L
            if (r6 < r1) goto L32
            r5.Q0()
        L32:
            byte[] r6 = r5.f62838H
            int r7 = r5.f62839L
            int r8 = r7 + 1
            r5.f62839L = r8
            r6[r7] = r4
            return
    }
}
