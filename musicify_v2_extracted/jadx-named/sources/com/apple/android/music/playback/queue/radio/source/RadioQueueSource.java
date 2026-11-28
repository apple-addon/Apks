package com.apple.android.music.playback.queue.radio.source;

import android.database.Cursor;
import com.apple.android.music.playback.model.MusicKitError;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "", "addListener", "", "listener", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "SourceType", "ConfigInformationProvider", "Listener", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface RadioQueueSource {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0017H&J\n\u0010\u0018\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\u0019\u001a\u00020\u000eH&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u000eH&J\b\u0010\u001e\u001a\u00020\u000eH&¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;", "", "getStartItemIndex", "", "getCurrentIndex", "getRemovedTracksCount", "getCursor", "Landroid/database/Cursor;", "getMediaPlayerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "getStationId", "", "getStationHash", "isMatch", "", "isContinuePlayback", "getDeviceForwarded", "getInitialReasonType", "getReasonType", "getMaxRetryCount", "getMinTracksToMaintain", "getRequestMaxQueueSize", "getCancellationContext", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;", "getContainerId", "shouldFetchMoreTracks", "getNumTracksToFetch", "playbackQueueManager", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "hasStreamItem", "isLiveRadio", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface ConfigInformationProvider {
        PlaybackQueueItemProvider.CancellationContext getCancellationContext();

        String getContainerId();

        int getCurrentIndex();

        Cursor getCursor();

        String getDeviceForwarded();

        int getInitialReasonType();

        int getMaxRetryCount();

        MediaPlayerContext getMediaPlayerContext();

        int getMinTracksToMaintain();

        int getNumTracksToFetch();

        int getReasonType();

        int getRemovedTracksCount();

        int getRequestMaxQueueSize();

        int getStartItemIndex();

        String getStationHash();

        String getStationId();

        boolean hasStreamItem();

        boolean isContinuePlayback();

        boolean isLiveRadio();

        boolean isMatch();

        PlaybackQueueManager playbackQueueManager();

        boolean shouldFetchMoreTracks();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0006\u001a\u00020\u00032\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b0\bH&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\tH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0014\u0010\u0012\u001a\u00020\u00032\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "", "onRadioStreamItemChanged", "", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "onStationTrackInfoChanged", "trackInfo", "", "", "onStationIdChanged", "stationId", "onStationHashChanged", "stationHash", "onItemsFetched", "items", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "onSourceError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "notifyMusickitError", "musicKitError", "Lcom/apple/android/music/playback/model/MusicKitError;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface Listener {
        void notifyMusickitError(MusicKitError musicKitError);

        void onItemsFetched(List<StoreMediaItem> items);

        void onRadioStreamItemChanged(RadioMediaItem streamItem);

        void onSourceError(Exception e10);

        void onStationHashChanged(String stationHash);

        void onStationIdChanged(String stationId);

        void onStationTrackInfoChanged(Map<String, ? extends Map<?, ?>> trackInfo);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "LOCAL", "CAST", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum SourceType {
        LOCAL(0),
        CAST(1);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        SourceType(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<SourceType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    void addListener(Listener listener);

    void fetchItemsIfNeeded();

    boolean getDuplicatesAllowed();

    SourceType getSourceType();

    void release();

    void removeListener(Listener listener);
}
