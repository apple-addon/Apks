package p456Vi;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p315P0.C4569o;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23593o;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.C23590m0;
import p903uj.InterfaceC23587l;

/* JADX INFO: renamed from: Vi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7259j extends AbstractC23593o implements InterfaceC23587l {

    /* JADX INFO: renamed from: b */
    public final AbstractC23547H f24639b;

    public C7259j(AbstractC23547H delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f24639b = delegate;
    }

    @Override // p903uj.AbstractC23593o, p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public final boolean mo9719I0() {
        return false;
    }

    @Override // p903uj.AbstractC23547H, p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: N0 */
    public final AbstractC23594o0 mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return new C7259j(this.f24639b.mo8495N0(newAttributes));
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8493L0(boolean z10) {
        return z10 ? this.f24639b.mo8493L0(true) : this;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return new C7259j(this.f24639b.mo8495N0(newAttributes));
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: Q0 */
    public final AbstractC23547H mo9722Q0() {
        return this.f24639b;
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: S0 */
    public final AbstractC23593o mo9723S0(AbstractC23547H abstractC23547H) {
        return new C7259j(abstractC23547H);
    }

    @Override // p903uj.InterfaceC23587l
    /* JADX INFO: renamed from: o */
    public final AbstractC23594o0 mo9724o(AbstractC23607z replacement) {
        C19981l.m26525g(replacement, "replacement");
        AbstractC23594o0 abstractC23594o0Mo29958K0 = replacement.mo29958K0();
        if (!C23590m0.m29948f(abstractC23594o0Mo29958K0) && !C23590m0.m29947e(abstractC23594o0Mo29958K0)) {
            return abstractC23594o0Mo29958K0;
        }
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23547H) {
            AbstractC23547H abstractC23547H = (AbstractC23547H) abstractC23594o0Mo29958K0;
            AbstractC23547H abstractC23547HMo8493L0 = abstractC23547H.mo8493L0(false);
            return !C23590m0.m29948f(abstractC23547H) ? abstractC23547HMo8493L0 : new C7259j(abstractC23547HMo8493L0);
        }
        if (!(abstractC23594o0Mo29958K0 instanceof AbstractC23601t)) {
            throw new C8537n();
        }
        AbstractC23601t abstractC23601t = (AbstractC23601t) abstractC23594o0Mo29958K0;
        AbstractC23547H abstractC23547H2 = abstractC23601t.f78833b;
        AbstractC23547H abstractC23547HMo8493L1 = abstractC23547H2.mo8493L0(false);
        if (C23590m0.m29948f(abstractC23547H2)) {
            abstractC23547HMo8493L1 = new C7259j(abstractC23547HMo8493L1);
        }
        AbstractC23547H abstractC23547H3 = abstractC23601t.f78834c;
        AbstractC23547H abstractC23547HMo8493L2 = abstractC23547H3.mo8493L0(false);
        if (C23590m0.m29948f(abstractC23547H3)) {
            abstractC23547HMo8493L2 = new C7259j(abstractC23547HMo8493L2);
        }
        return C4569o.m6875p(C23542C.m29868a(abstractC23547HMo8493L1, abstractC23547HMo8493L2), C4569o.m6869j(abstractC23594o0Mo29958K0));
    }

    @Override // p903uj.InterfaceC23587l
    /* JADX INFO: renamed from: u */
    public final boolean mo9725u() {
        return true;
    }
}
