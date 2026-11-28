package p103ed;

import H.C1151a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f57223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57224b;

    public c(InputStream inputStream, long j10) {
        super(inputStream);
        this.f57223a = j10;
    }

    public final void a(int i10) throws IOException {
        if (i10 >= 0) {
            this.f57224b += i10;
            return;
        }
        long j10 = this.f57224b;
        long j11 = this.f57223a;
        if (j11 - j10 <= 0) {
            return;
        }
        StringBuilder sbG = C1151a.g(j11, "Failed to read all expected data, expected: ", ", but read: ");
        sbG.append(this.f57224b);
        throw new IOException(sbG.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() throws IOException {
        return (int) Math.max(this.f57223a - ((long) this.f57224b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() throws IOException {
        int i10;
        i10 = super.read();
        a(i10 >= 0 ? 1 : -1);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        i12 = super.read(bArr, i10, i11);
        a(i12);
        return i12;
    }
}
