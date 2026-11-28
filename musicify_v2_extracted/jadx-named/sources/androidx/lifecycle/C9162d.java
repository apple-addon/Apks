package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C9162d {

    /* JADX INFO: renamed from: c */
    public static final C9162d f32002c = new C9162d();

    /* JADX INFO: renamed from: a */
    public final HashMap f32003a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f32004b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static class a {

        /* JADX INFO: renamed from: a */
        public final HashMap f32005a = new HashMap();

        /* JADX INFO: renamed from: b */
        public final HashMap f32006b;

        public a(HashMap map) {
            this.f32006b = map;
            for (Map.Entry entry : map.entrySet()) {
                AbstractC9187u.a aVar = (AbstractC9187u.a) entry.getValue();
                List arrayList = (List) this.f32005a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f32005a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m12811a(List list, InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar, InterfaceC9130B interfaceC9130B) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar = (b) list.get(size);
                    bVar.getClass();
                    try {
                        int i10 = bVar.f32007a;
                        Method method = bVar.f32008b;
                        if (i10 == 0) {
                            method.invoke(interfaceC9130B, new Object[0]);
                        } else if (i10 == 1) {
                            method.invoke(interfaceC9130B, interfaceC9131C);
                        } else if (i10 == 2) {
                            method.invoke(interfaceC9130B, interfaceC9131C, aVar);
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

        /* JADX INFO: renamed from: a */
        public final int f32007a;

        /* JADX INFO: renamed from: b */
        public final Method f32008b;

        public b(Method method, int i10) {
            this.f32007a = i10;
            this.f32008b = method;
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
            return this.f32007a == bVar.f32007a && this.f32008b.getName().equals(bVar.f32008b.getName());
        }

        public final int hashCode() {
            return this.f32008b.getName().hashCode() + (this.f32007a * 31);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m12809b(HashMap map, b bVar, AbstractC9187u.a aVar, Class cls) {
        AbstractC9187u.a aVar2 = (AbstractC9187u.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f32008b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    /* JADX INFO: renamed from: a */
    public final a m12810a(Class<?> cls, Method[] methodArr) {
        int i10;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f32003a;
        if (superclass != null) {
            a aVarM12810a = (a) map2.get(superclass);
            if (aVarM12810a == null) {
                aVarM12810a = m12810a(superclass, null);
            }
            map.putAll(aVarM12810a.f32006b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            a aVarM12810a2 = (a) map2.get(cls2);
            if (aVarM12810a2 == null) {
                aVarM12810a2 = m12810a(cls2, null);
            }
            for (Map.Entry entry : aVarM12810a2.f32006b.entrySet()) {
                m12809b(map, (b) entry.getKey(), (AbstractC9187u.a) entry.getValue(), cls);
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
            InterfaceC9142L interfaceC9142L = (InterfaceC9142L) method.getAnnotation(InterfaceC9142L.class);
            if (interfaceC9142L != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!InterfaceC9131C.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                AbstractC9187u.a aVarValue = interfaceC9142L.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC9187u.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC9187u.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m12809b(map, new b(method, i10), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        map2.put(cls, aVar);
        this.f32004b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }
}
