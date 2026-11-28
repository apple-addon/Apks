package I;

/* JADX INFO: renamed from: I.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1259q extends AbstractC1262s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6832d = 3;

    public C1259q(float f10, float f11, float f12) {
        this.f6829a = f10;
        this.f6830b = f11;
        this.f6831c = f12;
    }

    @Override // I.AbstractC1262s
    public final float a(int i10) {
        if (i10 == 0) {
            return this.f6829a;
        }
        if (i10 == 1) {
            return this.f6830b;
        }
        if (i10 != 2) {
            return 0.0f;
        }
        return this.f6831c;
    }

    @Override // I.AbstractC1262s
    public final int b() {
        return this.f6832d;
    }

    @Override // I.AbstractC1262s
    public final AbstractC1262s c() {
        return new C1259q(0.0f, 0.0f, 0.0f);
    }

    @Override // I.AbstractC1262s
    public final void d() {
        this.f6829a = 0.0f;
        this.f6830b = 0.0f;
        this.f6831c = 0.0f;
    }

    @Override // I.AbstractC1262s
    public final void e(float f10, int i10) {
        if (i10 == 0) {
            this.f6829a = f10;
        } else if (i10 == 1) {
            this.f6830b = f10;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f6831c = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1259q)) {
            return false;
        }
        C1259q c1259q = (C1259q) obj;
        return c1259q.f6829a == this.f6829a && c1259q.f6830b == this.f6830b && c1259q.f6831c == this.f6831c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6831c) + F9.g.b(this.f6830b, Float.hashCode(this.f6829a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f6829a + ", v2 = " + this.f6830b + ", v3 = " + this.f6831c;
    }
}
