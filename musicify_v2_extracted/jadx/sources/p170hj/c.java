package p170hj;

import Ei.InterfaceC1075h;
import Ei.g0;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.d0;
import p426uj.p0;
import vj.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f59258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f59259b;

    public c(d0 projection) {
        l.g(projection, "projection");
        this.f59258a = projection;
        projection.c();
        p0 p0Var = p0.INVARIANT;
    }

    @Override // p426uj.Y
    public final Collection<AbstractC6333z> b() {
        d0 d0Var = this.f59258a;
        AbstractC6333z type = d0Var.c() == p0.OUT_VARIANCE ? d0Var.getType() : j().p();
        l.d(type);
        return Bd.c.l(type);
    }

    @Override // p170hj.b
    public final d0 c() {
        return this.f59258a;
    }

    @Override // p426uj.Y
    public final /* bridge */ /* synthetic */ InterfaceC1075h d() {
        return null;
    }

    @Override // p426uj.Y
    public final boolean e() {
        return false;
    }

    @Override // p426uj.Y
    public final List<g0> getParameters() {
        return x.f36258a;
    }

    @Override // p426uj.Y
    public final Bi.m j() {
        Bi.m mVarJ = this.f59258a.getType().n0().j();
        l.f(mVarJ, "getBuiltIns(...)");
        return mVarJ;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.f59258a + ')';
    }
}
