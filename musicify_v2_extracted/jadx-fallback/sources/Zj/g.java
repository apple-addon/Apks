package Zj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f28612c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f28613d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f28614e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f28615f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f28616g = null;
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zj.f f28618b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ java.lang.Object head$volatile;
    private volatile /* synthetic */ java.lang.Object tail$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.Long, Zj.k, Zj.k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Zj.g.a f28619a = null;

        static {
                Zj.g$a r0 = new Zj.g$a
                java.lang.String r4 = "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;"
                r5 = 1
                r1 = 2
                java.lang.Class<Zj.j> r2 = Zj.j.class
                java.lang.String r3 = "createSegment"
                r0.<init>(r1, r2, r3, r4, r5)
                Zj.g.a.f28619a = r0
                return
        }

        @Override // p308oi.p
        public final Zj.k invoke(java.lang.Long r3, Zj.k r4) {
                r2 = this;
                java.lang.Number r3 = (java.lang.Number) r3
                long r2 = r3.longValue()
                Zj.k r4 = (Zj.k) r4
                int r0 = Zj.j.f28621a
                Zj.k r0 = new Zj.k
                r1 = 0
                r0.<init>(r2, r4, r1)
                return r0
        }
    }

    static {
            java.lang.String r0 = "head$volatile"
            java.lang.Class<Zj.g> r1 = Zj.g.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Zj.g.f28612c = r0
            java.lang.String r0 = "deqIdx$volatile"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            Zj.g.f28613d = r0
            java.lang.String r0 = "tail$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Zj.g.f28614e = r0
            java.lang.String r0 = "enqIdx$volatile"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            Zj.g.f28615f = r0
            java.lang.String r0 = "_availablePermits$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r1, r0)
            Zj.g.f28616g = r0
            return
    }

    public g(int r6, int r7) {
            r5 = this;
            r5.<init>()
            r5.f28617a = r6
            if (r6 <= 0) goto L33
            if (r7 < 0) goto L23
            if (r7 > r6) goto L23
            Zj.k r0 = new Zj.k
            r1 = 2
            r2 = 0
            r4 = 0
            r0.<init>(r2, r4, r1)
            r5.head$volatile = r0
            r5.tail$volatile = r0
            int r6 = r6 - r7
            r5._availablePermits$volatile = r6
            Zj.f r6 = new Zj.f
            r6.<init>(r5)
            r5.f28618b = r6
            return
        L23:
            java.lang.String r5 = "The number of acquired permits should be in 0.."
            java.lang.String r5 = F9.c.a(r6, r5)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L33:
            java.lang.String r5 = "Semaphore should have at least 1 permit, but had "
            java.lang.String r5 = F9.c.a(r6, r5)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public final java.lang.Object c(p150gi.c r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Zj.g.f28616g
            int r1 = r0.getAndDecrement(r3)
            int r2 = r3.f28617a
            if (r1 > r2) goto L0
            if (r1 <= 0) goto Lf
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Lf:
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            Nj.l r4 = Bi.e.g(r4)
            boolean r1 = r3.d(r4)     // Catch: java.lang.Throwable -> L34
            if (r1 != 0) goto L36
        L1d:
            int r1 = r0.getAndDecrement(r3)     // Catch: java.lang.Throwable -> L34
            if (r1 > r2) goto L1d
            if (r1 <= 0) goto L2d
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L34
            Zj.f r3 = r3.f28618b     // Catch: java.lang.Throwable -> L34
            r4.E(r0, r3)     // Catch: java.lang.Throwable -> L34
            goto L36
        L2d:
            boolean r1 = r3.d(r4)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L1d
            goto L36
        L34:
            r3 = move-exception
            goto L47
        L36:
            java.lang.Object r3 = r4.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L3f
            goto L41
        L3f:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L41:
            if (r3 != r4) goto L44
            return r3
        L44:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L47:
            r4.A()
            throw r3
    }

    public final boolean d(Nj.W0 r15) {
            r14 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Zj.g.f28614e
            java.lang.Object r1 = r0.get(r14)
            Zj.k r1 = (Zj.k) r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Zj.g.f28615f
            long r2 = r2.getAndIncrement(r14)
            Zj.g$a r4 = Zj.g.a.f28619a
            int r5 = Zj.j.f28626f
            long r5 = (long) r5
            long r5 = r2 / r5
        L15:
            java.lang.Object r7 = Uj.C2503b.a(r1, r5, r4)
            boolean r8 = Uj.w.c(r7)
            if (r8 != 0) goto L59
            Uj.v r8 = Uj.w.a(r7)
        L23:
            java.lang.Object r9 = r0.get(r14)
            Uj.v r9 = (Uj.v) r9
            long r10 = r9.f22962c
            long r12 = r8.f22962c
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L32
            goto L59
        L32:
            boolean r10 = r8.j()
            if (r10 != 0) goto L39
            goto L15
        L39:
            boolean r10 = r0.compareAndSet(r14, r9, r8)
            if (r10 == 0) goto L49
            boolean r0 = r9.f()
            if (r0 == 0) goto L59
            r9.e()
            goto L59
        L49:
            java.lang.Object r10 = r0.get(r14)
            if (r10 == r9) goto L39
            boolean r9 = r8.f()
            if (r9 == 0) goto L23
            r8.e()
            goto L23
        L59:
            Uj.v r0 = Uj.w.a(r7)
            Zj.k r0 = (Zj.k) r0
            int r1 = Zj.j.f28626f
            long r4 = (long) r1
            long r2 = r2 % r4
            int r1 = (int) r2
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r0.f28627e
        L66:
            r3 = 0
            boolean r3 = r2.compareAndSet(r1, r3, r15)
            r4 = 1
            if (r3 == 0) goto L72
            r15.c(r0, r1)
            return r4
        L72:
            java.lang.Object r3 = r2.get(r1)
            if (r3 == 0) goto L66
            Uj.y r3 = Zj.j.f28622b
            Uj.y r5 = Zj.j.f28623c
        L7c:
            boolean r0 = r2.compareAndSet(r1, r3, r5)
            if (r0 == 0) goto Lb4
            boolean r0 = r15 instanceof Nj.InterfaceC1705j
            if (r0 == 0) goto L90
            Nj.j r15 = (Nj.InterfaceC1705j) r15
            kotlin.Unit r0 = kotlin.Unit.f62964a
            Zj.f r14 = r14.f28618b
            r15.E(r0, r14)
            return r4
        L90:
            boolean r14 = r15 instanceof Yj.f
            if (r14 == 0) goto L9c
            Yj.f r15 = (Yj.f) r15
            kotlin.Unit r14 = kotlin.Unit.f62964a
            r15.b(r14)
            return r4
        L9c:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected: "
            r0.<init>(r1)
            r0.append(r15)
            java.lang.String r15 = r0.toString()
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        Lb4:
            java.lang.Object r0 = r2.get(r1)
            if (r0 == r3) goto L7c
            r14 = 0
            return r14
    }

    public final void release() {
            r14 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Zj.g.f28616g
            int r1 = r0.getAndIncrement(r14)
            int r2 = r14.f28617a
            if (r1 >= r2) goto Lee
            if (r1 < 0) goto Le
            goto Ld5
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Zj.g.f28612c
            java.lang.Object r1 = r0.get(r14)
            Zj.k r1 = (Zj.k) r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Zj.g.f28613d
            long r2 = r2.getAndIncrement(r14)
            int r4 = Zj.j.f28626f
            long r4 = (long) r4
            long r4 = r2 / r4
            Zj.h r6 = Zj.h.f28620a
        L23:
            java.lang.Object r7 = Uj.C2503b.a(r1, r4, r6)
            boolean r8 = Uj.w.c(r7)
            if (r8 != 0) goto L67
            Uj.v r8 = Uj.w.a(r7)
        L31:
            java.lang.Object r9 = r0.get(r14)
            Uj.v r9 = (Uj.v) r9
            long r10 = r9.f22962c
            long r12 = r8.f22962c
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L40
            goto L67
        L40:
            boolean r10 = r8.j()
            if (r10 != 0) goto L47
            goto L23
        L47:
            boolean r10 = r0.compareAndSet(r14, r9, r8)
            if (r10 == 0) goto L57
            boolean r0 = r9.f()
            if (r0 == 0) goto L67
            r9.e()
            goto L67
        L57:
            java.lang.Object r10 = r0.get(r14)
            if (r10 == r9) goto L47
            boolean r9 = r8.f()
            if (r9 == 0) goto L31
            r8.e()
            goto L31
        L67:
            Uj.v r0 = Uj.w.a(r7)
            Zj.k r0 = (Zj.k) r0
            r0.b()
            long r6 = r0.f22962c
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r4 = 0
            if (r1 <= 0) goto L78
            goto Ld3
        L78:
            int r1 = Zj.j.f28626f
            long r5 = (long) r1
            long r2 = r2 % r5
            int r1 = (int) r2
            Uj.y r2 = Zj.j.f28622b
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r0.f28627e
            java.lang.Object r2 = r0.getAndSet(r1, r2)
            r3 = 1
            if (r2 != 0) goto Lae
            int r2 = Zj.j.f28621a
            r5 = r4
        L8b:
            if (r5 >= r2) goto L9a
            java.lang.Object r6 = r0.get(r1)
            Uj.y r7 = Zj.j.f28623c
            if (r6 != r7) goto L97
        L95:
            r4 = r3
            goto Ld3
        L97:
            int r5 = r5 + 1
            goto L8b
        L9a:
            Uj.y r5 = Zj.j.f28622b
            Uj.y r6 = Zj.j.f28624d
        L9e:
            boolean r2 = r0.compareAndSet(r1, r5, r6)
            if (r2 == 0) goto La6
            r4 = r3
            goto Lac
        La6:
            java.lang.Object r2 = r0.get(r1)
            if (r2 == r5) goto L9e
        Lac:
            r4 = r4 ^ r3
            goto Ld3
        Lae:
            Uj.y r0 = Zj.j.f28625e
            if (r2 != r0) goto Lb3
            goto Ld3
        Lb3:
            boolean r0 = r2 instanceof Nj.InterfaceC1705j
            if (r0 == 0) goto Lc7
            Nj.j r2 = (Nj.InterfaceC1705j) r2
            kotlin.Unit r0 = kotlin.Unit.f62964a
            Zj.f r1 = r14.f28618b
            Uj.y r0 = r2.f(r0, r1)
            if (r0 == 0) goto Ld3
            r2.N(r0)
            goto L95
        Lc7:
            boolean r0 = r2 instanceof Yj.f
            if (r0 == 0) goto Ld6
            Yj.f r2 = (Yj.f) r2
            kotlin.Unit r0 = kotlin.Unit.f62964a
            boolean r4 = r2.d(r14, r0)
        Ld3:
            if (r4 == 0) goto L0
        Ld5:
            return
        Ld6:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        Lee:
            int r1 = r0.get(r14)
            if (r1 <= r2) goto Lfb
            boolean r1 = r0.compareAndSet(r14, r1, r2)
            if (r1 != 0) goto Lfb
            goto Lee
        Lfb:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The number of released permits cannot be greater than "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
    }
}
