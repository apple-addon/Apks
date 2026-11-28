package p084Di;

import bi.C10076o;
import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import dj.C18166e;
import dj.C18167f;
import dj.C18169h;
import dj.C18170i;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0413d;
import p040Bi.C0428s;
import p040Bi.EnumC0425p;
import p047C3.C0517c0;
import p062Ci.AbstractC0649f;
import p118F9.C1357c;
import p149Gj.C1708A;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p754lj.EnumC20409c;

/* JADX INFO: renamed from: Di.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0880c {

    /* JADX INFO: renamed from: a */
    public static final String f2903a;

    /* JADX INFO: renamed from: b */
    public static final String f2904b;

    /* JADX INFO: renamed from: c */
    public static final String f2905c;

    /* JADX INFO: renamed from: d */
    public static final String f2906d;

    /* JADX INFO: renamed from: e */
    public static final C18163b f2907e;

    /* JADX INFO: renamed from: f */
    public static final C18164c f2908f;

    /* JADX INFO: renamed from: g */
    public static final C18163b f2909g;

    /* JADX INFO: renamed from: h */
    public static final HashMap<C18165d, C18163b> f2910h;

    /* JADX INFO: renamed from: i */
    public static final HashMap<C18165d, C18163b> f2911i;

    /* JADX INFO: renamed from: j */
    public static final HashMap<C18165d, C18164c> f2912j;

    /* JADX INFO: renamed from: k */
    public static final HashMap<C18165d, C18164c> f2913k;

    /* JADX INFO: renamed from: l */
    public static final HashMap<C18163b, C18163b> f2914l;

    /* JADX INFO: renamed from: m */
    public static final HashMap<C18163b, C18163b> f2915m;

    /* JADX INFO: renamed from: n */
    public static final List<a> f2916n;

    /* JADX INFO: renamed from: Di.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C18163b f2917a;

        /* JADX INFO: renamed from: b */
        public final C18163b f2918b;

        /* JADX INFO: renamed from: c */
        public final C18163b f2919c;

        public a(C18163b c18163b, C18163b c18163b2, C18163b c18163b3) {
            this.f2917a = c18163b;
            this.f2918b = c18163b2;
            this.f2919c = c18163b3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f2917a, aVar.f2917a) && C19981l.m26521c(this.f2918b, aVar.f2918b) && C19981l.m26521c(this.f2919c, aVar.f2919c);
        }

        public final int hashCode() {
            return this.f2919c.hashCode() + ((this.f2918b.hashCode() + (this.f2917a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f2917a + ", kotlinReadOnly=" + this.f2918b + ", kotlinMutable=" + this.f2919c + ')';
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        AbstractC0649f.a aVar = AbstractC0649f.a.f2184c;
        sb2.append(aVar.f2182a);
        sb2.append('.');
        sb2.append(aVar.f2183b);
        f2903a = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        AbstractC0649f.b bVar = AbstractC0649f.b.f2185c;
        sb3.append(bVar.f2182a);
        sb3.append('.');
        sb3.append(bVar.f2183b);
        f2904b = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        AbstractC0649f.d dVar = AbstractC0649f.d.f2187c;
        sb4.append(dVar.f2182a);
        sb4.append('.');
        sb4.append(dVar.f2183b);
        f2905c = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        AbstractC0649f.c cVar = AbstractC0649f.c.f2186c;
        sb5.append(cVar.f2182a);
        sb5.append('.');
        sb5.append(cVar.f2183b);
        f2906d = sb5.toString();
        C18163b c18163bM24167b = C18163b.a.m24167b(new C18164c("kotlin.jvm.functions.FunctionN"));
        f2907e = c18163bM24167b;
        f2908f = c18163bM24167b.m24160a();
        f2909g = C18170i.f58443s;
        m1539d(Class.class);
        f2910h = new HashMap<>();
        f2911i = new HashMap<>();
        f2912j = new HashMap<>();
        f2913k = new HashMap<>();
        f2914l = new HashMap<>();
        f2915m = new HashMap<>();
        C18163b c18163bM24167b2 = C18163b.a.m24167b(C0428s.a.f1483B);
        C18164c c18164c = C0428s.a.f1491J;
        C18164c c18164c2 = c18163bM24167b2.f58402a;
        a aVar2 = new a(m1539d(Iterable.class), c18163bM24167b2, new C18163b(c18164c2, C18166e.m24179a(c18164c, c18164c2), false));
        C18163b c18163bM24167b3 = C18163b.a.m24167b(C0428s.a.f1482A);
        C18164c c18164c3 = C0428s.a.f1490I;
        C18164c c18164c4 = c18163bM24167b3.f58402a;
        a aVar3 = new a(m1539d(Iterator.class), c18163bM24167b3, new C18163b(c18164c4, C18166e.m24179a(c18164c3, c18164c4), false));
        C18163b c18163bM24167b4 = C18163b.a.m24167b(C0428s.a.f1484C);
        C18164c c18164c5 = C0428s.a.f1492K;
        C18164c c18164c6 = c18163bM24167b4.f58402a;
        a aVar4 = new a(m1539d(Collection.class), c18163bM24167b4, new C18163b(c18164c6, C18166e.m24179a(c18164c5, c18164c6), false));
        C18163b c18163bM24167b5 = C18163b.a.m24167b(C0428s.a.f1485D);
        C18164c c18164c7 = C0428s.a.f1493L;
        C18164c c18164c8 = c18163bM24167b5.f58402a;
        a aVar5 = new a(m1539d(List.class), c18163bM24167b5, new C18163b(c18164c8, C18166e.m24179a(c18164c7, c18164c8), false));
        C18163b c18163bM24167b6 = C18163b.a.m24167b(C0428s.a.f1487F);
        C18164c c18164c9 = C0428s.a.f1495N;
        C18164c c18164c10 = c18163bM24167b6.f58402a;
        a aVar6 = new a(m1539d(Set.class), c18163bM24167b6, new C18163b(c18164c10, C18166e.m24179a(c18164c9, c18164c10), false));
        C18163b c18163bM24167b7 = C18163b.a.m24167b(C0428s.a.f1486E);
        C18164c c18164c11 = C0428s.a.f1494M;
        C18164c c18164c12 = c18163bM24167b7.f58402a;
        a aVar7 = new a(m1539d(ListIterator.class), c18163bM24167b7, new C18163b(c18164c12, C18166e.m24179a(c18164c11, c18164c12), false));
        C18164c c18164c13 = C0428s.a.f1488G;
        C18163b c18163bM24167b8 = C18163b.a.m24167b(c18164c13);
        C18164c c18164c14 = C0428s.a.f1496O;
        C18164c c18164c15 = c18163bM24167b8.f58402a;
        a aVar8 = new a(m1539d(Map.class), c18163bM24167b8, new C18163b(c18164c15, C18166e.m24179a(c18164c14, c18164c15), false));
        C18163b c18163bM24162d = C18163b.a.m24167b(c18164c13).m24162d(C0428s.a.f1489H.f58406a.m24177f());
        C18164c c18164c16 = C0428s.a.f1497P;
        C18164c c18164c17 = c18163bM24162d.f58402a;
        List<a> listM14390t = C10076o.m14390t(aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, new a(m1539d(Map.Entry.class), c18163bM24162d, new C18163b(c18164c17, C18166e.m24179a(c18164c16, c18164c17), false)));
        f2916n = listM14390t;
        m1538c(Object.class, C0428s.a.f1508a);
        m1538c(String.class, C0428s.a.f1517f);
        m1538c(CharSequence.class, C0428s.a.f1516e);
        m1537b(Throwable.class, C0428s.a.f1522k);
        m1538c(Cloneable.class, C0428s.a.f1512c);
        m1538c(Number.class, C0428s.a.f1520i);
        m1537b(Comparable.class, C0428s.a.f1523l);
        m1538c(Enum.class, C0428s.a.f1521j);
        m1537b(Annotation.class, C0428s.a.f1530s);
        for (a aVar9 : listM14390t) {
            C18163b c18163b = aVar9.f2917a;
            C18163b c18163b2 = aVar9.f2918b;
            m1536a(c18163b, c18163b2);
            C18163b c18163b3 = aVar9.f2919c;
            f2911i.put(c18163b3.m24160a().f58406a, c18163b);
            f2914l.put(c18163b3, c18163b2);
            f2915m.put(c18163b2, c18163b3);
            C18164c c18164cM24160a = c18163b2.m24160a();
            C18164c c18164cM24160a2 = c18163b3.m24160a();
            f2912j.put(c18163b3.m24160a().f58406a, c18164cM24160a);
            f2913k.put(c18164cM24160a.f58406a, c18164cM24160a2);
        }
        for (EnumC20409c enumC20409c : EnumC20409c.values()) {
            C18164c c18164cM26907q = enumC20409c.m26907q();
            C19981l.m26524f(c18164cM26907q, "getWrapperFqName(...)");
            C18163b c18163b4 = new C18163b(c18164cM26907q.m24169b(), c18164cM26907q.f58406a.m24177f());
            EnumC0425p enumC0425pM26906p = enumC20409c.m26906p();
            C19981l.m26524f(enumC0425pM26906p, "getPrimitiveType(...)");
            C18164c c18164cM24168a = C0428s.f1476l.m24168a(enumC0425pM26906p.m796p());
            m1536a(c18163b4, new C18163b(c18164cM24168a.m24169b(), c18164cM24168a.f58406a.m24177f()));
        }
        for (C18163b c18163b5 : C0413d.f1439a) {
            C18164c c18164c18 = new C18164c("kotlin.jvm.internal." + c18163b5.m24164f().m24185e() + "CompanionObject");
            m1536a(new C18163b(c18164c18.m24169b(), c18164c18.f58406a.m24177f()), c18163b5.m24162d(C18169h.f58419b));
        }
        for (int i10 = 0; i10 < 23; i10++) {
            C18164c c18164c19 = new C18164c(C1357c.m2282a(i10, "kotlin.jvm.functions.Function"));
            m1536a(new C18163b(c18164c19.m24169b(), c18164c19.f58406a.m24177f()), new C18163b(C0428s.f1476l, C18167f.m24182o("Function" + i10)));
            f2911i.put(new C18164c(C0517c0.m955a(i10, f2904b, new StringBuilder())).f58406a, f2909g);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            AbstractC0649f.c cVar2 = AbstractC0649f.c.f2186c;
            f2911i.put(new C18164c((cVar2.f2182a + '.' + cVar2.f2183b) + i11).f58406a, f2909g);
        }
        f2911i.put(C0428s.a.f1510b.m24178g().f58406a, m1539d(Void.class));
    }

    /* JADX INFO: renamed from: a */
    public static void m1536a(C18163b c18163b, C18163b c18163b2) {
        f2910h.put(c18163b.m24160a().f58406a, c18163b2);
        f2911i.put(c18163b2.m24160a().f58406a, c18163b);
    }

    /* JADX INFO: renamed from: b */
    public static void m1537b(Class cls, C18164c topLevelFqName) {
        C18163b c18163bM1539d = m1539d(cls);
        C19981l.m26525g(topLevelFqName, "topLevelFqName");
        m1536a(c18163bM1539d, new C18163b(topLevelFqName.m24169b(), topLevelFqName.f58406a.m24177f()));
    }

    /* JADX INFO: renamed from: c */
    public static void m1538c(Class cls, C18165d c18165d) {
        m1537b(cls, c18165d.m24178g());
    }

    /* JADX INFO: renamed from: d */
    public static C18163b m1539d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return m1539d(declaringClass).m24162d(C18167f.m24182o(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        C19981l.m26524f(canonicalName, "getCanonicalName(...)");
        C18164c c18164c = new C18164c(canonicalName);
        return new C18163b(c18164c.m24169b(), c18164c.f58406a.m24177f());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m1540e(C18165d c18165d, String str) {
        Integer numM2967q;
        String str2 = c18165d.f58409a;
        if (C1732w.m2973E(str2, str, false)) {
            String strSubstring = str2.substring(str.length());
            C19981l.m26524f(strSubstring, "substring(...)");
            if (!C1708A.m2872c0(strSubstring, '0') && (numM2967q = C1731v.m2967q(strSubstring)) != null && numM2967q.intValue() >= 23) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static C18163b m1541f(C18165d kotlinFqName) {
        C19981l.m26525g(kotlinFqName, "kotlinFqName");
        if (m1540e(kotlinFqName, f2903a) || m1540e(kotlinFqName, f2905c)) {
            return f2907e;
        }
        return (m1540e(kotlinFqName, f2904b) || m1540e(kotlinFqName, f2906d)) ? f2909g : f2911i.get(kotlinFqName);
    }
}
