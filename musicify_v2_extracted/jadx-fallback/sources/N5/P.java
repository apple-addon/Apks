package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12990b;

    public /* synthetic */ P(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f12989a = r2
            r0.f12990b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            java.lang.Object r0 = r3.f12990b
            int r3 = r3.f12989a
            switch(r3) {
                case 0: goto L99;
                case 1: goto L8d;
                case 2: goto L83;
                case 3: goto L76;
                case 4: goto L6a;
                case 5: goto L58;
                case 6: goto L4e;
                case 7: goto L32;
                case 8: goto L24;
                case 9: goto L18;
                case 10: goto L11;
                default: goto L7;
            }
        L7:
            com.apple.android.music.radio3.LiveRadioShowViewModel$a r3 = new com.apple.android.music.radio3.LiveRadioShowViewModel$a
            com.apple.android.music.radio3.RadioScheduleFragment r0 = (com.apple.android.music.radio3.RadioScheduleFragment) r0
            java.lang.String r0 = r0.f48282a
            r3.<init>(r0)
            return r3
        L11:
            java.lang.Exception r0 = (java.lang.Exception) r0
            java.lang.String r3 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.e(r0)
            return r3
        L18:
            com.apple.android.music.ui.modal.b1 r0 = (com.apple.android.music.ui.modal.b1) r0
            oi.a<kotlin.Unit> r3 = r0.f50856e
            if (r3 == 0) goto L21
            r3.invoke()
        L21:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L24:
            float r3 = com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.f50041g
            android.net.Uri r3 = android.net.Uri.EMPTY
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment r0 = (com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment) r0
            r1 = 0
            r2 = 1
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.h1(r0, r1, r3, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L32:
            int r3 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            r3 = 2132017435(0x7f14011b, float:1.9673148E38)
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r0 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r0
            java.lang.String r3 = r0.getString(r3)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            java.lang.String r1 = "edit-country"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            com.google.android.gms.internal.measurement.C4609h0.h(r0, r3, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L4e:
            com.apple.android.music.model.notifications.BannerTargetLocation r3 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            com.apple.android.music.listennow.ListenNowFragment$d r3 = new com.apple.android.music.listennow.ListenNowFragment$d
            com.apple.android.music.listennow.ListenNowFragment r0 = (com.apple.android.music.listennow.ListenNowFragment) r0
            r3.<init>(r0)
            return r3
        L58:
            int r3 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.common.views.b0 r3 = new com.apple.android.music.common.views.b0
            r1 = 2131363899(0x7f0a083b, float:1.834762E38)
            r3.<init>(r1)
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = (com.apple.android.music.library3.LibraryComposeContentFragment) r0
            r0.onOptionsItemSelected(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L6a:
            java.util.HashMap<java.lang.String, java.lang.String> r3 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L76:
            db.b r0 = (p079db.b) r0
            boolean r3 = r0.f56695f
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            z0.C0 r3 = C4.f.h(r3)
            return r3
        L83:
            int r3 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r0 = (com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment) r0
            r0.finish()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L8d:
            W.A r0 = (W.A) r0
            W.A$b r3 = r0.f24352j
            if (r3 == 0) goto L96
            p291o1.C5583s.a(r3)
        L96:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L99:
            U5.S r3 = new U5.S
            androidx.work.impl.WorkDatabase_Impl r0 = (androidx.work.impl.WorkDatabase_Impl) r0
            r3.<init>(r0)
            return r3
    }
}
