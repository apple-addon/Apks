package com.apple.android.music.search2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001kB5\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00112\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\"\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001d2\u0006\u0010 \u001a\u00020\u001f2\f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00112\u0006\u0010(\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00112\u0006\u0010(\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00112\u0006\u0010(\u001a\u000201¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00112\u0006\u00105\u001a\u000204H\u0014¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b<\u0010;J!\u0010=\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b=\u0010;J!\u0010>\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b>\u0010;J!\u0010?\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b?\u0010;J5\u0010C\u001a\u001e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A0@j\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A`B2\b\u0010$\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010I\u001a\u00020H2\u0006\u0010E\u001a\u00020A2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bK\u0010;J\u000f\u0010L\u001a\u00020\u000bH\u0002¢\u0006\u0004\bL\u0010MR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010NR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010OR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010RR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010V\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u001f\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010X\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010R\u001a\u0004\bX\u0010M\"\u0004\bY\u0010ZR$\u0010\\\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0017\u0010d\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR0\u0010h\u001a\u001e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020H0@j\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020H`B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LGa/d;", "mViewCtrl", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "", "isInPlaylistFlow", "<init>", "(LGa/d;LHa/b;LHa/c;Landroidx/lifecycle/C;Z)V", "Lcom/apple/android/music/player/a;", "state", "", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "buildModels", "()V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "recentlySearchedItems", "setData", "(Ljava/util/List;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "item", "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "putBackSwipedItem", "(I)V", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getImpressionActionDetails", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/HashMap;", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "onSwipeAction", "isMediaLibraryReady", "()Z", "LGa/d;", "LHa/b;", "LHa/c;", "Landroidx/lifecycle/C;", "Z", "mRecentlySearchedList", "Ljava/util/List;", "", "idsToIndex", "Ljava/util/Map;", "isAddMusicMode", "setAddMusicMode", "(Z)V", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlySearchedEpoxyController extends com.airbnb.epoxy.r implements Ha.a {
    public static final int $stable = 8;
    public static final com.apple.android.music.search2.RecentlySearchedEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "RecentlySearchedEpoxyController";
    private final p398t8.c containerDownloadProgressListener;
    private java.util.Map<java.lang.String, java.lang.Integer> idsToIndex;
    private N8.d impressionLogger;
    private boolean isAddMusicMode;
    private final boolean isInPlaylistFlow;
    private java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> mRecentlySearchedList;
    private final Ha.b mSearchItemClickListener;
    private final Ha.c mSearchPlaylistEditListener;
    private final Ga.d mViewCtrl;
    private com.apple.android.music.player.C3882a playbackState;
    private final java.util.HashMap<java.lang.String, p398t8.c> trackProgressListenerMap;
    private final androidx.lifecycle.C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.RecentlySearchedEpoxyController f49048a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49049a = null;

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
                    com.apple.android.music.search2.RecentlySearchedEpoxyController.b.a.f49049a = r0
                    return
            }
        }

        public b(com.apple.android.music.search2.RecentlySearchedEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f49048a = r1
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
                com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getTAG$cp()
                if (r5 == 0) goto Ld
                r5.getId()
            Ld:
                r6.toString()
                if (r5 == 0) goto L14b
                com.apple.android.music.search2.RecentlySearchedEpoxyController r4 = r4.f49048a
                java.util.Map r0 = com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getIdsToIndex$p(r4)
                r1 = 0
                if (r0 == 0) goto L26
                java.lang.String r5 = r5.getId()
                java.lang.Object r5 = r0.get(r5)
                java.lang.Integer r5 = (java.lang.Integer) r5
                goto L27
            L26:
                r5 = r1
            L27:
                if (r5 == 0) goto L3a
                int r5 = r5.intValue()
                java.util.List r0 = com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getMRecentlySearchedList$p(r4)
                if (r0 == 0) goto L3a
                java.lang.Object r5 = r0.get(r5)
                r1 = r5
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            L3a:
                com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getTAG$cp()
                if (r1 == 0) goto L42
                r1.getId()
            L42:
                if (r1 == 0) goto L47
                r1.getPersistentId()
            L47:
                r6.toString()
                if (r1 == 0) goto L14b
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 != 0) goto L64
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r5 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                java.lang.Long r0 = r1.getPersistentId()
                if (r0 == 0) goto L5f
                long r2 = r0.longValue()
                goto L61
            L5f:
                r2 = 0
            L61:
                r5.<init>(r2)
            L64:
                r1.setLibraryAttributes(r5)
                int[] r5 = com.apple.android.music.search2.RecentlySearchedEpoxyController.b.a.f49049a
                int r0 = r6.ordinal()
                r5 = r5[r0]
                r0 = 0
                r2 = 8
                r3 = 1
                switch(r5) {
                    case 1: goto L13f;
                    case 2: goto L135;
                    case 3: goto L112;
                    case 4: goto Le6;
                    case 5: goto Lba;
                    case 6: goto L7e;
                    default: goto L76;
                }
            L76:
                com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getTAG$cp()
                r6.toString()
                goto L148
            L7e:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto L87
                r5.setDownloaded(r3)
            L87:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto L91
                r6 = 3
                r5.setActionButtonState(r6)
            L91:
                com.apple.android.music.mediaapi.models.internals.Attributes r5 = r1.getAttributes()
                if (r5 == 0) goto L9f
                r6 = 0
                java.lang.Float r6 = java.lang.Float.valueOf(r6)
                r5.setDownloadProgress(r6)
            L9f:
                java.lang.String r5 = r1.getId()
                kotlin.jvm.internal.l.d(r5)
                java.lang.Long r6 = r1.getPersistentId()
                kotlin.jvm.internal.l.d(r6)
                long r0 = r6.longValue()
                t8.c r5 = com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getTrackDownloadProgressListener(r4, r5, r0)
                com.apple.android.music.download.controller.a.u(r5)
                goto L148
            Lba:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lc3
                r5.setDownloaded(r0)
            Lc3:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lcc
                r5.setActionButtonState(r3)
            Lcc:
                java.lang.String r5 = r1.getId()
                kotlin.jvm.internal.l.d(r5)
                java.lang.Long r6 = r1.getPersistentId()
                kotlin.jvm.internal.l.d(r6)
                long r0 = r6.longValue()
                t8.c r5 = com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getTrackDownloadProgressListener(r4, r5, r0)
                com.apple.android.music.download.controller.a.u(r5)
                goto L148
            Le6:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lef
                r5.setDownloaded(r0)
            Lef:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto Lf8
                r5.setActionButtonState(r3)
            Lf8:
                java.lang.String r5 = r1.getId()
                kotlin.jvm.internal.l.d(r5)
                java.lang.Long r6 = r1.getPersistentId()
                kotlin.jvm.internal.l.d(r6)
                long r0 = r6.longValue()
                t8.c r5 = com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getTrackDownloadProgressListener(r4, r5, r0)
                com.apple.android.music.download.controller.a.u(r5)
                goto L148
            L112:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto L11b
                r5.setActionButtonState(r2)
            L11b:
                java.lang.String r5 = r1.getId()
                kotlin.jvm.internal.l.d(r5)
                java.lang.Long r6 = r1.getPersistentId()
                kotlin.jvm.internal.l.d(r6)
                long r0 = r6.longValue()
                t8.c r5 = com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getTrackDownloadProgressListener(r4, r5, r0)
                com.apple.android.music.download.controller.a.q(r5)
                goto L148
            L135:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto L148
                r5.setActionButtonState(r2)
                goto L148
            L13f:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
                if (r5 == 0) goto L148
                r5.setActionButtonState(r2)
            L148:
                r4.requestModelBuild()
            L14b:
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
        public final /* synthetic */ java.lang.String f49050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.RecentlySearchedEpoxyController f49051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f49052c;

        public c(com.apple.android.music.search2.RecentlySearchedEpoxyController r1, java.lang.String r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f49050a = r2
                r0.f49051b = r1
                r0.f49052c = r3
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r2 = this;
                long r0 = r2.f49052c
                java.lang.String r2 = java.lang.String.valueOf(r0)
                return r2
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r4) {
                r3 = this;
                com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getTAG$cp()
                com.apple.android.music.search2.RecentlySearchedEpoxyController r0 = r3.f49051b
                java.util.Map r1 = com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getIdsToIndex$p(r0)
                r2 = 0
                if (r1 == 0) goto L15
                java.lang.String r3 = r3.f49050a
                java.lang.Object r3 = r1.get(r3)
                java.lang.Integer r3 = (java.lang.Integer) r3
                goto L16
            L15:
                r3 = r2
            L16:
                if (r3 == 0) goto L29
                int r3 = r3.intValue()
                java.util.List r1 = com.apple.android.music.search2.RecentlySearchedEpoxyController.access$getMRecentlySearchedList$p(r0)
                if (r1 == 0) goto L29
                java.lang.Object r3 = r1.get(r3)
                r2 = r3
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            L29:
                if (r2 == 0) goto L61
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
                if (r3 == 0) goto L47
                boolean r3 = r3.isDownloaded()
                r1 = 1
                if (r3 != r1) goto L47
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
                if (r3 == 0) goto L5e
                r4 = 0
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.setDownloadProgress(r4)
                goto L5e
            L47:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
                if (r3 == 0) goto L51
                r1 = 2
                r3.setActionButtonState(r1)
            L51:
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
                if (r3 == 0) goto L5e
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.setDownloadProgress(r4)
            L5e:
                r0.requestModelBuild()
            L61:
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
            com.apple.android.music.search2.RecentlySearchedEpoxyController$a r0 = new com.apple.android.music.search2.RecentlySearchedEpoxyController$a
            r0.<init>()
            com.apple.android.music.search2.RecentlySearchedEpoxyController.Companion = r0
            return
    }

    public RecentlySearchedEpoxyController(Ga.d r2, Ha.b r3, Ha.c r4, androidx.lifecycle.C r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.mViewCtrl = r2
            r1.mSearchItemClickListener = r3
            r1.mSearchPlaylistEditListener = r4
            r1.viewLifecycleOwner = r5
            r1.isInPlaylistFlow = r6
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.idsToIndex = r2
            com.apple.android.music.player.a r2 = com.apple.android.music.player.C3882a.f46318g
            r1.playbackState = r2
            com.apple.android.music.search2.RecentlySearchedEpoxyController$b r2 = new com.apple.android.music.search2.RecentlySearchedEpoxyController$b
            r2.<init>(r1)
            r1.containerDownloadProgressListener = r2
            java.util.HashMap r2 = new java.util.HashMap
            r3 = 10
            r2.<init>(r3)
            r1.trackProgressListenerMap = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.search2.RecentlySearchedEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            buildModels$lambda$8$lambda$7$lambda$5(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.util.Map access$getIdsToIndex$p(com.apple.android.music.search2.RecentlySearchedEpoxyController r0) {
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.idsToIndex
            return r0
    }

    public static final /* synthetic */ java.util.List access$getMRecentlySearchedList$p(com.apple.android.music.search2.RecentlySearchedEpoxyController r0) {
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.mRecentlySearchedList
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.search2.RecentlySearchedEpoxyController.TAG
            return r0
    }

    public static final /* synthetic */ p398t8.c access$getTrackDownloadProgressListener(com.apple.android.music.search2.RecentlySearchedEpoxyController r0, java.lang.String r1, long r2) {
            t8.c r0 = r0.getTrackDownloadProgressListener(r1, r2)
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.search2.RecentlySearchedEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, Fa.l r2, Fa.c r3, int r4) {
            buildModels$lambda$8$lambda$7(r0, r1, r2, r3, r4)
            return
    }

    private static final void buildModels$lambda$8$lambda$7(com.apple.android.music.search2.RecentlySearchedEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, Fa.l r3, Fa.c r4, int r5) {
            com.apple.android.music.common.views.TintableImageView r3 = r4.n()
            com.apple.android.music.search2.b r0 = new com.apple.android.music.search2.b
            r0.<init>()
            r3.setOnClickListener(r0)
            android.widget.ImageView r3 = r4.i()
            com.apple.android.music.search2.c r0 = new com.apple.android.music.search2.c
            r0.<init>(r1, r2, r5)
            r3.setOnClickListener(r0)
            com.apple.android.music.common.views.CustomCheckBox r3 = r4.d()
            com.apple.android.music.search2.d r4 = new com.apple.android.music.search2.d
            r4.<init>(r1, r2, r5)
            r3.setOnCheckedChangeListener(r4)
            return
    }

    private static final void buildModels$lambda$8$lambda$7$lambda$4(android.view.View r0) {
            return
    }

    private static final void buildModels$lambda$8$lambda$7$lambda$5(com.apple.android.music.search2.RecentlySearchedEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            Ga.d r1 = r1.mViewCtrl
            if (r1 == 0) goto Lb
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.q(r2, r4, r3, r0)
        Lb:
            return
    }

    private static final void buildModels$lambda$8$lambda$7$lambda$6(com.apple.android.music.search2.RecentlySearchedEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.widget.CompoundButton r4, boolean r5) {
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

    public static /* synthetic */ void c(android.view.View r0) {
            buildModels$lambda$8$lambda$7$lambda$4(r0)
            return
    }

    public static /* synthetic */ void d(com.airbnb.epoxy.AbstractC3245w r0, com.apple.android.music.search2.RecentlySearchedEpoxyController r1, int r2, android.view.View r3) {
            onModelBound$lambda$10(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ boolean e(com.airbnb.epoxy.AbstractC3245w r0, com.apple.android.music.search2.RecentlySearchedEpoxyController r1, int r2, android.view.View r3) {
            boolean r0 = onModelBound$lambda$12(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void f(com.apple.android.music.search2.RecentlySearchedEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.widget.CompoundButton r3, boolean r4) {
            buildModels$lambda$8$lambda$7$lambda$6(r0, r1, r2, r3, r4)
            return
    }

    private final java.util.HashMap<java.lang.String, java.lang.String> getImpressionActionDetails(com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r6 = this;
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r0 = 0
            if (r7 == 0) goto L13
            java.lang.Boolean r1 = r7.isFromLibrary()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            goto L14
        L13:
            r1 = r0
        L14:
            java.lang.String r2 = "artistName"
            java.lang.String r3 = "playType"
            java.lang.String r4 = "lyricSnippet"
            if (r1 == 0) goto L33
            N8.c$c r0 = N8.c.Companion
            r0.getClass()
            boolean r7 = N8.c.C0128c.c(r7)
            java.lang.String r0 = "libraryItem"
            if (r7 == 0) goto L2c
            r6.put(r3, r0)
        L2c:
            r6.put(r4, r0)
            r6.put(r2, r0)
            return r6
        L33:
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            boolean r1 = N8.c.C0128c.c(r7)
            if (r1 == 0) goto L43
            java.lang.String r1 = "trackSelection"
            r6.put(r3, r1)
        L43:
            if (r7 == 0) goto L50
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r7.getMeta()
            if (r1 == 0) goto L50
            java.util.List r1 = r1.getSnippets()
            goto L51
        L50:
            r1 = 0
        L51:
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L5f
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L5d
            goto L5f
        L5d:
            r3 = r0
            goto L60
        L5f:
            r3 = 1
        L60:
            java.lang.String r5 = ""
            if (r3 != 0) goto L88
            java.lang.Object r3 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Snippet r3 = (com.apple.android.music.mediaapi.models.internals.Snippet) r3
            java.lang.String r3 = r3.getText()
            if (r3 == 0) goto L88
            boolean r3 = Gj.A.Q(r3)
            if (r3 == 0) goto L77
            goto L88
        L77:
            java.lang.Object r0 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Snippet r0 = (com.apple.android.music.mediaapi.models.internals.Snippet) r0
            java.lang.String r0 = r0.getText()
            if (r0 != 0) goto L84
            r0 = r5
        L84:
            r6.put(r4, r0)
            goto L8b
        L88:
            r6.put(r4, r5)
        L8b:
            if (r7 == 0) goto L9b
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L9b
            java.lang.String r7 = r7.getArtistName()
            if (r7 != 0) goto L9a
            goto L9b
        L9a:
            r5 = r7
        L9b:
            r6.put(r2, r5)
            return r6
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
            com.apple.android.music.search2.RecentlySearchedEpoxyController$c r0 = new com.apple.android.music.search2.RecentlySearchedEpoxyController$c
            r0.<init>(r1, r2, r3)
            java.util.HashMap<java.lang.String, t8.c> r1 = r1.trackProgressListenerMap
            r1.put(r2, r0)
            return r0
    }

    private final boolean isMediaLibraryReady() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L10
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 == 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    private static final void onModelBound$lambda$10(com.airbnb.epoxy.AbstractC3245w r2, com.apple.android.music.search2.RecentlySearchedEpoxyController r3, int r4, android.view.View r5) {
            boolean r0 = r2 instanceof Fa.l
            if (r0 == 0) goto L1f
            Ha.b r0 = r3.mSearchItemClickListener
            if (r0 == 0) goto L10
            r1 = r2
            Fa.l r1 = (Fa.l) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f4190x
            r0.o(r1)
        L10:
            Fa.l r2 = (Fa.l) r2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f4190x
            Ga.d r3 = r3.mViewCtrl
            if (r3 == 0) goto L1f
            kotlin.jvm.internal.l.d(r5)
            r0 = 0
            r3.j(r2, r5, r4, r0)
        L1f:
            return
    }

    private static final boolean onModelBound$lambda$12(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.search2.RecentlySearchedEpoxyController r2, int r3, android.view.View r4) {
            boolean r0 = r1 instanceof Fa.l
            if (r0 == 0) goto L13
            Fa.l r1 = (Fa.l) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f4190x
            Ga.d r2 = r2.mViewCtrl
            if (r2 == 0) goto L13
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r2.q(r1, r4, r3, r0)
        L13:
            r1 = 1
            return r1
    }

    private final void onSwipeAction(com.apple.android.music.mediaapi.models.MediaEntity r6, int r7) {
            r5 = this;
            if (r6 == 0) goto L5
            r6.getTitle()
        L5:
            if (r6 == 0) goto La
            r6.getId()
        La:
            r5.putBackSwipedItem(r7)
            java.util.Map<java.lang.String, java.lang.Integer> r7 = r5.idsToIndex
            r0 = 0
            if (r7 == 0) goto L21
            if (r6 == 0) goto L19
            java.lang.String r1 = r6.getId()
            goto L1a
        L19:
            r1 = r0
        L1a:
            java.lang.Object r7 = r7.get(r1)
            java.lang.Integer r7 = (java.lang.Integer) r7
            goto L22
        L21:
            r7 = r0
        L22:
            if (r7 == 0) goto L33
            int r7 = r7.intValue()
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1 = r5.mRecentlySearchedList
            if (r1 == 0) goto L33
            java.lang.Object r7 = r1.get(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            goto L34
        L33:
            r7 = r0
        L34:
            boolean r1 = r5.isMediaLibraryReady()
            if (r1 == 0) goto L90
            Ga.d r1 = r5.mViewCtrl
            if (r1 == 0) goto L83
            r2 = 0
            if (r7 == 0) goto L4c
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r7.getLibraryAttributes()
            if (r3 == 0) goto L4c
            boolean r3 = r3.getInMyLibrary()
            goto L4d
        L4c:
            r3 = r2
        L4d:
            if (r3 == 0) goto L7a
            com.apple.android.music.common.activity.BaseActivity r3 = r1.K()
            if (r7 == 0) goto L5a
            com.apple.android.music.model.CollectionItemView r4 = r7.toCollectionItemView(r0)
            goto L5b
        L5a:
            r4 = r0
        L5b:
            com.apple.android.music.metrics.b.O(r3, r4)
            com.apple.android.music.common.activity.BaseActivity r1 = r1.K()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            if (r7 == 0) goto L6d
            com.apple.android.music.model.CollectionItemView r0 = r7.toCollectionItemView(r0)
        L6d:
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem"
            kotlin.jvm.internal.l.e(r0, r3)
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
            r3 = 28
            com.apple.android.music.download.controller.a.d(r1, r0, r2, r3)
            goto L83
        L7a:
            if (r7 == 0) goto L80
            com.apple.android.music.model.CollectionItemView r0 = r7.toCollectionItemView(r0)
        L80:
            r1.w0(r0)
        L83:
            if (r6 == 0) goto L97
            int r6 = r6.getContentType()
            com.apple.android.music.search.fragments.viewpager.F.a.n(r7, r6)
            r5.requestModelBuild()
            return
        L90:
            Ha.b r5 = r5.mSearchItemClickListener
            if (r5 == 0) goto L97
            r5.c0()
        L97:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
            r13 = this;
            r0 = 1
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            Fa.j r2 = new Fa.j
            Ha.b r3 = r13.mSearchItemClickListener
            r2.<init>()
            r2.f4175k = r3
            r2.l = r0
            r3 = 2132019450(0x7f1408fa, float:1.9677235E38)
            r2.f4176x = r3
            java.lang.String r3 = "recently_searched_header"
            r2.p(r3)
            boolean r3 = r13.isInPlaylistFlow
            r4 = 0
            r5 = 2131166503(0x7f070527, float:1.7947253E38)
            if (r3 == 0) goto L31
            int r3 = r1.getDimensionPixelSize(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L32
        L31:
            r3 = r4
        L32:
            r2.f4177y = r3
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3 = r13.mRecentlySearchedList
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L48
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L41
            goto L48
        L41:
            r13.addInternal(r2)
            r2.e(r13)
            goto L51
        L48:
            com.airbnb.epoxy.r r3 = r2.f37595d
            if (r3 == 0) goto L51
            r3.clearModelFromStaging(r2)
            r2.f37595d = r4
        L51:
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2 = r13.mRecentlySearchedList
            if (r2 == 0) goto L195
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
            r6 = r3
        L5d:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L195
            java.lang.Object r7 = r2.next()
            int r8 = r6 + 1
            if (r6 < 0) goto L191
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            Fa.l r9 = new Fa.l
            java.lang.String r10 = "mediaEntity"
            kotlin.jvm.internal.l.g(r7, r10)
            r9.<init>()
            r9.f4190x = r7
            java.lang.String r10 = r7.getId()
            r9.f4191y = r10
            androidx.lifecycle.C r10 = r13.viewLifecycleOwner
            r9.l = r10
            java.lang.String r10 = r7.getId()
            if (r10 == 0) goto L94
            java.util.Map<java.lang.String, java.lang.Integer> r11 = r13.idsToIndex
            if (r11 == 0) goto L94
            java.lang.Integer r12 = java.lang.Integer.valueOf(r6)
            r11.put(r10, r12)
        L94:
            r7.getTitle()
            r7.getId()
            r7.getPersistentId()
            r7.isFavorite()
            boolean r10 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r7)
            r9.f4187U = r10
            boolean r10 = r13.isAddMusicMode
            r9.f4182H = r10
            com.apple.android.music.player.a r10 = r13.playbackState
            boolean r10 = r10.c(r7)
            r9.t()
            r9.f4189W = r10
            Ha.c r10 = r13.mSearchPlaylistEditListener
            if (r10 == 0) goto Lc8
            java.lang.Boolean r10 = r10.isItemInSession(r7)
            if (r10 == 0) goto Lc8
            boolean r10 = r10.booleanValue()
            r9.t()
            r9.f4184M = r10
        Lc8:
            boolean r10 = r7.isAvailable()
            if (r10 == 0) goto L10d
            r7.getTitle()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r7.getLibraryAttributes()
            java.util.Objects.toString(r10)
            Ha.c r10 = r13.mSearchPlaylistEditListener
            if (r10 == 0) goto Le1
            boolean r10 = r10.Y0(r7)
            goto Le2
        Le1:
            r10 = r0
        Le2:
            r10 = r10 ^ r0
            r9.f4183L = r10
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r7.getLibraryAttributes()
            if (r10 == 0) goto L105
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r7.getLibraryAttributes()
            boolean r10 = r10 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r10 == 0) goto L105
            com.apple.android.music.download.controller.a r10 = com.apple.android.music.download.controller.a.f43025a
            r10.getClass()
            int r10 = com.apple.android.music.download.controller.a.i(r7)
            r7.getTitle()
            r9.t()
            r9.f4185Q = r10
            goto L115
        L105:
            r9.t()
            r10 = 100
            r9.f4185Q = r10
            goto L115
        L10d:
            r7.getTitle()
            r9.t()
            r9.f4185Q = r3
        L115:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r7.getLibraryAttributes()
            if (r10 == 0) goto L130
            boolean r10 = r10.isDownloaded()
            if (r10 != r0) goto L130
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r7.getAttributes()
            if (r10 == 0) goto L145
            r11 = 0
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            r10.setDownloadProgress(r11)
            goto L145
        L130:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r7.getAttributes()
            if (r10 == 0) goto L145
            java.lang.Float r10 = r10.getDownloadProgress()
            if (r10 == 0) goto L145
            float r10 = r10.floatValue()
            r9.t()
            r9.f4186T = r10
        L145:
            com.apple.android.music.search2.a r10 = new com.apple.android.music.search2.a
            r10.<init>(r13, r7)
            r9.t()
            r9.f4192X = r10
            r10 = 2131165588(0x7f070194, float:1.7945397E38)
            int r10 = r1.getDimensionPixelSize(r10)
            boolean r11 = r13.isInPlaylistFlow
            if (r11 == 0) goto L164
            int r11 = r1.getDimensionPixelSize(r5)
            int r11 = r11 - r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            goto L170
        L164:
            r11 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r11 = r1.getDimensionPixelSize(r11)
            int r11 = r11 - r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
        L170:
            r9.f4188V = r10
            java.lang.String r7 = r7.getId()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r7)
            r10.append(r6)
            java.lang.String r6 = r10.toString()
            r9.p(r6)
            r13.addInternal(r9)
            r9.e(r13)
            r6 = r8
            goto L5d
        L191:
            p042bi.o.z()
            throw r4
        L195:
            return
    }

    public final p398t8.c getContainerDownloadProgressListener() {
            r0 = this;
            t8.c r0 = r0.containerDownloadProgressListener
            return r0
    }

    public final N8.d getImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            return r0
    }

    public final boolean isAddMusicMode() {
            r0 = this;
            boolean r0 = r0.isAddMusicMode
            return r0
    }

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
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
            if (r3 == 0) goto L25
            int r3 = r3.intValue()
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.mRecentlySearchedList
            if (r0 == 0) goto L25
            java.lang.Object r3 = r0.get(r3)
            r1 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L25:
            if (r1 == 0) goto L2e
            Ha.b r2 = r2.mSearchItemClickListener
            if (r2 == 0) goto L2e
            r2.Y(r1)
        L2e:
            return
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.idsToIndex
            if (r0 == 0) goto L12
            if (r3 == 0) goto Lb
            java.lang.String r1 = r3.getId()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
        L12:
            if (r3 == 0) goto L17
            r3.getTitle()
        L17:
            r2.putBackSwipedItem(r4)
            if (r3 == 0) goto L24
            Ga.d r2 = r2.mViewCtrl
            if (r2 == 0) goto L2b
            r2.X(r3)
            return
        L24:
            Ha.b r2 = r2.mSearchItemClickListener
            if (r2 == 0) goto L2b
            r2.c0()
        L2b:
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
            r2.putBackSwipedItem(r4)
            boolean r4 = r2.isMediaLibraryReady()
            if (r4 == 0) goto L1c
            Ga.d r2 = r2.mViewCtrl
            if (r2 == 0) goto L23
            boolean r4 = r2.f41691H
            if (r3 != 0) goto L12
            goto L23
        L12:
            r0 = 0
            r1 = 0
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r0, r1)
            r2.v0(r3, r4)
            return
        L1c:
            Ha.b r2 = r2.mSearchItemClickListener
            if (r2 == 0) goto L23
            r2.c0()
        L23:
            return
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            r0.onSwipeAction(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(com.airbnb.epoxy.J r9, com.airbnb.epoxy.AbstractC3245w<?> r10, int r11, com.airbnb.epoxy.AbstractC3245w<?> r12) {
            r8 = this;
            java.lang.String r12 = "holder"
            kotlin.jvm.internal.l.g(r9, r12)
            java.lang.String r12 = "boundModel"
            kotlin.jvm.internal.l.g(r10, r12)
            com.apple.android.music.search2.e r12 = new com.apple.android.music.search2.e
            r12.<init>(r10, r8, r11)
            android.view.View r9 = r9.f33215a
            r9.setOnClickListener(r12)
            com.apple.android.music.search2.f r12 = new com.apple.android.music.search2.f
            r12.<init>(r10, r8, r11)
            r9.setOnLongClickListener(r12)
            boolean r9 = r10 instanceof Fa.l
            if (r9 == 0) goto Lad
            Fa.l r10 = (Fa.l) r10
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r0 = 1
            r12.<init>(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.f4190x
            java.lang.String r0 = r10.getId()
            java.lang.Boolean r1 = r10.isFromLibrary()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            r2 = 0
            if (r1 == 0) goto L45
            java.lang.String r1 = "libraryItem"
            r3 = r1
            r4 = r3
            goto L57
        L45:
            java.lang.String r1 = r10.getTitle()
            N8.c$c r3 = N8.c.Companion
            int r4 = r10.getContentType()
            r3.getClass()
            java.lang.String r3 = N8.c.C0128c.a(r4)
            r4 = r2
        L57:
            java.util.HashMap r5 = r8.getImpressionActionDetails(r10)
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L62
            goto L63
        L62:
            r5 = r2
        L63:
            N8.c r6 = new N8.c
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r6.f13212a = r0
            r0 = 0
            r6.f13213b = r0
            java.lang.String r7 = "contentListItem"
            r6.f13214c = r7
            r6.f13215d = r2
            r6.f13216e = r11
            r6.f13217f = r9
            r6.f13218g = r2
            r6.f13220i = r5
            r6.f13221j = r2
            r6.f13224n = r1
            r6.f13225o = r3
            r6.f13222k = r12
            r6.f13226p = r2
            r6.f13227q = r4
            r6.f13228r = r0
            r6.f13229s = r0
            r6.l = r2
            r6.f13223m = r2
            r6.f13219h = r2
            r6.f13230t = r2
            java.lang.Boolean r9 = r10.isFromLibrary()
            if (r9 == 0) goto La2
            boolean r0 = r9.booleanValue()
        La2:
            r6.f13231u = r0
            N8.d r8 = r8.impressionLogger
            if (r8 == 0) goto Lad
            java.lang.String r9 = "0"
            r8.h(r6, r9)
        Lad:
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
            if (r0 == 0) goto L2d
            int r0 = r0.intValue()
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2 = r4.mRecentlySearchedList
            if (r2 == 0) goto L2d
            java.lang.Object r0 = r2.get(r0)
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L2d:
            if (r1 == 0) goto L61
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            if (r0 != 0) goto L47
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r5 = r5.getPersistentId()
            if (r5 == 0) goto L42
            long r2 = r5.longValue()
            goto L44
        L42:
            r2 = 0
        L44:
            r0.<init>(r2)
        L47:
            java.lang.Long r5 = r1.getPersistentId()
            if (r5 == 0) goto L54
            long r2 = r5.longValue()
            r0.setPersistentId(r2)
        L54:
            r5 = 1
            r0.setInMyLibrary(r5)
            r0.setActionButtonState(r5)
            r1.setLibraryAttributes(r0)
            r4.requestModelBuild()
        L61:
            return
    }

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.idsToIndex
            if (r0 == 0) goto L12
            if (r3 == 0) goto Lb
            java.lang.String r1 = r3.getId()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
        L12:
            r2.putBackSwipedItem(r4)
            if (r3 == 0) goto L1f
            Ga.d r2 = r2.mViewCtrl
            if (r2 == 0) goto L26
            r2.d0(r3)
            return
        L1f:
            Ha.b r2 = r2.mSearchItemClickListener
            if (r2 == 0) goto L26
            r2.c0()
        L26:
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
            if (r0 == 0) goto L25
            int r0 = r0.intValue()
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2 = r6.mRecentlySearchedList
            if (r2 == 0) goto L25
            java.lang.Object r0 = r2.get(r0)
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L25:
            if (r1 == 0) goto L61
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            r2 = 1
            if (r0 == 0) goto L31
            r0.setInMyLibrary(r2)
        L31:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.getLibraryAttributes()
            if (r0 == 0) goto L3a
            r0.setDownloaded(r2)
        L3a:
            java.lang.Long r0 = r1.getPersistentId()
            if (r0 != 0) goto L41
            goto L54
        L41:
            long r2 = r0.longValue()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L54
            long r2 = r7.f3288b
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 == 0) goto L54
            r1.setPersistentId(r2)
        L54:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r1.getLibraryAttributes()
            if (r7 == 0) goto L5e
            r0 = 0
            r7.setActionButtonState(r0)
        L5e:
            r6.requestModelBuild()
        L61:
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
            if (r5 == 0) goto L25
            int r5 = r5.intValue()
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r4.mRecentlySearchedList
            if (r0 == 0) goto L25
            java.lang.Object r5 = r0.get(r5)
            r1 = r5
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L25:
            if (r1 == 0) goto L4b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            r0 = 0
            if (r5 == 0) goto L31
            r5.setInMyLibrary(r0)
        L31:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L3a
            r5.setDownloaded(r0)
        L3a:
            r2 = 0
            r1.setPersistentId(r2)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L48
            r5.setActionButtonState(r0)
        L48:
            r4.requestModelBuild()
        L4b:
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
            if (r3 == 0) goto L25
            int r3 = r3.intValue()
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.mRecentlySearchedList
            if (r0 == 0) goto L25
            java.lang.Object r3 = r0.get(r3)
            r1 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
        L25:
            if (r1 == 0) goto L3e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r1.getLibraryAttributes()
            if (r3 == 0) goto L31
            r0 = 0
            r3.setDownloaded(r0)
        L31:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r1.getLibraryAttributes()
            if (r3 == 0) goto L3b
            r0 = 1
            r3.setActionButtonState(r0)
        L3b:
            r2.requestModelBuild()
        L3e:
            return
    }

    public final void putBackSwipedItem(int r2) {
            r1 = this;
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            r1.isBuildingModels()
            if (r2 < 0) goto L1c
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            if (r2 >= r0) goto L1c
            boolean r0 = r1.isBuildingModels()
            if (r0 != 0) goto L1c
            r1.notifyModelChanged(r2)
        L1c:
            return
    }

    public final void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            return
    }

    public final void setData(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
            r0 = this;
            r0.mRecentlySearchedList = r1
            r0.requestModelBuild()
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
            if (r2 == 0) goto L1f
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2 = r1.mRecentlySearchedList
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L1f
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1c
            goto L1f
        L1c:
            r1.requestModelBuild()
        L1f:
            return
    }
}
