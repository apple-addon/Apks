package Ng;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Ng.g, Ng.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ng.d f13442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f13443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pg.b<Xg.g> f13444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Set<Ng.f> f13445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.Executor f13446e;

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public e(android.content.Context r2, java.lang.String r3, java.util.Set<Ng.f> r4, Pg.b<Xg.g> r5, java.util.concurrent.Executor r6) {
            r1 = this;
            Ng.d r0 = new Ng.d
            r0.<init>(r2, r3)
            r1.<init>()
            r1.f13442a = r0
            r1.f13445d = r4
            r1.f13446e = r6
            r1.f13444c = r5
            r1.f13443b = r2
            return
    }

    @Override // Ng.g
    public final Ve.F a() {
            r1 = this;
            android.content.Context r0 = r1.f13443b
            boolean r0 = p352r2.i.a(r0)
            if (r0 != 0) goto Lf
            java.lang.String r1 = ""
            Ve.F r1 = Ve.n.e(r1)
            return r1
        Lf:
            Ng.c r0 = new Ng.c
            r0.<init>(r1)
            java.util.concurrent.Executor r1 = r1.f13446e
            Ve.F r1 = Ve.n.c(r1, r0)
            return r1
    }

    @Override // Ng.h
    public final synchronized Ng.h.a b() {
            r4 = this;
            monitor-enter(r4)
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L35
            Ng.d r2 = r4.f13442a     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L35
            Ng.i r2 = (Ng.i) r2     // Catch: java.lang.Throwable -> L35
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L35
            boolean r0 = r2.g(r0)     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L3a
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L35
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = r2.d(r0)     // Catch: java.lang.Throwable -> L37
            android.content.SharedPreferences r1 = r2.f13447a     // Catch: java.lang.Throwable -> L37
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = "last-used-date"
            android.content.SharedPreferences$Editor r1 = r1.putString(r3, r0)     // Catch: java.lang.Throwable -> L37
            r1.commit()     // Catch: java.lang.Throwable -> L37
            r2.f(r0)     // Catch: java.lang.Throwable -> L37
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            Ng.h$a r0 = Ng.h.a.GLOBAL     // Catch: java.lang.Throwable -> L35
            monitor-exit(r4)
            return r0
        L35:
            r0 = move-exception
            goto L41
        L37:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L37
            throw r0     // Catch: java.lang.Throwable -> L35
        L3a:
            Ng.h$a r0 = Ng.h.a.NONE     // Catch: java.lang.Throwable -> L35
            monitor-exit(r4)
            return r0
        L3e:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3e
            throw r0     // Catch: java.lang.Throwable -> L35
        L41:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            throw r0
    }

    public final void c() {
            r2 = this;
            java.util.Set<Ng.f> r0 = r2.f13445d
            int r0 = r0.size()
            r1 = 0
            if (r0 > 0) goto Ld
            Ve.n.e(r1)
            return
        Ld:
            android.content.Context r0 = r2.f13443b
            boolean r0 = p352r2.i.a(r0)
            if (r0 != 0) goto L19
            Ve.n.e(r1)
            return
        L19:
            Ng.b r0 = new Ng.b
            r0.<init>(r2)
            java.util.concurrent.Executor r2 = r2.f13446e
            Ve.n.c(r2, r0)
            return
    }
}
