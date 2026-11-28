package Je;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends A implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9381b;

    public z(byte[] bArr) {
        bArr.getClass();
        this.f9381b = bArr;
    }

    @Override // Je.A
    public final int a() {
        byte[] bArr = this.f9381b;
        int length = bArr.length;
        if (length < 4) {
            throw new IllegalStateException(C1509l.a("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        return ((bArr[3] & 255) << 24) | i10 | (i11 << 8) | (i12 << 16);
    }

    @Override // Je.A
    public final int b() {
        return this.f9381b.length * 8;
    }

    @Override // Je.A
    public final boolean c(A a10) {
        int length = a10.d().length;
        byte[] bArr = this.f9381b;
        if (bArr.length != length) {
            return false;
        }
        boolean z10 = true;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            z10 &= bArr[i10] == a10.d()[i10];
        }
        return z10;
    }

    @Override // Je.A
    public final byte[] d() {
        return this.f9381b;
    }
}
