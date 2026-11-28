package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends java.io.FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f57223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57224b;

    public c(java.io.InputStream r1, long r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f57223a = r2
            return
    }

    public final void a(int r7) throws java.io.IOException {
            r6 = this;
            if (r7 < 0) goto L8
            int r0 = r6.f57224b
            int r0 = r0 + r7
            r6.f57224b = r0
            return
        L8:
            int r7 = r6.f57224b
            long r0 = (long) r7
            long r2 = r6.f57223a
            long r0 = r2 - r0
            r4 = 0
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 > 0) goto L16
            return
        L16:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "Failed to read all expected data, expected: "
            java.lang.String r1 = ", but read: "
            java.lang.StringBuilder r0 = H.C1151a.g(r2, r0, r1)
            int r6 = r6.f57224b
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() throws java.io.IOException {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f57223a     // Catch: java.lang.Throwable -> L15
            int r2 = r4.f57224b     // Catch: java.lang.Throwable -> L15
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L15
            long r0 = r0 - r2
            java.io.InputStream r2 = r4.in     // Catch: java.lang.Throwable -> L15
            int r2 = r2.available()     // Catch: java.lang.Throwable -> L15
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L15
            long r0 = java.lang.Math.max(r0, r2)     // Catch: java.lang.Throwable -> L15
            int r0 = (int) r0
            monitor-exit(r4)
            return r0
        L15:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L15
            throw r0
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() throws java.io.IOException {
            r2 = this;
            monitor-enter(r2)
            int r0 = super.read()     // Catch: java.lang.Throwable -> Lf
            if (r0 < 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = -1
        La:
            r2.a(r1)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)
            return r0
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r3) throws java.io.IOException {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            int r2 = r2.read(r3, r1, r0)
            return r2
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] r1, int r2, int r3) throws java.io.IOException {
            r0 = this;
            monitor-enter(r0)
            int r1 = super.read(r1, r2, r3)     // Catch: java.lang.Throwable -> La
            r0.a(r1)     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)
            return r1
        La:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            throw r1
    }
}
