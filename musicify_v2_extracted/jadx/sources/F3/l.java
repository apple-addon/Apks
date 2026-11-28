package F3;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f3752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f3753b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3755d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3756e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3754c = new byte[1];

    public l(f fVar, n nVar) {
        this.f3752a = fVar;
        this.f3753b = nVar;
    }

    public final void a() throws IOException {
        if (this.f3755d) {
            return;
        }
        this.f3752a.b(this.f3753b);
        this.f3755d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f3756e) {
            return;
        }
        this.f3752a.close();
        this.f3756e = true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = this.f3754c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        m.y(!this.f3756e);
        a();
        int i12 = this.f3752a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        return i12;
    }
}
