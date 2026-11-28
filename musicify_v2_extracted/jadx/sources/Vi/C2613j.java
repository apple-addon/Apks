package Vi;

import p426uj.AbstractC6323o;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.InterfaceC6320l;
import p426uj.m0;
import p426uj.o0;

/* JADX INFO: renamed from: Vi.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2613j extends AbstractC6323o implements InterfaceC6320l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.H f24320b;

    public C2613j(p426uj.H delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f24320b = delegate;
    }

    @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
    public final boolean I0() {
        return false;
    }

    @Override // p426uj.H, p426uj.o0
    public final o0 N0(p426uj.W newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return new C2613j(this.f24320b.N0(newAttributes));
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final p426uj.H L0(boolean z10) {
        return z10 ? this.f24320b.L0(true) : this;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final p426uj.H N0(p426uj.W newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return new C2613j(this.f24320b.N0(newAttributes));
    }

    @Override // p426uj.AbstractC6323o
    public final p426uj.H Q0() {
        return this.f24320b;
    }

    @Override // p426uj.AbstractC6323o
    public final AbstractC6323o S0(p426uj.H h3) {
        return new C2613j(h3);
    }

    @Override // p426uj.InterfaceC6320l
    public final o0 o(AbstractC6333z replacement) {
        kotlin.jvm.internal.l.g(replacement, "replacement");
        o0 o0VarK0 = replacement.K0();
        if (!m0.f(o0VarK0) && !m0.e(o0VarK0)) {
            return o0VarK0;
        }
        if (o0VarK0 instanceof p426uj.H) {
            p426uj.H h3 = (p426uj.H) o0VarK0;
            p426uj.H hL0 = h3.L0(false);
            return !m0.f(h3) ? hL0 : new C2613j(hL0);
        }
        if (!(o0VarK0 instanceof AbstractC6327t)) {
            throw new p020ai.n();
        }
        AbstractC6327t abstractC6327t = (AbstractC6327t) o0VarK0;
        p426uj.H h10 = abstractC6327t.f77077b;
        p426uj.H hL1 = h10.L0(false);
        if (m0.f(h10)) {
            hL1 = new C2613j(hL1);
        }
        p426uj.H h11 = abstractC6327t.f77078c;
        p426uj.H hL2 = h11.L0(false);
        if (m0.f(h11)) {
            hL2 = new C2613j(hL2);
        }
        return P0.o.p(p426uj.C.a(hL1, hL2), P0.o.j(o0VarK0));
    }

    @Override // p426uj.InterfaceC6320l
    public final boolean u() {
        return true;
    }
}
