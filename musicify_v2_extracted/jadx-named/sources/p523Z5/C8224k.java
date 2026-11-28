package p523Z5;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: Z5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8224k extends InputStream {

    /* JADX INFO: renamed from: a */
    public final InputStream f28571a;

    /* JADX INFO: renamed from: b */
    public int f28572b = C16311C.BUFFER_FLAG_ENCRYPTED;

    public C8224k(InputStream inputStream) {
        this.f28571a = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f28572b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f28571a.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i10 = this.f28571a.read();
        if (i10 == -1) {
            this.f28572b = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        return this.f28571a.skip(j10);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i10 = this.f28571a.read(bArr);
        if (i10 == -1) {
            this.f28572b = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f28571a.read(bArr, i10, i11);
        if (i12 == -1) {
            this.f28572b = 0;
        }
        return i12;
    }
}
