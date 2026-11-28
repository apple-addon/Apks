package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00110\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR,\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\"\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R$\u0010+\u001a\u00020%2\u0006\u0010&\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R)\u0010/\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u001c0,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001d\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c0,8F¢\u0006\u0006\u001a\u0004\b0\u0010.R\u001f\u00103\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c0,8F¢\u0006\u0006\u001a\u0004\b2\u0010.¨\u00066"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "", "Lcom/apple/android/music/model/CollectionItemView;", "items", "", "assignLibraryIds", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadPlaylists", "()V", "", "playlistIds", "postPlaylists", "(Ljava/util/Set;)V", "fetchProfileId", "Landroidx/lifecycle/SavedStateHandle;", "Landroidx/lifecycle/MutableLiveData;", "selectedPlaylistIds", "Landroidx/lifecycle/MutableLiveData;", "getSelectedPlaylistIds", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_playlistsResult", "_postPlaylistsResult", "_profileIdResult", "LNj/D;", "loadPlaylistsErrorHandler", "LNj/D;", "postPlaylistsErrorHandler", "profileIdErrorHandler", "", "value", "getSelectionSeeded", "()Z", "setSelectionSeeded", "(Z)V", "selectionSeeded", "Landroidx/lifecycle/H;", "getPlaylistsResult", "()Landroidx/lifecycle/H;", "playlistsResult", "getPostPlaylistsResult", "postPlaylistsResult", "getProfileIdResult", "profileIdResult", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialSharePlaylistViewModel extends com.apple.android.music.social.viewmodel.SocialViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.a Companion = null;
    private static final java.lang.String KEY_SELECTED_IDS = "sharePlaylist.selectedIds";
    private static final java.lang.String KEY_SELECTION_SEEDED = "sharePlaylist.selectionSeeded";
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView>>> _playlistsResult;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> _postPlaylistsResult;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.String>> _profileIdResult;
    private final Nj.D loadPlaylistsErrorHandler;
    private final Nj.D postPlaylistsErrorHandler;
    private final Nj.D profileIdErrorHandler;
    private final androidx.lifecycle.SavedStateHandle savedStateHandle;
    private final androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> selectedPlaylistIds;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel", f = "SocialSharePlaylistViewModel.kt", l = {99}, m = "assignLibraryIds")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel f50488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.Map f50489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel f50491d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50492e;

        public b(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.b> r2) {
                r0 = this;
                r0.f50491d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f50490c = r2
                int r2 = r1.f50492e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f50492e = r2
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r1.f50491d
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$assignLibraryIds(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$fetchProfileId$1", f = "SocialSharePlaylistViewModel.kt", l = {139}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel f50494b;

        public c(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.c> r2) {
                r0 = this;
                r0.f50494b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$c r1 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$c
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r0 = r0.f50494b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$c r0 = (com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f50493a
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r9.f50494b
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r10)
                goto L5b
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                p020ai.r.b(r10)
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_profileIdResult$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r5 = com.apple.android.music.common.U0.LOADING
                r1.<init>(r5, r4, r4)
                r10.postValue(r1)
                lb.b r10 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r10 = r10.a()
                if (r10 == 0) goto L3d
                long r5 = r10.dsid()
                java.lang.Long r10 = new java.lang.Long
                r10.<init>(r5)
                goto L3e
            L3d:
                r10 = r4
            L3e:
                if (r10 == 0) goto L79
                r5 = 0
                long r7 = r10.longValue()
                int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r1 != 0) goto L4b
                goto L79
            L4b:
                D1.v.e()
                long r5 = r10.longValue()
                r9.f50493a = r3
                java.lang.Object r10 = p516zb.q.a(r5, r9)
                if (r10 != r0) goto L5b
                return r0
            L5b:
                com.apple.android.music.storeapi.model.UserProfile r10 = (com.apple.android.music.storeapi.model.UserProfile) r10
                Xa.q.a(r10)
                androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_profileIdResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                if (r10 == 0) goto L6f
                java.lang.String r10 = r10.getSocialProfileId()
                goto L70
            L6f:
                r10 = r4
            L70:
                r0.<init>(r1, r10, r4)
                r9.postValue(r0)
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            L79:
                androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_profileIdResult$p(r2)
                com.apple.android.music.common.T0 r10 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "Invalid DSID"
                r1.<init>(r2)
                r10.<init>(r0, r4, r1)
                r9.postValue(r10)
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$loadPlaylists$1", f = "SocialSharePlaylistViewModel.kt", l = {85, 87}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f50495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel f50497c;

        public d(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.d> r2) {
                r0 = this;
                r0.f50497c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$d r1 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$d
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r0 = r0.f50497c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$d r0 = (com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f50496b
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r7.f50497c
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                java.lang.Object r7 = r7.f50495a
                java.util.Map r7 = (java.util.Map) r7
                p020ai.r.b(r8)
                goto L77
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                java.lang.Object r1 = r7.f50495a
                kb.E r1 = (p224kb.E) r1
                p020ai.r.b(r8)
                goto L48
            L27:
                p020ai.r.b(r8)
                androidx.lifecycle.MutableLiveData r8 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_playlistsResult$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r6 = com.apple.android.music.common.U0.LOADING
                r1.<init>(r6, r5, r5)
                r8.postValue(r1)
                kb.E r1 = p224kb.E.f62677a
                D1.v.e()
                r7.f50495a = r1
                r7.f50496b = r4
                java.lang.Object r8 = Bb.g.e(r7)
                if (r8 != r0) goto L48
                goto L75
            L48:
                com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse r8 = (com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse) r8
                r1.getClass()
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r8, r1)
                com.google.gson.Gson r1 = p224kb.E.f62678b
                java.lang.String r8 = r1.toJson(r8)
                java.lang.Class<com.apple.android.music.model.SocialPlaylistResponse> r4 = com.apple.android.music.model.SocialPlaylistResponse.class
                java.lang.Object r8 = r1.fromJson(r8, r4)
                java.lang.String r1 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r8, r1)
                com.apple.android.music.model.SocialPlaylistResponse r8 = (com.apple.android.music.model.SocialPlaylistResponse) r8
                java.util.Map r8 = r8.getStorePlatformData()
                if (r8 == 0) goto L78
                r7.f50495a = r8
                r7.f50496b = r3
                java.lang.Object r7 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$assignLibraryIds(r2, r8, r7)
                if (r7 != r0) goto L76
            L75:
                return r0
            L76:
                r7 = r8
            L77:
                r8 = r7
            L78:
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_playlistsResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r0.<init>(r1, r8, r5)
                r7.postValue(r0)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.e f50498a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$e r0 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$e
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.e.f50498a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error loading playlists"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$postPlaylists$1", f = "SocialSharePlaylistViewModel.kt", l = {117}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel f50500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.Set<java.lang.String> f50501c;

        public f(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r1, java.util.Set<java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.f> r3) {
                r0 = this;
                r0.f50500b = r1
                r0.f50501c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$f r2 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$f
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r0 = r1.f50500b
                java.util.Set<java.lang.String> r1 = r1.f50501c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$f r0 = (com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f50499a
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r6.f50500b
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L18
                if (r1 != r4) goto L10
                p020ai.r.b(r7)
                goto L48
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_postPlaylistsResult$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r5 = com.apple.android.music.common.U0.LOADING
                r1.<init>(r5, r3, r3)
                r7.postValue(r1)
                Xa.q r7 = Xa.q.f26161a
                java.util.Set<java.lang.String> r1 = r6.f50501c
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.List r1 = p042bi.v.M0(r1)
                r6.f50499a = r4
                r7.getClass()
                Xj.c r7 = Nj.Y.f13596a
                Xj.b r7 = Xj.b.f26480b
                Xa.y r4 = new Xa.y
                r4.<init>(r1, r3)
                java.lang.Object r6 = Nj.C1699g.f(r7, r4, r6)
                if (r6 != r0) goto L48
                return r0
            L48:
                androidx.lifecycle.MutableLiveData r6 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_postPlaylistsResult$p(r2)
                com.apple.android.music.common.T0 r7 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r7.<init>(r0, r1, r3)
                r6.postValue(r7)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.g f50502a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$g r0 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$g
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.g.f50502a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error posting playlists"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.h f50503a = null;

        static {
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$h r0 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$h
                r0.<init>()
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.h.f50503a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error fetching profile id"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel f50504a;

        public i(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50504a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$e r3 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.e.f50498a
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r2.f50504a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_playlistsResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L16
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L18
            L16:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L18:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel f50505a;

        public j(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50505a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$g r3 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.g.f50502a
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r2.f50505a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_postPlaylistsResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L16
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L18
            L16:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L18:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel f50506a;

        public k(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50506a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$h r3 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.h.f50503a
                com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r2 = r2.f50506a
                C3.C0984b.i(r2, r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.access$get_profileIdResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L16
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L18
            L16:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L18:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    static {
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$a
            r0.<init>()
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.Companion = r0
            return
    }

    public SocialSharePlaylistViewModel(android.app.Application r3, androidx.lifecycle.SavedStateHandle r4) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>(r3)
            r2.savedStateHandle = r4
            bi.z r3 = p042bi.z.f36260a
            r0 = 1
            java.lang.String r1 = "sharePlaylist.selectedIds"
            androidx.lifecycle.SavedStateHandle$SavingStateLiveData r3 = r4.b(r1, r0, r3)
            r2.selectedPlaylistIds = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._playlistsResult = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._postPlaylistsResult = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._profileIdResult = r3
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$i r3 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$i
            r3.<init>(r2)
            r2.loadPlaylistsErrorHandler = r3
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$j r3 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$j
            r3.<init>(r2)
            r2.postPlaylistsErrorHandler = r3
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$k r3 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$k
            r3.<init>(r2)
            r2.profileIdErrorHandler = r3
            return
    }

    public static /* synthetic */ java.lang.String a() {
            java.lang.String r0 = assignLibraryIds$lambda$3()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$assignLibraryIds(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r0, java.util.Map r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.assignLibraryIds(r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_playlistsResult$p(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView>>> r0 = r0._playlistsResult
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_postPlaylistsResult$p(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r0 = r0._postPlaylistsResult
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_profileIdResult$p(com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.String>> r0 = r0._profileIdResult
            return r0
    }

    private final java.lang.Object assignLibraryIds(java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.b
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$b r0 = (com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel.b) r0
            int r1 = r0.f50492e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50492e = r1
            goto L18
        L13:
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$b r0 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$b
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f50490c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f50492e
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.util.Map r6 = r0.f50489b
            r7 = r6
            java.util.Map r7 = (java.util.Map) r7
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel r6 = r0.f50488a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> Lbd
            goto L7b
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            p020ai.r.b(r8)
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r8 != 0) goto L42
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L42:
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            boolean r8 = r8.isReady()
            if (r8 != 0) goto L4d
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L4d:
            java.util.Set r8 = r7.keySet()     // Catch: java.lang.Exception -> Lbd
            java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Exception -> Lbd
            zh.m r8 = F9.o.o(r8)     // Catch: java.lang.Exception -> Lbd
            r0.f50488a = r6     // Catch: java.lang.Exception -> Lbd
            r2 = r7
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Exception -> Lbd
            r0.f50489b = r2     // Catch: java.lang.Exception -> Lbd
            r0.f50492e = r3     // Catch: java.lang.Exception -> Lbd
            Nj.l r2 = new Nj.l     // Catch: java.lang.Exception -> Lbd
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Exception -> Lbd
            r2.<init>(r3, r0)     // Catch: java.lang.Exception -> Lbd
            r2.s()     // Catch: java.lang.Exception -> Lbd
            lh.f r0 = new lh.f     // Catch: java.lang.Exception -> Lbd
            r0.<init>(r2)     // Catch: java.lang.Exception -> Lbd
            r8.b(r0)     // Catch: java.lang.Exception -> Lbd
            java.lang.Object r8 = r2.r()     // Catch: java.lang.Exception -> Lbd
            if (r8 != r1) goto L7b
            return r1
        L7b:
            com.apple.android.medialibrary.results.l r8 = (com.apple.android.medialibrary.results.l) r8     // Catch: java.lang.Exception -> Lbd
            if (r8 != 0) goto L82
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lbd
            return r6
        L82:
            int r0 = r8.getItemCount()     // Catch: java.lang.Exception -> Lbd
            r1 = 0
        L87:
            if (r1 >= r0) goto Lb9
            B6.f r2 = r8.a(r1)     // Catch: java.lang.Exception -> Lbd
            boolean r3 = r2 instanceof B6.k     // Catch: java.lang.Exception -> Lbd
            r4 = 0
            if (r3 == 0) goto L95
            B6.k r2 = (B6.k) r2     // Catch: java.lang.Exception -> Lbd
            goto L96
        L95:
            r2 = r4
        L96:
            if (r2 != 0) goto L99
            goto Lb6
        L99:
            java.lang.String r3 = r2.f918m     // Catch: java.lang.Exception -> Lbd
            java.lang.Object r3 = r7.get(r3)     // Catch: java.lang.Exception -> Lbd
            boolean r5 = r3 instanceof com.apple.android.music.model.PlaylistCollectionItem     // Catch: java.lang.Exception -> Lbd
            if (r5 == 0) goto La6
            com.apple.android.music.model.PlaylistCollectionItem r3 = (com.apple.android.music.model.PlaylistCollectionItem) r3     // Catch: java.lang.Exception -> Lbd
            goto La7
        La6:
            r3 = r4
        La7:
            if (r3 != 0) goto Laa
            goto Lb6
        Laa:
            F9.o.b(r3, r2)     // Catch: java.lang.Exception -> Lbd
            boolean r2 = r3.isHasCloudArtwork()     // Catch: java.lang.Exception -> Lbd
            if (r2 != 0) goto Lb6
            r3.setImageUrl(r4)     // Catch: java.lang.Exception -> Lbd
        Lb6:
            int r1 = r1 + 1
            goto L87
        Lb9:
            r8.release()     // Catch: java.lang.Exception -> Lbd
            goto Lc6
        Lbd:
            Sa.h r7 = new Sa.h
            r8 = 6
            r7.<init>(r8)
            C3.C0984b.i(r6, r7)
        Lc6:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final java.lang.String assignLibraryIds$lambda$3() {
            java.lang.String r0 = "Error assigning library IDs to playlists"
            return r0
    }

    public final void fetchProfileId() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.String>> r0 = r4._profileIdResult
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto Le
            com.apple.android.music.common.U0 r0 = r0.f40702a
            goto Lf
        Le:
            r0 = r1
        Lf:
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
            if (r0 != r2) goto L14
            return
        L14:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D r3 = r4.profileIdErrorHandler
            ei.e r2 = r2.plus(r3)
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$c r3 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$c
            r3.<init>(r4, r1)
            r4 = 2
            Nj.C1699g.c(r0, r2, r1, r3, r4)
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView>>> getPlaylistsResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView>>> r0 = r0._playlistsResult
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<kotlin.Unit>> getPostPlaylistsResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r0 = r0._postPlaylistsResult
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.lang.String>> getProfileIdResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.String>> r0 = r0._profileIdResult
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> getSelectedPlaylistIds() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r0 = r0.selectedPlaylistIds
            return r0
    }

    public final boolean getSelectionSeeded() {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.String r0 = "sharePlaylist.selectionSeeded"
            java.lang.Object r1 = r1.a(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L11
            boolean r1 = r1.booleanValue()
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final void loadPlaylists() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView>>> r0 = r4._playlistsResult
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto Le
            com.apple.android.music.common.U0 r0 = r0.f40702a
            goto Lf
        Le:
            r0 = r1
        Lf:
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
            if (r0 != r2) goto L14
            return
        L14:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D r3 = r4.loadPlaylistsErrorHandler
            ei.e r2 = r2.plus(r3)
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$d r3 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$d
            r3.<init>(r4, r1)
            r4 = 2
            Nj.C1699g.c(r0, r2, r1, r3, r4)
            return
    }

    public final void postPlaylists(java.util.Set<java.lang.String> r5) {
            r4 = this;
            java.lang.String r0 = "playlistIds"
            kotlin.jvm.internal.l.g(r5, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> r0 = r4._postPlaylistsResult
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto L13
            com.apple.android.music.common.U0 r0 = r0.f40702a
            goto L14
        L13:
            r0 = r1
        L14:
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
            if (r0 != r2) goto L19
            return
        L19:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D r3 = r4.postPlaylistsErrorHandler
            ei.e r2 = r2.plus(r3)
            com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$f r3 = new com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$f
            r3.<init>(r4, r5, r1)
            r4 = 2
            Nj.C1699g.c(r0, r2, r1, r3, r4)
            return
    }

    public final void setSelectionSeeded(boolean r2) {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r0 = "sharePlaylist.selectionSeeded"
            r1.c(r0, r2)
            return
    }
}
