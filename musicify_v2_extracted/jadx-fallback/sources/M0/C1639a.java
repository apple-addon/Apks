package M0;

/* JADX INFO: renamed from: M0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1639a extends M0.C1640b {

    /* JADX INFO: renamed from: M0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0109a implements p308oi.l<M0.l, M0.C1640b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Object, kotlin.Unit> f11862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Object, kotlin.Unit> f11863b;

        public C0109a(p308oi.l<java.lang.Object, kotlin.Unit> r1, p308oi.l<java.lang.Object, kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f11862a = r1
                r0.f11863b = r2
                return
        }

        @Override // p308oi.l
        public final M0.C1640b invoke(M0.l r7) {
                r6 = this;
                r3 = r7
                M0.l r3 = (M0.l) r3
                java.lang.Object r7 = M0.n.f11908c
                monitor-enter(r7)
                long r1 = M0.n.f11910e     // Catch: java.lang.Throwable -> L18
                r0 = 1
                long r4 = (long) r0     // Catch: java.lang.Throwable -> L18
                long r4 = r4 + r1
                M0.n.f11910e = r4     // Catch: java.lang.Throwable -> L18
                monitor-exit(r7)
                oi.l<java.lang.Object, kotlin.Unit> r4 = r6.f11862a
                oi.l<java.lang.Object, kotlin.Unit> r5 = r6.f11863b
                M0.b r0 = new M0.b
                r0.<init>(r1, r3, r4, r5)
                return r0
            L18:
                r0 = move-exception
                r6 = r0
                monitor-exit(r7)
                throw r6
        }
    }

    /* JADX INFO: renamed from: M0.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<M0.l, M0.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Object, kotlin.Unit> f11864a;

        public b(p308oi.l<java.lang.Object, kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f11864a = r1
                return
        }

        @Override // p308oi.l
        public final M0.f invoke(M0.l r6) {
                r5 = this;
                M0.l r6 = (M0.l) r6
                java.lang.Object r0 = M0.n.f11908c
                monitor-enter(r0)
                long r1 = M0.n.f11910e     // Catch: java.lang.Throwable -> L15
                r3 = 1
                long r3 = (long) r3     // Catch: java.lang.Throwable -> L15
                long r3 = r3 + r1
                M0.n.f11910e = r3     // Catch: java.lang.Throwable -> L15
                monitor-exit(r0)
                oi.l<java.lang.Object, kotlin.Unit> r5 = r5.f11864a
                M0.f r0 = new M0.f
                r0.<init>(r1, r6, r5)
                return r0
            L15:
                r5 = move-exception
                monitor-exit(r0)
                throw r5
        }
    }

    @Override // M0.C1640b
    public final M0.C1640b C(p308oi.l<java.lang.Object, kotlin.Unit> r1, p308oi.l<java.lang.Object, kotlin.Unit> r2) {
            r0 = this;
            M0.a$a r0 = new M0.a$a
            r0.<init>(r1, r2)
            Ba.f0 r1 = new Ba.f0
            r2 = 2
            r1.<init>(r0, r2)
            java.lang.Object r0 = M0.n.e(r1)
            M0.g r0 = (M0.g) r0
            M0.b r0 = (M0.C1640b) r0
            return r0
    }

    @Override // M0.C1640b, M0.g
    public final void c() {
            r1 = this;
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            r1.o()     // Catch: java.lang.Throwable -> La
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)
            return
        La:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // M0.C1640b, M0.g
    public final void k() {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.C1640b, M0.g
    public final void l() {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.C1640b, M0.g
    public final void m() {
            r0 = this;
            M0.n.a()
            return
    }

    @Override // M0.C1640b, M0.g
    public final M0.g u(p308oi.l<java.lang.Object, kotlin.Unit> r2) {
            r1 = this;
            M0.a$b r1 = new M0.a$b
            r1.<init>(r2)
            Ba.f0 r2 = new Ba.f0
            r0 = 2
            r2.<init>(r1, r0)
            java.lang.Object r1 = M0.n.e(r2)
            M0.g r1 = (M0.g) r1
            M0.f r1 = (M0.f) r1
            return r1
    }

    @Override // M0.C1640b
    public final M0.i w() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot"
            r1.<init>(r0)
            throw r1
    }
}
