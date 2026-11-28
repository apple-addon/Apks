package J4;

/* JADX INFO: renamed from: J4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1419k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f8651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C1093a<T, J4.C1452q2.e> f8652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.C1093a<J4.C1452q2.e, J4.C1419k.b<T>> f8653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.ref.WeakReference<J4.G2> f8654d;

    /* JADX INFO: renamed from: J4.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        Zf.q<java.lang.Void> run();
    }

    /* JADX INFO: renamed from: J4.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f8655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J4.q4 f8656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayDeque f8657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public J4.s4 f8658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public z3.F.a f8659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public z3.F.a f8660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f8661g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public z3.F.a f8662h;

        public b(T r1, J4.q4 r2, J4.s4 r3, z3.F.a r4) {
                r0 = this;
                r0.<init>()
                r0.f8655a = r1
                r0.f8656b = r2
                r0.f8658d = r3
                r0.f8659e = r4
                java.util.ArrayDeque r1 = new java.util.ArrayDeque
                r1.<init>()
                r0.f8657c = r1
                z3.F$a r1 = z3.F.a.f86457b
                r0.f8662h = r1
                return
        }
    }

    public C1419k(J4.G2 r2) {
            r1 = this;
            r1.<init>()
            F.a r0 = new F.a
            r0.<init>()
            r1.f8652b = r0
            F.a r0 = new F.a
            r0.<init>()
            r1.f8653c = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f8651a = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f8654d = r0
            return
    }

    public final void a(T r4, J4.C1452q2.e r5, J4.s4 r6, z3.F.a r7) {
            r3 = this;
            java.lang.Object r0 = r3.f8651a
            monitor-enter(r0)
            J4.q2$e r1 = r3.g(r4)     // Catch: java.lang.Throwable -> L1e
            if (r1 != 0) goto L20
            F.a<T, J4.q2$e> r1 = r3.f8652b     // Catch: java.lang.Throwable -> L1e
            r1.put(r4, r5)     // Catch: java.lang.Throwable -> L1e
            F.a<J4.q2$e, J4.k$b<T>> r3 = r3.f8653c     // Catch: java.lang.Throwable -> L1e
            J4.k$b r1 = new J4.k$b     // Catch: java.lang.Throwable -> L1e
            J4.q4 r2 = new J4.q4     // Catch: java.lang.Throwable -> L1e
            r2.<init>()     // Catch: java.lang.Throwable -> L1e
            r1.<init>(r4, r2, r6, r7)     // Catch: java.lang.Throwable -> L1e
            r3.put(r5, r1)     // Catch: java.lang.Throwable -> L1e
            goto L2f
        L1e:
            r3 = move-exception
            goto L31
        L20:
            F.a<J4.q2$e, J4.k$b<T>> r3 = r3.f8653c     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L1e
            J4.k$b r3 = (J4.C1419k.b) r3     // Catch: java.lang.Throwable -> L1e
            r3.getClass()     // Catch: java.lang.Throwable -> L1e
            r3.f8658d = r6     // Catch: java.lang.Throwable -> L1e
            r3.f8659e = r7     // Catch: java.lang.Throwable -> L1e
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            return
        L31:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            throw r3
    }

    public final void b(J4.C1452q2.e r3, int r4, J4.C1419k.a r5) {
            r2 = this;
            java.lang.Object r0 = r2.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r2 = r2.f8653c     // Catch: java.lang.Throwable -> L30
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L30
            J4.k$b r2 = (J4.C1419k.b) r2     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L32
            z3.F$a r3 = r2.f8662h     // Catch: java.lang.Throwable -> L30
            r3.getClass()     // Catch: java.lang.Throwable -> L30
            z3.q$a r1 = new z3.q$a     // Catch: java.lang.Throwable -> L30
            r1.<init>()     // Catch: java.lang.Throwable -> L30
            z3.q r3 = r3.f86459a     // Catch: java.lang.Throwable -> L30
            r1.b(r3)     // Catch: java.lang.Throwable -> L30
            r1.a(r4)     // Catch: java.lang.Throwable -> L30
            z3.F$a r3 = new z3.F$a     // Catch: java.lang.Throwable -> L30
            z3.q r4 = r1.d()     // Catch: java.lang.Throwable -> L30
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L30
            r2.f8662h = r3     // Catch: java.lang.Throwable -> L30
            java.util.ArrayDeque r2 = r2.f8657c     // Catch: java.lang.Throwable -> L30
            r2.add(r5)     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r2 = move-exception
            goto L34
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            return
        L34:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r2
    }

    public final void c(J4.C1419k.b<T> r11) {
            r10 = this;
            java.lang.ref.WeakReference<J4.G2> r0 = r10.f8654d
            java.lang.Object r0 = r0.get()
            J4.G2 r0 = (J4.G2) r0
            if (r0 != 0) goto Lb
            goto L4b
        Lb:
            java.util.concurrent.atomic.AtomicBoolean r6 = new java.util.concurrent.atomic.AtomicBoolean
            r7 = 1
            r6.<init>(r7)
        L11:
            boolean r1 = r6.get()
            if (r1 == 0) goto L4b
            r8 = 0
            r6.set(r8)
            java.util.ArrayDeque r1 = r11.f8657c
            java.lang.Object r1 = r1.poll()
            r3 = r1
            J4.k$a r3 = (J4.C1419k.a) r3
            if (r3 != 0) goto L29
            r11.f8661g = r8
            return
        L29:
            java.util.concurrent.atomic.AtomicBoolean r4 = new java.util.concurrent.atomic.AtomicBoolean
            r4.<init>(r7)
            T r1 = r11.f8655a
            J4.q2$e r9 = r10.g(r1)
            J4.i r1 = new J4.i
            r2 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            J4.A2 r10 = new J4.A2
            r10.<init>(r0, r9, r1)
            android.os.Handler r11 = r0.l
            C3.d0.S(r11, r10)
            r4.set(r8)
            r10 = r2
            r11 = r5
            goto L11
        L4b:
            return
    }

    public final void d(J4.C1452q2.e r6) {
            r5 = this;
            java.lang.Object r0 = r5.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r5.f8653c     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> Lf
            J4.k$b r1 = (J4.C1419k.b) r1     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r5 = move-exception
            goto L2f
        L11:
            z3.F$a r2 = r1.f8662h     // Catch: java.lang.Throwable -> Lf
            z3.F$a r3 = z3.F.a.f86457b     // Catch: java.lang.Throwable -> Lf
            r1.f8662h = r3     // Catch: java.lang.Throwable -> Lf
            java.util.ArrayDeque r3 = r1.f8657c     // Catch: java.lang.Throwable -> Lf
            J4.h r4 = new J4.h     // Catch: java.lang.Throwable -> Lf
            r4.<init>(r5, r6, r2)     // Catch: java.lang.Throwable -> Lf
            r3.add(r4)     // Catch: java.lang.Throwable -> Lf
            boolean r6 = r1.f8661g     // Catch: java.lang.Throwable -> Lf
            if (r6 == 0) goto L27
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        L27:
            r6 = 1
            r1.f8661g = r6     // Catch: java.lang.Throwable -> Lf
            r5.c(r1)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r5
    }

    public final z3.F.a e(J4.C1452q2.e r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r1.f8653c     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L11
            J4.k$b r1 = (J4.C1419k.b) r1     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            z3.F$a r1 = r1.f8659e     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r1
        L11:
            r1 = move-exception
            goto L16
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            r1 = 0
            return r1
        L16:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1
    }

    public final Uf.E<J4.C1452q2.e> f() {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<T, J4.q2$e> r1 = r1.f8652b     // Catch: java.lang.Throwable -> Lf
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> Lf
            Uf.E r1 = Uf.E.y(r1)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        Lf:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    public final J4.C1452q2.e g(T r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<T, J4.q2$e> r1 = r1.f8652b     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> Ld
            J4.q2$e r1 = (J4.C1452q2.e) r1     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return r1
        Ld:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r1
    }

    public final p509z3.D h(J4.C1452q2.e r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r1.f8653c     // Catch: java.lang.Throwable -> L10
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L10
            J4.k$b r1 = (J4.C1419k.b) r1     // Catch: java.lang.Throwable -> L10
            r2 = 0
            if (r1 == 0) goto L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r2
        L10:
            r1 = move-exception
            goto L14
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r2
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }

    public final J4.m4 i(J4.C1452q2.e r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r1.f8653c     // Catch: java.lang.Throwable -> L10
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L10
            J4.k$b r1 = (J4.C1419k.b) r1     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L12
            r1 = 0
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r1
        L10:
            r1 = move-exception
            goto L15
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            r1 = 0
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }

    public final J4.q4 j(J4.C1452q2.e r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r1.f8653c     // Catch: java.lang.Throwable -> L13
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L13
            J4.k$b r1 = (J4.C1419k.b) r1     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto L11
            J4.q4 r1 = r1.f8656b
            return r1
        L11:
            r1 = 0
            return r1
        L13:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
    }

    public final boolean k(J4.C1452q2.e r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r1.f8653c     // Catch: java.lang.Throwable -> L10
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r1
        L10:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }

    public final boolean l(J4.C1452q2.e r3, int r4) {
            r2 = this;
            java.lang.Object r0 = r2.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r2.f8653c     // Catch: java.lang.Throwable -> L30
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> L30
            J4.k$b r3 = (J4.C1419k.b) r3     // Catch: java.lang.Throwable -> L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            java.lang.ref.WeakReference<J4.G2> r2 = r2.f8654d
            java.lang.Object r2 = r2.get()
            J4.G2 r2 = (J4.G2) r2
            if (r3 == 0) goto L2e
            z3.F$a r3 = r3.f8659e
            boolean r3 = r3.a(r4)
            if (r3 == 0) goto L2e
            if (r2 == 0) goto L2e
            J4.n4 r2 = r2.f8095t
            z3.F$a r2 = r2.L()
            boolean r2 = r2.a(r4)
            if (r2 == 0) goto L2e
            r2 = 1
            return r2
        L2e:
            r2 = 0
            return r2
        L30:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r2
    }

    public final boolean m(J4.C1452q2.e r4, int r5) {
            r3 = this;
            java.lang.Object r0 = r3.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r3 = r3.f8653c     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L3c
            J4.k$b r3 = (J4.C1419k.b) r3     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            if (r3 == 0) goto L3a
            J4.s4 r3 = r3.f8658d
            r3.getClass()
            r4 = 0
            r0 = 1
            if (r5 == 0) goto L19
            r1 = r0
            goto L1a
        L19:
            r1 = r4
        L1a:
            java.lang.String r2 = "Use contains(Command) for custom command"
            F3.m.m(r2, r1)
            Uf.L<J4.r4> r3 = r3.f9002a
            java.util.Iterator r3 = r3.iterator()
        L25:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r3.next()
            J4.r4 r1 = (J4.r4) r1
            int r1 = r1.f8989a
            if (r1 != r5) goto L25
            r4 = r0
        L36:
            if (r4 == 0) goto L3a
            r3 = 1
            return r3
        L3a:
            r3 = 0
            return r3
        L3c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r3
    }

    public final boolean n(J4.C1452q2.e r2, J4.r4 r3) {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r1.f8653c     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L2a
            J4.k$b r1 = (J4.C1419k.b) r1     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L28
            J4.s4 r1 = r1.f8658d
            r1.getClass()
            r3.getClass()
            Uf.L<J4.r4> r1 = r1.f9002a
            boolean r1 = r1.contains(r3)
            if (r1 != 0) goto L26
            java.lang.String r1 = r3.f8990b
            boolean r1 = J4.C1394f.n(r1)
            if (r1 == 0) goto L28
        L26:
            r1 = 1
            return r1
        L28:
            r1 = 0
            return r1
        L2a:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r1
    }

    public final void o(J4.C1452q2.e r5) {
            r4 = this;
            java.lang.Object r0 = r4.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r4.f8653c     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r1 = r1.remove(r5)     // Catch: java.lang.Throwable -> Lf
            J4.k$b r1 = (J4.C1419k.b) r1     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r4 = move-exception
            goto L3b
        L11:
            F.a<T, J4.q2$e> r2 = r4.f8652b     // Catch: java.lang.Throwable -> Lf
            T r3 = r1.f8655a     // Catch: java.lang.Throwable -> Lf
            r2.remove(r3)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            J4.q4 r0 = r1.f8656b
            r0.c()
            java.lang.ref.WeakReference<J4.G2> r4 = r4.f8654d
            java.lang.Object r4 = r4.get()
            J4.G2 r4 = (J4.G2) r4
            if (r4 == 0) goto L3a
            boolean r0 = r4.p()
            if (r0 == 0) goto L2f
            goto L3a
        L2f:
            android.os.Handler r0 = r4.l
            J4.g r1 = new J4.g
            r2 = 0
            r1.<init>(r4, r2, r5)
            C3.d0.S(r0, r1)
        L3a:
            return
        L3b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r4
    }

    public final void p(J4.C1452q2.e r2, J4.s4 r3, z3.F.a r4) {
            r1 = this;
            java.lang.Object r0 = r1.f8651a
            monitor-enter(r0)
            F.a<J4.q2$e, J4.k$b<T>> r1 = r1.f8653c     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L16
            J4.k$b r1 = (J4.C1419k.b) r1     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L1a
            r1.f8658d = r3     // Catch: java.lang.Throwable -> L16
            z3.F$a r2 = r1.f8660f     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L18
            r1.f8660f = r4     // Catch: java.lang.Throwable -> L16
            goto L1a
        L16:
            r1 = move-exception
            goto L1c
        L18:
            r1.f8659e = r4     // Catch: java.lang.Throwable -> L16
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r1
    }
}
