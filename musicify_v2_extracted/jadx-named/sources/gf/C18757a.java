package gf;

import p035Bd.C0354c;

/* JADX INFO: renamed from: gf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18757a {

    /* JADX INFO: renamed from: a */
    public final int f60390a;

    /* JADX INFO: renamed from: b */
    public final float f60391b;

    /* JADX INFO: renamed from: c */
    public int f60392c;

    /* JADX INFO: renamed from: d */
    public int f60393d;

    /* JADX INFO: renamed from: e */
    public final float f60394e;

    /* JADX INFO: renamed from: f */
    public final float f60395f;

    /* JADX INFO: renamed from: g */
    public final int f60396g;

    /* JADX INFO: renamed from: h */
    public final float f60397h;

    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    public C18757a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        float fAbs;
        this.f60390a = i10;
        float fM561e = C0354c.m561e(f10, f11, f12);
        this.f60391b = fM561e;
        this.f60392c = i11;
        this.f60394e = f13;
        this.f60393d = i12;
        this.f60395f = f14;
        this.f60396g = i13;
        float f16 = i13;
        float f17 = (f13 * i12) + (f14 * f16);
        float f18 = i11;
        float f19 = f15 - ((fM561e * f18) + f17);
        if (i11 > 0 && f19 > 0.0f) {
            this.f60391b = Math.min(f19 / f18, f12 - fM561e) + fM561e;
        } else if (i11 > 0 && f19 < 0.0f) {
            this.f60391b = Math.max(f19 / f18, f11 - fM561e) + fM561e;
        }
        int i14 = this.f60392c;
        float f20 = i14 > 0 ? this.f60391b : 0.0f;
        this.f60391b = f20;
        int i15 = this.f60393d;
        float f21 = i15;
        float f22 = f21 / 2.0f;
        float f23 = (f15 - ((i14 + f22) * (i14 > 0 ? f20 : 0.0f))) / (f22 + f16);
        this.f60395f = f23;
        float f24 = (f20 + f23) / 2.0f;
        this.f60394e = f24;
        if (i15 > 0 && f23 != f14) {
            float f25 = (f14 - f23) * f16;
            float fMin = Math.min(Math.abs(f25), f24 * 0.1f * f21);
            if (f25 > 0.0f) {
                this.f60394e -= fMin / this.f60393d;
                this.f60395f = (fMin / f16) + this.f60395f;
            } else {
                this.f60394e = (fMin / this.f60393d) + this.f60394e;
                this.f60395f -= fMin / f16;
            }
        }
        if (i13 > 0 && this.f60392c > 0 && this.f60393d > 0) {
            float f26 = this.f60395f;
            float f27 = this.f60394e;
            if (f26 <= f27 || f27 <= this.f60391b) {
                fAbs = Float.MAX_VALUE;
            } else {
                fAbs = i10 * Math.abs(f14 - this.f60395f);
            }
        } else if (i13 <= 0 || this.f60392c <= 0 || this.f60395f > this.f60391b) {
            fAbs = i10 * Math.abs(f14 - this.f60395f);
        } else {
            fAbs = Float.MAX_VALUE;
        }
        this.f60397h = fAbs;
    }

    /* JADX INFO: renamed from: a */
    public static C18757a m24881a(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        C18757a c18757a = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    C18757a c18757a2 = new C18757a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    float f16 = c18757a2.f60397h;
                    if (c18757a == null || f16 < c18757a.f60397h) {
                        if (f16 == 0.0f) {
                            return c18757a2;
                        }
                        c18757a = c18757a2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return c18757a;
    }

    public final String toString() {
        return "Arrangement [priority=" + this.f60390a + ", smallCount=" + this.f60392c + ", smallSize=" + this.f60391b + ", mediumCount=" + this.f60393d + ", mediumSize=" + this.f60394e + ", largeCount=" + this.f60396g + ", largeSize=" + this.f60395f + ", cost=" + this.f60397h + "]";
    }
}
