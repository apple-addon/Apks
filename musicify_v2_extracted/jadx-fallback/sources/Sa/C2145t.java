package Sa;

/* JADX INFO: renamed from: Sa.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2145t implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19313b;

    public /* synthetic */ C2145t(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19312a = r2
            r0.f19313b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            java.lang.Object r0 = r4.f19313b
            int r4 = r4.f19312a
            switch(r4) {
                case 0: goto Lc4;
                case 1: goto Lac;
                case 2: goto La4;
                case 3: goto L8e;
                case 4: goto L6e;
                case 5: goto L67;
                case 6: goto L53;
                case 7: goto L1d;
                case 8: goto L16;
                case 9: goto Le;
                default: goto L7;
            }
        L7:
            com.apple.android.music.replayinapp.ReplayRoomFragment r0 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r0
            kotlin.Unit r4 = com.apple.android.music.replayinapp.ReplayRoomFragment.F1(r0)
            return r4
        Le:
            v0.a r0 = (p428v0.a) r0
            p291o1.C5583s.a(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L16:
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = (com.apple.android.music.mediaapi.models.internals.Artwork) r0
            java.lang.String r4 = com.apple.android.music.mediaapi.models.internals.Artwork.b(r0)
            return r4
        L1d:
            z0.T r4 = p331q0.C5780q0.f69255a
            q0.I r0 = (p331q0.I) r0
            java.lang.Object r4 = p291o1.C5567i.a(r0, r4)
            q0.p0 r4 = (p331q0.C5778p0) r4
            z0.T r4 = p331q0.C5792x.f69329a
            java.lang.Object r4 = p291o1.C5567i.a(r0, r4)
            V0.y r4 = (V0.C2558y) r4
            long r1 = r4.f23313a
            z0.E1 r4 = p331q0.C5777p.f69253a
            java.lang.Object r4 = p291o1.C5567i.a(r0, r4)
            q0.o r4 = (p331q0.C5775o) r4
            boolean r4 = r4.d()
            if (r4 == 0) goto L50
            float r4 = F3.m.D(r1)
            double r0 = (double) r4
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L4d
            v0.b r4 = p331q0.C5780q0.f69257c
            goto L52
        L4d:
            v0.b r4 = p331q0.C5780q0.f69258d
            goto L52
        L50:
            v0.b r4 = p331q0.C5780q0.f69259e
        L52:
            return r4
        L53:
            int r4 = com.apple.android.music.profiles2.ArtistInfoFragment.f47881b
            com.apple.android.music.profiles2.ArtistInfoFragment r0 = (com.apple.android.music.profiles2.ArtistInfoFragment) r0
            boolean r4 = r0.isAdded()
            if (r4 == 0) goto L64
            O4.w r4 = E1.M.g(r0)
            r4.f()
        L64:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L67:
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0 = (com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator) r0
            com.apple.mediaservices.amskit.idms.IdMSBagService r4 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.a(r0)
            return r4
        L6e:
            int r4 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r0 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r0
            android.content.Context r4 = r0.getContext()
            if (r4 == 0) goto L8b
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r4.<init>(r1)
            java.lang.String r1 = "music://itunes.apple.com/sonosAuth?callbackUrl=sonos-2"
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r4.setData(r1)
            r0.startActivity(r4)
        L8b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L8e:
            int r4 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r4 = r0.getValue()
            com.apple.android.music.library.model.LibraryState r4 = (com.apple.android.music.library.model.LibraryState) r4
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            if (r4 != r0) goto L9e
            r4 = 1
            goto L9f
        L9e:
            r4 = 0
        L9f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        La4:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lac:
            int r4 = p033b9.Z.f35461c
            b9.Z r0 = (p033b9.Z) r0
            androidx.fragment.app.t r4 = r0.requireActivity()
            android.app.Application r4 = r4.getApplication()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.AppleMusicApplication"
            kotlin.jvm.internal.l.e(r4, r0)
            com.apple.android.music.AppleMusicApplication r4 = (com.apple.android.music.AppleMusicApplication) r4
            ja.E0 r4 = r4.e()
            return r4
        Lc4:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r0
            zh.m r4 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.a(r0)
            return r4
    }
}
