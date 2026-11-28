package p506z0;

/* JADX INFO: renamed from: z0.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6967e1 implements Nj.G, p506z0.InterfaceC6961c1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p506z0.C6971g f86018d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f86019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C6967e1 f86020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile p108ei.e f86021c;

    /* JADX INFO: renamed from: z0.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N0.h f86022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.C6967e1 f86023b;

        public a(N0.h r2, p506z0.C6967e1 r3) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f86022a = r2
                r1.f86023b = r3
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r2, java.lang.Throwable r3) {
                r1 = this;
                N0.h r0 = r1.f86022a
                z0.e1 r1 = r1.f86023b
                r0.e(r1, r3)
                r1.getClass()
                Nj.D$a r0 = Nj.D.a.f13561a
                ei.e r1 = r1.f86019a
                ei.e$a r1 = r1.get(r0)
                Nj.D r1 = (Nj.D) r1
                if (r1 == 0) goto L1a
                r1.handleException(r2, r3)
                return
            L1a:
                throw r3
        }
    }

    static {
            z0.g r0 = new z0.g
            r0.<init>()
            p506z0.C6967e1.f86018d = r0
            return
    }

    public C6967e1(p108ei.e r1) {
            r0 = this;
            r0.<init>()
            r0.f86019a = r1
            r0.f86020b = r0
            return
    }

    public final void a() {
            r2 = this;
            z0.e1 r0 = r2.f86020b
            monitor-enter(r0)
            ei.e r1 = r2.f86021c     // Catch: java.lang.Throwable -> Lc
            if (r1 != 0) goto Le
            z0.g r1 = p506z0.C6967e1.f86018d     // Catch: java.lang.Throwable -> Lc
            r2.f86021c = r1     // Catch: java.lang.Throwable -> Lc
            goto L16
        Lc:
            r2 = move-exception
            goto L1a
        Le:
            z0.X r2 = new z0.X     // Catch: java.lang.Throwable -> Lc
            r2.<init>()     // Catch: java.lang.Throwable -> Lc
            Nj.C1727u0.e(r1, r2)     // Catch: java.lang.Throwable -> Lc
        L16:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)
            return
        L1a:
            monitor-exit(r0)
            throw r2
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
            r0 = this;
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
            r0 = this;
            r0.a()
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
            r0 = this;
            r0.a()
            return
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
            r5 = this;
            ei.e r0 = r5.f86021c
            if (r0 == 0) goto L8
            z0.g r1 = p506z0.C6967e1.f86018d
            if (r0 != r1) goto L74
        L8:
            ei.e r0 = r5.f86019a
            N0.h$a r1 = N0.h.f12650b
            ei.e$a r0 = r0.get(r1)
            N0.h r0 = (N0.h) r0
            if (r0 == 0) goto L1a
            z0.e1$a r1 = new z0.e1$a
            r1.<init>(r0, r5)
            goto L1c
        L1a:
            ei.f r1 = p108ei.f.f57341a
        L1c:
            z0.e1 r0 = r5.f86020b
            monitor-enter(r0)
            ei.e r2 = r5.f86021c     // Catch: java.lang.Throwable -> L41
            if (r2 != 0) goto L43
            ei.e r2 = r5.f86019a     // Catch: java.lang.Throwable -> L41
            Nj.r0$a r3 = Nj.InterfaceC1721r0.a.f13653a     // Catch: java.lang.Throwable -> L41
            ei.e$a r3 = r2.get(r3)     // Catch: java.lang.Throwable -> L41
            Nj.r0 r3 = (Nj.InterfaceC1721r0) r3     // Catch: java.lang.Throwable -> L41
            Nj.t0 r4 = new Nj.t0     // Catch: java.lang.Throwable -> L41
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L41
            ei.e r2 = r2.plus(r4)     // Catch: java.lang.Throwable -> L41
            ei.f r3 = p108ei.f.f57341a     // Catch: java.lang.Throwable -> L41
            ei.e r2 = r2.plus(r3)     // Catch: java.lang.Throwable -> L41
            ei.e r1 = r2.plus(r1)     // Catch: java.lang.Throwable -> L41
            goto L6e
        L41:
            r5 = move-exception
            goto L78
        L43:
            z0.g r3 = p506z0.C6967e1.f86018d     // Catch: java.lang.Throwable -> L41
            if (r2 != r3) goto L6d
            ei.e r2 = r5.f86019a     // Catch: java.lang.Throwable -> L41
            Nj.r0$a r3 = Nj.InterfaceC1721r0.a.f13653a     // Catch: java.lang.Throwable -> L41
            ei.e$a r3 = r2.get(r3)     // Catch: java.lang.Throwable -> L41
            Nj.r0 r3 = (Nj.InterfaceC1721r0) r3     // Catch: java.lang.Throwable -> L41
            Nj.t0 r4 = new Nj.t0     // Catch: java.lang.Throwable -> L41
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L41
            z0.X r3 = new z0.X     // Catch: java.lang.Throwable -> L41
            r3.<init>()     // Catch: java.lang.Throwable -> L41
            r4.Q(r3)     // Catch: java.lang.Throwable -> L41
            ei.e r2 = r2.plus(r4)     // Catch: java.lang.Throwable -> L41
            ei.f r3 = p108ei.f.f57341a     // Catch: java.lang.Throwable -> L41
            ei.e r2 = r2.plus(r3)     // Catch: java.lang.Throwable -> L41
            ei.e r1 = r2.plus(r1)     // Catch: java.lang.Throwable -> L41
            goto L6e
        L6d:
            r1 = r2
        L6e:
            r5.f86021c = r1     // Catch: java.lang.Throwable -> L41
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L41
            monitor-exit(r0)
            r0 = r1
        L74:
            kotlin.jvm.internal.l.d(r0)
            return r0
        L78:
            monitor-exit(r0)
            throw r5
    }
}
