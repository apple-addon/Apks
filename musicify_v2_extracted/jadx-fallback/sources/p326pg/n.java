package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Mg.d, Mg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f68591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayDeque f68592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p345qg.p f68593c;

    public n(p345qg.p r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f68591a = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.f68592b = r0
            r1.f68593c = r2
            return
    }

    @Override // Mg.d
    public final synchronized void a(Mg.b r3) {
            r2 = this;
            java.lang.Class<kg.b> r0 = p229kg.b.class
            monitor-enter(r2)
            r3.getClass()     // Catch: java.lang.Throwable -> L27
            java.util.HashMap r1 = r2.f68591a     // Catch: java.lang.Throwable -> L27
            boolean r1 = r1.containsKey(r0)     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L10
            monitor-exit(r2)
            return
        L10:
            java.util.HashMap r1 = r2.f68591a     // Catch: java.lang.Throwable -> L27
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L27
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1     // Catch: java.lang.Throwable -> L27
            r1.remove(r3)     // Catch: java.lang.Throwable -> L27
            boolean r3 = r1.isEmpty()     // Catch: java.lang.Throwable -> L27
            if (r3 == 0) goto L29
            java.util.HashMap r3 = r2.f68591a     // Catch: java.lang.Throwable -> L27
            r3.remove(r0)     // Catch: java.lang.Throwable -> L27
            goto L29
        L27:
            r3 = move-exception
            goto L2b
        L29:
            monitor-exit(r2)
            return
        L2b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            throw r3
    }

    @Override // Mg.d
    public final synchronized void b(java.util.concurrent.Executor r4, Mg.b r5) {
            r3 = this;
            java.lang.Class<kg.b> r0 = p229kg.b.class
            monitor-enter(r3)
            r4.getClass()     // Catch: java.lang.Throwable -> L19
            java.util.HashMap r1 = r3.f68591a     // Catch: java.lang.Throwable -> L19
            boolean r1 = r1.containsKey(r0)     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L1b
            java.util.HashMap r1 = r3.f68591a     // Catch: java.lang.Throwable -> L19
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L19
            r2.<init>()     // Catch: java.lang.Throwable -> L19
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L19
            goto L1b
        L19:
            r4 = move-exception
            goto L28
        L1b:
            java.util.HashMap r1 = r3.f68591a     // Catch: java.lang.Throwable -> L19
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L19
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> L19
            r0.put(r5, r4)     // Catch: java.lang.Throwable -> L19
            monitor-exit(r3)
            return
        L28:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L19
            throw r4
    }

    @Override // Mg.d
    public final void c(com.google.firebase.messaging.k r2) {
            r1 = this;
            qg.p r0 = r1.f68593c
            r1.b(r0, r2)
            return
    }
}
