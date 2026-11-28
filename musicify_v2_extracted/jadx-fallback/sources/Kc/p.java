package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p<Z> implements Kc.v<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kc.v<Z> f10915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Kc.m f10916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Kc.o f10917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10919g;

    public p(Kc.v r2, boolean r3, boolean r4, Kc.o r5, Kc.m r6) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f10915c = r2
            r1.f10913a = r3
            r1.f10914b = r4
            r1.f10917e = r5
            P0.o.h(r6, r0)
            r1.f10916d = r6
            return
    }

    public final synchronized void a() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f10919g     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Lf
            int r0 = r2.f10918f     // Catch: java.lang.Throwable -> Ld
            int r0 = r0 + 1
            r2.f10918f = r0     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r2)
            return
        Ld:
            r0 = move-exception
            goto L17
        Lf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Ld
            java.lang.String r1 = "Cannot acquire a recycled resource"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0     // Catch: java.lang.Throwable -> Ld
        L17:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }

    @Override // Kc.v
    public final synchronized void b() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.f10918f     // Catch: java.lang.Throwable -> L16
            if (r0 > 0) goto L22
            boolean r0 = r2.f10919g     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L1a
            r0 = 1
            r2.f10919g = r0     // Catch: java.lang.Throwable -> L16
            boolean r0 = r2.f10914b     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L18
            Kc.v<Z> r0 = r2.f10915c     // Catch: java.lang.Throwable -> L16
            r0.b()     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r0 = move-exception
            goto L2a
        L18:
            monitor-exit(r2)
            return
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = "Cannot recycle a resource that has already been recycled"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L16
            throw r0     // Catch: java.lang.Throwable -> L16
        L22:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = "Cannot recycle a resource while it is still acquired"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L16
            throw r0     // Catch: java.lang.Throwable -> L16
        L2a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r0
    }

    @Override // Kc.v
    public final java.lang.Class<Z> c() {
            r0 = this;
            Kc.v<Z> r0 = r0.f10915c
            java.lang.Class r0 = r0.c()
            return r0
    }

    public final void d() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.f10918f     // Catch: java.lang.Throwable -> L18
            if (r0 <= 0) goto L1a
            r1 = 1
            int r0 = r0 - r1
            r2.f10918f = r0     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto Lc
            goto Ld
        Lc:
            r1 = 0
        Ld:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L17
            Kc.m r0 = r2.f10916d
            Kc.o r1 = r2.f10917e
            r0.d(r1, r2)
        L17:
            return
        L18:
            r0 = move-exception
            goto L22
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = "Cannot release a recycled or not yet acquired resource"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L18
            throw r0     // Catch: java.lang.Throwable -> L18
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
    }

    @Override // Kc.v
    public final Z get() {
            r0 = this;
            Kc.v<Z> r0 = r0.f10915c
            java.lang.Object r0 = r0.get()
            return r0
    }

    @Override // Kc.v
    public final int getSize() {
            r0 = this;
            Kc.v<Z> r0 = r0.f10915c
            int r0 = r0.getSize()
            return r0
    }

    public final synchronized java.lang.String toString() {
            r2 = this;
            java.lang.String r0 = "EngineResource{isMemoryCacheable="
            monitor-enter(r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4a
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L4a
            boolean r0 = r2.f10913a     // Catch: java.lang.Throwable -> L4a
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = ", listener="
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            Kc.m r0 = r2.f10916d     // Catch: java.lang.Throwable -> L4a
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = ", key="
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            Kc.o r0 = r2.f10917e     // Catch: java.lang.Throwable -> L4a
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = ", acquired="
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            int r0 = r2.f10918f     // Catch: java.lang.Throwable -> L4a
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = ", isRecycled="
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            boolean r0 = r2.f10919g     // Catch: java.lang.Throwable -> L4a
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = ", resource="
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            Kc.v<Z> r0 = r2.f10915c     // Catch: java.lang.Throwable -> L4a
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r2)
            return r0
        L4a:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4a
            throw r0
    }
}
