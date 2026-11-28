package p622ed;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: ed.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18277j extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public int f58755a;

    public C18277j(C18271d c18271d) {
        super(c18271d);
        this.f58755a = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: a */
    public final long m24286a(long j10) {
        int i10 = this.f58755a;
        if (i10 == 0) {
            return -1L;
        }
        return (i10 == Integer.MIN_VALUE || j10 <= ((long) i10)) ? j10 : i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        int i10 = this.f58755a;
        return i10 == Integer.MIN_VALUE ? super.available() : Math.min(i10, super.available());
    }

    /* JADX INFO: renamed from: b */
    public final void m24287b(long j10) {
        int i10 = this.f58755a;
        if (i10 == Integer.MIN_VALUE || j10 == -1) {
            return;
        }
        this.f58755a = (int) (((long) i10) - j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i10) {
        super.mark(i10);
        this.f58755a = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (m24286a(1L) == -1) {
            return -1;
        }
        int i10 = super.read();
        m24287b(1L);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        super.reset();
        this.f58755a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) throws IOException {
        long jM24286a = m24286a(j10);
        if (jM24286a == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM24286a);
        m24287b(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int iM24286a = (int) m24286a(i11);
        if (iM24286a == -1) {
            return -1;
        }
        int i12 = super.read(bArr, i10, iM24286a);
        m24287b(i12);
        return i12;
    }
}
