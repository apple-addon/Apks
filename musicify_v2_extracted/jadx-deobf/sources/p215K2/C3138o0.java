package p215K2;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: K2.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3138o0 extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final FileOutputStream f10193a;

    public C3138o0(FileOutputStream fileOutputStream) {
        this.f10193a = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f10193a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        this.f10193a.write(i10);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] b10) throws IOException {
        C19981l.m26525g(b10, "b");
        this.f10193a.write(b10);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bytes, int i10, int i11) throws IOException {
        C19981l.m26525g(bytes, "bytes");
        this.f10193a.write(bytes, i10, i11);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
