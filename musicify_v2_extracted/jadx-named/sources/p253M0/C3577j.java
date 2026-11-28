package p253M0;

import kotlin.jvm.internal.C19981l;
import la.C20236f0;

/* JADX INFO: renamed from: M0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3577j {

    /* JADX INFO: renamed from: a */
    public int f12026a;

    /* JADX INFO: renamed from: b */
    public long[] f12027b;

    /* JADX INFO: renamed from: c */
    public int[] f12028c;

    /* JADX INFO: renamed from: d */
    public int[] f12029d;

    /* JADX INFO: renamed from: e */
    public int f12030e;

    /* JADX INFO: renamed from: a */
    public final int m5516a(long j10) {
        int i10 = this.f12026a + 1;
        long[] jArr = this.f12027b;
        int length = jArr.length;
        if (i10 > length) {
            int i11 = length * 2;
            long[] jArr2 = new long[i11];
            int[] iArr = new int[i11];
            C20236f0.m26728j(jArr, jArr2, 0, 0, jArr.length);
            C20236f0.m26729k(0, 0, 14, this.f12028c, iArr);
            this.f12027b = jArr2;
            this.f12028c = iArr;
        }
        int i12 = this.f12026a;
        this.f12026a = i12 + 1;
        int length2 = this.f12029d.length;
        if (this.f12030e >= length2) {
            int i13 = length2 * 2;
            int[] iArr2 = new int[i13];
            int i14 = 0;
            while (i14 < i13) {
                int i15 = i14 + 1;
                iArr2[i14] = i15;
                i14 = i15;
            }
            C20236f0.m26729k(0, 0, 14, this.f12029d, iArr2);
            this.f12029d = iArr2;
        }
        int i16 = this.f12030e;
        int[] iArr3 = this.f12029d;
        this.f12030e = iArr3[i16];
        long[] jArr3 = this.f12027b;
        jArr3[i12] = j10;
        this.f12028c[i12] = i16;
        iArr3[i16] = i12;
        while (i12 > 0) {
            int i17 = ((i12 + 1) >> 1) - 1;
            if (C19981l.m26527i(jArr3[i17], j10) <= 0) {
                break;
            }
            m5517b(i17, i12);
            i12 = i17;
        }
        return i16;
    }

    /* JADX INFO: renamed from: b */
    public final void m5517b(int i10, int i11) {
        long[] jArr = this.f12027b;
        int[] iArr = this.f12028c;
        int[] iArr2 = this.f12029d;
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
