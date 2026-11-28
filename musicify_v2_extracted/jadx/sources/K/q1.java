package K;

import O.InterfaceC1749f0;
import X.C2689p;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/q1;", "Lo1/Y;", "LK/s1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q1 extends p291o1.Y<s1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.e1 f9773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.D0 f9774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC1749f0 f9776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q.l f9777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2689p f9778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X0 f9780h;

    public q1(X0 x10, InterfaceC1749f0 interfaceC1749f0, O.D0 d10, O.e1 e1Var, Q.l lVar, C2689p c2689p, boolean z10, boolean z11) {
        this.f9773a = e1Var;
        this.f9774b = d10;
        this.f9775c = z10;
        this.f9776d = interfaceC1749f0;
        this.f9777e = lVar;
        this.f9778f = c2689p;
        this.f9779g = z11;
        this.f9780h = x10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        s1 s1Var = new s1();
        s1Var.f9786Q = this.f9773a;
        s1Var.f9787T = this.f9774b;
        s1Var.f9788U = this.f9775c;
        s1Var.f9789V = this.f9776d;
        s1Var.f9790W = this.f9777e;
        s1Var.f9791X = this.f9778f;
        s1Var.f9792Y = this.f9779g;
        s1Var.f9793Z = this.f9780h;
        return s1Var;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        Q.l lVar = this.f9777e;
        C2689p c2689p = this.f9778f;
        O.e1 e1Var = this.f9773a;
        O.D0 d10 = this.f9774b;
        boolean z10 = this.f9779g;
        ((s1) cVar).w2(this.f9780h, this.f9776d, d10, e1Var, lVar, c2689p, z10, this.f9775c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q1.class != obj.getClass()) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return kotlin.jvm.internal.l.c(this.f9773a, q1Var.f9773a) && this.f9774b == q1Var.f9774b && this.f9775c == q1Var.f9775c && kotlin.jvm.internal.l.c(this.f9776d, q1Var.f9776d) && kotlin.jvm.internal.l.c(this.f9777e, q1Var.f9777e) && kotlin.jvm.internal.l.c(this.f9778f, q1Var.f9778f) && this.f9779g == q1Var.f9779g && kotlin.jvm.internal.l.c(this.f9780h, q1Var.f9780h);
    }

    public final int hashCode() {
        int iB = F9.j.b(F9.j.b((this.f9774b.hashCode() + (this.f9773a.hashCode() * 31)) * 31, 31, this.f9775c), 31, false);
        InterfaceC1749f0 interfaceC1749f0 = this.f9776d;
        int iHashCode = (iB + (interfaceC1749f0 != null ? interfaceC1749f0.hashCode() : 0)) * 31;
        Q.l lVar = this.f9777e;
        int iHashCode2 = (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31;
        C2689p c2689p = this.f9778f;
        int iB2 = F9.j.b((iHashCode2 + (c2689p != null ? c2689p.hashCode() : 0)) * 31, 31, this.f9779g);
        X0 x10 = this.f9780h;
        return iB2 + (x10 != null ? x10.hashCode() : 0);
    }
}
