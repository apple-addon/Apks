package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y0<T> extends Rj.AbstractC2044b<Qj.A0> implements Qj.j0<T>, Qj.InterfaceC1832g, Rj.r<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f16262f = null;
    private volatile /* synthetic */ java.lang.Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16263e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {389, 401, 406}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.y0 f16264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Qj.InterfaceC1833h f16265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Qj.A0 f16266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Nj.InterfaceC1721r0 f16267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.Object f16268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Qj.y0<T> f16270g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f16271h;

        public a(Qj.y0<T> r1, kotlin.coroutines.Continuation<? super Qj.y0.a> r2) {
                r0 = this;
                r0.f16270g = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16269f = r2
                int r2 = r1.f16271h
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16271h = r2
                Qj.y0<T> r2 = r1.f16270g
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "_state$volatile"
            java.lang.Class<Qj.y0> r2 = Qj.y0.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            Qj.y0.f16262f = r0
            return
    }

    public y0(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0._state$volatile = r1
            return
    }

    @Override // Qj.i0
    public final boolean a(T r1) {
            r0 = this;
            r0.setValue(r1)
            r0 = 1
            return r0
    }

    @Override // Rj.r
    public final Qj.InterfaceC1832g<T> c(p108ei.e r2, int r3, Pj.a r4) {
            r1 = this;
            if (r3 < 0) goto L6
            r0 = 2
            if (r3 >= r0) goto L6
            goto L9
        L6:
            r0 = -2
            if (r3 != r0) goto Le
        L9:
            Pj.a r0 = Pj.a.DROP_OLDEST
            if (r4 != r0) goto Le
            return r1
        Le:
            Qj.g r1 = Qj.q0.d(r1, r2, r3, r4)
            return r1
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r14, kotlin.coroutines.Continuation<?> r15) {
            r13 = this;
            boolean r0 = r15 instanceof Qj.y0.a
            if (r0 == 0) goto L13
            r0 = r15
            Qj.y0$a r0 = (Qj.y0.a) r0
            int r1 = r0.f16271h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16271h = r1
            goto L18
        L13:
            Qj.y0$a r0 = new Qj.y0$a
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f16269f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16271h
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L63
            if (r2 == r6) goto L54
            if (r2 == r5) goto L45
            if (r2 != r4) goto L3d
            java.lang.Object r13 = r0.f16268e
            Nj.r0 r14 = r0.f16267d
            Qj.A0 r2 = r0.f16266c
            Qj.h r7 = r0.f16265b
            Qj.y0 r8 = r0.f16264a
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L3a
            r15 = r13
            r13 = r8
            goto L93
        L3a:
            r13 = move-exception
            goto L118
        L3d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L45:
            java.lang.Object r13 = r0.f16268e
            Nj.r0 r14 = r0.f16267d
            Qj.A0 r2 = r0.f16266c
            Qj.h r7 = r0.f16265b
            Qj.y0 r8 = r0.f16264a
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L3a
            goto Lcc
        L54:
            Qj.A0 r2 = r0.f16266c
            Qj.h r14 = r0.f16265b
            Qj.y0 r13 = r0.f16264a
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L5e
            goto L84
        L5e:
            r14 = move-exception
            r8 = r13
            r13 = r14
            goto L118
        L63:
            p020ai.r.b(r15)
            Rj.d r15 = r13.e()
            r2 = r15
            Qj.A0 r2 = (Qj.A0) r2
            boolean r15 = r14 instanceof Qj.C0     // Catch: java.lang.Throwable -> L5e
            if (r15 == 0) goto L84
            r15 = r14
            Qj.C0 r15 = (Qj.C0) r15     // Catch: java.lang.Throwable -> L5e
            r0.f16264a = r13     // Catch: java.lang.Throwable -> L5e
            r0.f16265b = r14     // Catch: java.lang.Throwable -> L5e
            r0.f16266c = r2     // Catch: java.lang.Throwable -> L5e
            r0.f16271h = r6     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r15 = r15.c(r0)     // Catch: java.lang.Throwable -> L5e
            if (r15 != r1) goto L84
            goto L117
        L84:
            ei.e r15 = r0.getContext()     // Catch: java.lang.Throwable -> L5e
            Nj.r0$a r7 = Nj.InterfaceC1721r0.a.f13653a     // Catch: java.lang.Throwable -> L5e
            ei.e$a r15 = r15.get(r7)     // Catch: java.lang.Throwable -> L5e
            Nj.r0 r15 = (Nj.InterfaceC1721r0) r15     // Catch: java.lang.Throwable -> L5e
            r7 = r14
            r14 = r15
            r15 = r3
        L93:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = Qj.y0.f16262f     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r8 = r8.get(r13)     // Catch: java.lang.Throwable -> L5e
            if (r14 == 0) goto La7
            boolean r9 = r14.isActive()     // Catch: java.lang.Throwable -> L5e
            if (r9 == 0) goto La2
            goto La7
        La2:
            java.util.concurrent.CancellationException r14 = r14.i()     // Catch: java.lang.Throwable -> L5e
            throw r14     // Catch: java.lang.Throwable -> L5e
        La7:
            if (r15 == 0) goto Laf
            boolean r9 = r15.equals(r8)     // Catch: java.lang.Throwable -> L5e
            if (r9 != 0) goto Lce
        Laf:
            Uj.y r15 = Rj.u.f18532a     // Catch: java.lang.Throwable -> L5e
            if (r8 != r15) goto Lb5
            r15 = r3
            goto Lb6
        Lb5:
            r15 = r8
        Lb6:
            r0.f16264a = r13     // Catch: java.lang.Throwable -> L5e
            r0.f16265b = r7     // Catch: java.lang.Throwable -> L5e
            r0.f16266c = r2     // Catch: java.lang.Throwable -> L5e
            r0.f16267d = r14     // Catch: java.lang.Throwable -> L5e
            r0.f16268e = r8     // Catch: java.lang.Throwable -> L5e
            r0.f16271h = r5     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r15 = r7.emit(r15, r0)     // Catch: java.lang.Throwable -> L5e
            if (r15 != r1) goto Lc9
            goto L117
        Lc9:
            r12 = r8
            r8 = r13
            r13 = r12
        Lcc:
            r15 = r13
            r13 = r8
        Lce:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r8 = r2.f15920a     // Catch: java.lang.Throwable -> L5e
            Uj.y r9 = Qj.z0.f16279a     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r8 = r8.getAndSet(r9)     // Catch: java.lang.Throwable -> L5e
            kotlin.jvm.internal.l.d(r8)     // Catch: java.lang.Throwable -> L5e
            Uj.y r10 = Qj.z0.f16280b     // Catch: java.lang.Throwable -> L5e
            if (r8 != r10) goto Lde
            goto L93
        Lde:
            r0.f16264a = r13     // Catch: java.lang.Throwable -> L5e
            r0.f16265b = r7     // Catch: java.lang.Throwable -> L5e
            r0.f16266c = r2     // Catch: java.lang.Throwable -> L5e
            r0.f16267d = r14     // Catch: java.lang.Throwable -> L5e
            r0.f16268e = r15     // Catch: java.lang.Throwable -> L5e
            r0.f16271h = r4     // Catch: java.lang.Throwable -> L5e
            Nj.l r8 = new Nj.l     // Catch: java.lang.Throwable -> L5e
            kotlin.coroutines.Continuation r10 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> L5e
            r8.<init>(r6, r10)     // Catch: java.lang.Throwable -> L5e
            r8.s()     // Catch: java.lang.Throwable -> L5e
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r10 = r2.f15920a     // Catch: java.lang.Throwable -> L5e
        Lf8:
            boolean r11 = r10.compareAndSet(r9, r8)     // Catch: java.lang.Throwable -> L5e
            if (r11 == 0) goto Lff
            goto L10a
        Lff:
            java.lang.Object r11 = r10.get()     // Catch: java.lang.Throwable -> L5e
            if (r11 == r9) goto Lf8
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5e
            r8.resumeWith(r9)     // Catch: java.lang.Throwable -> L5e
        L10a:
            java.lang.Object r8 = r8.r()     // Catch: java.lang.Throwable -> L5e
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED     // Catch: java.lang.Throwable -> L5e
            if (r8 != r9) goto L113
            goto L115
        L113:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5e
        L115:
            if (r8 != r1) goto L93
        L117:
            return r1
        L118:
            r8.i(r2)
            throw r13
    }

    @Override // Qj.j0
    public final boolean compareAndSet(T r2, T r3) {
            r1 = this;
            Uj.y r0 = Rj.u.f18532a
            if (r2 != 0) goto L5
            r2 = r0
        L5:
            if (r3 != 0) goto L8
            r3 = r0
        L8:
            boolean r1 = r1.j(r2, r3)
            return r1
    }

    @Override // Qj.n0
    public final java.util.List<T> d() {
            r0 = this;
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = Bd.c.l(r0)
            return r0
    }

    @Override // Qj.i0, Qj.InterfaceC1833h
    public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            r0.setValue(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // Rj.AbstractC2044b
    public final Rj.d f() {
            r0 = this;
            Qj.A0 r0 = new Qj.A0
            r0.<init>()
            return r0
    }

    @Override // Rj.AbstractC2044b
    public final Rj.d[] g() {
            r0 = this;
            r0 = 2
            Qj.A0[] r0 = new Qj.A0[r0]
            return r0
    }

    @Override // Qj.j0, Qj.x0
    public final T getValue() {
            r2 = this;
            Uj.y r0 = Rj.u.f18532a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Qj.y0.f16262f
            java.lang.Object r2 = r1.get(r2)
            if (r2 != r0) goto Lb
            r2 = 0
        Lb:
            return r2
    }

    @Override // Qj.i0
    public final void h() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "MutableStateFlow.resetReplayCache is not supported"
            r1.<init>(r0)
            throw r1
    }

    public final boolean j(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            r0 = 1
            monitor-enter(r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Qj.y0.f16262f     // Catch: java.lang.Throwable -> L13
            java.lang.Object r2 = r1.get(r9)     // Catch: java.lang.Throwable -> L13
            r3 = 0
            if (r10 == 0) goto L16
            boolean r10 = kotlin.jvm.internal.l.c(r2, r10)     // Catch: java.lang.Throwable -> L13
            if (r10 != 0) goto L16
            monitor-exit(r9)
            return r3
        L13:
            r10 = move-exception
            goto L8f
        L16:
            boolean r10 = kotlin.jvm.internal.l.c(r2, r11)     // Catch: java.lang.Throwable -> L13
            if (r10 == 0) goto L1e
            monitor-exit(r9)
            return r0
        L1e:
            r1.set(r9, r11)     // Catch: java.lang.Throwable -> L13
            int r10 = r9.f16263e     // Catch: java.lang.Throwable -> L13
            r11 = r10 & 1
            if (r11 != 0) goto L89
            int r10 = r10 + r0
            r9.f16263e = r10     // Catch: java.lang.Throwable -> L13
            S extends Rj.d<?>[] r11 = r9.f18462a     // Catch: java.lang.Throwable -> L13
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L13
            monitor-exit(r9)
        L2f:
            Qj.A0[] r11 = (Qj.A0[]) r11
            if (r11 == 0) goto L72
            int r1 = r11.length
            r2 = r3
        L35:
            if (r2 >= r1) goto L72
            r4 = r11[r2]
            if (r4 == 0) goto L70
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r4 = r4.f15920a
        L3d:
            java.lang.Object r5 = r4.get()
            if (r5 != 0) goto L44
            goto L70
        L44:
            Uj.y r6 = Qj.z0.f16280b
            if (r5 != r6) goto L49
            goto L70
        L49:
            Uj.y r7 = Qj.z0.f16279a
            if (r5 != r7) goto L5b
        L4d:
            boolean r7 = r4.compareAndSet(r5, r6)
            if (r7 == 0) goto L54
            goto L70
        L54:
            java.lang.Object r7 = r4.get()
            if (r7 == r5) goto L4d
            goto L3d
        L5b:
            boolean r6 = r4.compareAndSet(r5, r7)
            if (r6 == 0) goto L69
            Nj.l r5 = (Nj.C1709l) r5
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r5.resumeWith(r4)
            goto L70
        L69:
            java.lang.Object r6 = r4.get()
            if (r6 == r5) goto L5b
            goto L3d
        L70:
            int r2 = r2 + r0
            goto L35
        L72:
            monitor-enter(r9)
            int r11 = r9.f16263e     // Catch: java.lang.Throwable -> L7c
            if (r11 != r10) goto L7e
            int r10 = r10 + r0
            r9.f16263e = r10     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r9)
            return r0
        L7c:
            r10 = move-exception
            goto L87
        L7e:
            S extends Rj.d<?>[] r10 = r9.f18462a     // Catch: java.lang.Throwable -> L7c
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r9)
            r8 = r11
            r11 = r10
            r10 = r8
            goto L2f
        L87:
            monitor-exit(r9)
            throw r10
        L89:
            int r10 = r10 + 2
            r9.f16263e = r10     // Catch: java.lang.Throwable -> L13
            monitor-exit(r9)
            return r0
        L8f:
            monitor-exit(r9)
            throw r10
    }

    @Override // Qj.j0
    public final void setValue(T r2) {
            r1 = this;
            if (r2 != 0) goto L4
            Uj.y r2 = Rj.u.f18532a
        L4:
            r0 = 0
            r1.j(r0, r2)
            return
    }
}
