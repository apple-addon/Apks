package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class J extends I {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f9338c;

    public J(byte[] bArr) {
        bArr.getClass();
        this.f9338c = bArr;
    }

    @Override // Je.K
    public byte d(int i10) {
        return this.f9338c[i10];
    }

    @Override // Je.K
    public byte e(int i10) {
        return this.f9338c[i10];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof K) || f() != ((K) obj).f()) {
            return false;
        }
        if (f() == 0) {
            return true;
        }
        if (!(obj instanceof J)) {
            return obj.equals(this);
        }
        J j10 = (J) obj;
        int i10 = this.f9340a;
        int i11 = j10.f9340a;
        if (i10 != 0 && i11 != 0 && i10 != i11) {
            return false;
        }
        int iF = f();
        if (iF > j10.f()) {
            throw new IllegalArgumentException("Length too large: " + iF + f());
        }
        if (iF > j10.f()) {
            throw new IllegalArgumentException(J3.r.d(iF, j10.f(), "Ran off end of other: 0, ", ", "));
        }
        int iY = y() + iF;
        int iY2 = y();
        int iY3 = j10.y();
        while (iY2 < iY) {
            if (this.f9338c[iY2] != j10.f9338c[iY3]) {
                return false;
            }
            iY2++;
            iY3++;
        }
        return true;
    }

    @Override // Je.K
    public int f() {
        return this.f9338c.length;
    }

    @Override // Je.K
    public void g(int i10, byte[] bArr) {
        System.arraycopy(this.f9338c, 0, bArr, 0, i10);
    }

    @Override // Je.K
    public final int n(int i10, int i11) {
        int iY = y();
        byte[] bArr = M.f9343a;
        for (int i12 = iY; i12 < iY + i11; i12++) {
            i10 = (i10 * 31) + this.f9338c[i12];
        }
        return i10;
    }

    @Override // Je.K
    public final J q() {
        int iR = K.r(0, 47, f());
        if (iR == 0) {
            return K.f9339b;
        }
        return new H(this.f9338c, y(), iR);
    }

    public int y() {
        return 0;
    }
}
