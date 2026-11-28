package S0;

import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/i;", "Lo1/Y;", "LS0/h;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class i extends Y<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<X0.e, Unit> f18932a;

    /* JADX WARN: Multi-variable type inference failed */
    public i(p308oi.l<? super X0.e, Unit> lVar) {
        this.f18932a = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        h hVar = new h();
        hVar.f18931L = this.f18932a;
        return hVar;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((h) cVar).f18931L = this.f18932a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return this.f18932a == ((i) obj).f18932a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f18932a.hashCode();
    }
}
