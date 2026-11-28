package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\u0081\u0001\b\u0007\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0085\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010$J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0005J\u0011\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\b2\u0006\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010\u0005J\u000f\u0010I\u001a\u00020\"H\u0016¢\u0006\u0004\bI\u0010$J\u000f\u0010J\u001a\u00020\bH\u0016¢\u0006\u0004\bJ\u0010\u0005J\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020\"H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\"H\u0016¢\u0006\u0004\bN\u0010$J\u000f\u0010O\u001a\u00020\"H\u0014¢\u0006\u0004\bO\u0010$J!\u0010S\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u001f2\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010TJ\u001d\u0010W\u001a\u00020\b2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020=0UH\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\bH\u0002¢\u0006\u0004\bY\u0010\u0005J\u0019\u0010\\\u001a\u00020\b2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\bH\u0002¢\u0006\u0004\b^\u0010\u0005J\u0019\u0010a\u001a\u00020\u00062\b\u0010`\u001a\u0004\u0018\u00010_H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\bc\u00108J\u000f\u0010d\u001a\u00020\bH\u0002¢\u0006\u0004\bd\u0010\u0005R\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010eR\u0016\u0010P\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010gR$\u0010h\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001e\u0010n\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bn\u0010o\u0012\u0004\bp\u0010\u0005R\"\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050r0q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\"\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u0010w\u001a\u0004\b\u007f\u0010\u001bR\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0088\u0001²\u0006\u000e\u0010\u0087\u0001\u001a\u00030\u0086\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lo7/J;", "Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onDestroyView", "Landroid/net/Uri;", "uri", "setCroppedImage", "(Landroid/net/Uri;)V", "", "Lh8/a;", "getTitleScrollListenerViewBundles", "()Ljava/util/List;", "Lcom/apple/android/music/common/I0$b;", "getCallback", "()Lcom/apple/android/music/common/I0$b;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "", "adapterAllowsExternalRefresh", "()Z", "refreshViews", "isProcessEditPlEvents", "Lcom/apple/android/medialibrary/playlist/events/f;", "svPlaylistSessionEvent", "onSVPlaylistSessionEvent", "(Lcom/apple/android/medialibrary/playlist/events/f;)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "startActionMode", "stopActionMode", "startAddMusicMode", "Landroidx/lifecycle/C;", "lifecycleOwner", "()Landroidx/lifecycle/C;", "", "title", "titleWasChanged", "(Ljava/lang/String;)V", "view", "openKeyboardForTitle", "(Landroid/view/View;)V", "setOnCustomImageClick", "", "getDecorViewHorizontalPadding", "()I", "itemPos", "isSelected", "editPlaylistSelectItem", "(IZ)V", "Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;", "mode", "onActionItemClicked", "(Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)V", "onDestroyActionMode", "onBackPressed", "updatePlaylistArtwork", "didUserChange", "setUserChangedPlaylistVisibility", "(Z)V", "didUserChangePlaylistVisibility", "isAddMusicMode", "recyclerView", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "playlistPageController", "setupDrag", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V", "", "selected", "setControllerData", "(Ljava/util/Set;)V", "savePlaylist", "Lcom/apple/android/medialibrary/results/c;", "saveResult", "onPlaylistSaveFinished", "(Lcom/apple/android/medialibrary/results/c;)V", "showUpdatedPlaylist", "", "id", "openPlaylistBundle", "(Ljava/lang/Long;)Landroid/os/Bundle;", "setActionModeTitle", "startActionModeForDeletingTracks", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "pid", "Ljava/lang/Long;", "getPid", "()Ljava/lang/Long;", "setPid", "(Ljava/lang/Long;)V", "launchMode", "Ljava/lang/Integer;", "getLaunchMode$annotations", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "vm$delegate", "Lai/k;", "getVm", "()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "vm", "LSb/m1;", "imageSelector", "LSb/m1;", "mTitleScrollListenerContainerList$delegate", "getMTitleScrollListenerContainerList", "mTitleScrollListenerContainerList", "com/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c", "onDragCallback", "Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;", "Companion", "a", "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlaylistFragment extends com.apple.android.music.common.BaseActivityFragment implements p297o7.J, com.apple.android.music.collection.fragment.DialogHostFragment.b {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.a Companion = null;
    private static final java.lang.String TAG = "NewPlaylistFragment";
    private Sb.InterfaceC2238m1 imageSelector;
    private java.lang.Integer launchMode;
    private androidx.lifecycle.MutableLiveData<java.lang.String[]> liveImageUrls;
    private final p020ai.k mTitleScrollListenerContainerList$delegate;
    private com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.c onDragCallback;
    private java.lang.Long pid;
    private com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController playlistPageController;
    private com.airbnb.epoxy.EpoxyRecyclerView recyclerView;
    private final p020ai.k vm$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38808a = null;

        static {
                com.apple.android.music.collection.mediaapi.viewmodel.h[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITHOUT_RETRY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.b.f38808a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p082de.AbstractC4927f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38809b;

        public c(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1) {
                r0 = this;
                r0.f38809b = r1
                r1 = 10
                r0.<init>(r1)
                return
        }

        @Override // p082de.AbstractC4927f
        public final boolean X0(com.airbnb.epoxy.AbstractC3245w r1) {
                r0 = this;
                q7.f r1 = (p337q7.f) r1
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0 = r0.f38809b
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getVm(r0)
                java.util.Set r0 = r0.getSelectedItemIds()
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // p082de.AbstractC4927f
        public final void Z0(int r1, int r2, android.view.View r3, com.airbnb.epoxy.AbstractC3245w r4) {
                r0 = this;
                q7.f r4 = (p337q7.f) r4
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0 = r0.f38809b
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r3 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getPlaylistPageController$p(r0)
                if (r3 == 0) goto L2c
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getTAG$cp()
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getVm(r0)
                J9.a r0 = r0.getPlaylistSession()
                if (r0 == 0) goto L27
                int r4 = r3.getRV_POSITION_ADJUSTMENT()
                int r1 = r1 - r4
                int r3 = r3.getRV_POSITION_ADJUSTMENT()
                int r2 = r2 - r3
                r0.moveItemToIdx(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                goto L28
            L27:
                r0 = 0
            L28:
                if (r0 != 0) goto L2b
                goto L2c
            L2b:
                return
            L2c:
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$savePlaylist$1", f = "NewPlaylistFragment.kt", l = {354, 363}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f38811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Nj.O f38812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38813d;

        public d(Nj.O r1, com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f38812c = r1
                r0.f38813d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$d r2 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$d
                Nj.O r0 = r1.f38812c
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1 = r1.f38813d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$d r0 = (com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f38811b
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2 = r6.f38813d
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L1d
                if (r1 != r4) goto L15
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2 = r6.f38810a
                p020ai.r.b(r7)
                goto L63
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r6 = r6.f38810a
                p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L23
                goto L3f
            L23:
                r6 = move-exception
                goto L4e
            L25:
                p020ai.r.b(r7)
                Nj.O r7 = r6.f38812c
                boolean r1 = r7.isActive()
                if (r1 == 0) goto L58
                r2.showLoader(r5)     // Catch: java.lang.Throwable -> L23
                r6.f38810a = r2     // Catch: java.lang.Throwable -> L23
                r6.f38811b = r5     // Catch: java.lang.Throwable -> L23
                java.lang.Object r7 = r7.O(r6)     // Catch: java.lang.Throwable -> L23
                if (r7 != r0) goto L3e
                goto L62
            L3e:
                r6 = r2
            L3f:
                com.apple.android.medialibrary.results.c r7 = (com.apple.android.medialibrary.results.c) r7     // Catch: java.lang.Throwable -> L23
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$onPlaylistSaveFinished(r6, r7)     // Catch: java.lang.Throwable -> L23
                boolean r6 = r2.isAdded()
                if (r6 == 0) goto L68
                r2.showLoader(r3)
                goto L68
            L4e:
                boolean r7 = r2.isAdded()
                if (r7 == 0) goto L57
                r2.showLoader(r3)
            L57:
                throw r6
            L58:
                r6.f38810a = r2
                r6.f38811b = r4
                java.lang.Object r7 = r7.O(r6)
                if (r7 != r0) goto L63
            L62:
                return r0
            L63:
                com.apple.android.medialibrary.results.c r7 = (com.apple.android.medialibrary.results.c) r7
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$onPlaylistSaveFinished(r2, r7)
            L68:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$savePlaylist$result$1", f = "NewPlaylistFragment.kt", l = {347, 348}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38815b;

        public e(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.e> r2) {
                r0 = this;
                r0.f38815b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$e r1 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$e
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0 = r0.f38815b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$e r0 = (com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f38814a
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2 = r6.f38815b
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r7)
                return r7
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                p020ai.r.b(r7)
                goto L77
            L1e:
                p020ai.r.b(r7)
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r7 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getVm(r2)
                java.lang.String r7 = r7.getUserPlaylistTitle()
                boolean r1 = Gj.A.Q(r7)
                if (r1 == 0) goto L3f
                android.content.Context r7 = r2.requireContext()
                r1 = 2132019186(0x7f1407f2, float:1.96767E38)
                java.lang.String r7 = r7.getString(r1)
                java.lang.String r1 = "getString(...)"
                kotlin.jvm.internal.l.f(r7, r1)
            L3f:
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getTAG$cp()
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getVm(r2)
                J9.a r1 = r1.getPlaylistSession()
                if (r1 == 0) goto L51
                J6.f$a r5 = J6.f.a.PLAYLIST_NAME
                r1.setPlaylistProperty(r5, r7)
            L51:
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r7 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getVm(r2)
                J9.a r7 = r7.getPlaylistSession()
                if (r7 == 0) goto L68
                J6.f$a r1 = J6.f.a.PLAYLIST_DESCRIPTION
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r5 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getVm(r2)
                java.lang.String r5 = r5.getUserPlaylistDescription()
                r7.setPlaylistProperty(r1, r5)
            L68:
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r7 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getPlaylistPageController$p(r2)
                if (r7 == 0) goto L77
                r6.f38814a = r4
                java.lang.Object r7 = r7.savePlaylistExpression(r6)
                if (r7 != r0) goto L77
                goto L83
            L77:
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r7 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.access$getVm(r2)
                r6.f38814a = r3
                java.lang.Object r6 = r7.savePlaylistSession(r6)
                if (r6 != r0) goto L84
            L83:
                return r0
            L84:
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38816a;

        public f(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1) {
                r0 = this;
                r0.f38816a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0 = r0.f38816a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.f f38817a;

        public g(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.f r1) {
                r0 = this;
                r0.f38817a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$f r0 = r0.f38817a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38818a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f38818a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38818a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38819a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f38819a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38819a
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
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38821b;

        public j(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f38820a = r1
                r0.f38821b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f38821b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2 = r2.f38820a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38822a;

        public k(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1) {
                r0 = this;
                r0.f38822a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0 = r0.f38822a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38823a;

        public l(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1) {
                r0 = this;
                r0.f38823a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0 = r0.f38823a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment f38824a;

        public m(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1) {
                r0 = this;
                r0.f38824a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1 = r1.f38824a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$a r0 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.Companion = r0
            return
    }

    public NewPlaylistFragment() {
            r5 = this;
            r5.<init>()
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r5.liveImageUrls = r0
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$f r0 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$f
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$g r2 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$g
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel> r2 = com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$h r2 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$h
            r2.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$i r3 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$i
            r3.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$j r4 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$j
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.vm$delegate = r0
            Sa.B r0 = new Sa.B
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.mTitleScrollListenerContainerList$delegate = r0
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$c r0 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$c
            r0.<init>(r5)
            r5.onDragCallback = r0
            return
    }

    public static final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController access$getPlaylistPageController$p(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0) {
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r0.playlistPageController
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.TAG
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel access$getVm(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0) {
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r0.getVm()
            return r0
    }

    public static final /* synthetic */ void access$onPlaylistSaveFinished(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0, com.apple.android.medialibrary.results.c r1) {
            r0.onPlaylistSaveFinished(r1)
            return
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
            return
    }

    private final java.util.List<p160h8.a> getMTitleScrollListenerContainerList() {
            r0 = this;
            ai.k r0 = r0.mTitleScrollListenerContainerList$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private final com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel getVm() {
            r0 = this;
            ai.k r0 = r0.vm$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel) r0
            return r0
    }

    private static final java.util.List mTitleScrollListenerContainerList_delegate$lambda$0() {
            h8.a r0 = new h8.a
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131362427(0x7f0a027b, float:1.8344634E38)
            r3 = 2131362425(0x7f0a0279, float:1.834463E38)
            r0.<init>(r2, r3, r1)
            h8.a[] r0 = new p160h8.a[]{r0}
            java.util.ArrayList r0 = p042bi.o.v(r0)
            return r0
    }

    private static final kotlin.Unit onActionItemClicked$lambda$15(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1, com.apple.android.music.collection.fragment.DialogHostFragment.a r2) {
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r1.getVm()
            r0.removeSelectedTrackPositions()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r1.getVm()
            java.util.Set r0 = r0.getSelectedItemIds()
            r0.clear()
            Sa.q r2 = r2.f38418a
            r2.invoke()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r1.getVm()
            r1.refreshData()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit onActivityCreated$lambda$7(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r10, kotlin.Pair r11) {
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r10.getVm()
            java.lang.String r0 = r0.getUserPlaylistTitle()
            int r0 = r0.length()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L27
            androidx.fragment.app.o r0 = r10.getParentFragment()
            boolean r3 = r0 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r3 == 0) goto L1b
            com.apple.android.music.collection.fragment.DialogHostFragment r0 = (com.apple.android.music.collection.fragment.DialogHostFragment) r0
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 == 0) goto L27
            com.apple.android.music.collection.DialogHostViewModel r0 = r0.d1()
            if (r0 == 0) goto L27
            r0.notifyPositiveOptionEnabled(r1)
        L27:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r10.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getExistingPlaylist()
            java.util.Objects.toString(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r10.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getExistingPlaylist()
            if (r0 == 0) goto L3f
            r0.getPersistentId()
        L3f:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r10.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getExistingPlaylist()
            if (r0 == 0) goto L4e
            java.lang.Long r0 = r0.getPersistentId()
            goto L4f
        L4e:
            r0 = r2
        L4f:
            if (r0 == 0) goto L91
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r10.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getExistingPlaylist()
            if (r0 == 0) goto L87
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r2, r1)
            if (r0 == 0) goto L87
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r1 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r3 = r10.liveImageUrls
            r4 = 1
            r1.<init>(r0, r3, r4)
            com.apple.android.music.common.N r3 = com.apple.android.music.common.N.INSTANCE
            r3.w(r1)
            androidx.lifecycle.H r3 = r1.getLiveImageUrls()
            androidx.lifecycle.C r4 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.a0 r5 = new com.apple.android.music.collection.mediaapi.fragment.a0
            r5.<init>(r0, r10, r11)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$sam$androidx_lifecycle_Observer$0 r11 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$sam$androidx_lifecycle_Observer$0
            r11.<init>(r5)
            r3.observe(r4, r11)
            r1.notifyWithoutArtworkToken()
            goto Le8
        L87:
            java.lang.Object r11 = r11.getSecond()
            java.util.Set r11 = (java.util.Set) r11
            r10.setControllerData(r11)
            goto Le8
        L91:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r10.getVm()
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto Lab
            com.apple.android.music.model.CoverArtworkRecipe r3 = new com.apple.android.music.model.CoverArtworkRecipe
            r6 = 0
            r7 = 0
            java.lang.String r4 = "0.1"
            r5 = 0
            r8 = 12
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r0.w(r3)
        Lab:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r10.getVm()
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto Lbc
            J6.f$a r1 = J6.f.a.PLAYLIST_ARTWORK_URL
            java.lang.String r0 = r0.getPlaylistProperty(r1)
            goto Lbd
        Lbc:
            r0 = r2
        Lbd:
            if (r0 == 0) goto Ldf
            int r0 = r0.length()
            if (r0 != 0) goto Lc6
            goto Ldf
        Lc6:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r10.getVm()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r10.getVm()
            J9.a r1 = r1.getPlaylistSession()
            if (r1 == 0) goto Ldb
            J6.f$a r3 = J6.f.a.PLAYLIST_ARTWORK_URL
            java.lang.String r1 = r1.getPlaylistProperty(r3)
            goto Ldc
        Ldb:
            r1 = r2
        Ldc:
            r0.setPlaylistImageUrl(r1)
        Ldf:
            java.lang.Object r11 = r11.getSecond()
            java.util.Set r11 = (java.util.Set) r11
            r10.setControllerData(r11)
        Le8:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r11 = r10.getVm()
            J9.a r11 = r11.getPlaylistSession()
            if (r11 == 0) goto L116
            com.apple.android.music.viewmodel.a r0 = r10.getActivityLevelAttributesReaderInterface()
            if (r0 == 0) goto L103
            r1 = 32
            java.lang.Class<J9.a> r2 = J9.a.class
            java.lang.Object r0 = r0.getAttributeValue(r1, r2)
            r2 = r0
            J9.a r2 = (J9.a) r2
        L103:
            boolean r11 = r11.equals(r2)
            if (r11 != 0) goto L116
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r11 = r10.getVm()
            J9.a r11 = r11.getPlaylistSession()
            r0 = 56
            r10.notifyActivityOfEvent(r0, r11)
        L116:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    private static final kotlin.Unit onActivityCreated$lambda$7$lambda$4$lambda$3(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2, kotlin.Pair r3, java.lang.String[] r4) {
            java.lang.String r4 = r1.getImageUrl()
            if (r4 == 0) goto L11
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r4 = r2.getVm()
            java.lang.String r0 = r1.getImageUrl()
            r4.setPlaylistImageUrl(r0)
        L11:
            java.lang.String[] r4 = r1.getImageUrls()
            if (r4 == 0) goto L22
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r4 = r2.getVm()
            java.lang.String[] r1 = r1.getImageUrls()
            r4.setPlaylistImageUrls(r1)
        L22:
            java.lang.Object r1 = r3.getSecond()
            java.util.Set r1 = (java.util.Set) r1
            r2.setControllerData(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final void onActivityCreated$lambda$8(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2, com.apple.android.music.collection.mediaapi.viewmodel.h r3) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.common.views.Loader r0 = r2.getLoader()
            boolean r0 = r0.isShown()
            if (r0 == 0) goto L16
            com.apple.android.music.common.views.Loader r0 = r2.getLoader()
            r0.b()
        L16:
            int[] r0 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.b.f38808a
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 != r1) goto L26
            r3 = 0
            r2.showResponseErrorPage(r3)
            return
        L26:
            r3.toString()
            O4.w r2 = E1.M.g(r2)
            r2.f()
            return
    }

    private static final kotlin.Unit onCreate$lambda$1(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1, android.net.Uri r2) {
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setCroppedImage(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final void onPlaylistSaveFinished(com.apple.android.medialibrary.results.c r2) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            com.apple.android.medialibrary.results.SVMediaError r2 = r2.f37816a
            if (r2 == 0) goto Lc
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()
            goto Ld
        Lc:
            r2 = 0
        Ld:
            if (r2 == 0) goto L18
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r2 != r0) goto L14
            goto L18
        L14:
            r2.toString()
            return
        L18:
            r1.showUpdatedPlaylist()
            return
    }

    private final android.os.Bundle openPlaylistBundle(java.lang.Long r6) {
            r5 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "intent_destination_id"
            r2 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r0.putInt(r1, r2)
            java.lang.String r1 = "launchMode"
            r2 = 1
            r0.putInt(r1, r2)
            kotlin.jvm.internal.l.d(r6)
            long r3 = r6.longValue()
            java.lang.String r6 = "medialibrary_pid"
            r0.putLong(r6, r3)
            java.lang.String r6 = "intent_key_library_downloaded_music"
            boolean r5 = r5.isDownloadedMusicMode()
            r0.putBoolean(r6, r5)
            java.lang.String r5 = "repo_cache_reload"
            r0.putBoolean(r5, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit r1(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0, com.apple.android.music.collection.fragment.DialogHostFragment.a r1) {
            kotlin.Unit r0 = onActionItemClicked$lambda$15(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit s1(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0, kotlin.Pair r1) {
            kotlin.Unit r0 = onActivityCreated$lambda$7(r0, r1)
            return r0
    }

    private final void savePlaylist() {
            r6 = this;
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r6.playlistPageController
            if (r0 == 0) goto L8
            r1 = 0
            r0.setNewPlaylistLook(r1)
        L8:
            androidx.lifecycle.x r0 = E.a.g(r6)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$e r2 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$e
            r3 = 0
            r2.<init>(r6, r3)
            r4 = 2
            Nj.O r0 = Nj.C1699g.a(r0, r1, r3, r2, r4)
            androidx.lifecycle.x r1 = E.a.g(r6)
            Oj.e r2 = Uj.q.f22955a
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$d r5 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$d
            r5.<init>(r0, r6, r3)
            Nj.C1699g.c(r1, r2, r3, r5, r4)
            return
    }

    private final void setActionModeTitle(java.lang.String r2) {
            r1 = this;
            androidx.fragment.app.o r1 = r1.getParentFragment()
            boolean r0 = r1 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r0 == 0) goto Lb
            com.apple.android.music.collection.fragment.DialogHostFragment r1 = (com.apple.android.music.collection.fragment.DialogHostFragment) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L17
            com.apple.android.music.collection.DialogHostViewModel r1 = r1.d1()
            if (r1 == 0) goto L17
            r1.notifyActionModeTitle(r2)
        L17:
            return
    }

    private final void setControllerData(java.util.Set<java.lang.Integer> r2) {
            r1 = this;
            com.apple.android.music.common.views.Loader r0 = r1.getLoader()
            boolean r0 = r0.isShown()
            if (r0 == 0) goto Le
            r0 = 0
            r1.showLoader(r0)
        Le:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r1.playlistPageController
            if (r0 == 0) goto L1d
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r1.getVm()
            java.lang.String r1 = r1.getUserPlaylistTitle()
            r0.setData(r2, r1)
        L1d:
            return
    }

    private final void setupDrag(androidx.recyclerview.widget.RecyclerView r9, com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r10) {
            r8 = this;
            if (r10 == 0) goto L20
            r0 = 0
            r1 = 3
            int r5 = androidx.recyclerview.widget.p.d.n(r1, r0)
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 1
            r7.<init>(r0)
            java.lang.Class<q7.f> r6 = p337q7.f.class
            r7.add(r6)
            com.airbnb.epoxy.F r2 = new com.airbnb.epoxy.F
            r4 = r9
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$c r8 = r8.onDragCallback
            r2.a(r8)
            return
        L20:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            r8.<init>()
            r8.fillInStackTrace()
            return
    }

    private final void showUpdatedPlaylist() {
            r15 = this;
            com.apple.android.music.viewmodel.c r0 = r15.notifyActivityOfChanges()
            if (r0 == 0) goto Lf
            r1 = 57
            J9.a r2 = r15.getPlaylistSession()
            r0.postEvent(r1, r2)
        Lf:
            java.lang.Integer r0 = r15.launchMode
            r1 = 0
            if (r0 != 0) goto L15
            goto L56
        L15:
            int r0 = r0.intValue()
            r2 = 2
            if (r0 != r2) goto L56
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r15.getVm()
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto L2e
            long r0 = r0.playlistPersistentID()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L2e:
            android.os.Bundle r4 = r15.openPlaylistBundle(r1)
            O4.w r2 = E1.M.g(r15)
            java.lang.String r15 = "intent_destination_id"
            r0 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r3 = r4.getInt(r15, r0)
            O4.L r5 = new O4.L
            r6 = 0
            r7 = 0
            r8 = 2131361920(0x7f0a0080, float:1.8343606E38)
            r9 = 1
            r10 = 0
            r11 = -1
            r12 = r11
            r13 = r11
            r14 = r11
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r7 = 8
            r6 = 0
            M9.p.p(r2, r3, r4, r5, r6, r7)
            return
        L56:
            O4.w r0 = E1.M.g(r15)
            r2 = 2131361926(0x7f0a0086, float:1.8343618E38)
            r3 = 1
            r0.g(r2, r3)
            r0 = 82
            r15.notifyActivityOfEvent(r0, r1)
            return
    }

    private final void startActionModeForDeletingTracks() {
            r4 = this;
            r4.startActionMode()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r4.getVm()
            java.util.Set r0 = r0.getSelectedItemIds()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            r4.stopActionMode()
            return
        L15:
            android.content.res.Resources r0 = r4.getResources()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r4.getVm()
            java.util.Set r1 = r1.getSelectedItemIds()
            int r1 = r1.size()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r4.getVm()
            java.util.Set r2 = r2.getSelectedItemIds()
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886115(0x7f120023, float:1.94068E38)
            java.lang.String r0 = r0.getQuantityString(r3, r1, r2)
            java.lang.String r1 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r4.setActionModeTitle(r0)
            return
    }

    private static final com.apple.android.music.common.ActivityViewModel startAddMusicMode$lambda$9(p020ai.k<? extends com.apple.android.music.common.ActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            return r0
    }

    public static /* synthetic */ java.util.List t1() {
            java.util.List r0 = mTitleScrollListenerContainerList_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ kotlin.Unit u1(com.apple.android.music.model.CollectionItemView r0, com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1, kotlin.Pair r2, java.lang.String[] r3) {
            kotlin.Unit r0 = onActivityCreated$lambda$7$lambda$4$lambda$3(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void v1(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0, com.apple.android.music.collection.mediaapi.viewmodel.h r1) {
            onActivityCreated$lambda$8(r0, r1)
            return
    }

    public static /* synthetic */ kotlin.Unit w1(com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r0, android.net.Uri r1) {
            kotlin.Unit r0 = onCreate$lambda$1(r0, r1)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p297o7.J
    public boolean didUserChangePlaylistVisibility() {
            r0 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r0.getVm()
            boolean r0 = r0.isUserInputOnPlaylistVisibility()
            return r0
    }

    @Override // p297o7.J
    public void editPlaylistSelectItem(int r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L12
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r0.getVm()
            java.util.Set r2 = r2.getSelectedItemIds()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.add(r1)
            goto L21
        L12:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r0.getVm()
            java.util.Set r2 = r2.getSelectedItemIds()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.remove(r1)
        L21:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r0.getVm()
            r1.refreshState()
            r0.startActionModeForDeletingTracks()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // p297o7.J
    public int getDecorViewHorizontalPadding() {
            r1 = this;
            androidx.fragment.app.o r1 = r1.getParentFragment()
            boolean r0 = r1 instanceof androidx.fragment.app.DialogFragment
            if (r0 == 0) goto Lb
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L2a
            android.app.Dialog r1 = r1.getDialog()
            if (r1 == 0) goto L2a
            android.view.Window r1 = r1.getWindow()
            if (r1 == 0) goto L2a
            android.view.View r1 = r1.getDecorView()
            if (r1 == 0) goto L2a
            int r0 = r1.getPaddingStart()
            int r1 = r1.getPaddingEnd()
            int r1 = r1 + r0
            goto L2b
        L2a:
            r1 = 0
        L2b:
            return r1
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.b
    public /* bridge */ /* synthetic */ android.graphics.drawable.Drawable getItemDrawable() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.Long getPid() {
            r0 = this;
            java.lang.Long r0 = r0.pid
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            com.airbnb.epoxy.EpoxyRecyclerView r0 = r0.recyclerView
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            java.util.List r0 = r0.getMTitleScrollListenerContainerList()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean isAddMusicMode() {
            r1 = this;
            boolean r0 = super.isAddMusicMode()
            if (r0 == 0) goto L14
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto L14
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            r0 = 1
            if (r1 != r0) goto L14
            return r0
        L14:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public boolean isProcessEditPlEvents() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p297o7.J
    public androidx.lifecycle.C lifecycleOwner() {
            r2 = this;
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L1f
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 == 0) goto L14
            boolean r0 = r0.isFinishing()
            r1 = 1
            if (r0 != r1) goto L14
            goto L1f
        L14:
            android.view.View r0 = r2.getView()
            if (r0 == 0) goto L1f
            androidx.lifecycle.C r2 = r2.getViewLifecycleOwner()
            return r2
        L1f:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.b
    public void onActionItemClicked(com.apple.android.music.collection.fragment.DialogHostFragment.a r4) {
            r3 = this;
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r3.getVm()
            java.util.Set r0 = r0.getSelectedItemIds()
            int r0 = r0.size()
            androidx.work.impl.utils.b r1 = new androidx.work.impl.utils.b
            r2 = 3
            r1.<init>(r3, r2, r4)
            com.apple.android.music.collection.mediaapi.fragment.C3271c0.a(r3, r0, r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onActivityCreated(android.os.Bundle r12) {
            r11 = this;
            super.onActivityCreated(r12)
            r12 = 1
            r11.showLoader(r12)
            com.airbnb.epoxy.EpoxyRecyclerView r12 = r11.recyclerView
            java.lang.String r0 = "recyclerView"
            r1 = 0
            if (r12 == 0) goto Ld8
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2 = r11.playlistPageController
            r11.setupDrag(r12, r2)
            com.airbnb.epoxy.EpoxyRecyclerView r12 = r11.recyclerView
            if (r12 == 0) goto Ld4
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r11.playlistPageController
            if (r0 == 0) goto L20
            com.airbnb.epoxy.s r0 = r0.getAdapter()
            goto L21
        L20:
            r0 = r1
        L21:
            r12.setAdapter(r0)
            android.os.Bundle r12 = r11.getArguments()
            if (r12 == 0) goto La5
            android.os.Bundle r12 = r11.getArguments()
            r2 = 0
            if (r12 == 0) goto L3e
            java.lang.String r0 = "intent_key_edit_playlist_item_id"
            long r4 = r12.getLong(r0, r2)
            java.lang.Long r12 = java.lang.Long.valueOf(r4)
            r5 = r12
            goto L3f
        L3e:
            r5 = r1
        L3f:
            android.os.Bundle r12 = r11.getArguments()
            if (r12 == 0) goto L4b
            java.lang.String r0 = "intent_key_new_playlist_parent_pid"
            long r2 = r12.getLong(r0, r2)
        L4b:
            r9 = r2
            android.os.Bundle r12 = r11.getArguments()
            if (r12 == 0) goto L59
            java.lang.String r0 = "intent_key_edit_playlist_item"
            java.io.Serializable r12 = r12.getSerializable(r0)
            goto L5a
        L59:
            r12 = r1
        L5a:
            boolean r0 = r12 instanceof com.apple.android.music.model.Playlist
            if (r0 == 0) goto L61
            com.apple.android.music.model.Playlist r12 = (com.apple.android.music.model.Playlist) r12
            goto L62
        L61:
            r12 = r1
        L62:
            java.util.Objects.toString(r12)
            android.content.Context r0 = r11.getContext()
            boolean r6 = M9.p.k(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r4 = r11.getVm()
            android.os.Bundle r7 = r11.getArguments()
            if (r12 == 0) goto L7d
            com.apple.android.music.mediaapi.models.MediaEntity r12 = C9.C1012e.i(r12)
            r8 = r12
            goto L7e
        L7d:
            r8 = r1
        L7e:
            r4.setArgs(r5, r6, r7, r8, r9)
            android.os.Bundle r12 = r11.getArguments()
            if (r12 == 0) goto L92
            java.lang.String r0 = "intent_key_is_adding_multiple_items_to_playlist"
            r1 = 0
            boolean r12 = r12.getBoolean(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r12)
        L92:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r12 = kotlin.jvm.internal.l.c(r1, r12)
            if (r12 == 0) goto La5
            android.os.Bundle r12 = r11.getArguments()
            if (r12 == 0) goto La5
            java.lang.String r0 = "intent_key_add_item_to_playlist"
            r12.remove(r0)
        La5:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r12 = r11.getVm()
            androidx.lifecycle.H r12 = r12.getResult()
            androidx.lifecycle.C r0 = r11.getViewLifecycleOwner()
            K.b0 r1 = new K.b0
            r2 = 5
            r1.<init>(r11, r2)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r12.observe(r0, r2)
            com.apple.android.music.collection.mediaapi.fragment.Z r12 = new com.apple.android.music.collection.mediaapi.fragment.Z
            r12.<init>(r11)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r11.getVm()
            androidx.lifecycle.MutableLiveData r0 = r0.getErrorLiveData()
            androidx.lifecycle.C r11 = r11.getViewLifecycleOwner()
            r0.observe(r11, r12)
            return
        Ld4:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        Ld8:
            kotlin.jvm.internal.l.m(r0)
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public boolean onBackPressed() {
            r3 = this;
            com.apple.android.music.common.views.Loader r0 = r3.getLoader()
            boolean r0 = r0.isShown()
            r1 = 1
            if (r0 == 0) goto Lc
            return r1
        Lc:
            boolean r0 = super.onBackPressed()
            if (r0 != 0) goto L2f
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r3.getVm()
            J9.a r0 = r0.getPlaylistSession()
            r2 = 57
            r3.notifyActivityOfEvent(r2, r0)
            android.os.Bundle r0 = r3.getArguments()
            if (r0 == 0) goto L2c
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 != r1) goto L2c
            goto L2f
        L2c:
            r3.finish()
        L2f:
            return r1
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r8) {
            r7 = this;
            super.onCreate(r8)
            r8 = 2132018320(0x7f140490, float:1.9674943E38)
            java.lang.String r2 = r7.getString(r8)
            Fj.n r3 = new Fj.n
            r8 = 3
            r3.<init>(r7, r8)
            r4 = 0
            r5 = 0
            java.lang.String r1 = "temp_playlist_image_upload.png"
            r6 = 24
            r0 = r7
            Sb.s1 r7 = Sb.C2266q1.a(r0, r1, r2, r3, r4, r5, r6)
            r0.imageSelector = r7
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) {
            r6 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r7, r0)
            super.onCreateView(r7, r8, r9)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r9 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController
            android.content.Context r0 = r6.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.collection.mediaapi.controller.b r2 = new com.apple.android.music.collection.mediaapi.controller.b
            android.content.Context r3 = r6.requireContext()
            kotlin.jvm.internal.l.f(r3, r1)
            boolean r1 = r6.isAddMusicMode()
            boolean r4 = r6.isDownloadedMusicMode()
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r2.<init>(r3, r1, r4, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r6.getVm()
            r9.<init>(r0, r6, r2, r1)
            r6.playlistPageController = r9
            q8.W2 r9 = androidx.databinding.g.f30585b
            r0 = 2131558974(0x7f0d023e, float:1.8743279E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r7 = androidx.databinding.g.d(r7, r0, r8, r1, r9)
            q8.t4 r7 = (p338q8.AbstractC6124t4) r7
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r8 = r7.f73540Z
            r6.recyclerView = r8
            r9 = 0
            if (r8 == 0) goto L8a
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r8.getContext()
            r2 = 1
            r0.<init>(r2)
            r8.setLayoutManager(r0)
            android.os.Bundle r8 = r6.getArguments()
            r2 = 0
            java.lang.String r0 = "intent_key_edit_playlist_item_id"
            if (r8 == 0) goto L5e
            r8.getLong(r0, r2)
        L5e:
            android.os.Bundle r8 = r6.getArguments()
            if (r8 == 0) goto L6d
            long r2 = r8.getLong(r0, r2)
            java.lang.Long r8 = java.lang.Long.valueOf(r2)
            goto L6e
        L6d:
            r8 = r9
        L6e:
            r6.pid = r8
            android.os.Bundle r8 = r6.getArguments()
            if (r8 == 0) goto L80
            java.lang.String r9 = "launchMode"
            int r8 = r8.getInt(r9, r1)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
        L80:
            r6.launchMode = r9
            android.view.View r6 = r7.f30564d
            java.lang.String r7 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
        L8a:
            java.lang.String r6 = "recyclerView"
            kotlin.jvm.internal.l.m(r6)
            throw r9
    }

    @Override // com.apple.android.music.collection.fragment.DialogHostFragment.b
    public void onDestroyActionMode() {
            r1 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r1.getVm()
            java.util.Set r0 = r0.getSelectedItemIds()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L22
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r1.getVm()
            java.util.Set r0 = r0.getSelectedItemIds()
            r0.clear()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r1.getVm()
            r0.refreshData()
        L22:
            r1.stopActionMode()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r1 = this;
            com.apple.android.music.common.views.Loader r0 = r1.getLoader()
            r0.b()
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r1.playlistPageController
            if (r0 == 0) goto Le
            r0.cleanup()
        Le:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r1.playlistPageController
            if (r0 == 0) goto L15
            r0.cancelPendingModelBuild()
        L15:
            r0 = 0
            r1.playlistPageController = r0
            super.onDestroyView()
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
            androidx.fragment.app.t r0 = r4.requireActivity()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.l.e(r0, r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            android.view.View r1 = r4.requireView()
            android.os.IBinder r1 = r1.getWindowToken()
            r2 = 0
            r0.hideSoftInputFromWindow(r1, r2)
            int r0 = r5.getItemId()
            r1 = 2131363698(0x7f0a0772, float:1.8347212E38)
            r3 = 1
            if (r0 != r1) goto L6e
            r4.dismissKeyboard()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r5 = r4.getVm()
            J9.a r5 = r5.getPlaylistSession()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r4.getVm()
            J9.a r0 = r0.getPlaylistSession()
            r1 = 0
            if (r0 == 0) goto L47
            J9.a$c r0 = r0.y()
            goto L48
        L47:
            r0 = r1
        L48:
            java.util.Objects.toString(r5)
            java.util.Objects.toString(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r5 = r4.getVm()
            J9.a r5 = r5.getPlaylistSession()
            if (r5 == 0) goto L6d
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r5 = r4.getVm()
            J9.a r5 = r5.getPlaylistSession()
            if (r5 == 0) goto L66
            J9.a$c r1 = r5.y()
        L66:
            J9.a$c r5 = J9.a.c.SAVING
            if (r1 == r5) goto L6d
            r4.savePlaylist()
        L6d:
            return r3
        L6e:
            int r0 = r5.getItemId()
            r1 = 16908332(0x102002c, float:2.3877352E-38)
            if (r0 == r1) goto L86
            int r0 = r5.getItemId()
            r1 = 2131363434(0x7f0a066a, float:1.8346677E38)
            if (r0 != r1) goto L81
            goto L86
        L81:
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
        L86:
            java.lang.Integer r5 = r4.launchMode
            if (r5 != 0) goto L8b
            goto L9c
        L8b:
            int r5 = r5.intValue()
            r0 = 2
            if (r5 != r0) goto L9c
            O4.w r5 = E1.M.g(r4)
            r0 = 2131361920(0x7f0a0080, float:1.8343606E38)
            r5.g(r0, r2)
        L9c:
            r4.onBackPressed()
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSVPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f r4) {
            r3 = this;
            java.lang.String r0 = "svPlaylistSessionEvent"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE
            com.apple.android.medialibrary.playlist.events.f$a r1 = r4.f37813a
            if (r1 == r0) goto L14
            com.apple.android.medialibrary.playlist.events.f$a r2 = com.apple.android.medialibrary.playlist.events.f.a.ITEMS_PROCESSED
            if (r1 != r2) goto L10
            goto L14
        L10:
            super.onSVPlaylistSessionEvent(r4)
            return
        L14:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r4 = r3.getVm()
            r4.refreshData()
            if (r1 != r0) goto L20
            r3.invalidateOptionsMenu()
        L20:
            return
    }

    @Override // p297o7.J
    public void openKeyboardForTitle(android.view.View r4) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.fragment.app.o r3 = r3.getParentFragment()
            boolean r0 = r3 instanceof androidx.fragment.app.DialogFragment
            if (r0 == 0) goto L4c
            androidx.fragment.app.DialogFragment r3 = (androidx.fragment.app.DialogFragment) r3
            android.app.Dialog r3 = r3.getDialog()
            boolean r0 = r4 instanceof com.apple.android.music.common.views.CustomEditText
            if (r0 == 0) goto L4c
            if (r3 == 0) goto L4c
            android.view.Window r0 = r3.getWindow()
            if (r0 == 0) goto L4c
            android.view.Window r3 = r3.getWindow()
            kotlin.jvm.internal.l.d(r3)
            x2.v r0 = new x2.v
            r0.<init>(r4)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 35
            if (r1 < r2) goto L37
            x2.W$c r1 = new x2.W$c
            r1.<init>(r3, r0)
            goto L3c
        L37:
            x2.W$a r1 = new x2.W$a
            r1.<init>(r3, r0)
        L3c:
            x2.v r3 = r1.f82836b
            x2.v$b r3 = r3.f82884a
            r3.b()
            r3 = 0
            android.view.WindowInsetsController r0 = r1.f82835a
            r0.show(r3)
            r4.requestFocus()
        L4c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void refreshViews() {
            r0 = this;
            r0.toString()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r0.getVm()
            r0.refreshData()
            return
    }

    public final void setCroppedImage(android.net.Uri r2) {
            r1 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r1.getVm()
            r1.updatePlaylistWithCroppedImage(r2)
            return
    }

    @Override // p297o7.J
    public void setOnCustomImageClick() {
            r2 = this;
            Sb.m1 r2 = r2.imageSelector
            if (r2 == 0) goto L9
            r0 = 3
            r1 = 0
            Sb.InterfaceC2238m1.a(r2, r1, r0)
        L9:
            return
    }

    public final void setPid(java.lang.Long r1) {
            r0 = this;
            r0.pid = r1
            return
    }

    @Override // p297o7.J
    public void setUserChangedPlaylistVisibility(boolean r1) {
            r0 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r0.getVm()
            r0.setUserInputOnPlaylistVisibility(r1)
            return
    }

    public void startActionMode() {
            r4 = this;
            androidx.fragment.app.o r0 = r4.getParentFragment()
            boolean r1 = r0 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r1 == 0) goto Lb
            com.apple.android.music.collection.fragment.DialogHostFragment r0 = (com.apple.android.music.collection.fragment.DialogHostFragment) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L18
            com.apple.android.music.collection.DialogHostViewModel r0 = r0.d1()
            if (r0 == 0) goto L18
            r1 = 1
            r0.notifyActionModeActive(r1)
        L18:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r4.getVm()
            java.util.Set r0 = r0.getSelectedItemIds()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2a
            r4.stopActionMode()
            return
        L2a:
            android.content.res.Resources r0 = r4.getResources()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r4.getVm()
            java.util.Set r1 = r1.getSelectedItemIds()
            int r1 = r1.size()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r4.getVm()
            java.util.Set r2 = r2.getSelectedItemIds()
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886115(0x7f120023, float:1.94068E38)
            java.lang.String r0 = r0.getQuantityString(r3, r1, r2)
            java.lang.String r1 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r4.setActionModeTitle(r0)
            return
    }

    @Override // p297o7.J
    public void startAddMusicMode() {
            r8 = this;
            r0 = 61
            r8.notifyActivityOfEvent(r0)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$k r1 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$k
            r1.<init>(r8)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$l r2 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$l
            r2.<init>(r8)
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$m r3 = new com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment$m
            r3.<init>(r8)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r8, r0, r1, r2, r3)
            com.apple.android.music.common.ActivityViewModel r0 = startAddMusicMode$lambda$9(r0)
            r0.initializeSubsessionTrackCount()
            r0 = 1
            r8.setAddMusicMode(r0)
            android.os.Bundle r0 = r8.getArguments()
            if (r0 == 0) goto L38
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>(r0)
        L36:
            r4 = r1
            goto L3e
        L38:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            goto L36
        L3e:
            java.lang.String r0 = "intent_key_is_dialog_flow_origin"
            r1 = 0
            r4.putBoolean(r0, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r8.getVm()
            long r2 = r0.getPersistentId()
            java.lang.String r0 = "intent_key_edit_playlist_item_id"
            r4.putLong(r0, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r8.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getExistingPlaylist()
            if (r0 == 0) goto L77
            java.lang.String r2 = "intent_key_edit_playlist_item"
            r3 = 0
            com.apple.android.music.model.CollectionItemView r5 = r0.toCollectionItemView(r3, r1)
            r4.putSerializable(r2, r5)
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r2 == 0) goto L6c
            r3 = r0
            com.apple.android.music.mediaapi.models.Playlist r3 = (com.apple.android.music.mediaapi.models.Playlist) r3
        L6c:
            if (r3 == 0) goto L72
            boolean r1 = r3.isCollaborated()
        L72:
            java.lang.String r0 = "intent_key_is_editing_collaboration_playlist"
            r4.putBoolean(r0, r1)
        L77:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r8.getVm()
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto L8a
            int r0 = r0.numOfItems()
            java.lang.String r1 = "intent_key_playlist_track_count"
            r4.putInt(r1, r0)
        L8a:
            O4.w r2 = E1.M.g(r8)
            r5 = 0
            r6 = 0
            r3 = 2131361879(0x7f0a0057, float:1.8343523E38)
            r7 = 12
            M9.p.p(r2, r3, r4, r5, r6, r7)
            return
    }

    public void stopActionMode() {
            r1 = this;
            androidx.fragment.app.o r1 = r1.getParentFragment()
            boolean r0 = r1 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r0 == 0) goto Lb
            com.apple.android.music.collection.fragment.DialogHostFragment r1 = (com.apple.android.music.collection.fragment.DialogHostFragment) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L18
            com.apple.android.music.collection.DialogHostViewModel r1 = r1.d1()
            if (r1 == 0) goto L18
            r0 = 0
            r1.notifyActionModeActive(r0)
        L18:
            return
    }

    @Override // p297o7.J
    public void titleWasChanged(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.length()
            if (r0 <= 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L17
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r2.getVm()
            r1.saveTitleToPlaylistSession(r3)
        L17:
            androidx.fragment.app.o r2 = r2.getParentFragment()
            boolean r3 = r2 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r3 == 0) goto L22
            com.apple.android.music.collection.fragment.DialogHostFragment r2 = (com.apple.android.music.collection.fragment.DialogHostFragment) r2
            goto L23
        L22:
            r2 = 0
        L23:
            if (r2 == 0) goto L2e
            com.apple.android.music.collection.DialogHostViewModel r2 = r2.d1()
            if (r2 == 0) goto L2e
            r2.notifyPositiveOptionEnabled(r0)
        L2e:
            return
    }

    public void updatePlaylistArtwork() {
            r2 = this;
            Sb.m1 r0 = r2.imageSelector
            if (r0 == 0) goto L17
            android.content.Context r2 = r2.requireContext()
            android.content.res.Resources r2 = r2.getResources()
            r1 = 2132019469(0x7f14090d, float:1.9677274E38)
            java.lang.String r2 = r2.getString(r1)
            r1 = 2
            Sb.InterfaceC2238m1.a(r0, r2, r1)
        L17:
            return
    }
}
