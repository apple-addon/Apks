package p622ed;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import p369Rc.C5109x;

/* JADX INFO: renamed from: ed.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18271d extends InputStream {

    /* JADX INFO: renamed from: c */
    public static final ArrayDeque f58742c;

    /* JADX INFO: renamed from: a */
    public C5109x f58743a;

    /* JADX INFO: renamed from: b */
    public IOException f58744b;

    static {
        char[] cArr = C18279l.f58759a;
        f58742c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.f58743a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f58743a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i10) {
        this.f58743a.mark(i10);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f58743a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f58743a.read();
        } catch (IOException e10) {
            this.f58744b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        this.f58743a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        try {
            return this.f58743a.skip(j10);
        } catch (IOException e10) {
            this.f58744b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f58743a.read(bArr);
        } catch (IOException e10) {
            this.f58744b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f58743a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f58744b = e10;
            throw e10;
        }
    }
}
