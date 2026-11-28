package Ki;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p020ai.InterfaceC2826f;

/* JADX INFO: renamed from: Ki.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1633f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<p445vi.d<? extends Object>> f11240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f11241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f11242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<Class<? extends InterfaceC2826f<?>>, Integer> f11243d;

    static {
        int i10 = 0;
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        List<p445vi.d<? extends Object>> listT = p042bi.o.t(h3.b(Boolean.TYPE), h3.b(Byte.TYPE), h3.b(Character.TYPE), h3.b(Double.TYPE), h3.b(Float.TYPE), h3.b(Integer.TYPE), h3.b(Long.TYPE), h3.b(Short.TYPE));
        f11240a = listT;
        List<p445vi.d<? extends Object>> list = listT;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            p445vi.d dVar = (p445vi.d) it.next();
            arrayList.add(new Pair(p287ni.a.i(dVar), p287ni.a.j(dVar)));
        }
        f11241b = p042bi.H.y(arrayList);
        List<p445vi.d<? extends Object>> list2 = f11240a;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            p445vi.d dVar2 = (p445vi.d) it2.next();
            arrayList2.add(new Pair(p287ni.a.j(dVar2), p287ni.a.i(dVar2)));
        }
        f11242c = p042bi.H.y(arrayList2);
        List listT2 = p042bi.o.t(p308oi.a.class, p308oi.l.class, p308oi.p.class, p308oi.q.class, p308oi.r.class, p308oi.s.class, p308oi.t.class, p308oi.u.class, p308oi.v.class, p308oi.w.class, p308oi.b.class, p308oi.c.class, p308oi.d.class, p308oi.e.class, p308oi.f.class, p308oi.g.class, p308oi.h.class, p308oi.i.class, p308oi.j.class, p308oi.k.class, p308oi.m.class, p308oi.n.class, p308oi.o.class);
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(listT2, 10));
        for (Object obj : listT2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f11243d = p042bi.H.y(arrayList3);
    }

    public static final p087dj.b a(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException(Hd.a.c(cls, "Can't compute ClassId for primitive type: "));
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException(Hd.a.c(cls, "Can't compute ClassId for array type: "));
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            p087dj.c cVar = new p087dj.c(cls.getName());
            return new p087dj.b(cVar.b(), dj.c.a.a(cVar.f56897a.f()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return a(declaringClass).d(p087dj.f.o(cls.getSimpleName()));
        }
        p087dj.c cVar2 = new p087dj.c(cls.getName());
        return new p087dj.b(cVar2.b(), cVar2.f56897a.f());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String b(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return Gj.w.C(cls.getName(), '.', '/');
            }
            return "L" + Gj.w.C(cls.getName(), '.', '/') + ';';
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
        throw new IllegalArgumentException(Hd.a.c(cls, "Unsupported primitive type: "));
    }

    public static final List<Type> c(Type type) {
        kotlin.jvm.internal.l.g(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return p042bi.x.f36258a;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return Fj.t.M(new Fj.f(Fj.p.x(C1631d.f11238a, type), C1632e.f11239a, Fj.s.f4504a));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        kotlin.jvm.internal.l.f(actualTypeArguments, "getActualTypeArguments(...)");
        return p042bi.n.m0(actualTypeArguments);
    }

    public static final ClassLoader d(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        kotlin.jvm.internal.l.f(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }
}
