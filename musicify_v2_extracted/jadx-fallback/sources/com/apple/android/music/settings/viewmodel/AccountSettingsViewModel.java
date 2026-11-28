package com.apple.android.music.settings.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 82\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001d\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u001f\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c018F¢\u0006\u0006\u001a\u0004\b5\u00103R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f018F¢\u0006\u0006\u001a\u0004\b7\u00103¨\u0006:"}, d2 = {"Lcom/apple/android/music/settings/viewmodel/AccountSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/storeapi/model/UserProfile;", "getProfile", "()Lcom/apple/android/music/storeapi/model/UserProfile;", "", "loadSocialProfile", "()V", "getCommerceOffers", "getLinkedApps", "Lkotlin/Function0;", "onSignOut", "signOut", "(Loi/a;)V", "", "musicId", "Lcom/apple/android/music/model/BaseResponse;", "revokeAppPermissions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "_userProfileResult", "Landroidx/lifecycle/MutableLiveData;", "", "LS9/e;", "_musicSDKAccessList", "", "_isUserEligibleFreeTrial", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "socialProfileApi$delegate", "getSocialProfileApi", "socialProfileApi", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "socialProfile", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialProfile", "()Lcom/apple/android/music/mediaapi/models/SocialProfile;", "setSocialProfile", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "Landroidx/lifecycle/H;", "getUserProfileResult", "()Landroidx/lifecycle/H;", "userProfileResult", "getMusicSDKAccessList", "musicSDKAccessList", "isUserEligibleFreeTrial", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.a Companion = null;
    private static final java.lang.String TAG = "AccountSettingsViewModel";
    private static final com.google.gson.Gson gson = null;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _isUserEligibleFreeTrial;
    private final androidx.lifecycle.MutableLiveData<java.util.List<S9.e>> _musicSDKAccessList;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.PersonalSocialProfile>> _userProfileResult;
    private final p020ai.k mediaApi$delegate;
    private com.apple.android.music.mediaapi.models.SocialProfile socialProfile;
    private final p020ai.k socialProfileApi$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$getCommerceOffers$1", f = "AccountSettingsViewModel.kt", l = {101}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.viewmodel.AccountSettingsViewModel f49229b;

        public b(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.b> r2) {
                r0 = this;
                r0.f49229b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$b r1 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$b
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r0 = r0.f49229b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$b r0 = (com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49228a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)     // Catch: java.io.IOException -> L76
                goto L4f
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.io.IOException -> L76
                android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.io.IOException -> L76
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.io.IOException -> L76
                boolean r1 = com.apple.android.music.utils.C4153i.v(r1)     // Catch: java.io.IOException -> L76
                J7.b.f9237c = r1     // Catch: java.io.IOException -> L76
                java.lang.Class<J7.b> r1 = J7.b.class
                kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a     // Catch: java.io.IOException -> L76
                vi.d r1 = r3.b(r1)     // Catch: java.io.IOException -> L76
                monitor-enter(r1)     // Catch: java.io.IOException -> L76
                J7.b r3 = J7.b.f9238d     // Catch: java.lang.Throwable -> L3d
                if (r3 != 0) goto L3f
                J7.b r3 = new J7.b     // Catch: java.lang.Throwable -> L3d
                r3.<init>(r5)     // Catch: java.lang.Throwable -> L3d
                J7.b.f9238d = r3     // Catch: java.lang.Throwable -> L3d
                goto L3f
            L3d:
                r5 = move-exception
                goto L74
            L3f:
                kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3d
                monitor-exit(r1)     // Catch: java.io.IOException -> L76
                J7.b r5 = J7.b.f9238d     // Catch: java.io.IOException -> L76
                if (r5 == 0) goto L6d
                r4.f49228a = r2     // Catch: java.io.IOException -> L76
                java.lang.Object r5 = r5.getOffers(r4)     // Catch: java.io.IOException -> L76
                if (r5 != r0) goto L4f
                return r0
            L4f:
                com.apple.android.music.commerce.model.CommerceOffersResponse r5 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r5     // Catch: java.io.IOException -> L76
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r0 = r4.f49229b     // Catch: java.io.IOException -> L76
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$get_isUserEligibleFreeTrial$p(r0)     // Catch: java.io.IOException -> L76
                if (r5 == 0) goto L64
                com.apple.android.music.commerce.model.UserInfo r5 = r5.getUserInfo()     // Catch: java.io.IOException -> L76
                if (r5 == 0) goto L64
                boolean r5 = r5.isEligibleForFreeTrial()     // Catch: java.io.IOException -> L76
                goto L65
            L64:
                r5 = 0
            L65:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.io.IOException -> L76
                com.apple.android.music.utils.ExtensionsKt.x(r0, r5)     // Catch: java.io.IOException -> L76
                goto L84
            L6d:
                java.lang.String r5 = "INSTANCE"
                kotlin.jvm.internal.l.m(r5)     // Catch: java.io.IOException -> L76
                r5 = 0
                throw r5     // Catch: java.io.IOException -> L76
            L74:
                monitor-exit(r1)     // Catch: java.io.IOException -> L76
                throw r5     // Catch: java.io.IOException -> L76
            L76:
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$getTAG$cp()
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r4 = r4.f49229b
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$get_isUserEligibleFreeTrial$p(r4)
                java.lang.Boolean r5 = java.lang.Boolean.FALSE
                com.apple.android.music.utils.ExtensionsKt.x(r4, r5)
            L84:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$getLinkedApps$1", f = "AccountSettingsViewModel.kt", l = {116}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.viewmodel.AccountSettingsViewModel f49231b;

        public d(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.d> r2) {
                r0 = this;
                r0.f49231b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$d r1 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$d
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r0 = r0.f49231b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$d r0 = (com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49230a
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r2 = r4.f49231b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L27
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                w9.a r5 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$getMediaApi(r2)
                r4.f49230a = r3
                java.lang.Object r5 = r5.E(r4)
                if (r5 != r0) goto L27
                return r0
            L27:
                S9.d r5 = (S9.d) r5
                r4 = 0
                if (r5 == 0) goto L2f
                java.util.List<S9.e> r5 = r5.f19198c
                goto L30
            L2f:
                r5 = r4
            L30:
                if (r5 == 0) goto L3c
                int r4 = r5.size()
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r4)
                r4 = r0
            L3c:
                if (r4 == 0) goto L4b
                int r4 = r4.intValue()
                if (r4 <= 0) goto L4b
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$get_musicSDKAccessList$p(r2)
                com.apple.android.music.utils.ExtensionsKt.x(r4, r5)
            L4b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.viewmodel.AccountSettingsViewModel f49232a;

        public e(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f49232a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$getTAG$cp()
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r2 = r2.f49232a
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r1 = 0
                r3.<init>(r0, r1, r4)
                com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$loadSocialProfile$1", f = "AccountSettingsViewModel.kt", l = {84}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.viewmodel.AccountSettingsViewModel f49235c;

        public f(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.f> r2) {
                r0 = this;
                r0.f49235c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$f r0 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$f
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r1 = r1.f49235c
                r0.<init>(r1, r3)
                r0.f49234b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$f r0 = (com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f49233a
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r2 = r6.f49235c
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                java.lang.Object r6 = r6.f49234b
                Nj.G r6 = (Nj.G) r6
                p020ai.r.b(r7)
                goto L46
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f49234b
                Nj.G r7 = (Nj.G) r7
                lb.b r1 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r1.d()
                java.lang.String r1 = r1.storeFrontLanguageOrDefault()
                w9.a r4 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$getSocialProfileApi(r2)
                Qb.a r5 = Qb.a.f15781a
                r5.getClass()
                boolean r5 = Qb.a.j()
                r6.f49234b = r7
                r6.f49233a = r3
                java.lang.Object r7 = r4.M(r1, r5, r6)
                if (r7 != r0) goto L46
                return r0
            L46:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
                r6 = 0
                if (r7 == 0) goto L58
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r7.getData()
                if (r0 == 0) goto L58
                java.lang.Object r0 = p042bi.n.S(r0)
                com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
                goto L59
            L58:
                r0 = r6
            L59:
                boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.PersonalSocialProfile
                if (r1 == 0) goto L60
                com.apple.android.music.mediaapi.models.PersonalSocialProfile r0 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r0
                goto L61
            L60:
                r0 = r6
            L61:
                if (r0 == 0) goto L72
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r1.<init>(r2, r0, r6)
                com.apple.android.music.utils.ExtensionsKt.x(r7, r1)
                goto La1
            L72:
                java.lang.Exception r0 = new java.lang.Exception
                if (r7 == 0) goto L7b
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
                goto L7c
            L7b:
                r7 = r6
            L7c:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "loadSocialProfile: User Social profile not found. Response: "
                r1.<init>(r3)
                r1.append(r7)
                java.lang.String r7 = r1.toString()
                r0.<init>(r7)
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$getTAG$cp()
                r0.getMessage()
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
                r1.<init>(r2, r6, r0)
                com.apple.android.music.utils.ExtensionsKt.x(r7, r1)
            La1:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel", f = "AccountSettingsViewModel.kt", l = {142}, m = "revokeAppPermissions")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.viewmodel.AccountSettingsViewModel f49237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49238c;

        public g(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.g> r2) {
                r0 = this;
                r0.f49237b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49236a = r2
                int r2 = r1.f49238c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49238c = r2
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r2 = r1.f49237b
                r0 = 0
                java.lang.Object r1 = r2.revokeAppPermissions(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1", f = "AccountSettingsViewModel.kt", l = {127, 130}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f49240b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1$2", f = "AccountSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<P9.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p308oi.a<kotlin.Unit> f49241a;

            public a(p308oi.a<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h.a> r2) {
                    r0 = this;
                    r0.f49241a = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$a r1 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$a
                    oi.a<kotlin.Unit> r0 = r0.f49241a
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(P9.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$a r0 = (com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    oi.a<kotlin.Unit> r1 = r1.f49241a
                    r1.invoke()
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.n0 f49242a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f49243a;

                /* JADX INFO: renamed from: com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$signOut$1$invokeSuspend$$inlined$filter$1$2", f = "AccountSettingsViewModel.kt", l = {50}, m = "emit")
                public static final class C0574a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f49244a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f49245b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h.b.a f49246c;

                    public C0574a(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h.b.a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f49246c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f49244a = r2
                            int r2 = r1.f49245b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f49245b = r2
                            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a r2 = r1.f49246c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f49243a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h.b.a.C0574a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a$a r0 = (com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h.b.a.C0574a) r0
                        int r1 = r0.f49245b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f49245b = r1
                        goto L18
                    L13:
                        com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a$a r0 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f49244a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f49245b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L46
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        r6 = r5
                        P9.a r6 = (P9.a) r6
                        com.apple.android.music.viewmodel.e r6 = r6.f15327a
                        com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
                        if (r6 != r2) goto L46
                        r0.f49245b = r3
                        Qj.h r4 = r4.f49243a
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(Qj.n0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49242a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super P9.a> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a r0 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b$a
                    r0.<init>(r2)
                    Qj.n0 r1 = r1.f49242a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public h(p308oi.a<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h> r2) {
                r0 = this;
                r0.f49240b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h r1 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h
                oi.a<kotlin.Unit> r0 = r0.f49240b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h r0 = (com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f49239a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L47
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L2a
            L1c:
                p020ai.r.b(r6)
                X6.e r6 = X6.e.f25863a
                r5.f49239a = r3
                java.lang.Object r6 = r6.d(r5)
                if (r6 != r0) goto L2a
                goto L46
            L2a:
                P9.f r6 = P9.f.f15333a
                r6.getClass()
                Qj.k0 r6 = P9.f.f15342j
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b r1 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$b
                r1.<init>(r6)
                com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$a r6 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h$a
                oi.a<kotlin.Unit> r3 = r5.f49240b
                r4 = 0
                r6.<init>(r3, r4)
                r5.f49239a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r1, r6, r5)
                if (r5 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    static {
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$a r0 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$a
            r0.<init>()
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.Companion = r0
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.gson = r0
            return
    }

    public AccountSettingsViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._userProfileResult = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._musicSDKAccessList = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r0)
            r1._isUserEligibleFreeTrial = r2
            Qa.a r2 = new Qa.a
            r0 = 0
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mediaApi$delegate = r2
            Qa.b r2 = new Qa.b
            r0 = 0
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.socialProfileApi$delegate = r2
            return
    }

    public static /* synthetic */ p455w9.InterfaceC6589a a() {
            w9.a r0 = socialProfileApi_delegate$lambda$1()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r0) {
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getSocialProfileApi(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r0) {
            w9.a r0 = r0.getSocialProfileApi()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_isUserEligibleFreeTrial$p(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r0) {
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0._isUserEligibleFreeTrial
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_musicSDKAccessList$p(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r0) {
            androidx.lifecycle.MutableLiveData<java.util.List<S9.e>> r0 = r0._musicSDKAccessList
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_userProfileResult$p(com.apple.android.music.settings.viewmodel.AccountSettingsViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.PersonalSocialProfile>> r0 = r0._userProfileResult
            return r0
    }

    public static /* synthetic */ p455w9.InterfaceC6589a b() {
            w9.a r0 = mediaApi_delegate$lambda$0()
            return r0
    }

    private final p455w9.InterfaceC6589a getMediaApi() {
            r0 = this;
            ai.k r0 = r0.mediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private final p455w9.InterfaceC6589a getSocialProfileApi() {
            r0 = this;
            ai.k r0 = r0.socialProfileApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private static final p455w9.InterfaceC6589a mediaApi_delegate$lambda$0() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    private static final p455w9.InterfaceC6589a socialProfileApi_delegate$lambda$1() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public final void getCommerceOffers() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$b r2 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$b
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void getLinkedApps() {
            r4 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$c r1 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$c
            r1.<init>(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r1 = r2.plus(r1)
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$d r2 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$d
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final androidx.lifecycle.H<java.util.List<S9.e>> getMusicSDKAccessList() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<S9.e>> r0 = r0._musicSDKAccessList
            return r0
    }

    public final com.apple.android.music.storeapi.model.UserProfile getProfile() {
            r2 = this;
            long r0 = J3.F.b()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r2 = r2.i()
            com.apple.android.music.storeapi.model.UserProfile r2 = r2.userProfile(r0)
            return r2
    }

    public final com.apple.android.music.mediaapi.models.SocialProfile getSocialProfile() {
            r0 = this;
            com.apple.android.music.mediaapi.models.SocialProfile r0 = r0.socialProfile
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.PersonalSocialProfile>> getUserProfileResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.PersonalSocialProfile>> r0 = r0._userProfileResult
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> isUserEligibleFreeTrial() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0._isUserEligibleFreeTrial
            return r0
    }

    public final void loadSocialProfile() {
            r4 = this;
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$e r0 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$e
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$f r2 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$f
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    public final java.lang.Object revokeAppPermissions(java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.android.music.model.BaseResponse> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.g
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$g r0 = (com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.g) r0
            int r1 = r0.f49238c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49238c = r1
            goto L18
        L13:
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$g r0 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$g
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f49236a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f49238c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L4b
            goto L3e
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            D1.v.e()     // Catch: java.lang.Exception -> L4b
            r0.f49238c = r2     // Catch: java.lang.Exception -> L4b
            java.lang.Object r4 = Lb.b.a(r5, r0)     // Catch: java.lang.Exception -> L4b
            if (r4 != r6) goto L3e
            return r6
        L3e:
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L4b
            com.google.gson.Gson r5 = com.apple.android.music.settings.viewmodel.AccountSettingsViewModel.gson     // Catch: java.lang.Exception -> L4b
            java.lang.Class<com.apple.android.music.model.BaseResponse> r6 = com.apple.android.music.model.BaseResponse.class
            java.lang.Object r4 = r5.fromJson(r4, r6)     // Catch: java.lang.Exception -> L4b
            com.apple.android.music.model.BaseResponse r4 = (com.apple.android.music.model.BaseResponse) r4     // Catch: java.lang.Exception -> L4b
            return r4
        L4b:
            r4 = 0
            return r4
    }

    public final void setSocialProfile(com.apple.android.music.mediaapi.models.SocialProfile r1) {
            r0 = this;
            r0.socialProfile = r1
            return
    }

    public final void signOut(p308oi.a<kotlin.Unit> r3) {
            r2 = this;
            java.lang.String r0 = "onSignOut"
            kotlin.jvm.internal.l.g(r3, r0)
            u3.a r2 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h r0 = new com.apple.android.music.settings.viewmodel.AccountSettingsViewModel$h
            r1 = 0
            r0.<init>(r3, r1)
            r3 = 3
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }
}
