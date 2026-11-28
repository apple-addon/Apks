package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f57357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.io.InputStream f57361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f57364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f57365i;

    public d(java.io.InputStream r2) {
            r1 = this;
            r1.<init>()
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.f57364h = r0
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]
            r1.f57357a = r0
            r0 = 0
            r1.f57358b = r0
            r1.f57360d = r0
            r1.f57363g = r0
            r1.f57361e = r2
            return
    }

    public final void a(int r1) throws p109ej.j {
            r0 = this;
            int r0 = r0.f57362f
            if (r0 != r1) goto L5
            return
        L5:
            ej.j r0 = new ej.j
            java.lang.String r1 = "Protocol message end-group tag did not match expected tag."
            r0.<init>(r1)
            throw r0
    }

    public final int b() {
            r2 = this;
            int r0 = r2.f57364h
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r1) goto L9
            r2 = -1
            return r2
        L9:
            int r1 = r2.f57363g
            int r2 = r2.f57360d
            int r1 = r1 + r2
            int r0 = r0 - r1
            return r0
    }

    public final void c(int r1) {
            r0 = this;
            r0.f57364h = r1
            r0.o()
            return
    }

    public final int d(int r3) throws p109ej.j {
            r2 = this;
            if (r3 < 0) goto L17
            int r0 = r2.f57363g
            int r1 = r2.f57360d
            int r0 = r0 + r1
            int r0 = r0 + r3
            int r3 = r2.f57364h
            if (r0 > r3) goto L12
            r2.f57364h = r0
            r2.o()
            return r3
        L12:
            ej.j r2 = p109ej.j.a()
            throw r2
        L17:
            ej.j r2 = new ej.j
            java.lang.String r3 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r2.<init>(r3)
            throw r2
    }

    public final p109ej.o e() throws java.io.IOException {
            r5 = this;
            int r0 = r5.k()
            int r1 = r5.f57358b
            int r2 = r5.f57360d
            int r1 = r1 - r2
            if (r0 > r1) goto L22
            if (r0 <= 0) goto L22
            ej.o r1 = p109ej.c.f57350a
            byte[] r1 = new byte[r0]
            r3 = 0
            byte[] r4 = r5.f57357a
            java.lang.System.arraycopy(r4, r2, r1, r3, r0)
            ej.o r2 = new ej.o
            r2.<init>(r1)
            int r1 = r5.f57360d
            int r1 = r1 + r0
            r5.f57360d = r1
            return r2
        L22:
            if (r0 != 0) goto L27
            ej.o r5 = p109ej.c.f57350a
            return r5
        L27:
            ej.o r1 = new ej.o
            byte[] r5 = r5.h(r0)
            r1.<init>(r5)
            return r1
    }

    public final int f() throws java.io.IOException {
            r0 = this;
            int r0 = r0.k()
            return r0
    }

    public final <T extends p109ej.p> T g(p109ej.r<T> r4, p109ej.f r5) throws java.io.IOException {
            r3 = this;
            int r0 = r3.k()
            int r1 = r3.f57365i
            r2 = 64
            if (r1 >= r2) goto L28
            int r0 = r3.d(r0)
            int r1 = r3.f57365i
            int r1 = r1 + 1
            r3.f57365i = r1
            java.lang.Object r4 = r4.a(r3, r5)
            ej.p r4 = (p109ej.p) r4
            r5 = 0
            r3.a(r5)
            int r5 = r3.f57365i
            int r5 = r5 + (-1)
            r3.f57365i = r5
            r3.c(r0)
            return r4
        L28:
            ej.j r3 = new ej.j
            java.lang.String r4 = "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."
            r3.<init>(r4)
            throw r3
    }

    public final byte[] h(int r14) throws java.io.IOException {
            r13 = this;
            if (r14 > 0) goto Lf
            if (r14 != 0) goto L7
            byte[] r13 = p109ej.i.f57395a
            return r13
        L7:
            ej.j r13 = new ej.j
            java.lang.String r14 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r13.<init>(r14)
            throw r13
        Lf:
            int r0 = r13.f57363g
            int r1 = r13.f57360d
            int r2 = r0 + r1
            int r2 = r2 + r14
            int r3 = r13.f57364h
            if (r2 > r3) goto L92
            r2 = 4096(0x1000, float:5.74E-42)
            byte[] r3 = r13.f57357a
            r4 = 0
            if (r14 >= r2) goto L39
            byte[] r0 = new byte[r14]
            int r2 = r13.f57358b
            int r2 = r2 - r1
            java.lang.System.arraycopy(r3, r1, r0, r4, r2)
            int r1 = r13.f57358b
            r13.f57360d = r1
            int r14 = r14 - r2
            if (r14 <= 0) goto L33
            r13.p(r14)
        L33:
            java.lang.System.arraycopy(r3, r4, r0, r2, r14)
            r13.f57360d = r14
            return r0
        L39:
            int r5 = r13.f57358b
            int r0 = r0 + r5
            r13.f57363g = r0
            r13.f57360d = r4
            r13.f57358b = r4
            int r5 = r5 - r1
            int r0 = r14 - r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L4a:
            if (r0 <= 0) goto L75
            int r7 = java.lang.Math.min(r0, r2)
            byte[] r8 = new byte[r7]
            r9 = r4
        L53:
            if (r9 >= r7) goto L70
            r10 = -1
            java.io.InputStream r11 = r13.f57361e
            if (r11 != 0) goto L5c
            r11 = r10
            goto L62
        L5c:
            int r12 = r7 - r9
            int r11 = r11.read(r8, r9, r12)
        L62:
            if (r11 == r10) goto L6b
            int r10 = r13.f57363g
            int r10 = r10 + r11
            r13.f57363g = r10
            int r9 = r9 + r11
            goto L53
        L6b:
            ej.j r13 = p109ej.j.a()
            throw r13
        L70:
            int r0 = r0 - r7
            r6.add(r8)
            goto L4a
        L75:
            byte[] r13 = new byte[r14]
            java.lang.System.arraycopy(r3, r1, r13, r4, r5)
            java.util.Iterator r14 = r6.iterator()
        L7e:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r14.next()
            byte[] r0 = (byte[]) r0
            int r1 = r0.length
            java.lang.System.arraycopy(r0, r4, r13, r5, r1)
            int r0 = r0.length
            int r5 = r5 + r0
            goto L7e
        L91:
            return r13
        L92:
            int r3 = r3 - r0
            int r3 = r3 - r1
            r13.r(r3)
            ej.j r13 = p109ej.j.a()
            throw r13
    }

    public final int i() throws java.io.IOException {
            r3 = this;
            int r0 = r3.f57360d
            int r1 = r3.f57358b
            int r1 = r1 - r0
            r2 = 4
            if (r1 >= r2) goto Ld
            r3.p(r2)
            int r0 = r3.f57360d
        Ld:
            int r1 = r0 + 4
            r3.f57360d = r1
            byte[] r3 = r3.f57357a
            r1 = r3[r0]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r2 = r0 + 1
            r2 = r3[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r1 = r1 | r2
            int r2 = r0 + 2
            r2 = r3[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 16
            r1 = r1 | r2
            int r0 = r0 + 3
            r3 = r3[r0]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r3 = r3 | r1
            return r3
    }

    public final long j() throws java.io.IOException {
            r9 = this;
            int r0 = r9.f57360d
            int r1 = r9.f57358b
            int r1 = r1 - r0
            r2 = 8
            if (r1 >= r2) goto Le
            r9.p(r2)
            int r0 = r9.f57360d
        Le:
            int r1 = r0 + 8
            r9.f57360d = r1
            byte[] r9 = r9.f57357a
            r1 = r9[r0]
            long r3 = (long) r1
            r5 = 255(0xff, double:1.26E-321)
            long r3 = r3 & r5
            int r1 = r0 + 1
            r1 = r9[r1]
            long r7 = (long) r1
            long r7 = r7 & r5
            long r1 = r7 << r2
            long r1 = r1 | r3
            int r3 = r0 + 2
            r3 = r9[r3]
            long r3 = (long) r3
            long r3 = r3 & r5
            r7 = 16
            long r3 = r3 << r7
            long r1 = r1 | r3
            int r3 = r0 + 3
            r3 = r9[r3]
            long r3 = (long) r3
            long r3 = r3 & r5
            r7 = 24
            long r3 = r3 << r7
            long r1 = r1 | r3
            int r3 = r0 + 4
            r3 = r9[r3]
            long r3 = (long) r3
            long r3 = r3 & r5
            r7 = 32
            long r3 = r3 << r7
            long r1 = r1 | r3
            int r3 = r0 + 5
            r3 = r9[r3]
            long r3 = (long) r3
            long r3 = r3 & r5
            r7 = 40
            long r3 = r3 << r7
            long r1 = r1 | r3
            int r3 = r0 + 6
            r3 = r9[r3]
            long r3 = (long) r3
            long r3 = r3 & r5
            r7 = 48
            long r3 = r3 << r7
            long r1 = r1 | r3
            int r0 = r0 + 7
            r9 = r9[r0]
            long r3 = (long) r9
            long r3 = r3 & r5
            r9 = 56
            long r3 = r3 << r9
            long r0 = r1 | r3
            return r0
    }

    public final int k() throws java.io.IOException {
            r11 = this;
            int r0 = r11.f57360d
            int r1 = r11.f57358b
            if (r1 != r0) goto L8
            goto L7f
        L8:
            int r2 = r0 + 1
            byte[] r3 = r11.f57357a
            r4 = r3[r0]
            if (r4 < 0) goto L13
            r11.f57360d = r2
            return r4
        L13:
            int r1 = r1 - r2
            r5 = 9
            if (r1 >= r5) goto L19
            goto L7f
        L19:
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r2 = r2 ^ r4
            long r4 = (long) r2
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L2d
            r2 = -128(0xffffffffffffff80, double:NaN)
            long r2 = r2 ^ r4
            int r0 = (int) r2
            goto L8d
        L2d:
            int r4 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            r1 = r1 ^ r2
            long r8 = (long) r1
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 < 0) goto L3f
            r0 = 16256(0x3f80, double:8.0315E-320)
            long r0 = r0 ^ r8
            int r0 = (int) r0
        L3d:
            r1 = r4
            goto L8d
        L3f:
            int r2 = r0 + 4
            r4 = r3[r4]
            int r4 = r4 << 21
            r1 = r1 ^ r4
            long r4 = (long) r1
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto L52
            r0 = -2080896(0xffffffffffe03f80, double:NaN)
            long r0 = r0 ^ r4
            int r0 = (int) r0
        L50:
            r1 = r2
            goto L8d
        L52:
            int r4 = r0 + 5
            r2 = r3[r2]
            int r5 = r2 << 28
            r1 = r1 ^ r5
            long r5 = (long) r1
            r7 = 266354560(0xfe03f80, double:1.315966377E-315)
            long r5 = r5 ^ r7
            int r1 = (int) r5
            if (r2 >= 0) goto L89
            int r2 = r0 + 6
            r4 = r3[r4]
            if (r4 >= 0) goto L8b
            int r4 = r0 + 7
            r2 = r3[r2]
            if (r2 >= 0) goto L89
            int r2 = r0 + 8
            r4 = r3[r4]
            if (r4 >= 0) goto L8b
            int r4 = r0 + 9
            r2 = r3[r2]
            if (r2 >= 0) goto L89
            int r0 = r0 + 10
            r2 = r3[r4]
            if (r2 >= 0) goto L85
        L7f:
            long r0 = r11.m()
            int r11 = (int) r0
            return r11
        L85:
            r10 = r1
            r1 = r0
            r0 = r10
            goto L8d
        L89:
            r0 = r1
            goto L3d
        L8b:
            r0 = r1
            goto L50
        L8d:
            r11.f57360d = r1
            return r0
    }

    public final long l() throws java.io.IOException {
            r12 = this;
            int r0 = r12.f57360d
            int r1 = r12.f57358b
            if (r1 != r0) goto L8
            goto Lb8
        L8:
            int r2 = r0 + 1
            byte[] r3 = r12.f57357a
            r4 = r3[r0]
            if (r4 < 0) goto L14
            r12.f57360d = r2
            long r0 = (long) r4
            return r0
        L14:
            int r1 = r1 - r2
            r5 = 9
            if (r1 >= r5) goto L1b
            goto Lb8
        L1b:
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r2 = r2 ^ r4
            long r4 = (long) r2
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L2e
            r2 = -128(0xffffffffffffff80, double:NaN)
        L2b:
            long r2 = r2 ^ r4
            goto Lc1
        L2e:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            long r8 = (long) r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L42
            r0 = 16256(0x3f80, double:8.0315E-320)
        L3c:
            long r0 = r0 ^ r4
            r10 = r0
            r1 = r2
            r2 = r10
            goto Lc1
        L42:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            long r8 = (long) r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L52
            r2 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L2b
        L52:
            int r2 = r0 + 5
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 28
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L63
            r0 = 266354560(0xfe03f80, double:1.315966377E-315)
            goto L3c
        L63:
            int r1 = r0 + 6
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 35
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L76
            r2 = -34093383808(0xfffffff80fe03f80, double:NaN)
            goto L2b
        L76:
            int r2 = r0 + 7
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 42
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L89
            r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L3c
        L89:
            int r1 = r0 + 8
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 49
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L9c
            r2 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L2b
        L9c:
            int r2 = r0 + 9
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 56
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lbf
            int r1 = r0 + 10
            r0 = r3[r2]
            long r2 = (long) r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lbd
        Lb8:
            long r0 = r12.m()
            return r0
        Lbd:
            r2 = r4
            goto Lc1
        Lbf:
            r1 = r2
            goto Lbd
        Lc1:
            r12.f57360d = r1
            return r2
    }

    public final long m() throws java.io.IOException {
            r6 = this;
            r0 = 0
            r2 = 0
        L3:
            r3 = 64
            if (r2 >= r3) goto L28
            int r3 = r6.f57360d
            int r4 = r6.f57358b
            if (r3 != r4) goto L11
            r3 = 1
            r6.p(r3)
        L11:
            int r3 = r6.f57360d
            int r4 = r3 + 1
            r6.f57360d = r4
            byte[] r4 = r6.f57357a
            r3 = r4[r3]
            r4 = r3 & 127(0x7f, float:1.78E-43)
            long r4 = (long) r4
            long r4 = r4 << r2
            long r0 = r0 | r4
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L25
            return r0
        L25:
            int r2 = r2 + 7
            goto L3
        L28:
            ej.j r6 = new ej.j
            java.lang.String r0 = "CodedInputStream encountered a malformed varint."
            r6.<init>(r0)
            throw r6
    }

    public final int n() throws java.io.IOException {
            r2 = this;
            int r0 = r2.f57360d
            int r1 = r2.f57358b
            if (r0 != r1) goto L11
            r0 = 1
            boolean r0 = r2.s(r0)
            if (r0 != 0) goto L11
            r0 = 0
            r2.f57362f = r0
            return r0
        L11:
            int r0 = r2.k()
            r2.f57362f = r0
            int r2 = r0 >>> 3
            if (r2 == 0) goto L1c
            return r0
        L1c:
            ej.j r2 = new ej.j
            java.lang.String r0 = "Protocol message contained an invalid tag (zero)."
            r2.<init>(r0)
            throw r2
    }

    public final void o() {
            r3 = this;
            int r0 = r3.f57358b
            int r1 = r3.f57359c
            int r0 = r0 + r1
            r3.f57358b = r0
            int r1 = r3.f57363g
            int r1 = r1 + r0
            int r2 = r3.f57364h
            if (r1 <= r2) goto L15
            int r1 = r1 - r2
            r3.f57359c = r1
            int r0 = r0 - r1
            r3.f57358b = r0
            return
        L15:
            r0 = 0
            r3.f57359c = r0
            return
    }

    public final void p(int r1) throws java.io.IOException {
            r0 = this;
            boolean r0 = r0.s(r1)
            if (r0 == 0) goto L7
            return
        L7:
            ej.j r0 = p109ej.j.a()
            throw r0
    }

    public final boolean q(int r5, p109ej.e r6) throws java.io.IOException {
            r4 = this;
            r0 = r5 & 7
            r1 = 1
            if (r0 == 0) goto L5e
            if (r0 == r1) goto L53
            r2 = 2
            if (r0 == r2) goto L41
            r2 = 4
            r3 = 3
            if (r0 == r3) goto L28
            if (r0 == r2) goto L26
            r2 = 5
            if (r0 != r2) goto L1e
            int r4 = r4.i()
            r6.v(r5)
            r6.t(r4)
            return r1
        L1e:
            ej.j r4 = new ej.j
            java.lang.String r5 = "Protocol message tag had invalid wire type."
            r4.<init>(r5)
            throw r4
        L26:
            r4 = 0
            return r4
        L28:
            r6.v(r5)
        L2b:
            int r0 = r4.n()
            if (r0 == 0) goto L37
            boolean r0 = r4.q(r0, r6)
            if (r0 != 0) goto L2b
        L37:
            int r5 = r5 >>> r3
            int r5 = r5 << r3
            r5 = r5 | r2
            r4.a(r5)
            r6.v(r5)
            return r1
        L41:
            ej.o r4 = r4.e()
            r6.v(r5)
            int r5 = r4.size()
            r6.v(r5)
            r6.r(r4)
            return r1
        L53:
            long r2 = r4.j()
            r6.v(r5)
            r6.u(r2)
            return r1
        L5e:
            long r2 = r4.l()
            r6.v(r5)
            r6.w(r2)
            return r1
    }

    public final void r(int r7) throws java.io.IOException {
            r6 = this;
            int r0 = r6.f57358b
            int r1 = r6.f57360d
            int r2 = r0 - r1
            if (r7 > r2) goto Le
            if (r7 < 0) goto Le
            int r1 = r1 + r7
            r6.f57360d = r1
            return
        Le:
            if (r7 < 0) goto L39
            int r3 = r6.f57363g
            int r4 = r3 + r1
            int r4 = r4 + r7
            int r5 = r6.f57364h
            if (r4 > r5) goto L2f
            r6.f57360d = r0
            r0 = 1
            r6.p(r0)
        L1f:
            int r1 = r7 - r2
            int r3 = r6.f57358b
            if (r1 <= r3) goto L2c
            int r2 = r2 + r3
            r6.f57360d = r3
            r6.p(r0)
            goto L1f
        L2c:
            r6.f57360d = r1
            return
        L2f:
            int r5 = r5 - r3
            int r5 = r5 - r1
            r6.r(r5)
            ej.j r6 = p109ej.j.a()
            throw r6
        L39:
            ej.j r6 = new ej.j
            java.lang.String r7 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r6.<init>(r7)
            throw r6
    }

    public final boolean s(int r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.f57360d
            int r1 = r0 + r6
            int r2 = r5.f57358b
            if (r1 <= r2) goto L80
            int r1 = r5.f57363g
            int r1 = r1 + r0
            int r1 = r1 + r6
            int r3 = r5.f57364h
            r4 = 0
            if (r1 <= r3) goto L12
            goto L7f
        L12:
            java.io.InputStream r1 = r5.f57361e
            if (r1 == 0) goto L7f
            byte[] r3 = r5.f57357a
            if (r0 <= 0) goto L2c
            if (r2 <= r0) goto L20
            int r2 = r2 - r0
            java.lang.System.arraycopy(r3, r0, r3, r4, r2)
        L20:
            int r2 = r5.f57363g
            int r2 = r2 + r0
            r5.f57363g = r2
            int r2 = r5.f57358b
            int r2 = r2 - r0
            r5.f57358b = r2
            r5.f57360d = r4
        L2c:
            int r0 = r5.f57358b
            int r2 = r3.length
            int r2 = r2 - r0
            int r0 = r1.read(r3, r0, r2)
            if (r0 == 0) goto L61
            r1 = -1
            if (r0 < r1) goto L61
            int r1 = r3.length
            if (r0 > r1) goto L61
            if (r0 <= 0) goto L7f
            int r1 = r5.f57358b
            int r1 = r1 + r0
            r5.f57358b = r1
            int r0 = r5.f57363g
            int r0 = r0 + r6
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            int r0 = r0 - r1
            if (r0 > 0) goto L59
            r5.o()
            int r0 = r5.f57358b
            if (r0 < r6) goto L54
            r5 = 1
            return r5
        L54:
            boolean r5 = r5.s(r6)
            return r5
        L59:
            ej.j r5 = new ej.j
            java.lang.String r6 = "Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit."
            r5.<init>(r6)
            throw r5
        L61:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r1 = 102(0x66, float:1.43E-43)
            r6.<init>(r1)
            java.lang.String r1 = "InputStream#read(byte[]) returned invalid result: "
            r6.append(r1)
            r6.append(r0)
            java.lang.String r0 = "\nThe InputStream implementation is buggy."
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L7f:
            return r4
        L80:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 77
            r0.<init>(r1)
            java.lang.String r1 = "refillBuffer() called when "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = " bytes were already available in buffer"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
    }
}
