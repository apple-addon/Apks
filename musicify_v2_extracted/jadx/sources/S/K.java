package S;

import J3.C1358q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18603d;

    public K(float f10, float f11, float f12, float f13) {
        this.f18600a = f10;
        this.f18601b = f11;
        this.f18602c = f12;
        this.f18603d = f13;
    }

    @Override // S.t1
    public final int a(O1.c cVar) {
        return cVar.x0(this.f18603d);
    }

    @Override // S.t1
    public final int b(O1.c cVar, O1.n nVar) {
        return cVar.x0(this.f18602c);
    }

    @Override // S.t1
    public final int c(O1.c cVar, O1.n nVar) {
        return cVar.x0(this.f18600a);
    }

    @Override // S.t1
    public final int d(O1.c cVar) {
        return cVar.x0(this.f18601b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k10 = (K) obj;
        return O1.f.e(this.f18600a, k10.f18600a) && O1.f.e(this.f18601b, k10.f18601b) && O1.f.e(this.f18602c, k10.f18602c) && O1.f.e(this.f18603d, k10.f18603d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18603d) + F9.g.b(this.f18602c, F9.g.b(this.f18601b, Float.hashCode(this.f18600a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets(left=");
        C1358q.e(this.f18600a, ", top=", sb2);
        C1358q.e(this.f18601b, ", right=", sb2);
        C1358q.e(this.f18602c, ", bottom=", sb2);
        sb2.append((Object) O1.f.g(this.f18603d));
        sb2.append(')');
        return sb2.toString();
    }
}
