package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public M0.l f11880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11883d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static M0.g a() {
                H0.p<M0.g> r0 = M0.n.f11907b
                java.lang.Object r0 = r0.a()
                M0.g r0 = (M0.g) r0
                return r0
        }

        public static M0.g b(M0.g r6) {
                boolean r0 = r6 instanceof M0.A
                r1 = 0
                if (r0 == 0) goto L15
                r0 = r6
                M0.A r0 = (M0.A) r0
                long r2 = r0.f11856t
                long r4 = F2.a.e()
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L15
                r0.f11854r = r1
                return r6
            L15:
                boolean r0 = r6 instanceof M0.B
                if (r0 == 0) goto L29
                r0 = r6
                M0.B r0 = (M0.B) r0
                long r2 = r0.f11861i
                long r4 = F2.a.e()
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L29
                r0.f11860h = r1
                return r6
            L29:
                r0 = 0
                M0.g r6 = M0.n.g(r6, r1, r0)
                r6.j()
                return r6
        }

        public static java.lang.Object c(p024b0.J0 r6, p308oi.a r7) {
                H0.p<M0.g> r0 = M0.n.f11907b
                java.lang.Object r0 = r0.a()
                M0.g r0 = (M0.g) r0
                boolean r1 = r0 instanceof M0.A
                if (r1 == 0) goto L3b
                r1 = r0
                M0.A r1 = (M0.A) r1
                long r2 = r1.f11856t
                long r4 = F2.a.e()
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L3b
                oi.l<java.lang.Object, kotlin.Unit> r2 = r1.f11854r
                oi.l<java.lang.Object, kotlin.Unit> r3 = r1.f11855s
                r4 = r0
                M0.A r4 = (M0.A) r4     // Catch: java.lang.Throwable -> L34
                r5 = 1
                oi.l r6 = M0.n.k(r6, r2, r5)     // Catch: java.lang.Throwable -> L34
                r4.f11854r = r6     // Catch: java.lang.Throwable -> L34
                M0.A r0 = (M0.A) r0     // Catch: java.lang.Throwable -> L34
                r0.f11855s = r3     // Catch: java.lang.Throwable -> L34
                java.lang.Object r6 = r7.invoke()     // Catch: java.lang.Throwable -> L34
                r1.f11854r = r2
                r1.f11855s = r3
                return r6
            L34:
                r0 = move-exception
                r6 = r0
                r1.f11854r = r2
                r1.f11855s = r3
                throw r6
            L3b:
                if (r0 == 0) goto L41
                boolean r1 = r0 instanceof M0.C1640b
                if (r1 == 0) goto L43
            L41:
                r1 = r0
                goto L48
            L43:
                M0.g r6 = r0.u(r6)
                goto L5a
            L48:
                M0.A r0 = new M0.A
                boolean r2 = r1 instanceof M0.C1640b
                if (r2 == 0) goto L51
                M0.b r1 = (M0.C1640b) r1
                goto L52
            L51:
                r1 = 0
            L52:
                r4 = 1
                r5 = 0
                r3 = 0
                r2 = r6
                r0.<init>(r1, r2, r3, r4, r5)
                r6 = r0
            L5a:
                M0.g r1 = r6.j()     // Catch: java.lang.Throwable -> L6f
                java.lang.Object r7 = r7.invoke()     // Catch: java.lang.Throwable -> L69
                M0.g.q(r1)     // Catch: java.lang.Throwable -> L6f
                r6.c()
                return r7
            L69:
                r0 = move-exception
                r7 = r0
                M0.g.q(r1)     // Catch: java.lang.Throwable -> L6f
                throw r7     // Catch: java.lang.Throwable -> L6f
            L6f:
                r0 = move-exception
                r7 = r0
                r6.c()
                throw r7
        }

        public static void d(M0.g r1, M0.g r2, p308oi.l r3) {
                if (r1 != r2) goto L2c
                boolean r2 = r1 instanceof M0.A
                if (r2 == 0) goto Lb
                M0.A r1 = (M0.A) r1
                r1.f11854r = r3
                return
            Lb:
                boolean r2 = r1 instanceof M0.B
                if (r2 == 0) goto L14
                M0.B r1 = (M0.B) r1
                r1.f11860h = r3
                return
            L14:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r0 = "Non-transparent snapshot was reused: "
                r3.<init>(r0)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L2c:
                r2.getClass()
                M0.g.q(r1)
                r2.c()
                return
        }
    }

    public g(long r8, M0.l r10) {
            r7 = this;
            r7.<init>()
            r7.f11880a = r10
            r7.f11881b = r8
            Ck.J r10 = M0.n.f11906a
            r0 = 0
            int r10 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r10 == 0) goto L47
            M0.l r10 = r7.d()
            long[] r2 = r10.f11896d
            if (r2 == 0) goto L1b
            r8 = 0
            r8 = r2[r8]
            goto L39
        L1b:
            long r2 = r10.f11894b
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            long r5 = r10.f11895c
            if (r4 == 0) goto L2a
            int r8 = java.lang.Long.numberOfTrailingZeros(r2)
        L27:
            long r8 = (long) r8
            long r8 = r8 + r5
            goto L39
        L2a:
            long r2 = r10.f11893a
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L39
            r8 = 64
            long r8 = (long) r8
            long r5 = r5 + r8
            int r8 = java.lang.Long.numberOfTrailingZeros(r2)
            goto L27
        L39:
            java.lang.Object r10 = M0.n.f11908c
            monitor-enter(r10)
            M0.j r0 = M0.n.f11911f     // Catch: java.lang.Throwable -> L44
            int r8 = r0.a(r8)     // Catch: java.lang.Throwable -> L44
            monitor-exit(r10)
            goto L48
        L44:
            r7 = move-exception
            monitor-exit(r10)
            throw r7
        L47:
            r8 = -1
        L48:
            r7.f11883d = r8
            return
    }

    public static void q(M0.g r1) {
            H0.p<M0.g> r0 = M0.n.f11907b
            r0.b(r1)
            return
    }

    public final void a() {
            r1 = this;
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            r1.b()     // Catch: java.lang.Throwable -> Ld
            r1.p()     // Catch: java.lang.Throwable -> Ld
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return
        Ld:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public void b() {
            r3 = this;
            M0.l r0 = M0.n.f11909d
            long r1 = r3.g()
            M0.l r3 = r0.e(r1)
            M0.n.f11909d = r3
            return
    }

    public void c() {
            r1 = this;
            r0 = 1
            r1.f11882c = r0
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            r1.o()     // Catch: java.lang.Throwable -> Ld
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return
        Ld:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public M0.l d() {
            r0 = this;
            M0.l r0 = r0.f11880a
            return r0
    }

    public abstract p308oi.l<java.lang.Object, kotlin.Unit> e();

    public abstract boolean f();

    public long g() {
            r2 = this;
            long r0 = r2.f11881b
            return r0
    }

    public int h() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract p308oi.l<java.lang.Object, kotlin.Unit> i();

    public final M0.g j() {
            r2 = this;
            H0.p<M0.g> r0 = M0.n.f11907b
            java.lang.Object r1 = r0.a()
            M0.g r1 = (M0.g) r1
            r0.b(r2)
            return r1
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(M0.w r1);

    public final void o() {
            r1 = this;
            int r0 = r1.f11883d
            if (r0 < 0) goto La
            M0.n.u(r0)
            r0 = -1
            r1.f11883d = r0
        La:
            return
    }

    public void p() {
            r0 = this;
            r0.o()
            return
    }

    public void r(M0.l r1) {
            r0 = this;
            r0.f11880a = r1
            return
    }

    public void s(long r1) {
            r0 = this;
            r0.f11881b = r1
            return
    }

    public void t(int r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Updating write count is not supported for this snapshot"
            r0.<init>(r1)
            throw r0
    }

    public abstract M0.g u(p308oi.l<java.lang.Object, kotlin.Unit> r1);
}
