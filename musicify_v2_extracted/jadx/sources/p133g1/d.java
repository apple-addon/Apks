package p133g1;

import O0.i;
import kotlin.Metadata;
import p291o1.Y;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lg1/d;", "Lo1/Y;", "Lg1/g;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d extends Y<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<b, Boolean> f58487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<b, Boolean> f58488b;

    /* JADX WARN: Multi-variable type inference failed */
    public d(l<? super b, Boolean> lVar, l<? super b, Boolean> lVar2) {
        this.f58487a = lVar;
        this.f58488b = lVar2;
    }

    @Override // p291o1.Y
    public final i.c a() {
        g gVar = new g();
        gVar.f58489L = this.f58487a;
        gVar.f58490M = this.f58488b;
        return gVar;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        g gVar = (g) cVar;
        gVar.f58489L = this.f58487a;
        gVar.f58490M = this.f58488b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f58487a == dVar.f58487a && this.f58488b == dVar.f58488b;
    }

    public final int hashCode() {
        l<b, Boolean> lVar = this.f58487a;
        int iHashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        l<b, Boolean> lVar2 = this.f58488b;
        return iHashCode + (lVar2 != null ? lVar2.hashCode() : 0);
    }
}
