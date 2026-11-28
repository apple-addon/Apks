package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n<R> implements fd.a.d {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final Kc.n.c f10874Z = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f10875H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Kc.v<?> f10876L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Ic.a f10877M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f10878Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Kc.q f10879T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f10880U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Kc.p<?> f10881V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Kc.j<R> f10882W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public volatile boolean f10883X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f10884Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kc.n.e f10885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.d.a f10886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kc.m f10887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.a.c f10888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Kc.n.c f10889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Kc.m f10890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Nc.a f10891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Nc.a f10892h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Nc.a f10893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f10894k;
    public Kc.o l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10895x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10896y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p015ad.i f10897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Kc.n f10898b;

        public a(Kc.n r1, p015ad.i r2) {
                r0 = this;
                r0.<init>()
                r0.f10898b = r1
                r0.f10897a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                ad.i r0 = r6.f10897a
                fd.d$a r1 = r0.f29022a
                r1.a()
                java.lang.Object r0 = r0.f29023b
                monitor-enter(r0)
                Kc.n r1 = r6.f10898b     // Catch: java.lang.Throwable -> L44
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L44
                Kc.n r2 = r6.f10898b     // Catch: java.lang.Throwable -> L3a
                Kc.n$e r2 = r2.f10885a     // Catch: java.lang.Throwable -> L3a
                ad.i r3 = r6.f10897a     // Catch: java.lang.Throwable -> L3a
                r2.getClass()     // Catch: java.lang.Throwable -> L3a
                Kc.n$d r4 = new Kc.n$d     // Catch: java.lang.Throwable -> L3a
                ed.e$b r5 = p103ed.e.f57229b     // Catch: java.lang.Throwable -> L3a
                r4.<init>(r3, r5)     // Catch: java.lang.Throwable -> L3a
                java.util.ArrayList r2 = r2.f10903a     // Catch: java.lang.Throwable -> L3a
                boolean r2 = r2.contains(r4)     // Catch: java.lang.Throwable -> L3a
                if (r2 == 0) goto L3c
                Kc.n r2 = r6.f10898b     // Catch: java.lang.Throwable -> L3a
                ad.i r3 = r6.f10897a     // Catch: java.lang.Throwable -> L3a
                r2.getClass()     // Catch: java.lang.Throwable -> L3a
                Kc.q r2 = r2.f10879T     // Catch: java.lang.Throwable -> L33
                r4 = 5
                r3.h(r2, r4)     // Catch: java.lang.Throwable -> L33
                goto L3c
            L33:
                r6 = move-exception
                Kc.d r2 = new Kc.d     // Catch: java.lang.Throwable -> L3a
                r2.<init>(r6)     // Catch: java.lang.Throwable -> L3a
                throw r2     // Catch: java.lang.Throwable -> L3a
            L3a:
                r6 = move-exception
                goto L46
            L3c:
                Kc.n r6 = r6.f10898b     // Catch: java.lang.Throwable -> L3a
                r6.c()     // Catch: java.lang.Throwable -> L3a
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L3a
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
                return
            L44:
                r6 = move-exception
                goto L48
            L46:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L3a
                throw r6     // Catch: java.lang.Throwable -> L44
            L48:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p015ad.i f10899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Kc.n f10900b;

        public b(Kc.n r1, p015ad.i r2) {
                r0 = this;
                r0.<init>()
                r0.f10900b = r1
                r0.f10899a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                ad.i r0 = r6.f10899a
                fd.d$a r1 = r0.f29022a
                r1.a()
                java.lang.Object r0 = r0.f29023b
                monitor-enter(r0)
                Kc.n r1 = r6.f10900b     // Catch: java.lang.Throwable -> L55
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L55
                Kc.n r2 = r6.f10900b     // Catch: java.lang.Throwable -> L44
                Kc.n$e r2 = r2.f10885a     // Catch: java.lang.Throwable -> L44
                ad.i r3 = r6.f10899a     // Catch: java.lang.Throwable -> L44
                r2.getClass()     // Catch: java.lang.Throwable -> L44
                Kc.n$d r4 = new Kc.n$d     // Catch: java.lang.Throwable -> L44
                ed.e$b r5 = p103ed.e.f57229b     // Catch: java.lang.Throwable -> L44
                r4.<init>(r3, r5)     // Catch: java.lang.Throwable -> L44
                java.util.ArrayList r2 = r2.f10903a     // Catch: java.lang.Throwable -> L44
                boolean r2 = r2.contains(r4)     // Catch: java.lang.Throwable -> L44
                if (r2 == 0) goto L4d
                Kc.n r2 = r6.f10900b     // Catch: java.lang.Throwable -> L44
                Kc.p<?> r2 = r2.f10881V     // Catch: java.lang.Throwable -> L44
                r2.a()     // Catch: java.lang.Throwable -> L44
                Kc.n r2 = r6.f10900b     // Catch: java.lang.Throwable -> L44
                ad.i r3 = r6.f10899a     // Catch: java.lang.Throwable -> L44
                r2.getClass()     // Catch: java.lang.Throwable -> L44
                Kc.p<?> r4 = r2.f10881V     // Catch: java.lang.Throwable -> L46
                Ic.a r5 = r2.f10877M     // Catch: java.lang.Throwable -> L46
                boolean r2 = r2.f10884Y     // Catch: java.lang.Throwable -> L46
                r3.i(r4, r5, r2)     // Catch: java.lang.Throwable -> L46
                Kc.n r2 = r6.f10900b     // Catch: java.lang.Throwable -> L44
                ad.i r3 = r6.f10899a     // Catch: java.lang.Throwable -> L44
                r2.h(r3)     // Catch: java.lang.Throwable -> L44
                goto L4d
            L44:
                r6 = move-exception
                goto L57
            L46:
                r6 = move-exception
                Kc.d r2 = new Kc.d     // Catch: java.lang.Throwable -> L44
                r2.<init>(r6)     // Catch: java.lang.Throwable -> L44
                throw r2     // Catch: java.lang.Throwable -> L44
            L4d:
                Kc.n r6 = r6.f10900b     // Catch: java.lang.Throwable -> L44
                r6.c()     // Catch: java.lang.Throwable -> L44
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
                return
            L55:
                r6 = move-exception
                goto L59
            L57:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
                throw r6     // Catch: java.lang.Throwable -> L55
            L59:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p015ad.i f10901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.Executor f10902b;

        public d(p015ad.i r1, java.util.concurrent.Executor r2) {
                r0 = this;
                r0.<init>()
                r0.f10901a = r1
                r0.f10902b = r2
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Kc.n.d
                if (r0 == 0) goto Lf
                Kc.n$d r2 = (Kc.n.d) r2
                ad.i r1 = r1.f10901a
                ad.i r2 = r2.f10901a
                boolean r1 = r1.equals(r2)
                return r1
            Lf:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                ad.i r0 = r0.f10901a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements java.lang.Iterable<Kc.n.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f10903a;

        public e(java.util.ArrayList r1) {
                r0 = this;
                r0.<init>()
                r0.f10903a = r1
                return
        }

        @Override // java.lang.Iterable
        public final java.util.Iterator<Kc.n.d> iterator() {
                r0 = this;
                java.util.ArrayList r0 = r0.f10903a
                java.util.Iterator r0 = r0.iterator()
                return r0
        }
    }

    static {
            Kc.n$c r0 = new Kc.n$c
            r0.<init>()
            Kc.n.f10874Z = r0
            return
    }

    public n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public n(Nc.a r4, Nc.a r5, Nc.a r6, Nc.a r7, Kc.m r8, Kc.m r9, fd.a.c r10) {
            r3 = this;
            Kc.n$c r6 = Kc.n.f10874Z
            r3.<init>()
            Kc.n$e r0 = new Kc.n$e
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 2
            r1.<init>(r2)
            r0.<init>(r1)
            r3.f10885a = r0
            fd.d$a r0 = new fd.d$a
            r0.<init>()
            r3.f10886b = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            r3.f10894k = r0
            r3.f10891g = r4
            r3.f10892h = r5
            r3.f10893j = r7
            r3.f10890f = r8
            r3.f10887c = r9
            r3.f10888d = r10
            r3.f10889e = r6
            return
    }

    public final synchronized void a(p015ad.i r3, java.util.concurrent.Executor r4) {
            r2 = this;
            monitor-enter(r2)
            fd.d$a r0 = r2.f10886b     // Catch: java.lang.Throwable -> L26
            r0.a()     // Catch: java.lang.Throwable -> L26
            Kc.n$e r0 = r2.f10885a     // Catch: java.lang.Throwable -> L26
            r0.getClass()     // Catch: java.lang.Throwable -> L26
            Kc.n$d r1 = new Kc.n$d     // Catch: java.lang.Throwable -> L26
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L26
            java.util.ArrayList r0 = r0.f10903a     // Catch: java.lang.Throwable -> L26
            r0.add(r1)     // Catch: java.lang.Throwable -> L26
            boolean r0 = r2.f10878Q     // Catch: java.lang.Throwable -> L26
            r1 = 1
            if (r0 == 0) goto L28
            r2.d(r1)     // Catch: java.lang.Throwable -> L26
            Kc.n$b r0 = new Kc.n$b     // Catch: java.lang.Throwable -> L26
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L26
            r4.execute(r0)     // Catch: java.lang.Throwable -> L26
            goto L40
        L26:
            r3 = move-exception
            goto L42
        L28:
            boolean r0 = r2.f10880U     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L38
            r2.d(r1)     // Catch: java.lang.Throwable -> L26
            Kc.n$a r0 = new Kc.n$a     // Catch: java.lang.Throwable -> L26
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L26
            r4.execute(r0)     // Catch: java.lang.Throwable -> L26
            goto L40
        L38:
            boolean r3 = r2.f10883X     // Catch: java.lang.Throwable -> L26
            r3 = r3 ^ r1
            java.lang.String r4 = "Cannot add callbacks to a cancelled EngineJob"
            P0.o.f(r4, r3)     // Catch: java.lang.Throwable -> L26
        L40:
            monitor-exit(r2)
            return
        L42:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            throw r3
    }

    public final void b() {
            r4 = this;
            boolean r0 = r4.f()
            if (r0 == 0) goto L7
            return
        L7:
            r0 = 1
            r4.f10883X = r0
            Kc.j<R> r1 = r4.f10882W
            r1.f10822f0 = r0
            Kc.h r0 = r1.f10818d0
            if (r0 == 0) goto L15
            r0.cancel()
        L15:
            Kc.m r0 = r4.f10890f
            Kc.o r1 = r4.l
            monitor-enter(r0)
            Kc.s r2 = r0.f10850a     // Catch: java.lang.Throwable -> L3a
            r2.getClass()     // Catch: java.lang.Throwable -> L3a
            boolean r3 = r4.f10875H     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L28
            java.lang.Object r2 = r2.f10929b     // Catch: java.lang.Throwable -> L3a
        L25:
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L3a
            goto L2b
        L28:
            java.lang.Object r2 = r2.f10928a     // Catch: java.lang.Throwable -> L3a
            goto L25
        L2b:
            java.lang.Object r3 = r2.get(r1)     // Catch: java.lang.Throwable -> L3a
            boolean r4 = r4.equals(r3)     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L38
            r2.remove(r1)     // Catch: java.lang.Throwable -> L3a
        L38:
            monitor-exit(r0)
            return
        L3a:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3a
            throw r4
    }

    public final void c() {
            r3 = this;
            monitor-enter(r3)
            fd.d$a r0 = r3.f10886b     // Catch: java.lang.Throwable -> L27
            r0.a()     // Catch: java.lang.Throwable -> L27
            boolean r0 = r3.f()     // Catch: java.lang.Throwable -> L27
            java.lang.String r1 = "Not yet complete!"
            P0.o.f(r1, r0)     // Catch: java.lang.Throwable -> L27
            java.util.concurrent.atomic.AtomicInteger r0 = r3.f10894k     // Catch: java.lang.Throwable -> L27
            int r0 = r0.decrementAndGet()     // Catch: java.lang.Throwable -> L27
            if (r0 < 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            java.lang.String r2 = "Can't decrement below 0"
            P0.o.f(r2, r1)     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L29
            Kc.p<?> r0 = r3.f10881V     // Catch: java.lang.Throwable -> L27
            r3.g()     // Catch: java.lang.Throwable -> L27
            goto L2a
        L27:
            r0 = move-exception
            goto L31
        L29:
            r0 = 0
        L2a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L30
            r0.d()
        L30:
            return
        L31:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r0
    }

    public final synchronized void d(int r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "Not yet complete!"
            P0.o.f(r1, r0)     // Catch: java.lang.Throwable -> L1a
            java.util.concurrent.atomic.AtomicInteger r0 = r2.f10894k     // Catch: java.lang.Throwable -> L1a
            int r3 = r0.getAndAdd(r3)     // Catch: java.lang.Throwable -> L1a
            if (r3 != 0) goto L1c
            Kc.p<?> r3 = r2.f10881V     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L1c
            r3.a()     // Catch: java.lang.Throwable -> L1a
            goto L1c
        L1a:
            r3 = move-exception
            goto L1e
        L1c:
            monitor-exit(r2)
            return
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r3
    }

    @Override // fd.a.d
    public final fd.d.a e() {
            r0 = this;
            fd.d$a r0 = r0.f10886b
            return r0
    }

    public final boolean f() {
            r1 = this;
            boolean r0 = r1.f10880U
            if (r0 != 0) goto Lf
            boolean r0 = r1.f10878Q
            if (r0 != 0) goto Lf
            boolean r1 = r1.f10883X
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final synchronized void g() {
            r4 = this;
            monitor-enter(r4)
            Kc.o r0 = r4.l     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L40
            Kc.n$e r0 = r4.f10885a     // Catch: java.lang.Throwable -> L3b
            java.util.ArrayList r0 = r0.f10903a     // Catch: java.lang.Throwable -> L3b
            r0.clear()     // Catch: java.lang.Throwable -> L3b
            r0 = 0
            r4.l = r0     // Catch: java.lang.Throwable -> L3b
            r4.f10881V = r0     // Catch: java.lang.Throwable -> L3b
            r4.f10876L = r0     // Catch: java.lang.Throwable -> L3b
            r1 = 0
            r4.f10880U = r1     // Catch: java.lang.Throwable -> L3b
            r4.f10883X = r1     // Catch: java.lang.Throwable -> L3b
            r4.f10878Q = r1     // Catch: java.lang.Throwable -> L3b
            r4.f10884Y = r1     // Catch: java.lang.Throwable -> L3b
            Kc.j<R> r1 = r4.f10882W     // Catch: java.lang.Throwable -> L3b
            Kc.j$d r2 = r1.f10823g     // Catch: java.lang.Throwable -> L3b
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L3b
            r3 = 1
            r2.f10838a = r3     // Catch: java.lang.Throwable -> L3d
            boolean r3 = r2.a()     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L2e
            r1.t()     // Catch: java.lang.Throwable -> L3b
        L2e:
            r4.f10882W = r0     // Catch: java.lang.Throwable -> L3b
            r4.f10879T = r0     // Catch: java.lang.Throwable -> L3b
            r4.f10877M = r0     // Catch: java.lang.Throwable -> L3b
            fd.a$c r0 = r4.f10888d     // Catch: java.lang.Throwable -> L3b
            r0.b(r4)     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r4)
            return
        L3b:
            r0 = move-exception
            goto L46
        L3d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3d
            throw r0     // Catch: java.lang.Throwable -> L3b
        L40:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L3b
            r0.<init>()     // Catch: java.lang.Throwable -> L3b
            throw r0     // Catch: java.lang.Throwable -> L3b
        L46:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3b
            throw r0
    }

    public final synchronized void h(p015ad.i r4) {
            r3 = this;
            monitor-enter(r3)
            fd.d$a r0 = r3.f10886b     // Catch: java.lang.Throwable -> L2a
            r0.a()     // Catch: java.lang.Throwable -> L2a
            Kc.n$e r0 = r3.f10885a     // Catch: java.lang.Throwable -> L2a
            Kc.n$d r1 = new Kc.n$d     // Catch: java.lang.Throwable -> L2a
            ed.e$b r2 = p103ed.e.f57229b     // Catch: java.lang.Throwable -> L2a
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L2a
            java.util.ArrayList r4 = r0.f10903a     // Catch: java.lang.Throwable -> L2a
            r4.remove(r1)     // Catch: java.lang.Throwable -> L2a
            Kc.n$e r4 = r3.f10885a     // Catch: java.lang.Throwable -> L2a
            java.util.ArrayList r4 = r4.f10903a     // Catch: java.lang.Throwable -> L2a
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L37
            r3.b()     // Catch: java.lang.Throwable -> L2a
            boolean r4 = r3.f10878Q     // Catch: java.lang.Throwable -> L2a
            if (r4 != 0) goto L2c
            boolean r4 = r3.f10880U     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L37
            goto L2c
        L2a:
            r4 = move-exception
            goto L39
        L2c:
            java.util.concurrent.atomic.AtomicInteger r4 = r3.f10894k     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.get()     // Catch: java.lang.Throwable -> L2a
            if (r4 != 0) goto L37
            r3.g()     // Catch: java.lang.Throwable -> L2a
        L37:
            monitor-exit(r3)
            return
        L39:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2a
            throw r4
    }
}
