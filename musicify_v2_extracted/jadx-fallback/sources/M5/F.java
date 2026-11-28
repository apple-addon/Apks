package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class F {
    public abstract void a(android.content.Context r1, java.lang.String r2, androidx.work.WorkerParameters r3);

    public final androidx.work.c b(android.content.Context r4, java.lang.String r5, androidx.work.WorkerParameters r6) {
            r3 = this;
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "workerClassName"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "workerParameters"
            kotlin.jvm.internal.l.g(r6, r0)
            r3.a(r4, r5, r6)
            java.lang.Class r0 = java.lang.Class.forName(r5)     // Catch: java.lang.Throwable -> L73
            java.lang.Class<androidx.work.c> r1 = androidx.work.c.class
            java.lang.Class r0 = r0.asSubclass(r1)     // Catch: java.lang.Throwable -> L73
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L73
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.Class<androidx.work.WorkerParameters> r2 = androidx.work.WorkerParameters.class
            java.lang.Class[] r1 = new java.lang.Class[]{r1, r2}     // Catch: java.lang.Throwable -> L68
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r1)     // Catch: java.lang.Throwable -> L68
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r6}     // Catch: java.lang.Throwable -> L68
            java.lang.Object r4 = r0.newInstance(r4)     // Catch: java.lang.Throwable -> L68
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> L68
            androidx.work.c r4 = (androidx.work.c) r4     // Catch: java.lang.Throwable -> L68
            boolean r6 = r4.isUsed()
            if (r6 != 0) goto L3f
            return r4
        L3f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "WorkerFactory ("
            r4.<init>(r6)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            r4.append(r3)
            java.lang.String r3 = ") returned an instance of a ListenableWorker ("
            r4.append(r3)
            r4.append(r5)
            java.lang.String r3 = ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r3)
            throw r4
        L68:
            r3 = move-exception
            M5.r r4 = M5.r.a()
            int r5 = M5.G.f12246a
            r4.getClass()
            throw r3
        L73:
            r3 = move-exception
            M5.r r4 = M5.r.a()
            int r5 = M5.G.f12246a
            r4.getClass()
            throw r3
    }
}
