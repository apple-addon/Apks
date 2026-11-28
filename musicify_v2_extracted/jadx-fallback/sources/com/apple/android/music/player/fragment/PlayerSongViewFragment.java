package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;", "Lcom/apple/android/music/player/fragment/m;", "Lha/e;", "<init>", "()V", "b", "PlayerListener", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerSongViewFragment extends com.apple.android.music.player.fragment.AbstractC3918m implements p161ha.e {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final java.lang.String f46687t0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.PlayerSongViewFragment.PlayerListener f46688Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.PlayerSongViewFragment.b f46689a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p338q8.AbstractC5995la f46690b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public com.apple.android.music.player.E0 f46691c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f46692d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f46693e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public android.util.Size f46694f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public android.graphics.Matrix f46695g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f46696h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f46697i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f46698j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public android.view.View[] f46699k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.PlayerSongViewFragment.c f46700l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f46701m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f46702n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public p338q8.Z4 f46703o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 f46704p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public android.animation.Animator f46705q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public com.apple.android.music.common.views.EmojiKeyboard f46706r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final J4.S f46707s0;

    /* JADX INFO: compiled from: MusicApp */
    public final class PlayerListener implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46708a;

        public PlayerListener(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f46708a = r1
                return
        }

        public final void i(float r7, int r8, int r9) {
                r6 = this;
                java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
                com.apple.android.music.player.fragment.PlayerSongViewFragment r6 = r6.f46708a
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r6.Q1()
                float r0 = r0.getPlayerAspectRatio()
                com.apple.android.music.model.BaseContentItem r1 = r6.f46818c
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r2 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r2}
                java.lang.String r1 = com.apple.android.music.player.g1.d(r1, r0, r2)
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L1e
                r1 = r3
                goto L1f
            L1e:
                r1 = r2
            L1f:
                com.apple.android.music.model.BaseContentItem r4 = r6.f46818c
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r5 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r5 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r5}
                java.lang.String r0 = com.apple.android.music.player.g1.d(r4, r0, r5)
                if (r0 == 0) goto L2f
                r0 = r3
                goto L30
            L2f:
                r0 = r2
            L30:
                com.apple.android.music.model.BaseContentItem r4 = r6.f46818c
                if (r4 == 0) goto L39
                if (r1 == 0) goto L39
                if (r0 != 0) goto L39
                r2 = r3
            L39:
                if (r8 <= 0) goto L3d
                if (r9 > 0) goto L3f
            L3d:
                if (r2 != 0) goto L42
            L3f:
                r6.M1(r7, r8, r9)
            L42:
                return
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F r11, z3.F.b r12) {
                r10 = this;
                java.lang.String r0 = "player"
                kotlin.jvm.internal.l.g(r11, r0)
                r0 = 4
                r1 = 5
                int[] r2 = new int[]{r0, r1}
                z3.q r12 = r12.f86462a
                boolean r2 = r12.a(r2)
                com.apple.android.music.player.fragment.PlayerSongViewFragment r3 = r10.f46708a
                r4 = 0
                if (r2 == 0) goto Lda
                int r2 = r11.getPlaybackState()
                boolean r5 = r11.getPlayWhenReady()
                int r2 = com.apple.android.music.player.f1.b(r2, r5)
                com.apple.android.music.player.Y0 r5 = r3.f46817b
                r5.f46307d = r2
                r6 = 326(0x146, float:4.57E-43)
                r5.notifyPropertyChanged(r6)
                r3.K1()
                com.apple.android.music.player.e1 r5 = r3.f46816a
                com.apple.android.music.player.Y0 r6 = r3.f46817b
                r5.f46401V = r6
                q8.la r5 = r3.f46690b0
                r7 = 0
                if (r5 == 0) goto Ld4
                r5.r0(r6)
                if (r2 == 0) goto L42
                r5 = 1
                if (r2 == r5) goto L42
                goto L4c
            L42:
                android.os.Handler r2 = r3.f46813V
                r5 = 2131363708(0x7f0a077c, float:1.8347232E38)
                r8 = 100
                r2.sendEmptyMessageDelayed(r5, r8)
            L4c:
                z3.W r2 = r11.O()
                java.lang.String r5 = "getVideoSize(...)"
                kotlin.jvm.internal.l.f(r2, r5)
                int r5 = r2.f86692a
                int r6 = r2.f86693b
                float r2 = r2.f86694c
                r10.i(r2, r5, r6)
                J4.x r10 = r3.getMediaBrowser()
                r2 = 270(0x10e, float:3.78E-43)
                if (r10 == 0) goto L85
                android.os.Bundle r10 = r10.g()
                java.lang.String r5 = "getSessionExtras(...)"
                kotlin.jvm.internal.l.f(r10, r5)
                com.apple.android.music.player.Y0 r5 = r3.f46817b
                java.lang.String r6 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
                boolean r6 = r10.getBoolean(r6, r4)
                r5.k(r6)
                com.apple.android.music.player.Y0 r5 = r3.f46817b
                java.lang.String r6 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_SET_RADIO_LIKE_STATE"
                r10.getBoolean(r6, r4)
                r5.notifyPropertyChanged(r2)
                goto Lc3
            L85:
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                r10.k(r4)
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                r10.notifyPropertyChanged(r2)
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                r2 = -1
                r10.f46297T = r2
                r5 = 30
                r10.notifyPropertyChanged(r5)
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                r10.f46298U = r2
                r5 = 31
                r10.notifyPropertyChanged(r5)
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                r10.f46299V = r7
                r5 = 81
                r10.notifyPropertyChanged(r5)
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                r10.f46300W = r2
                r2 = 33
                r10.notifyPropertyChanged(r2)
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                com.apple.android.music.model.AudioCapability r2 = com.apple.android.music.model.AudioCapability.Undefined
                int r2 = r2.getValue()
                r10.f46301X = r2
                r2 = 32
                r10.notifyPropertyChanged(r2)
            Lc3:
                androidx.fragment.app.o r10 = r3.getParentFragment()
                boolean r2 = r10 instanceof com.apple.android.music.player.fragment.PlayerMainFragment
                if (r2 == 0) goto Lce
                r7 = r10
                com.apple.android.music.player.fragment.PlayerMainFragment r7 = (com.apple.android.music.player.fragment.PlayerMainFragment) r7
            Lce:
                if (r7 == 0) goto Lda
                r7.o1()
                goto Lda
            Ld4:
                java.lang.String r10 = "songViewBinding"
                kotlin.jvm.internal.l.m(r10)
                throw r7
            Lda:
                int[] r10 = new int[]{r0, r1, r4}
                boolean r10 = r12.a(r10)
                if (r10 == 0) goto Le9
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                com.apple.android.music.player.f1.j(r11, r10)
            Le9:
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r27) {
                r26 = this;
                r0 = r26
                r1 = r27
                r3 = 0
                r4 = 1
                java.lang.String r5 = "mediaMetadata"
                kotlin.jvm.internal.l.g(r1, r5)
                java.lang.String r5 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
                com.apple.android.music.player.fragment.PlayerSongViewFragment r8 = r0.f46708a
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r5 = r8.Q1()
                float r5 = r5.getPlayerAspectRatio()
                J4.x r6 = r8.getMediaBrowser()
                if (r6 == 0) goto L2e
                android.os.Bundle r6 = r6.g()
                if (r6 == 0) goto L2e
                com.apple.android.music.player.Y0 r7 = r8.f46817b
                java.lang.String r9 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
                boolean r6 = r6.getBoolean(r9, r3)
                r7.k(r6)
            L2e:
                r6 = 0
                int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                if (r7 <= 0) goto L68b
                com.apple.android.music.model.PlaybackItem r0 = com.apple.android.music.player.P.b(r1)
                com.apple.android.music.model.BaseContentItem r7 = r8.f46818c
                boolean r7 = com.apple.android.music.player.f1.h(r0, r7)
                if (r7 != 0) goto L47
                com.apple.android.music.model.BaseContentItem r7 = r8.f46818c
                boolean r0 = com.apple.android.music.player.g1.f(r0, r5, r7)
                if (r0 == 0) goto L68a
            L47:
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r8.Q1()
                android.util.Size r0 = r0.getPlayerSize()
                com.apple.android.music.model.BaseContentItem r5 = com.apple.android.music.player.P.a(r1)
                int r12 = r0.getWidth()
                int r0 = r0.getHeight()
                androidx.fragment.app.t r7 = r8.getActivity()
                if (r7 == 0) goto L68a
                boolean r7 = r7.isDestroyed()
                if (r7 != 0) goto L68a
                com.apple.android.music.player.Y0 r7 = r8.f46817b
                java.lang.Long r9 = r1.f87176h
                if (r9 == 0) goto L77
                long r9 = r9.longValue()
                r11 = 1000(0x3e8, float:1.401E-42)
                long r13 = (long) r11
                long r9 = r9 / r13
                int r9 = (int) r9
                goto L78
            L77:
                r9 = r3
            L78:
                r7.f46306c = r9
                r9 = 122(0x7a, float:1.71E-43)
                r7.notifyPropertyChanged(r9)
                r9 = 448(0x1c0, float:6.28E-43)
                r7.notifyPropertyChanged(r9)
                r9 = 123(0x7b, float:1.72E-43)
                r7.notifyPropertyChanged(r9)
                r9 = 449(0x1c1, float:6.29E-43)
                r7.notifyPropertyChanged(r9)
                com.apple.android.music.player.Y0 r7 = r8.f46817b
                android.os.Bundle r13 = r1.f87167J
                if (r13 == 0) goto L9b
                java.lang.String r9 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"
                boolean r9 = r13.getBoolean(r9)
                goto L9c
            L9b:
                r9 = r3
            L9c:
                r7.f46295M = r9
                com.apple.android.music.model.BaseContentItem r7 = com.apple.android.music.player.P.a(r1)
                r8.f46692d0 = r7
                float r14 = (float) r12
                float r0 = (float) r0
                float r10 = r14 / r0
                com.apple.android.music.model.BaseContentItem r0 = r8.f46818c
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r15 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r7 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r15}
                java.lang.String r0 = com.apple.android.music.player.g1.d(r0, r10, r7)
                com.apple.android.music.model.BaseContentItem r7 = r8.f46818c
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r9 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r11 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r9}
                java.lang.String r7 = com.apple.android.music.player.g1.d(r7, r10, r11)
                com.apple.android.music.model.BaseContentItem r11 = r8.f46818c
                r16 = 2
                J4.S r2 = r8.f46707s0
                com.apple.android.music.model.PlaybackItem r1 = com.apple.android.music.player.f1.d(r1, r11, r2)
                com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1
                r8.f46818c = r1
                com.apple.android.music.player.e1 r1 = r8.f46816a
                if (r1 == 0) goto Le2
                com.apple.android.music.model.BaseContentItem r2 = r8.f46692d0
                if (r13 == 0) goto Lde
                java.lang.String r11 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
                int r11 = r13.getInt(r11)
                r1.f46406a0 = r11
            Lde:
                r1.f41702j = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
            Le2:
                q8.la r1 = r8.f46690b0
                java.lang.String r17 = "songViewBinding"
                if (r1 == 0) goto L62d
                q8.R0 r1 = r1.f72882c0
                android.widget.FrameLayout r1 = r1.f70970Y
                r11 = 2131363928(0x7f0a0858, float:1.8347679E38)
                android.view.View r1 = r1.findViewById(r11)
                com.apple.android.music.player.viewmodel.EmojiBar r1 = (com.apple.android.music.player.viewmodel.EmojiBar) r1
                if (r1 == 0) goto L11a
                androidx.fragment.app.G r11 = r8.getChildFragmentManager()
                java.util.Map<java.lang.String, android.os.Bundle> r11 = r11.f30891k
                r26 = 0
                java.lang.String r2 = "result_emojikeyboard"
                r11.remove(r2)
                androidx.fragment.app.G.M(r16)
                r8.T1(r1)
                q8.la r2 = r8.f46690b0
                if (r2 == 0) goto L116
                q8.R0 r2 = r2.f72882c0
                com.google.android.material.card.MaterialCardView r2 = r2.f70969X
                r2.removeView(r1)
                goto L11c
            L116:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L11a:
                r26 = 0
            L11c:
                com.apple.android.music.common.views.EmojiKeyboard r1 = r8.f46706r0
                if (r1 == 0) goto L125
                com.apple.android.music.utils.ExtensionsKt.w(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
            L125:
                q8.la r1 = r8.f46690b0
                if (r1 == 0) goto L627
                com.apple.android.music.model.BaseContentItem r2 = r8.f46818c
                r1.p0(r2)
                q8.la r1 = r8.f46690b0
                if (r1 == 0) goto L621
                r1.o0(r5)
                if (r13 == 0) goto L13e
                java.lang.String r1 = "com.apple.android.music.playback.metadata.ARTIST_ID"
                java.lang.String r1 = r13.getString(r1)
                goto L140
            L13e:
                r1 = r26
            L140:
                q8.la r2 = r8.f46690b0
                if (r2 == 0) goto L61b
                r2.setArtistId(r1)
                q8.la r1 = r8.f46690b0
                if (r1 == 0) goto L615
                r1.n()
                r1 = 3
                boolean r2 = r8.h1(r1)
                if (r2 == 0) goto L158
                r8.C1()
            L158:
                com.apple.android.music.model.BaseContentItem r2 = r8.f46818c
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r11 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r15}
                java.lang.String r2 = com.apple.android.music.player.g1.d(r2, r10, r11)
                com.apple.android.music.model.BaseContentItem r11 = r8.f46818c
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r1 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r9}
                java.lang.String r1 = com.apple.android.music.player.g1.d(r11, r10, r1)
                com.apple.android.music.model.BaseContentItem r11 = r8.f46818c
                r11.getTitle()
                com.apple.android.music.model.BaseContentItem r11 = r8.f46818c
                r11.getArtistName()
                kotlin.jvm.internal.B r11 = new kotlin.jvm.internal.B
                r11.<init>()
                android.content.Context r18 = r8.getContext()
                if (r18 == 0) goto L1f7
                if (r2 != 0) goto L185
                if (r1 == 0) goto L18b
            L185:
                boolean r18 = r8.canLoadContent()
                if (r18 != 0) goto L19f
            L18b:
                com.apple.android.music.player.E0 r9 = r8.f46691c0
                q8.la r3 = r8.f46690b0
                if (r3 == 0) goto L19b
                r18 = r6
                com.apple.android.music.model.BaseContentItem r6 = r8.f46818c
                com.apple.android.music.player.PlayerTransitionImageView r3 = r3.f72878Y
                r8.F1(r9, r3, r6)
                goto L1f9
            L19b:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L19f:
                r18 = r6
                if (r1 == 0) goto L1c7
                if (r2 != 0) goto L1c7
                com.apple.android.music.model.BaseContentItem r3 = r8.f46818c
                java.lang.String r19 = com.apple.android.music.player.g1.c(r3, r10, r9)
                com.apple.android.music.player.E0 r3 = r8.f46691c0
                q8.la r6 = r8.f46690b0
                if (r6 == 0) goto L1c3
                com.apple.android.music.model.BaseContentItem r9 = r8.f46818c
                r23 = 0
                r24 = 0
                com.apple.android.music.player.PlayerTransitionImageView r6 = r6.f72878Y
                r20 = r3
                r21 = r6
                r22 = r9
                com.apple.android.music.player.g1.i(r19, r20, r21, r22, r23, r24)
                goto L1f9
            L1c3:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L1c7:
                if (r0 == 0) goto L1dc
                q8.la r3 = r8.f46690b0
                if (r3 == 0) goto L1d8
                com.google.android.material.card.MaterialCardView r3 = r3.f72886g0
                float r3 = r3.getAlpha()
                int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
                if (r3 != 0) goto L1dc
                goto L1e2
            L1d8:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L1dc:
                boolean r3 = r8.isHidden()
                if (r3 == 0) goto L1f4
            L1e2:
                com.apple.android.music.player.E0 r3 = r8.f46691c0
                q8.la r6 = r8.f46690b0
                if (r6 == 0) goto L1f0
                com.apple.android.music.model.BaseContentItem r9 = r8.f46818c
                com.apple.android.music.player.PlayerTransitionImageView r6 = r6.f72878Y
                r8.F1(r3, r6, r9)
                goto L1f9
            L1f0:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L1f4:
                r11.f62965a = r4
                goto L1f9
            L1f7:
                r18 = r6
            L1f9:
                if (r2 == 0) goto L348
                boolean r6 = r8.canLoadContent()
                if (r6 == 0) goto L348
                q8.la r1 = r8.f46690b0
                if (r1 == 0) goto L344
                android.view.TextureView r1 = r1.f72895p0
                com.apple.android.music.player.g1.b(r1)
                if (r0 == 0) goto L25b
                q8.Z4 r1 = r8.f46703o0
                if (r1 == 0) goto L21f
                android.widget.ViewSwitcher r1 = r1.f71693d0
                if (r1 == 0) goto L21f
                float r1 = r1.getAlpha()
                java.lang.Float r1 = java.lang.Float.valueOf(r1)
            L21c:
                r6 = r18
                goto L222
            L21f:
                r1 = r26
                goto L21c
            L222:
                boolean r1 = kotlin.jvm.internal.l.b(r1, r6)
                if (r1 == 0) goto L229
                goto L25b
            L229:
                boolean r1 = r2.equals(r0)
                if (r1 == 0) goto L23e
                q8.Z4 r1 = r8.f46703o0
                if (r1 == 0) goto L23a
                q8.Xf r1 = com.apple.android.music.player.fragment.PlayerSongViewFragment.P1(r1)
            L237:
                r9 = r1
                r7 = 0
                goto L264
            L23a:
                r7 = 0
                r9 = r26
                goto L264
            L23e:
                q8.Z4 r1 = r8.f46703o0
                if (r1 == 0) goto L258
                android.widget.ViewSwitcher r1 = r1.f71693d0
                android.view.View r1 = r1.getNextView()
                if (r1 == 0) goto L253
                androidx.databinding.DataBinderMapperImpl r6 = androidx.databinding.g.f30584a
                androidx.databinding.ViewDataBinding r1 = androidx.databinding.ViewDataBinding.o(r1)
                q8.Xf r1 = (p338q8.Xf) r1
                goto L255
            L253:
                r1 = r26
            L255:
                r9 = r1
            L256:
                r7 = r4
                goto L264
            L258:
                r9 = r26
                goto L256
            L25b:
                q8.Z4 r1 = r8.f46703o0
                if (r1 == 0) goto L23a
                q8.Xf r1 = com.apple.android.music.player.fragment.PlayerSongViewFragment.P1(r1)
                goto L237
            L264:
                if (r9 == 0) goto L269
                android.view.TextureView r1 = r9.f71592b0
                goto L26b
            L269:
                r1 = r26
            L26b:
                if (r1 == 0) goto L290
                boolean r6 = r1.isAvailable()
                if (r6 != 0) goto L290
                q8.Z4 r6 = r8.f46703o0
                if (r6 == 0) goto L282
                android.widget.ViewSwitcher r6 = r6.f71693d0
                if (r6 == 0) goto L282
                r3 = 0
                r6.setVisibility(r3)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                goto L283
            L282:
                r3 = 0
            L283:
                android.view.View r6 = r9.f30564d
                r6.setVisibility(r3)
                if (r0 == 0) goto L290
                android.view.View r3 = r9.f30564d
                r6 = 0
                r3.setAlpha(r6)
            L290:
                com.apple.android.music.player.fragment.N0 r6 = new com.apple.android.music.player.fragment.N0
                r6.<init>(r7, r8, r9, r10, r11)
                r11 = r6
                boolean r0 = com.apple.android.music.player.g1.g(r1, r2, r0)
                if (r0 == 0) goto L30e
                kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
                r7.<init>()
                if (r1 == 0) goto L2ce
                boolean r0 = r1.isAvailable()
                if (r0 != 0) goto L2ce
                android.view.View r0 = r9.f30564d
                java.lang.String r3 = "getRoot(...)"
                kotlin.jvm.internal.l.f(r0, r3)
                boolean r3 = r0.isLaidOut()
                if (r3 == 0) goto L2c4
                boolean r3 = r0.isLayoutRequested()
                if (r3 != 0) goto L2c4
                com.apple.android.music.player.fragment.z0 r0 = r8.U1(r9, r10, r11)
                r7.f62969a = r0
                r3 = r10
                goto L2d5
            L2c4:
                com.apple.android.music.player.fragment.M0 r6 = new com.apple.android.music.player.fragment.M0
                r6.<init>(r7, r8, r9, r10, r11)
                r3 = r10
                r0.addOnLayoutChangeListener(r6)
                goto L2d5
            L2ce:
                r3 = r10
                com.apple.android.music.player.fragment.z0 r0 = r8.U1(r9, r3, r11)
                r7.f62969a = r0
            L2d5:
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r8.Q1()
                Y7.a r20 = r0.getMotionMgrRegistry()
                com.apple.android.music.model.BaseContentItem r0 = r8.f46818c
                java.lang.String r21 = r0.getTitle()
                android.util.Size r0 = new android.util.Size
                float r6 = r15.getAspectRatio()
                float r14 = r14 / r6
                int r6 = p347qi.a.b(r14)
                r0.<init>(r12, r6)
                com.apple.android.music.player.fragment.B0 r6 = new com.apple.android.music.player.fragment.B0
                r10 = r7
                r7 = r8
                r8 = r1
                r6.<init>(r7, r8, r9, r10, r11)
                r19 = r8
                r8 = r7
                Rb.g r1 = new Rb.g
                r7 = 4
                r1.<init>(r7)
                r22 = r0
                r24 = r1
                r18 = r2
                r23 = r6
                com.apple.android.music.player.g1.h(r18, r19, r20, r21, r22, r23, r24)
                goto L312
            L30e:
                r3 = r10
                r11.a()
            L312:
                boolean r0 = r8.isResumed()
                if (r0 == 0) goto L33d
                boolean r0 = r8.isHidden()
                if (r0 != 0) goto L33d
                r0 = 3
                boolean r0 = r8.h1(r0)
                if (r0 == 0) goto L33d
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r8.Q1()
                boolean r0 = r0.isThermalThrottled()
                if (r0 != 0) goto L33d
                boolean r0 = p202ja.C5143u0.e()
                if (r0 != 0) goto L33d
                boolean r0 = r8.isHidden()
                r8.Y1(r3, r0)
                goto L340
            L33d:
                r8.X1(r3)
            L340:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                goto L4f2
            L344:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L348:
                r3 = r10
                android.animation.Animator r0 = r8.f46705q0
                if (r0 == 0) goto L350
                r0.cancel()
            L350:
                boolean r0 = r8.isHidden()
                r2 = 1065353216(0x3f800000, float:1.0)
                if (r0 != 0) goto L3de
                r0 = 3
                boolean r6 = r8.h1(r0)
                if (r6 == 0) goto L3de
                q8.Z4 r0 = r8.f46703o0
                if (r0 == 0) goto L366
                android.widget.ViewSwitcher r0 = r0.f71693d0
                goto L368
            L366:
                r0 = r26
            L368:
                android.util.Property r6 = android.view.View.ALPHA
                float[] r9 = new float[r4]
                r18 = 0
                r25 = 0
                r9[r25] = r18
                android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r0, r6, r9)
                android.content.res.Resources r9 = r8.getResources()
                r10 = 17694721(0x10e0001, float:2.6081284E-38)
                int r9 = r9.getInteger(r10)
                long r9 = (long) r9
                r0.setDuration(r9)
                android.view.animation.AccelerateInterpolator r9 = new android.view.animation.AccelerateInterpolator
                r9.<init>()
                r0.setInterpolator(r9)
                com.apple.android.music.player.fragment.D0 r9 = new com.apple.android.music.player.fragment.D0
                r9.<init>(r0, r8)
                r0.addListener(r9)
                q8.la r9 = r8.f46690b0
                if (r9 == 0) goto L3da
                com.google.android.material.card.MaterialCardView r9 = r9.f72886g0
                float[] r10 = new float[r4]
                r25 = 0
                r10[r25] = r2
                android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r9, r6, r10)
                android.content.res.Resources r6 = r8.getResources()
                r9 = 17694722(0x10e0002, float:2.6081287E-38)
                int r6 = r6.getInteger(r9)
                long r9 = (long) r6
                r2.setDuration(r9)
                android.view.animation.DecelerateInterpolator r6 = new android.view.animation.DecelerateInterpolator
                r6.<init>()
                r2.setInterpolator(r6)
                android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
                r6.<init>()
                r9 = r16
                android.animation.Animator[] r9 = new android.animation.Animator[r9]
                r25 = 0
                r9[r25] = r0
                r9[r4] = r2
                r6.playTogether(r9)
                com.apple.android.music.player.fragment.C0 r0 = new com.apple.android.music.player.fragment.C0
                r0.<init>(r8)
                r6.addListener(r0)
                r6.start()
                goto L3fa
            L3da:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L3de:
                q8.Z4 r0 = r8.f46703o0
                if (r0 == 0) goto L3ea
                android.widget.ViewSwitcher r0 = r0.f71693d0
                if (r0 == 0) goto L3ea
                r6 = 0
                r0.setAlpha(r6)
            L3ea:
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L60f
                com.google.android.material.card.MaterialCardView r0 = r0.f72886g0
                r0.setAlpha(r2)
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r8.Q1()
                r0.enablePlayerBackgroundAnimation(r4)
            L3fa:
                q8.Z4 r0 = r8.f46703o0
                if (r0 == 0) goto L407
                q8.Xf r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.P1(r0)
                if (r0 == 0) goto L407
                android.view.TextureView r0 = r0.f71592b0
                goto L409
            L407:
                r0 = r26
            L409:
                com.apple.android.music.player.g1.b(r0)
                q8.Z4 r0 = r8.f46703o0
                if (r0 == 0) goto L428
                android.widget.ViewSwitcher r0 = r0.f71693d0
                android.view.View r0 = r0.getNextView()
                if (r0 == 0) goto L421
                androidx.databinding.DataBinderMapperImpl r2 = androidx.databinding.g.f30584a
                androidx.databinding.ViewDataBinding r0 = androidx.databinding.ViewDataBinding.o(r0)
                q8.Xf r0 = (p338q8.Xf) r0
                goto L423
            L421:
                r0 = r26
            L423:
                if (r0 == 0) goto L428
                android.view.TextureView r0 = r0.f71592b0
                goto L42a
            L428:
                r0 = r26
            L42a:
                com.apple.android.music.player.g1.b(r0)
                if (r1 == 0) goto L4b8
                boolean r0 = r8.canLoadContent()
                if (r0 != 0) goto L437
                goto L4b8
            L437:
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L4b4
                android.widget.ImageButton r0 = r0.f72885f0
                r2 = 8
                r0.setVisibility(r2)
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L4b0
                android.view.TextureView r0 = r0.f72895p0
                boolean r0 = com.apple.android.music.player.g1.g(r0, r1, r7)
                if (r0 == 0) goto L47f
                r0 = 0
                r6 = 0
                r8.M1(r6, r0, r0)
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L47b
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r2 = r8.Q1()
                Y7.a r20 = r2.getMotionMgrRegistry()
                com.apple.android.music.model.BaseContentItem r2 = r8.f46818c
                java.lang.String r21 = r2.getTitle()
                Q9.f r2 = new Q9.f
                r6 = 6
                r2.<init>(r8, r6)
                android.view.TextureView r0 = r0.f72895p0
                r22 = 0
                r24 = 0
                r19 = r0
                r18 = r1
                r23 = r2
                com.apple.android.music.player.g1.h(r18, r19, r20, r21, r22, r23, r24)
                goto L47f
            L47b:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L47f:
                boolean r0 = r8.isResumed()
                if (r0 == 0) goto L4aa
                boolean r0 = r8.isHidden()
                if (r0 != 0) goto L4aa
                r0 = 3
                boolean r0 = r8.h1(r0)
                if (r0 == 0) goto L4aa
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r8.Q1()
                boolean r0 = r0.isThermalThrottled()
                if (r0 != 0) goto L4aa
                boolean r0 = p202ja.C5143u0.e()
                if (r0 != 0) goto L4aa
                boolean r0 = r8.isHidden()
                r8.Y1(r3, r0)
                goto L4ad
            L4aa:
                r8.X1(r3)
            L4ad:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                goto L4f2
            L4b0:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L4b4:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L4b8:
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L609
                android.widget.ImageButton r0 = r0.f72885f0
                r3 = 0
                r0.setVisibility(r3)
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L603
                android.view.TextureView r0 = r0.f72895p0
                com.apple.android.music.player.g1.b(r0)
                J4.x r0 = r8.getMediaBrowser()
                if (r0 == 0) goto L4eb
                z3.W r0 = r0.O()
                java.lang.String r1 = "getVideoSize(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                int r1 = r0.f86692a
                if (r1 == 0) goto L4e2
                int r0 = r0.f86693b
                if (r0 != 0) goto L4e5
            L4e2:
                r3 = 0
                r6 = 0
                goto L4e7
            L4e5:
                r3 = 0
                goto L4f2
            L4e7:
                r8.M1(r6, r3, r3)
                goto L4f2
            L4eb:
                r3 = 0
                r6 = 0
                r8.M1(r6, r3, r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
            L4f2:
                if (r13 == 0) goto L4ff
                java.lang.String r0 = "com.apple.android.music.playback.metadata.CONTAINER_COLLABORATOR_STATUS"
                int r0 = r13.getInt(r0)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L501
            L4ff:
                r0 = r26
            L501:
                boolean r1 = com.apple.android.music.utils.C4153i.t()
                java.lang.String r2 = "com.apple.android.music.playback.metadata.IS_PLAYLIST_COLLABORATIVE"
                if (r1 == 0) goto L531
                if (r13 == 0) goto L531
                boolean r1 = r13.getBoolean(r2)
                if (r1 != r4) goto L531
                B6.a r1 = B6.a.Host
                int r1 = r1.a()
                if (r0 != 0) goto L51a
                goto L520
            L51a:
                int r3 = r0.intValue()
                if (r3 == r1) goto L52f
            L520:
                B6.a r1 = B6.a.ActiveCollaborator
                int r1 = r1.a()
                if (r0 != 0) goto L529
                goto L531
            L529:
                int r0 = r0.intValue()
                if (r0 != r1) goto L531
            L52f:
                r3 = r4
                goto L532
            L531:
                r3 = 0
            L532:
                if (r13 == 0) goto L537
                r13.getLong(r2)
            L537:
                boolean r0 = r8.f46809M
                if (r0 != 0) goto L53d
                if (r3 == 0) goto L587
            L53d:
                if (r13 == 0) goto L546
                java.lang.String r0 = "com.apple.android.music.playback.metadata.METADATA_KEY_SOCIAL_PROFILE"
                java.lang.String r0 = r13.getString(r0)
                goto L548
            L546:
                r0 = r26
            L548:
                if (r0 == 0) goto L577
                com.apple.android.music.model.SocialProfile r0 = com.apple.android.music.utils.B0.k(r0)
                q8.la r1 = r8.f46690b0
                if (r1 == 0) goto L573
                if (r0 == 0) goto L559
                java.lang.String r2 = r0.getTitle()
                goto L55b
            L559:
                r2 = r26
            L55b:
                r1.v0(r2)
                q8.la r1 = r8.f46690b0
                if (r1 == 0) goto L56f
                if (r0 == 0) goto L569
                java.lang.String r0 = r0.getImageUrl()
                goto L56b
            L569:
                r0 = r26
            L56b:
                r1.s0(r0)
                goto L587
            L56f:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L573:
                kotlin.jvm.internal.l.m(r17)
                throw r26
            L577:
                q8.la r0 = r8.f46690b0
                r1 = r26
                if (r0 == 0) goto L5ff
                r0.v0(r1)
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L5fb
                r0.s0(r1)
            L587:
                if (r3 == 0) goto L5d0
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                boolean r1 = r5 instanceof com.apple.android.music.model.Playlist
                if (r1 == 0) goto L59d
                com.apple.android.music.model.Playlist r5 = (com.apple.android.music.model.Playlist) r5
                long r1 = r5.getPersistentId()
                java.lang.String r3 = "medialibrary_pid"
                r0.putLong(r3, r1)
            L59d:
                com.apple.android.music.model.BaseContentItem r1 = r8.f46818c
                java.lang.String r2 = "mediaentity_item"
                r0.putSerializable(r2, r1)
                com.apple.android.music.model.BaseContentItem r1 = r8.f46818c
                long r1 = r1.getPlaylistItemPersistentId()
                java.lang.String r3 = "medialibrary_playlist_item_pid"
                r0.putLong(r3, r1)
                com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r8.R1()
                boolean r0 = r1.parseArguments(r0)
                q8.la r1 = r8.f46690b0
                if (r1 == 0) goto L5cb
                q8.Aa r1 = r1.f72883d0
                android.widget.FrameLayout r1 = r1.f69560Y
                if (r0 == 0) goto L5c3
                r3 = 0
                goto L5c5
            L5c3:
                r3 = 8
            L5c5:
                r1.setVisibility(r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                goto L62d
            L5cb:
                kotlin.jvm.internal.l.m(r17)
                r1 = 0
                throw r1
            L5d0:
                r1 = 0
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L5f7
                r0.v0(r1)
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L5f2
                q8.Aa r0 = r0.f72883d0
                android.widget.FrameLayout r0 = r0.f69560Y
                r2 = 8
                r0.setVisibility(r2)
                com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r8.R1()
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                r0.parseArguments(r1)
                goto L62d
            L5f2:
                kotlin.jvm.internal.l.m(r17)
                r1 = 0
                throw r1
            L5f7:
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L5fb:
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L5ff:
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L603:
                r1 = r26
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L609:
                r1 = r26
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L60f:
                r1 = r26
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L615:
                r1 = r26
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L61b:
                r1 = r26
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L621:
                r1 = r26
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L627:
                r1 = r26
                kotlin.jvm.internal.l.m(r17)
                throw r1
            L62d:
                gc.d r0 = p144gc.d.d()
                android.content.Context r1 = r8.getContext()
                r0.getClass()
                boolean r0 = p144gc.d.c(r1)
                if (r0 != 0) goto L64c
                com.apple.android.music.model.BaseContentItem r1 = r8.f46818c
                if (r1 == 0) goto L647
                boolean r3 = r1.hasOfflineLyrics()
                goto L648
            L647:
                r3 = 0
            L648:
                if (r3 == 0) goto L64c
                r3 = r4
                goto L64d
            L64c:
                r3 = 0
            L64d:
                android.content.Context r1 = r8.getContext()
                if (r1 == 0) goto L68a
                if (r3 != 0) goto L657
                if (r0 == 0) goto L68a
            L657:
                com.apple.android.music.model.BaseContentItem r0 = r8.f46818c
                boolean r0 = com.apple.android.music.player.f1.i(r0)
                if (r0 == 0) goto L68a
                boolean r0 = p202ja.C5120i0.a()
                if (r0 == 0) goto L68a
                r25 = 0
                p202ja.C5120i0.o(r25)
                q8.la r0 = r8.f46690b0
                if (r0 == 0) goto L685
                q8.t2 r0 = r0.f72891l0
                android.widget.ImageView r0 = r0.f73515d0
                boolean r0 = r0.isSelected()
                if (r0 == 0) goto L68a
                android.os.Handler r0 = r8.f46813V
                androidx.room.C r1 = new androidx.room.C
                r1.<init>(r8, r4)
                r2 = 500(0x1f4, double:2.47E-321)
                r0.postDelayed(r1, r2)
                return
            L685:
                kotlin.jvm.internal.l.m(r17)
                r1 = 0
                throw r1
            L68a:
                return
            L68b:
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r2 = r8.Q1()
                androidx.lifecycle.H r2 = r2.getPlayerSizeResult()
                com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 r3 = r8.f46704p0
                if (r3 == 0) goto L69a
                r2.removeObserver(r3)
            L69a:
                com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 r3 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3
                r3.<init>(r2, r8, r0, r1)
                boolean r0 = r8.isAdded()
                if (r0 == 0) goto L6ac
                androidx.lifecycle.C r0 = r8.getViewLifecycleOwner()
                r2.observe(r0, r3)
            L6ac:
                r8.f46704p0 = r3
                return
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W r3) {
                r2 = this;
                java.lang.String r0 = "videoSize"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
                int r0 = r3.f86693b
                float r1 = r3.f86694c
                int r3 = r3.f86692a
                r2.i(r1, r3, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements android.view.animation.Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(android.view.animation.Animation r1) {
                r0 = this;
                return
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(android.view.animation.Animation r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements J4.C1483x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46709a;

        public b(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f46709a = r1
                return
        }

        @Override // J4.B.a
        public final Zf.q<J4.v4> i(J4.B r2, J4.r4 r3, android.os.Bundle r4) {
                r1 = this;
                java.lang.String r0 = "controller"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "args"
                kotlin.jvm.internal.l.g(r4, r2)
                java.lang.String r2 = r3.f8990b
                java.lang.String r3 = "com.apple.android.music.playback.event.EVENT_AUDIO_VARIANT_CHANGED"
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 == 0) goto L19
                com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = r1.f46709a
                r1.J1(r4)
            L19:
                r1 = 0
                Zf.o r1 = F9.i.e(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46710a;

        public c(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.f46710a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r2, android.content.Intent r3) {
                r1 = this;
                if (r3 == 0) goto La
                java.lang.String r2 = "temperature"
                r0 = 0
                int r2 = r3.getIntExtra(r2, r0)
                goto Lb
            La:
                r2 = -1
            Lb:
                float r2 = (float) r2
                r3 = 1092616192(0x41200000, float:10.0)
                float r2 = r2 / r3
                r3 = 0
                int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r3 < 0) goto L40
                com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = r1.f46710a
                androidx.fragment.app.t r3 = r1.getActivity()
                if (r3 == 0) goto L40
                boolean r3 = r1.isAdded()
                if (r3 == 0) goto L40
                java.lang.String r3 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r3 = r1.Q1()
                r3.setBatteryTemperature(r2)
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r2 = r1.Q1()
                boolean r2 = r2.isThermalThrottled()
                if (r2 == 0) goto L40
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r2 = r1.Q1()
                float r2 = r2.getPlayerAspectRatio()
                r1.X1(r2)
            L40:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends android.view.ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(android.view.View r8, android.graphics.Outline r9) {
                r7 = this;
                java.lang.String r7 = "view"
                kotlin.jvm.internal.l.g(r8, r7)
                java.lang.String r7 = "outline"
                kotlin.jvm.internal.l.g(r9, r7)
                android.content.Context r7 = r8.getContext()
                android.content.res.Resources r7 = r7.getResources()
                r0 = 2131165396(0x7f0700d4, float:1.7945008E38)
                float r6 = r7.getDimension(r0)
                int r4 = r8.getWidth()
                int r5 = r8.getHeight()
                r2 = 0
                r3 = 0
                r1 = r9
                r1.setRoundRect(r2, r3, r4, r5, r6)
                java.lang.Float r7 = java.lang.Float.valueOf(r6)
                r9 = 2131364698(0x7f0a0b5a, float:1.834924E38)
                r8.setTag(r9, r7)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46711a;

        public e(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.f46711a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = r0.f46711a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46712a;

        public f(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.f46712a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = r0.f46712a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46713a;

        public g(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.f46713a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = r1.f46713a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46714a;

        public h(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.f46714a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = r0.f46714a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46715a;

        public i(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.f46715a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = r0.f46715a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46716a;

        public j(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.f46716a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = r1.f46716a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player.fragment.PlayerSongViewFragment> r1 = com.apple.android.music.player.fragment.PlayerSongViewFragment.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.h()
            java.lang.String r1 = ".DO_HANDLE_LYRICS_RETURN"
            java.lang.String r0 = A.c.d(r0, r1)
            com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0 = r0
            return
    }

    public PlayerSongViewFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener r0 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener
            r0.<init>(r5)
            r5.f46688Z = r0
            com.apple.android.music.player.fragment.PlayerSongViewFragment$b r0 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$b
            r0.<init>(r5)
            r5.f46689a0 = r0
            android.util.Size r0 = new android.util.Size
            r1 = 0
            r0.<init>(r1, r1)
            r5.f46694f0 = r0
            com.apple.android.music.player.fragment.PlayerSongViewFragment$c r0 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$c
            r0.<init>(r5)
            r5.f46700l0 = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel> r1 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$e r2 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$e
            r2.<init>(r5)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$f r3 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$f
            r3.<init>(r5)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$g r4 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$g
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f46701m0 = r1
            java.lang.Class<com.apple.android.music.common.actionsheet.ReactionsViewModel> r1 = com.apple.android.music.common.actionsheet.ReactionsViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$h r1 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$h
            r1.<init>(r5)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$i r2 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$i
            r2.<init>(r5)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$j r3 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$j
            r3.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r1, r2, r3)
            r5.f46702n0 = r0
            J4.S r0 = new J4.S
            r1 = 9
            r0.<init>(r5, r1)
            r5.f46707s0 = r0
            return
    }

    public static p338q8.Xf P1(p338q8.Z4 r1) {
            android.widget.ViewSwitcher r1 = r1.f71693d0
            android.view.View r1 = r1.getCurrentView()
            if (r1 == 0) goto L11
            androidx.databinding.DataBinderMapperImpl r0 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.ViewDataBinding.o(r1)
            q8.Xf r1 = (p338q8.Xf) r1
            return r1
        L11:
            r1 = 0
            return r1
    }

    public static final com.apple.android.music.player.fragment.PlayerSongViewFragment newInstance(android.os.Bundle r1) {
            com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = new com.apple.android.music.player.fragment.PlayerSongViewFragment
            r0.<init>()
            r0.setArguments(r1)
            return r0
    }

    @Override // p161ha.e
    public final java.util.List<android.view.View> D0() {
            r9 = this;
            q8.la r9 = r9.f46690b0
            if (r9 == 0) goto L6c
            r0 = 0
            java.lang.String r1 = "songViewBinding"
            if (r9 == 0) goto L68
            if (r9 == 0) goto L64
            if (r9 == 0) goto L60
            q8.Aa r2 = r9.f72883d0
            android.view.View r2 = r2.f30564d
            if (r9 == 0) goto L5c
            if (r9 == 0) goto L58
            if (r9 == 0) goto L54
            if (r9 == 0) goto L50
            q8.t2 r3 = r9.f72891l0
            android.view.View r3 = r3.f30564d
            if (r9 == 0) goto L4c
            android.widget.ImageButton r0 = r9.f72885f0
            android.widget.ImageView r1 = r9.f72888i0
            android.widget.ImageView r4 = r9.f72887h0
            androidx.constraintlayout.widget.ConstraintLayout r5 = r9.f72880a0
            android.view.View r6 = r9.f72881b0
            com.apple.android.music.common.views.CustomTextView r9 = r9.f72894o0
            r7 = 8
            android.view.View[] r7 = new android.view.View[r7]
            r8 = 0
            r7[r8] = r1
            r1 = 1
            r7[r1] = r4
            r1 = 2
            r7[r1] = r2
            r1 = 3
            r7[r1] = r5
            r1 = 4
            r7[r1] = r6
            r1 = 5
            r7[r1] = r9
            r9 = 6
            r7[r9] = r3
            r9 = 7
            r7[r9] = r0
            java.util.List r9 = p042bi.o.t(r7)
            return r9
        L4c:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L50:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L54:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L58:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L5c:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L60:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L64:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L68:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L6c:
            bi.x r9 = p042bi.x.f36258a
            return r9
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void D1() {
            r5 = this;
            J4.x r0 = r5.getMediaBrowser()
            if (r0 == 0) goto L50
            com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener r1 = r5.f46688Z
            com.apple.android.music.player.C3890e.G(r1)
            com.apple.android.music.player.C3890e.E(r1)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$b r2 = r5.f46689a0
            com.apple.android.music.player.C3890e.H(r2)
            com.apple.android.music.player.C3890e.F(r2)
            com.apple.android.music.player.e r2 = com.apple.android.music.player.C3890e.f46359a
            z3.y r3 = r0.i0()
            java.lang.String r4 = "getMediaMetadata(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r2.onMediaMetadataChanged(r3)
            z3.y r2 = r0.i0()
            kotlin.jvm.internal.l.f(r2, r4)
            r1.onMediaMetadataChanged(r2)
            r2 = 0
            r3 = 8
            r4 = 4
            int[] r2 = new int[]{r4, r2, r3}
            z3.F$b r2 = com.apple.android.music.player.f1.c(r2)
            r1.onEvents(r0, r2)
            z3.W r2 = r0.O()
            java.lang.String r3 = "getVideoSize(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r1.onVideoSizeChanged(r2)
            android.os.Bundle r0 = r0.g()
            r5.J1(r0)
        L50:
            return
    }

    public final void N1(android.content.Context r3, android.view.View r4, android.widget.FrameLayout r5, java.util.List<java.lang.String> r6) {
            r2 = this;
            float r0 = r4.getX()
            int r1 = r4.getWidth()
            int r1 = r1 / 2
            float r1 = (float) r1
            float r0 = r0 + r1
            float r1 = r4.getY()
            int r4 = r4.getHeight()
            float r4 = (float) r4
            float r1 = r1 - r4
            float r4 = com.apple.android.music.utils.f1.c(r0, r3)
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131427449(0x7f0b0079, float:1.8476515E38)
            int r2 = r2.getInteger(r0)
            int r2 = r2 / 2
            float r2 = (float) r2
            float r4 = r4 - r2
            int r2 = (int) r4
            float r4 = com.apple.android.music.utils.f1.c(r1, r3)
            int r4 = (int) r4
            com.apple.android.music.common.EmojiModel r0 = new com.apple.android.music.common.EmojiModel
            r0.<init>(r6, r2, r4)
            com.apple.android.music.common.views.Z r2 = new com.apple.android.music.common.views.Z
            M0.s r4 = new M0.s
            r6 = 8
            r4.<init>(r5, r6)
            r2.<init>(r3, r0, r4)
            r5.addView(r2)
            return
    }

    @Override // p161ha.e
    public final java.util.Map<android.view.View, java.lang.String> O(com.apple.android.music.player.fragment.PlayerMainFragment.l r7) {
            r6 = this;
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.l.g(r7, r0)
            q8.la r0 = r6.f46690b0
            r1 = 0
            java.lang.String r2 = "songViewBinding"
            if (r0 == 0) goto L4c
            com.apple.android.music.player.fragment.PlayerMainFragment$m r3 = com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_CONTAINER
            java.lang.String r3 = r7.g(r3)
            kotlin.Pair r4 = new kotlin.Pair
            com.google.android.material.card.MaterialCardView r0 = r0.f72886g0
            r4.<init>(r0, r3)
            q8.la r0 = r6.f46690b0
            if (r0 == 0) goto L48
            com.apple.android.music.player.fragment.PlayerMainFragment$m r3 = com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_IMAGE
            java.lang.String r3 = r7.g(r3)
            kotlin.Pair r5 = new kotlin.Pair
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f72878Y
            r5.<init>(r0, r3)
            q8.la r6 = r6.f46690b0
            if (r6 == 0) goto L44
            com.apple.android.music.player.fragment.PlayerMainFragment$m r0 = com.apple.android.music.player.fragment.PlayerMainFragment.m.VIDEO_SURFACE
            java.lang.String r7 = r7.g(r0)
            kotlin.Pair r0 = new kotlin.Pair
            android.view.TextureView r6 = r6.f72895p0
            r0.<init>(r6, r7)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r4, r5, r0}
            java.util.Map r6 = p042bi.H.s(r6)
            return r6
        L44:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L48:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L4c:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    public final void O1() {
            r1 = this;
            boolean r0 = r1.f46697i0
            if (r0 != 0) goto L26
            boolean r0 = r1.f46696h0
            if (r0 != 0) goto L26
            boolean r0 = r1.isStateSaved()
            if (r0 == 0) goto Lf
            goto L26
        Lf:
            boolean r0 = r1.isHidden()
            if (r0 != 0) goto L25
            r0 = 0
            r1.f46698j0 = r0
            com.apple.android.music.player.e1 r0 = r1.f46816a
            androidx.fragment.app.t r1 = r1.getActivity()
            r0.getClass()
            r0 = 0
            com.apple.android.music.player.e1.K0(r1, r0)
        L25:
            return
        L26:
            r1.isStateSaved()
            r0 = 1
            r1.f46698j0 = r0
            return
    }

    public final com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel Q1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f46701m0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = (com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel) r0
            return r0
    }

    public final com.apple.android.music.common.actionsheet.ReactionsViewModel R1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f46702n0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = (com.apple.android.music.common.actionsheet.ReactionsViewModel) r0
            return r0
    }

    public final void S1() {
            r5 = this;
            android.os.Bundle r0 = r5.getArguments()
            boolean r1 = p202ja.C5120i0.a()
            if (r0 == 0) goto L24
            java.lang.String r2 = com.apple.android.music.utils.G.f51114k
            boolean r3 = r0.containsKey(r2)
            if (r3 == 0) goto L24
            r3 = 2132019086(0x7f14078e, float:1.9676497E38)
            int r4 = r0.getInt(r2)
            if (r3 != r4) goto L1c
            r1 = 1
        L1c:
            r0.remove(r2)
            java.lang.String r2 = com.apple.android.music.utils.G.l
            r0.remove(r2)
        L24:
            q8.la r0 = r5.f46690b0
            r2 = 0
            java.lang.String r3 = "songViewBinding"
            if (r0 == 0) goto L44
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            q8.t2 r0 = r0.f72891l0
            r0.r0(r4)
            q8.la r5 = r5.f46690b0
            if (r5 == 0) goto L40
            q8.t2 r5 = r5.f72891l0
            android.widget.ImageView r5 = r5.f73515d0
            r5.setSelected(r1)
            return
        L40:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L44:
            kotlin.jvm.internal.l.m(r3)
            throw r2
    }

    public final void T1(com.apple.android.music.player.viewmodel.EmojiBar r5) {
            r4 = this;
            int r0 = r5.getVisibility()
            if (r0 != 0) goto L2c
            q8.la r0 = r4.f46690b0
            r1 = 0
            java.lang.String r2 = "songViewBinding"
            if (r0 == 0) goto L28
            q8.R0 r0 = r0.f72882c0
            android.view.View r0 = r0.f30564d
            r3 = 8
            r0.setVisibility(r3)
            r5.setVisibility(r3)
            q8.la r4 = r4.f46690b0
            if (r4 == 0) goto L24
            android.widget.FrameLayout r4 = r4.f72884e0
            r5 = 0
            r4.setClickable(r5)
            return
        L24:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L28:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L2c:
            return
    }

    public final com.apple.android.music.player.fragment.z0 U1(p338q8.Xf r10, float r11, p308oi.a r12) {
            r9 = this;
            if (r10 == 0) goto L9
            com.apple.android.music.player.PlayerTransitionImageView r0 = r10.f71591a0
            if (r0 == 0) goto L9
            r0.k()
        L9:
            if (r10 == 0) goto L13
            com.apple.android.music.player.PlayerTransitionImageView r0 = r10.f71591a0
            if (r0 == 0) goto L13
            r1 = 0
            r0.setVisibility(r1)
        L13:
            kotlin.jvm.internal.B r0 = new kotlin.jvm.internal.B
            r0.<init>()
            com.apple.android.music.model.BaseContentItem r1 = r9.f46818c
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            java.lang.String r3 = com.apple.android.music.player.g1.c(r1, r11, r2)
            com.apple.android.music.player.E0 r4 = r9.f46691c0
            if (r10 == 0) goto L28
            com.apple.android.music.player.PlayerTransitionImageView r11 = r10.f71591a0
        L26:
            r5 = r11
            goto L2a
        L28:
            r11 = 0
            goto L26
        L2a:
            com.apple.android.music.model.BaseContentItem r6 = r9.f46818c
            com.apple.android.music.player.fragment.I0 r8 = new com.apple.android.music.player.fragment.I0
            r8.<init>(r0, r10, r12)
            r7 = 0
            com.apple.android.music.player.g1.i(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.player.fragment.z0 r9 = new com.apple.android.music.player.fragment.z0
            r11 = 0
            r9.<init>(r0, r3, r10, r11)
            return r9
    }

    public final void V1() {
            r5 = this;
            androidx.fragment.app.t r0 = r5.getActivity()
            boolean r1 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            r2 = 0
            if (r1 == 0) goto Lc
            com.apple.android.music.common.activity.TopNavigationActivity r0 = (com.apple.android.music.common.activity.TopNavigationActivity) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L44
            com.apple.android.music.common.BaseActivityFragment r0 = r0.Y0()
            r1 = 1
            if (r0 == 0) goto L42
            com.apple.android.music.model.BaseContentItem r3 = r5.f46818c
            if (r3 != 0) goto L1b
            goto L42
        L1b:
            r3 = 0
            r5.f46693e0 = r3
            boolean r4 = p202ja.C5120i0.a()
            if (r4 != 0) goto L2e
            com.apple.android.music.model.BaseContentItem r5 = r5.f46818c
            boolean r5 = com.apple.android.music.player.f1.i(r5)
            if (r5 != 0) goto L2d
            goto L2e
        L2d:
            r1 = r3
        L2e:
            com.apple.android.music.metrics.a r5 = new com.apple.android.music.metrics.a
            if (r1 == 0) goto L35
            java.lang.String r1 = "LyricsNone"
            goto L37
        L35:
            java.lang.String r1 = "undefined"
        L37:
            java.lang.String r3 = "NowPlaying"
            r5.<init>(r3, r1, r0)
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.metrics.c.i(r5, r2)
            return
        L42:
            r5.f46693e0 = r1
        L44:
            return
    }

    public final void W1(com.apple.android.music.player.viewmodel.EmojiBar r6, java.lang.String r7) {
            r5 = this;
            r5.Z1(r6)
            r6 = 0
            java.lang.String r0 = "songViewBinding"
            if (r7 == 0) goto L40
            int r1 = r7.length()
            if (r1 != 0) goto Lf
            goto L40
        Lf:
            android.content.Context r1 = r5.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            q8.la r2 = r5.f46690b0
            if (r2 == 0) goto L3c
            q8.Aa r2 = r2.f72883d0
            android.widget.FrameLayout r2 = r2.f69560Y
            java.lang.String r3 = "editReactionView"
            kotlin.jvm.internal.l.f(r2, r3)
            q8.la r3 = r5.f46690b0
            if (r3 == 0) goto L38
            android.widget.FrameLayout r3 = r3.f72884e0
            java.lang.String r4 = "emojiContainer"
            kotlin.jvm.internal.l.f(r3, r4)
            java.util.List r4 = Bd.c.l(r7)
            r5.N1(r1, r2, r3, r4)
            goto L40
        L38:
            kotlin.jvm.internal.l.m(r0)
            throw r6
        L3c:
            kotlin.jvm.internal.l.m(r0)
            throw r6
        L40:
            com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r5.R1()
            r1.updateReaction(r7)
            q8.la r5 = r5.f46690b0
            if (r5 == 0) goto L4f
            r5.t0(r7)
            return
        L4f:
            kotlin.jvm.internal.l.m(r0)
            throw r6
    }

    public final void X1(float r4) {
            r3 = this;
            com.apple.android.music.model.BaseContentItem r0 = r3.f46818c
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r1 = com.apple.android.music.player.g1.f46927b
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r1 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]) r1
            java.lang.String r4 = com.apple.android.music.player.g1.d(r0, r4, r1)
            if (r4 == 0) goto L1c
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r3 = r3.Q1()
            Y7.a r3 = r3.getMotionMgrRegistry()
            r3.c()
        L1c:
            return
    }

    public final void Y1(float r4, boolean r5) {
            r3 = this;
            com.apple.android.music.model.BaseContentItem r0 = r3.f46818c
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r1 = com.apple.android.music.player.g1.f46927b
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r1 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]) r1
            java.lang.String r4 = com.apple.android.music.player.g1.d(r0, r4, r1)
            if (r4 == 0) goto L3b
            boolean r4 = r3.isResumed()
            if (r4 == 0) goto L3b
            if (r5 != 0) goto L3b
            r4 = 3
            boolean r4 = r3.h1(r4)
            if (r4 == 0) goto L3b
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r4 = r3.Q1()
            boolean r4 = r4.isThermalThrottled()
            if (r4 != 0) goto L3b
            boolean r4 = p202ja.C5143u0.e()
            if (r4 != 0) goto L3b
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r3 = r3.Q1()
            Y7.a r3 = r3.getMotionMgrRegistry()
            r3.d()
        L3b:
            return
    }

    public final void Z1(com.apple.android.music.player.viewmodel.EmojiBar r5) {
            r4 = this;
            int r0 = r5.getVisibility()
            if (r0 != 0) goto La
            r4.T1(r5)
            return
        La:
            q8.la r0 = r4.f46690b0
            r1 = 0
            java.lang.String r2 = "songViewBinding"
            if (r0 == 0) goto L2b
            q8.R0 r0 = r0.f72882c0
            android.view.View r0 = r0.f30564d
            r3 = 0
            r0.setVisibility(r3)
            r5.setVisibility(r3)
            q8.la r4 = r4.f46690b0
            if (r4 == 0) goto L27
            android.widget.FrameLayout r4 = r4.f72884e0
            r5 = 1
            r4.setClickable(r5)
            return
        L27:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L2b:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void f1() {
            r1 = this;
            android.view.View[] r1 = r1.f46699k0
            if (r1 == 0) goto L10
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.ADD
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            android.view.View[] r1 = (android.view.View[]) r1
            com.apple.android.music.player.f1.k(r1)
        L10:
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.util.Size i1(float r4) {
            r3 = this;
            android.util.Size r0 = r3.f46694f0
            int r0 = r0.getWidth()
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L18
            android.util.Size r1 = new android.util.Size
            float r2 = (float) r0
            float r2 = r2 / r4
            int r4 = p347qi.a.b(r2)
            r1.<init>(r0, r4)
            goto L23
        L18:
            android.util.Size r1 = new android.util.Size
            float r2 = (float) r0
            float r2 = r2 * r4
            int r4 = p347qi.a.b(r2)
            r1.<init>(r4, r0)
        L23:
            q8.la r4 = r3.f46690b0
            if (r4 == 0) goto L2f
            android.view.TextureView r4 = r4.f72895p0
            android.graphics.Matrix r3 = r3.f46695g0
            r4.setTransform(r3)
            return r1
        L2f:
            java.lang.String r3 = "songViewBinding"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final com.apple.android.music.player.PlayerTransitionImageView m1() {
            r1 = this;
            q8.la r1 = r1.f46690b0
            r0 = 0
            if (r1 == 0) goto L10
            if (r1 == 0) goto La
            com.apple.android.music.player.PlayerTransitionImageView r1 = r1.f72878Y
            return r1
        La:
            java.lang.String r1 = "songViewBinding"
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L10:
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton n1() {
            r0 = this;
            q8.la r0 = r0.f46690b0
            if (r0 == 0) goto L9
            q8.t2 r0 = r0.f72891l0
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r0 = r0.f73511Z
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.view.View[] o1() {
            r0 = this;
            android.view.View[] r0 = r0.f46699k0
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r1) {
            r0 = this;
            super.onActivityCreated(r1)
            r0.S1()
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            if (r3 == 0) goto Le
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            r1 = 0
            boolean r3 = r3.getBoolean(r0, r1)
            r2.f46698j0 = r3
        Le:
            com.apple.android.music.player.e1 r3 = r2.f46816a
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
            r3.f46409d0 = r0
            com.apple.android.music.common.actionsheet.ReactionsViewModel r2 = r2.R1()
            r3.f46412g0 = r2
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r19, android.view.ViewGroup r20, android.os.Bundle r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 8
            r3 = 3
            r4 = 2
            r5 = 1
            java.lang.String r6 = "inflater"
            kotlin.jvm.internal.l.g(r1, r6)
            r6 = 1
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS
            r0.postponeEnterTransition(r6, r8)
            com.apple.android.music.player.E0 r6 = new com.apple.android.music.player.E0
            com.apple.android.music.player.e1 r7 = r0.f46816a
            r8 = 0
            r6.<init>(r8, r7)
            r0.f46691c0 = r6
            r7 = 2131559546(0x7f0d047a, float:1.874444E38)
            r9 = 0
            r10 = r20
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.d(r1, r7, r10, r9, r6)
            q8.la r1 = (p338q8.AbstractC5995la) r1
            r0.f46690b0 = r1
            java.lang.String r6 = "songViewBinding"
            if (r1 == 0) goto L261
            J4.L r7 = new J4.L
            r7.<init>(r0)
            com.apple.android.music.player.PlayerTransitionImageView r1 = r1.f72878Y
            r1.setOnResourceAction(r7)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L25b
            G8.e r7 = new G8.e
            r7.<init>(r0, r3)
            com.apple.android.music.player.PlayerTransitionImageView r1 = r1.f72878Y
            r1.setOnLoadFailedAction(r7)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L255
            q8.Aa r7 = r1.f72883d0
            android.widget.ImageView r10 = r7.f69559X
            q8.ie r7 = r7.f69561Z
            android.widget.ImageView r11 = r7.f72653Y
            q8.t2 r12 = r1.f72891l0
            android.view.View r12 = r12.f30564d
            com.apple.android.music.common.views.CustomTextView r13 = r1.f72894o0
            com.apple.android.music.common.views.CustomTextView r14 = r1.f72893n0
            android.widget.ImageView r15 = r1.f72888i0
            r21 = r3
            android.widget.ImageView r3 = r1.f72887h0
            r16 = r8
            android.widget.ImageView r8 = r7.f72654Z
            android.widget.ImageView r7 = r7.f72652X
            android.view.View r1 = r1.f72881b0
            r17 = r9
            r9 = 10
            android.view.View[] r9 = new android.view.View[r9]
            r9[r17] = r15
            r9[r5] = r3
            r9[r4] = r10
            r9[r21] = r11
            r3 = 4
            r9[r3] = r8
            r3 = 5
            r9[r3] = r7
            r3 = 6
            r9[r3] = r1
            r1 = 7
            r9[r1] = r13
            r9[r2] = r14
            r1 = 9
            r9[r1] = r12
            r0.f46699k0 = r9
            android.content.Context r1 = r0.requireContext()
            r3 = 2131100624(0x7f0603d0, float:1.7813635E38)
            int r1 = r1.getColor(r3)
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            java.lang.String r3 = "valueOf(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            q8.la r3 = r0.f46690b0
            if (r3 == 0) goto L251
            q8.Aa r3 = r3.f72883d0
            q8.ie r3 = r3.f69561Z
            android.widget.ImageView r3 = r3.f72653Y
            r3.setImageTintList(r1)
            q8.la r3 = r0.f46690b0
            if (r3 == 0) goto L24d
            q8.Aa r3 = r3.f72883d0
            q8.ie r3 = r3.f69561Z
            android.widget.ImageView r3 = r3.f72654Z
            r3.setImageTintList(r1)
            q8.la r3 = r0.f46690b0
            if (r3 == 0) goto L249
            q8.Aa r3 = r3.f72883d0
            q8.ie r3 = r3.f69561Z
            android.widget.ImageView r3 = r3.f72652X
            r3.setImageTintList(r1)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L245
            com.apple.android.music.player.Y0 r3 = r0.f46817b
            r1.r0(r3)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L241
            com.apple.android.music.player.e1 r3 = r0.f46816a
            r1.q0(r3)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L23d
            android.view.TextureView r3 = r1.f72895p0
            com.apple.android.music.player.PlayerTransitionImageView r1 = r1.f72878Y
            android.view.View[] r7 = new android.view.View[r4]
            r7[r17] = r1
            r7[r5] = r3
            r9 = r17
        Lea:
            if (r9 >= r4) goto Lfb
            r1 = r7[r9]
            r1.setClipToOutline(r5)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$d r3 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$d
            r3.<init>()
            r1.setOutlineProvider(r3)
            int r9 = r9 + r5
            goto Lea
        Lfb:
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L239
            android.view.TextureView r1 = r1.f72895p0
            android.graphics.Matrix r3 = r0.f46695g0
            android.graphics.Matrix r1 = r1.getTransform(r3)
            r0.f46695g0 = r1
            android.content.Context r1 = r0.requireContext()
            r3 = 2131100626(0x7f0603d2, float:1.7813639E38)
            r1.getColor(r3)
            r0.w1()
            androidx.lifecycle.C r1 = r0.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            int r3 = com.apple.android.music.utils.T0.f51187a
            java.lang.String r3 = "receiver"
            com.apple.android.music.player.fragment.PlayerSongViewFragment$c r7 = r0.f46700l0
            kotlin.jvm.internal.l.g(r7, r3)
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.IntentFilter r8 = new android.content.IntentFilter
            java.lang.String r9 = "android.intent.action.BATTERY_CHANGED"
            r8.<init>(r9)
            r3.registerReceiver(r7, r8)
            androidx.lifecycle.u r1 = r1.getLifecycle()
            com.apple.android.music.utils.S0 r3 = new com.apple.android.music.utils.S0
            r3.<init>(r7)
            r1.a(r3)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L235
            q8.t2 r1 = r1.f72891l0
            android.widget.ImageView r3 = r1.f73521j0
            com.apple.android.music.player.Y0 r7 = r0.f46817b
            com.apple.android.music.player.fragment.k r8 = new com.apple.android.music.player.fragment.k
            android.widget.ImageView r9 = r1.f73516e0
            android.widget.ImageView r1 = r1.f73509X
            r8.<init>(r0, r9, r3, r1)
            r7.addOnPropertyChangedCallback(r8)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L231
            com.apple.android.music.player.fragment.v0 r3 = new com.apple.android.music.player.fragment.v0
            r3.<init>(r0)
            android.view.View r1 = r1.f30564d
            r1.post(r3)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L22d
            com.apple.android.music.player.fragment.w0 r3 = new com.apple.android.music.player.fragment.w0
            r3.<init>(r0)
            android.widget.ImageButton r1 = r1.f72885f0
            r1.setOnClickListener(r3)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L229
            androidx.lifecycle.C r3 = r0.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.v r7 = new com.apple.android.music.commerce.fragments.v
            r7.<init>(r0, r5)
            com.apple.android.music.player.PlayerTransitionImageView r1 = r1.f72878Y
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.f46101h0
            r1.observe(r3, r7)
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L225
            com.apple.android.music.player.fragment.x0 r3 = new com.apple.android.music.player.fragment.x0
            r3.<init>(r0)
            q8.t2 r1 = r1.f72891l0
            r1.s0(r3)
            java.lang.Object r1 = r0.getEnterTransition()
            boolean r3 = r1 instanceof p433v5.p
            if (r3 == 0) goto L1a3
            v5.p r1 = (p433v5.p) r1
            goto L1a5
        L1a3:
            r1 = r16
        L1a5:
            if (r1 == 0) goto L1af
            com.apple.android.music.player.fragment.K0 r3 = new com.apple.android.music.player.fragment.K0
            r3.<init>(r0)
            r1.a(r3)
        L1af:
            java.lang.Object r1 = r0.getSharedElementEnterTransition()
            boolean r3 = r1 instanceof p433v5.p
            if (r3 == 0) goto L1ba
            v5.p r1 = (p433v5.p) r1
            goto L1bc
        L1ba:
            r1 = r16
        L1bc:
            if (r1 == 0) goto L1c6
            com.apple.android.music.player.fragment.L0 r3 = new com.apple.android.music.player.fragment.L0
            r3.<init>(r0)
            r1.a(r3)
        L1c6:
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L221
            java.lang.String r3 = "fullplayerSongImage"
            com.google.android.material.card.MaterialCardView r1 = r1.f72886g0
            kotlin.jvm.internal.l.f(r1, r3)
            Re.U2 r3 = new Re.U2
            r3.<init>(r1, r4, r0)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r1, r3)
            boolean r1 = com.apple.android.music.utils.C4153i.t()
            if (r1 == 0) goto L211
            com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r0.R1()
            androidx.lifecycle.H r1 = r1.getMostRecentReactionsListLiveData()
            androidx.lifecycle.C r3 = r0.getViewLifecycleOwner()
            Ba.a0 r4 = new Ba.a0
            r4.<init>(r0, r2)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r4)
            r1.observe(r3, r2)
            com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r0.R1()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r1.getShowEmojiBarLiveData()
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            com.apple.android.music.player.fragment.y0 r3 = new com.apple.android.music.player.fragment.y0
            r3.<init>(r0)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.player.fragment.PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r3)
            r1.observe(r2, r4)
        L211:
            q8.la r0 = r0.f46690b0
            if (r0 == 0) goto L21d
            android.view.View r0 = r0.f30564d
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
        L21d:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L221:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L225:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L229:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L22d:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L231:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L235:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L239:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L23d:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L241:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L245:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L249:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L24d:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L251:
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L255:
            r16 = r8
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L25b:
            r16 = r8
            kotlin.jvm.internal.l.m(r6)
            throw r16
        L261:
            r16 = r8
            kotlin.jvm.internal.l.m(r6)
            throw r16
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            q8.la r0 = r2.f46690b0
            if (r0 == 0) goto L3d
            android.view.TextureView r0 = r0.f72895p0
            com.apple.android.music.player.g1.b(r0)
            int r0 = com.apple.android.music.utils.T0.f51187a
            com.apple.android.music.player.fragment.PlayerSongViewFragment$c r0 = r2.f46700l0
            java.lang.String r1 = "receiver"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.IllegalArgumentException -> L1e
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.IllegalArgumentException -> L1e
            r1.unregisterReceiver(r0)     // Catch: java.lang.IllegalArgumentException -> L1e
        L1e:
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r2.R1()
            androidx.lifecycle.H r0 = r0.getMostRecentReactionsListLiveData()
            androidx.lifecycle.C r1 = r2.getViewLifecycleOwner()
            r0.removeObservers(r1)
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r2.R1()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getShowEmojiBarLiveData()
            androidx.lifecycle.C r2 = r2.getViewLifecycleOwner()
            r0.removeObservers(r2)
            return
        L3d:
            java.lang.String r2 = "songViewBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean r5) {
            r4 = this;
            super.onHiddenChanged(r5)
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r4.Q1()
            float r0 = r0.getPlayerAspectRatio()
            com.apple.android.music.model.BaseContentItem r1 = r4.f46818c
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r2 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r2}
            java.lang.String r0 = com.apple.android.music.player.g1.d(r1, r0, r2)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1d
            r0 = r2
            goto L1e
        L1d:
            r0 = r1
        L1e:
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r3 = r4.Q1()
            if (r0 == 0) goto L26
            if (r5 == 0) goto L27
        L26:
            r1 = r2
        L27:
            r3.enablePlayerBackgroundAnimation(r1)
            if (r5 != 0) goto L45
            r4.S1()
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r4.Q1()
            float r0 = r0.getPlayerAspectRatio()
            r4.Y1(r0, r5)
            r5 = 3
            boolean r5 = r4.h1(r5)
            if (r5 == 0) goto L44
            r4.V1()
        L44:
            return
        L45:
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r5 = r4.Q1()
            float r5 = r5.getPlayerAspectRatio()
            r4.X1(r5)
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r3 = this;
            super.onResume()
            boolean r0 = r3.isHidden()
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r1 = r3.Q1()
            float r1 = r1.getPlayerAspectRatio()
            r3.Y1(r1, r0)
            boolean r0 = r3.f46698j0
            if (r0 == 0) goto L2a
            boolean r0 = r3.f46696h0
            if (r0 != 0) goto L2a
            boolean r0 = r3.f46697i0
            if (r0 != 0) goto L2a
            android.os.Handler r0 = r3.f46813V
            R1.a r1 = new R1.a
            r2 = 3
            r1.<init>(r3, r2)
            r0.post(r1)
            return
        L2a:
            boolean r0 = r3.isHidden()
            if (r0 != 0) goto L3e
            r0 = 3
            boolean r0 = r3.h1(r0)
            if (r0 == 0) goto L3e
            boolean r0 = r3.f46693e0
            if (r0 == 0) goto L3e
            r3.V1()
        L3e:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            boolean r1 = r1.f46698j0
            r2.putBoolean(r0, r1)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r1.Q1()
            float r0 = r0.getPlayerAspectRatio()
            r1.X1(r0)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener r0 = r1.f46688Z
            com.apple.android.music.player.C3890e.G(r0)
            com.apple.android.music.player.fragment.PlayerSongViewFragment$b r1 = r1.f46689a0
            com.apple.android.music.player.C3890e.H(r1)
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            android.view.ViewParent r2 = r2.getParent()
            java.lang.String r3 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.l.e(r2, r3)
            android.view.View r2 = (android.view.View) r2
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.c(r2)
            q8.Z4 r2 = (p338q8.Z4) r2
            r1.f46703o0 = r2
            r1.V1()
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.util.Size p1() {
            r0 = this;
            android.util.Size r0 = r0.f46694f0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final N8.e q1() {
            r4 = this;
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r1 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            r2 = 0
            if (r1 == 0) goto Lc
            com.apple.android.music.common.activity.TopNavigationActivity r0 = (com.apple.android.music.common.activity.TopNavigationActivity) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L42
            com.apple.android.music.common.BaseActivityFragment r0 = r0.Y0()
            if (r0 == 0) goto L16
            goto L1b
        L16:
            N8.b r0 = new N8.b
            r0.<init>()
        L1b:
            boolean r1 = p202ja.C5120i0.a()
            if (r1 != 0) goto L2c
            com.apple.android.music.model.BaseContentItem r4 = r4.f46818c
            boolean r4 = com.apple.android.music.player.f1.i(r4)
            if (r4 != 0) goto L2a
            goto L2c
        L2a:
            r4 = 0
            goto L2d
        L2c:
            r4 = 1
        L2d:
            N8.e r1 = new N8.e
            if (r4 == 0) goto L34
            java.lang.String r2 = "LyricsNone"
            goto L36
        L34:
            java.lang.String r2 = "undefined"
        L36:
            java.lang.String r3 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsLanguage()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r1.<init>(r2, r3, r4, r0)
            return r1
        L42:
            return r2
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.util.SparseArray<java.lang.Runnable> r1(android.os.Message r1) {
            r0 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final com.apple.android.music.common.views.CustomTextView s1() {
            r1 = this;
            q8.la r1 = r1.f46690b0
            if (r1 == 0) goto Lc
            java.lang.String r0 = "subtitle"
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72893n0
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "songViewBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final com.apple.android.music.common.views.CustomTextView t1() {
            r1 = this;
            q8.la r1 = r1.f46690b0
            if (r1 == 0) goto Lc
            java.lang.String r0 = "title"
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72894o0
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "songViewBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.view.TextureView u1() {
            r4 = this;
            q8.la r0 = r4.f46690b0
            r1 = 0
            if (r0 == 0) goto L33
            boolean r2 = r4.f46821f
            java.lang.String r3 = "songViewBinding"
            if (r2 != 0) goto L26
            if (r0 == 0) goto L26
            android.view.TextureView r0 = r0.f72895p0
            android.view.TextureView$SurfaceTextureListener r0 = r0.getSurfaceTextureListener()
            boolean r0 = r0 instanceof Y7.d
            if (r0 == 0) goto L26
            q8.la r0 = r4.f46690b0
            if (r0 == 0) goto L22
            android.view.TextureView r0 = r0.f72895p0
            boolean r2 = r0.isAvailable()
            goto L26
        L22:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L26:
            if (r2 == 0) goto L33
            q8.la r4 = r4.f46690b0
            if (r4 == 0) goto L2f
            android.view.TextureView r4 = r4.f72895p0
            return r4
        L2f:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L33:
            return r1
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.graphics.Matrix v1() {
            r0 = this;
            android.graphics.Matrix r0 = r0.f46695g0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final boolean x1() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void y1(int r1) {
            r0 = this;
            super.y1(r1)
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r1 = r0.Q1()
            float r1 = r1.getPlayerAspectRatio()
            r0.X1(r1)
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void z1(int r6) {
            r5 = this;
            super.z1(r6)
            boolean r6 = r5.isHidden()
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r5.Q1()
            float r0 = r0.getPlayerAspectRatio()
            r5.Y1(r0, r6)
            boolean r6 = r5.isResumed()
            if (r6 == 0) goto L6e
            boolean r6 = r5.isHidden()
            if (r6 != 0) goto L6e
            com.apple.android.music.common.actionsheet.ReactionsViewModel r6 = r5.R1()
            java.util.List r6 = r6.getReactionList()
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L67
            android.content.Context r6 = r5.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            q8.la r0 = r5.f46690b0
            r1 = 0
            java.lang.String r2 = "songViewBinding"
            if (r0 == 0) goto L63
            q8.Aa r0 = r0.f72883d0
            android.widget.FrameLayout r0 = r0.f69560Y
            java.lang.String r3 = "editReactionView"
            kotlin.jvm.internal.l.f(r0, r3)
            q8.la r3 = r5.f46690b0
            if (r3 == 0) goto L5f
            java.lang.String r2 = "emojiContainer"
            android.widget.FrameLayout r3 = r3.f72884e0
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.common.actionsheet.ReactionsViewModel r2 = r5.R1()
            r4 = 3
            java.util.List r1 = r2.getMostRecentReactions(r4, r1)
            r5.N1(r6, r0, r3, r1)
            goto L67
        L5f:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L63:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L67:
            boolean r6 = r5.f46693e0
            if (r6 == 0) goto L6e
            r5.V1()
        L6e:
            return
    }
}
