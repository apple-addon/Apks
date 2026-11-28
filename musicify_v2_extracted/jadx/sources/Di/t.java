package Di;

import Ei.B;
import Ei.C1084q;
import Ei.EnumC1073f;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.a0;
import Ei.n0;
import Hi.C1218q;
import Hi.N;
import J3.C1366x;
import Ri.C2035n;
import Ri.C2042v;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p348qj.F;
import p426uj.AbstractC6333z;
import p426uj.E;
import p426uj.H;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Gi.a, Gi.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f2953h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f2954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.i f2955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H f2956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i f2957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.a<p087dj.c, InterfaceC1072e> f2958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.i f2959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p408tj.g<Pair<String, String>, Fi.g> f2960g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(aVarArr);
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

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2961a;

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
            f2961a = iArr;
        }
    }

    static {
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x(t.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0);
        kotlin.jvm.internal.H h3 = G.f62970a;
        f2953h = new p445vi.l[]{h3.g(xVar), H4.a.c(t.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, h3), H4.a.c(t.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0, h3)};
    }

    public t(N n10, p408tj.c cVar, j jVar) {
        this.f2954a = n10;
        this.f2955b = new tj.c.h(cVar, jVar);
        C1218q c1218q = new C1218q(new u(n10, new p087dj.c("java.io")), p087dj.f.o("Serializable"), B.ABSTRACT, EnumC1073f.INTERFACE, Bd.c.l(new E(cVar, new o(this, 0))), cVar);
        c1218q.U(nj.l.b.f66134b, p042bi.z.f36260a, null);
        H hM = c1218q.m();
        kotlin.jvm.internal.l.f(hM, "getDefaultType(...)");
        this.f2956c = hM;
        this.f2957d = new tj.c.h(cVar, new l(this, cVar));
        this.f2958e = cVar.d();
        this.f2959f = new tj.c.h(cVar, new m(this, 0));
        this.f2960g = cVar.e(new n(this));
    }

    @Override // Gi.c
    public final boolean a(InterfaceC1072e classDescriptor, p388sj.v vVar) {
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        C2035n c2035nF = f(classDescriptor);
        if (c2035nF == null || !vVar.getAnnotations().c0(Gi.d.f5510a)) {
            return true;
        }
        g().getClass();
        String strA = Wi.y.a(vVar, 3);
        C2042v c2042vU = c2035nF.U();
        p087dj.f name = vVar.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        Collection<a0> collectionF = c2042vU.f(name, Mi.c.FROM_BUILTINS);
        if ((collectionF instanceof Collection) && collectionF.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionF.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.c(Wi.y.a((a0) it.next(), 3), strA)) {
                return true;
            }
        }
        return false;
    }

    @Override // Gi.a
    public final Collection<AbstractC6333z> b(InterfaceC1072e classDescriptor) {
        boolean zIsAssignableFrom = true;
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        p087dj.d dVarH = p232kj.d.h(classDescriptor);
        LinkedHashSet linkedHashSet = y.f2966a;
        p087dj.d dVar = Bi.s.a.f1529g;
        boolean z10 = dVarH.equals(dVar) || Bi.s.a.f1526d0.get(dVarH) != null;
        H h3 = this.f2956c;
        if (z10) {
            return p042bi.o.t((H) D1.v.f(this.f2957d, f2953h[1]), h3);
        }
        if (!dVarH.equals(dVar) && Bi.s.a.f1526d0.get(dVarH) == null) {
            String str = c.f2901a;
            p087dj.b bVarF = c.f(dVarH);
            if (bVarF == null) {
                zIsAssignableFrom = false;
            } else {
                try {
                    zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(bVarF.a().f56897a.f56900a));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
            }
        }
        return zIsAssignableFrom ? Bd.c.l(h3) : p042bi.x.f36258a;
    }

    @Override // Gi.a
    public final Collection c(InterfaceC1072e classDescriptor) {
        Set<p087dj.f> setA;
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        g().getClass();
        Set<p087dj.f> set = p042bi.z.f36260a;
        C2035n c2035nF = f(classDescriptor);
        if (c2035nF != null && (setA = c2035nF.U().a()) != null) {
            set = setA;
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
    @Override // Gi.a
    public final Collection<a0> d(p087dj.f name, InterfaceC1072e classDescriptor) throws Throwable {
        List listM;
        Object objB;
        a0 a0Var;
        InterfaceC1078k interfaceC1078kD;
        boolean zBooleanValue;
        boolean z10;
        a0 a0Var2;
        Fi.g gVar;
        int i10 = 0;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        boolean zEquals = name.equals(Di.a.f2899e);
        List<a0> list = p042bi.x.f36258a;
        p445vi.l<Object>[] lVarArr = f2953h;
        if (zEquals && (classDescriptor instanceof p388sj.j)) {
            p087dj.f fVar = Bi.m.f1460e;
            if (Bi.m.b(classDescriptor, Bi.s.a.f1529g) || Bi.m.s(classDescriptor) != null) {
                p388sj.j jVar = (p388sj.j) classDescriptor;
                List<Yi.h> list2 = jVar.f75733e.f27041Q;
                kotlin.jvm.internal.l.f(list2, "getFunctionList(...)");
                List<Yi.h> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        if (F.b(jVar.f75739x.f74462b, ((Yi.h) it.next()).f27173f).equals(Di.a.f2899e)) {
                            return list;
                        }
                    }
                }
                InterfaceC1088v.a<? extends InterfaceC1088v> aVarF0 = ((a0) p042bi.v.y0(((H) D1.v.f(this.f2957d, lVarArr[1])).l().f(name, Mi.c.FROM_BUILTINS))).F0();
                aVarF0.k(jVar);
                aVarF0.p(C1084q.f3456e);
                aVarF0.n(jVar.m());
                aVarF0.g(jVar.H0());
                InterfaceC1088v interfaceC1088vBuild = aVarF0.build();
                kotlin.jvm.internal.l.d(interfaceC1088vBuild);
                return Bd.c.l((a0) interfaceC1088vBuild);
            }
        }
        g().getClass();
        C2035n c2035nF = f(classDescriptor);
        if (c2035nF == null) {
            a0Var = null;
        } else {
            p087dj.c cVarG = p232kj.d.g(c2035nF);
            Di.b builtIns = Di.b.f2900f;
            kotlin.jvm.internal.l.g(builtIns, "builtIns");
            InterfaceC1072e interfaceC1072eB = d.b(cVarG, builtIns);
            if (interfaceC1072eB == null) {
                listM = p042bi.z.f36260a;
            } else {
                String str = c.f2901a;
                p087dj.c cVar = c.f2911k.get(p232kj.d.h(interfaceC1072eB));
                listM = cVar == null ? G.b.m(interfaceC1072eB) : p042bi.o.t(interfaceC1072eB, builtIns.j(cVar));
            }
            Iterable iterable = listM;
            if (iterable instanceof List) {
                List list4 = (List) iterable;
                if (list4.isEmpty()) {
                    objB = null;
                } else {
                    objB = C1366x.b(1, list4);
                }
            } else {
                Iterator it2 = iterable.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    while (it2.hasNext()) {
                        next = it2.next();
                    }
                    objB = next;
                } else {
                    objB = null;
                }
            }
            InterfaceC1072e interfaceC1072e = (InterfaceC1072e) objB;
            if (interfaceC1072e == null) {
                a0Var = null;
            } else {
                int i11 = Dj.e.f2984c;
                ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    arrayList.add(p232kj.d.g((InterfaceC1072e) it3.next()));
                }
                Dj.e eVar = new Dj.e();
                eVar.addAll(arrayList);
                String str2 = c.f2901a;
                boolean zContainsKey = c.f2910j.containsKey(p151gj.h.g(classDescriptor));
                p087dj.c cVarG2 = p232kj.d.g(c2035nF);
                p pVar = new p(c2035nF, interfaceC1072e);
                tj.c.b bVar = (tj.c.b) this.f2958e;
                bVar.getClass();
                V vInvoke = bVar.invoke(new tj.c.e(cVarG2, pVar));
                if (vInvoke == 0) {
                    tj.c.b.a(3);
                    throw null;
                }
                p288nj.l lVarW = ((InterfaceC1072e) vInvoke).W();
                kotlin.jvm.internal.l.f(lVarW, "getUnsubstitutedMemberScope(...)");
                Collection<? extends a0> collectionF = lVarW.f(name, Mi.c.FROM_BUILTINS);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionF) {
                    a0 a0Var3 = (a0) obj;
                    if (a0Var3.getKind() == InterfaceC1069b.a.DECLARATION && a0Var3.getVisibility().a().f3469b && !Bi.m.D(a0Var3)) {
                        Collection<? extends InterfaceC1069b> collectionK = a0Var3.k();
                        kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
                        Collection<? extends InterfaceC1069b> collection = collectionK;
                        if ((collection instanceof Collection) && collection.isEmpty()) {
                            interfaceC1078kD = a0Var3.d();
                            kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            if (y.f2970e.contains(com.apple.android.music.library3.librarypin.p.p((InterfaceC1072e) interfaceC1078kD, Wi.y.a(a0Var3, 3))) ^ zContainsKey) {
                                zBooleanValue = true;
                            } else {
                                Boolean boolD = Dj.a.d(Bd.c.l(a0Var3), q.f2948a, new r(this, i10));
                                kotlin.jvm.internal.l.f(boolD, "ifAny(...)");
                                zBooleanValue = boolD.booleanValue();
                            }
                            if (zBooleanValue) {
                            }
                        } else {
                            Iterator<T> it4 = collection.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    InterfaceC1078k interfaceC1078kD2 = ((InterfaceC1088v) it4.next()).d();
                                    kotlin.jvm.internal.l.f(interfaceC1078kD2, "getContainingDeclaration(...)");
                                    if (eVar.contains(p232kj.d.g(interfaceC1078kD2))) {
                                    }
                                } else {
                                    interfaceC1078kD = a0Var3.d();
                                    kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                    if (y.f2970e.contains(com.apple.android.music.library3.librarypin.p.p((InterfaceC1072e) interfaceC1078kD, Wi.y.a(a0Var3, 3))) ^ zContainsKey) {
                                        zBooleanValue = true;
                                    } else {
                                        Boolean boolD2 = Dj.a.d(Bd.c.l(a0Var3), q.f2948a, new r(this, i10));
                                        kotlin.jvm.internal.l.f(boolD2, "ifAny(...)");
                                        zBooleanValue = boolD2.booleanValue();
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
                a0Var = null;
                list = arrayList2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (a0 a0Var4 : list) {
            InterfaceC1078k interfaceC1078kD3 = a0Var4.d();
            kotlin.jvm.internal.l.e(interfaceC1078kD3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC1088v interfaceC1088vB = a0Var4.b(k0.e(z.a((InterfaceC1072e) interfaceC1078kD3, classDescriptor)));
            kotlin.jvm.internal.l.e(interfaceC1088vB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            InterfaceC1088v.a<? extends InterfaceC1088v> aVarF1 = ((a0) interfaceC1088vB).F0();
            aVarF1.k(classDescriptor);
            aVarF1.g(classDescriptor.H0());
            aVarF1.j();
            InterfaceC1078k interfaceC1078kD4 = a0Var4.d();
            kotlin.jvm.internal.l.e(interfaceC1078kD4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Object objB2 = Dj.a.b(Bd.c.l((InterfaceC1072e) interfaceC1078kD4), new s(this, i10), new v(Wi.y.a(a0Var4, 3), new kotlin.jvm.internal.F()));
            kotlin.jvm.internal.l.f(objB2, "dfs(...)");
            int i12 = b.f2961a[((a) objB2).ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    p087dj.f name2 = a0Var4.getName();
                    boolean zC = kotlin.jvm.internal.l.c(name2, w.f2964a);
                    p408tj.g<Pair<String, String>, Fi.g> gVar2 = this.f2960g;
                    if (zC) {
                        gVar = (Fi.g) ((tj.c.k) gVar2).invoke(new Pair(a0Var4.getName().e(), "first"));
                    } else {
                        if (!kotlin.jvm.internal.l.c(name2, w.f2965b)) {
                            throw new IllegalStateException(("Unexpected name: " + a0Var4.getName()).toString());
                        }
                        gVar = (Fi.g) ((tj.c.k) gVar2).invoke(new Pair(a0Var4.getName().e(), "last"));
                    }
                    aVarF1.e(gVar);
                } else if (i12 == 3) {
                    aVarF1.e((Fi.g) D1.v.f(this.f2959f, lVarArr[2]));
                } else if (i12 == 4) {
                    a0Var2 = a0Var;
                } else {
                    if (i12 != 5) {
                        throw new p020ai.n();
                    }
                    Unit unit = Unit.f62964a;
                }
                InterfaceC1088v interfaceC1088vBuild2 = aVarF1.build();
                kotlin.jvm.internal.l.d(interfaceC1088vBuild2);
                a0Var2 = (a0) interfaceC1088vBuild2;
            } else if (classDescriptor.p() == B.FINAL && classDescriptor.getKind() != EnumC1073f.ENUM_CLASS) {
                a0Var2 = a0Var;
            } else {
                aVarF1.b();
                InterfaceC1088v interfaceC1088vBuild3 = aVarF1.build();
                kotlin.jvm.internal.l.d(interfaceC1088vBuild3);
                a0Var2 = (a0) interfaceC1088vBuild3;
            }
            if (a0Var2 != null) {
                arrayList3.add(a0Var2);
            }
        }
        return arrayList3;
    }

    @Override // Gi.a
    public final Collection<InterfaceC1071d> e(InterfaceC1072e classDescriptor) {
        InterfaceC1072e interfaceC1072eB;
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        EnumC1073f kind = classDescriptor.getKind();
        EnumC1073f enumC1073f = EnumC1073f.CLASS;
        p042bi.x xVar = p042bi.x.f36258a;
        if (kind == enumC1073f) {
            g().getClass();
            C2035n c2035nF = f(classDescriptor);
            if (c2035nF != null && (interfaceC1072eB = d.b(p232kj.d.g(c2035nF), Di.b.f2900f)) != null) {
                k0 k0VarE = k0.e(z.a(interfaceC1072eB, c2035nF));
                List<InterfaceC1071d> listInvoke = c2035nF.f18408Q.f18436q.invoke();
                ArrayList<InterfaceC1071d> arrayList = new ArrayList();
                for (Object obj : listInvoke) {
                    InterfaceC1071d interfaceC1071d = (InterfaceC1071d) obj;
                    if (interfaceC1071d.getVisibility().a().f3469b) {
                        Collection<InterfaceC1071d> collectionF = interfaceC1072eB.f();
                        kotlin.jvm.internal.l.f(collectionF, "getConstructors(...)");
                        Collection<InterfaceC1071d> collection = collectionF;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            Iterator<T> it = collection.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    InterfaceC1071d interfaceC1071d2 = (InterfaceC1071d) it.next();
                                    kotlin.jvm.internal.l.d(interfaceC1071d2);
                                    if (p151gj.l.j(interfaceC1071d2, interfaceC1071d.b(k0VarE)) == gj.l.c.a.OVERRIDABLE) {
                                    }
                                }
                            }
                        }
                        if (interfaceC1071d.g().size() == 1) {
                            List<n0> listG = interfaceC1071d.g();
                            kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                            InterfaceC1075h interfaceC1075hD = ((n0) p042bi.v.z0(listG)).getType().n0().d();
                            if (kotlin.jvm.internal.l.c(interfaceC1075hD != null ? p232kj.d.h(interfaceC1075hD) : null, p232kj.d.h(classDescriptor))) {
                            }
                        }
                        if (!Bi.m.D(interfaceC1071d) && !y.f2971f.contains(com.apple.android.music.library3.librarypin.p.p(c2035nF, Wi.y.a(interfaceC1071d, 3)))) {
                            arrayList.add(obj);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
                for (InterfaceC1071d interfaceC1071d3 : arrayList) {
                    InterfaceC1088v.a<? extends InterfaceC1088v> aVarF0 = interfaceC1071d3.F0();
                    aVarF0.k(classDescriptor);
                    aVarF0.n(classDescriptor.m());
                    aVarF0.j();
                    aVarF0.m(k0VarE.g());
                    if (!y.f2972g.contains(com.apple.android.music.library3.librarypin.p.p(c2035nF, Wi.y.a(interfaceC1071d3, 3)))) {
                        aVarF0.e((Fi.g) D1.v.f(this.f2959f, f2953h[2]));
                    }
                    InterfaceC1088v interfaceC1088vBuild = aVarF0.build();
                    kotlin.jvm.internal.l.e(interfaceC1088vBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                    arrayList2.add((InterfaceC1071d) interfaceC1088vBuild);
                }
                return arrayList2;
            }
        }
        return xVar;
    }

    public final C2035n f(InterfaceC1072e interfaceC1072e) {
        p087dj.c cVarA;
        if (interfaceC1072e == null) {
            Bi.m.a(108);
            throw null;
        }
        p087dj.f fVar = Bi.m.f1460e;
        if (!Bi.m.b(interfaceC1072e, Bi.s.a.f1519a) && Bi.m.K(interfaceC1072e)) {
            p087dj.d dVarH = p232kj.d.h(interfaceC1072e);
            if (dVarH.d()) {
                String str = c.f2901a;
                p087dj.b bVarF = c.f(dVarH);
                if (bVarF != null && (cVarA = bVarF.a()) != null) {
                    InterfaceC1072e interfaceC1072eN = Bj.a.n(g().f2937a, cVarA, Mi.c.FROM_BUILTINS);
                    if (interfaceC1072eN instanceof C2035n) {
                        return (C2035n) interfaceC1072eN;
                    }
                }
            }
        }
        return null;
    }

    public final k.b g() {
        return (k.b) D1.v.f(this.f2955b, f2953h[0]);
    }
}
