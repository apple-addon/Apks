package Lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lh.c f11779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fh.a.e f11780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fh.a.e f11781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fh.a.e f11782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O7.f f11783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Fh.a.d f11784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Fh.a.e f11785h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Fh.a.f f11786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Fh.a.d f11787k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.f<T>, zk.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zk.b<? super T> f11788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Lh.b<T> f11789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public zk.c f11790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11791d;

        public a(zk.b<? super T> r1, Lh.b<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f11788a = r1
                r0.f11789b = r2
                return
        }

        @Override // zk.b
        public final void b() {
                r3 = this;
                zk.b<? super T> r0 = r3.f11788a
                Lh.b<T> r1 = r3.f11789b
                boolean r2 = r3.f11791d
                if (r2 != 0) goto L28
                r2 = 1
                r3.f11791d = r2
                O7.f r3 = r1.f11783f     // Catch: java.lang.Throwable -> L21
                r3.run()     // Catch: java.lang.Throwable -> L21
                r0.b()
                Fh.a$d r3 = r1.f11784g     // Catch: java.lang.Throwable -> L19
                r3.getClass()     // Catch: java.lang.Throwable -> L19
                return
            L19:
                r3 = move-exception
                Bh.b.j(r3)
                Vh.a.a(r3)
                goto L28
            L21:
                r3 = move-exception
                Bh.b.j(r3)
                r0.onError(r3)
            L28:
                return
        }

        @Override // zk.b
        public final void c(T r3) {
                r2 = this;
                Lh.b<T> r0 = r2.f11789b
                boolean r1 = r2.f11791d
                if (r1 != 0) goto L25
                Fh.a$e r1 = r0.f11780c     // Catch: java.lang.Throwable -> L1e
                r1.getClass()     // Catch: java.lang.Throwable -> L1e
                zk.b<? super T> r1 = r2.f11788a
                r1.c(r3)
                Fh.a$e r3 = r0.f11781d     // Catch: java.lang.Throwable -> L16
                r3.getClass()     // Catch: java.lang.Throwable -> L16
                return
            L16:
                r3 = move-exception
                Bh.b.j(r3)
                r2.onError(r3)
                goto L25
            L1e:
                r3 = move-exception
                Bh.b.j(r3)
                r2.onError(r3)
            L25:
                return
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                Lh.b<T> r0 = r1.f11789b     // Catch: java.lang.Throwable -> L8
                Fh.a$d r0 = r0.f11787k     // Catch: java.lang.Throwable -> L8
                r0.getClass()     // Catch: java.lang.Throwable -> L8
                goto Lf
            L8:
                r0 = move-exception
                Bh.b.j(r0)
                Vh.a.a(r0)
            Lf:
                zk.c r1 = r1.f11790c
                r1.cancel()
                return
        }

        @Override // zk.b
        public final void d(zk.c r3) {
                r2 = this;
                zk.b<? super T> r0 = r2.f11788a
                zk.c r1 = r2.f11790c
                boolean r1 = Qh.g.n(r1, r3)
                if (r1 == 0) goto L26
                r2.f11790c = r3
                Lh.b<T> r1 = r2.f11789b     // Catch: java.lang.Throwable -> L17
                Fh.a$e r1 = r1.f11785h     // Catch: java.lang.Throwable -> L17
                r1.getClass()     // Catch: java.lang.Throwable -> L17
                r0.d(r2)
                return
            L17:
                r1 = move-exception
                Bh.b.j(r1)
                r3.cancel()
                Qh.d r3 = Qh.d.INSTANCE
                r0.d(r3)
                r2.onError(r1)
            L26:
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r4) {
                r3 = this;
                Lh.b<T> r0 = r3.f11789b
                boolean r1 = r3.f11791d
                if (r1 == 0) goto La
                Vh.a.a(r4)
                return
            La:
                r1 = 1
                r3.f11791d = r1
                Fh.a$e r1 = r0.f11782e     // Catch: java.lang.Throwable -> L13
                r1.getClass()     // Catch: java.lang.Throwable -> L13
                goto L21
            L13:
                r1 = move-exception
                Bh.b.j(r1)
                Bh.a r2 = new Bh.a
                java.lang.Throwable[] r4 = new java.lang.Throwable[]{r4, r1}
                r2.<init>(r4)
                r4 = r2
            L21:
                zk.b<? super T> r3 = r3.f11788a
                r3.onError(r4)
                Fh.a$d r3 = r0.f11784g     // Catch: java.lang.Throwable -> L2c
                r3.getClass()     // Catch: java.lang.Throwable -> L2c
                goto L33
            L2c:
                r3 = move-exception
                Bh.b.j(r3)
                Vh.a.a(r3)
            L33:
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                Lh.b<T> r0 = r1.f11789b     // Catch: java.lang.Throwable -> L8
                Fh.a$f r0 = r0.f11786j     // Catch: java.lang.Throwable -> L8
                r0.getClass()     // Catch: java.lang.Throwable -> L8
                goto Lf
            L8:
                r0 = move-exception
                Bh.b.j(r0)
                Vh.a.a(r0)
            Lf:
                zk.c r1 = r1.f11790c
                r1.s(r2)
                return
        }
    }

    public b(Lh.c r5, O7.f r6) {
            r4 = this;
            Fh.a$e r0 = Fh.a.f4431d
            Fh.a$d r1 = Fh.a.f4430c
            Fh.a$f r2 = Fh.a.f4433f
            r3 = 6
            r4.<init>(r3)
            r4.f11779b = r5
            r4.f11780c = r0
            r4.f11781d = r0
            r4.f11782e = r0
            r4.f11783f = r6
            r4.f11784g = r1
            r4.f11785h = r0
            r4.f11786j = r2
            r4.f11787k = r1
            return
    }

    @Override // p082de.AbstractC4927f
    public final int a1() {
            r0 = this;
            Lh.c r0 = r0.f11779b
            Lh.a r0 = r0.f11792b
            int r0 = r0.f11761c
            return r0
    }
}
