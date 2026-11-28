package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12994b;

    public /* synthetic */ S(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f12993a = r2
            r0.f12994b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r10.f12994b
            int r10 = r10.f12993a
            switch(r10) {
                case 0: goto Ld2;
                case 1: goto Lca;
                case 2: goto Lb7;
                case 3: goto Lad;
                case 4: goto La6;
                case 5: goto L96;
                case 6: goto L70;
                case 7: goto L46;
                case 8: goto L28;
                case 9: goto L21;
                case 10: goto L1a;
                case 11: goto L13;
                default: goto L9;
            }
        L9:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L13:
            android.net.Uri r2 = (android.net.Uri) r2
            java.lang.String r10 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.c(r2)
            return r10
        L1a:
            com.apple.mediaservices.amskit.webcontainers.IErrorView r2 = (com.apple.mediaservices.amskit.webcontainers.IErrorView) r2
            kotlin.Unit r10 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorViewKt.a(r2)
            return r10
        L21:
            oi.a r2 = (p308oi.a) r2
            kotlin.Unit r10 = com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.c(r2)
            return r10
        L28:
            com.apple.android.music.social.fragments.SocialPrivacyConsentFragment r2 = (com.apple.android.music.social.fragments.SocialPrivacyConsentFragment) r2
            android.content.Context r10 = r2.requireContext()
            java.lang.String r3 = "android.permission.READ_CONTACTS"
            int r10 = p235l2.a.a(r10, r3)
            if (r10 != 0) goto L3e
            com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r10 = r2.g1()
            r10.updateUserPrivacyPreference(r0, r0)
            goto L43
        L3e:
            h.c<java.lang.String> r10 = r2.f50052f
            r10.a(r3, r1)
        L43:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L46:
            int r10 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            z0.C0 r10 = r2.f49390c
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L6d
            com.apple.android.music.collection.mediaapi.fragment.g r10 = new com.apple.android.music.collection.mediaapi.fragment.g
            r0 = 4
            r10.<init>(r2, r0)
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$g r0 = new com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment$g
            r3 = 2
            r0.<init>(r3, r1)
            r1 = 2132018078(0x7f14039e, float:1.9674452E38)
            r3 = 2132018077(0x7f14039d, float:1.967445E38)
            r2.w1(r1, r3, r10, r0)
        L6d:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L70:
            int r10 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.navigation.deeplink.b r3 = new com.apple.android.music.navigation.deeplink.b
            com.apple.android.music.common.z r6 = com.apple.android.music.common.EnumC3570z.HOME
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            r5 = 0
            r8 = 0
            r4 = 2131361942(0x7f0a0096, float:1.834365E38)
            O4.L r7 = r2.f49257b
            r9 = 18
            r3.<init>(r4, r5, r6, r7, r8, r9)
            Pj.c r10 = M9.p.f12363f
            r10.e(r3)
            O4.w r10 = E1.M.g(r2)
            r0 = 2131361927(0x7f0a0087, float:1.834362E38)
            r10.e(r0, r1, r1, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L96:
            com.apple.android.music.common.views.b0 r10 = new com.apple.android.music.common.views.b0
            r0 = 2131361921(0x7f0a0081, float:1.8343608E38)
            r10.<init>(r0)
            com.apple.android.music.profiles.CuratorLabelFragment r2 = (com.apple.android.music.profiles.CuratorLabelFragment) r2
            r2.onOptionsItemSelected(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        La6:
            com.apple.android.music.listennow.ListenNowFragment r2 = (com.apple.android.music.listennow.ListenNowFragment) r2
            kotlin.Unit r10 = com.apple.android.music.listennow.ListenNowFragment.w1(r2)
            return r10
        Lad:
            int r10 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            r2.A1()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lb7:
            int r10 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            z0.C0 r10 = r2.f39679h
            r10.setValue(r1)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r10 = r2.y1()
            r10.reloadData()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lca:
            Yb.f r2 = (Yb.f) r2
            Yb.f.dismissModalBottomSheet$default(r2, r1, r0, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Ld2:
            U5.W r10 = new U5.W
            androidx.work.impl.WorkDatabase_Impl r2 = (androidx.work.impl.WorkDatabase_Impl) r2
            r10.<init>(r2)
            return r10
    }
}
