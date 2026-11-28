package p206Je;

import p118F9.C1357c;
import p195J3.C2521r;

/* JADX INFO: renamed from: Je.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2873H extends C2875J {

    /* JADX INFO: renamed from: d */
    public final int f9448d;

    /* JADX INFO: renamed from: e */
    public final int f9449e;

    public C2873H(byte[] bArr, int i10, int i11) {
        super(bArr);
        AbstractC2876K.m4723r(i10, i10 + i11, bArr.length);
        this.f9448d = i10;
        this.f9449e = i11;
    }

    @Override // p206Je.C2875J, p206Je.AbstractC2876K
    /* JADX INFO: renamed from: d */
    public final byte mo4716d(int i10) {
        int i11 = this.f9449e;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f9450c[this.f9448d + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(C1357c.m2282a(i10, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Index > length: ", ", "));
    }

    @Override // p206Je.C2875J, p206Je.AbstractC2876K
    /* JADX INFO: renamed from: e */
    public final byte mo4717e(int i10) {
        return this.f9450c[this.f9448d + i10];
    }

    @Override // p206Je.C2875J, p206Je.AbstractC2876K
    /* JADX INFO: renamed from: f */
    public final int mo4718f() {
        return this.f9449e;
    }

    @Override // p206Je.C2875J, p206Je.AbstractC2876K
    /* JADX INFO: renamed from: g */
    public final void mo4719g(int i10, byte[] bArr) {
        System.arraycopy(this.f9450c, this.f9448d, bArr, 0, i10);
    }

    @Override // p206Je.C2875J
    /* JADX INFO: renamed from: y */
    public final int mo4720y() {
        return this.f9448d;
    }
}
