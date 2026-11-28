package C3;

/* JADX INFO: renamed from: C3.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1004w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.InterfaceC0992j f1818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Thread f1819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.InterfaceC1001t f1820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.C1004w.b<T> f1821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArraySet<C3.C1004w.c<T>> f1822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayDeque<java.lang.Runnable> f1823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayDeque<java.lang.Runnable> f1824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Object f1825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1827j;

    /* JADX INFO: renamed from: C3.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void invoke(T r1);
    }

    /* JADX INFO: renamed from: C3.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        void a(T r1, p509z3.C7054q r2);
    }

    /* JADX INFO: renamed from: C3.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f1828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p509z3.C7054q.a f1829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1831d;

        public c(T r1) {
                r0 = this;
                r0.<init>()
                r0.f1828a = r1
                z3.q$a r1 = new z3.q$a
                r1.<init>()
                r0.f1829b = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                r2 = 1
                return r2
            L4:
                if (r3 == 0) goto L1a
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<C3.w$c> r1 = C3.C1004w.c.class
                if (r1 == r0) goto Lf
                goto L1a
            Lf:
                C3.w$c r3 = (C3.C1004w.c) r3
                T r3 = r3.f1828a
                T r2 = r2.f1828a
                boolean r2 = r2.equals(r3)
                return r2
            L1a:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r0 = this;
                T r0 = r0.f1828a
                int r0 = r0.hashCode()
                return r0
        }
    }

    public C1004w(android.os.Looper r8, C3.Q r9, C3.C1004w.b r10) {
            r7 = this;
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>()
            java.lang.Thread r3 = r8.getThread()
            r6 = 1
            r0 = r7
            r2 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public C1004w(java.lang.Thread r8) {
            r7 = this;
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>()
            r5 = 0
            r6 = 1
            r2 = 0
            r4 = 0
            r0 = r7
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public C1004w(java.util.concurrent.CopyOnWriteArraySet<C3.C1004w.c<T>> r1, android.os.Looper r2, java.lang.Thread r3, C3.InterfaceC0992j r4, C3.C1004w.b<T> r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f1818a = r4
            r0.f1819b = r3
            r0.f1822e = r1
            r0.f1821d = r5
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f1825h = r1
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>()
            r0.f1823f = r1
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>()
            r0.f1824g = r1
            if (r2 == 0) goto L32
            if (r4 == 0) goto L32
            if (r5 == 0) goto L32
            C3.u r1 = new C3.u
            r1.<init>(r0)
            C3.S r1 = r4.createHandler(r2, r1)
            r0.f1820c = r1
            goto L35
        L32:
            r1 = 0
            r0.f1820c = r1
        L35:
            r0.f1827j = r6
            return
    }

    public final void a(T r3) {
            r2 = this;
            r3.getClass()
            java.lang.Object r0 = r2.f1825h
            monitor-enter(r0)
            boolean r1 = r2.f1826i     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r2 = move-exception
            goto L1a
        Le:
            java.util.concurrent.CopyOnWriteArraySet<C3.w$c<T>> r2 = r2.f1822e     // Catch: java.lang.Throwable -> Lc
            C3.w$c r1 = new C3.w$c     // Catch: java.lang.Throwable -> Lc
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Lc
            r2.add(r1)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r2
    }

    public final void b() {
            r4 = this;
            boolean r0 = r4.f1827j
            r1 = 1
            if (r0 != 0) goto L6
            goto L14
        L6:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Thread r2 = r4.f1819b
            if (r0 != r2) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = 0
        L11:
            F3.m.y(r0)
        L14:
            java.util.ArrayDeque<java.lang.Runnable> r0 = r4.f1824g
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L1d
            goto L55
        L1d:
            C3.w$b<T> r2 = r4.f1821d
            if (r2 == 0) goto L33
            C3.t r2 = r4.f1820c
            r2.getClass()
            boolean r3 = r2.c(r1)
            if (r3 != 0) goto L33
            C3.S$a r1 = r2.obtainMessage(r1)
            r2.d(r1)
        L33:
            java.util.ArrayDeque<java.lang.Runnable> r4 = r4.f1823f
            boolean r1 = r4.isEmpty()
            r4.addAll(r0)
            r0.clear()
            if (r1 != 0) goto L42
            goto L55
        L42:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L55
            java.lang.Object r0 = r4.peekFirst()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            r4.removeFirst()
            goto L42
        L55:
            return
    }

    public final void c(int r3, C3.C1004w.a<T> r4) {
            r2 = this;
            boolean r0 = r2.f1827j
            if (r0 != 0) goto L5
            goto L13
        L5:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Thread r1 = r2.f1819b
            if (r0 != r1) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            F3.m.y(r0)
        L13:
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            java.util.concurrent.CopyOnWriteArraySet<C3.w$c<T>> r1 = r2.f1822e
            r0.<init>(r1)
            java.util.ArrayDeque<java.lang.Runnable> r2 = r2.f1824g
            C3.v r1 = new C3.v
            r1.<init>(r0, r3, r4)
            r2.add(r1)
            return
    }

    public final void d() {
            r6 = this;
            boolean r0 = r6.f1827j
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L7
            goto L15
        L7:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Thread r3 = r6.f1819b
            if (r0 != r3) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            F3.m.y(r0)
        L15:
            java.lang.Object r0 = r6.f1825h
            monitor-enter(r0)
            r6.f1826i = r2     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4b
            java.util.concurrent.CopyOnWriteArraySet<C3.w$c<T>> r0 = r6.f1822e
            java.util.Iterator r0 = r0.iterator()
        L21:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L45
            java.lang.Object r3 = r0.next()
            C3.w$c r3 = (C3.C1004w.c) r3
            C3.w$b<T> r4 = r6.f1821d
            r3.f1831d = r2
            if (r4 == 0) goto L21
            boolean r5 = r3.f1830c
            if (r5 == 0) goto L21
            r3.f1830c = r1
            z3.q$a r5 = r3.f1829b
            z3.q r5 = r5.d()
            T r3 = r3.f1828a
            r4.a(r3, r5)
            goto L21
        L45:
            java.util.concurrent.CopyOnWriteArraySet<C3.w$c<T>> r6 = r6.f1822e
            r6.clear()
            return
        L4b:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4b
            throw r6
    }

    public final void e(z3.F.c r9) {
            r8 = this;
            boolean r0 = r8.f1827j
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L7
            goto L15
        L7:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Thread r3 = r8.f1819b
            if (r0 != r3) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            F3.m.y(r0)
        L15:
            java.util.concurrent.CopyOnWriteArraySet<C3.w$c<T>> r0 = r8.f1822e
            java.util.Iterator r3 = r0.iterator()
        L1b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r3.next()
            C3.w$c r4 = (C3.C1004w.c) r4
            T r5 = r4.f1828a
            boolean r5 = r5.equals(r9)
            if (r5 == 0) goto L1b
            r4.f1831d = r2
            C3.w$b<T> r5 = r8.f1821d
            if (r5 == 0) goto L46
            boolean r6 = r4.f1830c
            if (r6 == 0) goto L46
            r4.f1830c = r1
            z3.q$a r6 = r4.f1829b
            z3.q r6 = r6.d()
            T r7 = r4.f1828a
            r5.a(r7, r6)
        L46:
            r0.remove(r4)
            goto L1b
        L4a:
            return
    }

    public final void f(int r1, C3.C1004w.a<T> r2) {
            r0 = this;
            r0.c(r1, r2)
            r0.b()
            return
    }
}
