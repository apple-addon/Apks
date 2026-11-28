package Yj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<R> implements Nj.InterfaceC1703i, Yj.f, Nj.W0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f27435f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f27436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayList f27437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f27438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Object f27440e;
    private volatile /* synthetic */ java.lang.Object state$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f27441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p308oi.q<java.lang.Object, Yj.f<?>, java.lang.Object, kotlin.Unit> f27442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.q<java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object> f27443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uj.y f27444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p020ai.InterfaceC2826f f27445e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p308oi.q<Yj.f<?>, java.lang.Object, java.lang.Object, p308oi.q<java.lang.Throwable, java.lang.Object, p108ei.e, kotlin.Unit>> f27446f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.Object f27447g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f27448h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Yj.d<R> f27449i;

        public a(Yj.d r1, java.lang.Object r2, p308oi.q r3, p308oi.q r4, Uj.y r5, p020ai.InterfaceC2826f r6, p308oi.q r7) {
                r0 = this;
                r0.<init>()
                r0.f27449i = r1
                r0.f27441a = r2
                r0.f27442b = r3
                r0.f27443c = r4
                r0.f27444d = r5
                r0.f27445e = r6
                r0.f27446f = r7
                r1 = -1
                r0.f27448h = r1
                return
        }

        public final void a() {
                r2 = this;
                java.lang.Object r0 = r2.f27447g
                boolean r1 = r0 instanceof Uj.v
                if (r1 == 0) goto L12
                Uj.v r0 = (Uj.v) r0
                int r1 = r2.f27448h
                Yj.d<R> r2 = r2.f27449i
                ei.e r2 = r2.f27436a
                r0.h(r1, r2)
                return
            L12:
                boolean r2 = r0 instanceof Nj.InterfaceC1688a0
                if (r2 == 0) goto L19
                Nj.a0 r0 = (Nj.InterfaceC1688a0) r0
                goto L1a
            L19:
                r0 = 0
            L1a:
                if (r0 == 0) goto L1f
                r0.dispose()
            L1f:
                return
        }
    }

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "state$volatile"
            java.lang.Class<Yj.d> r2 = Yj.d.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            Yj.d.f27435f = r0
            return
    }

    public d(p108ei.e r2) {
            r1 = this;
            r1.<init>()
            r1.f27436a = r2
            Uj.y r2 = Yj.g.f27454a
            r1.state$volatile = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 2
            r2.<init>(r0)
            r1.f27437b = r2
            r2 = -1
            r1.f27439d = r2
            Uj.y r2 = Yj.g.f27457d
            r1.f27440e = r2
            return
    }

    @Override // Nj.InterfaceC1703i
    public final void a(java.lang.Throwable r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = Yj.d.f27435f
            java.lang.Object r0 = r4.get(r3)
            Uj.y r1 = Yj.g.f27455b
            if (r0 != r1) goto Lb
            goto L17
        Lb:
            Uj.y r1 = Yj.g.f27456c
        Ld:
            boolean r2 = r4.compareAndSet(r3, r0, r1)
            if (r2 == 0) goto L34
            java.util.ArrayList r4 = r3.f27437b
            if (r4 != 0) goto L18
        L17:
            return
        L18:
            java.util.Iterator r4 = r4.iterator()
        L1c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r4.next()
            Yj.d$a r0 = (Yj.d.a) r0
            r0.a()
            goto L1c
        L2c:
            Uj.y r4 = Yj.g.f27457d
            r3.f27440e = r4
            r4 = 0
            r3.f27437b = r4
            return
        L34:
            java.lang.Object r2 = r4.get(r3)
            if (r2 == r0) goto Ld
            goto L0
    }

    @Override // Yj.f
    public final void b(java.lang.Object r1) {
            r0 = this;
            r0.f27440e = r1
            return
    }

    @Override // Nj.W0
    public final void c(Uj.v<?> r1, int r2) {
            r0 = this;
            r0.f27438c = r1
            r0.f27439d = r2
            return
    }

    @Override // Yj.f
    public final boolean d(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.j(r1, r2)
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final java.lang.Object e(p150gi.c r6) {
            r5 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Yj.d.f27435f
            java.lang.Object r1 = r0.get(r5)
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>"
            kotlin.jvm.internal.l.e(r1, r2)
            Yj.d$a r1 = (Yj.d.a) r1
            java.lang.Object r2 = r5.f27440e
            java.util.ArrayList r3 = r5.f27437b
            if (r3 != 0) goto L14
            goto L36
        L14:
            java.util.Iterator r3 = r3.iterator()
        L18:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2a
            java.lang.Object r4 = r3.next()
            Yj.d$a r4 = (Yj.d.a) r4
            if (r4 == r1) goto L18
            r4.a()
            goto L18
        L2a:
            Uj.y r3 = Yj.g.f27455b
            r0.set(r5, r3)
            Uj.y r0 = Yj.g.f27457d
            r5.f27440e = r0
            r0 = 0
            r5.f27437b = r0
        L36:
            oi.q<java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object> r5 = r1.f27443c
            java.lang.Object r0 = r1.f27441a
            Uj.y r3 = r1.f27444d
            java.lang.Object r5 = r5.invoke(r0, r3, r2)
            Uj.y r0 = Yj.g.f27458e
            ai.f r2 = r1.f27445e
            Uj.y r1 = r1.f27444d
            if (r1 != r0) goto L4f
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r5 = r2.invoke(r6)
            goto L55
        L4f:
            oi.p r2 = (p308oi.p) r2
            java.lang.Object r5 = r2.invoke(r5, r6)
        L55:
            return r5
    }

    public final java.lang.Object f(p150gi.c r10) {
            r9 = this;
            boolean r0 = r10 instanceof Yj.e
            if (r0 == 0) goto L13
            r0 = r10
            Yj.e r0 = (Yj.e) r0
            int r1 = r0.f27453d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27453d = r1
            goto L18
        L13:
            Yj.e r0 = new Yj.e
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f27451b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27453d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r10)
            return r10
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            Yj.d r9 = r0.f27450a
            p020ai.r.b(r10)
            goto Lc2
        L3a:
            p020ai.r.b(r10)
            r0.f27450a = r9
            r0.f27453d = r5
            Nj.l r10 = new Nj.l
            kotlin.coroutines.Continuation r2 = com.apple.android.music.library3.W.c(r0)
            r10.<init>(r5, r2)
            r10.s()
        L4d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Yj.d.f27435f
            java.lang.Object r6 = r2.get(r9)
            Uj.y r7 = Yj.g.f27454a
            if (r6 != r7) goto L68
        L57:
            boolean r7 = r2.compareAndSet(r9, r6, r10)
            if (r7 == 0) goto L61
            r10.v(r9)
            goto Lb4
        L61:
            java.lang.Object r7 = r2.get(r9)
            if (r7 == r6) goto L57
            goto L4d
        L68:
            boolean r8 = r6 instanceof java.util.List
            if (r8 == 0) goto L99
        L6c:
            boolean r8 = r2.compareAndSet(r9, r6, r7)
            if (r8 == 0) goto L92
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r2 = r6.iterator()
        L78:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L4d
            java.lang.Object r6 = r2.next()
            Yj.d$a r6 = r9.g(r6)
            kotlin.jvm.internal.l.d(r6)
            r6.f27447g = r3
            r7 = -1
            r6.f27448h = r7
            r9.i(r6, r5)
            goto L78
        L92:
            java.lang.Object r8 = r2.get(r9)
            if (r8 == r6) goto L6c
            goto L4d
        L99:
            boolean r2 = r6 instanceof Yj.d.a
            if (r2 == 0) goto Lce
            kotlin.Unit r2 = kotlin.Unit.f62964a
            Yj.d$a r6 = (Yj.d.a) r6
            java.lang.Object r5 = r9.f27440e
            oi.q<Yj.f<?>, java.lang.Object, java.lang.Object, oi.q<java.lang.Throwable, java.lang.Object, ei.e, kotlin.Unit>> r7 = r6.f27446f
            if (r7 == 0) goto Lb0
            Uj.y r6 = r6.f27444d
            java.lang.Object r5 = r7.invoke(r9, r6, r5)
            oi.q r5 = (p308oi.q) r5
            goto Lb1
        Lb0:
            r5 = r3
        Lb1:
            r10.E(r2, r5)
        Lb4:
            java.lang.Object r10 = r10.r()
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r10 != r2) goto Lbd
            goto Lbf
        Lbd:
            kotlin.Unit r10 = kotlin.Unit.f62964a
        Lbf:
            if (r10 != r1) goto Lc2
            goto Lcc
        Lc2:
            r0.f27450a = r3
            r0.f27453d = r4
            java.lang.Object r9 = r9.e(r0)
            if (r9 != r1) goto Lcd
        Lcc:
            return r1
        Lcd:
            return r9
        Lce:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r10.<init>(r0)
            r10.append(r6)
            java.lang.String r10 = r10.toString()
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    public final Yj.d<R>.a g(java.lang.Object r4) {
            r3 = this;
            java.util.ArrayList r3 = r3.f27437b
            r0 = 0
            if (r3 != 0) goto L6
            return r0
        L6:
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r3.next()
            r2 = r1
            Yj.d$a r2 = (Yj.d.a) r2
            java.lang.Object r2 = r2.f27441a
            if (r2 != r4) goto La
            r0 = r1
        L1c:
            Yj.d$a r0 = (Yj.d.a) r0
            if (r0 == 0) goto L21
            return r0
        L21:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Clause with object "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " is not found"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final <Q> void h(Yj.c r9, p308oi.p<? super Q, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r10) {
            r8 = this;
            Yj.d$a r0 = new Yj.d$a
            Pj.c r2 = r9.f27432a
            oi.q r3 = r9.b()
            oi.q r4 = r9.a()
            r5 = 0
            r7 = 0
            r1 = r8
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8 = 0
            r1.i(r0, r8)
            return
    }

    public final void i(Yj.d<R>.a r5, boolean r6) {
            r4 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Yj.d.f27435f
            java.lang.Object r1 = r0.get(r4)
            boolean r1 = r1 instanceof Yj.d.a
            if (r1 == 0) goto Lb
            return
        Lb:
            java.lang.Object r1 = r5.f27441a
            if (r6 != 0) goto L40
            java.util.ArrayList r2 = r4.f27437b
            kotlin.jvm.internal.l.d(r2)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L1b
            goto L40
        L1b:
            java.util.Iterator r2 = r2.iterator()
        L1f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L40
            java.lang.Object r3 = r2.next()
            Yj.d$a r3 = (Yj.d.a) r3
            java.lang.Object r3 = r3.f27441a
            if (r3 == r1) goto L30
            goto L1f
        L30:
            java.lang.String r4 = "Cannot use select clauses on the same object: "
            java.lang.String r4 = G4.A.b(r1, r4)
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L40:
            Uj.y r2 = r5.f27444d
            oi.q<java.lang.Object, Yj.f<?>, java.lang.Object, kotlin.Unit> r3 = r5.f27442b
            r3.invoke(r1, r4, r2)
            java.lang.Object r1 = r4.f27440e
            Uj.y r2 = Yj.g.f27457d
            if (r1 != r2) goto L66
            if (r6 != 0) goto L57
            java.util.ArrayList r6 = r4.f27437b
            kotlin.jvm.internal.l.d(r6)
            r6.add(r5)
        L57:
            java.lang.Object r6 = r4.f27438c
            r5.f27447g = r6
            int r6 = r4.f27439d
            r5.f27448h = r6
            r5 = 0
            r4.f27438c = r5
            r5 = -1
            r4.f27439d = r5
            return
        L66:
            r0.set(r4, r5)
            return
    }

    public final int j(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Yj.d.f27435f
            java.lang.Object r1 = r0.get(r6)
            boolean r2 = r1 instanceof Nj.InterfaceC1705j
            r3 = 2
            if (r2 == 0) goto L43
            Yj.d$a r2 = r6.g(r7)
            if (r2 != 0) goto L12
            goto L0
        L12:
            oi.q<Yj.f<?>, java.lang.Object, java.lang.Object, oi.q<java.lang.Throwable, java.lang.Object, ei.e, kotlin.Unit>> r4 = r2.f27446f
            if (r4 == 0) goto L1f
            Uj.y r5 = r2.f27444d
            java.lang.Object r4 = r4.invoke(r6, r5, r8)
            oi.q r4 = (p308oi.q) r4
            goto L20
        L1f:
            r4 = 0
        L20:
            boolean r5 = r0.compareAndSet(r6, r1, r2)
            if (r5 == 0) goto L3c
            Nj.j r1 = (Nj.InterfaceC1705j) r1
            r6.f27440e = r8
            kotlin.Unit r7 = kotlin.Unit.f62964a
            Uj.y r7 = r1.f(r7, r4)
            if (r7 != 0) goto L37
            Uj.y r7 = Yj.g.f27457d
            r6.f27440e = r7
            return r3
        L37:
            r1.N(r7)
            r6 = 0
            return r6
        L3c:
            java.lang.Object r5 = r0.get(r6)
            if (r5 == r1) goto L20
            goto L0
        L43:
            Uj.y r2 = Yj.g.f27455b
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 != 0) goto La6
            boolean r2 = r1 instanceof Yj.d.a
            if (r2 == 0) goto L50
            goto La6
        L50:
            Uj.y r2 = Yj.g.f27456c
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L59
            return r3
        L59:
            Uj.y r2 = Yj.g.f27454a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L73
            java.util.List r2 = Bd.c.l(r7)
        L65:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L6c
            goto L84
        L6c:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L65
            goto L0
        L73:
            boolean r2 = r1 instanceof java.util.List
            if (r2 == 0) goto L8e
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.ArrayList r2 = p042bi.v.v0(r7, r2)
        L7e:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L86
        L84:
            r6 = 1
            return r6
        L86:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L7e
            goto L0
        L8e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Unexpected state: "
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        La6:
            r6 = 3
            return r6
    }
}
