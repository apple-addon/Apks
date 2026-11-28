package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3282g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39141b;

    public /* synthetic */ C3282g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39140a = r2
            r0.f39141b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r10.f39141b
            int r10 = r10.f39140a
            switch(r10) {
                case 0: goto L19d;
                case 1: goto L5f;
                case 2: goto L56;
                case 3: goto L45;
                case 4: goto L36;
                case 5: goto L21;
                default: goto L9;
            }
        L9:
            Sb.P1 r11 = (Sb.P1) r11
            java.lang.String r10 = "state"
            kotlin.jvm.internal.l.g(r11, r10)
            Sb.P1 r10 = Sb.P1.Start
            if (r11 != r10) goto L15
            r0 = r1
        L15:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L21:
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r10 = "id"
            kotlin.jvm.internal.l.g(r11, r10)
            int r10 = com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.f50059b
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment) r2
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r10 = r2.r1()
            r10.approve(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L36:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            r11.getClass()
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            z0.C0 r10 = r2.f49390c
            r10.setValue(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L45:
            com.apple.android.music.player.a r11 = (com.apple.android.music.player.C3882a) r11
            com.apple.android.music.search2.RecentlySearchedFragment r2 = (com.apple.android.music.search2.RecentlySearchedFragment) r2
            com.apple.android.music.search2.RecentlySearchedEpoxyController r10 = r2.f49055g0
            if (r10 == 0) goto L53
            kotlin.jvm.internal.l.d(r11)
            r10.setPlaybackState(r11)
        L53:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L56:
            com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest r2 = (com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest) r2
            byte[] r11 = (byte[]) r11
            kotlin.Unit r10 = com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest.i(r2, r11)
            return r10
        L5f:
            com.apple.android.music.library.model.LibrarySections r11 = (com.apple.android.music.library.model.LibrarySections) r11
            int r10 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r10 = "librarySection"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            com.apple.android.music.library2.LibraryViewModel r10 = r2.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r10 = r10.getCurrentLibraryState()
            java.lang.String r3 = "library"
            r2.setPlayActivityFeatureName(r3)
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            if (r10 != r3) goto L97
            com.apple.android.music.library2.LibraryViewModel r4 = r2.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r4 = r4.getCurrentLibraryState()
            if (r4 != r3) goto L97
            com.apple.android.music.library2.LibraryViewModel r3 = r2.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.NORMAL
            com.apple.android.music.library.model.LibraryStateInterpretor$State r4 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r4)
            java.lang.String r5 = "generateState(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r3.notifyModeChanged(r4)
        L97:
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r10 == r3) goto L19a
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            int[] r3 = com.apple.android.music.library3.LibraryComposeContentFragment.l.f44447b
            int r4 = r11.ordinal()
            r3 = r3[r4]
            java.lang.String r4 = "intent_key_library_downloaded_music"
            if (r3 == r1) goto Le1
            r5 = 2
            if (r3 == r5) goto Lce
            r5 = 3
            if (r3 == r5) goto Lc7
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r10 == r3) goto Lbd
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r10 != r3) goto Lbb
            goto Lbd
        Lbb:
            r3 = r0
            goto Lbe
        Lbd:
            r3 = r1
        Lbe:
            r6.putBoolean(r4, r3)
            r3 = 2131363528(0x7f0a06c8, float:1.8346867E38)
        Lc4:
            r5 = r3
            goto L14b
        Lc7:
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r6)
            r3 = 2131362585(0x7f0a0319, float:1.8344955E38)
            goto Lc4
        Lce:
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r10 == r3) goto Ld9
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r10 != r3) goto Ld7
            goto Ld9
        Ld7:
            r3 = r0
            goto Lda
        Ld9:
            r3 = r1
        Lda:
            r6.putBoolean(r4, r3)
            r3 = 2131363549(0x7f0a06dd, float:1.834691E38)
            goto Lc4
        Le1:
            r6.putBoolean(r4, r1)
            com.apple.android.music.library2.LibraryViewModel r3 = r2.getLibraryViewModel()
            boolean r3 = r3.isDownloadedMusicMode()
            if (r3 != 0) goto L146
            androidx.fragment.app.t r3 = r2.requireActivity()
            java.lang.String r4 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            com.apple.android.music.library3.A r4 = new com.apple.android.music.library3.A
            r4.<init>(r3)
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r5 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r4 = r4.b(r5)
            com.apple.android.music.common.q0 r5 = new com.apple.android.music.common.q0
            r5.<init>(r3, r1)
            E1.Q r5 = new E1.Q
            r5.<init>(r3, r1)
            androidx.lifecycle.f0 r5 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r7 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r8 = "factory"
            kotlin.jvm.internal.l.g(r7, r8)
            u3.d r8 = new u3.d
            r8.<init>(r5, r7, r3)
            java.lang.String r3 = r4.h()
            if (r3 == 0) goto L13e
            java.lang.String r5 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r3 = r5.concat(r3)
            androidx.lifecycle.b0 r3 = r8.a(r3, r4)
            com.apple.android.music.common.ActivityViewModel r3 = (com.apple.android.music.common.ActivityViewModel) r3
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r5 = 70
            r3.notifyEvent(r5, r4)
            goto L146
        L13e:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Local and anonymous classes can not be ViewModels"
            r10.<init>(r11)
            throw r10
        L146:
            r3 = 2131361905(0x7f0a0071, float:1.8343576E38)
            goto Lc4
        L14b:
            int r3 = r11.getTitleResourceId()
            java.lang.String r3 = r2.getString(r3)
            java.lang.String r4 = "intent_key_library_detail_title"
            r6.putString(r4, r3)
            java.lang.String r3 = "intent_key_library_detail_pagetype_position"
            int r4 = r11.getPosition()
            r6.putInt(r3, r4)
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            if (r10 == r3) goto L17f
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r10 != r3) goto L16a
            goto L17f
        L16a:
            android.content.Context r10 = r2.requireContext()
            com.apple.android.music.model.CommonHeaderCollectionItem r0 = new com.apple.android.music.model.CommonHeaderCollectionItem
            int r11 = r11.getTitleResourceId()
            java.lang.String r11 = r2.getString(r11)
            r0.<init>(r11)
            com.apple.android.music.metrics.b.C(r10, r0)
            goto L18f
        L17f:
            java.lang.String r10 = "intent_key_library_add_music"
            r6.putBoolean(r10, r1)
            com.apple.android.music.common.t0 r10 = r2.f44384M
            if (r10 == 0) goto L18a
            int r0 = r10.f41696c
        L18a:
            java.lang.String r10 = "intent_key_playlist_track_count"
            r6.putInt(r10, r0)
        L18f:
            O4.w r4 = E1.M.g(r2)
            r8 = 0
            r9 = 12
            r7 = 0
            M9.p.p(r4, r5, r6, r7, r8, r9)
        L19a:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L19d:
            r4 = r11
            m1.A r4 = (p252m1.A) r4
            r0 = r2
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r0
            android.view.View r10 = r0.f38641y
            r11 = 0
            java.lang.String r1 = "classicalPrestoTooltipViewLayout"
            if (r10 == 0) goto L1df
            boolean r2 = r10.isLaidOut()
            if (r2 == 0) goto L1d4
            boolean r2 = r10.isLayoutRequested()
            if (r2 != 0) goto L1d4
            q8.p0 r10 = r0.f38634e
            if (r10 == 0) goto L1ce
            q8.T0 r10 = r10.f73167b0
            com.google.android.material.card.MaterialCardView r10 = r10.f71144X
            android.view.View r2 = r0.f38641y
            if (r2 == 0) goto L1ca
            r5 = 4
            r6 = 0
            r3 = 0
            r1 = r10
            com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
            goto L1dc
        L1ca:
            kotlin.jvm.internal.l.m(r1)
            throw r11
        L1ce:
            java.lang.String r10 = "mBinding"
            kotlin.jvm.internal.l.m(r10)
            throw r11
        L1d4:
            com.apple.android.music.collection.mediaapi.fragment.o r11 = new com.apple.android.music.collection.mediaapi.fragment.o
            r11.<init>(r0, r4)
            r10.addOnLayoutChangeListener(r11)
        L1dc:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1df:
            kotlin.jvm.internal.l.m(r1)
            throw r11
    }
}
