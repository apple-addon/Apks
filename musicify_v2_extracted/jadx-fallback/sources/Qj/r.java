package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", l = {412}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.q<Nj.G, Qj.InterfaceC1833h<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.F f16187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pj.v f16188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Qj.C1823b f16192f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Pj.l<? extends java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f16194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pj.v<kotlin.Unit> f16195c;

        public a(kotlin.jvm.internal.F<java.lang.Object> r1, Pj.v<kotlin.Unit> r2, kotlin.coroutines.Continuation<? super Qj.r.a> r3) {
                r0 = this;
                r0.f16194b = r1
                r0.f16195c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Qj.r$a r0 = new Qj.r$a
                kotlin.jvm.internal.F<java.lang.Object> r1 = r2.f16194b
                Pj.v<kotlin.Unit> r2 = r2.f16195c
                r0.<init>(r1, r2, r4)
                r0.f16193a = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Pj.l<? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r1 = this;
                Pj.l r2 = (Pj.l) r2
                java.lang.Object r2 = r2.f15546a
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                Pj.l r0 = new Pj.l
                r0.<init>(r2)
                kotlin.coroutines.Continuation r1 = r1.create(r0, r3)
                Qj.r$a r1 = (Qj.r.a) r1
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                java.lang.Object r3 = r2.f16193a
                Pj.l r3 = (Pj.l) r3
                java.lang.Object r3 = r3.f15546a
                boolean r0 = r3 instanceof Pj.l.b
                kotlin.jvm.internal.F<java.lang.Object> r1 = r2.f16194b
                if (r0 != 0) goto L13
                r1.f62969a = r3
            L13:
                if (r0 == 0) goto L2b
                java.lang.Throwable r3 = Pj.l.a(r3)
                if (r3 != 0) goto L2a
                Rj.m r3 = new Rj.m
                r3.<init>()
                Pj.v<kotlin.Unit> r2 = r2.f16195c
                r2.a(r3)
                Uj.y r2 = Rj.u.f18534c
                r1.f62969a = r2
                goto L2b
            L2a:
                throw r3
            L2b:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", l = {293}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<kotlin.Unit, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f16197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<java.lang.Object> f16198c;

        public b(Qj.InterfaceC1833h r1, kotlin.coroutines.Continuation r2, kotlin.jvm.internal.F r3) {
                r0 = this;
                r0.f16197b = r3
                r0.f16198c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Qj.r$b r2 = new Qj.r$b
                kotlin.jvm.internal.F<java.lang.Object> r0 = r1.f16197b
                Qj.h<java.lang.Object> r1 = r1.f16198c
                r2.<init>(r1, r3, r0)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(kotlin.Unit r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qj.r$b r0 = (Qj.r.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f16196a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L34
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                kotlin.jvm.internal.F<java.lang.Object> r5 = r4.f16197b
                T r1 = r5.f62969a
                if (r1 != 0) goto L21
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L21:
                r3 = 0
                r5.f62969a = r3
                Uj.y r5 = Rj.u.f18532a
                if (r1 != r5) goto L29
                r1 = r3
            L29:
                r4.f16196a = r2
                Qj.h<java.lang.Object> r5 = r4.f16198c
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1", f = "Delay.kt", l = {273}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Pj.t<? super java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.C1823b f16201c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Pj.t<java.lang.Object> f16202a;

            /* JADX INFO: renamed from: Qj.r$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", f = "Delay.kt", l = {273}, m = "emit")
            public static final class C0178a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f16203a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Qj.r.c.a<T> f16204b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f16205c;

                public C0178a(Qj.r.c.a<? super T> r1, kotlin.coroutines.Continuation<? super Qj.r.c.a.C0178a> r2) {
                        r0 = this;
                        r0.f16204b = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f16203a = r2
                        int r2 = r1.f16205c
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f16205c = r2
                        Qj.r$c$a<T> r2 = r1.f16204b
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Pj.t<java.lang.Object> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f16202a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof Qj.r.c.a.C0178a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Qj.r$c$a$a r0 = (Qj.r.c.a.C0178a) r0
                    int r1 = r0.f16205c
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f16205c = r1
                    goto L18
                L13:
                    Qj.r$c$a$a r0 = new Qj.r$c$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f16203a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f16205c
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L41
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    if (r5 != 0) goto L36
                    Uj.y r5 = Rj.u.f18532a
                L36:
                    r0.f16205c = r3
                    Pj.t<java.lang.Object> r4 = r4.f16202a
                    java.lang.Object r4 = r4.I(r5, r0)
                    if (r4 != r1) goto L41
                    return r1
                L41:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public c(Qj.C1823b r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f16201c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Qj.r$c r0 = new Qj.r$c
                Qj.b r1 = r1.f16201c
                r0.<init>(r1, r3)
                r0.f16200b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Pj.t<? super java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Pj.t r1 = (Pj.t) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qj.r$c r0 = (Qj.r.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f16199a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2c
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f16200b
                Pj.t r4 = (Pj.t) r4
                Qj.r$c$a r1 = new Qj.r$c$a
                r1.<init>(r4)
                r3.f16199a = r2
                Qj.b r4 = r3.f16201c
                java.lang.Object r3 = r4.collect(r1, r3)
                if (r3 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public r(Qj.C1823b r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f16192f = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Nj.G r2, Qj.InterfaceC1833h<java.lang.Object> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            Nj.G r2 = (Nj.G) r2
            Qj.h r3 = (Qj.InterfaceC1833h) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            Qj.r r0 = new Qj.r
            Qj.b r1 = r1.f16192f
            r0.<init>(r1, r4)
            r0.f16190d = r2
            r0.f16191e = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r0.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f16189c
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L22
            if (r1 != r2) goto L1a
            Pj.v r1 = r9.f16188b
            kotlin.jvm.internal.F r4 = r9.f16187a
            java.lang.Object r5 = r9.f16191e
            Pj.v r5 = (Pj.v) r5
            java.lang.Object r6 = r9.f16190d
            Qj.h r6 = (Qj.InterfaceC1833h) r6
            p020ai.r.b(r10)
            goto L4e
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L22:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f16190d
            Nj.G r10 = (Nj.G) r10
            java.lang.Object r1 = r9.f16191e
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            Qj.r$c r4 = new Qj.r$c
            Qj.b r5 = r9.f16192f
            r4.<init>(r5, r3)
            r5 = -1
            Pj.s r4 = Pj.r.b(r10, r5, r4, r2)
            kotlin.jvm.internal.F r5 = new kotlin.jvm.internal.F
            r5.<init>()
            Qj.q r6 = new Qj.q
            r7 = 2
            r6.<init>(r7, r3)
            r7 = 0
            Pj.s r10 = Pj.r.b(r10, r7, r6, r2)
            r6 = r5
            r5 = r4
            r4 = r6
            r6 = r1
            r1 = r10
        L4e:
            T r10 = r4.f62969a
            Uj.y r7 = Rj.u.f18534c
            if (r10 == r7) goto L95
            Yj.d r10 = new Yj.d
            ei.e r7 = r9.getContext()
            r10.<init>(r7)
            Yj.c r7 = r5.A()
            Qj.r$a r8 = new Qj.r$a
            r8.<init>(r4, r1, r3)
            r10.h(r7, r8)
            Yj.c r7 = r1.y()
            Qj.r$b r8 = new Qj.r$b
            r8.<init>(r6, r3, r4)
            r10.h(r7, r8)
            r9.f16190d = r6
            r9.f16191e = r5
            r9.f16187a = r4
            r9.f16188b = r1
            r9.f16189c = r2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = Yj.d.f27435f
            java.lang.Object r7 = r7.get(r10)
            boolean r7 = r7 instanceof Yj.d.a
            if (r7 == 0) goto L8e
            java.lang.Object r10 = r10.e(r9)
            goto L92
        L8e:
            java.lang.Object r10 = r10.f(r9)
        L92:
            if (r10 != r0) goto L4e
            return r0
        L95:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
