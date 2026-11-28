package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12996b;

    public /* synthetic */ T(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f12995a = r2
            r0.f12996b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            java.lang.Object r3 = r4.f12996b
            int r4 = r4.f12995a
            switch(r4) {
                case 0: goto Lea;
                case 1: goto Le2;
                case 2: goto Ld3;
                case 3: goto Lb8;
                case 4: goto Lb1;
                case 5: goto La3;
                case 6: goto L8f;
                case 7: goto L71;
                case 8: goto L40;
                case 9: goto L34;
                case 10: goto L2d;
                case 11: goto L1b;
                default: goto La;
            }
        La:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "buildEndSwipeActions(): no swipe action for membership="
            r4.<init>(r0)
            D7.o r3 = (D7.o) r3
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            return r4
        L1b:
            l0.b1 r3 = (p233l0.b1) r3
            Nj.G r4 = r3.f2()
            l0.b1$c r0 = new l0.b1$c
            r0.<init>(r3, r2)
            r1 = 3
            Nj.C1699g.c(r4, r2, r2, r0, r1)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L2d:
            android.net.Uri r3 = (android.net.Uri) r3
            java.lang.String r4 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.f(r3)
            return r4
        L34:
            com.apple.android.music.social.fragments.SocialPrivacyConsentFragment r3 = (com.apple.android.music.social.fragments.SocialPrivacyConsentFragment) r3
            com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r4 = r3.g1()
            r4.updateUserPrivacyPreference(r1, r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L40:
            int r4 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r3 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r3
            androidx.fragment.app.t r4 = r3.getActivity()
            if (r4 != 0) goto L4b
            goto L6e
        L4b:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.apple.android.music.player.MediaPlaybackService> r1 = com.apple.android.music.player.MediaPlaybackService.class
            r0.<init>(r4, r1)
            java.lang.String r1 = "KILL_SERVICE"
            r0.setAction(r1)
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            r1 = 100
            r3 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = android.app.PendingIntent.getService(r4, r1, r0, r3)
            r4.setMediaController(r2)
            r0.send()     // Catch: java.lang.Throwable -> L6a
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L6a
            goto L6e
        L6a:
            r4 = move-exception
            p020ai.r.a(r4)
        L6e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L71:
            int r4 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            r4 = 2132017456(0x7f140130, float:1.967319E38)
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r3 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r3
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.String r0 = "commerce-ui-urls"
            java.lang.String r1 = "purchase-history"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            com.google.android.gms.internal.measurement.C4609h0.h(r3, r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L8f:
            int r4 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
            com.apple.android.music.profiles.CuratorLabelFragment r3 = (com.apple.android.music.profiles.CuratorLabelFragment) r3
            com.apple.android.music.profiles.GenericProfileViewModel r4 = r3.t1()
            androidx.lifecycle.MutableLiveData r4 = r4.getInvalidateMenuOptions()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r4.postValue(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        La3:
            com.apple.android.music.common.activity.PlayerActivity$k r3 = (com.apple.android.music.common.activity.PlayerActivity.k) r3
            com.apple.android.music.common.activity.PlayerActivity r4 = r3.f41281a
            boolean[] r2 = new boolean[r0]
            r2[r1] = r0
            r4.c1(r2)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lb1:
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment) r3
            androidx.lifecycle.e0$c r4 = com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.s1(r3)
            return r4
        Lb8:
            U.L r3 = (U.L) r3
            U.w r4 = r3.j()
            java.util.List r4 = r4.h()
            java.lang.Object r4 = p042bi.v.m0(r4)
            U.l r4 = (U.InterfaceC2412l) r4
            if (r4 == 0) goto Lce
            int r1 = r4.getIndex()
        Lce:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            return r4
        Ld3:
            db.b r3 = (p079db.b) r3
            java.util.List<db.a> r4 = r3.f56694e
            java.util.Collection r4 = (java.util.Collection) r4
            M0.q r0 = new M0.q
            r0.<init>()
            r0.addAll(r4)
            return r0
        Le2:
            Yb.f r3 = (Yb.f) r3
            Yb.f.dismissModalBottomSheet$default(r3, r2, r0, r2)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lea:
            U5.q r4 = new U5.q
            androidx.work.impl.WorkDatabase_Impl r3 = (androidx.work.impl.WorkDatabase_Impl) r3
            r4.<init>(r3)
            return r4
    }
}
