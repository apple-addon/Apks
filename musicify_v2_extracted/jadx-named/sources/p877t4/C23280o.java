package p877t4;

import p047C3.C0519d0;
import p112F3.C1255m;
import p133G3.C1491f;

/* JADX INFO: renamed from: t4.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23280o {

    /* JADX INFO: renamed from: a */
    public final C23277l f77796a;

    /* JADX INFO: renamed from: b */
    public final int f77797b;

    /* JADX INFO: renamed from: c */
    public final long[] f77798c;

    /* JADX INFO: renamed from: d */
    public final int[] f77799d;

    /* JADX INFO: renamed from: e */
    public final int f77800e;

    /* JADX INFO: renamed from: f */
    public final long[] f77801f;

    /* JADX INFO: renamed from: g */
    public final int[] f77802g;

    /* JADX INFO: renamed from: h */
    public final int[] f77803h;

    /* JADX INFO: renamed from: i */
    public final long f77804i;

    /* JADX INFO: renamed from: j */
    public final boolean f77805j;

    public C23280o(C23277l c23277l, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, int[] iArr3, boolean z10, long j10, int i11) {
        C1255m.m2200n(iArr.length == jArr2.length);
        C1255m.m2200n(jArr.length == jArr2.length);
        C1255m.m2200n(iArr2.length == jArr2.length);
        this.f77796a = c23277l;
        this.f77798c = jArr;
        this.f77799d = iArr;
        this.f77800e = i10;
        this.f77801f = jArr2;
        this.f77802g = iArr2;
        this.f77803h = iArr3;
        this.f77805j = z10;
        this.f77804i = j10;
        this.f77797b = i11;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m29594a(long j10) {
        long[] jArr = this.f77801f;
        int i10 = 0;
        if (jArr.length > 0) {
            if (this.f77805j) {
                return C0519d0.m992f(jArr, j10, false);
            }
            int[] iArr = this.f77803h;
            int length = iArr.length - 1;
            int i11 = -1;
            while (i10 <= length) {
                int iM2560a = C1491f.m2560a(length, i10, 2, i10);
                if (jArr[iArr[iM2560a]] <= j10) {
                    i10 = iM2560a + 1;
                    i11 = iM2560a;
                } else {
                    length = iM2560a - 1;
                }
            }
            if (i11 != -1) {
                long j11 = jArr[iArr[i11]];
                if (j11 == j10) {
                    while (i11 > 0 && jArr[iArr[i11 - 1]] == j11) {
                        i11--;
                    }
                }
                return iArr[i11];
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final int m29595b(long j10) {
        long[] jArr = this.f77801f;
        int i10 = 0;
        if (jArr.length > 0) {
            if (this.f77805j) {
                return C0519d0.m984b(jArr, j10, true);
            }
            int[] iArr = this.f77803h;
            int length = iArr.length - 1;
            int i11 = -1;
            while (i10 <= length) {
                int iM2560a = C1491f.m2560a(length, i10, 2, i10);
                if (jArr[iArr[iM2560a]] >= j10) {
                    length = iM2560a - 1;
                    i11 = iM2560a;
                } else {
                    i10 = iM2560a + 1;
                }
            }
            if (i11 != -1) {
                long j11 = jArr[iArr[i11]];
                if (j11 == j10) {
                    while (i11 < iArr.length - 1) {
                        int i12 = i11 + 1;
                        if (jArr[iArr[i12]] != j11) {
                            break;
                        }
                        i11 = i12;
                    }
                }
                return iArr[i11];
            }
        }
        return -1;
    }
}
