package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements java.io.Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.logging.Logger f83869g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.RandomAccessFile f83870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f83871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f83872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xg.i.b f83873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xg.i.b f83874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f83875f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements xg.i.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f83876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.StringBuilder f83877b;

        public a(java.lang.StringBuilder r1) {
                r0 = this;
                r0.<init>()
                r0.f83877b = r1
                r1 = 1
                r0.f83876a = r1
                return
        }

        @Override // xg.i.d
        public final void a(xg.i.c r2, int r3) throws java.io.IOException {
                r1 = this;
                boolean r2 = r1.f83876a
                java.lang.StringBuilder r0 = r1.f83877b
                if (r2 == 0) goto La
                r2 = 0
                r1.f83876a = r2
                goto Lf
            La:
                java.lang.String r1 = ", "
                r0.append(r1)
            Lf:
                r0.append(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final xg.i.b f83878c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83880b;

        static {
                xg.i$b r0 = new xg.i$b
                r1 = 0
                r0.<init>(r1, r1)
                xg.i.b.f83878c = r0
                return
        }

        public b(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f83879a = r1
                r0.f83880b = r2
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Class<xg.i$b> r1 = xg.i.b.class
                java.lang.String r1 = r1.getSimpleName()
                r0.append(r1)
                java.lang.String r1 = "[position = "
                r0.append(r1)
                int r1 = r2.f83879a
                r0.append(r1)
                java.lang.String r1 = ", length = "
                r0.append(r1)
                int r2 = r2.f83880b
                java.lang.String r1 = "]"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends java.io.InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f83881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f83882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p481xg.i f83883c;

        public c(p481xg.i r2, xg.i.b r3) {
                r1 = this;
                r1.f83883c = r2
                r1.<init>()
                int r0 = r3.f83879a
                int r0 = r0 + 4
                int r2 = r2.o(r0)
                r1.f83881a = r2
                int r2 = r3.f83880b
                r1.f83882b = r2
                return
        }

        @Override // java.io.InputStream
        public final int read() throws java.io.IOException {
                r4 = this;
                int r0 = r4.f83882b
                if (r0 != 0) goto L6
                r4 = -1
                return r4
            L6:
                xg.i r0 = r4.f83883c
                java.io.RandomAccessFile r1 = r0.f83870a
                int r2 = r4.f83881a
                long r2 = (long) r2
                r1.seek(r2)
                java.io.RandomAccessFile r1 = r0.f83870a
                int r1 = r1.read()
                int r2 = r4.f83881a
                int r2 = r2 + 1
                int r0 = r0.o(r2)
                r4.f83881a = r0
                int r0 = r4.f83882b
                int r0 = r0 + (-1)
                r4.f83882b = r0
                return r1
        }

        @Override // java.io.InputStream
        public final int read(byte[] r3, int r4, int r5) throws java.io.IOException {
                r2 = this;
                if (r3 == 0) goto L2f
                r0 = r4 | r5
                if (r0 < 0) goto L29
                int r0 = r3.length
                int r0 = r0 - r4
                if (r5 > r0) goto L29
                int r0 = r2.f83882b
                if (r0 <= 0) goto L27
                if (r5 <= r0) goto L11
                r5 = r0
            L11:
                int r0 = r2.f83881a
                xg.i r1 = r2.f83883c
                r1.l(r0, r4, r5, r3)
                int r3 = r2.f83881a
                int r3 = r3 + r5
                int r3 = r1.o(r3)
                r2.f83881a = r3
                int r3 = r2.f83882b
                int r3 = r3 - r5
                r2.f83882b = r3
                return r5
            L27:
                r2 = -1
                return r2
            L29:
                java.lang.ArrayIndexOutOfBoundsException r2 = new java.lang.ArrayIndexOutOfBoundsException
                r2.<init>()
                throw r2
            L2f:
                java.lang.NullPointerException r2 = new java.lang.NullPointerException
                java.lang.String r3 = "buffer"
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(xg.i.c r1, int r2) throws java.io.IOException;
    }

    static {
            java.lang.Class<xg.i> r0 = p481xg.i.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            p481xg.i.f83869g = r0
            return
    }

    public i(java.io.File r14) throws java.io.IOException {
            r13 = this;
            r13.<init>()
            r0 = 16
            byte[] r1 = new byte[r0]
            r13.f83875f = r1
            boolean r2 = r14.exists()
            java.lang.String r3 = "rwd"
            r4 = 4
            r5 = 0
            r6 = 0
            if (r2 != 0) goto L6c
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r14.getPath()
            r8.append(r9)
            java.lang.String r9 = ".tmp"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r2.<init>(r8)
            java.io.RandomAccessFile r8 = new java.io.RandomAccessFile
            r8.<init>(r2, r3)
            r9 = 4096(0x1000, double:2.0237E-320)
            r8.setLength(r9)     // Catch: java.lang.Throwable -> L67
            r8.seek(r6)     // Catch: java.lang.Throwable -> L67
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L67
            r9 = 4096(0x1000, float:5.74E-42)
            int[] r9 = new int[]{r9, r5, r5, r5}     // Catch: java.lang.Throwable -> L67
            r10 = r5
            r11 = r10
        L46:
            if (r10 >= r4) goto L52
            r12 = r9[r10]     // Catch: java.lang.Throwable -> L67
            r(r0, r11, r12)     // Catch: java.lang.Throwable -> L67
            int r11 = r11 + 4
            int r10 = r10 + 1
            goto L46
        L52:
            r8.write(r0)     // Catch: java.lang.Throwable -> L67
            r8.close()
            boolean r0 = r2.renameTo(r14)
            if (r0 == 0) goto L5f
            goto L6c
        L5f:
            java.io.IOException r13 = new java.io.IOException
            java.lang.String r14 = "Rename failed!"
            r13.<init>(r14)
            throw r13
        L67:
            r13 = move-exception
            r8.close()
            throw r13
        L6c:
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            r0.<init>(r14, r3)
            r13.f83870a = r0
            r0.seek(r6)
            r0.readFully(r1)
            int r14 = j(r5, r1)
            r13.f83871b = r14
            long r2 = (long) r14
            long r5 = r0.length()
            int r14 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r14 > 0) goto La7
            int r14 = j(r4, r1)
            r13.f83872c = r14
            r14 = 8
            int r14 = j(r14, r1)
            r0 = 12
            int r0 = j(r0, r1)
            xg.i$b r14 = r13.i(r14)
            r13.f83873d = r14
            xg.i$b r14 = r13.i(r0)
            r13.f83874e = r14
            return
        La7:
            java.io.IOException r14 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "File is truncated. Expected length: "
            r1.<init>(r2)
            int r13 = r13.f83871b
            r1.append(r13)
            java.lang.String r13 = ", Actual length: "
            r1.append(r13)
            long r2 = r0.length()
            r1.append(r2)
            java.lang.String r13 = r1.toString()
            r14.<init>(r13)
            throw r14
    }

    public static int j(int r2, byte[] r3) {
            r0 = r3[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 24
            int r1 = r2 + 1
            r1 = r3[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            int r0 = r0 + r1
            int r1 = r2 + 2
            r1 = r3[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            int r0 = r0 + r1
            int r2 = r2 + 3
            r2 = r3[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r0 = r0 + r2
            return r0
    }

    public static void r(byte[] r2, int r3, int r4) {
            int r0 = r4 >> 24
            byte r0 = (byte) r0
            r2[r3] = r0
            int r0 = r3 + 1
            int r1 = r4 >> 16
            byte r1 = (byte) r1
            r2[r0] = r1
            int r0 = r3 + 2
            int r1 = r4 >> 8
            byte r1 = (byte) r1
            r2[r0] = r1
            int r3 = r3 + 3
            byte r4 = (byte) r4
            r2[r3] = r4
            return
    }

    public final void a(byte[] r8) throws java.io.IOException {
            r7 = this;
            int r0 = r8.length
            monitor-enter(r7)
            if (r0 < 0) goto L57
            int r1 = r8.length     // Catch: java.lang.Throwable -> L53
            if (r0 > r1) goto L57
            r7.b(r0)     // Catch: java.lang.Throwable -> L53
            boolean r1 = r7.h()     // Catch: java.lang.Throwable -> L53
            r2 = 4
            if (r1 == 0) goto L14
            r3 = 16
            goto L20
        L14:
            xg.i$b r3 = r7.f83874e     // Catch: java.lang.Throwable -> L53
            int r4 = r3.f83879a     // Catch: java.lang.Throwable -> L53
            int r4 = r4 + r2
            int r3 = r3.f83880b     // Catch: java.lang.Throwable -> L53
            int r4 = r4 + r3
            int r3 = r7.o(r4)     // Catch: java.lang.Throwable -> L53
        L20:
            xg.i$b r4 = new xg.i$b     // Catch: java.lang.Throwable -> L53
            r4.<init>(r3, r0)     // Catch: java.lang.Throwable -> L53
            byte[] r5 = r7.f83875f     // Catch: java.lang.Throwable -> L53
            r6 = 0
            r(r5, r6, r0)     // Catch: java.lang.Throwable -> L53
            byte[] r5 = r7.f83875f     // Catch: java.lang.Throwable -> L53
            r7.m(r5, r3, r2)     // Catch: java.lang.Throwable -> L53
            int r2 = r3 + 4
            r7.m(r8, r2, r0)     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L39
            r8 = r3
            goto L3d
        L39:
            xg.i$b r8 = r7.f83873d     // Catch: java.lang.Throwable -> L53
            int r8 = r8.f83879a     // Catch: java.lang.Throwable -> L53
        L3d:
            int r0 = r7.f83871b     // Catch: java.lang.Throwable -> L53
            int r2 = r7.f83872c     // Catch: java.lang.Throwable -> L53
            int r2 = r2 + 1
            r7.p(r0, r2, r8, r3)     // Catch: java.lang.Throwable -> L53
            r7.f83874e = r4     // Catch: java.lang.Throwable -> L53
            int r8 = r7.f83872c     // Catch: java.lang.Throwable -> L53
            int r8 = r8 + 1
            r7.f83872c = r8     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L55
            r7.f83873d = r4     // Catch: java.lang.Throwable -> L53
            goto L55
        L53:
            r8 = move-exception
            goto L5d
        L55:
            monitor-exit(r7)
            return
        L57:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L53
            r8.<init>()     // Catch: java.lang.Throwable -> L53
            throw r8     // Catch: java.lang.Throwable -> L53
        L5d:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L53
            throw r8
    }

    public final void b(int r10) throws java.io.IOException {
            r9 = this;
            int r10 = r10 + 4
            int r0 = r9.f83871b
            int r1 = r9.n()
            int r0 = r0 - r1
            if (r0 < r10) goto Lc
            return
        Lc:
            int r1 = r9.f83871b
        Le:
            int r0 = r0 + r1
            r2 = 1
            int r1 = r1 << r2
            if (r0 < r10) goto Le
            java.io.RandomAccessFile r10 = r9.f83870a
            long r3 = (long) r1
            r10.setLength(r3)
            java.nio.channels.FileChannel r0 = r10.getChannel()
            r0.force(r2)
            xg.i$b r0 = r9.f83874e
            int r2 = r0.f83879a
            int r2 = r2 + 4
            int r0 = r0.f83880b
            int r2 = r2 + r0
            int r0 = r9.o(r2)
            xg.i$b r2 = r9.f83873d
            int r2 = r2.f83879a
            if (r0 >= r2) goto L54
            java.nio.channels.FileChannel r3 = r10.getChannel()
            int r10 = r9.f83871b
            long r4 = (long) r10
            r3.position(r4)
            int r0 = r0 + (-4)
            long r6 = (long) r0
            r4 = 16
            r8 = r3
            long r2 = r3.transferTo(r4, r6, r8)
            int r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r10 != 0) goto L4c
            goto L54
        L4c:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r10 = "Copied insufficient number of bytes!"
            r9.<init>(r10)
            throw r9
        L54:
            xg.i$b r10 = r9.f83874e
            int r10 = r10.f83879a
            xg.i$b r0 = r9.f83873d
            int r0 = r0.f83879a
            if (r10 >= r0) goto L74
            int r2 = r9.f83871b
            int r2 = r2 + r10
            int r2 = r2 + (-16)
            int r10 = r9.f83872c
            r9.p(r1, r10, r0, r2)
            xg.i$b r10 = new xg.i$b
            xg.i$b r0 = r9.f83874e
            int r0 = r0.f83880b
            r10.<init>(r2, r0)
            r9.f83874e = r10
            goto L79
        L74:
            int r2 = r9.f83872c
            r9.p(r1, r2, r0, r10)
        L79:
            r9.f83871b = r1
            return
    }

    public final synchronized void c(xg.i.d r5) throws java.io.IOException {
            r4 = this;
            monitor-enter(r4)
            xg.i$b r0 = r4.f83873d     // Catch: java.lang.Throwable -> L26
            int r0 = r0.f83879a     // Catch: java.lang.Throwable -> L26
            r1 = 0
        L6:
            int r2 = r4.f83872c     // Catch: java.lang.Throwable -> L26
            if (r1 >= r2) goto L28
            xg.i$b r0 = r4.i(r0)     // Catch: java.lang.Throwable -> L26
            xg.i$c r2 = new xg.i$c     // Catch: java.lang.Throwable -> L26
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L26
            int r3 = r0.f83880b     // Catch: java.lang.Throwable -> L26
            r5.a(r2, r3)     // Catch: java.lang.Throwable -> L26
            int r2 = r0.f83879a     // Catch: java.lang.Throwable -> L26
            int r2 = r2 + 4
            int r0 = r0.f83880b     // Catch: java.lang.Throwable -> L26
            int r2 = r2 + r0
            int r0 = r4.o(r2)     // Catch: java.lang.Throwable -> L26
            int r1 = r1 + 1
            goto L6
        L26:
            r5 = move-exception
            goto L2a
        L28:
            monitor-exit(r4)
            return
        L2a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L26
            throw r5
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws java.io.IOException {
            r1 = this;
            monitor-enter(r1)
            java.io.RandomAccessFile r0 = r1.f83870a     // Catch: java.lang.Throwable -> L8
            r0.close()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)
            return
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    public final synchronized boolean h() {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.f83872c     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            monitor-exit(r1)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
    }

    public final xg.i.b i(int r3) throws java.io.IOException {
            r2 = this;
            if (r3 != 0) goto L5
            xg.i$b r2 = xg.i.b.f83878c
            return r2
        L5:
            long r0 = (long) r3
            java.io.RandomAccessFile r2 = r2.f83870a
            r2.seek(r0)
            xg.i$b r0 = new xg.i$b
            int r2 = r2.readInt()
            r0.<init>(r3, r2)
            return r0
    }

    public final synchronized void k() throws java.io.IOException {
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.h()     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L67
            int r0 = r6.f83872c     // Catch: java.lang.Throwable -> L65
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L33
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L65
            r0 = 4096(0x1000, float:5.74E-42)
            r6.p(r0, r2, r2, r2)     // Catch: java.lang.Throwable -> L30
            r6.f83872c = r2     // Catch: java.lang.Throwable -> L30
            xg.i$b r2 = xg.i.b.f83878c     // Catch: java.lang.Throwable -> L30
            r6.f83873d = r2     // Catch: java.lang.Throwable -> L30
            r6.f83874e = r2     // Catch: java.lang.Throwable -> L30
            int r2 = r6.f83871b     // Catch: java.lang.Throwable -> L30
            if (r2 <= r0) goto L2c
            java.io.RandomAccessFile r2 = r6.f83870a     // Catch: java.lang.Throwable -> L30
            long r3 = (long) r0     // Catch: java.lang.Throwable -> L30
            r2.setLength(r3)     // Catch: java.lang.Throwable -> L30
            java.nio.channels.FileChannel r2 = r2.getChannel()     // Catch: java.lang.Throwable -> L30
            r2.force(r1)     // Catch: java.lang.Throwable -> L30
        L2c:
            r6.f83871b = r0     // Catch: java.lang.Throwable -> L30
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L65
            goto L63
        L30:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L30
            throw r0     // Catch: java.lang.Throwable -> L65
        L33:
            xg.i$b r0 = r6.f83873d     // Catch: java.lang.Throwable -> L65
            int r3 = r0.f83879a     // Catch: java.lang.Throwable -> L65
            r4 = 4
            int r3 = r3 + r4
            int r0 = r0.f83880b     // Catch: java.lang.Throwable -> L65
            int r3 = r3 + r0
            int r0 = r6.o(r3)     // Catch: java.lang.Throwable -> L65
            byte[] r3 = r6.f83875f     // Catch: java.lang.Throwable -> L65
            r6.l(r0, r2, r4, r3)     // Catch: java.lang.Throwable -> L65
            byte[] r3 = r6.f83875f     // Catch: java.lang.Throwable -> L65
            int r2 = j(r2, r3)     // Catch: java.lang.Throwable -> L65
            int r3 = r6.f83871b     // Catch: java.lang.Throwable -> L65
            int r4 = r6.f83872c     // Catch: java.lang.Throwable -> L65
            int r4 = r4 - r1
            xg.i$b r5 = r6.f83874e     // Catch: java.lang.Throwable -> L65
            int r5 = r5.f83879a     // Catch: java.lang.Throwable -> L65
            r6.p(r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L65
            int r3 = r6.f83872c     // Catch: java.lang.Throwable -> L65
            int r3 = r3 - r1
            r6.f83872c = r3     // Catch: java.lang.Throwable -> L65
            xg.i$b r1 = new xg.i$b     // Catch: java.lang.Throwable -> L65
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L65
            r6.f83873d = r1     // Catch: java.lang.Throwable -> L65
        L63:
            monitor-exit(r6)
            return
        L65:
            r0 = move-exception
            goto L6d
        L67:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L65
            r0.<init>()     // Catch: java.lang.Throwable -> L65
            throw r0     // Catch: java.lang.Throwable -> L65
        L6d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L65
            throw r0
    }

    public final void l(int r5, int r6, int r7, byte[] r8) throws java.io.IOException {
            r4 = this;
            int r5 = r4.o(r5)
            int r0 = r5 + r7
            int r1 = r4.f83871b
            java.io.RandomAccessFile r4 = r4.f83870a
            if (r0 > r1) goto L14
            long r0 = (long) r5
            r4.seek(r0)
            r4.readFully(r8, r6, r7)
            return
        L14:
            int r1 = r1 - r5
            long r2 = (long) r5
            r4.seek(r2)
            r4.readFully(r8, r6, r1)
            r2 = 16
            r4.seek(r2)
            int r6 = r6 + r1
            int r7 = r7 - r1
            r4.readFully(r8, r6, r7)
            return
    }

    public final void m(byte[] r6, int r7, int r8) throws java.io.IOException {
            r5 = this;
            int r7 = r5.o(r7)
            int r0 = r7 + r8
            int r1 = r5.f83871b
            java.io.RandomAccessFile r5 = r5.f83870a
            r2 = 0
            if (r0 > r1) goto L15
            long r0 = (long) r7
            r5.seek(r0)
            r5.write(r6, r2, r8)
            return
        L15:
            int r1 = r1 - r7
            long r3 = (long) r7
            r5.seek(r3)
            r5.write(r6, r2, r1)
            r2 = 16
            r5.seek(r2)
            int r8 = r8 - r1
            r5.write(r6, r1, r8)
            return
    }

    public final int n() {
            r4 = this;
            int r0 = r4.f83872c
            r1 = 16
            if (r0 != 0) goto L7
            return r1
        L7:
            xg.i$b r0 = r4.f83874e
            int r2 = r0.f83879a
            xg.i$b r3 = r4.f83873d
            int r3 = r3.f83879a
            if (r2 < r3) goto L19
            int r2 = r2 - r3
            int r2 = r2 + 4
            int r4 = r0.f83880b
            int r2 = r2 + r4
            int r2 = r2 + r1
            return r2
        L19:
            int r2 = r2 + 4
            int r0 = r0.f83880b
            int r2 = r2 + r0
            int r4 = r4.f83871b
            int r2 = r2 + r4
            int r2 = r2 - r3
            return r2
    }

    public final int o(int r1) {
            r0 = this;
            int r0 = r0.f83871b
            if (r1 >= r0) goto L5
            return r1
        L5:
            int r1 = r1 + 16
            int r1 = r1 - r0
            return r1
    }

    public final void p(int r3, int r4, int r5, int r6) throws java.io.IOException {
            r2 = this;
            int[] r3 = new int[]{r3, r4, r5, r6}
            byte[] r4 = r2.f83875f
            r5 = 0
            r6 = r5
        L8:
            r0 = 4
            if (r5 >= r0) goto L14
            r1 = r3[r5]
            r(r4, r6, r1)
            int r6 = r6 + r0
            int r5 = r5 + 1
            goto L8
        L14:
            java.io.RandomAccessFile r2 = r2.f83870a
            r5 = 0
            r2.seek(r5)
            r2.write(r4)
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<xg.i> r1 = p481xg.i.class
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "[fileLength="
            r0.append(r1)
            int r1 = r4.f83871b
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            int r1 = r4.f83872c
            r0.append(r1)
            java.lang.String r1 = ", first="
            r0.append(r1)
            xg.i$b r1 = r4.f83873d
            r0.append(r1)
            java.lang.String r1 = ", last="
            r0.append(r1)
            xg.i$b r1 = r4.f83874e
            r0.append(r1)
            java.lang.String r1 = ", element lengths=["
            r0.append(r1)
            xg.i$a r1 = new xg.i$a     // Catch: java.io.IOException -> L44
            r1.<init>(r0)     // Catch: java.io.IOException -> L44
            r4.c(r1)     // Catch: java.io.IOException -> L44
            goto L4e
        L44:
            r4 = move-exception
            java.util.logging.Level r1 = java.util.logging.Level.WARNING
            java.lang.String r2 = "read error"
            java.util.logging.Logger r3 = p481xg.i.f83869g
            r3.log(r1, r2, r4)
        L4e:
            java.lang.String r4 = "]]"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
