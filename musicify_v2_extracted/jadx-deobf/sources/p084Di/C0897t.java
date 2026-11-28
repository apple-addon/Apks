package p084Di;

import ai.C8537n;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10087z;
import com.apple.android.music.library3.librarypin.C13018p;
import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p041Bj.C0433a;
import p067D1.C0767v;
import p085Dj.C0904a;
import p085Dj.C0908e;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p129G.C1477b;
import p148Gi.C1707d;
import p148Gi.InterfaceC1704a;
import p148Gi.InterfaceC1706c;
import p155H4.C1893a;
import p168Hi.C1990N;
import p168Hi.C2025q;
import p195J3.C2533x;
import p271Mi.EnumC3767c;
import p375Ri.C5471n;
import p375Ri.C5479v;
import p476Wi.C7511y;
import p515Yi.C8003h;
import p659gj.C18789h;
import p659gj.C18793l;
import p679hi.InterfaceC18961a;
import p738kj.C19955d;
import p782nj.InterfaceC20897l;
import p838qj.C22835F;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23544E;
import p903uj.C23586k0;
import sj.C23219j;
import sj.C23231v;
import tj.C23360c;
import tj.InterfaceC23358a;
import tj.InterfaceC23364g;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Di.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0897t implements InterfaceC1704a, InterfaceC1706c {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f2956h;

    /* JADX INFO: renamed from: a */
    public final C1990N f2957a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23366i f2958b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23547H f2959c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23366i f2960d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23358a<C18164c, InterfaceC1138e> f2961e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC23366i f2962f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC23364g<Pair<String, String>, InterfaceC1441g> f2963g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Di.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DEPRECATED_LIST_METHODS;
        public static final a DROP;
        public static final a HIDDEN;
        public static final a NOT_CONSIDERED;
        public static final a VISIBLE;

        static {
            a aVar = new a("HIDDEN", 0);
            HIDDEN = aVar;
            a aVar2 = new a("VISIBLE", 1);
            VISIBLE = aVar2;
            a aVar3 = new a("DEPRECATED_LIST_METHODS", 2);
            DEPRECATED_LIST_METHODS = aVar3;
            a aVar4 = new a("NOT_CONSIDERED", 3);
            NOT_CONSIDERED = aVar4;
            a aVar5 = new a("DROP", 4);
            DROP = aVar5;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: Di.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2964a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f2964a = iArr;
        }
    }

    static {
        C19993x c19993x = new C19993x(C0897t.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0);
        C19966H c19966h = C19965G.f64588a;
        f2956h = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(C0897t.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, c19966h), C1893a.m3195c(C0897t.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0, c19966h)};
    }

    public C0897t(C1990N c1990n, C23360c c23360c, C0887j c0887j) {
        this.f2957a = c1990n;
        this.f2958b = new C23360c.h(c23360c, c0887j);
        C2025q c2025q = new C2025q(new C0898u(c1990n, new C18164c("java.io")), C18167f.m24182o("Serializable"), EnumC1106B.ABSTRACT, EnumC1140f.INTERFACE, C0354c.m568l(new C23544E(c23360c, new C0892o(this, 0))), c23360c);
        c2025q.m3354U(InterfaceC20897l.b.f67795b, C10087z.f36821a, null);
        AbstractC23547H abstractC23547HMo1865m = c2025q.mo1865m();
        C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
        this.f2959c = abstractC23547HMo1865m;
        this.f2960d = new C23360c.h(c23360c, new C0889l(this, c23360c));
        this.f2961e = c23360c.m29657d();
        this.f2962f = new C23360c.h(c23360c, new C0890m(this, 0));
        this.f2963g = c23360c.m29658e(new C0891n(this));
    }

    @Override // p148Gi.InterfaceC1706c
    /* JADX INFO: renamed from: a */
    public final boolean mo1547a(InterfaceC1138e classDescriptor, C23231v c23231v) {
        C19981l.m26525g(classDescriptor, "classDescriptor");
        C5471n c5471nM1552f = m1552f(classDescriptor);
        if (c5471nM1552f == null || !c23231v.getAnnotations().mo2478c0(C1707d.f5556a)) {
            return true;
        }
        m1553g().getClass();
        String strM9961a = C7511y.m9961a(c23231v, 3);
        C5479v c5479vM8092U = c5471nM1552f.m8092U();
        C18167f name = c23231v.getName();
        C19981l.m26524f(name, "getName(...)");
        Collection<InterfaceC1131a0> collectionMo3367f = c5479vM8092U.mo3367f(name, EnumC3767c.FROM_BUILTINS);
        if ((collectionMo3367f instanceof Collection) && collectionMo3367f.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionMo3367f.iterator();
        while (it.hasNext()) {
            if (C19981l.m26521c(C7511y.m9961a((InterfaceC1131a0) it.next(), 3), strM9961a)) {
                return true;
            }
        }
        return false;
    }

    @Override // p148Gi.InterfaceC1704a
    /* JADX INFO: renamed from: b */
    public final Collection<AbstractC23607z> mo1548b(InterfaceC1138e classDescriptor) {
        boolean zIsAssignableFrom = true;
        C19981l.m26525g(classDescriptor, "classDescriptor");
        C18165d c18165dM26454h = C19955d.m26454h(classDescriptor);
        LinkedHashSet linkedHashSet = C0902y.f2969a;
        C18165d c18165d = C0428s.a.f1518g;
        boolean z10 = c18165dM26454h.equals(c18165d) || C0428s.a.f1515d0.get(c18165dM26454h) != null;
        AbstractC23547H abstractC23547H = this.f2959c;
        if (z10) {
            return C10076o.m14390t((AbstractC23547H) C0767v.m1395f(this.f2960d, f2956h[1]), abstractC23547H);
        }
        if (!c18165dM26454h.equals(c18165d) && C0428s.a.f1515d0.get(c18165dM26454h) == null) {
            String str = C0880c.f2903a;
            C18163b c18163bM1541f = C0880c.m1541f(c18165dM26454h);
            if (c18163bM1541f == null) {
                zIsAssignableFrom = false;
            } else {
                try {
                    zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(c18163bM1541f.m24160a().f58406a.f58409a));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
            }
        }
        return zIsAssignableFrom ? C0354c.m568l(abstractC23547H) : C10085x.f36819a;
    }

    @Override // p148Gi.InterfaceC1704a
    /* JADX INFO: renamed from: c */
    public final Collection mo1549c(InterfaceC1138e classDescriptor) {
        Set<C18167f> setMo3364a;
        C19981l.m26525g(classDescriptor, "classDescriptor");
        m1553g().getClass();
        Set<C18167f> set = C10087z.f36821a;
        C5471n c5471nM1552f = m1552f(classDescriptor);
        if (c5471nM1552f != null && (setMo3364a = c5471nM1552f.m8092U().mo3364a()) != null) {
            set = setMo3364a;
        }
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:82:0x0233  */
    /* JADX WARN: Code duplicated, block: B:83:0x0235  */
    /* JADX WARN: Code duplicated, block: B:85:0x0251  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x01c3, please report this as an issue */
    @Override // p148Gi.InterfaceC1704a
    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC1131a0> mo1550d(C18167f name, InterfaceC1138e classDescriptor) throws Throwable {
        List listM2539m;
        Object objM4042b;
        InterfaceC1131a0 interfaceC1131a0;
        InterfaceC1150k interfaceC1150kMo1223d;
        boolean zBooleanValue;
        boolean z10;
        InterfaceC1131a0 interfaceC1131a1;
        InterfaceC1441g interfaceC1441g;
        int i10 = 0;
        C19981l.m26525g(name, "name");
        C19981l.m26525g(classDescriptor, "classDescriptor");
        boolean zEquals = name.equals(C0878a.f2901e);
        List<InterfaceC1131a0> list = C10085x.f36819a;
        InterfaceC23823l<Object>[] interfaceC23823lArr = f2956h;
        if (zEquals && (classDescriptor instanceof C23219j)) {
            C18167f c18167f = AbstractC0422m.f1448e;
            if (AbstractC0422m.m766b(classDescriptor, C0428s.a.f1518g) || AbstractC0422m.m767s(classDescriptor) != null) {
                C23219j c23219j = (C23219j) classDescriptor;
                List<C8003h> list2 = c23219j.f77467e.f27410Q;
                C19981l.m26524f(list2, "getFunctionList(...)");
                List<C8003h> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        if (C22835F.m29144b(c23219j.f77474x.f76177b, ((C8003h) it.next()).f27545f).equals(C0878a.f2901e)) {
                            return list;
                        }
                    }
                }
                InterfaceC1168v.a<? extends InterfaceC1168v> aVarMo1969F0 = ((InterfaceC1131a0) C10083v.m14469y0(((AbstractC23547H) C0767v.m1395f(this.f2960d, interfaceC23823lArr[1])).mo8499l().mo3367f(name, EnumC3767c.FROM_BUILTINS))).mo1969F0();
                aVarMo1969F0.mo1981k(c23219j);
                aVarMo1969F0.mo1986p(C1162q.f3464e);
                aVarMo1969F0.mo1984n(c23219j.mo1865m());
                aVarMo1969F0.mo1977g(c23219j.mo1867H0());
                InterfaceC1168v interfaceC1168vBuild = aVarMo1969F0.build();
                C19981l.m26522d(interfaceC1168vBuild);
                return C0354c.m568l((InterfaceC1131a0) interfaceC1168vBuild);
            }
        }
        m1553g().getClass();
        C5471n c5471nM1552f = m1552f(classDescriptor);
        if (c5471nM1552f == null) {
            interfaceC1131a0 = null;
        } else {
            C18164c c18164cM26453g = C19955d.m26453g(c5471nM1552f);
            C0879b builtIns = C0879b.f2902f;
            C19981l.m26525g(builtIns, "builtIns");
            InterfaceC1138e interfaceC1138eM1543b = C0881d.m1543b(c18164cM26453g, builtIns);
            if (interfaceC1138eM1543b == null) {
                listM2539m = C10087z.f36821a;
            } else {
                String str = C0880c.f2903a;
                C18164c c18164c = C0880c.f2913k.get(C19955d.m26454h(interfaceC1138eM1543b));
                listM2539m = c18164c == null ? C1477b.m2539m(interfaceC1138eM1543b) : C10076o.m14390t(interfaceC1138eM1543b, builtIns.m778j(c18164c));
            }
            Iterable iterable = listM2539m;
            if (iterable instanceof List) {
                List list4 = (List) iterable;
                if (list4.isEmpty()) {
                    objM4042b = null;
                } else {
                    objM4042b = C2533x.m4042b(1, list4);
                }
            } else {
                Iterator it2 = iterable.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    while (it2.hasNext()) {
                        next = it2.next();
                    }
                    objM4042b = next;
                } else {
                    objM4042b = null;
                }
            }
            InterfaceC1138e interfaceC1138e = (InterfaceC1138e) objM4042b;
            if (interfaceC1138e == null) {
                interfaceC1131a0 = null;
            } else {
                int i11 = C0908e.f2987c;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    arrayList.add(C19955d.m26453g((InterfaceC1138e) it3.next()));
                }
                C0908e c0908e = new C0908e();
                c0908e.addAll(arrayList);
                String str2 = C0880c.f2903a;
                boolean zContainsKey = C0880c.f2912j.containsKey(C18789h.m24931g(classDescriptor));
                C18164c c18164cM26453g2 = C19955d.m26453g(c5471nM1552f);
                C0893p c0893p = new C0893p(c5471nM1552f, interfaceC1138e);
                C23360c.b bVar = (C23360c.b) this.f2961e;
                bVar.getClass();
                V vInvoke = bVar.invoke(new C23360c.e(c18164cM26453g2, c0893p));
                if (vInvoke == 0) {
                    C23360c.b.m29661a(3);
                    throw null;
                }
                InterfaceC20897l interfaceC20897lMo1870W = ((InterfaceC1138e) vInvoke).mo1870W();
                C19981l.m26524f(interfaceC20897lMo1870W, "getUnsubstitutedMemberScope(...)");
                Collection<? extends InterfaceC1131a0> collectionMo3367f = interfaceC20897lMo1870W.mo3367f(name, EnumC3767c.FROM_BUILTINS);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionMo3367f) {
                    InterfaceC1131a0 interfaceC1131a2 = (InterfaceC1131a0) obj;
                    if (interfaceC1131a2.getKind() == InterfaceC1132b.a.DECLARATION && interfaceC1131a2.getVisibility().mo1912a().f3478b && !AbstractC0422m.m757D(interfaceC1131a2)) {
                        Collection<? extends InterfaceC1132b> collectionMo1857k = interfaceC1131a2.mo1857k();
                        C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
                        Collection<? extends InterfaceC1132b> collection = collectionMo1857k;
                        if ((collection instanceof Collection) && collection.isEmpty()) {
                            interfaceC1150kMo1223d = interfaceC1131a2.mo1223d();
                            C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            if (C0902y.f2973e.contains(C13018p.m16753p((InterfaceC1138e) interfaceC1150kMo1223d, C7511y.m9961a(interfaceC1131a2, 3))) ^ zContainsKey) {
                                zBooleanValue = true;
                            } else {
                                Boolean boolM1561d = C0904a.m1561d(C0354c.m568l(interfaceC1131a2), C0894q.f2951a, new C0895r(this, i10));
                                C19981l.m26524f(boolM1561d, "ifAny(...)");
                                zBooleanValue = boolM1561d.booleanValue();
                            }
                            if (zBooleanValue) {
                            }
                        } else {
                            Iterator<T> it4 = collection.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    InterfaceC1150k interfaceC1150kMo1223d2 = ((InterfaceC1168v) it4.next()).mo1223d();
                                    C19981l.m26524f(interfaceC1150kMo1223d2, "getContainingDeclaration(...)");
                                    if (c0908e.contains(C19955d.m26453g(interfaceC1150kMo1223d2))) {
                                    }
                                } else {
                                    interfaceC1150kMo1223d = interfaceC1131a2.mo1223d();
                                    C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                    if (C0902y.f2973e.contains(C13018p.m16753p((InterfaceC1138e) interfaceC1150kMo1223d, C7511y.m9961a(interfaceC1131a2, 3))) ^ zContainsKey) {
                                        zBooleanValue = true;
                                    } else {
                                        Boolean boolM1561d2 = C0904a.m1561d(C0354c.m568l(interfaceC1131a2), C0894q.f2951a, new C0895r(this, i10));
                                        C19981l.m26524f(boolM1561d2, "ifAny(...)");
                                        zBooleanValue = boolM1561d2.booleanValue();
                                    }
                                    z10 = zBooleanValue;
                                }
                            }
                        }
                    }
                    if (z10) {
                        arrayList2.add(obj);
                    }
                }
                interfaceC1131a0 = null;
                list = arrayList2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (InterfaceC1131a0 interfaceC1131a3 : list) {
            InterfaceC1150k interfaceC1150kMo1223d3 = interfaceC1131a3.mo1223d();
            C19981l.m26523e(interfaceC1150kMo1223d3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC1168v interfaceC1168vMo1847b = interfaceC1131a3.mo1847b(C23586k0.m29936e(C0903z.m1557a((InterfaceC1138e) interfaceC1150kMo1223d3, classDescriptor)));
            C19981l.m26523e(interfaceC1168vMo1847b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            InterfaceC1168v.a<? extends InterfaceC1168v> aVarMo1969F1 = ((InterfaceC1131a0) interfaceC1168vMo1847b).mo1969F0();
            aVarMo1969F1.mo1981k(classDescriptor);
            aVarMo1969F1.mo1977g(classDescriptor.mo1867H0());
            aVarMo1969F1.mo1980j();
            InterfaceC1150k interfaceC1150kMo1223d4 = interfaceC1131a3.mo1223d();
            C19981l.m26523e(interfaceC1150kMo1223d4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Object objM1559b = C0904a.m1559b(C0354c.m568l((InterfaceC1138e) interfaceC1150kMo1223d4), new C0896s(this, i10), new C0899v(C7511y.m9961a(interfaceC1131a3, 3), new C19964F()));
            C19981l.m26524f(objM1559b, "dfs(...)");
            int i12 = b.f2964a[((a) objM1559b).ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    C18167f name2 = interfaceC1131a3.getName();
                    boolean zM26521c = C19981l.m26521c(name2, C0900w.f2967a);
                    InterfaceC23364g<Pair<String, String>, InterfaceC1441g> interfaceC23364g = this.f2963g;
                    if (zM26521c) {
                        interfaceC1441g = (InterfaceC1441g) ((C23360c.k) interfaceC23364g).invoke(new Pair(interfaceC1131a3.getName().m24185e(), "first"));
                    } else {
                        if (!C19981l.m26521c(name2, C0900w.f2968b)) {
                            throw new IllegalStateException(("Unexpected name: " + interfaceC1131a3.getName()).toString());
                        }
                        interfaceC1441g = (InterfaceC1441g) ((C23360c.k) interfaceC23364g).invoke(new Pair(interfaceC1131a3.getName().m24185e(), "last"));
                    }
                    aVarMo1969F1.mo1975e(interfaceC1441g);
                } else if (i12 == 3) {
                    aVarMo1969F1.mo1975e((InterfaceC1441g) C0767v.m1395f(this.f2962f, interfaceC23823lArr[2]));
                } else if (i12 == 4) {
                    interfaceC1131a1 = interfaceC1131a0;
                } else {
                    if (i12 != 5) {
                        throw new C8537n();
                    }
                    Unit unit = Unit.f64582a;
                }
                InterfaceC1168v interfaceC1168vBuild2 = aVarMo1969F1.build();
                C19981l.m26522d(interfaceC1168vBuild2);
                interfaceC1131a1 = (InterfaceC1131a0) interfaceC1168vBuild2;
            } else if (classDescriptor.mo1231p() == EnumC1106B.FINAL && classDescriptor.getKind() != EnumC1140f.ENUM_CLASS) {
                interfaceC1131a1 = interfaceC1131a0;
            } else {
                aVarMo1969F1.mo1972b();
                InterfaceC1168v interfaceC1168vBuild3 = aVarMo1969F1.build();
                C19981l.m26522d(interfaceC1168vBuild3);
                interfaceC1131a1 = (InterfaceC1131a0) interfaceC1168vBuild3;
            }
            if (interfaceC1131a1 != null) {
                arrayList3.add(interfaceC1131a1);
            }
        }
        return arrayList3;
    }

    @Override // p148Gi.InterfaceC1704a
    /* JADX INFO: renamed from: e */
    public final Collection<InterfaceC1136d> mo1551e(InterfaceC1138e classDescriptor) {
        InterfaceC1138e interfaceC1138eM1543b;
        C19981l.m26525g(classDescriptor, "classDescriptor");
        EnumC1140f kind = classDescriptor.getKind();
        EnumC1140f enumC1140f = EnumC1140f.CLASS;
        C10085x c10085x = C10085x.f36819a;
        if (kind == enumC1140f) {
            m1553g().getClass();
            C5471n c5471nM1552f = m1552f(classDescriptor);
            if (c5471nM1552f != null && (interfaceC1138eM1543b = C0881d.m1543b(C19955d.m26453g(c5471nM1552f), C0879b.f2902f)) != null) {
                C23586k0 c23586k0M29936e = C23586k0.m29936e(C0903z.m1557a(interfaceC1138eM1543b, c5471nM1552f));
                List<InterfaceC1136d> listInvoke = c5471nM1552f.f18647Q.f18676q.invoke();
                ArrayList<InterfaceC1136d> arrayList = new ArrayList();
                for (Object obj : listInvoke) {
                    InterfaceC1136d interfaceC1136d = (InterfaceC1136d) obj;
                    if (interfaceC1136d.getVisibility().mo1912a().f3478b) {
                        Collection<InterfaceC1136d> collectionMo1224f = interfaceC1138eM1543b.mo1224f();
                        C19981l.m26524f(collectionMo1224f, "getConstructors(...)");
                        Collection<InterfaceC1136d> collection = collectionMo1224f;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            Iterator<T> it = collection.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    InterfaceC1136d interfaceC1136d2 = (InterfaceC1136d) it.next();
                                    C19981l.m26522d(interfaceC1136d2);
                                    if (C18793l.m24962j(interfaceC1136d2, interfaceC1136d.mo1847b(c23586k0M29936e)) == C18793l.c.a.OVERRIDABLE) {
                                    }
                                }
                            }
                        }
                        if (interfaceC1136d.mo1855g().size() == 1) {
                            List<InterfaceC1157n0> listMo1855g = interfaceC1136d.mo1855g();
                            C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                            InterfaceC1144h interfaceC1144hMo1235d = ((InterfaceC1157n0) C10083v.m14470z0(listMo1855g)).getType().mo25157n0().mo1235d();
                            if (C19981l.m26521c(interfaceC1144hMo1235d != null ? C19955d.m26454h(interfaceC1144hMo1235d) : null, C19955d.m26454h(classDescriptor))) {
                            }
                        }
                        if (!AbstractC0422m.m757D(interfaceC1136d) && !C0902y.f2974f.contains(C13018p.m16753p(c5471nM1552f, C7511y.m9961a(interfaceC1136d, 3)))) {
                            arrayList.add(obj);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                for (InterfaceC1136d interfaceC1136d3 : arrayList) {
                    InterfaceC1168v.a<? extends InterfaceC1168v> aVarMo1969F0 = interfaceC1136d3.mo1969F0();
                    aVarMo1969F0.mo1981k(classDescriptor);
                    aVarMo1969F0.mo1984n(classDescriptor.mo1865m());
                    aVarMo1969F0.mo1980j();
                    aVarMo1969F0.mo1983m(c23586k0M29936e.m29939g());
                    if (!C0902y.f2975g.contains(C13018p.m16753p(c5471nM1552f, C7511y.m9961a(interfaceC1136d3, 3)))) {
                        aVarMo1969F0.mo1975e((InterfaceC1441g) C0767v.m1395f(this.f2962f, f2956h[2]));
                    }
                    InterfaceC1168v interfaceC1168vBuild = aVarMo1969F0.build();
                    C19981l.m26523e(interfaceC1168vBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                    arrayList2.add((InterfaceC1136d) interfaceC1168vBuild);
                }
                return arrayList2;
            }
        }
        return c10085x;
    }

    /* JADX INFO: renamed from: f */
    public final C5471n m1552f(InterfaceC1138e interfaceC1138e) {
        C18164c c18164cM24160a;
        if (interfaceC1138e == null) {
            AbstractC0422m.m765a(108);
            throw null;
        }
        C18167f c18167f = AbstractC0422m.f1448e;
        if (!AbstractC0422m.m766b(interfaceC1138e, C0428s.a.f1508a) && AbstractC0422m.m764K(interfaceC1138e)) {
            C18165d c18165dM26454h = C19955d.m26454h(interfaceC1138e);
            if (c18165dM26454h.m24176d()) {
                String str = C0880c.f2903a;
                C18163b c18163bM1541f = C0880c.m1541f(c18165dM26454h);
                if (c18163bM1541f != null && (c18164cM24160a = c18163bM1541f.m24160a()) != null) {
                    InterfaceC1138e interfaceC1138eM818n = C0433a.m818n(m1553g().f2940a, c18164cM24160a, EnumC3767c.FROM_BUILTINS);
                    if (interfaceC1138eM818n instanceof C5471n) {
                        return (C5471n) interfaceC1138eM818n;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C0888k.b m1553g() {
        return (C0888k.b) C0767v.m1395f(this.f2958b, f2956h[0]);
    }
}
