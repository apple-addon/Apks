package com.google.android.gms.internal.measurement;

import J3.C1342i;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4662o4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4662o4 f53832f = new C4662o4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f53834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f53835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f53837e;

    public C4662o4() {
        this(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iM1;
        int iK1;
        int i10 = this.f53836d;
        if (i10 != -1) {
            return i10;
        }
        int iA = 0;
        for (int i11 = 0; i11 < this.f53833a; i11++) {
            int i12 = this.f53834b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 == 1) {
                    ((Long) this.f53835c[i11]).getClass();
                    iA = C1342i.a(i13 << 3, 8, iA);
                } else if (i14 == 2) {
                    iA = AbstractC4591e3.j1(i13, (X2) this.f53835c[i11]) + iA;
                } else if (i14 == 3) {
                    iM1 = AbstractC4591e3.l1(i13) << 1;
                    iK1 = ((C4662o4) this.f53835c[i11]).a();
                } else {
                    if (i14 != 5) {
                        int i15 = B3.f53391a;
                        throw new IllegalStateException(new E3("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f53835c[i11]).getClass();
                    iA = C1342i.a(i13 << 3, 4, iA);
                }
            } else {
                long jLongValue = ((Long) this.f53835c[i11]).longValue();
                iM1 = AbstractC4591e3.m1(i13 << 3);
                iK1 = AbstractC4591e3.k1(jLongValue);
            }
            iA = iK1 + iM1 + iA;
        }
        this.f53836d = iA;
        return iA;
    }

    public final void b(int i10) {
        int[] iArr = this.f53834b;
        if (i10 > iArr.length) {
            int i11 = this.f53833a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f53834b = Arrays.copyOf(iArr, i10);
            this.f53835c = Arrays.copyOf(this.f53835c, i10);
        }
    }

    public final void c(int i10, Object obj) {
        if (!this.f53837e) {
            throw new UnsupportedOperationException();
        }
        b(this.f53833a + 1);
        int[] iArr = this.f53834b;
        int i11 = this.f53833a;
        iArr[i11] = i10;
        this.f53835c[i11] = obj;
        this.f53833a = i11 + 1;
    }

    public final void d(D4 d10) throws IOException {
        if (this.f53833a == 0) {
            return;
        }
        d10.getClass();
        for (int i10 = 0; i10 < this.f53833a; i10++) {
            int i11 = this.f53834b[i10];
            Object obj = this.f53835c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                ((C4605g3) d10).f53754a.C1(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                ((C4605g3) d10).f53754a.u1(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                ((C4605g3) d10).f53754a.v1(i12, (X2) obj);
            } else if (i13 == 3) {
                AbstractC4591e3.a aVar = ((C4605g3) d10).f53754a;
                aVar.F1(i12, 3);
                ((C4662o4) obj).d(d10);
                aVar.F1(i12, 4);
            } else {
                if (i13 != 5) {
                    int i14 = B3.f53391a;
                    throw new RuntimeException(new E3("Protocol message tag had invalid wire type."));
                }
                ((C4605g3) d10).f53754a.t1(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4662o4)) {
            return false;
        }
        C4662o4 c4662o4 = (C4662o4) obj;
        int i10 = this.f53833a;
        if (i10 == c4662o4.f53833a) {
            int[] iArr = this.f53834b;
            int[] iArr2 = c4662o4.f53834b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f53835c;
            Object[] objArr2 = c4662o4.f53835c;
            int i12 = this.f53833a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f53833a;
        int i11 = (i10 + 527) * 31;
        int[] iArr = this.f53834b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f53835c;
        int i15 = this.f53833a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public C4662o4(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f53836d = -1;
        this.f53833a = i10;
        this.f53834b = iArr;
        this.f53835c = objArr;
        this.f53837e = z10;
    }
}
