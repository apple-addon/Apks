package p103ed;

import Rc.x;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayDeque f57225c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f57226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f57227b;

    static {
        char[] cArr = l.f57242a;
        f57225c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.f57226a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f57226a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i10) {
        this.f57226a.mark(i10);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f57226a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f57226a.read();
        } catch (IOException e10) {
            this.f57227b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        this.f57226a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        try {
            return this.f57226a.skip(j10);
        } catch (IOException e10) {
            this.f57227b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f57226a.read(bArr);
        } catch (IOException e10) {
            this.f57227b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f57226a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f57227b = e10;
            throw e10;
        }
    }
}
