package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ByteStreams {
    private static final int BUFFER_SIZE = 8192;
    private static final int MAX_ARRAY_LEN = 2147483639;
    private static final int TO_BYTE_ARRAY_DEQUE_SIZE = 20;

    /* JADX INFO: compiled from: MusicApp */
    public static final class LimitedInputStream extends java.io.FilterInputStream {
        private long left;
        private long mark;

        public LimitedInputStream(java.io.InputStream r3, long r4) {
                r2 = this;
                r2.<init>(r3)
                r0 = -1
                r2.mark = r0
                r2.left = r4
                return
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() throws java.io.IOException {
                r4 = this;
                java.io.InputStream r0 = r4.in
                int r0 = r0.available()
                long r0 = (long) r0
                long r2 = r4.left
                long r0 = java.lang.Math.min(r0, r2)
                int r4 = (int) r0
                return r4
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int r3) {
                r2 = this;
                monitor-enter(r2)
                java.io.InputStream r0 = r2.in     // Catch: java.lang.Throwable -> Lc
                r0.mark(r3)     // Catch: java.lang.Throwable -> Lc
                long r0 = r2.left     // Catch: java.lang.Throwable -> Lc
                r2.mark = r0     // Catch: java.lang.Throwable -> Lc
                monitor-exit(r2)
                return
            Lc:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
                throw r3
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws java.io.IOException {
                r5 = this;
                long r0 = r5.left
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r1 = -1
                if (r0 != 0) goto La
                return r1
            La:
                java.io.InputStream r0 = r5.in
                int r0 = r0.read()
                if (r0 == r1) goto L19
                long r1 = r5.left
                r3 = 1
                long r1 = r1 - r3
                r5.left = r1
            L19:
                return r0
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] r7, int r8, int r9) throws java.io.IOException {
                r6 = this;
                long r0 = r6.left
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r3 = -1
                if (r2 != 0) goto La
                return r3
            La:
                long r4 = (long) r9
                long r0 = java.lang.Math.min(r4, r0)
                int r9 = (int) r0
                java.io.InputStream r0 = r6.in
                int r7 = r0.read(r7, r8, r9)
                if (r7 == r3) goto L1e
                long r8 = r6.left
                long r0 = (long) r7
                long r8 = r8 - r0
                r6.left = r8
            L1e:
                return r7
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() throws java.io.IOException {
                r4 = this;
                monitor-enter(r4)
                java.io.InputStream r0 = r4.in     // Catch: java.lang.Throwable -> L1c
                boolean r0 = r0.markSupported()     // Catch: java.lang.Throwable -> L1c
                if (r0 == 0) goto L26
                long r0 = r4.mark     // Catch: java.lang.Throwable -> L1c
                r2 = -1
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1e
                java.io.InputStream r0 = r4.in     // Catch: java.lang.Throwable -> L1c
                r0.reset()     // Catch: java.lang.Throwable -> L1c
                long r0 = r4.mark     // Catch: java.lang.Throwable -> L1c
                r4.left = r0     // Catch: java.lang.Throwable -> L1c
                monitor-exit(r4)
                return
            L1c:
                r0 = move-exception
                goto L2e
            L1e:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L1c
                java.lang.String r1 = "Mark not set"
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L1c
                throw r0     // Catch: java.lang.Throwable -> L1c
            L26:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L1c
                java.lang.String r1 = "Mark not supported"
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L1c
                throw r0     // Catch: java.lang.Throwable -> L1c
            L2e:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
                throw r0
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long r3) throws java.io.IOException {
                r2 = this;
                long r0 = r2.left
                long r3 = java.lang.Math.min(r3, r0)
                java.io.InputStream r0 = r2.in
                long r3 = r0.skip(r3)
                long r0 = r2.left
                long r0 = r0 - r3
                r2.left = r0
                return r3
        }
    }

    private ByteStreams() {
            r0 = this;
            r0.<init>()
            return
    }

    private static byte[] combineBuffers(java.util.Queue<byte[]> r6, int r7) {
            boolean r0 = r6.isEmpty()
            r1 = 0
            if (r0 == 0) goto La
            byte[] r6 = new byte[r1]
            return r6
        La:
            java.lang.Object r0 = r6.remove()
            byte[] r0 = (byte[]) r0
            int r2 = r0.length
            if (r2 != r7) goto L14
            return r0
        L14:
            int r2 = r0.length
            int r2 = r7 - r2
            byte[] r0 = java.util.Arrays.copyOf(r0, r7)
        L1b:
            if (r2 <= 0) goto L2f
            java.lang.Object r3 = r6.remove()
            byte[] r3 = (byte[]) r3
            int r4 = r3.length
            int r4 = java.lang.Math.min(r2, r4)
            int r5 = r7 - r2
            java.lang.System.arraycopy(r3, r1, r0, r5, r4)
            int r2 = r2 - r4
            goto L1b
        L2f:
            return r0
    }

    public static byte[] createBuffer() {
            r0 = 8192(0x2000, float:1.148E-41)
            byte[] r0 = new byte[r0]
            return r0
    }

    public static java.io.InputStream limit(java.io.InputStream r1, long r2) {
            com.google.firebase.messaging.ByteStreams$LimitedInputStream r0 = new com.google.firebase.messaging.ByteStreams$LimitedInputStream
            r0.<init>(r1, r2)
            return r0
    }

    private static int saturatedCast(long r2) {
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb
            r2 = 2147483647(0x7fffffff, float:NaN)
            return r2
        Lb:
            r0 = -2147483648(0xffffffff80000000, double:NaN)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L15
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            return r2
        L15:
            int r2 = (int) r2
            return r2
    }

    public static byte[] toByteArray(java.io.InputStream r2) throws java.io.IOException {
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r1 = 20
            r0.<init>(r1)
            r1 = 0
            byte[] r2 = toByteArrayInternal(r2, r0, r1)
            return r2
    }

    private static byte[] toByteArrayInternal(java.io.InputStream r7, java.util.Queue<byte[]> r8, int r9) throws java.io.IOException {
            int r0 = java.lang.Integer.highestOneBit(r9)
            r1 = 2
            int r0 = r0 * r1
            r2 = 128(0x80, float:1.8E-43)
            int r0 = java.lang.Math.max(r2, r0)
            r2 = 8192(0x2000, float:1.148E-41)
            int r0 = java.lang.Math.min(r2, r0)
        L12:
            r2 = -1
            r3 = 2147483639(0x7ffffff7, float:NaN)
            if (r9 >= r3) goto L44
            int r3 = r3 - r9
            int r3 = java.lang.Math.min(r0, r3)
            byte[] r4 = new byte[r3]
            r8.add(r4)
            r5 = 0
        L23:
            if (r5 >= r3) goto L35
            int r6 = r3 - r5
            int r6 = r7.read(r4, r5, r6)
            if (r6 != r2) goto L32
            byte[] r7 = combineBuffers(r8, r9)
            return r7
        L32:
            int r5 = r5 + r6
            int r9 = r9 + r6
            goto L23
        L35:
            long r2 = (long) r0
            r4 = 4096(0x1000, float:5.74E-42)
            if (r0 >= r4) goto L3c
            r0 = 4
            goto L3d
        L3c:
            r0 = r1
        L3d:
            long r4 = (long) r0
            long r2 = r2 * r4
            int r0 = saturatedCast(r2)
            goto L12
        L44:
            int r7 = r7.read()
            if (r7 != r2) goto L4f
            byte[] r7 = combineBuffers(r8, r3)
            return r7
        L4f:
            java.lang.OutOfMemoryError r7 = new java.lang.OutOfMemoryError
            java.lang.String r8 = "input is too large to fit in a byte array"
            r7.<init>(r8)
            throw r7
    }
}
