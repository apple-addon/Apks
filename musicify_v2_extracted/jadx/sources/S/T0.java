package S;

import J3.C1358q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements R0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f18673e;

    public T0(float f10, float f11, float f12, float f13) {
        this.f18670b = f10;
        this.f18671c = f11;
        this.f18672d = f12;
        this.f18673e = f13;
        if (!((f10 >= 0.0f) & (f11 >= 0.0f) & (f12 >= 0.0f)) || !(f13 >= 0.0f)) {
            T.a.a("Padding must be non-negative");
        }
    }

    @Override // S.R0
    public final float a() {
        return this.f18673e;
    }

    @Override // S.R0
    public final float b(O1.n nVar) {
        return nVar == O1.n.Ltr ? this.f18672d : this.f18670b;
    }

    @Override // S.R0
    public final float c(O1.n nVar) {
        return nVar == O1.n.Ltr ? this.f18670b : this.f18672d;
    }

    @Override // S.R0
    public final float d() {
        return this.f18671c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof T0)) {
            return false;
        }
        T0 t9 = (T0) obj;
        return O1.f.e(this.f18670b, t9.f18670b) && O1.f.e(this.f18671c, t9.f18671c) && O1.f.e(this.f18672d, t9.f18672d) && O1.f.e(this.f18673e, t9.f18673e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18673e) + F9.g.b(this.f18672d, F9.g.b(this.f18671c, Float.hashCode(this.f18670b) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaddingValues(start=");
        C1358q.e(this.f18670b, ", top=", sb2);
        C1358q.e(this.f18671c, ", end=", sb2);
        C1358q.e(this.f18672d, ", bottom=", sb2);
        sb2.append((Object) O1.f.g(this.f18673e));
        sb2.append(')');
        return sb2.toString();
    }
}
