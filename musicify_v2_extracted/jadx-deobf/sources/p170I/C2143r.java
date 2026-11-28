package p170I;

import p118F9.C1361g;

/* JADX INFO: renamed from: I.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2143r extends AbstractC2146s {

    /* JADX INFO: renamed from: a */
    public float f6905a;

    /* JADX INFO: renamed from: b */
    public float f6906b;

    /* JADX INFO: renamed from: c */
    public float f6907c;

    /* JADX INFO: renamed from: d */
    public float f6908d;

    /* JADX INFO: renamed from: e */
    public final int f6909e = 4;

    public C2143r(float f10, float f11, float f12, float f13) {
        this.f6905a = f10;
        this.f6906b = f11;
        this.f6907c = f12;
        this.f6908d = f13;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: a */
    public final float mo3514a(int i10) {
        if (i10 == 0) {
            return this.f6905a;
        }
        if (i10 == 1) {
            return this.f6906b;
        }
        if (i10 == 2) {
            return this.f6907c;
        }
        if (i10 != 3) {
            return 0.0f;
        }
        return this.f6908d;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: b */
    public final int mo3515b() {
        return this.f6909e;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: c */
    public final AbstractC2146s mo3516c() {
        return new C2143r(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: d */
    public final void mo3517d() {
        this.f6905a = 0.0f;
        this.f6906b = 0.0f;
        this.f6907c = 0.0f;
        this.f6908d = 0.0f;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: e */
    public final void mo3518e(float f10, int i10) {
        if (i10 == 0) {
            this.f6905a = f10;
            return;
        }
        if (i10 == 1) {
            this.f6906b = f10;
        } else if (i10 == 2) {
            this.f6907c = f10;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f6908d = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2143r)) {
            return false;
        }
        C2143r c2143r = (C2143r) obj;
        return c2143r.f6905a == this.f6905a && c2143r.f6906b == this.f6906b && c2143r.f6907c == this.f6907c && c2143r.f6908d == this.f6908d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6908d) + C1361g.m2290b(this.f6907c, C1361g.m2290b(this.f6906b, Float.hashCode(this.f6905a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f6905a + ", v2 = " + this.f6906b + ", v3 = " + this.f6907c + ", v4 = " + this.f6908d;
    }
}
