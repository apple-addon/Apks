package p249Lg;

import java.io.OutputStream;

/* JADX INFO: renamed from: Lg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3534b extends OutputStream {

    /* JADX INFO: renamed from: a */
    public long f11874a;

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f11874a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f11874a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 >= 0 && i10 <= bArr.length && i11 >= 0 && (i12 = i10 + i11) <= bArr.length && i12 >= 0) {
            this.f11874a += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
