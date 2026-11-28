package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class o extends p109ej.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f57402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57403c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ej.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p109ej.o f57406c;

        public a(p109ej.o r2) {
                r1 = this;
                r1.<init>()
                r1.f57406c = r2
                r0 = 0
                r1.f57404a = r0
                byte[] r2 = r2.f57402b
                int r2 = r2.length
                r1.f57405b = r2
                return
        }

        public final byte e() {
                r3 = this;
                ej.o r0 = r3.f57406c     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld
                byte[] r0 = r0.f57402b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld
                int r1 = r3.f57404a     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld
                int r2 = r1 + 1
                r3.f57404a = r2     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld
                r3 = r0[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld
                return r3
            Ld:
                r3 = move-exception
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                java.lang.String r3 = r3.getMessage()
                r0.<init>(r3)
                throw r0
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f57404a
                int r1 = r1.f57405b
                if (r0 >= r1) goto L8
                r1 = 1
                return r1
            L8:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final java.lang.Byte next() {
                r0 = this;
                byte r0 = r0.e()
                java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
                return r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    public o(byte[] r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f57403c = r0
            r1.f57402b = r2
            return
    }

    @Override // p109ej.c
    public final int A(int r7, int r8, int r9) {
            r6 = this;
            int r9 = r9 + r8
            byte[] r6 = r6.f57402b
            if (r7 == 0) goto L95
            if (r8 < r9) goto L8
            return r7
        L8:
            byte r0 = (byte) r7
            r1 = -1
            r2 = -65
            r3 = -32
            if (r0 >= r3) goto L1f
            r7 = -62
            if (r0 < r7) goto L94
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r8 <= r2) goto L1c
            goto L94
        L1c:
            r8 = r7
            goto L95
        L1f:
            r4 = -16
            if (r0 >= r4) goto L4c
            int r7 = r7 >> 8
            int r7 = ~r7
            byte r7 = (byte) r7
            if (r7 != 0) goto L37
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r7 < r9) goto L34
            int r6 = Oc.c.i(r0, r8)
            return r6
        L34:
            r5 = r8
            r8 = r7
            r7 = r5
        L37:
            if (r7 > r2) goto L94
            r4 = -96
            if (r0 != r3) goto L3f
            if (r7 < r4) goto L94
        L3f:
            r3 = -19
            if (r0 != r3) goto L45
            if (r7 >= r4) goto L94
        L45:
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r8 <= r2) goto L1c
            goto L94
        L4c:
            int r3 = r7 >> 8
            int r3 = ~r3
            byte r3 = (byte) r3
            if (r3 != 0) goto L5f
            int r7 = r8 + 1
            r3 = r6[r8]
            if (r7 < r9) goto L5d
            int r6 = Oc.c.i(r0, r3)
            return r6
        L5d:
            r8 = 0
            goto L65
        L5f:
            int r7 = r7 >> 16
            byte r7 = (byte) r7
            r5 = r8
            r8 = r7
            r7 = r5
        L65:
            if (r8 != 0) goto L81
            int r8 = r7 + 1
            r7 = r6[r7]
            if (r8 < r9) goto L7e
            r6 = -12
            if (r0 > r6) goto L7d
            if (r3 > r2) goto L7d
            if (r7 <= r2) goto L76
            goto L7d
        L76:
            int r6 = r3 << 8
            r6 = r6 ^ r0
            int r7 = r7 << 16
            r6 = r6 ^ r7
            return r6
        L7d:
            return r1
        L7e:
            r5 = r8
            r8 = r7
            r7 = r5
        L81:
            if (r3 > r2) goto L94
            int r0 = r0 << 28
            int r3 = r3 + 112
            int r3 = r3 + r0
            int r0 = r3 >> 30
            if (r0 != 0) goto L94
            if (r8 > r2) goto L94
            int r8 = r7 + 1
            r7 = r6[r7]
            if (r7 <= r2) goto L95
        L94:
            return r1
        L95:
            int r6 = Oc.c.l(r6, r8, r9)
            return r6
    }

    @Override // p109ej.c
    public final int B() {
            r0 = this;
            int r0 = r0.f57403c
            return r0
    }

    @Override // p109ej.c
    public final java.lang.String D() throws java.io.UnsupportedEncodingException {
            r4 = this;
            java.lang.String r0 = new java.lang.String
            byte[] r4 = r4.f57402b
            int r1 = r4.length
            r2 = 0
            java.lang.String r3 = "UTF-8"
            r0.<init>(r4, r2, r1, r3)
            return r0
    }

    @Override // p109ej.c
    public final void F(java.io.OutputStream r1, int r2, int r3) throws java.io.IOException {
            r0 = this;
            byte[] r0 = r0.f57402b
            r1.write(r0, r2, r3)
            return
    }

    public final boolean H(p109ej.o r5, int r6, int r7) {
            r4 = this;
            byte[] r0 = r5.f57402b
            int r1 = r0.length
            byte[] r4 = r4.f57402b
            if (r7 > r1) goto L42
            int r1 = r6 + r7
            int r0 = r0.length
            byte[] r5 = r5.f57402b
            if (r1 > r0) goto L20
            r0 = 0
            r1 = r0
        L10:
            if (r1 >= r7) goto L1e
            r2 = r4[r1]
            r3 = r5[r6]
            if (r2 == r3) goto L19
            return r0
        L19:
            int r1 = r1 + 1
            int r6 = r6 + 1
            goto L10
        L1e:
            r4 = 1
            return r4
        L20:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            int r5 = r5.length
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 59
            r0.<init>(r1)
            java.lang.String r1 = "Ran off end of other: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ", "
            r0.append(r6)
            r0.append(r7)
            java.lang.String r5 = C3.c0.a(r5, r6, r0)
            r4.<init>(r5)
            throw r4
        L42:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            int r4 = r4.length
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r0 = 40
            r6.<init>(r0)
            java.lang.String r0 = "Length too large: "
            r6.append(r0)
            r6.append(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            throw r5
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p109ej.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r4.size()
            r3 = r5
            ej.c r3 = (p109ej.c) r3
            int r3 = r3.size()
            if (r1 == r3) goto L18
            return r2
        L18:
            int r1 = r4.size()
            if (r1 != 0) goto L1f
            return r0
        L1f:
            boolean r0 = r5 instanceof p109ej.o
            if (r0 == 0) goto L2e
            ej.o r5 = (p109ej.o) r5
            int r0 = r4.size()
            boolean r4 = r4.H(r5, r2, r0)
            return r4
        L2e:
            boolean r0 = r5 instanceof p109ej.s
            if (r0 == 0) goto L37
            boolean r4 = r5.equals(r4)
            return r4
        L37:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.length()
            int r1 = r1 + 49
            r0.<init>(r1)
            java.lang.String r1 = "Has a new type of ByteString been created? Found "
            java.lang.String r5 = J3.B.a(r0, r1, r5)
            r4.<init>(r5)
            throw r4
    }

    @Override // p109ej.c
    public void g(int r1, int r2, int r3, byte[] r4) {
            r0 = this;
            byte[] r0 = r0.f57402b
            java.lang.System.arraycopy(r0, r1, r4, r2, r3)
            return
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f57403c
            if (r0 != 0) goto L12
            int r0 = r2.size()
            r1 = 0
            int r0 = r2.y(r0, r1, r0)
            if (r0 != 0) goto L10
            r0 = 1
        L10:
            r2.f57403c = r0
        L12:
            return r0
    }

    @Override // p109ej.c, java.lang.Iterable
    public java.util.Iterator<java.lang.Byte> iterator() {
            r1 = this;
            ej.o$a r0 = new ej.o$a
            r0.<init>(r1)
            return r0
    }

    @Override // p109ej.c
    public final int n() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p109ej.c
    public final boolean q() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p109ej.c
    public final boolean r() {
            r2 = this;
            byte[] r2 = r2.f57402b
            int r0 = r2.length
            r1 = 0
            int r2 = Oc.c.l(r2, r1, r0)
            if (r2 != 0) goto Lc
            r2 = 1
            return r2
        Lc:
            return r1
    }

    @Override // p109ej.c
    public ej.c.a s() {
            r1 = this;
            ej.o$a r0 = new ej.o$a
            r0.<init>(r1)
            return r0
    }

    @Override // p109ej.c
    public int size() {
            r0 = this;
            byte[] r0 = r0.f57402b
            int r0 = r0.length
            return r0
    }

    @Override // p109ej.c
    public final int y(int r3, int r4, int r5) {
            r2 = this;
            r0 = r4
        L1:
            int r1 = r4 + r5
            if (r0 >= r1) goto Lf
            int r3 = r3 * 31
            byte[] r1 = r2.f57402b
            r1 = r1[r0]
            int r3 = r3 + r1
            int r0 = r0 + 1
            goto L1
        Lf:
            return r3
    }
}
