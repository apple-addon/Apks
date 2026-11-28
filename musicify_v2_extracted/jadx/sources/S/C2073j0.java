package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/j0;", "Lo1/Y;", "LS/l0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2073j0 extends p291o1.Y<C2077l0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1 f18789a;

    public C2073j0(t1 t1Var, p1.G0.a aVar) {
        this.f18789a = t1Var;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new C2077l0(this.f18789a);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2077l0 c2077l0 = (C2077l0) cVar;
        t1 t1Var = c2077l0.f18803Q;
        t1 t1Var2 = this.f18789a;
        if (kotlin.jvm.internal.l.c(t1Var2, t1Var)) {
            return;
        }
        c2077l0.f18803Q = t1Var2;
        c2077l0.s2();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2073j0) {
            return kotlin.jvm.internal.l.c(((C2073j0) obj).f18789a, this.f18789a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18789a.hashCode();
    }
}
