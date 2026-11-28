package p231Ki;

import ai.InterfaceC8529f;
import bi.C10056H;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10085x;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p128Fj.C1457f;
import p128Fj.C1467p;
import p128Fj.C1470s;
import p128Fj.C1471t;
import p149Gj.C1732w;
import p163Hd.C1938a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21223b;
import p803oi.InterfaceC21224c;
import p803oi.InterfaceC21225d;
import p803oi.InterfaceC21226e;
import p803oi.InterfaceC21227f;
import p803oi.InterfaceC21228g;
import p803oi.InterfaceC21229h;
import p803oi.InterfaceC21230i;
import p803oi.InterfaceC21231j;
import p803oi.InterfaceC21232k;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21234m;
import p803oi.InterfaceC21235n;
import p803oi.InterfaceC21236o;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p803oi.InterfaceC21240s;
import p803oi.InterfaceC21241t;
import p803oi.InterfaceC21242u;
import p803oi.InterfaceC21243v;
import p803oi.InterfaceC21244w;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ki.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3361f {

    /* JADX INFO: renamed from: a */
    public static final List<InterfaceC23815d<? extends Object>> f11366a;

    /* JADX INFO: renamed from: b */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f11367b;

    /* JADX INFO: renamed from: c */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f11368c;

    /* JADX INFO: renamed from: d */
    public static final Map<Class<? extends InterfaceC8529f<?>>, Integer> f11369d;

    static {
        int i10 = 0;
        C19966H c19966h = C19965G.f64588a;
        List<InterfaceC23815d<? extends Object>> listM14390t = C10076o.m14390t(c19966h.mo26494b(Boolean.TYPE), c19966h.mo26494b(Byte.TYPE), c19966h.mo26494b(Character.TYPE), c19966h.mo26494b(Double.TYPE), c19966h.mo26494b(Float.TYPE), c19966h.mo26494b(Integer.TYPE), c19966h.mo26494b(Long.TYPE), c19966h.mo26494b(Short.TYPE));
        f11366a = listM14390t;
        List<InterfaceC23815d<? extends Object>> list = listM14390t;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC23815d interfaceC23815d = (InterfaceC23815d) it.next();
            arrayList.add(new Pair(C20883a.m27452i(interfaceC23815d), C20883a.m27453j(interfaceC23815d)));
        }
        f11367b = C10056H.m14330y(arrayList);
        List<InterfaceC23815d<? extends Object>> list2 = f11366a;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC23815d interfaceC23815d2 = (InterfaceC23815d) it2.next();
            arrayList2.add(new Pair(C20883a.m27453j(interfaceC23815d2), C20883a.m27452i(interfaceC23815d2)));
        }
        f11368c = C10056H.m14330y(arrayList2);
        List listM14390t2 = C10076o.m14390t(InterfaceC21222a.class, InterfaceC21233l.class, InterfaceC21237p.class, InterfaceC21238q.class, InterfaceC21239r.class, InterfaceC21240s.class, InterfaceC21241t.class, InterfaceC21242u.class, InterfaceC21243v.class, InterfaceC21244w.class, InterfaceC21223b.class, InterfaceC21224c.class, InterfaceC21225d.class, InterfaceC21226e.class, InterfaceC21227f.class, InterfaceC21228g.class, InterfaceC21229h.class, InterfaceC21230i.class, InterfaceC21231j.class, InterfaceC21232k.class, InterfaceC21234m.class, InterfaceC21235n.class, InterfaceC21236o.class);
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(listM14390t2, 10));
        for (Object obj : listM14390t2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f11369d = C10056H.m14330y(arrayList3);
    }

    /* JADX INFO: renamed from: a */
    public static final C18163b m5235a(Class<?> cls) {
        C19981l.m26525g(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException(C1938a.m3233c(cls, "Can't compute ClassId for primitive type: "));
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException(C1938a.m3233c(cls, "Can't compute ClassId for array type: "));
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            C18164c c18164c = new C18164c(cls.getName());
            return new C18163b(c18164c.m24169b(), C18164c.a.m24171a(c18164c.f58406a.m24177f()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return m5235a(declaringClass).m24162d(C18167f.m24182o(cls.getSimpleName()));
        }
        C18164c c18164c2 = new C18164c(cls.getName());
        return new C18163b(c18164c2.m24169b(), c18164c2.f58406a.m24177f());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static final String m5236b(Class<?> cls) {
        C19981l.m26525g(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return C1732w.m2971C(cls.getName(), '.', '/');
            }
            return "L" + C1732w.m2971C(cls.getName(), '.', '/') + ';';
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException(C1938a.m3233c(cls, "Unsupported primitive type: "));
    }

    /* JADX INFO: renamed from: c */
    public static final List<Type> m5237c(Type type) {
        C19981l.m26525g(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return C10085x.f36819a;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return C1471t.m2521M(new C1457f(C1467p.m2508x(C3359d.f11364a, type), C3360e.f11365a, C1470s.f4524a));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        C19981l.m26524f(actualTypeArguments, "getActualTypeArguments(...)");
        return C10075n.m14379m0(actualTypeArguments);
    }

    /* JADX INFO: renamed from: d */
    public static final ClassLoader m5238d(Class<?> cls) {
        C19981l.m26525g(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        C19981l.m26524f(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }
}
