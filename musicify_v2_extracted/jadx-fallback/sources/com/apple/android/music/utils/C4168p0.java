package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$scrollLyricsTo$1$1", f = "LyricsCoroutines.kt", l = {351}, m = "invokeSuspend")
public final class C4168p0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f51373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f51374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f51375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f51377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f51378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.S f51379h;

    /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$scrollLyricsTo$1$1$1", f = "LyricsCoroutines.kt", l = {356, 367, 380}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f51380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.player.fragment.S f51381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f51382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ActivityC2871t f51385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f51386g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51387h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f51388j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f51389k;
        public final /* synthetic */ com.apple.android.music.player.fragment.S l;

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0617a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.fragment.app.ActivityC2871t f51390a;

            public C0617a(androidx.fragment.app.ActivityC2871t r1) {
                    r0 = this;
                    r0.f51390a = r1
                    r1 = 0
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.a
            public final androidx.lifecycle.e0.c invoke() {
                    r0 = this;
                    androidx.fragment.app.t r0 = r0.f51390a
                    androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                    return r0
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.fragment.app.ActivityC2871t f51391a;

            public b(androidx.fragment.app.ActivityC2871t r1) {
                    r0 = this;
                    r0.f51391a = r1
                    r1 = 0
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.a
            public final androidx.lifecycle.f0 invoke() {
                    r0 = this;
                    androidx.fragment.app.t r0 = r0.f51391a
                    androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                    return r0
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.fragment.app.ActivityC2871t f51392a;

            public c(androidx.fragment.app.ActivityC2871t r1) {
                    r0 = this;
                    r0.f51392a = r1
                    r1 = 0
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.a
            public final p374s3.a invoke() {
                    r0 = this;
                    androidx.fragment.app.t r0 = r0.f51392a
                    s3.a r0 = r0.getDefaultViewModelCreationExtras()
                    return r0
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.p0$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f51393a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.l f51394b;

            public d(androidx.recyclerview.widget.RecyclerView r1, int r2, p308oi.l r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f51393a = r2
                    r0.f51394b = r3
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r1 = this;
                    int r0 = r1.f51393a
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    oi.l r1 = r1.f51394b
                    r1.invoke(r0)
                    return
            }
        }

        public a(androidx.fragment.app.ActivityC2871t r1, androidx.lifecycle.C r2, java.lang.String r3, int r4, androidx.recyclerview.widget.RecyclerView r5, com.apple.android.music.player.fragment.S r6, kotlin.coroutines.Continuation r7) {
                r0 = this;
                r0.f51385f = r1
                r0.f51386g = r2
                r0.f51387h = r3
                r0.f51388j = r4
                r0.f51389k = r5
                r0.l = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                com.apple.android.music.utils.p0$a r0 = new com.apple.android.music.utils.p0$a
                com.apple.android.music.player.fragment.S r6 = r8.l
                androidx.fragment.app.t r1 = r8.f51385f
                androidx.lifecycle.C r2 = r8.f51386g
                java.lang.String r3 = r8.f51387h
                int r4 = r8.f51388j
                androidx.recyclerview.widget.RecyclerView r5 = r8.f51389k
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.utils.p0$a r0 = (com.apple.android.music.utils.C4168p0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f51384e
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L39
                if (r1 == r4) goto L2f
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                int r1 = r10.f51382c
                java.lang.Object r5 = r10.f51380a
                ai.k r5 = (p020ai.k) r5
                p020ai.r.b(r11)
                goto Lf0
            L1a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L22:
                int r0 = r10.f51383d
                com.apple.android.music.player.fragment.S r1 = r10.f51381b
                java.lang.Object r10 = r10.f51380a
                androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
                p020ai.r.b(r11)
                goto Ld3
            L2f:
                int r1 = r10.f51382c
                java.lang.Object r5 = r10.f51380a
                ai.k r5 = (p020ai.k) r5
                p020ai.r.b(r11)
                goto L7a
            L39:
                p020ai.r.b(r11)
                com.apple.android.music.utils.p0$a$a r11 = new com.apple.android.music.utils.p0$a$a
                androidx.fragment.app.t r1 = r10.f51385f
                r11.<init>(r1)
                androidx.lifecycle.d0 r5 = new androidx.lifecycle.d0
                kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
                java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel> r7 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.class
                vi.d r6 = r6.b(r7)
                com.apple.android.music.utils.p0$a$b r7 = new com.apple.android.music.utils.p0$a$b
                r7.<init>(r1)
                com.apple.android.music.utils.p0$a$c r8 = new com.apple.android.music.utils.p0$a$c
                r8.<init>(r1)
                r5.<init>(r6, r7, r11, r8)
                r11 = r2
            L5b:
                if (r11 < 0) goto Lf4
                java.lang.Object r1 = r5.getValue()
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r1 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r1
                androidx.lifecycle.H r1 = r1.getLyricsResult()
                r10.f51380a = r5
                r10.f51382c = r11
                r10.f51384e = r4
                androidx.lifecycle.C r6 = r10.f51386g
                java.lang.Object r1 = com.apple.android.music.common.views.G.g(r1, r6, r10)
                if (r1 != r0) goto L77
                goto Lef
            L77:
                r9 = r1
                r1 = r11
                r11 = r9
            L7a:
                kotlin.Pair r11 = (kotlin.Pair) r11
                java.lang.Object r11 = r11.getFirst()
                com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r11 = (com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr) r11
                if (r11 == 0) goto L94
                com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r11 = r11.get()
                if (r11 == 0) goto L94
                long r6 = r11.getAdamId()
                java.lang.Long r11 = new java.lang.Long
                r11.<init>(r6)
                goto L95
            L94:
                r11 = 0
            L95:
                java.lang.String r11 = java.lang.String.valueOf(r11)
                java.lang.String r6 = r10.f51387h
                boolean r11 = r6.equals(r11)
                if (r11 == 0) goto Le1
                java.lang.Object r11 = r5.getValue()
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r11 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r11
                int r2 = r10.f51388j
                java.lang.Integer r11 = r11.getLyricLineIndex(r2)
                if (r11 == 0) goto Lf4
                int r11 = r11.intValue()
                androidx.recyclerview.widget.RecyclerView r2 = r10.f51389k
                androidx.recyclerview.widget.RecyclerView$f r4 = r2.getAdapter()
                if (r4 == 0) goto Lf4
                long r5 = (long) r11
                r10.f51380a = r2
                com.apple.android.music.player.fragment.S r7 = r10.l
                r10.f51381b = r7
                r10.f51382c = r1
                r10.f51383d = r11
                r10.f51384e = r3
                java.lang.Object r10 = com.apple.android.music.common.views.G.c(r4, r5, r10)
                if (r10 != r0) goto Lcf
                goto Lef
            Lcf:
                r0 = r11
                r1 = r7
                r11 = r10
                r10 = r2
            Ld3:
                java.lang.Number r11 = (java.lang.Number) r11
                r11.intValue()
                com.apple.android.music.utils.p0$a$d r11 = new com.apple.android.music.utils.p0$a$d
                r11.<init>(r10, r0, r1)
                p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r10, r11)
                goto Lf4
            Le1:
                r10.f51380a = r5
                r10.f51382c = r1
                r10.f51384e = r2
                r6 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r11 = Nj.S.b(r6, r10)
                if (r11 != r0) goto Lf0
            Lef:
                return r0
            Lf0:
                int r11 = r1 + (-1)
                goto L5b
            Lf4:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public C4168p0(androidx.fragment.app.ActivityC2871t r1, androidx.lifecycle.C r2, java.lang.String r3, int r4, androidx.recyclerview.widget.RecyclerView r5, com.apple.android.music.player.fragment.S r6, kotlin.coroutines.Continuation r7) {
            r0 = this;
            r0.f51374c = r1
            r0.f51375d = r2
            r0.f51376e = r3
            r0.f51377f = r4
            r0.f51378g = r5
            r0.f51379h = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            com.apple.android.music.utils.p0 r0 = new com.apple.android.music.utils.p0
            com.apple.android.music.player.fragment.S r6 = r8.f51379h
            androidx.fragment.app.t r1 = r8.f51374c
            androidx.lifecycle.C r2 = r8.f51375d
            java.lang.String r3 = r8.f51376e
            int r4 = r8.f51377f
            androidx.recyclerview.widget.RecyclerView r5 = r8.f51378g
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.f51373b = r9
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.p0 r0 = (com.apple.android.music.utils.C4168p0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f51372a
            r2 = 1
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r12 = r12.f51373b
            Nj.G r12 = (Nj.G) r12
            p020ai.r.b(r13)     // Catch: Nj.Q0 -> L11
            goto L4c
        L11:
            r0 = move-exception
            r13 = r0
            goto L47
        L14:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1c:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f51373b
            Nj.G r13 = (Nj.G) r13
            com.apple.android.music.utils.p0$a r3 = new com.apple.android.music.utils.p0$a     // Catch: Nj.Q0 -> L42
            androidx.fragment.app.t r4 = r12.f51374c     // Catch: Nj.Q0 -> L42
            androidx.lifecycle.C r5 = r12.f51375d     // Catch: Nj.Q0 -> L42
            java.lang.String r6 = r12.f51376e     // Catch: Nj.Q0 -> L42
            int r7 = r12.f51377f     // Catch: Nj.Q0 -> L42
            androidx.recyclerview.widget.RecyclerView r8 = r12.f51378g     // Catch: Nj.Q0 -> L42
            com.apple.android.music.player.fragment.S r9 = r12.f51379h     // Catch: Nj.Q0 -> L42
            r10 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)     // Catch: Nj.Q0 -> L42
            r12.f51373b = r13     // Catch: Nj.Q0 -> L42
            r12.f51372a = r2     // Catch: Nj.Q0 -> L42
            r1 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r12 = Nj.S0.b(r1, r3, r12)     // Catch: Nj.Q0 -> L42
            if (r12 != r0) goto L4c
            return r0
        L42:
            r0 = move-exception
            r12 = r0
            r11 = r13
            r13 = r12
            r12 = r11
        L47:
            java.lang.String r0 = "scrollLyricsTo(): Attempting to scroll to the position of the shared lyric line did not complete within the timeout (30000 ms)"
            Nj.H.c(r12, r0, r13)
        L4c:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
