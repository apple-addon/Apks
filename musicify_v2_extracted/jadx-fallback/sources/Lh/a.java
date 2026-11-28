package Lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ih.j f11760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11762d;

    /* JADX INFO: renamed from: Lh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0104a<T> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.f<T> {
        private static final long serialVersionUID = -4470634016609963609L;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f11763H;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zk.b<? super T>[] f11764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicLongArray f11765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long[] f11766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public zk.c f11769f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Th.g<T> f11770g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.Throwable f11771h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f11772j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f11773k;
        public volatile boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f11774x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f11775y;

        /* JADX INFO: renamed from: Lh.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0105a implements zk.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f11776a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f11777b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Lh.a.C0104a f11778c;

            public C0105a(Lh.a.C0104a r1, int r2, int r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f11778c = r1
                    r0.f11776a = r2
                    r0.f11777b = r3
                    return
            }

            @Override // zk.c
            public final void cancel() {
                    r7 = this;
                    Lh.a$a r0 = r7.f11778c
                    java.util.concurrent.atomic.AtomicLongArray r1 = r0.f11765b
                    int r0 = r7.f11777b
                    int r2 = r7.f11776a
                    int r2 = r2 + r0
                    r3 = 0
                    r5 = 1
                    boolean r0 = r1.compareAndSet(r2, r3, r5)
                    if (r0 == 0) goto L37
                    Lh.a$a r0 = r7.f11778c
                    int r7 = r7.f11777b
                    int r7 = r7 + r7
                    java.util.concurrent.atomic.AtomicLongArray r1 = r0.f11765b
                    long r1 = r1.decrementAndGet(r7)
                    r3 = 0
                    int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r7 != 0) goto L37
                    r7 = 1
                    r0.l = r7
                    zk.c r7 = r0.f11769f
                    r7.cancel()
                    int r7 = r0.getAndIncrement()
                    if (r7 != 0) goto L37
                    Th.g<T> r7 = r0.f11770g
                    r7.clear()
                L37:
                    return
            }

            @Override // zk.c
            public final void s(long r8) {
                    r7 = this;
                    boolean r0 = Qh.g.g(r8)
                    if (r0 == 0) goto L33
                    Lh.a$a r0 = r7.f11778c
                    java.util.concurrent.atomic.AtomicLongArray r1 = r0.f11765b
                La:
                    int r2 = r7.f11776a
                    long r3 = r1.get(r2)
                    r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                    int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r2 != 0) goto L1a
                    goto L33
                L1a:
                    long r5 = com.apple.android.music.library3.librarypin.q.e(r3, r8)
                    int r2 = r7.f11776a
                    boolean r2 = r1.compareAndSet(r2, r3, r5)
                    if (r2 == 0) goto La
                    java.util.concurrent.atomic.AtomicInteger r8 = r0.f11774x
                    int r8 = r8.get()
                    int r7 = r7.f11777b
                    if (r8 != r7) goto L33
                    r0.a()
                L33:
                    return
            }
        }

        public C0104a(zk.b<? super T>[] r4, int r5) {
                r3 = this;
                r3.<init>()
                java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
                r0.<init>()
                r3.f11774x = r0
                r3.f11764a = r4
                r3.f11767d = r5
                int r0 = r5 >> 2
                int r5 = r5 - r0
                r3.f11768e = r5
                int r4 = r4.length
                java.util.concurrent.atomic.AtomicLongArray r5 = new java.util.concurrent.atomic.AtomicLongArray
                int r0 = r4 + r4
                int r1 = r0 + 1
                r5.<init>(r1)
                r3.f11765b = r5
                long r1 = (long) r4
                r5.lazySet(r0, r1)
                long[] r4 = new long[r4]
                r3.f11766c = r4
                return
        }

        public final void a() {
                r21 = this;
                r1 = r21
                int r0 = r1.getAndIncrement()
                if (r0 == 0) goto La
                goto L143
            La:
                int r0 = r1.f11763H
                r2 = 1
                r3 = 1
                r5 = 0
                r7 = 0
                if (r0 != r2) goto L9a
                Th.g<T> r0 = r1.f11770g
                zk.b<? super T>[] r8 = r1.f11764a
                java.util.concurrent.atomic.AtomicLongArray r9 = r1.f11765b
                long[] r10 = r1.f11766c
                int r11 = r10.length
                int r12 = r1.f11773k
                r13 = r2
            L20:
                r14 = r7
            L21:
                boolean r15 = r1.l
                if (r15 == 0) goto L2a
                r0.clear()
                goto L143
            L2a:
                boolean r15 = r0.isEmpty()
                if (r15 == 0) goto L3b
                int r0 = r8.length
            L31:
                if (r7 >= r0) goto L143
                r1 = r8[r7]
                r1.b()
                int r7 = r7 + 1
                goto L31
            L3b:
                long r15 = r9.get(r12)
                r17 = r10[r12]
                int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                if (r15 == 0) goto L7f
                int r15 = r11 + r12
                long r15 = r9.get(r15)
                int r15 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
                if (r15 != 0) goto L7f
                java.lang.Object r14 = r0.poll()     // Catch: java.lang.Throwable -> L6b
                if (r14 != 0) goto L60
                int r0 = r8.length
            L56:
                if (r7 >= r0) goto L143
                r1 = r8[r7]
                r1.b()
                int r7 = r7 + 1
                goto L56
            L60:
                r15 = r8[r12]
                r15.c(r14)
                long r17 = r17 + r3
                r10[r12] = r17
                r14 = r7
                goto L80
            L6b:
                r0 = move-exception
                Bh.b.j(r0)
                zk.c r1 = r1.f11769f
                r1.cancel()
                int r1 = r8.length
            L75:
                if (r7 >= r1) goto L143
                r2 = r8[r7]
                r2.onError(r0)
                int r7 = r7 + 1
                goto L75
            L7f:
                int r14 = r14 + r2
            L80:
                int r12 = r12 + 1
                if (r12 != r11) goto L85
                r12 = r7
            L85:
                if (r14 != r11) goto L21
                int r14 = r1.get()
                if (r14 != r13) goto L98
                r1.f11773k = r12
                int r13 = -r13
                int r13 = r1.addAndGet(r13)
                if (r13 != 0) goto L20
                goto L143
            L98:
                r13 = r14
                goto L20
            L9a:
                Th.g<T> r0 = r1.f11770g
                zk.b<? super T>[] r8 = r1.f11764a
                java.util.concurrent.atomic.AtomicLongArray r9 = r1.f11765b
                long[] r10 = r1.f11766c
                int r11 = r10.length
                int r12 = r1.f11773k
                int r13 = r1.f11775y
                r14 = r2
            La8:
                r16 = r2
                r15 = r7
            Lab:
                boolean r2 = r1.l
                if (r2 == 0) goto Lb4
                r0.clear()
                goto L143
            Lb4:
                boolean r2 = r1.f11772j
                r17 = r3
                if (r2 == 0) goto Lcc
                java.lang.Throwable r3 = r1.f11771h
                if (r3 == 0) goto Lcc
                r0.clear()
                int r0 = r8.length
            Lc2:
                if (r7 >= r0) goto L143
                r1 = r8[r7]
                r1.onError(r3)
                int r7 = r7 + 1
                goto Lc2
            Lcc:
                boolean r3 = r0.isEmpty()
                if (r2 == 0) goto Ldf
                if (r3 == 0) goto Ldf
                int r0 = r8.length
            Ld5:
                if (r7 >= r0) goto L143
                r1 = r8[r7]
                r1.b()
                int r7 = r7 + 1
                goto Ld5
            Ldf:
                if (r3 == 0) goto Le2
                goto L132
            Le2:
                long r2 = r9.get(r12)
                r19 = r10[r12]
                int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
                if (r2 == 0) goto L129
                int r2 = r11 + r12
                long r2 = r9.get(r2)
                int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r2 != 0) goto L129
                java.lang.Object r2 = r0.poll()     // Catch: java.lang.Throwable -> L115
                if (r2 != 0) goto Lfd
                goto L132
            Lfd:
                r3 = r8[r12]
                r3.c(r2)
                long r19 = r19 + r17
                r10[r12] = r19
                int r13 = r13 + 1
                int r2 = r1.f11768e
                if (r13 != r2) goto L113
                zk.c r2 = r1.f11769f
                long r3 = (long) r13
                r2.s(r3)
                r13 = r7
            L113:
                r15 = r7
                goto L12b
            L115:
                r0 = move-exception
                Bh.b.j(r0)
                zk.c r1 = r1.f11769f
                r1.cancel()
                int r1 = r8.length
            L11f:
                if (r7 >= r1) goto L143
                r2 = r8[r7]
                r2.onError(r0)
                int r7 = r7 + 1
                goto L11f
            L129:
                int r15 = r15 + 1
            L12b:
                int r12 = r12 + 1
                if (r12 != r11) goto L130
                r12 = r7
            L130:
                if (r15 != r11) goto L14b
            L132:
                int r2 = r1.get()
                if (r2 != r14) goto L144
                r1.f11773k = r12
                r1.f11775y = r13
                int r2 = -r14
                int r2 = r1.addAndGet(r2)
                if (r2 != 0) goto L144
            L143:
                return
            L144:
                r14 = r2
                r2 = r16
                r3 = r17
                goto La8
            L14b:
                r3 = r17
                goto Lab
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                r0 = 1
                r1.f11772j = r0
                r1.a()
                return
        }

        @Override // zk.b
        public final void c(T r2) {
                r1 = this;
                int r0 = r1.f11763H
                if (r0 != 0) goto L1a
                Th.g<T> r0 = r1.f11770g
                boolean r2 = r0.offer(r2)
                if (r2 != 0) goto L1a
                zk.c r2 = r1.f11769f
                r2.cancel()
                Bh.f r2 = new Bh.f
                r2.<init>()
                r1.onError(r2)
                return
            L1a:
                r1.a()
                return
        }

        @Override // zk.b
        public final void d(zk.c r4) {
                r3 = this;
                zk.c r0 = r3.f11769f
                boolean r0 = Qh.g.n(r0, r4)
                if (r0 == 0) goto L49
                r3.f11769f = r4
                boolean r0 = r4 instanceof Th.d
                if (r0 == 0) goto L37
                r0 = r4
                Th.d r0 = (Th.d) r0
                r1 = 7
                int r1 = r0.g(r1)
                r2 = 1
                if (r1 != r2) goto L26
                r3.f11763H = r1
                r3.f11770g = r0
                r3.f11772j = r2
                r3.e()
                r3.a()
                return
            L26:
                r2 = 2
                if (r1 != r2) goto L37
                r3.f11763H = r1
                r3.f11770g = r0
                r3.e()
                int r3 = r3.f11767d
                long r0 = (long) r3
                r4.s(r0)
                return
            L37:
                Th.h r0 = new Th.h
                int r1 = r3.f11767d
                r0.<init>(r1)
                r3.f11770g = r0
                r3.e()
                int r3 = r3.f11767d
                long r0 = (long) r3
                r4.s(r0)
            L49:
                return
        }

        public final void e() {
                r6 = this;
                zk.b<? super T>[] r0 = r6.f11764a
                int r1 = r0.length
                r2 = 0
            L4:
                if (r2 >= r1) goto L19
                java.util.concurrent.atomic.AtomicInteger r3 = r6.f11774x
                int r4 = r2 + 1
                r3.lazySet(r4)
                r3 = r0[r2]
                Lh.a$a$a r5 = new Lh.a$a$a
                r5.<init>(r6, r2, r1)
                r3.d(r5)
                r2 = r4
                goto L4
            L19:
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                r0.f11771h = r1
                r1 = 1
                r0.f11772j = r1
                r0.a()
                return
        }
    }

    public a(Ih.j r2, int r3, int r4) {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            r1.f11760b = r2
            r1.f11761c = r3
            r1.f11762d = r4
            return
    }

    @Override // p082de.AbstractC4927f
    public final int a1() {
            r0 = this;
            int r0 = r0.f11761c
            return r0
    }
}
