package p523zi;

import Bd.c;
import Bi.m;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.Q;
import Ei.X;
import Ei.n0;
import Fd.d;
import Gj.A;
import Gj.r;
import Ki.C1633f;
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
import p042bi.D;
import p042bi.n;
import p042bi.o;
import p042bi.p;
import p042bi.s;
import p042bi.v;
import p151gj.j;
import p425ui.e;
import p425ui.f;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.i0;
import p426uj.k0;
import p503yi.E;
import p503yi.h0;
import p503yi.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<M extends Member> implements h<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h<M> f87568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f87569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f87570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f[] f87571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f87572f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f87573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<Method>[] f87574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f87575c;

        public a(f argumentRange, List<Method>[] listArr, Method method) {
            kotlin.jvm.internal.l.g(argumentRange, "argumentRange");
            this.f87573a = argumentRange;
            this.f87574b = listArr;
            this.f87575c = method;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f87576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f87577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f87578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f87579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f87580e;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
        public b(InterfaceC1088v interfaceC1088v, E container, String constructorDesc, List<? extends Q> list) {
            ?? L5;
            kotlin.jvm.internal.l.g(container, "container");
            kotlin.jvm.internal.l.g(constructorDesc, "constructorDesc");
            Method methodM = container.m("constructor-impl", constructorDesc);
            kotlin.jvm.internal.l.d(methodM);
            this.f87576a = methodM;
            Method methodM2 = container.m("box-impl", A.W(constructorDesc, "V") + C1633f.b(container.g()));
            kotlin.jvm.internal.l.d(methodM2);
            this.f87577b = methodM2;
            List<? extends Q> list2 = list;
            ArrayList arrayList = new ArrayList(p.A(list2, 10));
            Iterator it = list2.iterator();
            while (true) {
                List listL = null;
                if (!it.hasNext()) {
                    break;
                }
                AbstractC6333z type = ((Q) it.next()).getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                H hA = i0.a(type);
                ArrayList arrayListI = d.i(hA);
                if (arrayListI == null) {
                    Class clsQ = d.q(hA);
                    if (clsQ != null) {
                        listL = c.l(d.h(clsQ, interfaceC1088v));
                    }
                } else {
                    listL = arrayListI;
                }
                arrayList.add(listL);
            }
            this.f87578c = arrayList;
            ArrayList arrayList2 = new ArrayList(p.A(list2, 10));
            int i10 = 0;
            for (Object obj : list2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    o.z();
                    throw null;
                }
                InterfaceC1075h interfaceC1075hD = ((Q) obj).getType().n0().d();
                kotlin.jvm.internal.l.e(interfaceC1075hD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                InterfaceC1072e interfaceC1072e = (InterfaceC1072e) interfaceC1075hD;
                List list3 = (List) this.f87578c.get(i10);
                if (list3 != null) {
                    List list4 = list3;
                    L5 = new ArrayList(p.A(list4, 10));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        L5.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class<?> clsK = p0.k(interfaceC1072e);
                    kotlin.jvm.internal.l.d(clsK);
                    L5 = c.l(clsK);
                }
                arrayList2.add(L5);
                i10 = i11;
            }
            this.f87579d = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                s.D((Iterable) it3.next(), arrayList3);
            }
            this.f87580e = arrayList3;
        }

        @Override // p523zi.h
        public final /* bridge */ /* synthetic */ Member a() {
            return null;
        }

        @Override // p523zi.h
        public final List<Type> b() {
            return this.f87580e;
        }

        @Override // p523zi.h
        public final boolean c() {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
        @Override // p523zi.h
        public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
            ?? L5;
            kotlin.jvm.internal.l.g(args, "args");
            ArrayList other = this.f87578c;
            kotlin.jvm.internal.l.g(other, "other");
            int length = args.length;
            ArrayList<Pair> arrayList = new ArrayList(Math.min(p.A(other, 10), length));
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
                    L5 = new ArrayList(p.A(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        L5.add(((Method) it.next()).invoke(objComponent1, new Object[0]));
                    }
                } else {
                    L5 = c.l(objComponent1);
                }
                s.D((Iterable) L5, arrayList2);
            }
            Object[] array = arrayList2.toArray(new Object[0]);
            this.f87576a.invoke(null, Arrays.copyOf(array, array.length));
            return this.f87577b.invoke(null, Arrays.copyOf(array, array.length));
        }

        @Override // p523zi.h
        public final Type getReturnType() {
            Class<?> returnType = this.f87577b.getReturnType();
            kotlin.jvm.internal.l.f(returnType, "getReturnType(...)");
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
    public l(InterfaceC1088v descriptor, h hVar, boolean z10) {
        Class clsQ;
        Method declaredMethod;
        ?? r12;
        a aVar;
        List listI;
        ArrayList arrayList;
        Iterator it;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this.f87567a = z10;
        boolean z11 = false;
        if (hVar instanceof i.g.c) {
            X xO = descriptor.O();
            xO = xO == null ? descriptor.L() : xO;
            AbstractC6333z type = xO != null ? xO.getType() : null;
            if (type != null && j.h(type)) {
                if (z10) {
                    List<n0> listG = descriptor.g();
                    kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                    List<n0> list = listG;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((n0) it2.next()).z0()) {
                                    ArrayList arrayListI = d.i(i0.a(type));
                                    kotlin.jvm.internal.l.d(arrayListI);
                                    arrayList = new ArrayList(p.A(arrayListI, 10));
                                    it = arrayListI.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((i.g.c) hVar).f87560g, new Object[0]));
                                    }
                                    hVar = new i.g.d((Method) ((i.g) hVar).f87548a, arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    ArrayList arrayListI2 = d.i(i0.a(type));
                    kotlin.jvm.internal.l.d(arrayListI2);
                    arrayList = new ArrayList(p.A(arrayListI2, 10));
                    it = arrayListI2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((i.g.c) hVar).f87560g, new Object[0]));
                    }
                    hVar = new i.g.d((Method) ((i.g) hVar).f87548a, arrayList.toArray(new Object[0]));
                }
            }
        }
        this.f87568b = hVar;
        this.f87569c = (M) hVar.a();
        AbstractC6333z returnType = descriptor.getReturnType();
        kotlin.jvm.internal.l.d(returnType);
        if (descriptor.isSuspend()) {
            H hI = j.i(returnType);
            AbstractC6333z abstractC6333zJ = hI != null ? k0.d(returnType).j(hI, p426uj.p0.INVARIANT) : null;
            if (abstractC6333zJ == null || !m.H(abstractC6333zJ)) {
                clsQ = d.q(returnType);
                if (clsQ != null) {
                    declaredMethod = clsQ.getDeclaredMethod("box-impl", d.h(clsQ, descriptor).getReturnType());
                    kotlin.jvm.internal.l.d(declaredMethod);
                } else {
                    declaredMethod = null;
                }
            } else {
                declaredMethod = null;
            }
        } else {
            clsQ = d.q(returnType);
            if (clsQ != null) {
                try {
                    declaredMethod = clsQ.getDeclaredMethod("box-impl", d.h(clsQ, descriptor).getReturnType());
                    kotlin.jvm.internal.l.d(declaredMethod);
                } catch (NoSuchMethodException unused) {
                    throw new h0("No box method found in inline class: " + clsQ + " (calling " + descriptor + ')');
                }
            } else {
                declaredMethod = null;
            }
        }
        if (j.a(descriptor)) {
            aVar = new a(f.f76983d, new List[0], declaredMethod);
        } else {
            int i10 = -1;
            if ((!(hVar instanceof i.g.c) || ((i.g.c) hVar).f87559f) && !(hVar instanceof i.g.d)) {
                if (descriptor instanceof InterfaceC1077j) {
                    if (!(hVar instanceof g)) {
                        i10 = 0;
                    }
                } else if (descriptor.L() == null || (hVar instanceof g)) {
                    i10 = 0;
                } else {
                    InterfaceC1078k interfaceC1078kD = descriptor.d();
                    kotlin.jvm.internal.l.f(interfaceC1078kD, "getContainingDeclaration(...)");
                    if (j.f(interfaceC1078kD)) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                }
            }
            int i11 = hVar instanceof i.g.d ? -((i.g.d) hVar).f87561f.length : i10;
            Member memberA = hVar.a();
            ArrayList arrayList2 = new ArrayList();
            X xO2 = descriptor.O();
            AbstractC6333z type2 = xO2 != null ? xO2.getType() : null;
            if (type2 != null) {
                arrayList2.add(type2);
            } else if (descriptor instanceof InterfaceC1077j) {
                InterfaceC1072e interfaceC1072eB0 = ((InterfaceC1077j) descriptor).b0();
                kotlin.jvm.internal.l.f(interfaceC1072eB0, "getConstructedClass(...)");
                if (interfaceC1072eB0.A()) {
                    InterfaceC1078k interfaceC1078kD2 = interfaceC1072eB0.d();
                    kotlin.jvm.internal.l.e(interfaceC1078kD2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList2.add(((InterfaceC1072e) interfaceC1078kD2).m());
                }
            } else {
                InterfaceC1078k interfaceC1078kD3 = descriptor.d();
                kotlin.jvm.internal.l.f(interfaceC1078kD3, "getContainingDeclaration(...)");
                if (interfaceC1078kD3 instanceof InterfaceC1072e) {
                    InterfaceC1072e interfaceC1072e = (InterfaceC1072e) interfaceC1078kD3;
                    if (j.f(interfaceC1072e)) {
                        if (memberA == null) {
                            r12 = false;
                        } else {
                            Class<?> declaringClass = memberA.getDeclaringClass();
                            if (declaringClass == null ? false : !p287ni.a.k(declaringClass).q()) {
                                r12 = true;
                            } else {
                                r12 = false;
                            }
                        }
                        if (r12 == true) {
                            H hM = interfaceC1072e.m();
                            kotlin.jvm.internal.l.f(hM, "getDefaultType(...)");
                            arrayList2.add(D1.c.t(hM));
                        } else {
                            arrayList2.add(interfaceC1072e.m());
                        }
                    }
                }
            }
            List<n0> listG2 = descriptor.g();
            kotlin.jvm.internal.l.f(listG2, "getValueParameters(...)");
            Iterator it3 = listG2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((n0) it3.next()).getType());
            }
            Iterator it4 = arrayList2.iterator();
            int size = 0;
            while (it4.hasNext()) {
                ArrayList arrayListI3 = d.i(i0.a((AbstractC6333z) it4.next()));
                size += arrayListI3 != null ? arrayListI3.size() : 1;
            }
            int i12 = size + i11 + (descriptor.isSuspend() ? 1 : 0) + (this.f87567a ? ((size + 31) / 32) + 1 : 0);
            boolean z12 = this.f87567a;
            if (r.f(this) != i12) {
                throw new h0("Inconsistent number of parameters in the descriptor and Java reflection object: " + r.f(this) + " != " + i12 + "\nCalling: " + descriptor + "\nParameter types: " + this.f87568b.b() + ")\nDefault: " + z12);
            }
            f fVarN = p425ui.j.n(Math.max(i10, 0), arrayList2.size() + i10);
            List[] listArr = new List[i12];
            int i13 = 0;
            while (i13 < i12) {
                if ((i13 <= fVarN.f76977b && fVarN.f76976a <= i13) == true) {
                    H hA = i0.a((AbstractC6333z) arrayList2.get(i13 - i10));
                    listI = d.i(hA);
                    if (listI == null) {
                        Class clsQ2 = d.q(hA);
                        if (clsQ2 != null) {
                            listI = c.l(d.h(clsQ2, descriptor));
                        } else {
                            listI = null;
                        }
                    }
                } else {
                    listI = null;
                }
                listArr[i13] = listI;
                i13++;
            }
            aVar = new a(fVarN, listArr, declaredMethod);
        }
        this.f87570d = aVar;
        p064ci.b bVarI = c.i();
        h<M> hVar2 = this.f87568b;
        int length = hVar2 instanceof i.g.d ? ((i.g.d) hVar2).f87561f.length : hVar2 instanceof i.g.c ? 1 : 0;
        if (length > 0) {
            bVarI.add(p425ui.j.n(0, length));
        }
        List<Method>[] listArr2 = aVar.f87574b;
        int length2 = listArr2.length;
        int i14 = 0;
        while (i14 < length2) {
            List<Method> list2 = listArr2[i14];
            int size2 = (list2 != null ? list2.size() : 1) + length;
            bVarI.add(p425ui.j.n(length, size2));
            i14++;
            length = size2;
        }
        this.f87571e = (f[]) c.d(bVarI).toArray(new f[0]);
        ?? r11 = this.f87570d.f87573a;
        if (!(r11 instanceof Collection) || !((Collection) r11).isEmpty()) {
            Iterator<Integer> it5 = r11.iterator();
            while (((e) it5).f76981c) {
                List<Method> list3 = this.f87570d.f87574b[((D) it5).a()];
                if ((list3 != null && list3.size() > 1) != false) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f87572f = z11;
    }

    @Override // p523zi.h
    public final M a() {
        return this.f87569c;
    }

    @Override // p523zi.h
    public final List<Type> b() {
        return this.f87568b.b();
    }

    @Override // p523zi.h
    public final boolean c() {
        return this.f87568b instanceof i.g.a;
    }

    @Override // p523zi.h
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Method method;
        Object objInvoke;
        Object objE;
        Object objE2;
        kotlin.jvm.internal.l.g(args, "args");
        a aVar = this.f87570d;
        f fVar = aVar.f87573a;
        List<Method>[] listArr = aVar.f87574b;
        if (!fVar.isEmpty()) {
            boolean z10 = this.f87572f;
            int i10 = fVar.f76977b;
            int i11 = fVar.f76976a;
            if (z10) {
                p064ci.b bVar = new p064ci.b(args.length);
                for (int i12 = 0; i12 < i11; i12++) {
                    bVar.add(args[i12]);
                }
                if (i11 <= i10) {
                    while (true) {
                        List<Method> list = listArr[i11];
                        Object obj = args[i11];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objE2 = method2.invoke(obj, new Object[0]);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    kotlin.jvm.internal.l.f(returnType, "getReturnType(...)");
                                    objE2 = p0.e(returnType);
                                }
                                bVar.add(objE2);
                            }
                        } else {
                            bVar.add(obj);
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
                        bVar.add(args[i13]);
                        if (i13 == length) {
                            break;
                        }
                        i13++;
                    }
                }
                args = c.d(bVar).toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                for (int i14 = 0; i14 < length2; i14++) {
                    if (i14 > i10 || i11 > i14) {
                        objE = args[i14];
                    } else {
                        List<Method> list2 = listArr[i14];
                        Method method3 = list2 != null ? (Method) v.z0(list2) : null;
                        objE = args[i14];
                        if (method3 != null) {
                            if (objE != null) {
                                objE = method3.invoke(objE, new Object[0]);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                kotlin.jvm.internal.l.f(returnType2, "getReturnType(...)");
                                objE = p0.e(returnType2);
                            }
                        }
                    }
                    objArr[i14] = objE;
                }
                args = objArr;
            }
        }
        Object objCall = this.f87568b.call(args);
        return (objCall == p129fi.a.COROUTINE_SUSPENDED || (method = aVar.f87575c) == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    public final f d(int i10) {
        f[] fVarArr = this.f87571e;
        if (i10 >= 0 && i10 < fVarArr.length) {
            return fVarArr[i10];
        }
        if (fVarArr.length == 0) {
            return new f(i10, i10, 1);
        }
        int length = ((f) n.c0(fVarArr)).f76977b + 1 + (i10 - fVarArr.length);
        return new f(length, length, 1);
    }

    @Override // p523zi.h
    public final Type getReturnType() {
        return this.f87568b.getReturnType();
    }
}
