package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C2906d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2906d f31537c = new C2906d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f31538a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f31539b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f31540a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f31541b;

        public a(HashMap map) {
            this.f31541b = map;
            for (Map.Entry entry : map.entrySet()) {
                AbstractC2922u.a aVar = (AbstractC2922u.a) entry.getValue();
                List arrayList = (List) this.f31540a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f31540a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        public static void a(List list, C c10, AbstractC2922u.a aVar, B b10) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar = (b) list.get(size);
                    bVar.getClass();
                    try {
                        int i10 = bVar.f31542a;
                        Method method = bVar.f31543b;
                        if (i10 == 0) {
                            method.invoke(b10, new Object[0]);
                        } else if (i10 == 1) {
                            method.invoke(b10, c10);
                        } else if (i10 == 2) {
                            method.invoke(b10, c10, aVar);
                        }
                    } catch (IllegalAccessException e10) {
                        throw new RuntimeException(e10);
                    } catch (InvocationTargetException e11) {
                        throw new RuntimeException("Failed to call observer method", e11.getCause());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.d$b */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f31543b;

        public b(Method method, int i10) {
            this.f31542a = i10;
            this.f31543b = method;
            method.setAccessible(true);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f31542a == bVar.f31542a && this.f31543b.getName().equals(bVar.f31543b.getName());
        }

        public final int hashCode() {
            return this.f31543b.getName().hashCode() + (this.f31542a * 31);
        }
    }

    public static void b(HashMap map, b bVar, AbstractC2922u.a aVar, Class cls) {
        AbstractC2922u.a aVar2 = (AbstractC2922u.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f31543b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    public final a a(Class<?> cls, Method[] methodArr) {
        int i10;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f31538a;
        if (superclass != null) {
            a aVarA = (a) map2.get(superclass);
            if (aVarA == null) {
                aVarA = a(superclass, null);
            }
            map.putAll(aVarA.f31541b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            a aVarA2 = (a) map2.get(cls2);
            if (aVarA2 == null) {
                aVarA2 = a(cls2, null);
            }
            for (Map.Entry entry : aVarA2.f31541b.entrySet()) {
                b(map, (b) entry.getKey(), (AbstractC2922u.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e10) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
            }
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            L l = (L) method.getAnnotation(L.class);
            if (l != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!C.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                AbstractC2922u.a aVarValue = l.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC2922u.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC2922u.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new b(method, i10), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        map2.put(cls, aVar);
        this.f31539b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }
}
