package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", f = "PageFetcherSnapshot.kt", l = {646, 168, 657}, m = "invokeSuspend")
public final class I extends p150gi.i implements p308oi.p<T4.p0<androidx.paging.C<java.lang.Object>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f32526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f32527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f32528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f32530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f32531f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", f = "PageFetcherSnapshot.kt", l = {91}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f32533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T4.p0<androidx.paging.C<java.lang.Object>> f32534c;

        /* JADX INFO: renamed from: androidx.paging.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0383a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ T4.p0<androidx.paging.C<java.lang.Object>> f32535a;

            /* JADX INFO: renamed from: androidx.paging.I$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$1", f = "PageFetcherSnapshot.kt", l = {95}, m = "emit")
            public static final class C0384a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f32536a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ androidx.paging.I.a.C0383a<T> f32537b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f32538c;

                public C0384a(androidx.paging.I.a.C0383a<? super T> r1, kotlin.coroutines.Continuation<? super androidx.paging.I.a.C0383a.C0384a> r2) {
                        r0 = this;
                        r0.f32537b = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f32536a = r2
                        int r2 = r1.f32538c
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f32538c = r2
                        androidx.paging.I$a$a<T> r2 = r1.f32537b
                        r0 = 0
                        java.lang.Object r1 = r2.c(r0, r1)
                        return r1
                }
            }

            public C0383a(T4.p0<androidx.paging.C<java.lang.Object>> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f32535a = r1
                    return
            }

            public final java.lang.Object c(androidx.paging.C<java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof androidx.paging.I.a.C0383a.C0384a
                    if (r0 == 0) goto L13
                    r0 = r6
                    androidx.paging.I$a$a$a r0 = (androidx.paging.I.a.C0383a.C0384a) r0
                    int r1 = r0.f32538c
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f32538c = r1
                    goto L18
                L13:
                    androidx.paging.I$a$a$a r0 = new androidx.paging.I$a$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f32536a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f32538c
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)     // Catch: Pj.p -> L3d
                    goto L3d
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    T4.p0<androidx.paging.C<java.lang.Object>> r4 = r4.f32535a     // Catch: Pj.p -> L3d
                    r0.f32538c = r3     // Catch: Pj.p -> L3d
                    java.lang.Object r4 = r4.I(r5, r0)     // Catch: Pj.p -> L3d
                    if (r4 != r1) goto L3d
                    return r1
                L3d:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    androidx.paging.C r1 = (androidx.paging.C) r1
                    java.lang.Object r0 = r0.c(r1, r2)
                    return r0
            }
        }

        public a(androidx.paging.H<java.lang.Object, java.lang.Object> r1, T4.p0<androidx.paging.C<java.lang.Object>> r2, kotlin.coroutines.Continuation<? super androidx.paging.I.a> r3) {
                r0 = this;
                r0.f32533b = r1
                r0.f32534c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.paging.I$a r2 = new androidx.paging.I$a
                androidx.paging.H<java.lang.Object, java.lang.Object> r0 = r1.f32533b
                T4.p0<androidx.paging.C<java.lang.Object>> r1 = r1.f32534c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.paging.I$a r0 = (androidx.paging.I.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f32532a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L30
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                androidx.paging.H<java.lang.Object, java.lang.Object> r5 = r4.f32533b
                Pj.c r5 = r5.f32521g
                Qj.c r5 = com.apple.android.music.library3.Q0.m(r5)
                androidx.paging.I$a$a r1 = new androidx.paging.I$a$a
                T4.p0<androidx.paging.C<java.lang.Object>> r3 = r4.f32534c
                r1.<init>(r3)
                r4.f32532a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L30
                return r0
            L30:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", f = "PageFetcherSnapshot.kt", l = {105}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f32540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pj.c f32541c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Pj.c f32542a;

            public a(Pj.c r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f32542a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    kotlin.Unit r1 = (kotlin.Unit) r1
                    Pj.c r0 = r0.f32542a
                    r0.e(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public b(Pj.c r1, androidx.paging.H r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f32540b = r2
                r0.f32541c = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.paging.I$b r2 = new androidx.paging.I$b
                Pj.c r0 = r1.f32541c
                androidx.paging.H<java.lang.Object, java.lang.Object> r1 = r1.f32540b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.paging.I$b r0 = (androidx.paging.I.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f32539a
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
                androidx.paging.H<java.lang.Object, java.lang.Object> r5 = r4.f32540b
                T4.q r5 = r5.f32518d
                androidx.paging.I$b$a r1 = new androidx.paging.I$b$a
                Pj.c r3 = r4.f32541c
                r1.<init>(r3)
                r4.f32539a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", f = "PageFetcherSnapshot.kt", l = {110}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f32544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Pj.c f32545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f32546d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f32547a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.G f32548b;

            /* JADX INFO: renamed from: androidx.paging.I$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0385a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f32549a = null;

                static {
                        T4.D[] r0 = T4.D.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        androidx.paging.I.c.a.C0385a.f32549a = r0
                        return
                }
            }

            public a(androidx.paging.H<java.lang.Object, java.lang.Object> r1, Nj.G r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f32547a = r1
                    r0.f32548b = r2
                    return
            }

            public final java.lang.Object c(kotlin.coroutines.Continuation r13) {
                    r12 = this;
                    boolean r0 = r13 instanceof androidx.paging.J
                    if (r0 == 0) goto L13
                    r0 = r13
                    androidx.paging.J r0 = (androidx.paging.J) r0
                    int r1 = r0.l
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.l = r1
                    goto L18
                L13:
                    androidx.paging.J r0 = new androidx.paging.J
                    r0.<init>(r12, r13)
                L18:
                    java.lang.Object r13 = r0.f32558j
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.l
                    r3 = 1
                    r4 = 0
                    switch(r2) {
                        case 0: goto L1ff;
                        case 1: goto L1eb;
                        case 2: goto L1a5;
                        case 3: goto L18b;
                        case 4: goto L168;
                        case 5: goto L150;
                        case 6: goto L137;
                        case 7: goto L116;
                        case 8: goto Lfa;
                        case 9: goto Ld7;
                        case 10: goto Lbf;
                        case 11: goto La6;
                        case 12: goto L8a;
                        case 13: goto L72;
                        case 14: goto L51;
                        case 15: goto L40;
                        case 16: goto L2b;
                        default: goto L23;
                    }
                L23:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L2b:
                    java.lang.Object r12 = r0.f32553d
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r1 = r0.f32552c
                    androidx.paging.N$a r1 = (androidx.paging.N.a) r1
                    java.lang.Object r2 = r0.f32551b
                    Nj.G r2 = (Nj.G) r2
                    java.lang.Object r0 = r0.f32550a
                    androidx.paging.H r0 = (androidx.paging.H) r0
                    p020ai.r.b(r13)
                    goto L4bd
                L40:
                    java.lang.Object r12 = r0.f32552c
                    T4.D r12 = (T4.D) r12
                    java.lang.Object r2 = r0.f32551b
                    Nj.G r2 = (Nj.G) r2
                    java.lang.Object r3 = r0.f32550a
                    androidx.paging.H r3 = (androidx.paging.H) r3
                    p020ai.r.b(r13)
                    goto L49f
                L51:
                    java.lang.Object r12 = r0.f32556g
                    androidx.paging.H r12 = (androidx.paging.H) r12
                    java.lang.Object r2 = r0.f32555f
                    T4.D r2 = (T4.D) r2
                    java.lang.Object r3 = r0.f32554e
                    Zj.a r3 = (Zj.a) r3
                    java.lang.Object r5 = r0.f32553d
                    androidx.paging.N$a r5 = (androidx.paging.N.a) r5
                    java.lang.Object r6 = r0.f32552c
                    T4.D r6 = (T4.D) r6
                    java.lang.Object r7 = r0.f32551b
                    Nj.G r7 = (Nj.G) r7
                    java.lang.Object r8 = r0.f32550a
                    androidx.paging.H r8 = (androidx.paging.H) r8
                    p020ai.r.b(r13)
                    goto L471
                L72:
                    java.lang.Object r12 = r0.f32553d
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32552c
                    T4.D r2 = (T4.D) r2
                    java.lang.Object r5 = r0.f32551b
                    Nj.G r5 = (Nj.G) r5
                    java.lang.Object r6 = r0.f32550a
                    androidx.paging.H r6 = (androidx.paging.H) r6
                    p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L87
                    goto L435
                L87:
                    r13 = move-exception
                    goto L43d
                L8a:
                    java.lang.Object r12 = r0.f32554e
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32553d
                    androidx.paging.N$a r2 = (androidx.paging.N.a) r2
                    java.lang.Object r5 = r0.f32552c
                    T4.D r5 = (T4.D) r5
                    java.lang.Object r6 = r0.f32551b
                    Nj.G r6 = (Nj.G) r6
                    java.lang.Object r7 = r0.f32550a
                    androidx.paging.H r7 = (androidx.paging.H) r7
                    p020ai.r.b(r13)
                    r13 = r5
                    r5 = r6
                    r6 = r7
                    goto L41c
                La6:
                    java.lang.Object r12 = r0.f32554e
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32553d
                    androidx.paging.N$a r2 = (androidx.paging.N.a) r2
                    java.lang.Object r5 = r0.f32552c
                    Nj.G r5 = (Nj.G) r5
                    java.lang.Object r6 = r0.f32551b
                    androidx.paging.H r6 = (androidx.paging.H) r6
                    java.lang.Object r7 = r0.f32550a
                    androidx.paging.y r7 = (androidx.paging.C2951y) r7
                    p020ai.r.b(r13)
                    goto L3d0
                Lbf:
                    java.lang.Object r12 = r0.f32553d
                    T4.D r12 = (T4.D) r12
                    java.lang.Object r2 = r0.f32552c
                    Nj.G r2 = (Nj.G) r2
                    java.lang.Object r5 = r0.f32551b
                    androidx.paging.H r5 = (androidx.paging.H) r5
                    java.lang.Object r6 = r0.f32550a
                    androidx.paging.y r6 = (androidx.paging.C2951y) r6
                    p020ai.r.b(r13)
                    r7 = r6
                    r6 = r5
                    r5 = r2
                    goto L3b2
                Ld7:
                    androidx.paging.H r12 = r0.f32557h
                    java.lang.Object r2 = r0.f32556g
                    T4.D r2 = (T4.D) r2
                    java.lang.Object r5 = r0.f32555f
                    Zj.a r5 = (Zj.a) r5
                    java.lang.Object r6 = r0.f32554e
                    androidx.paging.N$a r6 = (androidx.paging.N.a) r6
                    java.lang.Object r7 = r0.f32553d
                    T4.D r7 = (T4.D) r7
                    java.lang.Object r8 = r0.f32552c
                    Nj.G r8 = (Nj.G) r8
                    java.lang.Object r9 = r0.f32551b
                    androidx.paging.H r9 = (androidx.paging.H) r9
                    java.lang.Object r10 = r0.f32550a
                    androidx.paging.y r10 = (androidx.paging.C2951y) r10
                    p020ai.r.b(r13)
                    goto L380
                Lfa:
                    java.lang.Object r12 = r0.f32554e
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32553d
                    T4.D r2 = (T4.D) r2
                    java.lang.Object r5 = r0.f32552c
                    Nj.G r5 = (Nj.G) r5
                    java.lang.Object r6 = r0.f32551b
                    androidx.paging.H r6 = (androidx.paging.H) r6
                    java.lang.Object r7 = r0.f32550a
                    androidx.paging.y r7 = (androidx.paging.C2951y) r7
                    p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L113
                    goto L33f
                L113:
                    r13 = move-exception
                    goto L348
                L116:
                    java.lang.Object r12 = r0.f32555f
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32554e
                    androidx.paging.N$a r2 = (androidx.paging.N.a) r2
                    java.lang.Object r5 = r0.f32553d
                    T4.D r5 = (T4.D) r5
                    java.lang.Object r6 = r0.f32552c
                    Nj.G r6 = (Nj.G) r6
                    java.lang.Object r7 = r0.f32551b
                    androidx.paging.H r7 = (androidx.paging.H) r7
                    java.lang.Object r8 = r0.f32550a
                    androidx.paging.y r8 = (androidx.paging.C2951y) r8
                    p020ai.r.b(r13)
                    r13 = r5
                    r5 = r6
                    r6 = r7
                    r7 = r8
                    goto L324
                L137:
                    java.lang.Object r12 = r0.f32554e
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32553d
                    androidx.paging.N$a r2 = (androidx.paging.N.a) r2
                    java.lang.Object r5 = r0.f32552c
                    Nj.G r5 = (Nj.G) r5
                    java.lang.Object r6 = r0.f32551b
                    androidx.paging.H r6 = (androidx.paging.H) r6
                    java.lang.Object r7 = r0.f32550a
                    androidx.paging.y r7 = (androidx.paging.C2951y) r7
                    p020ai.r.b(r13)
                    goto L2d4
                L150:
                    java.lang.Object r12 = r0.f32553d
                    T4.D r12 = (T4.D) r12
                    java.lang.Object r2 = r0.f32552c
                    Nj.G r2 = (Nj.G) r2
                    java.lang.Object r5 = r0.f32551b
                    androidx.paging.H r5 = (androidx.paging.H) r5
                    java.lang.Object r6 = r0.f32550a
                    androidx.paging.y r6 = (androidx.paging.C2951y) r6
                    p020ai.r.b(r13)
                    r7 = r6
                    r6 = r5
                    r5 = r2
                    goto L2b7
                L168:
                    androidx.paging.H r12 = r0.f32557h
                    java.lang.Object r2 = r0.f32556g
                    T4.D r2 = (T4.D) r2
                    java.lang.Object r5 = r0.f32555f
                    Zj.a r5 = (Zj.a) r5
                    java.lang.Object r6 = r0.f32554e
                    androidx.paging.N$a r6 = (androidx.paging.N.a) r6
                    java.lang.Object r7 = r0.f32553d
                    T4.D r7 = (T4.D) r7
                    java.lang.Object r8 = r0.f32552c
                    Nj.G r8 = (Nj.G) r8
                    java.lang.Object r9 = r0.f32551b
                    androidx.paging.H r9 = (androidx.paging.H) r9
                    java.lang.Object r10 = r0.f32550a
                    androidx.paging.y r10 = (androidx.paging.C2951y) r10
                    p020ai.r.b(r13)
                    goto L286
                L18b:
                    java.lang.Object r12 = r0.f32554e
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32553d
                    T4.D r2 = (T4.D) r2
                    java.lang.Object r5 = r0.f32552c
                    Nj.G r5 = (Nj.G) r5
                    java.lang.Object r6 = r0.f32551b
                    androidx.paging.H r6 = (androidx.paging.H) r6
                    java.lang.Object r7 = r0.f32550a
                    androidx.paging.y r7 = (androidx.paging.C2951y) r7
                    p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L1a3
                    goto L1dd
                L1a3:
                    r13 = move-exception
                    goto L1e7
                L1a5:
                    java.lang.Object r12 = r0.f32555f
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32554e
                    androidx.paging.N$a r2 = (androidx.paging.N.a) r2
                    java.lang.Object r5 = r0.f32553d
                    T4.D r5 = (T4.D) r5
                    java.lang.Object r6 = r0.f32552c
                    Nj.G r6 = (Nj.G) r6
                    java.lang.Object r7 = r0.f32551b
                    androidx.paging.H r7 = (androidx.paging.H) r7
                    java.lang.Object r8 = r0.f32550a
                    androidx.paging.y r8 = (androidx.paging.C2951y) r8
                    p020ai.r.b(r13)
                    androidx.paging.N<Key, Value> r13 = r2.f32593b     // Catch: java.lang.Throwable -> L1a3
                    r0.f32550a = r8     // Catch: java.lang.Throwable -> L1a3
                    r0.f32551b = r7     // Catch: java.lang.Throwable -> L1a3
                    r0.f32552c = r6     // Catch: java.lang.Throwable -> L1a3
                    r0.f32553d = r5     // Catch: java.lang.Throwable -> L1a3
                    r0.f32554e = r12     // Catch: java.lang.Throwable -> L1a3
                    r0.f32555f = r4     // Catch: java.lang.Throwable -> L1a3
                    r2 = 3
                    r0.l = r2     // Catch: java.lang.Throwable -> L1a3
                    java.lang.Object r13 = r7.j(r13, r5, r0)     // Catch: java.lang.Throwable -> L1a3
                    if (r13 != r1) goto L1d9
                    goto L4b9
                L1d9:
                    r2 = r5
                    r5 = r6
                    r6 = r7
                    r7 = r8
                L1dd:
                    kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a3
                    r12.b(r4)
                    r8 = r5
                    r12 = r6
                    r10 = r7
                    goto L257
                L1e7:
                    r12.b(r4)
                    throw r13
                L1eb:
                    java.lang.Object r12 = r0.f32553d
                    Zj.a r12 = (Zj.a) r12
                    java.lang.Object r2 = r0.f32552c
                    androidx.paging.H r2 = (androidx.paging.H) r2
                    java.lang.Object r5 = r0.f32551b
                    androidx.paging.N$a r5 = (androidx.paging.N.a) r5
                    java.lang.Object r6 = r0.f32550a
                    androidx.paging.I$c$a r6 = (androidx.paging.I.c.a) r6
                    p020ai.r.b(r13)
                    goto L21c
                L1ff:
                    p020ai.r.b(r13)
                    androidx.paging.H<java.lang.Object, java.lang.Object> r2 = r12.f32547a
                    androidx.paging.N$a<Key, Value> r5 = r2.f32522h
                    Zj.c r13 = r5.f32592a
                    r0.f32550a = r12
                    r0.f32551b = r5
                    r0.f32552c = r2
                    r0.f32553d = r13
                    r0.l = r3
                    java.lang.Object r6 = r13.a(r0)
                    if (r6 != r1) goto L21a
                    goto L4b9
                L21a:
                    r6 = r12
                    r12 = r13
                L21c:
                    androidx.paging.N<Key, Value> r13 = r5.f32593b     // Catch: java.lang.Throwable -> L4df
                    androidx.paging.B r5 = r13.l     // Catch: java.lang.Throwable -> L4df
                    androidx.paging.y r5 = r5.d()     // Catch: java.lang.Throwable -> L4df
                    androidx.paging.m r2 = r2.f32519e     // Catch: java.lang.Throwable -> L4df
                    androidx.paging.m$b r2 = r2.f32813a     // Catch: java.lang.Throwable -> L4df
                    androidx.paging.o0$a r2 = r2.f32818c     // Catch: java.lang.Throwable -> L4df
                    androidx.paging.d0 r13 = r13.a(r2)     // Catch: java.lang.Throwable -> L4df
                    kotlin.Pair r2 = new kotlin.Pair     // Catch: java.lang.Throwable -> L4df
                    r2.<init>(r5, r13)     // Catch: java.lang.Throwable -> L4df
                    r12.b(r4)
                    java.lang.Object r12 = r2.component1()
                    androidx.paging.y r12 = (androidx.paging.C2951y) r12
                    java.lang.Object r13 = r2.component2()
                    androidx.paging.d0 r13 = (androidx.paging.d0) r13
                    androidx.paging.H<java.lang.Object, java.lang.Object> r13 = r6.f32547a
                    r13.getClass()
                    T4.D r13 = T4.D.REFRESH
                    androidx.paging.x r2 = r12.f32879a
                    boolean r2 = r2 instanceof androidx.paging.AbstractC2950x.a
                    androidx.paging.H<java.lang.Object, java.lang.Object> r5 = r6.f32547a
                    Nj.G r6 = r6.f32548b
                    if (r2 == 0) goto L2f7
                    r10 = r12
                    r2 = r13
                    r12 = r5
                    r8 = r6
                L257:
                    int[] r13 = androidx.paging.I.c.a.C0385a.f32549a
                    int r5 = r2.ordinal()
                    r13 = r13[r5]
                    if (r13 != r3) goto L265
                    r13 = r12
                    r6 = r2
                    r5 = r4
                    goto L298
                L265:
                    androidx.paging.N$a<Key, Value> r6 = r12.f32522h
                    Zj.c r5 = r6.f32592a
                    r0.f32550a = r10
                    r0.f32551b = r12
                    r0.f32552c = r8
                    r0.f32553d = r2
                    r0.f32554e = r6
                    r0.f32555f = r5
                    r0.f32556g = r2
                    r0.f32557h = r12
                    r13 = 4
                    r0.l = r13
                    java.lang.Object r13 = r5.a(r0)
                    if (r13 != r1) goto L284
                    goto L4b9
                L284:
                    r9 = r12
                    r7 = r2
                L286:
                    androidx.paging.N<Key, Value> r13 = r6.f32593b     // Catch: java.lang.Throwable -> L2f2
                    java.util.LinkedHashMap r13 = r13.f32591k     // Catch: java.lang.Throwable -> L2f2
                    java.lang.Object r13 = r13.get(r7)     // Catch: java.lang.Throwable -> L2f2
                    androidx.paging.o0 r13 = (androidx.paging.o0) r13     // Catch: java.lang.Throwable -> L2f2
                    r5.b(r4)
                    r5 = r13
                    r6 = r2
                    r2 = r7
                    r13 = r12
                    r12 = r9
                L298:
                    r0.f32550a = r10
                    r0.f32551b = r12
                    r0.f32552c = r8
                    r0.f32553d = r2
                    r0.f32554e = r4
                    r0.f32555f = r4
                    r0.f32556g = r4
                    r0.f32557h = r4
                    r7 = 5
                    r0.l = r7
                    java.lang.Object r13 = androidx.paging.H.c(r13, r6, r5, r0)
                    if (r13 != r1) goto L2b3
                    goto L4b9
                L2b3:
                    r6 = r12
                    r12 = r2
                    r5 = r8
                    r7 = r10
                L2b7:
                    T4.D r13 = T4.D.REFRESH
                    if (r12 != r13) goto L2e8
                    androidx.paging.N$a<Key, Value> r2 = r6.f32522h
                    Zj.c r12 = r2.f32592a
                    r0.f32550a = r7
                    r0.f32551b = r6
                    r0.f32552c = r5
                    r0.f32553d = r2
                    r0.f32554e = r12
                    r13 = 6
                    r0.l = r13
                    java.lang.Object r13 = r12.a(r0)
                    if (r13 != r1) goto L2d4
                    goto L4b9
                L2d4:
                    androidx.paging.N<Key, Value> r13 = r2.f32593b     // Catch: java.lang.Throwable -> L2ed
                    androidx.paging.B r13 = r13.l     // Catch: java.lang.Throwable -> L2ed
                    T4.D r2 = T4.D.REFRESH     // Catch: java.lang.Throwable -> L2ed
                    androidx.paging.x r13 = r13.a(r2)     // Catch: java.lang.Throwable -> L2ed
                    r12.b(r4)
                    boolean r12 = r13 instanceof androidx.paging.AbstractC2950x.a
                    if (r12 != 0) goto L2e8
                    androidx.paging.H.d(r6, r5)
                L2e8:
                    r12 = r6
                    r6 = r5
                    r5 = r12
                    r12 = r7
                    goto L2f7
                L2ed:
                    r13 = move-exception
                    r12.b(r4)
                    throw r13
                L2f2:
                    r12 = move-exception
                    r5.b(r4)
                    throw r12
                L2f7:
                    T4.D r13 = T4.D.PREPEND
                    androidx.paging.x r2 = r12.f32880b
                    boolean r2 = r2 instanceof androidx.paging.AbstractC2950x.a
                    if (r2 == 0) goto L3f3
                    T4.D r2 = T4.D.REFRESH
                    if (r13 == r2) goto L34c
                    androidx.paging.N$a<Key, Value> r2 = r5.f32522h
                    Zj.c r7 = r2.f32592a
                    r0.f32550a = r12
                    r0.f32551b = r5
                    r0.f32552c = r6
                    r0.f32553d = r13
                    r0.f32554e = r2
                    r0.f32555f = r7
                    r8 = 7
                    r0.l = r8
                    java.lang.Object r8 = r7.a(r0)
                    if (r8 != r1) goto L31e
                    goto L4b9
                L31e:
                    r11 = r7
                    r7 = r12
                    r12 = r11
                    r11 = r6
                    r6 = r5
                    r5 = r11
                L324:
                    androidx.paging.N<Key, Value> r2 = r2.f32593b     // Catch: java.lang.Throwable -> L113
                    r0.f32550a = r7     // Catch: java.lang.Throwable -> L113
                    r0.f32551b = r6     // Catch: java.lang.Throwable -> L113
                    r0.f32552c = r5     // Catch: java.lang.Throwable -> L113
                    r0.f32553d = r13     // Catch: java.lang.Throwable -> L113
                    r0.f32554e = r12     // Catch: java.lang.Throwable -> L113
                    r0.f32555f = r4     // Catch: java.lang.Throwable -> L113
                    r8 = 8
                    r0.l = r8     // Catch: java.lang.Throwable -> L113
                    java.lang.Object r2 = r6.j(r2, r13, r0)     // Catch: java.lang.Throwable -> L113
                    if (r2 != r1) goto L33e
                    goto L4b9
                L33e:
                    r2 = r13
                L33f:
                    kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L113
                    r12.b(r4)
                    r8 = r5
                    r12 = r6
                    r10 = r7
                    goto L350
                L348:
                    r12.b(r4)
                    throw r13
                L34c:
                    r10 = r12
                    r2 = r13
                    r12 = r5
                    r8 = r6
                L350:
                    int[] r13 = androidx.paging.I.c.a.C0385a.f32549a
                    int r5 = r2.ordinal()
                    r13 = r13[r5]
                    if (r13 != r3) goto L35e
                    r13 = r12
                    r6 = r2
                    r5 = r4
                    goto L392
                L35e:
                    androidx.paging.N$a<Key, Value> r6 = r12.f32522h
                    Zj.c r5 = r6.f32592a
                    r0.f32550a = r10
                    r0.f32551b = r12
                    r0.f32552c = r8
                    r0.f32553d = r2
                    r0.f32554e = r6
                    r0.f32555f = r5
                    r0.f32556g = r2
                    r0.f32557h = r12
                    r13 = 9
                    r0.l = r13
                    java.lang.Object r13 = r5.a(r0)
                    if (r13 != r1) goto L37e
                    goto L4b9
                L37e:
                    r9 = r12
                    r7 = r2
                L380:
                    androidx.paging.N<Key, Value> r13 = r6.f32593b     // Catch: java.lang.Throwable -> L3ee
                    java.util.LinkedHashMap r13 = r13.f32591k     // Catch: java.lang.Throwable -> L3ee
                    java.lang.Object r13 = r13.get(r7)     // Catch: java.lang.Throwable -> L3ee
                    androidx.paging.o0 r13 = (androidx.paging.o0) r13     // Catch: java.lang.Throwable -> L3ee
                    r5.b(r4)
                    r5 = r13
                    r6 = r2
                    r2 = r7
                    r13 = r12
                    r12 = r9
                L392:
                    r0.f32550a = r10
                    r0.f32551b = r12
                    r0.f32552c = r8
                    r0.f32553d = r2
                    r0.f32554e = r4
                    r0.f32555f = r4
                    r0.f32556g = r4
                    r0.f32557h = r4
                    r7 = 10
                    r0.l = r7
                    java.lang.Object r13 = androidx.paging.H.c(r13, r6, r5, r0)
                    if (r13 != r1) goto L3ae
                    goto L4b9
                L3ae:
                    r6 = r12
                    r12 = r2
                    r5 = r8
                    r7 = r10
                L3b2:
                    T4.D r13 = T4.D.REFRESH
                    if (r12 != r13) goto L3e4
                    androidx.paging.N$a<Key, Value> r2 = r6.f32522h
                    Zj.c r12 = r2.f32592a
                    r0.f32550a = r7
                    r0.f32551b = r6
                    r0.f32552c = r5
                    r0.f32553d = r2
                    r0.f32554e = r12
                    r13 = 11
                    r0.l = r13
                    java.lang.Object r13 = r12.a(r0)
                    if (r13 != r1) goto L3d0
                    goto L4b9
                L3d0:
                    androidx.paging.N<Key, Value> r13 = r2.f32593b     // Catch: java.lang.Throwable -> L3e9
                    androidx.paging.B r13 = r13.l     // Catch: java.lang.Throwable -> L3e9
                    T4.D r2 = T4.D.REFRESH     // Catch: java.lang.Throwable -> L3e9
                    androidx.paging.x r13 = r13.a(r2)     // Catch: java.lang.Throwable -> L3e9
                    r12.b(r4)
                    boolean r12 = r13 instanceof androidx.paging.AbstractC2950x.a
                    if (r12 != 0) goto L3e4
                    androidx.paging.H.d(r6, r5)
                L3e4:
                    r12 = r6
                    r6 = r5
                    r5 = r12
                    r12 = r7
                    goto L3f3
                L3e9:
                    r13 = move-exception
                    r12.b(r4)
                    throw r13
                L3ee:
                    r12 = move-exception
                    r5.b(r4)
                    throw r12
                L3f3:
                    T4.D r13 = T4.D.APPEND
                    androidx.paging.x r12 = r12.f32881c
                    boolean r12 = r12 instanceof androidx.paging.AbstractC2950x.a
                    if (r12 == 0) goto L4dc
                    T4.D r12 = T4.D.REFRESH
                    if (r13 == r12) goto L441
                    androidx.paging.N$a<Key, Value> r2 = r5.f32522h
                    Zj.c r12 = r2.f32592a
                    r0.f32550a = r5
                    r0.f32551b = r6
                    r0.f32552c = r13
                    r0.f32553d = r2
                    r0.f32554e = r12
                    r7 = 12
                    r0.l = r7
                    java.lang.Object r7 = r12.a(r0)
                    if (r7 != r1) goto L419
                    goto L4b9
                L419:
                    r11 = r6
                    r6 = r5
                    r5 = r11
                L41c:
                    androidx.paging.N<Key, Value> r2 = r2.f32593b     // Catch: java.lang.Throwable -> L87
                    r0.f32550a = r6     // Catch: java.lang.Throwable -> L87
                    r0.f32551b = r5     // Catch: java.lang.Throwable -> L87
                    r0.f32552c = r13     // Catch: java.lang.Throwable -> L87
                    r0.f32553d = r12     // Catch: java.lang.Throwable -> L87
                    r0.f32554e = r4     // Catch: java.lang.Throwable -> L87
                    r7 = 13
                    r0.l = r7     // Catch: java.lang.Throwable -> L87
                    java.lang.Object r2 = r6.j(r2, r13, r0)     // Catch: java.lang.Throwable -> L87
                    if (r2 != r1) goto L434
                    goto L4b9
                L434:
                    r2 = r13
                L435:
                    kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L87
                    r12.b(r4)
                    r7 = r5
                    r12 = r6
                    goto L444
                L43d:
                    r12.b(r4)
                    throw r13
                L441:
                    r2 = r13
                    r12 = r5
                    r7 = r6
                L444:
                    int[] r13 = androidx.paging.I.c.a.C0385a.f32549a
                    int r5 = r2.ordinal()
                    r13 = r13[r5]
                    if (r13 != r3) goto L452
                    r13 = r12
                    r5 = r2
                    r3 = r4
                    goto L483
                L452:
                    androidx.paging.N$a<Key, Value> r5 = r12.f32522h
                    Zj.c r3 = r5.f32592a
                    r0.f32550a = r12
                    r0.f32551b = r7
                    r0.f32552c = r2
                    r0.f32553d = r5
                    r0.f32554e = r3
                    r0.f32555f = r2
                    r0.f32556g = r12
                    r13 = 14
                    r0.l = r13
                    java.lang.Object r13 = r3.a(r0)
                    if (r13 != r1) goto L46f
                    goto L4b9
                L46f:
                    r8 = r12
                    r6 = r2
                L471:
                    androidx.paging.N<Key, Value> r13 = r5.f32593b     // Catch: java.lang.Throwable -> L4d7
                    java.util.LinkedHashMap r13 = r13.f32591k     // Catch: java.lang.Throwable -> L4d7
                    java.lang.Object r13 = r13.get(r6)     // Catch: java.lang.Throwable -> L4d7
                    androidx.paging.o0 r13 = (androidx.paging.o0) r13     // Catch: java.lang.Throwable -> L4d7
                    r3.b(r4)
                    r3 = r13
                    r5 = r2
                    r2 = r6
                    r13 = r12
                    r12 = r8
                L483:
                    r0.f32550a = r12
                    r0.f32551b = r7
                    r0.f32552c = r2
                    r0.f32553d = r4
                    r0.f32554e = r4
                    r0.f32555f = r4
                    r0.f32556g = r4
                    r6 = 15
                    r0.l = r6
                    java.lang.Object r13 = androidx.paging.H.c(r13, r5, r3, r0)
                    if (r13 != r1) goto L49c
                    goto L4b9
                L49c:
                    r3 = r12
                    r12 = r2
                    r2 = r7
                L49f:
                    T4.D r13 = T4.D.REFRESH
                    if (r12 != r13) goto L4dc
                    androidx.paging.N$a<Key, Value> r12 = r3.f32522h
                    Zj.c r13 = r12.f32592a
                    r0.f32550a = r3
                    r0.f32551b = r2
                    r0.f32552c = r12
                    r0.f32553d = r13
                    r5 = 16
                    r0.l = r5
                    java.lang.Object r0 = r13.a(r0)
                    if (r0 != r1) goto L4ba
                L4b9:
                    return r1
                L4ba:
                    r1 = r12
                    r12 = r13
                    r0 = r3
                L4bd:
                    androidx.paging.N<Key, Value> r13 = r1.f32593b     // Catch: java.lang.Throwable -> L4d2
                    androidx.paging.B r13 = r13.l     // Catch: java.lang.Throwable -> L4d2
                    T4.D r1 = T4.D.REFRESH     // Catch: java.lang.Throwable -> L4d2
                    androidx.paging.x r13 = r13.a(r1)     // Catch: java.lang.Throwable -> L4d2
                    r12.b(r4)
                    boolean r12 = r13 instanceof androidx.paging.AbstractC2950x.a
                    if (r12 != 0) goto L4dc
                    androidx.paging.H.d(r0, r2)
                    goto L4dc
                L4d2:
                    r13 = move-exception
                    r12.b(r4)
                    throw r13
                L4d7:
                    r12 = move-exception
                    r3.b(r4)
                    throw r12
                L4dc:
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    return r12
                L4df:
                    r13 = move-exception
                    r12.b(r4)
                    throw r13
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    kotlin.Unit r1 = (kotlin.Unit) r1
                    java.lang.Object r0 = r0.c(r2)
                    return r0
            }
        }

        public c(Pj.c r1, androidx.paging.H r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f32545c = r1
                r0.f32546d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.paging.I$c r0 = new androidx.paging.I$c
                Pj.c r1 = r2.f32545c
                androidx.paging.H<java.lang.Object, java.lang.Object> r2 = r2.f32546d
                r0.<init>(r1, r2, r4)
                r0.f32544b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.paging.I$c r0 = (androidx.paging.I.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f32543a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L32
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f32544b
                Nj.G r6 = (Nj.G) r6
                Pj.c r1 = r5.f32545c
                Qj.c r1 = com.apple.android.music.library3.Q0.m(r1)
                androidx.paging.I$c$a r3 = new androidx.paging.I$c$a
                androidx.paging.H<java.lang.Object, java.lang.Object> r4 = r5.f32546d
                r3.<init>(r4, r6)
                r5.f32543a = r2
                java.lang.Object r5 = r1.collect(r3, r5)
                if (r5 != r0) goto L32
                return r0
            L32:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public I(androidx.paging.H<java.lang.Object, java.lang.Object> r1, kotlin.coroutines.Continuation<? super androidx.paging.I> r2) {
            r0 = this;
            r0.f32531f = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.paging.I r0 = new androidx.paging.I
            androidx.paging.H<java.lang.Object, java.lang.Object> r1 = r1.f32531f
            r0.<init>(r1, r3)
            r0.f32530e = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(T4.p0<androidx.paging.C<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            T4.p0 r1 = (T4.p0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.I r0 = (androidx.paging.I) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f32529d
            r2 = 3
            r3 = 0
            r4 = 2
            r5 = 1
            androidx.paging.H<java.lang.Object, java.lang.Object> r6 = r9.f32531f
            if (r1 == 0) goto L56
            if (r1 == r5) goto L33
            if (r1 == r4) goto L2b
            if (r1 != r2) goto L23
            java.lang.Object r0 = r9.f32527b
            Zj.a r0 = (Zj.a) r0
            java.lang.Object r1 = r9.f32526a
            androidx.paging.N$a r1 = (androidx.paging.N.a) r1
            java.lang.Object r9 = r9.f32530e
            T4.p0 r9 = (T4.p0) r9
            p020ai.r.b(r10)
            goto Lac
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L2b:
            java.lang.Object r1 = r9.f32530e
            T4.p0 r1 = (T4.p0) r1
            p020ai.r.b(r10)
            goto L96
        L33:
            Zj.c r1 = r9.f32528c
            java.lang.Object r5 = r9.f32527b
            androidx.paging.N$a r5 = (androidx.paging.N.a) r5
            java.lang.Object r7 = r9.f32526a
            T4.j0 r7 = (T4.j0) r7
            java.lang.Object r8 = r9.f32530e
            T4.p0 r8 = (T4.p0) r8
            p020ai.r.b(r10)
            androidx.paging.N<Key, Value> r10 = r5.f32593b     // Catch: java.lang.Throwable -> L51
            androidx.paging.d0 r10 = r10.a(r3)     // Catch: java.lang.Throwable -> L51
            r1.b(r3)
            r7.a(r10)
            goto L84
        L51:
            r9 = move-exception
            r1.b(r3)
            throw r9
        L56:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f32530e
            r8 = r10
            T4.p0 r8 = (T4.p0) r8
            java.util.concurrent.atomic.AtomicBoolean r10 = r6.f32520f
            r1 = 0
            boolean r10 = r10.compareAndSet(r1, r5)
            if (r10 == 0) goto Lc8
            androidx.paging.I$a r10 = new androidx.paging.I$a
            r10.<init>(r6, r8, r3)
            Nj.C1699g.c(r8, r3, r3, r10, r2)
            r10 = 6
            Pj.c r10 = Pj.k.a(r1, r10, r3)
            androidx.paging.I$b r1 = new androidx.paging.I$b
            r1.<init>(r10, r6, r3)
            Nj.C1699g.c(r8, r3, r3, r1, r2)
            androidx.paging.I$c r1 = new androidx.paging.I$c
            r1.<init>(r10, r6, r3)
            Nj.C1699g.c(r8, r3, r3, r1, r2)
        L84:
            r9.f32530e = r8
            r9.f32526a = r3
            r9.f32527b = r3
            r9.f32528c = r3
            r9.f32529d = r4
            java.lang.Object r10 = r6.f(r9)
            if (r10 != r0) goto L95
            goto La8
        L95:
            r1 = r8
        L96:
            androidx.paging.N$a<Key, Value> r10 = r6.f32522h
            Zj.c r4 = r10.f32592a
            r9.f32530e = r1
            r9.f32526a = r10
            r9.f32527b = r4
            r9.f32529d = r2
            java.lang.Object r9 = r4.a(r9)
            if (r9 != r0) goto La9
        La8:
            return r0
        La9:
            r9 = r1
            r0 = r4
            r1 = r10
        Lac:
            androidx.paging.N<Key, Value> r10 = r1.f32593b     // Catch: java.lang.Throwable -> Lc3
            androidx.paging.B r10 = r10.l     // Catch: java.lang.Throwable -> Lc3
            T4.D r1 = T4.D.REFRESH     // Catch: java.lang.Throwable -> Lc3
            androidx.paging.x r10 = r10.a(r1)     // Catch: java.lang.Throwable -> Lc3
            r0.b(r3)
            boolean r10 = r10 instanceof androidx.paging.AbstractC2950x.a
            if (r10 != 0) goto Lc0
            androidx.paging.H.d(r6, r9)
        Lc0:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lc3:
            r9 = move-exception
            r0.b(r3)
            throw r9
        Lc8:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?"
            r9.<init>(r10)
            throw r9
    }
}
