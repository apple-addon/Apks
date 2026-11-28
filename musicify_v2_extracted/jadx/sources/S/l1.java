package S;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/l1;", "Lo1/Y;", "LS/m1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l1 extends p291o1.Y<m1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f18804a;

    public l1(L l, p1.G0.a aVar) {
        this.f18804a = l;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        m1 m1Var = new m1();
        m1Var.f18813Q = this.f18804a;
        return m1Var;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        m1 m1Var = (m1) cVar;
        L l = m1Var.f18813Q;
        L l10 = this.f18804a;
        if (kotlin.jvm.internal.l.c(l10, l)) {
            return;
        }
        m1Var.f18813Q = l10;
        m1Var.s2();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l1) {
            return kotlin.jvm.internal.l.c(((l1) obj).f18804a, this.f18804a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18804a.hashCode();
    }
}
