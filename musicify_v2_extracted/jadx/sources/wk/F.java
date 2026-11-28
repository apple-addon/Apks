package wk;

import J3.C1334e;
import J3.C1358q;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends C6719i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient byte[][] f82390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int[] f82391f;

    public F(byte[][] bArr, int[] iArr) {
        super(C6719i.f82416d.f82417a);
        this.f82390e = bArr;
        this.f82391f = iArr;
    }

    private final Object writeReplace() {
        return D();
    }

    @Override // wk.C6719i
    public final void B(C6716f buffer, int i10) {
        kotlin.jvm.internal.l.g(buffer, "buffer");
        int iN = Fd.d.n(this, 0);
        int i11 = 0;
        while (i11 < i10) {
            int[] iArr = this.f82391f;
            int i12 = iN == 0 ? 0 : iArr[iN - 1];
            int i13 = iArr[iN] - i12;
            byte[][] bArr = this.f82390e;
            int i14 = iArr[bArr.length + iN];
            int iMin = Math.min(i10, i13 + i12) - i11;
            int i15 = (i11 - i12) + i14;
            D d10 = new D(bArr[iN], i15, i15 + iMin, true);
            D d11 = buffer.f82413a;
            if (d11 == null) {
                d10.f82386g = d10;
                d10.f82385f = d10;
                buffer.f82413a = d10;
            } else {
                D d12 = d11.f82386g;
                kotlin.jvm.internal.l.d(d12);
                d12.b(d10);
            }
            i11 += iMin;
            iN++;
        }
        buffer.f82414b += (long) i10;
    }

    public final byte[] C() {
        byte[] bArr = new byte[n()];
        byte[][] bArr2 = this.f82390e;
        int length = bArr2.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.f82391f;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            int i15 = i14 - i11;
            C5335f0.h(i12, bArr2[i10], i13, bArr, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    public final C6719i D() {
        return new C6719i(C());
    }

    @Override // wk.C6719i
    public final String a() {
        throw null;
    }

    @Override // wk.C6719i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6719i) {
            C6719i c6719i = (C6719i) obj;
            if (c6719i.n() == n() && w(0, c6719i, n())) {
                return true;
            }
        }
        return false;
    }

    @Override // wk.C6719i
    public final C6719i g(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f82390e;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr = this.f82391f;
            int i12 = iArr[length + i10];
            int i13 = iArr[i10];
            messageDigest.update(bArr[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.l.d(bArrDigest);
        return new C6719i(bArrDigest);
    }

    @Override // wk.C6719i
    public final int hashCode() {
        int i10 = this.f82418b;
        if (i10 != 0) {
            return i10;
        }
        byte[][] bArr = this.f82390e;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            int[] iArr = this.f82391f;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            byte[] bArr2 = bArr[i11];
            int i16 = (i15 - i13) + i14;
            while (i14 < i16) {
                i12 = (i12 * 31) + bArr2[i14];
                i14++;
            }
            i11++;
            i13 = i15;
        }
        this.f82418b = i12;
        return i12;
    }

    @Override // wk.C6719i
    public final int n() {
        return this.f82391f[this.f82390e.length - 1];
    }

    @Override // wk.C6719i
    public final String o() {
        return D().o();
    }

    @Override // wk.C6719i
    public final int p(int i10, byte[] other) {
        kotlin.jvm.internal.l.g(other, "other");
        return D().p(i10, other);
    }

    @Override // wk.C6719i
    public final byte[] r() {
        return C();
    }

    @Override // wk.C6719i
    public final byte s(int i10) {
        byte[][] bArr = this.f82390e;
        int length = bArr.length - 1;
        int[] iArr = this.f82391f;
        E0.x.l(iArr[length], i10, 1L);
        int iN = Fd.d.n(this, i10);
        return bArr[iN][(i10 - (iN == 0 ? 0 : iArr[iN - 1])) + iArr[bArr.length + iN]];
    }

    @Override // wk.C6719i
    public final int t(byte[] other) {
        kotlin.jvm.internal.l.g(other, "other");
        return D().t(other);
    }

    @Override // wk.C6719i
    public final String toString() {
        return D().toString();
    }

    @Override // wk.C6719i
    public final boolean v(int i10, int i11, int i12, byte[] other) {
        kotlin.jvm.internal.l.g(other, "other");
        if (i10 < 0 || i10 > n() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iN = Fd.d.n(this, i10);
        while (i10 < i13) {
            int[] iArr = this.f82391f;
            int i14 = iN == 0 ? 0 : iArr[iN - 1];
            int i15 = iArr[iN] - i14;
            byte[][] bArr = this.f82390e;
            int i16 = iArr[bArr.length + iN];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!E0.x.k((i10 - i14) + i16, bArr[iN], i11, other, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iN++;
        }
        return true;
    }

    @Override // wk.C6719i
    public final boolean w(int i10, C6719i other, int i11) {
        kotlin.jvm.internal.l.g(other, "other");
        if (i10 >= 0 && i10 <= n() - i11) {
            int i12 = i11 + i10;
            int iN = Fd.d.n(this, i10);
            int i13 = 0;
            while (i10 < i12) {
                int[] iArr = this.f82391f;
                int i14 = iN == 0 ? 0 : iArr[iN - 1];
                int i15 = iArr[iN] - i14;
                byte[][] bArr = this.f82390e;
                int i16 = iArr[bArr.length + iN];
                int iMin = Math.min(i12, i15 + i14) - i10;
                if (other.v(i13, (i10 - i14) + i16, iMin, bArr[iN])) {
                    i13 += iMin;
                    i10 += iMin;
                    iN++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // wk.C6719i
    public final C6719i x(int i10, int i11) {
        if (i11 == -1234567890) {
            i11 = n();
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "beginIndex=", " < 0").toString());
        }
        if (i11 > n()) {
            StringBuilder sbC = C1334e.c(i11, "endIndex=", " > length(");
            sbC.append(n());
            sbC.append(')');
            throw new IllegalArgumentException(sbC.toString().toString());
        }
        int i12 = i11 - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(J3.r.d(i11, i10, "endIndex=", " < beginIndex=").toString());
        }
        if (i10 == 0 && i11 == n()) {
            return this;
        }
        if (i10 == i11) {
            return C6719i.f82416d;
        }
        int iN = Fd.d.n(this, i10);
        int iN2 = Fd.d.n(this, i11 - 1);
        byte[][] bArr = this.f82390e;
        byte[][] bArr2 = (byte[][]) C5335f0.n(bArr, iN, iN2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f82391f;
        if (iN <= iN2) {
            int i13 = iN;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(iArr2[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr2.length] = iArr2[bArr.length + i13];
                if (i13 == iN2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iN != 0 ? iArr2[iN - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i10 - i16) + iArr[length];
        return new F(bArr2, iArr);
    }

    @Override // wk.C6719i
    public final C6719i z() {
        return D().z();
    }
}
