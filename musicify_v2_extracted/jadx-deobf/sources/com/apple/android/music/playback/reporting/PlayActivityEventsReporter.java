package com.apple.android.music.playback.reporting;

import android.content.Context;
import android.content.pm.PackageManager;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.player.MediaPlayer;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.Format;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import p086Dk.EnumC0910a;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayActivityEventsReporter {
    private static final int MINIMUM_TIME_TOLERANCE = 500;
    public static final String PLAYACTIVITY_FEATURENAME_MESSAGES_SHARE = "Messages_Share";
    private static final String PLAYACTIVITY_FEATURENAME_NOWPLAYING = "now_playing";
    public static final String PLAYACTIVITY_FEATURENAME_SOCIAL_SHARE = "Social_Share";
    private static final String TAG = "PlayActivityEventsReporter";
    private static final String TRANSIENT_FEATURE_NAME = "transient";
    private static PlayActivityEventsReporter sInstance;
    private String clientAppPackageName;
    private String clientAppVersion;
    private PlayActivityEventBuilder hlsLastEvent;
    private boolean isPronunciationDisplayed;
    private boolean isTranslationDisplayed;
    private PlayActivityEventBuilder lastStartEventBuilder;
    private CopyOnWriteArrayList<Listener> listeners;
    private PlayActivityEventBuilder lyricsLastEvent;
    private WeakReference<PlaybackQueueManager> playbackQueueManager;
    private PlayActivityEvent prevPlayStartEvent;
    private PlayActivityEvent previousEvent;
    private long startTime = 0;
    private long endBeforePauseTime = 0;
    private long lastStartEventPeriodId = 0;
    private int vocalAttenuationState = 2;
    private int vocalAttenuationDuration = 0;
    private long preSkipScreenTime = 0;
    private long lyricsStartViewingTimestamp = 0;
    HashMap<Long, Format> formatChangesByPid = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onTimeMetaDataPlayEndEventFired(long j10, boolean z10);
    }

    public PlayActivityEventsReporter() {
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        this.clientAppPackageName = context.getPackageName();
        try {
            this.clientAppVersion = context.getPackageManager().getPackageInfo(this.clientAppPackageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private synchronized void addEvent(PlayActivityEventBuilder playActivityEventBuilder) {
        addEvent(playActivityEventBuilder, true);
    }

    private String getContainerIdFromBuilder(PlayActivityEventBuilder playActivityEventBuilder) {
        long j10 = playActivityEventBuilder.containerAdamId;
        if (j10 != 0) {
            return String.valueOf(j10);
        }
        String str = playActivityEventBuilder.playlistGlobalId;
        if (str != null) {
            return str;
        }
        String str2 = playActivityEventBuilder.stationId;
        if (str2 != null) {
            return str2;
        }
        long j11 = playActivityEventBuilder.playlistCloudId;
        if (j11 != 0) {
            return Long.valueOf(j11).toString();
        }
        String str3 = playActivityEventBuilder.containerCloudAlbumId;
        if (str3 != null) {
            return str3;
        }
        return null;
    }

    private String getContainerIdFromEvent(PlayActivityEvent playActivityEvent) {
        long j10 = playActivityEvent.containerAdamId;
        if (j10 != 0) {
            return String.valueOf(j10);
        }
        String str = playActivityEvent.playlistGlobalId;
        if (str != null) {
            return str;
        }
        String str2 = playActivityEvent.stationId;
        if (str2 != null) {
            return str2;
        }
        long j11 = playActivityEvent.playlistCloudId;
        if (j11 != 0) {
            return Long.valueOf(j11).toString();
        }
        String str3 = playActivityEvent.containerCloudAlbumId;
        if (str3 != null) {
            return str3;
        }
        return null;
    }

    private long getDisplayType(boolean z10, LyricsSongInfo lyricsSongInfo) {
        if (z10 || lyricsSongInfo.getAvailableTiming() != EnumC0910a.Line) {
            return (z10 || lyricsSongInfo.getAvailableTiming() != EnumC0910a.Word) ? 1L : 3L;
        }
        return 2L;
    }

    public static synchronized PlayActivityEventsReporter getInstance() {
        try {
            if (sInstance == null) {
                sInstance = new PlayActivityEventsReporter();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    private long getPeriodIdForItemAtIndex(int i10) {
        PlayerQueueItem itemAtIndex;
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager.get();
        if (playbackQueueManager == null || (itemAtIndex = playbackQueueManager.getItemAtIndex(i10)) == null) {
            return 0L;
        }
        return itemAtIndex.getPlaybackQueueId();
    }

    private boolean isOffline(MediaPlayerContext mediaPlayerContext) {
        return !mediaPlayerContext.getConnectivityChecker().isConnectedToInternet();
    }

    private void populateFieldsPlayEvent(PlayActivityEventBuilder playActivityEventBuilder) {
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        playActivityEventBuilder.itemStartPosition(this.startTime);
        playActivityEventBuilder.itemLyricsId(null);
        playActivityEventBuilder.subscriptionEnabled(mediaPlayerContextCreatePlayerContext.isSubscriptionEnabled());
        playActivityEventBuilder.privateEnabled(MediaPlaybackPreferences.getInstance().isPrivateListeningEnabled());
        playActivityEventBuilder.offline(isOffline(mediaPlayerContextCreatePlayerContext));
        playActivityEventBuilder.storeFrontId(mediaPlayerContextCreatePlayerContext.getStoreFront());
        playActivityEventBuilder.clientAppPackageName = this.clientAppPackageName;
        playActivityEventBuilder.clientAppVersion = this.clientAppVersion;
    }

    public static void recordPlayActivityEvent(PlayActivityEvent playActivityEvent) {
        ReportingServiceApi26.enqueueWork(playActivityEvent);
    }

    private void setDurationHLS(MediaPlayer mediaPlayer, PlayActivityEventBuilder playActivityEventBuilder) {
        int i10 = playActivityEventBuilder.itemType;
        if (i10 == 4 || i10 == 7) {
            playActivityEventBuilder.itemDuration(mediaPlayer.isLiveStream() ? 0L : mediaPlayer.getDuration());
        }
    }

    private void setVocalAttenuationFields(MediaPlayer mediaPlayer, PlayActivityEventBuilder playActivityEventBuilder) {
        playActivityEventBuilder.attenuationAvailable(0);
        playActivityEventBuilder.vocalAttenuationDurationMs(this.vocalAttenuationDuration);
    }

    private void updateEndPlayEventStartPosition(PlayActivityEventBuilder playActivityEventBuilder) {
        PlayActivityEvent playActivityEvent;
        if (playActivityEventBuilder.itemType == 9 || (playActivityEvent = this.previousEvent) == null || playActivityEvent.eventType != 0) {
            return;
        }
        playActivityEventBuilder.itemStartPosition(playActivityEvent.itemEndPosition);
    }

    public void addEndPlayEventManualPlayback(MediaPlayer mediaPlayer, int i10, long j10, boolean z10, byte[] bArr, int i11) {
        PlayActivityEventBuilder playActivityEventBuilder = this.lastStartEventBuilder;
        if (playActivityEventBuilder == null) {
            return;
        }
        playActivityEventBuilder.eventType(0);
        this.lastStartEventBuilder.itemEndPosition(j10);
        this.lastStartEventBuilder.eventEndReasonType(i10);
        if (bArr != null) {
            this.lastStartEventBuilder.timeMetadata(bArr);
        }
        if (i11 >= 0) {
            mediaPlayer.populatePlayActivityEventForIndex(this.lastStartEventBuilder, i11);
        }
        PlaybackFormat playbackFormatFromFormat = this.formatChangesByPid.containsKey(Long.valueOf(this.lastStartEventPeriodId)) ? PlaybackFormat.fromFormat(this.formatChangesByPid.get(Long.valueOf(this.lastStartEventPeriodId))) : null;
        PlaybackFormat currentPlaybackFormat = mediaPlayer.getCurrentPlaybackFormat();
        if (playbackFormatFromFormat != null) {
            playbackFormatFromFormat.toString();
        }
        if (currentPlaybackFormat != null) {
            currentPlaybackFormat.toString();
        }
        PlayActivityEventBuilder playActivityEventBuilder2 = this.lastStartEventBuilder;
        if (playbackFormatFromFormat == null) {
            playbackFormatFromFormat = currentPlaybackFormat;
        }
        playActivityEventBuilder2.setAudioQualityProvided(playbackFormatFromFormat);
        PlayActivityEventBuilder playActivityEventBuilder3 = this.lastStartEventBuilder;
        playActivityEventBuilder3.setAudioQualityTargeted(mediaPlayer.getTargetedPlaybackFormat(playActivityEventBuilder3.itemSubscriptionId));
        populateFieldsPlayEvent(this.lastStartEventBuilder);
        setDurationHLS(mediaPlayer, this.lastStartEventBuilder);
        if (!z10) {
            updateEndPlayEventStartPosition(this.lastStartEventBuilder);
        }
        setVocalAttenuationFields(mediaPlayer, this.lastStartEventBuilder);
        addEvent(this.lastStartEventBuilder);
        this.lastStartEventBuilder = null;
    }

    public void addEndPlayEventSameQueue(MediaPlayer mediaPlayer, int i10, long j10, boolean z10, byte[] bArr, int i11) {
        addEndPlayEventSameQueue(mediaPlayer, i10, this.startTime, j10, z10, bArr, i11);
    }

    public void addListener(Listener listener) {
        if (this.listeners == null) {
            this.listeners = new CopyOnWriteArrayList<>();
        }
        this.listeners.add(listener);
    }

    public void addLyricsPlayEvent(LyricsSongInfo lyricsSongInfo, long j10, long j11, int i10, boolean z10) {
        addLyricsPlayEvent(lyricsSongInfo, j10, j11, i10, z10, PLAYACTIVITY_FEATURENAME_NOWPLAYING);
    }

    public void addStartPlayEvent(MediaPlayer mediaPlayer, long j10, long j11, boolean z10, PlayerQueueItem playerQueueItem) {
        PlayerMediaItem item;
        this.endBeforePauseTime = 0L;
        this.vocalAttenuationDuration = 0;
        PlayActivityEventBuilder playActivityEventBuilder = new PlayActivityEventBuilder();
        playActivityEventBuilder.eventType(1);
        mediaPlayer.populatePlayActivityEventForIndex(playActivityEventBuilder, mediaPlayer.getPlaybackQueueIndex());
        if (z10) {
            this.startTime = 0L;
            PlayerQueueItem currentItem = mediaPlayer.getCurrentItem();
            if (currentItem != null && (item = currentItem.getItem()) != null && item.shouldBookmarkPlayPosition()) {
                this.startTime = j10;
                if (j10 <= 500) {
                    this.startTime = 0L;
                }
            }
        } else if (j11 != -1) {
            PlayActivityEventBuilder playActivityEventBuilder2 = this.lastStartEventBuilder;
            if (playActivityEventBuilder2 != null) {
                this.startTime = j11;
                this.endBeforePauseTime = playActivityEventBuilder2.itemEndPosition;
            } else {
                this.startTime = 0L;
            }
        } else {
            this.startTime = j10;
            if (j10 <= 500) {
                this.startTime = 0L;
            }
        }
        populateFieldsPlayEvent(playActivityEventBuilder);
        this.lastStartEventBuilder = playActivityEventBuilder;
        this.lastStartEventPeriodId = playerQueueItem != null ? playerQueueItem.getPlaybackQueueId() : 0L;
        addEvent(playActivityEventBuilder);
        mediaPlayer.getCurrentPosition();
    }

    public void addTimedMetadataEvent(MediaPlayer mediaPlayer, long j10, boolean z10, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        PlayActivityEventBuilder playActivityEventBuilder = this.lastStartEventBuilder;
        if (playActivityEventBuilder != null) {
            String str = playActivityEventBuilder.stationId;
            this.hlsLastEvent = playActivityEventBuilder;
        }
        if (this.hlsLastEvent != null) {
            int i10 = playActivityEventBuilder != null ? playActivityEventBuilder.itemType : 7;
            long j11 = mediaPlayer.isLiveStream() ? 0L : this.hlsLastEvent.itemStartPosition;
            if (!mediaPlayer.isLiveStream()) {
                long j12 = this.endBeforePauseTime;
                j10 = j12 == 0 ? this.hlsLastEvent.itemEndPosition + j10 : j12 + j10;
            }
            String str2 = this.hlsLastEvent.stationId;
            mediaPlayer.isLiveStream();
            this.hlsLastEvent.eventType(0);
            this.hlsLastEvent.timeMetadata(bArr);
            this.hlsLastEvent.itemType(7);
            this.hlsLastEvent.eventEndReasonType(0);
            this.hlsLastEvent.itemStartPosition(j11);
            this.hlsLastEvent.itemEndPosition(j10);
            setDurationHLS(mediaPlayer, this.hlsLastEvent);
            if (!z10) {
                updateEndPlayEventStartPosition(this.hlsLastEvent);
            }
            setVocalAttenuationFields(mediaPlayer, this.hlsLastEvent);
            addEvent(this.hlsLastEvent);
            CopyOnWriteArrayList<Listener> copyOnWriteArrayList = this.listeners;
            if (copyOnWriteArrayList != null) {
                Iterator<Listener> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().onTimeMetaDataPlayEndEventFired(j10, z10);
                }
            }
            PlayActivityEventBuilder playActivityEventBuilder2 = this.lastStartEventBuilder;
            if (playActivityEventBuilder2 != null) {
                playActivityEventBuilder2.itemType(i10);
            }
        }
    }

    public void onPlaybackAudioVariantChanged(MediaPlayer mediaPlayer, int i10, long j10, Format format, Format format2) {
        Objects.toString(format2);
        this.formatChangesByPid.put(Long.valueOf(j10), format2);
    }

    public void removeListener(Listener listener) {
        CopyOnWriteArrayList<Listener> copyOnWriteArrayList = this.listeners;
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.remove(listener);
    }

    public void resetStartEvent() {
        this.lastStartEventBuilder = null;
    }

    public void setIsPronunciationDisplayed(boolean z10) {
        this.isPronunciationDisplayed = z10;
    }

    public void setIsTranslationDisplayed(boolean z10) {
        this.isTranslationDisplayed = z10;
    }

    public void setPlaybackQueueManager(WeakReference<PlaybackQueueManager> weakReference) {
        this.playbackQueueManager = weakReference;
    }

    public void startLyricsPlayEvent() {
        this.lyricsLastEvent = this.lastStartEventBuilder;
        this.preSkipScreenTime = 0L;
        this.lyricsStartViewingTimestamp = new Date().getTime();
    }

    public void updateVocalAttenuationDuration(MediaPlayer mediaPlayer, int i10) {
        this.vocalAttenuationDuration = i10;
    }

    public void updateVocalAttenuationState(MediaPlayer mediaPlayer) {
        this.vocalAttenuationState = mediaPlayer.getVocalAttenuationState();
    }

    public void addEndPlayEventSameQueue(MediaPlayer mediaPlayer, int i10, long j10, long j11, boolean z10, byte[] bArr, int i11) {
        this.startTime = j10;
        PlayActivityEventBuilder playActivityEventBuilder = new PlayActivityEventBuilder();
        playActivityEventBuilder.eventType(0);
        playActivityEventBuilder.itemEndPosition(j11);
        playActivityEventBuilder.eventEndReasonType(i10);
        if (bArr != null) {
            playActivityEventBuilder.timeMetadata(bArr);
        }
        mediaPlayer.populatePlayActivityEventForIndex(playActivityEventBuilder, i11);
        populateFieldsPlayEvent(playActivityEventBuilder);
        setDurationHLS(mediaPlayer, playActivityEventBuilder);
        if (!z10) {
            updateEndPlayEventStartPosition(playActivityEventBuilder);
        }
        long periodIdForItemAtIndex = getPeriodIdForItemAtIndex(i11);
        PlaybackFormat playbackFormatFromFormat = this.formatChangesByPid.containsKey(Long.valueOf(periodIdForItemAtIndex)) ? PlaybackFormat.fromFormat(this.formatChangesByPid.get(Long.valueOf(periodIdForItemAtIndex))) : null;
        PlaybackFormat currentPlaybackFormat = mediaPlayer.getCurrentPlaybackFormat();
        if (playbackFormatFromFormat != null) {
            playbackFormatFromFormat.toString();
        }
        if (currentPlaybackFormat != null) {
            currentPlaybackFormat.toString();
        }
        if (playbackFormatFromFormat == null) {
            playbackFormatFromFormat = currentPlaybackFormat;
        }
        playActivityEventBuilder.setAudioQualityProvided(playbackFormatFromFormat);
        playActivityEventBuilder.setAudioQualityTargeted(mediaPlayer.getTargetedPlaybackFormat(playActivityEventBuilder.itemSubscriptionId));
        setVocalAttenuationFields(mediaPlayer, playActivityEventBuilder);
        addEvent(playActivityEventBuilder);
    }

    public void addLyricsPlayEvent(LyricsSongInfo lyricsSongInfo, long j10, long j11, int i10, boolean z10, String str) {
        long adamId = lyricsSongInfo.getAdamId();
        long queueId = lyricsSongInfo.getQueueId();
        lyricsSongInfo.getLyricsId();
        lyricsSongInfo.getLanguage();
        lyricsSongInfo.isTimingLineType();
        if (adamId == 0) {
            return;
        }
        if (i10 != 12 && i10 != 13 && i10 != 15) {
            j11 = new Date().getTime() - this.lyricsStartViewingTimestamp;
        }
        PlayActivityEventBuilder playActivityEventBuilder = new PlayActivityEventBuilder();
        populateFieldsPlayEvent(playActivityEventBuilder);
        playActivityEventBuilder.eventType(2);
        WeakReference<PlaybackQueueManager> weakReference = this.playbackQueueManager;
        PlaybackQueueManager playbackQueueManager = weakReference != null ? weakReference.get() : null;
        if (playbackQueueManager != null) {
            int iIndexOfId = playbackQueueManager.indexOfId(queueId);
            if (iIndexOfId != -1) {
                playbackQueueManager.populatePlayActivityEventForIndex(playActivityEventBuilder, iIndexOfId);
            }
        } else {
            PlayActivityEventBuilder playActivityEventBuilder2 = this.lyricsLastEvent;
            if (playActivityEventBuilder2 != null && playActivityEventBuilder2.itemSubscriptionId == adamId) {
                playActivityEventBuilder.containerType(playActivityEventBuilder2.containerType);
                playActivityEventBuilder.containerAdamId(this.lyricsLastEvent.containerAdamId);
                playActivityEventBuilder.playlistGlobalId(this.lyricsLastEvent.playlistGlobalId);
                playActivityEventBuilder.stationId(this.lyricsLastEvent.stationId);
                playActivityEventBuilder.itemSubscriptionId(this.lyricsLastEvent.itemSubscriptionId);
                playActivityEventBuilder.itemType(this.lyricsLastEvent.itemType);
                playActivityEventBuilder.containerCloudAlbumId(this.lyricsLastEvent.containerCloudAlbumId);
                playActivityEventBuilder.playlistCloudId(this.lyricsLastEvent.playlistCloudId);
                playActivityEventBuilder.storeFrontId(this.lyricsLastEvent.storeFrontId);
                playActivityEventBuilder.itemPurchaseId(this.lyricsLastEvent.itemPurchaseId);
            }
        }
        PlayActivityEventBuilder playActivityEventBuilder3 = this.lyricsLastEvent;
        if (playActivityEventBuilder3 != null && playActivityEventBuilder3.itemSubscriptionId == adamId) {
            playActivityEventBuilder.itemCloudId(playActivityEventBuilder3.itemCloudId);
            playActivityEventBuilder.itemMediaType(this.lyricsLastEvent.itemMediaType);
        }
        playActivityEventBuilder.itemSubscriptionId(adamId);
        playActivityEventBuilder.timeZoneOffset(TimeZone.getDefault().getOffset(new Date().getTime()) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        playActivityEventBuilder.eventEndReasonType(0);
        playActivityEventBuilder.timestamp(System.currentTimeMillis());
        playActivityEventBuilder.itemStartPosition(0L);
        playActivityEventBuilder.itemEndPosition(j11);
        playActivityEventBuilder.eventType(2);
        playActivityEventBuilder.itemType(1);
        if (str == null) {
            str = PLAYACTIVITY_FEATURENAME_NOWPLAYING;
        }
        playActivityEventBuilder.featureName(str);
        playActivityEventBuilder.itemLyricsId(lyricsSongInfo.getLyricsId());
        playActivityEventBuilder.lyricsLanguage(lyricsSongInfo.getLanguage());
        playActivityEventBuilder.displayType(getDisplayType(z10, lyricsSongInfo));
        playActivityEventBuilder.itemDuration(0L);
        playActivityEventBuilder.userPreferenceLyricsSyllable(2);
        playActivityEventBuilder.displayTransliteration(this.isPronunciationDisplayed);
        playActivityEventBuilder.displayTranslation(this.isTranslationDisplayed);
        addEvent(playActivityEventBuilder, false);
    }

    private synchronized void addEvent(PlayActivityEventBuilder playActivityEventBuilder, boolean z10) {
        String str;
        int i10 = playActivityEventBuilder.eventType;
        if (playActivityEventBuilder.itemSubscriptionId == 0 && playActivityEventBuilder.itemPurchaseId == 0 && playActivityEventBuilder.itemLyricsId == null && playActivityEventBuilder.stationId == null && playActivityEventBuilder.itemCloudId == 0 && ((str = playActivityEventBuilder.itemCloudLibraryUniversalId) == null || str.isEmpty())) {
            return;
        }
        String containerIdFromBuilder = getContainerIdFromBuilder(playActivityEventBuilder);
        boolean z11 = playActivityEventBuilder.eventType == 1;
        PlayActivityEvent playActivityEvent = this.prevPlayStartEvent;
        String containerIdFromEvent = playActivityEvent != null ? getContainerIdFromEvent(playActivityEvent) : null;
        if (z11 && (containerIdFromEvent == null || !containerIdFromEvent.equals(containerIdFromBuilder))) {
            playActivityEventBuilder.eventReasonHintType(1);
        }
        if (playActivityEventBuilder.itemType == 9) {
            playActivityEventBuilder.itemSubscriptionId(0L);
            playActivityEventBuilder.containerAdamId(0L);
            playActivityEventBuilder.containerType(0);
            playActivityEventBuilder.itemType(9);
            playActivityEventBuilder.stationId(null);
            playActivityEventBuilder.stationHash(null);
            playActivityEventBuilder.playlistVersionHash(null);
            playActivityEventBuilder.itemCloudId(0L);
            playActivityEventBuilder.playlistCloudId(0L);
            playActivityEventBuilder.containerCloudAlbumId(null);
            playActivityEventBuilder.itemPurchaseId(0L);
            playActivityEventBuilder.featureName(null);
            playActivityEventBuilder.recommendationId(null);
            playActivityEventBuilder.eventEndReasonType(0);
            long jAbs = Math.abs(playActivityEventBuilder.itemEndPosition - playActivityEventBuilder.itemStartPosition);
            playActivityEventBuilder.itemStartPosition(0L);
            playActivityEventBuilder.itemEndPosition(jAbs);
            playActivityEventBuilder.persistentId(0L);
            playActivityEventBuilder.timestamp(0L);
        }
        if (z10) {
            PlayActivityEvent playActivityEvent2 = new PlayActivityEvent(playActivityEventBuilder);
            this.previousEvent = playActivityEvent2;
            if (playActivityEvent2.eventType == 1) {
                this.prevPlayStartEvent = playActivityEvent2;
            }
        }
        recordPlayActivityEvent(playActivityEventBuilder.build());
    }
}
