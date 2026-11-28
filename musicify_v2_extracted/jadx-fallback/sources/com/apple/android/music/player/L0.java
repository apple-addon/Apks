package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.player.L0 f45981a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ah.a f45982b = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$addToEndOfQueueSection$3", f = "PlayerHelper.kt", l = {795}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f45984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f45985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f45986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ F9.a f45987e;

        public a(com.apple.android.music.model.CollectionItemView r1, android.content.Context r2, F9.a r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.L0.a> r4) {
                r0 = this;
                r0.f45985c = r1
                r0.f45986d = r2
                r0.f45987e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.player.L0$a r0 = new com.apple.android.music.player.L0$a
                android.content.Context r1 = r3.f45986d
                F9.a r2 = r3.f45987e
                com.apple.android.music.model.CollectionItemView r3 = r3.f45985c
                r0.<init>(r3, r1, r2, r5)
                r0.f45984b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.L0$a r0 = (com.apple.android.music.player.L0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f45983a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r12.f45984b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r13)
                goto L32
            L11:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L19:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f45984b
                Nj.G r13 = (Nj.G) r13
                r12.f45984b = r13
                r12.f45983a = r2
                r1 = 0
                com.apple.android.music.model.CollectionItemView r3 = r12.f45985c
                android.content.Context r4 = r12.f45986d
                java.lang.Object r1 = com.apple.android.music.utils.C4153i.b(r3, r4, r1, r2, r12)
                if (r1 != r0) goto L30
                return r0
            L30:
                r0 = r13
                r13 = r1
            L32:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                java.lang.String r1 = "<this>"
                if (r13 != 0) goto L42
                kotlin.jvm.internal.l.g(r0, r1)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L42:
                com.apple.android.music.player.L0 r2 = com.apple.android.music.player.L0.f45981a
                F9.a r9 = r12.f45987e
                r10 = 0
                android.content.Context r3 = r12.f45986d
                com.apple.android.music.model.CollectionItemView r4 = r12.f45985c
                r5 = 0
                r6 = -1
                r7 = 0
                r8 = 0
                r11 = 320(0x140, float:4.48E-43)
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r12 = com.apple.android.music.player.L0.m(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                if (r12 != 0) goto L5d
                kotlin.jvm.internal.l.g(r0, r1)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L5d:
                r13 = 10
                com.apple.android.music.player.L0.a(r2, r12, r13)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f45988a;

        public b(p089e.i r1) {
                r0 = this;
                r0.f45988a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                e.i r0 = r0.f45988a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f45989a;

        public c(p089e.i r1) {
                r0 = this;
                r0.f45989a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                e.i r0 = r0.f45989a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f45990a;

        public d(p089e.i r1) {
                r0 = this;
                r0.f45990a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                e.i r0 = r0.f45990a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$checkUser$1", f = "PlayerHelper.kt", l = {1277}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45991a;

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.L0$e r0 = new com.apple.android.music.player.L0$e
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.L0$e r0 = (com.apple.android.music.player.L0.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45991a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                X6.e r4 = X6.e.f25863a
                r3.f45991a = r2
                r1 = 0
                r2 = 3
                java.lang.Object r3 = X6.e.c(r4, r1, r3, r2)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p448w2.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.app.Activity f45992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f45993b;

        public f(android.app.Activity r1, com.apple.android.music.model.CollectionItemView r2) {
                r0 = this;
                r0.<init>()
                r0.f45992a = r1
                r0.f45993b = r2
                return
        }

        @Override // p448w2.a
        public final void accept(java.lang.Boolean r8) {
                r7 = this;
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                J4.x r0 = p182ia.a.f59746f
                if (r0 == 0) goto L67
                android.app.Activity r1 = r7.f45992a
                com.apple.android.music.model.CollectionItemView r7 = r7.f45993b
                z3.w r0 = r0.c()
                r2 = 0
                r3 = 1
                if (r0 == 0) goto L24
                java.lang.String r4 = r7.getId()
                java.lang.String r0 = r0.f86989a
                boolean r0 = kotlin.jvm.internal.l.c(r4, r0)
                if (r0 != r3) goto L24
                r0 = r3
                goto L25
            L24:
                r0 = r2
            L25:
                java.lang.String r4 = com.apple.android.music.player.L0.o(r1)
                boolean r5 = r1 instanceof com.apple.android.music.common.activity.PlayerActivity
                if (r5 == 0) goto L3b
                r5 = r1
                com.apple.android.music.common.activity.PlayerActivity r5 = (com.apple.android.music.common.activity.PlayerActivity) r5
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r5 = r5.f41243Z0
                if (r5 == 0) goto L3b
                int r5 = r5.f54409n0
                r6 = 3
                if (r5 != r6) goto L3b
                java.lang.String r4 = "now_playing"
            L3b:
                com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r5 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder
                r5.<init>()
                com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r5 = r5.sourceItem(r7)
                com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r5 = r5.continuePlayback(r0)
                com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r4 = r5.playActivityFeatureName(r4)
                com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r4 = r4.build()
                java.lang.String r5 = "build(...)"
                kotlin.jvm.internal.l.f(r4, r5)
                com.apple.android.music.metrics.b r5 = com.apple.android.music.metrics.b.INSTANCE
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
                android.util.Pair[] r2 = new android.util.Pair[r2]
                r6 = 0
                com.apple.android.music.metrics.b.E(r1, r7, r5, r6, r2)
                if (r0 == 0) goto L62
                r3 = 7
            L62:
                r7 = 16
                com.apple.android.music.player.L0.E(r3, r7, r1, r4, r8)
            L67:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playContainerWithStartItemAndShuffle$1", f = "PlayerHelper.kt", l = {957}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f45995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f45996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f45997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f45998e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f45999f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f46000g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ F9.a f46001h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f46002j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ boolean f46003k;
        public final /* synthetic */ boolean l;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p448w2.a<java.lang.Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.content.Context f46004a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46005b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46006c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f46007d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ boolean f46008e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ boolean f46009f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ F9.a f46010g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f46011h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ boolean f46012i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ boolean f46013j;

            public a(int r1, F9.a r2, android.content.Context r3, com.apple.android.music.model.CollectionItemView r4, com.apple.android.music.model.CollectionItemView r5, java.lang.String r6, boolean r7, boolean r8, boolean r9, boolean r10) {
                    r0 = this;
                    r0.<init>()
                    r0.f46004a = r3
                    r0.f46005b = r4
                    r0.f46006c = r5
                    r0.f46007d = r1
                    r0.f46008e = r7
                    r0.f46009f = r8
                    r0.f46010g = r2
                    r0.f46011h = r6
                    r0.f46012i = r9
                    r0.f46013j = r10
                    return
            }

            @Override // p448w2.a
            public final void accept(java.lang.Boolean r13) {
                    r12 = this;
                    r0 = 0
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r13 = r13.booleanValue()
                    com.apple.android.music.player.L0 r1 = com.apple.android.music.player.L0.f45981a
                    boolean r7 = r12.f46009f
                    r10 = 64
                    android.content.Context r2 = r12.f46004a
                    com.apple.android.music.model.CollectionItemView r3 = r12.f46005b
                    com.apple.android.music.model.CollectionItemView r4 = r12.f46006c
                    int r5 = r12.f46007d
                    boolean r6 = r12.f46008e
                    F9.a r8 = r12.f46010g
                    java.lang.String r9 = r12.f46011h
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = com.apple.android.music.player.L0.m(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                    if (r1 == 0) goto L136
                    r1.getId()
                    r1.getStartItemIndex()
                    r1.getItemCount()
                    r2 = 0
                    android.content.Context r3 = r12.f46004a
                    boolean r4 = r12.f46012i
                    com.apple.android.music.model.CollectionItemView r5 = r12.f46005b
                    if (r4 != 0) goto L48
                    boolean r4 = r12.f46013j
                    if (r4 == 0) goto L3f
                    com.apple.android.music.model.CollectionItemView r4 = r12.f46006c
                    if (r4 == 0) goto L3f
                    com.apple.android.music.metrics.b.F(r3, r4, r5)
                    goto L48
                L3f:
                    com.apple.android.music.metrics.b r4 = com.apple.android.music.metrics.b.INSTANCE
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
                    android.util.Pair[] r6 = new android.util.Pair[r0]
                    com.apple.android.music.metrics.b.E(r3, r5, r4, r2, r6)
                L48:
                    int r4 = r1.getItemCount()
                    r6 = 4
                    r7 = 3
                    r8 = 5
                    r9 = 1
                    if (r4 <= 0) goto La2
                    com.apple.android.music.playback.model.PlayerMediaItem r12 = r1.getItemAtIndex(r0)
                    com.apple.android.music.player.N0 r2 = new com.apple.android.music.player.N0
                    r2.<init>(r12, r1, r3, r13)
                    if (r12 == 0) goto L9c
                    int r13 = r12.getType()
                    r1 = 2
                    if (r13 != r1) goto L66
                    r1 = r9
                    goto L67
                L66:
                    r1 = r0
                L67:
                    boolean r4 = r12.isLiveRadio()
                    boolean r5 = r12 instanceof com.apple.android.music.playback.model.RadioMediaItem
                    if (r5 == 0) goto L77
                    r5 = r12
                    com.apple.android.music.playback.model.RadioMediaItem r5 = (com.apple.android.music.playback.model.RadioMediaItem) r5
                    boolean r5 = r5.isWidevineEncrypted()
                    goto L78
                L77:
                    r5 = r0
                L78:
                    java.lang.String r12 = r12.getPlaybackStoreId()
                    boolean r12 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.isAppleMusicLiveRadio(r12)
                    if (r12 != 0) goto L96
                    if (r5 == 0) goto L85
                    goto L96
                L85:
                    if (r13 == r8) goto L91
                    if (r13 == r7) goto L91
                    r12 = 7
                    if (r13 == r12) goto L91
                    if (r13 == r6) goto L91
                    r12 = 6
                    if (r13 != r12) goto L92
                L91:
                    r0 = r9
                L92:
                    com.apple.android.music.player.L0.c(r3, r1, r4, r0, r2)
                    return
                L96:
                    java.lang.Boolean r12 = java.lang.Boolean.FALSE
                    r2.accept(r12)
                    return
                L9c:
                    java.lang.Boolean r12 = java.lang.Boolean.FALSE
                    r2.accept(r12)
                    return
                La2:
                    Ah.a r4 = com.apple.android.music.player.L0.f45982b
                    r4.d()
                    F9.a r12 = r12.f46010g
                    if (r12 == 0) goto Lb0
                    boolean r12 = r12.f4103a
                    if (r12 != r9) goto Lb0
                    goto Lb1
                Lb0:
                    r9 = r0
                Lb1:
                    N6.f$a r12 = new N6.f$a
                    r12.<init>()
                    if (r9 == 0) goto Lbb
                    N6.g$a r9 = N6.g.a.Downloaded
                    goto Lbd
                Lbb:
                    N6.g$a r9 = N6.g.a.None
                Lbd:
                    r12.f13178c = r9
                    r12.f13181f = r0
                    N6.f r9 = new N6.f
                    r9.<init>(r12)
                    boolean r12 = F9.o.t()
                    if (r12 != 0) goto Ld6
                    com.apple.android.mediaservices.utils.b r12 = new com.apple.android.mediaservices.utils.b
                    r12.<init>(r2)
                    Mh.k r12 = p522zh.m.g(r12)
                    goto L11e
                Ld6:
                    int r12 = r5.getContentType()
                    long r10 = r5.getPersistentId()
                    int r5 = r5.getContentType()
                    M6.d r5 = F9.o.h(r5, r10)
                    if (r12 == r7) goto L10b
                    if (r12 != r8) goto Leb
                    goto L10b
                Leb:
                    if (r12 != r6) goto L101
                    com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
                    com.apple.android.medialibrary.library.a r12 = (com.apple.android.medialibrary.library.a) r12
                    zh.m r12 = r12.e(r5, r9)
                    F9.k r2 = new F9.k
                    r2.<init>(r0)
                    Mh.l r12 = r12.h(r2)
                    goto L11e
                L101:
                    com.apple.android.mediaservices.utils.b r12 = new com.apple.android.mediaservices.utils.b
                    r12.<init>(r2)
                    Mh.k r12 = p522zh.m.g(r12)
                    goto L11e
                L10b:
                    com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
                    com.apple.android.medialibrary.library.a r12 = (com.apple.android.medialibrary.library.a) r12
                    zh.m r12 = r12.d(r5, r9)
                    F9.j r2 = new F9.j
                    r2.<init>(r0)
                    Mh.l r12 = r12.h(r2)
                L11e:
                    zh.l r2 = p502yh.a.a()
                    Mh.m r12 = r12.i(r2)
                    com.apple.android.music.player.O0<T> r2 = com.apple.android.music.player.O0.f46088a
                    com.apple.android.music.player.P0<T> r5 = com.apple.android.music.player.P0.f46093a
                    Hh.f r12 = r12.j(r2, r5)
                    r4.c(r12)
                    r12 = 24
                    com.apple.android.music.player.L0.E(r0, r12, r3, r1, r13)
                L136:
                    return
            }
        }

        public g(com.apple.android.music.model.CollectionItemView r1, android.content.Context r2, com.apple.android.music.model.CollectionItemView r3, int r4, boolean r5, boolean r6, F9.a r7, java.lang.String r8, boolean r9, boolean r10, kotlin.coroutines.Continuation<? super com.apple.android.music.player.L0.g> r11) {
                r0 = this;
                r0.f45995b = r1
                r0.f45996c = r2
                r0.f45997d = r3
                r0.f45998e = r4
                r0.f45999f = r5
                r0.f46000g = r6
                r0.f46001h = r7
                r0.f46002j = r8
                r0.f46003k = r9
                r0.l = r10
                r1 = 2
                r0.<init>(r1, r11)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r13, kotlin.coroutines.Continuation<?> r14) {
                r12 = this;
                com.apple.android.music.player.L0$g r0 = new com.apple.android.music.player.L0$g
                F9.a r7 = r12.f46001h
                java.lang.String r8 = r12.f46002j
                com.apple.android.music.model.CollectionItemView r1 = r12.f45995b
                android.content.Context r2 = r12.f45996c
                com.apple.android.music.model.CollectionItemView r3 = r12.f45997d
                int r4 = r12.f45998e
                boolean r5 = r12.f45999f
                boolean r6 = r12.f46000g
                boolean r9 = r12.f46003k
                boolean r10 = r12.l
                r11 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.L0$g r0 = (com.apple.android.music.player.L0.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f45994a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r12)
                goto L26
            Ld:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L15:
                p020ai.r.b(r12)
                r11.f45994a = r2
                r12 = 0
                com.apple.android.music.model.CollectionItemView r1 = r11.f45995b
                android.content.Context r3 = r11.f45996c
                java.lang.Object r12 = com.apple.android.music.utils.C4153i.b(r1, r3, r12, r2, r11)
                if (r12 != r0) goto L26
                return r0
            L26:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto L4f
                com.apple.android.music.player.L0 r12 = com.apple.android.music.player.L0.f45981a
                com.apple.android.music.player.L0$g$a r0 = new com.apple.android.music.player.L0$g$a
                F9.a r2 = r11.f46001h
                java.lang.String r6 = r11.f46002j
                android.content.Context r3 = r11.f45996c
                com.apple.android.music.model.CollectionItemView r4 = r11.f45997d
                com.apple.android.music.model.CollectionItemView r5 = r11.f45995b
                int r1 = r11.f45998e
                boolean r7 = r11.f45999f
                boolean r8 = r11.f46000g
                boolean r9 = r11.f46003k
                boolean r10 = r11.l
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                r12.getClass()
                com.apple.android.music.player.L0.d(r5, r3, r0)
            L4f:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playItem$1", f = "PlayerHelper.kt", l = {360}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f46016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f46017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.List<java.util.Map<java.lang.String, java.lang.Object>> f46018e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ android.util.Pair<java.lang.String, java.lang.Object>[] f46019f;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p448w2.a<java.lang.Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46020a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ android.content.Context f46021b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f46022c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ java.util.List<java.util.Map<java.lang.String, java.lang.Object>> f46023d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ android.util.Pair<java.lang.String, java.lang.Object>[] f46024e;

            public a(com.apple.android.music.model.CollectionItemView r1, android.content.Context r2, boolean r3, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r4, android.util.Pair<java.lang.String, java.lang.Object>[] r5) {
                    r0 = this;
                    r0.<init>()
                    r0.f46020a = r1
                    r0.f46021b = r2
                    r0.f46022c = r3
                    r0.f46023d = r4
                    r0.f46024e = r5
                    return
            }

            @Override // p448w2.a
            public final void accept(java.lang.Boolean r6) {
                    r5 = this;
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    boolean r6 = r6.booleanValue()
                    com.apple.android.music.model.CollectionItemView r0 = r5.f46020a
                    boolean r1 = r0 instanceof com.apple.android.music.model.PlaybackItem
                    if (r1 == 0) goto L7f
                    r1 = r0
                    com.apple.android.music.model.PlaybackItem r1 = (com.apple.android.music.model.PlaybackItem) r1
                    boolean r2 = r1.isInLibrary()
                    android.content.Context r3 = r5.f46021b
                    if (r2 == 0) goto L36
                    com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r1 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder
                    r1.<init>(r0)
                    java.lang.String r2 = com.apple.android.music.player.L0.o(r3)
                    com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r1 = r1.playActivityFeatureName(r2)
                    com.apple.android.music.player.L0 r2 = com.apple.android.music.player.L0.f45981a
                    r2.getClass()
                    boolean r2 = com.apple.android.music.player.L0.p()
                    com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r1 = r1.isMirroringRemoteQueue(r2)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.build()
                    goto L60
                L36:
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r2 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
                    r2.<init>()
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r2 = r2.item(r1)
                    java.lang.String r4 = com.apple.android.music.player.L0.o(r3)
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r2 = r2.playActivityFeatureName(r4)
                    java.lang.String r1 = r1.getRecommendationId()
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = r2.recommendationId(r1)
                    com.apple.android.music.player.L0 r2 = com.apple.android.music.player.L0.f45981a
                    r2.getClass()
                    boolean r2 = com.apple.android.music.player.L0.p()
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = r1.isMirroringRemoteQueue(r2)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.build()
                L60:
                    boolean r2 = r5.f46022c
                    if (r2 != 0) goto L76
                    android.util.Pair<java.lang.String, java.lang.Object>[] r2 = r5.f46024e
                    int r4 = r2.length
                    java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r4)
                    android.util.Pair[] r2 = (android.util.Pair[]) r2
                    com.apple.android.music.metrics.b r4 = com.apple.android.music.metrics.b.INSTANCE
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
                    java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r5 = r5.f46023d
                    com.apple.android.music.metrics.b.E(r3, r0, r4, r5, r2)
                L76:
                    kotlin.jvm.internal.l.d(r1)
                    r5 = 0
                    r0 = 24
                    com.apple.android.music.player.L0.E(r5, r0, r3, r1, r6)
                L7f:
                    return
            }
        }

        public h(com.apple.android.music.model.CollectionItemView r1, android.content.Context r2, boolean r3, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r4, android.util.Pair<java.lang.String, java.lang.Object>[] r5, kotlin.coroutines.Continuation<? super com.apple.android.music.player.L0.h> r6) {
                r0 = this;
                r0.f46015b = r1
                r0.f46016c = r2
                r0.f46017d = r3
                r0.f46018e = r4
                r0.f46019f = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.player.L0$h r0 = new com.apple.android.music.player.L0$h
                java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r4 = r7.f46018e
                android.util.Pair<java.lang.String, java.lang.Object>[] r5 = r7.f46019f
                com.apple.android.music.model.CollectionItemView r1 = r7.f46015b
                android.content.Context r2 = r7.f46016c
                boolean r3 = r7.f46017d
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.L0$h r0 = (com.apple.android.music.player.L0.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f46014a
                com.apple.android.music.model.CollectionItemView r2 = r6.f46015b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L26
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                r6.f46014a = r3
                r7 = 0
                android.content.Context r1 = r6.f46016c
                java.lang.Object r7 = com.apple.android.music.utils.C4153i.b(r2, r1, r7, r3, r6)
                if (r7 != r0) goto L26
                return r0
            L26:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L58
                com.apple.android.music.player.L0 r7 = com.apple.android.music.player.L0.f45981a
                r7.getClass()
                r7 = 0
                boolean r7 = com.apple.android.music.player.L0.e(r7, r2)
                if (r7 != 0) goto L3d
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L3d:
                boolean r7 = com.apple.android.music.player.L0.g(r2)
                if (r7 == 0) goto L46
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L46:
                com.apple.android.music.player.L0$h$a r0 = new com.apple.android.music.player.L0$h$a
                android.util.Pair<java.lang.String, java.lang.Object>[] r5 = r6.f46019f
                boolean r3 = r6.f46017d
                com.apple.android.music.model.CollectionItemView r1 = r6.f46015b
                android.content.Context r2 = r6.f46016c
                java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r4 = r6.f46018e
                r0.<init>(r1, r2, r3, r4, r5)
                com.apple.android.music.player.L0.d(r1, r2, r0)
            L58:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playItem$2", f = "PlayerHelper.kt", l = {424}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f46027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f46028d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f46029e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p448w2.a<java.lang.Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46030a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ android.content.Context f46031b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f46032c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f46033d;

            public a(int r1, int r2, android.content.Context r3, com.apple.android.music.model.CollectionItemView r4) {
                    r0 = this;
                    r0.<init>()
                    r0.f46030a = r4
                    r0.f46031b = r3
                    r0.f46032c = r1
                    r0.f46033d = r2
                    return
            }

            @Override // p448w2.a
            public final void accept(java.lang.Boolean r7) {
                    r6 = this;
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    boolean r7 = r7.booleanValue()
                    com.apple.android.music.model.CollectionItemView r0 = r6.f46030a
                    boolean r1 = r0 instanceof com.apple.android.music.model.PlaybackItem
                    if (r1 == 0) goto L6d
                    boolean r1 = r0.isInLibrary()
                    android.content.Context r2 = r6.f46031b
                    if (r1 == 0) goto L33
                    com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r1 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder
                    r1.<init>(r0)
                    java.lang.String r3 = com.apple.android.music.player.L0.o(r2)
                    com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r1 = r1.playActivityFeatureName(r3)
                    com.apple.android.music.player.L0 r3 = com.apple.android.music.player.L0.f45981a
                    r3.getClass()
                    boolean r3 = com.apple.android.music.player.L0.p()
                    com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r1 = r1.isMirroringRemoteQueue(r3)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.build()
                    goto L58
                L33:
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
                    r1.<init>()
                    r3 = r0
                    com.apple.android.music.model.PlaybackItem r3 = (com.apple.android.music.model.PlaybackItem) r3
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = r1.item(r3)
                    java.lang.String r3 = com.apple.android.music.player.L0.o(r2)
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = r1.playActivityFeatureName(r3)
                    com.apple.android.music.player.L0 r3 = com.apple.android.music.player.L0.f45981a
                    r3.getClass()
                    boolean r3 = com.apple.android.music.player.L0.p()
                    com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = r1.isMirroringRemoteQueue(r3)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.build()
                L58:
                    com.apple.android.music.metrics.b r3 = com.apple.android.music.metrics.b.INSTANCE
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
                    r4 = 0
                    android.util.Pair[] r4 = new android.util.Pair[r4]
                    r5 = 0
                    com.apple.android.music.metrics.b.E(r2, r0, r3, r5, r4)
                    kotlin.jvm.internal.l.d(r1)
                    int r0 = r6.f46032c
                    int r6 = r6.f46033d
                    com.apple.android.music.player.L0.D(r0, r6, r2, r1, r7)
                L6d:
                    return
            }
        }

        public i(com.apple.android.music.model.CollectionItemView r1, android.content.Context r2, int r3, int r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.L0.i> r5) {
                r0 = this;
                r0.f46026b = r1
                r0.f46027c = r2
                r0.f46028d = r3
                r0.f46029e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.player.L0$i r0 = new com.apple.android.music.player.L0$i
                com.apple.android.music.model.CollectionItemView r1 = r6.f46026b
                android.content.Context r2 = r6.f46027c
                int r3 = r6.f46028d
                int r4 = r6.f46029e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.L0$i r0 = (com.apple.android.music.player.L0.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f46025a
                android.content.Context r2 = r5.f46027c
                com.apple.android.music.model.CollectionItemView r3 = r5.f46026b
                r4 = 1
                if (r1 == 0) goto L19
                if (r1 != r4) goto L11
                p020ai.r.b(r6)
                goto L26
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                r5.f46025a = r4
                r6 = 0
                java.lang.Object r6 = com.apple.android.music.utils.C4153i.b(r3, r2, r6, r4, r5)
                if (r6 != r0) goto L26
                return r0
            L26:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L52
                com.apple.android.music.player.L0 r6 = com.apple.android.music.player.L0.f45981a
                r6.getClass()
                boolean r6 = com.apple.android.music.player.L0.g(r3)
                if (r6 == 0) goto L3c
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L3c:
                r6 = 0
                boolean r6 = com.apple.android.music.player.L0.e(r6, r3)
                if (r6 != 0) goto L46
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L46:
                com.apple.android.music.player.L0$i$a r6 = new com.apple.android.music.player.L0$i$a
                int r0 = r5.f46028d
                int r5 = r5.f46029e
                r6.<init>(r0, r5, r2, r3)
                com.apple.android.music.player.L0.d(r3, r2, r6)
            L52:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements p448w2.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F9.a f46034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f46035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f46036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f46037d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f46038e;

        public j(F9.a r1, java.lang.String r2, android.content.Context r3, boolean r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.f46034a = r1
                r0.f46035b = r2
                r0.f46036c = r3
                r0.f46037d = r4
                r0.f46038e = r5
                return
        }

        @Override // p448w2.a
        public final void accept(java.lang.Boolean r9) {
                r8 = this;
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                F9.a r0 = r8.f46034a
                int r1 = r0.f4104b
                if (r1 == 0) goto Ld
                goto Le
            Ld:
                r1 = 1
            Le:
                boolean r2 = com.apple.android.music.common.r.T(r1)
                int r3 = r0.f4105c
                if (r2 != 0) goto L1c
                boolean r2 = com.apple.android.music.common.r.T(r3)
                if (r2 == 0) goto L1f
            L1c:
                M9.p.l()
            L1f:
                android.content.Context r2 = r8.f46036c
                java.lang.String r4 = r8.f46035b
                if (r4 == 0) goto L2b
                int r5 = r4.length()
                if (r5 != 0) goto L2f
            L2b:
                java.lang.String r4 = com.apple.android.music.player.L0.o(r2)
            L2f:
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r5 = new com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder
                long r6 = r0.f4106d
                r5.<init>(r1, r6)
                boolean r1 = r8.f46037d
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r1 = r5.shuffleMode(r1)
                int r8 = r8.f46038e
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r8 = r1.startItemIndex(r8)
                boolean r1 = r0.f4103a
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r8 = r8.filterOfflineContent(r1)
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r8 = r8.filterSubType(r3)
                java.util.List<M6.d> r1 = r0.f4108f
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r8 = r8.filterByEntities(r1)
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r8 = r8.playActivityFeatureName(r4)
                boolean r0 = r0.f4109g
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$Builder r8 = r8.filterFavoriteItems(r0)
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r8 = r8.build()
                kotlin.jvm.internal.l.d(r8)
                r0 = 0
                r1 = 24
                com.apple.android.music.player.L0.E(r0, r1, r2, r8, r9)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.ref.WeakReference<android.content.Context> f46039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider f46040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f46042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f46043e;

        public k(java.lang.ref.WeakReference<android.content.Context> r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, int r3, int r4, boolean r5) {
                r0 = this;
                r0.<init>()
                r0.f46039a = r1
                r0.f46040b = r2
                r0.f46041c = r3
                r0.f46042d = r4
                r0.f46043e = r5
                return
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(J4.C1483x r4) {
                r3 = this;
                java.lang.String r0 = "mediaBrowser"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.ref.WeakReference<android.content.Context> r4 = r3.f46039a
                java.lang.Object r4 = r4.get()
                android.content.Context r4 = (android.content.Context) r4
                if (r4 != 0) goto L12
                com.apple.android.music.player.L0 r3 = com.apple.android.music.player.L0.f45981a
                return
            L12:
                com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
                r0.getClass()
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r3.f46040b
                int r1 = r3.f46041c
                int r2 = r3.f46042d
                boolean r3 = r3.f46043e
                com.apple.android.music.player.L0.T(r1, r2, r4, r0, r3)
                return
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onConnectionFailed() {
                r1 = this;
                com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.f46040b
                r1.getId()
                return
        }
    }

    static {
            com.apple.android.music.player.L0 r0 = new com.apple.android.music.player.L0
            r0.<init>()
            com.apple.android.music.player.L0.f45981a = r0
            Ah.a r0 = new Ah.a
            r0.<init>()
            com.apple.android.music.player.L0.f45982b = r0
            return
    }

    public static void A(com.apple.android.music.model.CollectionItemView r7, int r8, boolean r9, F9.a r10, android.content.Context r11, java.lang.String r12) {
            boolean r0 = i(r7)
            if (r0 != 0) goto L7
            goto L1c
        L7:
            r0 = 0
            boolean r0 = e(r0, r7)
            if (r0 != 0) goto Lf
            goto L1c
        Lf:
            boolean r0 = f(r11, r7)
            if (r0 != 0) goto L16
            goto L1c
        L16:
            boolean r0 = g(r7)
            if (r0 == 0) goto L1d
        L1c:
            return
        L1d:
            com.apple.android.music.player.L0$j r1 = new com.apple.android.music.player.L0$j
            r6 = r8
            r5 = r9
            r2 = r10
            r4 = r11
            r3 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            d(r7, r4, r1)
            return
    }

    public static void B(com.apple.android.music.mediaapi.models.MediaEntity r3, android.content.Context r4, N8.f r5) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r3 == 0) goto L41
            int r0 = r3.getContentType()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L37
            r1 = 2
            if (r0 == r1) goto L37
            r1 = 3
            if (r0 == r1) goto L2d
            r1 = 4
            if (r0 == r1) goto L2d
            r1 = 9
            if (r0 == r1) goto L25
            r5 = 30
            if (r0 == r5) goto L37
            r5 = 33
            if (r0 == r5) goto L37
            goto L41
        L25:
            java.lang.String r3 = r3.getUrl()
            I(r3, r4, r5)
            return
        L2d:
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r2)
            F9.a r5 = F9.a.f4102h
            q(r5, r4, r3)
            return
        L37:
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r2)
            r5 = 0
            android.util.Pair[] r0 = new android.util.Pair[r5]
            t(r3, r4, r5, r2, r0)
        L41:
            return
    }

    public static final void C(com.apple.android.music.model.CollectionItemView r9, android.content.Context r10, F9.a r11, int r12, com.apple.android.music.player.a1 r13) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            boolean r0 = i(r9)
            if (r0 != 0) goto L17
            if (r13 == 0) goto L17
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r13.invoke(r0)
        L17:
            r0 = 0
            boolean r1 = e(r0, r9)
            if (r1 != 0) goto L25
            if (r13 == 0) goto L25
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r13.invoke(r1)
        L25:
            Nj.G r1 = O(r10)
            com.apple.android.music.player.R0 r2 = new com.apple.android.music.player.R0
            r8 = 0
            r3 = r9
            r4 = r10
            r6 = r11
            r5 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9 = 3
            Nj.C1699g.c(r1, r0, r0, r2, r9)
            return
    }

    public static final void D(int r7, int r8, android.content.Context r9, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r10, boolean r11) {
            java.lang.String r0 = "queueItemProvider"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            r10.getId()
            r10.getStartItemIndex()
            r10.getItemCount()
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto L20
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            T(r7, r8, r9, r10, r11)
            return
        L20:
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r9)
            ia.a r9 = p182ia.a.f59741a
            com.apple.android.music.player.L0$k r1 = new com.apple.android.music.player.L0$k
            r4 = r7
            r5 = r8
            r3 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r9.getClass()
            p182ia.a.c(r1)
            return
    }

    public static /* synthetic */ void E(int r0, int r1, android.content.Context r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, boolean r4) {
            r1 = r1 & 8
            if (r1 == 0) goto L5
            r0 = 1
        L5:
            r1 = -1
            D(r0, r1, r2, r3, r4)
            return
    }

    public static final void F(N8.f r9, android.content.Context r10, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r11, com.apple.android.music.model.CollectionItemView r12, java.lang.String r13, java.util.ArrayList r14, android.util.Pair... r15) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "targetType"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "actionDetailItems"
            kotlin.jvm.internal.l.g(r15, r0)
            if (r12 != 0) goto L12
            goto L49
        L12:
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            boolean r0 = j()
            if (r0 != 0) goto L1e
            goto L49
        L1e:
            boolean r0 = M(r12)
            if (r0 == 0) goto L2b
            boolean r0 = i(r12)
            if (r0 != 0) goto L2b
            goto L49
        L2b:
            boolean r0 = h(r10)
            if (r0 != 0) goto L32
            goto L49
        L32:
            boolean r0 = f(r10, r12)
            if (r0 != 0) goto L39
            goto L49
        L39:
            boolean r0 = r12.getIsMediaKindVideo()
            if (r0 == 0) goto L4a
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.areMusicVideosAllowed()
            if (r0 != 0) goto L4a
        L49:
            return
        L4a:
            com.apple.android.music.player.T0 r1 = new com.apple.android.music.player.T0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            d(r5, r3, r1)
            return
    }

    public static final void G(android.content.Context r1, com.apple.android.music.model.CollectionItemView r2, boolean r3) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            N8.f$a r0 = new N8.f$a
            r0.<init>()
            r0.f13262a = r3
            r3 = 1
            r0.f13263b = r3
            N8.f r3 = r0.a()
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            H(r2, r1, r3)
            return
    }

    public static void H(com.apple.android.music.model.CollectionItemView r8, android.content.Context r9, N8.f r10) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            boolean r0 = r10.f13259a
            if (r0 == 0) goto Lf
            java.lang.String r0 = "transient"
        Ld:
            r5 = r0
            goto L11
        Lf:
            r0 = 0
            goto Ld
        L11:
            r0 = 0
            android.util.Pair[] r7 = new android.util.Pair[r0]
            r6 = 0
            r4 = r8
            r2 = r9
            r1 = r10
            F(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static final void I(java.lang.String r4, android.content.Context r5, N8.f r6) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            r0 = 0
            if (r4 == 0) goto L63
            int r1 = r4.length()
            if (r1 != 0) goto L14
            goto L63
        L14:
            android.net.Uri r4 = android.net.Uri.parse(r4)
            java.lang.String r4 = r4.getLastPathSegment()
            if (r4 == 0) goto L63
            int r1 = r4.length()
            if (r1 != 0) goto L25
            goto L63
        L25:
            com.apple.android.music.model.RadioStation r0 = new com.apple.android.music.model.RadioStation
            r0.<init>()
            java.lang.String r1 = "id"
            r2 = 6
            r3 = 0
            int r1 = Gj.A.O(r4, r1, r3, r3, r2)
            r2 = -1
            if (r1 == r2) goto L44
            int r1 = r1 + 2
            java.lang.String r4 = r4.substring(r1)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            r0.setId(r4)
            goto L47
        L44:
            r0.setId(r4)
        L47:
            r0.getId()
            java.lang.String r4 = r0.getId()
            if (r4 == 0) goto L63
            N8.f$a r4 = new N8.f$a
            r4.<init>()
            r4.f13262a = r3
            r1 = 1
            r4.f13263b = r1
            N8.f r4 = r4.a()
            java.lang.String r4 = r4.f13261c
            r0.setRecommendationId(r4)
        L63:
            if (r0 == 0) goto L73
            java.lang.String r4 = r0.getId()
            if (r4 == 0) goto L73
            java.lang.String r4 = r6.f13261c
            r0.setRecommendationId(r4)
            H(r0, r5, r6)
        L73:
            return
    }

    public static void J(android.content.Context r2, java.lang.String r3) {
            N8.f$a r0 = new N8.f$a
            r0.<init>()
            r1 = 1
            r0.f13262a = r1
            r0.f13263b = r1
            N8.f r0 = r0.a()
            I(r3, r2, r0)
            return
    }

    public static final void K(com.apple.android.music.model.CollectionItemView r11, F9.a r12, android.content.Context r13, boolean r14, java.lang.String r15) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            r5 = 0
            r1 = -1
            r7 = 1
            r8 = 0
            r9 = 0
            r4 = r11
            r2 = r12
            r3 = r13
            r10 = r14
            r6 = r15
            r(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static final void L(F9.a r7, android.content.Context r8, java.lang.String r9) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            r1 = 0
            r2 = -1
            r3 = 1
            r4 = r7
            r5 = r8
            r6 = r9
            A(r1, r2, r3, r4, r5, r6)
            return
    }

    public static boolean M(com.apple.android.music.model.CollectionItemView r3) {
            boolean r0 = p()
            if (r0 == 0) goto L7
            goto L54
        L7:
            int r0 = r3.getContentType()
            r1 = 9
            r2 = 1
            if (r0 == r1) goto L3b
            r1 = 14
            if (r0 == r1) goto L54
            r1 = 27
            if (r0 == r1) goto L21
            r3 = 31
            if (r0 == r3) goto L54
            r3 = 42
            if (r0 == r3) goto L54
            goto L4d
        L21:
            boolean r0 = r3 instanceof com.apple.android.music.model.TvEpisode
            r1 = 0
            if (r0 == 0) goto L29
            com.apple.android.music.model.TvEpisode r3 = (com.apple.android.music.model.TvEpisode) r3
            goto L2a
        L29:
            r3 = r1
        L2a:
            if (r3 == 0) goto L30
            com.apple.android.music.model.TvEpisode$VideoSubType r1 = r3.getVideoSubType()
        L30:
            if (r1 == 0) goto L4d
            com.apple.android.music.model.TvEpisode$VideoSubType r3 = r3.getVideoSubType()
            com.apple.android.music.model.TvEpisode$VideoSubType r0 = com.apple.android.music.model.TvEpisode.VideoSubType.TRAILER
            if (r3 != r0) goto L4d
            goto L54
        L3b:
            boolean r0 = r3 instanceof com.apple.android.music.model.RadioStation
            if (r0 == 0) goto L54
            com.apple.android.music.model.RadioStation r3 = (com.apple.android.music.model.RadioStation) r3
            java.lang.String r0 = r3.getStreamingRadioSubType()
            java.lang.String r1 = "EPISODE"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L4e
        L4d:
            return r2
        L4e:
            boolean r3 = r3.isLiveRadio()
            r3 = r3 ^ r2
            return r3
        L54:
            r3 = 0
            return r3
    }

    public static final void N(com.apple.android.music.model.CollectionItemView r11, F9.a r12, android.content.Context r13, boolean r14, java.lang.String r15) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            r5 = 0
            r1 = -1
            r7 = 0
            r8 = 1
            r9 = 0
            r4 = r11
            r2 = r12
            r3 = r13
            r10 = r14
            r6 = r15
            r(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static Nj.G O(android.content.Context r1) {
            boolean r0 = r1 instanceof p089e.i
            if (r0 == 0) goto Lb
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            androidx.lifecycle.x r1 = E.a.g(r1)
            return r1
        Lb:
            Nj.T0 r1 = Nj.Y.f13597b
            Uj.d r1 = Nj.H.a(r1)
            return r1
    }

    public static final void P(android.content.Context r2, boolean r3) {
            J4.x r0 = p182ia.a.f59746f
            boolean r2 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r2 == 0) goto L1e
            if (r0 != 0) goto L9
            goto L1e
        L9:
            android.os.Bundle r2 = new android.os.Bundle
            r1 = 1
            r2.<init>(r1)
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED"
            r2.putBoolean(r1, r3)
            J4.r4 r3 = new J4.r4
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_ENABLE_CONTINUOUS_PLAYBACK"
            r3.<init>(r1, r2)
            r0.q0(r3, r2)
        L1e:
            return
    }

    public static final void Q(int r2) {
            java.lang.String r0 = "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION_ARG_ENABLED"
            android.os.Bundle r2 = F9.f.b(r2, r0)
            J4.r4 r0 = new J4.r4
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_SET_CROSSFADE_DURATION"
            r0.<init>(r1, r2)
            J4.x r1 = p182ia.a.f59746f
            if (r1 == 0) goto L18
            Zf.q r2 = r1.q0(r0, r2)
            kotlin.jvm.internal.l.d(r2)
        L18:
            return
    }

    public static final void R(androidx.fragment.app.ActivityC2871t r1, boolean r2) {
            if (r1 == 0) goto L15
            r0 = 128(0x80, float:1.8E-43)
            if (r2 == 0) goto Le
            android.view.Window r1 = r1.getWindow()
            r1.addFlags(r0)
            return
        Le:
            android.view.Window r1 = r1.getWindow()
            r1.clearFlags(r0)
        L15:
            return
    }

    public static final com.apple.android.music.commerce.fragments.C3368b S(com.apple.android.music.common.activity.BaseActivity r9, com.apple.android.music.playback.model.PlaybackQueueReplaceException r10) {
            r0 = 1
            r1 = 3
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = r10.getQueueItemProvider()
            if (r2 != 0) goto La
            r9 = 0
            return r9
        La:
            com.apple.android.music.collection.mediaapi.fragment.Q r3 = new com.apple.android.music.collection.mediaapi.fragment.Q
            r3.<init>(r2, r1)
            com.apple.android.music.common.activity.k r4 = new com.apple.android.music.common.activity.k
            r4.<init>(r2, r1)
            com.apple.android.music.mli.b r5 = new com.apple.android.music.mli.b
            r5.<init>(r2, r0)
            com.apple.android.music.player.J0 r6 = new com.apple.android.music.player.J0
            r6.<init>(r2)
            int r10 = r10.getRemainingItemCount()
            if (r10 == r0) goto L43
            r2 = 2
            if (r10 == r2) goto L3b
            android.content.res.Resources r2 = r9.getResources()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r8 = 2131886143(0x7f12003f, float:1.9406857E38)
            java.lang.String r10 = r2.getQuantityString(r8, r10, r7)
            goto L4a
        L3b:
            r10 = 2132020099(0x7f140b83, float:1.9678552E38)
            java.lang.String r10 = r9.getString(r10)
            goto L4a
        L43:
            r10 = 2132020098(0x7f140b82, float:1.967855E38)
            java.lang.String r10 = r9.getString(r10)
        L4a:
            kotlin.jvm.internal.l.d(r10)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r7 = 2132020097(0x7f140b81, float:1.9678548E38)
            java.lang.String r7 = r9.getString(r7)
            r1.<init>(r7, r3)
            r2.add(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132020096(0x7f140b80, float:1.9678545E38)
            java.lang.String r3 = r9.getString(r3)
            r1.<init>(r3, r4)
            r2.add(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r3 = r9.getString(r3)
            r1.<init>(r3, r5)
            com.apple.android.music.commerce.fragments.b$c r1 = I6.P.d(r2, r1)
            r1.f40224b = r10
            r1.f40225c = r2
            com.apple.android.music.commerce.fragments.b$e r10 = com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL
            if (r10 == 0) goto L8a
            r1.f40228f = r10
        L8a:
            r1.f40226d = r0
            r1.f40227e = r6
            com.apple.android.music.commerce.fragments.b r10 = com.apple.android.music.commerce.fragments.C3368b.e1(r1)
            androidx.fragment.app.H r9 = r9.M()
            java.lang.String r0 = "b"
            r10.show(r9, r0)
            return r10
    }

    public static void T(int r8, int r9, android.content.Context r10, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r11, boolean r12) {
            ja.c r0 = p202ja.C5107c.f60731a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.h r1 = new ja.h
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            java.lang.Object r0 = Nj.C1699g.d(r0, r1)
            ja.c$a r0 = (p202ja.C5107c.a) r0
            boolean r1 = r0.f60763a
            if (r1 == 0) goto L2b
            long r4 = java.lang.System.currentTimeMillis()
            double r4 = (double) r4
            long r0 = r0.f60764b
            double r0 = (double) r0
            r6 = 4738356638484791296(0x41c2064200000000, double:6.048E8)
            double r0 = r0 + r6
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L2b
            goto Lb3
        L2b:
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r10.getSystemService(r0)
            java.lang.String r1 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.l.e(r0, r1)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            boolean r0 = r0.isBackgroundRestricted()
            if (r0 == 0) goto Lb3
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "Backround Optimizations is initialized"
            r0.<init>(r1)
            p080dc.c.c(r0)
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            r1 = 2132017764(0x7f140264, float:1.9673816E38)
            java.lang.String r1 = r10.getString(r1)
            com.apple.android.music.collection.mediaapi.fragment.P r4 = new com.apple.android.music.collection.mediaapi.fragment.P
            r5 = 1
            r4.<init>(r10, r5)
            r0.<init>(r1, r4)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r4 = 2132017763(0x7f140263, float:1.9673814E38)
            java.lang.String r4 = r10.getString(r4)
            r1.<init>(r4, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r3.add(r1)
            r3.add(r0)
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r0.f40225c = r3
            r1 = 2132017765(0x7f140265, float:1.9673818E38)
            java.lang.String r1 = r10.getString(r1)
            r0.f40224b = r1
            com.apple.android.music.commerce.fragments.b r0 = com.apple.android.music.commerce.fragments.C3368b.e1(r0)
            com.apple.android.music.common.activity.BaseActivity r10 = (com.apple.android.music.common.activity.BaseActivity) r10
            androidx.fragment.app.H r10 = r10.M()
            java.lang.String r1 = "didShowIsBackgroundRestricted"
            r0.show(r10, r1)
            com.apple.android.music.metrics.b r10 = com.apple.android.music.metrics.b.INSTANCE
            L9.a r10 = new L9.a
            java.lang.String r0 = "BackgroundRestrictedDialog"
            r1 = 0
            java.lang.String r4 = ""
            r10.<init>(r0, r3, r1, r4)
            N8.j r0 = N8.j.c()
            r0.d(r10)
            ja.c r10 = p202ja.C5107c.f60731a
            r10.getClass()
            ja.E0 r10 = p202ja.C5107c.f()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5107c.f60713I
            r10.h(r1, r0)
        Lb3:
            r11.getId()
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>(r2)
            java.lang.String r0 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
            r10.putParcelable(r0, r11)
            java.lang.String r11 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r10.putInt(r11, r8)
            java.lang.String r8 = "com.apple.android.music.playback.action.ARGUMENT_FORCE_PLAY_LOCALLY"
            r10.putBoolean(r8, r12)
            r8 = -1
            if (r9 == r8) goto Ld2
            java.lang.String r8 = "com.apple.android.music.playback.action.ACTION_ARGUMENT_START_PLAYBACK_POSITION"
            r10.putInt(r8, r9)
        Ld2:
            J4.r4 r8 = new J4.r4
            java.lang.String r9 = "com.apple.android.music.playback.action.PLAY_PROVIDER"
            r8.<init>(r9, r10)
            J4.x r9 = p182ia.a.f59746f
            if (r9 == 0) goto Le4
            Zf.q r8 = r9.q0(r8, r10)
            kotlin.jvm.internal.l.d(r8)
        Le4:
            return
    }

    public static final void a(com.apple.android.music.player.L0 r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, int r4) {
            r2.getClass()
            J4.x r2 = p182ia.a.f59746f
            if (r2 != 0) goto L8
            return
        L8:
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 2
            r0.<init>(r1)
            java.lang.String r1 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
            r0.putParcelable(r1, r3)
            java.lang.String r3 = "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r0.putInt(r3, r4)
            J4.r4 r3 = new J4.r4
            java.lang.String r4 = "com.apple.android.music.playback.command.ADD_QUEUE_ITEMS"
            r3.<init>(r4, r0)
            r2.q0(r3, r0)
            return
    }

    public static final void b(F9.a r3, android.content.Context r4, com.apple.android.music.model.CollectionItemView r5) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            boolean r0 = i(r5)
            if (r0 != 0) goto L11
            return
        L11:
            r0 = 0
            boolean r1 = e(r0, r5)
            if (r1 != 0) goto L19
            return
        L19:
            Nj.G r1 = O(r4)
            com.apple.android.music.player.L0$a r2 = new com.apple.android.music.player.L0$a
            r2.<init>(r5, r4, r3, r0)
            r3 = 3
            Nj.C1699g.c(r1, r0, r0, r2, r3)
            return
    }

    public static boolean c(android.content.Context r2, boolean r3, boolean r4, boolean r5, p448w2.a r6) {
            boolean r0 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            r1 = 1
            if (r0 == 0) goto L2f
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            boolean r0 = r2.f41172x0
            if (r0 == 0) goto L2f
            if (r3 != 0) goto L12
            if (r4 != 0) goto L12
            if (r5 != 0) goto L12
            goto L29
        L12:
            boolean r5 = p202ja.B.a()
            if (r5 != 0) goto L29
            if (r3 == 0) goto L1e
            r2.showCastVideoNotSupported(r2, r6)
            goto L27
        L1e:
            if (r4 == 0) goto L24
            r2.showCastRadioNotSupported(r2, r6)
            goto L27
        L24:
            r2.showCastNotSupported(r2, r6)
        L27:
            r2 = 0
            return r2
        L29:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r6.accept(r2)
            return r1
        L2f:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r6.accept(r2)
            return r1
    }

    public static boolean d(com.apple.android.music.model.CollectionItemView r7, android.content.Context r8, p448w2.a r9) {
            r0 = 1
            if (r7 == 0) goto L55
            int r1 = r7.getContentType()
            r2 = 2
            r3 = 0
            if (r1 != r2) goto Ld
            r2 = r0
            goto Le
        Ld:
            r2 = r3
        Le:
            r4 = 30
            if (r1 == r4) goto L21
            r4 = 31
            if (r1 == r4) goto L21
            r4 = 27
            if (r1 == r4) goto L21
            r4 = 14
            if (r1 != r4) goto L1f
            goto L21
        L1f:
            r1 = r3
            goto L22
        L21:
            r1 = r0
        L22:
            boolean r4 = r7 instanceof com.apple.android.music.model.RadioStation
            if (r4 == 0) goto L35
            r3 = r7
            com.apple.android.music.model.RadioStation r3 = (com.apple.android.music.model.RadioStation) r3
            boolean r4 = r3.isLiveRadio()
            boolean r3 = r3.hasWidevineEncryption()
            r6 = r4
            r4 = r3
            r3 = r6
            goto L36
        L35:
            r4 = r3
        L36:
            boolean r5 = r7 instanceof com.apple.android.music.model.RadioShow
            if (r5 == 0) goto L3b
            r1 = r0
        L3b:
            java.lang.String r7 = r7.getId()
            boolean r7 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.isAppleMusicLiveRadio(r7)
            if (r7 != 0) goto L4f
            if (r3 == 0) goto L4a
            if (r4 == 0) goto L4a
            goto L4f
        L4a:
            boolean r7 = c(r8, r2, r3, r1, r9)
            return r7
        L4f:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r9.accept(r7)
            return r0
        L55:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r9.accept(r7)
            return r0
    }

    public static boolean e(com.apple.android.music.model.CollectionItemView r2, com.apple.android.music.model.CollectionItemView r3) {
            r0 = 0
            if (r3 == 0) goto L20
            boolean r1 = r3.isArtistUploadedContent()
            if (r1 == 0) goto La
            goto L38
        La:
            boolean r1 = r3.isPlayableContent()
            if (r1 != 0) goto L20
            lh.b r2 = p248lh.b.b()
            com.apple.android.music.common.event.ShowSongRevokedDialogEvent r1 = new com.apple.android.music.common.event.ShowSongRevokedDialogEvent
            r3.getTitle()
            r1.<init>()
            r2.f(r1)
            return r0
        L20:
            if (r2 == 0) goto L38
            boolean r3 = r2.isPlayableContent()
            if (r3 != 0) goto L38
            lh.b r3 = p248lh.b.b()
            com.apple.android.music.common.event.ShowSongRevokedDialogEvent r1 = new com.apple.android.music.common.event.ShowSongRevokedDialogEvent
            r2.getTitle()
            r1.<init>()
            r3.f(r1)
            return r0
        L38:
            r2 = 1
            return r2
    }

    public static boolean f(android.content.Context r3, com.apple.android.music.model.CollectionItemView r4) {
            if (r4 == 0) goto Lc8
            boolean r0 = r4.isExplicit()
            if (r0 == 0) goto Lc8
            boolean r0 = p202ja.U.c()
            if (r0 != 0) goto Lc8
            boolean r0 = r4 instanceof com.apple.android.music.model.Album
            if (r0 == 0) goto L1d
            r0 = r4
            com.apple.android.music.model.Album r0 = (com.apple.android.music.model.Album) r0
            boolean r0 = r0.isHasCleanTracks()
            if (r0 == 0) goto L1d
            goto Lc8
        L1d:
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L75
            boolean r1 = r0.isExplicitAgeVerificationRequired()
            if (r1 == 0) goto L75
            java.lang.String r0 = r0.getExplicitBadgeTreatment()
            java.lang.String r1 = "korea"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L75
            ai.t r0 = p202ja.L0.f60521p
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L75
            boolean r0 = r3 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto Lc6
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "adamId"
            java.lang.String r4 = r4.getId()
            r0.put(r1, r4)
            r4 = r3
            com.apple.android.music.common.activity.BaseActivity r4 = (com.apple.android.music.common.activity.BaseActivity) r4
            com.apple.android.music.utils.K0 r1 = new com.apple.android.music.utils.K0
            java.lang.String r2 = "korAgeVerificationUrl"
            r1.<init>(r2)
            java.lang.String r3 = o(r3)
            r1.f51143c = r3
            java.lang.String r3 = ""
            r1.f51142b = r3
            r1.f51144d = r0
            r4.q0(r1)
            goto Lc6
        L75:
            boolean r4 = r3 instanceof p089e.i
            if (r4 == 0) goto Lc6
            e.i r3 = (p089e.i) r3
            com.apple.android.music.player.L0$b r4 = new com.apple.android.music.player.L0$b
            r4.<init>(r3)
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r0 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r4 = r4.b(r0)
            com.apple.android.music.player.L0$c r0 = new com.apple.android.music.player.L0$c
            r0.<init>(r3)
            com.apple.android.music.player.L0$d r0 = new com.apple.android.music.player.L0$d
            r0.<init>(r3)
            androidx.lifecycle.f0 r0 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            u3.d r3 = C3.C0993k.c(r1, r2, r0, r1, r3)
            java.lang.String r0 = r4.h()
            if (r0 == 0) goto Lbe
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.b0 r3 = r3.a(r0, r4)
            com.apple.android.music.common.ActivityViewModel r3 = (com.apple.android.music.common.ActivityViewModel) r3
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r0 = 14
            r3.notifyEvent(r0, r4)
            goto Lc6
        Lbe:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
        Lc6:
            r3 = 0
            return r3
        Lc8:
            r3 = 1
            return r3
    }

    public static boolean g(com.apple.android.music.model.CollectionItemView r0) {
            if (r0 == 0) goto L12
            boolean r0 = r0 instanceof com.apple.android.music.model.MusicVideo
            if (r0 == 0) goto L12
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.areMusicVideosAllowed()
            if (r0 != 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    public static boolean h(android.content.Context r2) {
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r0 = p144gc.d.f(r2)
            r1 = 0
            if (r0 != 0) goto L12
            p144gc.d.i(r2)
            return r1
        L12:
            boolean r0 = p144gc.d.e(r2)
            if (r0 == 0) goto L22
            boolean r0 = p202ja.C5143u0.a()
            if (r0 != 0) goto L22
            p144gc.d.k(r2)
            return r1
        L22:
            r2 = 1
            return r2
    }

    public static boolean i(com.apple.android.music.model.CollectionItemView r3) {
            boolean r0 = p()
            if (r0 == 0) goto L8
            r3 = 1
            return r3
        L8:
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L1f
            lh.b r1 = p248lh.b.b()
            com.apple.android.music.common.event.UpsellEvent r2 = new com.apple.android.music.common.event.UpsellEvent
            r2.<init>(r3)
            r1.f(r2)
        L1f:
            return r0
    }

    public static boolean j() {
            boolean r0 = A.b.g()
            if (r0 != 0) goto L29
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.k()
            if (r0 == 0) goto L12
            goto L29
        L12:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            Nj.G r0 = O(r0)
            com.apple.android.music.player.L0$e r1 = new com.apple.android.music.player.L0$e
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            r2 = 3
            Nj.C1699g.c(r0, r3, r3, r1, r2)
            r0 = 0
            return r0
        L29:
            r0 = 1
            return r0
    }

    public static final java.lang.CharSequence k(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r5) {
            java.lang.String r0 = "songInfo"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            r0 = 2132020210(0x7f140bf2, float:1.9678777E38)
            java.lang.String r1 = "getString(...)"
            java.lang.String r0 = J3.r.e(r0, r1)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r1 = r5.get()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r5 = r5.get()
            java.lang.String r5 = r5.getLanguage()
            com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r5 = r1.getSongwriters(r5)
            if (r5 == 0) goto L55
            long r1 = r5.size()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L55
            long r1 = r5.size()
            int r1 = (int) r1
            r2 = 0
        L32:
            if (r2 >= r1) goto L4b
            if (r2 <= 0) goto L39
            java.lang.String r3 = ", "
            goto L3b
        L39:
            java.lang.String r3 = " "
        L3b:
            java.lang.String r0 = A.c.d(r0, r3)
            long r3 = (long) r2
            java.lang.String r3 = r5.get(r3)
            java.lang.String r0 = A.c.d(r0, r3)
            int r2 = r2 + 1
            goto L32
        L4b:
            android.text.Spanned r5 = android.text.Html.fromHtml(r0)
            java.lang.String r0 = "fromHtml(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
        L55:
            java.lang.String r5 = ""
            return r5
    }

    public static com.apple.android.music.playback.queue.PlaybackQueueItemProvider l(android.content.Context r17, com.apple.android.music.model.CollectionItemView r18, com.apple.android.music.model.CollectionItemView r19, int r20, boolean r21, boolean r22, int r23, F9.a r24, java.lang.String r25) {
            r0 = r18
            r1 = r20
            r2 = r21
            r3 = r23
            java.lang.String r4 = "context"
            r5 = r17
            kotlin.jvm.internal.l.g(r5, r4)
            if (r24 != 0) goto L14
            F9.a r4 = F9.a.f4102h
            goto L16
        L14:
            r4 = r24
        L16:
            r6 = 0
            if (r0 == 0) goto L31d
            r0.getContentType()
            r0.isInLibrary()
            r0.getLibraryContainerState()
            if (r19 == 0) goto L27
            r19.getPersistentId()
        L27:
            boolean r7 = r4.f4107e
            r0.getRecommendationId()
            java.util.Objects.toString(r19)
            if (r22 == 0) goto L33
            r7 = 0
            goto L34
        L33:
            r7 = -1
        L34:
            if (r25 == 0) goto L40
            int r8 = r25.length()
            if (r8 != 0) goto L3d
            goto L40
        L3d:
            r5 = r25
            goto L44
        L40:
            java.lang.String r5 = o(r5)
        L44:
            int r8 = r0.getContentType()
            r9 = 1
            if (r8 == r9) goto L29e
            r9 = 2
            if (r8 == r9) goto L29e
            r9 = 3
            java.lang.String r10 = "getChildren(...)"
            long r11 = r4.f4106d
            int r13 = r4.f4104b
            boolean r14 = r4.f4103a
            if (r8 == r9) goto L1d5
            r15 = 4
            if (r8 == r15) goto L75
            r15 = 5
            if (r8 == r15) goto L1d5
            r1 = 14
            if (r8 == r1) goto L29e
            r1 = 27
            if (r8 == r1) goto L29e
            r1 = 30
            if (r8 == r1) goto L29e
            r1 = 36
            if (r8 == r1) goto L29e
            r1 = 42
            if (r8 == r1) goto L29e
            goto L31d
        L75:
            boolean r4 = r0.isInLibrary()
            if (r4 == 0) goto L14a
            if (r19 == 0) goto L87
            long r8 = r19.getPersistentId()
            r15 = 0
            int r4 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r4 != 0) goto L89
        L87:
            if (r19 != 0) goto Lc7
        L89:
            boolean r4 = r0 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r4 == 0) goto L94
            r4 = r0
            com.apple.android.music.model.PlaylistCollectionItem r4 = (com.apple.android.music.model.PlaylistCollectionItem) r4
            java.lang.String r6 = r4.getVersionHash()
        L94:
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r4 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder
            r4.<init>(r0)
            r4.startItemIndex(r1)
            r4.shuffleMode(r2)
            r4.globalShuffleMode(r7)
            r4.playActivityFeatureName(r5)
            java.lang.String r0 = r0.getRecommendationId()
            r4.recommendationId(r0)
            r4.playlistVersionHash(r6)
            r4.filterOfflineContent(r14)
            r4.filterByContentType(r13)
            r4.filterById(r11)
            r4.setInsertionNotificationMode(r3)
            boolean r0 = p()
            r4.isMirroringRemoteQueue(r0)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r4.build()
            return r0
        Lc7:
            boolean r4 = r0 instanceof com.apple.android.music.model.Playlist
            if (r4 == 0) goto L105
            r4 = r0
            com.apple.android.music.model.Playlist r4 = (com.apple.android.music.model.Playlist) r4
            java.util.Map r8 = r4.getChildren()
            kotlin.jvm.internal.l.f(r8, r10)
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L105
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
            r0.<init>()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.playlist(r4)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.startItemIndex(r1)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.shuffleMode(r2)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r5)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L105:
            boolean r4 = r0 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r4 == 0) goto L110
            r4 = r0
            com.apple.android.music.model.PlaylistCollectionItem r4 = (com.apple.android.music.model.PlaylistCollectionItem) r4
            java.lang.String r6 = r4.getVersionHash()
        L110:
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r4 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder
            java.lang.String r8 = r0.getId()
            java.lang.String[] r8 = new java.lang.String[]{r8}
            r4.<init>(r8)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r4.startItemIndex(r1)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.shuffleMode(r2)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.playActivityFeatureName(r5)
            java.lang.String r0 = r0.getRecommendationId()
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r1.recommendationId(r0)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.playlistVersionHash(r6)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L14a:
            boolean r4 = r0 instanceof com.apple.android.music.model.Playlist
            if (r4 == 0) goto L190
            r4 = r0
            com.apple.android.music.model.Playlist r4 = (com.apple.android.music.model.Playlist) r4
            java.util.Map r8 = r4.getChildren()
            kotlin.jvm.internal.l.f(r8, r10)
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L190
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
            r0.<init>()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.playlist(r4)
            boolean r4 = r4.getIsPartial()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.setIsPartial(r4)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.startItemIndex(r1)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.shuffleMode(r2)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r5)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L190:
            boolean r4 = r0 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r4 == 0) goto L19b
            r4 = r0
            com.apple.android.music.model.PlaylistCollectionItem r4 = (com.apple.android.music.model.PlaylistCollectionItem) r4
            java.lang.String r6 = r4.getVersionHash()
        L19b:
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r4 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder
            java.lang.String r8 = r0.getId()
            java.lang.String[] r8 = new java.lang.String[]{r8}
            r4.<init>(r8)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r4.startItemIndex(r1)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.shuffleMode(r2)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.playActivityFeatureName(r5)
            java.lang.String r0 = r0.getRecommendationId()
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r1.recommendationId(r0)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.playlistVersionHash(r6)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L1d5:
            int r8 = r0.getLibraryContainerState()
            if (r8 == r9) goto L26e
            boolean r4 = r4.f4107e
            if (r4 == 0) goto L1e1
            goto L26e
        L1e1:
            boolean r4 = r0 instanceof com.apple.android.music.model.Album
            if (r4 == 0) goto L21f
            r4 = r0
            com.apple.android.music.model.Album r4 = (com.apple.android.music.model.Album) r4
            java.util.Map r8 = r4.getChildren()
            kotlin.jvm.internal.l.f(r8, r10)
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L21f
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
            r0.<init>()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.album(r4)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.startItemIndex(r1)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.shuffleMode(r2)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r5)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L21f:
            java.lang.String r4 = r0.getId()
            if (r4 == 0) goto L26a
            java.lang.String r4 = r0.getId()
            java.lang.String r8 = "getId(...)"
            kotlin.jvm.internal.l.f(r4, r8)
            int r4 = r4.length()
            if (r4 <= 0) goto L26a
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r4 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder
            java.lang.String r6 = r0.getId()
            java.lang.String[] r6 = new java.lang.String[]{r6}
            r4.<init>(r6)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r4.startItemIndex(r1)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.shuffleMode(r2)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = r1.playActivityFeatureName(r5)
            java.lang.String r0 = r0.getRecommendationId()
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r1.recommendationId(r0)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L26a:
            C3.C0993k.e()
            return r6
        L26e:
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r4 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder
            r4.<init>(r0)
            r4.startItemIndex(r1)
            r4.shuffleMode(r2)
            r4.globalShuffleMode(r7)
            r4.playActivityFeatureName(r5)
            java.lang.String r0 = r0.getRecommendationId()
            r4.recommendationId(r0)
            r4.filterOfflineContent(r14)
            r4.filterByContentType(r13)
            r4.filterById(r11)
            r4.setInsertionNotificationMode(r3)
            boolean r0 = p()
            r4.isMirroringRemoteQueue(r0)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r4.build()
            return r0
        L29e:
            boolean r1 = r0 instanceof com.apple.android.music.model.PlaybackItem
            if (r1 == 0) goto L2f3
            r1 = r0
            com.apple.android.music.model.PlaybackItem r1 = (com.apple.android.music.model.PlaybackItem) r1
            boolean r4 = r1.isInLibrary()
            if (r4 == 0) goto L2cd
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r1 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder
            r1.<init>(r0)
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r0 = r1.shuffleMode(r2)
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r0 = r0.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r5)
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L2cd:
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
            r0.<init>()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.item(r1)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.shuffleMode(r2)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r5)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L2f3:
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder
            java.lang.String r0 = r0.getId()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.<init>(r0)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r1.shuffleMode(r2)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.globalShuffleMode(r7)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r5)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r3)
            boolean r1 = p()
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            return r0
        L31d:
            return r6
    }

    public static /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider m(com.apple.android.music.player.L0 r11, android.content.Context r12, com.apple.android.music.model.CollectionItemView r13, com.apple.android.music.model.CollectionItemView r14, int r15, boolean r16, boolean r17, F9.a r18, java.lang.String r19, int r20) {
            r0 = r20
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto La
            F9.a r1 = F9.a.f4102h
            r9 = r1
            goto Lc
        La:
            r9 = r18
        Lc:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L13
            r0 = 0
            r10 = r0
            goto L15
        L13:
            r10 = r19
        L15:
            r11.getClass()
            r8 = 2
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r11 = l(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
    }

    public static final void n(android.app.Activity r2, com.apple.android.music.model.CollectionItemView r3) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 != 0) goto L8
            goto L42
        L8:
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            boolean r0 = i(r3)
            if (r0 != 0) goto L14
            goto L42
        L14:
            boolean r0 = h(r2)
            if (r0 != 0) goto L1b
            goto L42
        L1b:
            java.lang.String r0 = r3.getId()
            if (r0 != 0) goto L43
            boolean r3 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r3 == 0) goto L42
            r3 = r2
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r1 = 2132019281(0x7f140851, float:1.9676892E38)
            java.lang.String r1 = r2.getString(r1)
            r0.f40223a = r1
            r1 = 2132019280(0x7f140850, float:1.967689E38)
            java.lang.String r2 = r2.getString(r1)
            r0.f40224b = r2
            r3.l0(r0)
        L42:
            return
        L43:
            com.apple.android.music.player.L0$f r0 = new com.apple.android.music.player.L0$f
            r0.<init>(r2, r3)
            d(r3, r2, r0)
            return
    }

    public static final java.lang.String o(android.content.Context r1) {
            boolean r0 = r1 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r0 == 0) goto Lc
            com.apple.android.music.common.activity.TopNavigationActivity r1 = (com.apple.android.music.common.activity.TopNavigationActivity) r1
            java.lang.String r1 = r1.f41297W0
            kotlin.jvm.internal.l.d(r1)
            return r1
        Lc:
            java.lang.String r1 = "widget"
            return r1
    }

    public static boolean p() {
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46290b
            boolean r0 = r0 instanceof Y9.f
            return r0
    }

    public static final void q(F9.a r11, android.content.Context r12, com.apple.android.music.model.CollectionItemView r13) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            r5 = 0
            r1 = -1
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r6 = 0
            r2 = r11
            r3 = r12
            r4 = r13
            r(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static void r(int r13, F9.a r14, android.content.Context r15, com.apple.android.music.model.CollectionItemView r16, com.apple.android.music.model.CollectionItemView r17, java.lang.String r18, boolean r19, boolean r20, boolean r21, boolean r22) {
            r1 = r17
            if (r1 != 0) goto L7
            r0 = r16
            goto L8
        L7:
            r0 = r1
        L8:
            boolean r0 = i(r0)
            if (r0 != 0) goto Lf
            goto L23
        Lf:
            boolean r0 = e(r16, r17)
            if (r0 != 0) goto L16
            goto L23
        L16:
            boolean r0 = f(r15, r1)
            if (r0 != 0) goto L1d
            goto L23
        L1d:
            boolean r0 = f(r15, r16)
            if (r0 != 0) goto L24
        L23:
            return
        L24:
            Nj.G r12 = O(r15)
            com.apple.android.music.player.L0$g r0 = new com.apple.android.music.player.L0$g
            r11 = 0
            r4 = r13
            r7 = r14
            r2 = r15
            r3 = r16
            r8 = r18
            r5 = r19
            r6 = r20
            r10 = r21
            r9 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13 = 3
            r14 = 0
            Nj.C1699g.c(r12, r14, r14, r0, r13)
            return
    }

    public static final void s(int r7, int r8, android.content.Context r9, com.apple.android.music.model.CollectionItemView r10) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            boolean r0 = M(r10)
            if (r0 != 0) goto L1c
            boolean r0 = j()
            if (r0 != 0) goto L1c
            goto L2f
        L1c:
            boolean r0 = M(r10)
            if (r0 == 0) goto L29
            boolean r0 = i(r10)
            if (r0 != 0) goto L29
            goto L2f
        L29:
            boolean r0 = f(r9, r10)
            if (r0 != 0) goto L30
        L2f:
            return
        L30:
            Nj.G r0 = O(r9)
            com.apple.android.music.player.L0$i r1 = new com.apple.android.music.player.L0$i
            r6 = 0
            r4 = r7
            r5 = r8
            r3 = r9
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r0, r8, r8, r1, r7)
            return
    }

    public static final void t(com.apple.android.music.model.CollectionItemView r8, android.content.Context r9, boolean r10, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r11, android.util.Pair<java.lang.String, java.lang.Object>... r12) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            if (r8 != 0) goto L8
            goto L2d
        L8:
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            boolean r0 = M(r8)
            if (r0 != 0) goto L1a
            boolean r0 = j()
            if (r0 != 0) goto L1a
            goto L2d
        L1a:
            boolean r0 = M(r8)
            if (r0 == 0) goto L27
            boolean r0 = i(r8)
            if (r0 != 0) goto L27
            goto L2d
        L27:
            boolean r0 = f(r9, r8)
            if (r0 != 0) goto L2e
        L2d:
            return
        L2e:
            Nj.G r0 = O(r9)
            com.apple.android.music.player.L0$h r1 = new com.apple.android.music.player.L0$h
            r7 = 0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8 = 3
            r9 = 0
            Nj.C1699g.c(r0, r9, r9, r1, r8)
            return
    }

    public static final void u(com.apple.android.music.model.CollectionItemView r2, android.content.Context r3, android.util.Pair<java.lang.String, java.lang.Object>... r4) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1 = 0
            t(r2, r3, r0, r1, r4)
            return
    }

    public static final void v(Z6.f r10, com.apple.android.music.model.CollectionItemView r11, android.content.Context r12, java.lang.String r13, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r14, android.util.Pair<java.lang.String, java.lang.Object>... r15) {
            java.lang.String r0 = "startItem"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r12, r0)
            int r0 = r15.length
            java.lang.Object[] r15 = java.util.Arrays.copyOf(r15, r0)
            r7 = r15
            android.util.Pair[] r7 = (android.util.Pair[]) r7
            r3 = 0
            r8 = 0
            r2 = 0
            r9 = 256(0x100, float:3.59E-43)
            r0 = r10
            r1 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            y(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static final void w(Z6.f r7, com.apple.android.music.model.CollectionItemView r8, com.apple.android.music.common.activity.BaseActivity r9, android.util.Pair... r10) {
            java.lang.String r0 = "startItem"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            r6 = 24
            r4 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            x(r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void x(Z6.f r6, com.apple.android.music.model.CollectionItemView r7, android.content.Context r8, java.lang.String r9, android.util.Pair[] r10, int r11) {
            r11 = r11 & 8
            if (r11 == 0) goto L5
            r9 = 0
        L5:
            r3 = r9
            r4 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            v(r0, r1, r2, r3, r4, r5)
            return
    }

    public static void y(Z6.f r3, com.apple.android.music.model.CollectionItemView r4, boolean r5, boolean r6, android.content.Context r7, java.lang.String r8, java.util.List r9, android.util.Pair[] r10, com.apple.android.music.player.K0 r11, int r12) {
            r0 = r12 & 32
            r1 = 0
            if (r0 == 0) goto L6
            r8 = r1
        L6:
            r0 = r12 & 64
            if (r0 == 0) goto Lb
            r9 = r1
        Lb:
            r12 = r12 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L14
            com.apple.android.music.player.G0 r11 = new com.apple.android.music.player.G0
            r11.<init>(r7, r4, r9, r10)
        L14:
            java.lang.String r9 = "startItem"
            kotlin.jvm.internal.l.g(r4, r9)
            java.lang.String r9 = "context"
            kotlin.jvm.internal.l.g(r7, r9)
            java.lang.String r9 = "actionDetailItems"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.player.L0 r9 = com.apple.android.music.player.L0.f45981a
            r9.getClass()
            boolean r9 = M(r4)
            if (r9 != 0) goto L35
            boolean r9 = j()
            if (r9 != 0) goto L35
            goto L48
        L35:
            boolean r9 = M(r4)
            if (r9 == 0) goto L42
            boolean r9 = i(r4)
            if (r9 != 0) goto L42
            goto L48
        L42:
            boolean r9 = f(r7, r4)
            if (r9 != 0) goto L49
        L48:
            return
        L49:
            Nj.G r12 = O(r7)
            r9 = r8
            r8 = r6
            r6 = r3
            com.apple.android.music.player.Q0 r3 = new com.apple.android.music.player.Q0
            r10 = r11
            r11 = 0
            r2 = r7
            r7 = r5
            r5 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r4 = 3
            Nj.C1699g.c(r12, r1, r1, r3, r4)
            return
    }

    public static final void z(F9.a r7, android.content.Context r8, java.lang.String r9) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            r1 = 0
            r2 = -1
            r3 = 0
            r4 = r7
            r5 = r8
            r6 = r9
            A(r1, r2, r3, r4, r5, r6)
            return
    }
}
