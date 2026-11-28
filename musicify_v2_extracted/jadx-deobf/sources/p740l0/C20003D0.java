package p740l0;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4130u0;
import p356R.C4907d;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20003D0 {

    /* JADX INFO: renamed from: a */
    public int[] f64646a;

    /* JADX INFO: renamed from: b */
    public int f64647b;

    /* JADX INFO: renamed from: b */
    public static long m26538b(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = z10 ? i12 : i13;
        if (z10) {
            i12 = i13;
        }
        if (i10 < i11) {
            return C4130u0.m6260d(i10, i10);
        }
        if (i10 == i11) {
            return i14 == 0 ? C4130u0.m6260d(i11, i12 + i11) : C4130u0.m6260d(i11, i11);
        }
        if (i10 < i11 + i14) {
            return i12 == 0 ? C4130u0.m6260d(i11, i11) : C4130u0.m6260d(i11, i12 + i11);
        }
        int i15 = (i10 - i14) + i12;
        return C4130u0.m6260d(i15, i15);
    }

    /* JADX INFO: renamed from: a */
    public final long m26539a(int i10, boolean z10) {
        int iMax;
        int[] iArr = this.f64646a;
        int i11 = this.f64647b;
        if (i11 < 0) {
            iMax = i10;
        } else if (z10) {
            iMax = i10;
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i12 * 3;
                int i14 = iArr[i13];
                int i15 = iArr[i13 + 1];
                int i16 = iArr[i13 + 2];
                long jM26538b = m26538b(z10, i10, i14, i15, i16);
                long jM26538b2 = m26538b(z10, iMax, i14, i15, i16);
                int i17 = C25664W.f88246c;
                i10 = Math.min((int) (jM26538b >> 32), (int) (jM26538b2 >> 32));
                iMax = Math.max((int) (jM26538b & 4294967295L), (int) (jM26538b2 & 4294967295L));
            }
        } else {
            int iMax2 = i10;
            for (int i18 = i11 - 1; -1 < i18; i18--) {
                int i19 = i18 * 3;
                int i20 = iArr[i19];
                int i21 = iArr[i19 + 1];
                int i22 = iArr[i19 + 2];
                long jM26538b3 = m26538b(z10, i10, i20, i21, i22);
                long jM26538b4 = m26538b(z10, iMax2, i20, i21, i22);
                int i23 = C25664W.f88246c;
                i10 = Math.min((int) (jM26538b3 >> 32), (int) (jM26538b4 >> 32));
                iMax2 = Math.max((int) (jM26538b3 & 4294967295L), (int) (jM26538b4 & 4294967295L));
            }
            iMax = iMax2;
        }
        return C4130u0.m6260d(i10, iMax);
    }

    /* JADX INFO: renamed from: c */
    public final void m26540c(int i10, int i11, int i12) {
        if (!(i12 >= 0)) {
            C4907d.m7139a("Expected newLen to be ≥ 0, was " + i12);
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(iMin, i11) - iMin;
        if (iMax >= 2 || iMax != i12) {
            int i13 = this.f64647b + 1;
            int[] iArr = this.f64646a;
            if (i13 > iArr.length / 3) {
                int[] iArrCopyOf = Arrays.copyOf(this.f64646a, Math.max(i13 * 2, (iArr.length / 3) * 2) * 3);
                C19981l.m26524f(iArrCopyOf, "copyOf(...)");
                this.f64646a = iArrCopyOf;
            }
            int[] iArr2 = this.f64646a;
            int i14 = this.f64647b * 3;
            iArr2[i14] = iMin;
            iArr2[i14 + 1] = iMax;
            iArr2[i14 + 2] = i12;
            this.f64647b = i13;
        }
    }
}
