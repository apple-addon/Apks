package K;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/t1;", "Lo1/Y;", "LK/m1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t1 extends p291o1.Y<m1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p1 f9804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9805b;

    public t1(p1 p1Var, boolean z10) {
        this.f9804a = p1Var;
        this.f9805b = z10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        m1 m1Var = new m1();
        m1Var.f9745L = this.f9804a;
        m1Var.f9746M = this.f9805b;
        return m1Var;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        m1 m1Var = (m1) cVar;
        m1Var.f9745L = this.f9804a;
        m1Var.f9746M = this.f9805b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return kotlin.jvm.internal.l.c(this.f9804a, t1Var.f9804a) && this.f9805b == t1Var.f9805b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f9805b) + F9.j.b(this.f9804a.hashCode() * 31, 31, false);
    }
}
