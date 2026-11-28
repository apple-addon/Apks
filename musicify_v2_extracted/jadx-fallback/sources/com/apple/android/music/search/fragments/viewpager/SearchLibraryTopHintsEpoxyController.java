package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010 H\u0014¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020/¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u000f2\u0006\u0010,\u001a\u000202¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010,\u001a\u000205¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b@\u0010?J!\u0010A\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bA\u0010?J!\u0010B\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010?J!\u0010C\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bC\u0010?J\u0015\u0010D\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bD\u0010EJ\u001f\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010LJ!\u0010M\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bM\u0010?R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010NR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010OR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010TR$\u0010V\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R0\u0010]\u001a\u0010\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\"\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0017\u0010e\u001a\u00020J8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR0\u0010k\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020J0ij\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020J`j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006m"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/b;", "mViewCtrl", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V", "", "isAddMusicMode", "", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "appSearchResultsResponse", "setData", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "hasResults", "()Z", "buildModels", "()V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "item", "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "isLibraryHintsEmpty", "()Ljava/lang/Boolean;", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "putBackSwipedItem", "(I)V", "", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "onSwipeAction", "LHa/b;", "LHa/c;", "LGa/b;", "Landroidx/lifecycle/C;", "libraryTopHintsResponseApp", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Z", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchLibraryTopHintsEpoxyController extends com.airbnb.epoxy.r implements Ha.a {
    public static final int $stable = 8;
    private final p398t8.c containerDownloadProgressListener;
    private java.util.Map<java.lang.String, java.lang.Integer> idsToIndex;
    private N8.d impressionLogger;
    private boolean isAddMusicMode;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse libraryTopHintsResponseApp;
    private final Ha.b mSearchItemClickListener;
    private final Ha.c mSearchPlaylistEditListener;
    private final Ga.b mViewCtrl;
    private com.apple.android.music.player.C3882a playbackState;
    private final java.util.HashMap<java.lang.String, p398t8.c> trackProgressListenerMap;
    private final androidx.lifecycle.C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController f48965a;

        /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0571a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48966a = null;

            static {
                    t8.d[] r0 = p398t8.d.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    t8.d r1 = p398t8.d.IDLE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    t8.d r1 = p398t8.d.REQUEST_RECEIVED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    t8.d r1 = p398t8.d.START     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L3d
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                    r2 = 6
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
                L3d:
                    com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.a.C0571a.f48966a = r0
                    return
            }
        }

        public a(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f48965a = r1
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r1) {
                r0 = this;
                return
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b r5, p398t8.d r6) {
                r4 = this;
                java.lang.String r0 = "newState"
                kotlin.jvm.internal.l.g(r6, r0)
                if (r5 == 0) goto La
                r5.getId()
            La:
                if (r5 == 0) goto Ldb
                com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r4 = r4.f48965a
                java.util.Map r0 = r4.getIdsToIndex()
                r1 = 0
                if (r0 == 0) goto L20
                java.lang.String r2 = r5.getId()
                java.lang.Object r0 = r0.get(r2)
                java.lang.Integer r0 = (java.lang.Integer) r0
                goto L21
            L20:
                r0 = r1
            L21:
                if (r0 == 0) goto L3a
                int r0 = r0.intValue()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.access$getLibraryTopHintsResponseApp$p(r4)
                if (r2 == 0) goto L3a
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto L3a
                java.lang.Object r0 = r2.get(r0)
                r1 = r0
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            L3a:
                if (r1 == 0) goto L3f
                r1.getId()
            L3f:
                if (r1 == 0) goto L44
                r1.getPersistentId()
            L44:
                r6.toString()
                if (r1 == 0) goto Ldb
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
                if (r0 != 0) goto L61
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                java.lang.Long r2 = r1.getPersistentId()
                if (r2 == 0) goto L5c
                long r2 = r2.longValue()
                goto L5e
            L5c:
                r2 = 0
            L5e:
                r0.<init>(r2)
            L61:
                r1.setLibraryAttributes(r0)
                int[] r0 = com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.a.C0571a.f48966a
                int r6 = r6.ordinal()
                r6 = r0[r6]
                r0 = 8
                r2 = 1
                switch(r6) {
                    case 1: goto Lcf;
                    case 2: goto Lcf;
                    case 3: goto Lae;
                    case 4: goto L9a;
                    case 5: goto L9a;
                    case 6: goto L73;
                    default: goto L72;
                }
            L72:
                goto Ld8
            L73:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r1.getLibraryAttributes()
                if (r6 == 0) goto L7c
                r6.setDownloaded(r2)
            L7c:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r1.getLibraryAttributes()
                if (r6 == 0) goto L86
                r0 = 3
                r6.setActionButtonState(r0)
            L86:
                java.util.HashMap r6 = com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.access$getTrackProgressListenerMap$p(r4)
                java.lang.String r5 = r5.getId()
                java.lang.Object r5 = r6.remove(r5)
                t8.c r5 = (p398t8.c) r5
                if (r5 == 0) goto Ld8
                com.apple.android.music.download.controller.a.u(r5)
                goto Ld8
            L9a:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto La4
                r6 = 0
                r5.setDownloaded(r6)
            La4:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Ld8
                r5.setActionButtonState(r2)
                goto Ld8
            Lae:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lb7
                r5.setActionButtonState(r0)
            Lb7:
                java.lang.String r5 = r1.getId()
                java.lang.Long r6 = r1.getPersistentId()
                if (r5 == 0) goto Ld8
                if (r6 == 0) goto Ld8
                long r0 = r6.longValue()
                t8.c r5 = com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.access$getTrackDownloadProgressListener(r4, r5, r0)
                com.apple.android.music.download.controller.a.q(r5)
                goto Ld8
            Lcf:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Ld8
                r5.setActionButtonState(r0)
            Ld8:
                r4.requestModelBuild()
            Ldb:
                return
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController f48968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f48969c;

        public b(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1, java.lang.String r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f48967a = r2
                r0.f48968b = r1
                r0.f48969c = r3
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r2 = this;
                long r0 = r2.f48969c
                java.lang.String r2 = java.lang.String.valueOf(r0)
                return r2
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r4) {
                r3 = this;
                com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0 = r3.f48968b
                java.util.Map r1 = r0.getIdsToIndex()
                r2 = 0
                if (r1 == 0) goto L12
                java.lang.String r3 = r3.f48967a
                java.lang.Object r3 = r1.get(r3)
                java.lang.Integer r3 = (java.lang.Integer) r3
                goto L13
            L12:
                r3 = r2
            L13:
                if (r3 == 0) goto L2c
                int r3 = r3.intValue()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController.access$getLibraryTopHintsResponseApp$p(r0)
                if (r1 == 0) goto L2c
                java.util.List r1 = r1.getData()
                if (r1 == 0) goto L2c
                java.lang.Object r3 = r1.get(r3)
                r2 = r3
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            L2c:
                if (r2 == 0) goto L64
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
                if (r3 == 0) goto L4a
                boolean r3 = r3.isDownloaded()
                r1 = 1
                if (r3 != r1) goto L4a
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
                if (r3 == 0) goto L61
                r4 = 0
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.setDownloadProgress(r4)
                goto L61
            L4a:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
                if (r3 == 0) goto L54
                r1 = 2
                r3.setActionButtonState(r1)
            L54:
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
                if (r3 == 0) goto L61
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.setDownloadProgress(r4)
            L61:
                r0.requestModelBuild()
            L64:
                return
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b r1, p398t8.d r2) {
                r0 = this;
                return
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    public SearchLibraryTopHintsEpoxyController(Ha.b r2, Ha.c r3, Ga.b r4, androidx.lifecycle.C r5) {
            r1 = this;
            java.lang.String r0 = "mViewCtrl"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.mSearchItemClickListener = r2
            r1.mSearchPlaylistEditListener = r3
            r1.mViewCtrl = r4
            r1.viewLifecycleOwner = r5
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.idsToIndex = r2
            com.apple.android.music.player.a r2 = com.apple.android.music.player.C3882a.f46318g
            r1.playbackState = r2
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$a r2 = new com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$a
            r2.<init>(r1)
            r1.containerDownloadProgressListener = r2
            java.util.HashMap r2 = new java.util.HashMap
            r3 = 10
            r2.<init>(r3)
            r1.trackProgressListenerMap = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, Fa.g r2, Fa.c r3, int r4) {
            buildModels$lambda$12$lambda$11(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse access$getLibraryTopHintsResponseApp$p(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0) {
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.libraryTopHintsResponseApp
            return r0
    }

    public static final /* synthetic */ p398t8.c access$getTrackDownloadProgressListener(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0, java.lang.String r1, long r2) {
            t8.c r0 = r0.getTrackDownloadProgressListener(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.util.HashMap access$getTrackProgressListenerMap$p(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0) {
            java.util.HashMap<java.lang.String, t8.c> r0 = r0.trackProgressListenerMap
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            buildModels$lambda$12$lambda$11$lambda$10(r0, r1, r2, r3)
            return
    }

    private static final boolean buildModels$lambda$0(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.getContentType()
            r1 = 6
            if (r0 == r1) goto L2d
            int r0 = r2.getContentType()
            r1 = 7
            if (r0 == r1) goto L2d
            int r0 = r2.getContentType()
            r1 = 26
            if (r0 == r1) goto L2d
            int r0 = r2.getContentType()
            r1 = 30
            if (r0 == r1) goto L2d
            int r2 = r2.getContentType()
            r0 = 27
            if (r2 == r0) goto L2d
            r2 = 1
            return r2
        L2d:
            r2 = 0
            return r2
    }

    private static final boolean buildModels$lambda$1(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.getContentType()
            r1 = 2
            if (r0 == r1) goto L16
            int r2 = r2.getContentType()
            r0 = 14
            if (r2 == r0) goto L16
            r2 = 1
            return r2
        L16:
            r2 = 0
            return r2
    }

    private static final void buildModels$lambda$12$lambda$11(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, Fa.g r3, Fa.c r4, int r5) {
            com.apple.android.music.common.views.TintableImageView r3 = r4.n()
            com.apple.android.music.search.fragments.viewpager.t r0 = new com.apple.android.music.search.fragments.viewpager.t
            r0.<init>()
            r3.setOnClickListener(r0)
            com.apple.android.music.common.views.CustomCheckBox r3 = r4.d()
            com.apple.android.music.search.fragments.viewpager.u r0 = new com.apple.android.music.search.fragments.viewpager.u
            r0.<init>(r1, r2, r5)
            r3.setOnCheckedChangeListener(r0)
            android.widget.ImageView r3 = r4.i()
            com.apple.android.music.listennow.D r4 = new com.apple.android.music.listennow.D
            r0 = 1
            r4.<init>(r1, r2, r5, r0)
            r3.setOnClickListener(r4)
            return
    }

    private static final void buildModels$lambda$12$lambda$11$lambda$10(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            Ga.b r1 = r1.mViewCtrl
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.q(r2, r4, r3, r0)
            return
    }

    private static final void buildModels$lambda$12$lambda$11$lambda$8(android.view.View r0) {
            return
    }

    private static final void buildModels$lambda$12$lambda$11$lambda$9(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.widget.CompoundButton r4, boolean r5) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r5 == 0) goto Lf
            Ha.c r1 = r1.mSearchPlaylistEditListener
            if (r1 == 0) goto L16
            r1.C0(r2, r3)
            return
        Lf:
            Ha.c r1 = r1.mSearchPlaylistEditListener
            if (r1 == 0) goto L16
            r1.U0(r2)
        L16:
            return
    }

    public static /* synthetic */ boolean c(com.airbnb.epoxy.AbstractC3245w r0, com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1, int r2, android.view.View r3) {
            boolean r0 = onModelBound$lambda$16(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void d(com.airbnb.epoxy.AbstractC3245w r0, com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r1, int r2, android.view.View r3) {
            onModelBound$lambda$14(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.widget.CompoundButton r3, boolean r4) {
            buildModels$lambda$12$lambda$11$lambda$9(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void f(android.view.View r0) {
            buildModels$lambda$12$lambda$11$lambda$8(r0)
            return
    }

    private final p398t8.c getTrackDownloadProgressListener(java.lang.String r2, long r3) {
            r1 = this;
            java.util.HashMap<java.lang.String, t8.c> r0 = r1.trackProgressListenerMap
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L14
            java.util.HashMap<java.lang.String, t8.c> r1 = r1.trackProgressListenerMap
            java.lang.Object r1 = r1.get(r2)
            kotlin.jvm.internal.l.d(r1)
            t8.c r1 = (p398t8.c) r1
            return r1
        L14:
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$b r0 = new com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$b
            r0.<init>(r1, r2, r3)
            java.util.HashMap<java.lang.String, t8.c> r1 = r1.trackProgressListenerMap
            r1.put(r2, r0)
            return r0
    }

    private static final void onModelBound$lambda$14(com.airbnb.epoxy.AbstractC3245w r3, com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r4, int r5, android.view.View r6) {
            boolean r0 = r3 instanceof Fa.g
            if (r0 == 0) goto L1f
            Fa.g r3 = (Fa.g) r3
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f4171x
            Ga.b r1 = r4.mViewCtrl
            kotlin.jvm.internal.l.d(r6)
            r2 = 0
            r1.j(r0, r6, r5, r2)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f4171x
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r3.setFromLibrary(r5)
            Ha.b r4 = r4.mSearchItemClickListener
            if (r4 == 0) goto L1f
            r4.o(r3)
        L1f:
            return
    }

    private static final boolean onModelBound$lambda$16(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r2, int r3, android.view.View r4) {
            boolean r0 = r1 instanceof Fa.g
            if (r0 == 0) goto L11
            Fa.g r1 = (Fa.g) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f4171x
            Ga.b r2 = r2.mViewCtrl
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r2.q(r1, r4, r3, r0)
        L11:
            r1 = 1
            return r1
    }

    private final void onSwipeAction(com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r1 = this;
            if (r2 == 0) goto L5
            r2.getTitle()
        L5:
            if (r2 == 0) goto La
            r2.getId()
        La:
            r1.putBackSwipedItem(r3)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto L2b
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.isReady()
            r0 = 1
            if (r3 != r0) goto L2b
            Ga.b r1 = r1.mViewCtrl
            Ga.b.z0(r1, r2)
            if (r2 == 0) goto L32
            int r1 = r2.getContentType()
            com.apple.android.music.search.fragments.viewpager.F.a.n(r2, r1)
            return
        L2b:
            Ha.b r1 = r1.mSearchItemClickListener
            if (r1 == 0) goto L32
            r1.c0()
        L32:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
            r10 = this;
            r0 = 1
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r10.libraryTopHintsResponseApp
            if (r1 == 0) goto L153
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L153
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L41
            java.lang.Object r3 = r1.next()
            r4 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            boolean r5 = r10.isAddMusicMode
            if (r5 == 0) goto L2d
            boolean r5 = buildModels$lambda$0(r4)
            if (r5 == 0) goto L16
        L2d:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r5 = r5.areMusicVideosAllowed()
            if (r5 != 0) goto L3d
            boolean r4 = buildModels$lambda$1(r4)
            if (r4 == 0) goto L16
        L3d:
            r2.add(r3)
            goto L16
        L41:
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L4f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L6a
            java.lang.Object r4 = r2.next()
            r5 = r4
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            java.lang.String r5 = r5.getId()
            boolean r5 = r1.add(r5)
            if (r5 == 0) goto L4f
            r3.add(r4)
            goto L4f
        L6a:
            java.util.Iterator r1 = r3.iterator()
            r2 = 0
            r3 = r2
        L70:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L153
            java.lang.Object r4 = r1.next()
            int r5 = r3 + 1
            if (r3 < 0) goto L14e
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            Fa.g r6 = new Fa.g
            r6.<init>(r4)
            androidx.lifecycle.C r7 = r10.viewLifecycleOwner
            r6.l = r7
            java.lang.String r7 = r4.getId()
            if (r7 == 0) goto L9a
            java.util.Map<java.lang.String, java.lang.Integer> r8 = r10.idsToIndex
            if (r8 == 0) goto L9a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r8.put(r7, r9)
        L9a:
            Ha.c r7 = r10.mSearchPlaylistEditListener
            if (r7 == 0) goto Lad
            java.lang.Boolean r7 = r7.isItemInSession(r4)
            if (r7 == 0) goto Lad
            boolean r7 = r7.booleanValue()
            r6.t()
            r6.f4165Q = r7
        Lad:
            boolean r7 = r10.isAddMusicMode
            r6.f4163L = r7
            boolean r7 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r4)
            r6.f4168V = r7
            com.apple.android.music.player.a r7 = r10.playbackState
            boolean r7 = r7.c(r4)
            r6.t()
            r6.f4170X = r7
            boolean r7 = r4.isAvailable()
            if (r7 == 0) goto Lef
            Ha.c r7 = r10.mSearchPlaylistEditListener
            if (r7 == 0) goto Ld1
            boolean r7 = r7.Y0(r4)
            goto Ld2
        Ld1:
            r7 = r0
        Ld2:
            r7 = r7 ^ r0
            r6.f4164M = r7
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r4.getLibraryAttributes()
            if (r7 == 0) goto Leb
            com.apple.android.music.download.controller.a r7 = com.apple.android.music.download.controller.a.f43025a
            r7.getClass()
            int r7 = com.apple.android.music.download.controller.a.i(r4)
            r4.getTitle()
            r6.O(r7)
            goto Lf5
        Leb:
            r6.O(r2)
            goto Lf5
        Lef:
            r4.getTitle()
            r6.O(r2)
        Lf5:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r4.getLibraryAttributes()
            if (r7 == 0) goto L110
            boolean r7 = r7.isDownloaded()
            if (r7 != r0) goto L110
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r4.getAttributes()
            if (r7 == 0) goto L125
            r8 = 0
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r7.setDownloadProgress(r8)
            goto L125
        L110:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r4.getAttributes()
            if (r7 == 0) goto L125
            java.lang.Float r7 = r7.getDownloadProgress()
            if (r7 == 0) goto L125
            float r7 = r7.floatValue()
            r6.t()
            r6.f4166T = r7
        L125:
            J4.X3 r7 = new J4.X3
            r7.<init>(r10, r4)
            r6.t()
            r6.f4173Y = r7
            java.lang.String r4 = r4.getId()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r4)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            r6.p(r3)
            r10.addInternal(r6)
            r6.e(r10)
            r3 = r5
            goto L70
        L14e:
            p042bi.o.z()
            r10 = 0
            throw r10
        L153:
            return
    }

    public final p398t8.c getContainerDownloadProgressListener() {
            r0 = this;
            t8.c r0 = r0.containerDownloadProgressListener
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Integer> getIdsToIndex() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.idsToIndex
            return r0
    }

    public final N8.d getImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            return r0
    }

    public final boolean hasResults() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.libraryTopHintsResponseApp
            if (r1 == 0) goto L9
            java.util.List r1 = r1.getData()
            goto La
        L9:
            r1 = 0
        La:
            java.util.Collection r1 = (java.util.Collection) r1
            r0 = 1
            if (r1 == 0) goto L18
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L16
            goto L18
        L16:
            r1 = 0
            goto L19
        L18:
            r1 = r0
        L19:
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.Boolean isLibraryHintsEmpty() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.libraryTopHintsResponseApp
            if (r0 == 0) goto L13
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L13
            boolean r0 = r0.isEmpty()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            r0.onSwipeAction(r1, r2)
            return
    }

    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.idsToIndex
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r3 = r3.f3287a
            java.lang.Object r3 = r0.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            goto L14
        L13:
            r3 = r1
        L14:
            if (r3 == 0) goto L2b
            int r3 = r3.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r2.libraryTopHintsResponseApp
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L2b
            java.lang.Object r3 = r0.get(r3)
            r1 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2b:
            if (r1 == 0) goto L34
            Ha.b r2 = r2.mSearchItemClickListener
            if (r2 == 0) goto L34
            r2.Y(r1)
        L34:
            return
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            r0.putBackSwipedItem(r2)
            if (r1 == 0) goto L15
            Ga.b r0 = r0.mViewCtrl
            r0.X(r1)
            return
        L15:
            Ha.b r0 = r0.mSearchItemClickListener
            if (r0 == 0) goto L1c
            r0.c0()
        L1c:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onAttachedToRecyclerView(r2)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L13
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L19
            r2 = 1
            r1.f33095b0 = r2
        L19:
            return
    }

    @Override // Ha.a
    public void onDeleteFromLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            if (r3 == 0) goto L5
            r3.getTitle()
        L5:
            if (r3 == 0) goto La
            r3.getId()
        La:
            r2.putBackSwipedItem(r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L2d
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r4 = r4.isReady()
            r0 = 1
            if (r4 != r0) goto L2d
            Ga.b r2 = r2.mViewCtrl
            boolean r4 = r2.f41691H
            if (r3 != 0) goto L23
            goto L34
        L23:
            r0 = 0
            r1 = 0
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r0, r1)
            r2.v0(r3, r4)
            return
        L2d:
            Ha.b r2 = r2.mSearchItemClickListener
            if (r2 == 0) goto L34
            r2.c0()
        L34:
            return
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            r0.onSwipeAction(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(com.airbnb.epoxy.J r8, com.airbnb.epoxy.AbstractC3245w<?> r9, int r10, com.airbnb.epoxy.AbstractC3245w<?> r11) {
            r7 = this;
            java.lang.String r11 = "holder"
            kotlin.jvm.internal.l.g(r8, r11)
            java.lang.String r11 = "boundModel"
            kotlin.jvm.internal.l.g(r9, r11)
            com.apple.android.music.search.fragments.viewpager.s r11 = new com.apple.android.music.search.fragments.viewpager.s
            r11.<init>(r9, r7, r10)
            android.view.View r8 = r8.f33215a
            r8.setOnClickListener(r11)
            com.apple.android.music.listennow.B r11 = new com.apple.android.music.listennow.B
            r0 = 1
            r11.<init>(r10, r0, r9, r7)
            r8.setOnLongClickListener(r11)
            boolean r8 = r9 instanceof Fa.g
            if (r8 == 0) goto La2
            Fa.g r9 = (Fa.g) r9
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r0 = 1
            r11.<init>(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r9.f4171x
            java.lang.String r1 = r9.getId()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "lyricSnippet"
            java.lang.String r4 = "libraryItem"
            r2.put(r3, r4)
            java.lang.String r3 = "artistName"
            r2.put(r3, r4)
            N8.c$c r3 = N8.c.Companion
            r3.getClass()
            boolean r3 = N8.c.C0128c.c(r9)
            if (r3 == 0) goto L57
            java.lang.String r3 = "playType"
            java.lang.String r5 = "trackSelection"
            r2.put(r3, r5)
        L57:
            boolean r3 = r2.isEmpty()
            r5 = 0
            if (r3 != 0) goto L5f
            goto L60
        L5f:
            r2 = r5
        L60:
            N8.c r3 = new N8.c
            r3.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r3.f13212a = r1
            r1 = 0
            r3.f13213b = r1
            java.lang.String r6 = "ContentListItem"
            r3.f13214c = r6
            r3.f13215d = r5
            r3.f13216e = r10
            r3.f13217f = r8
            r3.f13218g = r5
            r3.f13220i = r2
            r3.f13221j = r5
            r3.f13224n = r4
            r3.f13225o = r4
            r3.f13222k = r11
            r3.f13226p = r5
            r3.f13227q = r4
            r3.f13228r = r1
            r3.f13229s = r1
            r3.l = r5
            r3.f13223m = r5
            r3.f13219h = r5
            r3.f13230t = r5
            r3.f13231u = r0
            N8.d r7 = r7.impressionLogger
            if (r7 == 0) goto La2
            java.lang.String r8 = r9.getRecommendationId()
            r7.h(r3, r8)
        La2:
            return
    }

    public final void onPersistentIdUpdated(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            r5.getId()
            r5.getPersistentId()
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r4.idsToIndex
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.String r2 = r5.getId()
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r4.libraryTopHintsResponseApp
            if (r2 == 0) goto L33
            java.util.List r2 = r2.getData()
            if (r2 == 0) goto L33
            java.lang.Object r0 = r2.get(r0)
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L33:
            if (r1 == 0) goto L67
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            if (r0 != 0) goto L4d
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r5 = r5.getPersistentId()
            if (r5 == 0) goto L48
            long r2 = r5.longValue()
            goto L4a
        L48:
            r2 = 0
        L4a:
            r0.<init>(r2)
        L4d:
            java.lang.Long r5 = r1.getPersistentId()
            if (r5 == 0) goto L5a
            long r2 = r5.longValue()
            r0.setPersistentId(r2)
        L5a:
            r5 = 1
            r0.setInMyLibrary(r5)
            r0.setActionButtonState(r5)
            r1.setLibraryAttributes(r0)
            r4.requestModelBuild()
        L67:
            return
    }

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            r0.putBackSwipedItem(r2)
            if (r1 == 0) goto L15
            Ga.b r0 = r0.mViewCtrl
            r0.d0(r1)
            return
        L15:
            Ha.b r0 = r0.mSearchItemClickListener
            if (r0 == 0) goto L1c
            r0.c0()
        L1c:
            return
    }

    public final void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r7) {
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r6.idsToIndex
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r2 = r7.f3287a
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L2b
            int r0 = r0.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r6.libraryTopHintsResponseApp
            if (r2 == 0) goto L2b
            java.util.List r2 = r2.getData()
            if (r2 == 0) goto L2b
            java.lang.Object r0 = r2.get(r0)
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2b:
            if (r1 == 0) goto L67
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            r2 = 1
            if (r0 == 0) goto L37
            r0.setInMyLibrary(r2)
        L37:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            if (r0 == 0) goto L40
            r0.setDownloaded(r2)
        L40:
            java.lang.Long r0 = r1.getPersistentId()
            if (r0 != 0) goto L47
            goto L5a
        L47:
            long r2 = r0.longValue()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L5a
            long r2 = r7.f3288b
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 == 0) goto L5a
            r1.setPersistentId(r2)
        L5a:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r1.getLibraryAttributes()
            if (r7 == 0) goto L64
            r0 = 0
            r7.setActionButtonState(r0)
        L64:
            r6.requestModelBuild()
        L67:
            return
    }

    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r5) {
            r4 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r4.idsToIndex
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r5 = r5.f3287a
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L14
        L13:
            r5 = r1
        L14:
            if (r5 == 0) goto L2b
            int r5 = r5.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r4.libraryTopHintsResponseApp
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L2b
            java.lang.Object r5 = r0.get(r5)
            r1 = r5
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2b:
            if (r1 == 0) goto L51
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            r0 = 0
            if (r5 == 0) goto L37
            r5.setInMyLibrary(r0)
        L37:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L40
            r5.setDownloaded(r0)
        L40:
            r2 = 0
            r1.setPersistentId(r2)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L4e
            r5.setActionButtonState(r0)
        L4e:
            r4.requestModelBuild()
        L51:
            return
    }

    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.idsToIndex
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r3 = r3.f3287a
            java.lang.Object r3 = r0.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            goto L14
        L13:
            r3 = r1
        L14:
            if (r3 == 0) goto L2b
            int r3 = r3.intValue()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r2.libraryTopHintsResponseApp
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L2b
            java.lang.Object r3 = r0.get(r3)
            r1 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2b:
            if (r1 == 0) goto L44
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r1.getLibraryAttributes()
            if (r3 == 0) goto L37
            r0 = 0
            r3.setDownloaded(r0)
        L37:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r1.getLibraryAttributes()
            if (r3 == 0) goto L41
            r0 = 1
            r3.setActionButtonState(r0)
        L41:
            r2.requestModelBuild()
        L44:
            return
    }

    public final void putBackSwipedItem(int r2) {
            r1 = this;
            r1.isBuildingModels()
            boolean r0 = r1.isBuildingModels()
            if (r0 != 0) goto Lc
            r1.notifyModelChanged(r2)
        Lc:
            return
    }

    public final void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            return
    }

    public final void setData(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.libraryTopHintsResponseApp = r1
            r0.requestModelBuild()
            return
    }

    public final void setIdsToIndex(java.util.Map<java.lang.String, java.lang.Integer> r1) {
            r0 = this;
            r0.idsToIndex = r1
            return
    }

    public final void setImpressionLogger(N8.d r1) {
            r0 = this;
            r0.impressionLogger = r1
            return
    }

    public final void setPlaybackState(com.apple.android.music.player.C3882a r2) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.player.a r0 = r1.playbackState
            r1.playbackState = r2
            boolean r2 = r2.e(r0)
            if (r2 == 0) goto L19
            boolean r2 = r1.hasResults()
            if (r2 != 0) goto L16
            goto L19
        L16:
            r1.requestModelBuild()
        L19:
            return
    }
}
