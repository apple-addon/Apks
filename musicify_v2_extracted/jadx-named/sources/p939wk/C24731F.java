package p939wk;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p088E0.C0938x;
import p122Fd.C1417d;
import p195J3.C2495e;
import p195J3.C2519q;
import p195J3.C2521r;

/* JADX INFO: renamed from: wk.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24731F extends C24745i {

    /* JADX INFO: renamed from: e */
    public final transient byte[][] f84234e;

    /* JADX INFO: renamed from: f */
    public final transient int[] f84235f;

    public C24731F(byte[][] bArr, int[] iArr) {
        super(C24745i.f84261d.f84262a);
        this.f84234e = bArr;
        this.f84235f = iArr;
    }

    private final Object writeReplace() {
        return m30757D();
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: B */
    public final void mo30755B(C24742f buffer, int i10) {
        C19981l.m26525g(buffer, "buffer");
        int iM2449n = C1417d.m2449n(this, 0);
        int i11 = 0;
        while (i11 < i10) {
            int[] iArr = this.f84235f;
            int i12 = iM2449n == 0 ? 0 : iArr[iM2449n - 1];
            int i13 = iArr[iM2449n] - i12;
            byte[][] bArr = this.f84234e;
            int i14 = iArr[bArr.length + iM2449n];
            int iMin = Math.min(i10, i13 + i12) - i11;
            int i15 = (i11 - i12) + i14;
            C24729D c24729d = new C24729D(bArr[iM2449n], i15, i15 + iMin, true);
            C24729D c24729d2 = buffer.f84258a;
            if (c24729d2 == null) {
                c24729d.f84230g = c24729d;
                c24729d.f84229f = c24729d;
                buffer.f84258a = c24729d;
            } else {
                C24729D c24729d3 = c24729d2.f84230g;
                C19981l.m26522d(c24729d3);
                c24729d3.m30750b(c24729d);
            }
            i11 += iMin;
            iM2449n++;
        }
        buffer.f84259b += (long) i10;
    }

    /* JADX INFO: renamed from: C */
    public final byte[] m30756C() {
        byte[] bArr = new byte[mo30760n()];
        byte[][] bArr2 = this.f84234e;
        int length = bArr2.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.f84235f;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            int i15 = i14 - i11;
            C20236f0.m26726h(i12, bArr2[i10], i13, bArr, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: D */
    public final C24745i m30757D() {
        return new C24745i(m30756C());
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: a */
    public final String mo30758a() {
        throw null;
    }

    @Override // p939wk.C24745i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C24745i) {
            C24745i c24745i = (C24745i) obj;
            if (c24745i.mo30760n() == mo30760n() && mo30767w(0, c24745i, mo30760n())) {
                return true;
            }
        }
        return false;
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: g */
    public final C24745i mo30759g(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f84234e;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr = this.f84235f;
            int i12 = iArr[length + i10];
            int i13 = iArr[i10];
            messageDigest.update(bArr[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        C19981l.m26522d(bArrDigest);
        return new C24745i(bArrDigest);
    }

    @Override // p939wk.C24745i
    public final int hashCode() {
        int i10 = this.f84263b;
        if (i10 != 0) {
            return i10;
        }
        byte[][] bArr = this.f84234e;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            int[] iArr = this.f84235f;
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
        this.f84263b = i12;
        return i12;
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: n */
    public final int mo30760n() {
        return this.f84235f[this.f84234e.length - 1];
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: o */
    public final String mo30761o() {
        return m30757D().mo30761o();
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: p */
    public final int mo30762p(int i10, byte[] other) {
        C19981l.m26525g(other, "other");
        return m30757D().mo30762p(i10, other);
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: r */
    public final byte[] mo30763r() {
        return m30756C();
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: s */
    public final byte mo30764s(int i10) {
        byte[][] bArr = this.f84234e;
        int length = bArr.length - 1;
        int[] iArr = this.f84235f;
        C0938x.m1638l(iArr[length], i10, 1L);
        int iM2449n = C1417d.m2449n(this, i10);
        return bArr[iM2449n][(i10 - (iM2449n == 0 ? 0 : iArr[iM2449n - 1])) + iArr[bArr.length + iM2449n]];
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: t */
    public final int mo30765t(byte[] other) {
        C19981l.m26525g(other, "other");
        return m30757D().mo30765t(other);
    }

    @Override // p939wk.C24745i
    public final String toString() {
        return m30757D().toString();
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: v */
    public final boolean mo30766v(int i10, int i11, int i12, byte[] other) {
        C19981l.m26525g(other, "other");
        if (i10 < 0 || i10 > mo30760n() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iM2449n = C1417d.m2449n(this, i10);
        while (i10 < i13) {
            int[] iArr = this.f84235f;
            int i14 = iM2449n == 0 ? 0 : iArr[iM2449n - 1];
            int i15 = iArr[iM2449n] - i14;
            byte[][] bArr = this.f84234e;
            int i16 = iArr[bArr.length + iM2449n];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!C0938x.m1637k((i10 - i14) + i16, bArr[iM2449n], i11, other, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iM2449n++;
        }
        return true;
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: w */
    public final boolean mo30767w(int i10, C24745i other, int i11) {
        C19981l.m26525g(other, "other");
        if (i10 >= 0 && i10 <= mo30760n() - i11) {
            int i12 = i11 + i10;
            int iM2449n = C1417d.m2449n(this, i10);
            int i13 = 0;
            while (i10 < i12) {
                int[] iArr = this.f84235f;
                int i14 = iM2449n == 0 ? 0 : iArr[iM2449n - 1];
                int i15 = iArr[iM2449n] - i14;
                byte[][] bArr = this.f84234e;
                int i16 = iArr[bArr.length + iM2449n];
                int iMin = Math.min(i12, i15 + i14) - i10;
                if (other.mo30766v(i13, (i10 - i14) + i16, iMin, bArr[iM2449n])) {
                    i13 += iMin;
                    i10 += iMin;
                    iM2449n++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: x */
    public final C24745i mo30768x(int i10, int i11) {
        if (i11 == -1234567890) {
            i11 = mo30760n();
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "beginIndex=", " < 0").toString());
        }
        if (i11 > mo30760n()) {
            StringBuilder sbM3981c = C2495e.m3981c(i11, "endIndex=", " > length(");
            sbM3981c.append(mo30760n());
            sbM3981c.append(')');
            throw new IllegalArgumentException(sbM3981c.toString().toString());
        }
        int i12 = i11 - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(C2521r.m4025d(i11, i10, "endIndex=", " < beginIndex=").toString());
        }
        if (i10 == 0 && i11 == mo30760n()) {
            return this;
        }
        if (i10 == i11) {
            return C24745i.f84261d;
        }
        int iM2449n = C1417d.m2449n(this, i10);
        int iM2449n2 = C1417d.m2449n(this, i11 - 1);
        byte[][] bArr = this.f84234e;
        byte[][] bArr2 = (byte[][]) C20236f0.m26732n(bArr, iM2449n, iM2449n2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f84235f;
        if (iM2449n <= iM2449n2) {
            int i13 = iM2449n;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(iArr2[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr2.length] = iArr2[bArr.length + i13];
                if (i13 == iM2449n2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iM2449n != 0 ? iArr2[iM2449n - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i10 - i16) + iArr[length];
        return new C24731F(bArr2, iArr);
    }

    @Override // p939wk.C24745i
    /* JADX INFO: renamed from: z */
    public final C24745i mo30769z() {
        return m30757D().mo30769z();
    }
}
