package S0;

import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/n;", "Lo1/Y;", "LS0/o;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n extends Y<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<X0.c, Unit> f18934a;

    /* JADX WARN: Multi-variable type inference failed */
    public n(p308oi.l<? super X0.c, Unit> lVar) {
        this.f18934a = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        o oVar = new o();
        oVar.f18935L = this.f18934a;
        return oVar;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((o) cVar).f18935L = this.f18934a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return this.f18934a == ((n) obj).f18934a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f18934a.hashCode();
    }
}
