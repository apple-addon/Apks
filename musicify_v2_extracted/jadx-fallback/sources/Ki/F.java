package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends Ki.B implements Ui.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f11218a;

    public F(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = "recordComponent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11218a = r2
            return
    }

    @Override // Ki.B
    public final java.lang.reflect.Member H() {
            r7 = this;
            java.lang.Object r7 = r7.f11218a
            java.lang.String r0 = "recordComponent"
            kotlin.jvm.internal.l.g(r7, r0)
            Ki.a$a r0 = Ki.C1628a.f11226a
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L2f
            java.lang.Class r0 = r7.getClass()
            Ki.a$a r3 = new Ki.a$a     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.String r4 = "getType"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.reflect.Method r4 = r0.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.String r5 = "getAccessor"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.reflect.Method r0 = r0.getMethod(r5, r6)     // Catch: java.lang.NoSuchMethodException -> L28
            r3.<init>(r4, r0)     // Catch: java.lang.NoSuchMethodException -> L28
            r0 = r3
            goto L2d
        L28:
            Ki.a$a r0 = new Ki.a$a
            r0.<init>(r1, r1)
        L2d:
            Ki.C1628a.f11226a = r0
        L2f:
            java.lang.reflect.Method r0 = r0.f11228b
            if (r0 != 0) goto L34
            goto L42
        L34:
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.Object r7 = r0.invoke(r7, r1)
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.reflect.Method"
            kotlin.jvm.internal.l.e(r7, r0)
            r1 = r7
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
        L42:
            if (r1 == 0) goto L45
            return r1
        L45:
            java.lang.NoSuchMethodError r7 = new java.lang.NoSuchMethodError
            java.lang.String r0 = "Can't find `getAccessor` method"
            r7.<init>(r0)
            throw r7
    }

    @Override // Ui.v
    public final Ui.w getType() {
            r7 = this;
            java.lang.Object r7 = r7.f11218a
            java.lang.String r0 = "recordComponent"
            kotlin.jvm.internal.l.g(r7, r0)
            Ki.a$a r0 = Ki.C1628a.f11226a
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L2f
            java.lang.Class r0 = r7.getClass()
            Ki.a$a r3 = new Ki.a$a     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.String r4 = "getType"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.reflect.Method r4 = r0.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.String r5 = "getAccessor"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.reflect.Method r0 = r0.getMethod(r5, r6)     // Catch: java.lang.NoSuchMethodException -> L28
            r3.<init>(r4, r0)     // Catch: java.lang.NoSuchMethodException -> L28
            r0 = r3
            goto L2d
        L28:
            Ki.a$a r0 = new Ki.a$a
            r0.<init>(r1, r1)
        L2d:
            Ki.C1628a.f11226a = r0
        L2f:
            java.lang.reflect.Method r0 = r0.f11227a
            if (r0 != 0) goto L34
            goto L42
        L34:
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.Object r7 = r0.invoke(r7, r1)
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Class<*>"
            kotlin.jvm.internal.l.e(r7, r0)
            r1 = r7
            java.lang.Class r1 = (java.lang.Class) r1
        L42:
            if (r1 == 0) goto L4a
            Ki.v r7 = new Ki.v
            r7.<init>(r1)
            return r7
        L4a:
            java.lang.NoSuchMethodError r7 = new java.lang.NoSuchMethodError
            java.lang.String r0 = "Can't find `getType` method"
            r7.<init>(r0)
            throw r7
    }
}
