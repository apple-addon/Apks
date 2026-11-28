package com.airbnb.epoxy;

import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.airbnb.epoxy.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10428j {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f38082a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public static final NoOpControllerHelper f38083b = new NoOpControllerHelper();

    /* JADX INFO: renamed from: a */
    public static Constructor<?> m14954a(Class<?> cls) {
        Constructor<?> constructorM14954a;
        LinkedHashMap linkedHashMap = f38082a;
        Constructor<?> constructor = (Constructor) linkedHashMap.get(cls);
        if (constructor != null || linkedHashMap.containsKey(cls)) {
            return constructor;
        }
        String name = cls.getName();
        if (name.startsWith("android.") || name.startsWith("java.")) {
            return null;
        }
        try {
            constructorM14954a = Class.forName(name.concat("_EpoxyHelper")).getConstructor(cls);
        } catch (ClassNotFoundException unused) {
            constructorM14954a = m14954a(cls.getSuperclass());
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Unable to find Epoxy Helper constructor for ".concat(name), e10);
        }
        linkedHashMap.put(cls, constructorM14954a);
        return constructorM14954a;
    }
}
