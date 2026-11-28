package p087dj;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.l;
import p042bi.G;
import p042bi.L;
import p042bi.n;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f56916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f56917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f56918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f56919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f56920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f56921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f56922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Set<c> f56923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Set<c> f56924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f56925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f56926k;
    public static final b l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f56927m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f56928n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f56929o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f56930p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f56931q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f56932r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f56933s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Set<b> f56934t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Set<b> f56935u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Set<b> f56936v;
    public static final b w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final b f56937x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f56938y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f56939z;

    static {
        c cVar = new c("kotlin");
        f56916a = cVar;
        c cVarA = cVar.a(f.o("reflect"));
        f56917b = cVarA;
        c cVarA2 = cVar.a(f.o("collections"));
        f56918c = cVarA2;
        c cVarA3 = cVar.a(f.o("ranges"));
        f56919d = cVarA3;
        c cVarA4 = cVar.a(f.o("jvm"));
        cVar.a(f.o("annotations")).a(f.o("jvm"));
        cVarA4.a(f.o("internal"));
        cVarA4.a(f.o("functions"));
        c cVarA5 = cVar.a(f.o("annotation"));
        f56920e = cVarA5;
        c cVarA6 = cVar.a(f.o("internal"));
        cVarA6.a(f.o("ir"));
        c cVarA7 = cVar.a(f.o("coroutines"));
        f56921f = cVarA7;
        f56922g = cVar.a(f.o("enums"));
        cVar.a(f.o("contracts"));
        cVar.a(f.o("concurrent"));
        cVar.a(f.o("test"));
        f56923h = n.q0(new c[]{cVar, cVarA2, cVarA3, cVarA5});
        f56924i = n.q0(new c[]{cVar, cVarA2, cVarA3, cVarA5, cVarA, cVarA6, cVarA7});
        j.a("Nothing");
        f56925j = j.a("Unit");
        f56926k = j.a("Any");
        l = j.a("Enum");
        j.a("Annotation");
        f56927m = j.a("Array");
        b bVarA = j.a("Boolean");
        b bVarA2 = j.a("Char");
        b bVarA3 = j.a("Byte");
        b bVarA4 = j.a("Short");
        b bVarA5 = j.a("Int");
        b bVarA6 = j.a("Long");
        b bVarA7 = j.a("Float");
        b bVarA8 = j.a("Double");
        f56928n = j.f(bVarA3);
        f56929o = j.f(bVarA4);
        f56930p = j.f(bVarA5);
        f56931q = j.f(bVarA6);
        j.a("CharSequence");
        f56932r = j.a("String");
        j.a("Throwable");
        j.a("Cloneable");
        j.e("KProperty");
        j.e("KMutableProperty");
        j.e("KProperty0");
        j.e("KMutableProperty0");
        j.e("KProperty1");
        j.e("KMutableProperty1");
        j.e("KProperty2");
        j.e("KMutableProperty2");
        f56933s = j.e("KFunction");
        j.e("KClass");
        j.e("KCallable");
        j.e("KType");
        j.a("Comparable");
        j.a("Number");
        j.a("Function");
        Set<b> setQ0 = n.q0(new b[]{bVarA, bVarA2, bVarA3, bVarA4, bVarA5, bVarA6, bVarA7, bVarA8});
        f56934t = setQ0;
        f56935u = n.q0(new b[]{bVarA3, bVarA4, bVarA5, bVarA6});
        Set<b> set = setQ0;
        int iN = G.n(p.A(set, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (Object obj : set) {
            linkedHashMap.put(obj, j.d(((b) obj).f()));
        }
        j.c(linkedHashMap);
        Set<b> setQ1 = n.q0(new b[]{f56928n, f56929o, f56930p, f56931q});
        f56936v = setQ1;
        Set<b> set2 = setQ1;
        int iN2 = G.n(p.A(set2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iN2 >= 16 ? iN2 : 16);
        for (Object obj2 : set2) {
            linkedHashMap2.put(obj2, j.d(((b) obj2).f()));
        }
        j.c(linkedHashMap2);
        Set<b> set3 = f56934t;
        Set<b> set4 = f56936v;
        LinkedHashSet linkedHashSetU = L.u(set3, set4);
        b bVar = f56932r;
        L.v(linkedHashSetU, bVar);
        c packageFqName = f56921f;
        f fVarO = f.o("Continuation");
        l.g(packageFqName, "packageFqName");
        c cVar2 = c.f56896c;
        c.a.a(fVarO).f56897a.c();
        j.b("Iterator");
        j.b("Iterable");
        j.b("Collection");
        j.b("List");
        j.b("ListIterator");
        j.b("Set");
        b bVarB = j.b("Map");
        j.b("MutableIterator");
        j.b("CharIterator");
        j.b("MutableIterable");
        j.b("MutableCollection");
        w = j.b("MutableList");
        j.b("MutableListIterator");
        f56937x = j.b("MutableSet");
        b bVarB2 = j.b("MutableMap");
        f56938y = bVarB2;
        bVarB.d(f.o("Entry"));
        bVarB2.d(f.o("MutableEntry"));
        j.a("Result");
        c packageFqName2 = f56919d;
        f fVarO2 = f.o("IntRange");
        l.g(packageFqName2, "packageFqName");
        c.a.a(fVarO2).f56897a.c();
        f fVarO3 = f.o("LongRange");
        l.g(packageFqName2, "packageFqName");
        c.a.a(fVarO3).f56897a.c();
        f fVarO4 = f.o("CharRange");
        l.g(packageFqName2, "packageFqName");
        c.a.a(fVarO4).f56897a.c();
        c packageFqName3 = f56920e;
        f fVarO5 = f.o("AnnotationRetention");
        l.g(packageFqName3, "packageFqName");
        c.a.a(fVarO5).f56897a.c();
        f fVarO6 = f.o("AnnotationTarget");
        l.g(packageFqName3, "packageFqName");
        c.a.a(fVarO6).f56897a.c();
        j.a("DeprecationLevel");
        f56939z = new b(f56922g, f.o("EnumEntries"));
        L.v(L.v(L.v(L.v(L.u(set3, set4), bVar), f56925j), f56926k), l);
    }
}
