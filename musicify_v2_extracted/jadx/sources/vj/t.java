package vj;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.C6311c;
import p426uj.C6322n;
import p426uj.C6332y;
import p426uj.H;
import p426uj.L;
import p426uj.Q;
import p426uj.U;
import p426uj.W;
import p426uj.X;
import p426uj.Y;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f77931a = new t();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ACCEPT_NULL;
        public static final a NOT_NULL;
        public static final a START;
        public static final a UNKNOWN;

        /* JADX INFO: renamed from: vj.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0858a extends a {
            public C0858a() {
                super("ACCEPT_NULL", 1);
            }

            @Override // vj.t.a
            public final a a(o0 nextType) {
                kotlin.jvm.internal.l.g(nextType, "nextType");
                return a.e(nextType);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            public b() {
                super("NOT_NULL", 3);
            }

            @Override // vj.t.a
            public final a a(o0 nextType) {
                kotlin.jvm.internal.l.g(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {
            public c() {
                super("START", 0);
            }

            @Override // vj.t.a
            public final a a(o0 nextType) {
                kotlin.jvm.internal.l.g(nextType, "nextType");
                return a.e(nextType);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends a {
            public d() {
                super("UNKNOWN", 2);
            }

            @Override // vj.t.a
            public final a a(o0 nextType) {
                kotlin.jvm.internal.l.g(nextType, "nextType");
                a aVarE = a.e(nextType);
                return aVarE == a.ACCEPT_NULL ? this : aVarE;
            }
        }

        static {
            c cVar = new c();
            START = cVar;
            C0858a c0858a = new C0858a();
            ACCEPT_NULL = c0858a;
            d dVar = new d();
            UNKNOWN = dVar;
            b bVar = new b();
            NOT_NULL = bVar;
            a[] aVarArr = {cVar, c0858a, dVar, bVar};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a e(o0 o0Var) {
            kotlin.jvm.internal.l.g(o0Var, "<this>");
            if (o0Var.I0()) {
                return ACCEPT_NULL;
            }
            if ((o0Var instanceof C6322n) && (((C6322n) o0Var).f77070b instanceof Q)) {
                return NOT_NULL;
            }
            if (o0Var instanceof Q) {
                return UNKNOWN;
            }
            return C6311c.a(vj.a.a(false, null, null, 24), L0.a.r(o0Var), X.b.C0841b.f77029a) ? NOT_NULL : UNKNOWN;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public abstract a a(o0 o0Var);
    }

    public static ArrayList a(AbstractCollection abstractCollection, p308oi.p pVar) {
        ArrayList<H> arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            H h3 = (H) it.next();
            if (!arrayList.isEmpty()) {
                for (H h10 : arrayList) {
                    if (h10 != h3) {
                        kotlin.jvm.internal.l.d(h10);
                        kotlin.jvm.internal.l.d(h3);
                        if (((Boolean) pVar.invoke(h10, h3)).booleanValue()) {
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
    public final H b(ArrayList arrayList) {
        H h3;
        H hF;
        Set setF0;
        arrayList.size();
        ArrayList<H> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            H h10 = (H) it.next();
            if (h10.n0() instanceof C6332y) {
                Collection<AbstractC6333z> collectionB = h10.n0().b();
                kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
                Collection<AbstractC6333z> collection = collectionB;
                ArrayList arrayList3 = new ArrayList(p042bi.p.A(collection, 10));
                for (AbstractC6333z abstractC6333z : collection) {
                    kotlin.jvm.internal.l.d(abstractC6333z);
                    H hX = L0.a.x(abstractC6333z);
                    if (h10.I0()) {
                        hX = hX.L0(true);
                    }
                    arrayList3.add(hX);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(h10);
            }
        }
        a aVarA = a.START;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            aVarA = aVarA.a((o0) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (H hL0 : arrayList2) {
            if (aVarA == a.NOT_NULL) {
                if (hL0 instanceof i) {
                    i iVar = (i) hL0;
                    kotlin.jvm.internal.l.g(iVar, "<this>");
                    hL0 = new i(iVar.f77907b, iVar.f77908c, iVar.f77909d, iVar.f77910e, iVar.f77911f, true);
                }
                kotlin.jvm.internal.l.g(hL0, "<this>");
                H hA = C6322n.a.a(hL0, false);
                hL0 = (hA == null && (hA = L.b(hL0)) == null) ? hL0.L0(false) : hA;
            }
            linkedHashSet.add(hL0);
        }
        ArrayList arrayList4 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((H) it3.next()).U());
        }
        Iterator it4 = arrayList4.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it4.next();
        while (true) {
            h3 = null;
            if (!it4.hasNext()) {
                break;
            }
            W other = (W) it4.next();
            next = (W) next;
            next.getClass();
            kotlin.jvm.internal.l.g(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection collectionValues = ((ConcurrentHashMap) W.f77019b.f499a).values();
                kotlin.jvm.internal.l.f(collectionValues, "<get-values>(...)");
                Iterator it5 = collectionValues.iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    U u9 = (U) next.f511a.get(iIntValue);
                    U u10 = (U) other.f511a.get(iIntValue);
                    B3.h.e(arrayList5, u9 == null ? u10 != null ? u10.c(u9) : null : u9.c(u10));
                }
                next = W.a.j(arrayList5);
            }
        }
        W w = (W) next;
        if (linkedHashSet.size() == 1) {
            hF = (H) p042bi.v.y0(linkedHashSet);
        } else {
            ArrayList arrayListA = a(linkedHashSet, new u(2, this, t.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0));
            arrayListA.isEmpty();
            p190ij.o oVar = p190ij.o.INTERSECTION_TYPE;
            if (!arrayListA.isEmpty()) {
                Iterator it6 = arrayListA.iterator();
                if (!it6.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                ?? next2 = it6.next();
                while (it6.hasNext()) {
                    H h11 = (H) it6.next();
                    next2 = (H) next2;
                    if (next2 != 0 && h11 != null) {
                        Y yN0 = next2.n0();
                        Y yN1 = h11.n0();
                        boolean z10 = yN0 instanceof p190ij.q;
                        if (z10 && (yN1 instanceof p190ij.q)) {
                            p190ij.q qVar = (p190ij.q) yN0;
                            p190ij.q qVar2 = (p190ij.q) yN1;
                            int i10 = p190ij.p.f59911a[oVar.ordinal()];
                            if (i10 == 1) {
                                setF0 = p042bi.v.f0(qVar.f59912a, qVar2.f59912a);
                            } else {
                                if (i10 != 2) {
                                    throw new p020ai.n();
                                }
                                setF0 = p042bi.v.S0(qVar.f59912a, qVar2.f59912a);
                            }
                            qVar.getClass();
                            p190ij.q qVar3 = new p190ij.q(setF0);
                            W.f77019b.getClass();
                            W attributes = W.f77020c;
                            kotlin.jvm.internal.l.g(attributes, "attributes");
                            next2 = C.d(x.f36258a, wj.l.a(wj.h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), attributes, qVar3, false);
                        } else if (z10) {
                            if (!((p190ij.q) yN0).f59912a.contains(h11)) {
                                h11 = null;
                            }
                            next2 = h11;
                        } else if (!(yN1 instanceof p190ij.q) || !((p190ij.q) yN1).f59912a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                h3 = (H) next2;
            }
            if (h3 != null) {
                hF = h3;
            } else {
                n.f77922b.getClass();
                ArrayList arrayListA2 = a(arrayListA, new v(2, n.a.f77924b, o.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0));
                arrayListA2.isEmpty();
                hF = arrayListA2.size() < 2 ? (H) p042bi.v.y0(arrayListA2) : new C6332y(linkedHashSet).f();
            }
        }
        return hF.N0(w);
    }
}
