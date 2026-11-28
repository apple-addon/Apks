package p147gf;

import Bd.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f58831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f58834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f58835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f58836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f58837h;

    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    public a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        float fAbs;
        this.f58830a = i10;
        float fE = c.e(f10, f11, f12);
        this.f58831b = fE;
        this.f58832c = i11;
        this.f58834e = f13;
        this.f58833d = i12;
        this.f58835f = f14;
        this.f58836g = i13;
        float f16 = i13;
        float f17 = (f13 * i12) + (f14 * f16);
        float f18 = i11;
        float f19 = f15 - ((fE * f18) + f17);
        if (i11 > 0 && f19 > 0.0f) {
            this.f58831b = Math.min(f19 / f18, f12 - fE) + fE;
        } else if (i11 > 0 && f19 < 0.0f) {
            this.f58831b = Math.max(f19 / f18, f11 - fE) + fE;
        }
        int i14 = this.f58832c;
        float f20 = i14 > 0 ? this.f58831b : 0.0f;
        this.f58831b = f20;
        int i15 = this.f58833d;
        float f21 = i15;
        float f22 = f21 / 2.0f;
        float f23 = (f15 - ((i14 + f22) * (i14 > 0 ? f20 : 0.0f))) / (f22 + f16);
        this.f58835f = f23;
        float f24 = (f20 + f23) / 2.0f;
        this.f58834e = f24;
        if (i15 > 0 && f23 != f14) {
            float f25 = (f14 - f23) * f16;
            float fMin = Math.min(Math.abs(f25), f24 * 0.1f * f21);
            if (f25 > 0.0f) {
                this.f58834e -= fMin / this.f58833d;
                this.f58835f = (fMin / f16) + this.f58835f;
            } else {
                this.f58834e = (fMin / this.f58833d) + this.f58834e;
                this.f58835f -= fMin / f16;
            }
        }
        if (i13 > 0 && this.f58832c > 0 && this.f58833d > 0) {
            float f26 = this.f58835f;
            float f27 = this.f58834e;
            if (f26 <= f27 || f27 <= this.f58831b) {
                fAbs = Float.MAX_VALUE;
            } else {
                fAbs = i10 * Math.abs(f14 - this.f58835f);
            }
        } else if (i13 <= 0 || this.f58832c <= 0 || this.f58835f > this.f58831b) {
            fAbs = i10 * Math.abs(f14 - this.f58835f);
        } else {
            fAbs = Float.MAX_VALUE;
        }
        this.f58837h = fAbs;
    }

    public static a a(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        a aVar = null;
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
                    a aVar2 = new a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    float f16 = aVar2.f58837h;
                    if (aVar == null || f16 < aVar.f58837h) {
                        if (f16 == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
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
        return aVar;
    }

    public final String toString() {
        return "Arrangement [priority=" + this.f58830a + ", smallCount=" + this.f58832c + ", smallSize=" + this.f58831b + ", mediumCount=" + this.f58833d + ", mediumSize=" + this.f58834e + ", largeCount=" + this.f58836g + ", largeSize=" + this.f58835f + ", cost=" + this.f58837h + "]";
    }
}
