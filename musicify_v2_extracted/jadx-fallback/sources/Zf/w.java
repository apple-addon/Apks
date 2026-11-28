package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<V> extends Zf.i.a<V> implements java.util.concurrent.RunnableFuture<V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Zf.p<?> f28438h;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Zf.p<Zf.q<V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final D9.l f28439c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Zf.w f28440d;

        public a(Zf.w r1, D9.l r2) {
                r0 = this;
                r0.f28440d = r1
                r0.<init>()
                r0.f28439c = r2
                return
        }

        @Override // Zf.p
        public final void a(java.lang.Throwable r1) {
                r0 = this;
                Zf.w r0 = r0.f28440d
                r0.m(r1)
                return
        }

        @Override // Zf.p
        public final void b(java.lang.Object r1) {
                r0 = this;
                Zf.q r1 = (Zf.q) r1
                Zf.w r0 = r0.f28440d
                r0.n(r1)
                return
        }

        @Override // Zf.p
        public final boolean c() {
                r0 = this;
                Zf.w r0 = r0.f28440d
                boolean r0 = r0.isDone()
                return r0
        }

        @Override // Zf.p
        public final java.lang.Object d() throws java.lang.Exception {
                r1 = this;
                D9.l r1 = r1.f28439c
                java.lang.Object r0 = r1.f2817a
                J4.k3$a r0 = (J4.AbstractServiceC1423k3.a) r0
                java.lang.Object r1 = r1.f2818b
                J4.q2 r1 = (J4.C1452q2) r1
                Zf.q r1 = r0.a(r1)
                return r1
        }

        @Override // Zf.p
        public final java.lang.String e() {
                r0 = this;
                D9.l r0 = r0.f28439c
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends Zf.p<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.Callable<V> f28441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Zf.w f28442d;

        public b(Zf.w r1, java.util.concurrent.Callable<V> r2) {
                r0 = this;
                r0.f28442d = r1
                r0.<init>()
                r2.getClass()
                r0.f28441c = r2
                return
        }

        @Override // Zf.p
        public final void a(java.lang.Throwable r1) {
                r0 = this;
                Zf.w r0 = r0.f28442d
                r0.m(r1)
                return
        }

        @Override // Zf.p
        public final void b(V r1) {
                r0 = this;
                Zf.w r0 = r0.f28442d
                r0.l(r1)
                return
        }

        @Override // Zf.p
        public final boolean c() {
                r0 = this;
                Zf.w r0 = r0.f28442d
                boolean r0 = r0.isDone()
                return r0
        }

        @Override // Zf.p
        public final V d() throws java.lang.Exception {
                r0 = this;
                java.util.concurrent.Callable<V> r0 = r0.f28441c
                java.lang.Object r0 = r0.call()
                return r0
        }

        @Override // Zf.p
        public final java.lang.String e() {
                r0 = this;
                java.util.concurrent.Callable<V> r0 = r0.f28441c
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    public w(java.util.concurrent.Callable<V> r2) {
            r1 = this;
            r1.<init>()
            Zf.w$b r0 = new Zf.w$b
            r0.<init>(r1, r2)
            r1.f28438h = r0
            return
    }

    @Override // Zf.b
    public final void c() {
            r6 = this;
            java.lang.Object r0 = r6.f28391a
            boolean r1 = r0 instanceof Zf.b.C0323b
            if (r1 == 0) goto Le
            Zf.b$b r0 = (Zf.b.C0323b) r0
            boolean r0 = r0.f28396a
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L58
            Zf.p<?> r0 = r6.f28438h
            if (r0 == 0) goto L58
            Zf.p$b r1 = Zf.p.f28430b
            Zf.p$b r2 = Zf.p.f28429a
            java.lang.Object r3 = r0.get()
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            boolean r4 = r3 instanceof java.lang.Thread
            if (r4 == 0) goto L58
            Zf.p$a r4 = new Zf.p$a
            r4.<init>(r0)
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            Zf.p.a.a(r4, r5)
            boolean r4 = r0.compareAndSet(r3, r4)
            if (r4 == 0) goto L58
            r4 = r3
            java.lang.Thread r4 = (java.lang.Thread) r4     // Catch: java.lang.Throwable -> L49
            r4.interrupt()     // Catch: java.lang.Throwable -> L49
            java.lang.Object r0 = r0.getAndSet(r2)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 != r1) goto L58
            java.lang.Thread r3 = (java.lang.Thread) r3
            java.util.concurrent.locks.LockSupport.unpark(r3)
            goto L58
        L49:
            r6 = move-exception
            java.lang.Object r0 = r0.getAndSet(r2)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 != r1) goto L57
            java.lang.Thread r3 = (java.lang.Thread) r3
            java.util.concurrent.locks.LockSupport.unpark(r3)
        L57:
            throw r6
        L58:
            r0 = 0
            r6.f28438h = r0
            return
    }

    @Override // Zf.b
    public final java.lang.String j() {
            r2 = this;
            Zf.p<?> r0 = r2.f28438h
            if (r0 == 0) goto L25
            java.lang.String r2 = java.lang.String.valueOf(r0)
            int r0 = r2.length()
            int r0 = r0 + 7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "task=["
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
        L25:
            java.lang.String r2 = super.j()
            return r2
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
            r1 = this;
            Zf.p<?> r0 = r1.f28438h
            if (r0 == 0) goto L7
            r0.run()
        L7:
            r0 = 0
            r1.f28438h = r0
            return
    }
}
