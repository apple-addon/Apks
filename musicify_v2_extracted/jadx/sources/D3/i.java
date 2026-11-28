package D3;

import F3.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f2640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2644e = 0;

    public i(byte[] bArr, int i10, int i11) {
        this.f2640a = bArr;
        this.f2642c = i10;
        this.f2643d = i10;
        this.f2641b = i11;
        a();
    }

    public final void a() {
        int i10;
        int i11 = this.f2643d;
        m.y(i11 >= 0 && (i11 < (i10 = this.f2641b) || (i11 == i10 && this.f2644e == 0)));
    }

    public final boolean b(int i10) {
        int i11 = this.f2643d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f2644e + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 > this.f2641b) {
                break;
            }
            if (h(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f2641b;
        return i13 < i15 || (i13 == i15 && i14 == 0);
    }

    public final boolean c() {
        int i10 = this.f2643d;
        int i11 = this.f2644e;
        int i12 = 0;
        while (this.f2643d < this.f2641b && !d()) {
            i12++;
        }
        boolean z10 = this.f2643d == this.f2641b;
        this.f2643d = i10;
        this.f2644e = i11;
        return !z10 && b((i12 * 2) + 1);
    }

    public final boolean d() {
        boolean z10 = (this.f2640a[this.f2643d] & (128 >> this.f2644e)) != 0;
        i();
        return z10;
    }

    public final int e(int i10) {
        int i11;
        this.f2644e += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f2644e;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.f2644e = i14;
            byte[] bArr = this.f2640a;
            int i15 = this.f2643d;
            i12 |= (bArr[i15] & 255) << i14;
            if (!h(i15 + 1)) {
                i13 = 1;
            }
            this.f2643d = i15 + i13;
        }
        byte[] bArr2 = this.f2640a;
        int i16 = this.f2643d;
        int i17 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i16] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f2644e = 0;
            this.f2643d = i16 + (h(i16 + 1) ? 2 : 1);
        }
        a();
        return i17;
    }

    public final int f() {
        int i10 = 0;
        while (!d()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? e(i10) : 0);
    }

    public final int g() {
        int iF = f();
        return ((iF + 1) / 2) * (iF % 2 == 0 ? -1 : 1);
    }

    public final boolean h(int i10) {
        int i11 = i10 - 2;
        if (this.f2642c > i11 || i10 >= this.f2641b) {
            return false;
        }
        byte[] bArr = this.f2640a;
        return bArr[i10] == 3 && bArr[i11] == 0 && bArr[i10 - 1] == 0;
    }

    public final void i() {
        int i10 = this.f2644e + 1;
        this.f2644e = i10;
        if (i10 == 8) {
            this.f2644e = 0;
            int i11 = this.f2643d;
            this.f2643d = i11 + (h(i11 + 1) ? 2 : 1);
        }
        a();
    }

    public final void j(int i10) {
        int i11 = this.f2643d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f2643d = i13;
        int i14 = (i10 - (i12 * 8)) + this.f2644e;
        this.f2644e = i14;
        if (i14 > 7) {
            this.f2643d = i13 + 1;
            this.f2644e = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f2643d) {
                a();
                return;
            } else if (h(i11)) {
                this.f2643d++;
                i11 += 2;
            }
        }
    }
}
