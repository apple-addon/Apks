package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ClassLoader f5035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F5.d f5036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E5.b f5037c;

    public g(java.lang.ClassLoader r1, F5.d r2) {
            r0 = this;
            r0.<init>()
            r0.f5035a = r1
            r0.f5036b = r2
            E5.b r2 = new E5.b
            r2.<init>(r1)
            r0.f5037c = r2
            return
    }

    public static final boolean e(G5.g r3) {
            java.lang.Class r3 = r3.b()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Class<androidx.window.extensions.core.util.function.Consumer> r1 = androidx.window.extensions.core.util.function.Consumer.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1}
            java.lang.String r1 = "addWindowLayoutInfoListener"
            java.lang.reflect.Method r0 = r3.getMethod(r1, r0)
            java.lang.Class<androidx.window.extensions.core.util.function.Consumer> r1 = androidx.window.extensions.core.util.function.Consumer.class
            java.lang.Class[] r1 = new java.lang.Class[]{r1}
            java.lang.String r2 = "removeWindowLayoutInfoListener"
            java.lang.reflect.Method r3 = r3.getMethod(r2, r1)
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r0)
            if (r0 == 0) goto L3a
            kotlin.jvm.internal.l.d(r3)
            int r3 = r3.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isPublic(r3)
            if (r3 == 0) goto L3a
            r3 = 1
            return r3
        L3a:
            r3 = 0
            return r3
    }

    public final androidx.window.extensions.layout.WindowLayoutComponent a() {
            r4 = this;
            E5.b r0 = r4.f5037c
            r0.getClass()
            r1 = 0
            java.lang.Object r2 = r0.f3194a     // Catch: java.lang.Throwable -> L8c
            java.lang.ClassLoader r2 = (java.lang.ClassLoader) r2     // Catch: java.lang.Throwable -> L8c
            java.lang.String r3 = "androidx.window.extensions.WindowExtensionsProvider"
            java.lang.Class r2 = r2.loadClass(r3)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r3 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L8c
            E5.a r2 = new E5.a
            r3 = 0
            r2.<init>(r0, r3)
            java.lang.String r0 = "WindowExtensionsProvider#getWindowExtensions is not valid"
            boolean r0 = D1.c.x(r0, r2)
            if (r0 == 0) goto L8c
            Aa.e r0 = new Aa.e
            r2 = 1
            r0.<init>(r4, r2)
            java.lang.String r2 = "WindowExtensions#getWindowLayoutComponent is not valid"
            boolean r0 = D1.c.x(r2, r0)
            if (r0 == 0) goto L8c
            Aa.f r0 = new Aa.f
            r2 = 1
            r0.<init>(r4, r2)
            java.lang.String r2 = "FoldingFeature class is not valid"
            boolean r0 = D1.c.x(r2, r0)
            if (r0 == 0) goto L8c
            F5.f r0 = F5.f.f3888a
            r0.getClass()
            int r0 = F5.f.a()
            r2 = 1
            if (r0 >= r2) goto L4c
            goto L8c
        L4c:
            if (r0 != r2) goto L53
            boolean r1 = r4.c()
            goto L8c
        L53:
            r3 = 5
            if (r0 >= r3) goto L5b
            boolean r1 = r4.d()
            goto L8c
        L5b:
            boolean r0 = r4.d()
            if (r0 == 0) goto L8c
            G5.d r0 = new G5.d
            r3 = 0
            r0.<init>(r4, r3)
            java.lang.String r3 = "DisplayFoldFeature is not valid"
            boolean r0 = D1.c.x(r3, r0)
            if (r0 == 0) goto L8c
            Ba.A r0 = new Ba.A
            r3 = 1
            r0.<init>(r4, r3)
            java.lang.String r3 = "SupportedWindowFeatures is not valid"
            boolean r0 = D1.c.x(r3, r0)
            if (r0 == 0) goto L8c
            G5.e r0 = new G5.e
            r3 = 0
            r0.<init>(r4, r3)
            java.lang.String r4 = "WindowLayoutComponent#getSupportedWindowFeatures is not valid"
            boolean r4 = D1.c.x(r4, r0)
            if (r4 == 0) goto L8c
            r1 = r2
        L8c:
            r4 = 0
            if (r1 == 0) goto L97
            androidx.window.extensions.WindowExtensions r0 = androidx.window.extensions.WindowExtensionsProvider.getWindowExtensions()     // Catch: java.lang.UnsupportedOperationException -> L97
            androidx.window.extensions.layout.WindowLayoutComponent r4 = r0.getWindowLayoutComponent()     // Catch: java.lang.UnsupportedOperationException -> L97
        L97:
            return r4
    }

    public final java.lang.Class<?> b() {
            r1 = this;
            java.lang.ClassLoader r1 = r1.f5035a
            java.lang.String r0 = "androidx.window.extensions.layout.WindowLayoutComponent"
            java.lang.Class r1 = r1.loadClass(r0)
            java.lang.String r0 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final boolean c() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WindowLayoutComponent#addWindowLayoutInfoListener("
            r0.<init>(r1)
            java.lang.Class<android.app.Activity> r1 = android.app.Activity.class
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ", java.util.function.Consumer) is not valid"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            G5.f r1 = new G5.f
            r2 = 0
            r1.<init>(r3, r2)
            boolean r3 = D1.c.x(r0, r1)
            return r3
    }

    public final boolean d() {
            r3 = this;
            boolean r0 = r3.c()
            if (r0 == 0) goto L2d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WindowLayoutComponent#addWindowLayoutInfoListener("
            r0.<init>(r1)
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ", androidx.window.extensions.core.util.function.Consumer) is not valid"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            Ba.J r1 = new Ba.J
            r2 = 1
            r1.<init>(r3, r2)
            boolean r3 = D1.c.x(r0, r1)
            if (r3 == 0) goto L2d
            r3 = 1
            return r3
        L2d:
            r3 = 0
            return r3
    }
}
