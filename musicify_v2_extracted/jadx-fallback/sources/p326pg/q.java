package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<T> implements Pg.b<java.util.Set<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.util.Set<Pg.b<T>> f68597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile java.util.Set<T> f68598b;

    public q() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // Pg.b
    public final java.lang.Object get() {
            r3 = this;
            java.util.Set<T> r0 = r3.f68598b
            if (r0 != 0) goto L40
            monitor-enter(r3)
            java.util.Set<T> r0 = r3.f68598b     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L3c
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L3a
            r0.<init>()     // Catch: java.lang.Throwable -> L3a
            java.util.Set r0 = java.util.Collections.newSetFromMap(r0)     // Catch: java.lang.Throwable -> L3a
            r3.f68598b = r0     // Catch: java.lang.Throwable -> L3a
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L3a
            java.util.Set<Pg.b<T>> r0 = r3.f68597a     // Catch: java.lang.Throwable -> L31
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L31
        L1b:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L33
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L31
            Pg.b r1 = (Pg.b) r1     // Catch: java.lang.Throwable -> L31
            java.util.Set<T> r2 = r3.f68598b     // Catch: java.lang.Throwable -> L31
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L31
            r2.add(r1)     // Catch: java.lang.Throwable -> L31
            goto L1b
        L31:
            r0 = move-exception
            goto L38
        L33:
            r0 = 0
            r3.f68597a = r0     // Catch: java.lang.Throwable -> L31
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
            goto L3c
        L38:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            throw r0     // Catch: java.lang.Throwable -> L3a
        L3a:
            r0 = move-exception
            goto L3e
        L3c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
            goto L40
        L3e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
            throw r0
        L40:
            java.util.Set<T> r3 = r3.f68598b
            java.util.Set r3 = java.util.Collections.unmodifiableSet(r3)
            return r3
    }
}
