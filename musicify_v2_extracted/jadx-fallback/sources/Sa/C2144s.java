package Sa;

/* JADX INFO: renamed from: Sa.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2144s implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19311b;

    public /* synthetic */ C2144s(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19310a = r2
            r0.f19311b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            java.lang.Object r0 = r5.f19311b
            int r5 = r5.f19310a
            switch(r5) {
                case 0: goto Laf;
                case 1: goto L97;
                case 2: goto L8f;
                case 3: goto L4d;
                case 4: goto L46;
                case 5: goto L3f;
                case 6: goto L29;
                case 7: goto L12;
                default: goto L7;
            }
        L7:
            z0.q0 r0 = (p506z0.InterfaceC6995q0) r0
            float r5 = r0.a()
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            return r5
        L12:
            int r5 = com.apple.android.music.profiles2.ArtistInfoFragment.f47881b
            com.apple.android.music.profiles2.ArtistInfoFragment r0 = (com.apple.android.music.profiles2.ArtistInfoFragment) r0
            android.os.Bundle r5 = r0.getArguments()
            if (r5 == 0) goto L27
            java.lang.String r0 = "artist_info_data"
            java.lang.Class<la.U0> r1 = p242la.U0.class
            java.lang.Object r5 = p352r2.b.a(r5, r0, r1)
            la.U0 r5 = (p242la.U0) r5
            goto L28
        L27:
            r5 = 0
        L28:
            return r5
        L29:
            int r5 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            com.apple.android.music.collection.mediaapi.controller.b r5 = new com.apple.android.music.collection.mediaapi.controller.b
            com.apple.android.music.profiles2.ArtistFragment r0 = (com.apple.android.music.profiles2.ArtistFragment) r0
            android.content.Context r0 = r0.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2 = 0
            r5.<init>(r0, r2, r2, r1)
            return r5
        L3f:
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = (com.apple.mediaservices.amskit.network.HTTPResponse) r0
            com.apple.mediaservices.amskit.network.HTTPMetrics r5 = com.apple.mediaservices.amskit.network.HTTPResponse.h(r0)
            return r5
        L46:
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl) r0
            com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r5 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.c(r0)
            return r5
        L4d:
            int r5 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r0 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r0
            androidx.fragment.app.G r5 = r0.getChildFragmentManager()
            java.lang.String r1 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            boolean r5 = r5.Q()
            if (r5 != 0) goto L8c
            android.content.Context r5 = r0.getContext()
            if (r5 == 0) goto L8c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "needs_privacy_acceptance"
            r1.<init>(r2, r0)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "show_whats_new"
            r2.<init>(r3, r0)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "debug_ui_mode"
            r3.<init>(r4, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r2, r3}
            android.os.Bundle r0 = p352r2.c.a(r0)
            r1 = 4
            r2 = 2131364722(0x7f0a0b72, float:1.834929E38)
            M9.p.d(r5, r2, r0, r1)
        L8c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L8f:
            androidx.room.j r0 = (androidx.room.C2976j) r0
            r0.getClass()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L97:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "Generation loading message completed: "
            r5.<init>(r1)
            java.lang.String r0 = (java.lang.String) r0
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "PlaylistMetalShader"
            com.google.android.exoplayer2.util.Log.d(r0, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Laf:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r0
            zh.m r5 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.g(r0)
            return r5
    }
}
