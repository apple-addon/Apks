package p479X1;

/* JADX INFO: renamed from: X1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7587n implements InterfaceC7586m {

    /* JADX INFO: renamed from: a */
    public float f25808a;

    /* JADX INFO: renamed from: b */
    public float f25809b;

    /* JADX INFO: renamed from: c */
    public float f25810c;

    /* JADX INFO: renamed from: d */
    public float f25811d;

    /* JADX INFO: renamed from: e */
    public float f25812e;

    /* JADX INFO: renamed from: f */
    public float f25813f;

    /* JADX INFO: renamed from: g */
    public float f25814g;

    /* JADX INFO: renamed from: h */
    public float f25815h;

    /* JADX INFO: renamed from: i */
    public float f25816i;

    /* JADX INFO: renamed from: j */
    public int f25817j;

    /* JADX INFO: renamed from: k */
    public boolean f25818k;

    /* JADX INFO: renamed from: l */
    public float f25819l;

    /* JADX INFO: renamed from: m */
    public float f25820m;

    /* JADX INFO: renamed from: n */
    public float f25821n;

    @Override // p479X1.InterfaceC7586m
    /* JADX INFO: renamed from: a */
    public final float mo10083a() {
        return this.f25818k ? -m10085c(this.f25821n) : m10085c(this.f25821n);
    }

    @Override // p479X1.InterfaceC7586m
    /* JADX INFO: renamed from: b */
    public final boolean mo10084b() {
        return mo10083a() < 1.0E-5f && Math.abs(this.f25816i - this.f25820m) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: c */
    public final float m10085c(float f10) {
        float f11 = this.f25811d;
        if (f10 <= f11) {
            float f12 = this.f25808a;
            return (((this.f25809b - f12) * f10) / f11) + f12;
        }
        int i10 = this.f25817j;
        if (i10 == 1) {
            return 0.0f;
        }
        float f13 = f10 - f11;
        float f14 = this.f25812e;
        if (f13 < f14) {
            float f15 = this.f25809b;
            return (((this.f25810c - f15) * f13) / f14) + f15;
        }
        if (i10 == 2) {
            return 0.0f;
        }
        float f16 = f13 - f14;
        float f17 = this.f25813f;
        if (f16 >= f17) {
            return 0.0f;
        }
        float f18 = this.f25810c;
        return f18 - ((f16 * f18) / f17);
    }

    /* JADX INFO: renamed from: d */
    public final void m10086d(float f10, float f11, float f12, float f13, float f14) {
        this.f25816i = f11;
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f25817j = 2;
                this.f25808a = f10;
                this.f25809b = fSqrt;
                this.f25810c = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.f25811d = f17;
                this.f25812e = fSqrt / f12;
                this.f25814g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f25815h = f11;
                this.f25816i = f11;
                return;
            }
            this.f25817j = 3;
            this.f25808a = f10;
            this.f25809b = f13;
            this.f25810c = f13;
            float f18 = (f13 - f10) / f12;
            this.f25811d = f18;
            float f19 = f13 / f12;
            this.f25813f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f25812e = ((f11 - f20) - f21) / f13;
            this.f25814g = f20;
            this.f25815h = f11 - f21;
            this.f25816i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f25817j = 1;
            this.f25808a = f10;
            this.f25809b = 0.0f;
            this.f25814g = f11;
            this.f25811d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f25817j = 2;
            this.f25808a = f10;
            this.f25809b = f10;
            this.f25810c = 0.0f;
            this.f25814g = f22;
            this.f25815h = f11;
            this.f25811d = f23;
            this.f25812e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f10 * f10) / 2.0f) + (f12 * f11));
        float f24 = (fSqrt2 - f10) / f12;
        this.f25811d = f24;
        float f25 = fSqrt2 / f12;
        this.f25812e = f25;
        if (fSqrt2 < f13) {
            this.f25817j = 2;
            this.f25808a = f10;
            this.f25809b = fSqrt2;
            this.f25810c = 0.0f;
            this.f25811d = f24;
            this.f25812e = f25;
            this.f25814g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f25815h = f11;
            return;
        }
        this.f25817j = 3;
        this.f25808a = f10;
        this.f25809b = f13;
        this.f25810c = f13;
        float f26 = (f13 - f10) / f12;
        this.f25811d = f26;
        float f27 = f13 / f12;
        this.f25813f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f25812e = ((f11 - f28) - f29) / f13;
        this.f25814g = f28;
        this.f25815h = f11 - f29;
        this.f25816i = f11;
    }

    @Override // p479X1.InterfaceC7586m
    public final float getInterpolation(float f10) {
        float f11;
        float f12 = this.f25811d;
        if (f10 <= f12) {
            float f13 = this.f25808a;
            f11 = ((((this.f25809b - f13) * f10) * f10) / (f12 * 2.0f)) + (f13 * f10);
        } else {
            int i10 = this.f25817j;
            if (i10 == 1) {
                f11 = this.f25814g;
            } else {
                float f14 = f10 - f12;
                float f15 = this.f25812e;
                if (f14 < f15) {
                    float f16 = this.f25814g;
                    float f17 = this.f25809b;
                    f11 = ((((this.f25810c - f17) * f14) * f14) / (f15 * 2.0f)) + (f17 * f14) + f16;
                } else if (i10 == 2) {
                    f11 = this.f25815h;
                } else {
                    float f18 = f14 - f15;
                    float f19 = this.f25813f;
                    if (f18 <= f19) {
                        float f20 = this.f25815h;
                        float f21 = this.f25810c * f18;
                        f11 = (f20 + f21) - ((f21 * f18) / (f19 * 2.0f));
                    } else {
                        f11 = this.f25816i;
                    }
                }
            }
        }
        this.f25820m = f11;
        this.f25821n = f10;
        boolean z10 = this.f25818k;
        float f22 = this.f25819l;
        return z10 ? f22 - f11 : f22 + f11;
    }
}
