package p333q3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.O0<androidx.lifecycle.C> f69365a = null;

    static {
            r0 = 0
            java.lang.Class<androidx.lifecycle.C> r1 = androidx.lifecycle.C.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L2c
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "androidx.compose.ui.platform.AndroidCompositionLocals_androidKt"
            java.lang.String r3 = "getLocalLifecycleOwner"
            java.lang.Class r1 = r1.loadClass(r2)     // Catch: java.lang.Throwable -> L2c
            r2 = 0
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L2c
            java.lang.reflect.Method r1 = r1.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L2c
            java.lang.annotation.Annotation[] r3 = r1.getAnnotations()     // Catch: java.lang.Throwable -> L2c
            int r4 = r3.length     // Catch: java.lang.Throwable -> L2c
            r5 = r2
        L1f:
            if (r5 >= r4) goto L2e
            r6 = r3[r5]     // Catch: java.lang.Throwable -> L2c
            boolean r6 = r6 instanceof p020ai.InterfaceC2824d     // Catch: java.lang.Throwable -> L2c
            if (r6 == 0) goto L29
        L27:
            r1 = r0
            goto L3f
        L29:
            int r5 = r5 + 1
            goto L1f
        L2c:
            r1 = move-exception
            goto L3b
        L2e:
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r1 = r1.invoke(r0, r2)     // Catch: java.lang.Throwable -> L2c
            boolean r2 = r1 instanceof p506z0.O0     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L27
            z0.O0 r1 = (p506z0.O0) r1     // Catch: java.lang.Throwable -> L2c
            goto L3f
        L3b:
            ai.q$a r1 = p020ai.r.a(r1)
        L3f:
            boolean r2 = r1 instanceof ai.q.a
            if (r2 == 0) goto L44
            goto L45
        L44:
            r0 = r1
        L45:
            z0.O0 r0 = (p506z0.O0) r0
            if (r0 != 0) goto L56
            Rb.i r0 = new Rb.i
            r1 = 9
            r0.<init>(r1)
            z0.E1 r1 = new z0.E1
            r1.<init>(r0)
            r0 = r1
        L56:
            p333q3.c.f69365a = r0
            return
    }
}
