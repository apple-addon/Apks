package Ba;

/* JADX INFO: renamed from: Ba.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0966i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1135b;

    public /* synthetic */ C0966i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1134a = r2
            r0.f1135b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r3.f1135b
            int r3 = r3.f1134a
            switch(r3) {
                case 0: goto L92;
                case 1: goto L8b;
                case 2: goto L7b;
                case 3: goto L6b;
                case 4: goto L64;
                case 5: goto L46;
                case 6: goto L35;
                case 7: goto L28;
                case 8: goto L1c;
                case 9: goto L13;
                default: goto L9;
            }
        L9:
            int r3 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.f48385c
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment r2 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment) r2
            r2.dismissAlertDialog()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L13:
            m0.q r2 = (p251m0.q) r2
            l0.m1 r3 = r2.f64740a
            k0.b r3 = r3.d()
            return r3
        L1c:
            l0.b1 r2 = (p233l0.b1) r2
            m0.q r3 = r2.f63155U
            m0.L r0 = p251m0.L.Selection
            r3.w(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L28:
            java.lang.IllegalStateException r2 = (java.lang.IllegalStateException) r2
            java.lang.String r3 = r2.getMessage()
            java.lang.String r0 = "loadUserProfile() failed: "
            java.lang.String r3 = A.b.e(r0, r3)
            return r3
        L35:
            int r3 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            Yb.f.dismissModalBottomSheet$default(r2, r1, r0, r1)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r3 = r2.t1()
            r3.unblockProfile()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L46:
            int r3 = com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment.f49467e
            com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment r2 = (com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment) r2
            androidx.fragment.app.t r3 = r2.getActivity()
            boolean r0 = r3 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L55
            r1 = r3
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
        L55:
            if (r1 == 0) goto L61
            com.apple.android.music.utils.K0 r3 = new com.apple.android.music.utils.K0
            java.lang.String r0 = "korAgeVerificationUrl"
            r3.<init>(r0)
            r1.q0(r3)
        L61:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L64:
            com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r2 = (com.apple.android.music.data.emoji.db.EmojiDatabase_Impl) r2
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r3 = com.apple.android.music.data.emoji.db.EmojiDatabase_Impl.b(r2)
            return r3
        L6b:
            com.apple.android.music.common.views.Q r2 = (com.apple.android.music.common.views.Q) r2
            androidx.fragment.app.o r3 = r2.requireParentFragment()
            androidx.fragment.app.o r3 = r3.requireParentFragment()
            java.lang.String r0 = "requireParentFragment(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
        L7b:
            com.apple.android.music.common.views.b0 r3 = new com.apple.android.music.common.views.b0
            r0 = 2131361917(0x7f0a007d, float:1.83436E38)
            r3.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r2
            r2.onOptionsItemSelected(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L8b:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r2 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r2
            androidx.lifecycle.H r3 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.j(r2)
            return r3
        L92:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r3 = r2.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r3 = r3 ^ r0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.setValue(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
