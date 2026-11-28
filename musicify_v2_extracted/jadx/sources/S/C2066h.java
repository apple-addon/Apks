package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/h;", "Lo1/Y;", "LS/i;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2066h extends p291o1.Y<C2069i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e f18775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18776b;

    public C2066h(O0.e eVar, boolean z10, p1.G0.a aVar) {
        this.f18775a = eVar;
        this.f18776b = z10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2069i c2069i = new C2069i();
        c2069i.f18780L = this.f18775a;
        c2069i.f18781M = this.f18776b;
        return c2069i;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2069i c2069i = (C2069i) cVar;
        c2069i.f18780L = this.f18775a;
        c2069i.f18781M = this.f18776b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C2066h c2066h = obj instanceof C2066h ? (C2066h) obj : null;
        return c2066h != null && kotlin.jvm.internal.l.c(this.f18775a, c2066h.f18775a) && this.f18776b == c2066h.f18776b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18776b) + (this.f18775a.hashCode() * 31);
    }
}
