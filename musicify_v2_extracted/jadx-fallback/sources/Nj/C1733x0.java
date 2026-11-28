package Nj;

/* JADX INFO: renamed from: Nj.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p020ai.InterfaceC2824d
public class C1733x0 implements Nj.InterfaceC1721r0, Nj.F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13666a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13667b = null;
    private volatile /* synthetic */ java.lang.Object _parentHandle$volatile;
    private volatile /* synthetic */ java.lang.Object _state$volatile;

    /* JADX INFO: renamed from: Nj.x0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Nj.C1709l<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Nj.C1733x0 f13668j;

        public a(kotlin.coroutines.Continuation<? super T> r2, Nj.C1733x0 r3) {
                r1 = this;
                r0 = 1
                r1.<init>(r0, r2)
                r1.f13668j = r3
                return
        }

        @Override // Nj.C1709l
        public final java.lang.Throwable p(Nj.C1733x0 r2) {
                r1 = this;
                Nj.x0 r1 = r1.f13668j
                r1.getClass()
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
                java.lang.Object r1 = r0.get(r1)
                boolean r0 = r1 instanceof Nj.C1733x0.c
                if (r0 == 0) goto L19
                r0 = r1
                Nj.x0$c r0 = (Nj.C1733x0.c) r0
                java.lang.Throwable r0 = r0.c()
                if (r0 == 0) goto L19
                return r0
            L19:
                boolean r0 = r1 instanceof Nj.C1726u
                if (r0 == 0) goto L22
                Nj.u r1 = (Nj.C1726u) r1
                java.lang.Throwable r1 = r1.f13662a
                return r1
            L22:
                java.util.concurrent.CancellationException r1 = r2.i()
                return r1
        }

        @Override // Nj.C1709l
        public final java.lang.String z() {
                r0 = this;
                java.lang.String r0 = "AwaitContinuation"
                return r0
        }
    }

    /* JADX INFO: renamed from: Nj.x0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Nj.AbstractC1731w0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Nj.C1733x0 f13669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Nj.C1733x0.c f13670f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Nj.C1719q f13671g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.Object f13672h;

        public b(Nj.C1733x0 r1, Nj.C1733x0.c r2, Nj.C1719q r3, java.lang.Object r4) {
                r0 = this;
                r0.<init>()
                r0.f13669e = r1
                r0.f13670f = r2
                r0.f13671g = r3
                r0.f13672h = r4
                return
        }

        @Override // Nj.AbstractC1731w0
        public final boolean i() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Nj.AbstractC1731w0
        public final void j(java.lang.Throwable r6) {
                r5 = this;
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = Nj.C1733x0.f13666a
                Nj.x0 r6 = r5.f13669e
                r6.getClass()
                Nj.q r0 = r5.f13671g
                Nj.q r1 = Nj.C1733x0.p0(r0)
                Nj.x0$c r2 = r5.f13670f
                java.lang.Object r5 = r5.f13672h
                if (r1 == 0) goto L1a
                boolean r1 = r6.y0(r2, r1, r5)
                if (r1 == 0) goto L1a
                goto L31
            L1a:
                Nj.B0 r1 = r2.f13676a
                Uj.k r3 = new Uj.k
                r4 = 2
                r3.<init>(r4)
                r1.c(r3, r4)
                Nj.q r0 = Nj.C1733x0.p0(r0)
                if (r0 == 0) goto L32
                boolean r0 = r6.y0(r2, r0, r5)
                if (r0 == 0) goto L32
            L31:
                return
            L32:
                java.lang.Object r5 = r6.X(r2, r5)
                r6.K(r5)
                return
        }
    }

    /* JADX INFO: renamed from: Nj.x0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Nj.InterfaceC1712m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f13673b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13674c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13675d = null;
        private volatile /* synthetic */ java.lang.Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ java.lang.Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Nj.B0 f13676a;

        static {
                java.lang.String r0 = "_isCompleting$volatile"
                java.lang.Class<Nj.x0$c> r1 = Nj.C1733x0.c.class
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r1, r0)
                Nj.C1733x0.c.f13673b = r0
                java.lang.String r0 = "_rootCause$volatile"
                java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
                Nj.C1733x0.c.f13674c = r0
                java.lang.String r0 = "_exceptionsHolder$volatile"
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
                Nj.C1733x0.c.f13675d = r0
                return
        }

        public c(Nj.B0 r1, java.lang.Throwable r2) {
                r0 = this;
                r0.<init>()
                r0.f13676a = r1
                r1 = 0
                r0._isCompleting$volatile = r1
                r0._rootCause$volatile = r2
                return
        }

        public final void a(java.lang.Throwable r5) {
                r4 = this;
                java.lang.Throwable r0 = r4.c()
                if (r0 != 0) goto Lc
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.c.f13674c
                r0.set(r4, r5)
                return
            Lc:
                if (r5 != r0) goto Lf
                goto L21
            Lf:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.c.f13675d
                java.lang.Object r1 = r0.get(r4)
                if (r1 != 0) goto L1b
                r0.set(r4, r5)
                return
            L1b:
                boolean r2 = r1 instanceof java.lang.Throwable
                if (r2 == 0) goto L32
                if (r5 != r1) goto L22
            L21:
                return
            L22:
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 4
                r2.<init>(r3)
                r2.add(r1)
                r2.add(r5)
                r0.set(r4, r2)
                return
            L32:
                boolean r4 = r1 instanceof java.util.ArrayList
                if (r4 == 0) goto L3c
                java.util.ArrayList r1 = (java.util.ArrayList) r1
                r1.add(r5)
                return
            L3c:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "State is "
                r5.<init>(r0)
                r5.append(r1)
                java.lang.String r5 = r5.toString()
                java.lang.String r5 = r5.toString()
                r4.<init>(r5)
                throw r4
        }

        @Override // Nj.InterfaceC1712m0
        public final Nj.B0 b() {
                r0 = this;
                Nj.B0 r0 = r0.f13676a
                return r0
        }

        public final java.lang.Throwable c() {
                r1 = this;
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.c.f13674c
                java.lang.Object r1 = r0.get(r1)
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                return r1
        }

        public final boolean d() {
                r0 = this;
                java.lang.Throwable r0 = r0.c()
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        public final java.util.ArrayList e(java.lang.Throwable r5) {
                r4 = this;
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.c.f13675d
                java.lang.Object r1 = r0.get(r4)
                r2 = 4
                if (r1 != 0) goto Lf
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r2)
                goto L23
            Lf:
                boolean r3 = r1 instanceof java.lang.Throwable
                if (r3 == 0) goto L1d
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>(r2)
                r3.add(r1)
                r1 = r3
                goto L23
            L1d:
                boolean r2 = r1 instanceof java.util.ArrayList
                if (r2 == 0) goto L3e
                java.util.ArrayList r1 = (java.util.ArrayList) r1
            L23:
                java.lang.Throwable r2 = r4.c()
                if (r2 == 0) goto L2d
                r3 = 0
                r1.add(r3, r2)
            L2d:
                if (r5 == 0) goto L38
                boolean r2 = r5.equals(r2)
                if (r2 != 0) goto L38
                r1.add(r5)
            L38:
                Uj.y r5 = Nj.y0.f13683e
                r0.set(r4, r5)
                return r1
            L3e:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "State is "
                r5.<init>(r0)
                r5.append(r1)
                java.lang.String r5 = r5.toString()
                java.lang.String r5 = r5.toString()
                r4.<init>(r5)
                throw r4
        }

        @Override // Nj.InterfaceC1712m0
        public final boolean isActive() {
                r0 = this;
                java.lang.Throwable r0 = r0.c()
                if (r0 != 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Finishing[cancelling="
                r0.<init>(r1)
                boolean r1 = r3.d()
                r0.append(r1)
                java.lang.String r1 = ", completing="
                r0.append(r1)
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Nj.C1733x0.c.f13673b
                int r1 = r1.get(r3)
                r2 = 1
                if (r1 != r2) goto L1d
                goto L1e
            L1d:
                r2 = 0
            L1e:
                r0.append(r2)
                java.lang.String r1 = ", rootCause="
                r0.append(r1)
                java.lang.Throwable r1 = r3.c()
                r0.append(r1)
                java.lang.String r1 = ", exceptions="
                r0.append(r1)
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Nj.C1733x0.c.f13675d
                java.lang.Object r1 = r1.get(r3)
                r0.append(r1)
                java.lang.String r1 = ", list="
                r0.append(r1)
                Nj.B0 r3 = r3.f13676a
                r0.append(r3)
                r3 = 93
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    static {
            java.lang.String r0 = "_state$volatile"
            java.lang.Class<Nj.x0> r1 = Nj.C1733x0.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Nj.C1733x0.f13666a = r0
            java.lang.String r0 = "_parentHandle$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Nj.C1733x0.f13667b = r0
            return
    }

    public C1733x0(boolean r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L8
            Nj.d0 r1 = Nj.y0.f13685g
            goto La
        L8:
            Nj.d0 r1 = Nj.y0.f13684f
        La:
            r0._state$volatile = r1
            return
    }

    public static Nj.C1719q p0(Uj.m r2) {
        L0:
            boolean r0 = r2.g()
            if (r0 == 0) goto L24
            Uj.m r0 = r2.d()
            if (r0 != 0) goto L22
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.m.f22944b
            java.lang.Object r2 = r1.get(r2)
            Uj.m r2 = (Uj.m) r2
        L14:
            boolean r0 = r2.g()
            if (r0 != 0) goto L1b
            goto L0
        L1b:
            java.lang.Object r2 = r1.get(r2)
            Uj.m r2 = (Uj.m) r2
            goto L14
        L22:
            r2 = r0
            goto L0
        L24:
            Uj.m r2 = r2.f()
            boolean r0 = r2.g()
            if (r0 != 0) goto L24
            boolean r0 = r2 instanceof Nj.C1719q
            if (r0 == 0) goto L35
            Nj.q r2 = (Nj.C1719q) r2
            return r2
        L35:
            boolean r0 = r2 instanceof Nj.B0
            if (r0 == 0) goto L24
            r2 = 0
            return r2
    }

    public static java.lang.String w0(java.lang.Object r2) {
            boolean r0 = r2 instanceof Nj.C1733x0.c
            java.lang.String r1 = "Active"
            if (r0 == 0) goto L1e
            Nj.x0$c r2 = (Nj.C1733x0.c) r2
            boolean r0 = r2.d()
            if (r0 == 0) goto L11
            java.lang.String r2 = "Cancelling"
            return r2
        L11:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Nj.C1733x0.c.f13673b
            int r2 = r0.get(r2)
            r0 = 1
            if (r2 != r0) goto L1d
            java.lang.String r2 = "Completing"
            return r2
        L1d:
            return r1
        L1e:
            boolean r0 = r2 instanceof Nj.InterfaceC1712m0
            if (r0 == 0) goto L2e
            Nj.m0 r2 = (Nj.InterfaceC1712m0) r2
            boolean r2 = r2.isActive()
            if (r2 == 0) goto L2b
            return r1
        L2b:
            java.lang.String r2 = "New"
            return r2
        L2e:
            boolean r2 = r2 instanceof Nj.C1726u
            if (r2 == 0) goto L35
            java.lang.String r2 = "Cancelled"
            return r2
        L35:
            java.lang.String r2 = "Completed"
            return r2
    }

    @Override // Nj.InterfaceC1721r0
    public final Nj.InterfaceC1688a0 G(p308oi.l<? super java.lang.Throwable, kotlin.Unit> r2) {
            r1 = this;
            Nj.q0 r0 = new Nj.q0
            r0.<init>(r2)
            r2 = 1
            Nj.a0 r1 = r1.k0(r2, r0)
            return r1
    }

    public void K(java.lang.Object r1) {
            r0 = this;
            return
    }

    @Override // Nj.InterfaceC1721r0
    public final java.lang.Object L(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r0 = r0.get(r2)
            boolean r1 = r0 instanceof Nj.InterfaceC1712m0
            if (r1 != 0) goto L14
            ei.e r2 = r3.getContext()
            Nj.C1727u0.i(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L14:
            int r0 = r2.v0(r0)
            if (r0 < 0) goto L0
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            Nj.H0 r3 = new Nj.H0
            r3.<init>(r0)
            Nj.a0 r2 = Nj.C1727u0.l(r2, r3)
            Nj.b0 r3 = new Nj.b0
            r3.<init>(r2)
            r0.v(r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L41
            goto L43
        L41:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L43:
            if (r2 != r3) goto L46
            return r2
        L46:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public void M(java.lang.Object r1) {
            r0 = this;
            r0.K(r1)
            return
    }

    public final java.lang.Object O(kotlin.coroutines.Continuation<java.lang.Object> r3) {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r0 = r0.get(r2)
            boolean r1 = r0 instanceof Nj.InterfaceC1712m0
            if (r1 != 0) goto L18
            boolean r2 = r0 instanceof Nj.C1726u
            if (r2 != 0) goto L13
            java.lang.Object r2 = Nj.y0.a(r0)
            return r2
        L13:
            Nj.u r0 = (Nj.C1726u) r0
            java.lang.Throwable r2 = r0.f13662a
            throw r2
        L18:
            int r0 = r2.v0(r0)
            if (r0 < 0) goto L0
            Nj.x0$a r0 = new Nj.x0$a
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r0.<init>(r3, r2)
            r0.s()
            Nj.G0 r3 = new Nj.G0
            r3.<init>(r0)
            Nj.a0 r2 = Nj.C1727u0.l(r2, r3)
            Nj.b0 r3 = new Nj.b0
            r3.<init>(r2)
            r0.v(r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public final boolean P(java.lang.Object r10) {
            r9 = this;
            Uj.y r0 = Nj.y0.f13679a
            boolean r1 = r9.b0()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L41
        La:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r0 = r0.get(r9)
            boolean r1 = r0 instanceof Nj.InterfaceC1712m0
            if (r1 == 0) goto L39
            boolean r1 = r0 instanceof Nj.C1733x0.c
            if (r1 == 0) goto L27
            r1 = r0
            Nj.x0$c r1 = (Nj.C1733x0.c) r1
            r1.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = Nj.C1733x0.c.f13673b
            int r1 = r4.get(r1)
            if (r1 != r3) goto L27
            goto L39
        L27:
            Nj.u r1 = new Nj.u
            java.lang.Throwable r4 = r9.W(r10)
            r1.<init>(r4, r2)
            java.lang.Object r0 = r9.x0(r0, r1)
            Uj.y r1 = Nj.y0.f13681c
            if (r0 == r1) goto La
            goto L3b
        L39:
            Uj.y r0 = Nj.y0.f13679a
        L3b:
            Uj.y r1 = Nj.y0.f13680b
            if (r0 != r1) goto L41
            goto L10d
        L41:
            Uj.y r1 = Nj.y0.f13679a
            if (r0 != r1) goto L104
            r0 = 0
            r1 = r0
        L47:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = Nj.C1733x0.f13666a
            java.lang.Object r4 = r4.get(r9)
            boolean r5 = r4 instanceof Nj.C1733x0.c
            if (r5 == 0) goto La0
            monitor-enter(r4)
            r5 = r4
            Nj.x0$c r5 = (Nj.C1733x0.c) r5     // Catch: java.lang.Throwable -> L7f
            r5.getClass()     // Catch: java.lang.Throwable -> L7f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = Nj.C1733x0.c.f13675d     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r5 = r6.get(r5)     // Catch: java.lang.Throwable -> L7f
            Uj.y r6 = Nj.y0.f13683e     // Catch: java.lang.Throwable -> L7f
            if (r5 != r6) goto L64
            r5 = r3
            goto L65
        L64:
            r5 = r2
        L65:
            if (r5 == 0) goto L6d
            Uj.y r10 = Nj.y0.f13682d     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r4)
        L6a:
            r0 = r10
            goto L104
        L6d:
            r5 = r4
            Nj.x0$c r5 = (Nj.C1733x0.c) r5     // Catch: java.lang.Throwable -> L7f
            boolean r5 = r5.d()     // Catch: java.lang.Throwable -> L7f
            if (r10 != 0) goto L78
            if (r5 != 0) goto L87
        L78:
            if (r1 != 0) goto L81
            java.lang.Throwable r1 = r9.W(r10)     // Catch: java.lang.Throwable -> L7f
            goto L81
        L7f:
            r9 = move-exception
            goto L9e
        L81:
            r10 = r4
            Nj.x0$c r10 = (Nj.C1733x0.c) r10     // Catch: java.lang.Throwable -> L7f
            r10.a(r1)     // Catch: java.lang.Throwable -> L7f
        L87:
            r10 = r4
            Nj.x0$c r10 = (Nj.C1733x0.c) r10     // Catch: java.lang.Throwable -> L7f
            java.lang.Throwable r10 = r10.c()     // Catch: java.lang.Throwable -> L7f
            if (r5 != 0) goto L91
            r0 = r10
        L91:
            monitor-exit(r4)
            if (r0 == 0) goto L9b
            Nj.x0$c r4 = (Nj.C1733x0.c) r4
            Nj.B0 r10 = r4.f13676a
            r9.q0(r10, r0)
        L9b:
            Uj.y r10 = Nj.y0.f13679a
            goto L6a
        L9e:
            monitor-exit(r4)
            throw r9
        La0:
            boolean r5 = r4 instanceof Nj.InterfaceC1712m0
            if (r5 == 0) goto L100
            if (r1 != 0) goto Laa
            java.lang.Throwable r1 = r9.W(r10)
        Laa:
            r5 = r4
            Nj.m0 r5 = (Nj.InterfaceC1712m0) r5
            boolean r6 = r5.isActive()
            if (r6 == 0) goto Ld5
            Nj.B0 r6 = r9.g0(r5)
            if (r6 != 0) goto Lba
            goto L47
        Lba:
            Nj.x0$c r7 = new Nj.x0$c
            r7.<init>(r6, r1)
        Lbf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = Nj.C1733x0.f13666a
            boolean r8 = r4.compareAndSet(r9, r5, r7)
            if (r8 == 0) goto Lcd
            r9.q0(r6, r1)
            Uj.y r10 = Nj.y0.f13679a
            goto L6a
        Lcd:
            java.lang.Object r4 = r4.get(r9)
            if (r4 == r5) goto Lbf
            goto L47
        Ld5:
            Nj.u r5 = new Nj.u
            r5.<init>(r1, r2)
            java.lang.Object r5 = r9.x0(r4, r5)
            Uj.y r6 = Nj.y0.f13679a
            if (r5 == r6) goto Le8
            Uj.y r4 = Nj.y0.f13681c
            if (r5 == r4) goto L47
            r0 = r5
            goto L104
        Le8:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot happen in "
            r10.<init>(r0)
            r10.append(r4)
            java.lang.String r10 = r10.toString()
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L100:
            Uj.y r10 = Nj.y0.f13682d
            goto L6a
        L104:
            Uj.y r10 = Nj.y0.f13679a
            if (r0 != r10) goto L109
            goto L10d
        L109:
            Uj.y r10 = Nj.y0.f13680b
            if (r0 != r10) goto L10e
        L10d:
            return r3
        L10e:
            Uj.y r10 = Nj.y0.f13682d
            if (r0 != r10) goto L113
            return r2
        L113:
            r9.K(r0)
            return r3
    }

    public void Q(java.util.concurrent.CancellationException r1) {
            r0 = this;
            r0.P(r1)
            return
    }

    public final boolean R(java.lang.Throwable r4) {
            r3 = this;
            boolean r0 = r3.l0()
            r1 = 1
            if (r0 == 0) goto L8
            goto L24
        L8:
            boolean r0 = r4 instanceof java.util.concurrent.CancellationException
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Nj.C1733x0.f13667b
            java.lang.Object r3 = r2.get(r3)
            Nj.p r3 = (Nj.InterfaceC1717p) r3
            if (r3 == 0) goto L25
            Nj.D0 r2 = Nj.D0.f13562a
            if (r3 != r2) goto L19
            goto L25
        L19:
            boolean r3 = r3.a(r4)
            if (r3 != 0) goto L24
            if (r0 == 0) goto L22
            return r1
        L22:
            r3 = 0
            return r3
        L24:
            return r1
        L25:
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    public final Nj.InterfaceC1688a0 S(boolean r1, boolean r2, Nj.C1729v0 r3) {
            r0 = this;
            if (r1 == 0) goto L8
            Nj.p0 r1 = new Nj.p0
            r1.<init>(r3)
            goto Ld
        L8:
            Nj.q0 r1 = new Nj.q0
            r1.<init>(r3)
        Ld:
            Nj.a0 r0 = r0.k0(r2, r1)
            return r0
    }

    public java.lang.String T() {
            r0 = this;
            java.lang.String r0 = "Job was cancelled"
            return r0
    }

    public boolean U(java.lang.Throwable r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.util.concurrent.CancellationException
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r3 = r2.P(r3)
            if (r3 == 0) goto L13
            boolean r2 = r2.a0()
            if (r2 == 0) goto L13
            return r1
        L13:
            r2 = 0
            return r2
    }

    public final void V(Nj.InterfaceC1712m0 r7, java.lang.Object r8) {
            r6 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13667b
            java.lang.Object r1 = r0.get(r6)
            Nj.p r1 = (Nj.InterfaceC1717p) r1
            if (r1 == 0) goto L12
            r1.dispose()
            Nj.D0 r1 = Nj.D0.f13562a
            r0.set(r6, r1)
        L12:
            boolean r0 = r8 instanceof Nj.C1726u
            r1 = 0
            if (r0 == 0) goto L1a
            Nj.u r8 = (Nj.C1726u) r8
            goto L1b
        L1a:
            r8 = r1
        L1b:
            if (r8 == 0) goto L20
            java.lang.Throwable r8 = r8.f13662a
            goto L21
        L20:
            r8 = r1
        L21:
            boolean r0 = r7 instanceof Nj.AbstractC1731w0
            java.lang.String r2 = " for "
            java.lang.String r3 = "Exception in completion handler "
            if (r0 == 0) goto L4c
            r0 = r7
            Nj.w0 r0 = (Nj.AbstractC1731w0) r0     // Catch: java.lang.Throwable -> L30
            r0.j(r8)     // Catch: java.lang.Throwable -> L30
            return
        L30:
            r8 = move-exception
            Nj.v r0 = new Nj.v
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r7)
            r1.append(r2)
            r1.append(r6)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7, r8)
            r6.i0(r0)
            goto La6
        L4c:
            Nj.B0 r7 = r7.b()
            if (r7 == 0) goto La6
            Uj.k r0 = new Uj.k
            r4 = 1
            r0.<init>(r4)
            r7.c(r0, r4)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.m.f22943a
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.l.e(r0, r4)
            Uj.m r0 = (Uj.m) r0
        L68:
            boolean r4 = r0.equals(r7)
            if (r4 != 0) goto La1
            boolean r4 = r0 instanceof Nj.AbstractC1731w0
            if (r4 == 0) goto L9c
            r4 = r0
            Nj.w0 r4 = (Nj.AbstractC1731w0) r4
            r4 = r0
            Nj.w0 r4 = (Nj.AbstractC1731w0) r4     // Catch: java.lang.Throwable -> L7c
            r4.j(r8)     // Catch: java.lang.Throwable -> L7c
            goto L9c
        L7c:
            r4 = move-exception
            if (r1 == 0) goto L83
            L0.a.g(r1, r4)
            goto L9c
        L83:
            Nj.v r1 = new Nj.v
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            r5.append(r0)
            r5.append(r2)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L9c:
            Uj.m r0 = r0.f()
            goto L68
        La1:
            if (r1 == 0) goto La6
            r6.i0(r1)
        La6:
            return
    }

    public final java.lang.Throwable W(java.lang.Object r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r0 = 1
            goto L6
        L4:
            boolean r0 = r3 instanceof java.lang.Throwable
        L6:
            if (r0 == 0) goto L17
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            if (r3 != 0) goto L16
            Nj.s0 r3 = new Nj.s0
            java.lang.String r0 = r2.T()
            r1 = 0
            r3.<init>(r0, r1, r2)
        L16:
            return r3
        L17:
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.ParentJob"
            kotlin.jvm.internal.l.e(r3, r2)
            Nj.F0 r3 = (Nj.F0) r3
            java.util.concurrent.CancellationException r2 = r3.w()
            return r2
    }

    public final java.lang.Object X(Nj.C1733x0.c r8, java.lang.Object r9) {
            r7 = this;
            boolean r0 = r9 instanceof Nj.C1726u
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r9
            Nj.u r0 = (Nj.C1726u) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto Le
            java.lang.Throwable r1 = r0.f13662a
        Le:
            monitor-enter(r8)
            r8.d()     // Catch: java.lang.Throwable -> L9f
            java.util.ArrayList r0 = r8.e(r1)     // Catch: java.lang.Throwable -> L9f
            java.lang.Throwable r2 = r7.Z(r8, r0)     // Catch: java.lang.Throwable -> L9f
            r3 = 1
            if (r2 == 0) goto L53
            int r4 = r0.size()     // Catch: java.lang.Throwable -> L9f
            if (r4 > r3) goto L24
            goto L53
        L24:
            int r4 = r0.size()     // Catch: java.lang.Throwable -> L9f
            java.util.IdentityHashMap r5 = new java.util.IdentityHashMap     // Catch: java.lang.Throwable -> L9f
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L9f
            java.util.Set r4 = java.util.Collections.newSetFromMap(r5)     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L9f
        L35:
            boolean r5 = r0.hasNext()     // Catch: java.lang.Throwable -> L9f
            if (r5 == 0) goto L53
            java.lang.Object r5 = r0.next()     // Catch: java.lang.Throwable -> L9f
            java.lang.Throwable r5 = (java.lang.Throwable) r5     // Catch: java.lang.Throwable -> L9f
            if (r5 == r2) goto L35
            if (r5 == r2) goto L35
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L9f
            if (r6 != 0) goto L35
            boolean r6 = r4.add(r5)     // Catch: java.lang.Throwable -> L9f
            if (r6 == 0) goto L35
            L0.a.g(r2, r5)     // Catch: java.lang.Throwable -> L9f
            goto L35
        L53:
            monitor-exit(r8)
            r0 = 0
            if (r2 != 0) goto L58
            goto L60
        L58:
            if (r2 != r1) goto L5b
            goto L60
        L5b:
            Nj.u r9 = new Nj.u
            r9.<init>(r2, r0)
        L60:
            if (r2 == 0) goto L7b
            boolean r1 = r7.R(r2)
            if (r1 != 0) goto L6e
            boolean r1 = r7.h0(r2)
            if (r1 == 0) goto L7b
        L6e:
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"
            kotlin.jvm.internal.l.e(r9, r1)
            r1 = r9
            Nj.u r1 = (Nj.C1726u) r1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = Nj.C1726u.f13661b
            r2.compareAndSet(r1, r0, r3)
        L7b:
            r7.r0(r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            boolean r1 = r9 instanceof Nj.InterfaceC1712m0
            if (r1 == 0) goto L8d
            Nj.n0 r1 = new Nj.n0
            r2 = r9
            Nj.m0 r2 = (Nj.InterfaceC1712m0) r2
            r1.<init>(r2)
            goto L8e
        L8d:
            r1 = r9
        L8e:
            boolean r2 = r0.compareAndSet(r7, r8, r1)
            if (r2 == 0) goto L95
            goto L9b
        L95:
            java.lang.Object r2 = r0.get(r7)
            if (r2 == r8) goto L8e
        L9b:
            r7.V(r8, r9)
            return r9
        L9f:
            r7 = move-exception
            monitor-exit(r8)
            throw r7
    }

    public final java.lang.Object Y() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r1 = r0.get(r1)
            boolean r0 = r1 instanceof Nj.InterfaceC1712m0
            if (r0 != 0) goto L18
            boolean r0 = r1 instanceof Nj.C1726u
            if (r0 != 0) goto L13
            java.lang.Object r1 = Nj.y0.a(r1)
            return r1
        L13:
            Nj.u r1 = (Nj.C1726u) r1
            java.lang.Throwable r1 = r1.f13662a
            throw r1
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "This job has not completed yet"
            r1.<init>(r0)
            throw r1
    }

    public final java.lang.Throwable Z(Nj.C1733x0.c r3, java.util.ArrayList r4) {
            r2 = this;
            boolean r0 = r4.isEmpty()
            r1 = 0
            if (r0 == 0) goto L18
            boolean r3 = r3.d()
            if (r3 == 0) goto L17
            Nj.s0 r3 = new Nj.s0
            java.lang.String r4 = r2.T()
            r3.<init>(r4, r1, r2)
            return r3
        L17:
            return r1
        L18:
            java.util.Iterator r2 = r4.iterator()
        L1c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r2.next()
            r0 = r3
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            boolean r0 = r0 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto L1c
            goto L2f
        L2e:
            r3 = r1
        L2f:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            if (r3 == 0) goto L34
            return r3
        L34:
            r2 = 0
            java.lang.Object r2 = r4.get(r2)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r3 = r2 instanceof Nj.Q0
            if (r3 == 0) goto L5c
            java.util.Iterator r3 = r4.iterator()
        L43:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L57
            java.lang.Object r4 = r3.next()
            r0 = r4
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == r2) goto L43
            boolean r0 = r0 instanceof Nj.Q0
            if (r0 == 0) goto L43
            r1 = r4
        L57:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 == 0) goto L5c
            return r1
        L5c:
            return r2
    }

    @Override // Nj.InterfaceC1721r0
    public void a(java.util.concurrent.CancellationException r3) {
            r2 = this;
            if (r3 != 0) goto Lc
            Nj.s0 r3 = new Nj.s0
            java.lang.String r0 = r2.T()
            r1 = 0
            r3.<init>(r0, r1, r2)
        Lc:
            r2.Q(r3)
            return
    }

    public boolean a0() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean b0() {
            r0 = this;
            boolean r0 = r0 instanceof Nj.C1722s
            return r0
    }

    public java.lang.Object c() {
            r0 = this;
            java.lang.Object r0 = r0.Y()
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean e0() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r1 = r0.get(r1)
            boolean r0 = r1 instanceof Nj.C1726u
            if (r0 != 0) goto L19
            boolean r0 = r1 instanceof Nj.C1733x0.c
            if (r0 == 0) goto L17
            Nj.x0$c r1 = (Nj.C1733x0.c) r1
            boolean r1 = r1.d()
            if (r1 == 0) goto L17
            goto L19
        L17:
            r1 = 0
            return r1
        L19:
            r1 = 1
            return r1
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    public final Nj.B0 g0(Nj.InterfaceC1712m0 r3) {
            r2 = this;
            Nj.B0 r0 = r3.b()
            if (r0 != 0) goto L33
            boolean r0 = r3 instanceof Nj.C1694d0
            if (r0 == 0) goto L10
            Nj.B0 r2 = new Nj.B0
            r2.<init>()
            return r2
        L10:
            boolean r0 = r3 instanceof Nj.AbstractC1731w0
            if (r0 == 0) goto L1b
            Nj.w0 r3 = (Nj.AbstractC1731w0) r3
            r2.u0(r3)
            r2 = 0
            return r2
        L1b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "State should have list: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L33:
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
            r0 = this;
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            return r0
    }

    public boolean h0(java.lang.Throwable r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    public final java.util.concurrent.CancellationException i() {
            r4 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r0 = r0.get(r4)
            boolean r1 = r0 instanceof Nj.C1733x0.c
            r2 = 0
            java.lang.String r3 = "Job is still new or active: "
            if (r1 == 0) goto L4e
            Nj.x0$c r0 = (Nj.C1733x0.c) r0
            java.lang.Throwable r0 = r0.c()
            if (r0 == 0) goto L38
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " is cancelling"
            java.lang.String r1 = r1.concat(r3)
            boolean r3 = r0 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L2a
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L2a:
            if (r2 != 0) goto L37
            Nj.s0 r2 = new Nj.s0
            if (r1 != 0) goto L34
            java.lang.String r1 = r4.T()
        L34:
            r2.<init>(r1, r0, r4)
        L37:
            return r2
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L4e:
            boolean r1 = r0 instanceof Nj.InterfaceC1712m0
            if (r1 != 0) goto L82
            boolean r1 = r0 instanceof Nj.C1726u
            if (r1 == 0) goto L6e
            Nj.u r0 = (Nj.C1726u) r0
            java.lang.Throwable r0 = r0.f13662a
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L61
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L61:
            if (r2 != 0) goto L6d
            Nj.s0 r1 = new Nj.s0
            java.lang.String r2 = r4.T()
            r1.<init>(r2, r0, r4)
            return r1
        L6d:
            return r2
        L6e:
            Nj.s0 r0 = new Nj.s0
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " has completed normally"
            java.lang.String r1 = r1.concat(r3)
            r0.<init>(r1, r2, r4)
            return r0
        L82:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public void i0(Nj.C1728v r1) {
            r0 = this;
            throw r1
    }

    @Override // Nj.InterfaceC1721r0
    public boolean isActive() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r1 = r0.get(r1)
            boolean r0 = r1 instanceof Nj.InterfaceC1712m0
            if (r0 == 0) goto L14
            Nj.m0 r1 = (Nj.InterfaceC1712m0) r1
            boolean r1 = r1.isActive()
            if (r1 == 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final void j0(Nj.InterfaceC1721r0 r4) {
            r3 = this;
            Nj.D0 r0 = Nj.D0.f13562a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Nj.C1733x0.f13667b
            if (r4 != 0) goto La
            r1.set(r3, r0)
            return
        La:
            r4.start()
            Nj.p r4 = r4.p(r3)
            r1.set(r3, r4)
            boolean r2 = r3.z()
            if (r2 == 0) goto L20
            r4.dispose()
            r1.set(r3, r0)
        L20:
            return
    }

    public final Nj.InterfaceC1688a0 k0(boolean r8, Nj.AbstractC1731w0 r9) {
            r7 = this;
            r9.f13664d = r7
        L2:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r1 = r0.get(r7)
            boolean r2 = r1 instanceof Nj.C1694d0
            Nj.D0 r3 = Nj.D0.f13562a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L29
            r2 = r1
            Nj.d0 r2 = (Nj.C1694d0) r2
            boolean r6 = r2.f13613a
            if (r6 == 0) goto L25
        L17:
            boolean r2 = r0.compareAndSet(r7, r1, r9)
            if (r2 == 0) goto L1e
            goto L6d
        L1e:
            java.lang.Object r2 = r0.get(r7)
            if (r2 == r1) goto L17
            goto L2
        L25:
            r7.t0(r2)
            goto L2
        L29:
            boolean r2 = r1 instanceof Nj.InterfaceC1712m0
            if (r2 == 0) goto L6c
            r2 = r1
            Nj.m0 r2 = (Nj.InterfaceC1712m0) r2
            Nj.B0 r6 = r2.b()
            if (r6 != 0) goto L41
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.JobNode"
            kotlin.jvm.internal.l.e(r1, r0)
            Nj.w0 r1 = (Nj.AbstractC1731w0) r1
            r7.u0(r1)
            goto L2
        L41:
            boolean r1 = r9.i()
            if (r1 == 0) goto L65
            boolean r1 = r2 instanceof Nj.C1733x0.c
            if (r1 == 0) goto L4e
            Nj.x0$c r2 = (Nj.C1733x0.c) r2
            goto L4f
        L4e:
            r2 = r5
        L4f:
            if (r2 == 0) goto L56
            java.lang.Throwable r1 = r2.c()
            goto L57
        L56:
            r1 = r5
        L57:
            if (r1 != 0) goto L5f
            r1 = 5
            boolean r1 = r6.c(r9, r1)
            goto L69
        L5f:
            if (r8 == 0) goto L85
            r9.j(r1)
            return r3
        L65:
            boolean r1 = r6.c(r9, r4)
        L69:
            if (r1 == 0) goto L2
            goto L6d
        L6c:
            r4 = 0
        L6d:
            if (r4 == 0) goto L70
            return r9
        L70:
            if (r8 == 0) goto L85
            java.lang.Object r7 = r0.get(r7)
            boolean r8 = r7 instanceof Nj.C1726u
            if (r8 == 0) goto L7d
            Nj.u r7 = (Nj.C1726u) r7
            goto L7e
        L7d:
            r7 = r5
        L7e:
            if (r7 == 0) goto L82
            java.lang.Throwable r5 = r7.f13662a
        L82:
            r9.j(r5)
        L85:
            return r3
    }

    public boolean l0() {
            r0 = this;
            boolean r0 = r0 instanceof Nj.C1695e
            return r0
    }

    public final boolean m0(java.lang.Object r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r0 = r0.get(r3)
            java.lang.Object r0 = r3.x0(r0, r4)
            Uj.y r1 = Nj.y0.f13679a
            if (r0 != r1) goto L10
            r3 = 0
            return r3
        L10:
            Uj.y r1 = Nj.y0.f13680b
            r2 = 1
            if (r0 != r1) goto L16
            return r2
        L16:
            Uj.y r1 = Nj.y0.f13681c
            if (r0 == r1) goto L0
            r3.K(r0)
            return r2
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    public final java.lang.Object n0(java.lang.Object r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r0 = r0.get(r3)
            java.lang.Object r0 = r3.x0(r0, r4)
            Uj.y r1 = Nj.y0.f13679a
            if (r0 != r1) goto L37
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Job "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " is already complete or completing, but is being completed with "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = r1.toString()
            boolean r1 = r4 instanceof Nj.C1726u
            r2 = 0
            if (r1 == 0) goto L2e
            Nj.u r4 = (Nj.C1726u) r4
            goto L2f
        L2e:
            r4 = r2
        L2f:
            if (r4 == 0) goto L33
            java.lang.Throwable r2 = r4.f13662a
        L33:
            r0.<init>(r3, r2)
            throw r0
        L37:
            Uj.y r1 = Nj.y0.f13681c
            if (r0 == r1) goto L0
            return r0
    }

    public java.lang.String o0() {
            r0 = this;
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    public final Nj.InterfaceC1717p p(Nj.C1733x0 r6) {
            r5 = this;
            Nj.q r0 = new Nj.q
            r0.<init>(r6)
            r0.f13664d = r5
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = Nj.C1733x0.f13666a
            java.lang.Object r1 = r6.get(r5)
            boolean r2 = r1 instanceof Nj.C1694d0
            if (r2 == 0) goto L2a
            r2 = r1
            Nj.d0 r2 = (Nj.C1694d0) r2
            boolean r3 = r2.f13613a
            if (r3 == 0) goto L26
        L18:
            boolean r2 = r6.compareAndSet(r5, r1, r0)
            if (r2 == 0) goto L1f
            goto L72
        L1f:
            java.lang.Object r2 = r6.get(r5)
            if (r2 == r1) goto L18
            goto L7
        L26:
            r5.t0(r2)
            goto L7
        L2a:
            boolean r2 = r1 instanceof Nj.InterfaceC1712m0
            Nj.D0 r3 = Nj.D0.f13562a
            r4 = 0
            if (r2 == 0) goto L74
            r2 = r1
            Nj.m0 r2 = (Nj.InterfaceC1712m0) r2
            Nj.B0 r2 = r2.b()
            if (r2 != 0) goto L45
            java.lang.String r6 = "null cannot be cast to non-null type kotlinx.coroutines.JobNode"
            kotlin.jvm.internal.l.e(r1, r6)
            Nj.w0 r1 = (Nj.AbstractC1731w0) r1
            r5.u0(r1)
            goto L7
        L45:
            r1 = 7
            boolean r1 = r2.c(r0, r1)
            if (r1 == 0) goto L4d
            goto L72
        L4d:
            r1 = 3
            boolean r1 = r2.c(r0, r1)
            java.lang.Object r5 = r6.get(r5)
            boolean r6 = r5 instanceof Nj.C1733x0.c
            if (r6 == 0) goto L61
            Nj.x0$c r5 = (Nj.C1733x0.c) r5
            java.lang.Throwable r4 = r5.c()
            goto L6d
        L61:
            boolean r6 = r5 instanceof Nj.C1726u
            if (r6 == 0) goto L68
            Nj.u r5 = (Nj.C1726u) r5
            goto L69
        L68:
            r5 = r4
        L69:
            if (r5 == 0) goto L6d
            java.lang.Throwable r4 = r5.f13662a
        L6d:
            r0.j(r4)
            if (r1 == 0) goto L73
        L72:
            return r0
        L73:
            return r3
        L74:
            java.lang.Object r5 = r6.get(r5)
            boolean r6 = r5 instanceof Nj.C1726u
            if (r6 == 0) goto L7f
            Nj.u r5 = (Nj.C1726u) r5
            goto L80
        L7f:
            r5 = r4
        L80:
            if (r5 == 0) goto L84
            java.lang.Throwable r4 = r5.f13662a
        L84:
            r0.j(r4)
            return r3
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }

    public final void q0(Nj.B0 r6, java.lang.Throwable r7) {
            r5 = this;
            Uj.k r0 = new Uj.k
            r1 = 4
            r0.<init>(r1)
            r6.c(r0, r1)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.m.f22943a
            java.lang.Object r0 = r0.get(r6)
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.l.e(r0, r1)
            Uj.m r0 = (Uj.m) r0
            r1 = 0
        L17:
            boolean r2 = r0.equals(r6)
            if (r2 != 0) goto L5a
            boolean r2 = r0 instanceof Nj.AbstractC1731w0
            if (r2 == 0) goto L55
            r2 = r0
            Nj.w0 r2 = (Nj.AbstractC1731w0) r2
            boolean r2 = r2.i()
            if (r2 == 0) goto L55
            r2 = r0
            Nj.w0 r2 = (Nj.AbstractC1731w0) r2     // Catch: java.lang.Throwable -> L31
            r2.j(r7)     // Catch: java.lang.Throwable -> L31
            goto L55
        L31:
            r2 = move-exception
            if (r1 == 0) goto L38
            L0.a.g(r1, r2)
            goto L55
        L38:
            Nj.v r1 = new Nj.v
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Exception in completion handler "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r4 = " for "
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r1.<init>(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L55:
            Uj.m r0 = r0.f()
            goto L17
        L5a:
            if (r1 == 0) goto L5f
            r5.i0(r1)
        L5f:
            r5.R(r7)
            return
    }

    public void r0(java.lang.Object r1) {
            r0 = this;
            return
    }

    public void s0() {
            r0 = this;
            return
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean start() {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r0 = r0.get(r2)
            int r0 = r2.v0(r0)
            if (r0 == 0) goto L11
            r1 = 1
            if (r0 == r1) goto L10
            goto L0
        L10:
            return r1
        L11:
            r2 = 0
            return r2
    }

    public final void t0(Nj.C1694d0 r4) {
            r3 = this;
            Nj.B0 r0 = new Nj.B0
            r0.<init>()
            boolean r1 = r4.f13613a
            if (r1 == 0) goto La
            goto L10
        La:
            Nj.l0 r1 = new Nj.l0
            r1.<init>(r0)
            r0 = r1
        L10:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Nj.C1733x0.f13666a
            boolean r2 = r1.compareAndSet(r3, r4, r0)
            if (r2 == 0) goto L19
            goto L1f
        L19:
            java.lang.Object r1 = r1.get(r3)
            if (r1 == r4) goto L10
        L1f:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.o0()
            r1.append(r2)
            r2 = 123(0x7b, float:1.72E-43)
            r1.append(r2)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Nj.C1733x0.f13666a
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = w0(r2)
            r1.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            java.lang.String r3 = Nj.K.e(r3)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public boolean u(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r0.m0(r1)
            return r0
    }

    public final void u0(Nj.AbstractC1731w0 r4) {
            r3 = this;
            Nj.B0 r0 = new Nj.B0
            r0.<init>()
            r4.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.m.f22944b
            r1.set(r0, r4)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.m.f22943a
            r1.set(r0, r4)
        L12:
            java.lang.Object r2 = r1.get(r4)
            if (r2 == r4) goto L19
            goto L22
        L19:
            boolean r2 = r1.compareAndSet(r4, r4, r0)
            if (r2 == 0) goto L36
            r0.e(r4)
        L22:
            Uj.m r2 = r4.f()
        L26:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            boolean r1 = r0.compareAndSet(r3, r4, r2)
            if (r1 == 0) goto L2f
            return
        L2f:
            java.lang.Object r0 = r0.get(r3)
            if (r0 == r4) goto L26
            return
        L36:
            java.lang.Object r2 = r1.get(r4)
            if (r2 == r4) goto L19
            goto L12
    }

    public final int v0(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof Nj.C1694d0
            r1 = 1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Nj.C1733x0.f13666a
            if (r0 == 0) goto L22
            r0 = r5
            Nj.d0 r0 = (Nj.C1694d0) r0
            boolean r0 = r0.f13613a
            if (r0 == 0) goto Lf
            goto L3d
        Lf:
            Nj.d0 r0 = Nj.y0.f13685g
        L11:
            boolean r3 = r2.compareAndSet(r4, r5, r0)
            if (r3 == 0) goto L1b
            r4.s0()
            return r1
        L1b:
            java.lang.Object r3 = r2.get(r4)
            if (r3 == r5) goto L11
            goto L3b
        L22:
            boolean r0 = r5 instanceof Nj.C1710l0
            if (r0 == 0) goto L3d
            r0 = r5
            Nj.l0 r0 = (Nj.C1710l0) r0
            Nj.B0 r0 = r0.f13642a
        L2b:
            boolean r3 = r2.compareAndSet(r4, r5, r0)
            if (r3 == 0) goto L35
            r4.s0()
            return r1
        L35:
            java.lang.Object r3 = r2.get(r4)
            if (r3 == r5) goto L2b
        L3b:
            r4 = -1
            return r4
        L3d:
            r4 = 0
            return r4
    }

    @Override // Nj.F0
    public final java.util.concurrent.CancellationException w() {
            r4 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r0 = r0.get(r4)
            boolean r1 = r0 instanceof Nj.C1733x0.c
            r2 = 0
            if (r1 == 0) goto L13
            r1 = r0
            Nj.x0$c r1 = (Nj.C1733x0.c) r1
            java.lang.Throwable r1 = r1.c()
            goto L22
        L13:
            boolean r1 = r0 instanceof Nj.C1726u
            if (r1 == 0) goto L1d
            r1 = r0
            Nj.u r1 = (Nj.C1726u) r1
            java.lang.Throwable r1 = r1.f13662a
            goto L22
        L1d:
            boolean r1 = r0 instanceof Nj.InterfaceC1712m0
            if (r1 != 0) goto L3b
            r1 = r2
        L22:
            boolean r3 = r1 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L29
            r2 = r1
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L29:
            if (r2 != 0) goto L3a
            Nj.s0 r2 = new Nj.s0
            java.lang.String r0 = w0(r0)
            java.lang.String r3 = "Parent job is "
            java.lang.String r0 = r3.concat(r0)
            r2.<init>(r0, r1, r4)
        L3a:
            return r2
        L3b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot be cancelling child in this state: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
    }

    public final java.lang.Object x0(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            boolean r0 = r8 instanceof Nj.InterfaceC1712m0
            if (r0 != 0) goto L7
            Uj.y r7 = Nj.y0.f13679a
            return r7
        L7:
            boolean r0 = r8 instanceof Nj.C1694d0
            if (r0 != 0) goto Lf
            boolean r0 = r8 instanceof Nj.AbstractC1731w0
            if (r0 == 0) goto L41
        Lf:
            boolean r0 = r8 instanceof Nj.C1719q
            if (r0 != 0) goto L41
            boolean r0 = r9 instanceof Nj.C1726u
            if (r0 != 0) goto L41
            r0 = r8
            Nj.m0 r0 = (Nj.InterfaceC1712m0) r0
            boolean r8 = r9 instanceof Nj.InterfaceC1712m0
            if (r8 == 0) goto L28
            Nj.n0 r8 = new Nj.n0
            r1 = r9
            Nj.m0 r1 = (Nj.InterfaceC1712m0) r1
            r8.<init>(r1)
            r1 = r8
            goto L29
        L28:
            r1 = r9
        L29:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = Nj.C1733x0.f13666a
            boolean r2 = r8.compareAndSet(r7, r0, r1)
            if (r2 == 0) goto L38
            r7.r0(r9)
            r7.V(r0, r9)
            return r9
        L38:
            java.lang.Object r8 = r8.get(r7)
            if (r8 == r0) goto L29
            Uj.y r7 = Nj.y0.f13681c
            return r7
        L41:
            Nj.m0 r8 = (Nj.InterfaceC1712m0) r8
            Nj.B0 r0 = r7.g0(r8)
            if (r0 != 0) goto L4c
            Uj.y r7 = Nj.y0.f13681c
            return r7
        L4c:
            boolean r1 = r8 instanceof Nj.C1733x0.c
            r2 = 0
            if (r1 == 0) goto L55
            r1 = r8
            Nj.x0$c r1 = (Nj.C1733x0.c) r1
            goto L56
        L55:
            r1 = r2
        L56:
            if (r1 != 0) goto L5d
            Nj.x0$c r1 = new Nj.x0$c
            r1.<init>(r0, r2)
        L5d:
            kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
            r3.<init>()
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = Nj.C1733x0.c.f13673b     // Catch: java.lang.Throwable -> L99
            int r5 = r4.get(r1)     // Catch: java.lang.Throwable -> L99
            r6 = 1
            if (r5 != r6) goto L6e
            r5 = r6
            goto L6f
        L6e:
            r5 = 0
        L6f:
            if (r5 == 0) goto L75
            Uj.y r7 = Nj.y0.f13679a     // Catch: java.lang.Throwable -> L99
            monitor-exit(r1)
            return r7
        L75:
            r4.set(r1, r6)     // Catch: java.lang.Throwable -> L99
            if (r1 == r8) goto L8d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = Nj.C1733x0.f13666a     // Catch: java.lang.Throwable -> L99
        L7c:
            boolean r5 = r4.compareAndSet(r7, r8, r1)     // Catch: java.lang.Throwable -> L99
            if (r5 == 0) goto L83
            goto L8d
        L83:
            java.lang.Object r5 = r4.get(r7)     // Catch: java.lang.Throwable -> L99
            if (r5 == r8) goto L7c
            Uj.y r7 = Nj.y0.f13681c     // Catch: java.lang.Throwable -> L99
            monitor-exit(r1)
            return r7
        L8d:
            boolean r8 = r1.d()     // Catch: java.lang.Throwable -> L99
            boolean r4 = r9 instanceof Nj.C1726u     // Catch: java.lang.Throwable -> L99
            if (r4 == 0) goto L9b
            r4 = r9
            Nj.u r4 = (Nj.C1726u) r4     // Catch: java.lang.Throwable -> L99
            goto L9c
        L99:
            r7 = move-exception
            goto Le0
        L9b:
            r4 = r2
        L9c:
            if (r4 == 0) goto La3
            java.lang.Throwable r4 = r4.f13662a     // Catch: java.lang.Throwable -> L99
            r1.a(r4)     // Catch: java.lang.Throwable -> L99
        La3:
            java.lang.Throwable r4 = r1.c()     // Catch: java.lang.Throwable -> L99
            if (r8 != 0) goto Laa
            r2 = r4
        Laa:
            r3.f62969a = r2     // Catch: java.lang.Throwable -> L99
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L99
            monitor-exit(r1)
            if (r2 == 0) goto Lb4
            r7.q0(r0, r2)
        Lb4:
            Nj.q r8 = p0(r0)
            if (r8 == 0) goto Lc3
            boolean r8 = r7.y0(r1, r8, r9)
            if (r8 == 0) goto Lc3
            Uj.y r7 = Nj.y0.f13680b
            return r7
        Lc3:
            Uj.k r8 = new Uj.k
            r2 = 2
            r8.<init>(r2)
            r0.c(r8, r2)
            Nj.q r8 = p0(r0)
            if (r8 == 0) goto Ldb
            boolean r8 = r7.y0(r1, r8, r9)
            if (r8 == 0) goto Ldb
            Uj.y r7 = Nj.y0.f13680b
            return r7
        Ldb:
            java.lang.Object r7 = r7.X(r1, r9)
            return r7
        Le0:
            monitor-exit(r1)
            throw r7
    }

    public final boolean y0(Nj.C1733x0.c r10, Nj.C1719q r11, java.lang.Object r12) {
            r9 = this;
        L0:
            Nj.x0$b r2 = new Nj.x0$b
            r2.<init>(r9, r10, r11, r12)
            r7 = 0
            Nj.x0 r8 = r11.f13651e
            if (r8 == 0) goto Lf
            Nj.a0 r0 = r8.k0(r7, r2)
            goto L20
        Lf:
            Nj.v0 r0 = new Nj.v0
            java.lang.Class<Nj.w0> r3 = Nj.AbstractC1731w0.class
            java.lang.String r4 = "invoke"
            r1 = 1
            java.lang.String r5 = "invoke(Ljava/lang/Throwable;)V"
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Nj.a0 r0 = r8.S(r7, r7, r0)
        L20:
            Nj.D0 r1 = Nj.D0.f13562a
            if (r0 == r1) goto L26
            r9 = 1
            return r9
        L26:
            Nj.q r11 = p0(r11)
            if (r11 != 0) goto L0
            return r7
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean z() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r1 = r0.get(r1)
            boolean r1 = r1 instanceof Nj.InterfaceC1712m0
            r1 = r1 ^ 1
            return r1
    }
}
