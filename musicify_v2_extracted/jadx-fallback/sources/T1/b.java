package T1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<V> implements Zf.q<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f20757d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.logging.Logger f20758e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final T1.b.a f20759f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.Object f20760g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.lang.Object f20761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile T1.b.d f20762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile T1.b.h f20763c;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public abstract boolean a(T1.b<?> r1, T1.b.d r2, T1.b.d r3);

        public abstract boolean b(T1.b<?> r1, java.lang.Object r2, java.lang.Object r3);

        public abstract boolean c(T1.b<?> r1, T1.b.h r2, T1.b.h r3);

        public abstract void d(T1.b.h r1, T1.b.h r2);

        public abstract void e(T1.b.h r1, java.lang.Thread r2);
    }

    /* JADX INFO: renamed from: T1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0207b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final T1.b.C0207b f20764c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final T1.b.C0207b f20765d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f20766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.CancellationException f20767b;

        static {
                boolean r0 = T1.b.f20757d
                r1 = 0
                if (r0 == 0) goto La
                T1.b.C0207b.f20765d = r1
                T1.b.C0207b.f20764c = r1
                return
            La:
                T1.b$b r0 = new T1.b$b
                r2 = 0
                r0.<init>(r2, r1)
                T1.b.C0207b.f20765d = r0
                T1.b$b r0 = new T1.b$b
                r2 = 1
                r0.<init>(r2, r1)
                T1.b.C0207b.f20764c = r0
                return
        }

        public C0207b(boolean r1, java.util.concurrent.CancellationException r2) {
                r0 = this;
                r0.<init>()
                r0.f20766a = r1
                r0.f20767b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f20768a;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends java.lang.Throwable {
            @Override // java.lang.Throwable
            public final synchronized java.lang.Throwable fillInStackTrace() {
                    r0 = this;
                    monitor-enter(r0)
                    monitor-exit(r0)
                    return r0
            }
        }

        static {
                T1.b$c r0 = new T1.b$c
                T1.b$c$a r1 = new T1.b$c$a
                java.lang.String r2 = "Failure occurred while trying to finish a future."
                r1.<init>(r2)
                r0.<init>(r1)
                return
        }

        public c(java.lang.Throwable r2) {
                r1 = this;
                r1.<init>()
                boolean r0 = T1.b.f20757d
                r2.getClass()
                r1.f20768a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final T1.b.d f20769d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Runnable f20770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.Executor f20771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T1.b.d f20772c;

        static {
                T1.b$d r0 = new T1.b$d
                r1 = 0
                r0.<init>(r1, r1)
                T1.b.d.f20769d = r0
                return
        }

        public d(java.lang.Runnable r1, java.util.concurrent.Executor r2) {
                r0 = this;
                r0.<init>()
                r0.f20770a = r1
                r0.f20771b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends T1.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b.h, java.lang.Thread> f20773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b.h, T1.b.h> f20774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, T1.b.h> f20775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, T1.b.d> f20776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, java.lang.Object> f20777e;

        public e(java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b.h, java.lang.Thread> r1, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b.h, T1.b.h> r2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, T1.b.h> r3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, T1.b.d> r4, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, java.lang.Object> r5) {
                r0 = this;
                r0.<init>()
                r0.f20773a = r1
                r0.f20774b = r2
                r0.f20775c = r3
                r0.f20776d = r4
                r0.f20777e = r5
                return
        }

        @Override // T1.b.a
        public final boolean a(T1.b<?> r3, T1.b.d r4, T1.b.d r5) {
                r2 = this;
            L0:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, T1.b$d> r0 = r2.f20776d
                boolean r1 = r0.compareAndSet(r3, r4, r5)
                if (r1 == 0) goto La
                r2 = 1
                return r2
            La:
                java.lang.Object r0 = r0.get(r3)
                if (r0 == r4) goto L0
                r2 = 0
                return r2
        }

        @Override // T1.b.a
        public final boolean b(T1.b<?> r3, java.lang.Object r4, java.lang.Object r5) {
                r2 = this;
            L0:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, java.lang.Object> r0 = r2.f20777e
                boolean r1 = r0.compareAndSet(r3, r4, r5)
                if (r1 == 0) goto La
                r2 = 1
                return r2
            La:
                java.lang.Object r0 = r0.get(r3)
                if (r0 == r4) goto L0
                r2 = 0
                return r2
        }

        @Override // T1.b.a
        public final boolean c(T1.b<?> r3, T1.b.h r4, T1.b.h r5) {
                r2 = this;
            L0:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b, T1.b$h> r0 = r2.f20775c
                boolean r1 = r0.compareAndSet(r3, r4, r5)
                if (r1 == 0) goto La
                r2 = 1
                return r2
            La:
                java.lang.Object r0 = r0.get(r3)
                if (r0 == r4) goto L0
                r2 = 0
                return r2
        }

        @Override // T1.b.a
        public final void d(T1.b.h r1, T1.b.h r2) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b$h, T1.b$h> r0 = r0.f20774b
                r0.lazySet(r1, r2)
                return
        }

        @Override // T1.b.a
        public final void e(T1.b.h r1, java.lang.Thread r2) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<T1.b$h, java.lang.Thread> r0 = r0.f20773a
                r0.lazySet(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<V> implements java.lang.Runnable {
        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends T1.b.a {
        @Override // T1.b.a
        public final boolean a(T1.b<?> r1, T1.b.d r2, T1.b.d r3) {
                r0 = this;
                monitor-enter(r1)
                T1.b$d r0 = r1.f20762b     // Catch: java.lang.Throwable -> La
                if (r0 != r2) goto Lc
                r1.f20762b = r3     // Catch: java.lang.Throwable -> La
                r0 = 1
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                return r0
            La:
                r0 = move-exception
                goto Lf
            Lc:
                r0 = 0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                return r0
            Lf:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                throw r0
        }

        @Override // T1.b.a
        public final boolean b(T1.b<?> r1, java.lang.Object r2, java.lang.Object r3) {
                r0 = this;
                monitor-enter(r1)
                java.lang.Object r0 = r1.f20761a     // Catch: java.lang.Throwable -> La
                if (r0 != r2) goto Lc
                r1.f20761a = r3     // Catch: java.lang.Throwable -> La
                r0 = 1
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                return r0
            La:
                r0 = move-exception
                goto Lf
            Lc:
                r0 = 0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                return r0
            Lf:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                throw r0
        }

        @Override // T1.b.a
        public final boolean c(T1.b<?> r1, T1.b.h r2, T1.b.h r3) {
                r0 = this;
                monitor-enter(r1)
                T1.b$h r0 = r1.f20763c     // Catch: java.lang.Throwable -> La
                if (r0 != r2) goto Lc
                r1.f20763c = r3     // Catch: java.lang.Throwable -> La
                r0 = 1
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                return r0
            La:
                r0 = move-exception
                goto Lf
            Lc:
                r0 = 0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                return r0
            Lf:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> La
                throw r0
        }

        @Override // T1.b.a
        public final void d(T1.b.h r1, T1.b.h r2) {
                r0 = this;
                r1.f20780b = r2
                return
        }

        @Override // T1.b.a
        public final void e(T1.b.h r1, java.lang.Thread r2) {
                r0 = this;
                r1.f20779a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final T1.b.h f20778c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile java.lang.Thread f20779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile T1.b.h f20780b;

        static {
                T1.b$h r0 = new T1.b$h
                r0.<init>()
                T1.b.h.f20778c = r0
                return
        }

        public h() {
                r2 = this;
                r2.<init>()
                T1.b$a r0 = T1.b.f20759f
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r0.e(r2, r1)
                return
        }
    }

    static {
            java.lang.String r0 = "b"
            java.lang.String r1 = "a"
            java.lang.Class<T1.b$h> r2 = T1.b.h.class
            java.lang.String r3 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r4 = "false"
            java.lang.String r3 = java.lang.System.getProperty(r3, r4)
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            T1.b.f20757d = r3
            java.lang.Class<T1.b> r3 = T1.b.class
            java.lang.String r4 = r3.getName()
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            T1.b.f20758e = r4
            T1.b$e r5 = new T1.b$e     // Catch: java.lang.Throwable -> L43
            java.lang.Class<java.lang.Thread> r4 = java.lang.Thread.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r4, r1)     // Catch: java.lang.Throwable -> L43
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r2, r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r4 = "c"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r4)     // Catch: java.lang.Throwable -> L43
            java.lang.Class<T1.b$d> r2 = T1.b.d.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r0)     // Catch: java.lang.Throwable -> L43
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r0, r1)     // Catch: java.lang.Throwable -> L43
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L43
            r0 = 0
            goto L49
        L43:
            r0 = move-exception
            T1.b$g r5 = new T1.b$g
            r5.<init>()
        L49:
            T1.b.f20759f = r5
            if (r0 == 0) goto L56
            java.util.logging.Logger r1 = T1.b.f20758e
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "SafeAtomicHelper is broken!"
            r1.log(r2, r3, r0)
        L56:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            T1.b.f20760g = r0
            return
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void g(T1.b<?> r4) {
        L0:
            T1.b$h r0 = r4.f20763c
            T1.b$a r1 = T1.b.f20759f
            T1.b$h r2 = T1.b.h.f20778c
            boolean r1 = r1.c(r4, r0, r2)
            if (r1 == 0) goto L0
        Lc:
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.Thread r2 = r0.f20779a
            if (r2 == 0) goto L18
            r0.f20779a = r1
            java.util.concurrent.locks.LockSupport.unpark(r2)
        L18:
            T1.b$h r0 = r0.f20780b
            goto Lc
        L1b:
            r4.e()
        L1e:
            T1.b$d r0 = r4.f20762b
            T1.b$a r2 = T1.b.f20759f
            T1.b$d r3 = T1.b.d.f20769d
            boolean r2 = r2.a(r4, r0, r3)
            if (r2 == 0) goto L1e
            r4 = r1
        L2b:
            if (r0 == 0) goto L34
            T1.b$d r2 = r0.f20772c
            r0.f20772c = r4
            r4 = r0
            r0 = r2
            goto L2b
        L34:
            if (r4 == 0) goto L4b
            T1.b$d r0 = r4.f20772c
            java.lang.Runnable r2 = r4.f20770a
            boolean r3 = r2 instanceof T1.b.f
            if (r3 != 0) goto L45
            java.util.concurrent.Executor r4 = r4.f20771b
            n(r2, r4)
            r4 = r0
            goto L34
        L45:
            T1.b$f r2 = (T1.b.f) r2
            r2.getClass()
            throw r1
        L4b:
            return
    }

    public static void n(java.lang.Runnable r4, java.util.concurrent.Executor r5) {
            r5.execute(r4)     // Catch: java.lang.RuntimeException -> L4
            return
        L4:
            r0 = move-exception
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "RuntimeException while executing runnable "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = " with executor "
            r2.append(r4)
            r2.append(r5)
            java.lang.String r4 = r2.toString()
            java.util.logging.Logger r5 = T1.b.f20758e
            r5.log(r1, r4, r0)
            return
    }

    public static java.lang.Object q(java.lang.Object r2) throws java.util.concurrent.ExecutionException {
            boolean r0 = r2 instanceof T1.b.C0207b
            if (r0 != 0) goto L18
            boolean r0 = r2 instanceof T1.b.c
            if (r0 != 0) goto Le
            java.lang.Object r0 = T1.b.f20760g
            if (r2 != r0) goto Ld
            r2 = 0
        Ld:
            return r2
        Le:
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            T1.b$c r2 = (T1.b.c) r2
            java.lang.Throwable r2 = r2.f20768a
            r0.<init>(r2)
            throw r0
        L18:
            T1.b$b r2 = (T1.b.C0207b) r2
            java.util.concurrent.CancellationException r2 = r2.f20767b
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Task was cancelled."
            r0.<init>(r1)
            r0.initCause(r2)
            throw r0
    }

    public static <V> V r(java.util.concurrent.Future<V> r1) throws java.util.concurrent.ExecutionException {
            r0 = 0
        L1:
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lf java.lang.InterruptedException -> L1a
            if (r0 == 0) goto Le
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        Le:
            return r1
        Lf:
            r1 = move-exception
            if (r0 == 0) goto L19
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L19:
            throw r1
        L1a:
            r0 = 1
            goto L1
    }

    public final void a(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.String r0 = "]"
            java.lang.Object r1 = r(r3)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
            java.lang.String r2 = "SUCCESS, result=["
            r4.append(r2)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
            if (r1 != r3) goto L10
            java.lang.String r3 = "this future"
            goto L14
        L10:
            java.lang.String r3 = java.lang.String.valueOf(r1)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
        L14:
            r4.append(r3)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
            r4.append(r0)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
            return
        L1b:
            r3 = move-exception
            goto L1f
        L1d:
            r3 = move-exception
            goto L37
        L1f:
            java.lang.String r0 = "UNKNOWN, cause=["
            r4.append(r0)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = " thrown from get()]"
            r4.append(r3)
            goto L46
        L31:
            java.lang.String r3 = "CANCELLED"
            r4.append(r3)
            goto L46
        L37:
            java.lang.String r1 = "FAILURE, cause=["
            r4.append(r1)
            java.lang.Throwable r3 = r3.getCause()
            r4.append(r3)
            r4.append(r0)
        L46:
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r7) {
            r6 = this;
            java.lang.Object r0 = r6.f20761a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r2
        L9:
            boolean r4 = r0 instanceof T1.b.f
            r3 = r3 | r4
            if (r3 == 0) goto L43
            boolean r3 = T1.b.f20757d
            if (r3 == 0) goto L1f
            T1.b$b r3 = new T1.b$b
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r7, r4)
            goto L26
        L1f:
            if (r7 == 0) goto L24
            T1.b$b r3 = T1.b.C0207b.f20764c
            goto L26
        L24:
            T1.b$b r3 = T1.b.C0207b.f20765d
        L26:
            T1.b$a r7 = T1.b.f20759f
            boolean r7 = r7.b(r6, r0, r3)
            if (r7 == 0) goto L3d
            g(r6)
            boolean r6 = r0 instanceof T1.b.f
            if (r6 != 0) goto L36
            return r1
        L36:
            T1.b$f r0 = (T1.b.f) r0
            r0.getClass()
            r6 = 0
            throw r6
        L3d:
            java.lang.Object r0 = r6.f20761a
            boolean r7 = r0 instanceof T1.b.f
            if (r7 != 0) goto L26
        L43:
            return r2
    }

    public void e() {
            r0 = this;
            return
    }

    @Override // java.util.concurrent.Future
    public final V get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L5f
            java.lang.Object r0 = r6.f20761a
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            r3 = r2
            goto Lf
        Le:
            r3 = r1
        Lf:
            boolean r4 = r0 instanceof T1.b.f
            r4 = r4 ^ r2
            r3 = r3 & r4
            if (r3 == 0) goto L1a
            java.lang.Object r6 = q(r0)
            return r6
        L1a:
            T1.b$h r0 = r6.f20763c
            T1.b$h r3 = T1.b.h.f20778c
            if (r0 == r3) goto L58
            T1.b$h r4 = new T1.b$h
            r4.<init>()
        L25:
            T1.b$a r5 = T1.b.f20759f
            r5.d(r4, r0)
            boolean r0 = r5.c(r6, r0, r4)
            if (r0 == 0) goto L54
        L30:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L4b
            java.lang.Object r0 = r6.f20761a
            if (r0 == 0) goto L3f
            r3 = r2
            goto L40
        L3f:
            r3 = r1
        L40:
            boolean r5 = r0 instanceof T1.b.f
            r5 = r5 ^ r2
            r3 = r3 & r5
            if (r3 == 0) goto L30
            java.lang.Object r6 = q(r0)
            return r6
        L4b:
            r6.t(r4)
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
        L54:
            T1.b$h r0 = r6.f20763c
            if (r0 != r3) goto L25
        L58:
            java.lang.Object r6 = r6.f20761a
            java.lang.Object r6 = q(r6)
            return r6
        L5f:
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
    }

    @Override // java.util.concurrent.Future
    public final V get(long r21, java.util.concurrent.TimeUnit r23) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
            r20 = this;
            r0 = r20
            r1 = r21
            r3 = r23
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L164
            java.lang.Object r6 = r0.f20761a
            r8 = 1
            if (r6 == 0) goto L17
            r9 = r8
            goto L18
        L17:
            r9 = 0
        L18:
            boolean r10 = r6 instanceof T1.b.f
            r10 = r10 ^ r8
            r9 = r9 & r10
            if (r9 == 0) goto L23
            java.lang.Object r0 = q(r6)
            return r0
        L23:
            r9 = 0
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto L2f
            long r11 = java.lang.System.nanoTime()
            long r11 = r11 + r4
            goto L30
        L2f:
            r11 = r9
        L30:
            r13 = 1000(0x3e8, double:4.94E-321)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 < 0) goto L8d
            T1.b$h r6 = r0.f20763c
            T1.b$h r15 = T1.b.h.f20778c
            if (r6 == r15) goto L86
            T1.b$h r7 = new T1.b$h
            r7.<init>()
            r17 = r8
        L43:
            T1.b$a r8 = T1.b.f20759f
            r8.d(r7, r6)
            boolean r6 = r8.c(r0, r6, r7)
            if (r6 == 0) goto L82
        L4e:
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L79
            java.lang.Object r4 = r0.f20761a
            if (r4 == 0) goto L5e
            r5 = r17
            goto L5f
        L5e:
            r5 = 0
        L5f:
            boolean r6 = r4 instanceof T1.b.f
            r6 = r6 ^ 1
            r5 = r5 & r6
            if (r5 == 0) goto L6b
            java.lang.Object r0 = q(r4)
            return r0
        L6b:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L4e
            r0.t(r7)
            goto L8f
        L79:
            r0.t(r7)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L82:
            T1.b$h r6 = r0.f20763c
            if (r6 != r15) goto L43
        L86:
            java.lang.Object r0 = r0.f20761a
            java.lang.Object r0 = q(r0)
            return r0
        L8d:
            r17 = r8
        L8f:
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto Lba
            java.lang.Object r4 = r0.f20761a
            if (r4 == 0) goto L9a
            r5 = r17
            goto L9b
        L9a:
            r5 = 0
        L9b:
            boolean r6 = r4 instanceof T1.b.f
            r6 = r6 ^ 1
            r5 = r5 & r6
            if (r5 == 0) goto La7
            java.lang.Object r0 = q(r4)
            return r0
        La7:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto Lb4
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto L8f
        Lb4:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        Lba:
            java.lang.String r6 = r0.toString()
            java.lang.String r7 = r3.toString()
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            java.lang.String r11 = "Waited "
            java.lang.String r12 = " "
            java.lang.StringBuilder r1 = H.C1151a.g(r1, r11, r12)
            java.lang.String r2 = r3.toString()
            java.lang.String r2 = r2.toLowerCase(r8)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            long r18 = r4 + r13
            int r2 = (r18 > r9 ? 1 : (r18 == r9 ? 0 : -1))
            if (r2 >= 0) goto L146
            java.lang.String r2 = " (plus "
            java.lang.String r1 = A.c.d(r1, r2)
            long r4 = -r4
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            r18 = r9
            long r9 = r3.convert(r4, r2)
            long r2 = r3.toNanos(r9)
            long r4 = r4 - r2
            int r2 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r2 == 0) goto L105
            int r3 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r3 <= 0) goto L102
            goto L105
        L102:
            r16 = 0
            goto L107
        L105:
            r16 = r17
        L107:
            if (r2 <= 0) goto L12a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r9)
            r2.append(r12)
            r2.append(r7)
            java.lang.String r1 = r2.toString()
            if (r16 == 0) goto L126
            java.lang.String r2 = ","
            java.lang.String r1 = A.c.d(r1, r2)
        L126:
            java.lang.String r1 = A.c.d(r1, r12)
        L12a:
            if (r16 == 0) goto L140
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = " nanoseconds "
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L140:
            java.lang.String r2 = "delay)"
            java.lang.String r1 = A.c.d(r1, r2)
        L146:
            boolean r0 = r0.isDone()
            if (r0 == 0) goto L158
            java.util.concurrent.TimeoutException r0 = new java.util.concurrent.TimeoutException
            java.lang.String r2 = " but future completed as timeout expired"
            java.lang.String r1 = A.c.d(r1, r2)
            r0.<init>(r1)
            throw r0
        L158:
            java.util.concurrent.TimeoutException r0 = new java.util.concurrent.TimeoutException
            java.lang.String r2 = " for "
            java.lang.String r1 = J3.C1334e.a(r1, r2, r6)
            r0.<init>(r1)
            throw r0
        L164:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            java.lang.Object r0 = r0.f20761a
            boolean r0 = r0 instanceof T1.b.C0207b
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r2 = this;
            java.lang.Object r2 = r2.f20761a
            r0 = 1
            if (r2 == 0) goto L7
            r1 = r0
            goto L8
        L7:
            r1 = 0
        L8:
            boolean r2 = r2 instanceof T1.b.f
            r2 = r2 ^ r0
            r2 = r2 & r1
            return r2
    }

    @Override // Zf.q
    public final void o(java.lang.Runnable r5, java.util.concurrent.Executor r6) {
            r4 = this;
            r6.getClass()
            T1.b$d r0 = r4.f20762b
            T1.b$d r1 = T1.b.d.f20769d
            if (r0 == r1) goto L1d
            T1.b$d r2 = new T1.b$d
            r2.<init>(r5, r6)
        Le:
            r2.f20772c = r0
            T1.b$a r3 = T1.b.f20759f
            boolean r0 = r3.a(r4, r0, r2)
            if (r0 == 0) goto L19
            return
        L19:
            T1.b$d r0 = r4.f20762b
            if (r0 != r1) goto Le
        L1d:
            n(r5, r6)
            return
    }

    public java.lang.String s() {
            r3 = this;
            java.lang.Object r0 = r3.f20761a
            boolean r1 = r0 instanceof T1.b.f
            if (r1 == 0) goto L21
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "setFuture=["
            r3.<init>(r1)
            T1.b$f r0 = (T1.b.f) r0
            r0.getClass()
            java.lang.String r0 = "null"
            r3.append(r0)
            java.lang.String r0 = "]"
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
        L21:
            boolean r0 = r3 instanceof java.util.concurrent.ScheduledFuture
            if (r0 == 0) goto L41
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "remaining delay=["
            r0.<init>(r1)
            java.util.concurrent.ScheduledFuture r3 = (java.util.concurrent.ScheduledFuture) r3
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r1 = r3.getDelay(r1)
            r0.append(r1)
            java.lang.String r3 = " ms]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L41:
            r3 = 0
            return r3
    }

    public final void t(T1.b.h r5) {
            r4 = this;
            r0 = 0
            r5.f20779a = r0
        L3:
            T1.b$h r5 = r4.f20763c
            T1.b$h r1 = T1.b.h.f20778c
            if (r5 != r1) goto La
            goto L29
        La:
            r1 = r0
        Lb:
            if (r5 == 0) goto L29
            T1.b$h r2 = r5.f20780b
            java.lang.Thread r3 = r5.f20779a
            if (r3 == 0) goto L15
            r1 = r5
            goto L27
        L15:
            if (r1 == 0) goto L1e
            r1.f20780b = r2
            java.lang.Thread r5 = r1.f20779a
            if (r5 != 0) goto L27
            goto L3
        L1e:
            T1.b$a r3 = T1.b.f20759f
            boolean r5 = r3.c(r4, r5, r2)
            if (r5 != 0) goto L27
            goto L3
        L27:
            r5 = r2
            goto Lb
        L29:
            return
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            java.lang.Object r1 = r5.f20761a
            boolean r1 = r1 instanceof T1.b.C0207b
            java.lang.String r2 = "]"
            if (r1 == 0) goto L1f
            java.lang.String r5 = "CANCELLED"
            r0.append(r5)
            goto L5e
        L1f:
            boolean r1 = r5.isDone()
            if (r1 == 0) goto L29
            r5.a(r0)
            goto L5e
        L29:
            java.lang.String r1 = r5.s()     // Catch: java.lang.RuntimeException -> L2e
            goto L41
        L2e:
            r1 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Exception thrown from implementation: "
            r3.<init>(r4)
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
        L41:
            if (r1 == 0) goto L4f
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L4f
            java.lang.String r5 = "PENDING, info=["
            T1.a.a(r0, r5, r1, r2)
            goto L5e
        L4f:
            boolean r1 = r5.isDone()
            if (r1 == 0) goto L59
            r5.a(r0)
            goto L5e
        L59:
            java.lang.String r5 = "PENDING"
            r0.append(r5)
        L5e:
            r0.append(r2)
            java.lang.String r5 = r0.toString()
            return r5
    }

    public boolean u(V r3) {
            r2 = this;
            if (r3 != 0) goto L4
            java.lang.Object r3 = T1.b.f20760g
        L4:
            T1.b$a r0 = T1.b.f20759f
            r1 = 0
            boolean r3 = r0.b(r2, r1, r3)
            if (r3 == 0) goto L12
            g(r2)
            r2 = 1
            return r2
        L12:
            r2 = 0
            return r2
    }

    public boolean v(java.lang.Throwable r3) {
            r2 = this;
            T1.b$c r0 = new T1.b$c
            r3.getClass()
            r0.<init>(r3)
            T1.b$a r3 = T1.b.f20759f
            r1 = 0
            boolean r3 = r3.b(r2, r1, r0)
            if (r3 == 0) goto L16
            g(r2)
            r2 = 1
            return r2
        L16:
            r2 = 0
            return r2
    }
}
