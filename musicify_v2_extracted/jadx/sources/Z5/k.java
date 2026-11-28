package Z5;

import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f28173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28174b = C.BUFFER_FLAG_ENCRYPTED;

    public k(InputStream inputStream) {
        this.f28173a = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f28174b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f28173a.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i10 = this.f28173a.read();
        if (i10 == -1) {
            this.f28174b = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        return this.f28173a.skip(j10);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i10 = this.f28173a.read(bArr);
        if (i10 == -1) {
            this.f28174b = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f28173a.read(bArr, i10, i11);
        if (i12 == -1) {
            this.f28174b = 0;
        }
        return i12;
    }
}
