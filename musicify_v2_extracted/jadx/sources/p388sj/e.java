package p388sj;

import Ei.C1089w;
import Ei.E;
import Ei.InterfaceC1071d;
import Ei.W;
import Ei.n0;
import Yi.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p021aj.c;
import p042bi.p;
import p042bi.v;
import p087dj.f;
import p308oi.a;
import p348qj.C6251n;
import p348qj.F;
import p348qj.N;
import p426uj.H;
import p484xj.g;
import p503yi.a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f75715b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f75714a = i10;
        this.f75715b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List<Yi.p>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        Object c1089w;
        g gVarD;
        ?? arrayList;
        switch (this.f75714a) {
            case 0:
                j jVar = (j) this.f75715b;
                if (!jVar.isInline() && !jVar.q()) {
                    return null;
                }
                C6251n c6251n = jVar.f75739x;
                c nameResolver = c6251n.f74462b;
                m mVar = new m(1, jVar, j.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
                b bVar = jVar.f75733e;
                l.g(bVar, "<this>");
                l.g(nameResolver, "nameResolver");
                p021aj.g gVar = c6251n.f74464d;
                int size = bVar.f27051b0.size();
                N n10 = c6251n.f74468h;
                if (size > 0) {
                    List<Integer> list = bVar.f27051b0;
                    l.f(list, "getMultiFieldValueClassUnderlyingNameList(...)");
                    List<Integer> list2 = list;
                    ArrayList arrayList2 = new ArrayList(p.A(list2, 10));
                    for (Integer num : list2) {
                        l.d(num);
                        arrayList2.add(F.b(nameResolver, num.intValue()));
                    }
                    Pair pair = new Pair(Integer.valueOf(bVar.f27057e0.size()), Integer.valueOf(bVar.f27055d0.size()));
                    if (pair.equals(new Pair(Integer.valueOf(arrayList2.size()), 0))) {
                        List<Integer> list3 = bVar.f27057e0;
                        l.f(list3, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
                        List<Integer> list4 = list3;
                        arrayList = new ArrayList(p.A(list4, 10));
                        for (Integer num2 : list4) {
                            l.d(num2);
                            arrayList.add(gVar.a(num2.intValue()));
                        }
                    } else {
                        if (!pair.equals(new Pair(0, Integer.valueOf(arrayList2.size())))) {
                            throw new IllegalStateException(("class " + F.b(nameResolver, bVar.f27056e) + " has illegal multi-field value class representation").toString());
                        }
                        arrayList = bVar.f27055d0;
                    }
                    l.d(arrayList);
                    Iterable<Yi.p> iterable = (Iterable) arrayList;
                    ArrayList arrayList3 = new ArrayList(p.A(iterable, 10));
                    for (Yi.p p8 : iterable) {
                        l.g(p8, "p0");
                        arrayList3.add(n10.d(p8, true));
                    }
                    c1089w = new E(v.U0(arrayList2, arrayList3));
                } else if ((bVar.f27052c & 8) == 8) {
                    f fVarB = F.b(nameResolver, bVar.f27047Y);
                    int i10 = bVar.f27052c;
                    Yi.p pVarA = (i10 & 16) == 16 ? bVar.f27048Z : (i10 & 32) == 32 ? gVar.a(bVar.f27049a0) : null;
                    if ((pVarA == null || (gVarD = n10.d(pVarA, true)) == null) && (gVarD = (g) mVar.invoke(fVarB)) == null) {
                        throw new IllegalStateException(("cannot determine underlying type for value class " + F.b(nameResolver, bVar.f27056e) + " with property " + fVarB).toString());
                    }
                    c1089w = new C1089w(fVarB, gVarD);
                } else {
                    c1089w = null;
                }
                if (c1089w != null) {
                    return c1089w;
                }
                if (jVar.f75734f.a(1, 5, 1)) {
                    return null;
                }
                InterfaceC1071d interfaceC1071dF = jVar.F();
                if (interfaceC1071dF == null) {
                    throw new IllegalStateException(("Inline class has no primary constructor: " + jVar).toString());
                }
                List<n0> listG = interfaceC1071dF.g();
                l.f(listG, "getValueParameters(...)");
                f name = ((n0) v.b0(listG)).getName();
                l.f(name, "getName(...)");
                H hN0 = jVar.n0(name);
                if (hN0 != null) {
                    return new C1089w(name, hN0);
                }
                throw new IllegalStateException(("Value class has no underlying property: " + jVar).toString());
            default:
                a0.c cVar = (a0.c) this.f75715b;
                W wE = cVar.w().r().e();
                return wE == null ? p151gj.g.d(cVar.w().r(), Fi.g.a.f4448a) : wE;
        }
    }
}
