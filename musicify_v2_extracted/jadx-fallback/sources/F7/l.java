package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4006b;

    public /* synthetic */ l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4005a = r2
            r0.f4006b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r6.f4006b
            int r6 = r6.f4005a
            switch(r6) {
                case 0: goto Lef;
                case 1: goto Le6;
                case 2: goto Le3;
                case 3: goto Ldc;
                case 4: goto Lc9;
                case 5: goto Lbc;
                case 6: goto Lb5;
                case 7: goto Lae;
                case 8: goto La4;
                case 9: goto L96;
                case 10: goto L8a;
                case 11: goto L7e;
                case 12: goto L72;
                case 13: goto L38;
                case 14: goto L14;
                default: goto L9;
            }
        L9:
            z0.q0 r2 = (p506z0.InterfaceC6995q0) r2
            float r6 = r2.a()
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            return r6
        L14:
            int r6 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.f48385c
            com.apple.android.music.ui.modal.a r6 = new com.apple.android.music.ui.modal.a
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment r2 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment) r2
            android.content.Context r0 = r2.getContext()
            if (r0 == 0) goto L28
            r3 = 2132019345(0x7f140891, float:1.9677022E38)
            java.lang.String r0 = r0.getString(r3)
            goto L29
        L28:
            r0 = r1
        L29:
            F7.p r3 = new F7.p
            r4 = 7
            r3.<init>(r2, r4)
            r6.<init>(r0, r1, r3)
            r2.showAlertDialog(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L38:
            p0.p0 r2 = (p311p0.p0) r2
            E1.L r6 = r2.n()
            z1.c r6 = r6.f3071a
            E1.L r3 = r2.n()
            z1.c r3 = r3.f3071a
            java.lang.String r3 = r3.f86347b
            int r3 = r3.length()
            r4 = 0
            long r3 = Nj.C1727u0.d(r4, r3)
            E1.L r6 = p311p0.p0.e(r6, r3)
            oi.l<? super E1.L, kotlin.Unit> r3 = r2.f67660c
            r3.invoke(r6)
            z1.W r3 = new z1.W
            long r4 = r6.f3072b
            r3.<init>(r4)
            r2.f67679x = r3
            E1.L r6 = r2.f67678v
            r3 = 5
            E1.L r6 = E1.L.a(r6, r1, r4, r3)
            r2.f67678v = r6
            r2.h(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L72:
            la.v0 r2 = (p242la.C5382v0) r2
            oi.a<kotlin.Unit> r6 = r2.f64201j
            if (r6 == 0) goto L7b
            r6.invoke()
        L7b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L7e:
            com.apple.android.music.concerts.ConcertDetailsViewModel$b r6 = new com.apple.android.music.concerts.ConcertDetailsViewModel$b
            com.apple.android.music.concerts.ConcertDetailsFragment r2 = (com.apple.android.music.concerts.ConcertDetailsFragment) r2
            java.lang.String r0 = r2.f42724c
            java.lang.String r1 = r2.f42725d
            r6.<init>(r0, r1)
            return r6
        L8a:
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            O4.w r6 = E1.M.g(r2)
            r6.f()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L96:
            int r6 = com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment.f49481b
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment r2 = (com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment) r2
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r6 = r2.s1()
            r6.setEditMode(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        La4:
            int r6 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r2
            r2.dismissAlertDialog()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lae:
            com.apple.android.music.listennow.ListenNowViewModel r2 = (com.apple.android.music.listennow.ListenNowViewModel) r2
            androidx.lifecycle.H r6 = com.apple.android.music.listennow.ListenNowViewModel.d(r2)
            return r6
        Lb5:
            com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r2 = (com.apple.android.music.data.emoji.db.EmojiDatabase_Impl) r2
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r6 = com.apple.android.music.data.emoji.db.EmojiDatabase_Impl.d(r2)
            return r6
        Lbc:
            java.util.HashMap<java.lang.String, java.lang.String> r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            int r6 = r2.p()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
        Lc9:
            java.util.HashMap<java.lang.String, java.lang.String> r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r6 = r2.x1()
            z0.t0 r6 = r6.getFirstTrackArtwork()
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            return r6
        Ldc:
            b0.U0 r2 = (p024b0.U0) r2
            b0.O1 r6 = r2.d()
            return r6
        Le3:
            U0.d r2 = (U0.d) r2
            return r2
        Le6:
            O.a1 r2 = (O.C1738a1) r2
            boolean r6 = r2.f14366H
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        Lef:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r2 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r2
            Qj.x0 r6 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.d(r2)
            return r6
    }
}
