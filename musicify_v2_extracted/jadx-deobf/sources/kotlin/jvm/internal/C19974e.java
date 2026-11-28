package kotlin.jvm.internal;

import ai.InterfaceC8529f;
import bi.C10055G;
import bi.C10056H;
import bi.C10076o;
import bi.C10077p;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import ni.C20883a;
import ni.C20885c;
import p149Gj.C1708A;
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
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: kotlin.jvm.internal.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19974e implements InterfaceC23815d<Object>, InterfaceC19973d {

    /* JADX INFO: renamed from: b */
    public static final Map<Class<? extends InterfaceC8529f<?>>, Integer> f64601b;

    /* JADX INFO: renamed from: c */
    public static final HashMap<String, String> f64602c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f64603d;

    /* JADX INFO: renamed from: a */
    public final Class<?> f64604a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List listM14390t = C10076o.m14390t(InterfaceC21222a.class, InterfaceC21233l.class, InterfaceC21237p.class, InterfaceC21238q.class, InterfaceC21239r.class, InterfaceC21240s.class, InterfaceC21241t.class, InterfaceC21242u.class, InterfaceC21243v.class, InterfaceC21244w.class, InterfaceC21223b.class, InterfaceC21224c.class, InterfaceC21225d.class, InterfaceC21226e.class, InterfaceC21227f.class, InterfaceC21228g.class, InterfaceC21229h.class, InterfaceC21230i.class, InterfaceC21231j.class, InterfaceC21232k.class, InterfaceC21234m.class, InterfaceC21235n.class, InterfaceC21236o.class);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listM14390t, 10));
        int i10 = 0;
        for (Object obj : listM14390t) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f64601b = C10056H.m14330y(arrayList);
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
        C19981l.m26524f(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb2 = new StringBuilder("kotlin.jvm.internal.");
            C19981l.m26522d(str);
            sb2.append(C1708A.m2875f0('.', str, str));
            sb2.append("CompanionObject");
            Pair pair = new Pair(sb2.toString(), str.concat(".Companion"));
            map3.put(pair.getFirst(), pair.getSecond());
        }
        for (Map.Entry<Class<? extends InterfaceC8529f<?>>, Integer> entry : f64601b.entrySet()) {
            Class<? extends InterfaceC8529f<?>> key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            map3.put(key.getName(), "kotlin.Function" + iIntValue);
        }
        f64602c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key2 = entry2.getKey();
            String str2 = (String) entry2.getValue();
            C19981l.m26522d(str2);
            linkedHashMap.put(key2, C1708A.m2875f0('.', str2, str2));
        }
        f64603d = linkedHashMap;
    }

    public C19974e(Class<?> jClass) {
        C19981l.m26525g(jClass, "jClass");
        this.f64604a = jClass;
    }

    @Override // vi.InterfaceC23815d
    /* JADX INFO: renamed from: c */
    public final boolean mo26512c(Object obj) {
        Class<?> jClass = this.f64604a;
        C19981l.m26525g(jClass, "jClass");
        Map<Class<? extends InterfaceC8529f<?>>, Integer> map = f64601b;
        C19981l.m26523e(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = map.get(jClass);
        if (num != null) {
            return C19968J.m26507e(num.intValue(), obj);
        }
        if (jClass.isPrimitive()) {
            jClass = C20883a.m27452i(C20883a.m27454k(jClass));
        }
        return jClass.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C19974e) && C20883a.m27452i(this).equals(C20883a.m27452i((InterfaceC23815d) obj));
    }

    @Override // vi.InterfaceC23815d
    /* JADX INFO: renamed from: f */
    public final Collection<InterfaceC23818g<Object>> mo26513f() {
        throw new C20885c();
    }

    @Override // kotlin.jvm.internal.InterfaceC19973d
    /* JADX INFO: renamed from: g */
    public final Class<?> mo26511g() {
        return this.f64604a;
    }

    @Override // vi.InterfaceC23815d
    /* JADX INFO: renamed from: h */
    public final String mo26514h() {
        String str;
        Class<?> jClass = this.f64604a;
        C19981l.m26525g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        boolean zIsArray = jClass.isArray();
        HashMap<String, String> map = f64602c;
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

    @Override // vi.InterfaceC23815d
    public final int hashCode() {
        return C20883a.m27452i(this).hashCode();
    }

    @Override // vi.InterfaceC23815d
    /* JADX INFO: renamed from: i */
    public final String mo26515i() {
        String str;
        Class<?> jClass = this.f64604a;
        C19981l.m26525g(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            boolean zIsArray = jClass.isArray();
            LinkedHashMap linkedHashMap = f64603d;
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
            return C1708A.m2874e0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return C1708A.m2873d0('$', simpleName, simpleName);
        }
        return C1708A.m2874e0(simpleName, enclosingConstructor.getName() + '$');
    }

    @Override // vi.InterfaceC23815d
    /* JADX INFO: renamed from: q */
    public final boolean mo26516q() {
        throw new C20885c();
    }

    public final String toString() {
        return this.f64604a + " (Kotlin reflection is not available)";
    }
}
