package X8;

/* JADX INFO: renamed from: X8.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2735t implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26082b;

    public /* synthetic */ C2735t(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f26081a = r2
            r0.f26082b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r9.f26082b
            int r9 = r9.f26081a
            switch(r9) {
                case 0: goto Lb1;
                case 1: goto La6;
                case 2: goto L94;
                case 3: goto L8d;
                case 4: goto L64;
                case 5: goto L58;
                case 6: goto L11;
                default: goto L9;
            }
        L9:
            z9.h$a r2 = (z9.h.a) r2
            r2.dispose()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L11:
            vc.h r2 = (p439vc.h) r2
            androidx.fragment.app.G r9 = r2.getParentFragmentManager()
            boolean r9 = r9.Q()
            if (r9 == 0) goto L1e
            goto L55
        L1e:
            mc.J r9 = new mc.J
            r9.<init>()
            android.os.Bundle r3 = r2.getArguments()
            android.os.Bundle r4 = new android.os.Bundle
            if (r3 == 0) goto L2f
            r4.<init>(r3)
            goto L32
        L2f:
            r4.<init>()
        L32:
            r9.setArguments(r4)
            androidx.fragment.app.G r3 = r2.getParentFragmentManager()
            r3.getClass()
            androidx.fragment.app.a r4 = new androidx.fragment.app.a
            r4.<init>(r3)
            r4.l(r2)
            r3 = 2131362017(0x7f0a00e1, float:1.8343803E38)
            r4.d(r3, r9, r0, r1)
            java.lang.String r9 = r2.getTag()
            r4.c(r9)
            r9 = 0
            r4.h(r9)
        L55:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L58:
            float r9 = com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.f50041g
            android.net.Uri r9 = android.net.Uri.EMPTY
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment r2 = (com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment) r2
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.h1(r2, r0, r9, r1)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L64:
            int r9 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r9 = p202ja.a1.e()
            if (r9 == 0) goto L77
            boolean r9 = r9.getHasFamily()
            if (r9 != r1) goto L77
            r9 = 2131362764(0x7f0a03cc, float:1.8345318E38)
        L75:
            r4 = r9
            goto L7b
        L77:
            r9 = 2131362769(0x7f0a03d1, float:1.8345328E38)
            goto L75
        L7b:
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            O4.w r3 = E1.M.g(r2)
            O4.L r6 = r2.f49257b
            r7 = 0
            r5 = 0
            r8 = 10
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L8d:
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r2 = (com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment) r2
            androidx.lifecycle.e0$c r9 = com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.s1(r2)
            return r9
        L94:
            int r9 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.common.views.b0 r9 = new com.apple.android.music.common.views.b0
            r0 = 2131363899(0x7f0a083b, float:1.834762E38)
            r9.<init>(r0)
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            r2.onOptionsItemSelected(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        La6:
            p0.Z r2 = (p311p0.Z) r2
            long r0 = r2.a()
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            return r9
        Lb1:
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r2 = (com.apple.android.music.groupings.EditorialGroupingPageViewModel) r2
            androidx.lifecycle.MutableLiveData r9 = com.apple.android.music.groupings.EditorialGroupingPageViewModel.a(r2)
            return r9
    }
}
