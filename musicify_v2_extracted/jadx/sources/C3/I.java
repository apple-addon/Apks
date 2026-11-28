package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f1630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1633d;

    public I() {
        this.f1630a = d0.f1725f;
    }

    public final void a() {
        int i10;
        int i11 = this.f1631b;
        F3.m.y(i11 >= 0 && (i11 < (i10 = this.f1633d) || (i11 == i10 && this.f1632c == 0)));
    }

    public final int b() {
        return ((this.f1633d - this.f1631b) * 8) - this.f1632c;
    }

    public final void c() {
        if (this.f1632c == 0) {
            return;
        }
        this.f1632c = 0;
        this.f1631b++;
        a();
    }

    public final int d() {
        F3.m.y(this.f1632c == 0);
        return this.f1631b;
    }

    public final int e() {
        return (this.f1631b * 8) + this.f1632c;
    }

    public final boolean f() {
        boolean z10 = (this.f1630a[this.f1631b] & (128 >> this.f1632c)) != 0;
        n();
        return z10;
    }

    public final int g(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.f1632c += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f1632c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f1632c = i13;
            byte[] bArr = this.f1630a;
            int i14 = this.f1631b;
            this.f1631b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f1630a;
        int i15 = this.f1631b;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f1632c = 0;
            this.f1631b = i15 + 1;
        }
        a();
        return i16;
    }

    public final void h(int i10, byte[] bArr) {
        int i11 = i10 >> 3;
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.f1630a;
            int i13 = this.f1631b;
            int i14 = i13 + 1;
            this.f1631b = i14;
            byte b10 = bArr2[i13];
            int i15 = this.f1632c;
            byte b11 = (byte) (b10 << i15);
            bArr[i12] = b11;
            bArr[i12] = (byte) (((255 & bArr2[i14]) >> (8 - i15)) | b11);
        }
        int i16 = i10 & 7;
        if (i16 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i11] & (255 >> i16));
        bArr[i11] = b12;
        int i17 = this.f1632c;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.f1630a;
            int i18 = this.f1631b;
            this.f1631b = i18 + 1;
            bArr[i11] = (byte) (b12 | ((bArr3[i18] & 255) << i17));
            this.f1632c = i17 - 8;
        }
        int i19 = this.f1632c + i16;
        this.f1632c = i19;
        byte[] bArr4 = this.f1630a;
        int i20 = this.f1631b;
        bArr[i11] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i11]);
        if (i19 == 8) {
            this.f1632c = 0;
            this.f1631b = i20 + 1;
        }
        a();
    }

    public final long i(int i10) {
        if (i10 <= 32) {
            int iG = g(i10);
            int i11 = d0.f1720a;
            return ((long) iG) & 4294967295L;
        }
        int iG2 = g(i10 - 32);
        int iG3 = g(32);
        int i12 = d0.f1720a;
        return (((long) iG3) & 4294967295L) | ((((long) iG2) & 4294967295L) << 32);
    }

    public final void j(int i10, byte[] bArr) {
        F3.m.y(this.f1632c == 0);
        System.arraycopy(this.f1630a, this.f1631b, bArr, 0, i10);
        this.f1631b += i10;
        a();
    }

    public final void k(K k10) {
        l(k10.f1638a, k10.f1640c);
        m(k10.f1639b * 8);
    }

    public final void l(byte[] bArr, int i10) {
        this.f1630a = bArr;
        this.f1631b = 0;
        this.f1632c = 0;
        this.f1633d = i10;
    }

    public final void m(int i10) {
        int i11 = i10 / 8;
        this.f1631b = i11;
        this.f1632c = i10 - (i11 * 8);
        a();
    }

    public final void n() {
        int i10 = this.f1632c + 1;
        this.f1632c = i10;
        if (i10 == 8) {
            this.f1632c = 0;
            this.f1631b++;
        }
        a();
    }

    public final void o(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f1631b + i11;
        this.f1631b = i12;
        int i13 = (i10 - (i11 * 8)) + this.f1632c;
        this.f1632c = i13;
        if (i13 > 7) {
            this.f1631b = i12 + 1;
            this.f1632c = i13 - 8;
        }
        a();
    }

    public final void p(int i10) {
        F3.m.y(this.f1632c == 0);
        this.f1631b += i10;
        a();
    }

    public I(byte[] bArr, int i10) {
        this.f1630a = bArr;
        this.f1633d = i10;
    }
}
