package p150H;

import p177I6.C2282P;
import p902ui.C23539j;

/* JADX INFO: renamed from: H.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1790b {

    /* JADX INFO: renamed from: a */
    public static final float[] f5781a;

    /* JADX INFO: renamed from: H.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final float f5782a;

        /* JADX INFO: renamed from: b */
        public final float f5783b;

        public a(float f10, float f11) {
            this.f5782a = f10;
            this.f5783b = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f5782a, aVar.f5782a) == 0 && Float.compare(this.f5783b, aVar.f5783b) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f5783b) + (Float.hashCode(this.f5782a) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FlingResult(distanceCoefficient=");
            sb2.append(this.f5782a);
            sb2.append(", velocityCoefficient=");
            return C1787a.m3019e(sb2, this.f5783b, ')');
        }
    }

    static {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float[] fArr = new float[101];
        f5781a = fArr;
        float[] fArr2 = new float[101];
        float f19 = 0.0f;
        int i10 = 0;
        float f20 = 0.0f;
        while (true) {
            float f21 = 1.0f;
            if (i10 >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f22 = i10 / 100;
            float f23 = 1.0f;
            while (true) {
                f10 = ((f23 - f19) / 2.0f) + f19;
                f11 = f21 - f10;
                f12 = f10 * 3.0f * f11;
                f13 = f10 * f10 * f10;
                float f24 = (((f10 * 0.35000002f) + (f11 * 0.175f)) * f12) + f13;
                f14 = f21;
                if (Math.abs(f24 - f22) < 1.0E-5d) {
                    break;
                }
                if (f24 > f22) {
                    f23 = f10;
                } else {
                    f19 = f10;
                }
                f21 = f14;
            }
            float f25 = 0.5f;
            fArr[i10] = (((f11 * 0.5f) + f10) * f12) + f13;
            float f26 = f14;
            while (true) {
                f15 = ((f26 - f20) / 2.0f) + f20;
                f16 = f14 - f15;
                f17 = f15 * 3.0f * f16;
                f18 = f15 * f15 * f15;
                float f27 = (((f16 * f25) + f15) * f17) + f18;
                float f28 = f26;
                if (Math.abs(f27 - f22) >= 1.0E-5d) {
                    if (f27 > f22) {
                        f26 = f15;
                    } else {
                        f20 = f15;
                        f26 = f28;
                    }
                    f25 = 0.5f;
                }
            }
            fArr2[i10] = (((f15 * 0.35000002f) + (f16 * 0.175f)) * f17) + f18;
            i10++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m3026a(float f10) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        float fM29859g = C23539j.m29859g(f10, 0.0f, 1.0f);
        float f13 = 100;
        int i10 = (int) (f13 * fM29859g);
        if (i10 < 100) {
            float f14 = i10 / f13;
            int i11 = i10 + 1;
            float f15 = i11 / f13;
            float[] fArr = f5781a;
            float f16 = fArr[i10];
            float f17 = (fArr[i11] - f16) / (f15 - f14);
            float fM3637a = C2282P.m3637a(fM29859g, f14, f17, f16);
            f11 = f17;
            f12 = fM3637a;
        }
        return new a(f12, f11);
    }
}
