package p205jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f61107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f61108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char[] f61109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient java.lang.String f61110e;

    public e(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L8
            r0.f61106a = r1
            return
        L8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Null String illegal for SerializedString"
            r0.<init>(r1)
            throw r0
    }

    private void readObject(java.io.ObjectInputStream r1) throws java.io.IOException {
            r0 = this;
            java.lang.String r1 = r1.readUTF()
            r0.f61110e = r1
            return
    }

    private void writeObject(java.io.ObjectOutputStream r1) throws java.io.IOException {
            r0 = this;
            java.lang.String r0 = r0.f61106a
            r1.writeUTF(r0)
            return
    }

    public final int a(int r4, byte[] r5) {
            r3 = this;
            byte[] r0 = r3.f61107b
            if (r0 != 0) goto Lc
            java.lang.String r0 = r3.f61106a
            byte[] r0 = p282nd.b.b(r0)
            r3.f61107b = r0
        Lc:
            int r3 = r0.length
            int r1 = r4 + r3
            int r2 = r5.length
            if (r1 <= r2) goto L14
            r3 = -1
            return r3
        L14:
            r1 = 0
            java.lang.System.arraycopy(r0, r1, r5, r4, r3)
            return r3
    }

    public final char[] b() {
            r15 = this;
            char[] r0 = r15.f61109d
            if (r0 != 0) goto Lff
            jd.b r0 = p282nd.b.a()
            nd.h r1 = r0.f61099a
            if (r1 != 0) goto L13
            nd.h r1 = new nd.h
            r1.<init>()
            r0.f61099a = r1
        L13:
            r2 = -1
            r1.f65885a = r2
            r2 = 0
            r1.f65890f = r2
            r3 = 0
            r1.f65891g = r3
            r1.f65892h = r3
            boolean r3 = r1.f65887c
            if (r3 == 0) goto L2d
            r1.f65887c = r2
            java.util.ArrayList<char[]> r3 = r1.f65886b
            r3.clear()
            r1.f65888d = r2
            r1.f65890f = r2
        L2d:
            char[] r3 = r1.f65889e
            if (r3 != 0) goto L3b
            r3 = 1000(0x3e8, float:1.401E-42)
            int r3 = java.lang.Math.max(r2, r3)
            char[] r3 = new char[r3]
            r1.f65889e = r3
        L3b:
            int[] r4 = p205jd.a.f61095d
            int r5 = r4.length
            java.lang.String r6 = r15.f61106a
            int r7 = r6.length()
            r8 = r2
            r9 = r8
        L46:
            r10 = 1
            if (r8 >= r7) goto La9
        L49:
            char r11 = r6.charAt(r8)
            if (r11 >= r5) goto L95
            r12 = r4[r11]
            if (r12 == 0) goto L95
            int r11 = r8 + 1
            char r8 = r6.charAt(r8)
            r12 = r4[r8]
            char[] r13 = r0.f61101c
            if (r12 >= 0) goto L75
            r12 = 117(0x75, float:1.64E-43)
            r13[r10] = r12
            int r10 = r8 >> 4
            char[] r12 = p205jd.b.f61097d
            char r10 = r12[r10]
            r14 = 4
            r13[r14] = r10
            r8 = r8 & 15
            char r8 = r12[r8]
            r10 = 5
            r13[r10] = r8
            r8 = 6
            goto L79
        L75:
            char r8 = (char) r12
            r13[r10] = r8
            r8 = 2
        L79:
            int r10 = r9 + r8
            int r12 = r3.length
            if (r10 <= r12) goto L8f
            int r10 = r3.length
            int r10 = r10 - r9
            if (r10 <= 0) goto L85
            java.lang.System.arraycopy(r13, r2, r3, r9, r10)
        L85:
            char[] r3 = r1.a()
            int r8 = r8 - r10
            java.lang.System.arraycopy(r13, r10, r3, r2, r8)
            r9 = r8
            goto L93
        L8f:
            java.lang.System.arraycopy(r13, r2, r3, r9, r8)
            r9 = r10
        L93:
            r8 = r11
            goto L46
        L95:
            int r12 = r3.length
            if (r9 < r12) goto L9d
            char[] r3 = r1.a()
            r9 = r2
        L9d:
            int r12 = r9 + 1
            r3[r9] = r11
            int r8 = r8 + 1
            if (r8 < r7) goto La7
            r9 = r12
            goto La9
        La7:
            r9 = r12
            goto L49
        La9:
            r1.f65890f = r9
            char[] r0 = r1.f65892h
            if (r0 != 0) goto Lfd
            java.lang.String r3 = r1.f65891g
            if (r3 == 0) goto Lb8
            char[] r0 = r3.toCharArray()
            goto Lfb
        Lb8:
            int r4 = r1.f65885a
            char[] r5 = p282nd.h.f65884i
            if (r4 < 0) goto Lc0
        Lbe:
            r0 = r5
            goto Lfb
        Lc0:
            if (r4 < 0) goto Lc4
            r0 = r2
            goto Ld2
        Lc4:
            if (r0 == 0) goto Lc8
            int r0 = r0.length
            goto Ld2
        Lc8:
            if (r3 == 0) goto Lcf
            int r0 = r3.length()
            goto Ld2
        Lcf:
            int r0 = r1.f65888d
            int r0 = r0 + r9
        Ld2:
            if (r0 >= r10) goto Ld5
            goto Lbe
        Ld5:
            char[] r0 = new char[r0]
            java.util.ArrayList<char[]> r3 = r1.f65886b
            if (r3 == 0) goto Lf3
            int r3 = r3.size()
            r4 = r2
            r5 = r4
        Le1:
            if (r4 >= r3) goto Lf4
            java.util.ArrayList<char[]> r6 = r1.f65886b
            java.lang.Object r6 = r6.get(r4)
            char[] r6 = (char[]) r6
            int r7 = r6.length
            java.lang.System.arraycopy(r6, r2, r0, r5, r7)
            int r5 = r5 + r7
            int r4 = r4 + 1
            goto Le1
        Lf3:
            r5 = r2
        Lf4:
            char[] r3 = r1.f65889e
            int r4 = r1.f65890f
            java.lang.System.arraycopy(r3, r2, r0, r5, r4)
        Lfb:
            r1.f65892h = r0
        Lfd:
            r15.f61109d = r0
        Lff:
            return r0
    }

    public final byte[] c() {
            r1 = this;
            byte[] r0 = r1.f61107b
            if (r0 != 0) goto Lc
            java.lang.String r0 = r1.f61106a
            byte[] r0 = p282nd.b.b(r0)
            r1.f61107b = r0
        Lc:
            return r0
    }

    public final byte[] d() {
            r13 = this;
            byte[] r0 = r13.f61108c
            if (r0 != 0) goto L107
            jd.b r0 = p282nd.b.a()
            nd.c r1 = r0.f61100b
            r2 = 0
            if (r1 != 0) goto L14
            nd.c r1 = new nd.c
            r1.<init>(r2)
            r0.f61100b = r1
        L14:
            java.lang.String r3 = r13.f61106a
            int r4 = r3.length()
            r1.reset()
            byte[] r5 = r1.f65867d
            int r6 = r5.length
            r7 = 0
            r8 = r7
            r9 = r8
        L23:
            if (r8 >= r4) goto Lfd
            int r10 = r8 + 1
            char r8 = r3.charAt(r8)
        L2b:
            r11 = 127(0x7f, float:1.78E-43)
            if (r8 > r11) goto L4c
            if (r9 < r6) goto L38
            r1.a()
            byte[] r5 = r1.f65867d
            int r6 = r5.length
            r9 = r7
        L38:
            int r11 = r9 + 1
            byte r8 = (byte) r8
            r5[r9] = r8
            if (r10 < r4) goto L42
            r9 = r11
            goto Lfd
        L42:
            int r8 = r10 + 1
            char r9 = r3.charAt(r10)
            r10 = r8
            r8 = r9
            r9 = r11
            goto L2b
        L4c:
            if (r9 < r6) goto L55
            r1.a()
            byte[] r5 = r1.f65867d
            int r6 = r5.length
            r9 = r7
        L55:
            r11 = 2048(0x800, float:2.87E-42)
            if (r8 >= r11) goto L66
            int r11 = r9 + 1
            int r12 = r8 >> 6
            r12 = r12 | 192(0xc0, float:2.69E-43)
            byte r12 = (byte) r12
            r5[r9] = r12
        L62:
            r9 = r8
            r8 = r10
            goto Le8
        L66:
            r11 = 55296(0xd800, float:7.7486E-41)
            if (r8 < r11) goto Lc8
            r11 = 57343(0xdfff, float:8.0355E-41)
            if (r8 <= r11) goto L71
            goto Lc8
        L71:
            r11 = 56319(0xdbff, float:7.892E-41)
            if (r8 > r11) goto Lc4
            if (r10 >= r4) goto Lc0
            int r11 = r10 + 1
            char r10 = r3.charAt(r10)
            int r8 = p205jd.b.a(r8, r10)
            r10 = 1114111(0x10ffff, float:1.561202E-39)
            if (r8 > r10) goto Lbc
            int r10 = r9 + 1
            int r12 = r8 >> 18
            r12 = r12 | 240(0xf0, float:3.36E-43)
            byte r12 = (byte) r12
            r5[r9] = r12
            if (r10 < r6) goto L99
            r1.a()
            byte[] r5 = r1.f65867d
            int r6 = r5.length
            r10 = r7
        L99:
            int r9 = r10 + 1
            int r12 = r8 >> 12
            r12 = r12 & 63
            r12 = r12 | 128(0x80, float:1.8E-43)
            byte r12 = (byte) r12
            r5[r10] = r12
            if (r9 < r6) goto Lad
            r1.a()
            byte[] r5 = r1.f65867d
            int r6 = r5.length
            r9 = r7
        Lad:
            int r10 = r9 + 1
            int r12 = r8 >> 6
            r12 = r12 & 63
            r12 = r12 | 128(0x80, float:1.8E-43)
            byte r12 = (byte) r12
            r5[r9] = r12
            r9 = r8
            r8 = r11
            r11 = r10
            goto Le8
        Lbc:
            p205jd.b.b(r8)
            throw r2
        Lc0:
            p205jd.b.b(r8)
            throw r2
        Lc4:
            p205jd.b.b(r8)
            throw r2
        Lc8:
            int r11 = r9 + 1
            int r12 = r8 >> 12
            r12 = r12 | 224(0xe0, float:3.14E-43)
            byte r12 = (byte) r12
            r5[r9] = r12
            if (r11 < r6) goto Lda
            r1.a()
            byte[] r5 = r1.f65867d
            int r6 = r5.length
            r11 = r7
        Lda:
            int r9 = r11 + 1
            int r12 = r8 >> 6
            r12 = r12 & 63
            r12 = r12 | 128(0x80, float:1.8E-43)
            byte r12 = (byte) r12
            r5[r11] = r12
            r11 = r9
            goto L62
        Le8:
            if (r11 < r6) goto Lf1
            r1.a()
            byte[] r5 = r1.f65867d
            int r6 = r5.length
            r11 = r7
        Lf1:
            int r10 = r11 + 1
            r9 = r9 & 63
            r9 = r9 | 128(0x80, float:1.8E-43)
            byte r9 = (byte) r9
            r5[r11] = r9
            r9 = r10
            goto L23
        Lfd:
            nd.c r0 = r0.f61100b
            r0.f65868e = r9
            byte[] r0 = r0.c()
            r13.f61108c = r0
        L107:
            return r0
    }

    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f61106a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<jd.e> r1 = p205jd.e.class
            if (r0 == r1) goto Lf
            goto L1a
        Lf:
            jd.e r3 = (p205jd.e) r3
            java.lang.String r2 = r2.f61106a
            java.lang.String r3 = r3.f61106a
            boolean r2 = r2.equals(r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f61106a
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.Object readResolve() {
            r1 = this;
            jd.e r0 = new jd.e
            java.lang.String r1 = r1.f61110e
            r0.<init>(r1)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f61106a
            return r0
    }
}
