package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<T, R> extends Rj.i<T, R> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p150gi.i f18481e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {23}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f18483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Rj.k<T, R> f18484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<R> f18485d;

        /* JADX INFO: renamed from: Rj.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0189a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F<Nj.InterfaceC1721r0> f18486a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.G f18487b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Rj.k<T, R> f18488c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h<R> f18489d;

            /* JADX INFO: renamed from: Rj.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {30}, m = "invokeSuspend")
            public static final class C0190a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f18490a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Rj.k<T, R> f18491b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h<R> f18492c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ T f18493d;

                public C0190a(Rj.k<T, R> r1, Qj.InterfaceC1833h<? super R> r2, T r3, kotlin.coroutines.Continuation<? super Rj.k.a.C0189a.C0190a> r4) {
                        r0 = this;
                        r0.f18491b = r1
                        r0.f18492c = r2
                        r0.f18493d = r3
                        r1 = 2
                        r0.<init>(r1, r4)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                        r2 = this;
                        Rj.k$a$a$a r3 = new Rj.k$a$a$a
                        Qj.h<R> r0 = r2.f18492c
                        T r1 = r2.f18493d
                        Rj.k<T, R> r2 = r2.f18491b
                        r3.<init>(r2, r0, r1, r4)
                        return r3
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        Rj.k$a$a$a r0 = (Rj.k.a.C0189a.C0190a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                        r3 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r3.f18490a
                        r2 = 1
                        if (r1 == 0) goto L15
                        if (r1 != r2) goto Ld
                        p020ai.r.b(r4)
                        goto L29
                    Ld:
                        java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                        java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                        r3.<init>(r4)
                        throw r3
                    L15:
                        p020ai.r.b(r4)
                        Rj.k<T, R> r4 = r3.f18491b
                        gi.i r4 = r4.f18481e
                        r3.f18490a = r2
                        Qj.h<R> r1 = r3.f18492c
                        T r2 = r3.f18493d
                        java.lang.Object r3 = r4.invoke(r1, r2, r3)
                        if (r3 != r0) goto L29
                        return r0
                    L29:
                        kotlin.Unit r3 = kotlin.Unit.f62964a
                        return r3
                }
            }

            /* JADX INFO: renamed from: Rj.k$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", l = {26}, m = "emit")
            public static final class b extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public Rj.k.a.C0189a f18494a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public java.lang.Object f18495b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public Nj.InterfaceC1721r0 f18496c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f18497d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Rj.k.a.C0189a<T> f18498e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public int f18499f;

                public b(Rj.k.a.C0189a<? super T> r1, kotlin.coroutines.Continuation<? super Rj.k.a.C0189a.b> r2) {
                        r0 = this;
                        r0.f18498e = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f18497d = r2
                        int r2 = r1.f18499f
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f18499f = r2
                        Rj.k$a$a<T> r2 = r1.f18498e
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public C0189a(kotlin.jvm.internal.F<Nj.InterfaceC1721r0> r1, Nj.G r2, Rj.k<T, R> r3, Qj.InterfaceC1833h<? super R> r4) {
                    r0 = this;
                    r0.<init>()
                    r0.f18486a = r1
                    r0.f18487b = r2
                    r0.f18488c = r3
                    r0.f18489d = r4
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                    r6 = this;
                    boolean r0 = r8 instanceof Rj.k.a.C0189a.b
                    if (r0 == 0) goto L13
                    r0 = r8
                    Rj.k$a$a$b r0 = (Rj.k.a.C0189a.b) r0
                    int r1 = r0.f18499f
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f18499f = r1
                    goto L18
                L13:
                    Rj.k$a$a$b r0 = new Rj.k$a$a$b
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f18497d
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f18499f
                    r3 = 1
                    if (r2 == 0) goto L33
                    if (r2 != r3) goto L2b
                    java.lang.Object r7 = r0.f18495b
                    Rj.k$a$a r6 = r0.f18494a
                    p020ai.r.b(r8)
                    goto L55
                L2b:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L33:
                    p020ai.r.b(r8)
                    kotlin.jvm.internal.F<Nj.r0> r8 = r6.f18486a
                    T r8 = r8.f62969a
                    Nj.r0 r8 = (Nj.InterfaceC1721r0) r8
                    if (r8 == 0) goto L55
                    Rj.m r2 = new Rj.m
                    r2.<init>()
                    r8.a(r2)
                    r0.f18494a = r6
                    r0.f18495b = r7
                    r0.f18496c = r8
                    r0.f18499f = r3
                    java.lang.Object r8 = r8.L(r0)
                    if (r8 != r1) goto L55
                    return r1
                L55:
                    kotlin.jvm.internal.F<Nj.r0> r8 = r6.f18486a
                    Nj.I r0 = Nj.I.UNDISPATCHED
                    Rj.k$a$a$a r1 = new Rj.k$a$a$a
                    Qj.h<R> r2 = r6.f18489d
                    Rj.k<T, R> r4 = r6.f18488c
                    r5 = 0
                    r1.<init>(r4, r2, r7, r5)
                    Nj.G r6 = r6.f18487b
                    Nj.J0 r6 = Nj.C1699g.c(r6, r5, r0, r1, r3)
                    r8.f62969a = r6
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
            }
        }

        public a(Rj.k<T, R> r1, Qj.InterfaceC1833h<? super R> r2, kotlin.coroutines.Continuation<? super Rj.k.a> r3) {
                r0 = this;
                r0.f18484c = r1
                r0.f18485d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Rj.k$a r0 = new Rj.k$a
                Rj.k<T, R> r1 = r2.f18484c
                Qj.h<R> r2 = r2.f18485d
                r0.<init>(r1, r2, r4)
                r0.f18483b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Rj.k$a r0 = (Rj.k.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f18482a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L35
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f18483b
                Nj.G r8 = (Nj.G) r8
                kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
                r1.<init>()
                Rj.k<T, R> r3 = r7.f18484c
                Qj.g<S> r4 = r3.f18480d
                Rj.k$a$a r5 = new Rj.k$a$a
                Qj.h<R> r6 = r7.f18485d
                r5.<init>(r1, r8, r3, r6)
                r7.f18482a = r2
                java.lang.Object r7 = r4.collect(r5, r7)
                if (r7 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public k(p308oi.q<? super Qj.InterfaceC1833h<? super R>, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, Qj.InterfaceC1832g<? extends T> r2, p108ei.e r3, int r4, Pj.a r5) {
            r0 = this;
            r0.<init>(r4, r5, r2, r3)
            gi.i r1 = (p150gi.i) r1
            r0.f18481e = r1
            return
    }

    @Override // Rj.g
    public final Rj.g<R> g(p108ei.e r7, int r8, Pj.a r9) {
            r6 = this;
            Rj.k r0 = new Rj.k
            gi.i r1 = r6.f18481e
            Qj.g<S> r2 = r6.f18480d
            r3 = r7
            r4 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // Rj.i
    public final java.lang.Object k(Qj.InterfaceC1833h<? super R> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            Rj.k$a r0 = new Rj.k$a
            r1 = 0
            r0.<init>(r2, r3, r1)
            java.lang.Object r2 = Nj.H.e(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
