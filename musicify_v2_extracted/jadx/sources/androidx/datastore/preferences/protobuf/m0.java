package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m0 f30728f = new m0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f30730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f30731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30733e;

    public m0() {
        this(0, new int[8], new Object[8], true);
    }

    public final void a(int i10) {
        int[] iArr = this.f30730b;
        if (i10 > iArr.length) {
            int i11 = this.f30729a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f30730b = Arrays.copyOf(iArr, i10);
            this.f30731c = Arrays.copyOf(this.f30731c, i10);
        }
    }

    public final int b() {
        int iH;
        int iJ;
        int iH2;
        int i10 = this.f30732d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f30729a; i12++) {
            int i13 = this.f30730b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f30731c[i12]).getClass();
                    iH2 = AbstractC2838k.h(i14) + 8;
                } else if (i15 == 2) {
                    iH2 = AbstractC2838k.b(i14, (AbstractC2835h) this.f30731c[i12]);
                } else if (i15 == 3) {
                    iH = AbstractC2838k.h(i14) * 2;
                    iJ = ((m0) this.f30731c[i12]).b();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(C2852z.b());
                    }
                    ((Integer) this.f30731c[i12]).getClass();
                    iH2 = AbstractC2838k.h(i14) + 4;
                }
                i11 = iH2 + i11;
            } else {
                long jLongValue = ((Long) this.f30731c[i12]).longValue();
                iH = AbstractC2838k.h(i14);
                iJ = AbstractC2838k.j(jLongValue);
            }
            i11 = iJ + iH + i11;
        }
        this.f30732d = i11;
        return i11;
    }

    public final void c(int i10, Object obj) {
        if (!this.f30733e) {
            throw new UnsupportedOperationException();
        }
        a(this.f30729a + 1);
        int[] iArr = this.f30730b;
        int i11 = this.f30729a;
        iArr[i11] = i10;
        this.f30731c[i11] = obj;
        this.f30729a = i11 + 1;
    }

    public final void d(s0 s0Var) throws IOException {
        if (this.f30729a == 0) {
            return;
        }
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        for (int i10 = 0; i10 < this.f30729a; i10++) {
            int i11 = this.f30730b[i10];
            Object obj = this.f30731c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c2839l.f30725a.F(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c2839l.f30725a.s(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c2839l.a(i12, (AbstractC2835h) obj);
            } else if (i13 == 3) {
                c2839l.getClass();
                AbstractC2838k abstractC2838k = c2839l.f30725a;
                abstractC2838k.C(i12, 3);
                ((m0) obj).d(s0Var);
                abstractC2838k.C(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(C2852z.b());
                }
                c2839l.f30725a.q(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        int i10 = this.f30729a;
        if (i10 == m0Var.f30729a) {
            int[] iArr = this.f30730b;
            int[] iArr2 = m0Var.f30730b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f30731c;
            Object[] objArr2 = m0Var.f30731c;
            int i12 = this.f30729a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f30729a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f30730b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f30731c;
        int i15 = this.f30729a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public m0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f30732d = -1;
        this.f30729a = i10;
        this.f30730b = iArr;
        this.f30731c = objArr;
        this.f30733e = z10;
    }
}
