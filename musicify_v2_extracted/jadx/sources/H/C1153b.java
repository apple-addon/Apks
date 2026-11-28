package H;

/* JADX INFO: renamed from: H.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1153b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f5735a;

    /* JADX INFO: renamed from: H.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f5737b;

        public a(float f10, float f11) {
            this.f5736a = f10;
            this.f5737b = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f5736a, aVar.f5736a) == 0 && Float.compare(this.f5737b, aVar.f5737b) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f5737b) + (Float.hashCode(this.f5736a) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FlingResult(distanceCoefficient=");
            sb2.append(this.f5736a);
            sb2.append(", velocityCoefficient=");
            return C1151a.e(sb2, this.f5737b, ')');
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
        f5735a = fArr;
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

    public static a a(float f10) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        float fG = p425ui.j.g(f10, 0.0f, 1.0f);
        float f13 = 100;
        int i10 = (int) (f13 * fG);
        if (i10 < 100) {
            float f14 = i10 / f13;
            int i11 = i10 + 1;
            float f15 = i11 / f13;
            float[] fArr = f5735a;
            float f16 = fArr[i10];
            float f17 = (fArr[i11] - f16) / (f15 - f14);
            float fA = I6.P.a(fG, f14, f17, f16);
            f11 = f17;
            f12 = fA;
        }
        return new a(f12, f11);
    }
}
