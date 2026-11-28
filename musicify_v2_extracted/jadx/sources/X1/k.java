package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f25454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f25455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f25456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f25457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f25458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f25459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f25460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f25461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25462i;

    @Override // X1.m
    public final float a() {
        return 0.0f;
    }

    @Override // X1.m
    public final boolean b() {
        double d10 = ((double) this.f25458e) - this.f25456c;
        double d11 = this.f25455b;
        double d12 = this.f25459f;
        return Math.sqrt((((d11 * d10) * d10) + ((d12 * d12) * ((double) this.f25460g))) / d11) <= ((double) this.f25461h);
    }

    @Override // X1.m
    public final float getInterpolation(float f10) {
        double d10 = f10 - this.f25457d;
        if (d10 > 0.0d) {
            double d11 = this.f25455b;
            double d12 = this.f25454a;
            int iSqrt = (int) ((9.0d / ((Math.sqrt(d11 / ((double) this.f25460g)) * d10) * 4.0d)) + 1.0d);
            double d13 = d10 / ((double) iSqrt);
            int i10 = 0;
            while (i10 < iSqrt) {
                float f11 = this.f25458e;
                double d14 = f11;
                double d15 = this.f25456c;
                double d16 = d13;
                float f12 = this.f25459f;
                double d17 = f12;
                double d18 = ((-d11) * (d14 - d15)) - (d12 * d17);
                double d19 = this.f25460g;
                double d20 = (((d18 / d19) * d16) / 2.0d) + d17;
                double d21 = ((((-((((d16 * d20) / 2.0d) + d14) - d15)) * d11) - (d20 * d12)) / d19) * d16;
                float f13 = f12 + ((float) d21);
                this.f25459f = f13;
                float f14 = f11 + ((float) (((d21 / 2.0d) + d17) * d16));
                this.f25458e = f14;
                int i11 = this.f25462i;
                if (i11 > 0) {
                    if (f14 < 0.0f && (i11 & 1) == 1) {
                        this.f25458e = -f14;
                        this.f25459f = -f13;
                    }
                    float f15 = this.f25458e;
                    if (f15 > 1.0f && (i11 & 2) == 2) {
                        this.f25458e = 2.0f - f15;
                        this.f25459f = -this.f25459f;
                    }
                }
                i10++;
                d13 = d16;
            }
        }
        this.f25457d = f10;
        if (b()) {
            this.f25458e = (float) this.f25456c;
        }
        return this.f25458e;
    }
}
