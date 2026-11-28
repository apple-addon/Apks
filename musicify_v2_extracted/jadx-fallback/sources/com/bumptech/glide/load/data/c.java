package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends java.io.OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.FileOutputStream f52430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f52431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lc.g f52432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52433d;

    public c(java.io.FileOutputStream r2, Lc.g r3) {
            r1 = this;
            r1.<init>()
            r1.f52430a = r2
            r1.f52432c = r3
            java.lang.Class<byte[]> r2 = byte[].class
            r0 = 65536(0x10000, float:9.1835E-41)
            java.lang.Object r2 = r3.d(r0, r2)
            byte[] r2 = (byte[]) r2
            r1.f52431b = r2
            return
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r2 = this;
            java.io.FileOutputStream r0 = r2.f52430a
            r2.flush()     // Catch: java.lang.Throwable -> L15
            r0.close()
            byte[] r0 = r2.f52431b
            if (r0 == 0) goto L14
            Lc.g r1 = r2.f52432c
            r1.h(r0)
            r0 = 0
            r2.f52431b = r0
        L14:
            return
        L15:
            r2 = move-exception
            r0.close()
            throw r2
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws java.io.IOException {
            r4 = this;
            int r0 = r4.f52433d
            java.io.FileOutputStream r1 = r4.f52430a
            if (r0 <= 0) goto Le
            byte[] r2 = r4.f52431b
            r3 = 0
            r1.write(r2, r3, r0)
            r4.f52433d = r3
        Le:
            r1.flush()
            return
    }

    @Override // java.io.OutputStream
    public final void write(int r4) throws java.io.IOException {
            r3 = this;
            byte[] r0 = r3.f52431b
            int r1 = r3.f52433d
            int r2 = r1 + 1
            r3.f52433d = r2
            byte r4 = (byte) r4
            r0[r1] = r4
            int r4 = r0.length
            if (r2 != r4) goto L18
            if (r2 <= 0) goto L18
            java.io.FileOutputStream r4 = r3.f52430a
            r1 = 0
            r4.write(r0, r1, r2)
            r3.f52433d = r1
        L18:
            return
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r3) throws java.io.IOException {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            r2.write(r3, r1, r0)
            return
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r8, int r9, int r10) throws java.io.IOException {
            r7 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r10 - r1
            int r3 = r9 + r1
            int r4 = r7.f52433d
            java.io.FileOutputStream r5 = r7.f52430a
            if (r4 != 0) goto L15
            byte[] r6 = r7.f52431b
            int r6 = r6.length
            if (r2 < r6) goto L15
            r5.write(r8, r3, r2)
            return
        L15:
            byte[] r6 = r7.f52431b
            int r6 = r6.length
            int r6 = r6 - r4
            int r2 = java.lang.Math.min(r2, r6)
            byte[] r4 = r7.f52431b
            int r6 = r7.f52433d
            java.lang.System.arraycopy(r8, r3, r4, r6, r2)
            int r3 = r7.f52433d
            int r3 = r3 + r2
            r7.f52433d = r3
            int r1 = r1 + r2
            byte[] r2 = r7.f52431b
            int r4 = r2.length
            if (r3 != r4) goto L36
            if (r3 <= 0) goto L36
            r5.write(r2, r0, r3)
            r7.f52433d = r0
        L36:
            if (r1 < r10) goto L2
            return
    }
}
