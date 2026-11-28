package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements D1.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bi.e f2506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.C1041a f2507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D1.z f2508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.m f2509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1.t f2510e;

    public i(Bi.e r6, D1.C1041a r7) {
            r5 = this;
            D1.z r0 = D1.j.f2511a
            D1.m r1 = new D1.m
            D1.z r2 = D1.j.f2511a
            ei.f r2 = p108ei.f.f57341a
            r1.<init>()
            Oj.e r3 = H1.j.f6001a
            D1.m$a r4 = D1.m.f2512a
            ei.e r3 = r4.plus(r3)
            ei.e r2 = r3.plus(r2)
            Nj.L0 r3 = new Nj.L0
            r4 = 0
            r3.<init>(r4)
            ei.e r2 = r2.plus(r3)
            Nj.H.a(r2)
            D1.t r2 = new D1.t
            r2.<init>()
            r5.<init>()
            r5.f2506a = r6
            r5.f2507b = r7
            r5.f2508c = r0
            r5.f2509d = r1
            r5.f2510e = r2
            D1.g r6 = new D1.g
            r7 = 0
            r6.<init>(r5, r7)
            return
    }

    @Override // D1.f.a
    public final D1.A a(D1.f r7, D1.p r8, int r9, int r10) {
            r6 = this;
            D1.x r0 = new D1.x
            D1.a r1 = r6.f2507b
            r1.getClass()
            int r1 = r1.f2494a
            if (r1 == 0) goto L22
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r2) goto L11
            goto L22
        L11:
            int r8 = r8.f2521a
            int r8 = r8 + r1
            r1 = 1
            r2 = 1000(0x3e8, float:1.401E-42)
            int r8 = p425ui.j.h(r8, r1, r2)
            D1.p r1 = new D1.p
            r1.<init>(r8)
            r2 = r1
            goto L23
        L22:
            r2 = r8
        L23:
            Bi.e r8 = r6.f2506a
            r8.getClass()
            r5 = 0
            r1 = r7
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            D1.A r6 = r6.b(r0)
            return r6
    }

    public final D1.A b(D1.x r6) {
            r5 = this;
            D1.z r0 = r5.f2508c
            D1.h r1 = new D1.h
            r2 = 0
            r1.<init>(r5, r2, r6)
            H1.n r5 = r0.f2537a
            monitor-enter(r5)
            F.w<D1.x, D1.A> r3 = r0.f2538b     // Catch: java.lang.Throwable -> L26
            java.lang.Object r3 = r3.c(r6)     // Catch: java.lang.Throwable -> L26
            D1.A r3 = (D1.A) r3     // Catch: java.lang.Throwable -> L26
            if (r3 == 0) goto L28
            boolean r4 = r3.c()     // Catch: java.lang.Throwable -> L26
            if (r4 == 0) goto L1d
            monitor-exit(r5)
            return r3
        L1d:
            F.w<D1.x, D1.A> r3 = r0.f2538b     // Catch: java.lang.Throwable -> L26
            java.lang.Object r3 = r3.e(r6)     // Catch: java.lang.Throwable -> L26
            D1.A r3 = (D1.A) r3     // Catch: java.lang.Throwable -> L26
            goto L28
        L26:
            r6 = move-exception
            goto L5c
        L28:
            monitor-exit(r5)
            D1.y r5 = new D1.y     // Catch: java.lang.Exception -> L53
            r5.<init>(r0, r2, r6)     // Catch: java.lang.Exception -> L53
            java.lang.Object r5 = r1.invoke(r5)     // Catch: java.lang.Exception -> L53
            D1.A r5 = (D1.A) r5     // Catch: java.lang.Exception -> L53
            H1.n r1 = r0.f2537a
            monitor-enter(r1)
            F.w<D1.x, D1.A> r2 = r0.f2538b     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r2 = r2.c(r6)     // Catch: java.lang.Throwable -> L4b
            if (r2 != 0) goto L4d
            boolean r2 = r5.c()     // Catch: java.lang.Throwable -> L4b
            if (r2 == 0) goto L4d
            F.w<D1.x, D1.A> r0 = r0.f2538b     // Catch: java.lang.Throwable -> L4b
            r0.d(r6, r5)     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r5 = move-exception
            goto L51
        L4d:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r1)
            return r5
        L51:
            monitor-exit(r1)
            throw r5
        L53:
            r5 = move-exception
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not load font"
            r6.<init>(r0, r5)
            throw r6
        L5c:
            monitor-exit(r5)
            throw r6
    }
}
