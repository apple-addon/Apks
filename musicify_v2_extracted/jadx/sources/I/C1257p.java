package I;

/* JADX INFO: renamed from: I.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1257p extends AbstractC1262s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6816c = 2;

    public C1257p(float f10, float f11) {
        this.f6814a = f10;
        this.f6815b = f11;
    }

    @Override // I.AbstractC1262s
    public final float a(int i10) {
        if (i10 == 0) {
            return this.f6814a;
        }
        if (i10 != 1) {
            return 0.0f;
        }
        return this.f6815b;
    }

    @Override // I.AbstractC1262s
    public final int b() {
        return this.f6816c;
    }

    @Override // I.AbstractC1262s
    public final AbstractC1262s c() {
        return new C1257p(0.0f, 0.0f);
    }

    @Override // I.AbstractC1262s
    public final void d() {
        this.f6814a = 0.0f;
        this.f6815b = 0.0f;
    }

    @Override // I.AbstractC1262s
    public final void e(float f10, int i10) {
        if (i10 == 0) {
            this.f6814a = f10;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f6815b = f10;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1257p)) {
            return false;
        }
        C1257p c1257p = (C1257p) obj;
        return c1257p.f6814a == this.f6814a && c1257p.f6815b == this.f6815b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6815b) + (Float.hashCode(this.f6814a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f6814a + ", v2 = " + this.f6815b;
    }
}
