package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2316b;

    public /* synthetic */ e0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2315a = r2
            r0.f2316b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = ""
            r3 = 0
            java.lang.Object r4 = r5.f2316b
            int r5 = r5.f2315a
            switch(r5) {
                case 0: goto L153;
                case 1: goto L141;
                case 2: goto L135;
                case 3: goto L12d;
                case 4: goto L115;
                case 5: goto Ldd;
                case 6: goto Lbf;
                case 7: goto Lb3;
                case 8: goto L65;
                case 9: goto L53;
                case 10: goto L2d;
                case 11: goto L25;
                case 12: goto L14;
                default: goto Lc;
            }
        Lc:
            oi.l r4 = (p308oi.l) r4
            r4.invoke(r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L14:
            int r5 = com.apple.android.music.radio3.RadioFragment.f48273c
            oa.f r5 = new oa.f
            I.Q r0 = new I.Q
            com.apple.android.music.radio3.RadioFragment r4 = (com.apple.android.music.radio3.RadioFragment) r4
            r1 = 13
            r0.<init>(r4, r1)
            r5.<init>(r0)
            return r5
        L25:
            com.apple.android.music.profiles2.ArtistInfoFragment r4 = (com.apple.android.music.profiles2.ArtistInfoFragment) r4
            com.apple.android.music.metrics.c.i(r4, r3)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L2d:
            int r5 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            com.apple.android.music.profiles2.ArtistFragment r4 = (com.apple.android.music.profiles2.ArtistFragment) r4
            android.content.Context r5 = r4.getContext()
            if (r5 != 0) goto L3a
            kotlin.Unit r5 = kotlin.Unit.f62964a
            goto L52
        L3a:
            java.lang.String r0 = r4.u1()
            if (r0 != 0) goto L43
            kotlin.Unit r5 = kotlin.Unit.f62964a
            goto L52
        L43:
            ai.t r1 = r4.f47872a
            java.lang.Object r1 = r1.getValue()
            k7.d r1 = (p220k7.d) r1
            k7.c r2 = p220k7.c.BUTTON
            r1.e(r5, r0, r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L52:
            return r5
        L53:
            l0.b1 r4 = (p233l0.b1) r4
            Nj.G r5 = r4.f2()
            l0.b1$b r0 = new l0.b1$b
            r0.<init>(r4, r3)
            r1 = 3
            Nj.C1699g.c(r5, r3, r3, r0, r1)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L65:
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r4 = (com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment) r4
            android.content.Context r5 = r4.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r2 = "GetGDPRDetailsLink"
            com.apple.android.music.metrics.b.v(r5, r0, r1, r2, r3)
            android.content.Intent r5 = new android.content.Intent
            android.content.Context r0 = r4.requireContext()
            java.lang.Class<com.apple.android.music.common.activity.StaticHtmlActivity> r1 = com.apple.android.music.common.activity.StaticHtmlActivity.class
            r5.<init>(r0, r1)
            r0 = 2132017154(0x7f140002, float:1.9672578E38)
            java.lang.String r0 = r4.getString(r0)
            r1 = 2132017157(0x7f140005, float:1.9672584E38)
            java.lang.String r1 = r4.getString(r1)
            r5.putExtra(r0, r1)
            java.lang.String r0 = "startEnterTransition"
            r1 = 2130771980(0x7f01000c, float:1.7147065E38)
            r5.putExtra(r0, r1)
            java.lang.String r0 = "startExitTransition"
            r1 = 2130771982(0x7f01000e, float:1.714707E38)
            r5.putExtra(r0, r1)
            java.lang.String r0 = "finishEnterTransition"
            r5.putExtra(r0, r1)
            java.lang.String r0 = "finishExitTransition"
            r1 = 2130771981(0x7f01000d, float:1.7147068E38)
            r5.putExtra(r0, r1)
            r4.startActivity(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lb3:
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            float r5 = com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.f50041g
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lbf:
            int r5 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r4 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r4
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r5 = r4.v1()
            Sa.H r0 = Sa.H.JINGLE_IP
            ja.B r1 = p202ja.B.f60375a
            ja.E0 r1 = p202ja.B.b()
            O2.e$a<java.lang.String> r3 = p202ja.B.f60386m
            java.lang.Object r1 = r1.d(r3, r2)
            java.lang.String r1 = (java.lang.String) r1
            r5.showTextInputDialog(r0, r1)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Ldd:
            int r5 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r4 = (com.apple.android.music.library3.LibraryComposeContentFragment) r4
            com.apple.android.music.library2.LibraryViewModel r5 = r4.getLibraryViewModel()
            r5.updatePullToRefreshState(r1)
            boolean r5 = r4.canLoadContent()
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto Lf6
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r2.f37779h
        Lf6:
            java.util.Objects.toString(r3)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r3 == r2) goto L103
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r3 != r2) goto L102
            goto L103
        L102:
            r1 = r0
        L103:
            if (r5 == 0) goto L10b
            if (r1 == 0) goto L10b
            r4.E1()
            goto L112
        L10b:
            com.apple.android.music.library2.LibraryViewModel r5 = r4.getLibraryViewModel()
            r5.updatePullToRefreshState(r0)
        L112:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L115:
            b0.T1 r4 = (p024b0.T1) r4
            if (r4 == 0) goto L128
            K.k1 r5 = new K.k1
            r5.<init>(r4, r1)
            java.lang.Object r5 = r5.invoke()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
        L128:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        L12d:
            oi.a r4 = (p308oi.a) r4
            r4.invoke()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L135:
            Q8.a r5 = new Q8.a
            P8.a r4 = (P8.a) r4
            g7.d r0 = r4.f15324a
            ee.j r1 = r4.f15325b
            r5.<init>(r0, r1)
            return r5
        L141:
            O.p r4 = (O.C1768p) r4
            O.Y r5 = r4.c()
            z0.M r0 = r4.f14168i
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r5, r0)
            return r1
        L153:
            U.L r4 = (U.L) r4
            U.w r5 = r4.j()
            O.D0 r5 = r5.a()
            return r5
    }
}
