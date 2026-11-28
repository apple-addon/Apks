package M0;

import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f11887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f11888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f11889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11890e;

    public final int a(long j10) {
        int i10 = this.f11886a + 1;
        long[] jArr = this.f11887b;
        int length = jArr.length;
        if (i10 > length) {
            int i11 = length * 2;
            long[] jArr2 = new long[i11];
            int[] iArr = new int[i11];
            C5335f0.j(jArr, jArr2, 0, 0, jArr.length);
            C5335f0.k(0, 0, 14, this.f11888c, iArr);
            this.f11887b = jArr2;
            this.f11888c = iArr;
        }
        int i12 = this.f11886a;
        this.f11886a = i12 + 1;
        int length2 = this.f11889d.length;
        if (this.f11890e >= length2) {
            int i13 = length2 * 2;
            int[] iArr2 = new int[i13];
            int i14 = 0;
            while (i14 < i13) {
                int i15 = i14 + 1;
                iArr2[i14] = i15;
                i14 = i15;
            }
            C5335f0.k(0, 0, 14, this.f11889d, iArr2);
            this.f11889d = iArr2;
        }
        int i16 = this.f11890e;
        int[] iArr3 = this.f11889d;
        this.f11890e = iArr3[i16];
        long[] jArr3 = this.f11887b;
        jArr3[i12] = j10;
        this.f11888c[i12] = i16;
        iArr3[i16] = i12;
        while (i12 > 0) {
            int i17 = ((i12 + 1) >> 1) - 1;
            if (kotlin.jvm.internal.l.i(jArr3[i17], j10) <= 0) {
                break;
            }
            b(i17, i12);
            i12 = i17;
        }
        return i16;
    }

    public final void b(int i10, int i11) {
        long[] jArr = this.f11887b;
        int[] iArr = this.f11888c;
        int[] iArr2 = this.f11889d;
        long j10 = jArr[i10];
        jArr[i10] = jArr[i11];
        jArr[i11] = j10;
        int i12 = iArr[i10];
        int i13 = iArr[i11];
        iArr[i10] = i13;
        iArr[i11] = i12;
        iArr2[i13] = i10;
        iArr2[i12] = i11;
    }
}
