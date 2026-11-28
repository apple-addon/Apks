package dj;

import bi.C10055G;
import bi.C10060L;
import bi.C10075n;
import bi.C10077p;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: dj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18170i {

    /* JADX INFO: renamed from: a */
    public static final C18164c f58425a;

    /* JADX INFO: renamed from: b */
    public static final C18164c f58426b;

    /* JADX INFO: renamed from: c */
    public static final C18164c f58427c;

    /* JADX INFO: renamed from: d */
    public static final C18164c f58428d;

    /* JADX INFO: renamed from: e */
    public static final C18164c f58429e;

    /* JADX INFO: renamed from: f */
    public static final C18164c f58430f;

    /* JADX INFO: renamed from: g */
    public static final C18164c f58431g;

    /* JADX INFO: renamed from: h */
    public static final Set<C18164c> f58432h;

    /* JADX INFO: renamed from: i */
    public static final Set<C18164c> f58433i;

    /* JADX INFO: renamed from: j */
    public static final C18163b f58434j;

    /* JADX INFO: renamed from: k */
    public static final C18163b f58435k;

    /* JADX INFO: renamed from: l */
    public static final C18163b f58436l;

    /* JADX INFO: renamed from: m */
    public static final C18163b f58437m;

    /* JADX INFO: renamed from: n */
    public static final C18163b f58438n;

    /* JADX INFO: renamed from: o */
    public static final C18163b f58439o;

    /* JADX INFO: renamed from: p */
    public static final C18163b f58440p;

    /* JADX INFO: renamed from: q */
    public static final C18163b f58441q;

    /* JADX INFO: renamed from: r */
    public static final C18163b f58442r;

    /* JADX INFO: renamed from: s */
    public static final C18163b f58443s;

    /* JADX INFO: renamed from: t */
    public static final Set<C18163b> f58444t;

    /* JADX INFO: renamed from: u */
    public static final Set<C18163b> f58445u;

    /* JADX INFO: renamed from: v */
    public static final Set<C18163b> f58446v;

    /* JADX INFO: renamed from: w */
    public static final C18163b f58447w;

    /* JADX INFO: renamed from: x */
    public static final C18163b f58448x;

    /* JADX INFO: renamed from: y */
    public static final C18163b f58449y;

    /* JADX INFO: renamed from: z */
    public static final C18163b f58450z;

    static {
        C18164c c18164c = new C18164c("kotlin");
        f58425a = c18164c;
        C18164c c18164cM24168a = c18164c.m24168a(C18167f.m24182o("reflect"));
        f58426b = c18164cM24168a;
        C18164c c18164cM24168a2 = c18164c.m24168a(C18167f.m24182o("collections"));
        f58427c = c18164cM24168a2;
        C18164c c18164cM24168a3 = c18164c.m24168a(C18167f.m24182o("ranges"));
        f58428d = c18164cM24168a3;
        C18164c c18164cM24168a4 = c18164c.m24168a(C18167f.m24182o("jvm"));
        c18164c.m24168a(C18167f.m24182o("annotations")).m24168a(C18167f.m24182o("jvm"));
        c18164cM24168a4.m24168a(C18167f.m24182o("internal"));
        c18164cM24168a4.m24168a(C18167f.m24182o("functions"));
        C18164c c18164cM24168a5 = c18164c.m24168a(C18167f.m24182o("annotation"));
        f58429e = c18164cM24168a5;
        C18164c c18164cM24168a6 = c18164c.m24168a(C18167f.m24182o("internal"));
        c18164cM24168a6.m24168a(C18167f.m24182o("ir"));
        C18164c c18164cM24168a7 = c18164c.m24168a(C18167f.m24182o("coroutines"));
        f58430f = c18164cM24168a7;
        f58431g = c18164c.m24168a(C18167f.m24182o("enums"));
        c18164c.m24168a(C18167f.m24182o("contracts"));
        c18164c.m24168a(C18167f.m24182o("concurrent"));
        c18164c.m24168a(C18167f.m24182o("test"));
        f58432h = C10075n.m14383q0(new C18164c[]{c18164c, c18164cM24168a2, c18164cM24168a3, c18164cM24168a5});
        f58433i = C10075n.m14383q0(new C18164c[]{c18164c, c18164cM24168a2, c18164cM24168a3, c18164cM24168a5, c18164cM24168a, c18164cM24168a6, c18164cM24168a7});
        C18171j.m24187a("Nothing");
        f58434j = C18171j.m24187a("Unit");
        f58435k = C18171j.m24187a("Any");
        f58436l = C18171j.m24187a("Enum");
        C18171j.m24187a("Annotation");
        f58437m = C18171j.m24187a("Array");
        C18163b c18163bM24187a = C18171j.m24187a("Boolean");
        C18163b c18163bM24187a2 = C18171j.m24187a("Char");
        C18163b c18163bM24187a3 = C18171j.m24187a("Byte");
        C18163b c18163bM24187a4 = C18171j.m24187a("Short");
        C18163b c18163bM24187a5 = C18171j.m24187a("Int");
        C18163b c18163bM24187a6 = C18171j.m24187a("Long");
        C18163b c18163bM24187a7 = C18171j.m24187a("Float");
        C18163b c18163bM24187a8 = C18171j.m24187a("Double");
        f58438n = C18171j.m24192f(c18163bM24187a3);
        f58439o = C18171j.m24192f(c18163bM24187a4);
        f58440p = C18171j.m24192f(c18163bM24187a5);
        f58441q = C18171j.m24192f(c18163bM24187a6);
        C18171j.m24187a("CharSequence");
        f58442r = C18171j.m24187a("String");
        C18171j.m24187a("Throwable");
        C18171j.m24187a("Cloneable");
        C18171j.m24191e("KProperty");
        C18171j.m24191e("KMutableProperty");
        C18171j.m24191e("KProperty0");
        C18171j.m24191e("KMutableProperty0");
        C18171j.m24191e("KProperty1");
        C18171j.m24191e("KMutableProperty1");
        C18171j.m24191e("KProperty2");
        C18171j.m24191e("KMutableProperty2");
        f58443s = C18171j.m24191e("KFunction");
        C18171j.m24191e("KClass");
        C18171j.m24191e("KCallable");
        C18171j.m24191e("KType");
        C18171j.m24187a("Comparable");
        C18171j.m24187a("Number");
        C18171j.m24187a("Function");
        Set<C18163b> setM14383q0 = C10075n.m14383q0(new C18163b[]{c18163bM24187a, c18163bM24187a2, c18163bM24187a3, c18163bM24187a4, c18163bM24187a5, c18163bM24187a6, c18163bM24187a7, c18163bM24187a8});
        f58444t = setM14383q0;
        f58445u = C10075n.m14383q0(new C18163b[]{c18163bM24187a3, c18163bM24187a4, c18163bM24187a5, c18163bM24187a6});
        Set<C18163b> set = setM14383q0;
        int iM14317n = C10055G.m14317n(C10077p.m14397A(set, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        for (Object obj : set) {
            linkedHashMap.put(obj, C18171j.m24190d(((C18163b) obj).m24164f()));
        }
        C18171j.m24189c(linkedHashMap);
        Set<C18163b> setM14383q1 = C10075n.m14383q0(new C18163b[]{f58438n, f58439o, f58440p, f58441q});
        f58446v = setM14383q1;
        Set<C18163b> set2 = setM14383q1;
        int iM14317n2 = C10055G.m14317n(C10077p.m14397A(set2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM14317n2 >= 16 ? iM14317n2 : 16);
        for (Object obj2 : set2) {
            linkedHashMap2.put(obj2, C18171j.m24190d(((C18163b) obj2).m24164f()));
        }
        C18171j.m24189c(linkedHashMap2);
        Set<C18163b> set3 = f58444t;
        Set<C18163b> set4 = f58446v;
        LinkedHashSet linkedHashSetM14338u = C10060L.m14338u(set3, set4);
        C18163b c18163b = f58442r;
        C10060L.m14339v(linkedHashSetM14338u, c18163b);
        C18164c packageFqName = f58430f;
        C18167f c18167fM24182o = C18167f.m24182o("Continuation");
        C19981l.m26525g(packageFqName, "packageFqName");
        C18164c c18164c2 = C18164c.f58405c;
        C18164c.a.m24171a(c18167fM24182o).f58406a.m24175c();
        C18171j.m24188b("Iterator");
        C18171j.m24188b("Iterable");
        C18171j.m24188b("Collection");
        C18171j.m24188b("List");
        C18171j.m24188b("ListIterator");
        C18171j.m24188b("Set");
        C18163b c18163bM24188b = C18171j.m24188b("Map");
        C18171j.m24188b("MutableIterator");
        C18171j.m24188b("CharIterator");
        C18171j.m24188b("MutableIterable");
        C18171j.m24188b("MutableCollection");
        f58447w = C18171j.m24188b("MutableList");
        C18171j.m24188b("MutableListIterator");
        f58448x = C18171j.m24188b("MutableSet");
        C18163b c18163bM24188b2 = C18171j.m24188b("MutableMap");
        f58449y = c18163bM24188b2;
        c18163bM24188b.m24162d(C18167f.m24182o("Entry"));
        c18163bM24188b2.m24162d(C18167f.m24182o("MutableEntry"));
        C18171j.m24187a("Result");
        C18164c packageFqName2 = f58428d;
        C18167f c18167fM24182o2 = C18167f.m24182o("IntRange");
        C19981l.m26525g(packageFqName2, "packageFqName");
        C18164c.a.m24171a(c18167fM24182o2).f58406a.m24175c();
        C18167f c18167fM24182o3 = C18167f.m24182o("LongRange");
        C19981l.m26525g(packageFqName2, "packageFqName");
        C18164c.a.m24171a(c18167fM24182o3).f58406a.m24175c();
        C18167f c18167fM24182o4 = C18167f.m24182o("CharRange");
        C19981l.m26525g(packageFqName2, "packageFqName");
        C18164c.a.m24171a(c18167fM24182o4).f58406a.m24175c();
        C18164c packageFqName3 = f58429e;
        C18167f c18167fM24182o5 = C18167f.m24182o("AnnotationRetention");
        C19981l.m26525g(packageFqName3, "packageFqName");
        C18164c.a.m24171a(c18167fM24182o5).f58406a.m24175c();
        C18167f c18167fM24182o6 = C18167f.m24182o("AnnotationTarget");
        C19981l.m26525g(packageFqName3, "packageFqName");
        C18164c.a.m24171a(c18167fM24182o6).f58406a.m24175c();
        C18171j.m24187a("DeprecationLevel");
        f58450z = new C18163b(f58431g, C18167f.m24182o("EnumEntries"));
        C10060L.m14339v(C10060L.m14339v(C10060L.m14339v(C10060L.m14339v(C10060L.m14338u(set3, set4), c18163b), f58434j), f58435k), f58436l);
    }
}
