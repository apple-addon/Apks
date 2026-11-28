package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f25464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f25465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f25466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f25467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f25468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f25469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f25470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f25471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25474k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f25475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f25476n;

    @Override // X1.m
    public final float a() {
        return this.f25474k ? -c(this.f25476n) : c(this.f25476n);
    }

    @Override // X1.m
    public final boolean b() {
        return a() < 1.0E-5f && Math.abs(this.f25472i - this.f25475m) < 1.0E-5f;
    }

    public final float c(float f10) {
        float f11 = this.f25467d;
        if (f10 <= f11) {
            float f12 = this.f25464a;
            return (((this.f25465b - f12) * f10) / f11) + f12;
        }
        int i10 = this.f25473j;
        if (i10 == 1) {
            return 0.0f;
        }
        float f13 = f10 - f11;
        float f14 = this.f25468e;
        if (f13 < f14) {
            float f15 = this.f25465b;
            return (((this.f25466c - f15) * f13) / f14) + f15;
        }
        if (i10 == 2) {
            return 0.0f;
        }
        float f16 = f13 - f14;
        float f17 = this.f25469f;
        if (f16 >= f17) {
            return 0.0f;
        }
        float f18 = this.f25466c;
        return f18 - ((f16 * f18) / f17);
    }

    public final void d(float f10, float f11, float f12, float f13, float f14) {
        this.f25472i = f11;
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f25473j = 2;
                this.f25464a = f10;
                this.f25465b = fSqrt;
                this.f25466c = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.f25467d = f17;
                this.f25468e = fSqrt / f12;
                this.f25470g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f25471h = f11;
                this.f25472i = f11;
                return;
            }
            this.f25473j = 3;
            this.f25464a = f10;
            this.f25465b = f13;
            this.f25466c = f13;
            float f18 = (f13 - f10) / f12;
            this.f25467d = f18;
            float f19 = f13 / f12;
            this.f25469f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f25468e = ((f11 - f20) - f21) / f13;
            this.f25470g = f20;
            this.f25471h = f11 - f21;
            this.f25472i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f25473j = 1;
            this.f25464a = f10;
            this.f25465b = 0.0f;
            this.f25470g = f11;
            this.f25467d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f25473j = 2;
            this.f25464a = f10;
            this.f25465b = f10;
            this.f25466c = 0.0f;
            this.f25470g = f22;
            this.f25471h = f11;
            this.f25467d = f23;
            this.f25468e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f10 * f10) / 2.0f) + (f12 * f11));
        float f24 = (fSqrt2 - f10) / f12;
        this.f25467d = f24;
        float f25 = fSqrt2 / f12;
        this.f25468e = f25;
        if (fSqrt2 < f13) {
            this.f25473j = 2;
            this.f25464a = f10;
            this.f25465b = fSqrt2;
            this.f25466c = 0.0f;
            this.f25467d = f24;
            this.f25468e = f25;
            this.f25470g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f25471h = f11;
            return;
        }
        this.f25473j = 3;
        this.f25464a = f10;
        this.f25465b = f13;
        this.f25466c = f13;
        float f26 = (f13 - f10) / f12;
        this.f25467d = f26;
        float f27 = f13 / f12;
        this.f25469f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f25468e = ((f11 - f28) - f29) / f13;
        this.f25470g = f28;
        this.f25471h = f11 - f29;
        this.f25472i = f11;
    }

    @Override // X1.m
    public final float getInterpolation(float f10) {
        float f11;
        float f12 = this.f25467d;
        if (f10 <= f12) {
            float f13 = this.f25464a;
            f11 = ((((this.f25465b - f13) * f10) * f10) / (f12 * 2.0f)) + (f13 * f10);
        } else {
            int i10 = this.f25473j;
            if (i10 == 1) {
                f11 = this.f25470g;
            } else {
                float f14 = f10 - f12;
                float f15 = this.f25468e;
                if (f14 < f15) {
                    float f16 = this.f25470g;
                    float f17 = this.f25465b;
                    f11 = ((((this.f25466c - f17) * f14) * f14) / (f15 * 2.0f)) + (f17 * f14) + f16;
                } else if (i10 == 2) {
                    f11 = this.f25471h;
                } else {
                    float f18 = f14 - f15;
                    float f19 = this.f25469f;
                    if (f18 <= f19) {
                        float f20 = this.f25471h;
                        float f21 = this.f25466c * f18;
                        f11 = (f20 + f21) - ((f21 * f18) / (f19 * 2.0f));
                    } else {
                        f11 = this.f25472i;
                    }
                }
            }
        }
        this.f25475m = f11;
        this.f25476n = f10;
        boolean z10 = this.f25474k;
        float f22 = this.l;
        return z10 ? f22 - f11 : f22 + f11;
    }
}
