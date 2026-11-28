package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "", "addListener", "", "listener", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "SourceType", "ConfigInformationProvider", "Listener", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RadioQueueSource {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0017H&J\n\u0010\u0018\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\u0019\u001a\u00020\u000eH&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u000eH&J\b\u0010\u001e\u001a\u00020\u000eH&¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;", "", "getStartItemIndex", "", "getCurrentIndex", "getRemovedTracksCount", "getCursor", "Landroid/database/Cursor;", "getMediaPlayerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "getStationId", "", "getStationHash", "isMatch", "", "isContinuePlayback", "getDeviceForwarded", "getInitialReasonType", "getReasonType", "getMaxRetryCount", "getMinTracksToMaintain", "getRequestMaxQueueSize", "getCancellationContext", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;", "getContainerId", "shouldFetchMoreTracks", "getNumTracksToFetch", "playbackQueueManager", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "hasStreamItem", "isLiveRadio", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ConfigInformationProvider {
        com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext getCancellationContext();

        java.lang.String getContainerId();

        int getCurrentIndex();

        android.database.Cursor getCursor();

        java.lang.String getDeviceForwarded();

        int getInitialReasonType();

        int getMaxRetryCount();

        com.apple.android.music.playback.player.MediaPlayerContext getMediaPlayerContext();

        int getMinTracksToMaintain();

        int getNumTracksToFetch();

        int getReasonType();

        int getRemovedTracksCount();

        int getRequestMaxQueueSize();

        int getStartItemIndex();

        java.lang.String getStationHash();

        java.lang.String getStationId();

        boolean hasStreamItem();

        boolean isContinuePlayback();

        boolean isLiveRadio();

        boolean isMatch();

        com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager();

        boolean shouldFetchMoreTracks();
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0006\u001a\u00020\u00032\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b0\bH&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\tH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0014\u0010\u0012\u001a\u00020\u00032\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "", "onRadioStreamItemChanged", "", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "onStationTrackInfoChanged", "trackInfo", "", "", "onStationIdChanged", "stationId", "onStationHashChanged", "stationHash", "onItemsFetched", "items", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "onSourceError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "notifyMusickitError", "musicKitError", "Lcom/apple/android/music/playback/model/MusicKitError;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        void notifyMusickitError(com.apple.android.music.playback.model.MusicKitError r1);

        void onItemsFetched(java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r1);

        void onRadioStreamItemChanged(com.apple.android.music.playback.model.RadioMediaItem r1);

        void onSourceError(java.lang.Exception r1);

        void onStationHashChanged(java.lang.String r1);

        void onStationIdChanged(java.lang.String r1);

        void onStationTrackInfoChanged(java.util.Map<java.lang.String, ? extends java.util.Map<?, ?>> r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "LOCAL", "CAST", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum SourceType extends java.lang.Enum<com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType[] $VALUES = null;
        public static final com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType CAST = null;
        public static final com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType LOCAL = null;
        private final int value;

        private static final /* synthetic */ com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType[] $values() {
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.LOCAL
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r1 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.CAST
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType[] r0 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType
                java.lang.String r1 = "LOCAL"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.LOCAL = r0
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType
                java.lang.String r1 = "CAST"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.CAST = r0
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType[] r0 = $values()
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.$ENTRIES = r0
                return
        }

        private SourceType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType> getEntries() {
                hi.a r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType> r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r1 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType) r1
                return r1
        }

        public static com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType[] values() {
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType[] r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType[] r0 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType[]) r0
                return r0
        }

        public final int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    void addListener(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener r1);

    void fetchItemsIfNeeded();

    boolean getDuplicatesAllowed();

    com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType getSourceType();

    void release();

    void removeListener(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener r1);
}
