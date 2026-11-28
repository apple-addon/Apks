package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9337e;

    public H(byte[] bArr, int i10, int i11) {
        super(bArr);
        K.r(i10, i10 + i11, bArr.length);
        this.f9336d = i10;
        this.f9337e = i11;
    }

    @Override // Je.J, Je.K
    public final byte d(int i10) {
        int i11 = this.f9337e;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f9338c[this.f9336d + i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(F9.c.a(i10, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(J3.r.d(i10, i11, "Index > length: ", ", "));
    }

    @Override // Je.J, Je.K
    public final byte e(int i10) {
        return this.f9338c[this.f9336d + i10];
    }

    @Override // Je.J, Je.K
    public final int f() {
        return this.f9337e;
    }

    @Override // Je.J, Je.K
    public final void g(int i10, byte[] bArr) {
        System.arraycopy(this.f9338c, this.f9336d, bArr, 0, i10);
    }

    @Override // Je.J
    public final int y() {
        return this.f9336d;
    }
}
