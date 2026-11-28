package Qb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Qb.a f15781a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f15782b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f15783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Nj.J0 f15784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Nj.J0 f15785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f15786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f15787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static com.apple.android.music.storeapi.model.responses.SubscriptionStatus f15788h;

    /* JADX INFO: renamed from: Qb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0169a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15789a = null;

        static {
                com.apple.android.music.model.subscription.MusicStatus[] r0 = com.apple.android.music.model.subscription.MusicStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.ENABLED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.DISABLED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.GLIDE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Qb.a.C0169a.f15789a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$checkIfUserIsCIPEligible$1", f = "SubscriptionCoordinator.kt", l = {751}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15790a;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Qb.a$b r0 = new Qb.a$b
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
                Qb.a$b r0 = (Qb.a.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r7.f15790a
                if (r2 == 0) goto L15
                if (r2 != r0) goto Ld
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                goto L5b
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                java.lang.String r8 = "platform"
                java.lang.String r2 = "android"
                kotlin.Pair r3 = new kotlin.Pair     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                r3.<init>(r8, r2)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                java.lang.String r8 = "placement"
                java.lang.String r2 = "musicListenNowUpsell"
                kotlin.Pair r4 = new kotlin.Pair     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                r4.<init>(r8, r2)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                java.lang.String r8 = "serviceType"
                java.lang.String r2 = "music"
                kotlin.Pair r5 = new kotlin.Pair     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                r5.<init>(r8, r2)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                java.lang.String r8 = "appPackage"
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                kotlin.Pair r6 = new kotlin.Pair     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                r6.<init>(r8, r2)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                kotlin.Pair[] r8 = new kotlin.Pair[]{r3, r4, r5, r6}     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                java.util.LinkedHashMap r8 = p042bi.H.t(r8)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                w9.a r2 = r2.getMediaApi()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                r7.f15790a = r0     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                java.lang.Object r8 = r2.J(r8, r7)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                if (r8 != r1) goto L5b
                return r1
            L5b:
                com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse) r8     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                r7 = 0
                if (r8 == 0) goto L87
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r8.getMarketingItemsResults()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                if (r8 == 0) goto L87
                com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                if (r8 == 0) goto L87
                java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                r1.<init>()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                int r2 = r8.length     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                r3 = 0
            L73:
                if (r3 >= r2) goto L80
                r4 = r8[r3]     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.MarketingItems     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                if (r5 == 0) goto L7e
                r1.add(r4)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
            L7e:
                int r3 = r3 + r0
                goto L73
            L80:
                java.lang.Object r8 = p042bi.v.d0(r1)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                com.apple.android.music.mediaapi.models.MarketingItems r8 = (com.apple.android.music.mediaapi.models.MarketingItems) r8     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                goto L88
            L87:
                r8 = r7
            L88:
                if (r8 == 0) goto La4
                com.apple.android.music.mediaapi.models.internals.Attributes r0 = r8.getAttributes()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                if (r0 == 0) goto La4
                java.util.Map r0 = r0.getOffers()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                if (r0 == 0) goto La4
                java.lang.String r1 = "link"
                java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                com.apple.android.music.mediaapi.models.internals.Offer r0 = (com.apple.android.music.mediaapi.models.internals.Offer) r0     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                if (r0 == 0) goto La4
                java.lang.String r7 = r0.getProductCode()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
            La4:
                Qb.a r0 = Qb.a.f15781a     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                if (r8 == 0) goto Lab
                r8.getId()     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
            Lab:
                p202ja.a1.l(r7)     // Catch: java.lang.Exception -> Laf java.util.concurrent.CancellationException -> Lb4
                goto Lb1
            Laf:
                Qb.a r7 = Qb.a.f15781a
            Lb1:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            Lb4:
                r7 = move-exception
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$checkSubscriptionStatus$2", f = "SubscriptionCoordinator.kt", l = {375, 417, 442, 462, 465, 466}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.SubscriptionStatus>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.storeapi.model.responses.SubscriptionStatus f15791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.model.subscription.MusicStatus f15792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.apple.android.music.model.subscription.MusicReason f15793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount f15794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f15797g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f15798h;

        public c(boolean r1, boolean r2, kotlin.coroutines.Continuation<? super Qb.a.c> r3) {
                r0 = this;
                r0.f15797g = r1
                r0.f15798h = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Qb.a$c r0 = new Qb.a$c
                boolean r1 = r2.f15797g
                boolean r2 = r2.f15798h
                r0.<init>(r1, r2, r4)
                r0.f15796f = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.SubscriptionStatus> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qb.a$c r0 = (Qb.a.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r32) {
                r31 = this;
                r0 = r31
                r1 = 11
                r6 = 3
                r7 = 2
                r8 = 1
                fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
                int r10 = r0.f15795e
                r11 = 0
                switch(r10) {
                    case 0: goto L63;
                    case 1: goto L57;
                    case 2: goto L42;
                    case 3: goto L2d;
                    case 4: goto L22;
                    case 5: goto L17;
                    case 6: goto L22;
                    default: goto Lf;
                }
            Lf:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L17:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1 = r0.f15791a
                java.lang.Object r2 = r0.f15796f
                Nj.G r2 = (Nj.G) r2
                p020ai.r.b(r32)
                goto L38f
            L22:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1 = r0.f15791a
                java.lang.Object r0 = r0.f15796f
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r32)
                goto L3b2
            L2d:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r1 = r0.f15794d
                com.apple.android.music.model.subscription.MusicReason r10 = r0.f15793c
                com.apple.android.music.model.subscription.MusicStatus r14 = r0.f15792b
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r15 = r0.f15791a
                java.lang.Object r5 = r0.f15796f
                Nj.G r5 = (Nj.G) r5
                p020ai.r.b(r32)
                r19 = r8
                r17 = 0
                goto L2f4
            L42:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r5 = r0.f15794d
                com.apple.android.music.model.subscription.MusicReason r10 = r0.f15793c
                com.apple.android.music.model.subscription.MusicStatus r14 = r0.f15792b
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r15 = r0.f15791a
                r17 = 0
                java.lang.Object r12 = r0.f15796f
                Nj.G r12 = (Nj.G) r12
                p020ai.r.b(r32)
                r2 = r5
                r5 = r12
                goto L1f5
            L57:
                r17 = 0
                java.lang.Object r5 = r0.f15796f
                Nj.G r5 = (Nj.G) r5
                p020ai.r.b(r32)
                r10 = r32
                goto Lbd
            L63:
                r17 = 0
                p020ai.r.b(r32)
                java.lang.Object r5 = r0.f15796f
                Nj.G r5 = (Nj.G) r5
                gc.d r10 = p144gc.d.d()
                com.apple.android.music.AppleMusicApplication r12 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r12 = com.apple.android.music.AppleMusicApplication.a.a()
                r10.getClass()
                boolean r10 = p144gc.d.f(r12)
                if (r10 != 0) goto L86
                Qb.a r0 = Qb.a.f15781a
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = Qb.a.a(r0)
                return r0
            L86:
                com.apple.android.music.AppleMusicApplication.a.a()
                boolean r10 = com.apple.android.music.utils.C4184y.d.c()
                boolean r12 = A.b.g()
                if (r12 != 0) goto La4
                if (r10 == 0) goto L96
                goto La4
            L96:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus$Companion r0 = com.apple.android.music.storeapi.model.responses.SubscriptionStatus.Companion
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = r0.getDefaultDisabledSubscription()
                Qb.a r1 = Qb.a.f15781a
                r1.getClass()
                Qb.a.f15788h = r0
                return r0
            La4:
                boolean r10 = r0.f15797g
                if (r10 == 0) goto Lab
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r10 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_SERVER
                goto Lad
            Lab:
                com.apple.android.music.model.subscription.SubscriptionStatusCache$SubscriptionStatusSource r10 = com.apple.android.music.model.subscription.SubscriptionStatusCache.SubscriptionStatusSource.SUBSCRIPTION_STATUS_FROM_CACHE
            Lad:
                com.apple.android.music.model.subscription.SubscriptionStatusCache r12 = com.apple.android.music.model.subscription.SubscriptionStatusCache.INSTANCE
                boolean r13 = r0.f15798h
                r0.f15796f = r5
                r0.f15795e = r8
                java.lang.Object r10 = r12.getSubscriptionStatus(r10, r13, r0)
                if (r10 != r9) goto Lbd
                goto L3b1
            Lbd:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r10 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r10
                if (r10 != 0) goto Lec
                com.apple.android.music.storeapi.model.BagConfig r12 = H.C1151a.b()
                if (r12 != 0) goto Lec
                Qb.a r12 = Qb.a.f15781a
                boolean r13 = r0.f15798h
                r12.getClass()
                Nj.J0 r12 = Qb.a.f15784d
                if (r12 == 0) goto Ld9
                boolean r12 = r12.isActive()
                if (r12 != r8) goto Ld9
                goto Lec
            Ld9:
                Xj.c r12 = Nj.Y.f13596a
                Xj.b r12 = Xj.b.f26480b
                Uj.d r12 = Nj.H.a(r12)
                Qb.f r14 = new Qb.f
                r14.<init>(r13, r11)
                Nj.J0 r12 = Nj.C1699g.c(r12, r11, r11, r14, r6)
                Qb.a.f15784d = r12
            Lec:
                if (r10 == 0) goto L3bf
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r12 = r10.getMusic()
                if (r12 == 0) goto L3b8
                com.apple.android.music.model.subscription.MusicStatus r13 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicStatus(r12)
                com.apple.android.music.model.subscription.MusicReason r21 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicReason(r12)
                com.apple.android.music.model.subscription.MusicSource r22 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicSource(r12)
                Qb.a r14 = Qb.a.f15781a
                java.util.Objects.toString(r13)
                java.util.Objects.toString(r21)
                Qb.a r14 = Qb.a.f15781a
                r14.getClass()
                com.apple.android.music.model.subscription.MusicStatus r14 = p202ja.a1.i()
                if (r14 == r13) goto L115
                r14 = r8
                goto L116
            L115:
                r14 = 0
            L116:
                P9.a r15 = new P9.a
                com.apple.android.music.viewmodel.e r4 = com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED
                P9.i r3 = new P9.i
                com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
                if (r13 == r2) goto L127
                com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
                if (r13 != r2) goto L125
                goto L127
            L125:
                r2 = 0
                goto L128
            L127:
                r2 = r8
            L128:
                r3.<init>(r2, r14, r10)
                r15.<init>(r4, r3)
                P9.f.a(r15)
                if (r14 == 0) goto L168
                com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r2 = com.apple.android.music.utils.StoreListener.f51171a
                I7.b r2 = new I7.b
                com.apple.android.music.model.subscription.MusicStatus r3 = p202ja.a1.i()
                r2.<init>()
                r2.f7377a = r13
                r2.f7378b = r3
                com.apple.android.music.viewmodel.SingleLiveEventObservable<I7.b> r3 = com.apple.android.music.utils.StoreListener.f51178h
                if (r3 == 0) goto L149
                r3.hasActiveObservers()
            L149:
                if (r3 == 0) goto L14e
                r3.postEvent(r2)
            L14e:
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.utils.StoreListener.f51179i
                if (r3 == 0) goto L153
                goto L154
            L153:
                r3 = r11
            L154:
                if (r3 == 0) goto L159
                r3.postValue(r2)
            L159:
                I7.a r2 = I7.a.f7374c
                if (r2 != 0) goto L164
                I7.a r2 = new I7.a
                r2.<init>()
                I7.a.f7374c = r2
            L164:
                I7.a r2 = I7.a.f7374c
                r2.f7375a = r8
            L168:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount r2 = r10.getAccount()
                ja.a1 r3 = p202ja.a1.f60659a
                java.lang.Boolean r4 = r12.isUnlinked()
                java.lang.Boolean r14 = java.lang.Boolean.TRUE
                boolean r23 = kotlin.jvm.internal.l.c(r4, r14)
                java.lang.String r24 = r12.getSubscriptionPartner()
                java.lang.Boolean r4 = r12.isFamilySubscription()
                boolean r25 = kotlin.jvm.internal.l.c(r4, r14)
                java.lang.Boolean r4 = r12.isPurchaser()
                boolean r26 = kotlin.jvm.internal.l.c(r4, r14)
                java.lang.Boolean r4 = r12.isInFreeTrial()
                if (r4 == 0) goto L195
                r27 = r4
                goto L197
            L195:
                r27 = r11
            L197:
                java.lang.Boolean r4 = r12.isNotEligibleForFreeTrial()
                if (r4 == 0) goto L1ad
                boolean r4 = r4.booleanValue()
                if (r4 == r8) goto L1a5
                r4 = r8
                goto L1a6
            L1a5:
                r4 = 0
            L1a6:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                r28 = r4
                goto L1af
            L1ad:
                r28 = r11
            L1af:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r29 = r10.getFamily()
                if (r2 == 0) goto L1bc
                java.lang.Boolean r4 = r2.isMinor()
                r30 = r4
                goto L1be
            L1bc:
                r30 = r11
            L1be:
                ja.a1$a r19 = new ja.a1$a
                r20 = r13
                r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
                r13 = r19
                r4 = r20
                r12 = r21
                r0.f15796f = r5
                r0.f15791a = r10
                r0.f15792b = r4
                r0.f15793c = r12
                r0.f15794d = r2
                r0.f15795e = r7
                r3.getClass()
                ja.E0 r3 = p202ja.a1.j()
                K2.i<O2.e> r3 = r3.f60418a
                ja.b1 r14 = new ja.b1
                r14.<init>(r13, r11)
                java.lang.Object r3 = O2.j.f(r3, r14, r0)
                if (r3 != r9) goto L1ec
                goto L1ee
            L1ec:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            L1ee:
                if (r3 != r9) goto L1f2
                goto L3b1
            L1f2:
                r14 = r4
                r15 = r10
                r10 = r12
            L1f5:
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
                Qb.a r4 = Qb.a.f15781a
                r4.getClass()
                int r4 = Qb.a.e(r14)
                r3.setSubscriptionStatus(r4)
                com.apple.android.music.metrics.b r3 = com.apple.android.music.metrics.b.INSTANCE
                com.apple.android.music.model.subscription.MusicStatus r3 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
                if (r14 == r3) goto L212
                com.apple.android.music.model.subscription.MusicStatus r3 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
                if (r14 != r3) goto L210
                goto L212
            L210:
                r3 = 0
                goto L213
            L212:
                r3 = r8
            L213:
                N8.j r4 = N8.j.c()
                if (r10 != 0) goto L21b
                r12 = r11
                goto L21f
            L21b:
                java.lang.String r12 = r10.getDisplayName()
            L21f:
                monitor-enter(r4)
                if (r3 == 0) goto L23e
                F.a r3 = new F.a     // Catch: java.lang.Throwable -> L238
                r3.<init>(r7)     // Catch: java.lang.Throwable -> L238
                java.lang.String r13 = "name"
                r19 = r8
                java.lang.String r8 = "AppleMusic"
                r3.put(r13, r8)     // Catch: java.lang.Throwable -> L238
                if (r12 == 0) goto L23b
                java.lang.String r8 = "subscriptionType"
                r3.put(r8, r12)     // Catch: java.lang.Throwable -> L238
                goto L23b
            L238:
                r0 = move-exception
                goto L3b6
            L23b:
                N8.j.f13276p = r3     // Catch: java.lang.Throwable -> L238
                goto L242
            L23e:
                r19 = r8
                N8.j.f13276p = r11     // Catch: java.lang.Throwable -> L238
            L242:
                monitor-exit(r4)
                if (r2 == 0) goto L2f5
                java.lang.Long r3 = r2.getStudentExpirationDate()
                if (r3 == 0) goto L2f5
                java.lang.Long r3 = r2.getStudentExpirationDate()
                if (r3 != 0) goto L252
                goto L25a
            L252:
                long r3 = r3.longValue()
                int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
                if (r3 == 0) goto L2f5
            L25a:
                java.lang.Long r3 = r2.getStudentExpirationDate()
                if (r3 == 0) goto L265
                long r3 = r3.longValue()
                goto L267
            L265:
                r3 = r17
            L267:
                r0.f15796f = r5
                r0.f15791a = r15
                r0.f15792b = r14
                r0.f15793c = r10
                r0.f15794d = r2
                r0.f15795e = r6
                ja.a1 r8 = p202ja.a1.f60659a
                r8.getClass()
                Qj.y0 r8 = p202ja.a1.f60657H
                java.lang.Object r8 = r8.getValue()
                O2.e r8 = (O2.e) r8
                if (r8 == 0) goto L291
                O2.e$a<java.lang.Long> r12 = p202ja.a1.f60676s
                java.lang.Object r8 = r8.c(r12)
                java.lang.Long r8 = (java.lang.Long) r8
                if (r8 == 0) goto L291
                long r12 = r8.longValue()
                goto L293
            L291:
                r12 = r17
            L293:
                int r3 = com.apple.android.music.utils.O0.a(r3)
                int r4 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
                if (r4 == 0) goto L2a0
                int r4 = com.apple.android.music.utils.O0.a(r12)
                goto L2a2
            L2a0:
                r4 = r19
            L2a2:
                if (r4 <= 0) goto L2ed
                r4 = 30
                if (r3 >= r4) goto L2ed
                int[] r4 = new int[r1]
                r4 = {x03d8: FILL_ARRAY_DATA , data: [28, 21, 14, 7, 6, 5, 4, 3, 2, 1, 0} // fill-array
                r8 = 0
            L2ae:
                if (r8 >= r1) goto L2ba
                r12 = r4[r8]
                if (r3 != r12) goto L2b7
                r1 = r19
                goto L2bb
            L2b7:
                int r8 = r8 + 1
                goto L2ae
            L2ba:
                r1 = 0
            L2bb:
                if (r1 == 0) goto L2ed
                ja.a1 r1 = p202ja.a1.f60659a
                long r12 = java.lang.System.currentTimeMillis()
                r1.getClass()
                ja.E0 r1 = p202ja.a1.j()
                java.lang.Long r4 = java.lang.Long.valueOf(r12)
                O2.e$a<java.lang.Long> r8 = p202ja.a1.f60676s
                r1.h(r8, r4)
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                java.lang.String r4 = "days_pending_reverification"
                java.lang.String r3 = java.lang.String.valueOf(r3)
                r1.put(r4, r3)
                lh.b r3 = p248lh.b.b()
                com.apple.android.music.commerce.events.ShowStorePageEvent r4 = new com.apple.android.music.commerce.events.ShowStorePageEvent
                r4.<init>(r1)
                r3.f(r4)
            L2ed:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                if (r1 != r9) goto L2f3
                goto L3b1
            L2f3:
                r1 = r2
            L2f4:
                r2 = r1
            L2f5:
                r1 = r15
                com.apple.android.music.storeapi.model.BagConfig r3 = H.C1151a.b()
                if (r3 == 0) goto L340
                boolean r3 = r3.isExplicitAgeVerificationRequired()
                if (r3 == 0) goto L340
                if (r2 == 0) goto L31e
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
                long r3 = r3.getAgeVerificationExpirationDate()
                java.lang.Long r8 = r2.getVerifiedExpirationDate()
                if (r8 != 0) goto L313
                goto L31e
            L313:
                long r12 = r8.longValue()
                int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
                if (r3 != 0) goto L31e
                r16 = r19
                goto L320
            L31e:
                r16 = 0
            L320:
                if (r16 != 0) goto L340
                P9.a r3 = new P9.a
                com.apple.android.music.viewmodel.e r4 = com.apple.android.music.viewmodel.e.AGE_VERIFICATION_EXPIRATION_DATE
                if (r2 == 0) goto L333
                java.lang.Long r2 = r2.getVerifiedExpirationDate()
                if (r2 == 0) goto L333
                long r12 = r2.longValue()
                goto L335
            L333:
                r12 = r17
            L335:
                java.lang.Long r2 = new java.lang.Long
                r2.<init>(r12)
                r3.<init>(r4, r2)
                P9.f.a(r3)
            L340:
                com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
                if (r14 != r2) goto L362
                com.apple.android.music.model.subscription.MusicReason r2 = com.apple.android.music.model.subscription.MusicReason.INVALID_TOKEN
                if (r10 != r2) goto L3b2
                boolean r2 = Qb.a.f15783c
                if (r2 != 0) goto L3b2
                X6.e r2 = X6.e.f25863a
                r0.f15796f = r5
                r0.f15791a = r1
                r0.f15792b = r11
                r0.f15793c = r11
                r0.f15794d = r11
                r3 = 4
                r0.f15795e = r3
                java.lang.Object r0 = X6.e.c(r2, r11, r0, r6)
                if (r0 != r9) goto L3b2
                goto L3b1
            L362:
                com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
                if (r2 != r14) goto L3b2
                ja.a1 r2 = p202ja.a1.f60659a
                r0.f15796f = r5
                r0.f15791a = r1
                r0.f15792b = r11
                r0.f15793c = r11
                r0.f15794d = r11
                r3 = 5
                r0.f15795e = r3
                r2.getClass()
                ja.E0 r2 = p202ja.a1.j()
                java.lang.Boolean r3 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r4 = p202ja.a1.f60678u
                java.lang.Object r2 = r2.g(r4, r3, r0)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L389
                goto L38b
            L389:
                kotlin.Unit r2 = kotlin.Unit.f62964a
            L38b:
                if (r2 != r9) goto L38e
                goto L3b1
            L38e:
                r2 = r5
            L38f:
                Qb.a r3 = Qb.a.f15781a
                r0.f15796f = r2
                r0.f15791a = r1
                r2 = 6
                r0.f15795e = r2
                r3.getClass()
                Xj.c r2 = Nj.Y.f13596a
                Xj.b r2 = Xj.b.f26480b
                Qb.e r3 = new Qb.e
                r3.<init>(r7, r11)
                java.lang.Object r0 = Nj.C1699g.f(r2, r3, r0)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r2) goto L3ad
                goto L3af
            L3ad:
                kotlin.Unit r0 = kotlin.Unit.f62964a
            L3af:
                if (r0 != r9) goto L3b2
            L3b1:
                return r9
            L3b2:
                if (r1 != 0) goto L3b5
                goto L3bf
            L3b5:
                return r1
            L3b6:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L238
                throw r0
            L3b8:
                Qb.a r0 = Qb.a.f15781a
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = Qb.a.a(r0)
                return r0
            L3bf:
                Qb.a r0 = Qb.a.f15781a
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = Qb.a.a(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$getSubscriptionOffers$2", f = "SubscriptionCoordinator.kt", l = {690, 703, 704}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.SubscriptionOffers>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.internals.SubscriptionOffers f15799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f15801c;

        public d(boolean r1, kotlin.coroutines.Continuation<? super Qb.a.d> r2) {
                r0 = this;
                r0.f15801c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Qb.a$d r1 = new Qb.a$d
                boolean r0 = r0.f15801c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.SubscriptionOffers> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qb.a$d r0 = (Qb.a.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                r17 = this;
                r0 = r17
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f15800b
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L2b
                if (r2 == r5) goto L25
                if (r2 == r4) goto L1f
                if (r2 != r3) goto L17
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r0 = r0.f15799a
                p020ai.r.b(r18)
                return r0
            L17:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1f:
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r2 = r0.f15799a
                p020ai.r.b(r18)
                goto L7c
            L25:
                p020ai.r.b(r18)     // Catch: java.lang.Exception -> La0 java.util.concurrent.CancellationException -> Lb9
                r2 = r18
                goto L54
            L2b:
                p020ai.r.b(r18)
                Qb.a r2 = Qb.a.f15781a
                ja.a1 r2 = p202ja.a1.f60659a
                r2.getClass()
                java.lang.String r2 = p202ja.a1.g()
                boolean r6 = r0.f15801c
                if (r6 != 0) goto L48
                int r6 = r2.length()
                if (r6 <= 0) goto L48
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r0 = com.apple.android.music.utils.N0.a(r2)
                return r0
            L48:
                D1.v.e()     // Catch: java.lang.Exception -> La0 java.util.concurrent.CancellationException -> Lb9
                r0.f15800b = r5     // Catch: java.lang.Exception -> La0 java.util.concurrent.CancellationException -> Lb9
                java.lang.Object r2 = Nb.h.a(r0)     // Catch: java.lang.Exception -> La0 java.util.concurrent.CancellationException -> Lb9
                if (r2 != r1) goto L54
                goto L9e
            L54:
                com.apple.android.music.storeapi.modelprivate.Response r2 = (com.apple.android.music.storeapi.modelprivate.Response) r2     // Catch: java.lang.Exception -> La0 java.util.concurrent.CancellationException -> Lb9
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers$Companion r5 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.Companion
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r5 = r5.toSubscriptionoffers(r2)
                java.lang.String r2 = r2.bodyAsString()
                ja.a1 r6 = p202ja.a1.f60659a
                r0.f15799a = r5
                r0.f15800b = r4
                r6.getClass()
                ja.E0 r4 = p202ja.a1.j()
                O2.e$a<java.lang.String> r6 = p202ja.a1.f60681y
                java.lang.Object r2 = r4.g(r6, r2, r0)
                if (r2 != r1) goto L76
                goto L78
            L76:
                kotlin.Unit r2 = kotlin.Unit.f62964a
            L78:
                if (r2 != r1) goto L7b
                goto L9e
            L7b:
                r2 = r5
            L7c:
                ja.a1 r4 = p202ja.a1.f60659a
                boolean r5 = r2.isEligibleForFreeTrial()
                r0.f15799a = r2
                r0.f15800b = r3
                r4.getClass()
                ja.E0 r3 = p202ja.a1.j()
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r5)
                O2.e$a<java.lang.Boolean> r5 = p202ja.a1.f60678u
                java.lang.Object r0 = r3.g(r5, r4, r0)
                if (r0 != r1) goto L9a
                goto L9c
            L9a:
                kotlin.Unit r0 = kotlin.Unit.f62964a
            L9c:
                if (r0 != r1) goto L9f
            L9e:
                return r1
            L9f:
                return r2
            La0:
                Qb.a r0 = Qb.a.f15781a
                com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r1 = new com.apple.android.music.mediaapi.models.internals.SubscriptionOffers
                r13 = 0
                r14 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r15 = 8191(0x1fff, float:1.1478E-41)
                r16 = 0
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                return r1
            Lb9:
                r0 = move-exception
                throw r0
        }
    }

    static {
            Qb.a r0 = new Qb.a
            r0.<init>()
            Qb.a.f15781a = r0
            java.lang.Class<Qb.a> r0 = Qb.a.class
            java.lang.String r0 = r0.getSimpleName()
            Qb.a.f15782b = r0
            return
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final com.apple.android.music.storeapi.model.responses.SubscriptionStatus a(Qb.a r18) {
            r18.getClass()
            com.apple.android.music.model.subscription.MusicReason r0 = p202ja.a1.h()
            java.lang.String r3 = r0.getDisplayName()
            com.apple.android.music.model.subscription.MusicStatus r0 = p202ja.a1.i()
            java.lang.String r2 = r0.name()
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic
            r16 = 16380(0x3ffc, float:2.2953E-41)
            r17 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r4 = new com.apple.android.music.storeapi.model.responses.SubscriptionStatus
            r12 = 124(0x7c, float:1.74E-43)
            r6 = 0
            r5 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r4
    }

    public static void b() {
            boolean r0 = A.b.g()
            if (r0 == 0) goto L2e
            boolean r0 = j()
            if (r0 != 0) goto L2e
            Nj.J0 r0 = Qb.a.f15785e
            if (r0 == 0) goto L18
            boolean r0 = r0.isActive()
            r1 = 1
            if (r0 != r1) goto L18
            goto L2e
        L18:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Qb.a$b r1 = new Qb.a$b
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            r2 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r3, r3, r1, r2)
            Qb.a.f15785e = r0
        L2e:
            return
    }

    public static java.lang.Object c(boolean r3, boolean r4, kotlin.coroutines.Continuation r5) {
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qb.a$c r1 = new Qb.a$c
            r2 = 0
            r1.<init>(r3, r4, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r5)
            return r3
    }

    public static /* synthetic */ java.lang.Object d(Qb.a r1, boolean r2, kotlin.coroutines.Continuation r3, int r4) {
            r4 = r4 & 1
            r0 = 0
            if (r4 == 0) goto L6
            r2 = r0
        L6:
            r1.getClass()
            java.lang.Object r1 = c(r2, r0, r3)
            return r1
    }

    public static int e(com.apple.android.music.model.subscription.MusicStatus r1) {
            if (r1 != 0) goto L3
            goto L1e
        L3:
            int[] r0 = Qb.a.C0169a.f15789a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L20
            r0 = 2
            if (r1 == r0) goto L20
            r0 = 3
            if (r1 == r0) goto L1e
            r0 = 4
            if (r1 != r0) goto L18
            goto L1e
        L18:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1e:
            r1 = 0
            return r1
        L20:
            return r0
    }

    public static java.lang.String f(java.lang.String r4) {
            boolean r0 = p202ja.a1.d()
            if (r0 != 0) goto L7
            goto L4b
        L7:
            ja.a1 r0 = p202ja.a1.f60659a
            r0.getClass()
            java.lang.String r0 = p202ja.a1.g()
            int r1 = r0.length()
            if (r1 <= 0) goto L4b
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r0 = com.apple.android.music.utils.N0.a(r0)
            java.util.List r1 = r0.getOffers()
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L4b
            java.util.List r0 = r0.getOffers()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Offer r0 = (com.apple.android.music.mediaapi.models.internals.Offer) r0
            if (r0 == 0) goto L4b
            com.apple.android.music.utils.I0 r1 = com.apple.android.music.utils.I0.f51136a
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r1.getClass()
            java.lang.String r4 = com.apple.android.music.utils.I0.j(r2, r4, r0, r3)
            if (r4 != 0) goto L4a
            goto L4b
        L4a:
            return r4
        L4b:
            java.lang.String r4 = ""
            return r4
    }

    public static java.lang.Object g(boolean r3, kotlin.coroutines.Continuation r4) {
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qb.a$d r1 = new Qb.a$d
            r2 = 0
            r1.<init>(r3, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r4)
            return r3
    }

    public static boolean h() {
            com.apple.android.music.model.subscription.MusicStatus r0 = p202ja.a1.i()
            com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
            if (r0 != r1) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public static boolean i() {
            com.apple.android.music.model.subscription.MusicReason r0 = p202ja.a1.h()
            com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.CARRIER
            if (r0 == r1) goto L3f
            ja.a1 r0 = p202ja.a1.f60659a
            r0.getClass()
            Qj.y0 r0 = p202ja.a1.f60657H
            java.lang.Object r0 = r0.getValue()
            O2.e r0 = (O2.e) r0
            if (r0 == 0) goto L36
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60652C
            java.lang.Object r0 = r0.c(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L22
            goto L36
        L22:
            com.apple.android.music.model.subscription.MusicSource r0 = com.apple.android.music.model.subscription.MusicSource.valueOf(r0)     // Catch: java.lang.Throwable -> L27
            goto L2c
        L27:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L2c:
            com.apple.android.music.model.subscription.MusicSource r1 = com.apple.android.music.model.subscription.MusicSource.APPLE
            boolean r2 = r0 instanceof ai.q.a
            if (r2 == 0) goto L33
            r0 = r1
        L33:
            com.apple.android.music.model.subscription.MusicSource r0 = (com.apple.android.music.model.subscription.MusicSource) r0
            goto L38
        L36:
            com.apple.android.music.model.subscription.MusicSource r0 = com.apple.android.music.model.subscription.MusicSource.APPLE
        L38:
            com.apple.android.music.model.subscription.MusicSource r1 = com.apple.android.music.model.subscription.MusicSource.CARRIER
            if (r0 != r1) goto L3d
            goto L3f
        L3d:
            r0 = 0
            goto L40
        L3f:
            r0 = 1
        L40:
            return r0
    }

    public static boolean j() {
            com.apple.android.music.model.subscription.MusicStatus r0 = p202ja.a1.i()
            com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
            if (r0 == r1) goto Lf
            com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
            if (r0 != r1) goto Ld
            goto Lf
        Ld:
            r0 = 0
            return r0
        Lf:
            r0 = 1
            return r0
    }

    public static boolean k() {
            com.apple.android.music.model.subscription.MusicStatus r0 = p202ja.a1.i()
            com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
            if (r0 != r1) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public static java.lang.Object l(java.lang.String r3, p150gi.c r4) {
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Qb.d r1 = new Qb.d
            r2 = 0
            r1.<init>(r3, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r4)
            return r3
    }
}
