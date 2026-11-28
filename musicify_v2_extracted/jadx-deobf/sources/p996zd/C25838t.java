package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import md.C20652a;
import p013Ad.C0125k;
import p013Ad.C0128n;
import p035Bd.C0354c;
import p035Bd.C0356e;
import p035Bd.C0358g;
import p674hd.InterfaceC18939i;
import p674hd.InterfaceC18944n;
import p674hd.InterfaceC18946p;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.C21203u;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p898ud.AbstractC23492g;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p954xd.InterfaceC25105h;
import p976yd.AbstractC25386l;
import p976yd.C25377c;

/* JADX INFO: renamed from: zd.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25838t extends AbstractC25104g<Map<?, ?>> implements InterfaceC25105h {

    /* JADX INFO: renamed from: M */
    public static final C0125k f89373M = C0128n.m301j();

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC18946p.a f89374Q = InterfaceC18946p.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: H */
    public final boolean f89375H;

    /* JADX INFO: renamed from: L */
    public final boolean f89376L;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21185c f89377c;

    /* JADX INFO: renamed from: d */
    public final boolean f89378d;

    /* JADX INFO: renamed from: e */
    public final AbstractC21189g f89379e;

    /* JADX INFO: renamed from: f */
    public final AbstractC21189g f89380f;

    /* JADX INFO: renamed from: g */
    public final AbstractC21194l<Object> f89381g;

    /* JADX INFO: renamed from: h */
    public final AbstractC21194l<Object> f89382h;

    /* JADX INFO: renamed from: j */
    public final AbstractC23742d f89383j;

    /* JADX INFO: renamed from: k */
    public AbstractC25386l f89384k;

    /* JADX INFO: renamed from: l */
    public final Set<String> f89385l;

    /* JADX INFO: renamed from: x */
    public final Object f89386x;

    /* JADX INFO: renamed from: y */
    public final Object f89387y;

    /* JADX INFO: renamed from: zd.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f89388a;

        static {
            int[] iArr = new int[InterfaceC18946p.a.values().length];
            f89388a = iArr;
            try {
                iArr[InterfaceC18946p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f89388a[InterfaceC18946p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f89388a[InterfaceC18946p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f89388a[InterfaceC18946p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f89388a[InterfaceC18946p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f89388a[InterfaceC18946p.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C25838t(Set<String> set, AbstractC21189g abstractC21189g, AbstractC21189g abstractC21189g2, boolean z10, AbstractC23742d abstractC23742d, AbstractC21194l<?> abstractC21194l, AbstractC21194l<?> abstractC21194l2) {
        super(0, Map.class);
        this.f89385l = (set == null || set.isEmpty()) ? null : set;
        this.f89379e = abstractC21189g;
        this.f89380f = abstractC21189g2;
        this.f89378d = z10;
        this.f89383j = abstractC23742d;
        this.f89381g = abstractC21194l;
        this.f89382h = abstractC21194l2;
        this.f89384k = AbstractC25386l.b.f87129a;
        this.f89377c = null;
        this.f89386x = null;
        this.f89376L = false;
        this.f89387y = null;
        this.f89375H = false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046 A[RETURN] */
    /* JADX INFO: renamed from: r */
    public static C25838t m32232r(Set<String> set, AbstractC21189g abstractC21189g, boolean z10, AbstractC23742d abstractC23742d, AbstractC21194l<Object> abstractC21194l, AbstractC21194l<Object> abstractC21194l2, Object obj) {
        AbstractC21189g abstractC21189gMo251l1;
        AbstractC21189g abstractC21189g2;
        boolean z11;
        C25838t c25838t;
        if (abstractC21189g == null) {
            abstractC21189g2 = f89373M;
            abstractC21189gMo251l1 = abstractC21189g2;
        } else {
            AbstractC21189g abstractC21189gMo270o1 = abstractC21189g.mo270o1();
            abstractC21189gMo251l1 = abstractC21189g.mo251l1();
            abstractC21189g2 = abstractC21189gMo270o1;
        }
        if (z10) {
            if (abstractC21189gMo251l1.f69047b == Object.class) {
                z11 = false;
            }
            c25838t = new C25838t(set, abstractC21189g2, abstractC21189gMo251l1, z11, abstractC23742d, abstractC21194l, abstractC21194l2);
            if (obj != null) {
                return c25838t;
            }
            C0358g.m594r(C25838t.class, c25838t, "withFilterId");
            return new C25838t(c25838t, obj, false);
        }
        z10 = abstractC21189gMo251l1 != null && Modifier.isFinal(abstractC21189gMo251l1.f69047b.getModifiers());
        z11 = z10;
        c25838t = new C25838t(set, abstractC21189g2, abstractC21189gMo251l1, z11, abstractC23742d, abstractC21194l, abstractC21194l2);
        if (obj != null) {
            return c25838t;
        }
        C0358g.m594r(C25838t.class, c25838t, "withFilterId");
        return new C25838t(c25838t, obj, false);
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0131  */
    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<?> abstractC21194lMo27984x;
        AbstractC21194l<Object> abstractC21194lMo27984x2;
        boolean zBooleanValue;
        Object objMo27911g;
        Boolean boolM25141b;
        C21203u c21203u = abstractC21205w.f69085a;
        AbstractC21183a abstractC21183aM29121c = c21203u.m29121c();
        Object objM572a = null;
        AbstractC23492g abstractC23492gMo27931a = interfaceC21185c == null ? null : interfaceC21185c.mo27931a();
        if (abstractC23492gMo27931a != null) {
            Object objMo27916l = abstractC21183aM29121c.mo27916l(abstractC23492gMo27931a);
            abstractC21194lMo27984x = objMo27916l != null ? abstractC21205w.mo27984x(abstractC23492gMo27931a, objMo27916l) : null;
            Object objMo27907c = abstractC21183aM29121c.mo27907c(abstractC23492gMo27931a);
            abstractC21194lMo27984x2 = objMo27907c != null ? abstractC21205w.mo27984x(abstractC23492gMo27931a, objMo27907c) : null;
        } else {
            abstractC21194lMo27984x = null;
            abstractC21194lMo27984x2 = null;
        }
        if (abstractC21194lMo27984x2 == null) {
            abstractC21194lMo27984x2 = this.f89382h;
        }
        AbstractC21194l<Object> abstractC21194lM32209j = AbstractC25813U.m32209j(abstractC21205w, interfaceC21185c, abstractC21194lMo27984x2);
        AbstractC21189g abstractC21189g = this.f89380f;
        if (abstractC21194lM32209j == null && this.f89378d && !abstractC21189g.m27940y1()) {
            abstractC21194lM32209j = abstractC21205w.m27974n(abstractC21189g, interfaceC21185c);
        }
        AbstractC21194l<Object> abstractC21194l = abstractC21194lM32209j;
        if (abstractC21194lMo27984x == null) {
            abstractC21194lMo27984x = this.f89381g;
        }
        AbstractC21194l<?> abstractC21194lM27969i = abstractC21194lMo27984x == null ? abstractC21205w.m27969i(this.f89379e, interfaceC21185c) : abstractC21205w.m27978r(abstractC21194lMo27984x, interfaceC21185c);
        boolean zMo27980t = false;
        boolean z10 = abstractC23492gMo27931a != null;
        Set<String> hashSet = this.f89385l;
        if (z10) {
            InterfaceC18944n.a aVarMo27928x = abstractC21183aM29121c.mo27928x(abstractC23492gMo27931a);
            if (aVarMo27928x != null) {
                Set<String> set = aVarMo27928x.f60773c ? Collections.EMPTY_SET : aVarMo27928x.f60771a;
                if (set != null && !set.isEmpty()) {
                    hashSet = hashSet == null ? new HashSet<>() : new HashSet(hashSet);
                    Iterator<String> it = set.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next());
                    }
                }
            }
            zBooleanValue = Boolean.TRUE.equals(abstractC21183aM29121c.mo27883G(abstractC23492gMo27931a));
        } else {
            zBooleanValue = false;
        }
        InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, Map.class);
        if (dVarM32210k != null && (boolM25141b = dVarM32210k.m25141b(InterfaceC18939i.a.WRITE_SORTED_MAP_ENTRIES)) != null) {
            zBooleanValue = boolM25141b.booleanValue();
        }
        boolean z11 = zBooleanValue;
        C0358g.m594r(C25838t.class, this, "withResolved");
        C25838t c25838t = new C25838t(this, interfaceC21185c, abstractC21194lM27969i, abstractC21194l, hashSet);
        if (z11 != c25838t.f89376L) {
            c25838t = new C25838t(c25838t, this.f89386x, z11);
        }
        if (interfaceC21185c != null) {
            AbstractC23492g abstractC23492gMo27931a2 = interfaceC21185c.mo27931a();
            if (abstractC23492gMo27931a2 != null && (objMo27911g = abstractC21183aM29121c.mo27911g(abstractC23492gMo27931a2)) != null && c25838t.f89386x != objMo27911g) {
                C0358g.m594r(C25838t.class, c25838t, "withFilterId");
                c25838t = new C25838t(c25838t, objMo27911g, c25838t.f89376L);
            }
            InterfaceC18946p.b bVarMo27933c = interfaceC21185c.mo27933c(c21203u, null);
            if (bVarMo27933c != null) {
                InterfaceC18946p.a aVar = InterfaceC18946p.a.USE_DEFAULTS;
                InterfaceC18946p.a aVar2 = bVarMo27933c.f60778b;
                if (aVar2 != aVar) {
                    int i10 = a.f89388a[aVar2.ordinal()];
                    if (i10 != 1) {
                        InterfaceC18946p.a aVar3 = f89374Q;
                        if (i10 != 2) {
                            if (i10 == 3) {
                                objM572a = aVar3;
                            } else if (i10 == 4) {
                                objM572a = abstractC21205w.mo27979s(bVarMo27933c.f60780d);
                                if (objM572a != null) {
                                    zMo27980t = abstractC21205w.mo27980t(objM572a);
                                }
                            } else if (i10 == 5) {
                            }
                        } else if (abstractC21189g.mo279Y0()) {
                            objM572a = aVar3;
                        }
                        return c25838t.m32239w(objM572a, zMo27980t);
                    }
                    objM572a = C0356e.m572a(abstractC21189g);
                    if (objM572a != null && objM572a.getClass().isArray()) {
                        objM572a = C0354c.m566j(objM572a);
                    }
                    zMo27980t = true;
                    return c25838t.m32239w(objM572a, zMo27980t);
                }
            }
        }
        return c25838t;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        Map map = (Map) obj;
        if (!map.isEmpty()) {
            boolean z10 = this.f89375H;
            Object obj2 = this.f89387y;
            if (obj2 != null || z10) {
                boolean z11 = f89374Q == obj2;
                AbstractC21194l<Object> abstractC21194l = this.f89382h;
                if (abstractC21194l != null) {
                    for (Object obj3 : map.values()) {
                        if (obj3 == null) {
                            if (z10) {
                            }
                        } else if (z11) {
                            if (!abstractC21194l.mo27945d(obj3, abstractC21205w)) {
                            }
                        } else if (obj2 == null || !obj2.equals(map)) {
                        }
                    }
                } else {
                    for (Object obj4 : map.values()) {
                        if (obj4 != null) {
                            try {
                                AbstractC21194l abstractC21194lM32233p = m32233p(obj4, abstractC21205w);
                                if (z11) {
                                    if (!abstractC21194lM32233p.mo27945d(obj4, abstractC21205w)) {
                                    }
                                } else if (obj2 == null || !obj2.equals(map)) {
                                }
                            } catch (C21191i unused) {
                            }
                        } else if (z10) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Map mapM32234q = (Map) obj;
        abstractC16302f.mo633l0(mapM32234q);
        if (!mapM32234q.isEmpty()) {
            if (this.f89376L) {
                mapM32234q = m32234q(mapM32234q, abstractC16302f, abstractC21205w);
            } else {
                if (abstractC21205w.f69085a.m27962j(EnumC21204v.ORDER_MAP_ENTRIES_BY_KEYS)) {
                    mapM32234q = m32234q(mapM32234q, abstractC16302f, abstractC21205w);
                }
            }
            Object obj2 = this.f89386x;
            if (obj2 != null) {
                m32213l(obj2, abstractC21205w);
                throw null;
            }
            Object obj3 = this.f89387y;
            if (obj3 != null || this.f89375H) {
                m32237u(mapM32234q, abstractC16302f, abstractC21205w, obj3);
            } else {
                AbstractC21194l<Object> abstractC21194l = this.f89382h;
                if (abstractC21194l != null) {
                    m32236t(mapM32234q, abstractC16302f, abstractC21205w, abstractC21194l);
                } else {
                    m32235s(mapM32234q, abstractC16302f, abstractC21205w);
                }
            }
        }
        abstractC16302f.mo634m();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        Map mapM32234q = (Map) obj;
        abstractC16302f.mo20139h(mapM32234q);
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(mapM32234q, EnumC16307k.START_OBJECT));
        if (!mapM32234q.isEmpty()) {
            if (this.f89376L) {
                mapM32234q = m32234q(mapM32234q, abstractC16302f, abstractC21205w);
            } else {
                if (abstractC21205w.f69085a.m27962j(EnumC21204v.ORDER_MAP_ENTRIES_BY_KEYS)) {
                    mapM32234q = m32234q(mapM32234q, abstractC16302f, abstractC21205w);
                }
            }
            Object obj2 = this.f89386x;
            if (obj2 != null) {
                m32213l(obj2, abstractC21205w);
                throw null;
            }
            Object obj3 = this.f89387y;
            if (obj3 != null || this.f89375H) {
                m32237u(mapM32234q, abstractC16302f, abstractC21205w, obj3);
            } else {
                AbstractC21194l<Object> abstractC21194l = this.f89382h;
                if (abstractC21194l != null) {
                    m32236t(mapM32234q, abstractC16302f, abstractC21205w, abstractC21194l);
                } else {
                    m32235s(mapM32234q, abstractC16302f, abstractC21205w);
                }
            }
        }
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g mo31214o(AbstractC23742d abstractC23742d) {
        if (this.f89383j == abstractC23742d) {
            return this;
        }
        C0358g.m594r(C25838t.class, this, "_withValueTypeSerializer");
        return new C25838t(this, abstractC23742d, this.f89387y, this.f89375H);
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC21194l m32233p(Object obj, AbstractC21205w abstractC21205w) throws C21191i {
        Class<?> cls = obj.getClass();
        AbstractC21194l<Object> abstractC21194lMo31403c = this.f89384k.mo31403c(cls);
        if (abstractC21194lMo31403c != null) {
            return abstractC21194lMo31403c;
        }
        AbstractC21189g abstractC21189g = this.f89380f;
        boolean zMo253t1 = abstractC21189g.mo253t1();
        InterfaceC21185c interfaceC21185c = this.f89377c;
        if (zMo253t1) {
            AbstractC25386l abstractC25386l = this.f89384k;
            AbstractC25386l.d dVarM31401a = abstractC25386l.m31401a(abstractC21205w.m27934a(cls, abstractC21189g), abstractC21205w, interfaceC21185c);
            AbstractC25386l abstractC25386l2 = dVarM31401a.f87132b;
            if (abstractC25386l != abstractC25386l2) {
                this.f89384k = abstractC25386l2;
            }
            return dVarM31401a.f87131a;
        }
        AbstractC25386l abstractC25386l3 = this.f89384k;
        abstractC25386l3.getClass();
        AbstractC21194l<Object> abstractC21194lM27973m = abstractC21205w.m27973m(cls, interfaceC21185c);
        AbstractC25386l abstractC25386lMo31402b = abstractC25386l3.mo31402b(cls, abstractC21194lM27973m);
        if (abstractC25386l3 != abstractC25386lMo31402b) {
            this.f89384k = abstractC25386lMo31402b;
        }
        return abstractC21194lM27973m;
    }

    /* JADX INFO: renamed from: q */
    public final SortedMap m32234q(Map map, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        if (map instanceof SortedMap) {
            return (SortedMap) map;
        }
        if (!(map instanceof HashMap) || !map.containsKey(null)) {
            return new TreeMap(map);
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                Object value = entry.getValue();
                C25377c c25377c = abstractC21205w.f69091g;
                if (value == null) {
                    if (this.f89375H) {
                    }
                    try {
                        c25377c.mo27947f(null, abstractC16302f, abstractC21205w);
                        throw null;
                    } catch (Exception e10) {
                        AbstractC25813U.m32212n(abstractC21205w, e10, value, "");
                        throw null;
                    }
                }
                AbstractC21194l<Object> abstractC21194lM32233p = this.f89382h;
                if (abstractC21194lM32233p == null) {
                    abstractC21194lM32233p = m32233p(value, abstractC21205w);
                }
                InterfaceC18946p.a aVar = f89374Q;
                Object obj = this.f89387y;
                if (obj == aVar) {
                    if (abstractC21194lM32233p.mo27945d(value, abstractC21205w)) {
                    }
                    c25377c.mo27947f(null, abstractC16302f, abstractC21205w);
                    throw null;
                }
                if (obj != null && obj.equals(value)) {
                }
                c25377c.mo27947f(null, abstractC16302f, abstractC21205w);
                throw null;
            }
            treeMap.put(key, entry.getValue());
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: s */
    public final void m32235s(Map<?, ?> map, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Object key;
        if (this.f89383j != null) {
            m32238v(map, abstractC16302f, abstractC21205w, null);
            return;
        }
        AbstractC21194l<Object> abstractC21194l = this.f89381g;
        try {
            key = null;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                try {
                    Object value = entry.getValue();
                    key = entry.getKey();
                    if (key == null) {
                        abstractC21205w.f69091g.mo27947f(null, abstractC16302f, abstractC21205w);
                        throw null;
                    }
                    Set<String> set = this.f89385l;
                    if (set == null || !set.contains(key)) {
                        abstractC21194l.mo27947f(key, abstractC16302f, abstractC21205w);
                        if (value == null) {
                            abstractC21205w.m27968h(abstractC16302f);
                        } else {
                            AbstractC21194l<Object> abstractC21194lM32233p = this.f89382h;
                            if (abstractC21194lM32233p == null) {
                                abstractC21194lM32233p = m32233p(value, abstractC21205w);
                            }
                            abstractC21194lM32233p.mo27947f(value, abstractC16302f, abstractC21205w);
                        }
                    }
                } catch (Exception e10) {
                    e = e10;
                    AbstractC25813U.m32212n(abstractC21205w, e, map, String.valueOf(key));
                    throw null;
                }
            }
        } catch (Exception e11) {
            e = e11;
            key = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m32236t(Map<?, ?> map, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC21194l<Object> abstractC21194l) throws IOException {
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Set<String> set = this.f89385l;
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    abstractC21205w.f69091g.mo27947f(null, abstractC16302f, abstractC21205w);
                    throw null;
                }
                this.f89381g.mo27947f(key, abstractC16302f, abstractC21205w);
                Object value = entry.getValue();
                if (value == null) {
                    abstractC21205w.m27968h(abstractC16302f);
                } else {
                    AbstractC23742d abstractC23742d = this.f89383j;
                    if (abstractC23742d == null) {
                        try {
                            abstractC21194l.mo27947f(value, abstractC16302f, abstractC21205w);
                        } catch (Exception e10) {
                            AbstractC25813U.m32212n(abstractC21205w, e10, map, String.valueOf(key));
                            throw null;
                        }
                    } else {
                        abstractC21194l.mo27948g(value, abstractC16302f, abstractC21205w, abstractC23742d);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0061 A[EXC_TOP_SPLITTER, PHI: r5
      0x0061: PHI (r5v2 od.l<java.lang.Object>) = 
      (r5v1 od.l<java.lang.Object>)
      (r5v4 od.l<java.lang.Object>)
      (r5v4 od.l<java.lang.Object>)
      (r5v4 od.l<java.lang.Object>)
     binds: [B:27:0x0044, B:33:0x0055, B:35:0x0058, B:37:0x005e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    public final void m32237u(Map<?, ?> map, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, Object obj) throws IOException {
        AbstractC21194l abstractC21194l;
        AbstractC21194l<Object> abstractC21194lM32233p;
        if (this.f89383j != null) {
            m32238v(map, abstractC16302f, abstractC21205w, obj);
            return;
        }
        boolean z10 = f89374Q == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                abstractC21194l = abstractC21205w.f69091g;
            } else {
                Set<String> set = this.f89385l;
                if (set == null || !set.contains(key)) {
                    abstractC21194l = this.f89381g;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                abstractC21194lM32233p = this.f89382h;
                if (abstractC21194lM32233p == null) {
                    abstractC21194lM32233p = m32233p(value, abstractC21205w);
                }
                if (z10) {
                    if (abstractC21194lM32233p.mo27945d(value, abstractC21205w)) {
                        continue;
                    } else {
                        abstractC21194l.mo27947f(key, abstractC16302f, abstractC21205w);
                        abstractC21194lM32233p.mo27947f(value, abstractC16302f, abstractC21205w);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    abstractC21194l.mo27947f(key, abstractC16302f, abstractC21205w);
                    abstractC21194lM32233p.mo27947f(value, abstractC16302f, abstractC21205w);
                }
            } else if (this.f89375H) {
                continue;
            } else {
                abstractC21194lM32233p = abstractC21205w.f69090f;
                try {
                    abstractC21194l.mo27947f(key, abstractC16302f, abstractC21205w);
                    abstractC21194lM32233p.mo27947f(value, abstractC16302f, abstractC21205w);
                } catch (Exception e10) {
                    AbstractC25813U.m32212n(abstractC21205w, e10, map, String.valueOf(key));
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m32238v(Map<?, ?> map, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, Object obj) throws IOException {
        AbstractC21194l abstractC21194l;
        AbstractC21194l<Object> abstractC21194lM32233p;
        boolean z10 = f89374Q == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                abstractC21194l = abstractC21205w.f69091g;
            } else {
                Set<String> set = this.f89385l;
                if (set == null || !set.contains(key)) {
                    abstractC21194l = this.f89381g;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                abstractC21194lM32233p = this.f89382h;
                if (abstractC21194lM32233p == null) {
                    abstractC21194lM32233p = m32233p(value, abstractC21205w);
                }
                if (z10) {
                    if (abstractC21194lM32233p.mo27945d(value, abstractC21205w)) {
                        continue;
                    } else {
                        abstractC21194l.mo27947f(key, abstractC16302f, abstractC21205w);
                        abstractC21194lM32233p.mo27948g(value, abstractC16302f, abstractC21205w, this.f89383j);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    abstractC21194l.mo27947f(key, abstractC16302f, abstractC21205w);
                    abstractC21194lM32233p.mo27948g(value, abstractC16302f, abstractC21205w, this.f89383j);
                }
            } else if (this.f89375H) {
                continue;
            } else {
                abstractC21194lM32233p = abstractC21205w.f69090f;
                abstractC21194l.mo27947f(key, abstractC16302f, abstractC21205w);
                try {
                    abstractC21194lM32233p.mo27948g(value, abstractC16302f, abstractC21205w, this.f89383j);
                } catch (Exception e10) {
                    AbstractC25813U.m32212n(abstractC21205w, e10, map, String.valueOf(key));
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final C25838t m32239w(Object obj, boolean z10) {
        if (obj == this.f89387y && z10 == this.f89375H) {
            return this;
        }
        C0358g.m594r(C25838t.class, this, "withContentInclusion");
        return new C25838t(this, this.f89383j, obj, z10);
    }

    public C25838t(C25838t c25838t, Object obj, boolean z10) {
        super(0, Map.class);
        this.f89385l = c25838t.f89385l;
        this.f89379e = c25838t.f89379e;
        this.f89380f = c25838t.f89380f;
        this.f89378d = c25838t.f89378d;
        this.f89383j = c25838t.f89383j;
        this.f89381g = c25838t.f89381g;
        this.f89382h = c25838t.f89382h;
        this.f89384k = AbstractC25386l.b.f87129a;
        this.f89377c = c25838t.f89377c;
        this.f89386x = obj;
        this.f89376L = z10;
        this.f89387y = c25838t.f89387y;
        this.f89375H = c25838t.f89375H;
    }

    public C25838t(C25838t c25838t, InterfaceC21185c interfaceC21185c, AbstractC21194l<?> abstractC21194l, AbstractC21194l<?> abstractC21194l2, Set<String> set) {
        super(0, Map.class);
        this.f89385l = (set == null || set.isEmpty()) ? null : set;
        this.f89379e = c25838t.f89379e;
        this.f89380f = c25838t.f89380f;
        this.f89378d = c25838t.f89378d;
        this.f89383j = c25838t.f89383j;
        this.f89381g = abstractC21194l;
        this.f89382h = abstractC21194l2;
        this.f89384k = AbstractC25386l.b.f87129a;
        this.f89377c = interfaceC21185c;
        this.f89386x = c25838t.f89386x;
        this.f89376L = c25838t.f89376L;
        this.f89387y = c25838t.f89387y;
        this.f89375H = c25838t.f89375H;
    }

    public C25838t(C25838t c25838t, AbstractC23742d abstractC23742d, Object obj, boolean z10) {
        super(0, Map.class);
        this.f89385l = c25838t.f89385l;
        this.f89379e = c25838t.f89379e;
        this.f89380f = c25838t.f89380f;
        this.f89378d = c25838t.f89378d;
        this.f89383j = abstractC23742d;
        this.f89381g = c25838t.f89381g;
        this.f89382h = c25838t.f89382h;
        this.f89384k = c25838t.f89384k;
        this.f89377c = c25838t.f89377c;
        this.f89386x = c25838t.f89386x;
        this.f89376L = c25838t.f89376L;
        this.f89387y = obj;
        this.f89375H = z10;
    }
}
