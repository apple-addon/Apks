package G6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Dh.e<Ah.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D6.a<?> f5063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E6.a f5064b;

    public i(D6.a<?> r1, E6.a r2) {
            r0 = this;
            r0.<init>()
            r0.f5063a = r1
            r0.f5064b = r2
            return
    }

    @Override // Dh.e
    public final void accept(Ah.b r2) throws java.lang.Throwable {
            r1 = this;
            Ah.b r2 = (Ah.b) r2
            D6.a<?> r0 = r1.f5063a
            r0.p()
            D6.a<?> r0 = r1.f5063a
            r0.s(r2)
            E6.a r2 = r1.f5064b
            D6.a<?> r1 = r1.f5063a
            monitor-enter(r2)
            java.lang.Object r0 = r2.f3198a     // Catch: java.lang.Throwable -> L23
            java.util.HashSet r0 = (java.util.HashSet) r0     // Catch: java.lang.Throwable -> L23
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L25
            java.lang.Object r0 = r2.f3198a     // Catch: java.lang.Throwable -> L23
            java.util.HashSet r0 = (java.util.HashSet) r0     // Catch: java.lang.Throwable -> L23
            r0.add(r1)     // Catch: java.lang.Throwable -> L23
            goto L25
        L23:
            r1 = move-exception
            goto L27
        L25:
            monitor-exit(r2)
            return
        L27:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r1
    }
}
