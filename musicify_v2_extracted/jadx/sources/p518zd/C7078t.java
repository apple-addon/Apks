package p518zd;

import Ad.k;
import Ad.n;
import Bd.e;
import com.fasterxml.jackson.core.f;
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
import p164hd.InterfaceC5015i;
import p164hd.p;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.u;
import p303od.v;
import p303od.w;
import p440vd.d;
import p478xd.g;
import p478xd.h;

/* JADX INFO: renamed from: zd.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7078t extends g<Map<?, ?>> implements h {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k f87425M = n.j();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final p.a f87426Q = p.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f87427H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f87428L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f87429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f87430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.g f87431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p303od.g f87432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l<Object> f87433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l<Object> f87434h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f87435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p498yd.l f87436k;
    public final Set<String> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f87437x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Object f87438y;

    /* JADX INFO: renamed from: zd.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87439a;

        static {
            int[] iArr = new int[p.a.values().length];
            f87439a = iArr;
            try {
                iArr[p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87439a[p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87439a[p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87439a[p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87439a[p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87439a[p.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C7078t(Set<String> set, p303od.g gVar, p303od.g gVar2, boolean z10, d dVar, l<?> lVar, l<?> lVar2) {
        super(0, Map.class);
        this.l = (set == null || set.isEmpty()) ? null : set;
        this.f87431e = gVar;
        this.f87432f = gVar2;
        this.f87430d = z10;
        this.f87435j = dVar;
        this.f87433g = lVar;
        this.f87434h = lVar2;
        this.f87436k = yd.l.b.f85235a;
        this.f87429c = null;
        this.f87437x = null;
        this.f87428L = false;
        this.f87438y = null;
        this.f87427H = false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046 A[RETURN] */
    public static C7078t r(Set<String> set, p303od.g gVar, boolean z10, d dVar, l<Object> lVar, l<Object> lVar2, Object obj) {
        p303od.g gVarL1;
        p303od.g gVar2;
        boolean z11;
        C7078t c7078t;
        if (gVar == null) {
            gVar2 = f87425M;
            gVarL1 = gVar2;
        } else {
            p303od.g gVarO1 = gVar.o1();
            gVarL1 = gVar.l1();
            gVar2 = gVarO1;
        }
        if (z10) {
            if (gVarL1.f67370b == Object.class) {
                z11 = false;
            }
            c7078t = new C7078t(set, gVar2, gVarL1, z11, dVar, lVar, lVar2);
            if (obj != null) {
                return c7078t;
            }
            Bd.g.r(C7078t.class, c7078t, "withFilterId");
            return new C7078t(c7078t, obj, false);
        }
        z10 = gVarL1 != null && Modifier.isFinal(gVarL1.f67370b.getModifiers());
        z11 = z10;
        c7078t = new C7078t(set, gVar2, gVarL1, z11, dVar, lVar, lVar2);
        if (obj != null) {
            return c7078t;
        }
        Bd.g.r(C7078t.class, c7078t, "withFilterId");
        return new C7078t(c7078t, obj, false);
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0131  */
    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        l<?> lVarX;
        l<Object> lVarX2;
        boolean zBooleanValue;
        Object objG;
        Boolean boolB;
        u uVar = wVar.f67407a;
        p303od.a aVarC = uVar.c();
        Object objA = null;
        p422ud.g gVarA = cVar == null ? null : cVar.a();
        if (gVarA != null) {
            Object objL = aVarC.l(gVarA);
            lVarX = objL != null ? wVar.x(gVarA, objL) : null;
            Object objC = aVarC.c(gVarA);
            lVarX2 = objC != null ? wVar.x(gVarA, objC) : null;
        } else {
            lVarX = null;
            lVarX2 = null;
        }
        if (lVarX2 == null) {
            lVarX2 = this.f87434h;
        }
        l<Object> lVarJ = U.j(wVar, cVar, lVarX2);
        p303od.g gVar = this.f87432f;
        if (lVarJ == null && this.f87430d && !gVar.y1()) {
            lVarJ = wVar.n(gVar, cVar);
        }
        l<Object> lVar = lVarJ;
        if (lVarX == null) {
            lVarX = this.f87433g;
        }
        l<?> lVarI = lVarX == null ? wVar.i(this.f87431e, cVar) : wVar.r(lVarX, cVar);
        boolean zT = false;
        boolean z10 = gVarA != null;
        Set<String> hashSet = this.l;
        if (z10) {
            hd.n.a aVarX = aVarC.x(gVarA);
            if (aVarX != null) {
                Set<String> set = aVarX.f59213c ? Collections.EMPTY_SET : aVarX.f59211a;
                if (set != null && !set.isEmpty()) {
                    hashSet = hashSet == null ? new HashSet<>() : new HashSet(hashSet);
                    Iterator<String> it = set.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next());
                    }
                }
            }
            zBooleanValue = Boolean.TRUE.equals(aVarC.G(gVarA));
        } else {
            zBooleanValue = false;
        }
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, Map.class);
        if (dVarK != null && (boolB = dVarK.b(InterfaceC5015i.a.WRITE_SORTED_MAP_ENTRIES)) != null) {
            zBooleanValue = boolB.booleanValue();
        }
        boolean z11 = zBooleanValue;
        Bd.g.r(C7078t.class, this, "withResolved");
        C7078t c7078t = new C7078t(this, cVar, lVarI, lVar, hashSet);
        if (z11 != c7078t.f87428L) {
            c7078t = new C7078t(c7078t, this.f87437x, z11);
        }
        if (cVar != null) {
            p422ud.g gVarA2 = cVar.a();
            if (gVarA2 != null && (objG = aVarC.g(gVarA2)) != null && c7078t.f87437x != objG) {
                Bd.g.r(C7078t.class, c7078t, "withFilterId");
                c7078t = new C7078t(c7078t, objG, c7078t.f87428L);
            }
            p.b bVarC = cVar.c(uVar, null);
            if (bVarC != null) {
                p.a aVar = p.a.USE_DEFAULTS;
                p.a aVar2 = bVarC.f59218b;
                if (aVar2 != aVar) {
                    int i10 = a.f87439a[aVar2.ordinal()];
                    if (i10 != 1) {
                        p.a aVar3 = f87426Q;
                        if (i10 != 2) {
                            if (i10 == 3) {
                                objA = aVar3;
                            } else if (i10 == 4) {
                                objA = wVar.s(bVarC.f59220d);
                                if (objA != null) {
                                    zT = wVar.t(objA);
                                }
                            } else if (i10 == 5) {
                            }
                        } else if (gVar.Y0()) {
                            objA = aVar3;
                        }
                        return c7078t.w(objA, zT);
                    }
                    objA = e.a(gVar);
                    if (objA != null && objA.getClass().isArray()) {
                        objA = Bd.c.j(objA);
                    }
                    zT = true;
                    return c7078t.w(objA, zT);
                }
            }
        }
        return c7078t;
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        Map map = (Map) obj;
        if (!map.isEmpty()) {
            boolean z10 = this.f87427H;
            Object obj2 = this.f87438y;
            if (obj2 != null || z10) {
                boolean z11 = f87426Q == obj2;
                l<Object> lVar = this.f87434h;
                if (lVar != null) {
                    for (Object obj3 : map.values()) {
                        if (obj3 == null) {
                            if (z10) {
                            }
                        } else if (z11) {
                            if (!lVar.d(obj3, wVar)) {
                            }
                        } else if (obj2 == null || !obj2.equals(map)) {
                        }
                    }
                } else {
                    for (Object obj4 : map.values()) {
                        if (obj4 != null) {
                            try {
                                l lVarP = p(obj4, wVar);
                                if (z11) {
                                    if (!lVarP.d(obj4, wVar)) {
                                    }
                                } else if (obj2 == null || !obj2.equals(map)) {
                                }
                            } catch (i unused) {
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
    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        Map mapQ = (Map) obj;
        fVar.l0(mapQ);
        if (!mapQ.isEmpty()) {
            if (this.f87428L) {
                mapQ = q(mapQ, fVar, wVar);
            } else {
                if (wVar.f67407a.j(v.ORDER_MAP_ENTRIES_BY_KEYS)) {
                    mapQ = q(mapQ, fVar, wVar);
                }
            }
            Object obj2 = this.f87437x;
            if (obj2 != null) {
                l(obj2, wVar);
                throw null;
            }
            Object obj3 = this.f87438y;
            if (obj3 != null || this.f87427H) {
                u(mapQ, fVar, wVar, obj3);
            } else {
                l<Object> lVar = this.f87434h;
                if (lVar != null) {
                    t(mapQ, fVar, wVar, lVar);
                } else {
                    s(mapQ, fVar, wVar);
                }
            }
        }
        fVar.m();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        Map mapQ = (Map) obj;
        fVar.h(mapQ);
        p264md.a aVarE = dVar.e(fVar, dVar.d(mapQ, com.fasterxml.jackson.core.k.START_OBJECT));
        if (!mapQ.isEmpty()) {
            if (this.f87428L) {
                mapQ = q(mapQ, fVar, wVar);
            } else {
                if (wVar.f67407a.j(v.ORDER_MAP_ENTRIES_BY_KEYS)) {
                    mapQ = q(mapQ, fVar, wVar);
                }
            }
            Object obj2 = this.f87437x;
            if (obj2 != null) {
                l(obj2, wVar);
                throw null;
            }
            Object obj3 = this.f87438y;
            if (obj3 != null || this.f87427H) {
                u(mapQ, fVar, wVar, obj3);
            } else {
                l<Object> lVar = this.f87434h;
                if (lVar != null) {
                    t(mapQ, fVar, wVar, lVar);
                } else {
                    s(mapQ, fVar, wVar);
                }
            }
        }
        dVar.f(fVar, aVarE);
    }

    @Override // p478xd.g
    public final g o(d dVar) {
        if (this.f87435j == dVar) {
            return this;
        }
        Bd.g.r(C7078t.class, this, "_withValueTypeSerializer");
        return new C7078t(this, dVar, this.f87438y, this.f87427H);
    }

    public final l p(Object obj, w wVar) throws i {
        Class<?> cls = obj.getClass();
        l<Object> lVarC = this.f87436k.c(cls);
        if (lVarC != null) {
            return lVarC;
        }
        p303od.g gVar = this.f87432f;
        boolean zT1 = gVar.t1();
        c cVar = this.f87429c;
        if (zT1) {
            p498yd.l lVar = this.f87436k;
            yd.l.d dVarA = lVar.a(wVar.a(cls, gVar), wVar, cVar);
            p498yd.l lVar2 = dVarA.f85238b;
            if (lVar != lVar2) {
                this.f87436k = lVar2;
            }
            return dVarA.f85237a;
        }
        p498yd.l lVar3 = this.f87436k;
        lVar3.getClass();
        l<Object> lVarM = wVar.m(cls, cVar);
        p498yd.l lVarB = lVar3.b(cls, lVarM);
        if (lVar3 != lVarB) {
            this.f87436k = lVarB;
        }
        return lVarM;
    }

    public final SortedMap q(Map map, f fVar, w wVar) throws IOException {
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
                p498yd.c cVar = wVar.f67413g;
                if (value == null) {
                    if (this.f87427H) {
                    }
                    try {
                        cVar.f(null, fVar, wVar);
                        throw null;
                    } catch (Exception e10) {
                        U.n(wVar, e10, value, "");
                        throw null;
                    }
                }
                l<Object> lVarP = this.f87434h;
                if (lVarP == null) {
                    lVarP = p(value, wVar);
                }
                p.a aVar = f87426Q;
                Object obj = this.f87438y;
                if (obj == aVar) {
                    if (lVarP.d(value, wVar)) {
                    }
                    cVar.f(null, fVar, wVar);
                    throw null;
                }
                if (obj != null && obj.equals(value)) {
                }
                cVar.f(null, fVar, wVar);
                throw null;
            }
            treeMap.put(key, entry.getValue());
        }
        return treeMap;
    }

    public final void s(Map<?, ?> map, f fVar, w wVar) throws IOException {
        Object key;
        if (this.f87435j != null) {
            v(map, fVar, wVar, null);
            return;
        }
        l<Object> lVar = this.f87433g;
        try {
            key = null;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                try {
                    Object value = entry.getValue();
                    key = entry.getKey();
                    if (key == null) {
                        wVar.f67413g.f(null, fVar, wVar);
                        throw null;
                    }
                    Set<String> set = this.l;
                    if (set == null || !set.contains(key)) {
                        lVar.f(key, fVar, wVar);
                        if (value == null) {
                            wVar.h(fVar);
                        } else {
                            l<Object> lVarP = this.f87434h;
                            if (lVarP == null) {
                                lVarP = p(value, wVar);
                            }
                            lVarP.f(value, fVar, wVar);
                        }
                    }
                } catch (Exception e10) {
                    e = e10;
                    U.n(wVar, e, map, String.valueOf(key));
                    throw null;
                }
            }
        } catch (Exception e11) {
            e = e11;
            key = null;
        }
    }

    public final void t(Map<?, ?> map, f fVar, w wVar, l<Object> lVar) throws IOException {
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Set<String> set = this.l;
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    wVar.f67413g.f(null, fVar, wVar);
                    throw null;
                }
                this.f87433g.f(key, fVar, wVar);
                Object value = entry.getValue();
                if (value == null) {
                    wVar.h(fVar);
                } else {
                    d dVar = this.f87435j;
                    if (dVar == null) {
                        try {
                            lVar.f(value, fVar, wVar);
                        } catch (Exception e10) {
                            U.n(wVar, e10, map, String.valueOf(key));
                            throw null;
                        }
                    } else {
                        lVar.g(value, fVar, wVar, dVar);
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
    public final void u(Map<?, ?> map, f fVar, w wVar, Object obj) throws IOException {
        l lVar;
        l<Object> lVarP;
        if (this.f87435j != null) {
            v(map, fVar, wVar, obj);
            return;
        }
        boolean z10 = f87426Q == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                lVar = wVar.f67413g;
            } else {
                Set<String> set = this.l;
                if (set == null || !set.contains(key)) {
                    lVar = this.f87433g;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                lVarP = this.f87434h;
                if (lVarP == null) {
                    lVarP = p(value, wVar);
                }
                if (z10) {
                    if (lVarP.d(value, wVar)) {
                        continue;
                    } else {
                        lVar.f(key, fVar, wVar);
                        lVarP.f(value, fVar, wVar);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    lVar.f(key, fVar, wVar);
                    lVarP.f(value, fVar, wVar);
                }
            } else if (this.f87427H) {
                continue;
            } else {
                lVarP = wVar.f67412f;
                try {
                    lVar.f(key, fVar, wVar);
                    lVarP.f(value, fVar, wVar);
                } catch (Exception e10) {
                    U.n(wVar, e10, map, String.valueOf(key));
                    throw null;
                }
            }
        }
    }

    public final void v(Map<?, ?> map, f fVar, w wVar, Object obj) throws IOException {
        l lVar;
        l<Object> lVarP;
        boolean z10 = f87426Q == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                lVar = wVar.f67413g;
            } else {
                Set<String> set = this.l;
                if (set == null || !set.contains(key)) {
                    lVar = this.f87433g;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                lVarP = this.f87434h;
                if (lVarP == null) {
                    lVarP = p(value, wVar);
                }
                if (z10) {
                    if (lVarP.d(value, wVar)) {
                        continue;
                    } else {
                        lVar.f(key, fVar, wVar);
                        lVarP.g(value, fVar, wVar, this.f87435j);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    lVar.f(key, fVar, wVar);
                    lVarP.g(value, fVar, wVar, this.f87435j);
                }
            } else if (this.f87427H) {
                continue;
            } else {
                lVarP = wVar.f67412f;
                lVar.f(key, fVar, wVar);
                try {
                    lVarP.g(value, fVar, wVar, this.f87435j);
                } catch (Exception e10) {
                    U.n(wVar, e10, map, String.valueOf(key));
                    throw null;
                }
            }
        }
    }

    public final C7078t w(Object obj, boolean z10) {
        if (obj == this.f87438y && z10 == this.f87427H) {
            return this;
        }
        Bd.g.r(C7078t.class, this, "withContentInclusion");
        return new C7078t(this, this.f87435j, obj, z10);
    }

    public C7078t(C7078t c7078t, Object obj, boolean z10) {
        super(0, Map.class);
        this.l = c7078t.l;
        this.f87431e = c7078t.f87431e;
        this.f87432f = c7078t.f87432f;
        this.f87430d = c7078t.f87430d;
        this.f87435j = c7078t.f87435j;
        this.f87433g = c7078t.f87433g;
        this.f87434h = c7078t.f87434h;
        this.f87436k = yd.l.b.f85235a;
        this.f87429c = c7078t.f87429c;
        this.f87437x = obj;
        this.f87428L = z10;
        this.f87438y = c7078t.f87438y;
        this.f87427H = c7078t.f87427H;
    }

    public C7078t(C7078t c7078t, c cVar, l<?> lVar, l<?> lVar2, Set<String> set) {
        super(0, Map.class);
        this.l = (set == null || set.isEmpty()) ? null : set;
        this.f87431e = c7078t.f87431e;
        this.f87432f = c7078t.f87432f;
        this.f87430d = c7078t.f87430d;
        this.f87435j = c7078t.f87435j;
        this.f87433g = lVar;
        this.f87434h = lVar2;
        this.f87436k = yd.l.b.f85235a;
        this.f87429c = cVar;
        this.f87437x = c7078t.f87437x;
        this.f87428L = c7078t.f87428L;
        this.f87438y = c7078t.f87438y;
        this.f87427H = c7078t.f87427H;
    }

    public C7078t(C7078t c7078t, d dVar, Object obj, boolean z10) {
        super(0, Map.class);
        this.l = c7078t.l;
        this.f87431e = c7078t.f87431e;
        this.f87432f = c7078t.f87432f;
        this.f87430d = c7078t.f87430d;
        this.f87435j = dVar;
        this.f87433g = c7078t.f87433g;
        this.f87434h = c7078t.f87434h;
        this.f87436k = c7078t.f87436k;
        this.f87429c = c7078t.f87429c;
        this.f87437x = c7078t.f87437x;
        this.f87428L = c7078t.f87428L;
        this.f87438y = obj;
        this.f87427H = z10;
    }
}
