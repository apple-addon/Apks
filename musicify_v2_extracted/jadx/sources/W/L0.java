package W;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/L0;", "Lo1/Y;", "LW/M0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class L0 extends p291o1.Y<M0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2640f0 f24424a;

    public L0(C2640f0 c2640f0) {
        this.f24424a = c2640f0;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new M0(this.f24424a);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((M0) cVar).f24427L = this.f24424a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L0) && kotlin.jvm.internal.l.c(this.f24424a, ((L0) obj).f24424a);
    }

    public final int hashCode() {
        return this.f24424a.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f24424a + ')';
    }
}
