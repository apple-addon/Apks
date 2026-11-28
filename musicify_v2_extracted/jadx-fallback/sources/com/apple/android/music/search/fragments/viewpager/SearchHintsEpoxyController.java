package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 p2\u00020\u00012\u00020\u0002:\u0001qB+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010 H\u0014¢\u0006\u0004\b%\u0010&J#\u0010(\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030 H\u0014¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u000f2\u0006\u0010/\u001a\u000202¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010/\u001a\u000205¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u000f2\u0006\u0010/\u001a\u000208¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020;H\u0014¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bA\u0010@J!\u0010B\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010@J!\u0010C\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bC\u0010@J!\u0010D\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bD\u0010@J\u0015\u0010E\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bE\u0010FJ\u001f\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020\u00162\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010LJ!\u0010N\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010M\u001a\u00020\"H\u0002¢\u0006\u0004\bN\u0010@R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010OR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010PR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010QR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010RR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010VR$\u0010X\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R0\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010g\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010bR\u0017\u0010h\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR0\u0010n\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020J0lj\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020J`m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/b;", "mViewCtrl", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V", "", "isAddMusicMode", "", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "resultsHintsResponse", "setData", "(Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;)V", "", "currentSearchingTerm", "setCurrentSearchingTerm", "(Ljava/lang/String;)V", "hasResults", "()Z", "buildModels", "()V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "model", "onModelUnbound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "item", "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "putBackSwipedItem", "(I)V", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "uiItemPosition", "onSwipeAction", "LHa/b;", "LHa/c;", "LGa/b;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "mCurrentSearchingTerm", "Ljava/lang/String;", "Z", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "index", "J", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "idsVisible", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchHintsEpoxyController extends com.airbnb.epoxy.r implements Ha.a {
    public static final int $stable = 8;
    public static final com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "SearchHintsEpoxyController";
    private final p398t8.c containerDownloadProgressListener;
    private java.util.Map<java.lang.String, java.lang.Integer> idsToIndex;
    private java.util.Map<java.lang.String, java.lang.Boolean> idsVisible;
    private N8.d impressionLogger;
    private long index;
    private boolean isAddMusicMode;
    private java.lang.String mCurrentSearchingTerm;
    private final Ha.b mSearchItemClickListener;
    private final Ha.c mSearchPlaylistEditListener;
    private final Ga.b mViewCtrl;
    private com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse resultsHintsResponse;
    private final java.util.HashMap<java.lang.String, p398t8.c> trackProgressListenerMap;
    private final androidx.lifecycle.C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController f48960a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48961a = null;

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
                    com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.b.a.f48961a = r0
                    return
            }
        }

        public b(com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f48960a = r1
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
                com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.access$getTAG$cp()
                if (r5 == 0) goto Ld
                r5.getId()
            Ld:
                r6.toString()
                if (r5 == 0) goto Lfd
                com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r4 = r4.f48960a
                java.util.Map r0 = r4.getIdsToIndex()
                r1 = 0
                if (r0 == 0) goto L26
                java.lang.String r2 = r5.getId()
                java.lang.Object r0 = r0.get(r2)
                java.lang.Integer r0 = (java.lang.Integer) r0
                goto L27
            L26:
                r0 = r1
            L27:
                if (r0 == 0) goto L40
                int r0 = r0.intValue()
                com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r2 = com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.access$getResultsHintsResponse$p(r4)
                if (r2 == 0) goto L40
                java.util.List r2 = r2.getSuggestions()
                if (r2 == 0) goto L40
                java.lang.Object r0 = r2.get(r0)
                com.apple.android.music.mediaapi.models.Search2Hint r0 = (com.apple.android.music.mediaapi.models.Search2Hint) r0
                goto L41
            L40:
                r0 = r1
            L41:
                if (r0 == 0) goto L47
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getContent()
            L47:
                com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.access$getTAG$cp()
                if (r1 == 0) goto L4f
                r1.getId()
            L4f:
                if (r1 == 0) goto L54
                r1.getPersistentId()
            L54:
                r6.toString()
                if (r1 == 0) goto Lfd
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
                if (r0 != 0) goto L71
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                java.lang.Long r2 = r1.getPersistentId()
                if (r2 == 0) goto L6c
                long r2 = r2.longValue()
                goto L6e
            L6c:
                r2 = 0
            L6e:
                r0.<init>(r2)
            L71:
                r1.setLibraryAttributes(r0)
                int[] r0 = com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.b.a.f48961a
                int r6 = r6.ordinal()
                r6 = r0[r6]
                r0 = 8
                r2 = 1
                switch(r6) {
                    case 1: goto Lf1;
                    case 2: goto Lf1;
                    case 3: goto Ld0;
                    case 4: goto Lbc;
                    case 5: goto Lbc;
                    case 6: goto L87;
                    default: goto L82;
                }
            L82:
                com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.access$getTAG$cp()
                goto Lfa
            L87:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r1.getLibraryAttributes()
                if (r6 == 0) goto L90
                r6.setDownloaded(r2)
            L90:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r1.getLibraryAttributes()
                if (r6 == 0) goto L9a
                r0 = 3
                r6.setActionButtonState(r0)
            L9a:
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
                if (r6 == 0) goto La8
                r0 = 0
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                r6.setDownloadProgress(r0)
            La8:
                java.util.HashMap r6 = com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.access$getTrackProgressListenerMap$p(r4)
                java.lang.String r5 = r5.getId()
                java.lang.Object r5 = r6.remove(r5)
                t8.c r5 = (p398t8.c) r5
                if (r5 == 0) goto Lfa
                com.apple.android.music.download.controller.a.u(r5)
                goto Lfa
            Lbc:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lc6
                r6 = 0
                r5.setDownloaded(r6)
            Lc6:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lfa
                r5.setActionButtonState(r2)
                goto Lfa
            Ld0:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Ld9
                r5.setActionButtonState(r0)
            Ld9:
                java.lang.String r5 = r1.getId()
                java.lang.Long r6 = r1.getPersistentId()
                if (r5 == 0) goto Lfa
                if (r6 == 0) goto Lfa
                long r0 = r6.longValue()
                t8.c r5 = com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.access$getTrackDownloadProgressListener(r4, r5, r0)
                com.apple.android.music.download.controller.a.q(r5)
                goto Lfa
            Lf1:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lfa
                r5.setActionButtonState(r0)
            Lfa:
                r4.requestModelBuild()
            Lfd:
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
    public static final class c implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController f48963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f48964c;

        public c(com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1, java.lang.String r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f48962a = r2
                r0.f48963b = r1
                r0.f48964c = r3
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r2 = this;
                long r0 = r2.f48964c
                java.lang.String r2 = java.lang.String.valueOf(r0)
                return r2
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r4) {
                r3 = this;
                com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.access$getTAG$cp()
                com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r0 = r3.f48963b
                java.util.Map r1 = r0.getIdsToIndex()
                r2 = 0
                if (r1 == 0) goto L15
                java.lang.String r3 = r3.f48962a
                java.lang.Object r3 = r1.get(r3)
                java.lang.Integer r3 = (java.lang.Integer) r3
                goto L16
            L15:
                r3 = r2
            L16:
                if (r3 == 0) goto L2f
                int r3 = r3.intValue()
                com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r1 = com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.access$getResultsHintsResponse$p(r0)
                if (r1 == 0) goto L2f
                java.util.List r1 = r1.getSuggestions()
                if (r1 == 0) goto L2f
                java.lang.Object r3 = r1.get(r3)
                com.apple.android.music.mediaapi.models.Search2Hint r3 = (com.apple.android.music.mediaapi.models.Search2Hint) r3
                goto L30
            L2f:
                r3 = r2
            L30:
                if (r3 == 0) goto L36
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.getContent()
            L36:
                if (r2 == 0) goto L6e
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
                if (r3 == 0) goto L54
                boolean r3 = r3.isDownloaded()
                r1 = 1
                if (r3 != r1) goto L54
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
                if (r3 == 0) goto L6b
                r4 = 0
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.setDownloadProgress(r4)
                goto L6b
            L54:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
                if (r3 == 0) goto L5e
                r1 = 2
                r3.setActionButtonState(r1)
            L5e:
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
                if (r3 == 0) goto L6b
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.setDownloadProgress(r4)
            L6b:
                r0.requestModelBuild()
            L6e:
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

    static {
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$a r0 = new com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$a
            r0.<init>()
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.Companion = r0
            return
    }

    public SearchHintsEpoxyController(Ha.b r2, Ha.c r3, Ga.b r4, androidx.lifecycle.C r5) {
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
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.idsVisible = r2
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$b r2 = new com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$b
            r2.<init>(r1)
            r1.containerDownloadProgressListener = r2
            java.util.HashMap r2 = new java.util.HashMap
            r3 = 10
            r2.<init>(r3)
            r1.trackProgressListenerMap = r2
            return
    }

    public static /* synthetic */ void a(android.view.View r0) {
            buildModels$lambda$11$lambda$9$lambda$5(r0)
            return
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse access$getResultsHintsResponse$p(com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r0) {
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r0 = r0.resultsHintsResponse
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.TAG
            return r0
    }

    public static final /* synthetic */ p398t8.c access$getTrackDownloadProgressListener(com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r0, java.lang.String r1, long r2) {
            t8.c r0 = r0.getTrackDownloadProgressListener(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.util.HashMap access$getTrackProgressListenerMap$p(com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r0) {
            java.util.HashMap<java.lang.String, t8.c> r0 = r0.trackProgressListenerMap
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.mediaapi.models.Search2Hint r0, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1, int r2, android.view.View r3) {
            buildModels$lambda$11$lambda$9$lambda$8(r0, r1, r2, r3)
            return
    }

    private static final void buildModels$lambda$11$lambda$9(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r2, com.apple.android.music.mediaapi.models.Search2Hint r3, Fa.g r4, Fa.c r5, int r6) {
            com.apple.android.music.common.views.TintableImageView r4 = r5.n()
            com.apple.android.music.search.fragments.viewpager.p r0 = new com.apple.android.music.search.fragments.viewpager.p
            r0.<init>()
            r4.setOnClickListener(r0)
            com.apple.android.music.common.views.CustomCheckBox r4 = r5.d()
            com.apple.android.music.search.fragments.viewpager.q r0 = new com.apple.android.music.search.fragments.viewpager.q
            r0.<init>(r1, r2, r6)
            r4.setOnCheckedChangeListener(r0)
            android.widget.ImageView r1 = r5.i()
            com.apple.android.music.listennow.y r4 = new com.apple.android.music.listennow.y
            r5 = 1
            r4.<init>(r6, r5, r3, r2)
            r1.setOnClickListener(r4)
            return
    }

    private static final void buildModels$lambda$11$lambda$9$lambda$5(android.view.View r0) {
            return
    }

    private static final void buildModels$lambda$11$lambda$9$lambda$6(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r2, int r3, android.widget.CompoundButton r4, boolean r5) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.getTitle()
            r1.getId()
            r1.getPersistentId()
            if (r5 == 0) goto L18
            Ha.c r2 = r2.mSearchPlaylistEditListener
            if (r2 == 0) goto L1f
            r2.C0(r1, r3)
            return
        L18:
            Ha.c r2 = r2.mSearchPlaylistEditListener
            if (r2 == 0) goto L1f
            r2.U0(r1)
        L1f:
            return
    }

    private static final void buildModels$lambda$11$lambda$9$lambda$8(com.apple.android.music.mediaapi.models.Search2Hint r1, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r2, int r3, android.view.View r4) {
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getContent()
            if (r1 == 0) goto Lf
            Ga.b r2 = r2.mViewCtrl
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r2.q(r1, r4, r3, r0)
        Lf:
            return
    }

    public static /* synthetic */ void c(com.airbnb.epoxy.AbstractC3245w r0, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1, int r2, android.view.View r3) {
            onModelBound$lambda$14(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ boolean d(com.airbnb.epoxy.AbstractC3245w r0, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1, int r2, android.view.View r3) {
            boolean r0 = onModelBound$lambda$16(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void e(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1, com.apple.android.music.mediaapi.models.Search2Hint r2, Fa.g r3, Fa.c r4, int r5) {
            buildModels$lambda$11$lambda$9(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1, int r2, android.widget.CompoundButton r3, boolean r4) {
            buildModels$lambda$11$lambda$9$lambda$6(r0, r1, r2, r3, r4)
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
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$c r0 = new com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$c
            r0.<init>(r1, r2, r3)
            java.util.HashMap<java.lang.String, t8.c> r1 = r1.trackProgressListenerMap
            r1.put(r2, r0)
            return r0
    }

    private static final void onModelBound$lambda$14(com.airbnb.epoxy.AbstractC3245w r3, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r4, int r5, android.view.View r6) {
            boolean r0 = r3 instanceof Fa.e
            r1 = 0
            if (r0 == 0) goto L19
            r0 = r3
            Fa.e r0 = (Fa.e) r0
            com.apple.android.music.mediaapi.models.Search2Hint r0 = r0.f4160k
            Ha.b r2 = r4.mSearchItemClickListener
            if (r2 == 0) goto L11
            r2.l0(r0)
        L11:
            Ga.b r2 = r4.mViewCtrl
            kotlin.jvm.internal.l.d(r6)
            r2.j(r0, r6, r5, r1)
        L19:
            boolean r0 = r3 instanceof Fa.g
            if (r0 == 0) goto L32
            Fa.g r3 = (Fa.g) r3
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f4171x
            Ga.b r2 = r4.mViewCtrl
            kotlin.jvm.internal.l.d(r6)
            r2.j(r0, r6, r5, r1)
            Ha.b r4 = r4.mSearchItemClickListener
            if (r4 == 0) goto L32
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f4171x
            r4.o(r3)
        L32:
            return
    }

    private static final boolean onModelBound$lambda$16(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r2, int r3, android.view.View r4) {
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

    private final void onSwipeAction(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            if (r3 == 0) goto L5
            r3.getTitle()
        L5:
            if (r3 == 0) goto La
            r3.getId()
        La:
            if (r3 == 0) goto Lf
            r3.getPersistentId()
        Lf:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L2d
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L2d
            Ga.b r0 = r2.mViewCtrl
            Ga.b.z0(r0, r3)
            if (r3 == 0) goto L34
            int r0 = r3.getContentType()
            com.apple.android.music.search.fragments.viewpager.F.a.n(r3, r0)
            goto L34
        L2d:
            Ha.b r3 = r2.mSearchItemClickListener
            if (r3 == 0) goto L34
            r3.c0()
        L34:
            r2.putBackSwipedItem(r4)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
            r12 = this;
            r0 = 1
            r1 = 0
            r12.index = r1
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r1 = r12.resultsHintsResponse
            if (r1 == 0) goto L15b
            java.util.List r1 = r1.getSuggestions()
            if (r1 == 0) goto L15b
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = r2
        L17:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L15b
            java.lang.Object r4 = r1.next()
            int r5 = r3 + 1
            r6 = 0
            if (r3 < 0) goto L157
            com.apple.android.music.mediaapi.models.Search2Hint r4 = (com.apple.android.music.mediaapi.models.Search2Hint) r4
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r4.getContent()
            if (r7 == 0) goto L126
            java.lang.String r8 = r12.mCurrentSearchingTerm
            r7.setSearchPrefix(r8)
            Fa.g r8 = new Fa.g
            r8.<init>(r7)
            androidx.lifecycle.C r9 = r12.viewLifecycleOwner
            r8.l = r9
            java.lang.String r9 = r12.mCurrentSearchingTerm
            if (r9 == 0) goto L42
            r8.f4167U = r9
        L42:
            r7.getTitle()
            r7.getId()
            r7.isFavorite()
            boolean r9 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r7)
            r8.f4168V = r9
            java.lang.String r9 = r7.getId()
            if (r9 == 0) goto L62
            java.util.Map<java.lang.String, java.lang.Integer> r10 = r12.idsToIndex
            if (r10 == 0) goto L62
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
            r10.put(r9, r11)
        L62:
            Ha.c r9 = r12.mSearchPlaylistEditListener
            if (r9 == 0) goto L75
            java.lang.Boolean r9 = r9.isItemInSession(r7)
            if (r9 == 0) goto L75
            boolean r9 = r9.booleanValue()
            r8.t()
            r8.f4165Q = r9
        L75:
            boolean r9 = r12.isAddMusicMode
            r8.f4163L = r9
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r4.getContent()
            if (r9 == 0) goto Lb1
            boolean r9 = r9.isAvailable()
            if (r9 != r0) goto Lb1
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r4.getContent()
            if (r9 == 0) goto L8f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r9.getLibraryAttributes()
        L8f:
            if (r6 == 0) goto Lab
            com.apple.android.music.download.controller.a r6 = com.apple.android.music.download.controller.a.f43025a
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r4.getContent()
            r6.getClass()
            int r6 = com.apple.android.music.download.controller.a.i(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r4.getContent()
            if (r9 == 0) goto La7
            r9.getTitle()
        La7:
            r8.O(r6)
            goto Lbd
        Lab:
            r6 = 100
            r8.O(r6)
            goto Lbd
        Lb1:
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.getContent()
            if (r6 == 0) goto Lba
            r6.getTitle()
        Lba:
            r8.O(r2)
        Lbd:
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.getContent()
            if (r6 == 0) goto Le4
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
            if (r6 == 0) goto Le4
            boolean r6 = r6.isDownloaded()
            if (r6 != r0) goto Le4
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.getContent()
            if (r6 == 0) goto Lff
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto Lff
            r9 = 0
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r6.setDownloadProgress(r9)
            goto Lff
        Le4:
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.getContent()
            if (r6 == 0) goto Lff
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto Lff
            java.lang.Float r6 = r6.getDownloadProgress()
            if (r6 == 0) goto Lff
            float r6 = r6.floatValue()
            r8.t()
            r8.f4166T = r6
        Lff:
            com.apple.android.music.search.fragments.viewpager.r r6 = new com.apple.android.music.search.fragments.viewpager.r
            r6.<init>(r7, r12, r4)
            r8.t()
            r8.f4173Y = r6
            java.lang.String r4 = r7.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            r8.p(r3)
            r12.addInternal(r8)
            r8.e(r12)
            goto L154
        L126:
            r4.getDisplayTerm()
            r4.getSource()
            java.lang.String r3 = r4.getDisplayTerm()
            if (r3 == 0) goto L154
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L139
            goto L154
        L139:
            Fa.e r3 = new Fa.e
            r3.<init>(r4)
            java.lang.String r4 = r12.mCurrentSearchingTerm
            if (r4 == 0) goto L144
            r3.l = r4
        L144:
            long r6 = r12.index
            r8 = 1
            long r8 = r8 + r6
            r12.index = r8
            r3.M(r6)
            r12.addInternal(r3)
            r3.e(r12)
        L154:
            r3 = r5
            goto L17
        L157:
            p042bi.o.z()
            throw r6
        L15b:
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
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r1 = r1.resultsHintsResponse
            if (r1 == 0) goto L9
            java.util.List r1 = r1.getSuggestions()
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

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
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
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r0 = r2.resultsHintsResponse
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getSuggestions()
            if (r0 == 0) goto L2b
            java.lang.Object r3 = r0.get(r3)
            r1 = r3
            com.apple.android.music.mediaapi.models.Search2Hint r1 = (com.apple.android.music.mediaapi.models.Search2Hint) r1
        L2b:
            if (r1 == 0) goto L51
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r1.getContent()
            if (r3 == 0) goto L51
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r3.getLibraryAttributes()
            if (r0 == 0) goto L3d
            r1 = 1
            r0.setInMyLibrary(r1)
        L3d:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r3.getLibraryAttributes()
            if (r0 == 0) goto L47
            r1 = 0
            r0.setActionButtonState(r1)
        L47:
            Ha.b r0 = r2.mSearchItemClickListener
            if (r0 == 0) goto L4e
            r0.Y(r3)
        L4e:
            r2.requestModelBuild()
        L51:
            return
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            if (r3 == 0) goto L5
            r3.getTitle()
        L5:
            if (r3 == 0) goto La
            r3.getId()
        La:
            if (r3 == 0) goto Lf
            r3.getPersistentId()
        Lf:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.idsToIndex
            if (r0 == 0) goto L21
            if (r3 == 0) goto L1a
            java.lang.String r1 = r3.getId()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
        L21:
            if (r3 == 0) goto L29
            Ga.b r0 = r2.mViewCtrl
            r0.X(r3)
            goto L30
        L29:
            Ha.b r3 = r2.mSearchItemClickListener
            if (r3 == 0) goto L30
            r3.c0()
        L30:
            r2.putBackSwipedItem(r4)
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
    public void onDeleteFromLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r5, int r6) {
            r4 = this;
            if (r5 == 0) goto L5
            r5.getTitle()
        L5:
            if (r5 == 0) goto La
            r5.getId()
        La:
            if (r5 == 0) goto Lf
            r5.getPersistentId()
        Lf:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L2f
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L2f
            Ga.b r0 = r4.mViewCtrl
            boolean r1 = r0.f41691H
            if (r5 != 0) goto L25
            goto L36
        L25:
            r2 = 0
            r3 = 0
            com.apple.android.music.model.CollectionItemView r5 = r5.toCollectionItemView(r2, r3)
            r0.v0(r5, r1)
            goto L36
        L2f:
            Ha.b r5 = r4.mSearchItemClickListener
            if (r5 == 0) goto L36
            r5.c0()
        L36:
            r4.putBackSwipedItem(r6)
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
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.onSwipeAction(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(com.airbnb.epoxy.J r18, com.airbnb.epoxy.AbstractC3245w<?> r19, int r20, com.airbnb.epoxy.AbstractC3245w<?> r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            java.lang.String r4 = "holder"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "boundModel"
            kotlin.jvm.internal.l.g(r2, r4)
            com.apple.android.music.search.fragments.viewpager.n r4 = new com.apple.android.music.search.fragments.viewpager.n
            r4.<init>(r2, r0, r3)
            android.view.View r1 = r1.f33215a
            r1.setOnClickListener(r4)
            com.apple.android.music.search.fragments.viewpager.o r4 = new com.apple.android.music.search.fragments.viewpager.o
            r4.<init>(r2, r0, r3)
            r1.setOnLongClickListener(r4)
            boolean r1 = r2 instanceof Fa.g
            java.lang.String r4 = "artistName"
            java.lang.String r5 = "name"
            java.lang.String r6 = "lyricSnippet"
            r7 = 1
            java.lang.String r8 = ""
            if (r1 == 0) goto L100
            r1 = r2
            Fa.g r1 = (Fa.g) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f4171x
            if (r1 == 0) goto L3b
            r1.getTitle()
        L3b:
            if (r1 == 0) goto L40
            r1.getId()
        L40:
            if (r1 == 0) goto L45
            r1.getPersistentId()
        L45:
            if (r1 == 0) goto L56
            java.lang.String r11 = r1.getId()
            if (r11 == 0) goto L56
            java.util.Map<java.lang.String, java.lang.Boolean> r12 = r0.idsVisible
            if (r12 == 0) goto L56
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r12.put(r11, r13)
        L56:
            if (r1 == 0) goto L100
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r7)
            java.lang.String r13 = r1.getId()
            N8.c$c r14 = N8.c.Companion
            int r15 = r1.getContentType()
            r14.getClass()
            java.lang.String r14 = N8.c.C0128c.a(r15)
            java.lang.String r15 = r1.getTitle()
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            boolean r16 = N8.c.C0128c.c(r1)
            if (r16 == 0) goto L89
            java.lang.String r10 = "playType"
            java.lang.String r9 = "trackSelection"
            r7.put(r10, r9)
        L89:
            com.apple.android.music.mediaapi.models.internals.Meta r9 = r1.getMeta()
            if (r9 == 0) goto L9d
            java.util.List r9 = r9.getSnippets()
            if (r9 == 0) goto L9d
            r10 = 0
            java.lang.Object r9 = p042bi.v.e0(r10, r9)
            com.apple.android.music.mediaapi.models.internals.Snippet r9 = (com.apple.android.music.mediaapi.models.internals.Snippet) r9
            goto L9e
        L9d:
            r9 = 0
        L9e:
            if (r9 == 0) goto La6
            java.lang.String r9 = r9.getText()
            if (r9 != 0) goto La7
        La6:
            r9 = r8
        La7:
            r7.put(r6, r9)
            java.lang.String r9 = r1.getTitle()
            if (r9 != 0) goto Lb1
            r9 = r8
        Lb1:
            r7.put(r5, r9)
            java.lang.String r9 = N8.c.C0128c.b(r1)
            if (r9 != 0) goto Lbb
            r9 = r8
        Lbb:
            r7.put(r4, r9)
            N8.c r9 = new N8.c
            r9.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r9.f13212a = r13
            r10 = 0
            r9.f13213b = r10
            java.lang.String r10 = "ContentListItem"
            r9.f13214c = r10
            r10 = 0
            r9.f13215d = r10
            r9.f13216e = r3
            r9.f13217f = r11
            r9.f13218g = r10
            r9.f13220i = r7
            r9.f13221j = r10
            r9.f13224n = r15
            r9.f13225o = r14
            r9.f13222k = r12
            r9.f13226p = r10
            r9.f13227q = r10
            r7 = 0
            r9.f13228r = r7
            r9.f13229s = r7
            r9.l = r10
            r9.f13223m = r10
            r9.f13219h = r10
            r9.f13230t = r10
            N8.d r7 = r0.impressionLogger
            if (r7 == 0) goto L100
            java.lang.String r1 = r1.getRecommendationId()
            r7.h(r9, r1)
        L100:
            boolean r1 = r2 instanceof Fa.e
            if (r1 == 0) goto L172
            r1 = r2
            Fa.e r1 = (Fa.e) r1
            com.apple.android.music.mediaapi.models.Search2Hint r1 = r1.f4160k
            if (r1 == 0) goto L172
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r9 = 1
            r7.<init>(r9)
            java.lang.String r9 = r1.getSource()
            java.lang.String r10 = r1.getDisplayTerm()
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            r11.put(r6, r8)
            r11.put(r4, r8)
            java.lang.String r1 = r1.getDisplayTerm()
            r11.put(r5, r1)
            N8.c r1 = new N8.c
            r1.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r4 = "hint"
            r1.f13212a = r4
            r4 = 0
            r1.f13213b = r4
            java.lang.String r4 = "HintListItem"
            r1.f13214c = r4
            r4 = 0
            r1.f13215d = r4
            r1.f13216e = r3
            r1.f13217f = r2
            r1.f13218g = r4
            r1.f13220i = r11
            r1.f13221j = r4
            r1.f13224n = r10
            r1.f13225o = r4
            r1.f13222k = r7
            r1.f13226p = r4
            r1.f13227q = r4
            r10 = 0
            r1.f13228r = r10
            r1.f13229s = r10
            r1.l = r4
            r1.f13223m = r9
            r1.f13219h = r4
            r1.f13230t = r4
            N8.d r0 = r0.impressionLogger
            if (r0 == 0) goto L172
            java.lang.String r2 = "0"
            r0.h(r1, r2)
        L172:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onModelUnbound(com.airbnb.epoxy.J r3, com.airbnb.epoxy.AbstractC3245w<?> r4) {
            r2 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4 instanceof Fa.g
            if (r0 == 0) goto L34
            r0 = r4
            Fa.g r0 = (Fa.g) r0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f4171x
            if (r0 == 0) goto L18
            r0.getTitle()
        L18:
            if (r0 == 0) goto L1d
            r0.getId()
        L1d:
            if (r0 == 0) goto L22
            r0.getPersistentId()
        L22:
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L34
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = r2.idsVisible
            if (r1 == 0) goto L34
            java.lang.Object r0 = r1.remove(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L34:
            super.onModelUnbound(r3, r4)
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
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r2 = r4.resultsHintsResponse
            if (r2 == 0) goto L33
            java.util.List r2 = r2.getSuggestions()
            if (r2 == 0) goto L33
            java.lang.Object r0 = r2.get(r0)
            com.apple.android.music.mediaapi.models.Search2Hint r0 = (com.apple.android.music.mediaapi.models.Search2Hint) r0
            goto L34
        L33:
            r0 = r1
        L34:
            if (r0 == 0) goto L3a
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getContent()
        L3a:
            if (r1 == 0) goto L6e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            if (r0 != 0) goto L54
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r5 = r5.getPersistentId()
            if (r5 == 0) goto L4f
            long r2 = r5.longValue()
            goto L51
        L4f:
            r2 = 0
        L51:
            r0.<init>(r2)
        L54:
            java.lang.Long r5 = r1.getPersistentId()
            if (r5 == 0) goto L61
            long r2 = r5.longValue()
            r0.setPersistentId(r2)
        L61:
            r5 = 1
            r0.setInMyLibrary(r5)
            r0.setActionButtonState(r5)
            r1.setLibraryAttributes(r0)
            r4.requestModelBuild()
        L6e:
            return
    }

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r1 = this;
            if (r2 == 0) goto L8
            Ga.b r0 = r1.mViewCtrl
            r0.d0(r2)
            goto Lf
        L8:
            Ha.b r2 = r1.mSearchItemClickListener
            if (r2 == 0) goto Lf
            r2.c0()
        Lf:
            r1.putBackSwipedItem(r3)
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
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r2 = r6.resultsHintsResponse
            if (r2 == 0) goto L2b
            java.util.List r2 = r2.getSuggestions()
            if (r2 == 0) goto L2b
            java.lang.Object r0 = r2.get(r0)
            com.apple.android.music.mediaapi.models.Search2Hint r0 = (com.apple.android.music.mediaapi.models.Search2Hint) r0
            goto L2c
        L2b:
            r0 = r1
        L2c:
            if (r0 == 0) goto L32
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getContent()
        L32:
            if (r1 == 0) goto L6e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            r2 = 1
            if (r0 == 0) goto L3e
            r0.setInMyLibrary(r2)
        L3e:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            if (r0 == 0) goto L47
            r0.setDownloaded(r2)
        L47:
            java.lang.Long r0 = r1.getPersistentId()
            if (r0 != 0) goto L4e
            goto L61
        L4e:
            long r2 = r0.longValue()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L61
            long r2 = r7.f3288b
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 == 0) goto L61
            r1.setPersistentId(r2)
        L61:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r1.getLibraryAttributes()
            if (r7 == 0) goto L6b
            r0 = 0
            r7.setActionButtonState(r0)
        L6b:
            r6.requestModelBuild()
        L6e:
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
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r0 = r4.resultsHintsResponse
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getSuggestions()
            if (r0 == 0) goto L2b
            java.lang.Object r5 = r0.get(r5)
            com.apple.android.music.mediaapi.models.Search2Hint r5 = (com.apple.android.music.mediaapi.models.Search2Hint) r5
            goto L2c
        L2b:
            r5 = r1
        L2c:
            if (r5 == 0) goto L32
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r5.getContent()
        L32:
            if (r1 == 0) goto L58
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            r0 = 0
            if (r5 == 0) goto L3e
            r5.setInMyLibrary(r0)
        L3e:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L47
            r5.setDownloaded(r0)
        L47:
            r2 = 0
            r1.setPersistentId(r2)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L55
            r5.setActionButtonState(r0)
        L55:
            r4.requestModelBuild()
        L58:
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
            com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r0 = r2.resultsHintsResponse
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getSuggestions()
            if (r0 == 0) goto L2b
            java.lang.Object r3 = r0.get(r3)
            com.apple.android.music.mediaapi.models.Search2Hint r3 = (com.apple.android.music.mediaapi.models.Search2Hint) r3
            goto L2c
        L2b:
            r3 = r1
        L2c:
            if (r3 == 0) goto L32
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.getContent()
        L32:
            if (r1 == 0) goto L4b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r1.getLibraryAttributes()
            if (r3 == 0) goto L3e
            r0 = 0
            r3.setDownloaded(r0)
        L3e:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r1.getLibraryAttributes()
            if (r3 == 0) goto L48
            r0 = 1
            r3.setActionButtonState(r0)
        L48:
            r2.requestModelBuild()
        L4b:
            return
    }

    public final void putBackSwipedItem(int r2) {
            r1 = this;
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            boolean r0 = r1.isBuildingModels()
            if (r0 != 0) goto Lf
            r1.notifyModelChanged(r2)
        Lf:
            return
    }

    public final void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            return
    }

    public final void setCurrentSearchingTerm(java.lang.String r1) {
            r0 = this;
            r0.mCurrentSearchingTerm = r1
            return
    }

    public final void setData(com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r2) {
            r1 = this;
            java.lang.String r0 = "resultsHintsResponse"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.resultsHintsResponse = r2
            r1.requestModelBuild()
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
}
