package p898ud;

import de.AbstractC18125f;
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
import p013Ad.C0127m;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p035Bd.InterfaceC0352a;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p832qd.AbstractC22801f;
import p832qd.AbstractC22802g;

/* JADX INFO: renamed from: ud.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23486a extends AbstractC18125f implements InterfaceC23483D {

    /* JADX INFO: renamed from: L */
    public static final a f78485L;

    /* JADX INFO: renamed from: H */
    public transient Boolean f78486H;

    /* JADX INFO: renamed from: b */
    public final AbstractC21189g f78487b;

    /* JADX INFO: renamed from: c */
    public final Class<?> f78488c;

    /* JADX INFO: renamed from: d */
    public final C0127m f78489d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC21189g> f78490e;

    /* JADX INFO: renamed from: f */
    public final AbstractC21183a f78491f;

    /* JADX INFO: renamed from: g */
    public final C0128n f78492g;

    /* JADX INFO: renamed from: h */
    public final AbstractC22801f f78493h;

    /* JADX INFO: renamed from: j */
    public final Class<?> f78494j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC0352a f78495k;

    /* JADX INFO: renamed from: l */
    public a f78496l;

    /* JADX INFO: renamed from: x */
    public C23495j f78497x;

    /* JADX INFO: renamed from: y */
    public List<C23490e> f78498y;

    /* JADX INFO: renamed from: ud.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C23488c f78499a;

        /* JADX INFO: renamed from: b */
        public final List<C23488c> f78500b;

        /* JADX INFO: renamed from: c */
        public final List<C23493h> f78501c;

        public a(C23488c c23488c, List<C23488c> list, List<C23493h> list2) {
            this.f78499a = c23488c;
            this.f78500b = list;
            this.f78501c = list2;
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        f78485L = new a(null, list, list);
    }

    public C23486a(Class<?> cls) {
        super(false, 27);
        this.f78487b = null;
        this.f78488c = cls;
        this.f78490e = Collections.EMPTY_LIST;
        this.f78494j = null;
        this.f78495k = AbstractC23498m.f78539a;
        this.f78489d = C0127m.f409g;
        this.f78491f = null;
        this.f78493h = null;
        this.f78492g = null;
    }

    @Override // p898ud.InterfaceC23483D
    /* JADX INFO: renamed from: J */
    public final AbstractC21189g mo29750J(Type type) {
        return this.f78492g.m302b(null, type, this.f78489d);
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: P0 */
    public final <A extends Annotation> A mo24110P0(Class<A> cls) {
        return (A) this.f78495k.mo557a(cls);
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: T0 */
    public final Class<?> mo24114T0() {
        return this.f78488c;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: V0 */
    public final AbstractC21189g mo24115V0() {
        return this.f78487b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C0358g.m587k(C23486a.class, obj) && ((C23486a) obj).f78488c == this.f78488c;
    }

    @Override // de.AbstractC18125f
    public final String getName() {
        return this.f78488c.getName();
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
    /* JADX INFO: renamed from: h1 */
    public final a m29755h1() {
        C0358g.a aVar;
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
        C23505t[] c23505tArr;
        int i14;
        C23505t c23505t;
        int i15;
        int i16;
        AbstractC21183a abstractC21183a;
        C23488c c23488c;
        int size2;
        int size3;
        a aVar2 = this.f78496l;
        if (aVar2 == null) {
            AbstractC21189g abstractC21189g = this.f78487b;
            if (abstractC21189g == null) {
                aVar2 = f78485L;
            } else {
                C23489d c23489d = new C23489d(this.f78491f, this);
                Class<?> cls3 = abstractC21189g.f69047b;
                C0358g.a aVar3 = null;
                if (cls3.isEnum()) {
                    aVar = null;
                    arrayList = null;
                } else {
                    aVar = null;
                    arrayList = null;
                    for (C0358g.a aVar4 : C0358g.m585i(cls3)) {
                        if (!aVar4.f1230a.isSynthetic()) {
                            int length = aVar4.f1232c;
                            if (length < 0) {
                                length = aVar4.f1230a.getParameterTypes().length;
                                aVar4.f1232c = length;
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
                Class<?> cls4 = this.f78494j;
                if (arrayList == null) {
                    list = Collections.EMPTY_LIST;
                    if (aVar == null) {
                        cls = cls3;
                    } else {
                        i10 = 0;
                    }
                    arrayList2 = null;
                    for (Method method : C0358g.m584h(cls)) {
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
                            c23505tArr = null;
                            for (Method method2 : cls4.getDeclaredMethods()) {
                                if (Modifier.isStatic(method2.getModifiers())) {
                                    if (c23505tArr == null) {
                                        c23505tArr = new C23505t[size];
                                        for (i16 = 0; i16 < size; i16++) {
                                            c23505tArr[i16] = new C23505t((Method) arrayList2.get(i16));
                                        }
                                    }
                                    c23505t = new C23505t(method2);
                                    for (i15 = 0; i15 < size; i15++) {
                                        if (c23505t.equals(c23505tArr[i15])) {
                                            arrayList3.set(i15, c23489d.m29766h((Method) arrayList2.get(i15), method2));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        for (i13 = 0; i13 < size; i13++) {
                            if (((C23493h) arrayList3.get(i13)) == null) {
                                arrayList3.set(i13, c23489d.m29766h((Method) arrayList2.get(i13), null));
                            }
                        }
                        list2 = arrayList3;
                    }
                    abstractC21183a = c23489d.f78567a;
                    if (abstractC21183a != null) {
                        c23488c = c23489d.f78512e;
                        if (c23488c != null && abstractC21183a.mo27898V(c23488c)) {
                            c23489d.f78512e = null;
                        }
                        size2 = list.size();
                        while (true) {
                            size2--;
                            if (size2 >= 0) {
                                break;
                            }
                            if (abstractC21183a.mo27898V((AbstractC23492g) list.get(size2))) {
                                list.remove(size2);
                            }
                        }
                        size3 = list2.size();
                        while (true) {
                            size3--;
                            if (size3 >= 0) {
                                break;
                            }
                            if (abstractC21183a.mo27898V((AbstractC23492g) list2.get(size3))) {
                                list2.remove(size3);
                            }
                        }
                    }
                    aVar2 = new a(c23489d.f78512e, list, list2);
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
                    C0358g.a[] aVarArrM585i = C0358g.m585i(cls4);
                    int length2 = aVarArrM585i.length;
                    C23505t[] c23505tArr2 = null;
                    int i18 = 0;
                    while (i18 < length2) {
                        C0358g.a aVar5 = aVarArrM585i[i18];
                        int length3 = aVar5.f1232c;
                        Constructor<?> constructor = aVar5.f1230a;
                        if (length3 < 0) {
                            length3 = constructor.getParameterTypes().length;
                            aVar5.f1232c = length3;
                        }
                        if (length3 == 0) {
                            if (aVar != null) {
                                c23489d.f78512e = c23489d.m29765g(aVar, aVar5);
                                cls2 = cls3;
                                aVar = aVar3;
                            } else {
                                cls2 = cls3;
                            }
                        } else if (arrayList != null) {
                            if (c23505tArr2 == null) {
                                c23505tArr2 = new C23505t[i10];
                                int i19 = 0;
                                while (i19 < i10) {
                                    c23505tArr2[i19] = new C23505t(((C0358g.a) arrayList.get(i19)).f1230a);
                                    i19++;
                                    cls3 = cls3;
                                }
                            }
                            cls2 = cls3;
                            C23505t c23505t2 = new C23505t(constructor);
                            for (int i20 = 0; i20 < i10; i20++) {
                                if (c23505t2.equals(c23505tArr2[i20])) {
                                    list.set(i20, c23489d.m29767i((C0358g.a) arrayList.get(i20), aVar5));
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
                C0358g.a aVar6 = null;
                if (aVar != null) {
                    c23489d.f78512e = c23489d.m29765g(aVar, null);
                }
                int i21 = 0;
                while (i21 < i10) {
                    if (((C23488c) list.get(i21)) == null) {
                        list.set(i21, c23489d.m29767i((C0358g.a) arrayList.get(i21), aVar6));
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
                        c23505tArr = null;
                        while (i14 < r7) {
                            if (Modifier.isStatic(method2.getModifiers())) {
                                if (c23505tArr == null) {
                                    c23505tArr = new C23505t[size];
                                    while (i16 < size) {
                                        c23505tArr[i16] = new C23505t((Method) arrayList2.get(i16));
                                    }
                                }
                                c23505t = new C23505t(method2);
                                while (i15 < size) {
                                    if (c23505t.equals(c23505tArr[i15])) {
                                        arrayList3.set(i15, c23489d.m29766h((Method) arrayList2.get(i15), method2));
                                        break;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    while (i13 < size) {
                        if (((C23493h) arrayList3.get(i13)) == null) {
                            arrayList3.set(i13, c23489d.m29766h((Method) arrayList2.get(i13), null));
                        }
                    }
                    list2 = arrayList3;
                }
                abstractC21183a = c23489d.f78567a;
                if (abstractC21183a != null) {
                    c23488c = c23489d.f78512e;
                    if (c23488c != null) {
                        c23489d.f78512e = null;
                    }
                    size2 = list.size();
                    while (true) {
                        size2--;
                        if (size2 >= 0) {
                            break;
                            break;
                        }
                        if (abstractC21183a.mo27898V((AbstractC23492g) list.get(size2))) {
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
                        if (abstractC21183a.mo27898V((AbstractC23492g) list2.get(size3))) {
                            list2.remove(size3);
                        }
                    }
                }
                aVar2 = new a(c23489d.f78512e, list, list2);
            }
            this.f78496l = aVar2;
        }
        return aVar2;
    }

    public final int hashCode() {
        return this.f78488c.getName().hashCode();
    }

    /* JADX INFO: renamed from: i1 */
    public final List m29756i1() {
        List<C23490e> list;
        List<C23490e> list2 = this.f78498y;
        if (list2 != null) {
            return list2;
        }
        AbstractC21189g abstractC21189g = this.f78487b;
        if (abstractC21189g == null) {
            list = Collections.EMPTY_LIST;
        } else {
            Map mapM29768e = new C23491f(this.f78491f, this.f78492g, this.f78493h).m29768e(this, abstractC21189g);
            if (mapM29768e == null) {
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList = new ArrayList(mapM29768e.size());
                for (C23491f.a aVar : mapM29768e.values()) {
                    arrayList.add(new C23490e(aVar.f78519a, aVar.f78520b, aVar.f78521c.mo29777b()));
                }
                list = arrayList;
            }
        }
        this.f78498y = list;
        return list;
    }

    /* JADX INFO: renamed from: j1 */
    public final C23495j m29757j1() {
        AbstractC22801f abstractC22801f;
        C23495j c23495j = this.f78497x;
        if (c23495j == null) {
            AbstractC21189g abstractC21189g = this.f78487b;
            if (abstractC21189g == null) {
                c23495j = new C23495j();
            } else {
                C23494i c23494i = new C23494i(this.f78491f, this.f78493h);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                c23494i.m29774e(this, abstractC21189g.f69047b, linkedHashMap, this.f78494j);
                Iterator<AbstractC21189g> it = this.f78490e.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    abstractC22801f = c23494i.f78530d;
                    if (!zHasNext) {
                        break;
                    }
                    AbstractC21189g next = it.next();
                    if (abstractC22801f != null) {
                        Class<?> cls = next.f69047b;
                        ((AbstractC22802g) abstractC22801f).f75999d.getClass();
                    }
                    c23494i.m29774e(new InterfaceC23483D.a(this.f78492g, next.mo281k1()), next.f69047b, linkedHashMap, null);
                }
                if (abstractC22801f != null) {
                    ((AbstractC22802g) abstractC22801f).f75999d.getClass();
                }
                if (linkedHashMap.isEmpty()) {
                    c23495j = new C23495j();
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        C23494i.a aVar = (C23494i.a) entry.getValue();
                        Method method = aVar.f78532b;
                        C23493h c23493h = method == null ? null : new C23493h(aVar.f78531a, method, aVar.f78533c.mo29777b(), null);
                        if (c23493h != null) {
                            linkedHashMap2.put(entry.getKey(), c23493h);
                        }
                    }
                    C23495j c23495j2 = new C23495j();
                    c23495j2.f78534a = linkedHashMap2;
                    c23495j = c23495j2;
                }
            }
            this.f78497x = c23495j;
        }
        return c23495j;
    }

    public final String toString() {
        return "[AnnotedClass " + this.f78488c.getName() + "]";
    }

    public C23486a(AbstractC21189g abstractC21189g, Class cls, List list, Class cls2, InterfaceC0352a interfaceC0352a, C0127m c0127m, AbstractC21183a abstractC21183a, AbstractC22801f abstractC22801f, C0128n c0128n) {
        super(false, 27);
        this.f78487b = abstractC21189g;
        this.f78488c = cls;
        this.f78490e = list;
        this.f78494j = cls2;
        this.f78495k = interfaceC0352a;
        this.f78489d = c0127m;
        this.f78491f = abstractC21183a;
        this.f78493h = abstractC22801f;
        this.f78492g = c0128n;
    }
}
