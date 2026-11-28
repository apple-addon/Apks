package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19309b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19308a = r2
            r0.f19309b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            java.lang.Object r0 = r9.f19309b
            int r9 = r9.f19308a
            switch(r9) {
                case 0: goto La7;
                case 1: goto L9f;
                case 2: goto L97;
                case 3: goto L78;
                case 4: goto L6a;
                case 5: goto L63;
                case 6: goto L58;
                case 7: goto L51;
                case 8: goto L25;
                case 9: goto Le;
                default: goto L7;
            }
        L7:
            com.apple.android.music.replayinapp.ReplayRoomFragment r0 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r0
            kotlin.Unit r9 = com.apple.android.music.replayinapp.ReplayRoomFragment.I1(r0)
            return r9
        Le:
            U.L r0 = (U.L) r0
            U.w r9 = r0.j()
            long r0 = r9.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r9 = (int) r0
            float r9 = (float) r9
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            return r9
        L25:
            mc.a r0 = (p263mc.InterfaceC5482a) r0
            r0.getClass()
            boolean r9 = r0 instanceof p263mc.C5496o
            r1 = 0
            if (r9 == 0) goto L44
            mc.O r9 = p263mc.O.f65263a
            mc.o r0 = (p263mc.C5496o) r0
            java.lang.Integer r2 = r0.f65405h
            if (r2 == 0) goto L3c
            int r2 = r2.intValue()
            goto L3d
        L3c:
            r2 = r1
        L3d:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f65401d
            r3 = 4
            p263mc.O.k(r9, r0, r2, r1, r3)
            goto L4e
        L44:
            mc.O r9 = p263mc.O.f65263a
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.a()
            r2 = 6
            p263mc.O.k(r9, r0, r1, r1, r2)
        L4e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L51:
            com.apple.android.music.profiles2.ArtistFragment r0 = (com.apple.android.music.profiles2.ArtistFragment) r0
            com.apple.android.music.common.t0 r9 = com.apple.android.music.profiles2.ArtistFragment.t1(r0)
            return r9
        L58:
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = (com.apple.mediaservices.amskit.network.HTTPResponse) r0
            boolean r9 = com.apple.mediaservices.amskit.network.HTTPResponse.m(r0)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        L63:
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl) r0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.a(r0)
            return r9
        L6a:
            com.apple.android.music.social.fragments.SocialEditProfileFragment r0 = (com.apple.android.music.social.fragments.SocialEditProfileFragment) r0
            Sb.s1 r9 = r0.f50033f
            if (r9 == 0) goto L75
            r0 = 3
            r1 = 0
            Sb.InterfaceC2238m1.a(r9, r1, r0)
        L75:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L78:
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r1 = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r1.A1()
            r9.redo()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REDO
            java.lang.String r5 = r1.getMetricPageId()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r6 = 0
            r7 = 0
            r4 = 0
            r8 = 492(0x1ec, float:6.9E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L97:
            b0.m1 r0 = (p024b0.InterfaceC3024m1) r0
            r0.onCancel()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L9f:
            androidx.room.j r0 = (androidx.room.C2976j) r0
            r0.getClass()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        La7:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r0
            zh.m r9 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c(r0)
            return r9
    }
}
