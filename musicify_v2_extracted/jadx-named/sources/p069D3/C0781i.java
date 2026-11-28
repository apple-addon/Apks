package p069D3;

import p112F3.C1255m;

/* JADX INFO: renamed from: D3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0781i {

    /* JADX INFO: renamed from: a */
    public byte[] f2642a;

    /* JADX INFO: renamed from: b */
    public int f2643b;

    /* JADX INFO: renamed from: c */
    public int f2644c;

    /* JADX INFO: renamed from: d */
    public int f2645d;

    /* JADX INFO: renamed from: e */
    public int f2646e = 0;

    public C0781i(byte[] bArr, int i10, int i11) {
        this.f2642a = bArr;
        this.f2644c = i10;
        this.f2645d = i10;
        this.f2643b = i11;
        m1424a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1424a() {
        int i10;
        int i11 = this.f2645d;
        C1255m.m2211y(i11 >= 0 && (i11 < (i10 = this.f2643b) || (i11 == i10 && this.f2646e == 0)));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1425b(int i10) {
        int i11 = this.f2645d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f2646e + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 > this.f2643b) {
                break;
            }
            if (m1431h(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f2643b;
        return i13 < i15 || (i13 == i15 && i14 == 0);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1426c() {
        int i10 = this.f2645d;
        int i11 = this.f2646e;
        int i12 = 0;
        while (this.f2645d < this.f2643b && !m1427d()) {
            i12++;
        }
        boolean z10 = this.f2645d == this.f2643b;
        this.f2645d = i10;
        this.f2646e = i11;
        return !z10 && m1425b((i12 * 2) + 1);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1427d() {
        boolean z10 = (this.f2642a[this.f2645d] & (128 >> this.f2646e)) != 0;
        m1432i();
        return z10;
    }

    /* JADX INFO: renamed from: e */
    public final int m1428e(int i10) {
        int i11;
        this.f2646e += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f2646e;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.f2646e = i14;
            byte[] bArr = this.f2642a;
            int i15 = this.f2645d;
            i12 |= (bArr[i15] & 255) << i14;
            if (!m1431h(i15 + 1)) {
                i13 = 1;
            }
            this.f2645d = i15 + i13;
        }
        byte[] bArr2 = this.f2642a;
        int i16 = this.f2645d;
        int i17 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i16] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f2646e = 0;
            this.f2645d = i16 + (m1431h(i16 + 1) ? 2 : 1);
        }
        m1424a();
        return i17;
    }

    /* JADX INFO: renamed from: f */
    public final int m1429f() {
        int i10 = 0;
        while (!m1427d()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? m1428e(i10) : 0);
    }

    /* JADX INFO: renamed from: g */
    public final int m1430g() {
        int iM1429f = m1429f();
        return ((iM1429f + 1) / 2) * (iM1429f % 2 == 0 ? -1 : 1);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1431h(int i10) {
        int i11 = i10 - 2;
        if (this.f2644c > i11 || i10 >= this.f2643b) {
            return false;
        }
        byte[] bArr = this.f2642a;
        return bArr[i10] == 3 && bArr[i11] == 0 && bArr[i10 - 1] == 0;
    }

    /* JADX INFO: renamed from: i */
    public final void m1432i() {
        int i10 = this.f2646e + 1;
        this.f2646e = i10;
        if (i10 == 8) {
            this.f2646e = 0;
            int i11 = this.f2645d;
            this.f2645d = i11 + (m1431h(i11 + 1) ? 2 : 1);
        }
        m1424a();
    }

    /* JADX INFO: renamed from: j */
    public final void m1433j(int i10) {
        int i11 = this.f2645d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f2645d = i13;
        int i14 = (i10 - (i12 * 8)) + this.f2646e;
        this.f2646e = i14;
        if (i14 > 7) {
            this.f2645d = i13 + 1;
            this.f2646e = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f2645d) {
                m1424a();
                return;
            } else if (m1431h(i11)) {
                this.f2645d++;
                i11 += 2;
            }
        }
    }
}
