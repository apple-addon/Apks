package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19214b;

    public /* synthetic */ J(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19213a = r2
            r0.f19214b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            r0 = 0
            r1 = 0
            java.lang.Object r2 = r9.f19214b
            int r9 = r9.f19213a
            switch(r9) {
                case 0: goto Le0;
                case 1: goto Lb3;
                case 2: goto L97;
                case 3: goto L78;
                case 4: goto L49;
                case 5: goto L3f;
                case 6: goto L1f;
                default: goto L9;
            }
        L9:
            V0.M r10 = (V0.M) r10
            I.C0$d r2 = (I.C0.d) r2
            z0.C0 r9 = r2.f6585h
            java.lang.Object r9 = r9.getValue()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            r10.r(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L1f:
            O1.l r10 = (O1.l) r10
            long r0 = r10.f14406a
            r9 = 32
            long r0 = r0 >> r9
            int r9 = (int) r0
            w0.M4 r2 = (p446w0.M4) r2
            z0.A0 r0 = r2.f78394k
            r0.f(r9)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r10.f14406a
            long r9 = r9 & r0
            int r9 = (int) r9
            z0.A0 r10 = r2.l
            r10.f(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L3f:
            m1.y0$a r10 = (m1.y0.a) r10
            m1.y0 r2 = (p252m1.y0) r2
            m1.y0.a.i(r10, r2, r1, r1)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L49:
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r9 = "moduleType"
            kotlin.jvm.internal.l.g(r10, r9)
            int r9 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            java.lang.String r9 = "KEY_SOCIAL_PROFILE_MODULE_TYPE"
            android.os.Bundle r5 = F9.g.d(r9, r10)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r9 = r2.t1()
            java.lang.String r9 = r9.getProfileId()
            java.lang.String r10 = "key_profile_id"
            r5.putString(r10, r9)
            O4.w r3 = E1.M.g(r2)
            r6 = 0
            r7 = 0
            r4 = 2131361943(0x7f0a0097, float:1.8343653E38)
            r8 = 12
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L78:
            java.lang.String r10 = (java.lang.String) r10
            int r9 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            java.lang.String r9 = "pin"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.settings2.fragment.SettingsFragment r2 = (com.apple.android.music.settings2.fragment.SettingsFragment) r2
            androidx.lifecycle.d0 r9 = r2.f49501c
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.settings2.model.PinViewModel r9 = (com.apple.android.music.settings2.model.PinViewModel) r9
            Ba.A r0 = new Ba.A
            r1 = 6
            r0.<init>(r2, r1)
            r9.onPinEntered(r10, r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L97:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r2 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment) r2
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r9 = r2.f49131g
            java.lang.System.identityHashCode(r9)
            java.lang.System.identityHashCode(r2)
            androidx.lifecycle.x r9 = E.a.g(r2)
            com.apple.android.music.settings.fragment.b r10 = new com.apple.android.music.settings.fragment.b
            r10.<init>(r2, r0)
            r1 = 3
            Nj.C1699g.c(r9, r0, r0, r10, r1)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lb3:
            com.apple.android.music.mediaapi.models.Album r10 = (com.apple.android.music.mediaapi.models.Album) r10
            int r9 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.String r9 = "album"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            o7.E r9 = r2.z1()
            android.os.Bundle r2 = r2.getArguments()
            r9.getClass()
            com.apple.android.music.model.CollectionItemView r10 = r10.toCollectionItemView(r2)
            F9.a r2 = p297o7.E.G0(r2)
            com.apple.android.music.common.activity.BaseActivity r9 = r9.K()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r9, r3)
            com.apple.android.music.player.L0.N(r10, r2, r9, r1, r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Le0:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel r2 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel) r2
            kotlin.Unit r9 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.b(r2, r9)
            return r9
    }
}
