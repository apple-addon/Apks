package p426uj;

import B3.h;
import Ei.InterfaceC1075h;
import Ei.f0;
import Ei.g0;
import Fi.b;
import Fi.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.p;
import p133g1.c;
import p504yj.a;
import wj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static W b(o0 o0Var, W w) {
        C6316h c6316hA;
        if (c.l(o0Var)) {
            return o0Var.U();
        }
        W other = o0Var.U();
        w.getClass();
        l.g(other, "other");
        if (w.isEmpty() && other.isEmpty()) {
            return w;
        }
        ArrayList arrayList = new ArrayList();
        Collection collectionValues = ((ConcurrentHashMap) W.f77019b.f499a).values();
        l.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            U u9 = (U) w.f511a.get(iIntValue);
            U u10 = (U) other.f511a.get(iIntValue);
            if (u9 == null) {
                c6316hA = u10 != null ? u10.a(u9) : null;
            } else {
                c6316hA = u9.a(u10);
            }
            h.e(arrayList, c6316hA);
        }
        return W.a.j(arrayList);
    }

    public final void a(g gVar, g gVar2) {
        HashSet hashSet = new HashSet();
        Iterator<b> it = gVar.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().c());
        }
        Iterator<b> it2 = gVar2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(it2.next().c());
        }
    }

    public final H c(T t9, W w, boolean z10, int i10, boolean z11) {
        p0 p0Var = p0.INVARIANT;
        f0 f0Var = t9.f77016b;
        d0 d0VarD = d(new f0(f0Var.s0(), p0Var), t9, null, i10);
        AbstractC6333z type = d0VarD.getType();
        l.f(type, "getType(...)");
        H hA = i0.a(type);
        if (c.l(hA)) {
            return hA;
        }
        d0VarD.c();
        a(hA.getAnnotations(), C6317i.a(w));
        if (!c.l(hA)) {
            hA = i0.d(hA, null, b(hA, w), 1);
        }
        H hI = m0.i(hA, z10);
        l.f(hI, "let(...)");
        if (!z11) {
            return hI;
        }
        Y yI = f0Var.i();
        l.f(yI, "getTypeConstructor(...)");
        return L.c(hI, C.d(t9.f77017c, nj.l.b.f66134b, w, yI, z10));
    }

    public final d0 d(d0 d0Var, T t9, g0 g0Var, int i10) {
        p0 p0VarB;
        AbstractC6333z rVar;
        p0 p0Var;
        p0 p0Var2;
        f0 typeAlias = t9.f77016b;
        if (i10 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + typeAlias.getName());
        }
        if (d0Var.b()) {
            l.d(g0Var);
            return m0.j(g0Var);
        }
        AbstractC6333z type = d0Var.getType();
        l.f(type, "getType(...)");
        Y constructor = type.n0();
        l.g(constructor, "constructor");
        InterfaceC1075h interfaceC1075hD = constructor.d();
        d0 d0Var2 = interfaceC1075hD instanceof g0 ? t9.f77018d.get(interfaceC1075hD) : null;
        if (d0Var2 != null) {
            if (d0Var2.b()) {
                l.d(g0Var);
                return m0.j(g0Var);
            }
            o0 o0VarK0 = d0Var2.getType().K0();
            p0 p0VarC = d0Var2.c();
            l.f(p0VarC, "getProjectionKind(...)");
            p0 p0VarC2 = d0Var.c();
            l.f(p0VarC2, "getProjectionKind(...)");
            if (p0VarC2 != p0VarC && p0VarC2 != (p0Var2 = p0.INVARIANT)) {
                if (p0VarC == p0Var2) {
                    p0VarC = p0VarC2;
                } else {
                    l.g(typeAlias, "typeAlias");
                }
            }
            if (g0Var == null || (p0VarB = g0Var.B()) == null) {
                p0VarB = p0.INVARIANT;
            }
            if (p0VarB != p0VarC && p0VarB != (p0Var = p0.INVARIANT)) {
                if (p0VarC == p0Var) {
                    p0VarC = p0Var;
                } else {
                    l.g(typeAlias, "typeAlias");
                }
            }
            a(type.getAnnotations(), o0VarK0.getAnnotations());
            if (o0VarK0 instanceof r) {
                r rVar2 = (r) o0VarK0;
                W newAttributes = b(rVar2, type.U());
                l.g(newAttributes, "newAttributes");
                rVar = new r(D1.c.m(rVar2.f77078c), newAttributes);
            } else {
                H hI = m0.i(i0.a(o0VarK0), type.I0());
                l.f(hI, "makeNullableIfNeeded(...)");
                W wU = type.U();
                if (!c.l(hI)) {
                    hI = i0.d(hI, null, b(hI, wU), 1);
                }
                rVar = hI;
            }
            return new f0(rVar, p0VarC);
        }
        o0 o0VarK1 = d0Var.getType().K0();
        if (!C6326s.a(o0VarK1)) {
            H hA = i0.a(o0VarK1);
            if (!c.l(hA) && m0.c(hA, p504yj.b.f85815a, null)) {
                Y yN0 = hA.n0();
                InterfaceC1075h interfaceC1075hD2 = yN0.d();
                yN0.getParameters().size();
                hA.y().size();
                if (!(interfaceC1075hD2 instanceof g0)) {
                    int i11 = 0;
                    if (!(interfaceC1075hD2 instanceof f0)) {
                        H hE = e(hA, t9, i10);
                        k0.d(hE);
                        for (Object obj : hE.y()) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                o.z();
                                throw null;
                            }
                            d0 d0Var3 = (d0) obj;
                            if (!d0Var3.b()) {
                                AbstractC6333z type2 = d0Var3.getType();
                                l.f(type2, "getType(...)");
                                if (!m0.c(type2, a.f85814a, null)) {
                                    hA.y().get(i11);
                                    hA.n0().getParameters().get(i11);
                                }
                            }
                            i11 = i12;
                        }
                        return new f0(hE, d0Var.c());
                    }
                    f0 f0Var = (f0) interfaceC1075hD2;
                    if (t9.a(f0Var)) {
                        return new f0(wj.l.c(k.RECURSIVE_TYPE_ALIAS, f0Var.getName().f56905a), p0.INVARIANT);
                    }
                    List<d0> listY = hA.y();
                    ArrayList arrayList = new ArrayList(p.A(listY, 10));
                    for (Object obj2 : listY) {
                        int i13 = i11 + 1;
                        if (i11 < 0) {
                            o.z();
                            throw null;
                        }
                        arrayList.add(d((d0) obj2, t9, yN0.getParameters().get(i11), i10 + 1));
                        i11 = i13;
                    }
                    H hC = c(T.a.a(t9, f0Var, arrayList), hA.U(), hA.I0(), i10 + 1, false);
                    H hE2 = e(hA, t9, i10);
                    if (!C6326s.a(hC)) {
                        hC = L.c(hC, hE2);
                    }
                    return new f0(hC, d0Var.c());
                }
            }
        }
        return d0Var;
    }

    public final H e(H h3, T t9, int i10) {
        Y yN0 = h3.n0();
        List<d0> listY = h3.y();
        ArrayList arrayList = new ArrayList(p.A(listY, 10));
        int i11 = 0;
        for (Object obj : listY) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                o.z();
                throw null;
            }
            d0 d0Var = (d0) obj;
            d0 d0VarD = d(d0Var, t9, yN0.getParameters().get(i11), i10 + 1);
            if (!d0VarD.b()) {
                d0VarD = new f0(m0.h(d0VarD.getType(), d0Var.getType().I0()), d0VarD.c());
            }
            arrayList.add(d0VarD);
            i11 = i12;
        }
        return i0.d(h3, arrayList, null, 2);
    }
}
