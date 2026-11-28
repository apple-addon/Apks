package S0;

import V0.f0;
import kotlin.Metadata;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/z;", "Lo1/Y;", "LS0/A;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class z extends Y<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f18966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p004a1.j f18967b;

    public z(f0 f0Var, p004a1.j jVar) {
        this.f18966a = f0Var;
        this.f18967b = jVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        A a10 = new A();
        a10.f18905L = this.f18966a;
        a10.f18906M = this.f18967b;
        return a10;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        A a10 = (A) cVar;
        f0 f0Var = a10.f18905L;
        f0 f0Var2 = this.f18966a;
        boolean zC = kotlin.jvm.internal.l.c(f0Var, f0Var2);
        p004a1.j jVar = this.f18967b;
        if (!zC || !kotlin.jvm.internal.l.c(a10.f18906M, jVar)) {
            a10.f18907Q = null;
        }
        a10.f18905L = f0Var2;
        a10.f18906M = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.l.c(this.f18966a, zVar.f18966a) && kotlin.jvm.internal.l.c(this.f18967b, zVar.f18967b);
    }

    public final int hashCode() {
        return this.f18967b.hashCode() + (this.f18966a.hashCode() * 31);
    }

    public final String toString() {
        return "SimpleInnerShadowElement(shape=" + this.f18966a + ", shadow=" + this.f18967b + ')';
    }
}
