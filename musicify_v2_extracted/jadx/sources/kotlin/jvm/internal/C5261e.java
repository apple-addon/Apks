package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p020ai.InterfaceC2826f;

/* JADX INFO: renamed from: kotlin.jvm.internal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5261e implements p445vi.d<Object>, InterfaceC5260d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<Class<? extends InterfaceC2826f<?>>, Integer> f62983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, String> f62984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f62985d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f62986a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List listT = p042bi.o.t(p308oi.a.class, p308oi.l.class, p308oi.p.class, p308oi.q.class, p308oi.r.class, p308oi.s.class, p308oi.t.class, p308oi.u.class, p308oi.v.class, p308oi.w.class, p308oi.b.class, p308oi.c.class, p308oi.d.class, p308oi.e.class, p308oi.f.class, p308oi.g.class, p308oi.h.class, p308oi.i.class, p308oi.j.class, p308oi.k.class, p308oi.m.class, p308oi.n.class, p308oi.o.class);
        ArrayList arrayList = new ArrayList(p042bi.p.A(listT, 10));
        int i10 = 0;
        for (Object obj : listT) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f62983b = p042bi.H.y(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        l.f(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb2 = new StringBuilder("kotlin.jvm.internal.");
            l.d(str);
            sb2.append(Gj.A.f0('.', str, str));
            sb2.append("CompanionObject");
            Pair pair = new Pair(sb2.toString(), str.concat(".Companion"));
            map3.put(pair.getFirst(), pair.getSecond());
        }
        for (Map.Entry<Class<? extends InterfaceC2826f<?>>, Integer> entry : f62983b.entrySet()) {
            Class<? extends InterfaceC2826f<?>> key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            map3.put(key.getName(), "kotlin.Function" + iIntValue);
        }
        f62984c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p042bi.G.n(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key2 = entry2.getKey();
            String str2 = (String) entry2.getValue();
            l.d(str2);
            linkedHashMap.put(key2, Gj.A.f0('.', str2, str2));
        }
        f62985d = linkedHashMap;
    }

    public C5261e(Class<?> jClass) {
        l.g(jClass, "jClass");
        this.f62986a = jClass;
    }

    @Override // p445vi.d
    public final boolean c(Object obj) {
        Class<?> jClass = this.f62986a;
        l.g(jClass, "jClass");
        Map<Class<? extends InterfaceC2826f<?>>, Integer> map = f62983b;
        l.e(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = map.get(jClass);
        if (num != null) {
            return J.e(num.intValue(), obj);
        }
        if (jClass.isPrimitive()) {
            jClass = p287ni.a.i(p287ni.a.k(jClass));
        }
        return jClass.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5261e) && p287ni.a.i(this).equals(p287ni.a.i((p445vi.d) obj));
    }

    @Override // p445vi.d
    public final Collection<p445vi.g<Object>> f() {
        throw new p287ni.c();
    }

    @Override // kotlin.jvm.internal.InterfaceC5260d
    public final Class<?> g() {
        return this.f62986a;
    }

    @Override // p445vi.d
    public final String h() {
        String str;
        Class<?> jClass = this.f62986a;
        l.g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        boolean zIsArray = jClass.isArray();
        HashMap<String, String> map = f62984c;
        if (!zIsArray) {
            String str2 = map.get(jClass.getName());
            return str2 == null ? jClass.getCanonicalName() : str2;
        }
        Class<?> componentType = jClass.getComponentType();
        if (componentType.isPrimitive() && (str = map.get(componentType.getName())) != null) {
            strConcat = str.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    @Override // p445vi.d
    public final int hashCode() {
        return p287ni.a.i(this).hashCode();
    }

    @Override // p445vi.d
    public final String i() {
        String str;
        Class<?> jClass = this.f62986a;
        l.g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            boolean zIsArray = jClass.isArray();
            LinkedHashMap linkedHashMap = f62985d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(jClass.getName());
                return str2 == null ? jClass.getSimpleName() : str2;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return Gj.A.e0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return Gj.A.d0('$', simpleName, simpleName);
        }
        return Gj.A.e0(simpleName, enclosingConstructor.getName() + '$');
    }

    @Override // p445vi.d
    public final boolean q() {
        throw new p287ni.c();
    }

    public final String toString() {
        return this.f62986a + " (Kotlin reflection is not available)";
    }
}
