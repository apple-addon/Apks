package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends java.io.OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.FileOutputStream f10080a;

    public o0(java.io.FileOutputStream r1) {
            r0 = this;
            r0.<init>()
            r0.f10080a = r1
            return
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            return
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
            r0 = this;
            java.io.FileOutputStream r0 = r0.f10080a
            r0.flush()
            return
    }

    @Override // java.io.OutputStream
    public final void write(int r1) {
            r0 = this;
            java.io.FileOutputStream r0 = r0.f10080a
            r0.write(r1)
            return
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "b"
            kotlin.jvm.internal.l.g(r2, r0)
            java.io.FileOutputStream r1 = r1.f10080a
            r1.write(r2)
            return
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r2, int r3, int r4) {
            r1 = this;
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.l.g(r2, r0)
            java.io.FileOutputStream r1 = r1.f10080a
            r1.write(r2, r3, r4)
            return
    }
}
