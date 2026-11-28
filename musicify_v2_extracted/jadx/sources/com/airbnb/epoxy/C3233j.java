package com.airbnb.epoxy;

import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.airbnb.epoxy.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3233j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f37494a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NoOpControllerHelper f37495b = new NoOpControllerHelper();

    public static Constructor<?> a(Class<?> cls) {
        Constructor<?> constructorA;
        LinkedHashMap linkedHashMap = f37494a;
        Constructor<?> constructor = (Constructor) linkedHashMap.get(cls);
        if (constructor != null || linkedHashMap.containsKey(cls)) {
            return constructor;
        }
        String name = cls.getName();
        if (name.startsWith("android.") || name.startsWith("java.")) {
            return null;
        }
        try {
            constructorA = Class.forName(name.concat("_EpoxyHelper")).getConstructor(cls);
        } catch (ClassNotFoundException unused) {
            constructorA = a(cls.getSuperclass());
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Unable to find Epoxy Helper constructor for ".concat(name), e10);
        }
        linkedHashMap.put(cls, constructorA);
        return constructorA;
    }
}
