package p426uj;

import P0.o;
import kotlin.jvm.internal.l;
import p130fj.q;
import p130fj.w;
import vj.g;

/* JADX INFO: renamed from: uj.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6329v extends AbstractC6327t implements n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC6327t f77079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC6333z f77080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6329v(AbstractC6327t origin, AbstractC6333z enhancement) {
        super(origin.f77077b, origin.f77078c);
        l.g(origin, "origin");
        l.g(enhancement, "enhancement");
        this.f77079d = origin;
        this.f77080e = enhancement;
    }

    @Override // p426uj.AbstractC6333z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC6333z M0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C6329v((AbstractC6327t) kotlinTypeRefiner.c(this.f77079d), kotlinTypeRefiner.c(this.f77080e));
    }

    @Override // p426uj.o0
    public final o0 L0(boolean z10) {
        return o.p(this.f77079d.L0(z10), this.f77080e.K0().L0(z10));
    }

    @Override // p426uj.o0
    public final o0 M0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C6329v((AbstractC6327t) kotlinTypeRefiner.c(this.f77079d), kotlinTypeRefiner.c(this.f77080e));
    }

    @Override // p426uj.o0
    public final o0 N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return o.p(this.f77079d.N0(newAttributes), this.f77080e);
    }

    @Override // p426uj.AbstractC6327t
    public final H O0() {
        return this.f77079d.O0();
    }

    @Override // p426uj.AbstractC6327t
    public final String P0(q qVar, q qVar2) {
        w wVar = qVar2.f58197d;
        wVar.getClass();
        return ((Boolean) wVar.f58242m.c(wVar, w.f58206Y[11])).booleanValue() ? qVar.Y(this.f77080e) : this.f77079d.P0(qVar, qVar2);
    }

    @Override // p426uj.n0
    public final o0 getOrigin() {
        return this.f77079d;
    }

    @Override // p426uj.n0
    public final AbstractC6333z t() {
        return this.f77080e;
    }

    @Override // p426uj.AbstractC6327t
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f77080e + ")] " + this.f77079d;
    }
}
