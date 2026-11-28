package Di;

import C3.c0;
import Gj.A;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f2904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p087dj.b f2905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p087dj.c f2906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p087dj.b f2907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap<p087dj.d, p087dj.b> f2908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap<p087dj.d, p087dj.b> f2909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap<p087dj.d, p087dj.c> f2910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HashMap<p087dj.d, p087dj.c> f2911k;
    public static final HashMap<p087dj.b, p087dj.b> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap<p087dj.b, p087dj.b> f2912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List<a> f2913n;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.b f2914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p087dj.b f2915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p087dj.b f2916c;

        public a(p087dj.b bVar, p087dj.b bVar2, p087dj.b bVar3) {
            this.f2914a = bVar;
            this.f2915b = bVar2;
            this.f2916c = bVar3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f2914a, aVar.f2914a) && kotlin.jvm.internal.l.c(this.f2915b, aVar.f2915b) && kotlin.jvm.internal.l.c(this.f2916c, aVar.f2916c);
        }

        public final int hashCode() {
            return this.f2916c.hashCode() + ((this.f2915b.hashCode() + (this.f2914a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f2914a + ", kotlinReadOnly=" + this.f2915b + ", kotlinMutable=" + this.f2916c + ')';
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        Ci.f.a aVar = Ci.f.a.f2186c;
        sb2.append(aVar.f2184a);
        sb2.append('.');
        sb2.append(aVar.f2185b);
        f2901a = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        Ci.f.b bVar = Ci.f.b.f2187c;
        sb3.append(bVar.f2184a);
        sb3.append('.');
        sb3.append(bVar.f2185b);
        f2902b = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        Ci.f.d dVar = Ci.f.d.f2189c;
        sb4.append(dVar.f2184a);
        sb4.append('.');
        sb4.append(dVar.f2185b);
        f2903c = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        Ci.f.c cVar = Ci.f.c.f2188c;
        sb5.append(cVar.f2184a);
        sb5.append('.');
        sb5.append(cVar.f2185b);
        f2904d = sb5.toString();
        p087dj.b bVarB = dj.b.a.b(new p087dj.c("kotlin.jvm.functions.FunctionN"));
        f2905e = bVarB;
        f2906f = bVarB.a();
        f2907g = p087dj.i.f56933s;
        d(Class.class);
        f2908h = new HashMap<>();
        f2909i = new HashMap<>();
        f2910j = new HashMap<>();
        f2911k = new HashMap<>();
        l = new HashMap<>();
        f2912m = new HashMap<>();
        p087dj.b bVarB2 = dj.b.a.b(Bi.s.a.f1494B);
        p087dj.c cVar2 = Bi.s.a.f1502J;
        p087dj.c cVar3 = bVarB2.f56893a;
        a aVar2 = new a(d(Iterable.class), bVarB2, new p087dj.b(cVar3, p087dj.e.a(cVar2, cVar3), false));
        p087dj.b bVarB3 = dj.b.a.b(Bi.s.a.f1493A);
        p087dj.c cVar4 = Bi.s.a.f1501I;
        p087dj.c cVar5 = bVarB3.f56893a;
        a aVar3 = new a(d(Iterator.class), bVarB3, new p087dj.b(cVar5, p087dj.e.a(cVar4, cVar5), false));
        p087dj.b bVarB4 = dj.b.a.b(Bi.s.a.f1495C);
        p087dj.c cVar6 = Bi.s.a.f1503K;
        p087dj.c cVar7 = bVarB4.f56893a;
        a aVar4 = new a(d(Collection.class), bVarB4, new p087dj.b(cVar7, p087dj.e.a(cVar6, cVar7), false));
        p087dj.b bVarB5 = dj.b.a.b(Bi.s.a.f1496D);
        p087dj.c cVar8 = Bi.s.a.f1504L;
        p087dj.c cVar9 = bVarB5.f56893a;
        a aVar5 = new a(d(List.class), bVarB5, new p087dj.b(cVar9, p087dj.e.a(cVar8, cVar9), false));
        p087dj.b bVarB6 = dj.b.a.b(Bi.s.a.f1498F);
        p087dj.c cVar10 = Bi.s.a.f1506N;
        p087dj.c cVar11 = bVarB6.f56893a;
        a aVar6 = new a(d(Set.class), bVarB6, new p087dj.b(cVar11, p087dj.e.a(cVar10, cVar11), false));
        p087dj.b bVarB7 = dj.b.a.b(Bi.s.a.f1497E);
        p087dj.c cVar12 = Bi.s.a.f1505M;
        p087dj.c cVar13 = bVarB7.f56893a;
        a aVar7 = new a(d(ListIterator.class), bVarB7, new p087dj.b(cVar13, p087dj.e.a(cVar12, cVar13), false));
        p087dj.c cVar14 = Bi.s.a.f1499G;
        p087dj.b bVarB8 = dj.b.a.b(cVar14);
        p087dj.c cVar15 = Bi.s.a.f1507O;
        p087dj.c cVar16 = bVarB8.f56893a;
        a aVar8 = new a(d(Map.class), bVarB8, new p087dj.b(cVar16, p087dj.e.a(cVar15, cVar16), false));
        p087dj.b bVarD = dj.b.a.b(cVar14).d(Bi.s.a.f1500H.f56897a.f());
        p087dj.c cVar17 = Bi.s.a.f1508P;
        p087dj.c cVar18 = bVarD.f56893a;
        List<a> listT = p042bi.o.t(aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, new a(d(Map.Entry.class), bVarD, new p087dj.b(cVar18, p087dj.e.a(cVar17, cVar18), false)));
        f2913n = listT;
        c(Object.class, Bi.s.a.f1519a);
        c(String.class, Bi.s.a.f1528f);
        c(CharSequence.class, Bi.s.a.f1527e);
        b(Throwable.class, Bi.s.a.f1533k);
        c(Cloneable.class, Bi.s.a.f1523c);
        c(Number.class, Bi.s.a.f1531i);
        b(Comparable.class, Bi.s.a.l);
        c(Enum.class, Bi.s.a.f1532j);
        b(Annotation.class, Bi.s.a.f1540s);
        for (a aVar9 : listT) {
            p087dj.b bVar2 = aVar9.f2914a;
            p087dj.b bVar3 = aVar9.f2915b;
            a(bVar2, bVar3);
            p087dj.b bVar4 = aVar9.f2916c;
            f2909i.put(bVar4.a().f56897a, bVar2);
            l.put(bVar4, bVar3);
            f2912m.put(bVar3, bVar4);
            p087dj.c cVarA = bVar3.a();
            p087dj.c cVarA2 = bVar4.a();
            f2910j.put(bVar4.a().f56897a, cVarA);
            f2911k.put(cVarA.f56897a, cVarA2);
        }
        for (p249lj.c cVar19 : p249lj.c.values()) {
            p087dj.c cVarQ = cVar19.q();
            kotlin.jvm.internal.l.f(cVarQ, "getWrapperFqName(...)");
            p087dj.b bVar5 = new p087dj.b(cVarQ.b(), cVarQ.f56897a.f());
            Bi.p pVarP = cVar19.p();
            kotlin.jvm.internal.l.f(pVarP, "getPrimitiveType(...)");
            p087dj.c cVarA3 = Bi.s.l.a(pVarP.p());
            a(bVar5, new p087dj.b(cVarA3.b(), cVarA3.f56897a.f()));
        }
        for (p087dj.b bVar6 : Bi.d.f1451a) {
            p087dj.c cVar20 = new p087dj.c("kotlin.jvm.internal." + bVar6.f().e() + "CompanionObject");
            a(new p087dj.b(cVar20.b(), cVar20.f56897a.f()), bVar6.d(p087dj.h.f56910b));
        }
        for (int i10 = 0; i10 < 23; i10++) {
            p087dj.c cVar21 = new p087dj.c(F9.c.a(i10, "kotlin.jvm.functions.Function"));
            a(new p087dj.b(cVar21.b(), cVar21.f56897a.f()), new p087dj.b(Bi.s.l, p087dj.f.o("Function" + i10)));
            f2909i.put(new p087dj.c(c0.a(i10, f2902b, new StringBuilder())).f56897a, f2907g);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            Ci.f.c cVar22 = Ci.f.c.f2188c;
            f2909i.put(new p087dj.c((cVar22.f2184a + '.' + cVar22.f2185b) + i11).f56897a, f2907g);
        }
        f2909i.put(Bi.s.a.f1521b.g().f56897a, d(Void.class));
    }

    public static void a(p087dj.b bVar, p087dj.b bVar2) {
        f2908h.put(bVar.a().f56897a, bVar2);
        f2909i.put(bVar2.a().f56897a, bVar);
    }

    public static void b(Class cls, p087dj.c topLevelFqName) {
        p087dj.b bVarD = d(cls);
        kotlin.jvm.internal.l.g(topLevelFqName, "topLevelFqName");
        a(bVarD, new p087dj.b(topLevelFqName.b(), topLevelFqName.f56897a.f()));
    }

    public static void c(Class cls, p087dj.d dVar) {
        b(cls, dVar.g());
    }

    public static p087dj.b d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return d(declaringClass).d(p087dj.f.o(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        kotlin.jvm.internal.l.f(canonicalName, "getCanonicalName(...)");
        p087dj.c cVar = new p087dj.c(canonicalName);
        return new p087dj.b(cVar.b(), cVar.f56897a.f());
    }

    public static boolean e(p087dj.d dVar, String str) {
        Integer numQ;
        String str2 = dVar.f56900a;
        if (Gj.w.E(str2, str, false)) {
            String strSubstring = str2.substring(str.length());
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            if (!A.c0(strSubstring, '0') && (numQ = Gj.v.q(strSubstring)) != null && numQ.intValue() >= 23) {
                return true;
            }
        }
        return false;
    }

    public static p087dj.b f(p087dj.d kotlinFqName) {
        kotlin.jvm.internal.l.g(kotlinFqName, "kotlinFqName");
        if (e(kotlinFqName, f2901a) || e(kotlinFqName, f2903c)) {
            return f2905e;
        }
        return (e(kotlinFqName, f2902b) || e(kotlinFqName, f2904d)) ? f2907g : f2909i.get(kotlinFqName);
    }
}
