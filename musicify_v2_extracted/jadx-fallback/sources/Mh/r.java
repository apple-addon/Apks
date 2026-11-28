package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<T, R> extends p522zh.m<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.q<? extends T>[] f12581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super java.lang.Object[], ? extends R> f12582b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Dh.g<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Mh.r f12583a;

        public a(Mh.r r1) {
                r0 = this;
                r0.<init>()
                r0.f12583a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final R mo3apply(T r1) throws java.lang.Throwable {
                r0 = this;
                Mh.r r0 = r0.f12583a
                Dh.g<? super java.lang.Object[], ? extends R> r0 = r0.f12582b
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                java.lang.Object r0 = r0.mo3apply(r1)
                java.lang.String r1 = "The zipper returned a null value"
                java.util.Objects.requireNonNull(r0, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends java.util.concurrent.atomic.AtomicInteger implements Ah.b {
        private static final long serialVersionUID = -5556924161382950569L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super R> f12584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super java.lang.Object[], ? extends R> f12585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Mh.r.c<T>[] f12586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Object[] f12587d;

        public b(p522zh.o<? super R> r2, int r3, Dh.g<? super java.lang.Object[], ? extends R> r4) {
                r1 = this;
                r1.<init>(r3)
                r1.f12584a = r2
                r1.f12585b = r4
                Mh.r$c[] r2 = new Mh.r.c[r3]
                r4 = 0
            La:
                if (r4 >= r3) goto L16
                Mh.r$c r0 = new Mh.r$c
                r0.<init>(r1, r4)
                r2[r4] = r0
                int r4 = r4 + 1
                goto La
            L16:
                r1.f12586c = r2
                java.lang.Object[] r2 = new java.lang.Object[r3]
                r1.f12587d = r2
                return
        }

        public final void a(int r5, java.lang.Throwable r6) {
                r4 = this;
                r0 = 0
                int r1 = r4.getAndSet(r0)
                if (r1 <= 0) goto L2d
                Mh.r$c<T>[] r1 = r4.f12586c
                int r2 = r1.length
            La:
                if (r0 >= r5) goto L17
                r3 = r1[r0]
                r3.getClass()
                Eh.b.a(r3)
                int r0 = r0 + 1
                goto La
            L17:
                int r5 = r5 + 1
                if (r5 >= r2) goto L24
                r0 = r1[r5]
                r0.getClass()
                Eh.b.a(r0)
                goto L17
            L24:
                r5 = 0
                r4.f12587d = r5
                zh.o<? super R> r4 = r4.f12584a
                r4.onError(r6)
                return
            L2d:
                Vh.a.a(r6)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r4 = this;
                r0 = 0
                int r1 = r4.getAndSet(r0)
                if (r1 <= 0) goto L1a
                Mh.r$c<T>[] r1 = r4.f12586c
                int r2 = r1.length
            La:
                if (r0 >= r2) goto L17
                r3 = r1[r0]
                r3.getClass()
                Eh.b.a(r3)
                int r0 = r0 + 1
                goto La
            L17:
                r0 = 0
                r4.f12587d = r0
            L1a:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                int r0 = r0.get()
                if (r0 > 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.o<T> {
        private static final long serialVersionUID = 3323743579927613702L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Mh.r.b<T, ?> f12588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12589b;

        public c(Mh.r.b<T, ?> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f12588a = r1
                r0.f12589b = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r1) {
                r0 = this;
                Eh.b.o(r0, r1)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                Mh.r$b<T, ?> r0 = r1.f12588a
                int r1 = r1.f12589b
                r0.a(r1, r2)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r4) {
                r3 = this;
                Mh.r$b<T, ?> r0 = r3.f12588a
                zh.o<? super R> r1 = r0.f12584a
                java.lang.Object[] r2 = r0.f12587d
                if (r2 == 0) goto Lc
                int r3 = r3.f12589b
                r2[r3] = r4
            Lc:
                int r3 = r0.decrementAndGet()
                if (r3 != 0) goto L2d
                r3 = 0
                Dh.g<? super java.lang.Object[], ? extends R> r4 = r0.f12585b     // Catch: java.lang.Throwable -> L24
                java.lang.Object r4 = r4.mo3apply(r2)     // Catch: java.lang.Throwable -> L24
                java.lang.String r2 = "The zipper returned a null value"
                java.util.Objects.requireNonNull(r4, r2)     // Catch: java.lang.Throwable -> L24
                r0.f12587d = r3
                r1.onSuccess(r4)
                return
            L24:
                r4 = move-exception
                Bh.b.j(r4)
                r0.f12587d = r3
                r1.onError(r4)
            L2d:
                return
        }
    }

    public r(p522zh.q<? extends T>[] r1, Dh.g<? super java.lang.Object[], ? extends R> r2) {
            r0 = this;
            r0.<init>()
            r0.f12581a = r1
            r0.f12582b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super R> r5) {
            r4 = this;
            zh.q<? extends T>[] r0 = r4.f12581a
            int r1 = r0.length
            r2 = 1
            r3 = 0
            if (r1 != r2) goto L17
            r0 = r0[r3]
            Mh.l$a r1 = new Mh.l$a
            Mh.r$a r2 = new Mh.r$a
            r2.<init>(r4)
            r1.<init>(r5, r2)
            r0.b(r1)
            return
        L17:
            Mh.r$b r2 = new Mh.r$b
            Dh.g<? super java.lang.Object[], ? extends R> r4 = r4.f12582b
            r2.<init>(r5, r1, r4)
            r5.a(r2)
        L21:
            if (r3 >= r1) goto L43
            boolean r4 = r2.e()
            if (r4 == 0) goto L2a
            goto L43
        L2a:
            r4 = r0[r3]
            if (r4 != 0) goto L39
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "One of the sources is null"
            r4.<init>(r5)
            r2.a(r3, r4)
            return
        L39:
            Mh.r$c<T>[] r5 = r2.f12586c
            r5 = r5[r3]
            r4.b(r5)
            int r3 = r3 + 1
            goto L21
        L43:
            return
    }
}
