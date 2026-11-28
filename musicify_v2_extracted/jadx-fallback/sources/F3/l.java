package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends java.io.InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f f3752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.n f3753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3756e;

    public l(F3.f r2, F3.n r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f3755d = r0
            r1.f3756e = r0
            r1.f3752a = r2
            r1.f3753b = r3
            r2 = 1
            byte[] r2 = new byte[r2]
            r1.f3754c = r2
            return
    }

    public final void a() throws java.io.IOException {
            r2 = this;
            boolean r0 = r2.f3755d
            if (r0 != 0) goto Le
            F3.f r0 = r2.f3752a
            F3.n r1 = r2.f3753b
            r0.b(r1)
            r0 = 1
            r2.f3755d = r0
        Le:
            return
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.f3756e
            if (r0 != 0) goto Lc
            F3.f r0 = r1.f3752a
            r0.close()
            r0 = 1
            r1.f3756e = r0
        Lc:
            return
    }

    @Override // java.io.InputStream
    public final int read() throws java.io.IOException {
            r3 = this;
            byte[] r0 = r3.f3754c
            int r1 = r0.length
            r2 = 0
            int r3 = r3.read(r0, r2, r1)
            r1 = -1
            if (r3 != r1) goto Lc
            return r1
        Lc:
            r3 = r0[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            return r3
    }

    @Override // java.io.InputStream
    public final int read(byte[] r3) throws java.io.IOException {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            int r2 = r2.read(r3, r1, r0)
            return r2
    }

    @Override // java.io.InputStream
    public final int read(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.f3756e
            r0 = r0 ^ 1
            F3.m.y(r0)
            r1.a()
            F3.f r1 = r1.f3752a
            int r1 = r1.read(r2, r3, r4)
            r2 = -1
            if (r1 != r2) goto L14
            return r2
        L14:
            return r1
    }
}
