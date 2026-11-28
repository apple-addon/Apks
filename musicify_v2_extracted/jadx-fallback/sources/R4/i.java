package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16879b;

    public /* synthetic */ i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16878a = r2
            r0.f16879b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            java.lang.Object r1 = r4.f16879b
            int r4 = r4.f16878a
            switch(r4) {
                case 0: goto L130;
                case 1: goto L11f;
                case 2: goto Lfb;
                case 3: goto Ld5;
                case 4: goto Lc9;
                case 5: goto Lba;
                case 6: goto Lb1;
                case 7: goto L8c;
                case 8: goto L77;
                case 9: goto L3e;
                case 10: goto L35;
                case 11: goto L24;
                case 12: goto L1b;
                default: goto L8;
            }
        L8:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.widget.charts.a r1 = (com.apple.android.music.widget.charts.a) r1
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r4 = r1.g1()
            r4.onSearchQueryChange(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1b:
            com.apple.android.music.profiles2.ArtistViewModel r1 = (com.apple.android.music.profiles2.ArtistViewModel) r1
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            kotlin.Unit r4 = com.apple.android.music.profiles2.ArtistViewModel.g(r1, r5)
            return r4
        L24:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            java.lang.String r4 = "entity"
            kotlin.jvm.internal.l.g(r5, r4)
            la.d r1 = (p242la.C5328d) r1
            K.F r4 = r1.f63902k
            r4.invoke(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L35:
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r1 = (com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal) r1
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal.a(r1, r5)
            return r4
        L3e:
            z0.S r5 = (p506z0.S) r5
            java.lang.String r4 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r5, r4)
            android.view.View r1 = (android.view.View) r1
            android.view.ViewParent r4 = r1.getParent()
            boolean r5 = r4 instanceof S1.I
            r0 = 0
            if (r5 == 0) goto L53
            S1.I r4 = (S1.I) r4
            goto L54
        L53:
            r4 = r0
        L54:
            if (r4 == 0) goto L5b
            android.view.Window r4 = r4.getWindow()
            goto L5c
        L5b:
            r4 = r0
        L5c:
            if (r4 == 0) goto L6a
            android.view.WindowManager$LayoutParams r5 = r4.getAttributes()
            if (r5 == 0) goto L6a
            int r5 = r5.softInputMode
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
        L6a:
            if (r4 == 0) goto L71
            r5 = 48
            r4.setSoftInputMode(r5)
        L71:
            com.apple.android.music.ui.modal.K0 r5 = new com.apple.android.music.ui.modal.K0
            r5.<init>(r0, r4)
            return r5
        L77:
            db.g r5 = (p079db.g) r5
            java.lang.String r4 = "person"
            kotlin.jvm.internal.l.g(r5, r4)
            int r4 = com.apple.android.music.social.fragments.SocialProfileRoomFragment.f50080c
            com.apple.android.music.social.fragments.SocialProfileRoomFragment r1 = (com.apple.android.music.social.fragments.SocialProfileRoomFragment) r1
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r4 = r1.t1()
            r4.toggleFollow(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L8c:
            G7.a$a r5 = (G7.a.C0056a) r5
            java.lang.String r4 = r5.f5071a
            com.google.gson.Gson r4 = new com.google.gson.Gson
            r4.<init>()
            java.lang.String r5 = r5.f5072b
            java.lang.Class<com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse> r0 = com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse.class
            java.lang.Object r4 = r4.fromJson(r5, r0)
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r4 = (com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse) r4
            java.lang.String r4 = r4.getCustomizedThankYouPageURL()
            if (r4 == 0) goto Lae
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r1
            com.apple.android.music.amplify.AmplifyLoadingViewModel r4 = r1.d1()
            r4.postRedeemCodeDetails()
        Lae:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lb1:
            com.apple.android.music.common.fragment.MusicContentFragment r1 = (com.apple.android.music.common.fragment.MusicContentFragment) r1
            java.lang.Integer r5 = (java.lang.Integer) r5
            kotlin.Unit r4 = com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1.c(r1, r5)
            return r4
        Lba:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lc9:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.util.HashMap<java.lang.String, java.lang.String> r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r1
            r1.onBackPressed()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Ld5:
            java.lang.String r1 = (java.lang.String) r1
            o5.a r5 = (p295o5.a) r5
            java.lang.String r4 = "_connection"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?"
            o5.c r4 = r5.J0(r4)
            r4.J(r0, r1)     // Catch: java.lang.Throwable -> Lf6
            r4.H0()     // Catch: java.lang.Throwable -> Lf6
            int r5 = D0.n.g(r5)     // Catch: java.lang.Throwable -> Lf6
            r4.close()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            return r4
        Lf6:
            r5 = move-exception
            r4.close()
            throw r5
        Lfb:
            O1.c r5 = (O1.c) r5
            java.lang.String r4 = "$this$offset"
            kotlin.jvm.internal.l.g(r5, r4)
            O.p r1 = (O.C1768p) r1
            float r4 = r1.e()
            int r4 = p347qi.a.b(r4)
            long r4 = (long) r4
            r0 = 32
            long r4 = r4 << r0
            r0 = 0
            long r0 = (long) r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r4 | r0
            O1.j r0 = new O1.j
            r0.<init>(r4)
            return r0
        L11f:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.booleanValue()
            com.apple.android.music.settings2.model.b$b r1 = (com.apple.android.music.settings2.model.b.AbstractC0601b) r1
            com.apple.android.music.settings2.model.b$b$e r1 = (com.apple.android.music.settings2.model.b.AbstractC0601b.e) r1
            oi.l<java.lang.Boolean, kotlin.Unit> r4 = r1.f49977f
            r4.invoke(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L130:
            O4.G r5 = (O4.G) r5
            java.lang.String r4 = "destination"
            kotlin.jvm.internal.l.g(r5, r4)
            R4.m r1 = (R4.m) r1
            java.util.LinkedHashMap r4 = r1.l
            R4.o r5 = r5.f14633b
            int r5 = r5.f16919e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r4 = r4.containsKey(r5)
            r4 = r4 ^ r0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }
}
