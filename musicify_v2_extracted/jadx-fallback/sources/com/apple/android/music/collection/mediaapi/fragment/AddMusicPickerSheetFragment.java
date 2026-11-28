package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000½\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001d\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001hB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u001d2\u0006\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u0010\u0004JY\u0010@\u001a\u00020\u00052\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0018H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010\u0004R\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R&\u0010`\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R&\u0010a\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R&\u0010b\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R&\u0010c\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010^R\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006k²\u0006\f\u0010j\u001a\u00020i8\nX\u008a\u0084\u0002²\u0006\f\u0010j\u001a\u00020i8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "<init>", "()V", "", "onPause", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "librarySectionPosition", "", "title", "navigateToUserLibrarySections", "(ILjava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;", "sectionId", "uiIndex", "addTrackToEditSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;I)V", "removeTrackFromEditSession", "isItemInSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;", "mediaEntityId", "uiPosition", "uncheckCheckboxItemAtPosition", "(Ljava/lang/String;I)V", "onBackPressed", "()Z", "playPausePreview", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;)V", "Landroidx/lifecycle/e0$c;", "getViewModelFactory", "()Landroidx/lifecycle/e0$c;", "initializeVm", "resetPreviewState", "updateArgs", "", "suggested", "liked", "recentlyPlayed", "replayedTracks", "LJ9/a;", "editSession", "showRecommendations", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V", "save", "saveAllActiveSubsessions", "(Z)V", "savePlaylist", "showUpdatedPlaylist", "navigateToSearch", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel$delegate", "Lai/k;", "getMViewModel", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel", "Lcom/apple/android/music/collection/DialogFlowViewModel;", "playlistFlowViewModel$delegate", "getPlaylistFlowViewModel", "()Lcom/apple/android/music/collection/DialogFlowViewModel;", "playlistFlowViewModel", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "mEpoxyCtrl", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "Lq8/D5;", "mBinding", "Lq8/D5;", "Lb8/c;", "previewPlayer", "Lb8/c;", "Landroidx/lifecycle/K;", "mPlaylistEditSessionObserver", "Landroidx/lifecycle/K;", "", "mSuggestedTracksObserver", "mLikedTracksObserver", "mRecentlyPlayedTracksObserver", "mMostReplayedTracksObserver", "com/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e", "previewPlayerProgressListener", "Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;", "Companion", "a", "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMusicPickerSheetFragment extends com.apple.android.music.common.BaseActivityFragment implements com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.a Companion = null;
    private static final java.lang.String TAG = null;
    private p338q8.D5 mBinding;
    private com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController mEpoxyCtrl;
    private androidx.lifecycle.K<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> mLikedTracksObserver;
    private androidx.lifecycle.K<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> mMostReplayedTracksObserver;
    private androidx.lifecycle.K<java.lang.Boolean> mPlaylistEditSessionObserver;
    private androidx.lifecycle.K<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> mRecentlyPlayedTracksObserver;
    private androidx.lifecycle.K<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> mSuggestedTracksObserver;
    private final p020ai.k mViewModel$delegate;
    private final p020ai.k playlistFlowViewModel$delegate;
    private p032b8.c previewPlayer;
    private final com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.e previewPlayerProgressListener;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38599a;

        public b(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38599a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = r0.f38599a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38600a;

        public c(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38600a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = r0.f38600a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38601a;

        public d(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38601a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1 = r1.f38601a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements b8.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38602a;

        public e(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38602a = r1
                return
        }

        @Override // b8.c.a
        public final void a(float r4) {
                r3 = this;
                java.lang.String r0 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.access$getTAG$cp()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Preview player progress updates "
                r1.<init>(r2)
                r1.append(r4)
                java.lang.String r1 = r1.toString()
                com.google.android.exoplayer2.util.Log.d(r0, r1)
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r3 = r3.f38602a
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.access$getMViewModel(r3)
                r3.updatePreviewPlayProgress(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$savePlaylist$1", f = "AddMusicPickerSheetFragment.kt", l = {302, 312}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.O f38604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38605c;

        public f(Nj.O r1, com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f38604b = r1
                r0.f38605c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$f r2 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$f
                Nj.O r0 = r1.f38604b
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1 = r1.f38605c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$f r0 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f38603a
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r2 = r6.f38605c
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1b
                if (r1 != r4) goto L13
                p020ai.r.b(r7)
                goto L58
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L1f
                goto L38
            L1f:
                r6 = move-exception
                goto L45
            L21:
                p020ai.r.b(r7)
                Nj.O r7 = r6.f38604b
                boolean r1 = r7.isActive()
                if (r1 == 0) goto L4f
                r2.showLoader(r5)     // Catch: java.lang.Throwable -> L1f
                r6.f38603a = r5     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r6 = r7.O(r6)     // Catch: java.lang.Throwable -> L1f
                if (r6 != r0) goto L38
                goto L57
            L38:
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.access$showUpdatedPlaylist(r2)     // Catch: java.lang.Throwable -> L1f
                boolean r6 = r2.isAdded()
                if (r6 == 0) goto L5b
                r2.showLoader(r3)
                goto L5b
            L45:
                boolean r7 = r2.isAdded()
                if (r7 == 0) goto L4e
                r2.showLoader(r3)
            L4e:
                throw r6
            L4f:
                r6.f38603a = r4
                java.lang.Object r6 = r7.O(r6)
                if (r6 != r0) goto L58
            L57:
                return r0
            L58:
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.access$showUpdatedPlaylist(r2)
            L5b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$savePlaylist$result$1", f = "AddMusicPickerSheetFragment.kt", l = {296}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38607b;

        public g(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.g> r2) {
                r0 = this;
                r0.f38607b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$g r1 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$g
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = r0.f38607b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$g r0 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f38606a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2d
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r4 = r3.f38607b
                com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r4 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.access$getMViewModel(r4)
                J9.a r4 = r4.getEditPlaylistSession()
                if (r4 == 0) goto L30
                r3.f38606a = r2
                java.lang.Object r4 = r4.x(r3)
                if (r4 != r0) goto L2d
                return r0
            L2d:
                com.apple.android.medialibrary.results.c r4 = (com.apple.android.medialibrary.results.c) r4
                return r4
            L30:
                r3 = 0
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38608a;

        public h(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38608a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = r0.f38608a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38609a;

        public i(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38609a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = r0.f38609a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38610a;

        public j(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38610a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1 = r1.f38610a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38611a;

        public k(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38611a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = r0.f38611a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.k f38612a;

        public l(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.k r1) {
                r0 = this;
                r0.f38612a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$k r0 = r0.f38612a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38613a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f38613a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38613a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38614a;

        public n(p020ai.k r1) {
                r0 = this;
                r0.f38614a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38614a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38615a;

        public o(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38615a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = r0.f38615a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38616a;

        public p(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38616a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0 = r0.f38616a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment f38617a;

        public q(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1) {
                r0 = this;
                r0.f38617a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r1 = r1.f38617a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$a r0 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.Companion = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment> r1 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.TAG = r0
            return
    }

    public AddMusicPickerSheetFragment() {
            r6 = this;
            r6.<init>()
            N5.T r0 = new N5.T
            r1 = 4
            r0.<init>(r6, r1)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$k r1 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$k
            r1.<init>(r6)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$l r3 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$l
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel> r3 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$m r4 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$m
            r4.<init>(r1)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$n r5 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$n
            r5.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r3, r4, r5, r0)
            r6.mViewModel$delegate = r0
            java.lang.Class<com.apple.android.music.collection.DialogFlowViewModel> r0 = com.apple.android.music.collection.DialogFlowViewModel.class
            vi.d r0 = r2.b(r0)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$h r1 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$h
            r1.<init>(r6)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$i r2 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$i
            r2.<init>(r6)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$j r3 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$j
            r3.<init>(r6)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r0, r1, r2, r3)
            r6.playlistFlowViewModel$delegate = r0
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$e r0 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$e
            r0.<init>(r6)
            r6.previewPlayerProgressListener = r0
            return
    }

    public static final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel access$getMViewModel(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0) {
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r0.getMViewModel()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.TAG
            return r0
    }

    public static final /* synthetic */ void access$showUpdatedPlaylist(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0) {
            r0.showUpdatedPlaylist()
            return
    }

    private final com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel getMViewModel() {
            r0 = this;
            ai.k r0 = r0.mViewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel) r0
            return r0
    }

    private final com.apple.android.music.collection.DialogFlowViewModel getPlaylistFlowViewModel() {
            r0 = this;
            ai.k r0 = r0.playlistFlowViewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.DialogFlowViewModel r0 = (com.apple.android.music.collection.DialogFlowViewModel) r0
            return r0
    }

    private final androidx.lifecycle.e0.c getViewModelFactory() {
            r2 = this;
            ic.a r0 = new ic.a
            androidx.fragment.app.t r1 = r2.getActivity()
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r2.metricsPageRenderEvent
            r0.<init>(r1, r2)
            return r0
    }

    private final void initializeVm() {
            r11 = this;
            android.os.Bundle r0 = r11.getArguments()
            r1 = 0
            r3 = 0
            if (r0 == 0) goto L15
            java.lang.String r4 = "intent_key_edit_playlist_item_id"
            long r4 = r0.getLong(r4, r1)
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r5 = r0
            goto L16
        L15:
            r5 = r3
        L16:
            android.os.Bundle r0 = r11.getArguments()
            if (r0 == 0) goto L22
            java.lang.String r4 = "intent_key_new_playlist_parent_pid"
            long r1 = r0.getLong(r4, r1)
        L22:
            r9 = r1
            android.os.Bundle r0 = r11.getArguments()
            if (r0 == 0) goto L30
            java.lang.String r1 = "intent_key_edit_playlist_item"
            java.io.Serializable r0 = r0.getSerializable(r1)
            goto L31
        L30:
            r0 = r3
        L31:
            boolean r1 = r0 instanceof com.apple.android.music.model.Playlist
            if (r1 == 0) goto L38
            com.apple.android.music.model.Playlist r0 = (com.apple.android.music.model.Playlist) r0
            goto L39
        L38:
            r0 = r3
        L39:
            android.content.Context r1 = r11.getContext()
            boolean r6 = M9.p.k(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r4 = r11.getMViewModel()
            android.os.Bundle r7 = r11.getArguments()
            if (r0 == 0) goto L4f
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r0)
        L4f:
            r8 = r3
            r4.setArgs(r5, r6, r7, r8, r9)
            return
    }

    private static final androidx.lifecycle.e0.c mViewModel_delegate$lambda$0(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0) {
            androidx.lifecycle.e0$c r0 = r0.getViewModelFactory()
            return r0
    }

    private final void navigateToSearch() {
            r6 = this;
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r6, r2)
            int r0 = r6.numOfFragmentsToPop
            int r0 = r0 + 1
            java.lang.String r1 = "intent_key_fragments_to_pop"
            r2.putInt(r1, r0)
            O4.w r0 = E1.M.g(r6)
            r3 = 0
            r4 = 0
            r1 = 2131364144(0x7f0a0930, float:1.8348117E38)
            r5 = 12
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
    }

    private static final com.apple.android.music.common.ActivityViewModel navigateToUserLibrarySections$lambda$17(p020ai.k<? extends com.apple.android.music.common.ActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            return r0
    }

    private static final void onCreate$lambda$4(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r6, boolean r7) {
            r0 = 1
            if (r7 != r0) goto L94
            java.lang.String r7 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.TAG
            java.lang.String r0 = "Playlist edit session is created."
            com.google.android.exoplayer2.util.Log.d(r7, r0)
            r6.updateArgs()
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            J9.a r7 = r7.getEditPlaylistSession()
            if (r7 == 0) goto L1e
            J6.f$a r0 = J6.f.a.PLAYLIST_NAME
            java.lang.String r7 = r7.getPlaylistProperty(r0)
            goto L1f
        L1e:
            r7 = 0
        L1f:
            if (r7 == 0) goto L3b
            int r0 = r7.length()
            if (r0 != 0) goto L28
            goto L3b
        L28:
            com.apple.android.music.collection.DialogFlowViewModel r0 = r6.getPlaylistFlowViewModel()
            r1 = 2132019189(0x7f1407f5, float:1.9676706E38)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r7 = r6.getString(r1, r7)
            r0.notifyPromptMessage(r7)
            goto L49
        L3b:
            com.apple.android.music.collection.DialogFlowViewModel r7 = r6.getPlaylistFlowViewModel()
            r0 = 2132019190(0x7f1407f6, float:1.9676708E38)
            java.lang.String r0 = r6.getString(r0)
            r7.notifyPromptMessage(r0)
        L49:
            r6.setEditSessionBannerText()
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getSuggestedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r1 = r7
            java.util.List r1 = (java.util.List) r1
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getLikedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r2 = r7
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getRecentlyPlayedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r3 = r7
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getReplayTracksResult()
            java.lang.Object r7 = r7.getValue()
            r4 = r7
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            J9.a r5 = r7.getEditPlaylistSession()
            r0 = r6
            r0.showRecommendations(r1, r2, r3, r4, r5)
        L94:
            return
    }

    private static final void onCreate$lambda$5(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r7, java.util.List r8) {
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L46
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
            goto L46
        Lc:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getSuggestedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r2 = r0
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getRecentlyPlayedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r4 = r0
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getReplayTracksResult()
            java.lang.Object r0 = r0.getValue()
            r5 = r0
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            J9.a r6 = r0.getEditPlaylistSession()
            r1 = r7
            r3 = r8
            r1.showRecommendations(r2, r3, r4, r5, r6)
        L46:
            return
    }

    private static final void onCreate$lambda$6(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r7, java.util.List r8) {
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L46
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
            goto L46
        Lc:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getLikedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r3 = r0
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getRecentlyPlayedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r4 = r0
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getReplayTracksResult()
            java.lang.Object r0 = r0.getValue()
            r5 = r0
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            J9.a r6 = r0.getEditPlaylistSession()
            r1 = r7
            r2 = r8
            r1.showRecommendations(r2, r3, r4, r5, r6)
        L46:
            return
    }

    private static final void onCreate$lambda$7(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r7, java.util.List r8) {
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L46
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
            goto L46
        Lc:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getSuggestedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r2 = r0
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getLikedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r3 = r0
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getReplayTracksResult()
            java.lang.Object r0 = r0.getValue()
            r5 = r0
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            J9.a r6 = r0.getEditPlaylistSession()
            r1 = r7
            r4 = r8
            r1.showRecommendations(r2, r3, r4, r5, r6)
        L46:
            return
    }

    private static final void onCreate$lambda$8(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r7, java.util.List r8) {
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L46
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
            goto L46
        Lc:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getSuggestedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r2 = r0
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getLikedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r3 = r0
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            androidx.lifecycle.H r0 = r0.getRecentlyPlayedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r4 = r0
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            J9.a r6 = r0.getEditPlaylistSession()
            r1 = r7
            r5 = r8
            r1.showRecommendations(r2, r3, r4, r5, r6)
        L46:
            return
    }

    private static final void onViewCreated$lambda$10(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0, android.view.View r1) {
            r0.navigateToSearch()
            return
    }

    public static /* synthetic */ void r1(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0, boolean r1) {
            onCreate$lambda$4(r0, r1)
            return
    }

    private final void resetPreviewState() {
            r3 = this;
            b8.c r0 = r3.previewPlayer
            if (r0 == 0) goto L3a
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r3.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getItemPreviewed()
            if (r1 == 0) goto L3a
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r3.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getItemPreviewed()
            if (r1 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L23
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.setPreviewPlaying(r2)
        L23:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r3.getMViewModel()
            r2 = 0
            r1.setItemPreviewed(r2)
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r1 = r0.f35390b
            r1.stop()
            r0.c()
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = r3.getMViewModel()
            r3.refreshTrackModels()
        L3a:
            return
    }

    public static /* synthetic */ androidx.lifecycle.e0.c s1(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0) {
            androidx.lifecycle.e0$c r0 = mViewModel_delegate$lambda$0(r0)
            return r0
    }

    private final void saveAllActiveSubsessions(boolean r2) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L19
            J9.a r0 = r1.getPlaylistSession()
            if (r0 == 0) goto L19
            if (r2 == 0) goto L14
            r2 = 61
            r1.notifyActivityOfEvent(r2)
            return
        L14:
            r2 = 62
            r1.notifyActivityOfEvent(r2)
        L19:
            return
    }

    private final void savePlaylist() {
            r6 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L31
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L31
            androidx.lifecycle.x r0 = E.a.g(r6)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$g r2 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$g
            r3 = 0
            r2.<init>(r6, r3)
            r4 = 2
            Nj.O r0 = Nj.C1699g.a(r0, r1, r3, r2, r4)
            androidx.lifecycle.x r1 = E.a.g(r6)
            Oj.e r2 = Uj.q.f22955a
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$f r5 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$f
            r5.<init>(r0, r6, r3)
            Nj.C1699g.c(r1, r2, r3, r5, r4)
            return
        L31:
            androidx.fragment.app.t r6 = r6.requireActivity()
            com.apple.android.music.common.r.u0(r6)
            return
    }

    private final void showRecommendations(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4, J9.a r5) {
            r0 = this;
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r0 = r0.mEpoxyCtrl
            if (r0 == 0) goto L7
            r0.setData(r1, r2, r3, r4, r5)
        L7:
            return
    }

    private final void showUpdatedPlaylist() {
            r3 = this;
            com.apple.android.music.viewmodel.c r0 = r3.notifyActivityOfChanges()
            if (r0 == 0) goto Lf
            r1 = 57
            J9.a r2 = r3.getPlaylistSession()
            r0.postEvent(r1, r2)
        Lf:
            O4.w r0 = E1.M.g(r3)
            r1 = 2131361879(0x7f0a0057, float:1.8343523E38)
            r2 = 1
            r0.g(r1, r2)
            r0 = 82
            r1 = 0
            r3.notifyActivityOfEvent(r0, r1)
            r0 = 0
            r3.setAddMusicMode(r0)
            return
    }

    public static /* synthetic */ void t1(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0, java.util.List r1) {
            onCreate$lambda$8(r0, r1)
            return
    }

    public static /* synthetic */ void u1(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0, java.util.List r1) {
            onCreate$lambda$7(r0, r1)
            return
    }

    private final void updateArgs() {
            r4 = this;
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$o r1 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$o
            r1.<init>(r4)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$p r2 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$p
            r2.<init>(r4)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$q r3 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$q
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r4.getMViewModel()
            J9.a r1 = r1.getEditPlaylistSession()
            r2 = 56
            r4.notifyActivityOfEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = updateArgs$lambda$16(r0)
            r0.initializeSubsessionTrackCount()
            r0 = 1
            r4.setAddMusicMode(r0)
            return
    }

    private static final com.apple.android.music.common.ActivityViewModel updateArgs$lambda$16(p020ai.k<? extends com.apple.android.music.common.ActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            return r0
    }

    public static /* synthetic */ void v1(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0, java.util.List r1) {
            onCreate$lambda$5(r0, r1)
            return
    }

    public static /* synthetic */ void w1(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0, java.util.List r1) {
            onCreate$lambda$6(r0, r1)
            return
    }

    public static /* synthetic */ void x1(com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r0, android.view.View r1) {
            onViewCreated$lambda$10(r0, r1)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public void addTrackToEditSession(com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r8, int r9) {
            r6 = this;
            java.lang.String r9 = "mediaEntity"
            kotlin.jvm.internal.l.g(r7, r9)
            java.lang.String r9 = "sectionId"
            kotlin.jvm.internal.l.g(r8, r9)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r9 = r6.getMViewModel()
            J9.a r9 = r9.getEditPlaylistSession()
            if (r9 == 0) goto L4d
            boolean r9 = r9.f(r7)
            if (r9 != 0) goto L4d
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r9 = r6.getMViewModel()
            J9.a r9 = r9.getEditPlaylistSession()
            if (r9 == 0) goto L2b
            r0 = 0
            r1 = 0
            r2 = 14
            J9.a.e(r9, r7, r0, r1, r2)
        L2b:
            java.lang.String r9 = r7.catalogId()
            if (r9 == 0) goto L3c
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r6.getMViewModel()
            java.util.Set r0 = r0.getSelectedItemIds()
            r0.add(r9)
        L3c:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r9 = r6.getMViewModel()
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r9 = r9.getSuggestionsDataImpressions()
            if (r9 == 0) goto L4d
            java.lang.String r8 = r8.getTitle()
            r9.addSelectedSuggestion(r7, r8)
        L4d:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getSuggestedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r1 = r7
            java.util.List r1 = (java.util.List) r1
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getLikedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r2 = r7
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getRecentlyPlayedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r3 = r7
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getReplayTracksResult()
            java.lang.Object r7 = r7.getValue()
            r4 = r7
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            J9.a r5 = r7.getEditPlaylistSession()
            r0 = r6
            r0.showRecommendations(r1, r2, r3, r4, r5)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public java.lang.Boolean isItemInSession(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r2.getMViewModel()
            java.util.Set r0 = r0.getSelectedItemIds()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r1 = r3.getId()
            boolean r0 = p042bi.v.T(r0, r1)
            if (r0 == 0) goto L1c
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L1c:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r2.getMViewModel()
            J9.a r2 = r2.getEditPlaylistSession()
            if (r2 == 0) goto L2f
            boolean r2 = r2.f(r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L2f:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public void navigateToUserLibrarySections(int r8, java.lang.String r9) {
            r7 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r7.getMViewModel()
            r0.saveSuggestedItemsImpressions()
            r7.resetPreviewState()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$b r1 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$b
            r1.<init>(r7)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$c r2 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$c
            r2.<init>(r7)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$d r3 = new com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$d
            r3.<init>(r7)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r0, r1, r2, r3)
            com.apple.android.music.common.ActivityViewModel r0 = navigateToUserLibrarySections$lambda$17(r0)
            r0.initializeSubsessionTrackCount()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.RECENTLY_ADDED
            int r0 = r0.getPosition()
            if (r8 != r0) goto L4b
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r7, r3)
            java.lang.String r8 = "titleOfPage"
            r3.putString(r8, r9)
            r8 = 2131363544(0x7f0a06d8, float:1.83469E38)
        L49:
            r2 = r8
            goto L65
        L4b:
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r7, r3)
            java.lang.String r0 = "intent_key_library_detail_pagetype_position"
            r3.putInt(r0, r8)
            java.lang.String r8 = "intent_key_library_detail_title"
            r3.putString(r8, r9)
            int r8 = r7.numOfFragmentsToPop
            int r8 = r8 + 1
            java.lang.String r9 = "intent_key_fragments_to_pop"
            r3.putInt(r9, r8)
            r8 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            goto L49
        L65:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r8 = r7.getMViewModel()
            J9.a r8 = r8.getEditPlaylistSession()
            if (r8 == 0) goto L78
            int r8 = r8.numOfItems()
            java.lang.String r9 = "intent_key_playlist_track_count"
            r3.putInt(r9, r8)
        L78:
            android.os.Bundle r8 = r7.getArguments()
            java.lang.String r9 = "intent_key_is_editing_collaboration_playlist"
            if (r8 == 0) goto L85
            boolean r8 = r8.getBoolean(r9)
            goto L86
        L85:
            r8 = 0
        L86:
            r3.putBoolean(r9, r8)
            r7.setEditSessionBannerText()
            O4.w r1 = E1.M.g(r7)
            r4 = 0
            r5 = 0
            r6 = 12
            M9.p.p(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public boolean onBackPressed() {
            r5 = this;
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.TAG
            java.lang.String r1 = "onBackPressed()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            com.apple.android.music.common.views.Loader r1 = r5.getLoader()
            boolean r1 = r1.isShown()
            r2 = 1
            if (r1 == 0) goto L13
            goto L5d
        L13:
            r1 = 0
            r5.saveAllActiveSubsessions(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = r5.getMViewModel()
            r3.saveSuggestedItemsImpressions()
            boolean r3 = super.onBackPressed()
            if (r3 != 0) goto L5d
            android.os.Bundle r3 = r5.getArguments()
            if (r3 == 0) goto L45
            java.lang.String r4 = "intent_key_is_dialog_flow_origin"
            boolean r3 = r3.getBoolean(r4)
            if (r3 != r2) goto L45
            java.lang.String r3 = "onBackPressed(): fragment is the origin of the playlist edit flow. OK to end playlist session now"
            com.google.android.exoplayer2.util.Log.i(r0, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            J9.a r0 = r0.getEditPlaylistSession()
            r3 = 57
            r5.notifyActivityOfEvent(r3, r0)
            goto L4a
        L45:
            java.lang.String r3 = "onBackPressed(): fragment is NOT the origin of the playlist edit flow. Keep playlist session open, and do NOT end it."
            com.google.android.exoplayer2.util.Log.i(r0, r3)
        L4a:
            r5.setAddMusicMode(r1)
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L5a
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 != r2) goto L5a
            goto L5d
        L5a:
            r5.finish()
        L5d:
            return r2
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            com.apple.android.music.collection.mediaapi.fragment.b r2 = new com.apple.android.music.collection.mediaapi.fragment.b
            r0 = 0
            r2.<init>(r1, r0)
            r1.mPlaylistEditSessionObserver = r2
            com.apple.android.music.collection.mediaapi.fragment.c r2 = new com.apple.android.music.collection.mediaapi.fragment.c
            r2.<init>(r1, r0)
            r1.mLikedTracksObserver = r2
            com.apple.android.music.collection.mediaapi.fragment.d r2 = new com.apple.android.music.collection.mediaapi.fragment.d
            r2.<init>(r1, r0)
            r1.mSuggestedTracksObserver = r2
            com.apple.android.music.collection.mediaapi.fragment.e r2 = new com.apple.android.music.collection.mediaapi.fragment.e
            r2.<init>(r1, r0)
            r1.mRecentlyPlayedTracksObserver = r2
            X8.u r2 = new X8.u
            r0 = 2
            r2.<init>(r1, r0)
            r1.mMostReplayedTracksObserver = r2
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            r2.initializeVm()
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131559012(0x7f0d0264, float:1.8743356E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.D5 r3 = (p338q8.D5) r3
            r2.mBinding = r3
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r3 = new com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController
            androidx.fragment.app.t r4 = r2.requireActivity()
            java.lang.String r5 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r5 = r2.getMViewModel()
            androidx.lifecycle.C r0 = r2.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r3.<init>(r4, r5, r0, r2)
            q8.D5 r4 = r2.mBinding
            r5 = 0
            java.lang.String r0 = "mBinding"
            if (r4 == 0) goto L52
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r4 = r4.f69760X
            r4.setController(r3)
            r2.mEpoxyCtrl = r3
            q8.D5 r2 = r2.mBinding
            if (r2 == 0) goto L4e
            android.view.View r2 = r2.f30564d
            java.lang.String r3 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
        L4e:
            kotlin.jvm.internal.l.m(r0)
            throw r5
        L52:
            kotlin.jvm.internal.l.m(r0)
            throw r5
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r1 = this;
            super.onDestroyView()
            b8.c r1 = r1.previewPlayer
            if (r1 == 0) goto L12
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r1.f35390b
            r0.stop()
            r1.c()
            r1.b()
        L12:
            return
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b r1, java.lang.Object r2) {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(android.view.MenuItem r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.getItemId()
            r1 = 16908332(0x102002c, float:2.3877352E-38)
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L7b
            r1 = 2131363698(0x7f0a0772, float:1.8347212E38)
            if (r0 == r1) goto L1a
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
        L1a:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r5 = r4.getMViewModel()
            J9.a r5 = r5.getEditPlaylistSession()
            if (r5 == 0) goto L73
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r5 = r4.getMViewModel()
            J9.a r5 = r5.getEditPlaylistSession()
            r0 = 0
            if (r5 == 0) goto L34
            J9.a$c r5 = r5.y()
            goto L35
        L34:
            r5 = r0
        L35:
            J9.a$c r1 = J9.a.c.SAVING
            if (r5 == r1) goto L73
            r4.saveAllActiveSubsessions(r3)
            android.os.Bundle r5 = r4.getArguments()
            if (r5 == 0) goto L4e
            java.lang.String r1 = "intent_key_is_dialog_flow_origin"
            boolean r5 = r5.getBoolean(r1)
            if (r5 != r3) goto L4e
            r4.savePlaylist()
            goto L73
        L4e:
            android.os.Bundle r5 = r4.getArguments()
            if (r5 == 0) goto L5a
            java.lang.String r0 = "pl_edit_launchMode"
            java.io.Serializable r0 = r5.getSerializable(r0)
        L5a:
            com.apple.android.music.utils.w0 r5 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
            if (r0 != r5) goto L69
            O4.w r5 = E1.M.g(r4)
            r0 = 2131361920(0x7f0a0080, float:1.8343606E38)
            r5.g(r0, r2)
            goto L73
        L69:
            O4.w r5 = E1.M.g(r4)
            r0 = 2131361926(0x7f0a0086, float:1.8343618E38)
            r5.g(r0, r2)
        L73:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r4 = r4.getMViewModel()
            r4.saveSuggestedItemsImpressions()
            return r3
        L7b:
            r4.saveAllActiveSubsessions(r2)
            r4.onBackPressed()
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onPause() {
            r2 = this;
            super.onPause()
            java.lang.String r0 = "Playlist Flow"
            java.lang.String r1 = "onpause called from Picker sheet fragment"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            r2.resetPreviewState()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            android.os.Bundle r2 = r1.getArguments()
            r3 = 0
            if (r2 == 0) goto L15
            java.lang.String r0 = "intent_key_fragments_to_pop"
            int r3 = r2.getInt(r0, r3)
        L15:
            r1.numOfFragmentsToPop = r3
            b8.c r2 = new b8.c
            androidx.fragment.app.t r3 = r1.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment$e r0 = r1.previewPlayerProgressListener
            r2.<init>(r3, r0)
            r1.previewPlayer = r2
            q8.D5 r2 = r1.mBinding
            if (r2 == 0) goto La1
            q8.R1 r2 = r2.f69761Y
            com.apple.android.music.common.views.CustomTextView r2 = r2.f70978Y
            com.apple.android.music.collection.mediaapi.fragment.a r3 = new com.apple.android.music.collection.mediaapi.fragment.a
            r0 = 0
            r3.<init>(r1, r0)
            r2.setOnClickListener(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r2 = r1.getMViewModel()
            r2.updateLibrarySectionsEmptyStatus()
            androidx.lifecycle.K<java.lang.Boolean> r2 = r1.mPlaylistEditSessionObserver
            if (r2 == 0) goto L54
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = r1.getMViewModel()
            androidx.lifecycle.H r3 = r3.createEditSessionForPlaylist()
            androidx.lifecycle.C r0 = r1.getViewLifecycleOwner()
            r3.observe(r0, r2)
        L54:
            androidx.lifecycle.K<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r1.mLikedTracksObserver
            if (r2 == 0) goto L67
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = r1.getMViewModel()
            androidx.lifecycle.H r3 = r3.getLikedTracksResult()
            androidx.lifecycle.C r0 = r1.getViewLifecycleOwner()
            r3.observe(r0, r2)
        L67:
            androidx.lifecycle.K<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r1.mRecentlyPlayedTracksObserver
            if (r2 == 0) goto L7a
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = r1.getMViewModel()
            androidx.lifecycle.H r3 = r3.getRecentlyPlayedTracksResult()
            androidx.lifecycle.C r0 = r1.getViewLifecycleOwner()
            r3.observe(r0, r2)
        L7a:
            androidx.lifecycle.K<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r1.mSuggestedTracksObserver
            if (r2 == 0) goto L8d
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = r1.getMViewModel()
            androidx.lifecycle.H r3 = r3.getSuggestedTracksResult()
            androidx.lifecycle.C r0 = r1.getViewLifecycleOwner()
            r3.observe(r0, r2)
        L8d:
            androidx.lifecycle.K<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r1.mMostReplayedTracksObserver
            if (r2 == 0) goto La0
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = r1.getMViewModel()
            androidx.lifecycle.H r3 = r3.getReplayTracksResult()
            androidx.lifecycle.C r1 = r1.getViewLifecycleOwner()
            r3.observe(r1, r2)
        La0:
            return
        La1:
            java.lang.String r1 = "mBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public void playPausePreview(com.apple.android.music.mediaapi.models.MediaEntity r6, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r7) {
            r5 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "sectionId"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            r1 = 1
            if (r0 != 0) goto L73
            boolean r0 = r5.shouldAllowPreviewPlayForItem(r6)
            if (r0 != 0) goto L1d
            goto Le0
        L1d:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            if (r0 == 0) goto L28
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.setPreviewPlaying(r2)
        L28:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            if (r0 == 0) goto L38
            r2 = 1036831949(0x3dcccccd, float:0.1)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0.setPreviewProgress(r2)
        L38:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            r0.setItemPreviewed(r6)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r0 = r0.getSuggestionsDataImpressions()
            if (r0 == 0) goto L50
            java.lang.String r7 = r7.getTitle()
            r0.addSuggestionPreviewed(r6, r1, r7)
        L50:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L16e
            java.util.List r6 = r6.getPreviews()
            if (r6 == 0) goto L16e
            java.lang.Object r6 = p042bi.v.d0(r6)
            com.apple.android.music.mediaapi.models.internals.Preview r6 = (com.apple.android.music.mediaapi.models.internals.Preview) r6
            if (r6 == 0) goto L16e
            java.lang.String r6 = r6.getUrl()
            if (r6 == 0) goto L16e
            b8.c r7 = r5.previewPlayer
            if (r7 == 0) goto L16e
            r7.a(r6)
            goto L16e
        L73:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            r2 = 0
            r3 = 0
            if (r0 == 0) goto Lda
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getId()
            goto L8f
        L8e:
            r0 = r3
        L8f:
            java.lang.String r4 = r6.getId()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            if (r0 == 0) goto Lda
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r6 = r5.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getItemPreviewed()
            if (r6 == 0) goto Lae
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto Lae
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.setPreviewPlaying(r7)
        Lae:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r6 = r5.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getItemPreviewed()
            if (r6 == 0) goto Lc5
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto Lc5
            java.lang.Float r7 = java.lang.Float.valueOf(r2)
            r6.setPreviewProgress(r7)
        Lc5:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r6 = r5.getMViewModel()
            r6.setItemPreviewed(r3)
            b8.c r6 = r5.previewPlayer
            if (r6 == 0) goto L16e
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r7 = r6.f35390b
            r7.stop()
            r6.c()
            goto L16e
        Lda:
            boolean r0 = r5.shouldAllowPreviewPlayForItem(r6)
            if (r0 != 0) goto Le1
        Le0:
            return
        Le1:
            b8.c r0 = r5.previewPlayer
            if (r0 == 0) goto Lea
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r0.f35390b
            r0.stop()
        Lea:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto Lff
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lff
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r0.setPreviewPlaying(r4)
        Lff:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L116
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L116
            java.lang.Float r4 = java.lang.Float.valueOf(r2)
            r0.setPreviewProgress(r4)
        L116:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            r0.setItemPreviewed(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r5.getMViewModel()
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r0 = r0.getSuggestionsDataImpressions()
            if (r0 == 0) goto L12e
            java.lang.String r7 = r7.getTitle()
            r0.addSuggestionPreviewed(r6, r1, r7)
        L12e:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 == 0) goto L139
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.setPreviewPlaying(r0)
        L139:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 == 0) goto L146
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            r7.setPreviewProgress(r0)
        L146:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 == 0) goto L167
            java.util.List r7 = r7.getPreviews()
            if (r7 == 0) goto L167
            java.lang.Object r7 = p042bi.v.d0(r7)
            com.apple.android.music.mediaapi.models.internals.Preview r7 = (com.apple.android.music.mediaapi.models.internals.Preview) r7
            if (r7 == 0) goto L167
            java.lang.String r7 = r7.getUrl()
            if (r7 == 0) goto L167
            b8.c r0 = r5.previewPlayer
            if (r0 == 0) goto L167
            r0.a(r7)
        L167:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r5.getMViewModel()
            r7.setItemPreviewed(r6)
        L16e:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r5 = r5.getMViewModel()
            r5.refreshTrackModels()
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a
    public void removeTrackFromEditSession(com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r8, int r9) {
            r6 = this;
            java.lang.String r9 = "mediaEntity"
            kotlin.jvm.internal.l.g(r7, r9)
            java.lang.String r9 = "sectionId"
            kotlin.jvm.internal.l.g(r8, r9)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r9 = r6.getMViewModel()
            J9.a r9 = r9.getEditPlaylistSession()
            if (r9 == 0) goto L4b
            boolean r9 = r9.f(r7)
            r0 = 1
            if (r9 != r0) goto L4b
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r9 = r6.getMViewModel()
            J9.a r9 = r9.getEditPlaylistSession()
            if (r9 == 0) goto L29
            r0 = 0
            r9.n(r7, r0)
        L29:
            java.lang.String r9 = r7.catalogId()
            if (r9 == 0) goto L3a
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r6.getMViewModel()
            java.util.Set r0 = r0.getSelectedItemIds()
            r0.remove(r9)
        L3a:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r9 = r6.getMViewModel()
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r9 = r9.getSuggestionsDataImpressions()
            if (r9 == 0) goto L4b
            java.lang.String r8 = r8.name()
            r9.addSelectedSuggestion(r7, r8)
        L4b:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getSuggestedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r1 = r7
            java.util.List r1 = (java.util.List) r1
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getLikedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r2 = r7
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getRecentlyPlayedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r3 = r7
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getReplayTracksResult()
            java.lang.Object r7 = r7.getValue()
            r4 = r7
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            J9.a r5 = r7.getEditPlaylistSession()
            r0 = r6
            r0.showRecommendations(r1, r2, r3, r4, r5)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public void uncheckCheckboxItemAtPosition(java.lang.String r7, int r8) {
            r6 = this;
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.TAG
            boolean r1 = r6.isAddMusicMode()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "uncheckCheckboxItemAtPosition isAddMusicMode: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = " mediaEntityId: "
            r2.append(r1)
            r2.append(r7)
            java.lang.String r1 = " uiPosition: "
            r2.append(r1)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            com.google.android.exoplayer2.util.Log.d(r0, r8)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r8 = r6.getMViewModel()
            java.util.Set r8 = r8.getSelectedItemIds()
            java.util.Collection r8 = (java.util.Collection) r8
            java.util.Collection r8 = kotlin.jvm.internal.J.a(r8)
            r8.remove(r7)
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getSuggestedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r1 = r7
            java.util.List r1 = (java.util.List) r1
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getLikedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r2 = r7
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getRecentlyPlayedTracksResult()
            java.lang.Object r7 = r7.getValue()
            r3 = r7
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            androidx.lifecycle.H r7 = r7.getReplayTracksResult()
            java.lang.Object r7 = r7.getValue()
            r4 = r7
            java.util.List r4 = (java.util.List) r4
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r7 = r6.getMViewModel()
            J9.a r5 = r7.getEditPlaylistSession()
            r0 = r6
            r0.showRecommendations(r1, r2, r3, r4, r5)
            return
    }
}
