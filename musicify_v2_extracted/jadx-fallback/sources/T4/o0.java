package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1", f = "SimpleChannelFlow.kt", l = {49}, m = "invokeSuspend")
    public static final class a<T> extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f21038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f21039c;

        /* JADX INFO: renamed from: T4.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1", f = "SimpleChannelFlow.kt", l = {67, 68}, m = "invokeSuspend")
        public static final class C0214a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Pj.j f21040a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f21041b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f21042c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h<T> f21043d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ p150gi.i f21044e;

            /* JADX INFO: renamed from: T4.o0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1", f = "SimpleChannelFlow.kt", l = {55}, m = "invokeSuspend")
            public static final class C0215a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f21045a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Pj.c f21046b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p150gi.i f21047c;

                /* JADX INFO: renamed from: T4.o0$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1$1", f = "SimpleChannelFlow.kt", l = {60}, m = "invokeSuspend")
                public static final class C0216a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public int f21048a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f21049b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ Pj.c f21050c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ p150gi.i f21051d;

                    public C0216a(Pj.c r1, p308oi.p r2, kotlin.coroutines.Continuation r3) {
                            r0 = this;
                            r0.f21050c = r1
                            gi.i r2 = (p150gi.i) r2
                            r0.f21051d = r2
                            r1 = 2
                            r0.<init>(r1, r3)
                            return
                    }

                    @Override // p150gi.a
                    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                            r2 = this;
                            T4.o0$a$a$a$a r0 = new T4.o0$a$a$a$a
                            Pj.c r1 = r2.f21050c
                            gi.i r2 = r2.f21051d
                            r0.<init>(r1, r2, r4)
                            r0.f21049b = r3
                            return r0
                    }

                    @Override // p308oi.p
                    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                            r0 = this;
                            Nj.G r1 = (Nj.G) r1
                            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                            T4.o0$a$a$a$a r0 = (T4.o0.a.C0214a.C0215a.C0216a) r0
                            kotlin.Unit r1 = kotlin.Unit.f62964a
                            java.lang.Object r0 = r0.invokeSuspend(r1)
                            return r0
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                            r4 = this;
                            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                            int r1 = r4.f21048a
                            r2 = 1
                            if (r1 == 0) goto L15
                            if (r1 != r2) goto Ld
                            p020ai.r.b(r5)
                            goto L2e
                        Ld:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L15:
                            p020ai.r.b(r5)
                            java.lang.Object r5 = r4.f21049b
                            Nj.G r5 = (Nj.G) r5
                            T4.q0 r1 = new T4.q0
                            Pj.c r3 = r4.f21050c
                            r1.<init>(r5, r3)
                            r4.f21048a = r2
                            gi.i r5 = r4.f21051d
                            java.lang.Object r4 = r5.invoke(r1, r4)
                            if (r4 != r0) goto L2e
                            return r0
                        L2e:
                            kotlin.Unit r4 = kotlin.Unit.f62964a
                            return r4
                    }
                }

                public C0215a(Pj.c r1, p308oi.p r2, kotlin.coroutines.Continuation r3) {
                        r0 = this;
                        r0.f21046b = r1
                        gi.i r2 = (p150gi.i) r2
                        r0.f21047c = r2
                        r1 = 2
                        r0.<init>(r1, r3)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        T4.o0$a$a$a r2 = new T4.o0$a$a$a
                        Pj.c r0 = r1.f21046b
                        gi.i r1 = r1.f21047c
                        r2.<init>(r0, r1, r3)
                        return r2
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        Nj.G r1 = (Nj.G) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        T4.o0$a$a$a r0 = (T4.o0.a.C0214a.C0215a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                        r5 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r5.f21045a
                        Pj.c r2 = r5.f21046b
                        r3 = 0
                        r4 = 1
                        if (r1 == 0) goto L1a
                        if (r1 != r4) goto L12
                        p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L10
                        goto L2d
                    L10:
                        r5 = move-exception
                        goto L31
                    L12:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L1a:
                        p020ai.r.b(r6)
                        T4.o0$a$a$a$a r6 = new T4.o0$a$a$a$a     // Catch: java.lang.Throwable -> L10
                        gi.i r1 = r5.f21047c     // Catch: java.lang.Throwable -> L10
                        r6.<init>(r2, r1, r3)     // Catch: java.lang.Throwable -> L10
                        r5.f21045a = r4     // Catch: java.lang.Throwable -> L10
                        java.lang.Object r5 = Nj.H.e(r6, r5)     // Catch: java.lang.Throwable -> L10
                        if (r5 != r0) goto L2d
                        return r0
                    L2d:
                        r2.H(r3)     // Catch: java.lang.Throwable -> L10
                        goto L35
                    L31:
                        r6 = 0
                        r2.h(r5, r6)
                    L35:
                        kotlin.Unit r5 = kotlin.Unit.f62964a
                        return r5
                }
            }

            public C0214a(Qj.InterfaceC1833h<? super T> r1, p308oi.p<? super T4.p0<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super T4.o0.a.C0214a> r3) {
                    r0 = this;
                    r0.f21043d = r1
                    gi.i r2 = (p150gi.i) r2
                    r0.f21044e = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    T4.o0$a$a r0 = new T4.o0$a$a
                    gi.i r1 = r2.f21044e
                    Qj.h<T> r2 = r2.f21043d
                    r0.<init>(r2, r1, r4)
                    r0.f21042c = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    T4.o0$a$a r0 = (T4.o0.a.C0214a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                    r8 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r8.f21041b
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L2b
                    if (r1 == r4) goto L21
                    if (r1 != r3) goto L19
                    Pj.j r1 = r8.f21040a
                    java.lang.Object r5 = r8.f21042c
                    Nj.r0 r5 = (Nj.InterfaceC1721r0) r5
                    p020ai.r.b(r9)
                L16:
                    r9 = r5
                    r5 = r1
                    goto L49
                L19:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L21:
                    Pj.j r1 = r8.f21040a
                    java.lang.Object r5 = r8.f21042c
                    Nj.r0 r5 = (Nj.InterfaceC1721r0) r5
                    p020ai.r.b(r9)
                    goto L5a
                L2b:
                    p020ai.r.b(r9)
                    java.lang.Object r9 = r8.f21042c
                    Nj.G r9 = (Nj.G) r9
                    r1 = 0
                    r5 = 6
                    Pj.c r1 = Pj.k.a(r1, r5, r2)
                    T4.o0$a$a$a r5 = new T4.o0$a$a$a
                    gi.i r6 = r8.f21044e
                    r5.<init>(r1, r6, r2)
                    r6 = 3
                    Nj.J0 r9 = Nj.C1699g.c(r9, r2, r2, r5, r6)
                    Pj.c$a r5 = new Pj.c$a
                    r5.<init>(r1)
                L49:
                    r8.f21042c = r9
                    r8.f21040a = r5
                    r8.f21041b = r4
                    java.lang.Object r1 = r5.a(r8)
                    if (r1 != r0) goto L56
                    goto L74
                L56:
                    r7 = r5
                    r5 = r9
                    r9 = r1
                    r1 = r7
                L5a:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    if (r9 == 0) goto L75
                    java.lang.Object r9 = r1.next()
                    r8.f21042c = r5
                    r8.f21040a = r1
                    r8.f21041b = r3
                    Qj.h<T> r6 = r8.f21043d
                    java.lang.Object r9 = r6.emit(r9, r8)
                    if (r9 != r0) goto L16
                L74:
                    return r0
                L75:
                    r5.a(r2)
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
            }
        }

        public a(p308oi.p<? super T4.p0<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super T4.o0.a> r2) {
                r0 = this;
                gi.i r1 = (p150gi.i) r1
                r0.f21039c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                T4.o0$a r0 = new T4.o0$a
                gi.i r1 = r1.f21039c
                r0.<init>(r1, r3)
                r0.f21038b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                T4.o0$a r0 = (T4.o0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f21037a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2d
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f21038b
                Qj.h r6 = (Qj.InterfaceC1833h) r6
                T4.o0$a$a r1 = new T4.o0$a$a
                gi.i r3 = r5.f21039c
                r4 = 0
                r1.<init>(r6, r3, r4)
                r5.f21037a = r2
                java.lang.Object r5 = Nj.H.e(r1, r5)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public static final <T> Qj.InterfaceC1832g<T> a(p308oi.p<? super T4.p0<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2) {
            T4.o0$a r0 = new T4.o0$a
            r1 = 0
            r0.<init>(r2, r1)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r0)
            r0 = -2
            Qj.g r2 = com.apple.android.music.library3.Q0.g(r2, r0)
            return r2
    }
}
