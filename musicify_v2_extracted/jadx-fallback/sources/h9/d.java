package h9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f59097T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.apple.android.music.library.model.LibraryState f59098U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final com.apple.android.music.library2.LibraryViewModel f59099V;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p448w2.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f59100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f59101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f59102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h9.d f59103d;

        public a(int r1, android.view.View r2, com.apple.android.music.model.CollectionItemView r3, h9.d r4) {
                r0 = this;
                r0.<init>()
                r0.f59103d = r4
                r0.f59100a = r3
                r0.f59101b = r2
                r0.f59102c = r1
                return
        }

        @Override // p448w2.a
        public final void accept(java.lang.Boolean r4) {
                r3 = this;
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 != 0) goto L14
                android.view.View r4 = r3.f59101b
                int r0 = r3.f59102c
                h9.d r1 = r3.f59103d
                com.apple.android.music.model.CollectionItemView r3 = r3.f59100a
                r2 = 0
                r1.a0(r3, r4, r0, r2)
            L14:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.g<com.apple.android.medialibrary.results.l, com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView>> {
        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView> mo3apply(com.apple.android.medialibrary.results.l r2) throws java.lang.Throwable {
                r1 = this;
                com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
                if (r2 == 0) goto L19
                int r1 = r2.getItemCount()
                r0 = 1
                if (r1 != r0) goto L19
                r1 = 0
                com.apple.android.music.model.CollectionItemView r1 = r2.getItemAtIndex(r1)
                r2.release()
                com.apple.android.mediaservices.utils.b r2 = new com.apple.android.mediaservices.utils.b
                r2.<init>(r1)
                return r2
            L19:
                com.apple.android.mediaservices.utils.b r1 = new com.apple.android.mediaservices.utils.b
                r2 = 0
                r1.<init>(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Dh.e<com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f59104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f59105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f59106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h9.d f59107d;

        public c(int r1, android.view.View r2, com.apple.android.music.model.CollectionItemView r3, h9.d r4) {
                r0 = this;
                r0.<init>()
                r0.f59107d = r4
                r0.f59104a = r2
                r0.f59105b = r1
                r0.f59106c = r3
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView> r5) throws java.lang.Throwable {
                r4 = this;
                com.apple.android.mediaservices.utils.b r5 = (com.apple.android.mediaservices.utils.b) r5
                boolean r0 = r5.b()
                int r1 = r4.f59105b
                android.view.View r2 = r4.f59104a
                h9.d r3 = r4.f59107d
                if (r0 != 0) goto L18
                java.lang.Object r4 = r5.a()
                com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
                h9.d.w0(r1, r2, r4, r3)
                return
            L18:
                com.apple.android.music.model.CollectionItemView r4 = r4.f59106c
                h9.d.x0(r1, r2, r4, r3)
                return
        }
    }

    public d(android.content.Context r2, com.apple.android.music.common.C3466g r3, com.apple.android.music.library.model.LibraryState r4, com.apple.android.music.library2.LibraryViewModel r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            r2 = -1
            r1.f59097T = r2
            r1.f41694a = r3
            r1.f59098U = r4
            if (r5 == 0) goto Le
            goto L42
        Le:
            com.apple.android.music.common.activity.BaseActivity r2 = r1.K()
            java.lang.String r3 = "owner"
            kotlin.jvm.internal.l.g(r2, r3)
            androidx.lifecycle.f0 r3 = r2.getViewModelStore()
            androidx.lifecycle.e0$c r4 = r2.getDefaultViewModelProviderFactory()
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            java.lang.String r5 = "factory"
            u3.d r2 = C3.C0993k.c(r4, r5, r3, r4, r2)
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r3 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r3 = p287ni.a.k(r3)
            java.lang.String r4 = r3.h()
            if (r4 == 0) goto L45
            java.lang.String r5 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r4 = r5.concat(r4)
            androidx.lifecycle.b0 r2 = r2.a(r4, r3)
            r5 = r2
            com.apple.android.music.library2.LibraryViewModel r5 = (com.apple.android.music.library2.LibraryViewModel) r5
        L42:
            r1.f59099V = r5
            return
        L45:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Local and anonymous classes can not be ViewModels"
            r1.<init>(r2)
            throw r1
    }

    public static /* synthetic */ void w0(int r0, android.view.View r1, com.apple.android.music.model.CollectionItemView r2, h9.d r3) {
            super.s(r0, r1, r2)
            return
    }

    public static /* synthetic */ void x0(int r0, android.view.View r1, com.apple.android.music.model.CollectionItemView r2, h9.d r3) {
            super.s(r0, r1, r2)
            return
    }

    public static void y0(com.apple.android.music.model.AlbumCollectionItem r4, Dh.e r5) {
            long r0 = r4.getRepresentativeItemPersistentID()
            com.apple.android.medialibrary.library.MediaLibrary$e r4 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r2 = M6.d.b.ID_TYPE_PID
            M6.d r3 = new M6.d
            r3.<init>(r4, r2, r0)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L1c
            com.apple.android.mediaservices.utils.b r4 = new com.apple.android.mediaservices.utils.b     // Catch: java.lang.Throwable -> L1b
            r4.<init>()     // Catch: java.lang.Throwable -> L1b
            r5.accept(r4)     // Catch: java.lang.Throwable -> L1b
        L1b:
            return
        L1c:
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            r0 = 0
            zh.m r4 = r4.C(r3, r0)
            h9.d$b r0 = new h9.d$b
            r0.<init>()
            Mh.l r4 = r4.h(r0)
            zh.l r0 = p502yh.a.a()
            Mh.m r4 = r4.i(r0)
            com.apple.android.music.common.D0 r0 = new com.apple.android.music.common.D0
            r0.<init>()
            com.apple.android.music.common.D0$a r0 = r0.a()
            r4.j(r5, r0)
            return
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a E(com.apple.android.music.common.activity.BaseActivity r1, int r2, com.apple.android.music.model.CollectionItemView r3, java.lang.String r4, android.view.View r5) {
            r0 = this;
            M9.s$a r0 = r0.G(r1, r2, r3, r4, r5)
            java.lang.String r1 = "recently_added"
            android.os.Bundle r2 = r0.f12367a
            java.lang.String r3 = "playActivityFeatureNameSuffix"
            r2.putString(r3, r1)
            return r0
    }

    @Override // com.apple.android.music.common.r
    public final boolean S() {
            r1 = this;
            com.apple.android.music.library.model.LibraryState r1 = r1.f59098U
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r1 == r0) goto Ld
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r1 != r0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void e(android.widget.CompoundButton r1, boolean r2, com.apple.android.music.model.CollectionItemView r3, int r4) {
            r0 = this;
            if (r3 == 0) goto L1a
            com.apple.android.music.library.model.LibraryState r0 = r0.f59098U
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 != r1) goto L1a
            int r0 = r3.getPosition()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            int r1 = r1.getPosition()
            if (r0 != r1) goto L17
            p202ja.Y.s()
        L17:
            r3.setInLibrary(r2)
        L1a:
            return
    }

    @Override // com.apple.android.music.common.r
    public final boolean m0(com.apple.android.music.common.activity.BaseActivity r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void n(int r1, android.view.View r2, com.apple.android.music.model.CollectionItemView r3) {
            r0 = this;
            super.n(r1, r2, r3)
            com.apple.android.music.library2.LibraryViewModel r0 = r0.f59099V
            if (r0 == 0) goto Lb
            r1 = 1
            r0.setIgnoreAllLibraryImportUpdates(r1)
        Lb:
            return
    }

    @Override // com.apple.android.music.common.r
    public final void q0(androidx.fragment.app.ActivityC2871t r11, com.apple.android.music.model.CollectionItemView r12, com.apple.android.music.model.CollectionItemView r13, int r14, boolean r15) {
            r10 = this;
            F9.a$b r0 = new F9.a$b
            r0.<init>()
            boolean r1 = r10.S()
            r0.f4110a = r1
            F9.a r1 = new F9.a
            r1.<init>(r0)
            r10.f41704x = r1
            boolean r0 = r12 instanceof com.apple.android.music.model.AlbumCollectionItem
            r6 = 0
            if (r0 == 0) goto L36
            r0 = r12
            com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
            int r0 = r0.getAlbumMediaType()
            r1 = 1
            if (r0 != r1) goto L36
            com.apple.android.music.model.BaseCollectionItemView r12 = (com.apple.android.music.model.BaseCollectionItemView) r12
            com.apple.android.music.model.CollectionItemView r3 = r12.clone()
            r12 = 0
            r3.setImageUrl(r12)
            r8 = 1
            r9 = 0
            r1 = r10
            r2 = r11
            r4 = r13
            r5 = r14
            r7 = r15
            r1.r0(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        L36:
            r1 = r10
            r2 = r11
            r4 = r13
            r5 = r14
            r7 = r15
            r8 = 0
            r9 = 0
            r3 = r12
            r1.r0(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final boolean s(int r5, android.view.View r6, com.apple.android.music.model.CollectionItemView r7) {
            r4 = this;
            int r0 = r7.getContentType()
            r1 = 3
            if (r0 != r1) goto L32
            r0 = r7
            com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
            int r1 = r0.getAlbumMediaType()
            int r2 = r0.getItemCount()
            r3 = 1
            if (r2 != r3) goto L2d
            r2 = 4
            if (r1 == r2) goto L24
            java.lang.String r1 = r7.getId()
            java.lang.String r2 = "0"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L2d
        L24:
            h9.d$c r1 = new h9.d$c
            r1.<init>(r5, r6, r7, r4)
            y0(r0, r1)
            return r3
        L2d:
            boolean r4 = super.s(r5, r6, r7)
            return r4
        L32:
            boolean r4 = super.s(r5, r6, r7)
            return r4
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void t(android.view.View r3, com.apple.android.music.model.CollectionItemView r4) {
            r2 = this;
            r4.getContentType()
            int r0 = r4.getContentType()
            r1 = 40
            if (r0 != r1) goto L18
            lh.b r2 = p248lh.b.b()
            com.apple.android.music.library.fragments.LibraryFragment$ReinitializeLibraryUpdateEvent r3 = new com.apple.android.music.library.fragments.LibraryFragment$ReinitializeLibraryUpdateEvent
            r3.<init>()
            r2.f(r3)
            return
        L18:
            super.t(r3, r4)
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int r11, android.view.View r12, com.apple.android.music.model.CollectionItemView r13) {
            r10 = this;
            if (r13 == 0) goto L197
            com.apple.android.music.library.model.LibraryState r0 = r10.f59098U
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r2 = 1
            if (r0 == r1) goto L18f
            int r0 = r13.getContentType()
            r1 = 17
            r3 = 0
            if (r0 != r1) goto L12f
            r0 = 35
            if (r11 == r0) goto L197
            int r11 = r13.getPosition()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            int r1 = r1.getPosition()
            java.lang.String r4 = "intent_key_library_downloaded_music"
            java.lang.String r5 = "intent_destination_id"
            if (r11 != r1) goto Lb8
            r1 = 2131361905(0x7f0a0071, float:1.8343576E38)
            r0.putInt(r5, r1)
            r0.putBoolean(r4, r2)
            com.apple.android.music.common.activity.BaseActivity r1 = r10.K()
            java.lang.String r3 = "owner"
            kotlin.jvm.internal.l.g(r1, r3)
            androidx.lifecycle.f0 r4 = r1.getViewModelStore()
            androidx.lifecycle.e0$c r6 = r1.getDefaultViewModelProviderFactory()
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            java.lang.String r7 = "factory"
            u3.d r1 = C3.C0993k.c(r6, r7, r4, r6, r1)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r4 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r4 = p287ni.a.k(r4)
            java.lang.String r6 = r4.h()
            java.lang.String r8 = "Local and anonymous classes can not be ViewModels"
            if (r6 == 0) goto Lb2
            java.lang.String r9 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r6 = r9.concat(r6)
            androidx.lifecycle.b0 r1 = r1.a(r6, r4)
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            com.apple.android.music.common.activity.BaseActivity r4 = r10.K()
            kotlin.jvm.internal.l.g(r4, r3)
            androidx.lifecycle.f0 r3 = r4.getViewModelStore()
            androidx.lifecycle.e0$c r6 = r4.getDefaultViewModelProviderFactory()
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            u3.d r3 = C3.C0993k.c(r6, r7, r3, r6, r4)
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r4 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r4 = p287ni.a.k(r4)
            java.lang.String r6 = r4.h()
            if (r6 == 0) goto Lac
            java.lang.String r6 = r9.concat(r6)
            androidx.lifecycle.b0 r3 = r3.a(r6, r4)
            com.apple.android.music.library2.LibraryViewModel r3 = (com.apple.android.music.library2.LibraryViewModel) r3
            com.apple.android.music.library.model.LibraryState r3 = r3.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r3 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r3)
            boolean r3 = r3.isDownloadMode()
            if (r3 != 0) goto Le9
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4 = 70
            r1.notifyEvent(r4, r3)
            goto Le9
        Lac:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r8)
            throw r10
        Lb2:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r8)
            throw r10
        Lb8:
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SHOWS
            int r1 = r1.getPosition()
            if (r11 != r1) goto Ld5
            r1 = 2131363549(0x7f0a06dd, float:1.834691E38)
            r0.putInt(r5, r1)
            com.apple.android.music.library.model.LibraryState r1 = r10.f59098U
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r1 == r6) goto Ld0
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r1 != r6) goto Ld1
        Ld0:
            r3 = r2
        Ld1:
            r0.putBoolean(r4, r3)
            goto Le9
        Ld5:
            r1 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            r0.putInt(r5, r1)
            com.apple.android.music.library.model.LibraryState r1 = r10.f59098U
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r1 == r6) goto Le5
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r1 != r6) goto Le6
        Le5:
            r3 = r2
        Le6:
            r0.putBoolean(r4, r3)
        Le9:
            java.lang.String r1 = "intent_key_library_detail_title"
            java.lang.String r3 = r13.getTitle()
            r0.putString(r1, r3)
            java.lang.String r1 = "intent_key_library_detail_pagetype_position"
            r0.putInt(r1, r11)
            com.apple.android.music.library.model.LibraryState r11 = r10.f59098U
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            r3 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            if (r11 == r1) goto L114
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r11 != r1) goto L105
            goto L114
        L105:
            com.apple.android.music.common.activity.BaseActivity r10 = r10.K()
            com.apple.android.music.metrics.b.C(r10, r13)
            int r10 = r0.getInt(r5, r3)
            M9.p.o(r12, r10, r0)
            return
        L114:
            java.lang.String r11 = "intent_key_library_add_music"
            r0.putBoolean(r11, r2)
            int r11 = r10.f41696c
            java.lang.String r13 = "intent_key_playlist_track_count"
            r0.putInt(r13, r11)
            java.lang.String r11 = "intent_key_playlist_edit_ongoing"
            int r10 = r10.f59097T
            r0.putInt(r11, r10)
            int r10 = r0.getInt(r5, r3)
            M9.p.o(r12, r10, r0)
            return
        L12f:
            int r0 = r13.getContentType()
            r1 = 26
            if (r0 != r1) goto L141
            com.apple.android.music.model.BaseShow r13 = (com.apple.android.music.model.BaseShow) r13
            com.apple.android.music.common.activity.BaseActivity r11 = r10.K()
            r10.f0(r13, r11, r12)
            return
        L141:
            int r0 = r13.getContentType()
            r1 = 33
            if (r0 != r1) goto L151
            com.apple.android.music.common.activity.BaseActivity r11 = r10.K()
            r10.g0(r13, r11, r3, r12)
            return
        L151:
            int r0 = r13.getContentType()
            r1 = 3
            r3 = 0
            if (r0 != r1) goto L18b
            r0 = r13
            com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
            int r1 = r0.getAlbumMediaType()
            com.apple.android.music.library.model.LibraryState r4 = r10.f59098U
            com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            if (r4 != r5) goto L16a
            r10.a0(r13, r12, r11, r3)
            return
        L16a:
            int r4 = r0.getItemCount()
            if (r4 != r2) goto L187
            r4 = 4
            if (r1 == r4) goto L175
            if (r1 != r2) goto L187
        L175:
            com.apple.android.music.common.activity.BaseActivity r1 = r10.K()
            h9.d$a r2 = new h9.d$a
            r2.<init>(r11, r12, r13, r10)
            h9.e r10 = new h9.e
            r10.<init>(r2, r1)
            y0(r0, r10)
            return
        L187:
            r10.a0(r13, r12, r11, r3)
            return
        L18b:
            r10.a0(r13, r12, r11, r3)
            return
        L18f:
            boolean r10 = r13.isInLibrary()
            r10 = r10 ^ r2
            r13.setInLibrary(r10)
        L197:
            return
    }
}
