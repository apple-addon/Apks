package D5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p016ae.n f2668a = null;

        static {
                ae.n r0 = new ae.n
                D5.i r1 = D5.h.b.f2669a
                org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface r1 = r1.getWebkitToCompatConverter()
                r0.<init>(r1)
                D5.h.a.f2668a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final D5.i f2669a = null;

        static {
                java.lang.reflect.InvocationHandler r0 = D5.h.a()     // Catch: java.lang.NoSuchMethodException -> L12 java.lang.ClassNotFoundException -> L19 java.lang.reflect.InvocationTargetException -> L21 java.lang.IllegalAccessException -> L28
                D5.j r1 = new D5.j
                java.lang.Class<org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface> r2 = org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface.class
                java.lang.Object r0 = yk.a.a(r2, r0)
                org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface r0 = (org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface) r0
                r1.<init>(r0)
                goto L1e
            L12:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0)
                throw r1
            L19:
                D5.e r1 = new D5.e
                r1.<init>()
            L1e:
                D5.h.b.f2669a = r1
                return
            L21:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0)
                throw r1
            L28:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0)
                throw r1
        }
    }

    public static java.lang.reflect.InvocationHandler a() throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.ClassNotFoundException, java.lang.NoSuchMethodException {
            java.lang.ClassLoader r0 = D5.b.b()
            java.lang.String r1 = "org.chromium.support_lib_glue.SupportLibReflectionUtil"
            r2 = 0
            java.lang.Class r0 = java.lang.Class.forName(r1, r2, r0)
            java.lang.String r1 = "createWebViewProviderFactory"
            java.lang.Class[] r3 = new java.lang.Class[r2]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r3)
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.reflect.InvocationHandler r0 = (java.lang.reflect.InvocationHandler) r0
            return r0
    }
}
