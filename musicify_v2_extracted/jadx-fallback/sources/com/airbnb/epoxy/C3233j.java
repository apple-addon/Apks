package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3233j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.LinkedHashMap f37494a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.airbnb.epoxy.NoOpControllerHelper f37495b = null;

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.airbnb.epoxy.C3233j.f37494a = r0
            com.airbnb.epoxy.NoOpControllerHelper r0 = new com.airbnb.epoxy.NoOpControllerHelper
            r0.<init>()
            com.airbnb.epoxy.C3233j.f37495b = r0
            return
    }

    public static java.lang.reflect.Constructor<?> a(java.lang.Class<?> r4) {
            java.lang.String r0 = "_EpoxyHelper"
            java.util.LinkedHashMap r1 = com.airbnb.epoxy.C3233j.f37494a
            java.lang.Object r2 = r1.get(r4)
            java.lang.reflect.Constructor r2 = (java.lang.reflect.Constructor) r2
            if (r2 != 0) goto L54
            boolean r3 = r1.containsKey(r4)
            if (r3 == 0) goto L13
            goto L54
        L13:
            java.lang.String r2 = r4.getName()
            java.lang.String r3 = "android."
            boolean r3 = r2.startsWith(r3)
            if (r3 != 0) goto L52
            java.lang.String r3 = "java."
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L28
            goto L52
        L28:
            java.lang.String r0 = r2.concat(r0)     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.ClassNotFoundException -> L46
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.ClassNotFoundException -> L46
            java.lang.Class[] r3 = new java.lang.Class[]{r4}     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.ClassNotFoundException -> L46
            java.lang.reflect.Constructor r0 = r0.getConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L39 java.lang.ClassNotFoundException -> L46
            goto L4e
        L39:
            r4 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Unable to find Epoxy Helper constructor for "
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1, r4)
            throw r0
        L46:
            java.lang.Class r0 = r4.getSuperclass()
            java.lang.reflect.Constructor r0 = a(r0)
        L4e:
            r1.put(r4, r0)
            return r0
        L52:
            r4 = 0
            return r4
        L54:
            return r2
    }
}
