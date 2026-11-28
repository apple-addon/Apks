package p1001zi;

import bi.AbstractC10052D;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import ci.C10359b;
import fi.EnumC18475a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p067D1.C0748c;
import p106Ei.InterfaceC1121Q;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p122Fd.C1417d;
import p149Gj.C1708A;
import p149Gj.C1727r;
import p231Ki.C3361f;
import p659gj.C18791j;
import p902ui.C23534e;
import p902ui.C23535f;
import p902ui.C23539j;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23582i0;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;
import p980yi.AbstractC25437E;
import p980yi.C25473h0;
import p980yi.C25489p0;

/* JADX INFO: renamed from: zi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25943l<M extends Member> implements InterfaceC25939h<M> {

    /* JADX INFO: renamed from: a */
    public final boolean f89518a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC25939h<M> f89519b;

    /* JADX INFO: renamed from: c */
    public final M f89520c;

    /* JADX INFO: renamed from: d */
    public final a f89521d;

    /* JADX INFO: renamed from: e */
    public final C23535f[] f89522e;

    /* JADX INFO: renamed from: f */
    public final boolean f89523f;

    /* JADX INFO: renamed from: zi.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C23535f f89524a;

        /* JADX INFO: renamed from: b */
        public final List<Method>[] f89525b;

        /* JADX INFO: renamed from: c */
        public final Method f89526c;

        public a(C23535f argumentRange, List<Method>[] listArr, Method method) {
            C19981l.m26525g(argumentRange, "argumentRange");
            this.f89524a = argumentRange;
            this.f89525b = listArr;
            this.f89526c = method;
        }
    }

    /* JADX INFO: renamed from: zi.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC25939h {

        /* JADX INFO: renamed from: a */
        public final Method f89527a;

        /* JADX INFO: renamed from: b */
        public final Method f89528b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f89529c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f89530d;

        /* JADX INFO: renamed from: e */
        public final ArrayList f89531e;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
        public b(InterfaceC1168v interfaceC1168v, AbstractC25437E container, String constructorDesc, List<? extends InterfaceC1121Q> list) {
            ?? M568l;
            C19981l.m26525g(container, "container");
            C19981l.m26525g(constructorDesc, "constructorDesc");
            Method methodM31576m = container.m31576m("constructor-impl", constructorDesc);
            C19981l.m26522d(methodM31576m);
            this.f89527a = methodM31576m;
            Method methodM31576m2 = container.m31576m("box-impl", C1708A.m2866W(constructorDesc, "V") + C3361f.m5236b(container.mo26511g()));
            C19981l.m26522d(methodM31576m2);
            this.f89528b = methodM31576m2;
            List<? extends InterfaceC1121Q> list2 = list;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            Iterator it = list2.iterator();
            while (true) {
                List listM568l = null;
                if (!it.hasNext()) {
                    break;
                }
                AbstractC23607z type = ((InterfaceC1121Q) it.next()).getType();
                C19981l.m26524f(type, "getType(...)");
                AbstractC23547H abstractC23547HM29927a = C23582i0.m29927a(type);
                ArrayList arrayListM2444i = C1417d.m2444i(abstractC23547HM29927a);
                if (arrayListM2444i == null) {
                    Class clsM2451q = C1417d.m2451q(abstractC23547HM29927a);
                    if (clsM2451q != null) {
                        listM568l = C0354c.m568l(C1417d.m2443h(clsM2451q, interfaceC1168v));
                    }
                } else {
                    listM568l = arrayListM2444i;
                }
                arrayList.add(listM568l);
            }
            this.f89529c = arrayList;
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
            int i10 = 0;
            for (Object obj : list2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                InterfaceC1144h interfaceC1144hMo1235d = ((InterfaceC1121Q) obj).getType().mo25157n0().mo1235d();
                C19981l.m26523e(interfaceC1144hMo1235d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC1144hMo1235d;
                List list3 = (List) this.f89529c.get(i10);
                if (list3 != null) {
                    List list4 = list3;
                    M568l = new ArrayList(C10077p.m14397A(list4, 10));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        M568l.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class<?> clsM31632k = C25489p0.m31632k(interfaceC1138e);
                    C19981l.m26522d(clsM31632k);
                    M568l = C0354c.m568l(clsM31632k);
                }
                arrayList2.add(M568l);
                i10 = i11;
            }
            this.f89530d = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                C10080s.m14400D((Iterable) it3.next(), arrayList3);
            }
            this.f89531e = arrayList3;
        }

        @Override // p1001zi.InterfaceC25939h
        /* JADX INFO: renamed from: a */
        public final /* bridge */ /* synthetic */ Member mo32297a() {
            return null;
        }

        @Override // p1001zi.InterfaceC25939h
        /* JADX INFO: renamed from: b */
        public final List<Type> mo32298b() {
            return this.f89531e;
        }

        @Override // p1001zi.InterfaceC25939h
        /* JADX INFO: renamed from: c */
        public final boolean mo32299c() {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
        @Override // p1001zi.InterfaceC25939h
        public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
            ?? M568l;
            C19981l.m26525g(args, "args");
            ArrayList other = this.f89529c;
            C19981l.m26525g(other, "other");
            int length = args.length;
            ArrayList<Pair> arrayList = new ArrayList(Math.min(C10077p.m14397A(other, 10), length));
            int i10 = 0;
            for (Object obj : other) {
                if (i10 >= length) {
                    break;
                }
                arrayList.add(new Pair(args[i10], obj));
                i10++;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Pair pair : arrayList) {
                Object objComponent1 = pair.component1();
                List list = (List) pair.component2();
                if (list != null) {
                    List list2 = list;
                    M568l = new ArrayList(C10077p.m14397A(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        M568l.add(((Method) it.next()).invoke(objComponent1, new Object[0]));
                    }
                } else {
                    M568l = C0354c.m568l(objComponent1);
                }
                C10080s.m14400D((Iterable) M568l, arrayList2);
            }
            Object[] array = arrayList2.toArray(new Object[0]);
            this.f89527a.invoke(null, Arrays.copyOf(array, array.length));
            return this.f89528b.invoke(null, Arrays.copyOf(array, array.length));
        }

        @Override // p1001zi.InterfaceC25939h
        public final Type getReturnType() {
            Class<?> returnType = this.f89528b.getReturnType();
            C19981l.m26524f(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x028f  */
    /* JADX WARN: Code duplicated, block: B:170:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x007b A[LOOP:1: B:25:0x0075->B:27:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [ui.d, ui.f] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public C25943l(InterfaceC1168v descriptor, InterfaceC25939h interfaceC25939h, boolean z10) {
        Class clsM2451q;
        Method declaredMethod;
        ?? r12;
        a aVar;
        List listM2444i;
        ArrayList arrayList;
        Iterator it;
        C19981l.m26525g(descriptor, "descriptor");
        this.f89518a = z10;
        boolean z11 = false;
        if (interfaceC25939h instanceof AbstractC25940i.g.c) {
            InterfaceC1127X interfaceC1127XMo1853O = descriptor.mo1853O();
            interfaceC1127XMo1853O = interfaceC1127XMo1853O == null ? descriptor.mo1852L() : interfaceC1127XMo1853O;
            AbstractC23607z type = interfaceC1127XMo1853O != null ? interfaceC1127XMo1853O.getType() : null;
            if (type != null && C18791j.m24952h(type)) {
                if (z10) {
                    List<InterfaceC1157n0> listMo1855g = descriptor.mo1855g();
                    C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                    List<InterfaceC1157n0> list = listMo1855g;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((InterfaceC1157n0) it2.next()).mo1908z0()) {
                                    ArrayList arrayListM2444i = C1417d.m2444i(C23582i0.m29927a(type));
                                    C19981l.m26522d(arrayListM2444i);
                                    arrayList = new ArrayList(C10077p.m14397A(arrayListM2444i, 10));
                                    it = arrayListM2444i.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((AbstractC25940i.g.c) interfaceC25939h).f89511g, new Object[0]));
                                    }
                                    interfaceC25939h = new AbstractC25940i.g.d((Method) ((AbstractC25940i.g) interfaceC25939h).f89499a, arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    ArrayList arrayListM2444i2 = C1417d.m2444i(C23582i0.m29927a(type));
                    C19981l.m26522d(arrayListM2444i2);
                    arrayList = new ArrayList(C10077p.m14397A(arrayListM2444i2, 10));
                    it = arrayListM2444i2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((AbstractC25940i.g.c) interfaceC25939h).f89511g, new Object[0]));
                    }
                    interfaceC25939h = new AbstractC25940i.g.d((Method) ((AbstractC25940i.g) interfaceC25939h).f89499a, arrayList.toArray(new Object[0]));
                }
            }
        }
        this.f89519b = interfaceC25939h;
        this.f89520c = (M) interfaceC25939h.mo32297a();
        AbstractC23607z returnType = descriptor.getReturnType();
        C19981l.m26522d(returnType);
        if (descriptor.isSuspend()) {
            AbstractC23547H abstractC23547HM24953i = C18791j.m24953i(returnType);
            AbstractC23607z abstractC23607zM29941j = abstractC23547HM24953i != null ? C23586k0.m29935d(returnType).m29941j(abstractC23547HM24953i, EnumC23596p0.INVARIANT) : null;
            if (abstractC23607zM29941j == null || !AbstractC0422m.m761H(abstractC23607zM29941j)) {
                clsM2451q = C1417d.m2451q(returnType);
                if (clsM2451q != null) {
                    declaredMethod = clsM2451q.getDeclaredMethod("box-impl", C1417d.m2443h(clsM2451q, descriptor).getReturnType());
                    C19981l.m26522d(declaredMethod);
                } else {
                    declaredMethod = null;
                }
            } else {
                declaredMethod = null;
            }
        } else {
            clsM2451q = C1417d.m2451q(returnType);
            if (clsM2451q != null) {
                try {
                    declaredMethod = clsM2451q.getDeclaredMethod("box-impl", C1417d.m2443h(clsM2451q, descriptor).getReturnType());
                    C19981l.m26522d(declaredMethod);
                } catch (NoSuchMethodException unused) {
                    throw new C25473h0("No box method found in inline class: " + clsM2451q + " (calling " + descriptor + ')');
                }
            } else {
                declaredMethod = null;
            }
        }
        if (C18791j.m24945a(descriptor)) {
            aVar = new a(C23535f.f78739d, new List[0], declaredMethod);
        } else {
            int i10 = -1;
            if ((!(interfaceC25939h instanceof AbstractC25940i.g.c) || ((AbstractC25940i.g.c) interfaceC25939h).f89510f) && !(interfaceC25939h instanceof AbstractC25940i.g.d)) {
                if (descriptor instanceof InterfaceC1148j) {
                    if (!(interfaceC25939h instanceof InterfaceC25938g)) {
                        i10 = 0;
                    }
                } else if (descriptor.mo1852L() == null || (interfaceC25939h instanceof InterfaceC25938g)) {
                    i10 = 0;
                } else {
                    InterfaceC1150k interfaceC1150kMo1223d = descriptor.mo1223d();
                    C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
                    if (C18791j.m24950f(interfaceC1150kMo1223d)) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                }
            }
            int i11 = interfaceC25939h instanceof AbstractC25940i.g.d ? -((AbstractC25940i.g.d) interfaceC25939h).f89512f.length : i10;
            Member memberMo32297a = interfaceC25939h.mo32297a();
            ArrayList arrayList2 = new ArrayList();
            InterfaceC1127X interfaceC1127XMo1853O2 = descriptor.mo1853O();
            AbstractC23607z type2 = interfaceC1127XMo1853O2 != null ? interfaceC1127XMo1853O2.getType() : null;
            if (type2 != null) {
                arrayList2.add(type2);
            } else if (descriptor instanceof InterfaceC1148j) {
                InterfaceC1138e interfaceC1138eMo1878b0 = ((InterfaceC1148j) descriptor).mo1878b0();
                C19981l.m26524f(interfaceC1138eMo1878b0, "getConstructedClass(...)");
                if (interfaceC1138eMo1878b0.mo1216A()) {
                    InterfaceC1150k interfaceC1150kMo1223d2 = interfaceC1138eMo1878b0.mo1223d();
                    C19981l.m26523e(interfaceC1150kMo1223d2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList2.add(((InterfaceC1138e) interfaceC1150kMo1223d2).mo1865m());
                }
            } else {
                InterfaceC1150k interfaceC1150kMo1223d3 = descriptor.mo1223d();
                C19981l.m26524f(interfaceC1150kMo1223d3, "getContainingDeclaration(...)");
                if (interfaceC1150kMo1223d3 instanceof InterfaceC1138e) {
                    InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC1150kMo1223d3;
                    if (C18791j.m24950f(interfaceC1138e)) {
                        if (memberMo32297a == null) {
                            r12 = false;
                        } else {
                            Class<?> declaringClass = memberMo32297a.getDeclaringClass();
                            if (declaringClass == null ? false : !C20883a.m27454k(declaringClass).mo26516q()) {
                                r12 = true;
                            } else {
                                r12 = false;
                            }
                        }
                        if (r12 == true) {
                            AbstractC23547H abstractC23547HMo1865m = interfaceC1138e.mo1865m();
                            C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
                            arrayList2.add(C0748c.m1379t(abstractC23547HMo1865m));
                        } else {
                            arrayList2.add(interfaceC1138e.mo1865m());
                        }
                    }
                }
            }
            List<InterfaceC1157n0> listMo1855g2 = descriptor.mo1855g();
            C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
            Iterator it3 = listMo1855g2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((InterfaceC1157n0) it3.next()).getType());
            }
            Iterator it4 = arrayList2.iterator();
            int size = 0;
            while (it4.hasNext()) {
                ArrayList arrayListM2444i3 = C1417d.m2444i(C23582i0.m29927a((AbstractC23607z) it4.next()));
                size += arrayListM2444i3 != null ? arrayListM2444i3.size() : 1;
            }
            int i12 = size + i11 + (descriptor.isSuspend() ? 1 : 0) + (this.f89518a ? ((size + 31) / 32) + 1 : 0);
            boolean z12 = this.f89518a;
            if (C1727r.m2956f(this) != i12) {
                throw new C25473h0("Inconsistent number of parameters in the descriptor and Java reflection object: " + C1727r.m2956f(this) + " != " + i12 + "\nCalling: " + descriptor + "\nParameter types: " + this.f89519b.mo32298b() + ")\nDefault: " + z12);
            }
            C23535f c23535fM29866n = C23539j.m29866n(Math.max(i10, 0), arrayList2.size() + i10);
            List[] listArr = new List[i12];
            int i13 = 0;
            while (i13 < i12) {
                if ((i13 <= c23535fM29866n.f78733b && c23535fM29866n.f78732a <= i13) == true) {
                    AbstractC23547H abstractC23547HM29927a = C23582i0.m29927a((AbstractC23607z) arrayList2.get(i13 - i10));
                    listM2444i = C1417d.m2444i(abstractC23547HM29927a);
                    if (listM2444i == null) {
                        Class clsM2451q2 = C1417d.m2451q(abstractC23547HM29927a);
                        if (clsM2451q2 != null) {
                            listM2444i = C0354c.m568l(C1417d.m2443h(clsM2451q2, descriptor));
                        } else {
                            listM2444i = null;
                        }
                    }
                } else {
                    listM2444i = null;
                }
                listArr[i13] = listM2444i;
                i13++;
            }
            aVar = new a(c23535fM29866n, listArr, declaredMethod);
        }
        this.f89521d = aVar;
        C10359b c10359bM565i = C0354c.m565i();
        InterfaceC25939h<M> interfaceC25939h2 = this.f89519b;
        int length = interfaceC25939h2 instanceof AbstractC25940i.g.d ? ((AbstractC25940i.g.d) interfaceC25939h2).f89512f.length : interfaceC25939h2 instanceof AbstractC25940i.g.c ? 1 : 0;
        if (length > 0) {
            c10359bM565i.add(C23539j.m29866n(0, length));
        }
        List<Method>[] listArr2 = aVar.f89525b;
        int length2 = listArr2.length;
        int i14 = 0;
        while (i14 < length2) {
            List<Method> list2 = listArr2[i14];
            int size2 = (list2 != null ? list2.size() : 1) + length;
            c10359bM565i.add(C23539j.m29866n(length, size2));
            i14++;
            length = size2;
        }
        this.f89522e = (C23535f[]) C0354c.m560d(c10359bM565i).toArray(new C23535f[0]);
        ?? r11 = this.f89521d.f89524a;
        if (!(r11 instanceof Collection) || !((Collection) r11).isEmpty()) {
            Iterator<Integer> it5 = r11.iterator();
            while (((C23534e) it5).f78737c) {
                List<Method> list3 = this.f89521d.f89525b[((AbstractC10052D) it5).mo2110a()];
                if ((list3 != null && list3.size() > 1) != false) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f89523f = z11;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: a */
    public final M mo32297a() {
        return this.f89520c;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: b */
    public final List<Type> mo32298b() {
        return this.f89519b.mo32298b();
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: c */
    public final boolean mo32299c() {
        return this.f89519b instanceof AbstractC25940i.g.a;
    }

    @Override // p1001zi.InterfaceC25939h
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Method method;
        Object objInvoke;
        Object objM31626e;
        Object objM31626e2;
        C19981l.m26525g(args, "args");
        a aVar = this.f89521d;
        C23535f c23535f = aVar.f89524a;
        List<Method>[] listArr = aVar.f89525b;
        if (!c23535f.isEmpty()) {
            boolean z10 = this.f89523f;
            int i10 = c23535f.f78733b;
            int i11 = c23535f.f78732a;
            if (z10) {
                C10359b c10359b = new C10359b(args.length);
                for (int i12 = 0; i12 < i11; i12++) {
                    c10359b.add(args[i12]);
                }
                if (i11 <= i10) {
                    while (true) {
                        List<Method> list = listArr[i11];
                        Object obj = args[i11];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objM31626e2 = method2.invoke(obj, new Object[0]);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    C19981l.m26524f(returnType, "getReturnType(...)");
                                    objM31626e2 = C25489p0.m31626e(returnType);
                                }
                                c10359b.add(objM31626e2);
                            }
                        } else {
                            c10359b.add(obj);
                        }
                        if (i11 == i10) {
                            break;
                        }
                        i11++;
                    }
                }
                int i13 = i10 + 1;
                int length = args.length - 1;
                if (i13 <= length) {
                    while (true) {
                        c10359b.add(args[i13]);
                        if (i13 == length) {
                            break;
                        }
                        i13++;
                    }
                }
                args = C0354c.m560d(c10359b).toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                for (int i14 = 0; i14 < length2; i14++) {
                    if (i14 > i10 || i11 > i14) {
                        objM31626e = args[i14];
                    } else {
                        List<Method> list2 = listArr[i14];
                        Method method3 = list2 != null ? (Method) C10083v.m14470z0(list2) : null;
                        objM31626e = args[i14];
                        if (method3 != null) {
                            if (objM31626e != null) {
                                objM31626e = method3.invoke(objM31626e, new Object[0]);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                C19981l.m26524f(returnType2, "getReturnType(...)");
                                objM31626e = C25489p0.m31626e(returnType2);
                            }
                        }
                    }
                    objArr[i14] = objM31626e;
                }
                args = objArr;
            }
        }
        Object objCall = this.f89519b.call(args);
        return (objCall == EnumC18475a.COROUTINE_SUSPENDED || (method = aVar.f89526c) == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final C23535f m32305d(int i10) {
        C23535f[] c23535fArr = this.f89522e;
        if (i10 >= 0 && i10 < c23535fArr.length) {
            return c23535fArr[i10];
        }
        if (c23535fArr.length == 0) {
            return new C23535f(i10, i10, 1);
        }
        int length = ((C23535f) C10075n.m14369c0(c23535fArr)).f78733b + 1 + (i10 - c23535fArr.length);
        return new C23535f(length, length, 1);
    }

    @Override // p1001zi.InterfaceC25939h
    public final Type getReturnType() {
        return this.f89519b.getReturnType();
    }
}
