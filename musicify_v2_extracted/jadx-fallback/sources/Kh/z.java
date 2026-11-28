package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z<T, R> extends p522zh.i<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.j<? extends T>[] f11200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super java.lang.Object[], ? extends R> f11201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11202c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends java.util.concurrent.atomic.AtomicInteger implements Ah.b {
        private static final long serialVersionUID = 2983708048395377667L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super R> f11203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super java.lang.Object[], ? extends R> f11204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Kh.z.b<T, R>[] f11205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final T[] f11206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f11207e;

        public a(p522zh.k r1, Dh.g r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f11203a = r1
                r0.f11204b = r2
                Kh.z$b[] r1 = new Kh.z.b[r3]
                r0.f11205c = r1
                java.lang.Object[] r1 = new java.lang.Object[r3]
                r0.f11206d = r1
                return
        }

        public final void a() {
                r4 = this;
                Kh.z$b<T, R>[] r4 = r4.f11205c
                int r0 = r4.length
                r1 = 0
                r2 = r1
            L5:
                if (r2 >= r0) goto L11
                r3 = r4[r2]
                Th.i<T> r3 = r3.f11209b
                r3.clear()
                int r2 = r2 + 1
                goto L5
            L11:
                int r0 = r4.length
            L12:
                if (r1 >= r0) goto L1e
                r2 = r4[r1]
                java.util.concurrent.atomic.AtomicReference<Ah.b> r2 = r2.f11212e
                Eh.b.a(r2)
                int r1 = r1 + 1
                goto L12
            L1e:
                return
        }

        public final void b() {
                r15 = this;
                int r0 = r15.getAndIncrement()
                if (r0 == 0) goto L8
                goto L73
            L8:
                Kh.z$b<T, R>[] r0 = r15.f11205c
                zh.k<? super R> r1 = r15.f11203a
                T[] r2 = r15.f11206d
                r3 = 1
                r4 = r3
            L10:
                int r5 = r0.length
                r6 = 0
                r7 = r6
                r8 = r7
                r9 = r8
            L15:
                if (r7 >= r5) goto L6a
                r10 = r0[r7]
                r11 = r2[r9]
                if (r11 != 0) goto L54
                boolean r11 = r10.f11210c
                Th.i<T> r12 = r10.f11209b
                java.lang.Object r12 = r12.poll()
                if (r12 != 0) goto L29
                r13 = r3
                goto L2a
            L29:
                r13 = r6
            L2a:
                boolean r14 = r15.f11207e
                if (r14 == 0) goto L32
                r15.a()
                return
            L32:
                if (r11 == 0) goto L4c
                java.lang.Throwable r10 = r10.f11211d
                if (r10 == 0) goto L41
                r15.f11207e = r3
                r15.a()
                r1.onError(r10)
                return
            L41:
                if (r13 == 0) goto L4c
                r15.f11207e = r3
                r15.a()
                r1.b()
                return
            L4c:
                if (r13 != 0) goto L51
                r2[r9] = r12
                goto L65
            L51:
                int r8 = r8 + 1
                goto L65
            L54:
                boolean r11 = r10.f11210c
                if (r11 == 0) goto L65
                java.lang.Throwable r10 = r10.f11211d
                if (r10 == 0) goto L65
                r15.f11207e = r3
                r15.a()
                r1.onError(r10)
                return
            L65:
                int r9 = r9 + 1
                int r7 = r7 + 1
                goto L15
            L6a:
                if (r8 == 0) goto L74
                int r4 = -r4
                int r4 = r15.addAndGet(r4)
                if (r4 != 0) goto L10
            L73:
                return
            L74:
                Dh.g<? super java.lang.Object[], ? extends R> r5 = r15.f11204b     // Catch: java.lang.Throwable -> L8b
                java.lang.Object r6 = r2.clone()     // Catch: java.lang.Throwable -> L8b
                java.lang.Object r5 = r5.mo3apply(r6)     // Catch: java.lang.Throwable -> L8b
                java.lang.String r6 = "The zipper returned a null value"
                java.util.Objects.requireNonNull(r5, r6)     // Catch: java.lang.Throwable -> L8b
                r1.c(r5)
                r5 = 0
                java.util.Arrays.fill(r2, r5)
                goto L10
            L8b:
                r0 = move-exception
                Bh.b.j(r0)
                r15.a()
                r1.onError(r0)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r5 = this;
                boolean r0 = r5.f11207e
                if (r0 != 0) goto L2d
                r0 = 1
                r5.f11207e = r0
                Kh.z$b<T, R>[] r0 = r5.f11205c
                int r1 = r0.length
                r2 = 0
                r3 = r2
            Lc:
                if (r3 >= r1) goto L18
                r4 = r0[r3]
                java.util.concurrent.atomic.AtomicReference<Ah.b> r4 = r4.f11212e
                Eh.b.a(r4)
                int r3 = r3 + 1
                goto Lc
            L18:
                int r0 = r5.getAndIncrement()
                if (r0 != 0) goto L2d
                Kh.z$b<T, R>[] r5 = r5.f11205c
                int r0 = r5.length
            L21:
                if (r2 >= r0) goto L2d
                r1 = r5[r2]
                Th.i<T> r1 = r1.f11209b
                r1.clear()
                int r2 = r2 + 1
                goto L21
            L2d:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f11207e
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> implements p522zh.k<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Kh.z.a<T, R> f11208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Th.i<T> f11209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f11210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Throwable f11211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ah.b> f11212e;

        public b(Kh.z.a<T, R> r2, int r3) {
                r1 = this;
                r1.<init>()
                java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
                r0.<init>()
                r1.f11212e = r0
                r1.f11208a = r2
                Th.i r2 = new Th.i
                r2.<init>(r3)
                r1.f11209b = r2
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r1) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference<Ah.b> r0 = r0.f11212e
                Eh.b.o(r0, r1)
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                r0 = 1
                r1.f11210c = r0
                Kh.z$a<T, R> r1 = r1.f11208a
                r1.b()
                return
        }

        @Override // p522zh.k
        public final void c(T r2) {
                r1 = this;
                Th.i<T> r0 = r1.f11209b
                r0.offer(r2)
                Kh.z$a<T, R> r1 = r1.f11208a
                r1.b()
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                r0.f11211d = r1
                r1 = 1
                r0.f11210c = r1
                Kh.z$a<T, R> r0 = r0.f11208a
                r0.b()
                return
        }
    }

    public z(p522zh.j[] r1, Dh.g r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f11200a = r1
            r0.f11201b = r2
            r0.f11202c = r3
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super R> r7) {
            r6 = this;
            zh.j<? extends T>[] r0 = r6.f11200a
            r0.getClass()
            int r1 = r0.length
            if (r1 != 0) goto L11
            Eh.c r6 = Eh.c.INSTANCE
            r7.a(r6)
            r7.b()
            return
        L11:
            Kh.z$a r2 = new Kh.z$a
            Dh.g<? super java.lang.Object[], ? extends R> r3 = r6.f11201b
            r2.<init>(r7, r3, r1)
            int r6 = r6.f11202c
            Kh.z$b<T, R>[] r7 = r2.f11205c
            int r1 = r7.length
            r3 = 0
            r4 = r3
        L1f:
            if (r4 >= r1) goto L2b
            Kh.z$b r5 = new Kh.z$b
            r5.<init>(r2, r6)
            r7[r4] = r5
            int r4 = r4 + 1
            goto L1f
        L2b:
            r2.lazySet(r3)
            zh.k<? super R> r6 = r2.f11203a
            r6.a(r2)
        L33:
            if (r3 >= r1) goto L44
            boolean r6 = r2.f11207e
            if (r6 == 0) goto L3a
            goto L44
        L3a:
            r6 = r0[r3]
            r4 = r7[r3]
            r6.d(r4)
            int r3 = r3 + 1
            goto L33
        L44:
            return
    }
}
