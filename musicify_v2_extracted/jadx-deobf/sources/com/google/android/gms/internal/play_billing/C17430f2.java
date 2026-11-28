package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;
import p000A.C0001b;
import p155H4.C1894b;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17430f2 {

    /* JADX INFO: renamed from: f */
    public static final C17430f2 f55546f = new C17430f2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f55547a;

    /* JADX INFO: renamed from: b */
    public int[] f55548b;

    /* JADX INFO: renamed from: c */
    public Object[] f55549c;

    /* JADX INFO: renamed from: d */
    public int f55550d;

    /* JADX INFO: renamed from: e */
    public boolean f55551e;

    public C17430f2(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f55550d = -1;
        this.f55547a = i10;
        this.f55548b = iArr;
        this.f55549c = objArr;
        this.f55551e = z10;
    }

    /* JADX INFO: renamed from: b */
    public static C17430f2 m22051b() {
        return new C17430f2(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final int m22052a() {
        int iM21965v;
        int iM21966w;
        int iM21965v2;
        int i10 = this.f55550d;
        if (i10 != -1) {
            return i10;
        }
        int iM1a = 0;
        for (int i11 = 0; i11 < this.f55547a; i11++) {
            int i12 = this.f55548b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 == 2) {
                        int i15 = i13 << 3;
                        AbstractC17379U0 abstractC17379U0 = (AbstractC17379U0) this.f55549c[i11];
                        int iM21965v3 = C17387W0.m21965v(i15);
                        int iMo21926f = abstractC17379U0.mo21926f();
                        iM1a = C0001b.m1a(iMo21926f, iMo21926f, iM21965v3, iM1a);
                    } else if (i14 == 3) {
                        int iM21965v4 = C17387W0.m21965v(i13 << 3);
                        iM21965v = iM21965v4 + iM21965v4;
                        iM21966w = ((C17430f2) this.f55549c[i11]).m22052a();
                    } else {
                        if (i14 != 5) {
                            throw new IllegalStateException(new C17301A1());
                        }
                        ((Integer) this.f55549c[i11]).getClass();
                        iM21965v2 = C17387W0.m21965v(i13 << 3) + 4;
                    }
                } else {
                    ((Long) this.f55549c[i11]).getClass();
                    iM21965v2 = C17387W0.m21965v(i13 << 3) + 8;
                }
                iM1a = iM21965v2 + iM1a;
            } else {
                int i16 = i13 << 3;
                long jLongValue = ((Long) this.f55549c[i11]).longValue();
                iM21965v = C17387W0.m21965v(i16);
                iM21966w = C17387W0.m21966w(jLongValue);
            }
            iM1a = iM21966w + iM21965v + iM1a;
        }
        this.f55550d = iM1a;
        return iM1a;
    }

    /* JADX INFO: renamed from: c */
    public final void m22053c(int i10, Object obj) {
        if (!this.f55551e) {
            throw new UnsupportedOperationException();
        }
        m22055e(this.f55547a + 1);
        int[] iArr = this.f55548b;
        int i11 = this.f55547a;
        iArr[i11] = i10;
        this.f55549c[i11] = obj;
        this.f55547a = i11 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m22054d(C17395Y0 c17395y0) throws IOException {
        if (this.f55547a != 0) {
            for (int i10 = 0; i10 < this.f55547a; i10++) {
                int i11 = this.f55548b[i10];
                Object obj = this.f55549c[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                C17387W0 c17387w0 = c17395y0.f55504a;
                if (i13 == 0) {
                    c17387w0.m21986t(i12, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    c17387w0.m21976j(i12, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    c17387w0.m21972f(i12, (AbstractC17379U0) obj);
                } else if (i13 == 3) {
                    c17387w0.m21983q(i12, 3);
                    ((C17430f2) obj).m22054d(c17395y0);
                    c17387w0.m21983q(i12, 4);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(new C17301A1());
                    }
                    c17387w0.m21974h(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m22055e(int i10) {
        int[] iArr = this.f55548b;
        if (i10 > iArr.length) {
            int i11 = this.f55547a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f55548b = Arrays.copyOf(iArr, i10);
            this.f55549c = Arrays.copyOf(this.f55549c, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C17430f2)) {
            return false;
        }
        C17430f2 c17430f2 = (C17430f2) obj;
        int i10 = this.f55547a;
        if (i10 == c17430f2.f55547a) {
            int[] iArr = this.f55548b;
            int[] iArr2 = c17430f2.f55548b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f55549c;
            Object[] objArr2 = c17430f2.f55549c;
            int i12 = this.f55547a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f55547a;
        int i11 = i10 + 527;
        int[] iArr = this.f55548b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int iM3196a = C1894b.m3196a(i11, 31, i12, 31);
        Object[] objArr = this.f55549c;
        int i14 = this.f55547a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return iM3196a + iHashCode;
    }

    public C17430f2() {
        this(0, new int[8], new Object[8], true);
    }
}
