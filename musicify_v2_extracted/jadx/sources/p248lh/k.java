package p248lh;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f64521b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f64522a = new ConcurrentHashMap();

    public final List<j> a(Class<?> cls) {
        List<j> list;
        m mVar;
        String name = cls.getName();
        HashMap map = f64521b;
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
                                mVar = m.PostThread;
                            } else if (strSubstring.equals("MainThread")) {
                                mVar = m.MainThread;
                            } else if (strSubstring.equals("BackgroundThread")) {
                                mVar = m.BackgroundThread;
                            } else if (strSubstring.equals("Async")) {
                                mVar = m.Async;
                            } else if (!this.f64522a.containsKey(superclass)) {
                                throw new d("Illegal onEvent method, check for typos: " + method);
                            }
                            Class<?> cls2 = parameterTypes[0];
                            sb2.setLength(0);
                            sb2.append(name3);
                            sb2.append('>');
                            sb2.append(cls2.getName());
                            if (hashSet.add(sb2.toString())) {
                                arrayList.add(new j(method, mVar, cls2));
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f64522a.containsKey(superclass)) {
                        b bVar = b.f64481o;
                        superclass.toString();
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            throw new d("Subscriber " + cls + " has no public methods called onEvent");
        }
        HashMap map2 = f64521b;
        synchronized (map2) {
            map2.put(name, arrayList);
        }
        return arrayList;
    }
}
