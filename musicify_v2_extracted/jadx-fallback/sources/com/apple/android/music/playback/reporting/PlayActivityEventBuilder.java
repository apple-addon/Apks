package com.apple.android.music.playback.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlayActivityEventBuilder {
    private static final java.lang.String KEY_AUDIO_BIT_DEPTH = "audio-bit-depth";
    private static final java.lang.String KEY_AUDIO_CHANNEL_TYPE = "audio-channel-type";
    private static final java.lang.String KEY_AUDIO_SAMPLE_RATE_HZ = "audio-sample-rate-in-hz";
    private static final java.lang.String KEY_BIT_RATE_BPS = "bit-rate-in-bps";
    private static final java.lang.String KEY_CODEC = "codec";
    private static final java.lang.String KEY_PLAYBACK_FORMAT = "playback-format";
    private static final java.lang.String TAG = "PlayActivityEventBuilder";
    int attenuationAvailable;
    java.util.Map<java.lang.String, java.lang.Object> audioQualityProvided;
    java.util.Map<java.lang.String, java.lang.Object> audioQualityTargeted;
    int audioVariantIndex;
    java.lang.String clientAppPackageName;
    java.lang.String clientAppVersion;
    long containerAdamId;
    java.lang.String containerCloudAlbumId;
    int containerType;
    java.lang.String debugInformation;
    boolean displayTranslation;
    boolean displayTransliteration;
    long displayType;
    int eventEndReasonType;
    int eventReasonHintType;
    public int eventType;
    java.lang.String featureName;
    boolean isCollaborative;
    long itemCloudId;
    java.lang.String itemCloudLibraryUniversalId;
    long itemDuration;
    long itemEndPosition;
    java.lang.String itemLyricsId;
    int itemMediaType;
    long itemPurchaseId;
    long itemStartPosition;
    long itemSubscriptionId;
    int itemType;
    java.lang.String lyricsLanguage;
    boolean offline;
    long persistentId;
    java.util.Map<java.lang.String, java.lang.Integer> playMode;
    long playlistCloudId;
    java.lang.String playlistCloudLibraryUniversalId;
    java.lang.String playlistGlobalId;
    java.lang.String playlistVersionHash;
    boolean privateEnabled;
    java.lang.String recommendationId;
    long reportingAdamId;
    java.lang.String stationHash;
    java.lang.String stationId;
    java.lang.String storeFrontId;
    boolean subscriptionEnabled;
    int timeZoneOffset;
    byte[] timedMetadata;
    long timestamp;
    java.util.Map<?, ?> trackInfo;
    java.util.UUID universalId;
    int userPreferenceLyricsSyllable;
    int vocalAttenuationDurationMs;



    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface PlayActivityAutoPlayMode {
        public static final int AUTOPLAY_OFF = 1;
        public static final int AUTOPLAY_ON = 2;
        public static final int AUTOPLAY_ON_CONTENT_UNSUPPORTED = 3;
        public static final int AUTOPLAY_UNKNOWN = 0;
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface PlayActivityRepeatMode {
        public static final int REPEAT_ALL = 3;
        public static final int REPEAT_OFF = 1;
        public static final int REPEAT_ONE = 2;
        public static final int REPEAT_UNKNOWN = 0;
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface PlayActivityShuffleMode {
        public static final int SHUFFLE_OFF = 1;
        public static final int SHUFFLE_ON = 2;
        public static final int SHUFFLE_UNKNOWN = 0;
    }

    public PlayActivityEventBuilder() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.containerType = r0
            r2.itemType = r0
            r2.itemMediaType = r0
            r2.eventType = r0
            r2.eventEndReasonType = r0
            r2.eventReasonHintType = r0
            r0 = 0
            r2.displayType = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.playMode = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.audioQualityProvided = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.audioQualityTargeted = r0
            return
    }

    private void updateAudioQuality(java.util.Map<java.lang.String, java.lang.Object> r9, com.apple.android.music.playback.player.PlaybackFormat r10) {
            r8 = this;
            if (r10 != 0) goto L3
            return
        L3:
            java.lang.String r8 = r10.getCodecMimeType()
            if (r8 != 0) goto La
            return
        La:
            java.lang.String r0 = "ac3"
            boolean r0 = r8.contains(r0)
            java.lang.String r1 = "alac"
            boolean r8 = r8.contains(r1)
            r1 = 1
            java.lang.String r2 = "playback-format"
            java.lang.String r3 = "audio-bit-depth"
            java.lang.String r4 = "audio-sample-rate-in-hz"
            java.lang.String r5 = "bit-rate-in-bps"
            r6 = 0
            if (r8 != 0) goto L46
            if (r0 == 0) goto L25
            goto L46
        L25:
            int r8 = r10.getBitRate()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.put(r5, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            r9.put(r4, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            r9.put(r3, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            r9.put(r2, r8)
            goto L78
        L46:
            if (r0 == 0) goto L4a
            r7 = r6
            goto L4e
        L4a:
            int r7 = r10.getSampleRate()
        L4e:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.put(r4, r7)
            int r4 = r10.getBitDepth()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r9.put(r3, r4)
            if (r8 == 0) goto L63
            goto L64
        L63:
            r1 = 2
        L64:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            r9.put(r2, r8)
            if (r0 == 0) goto L71
            int r6 = r10.getBitRate()
        L71:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            r9.put(r5, r8)
        L78:
            java.lang.String r8 = "codec"
            java.lang.String r0 = r10.getCodecs()
            r9.put(r8, r0)
            java.lang.String r8 = "audio-channel-type"
            java.lang.String r10 = r10.getChannelConfig()
            r9.put(r8, r10)
            return
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder attenuationAvailable(int r1) {
            r0 = this;
            r0.attenuationAvailable = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder audioVariantIndex(int r1) {
            r0 = this;
            r0.audioVariantIndex = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEvent build() {
            r1 = this;
            com.apple.android.music.playback.reporting.PlayActivityEvent r0 = new com.apple.android.music.playback.reporting.PlayActivityEvent
            r0.<init>(r1)
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder clientAppPackageName(java.lang.String r1) {
            r0 = this;
            r0.clientAppPackageName = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder clientAppVersion(java.lang.String r1) {
            r0 = this;
            r0.clientAppVersion = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder cloudLibraryUniversalId(java.lang.String r1) {
            r0 = this;
            r0.playlistCloudLibraryUniversalId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder containerAdamId(long r1) {
            r0 = this;
            r0.containerAdamId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder containerCloudAlbumId(java.lang.String r1) {
            r0 = this;
            r0.containerCloudAlbumId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder containerType(int r1) {
            r0 = this;
            r0.containerType = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder debugInformation(java.lang.String r1) {
            r0 = this;
            r0.debugInformation = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder displayTranslation(boolean r1) {
            r0 = this;
            r0.displayTranslation = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder displayTransliteration(boolean r1) {
            r0 = this;
            r0.displayTransliteration = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder displayType(long r1) {
            r0 = this;
            r0.displayType = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder eventEndReasonType(int r1) {
            r0 = this;
            r0.eventEndReasonType = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder eventReasonHintType(int r1) {
            r0 = this;
            r0.eventReasonHintType = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder eventType(int r1) {
            r0 = this;
            r0.eventType = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder featureName(java.lang.String r1) {
            r0 = this;
            r0.featureName = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder isCollaborative(boolean r1) {
            r0 = this;
            r0.isCollaborative = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemCloudId(long r1) {
            r0 = this;
            r0.itemCloudId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemCloudLibraryUniversalId(java.lang.String r1) {
            r0 = this;
            r0.itemCloudLibraryUniversalId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemDuration(long r1) {
            r0 = this;
            r0.itemDuration = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemEndPosition(long r1) {
            r0 = this;
            r0.itemEndPosition = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemLyricsId(java.lang.String r1) {
            r0 = this;
            r0.itemLyricsId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemMediaType(int r1) {
            r0 = this;
            r0.itemMediaType = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemPurchaseId(long r1) {
            r0 = this;
            r0.itemPurchaseId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemStartPosition(long r4) {
            r3 = this;
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            r4 = r0
        L7:
            r3.itemStartPosition = r4
            return r3
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemSubscriptionId(long r1) {
            r0 = this;
            r0.itemSubscriptionId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder itemType(int r1) {
            r0 = this;
            r0.itemType = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder lyricsLanguage(java.lang.String r1) {
            r0 = this;
            r0.lyricsLanguage = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder offline(boolean r1) {
            r0 = this;
            r0.offline = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder persistentId(long r1) {
            r0 = this;
            r0.persistentId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder playlistCloudId(long r1) {
            r0 = this;
            r0.playlistCloudId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder playlistGlobalId(java.lang.String r1) {
            r0 = this;
            r0.playlistGlobalId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder playlistVersionHash(java.lang.String r1) {
            r0 = this;
            r0.playlistVersionHash = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder privateEnabled(boolean r1) {
            r0 = this;
            r0.privateEnabled = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder recommendationId(java.lang.String r1) {
            r0 = this;
            r0.recommendationId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder reportingAdamId(long r1) {
            r0 = this;
            r0.reportingAdamId = r1
            return r0
    }

    public void setAudioQualityProvided(com.apple.android.music.playback.player.PlaybackFormat r2) {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.audioQualityProvided
            r1.updateAudioQuality(r0, r2)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.audioQualityProvided
            java.util.Objects.toString(r1)
            return
    }

    public void setAudioQualityTargeted(com.apple.android.music.playback.player.PlaybackFormat r2) {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.audioQualityTargeted
            r1.updateAudioQuality(r0, r2)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.audioQualityTargeted
            java.util.Objects.toString(r1)
            return
    }

    public void setPlayModeForContinuousPlayback(int r2) {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r1.playMode
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r0 = "auto-play-mode"
            r1.put(r0, r2)
            return
    }

    public void setPlayModeForRepeat(int r3) {
            r2 = this;
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder$2 r0 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder$2
            r0.<init>(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L20
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r2.playMode
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.String r0 = "repeat-play-mode"
            r2.put(r0, r3)
        L20:
            return
    }

    public void setPlayModeForShuffle(int r3) {
            r2 = this;
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder$1 r0 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder$1
            r0.<init>(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L20
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r2.playMode
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.String r0 = "shuffle-play-mode"
            r2.put(r0, r3)
        L20:
            return
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder stationHash(java.lang.String r1) {
            r0 = this;
            r0.stationHash = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder stationId(java.lang.String r1) {
            r0 = this;
            r0.stationId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder storeFrontId(java.lang.String r1) {
            r0 = this;
            r0.storeFrontId = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder subscriptionEnabled(boolean r1) {
            r0 = this;
            r0.subscriptionEnabled = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder timeMetadata(byte[] r1) {
            r0 = this;
            r0.timedMetadata = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder timeZoneOffset(int r1) {
            r0 = this;
            r0.timeZoneOffset = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder timestamp(long r1) {
            r0 = this;
            r0.timestamp = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder trackInfo(java.util.Map<?, ?> r1) {
            r0 = this;
            r0.trackInfo = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder userPreferenceLyricsSyllable(int r1) {
            r0 = this;
            r0.userPreferenceLyricsSyllable = r1
            return r0
    }

    public com.apple.android.music.playback.reporting.PlayActivityEventBuilder vocalAttenuationDurationMs(int r1) {
            r0 = this;
            r0.vocalAttenuationDurationMs = r1
            return r0
    }
}
