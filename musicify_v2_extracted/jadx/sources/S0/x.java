package S0;

import V0.f0;
import kotlin.Metadata;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/x;", "Lo1/Y;", "LS0/y;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class x extends Y<y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f18961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p004a1.j f18962b;

    public x(f0 f0Var, p004a1.j jVar) {
        this.f18961a = f0Var;
        this.f18962b = jVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        y yVar = new y();
        yVar.f18963L = this.f18961a;
        yVar.f18964M = this.f18962b;
        return yVar;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        y yVar = (y) cVar;
        f0 f0Var = yVar.f18963L;
        f0 f0Var2 = this.f18961a;
        boolean zC = kotlin.jvm.internal.l.c(f0Var, f0Var2);
        p004a1.j jVar = this.f18962b;
        if (!zC || !kotlin.jvm.internal.l.c(yVar.f18964M, jVar)) {
            yVar.f18965Q = null;
        }
        yVar.f18963L = f0Var2;
        yVar.f18964M = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.l.c(this.f18961a, xVar.f18961a) && kotlin.jvm.internal.l.c(this.f18962b, xVar.f18962b);
    }

    public final int hashCode() {
        return this.f18962b.hashCode() + (this.f18961a.hashCode() * 31);
    }

    public final String toString() {
        return "SimpleDropShadowElement(shape=" + this.f18961a + ", shadow=" + this.f18962b + ')';
    }
}
