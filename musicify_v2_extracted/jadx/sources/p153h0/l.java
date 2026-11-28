package p153h0;

import O0.i;
import kotlin.Metadata;
import p035bb.a;
import p291o1.Y;
import p311p0.i0;
import p311p0.j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh0/l;", "Lo1/Y;", "Lh0/o;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l extends Y<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f58990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f58991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f58992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f58993d;

    public l(q qVar, i0 i0Var, j0 j0Var, a aVar) {
        this.f58990a = qVar;
        this.f58991b = i0Var;
        this.f58992c = j0Var;
        this.f58993d = aVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new o(this.f58990a, this.f58991b, this.f58992c, this.f58993d);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        o oVar = (o) cVar;
        oVar.f58998Q.f59005a = null;
        q qVar = this.f58990a;
        oVar.f58998Q = qVar;
        qVar.f59005a = oVar;
        qVar.f59006b = oVar.f14366H ? p.Attached : p.Detached;
        oVar.f58999T = this.f58991b;
        oVar.f59000U = this.f58992c;
        oVar.f59001V = this.f58993d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f58990a == lVar.f58990a && this.f58991b == lVar.f58991b && this.f58992c == lVar.f58992c && this.f58993d == lVar.f58993d;
    }

    public final int hashCode() {
        int iHashCode = this.f58990a.hashCode() * 31;
        i0 i0Var = this.f58991b;
        int iHashCode2 = (iHashCode + (i0Var != null ? i0Var.hashCode() : 0)) * 31;
        j0 j0Var = this.f58992c;
        return this.f58993d.hashCode() + ((iHashCode2 + (j0Var != null ? j0Var.hashCode() : 0)) * 31);
    }
}
