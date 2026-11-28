package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1", f = "AlbumFragment.kt", l = {1122, 1131}, m = "invokeSuspend")
public final class C3309p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f39242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f39243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f39244d;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1$1", f = "AlbumFragment.kt", l = {1123}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f39246b;

        public a(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.C3309p.a> r2) {
                r0 = this;
                r0.f39246b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.p$a r1 = new com.apple.android.music.collection.mediaapi.fragment.p$a
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = r0.f39246b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.p$a r0 = (com.apple.android.music.collection.mediaapi.fragment.C3309p.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39245a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3a
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r6 = r5.f39246b
                androidx.fragment.app.t r1 = r6.getActivity()
                boolean r3 = r1 instanceof com.apple.android.music.common.activity.PlayerActivity
                r4 = 0
                if (r3 == 0) goto L26
                com.apple.android.music.common.activity.PlayerActivity r1 = (com.apple.android.music.common.activity.PlayerActivity) r1
                goto L27
            L26:
                r1 = r4
            L27:
                if (r1 == 0) goto L3d
                androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.f41242Y0
                if (r1 == 0) goto L3d
                androidx.fragment.app.t r6 = r6.getActivity()
                r5.f39245a = r2
                java.lang.Object r6 = com.apple.android.music.common.views.G.g(r1, r6, r5)
                if (r6 != r0) goto L3a
                return r0
            L3a:
                r4 = r6
                java.lang.Boolean r4 = (java.lang.Boolean) r4
            L3d:
                int r5 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "scrollToHighlightedTrack(): ... Player bottom sheet now initialized. Playing showing: "
                r5.<init>(r6)
                r5.append(r4)
                java.lang.String r6 = " ..."
                r5.append(r6)
                java.lang.String r5 = r5.toString()
                java.lang.String r6 = "AlbumFragment"
                int r5 = android.util.Log.i(r6, r5)
                java.lang.Integer r6 = new java.lang.Integer
                r6.<init>(r5)
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1$2", f = "AlbumFragment.kt", l = {1133}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f39248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f39249c;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.view.View f39250a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f39251b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f39252c;

            public a(android.view.View r1, int r2, com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f39250a = r1
                    r0.f39251b = r2
                    r0.f39252c = r3
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r1 = this;
                    int r0 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
                    com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = r1.f39252c
                    com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r0.f38635f
                    if (r0 == 0) goto L14
                    androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
                    if (r0 == 0) goto L13
                    int r1 = r1.f39251b
                    r0.H0(r1)
                L13:
                    return
                L14:
                    java.lang.String r1 = "recyclerView"
                    kotlin.jvm.internal.l.m(r1)
                    r1 = 0
                    throw r1
            }
        }

        public b(long r1, com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r3, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.C3309p.b> r4) {
                r0 = this;
                r0.f39248b = r1
                r0.f39249c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.fragment.p$b r3 = new com.apple.android.music.collection.mediaapi.fragment.p$b
                long r0 = r2.f39248b
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = r2.f39249c
                r3.<init>(r0, r2, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.p$b r0 = (com.apple.android.music.collection.mediaapi.fragment.C3309p.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f39247a
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = r8.f39249c
                r3 = 0
                r4 = 1
                java.lang.String r5 = "recyclerView"
                if (r1 == 0) goto L1a
                if (r1 != r4) goto L12
                p020ai.r.b(r9)
                goto L34
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1a:
                p020ai.r.b(r9)
                int r9 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
                com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r9 = r2.f38635f
                if (r9 == 0) goto L75
                androidx.recyclerview.widget.RecyclerView$f r9 = r9.getAdapter()
                if (r9 == 0) goto L37
                r8.f39247a = r4
                long r6 = r8.f39248b
                java.lang.Object r9 = com.apple.android.music.common.views.G.c(r9, r6, r8)
                if (r9 != r0) goto L34
                return r0
            L34:
                java.lang.Integer r9 = (java.lang.Integer) r9
                goto L38
            L37:
                r9 = r3
            L38:
                if (r9 == 0) goto L74
                int r8 = r9.intValue()
                int r9 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
                com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r9 = r2.f38635f
                if (r9 == 0) goto L70
                boolean r9 = r9.isShown()
                if (r9 == 0) goto L5e
                com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r9 = r2.f38635f
                if (r9 == 0) goto L5a
                androidx.recyclerview.widget.RecyclerView$n r9 = r9.getLayoutManager()
                if (r9 == 0) goto L74
                r9.H0(r8)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L5a:
                kotlin.jvm.internal.l.m(r5)
                throw r3
            L5e:
                com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r9 = r2.f38635f
                if (r9 == 0) goto L6c
                com.apple.android.music.collection.mediaapi.fragment.p$b$a r0 = new com.apple.android.music.collection.mediaapi.fragment.p$b$a
                r0.<init>(r9, r8, r2)
                x2.t r8 = p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r9, r0)
                return r8
            L6c:
                kotlin.jvm.internal.l.m(r5)
                throw r3
            L70:
                kotlin.jvm.internal.l.m(r5)
                throw r3
            L74:
                return r3
            L75:
                kotlin.jvm.internal.l.m(r5)
                throw r3
        }
    }

    public C3309p(long r1, com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f39243c = r3
            r0.f39244d = r1
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            com.apple.android.music.collection.mediaapi.fragment.p r0 = new com.apple.android.music.collection.mediaapi.fragment.p
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1 = r4.f39243c
            long r2 = r4.f39244d
            r0.<init>(r2, r1, r6)
            r0.f39242b = r5
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.p r0 = (com.apple.android.music.collection.mediaapi.fragment.C3309p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f39241a
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = r7.f39243c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            java.lang.Object r7 = r7.f39242b
            Nj.G r7 = (Nj.G) r7
            p020ai.r.b(r8)     // Catch: Nj.Q0 -> L17
            goto L66
        L17:
            r8 = move-exception
            goto L61
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L21:
            java.lang.Object r1 = r7.f39242b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r8)     // Catch: Nj.Q0 -> L49
            goto L43
        L29:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f39242b
            r1 = r8
            Nj.G r1 = (Nj.G) r1
            com.apple.android.music.collection.mediaapi.fragment.p$a r8 = new com.apple.android.music.collection.mediaapi.fragment.p$a     // Catch: Nj.Q0 -> L49
            r8.<init>(r2, r3)     // Catch: Nj.Q0 -> L49
            r7.f39242b = r1     // Catch: Nj.Q0 -> L49
            r7.f39241a = r5     // Catch: Nj.Q0 -> L49
            r5 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r8 = Nj.S0.b(r5, r8, r7)     // Catch: Nj.Q0 -> L49
            if (r8 != r0) goto L43
            goto L5e
        L43:
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: Nj.Q0 -> L49
            r8.intValue()     // Catch: Nj.Q0 -> L49
            goto L4b
        L49:
            int r8 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
        L4b:
            com.apple.android.music.collection.mediaapi.fragment.p$b r8 = new com.apple.android.music.collection.mediaapi.fragment.p$b     // Catch: Nj.Q0 -> L5f
            long r5 = r7.f39244d     // Catch: Nj.Q0 -> L5f
            r8.<init>(r5, r2, r3)     // Catch: Nj.Q0 -> L5f
            r7.f39242b = r1     // Catch: Nj.Q0 -> L5f
            r7.f39241a = r4     // Catch: Nj.Q0 -> L5f
            r2 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r7 = Nj.S0.b(r2, r8, r7)     // Catch: Nj.Q0 -> L5f
            if (r7 != r0) goto L66
        L5e:
            return r0
        L5f:
            r8 = move-exception
            r7 = r1
        L61:
            java.lang.String r0 = "scrollToHighlightedTrack(): Attempting to scroll to the position of the highlighted track did not complete within the timeout (10000 ms)"
            Nj.H.c(r7, r0, r8)
        L66:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
