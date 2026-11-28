package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12976b;

    public /* synthetic */ B(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f12975a = r2
            r0.f12976b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r9.f12976b
            int r9 = r9.f12975a
            switch(r9) {
                case 0: goto L174;
                case 1: goto L166;
                case 2: goto L15f;
                case 3: goto L158;
                case 4: goto L13f;
                case 5: goto L133;
                case 6: goto La3;
                case 7: goto L97;
                case 8: goto L90;
                case 9: goto L89;
                case 10: goto L82;
                case 11: goto L7b;
                case 12: goto L71;
                case 13: goto L5d;
                case 14: goto L23;
                case 15: goto L14;
                default: goto L9;
            }
        L9:
            z0.q0 r2 = (p506z0.InterfaceC6995q0) r2
            float r9 = r2.a()
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            return r9
        L14:
            U.L r2 = (U.L) r2
            U.w r9 = r2.j()
            int r9 = r9.k()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            return r9
        L23:
            z0.T r9 = p331q0.C5780q0.f69255a
            q0.I r2 = (p331q0.I) r2
            java.lang.Object r9 = p291o1.C5567i.a(r2, r9)
            q0.p0 r9 = (p331q0.C5778p0) r9
            if (r9 != 0) goto L39
            v0.a r9 = r2.f68967W
            if (r9 == 0) goto L36
            r2.s2(r9)
        L36:
            r2.f68967W = r1
            goto L5a
        L39:
            v0.a r9 = r2.f68967W
            if (r9 != 0) goto L5a
            q0.H r7 = new q0.H
            r7.<init>(r2)
            Sa.t r8 = new Sa.t
            r9 = 7
            r8.<init>(r2, r9)
            I.R0<java.lang.Float> r9 = p428v0.g.f77116a
            v0.a r3 = new v0.a
            Q.k r4 = r2.f68963Q
            boolean r5 = r2.f68964T
            float r6 = r2.f68965U
            r3.<init>(r4, r5, r6, r7, r8)
            r2.r2(r3)
            r2.f68967W = r3
        L5a:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L5d:
            int r9 = com.apple.android.music.profiles2.ArtistInfoFragment.f47881b
            com.apple.android.music.profiles2.ArtistInfoFragment r2 = (com.apple.android.music.profiles2.ArtistInfoFragment) r2
            boolean r9 = r2.isAdded()
            if (r9 == 0) goto L6e
            O4.w r9 = E1.M.g(r2)
            r9.f()
        L6e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L71:
            int r9 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            com.apple.android.music.profiles2.ArtistFragment r2 = (com.apple.android.music.profiles2.ArtistFragment) r2
            r2.reload()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L7b:
            l0.B r2 = (p233l0.B) r2
            android.view.inputmethod.CursorAnchorInfo r9 = r2.a()
            return r9
        L82:
            i0.h r2 = (p172i0.h) r2
            e0.c r9 = r2.Y()
            return r9
        L89:
            oi.a r2 = (p308oi.a) r2
            kotlin.Unit r9 = com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt.a(r2)
            return r9
        L90:
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r2 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl) r2
            com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.i(r2)
            return r9
        L97:
            com.apple.android.music.social.fragments.SocialEditProfileFragment r2 = (com.apple.android.music.social.fragments.SocialEditProfileFragment) r2
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r9 = r2.g1()
            r9.deleteProfile()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        La3:
            int r9 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            android.content.Context r9 = r2.getContext()
            r3 = 60
            if (r9 == 0) goto Lf8
            java.util.Calendar r4 = java.util.Calendar.getInstance()
            r5 = 13
            r4.add(r5, r3)
            long r4 = r4.getTimeInMillis()
            int r6 = r2.f49406k0
            int r6 = r6 + r0
            r2.f49406k0 = r6
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.model.notifications.BannerTargetLocation.Browse
            java.lang.String r0 = r0.getLocation()
            java.lang.String r2 = "{\"payloadType\":\"mercury:inapp\",\"payloadVersion\":1,\"payload\":{\"serialNumber\":\""
            java.lang.String r7 = "\",\"bundleId\":\"com.apple.Music\",\"commandType\":\"ADD\",\"bannerId\":\""
            java.lang.String r8 = "\",\"bannerSetId\":\"8952\",\"bannerTarget\":\""
            java.lang.StringBuilder r2 = A.e.d(r2, r6, r7, r6, r8)
            r2.append(r0)
            java.lang.String r0 = "\",\"payload\":{\"type\":\"PRIORITY\",\"notBefore\":\"0\",\"notAfter\":\""
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = "\",\"maxUsage\":2,\"priority\":2,\"template\":{\"parameters\":[{\"name\":\"compactText\",\"value\":\"radio 5262020 Co\"},{\"name\":\"text\",\"value\":\"Browse Banner "
            r2.append(r0)
            r2.append(r6)
            java.lang.String r0 = "\"},{\"name\":\"actionType\",\"value\":\"FINANCE\"},{\"name\":\"actionUrl\",\"value\":\"https://finance-app.itunes.apple.com/subscribe?itsct=test-reshmy&itscg=50200\"},{\"name\":\"style\",\"value\":\"DEFAULT\"},{\"name\":\"type\",\"value\":\"BANNER\"}]}}}}"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.apple.android.music.model.notifications.InappPayloadAps r0 = com.apple.android.music.utils.B0.o(r0)
            if (r0 == 0) goto Lf8
            com.apple.android.music.model.notifications.InappPayload r0 = r0.getPayload()
            goto Lf9
        Lf8:
            r0 = r1
        Lf9:
            if (r9 == 0) goto L130
            if (r0 == 0) goto L130
            com.apple.android.music.model.notifications.NotificationsDB r2 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r9)
            r2.handleInappNotification(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.apple.android.music.model.notifications.BannerTargetLocation r3 = com.apple.android.music.model.notifications.BannerTargetLocation.Browse
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2, r3}
            java.lang.String r2 = "Return to {2} tab to see the banner. Banner will expire {0} seconds from now, OR after being viewed {1} times."
            java.lang.String r0 = java.text.MessageFormat.format(r2, r0)
            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
            r2.<init>(r9)
            android.app.AlertDialog$Builder r9 = r2.setMessage(r0)
            r0 = 2132019111(0x7f1407a7, float:1.9676548E38)
            android.app.AlertDialog$Builder r9 = r9.setPositiveButton(r0, r1)
            r9.show()
        L130:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L133:
            com.apple.android.music.common.I r2 = (com.apple.android.music.common.I) r2
            androidx.fragment.app.o r9 = r2.requireParentFragment()
            java.lang.String r0 = "requireParentFragment(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            return r9
        L13f:
            androidx.room.j r2 = (androidx.room.C2976j) r2
            androidx.room.w r9 = r2.f33751a
            boolean r9 = r9.inCompatibilityMode$room_runtime_release()
            if (r9 == 0) goto L153
            androidx.room.w r9 = r2.f33751a
            boolean r9 = r9.isOpenInternal()
            if (r9 == 0) goto L152
            goto L153
        L152:
            r0 = 0
        L153:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
        L158:
            com.apple.android.music.settings2.model.SettingsViewModel r2 = (com.apple.android.music.settings2.model.SettingsViewModel) r2
            kotlin.Unit r9 = com.apple.android.music.settings2.model.SettingsViewModel.u(r2)
            return r9
        L15f:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r2 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r2
            zh.m r9 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.h(r2)
            return r9
        L166:
            int r9 = com.apple.android.music.newtab.NewTabFragment.f45643c
            com.apple.android.music.newtab.NewTabFragment r2 = (com.apple.android.music.newtab.NewTabFragment) r2
            com.apple.android.music.newtab.NewTabViewModel r9 = r2.t1()
            r9.reload()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L174:
            N5.C r2 = (N5.C) r2
            r2.getClass()
            androidx.work.impl.utils.d.a(r2)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
