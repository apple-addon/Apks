package V0;

import kotlin.Metadata;
import kotlin.Unit;
import p291o1.AbstractC5558d0;
import p291o1.C5571k;

/* JADX INFO: renamed from: V0.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LV0/s;", "Lo1/Y;", "LV0/t;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2552s extends p291o1.Y<C2553t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<M, Unit> f23296a;

    /* JADX WARN: Multi-variable type inference failed */
    public C2552s(p308oi.l<? super M, Unit> lVar) {
        this.f23296a = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new C2553t(this.f23296a);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        AbstractC5558d0 abstractC5558d0;
        C2553t c2553t = (C2553t) cVar;
        p308oi.l<M, Unit> lVar = this.f23296a;
        c2553t.f23297L = lVar;
        if (c2553t.f14367a.f14366H && (abstractC5558d0 = C5571k.e(c2553t, 2).f66711U) != null) {
            abstractC5558d0.g2(lVar, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2552s) {
            return this.f23296a == ((C2552s) obj).f23296a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23296a.hashCode();
    }
}
