package S;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/C;", "Lo1/Y;", "LS/D;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C extends p291o1.Y<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<t1, Unit> f18558a;

    public C(p308oi.l lVar, p1.G0.a aVar) {
        this.f18558a = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        D d10 = new D();
        d10.f18561Q = this.f18558a;
        return d10;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        D d10 = (D) cVar;
        p308oi.l<? super t1, Unit> lVar = d10.f18561Q;
        p308oi.l<t1, Unit> lVar2 = this.f18558a;
        if (lVar2 != lVar) {
            d10.f18561Q = lVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C) && ((C) obj).f18558a == this.f18558a;
    }

    public final int hashCode() {
        return this.f18558a.hashCode();
    }
}
