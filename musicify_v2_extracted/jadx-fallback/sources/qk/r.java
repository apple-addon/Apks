package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qk.f f74610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f74611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f74612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f74613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f74614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayDeque<jk.t> f74615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qk.r.b f74617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final qk.r.a f74618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final qk.r.c f74619k;
    public final qk.r.c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public qk.b f74620m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public java.io.IOException f74621n;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements wk.G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f74622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final wk.C6716f f74623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f74624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ qk.r f74625d;

        public a(qk.r r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f74625d = r1
                r0.f74622a = r2
                wk.f r1 = new wk.f
                r1.<init>()
                r0.f74623b = r1
                return
        }

        public final void a(boolean r13) throws java.io.IOException {
                r12 = this;
                qk.r r1 = r12.f74625d
                monitor-enter(r1)
                qk.r$c r0 = r1.l     // Catch: java.lang.Throwable -> L50
                r0.h()     // Catch: java.lang.Throwable -> L50
            L8:
                long r2 = r1.f74613e     // Catch: java.lang.Throwable -> L22
                long r4 = r1.f74614f     // Catch: java.lang.Throwable -> L22
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 < 0) goto L29
                boolean r0 = r12.f74622a     // Catch: java.lang.Throwable -> L22
                if (r0 != 0) goto L29
                boolean r0 = r12.f74624c     // Catch: java.lang.Throwable -> L22
                if (r0 != 0) goto L29
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L22
                qk.b r0 = r1.f74620m     // Catch: java.lang.Throwable -> L25
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
                if (r0 != 0) goto L29
                r1.k()     // Catch: java.lang.Throwable -> L22
                goto L8
            L22:
                r0 = move-exception
                r12 = r0
                goto L7c
            L25:
                r0 = move-exception
                r12 = r0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L25
                throw r12     // Catch: java.lang.Throwable -> L22
            L29:
                qk.r$c r0 = r1.l     // Catch: java.lang.Throwable -> L50
                r0.k()     // Catch: java.lang.Throwable -> L50
                r1.b()     // Catch: java.lang.Throwable -> L50
                long r2 = r1.f74614f     // Catch: java.lang.Throwable -> L50
                long r4 = r1.f74613e     // Catch: java.lang.Throwable -> L50
                long r2 = r2 - r4
                wk.f r0 = r12.f74623b     // Catch: java.lang.Throwable -> L50
                long r4 = r0.f82414b     // Catch: java.lang.Throwable -> L50
                long r10 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L50
                long r2 = r1.f74613e     // Catch: java.lang.Throwable -> L50
                long r2 = r2 + r10
                r1.f74613e = r2     // Catch: java.lang.Throwable -> L50
                if (r13 == 0) goto L53
                wk.f r13 = r12.f74623b     // Catch: java.lang.Throwable -> L50
                long r2 = r13.f82414b     // Catch: java.lang.Throwable -> L50
                int r13 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
                if (r13 != 0) goto L53
                r13 = 1
            L4e:
                r8 = r13
                goto L55
            L50:
                r0 = move-exception
                r12 = r0
                goto L82
            L53:
                r13 = 0
                goto L4e
            L55:
                kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L50
                monitor-exit(r1)
                qk.r r13 = r12.f74625d
                qk.r$c r13 = r13.l
                r13.h()
                qk.r r13 = r12.f74625d     // Catch: java.lang.Throwable -> L72
                qk.f r6 = r13.f74610b     // Catch: java.lang.Throwable -> L72
                int r7 = r13.f74609a     // Catch: java.lang.Throwable -> L72
                wk.f r9 = r12.f74623b     // Catch: java.lang.Throwable -> L72
                r6.k(r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L72
                qk.r r12 = r12.f74625d
                qk.r$c r12 = r12.l
                r12.k()
                return
            L72:
                r0 = move-exception
                r13 = r0
                qk.r r12 = r12.f74625d
                qk.r$c r12 = r12.l
                r12.k()
                throw r13
            L7c:
                qk.r$c r13 = r1.l     // Catch: java.lang.Throwable -> L50
                r13.k()     // Catch: java.lang.Throwable -> L50
                throw r12     // Catch: java.lang.Throwable -> L50
            L82:
                monitor-exit(r1)
                throw r12
        }

        @Override // wk.G
        public final void a0(wk.C6716f r4, long r5) throws java.io.IOException {
                r3 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.l.g(r4, r0)
                byte[] r0 = kk.b.f62957a
                wk.f r0 = r3.f74623b
                r0.a0(r4, r5)
            Lc:
                long r4 = r0.f82414b
                r1 = 16384(0x4000, double:8.095E-320)
                int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r4 < 0) goto L19
                r4 = 0
                r3.a(r4)
                goto Lc
            L19:
                return
        }

        @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws java.io.IOException {
                r13 = this;
                qk.r r1 = r13.f74625d
                byte[] r0 = kk.b.f62957a
                monitor-enter(r1)
                boolean r0 = r13.f74624c     // Catch: java.lang.Throwable -> L5c
                if (r0 == 0) goto Lb
                monitor-exit(r1)
                return
            Lb:
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L5c
                qk.b r0 = r1.f74620m     // Catch: java.lang.Throwable -> L5f
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L5c
                r2 = 1
                if (r0 != 0) goto L14
                r0 = r2
                goto L15
            L14:
                r0 = 0
            L15:
                kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5c
                monitor-exit(r1)
                qk.r r1 = r13.f74625d
                qk.r$a r3 = r1.f74618j
                boolean r3 = r3.f74622a
                if (r3 != 0) goto L43
                wk.f r3 = r13.f74623b
                long r3 = r3.f82414b
                r5 = 0
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 <= 0) goto L36
            L2a:
                wk.f r0 = r13.f74623b
                long r0 = r0.f82414b
                int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r0 <= 0) goto L43
                r13.a(r2)
                goto L2a
            L36:
                if (r0 == 0) goto L43
                qk.f r7 = r1.f74610b
                int r8 = r1.f74609a
                r11 = 0
                r9 = 1
                r10 = 0
                r7.k(r8, r9, r10, r11)
            L43:
                qk.r r1 = r13.f74625d
                monitor-enter(r1)
                r13.f74624c = r2     // Catch: java.lang.Throwable -> L58
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L58
                monitor-exit(r1)
                qk.r r0 = r13.f74625d
                qk.f r0 = r0.f74610b
                r0.flush()
                qk.r r13 = r13.f74625d
                r13.a()
                return
            L58:
                r0 = move-exception
                r13 = r0
                monitor-exit(r1)
                throw r13
            L5c:
                r0 = move-exception
                r13 = r0
                goto L63
            L5f:
                r0 = move-exception
                r13 = r0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L5f
                throw r13     // Catch: java.lang.Throwable -> L5c
            L63:
                monitor-exit(r1)
                throw r13
        }

        @Override // wk.G, java.io.Flushable
        public final void flush() throws java.io.IOException {
                r4 = this;
                qk.r r0 = r4.f74625d
                byte[] r1 = kk.b.f62957a
                monitor-enter(r0)
                r0.b()     // Catch: java.lang.Throwable -> L22
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L22
                monitor-exit(r0)
            Lb:
                wk.f r0 = r4.f74623b
                long r0 = r0.f82414b
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L21
                r0 = 0
                r4.a(r0)
                qk.r r0 = r4.f74625d
                qk.f r0 = r0.f74610b
                r0.flush()
                goto Lb
            L21:
                return
            L22:
                r4 = move-exception
                monitor-exit(r0)
                throw r4
        }

        @Override // wk.G
        public final wk.J q() {
                r0 = this;
                qk.r r0 = r0.f74625d
                qk.r$c r0 = r0.l
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements wk.I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f74626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f74627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final wk.C6716f f74628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final wk.C6716f f74629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f74630e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ qk.r f74631f;

        public b(qk.r r1, long r2, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.f74631f = r1
                r0.f74626a = r2
                r0.f74627b = r4
                wk.f r1 = new wk.f
                r1.<init>()
                r0.f74628c = r1
                wk.f r1 = new wk.f
                r1.<init>()
                r0.f74629d = r1
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws java.io.IOException {
                r4 = this;
                qk.r r0 = r4.f74631f
                monitor-enter(r0)
                r1 = 1
                r4.f74630e = r1     // Catch: java.lang.Throwable -> L28
                wk.f r1 = r4.f74629d     // Catch: java.lang.Throwable -> L28
                long r2 = r1.f82414b     // Catch: java.lang.Throwable -> L28
                r1.a()     // Catch: java.lang.Throwable -> L28
                r0.notifyAll()     // Catch: java.lang.Throwable -> L28
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L28
                monitor-exit(r0)
                r0 = 0
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 <= 0) goto L22
                byte[] r0 = kk.b.f62957a
                qk.r r0 = r4.f74631f
                qk.f r0 = r0.f74610b
                r0.j(r2)
            L22:
                qk.r r4 = r4.f74631f
                r4.a()
                return
            L28:
                r4 = move-exception
                monitor-exit(r0)
                throw r4
        }

        @Override // wk.I
        public final long m0(wk.C6716f r16, long r17) throws java.io.IOException {
                r15 = this;
                r1 = r16
                r2 = r17
                java.lang.String r4 = "sink"
                kotlin.jvm.internal.l.g(r1, r4)
                r4 = 0
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 < 0) goto Lab
            Lf:
                qk.r r6 = r15.f74631f
                monitor-enter(r6)
                qk.r$c r7 = r6.f74619k     // Catch: java.lang.Throwable -> L96
                r7.h()     // Catch: java.lang.Throwable -> L96
                monitor-enter(r6)     // Catch: java.lang.Throwable -> L32
                qk.b r7 = r6.f74620m     // Catch: java.lang.Throwable -> La0
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L32
                if (r7 == 0) goto L38
                boolean r7 = r15.f74627b     // Catch: java.lang.Throwable -> L32
                if (r7 != 0) goto L38
                java.io.IOException r7 = r6.f74621n     // Catch: java.lang.Throwable -> L32
                if (r7 != 0) goto L39
                qk.w r7 = new qk.w     // Catch: java.lang.Throwable -> L32
                monitor-enter(r6)     // Catch: java.lang.Throwable -> L32
                qk.b r8 = r6.f74620m     // Catch: java.lang.Throwable -> L35
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L32
                kotlin.jvm.internal.l.d(r8)     // Catch: java.lang.Throwable -> L32
                r7.<init>(r8)     // Catch: java.lang.Throwable -> L32
                goto L39
            L32:
                r0 = move-exception
                goto La3
            L35:
                r0 = move-exception
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L35
                throw r0     // Catch: java.lang.Throwable -> L32
            L38:
                r7 = 0
            L39:
                boolean r8 = r15.f74630e     // Catch: java.lang.Throwable -> L32
                if (r8 != 0) goto L98
                wk.f r8 = r15.f74629d     // Catch: java.lang.Throwable -> L32
                long r9 = r8.f82414b     // Catch: java.lang.Throwable -> L32
                int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
                r12 = -1
                r14 = 0
                if (r11 <= 0) goto L75
                long r9 = java.lang.Math.min(r2, r9)     // Catch: java.lang.Throwable -> L32
                long r8 = r8.m0(r1, r9)     // Catch: java.lang.Throwable -> L32
                long r10 = r6.f74611c     // Catch: java.lang.Throwable -> L32
                long r10 = r10 + r8
                r6.f74611c = r10     // Catch: java.lang.Throwable -> L32
                long r4 = r6.f74612d     // Catch: java.lang.Throwable -> L32
                long r10 = r10 - r4
                if (r7 != 0) goto L80
                qk.f r4 = r6.f74610b     // Catch: java.lang.Throwable -> L32
                qk.v r4 = r4.f74531M     // Catch: java.lang.Throwable -> L32
                int r4 = r4.a()     // Catch: java.lang.Throwable -> L32
                int r4 = r4 / 2
                long r4 = (long) r4     // Catch: java.lang.Throwable -> L32
                int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
                if (r4 < 0) goto L80
                qk.f r4 = r6.f74610b     // Catch: java.lang.Throwable -> L32
                int r5 = r6.f74609a     // Catch: java.lang.Throwable -> L32
                r4.m(r5, r10)     // Catch: java.lang.Throwable -> L32
                long r4 = r6.f74611c     // Catch: java.lang.Throwable -> L32
                r6.f74612d = r4     // Catch: java.lang.Throwable -> L32
                goto L80
            L75:
                boolean r4 = r15.f74627b     // Catch: java.lang.Throwable -> L32
                if (r4 != 0) goto L7f
                if (r7 != 0) goto L7f
                r6.k()     // Catch: java.lang.Throwable -> L32
                r14 = 1
            L7f:
                r8 = r12
            L80:
                qk.r$c r4 = r6.f74619k     // Catch: java.lang.Throwable -> L96
                r4.k()     // Catch: java.lang.Throwable -> L96
                kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L96
                monitor-exit(r6)
                if (r14 == 0) goto L8d
                r4 = 0
                goto Lf
            L8d:
                int r0 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
                if (r0 == 0) goto L92
                return r8
            L92:
                if (r7 != 0) goto L95
                return r12
            L95:
                throw r7
            L96:
                r0 = move-exception
                goto La9
            L98:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L32
                java.lang.String r1 = "stream closed"
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L32
                throw r0     // Catch: java.lang.Throwable -> L32
            La0:
                r0 = move-exception
                monitor-exit(r6)     // Catch: java.lang.Throwable -> La0
                throw r0     // Catch: java.lang.Throwable -> L32
            La3:
                qk.r$c r1 = r6.f74619k     // Catch: java.lang.Throwable -> L96
                r1.k()     // Catch: java.lang.Throwable -> L96
                throw r0     // Catch: java.lang.Throwable -> L96
            La9:
                monitor-exit(r6)
                throw r0
            Lab:
                java.lang.String r0 = "byteCount < 0: "
                java.lang.String r0 = C3.J.b(r2, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
        }

        @Override // wk.I
        public final wk.J q() {
                r0 = this;
                qk.r r0 = r0.f74631f
                qk.r$c r0 = r0.f74619k
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends wk.C6712b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ qk.r f74632m;

        public c(qk.r r1) {
                r0 = this;
                r0.f74632m = r1
                r0.<init>()
                return
        }

        @Override // wk.C6712b
        public final void j() {
                r5 = this;
                qk.r r0 = r5.f74632m
                qk.b r1 = qk.b.CANCEL
                r0.e(r1)
                qk.r r5 = r5.f74632m
                qk.f r5 = r5.f74610b
                monitor-enter(r5)
                long r0 = r5.f74529H     // Catch: java.lang.Throwable -> L43
                long r2 = r5.f74552y     // Catch: java.lang.Throwable -> L43
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 >= 0) goto L16
                monitor-exit(r5)
                return
            L16:
                r0 = 1
                long r2 = r2 + r0
                r5.f74552y = r2     // Catch: java.lang.Throwable -> L43
                long r0 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L43
                r2 = 1000000000(0x3b9aca00, float:0.0047237873)
                long r2 = (long) r2     // Catch: java.lang.Throwable -> L43
                long r0 = r0 + r2
                r5.f74530L = r0     // Catch: java.lang.Throwable -> L43
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L43
                monitor-exit(r5)
                mk.c r0 = r5.f74548h
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = r5.f74543c
                java.lang.String r3 = " ping"
                java.lang.String r1 = J3.B.a(r1, r2, r3)
                qk.o r2 = new qk.o
                r2.<init>(r1, r5)
                r3 = 0
                r0.c(r2, r3)
                return
            L43:
                r0 = move-exception
                monitor-exit(r5)
                throw r0
        }

        public final void k() throws java.io.IOException {
                r1 = this;
                boolean r1 = r1.i()
                if (r1 != 0) goto L7
                return
            L7:
                java.net.SocketTimeoutException r1 = new java.net.SocketTimeoutException
                java.lang.String r0 = "timeout"
                r1.<init>(r0)
                throw r1
        }
    }

    public r(int r4, qk.f r5, boolean r6, boolean r7, jk.t r8) {
            r3 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>()
            r3.f74609a = r4
            r3.f74610b = r5
            qk.v r4 = r5.f74532Q
            int r4 = r4.a()
            long r0 = (long) r4
            r3.f74614f = r0
            java.util.ArrayDeque r4 = new java.util.ArrayDeque
            r4.<init>()
            r3.f74615g = r4
            qk.r$b r0 = new qk.r$b
            qk.v r5 = r5.f74531M
            int r5 = r5.a()
            long r1 = (long) r5
            r0.<init>(r3, r1, r7)
            r3.f74617i = r0
            qk.r$a r5 = new qk.r$a
            r5.<init>(r3, r6)
            r3.f74618j = r5
            qk.r$c r5 = new qk.r$c
            r5.<init>(r3)
            r3.f74619k = r5
            qk.r$c r5 = new qk.r$c
            r5.<init>(r3)
            r3.l = r5
            if (r8 == 0) goto L53
            boolean r3 = r3.g()
            if (r3 != 0) goto L4b
            r4.add(r8)
            return
        L4b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "locally-initiated streams shouldn't have headers yet"
            r3.<init>(r4)
            throw r3
        L53:
            boolean r3 = r3.g()
            if (r3 == 0) goto L5a
            return
        L5a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "remotely-initiated streams should have headers"
            r3.<init>(r4)
            throw r3
    }

    public final void a() throws java.io.IOException {
            r3 = this;
            byte[] r0 = kk.b.f62957a
            monitor-enter(r3)
            qk.r$b r0 = r3.f74617i     // Catch: java.lang.Throwable -> L19
            boolean r1 = r0.f74627b     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L1b
            boolean r0 = r0.f74630e     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1b
            qk.r$a r0 = r3.f74618j     // Catch: java.lang.Throwable -> L19
            boolean r1 = r0.f74622a     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L17
            boolean r0 = r0.f74624c     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1b
        L17:
            r0 = 1
            goto L1c
        L19:
            r0 = move-exception
            goto L36
        L1b:
            r0 = 0
        L1c:
            boolean r1 = r3.h()     // Catch: java.lang.Throwable -> L19
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L19
            monitor-exit(r3)
            if (r0 == 0) goto L2c
            qk.b r0 = qk.b.CANCEL
            r1 = 0
            r3.c(r0, r1)
            return
        L2c:
            if (r1 != 0) goto L35
            qk.f r0 = r3.f74610b
            int r3 = r3.f74609a
            r0.h(r3)
        L35:
            return
        L36:
            monitor-exit(r3)
            throw r0
    }

    public final void b() throws java.io.IOException {
            r2 = this;
            qk.r$a r0 = r2.f74618j
            boolean r1 = r0.f74624c
            if (r1 != 0) goto L27
            boolean r0 = r0.f74622a
            if (r0 != 0) goto L1f
            qk.b r0 = r2.f74620m
            if (r0 == 0) goto L1e
            java.io.IOException r0 = r2.f74621n
            if (r0 == 0) goto L13
            goto L1d
        L13:
            qk.w r0 = new qk.w
            qk.b r2 = r2.f74620m
            kotlin.jvm.internal.l.d(r2)
            r0.<init>(r2)
        L1d:
            throw r0
        L1e:
            return
        L1f:
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r0 = "stream finished"
            r2.<init>(r0)
            throw r2
        L27:
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r0 = "stream closed"
            r2.<init>(r0)
            throw r2
    }

    public final void c(qk.b r2, java.io.IOException r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "rstStatusCode"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r3 = r1.d(r2, r3)
            if (r3 != 0) goto Lc
            return
        Lc:
            qk.f r3 = r1.f74610b
            r3.getClass()
            qk.s r3 = r3.f74538Y
            int r1 = r1.f74609a
            r3.k(r1, r2)
            return
    }

    public final boolean d(qk.b r3, java.io.IOException r4) {
            r2 = this;
            byte[] r0 = kk.b.f62957a
            monitor-enter(r2)
            qk.b r0 = r2.f74620m     // Catch: java.lang.Throwable -> L1f
            r1 = 0
            if (r0 == 0) goto La
            monitor-exit(r2)
            return r1
        La:
            r2.f74620m = r3     // Catch: java.lang.Throwable -> L1f
            r2.f74621n = r4     // Catch: java.lang.Throwable -> L1f
            r2.notifyAll()     // Catch: java.lang.Throwable -> L1f
            qk.r$b r3 = r2.f74617i     // Catch: java.lang.Throwable -> L1f
            boolean r3 = r3.f74627b     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto L21
            qk.r$a r3 = r2.f74618j     // Catch: java.lang.Throwable -> L1f
            boolean r3 = r3.f74622a     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto L21
            monitor-exit(r2)
            return r1
        L1f:
            r3 = move-exception
            goto L2d
        L21:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r2)
            qk.f r3 = r2.f74610b
            int r2 = r2.f74609a
            r3.h(r2)
            r2 = 1
            return r2
        L2d:
            monitor-exit(r2)
            throw r3
    }

    public final void e(qk.b r2) {
            r1 = this;
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            boolean r0 = r1.d(r2, r0)
            if (r0 != 0) goto Ld
            return
        Ld:
            qk.f r0 = r1.f74610b
            int r1 = r1.f74609a
            r0.l(r1, r2)
            return
    }

    public final qk.r.a f() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f74616h     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L16
            boolean r0 = r2.g()     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto Lc
            goto L16
        Lc:
            java.lang.String r0 = "reply before requesting the sink"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L14
            throw r1     // Catch: java.lang.Throwable -> L14
        L14:
            r0 = move-exception
            goto L1c
        L16:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)
            qk.r$a r2 = r2.f74618j
            return r2
        L1c:
            monitor-exit(r2)
            throw r0
    }

    public final boolean g() {
            r3 = this;
            int r0 = r3.f74609a
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 != r1) goto L9
            r0 = r1
            goto La
        L9:
            r0 = r2
        La:
            qk.f r3 = r3.f74610b
            r3.getClass()
            if (r1 != r0) goto L12
            return r1
        L12:
            return r2
    }

    public final synchronized boolean h() {
            r3 = this;
            monitor-enter(r3)
            qk.b r0 = r3.f74620m     // Catch: java.lang.Throwable -> L25
            r1 = 0
            if (r0 == 0) goto L8
            monitor-exit(r3)
            return r1
        L8:
            qk.r$b r0 = r3.f74617i     // Catch: java.lang.Throwable -> L25
            boolean r2 = r0.f74627b     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L12
            boolean r0 = r0.f74630e     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L12:
            qk.r$a r0 = r3.f74618j     // Catch: java.lang.Throwable -> L25
            boolean r2 = r0.f74622a     // Catch: java.lang.Throwable -> L25
            if (r2 != 0) goto L1c
            boolean r0 = r0.f74624c     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
        L1c:
            boolean r0 = r3.f74616h     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L22
            monitor-exit(r3)
            return r1
        L22:
            monitor-exit(r3)
            r3 = 1
            return r3
        L25:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r0
    }

    public final void i(jk.t r3, boolean r4) {
            r2 = this;
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.l.g(r3, r0)
            byte[] r0 = kk.b.f62957a
            monitor-enter(r2)
            boolean r0 = r2.f74616h     // Catch: java.lang.Throwable -> L16
            r1 = 1
            if (r0 == 0) goto L18
            if (r4 != 0) goto L10
            goto L18
        L10:
            qk.r$b r3 = r2.f74617i     // Catch: java.lang.Throwable -> L16
            r3.getClass()     // Catch: java.lang.Throwable -> L16
            goto L1f
        L16:
            r3 = move-exception
            goto L39
        L18:
            r2.f74616h = r1     // Catch: java.lang.Throwable -> L16
            java.util.ArrayDeque<jk.t> r0 = r2.f74615g     // Catch: java.lang.Throwable -> L16
            r0.add(r3)     // Catch: java.lang.Throwable -> L16
        L1f:
            if (r4 == 0) goto L25
            qk.r$b r3 = r2.f74617i     // Catch: java.lang.Throwable -> L16
            r3.f74627b = r1     // Catch: java.lang.Throwable -> L16
        L25:
            boolean r3 = r2.h()     // Catch: java.lang.Throwable -> L16
            r2.notifyAll()     // Catch: java.lang.Throwable -> L16
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L16
            monitor-exit(r2)
            if (r3 != 0) goto L38
            qk.f r3 = r2.f74610b
            int r2 = r2.f74609a
            r3.h(r2)
        L38:
            return
        L39:
            monitor-exit(r2)
            throw r3
    }

    public final synchronized void j(qk.b r2) {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r2, r0)     // Catch: java.lang.Throwable -> L10
            qk.b r0 = r1.f74620m     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            r1.f74620m = r2     // Catch: java.lang.Throwable -> L10
            r1.notifyAll()     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r2 = move-exception
            goto L14
        L12:
            monitor-exit(r1)
            return
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    public final void k() throws java.io.InterruptedIOException {
            r0 = this;
            r0.wait()     // Catch: java.lang.InterruptedException -> L4
            return
        L4:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException
            r0.<init>()
            throw r0
    }
}
