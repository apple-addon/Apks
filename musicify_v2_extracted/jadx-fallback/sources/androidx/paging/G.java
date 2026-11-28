package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcher$flow$1", f = "PageFetcher.kt", l = {136}, m = "invokeSuspend")
public final class G extends p150gi.i implements p308oi.p<T4.p0<androidx.paging.W<java.lang.Object>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f32501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.F<java.lang.Object, java.lang.Object> f32502c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcher$flow$1$1", f = "PageFetcher.kt", l = {63, 63}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.Boolean>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f32504b;

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.paging.G$a r1 = new androidx.paging.G$a
                r0 = 2
                r1.<init>(r0, r3)
                r1.f32504b = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.paging.G$a r0 = (androidx.paging.G.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f32503a
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r7)
                goto L41
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L19:
                java.lang.Object r1 = r6.f32504b
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r7)
                T4.i0 r7 = (T4.i0) r7
                goto L2c
            L23:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f32504b
                r1 = r7
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                r7 = r2
            L2c:
                T4.i0 r5 = T4.i0.LAUNCH_INITIAL_REFRESH
                if (r7 != r5) goto L31
                goto L32
            L31:
                r4 = 0
            L32:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
                r6.f32504b = r2
                r6.f32503a = r3
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L41
                return r0
            L41:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcher$flow$1$2", f = "PageFetcher.kt", l = {73, 77}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.q<androidx.paging.F.a<java.lang.Object, java.lang.Object>, java.lang.Boolean, kotlin.coroutines.Continuation<? super androidx.paging.F.a<java.lang.Object, java.lang.Object>>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.paging.b0 f32505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ androidx.paging.F.a f32507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.F<java.lang.Object, java.lang.Object> f32508d;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r1 = this;
                    java.lang.Object r1 = r1.receiver
                    androidx.paging.F r1 = (androidx.paging.F) r1
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    E8.h r1 = r1.f32491c
                    r1.c(r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public b(androidx.paging.F r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f32508d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(androidx.paging.F.a<java.lang.Object, java.lang.Object> r1, java.lang.Boolean r2, kotlin.coroutines.Continuation<? super androidx.paging.F.a<java.lang.Object, java.lang.Object>> r3) {
                r0 = this;
                androidx.paging.F$a r1 = (androidx.paging.F.a) r1
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                r2.booleanValue()
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                androidx.paging.G$b r2 = new androidx.paging.G$b
                androidx.paging.F<java.lang.Object, java.lang.Object> r0 = r0.f32508d
                r2.<init>(r0, r3)
                r2.f32507c = r1
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r2.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.f32506b
                r2 = 0
                r3 = 2
                androidx.paging.F<java.lang.Object, java.lang.Object> r6 = r14.f32508d
                r4 = 1
                if (r1 == 0) goto L28
                if (r1 == r4) goto L21
                if (r1 != r3) goto L19
                androidx.paging.b0 r0 = r14.f32505a
                androidx.paging.F$a r14 = r14.f32507c
                p020ai.r.b(r15)
                r5 = r0
                r0 = r15
                goto L55
            L19:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L21:
                androidx.paging.F$a r1 = r14.f32507c
                p020ai.r.b(r15)
                r5 = r15
                goto L40
            L28:
                p020ai.r.b(r15)
                androidx.paging.F$a r1 = r14.f32507c
                if (r1 == 0) goto L34
                androidx.paging.H<Key, Value> r5 = r1.f32494a
                androidx.paging.b0<Key, Value> r5 = r5.f32516b
                goto L35
            L34:
                r5 = r2
            L35:
                r14.f32507c = r1
                r14.f32506b = r4
                java.lang.Object r5 = androidx.paging.F.a(r6, r5, r14)
                if (r5 != r0) goto L40
                goto L52
            L40:
                androidx.paging.b0 r5 = (androidx.paging.b0) r5
                if (r1 == 0) goto L5a
                androidx.paging.H<Key, Value> r7 = r1.f32494a
                r14.f32507c = r1
                r14.f32505a = r5
                r14.f32506b = r3
                java.lang.Object r14 = r7.e(r14)
                if (r14 != r0) goto L53
            L52:
                return r0
            L53:
                r0 = r14
                r14 = r1
            L55:
                androidx.paging.d0 r0 = (androidx.paging.d0) r0
                r1 = r14
            L58:
                r14 = r5
                goto L5c
            L5a:
                r0 = r2
                goto L58
            L5c:
                if (r0 == 0) goto L61
                java.util.List<androidx.paging.b0$b$b<Key, Value>> r3 = r0.f32706a
                goto L62
            L61:
                r3 = r2
            L62:
                java.util.Collection r3 = (java.util.Collection) r3
                if (r3 == 0) goto L6c
                boolean r3 = r3.isEmpty()
                if (r3 == 0) goto L7e
            L6c:
                if (r1 == 0) goto L7e
                androidx.paging.d0<Key, Value> r3 = r1.f32495b
                if (r3 == 0) goto L7e
                java.util.List<androidx.paging.b0$b$b<Key, Value>> r5 = r3.f32706a
                java.util.Collection r5 = (java.util.Collection) r5
                boolean r5 = r5.isEmpty()
                r5 = r5 ^ r4
                if (r5 != r4) goto L7e
                r0 = r3
            L7e:
                if (r0 == 0) goto L83
                java.lang.Integer r3 = r0.f32707b
                goto L84
            L83:
                r3 = r2
            L84:
                if (r3 != 0) goto L94
                if (r1 == 0) goto L8f
                androidx.paging.d0<Key, Value> r3 = r1.f32495b
                if (r3 == 0) goto L8f
                java.lang.Integer r3 = r3.f32707b
                goto L90
            L8f:
                r3 = r2
            L90:
                if (r3 == 0) goto L94
                androidx.paging.d0<Key, Value> r0 = r1.f32495b
            L94:
                r12 = r0
                if (r12 != 0) goto L9c
                r6.getClass()
                r0 = r2
                goto Lc8
            L9c:
                java.lang.Object r0 = r14.b(r12)
                java.lang.String r3 = android.os.Build.ID
                if (r3 == 0) goto Lc8
                java.lang.String r3 = "Paging"
                r4 = 3
                boolean r3 = android.util.Log.isLoggable(r3, r4)
                if (r3 == 0) goto Lc8
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Refresh key "
                r3.<init>(r4)
                r3.append(r0)
                java.lang.String r4 = " returned from PagingSource "
                r3.append(r4)
                r3.append(r14)
                java.lang.String r3 = r3.toString()
                java.lang.String r4 = "message"
                kotlin.jvm.internal.l.g(r3, r4)
            Lc8:
                if (r1 == 0) goto Ld1
                androidx.paging.H<Key, Value> r3 = r1.f32494a
                Nj.t0 r3 = r3.f32523i
                r3.a(r2)
            Ld1:
                if (r1 == 0) goto Ld8
                Nj.t0 r1 = r1.f32496c
                r1.a(r2)
            Ld8:
                androidx.paging.F$a r1 = new androidx.paging.F$a
                T4.b0 r2 = r6.f32490b
                E8.h r3 = r6.f32492d
                java.lang.Object r3 = r3.f3286b
                r11 = r3
                T4.q r11 = (T4.C2367q) r11
                androidx.paging.G$b$a r4 = new androidx.paging.G$b$a
                java.lang.String r9 = "refresh()V"
                r10 = 0
                r5 = 0
                java.lang.Class<androidx.paging.F> r7 = androidx.paging.F.class
                java.lang.String r8 = "refresh"
                r4.<init>(r5, r6, r7, r8, r9, r10)
                androidx.paging.H r7 = new androidx.paging.H
                r9 = r14
                r8 = r0
                r10 = r2
                r13 = r4
                r7.<init>(r8, r9, r10, r11, r12, r13)
                Nj.t0 r14 = Nj.C1727u0.c()
                r1.<init>(r7, r12, r14)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcher$flow$1$3$downstreamFlow$1", f = "PageFetcher.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<androidx.paging.C<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f32509a;

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.paging.G$c r1 = new androidx.paging.G$c
                r0 = 2
                r1.<init>(r0, r3)
                r1.f32509a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(androidx.paging.C<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.paging.C r1 = (androidx.paging.C) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.paging.G$c r0 = (androidx.paging.G.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f32509a
                androidx.paging.C r1 = (androidx.paging.C) r1
                java.lang.String r2 = android.os.Build.ID
                if (r2 == 0) goto L18
                java.lang.String r2 = "Paging"
                r0 = 2
                boolean r2 = android.util.Log.isLoggable(r2, r0)
                if (r2 == 0) goto L18
                r2 = 1
                goto L19
            L18:
                r2 = 0
            L19:
                if (r2 == 0) goto L2e
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r0 = "Sent "
                r2.<init>(r0)
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                java.lang.String r2 = "message"
                kotlin.jvm.internal.l.g(r1, r2)
            L2e:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d implements Qj.InterfaceC1833h, kotlin.jvm.internal.InterfaceC5264h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T4.p0<androidx.paging.W<java.lang.Object>> f32510a;

        public d(T4.p0<androidx.paging.W<java.lang.Object>> r1) {
                r0 = this;
                r0.<init>()
                r0.f32510a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                androidx.paging.W r1 = (androidx.paging.W) r1
                T4.p0<androidx.paging.W<java.lang.Object>> r0 = r0.f32510a
                java.lang.Object r0 = r0.I(r1, r2)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r1) goto Ld
                return r0
            Ld:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof Qj.InterfaceC1833h
                r1 = 0
                if (r0 == 0) goto L18
                boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
                if (r0 == 0) goto L18
                ai.f r2 = r2.getFunctionDelegate()
                kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
                ai.f r3 = r3.getFunctionDelegate()
                boolean r2 = r2.equals(r3)
                return r2
            L18:
                return r1
        }

        @Override // kotlin.jvm.internal.InterfaceC5264h
        public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
                r7 = this;
                kotlin.jvm.internal.k r0 = new kotlin.jvm.internal.k
                java.lang.String r5 = "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
                r6 = 0
                r1 = 2
                T4.p0<androidx.paging.W<java.lang.Object>> r2 = r7.f32510a
                java.lang.Class<T4.p0> r3 = T4.p0.class
                java.lang.String r4 = "send"
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        public final int hashCode() {
                r0 = this;
                ai.f r0 = r0.getFunctionDelegate()
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", f = "PageFetcher.kt", l = {105}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super androidx.paging.W<java.lang.Object>>, androidx.paging.F.a<java.lang.Object, java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f32512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f32513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.F f32514d;

        public e(androidx.paging.F r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f32514d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super androidx.paging.W<java.lang.Object>> r2, androidx.paging.F.a<java.lang.Object, java.lang.Object> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                androidx.paging.G$e r0 = new androidx.paging.G$e
                androidx.paging.F r1 = r1.f32514d
                r0.<init>(r1, r4)
                r0.f32512b = r2
                r0.f32513c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f32511a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r9)
                goto L51
            Ld:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L15:
                p020ai.r.b(r9)
                Qj.h r9 = r8.f32512b
                java.lang.Object r1 = r8.f32513c
                androidx.paging.F$a r1 = (androidx.paging.F.a) r1
                androidx.paging.H<Key, Value> r3 = r1.f32494a
                androidx.paging.F r4 = r8.f32514d
                r4.getClass()
                androidx.paging.G$c r5 = new androidx.paging.G$c
                r6 = 2
                r7 = 0
                r5.<init>(r6, r7)
                Qj.b0 r6 = new Qj.b0
                Qj.y r3 = r3.f32524j
                r6.<init>(r3, r5)
                androidx.paging.W r3 = new androidx.paging.W
                androidx.paging.F$c r5 = new androidx.paging.F$c
                E8.h r7 = r4.f32492d
                r5.<init>(r4, r7)
                androidx.paging.F$b r4 = new androidx.paging.F$b
                androidx.paging.H<Key, Value> r1 = r1.f32494a
                r4.<init>(r1)
                T4.c0 r1 = T4.c0.f20948a
                r3.<init>(r6, r5, r4, r1)
                r8.f32511a = r2
                java.lang.Object r8 = r9.emit(r3, r8)
                if (r8 != r0) goto L51
                return r0
            L51:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public G(androidx.paging.F r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f32502c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.paging.G r0 = new androidx.paging.G
            androidx.paging.F<java.lang.Object, java.lang.Object> r1 = r1.f32502c
            r0.<init>(r1, r3)
            r0.f32501b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(T4.p0<androidx.paging.W<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            T4.p0 r1 = (T4.p0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.G r0 = (androidx.paging.G) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f32500a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L60
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f32501b
            T4.p0 r8 = (T4.p0) r8
            androidx.paging.F<java.lang.Object, java.lang.Object> r1 = r7.f32502c
            E8.h r3 = r1.f32491c
            java.lang.Object r3 = r3.f3286b
            T4.q r3 = (T4.C2367q) r3
            androidx.paging.G$a r4 = new androidx.paging.G$a
            r5 = 2
            r6 = 0
            r4.<init>(r5, r6)
            Qj.y r5 = new Qj.y
            r5.<init>(r3, r4)
            androidx.paging.G$b r3 = new androidx.paging.G$b
            r3.<init>(r1, r6)
            T4.v r4 = new T4.v
            r4.<init>(r5, r3, r6)
            Qj.m0 r3 = new Qj.m0
            r3.<init>(r4)
            Qj.a0 r4 = new Qj.a0
            r4.<init>(r3)
            androidx.paging.G$e r3 = new androidx.paging.G$e
            r3.<init>(r1, r6)
            T4.w r1 = new T4.w
            r1.<init>(r4, r3, r6)
            Qj.g r1 = T4.o0.a(r1)
            androidx.paging.G$d r3 = new androidx.paging.G$d
            r3.<init>(r8)
            r7.f32500a = r2
            java.lang.Object r7 = r1.collect(r3, r7)
            if (r7 != r0) goto L60
            return r0
        L60:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
