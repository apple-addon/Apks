package p456Vi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p195J3.C2491c;
import p291Ni.C4016c;
import p291Ni.C4037x;
import p315P0.C4569o;
import p375Ri.C5457V;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p918vj.InterfaceC23838b;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25201l;

/* JADX INFO: renamed from: Vi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7252d<TAnnotation> {

    /* JADX INFO: renamed from: Vi.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25195f f24621a;

        /* JADX INFO: renamed from: b */
        public final C4037x f24622b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC25201l f24623c;

        public a(InterfaceC25195f interfaceC25195f, C4037x c4037x, InterfaceC25201l interfaceC25201l) {
            this.f24621a = interfaceC25195f;
            this.f24622b = c4037x;
            this.f24623c = interfaceC25201l;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m9713a(Object obj, ArrayList arrayList, C7250c c7250c) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) c7250c.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m9713a(it.next(), arrayList, c7250c);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static EnumC7260k m9714c(InterfaceC25195f interfaceC25195f) {
        AbstractC23547H abstractC23547HM30217h;
        AbstractC23547H abstractC23547HM30217h2;
        C19981l.m26525g(interfaceC25195f, "<this>");
        AbstractC23601t abstractC23601tM30216g = InterfaceC23838b.a.m30216g(interfaceC25195f);
        if (abstractC23601tM30216g == null || (abstractC23547HM30217h = InterfaceC23838b.a.m30197M(abstractC23601tM30216g)) == null) {
            abstractC23547HM30217h = InterfaceC23838b.a.m30217h(interfaceC25195f);
            C19981l.m26522d(abstractC23547HM30217h);
        }
        if (InterfaceC23838b.a.m30189E(abstractC23547HM30217h)) {
            return EnumC7260k.NULLABLE;
        }
        AbstractC23601t abstractC23601tM30216g2 = InterfaceC23838b.a.m30216g(interfaceC25195f);
        if (abstractC23601tM30216g2 == null || (abstractC23547HM30217h2 = InterfaceC23838b.a.m30207W(abstractC23601tM30216g2)) == null) {
            abstractC23547HM30217h2 = InterfaceC23838b.a.m30217h(interfaceC25195f);
            C19981l.m26522d(abstractC23547HM30217h2);
        }
        if (InterfaceC23838b.a.m30189E(abstractC23547HM30217h2)) {
            return null;
        }
        return EnumC7260k.NOT_NULL;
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
    /* JADX INFO: renamed from: b */
    public final C7261l m9715b(InterfaceC25201l interfaceC25201l) {
        ?? arrayList;
        EnumC7260k enumC7260k;
        AbstractC23607z abstractC23607zM6869j;
        C19981l.m26525g(interfaceC25201l, "<this>");
        if (!(interfaceC25201l instanceof C5457V)) {
            return null;
        }
        if (!(interfaceC25201l instanceof InterfaceC1143g0)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC25201l);
            sb2.append(", ");
            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25201l.getClass(), sb2).toString());
        }
        List<AbstractC23607z> upperBounds = ((InterfaceC1143g0) interfaceC25201l).getUpperBounds();
        C19981l.m26524f(upperBounds, "getUpperBounds(...)");
        List<AbstractC23607z> list = upperBounds;
        boolean z10 = list instanceof Collection;
        if (z10 && list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!InterfaceC23838b.a.m30185A((InterfaceC25195f) it.next())) {
                if (z10 && list.isEmpty()) {
                    if (!z10) {
                    }
                    for (InterfaceC25195f interfaceC25195f : list) {
                        C19981l.m26525g(interfaceC25195f, "<this>");
                        if (C4569o.m6869j((AbstractC23607z) interfaceC25195f) != null) {
                            arrayList = new ArrayList();
                            for (InterfaceC25195f interfaceC25195f2 : list) {
                                C19981l.m26525g(interfaceC25195f2, "<this>");
                                abstractC23607zM6869j = C4569o.m6869j((AbstractC23607z) interfaceC25195f2);
                                if (abstractC23607zM6869j != null) {
                                    arrayList.add(abstractC23607zM6869j);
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
                            C19981l.m26525g(interfaceC25195f, "<this>");
                            if (C4569o.m6869j((AbstractC23607z) interfaceC25195f) != null) {
                                arrayList = new ArrayList();
                                while (r0.hasNext()) {
                                    C19981l.m26525g(interfaceC25195f2, "<this>");
                                    abstractC23607zM6869j = C4569o.m6869j((AbstractC23607z) interfaceC25195f2);
                                    if (abstractC23607zM6869j != null) {
                                        arrayList.add(abstractC23607zM6869j);
                                    }
                                }
                            }
                        }
                        return null;
                    }
                    if (m9714c((InterfaceC25195f) it2.next()) != null) {
                        arrayList = upperBounds;
                    }
                }
                Iterable iterable = (Iterable) arrayList;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it3 = iterable.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            enumC7260k = EnumC7260k.NULLABLE;
                            break;
                        }
                        if (!InterfaceC23838b.a.m30191G((InterfaceC25195f) it3.next())) {
                            enumC7260k = EnumC7260k.NOT_NULL;
                            break;
                        }
                    }
                } else {
                    enumC7260k = EnumC7260k.NULLABLE;
                    break;
                }
                return new C7261l(enumC7260k, arrayList != upperBounds);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public final ArrayList m9716d(InterfaceC25195f interfaceC25195f) {
        C7247a0 c7247a0 = (C7247a0) this;
        C4037x c4037x = (C4037x) c7247a0.f24612c.f16108c.getValue();
        C4016c c4016cM9710e = c7247a0.m9710e();
        C19981l.m26525g(interfaceC25195f, "<this>");
        a aVar = new a(interfaceC25195f, c4016cM9710e.m6094b(c4037x, ((AbstractC23607z) interfaceC25195f).getAnnotations()), null);
        C7250c c7250c = new C7250c(this, 0);
        ArrayList arrayList = new ArrayList(1);
        m9713a(aVar, arrayList, c7250c);
        return arrayList;
    }
}
