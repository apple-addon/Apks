package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.List<java.lang.Class<?>> f31512a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.List<java.lang.Class<?>> f31513b = null;

    static {
            java.lang.Class<android.app.Application> r0 = android.app.Application.class
            java.lang.Class<androidx.lifecycle.SavedStateHandle> r1 = androidx.lifecycle.SavedStateHandle.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1}
            java.util.List r0 = p042bi.o.t(r0)
            androidx.lifecycle.X.f31512a = r0
            java.util.List r0 = Bd.c.l(r1)
            androidx.lifecycle.X.f31513b = r0
            return
    }

    public static final java.lang.reflect.Constructor a(java.util.List r6, java.lang.Class r7) {
            java.lang.String r0 = "signature"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.reflect.Constructor[] r0 = r7.getConstructors()
            java.lang.String r1 = "getConstructors(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r1 = r0.length
            r2 = 0
        L10:
            if (r2 >= r1) goto L5f
            r3 = r0[r2]
            java.lang.Class[] r4 = r3.getParameterTypes()
            java.lang.String r5 = "getParameterTypes(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.util.List r4 = p042bi.n.m0(r4)
            boolean r5 = r6.equals(r4)
            if (r5 == 0) goto L28
            return r3
        L28:
            int r3 = r6.size()
            int r5 = r4.size()
            if (r3 != r5) goto L5c
            r3 = r6
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r4.containsAll(r3)
            if (r3 != 0) goto L3c
            goto L5c
        L3c:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Class "
            r1.<init>(r2)
            java.lang.String r7 = r7.getSimpleName()
            r1.append(r7)
            java.lang.String r7 = " must have parameters in the proper order: "
            r1.append(r7)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            throw r0
        L5c:
            int r2 = r2 + 1
            goto L10
        L5f:
            r6 = 0
            return r6
    }

    public static final <T extends androidx.lifecycle.b0> T b(java.lang.Class<T> r2, java.lang.reflect.Constructor<T> r3, java.lang.Object... r4) {
            int r0 = r4.length     // Catch: java.lang.reflect.InvocationTargetException -> Lc java.lang.InstantiationException -> Le java.lang.IllegalAccessException -> L10
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)     // Catch: java.lang.reflect.InvocationTargetException -> Lc java.lang.InstantiationException -> Le java.lang.IllegalAccessException -> L10
            java.lang.Object r3 = r3.newInstance(r4)     // Catch: java.lang.reflect.InvocationTargetException -> Lc java.lang.InstantiationException -> Le java.lang.IllegalAccessException -> L10
            androidx.lifecycle.b0 r3 = (androidx.lifecycle.b0) r3     // Catch: java.lang.reflect.InvocationTargetException -> Lc java.lang.InstantiationException -> Le java.lang.IllegalAccessException -> L10
            return r3
        Lc:
            r3 = move-exception
            goto L12
        Le:
            r3 = move-exception
            goto L22
        L10:
            r3 = move-exception
            goto L3b
        L12:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = "An exception happened in constructor of "
            java.lang.String r2 = Hd.a.c(r2, r0)
            java.lang.Throwable r3 = r3.getCause()
            r4.<init>(r2, r3)
            throw r4
        L22:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "A "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " cannot be instantiated."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r4.<init>(r2, r3)
            throw r4
        L3b:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = "Failed to access "
            java.lang.String r2 = Hd.a.c(r2, r0)
            r4.<init>(r2, r3)
            throw r4
    }
}
