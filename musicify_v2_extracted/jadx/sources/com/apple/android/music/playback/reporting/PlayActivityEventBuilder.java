package com.apple.android.music.playback.reporting;

import com.apple.android.music.playback.player.AudioCodec;
import com.apple.android.music.playback.player.PlaybackFormat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlayActivityEventBuilder {
    private static final String KEY_AUDIO_BIT_DEPTH = "audio-bit-depth";
    private static final String KEY_AUDIO_CHANNEL_TYPE = "audio-channel-type";
    private static final String KEY_AUDIO_SAMPLE_RATE_HZ = "audio-sample-rate-in-hz";
    private static final String KEY_BIT_RATE_BPS = "bit-rate-in-bps";
    private static final String KEY_CODEC = "codec";
    private static final String KEY_PLAYBACK_FORMAT = "playback-format";
    private static final String TAG = "PlayActivityEventBuilder";
    int attenuationAvailable;
    int audioVariantIndex;
    String clientAppPackageName;
    String clientAppVersion;
    long containerAdamId;
    String containerCloudAlbumId;
    String debugInformation;
    boolean displayTranslation;
    boolean displayTransliteration;
    String featureName;
    boolean isCollaborative;
    long itemCloudId;
    String itemCloudLibraryUniversalId;
    long itemDuration;
    long itemEndPosition;
    String itemLyricsId;
    long itemPurchaseId;
    long itemStartPosition;
    long itemSubscriptionId;
    String lyricsLanguage;
    boolean offline;
    long persistentId;
    long playlistCloudId;
    String playlistCloudLibraryUniversalId;
    String playlistGlobalId;
    String playlistVersionHash;
    boolean privateEnabled;
    String recommendationId;
    long reportingAdamId;
    String stationHash;
    String stationId;
    String storeFrontId;
    boolean subscriptionEnabled;
    int timeZoneOffset;
    byte[] timedMetadata;
    long timestamp;
    Map<?, ?> trackInfo;
    UUID universalId;
    int userPreferenceLyricsSyllable;
    int vocalAttenuationDurationMs;
    int containerType = 0;
    int itemType = 0;
    int itemMediaType = 0;
    public int eventType = 0;
    int eventEndReasonType = 0;
    int eventReasonHintType = 0;
    long displayType = 0;
    Map<String, Integer> playMode = new HashMap();
    Map<String, Object> audioQualityProvided = new HashMap();
    Map<String, Object> audioQualityTargeted = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayActivityAutoPlayMode {
        public static final int AUTOPLAY_OFF = 1;
        public static final int AUTOPLAY_ON = 2;
        public static final int AUTOPLAY_ON_CONTENT_UNSUPPORTED = 3;
        public static final int AUTOPLAY_UNKNOWN = 0;
    }

    /* JADX INFO: compiled from: MusicApp */
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayActivityRepeatMode {
        public static final int REPEAT_ALL = 3;
        public static final int REPEAT_OFF = 1;
        public static final int REPEAT_ONE = 2;
        public static final int REPEAT_UNKNOWN = 0;
    }

    /* JADX INFO: compiled from: MusicApp */
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayActivityShuffleMode {
        public static final int SHUFFLE_OFF = 1;
        public static final int SHUFFLE_ON = 2;
        public static final int SHUFFLE_UNKNOWN = 0;
    }

    private void updateAudioQuality(Map<String, Object> map, PlaybackFormat playbackFormat) {
        String codecMimeType;
        if (playbackFormat == null || (codecMimeType = playbackFormat.getCodecMimeType()) == null) {
            return;
        }
        boolean zContains = codecMimeType.contains("ac3");
        boolean zContains2 = codecMimeType.contains(AudioCodec.AUDIO_CODEC_ALAC);
        if (zContains2 || zContains) {
            map.put(KEY_AUDIO_SAMPLE_RATE_HZ, Integer.valueOf(zContains ? 0 : playbackFormat.getSampleRate()));
            map.put(KEY_AUDIO_BIT_DEPTH, Integer.valueOf(playbackFormat.getBitDepth()));
            map.put(KEY_PLAYBACK_FORMAT, Integer.valueOf(zContains2 ? 1 : 2));
            map.put(KEY_BIT_RATE_BPS, Integer.valueOf(zContains ? playbackFormat.getBitRate() : 0));
        } else {
            map.put(KEY_BIT_RATE_BPS, Integer.valueOf(playbackFormat.getBitRate()));
            map.put(KEY_AUDIO_SAMPLE_RATE_HZ, 0);
            map.put(KEY_AUDIO_BIT_DEPTH, 0);
            map.put(KEY_PLAYBACK_FORMAT, 1);
        }
        map.put(KEY_CODEC, playbackFormat.getCodecs());
        map.put(KEY_AUDIO_CHANNEL_TYPE, playbackFormat.getChannelConfig());
    }

    public PlayActivityEventBuilder attenuationAvailable(int i10) {
        this.attenuationAvailable = i10;
        return this;
    }

    public PlayActivityEventBuilder audioVariantIndex(int i10) {
        this.audioVariantIndex = i10;
        return this;
    }

    public PlayActivityEvent build() {
        return new PlayActivityEvent(this);
    }

    public PlayActivityEventBuilder clientAppPackageName(String str) {
        this.clientAppPackageName = str;
        return this;
    }

    public PlayActivityEventBuilder clientAppVersion(String str) {
        this.clientAppVersion = str;
        return this;
    }

    public PlayActivityEventBuilder cloudLibraryUniversalId(String str) {
        this.playlistCloudLibraryUniversalId = str;
        return this;
    }

    public PlayActivityEventBuilder containerAdamId(long j10) {
        this.containerAdamId = j10;
        return this;
    }

    public PlayActivityEventBuilder containerCloudAlbumId(String str) {
        this.containerCloudAlbumId = str;
        return this;
    }

    public PlayActivityEventBuilder containerType(int i10) {
        this.containerType = i10;
        return this;
    }

    public PlayActivityEventBuilder debugInformation(String str) {
        this.debugInformation = str;
        return this;
    }

    public PlayActivityEventBuilder displayTranslation(boolean z10) {
        this.displayTranslation = z10;
        return this;
    }

    public PlayActivityEventBuilder displayTransliteration(boolean z10) {
        this.displayTransliteration = z10;
        return this;
    }

    public PlayActivityEventBuilder displayType(long j10) {
        this.displayType = j10;
        return this;
    }

    public PlayActivityEventBuilder eventEndReasonType(int i10) {
        this.eventEndReasonType = i10;
        return this;
    }

    public PlayActivityEventBuilder eventReasonHintType(int i10) {
        this.eventReasonHintType = i10;
        return this;
    }

    public PlayActivityEventBuilder eventType(int i10) {
        this.eventType = i10;
        return this;
    }

    public PlayActivityEventBuilder featureName(String str) {
        this.featureName = str;
        return this;
    }

    public PlayActivityEventBuilder isCollaborative(boolean z10) {
        this.isCollaborative = z10;
        return this;
    }

    public PlayActivityEventBuilder itemCloudId(long j10) {
        this.itemCloudId = j10;
        return this;
    }

    public PlayActivityEventBuilder itemCloudLibraryUniversalId(String str) {
        this.itemCloudLibraryUniversalId = str;
        return this;
    }

    public PlayActivityEventBuilder itemDuration(long j10) {
        this.itemDuration = j10;
        return this;
    }

    public PlayActivityEventBuilder itemEndPosition(long j10) {
        this.itemEndPosition = j10;
        return this;
    }

    public PlayActivityEventBuilder itemLyricsId(String str) {
        this.itemLyricsId = str;
        return this;
    }

    public PlayActivityEventBuilder itemMediaType(int i10) {
        this.itemMediaType = i10;
        return this;
    }

    public PlayActivityEventBuilder itemPurchaseId(long j10) {
        this.itemPurchaseId = j10;
        return this;
    }

    public PlayActivityEventBuilder itemStartPosition(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        this.itemStartPosition = j10;
        return this;
    }

    public PlayActivityEventBuilder itemSubscriptionId(long j10) {
        this.itemSubscriptionId = j10;
        return this;
    }

    public PlayActivityEventBuilder itemType(int i10) {
        this.itemType = i10;
        return this;
    }

    public PlayActivityEventBuilder lyricsLanguage(String str) {
        this.lyricsLanguage = str;
        return this;
    }

    public PlayActivityEventBuilder offline(boolean z10) {
        this.offline = z10;
        return this;
    }

    public PlayActivityEventBuilder persistentId(long j10) {
        this.persistentId = j10;
        return this;
    }

    public PlayActivityEventBuilder playlistCloudId(long j10) {
        this.playlistCloudId = j10;
        return this;
    }

    public PlayActivityEventBuilder playlistGlobalId(String str) {
        this.playlistGlobalId = str;
        return this;
    }

    public PlayActivityEventBuilder playlistVersionHash(String str) {
        this.playlistVersionHash = str;
        return this;
    }

    public PlayActivityEventBuilder privateEnabled(boolean z10) {
        this.privateEnabled = z10;
        return this;
    }

    public PlayActivityEventBuilder recommendationId(String str) {
        this.recommendationId = str;
        return this;
    }

    public PlayActivityEventBuilder reportingAdamId(long j10) {
        this.reportingAdamId = j10;
        return this;
    }

    public void setAudioQualityProvided(PlaybackFormat playbackFormat) {
        updateAudioQuality(this.audioQualityProvided, playbackFormat);
        Objects.toString(this.audioQualityProvided);
    }

    public void setAudioQualityTargeted(PlaybackFormat playbackFormat) {
        updateAudioQuality(this.audioQualityTargeted, playbackFormat);
        Objects.toString(this.audioQualityTargeted);
    }

    public void setPlayModeForContinuousPlayback(int i10) {
        this.playMode.put("auto-play-mode", Integer.valueOf(i10));
    }

    public void setPlayModeForRepeat(int i10) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>() { // from class: com.apple.android.music.playback.reporting.PlayActivityEventBuilder.2
            {
                put(0, 1);
                put(1, 2);
                put(2, 3);
            }
        };
        if (map.containsKey(Integer.valueOf(i10))) {
            this.playMode.put("repeat-play-mode", map.get(Integer.valueOf(i10)));
        }
    }

    public void setPlayModeForShuffle(int i10) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>() { // from class: com.apple.android.music.playback.reporting.PlayActivityEventBuilder.1
            {
                put(-1, 0);
                put(0, 1);
                put(1, 2);
            }
        };
        if (map.containsKey(Integer.valueOf(i10))) {
            this.playMode.put("shuffle-play-mode", map.get(Integer.valueOf(i10)));
        }
    }

    public PlayActivityEventBuilder stationHash(String str) {
        this.stationHash = str;
        return this;
    }

    public PlayActivityEventBuilder stationId(String str) {
        this.stationId = str;
        return this;
    }

    public PlayActivityEventBuilder storeFrontId(String str) {
        this.storeFrontId = str;
        return this;
    }

    public PlayActivityEventBuilder subscriptionEnabled(boolean z10) {
        this.subscriptionEnabled = z10;
        return this;
    }

    public PlayActivityEventBuilder timeMetadata(byte[] bArr) {
        this.timedMetadata = bArr;
        return this;
    }

    public PlayActivityEventBuilder timeZoneOffset(int i10) {
        this.timeZoneOffset = i10;
        return this;
    }

    public PlayActivityEventBuilder timestamp(long j10) {
        this.timestamp = j10;
        return this;
    }

    public PlayActivityEventBuilder trackInfo(Map<?, ?> map) {
        this.trackInfo = map;
        return this;
    }

    public PlayActivityEventBuilder userPreferenceLyricsSyllable(int i10) {
        this.userPreferenceLyricsSyllable = i10;
        return this;
    }

    public PlayActivityEventBuilder vocalAttenuationDurationMs(int i10) {
        this.vocalAttenuationDurationMs = i10;
        return this;
    }
}
