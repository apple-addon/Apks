package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f40842b;

    public /* synthetic */ Q(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40841a = r2
            r0.f40842b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r8) {
            r7 = this;
            r0 = 1
            int r1 = r7.f40841a
            switch(r1) {
                case 0: goto L190;
                default: goto L6;
            }
        L6:
            androidx.fragment.app.o r7 = r7.f40842b
            com.apple.android.music.profiles.GenericProfileFragment r7 = (com.apple.android.music.profiles.GenericProfileFragment) r7
            int r1 = com.apple.android.music.profiles.GenericProfileFragment.f47608y
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r7.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getData()
            if (r1 == 0) goto L18f
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L2d
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.isReady()
            if (r2 != 0) goto L2d
            androidx.fragment.app.t r7 = r7.getActivity()
            com.apple.android.music.common.r.u0(r7)
            goto L18f
        L2d:
            r7.showLoader(r0)
            boolean r2 = p202ja.C5107c.d()
            if (r2 != 0) goto L39
            r7.s1()
        L39:
            com.apple.android.music.profiles.GenericProfileViewModel r2 = r7.getVm()
            boolean r2 = r2.isEntityInFavorites()
            if (r2 == 0) goto L5e
            android.content.Context r8 = r8.getContext()
            java.lang.String r0 = "contextualAction"
            com.apple.android.music.metrics.b.S(r8, r1, r0)
            com.apple.android.music.profiles.GenericProfileViewModel r8 = r7.getVm()
            androidx.lifecycle.C r7 = r7.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            r8.setArtistInFavorites(r7, r1)
            goto L18f
        L5e:
            android.content.Context r8 = r8.getContext()
            java.lang.String r2 = "contextualAction"
            com.apple.android.music.metrics.b.A(r8, r1, r2)
            com.apple.android.music.profiles.GenericProfileViewModel r8 = r7.getVm()
            androidx.lifecycle.C r2 = r7.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r8.setArtistInFavorites(r2, r1)
            java.lang.Boolean r8 = p202ja.C5107c.f60732a0
            if (r8 == 0) goto L80
            boolean r8 = r8.booleanValue()
            goto La7
        L80:
            ja.c r8 = p202ja.C5107c.f60731a
            monitor-enter(r8)
            java.lang.Boolean r1 = p202ja.C5107c.f60732a0     // Catch: java.lang.Throwable -> L8e
            if (r1 == 0) goto L91
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r8)
            r8 = r1
            goto La7
        L8e:
            r7 = move-exception
            goto L18d
        L91:
            ja.E0 r1 = p202ja.C5107c.f()     // Catch: java.lang.Throwable -> L8e
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60706B     // Catch: java.lang.Throwable -> L8e
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r1 = r1.d(r2, r3)     // Catch: java.lang.Throwable -> L8e
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L8e
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L8e
            p202ja.C5107c.f60732a0 = r1     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r8)
            r8 = r2
        La7:
            if (r8 != 0) goto Lbc
            androidx.fragment.app.t r7 = r7.getActivity()
            boolean r8 = r7 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r8 == 0) goto Lb4
            com.apple.android.music.common.activity.BaseActivity r7 = (com.apple.android.music.common.activity.BaseActivity) r7
            goto Lb5
        Lb4:
            r7 = 0
        Lb5:
            if (r7 == 0) goto L18f
            r7.O0()
            goto L18f
        Lbc:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            p202ja.C5107c.f60732a0 = r8
            ja.c r1 = p202ja.C5107c.f60731a
            r1.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60706B
            r1.h(r2, r8)
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = com.apple.android.music.utils.C4185y0.a.a(r8)
            if (r1 == 0) goto Le8
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
            java.lang.String r1 = r1.getValue()
            boolean r1 = com.apple.android.music.utils.C4185y0.a.b(r8, r1)
            if (r1 == 0) goto Le8
            goto L18f
        Le8:
            boolean r1 = com.apple.android.music.utils.C4185y0.a.a(r8)
            if (r1 == 0) goto L107
            com.apple.android.music.model.AccountNotificationsStateResponse$PushNotificationType r1 = com.apple.android.music.model.AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS
            java.lang.String r1 = r1.getValue()
            boolean r1 = com.apple.android.music.utils.C4185y0.a.b(r8, r1)
            if (r1 != 0) goto L107
            androidx.fragment.app.t r8 = r7.getActivity()
            if (r8 == 0) goto L18f
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r8 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_ACCOUNT_SETTING_TURN_ON
            r7.z1(r8)
            goto L18f
        L107:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 32
            if (r1 <= r2) goto L10f
            r1 = r0
            goto L110
        L10f:
            r1 = 0
        L110:
            if (r1 == 0) goto L12c
            java.lang.String r1 = "android.permission.POST_NOTIFICATIONS"
            boolean r1 = r7.shouldShowRequestPermissionRationale(r1)
            if (r1 == 0) goto L12c
            boolean r1 = com.apple.android.music.utils.C4185y0.a.a(r8)
            if (r1 != 0) goto L12c
            androidx.fragment.app.t r8 = r7.getActivity()
            if (r8 == 0) goto L18f
            com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r8 = com.apple.android.music.pushnotifications.fragment.NotificationUpsellType.NOTIFICATION_UPSELL_RUNTIME_PERMISSION_REQUEST
            r7.z1(r8)
            goto L18f
        L12c:
            boolean r8 = com.apple.android.music.utils.C4185y0.a.a(r8)
            if (r8 != 0) goto L18f
            androidx.fragment.app.t r7 = r7.getActivity()
            if (r7 == 0) goto L18f
            android.content.res.Resources r8 = r7.getResources()
            r1 = 2132019260(0x7f14083c, float:1.967685E38)
            java.lang.String r8 = r8.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r8, r1)
            android.content.res.Resources r2 = r7.getResources()
            r3 = 2132019259(0x7f14083b, float:1.9676848E38)
            java.lang.String r2 = r2.getString(r3)
            kotlin.jvm.internal.l.f(r2, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.content.res.Resources r3 = r7.getResources()
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132017799(0x7f140287, float:1.9673887E38)
            java.lang.String r5 = r3.getString(r5)
            com.apple.android.music.player.H0 r6 = new com.apple.android.music.player.H0
            r6.<init>(r0)
            r4.<init>(r5, r6)
            r1.add(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132017798(0x7f140286, float:1.9673885E38)
            java.lang.String r3 = r3.getString(r5)
            com.apple.android.music.collection.mediaapi.fragment.O r5 = new com.apple.android.music.collection.mediaapi.fragment.O
            r5.<init>(r7, r0)
            r4.<init>(r3, r5)
            r1.add(r4)
            com.apple.android.music.common.activity.BaseActivity r7 = (com.apple.android.music.common.activity.BaseActivity) r7
            r7.n0(r8, r1, r2)
            goto L18f
        L18d:
            monitor-exit(r8)
            throw r7
        L18f:
            return
        L190:
            androidx.fragment.app.o r7 = r7.f40842b
            com.apple.android.music.common.actionsheet.S r7 = (com.apple.android.music.common.actionsheet.S) r7
            Ah.b r8 = r7.f40856a
            if (r8 == 0) goto L19b
            r8.e()
        L19b:
            Ah.b r8 = r7.f40856a
            if (r8 == 0) goto L1ac
            boolean r8 = r8.e()
            if (r8 != 0) goto L1ac
            Ah.b r8 = r7.f40856a
            if (r8 == 0) goto L1ac
            r8.dispose()
        L1ac:
            r7.f40862g = r0
            com.apple.android.music.utils.ExtensionsKt.w(r7)
            return
    }
}
