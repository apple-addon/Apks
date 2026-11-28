package p170I;

import p118F9.C1361g;

/* JADX INFO: renamed from: I.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2140q extends AbstractC2146s {

    /* JADX INFO: renamed from: a */
    public float f6894a;

    /* JADX INFO: renamed from: b */
    public float f6895b;

    /* JADX INFO: renamed from: c */
    public float f6896c;

    /* JADX INFO: renamed from: d */
    public final int f6897d = 3;

    public C2140q(float f10, float f11, float f12) {
        this.f6894a = f10;
        this.f6895b = f11;
        this.f6896c = f12;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: a */
    public final float mo3514a(int i10) {
        if (i10 == 0) {
            return this.f6894a;
        }
        if (i10 == 1) {
            return this.f6895b;
        }
        if (i10 != 2) {
            return 0.0f;
        }
        return this.f6896c;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: b */
    public final int mo3515b() {
        return this.f6897d;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: c */
    public final AbstractC2146s mo3516c() {
        return new C2140q(0.0f, 0.0f, 0.0f);
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: d */
    public final void mo3517d() {
        this.f6894a = 0.0f;
        this.f6895b = 0.0f;
        this.f6896c = 0.0f;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: e */
    public final void mo3518e(float f10, int i10) {
        if (i10 == 0) {
            this.f6894a = f10;
        } else if (i10 == 1) {
            this.f6895b = f10;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f6896c = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2140q)) {
            return false;
        }
        C2140q c2140q = (C2140q) obj;
        return c2140q.f6894a == this.f6894a && c2140q.f6895b == this.f6895b && c2140q.f6896c == this.f6896c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6896c) + C1361g.m2290b(this.f6895b, Float.hashCode(this.f6894a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f6894a + ", v2 = " + this.f6895b + ", v3 = " + this.f6896c;
    }
}
