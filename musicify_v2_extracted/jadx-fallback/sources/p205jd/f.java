package p205jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends java.io.Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p174i2.a f61111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p282nd.c f61112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f61113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61116f;

    public f(p174i2.a r2, p282nd.c r3) {
            r1 = this;
            r1.<init>()
            r1.f61111a = r2
            r1.f61112b = r3
            java.lang.Object r3 = r2.f59552b
            byte[] r3 = (byte[]) r3
            if (r3 != 0) goto L23
            java.lang.Object r3 = r2.f59551a
            nd.a r3 = (p282nd.a) r3
            r0 = 1
            byte[] r3 = r3.a(r0)
            r2.f59552b = r3
            r1.f61113c = r3
            int r2 = r3.length
            int r2 = r2 + (-4)
            r1.f61114d = r2
            r2 = 0
            r1.f61115e = r2
            return
        L23:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Trying to call same allocXxx() method second time"
            r1.<init>(r2)
            throw r1
    }

    public static void b(int r1) throws java.io.IOException {
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = c(r1)
            r0.<init>(r1)
            throw r0
    }

    public static java.lang.String c(int r3) {
            r0 = 1114111(0x10ffff, float:1.561202E-39)
            java.lang.String r1 = "Illegal character point (0x"
            if (r3 <= r0) goto L1d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r0.append(r3)
            java.lang.String r3 = ") to output; max is 0x10FFFF as per RFC 4627"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L1d:
            r0 = 55296(0xd800, float:7.7486E-41)
            if (r3 < r0) goto L55
            r0 = 56319(0xdbff, float:7.892E-41)
            java.lang.String r1 = ")"
            if (r3 > r0) goto L3f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unmatched first part of surrogate pair (0x"
            r0.<init>(r2)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
        L3f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unmatched second part of surrogate pair (0x"
            r0.<init>(r2)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
        L55:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r0.append(r3)
            java.lang.String r3 = ") to output"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public final int a(int r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f61116f
            r1 = 0
            r3.f61116f = r1
            r3 = 56320(0xdc00, float:7.8921E-41)
            if (r4 < r3) goto L1b
            r1 = 57343(0xdfff, float:8.0355E-41)
            if (r4 > r1) goto L1b
            r1 = 55296(0xd800, float:7.7486E-41)
            int r0 = r0 - r1
            int r0 = r0 << 10
            r1 = 65536(0x10000, float:9.1835E-41)
            int r0 = r0 + r1
            int r4 = r4 - r3
            int r4 = r4 + r0
            return r4
        L1b:
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Broken surrogate pair: first char 0x"
            r1.<init>(r2)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r1.append(r0)
            java.lang.String r0 = ", second 0x"
            r1.append(r0)
            java.lang.String r4 = java.lang.Integer.toHexString(r4)
            r1.append(r4)
            java.lang.String r4 = "; illegal combination"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final java.io.Writer append(char r1) throws java.io.IOException {
            r0 = this;
            r0.write(r1)
            return r0
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final java.lang.Appendable append(char r1) throws java.io.IOException {
            r0 = this;
            r0.write(r1)
            return r0
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r7 = this;
            nd.c r0 = r7.f61112b
            if (r0 == 0) goto L49
            int r1 = r7.f61115e
            r2 = 0
            if (r1 <= 0) goto L10
            byte[] r3 = r7.f61113c
            r0.write(r3, r2, r1)
            r7.f61115e = r2
        L10:
            nd.c r0 = r7.f61112b
            r1 = 0
            r7.f61112b = r1
            byte[] r3 = r7.f61113c
            if (r3 == 0) goto L3b
            r7.f61113c = r1
            i2.a r4 = r7.f61111a
            java.lang.Object r5 = r4.f59552b
            byte[] r5 = (byte[]) r5
            if (r3 == r5) goto L30
            int r6 = r3.length
            int r5 = r5.length
            if (r6 < r5) goto L28
            goto L30
        L28:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Trying to release buffer smaller than original"
            r7.<init>(r0)
            throw r7
        L30:
            r4.f59552b = r1
            java.lang.Object r4 = r4.f59551a
            nd.a r4 = (p282nd.a) r4
            byte[][] r4 = r4.f65858a
            r5 = 1
            r4[r5] = r3
        L3b:
            r0.getClass()
            int r0 = r7.f61116f
            r7.f61116f = r2
            if (r0 > 0) goto L45
            goto L49
        L45:
            b(r0)
            throw r1
        L49:
            return
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() throws java.io.IOException {
            r4 = this;
            nd.c r0 = r4.f61112b
            if (r0 == 0) goto L15
            int r1 = r4.f61115e
            if (r1 <= 0) goto L10
            byte[] r2 = r4.f61113c
            r3 = 0
            r0.write(r2, r3, r1)
            r4.f61115e = r3
        L10:
            nd.c r4 = r4.f61112b
            r4.getClass()
        L15:
            return
    }

    @Override // java.io.Writer
    public final void write(int r7) throws java.io.IOException {
            r6 = this;
            int r0 = r6.f61116f
            r1 = 0
            if (r0 <= 0) goto La
            int r7 = r6.a(r7)
            goto L20
        La:
            r0 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r0) goto L20
            r0 = 57343(0xdfff, float:8.0355E-41)
            if (r7 > r0) goto L20
            r0 = 56319(0xdbff, float:7.892E-41)
            if (r7 > r0) goto L1c
            r6.f61116f = r7
            return
        L1c:
            b(r7)
            throw r1
        L20:
            int r0 = r6.f61115e
            int r2 = r6.f61114d
            if (r0 < r2) goto L30
            nd.c r2 = r6.f61112b
            byte[] r3 = r6.f61113c
            r4 = 0
            r2.write(r3, r4, r0)
            r6.f61115e = r4
        L30:
            r0 = 128(0x80, float:1.8E-43)
            if (r7 >= r0) goto L40
            byte[] r0 = r6.f61113c
            int r1 = r6.f61115e
            int r2 = r1 + 1
            r6.f61115e = r2
            byte r6 = (byte) r7
            r0[r1] = r6
            return
        L40:
            int r2 = r6.f61115e
            r3 = 2048(0x800, float:2.87E-42)
            if (r7 >= r3) goto L5a
            byte[] r1 = r6.f61113c
            int r3 = r2 + 1
            int r4 = r7 >> 6
            r4 = r4 | 192(0xc0, float:2.69E-43)
            byte r4 = (byte) r4
            r1[r2] = r4
            int r2 = r2 + 2
            r7 = r7 & 63
            r7 = r7 | r0
            byte r7 = (byte) r7
            r1[r3] = r7
            goto La9
        L5a:
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r7 > r3) goto L7d
            byte[] r1 = r6.f61113c
            int r3 = r2 + 1
            int r4 = r7 >> 12
            r4 = r4 | 224(0xe0, float:3.14E-43)
            byte r4 = (byte) r4
            r1[r2] = r4
            int r4 = r2 + 2
            int r5 = r7 >> 6
            r5 = r5 & 63
            r5 = r5 | r0
            byte r5 = (byte) r5
            r1[r3] = r5
            int r2 = r2 + 3
            r7 = r7 & 63
            r7 = r7 | r0
            byte r7 = (byte) r7
            r1[r4] = r7
            goto La9
        L7d:
            r3 = 1114111(0x10ffff, float:1.561202E-39)
            if (r7 > r3) goto Lac
            byte[] r1 = r6.f61113c
            int r3 = r2 + 1
            int r4 = r7 >> 18
            r4 = r4 | 240(0xf0, float:3.36E-43)
            byte r4 = (byte) r4
            r1[r2] = r4
            int r4 = r2 + 2
            int r5 = r7 >> 12
            r5 = r5 & 63
            r5 = r5 | r0
            byte r5 = (byte) r5
            r1[r3] = r5
            int r3 = r2 + 3
            int r5 = r7 >> 6
            r5 = r5 & 63
            r5 = r5 | r0
            byte r5 = (byte) r5
            r1[r4] = r5
            int r2 = r2 + 4
            r7 = r7 & 63
            r7 = r7 | r0
            byte r7 = (byte) r7
            r1[r3] = r7
        La9:
            r6.f61115e = r2
            return
        Lac:
            b(r7)
            throw r1
    }

    @Override // java.io.Writer
    public final void write(java.lang.String r3) throws java.io.IOException {
            r2 = this;
            int r0 = r3.length()
            r1 = 0
            r2.write(r3, r1, r0)
            return
    }

    @Override // java.io.Writer
    public final void write(java.lang.String r8, int r9, int r10) throws java.io.IOException {
            r7 = this;
            r0 = 2
            if (r10 >= r0) goto Le
            r0 = 1
            if (r10 != r0) goto Ld
            char r8 = r8.charAt(r9)
            r7.write(r8)
        Ld:
            return
        Le:
            int r0 = r7.f61116f
            if (r0 <= 0) goto L22
            int r0 = r9 + 1
            char r9 = r8.charAt(r9)
            int r10 = r10 + (-1)
            int r9 = r7.a(r9)
            r7.write(r9)
            r9 = r0
        L22:
            int r0 = r7.f61115e
            byte[] r1 = r7.f61113c
            int r10 = r10 + r9
        L27:
            if (r9 >= r10) goto Lec
            int r2 = r7.f61114d
            if (r0 < r2) goto L34
            nd.c r3 = r7.f61112b
            r4 = 0
            r3.write(r1, r4, r0)
            r0 = r4
        L34:
            int r3 = r9 + 1
            char r9 = r8.charAt(r9)
            r4 = 128(0x80, float:1.8E-43)
            if (r9 >= r4) goto L5f
            int r5 = r0 + 1
            byte r9 = (byte) r9
            r1[r0] = r9
            int r9 = r10 - r3
            int r2 = r2 - r5
            if (r9 <= r2) goto L49
            r9 = r2
        L49:
            int r2 = r9 + r3
        L4b:
            r9 = r3
            r0 = r5
            if (r9 < r2) goto L50
            goto L27
        L50:
            int r3 = r9 + 1
            char r9 = r8.charAt(r9)
            if (r9 < r4) goto L59
            goto L5f
        L59:
            int r5 = r0 + 1
            byte r9 = (byte) r9
            r1[r0] = r9
            goto L4b
        L5f:
            r2 = 2048(0x800, float:2.87E-42)
            if (r9 >= r2) goto L76
            int r2 = r0 + 1
            int r5 = r9 >> 6
            r5 = r5 | 192(0xc0, float:2.69E-43)
            byte r5 = (byte) r5
            r1[r0] = r5
            int r0 = r0 + 2
            r9 = r9 & 63
            r9 = r9 | r4
            byte r9 = (byte) r9
            r1[r2] = r9
            goto Le9
        L76:
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r9 < r2) goto Lce
            r2 = 57343(0xdfff, float:8.0355E-41)
            if (r9 <= r2) goto L81
            goto Lce
        L81:
            r2 = 56319(0xdbff, float:7.892E-41)
            r5 = 0
            if (r9 > r2) goto Lc8
            r7.f61116f = r9
            if (r3 < r10) goto L8c
            goto Lec
        L8c:
            int r9 = r3 + 1
            char r2 = r8.charAt(r3)
            int r2 = r7.a(r2)
            r3 = 1114111(0x10ffff, float:1.561202E-39)
            if (r2 > r3) goto Lc2
            int r3 = r0 + 1
            int r5 = r2 >> 18
            r5 = r5 | 240(0xf0, float:3.36E-43)
            byte r5 = (byte) r5
            r1[r0] = r5
            int r5 = r0 + 2
            int r6 = r2 >> 12
            r6 = r6 & 63
            r6 = r6 | r4
            byte r6 = (byte) r6
            r1[r3] = r6
            int r3 = r0 + 3
            int r6 = r2 >> 6
            r6 = r6 & 63
            r6 = r6 | r4
            byte r6 = (byte) r6
            r1[r5] = r6
            int r0 = r0 + 4
            r2 = r2 & 63
            r2 = r2 | r4
            byte r2 = (byte) r2
            r1[r3] = r2
            goto L27
        Lc2:
            r7.f61115e = r0
            b(r2)
            throw r5
        Lc8:
            r7.f61115e = r0
            b(r9)
            throw r5
        Lce:
            int r2 = r0 + 1
            int r5 = r9 >> 12
            r5 = r5 | 224(0xe0, float:3.14E-43)
            byte r5 = (byte) r5
            r1[r0] = r5
            int r5 = r0 + 2
            int r6 = r9 >> 6
            r6 = r6 & 63
            r6 = r6 | r4
            byte r6 = (byte) r6
            r1[r2] = r6
            int r0 = r0 + 3
            r9 = r9 & 63
            r9 = r9 | r4
            byte r9 = (byte) r9
            r1[r5] = r9
        Le9:
            r9 = r3
            goto L27
        Lec:
            r7.f61115e = r0
            return
    }

    @Override // java.io.Writer
    public final void write(char[] r3) throws java.io.IOException {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            r2.write(r3, r1, r0)
            return
    }

    @Override // java.io.Writer
    public final void write(char[] r8, int r9, int r10) throws java.io.IOException {
            r7 = this;
            r0 = 2
            if (r10 >= r0) goto Lc
            r0 = 1
            if (r10 != r0) goto Lb
            char r8 = r8[r9]
            r7.write(r8)
        Lb:
            return
        Lc:
            int r0 = r7.f61116f
            if (r0 <= 0) goto L1e
            int r0 = r9 + 1
            char r9 = r8[r9]
            int r10 = r10 + (-1)
            int r9 = r7.a(r9)
            r7.write(r9)
            r9 = r0
        L1e:
            int r0 = r7.f61115e
            byte[] r1 = r7.f61113c
            int r10 = r10 + r9
        L23:
            if (r9 >= r10) goto Le1
            int r2 = r7.f61114d
            if (r0 < r2) goto L30
            nd.c r3 = r7.f61112b
            r4 = 0
            r3.write(r1, r4, r0)
            r0 = r4
        L30:
            int r3 = r9 + 1
            char r9 = r8[r9]
            r4 = 128(0x80, float:1.8E-43)
            if (r9 >= r4) goto L57
            int r5 = r0 + 1
            byte r9 = (byte) r9
            r1[r0] = r9
            int r9 = r10 - r3
            int r2 = r2 - r5
            if (r9 <= r2) goto L43
            r9 = r2
        L43:
            int r2 = r9 + r3
        L45:
            r9 = r3
            r0 = r5
            if (r9 < r2) goto L4a
            goto L23
        L4a:
            int r3 = r9 + 1
            char r9 = r8[r9]
            if (r9 < r4) goto L51
            goto L57
        L51:
            int r5 = r0 + 1
            byte r9 = (byte) r9
            r1[r0] = r9
            goto L45
        L57:
            r2 = 2048(0x800, float:2.87E-42)
            if (r9 >= r2) goto L6d
            int r2 = r0 + 1
            int r5 = r9 >> 6
            r5 = r5 | 192(0xc0, float:2.69E-43)
            byte r5 = (byte) r5
            r1[r0] = r5
            int r0 = r0 + 2
            r9 = r9 & 63
            r9 = r9 | r4
            byte r9 = (byte) r9
            r1[r2] = r9
            goto Lde
        L6d:
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r9 < r2) goto Lc3
            r2 = 57343(0xdfff, float:8.0355E-41)
            if (r9 <= r2) goto L78
            goto Lc3
        L78:
            r2 = 56319(0xdbff, float:7.892E-41)
            r5 = 0
            if (r9 > r2) goto Lbd
            r7.f61116f = r9
            if (r3 < r10) goto L83
            goto Le1
        L83:
            int r9 = r3 + 1
            char r2 = r8[r3]
            int r2 = r7.a(r2)
            r3 = 1114111(0x10ffff, float:1.561202E-39)
            if (r2 > r3) goto Lb7
            int r3 = r0 + 1
            int r5 = r2 >> 18
            r5 = r5 | 240(0xf0, float:3.36E-43)
            byte r5 = (byte) r5
            r1[r0] = r5
            int r5 = r0 + 2
            int r6 = r2 >> 12
            r6 = r6 & 63
            r6 = r6 | r4
            byte r6 = (byte) r6
            r1[r3] = r6
            int r3 = r0 + 3
            int r6 = r2 >> 6
            r6 = r6 & 63
            r6 = r6 | r4
            byte r6 = (byte) r6
            r1[r5] = r6
            int r0 = r0 + 4
            r2 = r2 & 63
            r2 = r2 | r4
            byte r2 = (byte) r2
            r1[r3] = r2
            goto L23
        Lb7:
            r7.f61115e = r0
            b(r2)
            throw r5
        Lbd:
            r7.f61115e = r0
            b(r9)
            throw r5
        Lc3:
            int r2 = r0 + 1
            int r5 = r9 >> 12
            r5 = r5 | 224(0xe0, float:3.14E-43)
            byte r5 = (byte) r5
            r1[r0] = r5
            int r5 = r0 + 2
            int r6 = r9 >> 6
            r6 = r6 & 63
            r6 = r6 | r4
            byte r6 = (byte) r6
            r1[r2] = r6
            int r0 = r0 + 3
            r9 = r9 & 63
            r9 = r9 | r4
            byte r9 = (byte) r9
            r1[r5] = r9
        Lde:
            r9 = r3
            goto L23
        Le1:
            r7.f61115e = r0
            return
    }
}
