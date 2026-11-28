package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<T> extends Ch.a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.c f7783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Ih.r.b<T>> f7785d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicLong implements zk.c {
        private static final long serialVersionUID = 2845000326761540265L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ih.r.b<T> f7787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f7788c;

        public a(p522zh.f r1, Ih.r.b r2) {
                r0 = this;
                r0.<init>()
                r0.f7786a = r1
                r0.f7787b = r2
                return
        }

        public final boolean a() {
                r4 = this;
                long r0 = r4.get()
                r2 = -9223372036854775808
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto Lc
                r4 = 1
                return r4
            Lc:
                r4 = 0
                return r4
        }

        @Override // zk.c
        public final void cancel() {
                r4 = this;
                r0 = -9223372036854775808
                long r2 = r4.getAndSet(r0)
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 == 0) goto L12
                Ih.r$b<T> r0 = r4.f7787b
                r0.h(r4)
                r0.g()
            L12:
                return
        }

        @Override // zk.c
        public final void s(long r5) {
                r4 = this;
                boolean r0 = Qh.g.g(r5)
                if (r0 == 0) goto L2a
            L6:
                long r0 = r4.get()
                r2 = -9223372036854775808
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L11
                goto L25
            L11:
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L1b
                goto L25
            L1b:
                long r2 = com.apple.android.music.library3.librarypin.q.e(r0, r5)
                boolean r0 = r4.compareAndSet(r0, r2)
                if (r0 == 0) goto L6
            L25:
                Ih.r$b<T> r4 = r4.f7787b
                r4.g()
            L2a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.f<T>, Ah.b {
        public static final Ih.r.a[] l = null;
        private static final long serialVersionUID = -1672047311619175801L;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final Ih.r.a[] f7789x = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ih.r.b<T>> f7790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<zk.c> f7791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicBoolean f7792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ih.r.a<T>[]> f7793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f7794e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile Th.g<T> f7795f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f7796g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f7797h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public java.lang.Throwable f7798j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f7799k;

        static {
                r0 = 0
                Ih.r$a[] r1 = new Ih.r.a[r0]
                Ih.r.b.l = r1
                Ih.r$a[] r0 = new Ih.r.a[r0]
                Ih.r.b.f7789x = r0
                return
        }

        public b(java.util.concurrent.atomic.AtomicReference<Ih.r.b<T>> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f7790a = r1
                java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
                r1.<init>()
                r0.f7791b = r1
                java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
                r1.<init>()
                r0.f7792c = r1
                r0.f7794e = r2
                java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
                Ih.r$a[] r2 = Ih.r.b.l
                r1.<init>(r2)
                r0.f7793d = r1
                return
        }

        public final boolean a(boolean r3, boolean r4) {
                r2 = this;
                r0 = 0
                if (r3 == 0) goto L2c
                if (r4 == 0) goto L2c
                java.lang.Throwable r3 = r2.f7798j
                if (r3 == 0) goto Ld
                r2.i(r3)
                goto L2a
            Ld:
                java.util.concurrent.atomic.AtomicReference<Ih.r$a<T>[]> r2 = r2.f7793d
                Ih.r$a[] r3 = Ih.r.b.f7789x
                java.lang.Object r2 = r2.getAndSet(r3)
                Ih.r$a[] r2 = (Ih.r.a[]) r2
                int r3 = r2.length
            L18:
                if (r0 >= r3) goto L2a
                r4 = r2[r0]
                boolean r1 = r4.a()
                if (r1 != 0) goto L27
                zh.f r4 = r4.f7786a
                r4.b()
            L27:
                int r0 = r0 + 1
                goto L18
            L2a:
                r2 = 1
                return r2
            L2c:
                return r0
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                r0 = 1
                r1.f7797h = r0
                r1.g()
                return
        }

        @Override // zk.b
        public final void c(T r2) {
                r1 = this;
                int r0 = r1.f7796g
                if (r0 != 0) goto L15
                Th.g<T> r0 = r1.f7795f
                boolean r2 = r0.offer(r2)
                if (r2 != 0) goto L15
                Bh.f r2 = new Bh.f
                r2.<init>()
                r1.onError(r2)
                return
            L15:
                r1.g()
                return
        }

        @Override // zk.b
        public final void d(zk.c r4) {
                r3 = this;
                java.util.concurrent.atomic.AtomicReference<zk.c> r0 = r3.f7791b
                boolean r0 = Qh.g.e(r0, r4)
                if (r0 == 0) goto L3e
                boolean r0 = r4 instanceof Th.d
                if (r0 == 0) goto L2f
                r0 = r4
                Th.d r0 = (Th.d) r0
                r1 = 7
                int r1 = r0.g(r1)
                r2 = 1
                if (r1 != r2) goto L21
                r3.f7796g = r1
                r3.f7795f = r0
                r3.f7797h = r2
                r3.g()
                return
            L21:
                r2 = 2
                if (r1 != r2) goto L2f
                r3.f7796g = r1
                r3.f7795f = r0
                int r3 = r3.f7794e
                long r0 = (long) r3
                r4.s(r0)
                return
            L2f:
                Th.h r0 = new Th.h
                int r1 = r3.f7794e
                r0.<init>(r1)
                r3.f7795f = r0
                int r3 = r3.f7794e
                long r0 = (long) r3
                r4.s(r0)
            L3e:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r2 = this;
                java.util.concurrent.atomic.AtomicReference<Ih.r$a<T>[]> r0 = r2.f7793d
                Ih.r$a[] r1 = Ih.r.b.f7789x
                r0.getAndSet(r1)
            L7:
                java.util.concurrent.atomic.AtomicReference<Ih.r$b<T>> r0 = r2.f7790a
                r1 = 0
                boolean r1 = r0.compareAndSet(r2, r1)
                if (r1 == 0) goto L11
                goto L17
            L11:
                java.lang.Object r0 = r0.get()
                if (r0 == r2) goto L7
            L17:
                java.util.concurrent.atomic.AtomicReference<zk.c> r2 = r2.f7791b
                Qh.g.a(r2)
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference<Ih.r$a<T>[]> r1 = r1.f7793d
                java.lang.Object r1 = r1.get()
                Ih.r$a[] r0 = Ih.r.b.f7789x
                if (r1 != r0) goto Lc
                r1 = 1
                return r1
            Lc:
                r1 = 0
                return r1
        }

        public final void g() {
                r20 = this;
                r1 = r20
                int r0 = r1.getAndIncrement()
                if (r0 == 0) goto La
                goto Ld8
            La:
                Th.g<T> r0 = r1.f7795f
                int r2 = r1.f7799k
                int r3 = r1.f7794e
                int r4 = r3 >> 2
                int r3 = r3 - r4
                int r4 = r1.f7796g
                r5 = 1
                if (r4 == r5) goto L1a
                r4 = r5
                goto L1b
            L1a:
                r4 = 0
            L1b:
                r7 = r2
                r2 = r0
                r0 = r7
                r7 = r5
            L1f:
                if (r2 == 0) goto Lcf
                java.util.concurrent.atomic.AtomicReference<Ih.r$a<T>[]> r8 = r1.f7793d
                java.lang.Object r8 = r8.get()
                Ih.r$a[] r8 = (Ih.r.a[]) r8
                int r9 = r8.length
                r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r12 = 0
                r13 = 0
            L31:
                if (r12 >= r9) goto L4b
                r14 = r8[r12]
                long r15 = r14.get()
                r17 = -9223372036854775808
                int r17 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                if (r17 == 0) goto L48
                long r13 = r14.f7788c
                long r13 = r15 - r13
                long r10 = java.lang.Math.min(r13, r10)
                r13 = r5
            L48:
                int r12 = r12 + 1
                goto L31
            L4b:
                r14 = 0
                if (r13 != 0) goto L50
                r10 = r14
            L50:
                int r9 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
                if (r9 == 0) goto Lc2
                boolean r9 = r1.f7797h
                java.lang.Object r12 = r2.poll()     // Catch: java.lang.Throwable -> Laa
                if (r12 != 0) goto L5e
                r13 = r5
                goto L5f
            L5e:
                r13 = 0
            L5f:
                boolean r9 = r1.a(r9, r13)
                if (r9 == 0) goto L67
                goto Ld8
            L67:
                if (r13 == 0) goto L6a
                goto Lc2
            L6a:
                int r9 = r8.length
                r13 = 0
            L6c:
                r16 = 1
                if (r13 >= r9) goto L88
                r6 = r8[r13]
                boolean r19 = r6.a()
                if (r19 != 0) goto L83
                zh.f r14 = r6.f7786a
                r14.c(r12)
                long r14 = r6.f7788c
                long r14 = r14 + r16
                r6.f7788c = r14
            L83:
                int r13 = r13 + 1
                r14 = 0
                goto L6c
            L88:
                if (r4 == 0) goto L9b
                int r0 = r0 + 1
                if (r0 != r3) goto L9b
                java.util.concurrent.atomic.AtomicReference<zk.c> r0 = r1.f7791b
                java.lang.Object r0 = r0.get()
                zk.c r0 = (zk.c) r0
                long r12 = (long) r3
                r0.s(r12)
                r0 = 0
            L9b:
                long r10 = r10 - r16
                java.util.concurrent.atomic.AtomicReference<Ih.r$a<T>[]> r6 = r1.f7793d
                java.lang.Object r6 = r6.get()
                if (r8 == r6) goto La7
                goto L1f
            La7:
                r14 = 0
                goto L50
            Laa:
                r0 = move-exception
                Bh.b.j(r0)
                java.util.concurrent.atomic.AtomicReference<zk.c> r3 = r1.f7791b
                java.lang.Object r3 = r3.get()
                zk.c r3 = (zk.c) r3
                r3.cancel()
                r2.clear()
                r1.f7797h = r5
                r1.i(r0)
                return
            Lc2:
                boolean r6 = r1.f7797h
                boolean r8 = r2.isEmpty()
                boolean r6 = r1.a(r6, r8)
                if (r6 == 0) goto Lcf
                goto Ld8
            Lcf:
                r1.f7799k = r0
                int r6 = -r7
                int r7 = r1.addAndGet(r6)
                if (r7 != 0) goto Ld9
            Ld8:
                return
            Ld9:
                if (r2 != 0) goto L1f
                Th.g<T> r2 = r1.f7795f
                goto L1f
        }

        public final void h(Ih.r.a<T> r8) {
                r7 = this;
            L0:
                java.util.concurrent.atomic.AtomicReference<Ih.r$a<T>[]> r0 = r7.f7793d
                java.lang.Object r1 = r0.get()
                Ih.r$a[] r1 = (Ih.r.a[]) r1
                int r2 = r1.length
                if (r2 != 0) goto Lc
                goto L1b
            Lc:
                r3 = 0
                r4 = r3
            Le:
                if (r4 >= r2) goto L18
                r5 = r1[r4]
                if (r5 != r8) goto L15
                goto L19
            L15:
                int r4 = r4 + 1
                goto Le
            L18:
                r4 = -1
            L19:
                if (r4 >= 0) goto L1c
            L1b:
                return
            L1c:
                r5 = 1
                if (r2 != r5) goto L22
                Ih.r$a[] r2 = Ih.r.b.l
                goto L31
            L22:
                int r6 = r2 + (-1)
                Ih.r$a[] r6 = new Ih.r.a[r6]
                java.lang.System.arraycopy(r1, r3, r6, r3, r4)
                int r3 = r4 + 1
                int r2 = r2 - r4
                int r2 = r2 - r5
                java.lang.System.arraycopy(r1, r3, r6, r4, r2)
                r2 = r6
            L31:
                boolean r3 = r0.compareAndSet(r1, r2)
                if (r3 == 0) goto L38
                return
            L38:
                java.lang.Object r3 = r0.get()
                if (r3 == r1) goto L31
                goto L0
        }

        public final void i(java.lang.Throwable r5) {
                r4 = this;
                java.util.concurrent.atomic.AtomicReference<Ih.r$a<T>[]> r4 = r4.f7793d
                Ih.r$a[] r0 = Ih.r.b.f7789x
                java.lang.Object r4 = r4.getAndSet(r0)
                Ih.r$a[] r4 = (Ih.r.a[]) r4
                int r0 = r4.length
                r1 = 0
            Lc:
                if (r1 >= r0) goto L1e
                r2 = r4[r1]
                boolean r3 = r2.a()
                if (r3 != 0) goto L1b
                zh.f r2 = r2.f7786a
                r2.onError(r5)
            L1b:
                int r1 = r1 + 1
                goto Lc
            L1e:
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f7797h
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r1.f7798j = r2
                r2 = 1
                r1.f7797h = r2
                r1.g()
                return
        }
    }

    public r(p522zh.c r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f7783b = r1
            r0.f7784c = r2
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            r0.f7785d = r1
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r6) {
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<Ih.r$b<T>> r0 = r5.f7785d
            java.lang.Object r1 = r0.get()
            Ih.r$b r1 = (Ih.r.b) r1
            if (r1 != 0) goto L20
            Ih.r$b r2 = new Ih.r$b
            int r3 = r5.f7784c
            r2.<init>(r0, r3)
        L11:
            boolean r3 = r0.compareAndSet(r1, r2)
            if (r3 == 0) goto L19
            r1 = r2
            goto L20
        L19:
            java.lang.Object r3 = r0.get()
            if (r3 == r1) goto L11
            goto L0
        L20:
            Ih.r$a r5 = new Ih.r$a
            r5.<init>(r6, r1)
            r6.d(r5)
        L28:
            java.util.concurrent.atomic.AtomicReference<Ih.r$a<T>[]> r6 = r1.f7793d
            java.lang.Object r0 = r6.get()
            Ih.r$a[] r0 = (Ih.r.a[]) r0
            Ih.r$a[] r2 = Ih.r.b.f7789x
            if (r0 != r2) goto L42
            java.lang.Throwable r6 = r1.f7798j
            zh.f r5 = r5.f7786a
            if (r6 == 0) goto L3e
            r5.onError(r6)
            return
        L3e:
            r5.b()
            return
        L42:
            int r2 = r0.length
            int r3 = r2 + 1
            Ih.r$a[] r3 = new Ih.r.a[r3]
            r4 = 0
            java.lang.System.arraycopy(r0, r4, r3, r4, r2)
            r3[r2] = r5
        L4d:
            boolean r2 = r6.compareAndSet(r0, r3)
            if (r2 == 0) goto L61
            boolean r6 = r5.a()
            if (r6 == 0) goto L5d
            r1.h(r5)
            return
        L5d:
            r1.g()
            return
        L61:
            java.lang.Object r2 = r6.get()
            if (r2 == r0) goto L4d
            goto L28
    }

    public final void i(Dh.e<? super Ah.b> r5) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<Ih.r$b<T>> r0 = r4.f7785d
            java.lang.Object r1 = r0.get()
            Ih.r$b r1 = (Ih.r.b) r1
            if (r1 == 0) goto L10
            boolean r2 = r1.e()
            if (r2 == 0) goto L1e
        L10:
            Ih.r$b r2 = new Ih.r$b
            int r3 = r4.f7784c
            r2.<init>(r0, r3)
        L17:
            boolean r3 = r0.compareAndSet(r1, r2)
            if (r3 == 0) goto L43
            r1 = r2
        L1e:
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f7792c
            boolean r2 = r0.get()
            r3 = 0
            if (r2 != 0) goto L2f
            r2 = 1
            boolean r0 = r0.compareAndSet(r3, r2)
            if (r0 == 0) goto L2f
            r3 = r2
        L2f:
            r5.accept(r1)     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L39
            zh.c r4 = r4.f7783b
            r4.a(r1)
        L39:
            return
        L3a:
            r4 = move-exception
            Bh.b.j(r4)
            java.lang.RuntimeException r4 = Rh.f.c(r4)
            throw r4
        L43:
            java.lang.Object r3 = r0.get()
            if (r3 == r1) goto L17
            goto L0
    }

    public final void j() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<Ih.r$b<T>> r2 = r2.f7785d
            java.lang.Object r0 = r2.get()
            Ih.r$b r0 = (Ih.r.b) r0
            if (r0 == 0) goto L1e
            boolean r1 = r0.e()
            if (r1 == 0) goto L1e
        L10:
            r1 = 0
            boolean r1 = r2.compareAndSet(r0, r1)
            if (r1 == 0) goto L18
            return
        L18:
            java.lang.Object r1 = r2.get()
            if (r1 == r0) goto L10
        L1e:
            return
    }
}
