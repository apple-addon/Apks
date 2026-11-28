package Ki;

/* JADX INFO: renamed from: Ki.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1629b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Ki.C1629b.a f11229a;

    /* JADX INFO: renamed from: Ki.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f11230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Method f11231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.reflect.Method f11232c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.reflect.Method f11233d;

        public a(java.lang.reflect.Method r1, java.lang.reflect.Method r2, java.lang.reflect.Method r3, java.lang.reflect.Method r4) {
                r0 = this;
                r0.<init>()
                r0.f11230a = r1
                r0.f11231b = r2
                r0.f11232c = r3
                r0.f11233d = r4
                return
        }
    }

    public static Ki.C1629b.a a() {
            Ki.b$a r0 = Ki.C1629b.f11229a
            if (r0 != 0) goto L36
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            Ki.b$a r1 = new Ki.b$a     // Catch: java.lang.NoSuchMethodException -> L2d
            java.lang.String r2 = "isSealed"
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L2d
            java.lang.reflect.Method r2 = r0.getMethod(r2, r4)     // Catch: java.lang.NoSuchMethodException -> L2d
            java.lang.String r4 = "getPermittedSubclasses"
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L2d
            java.lang.reflect.Method r4 = r0.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L2d
            java.lang.String r5 = "isRecord"
            java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L2d
            java.lang.reflect.Method r5 = r0.getMethod(r5, r6)     // Catch: java.lang.NoSuchMethodException -> L2d
            java.lang.String r6 = "getRecordComponents"
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L2d
            java.lang.reflect.Method r0 = r0.getMethod(r6, r3)     // Catch: java.lang.NoSuchMethodException -> L2d
            r1.<init>(r2, r4, r5, r0)     // Catch: java.lang.NoSuchMethodException -> L2d
            goto L33
        L2d:
            Ki.b$a r1 = new Ki.b$a
            r0 = 0
            r1.<init>(r0, r0, r0, r0)
        L33:
            Ki.C1629b.f11229a = r1
            return r1
        L36:
            return r0
    }
}
