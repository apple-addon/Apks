package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends java.io.InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.InputStream f28173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28174b;

    public k(java.io.InputStream r1) {
            r0 = this;
            r0.<init>()
            r0.f28173a = r1
            r1 = 1073741824(0x40000000, float:2.0)
            r0.f28174b = r1
            return
    }

    @Override // java.io.InputStream
    public final int available() {
            r0 = this;
            int r0 = r0.f28174b
            return r0
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            java.io.InputStream r0 = r0.f28173a
            r0.close()
            return
    }

    @Override // java.io.InputStream
    public final int read() {
            r2 = this;
            java.io.InputStream r0 = r2.f28173a
            int r0 = r0.read()
            r1 = -1
            if (r0 != r1) goto Lc
            r1 = 0
            r2.f28174b = r1
        Lc:
            return r0
    }

    @Override // java.io.InputStream
    public final int read(byte[] r2) {
            r1 = this;
            java.io.InputStream r0 = r1.f28173a
            int r2 = r0.read(r2)
            r0 = -1
            if (r2 != r0) goto Lc
            r0 = 0
            r1.f28174b = r0
        Lc:
            return r2
    }

    @Override // java.io.InputStream
    public final int read(byte[] r2, int r3, int r4) {
            r1 = this;
            java.io.InputStream r0 = r1.f28173a
            int r2 = r0.read(r2, r3, r4)
            r3 = -1
            if (r2 != r3) goto Lc
            r3 = 0
            r1.f28174b = r3
        Lc:
            return r2
    }

    @Override // java.io.InputStream
    public final long skip(long r1) {
            r0 = this;
            java.io.InputStream r0 = r0.f28173a
            long r0 = r0.skip(r1)
            return r0
    }
}
