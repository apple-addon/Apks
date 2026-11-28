package p394t4;

import C3.d0;
import F3.m;
import G3.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f76052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f76054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f76055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f76057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f76058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f76059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f76060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f76061j;

    public o(l lVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, int[] iArr3, boolean z10, long j10, int i11) {
        m.n(iArr.length == jArr2.length);
        m.n(jArr.length == jArr2.length);
        m.n(iArr2.length == jArr2.length);
        this.f76052a = lVar;
        this.f76054c = jArr;
        this.f76055d = iArr;
        this.f76056e = i10;
        this.f76057f = jArr2;
        this.f76058g = iArr2;
        this.f76059h = iArr3;
        this.f76061j = z10;
        this.f76060i = j10;
        this.f76053b = i11;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j10) {
        long[] jArr = this.f76057f;
        int i10 = 0;
        if (jArr.length > 0) {
            if (this.f76061j) {
                return d0.f(jArr, j10, false);
            }
            int[] iArr = this.f76059h;
            int length = iArr.length - 1;
            int i11 = -1;
            while (i10 <= length) {
                int iA = f.a(length, i10, 2, i10);
                if (jArr[iArr[iA]] <= j10) {
                    i10 = iA + 1;
                    i11 = iA;
                } else {
                    length = iA - 1;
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

    public final int b(long j10) {
        long[] jArr = this.f76057f;
        int i10 = 0;
        if (jArr.length > 0) {
            if (this.f76061j) {
                return d0.b(jArr, j10, true);
            }
            int[] iArr = this.f76059h;
            int length = iArr.length - 1;
            int i11 = -1;
            while (i10 <= length) {
                int iA = f.a(length, i10, 2, i10);
                if (jArr[iArr[iA]] >= j10) {
                    length = iA - 1;
                    i11 = iA;
                } else {
                    i10 = iA + 1;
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
