package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends p522zh.c<java.lang.Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oh.b f7746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.TimeUnit f7749e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.util.concurrent.atomic.AtomicLong implements zk.c, java.lang.Runnable {
        private static final long serialVersionUID = -2809475196591179431L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f7751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ah.b> f7752c;

        public a(p522zh.f r2) {
                r1 = this;
                r1.<init>()
                java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
                r0.<init>()
                r1.f7752c = r0
                r1.f7750a = r2
                return
        }

        @Override // zk.c
        public final void cancel() {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r0.f7752c
                Eh.b.a(r0)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r7 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r7.f7752c
                java.lang.Object r1 = r0.get()
                Eh.b r2 = Eh.b.DISPOSED
                if (r1 == r2) goto L43
                long r1 = r7.get()
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                zh.f r2 = r7.f7750a
                if (r1 == 0) goto L29
                long r0 = r7.f7751b
                r3 = 1
                long r5 = r0 + r3
                r7.f7751b = r5
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                r2.c(r0)
                com.apple.android.music.library3.librarypin.q.m(r7, r3)
                return
            L29:
                Bh.c r1 = new Bh.c
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Could not emit value "
                r3.<init>(r4)
                long r4 = r7.f7751b
                java.lang.String r7 = " due to lack of requests"
                java.lang.String r7 = F9.k.b(r4, r7, r3)
                r1.<init>(r7)
                r2.onError(r1)
                Eh.b.a(r0)
            L43:
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto L9
                com.apple.android.music.library3.librarypin.q.d(r1, r2)
            L9:
                return
        }
    }

    public k(long r2, long r4, Oh.b r6) {
            r1 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1.<init>()
            r1.f7747c = r2
            r1.f7748d = r4
            r1.f7749e = r0
            r1.f7746b = r6
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r8) {
            r7 = this;
            Ih.k$a r1 = new Ih.k$a
            r1.<init>(r8)
            r8.d(r1)
            Oh.b r0 = r7.f7746b
            java.util.concurrent.atomic.AtomicReference<Ah.b> r8 = r1.f7752c
            java.util.concurrent.TimeUnit r6 = r7.f7749e
            long r2 = r7.f7747c
            long r4 = r7.f7748d
            Ah.b r7 = r0.e(r1, r2, r4, r6)
            Eh.b.o(r8, r7)
            return
    }
}
