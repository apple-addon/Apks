package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/f;", "Lo1/Y;", "LS/g;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2060f extends p291o1.Y<C2063g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18755b;

    public C2060f(float f10, boolean z10, p1.G0.a aVar) {
        this.f18754a = f10;
        this.f18755b = z10;
        if (f10 > 0.0f) {
            return;
        }
        T.a.a("aspectRatio " + f10 + " must be > 0");
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2063g c2063g = new C2063g();
        c2063g.f18766L = this.f18754a;
        c2063g.f18767M = this.f18755b;
        return c2063g;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2063g c2063g = (C2063g) cVar;
        c2063g.f18766L = this.f18754a;
        c2063g.f18767M = this.f18755b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C2060f c2060f = obj instanceof C2060f ? (C2060f) obj : null;
        if (c2060f != null && this.f18754a == c2060f.f18754a) {
            return this.f18755b == ((C2060f) obj).f18755b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18755b) + (Float.hashCode(this.f18754a) * 31);
    }
}
