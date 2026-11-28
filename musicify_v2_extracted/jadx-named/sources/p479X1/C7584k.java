package p479X1;

/* JADX INFO: renamed from: X1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7584k implements InterfaceC7586m {

    /* JADX INFO: renamed from: a */
    public double f25798a;

    /* JADX INFO: renamed from: b */
    public double f25799b;

    /* JADX INFO: renamed from: c */
    public double f25800c;

    /* JADX INFO: renamed from: d */
    public float f25801d;

    /* JADX INFO: renamed from: e */
    public float f25802e;

    /* JADX INFO: renamed from: f */
    public float f25803f;

    /* JADX INFO: renamed from: g */
    public float f25804g;

    /* JADX INFO: renamed from: h */
    public float f25805h;

    /* JADX INFO: renamed from: i */
    public int f25806i;

    @Override // p479X1.InterfaceC7586m
    /* JADX INFO: renamed from: a */
    public final float mo10083a() {
        return 0.0f;
    }

    @Override // p479X1.InterfaceC7586m
    /* JADX INFO: renamed from: b */
    public final boolean mo10084b() {
        double d10 = ((double) this.f25802e) - this.f25800c;
        double d11 = this.f25799b;
        double d12 = this.f25803f;
        return Math.sqrt((((d11 * d10) * d10) + ((d12 * d12) * ((double) this.f25804g))) / d11) <= ((double) this.f25805h);
    }

    @Override // p479X1.InterfaceC7586m
    public final float getInterpolation(float f10) {
        double d10 = f10 - this.f25801d;
        if (d10 > 0.0d) {
            double d11 = this.f25799b;
            double d12 = this.f25798a;
            int iSqrt = (int) ((9.0d / ((Math.sqrt(d11 / ((double) this.f25804g)) * d10) * 4.0d)) + 1.0d);
            double d13 = d10 / ((double) iSqrt);
            int i10 = 0;
            while (i10 < iSqrt) {
                float f11 = this.f25802e;
                double d14 = f11;
                double d15 = this.f25800c;
                double d16 = d13;
                float f12 = this.f25803f;
                double d17 = f12;
                double d18 = ((-d11) * (d14 - d15)) - (d12 * d17);
                double d19 = this.f25804g;
                double d20 = (((d18 / d19) * d16) / 2.0d) + d17;
                double d21 = ((((-((((d16 * d20) / 2.0d) + d14) - d15)) * d11) - (d20 * d12)) / d19) * d16;
                float f13 = f12 + ((float) d21);
                this.f25803f = f13;
                float f14 = f11 + ((float) (((d21 / 2.0d) + d17) * d16));
                this.f25802e = f14;
                int i11 = this.f25806i;
                if (i11 > 0) {
                    if (f14 < 0.0f && (i11 & 1) == 1) {
                        this.f25802e = -f14;
                        this.f25803f = -f13;
                    }
                    float f15 = this.f25802e;
                    if (f15 > 1.0f && (i11 & 2) == 2) {
                        this.f25802e = 2.0f - f15;
                        this.f25803f = -this.f25803f;
                    }
                }
                i10++;
                d13 = d16;
            }
        }
        this.f25801d = f10;
        if (mo10084b()) {
            this.f25802e = (float) this.f25800c;
        }
        return this.f25802e;
    }
}
