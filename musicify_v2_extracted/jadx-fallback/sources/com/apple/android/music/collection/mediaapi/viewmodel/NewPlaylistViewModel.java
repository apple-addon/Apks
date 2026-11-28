package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u009e\u00012\u00020\u0001:\u0002\u009f\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0013J\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010&J\u0017\u0010,\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020\b02H\u0002¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b:\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b;\u0010\u0016J\u0011\u0010<\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b<\u0010\u001cJ\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b=\u00101R\"\u0010>\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010&\"\u0004\bA\u0010$R\"\u0010B\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010I\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u0010\u0013\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020H0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010?R\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010?R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010?R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010CR$\u0010[\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010a\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010?\u001a\u0004\ba\u0010&\"\u0004\bb\u0010$R$\u0010c\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u00109\"\u0004\bf\u0010!R*\u0010h\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010?R\u0016\u0010o\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010?R$\u0010p\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010-R*\u0010w\u001a\n\u0012\u0004\u0012\u00020v\u0018\u00010u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R+\u0010~\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010d\u001a\u0004\b\u007f\u00109\"\u0005\b\u0080\u0001\u0010!R.\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010d\u001a\u0005\b\u0082\u0001\u00109\"\u0005\b\u0083\u0001\u0010!R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R'\u0010\u0091\u0001\u001a\u0012\u0012\r\u0012\u000b \u0090\u0001*\u0004\u0018\u00010\u000f0\u000f0\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020H0\u0093\u00010\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R9\u0010\u0099\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020H0\u0093\u00010\u0095\u0001028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u00104R$\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u008f\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u0092\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006 \u0001"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "pid", "", "isLibraryContext", "Landroid/os/Bundle;", "extra", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "existingEntity", "parentPid", "", "setArgs", "(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V", "refreshData", "()V", "refreshState", "getExistingPlaylist", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/medialibrary/results/c;", "savePlaylistSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "removeSelectedTrackPositions", "", "title", "saveTitleToPlaylistSession", "(Ljava/lang/String;)V", "isUserInput", "setUserInputOnPlaylistVisibility", "(Z)V", "isUserInputOnPlaylistVisibility", "()Z", "isVisible", "storeInitialPlaylistVisibility", "getInitialPlaylistVisibility", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "recipe", "saveCoverRecipe", "(Lcom/apple/android/music/model/CoverArtworkRecipe;)V", "Landroid/net/Uri;", "customArtworkUri", "updatePlaylistWithCroppedImage", "(Landroid/net/Uri;)V", "Landroidx/lifecycle/H;", "loadDataForNewPlaylist", "()Landroidx/lifecycle/H;", "commandId", "waitForSaveToComplete", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTitleFromPlaylistSession", "()Ljava/lang/String;", "getDescriptionFromPlaylistSession", "createMediaEntityToAdd", "getExistingPlaylistSession", "updateCustomArtworkInPlaylistSession", "tempArtwork", "Z", "getTempArtwork", "setTempArtwork", "persistentId", "J", "getPersistentId", "()J", "setPersistentId", "(J)V", "", "launchMode", "I", "getLaunchMode", "()I", "setLaunchMode", "(I)V", "getLaunchMode$annotations", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "isAddingMultipleItems", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "playlistImageUrl", "Ljava/lang/String;", "getPlaylistImageUrl", "setPlaylistImageUrl", "", "playlistImageUrls", "[Ljava/lang/String;", "getPlaylistImageUrls", "()[Ljava/lang/String;", "setPlaylistImageUrls", "([Ljava/lang/String;)V", "mIsUserInputOnVisibility", "mInitialVisibility", "coverArtworkRecipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getCoverArtworkRecipe", "()Lcom/apple/android/music/model/CoverArtworkRecipe;", "setCoverArtworkRecipe", "", "Ln7/a$a;", "coversList", "Ljava/util/List;", "getCoversList", "()Ljava/util/List;", "setCoversList", "(Ljava/util/List;)V", "value", "userPlaylistTitle", "getUserPlaylistTitle", "setUserPlaylistTitle", "userPlaylistDescription", "getUserPlaylistDescription", "setUserPlaylistDescription", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "playlistSession", "LJ9/a;", "existingPlaylist", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "reloadTrigger", "Landroidx/lifecycle/MutableLiveData;", "", "selectedItemSateLiveData", "Lkotlin/Pair;", "result$delegate", "Lai/k;", "getResult", "result", "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;", "errorLiveData", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlaylistViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.a Companion = null;
    private static final java.lang.String TAG = "NewPlaylistViewModel";
    private com.apple.android.music.model.CoverArtworkRecipe coverArtworkRecipe;
    private java.util.List<p277n7.a.C0776a> coversList;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> errorLiveData;
    private com.apple.android.music.mediaapi.models.MediaEntity existingPlaylist;
    private F9.a filterByEntity;
    private boolean isAddItemToPlaylist;
    private boolean isAddingMultipleItems;
    private boolean isLibraryContext;
    private boolean isShowOfflineContentOnly;
    private com.apple.android.music.model.CollectionItemView itemToAddToPlaylist;
    private int launchMode;
    private boolean mInitialVisibility;
    private boolean mIsUserInputOnVisibility;
    public com.apple.android.music.mediaapi.repository.MediaApiResponse pageResponse;
    private long parentPid;
    private long persistentId;
    private java.lang.String playlistImageUrl;
    private java.lang.String[] playlistImageUrls;
    private J9.a playlistSession;
    private final androidx.lifecycle.MutableLiveData<kotlin.Unit> reloadTrigger;
    private final p020ai.k result$delegate;
    private final java.util.Set<java.lang.Integer> selectedItemIds;
    private final androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.Integer>> selectedItemSateLiveData;
    private boolean tempArtwork;
    private volatile java.lang.String userPlaylistDescription;
    private volatile java.lang.String userPlaylistTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel", f = "NewPlaylistViewModel.kt", l = {246, 250, 251}, m = "savePlaylistSession")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel f39437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.medialibrary.results.c f39438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39439c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel f39440d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f39441e;

        public b(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.b> r2) {
                r0 = this;
                r0.f39440d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39439c = r2
                int r2 = r1.f39441e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39441e = r2
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r1.f39440d
                java.lang.Object r1 = r2.savePlaylistSession(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel", f = "NewPlaylistViewModel.kt", l = {272}, m = "waitForSaveToComplete")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel f39443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39444c;

        public c(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.c> r2) {
                r0 = this;
                r0.f39443b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f39442a = r3
                int r3 = r2.f39444c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f39444c = r3
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r3 = r2.f39443b
                r0 = 0
                java.lang.Object r2 = com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.access$waitForSaveToComplete(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements Dh.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f39445a;

        public d(long r1) {
                r0 = this;
                r0.<init>()
                r0.f39445a = r1
                return
        }

        @Override // Dh.h
        public final boolean test(java.lang.Object r3) {
                r2 = this;
                w6.c r3 = (p452w6.c) r3
                java.lang.String r0 = "cloudServiceEvent"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.access$getTAG$cp()
                w6.c$a r0 = r3.f80338a
                java.util.Objects.toString(r0)
                w6.c$a r0 = r3.f80338a
                w6.c$a r1 = w6.c.a.ENTITY_CHANGE_EVENT
                if (r0 != r1) goto L25
                boolean r0 = r3 instanceof p452w6.b
                if (r0 == 0) goto L25
                w6.b r3 = (p452w6.b) r3
                long r0 = r2.f39445a
                long r2 = r3.f80337b
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto L25
                r2 = 1
                return r2
            L25:
                r2 = 0
                return r2
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.Companion = r0
            return
    }

    public NewPlaylistViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            r3 = 2
            r2.launchMode = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.selectedItemIds = r3
            r0 = 1
            r2.mInitialVisibility = r0
            java.lang.String r0 = ""
            r2.userPlaylistTitle = r0
            r2.userPlaylistDescription = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.<init>(r1)
            r2.reloadTrigger = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>(r3)
            r2.selectedItemSateLiveData = r0
            Fj.m r3 = new Fj.m
            r0 = 7
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.result$delegate = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.errorLiveData = r3
            return
    }

    public static /* synthetic */ boolean a(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            boolean r0 = loadDataForNewPlaylist$lambda$3(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.TAG
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$waitForSaveToComplete(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0, long r1, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.waitForSaveToComplete(r1, r3)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.H b(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0, kotlin.Unit r1) {
            androidx.lifecycle.H r0 = result_delegate$lambda$1$lambda$0(r0, r1)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.H c(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0) {
            androidx.lifecycle.H r0 = result_delegate$lambda$1(r0)
            return r0
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity createMediaEntityToAdd() {
            r5 = this;
            com.apple.android.music.model.CollectionItemView r0 = r5.itemToAddToPlaylist
            r1 = 0
            if (r0 == 0) goto L3d
            com.apple.android.music.mediaapi.models.MediaEntity r0 = C9.C1012e.i(r0)     // Catch: java.lang.RuntimeException -> L13
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r0.getLibraryAttributes()     // Catch: java.lang.RuntimeException -> L13
            if (r2 == 0) goto L15
            r2.getInMyLibrary()     // Catch: java.lang.RuntimeException -> L13
            goto L15
        L13:
            r5 = move-exception
            goto L3a
        L15:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r0.getLibraryAttributes()     // Catch: java.lang.RuntimeException -> L13
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes     // Catch: java.lang.RuntimeException -> L13
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2     // Catch: java.lang.RuntimeException -> L13
            goto L21
        L20:
            r2 = r1
        L21:
            if (r2 == 0) goto L39
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r0.getLibraryAttributes()     // Catch: java.lang.RuntimeException -> L13
            if (r3 == 0) goto L35
            boolean r3 = r3.getInMyLibrary()     // Catch: java.lang.RuntimeException -> L13
            r4 = 1
            if (r3 != r4) goto L35
            boolean r5 = r5.isAddItemToPlaylist     // Catch: java.lang.RuntimeException -> L13
            if (r5 == 0) goto L35
            goto L36
        L35:
            r4 = 0
        L36:
            r2.setStrictLibraryInstance(r4)     // Catch: java.lang.RuntimeException -> L13
        L39:
            return r0
        L3a:
            r5.getStackTrace()
        L3d:
            return r1
    }

    private final java.lang.String getDescriptionFromPlaylistSession() {
            r1 = this;
            J9.a r1 = r1.playlistSession
            if (r1 == 0) goto Lb
            J6.f$a r0 = J6.f.a.PLAYLIST_DESCRIPTION
            java.lang.String r1 = r1.getPlaylistProperty(r0)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    private final J9.a getExistingPlaylistSession() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            J9.a r0 = r0.f37876H
            return r0
    }

    public static /* synthetic */ void getLaunchMode$annotations() {
            return
    }

    private final java.lang.String getTitleFromPlaylistSession() {
            r1 = this;
            J9.a r1 = r1.playlistSession
            if (r1 == 0) goto Lb
            J6.f$a r0 = J6.f.a.PLAYLIST_NAME
            java.lang.String r1 = r1.getPlaylistProperty(r0)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    private final androidx.lifecycle.H<java.lang.Boolean> loadDataForNewPlaylist() {
            r12 = this;
            r0 = 2
            J9.a r1 = r12.getExistingPlaylistSession()
            java.util.Objects.toString(r1)
            J9.a r1 = r12.getExistingPlaylistSession()
            r12.playlistSession = r1
            if (r1 != 0) goto L111
            int r1 = r12.launchMode
            if (r1 != r0) goto Lb9
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r12.createMediaEntityToAdd()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            boolean r0 = r12.isAddingMultipleItems
            if (r0 == 0) goto L79
            com.apple.android.music.model.CollectionItemView r0 = r12.itemToAddToPlaylist
            boolean r1 = r0 instanceof com.apple.android.music.model.Playlist
            if (r1 == 0) goto L79
            r1 = 0
            if (r0 == 0) goto L2f
            java.lang.String r0 = r0.getId()
            goto L30
        L2f:
            r0 = r1
        L30:
            if (r0 != 0) goto L79
            com.apple.android.music.model.CollectionItemView r0 = r12.itemToAddToPlaylist
            boolean r2 = r0 instanceof com.apple.android.music.model.Playlist
            if (r2 == 0) goto L3b
            r1 = r0
            com.apple.android.music.model.Playlist r1 = (com.apple.android.music.model.Playlist) r1
        L3b:
            if (r1 == 0) goto L76
            java.util.Map r0 = r1.getChildren()
            if (r0 == 0) goto L76
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L54:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L76
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = C9.C1012e.i(r2)
            boolean r2 = r9.add(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.add(r2)
            goto L54
        L76:
            r9.size()
        L79:
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
            if (r10 == 0) goto La9
            r0 = r10
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 == 0) goto La9
            I9.d r2 = new I9.d
            J9.a$b r3 = J9.a.b.NEW
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oj.e r1 = r1.z0()
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Uj.d r4 = Nj.H.a(r0)
            long r6 = r12.parentPid
            r11 = 4
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r8, r9, r10, r11)
            r12.playlistSession = r2
        La9:
            com.apple.android.music.model.CollectionItemView r0 = r12.itemToAddToPlaylist
            if (r0 == 0) goto Laf
            if (r8 == 0) goto Lb1
        Laf:
            if (r10 != 0) goto L128
        Lb1:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> r12 = r12.errorLiveData
            com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITHOUT_RETRY
            r12.postValue(r0)
            goto L128
        Lb9:
            com.apple.android.music.mediaapi.models.LibraryPlaylist r1 = new com.apple.android.music.mediaapi.models.LibraryPlaylist
            long r2 = r12.persistentId
            r1.<init>(r2)
            N6.f$a r2 = new N6.f$a
            r2.<init>()
            r3 = 0
            r2.f13181f = r3
            r3 = 1
            r2.f13160r = r3
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r4.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r4.forEntity(r1)
            N6.f r4 = new N6.f
            r4.<init>(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withMediaLibraryQueryParams(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.util.Set r2 = G.b.m(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withSources(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.util.Set r2 = G.b.m(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withMergeStrategy(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withQueryResults(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.build()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r2 = r2.getInstance()
            androidx.lifecycle.H r1 = r2.queryEntity(r1)
            b9.a r2 = new b9.a
            r2.<init>(r12, r0)
            androidx.lifecycle.MediatorLiveData r12 = androidx.lifecycle.Transformations.a(r1, r2)
            return r12
        L111:
            java.lang.String r0 = r12.getTitleFromPlaylistSession()
            java.lang.String r1 = ""
            if (r0 != 0) goto L11a
            r0 = r1
        L11a:
            r12.setUserPlaylistTitle(r0)
            java.lang.String r0 = r12.getDescriptionFromPlaylistSession()
            if (r0 != 0) goto L124
            goto L125
        L124:
            r1 = r0
        L125:
            r12.setUserPlaylistDescription(r1)
        L128:
            androidx.lifecycle.MutableLiveData r12 = new androidx.lifecycle.MutableLiveData
            r12.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r12.setValue(r0)
            return r12
    }

    private static final boolean loadDataForNewPlaylist$lambda$3(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r10, com.apple.android.music.mediaapi.repository.MediaApiResponse r11) {
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r11 == 0) goto L54
            if (r8 == 0) goto L54
            r0 = r8
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 == 0) goto L54
            r10.setPageResponse(r11)
            I9.d r0 = new I9.d
            J9.a$b r1 = J9.a.b.EXISTING
            Nj.L0 r11 = Gj.p.c()
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            Oj.e r2 = r2.z0()
            ei.e r11 = ei.e.a.C0675a.c(r11, r2)
            Uj.d r2 = Nj.H.a(r11)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = r10.getPageResponse()
            long r4 = r10.persistentId
            r6 = 0
            r7 = 0
            r9 = 48
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            r10.playlistSession = r0
            java.lang.String r11 = r10.getTitleFromPlaylistSession()
            java.lang.String r0 = ""
            if (r11 != 0) goto L44
            r11 = r0
        L44:
            r10.setUserPlaylistTitle(r11)
            java.lang.String r11 = r10.getDescriptionFromPlaylistSession()
            if (r11 != 0) goto L4e
            goto L4f
        L4e:
            r0 = r11
        L4f:
            r10.setUserPlaylistDescription(r0)
            r10 = 1
            return r10
        L54:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> r10 = r10.errorLiveData
            com.apple.android.music.collection.mediaapi.viewmodel.h r11 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITHOUT_RETRY
            r10.postValue(r11)
            r10 = 0
            return r10
    }

    private static final androidx.lifecycle.H result_delegate$lambda$1(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r3) {
            androidx.lifecycle.MutableLiveData<kotlin.Unit> r0 = r3.reloadTrigger
            U5.e r1 = new U5.e
            r2 = 3
            r1.<init>(r3, r2)
            androidx.lifecycle.MediatorLiveData r3 = androidx.lifecycle.Transformations.b(r0, r1)
            return r3
    }

    private static final androidx.lifecycle.H result_delegate$lambda$1$lambda$0(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0, kotlin.Unit r1) {
            androidx.lifecycle.H r1 = r0.loadDataForNewPlaylist()
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.Integer>> r0 = r0.selectedItemSateLiveData
            androidx.lifecycle.MediatorLiveData r0 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.e(r1, r0)
            return r0
    }

    public static /* synthetic */ void setArgs$default(com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r7, java.lang.Long r8, boolean r9, android.os.Bundle r10, com.apple.android.music.mediaapi.models.MediaEntity r11, long r12, int r14, java.lang.Object r15) {
            r15 = r14 & 2
            if (r15 == 0) goto L5
            r9 = 0
        L5:
            r2 = r9
            r9 = r14 & 16
            if (r9 == 0) goto Lc
            r12 = 0
        Lc:
            r0 = r7
            r1 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r0.setArgs(r1, r2, r3, r4, r5)
            return
    }

    private final void updateCustomArtworkInPlaylistSession(android.net.Uri r3) {
            r2 = this;
            java.lang.String r0 = android.os.Environment.getExternalStorageState()
            java.lang.String r1 = "mounted"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2a
            java.lang.String r0 = r3.getPath()
            if (r0 == 0) goto L2a
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L2a
            J9.a r2 = r2.playlistSession
            if (r2 == 0) goto L2a
            J6.f$a r0 = J6.f.a.PLAYLIST_ARTWORK_URL
            java.lang.String r3 = r3.toString()
            r2.setPlaylistProperty(r0, r3)
        L2a:
            return
    }

    private final java.lang.Object waitForSaveToComplete(long r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.c
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$c r0 = (com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.c) r0
            int r1 = r0.f39444c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39444c = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$c r0 = new com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$c
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f39442a
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f39444c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L82
            goto L7e
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L3b
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3b:
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4     // Catch: java.lang.Exception -> L82
            Xh.b r4 = r4.f37788r     // Catch: java.lang.Exception -> L82
            zh.l r1 = p502yh.a.a()     // Catch: java.lang.Exception -> L82
            Kh.p r4 = r4.i(r1)     // Catch: java.lang.Exception -> L82
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$d r1 = new com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$d     // Catch: java.lang.Exception -> L82
            r1.<init>(r5)     // Catch: java.lang.Exception -> L82
            Kh.j r4 = r4.f(r1)     // Catch: java.lang.Exception -> L82
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Exception -> L82
            r5 = 5
            Kh.y r4 = r4.o(r5)     // Catch: java.lang.Exception -> L82
            r0.f39444c = r2     // Catch: java.lang.Exception -> L82
            Nj.l r5 = new Nj.l     // Catch: java.lang.Exception -> L82
            kotlin.coroutines.Continuation r6 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Exception -> L82
            r5.<init>(r2, r6)     // Catch: java.lang.Exception -> L82
            r5.s()     // Catch: java.lang.Exception -> L82
            com.apple.android.music.utils.R0 r6 = new com.apple.android.music.utils.R0     // Catch: java.lang.Exception -> L82
            r6.<init>(r5)     // Catch: java.lang.Exception -> L82
            com.apple.android.music.utils.Q0 r0 = new com.apple.android.music.utils.Q0     // Catch: java.lang.Exception -> L82
            r1 = 0
            r0.<init>(r6, r1)     // Catch: java.lang.Exception -> L82
            r5.u(r0)     // Catch: java.lang.Exception -> L82
            r4.d(r6)     // Catch: java.lang.Exception -> L82
            java.lang.Object r4 = r5.r()     // Catch: java.lang.Exception -> L82
            if (r4 != r7) goto L7e
            return r7
        L7e:
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Exception -> L82
            goto L86
        L82:
            r4 = move-exception
            r4.getMessage()
        L86:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final com.apple.android.music.model.CoverArtworkRecipe getCoverArtworkRecipe() {
            r0 = this;
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.coverArtworkRecipe
            return r0
    }

    public final java.util.List<p277n7.a.C0776a> getCoversList() {
            r0 = this;
            java.util.List<n7.a$a> r0 = r0.coversList
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> getErrorLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.h> r0 = r0.errorLiveData
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getExistingPlaylist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.existingPlaylist
            return r0
    }

    public final F9.a getFilterByEntity() {
            r0 = this;
            F9.a r0 = r0.filterByEntity
            return r0
    }

    public final boolean getInitialPlaylistVisibility() {
            r0 = this;
            boolean r0 = r0.mInitialVisibility
            return r0
    }

    public final int getLaunchMode() {
            r0 = this;
            int r0 = r0.launchMode
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse getPageResponse() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.pageResponse
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "pageResponse"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final long getPersistentId() {
            r2 = this;
            long r0 = r2.persistentId
            return r0
    }

    public final java.lang.String getPlaylistImageUrl() {
            r0 = this;
            java.lang.String r0 = r0.playlistImageUrl
            return r0
    }

    public final java.lang.String[] getPlaylistImageUrls() {
            r0 = this;
            java.lang.String[] r0 = r0.playlistImageUrls
            return r0
    }

    public final J9.a getPlaylistSession() {
            r0 = this;
            J9.a r0 = r0.playlistSession
            return r0
    }

    public final androidx.lifecycle.H<kotlin.Pair<java.lang.Boolean, java.util.Set<java.lang.Integer>>> getResult() {
            r0 = this;
            ai.k r0 = r0.result$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.H r0 = (androidx.lifecycle.H) r0
            return r0
    }

    public final java.util.Set<java.lang.Integer> getSelectedItemIds() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.selectedItemIds
            return r0
    }

    public final boolean getTempArtwork() {
            r0 = this;
            boolean r0 = r0.tempArtwork
            return r0
    }

    public final java.lang.String getUserPlaylistDescription() {
            r0 = this;
            java.lang.String r0 = r0.userPlaylistDescription
            return r0
    }

    public final java.lang.String getUserPlaylistTitle() {
            r0 = this;
            java.lang.String r0 = r0.userPlaylistTitle
            return r0
    }

    public final boolean isShowOfflineContentOnly() {
            r0 = this;
            boolean r0 = r0.isShowOfflineContentOnly
            return r0
    }

    public final boolean isUserInputOnPlaylistVisibility() {
            r0 = this;
            boolean r0 = r0.mIsUserInputOnVisibility
            return r0
    }

    public final void refreshData() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<kotlin.Unit> r1 = r1.reloadTrigger
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r1.setValue(r0)
            return
    }

    public final void refreshState() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.Integer>> r0 = r1.selectedItemSateLiveData
            java.util.Set<java.lang.Integer> r1 = r1.selectedItemIds
            r0.postValue(r1)
            return
    }

    public final void removeSelectedTrackPositions() {
            r3 = this;
            java.util.Set<java.lang.Integer> r0 = r3.selectedItemIds
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            di.c r1 = p086di.c.f56890a
            java.util.List r0 = p042bi.v.E0(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L15:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r0.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            J9.a r2 = r3.playlistSession
            if (r2 == 0) goto L15
            r2.removeItemAtIdx(r1)
            goto L15
        L2d:
            return
    }

    public final void saveCoverRecipe(com.apple.android.music.model.CoverArtworkRecipe r1) {
            r0 = this;
            r0.coverArtworkRecipe = r1
            return
    }

    public final java.lang.Object savePlaylistSession(kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c> r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.b
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$b r0 = (com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel.b) r0
            int r1 = r0.f39441e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39441e = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$b r0 = new com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel$b
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f39439c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39441e
            r3 = 2
            r4 = 3
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L48
            if (r2 == r5) goto L42
            if (r2 == r3) goto L3a
            if (r2 != r4) goto L32
            com.apple.android.medialibrary.results.c r8 = r0.f39438b
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r0.f39437a
            p020ai.r.b(r9)
            goto L90
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            com.apple.android.medialibrary.results.c r8 = r0.f39438b
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r0.f39437a
            p020ai.r.b(r9)
            goto L7c
        L42:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r8 = r0.f39437a
            p020ai.r.b(r9)
            goto L5d
        L48:
            p020ai.r.b(r9)
            r9 = 0
            r8.tempArtwork = r9
            J9.a r9 = r8.playlistSession
            if (r9 == 0) goto Lc4
            r0.f39437a = r8
            r0.f39441e = r5
            java.lang.Object r9 = r9.x(r0)
            if (r9 != r1) goto L5d
            goto L8e
        L5d:
            com.apple.android.medialibrary.results.c r9 = (com.apple.android.medialibrary.results.c) r9
            if (r9 == 0) goto Lc4
            com.apple.android.medialibrary.results.SVMediaError r2 = r9.f37816a
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()
            com.apple.android.medialibrary.results.SVMediaError$a r7 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r2 != r7) goto Lc3
            r0.f39437a = r8
            r0.f39438b = r9
            r0.f39441e = r3
            long r2 = r9.f37817b
            java.lang.Object r2 = r8.waitForSaveToComplete(r2, r0)
            if (r2 != r1) goto L7a
            goto L8e
        L7a:
            r2 = r8
            r8 = r9
        L7c:
            com.apple.android.music.model.CollectionItemView r9 = r2.itemToAddToPlaylist
            if (r9 == 0) goto Lc2
            ja.Y r9 = p202ja.Y.f60604a
            r0.f39437a = r2
            r0.f39438b = r8
            r0.f39441e = r4
            java.lang.Enum r9 = r9.d(r0)
            if (r9 != r1) goto L8f
        L8e:
            return r1
        L8f:
            r0 = r2
        L90:
            com.apple.android.medialibrary.library.MediaLibrary$b r1 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary
            if (r9 != r1) goto Lc2
            com.apple.android.music.model.CollectionItemView r9 = r0.itemToAddToPlaylist
            if (r9 == 0) goto L9b
            r9.setInLibrary(r5)
        L9b:
            com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r9 = new com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent
            com.apple.android.music.model.CollectionItemView r1 = r0.itemToAddToPlaylist
            if (r1 == 0) goto La6
            java.lang.String r1 = r1.getId()
            goto La7
        La6:
            r1 = r6
        La7:
            r9.<init>(r1, r4)
            com.apple.android.music.model.CollectionItemView r0 = r0.itemToAddToPlaylist
            boolean r1 = r0 instanceof com.apple.android.music.model.BaseContentItem
            if (r1 == 0) goto Lb3
            r6 = r0
            com.apple.android.music.model.BaseContentItem r6 = (com.apple.android.music.model.BaseContentItem) r6
        Lb3:
            if (r6 == 0) goto Lb8
            r6.getArtistId()
        Lb8:
            P9.d r0 = new P9.d
            r1 = 27
            r0.<init>(r1, r9)
            P9.f.a(r0)
        Lc2:
            return r8
        Lc3:
            return r9
        Lc4:
            return r6
    }

    public final void saveTitleToPlaylistSession(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r2, r0)
            J9.a r1 = r1.playlistSession
            if (r1 == 0) goto Le
            J6.f$a r0 = J6.f.a.PLAYLIST_NAME
            r1.setPlaylistProperty(r0, r2)
        Le:
            return
    }

    public final void setArgs(java.lang.Long r3, boolean r4, android.os.Bundle r5, com.apple.android.music.mediaapi.models.MediaEntity r6, long r7) {
            r2 = this;
            if (r3 == 0) goto L7
            long r0 = r3.longValue()
            goto L9
        L7:
            r0 = 0
        L9:
            r2.persistentId = r0
            if (r6 == 0) goto Lf
            r2.existingPlaylist = r6
        Lf:
            r2.isAddItemToPlaylist = r4
            if (r5 == 0) goto L55
            java.lang.String r3 = "launchMode"
            r6 = 2
            int r3 = r5.getInt(r3, r6)
            r2.launchMode = r3
            r2.isLibraryContext = r4
            java.lang.String r3 = "intent_key_add_item_to_playlist_in_mode"
            r4 = 0
            boolean r3 = r5.getBoolean(r3, r4)
            r2.isAddItemToPlaylist = r3
            java.lang.String r3 = "intent_key_add_item_to_playlist"
            java.io.Serializable r3 = r5.getSerializable(r3)
            boolean r6 = r3 instanceof com.apple.android.music.model.CollectionItemView
            if (r6 == 0) goto L34
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            goto L35
        L34:
            r3 = 0
        L35:
            if (r3 != 0) goto L39
            com.apple.android.music.model.CollectionItemView r3 = r2.itemToAddToPlaylist
        L39:
            r2.itemToAddToPlaylist = r3
            java.lang.String r3 = "intent_key_is_adding_multiple_items_to_playlist"
            boolean r3 = r5.getBoolean(r3, r4)
            r2.isAddingMultipleItems = r3
            java.lang.String r3 = "intent_key_filter_by_entity"
            android.os.Parcelable r3 = r5.getParcelable(r3)
            F9.a r3 = (F9.a) r3
            r2.filterByEntity = r3
            java.lang.String r3 = "intent_key_library_downloaded_music"
            boolean r3 = r5.getBoolean(r3)
            r2.isShowOfflineContentOnly = r3
        L55:
            r2.parentPid = r7
            return
    }

    public final void setCoverArtworkRecipe(com.apple.android.music.model.CoverArtworkRecipe r1) {
            r0 = this;
            r0.coverArtworkRecipe = r1
            return
    }

    public final void setCoversList(java.util.List<p277n7.a.C0776a> r1) {
            r0 = this;
            r0.coversList = r1
            return
    }

    public final void setFilterByEntity(F9.a r1) {
            r0 = this;
            r0.filterByEntity = r1
            return
    }

    public final void setLaunchMode(int r1) {
            r0 = this;
            r0.launchMode = r1
            return
    }

    public final void setPageResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.pageResponse = r2
            return
    }

    public final void setPersistentId(long r1) {
            r0 = this;
            r0.persistentId = r1
            return
    }

    public final void setPlaylistImageUrl(java.lang.String r1) {
            r0 = this;
            r0.playlistImageUrl = r1
            return
    }

    public final void setPlaylistImageUrls(java.lang.String[] r1) {
            r0 = this;
            r0.playlistImageUrls = r1
            return
    }

    public final void setShowOfflineContentOnly(boolean r1) {
            r0 = this;
            r0.isShowOfflineContentOnly = r1
            return
    }

    public final void setTempArtwork(boolean r1) {
            r0 = this;
            r0.tempArtwork = r1
            return
    }

    public final void setUserInputOnPlaylistVisibility(boolean r1) {
            r0 = this;
            r0.mIsUserInputOnVisibility = r1
            return
    }

    public final void setUserPlaylistDescription(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 63
            android.text.Spanned r2 = android.text.Html.fromHtml(r2, r0)
            java.lang.String r2 = r2.toString()
            r1.userPlaylistDescription = r2
            return
    }

    public final void setUserPlaylistTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 63
            android.text.Spanned r2 = android.text.Html.fromHtml(r2, r0)
            java.lang.String r2 = r2.toString()
            r1.userPlaylistTitle = r2
            return
    }

    public final void storeInitialPlaylistVisibility(boolean r1) {
            r0 = this;
            r0.mInitialVisibility = r1
            return
    }

    public final void updatePlaylistWithCroppedImage(android.net.Uri r6) {
            r5 = this;
            java.lang.String r0 = "customArtworkUri"
            kotlin.jvm.internal.l.g(r6, r0)
            r5.updateCustomArtworkInPlaylistSession(r6)
            long r0 = r5.persistentId
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L3d
            i7.j r2 = p179i7.j.INSTANCE
            r2.s(r0)
            long r0 = r5.persistentId
            r2.u(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r5.getExistingPlaylist()
            r1 = 0
            if (r0 == 0) goto L2c
            r3 = 0
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r1, r3)
            if (r0 == 0) goto L2c
            java.lang.String r1 = r0.getArtworkToken()
        L2c:
            long r3 = r5.persistentId
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.String r0 = com.apple.android.music.common.N.q(r3, r1, r0)
            if (r0 == 0) goto L3a
            r2.v(r0)
            goto L3d
        L3a:
            C3.C0993k.e()
        L3d:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r5.existingPlaylist
            if (r0 == 0) goto L58
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L58
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = new com.apple.android.music.mediaapi.models.internals.Artwork
            java.lang.String r6 = r6.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            r1.<init>(r6)
            r0.setArtwork(r1)
        L58:
            r6 = 1
            r5.tempArtwork = r6
            r5.refreshData()
            return
    }
}
