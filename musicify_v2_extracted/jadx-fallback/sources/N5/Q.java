package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12992b;

    public /* synthetic */ Q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f12991a = r2
            r0.f12992b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r9.f12992b
            int r9 = r9.f12991a
            switch(r9) {
                case 0: goto Lb6;
                case 1: goto L9a;
                case 2: goto L91;
                case 3: goto L80;
                case 4: goto L76;
                case 5: goto L6e;
                case 6: goto L3e;
                case 7: goto L37;
                case 8: goto L27;
                case 9: goto L13;
                default: goto L9;
            }
        L9:
            int r9 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.replayinapp.ReplayInAppFragment r2 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r2
            r2.dismissAlertDialog()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L13:
            float r9 = p466x0.G0.f82516f
            float r0 = p466x0.G0.f82517g
            x0.G0$b r2 = (x0.G0.b) r2
            float r1 = r2.invoke()
            float r9 = O1.q.m(r9, r0, r1)
            O1.f r0 = new O1.f
            r0.<init>(r9)
            return r0
        L27:
            android.content.Context r2 = (android.content.Context) r2
            java.lang.String r9 = W4.f.a(r2)
            android.content.SharedPreferences r9 = r2.getSharedPreferences(r9, r1)
            java.lang.String r0 = "getDefaultSharedPreferences(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            return r9
        L37:
            android.net.Uri r2 = (android.net.Uri) r2
            java.lang.String r9 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.a(r2)
            return r9
        L3e:
            int r9 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            androidx.fragment.app.t r9 = r2.getActivity()
            boolean r0 = r9 instanceof com.apple.android.music.common.activity.BaseActivity
            r1 = 0
            if (r0 == 0) goto L4e
            com.apple.android.music.common.activity.BaseActivity r9 = (com.apple.android.music.common.activity.BaseActivity) r9
            goto L4f
        L4e:
            r9 = r1
        L4f:
            if (r9 == 0) goto L6b
            boolean r0 = com.apple.android.music.utils.C4153i.v(r9)
            if (r0 == 0) goto L68
            O4.w r3 = E1.M.g(r2)
            O4.L r6 = r2.f49257b
            r7 = 0
            r4 = 2131361993(0x7f0a00c9, float:1.8343754E38)
            r5 = 0
            r8 = 10
            M9.p.p(r3, r4, r5, r6, r7, r8)
            goto L6b
        L68:
            Nj.K.k(r9, r1)
        L6b:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L6e:
            com.apple.android.music.profiles.CuratorLabelFragment r2 = (com.apple.android.music.profiles.CuratorLabelFragment) r2
            r2.reload()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L76:
            com.apple.android.music.model.notifications.BannerTargetLocation r9 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            com.apple.android.music.listennow.ListenNowFragment$c r9 = new com.apple.android.music.listennow.ListenNowFragment$c
            com.apple.android.music.listennow.ListenNowFragment r2 = (com.apple.android.music.listennow.ListenNowFragment) r2
            r9.<init>(r2)
            return r9
        L80:
            int r9 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            r2.scrollToTop()
            com.apple.android.music.library2.LibraryViewModel r9 = r2.getLibraryViewModel()
            r9.notifyModeChanged(r1, r1, r1, r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L91:
            Vb.s r2 = (Vb.C2590s) r2
            float r9 = r2.f24052a
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            return r9
        L9a:
            K.p1 r2 = (K.p1) r2
            z0.A0 r9 = r2.f9763e
            int r9 = r9.p()
            if (r9 <= 0) goto Lb0
            z0.A0 r9 = r2.f9763e
            int r9 = r9.p()
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r9 == r2) goto Lb0
            goto Lb1
        Lb0:
            r0 = r1
        Lb1:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
        Lb6:
            U5.f r9 = new U5.f
            androidx.work.impl.WorkDatabase_Impl r2 = (androidx.work.impl.WorkDatabase_Impl) r2
            r9.<init>(r2)
            return r9
    }
}
