package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N0 f55791f = new N0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f55793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f55794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f55796e;

    public N0() {
        this(0, new int[8], new Object[8], true);
    }

    public final void a(int i10) {
        int[] iArr = this.f55793b;
        if (i10 > iArr.length) {
            int i11 = this.f55792a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f55793b = Arrays.copyOf(iArr, i10);
            this.f55794c = Arrays.copyOf(this.f55794c, i10);
        }
    }

    public final int b() {
        int iT;
        int i10 = this.f55795d;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < this.f55792a; i11++) {
            int i12 = this.f55793b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                iT = AbstractC4896k.t(i13, ((Long) this.f55794c[i11]).longValue());
            } else if (i14 == 1) {
                ((Long) this.f55794c[i11]).getClass();
                iT = AbstractC4896k.h(i13);
            } else if (i14 != 2) {
                if (i14 == 3) {
                    iB = ((N0) this.f55794c[i11]).b() + (AbstractC4896k.q(i13) * 2) + iB;
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(L.d());
                    }
                    ((Integer) this.f55794c[i11]).getClass();
                    iT = AbstractC4896k.g(i13);
                }
            } else {
                iT = AbstractC4896k.c(i13, (AbstractC4890h) this.f55794c[i11]);
            }
            iB = iT + iB;
        }
        this.f55795d = iB;
        return iB;
    }

    public final void c(int i10, Object obj) {
        if (!this.f55796e) {
            throw new UnsupportedOperationException();
        }
        a(this.f55792a + 1);
        int[] iArr = this.f55793b;
        int i11 = this.f55792a;
        iArr[i11] = i10;
        this.f55794c[i11] = obj;
        this.f55792a = i11 + 1;
    }

    public final void d(U0 u9) throws IOException {
        if (this.f55792a == 0) {
            return;
        }
        C4898l c4898l = (C4898l) u9;
        c4898l.getClass();
        for (int i10 = 0; i10 < this.f55792a; i10++) {
            int i11 = this.f55793b[i10];
            Object obj = this.f55794c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c4898l.l(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c4898l.g(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c4898l.b(i12, (AbstractC4890h) obj);
            } else if (i13 == 3) {
                c4898l.getClass();
                AbstractC4896k abstractC4896k = c4898l.f55908a;
                abstractC4896k.Q(i12, 3);
                ((N0) obj).d(u9);
                abstractC4896k.Q(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(L.d());
                }
                c4898l.e(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof N0)) {
            return false;
        }
        N0 n10 = (N0) obj;
        int i10 = this.f55792a;
        if (i10 == n10.f55792a) {
            int[] iArr = this.f55793b;
            int[] iArr2 = n10.f55793b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f55794c;
            Object[] objArr2 = n10.f55794c;
            int i12 = this.f55792a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f55792a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f55793b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f55794c;
        int i15 = this.f55792a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public N0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f55795d = -1;
        this.f55792a = i10;
        this.f55793b = iArr;
        this.f55794c = objArr;
        this.f55796e = z10;
    }
}
