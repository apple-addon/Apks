package p903uj;

import kotlin.jvm.internal.C19981l;
import p315P0.C4569o;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23550K extends AbstractC23593o implements InterfaceC23592n0 {

    /* JADX INFO: renamed from: b */
    public final AbstractC23547H f78764b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23607z f78765c;

    public C23550K(AbstractC23547H delegate, AbstractC23607z enhancement) {
        C19981l.m26525g(delegate, "delegate");
        C19981l.m26525g(enhancement, "enhancement");
        this.f78764b = delegate;
        this.f78765c = enhancement;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8493L0(boolean z10) {
        AbstractC23594o0 abstractC23594o0M6875p = C4569o.m6875p(this.f78764b.mo8493L0(z10), this.f78765c.mo29958K0().mo8493L0(z10));
        C19981l.m26523e(abstractC23594o0M6875p, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC23547H) abstractC23594o0M6875p;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        AbstractC23594o0 abstractC23594o0M6875p = C4569o.m6875p(this.f78764b.mo8495N0(newAttributes), this.f78765c);
        C19981l.m26523e(abstractC23594o0M6875p, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC23547H) abstractC23594o0M6875p;
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: Q0 */
    public final AbstractC23547H mo9722Q0() {
        return this.f78764b;
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: S0 */
    public final AbstractC23593o mo9723S0(AbstractC23547H abstractC23547H) {
        return new C23550K(abstractC23547H, this.f78765c);
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C23550K mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C23550K((AbstractC23547H) kotlinTypeRefiner.mo29925c(this.f78764b), kotlinTypeRefiner.mo29925c(this.f78765c));
    }

    @Override // p903uj.InterfaceC23592n0
    public final AbstractC23594o0 getOrigin() {
        return this.f78764b;
    }

    @Override // p903uj.InterfaceC23592n0
    /* JADX INFO: renamed from: t */
    public final AbstractC23607z mo29877t() {
        return this.f78765c;
    }

    @Override // p903uj.AbstractC23547H
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f78765c + ")] " + this.f78764b;
    }
}
