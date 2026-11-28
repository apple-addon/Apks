package com.apple.android.music.playback;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\r\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010\u001fJ\u001f\u0010'\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0011H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010=\u001a\u00020 H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010@\u001a\u00020 H\u0016¢\u0006\u0004\bA\u0010?R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;", "Lcom/apple/android/music/playback/BrowserMediaProvider;", "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "id", "title", "Lz3/w;", "createPlayableMediaItem", "(Ljava/lang/String;Ljava/lang/String;)Lz3/w;", "parentId", "", "canProvideMediaForParentId", "(Ljava/lang/String;)Z", "", "provideMediaForParentId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/playback/controller/MediaPlayerController;", "playerController", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "previousItem", "currentItem", "", "onCurrentItemChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V", "onMetadataUpdated", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V", "onPlayerStateRestored", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V", "", "previousState", "currentState", "onPlaybackStateChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V", "onPlaybackStateUpdated", "buffering", "onBufferingStateChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V", "queueItem", "", "endPosition", "onItemEnded", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V", "playbackQueueItems", "onPlaybackQueueChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;", "playbackQueueItemsAdded", "onPlaybackQueueItemsAdded", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V", "Lcom/apple/android/music/playback/model/MediaPlayerException;", "error", "onPlaybackError", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V", "Lcom/apple/android/music/playback/queue/PlaybackModeContainer;", "playbackModeContainer", "onPlaybackModeChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V", "currentRepeatMode", "onPlaybackRepeatModeChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V", "currentShuffleMode", "onPlaybackShuffleModeChanged", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "recentlyPlayedItem", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlyPlayedMediaProvider implements com.apple.android.music.playback.BrowserMediaProvider, com.apple.android.music.playback.controller.MediaPlayerController.Listener {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.RecentlyPlayedMediaProvider.Companion Companion = null;
    public static final java.lang.String MEDIA_ID_RECENTS_ROOT = "__RECENTS_ROOT__";
    private static final java.lang.String TAG = null;
    private final android.content.Context context;
    private com.apple.android.music.playback.model.PlayerQueueItem recentlyPlayedItem;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider$Companion;", "", "<init>", "()V", "MEDIA_ID_RECENTS_ROOT", "", "TAG", "getTAG", "()Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.String getTAG() {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.playback.RecentlyPlayedMediaProvider.access$getTAG$cp()
                return r0
        }
    }

    static {
            com.apple.android.music.playback.RecentlyPlayedMediaProvider$Companion r0 = new com.apple.android.music.playback.RecentlyPlayedMediaProvider$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.RecentlyPlayedMediaProvider.Companion = r0
            r0 = 8
            com.apple.android.music.playback.RecentlyPlayedMediaProvider.$stable = r0
            java.lang.String r0 = "RecentlyPlayedMediaProvider"
            com.apple.android.music.playback.RecentlyPlayedMediaProvider.TAG = r0
            return
    }

    public RecentlyPlayedMediaProvider(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.context = r2
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.RecentlyPlayedMediaProvider.TAG
            return r0
    }

    private final p509z3.C7059w createPlayableMediaItem(java.lang.String r9, java.lang.String r10) {
            r8 = this;
            r8 = 0
            if (r9 != 0) goto L4
            goto L6
        L4:
            if (r10 != 0) goto L7
        L6:
            return r8
        L7:
            z3.y$a r0 = new z3.y$a
            r0.<init>()
            r0.f87203a = r10
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r0.f87220s = r10
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r0.f87219r = r10
            r0.f87215n = r8
            z3.t r8 = new z3.t
            r10 = 0
            r8.<init>(r10)
            r0.f87211i = r8
            z3.y r6 = new z3.y
            r6.<init>(r0)
            z3.w$c$a r8 = new z3.w$c$a
            r8.<init>()
            Uf.m0 r10 = Uf.m0.f22823g
            Uf.E$b r10 = Uf.E.f22670b
            Uf.l0 r10 = Uf.l0.f22820e
            java.util.List r10 = java.util.Collections.EMPTY_LIST
            Uf.l0 r10 = Uf.l0.f22820e
            z3.w$f$a r10 = new z3.w$f$a
            r10.<init>()
            z3.w$h r7 = p509z3.C7059w.h.f87090d
            z3.w r1 = new z3.w
            z3.w$d r3 = new z3.w$d
            r3.<init>(r8)
            z3.w$f r5 = new z3.w$f
            r5.<init>(r10)
            r4 = 0
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public boolean canProvideMediaForParentId(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "parentId"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 0
            java.lang.String r0 = "__RECENTS_ROOT__"
            boolean r1 = Gj.w.E(r2, r0, r1)
            return r1
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onBufferingStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, boolean r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onCurrentItemChanged(com.apple.android.music.playback.controller.MediaPlayerController r5, com.apple.android.music.playback.model.PlayerQueueItem r6, com.apple.android.music.playback.model.PlayerQueueItem r7) {
            r4 = this;
            java.lang.String r6 = "playerController"
            kotlin.jvm.internal.l.g(r5, r6)
            com.apple.android.music.playback.model.PlayerQueueItem r6 = r4.recentlyPlayedItem
            r0 = -1
            if (r6 == 0) goto L10
            long r2 = r6.getPlaybackQueueId()
            goto L11
        L10:
            r2 = r0
        L11:
            if (r7 == 0) goto L17
            long r0 = r7.getPlaybackQueueId()
        L17:
            int r5 = r5.getRepeatMode()
            if (r5 == 0) goto L1f
            r5 = 1
            goto L20
        L1f:
            r5 = 0
        L20:
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 != 0) goto L27
            if (r5 != 0) goto L27
            return
        L27:
            r4.recentlyPlayedItem = r7
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onItemEnded(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "queueItem"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onMetadataUpdated(com.apple.android.music.playback.controller.MediaPlayerController r5, com.apple.android.music.playback.model.PlayerQueueItem r6) {
            r4 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "currentItem"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r4.recentlyPlayedItem
            if (r0 == 0) goto L13
            long r0 = r0.getPlaybackQueueId()
            goto L15
        L13:
            r0 = -1
        L15:
            long r2 = r6.getPlaybackQueueId()
            int r5 = r5.getRepeatMode()
            if (r5 == 0) goto L21
            r5 = 1
            goto L22
        L21:
            r5 = 0
        L22:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L29
            if (r5 != 0) goto L29
            return
        L29:
            r4.recentlyPlayedItem = r6
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackError(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.MediaPlayerException r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackQueueChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, java.util.List<? extends com.apple.android.music.playback.model.PlayerQueueItem> r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "playbackQueueItems"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackQueueItemsAdded(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "playbackQueueItemsAdded"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackRepeatModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackShuffleModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2, int r3) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackStateUpdated(com.apple.android.music.playback.controller.MediaPlayerController r1) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlayerStateRestored(com.apple.android.music.playback.controller.MediaPlayerController r1) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public java.lang.Object provideMediaForParentId(java.lang.String r3, kotlin.coroutines.Continuation<? super java.util.List<p509z3.C7059w>> r4) {
            r2 = this;
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r2.recentlyPlayedItem
            bi.x r4 = p042bi.x.f36258a
            if (r3 == 0) goto L35
            r0 = 0
            if (r3 == 0) goto Le
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r3.getItem()
            goto Lf
        Le:
            r3 = r0
        Lf:
            if (r3 != 0) goto L12
            goto L35
        L12:
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r2.recentlyPlayedItem
            if (r3 == 0) goto L1b
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r3.getItem()
            goto L1c
        L1b:
            r3 = r0
        L1c:
            if (r3 == 0) goto L23
            java.lang.String r1 = r3.getPlaybackStoreId()
            goto L24
        L23:
            r1 = r0
        L24:
            if (r3 == 0) goto L2a
            java.lang.String r0 = r3.getTitle()
        L2a:
            z3.w r2 = r2.createPlayableMediaItem(r1, r0)
            if (r2 == 0) goto L35
            java.util.List r2 = Bd.c.l(r2)
            return r2
        L35:
            return r4
    }
}
