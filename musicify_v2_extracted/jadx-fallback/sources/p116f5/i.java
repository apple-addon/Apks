package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements androidx.room.G, p116f5.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p116f5.e f57954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f57955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p042bi.C3148l<f5.i.c> f57956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f57957d;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p295o5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p295o5.c f57958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f57959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p116f5.i f57960c;

        public a(p116f5.i r2, p295o5.c r3) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "delegate"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f57960c = r2
                r1.f57958a = r3
                long r2 = p095e5.d.a()
                r1.f57959b = r2
                return
        }

        @Override // p295o5.c
        public final void A(int r8, byte[] r9) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L23
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1d
                o5.c r7 = r7.f57958a
                r7.A(r8, r9)
                return
            L1d:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L23:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final void B(int r8) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L23
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1d
                o5.c r7 = r7.f57958a
                r7.B(r8)
                return
            L1d:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L23:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final boolean H0() {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L24
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1e
                o5.c r7 = r7.f57958a
                boolean r7 = r7.H0()
                return r7
            L1e:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L24:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final void J(int r8, java.lang.String r9) {
                r7 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r9, r0)
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L28
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L22
                o5.c r7 = r7.f57958a
                r7.J(r8, r9)
                return
            L22:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L28:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final boolean N(int r8) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L24
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1e
                o5.c r7 = r7.f57958a
                boolean r7 = r7.N(r8)
                return r7
            L1e:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L24:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final int R() {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L24
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1e
                o5.c r7 = r7.f57958a
                int r7 = r7.R()
                return r7
            L1e:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L24:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L23
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1d
                o5.c r7 = r7.f57958a
                r7.close()
                return
            L1d:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L23:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final void f(int r8, double r9) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L23
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1d
                o5.c r7 = r7.f57958a
                r7.f(r8, r9)
                return
            L1d:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L23:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final byte[] i0(int r8) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L24
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1e
                o5.c r7 = r7.f57958a
                byte[] r7 = r7.i0(r8)
                return r7
            L1e:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L24:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final long n0(int r8) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L24
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1e
                o5.c r7 = r7.f57958a
                long r7 = r7.n0(r8)
                return r7
            L1e:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L24:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final void reset() {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L23
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1d
                o5.c r7 = r7.f57958a
                r7.reset()
                return
            L1d:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L23:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final java.lang.String s0(int r8) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L24
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1e
                o5.c r7 = r7.f57958a
                java.lang.String r7 = r7.s0(r8)
                return r7
            L1e:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L24:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final void y(int r8, long r9) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L23
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1d
                o5.c r7 = r7.f57958a
                r7.y(r8, r9)
                return
            L1d:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L23:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }

        @Override // p295o5.c
        public final java.lang.String y0(int r8) {
                r7 = this;
                f5.i r0 = r7.f57960c
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f57957d
                boolean r0 = r0.get()
                r1 = 0
                r2 = 21
                if (r0 != 0) goto L24
                long r3 = r7.f57959b
                long r5 = p095e5.d.a()
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 != 0) goto L1e
                o5.c r7 = r7.f57958a
                java.lang.String r7 = r7.y0(r8)
                return r7
            L1e:
                java.lang.String r7 = "Attempted to use statement on a different thread"
                H1.a.o(r2, r7)
                throw r1
            L24:
                java.lang.String r7 = "Statement is recycled"
                H1.a.o(r2, r7)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b<T> implements androidx.room.F<T>, p116f5.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p116f5.i f57961a;

        public b(p116f5.i r1) {
                r0 = this;
                r0.<init>()
                r0.f57961a = r1
                return
        }

        @Override // androidx.room.InterfaceC2984s
        public final java.lang.Object c(java.lang.String r1, p308oi.l r2, p150gi.c r3) {
                r0 = this;
                f5.i r0 = r0.f57961a
                java.lang.Object r0 = r0.c(r1, r2, r3)
                return r0
        }

        @Override // p116f5.n
        public final p295o5.a d() {
                r0 = this;
                f5.i r0 = r0.f57961a
                f5.e r0 = r0.f57954a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57962a;

        public c(int r1) {
                r0 = this;
                r0.<init>()
                r0.f57962a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57963a = null;

        static {
                androidx.room.G$a[] r0 = androidx.room.G.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.room.G$a r1 = androidx.room.G.a.DEFERRED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.room.G$a r1 = androidx.room.G.a.IMMEDIATE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.room.G$a r1 = androidx.room.G.a.EXCLUSIVE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                f5.i.d.f57963a = r0
                return
        }
    }

    public i(p116f5.e r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f57954a = r1
            r0.f57955b = r2
            bi.l r1 = new bi.l
            r1.<init>()
            r0.f57956c = r1
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r2 = 0
            r1.<init>(r2)
            r0.f57957d = r1
            return
    }

    @Override // androidx.room.G
    public final java.lang.Object a(androidx.room.G.a r5, p308oi.p r6, p150gi.i r7) {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.f57957d
            boolean r0 = r0.get()
            r1 = 0
            r2 = 21
            if (r0 != 0) goto L28
            ei.e r0 = r7.getContext()
            f5.a$a r3 = p116f5.a.f57901b
            ei.e$a r0 = r0.get(r3)
            f5.a r0 = (p116f5.a) r0
            if (r0 == 0) goto L22
            f5.i r0 = r0.f57902a
            if (r0 != r4) goto L22
            java.lang.Object r4 = r4.g(r5, r6, r7)
            return r4
        L22:
            java.lang.String r4 = "Attempted to use connection on a different coroutine"
            H1.a.o(r2, r4)
            throw r1
        L28:
            java.lang.String r4 = "Connection is recycled"
            H1.a.o(r2, r4)
            throw r1
    }

    @Override // androidx.room.G
    public final java.lang.Object b(p150gi.i r4) {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f57957d
            boolean r0 = r0.get()
            r1 = 0
            r2 = 21
            if (r0 != 0) goto L30
            ei.e r4 = r4.getContext()
            f5.a$a r0 = p116f5.a.f57901b
            ei.e$a r4 = r4.get(r0)
            f5.a r4 = (p116f5.a) r4
            if (r4 == 0) goto L2a
            f5.i r4 = r4.f57902a
            if (r4 != r3) goto L2a
            bi.l<f5.i$c> r3 = r3.f57956c
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ 1
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L2a:
            java.lang.String r3 = "Attempted to use connection on a different coroutine"
            H1.a.o(r2, r3)
            throw r1
        L30:
            java.lang.String r3 = "Connection is recycled"
            H1.a.o(r2, r3)
            throw r1
    }

    @Override // androidx.room.InterfaceC2984s
    public final java.lang.Object c(java.lang.String r7, p308oi.l r8, p150gi.c r9) {
            r6 = this;
            boolean r0 = r9 instanceof p116f5.m
            if (r0 == 0) goto L13
            r0 = r9
            f5.m r0 = (p116f5.m) r0
            int r1 = r0.f57988g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57988g = r1
            goto L18
        L13:
            f5.m r0 = new f5.m
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f57986e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f57988g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            f5.e r6 = r0.f57985d
            oi.l r8 = r0.f57984c
            java.lang.String r7 = r0.f57983b
            f5.i r0 = r0.f57982a
            p020ai.r.b(r9)
            r9 = r6
            r6 = r0
            goto L6e
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            p020ai.r.b(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r6.f57957d
            boolean r9 = r9.get()
            r2 = 21
            if (r9 != 0) goto L96
            ei.e r9 = r0.getContext()
            f5.a$a r5 = p116f5.a.f57901b
            ei.e$a r9 = r9.get(r5)
            f5.a r9 = (p116f5.a) r9
            if (r9 == 0) goto L90
            f5.i r9 = r9.f57902a
            if (r9 != r6) goto L90
            r0.f57982a = r6
            r0.f57983b = r7
            r0.f57984c = r8
            f5.e r9 = r6.f57954a
            r0.f57985d = r9
            r0.f57988g = r4
            Zj.a r2 = r9.f57929b
            java.lang.Object r0 = r2.a(r0)
            if (r0 != r1) goto L6e
            return r1
        L6e:
            f5.i$a r0 = new f5.i$a     // Catch: java.lang.Throwable -> L8b
            f5.e r1 = r6.f57954a     // Catch: java.lang.Throwable -> L8b
            o5.c r7 = r1.J0(r7)     // Catch: java.lang.Throwable -> L8b
            r0.<init>(r6, r7)     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r6 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L84
            r0.close()     // Catch: java.lang.Throwable -> L8b
            r9.b(r3)
            return r6
        L84:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L86
        L86:
            r7 = move-exception
            N5.b0.b(r0, r6)     // Catch: java.lang.Throwable -> L8b
            throw r7     // Catch: java.lang.Throwable -> L8b
        L8b:
            r6 = move-exception
            r9.b(r3)
            throw r6
        L90:
            java.lang.String r6 = "Attempted to use connection on a different coroutine"
            H1.a.o(r2, r6)
            throw r3
        L96:
            java.lang.String r6 = "Connection is recycled"
            H1.a.o(r2, r6)
            throw r3
    }

    @Override // p116f5.n
    public final p295o5.a d() {
            r0 = this;
            f5.e r0 = r0.f57954a
            return r0
    }

    public final java.lang.Object e(androidx.room.G.a r7, p150gi.c r8) {
            r6 = this;
            java.lang.String r0 = "SAVEPOINT '"
            boolean r1 = r8 instanceof p116f5.j
            if (r1 == 0) goto L15
            r1 = r8
            f5.j r1 = (p116f5.j) r1
            int r2 = r1.f57969f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f57969f = r2
            goto L1a
        L15:
            f5.j r1 = new f5.j
            r1.<init>(r6, r8)
        L1a:
            java.lang.Object r8 = r1.f57967d
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f57969f
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            f5.e r6 = r1.f57966c
            androidx.room.G$a r7 = r1.f57965b
            f5.i r1 = r1.f57964a
            p020ai.r.b(r8)
            r8 = r6
            r6 = r1
            goto L4f
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            p020ai.r.b(r8)
            r1.f57964a = r6
            r1.f57965b = r7
            f5.e r8 = r6.f57954a
            r1.f57966c = r8
            r1.f57969f = r4
            Zj.a r3 = r8.f57929b
            java.lang.Object r1 = r3.a(r1)
            if (r1 != r2) goto L4f
            return r2
        L4f:
            r1 = 0
            bi.l<f5.i$c> r2 = r6.f57956c     // Catch: java.lang.Throwable -> L72
            int r3 = r2.f36250c     // Catch: java.lang.Throwable -> L72
            boolean r5 = r2.isEmpty()     // Catch: java.lang.Throwable -> L72
            f5.e r6 = r6.f57954a
            if (r5 == 0) goto L86
            int[] r0 = f5.i.d.f57963a     // Catch: java.lang.Throwable -> L72
            int r7 = r7.ordinal()     // Catch: java.lang.Throwable -> L72
            r7 = r0[r7]     // Catch: java.lang.Throwable -> L72
            if (r7 == r4) goto L80
            r0 = 2
            if (r7 == r0) goto L7a
            r0 = 3
            if (r7 != r0) goto L74
            java.lang.String r7 = "BEGIN EXCLUSIVE TRANSACTION"
            H1.a.j(r7, r6)     // Catch: java.lang.Throwable -> L72
            goto L9a
        L72:
            r6 = move-exception
            goto La8
        L74:
            ai.n r6 = new ai.n     // Catch: java.lang.Throwable -> L72
            r6.<init>()     // Catch: java.lang.Throwable -> L72
            throw r6     // Catch: java.lang.Throwable -> L72
        L7a:
            java.lang.String r7 = "BEGIN IMMEDIATE TRANSACTION"
            H1.a.j(r7, r6)     // Catch: java.lang.Throwable -> L72
            goto L9a
        L80:
            java.lang.String r7 = "BEGIN DEFERRED TRANSACTION"
            H1.a.j(r7, r6)     // Catch: java.lang.Throwable -> L72
            goto L9a
        L86:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L72
            r7.append(r3)     // Catch: java.lang.Throwable -> L72
            r0 = 39
            r7.append(r0)     // Catch: java.lang.Throwable -> L72
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L72
            H1.a.j(r7, r6)     // Catch: java.lang.Throwable -> L72
        L9a:
            f5.i$c r6 = new f5.i$c     // Catch: java.lang.Throwable -> L72
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L72
            r2.addLast(r6)     // Catch: java.lang.Throwable -> L72
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L72
            r8.b(r1)
            return r6
        La8:
            r8.b(r1)
            throw r6
    }

    public final java.lang.Object f(boolean r7, p150gi.c r8) {
            r6 = this;
            java.lang.String r0 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            java.lang.String r1 = "RELEASE SAVEPOINT '"
            boolean r2 = r8 instanceof p116f5.k
            if (r2 == 0) goto L17
            r2 = r8
            f5.k r2 = (p116f5.k) r2
            int r3 = r2.f57975f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f57975f = r3
            goto L1c
        L17:
            f5.k r2 = new f5.k
            r2.<init>(r6, r8)
        L1c:
            java.lang.Object r8 = r2.f57973d
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f57975f
            r5 = 1
            if (r4 == 0) goto L3b
            if (r4 != r5) goto L33
            boolean r7 = r2.f57972c
            f5.e r6 = r2.f57971b
            f5.i r2 = r2.f57970a
            p020ai.r.b(r8)
            r8 = r6
            r6 = r2
            goto L51
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            p020ai.r.b(r8)
            r2.f57970a = r6
            f5.e r8 = r6.f57954a
            r2.f57971b = r8
            r2.f57972c = r7
            r2.f57975f = r5
            Zj.a r4 = r8.f57929b
            java.lang.Object r2 = r4.a(r2)
            if (r2 != r3) goto L51
            return r3
        L51:
            r2 = 0
            bi.l<f5.i$c> r3 = r6.f57956c     // Catch: java.lang.Throwable -> L75
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> L75
            if (r4 != 0) goto Lb2
            java.lang.Object r4 = p042bi.s.M(r3)     // Catch: java.lang.Throwable -> L75
            f5.i$c r4 = (f5.i.c) r4     // Catch: java.lang.Throwable -> L75
            f5.e r6 = r6.f57954a
            r5 = 39
            if (r7 == 0) goto L8c
            r4.getClass()     // Catch: java.lang.Throwable -> L75
            boolean r7 = r3.isEmpty()     // Catch: java.lang.Throwable -> L75
            if (r7 == 0) goto L77
            java.lang.String r7 = "END TRANSACTION"
            H1.a.j(r7, r6)     // Catch: java.lang.Throwable -> L75
            goto Lac
        L75:
            r6 = move-exception
            goto Lba
        L77:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L75
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L75
            int r0 = r4.f57962a     // Catch: java.lang.Throwable -> L75
            r7.append(r0)     // Catch: java.lang.Throwable -> L75
            r7.append(r5)     // Catch: java.lang.Throwable -> L75
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L75
            H1.a.j(r7, r6)     // Catch: java.lang.Throwable -> L75
            goto Lac
        L8c:
            boolean r7 = r3.isEmpty()     // Catch: java.lang.Throwable -> L75
            if (r7 == 0) goto L98
            java.lang.String r7 = "ROLLBACK TRANSACTION"
            H1.a.j(r7, r6)     // Catch: java.lang.Throwable -> L75
            goto Lac
        L98:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L75
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L75
            int r0 = r4.f57962a     // Catch: java.lang.Throwable -> L75
            r7.append(r0)     // Catch: java.lang.Throwable -> L75
            r7.append(r5)     // Catch: java.lang.Throwable -> L75
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L75
            H1.a.j(r7, r6)     // Catch: java.lang.Throwable -> L75
        Lac:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L75
            r8.b(r2)
            return r6
        Lb2:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L75
            java.lang.String r7 = "Not in a transaction"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L75
            throw r6     // Catch: java.lang.Throwable -> L75
        Lba:
            r8.b(r2)
            throw r6
    }

    public final java.lang.Object g(androidx.room.G.a r12, p308oi.p r13, p150gi.c r14) {
            r11 = this;
            boolean r0 = r14 instanceof p116f5.l
            if (r0 == 0) goto L13
            r0 = r14
            f5.l r0 = (p116f5.l) r0
            int r1 = r0.f57981f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57981f = r1
            goto L18
        L13:
            f5.l r0 = new f5.l
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f57979d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f57981f
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 0
            r8 = 1
            r9 = 0
            if (r2 == 0) goto L6e
            if (r2 == r8) goto L61
            if (r2 == r6) goto L55
            if (r2 == r5) goto L4f
            if (r2 == r4) goto L49
            if (r2 == r3) goto L39
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L39:
            java.lang.Object r11 = r0.f57977b
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            java.lang.Object r12 = r0.f57976a
            java.lang.Throwable r12 = (java.lang.Throwable) r12
            p020ai.r.b(r14)     // Catch: android.database.SQLException -> L46
            goto Ld9
        L46:
            r13 = move-exception
            goto Ld4
        L49:
            java.lang.Object r11 = r0.f57976a
            p020ai.r.b(r14)
            return r11
        L4f:
            java.lang.Object r11 = r0.f57976a
            p020ai.r.b(r14)
            return r11
        L55:
            int r11 = r0.f57978c
            java.lang.Object r12 = r0.f57976a
            f5.i r12 = (p116f5.i) r12
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L5f
            goto L98
        L5f:
            r11 = move-exception
            goto Lab
        L61:
            java.lang.Object r11 = r0.f57977b
            r13 = r11
            oi.p r13 = (p308oi.p) r13
            java.lang.Object r11 = r0.f57976a
            f5.i r11 = (p116f5.i) r11
            p020ai.r.b(r14)
            goto L82
        L6e:
            p020ai.r.b(r14)
            if (r12 != 0) goto L75
            androidx.room.G$a r12 = androidx.room.G.a.DEFERRED
        L75:
            r0.f57976a = r11
            r0.f57977b = r13
            r0.f57981f = r8
            java.lang.Object r12 = r11.e(r12, r0)
            if (r12 != r1) goto L82
            goto Lcf
        L82:
            f5.i$b r12 = new f5.i$b     // Catch: java.lang.Throwable -> La7
            r12.<init>(r11)     // Catch: java.lang.Throwable -> La7
            r0.f57976a = r11     // Catch: java.lang.Throwable -> La7
            r0.f57977b = r9     // Catch: java.lang.Throwable -> La7
            r0.f57978c = r8     // Catch: java.lang.Throwable -> La7
            r0.f57981f = r6     // Catch: java.lang.Throwable -> La7
            java.lang.Object r14 = r13.invoke(r12, r0)     // Catch: java.lang.Throwable -> La7
            if (r14 != r1) goto L96
            goto Lcf
        L96:
            r12 = r11
            r11 = r8
        L98:
            if (r11 == 0) goto L9b
            r7 = r8
        L9b:
            r0.f57976a = r14
            r0.f57981f = r5
            java.lang.Object r11 = r12.f(r7, r0)
            if (r11 != r1) goto La6
            goto Lcf
        La6:
            return r14
        La7:
            r12 = move-exception
            r10 = r12
            r12 = r11
            r11 = r10
        Lab:
            boolean r13 = r11 instanceof f5.b.a     // Catch: java.lang.Throwable -> Lc2
            if (r13 == 0) goto Lbd
            r0.f57976a = r9
            r0.f57977b = r9
            r0.f57981f = r4
            java.lang.Object r11 = r12.f(r7, r0)
            if (r11 != r1) goto Lbc
            goto Lcf
        Lbc:
            return r9
        Lbd:
            throw r11     // Catch: java.lang.Throwable -> Lbe
        Lbe:
            r13 = move-exception
            r9 = r11
            r11 = r13
            goto Lc3
        Lc2:
            r11 = move-exception
        Lc3:
            r0.f57976a = r9     // Catch: android.database.SQLException -> Ld2
            r0.f57977b = r11     // Catch: android.database.SQLException -> Ld2
            r0.f57981f = r3     // Catch: android.database.SQLException -> Ld2
            java.lang.Object r12 = r12.f(r7, r0)     // Catch: android.database.SQLException -> Ld2
            if (r12 != r1) goto Ld9
        Lcf:
            return r1
        Ld0:
            r12 = r9
            goto Ld4
        Ld2:
            r13 = move-exception
            goto Ld0
        Ld4:
            if (r12 == 0) goto Lda
            L0.a.g(r12, r13)
        Ld9:
            throw r11
        Lda:
            throw r13
    }
}
