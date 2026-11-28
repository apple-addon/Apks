package p426uj;

import D1.c;
import Ei.g0;
import P0.o;
import kotlin.jvm.internal.l;
import p020ai.n;
import p130fj.q;
import vj.g;

/* JADX INFO: renamed from: uj.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6328u extends AbstractC6327t implements InterfaceC6320l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6328u(H lowerBound, H upperBound) {
        super(lowerBound, upperBound);
        l.g(lowerBound, "lowerBound");
        l.g(upperBound, "upperBound");
    }

    @Override // p426uj.o0
    public final o0 L0(boolean z10) {
        return C.a(this.f77077b.L0(z10), this.f77078c.L0(z10));
    }

    @Override // p426uj.o0
    public final o0 N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return C.a(this.f77077b.N0(newAttributes), this.f77078c.N0(newAttributes));
    }

    @Override // p426uj.AbstractC6327t
    public final H O0() {
        return this.f77077b;
    }

    @Override // p426uj.AbstractC6327t
    public final String P0(q qVar, q qVar2) {
        boolean zN = qVar2.f58197d.n();
        H h3 = this.f77078c;
        H h10 = this.f77077b;
        if (!zN) {
            return qVar.F(qVar.Y(h10), qVar.Y(h3), c.m(this));
        }
        return "(" + qVar.Y(h10) + ".." + qVar.Y(h3) + ')';
    }

    @Override // p426uj.o0
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public final AbstractC6327t M0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C6328u((H) kotlinTypeRefiner.c(this.f77077b), (H) kotlinTypeRefiner.c(this.f77078c));
    }

    @Override // p426uj.InterfaceC6320l
    public final o0 o(AbstractC6333z replacement) {
        o0 o0VarA;
        l.g(replacement, "replacement");
        o0 o0VarK0 = replacement.K0();
        if (o0VarK0 instanceof AbstractC6327t) {
            o0VarA = o0VarK0;
        } else {
            if (!(o0VarK0 instanceof H)) {
                throw new n();
            }
            H h3 = (H) o0VarK0;
            o0VarA = C.a(h3, h3.L0(true));
        }
        return o.m(o0VarA, o0VarK0);
    }

    @Override // p426uj.AbstractC6327t
    public final String toString() {
        return "(" + this.f77077b + ".." + this.f77078c + ')';
    }

    @Override // p426uj.InterfaceC6320l
    public final boolean u() {
        H h3 = this.f77077b;
        return (h3.n0().d() instanceof g0) && l.c(h3.n0(), this.f77078c.n0());
    }
}
