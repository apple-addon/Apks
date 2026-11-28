package p622ed;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p150H.C1787a;

/* JADX INFO: renamed from: ed.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18270c extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final long f58740a;

    /* JADX INFO: renamed from: b */
    public int f58741b;

    public C18270c(InputStream inputStream, long j10) {
        super(inputStream);
        this.f58740a = j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m24282a(int i10) throws IOException {
        if (i10 >= 0) {
            this.f58741b += i10;
            return;
        }
        long j10 = this.f58741b;
        long j11 = this.f58740a;
        if (j11 - j10 <= 0) {
            return;
        }
        StringBuilder sbM3021g = C1787a.m3021g(j11, "Failed to read all expected data, expected: ", ", but read: ");
        sbM3021g.append(this.f58741b);
        throw new IOException(sbM3021g.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() throws IOException {
        return (int) Math.max(this.f58740a - ((long) this.f58741b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() throws IOException {
        int i10;
        i10 = super.read();
        m24282a(i10 >= 0 ? 1 : -1);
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
        m24282a(i12);
        return i12;
    }
}
