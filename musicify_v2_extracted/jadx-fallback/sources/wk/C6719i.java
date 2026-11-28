package wk;

/* JADX INFO: renamed from: wk.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6719i implements java.io.Serializable, java.lang.Comparable<wk.C6719i> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wk.C6719i f82416d = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f82417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f82418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient java.lang.String f82419c;

    /* JADX INFO: renamed from: wk.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static wk.C6719i a(java.lang.String r19) {
                r0 = r19
                r2 = 65
                r3 = 2
                r4 = 1
                java.lang.String r5 = "<this>"
                kotlin.jvm.internal.l.g(r0, r5)
                byte[] r5 = wk.C6711a.f82401a
                int r5 = r0.length()
            L11:
                r6 = 9
                r7 = 32
                r8 = 13
                r9 = 10
                if (r5 <= 0) goto L31
                int r10 = r5 + (-1)
                char r10 = r0.charAt(r10)
                r11 = 61
                if (r10 == r11) goto L2e
                if (r10 == r9) goto L2e
                if (r10 == r8) goto L2e
                if (r10 == r7) goto L2e
                if (r10 == r6) goto L2e
                goto L31
            L2e:
                int r5 = r5 + (-1)
                goto L11
            L31:
                long r10 = (long) r5
                r12 = 6
                long r10 = r10 * r12
                r12 = 8
                long r10 = r10 / r12
                int r10 = (int) r10
                byte[] r11 = new byte[r10]
                r12 = 0
                r13 = r12
                r14 = r13
                r15 = r14
            L3f:
                r16 = 0
                if (r12 >= r5) goto Laf
                r17 = 3
                char r1 = r0.charAt(r12)
                r18 = r2
                if (r2 > r1) goto L54
                r2 = 91
                if (r1 >= r2) goto L54
                int r1 = r1 + (-65)
                goto L8d
            L54:
                r2 = 97
                if (r2 > r1) goto L5f
                r2 = 123(0x7b, float:1.72E-43)
                if (r1 >= r2) goto L5f
                int r1 = r1 + (-71)
                goto L8d
            L5f:
                r2 = 48
                if (r2 > r1) goto L6a
                r2 = 58
                if (r1 >= r2) goto L6a
                int r1 = r1 + 4
                goto L8d
            L6a:
                r2 = 43
                if (r1 == r2) goto L8b
                r2 = 45
                if (r1 != r2) goto L73
                goto L8b
            L73:
                r2 = 47
                if (r1 == r2) goto L88
                r2 = 95
                if (r1 != r2) goto L7c
                goto L88
            L7c:
                if (r1 == r9) goto La9
                if (r1 == r8) goto La9
                if (r1 == r7) goto La9
                if (r1 != r6) goto L85
                goto La9
            L85:
                r11 = r16
                goto Le0
            L88:
                r1 = 63
                goto L8d
            L8b:
                r1 = 62
            L8d:
                int r2 = r14 << 6
                r1 = r1 | r2
                int r13 = r13 + r4
                int r2 = r13 % 4
                if (r2 != 0) goto La8
                int r2 = r15 + 1
                int r14 = r1 >> 16
                byte r14 = (byte) r14
                r11[r15] = r14
                int r14 = r15 + 2
                int r6 = r1 >> 8
                byte r6 = (byte) r6
                r11[r2] = r6
                int r15 = r15 + 3
                byte r2 = (byte) r1
                r11[r14] = r2
            La8:
                r14 = r1
            La9:
                int r12 = r12 + r4
                r2 = r18
                r6 = 9
                goto L3f
            Laf:
                r17 = 3
                int r13 = r13 % 4
                if (r13 == r4) goto L85
                if (r13 == r3) goto Lcb
                r0 = r17
                if (r13 == r0) goto Lbc
                goto Ld4
            Lbc:
                int r0 = r14 << 6
                int r4 = r4 + r15
                int r1 = r0 >> 16
                byte r1 = (byte) r1
                r11[r15] = r1
                int r15 = r15 + r3
                int r0 = r0 >> 8
                byte r0 = (byte) r0
                r11[r4] = r0
                goto Ld4
            Lcb:
                int r0 = r14 << 12
                int r4 = r4 + r15
                int r0 = r0 >> 16
                byte r0 = (byte) r0
                r11[r15] = r0
                r15 = r4
            Ld4:
                if (r15 != r10) goto Ld7
                goto Le0
            Ld7:
                byte[] r11 = java.util.Arrays.copyOf(r11, r15)
                java.lang.String r0 = "copyOf(...)"
                kotlin.jvm.internal.l.f(r11, r0)
            Le0:
                if (r11 == 0) goto Le8
                wk.i r0 = new wk.i
                r0.<init>(r11)
                return r0
            Le8:
                return r16
        }

        public static wk.C6719i b(java.lang.String r5) {
                int r0 = r5.length()
                int r0 = r0 % 2
                if (r0 != 0) goto L36
                int r0 = r5.length()
                int r0 = r0 / 2
                byte[] r1 = new byte[r0]
                r2 = 0
            L11:
                if (r2 >= r0) goto L30
                int r3 = r2 * 2
                char r4 = r5.charAt(r3)
                int r4 = xk.b.a(r4)
                int r4 = r4 << 4
                int r3 = r3 + 1
                char r3 = r5.charAt(r3)
                int r3 = xk.b.a(r3)
                int r3 = r3 + r4
                byte r3 = (byte) r3
                r1[r2] = r3
                int r2 = r2 + 1
                goto L11
            L30:
                wk.i r5 = new wk.i
                r5.<init>(r1)
                return r5
            L36:
                java.lang.String r0 = "Unexpected hex string: "
                java.lang.String r5 = r0.concat(r5)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r5 = r5.toString()
                r0.<init>(r5)
                throw r0
        }

        public static wk.C6719i c(java.lang.String r3) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r3, r0)
                wk.i r0 = new wk.i
                java.nio.charset.Charset r1 = Gj.C1150b.f5517b
                byte[] r1 = r3.getBytes(r1)
                java.lang.String r2 = "getBytes(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r0.<init>(r1)
                r0.f82419c = r3
                return r0
        }

        public static wk.C6719i d(byte[] r8) {
                wk.i r0 = wk.C6719i.f82416d
                int r0 = r8.length
                int r1 = r8.length
                long r2 = (long) r1
                r1 = 0
                long r4 = (long) r1
                long r6 = (long) r0
                E0.x.l(r2, r4, r6)
                wk.i r2 = new wk.i
                byte[] r8 = p242la.C5335f0.m(r8, r1, r0)
                r2.<init>(r8)
                return r2
        }
    }

    static {
            wk.i r0 = new wk.i
            r1 = 0
            byte[] r1 = new byte[r1]
            r0.<init>(r1)
            wk.C6719i.f82416d = r0
            return
    }

    public C6719i(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f82417a = r2
            return
    }

    public static int q(wk.C6719i r1, wk.C6719i r2) {
            r1.getClass()
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            byte[] r2 = r2.f82417a
            r0 = 0
            int r1 = r1.p(r0, r2)
            return r1
    }

    private final void readObject(java.io.ObjectInputStream r6) throws java.io.IOException {
            r5 = this;
            int r0 = r6.readInt()
            if (r0 < 0) goto L33
            byte[] r1 = new byte[r0]
            r2 = 0
        L9:
            if (r2 >= r0) goto L1c
            int r3 = r0 - r2
            int r3 = r6.read(r1, r2, r3)
            r4 = -1
            if (r3 == r4) goto L16
            int r2 = r2 + r3
            goto L9
        L16:
            java.io.EOFException r5 = new java.io.EOFException
            r5.<init>()
            throw r5
        L1c:
            wk.i r6 = new wk.i
            r6.<init>(r1)
            java.lang.Class<wk.i> r0 = wk.C6719i.class
            java.lang.String r1 = "a"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)
            r1 = 1
            r0.setAccessible(r1)
            byte[] r6 = r6.f82417a
            r0.set(r5, r6)
            return
        L33:
            java.lang.String r5 = "byteCount < 0: "
            java.lang.String r5 = F9.c.a(r0, r5)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public static int u(wk.C6719i r1, wk.C6719i r2) {
            r1.getClass()
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            byte[] r2 = r2.f82417a
            int r1 = r1.t(r2)
            return r1
    }

    private final void writeObject(java.io.ObjectOutputStream r2) throws java.io.IOException {
            r1 = this;
            byte[] r0 = r1.f82417a
            int r0 = r0.length
            r2.writeInt(r0)
            byte[] r1 = r1.f82417a
            r2.write(r1)
            return
    }

    public static /* synthetic */ wk.C6719i y(wk.C6719i r1, int r2, int r3, int r4) {
            r0 = r4 & 1
            if (r0 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            r3 = -1234567890(0xffffffffb669fd2e, float:-3.4867076E-6)
        Lc:
            wk.i r1 = r1.x(r2, r3)
            return r1
    }

    public final java.lang.String A() {
            r3 = this;
            java.lang.String r0 = r3.f82419c
            if (r0 != 0) goto L17
            byte[] r0 = r3.r()
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            r1.<init>(r0, r2)
            r3.f82419c = r1
            return r1
        L17:
            return r0
    }

    public void B(wk.C6716f r2, int r3) {
            r1 = this;
            java.lang.String r0 = "buffer"
            kotlin.jvm.internal.l.g(r2, r0)
            byte[] r1 = r1.f82417a
            r2.c0(r3, r1)
            return
    }

    public java.lang.String a() {
            r12 = this;
            byte[] r12 = r12.f82417a
            byte[] r0 = wk.C6711a.f82401a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r12, r1)
            java.lang.String r1 = "map"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = r12.length
            r2 = 2
            int r1 = r1 + r2
            int r1 = r1 / 3
            int r1 = r1 * 4
            byte[] r1 = new byte[r1]
            int r3 = r12.length
            int r4 = r12.length
            int r4 = r4 % 3
            int r3 = r3 - r4
            r4 = 0
            r5 = r4
        L1e:
            if (r4 >= r3) goto L5b
            int r6 = r4 + 1
            r7 = r12[r4]
            int r8 = r4 + 2
            r6 = r12[r6]
            int r4 = r4 + 3
            r8 = r12[r8]
            int r9 = r5 + 1
            r10 = r7 & 255(0xff, float:3.57E-43)
            int r10 = r10 >> r2
            r10 = r0[r10]
            r1[r5] = r10
            int r10 = r5 + 2
            r7 = r7 & 3
            int r7 = r7 << 4
            r11 = r6 & 255(0xff, float:3.57E-43)
            int r11 = r11 >> 4
            r7 = r7 | r11
            r7 = r0[r7]
            r1[r9] = r7
            int r7 = r5 + 3
            r6 = r6 & 15
            int r6 = r6 << r2
            r9 = r8 & 255(0xff, float:3.57E-43)
            int r9 = r9 >> 6
            r6 = r6 | r9
            r6 = r0[r6]
            r1[r10] = r6
            int r5 = r5 + 4
            r6 = r8 & 63
            r6 = r0[r6]
            r1[r7] = r6
            goto L1e
        L5b:
            int r6 = r12.length
            int r6 = r6 - r3
            r3 = 1
            r7 = 61
            if (r6 == r3) goto L8f
            if (r6 == r2) goto L65
            goto Lab
        L65:
            int r3 = r4 + 1
            r4 = r12[r4]
            r12 = r12[r3]
            int r3 = r5 + 1
            r6 = r4 & 255(0xff, float:3.57E-43)
            int r6 = r6 >> r2
            r6 = r0[r6]
            r1[r5] = r6
            int r6 = r5 + 2
            r4 = r4 & 3
            int r4 = r4 << 4
            r8 = r12 & 255(0xff, float:3.57E-43)
            int r8 = r8 >> 4
            r4 = r4 | r8
            r4 = r0[r4]
            r1[r3] = r4
            int r5 = r5 + 3
            r12 = r12 & 15
            int r12 = r12 << r2
            r12 = r0[r12]
            r1[r6] = r12
            r1[r5] = r7
            goto Lab
        L8f:
            r12 = r12[r4]
            int r3 = r5 + 1
            r4 = r12 & 255(0xff, float:3.57E-43)
            int r2 = r4 >> 2
            r2 = r0[r2]
            r1[r5] = r2
            int r2 = r5 + 2
            r12 = r12 & 3
            int r12 = r12 << 4
            r12 = r0[r12]
            r1[r3] = r12
            int r5 = r5 + 3
            r1[r2] = r7
            r1[r5] = r7
        Lab:
            java.lang.String r12 = new java.lang.String
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            r12.<init>(r1, r0)
            return r12
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(wk.C6719i r1) {
            r0 = this;
            wk.i r1 = (wk.C6719i) r1
            int r0 = r0.e(r1)
            return r0
    }

    public final int e(wk.C6719i r10) {
            r9 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r10, r0)
            int r0 = r9.n()
            int r1 = r10.n()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2c
            byte r7 = r9.s(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.s(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2b
            return r5
        L2b:
            return r6
        L2c:
            if (r0 != r1) goto L2f
            return r3
        L2f:
            if (r0 >= r1) goto L32
            return r5
        L32:
            return r6
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r4 != r3) goto L3
            goto L1a
        L3:
            boolean r0 = r4 instanceof wk.C6719i
            r1 = 0
            if (r0 == 0) goto L1c
            wk.i r4 = (wk.C6719i) r4
            int r0 = r4.n()
            byte[] r3 = r3.f82417a
            int r2 = r3.length
            if (r0 != r2) goto L1c
            int r0 = r3.length
            boolean r3 = r4.v(r1, r1, r0, r3)
            if (r3 == 0) goto L1c
        L1a:
            r3 = 1
            return r3
        L1c:
            return r1
    }

    public wk.C6719i g(java.lang.String r3) {
            r2 = this;
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)
            byte[] r0 = r2.f82417a
            int r2 = r2.n()
            r1 = 0
            r3.update(r0, r1, r2)
            byte[] r2 = r3.digest()
            wk.i r3 = new wk.i
            kotlin.jvm.internal.l.d(r2)
            r3.<init>(r2)
            return r3
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.f82418b
            if (r0 == 0) goto L5
            return r0
        L5:
            byte[] r0 = r1.f82417a
            int r0 = java.util.Arrays.hashCode(r0)
            r1.f82418b = r0
            return r0
    }

    public int n() {
            r0 = this;
            byte[] r0 = r0.f82417a
            int r0 = r0.length
            return r0
    }

    public java.lang.String o() {
            r8 = this;
            byte[] r8 = r8.f82417a
            int r0 = r8.length
            int r0 = r0 * 2
            char[] r0 = new char[r0]
            int r1 = r8.length
            r2 = 0
            r3 = r2
        La:
            if (r2 >= r1) goto L25
            r4 = r8[r2]
            int r5 = r3 + 1
            char[] r6 = xk.b.f84140a
            int r7 = r4 >> 4
            r7 = r7 & 15
            char r7 = r6[r7]
            r0[r3] = r7
            int r3 = r3 + 2
            r4 = r4 & 15
            char r4 = r6[r4]
            r0[r5] = r4
            int r2 = r2 + 1
            goto La
        L25:
            java.lang.String r8 = new java.lang.String
            r8.<init>(r0)
            return r8
    }

    public int p(int r5, byte[] r6) {
            r4 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r6, r0)
            byte[] r0 = r4.f82417a
            int r0 = r0.length
            int r1 = r6.length
            int r0 = r0 - r1
            r1 = 0
            int r5 = java.lang.Math.max(r5, r1)
            if (r5 > r0) goto L20
        L11:
            byte[] r2 = r4.f82417a
            int r3 = r6.length
            boolean r2 = E0.x.k(r5, r2, r1, r6, r3)
            if (r2 == 0) goto L1b
            return r5
        L1b:
            if (r5 == r0) goto L20
            int r5 = r5 + 1
            goto L11
        L20:
            r4 = -1
            return r4
    }

    public byte[] r() {
            r0 = this;
            byte[] r0 = r0.f82417a
            return r0
    }

    public byte s(int r1) {
            r0 = this;
            byte[] r0 = r0.f82417a
            r0 = r0[r1]
            return r0
    }

    public int t(byte[] r5) {
            r4 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.n()
            byte[] r1 = r4.f82417a
            int r1 = r1.length
            int r2 = r5.length
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
        L12:
            r1 = -1
            if (r1 >= r0) goto L23
            byte[] r1 = r4.f82417a
            r2 = 0
            int r3 = r5.length
            boolean r1 = E0.x.k(r0, r1, r2, r5, r3)
            if (r1 == 0) goto L20
            return r0
        L20:
            int r0 = r0 + (-1)
            goto L12
        L23:
            return r1
    }

    public java.lang.String toString() {
            r19 = this;
            r0 = r19
            byte[] r3 = r0.f82417a
            int r4 = r3.length
            if (r4 != 0) goto La
            java.lang.String r0 = "[size=0]"
            return r0
        La:
            int r4 = r3.length
            r6 = 0
            r7 = 0
            r8 = 0
        Le:
            r10 = 64
            if (r6 >= r4) goto L1c4
            r11 = r3[r6]
            r12 = 65533(0xfffd, float:9.1831E-41)
            r13 = 160(0xa0, float:2.24E-43)
            r14 = 127(0x7f, float:1.78E-43)
            r15 = 32
            r16 = 2
            r1 = 13
            r17 = 1
            r2 = 10
            r5 = 65536(0x10000, float:9.1835E-41)
            if (r11 < 0) goto L7a
            int r18 = r8 + 1
            if (r8 != r10) goto L2f
            goto L1c4
        L2f:
            if (r11 == r2) goto L3f
            if (r11 == r1) goto L3f
            if (r11 < 0) goto L39
            if (r11 >= r15) goto L39
            goto L1c3
        L39:
            if (r14 > r11) goto L3f
            if (r11 >= r13) goto L3f
            goto L1c3
        L3f:
            if (r11 != r12) goto L43
            goto L1c3
        L43:
            if (r11 >= r5) goto L48
            r8 = r17
            goto L4a
        L48:
            r8 = r16
        L4a:
            int r7 = r7 + r8
            int r6 = r6 + 1
        L4d:
            r8 = r18
            if (r6 >= r4) goto Le
            r11 = r3[r6]
            if (r11 < 0) goto Le
            int r6 = r6 + 1
            int r18 = r8 + 1
            if (r8 != r10) goto L5d
            goto L1c4
        L5d:
            if (r11 == r2) goto L6d
            if (r11 == r1) goto L6d
            if (r11 < 0) goto L67
            if (r11 >= r15) goto L67
            goto L1c3
        L67:
            if (r14 > r11) goto L6d
            if (r11 >= r13) goto L6d
            goto L1c3
        L6d:
            if (r11 != r12) goto L71
            goto L1c3
        L71:
            if (r11 >= r5) goto L76
            r8 = r17
            goto L78
        L76:
            r8 = r16
        L78:
            int r7 = r7 + r8
            goto L4d
        L7a:
            int r9 = r11 >> 5
            r5 = -2
            r12 = 128(0x80, float:1.8E-43)
            if (r9 != r5) goto Lcc
            int r5 = r6 + 1
            if (r4 > r5) goto L89
            if (r8 != r10) goto L1c3
            goto L1c4
        L89:
            r5 = r3[r5]
            r9 = r5 & 192(0xc0, float:2.69E-43)
            if (r9 != r12) goto Lc8
            r5 = r5 ^ 3968(0xf80, float:5.56E-42)
            int r9 = r11 << 6
            r5 = r5 ^ r9
            if (r5 >= r12) goto L9a
            if (r8 != r10) goto L1c3
            goto L1c4
        L9a:
            int r9 = r8 + 1
            if (r8 != r10) goto La0
            goto L1c4
        La0:
            if (r5 == r2) goto Lb0
            if (r5 == r1) goto Lb0
            if (r5 < 0) goto Laa
            if (r5 >= r15) goto Laa
            goto L1c3
        Laa:
            if (r14 > r5) goto Lb0
            if (r5 >= r13) goto Lb0
            goto L1c3
        Lb0:
            r1 = 65533(0xfffd, float:9.1831E-41)
            if (r5 != r1) goto Lb7
            goto L1c3
        Lb7:
            r1 = 65536(0x10000, float:9.1835E-41)
            if (r5 >= r1) goto Lbe
            r1 = r17
            goto Lc0
        Lbe:
            r1 = r16
        Lc0:
            int r7 = r7 + r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            int r6 = r6 + 2
        Lc5:
            r8 = r9
            goto Le
        Lc8:
            if (r8 != r10) goto L1c3
            goto L1c4
        Lcc:
            int r9 = r11 >> 4
            r13 = 57344(0xe000, float:8.0356E-41)
            r14 = 55296(0xd800, float:7.7486E-41)
            if (r9 != r5) goto L140
            int r5 = r6 + 2
            if (r4 > r5) goto Lde
            if (r8 != r10) goto L1c3
            goto L1c4
        Lde:
            int r9 = r6 + 1
            r9 = r3[r9]
            r15 = r9 & 192(0xc0, float:2.69E-43)
            if (r15 != r12) goto L13c
            r5 = r3[r5]
            r15 = r5 & 192(0xc0, float:2.69E-43)
            if (r15 != r12) goto L138
            r12 = -123008(0xfffffffffffe1f80, float:NaN)
            r5 = r5 ^ r12
            int r9 = r9 << 6
            r5 = r5 ^ r9
            int r9 = r11 << 12
            r5 = r5 ^ r9
            r9 = 2048(0x800, float:2.87E-42)
            if (r5 >= r9) goto Lfe
            if (r8 != r10) goto L1c3
            goto L1c4
        Lfe:
            if (r14 > r5) goto L106
            if (r5 >= r13) goto L106
            if (r8 != r10) goto L1c3
            goto L1c4
        L106:
            int r9 = r8 + 1
            if (r8 != r10) goto L10c
            goto L1c4
        L10c:
            if (r5 == r2) goto L122
            if (r5 == r1) goto L122
            if (r5 < 0) goto L118
            r1 = 32
            if (r5 >= r1) goto L118
            goto L1c3
        L118:
            r1 = 127(0x7f, float:1.78E-43)
            if (r1 > r5) goto L122
            r1 = 160(0xa0, float:2.24E-43)
            if (r5 >= r1) goto L122
            goto L1c3
        L122:
            r1 = 65533(0xfffd, float:9.1831E-41)
            if (r5 != r1) goto L129
            goto L1c3
        L129:
            r1 = 65536(0x10000, float:9.1835E-41)
            if (r5 >= r1) goto L130
            r1 = r17
            goto L132
        L130:
            r1 = r16
        L132:
            int r7 = r7 + r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            int r6 = r6 + 3
            goto Lc5
        L138:
            if (r8 != r10) goto L1c3
            goto L1c4
        L13c:
            if (r8 != r10) goto L1c3
            goto L1c4
        L140:
            int r9 = r11 >> 3
            if (r9 != r5) goto L1c0
            int r5 = r6 + 3
            if (r4 > r5) goto L14c
            if (r8 != r10) goto L1c3
            goto L1c4
        L14c:
            int r9 = r6 + 1
            r9 = r3[r9]
            r15 = r9 & 192(0xc0, float:2.69E-43)
            if (r15 != r12) goto L1bd
            int r15 = r6 + 2
            r15 = r3[r15]
            r1 = r15 & 192(0xc0, float:2.69E-43)
            if (r1 != r12) goto L1ba
            r1 = r3[r5]
            r5 = r1 & 192(0xc0, float:2.69E-43)
            if (r5 != r12) goto L1b7
            r5 = 3678080(0x381f80, float:5.154088E-39)
            r1 = r1 ^ r5
            int r5 = r15 << 6
            r1 = r1 ^ r5
            int r5 = r9 << 12
            r1 = r1 ^ r5
            int r5 = r11 << 18
            r1 = r1 ^ r5
            r5 = 1114111(0x10ffff, float:1.561202E-39)
            if (r1 <= r5) goto L177
            if (r8 != r10) goto L1c3
            goto L1c4
        L177:
            if (r14 > r1) goto L17e
            if (r1 >= r13) goto L17e
            if (r8 != r10) goto L1c3
            goto L1c4
        L17e:
            r5 = 65536(0x10000, float:9.1835E-41)
            if (r1 >= r5) goto L185
            if (r8 != r10) goto L1c3
            goto L1c4
        L185:
            int r5 = r8 + 1
            if (r8 != r10) goto L18a
            goto L1c4
        L18a:
            if (r1 == r2) goto L1a0
            r2 = 13
            if (r1 == r2) goto L1a0
            if (r1 < 0) goto L197
            r2 = 32
            if (r1 >= r2) goto L197
            goto L1c3
        L197:
            r2 = 127(0x7f, float:1.78E-43)
            if (r2 > r1) goto L1a0
            r2 = 160(0xa0, float:2.24E-43)
            if (r1 >= r2) goto L1a0
            goto L1c3
        L1a0:
            r2 = 65533(0xfffd, float:9.1831E-41)
            if (r1 != r2) goto L1a6
            goto L1c3
        L1a6:
            r2 = 65536(0x10000, float:9.1835E-41)
            if (r1 >= r2) goto L1ad
            r1 = r17
            goto L1af
        L1ad:
            r1 = r16
        L1af:
            int r7 = r7 + r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            int r6 = r6 + 4
            r8 = r5
            goto Le
        L1b7:
            if (r8 != r10) goto L1c3
            goto L1c4
        L1ba:
            if (r8 != r10) goto L1c3
            goto L1c4
        L1bd:
            if (r8 != r10) goto L1c3
            goto L1c4
        L1c0:
            if (r8 != r10) goto L1c3
            goto L1c4
        L1c3:
            r7 = -1
        L1c4:
            java.lang.String r1 = "…]"
            java.lang.String r2 = "[size="
            r3 = 93
            r4 = -1
            if (r7 != r4) goto L234
            byte[] r4 = r0.f82417a
            int r4 = r4.length
            if (r4 > r10) goto L1e8
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[hex="
            r1.<init>(r2)
            java.lang.String r0 = r0.o()
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            return r0
        L1e8:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            byte[] r2 = r0.f82417a
            int r2 = r2.length
            r3.append(r2)
            java.lang.String r2 = " hex="
            r3.append(r2)
            byte[] r2 = r0.f82417a
            int r4 = r2.length
            if (r10 > r4) goto L21a
            int r4 = r2.length
            if (r10 != r4) goto L201
            goto L20b
        L201:
            wk.i r0 = new wk.i
            r4 = 0
            byte[] r2 = p242la.C5335f0.m(r2, r4, r10)
            r0.<init>(r2)
        L20b:
            java.lang.String r0 = r0.o()
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            return r0
        L21a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "endIndex > length("
            r1.<init>(r2)
            byte[] r0 = r0.f82417a
            int r0 = r0.length
            r2 = 41
            java.lang.String r0 = J3.C1366x.d(r1, r0, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L234:
            java.lang.String r4 = r0.A()
            r5 = 0
            java.lang.String r5 = r4.substring(r5, r7)
            java.lang.String r6 = "substring(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.String r6 = "\\"
            java.lang.String r8 = "\\\\"
            java.lang.String r5 = Gj.w.B(r5, r6, r8)
            java.lang.String r6 = "\n"
            java.lang.String r8 = "\\n"
            java.lang.String r5 = Gj.w.B(r5, r6, r8)
            java.lang.String r6 = "\r"
            java.lang.String r8 = "\\r"
            java.lang.String r5 = Gj.w.B(r5, r6, r8)
            int r4 = r4.length()
            if (r7 >= r4) goto L27b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            byte[] r0 = r0.f82417a
            int r0 = r0.length
            r3.append(r0)
            java.lang.String r0 = " text="
            r3.append(r0)
            r3.append(r5)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            return r0
        L27b:
            java.lang.String r0 = "[text="
            java.lang.String r0 = J3.J.c(r3, r0, r5)
            return r0
    }

    public boolean v(int r2, int r3, int r4, byte[] r5) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r5, r0)
            if (r2 < 0) goto L1b
            byte[] r1 = r1.f82417a
            int r0 = r1.length
            int r0 = r0 - r4
            if (r2 > r0) goto L1b
            if (r3 < 0) goto L1b
            int r0 = r5.length
            int r0 = r0 - r4
            if (r3 > r0) goto L1b
            boolean r1 = E0.x.k(r2, r1, r3, r5, r4)
            if (r1 == 0) goto L1b
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public boolean w(int r2, wk.C6719i r3, int r4) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r3, r0)
            byte[] r1 = r1.f82417a
            r0 = 0
            boolean r1 = r3.v(r0, r2, r4, r1)
            return r1
    }

    public wk.C6719i x(int r3, int r4) {
            r2 = this;
            r0 = -1234567890(0xffffffffb669fd2e, float:-3.4867076E-6)
            if (r4 != r0) goto L9
            int r4 = r2.n()
        L9:
            if (r3 < 0) goto L46
            byte[] r0 = r2.f82417a
            int r1 = r0.length
            if (r4 > r1) goto L2c
            int r1 = r4 - r3
            if (r1 < 0) goto L24
            if (r3 != 0) goto L1a
            int r1 = r0.length
            if (r4 != r1) goto L1a
            return r2
        L1a:
            wk.i r2 = new wk.i
            byte[] r3 = p242la.C5335f0.m(r0, r3, r4)
            r2.<init>(r3)
            return r2
        L24:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "endIndex < beginIndex"
            r2.<init>(r3)
            throw r2
        L2c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "endIndex > length("
            r3.<init>(r4)
            byte[] r2 = r2.f82417a
            int r2 = r2.length
            r4 = 41
            java.lang.String r2 = J3.C1366x.d(r3, r2, r4)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L46:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "beginIndex < 0"
            r2.<init>(r3)
            throw r2
    }

    public wk.C6719i z() {
            r5 = this;
            r0 = 0
        L1:
            byte[] r1 = r5.f82417a
            int r2 = r1.length
            if (r0 >= r2) goto L3d
            r2 = r1[r0]
            r3 = 65
            if (r2 < r3) goto L3a
            r4 = 90
            if (r2 <= r4) goto L11
            goto L3a
        L11:
            int r5 = r1.length
            byte[] r5 = java.util.Arrays.copyOf(r1, r5)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            int r1 = r0 + 1
            int r2 = r2 + 32
            byte r2 = (byte) r2
            r5[r0] = r2
        L22:
            int r0 = r5.length
            if (r1 >= r0) goto L34
            r0 = r5[r1]
            if (r0 < r3) goto L31
            if (r0 <= r4) goto L2c
            goto L31
        L2c:
            int r0 = r0 + 32
            byte r0 = (byte) r0
            r5[r1] = r0
        L31:
            int r1 = r1 + 1
            goto L22
        L34:
            wk.i r0 = new wk.i
            r0.<init>(r5)
            return r0
        L3a:
            int r0 = r0 + 1
            goto L1
        L3d:
            return r5
    }
}
