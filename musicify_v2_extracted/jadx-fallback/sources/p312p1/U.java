package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U implements p506z0.InterfaceC6983k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.Choreographer f67852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p312p1.T f67853b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p312p1.T f67854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p1.U.c f67855b;

        public a(p312p1.T r1, p1.U.c r2) {
                r0 = this;
                r0.f67854a = r1
                r0.f67855b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r2) {
                r1 = this;
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                p1.T r2 = r1.f67854a
                p1.U$c r1 = r1.f67855b
                java.lang.Object r0 = r2.f67841d
                monitor-enter(r0)
                java.util.ArrayList r2 = r2.f67843f     // Catch: java.lang.Throwable -> L12
                r2.remove(r1)     // Catch: java.lang.Throwable -> L12
                monitor-exit(r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L12:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p312p1.U f67856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p1.U.c f67857b;

        public b(p312p1.U r1, p1.U.c r2) {
                r0 = this;
                r0.f67856a = r1
                r0.f67857b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                p1.U r1 = r0.f67856a
                android.view.Choreographer r1 = r1.f67852a
                p1.U$c r0 = r0.f67857b
                r1.removeFrameCallback(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.view.Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.C1709l f67858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Long, R> f67859b;

        public c(Nj.C1709l r1, p312p1.U r2, p308oi.l r3) {
                r0 = this;
                r0.<init>()
                r0.f67858a = r1
                r0.f67859b = r3
                return
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long r2) {
                r1 = this;
                oi.l<java.lang.Long, R> r0 = r1.f67859b
                java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> Lb
                java.lang.Object r2 = r0.invoke(r2)     // Catch: java.lang.Throwable -> Lb
                goto L10
            Lb:
                r2 = move-exception
                ai.q$a r2 = p020ai.r.a(r2)
            L10:
                Nj.l r1 = r1.f67858a
                r1.resumeWith(r2)
                return
        }
    }

    public U(android.view.Choreographer r1, p312p1.T r2) {
            r0 = this;
            r0.<init>()
            r0.f67852a = r1
            r0.f67853b = r2
            return
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p506z0.InterfaceC6983k0
    public final <R> java.lang.Object o(p308oi.l<? super java.lang.Long, ? extends R> r5, kotlin.coroutines.Continuation<? super R> r6) {
            r4 = this;
            p1.T r0 = r4.f67853b
            if (r0 != 0) goto L16
            ei.e r0 = r6.getContext()
            ei.d$a r1 = ei.d.a.f57340a
            ei.e$a r0 = r0.get(r1)
            boolean r1 = r0 instanceof p312p1.T
            if (r1 == 0) goto L15
            p1.T r0 = (p312p1.T) r0
            goto L16
        L15:
            r0 = 0
        L16:
            Nj.l r1 = new Nj.l
            kotlin.coroutines.Continuation r6 = com.apple.android.music.library3.W.c(r6)
            r2 = 1
            r1.<init>(r2, r6)
            r1.s()
            p1.U$c r6 = new p1.U$c
            r6.<init>(r1, r4, r5)
            if (r0 == 0) goto L5a
            android.view.Choreographer r5 = r0.f67839b
            android.view.Choreographer r3 = r4.f67852a
            boolean r5 = kotlin.jvm.internal.l.c(r5, r3)
            if (r5 == 0) goto L5a
            java.lang.Object r4 = r0.f67841d
            monitor-enter(r4)
            java.util.ArrayList r5 = r0.f67843f     // Catch: java.lang.Throwable -> L4a
            r5.add(r6)     // Catch: java.lang.Throwable -> L4a
            boolean r5 = r0.f67846j     // Catch: java.lang.Throwable -> L4a
            if (r5 != 0) goto L4c
            r0.f67846j = r2     // Catch: java.lang.Throwable -> L4a
            android.view.Choreographer r5 = r0.f67839b     // Catch: java.lang.Throwable -> L4a
            p1.T$c r2 = r0.f67847k     // Catch: java.lang.Throwable -> L4a
            r5.postFrameCallback(r2)     // Catch: java.lang.Throwable -> L4a
            goto L4c
        L4a:
            r5 = move-exception
            goto L58
        L4c:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r4)
            p1.U$a r4 = new p1.U$a
            r4.<init>(r0, r6)
            r1.u(r4)
            goto L67
        L58:
            monitor-exit(r4)
            throw r5
        L5a:
            android.view.Choreographer r5 = r4.f67852a
            r5.postFrameCallback(r6)
            p1.U$b r5 = new p1.U$b
            r5.<init>(r4, r6)
            r1.u(r5)
        L67:
            java.lang.Object r4 = r1.r()
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            return r4
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
