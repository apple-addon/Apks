package p338Q2;

/* JADX INFO: renamed from: Q2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4724e {

    /* JADX INFO: renamed from: a */
    public double f15842a;

    /* JADX INFO: renamed from: b */
    public double f15843b;

    /* JADX INFO: renamed from: c */
    public boolean f15844c;

    /* JADX INFO: renamed from: d */
    public double f15845d;

    /* JADX INFO: renamed from: e */
    public double f15846e;

    /* JADX INFO: renamed from: f */
    public double f15847f;

    /* JADX INFO: renamed from: g */
    public double f15848g;

    /* JADX INFO: renamed from: h */
    public double f15849h;

    /* JADX INFO: renamed from: i */
    public double f15850i;

    /* JADX INFO: renamed from: j */
    public final AbstractC4721b.h f15851j;

    public C4724e() {
        this.f15842a = Math.sqrt(1500.0d);
        this.f15843b = 0.5d;
        this.f15844c = false;
        this.f15850i = Double.MAX_VALUE;
        this.f15851j = new AbstractC4721b.h();
    }

    /* JADX INFO: renamed from: a */
    public final void m7020a(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f15843b = f10;
        this.f15844c = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m7021b(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f15842a = Math.sqrt(f10);
        this.f15844c = false;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC4721b.h m7022c(double d10, double d11, long j10) {
        double dSin;
        double dCos;
        if (!this.f15844c) {
            if (this.f15850i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d12 = this.f15843b;
            if (d12 > 1.0d) {
                double d13 = this.f15842a;
                this.f15847f = (Math.sqrt((d12 * d12) - 1.0d) * d13) + ((-d12) * d13);
                double d14 = this.f15843b;
                double d15 = this.f15842a;
                this.f15848g = ((-d14) * d15) - (Math.sqrt((d14 * d14) - 1.0d) * d15);
            } else if (d12 >= 0.0d && d12 < 1.0d) {
                this.f15849h = Math.sqrt(1.0d - (d12 * d12)) * this.f15842a;
            }
            this.f15844c = true;
        }
        double d16 = j10 / 1000.0d;
        double d17 = d10 - this.f15850i;
        double d18 = this.f15843b;
        if (d18 > 1.0d) {
            double d19 = this.f15848g;
            double d20 = ((d19 * d17) - d11) / (d19 - this.f15847f);
            double d21 = d17 - d20;
            dSin = (Math.pow(2.718281828459045d, this.f15847f * d16) * d20) + (Math.pow(2.718281828459045d, d19 * d16) * d21);
            double d22 = this.f15848g;
            double dPow = Math.pow(2.718281828459045d, d22 * d16) * d21 * d22;
            double d23 = this.f15847f;
            dCos = (Math.pow(2.718281828459045d, d23 * d16) * d20 * d23) + dPow;
        } else if (d18 == 1.0d) {
            double d24 = this.f15842a;
            double d25 = (d24 * d17) + d11;
            double d26 = (d25 * d16) + d17;
            double dPow2 = Math.pow(2.718281828459045d, (-d24) * d16) * d26;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f15842a) * d16) * d26;
            double d27 = -this.f15842a;
            dCos = (Math.pow(2.718281828459045d, d27 * d16) * d25) + (dPow3 * d27);
            dSin = dPow2;
        } else {
            double d28 = 1.0d / this.f15849h;
            double d29 = this.f15842a;
            double d30 = ((d18 * d29 * d17) + d11) * d28;
            dSin = ((Math.sin(this.f15849h * d16) * d30) + (Math.cos(this.f15849h * d16) * d17)) * Math.pow(2.718281828459045d, (-d18) * d29 * d16);
            double d31 = this.f15842a;
            double d32 = this.f15843b;
            double d33 = (-d31) * dSin * d32;
            double dPow4 = Math.pow(2.718281828459045d, (-d32) * d31 * d16);
            double d34 = this.f15849h;
            double dSin2 = Math.sin(d34 * d16) * (-d34) * d17;
            double d35 = this.f15849h;
            dCos = (((Math.cos(d35 * d16) * d30 * d35) + dSin2) * dPow4) + d33;
        }
        float f10 = (float) (dSin + this.f15850i);
        AbstractC4721b.h hVar = this.f15851j;
        hVar.f15836a = f10;
        hVar.f15837b = (float) dCos;
        return hVar;
    }

    public C4724e(float f10) {
        this.f15842a = Math.sqrt(1500.0d);
        this.f15843b = 0.5d;
        this.f15844c = false;
        this.f15851j = new AbstractC4721b.h();
        this.f15850i = f10;
    }
}
