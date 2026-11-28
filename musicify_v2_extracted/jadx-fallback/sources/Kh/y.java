package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.TimeUnit f11190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11191d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicLong implements p522zh.k<T>, Ah.b, Kh.y.b {
        private static final long serialVersionUID = 3764492702657003550L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.TimeUnit f11194c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11195d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Eh.e f11196e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ah.b> f11197f;

        public a(p522zh.k<? super T> r1, long r2, java.util.concurrent.TimeUnit r4, zh.l.b r5) {
                r0 = this;
                r0.<init>()
                r0.f11192a = r1
                r0.f11193b = r2
                r0.f11194c = r4
                r0.f11195d = r5
                Eh.e r1 = new Eh.e
                r1.<init>()
                r0.f11196e = r1
                java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
                r1.<init>()
                r0.f11197f = r1
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r1) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r0.f11197f
                Eh.b.o(r0, r1)
                return
        }

        @Override // p522zh.k
        public final void b() {
                r4 = this;
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                long r2 = r4.getAndSet(r0)
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto L1f
                Eh.e r0 = r4.f11196e
                r0.getClass()
                Eh.b.a(r0)
                zh.k<? super T> r0 = r4.f11192a
                r0.b()
                zh.l$b r4 = r4.f11195d
                r4.dispose()
            L1f:
                return
        }

        @Override // p522zh.k
        public final void c(T r6) {
                r5 = this;
                long r0 = r5.get()
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 == 0) goto L3c
                r2 = 1
                long r2 = r2 + r0
                boolean r0 = r5.compareAndSet(r0, r2)
                if (r0 != 0) goto L17
                goto L3c
            L17:
                Eh.e r0 = r5.f11196e
                java.lang.Object r1 = r0.get()
                Ah.b r1 = (Ah.b) r1
                r1.dispose()
                zh.k<? super T> r1 = r5.f11192a
                r1.c(r6)
                Kh.y$c r6 = new Kh.y$c
                r6.<init>(r2, r5)
                java.util.concurrent.TimeUnit r1 = r5.f11194c
                zh.l$b r2 = r5.f11195d
                long r3 = r5.f11193b
                Ah.b r5 = r2.c(r6, r3, r1)
                r0.getClass()
                Eh.b.n(r0, r5)
            L3c:
                return
        }

        @Override // Kh.y.b
        public final void d(long r3) {
                r2 = this;
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                boolean r3 = r2.compareAndSet(r3, r0)
                if (r3 == 0) goto L48
                java.util.concurrent.atomic.AtomicReference<Ah.b> r3 = r2.f11197f
                Eh.b.a(r3)
                java.util.concurrent.TimeoutException r3 = new java.util.concurrent.TimeoutException
                Rh.f$a r4 = Rh.f.f18301a
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r0 = "The source did not signal an event for "
                r4.<init>(r0)
                long r0 = r2.f11193b
                r4.append(r0)
                java.lang.String r0 = " "
                r4.append(r0)
                java.util.concurrent.TimeUnit r0 = r2.f11194c
                java.lang.String r0 = r0.toString()
                java.lang.String r0 = r0.toLowerCase()
                r4.append(r0)
                java.lang.String r0 = " and has been terminated."
                r4.append(r0)
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                zh.k<? super T> r4 = r2.f11192a
                r4.onError(r3)
                zh.l$b r2 = r2.f11195d
                r2.dispose()
            L48:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r1.f11197f
                Eh.b.a(r0)
                zh.l$b r1 = r1.f11195d
                r1.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r0.f11197f
                java.lang.Object r0 = r0.get()
                Ah.b r0 = (Ah.b) r0
                boolean r0 = Eh.b.g(r0)
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r5) {
                r4 = this;
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                long r2 = r4.getAndSet(r0)
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto L20
                Eh.e r0 = r4.f11196e
                r0.getClass()
                Eh.b.a(r0)
                zh.k<? super T> r0 = r4.f11192a
                r0.onError(r5)
                zh.l$b r4 = r4.f11195d
                r4.dispose()
                return
            L20:
                Vh.a.a(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void d(long r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f11198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11199b;

        public c(long r1, Kh.y.b r3) {
                r0 = this;
                r0.<init>()
                r0.f11199b = r1
                r0.f11198a = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                java.lang.Object r0 = r3.f11198a
                long r1 = r3.f11199b
                r0.d(r1)
                return
        }
    }

    public y(p522zh.i r2, long r3, Oh.b r5) {
            r1 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1.<init>(r2)
            r1.f11189b = r3
            r1.f11190c = r0
            r1.f11191d = r5
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r7) {
            r6 = this;
            Kh.y$a r0 = new Kh.y$a
            Oh.b r1 = r6.f11191d
            zh.l$b r5 = r1.b()
            long r2 = r6.f11189b
            java.util.concurrent.TimeUnit r4 = r6.f11190c
            r1 = r7
            r0.<init>(r1, r2, r4, r5)
            r1.a(r0)
            Kh.y$c r7 = new Kh.y$c
            r1 = 0
            r7.<init>(r1, r0)
            java.util.concurrent.TimeUnit r1 = r0.f11194c
            zh.l$b r2 = r0.f11195d
            long r3 = r0.f11193b
            Ah.b r7 = r2.c(r7, r3, r1)
            Eh.e r1 = r0.f11196e
            r1.getClass()
            Eh.b.n(r1, r7)
            zh.j<T> r6 = r6.f11025a
            r6.d(r0)
            return
    }
}
