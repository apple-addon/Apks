package O;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LO/Q0;", "Lo1/Y;", "LO/a1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class Q0 extends p291o1.Y<C1738a1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f13841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D0 f13842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q.k f13845e;

    public Q0(e1 e1Var, D0 d10, boolean z10, boolean z11, Q.k kVar) {
        this.f13841a = e1Var;
        this.f13842b = d10;
        this.f13843c = z10;
        this.f13844d = z11;
        this.f13845e = kVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        Q.k kVar = this.f13845e;
        return new C1738a1(null, null, this.f13842b, this.f13841a, kVar, null, this.f13843c, this.f13844d);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        Q.k kVar = this.f13845e;
        ((C1738a1) cVar).M2(null, null, this.f13842b, this.f13841a, kVar, null, this.f13843c, this.f13844d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q0)) {
            return false;
        }
        Q0 q2 = (Q0) obj;
        return kotlin.jvm.internal.l.c(this.f13841a, q2.f13841a) && this.f13842b == q2.f13842b && this.f13843c == q2.f13843c && this.f13844d == q2.f13844d && kotlin.jvm.internal.l.c(this.f13845e, q2.f13845e);
    }

    public final int hashCode() {
        int iB = F9.j.b(F9.j.b((this.f13842b.hashCode() + (this.f13841a.hashCode() * 31)) * 961, 31, this.f13843c), 961, this.f13844d);
        Q.k kVar = this.f13845e;
        return (iB + (kVar != null ? kVar.hashCode() : 0)) * 31;
    }
}
