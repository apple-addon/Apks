package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6557b;

    public /* synthetic */ A0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6556a = r2
            r0.f6557b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r13 = this;
            r0 = 0
            r1 = 0
            r2 = 1
            java.lang.Object r3 = r13.f6557b
            int r13 = r13.f6556a
            switch(r13) {
                case 0: goto L1a3;
                case 1: goto L198;
                case 2: goto L18d;
                case 3: goto L157;
                case 4: goto L14f;
                case 5: goto L148;
                case 6: goto L133;
                case 7: goto Lf4;
                case 8: goto Lc9;
                case 9: goto Lbf;
                case 10: goto Lae;
                case 11: goto La0;
                case 12: goto L65;
                case 13: goto L5a;
                case 14: goto L43;
                case 15: goto L33;
                case 16: goto L28;
                case 17: goto L23;
                default: goto La;
            }
        La:
            I.C0$d r3 = (I.C0.d) r3
            z0.C0 r13 = r3.f6585h
            java.lang.Object r13 = r13.getValue()
            java.lang.Number r13 = (java.lang.Number) r13
            float r13 = r13.floatValue()
            r0 = 0
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r13 <= 0) goto L1e
            r1 = r2
        L1e:
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r1)
            return r13
        L23:
            w0.n4 r3 = (p446w0.C6461n4) r3
            I.l<java.lang.Float> r13 = r3.f79431c
            return r13
        L28:
            lb.b r3 = (p243lb.b) r3
            ai.t r13 = r3.f64298e
            java.lang.Object r13 = r13.getValue()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r13 = (com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface) r13
            return r13
        L33:
            N8.d r3 = (N8.d) r3
            if (r3 == 0) goto L40
            N8.c r13 = p220k7.f.a()
            java.lang.String r0 = "0"
            r3.h(r13, r0)
        L40:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L43:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
            if (r3 == 0) goto L4b
            java.lang.Integer r0 = r3.getHttpStatusCode()
        L4b:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "approveFollowRequests(all) rejected httpStatusCode="
            r13.<init>(r1)
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            return r13
        L5a:
            m7.c r3 = (p258m7.c) r3
            int r13 = com.apple.android.music.viewmodel.FloatingElementsViewModel.a(r3)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            return r13
        L65:
            int r13 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r3 = (com.apple.android.music.social.fragments.SocialProfileFragment) r3
            Yb.f.dismissModalBottomSheet$default(r3, r0, r2, r0)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r13 = r3.t1()
            java.lang.String r13 = r13.getProfileId()
            if (r13 != 0) goto L77
            goto L9d
        L77:
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r6)
            l8.a r0 = p240l8.a.CONCERN_TYPE_PROFILE
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "concern_type"
            r6.putString(r1, r0)
            java.lang.String r0 = "connect_post_id"
            r6.putString(r0, r13)
            O4.w r4 = E1.M.g(r3)
            r5 = 2131364164(0x7f0a0944, float:1.8348157E38)
            r9 = 12
            r7 = 0
            r8 = 0
            M9.p.p(r4, r5, r6, r7, r8, r9)
        L9d:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        La0:
            int r13 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r3 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r3
            com.apple.android.music.settings2.model.AccountSettingsViewModel r13 = r3.s1()
            r13.setSignOutDialogOpen(r1)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lae:
            com.apple.android.music.player2.m r13 = com.apple.android.music.player2.EnumC3996m.SUBTITLES
            int r13 = r13.getId()
            com.apple.android.music.player2.FullScreenVideoViewModel r3 = (com.apple.android.music.player2.FullScreenVideoViewModel) r3
            r3.setBottomSheetMenuId(r13)
            r3.setShowBottomSheet(r2)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lbf:
            int r13 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r3 = (com.apple.android.music.library3.LibraryComposeContentFragment) r3
            r3.B0()
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lc9:
            int r13 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            com.apple.android.music.library.fragments.LibraryPinsFragment r3 = (com.apple.android.music.library.fragments.LibraryPinsFragment) r3
            com.apple.android.music.library.LibraryPinsViewModel r13 = r3.z1()
            r13.setEditMode(r1)
            com.apple.android.music.library.LibraryPinsViewModel r13 = r3.z1()
            r13.updatePinItemNewPositions()
            android.content.Context r4 = r3.getContext()
            if (r4 != 0) goto Le2
            goto Lf1
        Le2:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r11 = 0
            java.lang.String r12 = "contextualAction"
            java.lang.String r7 = "Done"
            r8 = 0
            r9 = 0
            r10 = 0
            com.apple.android.music.metrics.b.u(r4, r5, r6, r7, r8, r9, r10, r11, r12)
        Lf1:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lf4:
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r4 = r3
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r4
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r13 = r4.A1()
            android.os.Bundle r0 = r4.getArguments()
            O4.w r1 = E1.M.g(r4)
            r13.startAddMusicMode(r0, r1)
            r4.D1()
            android.content.Context r5 = r4.requireContext()
            com.apple.android.music.metrics.b r13 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r8 = "addMusic"
            r11 = 0
            r9 = 0
            r10 = 0
            com.apple.android.music.metrics.b.t(r5, r6, r7, r8, r9, r10, r11)
            r5 = r6
            r4.D1()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD_SONG
            java.lang.String r8 = r4.getMetricPageId()
            r9 = 0
            r10 = 0
            java.lang.String r7 = "contextualAction"
            r11 = 488(0x1e8, float:6.84E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L133:
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r13 = r3.getValue()
            java.util.List r13 = (java.util.List) r13
            if (r13 == 0) goto L143
            int r1 = r13.size()
        L143:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            return r13
        L148:
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r3
            ic.a r13 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.r1(r3)
            return r13
        L14f:
            oi.a r3 = (p308oi.a) r3
            r3.invoke()
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L157:
            com.apple.android.music.social.lightidentity.a r3 = (com.apple.android.music.social.lightidentity.a) r3
            q8.i7 r13 = r3.f50289b
            if (r13 == 0) goto L164
            com.apple.android.music.common.views.CustomEditText r13 = r13.f72597d0
            if (r13 == 0) goto L164
            r13.setEnabled(r2)
        L164:
            q8.i7 r13 = r3.f50289b
            if (r13 == 0) goto L16f
            com.apple.android.music.common.views.CustomEditText r13 = r13.f72597d0
            if (r13 == 0) goto L16f
            r13.requestFocus()
        L16f:
            android.content.Context r13 = r3.getContext()
            if (r13 == 0) goto L17c
            java.lang.String r1 = "input_method"
            java.lang.Object r13 = r13.getSystemService(r1)
            goto L17d
        L17c:
            r13 = r0
        L17d:
            android.view.inputmethod.InputMethodManager r13 = (android.view.inputmethod.InputMethodManager) r13
            if (r13 == 0) goto L18a
            q8.i7 r1 = r3.f50289b
            if (r1 == 0) goto L187
            com.apple.android.music.common.views.CustomEditText r0 = r1.f72597d0
        L187:
            r13.showSoftInput(r0, r2)
        L18a:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L18d:
            X.d r3 = (X.C2677d) r3
            int r13 = r3.o()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            return r13
        L198:
            z0.q0 r3 = (p506z0.InterfaceC6995q0) r3
            float r13 = r3.a()
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            return r13
        L1a3:
            I.C0 r3 = (I.C0) r3
            long r0 = r3.b()
            java.lang.Long r13 = java.lang.Long.valueOf(r0)
            return r13
    }
}
