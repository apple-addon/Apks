package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0011J'\u0010\u0017\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0018J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSender;", "Lia/a$c;", "", "itemType", "", "isMediaItemTypeAllowedToCast", "(I)Z", "Lcom/apple/android/music/common/activity/BaseActivity;", "activity", "Lw2/a;", "shouldForcePlayLocally", "LW7/d$c;", "action", "", "showCastNotSupported", "(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;LW7/d$c;)V", "preDisconnectFromChromecast", "(Lcom/apple/android/music/common/activity/BaseActivity;)V", "tryConnectToCast", "()Z", "showCannotConnectCastVideo", "showCannotConnectCastLiveRadio", "showCannotConnectCastContent", "showCastVideoNotSupported", "(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V", "showCastRadioNotSupported", "", "message", "showCastErrorMessage", "(Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CastSender extends ia.a.c {
    public static final com.apple.android.music.player.mediarouter.cast.CastSender.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "NOT_CASTABLE_MEDIA_ITEM_TYPES", "", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastSender.Companion $$INSTANCE = null;
        private static final java.util.Set<java.lang.Integer> NOT_CASTABLE_MEDIA_ITEM_TYPES = null;
        private static final java.lang.String TAG = null;

        static {
                com.apple.android.music.player.mediarouter.cast.CastSender$Companion r0 = new com.apple.android.music.player.mediarouter.cast.CastSender$Companion
                r0.<init>()
                com.apple.android.music.player.mediarouter.cast.CastSender.Companion.$$INSTANCE = r0
                java.lang.String r0 = "CastSender"
                com.apple.android.music.player.mediarouter.cast.CastSender.Companion.TAG = r0
                r0 = 2
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1 = 3
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r2 = 4
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r3 = 7
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r4 = 6
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                java.lang.Integer[] r0 = new java.lang.Integer[]{r0, r1, r2, r3, r4}
                java.util.Set r0 = p042bi.n.q0(r0)
                com.apple.android.music.player.mediarouter.cast.CastSender.Companion.NOT_CASTABLE_MEDIA_ITEM_TYPES = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ java.util.Set access$getNOT_CASTABLE_MEDIA_ITEM_TYPES$p() {
                java.util.Set<java.lang.Integer> r0 = com.apple.android.music.player.mediarouter.cast.CastSender.Companion.NOT_CASTABLE_MEDIA_ITEM_TYPES
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getTAG$p() {
                java.lang.String r0 = com.apple.android.music.player.mediarouter.cast.CastSender.Companion.TAG
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static J4.C1483x getMediaBrowser(com.apple.android.music.player.mediarouter.cast.CastSender r0) {
                J4.x r0 = com.apple.android.music.player.mediarouter.cast.CastSender.access$getMediaBrowser$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static void showCannotConnectCastContent(com.apple.android.music.player.mediarouter.cast.CastSender r1, com.apple.android.music.common.activity.BaseActivity r2) {
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastSender.access$showCannotConnectCastContent$jd(r1, r2)
                return
        }

        @java.lang.Deprecated
        public static void showCannotConnectCastLiveRadio(com.apple.android.music.player.mediarouter.cast.CastSender r1, com.apple.android.music.common.activity.BaseActivity r2) {
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastSender.access$showCannotConnectCastLiveRadio$jd(r1, r2)
                return
        }

        @java.lang.Deprecated
        public static void showCannotConnectCastVideo(com.apple.android.music.player.mediarouter.cast.CastSender r1, com.apple.android.music.common.activity.BaseActivity r2) {
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastSender.access$showCannotConnectCastVideo$jd(r1, r2)
                return
        }

        @java.lang.Deprecated
        public static void showCastErrorMessage(com.apple.android.music.player.mediarouter.cast.CastSender r1, com.apple.android.music.common.activity.BaseActivity r2, java.lang.String r3) {
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastSender.access$showCastErrorMessage$jd(r1, r2, r3)
                return
        }

        @java.lang.Deprecated
        public static void showCastNotSupported(com.apple.android.music.player.mediarouter.cast.CastSender r1, com.apple.android.music.common.activity.BaseActivity r2, p448w2.a<java.lang.Boolean> r3) {
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastSender.access$showCastNotSupported$jd(r1, r2, r3)
                return
        }

        @java.lang.Deprecated
        public static void showCastRadioNotSupported(com.apple.android.music.player.mediarouter.cast.CastSender r1, com.apple.android.music.common.activity.BaseActivity r2, p448w2.a<java.lang.Boolean> r3) {
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastSender.access$showCastRadioNotSupported$jd(r1, r2, r3)
                return
        }

        @java.lang.Deprecated
        public static void showCastVideoNotSupported(com.apple.android.music.player.mediarouter.cast.CastSender r1, com.apple.android.music.common.activity.BaseActivity r2, p448w2.a<java.lang.Boolean> r3) {
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player.mediarouter.cast.CastSender.access$showCastVideoNotSupported$jd(r1, r2, r3)
                return
        }

        @java.lang.Deprecated
        public static boolean tryConnectToCast(com.apple.android.music.player.mediarouter.cast.CastSender r0) {
                boolean r0 = com.apple.android.music.player.mediarouter.cast.CastSender.access$tryConnectToCast$jd(r0)
                return r0
        }
    }

    static {
            com.apple.android.music.player.mediarouter.cast.CastSender$Companion r0 = com.apple.android.music.player.mediarouter.cast.CastSender.Companion.$$INSTANCE
            com.apple.android.music.player.mediarouter.cast.CastSender.Companion = r0
            return
    }

    static /* synthetic */ J4.C1483x access$getMediaBrowser$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0) {
            J4.x r0 = super.getMediaBrowser()
            return r0
    }

    static /* synthetic */ void access$showCannotConnectCastContent$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1) {
            super.showCannotConnectCastContent(r1)
            return
    }

    static /* synthetic */ void access$showCannotConnectCastLiveRadio$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1) {
            super.showCannotConnectCastLiveRadio(r1)
            return
    }

    static /* synthetic */ void access$showCannotConnectCastVideo$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1) {
            super.showCannotConnectCastVideo(r1)
            return
    }

    static /* synthetic */ void access$showCastErrorMessage$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1, java.lang.String r2) {
            super.showCastErrorMessage(r1, r2)
            return
    }

    static /* synthetic */ void access$showCastNotSupported$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1, p448w2.a r2) {
            super.showCastNotSupported(r1, r2)
            return
    }

    static /* synthetic */ void access$showCastRadioNotSupported$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1, p448w2.a r2) {
            super.showCastRadioNotSupported(r1, r2)
            return
    }

    static /* synthetic */ void access$showCastVideoNotSupported$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1, p448w2.a r2) {
            super.showCastVideoNotSupported(r1, r2)
            return
    }

    static /* synthetic */ boolean access$tryConnectToCast$jd(com.apple.android.music.player.mediarouter.cast.CastSender r0) {
            boolean r0 = super.tryConnectToCast()
            return r0
    }

    private default boolean isMediaItemTypeAllowedToCast(int r1) {
            r0 = this;
            boolean r0 = p202ja.B.a()
            if (r0 != 0) goto L17
            java.util.Set r0 = com.apple.android.music.player.mediarouter.cast.CastSender.Companion.access$getNOT_CASTABLE_MEDIA_ITEM_TYPES$p()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L15
            goto L17
        L15:
            r0 = 0
            return r0
        L17:
            r0 = 1
            return r0
    }

    private default void preDisconnectFromChromecast(com.apple.android.music.common.activity.BaseActivity r1) {
            r0 = this;
            r1.getClass()
            return
    }

    private default void showCastNotSupported(com.apple.android.music.common.activity.BaseActivity r3, p448w2.a<java.lang.Boolean> r4, W7.d.c r5) {
            r2 = this;
            android.view.View r0 = r3.y0()
            com.apple.android.music.player.mediarouter.cast.h r1 = new com.apple.android.music.player.mediarouter.cast.h
            r1.<init>(r2, r3, r4)
            W7.d.f(r0, r5, r1)
            return
    }

    private static void showCastNotSupported$lambda$0(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1, p448w2.a r2, android.view.View r3) {
            r0.preDisconnectFromChromecast(r1)
            if (r2 == 0) goto La
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.accept(r0)
        La:
            return
    }

    static /* synthetic */ void w(com.apple.android.music.player.mediarouter.cast.CastSender r0, com.apple.android.music.common.activity.BaseActivity r1, p448w2.a r2, android.view.View r3) {
            showCastNotSupported$lambda$0(r0, r1, r2, r3)
            return
    }

    @Override // ia.a.c
    /* bridge */ /* synthetic */ default J4.C1483x getMediaBrowser() {
            r0 = this;
            J4.x r0 = super.getMediaBrowser()
            return r0
    }

    default void showCannotConnectCastContent(com.apple.android.music.common.activity.BaseActivity r4) {
            r3 = this;
            java.lang.String r3 = "activity"
            kotlin.jvm.internal.l.g(r4, r3)
            android.view.View r3 = r4.y0()
            W7.d$c r4 = W7.d.c.CHROMECAST_CANT_PLAY_GENERAL
            r0 = 0
            r1 = 0
            java.lang.String r2 = r4.g(r1, r0)
            W7.d.g(r3, r2, r4, r0, r1)
            return
    }

    default void showCannotConnectCastLiveRadio(com.apple.android.music.common.activity.BaseActivity r4) {
            r3 = this;
            java.lang.String r3 = "activity"
            kotlin.jvm.internal.l.g(r4, r3)
            android.view.View r3 = r4.y0()
            W7.d$c r4 = W7.d.c.CHROMECAST_CANT_PLAY_LIVE_RADIO
            r0 = 0
            r1 = 0
            java.lang.String r2 = r4.g(r1, r0)
            W7.d.g(r3, r2, r4, r0, r1)
            return
    }

    default void showCannotConnectCastVideo(com.apple.android.music.common.activity.BaseActivity r4) {
            r3 = this;
            java.lang.String r3 = "activity"
            kotlin.jvm.internal.l.g(r4, r3)
            android.view.View r3 = r4.y0()
            W7.d$c r4 = W7.d.c.CHROMECAST_CANT_PLAY_MUSIC_VIDEOS
            r0 = 0
            r1 = 0
            java.lang.String r2 = r4.g(r1, r0)
            W7.d.g(r3, r2, r4, r0, r1)
            return
    }

    default void showCastErrorMessage(com.apple.android.music.common.activity.BaseActivity r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r3 = "activity"
            kotlin.jvm.internal.l.g(r4, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 1
            r3.<init>(r0)
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            r1 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r1 = r4.getString(r1)
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.commerce.fragments.b$c r0 = I6.P.d(r3, r0)
            r1 = 2132017910(0x7f1402f6, float:1.9674112E38)
            java.lang.String r1 = r4.getString(r1)
            r0.f40223a = r1
            r0.f40224b = r5
            r0.f40225c = r3
            r4.l0(r0)
            return
    }

    default void showCastNotSupported(com.apple.android.music.common.activity.BaseActivity r2, p448w2.a<java.lang.Boolean> r3) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r2, r0)
            W7.d$c r0 = W7.d.c.CHROMECAST_ON_CANT_PLAY_GENERAL
            r1.showCastNotSupported(r2, r3, r0)
            return
    }

    default void showCastRadioNotSupported(com.apple.android.music.common.activity.BaseActivity r2, p448w2.a<java.lang.Boolean> r3) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r2, r0)
            W7.d$c r0 = W7.d.c.CHROMECAST_ON_CANT_PLAY_LIVE_RADIO
            r1.showCastNotSupported(r2, r3, r0)
            return
    }

    default void showCastVideoNotSupported(com.apple.android.music.common.activity.BaseActivity r2, p448w2.a<java.lang.Boolean> r3) {
            r1 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r2, r0)
            W7.d$c r0 = W7.d.c.CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS
            r1.showCastNotSupported(r2, r3, r0)
            return
    }

    default boolean tryConnectToCast() {
            r8 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            r1 = 0
            if (r0 != 0) goto L19
            lh.b r8 = p248lh.b.b()
            com.apple.android.music.common.event.UpsellEvent r0 = new com.apple.android.music.common.event.UpsellEvent
            r0.<init>()
            r8.f(r0)
            return r1
        L19:
            boolean r0 = r8 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 != 0) goto L2e
            com.apple.android.music.player.mediarouter.cast.CastSender.Companion.access$getTAG$p()
            java.lang.Class r8 = r8.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.d r8 = r0.b(r8)
            r8.h()
            return r1
        L2e:
            J4.x r0 = r8.getMediaBrowser()
            r2 = 1
            if (r0 == 0) goto L95
            r3 = r8
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            boolean r4 = r3.f41172x0
            if (r4 != 0) goto L95
            z3.y r0 = r0.i0()
            android.os.Bundle r0 = r0.f87167J
            if (r0 == 0) goto L95
            java.lang.String r4 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"
            boolean r5 = r0.getBoolean(r5)
            java.lang.String r6 = "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"
            int r6 = r0.getInt(r6)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r7 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            int r7 = r7.ordinal()
            if (r6 != r7) goto L60
            r6 = r2
            goto L61
        L60:
            r6 = r1
        L61:
            if (r5 == 0) goto L6b
            boolean r4 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.isAppleMusicLiveRadio(r4)
            if (r4 == 0) goto L6b
            r4 = r2
            goto L6c
        L6b:
            r4 = r1
        L6c:
            if (r5 != 0) goto L72
            if (r6 != 0) goto L72
            r6 = r2
            goto L73
        L72:
            r6 = r1
        L73:
            java.lang.String r7 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r0 = r0.getInt(r7)
            if (r4 != 0) goto L7d
            if (r6 == 0) goto L84
        L7d:
            boolean r4 = r8.isMediaItemTypeAllowedToCast(r0)
            if (r4 == 0) goto L84
            goto L95
        L84:
            r2 = 2
            if (r0 != r2) goto L8b
            r8.showCannotConnectCastVideo(r3)
            return r1
        L8b:
            if (r5 == 0) goto L91
            r8.showCannotConnectCastLiveRadio(r3)
            return r1
        L91:
            r8.showCannotConnectCastContent(r3)
            return r1
        L95:
            return r2
    }
}
