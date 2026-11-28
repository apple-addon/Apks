package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends java.io.InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.ArrayDeque f57225c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rc.x f57226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.io.IOException f57227b;

    static {
            char[] r0 = p103ed.l.f57242a
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r1 = 0
            r0.<init>(r1)
            p103ed.d.f57225c = r0
            return
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.io.InputStream
    public final int available() throws java.io.IOException {
            r0 = this;
            Rc.x r0 = r0.f57226a
            int r0 = r0.available()
            return r0
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r0 = this;
            Rc.x r0 = r0.f57226a
            r0.close()
            return
    }

    @Override // java.io.InputStream
    public final void mark(int r1) {
            r0 = this;
            Rc.x r0 = r0.f57226a
            r0.mark(r1)
            return
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
            r0 = this;
            Rc.x r0 = r0.f57226a
            r0.getClass()
            r0 = 1
            return r0
    }

    @Override // java.io.InputStream
    public final int read() throws java.io.IOException {
            r1 = this;
            Rc.x r0 = r1.f57226a     // Catch: java.io.IOException -> L7
            int r1 = r0.read()     // Catch: java.io.IOException -> L7
            return r1
        L7:
            r0 = move-exception
            r1.f57227b = r0
            throw r0
    }

    @Override // java.io.InputStream
    public final int read(byte[] r2) throws java.io.IOException {
            r1 = this;
            Rc.x r0 = r1.f57226a     // Catch: java.io.IOException -> L7
            int r1 = r0.read(r2)     // Catch: java.io.IOException -> L7
            return r1
        L7:
            r2 = move-exception
            r1.f57227b = r2
            throw r2
    }

    @Override // java.io.InputStream
    public final int read(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            Rc.x r0 = r1.f57226a     // Catch: java.io.IOException -> L7
            int r1 = r0.read(r2, r3, r4)     // Catch: java.io.IOException -> L7
            return r1
        L7:
            r2 = move-exception
            r1.f57227b = r2
            throw r2
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws java.io.IOException {
            r1 = this;
            monitor-enter(r1)
            Rc.x r0 = r1.f57226a     // Catch: java.lang.Throwable -> L8
            r0.reset()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)
            return
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // java.io.InputStream
    public final long skip(long r2) throws java.io.IOException {
            r1 = this;
            Rc.x r0 = r1.f57226a     // Catch: java.io.IOException -> L7
            long r1 = r0.skip(r2)     // Catch: java.io.IOException -> L7
            return r1
        L7:
            r2 = move-exception
            r1.f57227b = r2
            throw r2
    }
}
