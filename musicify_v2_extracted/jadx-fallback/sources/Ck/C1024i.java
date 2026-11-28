package Ck;

/* JADX INFO: renamed from: Ck.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1024i implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.InterfaceC1018c f2338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p173i1.x, U0.c, kotlin.Unit> f2339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U0.c, kotlin.Unit> f2340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f2341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Nj.G f2342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q.k f2343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<Q.b> f2344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f2345i;

    /* JADX INFO: renamed from: Ck.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$1$1$1", f = "draggable.kt", l = {60}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f2347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.b f2348c;

        public a(Q.k r1, Q.b r2, kotlin.coroutines.Continuation<? super Ck.C1024i.a> r3) {
                r0 = this;
                r0.f2347b = r1
                r0.f2348c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Ck.i$a r2 = new Ck.i$a
                Q.k r0 = r1.f2347b
                Q.b r1 = r1.f2348c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ck.i$a r0 = (Ck.C1024i.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f2346a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Q.k r4 = r3.f2347b
                if (r4 == 0) goto L27
                r3.f2346a = r2
                Q.b r1 = r3.f2348c
                java.lang.Object r3 = r4.b(r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: Ck.i$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$2$1$1", f = "draggable.kt", l = {69}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f2350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.b f2351c;

        public b(Q.k r1, Q.b r2, kotlin.coroutines.Continuation<? super Ck.C1024i.b> r3) {
                r0 = this;
                r0.f2350b = r1
                r0.f2351c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Ck.i$b r2 = new Ck.i$b
                Q.k r0 = r1.f2350b
                Q.b r1 = r1.f2351c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ck.i$b r0 = (Ck.C1024i.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f2349a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2c
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Q.k r5 = r4.f2350b
                if (r5 == 0) goto L2c
                Q.c r1 = new Q.c
                Q.b r3 = r4.f2351c
                r1.<init>(r3)
                r4.f2349a = r2
                java.lang.Object r4 = r5.b(r1, r4)
                if (r4 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: Ck.i$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$3$1$1", f = "draggable.kt", l = {82}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f2353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.b f2354c;

        public c(Q.k r1, Q.b r2, kotlin.coroutines.Continuation<? super Ck.C1024i.c> r3) {
                r0 = this;
                r0.f2353b = r1
                r0.f2354c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Ck.i$c r2 = new Ck.i$c
                Q.k r0 = r1.f2353b
                Q.b r1 = r1.f2354c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ck.i$c r0 = (Ck.C1024i.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f2352a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2c
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Q.k r5 = r4.f2353b
                if (r5 == 0) goto L2c
                Q.a r1 = new Q.a
                Q.b r3 = r4.f2354c
                r1.<init>(r3)
                r4.f2352a = r2
                java.lang.Object r4 = r5.b(r1, r4)
                if (r4 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C1024i(boolean r1, Ck.InterfaceC1018c r2, p308oi.p<? super p173i1.x, ? super U0.c, kotlin.Unit> r3, p308oi.l<? super U0.c, kotlin.Unit> r4, p506z0.InterfaceC7000t0<java.lang.Boolean> r5, Nj.G r6, Q.k r7, p506z0.InterfaceC7000t0<Q.b> r8, p308oi.a<kotlin.Unit> r9) {
            r0 = this;
            r0.<init>()
            r0.f2337a = r1
            r0.f2338b = r2
            r0.f2339c = r3
            r0.f2340d = r4
            r0.f2341e = r5
            r0.f2342f = r6
            r0.f2343g = r7
            r0.f2344h = r8
            r0.f2345i = r9
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r8 = this;
            boolean r0 = r8.f2337a
            if (r0 != 0) goto L7
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L7:
            Ck.f r0 = new Ck.f
            oi.l<U0.c, kotlin.Unit> r1 = r8.f2340d
            z0.t0<java.lang.Boolean> r7 = r8.f2341e
            Nj.G r3 = r8.f2342f
            Q.k r4 = r8.f2343g
            z0.t0<Q.b> r6 = r8.f2344h
            r5 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            Ck.g r2 = new Ck.g
            oi.a<kotlin.Unit> r5 = r8.f2345i
            r2.<init>(r3, r4, r5, r6, r7)
            r1 = r2
            Ck.h r2 = new Ck.h
            r2.<init>(r3, r4, r5, r6, r7)
            r3 = r0
            Ck.c r0 = r8.f2338b
            oi.p<i1.x, U0.c, kotlin.Unit> r5 = r8.f2339c
            r6 = r10
            r4 = r2
            r2 = r3
            r3 = r1
            r1 = r9
            java.lang.Object r8 = r0.a(r1, r2, r3, r4, r5, r6)
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            if (r8 != r9) goto L38
            return r8
        L38:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
