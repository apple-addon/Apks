package p918vj;

import ai.C8537n;
import bi.C10077p;
import de.AbstractC18125f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.InterfaceC1143g0;
import p315P0.C4569o;
import p680hj.C18966c;
import p699ij.C19239s;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23606y;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p960xj.EnumC25191b;
import p960xj.InterfaceC25195f;

/* JADX INFO: renamed from: vj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23841e extends AbstractC18125f {

    /* JADX INFO: renamed from: vj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC23841e {

        /* JADX INFO: renamed from: b */
        public static final a f79669b = new a();
    }

    public AbstractC23841e() {
        super(29);
    }

    /* JADX INFO: renamed from: i1 */
    public static AbstractC23547H m30236i1(AbstractC23547H abstractC23547H) {
        AbstractC23607z type;
        InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23547H.mo25157n0();
        C23606y c23606y = null;
        if (interfaceC23563YMo25157n0 instanceof C18966c) {
            C18966c c18966c = (C18966c) interfaceC23563YMo25157n0;
            InterfaceC23572d0 interfaceC23572d0 = c18966c.f60819a;
            if (interfaceC23572d0.mo29883c() != EnumC23596p0.IN_VARIANCE) {
                interfaceC23572d0 = null;
            }
            AbstractC23594o0 abstractC23594o0Mo29958K0 = (interfaceC23572d0 == null || (type = interfaceC23572d0.getType()) == null) ? null : type.mo29958K0();
            if (c18966c.f60820b == null) {
                Collection<AbstractC23607z> collectionMo3337b = c18966c.mo3337b();
                ArrayList arrayList = new ArrayList(C10077p.m14397A(collectionMo3337b, 10));
                Iterator<T> it = collectionMo3337b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC23607z) it.next()).mo29958K0());
                }
                InterfaceC23572d0 projection = c18966c.f60819a;
                C19981l.m26525g(projection, "projection");
                c18966c.f60820b = new C23849m(projection, new C23847k(arrayList, 0), (InterfaceC1143g0) null, 8);
            }
            EnumC25191b enumC25191b = EnumC25191b.FOR_SUBTYPING;
            C23849m c23849m = c18966c.f60820b;
            C19981l.m26522d(c23849m);
            return new C23845i(enumC25191b, c23849m, abstractC23594o0Mo29958K0, abstractC23547H.mo25156U(), abstractC23547H.mo9719I0(), 32);
        }
        if (interfaceC23563YMo25157n0 instanceof C19239s) {
            ((C19239s) interfaceC23563YMo25157n0).getClass();
            C10077p.m14397A(null, 10);
            throw null;
        }
        if (!(interfaceC23563YMo25157n0 instanceof C23606y) || !abstractC23547H.mo9719I0()) {
            return abstractC23547H;
        }
        C23606y c23606y2 = (C23606y) interfaceC23563YMo25157n0;
        LinkedHashSet<AbstractC23607z> linkedHashSet = c23606y2.f78842b;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(linkedHashSet, 10));
        Iterator<T> it2 = linkedHashSet.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            arrayList2.add(C0748c.m1379t((AbstractC23607z) it2.next()));
            z10 = true;
        }
        if (z10) {
            AbstractC23607z abstractC23607z = c23606y2.f78841a;
            AbstractC23594o0 abstractC23594o0M1379t = abstractC23607z != null ? C0748c.m1379t(abstractC23607z) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            C23606y c23606y3 = new C23606y(linkedHashSet2);
            c23606y3.f78841a = abstractC23594o0M1379t;
            c23606y = c23606y3;
        }
        if (c23606y != null) {
            c23606y2 = c23606y;
        }
        return c23606y2.m29962f();
    }

    /* JADX INFO: renamed from: h1 */
    public final AbstractC23594o0 m30237h1(InterfaceC25195f type) {
        AbstractC23594o0 abstractC23594o0M29868a;
        C19981l.m26525g(type, "type");
        if (!(type instanceof AbstractC23607z)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AbstractC23594o0 abstractC23594o0Mo29958K0 = ((AbstractC23607z) type).mo29958K0();
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23547H) {
            abstractC23594o0M29868a = m30236i1((AbstractC23547H) abstractC23594o0Mo29958K0);
        } else {
            if (!(abstractC23594o0Mo29958K0 instanceof AbstractC23601t)) {
                throw new C8537n();
            }
            AbstractC23601t abstractC23601t = (AbstractC23601t) abstractC23594o0Mo29958K0;
            AbstractC23547H abstractC23547H = abstractC23601t.f78833b;
            AbstractC23547H abstractC23547HM30236i1 = m30236i1(abstractC23547H);
            AbstractC23547H abstractC23547H2 = abstractC23601t.f78834c;
            AbstractC23547H abstractC23547HM30236i2 = m30236i1(abstractC23547H2);
            abstractC23594o0M29868a = (abstractC23547HM30236i1 == abstractC23547H && abstractC23547HM30236i2 == abstractC23547H2) ? abstractC23594o0Mo29958K0 : C23542C.m29868a(abstractC23547HM30236i1, abstractC23547HM30236i2);
        }
        C23842f c23842f = new C23842f(1, this, AbstractC23841e.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
        AbstractC23607z abstractC23607zM6869j = C4569o.m6869j(abstractC23594o0Mo29958K0);
        return C4569o.m6875p(abstractC23594o0M29868a, abstractC23607zM6869j != null ? (AbstractC23607z) c23842f.invoke(abstractC23607zM6869j) : null);
    }
}
