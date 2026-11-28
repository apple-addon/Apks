package p047C3;

import p112F3.C1255m;

/* JADX INFO: renamed from: C3.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0495I {

    /* JADX INFO: renamed from: a */
    public byte[] f1623a;

    /* JADX INFO: renamed from: b */
    public int f1624b;

    /* JADX INFO: renamed from: c */
    public int f1625c;

    /* JADX INFO: renamed from: d */
    public int f1626d;

    public C0495I() {
        this.f1623a = C0519d0.f1718f;
    }

    /* JADX INFO: renamed from: a */
    public final void m849a() {
        int i10;
        int i11 = this.f1624b;
        C1255m.m2211y(i11 >= 0 && (i11 < (i10 = this.f1626d) || (i11 == i10 && this.f1625c == 0)));
    }

    /* JADX INFO: renamed from: b */
    public final int m850b() {
        return ((this.f1626d - this.f1624b) * 8) - this.f1625c;
    }

    /* JADX INFO: renamed from: c */
    public final void m851c() {
        if (this.f1625c == 0) {
            return;
        }
        this.f1625c = 0;
        this.f1624b++;
        m849a();
    }

    /* JADX INFO: renamed from: d */
    public final int m852d() {
        C1255m.m2211y(this.f1625c == 0);
        return this.f1624b;
    }

    /* JADX INFO: renamed from: e */
    public final int m853e() {
        return (this.f1624b * 8) + this.f1625c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m854f() {
        boolean z10 = (this.f1623a[this.f1624b] & (128 >> this.f1625c)) != 0;
        m862n();
        return z10;
    }

    /* JADX INFO: renamed from: g */
    public final int m855g(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.f1625c += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f1625c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f1625c = i13;
            byte[] bArr = this.f1623a;
            int i14 = this.f1624b;
            this.f1624b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f1623a;
        int i15 = this.f1624b;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f1625c = 0;
            this.f1624b = i15 + 1;
        }
        m849a();
        return i16;
    }

    /* JADX INFO: renamed from: h */
    public final void m856h(int i10, byte[] bArr) {
        int i11 = i10 >> 3;
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.f1623a;
            int i13 = this.f1624b;
            int i14 = i13 + 1;
            this.f1624b = i14;
            byte b10 = bArr2[i13];
            int i15 = this.f1625c;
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
        int i17 = this.f1625c;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.f1623a;
            int i18 = this.f1624b;
            this.f1624b = i18 + 1;
            bArr[i11] = (byte) (b12 | ((bArr3[i18] & 255) << i17));
            this.f1625c = i17 - 8;
        }
        int i19 = this.f1625c + i16;
        this.f1625c = i19;
        byte[] bArr4 = this.f1623a;
        int i20 = this.f1624b;
        bArr[i11] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i11]);
        if (i19 == 8) {
            this.f1625c = 0;
            this.f1624b = i20 + 1;
        }
        m849a();
    }

    /* JADX INFO: renamed from: i */
    public final long m857i(int i10) {
        if (i10 <= 32) {
            int iM855g = m855g(i10);
            int i11 = C0519d0.f1713a;
            return ((long) iM855g) & 4294967295L;
        }
        int iM855g2 = m855g(i10 - 32);
        int iM855g3 = m855g(32);
        int i12 = C0519d0.f1713a;
        return (((long) iM855g3) & 4294967295L) | ((((long) iM855g2) & 4294967295L) << 32);
    }

    /* JADX INFO: renamed from: j */
    public final void m858j(int i10, byte[] bArr) {
        C1255m.m2211y(this.f1625c == 0);
        System.arraycopy(this.f1623a, this.f1624b, bArr, 0, i10);
        this.f1624b += i10;
        m849a();
    }

    /* JADX INFO: renamed from: k */
    public final void m859k(C0497K c0497k) {
        m860l(c0497k.f1631a, c0497k.f1633c);
        m861m(c0497k.f1632b * 8);
    }

    /* JADX INFO: renamed from: l */
    public final void m860l(byte[] bArr, int i10) {
        this.f1623a = bArr;
        this.f1624b = 0;
        this.f1625c = 0;
        this.f1626d = i10;
    }

    /* JADX INFO: renamed from: m */
    public final void m861m(int i10) {
        int i11 = i10 / 8;
        this.f1624b = i11;
        this.f1625c = i10 - (i11 * 8);
        m849a();
    }

    /* JADX INFO: renamed from: n */
    public final void m862n() {
        int i10 = this.f1625c + 1;
        this.f1625c = i10;
        if (i10 == 8) {
            this.f1625c = 0;
            this.f1624b++;
        }
        m849a();
    }

    /* JADX INFO: renamed from: o */
    public final void m863o(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f1624b + i11;
        this.f1624b = i12;
        int i13 = (i10 - (i11 * 8)) + this.f1625c;
        this.f1625c = i13;
        if (i13 > 7) {
            this.f1624b = i12 + 1;
            this.f1625c = i13 - 8;
        }
        m849a();
    }

    /* JADX INFO: renamed from: p */
    public final void m864p(int i10) {
        C1255m.m2211y(this.f1625c == 0);
        this.f1624b += i10;
        m849a();
    }

    public C0495I(byte[] bArr, int i10) {
        this.f1623a = bArr;
        this.f1626d = i10;
    }
}
