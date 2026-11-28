package S;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/n1;", "Lo1/Y;", "LS/p1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n1 extends p291o1.Y<p1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18825b;

    public n1(float f10, float f11) {
        this.f18824a = f10;
        this.f18825b = f11;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        p1 p1Var = new p1();
        p1Var.f18834L = this.f18824a;
        p1Var.f18835M = this.f18825b;
        return p1Var;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        p1 p1Var = (p1) cVar;
        p1Var.f18834L = this.f18824a;
        p1Var.f18835M = this.f18825b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return O1.f.e(this.f18824a, n1Var.f18824a) && O1.f.e(this.f18825b, n1Var.f18825b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18825b) + (Float.hashCode(this.f18824a) * 31);
    }
}
