package Xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends Xh.d<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Xh.a.C0279a[] f26392g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Xh.a.C0279a[] f26393h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.lang.Object> f26394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Xh.a.C0279a<T>[]> f26395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.locks.Lock f26396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.locks.Lock f26397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> f26398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f26399f;

    /* JADX INFO: renamed from: Xh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0279a<T> implements Ah.b, Dh.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f26400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Xh.a<T> f26401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f26402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f26403d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Rh.a<java.lang.Object> f26404e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f26405f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f26406g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f26407h;

        public C0279a(p522zh.k<? super T> r1, Xh.a<T> r2) {
                r0 = this;
                r0.<init>()
                r0.f26400a = r1
                r0.f26401b = r2
                return
        }

        public final void a(long r3, java.lang.Object r5) {
                r2 = this;
                boolean r0 = r2.f26406g
                if (r0 == 0) goto L5
                return
            L5:
                boolean r0 = r2.f26405f
                if (r0 != 0) goto L37
                monitor-enter(r2)
                boolean r0 = r2.f26406g     // Catch: java.lang.Throwable -> L10
                if (r0 == 0) goto L12
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
                return
            L10:
                r3 = move-exception
                goto L35
            L12:
                long r0 = r2.f26407h     // Catch: java.lang.Throwable -> L10
                int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r3 != 0) goto L1a
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
                return
            L1a:
                boolean r3 = r2.f26403d     // Catch: java.lang.Throwable -> L10
                if (r3 == 0) goto L2e
                Rh.a<java.lang.Object> r3 = r2.f26404e     // Catch: java.lang.Throwable -> L10
                if (r3 != 0) goto L29
                Rh.a r3 = new Rh.a     // Catch: java.lang.Throwable -> L10
                r3.<init>()     // Catch: java.lang.Throwable -> L10
                r2.f26404e = r3     // Catch: java.lang.Throwable -> L10
            L29:
                r3.a(r5)     // Catch: java.lang.Throwable -> L10
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
                return
            L2e:
                r3 = 1
                r2.f26402c = r3     // Catch: java.lang.Throwable -> L10
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
                r2.f26405f = r3
                goto L37
            L35:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L10
                throw r3
            L37:
                r2.test(r5)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                boolean r0 = r1.f26406g
                if (r0 != 0) goto Lc
                r0 = 1
                r1.f26406g = r0
                Xh.a<T> r0 = r1.f26401b
                r0.p(r1)
            Lc:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f26406g
                return r0
        }

        @Override // Dh.h
        public final boolean test(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r1.f26406g
                if (r0 != 0) goto L1f
                zh.k<? super T> r1 = r1.f26400a
                Rh.g r0 = Rh.g.COMPLETE
                if (r2 != r0) goto Le
                r1.b()
                goto L1f
            Le:
                boolean r0 = r2 instanceof Rh.g.b
                if (r0 == 0) goto L1a
                Rh.g$b r2 = (Rh.g.b) r2
                java.lang.Throwable r2 = r2.f18302a
                r1.onError(r2)
                goto L1f
            L1a:
                r1.c(r2)
                r1 = 0
                return r1
            L1f:
                r1 = 1
                return r1
        }
    }

    static {
            r0 = 0
            Xh.a$a[] r1 = new Xh.a.C0279a[r0]
            Xh.a.f26392g = r1
            Xh.a$a[] r0 = new Xh.a.C0279a[r0]
            Xh.a.f26393h = r0
            return
    }

    public a() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = new java.util.concurrent.locks.ReentrantReadWriteLock
            r0.<init>()
            java.util.concurrent.locks.Lock r1 = r0.readLock()
            r2.f26396c = r1
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r2.f26397d = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            Xh.a$a[] r1 = Xh.a.f26392g
            r0.<init>(r1)
            r2.f26395b = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r2.f26394a = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.f26398e = r0
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r0.f26398e
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Lb
            r1.dispose()
        Lb:
            return
    }

    @Override // p522zh.k
    public final void b() {
            r7 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r7.f26398e
            Rh.f$a r1 = Rh.f.f18301a
        L4:
            r2 = 0
            boolean r2 = r0.compareAndSet(r2, r1)
            if (r2 == 0) goto L39
            Rh.g r0 = Rh.g.COMPLETE
            java.util.concurrent.locks.Lock r1 = r7.f26397d
            r1.lock()
            long r2 = r7.f26399f
            r4 = 1
            long r2 = r2 + r4
            r7.f26399f = r2
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r2 = r7.f26394a
            r2.lazySet(r0)
            r1.unlock()
            java.util.concurrent.atomic.AtomicReference<Xh.a$a<T>[]> r1 = r7.f26395b
            Xh.a$a[] r2 = Xh.a.f26393h
            java.lang.Object r1 = r1.getAndSet(r2)
            Xh.a$a[] r1 = (Xh.a.C0279a[]) r1
            int r2 = r1.length
            r3 = 0
        L2d:
            if (r3 >= r2) goto L3f
            r4 = r1[r3]
            long r5 = r7.f26399f
            r4.a(r5, r0)
            int r3 = r3 + 1
            goto L2d
        L39:
            java.lang.Object r2 = r0.get()
            if (r2 == 0) goto L4
        L3f:
            return
    }

    @Override // p522zh.k
    public final void c(T r7) {
            r6 = this;
            java.lang.String r0 = "onNext called with a null value."
            Rh.f.b(r7, r0)
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r6.f26398e
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Le
            goto L38
        Le:
            java.util.concurrent.locks.Lock r0 = r6.f26397d
            r0.lock()
            long r1 = r6.f26399f
            r3 = 1
            long r1 = r1 + r3
            r6.f26399f = r1
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r6.f26394a
            r1.lazySet(r7)
            r0.unlock()
            java.util.concurrent.atomic.AtomicReference<Xh.a$a<T>[]> r0 = r6.f26395b
            java.lang.Object r0 = r0.get()
            Xh.a$a[] r0 = (Xh.a.C0279a[]) r0
            int r1 = r0.length
            r2 = 0
        L2c:
            if (r2 >= r1) goto L38
            r3 = r0[r2]
            long r4 = r6.f26399f
            r3.a(r4, r7)
            int r2 = r2 + 1
            goto L2c
        L38:
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r7) {
            r6 = this;
            Xh.a$a r0 = new Xh.a$a
            r0.<init>(r7, r6)
            r7.a(r0)
        L8:
            java.util.concurrent.atomic.AtomicReference<Xh.a$a<T>[]> r1 = r6.f26395b
            java.lang.Object r2 = r1.get()
            Xh.a$a[] r2 = (Xh.a.C0279a[]) r2
            Xh.a$a[] r3 = Xh.a.f26393h
            if (r2 != r3) goto L28
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r6 = r6.f26398e
            java.lang.Object r6 = r6.get()
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            Rh.f$a r0 = Rh.f.f18301a
            if (r6 != r0) goto L24
            r7.b()
            return
        L24:
            r7.onError(r6)
            return
        L28:
            int r3 = r2.length
            int r4 = r3 + 1
            Xh.a$a[] r4 = new Xh.a.C0279a[r4]
            r5 = 0
            java.lang.System.arraycopy(r2, r5, r4, r5, r3)
            r4[r3] = r0
        L33:
            boolean r3 = r1.compareAndSet(r2, r4)
            if (r3 == 0) goto Lb4
            boolean r7 = r0.f26406g
            if (r7 == 0) goto L41
            r6.p(r0)
            return
        L41:
            boolean r6 = r0.f26406g
            if (r6 == 0) goto L47
            goto Lb1
        L47:
            monitor-enter(r0)
            boolean r6 = r0.f26406g     // Catch: java.lang.Throwable -> L4e
            if (r6 == 0) goto L51
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4e
            return
        L4e:
            r6 = move-exception
            goto Lb2
        L51:
            boolean r6 = r0.f26402c     // Catch: java.lang.Throwable -> L4e
            if (r6 == 0) goto L57
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4e
            return
        L57:
            Xh.a<T> r6 = r0.f26401b     // Catch: java.lang.Throwable -> L4e
            java.util.concurrent.locks.Lock r7 = r6.f26396c     // Catch: java.lang.Throwable -> L4e
            r7.lock()     // Catch: java.lang.Throwable -> L4e
            long r1 = r6.f26399f     // Catch: java.lang.Throwable -> L4e
            r0.f26407h = r1     // Catch: java.lang.Throwable -> L4e
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r6 = r6.f26394a     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L4e
            r7.unlock()     // Catch: java.lang.Throwable -> L4e
            r7 = 1
            if (r6 == 0) goto L70
            r1 = r7
            goto L71
        L70:
            r1 = r5
        L71:
            r0.f26403d = r1     // Catch: java.lang.Throwable -> L4e
            r0.f26402c = r7     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4e
            if (r6 == 0) goto Lb1
            boolean r6 = r0.test(r6)
            if (r6 == 0) goto L7f
            goto Lb1
        L7f:
            boolean r6 = r0.f26406g
            if (r6 == 0) goto L84
            goto Lb1
        L84:
            monitor-enter(r0)
            Rh.a<java.lang.Object> r6 = r0.f26404e     // Catch: java.lang.Throwable -> L8d
            if (r6 != 0) goto L8f
            r0.f26403d = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
            return
        L8d:
            r6 = move-exception
            goto Laf
        L8f:
            r7 = 0
            r0.f26404e = r7     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.Object[] r6 = r6.f18297a
        L95:
            if (r6 == 0) goto L7f
            r7 = r5
        L98:
            r1 = 4
            if (r7 >= r1) goto Laa
            r2 = r6[r7]
            if (r2 != 0) goto La0
            goto Laa
        La0:
            boolean r1 = r0.test(r2)
            if (r1 == 0) goto La7
            goto L7f
        La7:
            int r7 = r7 + 1
            goto L98
        Laa:
            r6 = r6[r1]
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            goto L95
        Laf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
            throw r6
        Lb1:
            return
        Lb2:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4e
            throw r6
        Lb4:
            java.lang.Object r3 = r1.get()
            if (r3 == r2) goto L33
            goto L8
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r7) {
            r6 = this;
            java.lang.String r0 = "onError called with a null Throwable."
            Rh.f.b(r7, r0)
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r6.f26398e
        L7:
            r1 = 0
            boolean r1 = r0.compareAndSet(r1, r7)
            if (r1 == 0) goto L40
            Rh.g$b r0 = new Rh.g$b
            r0.<init>(r7)
            java.util.concurrent.locks.Lock r7 = r6.f26397d
            r7.lock()
            long r1 = r6.f26399f
            r3 = 1
            long r1 = r1 + r3
            r6.f26399f = r1
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r6.f26394a
            r1.lazySet(r0)
            r7.unlock()
            java.util.concurrent.atomic.AtomicReference<Xh.a$a<T>[]> r7 = r6.f26395b
            Xh.a$a[] r1 = Xh.a.f26393h
            java.lang.Object r7 = r7.getAndSet(r1)
            Xh.a$a[] r7 = (Xh.a.C0279a[]) r7
            int r1 = r7.length
            r2 = 0
        L33:
            if (r2 >= r1) goto L3f
            r3 = r7[r2]
            long r4 = r6.f26399f
            r3.a(r4, r0)
            int r2 = r2 + 1
            goto L33
        L3f:
            return
        L40:
            java.lang.Object r1 = r0.get()
            if (r1 == 0) goto L7
            Vh.a.a(r7)
            return
    }

    public final void p(Xh.a.C0279a<T> r8) {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<Xh.a$a<T>[]> r0 = r7.f26395b
            java.lang.Object r1 = r0.get()
            Xh.a$a[] r1 = (Xh.a.C0279a[]) r1
            int r2 = r1.length
            if (r2 != 0) goto Lc
            goto L37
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
            goto L37
        L1c:
            r5 = 1
            if (r2 != r5) goto L22
            Xh.a$a[] r2 = Xh.a.f26392g
            goto L31
        L22:
            int r6 = r2 + (-1)
            Xh.a$a[] r6 = new Xh.a.C0279a[r6]
            java.lang.System.arraycopy(r1, r3, r6, r3, r4)
            int r3 = r4 + 1
            int r2 = r2 - r4
            int r2 = r2 - r5
            java.lang.System.arraycopy(r1, r3, r6, r4, r2)
            r2 = r6
        L31:
            boolean r3 = r0.compareAndSet(r1, r2)
            if (r3 == 0) goto L38
        L37:
            return
        L38:
            java.lang.Object r3 = r0.get()
            if (r3 == r1) goto L31
            goto L0
    }
}
