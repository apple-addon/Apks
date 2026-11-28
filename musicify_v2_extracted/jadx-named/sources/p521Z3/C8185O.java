package p521Z3;

import p112F3.C1255m;

/* JADX INFO: renamed from: Z3.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8185O {

    /* JADX INFO: renamed from: a */
    public final byte[] f28402a;

    /* JADX INFO: renamed from: b */
    public final int f28403b;

    /* JADX INFO: renamed from: c */
    public int f28404c;

    /* JADX INFO: renamed from: d */
    public int f28405d;

    public C8185O(byte[] bArr) {
        this.f28402a = bArr;
        this.f28403b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10701a() {
        boolean z10 = (((this.f28402a[this.f28404c] & 255) >> this.f28405d) & 1) == 1;
        m10703c(1);
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public final int m10702b(int i10) {
        int i11 = this.f28404c;
        int iMin = Math.min(i10, 8 - this.f28405d);
        int i12 = i11 + 1;
        byte[] bArr = this.f28402a;
        int i13 = ((bArr[i11] & 255) >> this.f28405d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (bArr[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        m10703c(i10);
        return i14;
    }

    /* JADX INFO: renamed from: c */
    public final void m10703c(int i10) {
        int i11;
        int i12 = i10 / 8;
        int i13 = this.f28404c + i12;
        this.f28404c = i13;
        int i14 = (i10 - (i12 * 8)) + this.f28405d;
        this.f28405d = i14;
        boolean z10 = true;
        if (i14 > 7) {
            this.f28404c = i13 + 1;
            this.f28405d = i14 - 8;
        }
        int i15 = this.f28404c;
        if (i15 < 0 || (i15 >= (i11 = this.f28403b) && (i15 != i11 || this.f28405d != 0))) {
            z10 = false;
        }
        C1255m.m2211y(z10);
    }
}
