package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<T> implements Ve.g, Ve.InterfaceC2603f, Ve.InterfaceC2601d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f24190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.F f24192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Exception f24196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24197h;

    public o(int r2, Ve.F r3) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f24190a = r0
            r1.f24191b = r2
            r1.f24192c = r3
            return
    }

    public final void a() {
            r6 = this;
            int r0 = r6.f24193d
            int r1 = r6.f24194e
            int r0 = r0 + r1
            int r1 = r6.f24195f
            int r0 = r0 + r1
            int r1 = r6.f24191b
            if (r0 != r1) goto L59
            java.lang.Exception r0 = r6.f24196g
            Ve.F r2 = r6.f24192c
            if (r0 == 0) goto L4d
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            int r3 = r6.f24194e
            java.lang.String r4 = java.lang.String.valueOf(r3)
            int r4 = r4.length()
            java.lang.String r5 = java.lang.String.valueOf(r1)
            int r4 = r4 + 8
            int r5 = r5.length()
            int r5 = r5 + r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r5 = r5 + 24
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = " out of "
            r4.append(r3)
            r4.append(r1)
            java.lang.String r1 = " underlying tasks failed"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.Exception r6 = r6.f24196g
            r0.<init>(r1, r6)
            r2.t(r0)
            return
        L4d:
            boolean r6 = r6.f24197h
            if (r6 == 0) goto L55
            r2.u()
            return
        L55:
            r6 = 0
            r2.r(r6)
        L59:
            return
    }

    @Override // Ve.InterfaceC2601d
    public final void onCanceled() {
            r3 = this;
            java.lang.Object r0 = r3.f24190a
            monitor-enter(r0)
            int r1 = r3.f24195f     // Catch: java.lang.Throwable -> L10
            r2 = 1
            int r1 = r1 + r2
            r3.f24195f = r1     // Catch: java.lang.Throwable -> L10
            r3.f24197h = r2     // Catch: java.lang.Throwable -> L10
            r3.a()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r3
    }

    @Override // Ve.InterfaceC2603f
    public final void onFailure(java.lang.Exception r3) {
            r2 = this;
            java.lang.Object r0 = r2.f24190a
            monitor-enter(r0)
            int r1 = r2.f24194e     // Catch: java.lang.Throwable -> L10
            int r1 = r1 + 1
            r2.f24194e = r1     // Catch: java.lang.Throwable -> L10
            r2.f24196g = r3     // Catch: java.lang.Throwable -> L10
            r2.a()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    @Override // Ve.g
    public final void onSuccess(T r2) {
            r1 = this;
            java.lang.Object r2 = r1.f24190a
            monitor-enter(r2)
            int r0 = r1.f24193d     // Catch: java.lang.Throwable -> Le
            int r0 = r0 + 1
            r1.f24193d = r0     // Catch: java.lang.Throwable -> Le
            r1.a()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            return
        Le:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r1
    }
}
