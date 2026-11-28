package S;

import J3.C1358q;
import kotlin.Metadata;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/A0;", "Lo1/Y;", "LS/F0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class A0 extends p291o1.Y<F0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18548c;

    public A0() {
        throw null;
    }

    public A0(float f10, float f11, C0 c10) {
        this.f18546a = f10;
        this.f18547b = f11;
        this.f18548c = true;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        F0 f10 = new F0();
        f10.f18571L = this.f18546a;
        f10.f18572M = this.f18547b;
        f10.f18573Q = this.f18548c;
        return f10;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        F0 f10 = (F0) cVar;
        float f11 = f10.f18571L;
        float f12 = this.f18546a;
        boolean zE = O1.f.e(f11, f12);
        float f13 = this.f18547b;
        boolean z10 = this.f18548c;
        if (!zE || !O1.f.e(f10.f18572M, f13) || f10.f18573Q != z10) {
            p291o1.E eG = C5571k.g(f10);
            o1.E.c cVar2 = p291o1.E.f66463u0;
            eG.f0(false);
        }
        f10.f18571L = f12;
        f10.f18572M = f13;
        f10.f18573Q = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        A0 a10 = obj instanceof A0 ? (A0) obj : null;
        return a10 != null && O1.f.e(this.f18546a, a10.f18546a) && O1.f.e(this.f18547b, a10.f18547b) && this.f18548c == a10.f18548c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18548c) + F9.g.b(this.f18547b, Float.hashCode(this.f18546a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OffsetModifierElement(x=");
        C1358q.e(this.f18546a, ", y=", sb2);
        C1358q.e(this.f18547b, ", rtlAware=", sb2);
        return I8.a.a(sb2, this.f18548c, ')');
    }
}
