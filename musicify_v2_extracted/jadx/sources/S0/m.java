package S0;

import kotlin.Metadata;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/m;", "Lo1/Y;", "LS0/d;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class m extends Y<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<f, p248lh.f> f18933a;

    /* JADX WARN: Multi-variable type inference failed */
    public m(p308oi.l<? super f, p248lh.f> lVar) {
        this.f18933a = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new d(new f(), this.f18933a);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        d dVar = (d) cVar;
        dVar.f18916T = this.f18933a;
        dVar.W0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            return this.f18933a == ((m) obj).f18933a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f18933a.hashCode();
    }
}
