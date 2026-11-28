package Nj;

/* JADX INFO: renamed from: Nj.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1709l<T> extends Nj.W<T> implements Nj.InterfaceC1705j<T>, p150gi.d, Nj.W0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f13637f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13638g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13639h = null;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ java.lang.Object _parentHandle$volatile;
    private volatile /* synthetic */ java.lang.Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.coroutines.Continuation<T> f13640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p108ei.e f13641e;

    static {
            java.lang.String r0 = "_decisionAndIndex$volatile"
            java.lang.Class<Nj.l> r1 = Nj.C1709l.class
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r1, r0)
            Nj.C1709l.f13637f = r0
            java.lang.String r0 = "_state$volatile"
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Nj.C1709l.f13638g = r0
            java.lang.String r0 = "_parentHandle$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Nj.C1709l.f13639h = r0
            return
    }

    public C1709l(int r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f13640d = r2
            ei.e r1 = r2.getContext()
            r0.f13641e = r1
            r1 = 536870911(0x1fffffff, float:1.0842021E-19)
            r0._decisionAndIndex$volatile = r1
            Nj.b r1 = Nj.C1689b.f13600a
            r0._state$volatile = r1
            return
    }

    public static java.lang.Object D(Nj.E0 r6, java.lang.Object r7, int r8, p308oi.q r9) {
            boolean r0 = r7 instanceof Nj.C1726u
            if (r0 == 0) goto L5
            return r7
        L5:
            r0 = 1
            if (r8 == r0) goto Ld
            r0 = 2
            if (r8 != r0) goto Lc
            goto Ld
        Lc:
            return r7
        Ld:
            if (r9 != 0) goto L14
            boolean r8 = r6 instanceof Nj.InterfaceC1703i
            if (r8 != 0) goto L14
            return r7
        L14:
            Nj.t r0 = new Nj.t
            boolean r8 = r6 instanceof Nj.InterfaceC1703i
            if (r8 == 0) goto L1e
            Nj.i r6 = (Nj.InterfaceC1703i) r6
        L1c:
            r2 = r6
            goto L20
        L1e:
            r6 = 0
            goto L1c
        L20:
            r5 = 16
            r4 = 0
            r1 = r7
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static void y(Nj.E0 r3, java.lang.Object r4) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "It's prohibited to register multiple handlers, tried to register "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ", already has "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public final void A() {
            r5 = this;
            kotlin.coroutines.Continuation<T> r0 = r5.f13640d
            boolean r1 = r0 instanceof Uj.C2508g
            r2 = 0
            if (r1 == 0) goto La
            Uj.g r0 = (Uj.C2508g) r0
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L63
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.C2508g.f22926h
            java.lang.Object r3 = r1.get(r0)
            Uj.y r4 = Uj.C2509h.f22932b
            if (r3 != r4) goto L25
        L17:
            boolean r3 = r1.compareAndSet(r0, r4, r5)
            if (r3 == 0) goto L1e
            goto L32
        L1e:
            java.lang.Object r3 = r1.get(r0)
            if (r3 == r4) goto L17
            goto Ld
        L25:
            boolean r4 = r3 instanceof java.lang.Throwable
            if (r4 == 0) goto L4b
        L29:
            boolean r4 = r1.compareAndSet(r0, r3, r2)
            if (r4 == 0) goto L3c
            r2 = r3
            java.lang.Throwable r2 = (java.lang.Throwable) r2
        L32:
            if (r2 != 0) goto L35
            goto L63
        L35:
            r5.n()
            r5.q(r2)
            return
        L3c:
            java.lang.Object r4 = r1.get(r0)
            if (r4 != r3) goto L43
            goto L29
        L43:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            r5.<init>(r0)
            throw r5
        L4b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Inconsistent state "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L63:
            return
    }

    public final <R> void B(R r5, int r6, p308oi.q<? super java.lang.Throwable, ? super R, ? super p108ei.e, kotlin.Unit> r7) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r1 = r0.get(r4)
            boolean r2 = r1 instanceof Nj.E0
            if (r2 == 0) goto L2b
            r2 = r1
            Nj.E0 r2 = (Nj.E0) r2
            java.lang.Object r2 = D(r2, r5, r6, r7)
        L11:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L24
            boolean r5 = r4.x()
            if (r5 != 0) goto L20
            r4.n()
        L20:
            r4.o(r6)
            return
        L24:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L11
            goto L0
        L2b:
            boolean r6 = r1 instanceof Nj.C1713n
            if (r6 == 0) goto L46
            Nj.n r1 = (Nj.C1713n) r1
            r1.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r6 = Nj.C1713n.f13644c
            r0 = 0
            r2 = 1
            boolean r6 = r6.compareAndSet(r1, r0, r2)
            if (r6 == 0) goto L46
            if (r7 == 0) goto L45
            java.lang.Throwable r6 = r1.f13662a
            r4.l(r7, r6, r5)
        L45:
            return
        L46:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Already resumed, but proposed with update "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public final void C(Nj.C r4, kotlin.Unit r5) {
            r3 = this;
            kotlin.coroutines.Continuation<T> r0 = r3.f13640d
            boolean r1 = r0 instanceof Uj.C2508g
            r2 = 0
            if (r1 == 0) goto La
            Uj.g r0 = (Uj.C2508g) r0
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L10
            Nj.C r0 = r0.f22927d
            goto L11
        L10:
            r0 = r2
        L11:
            if (r0 != r4) goto L15
            r4 = 4
            goto L17
        L15:
            int r4 = r3.f13592c
        L17:
            r3.B(r5, r4, r2)
            return
    }

    @Override // Nj.InterfaceC1705j
    public final <R extends T> void E(R r2, p308oi.q<? super java.lang.Throwable, ? super R, ? super p108ei.e, kotlin.Unit> r3) {
            r1 = this;
            int r0 = r1.f13592c
            r1.B(r2, r0, r3)
            return
    }

    public final Uj.y F(java.lang.Object r6, p308oi.q r7) {
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r1 = r0.get(r5)
            boolean r2 = r1 instanceof Nj.E0
            Uj.y r3 = Nj.C1711m.f13643a
            if (r2 == 0) goto L2c
            r2 = r1
            Nj.E0 r2 = (Nj.E0) r2
            int r4 = r5.f13592c
            java.lang.Object r2 = D(r2, r6, r4, r7)
        L15:
            boolean r4 = r0.compareAndSet(r5, r1, r2)
            if (r4 == 0) goto L25
            boolean r6 = r5.x()
            if (r6 != 0) goto L24
            r5.n()
        L24:
            return r3
        L25:
            java.lang.Object r4 = r0.get(r5)
            if (r4 == r1) goto L15
            goto L0
        L2c:
            boolean r5 = r1 instanceof Nj.C1724t
            r5 = 0
            return r5
    }

    @Override // Nj.InterfaceC1705j
    public final void N(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.f13592c
            r0.o(r1)
            return
    }

    @Override // Nj.W
    public final void a(java.util.concurrent.CancellationException r8) {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof Nj.E0
            if (r1 != 0) goto L61
            boolean r1 = r2 instanceof Nj.C1726u
            if (r1 == 0) goto Lf
            goto L58
        Lf:
            boolean r1 = r2 instanceof Nj.C1724t
            if (r1 == 0) goto L48
            r1 = r2
            Nj.t r1 = (Nj.C1724t) r1
            java.lang.Throwable r3 = r1.f13659e
            if (r3 != 0) goto L40
            r3 = 15
            r4 = 0
            Nj.t r3 = Nj.C1724t.a(r1, r4, r8, r3)
        L21:
            boolean r4 = r0.compareAndSet(r7, r2, r3)
            if (r4 == 0) goto L38
            Nj.i r0 = r1.f13656b
            if (r0 == 0) goto L2e
            r7.k(r0, r8)
        L2e:
            oi.q<java.lang.Throwable, R, ei.e, kotlin.Unit> r0 = r1.f13657c
            if (r0 == 0) goto L58
            R r1 = r1.f13655a
            r7.l(r0, r8, r1)
            return
        L38:
            java.lang.Object r4 = r0.get(r7)
            if (r4 == r2) goto L21
            r5 = r8
            goto L5f
        L40:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Must be called at most once"
            r7.<init>(r8)
            throw r7
        L48:
            Nj.t r1 = new Nj.t
            r3 = 0
            r4 = 0
            r6 = 14
            r5 = r8
            r1.<init>(r2, r3, r4, r5, r6)
        L52:
            boolean r8 = r0.compareAndSet(r7, r2, r1)
            if (r8 == 0) goto L59
        L58:
            return
        L59:
            java.lang.Object r8 = r0.get(r7)
            if (r8 == r2) goto L52
        L5f:
            r8 = r5
            goto L0
        L61:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Not completed"
            r7.<init>(r8)
            throw r7
    }

    @Override // Nj.W
    public final kotlin.coroutines.Continuation<T> b() {
            r0 = this;
            kotlin.coroutines.Continuation<T> r0 = r0.f13640d
            return r0
    }

    @Override // Nj.W0
    public final void c(Uj.v<?> r5, int r6) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Nj.C1709l.f13637f
            int r1 = r0.get(r4)
            r2 = 536870911(0x1fffffff, float:1.0842021E-19)
            r3 = r1 & r2
            if (r3 != r2) goto L1c
            int r2 = r1 >> 29
            int r2 = r2 << 29
            int r2 = r2 + r6
            boolean r0 = r0.compareAndSet(r4, r1, r2)
            if (r0 == 0) goto L0
            r4.v(r5)
            return
        L1c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "invokeOnCancellation should be called at most once"
            r4.<init>(r5)
            throw r4
    }

    @Override // Nj.InterfaceC1705j
    public final void d(p308oi.l r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f13592c
            Nj.k r1 = new Nj.k
            r1.<init>(r3)
            r2.B(r4, r0, r1)
            return
    }

    @Override // Nj.W
    public final java.lang.Throwable e(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r0 = super.e(r1)
            if (r0 == 0) goto L7
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // Nj.InterfaceC1705j
    public final Uj.y f(java.lang.Object r1, p308oi.q r2) {
            r0 = this;
            Uj.y r0 = r0.F(r1, r2)
            return r0
    }

    @Override // Nj.InterfaceC1705j
    public final Uj.y g(java.lang.Object r2) {
            r1 = this;
            r0 = 0
            Uj.y r1 = r1.F(r2, r0)
            return r1
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
            r1 = this;
            kotlin.coroutines.Continuation<T> r1 = r1.f13640d
            boolean r0 = r1 instanceof p150gi.d
            if (r0 == 0) goto L9
            gi.d r1 = (p150gi.d) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            ei.e r0 = r0.f13641e
            return r0
    }

    @Override // Nj.W
    public final <T> T h(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof Nj.C1724t
            if (r0 == 0) goto L9
            Nj.t r1 = (Nj.C1724t) r1
            R r0 = r1.f13655a
            return r0
        L9:
            return r1
    }

    @Override // Nj.InterfaceC1705j
    public final boolean isActive() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r1 = r0.get(r1)
            boolean r1 = r1 instanceof Nj.E0
            return r1
    }

    @Override // Nj.W
    public final java.lang.Object j() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r1 = r0.get(r1)
            return r1
    }

    public final void k(Nj.InterfaceC1703i r3, java.lang.Throwable r4) {
            r2 = this;
            r3.a(r4)     // Catch: java.lang.Throwable -> L4
            return
        L4:
            r3 = move-exception
            Nj.v r4 = new Nj.v
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception in invokeOnCancellation handler for "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0, r3)
            ei.e r2 = r2.f13641e
            Nj.E.a(r2, r4)
            return
    }

    public final <R> void l(p308oi.q<? super java.lang.Throwable, ? super R, ? super p108ei.e, kotlin.Unit> r3, java.lang.Throwable r4, R r5) {
            r2 = this;
            ei.e r0 = r2.f13641e
            r3.invoke(r4, r5, r0)     // Catch: java.lang.Throwable -> L6
            return
        L6:
            r3 = move-exception
            Nj.v r4 = new Nj.v
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception in resume onCancellation handler for "
            r5.<init>(r1)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r4.<init>(r2, r3)
            Nj.E.a(r0, r4)
            return
    }

    public final void m(Uj.v<?> r4, java.lang.Throwable r5) {
            r3 = this;
            ei.e r5 = r3.f13641e
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Nj.C1709l.f13637f
            int r0 = r0.get(r3)
            r1 = 536870911(0x1fffffff, float:1.0842021E-19)
            r0 = r0 & r1
            if (r0 == r1) goto L2a
            r4.h(r0, r5)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r4 = move-exception
            Nj.v r0 = new Nj.v
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Exception in invokeOnCancellation handler for "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3, r4)
            Nj.E.a(r5, r0)
            return
        L2a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "The index for Segment.onCancellation(..) is broken"
            r3.<init>(r4)
            throw r3
    }

    public final void n() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13639h
            java.lang.Object r1 = r0.get(r2)
            Nj.a0 r1 = (Nj.InterfaceC1688a0) r1
            if (r1 != 0) goto Lb
            return
        Lb:
            r1.dispose()
            Nj.D0 r1 = Nj.D0.f13562a
            r0.set(r2, r1)
            return
    }

    public final void o(int r7) {
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Nj.C1709l.f13637f
            int r1 = r0.get(r6)
            int r2 = r1 >> 29
            if (r2 == 0) goto L7c
            r0 = 1
            if (r2 != r0) goto L74
            r1 = 4
            r2 = 0
            if (r7 != r1) goto L13
            r1 = r0
            goto L14
        L13:
            r1 = r2
        L14:
            kotlin.coroutines.Continuation<T> r3 = r6.f13640d
            if (r1 != 0) goto L70
            boolean r4 = r3 instanceof Uj.C2508g
            if (r4 == 0) goto L70
            r4 = 2
            if (r7 == r0) goto L24
            if (r7 != r4) goto L22
            goto L24
        L22:
            r7 = r2
            goto L25
        L24:
            r7 = r0
        L25:
            int r5 = r6.f13592c
            if (r5 == r0) goto L2b
            if (r5 != r4) goto L2c
        L2b:
            r2 = r0
        L2c:
            if (r7 != r2) goto L70
            r7 = r3
            Uj.g r7 = (Uj.C2508g) r7
            Nj.C r1 = r7.f22927d
            gi.c r7 = r7.f22928e
            ei.e r7 = r7.getContext()
            boolean r2 = Uj.C2509h.c(r1, r7)
            if (r2 == 0) goto L43
            Uj.C2509h.b(r1, r7, r6)
            return
        L43:
            Nj.e0 r7 = Nj.N0.a()
            long r1 = r7.f13617b
            r4 = 4294967296(0x100000000, double:2.121995791E-314)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 < 0) goto L56
            r7.A0(r6)
            return
        L56:
            r7.D0(r0)
            Ij.b.g(r6, r3, r0)     // Catch: java.lang.Throwable -> L66
        L5c:
            boolean r1 = r7.M0()     // Catch: java.lang.Throwable -> L66
            if (r1 != 0) goto L5c
        L62:
            r7.z0(r0)
            goto L89
        L66:
            r1 = move-exception
            r6.i(r1)     // Catch: java.lang.Throwable -> L6b
            goto L62
        L6b:
            r6 = move-exception
            r7.z0(r0)
            throw r6
        L70:
            Ij.b.g(r6, r3, r1)
            return
        L74:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Already resumed"
            r6.<init>(r7)
            throw r6
        L7c:
            r2 = 536870911(0x1fffffff, float:1.0842021E-19)
            r2 = r2 & r1
            r3 = 1073741824(0x40000000, float:2.0)
            int r3 = r3 + r2
            boolean r0 = r0.compareAndSet(r6, r1, r3)
            if (r0 == 0) goto L0
        L89:
            return
    }

    public java.lang.Throwable p(Nj.C1733x0 r1) {
            r0 = this;
            java.util.concurrent.CancellationException r0 = r1.i()
            return r0
    }

    @Override // Nj.InterfaceC1705j
    public final boolean q(java.lang.Throwable r9) {
            r8 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r1 = r0.get(r8)
            boolean r2 = r1 instanceof Nj.E0
            r3 = 0
            if (r2 != 0) goto Lc
            return r3
        Lc:
            Nj.n r2 = new Nj.n
            boolean r4 = r1 instanceof Nj.InterfaceC1703i
            r5 = 1
            if (r4 != 0) goto L17
            boolean r4 = r1 instanceof Uj.v
            if (r4 == 0) goto L18
        L17:
            r3 = r5
        L18:
            if (r9 != 0) goto L33
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Continuation "
            r6.<init>(r7)
            r6.append(r8)
            java.lang.String r7 = " was cancelled normally"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r4.<init>(r6)
            goto L34
        L33:
            r4 = r9
        L34:
            r2.<init>(r4, r3)
        L37:
            boolean r3 = r0.compareAndSet(r8, r1, r2)
            if (r3 == 0) goto L62
            r0 = r1
            Nj.E0 r0 = (Nj.E0) r0
            boolean r2 = r0 instanceof Nj.InterfaceC1703i
            if (r2 == 0) goto L4a
            Nj.i r1 = (Nj.InterfaceC1703i) r1
            r8.k(r1, r9)
            goto L53
        L4a:
            boolean r0 = r0 instanceof Uj.v
            if (r0 == 0) goto L53
            Uj.v r1 = (Uj.v) r1
            r8.m(r1, r9)
        L53:
            boolean r9 = r8.x()
            if (r9 != 0) goto L5c
            r8.n()
        L5c:
            int r9 = r8.f13592c
            r8.o(r9)
            return r5
        L62:
            java.lang.Object r3 = r0.get(r8)
            if (r3 == r1) goto L37
            goto L0
    }

    public final java.lang.Object r() {
            r5 = this;
            boolean r0 = r5.x()
        L4:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Nj.C1709l.f13637f
            int r2 = r1.get(r5)
            int r3 = r2 >> 29
            if (r3 == 0) goto L54
            r1 = 2
            if (r3 != r1) goto L4c
            if (r0 == 0) goto L16
            r5.A()
        L16:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r0 = r0.get(r5)
            boolean r2 = r0 instanceof Nj.C1726u
            if (r2 != 0) goto L47
            int r2 = r5.f13592c
            r3 = 1
            if (r2 == r3) goto L27
            if (r2 != r1) goto L42
        L27:
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            ei.e r2 = r5.f13641e
            ei.e$a r1 = r2.get(r1)
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            if (r1 == 0) goto L42
            boolean r2 = r1.isActive()
            if (r2 == 0) goto L3a
            goto L42
        L3a:
            java.util.concurrent.CancellationException r0 = r1.i()
            r5.a(r0)
            throw r0
        L42:
            java.lang.Object r5 = r5.h(r0)
            return r5
        L47:
            Nj.u r0 = (Nj.C1726u) r0
            java.lang.Throwable r5 = r0.f13662a
            throw r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Already suspended"
            r5.<init>(r0)
            throw r5
        L54:
            r3 = 536870911(0x1fffffff, float:1.0842021E-19)
            r3 = r3 & r2
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            int r4 = r4 + r3
            boolean r1 = r1.compareAndSet(r5, r2, r4)
            if (r1 == 0) goto L4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Nj.C1709l.f13639h
            java.lang.Object r1 = r1.get(r5)
            Nj.a0 r1 = (Nj.InterfaceC1688a0) r1
            if (r1 != 0) goto L6e
            r5.t()
        L6e:
            if (r0 == 0) goto L73
            r5.A()
        L73:
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            return r5
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r0 = p020ai.q.a(r3)
            if (r0 != 0) goto L7
            goto Ld
        L7:
            Nj.u r3 = new Nj.u
            r1 = 0
            r3.<init>(r0, r1)
        Ld:
            int r0 = r2.f13592c
            r1 = 0
            r2.B(r3, r0, r1)
            return
    }

    public final void s() {
            r2 = this;
            Nj.a0 r0 = r2.t()
            if (r0 != 0) goto L7
            goto L17
        L7:
            boolean r1 = r2.w()
            if (r1 == 0) goto L17
            r0.dispose()
            Nj.D0 r0 = Nj.D0.f13562a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Nj.C1709l.f13639h
            r1.set(r2, r0)
        L17:
            return
    }

    public final Nj.InterfaceC1688a0 t() {
            r4 = this;
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e r1 = r4.f13641e
            ei.e$a r0 = r1.get(r0)
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            Nj.o r2 = new Nj.o
            r2.<init>(r4)
            Nj.a0 r0 = Nj.C1727u0.l(r0, r2)
        L17:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Nj.C1709l.f13639h
            boolean r3 = r2.compareAndSet(r4, r1, r0)
            if (r3 == 0) goto L20
            goto L26
        L20:
            java.lang.Object r2 = r2.get(r4)
            if (r2 == 0) goto L17
        L26:
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.z()
            r0.append(r1)
            r1 = 40
            r0.append(r1)
            kotlin.coroutines.Continuation<T> r1 = r3.f13640d
            java.lang.String r1 = Nj.K.l(r1)
            r0.append(r1)
            java.lang.String r1 = "){"
            r0.append(r1)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Nj.C1709l.f13638g
            java.lang.Object r1 = r1.get(r3)
            boolean r2 = r1 instanceof Nj.E0
            if (r2 == 0) goto L2c
            java.lang.String r1 = "Active"
            goto L35
        L2c:
            boolean r1 = r1 instanceof Nj.C1713n
            if (r1 == 0) goto L33
            java.lang.String r1 = "Cancelled"
            goto L35
        L33:
            java.lang.String r1 = "Completed"
        L35:
            r0.append(r1)
            java.lang.String r1 = "}@"
            r0.append(r1)
            java.lang.String r3 = Nj.K.e(r3)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public final void u(p308oi.l<? super java.lang.Throwable, kotlin.Unit> r2) {
            r1 = this;
            Nj.i$a r0 = new Nj.i$a
            r0.<init>(r2)
            r1.v(r0)
            return
    }

    public final void v(Nj.E0 r8) {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof Nj.C1689b
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r7, r2, r8)
            if (r1 == 0) goto L12
            goto Lae
        L12:
            java.lang.Object r1 = r0.get(r7)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof Nj.InterfaceC1703i
            r3 = 0
            if (r1 != 0) goto Lb7
            boolean r1 = r2 instanceof Uj.v
            if (r1 != 0) goto Lb7
            boolean r1 = r2 instanceof Nj.C1726u
            if (r1 == 0) goto L5b
            r0 = r2
            Nj.u r0 = (Nj.C1726u) r0
            r0.getClass()
            r1 = 1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = Nj.C1726u.f13661b
            r5 = 0
            boolean r1 = r4.compareAndSet(r0, r5, r1)
            if (r1 == 0) goto L57
            boolean r1 = r2 instanceof Nj.C1713n
            if (r1 == 0) goto Lae
            if (r2 == 0) goto L3d
            goto L3e
        L3d:
            r0 = r3
        L3e:
            if (r0 == 0) goto L42
            java.lang.Throwable r3 = r0.f13662a
        L42:
            boolean r0 = r8 instanceof Nj.InterfaceC1703i
            if (r0 == 0) goto L4c
            Nj.i r8 = (Nj.InterfaceC1703i) r8
            r7.k(r8, r3)
            return
        L4c:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>"
            kotlin.jvm.internal.l.e(r8, r0)
            Uj.v r8 = (Uj.v) r8
            r7.m(r8, r3)
            return
        L57:
            y(r8, r2)
            throw r3
        L5b:
            boolean r1 = r2 instanceof Nj.C1724t
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler"
            if (r1 == 0) goto L94
            r1 = r2
            Nj.t r1 = (Nj.C1724t) r1
            Nj.i r5 = r1.f13656b
            if (r5 != 0) goto L90
            boolean r5 = r8 instanceof Uj.v
            if (r5 == 0) goto L6d
            return
        L6d:
            kotlin.jvm.internal.l.e(r8, r4)
            r4 = r8
            Nj.i r4 = (Nj.InterfaceC1703i) r4
            java.lang.Throwable r5 = r1.f13659e
            if (r5 == 0) goto L7b
            r7.k(r4, r5)
            return
        L7b:
            r5 = 29
            Nj.t r1 = Nj.C1724t.a(r1, r4, r3, r5)
        L81:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L88
            goto Lae
        L88:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L81
            goto L0
        L90:
            y(r8, r2)
            throw r3
        L94:
            boolean r1 = r8 instanceof Uj.v
            if (r1 == 0) goto L99
            return
        L99:
            kotlin.jvm.internal.l.e(r8, r4)
            r3 = r8
            Nj.i r3 = (Nj.InterfaceC1703i) r3
            Nj.t r1 = new Nj.t
            r4 = 0
            r5 = 0
            r6 = 28
            r1.<init>(r2, r3, r4, r5, r6)
        La8:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto Laf
        Lae:
            return
        Laf:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto La8
            goto L0
        Lb7:
            y(r8, r2)
            throw r3
    }

    public final boolean w() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r1 = r0.get(r1)
            boolean r1 = r1 instanceof Nj.E0
            r1 = r1 ^ 1
            return r1
    }

    public final boolean x() {
            r2 = this;
            int r0 = r2.f13592c
            r1 = 2
            if (r0 != r1) goto L18
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>"
            kotlin.coroutines.Continuation<T> r2 = r2.f13640d
            kotlin.jvm.internal.l.e(r2, r0)
            Uj.g r2 = (Uj.C2508g) r2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.C2508g.f22926h
            java.lang.Object r2 = r0.get(r2)
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    public java.lang.String z() {
            r0 = this;
            java.lang.String r0 = "CancellableContinuation"
            return r0
    }
}
