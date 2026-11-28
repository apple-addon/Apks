package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J)\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000f2\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u000fH\u0016J\b\u0010 \u001a\u00020\u000fH\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u000fH\u0016J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)H\u0002J\u001f\u0010*\u001a\u00020\u000f2\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;", "remoteQueueLoader", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "isInitialLoad", "", "filterAutoplay", "allowDuplicateItems", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "onRemoteQueueLoadComplete", "container", "Lcom/apple/android/music/model/CollectionItemView;", "queueItems", "", "(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueItemsInserted", "([Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueLoadFailed", "onRemoteQueueWasCleared", "onRemoteQueueDeviceSessionId", "deviceSessionId", "", "onAutoplayItemsInserted", "onContinuousPlaybackChanged", "enabled", "handleRadioStreamChanged", "radioStation", "Lcom/apple/android/music/model/RadioStation;", "handleRemoteQueueItems", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastRadioQueueSource implements com.apple.android.music.playback.queue.radio.source.RadioQueueSource, com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private boolean allowDuplicateItems;
    private boolean filterAutoplay;
    private boolean isInitialLoad;
    private final java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener> listeners;
    private final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader remoteQueueLoader;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource$Companion;", "", "<init>", "()V", "TAG", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1", f = "CastRadioQueueSource.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource this$0;

        public AnonymousClass1(com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1 r1 = new com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1
                com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1 r0 = (com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r1.label
                if (r0 != 0) goto L15
                p020ai.r.b(r2)
                com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource r1 = r1.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1 = com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource.access$getRemoteQueueLoader$p(r1)
                r1.startLoading()
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L15:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    static {
            com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$Companion r0 = new com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource.Companion = r0
            r0 = 8
            com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource.$stable = r0
            java.lang.String r0 = "CastRadioQueueSource"
            com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource.TAG = r0
            return
    }

    public CastRadioQueueSource(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r2) {
            r1 = this;
            java.lang.String r0 = "remoteQueueLoader"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.remoteQueueLoader = r2
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.listeners = r0
            r0 = 1
            r1.isInitialLoad = r0
            r1.allowDuplicateItems = r0
            r2.addListener(r1)
            return
    }

    public static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader access$getRemoteQueueLoader$p(com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource r0) {
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r0.remoteQueueLoader
            return r0
    }

    private final void handleRadioStreamChanged(com.apple.android.music.model.RadioStation r2) {
            r1 = this;
            com.apple.android.music.playback.model.RadioMediaItem r0 = new com.apple.android.music.playback.model.RadioMediaItem
            com.apple.android.music.playback.model.PlayerRadioStation r2 = com.apple.android.music.playback.queue.UtilsKt.convertToPlaybackRadioStation(r2)
            r0.<init>(r2)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r2 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            r0.setStreamType(r2)
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r1 = r1.listeners
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r2 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r2
            r2.onRadioStreamItemChanged(r0)
            goto L16
        L26:
            return
    }

    private final void handleRemoteQueueItems(com.apple.android.music.model.CollectionItemView[] r6) {
            r5 = this;
            if (r6 == 0) goto L3f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r6.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L17
            r3 = r6[r2]
            boolean r4 = r3 instanceof com.apple.android.music.model.PlaybackItem
            if (r4 == 0) goto L14
            r0.add(r3)
        L14:
            int r2 = r2 + 1
            goto L9
        L17:
            java.util.ArrayList r6 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r0, r1)
            r6.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L26:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.model.PlaybackItem r1 = (com.apple.android.music.model.PlaybackItem) r1
            com.apple.android.music.playback.model.StoreMediaItem r1 = com.apple.android.music.playback.model.StoreMediaItemConverter.fromPlaybackItem(r1)
            r6.add(r1)
            goto L26
        L3a:
            java.util.List r6 = p042bi.v.M0(r6)
            goto L41
        L3f:
            bi.x r6 = p042bi.x.f36258a
        L41:
            boolean r0 = r5.filterAutoplay
            if (r0 == 0) goto L68
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L50:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L67
            java.lang.Object r1 = r6.next()
            r2 = r1
            com.apple.android.music.playback.model.StoreMediaItem r2 = (com.apple.android.music.playback.model.StoreMediaItem) r2
            boolean r2 = r2.isFromContinuousPlayback()
            if (r2 == 0) goto L50
            r0.add(r1)
            goto L50
        L67:
            r6 = r0
        L68:
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r0 = r5.listeners
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L70:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L80
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r1 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r1
            r1.onItemsFetched(r6)
            goto L70
        L80:
            boolean r6 = r5.allowDuplicateItems
            if (r6 != 0) goto L87
            r6 = 1
            r5.allowDuplicateItems = r6
        L87:
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void addListener(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r1 = r1.listeners
            r1.add(r2)
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void fetchItemsIfNeeded() {
            r10 = this;
            r0 = 1
            boolean r1 = r10.isInitialLoad
            if (r1 == 0) goto L8f
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1 = r10.remoteQueueLoader
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = r1.loadState()
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r2 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOAD_COMPLETE
            r3 = 0
            if (r1 != r2) goto L12
            r1 = r0
            goto L13
        L12:
            r1 = r3
        L13:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r2 = r10.remoteQueueLoader
            com.apple.android.music.model.CollectionItemView r2 = r2.container()
            if (r2 == 0) goto L25
            int r2 = r2.getContentType()
            r4 = 9
            if (r2 != r4) goto L25
            r2 = r0
            goto L26
        L25:
            r2 = r3
        L26:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r4 = r10.remoteQueueLoader
            com.apple.android.music.model.CollectionItemView[] r4 = r4.queueItems()
            r5 = 0
            if (r4 == 0) goto L4b
            int r6 = r4.length
            r7 = r3
        L31:
            if (r7 >= r6) goto L45
            r8 = r4[r7]
            boolean r9 = r8 instanceof com.apple.android.music.model.PlaybackItem
            if (r9 == 0) goto L43
            com.apple.android.music.model.PlaybackItem r8 = (com.apple.android.music.model.PlaybackItem) r8
            boolean r8 = r8.isContinuousPlayback()
            if (r8 == 0) goto L43
            r4 = r0
            goto L46
        L43:
            int r7 = r7 + r0
            goto L31
        L45:
            r4 = r3
        L46:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L4c
        L4b:
            r4 = r5
        L4c:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.l.c(r4, r6)
            r10.filterAutoplay = r7
            if (r1 == 0) goto L83
            if (r2 != 0) goto L5e
            boolean r1 = kotlin.jvm.internal.l.c(r4, r6)
            if (r1 == 0) goto L83
        L5e:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1 = r10.remoteQueueLoader
            com.apple.android.music.model.CollectionItemView r1 = r1.container()
            boolean r2 = r1 instanceof com.apple.android.music.model.RadioStation
            if (r2 == 0) goto L6b
            r5 = r1
            com.apple.android.music.model.RadioStation r5 = (com.apple.android.music.model.RadioStation) r5
        L6b:
            if (r5 == 0) goto L77
            boolean r1 = r5.isLiveRadio()
            if (r1 != r0) goto L77
            r10.handleRadioStreamChanged(r5)
            goto L80
        L77:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r10.remoteQueueLoader
            com.apple.android.music.model.CollectionItemView[] r0 = r0.queueItems()
            r10.handleRemoteQueueItems(r0)
        L80:
            r10.isInitialLoad = r3
            return
        L83:
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1 r1 = new com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1
            r1.<init>(r10, r5)
            Nj.C1699g.d(r0, r1)
        L8f:
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public boolean getDuplicatesAllowed() {
            r0 = this;
            boolean r0 = r0.allowDuplicateItems
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType getSourceType() {
            r0 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.CAST
            return r0
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onAutoplayItemsInserted() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onContinuousPlaybackChanged(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L5
            r1 = 0
            r0.allowDuplicateItems = r1
        L5:
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueDeviceSessionId(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "deviceSessionId"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueItemsInserted(com.apple.android.music.model.CollectionItemView[] r2) {
            r1 = this;
            boolean r0 = r1.isInitialLoad
            if (r0 == 0) goto L5
            return
        L5:
            r1.handleRemoteQueueItems(r2)
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueLoadComplete(com.apple.android.music.model.CollectionItemView r3, com.apple.android.music.model.CollectionItemView[] r4) {
            r2 = this;
            if (r3 == 0) goto L5
            r3.getContentType()
        L5:
            r0 = 0
            r2.isInitialLoad = r0
            if (r3 == 0) goto L2b
            int r0 = r3.getContentType()
            r1 = 9
            if (r0 != r1) goto L2b
            boolean r0 = r3 instanceof com.apple.android.music.model.RadioStation
            if (r0 == 0) goto L19
            com.apple.android.music.model.RadioStation r3 = (com.apple.android.music.model.RadioStation) r3
            goto L1a
        L19:
            r3 = 0
        L1a:
            if (r3 == 0) goto L27
            boolean r0 = r3.isLiveRadio()
            r1 = 1
            if (r0 != r1) goto L27
            r2.handleRadioStreamChanged(r3)
            return
        L27:
            r2.handleRemoteQueueItems(r4)
            return
        L2b:
            if (r3 == 0) goto L30
            r3.getContentType()
        L30:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r3 = r2.remoteQueueLoader
            r3.removeListener(r2)
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueLoadFailed() {
            r3 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r3.remoteQueueLoader
            r0.removeListener(r3)
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r3 = r3.listeners
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L24
            java.lang.Object r0 = r3.next()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r0 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r0
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Remote Queue load failed"
            r1.<init>(r2)
            r0.onSourceError(r1)
            goto Ld
        L24:
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueWasCleared() {
            r1 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r1.remoteQueueLoader
            r0.removeListener(r1)
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void release() {
            r1 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r1.remoteQueueLoader
            r0.removeListener(r1)
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void removeListener(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r1 = r1.listeners
            r1.remove(r2)
            return
    }
}
