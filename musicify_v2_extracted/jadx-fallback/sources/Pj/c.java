package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c<E> implements Pj.h<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f15499b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f15500c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f15501d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f15502e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f15503f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f15504g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f15505h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f15506j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f15507k = null;
    private volatile /* synthetic */ java.lang.Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15508a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ java.lang.Object bufferEndSegment$volatile;
    private volatile /* synthetic */ java.lang.Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ java.lang.Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ java.lang.Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Pj.j<E>, Nj.W0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f15509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Nj.C1709l<? super java.lang.Boolean> f15510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pj.c<E> f15511c;

        public a(Pj.c r1) {
                r0 = this;
                r0.<init>()
                r0.f15511c = r1
                Uj.y r1 = Pj.g.f15537p
                r0.f15509a = r1
                return
        }

        @Override // Pj.j
        public final java.lang.Object a(p150gi.c r14) {
                r13 = this;
                java.lang.Object r0 = r13.f15509a
                Uj.y r1 = Pj.g.f15537p
                r2 = 1
                if (r0 == r1) goto Ld
                Uj.y r1 = Pj.g.l
                if (r0 == r1) goto Ld
                goto L12d
            Ld:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Pj.c.f15504g
                Pj.c<E> r6 = r13.f15511c
                java.lang.Object r0 = r0.get(r6)
                Pj.m r0 = (Pj.m) r0
            L17:
                boolean r1 = r6.u()
                if (r1 == 0) goto L2d
                Uj.y r0 = Pj.g.l
                r13.f15509a = r0
                java.lang.Throwable r0 = r6.n()
                if (r0 != 0) goto L2a
                r2 = 0
                goto L12d
            L2a:
                int r1 = Uj.x.f22963a
                throw r0
            L2d:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = Pj.c.f15500c
                long r3 = r1.getAndIncrement(r6)
                int r1 = Pj.g.f15524b
                long r7 = (long) r1
                long r9 = r3 / r7
                long r7 = r3 % r7
                int r8 = (int) r7
                long r11 = r0.f22962c
                int r1 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r1 == 0) goto L48
                Pj.m r1 = r6.m(r9, r0)
                if (r1 != 0) goto L49
                goto L17
            L48:
                r1 = r0
            L49:
                r11 = 0
                r7 = r1
                r9 = r3
                java.lang.Object r0 = r6.M(r7, r8, r9, r11)
                Uj.y r7 = Pj.g.f15534m
                if (r0 == r7) goto L132
                Uj.y r9 = Pj.g.f15536o
                if (r0 != r9) goto L65
                long r7 = r6.q()
                int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                if (r0 >= 0) goto L63
                r1.b()
            L63:
                r0 = r1
                goto L17
            L65:
                Uj.y r10 = Pj.g.f15535n
                if (r0 != r10) goto L128
                Pj.c<E> r0 = r13.f15511c
                kotlin.coroutines.Continuation r2 = com.apple.android.music.library3.W.c(r14)
                Nj.l r10 = Bi.e.g(r2)
                r13.f15510b = r10     // Catch: java.lang.Throwable -> L91
                r5 = r13
                r2 = r8
                java.lang.Object r8 = r0.M(r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L91
                if (r8 != r7) goto L82
                r13.c(r1, r2)     // Catch: java.lang.Throwable -> L91
                goto L11d
            L82:
                r7 = 0
                if (r8 != r9) goto L113
                long r8 = r0.q()     // Catch: java.lang.Throwable -> L91
                int r2 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                if (r2 >= 0) goto L94
                r1.b()     // Catch: java.lang.Throwable -> L91
                goto L94
            L91:
                r0 = move-exception
                goto L124
            L94:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Pj.c.f15504g     // Catch: java.lang.Throwable -> L91
                java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L91
                Pj.m r1 = (Pj.m) r1     // Catch: java.lang.Throwable -> L91
            L9c:
                boolean r2 = r0.u()     // Catch: java.lang.Throwable -> L91
                if (r2 == 0) goto Lc1
                Nj.l<? super java.lang.Boolean> r0 = r13.f15510b     // Catch: java.lang.Throwable -> L91
                kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L91
                r13.f15510b = r7     // Catch: java.lang.Throwable -> L91
                Uj.y r1 = Pj.g.l     // Catch: java.lang.Throwable -> L91
                r13.f15509a = r1     // Catch: java.lang.Throwable -> L91
                java.lang.Throwable r1 = r6.n()     // Catch: java.lang.Throwable -> L91
                if (r1 != 0) goto Lb9
                java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L91
                r0.resumeWith(r1)     // Catch: java.lang.Throwable -> L91
                goto L11d
            Lb9:
                ai.q$a r1 = p020ai.r.a(r1)     // Catch: java.lang.Throwable -> L91
                r0.resumeWith(r1)     // Catch: java.lang.Throwable -> L91
                goto L11d
            Lc1:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Pj.c.f15500c     // Catch: java.lang.Throwable -> L91
                long r3 = r2.getAndIncrement(r0)     // Catch: java.lang.Throwable -> L91
                int r2 = Pj.g.f15524b     // Catch: java.lang.Throwable -> L91
                long r8 = (long) r2     // Catch: java.lang.Throwable -> L91
                long r11 = r3 / r8
                long r8 = r3 % r8
                int r2 = (int) r8     // Catch: java.lang.Throwable -> L91
                long r8 = r1.f22962c     // Catch: java.lang.Throwable -> L91
                int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                if (r8 == 0) goto Ldd
                Pj.m r8 = r0.m(r11, r1)     // Catch: java.lang.Throwable -> L91
                if (r8 != 0) goto Ldc
                goto L9c
            Ldc:
                r1 = r8
            Ldd:
                r5 = r13
                java.lang.Object r8 = r0.M(r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L91
                Uj.y r9 = Pj.g.f15534m     // Catch: java.lang.Throwable -> L91
                if (r8 != r9) goto Lea
                r13.c(r1, r2)     // Catch: java.lang.Throwable -> L91
                goto L11d
            Lea:
                Uj.y r2 = Pj.g.f15536o     // Catch: java.lang.Throwable -> L91
                if (r8 != r2) goto Lfa
                long r8 = r0.q()     // Catch: java.lang.Throwable -> L91
                int r2 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                if (r2 >= 0) goto L9c
                r1.b()     // Catch: java.lang.Throwable -> L91
                goto L9c
            Lfa:
                Uj.y r0 = Pj.g.f15535n     // Catch: java.lang.Throwable -> L91
                if (r8 == r0) goto L10b
                r1.b()     // Catch: java.lang.Throwable -> L91
                r13.f15509a = r8     // Catch: java.lang.Throwable -> L91
                r13.f15510b = r7     // Catch: java.lang.Throwable -> L91
                java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L91
            L107:
                r10.E(r0, r7)     // Catch: java.lang.Throwable -> L91
                goto L11d
            L10b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L91
                java.lang.String r1 = "unexpected"
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L91
                throw r0     // Catch: java.lang.Throwable -> L91
            L113:
                r1.b()     // Catch: java.lang.Throwable -> L91
                r13.f15509a = r8     // Catch: java.lang.Throwable -> L91
                r13.f15510b = r7     // Catch: java.lang.Throwable -> L91
                java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L91
                goto L107
            L11d:
                java.lang.Object r0 = r10.r()
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                return r0
            L124:
                r10.A()
                throw r0
            L128:
                r1.b()
                r13.f15509a = r0
            L12d:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                return r0
            L132:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "unreachable"
                r0.<init>(r1)
                throw r0
        }

        @Override // Nj.W0
        public final void c(Uj.v<?> r1, int r2) {
                r0 = this;
                Nj.l<? super java.lang.Boolean> r0 = r0.f15510b
                if (r0 == 0) goto L7
                r0.c(r1, r2)
            L7:
                return
        }

        @Override // Pj.j
        public final E next() {
                r2 = this;
                java.lang.Object r0 = r2.f15509a
                Uj.y r1 = Pj.g.f15537p
                if (r0 == r1) goto L18
                r2.f15509a = r1
                Uj.y r1 = Pj.g.l
                if (r0 == r1) goto Ld
                return r0
            Ld:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15499b
                Pj.c<E> r2 = r2.f15511c
                java.lang.Throwable r2 = r2.o()
                int r0 = Uj.x.f22963a
                throw r2
            L18:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "`hasNext()` has not been invoked"
                r2.<init>(r0)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Nj.W0 {
        @Override // Nj.W0
        public final void c(Uj.v<?> r1, int r2) {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: renamed from: Pj.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0162c extends kotlin.jvm.internal.C5267k implements p308oi.q<Pj.c<?>, Yj.f<?>, java.lang.Object, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Pj.c.C0162c f15512a = null;

        static {
                Pj.c$c r0 = new Pj.c$c
                java.lang.String r4 = "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V"
                r5 = 0
                r1 = 3
                java.lang.Class<Pj.c> r2 = Pj.c.class
                java.lang.String r3 = "registerSelectForReceive"
                r0.<init>(r1, r2, r3, r4, r5)
                Pj.c.C0162c.f15512a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(Pj.c<?> r1, Yj.f<?> r2, java.lang.Object r3) {
                r0 = this;
                Pj.c r1 = (Pj.c) r1
                Yj.f r2 = (Yj.f) r2
                Pj.c.d(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.q<Pj.c<?>, java.lang.Object, java.lang.Object, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Pj.c.d f15513a = null;

        static {
                Pj.c$d r0 = new Pj.c$d
                java.lang.String r4 = "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
                r5 = 0
                r1 = 3
                java.lang.Class<Pj.c> r2 = Pj.c.class
                java.lang.String r3 = "processResultSelectReceive"
                r0.<init>(r1, r2, r3, r4, r5)
                Pj.c.d.f15513a = r0
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Pj.c<?> r1, java.lang.Object r2, java.lang.Object r3) {
                r0 = this;
                Pj.c r1 = (Pj.c) r1
                java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15499b
                r1.getClass()
                Uj.y r0 = Pj.g.l
                if (r3 == r0) goto Lc
                return r3
            Lc:
                java.lang.Throwable r0 = r1.o()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends kotlin.jvm.internal.C5267k implements p308oi.q<Pj.c<?>, Yj.f<?>, java.lang.Object, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Pj.c.e f15514a = null;

        static {
                Pj.c$e r0 = new Pj.c$e
                java.lang.String r4 = "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V"
                r5 = 0
                r1 = 3
                java.lang.Class<Pj.c> r2 = Pj.c.class
                java.lang.String r3 = "registerSelectForReceive"
                r0.<init>(r1, r2, r3, r4, r5)
                Pj.c.e.f15514a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(Pj.c<?> r1, Yj.f<?> r2, java.lang.Object r3) {
                r0 = this;
                Pj.c r1 = (Pj.c) r1
                Yj.f r2 = (Yj.f) r2
                Pj.c.d(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f extends kotlin.jvm.internal.C5267k implements p308oi.q<Pj.c<?>, java.lang.Object, java.lang.Object, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Pj.c.f f15515a = null;

        static {
                Pj.c$f r0 = new Pj.c$f
                java.lang.String r4 = "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
                r5 = 0
                r1 = 3
                java.lang.Class<Pj.c> r2 = Pj.c.class
                java.lang.String r3 = "processResultSelectReceiveCatching"
                r0.<init>(r1, r2, r3, r4, r5)
                Pj.c.f.f15515a = r0
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Pj.c<?> r1, java.lang.Object r2, java.lang.Object r3) {
                r0 = this;
                Pj.c r1 = (Pj.c) r1
                java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15499b
                r1.getClass()
                Uj.y r0 = Pj.g.l
                if (r3 != r0) goto L14
                java.lang.Throwable r0 = r1.n()
                Pj.l$a r3 = new Pj.l$a
                r3.<init>(r0)
            L14:
                Pj.l r0 = new Pj.l
                r0.<init>(r3)
                return r0
        }
    }

    static {
            java.lang.String r0 = "sendersAndCloseStatus$volatile"
            java.lang.Class<Pj.c> r1 = Pj.c.class
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            Pj.c.f15499b = r0
            java.lang.String r0 = "receivers$volatile"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            Pj.c.f15500c = r0
            java.lang.String r0 = "bufferEnd$volatile"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            Pj.c.f15501d = r0
            java.lang.String r0 = "completedExpandBuffersAndPauseFlag$volatile"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            Pj.c.f15502e = r0
            java.lang.String r0 = "sendSegment$volatile"
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Pj.c.f15503f = r0
            java.lang.String r0 = "receiveSegment$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Pj.c.f15504g = r0
            java.lang.String r0 = "bufferEndSegment$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Pj.c.f15505h = r0
            java.lang.String r0 = "_closeCause$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Pj.c.f15506j = r0
            java.lang.String r0 = "closeHandler$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Pj.c.f15507k = r0
            return
    }

    public c(int r9) {
            r8 = this;
            r8.<init>()
            r8.f15508a = r9
            if (r9 < 0) goto L46
            Pj.m<java.lang.Object> r0 = Pj.g.f15523a
            if (r9 == 0) goto L18
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r9 == r0) goto L12
            long r0 = (long) r9
            goto L1a
        L12:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L1a
        L18:
            r0 = 0
        L1a:
            r8.bufferEnd$volatile = r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = Pj.c.f15501d
            long r0 = r9.get(r8)
            r8.completedExpandBuffersAndPauseFlag$volatile = r0
            Pj.m r2 = new Pj.m
            r7 = 3
            r3 = 0
            r5 = 0
            r6 = r8
            r2.<init>(r3, r5, r6, r7)
            r6.sendSegment$volatile = r2
            r6.receiveSegment$volatile = r2
            boolean r8 = r6.w()
            if (r8 == 0) goto L3f
            Pj.m<java.lang.Object> r2 = Pj.g.f15523a
            java.lang.String r8 = "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>"
            kotlin.jvm.internal.l.e(r2, r8)
        L3f:
            r6.bufferEndSegment$volatile = r2
            Uj.y r8 = Pj.g.f15540s
            r6._closeCause$volatile = r8
            return
        L46:
            java.lang.String r8 = "Invalid channel capacity: "
            java.lang.String r0 = ", should be >=0"
            java.lang.String r8 = J3.C1358q.d(r9, r8, r0)
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
    }

    public static java.lang.Object C(Pj.c r13, p150gi.c r14) {
            boolean r0 = r14 instanceof Pj.d
            if (r0 == 0) goto L14
            r0 = r14
            Pj.d r0 = (Pj.d) r0
            int r1 = r0.f15518c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f15518c = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            Pj.d r0 = new Pj.d
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f15516a
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f15518c
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            p020ai.r.b(r14)
            Pj.l r14 = (Pj.l) r14
            java.lang.Object r13 = r14.f15546a
            return r13
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            p020ai.r.b(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = Pj.c.f15504g
            java.lang.Object r14 = r14.get(r13)
            Pj.m r14 = (Pj.m) r14
        L40:
            boolean r1 = r13.u()
            if (r1 == 0) goto L50
            java.lang.Throwable r13 = r13.n()
            Pj.l$a r14 = new Pj.l$a
            r14.<init>(r13)
            return r14
        L50:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = Pj.c.f15500c
            long r4 = r1.getAndIncrement(r13)
            int r1 = Pj.g.f15524b
            long r7 = (long) r1
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.f22962c
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 == 0) goto L6d
            Pj.m r1 = r13.m(r9, r14)
            if (r1 != 0) goto L6b
            goto L40
        L6b:
            r8 = r1
            goto L6e
        L6d:
            r8 = r14
        L6e:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = r7.M(r8, r9, r10, r12)
            r1 = r7
            Uj.y r14 = Pj.g.f15534m
            if (r13 == r14) goto La0
            Uj.y r14 = Pj.g.f15536o
            if (r13 != r14) goto L8d
            long r13 = r1.q()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L8a
            r8.b()
        L8a:
            r13 = r1
            r14 = r8
            goto L40
        L8d:
            Uj.y r14 = Pj.g.f15535n
            if (r13 != r14) goto L9c
            r6.f15518c = r2
            r2 = r8
            java.lang.Object r13 = r1.E(r2, r3, r4, r6)
            if (r13 != r0) goto L9b
            return r0
        L9b:
            return r13
        L9c:
            r8.b()
            return r13
        La0:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
    }

    public static final Pj.m b(Pj.c r12, long r13, Pj.m r15) {
            r12.getClass()
            Pj.m<java.lang.Object> r0 = Pj.g.f15523a
            Pj.f r0 = Pj.f.f15522a
        L7:
            java.lang.Object r1 = Uj.C2503b.a(r15, r13, r0)
            boolean r2 = Uj.w.c(r1)
            if (r2 != 0) goto L4d
            Uj.v r2 = Uj.w.a(r1)
        L15:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = Pj.c.f15503f
            java.lang.Object r4 = r3.get(r12)
            Uj.v r4 = (Uj.v) r4
            long r5 = r4.f22962c
            long r7 = r2.f22962c
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L26
            goto L4d
        L26:
            boolean r5 = r2.j()
            if (r5 != 0) goto L2d
            goto L7
        L2d:
            boolean r5 = r3.compareAndSet(r12, r4, r2)
            if (r5 == 0) goto L3d
            boolean r0 = r4.f()
            if (r0 == 0) goto L4d
            r4.e()
            goto L4d
        L3d:
            java.lang.Object r5 = r3.get(r12)
            if (r5 == r4) goto L2d
            boolean r3 = r2.f()
            if (r3 == 0) goto L15
            r2.e()
            goto L15
        L4d:
            boolean r0 = Uj.w.c(r1)
            r2 = 0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = Pj.c.f15500c
            if (r0 == 0) goto L6b
            r12.J()
            int r13 = Pj.g.f15524b
            long r13 = (long) r13
            long r0 = r15.f22962c
            long r0 = r0 * r13
            long r12 = r3.get(r12)
            int r12 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r12 >= 0) goto Lab
            r15.b()
            return r2
        L6b:
            Uj.v r15 = Uj.w.a(r1)
            Pj.m r15 = (Pj.m) r15
            long r0 = r15.f22962c
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 <= 0) goto Lae
            int r13 = Pj.g.f15524b
            long r13 = (long) r13
            long r13 = r13 * r0
        L7b:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = Pj.c.f15499b
            long r6 = r4.get(r12)
            r8 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r8 = r8 & r6
            int r5 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r5 < 0) goto L8d
            r5 = r12
            goto L9c
        L8d:
            r5 = 60
            long r10 = r6 >> r5
            int r10 = (int) r10
            long r10 = (long) r10
            long r10 = r10 << r5
            long r8 = r8 + r10
            r5 = r12
            boolean r12 = r4.compareAndSet(r5, r6, r8)
            if (r12 == 0) goto Lac
        L9c:
            int r12 = Pj.g.f15524b
            long r12 = (long) r12
            long r0 = r0 * r12
            long r12 = r3.get(r5)
            int r12 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r12 >= 0) goto Lab
            r15.b()
        Lab:
            return r2
        Lac:
            r12 = r5
            goto L7b
        Lae:
            return r15
    }

    public static final void c(Pj.c r0, java.lang.Object r1, Nj.C1709l r2) {
            r0.getClass()
            java.lang.Throwable r0 = r0.p()
            ai.q$a r0 = p020ai.r.a(r0)
            r2.resumeWith(r0)
            return
    }

    public static final void d(Pj.c r9, Yj.f r10) {
            r9.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Pj.c.f15504g
            java.lang.Object r0 = r0.get(r9)
            Pj.m r0 = (Pj.m) r0
        Lb:
            boolean r1 = r9.u()
            if (r1 == 0) goto L17
            Uj.y r9 = Pj.g.l
            r10.b(r9)
            return
        L17:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = Pj.c.f15500c
            long r5 = r1.getAndIncrement(r9)
            int r1 = Pj.g.f15524b
            long r1 = (long) r1
            long r3 = r5 / r1
            long r1 = r5 % r1
            int r1 = (int) r1
            long r7 = r0.f22962c
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L37
            Pj.m r2 = r9.m(r3, r0)
            if (r2 != 0) goto L32
            goto Lb
        L32:
            r3 = r2
            r7 = r10
            r4 = r1
            r2 = r9
            goto L3b
        L37:
            r3 = r0
            r2 = r9
            r7 = r10
            r4 = r1
        L3b:
            java.lang.Object r9 = r2.M(r3, r4, r5, r7)
            r0 = r3
            Uj.y r10 = Pj.g.f15534m
            if (r9 != r10) goto L53
            boolean r9 = r7 instanceof Nj.W0
            if (r9 == 0) goto L4c
            r10 = r7
            Nj.W0 r10 = (Nj.W0) r10
            goto L4d
        L4c:
            r10 = 0
        L4d:
            if (r10 == 0) goto L52
            r10.c(r0, r4)
        L52:
            return
        L53:
            Uj.y r10 = Pj.g.f15536o
            if (r9 != r10) goto L65
            long r9 = r2.q()
            int r9 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r9 >= 0) goto L62
            r0.b()
        L62:
            r9 = r2
            r10 = r7
            goto Lb
        L65:
            Uj.y r10 = Pj.g.f15535n
            if (r9 == r10) goto L70
            r0.b()
            r7.b(r9)
            return
        L70:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "unexpected"
            r9.<init>(r10)
            throw r9
    }

    public static final int f(Pj.c r4, Pj.m r5, int r6, java.lang.Object r7, long r8, java.lang.Object r10, boolean r11) {
            r4.getClass()
            r5.n(r6, r7)
            if (r11 == 0) goto Ld
            int r4 = r4.N(r5, r6, r7, r8, r10, r11)
            return r4
        Ld:
            java.lang.Object r0 = r5.l(r6)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L30
            boolean r0 = r4.g(r8)
            if (r0 == 0) goto L24
            Uj.y r0 = Pj.g.f15526d
            boolean r0 = r5.k(r2, r6, r0)
            if (r0 == 0) goto L56
            return r1
        L24:
            if (r10 != 0) goto L28
            r4 = 3
            return r4
        L28:
            boolean r0 = r5.k(r2, r6, r10)
            if (r0 == 0) goto L56
            r4 = 2
            return r4
        L30:
            boolean r3 = r0 instanceof Nj.W0
            if (r3 == 0) goto L56
            r5.n(r6, r2)
            boolean r4 = r4.K(r0, r7)
            if (r4 == 0) goto L44
            Uj.y r4 = Pj.g.f15531i
            r5.o(r6, r4)
            r4 = 0
            return r4
        L44:
            Uj.y r4 = Pj.g.f15533k
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r5.f15549f
            int r8 = r6 * 2
            int r8 = r8 + r1
            java.lang.Object r7 = r7.getAndSet(r8, r4)
            if (r7 == r4) goto L54
            r5.m(r6, r1)
        L54:
            r4 = 5
            return r4
        L56:
            int r4 = r4.N(r5, r6, r7, r8, r10, r11)
            return r4
    }

    public static void r(Pj.c r7) {
            r7.getClass()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15502e
            r1 = 1
            long r1 = r0.addAndGet(r7, r1)
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r1 = r1 & r3
            r5 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L1e
        L14:
            long r1 = r0.get(r7)
            long r1 = r1 & r3
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L1e
            goto L14
        L1e:
            return
    }

    @Override // Pj.v
    public final Yj.c A() {
            r5 = this;
            Yj.c r0 = new Yj.c
            Pj.c$e r1 = Pj.c.e.f15514a
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>"
            kotlin.jvm.internal.l.e(r1, r2)
            r2 = 3
            kotlin.jvm.internal.J.d(r2, r1)
            Pj.c$f r3 = Pj.c.f.f15515a
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r3, r4)
            kotlin.jvm.internal.J.d(r2, r3)
            r2 = 0
            r0.<init>(r5, r1, r3, r2)
            return r0
    }

    @Override // Pj.v
    public final java.lang.Object B() {
            r11 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15500c
            long r1 = r0.get(r11)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = Pj.c.f15499b
            long r3 = r3.get(r11)
            r5 = 1
            boolean r5 = r11.t(r3, r5)
            if (r5 == 0) goto L1d
            java.lang.Throwable r11 = r11.n()
            Pj.l$a r0 = new Pj.l$a
            r0.<init>(r11)
            return r0
        L1d:
            r5 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r3 = r3 & r5
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            Pj.l$b r2 = Pj.l.f15545b
            if (r1 < 0) goto L2a
            return r2
        L2a:
            Uj.y r8 = Pj.g.f15533k
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Pj.c.f15504g
            java.lang.Object r1 = r1.get(r11)
            Pj.m r1 = (Pj.m) r1
        L34:
            boolean r3 = r11.u()
            if (r3 == 0) goto L44
            java.lang.Throwable r11 = r11.n()
            Pj.l$a r0 = new Pj.l$a
            r0.<init>(r11)
            return r0
        L44:
            long r6 = r0.getAndIncrement(r11)
            int r3 = Pj.g.f15524b
            long r3 = (long) r3
            long r9 = r6 / r3
            long r3 = r6 % r3
            int r5 = (int) r3
            long r3 = r1.f22962c
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 == 0) goto L60
            Pj.m r3 = r11.m(r9, r1)
            if (r3 != 0) goto L5d
            goto L34
        L5d:
            r4 = r3
        L5e:
            r3 = r11
            goto L62
        L60:
            r4 = r1
            goto L5e
        L62:
            java.lang.Object r11 = r3.M(r4, r5, r6, r8)
            r1 = r4
            Uj.y r4 = Pj.g.f15534m
            if (r11 != r4) goto L7f
            boolean r11 = r8 instanceof Nj.W0
            if (r11 == 0) goto L72
            Nj.W0 r8 = (Nj.W0) r8
            goto L73
        L72:
            r8 = 0
        L73:
            if (r8 == 0) goto L78
            r8.c(r1, r5)
        L78:
            r3.O(r6)
            r1.i()
            return r2
        L7f:
            Uj.y r4 = Pj.g.f15536o
            if (r11 != r4) goto L90
            long r4 = r3.q()
            int r11 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r11 >= 0) goto L8e
            r1.b()
        L8e:
            r11 = r3
            goto L34
        L90:
            Uj.y r0 = Pj.g.f15535n
            if (r11 == r0) goto L98
            r1.b()
            return r11
        L98:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            r11.<init>(r0)
            throw r11
    }

    @Override // Pj.w
    public final void D(Pj.r.b r5) {
            r4 = this;
        L0:
            r0 = 0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Pj.c.f15507k
            boolean r0 = r1.compareAndSet(r4, r0, r5)
            if (r0 == 0) goto La
            return
        La:
            java.lang.Object r0 = r1.get(r4)
            if (r0 == 0) goto L0
        L10:
            java.lang.Object r0 = r1.get(r4)
            Uj.y r2 = Pj.g.f15538q
            if (r0 != r2) goto L2f
            Uj.y r3 = Pj.g.f15539r
        L1a:
            boolean r0 = r1.compareAndSet(r4, r2, r3)
            if (r0 == 0) goto L28
            java.lang.Throwable r4 = r4.n()
            r5.invoke(r4)
            return
        L28:
            java.lang.Object r0 = r1.get(r4)
            if (r0 == r2) goto L1a
            goto L10
        L2f:
            Uj.y r4 = Pj.g.f15539r
            if (r0 != r4) goto L3b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Another handler was already registered and successfully invoked"
            r4.<init>(r5)
            throw r4
        L3b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "Another handler is already registered: "
            r5.<init>(r1)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public final java.lang.Object E(Pj.m r9, int r10, long r11, p150gi.c r13) {
            r8 = this;
            boolean r0 = r13 instanceof Pj.e
            if (r0 == 0) goto L13
            r0 = r13
            Pj.e r0 = (Pj.e) r0
            int r1 = r0.f15521c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15521c = r1
            goto L18
        L13:
            Pj.e r0 = new Pj.e
            r0.<init>(r8, r13)
        L18:
            java.lang.Object r13 = r0.f15519a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15521c
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            p020ai.r.b(r13)
            goto Lf1
        L28:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L30:
            p020ai.r.b(r13)
            r0.f15521c = r3
            kotlin.coroutines.Continuation r13 = com.apple.android.music.library3.W.c(r0)
            Nj.l r13 = Bi.e.g(r13)
            Pj.u r7 = new Pj.u     // Catch: java.lang.Throwable -> L64
            r7.<init>(r13)     // Catch: java.lang.Throwable -> L64
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r8 = r2.M(r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L64
            Uj.y r9 = Pj.g.f15534m     // Catch: java.lang.Throwable -> L64
            if (r8 != r9) goto L53
            r7.c(r3, r4)     // Catch: java.lang.Throwable -> L64
            goto Le8
        L53:
            Uj.y r9 = Pj.g.f15536o     // Catch: java.lang.Throwable -> L64
            r10 = 0
            if (r8 != r9) goto Ldf
            long r8 = r2.q()     // Catch: java.lang.Throwable -> L64
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 >= 0) goto L68
            r3.b()     // Catch: java.lang.Throwable -> L64
            goto L68
        L64:
            r0 = move-exception
            r8 = r0
            goto Lf6
        L68:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = Pj.c.f15504g     // Catch: java.lang.Throwable -> L64
            java.lang.Object r8 = r8.get(r2)     // Catch: java.lang.Throwable -> L64
            Pj.m r8 = (Pj.m) r8     // Catch: java.lang.Throwable -> L64
        L70:
            boolean r9 = r2.u()     // Catch: java.lang.Throwable -> L64
            if (r9 == 0) goto L89
            java.lang.Throwable r8 = r2.n()     // Catch: java.lang.Throwable -> L64
            Pj.l$a r9 = new Pj.l$a     // Catch: java.lang.Throwable -> L64
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L64
            Pj.l r8 = new Pj.l     // Catch: java.lang.Throwable -> L64
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L64
            r13.resumeWith(r8)     // Catch: java.lang.Throwable -> L64
            goto Le8
        L89:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = Pj.c.f15500c     // Catch: java.lang.Throwable -> L64
            long r5 = r9.getAndIncrement(r2)     // Catch: java.lang.Throwable -> L64
            int r9 = Pj.g.f15524b     // Catch: java.lang.Throwable -> L64
            long r11 = (long) r9     // Catch: java.lang.Throwable -> L64
            long r3 = r5 / r11
            long r11 = r5 % r11
            int r9 = (int) r11     // Catch: java.lang.Throwable -> L64
            long r11 = r8.f22962c     // Catch: java.lang.Throwable -> L64
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 == 0) goto La7
            Pj.m r11 = r2.m(r3, r8)     // Catch: java.lang.Throwable -> L64
            if (r11 != 0) goto La4
            goto L70
        La4:
            r3 = r11
        La5:
            r4 = r9
            goto La9
        La7:
            r3 = r8
            goto La5
        La9:
            java.lang.Object r8 = r2.M(r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L64
            r11 = r3
            Uj.y r9 = Pj.g.f15534m     // Catch: java.lang.Throwable -> L64
            if (r8 != r9) goto Lb6
            r7.c(r11, r4)     // Catch: java.lang.Throwable -> L64
            goto Le8
        Lb6:
            Uj.y r9 = Pj.g.f15536o     // Catch: java.lang.Throwable -> L64
            if (r8 != r9) goto Lc7
            long r8 = r2.q()     // Catch: java.lang.Throwable -> L64
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 >= 0) goto Lc5
            r11.b()     // Catch: java.lang.Throwable -> L64
        Lc5:
            r8 = r11
            goto L70
        Lc7:
            Uj.y r9 = Pj.g.f15535n     // Catch: java.lang.Throwable -> L64
            if (r8 == r9) goto Ld7
            r11.b()     // Catch: java.lang.Throwable -> L64
            Pj.l r9 = new Pj.l     // Catch: java.lang.Throwable -> L64
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L64
        Ld3:
            r13.E(r9, r10)     // Catch: java.lang.Throwable -> L64
            goto Le8
        Ld7:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L64
            java.lang.String r9 = "unexpected"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L64
            throw r8     // Catch: java.lang.Throwable -> L64
        Ldf:
            r3.b()     // Catch: java.lang.Throwable -> L64
            Pj.l r9 = new Pj.l     // Catch: java.lang.Throwable -> L64
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L64
            goto Ld3
        Le8:
            java.lang.Object r13 = r13.r()
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r13 != r1) goto Lf1
            return r1
        Lf1:
            Pj.l r13 = (Pj.l) r13
            java.lang.Object r8 = r13.f15546a
            return r8
        Lf6:
            r13.A()
            throw r8
    }

    @Override // Pj.v
    public final java.lang.Object F(kotlin.coroutines.Continuation<? super E> r13) {
            r12 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Pj.c.f15504g
            java.lang.Object r1 = r0.get(r12)
            Pj.m r1 = (Pj.m) r1
        L8:
            boolean r2 = r12.u()
            if (r2 != 0) goto Lff
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Pj.c.f15500c
            long r6 = r2.getAndIncrement(r12)
            int r3 = Pj.g.f15524b
            long r3 = (long) r3
            long r8 = r6 / r3
            long r3 = r6 % r3
            int r5 = (int) r3
            long r3 = r1.f22962c
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 == 0) goto L2b
            Pj.m r3 = r12.m(r8, r1)
            if (r3 != 0) goto L29
            goto L8
        L29:
            r4 = r3
            goto L2c
        L2b:
            r4 = r1
        L2c:
            r8 = 0
            r3 = r12
            java.lang.Object r12 = r3.M(r4, r5, r6, r8)
            Uj.y r1 = Pj.g.f15534m
            java.lang.String r11 = "unexpected"
            if (r12 == r1) goto Lf9
            Uj.y r9 = Pj.g.f15536o
            if (r12 != r9) goto L4a
            long r1 = r3.q()
            int r12 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r12 >= 0) goto L47
            r4.b()
        L47:
            r12 = r3
            r1 = r4
            goto L8
        L4a:
            Uj.y r8 = Pj.g.f15535n
            if (r12 != r8) goto Lf5
            kotlin.coroutines.Continuation r12 = com.apple.android.music.library3.W.c(r13)
            Nj.l r8 = Bi.e.g(r12)
            java.lang.Object r12 = r3.M(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L70
            if (r12 != r1) goto L61
            r8.c(r4, r5)     // Catch: java.lang.Throwable -> L70
            goto Lea
        L61:
            r13 = 0
            if (r12 != r9) goto Le6
            long r9 = r3.q()     // Catch: java.lang.Throwable -> L70
            int r12 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r12 >= 0) goto L74
            r4.b()     // Catch: java.lang.Throwable -> L70
            goto L74
        L70:
            r0 = move-exception
        L71:
            r12 = r0
            goto Lf1
        L74:
            java.lang.Object r12 = r0.get(r3)     // Catch: java.lang.Throwable -> L70
            Pj.m r12 = (Pj.m) r12     // Catch: java.lang.Throwable -> L70
        L7a:
            boolean r0 = r3.u()     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L8d
            java.lang.Throwable r12 = r3.o()     // Catch: java.lang.Throwable -> L70
            ai.q$a r12 = p020ai.r.a(r12)     // Catch: java.lang.Throwable -> L70
            r8.resumeWith(r12)     // Catch: java.lang.Throwable -> L70
            goto Lea
        L8d:
            r10 = r8
            long r8 = r2.getAndIncrement(r3)     // Catch: java.lang.Throwable -> Le3
            int r0 = Pj.g.f15524b     // Catch: java.lang.Throwable -> Le3
            long r0 = (long) r0     // Catch: java.lang.Throwable -> Le3
            long r4 = r8 / r0
            long r0 = r8 % r0
            int r7 = (int) r0     // Catch: java.lang.Throwable -> Le3
            long r0 = r12.f22962c     // Catch: java.lang.Throwable -> Le3
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto Laf
            Pj.m r0 = r3.m(r4, r12)     // Catch: java.lang.Throwable -> Lab
            if (r0 != 0) goto La8
            r8 = r10
            goto L7a
        La8:
            r6 = r0
        La9:
            r5 = r3
            goto Lb1
        Lab:
            r0 = move-exception
            r12 = r0
            r8 = r10
            goto Lf1
        Laf:
            r6 = r12
            goto La9
        Lb1:
            java.lang.Object r12 = r5.M(r6, r7, r8, r10)     // Catch: java.lang.Throwable -> Le3
            r3 = r5
            r0 = r6
            r4 = r8
            r8 = r10
            Uj.y r1 = Pj.g.f15534m     // Catch: java.lang.Throwable -> L70
            if (r12 != r1) goto Lc1
            r8.c(r0, r7)     // Catch: java.lang.Throwable -> L70
            goto Lea
        Lc1:
            Uj.y r1 = Pj.g.f15536o     // Catch: java.lang.Throwable -> L70
            if (r12 != r1) goto Ld2
            long r6 = r3.q()     // Catch: java.lang.Throwable -> L70
            int r12 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r12 >= 0) goto Ld0
            r0.b()     // Catch: java.lang.Throwable -> L70
        Ld0:
            r12 = r0
            goto L7a
        Ld2:
            Uj.y r1 = Pj.g.f15535n     // Catch: java.lang.Throwable -> L70
            if (r12 == r1) goto Ldd
            r0.b()     // Catch: java.lang.Throwable -> L70
        Ld9:
            r8.E(r12, r13)     // Catch: java.lang.Throwable -> L70
            goto Lea
        Ldd:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L70
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L70
            throw r12     // Catch: java.lang.Throwable -> L70
        Le3:
            r0 = move-exception
            r8 = r10
            goto L71
        Le6:
            r4.b()     // Catch: java.lang.Throwable -> L70
            goto Ld9
        Lea:
            java.lang.Object r12 = r8.r()
            fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
            return r12
        Lf1:
            r8.A()
            throw r12
        Lf5:
            r4.b()
            return r12
        Lf9:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r11)
            throw r12
        Lff:
            r3 = r12
            java.lang.Throwable r12 = r3.o()
            int r13 = Uj.x.f22963a
            throw r12
    }

    public final void G(Nj.W0 r3, boolean r4) {
            r2 = this;
            boolean r0 = r3 instanceof Pj.c.b
            r1 = 0
            if (r0 != 0) goto L83
            boolean r0 = r3 instanceof Nj.InterfaceC1705j
            if (r0 == 0) goto L1e
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            if (r4 == 0) goto L12
            java.lang.Throwable r2 = r2.o()
            goto L16
        L12:
            java.lang.Throwable r2 = r2.p()
        L16:
            ai.q$a r2 = p020ai.r.a(r2)
            r3.resumeWith(r2)
            return
        L1e:
            boolean r4 = r3 instanceof Pj.u
            if (r4 == 0) goto L38
            Pj.u r3 = (Pj.u) r3
            Nj.l<Pj.l<? extends E>> r3 = r3.f15559a
            java.lang.Throwable r2 = r2.n()
            Pj.l$a r4 = new Pj.l$a
            r4.<init>(r2)
            Pj.l r2 = new Pj.l
            r2.<init>(r4)
            r3.resumeWith(r2)
            return
        L38:
            boolean r4 = r3 instanceof Pj.c.a
            if (r4 == 0) goto L5f
            Pj.c$a r3 = (Pj.c.a) r3
            Nj.l<? super java.lang.Boolean> r2 = r3.f15510b
            kotlin.jvm.internal.l.d(r2)
            r3.f15510b = r1
            Uj.y r4 = Pj.g.l
            r3.f15509a = r4
            Pj.c<E> r3 = r3.f15511c
            java.lang.Throwable r3 = r3.n()
            if (r3 != 0) goto L57
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.resumeWith(r3)
            return
        L57:
            ai.q$a r3 = p020ai.r.a(r3)
            r2.resumeWith(r3)
            return
        L5f:
            boolean r4 = r3 instanceof Yj.f
            if (r4 == 0) goto L6b
            Yj.f r3 = (Yj.f) r3
            Uj.y r4 = Pj.g.l
            r3.d(r2, r4)
            return
        L6b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected waiter: "
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L83:
            Pj.c$b r3 = (Pj.c.b) r3
            r3.getClass()
            throw r1
    }

    @Override // Pj.w
    public final boolean H(java.lang.Throwable r2) {
            r1 = this;
            r0 = 0
            boolean r1 = r1.h(r2, r0)
            return r1
    }

    @Override // Pj.w
    public java.lang.Object I(E r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
            r23 = this;
            r0 = r23
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = Pj.c.f15503f
            java.lang.Object r1 = r8.get(r0)
            Pj.m r1 = (Pj.m) r1
        La:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = Pj.c.f15499b
            long r2 = r9.getAndIncrement(r0)
            r10 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r2 & r10
            r12 = 0
            boolean r7 = r0.t(r2, r12)
            int r13 = Pj.g.f15524b
            long r2 = (long) r13
            long r14 = r4 / r2
            long r2 = r4 % r2
            int r2 = (int) r2
            r16 = r10
            long r10 = r1.f22962c
            int r3 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r3 == 0) goto L3e
            Pj.m r3 = b(r0, r14, r1)
            if (r3 != 0) goto L3d
            if (r7 == 0) goto La
            java.lang.Object r0 = r23.z(r24, r25)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L174
            return r0
        L3d:
            r1 = r3
        L3e:
            r6 = 0
            r3 = r24
            int r6 = f(r0, r1, r2, r3, r4, r6, r7)
            if (r6 == 0) goto L171
            r10 = 1
            if (r6 == r10) goto L174
            r11 = 2
            if (r6 == r11) goto L161
            java.util.concurrent.atomic.AtomicLongFieldUpdater r14 = Pj.c.f15500c
            r15 = 5
            r3 = 4
            r7 = 3
            if (r6 == r7) goto L71
            if (r6 == r3) goto L5d
            if (r6 == r15) goto L59
            goto La
        L59:
            r1.b()
            goto La
        L5d:
            long r2 = r14.get(r0)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L68
            r1.b()
        L68:
            java.lang.Object r0 = r23.z(r24, r25)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L174
            return r0
        L71:
            kotlin.coroutines.Continuation r6 = com.apple.android.music.library3.W.c(r25)
            Nj.l r6 = Bi.e.g(r6)
            r18 = r7
            r7 = 0
            r12 = r3
            r3 = r24
            int r7 = f(r0, r1, r2, r3, r4, r6, r7)     // Catch: java.lang.Throwable -> Lda
            if (r7 == 0) goto L149
            if (r7 == r10) goto L146
            if (r7 == r11) goto L141
            if (r7 == r12) goto L132
            java.lang.String r13 = "unexpected"
            if (r7 != r15) goto L12b
            r1.b()     // Catch: java.lang.Throwable -> Lda
            java.lang.Object r1 = r8.get(r0)     // Catch: java.lang.Throwable -> Lda
            Pj.m r1 = (Pj.m) r1     // Catch: java.lang.Throwable -> Lda
        L98:
            long r4 = r9.getAndIncrement(r0)     // Catch: java.lang.Throwable -> Lda
            long r7 = r4 & r16
            r2 = 0
            boolean r4 = r0.t(r4, r2)     // Catch: java.lang.Throwable -> Lda
            int r5 = Pj.g.f15524b     // Catch: java.lang.Throwable -> Lda
            r25 = r13
            long r12 = (long) r5     // Catch: java.lang.Throwable -> Lda
            r19 = r12
            long r11 = r7 / r19
            long r2 = r7 % r19
            int r2 = (int) r2     // Catch: java.lang.Throwable -> Lda
            r19 = r14
            long r13 = r1.f22962c     // Catch: java.lang.Throwable -> Lda
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 == 0) goto Ld0
            Pj.m r11 = b(r0, r11, r1)     // Catch: java.lang.Throwable -> Lda
            if (r11 != 0) goto Lcf
            if (r4 == 0) goto Lc6
            r12 = r24
            c(r0, r12, r6)     // Catch: java.lang.Throwable -> Lda
            goto L14f
        Lc6:
            r12 = r24
            r13 = r25
            r14 = r19
            r11 = 2
            r12 = 4
            goto L98
        Lcf:
            r1 = r11
        Ld0:
            r3 = r24
            r13 = 0
            r21 = r7
            r7 = r4
            r8 = r5
            r4 = r21
            goto Ldd
        Lda:
            r0 = move-exception
            goto L15d
        Ldd:
            int r11 = f(r0, r1, r2, r3, r4, r6, r7)     // Catch: java.lang.Throwable -> Lda
            if (r11 == 0) goto L125
            if (r11 == r10) goto L11f
            r12 = 2
            if (r11 == r12) goto L114
            r14 = 3
            if (r11 == r14) goto L10c
            r2 = 4
            if (r11 == r2) goto Lfb
            if (r11 == r15) goto Lf1
            goto Lf4
        Lf1:
            r1.b()     // Catch: java.lang.Throwable -> Lda
        Lf4:
            r13 = r25
            r11 = r12
            r14 = r19
            r12 = r2
            goto L98
        Lfb:
            r2 = r19
            long r7 = r2.get(r0)     // Catch: java.lang.Throwable -> Lda
            int r2 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r2 >= 0) goto L108
            r1.b()     // Catch: java.lang.Throwable -> Lda
        L108:
            c(r0, r3, r6)     // Catch: java.lang.Throwable -> Lda
            goto L14f
        L10c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lda
            r1 = r25
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lda
            throw r0     // Catch: java.lang.Throwable -> Lda
        L114:
            if (r7 == 0) goto L11a
            r1.i()     // Catch: java.lang.Throwable -> Lda
            goto L108
        L11a:
            int r2 = r2 + r8
            r6.c(r1, r2)     // Catch: java.lang.Throwable -> Lda
            goto L14f
        L11f:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lda
        L121:
            r6.resumeWith(r0)     // Catch: java.lang.Throwable -> Lda
            goto L14f
        L125:
            r1.b()     // Catch: java.lang.Throwable -> Lda
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lda
            goto L121
        L12b:
            r1 = r13
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lda
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lda
            throw r0     // Catch: java.lang.Throwable -> Lda
        L132:
            r3 = r24
            r2 = r14
            long r7 = r2.get(r0)     // Catch: java.lang.Throwable -> Lda
            int r2 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r2 >= 0) goto L108
            r1.b()     // Catch: java.lang.Throwable -> Lda
            goto L108
        L141:
            int r2 = r2 + r13
            r6.c(r1, r2)     // Catch: java.lang.Throwable -> Lda
            goto L14f
        L146:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lda
            goto L121
        L149:
            r1.b()     // Catch: java.lang.Throwable -> Lda
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lda
            goto L121
        L14f:
            java.lang.Object r0 = r6.r()
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L158
            goto L15a
        L158:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L15a:
            if (r0 != r1) goto L174
            return r0
        L15d:
            r6.A()
            throw r0
        L161:
            r3 = r24
            if (r7 == 0) goto L174
            r1.i()
            java.lang.Object r0 = r23.z(r24, r25)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L174
            return r0
        L171:
            r1.b()
        L174:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // Pj.w
    public final boolean J() {
            r3 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15499b
            long r0 = r0.get(r3)
            r2 = 0
            boolean r3 = r3.t(r0, r2)
            return r3
    }

    public final boolean K(java.lang.Object r2, E r3) {
            r1 = this;
            boolean r0 = r2 instanceof Yj.f
            if (r0 == 0) goto Lb
            Yj.f r2 = (Yj.f) r2
            boolean r1 = r2.d(r1, r3)
            return r1
        Lb:
            boolean r1 = r2 instanceof Pj.u
            r0 = 0
            if (r1 == 0) goto L23
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>"
            kotlin.jvm.internal.l.e(r2, r1)
            Pj.u r2 = (Pj.u) r2
            Nj.l<Pj.l<? extends E>> r1 = r2.f15559a
            Pj.l r2 = new Pj.l
            r2.<init>(r3)
            boolean r1 = Pj.g.a(r1, r2, r0)
            return r1
        L23:
            boolean r1 = r2 instanceof Pj.c.a
            if (r1 == 0) goto L43
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>"
            kotlin.jvm.internal.l.e(r2, r1)
            Pj.c$a r2 = (Pj.c.a) r2
            Nj.l<? super java.lang.Boolean> r1 = r2.f15510b
            kotlin.jvm.internal.l.d(r1)
            r2.f15510b = r0
            r2.f15509a = r3
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            Pj.c<E> r2 = r2.f15511c
            r2.getClass()
            boolean r1 = Pj.g.a(r1, r3, r0)
            return r1
        L43:
            boolean r1 = r2 instanceof Nj.InterfaceC1705j
            if (r1 == 0) goto L53
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>"
            kotlin.jvm.internal.l.e(r2, r1)
            Nj.j r2 = (Nj.InterfaceC1705j) r2
            boolean r1 = Pj.g.a(r2, r3, r0)
            return r1
        L53:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected receiver type: "
            r3.<init>(r0)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public final boolean L(java.lang.Object r3, Pj.m<E> r4, int r5) {
            r2 = this;
            boolean r0 = r3 instanceof Nj.InterfaceC1705j
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>"
            kotlin.jvm.internal.l.e(r3, r2)
            Nj.j r3 = (Nj.InterfaceC1705j) r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            boolean r2 = Pj.g.a(r3, r2, r1)
            return r2
        L13:
            boolean r0 = r3 instanceof Yj.f
            if (r0 == 0) goto L60
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
            kotlin.jvm.internal.l.e(r3, r0)
            Yj.d r3 = (Yj.d) r3
            kotlin.Unit r0 = kotlin.Unit.f62964a
            int r2 = r3.j(r2, r0)
            r3 = 1
            if (r2 == 0) goto L50
            if (r2 == r3) goto L4d
            r0 = 2
            if (r2 == r0) goto L4a
            r0 = 3
            if (r2 != r0) goto L32
            Yj.h r2 = Yj.h.ALREADY_SELECTED
            goto L52
        L32:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unexpected internal result: "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L4a:
            Yj.h r2 = Yj.h.CANCELLED
            goto L52
        L4d:
            Yj.h r2 = Yj.h.REREGISTER
            goto L52
        L50:
            Yj.h r2 = Yj.h.SUCCESSFUL
        L52:
            Yj.h r0 = Yj.h.REREGISTER
            if (r2 != r0) goto L59
            r4.n(r5, r1)
        L59:
            Yj.h r4 = Yj.h.SUCCESSFUL
            if (r2 != r4) goto L5e
            return r3
        L5e:
            r2 = 0
            return r2
        L60:
            boolean r2 = r3 instanceof Pj.c.b
            if (r2 == 0) goto L6f
            Pj.c$b r3 = (Pj.c.b) r3
            r3.getClass()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            Pj.g.a(r1, r2, r1)
            throw r1
        L6f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unexpected waiter: "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public final java.lang.Object M(Pj.m<E> r9, int r10, long r11, java.lang.Object r13) {
            r8 = this;
            java.lang.Object r0 = r9.l(r10)
            r1 = 0
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r9.f15549f
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = Pj.c.f15499b
            if (r0 != 0) goto L2a
            long r6 = r5.get(r8)
            long r6 = r6 & r3
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 < 0) goto L43
            if (r13 != 0) goto L1e
            Uj.y r8 = Pj.g.f15535n
            return r8
        L1e:
            boolean r0 = r9.k(r0, r10, r13)
            if (r0 == 0) goto L43
            r8.l()
            Uj.y r8 = Pj.g.f15534m
            return r8
        L2a:
            Uj.y r6 = Pj.g.f15526d
            if (r0 != r6) goto L43
            Uj.y r6 = Pj.g.f15531i
            boolean r0 = r9.k(r0, r10, r6)
            if (r0 == 0) goto L43
            r8.l()
            int r8 = r10 * 2
            java.lang.Object r8 = r2.get(r8)
            r9.n(r10, r1)
            return r8
        L43:
            java.lang.Object r0 = r9.l(r10)
            if (r0 == 0) goto Lb9
            Uj.y r6 = Pj.g.f15527e
            if (r0 != r6) goto L4e
            goto Lb9
        L4e:
            Uj.y r6 = Pj.g.f15526d
            if (r0 != r6) goto L67
            Uj.y r6 = Pj.g.f15531i
            boolean r0 = r9.k(r0, r10, r6)
            if (r0 == 0) goto L43
            r8.l()
            int r8 = r10 * 2
            java.lang.Object r8 = r2.get(r8)
            r9.n(r10, r1)
            return r8
        L67:
            Uj.y r6 = Pj.g.f15532j
            if (r0 != r6) goto L6e
            Uj.y r8 = Pj.g.f15536o
            return r8
        L6e:
            Uj.y r7 = Pj.g.f15530h
            if (r0 != r7) goto L75
            Uj.y r8 = Pj.g.f15536o
            return r8
        L75:
            Uj.y r7 = Pj.g.l
            if (r0 != r7) goto L7f
            r8.l()
            Uj.y r8 = Pj.g.f15536o
            return r8
        L7f:
            Uj.y r7 = Pj.g.f15529g
            if (r0 == r7) goto L43
            Uj.y r7 = Pj.g.f15528f
            boolean r7 = r9.k(r0, r10, r7)
            if (r7 == 0) goto L43
            boolean r11 = r0 instanceof Pj.x
            if (r11 == 0) goto L93
            Pj.x r0 = (Pj.x) r0
            Nj.W0 r0 = r0.f15560a
        L93:
            boolean r12 = r8.L(r0, r9, r10)
            if (r12 == 0) goto Lab
            Uj.y r11 = Pj.g.f15531i
            r9.o(r10, r11)
            r8.l()
            int r8 = r10 * 2
            java.lang.Object r8 = r2.get(r8)
            r9.n(r10, r1)
            return r8
        Lab:
            r9.o(r10, r6)
            r9.i()
            if (r11 == 0) goto Lb6
            r8.l()
        Lb6:
            Uj.y r8 = Pj.g.f15536o
            return r8
        Lb9:
            long r6 = r5.get(r8)
            long r6 = r6 & r3
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 >= 0) goto Ld0
            Uj.y r6 = Pj.g.f15530h
            boolean r0 = r9.k(r0, r10, r6)
            if (r0 == 0) goto L43
            r8.l()
            Uj.y r8 = Pj.g.f15536o
            return r8
        Ld0:
            if (r13 != 0) goto Ld5
            Uj.y r8 = Pj.g.f15535n
            return r8
        Ld5:
            boolean r0 = r9.k(r0, r10, r13)
            if (r0 == 0) goto L43
            r8.l()
            Uj.y r8 = Pj.g.f15534m
            return r8
    }

    public final int N(Pj.m<E> r6, int r7, E r8, long r9, java.lang.Object r11, boolean r12) {
            r5 = this;
        L0:
            java.lang.Object r0 = r6.l(r7)
            r1 = 1
            r2 = 4
            r3 = 0
            if (r0 != 0) goto L34
            boolean r0 = r5.g(r9)
            if (r0 == 0) goto L1a
            if (r12 != 0) goto L1a
            Uj.y r0 = Pj.g.f15526d
            boolean r0 = r6.k(r3, r7, r0)
            if (r0 == 0) goto L0
            goto L40
        L1a:
            if (r12 == 0) goto L28
            Uj.y r0 = Pj.g.f15532j
            boolean r0 = r6.k(r3, r7, r0)
            if (r0 == 0) goto L0
            r6.i()
            return r2
        L28:
            if (r11 != 0) goto L2c
            r5 = 3
            return r5
        L2c:
            boolean r0 = r6.k(r3, r7, r11)
            if (r0 == 0) goto L0
            r5 = 2
            return r5
        L34:
            Uj.y r4 = Pj.g.f15527e
            if (r0 != r4) goto L41
            Uj.y r2 = Pj.g.f15526d
            boolean r0 = r6.k(r0, r7, r2)
            if (r0 == 0) goto L0
        L40:
            return r1
        L41:
            Uj.y r9 = Pj.g.f15533k
            r10 = 5
            if (r0 != r9) goto L4a
            r6.n(r7, r3)
            return r10
        L4a:
            Uj.y r11 = Pj.g.f15530h
            if (r0 != r11) goto L52
            r6.n(r7, r3)
            return r10
        L52:
            Uj.y r11 = Pj.g.l
            if (r0 != r11) goto L5d
            r6.n(r7, r3)
            r5.J()
            return r2
        L5d:
            r6.n(r7, r3)
            boolean r11 = r0 instanceof Pj.x
            if (r11 == 0) goto L68
            Pj.x r0 = (Pj.x) r0
            Nj.W0 r0 = r0.f15560a
        L68:
            boolean r5 = r5.K(r0, r8)
            if (r5 == 0) goto L75
            Uj.y r5 = Pj.g.f15531i
            r6.o(r7, r5)
            r5 = 0
            return r5
        L75:
            java.util.concurrent.atomic.AtomicReferenceArray r5 = r6.f15549f
            int r8 = r7 * 2
            int r8 = r8 + r1
            java.lang.Object r5 = r5.getAndSet(r8, r9)
            if (r5 == r9) goto L83
            r6.m(r7, r1)
        L83:
            return r10
    }

    public final void O(long r19) {
            r18 = this;
            r1 = r18
            boolean r0 = r1.w()
            if (r0 == 0) goto La
            goto L78
        La:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = Pj.c.f15501d
            long r2 = r6.get(r1)
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 <= 0) goto L8b
            int r0 = Pj.g.f15525c
            r7 = 0
            r2 = r7
        L18:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = Pj.c.f15502e
            r8 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            if (r2 >= r0) goto L3a
            long r4 = r6.get(r1)
            long r10 = r3.get(r1)
            long r8 = r8 & r10
            int r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r3 != 0) goto L37
            long r8 = r6.get(r1)
            int r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r3 != 0) goto L37
            goto L78
        L37:
            int r2 = r2 + 1
            goto L18
        L3a:
            r0 = r3
        L3b:
            long r2 = r0.get(r1)
            long r4 = r2 & r8
            r10 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r4 = r4 + r10
            boolean r2 = r0.compareAndSet(r1, r2, r4)
            if (r2 == 0) goto L88
        L4a:
            long r2 = r6.get(r1)
            r4 = r2
            long r2 = r0.get(r1)
            long r12 = r2 & r8
            long r14 = r2 & r10
            r16 = 0
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto L5f
            r14 = 1
            goto L60
        L5f:
            r14 = r7
        L60:
            int r15 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r15 != 0) goto L7c
            long r15 = r6.get(r1)
            int r4 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r4 != 0) goto L7c
        L6c:
            long r2 = r0.get(r1)
            long r4 = r2 & r8
            boolean r2 = r0.compareAndSet(r1, r2, r4)
            if (r2 == 0) goto L79
        L78:
            return
        L79:
            r1 = r18
            goto L6c
        L7c:
            if (r14 != 0) goto L85
            long r4 = r10 + r12
            r1 = r18
            r0.compareAndSet(r1, r2, r4)
        L85:
            r1 = r18
            goto L4a
        L88:
            r1 = r18
            goto L3b
        L8b:
            r1 = r18
            goto La
    }

    @Override // Pj.v
    public final void a(java.util.concurrent.CancellationException r2) {
            r1 = this;
            if (r2 != 0) goto L9
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Channel was cancelled"
            r2.<init>(r0)
        L9:
            r0 = 1
            r1.h(r2, r0)
            return
    }

    @Override // Pj.w
    public java.lang.Object e(E r16) {
            r15 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = Pj.c.f15499b
            long r1 = r8.get(r15)
            r9 = 0
            boolean r3 = r15.t(r1, r9)
            r10 = 1
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r3 == 0) goto L15
            r1 = r9
            goto L1b
        L15:
            long r1 = r1 & r11
            boolean r1 = r15.g(r1)
            r1 = r1 ^ r10
        L1b:
            Pj.l$b r13 = Pj.l.f15545b
            if (r1 == 0) goto L20
            return r13
        L20:
            Uj.y r6 = Pj.g.f15532j
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Pj.c.f15503f
            java.lang.Object r1 = r1.get(r15)
            Pj.m r1 = (Pj.m) r1
        L2a:
            long r2 = r8.getAndIncrement(r15)
            long r4 = r2 & r11
            boolean r7 = r15.t(r2, r9)
            int r14 = Pj.g.f15524b
            long r2 = (long) r14
            long r11 = r4 / r2
            long r2 = r4 % r2
            int r2 = (int) r2
            long r9 = r1.f22962c
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto L5d
            Pj.m r3 = b(r15, r11, r1)
            if (r3 != 0) goto L5c
            if (r7 == 0) goto L54
            java.lang.Throwable r0 = r15.p()
            Pj.l$a r1 = new Pj.l$a
            r1.<init>(r0)
            return r1
        L54:
            r9 = 0
            r10 = 1
        L56:
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            goto L2a
        L5c:
            r1 = r3
        L5d:
            r0 = r15
            r3 = r16
            int r9 = f(r0, r1, r2, r3, r4, r6, r7)
            if (r9 == 0) goto Lbf
            r3 = 1
            if (r9 == r3) goto Lbc
            r10 = 2
            if (r9 == r10) goto L9b
            r2 = 3
            if (r9 == r2) goto L93
            r2 = 4
            if (r9 == r2) goto L7c
            r2 = 5
            if (r9 == r2) goto L76
            goto L79
        L76:
            r1.b()
        L79:
            r10 = r3
            r9 = 0
            goto L56
        L7c:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Pj.c.f15500c
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L89
            r1.b()
        L89:
            java.lang.Throwable r0 = r15.p()
            Pj.l$a r1 = new Pj.l$a
            r1.<init>(r0)
            return r1
        L93:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            r0.<init>(r1)
            throw r0
        L9b:
            if (r7 == 0) goto Laa
            r1.i()
            java.lang.Throwable r0 = r15.p()
            Pj.l$a r1 = new Pj.l$a
            r1.<init>(r0)
            return r1
        Laa:
            boolean r0 = r6 instanceof Nj.W0
            if (r0 == 0) goto Lb1
            Nj.W0 r6 = (Nj.W0) r6
            goto Lb2
        Lb1:
            r6 = 0
        Lb2:
            if (r6 == 0) goto Lb8
            int r2 = r2 + r14
            r6.c(r1, r2)
        Lb8:
            r1.i()
            return r13
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lbf:
            r1.b()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final boolean g(long r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15501d
            long r0 = r0.get(r4)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L1b
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15500c
            long r0 = r0.get(r4)
            int r4 = r4.f15508a
            long r2 = (long) r4
            long r0 = r0 + r2
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 >= 0) goto L19
            goto L1b
        L19:
            r4 = 0
            return r4
        L1b:
            r4 = 1
            return r4
    }

    public final boolean h(java.lang.Throwable r13, boolean r14) {
            r12 = this;
            r0 = 60
            r1 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = Pj.c.f15499b
            r9 = 1
            if (r14 == 0) goto L26
        Lc:
            long r5 = r3.get(r12)
            long r7 = r5 >> r0
            int r4 = (int) r7
            if (r4 != 0) goto L26
            long r7 = r5 & r1
            Pj.m<java.lang.Object> r4 = Pj.g.f15523a
            long r10 = (long) r9
            long r10 = r10 << r0
            long r7 = r7 + r10
            r4 = r12
            boolean r12 = r3.compareAndSet(r4, r5, r7)
            if (r12 == 0) goto L24
            goto L27
        L24:
            r12 = r4
            goto Lc
        L26:
            r4 = r12
        L27:
            Uj.y r12 = Pj.g.f15540s
        L29:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Pj.c.f15506j
            boolean r6 = r5.compareAndSet(r4, r12, r13)
            if (r6 == 0) goto L33
            r10 = r9
            goto L3b
        L33:
            java.lang.Object r5 = r5.get(r4)
            if (r5 == r12) goto L29
            r12 = 0
            r10 = r12
        L3b:
            r11 = 3
            if (r14 == 0) goto L4e
        L3e:
            long r5 = r3.get(r4)
            long r12 = r5 & r1
            long r7 = (long) r11
            long r7 = r7 << r0
            long r7 = r7 + r12
            boolean r12 = r3.compareAndSet(r4, r5, r7)
            if (r12 == 0) goto L3e
            goto L6b
        L4e:
            long r5 = r3.get(r4)
            long r12 = r5 >> r0
            int r12 = (int) r12
            if (r12 == 0) goto L60
            if (r12 == r9) goto L5a
            goto L6b
        L5a:
            long r12 = r5 & r1
            long r7 = (long) r11
        L5d:
            long r7 = r7 << r0
            long r7 = r7 + r12
            goto L65
        L60:
            long r12 = r5 & r1
            r14 = 2
            long r7 = (long) r14
            goto L5d
        L65:
            boolean r12 = r3.compareAndSet(r4, r5, r7)
            if (r12 == 0) goto L4e
        L6b:
            r4.J()
            if (r10 == 0) goto L9a
        L70:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = Pj.c.f15507k
            java.lang.Object r13 = r12.get(r4)
            if (r13 != 0) goto L7b
            Uj.y r14 = Pj.g.f15538q
            goto L7d
        L7b:
            Uj.y r14 = Pj.g.f15539r
        L7d:
            boolean r0 = r12.compareAndSet(r4, r13, r14)
            if (r0 == 0) goto L93
            if (r13 != 0) goto L86
            goto L9a
        L86:
            kotlin.jvm.internal.J.d(r9, r13)
            oi.l r13 = (p308oi.l) r13
            java.lang.Throwable r12 = r4.n()
            r13.invoke(r12)
            return r10
        L93:
            java.lang.Object r0 = r12.get(r4)
            if (r0 == r13) goto L7d
            goto L70
        L9a:
            return r10
    }

    public final Pj.m<E> i(long r13) {
            r12 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Pj.c.f15505h
            java.lang.Object r0 = r0.get(r12)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Pj.c.f15503f
            java.lang.Object r1 = r1.get(r12)
            Pj.m r1 = (Pj.m) r1
            long r2 = r1.f22962c
            r4 = r0
            Pj.m r4 = (Pj.m) r4
            long r4 = r4.f22962c
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L1a
            r0 = r1
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Pj.c.f15504g
            java.lang.Object r1 = r1.get(r12)
            Pj.m r1 = (Pj.m) r1
            long r2 = r1.f22962c
            r4 = r0
            Pj.m r4 = (Pj.m) r4
            long r4 = r4.f22962c
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L2e
            r0 = r1
        L2e:
            Uj.c r0 = (Uj.AbstractC2504c) r0
        L30:
            r0.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.AbstractC2504c.f22921a
            java.lang.Object r1 = r1.get(r0)
            Uj.y r2 = Uj.C2503b.f22920a
            r3 = 0
            if (r1 != r2) goto L3f
            goto L4b
        L3f:
            Uj.c r1 = (Uj.AbstractC2504c) r1
            if (r1 != 0) goto L131
        L43:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.AbstractC2504c.f22921a
            boolean r4 = r1.compareAndSet(r0, r3, r2)
            if (r4 == 0) goto L129
        L4b:
            Pj.m r0 = (Pj.m) r0
            boolean r1 = r12.v()
            r2 = -1
            r4 = 1
            if (r1 == 0) goto La3
            r1 = r0
        L56:
            int r5 = Pj.g.f15524b
            int r5 = r5 - r4
        L59:
            r6 = -1
            if (r2 >= r5) goto L8f
            int r8 = Pj.g.f15524b
            long r8 = (long) r8
            long r10 = r1.f22962c
            long r10 = r10 * r8
            long r8 = (long) r5
            long r10 = r10 + r8
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = Pj.c.f15500c
            long r8 = r8.get(r12)
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 >= 0) goto L71
        L6f:
            r10 = r6
            goto L9c
        L71:
            java.lang.Object r8 = r1.l(r5)
            if (r8 == 0) goto L81
            Uj.y r9 = Pj.g.f15527e
            if (r8 != r9) goto L7c
            goto L81
        L7c:
            Uj.y r9 = Pj.g.f15526d
            if (r8 != r9) goto L8c
            goto L9c
        L81:
            Uj.y r9 = Pj.g.l
            boolean r8 = r1.k(r8, r5, r9)
            if (r8 == 0) goto L71
            r1.i()
        L8c:
            int r5 = r5 + (-1)
            goto L59
        L8f:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Uj.AbstractC2504c.f22922b
            java.lang.Object r1 = r5.get(r1)
            Uj.c r1 = (Uj.AbstractC2504c) r1
            Pj.m r1 = (Pj.m) r1
            if (r1 != 0) goto L56
            goto L6f
        L9c:
            int r1 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r1 == 0) goto La3
            r12.k(r10)
        La3:
            r1 = r0
        La4:
            if (r1 == 0) goto L107
            int r5 = Pj.g.f15524b
            int r5 = r5 - r4
        La9:
            if (r2 >= r5) goto Lfc
            int r6 = Pj.g.f15524b
            long r6 = (long) r6
            long r8 = r1.f22962c
            long r8 = r8 * r6
            long r6 = (long) r5
            long r8 = r8 + r6
            int r6 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r6 < 0) goto L107
        Lb7:
            java.lang.Object r6 = r1.l(r5)
            if (r6 == 0) goto Lee
            Uj.y r7 = Pj.g.f15527e
            if (r6 != r7) goto Lc2
            goto Lee
        Lc2:
            boolean r7 = r6 instanceof Pj.x
            if (r7 == 0) goto Lda
            Uj.y r7 = Pj.g.l
            boolean r7 = r1.k(r6, r5, r7)
            if (r7 == 0) goto Lb7
            Pj.x r6 = (Pj.x) r6
            Nj.W0 r6 = r6.f15560a
            java.lang.Object r3 = Uj.i.a(r3, r6)
            r1.m(r5, r4)
            goto Lf9
        Lda:
            boolean r7 = r6 instanceof Nj.W0
            if (r7 == 0) goto Lf9
            Uj.y r7 = Pj.g.l
            boolean r7 = r1.k(r6, r5, r7)
            if (r7 == 0) goto Lb7
            java.lang.Object r3 = Uj.i.a(r3, r6)
            r1.m(r5, r4)
            goto Lf9
        Lee:
            Uj.y r7 = Pj.g.l
            boolean r6 = r1.k(r6, r5, r7)
            if (r6 == 0) goto Lb7
            r1.i()
        Lf9:
            int r5 = r5 + (-1)
            goto La9
        Lfc:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Uj.AbstractC2504c.f22922b
            java.lang.Object r1 = r5.get(r1)
            Uj.c r1 = (Uj.AbstractC2504c) r1
            Pj.m r1 = (Pj.m) r1
            goto La4
        L107:
            if (r3 == 0) goto L128
            boolean r13 = r3 instanceof java.util.ArrayList
            if (r13 != 0) goto L113
            Nj.W0 r3 = (Nj.W0) r3
            r12.G(r3, r4)
            return r0
        L113:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r13 = r3.size()
            int r13 = r13 - r4
        L11a:
            if (r2 >= r13) goto L128
            java.lang.Object r14 = r3.get(r13)
            Nj.W0 r14 = (Nj.W0) r14
            r12.G(r14, r4)
            int r13 = r13 + (-1)
            goto L11a
        L128:
            return r0
        L129:
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L43
            goto L30
        L131:
            r0 = r1
            goto L30
    }

    @Override // Pj.v
    public final Pj.j<E> iterator() {
            r1 = this;
            Pj.c$a r0 = new Pj.c$a
            r0.<init>(r1)
            return r0
    }

    public final void k(long r10) {
            r9 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Pj.c.f15504g
            java.lang.Object r0 = r0.get(r9)
            Pj.m r0 = (Pj.m) r0
        L8:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = Pj.c.f15500c
            long r3 = r1.get(r9)
            int r2 = r9.f15508a
            long r5 = (long) r2
            long r5 = r5 + r3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Pj.c.f15501d
            long r7 = r2.get(r9)
            long r5 = java.lang.Math.max(r5, r7)
            int r2 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r2 >= 0) goto L21
            return
        L21:
            r5 = 1
            long r5 = r5 + r3
            r2 = r9
            boolean r9 = r1.compareAndSet(r2, r3, r5)
            if (r9 == 0) goto L5f
            int r9 = Pj.g.f15524b
            long r5 = (long) r9
            long r7 = r3 / r5
            long r5 = r3 % r5
            int r9 = (int) r5
            long r5 = r0.f22962c
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 == 0) goto L41
            Pj.m r1 = r2.m(r7, r0)
            if (r1 != 0) goto L40
            goto L5f
        L40:
            r0 = r1
        L41:
            r7 = 0
            r5 = r3
            r4 = r9
            r3 = r0
            java.lang.Object r9 = r2.M(r3, r4, r5, r7)
            Uj.y r0 = Pj.g.f15536o
            if (r9 != r0) goto L59
            long r0 = r2.q()
            int r9 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r9 >= 0) goto L5c
            r3.b()
            goto L5c
        L59:
            r3.b()
        L5c:
            r9 = r2
            r0 = r3
            goto L8
        L5f:
            r9 = r2
            goto L8
    }

    public final void l() {
            r15 = this;
            boolean r0 = r15.w()
            if (r0 == 0) goto L7
            return
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = Pj.c.f15505h
            java.lang.Object r0 = r6.get(r15)
            Pj.m r0 = (Pj.m) r0
            r7 = r0
        L10:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15501d
            long r8 = r0.getAndIncrement(r15)
            int r0 = Pj.g.f15524b
            long r2 = (long) r0
            long r2 = r8 / r2
            long r4 = r15.q()
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r0 > 0) goto L36
            long r4 = r7.f22962c
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L32
            Uj.c r0 = r7.c()
            if (r0 == 0) goto L32
            r15.x(r2, r7)
        L32:
            r(r15)
            return
        L36:
            long r4 = r7.f22962c
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto Ld3
            Pj.f r0 = Pj.f.f15522a
        L3e:
            java.lang.Object r4 = Uj.C2503b.a(r7, r2, r0)
            boolean r5 = Uj.w.c(r4)
            if (r5 != 0) goto L82
            Uj.v r5 = Uj.w.a(r4)
        L4c:
            java.lang.Object r10 = r6.get(r15)
            Uj.v r10 = (Uj.v) r10
            long r11 = r10.f22962c
            long r13 = r5.f22962c
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 < 0) goto L5b
            goto L82
        L5b:
            boolean r11 = r5.j()
            if (r11 != 0) goto L62
            goto L3e
        L62:
            boolean r11 = r6.compareAndSet(r15, r10, r5)
            if (r11 == 0) goto L72
            boolean r0 = r10.f()
            if (r0 == 0) goto L82
            r10.e()
            goto L82
        L72:
            java.lang.Object r11 = r6.get(r15)
            if (r11 == r10) goto L62
            boolean r10 = r5.f()
            if (r10 == 0) goto L4c
            r5.e()
            goto L4c
        L82:
            boolean r0 = Uj.w.c(r4)
            r10 = 0
            if (r0 == 0) goto L93
            r15.J()
            r15.x(r2, r7)
            r(r15)
            goto Lce
        L93:
            Uj.v r0 = Uj.w.a(r4)
            Pj.m r0 = (Pj.m) r0
            long r4 = r0.f22962c
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 <= 0) goto Lcd
            r2 = 1
            long r2 = r2 + r8
            int r0 = Pj.g.f15524b
            long r11 = (long) r0
            long r4 = r4 * r11
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15501d
            r1 = r15
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto Lc9
            long r4 = r4 - r8
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15502e
            long r2 = r0.addAndGet(r15, r4)
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r2 = r2 & r4
            r11 = 0
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 == 0) goto Lce
        Lbf:
            long r2 = r0.get(r15)
            long r2 = r2 & r4
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 == 0) goto Lce
            goto Lbf
        Lc9:
            r(r15)
            goto Lce
        Lcd:
            r10 = r0
        Lce:
            if (r10 != 0) goto Ld2
            goto L10
        Ld2:
            r7 = r10
        Ld3:
            int r0 = Pj.g.f15524b
            long r2 = (long) r0
            long r2 = r8 % r2
            int r0 = (int) r2
            java.lang.Object r2 = r7.l(r0)
            boolean r3 = r2 instanceof Nj.W0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = Pj.c.f15500c
            if (r3 == 0) goto L109
            long r10 = r4.get(r15)
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 < 0) goto L109
            Uj.y r3 = Pj.g.f15529g
            boolean r3 = r7.k(r2, r0, r3)
            if (r3 == 0) goto L109
            boolean r2 = r15.L(r2, r7, r0)
            if (r2 == 0) goto L100
            Uj.y r2 = Pj.g.f15526d
            r7.o(r0, r2)
            goto L18e
        L100:
            Uj.y r2 = Pj.g.f15532j
            r7.o(r0, r2)
            r7.i()
            goto L14a
        L109:
            java.lang.Object r2 = r7.l(r0)
            boolean r3 = r2 instanceof Nj.W0
            if (r3 == 0) goto L146
            long r10 = r4.get(r15)
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 >= 0) goto L129
            Pj.x r3 = new Pj.x
            r5 = r2
            Nj.W0 r5 = (Nj.W0) r5
            r3.<init>(r5)
            boolean r2 = r7.k(r2, r0, r3)
            if (r2 == 0) goto L109
            goto L18e
        L129:
            Uj.y r3 = Pj.g.f15529g
            boolean r3 = r7.k(r2, r0, r3)
            if (r3 == 0) goto L109
            boolean r2 = r15.L(r2, r7, r0)
            if (r2 == 0) goto L13d
            Uj.y r2 = Pj.g.f15526d
            r7.o(r0, r2)
            goto L18e
        L13d:
            Uj.y r2 = Pj.g.f15532j
            r7.o(r0, r2)
            r7.i()
            goto L14a
        L146:
            Uj.y r3 = Pj.g.f15532j
            if (r2 != r3) goto L14f
        L14a:
            r(r15)
            goto L10
        L14f:
            if (r2 != 0) goto L15a
            Uj.y r3 = Pj.g.f15527e
            boolean r2 = r7.k(r2, r0, r3)
            if (r2 == 0) goto L109
            goto L18e
        L15a:
            Uj.y r3 = Pj.g.f15526d
            if (r2 != r3) goto L15f
            goto L18e
        L15f:
            Uj.y r3 = Pj.g.f15530h
            if (r2 == r3) goto L18e
            Uj.y r3 = Pj.g.f15531i
            if (r2 == r3) goto L18e
            Uj.y r3 = Pj.g.f15533k
            if (r2 != r3) goto L16c
            goto L18e
        L16c:
            Uj.y r3 = Pj.g.l
            if (r2 != r3) goto L171
            goto L18e
        L171:
            Uj.y r3 = Pj.g.f15528f
            if (r2 != r3) goto L176
            goto L109
        L176:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unexpected cell state: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L18e:
            r(r15)
            return
    }

    public final Pj.m<E> m(long r12, Pj.m<E> r14) {
            r11 = this;
            Pj.m<java.lang.Object> r0 = Pj.g.f15523a
            Pj.f r0 = Pj.f.f15522a
        L4:
            java.lang.Object r1 = Uj.C2503b.a(r14, r12, r0)
            boolean r2 = Uj.w.c(r1)
            if (r2 != 0) goto L4a
            Uj.v r2 = Uj.w.a(r1)
        L12:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = Pj.c.f15504g
            java.lang.Object r4 = r3.get(r11)
            Uj.v r4 = (Uj.v) r4
            long r5 = r4.f22962c
            long r7 = r2.f22962c
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L23
            goto L4a
        L23:
            boolean r5 = r2.j()
            if (r5 != 0) goto L2a
            goto L4
        L2a:
            boolean r5 = r3.compareAndSet(r11, r4, r2)
            if (r5 == 0) goto L3a
            boolean r0 = r4.f()
            if (r0 == 0) goto L4a
            r4.e()
            goto L4a
        L3a:
            java.lang.Object r5 = r3.get(r11)
            if (r5 == r4) goto L2a
            boolean r3 = r2.f()
            if (r3 == 0) goto L12
            r2.e()
            goto L12
        L4a:
            boolean r0 = Uj.w.c(r1)
            r2 = 0
            if (r0 == 0) goto L66
            r11.J()
            int r12 = Pj.g.f15524b
            long r12 = (long) r12
            long r0 = r14.f22962c
            long r0 = r0 * r12
            long r11 = r11.q()
            int r11 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r11 >= 0) goto Le1
            r14.b()
            return r2
        L66:
            Uj.v r14 = Uj.w.a(r1)
            Pj.m r14 = (Pj.m) r14
            boolean r0 = r11.w()
            long r3 = r14.f22962c
            if (r0 != 0) goto Lb6
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15501d
            long r0 = r0.get(r11)
            int r5 = Pj.g.f15524b
            long r5 = (long) r5
            long r0 = r0 / r5
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 > 0) goto Lb6
        L82:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Pj.c.f15505h
            java.lang.Object r1 = r0.get(r11)
            Uj.v r1 = (Uj.v) r1
            long r5 = r1.f22962c
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lb6
            boolean r5 = r14.j()
            if (r5 == 0) goto Lb6
        L96:
            boolean r5 = r0.compareAndSet(r11, r1, r14)
            if (r5 == 0) goto La6
            boolean r0 = r1.f()
            if (r0 == 0) goto Lb6
            r1.e()
            goto Lb6
        La6:
            java.lang.Object r5 = r0.get(r11)
            if (r5 == r1) goto L96
            boolean r0 = r14.f()
            if (r0 == 0) goto L82
            r14.e()
            goto L82
        Lb6:
            int r12 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r12 <= 0) goto Le4
            int r12 = Pj.g.f15524b
            long r12 = (long) r12
            long r9 = r3 * r12
        Lbf:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = Pj.c.f15500c
            long r7 = r5.get(r11)
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 < 0) goto Lcb
            r6 = r11
            goto Ld2
        Lcb:
            r6 = r11
            boolean r11 = r5.compareAndSet(r6, r7, r9)
            if (r11 == 0) goto Le2
        Ld2:
            int r11 = Pj.g.f15524b
            long r11 = (long) r11
            long r3 = r3 * r11
            long r11 = r6.q()
            int r11 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r11 >= 0) goto Le1
            r14.b()
        Le1:
            return r2
        Le2:
            r11 = r6
            goto Lbf
        Le4:
            return r14
    }

    public final java.lang.Throwable n() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Pj.c.f15506j
            java.lang.Object r1 = r0.get(r1)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            return r1
    }

    public final java.lang.Throwable o() {
            r1 = this;
            java.lang.Throwable r1 = r1.n()
            if (r1 != 0) goto Ld
            Pj.o r1 = new Pj.o
            java.lang.String r0 = "Channel was closed"
            r1.<init>(r0)
        Ld:
            return r1
    }

    public final java.lang.Throwable p() {
            r1 = this;
            java.lang.Throwable r1 = r1.n()
            if (r1 != 0) goto Ld
            Pj.p r1 = new Pj.p
            java.lang.String r0 = "Channel was closed"
            r1.<init>(r0)
        Ld:
            return r1
    }

    public final long q() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15499b
            long r0 = r0.get(r4)
            r2 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r0 = r0 & r2
            return r0
    }

    @Override // Pj.v
    public final java.lang.Object s(Rj.n.a r1) {
            r0 = this;
            java.lang.Object r0 = C(r0, r1)
            return r0
    }

    public final boolean t(long r15, boolean r17) {
            r14 = this;
            r0 = 60
            long r0 = r15 >> r0
            int r0 = (int) r0
            r1 = 0
            if (r0 == 0) goto L16f
            r2 = 1
            if (r0 == r2) goto L16f
            r3 = 2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = Pj.c.f15500c
            r5 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r0 == r3) goto Le0
            r3 = 3
            if (r0 != r3) goto Ld0
            long r5 = r5 & r15
            Pj.m r0 = r14.i(r5)
            r3 = 0
            r5 = r3
        L1f:
            int r6 = Pj.g.f15524b
            int r6 = r6 - r2
        L22:
            r7 = -1
            if (r7 >= r6) goto La2
            int r8 = Pj.g.f15524b
            long r8 = (long) r8
            long r10 = r0.f22962c
            long r10 = r10 * r8
            long r8 = (long) r6
            long r10 = r10 + r8
        L2d:
            java.lang.Object r8 = r0.l(r6)
            Uj.y r9 = Pj.g.f15531i
            if (r8 == r9) goto Lae
            Uj.y r9 = Pj.g.f15526d
            if (r8 != r9) goto L50
            long r12 = r4.get(r14)
            int r9 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r9 < 0) goto Lae
            Uj.y r9 = Pj.g.l
            boolean r8 = r0.k(r8, r6, r9)
            if (r8 == 0) goto L2d
            r0.n(r6, r3)
            r0.i()
            goto L9f
        L50:
            Uj.y r9 = Pj.g.f15527e
            if (r8 == r9) goto L94
            if (r8 != 0) goto L57
            goto L94
        L57:
            boolean r9 = r8 instanceof Nj.W0
            if (r9 != 0) goto L6c
            boolean r9 = r8 instanceof Pj.x
            if (r9 == 0) goto L60
            goto L6c
        L60:
            Uj.y r9 = Pj.g.f15529g
            if (r8 == r9) goto Lae
            Uj.y r12 = Pj.g.f15528f
            if (r8 != r12) goto L69
            goto Lae
        L69:
            if (r8 == r9) goto L2d
            goto L9f
        L6c:
            long r12 = r4.get(r14)
            int r9 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r9 < 0) goto Lae
            boolean r9 = r8 instanceof Pj.x
            if (r9 == 0) goto L7e
            r9 = r8
            Pj.x r9 = (Pj.x) r9
            Nj.W0 r9 = r9.f15560a
            goto L81
        L7e:
            r9 = r8
            Nj.W0 r9 = (Nj.W0) r9
        L81:
            Uj.y r12 = Pj.g.l
            boolean r8 = r0.k(r8, r6, r12)
            if (r8 == 0) goto L2d
            java.lang.Object r5 = Uj.i.a(r5, r9)
            r0.n(r6, r3)
            r0.i()
            goto L9f
        L94:
            Uj.y r9 = Pj.g.l
            boolean r8 = r0.k(r8, r6, r9)
            if (r8 == 0) goto L2d
            r0.i()
        L9f:
            int r6 = r6 + (-1)
            goto L22
        La2:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = Uj.AbstractC2504c.f22922b
            java.lang.Object r0 = r6.get(r0)
            Uj.c r0 = (Uj.AbstractC2504c) r0
            Pj.m r0 = (Pj.m) r0
            if (r0 != 0) goto L1f
        Lae:
            if (r5 == 0) goto L16e
            boolean r0 = r5 instanceof java.util.ArrayList
            if (r0 != 0) goto Lbb
            Nj.W0 r5 = (Nj.W0) r5
            r14.G(r5, r1)
            goto L16e
        Lbb:
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r0 = r5.size()
            int r0 = r0 - r2
        Lc2:
            if (r7 >= r0) goto L16e
            java.lang.Object r3 = r5.get(r0)
            Nj.W0 r3 = (Nj.W0) r3
            r14.G(r3, r1)
            int r0 = r0 + (-1)
            goto Lc2
        Ld0:
            java.lang.String r14 = "unexpected close status: "
            java.lang.String r14 = F9.c.a(r0, r14)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r14 = r14.toString()
            r0.<init>(r14)
            throw r0
        Le0:
            long r5 = r5 & r15
            r14.i(r5)
            if (r17 == 0) goto L16e
        Le6:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Pj.c.f15504g
            java.lang.Object r3 = r0.get(r14)
            Pj.m r3 = (Pj.m) r3
            long r7 = r4.get(r14)
            long r5 = r14.q()
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 > 0) goto Lfc
            goto L16e
        Lfc:
            int r5 = Pj.g.f15524b
            long r5 = (long) r5
            long r9 = r7 / r5
            long r11 = r3.f22962c
            int r11 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r11 == 0) goto L11a
            Pj.m r3 = r14.m(r9, r3)
            if (r3 != 0) goto L11a
            java.lang.Object r0 = r0.get(r14)
            Pj.m r0 = (Pj.m) r0
            long r5 = r0.f22962c
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 >= 0) goto Le6
            goto L16e
        L11a:
            r3.b()
            long r5 = r7 % r5
            int r0 = (int) r5
        L120:
            java.lang.Object r5 = r3.l(r0)
            if (r5 == 0) goto L157
            Uj.y r6 = Pj.g.f15527e
            if (r5 != r6) goto L12b
            goto L157
        L12b:
            Uj.y r0 = Pj.g.f15526d
            if (r5 != r0) goto L130
            goto L16f
        L130:
            Uj.y r0 = Pj.g.f15532j
            if (r5 != r0) goto L135
            goto L162
        L135:
            Uj.y r0 = Pj.g.l
            if (r5 != r0) goto L13a
            goto L162
        L13a:
            Uj.y r0 = Pj.g.f15531i
            if (r5 != r0) goto L13f
            goto L162
        L13f:
            Uj.y r0 = Pj.g.f15530h
            if (r5 != r0) goto L144
            goto L162
        L144:
            Uj.y r0 = Pj.g.f15529g
            if (r5 != r0) goto L149
            goto L16f
        L149:
            Uj.y r0 = Pj.g.f15528f
            if (r5 != r0) goto L14e
            goto L162
        L14e:
            long r5 = r4.get(r14)
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 != 0) goto L162
            goto L16f
        L157:
            Uj.y r6 = Pj.g.f15530h
            boolean r5 = r3.k(r5, r0, r6)
            if (r5 == 0) goto L120
            r14.l()
        L162:
            r5 = 1
            long r9 = r7 + r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = Pj.c.f15500c
            r6 = r14
            r5.compareAndSet(r6, r7, r9)
            goto Le6
        L16e:
            return r2
        L16f:
            return r1
    }

    public final java.lang.String toString() {
            r16 = this;
            r0 = r16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Pj.c.f15499b
            long r2 = r2.get(r0)
            r4 = 60
            long r2 = r2 >> r4
            int r2 = (int) r2
            r3 = 2
            r4 = 3
            if (r2 == r3) goto L1e
            if (r2 == r4) goto L18
            goto L23
        L18:
            java.lang.String r2 = "cancelled,"
            r1.append(r2)
            goto L23
        L1e:
            java.lang.String r2 = "closed,"
            r1.append(r2)
        L23:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "capacity="
            r2.<init>(r5)
            int r5 = r0.f15508a
            r2.append(r5)
            r5 = 44
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.String r2 = "data=["
            r1.append(r2)
            Pj.m[] r2 = new Pj.m[r4]
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = Pj.c.f15504g
            java.lang.Object r4 = r4.get(r0)
            r6 = 0
            r2[r6] = r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = Pj.c.f15503f
            java.lang.Object r4 = r4.get(r0)
            r7 = 1
            r2[r7] = r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = Pj.c.f15505h
            java.lang.Object r4 = r4.get(r0)
            r2[r3] = r4
            java.util.List r2 = p042bi.o.t(r2)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L6b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L80
            java.lang.Object r4 = r2.next()
            r8 = r4
            Pj.m r8 = (Pj.m) r8
            Pj.m<java.lang.Object> r9 = Pj.g.f15523a
            if (r8 == r9) goto L6b
            r3.add(r4)
            goto L6b
        L80:
            java.util.Iterator r2 = r3.iterator()
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1e2
            java.lang.Object r3 = r2.next()
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L95
            goto Laf
        L95:
            r4 = r3
            Pj.m r4 = (Pj.m) r4
            long r8 = r4.f22962c
        L9a:
            java.lang.Object r4 = r2.next()
            r10 = r4
            Pj.m r10 = (Pj.m) r10
            long r10 = r10.f22962c
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 <= 0) goto La9
            r3 = r4
            r8 = r10
        La9:
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L9a
        Laf:
            Pj.m r3 = (Pj.m) r3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Pj.c.f15500c
            long r10 = r2.get(r0)
            long r12 = r0.q()
        Lbb:
            int r0 = Pj.g.f15524b
            r2 = r6
        Lbe:
            if (r2 >= r0) goto L1b8
            long r8 = r3.f22962c
            int r4 = Pj.g.f15524b
            long r14 = (long) r4
            long r8 = r8 * r14
            long r14 = (long) r2
            long r8 = r8 + r14
            int r4 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r4 < 0) goto Ld0
            int r14 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r14 >= 0) goto L1c1
        Ld0:
            java.lang.Object r14 = r3.l(r2)
            java.util.concurrent.atomic.AtomicReferenceArray r15 = r3.f15549f
            int r6 = r2 * 2
            java.lang.Object r6 = r15.get(r6)
            boolean r15 = r14 instanceof Nj.InterfaceC1705j
            if (r15 == 0) goto Lf6
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto Lea
            if (r4 < 0) goto Lea
            java.lang.String r4 = "receive"
            goto L182
        Lea:
            if (r4 >= 0) goto Lf2
            if (r8 < 0) goto Lf2
            java.lang.String r4 = "send"
            goto L182
        Lf2:
            java.lang.String r4 = "cont"
            goto L182
        Lf6:
            boolean r15 = r14 instanceof Yj.f
            if (r15 == 0) goto L110
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L104
            if (r4 < 0) goto L104
            java.lang.String r4 = "onReceive"
            goto L182
        L104:
            if (r4 >= 0) goto L10c
            if (r8 < 0) goto L10c
            java.lang.String r4 = "onSend"
            goto L182
        L10c:
            java.lang.String r4 = "select"
            goto L182
        L110:
            boolean r4 = r14 instanceof Pj.u
            if (r4 == 0) goto L118
            java.lang.String r4 = "receiveCatching"
            goto L182
        L118:
            boolean r4 = r14 instanceof Pj.c.b
            if (r4 == 0) goto L11f
            java.lang.String r4 = "sendBroadcast"
            goto L182
        L11f:
            boolean r4 = r14 instanceof Pj.x
            if (r4 == 0) goto L137
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r8 = "EB("
            r4.<init>(r8)
            r4.append(r14)
            r8 = 41
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            goto L182
        L137:
            Uj.y r4 = Pj.g.f15528f
            boolean r4 = kotlin.jvm.internal.l.c(r14, r4)
            if (r4 != 0) goto L180
            Uj.y r4 = Pj.g.f15529g
            boolean r4 = kotlin.jvm.internal.l.c(r14, r4)
            if (r4 == 0) goto L148
            goto L180
        L148:
            if (r14 == 0) goto L1b3
            Uj.y r4 = Pj.g.f15527e
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L1b3
            Uj.y r4 = Pj.g.f15531i
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L1b3
            Uj.y r4 = Pj.g.f15530h
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L1b3
            Uj.y r4 = Pj.g.f15533k
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L1b3
            Uj.y r4 = Pj.g.f15532j
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L1b3
            Uj.y r4 = Pj.g.l
            boolean r4 = r14.equals(r4)
            if (r4 == 0) goto L17b
            goto L1b3
        L17b:
            java.lang.String r4 = r14.toString()
            goto L182
        L180:
            java.lang.String r4 = "resuming_sender"
        L182:
            if (r6 == 0) goto L1a1
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "("
            r8.<init>(r9)
            r8.append(r4)
            r8.append(r5)
            r8.append(r6)
            java.lang.String r4 = "),"
            r8.append(r4)
            java.lang.String r4 = r8.toString()
            r1.append(r4)
            goto L1b3
        L1a1:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            r1.append(r4)
        L1b3:
            int r2 = r2 + 1
            r6 = 0
            goto Lbe
        L1b8:
            Uj.c r0 = r3.c()
            r3 = r0
            Pj.m r3 = (Pj.m) r3
            if (r3 != 0) goto L1df
        L1c1:
            char r0 = Gj.B.p0(r1)
            if (r0 != r5) goto L1d5
            int r0 = r1.length()
            int r0 = r0 - r7
            java.lang.StringBuilder r0 = r1.deleteCharAt(r0)
            java.lang.String r2 = "deleteCharAt(...)"
            kotlin.jvm.internal.l.f(r0, r2)
        L1d5:
            java.lang.String r0 = "]"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        L1df:
            r6 = 0
            goto Lbb
        L1e2:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    public final boolean u() {
            r3 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15499b
            long r0 = r0.get(r3)
            r2 = 1
            boolean r3 = r3.t(r0, r2)
            return r3
    }

    public boolean v() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean w() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Pj.c.f15501d
            long r0 = r0.get(r4)
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L18
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L16
            goto L18
        L16:
            r4 = 0
            return r4
        L18:
            r4 = 1
            return r4
    }

    public final void x(long r5, Pj.m<E> r7) {
            r4 = this;
        L0:
            long r0 = r7.f22962c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            Uj.c r0 = r7.c()
            Pj.m r0 = (Pj.m) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.d()
            if (r5 == 0) goto L22
            Uj.c r5 = r7.c()
            Pj.m r5 = (Pj.m) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Pj.c.f15505h
            java.lang.Object r6 = r5.get(r4)
            Uj.v r6 = (Uj.v) r6
            long r0 = r6.f22962c
            long r2 = r7.f22962c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.j()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r4 = r6.f()
            if (r4 == 0) goto L49
            r6.e()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.f()
            if (r5 == 0) goto L22
            r7.e()
            goto L22
    }

    @Override // Pj.v
    public final Yj.c y() {
            r5 = this;
            Yj.c r0 = new Yj.c
            Pj.c$c r1 = Pj.c.C0162c.f15512a
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>"
            kotlin.jvm.internal.l.e(r1, r2)
            r2 = 3
            kotlin.jvm.internal.J.d(r2, r1)
            Pj.c$d r3 = Pj.c.d.f15513a
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r3, r4)
            kotlin.jvm.internal.J.d(r2, r3)
            r2 = 0
            r0.<init>(r5, r1, r3, r2)
            return r0
    }

    public final java.lang.Object z(E r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            Nj.l r2 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r0 = 1
            r2.<init>(r0, r3)
            r2.s()
            java.lang.Throwable r1 = r1.p()
            ai.q$a r1 = p020ai.r.a(r1)
            r2.resumeWith(r1)
            java.lang.Object r1 = r2.r()
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L21
            return r1
        L21:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
