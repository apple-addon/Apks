package F7;

/* JADX INFO: renamed from: F7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1131j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4003b;

    public /* synthetic */ C1131j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4002a = r2
            r0.f4003b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r8 = this;
            r0 = 1
            java.lang.Object r1 = r8.f4003b
            int r8 = r8.f4002a
            switch(r8) {
                case 0: goto Le5;
                case 1: goto Lc7;
                case 2: goto Lb1;
                case 3: goto La3;
                case 4: goto L7a;
                case 5: goto L6e;
                case 6: goto L67;
                case 7: goto L43;
                case 8: goto L29;
                case 9: goto L1c;
                default: goto L8;
            }
        L8:
            l0.b1 r1 = (p233l0.b1) r1
            Nj.J0 r8 = r1.f63171k0
            if (r8 == 0) goto L16
            p1.a1 r8 = r1.x2()
            r8.a()
            goto L19
        L16:
            r1.y2(r0)
        L19:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1c:
            java.lang.IllegalStateException r1 = (java.lang.IllegalStateException) r1
            java.lang.String r8 = r1.getMessage()
            java.lang.String r0 = "loadUserProfile() failed: "
            java.lang.String r8 = A.b.e(r0, r8)
            return r8
        L29:
            int r8 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFragment) r1
            r8 = 0
            Yb.f.dismissModalBottomSheet$default(r1, r8, r0, r8)
            O4.w r2 = E1.M.g(r1)
            r4 = 0
            r7 = 14
            r3 = 2131364359(0x7f0a0a07, float:1.8348553E38)
            r5 = 0
            r6 = 0
            M9.p.p(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L43:
            int r8 = com.apple.android.music.settings2.fragment.NotificationsSettingsFragment.f49458c
            android.content.Intent r8 = new android.content.Intent
            java.lang.String r0 = "android.settings.APP_NOTIFICATION_SETTINGS"
            r8.<init>(r0)
            com.apple.android.music.settings2.fragment.NotificationsSettingsFragment r1 = (com.apple.android.music.settings2.fragment.NotificationsSettingsFragment) r1
            android.content.Context r0 = r1.requireContext()
            java.lang.String r0 = r0.getPackageName()
            java.lang.String r2 = "android.provider.extra.APP_PACKAGE"
            android.content.Intent r8 = r8.putExtra(r2, r0)
            java.lang.String r0 = "putExtra(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            r1.startActivity(r8)     // Catch: android.content.ActivityNotFoundException -> L64
        L64:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L67:
            com.apple.android.music.listennow.ListenNowViewModel r1 = (com.apple.android.music.listennow.ListenNowViewModel) r1
            Ah.b r8 = com.apple.android.music.listennow.ListenNowViewModel.g(r1)
            return r8
        L6e:
            com.apple.android.music.library3.H r1 = (com.apple.android.music.library3.H) r1
            oi.a<kotlin.Unit> r8 = r1.f44345e
            if (r8 == 0) goto L77
            r8.invoke()
        L77:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L7a:
            int r8 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            r1.getClass()
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r8 = r8.a()
            boolean r8 = r8.isLoggedIn()
            if (r8 == 0) goto La0
            Qb.a r8 = Qb.a.f15781a
            r8.getClass()
            boolean r8 = Qb.a.j()
            if (r8 == 0) goto La0
            r1.removeErrorPage()
            r1.B0()
        La0:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La3:
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r8 = r1.A1()
            r8.resetErrorAfterDisplay()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lb1:
            O4.w r1 = (O4.C1812w) r1
            O4.w$c r8 = r1.f14739f
            boolean r2 = r1.f14740g
            if (r2 == 0) goto Lc0
            int r1 = r1.b()
            if (r1 <= r0) goto Lc0
            goto Lc1
        Lc0:
            r0 = 0
        Lc1:
            r8.f(r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lc7:
            K.M0 r1 = (K.M0) r1
            z0.C0 r8 = r1.f9498c0
            java.lang.Object r8 = r8.getValue()
            m1.A r8 = (p252m1.A) r8
            if (r8 == 0) goto Lda
            r0 = 0
            long r0 = r8.I(r0)
            goto Ldf
        Lda:
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        Ldf:
            U0.c r8 = new U0.c
            r8.<init>(r0)
            return r8
        Le5:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r1 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r1
            Qj.x0 r8 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g(r1)
            return r8
    }
}
