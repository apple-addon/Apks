package l5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.O0<p218k5.e> f63429a = null;

    static {
            r0 = 0
            java.lang.Class<k5.e> r1 = p218k5.e.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L31
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "androidx.compose.ui.platform.AndroidCompositionLocals_androidKt"
            java.lang.String r3 = "getLocalSavedStateRegistryOwner"
            java.lang.Class r1 = r1.loadClass(r2)     // Catch: java.lang.Throwable -> L31
            r2 = 0
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L31
            java.lang.reflect.Method r1 = r1.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L31
            java.lang.annotation.Annotation[] r3 = r1.getAnnotations()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = "getAnnotations(...)"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Throwable -> L31
            int r4 = r3.length     // Catch: java.lang.Throwable -> L31
            r5 = r2
        L24:
            if (r5 >= r4) goto L33
            r6 = r3[r5]     // Catch: java.lang.Throwable -> L31
            boolean r6 = r6 instanceof p020ai.InterfaceC2824d     // Catch: java.lang.Throwable -> L31
            if (r6 == 0) goto L2e
        L2c:
            r1 = r0
            goto L44
        L2e:
            int r5 = r5 + 1
            goto L24
        L31:
            r1 = move-exception
            goto L40
        L33:
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L31
            java.lang.Object r1 = r1.invoke(r0, r2)     // Catch: java.lang.Throwable -> L31
            boolean r2 = r1 instanceof p506z0.O0     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L2c
            z0.O0 r1 = (p506z0.O0) r1     // Catch: java.lang.Throwable -> L31
            goto L44
        L40:
            ai.q$a r1 = p020ai.r.a(r1)
        L44:
            boolean r2 = r1 instanceof ai.q.a
            if (r2 == 0) goto L49
            goto L4a
        L49:
            r0 = r1
        L4a:
            z0.O0 r0 = (p506z0.O0) r0
            if (r0 != 0) goto L5a
            com.apple.mediaservices.amsuikit.modalbottomsheet.c r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.c
            r1 = 1
            r0.<init>(r1)
            z0.E1 r1 = new z0.E1
            r1.<init>(r0)
            r0 = r1
        L5a:
            l5.a.f63429a = r0
            return
    }
}
