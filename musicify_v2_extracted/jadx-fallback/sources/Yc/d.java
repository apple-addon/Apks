package Yc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public final class d {
    public static Yc.b a(java.lang.String r3) {
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L3d
            r0 = 0
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L2b
            java.lang.reflect.Constructor r2 = r3.getDeclaredConstructor(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L2b
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L2b
            java.lang.Object r3 = r2.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L25 java.lang.NoSuchMethodException -> L27 java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L2b
            boolean r0 = r3 instanceof Yc.b
            if (r0 == 0) goto L19
            Yc.b r3 = (Yc.b) r3
            return r3
        L19:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Expected instanceof GlideModule, but found: "
            java.lang.String r3 = G4.A.b(r3, r1)
            r0.<init>(r3)
            throw r0
        L25:
            r1 = move-exception
            goto L2d
        L27:
            r1 = move-exception
            goto L31
        L29:
            r1 = move-exception
            goto L35
        L2b:
            r1 = move-exception
            goto L39
        L2d:
            b(r3, r1)
            throw r0
        L31:
            b(r3, r1)
            throw r0
        L35:
            b(r3, r1)
            throw r0
        L39:
            b(r3, r1)
            throw r0
        L3d:
            r3 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unable to find GlideModule implementation"
            r0.<init>(r1, r3)
            throw r0
    }

    public static void b(java.lang.Class r2, java.lang.ReflectiveOperationException r3) {
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Unable to instantiate GlideModule implementation for "
            java.lang.String r2 = Hd.a.c(r2, r1)
            r0.<init>(r2, r3)
            throw r0
    }
}
