package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/e1;", "Lo1/Y;", "LS/g1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2059e1 extends p291o1.Y<C2065g1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18753e;

    public C2059e1() {
        throw null;
    }

    public C2059e1(float f10, float f11, float f12, float f13, boolean z10, p1.G0.a aVar) {
        this.f18749a = f10;
        this.f18750b = f11;
        this.f18751c = f12;
        this.f18752d = f13;
        this.f18753e = z10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2065g1 c2065g1 = new C2065g1();
        c2065g1.f18770L = this.f18749a;
        c2065g1.f18771M = this.f18750b;
        c2065g1.f18772Q = this.f18751c;
        c2065g1.f18773T = this.f18752d;
        c2065g1.f18774U = this.f18753e;
        return c2065g1;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2065g1 c2065g1 = (C2065g1) cVar;
        c2065g1.f18770L = this.f18749a;
        c2065g1.f18771M = this.f18750b;
        c2065g1.f18772Q = this.f18751c;
        c2065g1.f18773T = this.f18752d;
        c2065g1.f18774U = this.f18753e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2059e1)) {
            return false;
        }
        C2059e1 c2059e1 = (C2059e1) obj;
        return O1.f.e(this.f18749a, c2059e1.f18749a) && O1.f.e(this.f18750b, c2059e1.f18750b) && O1.f.e(this.f18751c, c2059e1.f18751c) && O1.f.e(this.f18752d, c2059e1.f18752d) && this.f18753e == c2059e1.f18753e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18753e) + F9.g.b(this.f18752d, F9.g.b(this.f18751c, F9.g.b(this.f18750b, Float.hashCode(this.f18749a) * 31, 31), 31), 31);
    }

    public /* synthetic */ C2059e1(float f10, float f11, float f12, float f13, boolean z10, p1.G0.a aVar, int i10) {
        this((i10 & 1) != 0 ? Float.NaN : f10, (i10 & 2) != 0 ? Float.NaN : f11, (i10 & 4) != 0 ? Float.NaN : f12, (i10 & 8) != 0 ? Float.NaN : f13, z10, aVar);
    }
}
