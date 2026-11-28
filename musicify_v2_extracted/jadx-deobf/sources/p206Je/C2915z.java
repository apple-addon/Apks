package p206Je;

import java.io.Serializable;

/* JADX INFO: renamed from: Je.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2915z extends AbstractC2866A implements Serializable {

    /* JADX INFO: renamed from: b */
    public final byte[] f9493b;

    public C2915z(byte[] bArr) {
        bArr.getClass();
        this.f9493b = bArr;
    }

    @Override // p206Je.AbstractC2866A
    /* JADX INFO: renamed from: a */
    public final int mo4712a() {
        byte[] bArr = this.f9493b;
        int length = bArr.length;
        if (length < 4) {
            throw new IllegalStateException(C2901l.m4735a("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        return ((bArr[3] & 255) << 24) | i10 | (i11 << 8) | (i12 << 16);
    }

    @Override // p206Je.AbstractC2866A
    /* JADX INFO: renamed from: b */
    public final int mo4713b() {
        return this.f9493b.length * 8;
    }

    @Override // p206Je.AbstractC2866A
    /* JADX INFO: renamed from: c */
    public final boolean mo4714c(AbstractC2866A abstractC2866A) {
        int length = abstractC2866A.mo4715d().length;
        byte[] bArr = this.f9493b;
        if (bArr.length != length) {
            return false;
        }
        boolean z10 = true;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            z10 &= bArr[i10] == abstractC2866A.mo4715d()[i10];
        }
        return z10;
    }

    @Override // p206Je.AbstractC2866A
    /* JADX INFO: renamed from: d */
    public final byte[] mo4715d() {
        return this.f9493b;
    }
}
