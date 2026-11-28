package O;

/* JADX INFO: renamed from: O.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1745d0 extends O.T {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public O.InterfaceC1747e0 f13968k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public O.D0 f13969l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f13970m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public O.C1737a0.a f13971n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public p308oi.q<? super Nj.G, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> f13972o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f13973p0;

    /* JADX INFO: renamed from: O.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1", f = "Draggable.kt", l = {326}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f13975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O.C1745d0 f13976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f13977d;

        public a(O.C1745d0 r1, long r2, kotlin.coroutines.Continuation<? super O.C1745d0.a> r4) {
                r0 = this;
                r0.f13976c = r1
                r0.f13977d = r2
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
                r4 = this;
                O.d0$a r0 = new O.d0$a
                O.d0 r1 = r4.f13976c
                long r2 = r4.f13977d
                r0.<init>(r1, r2, r6)
                r0.f13975b = r5
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.d0$a r0 = (O.C1745d0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f13974a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L34
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f13975b
                Nj.G r4 = (Nj.G) r4
                O.d0 r4 = r3.f13976c
                O.a0$a r4 = r4.f13971n0
                r3.f13974a = r2
                r4.getClass()
                O.a0$a r4 = new O.a0$a
                r1 = 3
                r4.<init>(r1, r3)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                java.lang.Object r3 = r4.invokeSuspend(r3)
                if (r3 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: O.d0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1", f = "Draggable.kt", l = {333}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f13979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O.C1745d0 f13980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ O.F.d f13981d;

        public b(O.C1745d0 r1, O.F.d r2, kotlin.coroutines.Continuation<? super O.C1745d0.b> r3) {
                r0 = this;
                r0.f13980c = r1
                r0.f13981d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                O.d0$b r0 = new O.d0$b
                O.d0 r1 = r2.f13980c
                O.F$d r2 = r2.f13981d
                r0.<init>(r1, r2, r4)
                r0.f13979b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.d0$b r0 = (O.C1745d0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f13978a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L51
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f13979b
                Nj.G r8 = (Nj.G) r8
                O.d0 r1 = r7.f13980c
                oi.q<? super Nj.G, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3 = r1.f13972o0
                O.F$d r4 = r7.f13981d
                long r4 = r4.f13743a
                boolean r6 = r1.f13973p0
                if (r6 == 0) goto L2f
                r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            L2a:
                long r4 = O1.s.f(r4, r6)
                goto L32
            L2f:
                r6 = 1065353216(0x3f800000, float:1.0)
                goto L2a
            L32:
                O.D0 r1 = r1.f13969l0
                O.a0$a r6 = O.C1737a0.f13929a
                O.D0 r6 = O.D0.Vertical
                if (r1 != r6) goto L3f
                float r1 = O1.s.c(r4)
                goto L43
            L3f:
                float r1 = O1.s.b(r4)
            L43:
                java.lang.Float r4 = new java.lang.Float
                r4.<init>(r1)
                r7.f13978a = r2
                java.lang.Object r7 = r3.invoke(r8, r4, r7)
                if (r7 != r0) goto L51
                return r0
            L51:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public C1745d0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // O.T
    public final void D2(long r5) {
            r4 = this;
            boolean r0 = r4.f14366H
            if (r0 == 0) goto L1f
            O.a0$a r0 = r4.f13971n0
            O.a0$a r1 = O.C1737a0.f13929a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto Lf
            goto L1f
        Lf:
            Nj.G r0 = r4.f2()
            Nj.I r1 = Nj.I.UNDISPATCHED
            O.d0$a r2 = new O.d0$a
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 1
            Nj.C1699g.c(r0, r3, r1, r2, r4)
        L1f:
            return
    }

    @Override // O.T
    public final void E2(O.F.d r5) {
            r4 = this;
            boolean r0 = r4.f14366H
            if (r0 == 0) goto L1f
            oi.q<? super Nj.G, ? super java.lang.Float, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r4.f13972o0
            O.a0$b r1 = O.C1737a0.f13930b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto Lf
            goto L1f
        Lf:
            Nj.G r0 = r4.f2()
            Nj.I r1 = Nj.I.UNDISPATCHED
            O.d0$b r2 = new O.d0$b
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 1
            Nj.C1699g.c(r0, r3, r1, r2, r4)
        L1f:
            return
    }

    @Override // O.T
    public final boolean J2() {
            r0 = this;
            boolean r0 = r0.f13970m0
            return r0
    }

    @Override // O.T
    public final java.lang.Object y2(O.T.b.a r5, O.T.b r6) {
            r4 = this;
            O.e0 r0 = r4.f13968k0
            K.O0 r1 = K.O0.UserInput
            O.c0 r2 = new O.c0
            r3 = 0
            r2.<init>(r5, r4, r3)
            java.lang.Object r4 = r0.a(r1, r2, r6)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L13
            return r4
        L13:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
