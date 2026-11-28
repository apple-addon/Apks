package S;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/r1;", "Lo1/Y;", "LS/s1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r1 extends p291o1.Y<s1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e.b f18842a = O0.c.a.f14349k;

    @Override // p291o1.Y
    public final O0.i.c a() {
        s1 s1Var = new s1();
        s1Var.f18851L = this.f18842a;
        return s1Var;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((s1) cVar).f18851L = this.f18842a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        r1 r1Var = obj instanceof r1 ? (r1) obj : null;
        if (r1Var == null) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f18842a, r1Var.f18842a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18842a.f14358a);
    }
}
