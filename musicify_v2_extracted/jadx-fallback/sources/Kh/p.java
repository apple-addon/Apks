package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.l f11115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11116c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Hh.b<T> implements p522zh.k<T>, java.lang.Runnable {
        private static final long serialVersionUID = 6576896619930983584L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final zh.l.b f11118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Th.g<T> f11120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ah.b f11121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.Throwable f11122f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f11123g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f11124h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f11125j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f11126k;

        public a(p522zh.k r1, zh.l.b r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f11117a = r1
                r0.f11118b = r2
                r0.f11119c = r3
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r3) {
                r2 = this;
                Ah.b r0 = r2.f11121e
                boolean r0 = Eh.b.p(r0, r3)
                if (r0 == 0) goto L4a
                r2.f11121e = r3
                boolean r0 = r3 instanceof Th.b
                if (r0 == 0) goto L3c
                Th.b r3 = (Th.b) r3
                r0 = 7
                int r0 = r3.g(r0)
                r1 = 1
                if (r0 != r1) goto L2f
                r2.f11125j = r0
                r2.f11120d = r3
                r2.f11123g = r1
                zh.k<? super T> r3 = r2.f11117a
                r3.a(r2)
                int r3 = r2.getAndIncrement()
                if (r3 != 0) goto L4a
                zh.l$b r3 = r2.f11118b
                r3.b(r2)
                return
            L2f:
                r1 = 2
                if (r0 != r1) goto L3c
                r2.f11125j = r0
                r2.f11120d = r3
                zh.k<? super T> r3 = r2.f11117a
                r3.a(r2)
                return
            L3c:
                Th.i r3 = new Th.i
                int r0 = r2.f11119c
                r3.<init>(r0)
                r2.f11120d = r3
                zh.k<? super T> r3 = r2.f11117a
                r3.a(r2)
            L4a:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11123g
                if (r0 == 0) goto L5
                goto L13
            L5:
                r0 = 1
                r1.f11123g = r0
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L13
                zh.l$b r0 = r1.f11118b
                r0.b(r1)
            L13:
                return
        }

        @Override // p522zh.k
        public final void c(T r3) {
                r2 = this;
                boolean r0 = r2.f11123g
                if (r0 == 0) goto L5
                goto L1a
            L5:
                int r0 = r2.f11125j
                r1 = 2
                if (r0 == r1) goto Lf
                Th.g<T> r0 = r2.f11120d
                r0.offer(r3)
            Lf:
                int r3 = r2.getAndIncrement()
                if (r3 != 0) goto L1a
                zh.l$b r3 = r2.f11118b
                r3.b(r2)
            L1a:
                return
        }

        @Override // Th.g
        public final void clear() {
                r0 = this;
                Th.g<T> r0 = r0.f11120d
                r0.clear()
                return
        }

        public final boolean d(boolean r3, boolean r4, p522zh.k<? super T> r5) {
                r2 = this;
                boolean r0 = r2.f11124h
                r1 = 1
                if (r0 == 0) goto Lb
                Th.g<T> r2 = r2.f11120d
                r2.clear()
                return r1
            Lb:
                if (r3 == 0) goto L2e
                java.lang.Throwable r3 = r2.f11122f
                if (r3 == 0) goto L21
                r2.f11124h = r1
                Th.g<T> r4 = r2.f11120d
                r4.clear()
                r5.onError(r3)
                zh.l$b r2 = r2.f11118b
                r2.dispose()
                return r1
            L21:
                if (r4 == 0) goto L2e
                r2.f11124h = r1
                r5.b()
                zh.l$b r2 = r2.f11118b
                r2.dispose()
                return r1
            L2e:
                r2 = 0
                return r2
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                boolean r0 = r1.f11124h
                if (r0 != 0) goto L20
                r0 = 1
                r1.f11124h = r0
                Ah.b r0 = r1.f11121e
                r0.dispose()
                zh.l$b r0 = r1.f11118b
                r0.dispose()
                boolean r0 = r1.f11126k
                if (r0 != 0) goto L20
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L20
                Th.g<T> r1 = r1.f11120d
                r1.clear()
            L20:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f11124h
                return r0
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r1 = 1
                r0.f11126k = r1
                r0 = 2
                return r0
        }

        @Override // Th.g
        public final boolean isEmpty() {
                r0 = this;
                Th.g<T> r0 = r0.f11120d
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11123g
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r1.f11122f = r2
                r2 = 1
                r1.f11123g = r2
                int r2 = r1.getAndIncrement()
                if (r2 != 0) goto L18
                zh.l$b r2 = r1.f11118b
                r2.b(r1)
            L18:
                return
        }

        @Override // Th.g
        public final T poll() throws java.lang.Throwable {
                r0 = this;
                Th.g<T> r0 = r0.f11120d
                java.lang.Object r0 = r0.poll()
                return r0
        }

        @Override // java.lang.Runnable
        public final void run() {
                r7 = this;
                boolean r0 = r7.f11126k
                r1 = 1
                if (r0 == 0) goto L4a
                r0 = r1
            L6:
                boolean r2 = r7.f11124h
                if (r2 == 0) goto Lc
                goto L92
            Lc:
                boolean r2 = r7.f11123g
                java.lang.Throwable r3 = r7.f11122f
                if (r2 == 0) goto L23
                if (r3 == 0) goto L23
                r7.f11124h = r1
                zh.k<? super T> r0 = r7.f11117a
                java.lang.Throwable r1 = r7.f11122f
                r0.onError(r1)
                zh.l$b r7 = r7.f11118b
                r7.dispose()
                return
            L23:
                zh.k<? super T> r3 = r7.f11117a
                r4 = 0
                r3.c(r4)
                if (r2 == 0) goto L42
                r7.f11124h = r1
                java.lang.Throwable r0 = r7.f11122f
                if (r0 == 0) goto L37
                zh.k<? super T> r1 = r7.f11117a
                r1.onError(r0)
                goto L3c
            L37:
                zh.k<? super T> r0 = r7.f11117a
                r0.b()
            L3c:
                zh.l$b r7 = r7.f11118b
                r7.dispose()
                return
            L42:
                int r0 = -r0
                int r0 = r7.addAndGet(r0)
                if (r0 != 0) goto L6
                goto L92
            L4a:
                Th.g<T> r0 = r7.f11120d
                zh.k<? super T> r2 = r7.f11117a
                r3 = r1
            L4f:
                boolean r4 = r7.f11123g
                boolean r5 = r0.isEmpty()
                boolean r4 = r7.d(r4, r5, r2)
                if (r4 == 0) goto L5c
                goto L92
            L5c:
                boolean r4 = r7.f11123g
                java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L7c
                if (r5 != 0) goto L66
                r6 = r1
                goto L67
            L66:
                r6 = 0
            L67:
                boolean r4 = r7.d(r4, r6, r2)
                if (r4 == 0) goto L6e
                goto L92
            L6e:
                if (r6 == 0) goto L78
                int r3 = -r3
                int r3 = r7.addAndGet(r3)
                if (r3 != 0) goto L4f
                goto L92
            L78:
                r2.c(r5)
                goto L5c
            L7c:
                r3 = move-exception
                Bh.b.j(r3)
                r7.f11124h = r1
                Ah.b r1 = r7.f11121e
                r1.dispose()
                r0.clear()
                r2.onError(r3)
                zh.l$b r7 = r7.f11118b
                r7.dispose()
            L92:
                return
        }
    }

    public p(p522zh.i r1, p522zh.l r2, int r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f11115b = r2
            r0.f11116c = r3
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r4) {
            r3 = this;
            zh.l r0 = r3.f11115b
            boolean r1 = r0 instanceof Oh.p
            zh.j<T> r2 = r3.f11025a
            if (r1 == 0) goto Lc
            r2.d(r4)
            return
        Lc:
            zh.l$b r0 = r0.b()
            Kh.p$a r1 = new Kh.p$a
            int r3 = r3.f11116c
            r1.<init>(r4, r0, r3)
            r2.d(r1)
            return
    }
}
