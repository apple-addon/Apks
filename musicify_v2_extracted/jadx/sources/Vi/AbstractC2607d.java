package Vi;

import Ei.g0;
import J3.C1330c;
import Ni.C1677c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Vi.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2607d<TAnnotation> {

    /* JADX INFO: renamed from: Vi.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p484xj.f f24302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ni.x f24303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p484xj.l f24304c;

        public a(p484xj.f fVar, Ni.x xVar, p484xj.l lVar) {
            this.f24302a = fVar;
            this.f24303b = xVar;
            this.f24304c = lVar;
        }
    }

    public static void a(Object obj, ArrayList arrayList, C2606c c2606c) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) c2606c.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next(), arrayList, c2606c);
            }
        }
    }

    public static EnumC2614k c(p484xj.f fVar) {
        p426uj.H h3;
        p426uj.H h10;
        kotlin.jvm.internal.l.g(fVar, "<this>");
        AbstractC6327t abstractC6327tG = vj.b.a.g(fVar);
        if (abstractC6327tG == null || (h3 = vj.b.a.M(abstractC6327tG)) == null) {
            h3 = vj.b.a.h(fVar);
            kotlin.jvm.internal.l.d(h3);
        }
        if (vj.b.a.E(h3)) {
            return EnumC2614k.NULLABLE;
        }
        AbstractC6327t abstractC6327tG2 = vj.b.a.g(fVar);
        if (abstractC6327tG2 == null || (h10 = vj.b.a.W(abstractC6327tG2)) == null) {
            h10 = vj.b.a.h(fVar);
            kotlin.jvm.internal.l.d(h10);
        }
        if (vj.b.a.E(h10)) {
            return null;
        }
        return EnumC2614k.NOT_NULL;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:68:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[LOOP:1: B:32:0x0077->B:69:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final C2615l b(p484xj.l lVar) {
        ?? arrayList;
        EnumC2614k enumC2614k;
        AbstractC6333z abstractC6333zJ;
        kotlin.jvm.internal.l.g(lVar, "<this>");
        if (!(lVar instanceof Ri.V)) {
            return null;
        }
        if (!(lVar instanceof g0)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(lVar);
            sb2.append(", ");
            throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, lVar.getClass(), sb2).toString());
        }
        List<AbstractC6333z> upperBounds = ((g0) lVar).getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
        List<AbstractC6333z> list = upperBounds;
        boolean z10 = list instanceof Collection;
        if (z10 && list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!vj.b.a.A((p484xj.f) it.next())) {
                if (z10 && list.isEmpty()) {
                    if (!z10) {
                    }
                    for (p484xj.f fVar : list) {
                        kotlin.jvm.internal.l.g(fVar, "<this>");
                        if (P0.o.j((AbstractC6333z) fVar) != null) {
                            arrayList = new ArrayList();
                            for (p484xj.f fVar2 : list) {
                                kotlin.jvm.internal.l.g(fVar2, "<this>");
                                abstractC6333zJ = P0.o.j((AbstractC6333z) fVar2);
                                if (abstractC6333zJ != null) {
                                    arrayList.add(abstractC6333zJ);
                                }
                            }
                        }
                    }
                    return null;
                }
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        if (!z10 && list.isEmpty()) {
                            return null;
                        }
                        while (r1.hasNext()) {
                            kotlin.jvm.internal.l.g(fVar, "<this>");
                            if (P0.o.j((AbstractC6333z) fVar) != null) {
                                arrayList = new ArrayList();
                                while (r0.hasNext()) {
                                    kotlin.jvm.internal.l.g(fVar2, "<this>");
                                    abstractC6333zJ = P0.o.j((AbstractC6333z) fVar2);
                                    if (abstractC6333zJ != null) {
                                        arrayList.add(abstractC6333zJ);
                                    }
                                }
                            }
                        }
                        return null;
                    }
                    if (c((p484xj.f) it2.next()) != null) {
                        arrayList = upperBounds;
                    }
                }
                Iterable iterable = (Iterable) arrayList;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it3 = iterable.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            enumC2614k = EnumC2614k.NULLABLE;
                            break;
                        }
                        if (!vj.b.a.G((p484xj.f) it3.next())) {
                            enumC2614k = EnumC2614k.NOT_NULL;
                            break;
                        }
                    }
                } else {
                    enumC2614k = EnumC2614k.NULLABLE;
                    break;
                }
                return new C2615l(enumC2614k, arrayList != upperBounds);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    public final ArrayList d(p484xj.f fVar) {
        a0 a0Var = (a0) this;
        Ni.x xVar = (Ni.x) a0Var.f24293c.f15909c.getValue();
        C1677c c1677cE = a0Var.e();
        kotlin.jvm.internal.l.g(fVar, "<this>");
        a aVar = new a(fVar, c1677cE.b(xVar, ((AbstractC6333z) fVar).getAnnotations()), null);
        C2606c c2606c = new C2606c(this, 0);
        ArrayList arrayList = new ArrayList(1);
        a(aVar, arrayList, c2606c);
        return arrayList;
    }
}
