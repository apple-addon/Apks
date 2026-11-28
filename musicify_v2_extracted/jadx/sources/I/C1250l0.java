package I;

/* JADX INFO: renamed from: I.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1250l0<T> implements E<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f6795c;

    public C1250l0() {
        this(null, 7);
    }

    @Override // I.InterfaceC1249l
    public final j1 a(S0 s10) {
        T t9 = this.f6795c;
        return new Df.d(this.f6793a, this.f6794b, t9 == null ? null : (AbstractC1262s) s10.a().invoke(t9));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1250l0) {
            C1250l0 c1250l0 = (C1250l0) obj;
            if (c1250l0.f6793a == this.f6793a && c1250l0.f6794b == this.f6794b && kotlin.jvm.internal.l.c(c1250l0.f6795c, this.f6795c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        T t9 = this.f6795c;
        return Float.hashCode(this.f6794b) + F9.g.b(this.f6793a, (t9 != null ? t9.hashCode() : 0) * 31, 31);
    }

    public C1250l0(float f10, float f11, T t9) {
        this.f6793a = f10;
        this.f6794b = f11;
        this.f6795c = t9;
    }

    public /* synthetic */ C1250l0(Object obj, int i10) {
        this(1.0f, 1500.0f, (i10 & 4) != 0 ? null : obj);
    }
}
