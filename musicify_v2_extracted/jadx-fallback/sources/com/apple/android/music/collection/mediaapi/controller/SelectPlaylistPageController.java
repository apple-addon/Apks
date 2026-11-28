package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *24\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0001:\u0002+,B'\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJI\u0010!\u001a\u00020\u00142\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0014¢\u0006\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;", "Lcom/airbnb/epoxy/Typed4EpoxyController;", "", "Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/medialibrary/results/l;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "mViewModel", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "viewCallback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;)V", "", "sectionTitle", "", "buildSectionHeader", "(Ljava/lang/String;)V", "playlist", "sectionName", "", "playlistAlreadyContainsItem", "buildPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V", "suggestedPlaylists", "allUserPlaylists", "searchResults", "redundantPlaylistPids", "buildModels", "(Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Ljava/util/Set;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "Lq8/W2;", "bindingComp", "Lq8/W2;", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectPlaylistPageController extends com.airbnb.epoxy.Typed4EpoxyController<java.util.List<? extends com.apple.android.music.model.CollectionItemView>, com.apple.android.medialibrary.results.l, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, java.util.Set<? extends java.lang.Long>> {
    public static final int $stable = 8;
    private static final java.lang.String ALL_PLAYLISTS_SECTION_NAME = "All Playlists";
    public static final com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.a Companion = null;
    private static final java.lang.String NEW_PLAYLIST_MODEL_ID = "new playlist";
    private static final java.lang.String NEW_PLAYLIST_TARGET_ID = "newPlaylist";
    private static final java.lang.String RECENTS_SECTION_NAME = "Recents";
    private static final java.lang.String SEARCH_SECTION_NAME = "Search";
    private static final java.lang.String TAG = "PlaylistPageController";
    private final p338q8.W2 bindingComp;
    private final android.content.Context mCtx;
    private final com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel mViewModel;
    private final com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b viewCallback;
    private final androidx.lifecycle.C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void s(com.apple.android.music.mediaapi.models.MediaEntity r1);

        void v();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.airbnb.epoxy.e0<com.apple.android.music.Z0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController f38565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f38566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38567c;

        public c(com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f38565a = r1
                r0.f38566b = r2
                r0.f38567c = r3
                return
        }

        @Override // com.airbnb.epoxy.e0
        public final void i(com.airbnb.epoxy.AbstractC3245w r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
                r0 = this;
                com.apple.android.music.Z0 r1 = (com.apple.android.music.Z0) r1
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r1 = r0.f38565a
                com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$b r2 = com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.access$getViewCallback$p(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r0.f38566b
                r2.s(r3)
                r2 = 0
                r4 = 0
                com.apple.android.music.model.CollectionItemView r2 = r3.toCollectionItemView(r2, r4)
                if (r2 == 0) goto L27
                android.content.Context r1 = com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.access$getMCtx$p(r1)
                java.lang.String r3 = r3.getId()
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlist
                java.lang.String r0 = r0.f38567c
                com.apple.android.music.metrics.b.G(r1, r2, r3, r4, r0)
                return
            L27:
                com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.access$getTAG$cp()
                return
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$a r0 = new com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.Companion = r0
            return
    }

    public SelectPlaylistPageController(android.content.Context r3, com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r4, androidx.lifecycle.C r5, com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b r6) {
            r2 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mViewModel"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "viewCallback"
            kotlin.jvm.internal.l.g(r6, r0)
            android.os.Handler r0 = com.airbnb.epoxy.r.defaultModelBuildingHandler
            android.os.Handler r1 = com.airbnb.epoxy.C3240q.a()
            r2.<init>(r0, r1)
            r2.mCtx = r3
            r2.mViewModel = r4
            r2.viewLifecycleOwner = r5
            r2.viewCallback = r6
            q8.W2 r3 = new q8.W2
            r3.<init>()
            r2.bindingComp = r3
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r1, androidx.lifecycle.MutableLiveData r2, com.apple.android.music.Z0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            buildPlaylist$lambda$14$lambda$13(r0, r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ android.content.Context access$getMCtx$p(com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0) {
            android.content.Context r0 = r0.mCtx
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.TAG
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.b access$getViewCallback$p(com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0) {
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$b r0 = r0.viewCallback
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0, com.apple.android.music.C3842o0 r1, com.apple.android.music.C3842o0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildModels$lambda$5$lambda$4(r0, r1, r2, r3, r4)
            return
    }

    private static final void buildModels$lambda$5$lambda$4(com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0, com.apple.android.music.InterfaceC3831n0 r1, com.apple.android.music.C3842o0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            r2 = 0
            if (r3 == 0) goto L6
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto L7
        L6:
            r3 = r2
        L7:
            boolean r4 = r3 instanceof p338q8.AbstractC5824b8
            if (r4 == 0) goto Le
            r2 = r3
            q8.b8 r2 = (p338q8.AbstractC5824b8) r2
        Le:
            if (r2 == 0) goto L20
            com.apple.android.music.common.CustomImageView r3 = r2.f71928Y
            r4 = 1
            r3.setClipToOutline(r4)
            o7.s0 r3 = new o7.s0
            r3.<init>(r0, r1)
            android.widget.LinearLayout r0 = r2.f71927X
            r0.setOnClickListener(r3)
        L20:
            return
    }

    private static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r2, com.apple.android.music.InterfaceC3831n0 r3, android.view.View r4) {
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$b r3 = r2.viewCallback
            r3.v()
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r3 = r2.mViewModel
            com.apple.android.music.model.CollectionItemView r3 = r3.getItemToAddToPlaylist()
            if (r3 == 0) goto L17
            android.content.Context r2 = r2.mCtx
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r0 = 0
            java.lang.String r1 = "newPlaylist"
            com.apple.android.music.metrics.b.G(r2, r3, r1, r4, r0)
        L17:
            return
    }

    private final void buildPlaylist(com.apple.android.music.mediaapi.models.MediaEntity r7, java.lang.String r8, boolean r9) {
            r6 = this;
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            java.lang.String r1 = r7.getImageUrl()
            if (r1 == 0) goto L12
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.setValue(r1)
        L12:
            com.apple.android.music.Z0 r1 = new com.apple.android.music.Z0
            r1.<init>()
            java.lang.Long r2 = r7.getPersistentId()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            java.lang.String r4 = ":"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.p(r2)
            java.lang.String r2 = r7.getArtworkBGColor()
            r1.t()
            r1.f38274x = r2
            int r2 = r7.getContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.t()
            r1.f38267M = r2
            r1.t()
            r1.l = r0
            q8.W2 r2 = r6.bindingComp
            r3 = 0
            r4 = 0
            com.apple.android.music.model.CollectionItemView r5 = r7.toCollectionItemView(r3, r4)
            int r2 = r2.b(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.t()
            r1.f38275y = r2
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.a(r7)
            r1.t()
            r1.f38265H = r2
            java.lang.String r2 = r7.getUniversalCloudLibraryId()
            r5 = 1
            if (r2 == 0) goto L74
            r2 = r5
            goto L75
        L74:
            r2 = r4
        L75:
            r1.t()
            r1.f38266L = r2
            java.lang.String r2 = r7.getTitle()
            r1.t()
            r1.f38268Q = r2
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r7)
            r1.t()
            r1.f38272W = r2
            if (r9 == 0) goto L98
            android.content.Context r9 = r6.mCtx
            r2 = 2132019470(0x7f14090e, float:1.9677276E38)
            java.lang.String r9 = r9.getString(r2)
            goto L99
        L98:
            r9 = r3
        L99:
            r1.t()
            r1.f38269T = r9
            boolean r9 = com.apple.android.music.utils.C4153i.t()
            if (r9 == 0) goto Lb8
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r7.getLibraryAttributes()
            boolean r2 = r9 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r2 == 0) goto Laf
            r3 = r9
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r3
        Laf:
            if (r3 == 0) goto Lb8
            boolean r9 = r3.isCollaborative()
            if (r9 != r5) goto Lb8
            r4 = r5
        Lb8:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r4)
            r1.t()
            r1.f38271V = r9
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$c r9 = new com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$c
            r9.<init>(r6, r7, r8)
            r1.t()
            com.airbnb.epoxy.q0 r8 = new com.airbnb.epoxy.q0
            r8.<init>(r9)
            r1.f38270U = r8
            o7.t0 r8 = new o7.t0
            r8.<init>(r7, r6, r0)
            r1.t()
            r1.f38273k = r8
            r6.add(r1)
            return
    }

    public static /* synthetic */ void buildPlaylist$default(com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.String r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.buildPlaylist(r1, r2, r3)
            return
    }

    private static final void buildPlaylist$lambda$14$lambda$13(com.apple.android.music.mediaapi.models.MediaEntity r6, com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r7, androidx.lifecycle.MutableLiveData r8, com.apple.android.music.Z0 r9, com.airbnb.epoxy.AbstractC3235l.a r10, int r11) {
            r9 = 0
            if (r10 == 0) goto L6
            androidx.databinding.ViewDataBinding r10 = r10.f37500a
            goto L7
        L6:
            r10 = r9
        L7:
            boolean r11 = r10 instanceof p338q8.AbstractC6115sc
            if (r11 == 0) goto Le
            q8.sc r10 = (p338q8.AbstractC6115sc) r10
            goto Lf
        Le:
            r10 = r9
        Lf:
            if (r10 == 0) goto L31
            java.lang.Long r11 = r6.getPersistentId()
            if (r11 == 0) goto L31
            androidx.lifecycle.C r7 = r7.viewLifecycleOwner
            r10.g0(r7)
            r7 = 0
            com.apple.android.music.model.CollectionItemView r1 = r6.toCollectionItemView(r9, r7)
            if (r1 == 0) goto L31
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r0 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r5 = 0
            r3 = 0
            r4 = 4
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            com.apple.android.music.common.N r6 = com.apple.android.music.common.N.INSTANCE
            r6.w(r0)
        L31:
            return
    }

    private final void buildSectionHeader(java.lang.String r4) {
            r3 = this;
            com.apple.android.music.F0 r0 = new com.apple.android.music.F0
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "extra:header:"
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.p(r1)
            android.text.SpannableString r1 = new android.text.SpannableString
            r1.<init>(r4)
            r0.O(r1)
            r4 = 1
            r0.N(r4)
            android.content.Context r4 = r3.mCtx
            android.content.res.Resources r4 = r4.getResources()
            r1 = 2131166503(0x7f070527, float:1.7947253E38)
            float r4 = r4.getDimension(r1)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r0.t()
            r0.f37976M = r4
            r3.add(r0)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0, com.apple.android.music.InterfaceC3831n0 r1, android.view.View r2) {
            buildModels$lambda$5$lambda$4$lambda$3$lambda$2(r0, r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r1, com.apple.android.medialibrary.results.l r2, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, java.util.Set<? extends java.lang.Long> r4) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            java.util.List r3 = (java.util.List) r3
            java.util.Set r4 = (java.util.Set) r4
            r0.buildModels2(r1, r2, r3, r4)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r6, com.apple.android.medialibrary.results.l r7, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r8, java.util.Set<java.lang.Long> r9) {
            r5 = this;
            if (r9 != 0) goto L4
            bi.z r9 = p042bi.z.f36260a
        L4:
            com.apple.android.music.o0 r0 = new com.apple.android.music.o0
            r0.<init>()
            java.lang.String r1 = "new playlist"
            r0.p(r1)
            Nd.j r1 = new Nd.j
            r1.<init>(r5, r0)
            r0.t()
            r0.f45679k = r1
            r5.add(r0)
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.String r1 = "getString(...)"
            if (r0 == 0) goto L38
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L29
            goto L38
        L29:
            android.content.Context r0 = r5.mCtx
            r2 = 2132019299(0x7f140863, float:1.9676929E38)
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.l.f(r0, r1)
            r5.buildSectionHeader(r0)
        L38:
            if (r6 == 0) goto L62
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L40:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r6.next()
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            com.apple.android.music.mediaapi.models.MediaEntity r2 = C9.C1012e.i(r0)
            long r3 = r0.getPersistentId()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            boolean r0 = r9.contains(r0)
            java.lang.String r3 = "Recents"
            r5.buildPlaylist(r2, r3, r0)
            goto L40
        L62:
            r6 = 0
            if (r7 == 0) goto L6a
            int r0 = r7.getItemCount()
            goto L6b
        L6a:
            r0 = r6
        L6b:
            if (r0 <= 0) goto L7c
            android.content.Context r2 = r5.mCtx
            r3 = 2132017551(0x7f14018f, float:1.9673384E38)
            java.lang.String r2 = r2.getString(r3)
            kotlin.jvm.internal.l.f(r2, r1)
            r5.buildSectionHeader(r2)
        L7c:
            if (r6 >= r0) goto La4
            if (r7 == 0) goto La1
            com.apple.android.music.model.CollectionItemView r1 = r7.getItemAtIndex(r6)
            if (r1 == 0) goto La1
            boolean r2 = r1.isEditable()
            if (r2 == 0) goto La1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = C9.C1012e.i(r1)
            long r3 = r1.getPersistentId()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            boolean r1 = r9.contains(r1)
            java.lang.String r3 = "All Playlists"
            r5.buildPlaylist(r2, r3, r1)
        La1:
            int r6 = r6 + 1
            goto L7c
        La4:
            if (r8 == 0) goto Lc9
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r6 = r8.iterator()
        Lac:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lc9
            java.lang.Object r7 = r6.next()
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            r8 = r9
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.lang.Long r0 = r7.getPersistentId()
            boolean r8 = p042bi.v.T(r8, r0)
            java.lang.String r0 = "Search"
            r5.buildPlaylist(r7, r0, r8)
            goto Lac
        Lc9:
            return
    }
}
