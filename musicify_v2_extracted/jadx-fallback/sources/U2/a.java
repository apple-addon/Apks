package U2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final byte[] f21836A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final byte[] f21837B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final byte[] f21838C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final java.lang.String[] f21839D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f21840E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final byte[] f21841F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final U2.a.d f21842G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final U2.a.d[][] f21843H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final U2.a.d[] f21844I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.Integer, U2.a.d>[] f21845J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, U2.a.d>[] f21846K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final java.util.HashSet<java.lang.String> f21847L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.Integer, java.lang.Integer> f21848M = null;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final java.nio.charset.Charset f21849N = null;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final byte[] f21850O = null;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final byte[] f21851P = null;
    public static final boolean l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.util.List<java.lang.Integer> f21852m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final java.util.List<java.lang.Integer> f21853n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f21854o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f21855p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte[] f21856q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f21857r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f21858s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f21859t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte[] f21860u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f21861v = null;
    public static final byte[] w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f21862x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f21863y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f21864z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.FileDescriptor f21865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.res.AssetManager.AssetInputStream f21866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, U2.a.c>[] f21868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashSet f21869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.nio.ByteOrder f21870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21875k;

    /* JADX INFO: renamed from: U2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0228a extends android.media.MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f21876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U2.a.f f21877b;

        public C0228a(U2.a.f r1) {
                r0 = this;
                r0.f21877b = r1
                r0.<init>()
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws java.io.IOException {
                r0 = this;
                return
        }

        @Override // android.media.MediaDataSource
        public final long getSize() throws java.io.IOException {
                r2 = this;
                r0 = -1
                return r0
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long r8, byte[] r10, int r11, int r12) throws java.io.IOException {
                r7 = this;
                if (r12 != 0) goto L4
                r7 = 0
                return r7
            L4:
                r0 = 0
                int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                r3 = -1
                if (r2 >= 0) goto Lc
                return r3
            Lc:
                long r4 = r7.f21876a     // Catch: java.io.IOException -> L45
                int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                U2.a$f r6 = r7.f21877b
                if (r2 == 0) goto L2a
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 < 0) goto L25
                java.io.DataInputStream r0 = r6.f21878a     // Catch: java.io.IOException -> L45
                int r0 = r0.available()     // Catch: java.io.IOException -> L45
                long r0 = (long) r0     // Catch: java.io.IOException -> L45
                long r4 = r4 + r0
                int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r0 < 0) goto L25
                return r3
            L25:
                r6.b(r8)     // Catch: java.io.IOException -> L45
                r7.f21876a = r8     // Catch: java.io.IOException -> L45
            L2a:
                java.io.DataInputStream r8 = r6.f21878a     // Catch: java.io.IOException -> L45
                int r8 = r8.available()     // Catch: java.io.IOException -> L45
                if (r12 <= r8) goto L38
                java.io.DataInputStream r8 = r6.f21878a     // Catch: java.io.IOException -> L45
                int r12 = r8.available()     // Catch: java.io.IOException -> L45
            L38:
                int r8 = r6.read(r10, r11, r12)     // Catch: java.io.IOException -> L45
                if (r8 < 0) goto L45
                long r9 = r7.f21876a     // Catch: java.io.IOException -> L45
                long r11 = (long) r8     // Catch: java.io.IOException -> L45
                long r9 = r9 + r11
                r7.f21876a = r9     // Catch: java.io.IOException -> L45
                return r8
            L45:
                r8 = -1
                r7.f21876a = r8
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends java.io.InputStream implements java.io.DataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.DataInputStream f21878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.nio.ByteOrder f21880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f21881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21882e;

        public b(int r3, java.io.InputStream r4) throws java.io.IOException {
                r2 = this;
                java.nio.ByteOrder r3 = java.nio.ByteOrder.BIG_ENDIAN
                r2.<init>()
                java.io.DataInputStream r0 = new java.io.DataInputStream
                r0.<init>(r4)
                r2.f21878a = r0
                r1 = 0
                r0.mark(r1)
                r2.f21879b = r1
                r2.f21880c = r3
                boolean r3 = r4 instanceof U2.a.b
                if (r3 == 0) goto L1d
                U2.a$b r4 = (U2.a.b) r4
                int r3 = r4.f21882e
                goto L1e
            L1d:
                r3 = -1
            L1e:
                r2.f21882e = r3
                return
        }

        public b(java.io.InputStream r2) throws java.io.IOException {
                r1 = this;
                java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
                r0 = 0
                r1.<init>(r0, r2)
                return
        }

        public b(byte[] r3) throws java.io.IOException {
                r2 = this;
                java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
                r0.<init>(r3)
                java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
                r1 = 0
                r2.<init>(r1, r0)
                int r3 = r3.length
                r2.f21882e = r3
                return
        }

        public final void a(int r7) throws java.io.IOException {
                r6 = this;
                r0 = 0
                r1 = r0
            L2:
                if (r1 >= r7) goto L38
                java.io.DataInputStream r2 = r6.f21878a
                int r3 = r7 - r1
                long r4 = (long) r3
                long r4 = r2.skip(r4)
                int r4 = (int) r4
                if (r4 > 0) goto L36
                byte[] r4 = r6.f21881d
                r5 = 8192(0x2000, float:1.148E-41)
                if (r4 != 0) goto L1a
                byte[] r4 = new byte[r5]
                r6.f21881d = r4
            L1a:
                int r3 = java.lang.Math.min(r5, r3)
                byte[] r4 = r6.f21881d
                int r4 = r2.read(r4, r0, r3)
                r2 = -1
                if (r4 == r2) goto L28
                goto L36
            L28:
                java.io.EOFException r6 = new java.io.EOFException
                java.lang.String r0 = "Reached EOF while skipping "
                java.lang.String r1 = " bytes."
                java.lang.String r7 = J3.C1358q.d(r7, r0, r1)
                r6.<init>(r7)
                throw r6
            L36:
                int r1 = r1 + r4
                goto L2
            L38:
                int r7 = r6.f21879b
                int r7 = r7 + r1
                r6.f21879b = r7
                return
        }

        @Override // java.io.InputStream
        public final int available() throws java.io.IOException {
                r0 = this;
                java.io.DataInputStream r0 = r0.f21878a
                int r0 = r0.available()
                return r0
        }

        @Override // java.io.InputStream
        public final void mark(int r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Mark is currently unsupported"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.io.InputStream
        public final int read() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f21879b
                int r0 = r0 + 1
                r1.f21879b = r0
                java.io.DataInputStream r1 = r1.f21878a
                int r1 = r1.read()
                return r1
        }

        @Override // java.io.InputStream
        public final int read(byte[] r2, int r3, int r4) throws java.io.IOException {
                r1 = this;
                java.io.DataInputStream r0 = r1.f21878a
                int r2 = r0.read(r2, r3, r4)
                int r3 = r1.f21879b
                int r3 = r3 + r2
                r1.f21879b = r3
                return r2
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f21879b
                int r0 = r0 + 1
                r1.f21879b = r0
                java.io.DataInputStream r1 = r1.f21878a
                boolean r1 = r1.readBoolean()
                return r1
        }

        @Override // java.io.DataInput
        public final byte readByte() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f21879b
                int r0 = r0 + 1
                r1.f21879b = r0
                java.io.DataInputStream r1 = r1.f21878a
                int r1 = r1.read()
                if (r1 < 0) goto L10
                byte r1 = (byte) r1
                return r1
            L10:
                java.io.EOFException r1 = new java.io.EOFException
                r1.<init>()
                throw r1
        }

        @Override // java.io.DataInput
        public final char readChar() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f21879b
                int r0 = r0 + 2
                r1.f21879b = r0
                java.io.DataInputStream r1 = r1.f21878a
                char r1 = r1.readChar()
                return r1
        }

        @Override // java.io.DataInput
        public final double readDouble() throws java.io.IOException {
                r2 = this;
                long r0 = r2.readLong()
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // java.io.DataInput
        public final float readFloat() throws java.io.IOException {
                r0 = this;
                int r0 = r0.readInt()
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.f21879b
                int r1 = r3.length
                int r0 = r0 + r1
                r2.f21879b = r0
                java.io.DataInputStream r2 = r2.f21878a
                r2.readFully(r3)
                return
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] r2, int r3, int r4) throws java.io.IOException {
                r1 = this;
                int r0 = r1.f21879b
                int r0 = r0 + r4
                r1.f21879b = r0
                java.io.DataInputStream r1 = r1.f21878a
                r1.readFully(r2, r3, r4)
                return
        }

        @Override // java.io.DataInput
        public final int readInt() throws java.io.IOException {
                r6 = this;
                int r0 = r6.f21879b
                int r0 = r0 + 4
                r6.f21879b = r0
                java.io.DataInputStream r0 = r6.f21878a
                int r1 = r0.read()
                int r2 = r0.read()
                int r3 = r0.read()
                int r0 = r0.read()
                r4 = r1 | r2
                r4 = r4 | r3
                r4 = r4 | r0
                if (r4 < 0) goto L52
                java.nio.ByteOrder r4 = r6.f21880c
                java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
                if (r4 != r5) goto L2e
                int r6 = r0 << 24
                int r0 = r3 << 16
                int r6 = r6 + r0
                int r0 = r2 << 8
                int r6 = r6 + r0
                int r6 = r6 + r1
                return r6
            L2e:
                java.nio.ByteOrder r5 = java.nio.ByteOrder.BIG_ENDIAN
                if (r4 != r5) goto L3c
                int r6 = r1 << 24
                int r1 = r2 << 16
                int r6 = r6 + r1
                int r1 = r3 << 8
                int r6 = r6 + r1
                int r6 = r6 + r0
                return r6
            L3c:
                java.io.IOException r0 = new java.io.IOException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Invalid byte order: "
                r1.<init>(r2)
                java.nio.ByteOrder r6 = r6.f21880c
                r1.append(r6)
                java.lang.String r6 = r1.toString()
                r0.<init>(r6)
                throw r0
            L52:
                java.io.EOFException r6 = new java.io.EOFException
                r6.<init>()
                throw r6
        }

        @Override // java.io.DataInput
        public final java.lang.String readLine() throws java.io.IOException {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // java.io.DataInput
        public final long readLong() throws java.io.IOException {
                r18 = this;
                r0 = r18
                int r1 = r0.f21879b
                r2 = 8
                int r1 = r1 + r2
                r0.f21879b = r1
                java.io.DataInputStream r1 = r0.f21878a
                int r3 = r1.read()
                int r4 = r1.read()
                int r5 = r1.read()
                int r6 = r1.read()
                int r7 = r1.read()
                int r8 = r1.read()
                int r9 = r1.read()
                int r1 = r1.read()
                r10 = r3 | r4
                r10 = r10 | r5
                r10 = r10 | r6
                r10 = r10 | r7
                r10 = r10 | r8
                r10 = r10 | r9
                r10 = r10 | r1
                if (r10 < 0) goto L94
                java.nio.ByteOrder r10 = r0.f21880c
                java.nio.ByteOrder r11 = java.nio.ByteOrder.LITTLE_ENDIAN
                r12 = 16
                r13 = 24
                r14 = 32
                r15 = 40
                r16 = 48
                r17 = 56
                if (r10 != r11) goto L60
                long r0 = (long) r1
                long r0 = r0 << r17
                long r9 = (long) r9
                long r9 = r9 << r16
                long r0 = r0 + r9
                long r8 = (long) r8
                long r8 = r8 << r15
                long r0 = r0 + r8
                long r7 = (long) r7
                long r7 = r7 << r14
                long r0 = r0 + r7
                long r6 = (long) r6
                long r6 = r6 << r13
                long r0 = r0 + r6
                long r5 = (long) r5
                long r5 = r5 << r12
                long r0 = r0 + r5
                long r4 = (long) r4
                long r4 = r4 << r2
                long r0 = r0 + r4
                long r2 = (long) r3
                long r0 = r0 + r2
                return r0
            L60:
                java.nio.ByteOrder r11 = java.nio.ByteOrder.BIG_ENDIAN
                if (r10 != r11) goto L7e
                long r10 = (long) r3
                long r10 = r10 << r17
                long r3 = (long) r4
                long r3 = r3 << r16
                long r10 = r10 + r3
                long r3 = (long) r5
                long r3 = r3 << r15
                long r10 = r10 + r3
                long r3 = (long) r6
                long r3 = r3 << r14
                long r10 = r10 + r3
                long r3 = (long) r7
                long r3 = r3 << r13
                long r10 = r10 + r3
                long r3 = (long) r8
                long r3 = r3 << r12
                long r10 = r10 + r3
                long r3 = (long) r9
                long r2 = r3 << r2
                long r10 = r10 + r2
                long r0 = (long) r1
                long r10 = r10 + r0
                return r10
            L7e:
                java.io.IOException r1 = new java.io.IOException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Invalid byte order: "
                r2.<init>(r3)
                java.nio.ByteOrder r0 = r0.f21880c
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                r1.<init>(r0)
                throw r1
            L94:
                java.io.EOFException r0 = new java.io.EOFException
                r0.<init>()
                throw r0
        }

        @Override // java.io.DataInput
        public final short readShort() throws java.io.IOException {
                r4 = this;
                int r0 = r4.f21879b
                int r0 = r0 + 2
                r4.f21879b = r0
                java.io.DataInputStream r0 = r4.f21878a
                int r1 = r0.read()
                int r0 = r0.read()
                r2 = r1 | r0
                if (r2 < 0) goto L3d
                java.nio.ByteOrder r2 = r4.f21880c
                java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
                if (r2 != r3) goto L1f
                int r4 = r0 << 8
                int r4 = r4 + r1
            L1d:
                short r4 = (short) r4
                return r4
            L1f:
                java.nio.ByteOrder r3 = java.nio.ByteOrder.BIG_ENDIAN
                if (r2 != r3) goto L27
                int r4 = r1 << 8
                int r4 = r4 + r0
                goto L1d
            L27:
                java.io.IOException r0 = new java.io.IOException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Invalid byte order: "
                r1.<init>(r2)
                java.nio.ByteOrder r4 = r4.f21880c
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                r0.<init>(r4)
                throw r0
            L3d:
                java.io.EOFException r4 = new java.io.EOFException
                r4.<init>()
                throw r4
        }

        @Override // java.io.DataInput
        public final java.lang.String readUTF() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f21879b
                int r0 = r0 + 2
                r1.f21879b = r0
                java.io.DataInputStream r1 = r1.f21878a
                java.lang.String r1 = r1.readUTF()
                return r1
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() throws java.io.IOException {
                r1 = this;
                int r0 = r1.f21879b
                int r0 = r0 + 1
                r1.f21879b = r0
                java.io.DataInputStream r1 = r1.f21878a
                int r1 = r1.readUnsignedByte()
                return r1
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws java.io.IOException {
                r4 = this;
                int r0 = r4.f21879b
                int r0 = r0 + 2
                r4.f21879b = r0
                java.io.DataInputStream r0 = r4.f21878a
                int r1 = r0.read()
                int r0 = r0.read()
                r2 = r1 | r0
                if (r2 < 0) goto L3c
                java.nio.ByteOrder r2 = r4.f21880c
                java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
                if (r2 != r3) goto L1e
                int r4 = r0 << 8
                int r4 = r4 + r1
                return r4
            L1e:
                java.nio.ByteOrder r3 = java.nio.ByteOrder.BIG_ENDIAN
                if (r2 != r3) goto L26
                int r4 = r1 << 8
                int r4 = r4 + r0
                return r4
            L26:
                java.io.IOException r0 = new java.io.IOException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Invalid byte order: "
                r1.<init>(r2)
                java.nio.ByteOrder r4 = r4.f21880c
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                r0.<init>(r4)
                throw r0
            L3c:
                java.io.EOFException r4 = new java.io.EOFException
                r4.<init>()
                throw r4
        }

        @Override // java.io.InputStream
        public final void reset() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Reset is currently unsupported"
                r1.<init>(r0)
                throw r1
        }

        @Override // java.io.DataInput
        public final int skipBytes(int r1) throws java.io.IOException {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "skipBytes is currently unsupported"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f21885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f21886d;

        public c(long r1, byte[] r3, int r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.f21883a = r4
                r0.f21884b = r5
                r0.f21885c = r1
                r0.f21886d = r3
                return
        }

        public c(byte[] r7, int r8, int r9) {
                r6 = this;
                r1 = -1
                r0 = r6
                r3 = r7
                r4 = r8
                r5 = r9
                r0.<init>(r1, r3, r4, r5)
                return
        }

        public static U2.a.c a(long r3, java.nio.ByteOrder r5) {
                r0 = 1
                long[] r1 = new long[r0]
                r2 = 0
                r1[r2] = r3
                int[] r3 = U2.a.f21840E
                r4 = 4
                r3 = r3[r4]
                byte[] r3 = new byte[r3]
                java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)
                r3.order(r5)
                r1 = r1[r2]
                int r5 = (int) r1
                r3.putInt(r5)
                U2.a$c r5 = new U2.a$c
                byte[] r3 = r3.array()
                r5.<init>(r3, r4, r0)
                return r5
        }

        public static U2.a.c b(U2.a.e r4, java.nio.ByteOrder r5) {
                U2.a$e[] r4 = new U2.a.e[]{r4}
                int[] r0 = U2.a.f21840E
                r1 = 5
                r0 = r0[r1]
                byte[] r0 = new byte[r0]
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
                r0.order(r5)
                r5 = 0
                r4 = r4[r5]
                long r2 = r4.f21891a
                int r5 = (int) r2
                r0.putInt(r5)
                long r4 = r4.f21892b
                int r4 = (int) r4
                r0.putInt(r4)
                U2.a$c r4 = new U2.a$c
                byte[] r5 = r0.array()
                r0 = 1
                r4.<init>(r5, r1, r0)
                return r4
        }

        public static U2.a.c c(int r2, java.nio.ByteOrder r3) {
                int[] r2 = new int[]{r2}
                int[] r0 = U2.a.f21840E
                r1 = 3
                r0 = r0[r1]
                byte[] r0 = new byte[r0]
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
                r0.order(r3)
                r3 = 0
                r2 = r2[r3]
                short r2 = (short) r2
                r0.putShort(r2)
                U2.a$c r2 = new U2.a$c
                byte[] r3 = r0.array()
                r0 = 1
                r2.<init>(r3, r1, r0)
                return r2
        }

        public final double d(java.nio.ByteOrder r4) {
                r3 = this;
                java.io.Serializable r3 = r3.g(r4)
                if (r3 == 0) goto L6e
                boolean r4 = r3 instanceof java.lang.String
                if (r4 == 0) goto L11
                java.lang.String r3 = (java.lang.String) r3
                double r3 = java.lang.Double.parseDouble(r3)
                return r3
            L11:
                boolean r4 = r3 instanceof long[]
                java.lang.String r0 = "There are more than one component"
                r1 = 0
                r2 = 1
                if (r4 == 0) goto L28
                long[] r3 = (long[]) r3
                int r4 = r3.length
                if (r4 != r2) goto L22
                r3 = r3[r1]
                double r3 = (double) r3
                return r3
            L22:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                r3.<init>(r0)
                throw r3
            L28:
                boolean r4 = r3 instanceof int[]
                if (r4 == 0) goto L3b
                int[] r3 = (int[]) r3
                int r4 = r3.length
                if (r4 != r2) goto L35
                r3 = r3[r1]
                double r3 = (double) r3
                return r3
            L35:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                r3.<init>(r0)
                throw r3
            L3b:
                boolean r4 = r3 instanceof double[]
                if (r4 == 0) goto L4d
                double[] r3 = (double[]) r3
                int r4 = r3.length
                if (r4 != r2) goto L47
                r3 = r3[r1]
                return r3
            L47:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                r3.<init>(r0)
                throw r3
            L4d:
                boolean r4 = r3 instanceof U2.a.e[]
                if (r4 == 0) goto L66
                U2.a$e[] r3 = (U2.a.e[]) r3
                int r4 = r3.length
                if (r4 != r2) goto L60
                r3 = r3[r1]
                long r0 = r3.f21891a
                double r0 = (double) r0
                long r3 = r3.f21892b
                double r3 = (double) r3
                double r0 = r0 / r3
                return r0
            L60:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                r3.<init>(r0)
                throw r3
            L66:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                java.lang.String r4 = "Couldn't find a double value"
                r3.<init>(r4)
                throw r3
            L6e:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                java.lang.String r4 = "NULL can't be converted to a double value"
                r3.<init>(r4)
                throw r3
        }

        public final int e(java.nio.ByteOrder r4) {
                r3 = this;
                java.io.Serializable r3 = r3.g(r4)
                if (r3 == 0) goto L42
                boolean r4 = r3 instanceof java.lang.String
                if (r4 == 0) goto L11
                java.lang.String r3 = (java.lang.String) r3
                int r3 = java.lang.Integer.parseInt(r3)
                return r3
            L11:
                boolean r4 = r3 instanceof long[]
                java.lang.String r0 = "There are more than one component"
                r1 = 0
                r2 = 1
                if (r4 == 0) goto L28
                long[] r3 = (long[]) r3
                int r4 = r3.length
                if (r4 != r2) goto L22
                r3 = r3[r1]
                int r3 = (int) r3
                return r3
            L22:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                r3.<init>(r0)
                throw r3
            L28:
                boolean r4 = r3 instanceof int[]
                if (r4 == 0) goto L3a
                int[] r3 = (int[]) r3
                int r4 = r3.length
                if (r4 != r2) goto L34
                r3 = r3[r1]
                return r3
            L34:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                r3.<init>(r0)
                throw r3
            L3a:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                java.lang.String r4 = "Couldn't find a integer value"
                r3.<init>(r4)
                throw r3
            L42:
                java.lang.NumberFormatException r3 = new java.lang.NumberFormatException
                java.lang.String r4 = "NULL can't be converted to a integer value"
                r3.<init>(r4)
                throw r3
        }

        public final java.lang.String f(java.nio.ByteOrder r6) {
                r5 = this;
                java.io.Serializable r5 = r5.g(r6)
                if (r5 != 0) goto L8
                goto L95
            L8:
                boolean r6 = r5 instanceof java.lang.String
                if (r6 == 0) goto Lf
                java.lang.String r5 = (java.lang.String) r5
                return r5
            Lf:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                boolean r0 = r5 instanceof long[]
                java.lang.String r1 = ","
                r2 = 0
                if (r0 == 0) goto L33
                long[] r5 = (long[]) r5
            L1d:
                int r0 = r5.length
                if (r2 >= r0) goto L2e
                r3 = r5[r2]
                r6.append(r3)
                int r2 = r2 + 1
                int r0 = r5.length
                if (r2 == r0) goto L1d
                r6.append(r1)
                goto L1d
            L2e:
                java.lang.String r5 = r6.toString()
                return r5
            L33:
                boolean r0 = r5 instanceof int[]
                if (r0 == 0) goto L4f
                int[] r5 = (int[]) r5
            L39:
                int r0 = r5.length
                if (r2 >= r0) goto L4a
                r0 = r5[r2]
                r6.append(r0)
                int r2 = r2 + 1
                int r0 = r5.length
                if (r2 == r0) goto L39
                r6.append(r1)
                goto L39
            L4a:
                java.lang.String r5 = r6.toString()
                return r5
            L4f:
                boolean r0 = r5 instanceof double[]
                if (r0 == 0) goto L6b
                double[] r5 = (double[]) r5
            L55:
                int r0 = r5.length
                if (r2 >= r0) goto L66
                r3 = r5[r2]
                r6.append(r3)
                int r2 = r2 + 1
                int r0 = r5.length
                if (r2 == r0) goto L55
                r6.append(r1)
                goto L55
            L66:
                java.lang.String r5 = r6.toString()
                return r5
            L6b:
                boolean r0 = r5 instanceof U2.a.e[]
                if (r0 == 0) goto L95
                U2.a$e[] r5 = (U2.a.e[]) r5
            L71:
                int r0 = r5.length
                if (r2 >= r0) goto L90
                r0 = r5[r2]
                long r3 = r0.f21891a
                r6.append(r3)
                r0 = 47
                r6.append(r0)
                r0 = r5[r2]
                long r3 = r0.f21892b
                r6.append(r3)
                int r2 = r2 + 1
                int r0 = r5.length
                if (r2 == r0) goto L71
                r6.append(r1)
                goto L71
            L90:
                java.lang.String r5 = r6.toString()
                return r5
            L95:
                r5 = 0
                return r5
        }

        public final java.io.Serializable g(java.nio.ByteOrder r12) {
                r11 = this;
                r0 = 0
                r1 = 1
                byte[] r2 = r11.f21886d
                r3 = 0
                U2.a$b r4 = new U2.a$b     // Catch: java.lang.Throwable -> L118 java.io.IOException -> L11a
                r4.<init>(r2)     // Catch: java.lang.Throwable -> L118 java.io.IOException -> L11a
                r4.f21880c = r12     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r12 = r11.f21883a     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
                int r11 = r11.f21884b
                switch(r12) {
                    case 1: goto Lf4;
                    case 2: goto Lbb;
                    case 3: goto Lab;
                    case 4: goto L99;
                    case 5: goto L7c;
                    case 6: goto Lf4;
                    case 7: goto Lbb;
                    case 8: goto L6c;
                    case 9: goto L5c;
                    case 10: goto L41;
                    case 11: goto L30;
                    case 12: goto L1c;
                    default: goto L18;
                }
            L18:
                r4.close()     // Catch: java.io.IOException -> L127
                return r3
            L1c:
                double[] r12 = new double[r11]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            L1e:
                if (r0 >= r11) goto L2c
                double r5 = r4.readDouble()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12[r0] = r5     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r0 = r0 + r1
                goto L1e
            L28:
                r11 = move-exception
                r3 = r4
                goto L11c
            L2c:
                r4.close()     // Catch: java.io.IOException -> L2f
            L2f:
                return r12
            L30:
                double[] r12 = new double[r11]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            L32:
                if (r0 >= r11) goto L3d
                float r2 = r4.readFloat()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                double r5 = (double) r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12[r0] = r5     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r0 = r0 + r1
                goto L32
            L3d:
                r4.close()     // Catch: java.io.IOException -> L40
            L40:
                return r12
            L41:
                U2.a$e[] r12 = new U2.a.e[r11]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            L43:
                if (r0 >= r11) goto L58
                int r2 = r4.readInt()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                long r5 = (long) r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r2 = r4.readInt()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                long r7 = (long) r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                U2.a$e r2 = new U2.a$e     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r2.<init>(r5, r7)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12[r0] = r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r0 = r0 + r1
                goto L43
            L58:
                r4.close()     // Catch: java.io.IOException -> L5b
            L5b:
                return r12
            L5c:
                int[] r12 = new int[r11]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            L5e:
                if (r0 >= r11) goto L68
                int r2 = r4.readInt()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12[r0] = r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r0 = r0 + r1
                goto L5e
            L68:
                r4.close()     // Catch: java.io.IOException -> L6b
            L6b:
                return r12
            L6c:
                int[] r12 = new int[r11]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            L6e:
                if (r0 >= r11) goto L78
                short r2 = r4.readShort()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12[r0] = r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r0 = r0 + r1
                goto L6e
            L78:
                r4.close()     // Catch: java.io.IOException -> L7b
            L7b:
                return r12
            L7c:
                U2.a$e[] r12 = new U2.a.e[r11]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            L7e:
                if (r0 >= r11) goto L95
                int r2 = r4.readInt()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                long r7 = (long) r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                long r7 = r7 & r5
                int r2 = r4.readInt()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                long r9 = (long) r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                long r9 = r9 & r5
                U2.a$e r2 = new U2.a$e     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r2.<init>(r7, r9)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12[r0] = r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r0 = r0 + r1
                goto L7e
            L95:
                r4.close()     // Catch: java.io.IOException -> L98
            L98:
                return r12
            L99:
                long[] r12 = new long[r11]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            L9b:
                if (r0 >= r11) goto La7
                int r2 = r4.readInt()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                long r7 = (long) r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                long r7 = r7 & r5
                r12[r0] = r7     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r0 = r0 + r1
                goto L9b
            La7:
                r4.close()     // Catch: java.io.IOException -> Laa
            Laa:
                return r12
            Lab:
                int[] r12 = new int[r11]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            Lad:
                if (r0 >= r11) goto Lb7
                int r2 = r4.readUnsignedShort()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12[r0] = r2     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r0 = r0 + r1
                goto Lad
            Lb7:
                r4.close()     // Catch: java.io.IOException -> Lba
            Lba:
                return r12
            Lbb:
                byte[] r12 = U2.a.f21841F     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r12 = r12.length     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                if (r11 < r12) goto Ld0
                r12 = r0
            Lc1:
                byte[] r5 = U2.a.f21841F     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r6 = r5.length     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                if (r12 >= r6) goto Lcf
                r6 = r2[r12]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r5 = r5[r12]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                if (r6 == r5) goto Lcd
                goto Ld0
            Lcd:
                int r12 = r12 + r1
                goto Lc1
            Lcf:
                int r0 = r5.length     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            Ld0:
                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12.<init>()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            Ld5:
                if (r0 >= r11) goto Lec
                r5 = r2[r0]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                if (r5 != 0) goto Ldc
                goto Lec
            Ldc:
                r6 = 32
                if (r5 < r6) goto Le5
                char r5 = (char) r5     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12.append(r5)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                goto Lea
            Le5:
                r5 = 63
                r12.append(r5)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
            Lea:
                int r0 = r0 + r1
                goto Ld5
            Lec:
                java.lang.String r11 = r12.toString()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r4.close()     // Catch: java.io.IOException -> Lf3
            Lf3:
                return r11
            Lf4:
                int r11 = r2.length     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                if (r11 != r1) goto L10d
                r11 = r2[r0]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                if (r11 < 0) goto L10d
                if (r11 > r1) goto L10d
                java.lang.String r12 = new java.lang.String     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                int r11 = r11 + 48
                char r11 = (char) r11     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                char[] r1 = new char[r1]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r1[r0] = r11     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r12.<init>(r1)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r4.close()     // Catch: java.io.IOException -> L10c
            L10c:
                return r12
            L10d:
                java.lang.String r11 = new java.lang.String     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                java.nio.charset.Charset r12 = U2.a.f21849N     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r11.<init>(r2, r12)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L122
                r4.close()     // Catch: java.io.IOException -> L117
            L117:
                return r11
            L118:
                r11 = move-exception
                goto L11c
            L11a:
                r4 = r3
                goto L122
            L11c:
                if (r3 == 0) goto L121
                r3.close()     // Catch: java.io.IOException -> L121
            L121:
                throw r11
            L122:
                if (r4 == 0) goto L127
                r4.close()     // Catch: java.io.IOException -> L127
            L127:
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "("
                r0.<init>(r1)
                java.lang.String[] r1 = U2.a.f21839D
                int r2 = r3.f21883a
                r1 = r1[r2]
                r0.append(r1)
                java.lang.String r1 = ", data length:"
                r0.append(r1)
                byte[] r3 = r3.f21886d
                int r3 = r3.length
                java.lang.String r1 = ")"
                java.lang.String r3 = G8.m.b(r3, r1, r0)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f21888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21890d;

        public d(int r1, int r2, java.lang.String r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f21888b = r3
                r0.f21887a = r1
                r0.f21889c = r2
                r0.f21890d = r4
                return
        }

        public d(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f21888b = r1
                r0.f21887a = r2
                r0.f21889c = r3
                r1 = -1
                r0.f21890d = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21892b;

        public e(long r4, long r6) {
                r3 = this;
                r3.<init>()
                r0 = 0
                int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r2 != 0) goto L10
                r3.f21891a = r0
                r4 = 1
                r3.f21892b = r4
                return
            L10:
                r3.f21891a = r4
                r3.f21892b = r6
                return
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                long r1 = r3.f21891a
                r0.append(r1)
                java.lang.String r1 = "/"
                r0.append(r1)
                long r1 = r3.f21892b
                r0.append(r1)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends U2.a.b {
        public f(java.io.InputStream r1) throws java.io.IOException {
                r0 = this;
                r0.<init>(r1)
                boolean r1 = r1.markSupported()
                if (r1 == 0) goto L12
                java.io.DataInputStream r0 = r0.f21878a
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0.mark(r1)
                return
            L12:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset"
                r0.<init>(r1)
                throw r0
        }

        public f(byte[] r1) throws java.io.IOException {
                r0 = this;
                r0.<init>(r1)
                java.io.DataInputStream r0 = r0.f21878a
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0.mark(r1)
                return
        }

        public final void b(long r4) throws java.io.IOException {
                r3 = this;
                int r0 = r3.f21879b
                long r1 = (long) r0
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 <= 0) goto L10
                r0 = 0
                r3.f21879b = r0
                java.io.DataInputStream r0 = r3.f21878a
                r0.reset()
                goto L12
            L10:
                long r0 = (long) r0
                long r4 = r4 - r0
            L12:
                int r4 = (int) r4
                r3.a(r4)
                return
        }
    }

    static {
            r0 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "ExifInterface"
            boolean r2 = android.util.Log.isLoggable(r2, r0)
            U2.a.l = r2
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = 6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r6 = 8
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Integer[] r5 = new java.lang.Integer[]{r3, r5, r1, r7}
            java.util.List r5 = java.util.Arrays.asList(r5)
            U2.a.f21852m = r5
            r5 = 2
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r9 = 7
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r11 = 4
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            r13 = 5
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            java.lang.Integer[] r12 = new java.lang.Integer[]{r8, r10, r12, r14}
            java.util.List r12 = java.util.Arrays.asList(r12)
            U2.a.f21853n = r12
            int[] r12 = new int[]{r6, r6, r6}
            U2.a.f21854o = r12
            int[] r12 = new int[]{r6}
            U2.a.f21855p = r12
            byte[] r12 = new byte[r0]
            r12 = {x0b84: FILL_ARRAY_DATA , data: [-1, -40, -1} // fill-array
            U2.a.f21856q = r12
            byte[] r12 = new byte[r11]
            r12 = {x0b8a: FILL_ARRAY_DATA , data: [102, 116, 121, 112} // fill-array
            U2.a.f21857r = r12
            byte[] r12 = new byte[r11]
            r12 = {x0b90: FILL_ARRAY_DATA , data: [109, 105, 102, 49} // fill-array
            U2.a.f21858s = r12
            byte[] r12 = new byte[r11]
            r12 = {x0b96: FILL_ARRAY_DATA , data: [104, 101, 105, 99} // fill-array
            U2.a.f21859t = r12
            byte[] r15 = new byte[r4]
            r15 = {x0b9c: FILL_ARRAY_DATA , data: [79, 76, 89, 77, 80, 0} // fill-array
            U2.a.f21860u = r15
            r15 = 10
            byte[] r12 = new byte[r15]
            r12 = {x0ba4: FILL_ARRAY_DATA , data: [79, 76, 89, 77, 80, 85, 83, 0, 73, 73} // fill-array
            U2.a.f21861v = r12
            byte[] r12 = new byte[r6]
            r12 = {x0bae: FILL_ARRAY_DATA , data: [-119, 80, 78, 71, 13, 10, 26, 10} // fill-array
            U2.a.w = r12
            byte[] r12 = new byte[r11]
            r12 = {x0bb6: FILL_ARRAY_DATA , data: [101, 88, 73, 102} // fill-array
            U2.a.f21862x = r12
            byte[] r12 = new byte[r11]
            r12 = {x0bbc: FILL_ARRAY_DATA , data: [73, 72, 68, 82} // fill-array
            U2.a.f21863y = r12
            byte[] r12 = new byte[r11]
            r12 = {x0bc2: FILL_ARRAY_DATA , data: [73, 69, 78, 68} // fill-array
            U2.a.f21864z = r12
            byte[] r12 = new byte[r11]
            r12 = {x0bc8: FILL_ARRAY_DATA , data: [82, 73, 70, 70} // fill-array
            U2.a.f21836A = r12
            byte[] r12 = new byte[r11]
            r12 = {x0bce: FILL_ARRAY_DATA , data: [87, 69, 66, 80} // fill-array
            U2.a.f21837B = r12
            byte[] r12 = new byte[r11]
            r12 = {x0bd4: FILL_ARRAY_DATA , data: [69, 88, 73, 70} // fill-array
            U2.a.f21838C = r12
            java.lang.String r12 = "VP8X"
            java.nio.charset.Charset r15 = java.nio.charset.Charset.defaultCharset()
            r12.getBytes(r15)
            java.lang.String r12 = "VP8L"
            java.nio.charset.Charset r15 = java.nio.charset.Charset.defaultCharset()
            r12.getBytes(r15)
            java.lang.String r12 = "VP8 "
            java.nio.charset.Charset r15 = java.nio.charset.Charset.defaultCharset()
            r12.getBytes(r15)
            java.lang.String r12 = "ANIM"
            java.nio.charset.Charset r15 = java.nio.charset.Charset.defaultCharset()
            r12.getBytes(r15)
            java.lang.String r12 = "ANMF"
            java.nio.charset.Charset r15 = java.nio.charset.Charset.defaultCharset()
            r12.getBytes(r15)
            java.lang.String r27 = "SRATIONAL"
            java.lang.String r28 = "SINGLE"
            java.lang.String r17 = ""
            java.lang.String r18 = "BYTE"
            java.lang.String r19 = "STRING"
            java.lang.String r20 = "USHORT"
            java.lang.String r21 = "ULONG"
            java.lang.String r22 = "URATIONAL"
            java.lang.String r23 = "SBYTE"
            java.lang.String r24 = "UNDEFINED"
            java.lang.String r25 = "SSHORT"
            java.lang.String r26 = "SLONG"
            java.lang.String r29 = "DOUBLE"
            java.lang.String r30 = "IFD"
            java.lang.String[] r12 = new java.lang.String[]{r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30}
            U2.a.f21839D = r12
            r12 = 14
            int[] r15 = new int[r12]
            r15 = {x0bda: FILL_ARRAY_DATA , data: [0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1} // fill-array
            U2.a.f21840E = r15
            byte[] r15 = new byte[r6]
            r15 = {x0bfa: FILL_ARRAY_DATA , data: [65, 83, 67, 73, 73, 0, 0, 0} // fill-array
            U2.a.f21841F = r15
            U2.a$d r15 = new U2.a$d
            java.lang.String r12 = "NewSubfileType"
            r6 = 254(0xfe, float:3.56E-43)
            r15.<init>(r12, r6, r11)
            U2.a$d r6 = new U2.a$d
            java.lang.String r2 = "SubfileType"
            r9 = 255(0xff, float:3.57E-43)
            r6.<init>(r2, r9, r11)
            U2.a$d r9 = new U2.a$d
            java.lang.String r4 = "ImageWidth"
            r13 = 256(0x100, float:3.59E-43)
            r9.<init>(r13, r0, r4, r11)
            U2.a$d r4 = new U2.a$d
            java.lang.String r13 = "ImageLength"
            r5 = 257(0x101, float:3.6E-43)
            r4.<init>(r5, r0, r13, r11)
            U2.a$d r13 = new U2.a$d
            java.lang.String r5 = "BitsPerSample"
            r11 = 258(0x102, float:3.62E-43)
            r13.<init>(r5, r11, r0)
            U2.a$d r11 = new U2.a$d
            r20 = r4
            java.lang.String r4 = "Compression"
            r18 = r6
            r6 = 259(0x103, float:3.63E-43)
            r11.<init>(r4, r6, r0)
            U2.a$d r6 = new U2.a$d
            r19 = r9
            java.lang.String r9 = "PhotometricInterpretation"
            r22 = r11
            r11 = 262(0x106, float:3.67E-43)
            r6.<init>(r9, r11, r0)
            U2.a$d r11 = new U2.a$d
            java.lang.String r0 = "ImageDescription"
            r23 = r6
            r6 = 270(0x10e, float:3.78E-43)
            r21 = r13
            r13 = 2
            r11.<init>(r0, r6, r13)
            U2.a$d r6 = new U2.a$d
            r24 = r11
            java.lang.String r11 = "Make"
            r17 = r15
            r15 = 271(0x10f, float:3.8E-43)
            r6.<init>(r11, r15, r13)
            U2.a$d r15 = new U2.a$d
            r25 = r6
            java.lang.String r6 = "Model"
            r64 = r7
            r7 = 272(0x110, float:3.81E-43)
            r15.<init>(r6, r7, r13)
            U2.a$d r7 = new U2.a$d
            java.lang.String r13 = "StripOffsets"
            r26 = r15
            r15 = 273(0x111, float:3.83E-43)
            r66 = r1
            r65 = r10
            r1 = 4
            r10 = 3
            r7.<init>(r15, r10, r13, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "Orientation"
            r27 = r7
            r7 = 274(0x112, float:3.84E-43)
            r1.<init>(r15, r7, r10)
            U2.a$d r7 = new U2.a$d
            java.lang.String r15 = "SamplesPerPixel"
            r28 = r1
            r1 = 277(0x115, float:3.88E-43)
            r7.<init>(r15, r1, r10)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "RowsPerStrip"
            r29 = r7
            r7 = 278(0x116, float:3.9E-43)
            r67 = r8
            r8 = 4
            r1.<init>(r7, r10, r15, r8)
            U2.a$d r7 = new U2.a$d
            java.lang.String r15 = "StripByteCounts"
            r30 = r1
            r1 = 279(0x117, float:3.91E-43)
            r7.<init>(r1, r10, r15, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r8 = "XResolution"
            r10 = 282(0x11a, float:3.95E-43)
            r15 = 5
            r1.<init>(r8, r10, r15)
            U2.a$d r8 = new U2.a$d
            java.lang.String r10 = "YResolution"
            r32 = r1
            r1 = 283(0x11b, float:3.97E-43)
            r8.<init>(r10, r1, r15)
            U2.a$d r1 = new U2.a$d
            java.lang.String r10 = "PlanarConfiguration"
            r15 = 284(0x11c, float:3.98E-43)
            r31 = r7
            r7 = 3
            r1.<init>(r10, r15, r7)
            U2.a$d r10 = new U2.a$d
            java.lang.String r15 = "ResolutionUnit"
            r34 = r1
            r1 = 296(0x128, float:4.15E-43)
            r10.<init>(r15, r1, r7)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "TransferFunction"
            r33 = r8
            r8 = 301(0x12d, float:4.22E-43)
            r1.<init>(r15, r8, r7)
            U2.a$d r7 = new U2.a$d
            java.lang.String r8 = "Software"
            r15 = 305(0x131, float:4.27E-43)
            r36 = r1
            r1 = 2
            r7.<init>(r8, r15, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "DateTime"
            r37 = r7
            r7 = 306(0x132, float:4.29E-43)
            r8.<init>(r15, r7, r1)
            U2.a$d r7 = new U2.a$d
            java.lang.String r15 = "Artist"
            r38 = r8
            r8 = 315(0x13b, float:4.41E-43)
            r7.<init>(r15, r8, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r8 = "WhitePoint"
            r15 = 318(0x13e, float:4.46E-43)
            r39 = r7
            r7 = 5
            r1.<init>(r8, r15, r7)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "PrimaryChromaticities"
            r40 = r1
            r1 = 319(0x13f, float:4.47E-43)
            r8.<init>(r15, r1, r7)
            U2.a$d r1 = new U2.a$d
            java.lang.String r7 = "SubIFDPointer"
            r15 = 330(0x14a, float:4.62E-43)
            r41 = r8
            r8 = 4
            r1.<init>(r7, r15, r8)
            U2.a$d r15 = new U2.a$d
            r42 = r1
            java.lang.String r1 = "JPEGInterchangeFormat"
            r35 = r10
            r10 = 513(0x201, float:7.19E-43)
            r15.<init>(r1, r10, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r10 = "JPEGInterchangeFormatLength"
            r43 = r15
            r15 = 514(0x202, float:7.2E-43)
            r1.<init>(r10, r15, r8)
            U2.a$d r8 = new U2.a$d
            java.lang.String r10 = "YCbCrCoefficients"
            r15 = 529(0x211, float:7.41E-43)
            r44 = r1
            r1 = 5
            r8.<init>(r10, r15, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r10 = "YCbCrSubSampling"
            r15 = 530(0x212, float:7.43E-43)
            r45 = r8
            r8 = 3
            r1.<init>(r10, r15, r8)
            U2.a$d r10 = new U2.a$d
            java.lang.String r15 = "YCbCrPositioning"
            r46 = r1
            r1 = 531(0x213, float:7.44E-43)
            r10.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r8 = "ReferenceBlackWhite"
            r15 = 532(0x214, float:7.45E-43)
            r47 = r10
            r10 = 5
            r1.<init>(r8, r15, r10)
            U2.a$d r8 = new U2.a$d
            java.lang.String r10 = "Copyright"
            r15 = 33432(0x8298, float:4.6848E-41)
            r48 = r1
            r1 = 2
            r8.<init>(r10, r15, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r10 = "ExifIFDPointer"
            r15 = 34665(0x8769, float:4.8576E-41)
            r49 = r8
            r8 = 4
            r1.<init>(r10, r15, r8)
            U2.a$d r15 = new U2.a$d
            r50 = r1
            java.lang.String r1 = "GPSInfoIFDPointer"
            r68 = r3
            r3 = 34853(0x8825, float:4.884E-41)
            r15.<init>(r1, r3, r8)
            U2.a$d r3 = new U2.a$d
            r51 = r15
            java.lang.String r15 = "SensorTopBorder"
            r3.<init>(r15, r8, r8)
            U2.a$d r15 = new U2.a$d
            r52 = r3
            java.lang.String r3 = "SensorLeftBorder"
            r69 = r14
            r14 = 5
            r15.<init>(r3, r14, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "SensorBottomBorder"
            r53 = r15
            r15 = 6
            r3.<init>(r14, r15, r8)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "SensorRightBorder"
            r54 = r3
            r3 = 7
            r14.<init>(r15, r3, r8)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "ISO"
            r3 = 23
            r55 = r14
            r14 = 3
            r8.<init>(r15, r3, r14)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "JpgFromRaw"
            r15 = 46
            r56 = r8
            r8 = 7
            r3.<init>(r14, r15, r8)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "Xmp"
            r15 = 700(0x2bc, float:9.81E-43)
            r57 = r3
            r3 = 1
            r8.<init>(r14, r15, r3)
            r58 = r8
            U2.a$d[] r70 = new U2.a.d[]{r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58}
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "ExposureTime"
            r14 = 33434(0x829a, float:4.6851E-41)
            r15 = 5
            r3.<init>(r8, r14, r15)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "FNumber"
            r71 = r3
            r3 = 33437(0x829d, float:4.6855E-41)
            r8.<init>(r14, r3, r15)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "ExposureProgram"
            r15 = 34850(0x8822, float:4.8835E-41)
            r72 = r8
            r8 = 3
            r3.<init>(r14, r15, r8)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "SpectralSensitivity"
            r8 = 34852(0x8824, float:4.8838E-41)
            r73 = r3
            r3 = 2
            r14.<init>(r15, r8, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "PhotographicSensitivity"
            r15 = 34855(0x8827, float:4.8842E-41)
            r74 = r14
            r14 = 3
            r3.<init>(r8, r15, r14)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "OECF"
            r14 = 34856(0x8828, float:4.8844E-41)
            r75 = r3
            r3 = 7
            r8.<init>(r15, r14, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "SensitivityType"
            r15 = 34864(0x8830, float:4.8855E-41)
            r76 = r8
            r8 = 3
            r3.<init>(r14, r15, r8)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "StandardOutputSensitivity"
            r15 = 34865(0x8831, float:4.8856E-41)
            r77 = r3
            r3 = 4
            r8.<init>(r14, r15, r3)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "RecommendedExposureIndex"
            r78 = r8
            r8 = 34866(0x8832, float:4.8858E-41)
            r14.<init>(r15, r8, r3)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "ISOSpeed"
            r79 = r14
            r14 = 34867(0x8833, float:4.8859E-41)
            r8.<init>(r15, r14, r3)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "ISOSpeedLatitudeyyy"
            r80 = r8
            r8 = 34868(0x8834, float:4.886E-41)
            r14.<init>(r15, r8, r3)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "ISOSpeedLatitudezzz"
            r81 = r14
            r14 = 34869(0x8835, float:4.8862E-41)
            r8.<init>(r15, r14, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "ExifVersion"
            r15 = 36864(0x9000, float:5.1657E-41)
            r82 = r8
            r8 = 2
            r3.<init>(r14, r15, r8)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "DateTimeOriginal"
            r83 = r3
            r3 = 36867(0x9003, float:5.1662E-41)
            r14.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "DateTimeDigitized"
            r84 = r14
            r14 = 36868(0x9004, float:5.1663E-41)
            r3.<init>(r15, r14, r8)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "OffsetTime"
            r85 = r3
            r3 = 36880(0x9010, float:5.168E-41)
            r14.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "OffsetTimeOriginal"
            r86 = r14
            r14 = 36881(0x9011, float:5.1681E-41)
            r3.<init>(r15, r14, r8)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "OffsetTimeDigitized"
            r87 = r3
            r3 = 36882(0x9012, float:5.1683E-41)
            r14.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "ComponentsConfiguration"
            r15 = 37121(0x9101, float:5.2018E-41)
            r88 = r14
            r14 = 7
            r3.<init>(r8, r15, r14)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "CompressedBitsPerPixel"
            r15 = 37122(0x9102, float:5.2019E-41)
            r89 = r3
            r3 = 5
            r8.<init>(r14, r15, r3)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "ShutterSpeedValue"
            r3 = 37377(0x9201, float:5.2376E-41)
            r90 = r8
            r8 = 10
            r14.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "ApertureValue"
            r8 = 37378(0x9202, float:5.2378E-41)
            r91 = r14
            r14 = 5
            r3.<init>(r15, r8, r14)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "BrightnessValue"
            r15 = 37379(0x9203, float:5.2379E-41)
            r92 = r3
            r3 = 10
            r8.<init>(r14, r15, r3)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "ExposureBiasValue"
            r93 = r8
            r8 = 37380(0x9204, float:5.238E-41)
            r14.<init>(r15, r8, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "MaxApertureValue"
            r15 = 37381(0x9205, float:5.2382E-41)
            r94 = r14
            r14 = 5
            r3.<init>(r8, r15, r14)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "SubjectDistance"
            r95 = r3
            r3 = 37382(0x9206, float:5.2383E-41)
            r8.<init>(r15, r3, r14)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "MeteringMode"
            r15 = 37383(0x9207, float:5.2385E-41)
            r96 = r8
            r8 = 3
            r3.<init>(r14, r15, r8)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "LightSource"
            r97 = r3
            r3 = 37384(0x9208, float:5.2386E-41)
            r14.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "Flash"
            r98 = r14
            r14 = 37385(0x9209, float:5.2388E-41)
            r3.<init>(r15, r14, r8)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "FocalLength"
            r8 = 37386(0x920a, float:5.2389E-41)
            r99 = r3
            r3 = 5
            r14.<init>(r15, r8, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "SubjectArea"
            r15 = 37396(0x9214, float:5.2403E-41)
            r100 = r14
            r14 = 3
            r3.<init>(r8, r15, r14)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "MakerNote"
            r15 = 37500(0x927c, float:5.2549E-41)
            r101 = r3
            r3 = 7
            r8.<init>(r14, r15, r3)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "UserComment"
            r102 = r8
            r8 = 37510(0x9286, float:5.2563E-41)
            r14.<init>(r15, r8, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "SubSecTime"
            r15 = 37520(0x9290, float:5.2577E-41)
            r103 = r14
            r14 = 2
            r3.<init>(r8, r15, r14)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "SubSecTimeOriginal"
            r104 = r3
            r3 = 37521(0x9291, float:5.2578E-41)
            r8.<init>(r15, r3, r14)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "SubSecTimeDigitized"
            r105 = r8
            r8 = 37522(0x9292, float:5.258E-41)
            r3.<init>(r15, r8, r14)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "FlashpixVersion"
            r15 = 40960(0xa000, float:5.7397E-41)
            r106 = r3
            r3 = 7
            r8.<init>(r14, r15, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "ColorSpace"
            r15 = 40961(0xa001, float:5.7399E-41)
            r107 = r8
            r8 = 3
            r3.<init>(r14, r15, r8)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "PixelXDimension"
            r108 = r3
            r3 = 40962(0xa002, float:5.74E-41)
            r17 = r1
            r1 = 4
            r14.<init>(r3, r8, r15, r1)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "PixelYDimension"
            r109 = r14
            r14 = 40963(0xa003, float:5.7401E-41)
            r3.<init>(r14, r8, r15, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "RelatedSoundFile"
            r15 = 40964(0xa004, float:5.7403E-41)
            r1 = 2
            r8.<init>(r14, r15, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r14 = "InteroperabilityIFDPointer"
            r15 = 40965(0xa005, float:5.7404E-41)
            r110 = r3
            r3 = 4
            r1.<init>(r14, r15, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "FlashEnergy"
            r15 = 41483(0xa20b, float:5.813E-41)
            r112 = r1
            r1 = 5
            r3.<init>(r14, r15, r1)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "SpatialFrequencyResponse"
            r1 = 41484(0xa20c, float:5.8131E-41)
            r113 = r3
            r3 = 7
            r14.<init>(r15, r1, r3)
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "FocalPlaneXResolution"
            r15 = 41486(0xa20e, float:5.8134E-41)
            r111 = r8
            r8 = 5
            r1.<init>(r3, r15, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "FocalPlaneYResolution"
            r115 = r1
            r1 = 41487(0xa20f, float:5.8136E-41)
            r3.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r8 = "FocalPlaneResolutionUnit"
            r15 = 41488(0xa210, float:5.8137E-41)
            r116 = r3
            r3 = 3
            r1.<init>(r8, r15, r3)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "SubjectLocation"
            r117 = r1
            r1 = 41492(0xa214, float:5.8143E-41)
            r8.<init>(r15, r1, r3)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "ExposureIndex"
            r3 = 41493(0xa215, float:5.8144E-41)
            r118 = r8
            r8 = 5
            r1.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "SensingMethod"
            r15 = 41495(0xa217, float:5.8147E-41)
            r119 = r1
            r1 = 3
            r3.<init>(r8, r15, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r8 = "FileSource"
            r15 = 41728(0xa300, float:5.8473E-41)
            r120 = r3
            r3 = 7
            r1.<init>(r8, r15, r3)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "SceneType"
            r121 = r1
            r1 = 41729(0xa301, float:5.8475E-41)
            r8.<init>(r15, r1, r3)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "CFAPattern"
            r122 = r8
            r8 = 41730(0xa302, float:5.8476E-41)
            r1.<init>(r15, r8, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "CustomRendered"
            r15 = 41985(0xa401, float:5.8834E-41)
            r123 = r1
            r1 = 3
            r3.<init>(r8, r15, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "ExposureMode"
            r124 = r3
            r3 = 41986(0xa402, float:5.8835E-41)
            r8.<init>(r15, r3, r1)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "WhiteBalance"
            r125 = r8
            r8 = 41987(0xa403, float:5.8836E-41)
            r3.<init>(r15, r8, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "DigitalZoomRatio"
            r1 = 41988(0xa404, float:5.8838E-41)
            r126 = r3
            r3 = 5
            r8.<init>(r15, r1, r3)
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "FocalLengthIn35mmFilm"
            r15 = 41989(0xa405, float:5.8839E-41)
            r127 = r8
            r8 = 3
            r1.<init>(r3, r15, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "SceneCaptureType"
            r128 = r1
            r1 = 41990(0xa406, float:5.884E-41)
            r3.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "GainControl"
            r129 = r3
            r3 = 41991(0xa407, float:5.8842E-41)
            r1.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "Contrast"
            r130 = r1
            r1 = 41992(0xa408, float:5.8843E-41)
            r3.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "Saturation"
            r131 = r3
            r3 = 41993(0xa409, float:5.8845E-41)
            r1.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "Sharpness"
            r132 = r1
            r1 = 41994(0xa40a, float:5.8846E-41)
            r3.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "DeviceSettingDescription"
            r8 = 41995(0xa40b, float:5.8848E-41)
            r133 = r3
            r3 = 7
            r1.<init>(r15, r8, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "SubjectDistanceRange"
            r15 = 41996(0xa40c, float:5.8849E-41)
            r134 = r1
            r1 = 3
            r3.<init>(r8, r15, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r8 = "ImageUniqueID"
            r15 = 42016(0xa420, float:5.8877E-41)
            r135 = r3
            r3 = 2
            r1.<init>(r8, r15, r3)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "CameraOwnerName"
            r136 = r1
            r1 = 42032(0xa430, float:5.89E-41)
            r8.<init>(r15, r1, r3)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "BodySerialNumber"
            r137 = r8
            r8 = 42033(0xa431, float:5.8901E-41)
            r1.<init>(r15, r8, r3)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "LensSpecification"
            r3 = 42034(0xa432, float:5.8902E-41)
            r138 = r1
            r1 = 5
            r8.<init>(r15, r3, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "LensMake"
            r15 = 42035(0xa433, float:5.8904E-41)
            r139 = r8
            r8 = 2
            r1.<init>(r3, r15, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "LensModel"
            r140 = r1
            r1 = 42036(0xa434, float:5.8905E-41)
            r3.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r8 = "Gamma"
            r15 = 42240(0xa500, float:5.9191E-41)
            r141 = r3
            r3 = 5
            r1.<init>(r8, r15, r3)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "DNGVersion"
            r15 = 50706(0xc612, float:7.1054E-41)
            r142 = r1
            r1 = 1
            r3.<init>(r8, r15, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "DefaultCropSize"
            r1 = 50720(0xc620, float:7.1074E-41)
            r143 = r3
            r114 = r14
            r3 = 3
            r14 = 4
            r8.<init>(r1, r3, r15, r14)
            r144 = r8
            U2.a$d[] r71 = new U2.a.d[]{r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144}
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "GPSVersionID"
            r8 = 1
            r14 = 0
            r1.<init>(r3, r14, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "GPSLatitudeRef"
            r15 = 2
            r3.<init>(r14, r8, r15)
            U2.a$d r8 = new U2.a$d
            java.lang.String r14 = "GPSLatitude"
            r18 = r1
            r19 = r3
            r1 = 5
            r3 = 10
            r8.<init>(r15, r1, r14, r3)
            U2.a$d r14 = new U2.a$d
            java.lang.String r1 = "GPSLongitudeRef"
            r3 = 3
            r14.<init>(r1, r3, r15)
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "GPSLongitude"
            r20 = r8
            r21 = r14
            r8 = 5
            r14 = 10
            r15 = 4
            r1.<init>(r15, r8, r3, r14)
            U2.a$d r3 = new U2.a$d
            java.lang.String r14 = "GPSAltitudeRef"
            r15 = 1
            r3.<init>(r14, r8, r15)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "GPSAltitude"
            r22 = r1
            r1 = 6
            r14.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "GPSTimeStamp"
            r23 = r3
            r3 = 7
            r1.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "GPSSatellites"
            r25 = r1
            r1 = 2
            r15 = 8
            r3.<init>(r8, r15, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "GPSStatus"
            r26 = r3
            r3 = 9
            r8.<init>(r15, r3, r1)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "GPSMeasureMode"
            r27 = r8
            r8 = 10
            r3.<init>(r15, r8, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "GPSDOP"
            r1 = 11
            r28 = r3
            r3 = 5
            r8.<init>(r15, r1, r3)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "GPSSpeedRef"
            r3 = 12
            r29 = r8
            r8 = 2
            r1.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "GPSSpeed"
            r30 = r1
            r1 = 13
            r8 = 5
            r3.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "GPSTrackRef"
            r31 = r3
            r3 = 14
            r8 = 2
            r1.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "GPSTrack"
            r8 = 15
            r32 = r1
            r1 = 5
            r3.<init>(r15, r8, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "GPSImgDirectionRef"
            r1 = 16
            r33 = r3
            r3 = 2
            r8.<init>(r15, r1, r3)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "GPSImgDirection"
            r3 = 17
            r34 = r8
            r8 = 5
            r1.<init>(r15, r3, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "GPSMapDatum"
            r15 = 18
            r35 = r1
            r1 = 2
            r3.<init>(r8, r15, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "GPSDestLatitudeRef"
            r36 = r3
            r3 = 19
            r8.<init>(r15, r3, r1)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "GPSDestLatitude"
            r1 = 20
            r37 = r8
            r8 = 5
            r3.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "GPSDestLongitudeRef"
            r8 = 21
            r38 = r3
            r3 = 2
            r1.<init>(r15, r8, r3)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "GPSDestLongitude"
            r3 = 22
            r39 = r1
            r1 = 5
            r8.<init>(r15, r3, r1)
            U2.a$d r3 = new U2.a$d
            java.lang.String r15 = "GPSDestBearingRef"
            r1 = 23
            r40 = r8
            r8 = 2
            r3.<init>(r15, r1, r8)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "GPSDestBearing"
            r8 = 24
            r41 = r3
            r3 = 5
            r1.<init>(r15, r8, r3)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "GPSDestDistanceRef"
            r3 = 25
            r42 = r1
            r1 = 2
            r8.<init>(r15, r3, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "GPSDestDistance"
            r43 = r8
            r8 = 26
            r15 = 5
            r1.<init>(r3, r8, r15)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "GPSProcessingMethod"
            r15 = 27
            r44 = r1
            r1 = 7
            r3.<init>(r8, r15, r1)
            U2.a$d r8 = new U2.a$d
            java.lang.String r15 = "GPSAreaInformation"
            r45 = r3
            r3 = 28
            r8.<init>(r15, r3, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "GPSDateStamp"
            r15 = 29
            r46 = r8
            r8 = 2
            r1.<init>(r3, r15, r8)
            U2.a$d r3 = new U2.a$d
            java.lang.String r8 = "GPSDifferential"
            r15 = 30
            r47 = r1
            r1 = 3
            r3.<init>(r8, r15, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r8 = "GPSHPositioningError"
            r15 = 31
            r48 = r3
            r3 = 5
            r1.<init>(r8, r15, r3)
            r49 = r1
            r24 = r14
            U2.a$d[] r72 = new U2.a.d[]{r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49}
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "InteroperabilityIndex"
            r8 = 1
            r14 = 2
            r1.<init>(r3, r8, r14)
            U2.a$d[] r73 = new U2.a.d[]{r1}
            U2.a$d r1 = new U2.a$d
            r3 = 254(0xfe, float:3.56E-43)
            r8 = 4
            r1.<init>(r12, r3, r8)
            U2.a$d r3 = new U2.a$d
            r12 = 255(0xff, float:3.57E-43)
            r3.<init>(r2, r12, r8)
            U2.a$d r2 = new U2.a$d
            java.lang.String r12 = "ThumbnailImageWidth"
            r14 = 3
            r15 = 256(0x100, float:3.59E-43)
            r2.<init>(r15, r14, r12, r8)
            U2.a$d r12 = new U2.a$d
            java.lang.String r15 = "ThumbnailImageLength"
            r18 = r1
            r1 = 257(0x101, float:3.6E-43)
            r12.<init>(r1, r14, r15, r8)
            U2.a$d r1 = new U2.a$d
            r8 = 258(0x102, float:3.62E-43)
            r1.<init>(r5, r8, r14)
            U2.a$d r5 = new U2.a$d
            r8 = 259(0x103, float:3.63E-43)
            r5.<init>(r4, r8, r14)
            U2.a$d r4 = new U2.a$d
            r8 = 262(0x106, float:3.67E-43)
            r4.<init>(r9, r8, r14)
            U2.a$d r8 = new U2.a$d
            r9 = 270(0x10e, float:3.78E-43)
            r15 = 2
            r8.<init>(r0, r9, r15)
            U2.a$d r0 = new U2.a$d
            r9 = 271(0x10f, float:3.8E-43)
            r0.<init>(r11, r9, r15)
            U2.a$d r9 = new U2.a$d
            r11 = 272(0x110, float:3.81E-43)
            r9.<init>(r6, r11, r15)
            U2.a$d r6 = new U2.a$d
            r11 = 273(0x111, float:3.83E-43)
            r15 = 4
            r6.<init>(r11, r14, r13, r15)
            U2.a$d r11 = new U2.a$d
            java.lang.String r15 = "ThumbnailOrientation"
            r26 = r0
            r0 = 274(0x112, float:3.84E-43)
            r11.<init>(r15, r0, r14)
            U2.a$d r0 = new U2.a$d
            java.lang.String r15 = "SamplesPerPixel"
            r22 = r1
            r1 = 277(0x115, float:3.88E-43)
            r0.<init>(r15, r1, r14)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "RowsPerStrip"
            r30 = r0
            r0 = 278(0x116, float:3.9E-43)
            r20 = r2
            r2 = 4
            r1.<init>(r0, r14, r15, r2)
            U2.a$d r0 = new U2.a$d
            java.lang.String r15 = "StripByteCounts"
            r31 = r1
            r1 = 279(0x117, float:3.91E-43)
            r0.<init>(r1, r14, r15, r2)
            U2.a$d r1 = new U2.a$d
            java.lang.String r2 = "XResolution"
            r14 = 282(0x11a, float:3.95E-43)
            r15 = 5
            r1.<init>(r2, r14, r15)
            U2.a$d r2 = new U2.a$d
            java.lang.String r14 = "YResolution"
            r32 = r0
            r0 = 283(0x11b, float:3.97E-43)
            r2.<init>(r14, r0, r15)
            U2.a$d r0 = new U2.a$d
            java.lang.String r14 = "PlanarConfiguration"
            r15 = 284(0x11c, float:3.98E-43)
            r33 = r1
            r1 = 3
            r0.<init>(r14, r15, r1)
            U2.a$d r14 = new U2.a$d
            java.lang.String r15 = "ResolutionUnit"
            r35 = r0
            r0 = 296(0x128, float:4.15E-43)
            r14.<init>(r15, r0, r1)
            U2.a$d r0 = new U2.a$d
            java.lang.String r15 = "TransferFunction"
            r34 = r2
            r2 = 301(0x12d, float:4.22E-43)
            r0.<init>(r15, r2, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r2 = "Software"
            r15 = 305(0x131, float:4.27E-43)
            r37 = r0
            r0 = 2
            r1.<init>(r2, r15, r0)
            U2.a$d r2 = new U2.a$d
            java.lang.String r15 = "DateTime"
            r38 = r1
            r1 = 306(0x132, float:4.29E-43)
            r2.<init>(r15, r1, r0)
            U2.a$d r1 = new U2.a$d
            java.lang.String r15 = "Artist"
            r39 = r2
            r2 = 315(0x13b, float:4.41E-43)
            r1.<init>(r15, r2, r0)
            U2.a$d r0 = new U2.a$d
            java.lang.String r2 = "WhitePoint"
            r15 = 318(0x13e, float:4.46E-43)
            r40 = r1
            r1 = 5
            r0.<init>(r2, r15, r1)
            U2.a$d r2 = new U2.a$d
            java.lang.String r15 = "PrimaryChromaticities"
            r41 = r0
            r0 = 319(0x13f, float:4.47E-43)
            r2.<init>(r15, r0, r1)
            U2.a$d r0 = new U2.a$d
            r1 = 4
            r15 = 330(0x14a, float:4.62E-43)
            r0.<init>(r7, r15, r1)
            U2.a$d r15 = new U2.a$d
            r43 = r0
            java.lang.String r0 = "JPEGInterchangeFormat"
            r42 = r2
            r2 = 513(0x201, float:7.19E-43)
            r15.<init>(r0, r2, r1)
            U2.a$d r0 = new U2.a$d
            java.lang.String r2 = "JPEGInterchangeFormatLength"
            r19 = r3
            r3 = 514(0x202, float:7.2E-43)
            r0.<init>(r2, r3, r1)
            U2.a$d r1 = new U2.a$d
            java.lang.String r2 = "YCbCrCoefficients"
            r3 = 529(0x211, float:7.41E-43)
            r45 = r0
            r0 = 5
            r1.<init>(r2, r3, r0)
            U2.a$d r0 = new U2.a$d
            java.lang.String r2 = "YCbCrSubSampling"
            r3 = 530(0x212, float:7.43E-43)
            r46 = r1
            r1 = 3
            r0.<init>(r2, r3, r1)
            U2.a$d r2 = new U2.a$d
            java.lang.String r3 = "YCbCrPositioning"
            r47 = r0
            r0 = 531(0x213, float:7.44E-43)
            r2.<init>(r3, r0, r1)
            U2.a$d r0 = new U2.a$d
            java.lang.String r1 = "ReferenceBlackWhite"
            r3 = 532(0x214, float:7.45E-43)
            r48 = r2
            r2 = 5
            r0.<init>(r1, r3, r2)
            U2.a$d r1 = new U2.a$d
            java.lang.String r2 = "Copyright"
            r3 = 33432(0x8298, float:4.6848E-41)
            r49 = r0
            r0 = 2
            r1.<init>(r2, r3, r0)
            U2.a$d r0 = new U2.a$d
            r2 = 34665(0x8769, float:4.8576E-41)
            r3 = 4
            r0.<init>(r10, r2, r3)
            U2.a$d r2 = new U2.a$d
            r51 = r0
            r50 = r1
            r0 = r17
            r1 = 34853(0x8825, float:4.884E-41)
            r2.<init>(r0, r1, r3)
            U2.a$d r1 = new U2.a$d
            java.lang.String r3 = "DNGVersion"
            r52 = r2
            r2 = 50706(0xc612, float:7.1054E-41)
            r24 = r4
            r4 = 1
            r1.<init>(r3, r2, r4)
            U2.a$d r2 = new U2.a$d
            java.lang.String r3 = "DefaultCropSize"
            r4 = 50720(0xc620, float:7.1074E-41)
            r53 = r1
            r23 = r5
            r1 = 3
            r5 = 4
            r2.<init>(r4, r1, r3, r5)
            r54 = r2
            r28 = r6
            r25 = r8
            r27 = r9
            r29 = r11
            r21 = r12
            r36 = r14
            r44 = r15
            U2.a$d[] r74 = new U2.a.d[]{r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54}
            U2.a$d r2 = new U2.a$d
            r11 = 273(0x111, float:3.83E-43)
            r2.<init>(r13, r11, r1)
            U2.a.f21842G = r2
            U2.a$d r1 = new U2.a$d
            java.lang.String r2 = "ThumbnailImage"
            r3 = 7
            r15 = 256(0x100, float:3.59E-43)
            r1.<init>(r2, r15, r3)
            U2.a$d r2 = new U2.a$d
            java.lang.String r3 = "CameraSettingsIFDPointer"
            r4 = 8224(0x2020, float:1.1524E-41)
            r2.<init>(r3, r4, r5)
            U2.a$d r3 = new U2.a$d
            java.lang.String r4 = "ImageProcessingIFDPointer"
            r6 = 8256(0x2040, float:1.1569E-41)
            r3.<init>(r4, r6, r5)
            U2.a$d[] r76 = new U2.a.d[]{r1, r2, r3}
            U2.a$d r1 = new U2.a$d
            java.lang.String r2 = "PreviewImageStart"
            r3 = 257(0x101, float:3.6E-43)
            r1.<init>(r2, r3, r5)
            U2.a$d r2 = new U2.a$d
            java.lang.String r3 = "PreviewImageLength"
            r8 = 258(0x102, float:3.62E-43)
            r2.<init>(r3, r8, r5)
            U2.a$d[] r77 = new U2.a.d[]{r1, r2}
            U2.a$d r1 = new U2.a$d
            java.lang.String r2 = "AspectFrame"
            r3 = 4371(0x1113, float:6.125E-42)
            r8 = 3
            r1.<init>(r2, r3, r8)
            U2.a$d[] r78 = new U2.a.d[]{r1}
            U2.a$d r1 = new U2.a$d
            java.lang.String r2 = "ColorSpace"
            r3 = 55
            r1.<init>(r2, r3, r8)
            U2.a$d[] r79 = new U2.a.d[]{r1}
            r75 = r70
            U2.a$d[][] r1 = new U2.a.d[][]{r70, r71, r72, r73, r74, r75, r76, r77, r78, r79}
            U2.a.f21843H = r1
            U2.a$d r1 = new U2.a$d
            r8 = 4
            r15 = 330(0x14a, float:4.62E-43)
            r1.<init>(r7, r15, r8)
            U2.a$d r2 = new U2.a$d
            r3 = 34665(0x8769, float:4.8576E-41)
            r2.<init>(r10, r3, r8)
            U2.a$d r3 = new U2.a$d
            r4 = 34853(0x8825, float:4.884E-41)
            r3.<init>(r0, r4, r8)
            U2.a$d r0 = new U2.a$d
            java.lang.String r4 = "InteroperabilityIFDPointer"
            r5 = 40965(0xa005, float:5.7404E-41)
            r0.<init>(r4, r5, r8)
            U2.a$d r4 = new U2.a$d
            java.lang.String r5 = "CameraSettingsIFDPointer"
            r6 = 8224(0x2020, float:1.1524E-41)
            r8 = 1
            r4.<init>(r5, r6, r8)
            U2.a$d r5 = new U2.a$d
            java.lang.String r6 = "ImageProcessingIFDPointer"
            r7 = 8256(0x2040, float:1.1569E-41)
            r5.<init>(r6, r7, r8)
            r20 = r0
            r17 = r1
            r18 = r2
            r19 = r3
            r21 = r4
            r22 = r5
            U2.a$d[] r0 = new U2.a.d[]{r17, r18, r19, r20, r21, r22}
            U2.a.f21844I = r0
            r3 = 10
            java.util.HashMap[] r0 = new java.util.HashMap[r3]
            U2.a.f21845J = r0
            java.util.HashMap[] r0 = new java.util.HashMap[r3]
            U2.a.f21846K = r0
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String r1 = "DigitalZoomRatio"
            java.lang.String r2 = "ExposureTime"
            java.lang.String r3 = "FNumber"
            java.lang.String r4 = "SubjectDistance"
            java.lang.String r5 = "GPSTimeStamp"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2, r4, r5}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            U2.a.f21847L = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            U2.a.f21848M = r0
            java.lang.String r0 = "US-ASCII"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            U2.a.f21849N = r0
            java.lang.String r1 = "Exif\u0000\u0000"
            byte[] r1 = r1.getBytes(r0)
            U2.a.f21850O = r1
            java.lang.String r1 = "http://ns.adobe.com/xap/1.0/\u0000"
            byte[] r0 = r1.getBytes(r0)
            U2.a.f21851P = r0
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r2 = "yyyy:MM:dd HH:mm:ss"
            r0.<init>(r2, r1)
            java.lang.String r2 = "UTC"
            java.util.TimeZone r2 = java.util.TimeZone.getTimeZone(r2)
            r0.setTimeZone(r2)
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r2 = "yyyy-MM-dd HH:mm:ss"
            r0.<init>(r2, r1)
            java.lang.String r1 = "UTC"
            java.util.TimeZone r1 = java.util.TimeZone.getTimeZone(r1)
            r0.setTimeZone(r1)
            r14 = 0
        Lad2:
            U2.a$d[][] r0 = U2.a.f21843H
            int r1 = r0.length
            if (r14 >= r1) goto Lb11
            java.util.HashMap<java.lang.Integer, U2.a$d>[] r1 = U2.a.f21845J
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1[r14] = r2
            java.util.HashMap<java.lang.String, U2.a$d>[] r1 = U2.a.f21846K
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1[r14] = r2
            r0 = r0[r14]
            int r1 = r0.length
            r2 = 0
        Laed:
            if (r2 >= r1) goto Lb0c
            r3 = r0[r2]
            java.util.HashMap<java.lang.Integer, U2.a$d>[] r4 = U2.a.f21845J
            r4 = r4[r14]
            int r5 = r3.f21887a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.put(r5, r3)
            java.util.HashMap<java.lang.String, U2.a$d>[] r4 = U2.a.f21846K
            r4 = r4[r14]
            java.lang.String r5 = r3.f21888b
            r4.put(r5, r3)
            r59 = 1
            int r2 = r2 + 1
            goto Laed
        Lb0c:
            r59 = 1
            int r14 = r14 + 1
            goto Lad2
        Lb11:
            r59 = 1
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r0 = U2.a.f21848M
            U2.a$d[] r1 = U2.a.f21844I
            r16 = 0
            r2 = r1[r16]
            int r2 = r2.f21887a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r69
            r0.put(r2, r3)
            r2 = r1[r59]
            int r2 = r2.f21887a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r68
            r0.put(r2, r3)
            r61 = 2
            r2 = r1[r61]
            int r2 = r2.f21887a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r67
            r0.put(r2, r3)
            r63 = 3
            r2 = r1[r63]
            int r2 = r2.f21887a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r66
            r0.put(r2, r3)
            r62 = 4
            r2 = r1[r62]
            int r2 = r2.f21887a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r65
            r0.put(r2, r3)
            r60 = 5
            r1 = r1[r60]
            int r1 = r1.f21887a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = r64
            r0.put(r1, r2)
            java.lang.String r0 = ".*[1-9].*"
            java.util.regex.Pattern.compile(r0)
            java.lang.String r0 = "^(\\d{2}):(\\d{2}):(\\d{2})$"
            java.util.regex.Pattern.compile(r0)
            java.lang.String r0 = "^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$"
            java.util.regex.Pattern.compile(r0)
            java.lang.String r0 = "^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$"
            java.util.regex.Pattern.compile(r0)
            return
    }

    public a(java.io.InputStream r8) throws java.io.IOException {
            r7 = this;
            r7.<init>()
            U2.a$d[][] r0 = U2.a.f21843H
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r7.f21868d = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r2 = r0.length
            r1.<init>(r2)
            r7.f21869e = r1
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r7.f21870f = r1
            if (r8 == 0) goto Ld9
            boolean r1 = r8 instanceof android.content.res.AssetManager.AssetInputStream
            r2 = 0
            if (r1 == 0) goto L25
            r1 = r8
            android.content.res.AssetManager$AssetInputStream r1 = (android.content.res.AssetManager.AssetInputStream) r1
            r7.f21866b = r1
            r7.f21865a = r2
            goto L44
        L25:
            boolean r1 = r8 instanceof java.io.FileInputStream
            if (r1 == 0) goto L40
            r1 = r8
            java.io.FileInputStream r1 = (java.io.FileInputStream) r1
            java.io.FileDescriptor r3 = r1.getFD()
            int r4 = android.system.OsConstants.SEEK_CUR     // Catch: java.lang.Exception -> L40
            r5 = 0
            U2.b.a.c(r3, r5, r4)     // Catch: java.lang.Exception -> L40
            r7.f21866b = r2
            java.io.FileDescriptor r1 = r1.getFD()
            r7.f21865a = r1
            goto L44
        L40:
            r7.f21866b = r2
            r7.f21865a = r2
        L44:
            boolean r1 = U2.a.l
            r2 = 0
            r3 = r2
        L48:
            int r4 = r0.length     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            if (r3 >= r4) goto L5a
            java.util.HashMap<java.lang.String, U2.a$c>[] r4 = r7.f21868d     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            java.util.HashMap r5 = new java.util.HashMap     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r5.<init>()     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r4[r3] = r5     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            int r3 = r3 + 1
            goto L48
        L57:
            r8 = move-exception
            goto Lc9
        L5a:
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r3 = 5000(0x1388, float:7.006E-42)
            r0.<init>(r8, r3)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            int r8 = r7.g(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r7.f21867c = r8     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r3 = 14
            r4 = 13
            r5 = 9
            r6 = 4
            if (r8 == r6) goto La2
            if (r8 == r5) goto La2
            if (r8 == r4) goto La2
            if (r8 != r3) goto L77
            goto La2
        L77:
            U2.a$f r8 = new U2.a$f     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            int r0 = r7.f21867c     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r2 = 12
            if (r0 != r2) goto L86
            r7.e(r8)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            goto L98
        L86:
            r2 = 7
            if (r0 != r2) goto L8d
            r7.h(r8)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            goto L98
        L8d:
            r2 = 10
            if (r0 != r2) goto L95
            r7.l(r8)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            goto L98
        L95:
            r7.k(r8)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
        L98:
            int r0 = r7.f21872h     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r8.b(r2)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r7.v(r8)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            goto Lc0
        La2:
            U2.a$b r8 = new U2.a$b     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            int r0 = r7.f21867c     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            if (r0 != r6) goto Laf
            r7.f(r8, r2, r2)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            goto Lc0
        Laf:
            if (r0 != r4) goto Lb5
            r7.i(r8)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            goto Lc0
        Lb5:
            if (r0 != r5) goto Lbb
            r7.j(r8)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
            goto Lc0
        Lbb:
            if (r0 != r3) goto Lc0
            r7.m(r8)     // Catch: java.lang.Throwable -> L57 java.lang.Throwable -> Ld2
        Lc0:
            r7.a()
            if (r1 == 0) goto Ld8
        Lc5:
            r7.q()
            goto Ld8
        Lc9:
            r7.a()
            if (r1 == 0) goto Ld1
            r7.q()
        Ld1:
            throw r8
        Ld2:
            r7.a()
            if (r1 == 0) goto Ld8
            goto Lc5
        Ld8:
            return
        Ld9:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "inputStream cannot be null"
            r7.<init>(r8)
            throw r7
    }

    public static java.nio.ByteOrder r(U2.a.b r3) throws java.io.IOException {
            short r3 = r3.readShort()
            r0 = 18761(0x4949, float:2.629E-41)
            if (r3 == r0) goto L27
            r0 = 19789(0x4d4d, float:2.773E-41)
            if (r3 != r0) goto Lf
            java.nio.ByteOrder r3 = java.nio.ByteOrder.BIG_ENDIAN
            return r3
        Lf:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid byte order: "
            r1.<init>(r2)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L27:
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            return r3
    }

    public final void a() {
            r8 = this;
            java.lang.String r0 = "DateTimeOriginal"
            java.lang.String r0 = r8.b(r0)
            java.util.HashMap<java.lang.String, U2.a$c>[] r1 = r8.f21868d
            r2 = 0
            if (r0 == 0) goto L2b
            java.lang.String r3 = "DateTime"
            java.lang.String r4 = r8.b(r3)
            if (r4 != 0) goto L2b
            r4 = r1[r2]
            java.lang.String r5 = "\u0000"
            java.lang.String r0 = r0.concat(r5)
            java.nio.charset.Charset r5 = U2.a.f21849N
            byte[] r0 = r0.getBytes(r5)
            U2.a$c r5 = new U2.a$c
            int r6 = r0.length
            r7 = 2
            r5.<init>(r0, r7, r6)
            r4.put(r3, r5)
        L2b:
            java.lang.String r0 = "ImageWidth"
            java.lang.String r3 = r8.b(r0)
            r4 = 0
            if (r3 != 0) goto L40
            r3 = r1[r2]
            java.nio.ByteOrder r6 = r8.f21870f
            U2.a$c r6 = U2.a.c.a(r4, r6)
            r3.put(r0, r6)
        L40:
            java.lang.String r0 = "ImageLength"
            java.lang.String r3 = r8.b(r0)
            if (r3 != 0) goto L53
            r3 = r1[r2]
            java.nio.ByteOrder r6 = r8.f21870f
            U2.a$c r6 = U2.a.c.a(r4, r6)
            r3.put(r0, r6)
        L53:
            java.lang.String r0 = "Orientation"
            java.lang.String r3 = r8.b(r0)
            if (r3 != 0) goto L66
            r2 = r1[r2]
            java.nio.ByteOrder r3 = r8.f21870f
            U2.a$c r3 = U2.a.c.a(r4, r3)
            r2.put(r0, r3)
        L66:
            java.lang.String r0 = "LightSource"
            java.lang.String r2 = r8.b(r0)
            if (r2 != 0) goto L7a
            r2 = 1
            r1 = r1[r2]
            java.nio.ByteOrder r8 = r8.f21870f
            U2.a$c r8 = U2.a.c.a(r4, r8)
            r1.put(r0, r8)
        L7a:
            return
    }

    public final java.lang.String b(java.lang.String r5) {
            r4 = this;
            U2.a$c r0 = r4.d(r5)
            r1 = 0
            if (r0 == 0) goto L7e
            java.util.HashSet<java.lang.String> r2 = U2.a.f21847L
            boolean r2 = r2.contains(r5)
            if (r2 != 0) goto L16
            java.nio.ByteOrder r4 = r4.f21870f
            java.lang.String r4 = r0.f(r4)
            return r4
        L16:
            java.lang.String r2 = "GPSTimeStamp"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L73
            r5 = 5
            int r2 = r0.f21883a
            if (r2 == r5) goto L28
            r5 = 10
            if (r2 == r5) goto L28
            goto L7e
        L28:
            java.nio.ByteOrder r4 = r4.f21870f
            java.io.Serializable r4 = r0.g(r4)
            U2.a$e[] r4 = (U2.a.e[]) r4
            if (r4 == 0) goto L6f
            int r5 = r4.length
            r0 = 3
            if (r5 == r0) goto L37
            goto L6f
        L37:
            r5 = 0
            r5 = r4[r5]
            long r0 = r5.f21891a
            float r0 = (float) r0
            long r1 = r5.f21892b
            float r5 = (float) r1
            float r0 = r0 / r5
            int r5 = (int) r0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0 = 1
            r0 = r4[r0]
            long r1 = r0.f21891a
            float r1 = (float) r1
            long r2 = r0.f21892b
            float r0 = (float) r2
            float r1 = r1 / r0
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 2
            r4 = r4[r1]
            long r1 = r4.f21891a
            float r1 = (float) r1
            long r2 = r4.f21892b
            float r4 = (float) r2
            float r1 = r1 / r4
            int r4 = (int) r1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r0, r4}
            java.lang.String r5 = "%02d:%02d:%02d"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            return r4
        L6f:
            java.util.Arrays.toString(r4)
            return r1
        L73:
            java.nio.ByteOrder r4 = r4.f21870f     // Catch: java.lang.NumberFormatException -> L7e
            double r4 = r0.d(r4)     // Catch: java.lang.NumberFormatException -> L7e
            java.lang.String r4 = java.lang.Double.toString(r4)     // Catch: java.lang.NumberFormatException -> L7e
            return r4
        L7e:
            return r1
    }

    public final int c() {
            r1 = this;
            java.lang.String r0 = "Orientation"
            U2.a$c r0 = r1.d(r0)
            if (r0 != 0) goto L9
            goto L10
        L9:
            java.nio.ByteOrder r1 = r1.f21870f     // Catch: java.lang.NumberFormatException -> L10
            int r1 = r0.e(r1)     // Catch: java.lang.NumberFormatException -> L10
            return r1
        L10:
            r1 = 1
            return r1
    }

    public final U2.a.c d(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "ISOSpeedRatings"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto La
            java.lang.String r3 = "PhotographicSensitivity"
        La:
            r0 = 0
        Lb:
            U2.a$d[][] r1 = U2.a.f21843H
            int r1 = r1.length
            if (r0 >= r1) goto L20
            java.util.HashMap<java.lang.String, U2.a$c>[] r1 = r2.f21868d
            r1 = r1[r0]
            java.lang.Object r1 = r1.get(r3)
            U2.a$c r1 = (U2.a.c) r1
            if (r1 == 0) goto L1d
            return r1
        L1d:
            int r0 = r0 + 1
            goto Lb
        L20:
            r2 = 0
            return r2
    }

    public final void e(U2.a.f r12) throws java.io.IOException {
            r11 = this;
            java.lang.String r0 = "yes"
            android.media.MediaMetadataRetriever r1 = new android.media.MediaMetadataRetriever
            r1.<init>()
            U2.a$a r2 = new U2.a$a     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r2.<init>(r12)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            U2.b.C0229b.a(r1, r2)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r2 = 33
            java.lang.String r2 = r1.extractMetadata(r2)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r3 = 34
            java.lang.String r3 = r1.extractMetadata(r3)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r4 = 26
            java.lang.String r4 = r1.extractMetadata(r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r5 = 17
            java.lang.String r5 = r1.extractMetadata(r5)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            boolean r4 = r0.equals(r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            if (r4 == 0) goto L43
            r0 = 29
            java.lang.String r0 = r1.extractMetadata(r0)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r4 = 30
            java.lang.String r4 = r1.extractMetadata(r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r5 = 31
            java.lang.String r5 = r1.extractMetadata(r5)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            goto L5f
        L40:
            r11 = move-exception
            goto Lf9
        L43:
            boolean r0 = r0.equals(r5)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            if (r0 == 0) goto L5c
            r0 = 18
            java.lang.String r0 = r1.extractMetadata(r0)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r4 = 19
            java.lang.String r4 = r1.extractMetadata(r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r5 = 24
            java.lang.String r5 = r1.extractMetadata(r5)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            goto L5f
        L5c:
            r0 = 0
            r4 = r0
            r5 = r4
        L5f:
            java.util.HashMap<java.lang.String, U2.a$c>[] r6 = r11.f21868d
            r7 = 0
            if (r0 == 0) goto L75
            r8 = r6[r7]     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            java.lang.String r9 = "ImageWidth"
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            java.nio.ByteOrder r10 = r11.f21870f     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            U2.a$c r0 = U2.a.c.c(r0, r10)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r8.put(r9, r0)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
        L75:
            if (r4 == 0) goto L88
            r0 = r6[r7]     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            java.lang.String r8 = "ImageLength"
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            java.nio.ByteOrder r9 = r11.f21870f     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            U2.a$c r4 = U2.a.c.c(r4, r9)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r0.put(r8, r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
        L88:
            r0 = 6
            if (r5 == 0) goto Lb0
            int r4 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r5 = 90
            if (r4 == r5) goto La2
            r5 = 180(0xb4, float:2.52E-43)
            if (r4 == r5) goto La0
            r5 = 270(0x10e, float:3.78E-43)
            if (r4 == r5) goto L9d
            r4 = 1
            goto La3
        L9d:
            r4 = 8
            goto La3
        La0:
            r4 = 3
            goto La3
        La2:
            r4 = r0
        La3:
            r5 = r6[r7]     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            java.lang.String r6 = "Orientation"
            java.nio.ByteOrder r8 = r11.f21870f     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            U2.a$c r4 = U2.a.c.c(r4, r8)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r5.put(r6, r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
        Lb0:
            if (r2 == 0) goto Led
            if (r3 == 0) goto Led
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            if (r3 <= r0) goto Le5
            long r4 = (long) r2     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r12.b(r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            byte[] r4 = new byte[r0]     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r12.readFully(r4)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            int r2 = r2 + r0
            int r3 = r3 + (-6)
            byte[] r0 = U2.a.f21850O     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            boolean r0 = java.util.Arrays.equals(r4, r0)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            if (r0 == 0) goto Ldd
            byte[] r0 = new byte[r3]     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r12.readFully(r0)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r11.f21872h = r2     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            r11.s(r7, r0)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            goto Led
        Ldd:
            java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            java.lang.String r12 = "Invalid identifier"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            throw r11     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
        Le5:
            java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            java.lang.String r12 = "Invalid exif length"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
            throw r11     // Catch: java.lang.Throwable -> L40 java.lang.RuntimeException -> Lf1
        Led:
            r1.release()
            return
        Lf1:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException     // Catch: java.lang.Throwable -> L40
            java.lang.String r12 = "Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported."
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L40
            throw r11     // Catch: java.lang.Throwable -> L40
        Lf9:
            r1.release()
            throw r11
    }

    public final void f(U2.a.b r23, int r24, int r25) throws java.io.IOException {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r25
            boolean r3 = U2.a.l
            if (r3 == 0) goto Ld
            java.util.Objects.toString(r1)
        Ld:
            java.nio.ByteOrder r4 = java.nio.ByteOrder.BIG_ENDIAN
            r1.f21880c = r4
            byte r4 = r1.readByte()
            java.lang.String r5 = "Invalid marker: "
            r6 = -1
            if (r4 != r6) goto L18b
            byte r7 = r1.readByte()
            r8 = -40
            if (r7 != r8) goto L173
            r4 = 2
            r5 = r4
        L24:
            byte r7 = r1.readByte()
            if (r7 != r6) goto L159
            byte r7 = r1.readByte()
            if (r3 == 0) goto L35
            r8 = r7 & 255(0xff, float:3.57E-43)
            java.lang.Integer.toHexString(r8)
        L35:
            r8 = -39
            if (r7 == r8) goto L154
            r8 = -38
            if (r7 != r8) goto L3f
            goto L154
        L3f:
            int r8 = r1.readUnsignedShort()
            int r9 = r8 + (-2)
            r10 = 4
            int r5 = r5 + r10
            if (r3 == 0) goto L4e
            r11 = r7 & 255(0xff, float:3.57E-43)
            java.lang.Integer.toHexString(r11)
        L4e:
            java.lang.String r11 = "Invalid length"
            if (r9 < 0) goto L14e
            java.util.HashMap<java.lang.String, U2.a$c>[] r12 = r0.f21868d
            r13 = 0
            r14 = -31
            if (r7 == r14) goto Lcc
            r14 = -2
            r15 = 1
            if (r7 == r14) goto La0
            switch(r7) {
                case -64: goto L6b;
                case -63: goto L6b;
                case -62: goto L6b;
                case -61: goto L6b;
                default: goto L60;
            }
        L60:
            switch(r7) {
                case -59: goto L6b;
                case -58: goto L6b;
                case -57: goto L6b;
                default: goto L63;
            }
        L63:
            switch(r7) {
                case -55: goto L6b;
                case -54: goto L6b;
                case -53: goto L6b;
                default: goto L66;
            }
        L66:
            switch(r7) {
                case -51: goto L6b;
                case -50: goto L6b;
                case -49: goto L6b;
                default: goto L69;
            }
        L69:
            goto L13f
        L6b:
            r1.a(r15)
            r7 = r12[r2]
            if (r2 == r10) goto L75
            java.lang.String r9 = "ImageLength"
            goto L77
        L75:
            java.lang.String r9 = "ThumbnailImageLength"
        L77:
            int r13 = r1.readUnsignedShort()
            long r13 = (long) r13
            java.nio.ByteOrder r15 = r0.f21870f
            U2.a$c r13 = U2.a.c.a(r13, r15)
            r7.put(r9, r13)
            r7 = r12[r2]
            if (r2 == r10) goto L8c
            java.lang.String r9 = "ImageWidth"
            goto L8e
        L8c:
            java.lang.String r9 = "ThumbnailImageWidth"
        L8e:
            int r10 = r1.readUnsignedShort()
            long r12 = (long) r10
            java.nio.ByteOrder r10 = r0.f21870f
            U2.a$c r10 = U2.a.c.a(r12, r10)
            r7.put(r9, r10)
            int r9 = r8 + (-7)
            goto L13f
        La0:
            byte[] r7 = new byte[r9]
            r1.readFully(r7)
            java.lang.String r8 = "UserComment"
            java.lang.String r9 = r0.b(r8)
            if (r9 != 0) goto Lc9
            r9 = r12[r15]
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r12 = U2.a.f21849N
            r10.<init>(r7, r12)
            java.lang.String r7 = "\u0000"
            java.lang.String r7 = r10.concat(r7)
            byte[] r7 = r7.getBytes(r12)
            U2.a$c r10 = new U2.a$c
            int r12 = r7.length
            r10.<init>(r7, r4, r12)
            r9.put(r8, r10)
        Lc9:
            r9 = r13
            goto L13f
        Lcc:
            byte[] r7 = new byte[r9]
            r1.readFully(r7)
            int r8 = r5 + r9
            byte[] r10 = U2.a.f21850O
            if (r10 != 0) goto Ld8
            goto Le6
        Ld8:
            int r14 = r10.length
            if (r9 >= r14) goto Ldc
            goto Le6
        Ldc:
            r14 = r13
        Ldd:
            int r15 = r10.length
            if (r14 >= r15) goto L127
            r15 = r7[r14]
            r4 = r10[r14]
            if (r15 == r4) goto L123
        Le6:
            byte[] r4 = U2.a.f21851P
            if (r4 != 0) goto Leb
            goto L13d
        Leb:
            int r10 = r4.length
            if (r9 >= r10) goto Lef
            goto L13d
        Lef:
            r10 = r13
        Lf0:
            int r14 = r4.length
            if (r10 >= r14) goto Lfd
            r14 = r7[r10]
            r15 = r4[r10]
            if (r14 == r15) goto Lfa
            goto L13d
        Lfa:
            int r10 = r10 + 1
            goto Lf0
        Lfd:
            int r10 = r4.length
            int r5 = r5 + r10
            int r4 = r4.length
            byte[] r4 = java.util.Arrays.copyOfRange(r7, r4, r9)
            java.lang.String r7 = "Xmp"
            java.lang.String r9 = r0.b(r7)
            if (r9 != 0) goto L13d
            r9 = r12[r13]
            U2.a$c r16 = new U2.a$c
            int r10 = r4.length
            long r14 = (long) r5
            r20 = 1
            r19 = r4
            r21 = r10
            r17 = r14
            r16.<init>(r17, r19, r20, r21)
            r4 = r16
            r9.put(r7, r4)
            goto L13d
        L123:
            int r14 = r14 + 1
            r4 = 2
            goto Ldd
        L127:
            int r4 = r10.length
            byte[] r4 = java.util.Arrays.copyOfRange(r7, r4, r9)
            int r5 = r24 + r5
            int r7 = r10.length
            int r5 = r5 + r7
            r0.f21872h = r5
            r0.s(r2, r4)
            U2.a$b r5 = new U2.a$b
            r5.<init>(r4)
            r0.v(r5)
        L13d:
            r5 = r8
            goto Lc9
        L13f:
            if (r9 < 0) goto L148
            r1.a(r9)
            int r5 = r5 + r9
            r4 = 2
            goto L24
        L148:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r11)
            throw r0
        L14e:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r11)
            throw r0
        L154:
            java.nio.ByteOrder r0 = r0.f21870f
            r1.f21880c = r0
            return
        L159:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid marker:"
            r1.<init>(r2)
            r2 = r7 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L173:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            r2 = r4 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L18b:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            r2 = r4 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final int g(java.io.BufferedInputStream r18) throws java.io.IOException {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 5000(0x1388, float:7.006E-42)
            r1.mark(r2)
            byte[] r3 = new byte[r2]
            r1.read(r3)
            r1.reset()
            r4 = 0
        L12:
            byte[] r5 = U2.a.f21856q
            int r6 = r5.length
            r7 = 4
            if (r4 >= r6) goto L188
            r6 = r3[r4]
            r5 = r5[r4]
            if (r6 == r5) goto L182
            java.lang.String r4 = "FUJIFILMCCD-RAW"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.defaultCharset()
            byte[] r4 = r4.getBytes(r5)
            r5 = 0
        L29:
            int r6 = r4.length
            if (r5 >= r6) goto L17f
            r6 = r3[r5]
            r8 = r4[r5]
            if (r6 == r8) goto L179
            r4 = 1
            r5 = 0
            U2.a$b r6 = new U2.a$b     // Catch: java.lang.Throwable -> Lb5 java.lang.Exception -> Lb7
            r6.<init>(r3)     // Catch: java.lang.Throwable -> Lb5 java.lang.Exception -> Lb7
            int r8 = r6.readInt()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            long r8 = (long) r8     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            byte[] r10 = new byte[r7]     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r6.readFully(r10)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            byte[] r11 = U2.a.f21857r     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            boolean r10 = java.util.Arrays.equals(r10, r11)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            if (r10 != 0) goto L52
        L4b:
            r6.close()
            r18 = 0
            goto Lc4
        L52:
            r10 = 1
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r13 = 8
            if (r12 != 0) goto L6e
            long r8 = r6.readLong()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r15 = 16
            int r12 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r12 >= 0) goto L65
            goto L4b
        L65:
            r18 = 0
            goto L70
        L68:
            r0 = move-exception
            r5 = r6
            goto Lbb
        L6b:
            r18 = 0
            goto Lc1
        L6e:
            r15 = r13
            goto L65
        L70:
            long r1 = (long) r2
            int r12 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r12 <= 0) goto L76
            r8 = r1
        L76:
            long r8 = r8 - r15
            int r1 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r1 >= 0) goto L7f
        L7b:
            r6.close()
            goto Lc4
        L7f:
            byte[] r1 = new byte[r7]     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> Lc1
            r12 = 0
            r2 = r18
            r14 = r2
        L86:
            r15 = 4
            long r15 = r8 / r15
            int r15 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r15 >= 0) goto L7b
            r6.readFully(r1)     // Catch: java.lang.Throwable -> L68 java.io.EOFException -> L7b java.lang.Exception -> Lc1
            int r15 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r15 != 0) goto L96
            goto Lb3
        L96:
            byte[] r15 = U2.a.f21858s     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> Lc1
            boolean r15 = java.util.Arrays.equals(r1, r15)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> Lc1
            if (r15 == 0) goto La0
            r2 = r4
            goto La9
        La0:
            byte[] r15 = U2.a.f21859t     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> Lc1
            boolean r15 = java.util.Arrays.equals(r1, r15)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> Lc1
            if (r15 == 0) goto La9
            r14 = r4
        La9:
            if (r2 == 0) goto Lb3
            if (r14 == 0) goto Lb3
            r6.close()
            r0 = 12
            return r0
        Lb3:
            long r12 = r12 + r10
            goto L86
        Lb5:
            r0 = move-exception
            goto Lbb
        Lb7:
            r18 = 0
            r6 = r5
            goto Lc1
        Lbb:
            if (r5 == 0) goto Lc0
            r5.close()
        Lc0:
            throw r0
        Lc1:
            if (r6 == 0) goto Lc4
            goto L7b
        Lc4:
            U2.a$b r1 = new U2.a$b     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Leb
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Leb
            java.nio.ByteOrder r2 = r(r1)     // Catch: java.lang.Throwable -> Le6 java.lang.Exception -> Lf3
            r0.f21870f = r2     // Catch: java.lang.Throwable -> Le6 java.lang.Exception -> Lf3
            r1.f21880c = r2     // Catch: java.lang.Throwable -> Le6 java.lang.Exception -> Lf3
            short r2 = r1.readShort()     // Catch: java.lang.Throwable -> Le6 java.lang.Exception -> Lf3
            r6 = 20306(0x4f52, float:2.8455E-41)
            if (r2 == r6) goto Le1
            r6 = 21330(0x5352, float:2.989E-41)
            if (r2 != r6) goto Lde
            goto Le1
        Lde:
            r2 = r18
            goto Le2
        Le1:
            r2 = r4
        Le2:
            r1.close()
            goto Lfa
        Le6:
            r0 = move-exception
            r5 = r1
            goto Led
        Le9:
            r0 = move-exception
            goto Led
        Leb:
            r1 = r5
            goto Lf3
        Led:
            if (r5 == 0) goto Lf2
            r5.close()
        Lf2:
            throw r0
        Lf3:
            if (r1 == 0) goto Lf8
            r1.close()
        Lf8:
            r2 = r18
        Lfa:
            if (r2 == 0) goto Lfe
            r0 = 7
            return r0
        Lfe:
            U2.a$b r1 = new U2.a$b     // Catch: java.lang.Throwable -> L120 java.lang.Exception -> L127
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L120 java.lang.Exception -> L127
            java.nio.ByteOrder r2 = r(r1)     // Catch: java.lang.Throwable -> L11b java.lang.Exception -> L11e
            r0.f21870f = r2     // Catch: java.lang.Throwable -> L11b java.lang.Exception -> L11e
            r1.f21880c = r2     // Catch: java.lang.Throwable -> L11b java.lang.Exception -> L11e
            short r0 = r1.readShort()     // Catch: java.lang.Throwable -> L11b java.lang.Exception -> L11e
            r2 = 85
            if (r0 != r2) goto L115
            r0 = r4
            goto L117
        L115:
            r0 = r18
        L117:
            r1.close()
            goto L12e
        L11b:
            r0 = move-exception
            r5 = r1
            goto L121
        L11e:
            r5 = r1
            goto L127
        L120:
            r0 = move-exception
        L121:
            if (r5 == 0) goto L126
            r5.close()
        L126:
            throw r0
        L127:
            if (r5 == 0) goto L12c
            r5.close()
        L12c:
            r0 = r18
        L12e:
            if (r0 == 0) goto L133
            r0 = 10
            return r0
        L133:
            r0 = r18
        L135:
            byte[] r1 = U2.a.w
            int r2 = r1.length
            if (r0 >= r2) goto L146
            r2 = r3[r0]
            r1 = r1[r0]
            if (r2 == r1) goto L143
            r0 = r18
            goto L147
        L143:
            int r0 = r0 + 1
            goto L135
        L146:
            r0 = r4
        L147:
            if (r0 == 0) goto L14c
            r0 = 13
            return r0
        L14c:
            r0 = r18
        L14e:
            byte[] r1 = U2.a.f21836A
            int r2 = r1.length
            if (r0 >= r2) goto L15f
            r2 = r3[r0]
            r1 = r1[r0]
            if (r2 == r1) goto L15c
        L159:
            r4 = r18
            goto L173
        L15c:
            int r0 = r0 + 1
            goto L14e
        L15f:
            r0 = r18
        L161:
            byte[] r2 = U2.a.f21837B
            int r5 = r2.length
            if (r0 >= r5) goto L173
            int r5 = r1.length
            int r5 = r5 + r0
            int r5 = r5 + r7
            r5 = r3[r5]
            r2 = r2[r0]
            if (r5 == r2) goto L170
            goto L159
        L170:
            int r0 = r0 + 1
            goto L161
        L173:
            if (r4 == 0) goto L178
            r0 = 14
            return r0
        L178:
            return r18
        L179:
            r18 = 0
            int r5 = r5 + 1
            goto L29
        L17f:
            r0 = 9
            return r0
        L182:
            r18 = 0
            int r4 = r4 + 1
            goto L12
        L188:
            return r7
    }

    public final void h(U2.a.f r7) throws java.io.IOException {
            r6 = this;
            r6.k(r7)
            java.util.HashMap<java.lang.String, U2.a$c>[] r7 = r6.f21868d
            r0 = 1
            r1 = r7[r0]
            java.lang.String r2 = "MakerNote"
            java.lang.Object r1 = r1.get(r2)
            U2.a$c r1 = (U2.a.c) r1
            if (r1 == 0) goto Lc9
            U2.a$f r2 = new U2.a$f
            byte[] r1 = r1.f21886d
            r2.<init>(r1)
            java.nio.ByteOrder r1 = r6.f21870f
            r2.f21880c = r1
            byte[] r1 = U2.a.f21860u
            int r3 = r1.length
            byte[] r3 = new byte[r3]
            r2.readFully(r3)
            r4 = 0
            r2.b(r4)
            byte[] r4 = U2.a.f21861v
            int r5 = r4.length
            byte[] r5 = new byte[r5]
            r2.readFully(r5)
            boolean r1 = java.util.Arrays.equals(r3, r1)
            if (r1 == 0) goto L3e
            r3 = 8
            r2.b(r3)
            goto L49
        L3e:
            boolean r1 = java.util.Arrays.equals(r5, r4)
            if (r1 == 0) goto L49
            r3 = 12
            r2.b(r3)
        L49:
            r1 = 6
            r6.t(r2, r1)
            r1 = 7
            r2 = r7[r1]
            java.lang.String r3 = "PreviewImageStart"
            java.lang.Object r2 = r2.get(r3)
            U2.a$c r2 = (U2.a.c) r2
            r1 = r7[r1]
            java.lang.String r3 = "PreviewImageLength"
            java.lang.Object r1 = r1.get(r3)
            U2.a$c r1 = (U2.a.c) r1
            if (r2 == 0) goto L75
            if (r1 == 0) goto L75
            r3 = 5
            r4 = r7[r3]
            java.lang.String r5 = "JPEGInterchangeFormat"
            r4.put(r5, r2)
            r2 = r7[r3]
            java.lang.String r3 = "JPEGInterchangeFormatLength"
            r2.put(r3, r1)
        L75:
            r1 = 8
            r1 = r7[r1]
            java.lang.String r2 = "AspectFrame"
            java.lang.Object r1 = r1.get(r2)
            U2.a$c r1 = (U2.a.c) r1
            if (r1 == 0) goto Lc9
            java.nio.ByteOrder r2 = r6.f21870f
            java.io.Serializable r1 = r1.g(r2)
            int[] r1 = (int[]) r1
            if (r1 == 0) goto Lc6
            int r2 = r1.length
            r3 = 4
            if (r2 == r3) goto L92
            goto Lc6
        L92:
            r2 = 2
            r2 = r1[r2]
            r3 = 0
            r4 = r1[r3]
            if (r2 <= r4) goto Lc9
            r5 = 3
            r5 = r1[r5]
            r1 = r1[r0]
            if (r5 <= r1) goto Lc9
            int r2 = r2 - r4
            int r2 = r2 + r0
            int r5 = r5 - r1
            int r5 = r5 + r0
            if (r2 >= r5) goto Lab
            int r2 = r2 + r5
            int r5 = r2 - r5
            int r2 = r2 - r5
        Lab:
            java.nio.ByteOrder r0 = r6.f21870f
            U2.a$c r0 = U2.a.c.c(r2, r0)
            java.nio.ByteOrder r6 = r6.f21870f
            U2.a$c r6 = U2.a.c.c(r5, r6)
            r1 = r7[r3]
            java.lang.String r2 = "ImageWidth"
            r1.put(r2, r0)
            r7 = r7[r3]
            java.lang.String r0 = "ImageLength"
            r7.put(r0, r6)
            return
        Lc6:
            java.util.Arrays.toString(r1)
        Lc9:
            return
    }

    public final void i(U2.a.b r7) throws java.io.IOException {
            r6 = this;
            boolean r0 = U2.a.l
            if (r0 == 0) goto L7
            java.util.Objects.toString(r7)
        L7:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r7.f21880c = r0
            byte[] r0 = U2.a.w
            int r1 = r0.length
            r7.a(r1)
            int r0 = r0.length
        L12:
            int r1 = r7.readInt()     // Catch: java.io.EOFException -> L9c
            r2 = 4
            byte[] r2 = new byte[r2]     // Catch: java.io.EOFException -> L9c
            r7.readFully(r2)     // Catch: java.io.EOFException -> L9c
            int r0 = r0 + 8
            r3 = 16
            if (r0 != r3) goto L33
            byte[] r3 = U2.a.f21863y     // Catch: java.io.EOFException -> L9c
            boolean r3 = java.util.Arrays.equals(r2, r3)     // Catch: java.io.EOFException -> L9c
            if (r3 == 0) goto L2b
            goto L33
        L2b:
            java.io.IOException r6 = new java.io.IOException     // Catch: java.io.EOFException -> L9c
            java.lang.String r7 = "Encountered invalid PNG file--IHDR chunk should appearas the first chunk"
            r6.<init>(r7)     // Catch: java.io.EOFException -> L9c
            throw r6     // Catch: java.io.EOFException -> L9c
        L33:
            byte[] r3 = U2.a.f21864z     // Catch: java.io.EOFException -> L9c
            boolean r3 = java.util.Arrays.equals(r2, r3)     // Catch: java.io.EOFException -> L9c
            if (r3 == 0) goto L3c
            return
        L3c:
            byte[] r3 = U2.a.f21862x     // Catch: java.io.EOFException -> L9c
            boolean r3 = java.util.Arrays.equals(r2, r3)     // Catch: java.io.EOFException -> L9c
            if (r3 == 0) goto L94
            byte[] r1 = new byte[r1]     // Catch: java.io.EOFException -> L9c
            r7.readFully(r1)     // Catch: java.io.EOFException -> L9c
            int r7 = r7.readInt()     // Catch: java.io.EOFException -> L9c
            java.util.zip.CRC32 r3 = new java.util.zip.CRC32     // Catch: java.io.EOFException -> L9c
            r3.<init>()     // Catch: java.io.EOFException -> L9c
            r3.update(r2)     // Catch: java.io.EOFException -> L9c
            r3.update(r1)     // Catch: java.io.EOFException -> L9c
            long r4 = r3.getValue()     // Catch: java.io.EOFException -> L9c
            int r2 = (int) r4     // Catch: java.io.EOFException -> L9c
            if (r2 != r7) goto L71
            r6.f21872h = r0     // Catch: java.io.EOFException -> L9c
            r7 = 0
            r6.s(r7, r1)     // Catch: java.io.EOFException -> L9c
            r6.y()     // Catch: java.io.EOFException -> L9c
            U2.a$b r7 = new U2.a$b     // Catch: java.io.EOFException -> L9c
            r7.<init>(r1)     // Catch: java.io.EOFException -> L9c
            r6.v(r7)     // Catch: java.io.EOFException -> L9c
            return
        L71:
            java.io.IOException r6 = new java.io.IOException     // Catch: java.io.EOFException -> L9c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.EOFException -> L9c
            r0.<init>()     // Catch: java.io.EOFException -> L9c
            java.lang.String r1 = "Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: "
            r0.append(r1)     // Catch: java.io.EOFException -> L9c
            r0.append(r7)     // Catch: java.io.EOFException -> L9c
            java.lang.String r7 = ", calculated CRC value: "
            r0.append(r7)     // Catch: java.io.EOFException -> L9c
            long r1 = r3.getValue()     // Catch: java.io.EOFException -> L9c
            r0.append(r1)     // Catch: java.io.EOFException -> L9c
            java.lang.String r7 = r0.toString()     // Catch: java.io.EOFException -> L9c
            r6.<init>(r7)     // Catch: java.io.EOFException -> L9c
            throw r6     // Catch: java.io.EOFException -> L9c
        L94:
            int r1 = r1 + 4
            r7.a(r1)     // Catch: java.io.EOFException -> L9c
            int r0 = r0 + r1
            goto L12
        L9c:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r7 = "Encountered corrupt PNG file."
            r6.<init>(r7)
            throw r6
    }

    public final void j(U2.a.b r7) throws java.io.IOException {
            r6 = this;
            boolean r0 = U2.a.l
            if (r0 == 0) goto L7
            java.util.Objects.toString(r7)
        L7:
            r0 = 84
            r7.a(r0)
            r0 = 4
            byte[] r1 = new byte[r0]
            byte[] r2 = new byte[r0]
            byte[] r0 = new byte[r0]
            r7.readFully(r1)
            r7.readFully(r2)
            r7.readFully(r0)
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)
            int r1 = r1.getInt()
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)
            int r2 = r2.getInt()
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
            int r0 = r0.getInt()
            byte[] r2 = new byte[r2]
            int r3 = r7.f21879b
            int r3 = r1 - r3
            r7.a(r3)
            r7.readFully(r2)
            U2.a$b r3 = new U2.a$b
            r3.<init>(r2)
            r2 = 5
            r6.f(r3, r1, r2)
            int r1 = r7.f21879b
            int r0 = r0 - r1
            r7.a(r0)
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r7.f21880c = r0
            int r0 = r7.readInt()
            r1 = 0
            r2 = r1
        L59:
            if (r2 >= r0) goto L94
            int r3 = r7.readUnsignedShort()
            int r4 = r7.readUnsignedShort()
            U2.a$d r5 = U2.a.f21842G
            int r5 = r5.f21887a
            if (r3 != r5) goto L8e
            short r0 = r7.readShort()
            short r7 = r7.readShort()
            java.nio.ByteOrder r2 = r6.f21870f
            U2.a$c r0 = U2.a.c.c(r0, r2)
            java.nio.ByteOrder r2 = r6.f21870f
            U2.a$c r7 = U2.a.c.c(r7, r2)
            java.util.HashMap<java.lang.String, U2.a$c>[] r6 = r6.f21868d
            r2 = r6[r1]
            java.lang.String r3 = "ImageLength"
            r2.put(r3, r0)
            r6 = r6[r1]
            java.lang.String r0 = "ImageWidth"
            r6.put(r0, r7)
            return
        L8e:
            r7.a(r4)
            int r2 = r2 + 1
            goto L59
        L94:
            return
    }

    public final void k(U2.a.f r4) throws java.io.IOException {
            r3 = this;
            r3.p(r4)
            r0 = 0
            r3.t(r4, r0)
            r3.x(r4, r0)
            r0 = 5
            r3.x(r4, r0)
            r0 = 4
            r3.x(r4, r0)
            r3.y()
            int r4 = r3.f21867c
            r0 = 8
            if (r4 != r0) goto L4f
            java.util.HashMap<java.lang.String, U2.a$c>[] r4 = r3.f21868d
            r0 = 1
            r1 = r4[r0]
            java.lang.String r2 = "MakerNote"
            java.lang.Object r1 = r1.get(r2)
            U2.a$c r1 = (U2.a.c) r1
            if (r1 == 0) goto L4f
            U2.a$f r2 = new U2.a$f
            byte[] r1 = r1.f21886d
            r2.<init>(r1)
            java.nio.ByteOrder r1 = r3.f21870f
            r2.f21880c = r1
            r1 = 6
            r2.a(r1)
            r1 = 9
            r3.t(r2, r1)
            r3 = r4[r1]
            java.lang.String r1 = "ColorSpace"
            java.lang.Object r3 = r3.get(r1)
            U2.a$c r3 = (U2.a.c) r3
            if (r3 == 0) goto L4f
            r4 = r4[r0]
            r4.put(r1, r3)
        L4f:
            return
    }

    public final void l(U2.a.f r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = U2.a.l
            if (r0 == 0) goto L7
            java.util.Objects.toString(r6)
        L7:
            r5.k(r6)
            java.util.HashMap<java.lang.String, U2.a$c>[] r6 = r5.f21868d
            r0 = 0
            r1 = r6[r0]
            java.lang.String r2 = "JpgFromRaw"
            java.lang.Object r1 = r1.get(r2)
            U2.a$c r1 = (U2.a.c) r1
            if (r1 == 0) goto L27
            U2.a$b r2 = new U2.a$b
            byte[] r3 = r1.f21886d
            r2.<init>(r3)
            long r3 = r1.f21885c
            int r1 = (int) r3
            r3 = 5
            r5.f(r2, r1, r3)
        L27:
            r5 = r6[r0]
            java.lang.String r0 = "ISO"
            java.lang.Object r5 = r5.get(r0)
            U2.a$c r5 = (U2.a.c) r5
            r0 = 1
            r1 = r6[r0]
            java.lang.String r2 = "PhotographicSensitivity"
            java.lang.Object r1 = r1.get(r2)
            U2.a$c r1 = (U2.a.c) r1
            if (r5 == 0) goto L45
            if (r1 != 0) goto L45
            r6 = r6[r0]
            r6.put(r2, r5)
        L45:
            return
    }

    public final void m(U2.a.b r6) throws java.io.IOException {
            r5 = this;
            boolean r0 = U2.a.l
            if (r0 == 0) goto L7
            java.util.Objects.toString(r6)
        L7:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            r6.f21880c = r0
            byte[] r0 = U2.a.f21836A
            int r0 = r0.length
            r6.a(r0)
            int r0 = r6.readInt()
            int r0 = r0 + 8
            byte[] r1 = U2.a.f21837B
            int r2 = r1.length
            r6.a(r2)
            int r1 = r1.length
            int r1 = r1 + 8
        L20:
            r2 = 4
            byte[] r2 = new byte[r2]     // Catch: java.io.EOFException -> L61
            r6.readFully(r2)     // Catch: java.io.EOFException -> L61
            int r3 = r6.readInt()     // Catch: java.io.EOFException -> L61
            int r1 = r1 + 8
            byte[] r4 = U2.a.f21838C     // Catch: java.io.EOFException -> L61
            boolean r2 = java.util.Arrays.equals(r4, r2)     // Catch: java.io.EOFException -> L61
            if (r2 == 0) goto L48
            byte[] r0 = new byte[r3]     // Catch: java.io.EOFException -> L61
            r6.readFully(r0)     // Catch: java.io.EOFException -> L61
            r5.f21872h = r1     // Catch: java.io.EOFException -> L61
            r6 = 0
            r5.s(r6, r0)     // Catch: java.io.EOFException -> L61
            U2.a$b r6 = new U2.a$b     // Catch: java.io.EOFException -> L61
            r6.<init>(r0)     // Catch: java.io.EOFException -> L61
            r5.v(r6)     // Catch: java.io.EOFException -> L61
            return
        L48:
            int r2 = r3 % 2
            r4 = 1
            if (r2 != r4) goto L4f
            int r3 = r3 + 1
        L4f:
            int r1 = r1 + r3
            if (r1 != r0) goto L53
            return
        L53:
            if (r1 > r0) goto L59
            r6.a(r3)     // Catch: java.io.EOFException -> L61
            goto L20
        L59:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.io.EOFException -> L61
            java.lang.String r6 = "Encountered WebP file with invalid chunk size"
            r5.<init>(r6)     // Catch: java.io.EOFException -> L61
            throw r5     // Catch: java.io.EOFException -> L61
        L61:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r6 = "Encountered corrupt WebP file."
            r5.<init>(r6)
            throw r5
    }

    public final void n(U2.a.b r4, java.util.HashMap r5) throws java.io.IOException {
            r3 = this;
            java.lang.String r0 = "JPEGInterchangeFormat"
            java.lang.Object r0 = r5.get(r0)
            U2.a$c r0 = (U2.a.c) r0
            java.lang.String r1 = "JPEGInterchangeFormatLength"
            java.lang.Object r5 = r5.get(r1)
            U2.a$c r5 = (U2.a.c) r5
            if (r0 == 0) goto L3c
            if (r5 == 0) goto L3c
            java.nio.ByteOrder r1 = r3.f21870f
            int r0 = r0.e(r1)
            java.nio.ByteOrder r1 = r3.f21870f
            int r5 = r5.e(r1)
            int r1 = r3.f21867c
            r2 = 7
            if (r1 != r2) goto L28
            int r1 = r3.f21873i
            int r0 = r0 + r1
        L28:
            if (r0 <= 0) goto L3c
            if (r5 <= 0) goto L3c
            android.content.res.AssetManager$AssetInputStream r1 = r3.f21866b
            if (r1 != 0) goto L3c
            java.io.FileDescriptor r3 = r3.f21865a
            if (r3 != 0) goto L3c
            byte[] r3 = new byte[r5]
            r4.a(r0)
            r4.readFully(r3)
        L3c:
            return
    }

    public final boolean o(java.util.HashMap r3) throws java.io.IOException {
            r2 = this;
            java.lang.String r0 = "ImageLength"
            java.lang.Object r0 = r3.get(r0)
            U2.a$c r0 = (U2.a.c) r0
            java.lang.String r1 = "ImageWidth"
            java.lang.Object r3 = r3.get(r1)
            U2.a$c r3 = (U2.a.c) r3
            if (r0 == 0) goto L28
            if (r3 == 0) goto L28
            java.nio.ByteOrder r1 = r2.f21870f
            int r0 = r0.e(r1)
            java.nio.ByteOrder r2 = r2.f21870f
            int r2 = r3.e(r2)
            r3 = 512(0x200, float:7.17E-43)
            if (r0 > r3) goto L28
            if (r2 > r3) goto L28
            r2 = 1
            return r2
        L28:
            r2 = 0
            return r2
    }

    public final void p(U2.a.f r3) throws java.io.IOException {
            r2 = this;
            java.nio.ByteOrder r0 = r(r3)
            r2.f21870f = r0
            r3.f21880c = r0
            int r0 = r3.readUnsignedShort()
            int r2 = r2.f21867c
            r1 = 7
            if (r2 == r1) goto L32
            r1 = 10
            if (r2 == r1) goto L32
            r2 = 42
            if (r0 != r2) goto L1a
            goto L32
        L1a:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid start code: "
            r3.<init>(r1)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L32:
            int r2 = r3.readInt()
            r0 = 8
            if (r2 < r0) goto L42
            int r2 = r2 + (-8)
            if (r2 <= 0) goto L41
            r3.a(r2)
        L41:
            return
        L42:
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r0 = "Invalid first Ifd offset: "
            java.lang.String r2 = F9.c.a(r2, r0)
            r3.<init>(r2)
            throw r3
    }

    public final void q() {
            r4 = this;
            r0 = 0
        L1:
            java.util.HashMap<java.lang.String, U2.a$c>[] r1 = r4.f21868d
            int r2 = r1.length
            if (r0 >= r2) goto L39
            r2 = r1[r0]
            r2.size()
            r1 = r1[r0]
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L36
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            U2.a$c r3 = (U2.a.c) r3
            java.lang.Object r2 = r2.getKey()
            java.lang.String r2 = (java.lang.String) r2
            r3.toString()
            java.nio.ByteOrder r2 = r4.f21870f
            r3.f(r2)
            goto L15
        L36:
            int r0 = r0 + 1
            goto L1
        L39:
            return
    }

    public final void s(int r2, byte[] r3) throws java.io.IOException {
            r1 = this;
            U2.a$f r0 = new U2.a$f
            r0.<init>(r3)
            r1.p(r0)
            r1.t(r0, r2)
            return
    }

    public final void t(U2.a.f r27, int r28) throws java.io.IOException {
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            int r3 = r1.f21879b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.HashSet r4 = r0.f21869e
            r4.add(r3)
            short r3 = r1.readShort()
            if (r3 > 0) goto L19
            goto L282
        L19:
            r6 = 0
        L1a:
            java.util.HashMap<java.lang.String, U2.a$c>[] r7 = r0.f21868d
            boolean r8 = U2.a.l
            if (r6 >= r3) goto L23d
            int r12 = r1.readUnsignedShort()
            int r13 = r1.readUnsignedShort()
            int r14 = r1.readInt()
            int r15 = r1.f21879b
            r20 = r6
            long r5 = (long) r15
            r15 = 4
            long r5 = r5 + r15
            java.util.HashMap<java.lang.Integer, U2.a$d>[] r17 = U2.a.f21845J
            r18 = 0
            r9 = r17[r2]
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            java.lang.Object r9 = r9.get(r10)
            U2.a$d r9 = (U2.a.d) r9
            if (r8 == 0) goto L6d
            java.lang.Integer r10 = java.lang.Integer.valueOf(r2)
            r21 = r15
            java.lang.Integer r15 = java.lang.Integer.valueOf(r12)
            if (r9 == 0) goto L57
            java.lang.String r11 = r9.f21888b
        L54:
            r23 = r3
            goto L59
        L57:
            r11 = 0
            goto L54
        L59:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            r24 = r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r3 = new java.lang.Object[]{r10, r15, r11, r3, r7}
            java.lang.String r7 = "ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d"
            java.lang.String.format(r7, r3)
            goto L73
        L6d:
            r23 = r3
            r24 = r7
            r21 = r15
        L73:
            r10 = 3
            r11 = 7
            if (r9 != 0) goto L7b
        L77:
            r25 = r4
            goto Ld3
        L7b:
            if (r13 <= 0) goto L77
            int[] r15 = U2.a.f21840E
            int r7 = r15.length
            if (r13 < r7) goto L83
            goto L77
        L83:
            int r7 = r9.f21889c
            if (r7 == r11) goto L9c
            if (r13 != r11) goto L8a
            goto L9c
        L8a:
            if (r7 == r13) goto L9c
            int r11 = r9.f21890d
            if (r11 != r13) goto L91
            goto L9c
        L91:
            r3 = 4
            if (r7 == r3) goto L9a
            if (r11 != r3) goto L97
            goto L9a
        L97:
            r3 = 9
            goto L9e
        L9a:
            if (r13 != r10) goto L97
        L9c:
            r3 = 7
            goto Lb9
        L9e:
            if (r7 == r3) goto La2
            if (r11 != r3) goto La7
        La2:
            r3 = 8
            if (r13 != r3) goto La7
            goto L9c
        La7:
            r3 = 12
            if (r7 == r3) goto Lad
            if (r11 != r3) goto Lb2
        Lad:
            r3 = 11
            if (r13 != r3) goto Lb2
            goto L9c
        Lb2:
            if (r8 == 0) goto L77
            java.lang.String[] r3 = U2.a.f21839D
            r3 = r3[r13]
            goto L77
        Lb9:
            if (r13 != r3) goto Lbc
            r13 = r7
        Lbc:
            long r10 = (long) r14
            r7 = r15[r13]
            r25 = r4
            long r3 = (long) r7
            long r10 = r10 * r3
            int r3 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r3 < 0) goto Ld1
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 <= 0) goto Lcf
            goto Ld1
        Lcf:
            r3 = 1
            goto Ld6
        Ld1:
            r3 = 0
            goto Ld6
        Ld3:
            r10 = r18
            goto Ld1
        Ld6:
            if (r3 != 0) goto Ldf
            r1.b(r5)
            r8 = r25
            goto L233
        Ldf:
            int r3 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
            java.lang.String r4 = "Compression"
            if (r3 <= 0) goto L147
            int r3 = r1.readInt()
            int r7 = r0.f21867c
            r15 = 7
            if (r7 != r15) goto Lfa
            java.lang.String r7 = r9.f21888b
            java.lang.String r15 = "MakerNote"
            boolean r7 = r15.equals(r7)
            if (r7 == 0) goto Lff
            r0.f21873i = r3
        Lfa:
            r22 = r8
            r17 = r14
            goto L142
        Lff:
            r7 = 6
            if (r2 != r7) goto Lfa
            java.lang.String r15 = r9.f21888b
            java.lang.String r7 = "ThumbnailImage"
            boolean r7 = r7.equals(r15)
            if (r7 == 0) goto Lfa
            r0.f21874j = r3
            r0.f21875k = r14
            java.nio.ByteOrder r7 = r0.f21870f
            r15 = 6
            U2.a$c r7 = U2.a.c.c(r15, r7)
            int r15 = r0.f21874j
            r17 = r14
            long r14 = (long) r15
            java.nio.ByteOrder r2 = r0.f21870f
            U2.a$c r2 = U2.a.c.a(r14, r2)
            int r14 = r0.f21875k
            long r14 = (long) r14
            r22 = r8
            java.nio.ByteOrder r8 = r0.f21870f
            U2.a$c r8 = U2.a.c.a(r14, r8)
            r16 = 4
            r14 = r24[r16]
            r14.put(r4, r7)
            r7 = r24[r16]
            java.lang.String r14 = "JPEGInterchangeFormat"
            r7.put(r14, r2)
            r2 = r24[r16]
            java.lang.String r7 = "JPEGInterchangeFormatLength"
            r2.put(r7, r8)
        L142:
            long r2 = (long) r3
            r1.b(r2)
            goto L14b
        L147:
            r22 = r8
            r17 = r14
        L14b:
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r2 = U2.a.f21848M
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L1c8
            r3 = 3
            if (r13 == r3) goto L185
            r3 = 4
            if (r13 == r3) goto L179
            r3 = 8
            if (r13 == r3) goto L174
            r3 = 9
            if (r13 == r3) goto L16e
            r3 = 13
            if (r13 == r3) goto L16e
            r3 = -1
            goto L18a
        L16e:
            int r3 = r1.readInt()
        L172:
            long r3 = (long) r3
            goto L18a
        L174:
            short r3 = r1.readShort()
            goto L172
        L179:
            int r3 = r1.readInt()
            long r3 = (long) r3
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r7
            goto L18a
        L185:
            int r3 = r1.readUnsignedShort()
            goto L172
        L18a:
            if (r22 == 0) goto L19b
            java.lang.Long r7 = java.lang.Long.valueOf(r3)
            java.lang.String r8 = r9.f21888b
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            java.lang.String r8 = "Offset: %d, tagName: %s"
            java.lang.String.format(r8, r7)
        L19b:
            int r7 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r7 <= 0) goto L1aa
            int r7 = r1.f21882e
            r8 = -1
            if (r7 == r8) goto L1ad
            long r7 = (long) r7
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 >= 0) goto L1aa
            goto L1ad
        L1aa:
            r8 = r25
            goto L1c4
        L1ad:
            int r7 = (int) r3
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r8 = r25
            boolean r7 = r8.contains(r7)
            if (r7 != 0) goto L1c4
            r1.b(r3)
            int r2 = r2.intValue()
            r0.t(r1, r2)
        L1c4:
            r1.b(r5)
            goto L233
        L1c8:
            r8 = r25
            int r2 = r1.f21879b
            int r7 = r0.f21872h
            int r2 = r2 + r7
            int r7 = (int) r10
            byte[] r7 = new byte[r7]
            r1.readFully(r7)
            U2.a$c r14 = new U2.a$c
            long r10 = (long) r2
            r15 = r10
            r18 = r13
            r19 = r17
            r17 = r7
            r14.<init>(r15, r17, r18, r19)
            r2 = r24[r28]
            java.lang.String r7 = r9.f21888b
            r2.put(r7, r14)
            java.lang.String r2 = r9.f21888b
            java.lang.String r7 = "DNGVersion"
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto L1f6
            r3 = 3
            r0.f21867c = r3
        L1f6:
            java.lang.String r3 = "Make"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L206
            java.lang.String r3 = "Model"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L214
        L206:
            java.nio.ByteOrder r3 = r0.f21870f
            java.lang.String r3 = r14.f(r3)
            java.lang.String r7 = "PENTAX"
            boolean r3 = r3.contains(r7)
            if (r3 != 0) goto L225
        L214:
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L229
            java.nio.ByteOrder r2 = r0.f21870f
            int r2 = r14.e(r2)
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r2 != r3) goto L229
        L225:
            r3 = 8
            r0.f21867c = r3
        L229:
            int r2 = r1.f21879b
            long r2 = (long) r2
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L233
            r1.b(r5)
        L233:
            int r6 = r20 + 1
            short r6 = (short) r6
            r2 = r28
            r4 = r8
            r3 = r23
            goto L1a
        L23d:
            r24 = r7
            r22 = r8
            r18 = 0
            r8 = r4
            int r2 = r1.readInt()
            if (r22 == 0) goto L257
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "nextIfdOffset: %d"
            java.lang.String.format(r4, r3)
        L257:
            long r3 = (long) r2
            int r5 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r5 <= 0) goto L282
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r2 = r8.contains(r2)
            if (r2 != 0) goto L282
            r1.b(r3)
            r3 = 4
            r2 = r24[r3]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L276
            r0.t(r1, r3)
            return
        L276:
            r2 = 5
            r3 = r24[r2]
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L282
            r0.t(r1, r2)
        L282:
            return
    }

    public final void u(int r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            java.util.HashMap<java.lang.String, U2.a$c>[] r2 = r2.f21868d
            r0 = r2[r3]
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L20
            r0 = r2[r3]
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L20
            r0 = r2[r3]
            java.lang.Object r1 = r0.get(r4)
            r0.put(r5, r1)
            r2 = r2[r3]
            r2.remove(r4)
        L20:
            return
    }

    public final void v(U2.a.b r15) throws java.io.IOException {
            r14 = this;
            java.util.HashMap<java.lang.String, U2.a$c>[] r0 = r14.f21868d
            r1 = 4
            r0 = r0[r1]
            java.lang.String r1 = "Compression"
            java.lang.Object r1 = r0.get(r1)
            U2.a$c r1 = (U2.a.c) r1
            if (r1 == 0) goto Lea
            java.nio.ByteOrder r2 = r14.f21870f
            int r1 = r1.e(r2)
            r2 = 1
            r3 = 6
            if (r1 == r2) goto L24
            if (r1 == r3) goto L20
            r4 = 7
            if (r1 == r4) goto L24
            goto Le9
        L20:
            r14.n(r15, r0)
            return
        L24:
            java.lang.String r1 = "BitsPerSample"
            java.lang.Object r1 = r0.get(r1)
            U2.a$c r1 = (U2.a.c) r1
            if (r1 == 0) goto Le9
            java.nio.ByteOrder r4 = r14.f21870f
            java.io.Serializable r1 = r1.g(r4)
            int[] r1 = (int[]) r1
            int[] r4 = U2.a.f21854o
            boolean r5 = java.util.Arrays.equals(r4, r1)
            if (r5 == 0) goto L3f
            goto L66
        L3f:
            int r5 = r14.f21867c
            r6 = 3
            if (r5 != r6) goto Le9
            java.lang.String r5 = "PhotometricInterpretation"
            java.lang.Object r5 = r0.get(r5)
            U2.a$c r5 = (U2.a.c) r5
            if (r5 == 0) goto Le9
            java.nio.ByteOrder r6 = r14.f21870f
            int r5 = r5.e(r6)
            if (r5 != r2) goto L5e
            int[] r6 = U2.a.f21855p
            boolean r6 = java.util.Arrays.equals(r1, r6)
            if (r6 != 0) goto L66
        L5e:
            if (r5 != r3) goto Le9
            boolean r1 = java.util.Arrays.equals(r1, r4)
            if (r1 == 0) goto Le9
        L66:
            java.lang.String r1 = "StripOffsets"
            java.lang.Object r1 = r0.get(r1)
            U2.a$c r1 = (U2.a.c) r1
            java.lang.String r3 = "StripByteCounts"
            java.lang.Object r0 = r0.get(r3)
            U2.a$c r0 = (U2.a.c) r0
            if (r1 == 0) goto Le9
            if (r0 == 0) goto Le9
            java.nio.ByteOrder r3 = r14.f21870f
            java.io.Serializable r1 = r1.g(r3)
            long[] r1 = U2.b.a(r1)
            java.nio.ByteOrder r3 = r14.f21870f
            java.io.Serializable r0 = r0.g(r3)
            long[] r0 = U2.b.a(r0)
            if (r1 == 0) goto Le9
            int r3 = r1.length
            if (r3 != 0) goto L94
            goto Le9
        L94:
            if (r0 == 0) goto Le9
            int r3 = r0.length
            if (r3 != 0) goto L9a
            goto Le9
        L9a:
            int r3 = r1.length
            int r4 = r0.length
            if (r3 == r4) goto L9f
            goto Le9
        L9f:
            int r3 = r0.length
            r4 = 0
            r5 = 0
            r7 = r4
        La4:
            if (r7 >= r3) goto Lac
            r8 = r0[r7]
            long r5 = r5 + r8
            int r7 = r7 + 1
            goto La4
        Lac:
            int r3 = (int) r5
            byte[] r3 = new byte[r3]
            r14.f21871g = r2
            r5 = r4
            r6 = r5
            r7 = r6
        Lb4:
            int r8 = r1.length
            if (r5 >= r8) goto Le3
            r8 = r1[r5]
            int r8 = (int) r8
            r9 = r0[r5]
            int r9 = (int) r9
            int r10 = r1.length
            int r10 = r10 - r2
            if (r5 >= r10) goto Lce
            int r10 = r8 + r9
            long r10 = (long) r10
            int r12 = r5 + 1
            r12 = r1[r12]
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto Lce
            r14.f21871g = r4
        Lce:
            int r8 = r8 - r6
            if (r8 >= 0) goto Ld2
            goto Le9
        Ld2:
            r15.a(r8)     // Catch: java.io.EOFException -> Le9
            int r6 = r6 + r8
            byte[] r8 = new byte[r9]
            r15.readFully(r8)     // Catch: java.io.EOFException -> Le9
            int r6 = r6 + r9
            java.lang.System.arraycopy(r8, r4, r3, r7, r9)
            int r7 = r7 + r9
            int r5 = r5 + 1
            goto Lb4
        Le3:
            boolean r14 = r14.f21871g
            if (r14 == 0) goto Le9
            r14 = r1[r4]
        Le9:
            return
        Lea:
            r14.n(r15, r0)
            return
    }

    public final void w(int r7, int r8) throws java.io.IOException {
            r6 = this;
            java.util.HashMap<java.lang.String, U2.a$c>[] r0 = r6.f21868d
            r1 = r0[r7]
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L65
            r1 = r0[r8]
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L13
            goto L65
        L13:
            r1 = r0[r7]
            java.lang.String r2 = "ImageLength"
            java.lang.Object r1 = r1.get(r2)
            U2.a$c r1 = (U2.a.c) r1
            r3 = r0[r7]
            java.lang.String r4 = "ImageWidth"
            java.lang.Object r3 = r3.get(r4)
            U2.a$c r3 = (U2.a.c) r3
            r5 = r0[r8]
            java.lang.Object r2 = r5.get(r2)
            U2.a$c r2 = (U2.a.c) r2
            r5 = r0[r8]
            java.lang.Object r4 = r5.get(r4)
            U2.a$c r4 = (U2.a.c) r4
            if (r1 == 0) goto L65
            if (r3 != 0) goto L3c
            goto L65
        L3c:
            if (r2 == 0) goto L65
            if (r4 != 0) goto L41
            goto L65
        L41:
            java.nio.ByteOrder r5 = r6.f21870f
            int r1 = r1.e(r5)
            java.nio.ByteOrder r5 = r6.f21870f
            int r3 = r3.e(r5)
            java.nio.ByteOrder r5 = r6.f21870f
            int r2 = r2.e(r5)
            java.nio.ByteOrder r6 = r6.f21870f
            int r6 = r4.e(r6)
            if (r1 >= r2) goto L65
            if (r3 >= r6) goto L65
            r6 = r0[r7]
            r1 = r0[r8]
            r0[r7] = r1
            r0[r8] = r6
        L65:
            return
    }

    public final void x(U2.a.f r9, int r10) throws java.io.IOException {
            r8 = this;
            java.util.HashMap<java.lang.String, U2.a$c>[] r0 = r8.f21868d
            r1 = r0[r10]
            java.lang.String r2 = "DefaultCropSize"
            java.lang.Object r1 = r1.get(r2)
            U2.a$c r1 = (U2.a.c) r1
            r2 = r0[r10]
            java.lang.String r3 = "SensorTopBorder"
            java.lang.Object r2 = r2.get(r3)
            U2.a$c r2 = (U2.a.c) r2
            r3 = r0[r10]
            java.lang.String r4 = "SensorLeftBorder"
            java.lang.Object r3 = r3.get(r4)
            U2.a$c r3 = (U2.a.c) r3
            r4 = r0[r10]
            java.lang.String r5 = "SensorBottomBorder"
            java.lang.Object r4 = r4.get(r5)
            U2.a$c r4 = (U2.a.c) r4
            r5 = r0[r10]
            java.lang.String r6 = "SensorRightBorder"
            java.lang.Object r5 = r5.get(r6)
            U2.a$c r5 = (U2.a.c) r5
            java.lang.String r6 = "ImageLength"
            java.lang.String r7 = "ImageWidth"
            if (r1 == 0) goto L92
            int r9 = r1.f21883a
            r2 = 5
            r3 = 1
            r4 = 0
            r5 = 2
            if (r9 != r2) goto L65
            java.nio.ByteOrder r9 = r8.f21870f
            java.io.Serializable r9 = r1.g(r9)
            U2.a$e[] r9 = (U2.a.e[]) r9
            if (r9 == 0) goto L61
            int r1 = r9.length
            if (r1 == r5) goto L50
            goto L61
        L50:
            r1 = r9[r4]
            java.nio.ByteOrder r2 = r8.f21870f
            U2.a$c r1 = U2.a.c.b(r1, r2)
            r9 = r9[r3]
            java.nio.ByteOrder r8 = r8.f21870f
            U2.a$c r8 = U2.a.c.b(r9, r8)
            goto L83
        L61:
            java.util.Arrays.toString(r9)
            return
        L65:
            java.nio.ByteOrder r9 = r8.f21870f
            java.io.Serializable r9 = r1.g(r9)
            int[] r9 = (int[]) r9
            if (r9 == 0) goto L8e
            int r1 = r9.length
            if (r1 == r5) goto L73
            goto L8e
        L73:
            r1 = r9[r4]
            java.nio.ByteOrder r2 = r8.f21870f
            U2.a$c r1 = U2.a.c.c(r1, r2)
            r9 = r9[r3]
            java.nio.ByteOrder r8 = r8.f21870f
            U2.a$c r8 = U2.a.c.c(r9, r8)
        L83:
            r9 = r0[r10]
            r9.put(r7, r1)
            r9 = r0[r10]
            r9.put(r6, r8)
            return
        L8e:
            java.util.Arrays.toString(r9)
            return
        L92:
            if (r2 == 0) goto Lcf
            if (r3 == 0) goto Lcf
            if (r4 == 0) goto Lcf
            if (r5 == 0) goto Lcf
            java.nio.ByteOrder r9 = r8.f21870f
            int r9 = r2.e(r9)
            java.nio.ByteOrder r1 = r8.f21870f
            int r1 = r4.e(r1)
            java.nio.ByteOrder r2 = r8.f21870f
            int r2 = r5.e(r2)
            java.nio.ByteOrder r4 = r8.f21870f
            int r3 = r3.e(r4)
            if (r1 <= r9) goto L118
            if (r2 <= r3) goto L118
            int r1 = r1 - r9
            int r2 = r2 - r3
            java.nio.ByteOrder r9 = r8.f21870f
            U2.a$c r9 = U2.a.c.c(r1, r9)
            java.nio.ByteOrder r8 = r8.f21870f
            U2.a$c r8 = U2.a.c.c(r2, r8)
            r1 = r0[r10]
            r1.put(r6, r9)
            r9 = r0[r10]
            r9.put(r7, r8)
            return
        Lcf:
            r1 = r0[r10]
            java.lang.Object r1 = r1.get(r6)
            U2.a$c r1 = (U2.a.c) r1
            r2 = r0[r10]
            java.lang.Object r2 = r2.get(r7)
            U2.a$c r2 = (U2.a.c) r2
            if (r1 == 0) goto Le3
            if (r2 != 0) goto L118
        Le3:
            r1 = r0[r10]
            java.lang.String r2 = "JPEGInterchangeFormat"
            java.lang.Object r1 = r1.get(r2)
            U2.a$c r1 = (U2.a.c) r1
            r0 = r0[r10]
            java.lang.String r2 = "JPEGInterchangeFormatLength"
            java.lang.Object r0 = r0.get(r2)
            U2.a$c r0 = (U2.a.c) r0
            if (r1 == 0) goto L118
            if (r0 == 0) goto L118
            java.nio.ByteOrder r0 = r8.f21870f
            int r0 = r1.e(r0)
            java.nio.ByteOrder r2 = r8.f21870f
            int r1 = r1.e(r2)
            long r2 = (long) r0
            r9.b(r2)
            byte[] r1 = new byte[r1]
            r9.readFully(r1)
            U2.a$b r9 = new U2.a$b
            r9.<init>(r1)
            r8.f(r9, r0, r10)
        L118:
            return
    }

    public final void y() throws java.io.IOException {
            r9 = this;
            r0 = 0
            r1 = 5
            r9.w(r0, r1)
            r2 = 4
            r9.w(r0, r2)
            r9.w(r1, r2)
            java.util.HashMap<java.lang.String, U2.a$c>[] r3 = r9.f21868d
            r4 = 1
            r5 = r3[r4]
            java.lang.String r6 = "PixelXDimension"
            java.lang.Object r5 = r5.get(r6)
            U2.a$c r5 = (U2.a.c) r5
            r4 = r3[r4]
            java.lang.String r6 = "PixelYDimension"
            java.lang.Object r4 = r4.get(r6)
            U2.a$c r4 = (U2.a.c) r4
            java.lang.String r6 = "ImageLength"
            java.lang.String r7 = "ImageWidth"
            if (r5 == 0) goto L35
            if (r4 == 0) goto L35
            r8 = r3[r0]
            r8.put(r7, r5)
            r5 = r3[r0]
            r5.put(r6, r4)
        L35:
            r4 = r3[r2]
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L50
            r4 = r3[r1]
            boolean r4 = r9.o(r4)
            if (r4 == 0) goto L50
            r4 = r3[r1]
            r3[r2] = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r3[r1] = r4
        L50:
            r3 = r3[r2]
            r9.o(r3)
            java.lang.String r3 = "ThumbnailOrientation"
            java.lang.String r4 = "Orientation"
            r9.u(r0, r3, r4)
            java.lang.String r5 = "ThumbnailImageLength"
            r9.u(r0, r5, r6)
            java.lang.String r8 = "ThumbnailImageWidth"
            r9.u(r0, r8, r7)
            r9.u(r1, r3, r4)
            r9.u(r1, r5, r6)
            r9.u(r1, r8, r7)
            r9.u(r2, r4, r3)
            r9.u(r2, r6, r5)
            r9.u(r2, r7, r8)
            return
    }
}
