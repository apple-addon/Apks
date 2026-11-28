package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 62B\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\u000278B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0016\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"JY\u0010(\u001a\u00020\u00152\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LJ9/a;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "mViewModel", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "viewCallback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;)V", "items", "", "sectionTitle", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;", "sectionId", "plEditSession", "", "buildTrackSwoosh", "(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V", "item", "", "isItemAvailable", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;LJ9/a;)Z", "addLibraryLinkItemView", "()V", "Lcom/apple/android/music/library/model/LibrarySections;", "section", "title", "addLibrarySectionsLinks", "(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V", "suggestedSongs", "favoriteTracks", "recentlyPlayedTracks", "replayedTracks", "addMusicSession", "buildModels", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LN8/d;", "impressionLogger", "LN8/d;", "", "peek", "I", "Companion", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMusicSuggestionsEpoxyController extends com.apple.android.music.common.recyclerview.Typed5EpoxyController<java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, J9.a> {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.b Companion = null;
    private static final java.lang.String TAG = null;
    private static final int TRACK_SWOOSH_COLUMNS_ON_SCREEN = 1;
    private static final int TRACK_SWOOSH_ROWS_ON_SCREEN = 4;
    private com.apple.android.music.mediaapi.models.MediaEntity currentlyPreviewingSuggestedItem;
    private N8.d impressionLogger;
    private final android.content.Context mCtx;
    private final com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel mViewModel;
    private final int peek;
    private final com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a viewCallback;
    private final androidx.lifecycle.C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void addTrackToEditSession(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r2, int r3);

        java.lang.Boolean isItemInSession(com.apple.android.music.mediaapi.models.MediaEntity r1);

        void navigateToUserLibrarySections(int r1, java.lang.String r2);

        void playPausePreview(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r2);

        void removeTrackFromEditSession(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r2, int r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p054c8.a {
        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r1) {
                r0 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r1 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r1
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r1) {
                r0 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r1 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r1
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements com.airbnb.epoxy.b0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {
        @Override // com.airbnb.epoxy.b0
        public final /* bridge */ /* synthetic */ void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements com.airbnb.epoxy.i0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {
        @Override // com.airbnb.epoxy.i0
        public final /* bridge */ /* synthetic */ void g(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                return
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$b r0 = new com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$b
            r0.<init>()
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.Companion = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController> r1 = com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.TAG = r0
            return
    }

    public AddMusicSuggestionsEpoxyController(android.content.Context r3, com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r4, androidx.lifecycle.C r5, com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.a r6) {
            r2 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mViewModel"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "viewCallback"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            r2.mCtx = r3
            r2.mViewModel = r4
            r2.viewLifecycleOwner = r5
            r2.viewCallback = r6
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131165486(0x7f07012e, float:1.794519E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r2.peek = r3
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r2, int r3, java.lang.String r4, android.widget.CompoundButton r5, boolean r6) {
            buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$9(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private final void addLibraryLinkItemView() {
            r4 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isArtistSectionEmpty()
            if (r0 == 0) goto L28
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isAlbumsSectionEmpty()
            if (r0 == 0) goto L28
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isSongsSectionEmpty()
            if (r0 == 0) goto L28
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isPlaylistSectionEmpty()
            if (r0 == 0) goto L28
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isRecentlyAddedSectionEmpty()
            if (r0 != 0) goto L60
        L28:
            com.apple.android.music.F0 r0 = new com.apple.android.music.F0
            r0.<init>()
            java.lang.String r1 = "extra:header:library"
            r0.p(r1)
            android.text.SpannableString r1 = new android.text.SpannableString
            android.content.Context r2 = r4.mCtx
            r3 = 2132019502(0x7f14092e, float:1.967734E38)
            java.lang.String r2 = r2.getString(r3)
            r1.<init>(r2)
            r0.O(r1)
            r1 = 0
            r0.N(r1)
            android.content.Context r1 = r4.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166503(0x7f070527, float:1.7947253E38)
            float r1 = r1.getDimension(r2)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.t()
            r0.f37976M = r1
            r4.add(r0)
        L60:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isArtistSectionEmpty()
            java.lang.String r1 = "getString(...)"
            if (r0 != 0) goto L7b
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            android.content.Context r2 = r4.mCtx
            r3 = 2132017679(0x7f14020f, float:1.9673643E38)
            java.lang.String r2 = r2.getString(r3)
            kotlin.jvm.internal.l.f(r2, r1)
            r4.addLibrarySectionsLinks(r0, r2)
        L7b:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isAlbumsSectionEmpty()
            if (r0 != 0) goto L94
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            android.content.Context r2 = r4.mCtx
            r3 = 2132017549(0x7f14018d, float:1.967338E38)
            java.lang.String r2 = r2.getString(r3)
            kotlin.jvm.internal.l.f(r2, r1)
            r4.addLibrarySectionsLinks(r0, r2)
        L94:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isSongsSectionEmpty()
            if (r0 != 0) goto Lad
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.SONGS
            android.content.Context r2 = r4.mCtx
            r3 = 2132019892(0x7f140ab4, float:1.9678132E38)
            java.lang.String r2 = r2.getString(r3)
            kotlin.jvm.internal.l.f(r2, r1)
            r4.addLibrarySectionsLinks(r0, r2)
        Lad:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isPlaylistSectionEmpty()
            if (r0 != 0) goto Lc6
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            android.content.Context r2 = r4.mCtx
            r3 = 2132019182(0x7f1407ee, float:1.9676692E38)
            java.lang.String r2 = r2.getString(r3)
            kotlin.jvm.internal.l.f(r2, r1)
            r4.addLibrarySectionsLinks(r0, r2)
        Lc6:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = r4.mViewModel
            boolean r0 = r0.isRecentlyAddedSectionEmpty()
            if (r0 != 0) goto Ldf
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.RECENTLY_ADDED
            android.content.Context r2 = r4.mCtx
            r3 = 2132019297(0x7f140861, float:1.9676925E38)
            java.lang.String r2 = r2.getString(r3)
            kotlin.jvm.internal.l.f(r2, r1)
            r4.addLibrarySectionsLinks(r0, r2)
        Ldf:
            return
    }

    private final void addLibrarySectionsLinks(com.apple.android.music.library.model.LibrarySections r5, java.lang.String r6) {
            r4 = this;
            com.apple.android.music.k0 r0 = new com.apple.android.music.k0
            r0.<init>()
            int r1 = r5.getPosition()
            java.lang.String r2 = r5.name()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "-"
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            r0.p(r1)
            r0.t()
            r0.l = r5
            r0.t()
            r1 = 0
            r0.f43601y = r1
            android.content.Context r1 = r4.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166503(0x7f070527, float:1.7947253E38)
            float r1 = r1.getDimension(r2)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.t()
            r0.f43596L = r1
            o7.d r1 = new o7.d
            r1.<init>(r4, r5, r6)
            r0.t()
            com.airbnb.epoxy.q0 r5 = new com.airbnb.epoxy.q0
            r5.<init>(r1)
            r0.f43597M = r5
            r4.add(r0)
            return
    }

    private static final void addLibrarySectionsLinks$lambda$20$lambda$19(com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r0, com.apple.android.music.library.model.LibrarySections r1, java.lang.String r2, com.apple.android.music.C3613k0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, android.view.View r5, int r6) {
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$a r0 = r0.viewCallback
            int r1 = r1.getPosition()
            r0.navigateToUserLibrarySections(r1, r2)
            return
    }

    public static /* synthetic */ void b(android.view.View r0) {
            buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$8(r0)
            return
    }

    private final void buildTrackSwoosh(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r18, java.lang.String r19, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r20, J9.a r21) {
            r17 = this;
            r0 = r17
            r1 = r19
            java.lang.String r2 = r20.name()
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r3)
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            int r3 = r2.length()
            r4 = 1
            r5 = 0
            if (r3 <= 0) goto L3b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            char r6 = r2.charAt(r5)
            java.lang.String r6 = Gj.C1149a.t(r6)
            r3.append(r6)
            java.lang.String r2 = r2.substring(r4)
            java.lang.String r6 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r6)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
        L3b:
            com.apple.android.music.F0 r3 = new com.apple.android.music.F0
            r3.<init>()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "extra:header:"
            r6.<init>(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            r3.p(r6)
            android.text.SpannableString r6 = new android.text.SpannableString
            r6.<init>(r1)
            r3.O(r6)
            r3.N(r5)
            android.content.Context r6 = r0.mCtx
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131166503(0x7f070527, float:1.7947253E38)
            float r6 = r6.getDimension(r7)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r3.t()
            r3.f37976M = r6
            r0.add(r3)
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$c r3 = new com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$c
            r3.<init>()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "element:"
            r6.<init>(r8)
            r6.append(r1)
            java.lang.String r8 = ":carousel"
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r3.p(r6)
            r6 = 4
            r3.D(r6)
            r6 = 1065353216(0x3f800000, float:1.0)
            r3.G(r6)
            android.content.Context r6 = r0.mCtx
            android.content.res.Resources r6 = r6.getResources()
            int r6 = r6.getDimensionPixelSize(r7)
            android.content.Context r7 = r0.mCtx
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131165588(0x7f070194, float:1.7945397E38)
            int r7 = r7.getDimensionPixelSize(r8)
            int r9 = r6 - r7
            android.content.Context r8 = r0.mCtx
            android.content.res.Resources r8 = r8.getResources()
            r10 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r8 = r8.getBoolean(r10)
            int r10 = r0.peek
            int r10 = r10 + r7
            r3.L(r10)
            r7 = r8
            com.airbnb.epoxy.Carousel$b r8 = new com.airbnb.epoxy.Carousel$b
            if (r7 != 0) goto Lcc
            r11 = r6
            goto Lcd
        Lcc:
            r11 = r9
        Lcd:
            android.content.Context r6 = r0.mCtx
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131165488(0x7f070130, float:1.7945195E38)
            int r12 = r6.getDimensionPixelSize(r7)
            r13 = 0
            r10 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r3.K(r8)
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$d r6 = new com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$d
            r6.<init>()
            r3.H(r6)
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$e r6 = new com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$e
            r6.<init>()
            r3.J(r6)
            r6 = r18
            java.util.Collection r6 = (java.util.Collection) r6
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = new com.apple.android.music.mediaapi.models.MediaEntity[r5]
            java.lang.Object[] r6 = r6.toArray(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r8 = r6.length
            r9 = r5
            r10 = r9
        L104:
            if (r9 >= r8) goto L248
            r11 = r6[r9]
            int r12 = r10 + 1
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            androidx.lifecycle.C r13 = r0.viewLifecycleOwner
            q7.e r14 = new q7.e
            r14.<init>(r11)
            r14.l = r13
            java.lang.String r13 = r11.getId()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r1)
            r15.append(r13)
            r15.append(r10)
            java.lang.String r10 = r15.toString()
            r14.p(r10)
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r11.getAttributes()
            if (r10 == 0) goto L13f
            java.lang.String r10 = r10.getName()
            if (r10 == 0) goto L13f
            r14.t()
            r14.f69443M = r10
        L13f:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r11.getAttributes()
            if (r10 == 0) goto L150
            java.lang.String r10 = r10.getArtistName()
            if (r10 == 0) goto L150
            r14.t()
            r14.f69444Q = r10
        L150:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r11.getAttributes()
            if (r10 == 0) goto L15b
            java.lang.String r10 = r10.getContentRating()
            goto L15c
        L15b:
            r10 = 0
        L15c:
            if (r10 == 0) goto L167
            int r10 = r10.length()
            if (r10 != 0) goto L165
            goto L167
        L165:
            r10 = r5
            goto L168
        L167:
            r10 = r4
        L168:
            r10 = r10 ^ r4
            r14.t()
            r14.f69447V = r10
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r11.getAttributes()
            if (r10 == 0) goto L183
            java.lang.Boolean r10 = r10.isPlaying()
            if (r10 == 0) goto L183
            boolean r10 = r10.booleanValue()
            r14.t()
            r14.f69446U = r10
        L183:
            r14.t()
            r14.f69448W = r4
            r10 = r21
            boolean r13 = r0.isItemAvailable(r11, r10)
            r14.t()
            r14.f69450Y = r13
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r11.getAttributes()
            if (r13 == 0) goto L1ac
            java.lang.Long r13 = r13.getDurationInMillis()
            if (r13 == 0) goto L1ac
            long r15 = r13.longValue()
            java.lang.String r13 = com.apple.android.music.collection.mediaapi.controller.b.c.d(r15)
            r14.t()
            r14.f69445T = r13
        L1ac:
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$a r13 = r0.viewCallback
            java.lang.Boolean r13 = r13.isItemInSession(r11)
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            boolean r13 = kotlin.jvm.internal.l.c(r13, r15)
            r14.t()
            r14.f69449X = r13
            r13 = 100
            r14.R(r13)
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r11.getAttributes()
            if (r13 == 0) goto L1d1
            java.lang.Boolean r13 = r13.isPreviewPlaying()
            boolean r13 = kotlin.jvm.internal.l.c(r13, r15)
            goto L1d2
        L1d1:
            r13 = r5
        L1d2:
            r14.t()
            r14.f69455d0 = r13
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r11.getAttributes()
            if (r13 == 0) goto L1ec
            java.lang.Float r13 = r13.getPreviewProgress()
            if (r13 == 0) goto L1ec
            float r13 = r13.floatValue()
            r14.t()
            r14.f69456e0 = r13
        L1ec:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r11.getLibraryAttributes()
            if (r13 == 0) goto L207
            boolean r13 = r13.isDownloaded()
            if (r13 != r4) goto L207
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r11.getAttributes()
            if (r13 == 0) goto L21c
            r15 = 0
            java.lang.Float r15 = java.lang.Float.valueOf(r15)
            r13.setDownloadProgress(r15)
            goto L21c
        L207:
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r11.getAttributes()
            if (r13 == 0) goto L21c
            java.lang.Float r13 = r13.getDownloadProgress()
            if (r13 == 0) goto L21c
            float r13 = r13.floatValue()
            r14.t()
            r14.f69454c0 = r13
        L21c:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r13 = r0.mViewModel
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r13 = r13.getSuggestedSongsImpressionData()
            if (r13 == 0) goto L22b
            java.lang.String r15 = r20.getTitle()
            r13.addOfferedSuggestion(r11, r4, r5, r15)
        L22b:
            o7.e r13 = new o7.e
            r15 = r20
            r13.<init>(r0, r11, r15, r2)
            r14.t()
            r14.f69487m0 = r13
            H4.a r11 = new H4.a
            r11.<init>()
            r14.t()
            r14.f69488n0 = r11
            r7.add(r14)
            int r9 = r9 + r4
            r10 = r12
            goto L104
        L248:
            r3.F(r7)
            r0.add(r3)
            return
    }

    private static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11(com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r6, com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r8, java.lang.String r9, p337q7.e r10, q7.d.a r11, int r12) {
            android.view.View r10 = r11.k()
            int r0 = r10.getPaddingTop()
            int r1 = r10.getPaddingEnd()
            int r2 = r10.getPaddingBottom()
            r3 = 0
            r10.setPaddingRelative(r3, r0, r1, r2)
            android.widget.ImageView r10 = r11.i()
            o7.a r0 = new o7.a
            r0.<init>()
            r10.setOnClickListener(r0)
            com.apple.android.music.common.views.CustomCheckBox r10 = r11.d()
            o7.b r0 = new o7.b
            r1 = r6
            r2 = r7
            r3 = r8
            r5 = r9
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r10.setOnCheckedChangeListener(r0)
            android.view.View r6 = r11.k()
            o7.c r7 = new o7.c
            r7.<init>(r1, r2, r3, r5)
            r6.setOnClickListener(r7)
            return
    }

    private static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10(com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r3, com.apple.android.music.mediaapi.models.MediaEntity r4, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r5, java.lang.String r6, android.view.View r7) {
            gc.d r7 = p144gc.d.d()
            android.content.Context r0 = r3.mCtx
            r7.getClass()
            boolean r7 = p144gc.d.f(r0)
            r0 = 0
            if (r7 != 0) goto L46
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$a r6 = r3.viewCallback
            r6.playPausePreview(r4, r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r4.getAttributes()
            if (r5 == 0) goto L20
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.setPreviewPlaying(r6)
        L20:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r3.currentlyPreviewingSuggestedItem
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 != 0) goto L43
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.currentlyPreviewingSuggestedItem
            if (r4 == 0) goto L37
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L37
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.setPreviewPlaying(r5)
        L37:
            gc.d r4 = p144gc.d.d()
            android.content.Context r5 = r3.mCtx
            r4.getClass()
            p144gc.d.i(r5)
        L43:
            r3.currentlyPreviewingSuggestedItem = r0
            return
        L46:
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r3.currentlyPreviewingSuggestedItem
            boolean r7 = kotlin.jvm.internal.l.c(r7, r4)
            r1 = 0
            if (r7 != 0) goto L76
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r3.currentlyPreviewingSuggestedItem
            if (r7 == 0) goto L64
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L64
            java.lang.Boolean r7 = r7.isPreviewPlaying()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.l.c(r7, r2)
            goto L65
        L64:
            r7 = r1
        L65:
            if (r7 == 0) goto L76
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r3.currentlyPreviewingSuggestedItem
            if (r7 == 0) goto L76
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L76
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r7.setPreviewPlaying(r2)
        L76:
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$a r7 = r3.viewCallback
            r7.playPausePreview(r4, r5)
            android.content.Context r5 = r3.mCtx
            r7 = 1
            com.apple.android.music.model.CollectionItemView r7 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r4, r0, r7, r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r4.getAttributes()
            if (r2 == 0) goto L92
            java.lang.Boolean r1 = r2.isPreviewPlaying()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
        L92:
            if (r1 == 0) goto L97
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PREVIEW
            goto L99
        L97:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PAUSE
        L99:
            com.apple.android.music.metrics.b.R(r5, r7, r6, r1, r0)
            r3.currentlyPreviewingSuggestedItem = r4
            return
    }

    private static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$8(android.view.View r0) {
            return
    }

    private static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$9(com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r3, int r4, java.lang.String r5, android.widget.CompoundButton r6, boolean r7) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r6, r0)
            r6 = 1
            r0 = 0
            if (r7 == 0) goto L20
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$a r7 = r1.viewCallback
            r7.addTrackToEditSession(r2, r3, r4)
            android.content.Context r3 = r1.mCtx
            com.apple.android.music.model.CollectionItemView r2 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r2, r0, r6, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r1 = r1.mViewModel
            java.lang.String r1 = r1.getPlaylistItemId()
            com.apple.android.music.metrics.b.R(r3, r2, r5, r4, r1)
            return
        L20:
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController$a r7 = r1.viewCallback
            r7.removeTrackFromEditSession(r2, r3, r4)
            android.content.Context r1 = r1.mCtx
            com.apple.android.music.model.CollectionItemView r2 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r2, r0, r6, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DELETE
            com.apple.android.music.metrics.b.R(r1, r2, r5, r3, r0)
            return
    }

    private static final void buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(p337q7.e r3, q7.d.a r4) {
            android.view.View r3 = r4.k()
            int r4 = r4.f69467b
            int r0 = r3.getPaddingTop()
            int r1 = r3.getPaddingEnd()
            int r2 = r3.getPaddingBottom()
            r3.setPaddingRelative(r4, r0, r1, r2)
            return
    }

    public static /* synthetic */ void c(p337q7.e r0, q7.d.a r1) {
            buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(r0, r1)
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r0, com.apple.android.music.library.model.LibrarySections r1, java.lang.String r2, com.apple.android.music.C3613k0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, android.view.View r5, int r6) {
            addLibrarySectionsLinks$lambda$20$lambda$19(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r2, java.lang.String r3, p337q7.e r4, q7.d.a r5, int r6) {
            buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName r2, java.lang.String r3, android.view.View r4) {
            buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10(r0, r1, r2, r3, r4)
            return
    }

    private final boolean isItemAvailable(com.apple.android.music.mediaapi.models.MediaEntity r3, J9.a r4) {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r3.getLibraryAttributes()
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L12
            r2.getEndPointType()
        L12:
            if (r4 == 0) goto L40
            boolean r2 = r4.C()
            r4 = 1
            if (r2 != r4) goto L40
            boolean r2 = r3.isAvailable()
            if (r2 == 0) goto L3e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r3.getLibraryAttributes()
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r3 == 0) goto L2c
            r1 = r2
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
        L2c:
            if (r1 == 0) goto L3d
            java.lang.Integer r2 = r1.getEndPointType()
            if (r2 != 0) goto L35
            goto L3d
        L35:
            int r2 = r2.intValue()
            r3 = 2
            if (r2 != r3) goto L3d
            goto L3e
        L3d:
            return r4
        L3e:
            r2 = 0
            return r2
        L40:
            boolean r2 = r3.isAvailable()
            return r2
    }

    @Override // com.apple.android.music.common.recyclerview.Typed5EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4, J9.a r5) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            java.util.List r2 = (java.util.List) r2
            java.util.List r3 = (java.util.List) r3
            java.util.List r4 = (java.util.List) r4
            J9.a r5 = (J9.a) r5
            r0.buildModels2(r1, r2, r3, r4, r5)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r6, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r7, J9.a r8) {
            r3 = this;
            r3.addLibraryLinkItemView()
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.String r1 = "getString(...)"
            if (r0 == 0) goto L22
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L22
        L11:
            android.content.Context r0 = r3.mCtx
            r2 = 2132019985(0x7f140b11, float:1.967832E38)
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r2 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED
            r3.buildTrackSwoosh(r4, r0, r2, r8)
        L22:
            r4 = r5
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L3f
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L2e
            goto L3f
        L2e:
            android.content.Context r0 = r3.mCtx
            r2 = 2132019300(0x7f140864, float:1.967693E38)
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r2 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.FAVORITED
            r3.buildTrackSwoosh(r5, r0, r2, r8)
        L3f:
            r5 = r7
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L5c
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L4b
            goto L5c
        L4b:
            android.content.Context r0 = r3.mCtx
            r2 = 2132019368(0x7f1408a8, float:1.9677069E38)
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r2 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.REPLAY
            r3.buildTrackSwoosh(r7, r0, r2, r8)
        L5c:
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            if (r7 == 0) goto L8c
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L68
            goto L8c
        L68:
            if (r4 == 0) goto L7b
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L71
            goto L7b
        L71:
            if (r5 == 0) goto L7b
            boolean r4 = r5.isEmpty()
            if (r4 == 0) goto L7a
            goto L7b
        L7a:
            return
        L7b:
            android.content.Context r4 = r3.mCtx
            r5 = 2132019301(0x7f140865, float:1.9676933E38)
            java.lang.String r4 = r4.getString(r5)
            kotlin.jvm.internal.l.f(r4, r1)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r5 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.RECENTLY_PLAYED
            r3.buildTrackSwoosh(r6, r4, r5, r8)
        L8c:
            return
    }
}
