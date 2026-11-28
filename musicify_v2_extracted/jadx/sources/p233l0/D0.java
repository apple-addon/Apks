package p233l0;

import Nj.C1727u0;
import R.d;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f63026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f63027b;

    public static long b(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = z10 ? i12 : i13;
        if (z10) {
            i12 = i13;
        }
        if (i10 < i11) {
            return C1727u0.d(i10, i10);
        }
        if (i10 == i11) {
            return i14 == 0 ? C1727u0.d(i11, i12 + i11) : C1727u0.d(i11, i11);
        }
        if (i10 < i11 + i14) {
            return i12 == 0 ? C1727u0.d(i11, i11) : C1727u0.d(i11, i12 + i11);
        }
        int i15 = (i10 - i14) + i12;
        return C1727u0.d(i15, i15);
    }

    public final long a(int i10, boolean z10) {
        int iMax;
        int[] iArr = this.f63026a;
        int i11 = this.f63027b;
        if (i11 < 0) {
            iMax = i10;
        } else if (z10) {
            iMax = i10;
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i12 * 3;
                int i14 = iArr[i13];
                int i15 = iArr[i13 + 1];
                int i16 = iArr[i13 + 2];
                long jB = b(z10, i10, i14, i15, i16);
                long jB2 = b(z10, iMax, i14, i15, i16);
                int i17 = W.f86328c;
                i10 = Math.min((int) (jB >> 32), (int) (jB2 >> 32));
                iMax = Math.max((int) (jB & 4294967295L), (int) (jB2 & 4294967295L));
            }
        } else {
            int iMax2 = i10;
            for (int i18 = i11 - 1; -1 < i18; i18--) {
                int i19 = i18 * 3;
                int i20 = iArr[i19];
                int i21 = iArr[i19 + 1];
                int i22 = iArr[i19 + 2];
                long jB3 = b(z10, i10, i20, i21, i22);
                long jB4 = b(z10, iMax2, i20, i21, i22);
                int i23 = W.f86328c;
                i10 = Math.min((int) (jB3 >> 32), (int) (jB4 >> 32));
                iMax2 = Math.max((int) (jB3 & 4294967295L), (int) (jB4 & 4294967295L));
            }
            iMax = iMax2;
        }
        return C1727u0.d(i10, iMax);
    }

    public final void c(int i10, int i11, int i12) {
        if (!(i12 >= 0)) {
            d.a("Expected newLen to be ≥ 0, was " + i12);
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(iMin, i11) - iMin;
        if (iMax >= 2 || iMax != i12) {
            int i13 = this.f63027b + 1;
            int[] iArr = this.f63026a;
            if (i13 > iArr.length / 3) {
                int[] iArrCopyOf = Arrays.copyOf(this.f63026a, Math.max(i13 * 2, (iArr.length / 3) * 2) * 3);
                l.f(iArrCopyOf, "copyOf(...)");
                this.f63026a = iArrCopyOf;
            }
            int[] iArr2 = this.f63026a;
            int i14 = this.f63027b * 3;
            iArr2[i14] = iMin;
            iArr2[i14 + 1] = iMax;
            iArr2[i14 + 2] = i12;
            this.f63027b = i13;
        }
    }
}
