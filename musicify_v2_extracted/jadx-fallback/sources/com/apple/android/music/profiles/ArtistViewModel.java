package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001WB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020'2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010)J\u001f\u0010/\u001a\u00020'2\u0006\u0010.\u001a\u00020-2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00103\u001a\u00020'2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u001e¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u00106J)\u0010=\u001a\u00020<2\u0006\u00107\u001a\u00020-2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020'H\u0014¢\u0006\u0004\bB\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000e0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010FR \u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR \u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010IR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006X"}, d2 = {"Lcom/apple/android/music/profiles/ArtistViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "profileRequestType", "", "", "getQueryParams", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getQueryEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "requestProfileType", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "getQueryCmd", "LNj/D;", "getErrorHandler", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)LNj/D;", "getArtistID", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM6/d;", "itemInfo", "", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaEntity", "queryCmdForArtistDetailPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "libraryArtistEntity", "", "mergeFavoriteAttributes", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "getArtistInFavorites", "Landroidx/lifecycle/C;", "lifecycle", "setArtistInFavorites", "(Landroidx/lifecycle/C;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "keyName", "isEnabled", "enableNewMusicNotifications", "(Ljava/lang/String;Z)V", "getPlayActivityFeatureName", "()Ljava/lang/String;", "viewLifecycleOwner", "Landroid/content/Context;", "context", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "getEpoxyController", "(Landroidx/lifecycle/C;Landroid/content/Context;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "onCleared", "()V", "", "views", "Ljava/util/List;", "addedSongsLimitedViews", "artistParams", "Ljava/util/Map;", "addedSongsArtistParams", "defaultPlayableContentParams", "LNj/r0;", "artistPageRequestJob", "LNj/r0;", "isArtistFavoriteJob", "setFavoriteJob", "LAh/b;", "dispose", "LAh/b;", "artistDefaultPlayableErrorHandler", "LNj/D;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistViewModel extends com.apple.android.music.profiles.GenericProfileViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.profiles.ArtistViewModel.a Companion = null;
    private static final java.lang.String TAG = "ArtistViewModel";
    private final java.util.Map<java.lang.String, java.lang.String> addedSongsArtistParams;
    private final java.util.List<java.lang.String> addedSongsLimitedViews;
    private final Nj.D artistDefaultPlayableErrorHandler;
    private Nj.InterfaceC1721r0 artistPageRequestJob;
    private final java.util.Map<java.lang.String, java.lang.String> artistParams;
    private final java.util.Map<java.lang.String, java.lang.String> defaultPlayableContentParams;
    private Ah.b dispose;
    private Nj.InterfaceC1721r0 isArtistFavoriteJob;
    private Nj.InterfaceC1721r0 setFavoriteJob;
    private final java.util.List<java.lang.String> views;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47521a = null;

        static {
                com.apple.android.music.profiles.GenericProfileViewModel$a[] r0 = com.apple.android.music.profiles.GenericProfileViewModel.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.profiles.GenericProfileViewModel$a r1 = com.apple.android.music.profiles.GenericProfileViewModel.a.GENERIC_PROFILE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.profiles.GenericProfileViewModel$a r1 = com.apple.android.music.profiles.GenericProfileViewModel.a.PLAYABLE_DEFAULT_CONTENT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.profiles.GenericProfileViewModel$a r1 = com.apple.android.music.profiles.GenericProfileViewModel.a.SIMPLIFIED_RESPONSE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.profiles.ArtistViewModel.b.f47521a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f47522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f47523b;

        public c(java.lang.String r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f47522a = r1
                r0.f47523b = r2
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                com.apple.android.music.model.BaseResponse r2 = (com.apple.android.music.model.BaseResponse) r2
                java.lang.String r0 = "response"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r2 = r2.isSuccess()
                if (r2 == 0) goto L14
                java.lang.String r2 = r1.f47522a
                boolean r1 = r1.f47523b
                com.apple.android.music.pushnotifications.PushNotificationsHandler.setNotificationChannel(r2, r1)
            L14:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47524a;

        public d(com.apple.android.music.profiles.ArtistViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f47524a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.String r0 = "throwable"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.profiles.ArtistViewModel.access$getTAG$cp()
                r2.getMessage()
                com.apple.android.music.profiles.ArtistViewModel r1 = r1.f47524a
                androidx.lifecycle.MutableLiveData r1 = r1.getPushNotificationEnablerError()
                r1.postValue(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel", f = "ArtistViewModel.kt", l = {233}, m = "getArtistID")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f47527c;

        public e(com.apple.android.music.profiles.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.ArtistViewModel.e> r2) {
                r0 = this;
                r0.f47526b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f47525a = r2
                int r2 = r1.f47527c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f47527c = r2
                com.apple.android.music.profiles.ArtistViewModel r2 = r1.f47526b
                java.lang.Object r1 = com.apple.android.music.profiles.ArtistViewModel.access$getArtistID(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel$getArtistInFavorites$1", f = "ArtistViewModel.kt", l = {265}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47530c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47531a;

            public a(com.apple.android.music.profiles.ArtistViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f47531a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                    if (r1 == 0) goto L11
                    com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()
                    if (r1 == 0) goto L11
                    java.lang.Object r1 = p042bi.n.S(r1)
                    com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                    goto L12
                L11:
                    r1 = 0
                L12:
                    com.apple.android.music.profiles.ArtistViewModel.access$getTAG$cp()
                    if (r1 == 0) goto L1a
                    r1.getTitle()
                L1a:
                    if (r1 == 0) goto L1f
                    r1.isFavorite()
                L1f:
                    com.apple.android.music.profiles.ArtistViewModel r0 = r0.f47531a
                    com.apple.android.music.profiles.ArtistViewModel.access$mergeFavoriteAttributes(r0, r1)
                    androidx.lifecycle.MutableLiveData r0 = r0.getInvalidateMenuOptions()
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    r0.setValue(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public f(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.profiles.ArtistViewModel r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f47529b = r2
                r0.f47530c = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.profiles.ArtistViewModel$f r2 = new com.apple.android.music.profiles.ArtistViewModel$f
                com.apple.android.music.profiles.ArtistViewModel r0 = r1.f47529b
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f47530c
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles.ArtistViewModel$f r0 = (com.apple.android.music.profiles.ArtistViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f47528a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3c
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f47530c
                com.apple.android.music.profiles.ArtistViewModel r1 = r4.f47529b
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = com.apple.android.music.profiles.ArtistViewModel.access$queryCmdForArtistDetailPage(r1, r5)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r3 = r3.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r5 = r5.build()
                Qj.g r5 = r3.queryEntityWithFlow(r5)
                com.apple.android.music.profiles.ArtistViewModel$f$a r3 = new com.apple.android.music.profiles.ArtistViewModel$f$a
                r3.<init>(r1)
                r4.f47528a = r2
                java.lang.Object r4 = r5.collect(r3, r4)
                if (r4 != r0) goto L3c
                return r0
            L3c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel$getPageResponse$1", f = "ArtistViewModel.kt", l = {197, 213, 215}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.repository.MediaApiRepository f47532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileViewModel.a f47535d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47536a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles.GenericProfileViewModel.a f47537b;

            public a(com.apple.android.music.profiles.ArtistViewModel r1, com.apple.android.music.profiles.GenericProfileViewModel.a r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f47536a = r1
                    r0.f47537b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                    if (r2 == 0) goto L12
                    boolean r3 = r2.isCommandCompleted()
                    r0 = 1
                    if (r3 != r0) goto L12
                    com.apple.android.music.profiles.ArtistViewModel r3 = r1.f47536a
                    com.apple.android.music.profiles.GenericProfileViewModel$a r1 = r1.f47537b
                    r3.handleProfileRequestResponse(r2, r1)
                L12:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public g(com.apple.android.music.profiles.ArtistViewModel r1, com.apple.android.music.profiles.GenericProfileViewModel.a r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.ArtistViewModel.g> r3) {
                r0 = this;
                r0.f47534c = r1
                r0.f47535d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.profiles.ArtistViewModel$g r2 = new com.apple.android.music.profiles.ArtistViewModel$g
                com.apple.android.music.profiles.ArtistViewModel r0 = r1.f47534c
                com.apple.android.music.profiles.GenericProfileViewModel$a r1 = r1.f47535d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles.ArtistViewModel$g r0 = (com.apple.android.music.profiles.ArtistViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f47533b
                com.apple.android.music.profiles.GenericProfileViewModel$a r2 = r8.f47535d
                com.apple.android.music.profiles.ArtistViewModel r3 = r8.f47534c
                r4 = 0
                r5 = 3
                r6 = 2
                r7 = 1
                if (r1 == 0) goto L2e
                if (r1 == r7) goto L28
                if (r1 == r6) goto L21
                if (r1 != r5) goto L19
                p020ai.r.b(r9)
                goto Lcc
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L21:
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r8.f47532a
                p020ai.r.b(r9)
                goto Lb2
            L28:
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r8.f47532a
                p020ai.r.b(r9)
                goto L49
            L2e:
                p020ai.r.b(r9)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r9 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r9.getInstance()
                java.lang.String r9 = r3.getId()
                if (r9 != 0) goto La7
                r8.f47532a = r1
                r8.f47533b = r7
                java.lang.Object r9 = com.apple.android.music.profiles.ArtistViewModel.access$getArtistID(r3, r8)
                if (r9 != r0) goto L49
                goto Lcb
            L49:
                java.lang.String r9 = (java.lang.String) r9
                if (r9 == 0) goto L51
                r3.setId(r9)
                goto La7
            L51:
                com.apple.android.music.profiles.GenericProfileViewModel$a r8 = com.apple.android.music.profiles.GenericProfileViewModel.a.GENERIC_PROFILE
                java.lang.String r9 = " "
                if (r2 == r8) goto L7c
                com.apple.android.music.profiles.GenericProfileViewModel$a r8 = com.apple.android.music.profiles.GenericProfileViewModel.a.SIMPLIFIED_RESPONSE
                if (r2 != r8) goto L5c
                goto L7c
            L5c:
                java.lang.Exception r8 = new java.lang.Exception
                java.lang.Long r0 = r3.getPersistentId()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Unable to get Default Playable Content for Artist Id from persistentID "
                r1.<init>(r2)
                r1.append(r0)
                r1.append(r9)
                java.lang.String r9 = r1.toString()
                r8.<init>(r9)
                com.apple.android.music.profiles.ArtistViewModel.access$getTAG$cp()
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L7c:
                java.lang.Exception r8 = new java.lang.Exception
                java.lang.Long r0 = r3.getPersistentId()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Unable to get Artist Id from persistentID "
                r1.<init>(r2)
                r1.append(r0)
                r1.append(r9)
                java.lang.String r9 = r1.toString()
                r8.<init>(r9)
                androidx.lifecycle.MediatorLiveData r9 = r3.getMGenericProfileResult()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r4, r8)
                r9.postValue(r0)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            La7:
                r8.f47532a = r1
                r8.f47533b = r6
                java.lang.Object r9 = com.apple.android.music.profiles.ArtistViewModel.access$getQueryCmd(r3, r2, r8)
                if (r9 != r0) goto Lb2
                goto Lcb
            Lb2:
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r9 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder) r9
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r9 = r9.build()
                Qj.g r9 = r1.queryEntityWithFlow(r9)
                com.apple.android.music.profiles.ArtistViewModel$g$a r1 = new com.apple.android.music.profiles.ArtistViewModel$g$a
                r1.<init>(r3, r2)
                r8.f47532a = r4
                r8.f47533b = r5
                java.lang.Object r8 = r9.collect(r1, r8)
                if (r8 != r0) goto Lcc
            Lcb:
                return r0
            Lcc:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel", f = "ArtistViewModel.kt", l = {170}, m = "getQueryCmd")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder f47538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47541d;

        public h(com.apple.android.music.profiles.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.ArtistViewModel.h> r2) {
                r0 = this;
                r0.f47540c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f47539b = r2
                int r2 = r1.f47541d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f47541d = r2
                com.apple.android.music.profiles.ArtistViewModel r2 = r1.f47540c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.profiles.ArtistViewModel.access$getQueryCmd(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel", f = "ArtistViewModel.kt", l = {130}, m = "getQueryParams")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.profiles.ArtistViewModel f47542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.profiles.GenericProfileViewModel.a f47543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47546e;

        public i(com.apple.android.music.profiles.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.ArtistViewModel.i> r2) {
                r0 = this;
                r0.f47545d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f47544c = r2
                int r2 = r1.f47546e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f47546e = r2
                com.apple.android.music.profiles.ArtistViewModel r2 = r1.f47545d
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.profiles.ArtistViewModel.access$getQueryParams(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel", f = "ArtistViewModel.kt", l = {248}, m = "queryLibraryEntityMetadata")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f47547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47550d;

        public j(com.apple.android.music.profiles.ArtistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.ArtistViewModel.j> r2) {
                r0 = this;
                r0.f47549c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f47548b = r3
                int r3 = r2.f47550d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f47550d = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.profiles.ArtistViewModel r1 = r2.f47549c
                java.lang.Object r2 = com.apple.android.music.profiles.ArtistViewModel.access$queryLibraryEntityMetadata(r1, r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel$setArtistInFavorites$1", f = "ArtistViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47552b;

        public k(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.profiles.ArtistViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.ArtistViewModel.k> r3) {
                r0 = this;
                r0.f47551a = r1
                r0.f47552b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.profiles.ArtistViewModel$k r2 = new com.apple.android.music.profiles.ArtistViewModel$k
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f47551a
                com.apple.android.music.profiles.ArtistViewModel r1 = r1.f47552b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles.ArtistViewModel$k r0 = (com.apple.android.music.profiles.ArtistViewModel.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f47551a
                boolean r0 = r5.isFavorite()
                java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem"
                r2 = 0
                r3 = 1
                if (r0 == 0) goto L2b
                com.apple.android.music.model.CollectionItemView r0 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r5, r2, r3, r2)
                kotlin.jvm.internal.l.e(r0, r1)
                com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
                com.apple.android.medialibrary.library.MediaLibrary$f r1 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r3)
                F9.o.v(r0, r1, r3, r3)
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                if (r5 == 0) goto L45
                r5.setLikeState(r3)
                goto L45
            L2b:
                com.apple.android.music.model.CollectionItemView r0 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r5, r2, r3, r2)
                kotlin.jvm.internal.l.e(r0, r1)
                com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
                r1 = 2
                com.apple.android.medialibrary.library.MediaLibrary$f r2 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r1)
                F9.o.v(r0, r2, r1, r3)
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                if (r5 == 0) goto L45
                r5.setLikeState(r1)
            L45:
                com.apple.android.music.profiles.ArtistViewModel r4 = r4.f47552b
                androidx.lifecycle.MutableLiveData r4 = r4.getInvalidateMenuOptions()
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                r4.postValue(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistViewModel f47553a;

        public l(com.apple.android.music.profiles.ArtistViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f47553a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.profiles.ArtistViewModel.access$getTAG$cp()
                com.apple.android.music.profiles.ArtistViewModel r0 = r0.f47553a
                r0.getId()
                return
        }
    }

    static {
            com.apple.android.music.profiles.ArtistViewModel$a r0 = new com.apple.android.music.profiles.ArtistViewModel$a
            r0.<init>()
            com.apple.android.music.profiles.ArtistViewModel.Companion = r0
            return
    }

    public ArtistViewModel(com.apple.android.music.viewmodel.a r32, com.apple.android.music.viewmodel.a r33, com.apple.android.music.library2.LibraryViewModel r34, com.apple.android.music.viewmodel.c r35) {
            r31 = this;
            r0 = r31
            java.lang.String r1 = "activityLevelAttributesReaderInterface"
            r2 = r32
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "playerLevelAttributesReaderInterface"
            r3 = r33
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "notifyActivityOfChanges"
            r4 = r35
            kotlin.jvm.internal.l.g(r4, r1)
            r31.<init>(r32, r33, r34, r35)
            java.lang.String r14 = "appears-on-albums"
            java.lang.String r15 = "featured-release"
            java.lang.String r2 = "top-songs"
            java.lang.String r3 = "full-albums"
            java.lang.String r4 = "featured-albums"
            java.lang.String r5 = "top-music-videos"
            java.lang.String r6 = "featured-playlists"
            java.lang.String r7 = "latest-release"
            java.lang.String r8 = "singles"
            java.lang.String r9 = "live-albums"
            java.lang.String r10 = "compilation-albums"
            java.lang.String r11 = "more-to-hear"
            java.lang.String r12 = "more-to-see"
            java.lang.String r13 = "similar-artists"
            java.lang.String r16 = "radio-shows"
            java.lang.String r17 = "all-upcoming-concerts"
            java.lang.String[] r1 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17}
            java.util.List r1 = p042bi.o.t(r1)
            r0.views = r1
            java.lang.String r8 = "live-albums"
            java.lang.String r9 = "compilation-albums"
            java.lang.String r2 = "top-songs"
            java.lang.String r3 = "full-albums"
            java.lang.String r4 = "featured-albums"
            java.lang.String r5 = "featured-playlists"
            java.lang.String r6 = "latest-release"
            java.lang.String r7 = "singles"
            java.lang.String r10 = "appears-on-albums"
            java.lang.String r11 = "featured-release"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.List r2 = p042bi.o.t(r2)
            r0.addedSongsLimitedViews = r2
            java.lang.String r5 = "artistBio"
            java.lang.String r6 = "isGroup"
            java.lang.String r3 = "hero"
            java.lang.String r4 = "bornOrFormed"
            java.lang.String r7 = "editorialArtwork"
            java.lang.String r8 = "origin"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6, r7, r8}
            java.util.List r3 = p042bi.o.t(r3)
            r4 = r3
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r7 = 0
            r8 = 0
            java.lang.String r5 = ","
            r6 = 0
            r9 = 62
            java.lang.String r3 = p042bi.v.j0(r4, r5, r6, r7, r8, r9)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "extend"
            r4.<init>(r5, r3)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r3 = "extend[artists]"
            java.lang.String r6 = "editorialVideo"
            r5.<init>(r3, r6)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "extend[albums]"
            r7.<init>(r8, r6)
            r8 = r6
            r6 = r7
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r9 = "art[artists:url]"
            java.lang.String r10 = "c"
            r7.<init>(r9, r10)
            r11 = r1
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            r14 = 0
            r15 = 0
            java.lang.String r12 = ","
            r13 = 0
            r16 = 62
            java.lang.String r1 = p042bi.v.j0(r11, r12, r13, r14, r15, r16)
            r11 = r8
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r12 = "views"
            r8.<init>(r12, r1)
            r1 = r9
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r13 = "limit[artists:view.top-songs]"
            java.lang.String r14 = "24"
            r9.<init>(r13, r14)
            r15 = r10
            kotlin.Pair r10 = new kotlin.Pair
            r32 = r1
            java.lang.String r1 = "relate[songs]"
            r33 = r2
            java.lang.String r2 = "artists"
            r10.<init>(r1, r2)
            r16 = r11
            kotlin.Pair r11 = new kotlin.Pair
            r34 = r1
            java.lang.String r1 = "relate[music-videos]"
            r11.<init>(r1, r2)
            r17 = r12
            kotlin.Pair r12 = new kotlin.Pair
            r35 = r4
            java.lang.String r4 = "include[songs]"
            r18 = r1
            java.lang.String r1 = "albums"
            r12.<init>(r4, r1)
            r4 = r13
            kotlin.Pair r13 = new kotlin.Pair
            r19 = r1
            java.lang.String r1 = "omit[resource]"
            r20 = r3
            java.lang.String r3 = "autos"
            r13.<init>(r1, r3)
            r21 = r4
            java.lang.String r4 = "venues"
            java.lang.String[] r4 = new java.lang.String[]{r2, r4}
            java.util.List r4 = p042bi.o.t(r4)
            r22 = r4
            java.lang.Iterable r22 = (java.lang.Iterable) r22
            r25 = 0
            r26 = 0
            java.lang.String r23 = ","
            r24 = 0
            r27 = 62
            java.lang.String r4 = p042bi.v.j0(r22, r23, r24, r25, r26, r27)
            r22 = r14
            kotlin.Pair r14 = new kotlin.Pair
            r23 = r5
            java.lang.String r5 = "include[concerts]"
            r14.<init>(r5, r4)
            r4 = r15
            kotlin.Pair r15 = new kotlin.Pair
            java.lang.String r5 = "extend[concerts]"
            r24 = r4
            java.lang.String r4 = "tickets"
            r15.<init>(r5, r4)
            r4 = r3
            r3 = r32
            r32 = r4
            r4 = r35
            r25 = r1
            r35 = r2
            r1 = r16
            r28 = r17
            r29 = r21
            r30 = r22
            r5 = r23
            r2 = r24
            kotlin.Pair[] r4 = new kotlin.Pair[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}
            java.util.LinkedHashMap r4 = p042bi.H.t(r4)
            r0.artistParams = r4
            kotlin.Pair r5 = new kotlin.Pair
            r4 = r20
            r5.<init>(r4, r1)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r3, r2)
            r7 = r33
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r10 = 0
            r11 = 0
            java.lang.String r8 = ","
            r9 = 0
            r12 = 62
            java.lang.String r1 = p042bi.v.j0(r7, r8, r9, r10, r11, r12)
            kotlin.Pair r7 = new kotlin.Pair
            r4 = r28
            r7.<init>(r4, r1)
            kotlin.Pair r8 = new kotlin.Pair
            r4 = r29
            r1 = r30
            r8.<init>(r4, r1)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r1 = "limit[artists:view.nearby-upcoming-concerts]"
            java.lang.String r4 = "4"
            r9.<init>(r1, r4)
            r1 = r35
            r4 = r19
            java.lang.String[] r4 = new java.lang.String[]{r1, r4}
            java.util.List r4 = p042bi.o.t(r4)
            r10 = r4
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            r13 = 0
            r14 = 0
            java.lang.String r11 = ","
            r12 = 0
            r15 = 62
            java.lang.String r4 = p042bi.v.j0(r10, r11, r12, r13, r14, r15)
            kotlin.Pair r10 = new kotlin.Pair
            r11 = r34
            r10.<init>(r11, r4)
            kotlin.Pair r11 = new kotlin.Pair
            r4 = r18
            r11.<init>(r4, r1)
            kotlin.Pair r12 = new kotlin.Pair
            r4 = r32
            r1 = r25
            r12.<init>(r1, r4)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r5, r6, r7, r8, r9, r10, r11, r12}
            java.util.LinkedHashMap r5 = p042bi.H.t(r5)
            r0.addedSongsArtistParams = r5
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r3, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "include"
            java.lang.String r6 = "default-playable-content"
            r2.<init>(r3, r6)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r4)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r5, r2, r3}
            java.util.LinkedHashMap r1 = p042bi.H.t(r1)
            r0.defaultPlayableContentParams = r1
            com.apple.android.music.profiles.ArtistViewModel$l r1 = new com.apple.android.music.profiles.ArtistViewModel$l
            r1.<init>(r0)
            r0.artistDefaultPlayableErrorHandler = r1
            return
    }

    public static final /* synthetic */ java.lang.Object access$getArtistID(com.apple.android.music.profiles.ArtistViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.getArtistID(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getQueryCmd(com.apple.android.music.profiles.ArtistViewModel r0, com.apple.android.music.profiles.GenericProfileViewModel.a r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getQueryCmd(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getQueryParams(com.apple.android.music.profiles.ArtistViewModel r0, com.apple.android.music.profiles.GenericProfileViewModel.a r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getQueryParams(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.profiles.ArtistViewModel.TAG
            return r0
    }

    public static final /* synthetic */ void access$mergeFavoriteAttributes(com.apple.android.music.profiles.ArtistViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0.mergeFavoriteAttributes(r1)
            return
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder access$queryCmdForArtistDetailPage(com.apple.android.music.profiles.ArtistViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.queryCmdForArtistDetailPage(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryLibraryEntityMetadata(com.apple.android.music.profiles.ArtistViewModel r0, M6.d r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.queryLibraryEntityMetadata(r1, r2, r3)
            return r0
    }

    private final java.lang.Object getArtistID(kotlin.coroutines.Continuation<? super java.lang.String> r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.profiles.ArtistViewModel.e
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.profiles.ArtistViewModel$e r0 = (com.apple.android.music.profiles.ArtistViewModel.e) r0
            int r1 = r0.f47527c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47527c = r1
            goto L18
        L13:
            com.apple.android.music.profiles.ArtistViewModel$e r0 = new com.apple.android.music.profiles.ArtistViewModel$e
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f47525a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f47527c
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p020ai.r.b(r9)
            goto L79
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            p020ai.r.b(r9)
            r8.getPersistentId()
            com.apple.android.music.mediaapi.models.Artist r9 = new com.apple.android.music.mediaapi.models.Artist
            r9.<init>()
            java.lang.Long r2 = r8.getPersistentId()
            if (r2 == 0) goto La2
            long r6 = r2.longValue()
            r9.setPersistentId(r6)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r2 = r2.getType()
            r9.setType(r2)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L5f
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.r()
            goto L60
        L5f:
            r2 = r5
        L60:
            if (r2 == 0) goto La2
            java.util.ArrayList r9 = C9.G.u(r9)
            if (r9 == 0) goto L6f
            java.lang.Object r9 = p042bi.v.b0(r9)
            M6.d r9 = (M6.d) r9
            goto L70
        L6f:
            r9 = r4
        L70:
            r0.f47527c = r3
            java.lang.Object r9 = r8.queryLibraryEntityMetadata(r9, r5, r0)
            if (r9 != r1) goto L79
            return r1
        L79:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            if (r9 == 0) goto L82
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r9.getData()
            goto L83
        L82:
            r8 = r4
        L83:
            if (r8 == 0) goto L8f
            int r8 = r8.length
            if (r8 != 0) goto L8a
            r8 = r3
            goto L8b
        L8a:
            r8 = r5
        L8b:
            if (r8 == 0) goto L8e
            goto L8f
        L8e:
            r3 = r5
        L8f:
            if (r3 != 0) goto La2
            if (r9 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r9.getData()
            if (r8 == 0) goto La2
            r8 = r8[r5]
            if (r8 == 0) goto La2
            java.lang.String r8 = r8.catalogId()
            return r8
        La2:
            return r4
    }

    private final Nj.D getErrorHandler(com.apple.android.music.profiles.GenericProfileViewModel.a r2) {
            r1 = this;
            int[] r0 = com.apple.android.music.profiles.ArtistViewModel.b.f47521a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L1f
            r0 = 2
            if (r2 == r0) goto L1c
            r0 = 3
            if (r2 != r0) goto L16
            Nj.D r1 = r1.getGenericProfileErrorHandler()
            return r1
        L16:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1c:
            Nj.D r1 = r1.artistDefaultPlayableErrorHandler
            return r1
        L1f:
            Nj.D r1 = r1.getGenericProfileErrorHandler()
            return r1
    }

    private final java.lang.Object getQueryCmd(com.apple.android.music.profiles.GenericProfileViewModel.a r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.android.music.profiles.ArtistViewModel.h
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.profiles.ArtistViewModel$h r0 = (com.apple.android.music.profiles.ArtistViewModel.h) r0
            int r1 = r0.f47541d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47541d = r1
            goto L18
        L13:
            com.apple.android.music.profiles.ArtistViewModel$h r0 = new com.apple.android.music.profiles.ArtistViewModel$h
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f47539b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f47541d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = r0.f47538a
            p020ai.r.b(r7)
            goto L4f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r5.getQueryEntity()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r2.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = r2.forEntity(r7)
            r0.f47538a = r7
            r0.f47541d = r3
            java.lang.Object r5 = r5.getQueryParams(r6, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r4 = r7
            r7 = r5
            r5 = r4
        L4f:
            java.util.Map r7 = (java.util.Map) r7
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = r5.withUrlQueryParams(r7)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r3)
            java.lang.Integer r7 = new java.lang.Integer
            r0 = 2
            r7.<init>(r0)
            java.lang.Integer[] r6 = new java.lang.Integer[]{r6, r7}
            java.util.Set r6 = p042bi.n.q0(r6)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r5.withSources(r6)
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r3)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
            java.lang.Integer r0 = new java.lang.Integer
            r2 = 8
            r0.<init>(r2)
            java.lang.Integer[] r7 = new java.lang.Integer[]{r7, r1, r0}
            java.util.Set r7 = p042bi.n.q0(r7)
            r6.withMergeStrategy(r7)
            return r5
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity getQueryEntity() {
            r1 = this;
            com.apple.android.music.mediaapi.models.Artist r0 = new com.apple.android.music.mediaapi.models.Artist
            r0.<init>()
            java.lang.String r1 = r1.getId()
            r0.setId(r1)
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            return r0
    }

    private final java.lang.Object getQueryParams(com.apple.android.music.profiles.GenericProfileViewModel.a r7, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.profiles.ArtistViewModel.i
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.profiles.ArtistViewModel$i r0 = (com.apple.android.music.profiles.ArtistViewModel.i) r0
            int r1 = r0.f47546e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47546e = r1
            goto L18
        L13:
            com.apple.android.music.profiles.ArtistViewModel$i r0 = new com.apple.android.music.profiles.ArtistViewModel$i
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f47544c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f47546e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            com.apple.android.music.profiles.GenericProfileViewModel$a r7 = r0.f47543b
            com.apple.android.music.profiles.ArtistViewModel r6 = r0.f47542a
            p020ai.r.b(r8)
            goto L43
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r8)
            r0.f47542a = r6
            r0.f47543b = r7
            r0.f47546e = r3
            java.lang.Object r8 = p202ja.r.a(r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            j8.B r8 = (p200j8.B) r8
            int[] r0 = com.apple.android.music.profiles.ArtistViewModel.b.f47521a
            int r7 = r7.ordinal()
            r7 = r0[r7]
            if (r7 == r3) goto L61
            r8 = 2
            if (r7 == r8) goto L5e
            r8 = 3
            if (r7 != r8) goto L58
            java.util.Map<java.lang.String, java.lang.String> r6 = r6.addedSongsArtistParams
            return r6
        L58:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L5e:
            java.util.Map<java.lang.String, java.lang.String> r6 = r6.defaultPlayableContentParams
            return r6
        L61:
            if (r8 == 0) goto L8f
            java.lang.String r7 = p200j8.J.f(r8)
            if (r7 == 0) goto L8f
            java.util.List<java.lang.String> r8 = r6.views
            java.util.Collection r8 = (java.util.Collection) r8
            java.util.ArrayList r0 = p042bi.v.O0(r8)
            java.lang.String r8 = "nearby-upcoming-concerts"
            r0.add(r8)
            java.util.Map<java.lang.String, java.lang.String> r8 = r6.artistParams
            r3 = 0
            r4 = 0
            java.lang.String r1 = ","
            r2 = 0
            r5 = 62
            java.lang.String r0 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            java.lang.String r1 = "views"
            r8.put(r1, r0)
            java.util.Map<java.lang.String, java.lang.String> r8 = r6.artistParams
            java.lang.String r0 = "geoHashLocation"
            r8.put(r0, r7)
        L8f:
            java.util.Map<java.lang.String, java.lang.String> r6 = r6.artistParams
            return r6
    }

    private final void mergeFavoriteAttributes(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto L14
            if (r1 == 0) goto L10
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            goto L11
        L10:
            r1 = 0
        L11:
            r0.setLibraryAttributes(r1)
        L14:
            return
    }

    private final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder queryCmdForArtistDetailPage(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            com.apple.android.music.mediaapi.models.Artist r1 = new com.apple.android.music.mediaapi.models.Artist
            r1.<init>()
            java.lang.String r2 = r2.getId()
            r1.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r2.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r2.forEntity(r1)
            N6.b$a r2 = new N6.b$a
            r2.<init>()
            N6.b r0 = new N6.b
            r0.<init>(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r1.withMediaLibraryQueryParams(r0)
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0}
            java.util.LinkedHashSet r0 = p042bi.L.q(r0)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withSources(r0)
            r0 = 1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withQueryOnlyEntityMetadata(r0)
            r2.withQueryResults(r0)
            return r1
    }

    private final java.lang.Object queryLibraryEntityMetadata(M6.d r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.profiles.ArtistViewModel.j
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.profiles.ArtistViewModel$j r0 = (com.apple.android.music.profiles.ArtistViewModel.j) r0
            int r1 = r0.f47550d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47550d = r1
            goto L18
        L13:
            com.apple.android.music.profiles.ArtistViewModel$j r0 = new com.apple.android.music.profiles.ArtistViewModel$j
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f47548b
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f47550d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2a
            boolean r6 = r0.f47547a
            p020ai.r.b(r4)
            goto L50
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            p020ai.r.b(r4)
            java.util.Objects.toString(r5)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L3f
            return r2
        L3f:
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r4 = r4.C(r5, r2)
            r0.f47547a = r6
            r0.f47550d = r3
            java.lang.Object r4 = p515z9.j.b(r4, r0)
            if (r4 != r7) goto L50
            return r7
        L50:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            r5 = 4
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = C9.G.p(r4, r6, r2, r5)
            return r4
    }

    public final void enableNewMusicNotifications(java.lang.String r3, boolean r4) {
            r2 = this;
            java.lang.String r0 = "keyName"
            kotlin.jvm.internal.l.g(r3, r0)
            Ah.b r0 = r2.dispose
            if (r0 == 0) goto L12
            boolean r1 = r0.e()
            if (r1 != 0) goto L12
            r0.dispose()
        L12:
            zh.m r0 = com.apple.android.music.pushnotifications.PushNotificationsHandler.setNotificationSettingsToServer(r3, r4)
            com.apple.android.music.profiles.ArtistViewModel$c r1 = new com.apple.android.music.profiles.ArtistViewModel$c
            r1.<init>(r3, r4)
            com.apple.android.music.profiles.ArtistViewModel$d r3 = new com.apple.android.music.profiles.ArtistViewModel$d
            r3.<init>(r2)
            Hh.f r3 = r0.j(r1, r3)
            r2.dispose = r3
            return
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getArtistInFavorites(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.getTitle()
            r4.getId()
            Nj.r0 r0 = r3.isArtistFavoriteJob
            r1 = 0
            if (r0 == 0) goto L1e
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L1e
            Nj.r0 r0 = r3.isArtistFavoriteJob
            if (r0 == 0) goto L1e
            r0.a(r1)
        L1e:
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.profiles.ArtistViewModel$f r2 = new com.apple.android.music.profiles.ArtistViewModel$f
            r2.<init>(r4, r3, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r1, r2, r4)
            r3.isArtistFavoriteJob = r4
            return
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public com.apple.android.music.profiles.BaseProfileEpoxyController getEpoxyController(androidx.lifecycle.C r2, android.content.Context r3, com.apple.android.music.profiles.BaseProfileEpoxyController.b r4) {
            r1 = this;
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.profiles.ArtistEpoxyController r0 = new com.apple.android.music.profiles.ArtistEpoxyController
            J9.a r1 = r1.getPlaylistSession()
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(com.apple.android.music.profiles.GenericProfileViewModel.a r5) {
            r4 = this;
            java.lang.String r0 = "requestProfileType"
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.r0 r0 = r4.artistPageRequestJob
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L18
            Nj.r0 r0 = r4.artistPageRequestJob
            if (r0 == 0) goto L18
            r0.a(r1)
        L18:
            Nj.D r0 = r4.getErrorHandler(r5)
            u3.a r2 = androidx.lifecycle.c0.a(r4)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            ei.e r0 = r3.plus(r0)
            com.apple.android.music.profiles.ArtistViewModel$g r3 = new com.apple.android.music.profiles.ArtistViewModel$g
            r3.<init>(r4, r5, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r2, r0, r1, r3, r5)
            r4.artistPageRequestJob = r5
            return
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public java.lang.String getPlayActivityFeatureName() {
            r0 = this;
            java.lang.String r0 = "artist_detail"
            return r0
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public J9.a getPlaylistSession() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.activityLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J9.a r2 = (J9.a) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r3 = this;
            super.onCleared()
            Nj.r0 r0 = r3.artistPageRequestJob
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L16
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L16
            Nj.r0 r0 = r3.artistPageRequestJob
            if (r0 == 0) goto L16
            r0.a(r1)
        L16:
            Nj.r0 r0 = r3.isArtistFavoriteJob
            if (r0 == 0) goto L27
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L27
            Nj.r0 r0 = r3.isArtistFavoriteJob
            if (r0 == 0) goto L27
            r0.a(r1)
        L27:
            Nj.r0 r0 = r3.setFavoriteJob
            if (r0 == 0) goto L38
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L38
            Nj.r0 r0 = r3.setFavoriteJob
            if (r0 == 0) goto L38
            r0.a(r1)
        L38:
            Ah.b r3 = r3.dispose
            if (r3 == 0) goto L45
            boolean r0 = r3.e()
            if (r0 != 0) goto L45
            r3.dispose()
        L45:
            return
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void setArtistInFavorites(androidx.lifecycle.C r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r2 = this;
            java.lang.String r0 = "lifecycle"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "mediaEntity"
            kotlin.jvm.internal.l.g(r4, r3)
            r4.getId()
            Nj.r0 r3 = r2.setFavoriteJob
            r0 = 0
            if (r3 == 0) goto L20
            boolean r3 = r3.isActive()
            r1 = 1
            if (r3 != r1) goto L20
            Nj.r0 r3 = r2.setFavoriteJob
            if (r3 == 0) goto L20
            r3.a(r0)
        L20:
            u3.a r3 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.profiles.ArtistViewModel$k r1 = new com.apple.android.music.profiles.ArtistViewModel$k
            r1.<init>(r4, r2, r0)
            r4 = 3
            Nj.J0 r3 = Nj.C1699g.c(r3, r0, r0, r1, r4)
            r2.setFavoriteJob = r3
            return
    }
}
