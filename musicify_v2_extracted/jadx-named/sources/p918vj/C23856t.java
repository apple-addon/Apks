package p918vj;

import ai.C8537n;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p234L0.C3408a;
import p679hi.InterfaceC18961a;
import p699ij.C19236p;
import p699ij.C19237q;
import p699ij.EnumC19235o;
import p803oi.InterfaceC21237p;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23559U;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23551L;
import p903uj.C23556Q;
import p903uj.C23561W;
import p903uj.C23562X;
import p903uj.C23569c;
import p903uj.C23591n;
import p903uj.C23606y;
import p903uj.InterfaceC23563Y;
import p938wj.C24724l;
import p938wj.EnumC24720h;

/* JADX INFO: renamed from: vj.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23856t {

    /* JADX INFO: renamed from: a */
    public static final C23856t f79696a = new C23856t();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: vj.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ACCEPT_NULL;
        public static final a NOT_NULL;
        public static final a START;
        public static final a UNKNOWN;

        /* JADX INFO: renamed from: vj.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26276a extends a {
            public C26276a() {
                super("ACCEPT_NULL", 1);
            }

            @Override // p918vj.C23856t.a
            /* JADX INFO: renamed from: a */
            public final a mo30253a(AbstractC23594o0 nextType) {
                C19981l.m26525g(nextType, "nextType");
                return a.m30252e(nextType);
            }
        }

        /* JADX INFO: renamed from: vj.t$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            public b() {
                super("NOT_NULL", 3);
            }

            @Override // p918vj.C23856t.a
            /* JADX INFO: renamed from: a */
            public final a mo30253a(AbstractC23594o0 nextType) {
                C19981l.m26525g(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: renamed from: vj.t$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {
            public c() {
                super("START", 0);
            }

            @Override // p918vj.C23856t.a
            /* JADX INFO: renamed from: a */
            public final a mo30253a(AbstractC23594o0 nextType) {
                C19981l.m26525g(nextType, "nextType");
                return a.m30252e(nextType);
            }
        }

        /* JADX INFO: renamed from: vj.t$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends a {
            public d() {
                super("UNKNOWN", 2);
            }

            @Override // p918vj.C23856t.a
            /* JADX INFO: renamed from: a */
            public final a mo30253a(AbstractC23594o0 nextType) {
                C19981l.m26525g(nextType, "nextType");
                a aVarM30252e = a.m30252e(nextType);
                return aVarM30252e == a.ACCEPT_NULL ? this : aVarM30252e;
            }
        }

        static {
            c cVar = new c();
            START = cVar;
            C26276a c26276a = new C26276a();
            ACCEPT_NULL = c26276a;
            d dVar = new d();
            UNKNOWN = dVar;
            b bVar = new b();
            NOT_NULL = bVar;
            a[] aVarArr = {cVar, c26276a, dVar, bVar};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        /* JADX INFO: renamed from: e */
        public static a m30252e(AbstractC23594o0 abstractC23594o0) {
            C19981l.m26525g(abstractC23594o0, "<this>");
            if (abstractC23594o0.mo9719I0()) {
                return ACCEPT_NULL;
            }
            if ((abstractC23594o0 instanceof C23591n) && (((C23591n) abstractC23594o0).f78826b instanceof C23556Q)) {
                return NOT_NULL;
            }
            if (abstractC23594o0 instanceof C23556Q) {
                return UNKNOWN;
            }
            return C23569c.m29908a(C23837a.m30184a(false, null, null, 24), C3408a.m5313r(abstractC23594o0), C23562X.b.C26273b.f78785a) ? NOT_NULL : UNKNOWN;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public abstract a mo30253a(AbstractC23594o0 abstractC23594o0);
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m30250a(AbstractCollection abstractCollection, InterfaceC21237p interfaceC21237p) {
        ArrayList<AbstractC23547H> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        C19981l.m26524f(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC23547H abstractC23547H = (AbstractC23547H) it.next();
            if (!arrayList.isEmpty()) {
                for (AbstractC23547H abstractC23547H2 : arrayList) {
                    if (abstractC23547H2 != abstractC23547H) {
                        C19981l.m26522d(abstractC23547H2);
                        C19981l.m26522d(abstractC23547H);
                        if (((Boolean) interfaceC21237p.invoke(abstractC23547H2, abstractC23547H)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [uj.W] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [Aj.a, Aj.e, java.lang.Object, uj.W] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v20, types: [uj.H] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, uj.H, uj.z] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r7v2 */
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
    /* JADX INFO: renamed from: b */
    public final AbstractC23547H m30251b(ArrayList arrayList) {
        AbstractC23547H abstractC23547H;
        AbstractC23547H abstractC23547HM29962f;
        Set setM14450f0;
        arrayList.size();
        ArrayList<AbstractC23547H> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC23547H abstractC23547H2 = (AbstractC23547H) it.next();
            if (abstractC23547H2.mo25157n0() instanceof C23606y) {
                Collection<AbstractC23607z> collectionMo3337b = abstractC23547H2.mo25157n0().mo3337b();
                C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
                Collection<AbstractC23607z> collection = collectionMo3337b;
                ArrayList arrayList3 = new ArrayList(C10077p.m14397A(collection, 10));
                for (AbstractC23607z abstractC23607z : collection) {
                    C19981l.m26522d(abstractC23607z);
                    AbstractC23547H abstractC23547HM5319x = C3408a.m5319x(abstractC23607z);
                    if (abstractC23547H2.mo9719I0()) {
                        abstractC23547HM5319x = abstractC23547HM5319x.mo8493L0(true);
                    }
                    arrayList3.add(abstractC23547HM5319x);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(abstractC23547H2);
            }
        }
        a aVarMo30253a = a.START;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            aVarMo30253a = aVarMo30253a.mo30253a((AbstractC23594o0) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (AbstractC23547H abstractC23547HMo8493L0 : arrayList2) {
            if (aVarMo30253a == a.NOT_NULL) {
                if (abstractC23547HMo8493L0 instanceof C23845i) {
                    C23845i c23845i = (C23845i) abstractC23547HMo8493L0;
                    C19981l.m26525g(c23845i, "<this>");
                    abstractC23547HMo8493L0 = new C23845i(c23845i.f79672b, c23845i.f79673c, c23845i.f79674d, c23845i.f79675e, c23845i.f79676f, true);
                }
                C19981l.m26525g(abstractC23547HMo8493L0, "<this>");
                AbstractC23547H abstractC23547HM29957a = C23591n.a.m29957a(abstractC23547HMo8493L0, false);
                abstractC23547HMo8493L0 = (abstractC23547HM29957a == null && (abstractC23547HM29957a = C23551L.m29879b(abstractC23547HMo8493L0)) == null) ? abstractC23547HMo8493L0.mo8493L0(false) : abstractC23547HM29957a;
            }
            linkedHashSet.add(abstractC23547HMo8493L0);
        }
        ArrayList arrayList4 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((AbstractC23547H) it3.next()).mo25156U());
        }
        Iterator it4 = arrayList4.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it4.next();
        while (true) {
            abstractC23547H = null;
            if (!it4.hasNext()) {
                break;
            }
            C23561W other = (C23561W) it4.next();
            next = (C23561W) next;
            next.getClass();
            C19981l.m26525g(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection collectionValues = ((ConcurrentHashMap) C23561W.f78775b.f471a).values();
                C19981l.m26524f(collectionValues, "<get-values>(...)");
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    AbstractC23559U abstractC23559U = (AbstractC23559U) next.f483a.get(iIntValue);
                    AbstractC23559U abstractC23559U2 = (AbstractC23559U) other.f483a.get(iIntValue);
                    C0236h.m484e(arrayList5, abstractC23559U == null ? abstractC23559U2 != null ? abstractC23559U2.mo29895c(abstractC23559U) : null : abstractC23559U.mo29895c(abstractC23559U2));
                }
                next = C23561W.a.m29897j(arrayList5);
            }
        }
        C23561W c23561w = (C23561W) next;
        if (linkedHashSet.size() == 1) {
            abstractC23547HM29962f = (AbstractC23547H) C10083v.m14469y0(linkedHashSet);
        } else {
            ArrayList arrayListM30250a = m30250a(linkedHashSet, new C23857u(2, this, C23856t.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0));
            arrayListM30250a.isEmpty();
            EnumC19235o enumC19235o = EnumC19235o.INTERSECTION_TYPE;
            if (!arrayListM30250a.isEmpty()) {
                Iterator it6 = arrayListM30250a.iterator();
                if (!it6.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                ?? next2 = it6.next();
                while (it6.hasNext()) {
                    AbstractC23547H abstractC23547H3 = (AbstractC23547H) it6.next();
                    next2 = (AbstractC23547H) next2;
                    if (next2 != 0 && abstractC23547H3 != null) {
                        InterfaceC23563Y interfaceC23563YMo25157n0 = next2.mo25157n0();
                        InterfaceC23563Y interfaceC23563YMo25157n1 = abstractC23547H3.mo25157n0();
                        boolean z10 = interfaceC23563YMo25157n0 instanceof C19237q;
                        if (z10 && (interfaceC23563YMo25157n1 instanceof C19237q)) {
                            C19237q c19237q = (C19237q) interfaceC23563YMo25157n0;
                            C19237q c19237q2 = (C19237q) interfaceC23563YMo25157n1;
                            int i10 = C19236p.f61479a[enumC19235o.ordinal()];
                            if (i10 == 1) {
                                setM14450f0 = C10083v.m14450f0(c19237q.f61480a, c19237q2.f61480a);
                            } else {
                                if (i10 != 2) {
                                    throw new C8537n();
                                }
                                setM14450f0 = C10083v.m14435S0(c19237q.f61480a, c19237q2.f61480a);
                            }
                            c19237q.getClass();
                            C19237q c19237q3 = new C19237q(setM14450f0);
                            C23561W.f78775b.getClass();
                            C23561W attributes = C23561W.f78776c;
                            C19981l.m26525g(attributes, "attributes");
                            next2 = C23542C.m29871d(C10085x.f36819a, C24724l.m30714a(EnumC24720h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), attributes, c19237q3, false);
                        } else if (z10) {
                            if (!((C19237q) interfaceC23563YMo25157n0).f61480a.contains(abstractC23547H3)) {
                                abstractC23547H3 = null;
                            }
                            next2 = abstractC23547H3;
                        } else if (!(interfaceC23563YMo25157n1 instanceof C19237q) || !((C19237q) interfaceC23563YMo25157n1).f61480a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                abstractC23547H = (AbstractC23547H) next2;
            }
            if (abstractC23547H != null) {
                abstractC23547HM29962f = abstractC23547H;
            } else {
                InterfaceC23850n.f79687b.getClass();
                ArrayList arrayListM30250a2 = m30250a(arrayListM30250a, new C23858v(2, InterfaceC23850n.a.f79689b, C23851o.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0));
                arrayListM30250a2.isEmpty();
                abstractC23547HM29962f = arrayListM30250a2.size() < 2 ? (AbstractC23547H) C10083v.m14469y0(arrayListM30250a2) : new C23606y(linkedHashSet).m29962f();
            }
        }
        return abstractC23547HM29962f.mo8495N0(c23561w);
    }
}
