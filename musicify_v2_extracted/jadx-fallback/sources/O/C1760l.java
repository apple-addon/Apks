package O;

/* JADX INFO: renamed from: O.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1760l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14077b;

    public /* synthetic */ C1760l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14076a = r2
            r0.f14077b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f14077b
            int r7 = r7.f14076a
            switch(r7) {
                case 0: goto L93;
                case 1: goto L8c;
                case 2: goto L83;
                case 3: goto L78;
                case 4: goto L71;
                case 5: goto L47;
                case 6: goto L2a;
                case 7: goto L1f;
                case 8: goto L18;
                case 9: goto Le;
                default: goto L7;
            }
        L7:
            com.apple.android.music.replayinapp.ReplayRoomFragment r0 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r0
            kotlin.Unit r7 = com.apple.android.music.replayinapp.ReplayRoomFragment.K1(r0)
            return r7
        Le:
            w0.p2 r0 = (p446w0.DialogC6473p2) r0
            oi.a<kotlin.Unit> r7 = r0.f79589d
            r7.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L18:
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = (com.apple.android.music.mediaapi.models.internals.Artwork) r0
            java.lang.String r7 = com.apple.android.music.mediaapi.models.internals.Artwork.a(r0)
            return r7
        L1f:
            int r7 = com.apple.android.music.profiles2.ArtistInfoFragment.f47881b
            com.apple.android.music.profiles2.ArtistInfoFragment r0 = (com.apple.android.music.profiles2.ArtistInfoFragment) r0
            r7 = 0
            com.apple.android.music.metrics.c.i(r0, r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2a:
            int r7 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r3)
            com.apple.android.music.profiles2.ArtistFragment r0 = (com.apple.android.music.profiles2.ArtistFragment) r0
            O4.w r1 = E1.M.g(r0)
            r4 = 0
            r5 = 0
            r2 = 2131362585(0x7f0a0319, float:1.8344955E38)
            r6 = 12
            M9.p.p(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L47:
            int r7 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r0 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r0
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r7 = r0.v1()
            Sa.w r1 = Sa.EnumC2148w.CHROMECAST_APP_ID
            r2 = 2132019261(0x7f14083d, float:1.9676852E38)
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            ja.B r2 = p202ja.B.f60375a
            ja.E0 r2 = p202ja.B.b()
            O2.e$a<java.lang.String> r3 = p202ja.B.f60378d
            java.lang.Object r0 = r2.d(r3, r0)
            java.lang.String r0 = (java.lang.String) r0
            r7.showSelectionDialog(r1, r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L71:
            com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r0
            com.apple.android.music.common.t0 r7 = com.apple.android.music.library2.LibraryMainContentEpoxyController.u(r0)
            return r7
        L78:
            p0.Z r0 = (p311p0.Z) r0
            long r0 = r0.a()
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            return r7
        L83:
            r7 = 1
            T0.o r0 = (T0.InterfaceC2347o) r0
            r0.x(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L8c:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r0
            zh.m r7 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.b(r0)
            return r7
        L93:
            O.p r0 = (O.C1768p) r0
            z0.C0 r7 = r0.l
            java.lang.Object r7 = r7.getValue()
            if (r7 != 0) goto Lc2
            z0.z0 r7 = r0.f14169j
            float r1 = r7.a()
            boolean r1 = java.lang.Float.isNaN(r1)
            z0.C0 r2 = r0.f14166g
            if (r1 != 0) goto Lbe
            O.Y r0 = r0.c()
            float r7 = r7.a()
            java.lang.Object r7 = r0.b(r7)
            if (r7 != 0) goto Lc2
            java.lang.Object r7 = r2.getValue()
            goto Lc2
        Lbe:
            java.lang.Object r7 = r2.getValue()
        Lc2:
            return r7
    }
}
