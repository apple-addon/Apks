package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28009d;

    public O(byte[] bArr) {
        this.f28006a = bArr;
        this.f28007b = bArr.length;
    }

    public final boolean a() {
        boolean z10 = (((this.f28006a[this.f28008c] & 255) >> this.f28009d) & 1) == 1;
        c(1);
        return z10;
    }

    public final int b(int i10) {
        int i11 = this.f28008c;
        int iMin = Math.min(i10, 8 - this.f28009d);
        int i12 = i11 + 1;
        byte[] bArr = this.f28006a;
        int i13 = ((bArr[i11] & 255) >> this.f28009d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (bArr[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        c(i10);
        return i14;
    }

    public final void c(int i10) {
        int i11;
        int i12 = i10 / 8;
        int i13 = this.f28008c + i12;
        this.f28008c = i13;
        int i14 = (i10 - (i12 * 8)) + this.f28009d;
        this.f28009d = i14;
        boolean z10 = true;
        if (i14 > 7) {
            this.f28008c = i13 + 1;
            this.f28009d = i14 - 8;
        }
        int i15 = this.f28008c;
        if (i15 < 0 || (i15 >= (i11 = this.f28007b) && (i15 != i11 || this.f28009d != 0))) {
            z10 = false;
        }
        F3.m.y(z10);
    }
}
