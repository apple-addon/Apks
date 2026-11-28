package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4763f2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4763f2 f54101f = new C4763f2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f54103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f54104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54106e;

    public C4763f2(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f54105d = -1;
        this.f54102a = i10;
        this.f54103b = iArr;
        this.f54104c = objArr;
        this.f54106e = z10;
    }

    public static C4763f2 b() {
        return new C4763f2(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iV;
        int iW;
        int iV2;
        int i10 = this.f54105d;
        if (i10 != -1) {
            return i10;
        }
        int iA = 0;
        for (int i11 = 0; i11 < this.f54102a; i11++) {
            int i12 = this.f54103b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 == 2) {
                        int i15 = i13 << 3;
                        U0 u9 = (U0) this.f54104c[i11];
                        int iV3 = W0.v(i15);
                        int iF = u9.f();
                        iA = A.b.a(iF, iF, iV3, iA);
                    } else if (i14 == 3) {
                        int iV4 = W0.v(i13 << 3);
                        iV = iV4 + iV4;
                        iW = ((C4763f2) this.f54104c[i11]).a();
                    } else {
                        if (i14 != 5) {
                            throw new IllegalStateException(new A1());
                        }
                        ((Integer) this.f54104c[i11]).getClass();
                        iV2 = W0.v(i13 << 3) + 4;
                    }
                } else {
                    ((Long) this.f54104c[i11]).getClass();
                    iV2 = W0.v(i13 << 3) + 8;
                }
                iA = iV2 + iA;
            } else {
                int i16 = i13 << 3;
                long jLongValue = ((Long) this.f54104c[i11]).longValue();
                iV = W0.v(i16);
                iW = W0.w(jLongValue);
            }
            iA = iW + iV + iA;
        }
        this.f54105d = iA;
        return iA;
    }

    public final void c(int i10, Object obj) {
        if (!this.f54106e) {
            throw new UnsupportedOperationException();
        }
        e(this.f54102a + 1);
        int[] iArr = this.f54103b;
        int i11 = this.f54102a;
        iArr[i11] = i10;
        this.f54104c[i11] = obj;
        this.f54102a = i11 + 1;
    }

    public final void d(Y0 y10) throws IOException {
        if (this.f54102a != 0) {
            for (int i10 = 0; i10 < this.f54102a; i10++) {
                int i11 = this.f54103b[i10];
                Object obj = this.f54104c[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                W0 w10 = y10.f54059a;
                if (i13 == 0) {
                    w10.t(i12, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    w10.j(i12, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    w10.f(i12, (U0) obj);
                } else if (i13 == 3) {
                    w10.q(i12, 3);
                    ((C4763f2) obj).d(y10);
                    w10.q(i12, 4);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(new A1());
                    }
                    w10.h(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i10) {
        int[] iArr = this.f54103b;
        if (i10 > iArr.length) {
            int i11 = this.f54102a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f54103b = Arrays.copyOf(iArr, i10);
            this.f54104c = Arrays.copyOf(this.f54104c, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4763f2)) {
            return false;
        }
        C4763f2 c4763f2 = (C4763f2) obj;
        int i10 = this.f54102a;
        if (i10 == c4763f2.f54102a) {
            int[] iArr = this.f54103b;
            int[] iArr2 = c4763f2.f54103b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f54104c;
            Object[] objArr2 = c4763f2.f54104c;
            int i12 = this.f54102a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f54102a;
        int i11 = i10 + 527;
        int[] iArr = this.f54103b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int iA = H4.b.a(i11, 31, i12, 31);
        Object[] objArr = this.f54104c;
        int i14 = this.f54102a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return iA + iHashCode;
    }

    public C4763f2() {
        this(0, new int[8], new Object[8], true);
    }
}
