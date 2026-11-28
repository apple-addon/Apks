package p426uj;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.g0;
import G.b;
import P0.o;
import Si.f;
import Vi.U;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.t;
import p042bi.p;
import p042bi.v;
import p408tj.c;
import wj.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f77038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f77039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.k f77040c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g0 f77041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Si.a f77042b;

        public a(g0 typeParameter, Si.a typeAttr) {
            l.g(typeParameter, "typeParameter");
            l.g(typeAttr, "typeAttr");
            this.f77041a = typeParameter;
            this.f77042b = typeAttr;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(aVar.f77041a, this.f77041a) && l.c(aVar.f77042b, this.f77042b);
        }

        public final int hashCode() {
            int iHashCode = this.f77041a.hashCode();
            return this.f77042b.hashCode() + (iHashCode * 31) + iHashCode;
        }

        public final String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f77041a + ", typeAttr=" + this.f77042b + ')';
        }
    }

    public c0(f fVar) {
        this.f77038a = fVar;
        c cVar = new c("Type parameter upper bound erasure results");
        this.f77039b = p020ai.l.b(new b0(this, 0));
        this.f77040c = cVar.e(new U(this, 1));
    }

    public final o0 a(Si.a aVar) {
        o0 o0VarV;
        H h3 = aVar.f20660g;
        return (h3 == null || (o0VarV = D1.c.v(h3)) == null) ? (i) this.f77039b.getValue() : o0VarV;
    }

    public final AbstractC6333z b(g0 typeParameter, Si.a typeAttr) {
        l.g(typeParameter, "typeParameter");
        l.g(typeAttr, "typeAttr");
        return (AbstractC6333z) this.f77040c.invoke(new a(typeParameter, typeAttr));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b7  */
    public final p064ci.i c(k0 k0Var, List list, Si.a aVar) {
        o0 o0VarD;
        p064ci.i iVar = new p064ci.i();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC6333z abstractC6333z = (AbstractC6333z) it.next();
            InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
            if (interfaceC1075hD instanceof InterfaceC1072e) {
                Set<g0> setB = aVar.b();
                o0 o0VarK0 = abstractC6333z.K0();
                if (o0VarK0 instanceof AbstractC6327t) {
                    AbstractC6327t abstractC6327t = (AbstractC6327t) o0VarK0;
                    H hD = abstractC6327t.f77077b;
                    if (!hD.n0().getParameters().isEmpty() && hD.n0().d() != null) {
                        List<g0> parameters = hD.n0().getParameters();
                        l.f(parameters, "getParameters(...)");
                        List<g0> list2 = parameters;
                        ArrayList arrayList = new ArrayList(p.A(list2, 10));
                        for (g0 g0Var : list2) {
                            d0 o10 = (d0) v.e0(g0Var.getIndex(), abstractC6333z.y());
                            boolean z10 = setB != null && setB.contains(g0Var);
                            if (o10 == null || z10) {
                                o10 = new O(g0Var);
                            } else {
                                g0 g0VarG = k0Var.g();
                                AbstractC6333z type = o10.getType();
                                l.f(type, "getType(...)");
                                if (g0VarG.d(type) == null) {
                                    o10 = new O(g0Var);
                                }
                            }
                            arrayList.add(o10);
                        }
                        hD = i0.d(hD, arrayList, null, 2);
                    }
                    H hD2 = abstractC6327t.f77078c;
                    if (!hD2.n0().getParameters().isEmpty() && hD2.n0().d() != null) {
                        List<g0> parameters2 = hD2.n0().getParameters();
                        l.f(parameters2, "getParameters(...)");
                        List<g0> list3 = parameters2;
                        ArrayList arrayList2 = new ArrayList(p.A(list3, 10));
                        for (g0 g0Var2 : list3) {
                            d0 o11 = (d0) v.e0(g0Var2.getIndex(), abstractC6333z.y());
                            boolean z11 = setB != null && setB.contains(g0Var2);
                            if (o11 == null || z11) {
                                o11 = new O(g0Var2);
                            } else {
                                g0 g0VarG2 = k0Var.g();
                                AbstractC6333z type2 = o11.getType();
                                l.f(type2, "getType(...)");
                                if (g0VarG2.d(type2) == null) {
                                    o11 = new O(g0Var2);
                                }
                            }
                            arrayList2.add(o11);
                        }
                        hD2 = i0.d(hD2, arrayList2, null, 2);
                    }
                    o0VarD = C.a(hD, hD2);
                } else {
                    if (!(o0VarK0 instanceof H)) {
                        throw new n();
                    }
                    H h3 = (H) o0VarK0;
                    if (h3.n0().getParameters().isEmpty() || h3.n0().d() == null) {
                        o0VarD = h3;
                    } else {
                        List<g0> parameters3 = h3.n0().getParameters();
                        l.f(parameters3, "getParameters(...)");
                        List<g0> list4 = parameters3;
                        ArrayList arrayList3 = new ArrayList(p.A(list4, 10));
                        for (g0 g0Var3 : list4) {
                            d0 o12 = (d0) v.e0(g0Var3.getIndex(), abstractC6333z.y());
                            boolean z12 = setB != null && setB.contains(g0Var3);
                            if (o12 == null || z12) {
                                o12 = new O(g0Var3);
                            } else {
                                g0 g0VarG3 = k0Var.g();
                                AbstractC6333z type3 = o12.getType();
                                l.f(type3, "getType(...)");
                                if (g0VarG3.d(type3) == null) {
                                    o12 = new O(g0Var3);
                                }
                            }
                            arrayList3.add(o12);
                        }
                        o0VarD = i0.d(h3, arrayList3, null, 2);
                    }
                }
                iVar.add(k0Var.h(o.m(o0VarD, o0VarK0), p0.OUT_VARIANCE));
            } else if (interfaceC1075hD instanceof g0) {
                Set<g0> setB2 = aVar.b();
                if (setB2 == null || !setB2.contains(interfaceC1075hD)) {
                    List<AbstractC6333z> upperBounds = ((g0) interfaceC1075hD).getUpperBounds();
                    l.f(upperBounds, "getUpperBounds(...)");
                    iVar.addAll(c(k0Var, upperBounds, aVar));
                } else {
                    iVar.add(a(aVar));
                }
            }
        }
        return b.e(iVar);
    }
}
