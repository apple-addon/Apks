package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4016b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4015a = r2
            r0.f4016b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 0
            r1 = 0
            r2 = -1
            java.lang.Object r3 = r11.f4016b
            int r11 = r11.f4015a
            switch(r11) {
                case 0: goto L17c;
                case 1: goto L16f;
                case 2: goto L159;
                case 3: goto L135;
                case 4: goto L128;
                case 5: goto L117;
                case 6: goto L10e;
                case 7: goto Le9;
                case 8: goto Lc7;
                case 9: goto Lbe;
                case 10: goto La2;
                case 11: goto L2b;
                case 12: goto L22;
                default: goto La;
            }
        La:
            U0.c r12 = (U0.c) r12
            m0.q r3 = (p251m0.q) r3
            z0.C0 r11 = r3.f64758t
            java.lang.Object r11 = r11.getValue()
            m0.L r11 = (p251m0.L) r11
            m0.L r12 = p251m0.L.Cursor
            if (r11 != r12) goto L1c
            m0.L r12 = p251m0.L.None
        L1c:
            r3.w(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L22:
            Nj.s r3 = (Nj.C1722s) r3
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r12 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult) r12
            kotlin.Unit r11 = com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.a(r3, r12)
            return r11
        L2b:
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
            int r11 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            ja.c r11 = p202ja.C5107c.f60731a
            r11.getClass()
            ja.E0 r11 = p202ja.C5107c.f()
            O2.e$a<java.lang.Integer> r0 = p202ja.C5107c.f60759v
            r11.h(r0, r12)
            com.apple.android.music.settings2.fragment.SettingsFragment r3 = (com.apple.android.music.settings2.fragment.SettingsFragment) r3
            O4.w r4 = E1.M.g(r3)
            r11 = 2132019522(0x7f140942, float:1.9677381E38)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r0 = "title"
            r5.<init>(r0, r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r0 = "default_value"
            r6.<init>(r0, r11)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r11 = "selected_value"
            r7.<init>(r11, r12)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r11 = "preference_key"
            java.lang.String r12 = "key_light_dark_theme"
            r8.<init>(r11, r12)
            com.apple.android.music.settings2.model.SettingsViewModel r11 = r3.t1()
            Sa.Q[] r11 = r11.getThemeOptions()
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r12 = "entries"
            r9.<init>(r12, r11)
            r11 = 2132019524(0x7f140944, float:1.9677385E38)
            java.lang.String r11 = r3.getString(r11)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r12 = "preference_description"
            r10.<init>(r12, r11)
            kotlin.Pair[] r11 = new kotlin.Pair[]{r5, r6, r7, r8, r9, r10}
            android.os.Bundle r6 = p352r2.c.a(r11)
            O4.L r7 = r3.f49502d
            r8 = 0
            r5 = 2131364285(0x7f0a09bd, float:1.8348403E38)
            r9 = 8
            M9.p.p(r4, r5, r6, r7, r8, r9)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        La2:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r3 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment) r3
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r11 = r3.f49131g
            java.lang.System.identityHashCode(r11)
            java.lang.System.identityHashCode(r3)
            androidx.lifecycle.x r11 = E.a.g(r3)
            com.apple.android.music.settings.fragment.b r12 = new com.apple.android.music.settings.fragment.b
            r12.<init>(r3, r1)
            r0 = 3
            Nj.C1699g.c(r11, r1, r1, r12, r0)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lbe:
            com.apple.android.music.listennow.ListenNowEpoxyController r3 = (com.apple.android.music.listennow.ListenNowEpoxyController) r3
            ai.u r12 = (p020ai.u) r12
            kotlin.Unit r11 = com.apple.android.music.listennow.ListenNowEpoxyController.l(r3, r12)
            return r11
        Lc7:
            w6.c r12 = (p452w6.c) r12
            int r11 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            if (r12 == 0) goto Lcf
            w6.c$a r1 = r12.f80338a
        Lcf:
            w6.c$a r11 = w6.c.a.REVISION_NUMBER_UPDATE
            if (r1 != r11) goto Le6
            boolean r11 = r12 instanceof p452w6.a
            if (r11 == 0) goto Le6
            w6.a r12 = (p452w6.a) r12
            long r1 = r12.f80334b
            long r11 = r12.f80335c
            int r11 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r11 <= 0) goto Le6
            com.apple.android.music.library3.LibraryComposeContentFragment r3 = (com.apple.android.music.library3.LibraryComposeContentFragment) r3
            r3.l(r0)
        Le6:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Le9:
            java.lang.String r12 = (java.lang.String) r12
            com.apple.android.music.common.views.EmojiKeyboard r3 = (com.apple.android.music.common.views.EmojiKeyboard) r3
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r11 = r3.d1()
            kotlin.jvm.internal.l.d(r12)
            r11.saveEmojiAsRecentlyUsed(r12)
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r0 = "emoji"
            r11.putString(r0, r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            java.lang.String r12 = "result_emojikeyboard"
            p221k8.V.d(r11, r3, r12)
            com.apple.android.music.utils.ExtensionsKt.w(r3)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L10e:
            com.apple.android.music.common.BaseActivityFragment r3 = (com.apple.android.music.common.BaseActivityFragment) r3
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            kotlin.Unit r11 = com.apple.android.music.common.BaseActivityFragment.m1(r3, r12)
            return r11
        L117:
            java.lang.String r12 = (java.lang.String) r12
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r11 = "newVal"
            kotlin.jvm.internal.l.g(r12, r11)
            oi.l r3 = (p308oi.l) r3
            r3.invoke(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L128:
            r9.h r12 = (p359r9.h) r12
            java.util.Objects.toString(r12)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment) r3
            com.apple.android.music.utils.ExtensionsKt.w(r3)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L135:
            W.r0 r3 = (W.r0) r3
            vi.m r11 = r3.f24568L
            java.lang.Object r11 = r11.invoke()
            W.L r11 = (W.L) r11
            int r1 = r11.getItemCount()
        L143:
            if (r0 >= r1) goto L154
            java.lang.Object r3 = r11.f(r0)
            boolean r3 = r3.equals(r12)
            if (r3 == 0) goto L151
            r2 = r0
            goto L154
        L151:
            int r0 = r0 + 1
            goto L143
        L154:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r2)
            return r11
        L159:
            yb.b r12 = (p496yb.b) r12
            java.lang.String r11 = "currentButton"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.account.DialogConnectorViewModel r3 = (com.apple.android.music.account.DialogConnectorViewModel) r3
            r3.continueStandardDialog(r12)
            Pj.c r11 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.M r11 = com.apple.android.music.utils.M.f51152a
            com.apple.android.music.utils.W.a(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L16f:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r11 = r12.booleanValue()
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel r3 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel) r3
            kotlin.Unit r11 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.a(r3, r11)
            return r11
        L17c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.LibraryAttributes) r12
            F7.x r3 = (F7.x) r3
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r11 = r3.f4027b
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r11.currentContainer()
            if (r11 == 0) goto L18b
            r11.setLibraryAttributes(r12)
        L18b:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
