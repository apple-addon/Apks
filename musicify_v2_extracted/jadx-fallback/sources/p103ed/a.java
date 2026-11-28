package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<byte[]> f57216a = null;

    /* JADX INFO: renamed from: ed.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0674a extends java.io.InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.nio.ByteBuffer f57217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f57218b;

        public C0674a(java.nio.ByteBuffer r2) {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f57218b = r0
                r1.f57217a = r2
                return
        }

        @Override // java.io.InputStream
        public final int available() {
                r0 = this;
                java.nio.ByteBuffer r0 = r0.f57217a
                int r0 = r0.remaining()
                return r0
        }

        @Override // java.io.InputStream
        public final synchronized void mark(int r1) {
                r0 = this;
                monitor-enter(r0)
                java.nio.ByteBuffer r1 = r0.f57217a     // Catch: java.lang.Throwable -> Lb
                int r1 = r1.position()     // Catch: java.lang.Throwable -> Lb
                r0.f57218b = r1     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r0)
                return
            Lb:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                throw r1
        }

        @Override // java.io.InputStream
        public final boolean markSupported() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // java.io.InputStream
        public final int read() {
                r1 = this;
                java.nio.ByteBuffer r1 = r1.f57217a
                boolean r0 = r1.hasRemaining()
                if (r0 != 0) goto La
                r1 = -1
                return r1
            La:
                byte r1 = r1.get()
                r1 = r1 & 255(0xff, float:3.57E-43)
                return r1
        }

        @Override // java.io.InputStream
        public final int read(byte[] r2, int r3, int r4) {
                r1 = this;
                java.nio.ByteBuffer r1 = r1.f57217a
                boolean r0 = r1.hasRemaining()
                if (r0 != 0) goto La
                r1 = -1
                return r1
            La:
                int r0 = r1.remaining()
                int r4 = java.lang.Math.min(r4, r0)
                r1.get(r2, r3, r4)
                return r4
        }

        @Override // java.io.InputStream
        public final synchronized void reset() throws java.io.IOException {
                r2 = this;
                monitor-enter(r2)
                int r0 = r2.f57218b     // Catch: java.lang.Throwable -> Ld
                r1 = -1
                if (r0 == r1) goto Lf
                java.nio.ByteBuffer r1 = r2.f57217a     // Catch: java.lang.Throwable -> Ld
                r1.position(r0)     // Catch: java.lang.Throwable -> Ld
                monitor-exit(r2)
                return
            Ld:
                r0 = move-exception
                goto L17
            Lf:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> Ld
                java.lang.String r1 = "Cannot reset to unset mark position"
                r0.<init>(r1)     // Catch: java.lang.Throwable -> Ld
                throw r0     // Catch: java.lang.Throwable -> Ld
            L17:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
                throw r0
        }

        @Override // java.io.InputStream
        public final long skip(long r3) {
                r2 = this;
                java.nio.ByteBuffer r2 = r2.f57217a
                boolean r0 = r2.hasRemaining()
                if (r0 != 0) goto Lb
                r2 = -1
                return r2
            Lb:
                int r0 = r2.remaining()
                long r0 = (long) r0
                long r3 = java.lang.Math.min(r3, r0)
                int r0 = r2.position()
                long r0 = (long) r0
                long r0 = r0 + r3
                int r0 = (int) r0
                r2.position(r0)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f57221c;

        public b(byte[] r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f57221c = r1
                r0.f57219a = r2
                r0.f57220b = r3
                return
        }
    }

    static {
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            p103ed.a.f57216a = r0
            return
    }

    public static java.nio.MappedByteBuffer a(java.io.File r9) throws java.io.IOException {
            r1 = 0
            long r6 = r9.length()     // Catch: java.lang.Throwable -> L37
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 > 0) goto L43
            r2 = 0
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 == 0) goto L3b
            java.io.RandomAccessFile r8 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = "r"
            r8.<init>(r9, r0)     // Catch: java.lang.Throwable -> L37
            java.nio.channels.FileChannel r2 = r8.getChannel()     // Catch: java.lang.Throwable -> L34
            java.nio.channels.FileChannel$MapMode r3 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.lang.Throwable -> L30
            r4 = 0
            java.nio.MappedByteBuffer r9 = r2.map(r3, r4, r6)     // Catch: java.lang.Throwable -> L30
            java.nio.MappedByteBuffer r9 = r9.load()     // Catch: java.lang.Throwable -> L30
            r2.close()     // Catch: java.io.IOException -> L2c
        L2c:
            r8.close()     // Catch: java.io.IOException -> L2f
        L2f:
            return r9
        L30:
            r0 = move-exception
            r9 = r0
            r1 = r2
            goto L4b
        L34:
            r0 = move-exception
            r9 = r0
            goto L4b
        L37:
            r0 = move-exception
            r9 = r0
            r8 = r1
            goto L4b
        L3b:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = "File unsuitable for memory mapping"
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L37
            throw r9     // Catch: java.lang.Throwable -> L37
        L43:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = "File too large to map into memory"
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L37
            throw r9     // Catch: java.lang.Throwable -> L37
        L4b:
            if (r1 == 0) goto L50
            r1.close()     // Catch: java.io.IOException -> L50
        L50:
            if (r8 == 0) goto L55
            r8.close()     // Catch: java.io.IOException -> L55
        L55:
            throw r9
    }

    public static java.nio.ByteBuffer b(java.io.InputStream r5) throws java.io.IOException {
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r1 = 16384(0x4000, float:2.2959E-41)
            r0.<init>(r1)
            java.util.concurrent.atomic.AtomicReference<byte[]> r2 = p103ed.a.f57216a
            r3 = 0
            java.lang.Object r3 = r2.getAndSet(r3)
            byte[] r3 = (byte[]) r3
            if (r3 != 0) goto L14
            byte[] r3 = new byte[r1]
        L14:
            int r1 = r5.read(r3)
            if (r1 < 0) goto L1f
            r4 = 0
            r0.write(r3, r4, r1)
            goto L14
        L1f:
            r2.set(r3)
            byte[] r5 = r0.toByteArray()
            int r0 = r5.length
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocateDirect(r0)
            java.nio.ByteBuffer r5 = r0.put(r5)
            java.nio.ByteBuffer r5 = c(r5)
            return r5
    }

    public static java.nio.ByteBuffer c(java.nio.ByteBuffer r1) {
            r0 = 0
            java.nio.Buffer r1 = r1.position(r0)
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            return r1
    }

    public static void d(java.nio.ByteBuffer r3, java.io.File r4) throws java.io.IOException {
            c(r3)
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L25
            java.lang.String r2 = "rw"
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L25
            java.nio.channels.FileChannel r0 = r1.getChannel()     // Catch: java.lang.Throwable -> L23
            r0.write(r3)     // Catch: java.lang.Throwable -> L23
            r3 = 0
            r0.force(r3)     // Catch: java.lang.Throwable -> L23
            r0.close()     // Catch: java.lang.Throwable -> L23
            r1.close()     // Catch: java.lang.Throwable -> L23
            r0.close()     // Catch: java.io.IOException -> L1f
        L1f:
            r1.close()     // Catch: java.io.IOException -> L22
        L22:
            return
        L23:
            r3 = move-exception
            goto L27
        L25:
            r3 = move-exception
            r1 = r0
        L27:
            if (r0 == 0) goto L2c
            r0.close()     // Catch: java.io.IOException -> L2c
        L2c:
            if (r1 == 0) goto L31
            r1.close()     // Catch: java.io.IOException -> L31
        L31:
            throw r3
    }
}
