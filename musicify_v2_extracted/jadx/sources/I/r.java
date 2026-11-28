package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC1262s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6844e = 4;

    public r(float f10, float f11, float f12, float f13) {
        this.f6840a = f10;
        this.f6841b = f11;
        this.f6842c = f12;
        this.f6843d = f13;
    }

    @Override // I.AbstractC1262s
    public final float a(int i10) {
        if (i10 == 0) {
            return this.f6840a;
        }
        if (i10 == 1) {
            return this.f6841b;
        }
        if (i10 == 2) {
            return this.f6842c;
        }
        if (i10 != 3) {
            return 0.0f;
        }
        return this.f6843d;
    }

    @Override // I.AbstractC1262s
    public final int b() {
        return this.f6844e;
    }

    @Override // I.AbstractC1262s
    public final AbstractC1262s c() {
        return new r(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // I.AbstractC1262s
    public final void d() {
        this.f6840a = 0.0f;
        this.f6841b = 0.0f;
        this.f6842c = 0.0f;
        this.f6843d = 0.0f;
    }

    @Override // I.AbstractC1262s
    public final void e(float f10, int i10) {
        if (i10 == 0) {
            this.f6840a = f10;
            return;
        }
        if (i10 == 1) {
            this.f6841b = f10;
        } else if (i10 == 2) {
            this.f6842c = f10;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f6843d = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return rVar.f6840a == this.f6840a && rVar.f6841b == this.f6841b && rVar.f6842c == this.f6842c && rVar.f6843d == this.f6843d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6843d) + F9.g.b(this.f6842c, F9.g.b(this.f6841b, Float.hashCode(this.f6840a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f6840a + ", v2 = " + this.f6841b + ", v3 = " + this.f6842c + ", v4 = " + this.f6843d;
    }
}
