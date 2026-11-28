package p151gj;

import Ei.g0;
import Vi.C2613j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.v;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.C6322n;
import p426uj.C6326s;
import p426uj.H;
import p426uj.Y;
import p426uj.d0;
import p426uj.f0;
import p426uj.o0;
import p484xj.a;
import p484xj.c;
import p484xj.f;
import p484xj.h;
import p484xj.i;
import p484xj.j;
import p484xj.k;
import p484xj.p;
import p484xj.q;
import vj.b;
import vj.d;
import vj.e;
import vj.g;
import vj.m;
import vj.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f58888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.a f58889b;

    public o(HashMap map, d.a equalityAxioms, g.a kotlinTypeRefiner, e.a kotlinTypePreparator) {
        l.g(equalityAxioms, "equalityAxioms");
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        l.g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f58888a = map;
        this.f58889b = equalityAxioms;
    }

    @Override // p484xj.m
    public final boolean A(k kVar) {
        return b.a.C(kVar);
    }

    @Override // p484xj.m
    public final int B(f fVar) {
        return b.a.b(fVar);
    }

    @Override // p484xj.m
    public final q D(j jVar) {
        return b.a.r(jVar);
    }

    @Override // p484xj.m
    public final H E(f fVar) {
        return b.a.h(fVar);
    }

    @Override // p484xj.m
    public final boolean F(k kVar) {
        return b.a.w(kVar);
    }

    @Override // p484xj.m
    public final o0 G(j jVar) {
        return b.a.o(this, jVar);
    }

    @Override // p484xj.m
    public final boolean H(f fVar) {
        l.g(fVar, "<this>");
        return b.a.E(s(fVar)) != b.a.E(U(fVar));
    }

    @Override // p484xj.m
    public final boolean I(k kVar) {
        return b.a.x(kVar);
    }

    @Override // p484xj.m
    public final i J(p484xj.g gVar) {
        return b.a.c(gVar);
    }

    @Override // vj.b
    public final H K(p484xj.d dVar) {
        return b.a.W(dVar);
    }

    @Override // vj.b
    public final H L(p484xj.d dVar) {
        return b.a.M(dVar);
    }

    @Override // p484xj.m
    public final boolean M(p484xj.g gVar) {
        l.g(gVar, "<this>");
        return b.a.x(b.a.U(gVar));
    }

    @Override // p484xj.m
    public final boolean N(k kVar) {
        return b.a.D(kVar);
    }

    @Override // p484xj.m
    public final H O(p484xj.g gVar, p484xj.b bVar) {
        return b.a.j(gVar, bVar);
    }

    @Override // p484xj.m
    public final boolean P(p484xj.g gVar) {
        return b.a.L(gVar);
    }

    @Override // p484xj.m
    public final boolean Q(f fVar) {
        l.g(fVar, "<this>");
        H h3 = b.a.h(fVar);
        return (h3 != null ? b.a.e(h3) : null) != null;
    }

    @Override // p484xj.m
    public final j R(f fVar, int i10) {
        return b.a.m(fVar, i10);
    }

    @Override // p484xj.m
    public final boolean S(f fVar) {
        l.g(fVar, "<this>");
        AbstractC6327t abstractC6327tG = b.a.g(fVar);
        return (abstractC6327tG != null ? b.a.f(abstractC6327tG) : null) != null;
    }

    @Override // p484xj.m
    public final c T(H h3) {
        return b.a.d(this, h3);
    }

    @Override // p484xj.m
    public final H U(f fVar) {
        H hW;
        l.g(fVar, "<this>");
        AbstractC6327t abstractC6327tG = b.a.g(fVar);
        if (abstractC6327tG != null && (hW = b.a.W(abstractC6327tG)) != null) {
            return hW;
        }
        H h3 = b.a.h(fVar);
        l.d(h3);
        return h3;
    }

    @Override // p484xj.m
    public final p484xj.b V(c cVar) {
        return b.a.k(cVar);
    }

    @Override // p484xj.m
    public final g0 W(p pVar) {
        return b.a.p(pVar);
    }

    @Override // p484xj.m
    public final H X(p484xj.d dVar) {
        return b.a.W(dVar);
    }

    @Override // p484xj.m
    public final o0 Y(c cVar) {
        return b.a.N(cVar);
    }

    @Override // p484xj.m
    public final boolean Z(k c10, k c11) {
        l.g(c10, "c1");
        l.g(c11, "c2");
        if (!(c10 instanceof Y)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(c11 instanceof Y)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (b.a.a(c10, c11)) {
            return true;
        }
        Y y10 = (Y) c10;
        Y y11 = (Y) c11;
        if (this.f58889b.a(y10, y11)) {
            return true;
        }
        HashMap map = this.f58888a;
        if (map == null) {
            return false;
        }
        Y y12 = (Y) map.get(y10);
        Y y13 = (Y) map.get(y11);
        if (y12 == null || !y12.equals(y11)) {
            return y13 != null && y13.equals(y10);
        }
        return true;
    }

    @Override // p484xj.m
    public final boolean a(f fVar) {
        l.g(fVar, "<this>");
        return !l.c(b.a.U(s(fVar)), b.a.U(U(fVar)));
    }

    @Override // p484xj.m
    public final boolean a0(p484xj.g gVar) {
        l.g(gVar, "<this>");
        return b.a.e(gVar) != null;
    }

    @Override // vj.b
    public final H b(AbstractC6333z abstractC6333z) {
        return b.a.h(abstractC6333z);
    }

    @Override // p484xj.m
    public final j b0(p484xj.g gVar, int i10) {
        l.g(gVar, "<this>");
        if (i10 < 0 || i10 >= b.a.b(gVar)) {
            return null;
        }
        return b.a.m(gVar, i10);
    }

    @Override // vj.b
    public final o0 c(h hVar, h hVar2) {
        return b.a.l(this, hVar, hVar2);
    }

    @Override // p484xj.m
    public final boolean c0(p484xj.g gVar) {
        return b.a.K(gVar);
    }

    @Override // p484xj.m
    public final int d(i iVar) {
        l.g(iVar, "<this>");
        if (iVar instanceof p484xj.g) {
            return b.a.b((f) iVar);
        }
        if (iVar instanceof a) {
            return ((a) iVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + iVar + ", " + G.f62970a.b(iVar.getClass())).toString());
    }

    @Override // p484xj.m
    public final p484xj.l d0(k kVar, int i10) {
        return b.a.n(kVar, i10);
    }

    @Override // p484xj.m
    public final boolean e(k kVar) {
        return b.a.y(kVar);
    }

    @Override // p484xj.m
    public final boolean e0(p484xj.g gVar) {
        l.g(gVar, "<this>");
        H h3 = b.a.h(gVar);
        return (h3 != null ? f(h3) : null) != null;
    }

    @Override // p484xj.m
    public final c f(p484xj.g gVar) {
        h hVar;
        l.g(gVar, "<this>");
        C6322n c6322nE = b.a.e(gVar);
        if (c6322nE == null || (hVar = c6322nE.f77070b) == null) {
            hVar = (h) gVar;
        }
        return b.a.d(this, hVar);
    }

    @Override // p484xj.m
    public final boolean f0(c receiver) {
        l.g(receiver, "$receiver");
        return receiver instanceof p170hj.a;
    }

    @Override // p484xj.m
    public final vj.c g(p484xj.g gVar) {
        return b.a.S(this, gVar);
    }

    @Override // p484xj.m
    public final boolean g0(f fVar) {
        return b.a.E(fVar);
    }

    @Override // p484xj.m
    public final boolean h(k kVar) {
        return b.a.z(kVar);
    }

    @Override // p484xj.m
    public final int h0(k kVar) {
        return b.a.P(kVar);
    }

    @Override // p484xj.m
    public final Collection<f> i(p484xj.g gVar) {
        return b.a.Q(this, gVar);
    }

    @Override // p484xj.m
    public final m i0(c cVar) {
        return b.a.V(cVar);
    }

    @Override // p484xj.m
    public final boolean j(k kVar) {
        return b.a.F(kVar);
    }

    @Override // p484xj.m
    public final boolean j0(p484xj.g gVar) {
        return b.a.A(gVar);
    }

    @Override // p484xj.m
    public final boolean k(p484xj.g gVar) {
        return b.a.C(b.a.U(gVar));
    }

    @Override // p484xj.m
    public final o0 k0(f fVar) {
        return b.a.O(fVar);
    }

    @Override // p484xj.m
    public final H l(p484xj.d dVar) {
        return b.a.M(dVar);
    }

    @Override // p484xj.m
    public final q l0(p484xj.l lVar) {
        return b.a.s(lVar);
    }

    @Override // p484xj.m
    public final H m(p484xj.g gVar) {
        return b.a.X(gVar, false);
    }

    @Override // p484xj.m
    public final boolean m0(p484xj.l lVar, k kVar) {
        return b.a.u(lVar, kVar);
    }

    @Override // p484xj.m
    public final Collection<f> n(k kVar) {
        return b.a.T(kVar);
    }

    @Override // p484xj.m
    public final AbstractC6327t n0(f fVar) {
        return b.a.g(fVar);
    }

    @Override // p484xj.m
    public final f0 o(f fVar) {
        return b.a.i(fVar);
    }

    @Override // vj.b
    public final H o0(p484xj.g gVar) {
        return b.a.X(gVar, true);
    }

    @Override // p484xj.m
    public final boolean p(j jVar) {
        return b.a.J(jVar);
    }

    @Override // p484xj.m
    public final Y p0(f fVar) {
        l.g(fVar, "<this>");
        H h3 = b.a.h(fVar);
        if (h3 == null) {
            h3 = s(fVar);
        }
        return b.a.U(h3);
    }

    @Override // p484xj.m
    public final j q(i iVar, int i10) {
        l.g(iVar, "<this>");
        if (iVar instanceof h) {
            return b.a.m((f) iVar, i10);
        }
        if (iVar instanceof a) {
            j jVar = ((a) iVar).get(i10);
            l.f(jVar, "get(...)");
            return jVar;
        }
        throw new IllegalStateException(("unknown type argument list type: " + iVar + ", " + G.f62970a.b(iVar.getClass())).toString());
    }

    @Override // p484xj.m
    public final boolean r(f receiver) {
        l.g(receiver, "$receiver");
        return receiver instanceof C2613j;
    }

    @Override // p484xj.m
    public final H s(f fVar) {
        H hM;
        l.g(fVar, "<this>");
        AbstractC6327t abstractC6327tG = b.a.g(fVar);
        if (abstractC6327tG != null && (hM = b.a.M(abstractC6327tG)) != null) {
            return hM;
        }
        H h3 = b.a.h(fVar);
        l.d(h3);
        return h3;
    }

    @Override // p484xj.m
    public final d0 t(p170hj.b bVar) {
        return b.a.R(bVar);
    }

    @Override // p484xj.o
    public final boolean u(p484xj.g gVar, p484xj.g gVar2) {
        return b.a.v(gVar, gVar2);
    }

    @Override // p484xj.m
    public final o0 v(ArrayList arrayList) {
        H h3;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (o0) v.y0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it = arrayList.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (it.hasNext()) {
            o0 o0Var = (o0) it.next();
            z10 = z10 || p133g1.c.l(o0Var);
            if (o0Var instanceof H) {
                h3 = (H) o0Var;
            } else {
                if (!(o0Var instanceof AbstractC6327t)) {
                    throw new n();
                }
                if (C6326s.a(o0Var)) {
                    return o0Var;
                }
                h3 = ((AbstractC6327t) o0Var).f77077b;
                z11 = true;
            }
            arrayList2.add(h3);
        }
        if (z10) {
            return wj.l.c(wj.k.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        if (!z11) {
            return t.f77931a.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(L0.a.x((o0) it2.next()));
        }
        t tVar = t.f77931a;
        return C.a(tVar.b(arrayList2), tVar.b(arrayList3));
    }

    @Override // p484xj.m
    public final boolean w(c cVar) {
        return b.a.I(cVar);
    }

    @Override // p484xj.m
    public final boolean x(p484xj.g gVar) {
        l.g(gVar, "<this>");
        return b.a.F(p0(gVar)) && !b.a.G(gVar);
    }

    @Override // p484xj.m
    public final f y(f fVar) {
        return b.a.Y(this, fVar);
    }

    @Override // p484xj.m
    public final Y z(p484xj.g gVar) {
        return b.a.U(gVar);
    }

    @Override // p484xj.m
    public final void C(p484xj.g gVar, k kVar) {
    }
}
