package p980yi;

import bi.C10083v;
import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18164c;
import dj.C18167f;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import kotlin.jvm.internal.InterfaceC19973d;
import p067D1.C0748c;
import p106Ei.C1162q;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p149Gj.C1708A;
import p149Gj.C1723n;
import p149Gj.C1732w;
import p168Hi.C2023o;
import p210Ji.C2933e;
import p231Ki.C3361f;
import p238L4.C3466h;
import p679hi.InterfaceC18961a;
import p782nj.InterfaceC20897l;
import p782nj.InterfaceC20900o;
import p918vj.C23847k;
import vi.InterfaceC23815d;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25437E implements InterfaceC19973d {

    /* JADX INFO: renamed from: a */
    public static final C1723n f87548a = new C1723n("<v#(\\d+)>");

    /* JADX INFO: renamed from: yi.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class a {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ InterfaceC23823l<Object>[] f87549b = {C19965G.f64588a.mo26499g(new C19993x(a.class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", 0))};

        /* JADX INFO: renamed from: a */
        public final C25477j0.a f87550a;

        public a(AbstractC25437E abstractC25437E) {
            this.f87550a = C25477j0.m31609a(null, new C23847k(abstractC25437E, 1));
        }
    }

    /* JADX INFO: renamed from: yi.E$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final ArrayList f87551a;

        /* JADX INFO: renamed from: b */
        public final Class<?> f87552b;

        public b(Class cls, ArrayList arrayList) {
            this.f87551a = arrayList;
            this.f87552b = cls;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: yi.E$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(cVarArr);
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

    /* JADX INFO: renamed from: yi.E$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends C3466h {
        @Override // p238L4.C3466h, p106Ei.InterfaceC1154m
        /* JADX INFO: renamed from: n */
        public final Object mo1902n(C2023o c2023o, Object obj) {
            Unit data = (Unit) obj;
            C19981l.m26525g(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + c2023o);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m31571j(ArrayList arrayList, ArrayList arrayList2, boolean z10) {
        boolean zM26521c = C19981l.m26521c(C10083v.m14457m0(arrayList2), C19976g.class);
        List listSubList = arrayList2;
        if (zM26521c) {
            listSubList = arrayList2.subList(0, arrayList2.size() - 1);
        }
        arrayList.addAll(listSubList);
        int size = (listSubList.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class TYPE = Integer.TYPE;
            C19981l.m26524f(TYPE, "TYPE");
            arrayList.add(TYPE);
        }
        arrayList.add(z10 ? C19976g.class : Object.class);
    }

    /* JADX INFO: renamed from: u */
    public static Method m31572u(Class cls, String str, Class[] clsArr, Class cls2, boolean z10) {
        Class clsM4763i;
        Method methodM31572u;
        if (z10) {
            clsArr[0] = cls;
        }
        Method methodM31574y = m31574y(cls, str, clsArr, cls2);
        if (methodM31574y != null) {
            return methodM31574y;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodM31572u = m31572u(superclass, str, clsArr, cls2, z10)) != null) {
            return methodM31572u;
        }
        C19971b c19971bM1378s = C0748c.m1378s(cls.getInterfaces());
        while (c19971bM1378s.hasNext()) {
            Class cls3 = (Class) c19971bM1378s.next();
            C19981l.m26522d(cls3);
            Method methodM31572u2 = m31572u(cls3, str, clsArr, cls2, z10);
            if (methodM31572u2 != null) {
                return methodM31572u2;
            }
            if (z10 && (clsM4763i = C2933e.m4763i(C3361f.m5238d(cls3), cls3.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = cls3;
                Method methodM31574y2 = m31574y(clsM4763i, str, clsArr, cls2);
                if (methodM31574y2 != null) {
                    return methodM31574y2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static Constructor m31573x(Class cls, ArrayList arrayList) {
        try {
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static Method m31574y(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (C19981l.m26521c(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            C19981l.m26524f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (C19981l.m26521c(method.getName(), str) && C19981l.m26521c(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final Method m31575k(String name, String desc, boolean z10) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(mo26511g());
        }
        b bVarM31583v = m31583v(desc, true);
        m31571j(arrayList, bVarM31583v.f87551a, false);
        Class<?> clsMo31581s = mo31581s();
        String strConcat = name.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class<?> cls = bVarM31583v.f87552b;
        C19981l.m26522d(cls);
        return m31572u(clsMo31581s, strConcat, clsArr, cls, z10);
    }

    /* JADX INFO: renamed from: m */
    public final Method m31576m(String name, String desc) {
        Method methodM31572u;
        C19981l.m26525g(name, "name");
        C19981l.m26525g(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        b bVarM31583v = m31583v(desc, true);
        Class[] clsArr = (Class[]) bVarM31583v.f87551a.toArray(new Class[0]);
        Class<?> cls = bVarM31583v.f87552b;
        C19981l.m26522d(cls);
        Method methodM31572u2 = m31572u(mo31581s(), name, clsArr, cls, false);
        if (methodM31572u2 != null) {
            return methodM31572u2;
        }
        if (!mo31581s().isInterface() || (methodM31572u = m31572u(Object.class, name, clsArr, cls, false)) == null) {
            return null;
        }
        return methodM31572u;
    }

    /* JADX INFO: renamed from: n */
    public abstract Collection<InterfaceC1148j> mo31577n();

    /* JADX INFO: renamed from: o */
    public abstract Collection<InterfaceC1168v> mo31578o(C18167f c18167f);

    /* JADX INFO: renamed from: p */
    public abstract InterfaceC1124U mo31579p(int i10);

    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX INFO: renamed from: r */
    public final Collection<AbstractC25488p<?>> m31580r(InterfaceC20897l scope, c belonginess) {
        AbstractC25488p abstractC25488p;
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(belonginess, "belonginess");
        d dVar = new d(this);
        Collection<InterfaceC1150k> collectionM27462a = InterfaceC20900o.a.m27462a(scope, null, 3);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1150k interfaceC1150k : collectionM27462a) {
            if (interfaceC1150k instanceof InterfaceC1132b) {
                InterfaceC1132b interfaceC1132b = (InterfaceC1132b) interfaceC1150k;
                if (C19981l.m26521c(interfaceC1132b.getVisibility(), C1162q.f3467h)) {
                    abstractC25488p = null;
                } else {
                    InterfaceC1132b.a kind = interfaceC1132b.getKind();
                    kind.getClass();
                    if ((kind != InterfaceC1132b.a.FAKE_OVERRIDE) == (belonginess == c.DECLARED)) {
                        abstractC25488p = (AbstractC25488p) interfaceC1150k.mo1862D0(dVar, Unit.f64582a);
                    } else {
                        abstractC25488p = null;
                    }
                }
            } else {
                abstractC25488p = null;
            }
            if (abstractC25488p != null) {
                arrayList.add(abstractC25488p);
            }
        }
        return C10083v.m14426M0(arrayList);
    }

    /* JADX INFO: renamed from: s */
    public Class<?> mo31581s() {
        Class<?> clsMo26511g = mo26511g();
        List<InterfaceC23815d<? extends Object>> list = C3361f.f11366a;
        C19981l.m26525g(clsMo26511g, "<this>");
        Class<? extends Object> cls = C3361f.f11368c.get(clsMo26511g);
        return cls == null ? mo26511g() : cls;
    }

    /* JADX INFO: renamed from: t */
    public abstract Collection<InterfaceC1124U> mo31582t(C18167f c18167f);

    /* JADX INFO: renamed from: v */
    public final b m31583v(String str, boolean z10) {
        int iM2857N;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (str.charAt(i10) != ')') {
            int i11 = i10;
            while (str.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = str.charAt(i11);
            if (C1708A.m2850G("VZCBSIFJD", cCharAt)) {
                iM2857N = i11 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new C25473h0("Unknown type prefix in the method signature: ".concat(str));
                }
                iM2857N = C1708A.m2857N(str, ';', i10, 4) + 1;
            }
            arrayList.add(m31584w(i10, iM2857N, str));
            i10 = iM2857N;
        }
        return new b(z10 ? m31584w(i10 + 1, str.length(), str) : null, arrayList);
    }

    /* JADX INFO: renamed from: w */
    public final Class m31584w(int i10, int i11, String str) throws ClassNotFoundException {
        char cCharAt = str.charAt(i10);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderM5238d = C3361f.m5238d(mo26511g());
            String strSubstring = str.substring(i10 + 1, i11 - 1);
            C19981l.m26524f(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderM5238d.loadClass(C1732w.m2971C(strSubstring, '/', '.'));
            C19981l.m26524f(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            C19981l.m26524f(TYPE, "TYPE");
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
            Class clsM31584w = m31584w(i10 + 1, i11, str);
            C18164c c18164c = C25489p0.f87684a;
            C19981l.m26525g(clsM31584w, "<this>");
            return Array.newInstance((Class<?>) clsM31584w, 0).getClass();
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new C25473h0("Unknown type prefix in the method signature: ".concat(str));
        }
    }
}
