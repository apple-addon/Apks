package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends java.io.BufferedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4617a;

    public final void a(java.io.OutputStream r2) {
            r1 = this;
            boolean r0 = r1.f4617a
            F3.m.y(r0)
            r1.out = r2
            r2 = 0
            r1.count = r2
            r1.f4617a = r2
            return
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.f4617a = r0
            r1.flush()     // Catch: java.lang.Throwable -> L8
            r0 = 0
            goto L9
        L8:
            r0 = move-exception
        L9:
            java.io.OutputStream r1 = r1.out     // Catch: java.lang.Throwable -> Lf
            r1.close()     // Catch: java.lang.Throwable -> Lf
            goto L13
        Lf:
            r1 = move-exception
            if (r0 != 0) goto L13
            r0 = r1
        L13:
            if (r0 != 0) goto L16
            return
        L16:
            int r1 = C3.d0.f1720a
            throw r0
    }
}
