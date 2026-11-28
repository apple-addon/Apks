package S;

import kotlin.Metadata;
import p252m1.C5461o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/D1;", "Lo1/Y;", "LS/d1$a;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class D1 extends p291o1.Y<AbstractC2056d1.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5461o f18562a;

    public D1(C5461o c5461o) {
        this.f18562a = c5461o;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        AbstractC2056d1.a aVar = new AbstractC2056d1.a();
        aVar.f18730L = this.f18562a;
        return aVar;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((AbstractC2056d1.a) cVar).f18730L = this.f18562a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        D1 d10 = obj instanceof D1 ? (D1) obj : null;
        if (d10 == null) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f18562a, d10.f18562a);
    }

    public final int hashCode() {
        return this.f18562a.hashCode();
    }
}
