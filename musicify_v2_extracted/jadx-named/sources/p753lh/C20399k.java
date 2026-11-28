package p753lh;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: lh.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20399k {

    /* JADX INFO: renamed from: b */
    public static final HashMap f66167b = new HashMap();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f66168a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final List<C20398j> m26878a(Class<?> cls) {
        List<C20398j> list;
        EnumC20401m enumC20401m;
        String name = cls.getName();
        HashMap map = f66167b;
        synchronized (map) {
            list = (List) map.get(name);
        }
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb2 = new StringBuilder();
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            String name2 = superclass.getName();
            if (name2.startsWith("java.") || name2.startsWith("javax.") || name2.startsWith("android.")) {
                break;
            }
            for (Method method : superclass.getDeclaredMethods()) {
                String name3 = method.getName();
                if (name3.startsWith("onEvent")) {
                    int modifiers = method.getModifiers();
                    if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == 1) {
                            String strSubstring = name3.substring(7);
                            if (strSubstring.length() == 0) {
                                enumC20401m = EnumC20401m.PostThread;
                            } else if (strSubstring.equals("MainThread")) {
                                enumC20401m = EnumC20401m.MainThread;
                            } else if (strSubstring.equals("BackgroundThread")) {
                                enumC20401m = EnumC20401m.BackgroundThread;
                            } else if (strSubstring.equals("Async")) {
                                enumC20401m = EnumC20401m.Async;
                            } else if (!this.f66168a.containsKey(superclass)) {
                                throw new C20392d("Illegal onEvent method, check for typos: " + method);
                            }
                            Class<?> cls2 = parameterTypes[0];
                            sb2.setLength(0);
                            sb2.append(name3);
                            sb2.append('>');
                            sb2.append(cls2.getName());
                            if (hashSet.add(sb2.toString())) {
                                arrayList.add(new C20398j(method, enumC20401m, cls2));
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f66168a.containsKey(superclass)) {
                        C20390b c20390b = C20390b.f66126o;
                        superclass.toString();
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            throw new C20392d("Subscriber " + cls + " has no public methods called onEvent");
        }
        HashMap map2 = f66167b;
        synchronized (map2) {
            map2.put(name, arrayList);
        }
        return arrayList;
    }
}
