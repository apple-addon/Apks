package Sa;

/* JADX INFO: renamed from: Sa.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2142p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19304b;

    public /* synthetic */ C2142p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19303a = r2
            r0.f19304b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r4.f19304b
            int r4 = r4.f19303a
            switch(r4) {
                case 0: goto Ldb;
                case 1: goto Lb7;
                case 2: goto Lab;
                case 3: goto L9c;
                case 4: goto L7b;
                case 5: goto L73;
                case 6: goto L67;
                case 7: goto L60;
                case 8: goto L55;
                case 9: goto L49;
                case 10: goto L1d;
                case 11: goto L10;
                default: goto L9;
            }
        L9:
            com.apple.android.music.replayinapp.ReplayRoomFragment r2 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r2
            kotlin.Unit r4 = com.apple.android.music.replayinapp.ReplayRoomFragment.A1(r2)
            return r4
        L10:
            w0.y1 r4 = new w0.y1
            r4.<init>(r1)
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1d:
            t7.e r2 = (p397t7.e) r2
            float r4 = r2.a()
            r3 = 0
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 <= 0) goto L44
            z0.M r4 = r2.f76120e
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r3 = r2.a()
            t7.a r2 = r2.f76121f
            float r2 = r2.a()
            float r2 = r2 * r3
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L44
            r0 = r1
        L44:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
        L49:
            int r4 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.String r4 = "concertsBadge"
            com.apple.android.music.profiles2.ArtistFragment r2 = (com.apple.android.music.profiles2.ArtistFragment) r2
            r2.z1(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L55:
            com.apple.mediaservices.amskit.network.HTTPResponse r2 = (com.apple.mediaservices.amskit.network.HTTPResponse) r2
            boolean r4 = com.apple.mediaservices.amskit.network.HTTPResponse.n(r2)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L60:
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r2 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl) r2
            com.apple.mediaservices.amsfacade.internal.AccountManager r4 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.k(r2)
            return r4
        L67:
            com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment r2 = (com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment) r2
            O4.w r4 = E1.M.g(r2)
            r4.f()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L73:
            com.apple.android.music.social.fragments.SocialEditProfileFragment r2 = (com.apple.android.music.social.fragments.SocialEditProfileFragment) r2
            r2.dismiss()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L7b:
            int r4 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            android.content.Context r4 = r2.getContext()
            if (r4 == 0) goto L99
            android.content.Context r4 = r4.getApplicationContext()
            Nj.k0 r0 = Nj.C1708k0.f13636a
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Oa.a r2 = new Oa.a
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
        L99:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L9c:
            int r4 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.G r2 = (com.apple.android.music.library3.G) r2
            int r4 = r2.f44339d
            float r4 = (float) r4
            r0 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 / r0
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            return r4
        Lab:
            int r4 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lb7:
            Wb.A r2 = (Wb.A) r2
            z0.M r4 = r2.f24852i
            java.lang.Object r4 = r4.getValue()
            Wb.C r4 = (Wb.C) r4
            if (r4 == 0) goto Ld6
            float r3 = r2.d()
            int r4 = r2.a(r4)
            float r4 = (float) r4
            float r2 = r2.e()
            float r2 = r2 * r4
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 <= 0) goto Ld6
            r0 = r1
        Ld6:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
        Ldb:
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r2 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel) r2
            kotlin.Unit r4 = com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a(r2)
            return r4
    }
}
