package p426uj;

import Ei.InterfaceC1075h;
import Ei.g0;
import Hi.c0;
import kotlin.jvm.internal.l;
import p484xj.g;
import vj.i;
import vj.p;

/* JADX INFO: renamed from: uj.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6322n extends AbstractC6323o implements InterfaceC6320l, g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f77070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77071c;

    /* JADX INFO: renamed from: uj.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static C6322n a(o0 type, boolean z10) {
            boolean zE;
            l.g(type, "type");
            if (type instanceof C6322n) {
                return (C6322n) type;
            }
            if (!(type.n0() instanceof p) && !(type.n0().d() instanceof g0) && !(type instanceof i) && !(type instanceof Q)) {
                zE = false;
            } else if (type instanceof Q) {
                zE = m0.e(type);
            } else {
                InterfaceC1075h interfaceC1075hD = type.n0().d();
                c0 c0Var = interfaceC1075hD instanceof c0 ? (c0) interfaceC1075hD : null;
                if (c0Var == null || c0Var.f6482x) {
                    zE = (z10 && (type.n0().d() instanceof g0)) ? m0.e(type) : !C6311c.a(vj.a.a(false, null, null, 24), L0.a.r(type), X.b.C0841b.f77029a);
                } else {
                    zE = true;
                }
            }
            if (!zE) {
                return null;
            }
            if (type instanceof AbstractC6327t) {
                AbstractC6327t abstractC6327t = (AbstractC6327t) type;
                l.c(abstractC6327t.f77077b.n0(), abstractC6327t.f77078c.n0());
            }
            return new C6322n(L0.a.r(type).L0(false), z10);
        }
    }

    public C6322n(H h3, boolean z10) {
        this.f77070b = h3;
        this.f77071c = z10;
    }

    @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
    public final boolean I0() {
        return false;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final H L0(boolean z10) {
        return z10 ? this.f77070b.L0(z10) : this;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return new C6322n(this.f77070b.N0(newAttributes), this.f77071c);
    }

    @Override // p426uj.AbstractC6323o
    public final H Q0() {
        return this.f77070b;
    }

    @Override // p426uj.AbstractC6323o
    public final AbstractC6323o S0(H h3) {
        return new C6322n(h3, this.f77071c);
    }

    @Override // p426uj.InterfaceC6320l
    public final o0 o(AbstractC6333z replacement) {
        l.g(replacement, "replacement");
        return L.a(replacement.K0(), this.f77071c);
    }

    @Override // p426uj.H
    public final String toString() {
        return this.f77070b + " & Any";
    }

    @Override // p426uj.InterfaceC6320l
    public final boolean u() {
        H h3 = this.f77070b;
        return (h3.n0() instanceof p) || (h3.n0().d() instanceof g0);
    }
}
