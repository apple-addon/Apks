package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/room/PaginatedPathRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "", "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaginatedPathRoomFragment extends com.apple.android.music.room.BaseMediaApiRoomFragment<kotlin.Unit, com.airbnb.epoxy.paging.PagedListEpoxyController<com.apple.android.music.mediaapi.models.MediaEntity>> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f48601j = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity> f48602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48603h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.PaginatedPathRoomFragment f48604a;

        public a(com.apple.android.music.room.PaginatedPathRoomFragment r1) {
                r0 = this;
                r0.f48604a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.room.PaginatedPathRoomFragment r0 = r0.f48604a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.PaginatedPathRoomFragment.a f48605a;

        public b(com.apple.android.music.room.PaginatedPathRoomFragment.a r1) {
                r0 = this;
                r0.f48605a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.room.PaginatedPathRoomFragment$a r0 = r0.f48605a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48606a;

        public c(p020ai.k r1) {
                r0 = this;
                r0.f48606a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48606a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48607a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f48607a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48607a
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
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.PaginatedPathRoomFragment f48608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48609b;

        public e(com.apple.android.music.room.PaginatedPathRoomFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f48608a = r1
                r0.f48609b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f48609b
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
                com.apple.android.music.room.PaginatedPathRoomFragment r2 = r2.f48608a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public PaginatedPathRoomFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.room.PaginatedPathRoomFragment$a r0 = new com.apple.android.music.room.PaginatedPathRoomFragment$a
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.room.PaginatedPathRoomFragment$b r2 = new com.apple.android.music.room.PaginatedPathRoomFragment$b
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel> r2 = com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.room.PaginatedPathRoomFragment$c r2 = new com.apple.android.music.room.PaginatedPathRoomFragment$c
            r2.<init>(r0)
            com.apple.android.music.room.PaginatedPathRoomFragment$d r3 = new com.apple.android.music.room.PaginatedPathRoomFragment$d
            r3.<init>(r0)
            com.apple.android.music.room.PaginatedPathRoomFragment$e r4 = new com.apple.android.music.room.PaginatedPathRoomFragment$e
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f48603h = r0
            return
    }

    public final com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel B1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48603h
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0 = (com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L14
            java.lang.String r0 = "intent_key_content_type"
            int r3 = r3.getInt(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L15
        L14:
            r3 = 0
        L15:
            r2.f48556d = r3
            android.os.Bundle r3 = r2.getArguments()
            r0 = 0
            if (r3 == 0) goto L24
            java.lang.String r1 = "intent_key_fragments_to_pop"
            int r0 = r3.getInt(r1, r0)
        L24:
            r2.numOfFragmentsToPop = r0
            return
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
            r5 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0 = r5.B1()
            boolean r1 = r5.isAddMusicMode()
            r0.setAddMusicMode(r1)
            android.os.Bundle r0 = r5.getArguments()
            r1 = 1
            if (r0 == 0) goto L34
            java.lang.String r2 = "KEY_INCLUDE_RELATIONSHIPS"
            boolean r0 = r0.containsKey(r2)
            if (r0 != r1) goto L34
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L34
            boolean r0 = r0.getBoolean(r2)
            if (r0 != r1) goto L34
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0 = r5.B1()
            bi.y r2 = p042bi.y.f36259a
            r0.setPathQueryParams(r2)
        L34:
            java.lang.Integer r0 = r5.f48556d
            if (r0 != 0) goto L39
            goto L60
        L39:
            int r0 = r0.intValue()
            r2 = 37
            if (r0 != r2) goto L60
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0 = r5.B1()
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r2 = r5.B1()
            java.util.Map r2 = r2.getPathQueryParams()
            java.util.LinkedHashMap r2 = p042bi.H.B(r2)
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel$a r3 = com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.Companion
            r3.getClass()
            java.util.Map r3 = com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.access$getSOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS$cp()
            r2.putAll(r3)
            r0.setPathQueryParams(r2)
        L60:
            java.lang.Integer r0 = r5.f48556d
            if (r0 != 0) goto L65
            goto L8a
        L65:
            int r0 = r0.intValue()
            if (r0 != r1) goto L8a
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0 = r5.B1()
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r2 = r5.B1()
            java.util.Map r2 = r2.getPathQueryParams()
            java.util.LinkedHashMap r2 = p042bi.H.B(r2)
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel$a r3 = com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.Companion
            r3.getClass()
            java.util.Map r3 = com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.access$getSONG_ATTRIBUTES_QUERY_PARAMS$cp()
            r2.putAll(r3)
            r0.setPathQueryParams(r2)
        L8a:
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0 = r5.B1()
            android.os.Bundle r2 = r5.getArguments()
            if (r2 == 0) goto L9b
            java.lang.String r3 = "url"
            java.lang.String r2 = r2.getString(r3)
            goto L9c
        L9b:
            r2 = 0
        L9c:
            r0.setPath(r2)
            android.os.Bundle r2 = r5.getArguments()
            r3 = 10
            if (r2 == 0) goto Lad
            java.lang.String r4 = "KEY_PAGINATION_OFFSET"
            int r3 = r2.getInt(r4, r3)
        Lad:
            r0.setPaginationSize(r3)
            android.os.Bundle r2 = r5.getArguments()
            r3 = 0
            if (r2 == 0) goto Lc0
            java.lang.String r4 = "KEY_PAGINATION_CANVAS_PAGE"
            boolean r2 = r2.getBoolean(r4)
            if (r2 != r1) goto Lc0
            goto Lc1
        Lc0:
            r1 = r3
        Lc1:
            r0.setFromCanvasPage(r1)
            android.view.View r5 = super.onCreateView(r6, r7, r8)
            return r5
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r2) {
            r1 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isAddMusicMode()
            if (r0 == 0) goto L1b
            int r2 = r2.getItemId()
            r0 = 2131363698(0x7f0a0772, float:1.8347212E38)
            if (r2 != r0) goto L19
            r1.popUntilAddMusicFragment()
            r1 = 1
            return r1
        L19:
            r1 = 0
            return r1
        L1b:
            boolean r1 = super.onOptionsItemSelected(r2)
            return r1
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r3.f48602g
            if (r4 != 0) goto L22
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r4 = r3.B1()
            androidx.lifecycle.H r4 = r4.loadInitial()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.A r0 = new com.apple.android.music.commerce.fragments.A
            r1 = 1
            r0.<init>(r3, r1)
            r4.observe(r5, r0)
            goto L2b
        L22:
            U extends com.airbnb.epoxy.r r5 = r3.f48555c
            com.airbnb.epoxy.paging.PagedListEpoxyController r5 = (com.airbnb.epoxy.paging.PagedListEpoxyController) r5
            if (r5 == 0) goto L2b
            r5.submitList(r4)
        L2b:
            U extends com.airbnb.epoxy.r r4 = r3.f48555c
            boolean r5 = r4 instanceof com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController
            if (r5 == 0) goto L34
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController r4 = (com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController) r4
            goto L35
        L34:
            r4 = 0
        L35:
            if (r4 == 0) goto L4c
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r5 = r3.B1()
            androidx.lifecycle.H r5 = r5.getLoadedItemsResult()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.common.G0 r1 = new com.apple.android.music.common.G0
            r2 = 1
            r1.<init>(r4, r2)
            r5.observe(r0, r1)
        L4c:
            java.lang.Integer r4 = r3.f48556d
            if (r4 != 0) goto L51
            goto L63
        L51:
            int r4 = r4.intValue()
            r5 = 1
            if (r4 != r5) goto L63
            androidx.recyclerview.widget.RecyclerView r3 = r3.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$t r3 = r3.getRecycledViewPool()
            r3.a()
        L63:
            return
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final com.airbnb.epoxy.r r1(java.lang.String r10) {
            r9 = this;
            java.lang.Integer r0 = r9.f48556d
            r1 = 0
            if (r0 != 0) goto L6
            goto Lc
        L6:
            int r0 = r0.intValue()
            if (r0 == 0) goto Lf
        Lc:
            r0 = 1
            r4 = r0
            goto L10
        Lf:
            r4 = r1
        L10:
            android.os.Bundle r0 = r9.getArguments()
            if (r0 == 0) goto L1c
            java.lang.String r2 = "intent_key_is_from_top_songs"
            boolean r1 = r0.getBoolean(r2, r1)
        L1c:
            r5 = r1
            ya.t r2 = new ya.t
            android.content.Context r3 = r9.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            Xa.b r6 = new Xa.b
            androidx.lifecycle.C r1 = r9.getViewLifecycleOwner()
            java.lang.String r7 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r7)
            com.apple.android.music.viewmodel.SocialBadgingViewModel r8 = r9.t1()
            r6.<init>(r1, r8)
            r1 = r7
            androidx.lifecycle.C r7 = r9.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r7, r1)
            J9.a r8 = r9.getPlaylistSession()
            r2.<init>(r3, r4, r5, r6, r7, r8)
            android.os.Bundle r1 = r9.getArguments()
            if (r1 == 0) goto L56
            java.lang.String r3 = "profileViewRelationShipKey"
            java.lang.String r1 = r1.getString(r3)
            goto L57
        L56:
            r1 = 0
        L57:
            r2.f85153g = r1
            android.os.Bundle r1 = r9.getArguments()
            boolean r1 = Bh.b.e(r1)
            r2.f85154h = r1
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController r1 = new com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController
            android.content.Context r3 = r9.requireContext()
            kotlin.jvm.internal.l.f(r3, r0)
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r9 = r9.B1()
            r1.<init>(r3, r9, r2, r10)
            return r1
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f48602g
            if (r0 == 0) goto Lb
            androidx.paging.h r0 = r0.f()
            r0.c()
        Lb:
            return
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.reload()
            return
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final /* bridge */ /* synthetic */ com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<kotlin.Unit> u1() {
            r0 = this;
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0 = r0.B1()
            return r0
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final int w1() {
            r3 = this;
            java.lang.Integer r0 = r3.f48556d
            if (r0 != 0) goto L5
            goto L1d
        L5:
            int r1 = r0.intValue()
            r2 = 9
            if (r1 != r2) goto L1d
            android.content.Context r3 = r3.requireContext()
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131427435(0x7f0b006b, float:1.8476486E38)
            int r3 = r3.getInteger(r0)
            return r3
        L1d:
            if (r0 != 0) goto L20
            goto L28
        L20:
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L28
            return r1
        L28:
            int r3 = super.w1()
            return r3
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final void z1(kotlin.Unit r1, java.util.Map r2) {
            r0 = this;
            kotlin.Unit r1 = (kotlin.Unit) r1
            super.z1(r1, r2)
            if (r2 == 0) goto L27
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L27
            U extends com.airbnb.epoxy.r r0 = r0.f48555c
            boolean r1 = r0 instanceof com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController
            if (r1 == 0) goto L16
            com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController r0 = (com.apple.android.music.room.epoxy.PaginatedPathRoomEpoxyController) r0
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 == 0) goto L27
            r0.setBadgingMap(r2)
            r0.requestForcedModelBuild()
            com.apple.android.music.room.j r1 = new com.apple.android.music.room.j
            r1.<init>(r0)
            r0.addModelBuildListener(r1)
        L27:
            return
    }
}
