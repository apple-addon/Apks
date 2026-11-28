package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<V> extends p018ag.a implements Zf.q<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f28387d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.logging.Logger f28388e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Zf.b.a f28389f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.Object f28390g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.lang.Object f28391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Zf.b.d f28392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Zf.b.k f28393c;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public abstract boolean a(Zf.b<?> r1, Zf.b.d r2, Zf.b.d r3);

        public abstract boolean b(Zf.b<?> r1, java.lang.Object r2, java.lang.Object r3);

        public abstract boolean c(Zf.b<?> r1, Zf.b.k r2, Zf.b.k r3);

        public abstract Zf.b.d d(Zf.b<?> r1, Zf.b.d r2);

        public abstract Zf.b.k e(Zf.b r1);

        public abstract void f(Zf.b.k r1, Zf.b.k r2);

        public abstract void g(Zf.b.k r1, java.lang.Thread r2);
    }

    /* JADX INFO: renamed from: Zf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0323b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Zf.b.C0323b f28394c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Zf.b.C0323b f28395d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f28396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.RuntimeException f28397b;

        static {
                boolean r0 = Zf.b.f28387d
                r1 = 0
                if (r0 == 0) goto La
                Zf.b.C0323b.f28395d = r1
                Zf.b.C0323b.f28394c = r1
                return
            La:
                Zf.b$b r0 = new Zf.b$b
                r2 = 0
                r0.<init>(r2, r1)
                Zf.b.C0323b.f28395d = r0
                Zf.b$b r0 = new Zf.b$b
                r2 = 1
                r0.<init>(r2, r1)
                Zf.b.C0323b.f28394c = r0
                return
        }

        public C0323b(boolean r1, java.lang.RuntimeException r2) {
                r0 = this;
                r0.<init>()
                r0.f28396a = r1
                r0.f28397b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Zf.b.c f28398b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f28399a;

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
                Zf.b$c r0 = new Zf.b$c
                Zf.b$c$a r1 = new Zf.b$c$a
                java.lang.String r2 = "Failure occurred while trying to finish a future."
                r1.<init>(r2)
                r0.<init>(r1)
                Zf.b.c.f28398b = r0
                return
        }

        public c(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f28399a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Zf.b.d f28400d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Runnable f28401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.Executor f28402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Zf.b.d f28403c;

        static {
                Zf.b$d r0 = new Zf.b$d
                r0.<init>()
                Zf.b.d.f28400d = r0
                return
        }

        public d() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f28401a = r0
                r1.f28402b = r0
                return
        }

        public d(java.lang.Runnable r1, java.util.concurrent.Executor r2) {
                r0 = this;
                r0.<init>()
                r0.f28401a = r1
                r0.f28402b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends Zf.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b.k, java.lang.Thread> f28404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b.k, Zf.b.k> f28405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, Zf.b.k> f28406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, Zf.b.d> f28407d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, java.lang.Object> f28408e;

        public e(java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b.k, java.lang.Thread> r1, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b.k, Zf.b.k> r2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, Zf.b.k> r3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, Zf.b.d> r4, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, java.lang.Object> r5) {
                r0 = this;
                r0.<init>()
                r0.f28404a = r1
                r0.f28405b = r2
                r0.f28406c = r3
                r0.f28407d = r4
                r0.f28408e = r5
                return
        }

        @Override // Zf.b.a
        public final boolean a(Zf.b<?> r3, Zf.b.d r4, Zf.b.d r5) {
                r2 = this;
            L0:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, Zf.b$d> r0 = r2.f28407d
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

        @Override // Zf.b.a
        public final boolean b(Zf.b<?> r3, java.lang.Object r4, java.lang.Object r5) {
                r2 = this;
            L0:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, java.lang.Object> r0 = r2.f28408e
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

        @Override // Zf.b.a
        public final boolean c(Zf.b<?> r3, Zf.b.k r4, Zf.b.k r5) {
                r2 = this;
            L0:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, Zf.b$k> r0 = r2.f28406c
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

        @Override // Zf.b.a
        public final Zf.b.d d(Zf.b<?> r1, Zf.b.d r2) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, Zf.b$d> r0 = r0.f28407d
                java.lang.Object r0 = r0.getAndSet(r1, r2)
                Zf.b$d r0 = (Zf.b.d) r0
                return r0
        }

        @Override // Zf.b.a
        public final Zf.b.k e(Zf.b r2) {
                r1 = this;
                Zf.b$k r0 = Zf.b.k.f28417c
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b, Zf.b$k> r1 = r1.f28406c
                java.lang.Object r1 = r1.getAndSet(r2, r0)
                Zf.b$k r1 = (Zf.b.k) r1
                return r1
        }

        @Override // Zf.b.a
        public final void f(Zf.b.k r1, Zf.b.k r2) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b$k, Zf.b$k> r0 = r0.f28405b
                r0.lazySet(r1, r2)
                return
        }

        @Override // Zf.b.a
        public final void g(Zf.b.k r1, java.lang.Thread r2) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater<Zf.b$k, java.lang.Thread> r0 = r0.f28404a
                r0.lazySet(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<V> implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Zf.b<V> f28409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Zf.q<? extends V> f28410b;

        public f(Zf.b<V> r1, Zf.q<? extends V> r2) {
                r0 = this;
                r0.<init>()
                r0.f28409a = r1
                r0.f28410b = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                Zf.b<V> r0 = r3.f28409a
                java.lang.Object r0 = r0.f28391a
                if (r0 == r3) goto L7
                goto L1c
            L7:
                Zf.q<? extends V> r0 = r3.f28410b
                java.lang.Object r0 = Zf.b.h(r0)
                Zf.b$a r1 = Zf.b.f28389f
                Zf.b<V> r2 = r3.f28409a
                boolean r0 = r1.b(r2, r3, r0)
                if (r0 == 0) goto L1c
                Zf.b<V> r3 = r3.f28409a
                Zf.b.e(r3)
            L1c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends Zf.b.a {
        @Override // Zf.b.a
        public final boolean a(Zf.b<?> r1, Zf.b.d r2, Zf.b.d r3) {
                r0 = this;
                monitor-enter(r1)
                Zf.b$d r0 = r1.f28392b     // Catch: java.lang.Throwable -> La
                if (r0 != r2) goto Lc
                r1.f28392b = r3     // Catch: java.lang.Throwable -> La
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

        @Override // Zf.b.a
        public final boolean b(Zf.b<?> r1, java.lang.Object r2, java.lang.Object r3) {
                r0 = this;
                monitor-enter(r1)
                java.lang.Object r0 = r1.f28391a     // Catch: java.lang.Throwable -> La
                if (r0 != r2) goto Lc
                r1.f28391a = r3     // Catch: java.lang.Throwable -> La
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

        @Override // Zf.b.a
        public final boolean c(Zf.b<?> r1, Zf.b.k r2, Zf.b.k r3) {
                r0 = this;
                monitor-enter(r1)
                Zf.b$k r0 = r1.f28393c     // Catch: java.lang.Throwable -> La
                if (r0 != r2) goto Lc
                r1.f28393c = r3     // Catch: java.lang.Throwable -> La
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

        @Override // Zf.b.a
        public final Zf.b.d d(Zf.b<?> r1, Zf.b.d r2) {
                r0 = this;
                monitor-enter(r1)
                Zf.b$d r0 = r1.f28392b     // Catch: java.lang.Throwable -> L9
                if (r0 == r2) goto L7
                r1.f28392b = r2     // Catch: java.lang.Throwable -> L9
            L7:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
                return r0
            L9:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
                throw r0
        }

        @Override // Zf.b.a
        public final Zf.b.k e(Zf.b r2) {
                r1 = this;
                Zf.b$k r1 = Zf.b.k.f28417c
                monitor-enter(r2)
                Zf.b$k r0 = r2.f28393c     // Catch: java.lang.Throwable -> Lb
                if (r0 == r1) goto L9
                r2.f28393c = r1     // Catch: java.lang.Throwable -> Lb
            L9:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
                return r0
            Lb:
                r1 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
                throw r1
        }

        @Override // Zf.b.a
        public final void f(Zf.b.k r1, Zf.b.k r2) {
                r0 = this;
                r1.f28419b = r2
                return
        }

        @Override // Zf.b.a
        public final void g(Zf.b.k r1, java.lang.Thread r2) {
                r0 = this;
                r1.f28418a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface h<V> extends Zf.q<V> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class i<V> extends Zf.b<V> implements Zf.b.h<V> {
        @Override // Zf.b, java.util.concurrent.Future
        public final boolean isCancelled() {
                r0 = this;
                java.lang.Object r0 = r0.f28391a
                boolean r0 = r0 instanceof Zf.b.C0323b
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends Zf.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final sun.misc.Unsafe f28411a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final long f28412b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f28413c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f28414d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f28415e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final long f28416f = 0;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.security.PrivilegedExceptionAction<sun.misc.Unsafe> {
            public static sun.misc.Unsafe a() throws java.lang.Exception {
                    java.lang.Class<sun.misc.Unsafe> r0 = sun.misc.Unsafe.class
                    java.lang.reflect.Field[] r1 = r0.getDeclaredFields()
                    int r2 = r1.length
                    r3 = 0
                L8:
                    if (r3 >= r2) goto L25
                    r4 = r1[r3]
                    r5 = 1
                    r4.setAccessible(r5)
                    r5 = 0
                    java.lang.Object r4 = r4.get(r5)
                    boolean r5 = r0.isInstance(r4)
                    if (r5 == 0) goto L22
                    java.lang.Object r0 = r0.cast(r4)
                    sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0
                    return r0
                L22:
                    int r3 = r3 + 1
                    goto L8
                L25:
                    java.lang.NoSuchFieldError r0 = new java.lang.NoSuchFieldError
                    java.lang.String r1 = "the Unsafe"
                    r0.<init>(r1)
                    throw r0
            }

            @Override // java.security.PrivilegedExceptionAction
            public final /* bridge */ /* synthetic */ sun.misc.Unsafe run() throws java.lang.Exception {
                    r0 = this;
                    sun.misc.Unsafe r0 = a()
                    return r0
            }
        }

        static {
                java.lang.String r0 = "a"
                java.lang.String r1 = "b"
                java.lang.Class<Zf.b$k> r2 = Zf.b.k.class
                sun.misc.Unsafe r3 = sun.misc.Unsafe.getUnsafe()     // Catch: java.lang.SecurityException -> Lb
                goto L16
            Lb:
                Zf.b$j$a r3 = new Zf.b$j$a     // Catch: java.security.PrivilegedActionException -> L5f
                r3.<init>()     // Catch: java.security.PrivilegedActionException -> L5f
                java.lang.Object r3 = java.security.AccessController.doPrivileged(r3)     // Catch: java.security.PrivilegedActionException -> L5f
                sun.misc.Unsafe r3 = (sun.misc.Unsafe) r3     // Catch: java.security.PrivilegedActionException -> L5f
            L16:
                java.lang.Class<Zf.b> r4 = Zf.b.class
                java.lang.String r5 = "c"
                java.lang.reflect.Field r5 = r4.getDeclaredField(r5)     // Catch: java.lang.Exception -> L4f
                long r5 = r3.objectFieldOffset(r5)     // Catch: java.lang.Exception -> L4f
                Zf.b.j.f28413c = r5     // Catch: java.lang.Exception -> L4f
                java.lang.reflect.Field r5 = r4.getDeclaredField(r1)     // Catch: java.lang.Exception -> L4f
                long r5 = r3.objectFieldOffset(r5)     // Catch: java.lang.Exception -> L4f
                Zf.b.j.f28412b = r5     // Catch: java.lang.Exception -> L4f
                java.lang.reflect.Field r4 = r4.getDeclaredField(r0)     // Catch: java.lang.Exception -> L4f
                long r4 = r3.objectFieldOffset(r4)     // Catch: java.lang.Exception -> L4f
                Zf.b.j.f28414d = r4     // Catch: java.lang.Exception -> L4f
                java.lang.reflect.Field r0 = r2.getDeclaredField(r0)     // Catch: java.lang.Exception -> L4f
                long r4 = r3.objectFieldOffset(r0)     // Catch: java.lang.Exception -> L4f
                Zf.b.j.f28415e = r4     // Catch: java.lang.Exception -> L4f
                java.lang.reflect.Field r0 = r2.getDeclaredField(r1)     // Catch: java.lang.Exception -> L4f
                long r0 = r3.objectFieldOffset(r0)     // Catch: java.lang.Exception -> L4f
                Zf.b.j.f28416f = r0     // Catch: java.lang.Exception -> L4f
                Zf.b.j.f28411a = r3     // Catch: java.lang.Exception -> L4f
                return
            L4f:
                r0 = move-exception
                java.lang.Object r1 = Tf.t.f21515a
                boolean r1 = r0 instanceof java.lang.RuntimeException
                if (r1 != 0) goto L5c
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0)
                throw r1
            L5c:
                java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0
                throw r0
            L5f:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.String r2 = "Could not initialize intrinsics"
                java.lang.Throwable r0 = r0.getCause()
                r1.<init>(r2, r0)
                throw r1
        }

        @Override // Zf.b.a
        public final boolean a(Zf.b<?> r7, Zf.b.d r8, Zf.b.d r9) {
                r6 = this;
                sun.misc.Unsafe r0 = Zf.b.j.f28411a
                long r2 = Zf.b.j.f28412b
                r1 = r7
                r4 = r8
                r5 = r9
                boolean r6 = Zf.d.a(r0, r1, r2, r4, r5)
                return r6
        }

        @Override // Zf.b.a
        public final boolean b(Zf.b<?> r7, java.lang.Object r8, java.lang.Object r9) {
                r6 = this;
                sun.misc.Unsafe r0 = Zf.b.j.f28411a
                long r2 = Zf.b.j.f28414d
                r1 = r7
                r4 = r8
                r5 = r9
                boolean r6 = Zf.e.a(r0, r1, r2, r4, r5)
                return r6
        }

        @Override // Zf.b.a
        public final boolean c(Zf.b<?> r7, Zf.b.k r8, Zf.b.k r9) {
                r6 = this;
                sun.misc.Unsafe r0 = Zf.b.j.f28411a
                long r2 = Zf.b.j.f28413c
                r1 = r7
                r4 = r8
                r5 = r9
                boolean r6 = Zf.c.a(r0, r1, r2, r4, r5)
                return r6
        }

        @Override // Zf.b.a
        public final Zf.b.d d(Zf.b<?> r3, Zf.b.d r4) {
                r2 = this;
            L0:
                Zf.b$d r0 = r3.f28392b
                if (r4 != r0) goto L5
                goto Lb
            L5:
                boolean r1 = r2.a(r3, r0, r4)
                if (r1 == 0) goto L0
            Lb:
                return r0
        }

        @Override // Zf.b.a
        public final Zf.b.k e(Zf.b r4) {
                r3 = this;
                Zf.b$k r0 = Zf.b.k.f28417c
            L2:
                Zf.b$k r1 = r4.f28393c
                if (r0 != r1) goto L7
                goto Ld
            L7:
                boolean r2 = r3.c(r4, r1, r0)
                if (r2 == 0) goto L2
            Ld:
                return r1
        }

        @Override // Zf.b.a
        public final void f(Zf.b.k r3, Zf.b.k r4) {
                r2 = this;
                sun.misc.Unsafe r2 = Zf.b.j.f28411a
                long r0 = Zf.b.j.f28416f
                r2.putObject(r3, r0, r4)
                return
        }

        @Override // Zf.b.a
        public final void g(Zf.b.k r3, java.lang.Thread r4) {
                r2 = this;
                sun.misc.Unsafe r2 = Zf.b.j.f28411a
                long r0 = Zf.b.j.f28415e
                r2.putObject(r3, r0, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Zf.b.k f28417c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile java.lang.Thread f28418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Zf.b.k f28419b;

        static {
                Zf.b$k r0 = new Zf.b$k
                r0.<init>()
                Zf.b.k.f28417c = r0
                return
        }

        public k() {
                r2 = this;
                r2.<init>()
                Zf.b$a r0 = Zf.b.f28389f
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r0.g(r2, r1)
                return
        }
    }

    static {
            java.lang.String r1 = "b"
            java.lang.String r2 = "a"
            java.lang.Class<Zf.b$k> r3 = Zf.b.k.class
            java.lang.String r0 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r4 = "false"
            java.lang.String r0 = java.lang.System.getProperty(r0, r4)     // Catch: java.lang.SecurityException -> L13
            boolean r0 = java.lang.Boolean.parseBoolean(r0)     // Catch: java.lang.SecurityException -> L13
            goto L14
        L13:
            r0 = 0
        L14:
            Zf.b.f28387d = r0
            java.lang.Class<Zf.b> r4 = Zf.b.class
            java.lang.String r0 = r4.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            Zf.b.f28388e = r0
            r5 = 0
            Zf.b$j r0 = new Zf.b$j     // Catch: java.lang.Throwable -> L2c
            r0.<init>()     // Catch: java.lang.Throwable -> L2c
            r6 = r5
            goto L58
        L2a:
            r6 = r0
            goto L2e
        L2c:
            r0 = move-exception
            goto L2a
        L2e:
            Zf.b$e r7 = new Zf.b$e     // Catch: java.lang.Throwable -> L51
            java.lang.Class<java.lang.Thread> r0 = java.lang.Thread.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r0, r2)     // Catch: java.lang.Throwable -> L51
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r3, r1)     // Catch: java.lang.Throwable -> L51
            java.lang.String r0 = "c"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r4, r3, r0)     // Catch: java.lang.Throwable -> L51
            java.lang.Class<Zf.b$d> r0 = Zf.b.d.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r11 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r4, r0, r1)     // Catch: java.lang.Throwable -> L51
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r4, r0, r2)     // Catch: java.lang.Throwable -> L51
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L51
            r0 = r7
            goto L58
        L51:
            r0 = move-exception
            r5 = r0
            Zf.b$g r0 = new Zf.b$g
            r0.<init>()
        L58:
            Zf.b.f28389f = r0
            if (r5 == 0) goto L6a
            java.util.logging.Logger r0 = Zf.b.f28388e
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.String r2 = "UnsafeAtomicHelper is broken!"
            r0.log(r1, r2, r6)
            java.lang.String r2 = "SafeAtomicHelper is broken!"
            r0.log(r1, r2, r5)
        L6a:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Zf.b.f28390g = r0
            return
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void e(Zf.b<?> r6) {
            r0 = 0
            r1 = r0
        L2:
            r6.getClass()
            Zf.b$a r2 = Zf.b.f28389f
            Zf.b$k r2 = r2.e(r6)
        Lb:
            if (r2 == 0) goto L19
            java.lang.Thread r3 = r2.f28418a
            if (r3 == 0) goto L16
            r2.f28418a = r0
            java.util.concurrent.locks.LockSupport.unpark(r3)
        L16:
            Zf.b$k r2 = r2.f28419b
            goto Lb
        L19:
            r6.c()
            Zf.b$a r2 = Zf.b.f28389f
            Zf.b$d r3 = Zf.b.d.f28400d
            Zf.b$d r6 = r2.d(r6, r3)
            r5 = r1
            r1 = r6
            r6 = r5
        L27:
            if (r1 == 0) goto L30
            Zf.b$d r2 = r1.f28403c
            r1.f28403c = r6
            r6 = r1
            r1 = r2
            goto L27
        L30:
            if (r6 == 0) goto L5e
            Zf.b$d r1 = r6.f28403c
            java.lang.Runnable r2 = r6.f28401a
            java.util.Objects.requireNonNull(r2)
            boolean r3 = r2 instanceof Zf.b.f
            if (r3 == 0) goto L54
            Zf.b$f r2 = (Zf.b.f) r2
            Zf.b<V> r6 = r2.f28409a
            java.lang.Object r3 = r6.f28391a
            if (r3 != r2) goto L5c
            Zf.q<? extends V> r3 = r2.f28410b
            java.lang.Object r3 = h(r3)
            Zf.b$a r4 = Zf.b.f28389f
            boolean r2 = r4.b(r6, r2, r3)
            if (r2 == 0) goto L5c
            goto L2
        L54:
            java.util.concurrent.Executor r6 = r6.f28402b
            java.util.Objects.requireNonNull(r6)
            f(r2, r6)
        L5c:
            r6 = r1
            goto L30
        L5e:
            return
    }

    public static void f(java.lang.Runnable r4, java.util.concurrent.Executor r5) {
            r5.execute(r4)     // Catch: java.lang.RuntimeException -> L4
            return
        L4:
            r0 = move-exception
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            int r2 = r4.length()
            int r2 = r2 + 57
            int r3 = r5.length()
            int r3 = r3 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r3)
            java.lang.String r3 = "RuntimeException while executing runnable "
            r2.append(r3)
            r2.append(r4)
            java.lang.String r4 = " with executor "
            r2.append(r4)
            r2.append(r5)
            java.lang.String r4 = r2.toString()
            java.util.logging.Logger r5 = Zf.b.f28388e
            r5.log(r1, r4, r0)
            return
    }

    public static java.lang.Object g(java.lang.Object r2) throws java.util.concurrent.ExecutionException {
            boolean r0 = r2 instanceof Zf.b.C0323b
            if (r0 != 0) goto L18
            boolean r0 = r2 instanceof Zf.b.c
            if (r0 != 0) goto Le
            java.lang.Object r0 = Zf.b.f28390g
            if (r2 != r0) goto Ld
            r2 = 0
        Ld:
            return r2
        Le:
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            Zf.b$c r2 = (Zf.b.c) r2
            java.lang.Throwable r2 = r2.f28399a
            r0.<init>(r2)
            throw r0
        L18:
            Zf.b$b r2 = (Zf.b.C0323b) r2
            java.lang.RuntimeException r2 = r2.f28397b
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Task was cancelled."
            r0.<init>(r1)
            r0.initCause(r2)
            throw r0
    }

    public static java.lang.Object h(Zf.q<?> r8) {
            java.lang.String r0 = "get() did not throw CancellationException, despite reporting isCancelled() == true: "
            boolean r1 = r8 instanceof Zf.b.h
            r2 = 0
            if (r1 == 0) goto L28
            Zf.b r8 = (Zf.b) r8
            java.lang.Object r8 = r8.f28391a
            boolean r0 = r8 instanceof Zf.b.C0323b
            if (r0 == 0) goto L24
            r0 = r8
            Zf.b$b r0 = (Zf.b.C0323b) r0
            boolean r1 = r0.f28396a
            if (r1 == 0) goto L24
            java.lang.RuntimeException r8 = r0.f28397b
            if (r8 == 0) goto L22
            Zf.b$b r8 = new Zf.b$b
            java.lang.RuntimeException r0 = r0.f28397b
            r8.<init>(r2, r0)
            goto L24
        L22:
            Zf.b$b r8 = Zf.b.C0323b.f28395d
        L24:
            java.util.Objects.requireNonNull(r8)
            return r8
        L28:
            boolean r1 = r8 instanceof p018ag.a
            if (r1 == 0) goto L3b
            r1 = r8
            ag.a r1 = (p018ag.a) r1
            java.lang.Throwable r1 = r1.a()
            if (r1 == 0) goto L3b
            Zf.b$c r8 = new Zf.b$c
            r8.<init>(r1)
            return r8
        L3b:
            boolean r1 = r8.isCancelled()
            boolean r3 = Zf.b.f28387d
            r3 = r3 ^ 1
            r3 = r3 & r1
            if (r3 == 0) goto L4c
            Zf.b$b r8 = Zf.b.C0323b.f28395d
            java.util.Objects.requireNonNull(r8)
            return r8
        L4c:
            java.lang.Object r3 = i(r8)     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            if (r1 == 0) goto L7a
            Zf.b$b r3 = new Zf.b$b     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            java.lang.String r5 = java.lang.String.valueOf(r8)     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            int r6 = r5.length()     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            int r6 = r6 + 84
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            r7.<init>(r6)     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            r7.append(r0)     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            r7.append(r5)     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            java.lang.String r5 = r7.toString()     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            r4.<init>(r5)     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            r3.<init>(r2, r4)     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            return r3
        L76:
            r0 = move-exception
            goto L88
        L78:
            r3 = move-exception
            goto Lb6
        L7a:
            if (r3 != 0) goto L81
            java.lang.Object r8 = Zf.b.f28390g     // Catch: java.util.concurrent.CancellationException -> L76 java.util.concurrent.ExecutionException -> L78 java.lang.Throwable -> L7f
            return r8
        L7f:
            r8 = move-exception
            goto L82
        L81:
            return r3
        L82:
            Zf.b$c r0 = new Zf.b$c
            r0.<init>(r8)
            return r0
        L88:
            if (r1 != 0) goto Lb0
            Zf.b$c r1 = new Zf.b$c
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r3 = r8.length()
            int r3 = r3 + 77
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            java.lang.String r3 = "get() threw CancellationException, despite reporting isCancelled() == false: "
            r4.append(r3)
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            r2.<init>(r8, r0)
            r1.<init>(r2)
            return r1
        Lb0:
            Zf.b$b r8 = new Zf.b$b
            r8.<init>(r2, r0)
            return r8
        Lb6:
            if (r1 == 0) goto Ldc
            Zf.b$b r1 = new Zf.b$b
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r5 = r8.length()
            int r5 = r5 + 84
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            r6.append(r0)
            r6.append(r8)
            java.lang.String r8 = r6.toString()
            r4.<init>(r8, r3)
            r1.<init>(r2, r4)
            return r1
        Ldc:
            Zf.b$c r8 = new Zf.b$c
            java.lang.Throwable r0 = r3.getCause()
            r8.<init>(r0)
            return r8
    }

    public static java.lang.Object i(Zf.q r1) throws java.util.concurrent.ExecutionException {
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

    @Override // p018ag.a
    public final java.lang.Throwable a() {
            r1 = this;
            boolean r0 = r1 instanceof Zf.b.h
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.f28391a
            boolean r0 = r1 instanceof Zf.b.c
            if (r0 == 0) goto Lf
            Zf.b$c r1 = (Zf.b.c) r1
            java.lang.Throwable r1 = r1.f28399a
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final void b(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.String r0 = "]"
            java.lang.Object r1 = i(r3)     // Catch: java.lang.RuntimeException -> L12 java.util.concurrent.ExecutionException -> L14 java.util.concurrent.CancellationException -> L28
            java.lang.String r2 = "SUCCESS, result=["
            r4.append(r2)     // Catch: java.lang.RuntimeException -> L12 java.util.concurrent.ExecutionException -> L14 java.util.concurrent.CancellationException -> L28
            r3.d(r4, r1)     // Catch: java.lang.RuntimeException -> L12 java.util.concurrent.ExecutionException -> L14 java.util.concurrent.CancellationException -> L28
            r4.append(r0)     // Catch: java.lang.RuntimeException -> L12 java.util.concurrent.ExecutionException -> L14 java.util.concurrent.CancellationException -> L28
            return
        L12:
            r3 = move-exception
            goto L16
        L14:
            r3 = move-exception
            goto L2e
        L16:
            java.lang.String r0 = "UNKNOWN, cause=["
            r4.append(r0)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = " thrown from get()]"
            r4.append(r3)
            goto L3d
        L28:
            java.lang.String r3 = "CANCELLED"
            r4.append(r3)
            goto L3d
        L2e:
            java.lang.String r1 = "FAILURE, cause=["
            r4.append(r1)
            java.lang.Throwable r3 = r3.getCause()
            r4.append(r3)
            r4.append(r0)
        L3d:
            return
    }

    public void c() {
            r0 = this;
            return
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r7) {
            r6 = this;
            java.lang.Object r0 = r6.f28391a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r2
        L9:
            boolean r4 = r0 instanceof Zf.b.f
            r3 = r3 | r4
            if (r3 == 0) goto L5c
            boolean r3 = Zf.b.f28387d
            if (r3 == 0) goto L1f
            Zf.b$b r3 = new Zf.b$b
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r7, r4)
            goto L29
        L1f:
            if (r7 == 0) goto L24
            Zf.b$b r3 = Zf.b.C0323b.f28394c
            goto L26
        L24:
            Zf.b$b r3 = Zf.b.C0323b.f28395d
        L26:
            java.util.Objects.requireNonNull(r3)
        L29:
            r4 = r2
        L2a:
            Zf.b$a r5 = Zf.b.f28389f
            boolean r5 = r5.b(r6, r0, r3)
            if (r5 == 0) goto L55
            e(r6)
            boolean r6 = r0 instanceof Zf.b.f
            if (r6 == 0) goto L54
            Zf.b$f r0 = (Zf.b.f) r0
            Zf.q<? extends V> r6 = r0.f28410b
            boolean r0 = r6 instanceof Zf.b.h
            if (r0 == 0) goto L51
            Zf.b r6 = (Zf.b) r6
            java.lang.Object r0 = r6.f28391a
            if (r0 != 0) goto L49
            r4 = r1
            goto L4a
        L49:
            r4 = r2
        L4a:
            boolean r5 = r0 instanceof Zf.b.f
            r4 = r4 | r5
            if (r4 == 0) goto L54
            r4 = r1
            goto L2a
        L51:
            r6.cancel(r7)
        L54:
            return r1
        L55:
            java.lang.Object r0 = r6.f28391a
            boolean r5 = r0 instanceof Zf.b.f
            if (r5 != 0) goto L2a
            return r4
        L5c:
            return r2
    }

    public final void d(java.lang.StringBuilder r1, java.lang.Object r2) {
            r0 = this;
            if (r2 != 0) goto L8
            java.lang.String r0 = "null"
            r1.append(r0)
            return
        L8:
            if (r2 != r0) goto L10
            java.lang.String r0 = "this future"
            r1.append(r0)
            return
        L10:
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            java.lang.String r0 = "@"
            r1.append(r0)
            int r0 = java.lang.System.identityHashCode(r2)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r1.append(r0)
            return
    }

    @Override // java.util.concurrent.Future
    public V get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L62
            java.lang.Object r0 = r6.f28391a
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            r3 = r2
            goto Lf
        Le:
            r3 = r1
        Lf:
            boolean r4 = r0 instanceof Zf.b.f
            r4 = r4 ^ r2
            r3 = r3 & r4
            if (r3 == 0) goto L1a
            java.lang.Object r6 = g(r0)
            return r6
        L1a:
            Zf.b$k r0 = r6.f28393c
            Zf.b$k r3 = Zf.b.k.f28417c
            if (r0 == r3) goto L58
            Zf.b$k r4 = new Zf.b$k
            r4.<init>()
        L25:
            Zf.b$a r5 = Zf.b.f28389f
            r5.f(r4, r0)
            boolean r0 = r5.c(r6, r0, r4)
            if (r0 == 0) goto L54
        L30:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L4b
            java.lang.Object r0 = r6.f28391a
            if (r0 == 0) goto L3f
            r3 = r2
            goto L40
        L3f:
            r3 = r1
        L40:
            boolean r5 = r0 instanceof Zf.b.f
            r5 = r5 ^ r2
            r3 = r3 & r5
            if (r3 == 0) goto L30
            java.lang.Object r6 = g(r0)
            return r6
        L4b:
            r6.k(r4)
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
        L54:
            Zf.b$k r0 = r6.f28393c
            if (r0 != r3) goto L25
        L58:
            java.lang.Object r6 = r6.f28391a
            java.util.Objects.requireNonNull(r6)
            java.lang.Object r6 = g(r6)
            return r6
        L62:
            java.lang.InterruptedException r6 = new java.lang.InterruptedException
            r6.<init>()
            throw r6
    }

    @Override // java.util.concurrent.Future
    public V get(long r21, java.util.concurrent.TimeUnit r23) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
            r20 = this;
            r0 = r20
            r1 = r21
            r3 = r23
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L1cb
            java.lang.Object r6 = r0.f28391a
            r8 = 1
            if (r6 == 0) goto L17
            r9 = r8
            goto L18
        L17:
            r9 = 0
        L18:
            boolean r10 = r6 instanceof Zf.b.f
            r10 = r10 ^ r8
            r9 = r9 & r10
            if (r9 == 0) goto L23
            java.lang.Object r0 = g(r6)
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
            if (r6 < 0) goto La1
            Zf.b$k r6 = r0.f28393c
            Zf.b$k r15 = Zf.b.k.f28417c
            if (r6 == r15) goto L97
            Zf.b$k r7 = new Zf.b$k
            r7.<init>()
            r17 = r8
        L43:
            Zf.b$a r8 = Zf.b.f28389f
            r8.f(r7, r6)
            boolean r6 = r8.c(r0, r6, r7)
            if (r6 == 0) goto L8d
            r18 = r9
        L50:
            r9 = 2147483647999999999(0x1dcd64ffffffffff, double:3.98785104510193E-165)
            long r4 = java.lang.Math.min(r4, r9)
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L84
            java.lang.Object r4 = r0.f28391a
            if (r4 == 0) goto L69
            r5 = r17
            goto L6a
        L69:
            r5 = 0
        L6a:
            boolean r6 = r4 instanceof Zf.b.f
            r6 = r6 ^ 1
            r5 = r5 & r6
            if (r5 == 0) goto L76
            java.lang.Object r0 = g(r4)
            return r0
        L76:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L50
            r0.k(r7)
            goto La5
        L84:
            r0.k(r7)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L8d:
            r18 = r9
            Zf.b$k r6 = r0.f28393c
            if (r6 != r15) goto L94
            goto L97
        L94:
            r9 = r18
            goto L43
        L97:
            java.lang.Object r0 = r0.f28391a
            java.util.Objects.requireNonNull(r0)
            java.lang.Object r0 = g(r0)
            return r0
        La1:
            r17 = r8
            r18 = r9
        La5:
            int r6 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r6 <= 0) goto Ld0
            java.lang.Object r4 = r0.f28391a
            if (r4 == 0) goto Lb0
            r5 = r17
            goto Lb1
        Lb0:
            r5 = 0
        Lb1:
            boolean r6 = r4 instanceof Zf.b.f
            r6 = r6 ^ 1
            r5 = r5 & r6
            if (r5 == 0) goto Lbd
            java.lang.Object r0 = g(r4)
            return r0
        Lbd:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto Lca
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto La5
        Lca:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        Ld0:
            java.lang.String r6 = r0.toString()
            java.lang.String r7 = r3.toString()
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            java.lang.String r9 = r3.toString()
            java.lang.String r8 = r9.toLowerCase(r8)
            r9 = 28
            int r9 = A.c.c(r9, r8)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            java.lang.String r9 = "Waited "
            r10.append(r9)
            r10.append(r1)
            java.lang.String r1 = " "
            r10.append(r1)
            r10.append(r8)
            java.lang.String r2 = r10.toString()
            long r8 = r4 + r13
            int r8 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r8 >= 0) goto L192
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r8 = " (plus "
            java.lang.String r2 = r2.concat(r8)
            long r4 = -r4
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r8 = r3.convert(r4, r8)
            long r10 = r3.toNanos(r8)
            long r4 = r4 - r10
            int r3 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r3 == 0) goto L12d
            int r10 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r10 <= 0) goto L12a
            goto L12d
        L12a:
            r16 = 0
            goto L12f
        L12d:
            r16 = r17
        L12f:
            if (r3 <= 0) goto L168
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r3 = r2.length()
            int r3 = r3 + 21
            int r3 = A.c.c(r3, r7)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r3)
            r10.append(r2)
            r10.append(r8)
            r10.append(r1)
            r10.append(r7)
            java.lang.String r2 = r10.toString()
            if (r16 == 0) goto L160
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = ","
            java.lang.String r2 = r2.concat(r3)
        L160:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r2.concat(r1)
        L168:
            if (r16 == 0) goto L188
            java.lang.String r1 = java.lang.String.valueOf(r2)
            int r2 = r1.length()
            int r2 = r2 + 33
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r1)
            r3.append(r4)
            java.lang.String r1 = " nanoseconds "
            r3.append(r1)
            java.lang.String r2 = r3.toString()
        L188:
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r2 = "delay)"
            java.lang.String r2 = r1.concat(r2)
        L192:
            boolean r0 = r0.isDone()
            if (r0 == 0) goto L1a8
            java.util.concurrent.TimeoutException r0 = new java.util.concurrent.TimeoutException
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r2 = " but future completed as timeout expired"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            throw r0
        L1a8:
            java.util.concurrent.TimeoutException r0 = new java.util.concurrent.TimeoutException
            r1 = 5
            int r1 = A.c.c(r1, r2)
            int r1 = A.c.c(r1, r6)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            r3.append(r2)
            java.lang.String r1 = " for "
            r3.append(r1)
            r3.append(r6)
            java.lang.String r1 = r3.toString()
            r0.<init>(r1)
            throw r0
        L1cb:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
            r0 = this;
            java.lang.Object r0 = r0.f28391a
            boolean r0 = r0 instanceof Zf.b.C0323b
            return r0
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
            r2 = this;
            java.lang.Object r2 = r2.f28391a
            r0 = 1
            if (r2 == 0) goto L7
            r1 = r0
            goto L8
        L7:
            r1 = 0
        L8:
            boolean r2 = r2 instanceof Zf.b.f
            r2 = r2 ^ r0
            r2 = r2 & r1
            return r2
    }

    public java.lang.String j() {
            r3 = this;
            boolean r0 = r3 instanceof java.util.concurrent.ScheduledFuture
            if (r0 == 0) goto L25
            java.util.concurrent.ScheduledFuture r3 = (java.util.concurrent.ScheduledFuture) r3
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r0 = r3.getDelay(r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r2 = 41
            r3.<init>(r2)
            java.lang.String r2 = "remaining delay=["
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = " ms]"
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
        L25:
            r3 = 0
            return r3
    }

    public final void k(Zf.b.k r5) {
            r4 = this;
            r0 = 0
            r5.f28418a = r0
        L3:
            Zf.b$k r5 = r4.f28393c
            Zf.b$k r1 = Zf.b.k.f28417c
            if (r5 != r1) goto La
            goto L29
        La:
            r1 = r0
        Lb:
            if (r5 == 0) goto L29
            Zf.b$k r2 = r5.f28419b
            java.lang.Thread r3 = r5.f28418a
            if (r3 == 0) goto L15
            r1 = r5
            goto L27
        L15:
            if (r1 == 0) goto L1e
            r1.f28419b = r2
            java.lang.Thread r5 = r1.f28418a
            if (r5 != 0) goto L27
            goto L3
        L1e:
            Zf.b$a r3 = Zf.b.f28389f
            boolean r5 = r3.c(r4, r5, r2)
            if (r5 != 0) goto L27
            goto L3
        L27:
            r5 = r2
            goto Lb
        L29:
            return
    }

    public boolean l(V r3) {
            r2 = this;
            if (r3 != 0) goto L4
            java.lang.Object r3 = Zf.b.f28390g
        L4:
            Zf.b$a r0 = Zf.b.f28389f
            r1 = 0
            boolean r3 = r0.b(r2, r1, r3)
            if (r3 == 0) goto L12
            e(r2)
            r2 = 1
            return r2
        L12:
            r2 = 0
            return r2
    }

    public boolean m(java.lang.Throwable r3) {
            r2 = this;
            Zf.b$c r0 = new Zf.b$c
            r3.getClass()
            r0.<init>(r3)
            Zf.b$a r3 = Zf.b.f28389f
            r1 = 0
            boolean r3 = r3.b(r2, r1, r0)
            if (r3 == 0) goto L16
            e(r2)
            r2 = 1
            return r2
        L16:
            r2 = 0
            return r2
    }

    public boolean n(Zf.q<? extends V> r6) {
            r5 = this;
            r6.getClass()
            java.lang.Object r0 = r5.f28391a
            r1 = 0
            if (r0 != 0) goto L44
            boolean r0 = r6.isDone()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L20
            java.lang.Object r6 = h(r6)
            Zf.b$a r0 = Zf.b.f28389f
            boolean r6 = r0.b(r5, r3, r6)
            if (r6 == 0) goto L4f
            e(r5)
            return r2
        L20:
            Zf.b$f r0 = new Zf.b$f
            r0.<init>(r5, r6)
            Zf.b$a r4 = Zf.b.f28389f
            boolean r3 = r4.b(r5, r3, r0)
            if (r3 == 0) goto L42
            Zf.h r1 = Zf.h.INSTANCE     // Catch: java.lang.Throwable -> L33
            r6.o(r0, r1)     // Catch: java.lang.Throwable -> L33
            return r2
        L33:
            r6 = move-exception
            Zf.b$c r1 = new Zf.b$c     // Catch: java.lang.Throwable -> L3a
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            goto L3c
        L3a:
            Zf.b$c r1 = Zf.b.c.f28398b
        L3c:
            Zf.b$a r6 = Zf.b.f28389f
            r6.b(r5, r0, r1)
            return r2
        L42:
            java.lang.Object r0 = r5.f28391a
        L44:
            boolean r5 = r0 instanceof Zf.b.C0323b
            if (r5 == 0) goto L4f
            Zf.b$b r0 = (Zf.b.C0323b) r0
            boolean r5 = r0.f28396a
            r6.cancel(r5)
        L4f:
            return r1
    }

    @Override // Zf.q
    public void o(java.lang.Runnable r4, java.util.concurrent.Executor r5) {
            r3 = this;
            java.lang.String r0 = "Executor was null."
            F3.m.u(r5, r0)
            boolean r0 = r3.isDone()
            if (r0 != 0) goto L27
            Zf.b$d r0 = r3.f28392b
            Zf.b$d r1 = Zf.b.d.f28400d
            if (r0 == r1) goto L27
            Zf.b$d r1 = new Zf.b$d
            r1.<init>(r4, r5)
        L16:
            r1.f28403c = r0
            Zf.b$a r2 = Zf.b.f28389f
            boolean r0 = r2.a(r3, r0, r1)
            if (r0 == 0) goto L21
            return
        L21:
            Zf.b$d r0 = r3.f28392b
            Zf.b$d r2 = Zf.b.d.f28400d
            if (r0 != r2) goto L16
        L27:
            f(r4, r5)
            return
    }

    public final java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r7.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r7.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r7.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r7)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r7.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r7 = "CANCELLED"
            r0.append(r7)
            goto Ld6
        L50:
            boolean r1 = r7.isDone()
            if (r1 == 0) goto L5b
            r7.b(r0)
            goto Ld6
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r7.f28391a
            boolean r4 = r3 instanceof Zf.b.f
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L91
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            Zf.b$f r3 = (Zf.b.f) r3
            Zf.q<? extends V> r3 = r3.f28410b
            if (r3 != r7) goto L7f
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L8d
        L7d:
            r3 = move-exception
            goto L83
        L7f:
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L8d
        L83:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L8d:
            r0.append(r2)
            goto Lc6
        L91:
            java.lang.String r3 = r7.j()     // Catch: java.lang.Throwable -> La1
            int r4 = Tf.i.f21494a     // Catch: java.lang.Throwable -> La1
            if (r3 == 0) goto L9f
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> La1
            if (r4 == 0) goto Lbf
        L9f:
            r3 = 0
            goto Lbf
        La1:
            r3 = move-exception
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r4 = r3.length()
            int r4 = r4 + 38
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r4)
            r6.append(r5)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
        Lbf:
            if (r3 == 0) goto Lc6
            java.lang.String r4 = ", info=["
            T1.a.a(r0, r4, r3, r2)
        Lc6:
            boolean r3 = r7.isDone()
            if (r3 == 0) goto Ld6
            int r3 = r0.length()
            r0.delete(r1, r3)
            r7.b(r0)
        Ld6:
            r0.append(r2)
            java.lang.String r7 = r0.toString()
            return r7
    }
}
