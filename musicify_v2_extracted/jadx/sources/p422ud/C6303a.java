package p422ud;

import Ad.m;
import Ad.n;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p082de.AbstractC4927f;
import p303od.a;
import p303od.g;
import p342qd.f;

/* JADX INFO: renamed from: ud.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6303a extends AbstractC4927f implements D {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C0838a f76734L;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public transient Boolean f76735H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f76736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f76737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f76738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<g> f76739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f76740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f76741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f76742h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Class<?> f76743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bd.a f76744k;
    public C0838a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j f76745x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List<C6307e> f76746y;

    /* JADX INFO: renamed from: ud.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0838a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C6305c f76747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<C6305c> f76748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<h> f76749c;

        public C0838a(C6305c c6305c, List<C6305c> list, List<h> list2) {
            this.f76747a = c6305c;
            this.f76748b = list;
            this.f76749c = list2;
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        f76734L = new C0838a(null, list, list);
    }

    public C6303a(Class<?> cls) {
        super(false, 27);
        this.f76736b = null;
        this.f76737c = cls;
        this.f76739e = Collections.EMPTY_LIST;
        this.f76743j = null;
        this.f76744k = m.f76787a;
        this.f76738d = m.f439g;
        this.f76740f = null;
        this.f76742h = null;
        this.f76741g = null;
    }

    @Override // p422ud.D
    public final g J(Type type) {
        return this.f76741g.b(null, type, this.f76738d);
    }

    @Override // p082de.AbstractC4927f
    public final <A extends Annotation> A P0(Class<A> cls) {
        return (A) this.f76744k.a(cls);
    }

    @Override // p082de.AbstractC4927f
    public final Class<?> T0() {
        return this.f76737c;
    }

    @Override // p082de.AbstractC4927f
    public final g V0() {
        return this.f76736b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return Bd.g.k(C6303a.class, obj) && ((C6303a) obj).f76737c == this.f76737c;
    }

    @Override // p082de.AbstractC4927f
    public final String getName() {
        return this.f76737c.getName();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01af  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01da  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:131:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01ea A[EDGE_INSN: B:132:0x01ea->B:116:0x01ea BREAK  A[LOOP:2: B:111:0x01d6->B:134:0x01d6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0202 A[EDGE_INSN: B:137:0x0202->B:122:0x0202 BREAK  A[LOOP:3: B:117:0x01ee->B:139:0x01ee], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:67:0x011e  */
    /* JADX WARN: Code duplicated, block: B:70:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    /* JADX WARN: Code duplicated, block: B:76:0x013e  */
    /* JADX WARN: Code duplicated, block: B:78:0x014a A[LOOP:4: B:77:0x0148->B:78:0x014a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0153  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x016b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0170 A[LOOP:6: B:87:0x016e->B:88:0x0170, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0188  */
    /* JADX WARN: Code duplicated, block: B:94:0x019e A[LOOP:7: B:90:0x0186->B:94:0x019e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a7  */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0153, please report this as an issue */
    public final C0838a h1() {
        Bd.g.a aVar;
        ArrayList arrayList;
        int i10;
        List list;
        Class<?> cls;
        Class<?> cls2;
        ArrayList arrayList2;
        int i11;
        int size;
        ArrayList arrayList3;
        int i12;
        int i13;
        List list2;
        t[] tVarArr;
        int i14;
        t tVar;
        int i15;
        int i16;
        a aVar2;
        C6305c c6305c;
        int size2;
        int size3;
        C0838a c0838a = this.l;
        if (c0838a == null) {
            g gVar = this.f76736b;
            if (gVar == null) {
                c0838a = f76734L;
            } else {
                C6306d c6306d = new C6306d(this.f76740f, this);
                Class<?> cls3 = gVar.f67370b;
                Bd.g.a aVar3 = null;
                if (cls3.isEnum()) {
                    aVar = null;
                    arrayList = null;
                } else {
                    aVar = null;
                    arrayList = null;
                    for (Bd.g.a aVar4 : Bd.g.i(cls3)) {
                        if (!aVar4.f1248a.isSynthetic()) {
                            int length = aVar4.f1250c;
                            if (length < 0) {
                                length = aVar4.f1248a.getParameterTypes().length;
                                aVar4.f1250c = length;
                            }
                            if (length == 0) {
                                aVar = aVar4;
                            } else {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(aVar4);
                            }
                        }
                    }
                }
                Class<?> cls4 = this.f76743j;
                if (arrayList == null) {
                    list = Collections.EMPTY_LIST;
                    if (aVar == null) {
                        cls = cls3;
                    } else {
                        i10 = 0;
                    }
                    arrayList2 = null;
                    for (Method method : Bd.g.h(cls)) {
                        if (Modifier.isStatic(method.getModifiers())) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(method);
                        }
                    }
                    if (arrayList2 == null) {
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        size = arrayList2.size();
                        arrayList3 = new ArrayList(size);
                        for (i12 = 0; i12 < size; i12++) {
                            arrayList3.add(null);
                        }
                        if (cls4 != null) {
                            tVarArr = null;
                            for (Method method2 : cls4.getDeclaredMethods()) {
                                if (Modifier.isStatic(method2.getModifiers())) {
                                    if (tVarArr == null) {
                                        tVarArr = new t[size];
                                        for (i16 = 0; i16 < size; i16++) {
                                            tVarArr[i16] = new t((Method) arrayList2.get(i16));
                                        }
                                    }
                                    tVar = new t(method2);
                                    for (i15 = 0; i15 < size; i15++) {
                                        if (tVar.equals(tVarArr[i15])) {
                                            arrayList3.set(i15, c6306d.h((Method) arrayList2.get(i15), method2));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        for (i13 = 0; i13 < size; i13++) {
                            if (((h) arrayList3.get(i13)) == null) {
                                arrayList3.set(i13, c6306d.h((Method) arrayList2.get(i13), null));
                            }
                        }
                        list2 = arrayList3;
                    }
                    aVar2 = c6306d.f76815a;
                    if (aVar2 != null) {
                        c6305c = c6306d.f76760e;
                        if (c6305c != null && aVar2.V(c6305c)) {
                            c6306d.f76760e = null;
                        }
                        size2 = list.size();
                        while (true) {
                            size2--;
                            if (size2 >= 0) {
                                break;
                            }
                            if (aVar2.V((g) list.get(size2))) {
                                list.remove(size2);
                            }
                        }
                        size3 = list2.size();
                        while (true) {
                            size3--;
                            if (size3 >= 0) {
                                break;
                            }
                            if (aVar2.V((g) list2.get(size3))) {
                                list2.remove(size3);
                            }
                        }
                    }
                    c0838a = new C0838a(c6306d.f76760e, list, list2);
                } else {
                    int size4 = arrayList.size();
                    ArrayList arrayList4 = new ArrayList(size4);
                    for (int i17 = 0; i17 < size4; i17++) {
                        arrayList4.add(null);
                    }
                    i10 = size4;
                    list = arrayList4;
                }
                if (cls4 != null) {
                    Bd.g.a[] aVarArrI = Bd.g.i(cls4);
                    int length2 = aVarArrI.length;
                    t[] tVarArr2 = null;
                    int i18 = 0;
                    while (i18 < length2) {
                        Bd.g.a aVar5 = aVarArrI[i18];
                        int length3 = aVar5.f1250c;
                        Constructor<?> constructor = aVar5.f1248a;
                        if (length3 < 0) {
                            length3 = constructor.getParameterTypes().length;
                            aVar5.f1250c = length3;
                        }
                        if (length3 == 0) {
                            if (aVar != null) {
                                c6306d.f76760e = c6306d.g(aVar, aVar5);
                                cls2 = cls3;
                                aVar = aVar3;
                            } else {
                                cls2 = cls3;
                            }
                        } else if (arrayList != null) {
                            if (tVarArr2 == null) {
                                tVarArr2 = new t[i10];
                                int i19 = 0;
                                while (i19 < i10) {
                                    tVarArr2[i19] = new t(((Bd.g.a) arrayList.get(i19)).f1248a);
                                    i19++;
                                    cls3 = cls3;
                                }
                            }
                            cls2 = cls3;
                            t tVar2 = new t(constructor);
                            for (int i20 = 0; i20 < i10; i20++) {
                                if (tVar2.equals(tVarArr2[i20])) {
                                    list.set(i20, c6306d.i((Bd.g.a) arrayList.get(i20), aVar5));
                                    break;
                                }
                            }
                        } else {
                            cls2 = cls3;
                        }
                        i18++;
                        cls3 = cls2;
                        aVar3 = null;
                    }
                }
                cls = cls3;
                Bd.g.a aVar6 = null;
                if (aVar != null) {
                    c6306d.f76760e = c6306d.g(aVar, null);
                }
                int i21 = 0;
                while (i21 < i10) {
                    if (((C6305c) list.get(i21)) == null) {
                        list.set(i21, c6306d.i((Bd.g.a) arrayList.get(i21), aVar6));
                    }
                    i21++;
                    aVar6 = null;
                }
                arrayList2 = null;
                while (i11 < r4) {
                    if (Modifier.isStatic(method.getModifiers())) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(method);
                    }
                }
                if (arrayList2 == null) {
                    list2 = Collections.EMPTY_LIST;
                } else {
                    size = arrayList2.size();
                    arrayList3 = new ArrayList(size);
                    while (i12 < size) {
                        arrayList3.add(null);
                    }
                    if (cls4 != null) {
                        tVarArr = null;
                        while (i14 < r7) {
                            if (Modifier.isStatic(method2.getModifiers())) {
                                if (tVarArr == null) {
                                    tVarArr = new t[size];
                                    while (i16 < size) {
                                        tVarArr[i16] = new t((Method) arrayList2.get(i16));
                                    }
                                }
                                tVar = new t(method2);
                                while (i15 < size) {
                                    if (tVar.equals(tVarArr[i15])) {
                                        arrayList3.set(i15, c6306d.h((Method) arrayList2.get(i15), method2));
                                        break;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    while (i13 < size) {
                        if (((h) arrayList3.get(i13)) == null) {
                            arrayList3.set(i13, c6306d.h((Method) arrayList2.get(i13), null));
                        }
                    }
                    list2 = arrayList3;
                }
                aVar2 = c6306d.f76815a;
                if (aVar2 != null) {
                    c6305c = c6306d.f76760e;
                    if (c6305c != null) {
                        c6306d.f76760e = null;
                    }
                    size2 = list.size();
                    while (true) {
                        size2--;
                        if (size2 >= 0) {
                            break;
                            break;
                        }
                        if (aVar2.V((g) list.get(size2))) {
                            list.remove(size2);
                        }
                    }
                    size3 = list2.size();
                    while (true) {
                        size3--;
                        if (size3 >= 0) {
                            break;
                            break;
                        }
                        if (aVar2.V((g) list2.get(size3))) {
                            list2.remove(size3);
                        }
                    }
                }
                c0838a = new C0838a(c6306d.f76760e, list, list2);
            }
            this.l = c0838a;
        }
        return c0838a;
    }

    public final int hashCode() {
        return this.f76737c.getName().hashCode();
    }

    public final List i1() {
        List<C6307e> list;
        List<C6307e> list2 = this.f76746y;
        if (list2 != null) {
            return list2;
        }
        g gVar = this.f76736b;
        if (gVar == null) {
            list = Collections.EMPTY_LIST;
        } else {
            Map mapE = new C6308f(this.f76740f, this.f76741g, this.f76742h).e(this, gVar);
            if (mapE == null) {
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList = new ArrayList(mapE.size());
                for (C6308f.a aVar : mapE.values()) {
                    arrayList.add(new C6307e(aVar.f76767a, aVar.f76768b, aVar.f76769c.b()));
                }
                list = arrayList;
            }
        }
        this.f76746y = list;
        return list;
    }

    public final j j1() {
        f fVar;
        j jVar = this.f76745x;
        if (jVar == null) {
            g gVar = this.f76736b;
            if (gVar == null) {
                jVar = new j();
            } else {
                i iVar = new i(this.f76740f, this.f76742h);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                iVar.e(this, gVar.f67370b, linkedHashMap, this.f76743j);
                Iterator<g> it = this.f76739e.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    fVar = iVar.f76778d;
                    if (!zHasNext) {
                        break;
                    }
                    g next = it.next();
                    if (fVar != null) {
                        Class<?> cls = next.f67370b;
                        ((p342qd.g) fVar).f74286d.getClass();
                    }
                    iVar.e(new D.a(this.f76741g, next.k1()), next.f67370b, linkedHashMap, null);
                }
                if (fVar != null) {
                    ((p342qd.g) fVar).f74286d.getClass();
                }
                if (linkedHashMap.isEmpty()) {
                    jVar = new j();
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        i.a aVar = (i.a) entry.getValue();
                        Method method = aVar.f76780b;
                        h hVar = method == null ? null : new h(aVar.f76779a, method, aVar.f76781c.b(), null);
                        if (hVar != null) {
                            linkedHashMap2.put(entry.getKey(), hVar);
                        }
                    }
                    j jVar2 = new j();
                    jVar2.f76782a = linkedHashMap2;
                    jVar = jVar2;
                }
            }
            this.f76745x = jVar;
        }
        return jVar;
    }

    public final String toString() {
        return "[AnnotedClass " + this.f76737c.getName() + "]";
    }

    public C6303a(g gVar, Class cls, List list, Class cls2, Bd.a aVar, m mVar, a aVar2, f fVar, n nVar) {
        super(false, 27);
        this.f76736b = gVar;
        this.f76737c = cls;
        this.f76739e = list;
        this.f76743j = cls2;
        this.f76744k = aVar;
        this.f76738d = mVar;
        this.f76740f = aVar2;
        this.f76742h = fVar;
        this.f76741g = nVar;
    }
}
