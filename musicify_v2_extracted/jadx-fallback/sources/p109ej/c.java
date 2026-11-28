package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements java.lang.Iterable<java.lang.Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p109ej.o f57350a = null;

    /* JADX INFO: compiled from: MusicApp */
    public interface a extends java.util.Iterator<java.lang.Byte> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends java.io.OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f57351f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList<p109ej.c> f57353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f57355d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57356e;

        static {
                r0 = 0
                byte[] r0 = new byte[r0]
                ej.c.b.f57351f = r0
                return
        }

        public b() {
                r2 = this;
                r2.<init>()
                r0 = 128(0x80, float:1.8E-43)
                r2.f57352a = r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r2.f57353b = r1
                byte[] r0 = new byte[r0]
                r2.f57355d = r0
                return
        }

        public final void a(int r4) {
                r3 = this;
                java.util.ArrayList<ej.c> r0 = r3.f57353b
                ej.o r1 = new ej.o
                byte[] r2 = r3.f57355d
                r1.<init>(r2)
                r0.add(r1)
                int r0 = r3.f57354c
                byte[] r1 = r3.f57355d
                int r1 = r1.length
                int r0 = r0 + r1
                r3.f57354c = r0
                int r0 = r0 >>> 1
                int r4 = java.lang.Math.max(r4, r0)
                int r0 = r3.f57352a
                int r4 = java.lang.Math.max(r0, r4)
                byte[] r4 = new byte[r4]
                r3.f57355d = r4
                r4 = 0
                r3.f57356e = r4
                return
        }

        public final void b() {
                r6 = this;
                int r0 = r6.f57356e
                byte[] r1 = r6.f57355d
                int r2 = r1.length
                java.util.ArrayList<ej.c> r3 = r6.f57353b
                r4 = 0
                if (r0 >= r2) goto L1f
                if (r0 <= 0) goto L2d
                byte[] r2 = new byte[r0]
                int r5 = r1.length
                int r0 = java.lang.Math.min(r5, r0)
                java.lang.System.arraycopy(r1, r4, r2, r4, r0)
                ej.o r0 = new ej.o
                r0.<init>(r2)
                r3.add(r0)
                goto L2d
            L1f:
                ej.o r0 = new ej.o
                byte[] r1 = r6.f57355d
                r0.<init>(r1)
                r3.add(r0)
                byte[] r0 = ej.c.b.f57351f
                r6.f57355d = r0
            L2d:
                int r0 = r6.f57354c
                int r1 = r6.f57356e
                int r0 = r0 + r1
                r6.f57354c = r0
                r6.f57356e = r4
                return
        }

        public final synchronized p109ej.c c() {
                r3 = this;
                monitor-enter(r3)
                r3.b()     // Catch: java.lang.Throwable -> L39
                java.util.ArrayList<ej.c> r0 = r3.f57353b     // Catch: java.lang.Throwable -> L39
                if (r0 != 0) goto L22
                java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L39
                r1.<init>()     // Catch: java.lang.Throwable -> L39
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L39
            L11:
                boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L39
                if (r2 == 0) goto L21
                java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L39
                ej.c r2 = (p109ej.c) r2     // Catch: java.lang.Throwable -> L39
                r1.add(r2)     // Catch: java.lang.Throwable -> L39
                goto L11
            L21:
                r0 = r1
            L22:
                boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L39
                if (r1 == 0) goto L2b
                ej.o r0 = p109ej.c.f57350a     // Catch: java.lang.Throwable -> L39
                goto L37
            L2b:
                java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L39
                int r0 = r0.size()     // Catch: java.lang.Throwable -> L39
                ej.c r0 = p109ej.c.d(r1, r0)     // Catch: java.lang.Throwable -> L39
            L37:
                monitor-exit(r3)
                return r0
            L39:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
                throw r0
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.String r0 = "<ByteString.Output@%s size=%d>"
                int r1 = java.lang.System.identityHashCode(r4)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                monitor-enter(r4)
                int r2 = r4.f57354c     // Catch: java.lang.Throwable -> L1e
                int r3 = r4.f57356e     // Catch: java.lang.Throwable -> L1e
                int r2 = r2 + r3
                monitor-exit(r4)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r4 = new java.lang.Object[]{r1, r4}
                java.lang.String r4 = java.lang.String.format(r0, r4)
                return r4
            L1e:
                r0 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
                throw r0
        }

        @Override // java.io.OutputStream
        public final synchronized void write(int r4) {
                r3 = this;
                monitor-enter(r3)
                int r0 = r3.f57356e     // Catch: java.lang.Throwable -> Ld
                byte[] r1 = r3.f57355d     // Catch: java.lang.Throwable -> Ld
                int r1 = r1.length     // Catch: java.lang.Throwable -> Ld
                if (r0 != r1) goto Lf
                r0 = 1
                r3.a(r0)     // Catch: java.lang.Throwable -> Ld
                goto Lf
            Ld:
                r4 = move-exception
                goto L1c
            Lf:
                byte[] r0 = r3.f57355d     // Catch: java.lang.Throwable -> Ld
                int r1 = r3.f57356e     // Catch: java.lang.Throwable -> Ld
                int r2 = r1 + 1
                r3.f57356e = r2     // Catch: java.lang.Throwable -> Ld
                byte r4 = (byte) r4     // Catch: java.lang.Throwable -> Ld
                r0[r1] = r4     // Catch: java.lang.Throwable -> Ld
                monitor-exit(r3)
                return
            L1c:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld
                throw r4
        }

        @Override // java.io.OutputStream
        public final synchronized void write(byte[] r4, int r5, int r6) {
                r3 = this;
                monitor-enter(r3)
                byte[] r0 = r3.f57355d     // Catch: java.lang.Throwable -> L12
                int r1 = r0.length     // Catch: java.lang.Throwable -> L12
                int r2 = r3.f57356e     // Catch: java.lang.Throwable -> L12
                int r1 = r1 - r2
                if (r6 > r1) goto L14
                java.lang.System.arraycopy(r4, r5, r0, r2, r6)     // Catch: java.lang.Throwable -> L12
                int r4 = r3.f57356e     // Catch: java.lang.Throwable -> L12
                int r4 = r4 + r6
                r3.f57356e = r4     // Catch: java.lang.Throwable -> L12
                goto L26
            L12:
                r4 = move-exception
                goto L28
            L14:
                int r1 = r0.length     // Catch: java.lang.Throwable -> L12
                int r1 = r1 - r2
                java.lang.System.arraycopy(r4, r5, r0, r2, r1)     // Catch: java.lang.Throwable -> L12
                int r5 = r5 + r1
                int r6 = r6 - r1
                r3.a(r6)     // Catch: java.lang.Throwable -> L12
                byte[] r0 = r3.f57355d     // Catch: java.lang.Throwable -> L12
                r1 = 0
                java.lang.System.arraycopy(r4, r5, r0, r1, r6)     // Catch: java.lang.Throwable -> L12
                r3.f57356e = r6     // Catch: java.lang.Throwable -> L12
            L26:
                monitor-exit(r3)
                return
            L28:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
                throw r4
        }
    }

    static {
            ej.o r0 = new ej.o
            r1 = 0
            byte[] r1 = new byte[r1]
            r0.<init>(r1)
            p109ej.c.f57350a = r0
            return
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public static p109ej.c d(java.util.Iterator<p109ej.c> r2, int r3) {
            r0 = 1
            if (r3 != r0) goto La
            java.lang.Object r2 = r2.next()
            ej.c r2 = (p109ej.c) r2
            return r2
        La:
            int r0 = r3 >>> 1
            ej.c r1 = d(r2, r0)
            int r3 = r3 - r0
            ej.c r2 = d(r2, r3)
            ej.c r2 = r1.e(r2)
            return r2
    }

    public static ej.c.b u() {
            ej.c$b r0 = new ej.c$b
            r0.<init>()
            return r0
    }

    public abstract int A(int r1, int r2, int r3);

    public abstract int B();

    public abstract java.lang.String D() throws java.io.UnsupportedEncodingException;

    public final java.lang.String E() {
            r2 = this;
            java.lang.String r2 = r2.D()     // Catch: java.io.UnsupportedEncodingException -> L5
            return r2
        L5:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "UTF-8 not supported?"
            r0.<init>(r1, r2)
            throw r0
    }

    public abstract void F(java.io.OutputStream r1, int r2, int r3) throws java.io.IOException;

    public final p109ej.c e(p109ej.c r8) {
            r7 = this;
            int r0 = r7.size()
            int r1 = r8.size()
            long r2 = (long) r0
            long r4 = (long) r1
            long r2 = r2 + r4
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto Le3
            int[] r0 = p109ej.s.f57407h
            boolean r0 = r7 instanceof p109ej.s
            if (r0 == 0) goto L1c
            r0 = r7
            ej.s r0 = (p109ej.s) r0
            goto L1d
        L1c:
            r0 = 0
        L1d:
            int r1 = r8.size()
            if (r1 != 0) goto L24
            return r7
        L24:
            int r1 = r7.size()
            if (r1 != 0) goto L2b
            return r8
        L2b:
            int r1 = r7.size()
            int r2 = r8.size()
            int r2 = r2 + r1
            r1 = 0
            r3 = 128(0x80, float:1.8E-43)
            if (r2 >= r3) goto L51
            int r0 = r7.size()
            int r2 = r8.size()
            int r3 = r0 + r2
            byte[] r3 = new byte[r3]
            r7.f(r1, r1, r0, r3)
            r8.f(r1, r0, r2, r3)
            ej.o r7 = new ej.o
            r7.<init>(r3)
            return r7
        L51:
            if (r0 == 0) goto L7f
            ej.c r4 = r0.f57410d
            int r5 = r4.size()
            int r6 = r8.size()
            int r6 = r6 + r5
            if (r6 >= r3) goto L7f
            int r7 = r4.size()
            int r2 = r8.size()
            int r3 = r7 + r2
            byte[] r3 = new byte[r3]
            r4.f(r1, r1, r7, r3)
            r8.f(r1, r7, r2, r3)
            ej.o r7 = new ej.o
            r7.<init>(r3)
            ej.s r8 = new ej.s
            ej.c r0 = r0.f57409c
            r8.<init>(r0, r7)
            return r8
        L7f:
            if (r0 == 0) goto La2
            ej.c r1 = r0.f57409c
            int r3 = r1.n()
            ej.c r4 = r0.f57410d
            int r5 = r4.n()
            if (r3 <= r5) goto La2
            int r3 = r8.n()
            int r0 = r0.f57412f
            if (r0 <= r3) goto La2
            ej.s r7 = new ej.s
            r7.<init>(r4, r8)
            ej.s r8 = new ej.s
            r8.<init>(r1, r7)
            return r8
        La2:
            int r0 = r7.n()
            int r1 = r8.n()
            int r0 = java.lang.Math.max(r0, r1)
            int r0 = r0 + 1
            int[] r1 = p109ej.s.f57407h
            r0 = r1[r0]
            if (r2 < r0) goto Lbc
            ej.s r0 = new ej.s
            r0.<init>(r7, r8)
            return r0
        Lbc:
            ej.s$a r0 = new ej.s$a
            r0.<init>()
            r0.a(r7)
            r0.a(r8)
            java.util.Stack<ej.c> r7 = r0.f57414a
            java.lang.Object r8 = r7.pop()
            ej.c r8 = (p109ej.c) r8
        Lcf:
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto Le2
            java.lang.Object r0 = r7.pop()
            ej.c r0 = (p109ej.c) r0
            ej.s r1 = new ej.s
            r1.<init>(r0, r8)
            r8 = r1
            goto Lcf
        Le2:
            return r8
        Le3:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r2 = 53
            r8.<init>(r2)
            java.lang.String r2 = "ByteString would be too long: "
            r8.append(r2)
            r8.append(r0)
            java.lang.String r0 = "+"
            r8.append(r0)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    public final void f(int r4, int r5, int r6, byte[] r7) {
            r3 = this;
            r0 = 30
            if (r4 < 0) goto L4f
            if (r5 < 0) goto L43
            if (r6 < 0) goto L35
            int r0 = r4 + r6
            int r1 = r3.size()
            r2 = 34
            if (r0 > r1) goto L29
            int r0 = r5 + r6
            int r1 = r7.length
            if (r0 > r1) goto L1d
            if (r6 <= 0) goto L1c
            r3.g(r4, r5, r6, r7)
        L1c:
            return
        L1d:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "Target end offset < 0: "
            java.lang.String r4 = J3.C1358q.b(r2, r0, r4)
            r3.<init>(r4)
            throw r3
        L29:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "Source end offset < 0: "
            java.lang.String r4 = J3.C1358q.b(r2, r0, r4)
            r3.<init>(r4)
            throw r3
        L35:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            r4 = 23
            java.lang.String r5 = "Length < 0: "
            java.lang.String r4 = J3.C1358q.b(r4, r6, r5)
            r3.<init>(r4)
            throw r3
        L43:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r4 = "Target offset < 0: "
            java.lang.String r4 = J3.C1358q.b(r0, r5, r4)
            r3.<init>(r4)
            throw r3
        L4f:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "Source offset < 0: "
            java.lang.String r4 = J3.C1358q.b(r0, r4, r5)
            r3.<init>(r4)
            throw r3
    }

    public abstract void g(int r1, int r2, int r3, byte[] r4);

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ java.util.Iterator<java.lang.Byte> iterator() {
            r0 = this;
            ej.c$a r0 = r0.s()
            return r0
    }

    public abstract int n();

    public abstract boolean q();

    public abstract boolean r();

    public abstract ej.c.a s();

    public abstract int size();

    public final java.lang.String toString() {
            r1 = this;
            int r0 = java.lang.System.identityHashCode(r1)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            java.lang.String r0 = "<ByteString@%s size=%d>"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            return r1
    }

    public abstract int y(int r1, int r2, int r3);
}
