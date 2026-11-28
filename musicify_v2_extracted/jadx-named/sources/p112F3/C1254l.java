package p112F3;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: F3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1254l extends InputStream {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1248f f3763a;

    /* JADX INFO: renamed from: b */
    public final C1256n f3764b;

    /* JADX INFO: renamed from: d */
    public boolean f3766d = false;

    /* JADX INFO: renamed from: e */
    public boolean f3767e = false;

    /* JADX INFO: renamed from: c */
    public final byte[] f3765c = new byte[1];

    public C1254l(InterfaceC1248f interfaceC1248f, C1256n c1256n) {
        this.f3763a = interfaceC1248f;
        this.f3764b = c1256n;
    }

    /* JADX INFO: renamed from: a */
    public final void m2175a() throws IOException {
        if (this.f3766d) {
            return;
        }
        this.f3763a.mo2166b(this.f3764b);
        this.f3766d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f3767e) {
            return;
        }
        this.f3763a.close();
        this.f3767e = true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = this.f3765c;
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
        C1255m.m2211y(!this.f3767e);
        m2175a();
        int i12 = this.f3763a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        return i12;
    }
}
