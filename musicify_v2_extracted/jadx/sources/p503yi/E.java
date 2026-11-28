package p503yi;

import Ei.C1084q;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.U;
import Gj.A;
import Gj.n;
import Gj.w;
import Hi.C1216o;
import Ji.e;
import Ki.C1633f;
import L4.h;
import com.google.android.gms.internal.measurement.C4609h0;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.InterfaceC5260d;
import kotlin.jvm.internal.x;
import p042bi.v;
import p087dj.f;
import p288nj.o;
import p445vi.l;
import vj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class E implements InterfaceC5260d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f85647a = new n("<v#(\\d+)>");

    /* JADX INFO: compiled from: MusicApp */
    public abstract class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ l<Object>[] f85648b = {G.f62970a.g(new x(a.class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j0.a f85649a;

        public a(E e10) {
            this.f85649a = j0.a(null, new k(e10, 1));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f85650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<?> f85651b;

        public b(Class cls, ArrayList arrayList) {
            this.f85650a = arrayList;
            this.f85651b = cls;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c DECLARED;
        public static final c INHERITED;

        static {
            c cVar = new c("DECLARED", 0);
            DECLARED = cVar;
            c cVar2 = new c("INHERITED", 1);
            INHERITED = cVar2;
            c[] cVarArr = {cVar, cVar2};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends h {
        @Override // L4.h, Ei.InterfaceC1080m
        public final Object n(C1216o c1216o, Object obj) {
            Unit data = (Unit) obj;
            kotlin.jvm.internal.l.g(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + c1216o);
        }
    }

    public static void j(ArrayList arrayList, ArrayList arrayList2, boolean z10) {
        boolean zC = kotlin.jvm.internal.l.c(v.m0(arrayList2), C5263g.class);
        List listSubList = arrayList2;
        if (zC) {
            listSubList = arrayList2.subList(0, arrayList2.size() - 1);
        }
        arrayList.addAll(listSubList);
        int size = (listSubList.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class TYPE = Integer.TYPE;
            kotlin.jvm.internal.l.f(TYPE, "TYPE");
            arrayList.add(TYPE);
        }
        arrayList.add(z10 ? C5263g.class : Object.class);
    }

    public static Method u(Class cls, String str, Class[] clsArr, Class cls2, boolean z10) {
        Class clsI;
        Method methodU;
        if (z10) {
            clsArr[0] = cls;
        }
        Method methodY = y(cls, str, clsArr, cls2);
        if (methodY != null) {
            return methodY;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodU = u(superclass, str, clsArr, cls2, z10)) != null) {
            return methodU;
        }
        C5258b c5258bS = D1.c.s(cls.getInterfaces());
        while (c5258bS.hasNext()) {
            Class cls3 = (Class) c5258bS.next();
            kotlin.jvm.internal.l.d(cls3);
            Method methodU2 = u(cls3, str, clsArr, cls2, z10);
            if (methodU2 != null) {
                return methodU2;
            }
            if (z10 && (clsI = e.i(C1633f.d(cls3), cls3.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = cls3;
                Method methodY2 = y(clsI, str, clsArr, cls2);
                if (methodY2 != null) {
                    return methodY2;
                }
            }
        }
        return null;
    }

    public static Constructor x(Class cls, ArrayList arrayList) {
        try {
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static Method y(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (kotlin.jvm.internal.l.c(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            kotlin.jvm.internal.l.f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (kotlin.jvm.internal.l.c(method.getName(), str) && kotlin.jvm.internal.l.c(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final Method k(String name, String desc, boolean z10) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(g());
        }
        b bVarV = v(desc, true);
        j(arrayList, bVarV.f85650a, false);
        Class<?> clsS = s();
        String strConcat = name.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class<?> cls = bVarV.f85651b;
        kotlin.jvm.internal.l.d(cls);
        return u(clsS, strConcat, clsArr, cls, z10);
    }

    public final Method m(String name, String desc) {
        Method methodU;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        b bVarV = v(desc, true);
        Class[] clsArr = (Class[]) bVarV.f85650a.toArray(new Class[0]);
        Class<?> cls = bVarV.f85651b;
        kotlin.jvm.internal.l.d(cls);
        Method methodU2 = u(s(), name, clsArr, cls, false);
        if (methodU2 != null) {
            return methodU2;
        }
        if (!s().isInterface() || (methodU = u(Object.class, name, clsArr, cls, false)) == null) {
            return null;
        }
        return methodU;
    }

    public abstract Collection<InterfaceC1077j> n();

    public abstract Collection<InterfaceC1088v> o(f fVar);

    public abstract U p(int i10);

    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    public final Collection<AbstractC6943p<?>> r(p288nj.l scope, c belonginess) {
        AbstractC6943p abstractC6943p;
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(belonginess, "belonginess");
        d dVar = new d(this);
        Collection<InterfaceC1078k> collectionA = o.a.a(scope, null, 3);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1078k interfaceC1078k : collectionA) {
            if (interfaceC1078k instanceof InterfaceC1069b) {
                InterfaceC1069b interfaceC1069b = (InterfaceC1069b) interfaceC1078k;
                if (kotlin.jvm.internal.l.c(interfaceC1069b.getVisibility(), C1084q.f3459h)) {
                    abstractC6943p = null;
                } else {
                    InterfaceC1069b.a kind = interfaceC1069b.getKind();
                    kind.getClass();
                    if ((kind != InterfaceC1069b.a.FAKE_OVERRIDE) == (belonginess == c.DECLARED)) {
                        abstractC6943p = (AbstractC6943p) interfaceC1078k.D0(dVar, Unit.f62964a);
                    } else {
                        abstractC6943p = null;
                    }
                }
            } else {
                abstractC6943p = null;
            }
            if (abstractC6943p != null) {
                arrayList.add(abstractC6943p);
            }
        }
        return v.M0(arrayList);
    }

    public Class<?> s() {
        Class<?> clsG = g();
        List<p445vi.d<? extends Object>> list = C1633f.f11240a;
        kotlin.jvm.internal.l.g(clsG, "<this>");
        Class<? extends Object> cls = C1633f.f11242c.get(clsG);
        return cls == null ? g() : cls;
    }

    public abstract Collection<U> t(f fVar);

    public final b v(String str, boolean z10) {
        int iN;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (str.charAt(i10) != ')') {
            int i11 = i10;
            while (str.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = str.charAt(i11);
            if (A.G("VZCBSIFJD", cCharAt)) {
                iN = i11 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new h0("Unknown type prefix in the method signature: ".concat(str));
                }
                iN = A.N(str, ';', i10, 4) + 1;
            }
            arrayList.add(w(i10, iN, str));
            i10 = iN;
        }
        return new b(z10 ? w(i10 + 1, str.length(), str) : null, arrayList);
    }

    public final Class w(int i10, int i11, String str) throws ClassNotFoundException {
        char cCharAt = str.charAt(i10);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderD = C1633f.d(g());
            String strSubstring = str.substring(i10 + 1, i11 - 1);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderD.loadClass(w.C(strSubstring, '/', '.'));
            kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            kotlin.jvm.internal.l.f(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            Class clsW = w(i10 + 1, i11, str);
            p087dj.c cVar = p0.f85781a;
            kotlin.jvm.internal.l.g(clsW, "<this>");
            return Array.newInstance((Class<?>) clsW, 0).getClass();
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new h0("Unknown type prefix in the method signature: ".concat(str));
        }
    }
}
