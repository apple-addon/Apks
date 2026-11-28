package p170I;

/* JADX INFO: renamed from: I.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2137p extends AbstractC2146s {

    /* JADX INFO: renamed from: a */
    public float f6879a;

    /* JADX INFO: renamed from: b */
    public float f6880b;

    /* JADX INFO: renamed from: c */
    public final int f6881c = 2;

    public C2137p(float f10, float f11) {
        this.f6879a = f10;
        this.f6880b = f11;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: a */
    public final float mo3514a(int i10) {
        if (i10 == 0) {
            return this.f6879a;
        }
        if (i10 != 1) {
            return 0.0f;
        }
        return this.f6880b;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: b */
    public final int mo3515b() {
        return this.f6881c;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: c */
    public final AbstractC2146s mo3516c() {
        return new C2137p(0.0f, 0.0f);
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: d */
    public final void mo3517d() {
        this.f6879a = 0.0f;
        this.f6880b = 0.0f;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: e */
    public final void mo3518e(float f10, int i10) {
        if (i10 == 0) {
            this.f6879a = f10;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f6880b = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2137p)) {
            return false;
        }
        C2137p c2137p = (C2137p) obj;
        return c2137p.f6879a == this.f6879a && c2137p.f6880b == this.f6880b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6880b) + (Float.hashCode(this.f6879a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f6879a + ", v2 = " + this.f6880b;
    }
}
