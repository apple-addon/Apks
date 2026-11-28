package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u000e\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\bJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b&\u0010\u001bJ\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120'¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b+\u0010\u0015J\u0015\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u000100¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000f¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u001f\u0010F\u001a\u00020\u00062\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u000fH\u0002¢\u0006\u0004\bF\u0010GJ-\u0010K\u001a\u00020\u00062\u0006\u0010H\u001a\u00020#2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020-\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001e\u0010Q\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00120T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010 \u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010WR\u0018\u0010X\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010WR\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\"\u0010n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010m0l0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010VR%\u0010o\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010m0l0'8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010)R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020r0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010VR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020r0'8\u0006¢\u0006\f\n\u0004\bt\u0010p\u001a\u0004\bu\u0010)R\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010x¨\u0006|"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "onStart", "()V", "onStop", "Landroid/os/Bundle;", "bundle", "init", "(Landroid/os/Bundle;)V", "reload", "", "forceReload", "(Z)V", "", "followedProfileId", "updateFollowStatus", "(Ljava/lang/String;)V", "Lcom/apple/android/music/model/SocialProfileAdditionalSettings;", "enableListeningTo", "changePrivacyStatus", "(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;)V", "getProfileId", "()Ljava/lang/String;", "getProfileShareUrl", "toggleFollow", "blockProfile", "unblockProfile", "profileId", "setProfileId", "getUrl", "Lcom/apple/android/music/model/PageModule;", "getPageModule", "()Lcom/apple/android/music/model/PageModule;", "getPageTitle", "Landroidx/lifecycle/H;", "getPageTitleLiveData", "()Landroidx/lifecycle/H;", "pageTitle", "setPageTitle", "", "Lcom/apple/android/music/model/CollectionItemView;", "getLinkedEntities", "()Ljava/util/List;", "Lcom/apple/android/music/model/SocialProfileStatus;", "getProfileFollowState", "()Lcom/apple/android/music/model/SocialProfileStatus;", "profileFollowState", "setProfileFollowState", "(Lcom/apple/android/music/model/SocialProfileStatus;)V", "isSelfProfile", "()Z", "Lw6/c;", "cloudServiceEvent", "onCloudServiceUpdate", "(Lw6/c;)V", "Ldb/e;", "getProfileMetrics", "()Ldb/e;", "Ldb/k;", "userProfileRequestType", "getUserProfileRequest", "(Ldb/k;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "isSelf", "buildSectionsFromEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", "module", "", "items", "linkItems", "(Lcom/apple/android/music/model/PageModule;Ljava/util/Map;)V", "LXa/c;", "socialHelper", "LXa/c;", "Lcom/apple/android/music/model/SocialNetwork;", "socialNetworks", "Ljava/util/List;", "linkedEntities", "Landroidx/lifecycle/MutableLiveData;", "_pageTitle", "Landroidx/lifecycle/MutableLiveData;", "Ljava/lang/String;", "handle", "url", "profileShareUrl", "Lcom/apple/android/music/model/SocialProfileStatus;", "profileMetrics", "Ldb/e;", "pageModule", "Lcom/apple/android/music/model/PageModule;", "LAh/b;", "cloudEventDisposable", "LAh/b;", "Lzh/l;", "backgroundWorkerThread", "Lzh/l;", "Lcom/apple/android/music/model/RecommendedFriendsResponse;", "recommendedFriendsResponse", "Lcom/apple/android/music/model/RecommendedFriendsResponse;", "LNj/r0;", "reloadJob", "LNj/r0;", "Lcom/apple/android/music/common/T0;", "Ldb/j;", "_userProfile", "userProfileLiveData", "Landroidx/lifecycle/H;", "getUserProfileLiveData", "Lab/g;", "_sectionsState", "sectionsState", "getSectionsState", "LNj/D;", "errorHandler", "LNj/D;", "userProfileErrorHandler", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileViewModel extends com.apple.android.music.social.viewmodel.SocialPageViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.social.viewmodel.SocialProfileViewModel.a Companion = null;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _pageTitle;
    private final androidx.lifecycle.MutableLiveData<p013ab.g> _sectionsState;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<p079db.j>> _userProfile;
    private final p522zh.l backgroundWorkerThread;
    private Ah.b cloudEventDisposable;
    private final Nj.D errorHandler;
    private java.lang.String handle;
    private java.util.List<? extends com.apple.android.music.model.CollectionItemView> linkedEntities;
    private com.apple.android.music.model.PageModule pageModule;
    private com.apple.android.music.model.SocialProfileStatus profileFollowState;
    private java.lang.String profileId;
    private p079db.e profileMetrics;
    private java.lang.String profileShareUrl;
    private com.apple.android.music.model.RecommendedFriendsResponse recommendedFriendsResponse;
    private Nj.InterfaceC1721r0 reloadJob;
    private final androidx.lifecycle.H<p013ab.g> sectionsState;
    private final Xa.c socialHelper;
    private java.util.List<? extends com.apple.android.music.model.SocialNetwork> socialNetworks;
    private java.lang.String url;
    private final Nj.D userProfileErrorHandler;
    private final androidx.lifecycle.H<com.apple.android.music.common.T0<p079db.j>> userProfileLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final boolean a(com.apple.android.music.social.viewmodel.SocialProfileViewModel.a r1, java.lang.Throwable r2) {
                r1.getClass()
                java.lang.Throwable r1 = r2.getCause()
                boolean r0 = r2 instanceof android.accounts.NetworkErrorException
                if (r0 != 0) goto L2a
                boolean r0 = r1 instanceof android.accounts.NetworkErrorException
                if (r0 != 0) goto L2a
                boolean r0 = r2 instanceof java.net.ConnectException
                if (r0 != 0) goto L2a
                boolean r0 = r1 instanceof java.net.ConnectException
                if (r0 != 0) goto L2a
                boolean r0 = r2 instanceof java.net.SocketTimeoutException
                if (r0 != 0) goto L2a
                boolean r0 = r1 instanceof java.net.SocketTimeoutException
                if (r0 != 0) goto L2a
                boolean r2 = r2 instanceof java.net.UnknownHostException
                if (r2 != 0) goto L2a
                boolean r1 = r1 instanceof java.net.UnknownHostException
                if (r1 == 0) goto L28
                goto L2a
            L28:
                r1 = 0
                return r1
            L2a:
                r1 = 1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$blockProfile$1", f = "SocialProfileViewModel.kt", l = {389}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50454d;

        public b(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f50453c = r2
                r0.f50454d = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$b r0 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$b
                java.lang.String r1 = r2.f50453c
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.f50454d
                r0.<init>(r2, r1, r4)
                r0.f50452b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$b r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f50451a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r4.f50452b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L46
                goto L38
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f50452b
                Nj.G r5 = (Nj.G) r5
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L45
                w9.a r1 = r1.getMediaApi()     // Catch: java.lang.Exception -> L45
                java.lang.String r3 = r4.f50453c     // Catch: java.lang.Exception -> L45
                java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.Exception -> L45
                r4.f50452b = r5     // Catch: java.lang.Exception -> L45
                r4.f50451a = r2     // Catch: java.lang.Exception -> L45
                java.lang.Object r1 = r1.C(r3, r4)     // Catch: java.lang.Exception -> L45
                if (r1 != r0) goto L37
                return r0
            L37:
                r0 = r5
            L38:
                Xa.q r5 = Xa.q.f26161a     // Catch: java.lang.Exception -> L46
                r5.getClass()     // Catch: java.lang.Exception -> L46
                Xa.q.f26167g = r2     // Catch: java.lang.Exception -> L46
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r5 = r4.f50454d     // Catch: java.lang.Exception -> L46
                r5.reload(r2)     // Catch: java.lang.Exception -> L46
                goto L52
            L45:
                r0 = r5
            L46:
                java.lang.String r4 = r4.f50453c
                O4.B r5 = new O4.B
                r1 = 10
                r5.<init>(r4, r1)
                C3.C0984b.i(r0, r5)
            L52:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$changePrivacyStatus$1", f = "SocialProfileViewModel.kt", l = {342}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.SocialProfileAdditionalSettings f50458d;

        public c(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1, com.apple.android.music.model.SocialProfileAdditionalSettings r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileViewModel.c> r3) {
                r0 = this;
                r0.f50457c = r1
                r0.f50458d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$c r0 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$c
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r2.f50457c
                com.apple.android.music.model.SocialProfileAdditionalSettings r2 = r2.f50458d
                r0.<init>(r1, r2, r4)
                r0.f50456b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$c r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f50455a
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r6.f50457c
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 != r3) goto L15
                java.lang.Object r6 = r6.f50456b
                Nj.G r6 = (Nj.G) r6
                p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L13
                goto L3f
            L13:
                r7 = move-exception
                goto L56
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f50456b
                Nj.G r7 = (Nj.G) r7
                Xa.c r1 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getSocialHelper$p(r2)     // Catch: java.lang.Throwable -> L54
                com.apple.android.music.model.SocialProfileAdditionalSettings r4 = r6.f50458d     // Catch: java.lang.Throwable -> L54
                r1.getClass()     // Catch: java.lang.Throwable -> L54
                Mh.a r1 = Xa.c.g(r4)     // Catch: java.lang.Throwable -> L54
                r6.f50456b = r7     // Catch: java.lang.Throwable -> L54
                r6.f50455a = r3     // Catch: java.lang.Throwable -> L54
                java.lang.Object r6 = B3.h.g(r1, r6)     // Catch: java.lang.Throwable -> L54
                if (r6 != r0) goto L3c
                return r0
            L3c:
                r5 = r7
                r7 = r6
                r6 = r5
            L3f:
                java.lang.String r0 = "await(...)"
                kotlin.jvm.internal.l.f(r7, r0)     // Catch: java.lang.Throwable -> L13
                com.apple.android.music.model.BaseResponse r7 = (com.apple.android.music.model.BaseResponse) r7     // Catch: java.lang.Throwable -> L13
                boolean r7 = r7.isSuccess()     // Catch: java.lang.Throwable -> L13
                if (r7 == 0) goto L5f
                r2.reload(r3)     // Catch: java.lang.Throwable -> L13
                goto L5f
            L50:
                r5 = r7
                r7 = r6
                r6 = r5
                goto L56
            L54:
                r6 = move-exception
                goto L50
            L56:
                O4.C r0 = new O4.C
                r1 = 5
                r0.<init>(r7, r1)
                C3.C0984b.i(r6, r0)
            L5f:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50459a;

        public d(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f50459a = r1
                return
        }

        @Override // p308oi.a
        public final java.lang.String invoke() {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.f50459a
                java.lang.String r2 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getProfileId$p(r2)
                java.lang.String r0 = "Error trying to fetch Social Profile with profile Id ("
                java.lang.String r1 = "): "
                java.lang.String r2 = F9.j.c(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$getUserProfileRequest$1", f = "SocialProfileViewModel.kt", l = {474, 477}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.k f50461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50462c;

        public e(p079db.k r1, com.apple.android.music.social.viewmodel.SocialProfileViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileViewModel.e> r3) {
                r0 = this;
                r0.f50461b = r1
                r0.f50462c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$e r2 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$e
                db.k r0 = r1.f50461b
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r1.f50462c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$e r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f50460a
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r9.f50462c
                db.k r3 = r9.f50461b
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1d
                if (r1 != r4) goto L15
                p020ai.r.b(r10)
                goto L63
            L15:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1d:
                p020ai.r.b(r10)
                goto L54
            L21:
                p020ai.r.b(r10)
                lb.b r10 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r10 = r10.a()
                boolean r10 = r10.isLoggedIn()
                if (r10 == 0) goto L7c
                long r7 = J3.F.b()
                db.k r10 = p079db.k.USER_PROFILE_MATCH_CHECK
                if (r3 != r10) goto L57
                lb.b r10 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r10 = r10.i()
                com.apple.android.music.storeapi.model.UserProfile r10 = r10.userProfile(r7)
                if (r10 != 0) goto L65
                D1.v.e()
                r9.f50460a = r5
                java.lang.Object r10 = p516zb.q.a(r7, r9)
                if (r10 != r0) goto L54
                goto L62
            L54:
                com.apple.android.music.storeapi.model.UserProfile r10 = (com.apple.android.music.storeapi.model.UserProfile) r10
                goto L65
            L57:
                D1.v.e()
                r9.f50460a = r4
                java.lang.Object r10 = p516zb.q.a(r7, r9)
                if (r10 != r0) goto L63
            L62:
                return r0
            L63:
                com.apple.android.music.storeapi.model.UserProfile r10 = (com.apple.android.music.storeapi.model.UserProfile) r10
            L65:
                Xa.q.a(r10)
                androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                db.j r2 = new db.j
                r2.<init>(r10, r3)
                r0.<init>(r1, r2, r6)
                r9.postValue(r0)
                goto L8f
            L7c:
                androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r10 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                db.j r1 = new db.j
                r1.<init>(r6, r3)
                r10.<init>(r0, r1, r6)
                r9.postValue(r10)
            L8f:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50463a;

        public f(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f50463a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
                if (r1 == 0) goto L19
                com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
                Xh.b r1 = r1.f37788r
                if (r1 == 0) goto L19
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = r0.f50463a
                zh.l r0 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getBackgroundWorkerThread$p(r0)
                Kh.p r0 = r1.i(r0)
                return r0
            L19:
                Kh.i r0 = Kh.i.f11080a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50464a;

        public g(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f50464a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                w6.c r2 = (p452w6.c) r2
                java.lang.String r0 = "cloudServiceEvent"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r1.f50464a
                r1.onCloudServiceUpdate(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$reload$2", f = "SocialProfileViewModel.kt", l = {154, 185, 187}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50469e;

        public h(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileViewModel.h> r3) {
                r0 = this;
                r0.f50468d = r1
                r0.f50469e = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$h r0 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$h
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r2.f50468d
                boolean r2 = r2.f50469e
                r0.<init>(r1, r2, r4)
                r0.f50467c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$h r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f50466b
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r13.f50468d
                java.lang.String r3 = "<this>"
                r4 = 0
                r5 = 3
                r6 = 2
                r7 = 1
                r8 = 0
                if (r1 == 0) goto L3d
                if (r1 == r7) goto L33
                if (r1 == r6) goto L28
                if (r1 != r5) goto L20
                int r0 = r13.f50465a
                java.lang.Object r13 = r13.f50467c
                Nj.G r13 = (Nj.G) r13
                p020ai.r.b(r14)
                goto L152
            L20:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L28:
                int r0 = r13.f50465a
                java.lang.Object r13 = r13.f50467c
                Nj.G r13 = (Nj.G) r13
                p020ai.r.b(r14)
                goto L136
            L33:
                java.lang.Object r1 = r13.f50467c
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r14)     // Catch: java.lang.Exception -> L3b
                goto L8a
            L3b:
                r14 = move-exception
                goto La1
            L3d:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.f50467c
                r1 = r14
                Nj.G r1 = (Nj.G) r1
                kotlin.jvm.internal.l.g(r1, r3)
                androidx.lifecycle.MutableLiveData r14 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_sectionsState$p(r2)
                java.lang.Object r14 = r14.getValue()
                boolean r14 = r14 instanceof ab.g.c
                if (r14 != 0) goto L5d
                androidx.lifecycle.MutableLiveData r14 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_sectionsState$p(r2)
                ab.g$b r9 = ab.g.b.f28962a
                r14.postValue(r9)
            L5d:
                androidx.lifecycle.MutableLiveData r14 = r2.getPageResponse()
                com.apple.android.music.common.T0 r9 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r10 = com.apple.android.music.common.U0.LOADING
                r9.<init>(r10, r8, r8)
                r14.postValue(r9)
                java.lang.String r14 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getProfileId$p(r2)
                if (r14 != 0) goto Ldc
                java.lang.String r14 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getHandle$p(r2)
                if (r14 == 0) goto Ldc
                D1.v.e()     // Catch: java.lang.Exception -> L3b
                java.lang.String r14 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getHandle$p(r2)     // Catch: java.lang.Exception -> L3b
                r13.f50467c = r1     // Catch: java.lang.Exception -> L3b
                r13.f50466b = r7     // Catch: java.lang.Exception -> L3b
                java.lang.Object r14 = Mb.p.c(r14, r7, r13)     // Catch: java.lang.Exception -> L3b
                if (r14 != r0) goto L8a
                goto L14f
            L8a:
                com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse r14 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse) r14     // Catch: java.lang.Exception -> L3b
                java.util.Map r14 = r14.getRelationship()     // Catch: java.lang.Exception -> L3b
                if (r14 == 0) goto L99
                java.lang.String r9 = "socialProfileId"
                java.lang.Object r14 = r14.get(r9)     // Catch: java.lang.Exception -> L3b
                goto L9a
            L99:
                r14 = r8
            L9a:
                boolean r9 = r14 instanceof java.lang.String     // Catch: java.lang.Exception -> L3b
                if (r9 == 0) goto Lae
                java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L3b
                goto Laf
            La1:
                boolean r9 = r14 instanceof java.util.concurrent.CancellationException
                if (r9 != 0) goto Ldb
                F7.v r14 = new F7.v
                r9 = 4
                r14.<init>(r2, r9)
                C3.C0984b.i(r1, r14)
            Lae:
                r14 = r8
            Laf:
                if (r14 != 0) goto Ld7
                K.k1 r13 = new K.k1
                r14 = 7
                r13.<init>(r2, r14)
                C3.C0984b.i(r1, r13)
                androidx.lifecycle.MutableLiveData r13 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_sectionsState$p(r2)
                ab.g$a r14 = new ab.g$a
                r14.<init>()
                r13.postValue(r14)
                androidx.lifecycle.MutableLiveData r13 = r2.getPageResponse()
                com.apple.android.music.common.T0 r14 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r14.<init>(r0, r8, r8)
                r13.postValue(r14)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            Ld7:
                com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$setProfileId$p(r2, r14)
                goto Ldc
            Ldb:
                throw r14
            Ldc:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r14 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r14 = r14.getMediaApi()
                java.util.Locale r9 = java.util.Locale.getDefault()
                java.lang.String r9 = r9.toLanguageTag()
                boolean r10 = A.b.g()
                if (r10 == 0) goto L107
                long r10 = J3.F.b()
                lb.b r12 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r12 = r12.i()
                com.apple.android.music.storeapi.model.UserProfile r10 = r12.userProfile(r10)
                if (r10 == 0) goto L107
                java.lang.String r10 = r10.getSocialProfileId()
                goto L108
            L107:
                r10 = r8
            L108:
                java.lang.String r11 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getProfileId$p(r2)
                if (r11 == 0) goto L11d
                if (r10 == 0) goto L11b
                java.lang.String r11 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getProfileId$p(r2)
                boolean r10 = kotlin.jvm.internal.l.c(r11, r10)
                if (r10 == 0) goto L11b
                goto L11d
            L11b:
                r10 = r4
                goto L11e
            L11d:
                r10 = r7
            L11e:
                kotlin.jvm.internal.l.g(r1, r3)
                if (r10 == 0) goto L139
                Xa.q r14 = Xa.q.f26161a
                r13.f50467c = r1
                r13.f50465a = r10
                r13.f50466b = r6
                boolean r3 = r13.f50469e
                java.io.Serializable r14 = r14.b(r3, r13)
                if (r14 != r0) goto L134
                goto L14f
            L134:
                r13 = r1
                r0 = r10
            L136:
                com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
                goto L164
            L139:
                java.lang.String r3 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getProfileId$p(r2)
                kotlin.jvm.internal.l.d(r3)
                kotlin.jvm.internal.l.d(r9)
                r13.f50467c = r1
                r13.f50465a = r10
                r13.f50466b = r5
                java.lang.Object r14 = r14.u(r3, r9, r13)
                if (r14 != r0) goto L150
            L14f:
                return r0
            L150:
                r13 = r1
                r0 = r10
            L152:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
                if (r14 == 0) goto L163
                com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r14.getData()
                if (r14 == 0) goto L163
                java.lang.Object r14 = p042bi.n.S(r14)
                com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
                goto L164
            L163:
                r14 = r8
            L164:
                if (r14 != 0) goto L18c
                Sa.d r14 = new Sa.d
                r0 = 5
                r14.<init>(r0)
                C3.C0984b.i(r13, r14)
                androidx.lifecycle.MutableLiveData r13 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_sectionsState$p(r2)
                ab.g$a r14 = new ab.g$a
                r14.<init>()
                r13.postValue(r14)
                androidx.lifecycle.MutableLiveData r13 = r2.getPageResponse()
                com.apple.android.music.common.T0 r14 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r14.<init>(r0, r8, r8)
                r13.postValue(r14)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            L18c:
                if (r0 == 0) goto L18f
                r4 = r7
            L18f:
                com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$buildSectionsFromEntity(r2, r14, r4)
                androidx.lifecycle.MutableLiveData r13 = r2.getPageResponse()
                com.apple.android.music.common.T0 r14 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
                r14.<init>(r0, r8, r8)
                r13.postValue(r14)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50470a;

        public i(com.apple.android.music.social.viewmodel.SocialProfileViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50470a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$d r3 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$d
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.f50470a
                r3.<init>(r2)
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r2 = r2.getPageResponse()
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$a r0 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.Companion
                boolean r0 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.a.a(r0, r4)
                if (r0 == 0) goto L1b
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L1d
            L1b:
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
            L1d:
                r1 = 0
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50471a;

        public j(com.apple.android.music.social.viewmodel.SocialProfileViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50471a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$n r3 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$n
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.f50471a
                r3.<init>(r2)
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$a r0 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.Companion
                boolean r0 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.a.a(r0, r4)
                if (r0 == 0) goto L1b
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L1d
            L1b:
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
            L1d:
                r1 = 0
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$toggleFollow$1", f = "SocialProfileViewModel.kt", l = {365, 366, 369}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.SocialProfileStatus f50474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50476e;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f50477a = null;

            static {
                    com.apple.android.music.model.SocialProfileStatus[] r0 = com.apple.android.music.model.SocialProfileStatus.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.social.viewmodel.SocialProfileViewModel.k.a.f50477a = r0
                    return
            }
        }

        public k(com.apple.android.music.model.SocialProfileStatus r1, java.lang.String r2, com.apple.android.music.social.viewmodel.SocialProfileViewModel r3, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileViewModel.k> r4) {
                r0 = this;
                r0.f50474c = r1
                r0.f50475d = r2
                r0.f50476e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$k r0 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$k
                java.lang.String r1 = r3.f50475d
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r3.f50476e
                com.apple.android.music.model.SocialProfileStatus r3 = r3.f50474c
                r0.<init>(r3, r1, r2, r5)
                r0.f50473b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$k r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f50472a
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L30
                if (r1 == r4) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r7.f50473b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> Lb4
                goto L68
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                java.lang.Object r0 = r7.f50473b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> Lb4
                goto L7a
            L27:
                java.lang.Object r0 = r7.f50473b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> Lb4
                goto L90
            L30:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f50473b
                Nj.G r8 = (Nj.G) r8
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L53
                w9.a r1 = r1.getMediaApi()     // Catch: java.lang.Exception -> L53
                com.apple.android.music.model.SocialProfileStatus r5 = r7.f50474c     // Catch: java.lang.Exception -> L53
                int[] r6 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.k.a.f50477a     // Catch: java.lang.Exception -> L53
                int r5 = r5.ordinal()     // Catch: java.lang.Exception -> L53
                r5 = r6[r5]     // Catch: java.lang.Exception -> L53
                if (r5 == r4) goto L7d
                if (r5 == r3) goto L7d
                if (r5 == r2) goto L6b
                r3 = 4
                if (r5 == r3) goto L55
                kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L53
                return r7
            L53:
                r0 = r8
                goto Lb4
            L55:
                java.lang.String r3 = r7.f50475d     // Catch: java.lang.Exception -> L53
                java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.Exception -> L53
                r7.f50473b = r8     // Catch: java.lang.Exception -> L53
                r7.f50472a = r2     // Catch: java.lang.Exception -> L53
                java.lang.Object r1 = r1.a0(r3, r7)     // Catch: java.lang.Exception -> L53
                if (r1 != r0) goto L66
                goto L8d
            L66:
                r0 = r8
                r8 = r1
            L68:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8     // Catch: java.lang.Exception -> Lb4
                goto L92
            L6b:
                java.lang.String r2 = r7.f50475d     // Catch: java.lang.Exception -> L53
                r7.f50473b = r8     // Catch: java.lang.Exception -> L53
                r7.f50472a = r3     // Catch: java.lang.Exception -> L53
                java.lang.Object r1 = r1.p0(r2, r7)     // Catch: java.lang.Exception -> L53
                if (r1 != r0) goto L78
                goto L8d
            L78:
                r0 = r8
                r8 = r1
            L7a:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8     // Catch: java.lang.Exception -> Lb4
                goto L92
            L7d:
                java.lang.String r2 = r7.f50475d     // Catch: java.lang.Exception -> L53
                java.util.List r2 = Bd.c.l(r2)     // Catch: java.lang.Exception -> L53
                r7.f50473b = r8     // Catch: java.lang.Exception -> L53
                r7.f50472a = r4     // Catch: java.lang.Exception -> L53
                java.lang.Object r1 = r1.c0(r2, r7)     // Catch: java.lang.Exception -> L53
                if (r1 != r0) goto L8e
            L8d:
                return r0
            L8e:
                r0 = r8
                r8 = r1
            L90:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8     // Catch: java.lang.Exception -> Lb4
            L92:
                boolean r1 = O2.j.i(r8)     // Catch: java.lang.Exception -> Lb4
                if (r1 != 0) goto La7
                java.lang.String r1 = r7.f50475d     // Catch: java.lang.Exception -> Lb4
                com.apple.android.music.model.SocialProfileStatus r2 = r7.f50474c     // Catch: java.lang.Exception -> Lb4
                db.i r3 = new db.i     // Catch: java.lang.Exception -> Lb4
                r3.<init>(r1, r2, r8)     // Catch: java.lang.Exception -> Lb4
                C3.C0984b.i(r0, r3)     // Catch: java.lang.Exception -> Lb4
                kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lb4
                return r7
            La7:
                Xa.q r8 = Xa.q.f26161a     // Catch: java.lang.Exception -> Lb4
                r8.getClass()     // Catch: java.lang.Exception -> Lb4
                Xa.q.f26167g = r4     // Catch: java.lang.Exception -> Lb4
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r8 = r7.f50476e     // Catch: java.lang.Exception -> Lb4
                r8.reload(r4)     // Catch: java.lang.Exception -> Lb4
                goto Lc0
            Lb4:
                java.lang.String r7 = r7.f50475d
                Aa.f r8 = new Aa.f
                r1 = 11
                r8.<init>(r7, r1)
                C3.C0984b.i(r0, r8)
            Lc0:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$unblockProfile$1", f = "SocialProfileViewModel.kt", l = {402}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50481d;

        public l(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f50480c = r2
                r0.f50481d = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$l r0 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$l
                java.lang.String r1 = r2.f50480c
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.f50481d
                r0.<init>(r2, r1, r4)
                r0.f50479b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$l r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f50478a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r4.f50479b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L46
                goto L38
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f50479b
                Nj.G r5 = (Nj.G) r5
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L45
                w9.a r1 = r1.getMediaApi()     // Catch: java.lang.Exception -> L45
                java.lang.String r3 = r4.f50480c     // Catch: java.lang.Exception -> L45
                java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.Exception -> L45
                r4.f50479b = r5     // Catch: java.lang.Exception -> L45
                r4.f50478a = r2     // Catch: java.lang.Exception -> L45
                java.lang.Object r1 = r1.O(r3, r4)     // Catch: java.lang.Exception -> L45
                if (r1 != r0) goto L37
                return r0
            L37:
                r0 = r5
            L38:
                Xa.q r5 = Xa.q.f26161a     // Catch: java.lang.Exception -> L46
                r5.getClass()     // Catch: java.lang.Exception -> L46
                Xa.q.f26167g = r2     // Catch: java.lang.Exception -> L46
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r5 = r4.f50481d     // Catch: java.lang.Exception -> L46
                r5.reload(r2)     // Catch: java.lang.Exception -> L46
                goto L52
            L45:
                r0 = r5
            L46:
                java.lang.String r4 = r4.f50480c
                Ba.A r5 = new Ba.A
                r1 = 8
                r5.<init>(r4, r1)
                C3.C0984b.i(r0, r5)
            L52:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$updateFollowStatus$1", f = "SocialProfileViewModel.kt", l = {329}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50485d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T, R> implements Dh.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50486a;

            public a(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f50486a = r1
                    return
            }

            @Override // Dh.g
            /* JADX INFO: renamed from: apply */
            public final java.lang.Object mo3apply(java.lang.Object r2) {
                    r1 = this;
                    com.apple.android.music.model.RecommendedFriendsResponse r2 = (com.apple.android.music.model.RecommendedFriendsResponse) r2
                    java.lang.String r0 = "response"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.model.PageModule r0 = r2.getRootPageModule()
                    com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r1.f50486a
                    java.util.List r1 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getSocialNetworks$p(r1)
                    Xa.c.a(r0, r1)
                    return r2
            }
        }

        public m(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileViewModel.m> r3) {
                r0 = this;
                r0.f50484c = r1
                r0.f50485d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$m r0 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$m
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = r2.f50484c
                java.lang.String r2 = r2.f50485d
                r0.<init>(r1, r2, r4)
                r0.f50483b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$m r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f50482a
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r6.f50484c
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 != r3) goto L15
                java.lang.Object r6 = r6.f50483b
                Nj.G r6 = (Nj.G) r6
                p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L13
                goto L4e
            L13:
                r7 = move-exception
                goto L69
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f50483b
                Nj.G r7 = (Nj.G) r7
                Xa.c r1 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getSocialHelper$p(r2)     // Catch: java.lang.Throwable -> L67
                java.lang.String r4 = r6.f50485d     // Catch: java.lang.Throwable -> L67
                r1.getClass()     // Catch: java.lang.Throwable -> L67
                kb.u r1 = new kb.u     // Catch: java.lang.Throwable -> L67
                r1.<init>(r4)     // Catch: java.lang.Throwable -> L67
                Mh.a r4 = new Mh.a     // Catch: java.lang.Throwable -> L67
                r4.<init>(r1)     // Catch: java.lang.Throwable -> L67
                com.apple.android.music.social.viewmodel.SocialProfileViewModel$m$a r1 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$m$a     // Catch: java.lang.Throwable -> L67
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L67
                Mh.l r1 = r4.h(r1)     // Catch: java.lang.Throwable -> L67
                r6.f50483b = r7     // Catch: java.lang.Throwable -> L67
                r6.f50482a = r3     // Catch: java.lang.Throwable -> L67
                java.lang.Object r6 = B3.h.g(r1, r6)     // Catch: java.lang.Throwable -> L67
                if (r6 != r0) goto L4b
                return r0
            L4b:
                r5 = r7
                r7 = r6
                r6 = r5
            L4e:
                java.lang.String r0 = "await(...)"
                kotlin.jvm.internal.l.f(r7, r0)     // Catch: java.lang.Throwable -> L13
                com.apple.android.music.model.RecommendedFriendsResponse r7 = (com.apple.android.music.model.RecommendedFriendsResponse) r7     // Catch: java.lang.Throwable -> L13
                com.apple.android.music.model.PageModule r0 = r7.getRootPageModule()     // Catch: java.lang.Throwable -> L13
                int r0 = r0.getItemCount()     // Catch: java.lang.Throwable -> L13
                if (r0 == 0) goto L72
                com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$setRecommendedFriendsResponse$p(r2, r7)     // Catch: java.lang.Throwable -> L13
                goto L72
            L63:
                r5 = r7
                r7 = r6
                r6 = r5
                goto L69
            L67:
                r6 = move-exception
                goto L63
            L69:
                G5.d r0 = new G5.d
                r1 = 6
                r0.<init>(r7, r1)
                C3.C0984b.i(r6, r0)
            L72:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileViewModel f50487a;

        public n(com.apple.android.music.social.viewmodel.SocialProfileViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f50487a = r1
                return
        }

        @Override // p308oi.a
        public final java.lang.String invoke() {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.f50487a
                java.lang.String r2 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getProfileId$p(r2)
                java.lang.String r0 = "Error trying to fetch User Profile with profile Id ("
                java.lang.String r1 = "): "
                java.lang.String r2 = F9.j.c(r0, r2, r1)
                return r2
        }
    }

    static {
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$a
            r0.<init>()
            com.apple.android.music.social.viewmodel.SocialProfileViewModel.Companion = r0
            return
    }

    public SocialProfileViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r2) {
            r1 = this;
            java.lang.String r0 = "metricsPageRenderEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            Xa.c r2 = new Xa.c
            r2.<init>()
            r1.socialHelper = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._pageTitle = r2
            Oh.o r2 = Wh.a.f25060a
            java.lang.String r0 = "single(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r1.backgroundWorkerThread = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._userProfile = r2
            r1.userProfileLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._sectionsState = r2
            r1.sectionsState = r2
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$i r2 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$i
            r2.<init>(r1)
            r1.errorHandler = r2
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$j r2 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$j
            r2.<init>(r1)
            r1.userProfileErrorHandler = r2
            return
    }

    public static final /* synthetic */ void access$buildSectionsFromEntity(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2) {
            r0.buildSectionsFromEntity(r1, r2)
            return
    }

    public static final /* synthetic */ p522zh.l access$getBackgroundWorkerThread$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0) {
            zh.l r0 = r0.backgroundWorkerThread
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getHandle$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0) {
            java.lang.String r0 = r0.handle
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getProfileId$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0) {
            java.lang.String r0 = r0.profileId
            return r0
    }

    public static final /* synthetic */ Xa.c access$getSocialHelper$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0) {
            Xa.c r0 = r0.socialHelper
            return r0
    }

    public static final /* synthetic */ java.util.List access$getSocialNetworks$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0) {
            java.util.List<? extends com.apple.android.music.model.SocialNetwork> r0 = r0.socialNetworks
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_sectionsState$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0) {
            androidx.lifecycle.MutableLiveData<ab.g> r0 = r0._sectionsState
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_userProfile$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<db.j>> r0 = r0._userProfile
            return r0
    }

    public static final /* synthetic */ void access$setProfileId$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0, java.lang.String r1) {
            r0.profileId = r1
            return
    }

    public static final /* synthetic */ void access$setRecommendedFriendsResponse$p(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0, com.apple.android.music.model.RecommendedFriendsResponse r1) {
            r0.recommendedFriendsResponse = r1
            return
    }

    private final void buildSectionsFromEntity(com.apple.android.music.mediaapi.models.MediaEntity r14, boolean r15) {
            r13 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r14.getAttributes()
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r2 = r0.getUrl()
            goto Ld
        Lc:
            r2 = r1
        Ld:
            r13.profileShareUrl = r2
            java.lang.String r2 = ""
            if (r15 == 0) goto L17
            com.apple.android.music.model.SocialProfileStatus r15 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
        L15:
            r8 = r15
            goto L28
        L17:
            if (r0 == 0) goto L1f
            java.lang.String r15 = r0.getFollowState()
            if (r15 != 0) goto L20
        L1f:
            r15 = r2
        L20:
            com.apple.android.music.model.SocialProfileStatus r15 = com.apple.android.music.model.SocialProfileStatus.fromString(r15)     // Catch: java.lang.Exception -> L25
            goto L15
        L25:
            com.apple.android.music.model.SocialProfileStatus r15 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            goto L15
        L28:
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            ab.f$c r11 = new ab.f$c
            ab.c r3 = new ab.c
            java.lang.String r4 = r14.getId()
            if (r4 != 0) goto L38
            r4 = r2
        L38:
            java.lang.String r5 = r14.getTitle()
            if (r5 != 0) goto L3f
            r5 = r2
        L3f:
            if (r0 == 0) goto L47
            java.lang.String r2 = r0.getHandle()
            r6 = r2
            goto L48
        L47:
            r6 = r1
        L48:
            java.lang.String r7 = r14.getImageUrl()
            kotlin.jvm.internal.l.d(r8)
            r2 = 0
            if (r0 == 0) goto L5d
            java.lang.Integer r9 = r0.getPendingFollowersCount()
            if (r9 == 0) goto L5d
            int r9 = r9.intValue()
            goto L5e
        L5d:
            r9 = r2
        L5e:
            if (r0 == 0) goto L6b
            java.lang.Boolean r10 = r0.isPrivate()
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r10 = kotlin.jvm.internal.l.c(r10, r12)
            goto L6c
        L6b:
            r10 = r2
        L6c:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11.<init>(r3)
            r15.add(r11)
            if (r0 == 0) goto L82
            java.lang.Integer r3 = r0.getPendingFollowersCount()
            if (r3 == 0) goto L82
            int r3 = r3.intValue()
            goto L83
        L82:
            r3 = r2
        L83:
            if (r3 <= 0) goto L8d
            ab.f$d r4 = new ab.f$d
            r4.<init>(r3)
            r15.add(r4)
        L8d:
            java.util.Map r3 = r14.getRelationships()
            java.lang.String r4 = "getString(...)"
            if (r3 == 0) goto Lc7
            java.lang.String r5 = "listening-to"
            java.lang.Object r3 = r3.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto Lc7
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto Lc7
            int r5 = r3.length
            if (r5 != 0) goto La9
            r3 = r1
        La9:
            if (r3 == 0) goto Lc7
            ab.f$a r5 = new ab.f$a
            android.content.res.Resources r6 = r13.getResources()
            r7 = 2132019867(0x7f140a9b, float:1.967808E38)
            java.lang.String r6 = r6.getString(r7)
            kotlin.jvm.internal.l.f(r6, r4)
            java.util.List r3 = p042bi.n.m0(r3)
            java.lang.String r7 = "USER_ENGAGEMENT"
            r5.<init>(r6, r7, r3)
            r15.add(r5)
        Lc7:
            java.util.Map r3 = r14.getRelationships()
            if (r3 == 0) goto Lff
            java.lang.String r5 = "shared-playlists"
            java.lang.Object r3 = r3.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto Lff
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto Lff
            int r5 = r3.length
            if (r5 != 0) goto Le1
            r3 = r1
        Le1:
            if (r3 == 0) goto Lff
            ab.f$a r5 = new ab.f$a
            android.content.res.Resources r6 = r13.getResources()
            r7 = 2132019883(0x7f140aab, float:1.9678113E38)
            java.lang.String r6 = r6.getString(r7)
            kotlin.jvm.internal.l.f(r6, r4)
            java.util.List r3 = p042bi.n.m0(r3)
            java.lang.String r7 = "USER_PLAYLISTS"
            r5.<init>(r6, r7, r3)
            r15.add(r5)
        Lff:
            java.util.Map r3 = r14.getRelationships()
            if (r3 == 0) goto L152
            java.lang.String r5 = "followers"
            java.lang.Object r3 = r3.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L152
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L152
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r3.length
            r7 = r2
        L11c:
            if (r7 >= r6) goto L12c
            r9 = r3[r7]
            boolean r10 = P0.o.l(r9)
            if (r10 == 0) goto L129
            r5.add(r9)
        L129:
            int r7 = r7 + 1
            goto L11c
        L12c:
            boolean r3 = r5.isEmpty()
            if (r3 != 0) goto L133
            goto L134
        L133:
            r5 = r1
        L134:
            if (r5 == 0) goto L152
            ab.f$e r3 = new ab.f$e
            android.content.res.Resources r6 = r13.getResources()
            r7 = 2132019862(0x7f140a96, float:1.967807E38)
            java.lang.String r6 = r6.getString(r7)
            kotlin.jvm.internal.l.f(r6, r4)
            java.util.List r5 = p042bi.v.M0(r5)
            java.lang.String r7 = "USER_FOLLOWERS"
            r3.<init>(r6, r7, r5)
            r15.add(r3)
        L152:
            java.util.Map r14 = r14.getRelationships()
            if (r14 == 0) goto L1a4
            java.lang.String r3 = "followees"
            java.lang.Object r14 = r14.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r14 = (com.apple.android.music.mediaapi.models.internals.Relationship) r14
            if (r14 == 0) goto L1a4
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r14.getEntities()
            if (r14 == 0) goto L1a4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r5 = r14.length
            r6 = r2
        L16f:
            if (r6 >= r5) goto L17f
            r7 = r14[r6]
            boolean r9 = P0.o.l(r7)
            if (r9 == 0) goto L17c
            r3.add(r7)
        L17c:
            int r6 = r6 + 1
            goto L16f
        L17f:
            boolean r14 = r3.isEmpty()
            if (r14 != 0) goto L186
            r1 = r3
        L186:
            if (r1 == 0) goto L1a4
            ab.f$e r14 = new ab.f$e
            android.content.res.Resources r3 = r13.getResources()
            r5 = 2132019863(0x7f140a97, float:1.9678073E38)
            java.lang.String r3 = r3.getString(r5)
            kotlin.jvm.internal.l.f(r3, r4)
            java.util.List r1 = p042bi.v.M0(r1)
            java.lang.String r4 = "USER_FOLLOWEES"
            r14.<init>(r3, r4, r1)
            r15.add(r14)
        L1a4:
            com.apple.android.music.model.SocialProfileStatus r14 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            if (r8 != r14) goto L1ad
            ab.f$b r14 = ab.f.b.f28954a
            r15.add(r14)
        L1ad:
            boolean r14 = r15.isEmpty()
            if (r14 == 0) goto L1b5
        L1b3:
            r14 = r2
            goto L1ce
        L1b5:
            java.util.Iterator r14 = r15.iterator()
        L1b9:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto L1b3
            java.lang.Object r1 = r14.next()
            ab.f r1 = (p013ab.f) r1
            boolean r3 = r1 instanceof ab.f.a
            if (r3 != 0) goto L1cd
            boolean r1 = r1 instanceof ab.f.e
            if (r1 == 0) goto L1b9
        L1cd:
            r14 = 1
        L1ce:
            if (r0 == 0) goto L1db
            java.lang.Boolean r1 = r0.isPrivate()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            goto L1dc
        L1db:
            r1 = r2
        L1dc:
            if (r1 == 0) goto L1e9
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            if (r8 == r1) goto L1e9
            if (r14 != 0) goto L1e9
            ab.f$f r14 = p013ab.f.C0334f.f28961a
            r15.add(r14)
        L1e9:
            r13.profileFollowState = r8
            db.e r14 = new db.e
            if (r0 == 0) goto L1fa
            java.lang.Boolean r1 = r0.isVerified()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            goto L1fb
        L1fa:
            r1 = r2
        L1fb:
            if (r0 == 0) goto L207
            java.lang.Boolean r0 = r0.isPrivate()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
        L207:
            r14.<init>(r8, r1, r2)
            r13.profileMetrics = r14
            androidx.lifecycle.MutableLiveData<ab.g> r13 = r13._sectionsState
            ab.g$c r14 = new ab.g$c
            r14.<init>(r15)
            r13.postValue(r14)
            return
    }

    private final void linkItems(com.apple.android.music.model.PageModule r4, java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r5) {
            r3 = this;
            java.util.List r0 = r4.getContentIds()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r5 == 0) goto L28
            java.lang.Object r2 = r5.get(r2)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            goto L29
        L28:
            r2 = 0
        L29:
            if (r2 == 0) goto L13
            r1.add(r2)
            goto L13
        L2f:
            r4.setContentItems(r1)
            java.util.List r4 = r4.getChildren()
            java.lang.String r0 = "getChildren(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L41:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r4.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            kotlin.jvm.internal.l.d(r0)
            r3.linkItems(r0, r5)
            goto L41
        L54:
            return
    }

    public static /* synthetic */ void reload$default(com.apple.android.music.social.viewmodel.SocialProfileViewModel r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.reload(r1)
            return
    }

    private static final java.lang.String reload$lambda$4(boolean r4, com.apple.android.music.social.viewmodel.SocialProfileViewModel r5) {
            java.lang.String r0 = r5.profileId
            java.lang.String r1 = r5.handle
            com.apple.android.music.model.SocialProfileStatus r5 = r5.profileFollowState
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "reload() called: forceReload="
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = " profileId="
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = " handle="
            r2.append(r4)
            r2.append(r1)
            java.lang.String r4 = " profileFollowState="
            r2.append(r4)
            r2.append(r5)
            java.lang.String r4 = r2.toString()
            return r4
    }

    public final void blockProfile() {
            r5 = this;
            java.lang.String r0 = r5.profileId
            if (r0 != 0) goto L5
            return
        L5:
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$b r3 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$b
            r4 = 0
            r3.<init>(r5, r0, r4)
            r5 = 2
            Nj.C1699g.c(r1, r2, r4, r3, r5)
            return
    }

    public final void changePrivacyStatus(com.apple.android.music.model.SocialProfileAdditionalSettings r5) {
            r4 = this;
            java.lang.String r0 = "enableListeningTo"
            kotlin.jvm.internal.l.g(r5, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$c r2 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$c
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final java.util.List<com.apple.android.music.model.CollectionItemView> getLinkedEntities() {
            r0 = this;
            java.util.List<? extends com.apple.android.music.model.CollectionItemView> r0 = r0.linkedEntities
            return r0
    }

    public final com.apple.android.music.model.PageModule getPageModule() {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.pageModule
            return r0
    }

    public final java.lang.String getPageTitle() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0._pageTitle
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final androidx.lifecycle.H<java.lang.String> getPageTitleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0._pageTitle
            return r0
    }

    public final com.apple.android.music.model.SocialProfileStatus getProfileFollowState() {
            r0 = this;
            com.apple.android.music.model.SocialProfileStatus r0 = r0.profileFollowState
            return r0
    }

    public final java.lang.String getProfileId() {
            r0 = this;
            java.lang.String r0 = r0.profileId
            return r0
    }

    public final p079db.e getProfileMetrics() {
            r0 = this;
            db.e r0 = r0.profileMetrics
            return r0
    }

    public final java.lang.String getProfileShareUrl() {
            r0 = this;
            java.lang.String r0 = r0.profileShareUrl
            return r0
    }

    public final androidx.lifecycle.H<p013ab.g> getSectionsState() {
            r0 = this;
            androidx.lifecycle.H<ab.g> r0 = r0.sectionsState
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<p079db.j>> getUserProfileLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.common.T0<db.j>> r0 = r0.userProfileLiveData
            return r0
    }

    public final void getUserProfileRequest(p079db.k r5) {
            r4 = this;
            java.lang.String r0 = "userProfileRequestType"
            kotlin.jvm.internal.l.g(r5, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.userProfileErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$e r2 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$e
            r3 = 0
            r2.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void init(android.os.Bundle r4) {
            r3 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "username"
            java.lang.String r0 = r4.getString(r0)
            r1 = 0
            if (r0 == 0) goto L15
            boolean r2 = Gj.A.Q(r0)
            if (r2 != 0) goto L15
            goto L16
        L15:
            r0 = r1
        L16:
            r3.handle = r0
            java.lang.String r0 = "key_profile_id"
            java.lang.String r0 = r4.getString(r0)
            if (r0 == 0) goto L23
            r3.profileId = r0
            goto L2d
        L23:
            java.lang.String r0 = "url"
            java.lang.String r0 = r4.getString(r0)
            if (r0 == 0) goto L2d
            r3.url = r0
        L2d:
            java.lang.String r0 = "titleOfPage"
            java.lang.String r4 = r4.getString(r0)
            r3.setPageTitle(r4)
            return
    }

    public final boolean isSelfProfile() {
            r1 = this;
            com.apple.android.music.model.SocialProfileStatus r1 = r1.profileFollowState
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final void onCloudServiceUpdate(p452w6.c r2) {
            r1 = this;
            java.lang.String r0 = "cloudServiceEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            w6.c$a r2 = r2.f80338a
            w6.c$a r0 = w6.c.a.REVISION_NUMBER_UPDATE
            if (r2 != r0) goto L15
            boolean r2 = r1.isSelfProfile()
            if (r2 == 0) goto L15
            r2 = 1
            r1.reload(r2)
        L15:
            return
    }

    public final void onStart() {
            r3 = this;
            Ah.b r0 = r3.cloudEventDisposable
            if (r0 == 0) goto Ld
            boolean r0 = r0.e()
            r1 = 1
            if (r0 != r1) goto Lc
            goto Ld
        Lc:
            return
        Ld:
            Xh.c r0 = com.apple.android.medialibrary.library.a.f37767F
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$f r1 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$f
            r1.<init>(r3)
            r2 = 2147483647(0x7fffffff, float:NaN)
            zh.i r0 = r0.g(r1, r2)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$g r1 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$g
            r1.<init>(r3)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r0 = r0.j(r1, r2)
            r3.cloudEventDisposable = r0
            Ah.a r3 = r3.getCompositeDisposable()
            r3.c(r0)
            return
    }

    public final void onStop() {
            r1 = this;
            Ah.b r0 = r1.cloudEventDisposable
            if (r0 == 0) goto L7
            r0.dispose()
        L7:
            r0 = 0
            r1.cloudEventDisposable = r0
            Ah.a r1 = r1.getCompositeDisposable()
            r1.d()
            return
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void reload() {
            r1 = this;
            r0 = 0
            r1.reload(r0)
            return
    }

    public final void reload(boolean r5) {
            r4 = this;
            Nj.r0 r0 = r4.reloadJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r4.reloadJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D r3 = r4.errorHandler
            ei.e r2 = r2.plus(r3)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$h r3 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$h
            r3.<init>(r4, r5, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r2, r1, r3, r5)
            r4.reloadJob = r5
            return
    }

    public final void setPageTitle(java.lang.String r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0._pageTitle
            if (r1 != 0) goto L6
            java.lang.String r1 = ""
        L6:
            r0.setValue(r1)
            return
    }

    public final void setProfileFollowState(com.apple.android.music.model.SocialProfileStatus r1) {
            r0 = this;
            r0.profileFollowState = r1
            return
    }

    public final void setProfileId(java.lang.String r1) {
            r0 = this;
            r0.profileId = r1
            return
    }

    public final void toggleFollow() {
            r6 = this;
            java.lang.String r0 = r6.profileId
            if (r0 != 0) goto L5
            goto L9
        L5:
            com.apple.android.music.model.SocialProfileStatus r1 = r6.profileFollowState
            if (r1 != 0) goto La
        L9:
            return
        La:
            u3.a r2 = androidx.lifecycle.c0.a(r6)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$k r4 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$k
            r5 = 0
            r4.<init>(r1, r0, r6, r5)
            r6 = 2
            Nj.C1699g.c(r2, r3, r5, r4, r6)
            return
    }

    public final void unblockProfile() {
            r5 = this;
            java.lang.String r0 = r5.profileId
            if (r0 != 0) goto L5
            return
        L5:
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$l r3 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$l
            r4 = 0
            r3.<init>(r5, r0, r4)
            r5 = 2
            Nj.C1699g.c(r1, r2, r4, r3, r5)
            return
    }

    public final void updateFollowStatus(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "followedProfileId"
            kotlin.jvm.internal.l.g(r5, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.social.viewmodel.SocialProfileViewModel$m r2 = new com.apple.android.music.social.viewmodel.SocialProfileViewModel$m
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }
}
