package p379s8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements p379s8.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f75472n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C8.d f75473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ih.t f75474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ih.e.b f75475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ih.t f75476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ih.e.b f75477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ih.t f75478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ah.a f75479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F.C1093a f75480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Xh.b f75481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F.C1093a f75482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p398t8.d f75483k;
    public E8.e l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile int f75484m;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p398t8.c f75485c;

        @Override // zk.b
        public final void b() {
                r0 = this;
                return
        }

        @Override // zk.b
        public final void c(java.lang.Object r2) {
                r1 = this;
                w2.b r2 = (p448w2.b) r2
                F r0 = r2.f80194a
                t8.b r0 = (p398t8.b) r0
                S r2 = r2.f80195b
                t8.c r1 = r1.f75485c
                r1.onDownloadEventData(r0, r2)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p398t8.c f75486c;

        @Override // zk.b
        public final void b() {
                r0 = this;
                return
        }

        @Override // zk.b
        public final void c(java.lang.Object r3) {
                r2 = this;
                java.util.Map r3 = (java.util.Map) r3
                t8.c r2 = r2.f75486c
                java.lang.String r0 = r2.getIdForDownloadProgress()
                boolean r1 = r3.containsKey(r0)
                if (r1 == 0) goto L24
                java.lang.Object r1 = r3.get(r0)
                java.lang.Float r1 = (java.lang.Float) r1
                if (r1 == 0) goto L24
                java.lang.Object r3 = r3.get(r0)
                java.util.Objects.toString(r3)
                float r3 = r1.floatValue()
                r2.onDownloadProgressChanged(r3)
            L24:
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p398t8.c f75487c;

        @Override // zk.b
        public final void b() {
                r0 = this;
                return
        }

        @Override // zk.b
        public final void c(java.lang.Object r2) {
                r1 = this;
                w2.b r2 = (p448w2.b) r2
                F r0 = r2.f80194a
                t8.b r0 = (p398t8.b) r0
                S r2 = r2.f80195b
                t8.d r2 = (p398t8.d) r2
                t8.c r1 = r1.f75487c
                r1.onDownloadStateChanged(r0, r2)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Sh.a<com.apple.android.mediaservices.utils.b<com.apple.android.music.model.BaseContentItem>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p398t8.c f75488b;

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                return
        }

        @Override // p522zh.k
        public final void c(java.lang.Object r1) {
                r0 = this;
                com.apple.android.mediaservices.utils.b r1 = (com.apple.android.mediaservices.utils.b) r1
                t8.c r0 = r0.f75488b
                r0.getClass()
                r0.onCollectionsDownloadedRefresh()
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                return
        }
    }

    public g() {
            r12 = this;
            r12.<init>()
            r0 = 0
            r12.f75484m = r0
            J4.R2 r0 = new J4.R2
            r0.<init>(r12)
            J3.z r1 = new J3.z
            r2 = 4
            r1.<init>(r2)
            G3.f r2 = new G3.f
            r2.<init>()
            C8.d r3 = new C8.d
            r3.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r3.f1926a = r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r3.f1927b = r4
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f1928c = r4
            r12.f75473a = r3
            F.a r3 = new F.a
            r3.<init>()
            r12.f75480h = r3
            F.a r3 = new F.a
            r3.<init>()
            r12.f75482j = r3
            Ah.a r3 = new Ah.a
            r3.<init>()
            r12.f75479g = r3
            Xh.b r3 = new Xh.b
            r3.<init>()
            r12.f75481i = r3
            A6.c r3 = new A6.c
            r3.<init>(r12)
            zh.a r4 = p522zh.a.BUFFER
            Ih.e r3 = p522zh.c.c(r3, r4)
            zh.l r5 = p502yh.a.a()
            Ih.n r3 = r3.e(r5)
            Ih.r r3 = r3.f()
            Ih.t r5 = new Ih.t
            r5.<init>(r3)
            r12.f75474b = r5
            J4.k0 r3 = new J4.k0
            r5 = 4
            r3.<init>(r12, r5)
            Ih.e r3 = p522zh.c.c(r3, r4)
            zh.l r4 = p502yh.a.a()
            Ih.n r3 = r3.e(r4)
            Ih.r r3 = r3.f()
            Ih.t r4 = new Ih.t
            r4.<init>(r3)
            r12.f75476d = r4
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            Oh.b r9 = Wh.a.f25061b
            java.lang.String r4 = "unit is null"
            java.util.Objects.requireNonNull(r3, r4)
            java.lang.String r3 = "scheduler is null"
            java.util.Objects.requireNonNull(r9, r3)
            Ih.k r4 = new Ih.k
            r5 = 0
            r7 = 1
            r10 = r5
            long r5 = java.lang.Math.max(r10, r7)
            long r7 = java.lang.Math.max(r10, r7)
            r4.<init>(r5, r7, r9)
            Ih.o r3 = new Ih.o
            r3.<init>(r4)
            Oh.f r4 = Wh.a.f25062c
            Ih.n r3 = r3.e(r4)
            Ih.m r4 = new Ih.m
            r4.<init>(r3, r0)
            Ih.m r0 = new Ih.m
            r0.<init>(r4, r1)
            Ih.g r1 = new Ih.g
            r1.<init>(r0, r2)
            zh.l r0 = p502yh.a.a()
            Ih.n r0 = r1.e(r0)
            Ih.r r0 = r0.f()
            Ih.t r1 = new Ih.t
            r1.<init>(r0)
            r12.f75478f = r1
            return
    }

    @Override // p379s8.f
    public final void a() {
            r4 = this;
            Ih.e$b r0 = r4.f75475c
            Eh.e r0 = r0.f7689b
            boolean r0 = r0.e()
            if (r0 != 0) goto L34
            t8.d r0 = p398t8.d.SERVICE_CANCEL_ALL
            r4.f75483k = r0
            Ih.e$b r1 = r4.f75475c
            w2.b r2 = new w2.b
            r3 = 0
            r2.<init>(r3, r0)
            r1.c(r2)
            C8.d r4 = r4.f75473a
            monitor-enter(r4)
            java.util.HashMap<t8.b, C8.d$b> r0 = r4.f1926a     // Catch: java.lang.Throwable -> L31
            r0.clear()     // Catch: java.lang.Throwable -> L31
            java.util.HashMap<t8.b, java.lang.Long> r0 = r4.f1927b     // Catch: java.lang.Throwable -> L31
            r0.clear()     // Catch: java.lang.Throwable -> L31
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.f1928c = r0     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L31
            monitor-exit(r4)
            return
        L31:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L34:
            return
    }

    public final int b() {
            r2 = this;
            int r0 = r2.f75484m
            if (r0 >= 0) goto L33
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Downloader Service Count is < 0 "
            r0.<init>(r1)
            int r1 = r2.f75484m
            r0.append(r1)
            java.lang.String r1 = " checking the queue if there are items left "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p080dc.c.b(r0)
            E8.e r0 = r2.l
            if (r0 == 0) goto L33
            G8.x r0 = r0.f3273f
            java.util.ArrayList r0 = r0.b()
            int r0 = r0.size()
            r2.f75484m = r0
            int r0 = r2.f75484m
            if (r0 != 0) goto L33
            r2.d()
        L33:
            int r2 = r2.f75484m
            return r2
    }

    public final void c(p398t8.b r3) {
            r2 = this;
            Ih.e$b r0 = r2.f75475c
            Eh.e r0 = r0.f7689b
            boolean r0 = r0.e()
            if (r0 != 0) goto L2b
            t8.d r0 = p398t8.d.CANCEL
            r2.f(r3, r0)
            F.a r0 = r2.f75482j
            java.lang.String r1 = r3.getId()
            r0.remove(r1)
            C8.d r2 = r2.f75473a
            r2.getClass()
            monitor-enter(r2)
            java.util.HashMap<t8.b, C8.d$b> r0 = r2.f1926a     // Catch: java.lang.Throwable -> L28
            java.lang.Object r3 = r0.remove(r3)     // Catch: java.lang.Throwable -> L28
            C8.d$b r3 = (C8.d.b) r3     // Catch: java.lang.Throwable -> L28
            monitor-exit(r2)
            return
        L28:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        L2b:
            return
    }

    public final void d() {
            r4 = this;
            Ih.e$b r0 = r4.f75475c
            Eh.e r0 = r0.f7689b
            boolean r0 = r0.e()
            if (r0 != 0) goto L34
            t8.d r0 = p398t8.d.SERVICE_COMPLETE_ALL
            r4.f75483k = r0
            Ih.e$b r1 = r4.f75475c
            w2.b r2 = new w2.b
            r3 = 0
            r2.<init>(r3, r0)
            r1.c(r2)
            C8.d r4 = r4.f75473a
            monitor-enter(r4)
            java.util.HashMap<t8.b, C8.d$b> r0 = r4.f1926a     // Catch: java.lang.Throwable -> L31
            r0.clear()     // Catch: java.lang.Throwable -> L31
            java.util.HashMap<t8.b, java.lang.Long> r0 = r4.f1927b     // Catch: java.lang.Throwable -> L31
            r0.clear()     // Catch: java.lang.Throwable -> L31
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.f1928c = r0     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L31
            monitor-exit(r4)
            return
        L31:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L34:
            return
    }

    public final void e(p398t8.b r7, p398t8.b r8) {
            r6 = this;
            Ih.e$b r0 = r6.f75475c
            Eh.e r0 = r0.f7689b
            boolean r0 = r0.e()
            if (r0 != 0) goto Lf
            t8.d r0 = p398t8.d.IDLE
            r6.f(r8, r0)
        Lf:
            C8.d r6 = r6.f75473a
            r6.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r6)
            java.util.HashMap<t8.b, java.lang.Long> r2 = r6.f1927b     // Catch: java.lang.Throwable -> L45
            java.lang.Object r2 = r2.get(r7)     // Catch: java.lang.Throwable -> L45
            java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L4b
            long r2 = r2.longValue()     // Catch: java.lang.Throwable -> L45
            C8.d$b r4 = new C8.d$b     // Catch: java.lang.Throwable -> L45
            r4.<init>()     // Catch: java.lang.Throwable -> L45
            java.util.HashMap<t8.b, C8.d$b> r5 = r6.f1926a     // Catch: java.lang.Throwable -> L45
            r5.put(r8, r4)     // Catch: java.lang.Throwable -> L45
            r4.f1933e = r2     // Catch: java.lang.Throwable -> L45
            r4.f1934f = r0     // Catch: java.lang.Throwable -> L45
            C8.d$c r0 = C8.d.c.USER_INITIATED     // Catch: java.lang.Throwable -> L45
            r4.f1929a = r0     // Catch: java.lang.Throwable -> L45
            boolean r8 = r7.equals(r8)     // Catch: java.lang.Throwable -> L45
            if (r8 == 0) goto L47
            java.util.HashMap<t8.b, java.lang.Long> r8 = r6.f1927b     // Catch: java.lang.Throwable -> L45
            r8.remove(r7)     // Catch: java.lang.Throwable -> L45
            goto L47
        L45:
            r7 = move-exception
            goto L4d
        L47:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L45
            monitor-exit(r6)
            return
        L4b:
            monitor-exit(r6)
            return
        L4d:
            monitor-exit(r6)
            throw r7
    }

    public final void f(p398t8.b r2, p398t8.d r3) {
            r1 = this;
            Ih.e$b r1 = r1.f75475c
            w2.b r0 = new w2.b
            r0.<init>(r2, r3)
            r1.c(r0)
            return
    }

    public final void g(p398t8.c r5) {
            r4 = this;
            F.a r0 = r4.f75480h
            boolean r0 = r0.containsKey(r5)
            if (r0 != 0) goto L5f
            Ah.a r0 = new Ah.a
            r0.<init>()
            Ih.t r1 = r4.f75474b
            s8.g$c r2 = new s8.g$c
            r3 = 1
            r2.<init>(r3)
            r2.f75487c = r5
            r1.a(r2)
            r0.c(r2)
            Ih.t r1 = r4.f75476d
            s8.g$a r2 = new s8.g$a
            r3 = 1
            r2.<init>(r3)
            r2.f75485c = r5
            r1.a(r2)
            r0.c(r2)
            Xh.b r1 = r4.f75481i
            s8.g$d r2 = new s8.g$d
            r2.<init>()
            r2.f75488b = r5
            r1.d(r2)
            r0.c(r2)
            boolean r1 = r5.shouldReceiveDownloadProgress()
            if (r1 == 0) goto L55
            r5.getIdForDownloadProgress()
            Ih.t r1 = r4.f75478f
            s8.g$b r2 = new s8.g$b
            r3 = 1
            r2.<init>(r3)
            r2.f75486c = r5
            r1.a(r2)
            r0.c(r2)
        L55:
            F.a r1 = r4.f75480h
            r1.put(r5, r0)
            Ah.a r4 = r4.f75479g
            r4.c(r0)
        L5f:
            return
    }

    public final void h(int r3) {
            r2 = this;
            r2.f75484m = r3
            Ih.e$b r2 = r2.f75475c
            w2.b r3 = new w2.b
            r0 = 0
            t8.d r1 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE
            r3.<init>(r0, r1)
            r2.c(r3)
            return
    }
}
