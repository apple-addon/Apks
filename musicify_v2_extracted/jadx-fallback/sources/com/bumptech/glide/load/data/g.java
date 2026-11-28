package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends java.io.FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f52437c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f52438d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f52439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f52440b;

    static {
            r0 = 29
            byte[] r0 = new byte[r0]
            r0 = {x000e: FILL_ARRAY_DATA , data: [-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0} // fill-array
            com.bumptech.glide.load.data.g.f52437c = r0
            r0 = 31
            com.bumptech.glide.load.data.g.f52438d = r0
            return
    }

    public g(int r1, java.io.InputStream r2) {
            r0 = this;
            r0.<init>(r2)
            r2 = -1
            if (r1 < r2) goto Le
            r2 = 8
            if (r1 > r2) goto Le
            byte r1 = (byte) r1
            r0.f52439a = r1
            return
        Le:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot add invalid orientation: "
            java.lang.String r1 = F9.c.a(r1, r2)
            r0.<init>(r1)
            throw r0
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws java.io.IOException {
            r3 = this;
            int r0 = r3.f52440b
            r1 = 2
            if (r0 < r1) goto L17
            int r2 = com.bumptech.glide.load.data.g.f52438d
            if (r0 <= r2) goto La
            goto L17
        La:
            if (r0 != r2) goto Lf
            byte r0 = r3.f52439a
            goto L1b
        Lf:
            byte[] r2 = com.bumptech.glide.load.data.g.f52437c
            int r0 = r0 - r1
            r0 = r2[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            goto L1b
        L17:
            int r0 = super.read()
        L1b:
            r1 = -1
            if (r0 == r1) goto L24
            int r1 = r3.f52440b
            int r1 = r1 + 1
            r3.f52440b = r1
        L24:
            return r0
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r4, int r5, int r6) throws java.io.IOException {
            r3 = this;
            int r0 = r3.f52440b
            int r1 = com.bumptech.glide.load.data.g.f52438d
            if (r0 <= r1) goto Lb
            int r4 = super.read(r4, r5, r6)
            goto L2a
        Lb:
            if (r0 != r1) goto L13
            byte r6 = r3.f52439a
            r4[r5] = r6
            r4 = 1
            goto L2a
        L13:
            r2 = 2
            if (r0 >= r2) goto L1c
            int r2 = r2 - r0
            int r4 = super.read(r4, r5, r2)
            goto L2a
        L1c:
            int r1 = r1 - r0
            int r6 = java.lang.Math.min(r1, r6)
            byte[] r0 = com.bumptech.glide.load.data.g.f52437c
            int r1 = r3.f52440b
            int r1 = r1 - r2
            java.lang.System.arraycopy(r0, r1, r4, r5, r6)
            r4 = r6
        L2a:
            if (r4 <= 0) goto L31
            int r5 = r3.f52440b
            int r5 = r5 + r4
            r3.f52440b = r5
        L31:
            return r4
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws java.io.IOException {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long r3) throws java.io.IOException {
            r2 = this;
            long r3 = super.skip(r3)
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L11
            int r0 = r2.f52440b
            long r0 = (long) r0
            long r0 = r0 + r3
            int r0 = (int) r0
            r2.f52440b = r0
        L11:
            return r3
    }
}
