package p206Je;

import p195J3.C2521r;

/* JADX INFO: renamed from: Je.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C2875J extends AbstractC2874I {

    /* JADX INFO: renamed from: c */
    public final byte[] f9450c;

    public C2875J(byte[] bArr) {
        bArr.getClass();
        this.f9450c = bArr;
    }

    @Override // p206Je.AbstractC2876K
    /* JADX INFO: renamed from: d */
    public byte mo4716d(int i10) {
        return this.f9450c[i10];
    }

    @Override // p206Je.AbstractC2876K
    /* JADX INFO: renamed from: e */
    public byte mo4717e(int i10) {
        return this.f9450c[i10];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2876K) || mo4718f() != ((AbstractC2876K) obj).mo4718f()) {
            return false;
        }
        if (mo4718f() == 0) {
            return true;
        }
        if (!(obj instanceof C2875J)) {
            return obj.equals(this);
        }
        C2875J c2875j = (C2875J) obj;
        int i10 = this.f9452a;
        int i11 = c2875j.f9452a;
        if (i10 != 0 && i11 != 0 && i10 != i11) {
            return false;
        }
        int iMo4718f = mo4718f();
        if (iMo4718f > c2875j.mo4718f()) {
            throw new IllegalArgumentException("Length too large: " + iMo4718f + mo4718f());
        }
        if (iMo4718f > c2875j.mo4718f()) {
            throw new IllegalArgumentException(C2521r.m4025d(iMo4718f, c2875j.mo4718f(), "Ran off end of other: 0, ", ", "));
        }
        int iMo4720y = mo4720y() + iMo4718f;
        int iMo4720y2 = mo4720y();
        int iMo4720y3 = c2875j.mo4720y();
        while (iMo4720y2 < iMo4720y) {
            if (this.f9450c[iMo4720y2] != c2875j.f9450c[iMo4720y3]) {
                return false;
            }
            iMo4720y2++;
            iMo4720y3++;
        }
        return true;
    }

    @Override // p206Je.AbstractC2876K
    /* JADX INFO: renamed from: f */
    public int mo4718f() {
        return this.f9450c.length;
    }

    @Override // p206Je.AbstractC2876K
    /* JADX INFO: renamed from: g */
    public void mo4719g(int i10, byte[] bArr) {
        System.arraycopy(this.f9450c, 0, bArr, 0, i10);
    }

    @Override // p206Je.AbstractC2876K
    /* JADX INFO: renamed from: n */
    public final int mo4721n(int i10, int i11) {
        int iMo4720y = mo4720y();
        byte[] bArr = C2878M.f9455a;
        for (int i12 = iMo4720y; i12 < iMo4720y + i11; i12++) {
            i10 = (i10 * 31) + this.f9450c[i12];
        }
        return i10;
    }

    @Override // p206Je.AbstractC2876K
    /* JADX INFO: renamed from: q */
    public final C2875J mo4722q() {
        int iM4723r = AbstractC2876K.m4723r(0, 47, mo4718f());
        if (iM4723r == 0) {
            return AbstractC2876K.f9451b;
        }
        return new C2873H(this.f9450c, mo4720y(), iM4723r);
    }

    /* JADX INFO: renamed from: y */
    public int mo4720y() {
        return 0;
    }
}
