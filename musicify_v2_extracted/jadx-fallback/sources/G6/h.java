package G6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Dh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D6.a<?> f5061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E6.a f5062b;

    public h(D6.a<?> r1, E6.a r2) {
            r0 = this;
            r0.<init>()
            r0.f5061a = r1
            r0.f5062b = r2
            return
    }

    @Override // Dh.a
    public final void run() throws java.lang.Exception {
            r3 = this;
            D6.a<?> r0 = r3.f5061a
            r0.p()
            D6.a<?> r0 = r3.f5061a
            E6.a r3 = r3.f5062b
            monitor-enter(r3)
            java.lang.Object r1 = r3.f3198a     // Catch: java.lang.Throwable -> L28
            java.util.HashSet r1 = (java.util.HashSet) r1     // Catch: java.lang.Throwable -> L28
            boolean r2 = r1.contains(r0)     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L17
            r1.remove(r0)     // Catch: java.lang.Throwable -> L28
        L17:
            r0.p()     // Catch: java.lang.Throwable -> L28
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L28
            java.lang.Object r0 = r3.f3198a     // Catch: java.lang.Throwable -> L25
            java.util.HashSet r0 = (java.util.HashSet) r0     // Catch: java.lang.Throwable -> L25
            r0.size()     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)
            return
        L25:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r0     // Catch: java.lang.Throwable -> L28
        L28:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r0
    }
}
