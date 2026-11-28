package Di;

import Ei.U;
import H.C1151a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import p348qj.C6251n;
import p348qj.E;
import p503yi.B;
import p503yi.C;
import p503yi.a0;
import p503yi.h0;
import p503yi.n0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2945b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f2944a = i10;
        this.f2945b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f2944a) {
            case 0:
                return ((t) this.f2945b).f2954a.f6405d.e();
            case 1:
                p388sj.j jVar = (p388sj.j) this.f2945b;
                List<Yi.c> list = jVar.f75733e.f27040M;
                kotlin.jvm.internal.l.f(list, "getConstructorList(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (p021aj.b.f29162n.c(((Yi.c) obj).f27099d).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    C6251n c6251n = jVar.f75739x;
                    if (!zHasNext) {
                        return p042bi.v.u0(c6251n.f74461a.f74453n.e(jVar), p042bi.v.u0(p042bi.o.u(jVar.F()), arrayList2));
                    }
                    Yi.c cVar = (Yi.c) it.next();
                    E e10 = c6251n.f74469i;
                    kotlin.jvm.internal.l.d(cVar);
                    arrayList2.add(e10.d(cVar, false));
                }
                break;
            default:
                a0 a0Var = (a0) this.f2945b;
                p503yi.E e11 = a0Var.f85705g;
                e11.getClass();
                String name = a0Var.f85706h;
                kotlin.jvm.internal.l.g(name, "name");
                String signature = a0Var.f85707j;
                kotlin.jvm.internal.l.g(signature, "signature");
                Gj.k kVarD = p503yi.E.f85647a.d(signature);
                if (kVarD != null) {
                    String str = (String) ((Gj.k.a) kVarD.b()).get(1);
                    U uP = e11.p(Integer.parseInt(str));
                    if (uP != null) {
                        return uP;
                    }
                    StringBuilder sbH = C1151a.h("Local property #", str, " not found in ");
                    sbH.append(e11.g());
                    throw new h0(sbH.toString());
                }
                Collection<U> collectionT = e11.t(p087dj.f.o(name));
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : collectionT) {
                    if (kotlin.jvm.internal.l.c(n0.b((U) obj2).a(), signature)) {
                        arrayList3.add(obj2);
                    }
                }
                if (arrayList3.isEmpty()) {
                    StringBuilder sbB = A6.m.b("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                    sbB.append(e11);
                    throw new h0(sbB.toString());
                }
                if (arrayList3.size() == 1) {
                    return (U) p042bi.v.z0(arrayList3);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : arrayList3) {
                    Ei.r visibility = ((U) obj3).getVisibility();
                    Object arrayList4 = linkedHashMap.get(visibility);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap.put(visibility, arrayList4);
                    }
                    ((List) arrayList4).add(obj3);
                }
                TreeMap treeMap = new TreeMap(new B());
                treeMap.putAll(linkedHashMap);
                Collection collectionValues = treeMap.values();
                kotlin.jvm.internal.l.f(collectionValues, "<get-values>(...)");
                List list2 = (List) p042bi.v.k0(collectionValues);
                if (list2.size() == 1) {
                    return (U) p042bi.v.b0(list2);
                }
                String strJ0 = p042bi.v.j0(e11.t(p087dj.f.o(name)), "\n", null, null, C.f85645a, 30);
                StringBuilder sbB2 = A6.m.b("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                sbB2.append(e11);
                sbB2.append(':');
                sbB2.append(strJ0.length() == 0 ? " no members found" : "\n".concat(strJ0));
                throw new h0(sbB2.toString());
        }
    }
}
