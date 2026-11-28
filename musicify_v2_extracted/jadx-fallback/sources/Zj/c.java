package Zj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Zj.g implements Zj.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f28607h = null;
    private volatile /* synthetic */ java.lang.Object owner$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Nj.InterfaceC1705j<kotlin.Unit>, Nj.W0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Nj.C1709l<kotlin.Unit> f28608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Zj.c f28609b;

        public a(Zj.c r1, Nj.C1709l r2) {
                r0 = this;
                r0.<init>()
                r0.f28609b = r1
                r0.f28608a = r2
                return
        }

        @Override // Nj.InterfaceC1705j
        public final void E(java.lang.Object r3, p308oi.q r4) {
                r2 = this;
                kotlin.Unit r3 = (kotlin.Unit) r3
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = Zj.c.f28607h
                r0 = 0
                Zj.c r1 = r2.f28609b
                r4.set(r1, r0)
                K.a r4 = new K.a
                r0 = 2
                r4.<init>(r1, r0, r2)
                Nj.l<kotlin.Unit> r2 = r2.f28608a
                r2.d(r4, r3)
                return
        }

        @Override // Nj.InterfaceC1705j
        public final void N(java.lang.Object r1) {
                r0 = this;
                Nj.l<kotlin.Unit> r0 = r0.f28608a
                r0.N(r1)
                return
        }

        @Override // Nj.W0
        public final void c(Uj.v<?> r1, int r2) {
                r0 = this;
                Nj.l<kotlin.Unit> r0 = r0.f28608a
                r0.c(r1, r2)
                return
        }

        @Override // Nj.InterfaceC1705j
        public final void d(p308oi.l r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1$a r1 = com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1.a.f42200a
                kotlin.Unit r2 = (kotlin.Unit) r2
                Nj.l<kotlin.Unit> r0 = r0.f28608a
                r0.d(r1, r2)
                return
        }

        @Override // Nj.InterfaceC1705j
        public final Uj.y f(java.lang.Object r2, p308oi.q r3) {
                r1 = this;
                kotlin.Unit r2 = (kotlin.Unit) r2
                Zj.b r3 = new Zj.b
                Zj.c r0 = r1.f28609b
                r3.<init>(r0, r1)
                Nj.l<kotlin.Unit> r1 = r1.f28608a
                Uj.y r1 = r1.F(r2, r3)
                if (r1 == 0) goto L17
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Zj.c.f28607h
                r3 = 0
                r2.set(r0, r3)
            L17:
                return r1
        }

        @Override // Nj.InterfaceC1705j
        public final Uj.y g(java.lang.Object r2) {
                r1 = this;
                kotlin.Unit r2 = (kotlin.Unit) r2
                Nj.l<kotlin.Unit> r1 = r1.f28608a
                r0 = 0
                Uj.y r1 = r1.F(r2, r0)
                return r1
        }

        @Override // kotlin.coroutines.Continuation
        public final p108ei.e getContext() {
                r0 = this;
                Nj.l<kotlin.Unit> r0 = r0.f28608a
                ei.e r0 = r0.f13641e
                return r0
        }

        @Override // Nj.InterfaceC1705j
        public final boolean isActive() {
                r0 = this;
                Nj.l<kotlin.Unit> r0 = r0.f28608a
                boolean r0 = r0.isActive()
                return r0
        }

        @Override // Nj.InterfaceC1705j
        public final boolean q(java.lang.Throwable r1) {
                r0 = this;
                Nj.l<kotlin.Unit> r0 = r0.f28608a
                boolean r0 = r0.q(r1)
                return r0
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(java.lang.Object r1) {
                r0 = this;
                Nj.l<kotlin.Unit> r0 = r0.f28608a
                r0.resumeWith(r1)
                return
        }
    }

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "owner$volatile"
            java.lang.Class<Zj.c> r2 = Zj.c.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            Zj.c.f28607h = r0
            return
    }

    public c(boolean r2) {
            r1 = this;
            r0 = 1
            r1.<init>(r0, r2)
            if (r2 == 0) goto L8
            r2 = 0
            goto La
        L8:
            Uj.y r2 = Zj.d.f28610a
        La:
            r1.owner$volatile = r2
            return
    }

    @Override // Zj.a
    public final java.lang.Object a(kotlin.coroutines.Continuation r4) {
            r3 = this;
            boolean r0 = r3.f()
            if (r0 == 0) goto L9
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L9:
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            Nj.l r4 = Bi.e.g(r4)
            Zj.c$a r0 = new Zj.c$a     // Catch: java.lang.Throwable -> L41
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L41
        L16:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Zj.g.f28616g     // Catch: java.lang.Throwable -> L41
            int r1 = r1.getAndDecrement(r3)     // Catch: java.lang.Throwable -> L41
            int r2 = r3.f28617a     // Catch: java.lang.Throwable -> L41
            if (r1 > r2) goto L16
            if (r1 <= 0) goto L2a
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L41
            Zj.f r3 = r3.f28618b     // Catch: java.lang.Throwable -> L41
            r0.E(r1, r3)     // Catch: java.lang.Throwable -> L41
            goto L30
        L2a:
            boolean r1 = r3.d(r0)     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L16
        L30:
            java.lang.Object r3 = r4.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L39
            goto L3b
        L39:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L3b:
            if (r3 != r4) goto L3e
            return r3
        L3e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L41:
            r3 = move-exception
            r4.A()
            throw r3
    }

    @Override // Zj.a
    public final void b(java.lang.Object r5) {
            r4 = this;
        L0:
            boolean r0 = r4.e()
            if (r0 == 0) goto L4b
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Zj.c.f28607h
            java.lang.Object r1 = r0.get(r4)
            Uj.y r2 = Zj.d.f28610a
            if (r1 == r2) goto L0
            if (r1 == r5) goto L3a
            if (r5 != 0) goto L15
            goto L3a
        L15:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "This mutex is locked by "
            r4.<init>(r0)
            r4.append(r1)
            java.lang.String r0 = ", but "
            r4.append(r0)
            r4.append(r5)
            java.lang.String r5 = " is expected"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L3a:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L44
            r4.release()
            return
        L44:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L3a
            goto L0
        L4b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "This mutex is not locked"
            r4.<init>(r5)
            throw r4
    }

    public final boolean e() {
            r1 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Zj.g.f28616g
            int r1 = r0.get(r1)
            r0 = 0
            int r1 = java.lang.Math.max(r1, r0)
            if (r1 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            return r0
    }

    public final boolean f() {
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Zj.g.f28616g
            int r1 = r0.get(r5)
            int r2 = r5.f28617a
            if (r1 <= r2) goto L17
        La:
            int r1 = r0.get(r5)
            if (r1 <= r2) goto L0
            boolean r1 = r0.compareAndSet(r5, r1, r2)
            if (r1 == 0) goto La
            goto L0
        L17:
            r2 = 1
            r3 = 0
            if (r1 > 0) goto L1d
            r5 = r2
            goto L2c
        L1d:
            int r4 = r1 + (-1)
            boolean r0 = r0.compareAndSet(r5, r1, r4)
            if (r0 == 0) goto L0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Zj.c.f28607h
            r1 = 0
            r0.set(r5, r1)
            r5 = r3
        L2c:
            if (r5 == 0) goto L48
            if (r5 == r2) goto L47
            r0 = 2
            if (r5 == r0) goto L3b
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            r5.<init>(r0)
            throw r5
        L3b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "This mutex is already locked by the specified owner: null"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L47:
            return r3
        L48:
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Mutex@"
            r0.<init>(r1)
            java.lang.String r1 = Nj.K.e(r2)
            r0.append(r1)
            java.lang.String r1 = "[isLocked="
            r0.append(r1)
            boolean r1 = r2.e()
            r0.append(r1)
            java.lang.String r1 = ",owner="
            r0.append(r1)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Zj.c.f28607h
            java.lang.Object r2 = r1.get(r2)
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
