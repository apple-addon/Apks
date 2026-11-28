package Ri;

import E1.C1059s;
import Ei.C1084q;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.a0;
import Ei.n0;
import Hi.C1202a;
import Hi.X;
import Hi.e0;
import N5.b0;
import Ni.C1678d;
import Ni.C1681g;
import Ni.C1682h;
import Ni.C1683i;
import com.apple.android.music.library3.X0;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p426uj.AbstractC6333z;
import p426uj.l0;
import p426uj.m0;

/* JADX INFO: renamed from: Ri.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2042v extends L {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f18432v = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC1072e f18433n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ui.g f18434o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f18435p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p408tj.i<List<InterfaceC1071d>> f18436q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p408tj.i<Set<p087dj.f>> f18437r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p408tj.i<Set<p087dj.f>> f18438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p408tj.i<Map<p087dj.f, Ui.n>> f18439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p408tj.h<p087dj.f, InterfaceC1072e> f18440u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2042v(Qi.i c10, InterfaceC1072e ownerDescriptor, Ui.g jClass, boolean z10, C2042v c2042v) {
        super(c10, c2042v);
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(ownerDescriptor, "ownerDescriptor");
        kotlin.jvm.internal.l.g(jClass, "jClass");
        this.f18433n = ownerDescriptor;
        this.f18434o = jClass;
        this.f18435p = z10;
        p408tj.c cVar = c10.f15907a.f15874a;
        Qi.b bVar = new Qi.b(c10, this);
        cVar.getClass();
        this.f18436q = new tj.c.h(cVar, bVar);
        Bi.j jVar = new Bi.j(this, 1);
        cVar.getClass();
        this.f18437r = new tj.c.h(cVar, jVar);
        C2036o c2036o = new C2036o(c10, this, 0);
        cVar.getClass();
        this.f18438s = new tj.c.h(cVar, c2036o);
        Bi.n nVar = new Bi.n(this, 1);
        cVar.getClass();
        this.f18439t = new tj.c.h(cVar, nVar);
        this.f18440u = cVar.f(new C2037p(c10, this));
    }

    public static a0 A(a0 a0Var, InterfaceC1088v interfaceC1088v, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return a0Var;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            a0 a0Var2 = (a0) it.next();
            if (!a0Var.equals(a0Var2) && a0Var2.q0() == null && D(a0Var2, interfaceC1088v)) {
                InterfaceC1088v interfaceC1088vBuild = a0Var.F0().f().build();
                kotlin.jvm.internal.l.d(interfaceC1088vBuild);
                return (a0) interfaceC1088vBuild;
            }
        }
        return a0Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    public static a0 B(a0 a0Var) {
        p087dj.c cVarG;
        List<n0> listG = a0Var.g();
        kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
        n0 n0Var = (n0) p042bi.v.m0(listG);
        if (n0Var != null) {
            InterfaceC1075h interfaceC1075hD = n0Var.getType().n0().d();
            if (interfaceC1075hD != null) {
                p087dj.d dVarH = p232kj.d.h(interfaceC1075hD);
                if (!dVarH.d()) {
                    dVarH = null;
                }
                if (dVarH != null) {
                    cVarG = dVarH.g();
                } else {
                    cVarG = null;
                }
            } else {
                cVarG = null;
            }
            if (!kotlin.jvm.internal.l.c(cVarG, Bi.s.f1483g)) {
                n0Var = null;
            }
            if (n0Var != null) {
                InterfaceC1088v.a<? extends InterfaceC1088v> aVarF0 = a0Var.F0();
                List<n0> listG2 = a0Var.g();
                kotlin.jvm.internal.l.f(listG2, "getValueParameters(...)");
                a0 a0Var2 = (a0) aVarF0.a(p042bi.v.W(listG2)).n(n0Var.getType().y().get(0).getType()).build();
                X x10 = (X) a0Var2;
                if (x10 != null) {
                    x10.f6343X = true;
                }
                return a0Var2;
            }
        }
        return null;
    }

    public static boolean D(InterfaceC1088v interfaceC1088v, InterfaceC1088v interfaceC1088v2) {
        gj.l.c.a aVarB = p151gj.l.f58877e.n(interfaceC1088v2, interfaceC1088v, true).b();
        kotlin.jvm.internal.l.f(aVarB, "getResult(...)");
        return aVarB == gj.l.c.a.OVERRIDABLE && !Ni.t.a.a(interfaceC1088v2, interfaceC1088v);
    }

    public static boolean E(a0 a0Var, a0 a0Var2) {
        int i10 = C1678d.l;
        kotlin.jvm.internal.l.g(a0Var, "<this>");
        a0 a0VarA = a0Var2;
        if (kotlin.jvm.internal.l.c(a0Var.getName().e(), "removeAt")) {
            a0VarA = a0Var2;
            if (kotlin.jvm.internal.l.c(Wi.y.b(a0Var), Ni.K.f13499g.f13508e)) {
                a0VarA = a0Var2.a();
            }
        }
        kotlin.jvm.internal.l.d(a0VarA);
        return D(a0VarA, a0Var);
    }

    public static a0 F(Ei.U u9, String str, p308oi.l lVar) {
        a0 a0Var;
        Iterator it = ((Iterable) lVar.invoke(p087dj.f.o(str))).iterator();
        do {
            a0Var = null;
            if (!it.hasNext()) {
                break;
            }
            a0 a0Var2 = (a0) it.next();
            if (a0Var2.g().size() == 0) {
                vj.o oVar = vj.d.f77903a;
                AbstractC6333z returnType = a0Var2.getReturnType();
                if (returnType == null ? false : oVar.d(returnType, u9.getType())) {
                    a0Var = a0Var2;
                }
            }
        } while (a0Var == null);
        return a0Var;
    }

    public static a0 H(Ei.U u9, p308oi.l lVar) {
        a0 a0Var;
        AbstractC6333z returnType;
        String strE = u9.getName().e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        Iterator it = ((Iterable) lVar.invoke(p087dj.f.o(Ni.A.b(strE)))).iterator();
        do {
            a0Var = null;
            if (!it.hasNext()) {
                break;
            }
            a0 a0Var2 = (a0) it.next();
            if (a0Var2.g().size() == 1 && (returnType = a0Var2.getReturnType()) != null) {
                p087dj.f fVar = Bi.m.f1460e;
                if (Bi.m.E(returnType, Bi.s.a.f1525d)) {
                    vj.o oVar = vj.d.f77903a;
                    List<n0> listG = a0Var2.g();
                    kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                    if (oVar.c(((n0) p042bi.v.z0(listG)).getType(), u9.getType())) {
                        a0Var = a0Var2;
                    }
                }
            }
        } while (a0Var == null);
        return a0Var;
    }

    public static boolean K(a0 a0Var, InterfaceC1088v interfaceC1088v) {
        String strA = Wi.y.a(a0Var, 2);
        InterfaceC1088v interfaceC1088vA = interfaceC1088v.a();
        kotlin.jvm.internal.l.f(interfaceC1088vA, "getOriginal(...)");
        return kotlin.jvm.internal.l.c(strA, Wi.y.a(interfaceC1088vA, 2)) && !D(a0Var, interfaceC1088v);
    }

    public final boolean C(Ei.U u9, p308oi.l<? super p087dj.f, ? extends Collection<? extends a0>> lVar) {
        if (b0.g(u9)) {
            return false;
        }
        a0 a0VarG = G(u9, lVar);
        a0 a0VarH = H(u9, lVar);
        if (a0VarG == null) {
            return false;
        }
        if (u9.N()) {
            return a0VarH != null && a0VarH.p() == a0VarG.p();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    public final a0 G(Ei.U u9, p308oi.l<? super p087dj.f, ? extends Collection<? extends a0>> lVar) {
        p087dj.f fVar;
        Hi.U getter = u9.getGetter();
        String strE = null;
        Ei.V v9 = getter != null ? (Ei.V) Ni.J.b(getter) : null;
        if (v9 != null) {
            Bi.m.A(v9);
            InterfaceC1069b interfaceC1069bB = p232kj.d.b(p232kj.d.k(v9), C1683i.f13518a);
            if (interfaceC1069bB != null && (fVar = (p087dj.f) C1682h.f13514a.get(p232kj.d.g(interfaceC1069bB))) != null) {
                strE = fVar.e();
            }
        }
        if (strE != null && !Ni.J.d(this.f18433n, v9)) {
            return F(u9, strE, lVar);
        }
        String strE2 = u9.getName().e();
        kotlin.jvm.internal.l.f(strE2, "asString(...)");
        return F(u9, Ni.A.a(strE2), lVar);
    }

    public final LinkedHashSet I(p087dj.f fVar) {
        Collection<AbstractC6333z> collectionZ = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionZ.iterator();
        while (it.hasNext()) {
            p042bi.s.D(((AbstractC6333z) it.next()).l().f(fVar, Mi.c.WHEN_GET_SUPER_MEMBERS), linkedHashSet);
        }
        return linkedHashSet;
    }

    public final Set<Ei.U> J(p087dj.f fVar) {
        Collection<AbstractC6333z> collectionZ = z();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionZ.iterator();
        while (it.hasNext()) {
            Collection collectionB = ((AbstractC6333z) it.next()).l().b(fVar, Mi.c.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(collectionB, 10));
            Iterator it2 = collectionB.iterator();
            while (it2.hasNext()) {
                arrayList2.add((Ei.U) it2.next());
            }
            p042bi.s.D(arrayList2, arrayList);
        }
        return p042bi.v.R0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:? A[LOOP:1: B:56:0x012d->B:102:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[LOOP:3: B:74:0x0186->B:110:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:64:0x0151  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0182  */
    /* JADX WARN: Code duplicated, block: B:76:0x018c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0199  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cf A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00e9 A[SYNTHETIC] */
    public final boolean L(a0 a0Var) {
        Iterable iterableU;
        p087dj.f fVar;
        p087dj.f name;
        a0 a0VarB;
        LinkedHashSet<a0> linkedHashSetI;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        InterfaceC1088v interfaceC1088vA;
        ArrayList arrayList2;
        a0 a0Var2;
        Iterator it3;
        a0 a0Var3;
        p087dj.f name2 = a0Var.getName();
        kotlin.jvm.internal.l.f(name2, "getName(...)");
        String strE = name2.e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        p087dj.c cVar = Ni.A.f13451a;
        if (Gj.w.E(strE, "get", false) || Gj.w.E(strE, "is", false)) {
            p087dj.f fVarQ = B3.h.q(name2, "get", null, 12);
            if (fVarQ == null) {
                fVarQ = B3.h.q(name2, "is", null, 8);
            }
            iterableU = p042bi.o.u(fVarQ);
        } else if (Gj.w.E(strE, "set", false)) {
            iterableU = p042bi.n.P(new p087dj.f[]{B3.h.q(name2, "set", null, 4), B3.h.q(name2, "set", "is", 4)});
        } else {
            iterableU = (List) C1682h.f13515b.get(name2);
            if (iterableU == null) {
                iterableU = p042bi.x.f36258a;
            }
        }
        Iterable iterable = iterableU;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            ArrayList arrayList3 = Ni.K.f13493a;
            p087dj.f name3 = a0Var.getName();
            kotlin.jvm.internal.l.f(name3, "getName(...)");
            fVar = (p087dj.f) Ni.K.f13503k.get(name3);
            if (fVar == null) {
                int i10 = C1681g.l;
                name = a0Var.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                if (!C1681g.b(name)) {
                    a0VarB = B(a0Var);
                    if (a0VarB == null) {
                        return true;
                    }
                    p087dj.f name4 = a0Var.getName();
                    kotlin.jvm.internal.l.f(name4, "getName(...)");
                    linkedHashSetI = I(name4);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    for (a0 a0Var4 : linkedHashSetI) {
                        if (a0Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                p087dj.f name5 = a0Var.getName();
                kotlin.jvm.internal.l.f(name5, "getName(...)");
                LinkedHashSet linkedHashSetI2 = I(name5);
                arrayList = new ArrayList();
                it = linkedHashSetI2.iterator();
                while (it.hasNext()) {
                    interfaceC1088vA = C1681g.a((a0) it.next());
                    if (interfaceC1088vA != null) {
                        arrayList.add(interfaceC1088vA);
                    }
                }
                if (arrayList.isEmpty()) {
                    a0VarB = B(a0Var);
                    if (a0VarB == null) {
                        return true;
                    }
                    p087dj.f name6 = a0Var.getName();
                    kotlin.jvm.internal.l.f(name6, "getName(...)");
                    linkedHashSetI = I(name6);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (a0Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(a0Var, (InterfaceC1088v) it2.next())) {
                    }
                }
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name7 = a0Var.getName();
                kotlin.jvm.internal.l.f(name7, "getName(...)");
                linkedHashSetI = I(name7);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            LinkedHashSet linkedHashSetI3 = I(fVar);
            arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI3) {
                a0Var3 = (a0) obj;
                kotlin.jvm.internal.l.g(a0Var3, "<this>");
                if (Ni.J.b(a0Var3) != null) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                int i11 = C1681g.l;
                name = a0Var.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                if (!C1681g.b(name)) {
                    a0VarB = B(a0Var);
                    if (a0VarB == null) {
                        return true;
                    }
                    p087dj.f name8 = a0Var.getName();
                    kotlin.jvm.internal.l.f(name8, "getName(...)");
                    linkedHashSetI = I(name8);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (a0Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                p087dj.f name9 = a0Var.getName();
                kotlin.jvm.internal.l.f(name9, "getName(...)");
                LinkedHashSet linkedHashSetI4 = I(name9);
                arrayList = new ArrayList();
                it = linkedHashSetI4.iterator();
                while (it.hasNext()) {
                    interfaceC1088vA = C1681g.a((a0) it.next());
                    if (interfaceC1088vA != null) {
                        arrayList.add(interfaceC1088vA);
                    }
                }
                if (arrayList.isEmpty()) {
                    a0VarB = B(a0Var);
                    if (a0VarB == null) {
                        return true;
                    }
                    p087dj.f name10 = a0Var.getName();
                    kotlin.jvm.internal.l.f(name10, "getName(...)");
                    linkedHashSetI = I(name10);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (a0Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(a0Var, (InterfaceC1088v) it2.next())) {
                    }
                }
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name11 = a0Var.getName();
                kotlin.jvm.internal.l.f(name11, "getName(...)");
                linkedHashSetI = I(name11);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            InterfaceC1088v.a<? extends InterfaceC1088v> aVarF0 = a0Var.F0();
            aVarF0.o(fVar);
            aVarF0.r();
            aVarF0.j();
            InterfaceC1088v interfaceC1088vBuild = aVarF0.build();
            kotlin.jvm.internal.l.d(interfaceC1088vBuild);
            a0Var2 = (a0) interfaceC1088vBuild;
            if (arrayList2.isEmpty()) {
                int i12 = C1681g.l;
                name = a0Var.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                if (!C1681g.b(name)) {
                    a0VarB = B(a0Var);
                    if (a0VarB == null) {
                        return true;
                    }
                    p087dj.f name12 = a0Var.getName();
                    kotlin.jvm.internal.l.f(name12, "getName(...)");
                    linkedHashSetI = I(name12);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (a0Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                p087dj.f name13 = a0Var.getName();
                kotlin.jvm.internal.l.f(name13, "getName(...)");
                LinkedHashSet linkedHashSetI5 = I(name13);
                arrayList = new ArrayList();
                it = linkedHashSetI5.iterator();
                while (it.hasNext()) {
                    interfaceC1088vA = C1681g.a((a0) it.next());
                    if (interfaceC1088vA != null) {
                        arrayList.add(interfaceC1088vA);
                    }
                }
                if (arrayList.isEmpty()) {
                    a0VarB = B(a0Var);
                    if (a0VarB == null) {
                        return true;
                    }
                    p087dj.f name14 = a0Var.getName();
                    kotlin.jvm.internal.l.f(name14, "getName(...)");
                    linkedHashSetI = I(name14);
                    if (linkedHashSetI.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (a0Var4.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (K(a0Var, (InterfaceC1088v) it2.next())) {
                    }
                }
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name15 = a0Var.getName();
                kotlin.jvm.internal.l.f(name15, "getName(...)");
                linkedHashSetI = I(name15);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (E((a0) it3.next(), a0Var2)) {
                }
            }
            int i13 = C1681g.l;
            name = a0Var.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            if (!C1681g.b(name)) {
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name16 = a0Var.getName();
                kotlin.jvm.internal.l.f(name16, "getName(...)");
                linkedHashSetI = I(name16);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            p087dj.f name17 = a0Var.getName();
            kotlin.jvm.internal.l.f(name17, "getName(...)");
            LinkedHashSet linkedHashSetI6 = I(name17);
            arrayList = new ArrayList();
            it = linkedHashSetI6.iterator();
            while (it.hasNext()) {
                interfaceC1088vA = C1681g.a((a0) it.next());
                if (interfaceC1088vA != null) {
                    arrayList.add(interfaceC1088vA);
                }
            }
            if (arrayList.isEmpty()) {
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name18 = a0Var.getName();
                kotlin.jvm.internal.l.f(name18, "getName(...)");
                linkedHashSetI = I(name18);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(a0Var, (InterfaceC1088v) it2.next())) {
                }
            }
            a0VarB = B(a0Var);
            if (a0VarB == null) {
                return true;
            }
            p087dj.f name19 = a0Var.getName();
            kotlin.jvm.internal.l.f(name19, "getName(...)");
            linkedHashSetI = I(name19);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (a0Var4.isSuspend()) {
                }
            }
            return true;
        }
        Iterator it4 = iterable.iterator();
        while (it4.hasNext()) {
            Set<Ei.U> setJ = J((p087dj.f) it4.next());
            if (!(setJ instanceof Collection) || !setJ.isEmpty()) {
                for (Ei.U u9 : setJ) {
                    if (C(u9, new r(a0Var, this))) {
                        if (!u9.N()) {
                            String strE2 = a0Var.getName().e();
                            kotlin.jvm.internal.l.f(strE2, "asString(...)");
                            if (!Gj.w.E(strE2, "set", false)) {
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList4 = Ni.K.f13493a;
        p087dj.f name20 = a0Var.getName();
        kotlin.jvm.internal.l.f(name20, "getName(...)");
        fVar = (p087dj.f) Ni.K.f13503k.get(name20);
        if (fVar == null) {
            int i14 = C1681g.l;
            name = a0Var.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            if (!C1681g.b(name)) {
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name110 = a0Var.getName();
                kotlin.jvm.internal.l.f(name110, "getName(...)");
                linkedHashSetI = I(name110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend() || !D(a0VarB, a0Var4)) {
                    }
                }
                return true;
            }
            p087dj.f name111 = a0Var.getName();
            kotlin.jvm.internal.l.f(name111, "getName(...)");
            LinkedHashSet linkedHashSetI7 = I(name111);
            arrayList = new ArrayList();
            it = linkedHashSetI7.iterator();
            while (it.hasNext()) {
                interfaceC1088vA = C1681g.a((a0) it.next());
                if (interfaceC1088vA != null) {
                    arrayList.add(interfaceC1088vA);
                }
            }
            if (arrayList.isEmpty()) {
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name112 = a0Var.getName();
                kotlin.jvm.internal.l.f(name112, "getName(...)");
                linkedHashSetI = I(name112);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(a0Var, (InterfaceC1088v) it2.next())) {
                }
            }
            a0VarB = B(a0Var);
            if (a0VarB == null) {
                return true;
            }
            p087dj.f name113 = a0Var.getName();
            kotlin.jvm.internal.l.f(name113, "getName(...)");
            linkedHashSetI = I(name113);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (a0Var4.isSuspend()) {
                }
            }
            return true;
        }
        LinkedHashSet linkedHashSetI8 = I(fVar);
        arrayList2 = new ArrayList();
        while (r2.hasNext()) {
            a0Var3 = (a0) obj;
            kotlin.jvm.internal.l.g(a0Var3, "<this>");
            if (Ni.J.b(a0Var3) != null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            int i15 = C1681g.l;
            name = a0Var.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            if (!C1681g.b(name)) {
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name114 = a0Var.getName();
                kotlin.jvm.internal.l.f(name114, "getName(...)");
                linkedHashSetI = I(name114);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            p087dj.f name115 = a0Var.getName();
            kotlin.jvm.internal.l.f(name115, "getName(...)");
            LinkedHashSet linkedHashSetI9 = I(name115);
            arrayList = new ArrayList();
            it = linkedHashSetI9.iterator();
            while (it.hasNext()) {
                interfaceC1088vA = C1681g.a((a0) it.next());
                if (interfaceC1088vA != null) {
                    arrayList.add(interfaceC1088vA);
                }
            }
            if (arrayList.isEmpty()) {
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name116 = a0Var.getName();
                kotlin.jvm.internal.l.f(name116, "getName(...)");
                linkedHashSetI = I(name116);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(a0Var, (InterfaceC1088v) it2.next())) {
                }
            }
            a0VarB = B(a0Var);
            if (a0VarB == null) {
                return true;
            }
            p087dj.f name117 = a0Var.getName();
            kotlin.jvm.internal.l.f(name117, "getName(...)");
            linkedHashSetI = I(name117);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (a0Var4.isSuspend()) {
                }
            }
            return true;
        }
        InterfaceC1088v.a<? extends InterfaceC1088v> aVarF1 = a0Var.F0();
        aVarF1.o(fVar);
        aVarF1.r();
        aVarF1.j();
        InterfaceC1088v interfaceC1088vBuild2 = aVarF1.build();
        kotlin.jvm.internal.l.d(interfaceC1088vBuild2);
        a0Var2 = (a0) interfaceC1088vBuild2;
        if (arrayList2.isEmpty()) {
            int i16 = C1681g.l;
            name = a0Var.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            if (!C1681g.b(name)) {
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name118 = a0Var.getName();
                kotlin.jvm.internal.l.f(name118, "getName(...)");
                linkedHashSetI = I(name118);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            p087dj.f name119 = a0Var.getName();
            kotlin.jvm.internal.l.f(name119, "getName(...)");
            LinkedHashSet linkedHashSetI10 = I(name119);
            arrayList = new ArrayList();
            it = linkedHashSetI10.iterator();
            while (it.hasNext()) {
                interfaceC1088vA = C1681g.a((a0) it.next());
                if (interfaceC1088vA != null) {
                    arrayList.add(interfaceC1088vA);
                }
            }
            if (arrayList.isEmpty()) {
                a0VarB = B(a0Var);
                if (a0VarB == null) {
                    return true;
                }
                p087dj.f name1110 = a0Var.getName();
                kotlin.jvm.internal.l.f(name1110, "getName(...)");
                linkedHashSetI = I(name1110);
                if (linkedHashSetI.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (a0Var4.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (K(a0Var, (InterfaceC1088v) it2.next())) {
                }
            }
            a0VarB = B(a0Var);
            if (a0VarB == null) {
                return true;
            }
            p087dj.f name1111 = a0Var.getName();
            kotlin.jvm.internal.l.f(name1111, "getName(...)");
            linkedHashSetI = I(name1111);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (a0Var4.isSuspend()) {
                }
            }
            return true;
        }
        it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            if (E((a0) it3.next(), a0Var2)) {
            }
        }
        int i17 = C1681g.l;
        name = a0Var.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        if (!C1681g.b(name)) {
            a0VarB = B(a0Var);
            if (a0VarB == null) {
                return true;
            }
            p087dj.f name1112 = a0Var.getName();
            kotlin.jvm.internal.l.f(name1112, "getName(...)");
            linkedHashSetI = I(name1112);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (a0Var4.isSuspend()) {
                }
            }
            return true;
        }
        p087dj.f name1113 = a0Var.getName();
        kotlin.jvm.internal.l.f(name1113, "getName(...)");
        LinkedHashSet linkedHashSetI11 = I(name1113);
        arrayList = new ArrayList();
        it = linkedHashSetI11.iterator();
        while (it.hasNext()) {
            interfaceC1088vA = C1681g.a((a0) it.next());
            if (interfaceC1088vA != null) {
                arrayList.add(interfaceC1088vA);
            }
        }
        if (arrayList.isEmpty()) {
            a0VarB = B(a0Var);
            if (a0VarB == null) {
                return true;
            }
            p087dj.f name1114 = a0Var.getName();
            kotlin.jvm.internal.l.f(name1114, "getName(...)");
            linkedHashSetI = I(name1114);
            if (linkedHashSetI.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (a0Var4.isSuspend()) {
                }
            }
            return true;
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (K(a0Var, (InterfaceC1088v) it2.next())) {
            }
        }
        a0VarB = B(a0Var);
        if (a0VarB == null) {
            return true;
        }
        p087dj.f name1115 = a0Var.getName();
        kotlin.jvm.internal.l.f(name1115, "getName(...)");
        linkedHashSetI = I(name1115);
        if (linkedHashSetI.isEmpty()) {
            return true;
        }
        while (r10.hasNext()) {
            if (a0Var4.isSuspend()) {
            }
        }
        return true;
        return false;
    }

    public final void M(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        Qi.c cVar = this.f18337b.f15907a;
        C1059s.e(cVar.f15886n, location, this.f18433n, name);
    }

    public final ArrayList N(p087dj.f fVar) {
        Collection<Ui.q> collectionE = this.f18340e.invoke().e(fVar);
        ArrayList arrayList = new ArrayList(p042bi.p.A(collectionE, 10));
        Iterator<T> it = collectionE.iterator();
        while (it.hasNext()) {
            arrayList.add(t((Ui.q) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(p087dj.f fVar) {
        LinkedHashSet linkedHashSetI = I(fVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetI) {
            a0 a0Var = (a0) obj;
            kotlin.jvm.internal.l.g(a0Var, "<this>");
            if (Ni.J.b(a0Var) == null && C1681g.a(a0Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // Ri.L, p288nj.m, p288nj.l
    public final Collection b(p087dj.f name, Mi.c location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        M(name, location);
        return super.b(name, location);
    }

    @Override // Ri.L, p288nj.m, p288nj.l
    public final Collection<a0> f(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        M(name, location);
        return super.f(name, location);
    }

    @Override // p288nj.m, p288nj.o
    public final InterfaceC1075h g(p087dj.f name, Mi.a location) {
        p408tj.h<p087dj.f, InterfaceC1072e> hVar;
        InterfaceC1072e interfaceC1072eInvoke;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        M(name, location);
        C2042v c2042v = this.f18338c;
        return (c2042v == null || (hVar = c2042v.f18440u) == null || (interfaceC1072eInvoke = hVar.invoke(name)) == null) ? this.f18440u.invoke(name) : interfaceC1072eInvoke;
    }

    @Override // Ri.L
    public final Set h(p288nj.d kindFilter, p288nj.k kVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        return p042bi.L.u(this.f18437r.invoke(), this.f18439t.invoke().keySet());
    }

    @Override // Ri.L
    public final Set i(p288nj.d kindFilter, p288nj.k kVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        InterfaceC1072e interfaceC1072e = this.f18433n;
        Collection<AbstractC6333z> collectionB = interfaceC1072e.i().b();
        kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionB.iterator();
        while (it.hasNext()) {
            p042bi.s.D(((AbstractC6333z) it.next()).l().a(), linkedHashSet);
        }
        p408tj.i<InterfaceC2024c> iVar = this.f18340e;
        linkedHashSet.addAll(iVar.invoke().a());
        linkedHashSet.addAll(iVar.invoke().b());
        linkedHashSet.addAll(h(kindFilter, kVar));
        Qi.i iVar2 = this.f18337b;
        linkedHashSet.addAll(iVar2.f15907a.f15895x.h(interfaceC1072e, iVar2));
        return linkedHashSet;
    }

    @Override // Ri.L
    public final void j(p087dj.f name, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(name, "name");
        boolean zL = this.f18434o.l();
        InterfaceC1072e interfaceC1072e = this.f18433n;
        Qi.i iVar = this.f18337b;
        if (zL) {
            p408tj.i<InterfaceC2024c> iVar2 = this.f18340e;
            if (iVar2.invoke().f(name) != null) {
                if (arrayList.isEmpty()) {
                    Ui.v vVarF = iVar2.invoke().f(name);
                    kotlin.jvm.internal.l.d(vVarF);
                    Qi.f fVarI = D1.v.i(iVar, vVarF);
                    p087dj.f name2 = vVarF.getName();
                    Qi.c cVar = iVar.f15907a;
                    Pi.e eVarB1 = Pi.e.b1(interfaceC1072e, fVarI, name2, cVar.f15883j.a(vVarF), true);
                    Si.a aVarH = X0.h(l0.COMMON, false, null, 6);
                    AbstractC6333z abstractC6333zD = iVar.f15910d.d(vVarF.getType(), aVarH);
                    Ei.X xP = p();
                    p042bi.x xVar = p042bi.x.f36258a;
                    Ei.B.Companion.getClass();
                    eVarB1.a1(null, xP, xVar, xVar, xVar, abstractC6333zD, Ei.B.OPEN, C1084q.f3456e, null);
                    eVarB1.c1(false, false);
                    cVar.f15880g.getClass();
                    arrayList.add(eVarB1);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((a0) it.next()).g().isEmpty()) {
                        }
                    }
                    Ui.v vVarF2 = iVar2.invoke().f(name);
                    kotlin.jvm.internal.l.d(vVarF2);
                    Qi.f fVarI2 = D1.v.i(iVar, vVarF2);
                    p087dj.f name3 = vVarF2.getName();
                    Qi.c cVar2 = iVar.f15907a;
                    Pi.e eVarB2 = Pi.e.b1(interfaceC1072e, fVarI2, name3, cVar2.f15883j.a(vVarF2), true);
                    Si.a aVarH2 = X0.h(l0.COMMON, false, null, 6);
                    AbstractC6333z abstractC6333zD2 = iVar.f15910d.d(vVarF2.getType(), aVarH2);
                    Ei.X xP2 = p();
                    p042bi.x xVar2 = p042bi.x.f36258a;
                    Ei.B.Companion.getClass();
                    eVarB2.a1(null, xP2, xVar2, xVar2, xVar2, abstractC6333zD2, Ei.B.OPEN, C1084q.f3456e, null);
                    eVarB2.c1(false, false);
                    cVar2.f15880g.getClass();
                    arrayList.add(eVarB2);
                }
            }
        }
        iVar.f15907a.f15895x.e(interfaceC1072e, name, arrayList, iVar);
    }

    @Override // Ri.L
    public final InterfaceC2024c k() {
        return new C2023b(this.f18434o, C2038q.f18427a);
    }

    @Override // Ri.L
    public final void m(LinkedHashSet linkedHashSet, p087dj.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        LinkedHashSet linkedHashSetI = I(name);
        ArrayList arrayList = Ni.K.f13493a;
        if (!Ni.K.f13502j.contains(name) && !C1681g.b(name)) {
            if (!linkedHashSetI.isEmpty()) {
                Iterator it = linkedHashSetI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC1088v) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetI) {
                if (L((a0) obj)) {
                    arrayList2.add(obj);
                }
            }
            w(linkedHashSet, name, arrayList2, false);
            return;
        }
        Dj.e eVar = new Dj.e();
        LinkedHashSet linkedHashSetT = L0.a.t(name, linkedHashSetI, p042bi.x.f36258a, this.f18433n, p348qj.r.f74475a, this.f18337b.f15907a.f15893u.f77927e);
        x(name, linkedHashSet, linkedHashSetT, linkedHashSet, new C2040t(1, this, C2042v.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0));
        x(name, linkedHashSet, linkedHashSetT, eVar, new C2041u(1, this, C2042v.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetI) {
            if (L((a0) obj2)) {
                arrayList3.add(obj2);
            }
        }
        w(linkedHashSet, name, p042bi.v.u0(eVar, arrayList3), true);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [ai.k, java.lang.Object] */
    @Override // Ri.L
    public final void n(p087dj.f name, ArrayList arrayList) {
        Ui.q qVar;
        kotlin.jvm.internal.l.g(name, "name");
        boolean zJ = this.f18434o.j();
        Qi.i iVar = this.f18337b;
        if (zJ && (qVar = (Ui.q) p042bi.v.A0(this.f18340e.invoke().e(name))) != null) {
            Pi.f fVarT0 = Pi.f.T0(this.f18433n, D1.v.i(iVar, qVar), Ei.B.FINAL, Ni.L.a(qVar.getVisibility()), false, qVar.getName(), iVar.f15907a.f15883j.a(qVar), false);
            Hi.U uC = p151gj.g.c(fVarT0, Fi.g.a.f4448a);
            fVarT0.Q0(uC, null, null, null);
            kotlin.jvm.internal.l.g(iVar, "<this>");
            AbstractC6333z abstractC6333zL = L.l(qVar, new Qi.i(iVar.f15907a, new Qi.j(iVar, fVarT0, qVar, 0), iVar.f15909c));
            p042bi.x xVar = p042bi.x.f36258a;
            fVarT0.S0(abstractC6333zL, xVar, p(), null, xVar);
            uC.f6460y = abstractC6333zL;
            arrayList.add(fVarT0);
        }
        Set<Ei.U> setJ = J(name);
        if (setJ.isEmpty()) {
            return;
        }
        Dj.e eVar = new Dj.e();
        Dj.e eVar2 = new Dj.e();
        y(setJ, arrayList, eVar, new C1202a(this, 2));
        y(p042bi.L.s(setJ, eVar), eVar2, null, new C2039s(this, 0));
        LinkedHashSet linkedHashSetU = p042bi.L.u(setJ, eVar2);
        Qi.c cVar = iVar.f15907a;
        arrayList.addAll(L0.a.t(name, linkedHashSetU, arrayList, this.f18433n, cVar.f15879f, cVar.f15893u.f77927e));
    }

    @Override // Ri.L
    public final Set o(p288nj.d kindFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        if (this.f18434o.j()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.f18340e.invoke().c());
        Collection<AbstractC6333z> collectionB = this.f18433n.i().b();
        kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
        Iterator<T> it = collectionB.iterator();
        while (it.hasNext()) {
            p042bi.s.D(((AbstractC6333z) it.next()).l().c(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Ri.L
    public final Ei.X p() {
        InterfaceC1072e interfaceC1072e = this.f18433n;
        if (interfaceC1072e != null) {
            int i10 = p151gj.h.f58874a;
            return interfaceC1072e.H0();
        }
        p151gj.h.a(0);
        throw null;
    }

    @Override // Ri.L
    public final InterfaceC1078k q() {
        return this.f18433n;
    }

    @Override // Ri.L
    public final boolean r(Pi.e eVar) {
        if (this.f18434o.j()) {
            return false;
        }
        return L(eVar);
    }

    @Override // Ri.L
    public final L.a s(Ui.q method, ArrayList arrayList, AbstractC6333z abstractC6333z, List list) {
        kotlin.jvm.internal.l.g(method, "method");
        this.f18337b.f15907a.f15878e.getClass();
        if (this.f18433n != null) {
            List list2 = Collections.EMPTY_LIST;
            if (list2 != null) {
                return new L.a(abstractC6333z, list, arrayList, list2);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"));
        }
        Object[] objArr = new Object[3];
        switch (1) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "returnType";
                break;
            case 3:
                objArr[0] = "valueParameters";
                break;
            case 4:
                objArr[0] = "typeParameters";
                break;
            case 5:
                objArr[0] = "descriptor";
                break;
            case 6:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        objArr[2] = "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Ri.L
    public final String toString() {
        return "Lazy Java member scope for " + this.f18434o.c();
    }

    public final void v(ArrayList arrayList, Pi.b bVar, int i10, Ui.q qVar, AbstractC6333z abstractC6333z, AbstractC6333z abstractC6333z2) {
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        p087dj.f name = qVar.getName();
        if (abstractC6333z != null) {
            arrayList.add(new e0(bVar, null, i10, c0051a, name, m0.g(abstractC6333z, false), qVar.F(), false, false, abstractC6333z2 != null ? m0.g(abstractC6333z2, false) : null, this.f18337b.f15907a.f15883j.a(qVar)));
        } else {
            m0.a(2);
            throw null;
        }
    }

    public final void w(LinkedHashSet linkedHashSet, p087dj.f fVar, ArrayList arrayList, boolean z10) {
        Qi.c cVar = this.f18337b.f15907a;
        LinkedHashSet<a0> linkedHashSetT = L0.a.t(fVar, arrayList, linkedHashSet, this.f18433n, cVar.f15879f, cVar.f15893u.f77927e);
        if (!z10) {
            linkedHashSet.addAll(linkedHashSetT);
            return;
        }
        ArrayList arrayListU0 = p042bi.v.u0(linkedHashSetT, linkedHashSet);
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(linkedHashSetT, 10));
        for (a0 a0VarA : linkedHashSetT) {
            a0 a0Var = (a0) Ni.J.c(a0VarA);
            if (a0Var != null) {
                a0VarA = A(a0VarA, a0Var, arrayListU0);
            }
            arrayList2.add(a0VarA);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    public final void x(p087dj.f fVar, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, p308oi.l lVar) {
        a0 a0VarA;
        Object next;
        a0 a0Var;
        a0 a0VarA2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            a0 a0Var2 = (a0) it.next();
            a0 a0Var3 = (a0) Ni.J.b(a0Var2);
            a0 a0Var4 = null;
            if (a0Var3 != null) {
                String strA = Ni.J.a(a0Var3);
                kotlin.jvm.internal.l.d(strA);
                Iterator it2 = ((Collection) lVar.invoke(p087dj.f.o(strA))).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        a0VarA = null;
                        break;
                    }
                    InterfaceC1088v.a<? extends InterfaceC1088v> aVarF0 = ((a0) it2.next()).F0();
                    aVarF0.o(fVar);
                    aVarF0.r();
                    aVarF0.j();
                    InterfaceC1088v interfaceC1088vBuild = aVarF0.build();
                    kotlin.jvm.internal.l.d(interfaceC1088vBuild);
                    a0 a0Var5 = (a0) interfaceC1088vBuild;
                    if (E(a0Var3, a0Var5)) {
                        a0VarA = A(a0Var5, a0Var3, linkedHashSet);
                        break;
                    }
                }
            } else {
                a0VarA = null;
                break;
            }
            B3.h.e(abstractSet, a0VarA);
            InterfaceC1088v interfaceC1088vA = C1681g.a(a0Var2);
            if (interfaceC1088vA == null) {
                a0VarA2 = null;
            } else {
                p087dj.f name = interfaceC1088vA.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                Iterator it3 = ((Iterable) lVar.invoke(name)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!K((a0) next, interfaceC1088vA));
                a0 a0Var6 = (a0) next;
                if (a0Var6 != null) {
                    InterfaceC1088v.a<? extends InterfaceC1088v> aVarF1 = a0Var6.F0();
                    List<n0> listG = interfaceC1088vA.g();
                    kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                    List<n0> list = listG;
                    ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((n0) it4.next()).getType());
                    }
                    List<n0> listG2 = a0Var6.g();
                    kotlin.jvm.internal.l.f(listG2, "getValueParameters(...)");
                    aVarF1.a(C4609h0.d(arrayList, listG2, interfaceC1088vA));
                    aVarF1.r();
                    aVarF1.j();
                    aVarF1.l();
                    a0Var = (a0) aVarF1.build();
                } else {
                    a0Var = null;
                }
                if (a0Var == null) {
                    a0VarA2 = null;
                } else {
                    if (!L(a0Var)) {
                        a0Var = null;
                    }
                    if (a0Var != null) {
                        a0VarA2 = A(a0Var, interfaceC1088vA, linkedHashSet);
                    } else {
                        a0VarA2 = null;
                    }
                }
            }
            B3.h.e(abstractSet, a0VarA2);
            if (a0Var2.isSuspend()) {
                p087dj.f name2 = a0Var2.getName();
                kotlin.jvm.internal.l.f(name2, "getName(...)");
                Iterator it5 = ((Iterable) lVar.invoke(name2)).iterator();
                while (it5.hasNext()) {
                    a0 a0VarB = B((a0) it5.next());
                    if (a0VarB == null || !D(a0VarB, a0Var2)) {
                        a0VarB = null;
                    }
                    if (a0VarB != null) {
                        a0Var4 = a0VarB;
                        break;
                    }
                }
            }
            B3.h.e(abstractSet, a0Var4);
        }
    }

    public final void y(Set set, AbstractCollection abstractCollection, Dj.e eVar, p308oi.l lVar) {
        a0 a0VarH;
        Hi.V vJ;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Ei.U u9 = (Ei.U) it.next();
            Pi.d dVar = null;
            if (C(u9, lVar)) {
                a0 a0VarG = G(u9, lVar);
                kotlin.jvm.internal.l.d(a0VarG);
                if (u9.N()) {
                    a0VarH = H(u9, lVar);
                    kotlin.jvm.internal.l.d(a0VarH);
                } else {
                    a0VarH = null;
                }
                if (a0VarH != null) {
                    a0VarH.p();
                    a0VarG.p();
                }
                Pi.d dVar2 = new Pi.d(this.f18433n, a0VarG, a0VarH, u9);
                AbstractC6333z returnType = a0VarG.getReturnType();
                kotlin.jvm.internal.l.d(returnType);
                p042bi.x xVar = p042bi.x.f36258a;
                dVar2.S0(returnType, xVar, p(), null, xVar);
                Hi.U uI = p151gj.g.i(dVar2, a0VarG.getAnnotations(), false, a0VarG.h());
                uI.f6430x = a0VarG;
                uI.P0(dVar2.getType());
                if (a0VarH != null) {
                    List<n0> listG = a0VarH.g();
                    kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                    n0 n0Var = (n0) p042bi.v.d0(listG);
                    if (n0Var == null) {
                        throw new AssertionError("No parameter found for " + a0VarH);
                    }
                    vJ = p151gj.g.j(dVar2, a0VarH.getAnnotations(), n0Var.getAnnotations(), false, a0VarH.getVisibility(), a0VarH.h());
                    vJ.f6430x = a0VarH;
                } else {
                    vJ = null;
                }
                dVar2.Q0(uI, vJ, null, null);
                dVar = dVar2;
            }
            if (dVar != null) {
                abstractCollection.add(dVar);
                if (eVar != null) {
                    eVar.add(u9);
                    return;
                }
                return;
            }
        }
    }

    public final Collection<AbstractC6333z> z() {
        boolean z10 = this.f18435p;
        InterfaceC1072e interfaceC1072e = this.f18433n;
        if (!z10) {
            return this.f18337b.f15907a.f15893u.f77925c.g(interfaceC1072e);
        }
        Collection<AbstractC6333z> collectionB = interfaceC1072e.i().b();
        kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
        return collectionB;
    }
}
