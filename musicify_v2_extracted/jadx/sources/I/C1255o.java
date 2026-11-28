package I;

/* JADX INFO: renamed from: I.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1255o extends AbstractC1262s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6811b = 1;

    public C1255o(float f10) {
        this.f6810a = f10;
    }

    @Override // I.AbstractC1262s
    public final float a(int i10) {
        if (i10 == 0) {
            return this.f6810a;
        }
        return 0.0f;
    }

    @Override // I.AbstractC1262s
    public final int b() {
        return this.f6811b;
    }

    @Override // I.AbstractC1262s
    public final AbstractC1262s c() {
        return new C1255o(0.0f);
    }

    @Override // I.AbstractC1262s
    public final void d() {
        this.f6810a = 0.0f;
    }

    @Override // I.AbstractC1262s
    public final void e(float f10, int i10) {
        if (i10 == 0) {
            this.f6810a = f10;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1255o) && ((C1255o) obj).f6810a == this.f6810a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6810a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f6810a;
    }
}
