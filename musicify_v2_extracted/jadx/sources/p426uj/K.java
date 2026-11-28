package p426uj;

import P0.o;
import kotlin.jvm.internal.l;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends AbstractC6323o implements n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f77008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC6333z f77009c;

    public K(H delegate, AbstractC6333z enhancement) {
        l.g(delegate, "delegate");
        l.g(enhancement, "enhancement");
        this.f77008b = delegate;
        this.f77009c = enhancement;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final H L0(boolean z10) {
        o0 o0VarP = o.p(this.f77008b.L0(z10), this.f77009c.K0().L0(z10));
        l.e(o0VarP, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (H) o0VarP;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        o0 o0VarP = o.p(this.f77008b.N0(newAttributes), this.f77009c);
        l.e(o0VarP, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (H) o0VarP;
    }

    @Override // p426uj.AbstractC6323o
    public final H Q0() {
        return this.f77008b;
    }

    @Override // p426uj.AbstractC6323o
    public final AbstractC6323o S0(H h3) {
        return new K(h3, this.f77009c);
    }

    @Override // p426uj.AbstractC6323o
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final K M0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new K((H) kotlinTypeRefiner.c(this.f77008b), kotlinTypeRefiner.c(this.f77009c));
    }

    @Override // p426uj.n0
    public final o0 getOrigin() {
        return this.f77008b;
    }

    @Override // p426uj.n0
    public final AbstractC6333z t() {
        return this.f77009c;
    }

    @Override // p426uj.H
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f77009c + ")] " + this.f77008b;
    }
}
