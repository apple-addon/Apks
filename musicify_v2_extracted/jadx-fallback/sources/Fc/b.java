package Fc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements java.io.Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.FileInputStream f4366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.nio.charset.Charset f4367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f4368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4370e;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.io.ByteArrayOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Fc.b f4371a;

        public a(Fc.b r1, int r2) {
                r0 = this;
                r0.f4371a = r1
                r0.<init>(r2)
                return
        }

        @Override // java.io.ByteArrayOutputStream
        public final java.lang.String toString() {
                r4 = this;
                int r0 = r4.count
                if (r0 <= 0) goto L10
                byte[] r1 = r4.buf
                int r2 = r0 + (-1)
                r1 = r1[r2]
                r2 = 13
                if (r1 != r2) goto L10
                int r0 = r0 + (-1)
            L10:
                java.lang.String r1 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L21
                byte[] r2 = r4.buf     // Catch: java.io.UnsupportedEncodingException -> L21
                Fc.b r4 = r4.f4371a     // Catch: java.io.UnsupportedEncodingException -> L21
                java.nio.charset.Charset r4 = r4.f4367b     // Catch: java.io.UnsupportedEncodingException -> L21
                java.lang.String r4 = r4.name()     // Catch: java.io.UnsupportedEncodingException -> L21
                r3 = 0
                r1.<init>(r2, r3, r0, r4)     // Catch: java.io.UnsupportedEncodingException -> L21
                return r1
            L21:
                r4 = move-exception
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>(r4)
                throw r0
        }
    }

    public b(java.io.FileInputStream r2, java.nio.charset.Charset r3) {
            r1 = this;
            r1.<init>()
            if (r3 == 0) goto L20
            java.nio.charset.Charset r0 = Fc.c.f4372a
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L18
            r1.f4366a = r2
            r1.f4367b = r3
            r2 = 8192(0x2000, float:1.148E-41)
            byte[] r2 = new byte[r2]
            r1.f4368c = r2
            return
        L18:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Unsupported encoding"
            r1.<init>(r2)
            throw r1
        L20:
            r1 = 0
            throw r1
    }

    public final java.lang.String a() throws java.io.IOException {
            r8 = this;
            java.io.FileInputStream r0 = r8.f4366a
            monitor-enter(r0)
            byte[] r1 = r8.f4368c     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto La4
            int r2 = r8.f4369d     // Catch: java.lang.Throwable -> L3e
            int r3 = r8.f4370e     // Catch: java.lang.Throwable -> L3e
            r4 = 0
            r5 = -1
            if (r2 < r3) goto L23
            int r2 = r1.length     // Catch: java.lang.Throwable -> L3e
            java.io.FileInputStream r3 = r8.f4366a     // Catch: java.lang.Throwable -> L3e
            int r1 = r3.read(r1, r4, r2)     // Catch: java.lang.Throwable -> L3e
            if (r1 == r5) goto L1d
            r8.f4369d = r4     // Catch: java.lang.Throwable -> L3e
            r8.f4370e = r1     // Catch: java.lang.Throwable -> L3e
            goto L23
        L1d:
            java.io.EOFException r8 = new java.io.EOFException     // Catch: java.lang.Throwable -> L3e
            r8.<init>()     // Catch: java.lang.Throwable -> L3e
            throw r8     // Catch: java.lang.Throwable -> L3e
        L23:
            int r1 = r8.f4369d     // Catch: java.lang.Throwable -> L3e
        L25:
            int r2 = r8.f4370e     // Catch: java.lang.Throwable -> L3e
            r3 = 10
            if (r1 == r2) goto L56
            byte[] r2 = r8.f4368c     // Catch: java.lang.Throwable -> L3e
            r6 = r2[r1]     // Catch: java.lang.Throwable -> L3e
            if (r6 != r3) goto L53
            int r3 = r8.f4369d     // Catch: java.lang.Throwable -> L3e
            if (r1 == r3) goto L40
            int r4 = r1 + (-1)
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L3e
            r6 = 13
            if (r5 != r6) goto L40
            goto L41
        L3e:
            r8 = move-exception
            goto Lac
        L40:
            r4 = r1
        L41:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L3e
            int r4 = r4 - r3
            java.nio.charset.Charset r6 = r8.f4367b     // Catch: java.lang.Throwable -> L3e
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L3e
            r5.<init>(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L3e
            int r1 = r1 + 1
            r8.f4369d = r1     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return r5
        L53:
            int r1 = r1 + 1
            goto L25
        L56:
            Fc.b$a r1 = new Fc.b$a     // Catch: java.lang.Throwable -> L3e
            int r2 = r8.f4370e     // Catch: java.lang.Throwable -> L3e
            int r6 = r8.f4369d     // Catch: java.lang.Throwable -> L3e
            int r2 = r2 - r6
            int r2 = r2 + 80
            r1.<init>(r8, r2)     // Catch: java.lang.Throwable -> L3e
        L62:
            byte[] r2 = r8.f4368c     // Catch: java.lang.Throwable -> L3e
            int r6 = r8.f4369d     // Catch: java.lang.Throwable -> L3e
            int r7 = r8.f4370e     // Catch: java.lang.Throwable -> L3e
            int r7 = r7 - r6
            r1.write(r2, r6, r7)     // Catch: java.lang.Throwable -> L3e
            r8.f4370e = r5     // Catch: java.lang.Throwable -> L3e
            byte[] r2 = r8.f4368c     // Catch: java.lang.Throwable -> L3e
            int r6 = r2.length     // Catch: java.lang.Throwable -> L3e
            java.io.FileInputStream r7 = r8.f4366a     // Catch: java.lang.Throwable -> L3e
            int r2 = r7.read(r2, r4, r6)     // Catch: java.lang.Throwable -> L3e
            if (r2 == r5) goto L9e
            r8.f4369d = r4     // Catch: java.lang.Throwable -> L3e
            r8.f4370e = r2     // Catch: java.lang.Throwable -> L3e
            r2 = r4
        L7e:
            int r6 = r8.f4370e     // Catch: java.lang.Throwable -> L3e
            if (r2 == r6) goto L62
            byte[] r6 = r8.f4368c     // Catch: java.lang.Throwable -> L3e
            r7 = r6[r2]     // Catch: java.lang.Throwable -> L3e
            if (r7 != r3) goto L9b
            int r3 = r8.f4369d     // Catch: java.lang.Throwable -> L3e
            if (r2 == r3) goto L91
            int r4 = r2 - r3
            r1.write(r6, r3, r4)     // Catch: java.lang.Throwable -> L3e
        L91:
            int r2 = r2 + 1
            r8.f4369d = r2     // Catch: java.lang.Throwable -> L3e
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return r8
        L9b:
            int r2 = r2 + 1
            goto L7e
        L9e:
            java.io.EOFException r8 = new java.io.EOFException     // Catch: java.lang.Throwable -> L3e
            r8.<init>()     // Catch: java.lang.Throwable -> L3e
            throw r8     // Catch: java.lang.Throwable -> L3e
        La4:
            java.io.IOException r8 = new java.io.IOException     // Catch: java.lang.Throwable -> L3e
            java.lang.String r1 = "LineReader is closed"
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L3e
            throw r8     // Catch: java.lang.Throwable -> L3e
        Lac:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r8
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r2 = this;
            java.io.FileInputStream r0 = r2.f4366a
            monitor-enter(r0)
            byte[] r1 = r2.f4368c     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L12
            r1 = 0
            r2.f4368c = r1     // Catch: java.lang.Throwable -> L10
            java.io.FileInputStream r2 = r2.f4366a     // Catch: java.lang.Throwable -> L10
            r2.close()     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r2 = move-exception
            goto L14
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r2
    }
}
