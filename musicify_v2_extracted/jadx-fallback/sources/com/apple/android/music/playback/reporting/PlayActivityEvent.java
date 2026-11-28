package com.apple.android.music.playback.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlayActivityEvent implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.reporting.PlayActivityEvent> CREATOR = null;
    private static final java.lang.String TAG = null;
    private static final com.apple.android.music.playback.util.IdGenerator idGenerator = null;
    final int attenuationAvailable;
    java.util.Map<java.lang.String, java.lang.Object> audioQualityProvided;
    java.util.Map<java.lang.String, java.lang.Object> audioQualityTargeted;
    final int audioVariantIndex;
    final java.lang.String clientAppPackageName;
    final java.lang.String clientAppVersion;
    final long containerAdamId;
    final java.lang.String containerCloudAlbumId;
    final int containerType;
    final java.lang.String debugInformation;
    boolean displayTranslation;
    boolean displayTransliteration;
    final long displayType;
    final int eventEndReasonType;
    final int eventReasonHintType;
    final int eventType;
    final java.lang.String featureName;
    boolean isCollaborative;
    final long itemCloudId;
    final long itemDuration;
    final long itemEndPosition;
    final java.lang.String itemLyricsId;
    final int itemMediaType;
    final long itemPurchaseId;
    final long itemStartPosition;
    final long itemSubscriptionId;
    final int itemType;
    final java.lang.String lyricsLanguage;
    final boolean offline;
    final long persistentId;
    java.util.Map<java.lang.String, java.lang.Integer> playMode;
    final long playlistCloudId;
    final java.lang.String playlistCloudLibraryUniversalId;
    final java.lang.String playlistGlobalId;
    final java.lang.String playlistVersionHash;
    final boolean privateEnabled;
    final java.lang.String recommendationId;
    final long reportingAdamId;
    final java.lang.String stationHash;
    final java.lang.String stationId;
    final java.lang.String storeFrontId;
    final boolean subscriptionEnabled;
    final int timeZoneOffset;
    final byte[] timedMetadata;
    final long timestamp;
    final java.util.Map<?, ?> trackInfo;
    final java.util.UUID universalId;
    final int userPreferenceLyricsSyllable;
    final int vocalAttenuationDurationMs;


    static {
            com.apple.android.music.playback.reporting.PlayActivityEvent$1 r0 = new com.apple.android.music.playback.reporting.PlayActivityEvent$1
            r0.<init>()
            com.apple.android.music.playback.reporting.PlayActivityEvent.CREATOR = r0
            java.lang.String r0 = "PlayActivityEvent"
            com.apple.android.music.playback.reporting.PlayActivityEvent.TAG = r0
            com.apple.android.music.playback.util.IdGenerator r0 = new com.apple.android.music.playback.util.IdGenerator
            r0.<init>()
            com.apple.android.music.playback.reporting.PlayActivityEvent.idGenerator = r0
            return
    }

    private PlayActivityEvent(android.os.Parcel r8) {
            r7 = this;
            r7.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r7.playMode = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r7.audioQualityProvided = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r7.audioQualityTargeted = r0
            int r0 = r8.readInt()
            r7.containerType = r0
            long r0 = r8.readLong()
            r7.containerAdamId = r0
            java.lang.String r0 = r8.readString()
            r7.containerCloudAlbumId = r0
            long r0 = r8.readLong()
            r7.playlistCloudId = r0
            java.lang.String r0 = r8.readString()
            r7.playlistCloudLibraryUniversalId = r0
            java.lang.String r0 = r8.readString()
            r7.playlistGlobalId = r0
            java.lang.String r0 = r8.readString()
            r7.playlistVersionHash = r0
            java.lang.String r0 = r8.readString()
            r7.stationId = r0
            java.lang.String r0 = r8.readString()
            r7.stationHash = r0
            int r0 = r8.readInt()
            r7.itemType = r0
            int r0 = r8.readInt()
            r7.itemMediaType = r0
            long r0 = r8.readLong()
            r7.itemCloudId = r0
            long r0 = r8.readLong()
            r7.itemPurchaseId = r0
            long r0 = r8.readLong()
            r7.itemSubscriptionId = r0
            java.lang.String r0 = r8.readString()
            r7.itemLyricsId = r0
            long r0 = r8.readLong()
            r7.itemDuration = r0
            long r0 = r8.readLong()
            r7.itemStartPosition = r0
            long r0 = r8.readLong()
            r7.itemEndPosition = r0
            int r0 = r8.readInt()
            r7.eventType = r0
            int r0 = r8.readInt()
            r7.eventEndReasonType = r0
            int r0 = r8.readInt()
            r7.eventReasonHintType = r0
            byte r0 = r8.readByte()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La0
            r0 = r2
            goto La1
        La0:
            r0 = r1
        La1:
            r7.offline = r0
            byte r0 = r8.readByte()
            if (r0 == 0) goto Lab
            r0 = r2
            goto Lac
        Lab:
            r0 = r1
        Lac:
            r7.subscriptionEnabled = r0
            java.lang.String r0 = r8.readString()
            r7.featureName = r0
            java.lang.String r0 = r8.readString()
            r7.storeFrontId = r0
            long r3 = r8.readLong()
            r7.persistentId = r3
            java.util.UUID r0 = new java.util.UUID
            long r3 = r8.readLong()
            long r5 = r8.readLong()
            r0.<init>(r3, r5)
            r7.universalId = r0
            long r3 = r8.readLong()
            r7.timestamp = r3
            int r0 = r8.readInt()
            r7.timeZoneOffset = r0
            byte r0 = r8.readByte()
            if (r0 == 0) goto Le3
            r0 = r2
            goto Le4
        Le3:
            r0 = r1
        Le4:
            r7.privateEnabled = r0
            java.lang.String r0 = r8.readString()
            r7.recommendationId = r0
            int r0 = r8.readInt()
            r3 = 0
            java.lang.Class<com.apple.android.music.playback.reporting.PlayActivityEvent> r4 = com.apple.android.music.playback.reporting.PlayActivityEvent.class
            if (r0 != r2) goto L104
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ClassLoader r5 = r4.getClassLoader()
            r8.readMap(r0, r5)
            r7.trackInfo = r0
            goto L106
        L104:
            r7.trackInfo = r3
        L106:
            int r0 = r8.readInt()
            if (r0 <= 0) goto L114
            byte[] r0 = new byte[r0]
            r7.timedMetadata = r0
            r8.readByteArray(r0)
            goto L116
        L114:
            r7.timedMetadata = r3
        L116:
            java.lang.String r0 = r8.readString()
            r7.clientAppPackageName = r0
            java.lang.String r0 = r8.readString()
            r7.clientAppVersion = r0
            long r5 = r8.readLong()
            r7.displayType = r5
            java.lang.String r0 = r8.readString()
            r7.lyricsLanguage = r0
            int r0 = r8.readInt()
            r7.audioVariantIndex = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ClassLoader r3 = r4.getClassLoader()
            r8.readMap(r0, r3)
            r7.playMode = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ClassLoader r3 = r4.getClassLoader()
            r8.readMap(r0, r3)
            r7.audioQualityProvided = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ClassLoader r3 = r4.getClassLoader()
            r8.readMap(r0, r3)
            r7.audioQualityTargeted = r0
            long r3 = r8.readLong()
            r7.reportingAdamId = r3
            java.lang.String r0 = r8.readString()
            r7.debugInformation = r0
            int r0 = r8.readInt()
            r7.userPreferenceLyricsSyllable = r0
            byte r0 = r8.readByte()
            if (r0 != r2) goto L178
            r0 = r2
            goto L179
        L178:
            r0 = r1
        L179:
            r7.displayTransliteration = r0
            byte r0 = r8.readByte()
            if (r0 != r2) goto L183
            r0 = r2
            goto L184
        L183:
            r0 = r1
        L184:
            r7.displayTranslation = r0
            int r0 = r8.readInt()
            r7.attenuationAvailable = r0
            int r0 = r8.readInt()
            r7.vocalAttenuationDurationMs = r0
            byte r8 = r8.readByte()
            if (r8 == 0) goto L199
            r1 = r2
        L199:
            r7.isCollaborative = r1
            return
    }

    public /* synthetic */ PlayActivityEvent(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public PlayActivityEvent(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r6) {
            r5 = this;
            r5.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.playMode = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.audioQualityProvided = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.audioQualityTargeted = r0
            int r0 = r6.containerType
            r5.containerType = r0
            long r0 = r6.containerAdamId
            r5.containerAdamId = r0
            java.lang.String r0 = r6.containerCloudAlbumId
            r5.containerCloudAlbumId = r0
            long r0 = r6.playlistCloudId
            r5.playlistCloudId = r0
            java.lang.String r0 = r6.playlistCloudLibraryUniversalId
            r5.playlistCloudLibraryUniversalId = r0
            java.lang.String r0 = r6.playlistGlobalId
            r5.playlistGlobalId = r0
            java.lang.String r0 = r6.playlistVersionHash
            r5.playlistVersionHash = r0
            java.lang.String r0 = r6.stationId
            r5.stationId = r0
            java.lang.String r0 = r6.stationHash
            r5.stationHash = r0
            int r0 = r6.itemType
            r5.itemType = r0
            int r0 = r6.itemMediaType
            r5.itemMediaType = r0
            long r0 = r6.itemCloudId
            r5.itemCloudId = r0
            long r0 = r6.itemPurchaseId
            r5.itemPurchaseId = r0
            long r0 = r6.itemSubscriptionId
            r5.itemSubscriptionId = r0
            java.lang.String r0 = r6.itemLyricsId
            r5.itemLyricsId = r0
            long r0 = r6.itemDuration
            r5.itemDuration = r0
            long r0 = r6.itemStartPosition
            r5.itemStartPosition = r0
            long r0 = r6.itemEndPosition
            r5.itemEndPosition = r0
            int r0 = r6.eventType
            r5.eventType = r0
            int r0 = r6.eventEndReasonType
            r5.eventEndReasonType = r0
            int r0 = r6.eventReasonHintType
            r5.eventReasonHintType = r0
            boolean r0 = r6.offline
            r5.offline = r0
            boolean r0 = r6.subscriptionEnabled
            r5.subscriptionEnabled = r0
            java.lang.String r0 = r6.featureName
            r5.featureName = r0
            java.lang.String r0 = r6.storeFrontId
            r5.storeFrontId = r0
            long r0 = r6.persistentId
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L85
            goto L8b
        L85:
            com.apple.android.music.playback.util.IdGenerator r0 = com.apple.android.music.playback.reporting.PlayActivityEvent.idGenerator
            long r0 = r0.generateId()
        L8b:
            r5.persistentId = r0
            java.util.UUID r0 = r6.universalId
            if (r0 == 0) goto L92
            goto L96
        L92:
            java.util.UUID r0 = java.util.UUID.randomUUID()
        L96:
            r5.universalId = r0
            long r0 = r6.timestamp
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L9f
            goto La3
        L9f:
            long r0 = java.lang.System.currentTimeMillis()
        La3:
            r5.timestamp = r0
            int r0 = r6.timeZoneOffset
            if (r0 == 0) goto Laa
            goto Lbd
        Laa:
            java.util.TimeZone r0 = java.util.TimeZone.getDefault()
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            long r1 = r1.getTime()
            int r0 = r0.getOffset(r1)
            int r0 = r0 / 1000
        Lbd:
            r5.timeZoneOffset = r0
            boolean r0 = r6.privateEnabled
            r5.privateEnabled = r0
            java.lang.String r0 = r6.recommendationId
            r5.recommendationId = r0
            java.util.Map<?, ?> r0 = r6.trackInfo
            r5.trackInfo = r0
            byte[] r0 = r6.timedMetadata
            r5.timedMetadata = r0
            java.lang.String r0 = r6.clientAppPackageName
            r5.clientAppPackageName = r0
            java.lang.String r0 = r6.clientAppVersion
            r5.clientAppVersion = r0
            long r0 = r6.displayType
            r5.displayType = r0
            java.lang.String r0 = r6.lyricsLanguage
            r5.lyricsLanguage = r0
            int r0 = r6.audioVariantIndex
            r5.audioVariantIndex = r0
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r6.playMode
            r5.playMode = r0
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.audioQualityProvided
            r5.audioQualityProvided = r0
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.audioQualityTargeted
            r5.audioQualityTargeted = r0
            long r0 = r6.reportingAdamId
            r5.reportingAdamId = r0
            java.lang.String r0 = r6.debugInformation
            r5.debugInformation = r0
            int r0 = r6.userPreferenceLyricsSyllable
            r5.userPreferenceLyricsSyllable = r0
            boolean r0 = r6.displayTransliteration
            r5.displayTransliteration = r0
            boolean r0 = r6.displayTranslation
            r5.displayTranslation = r0
            int r0 = r6.attenuationAvailable
            r5.attenuationAvailable = r0
            int r0 = r6.vocalAttenuationDurationMs
            r5.vocalAttenuationDurationMs = r0
            boolean r6 = r6.isCollaborative
            r5.isCollaborative = r6
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.android.music.playback.reporting.PlayActivityEvent
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.reporting.PlayActivityEvent r6 = (com.apple.android.music.playback.reporting.PlayActivityEvent) r6
            long r3 = r5.persistentId
            long r5 = r6.persistentId
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L15
            return r0
        L15:
            return r2
    }

    public int getAttenuationAvailable() {
            r0 = this;
            int r0 = r0.attenuationAvailable
            return r0
    }

    public int getAudioVariantIndex() {
            r0 = this;
            int r0 = r0.audioVariantIndex
            return r0
    }

    public java.lang.String getClientAppPackageName() {
            r0 = this;
            java.lang.String r0 = r0.clientAppPackageName
            return r0
    }

    public java.lang.String getClientAppVersion() {
            r0 = this;
            java.lang.String r0 = r0.clientAppVersion
            return r0
    }

    public long getContainerAdamId() {
            r2 = this;
            long r0 = r2.containerAdamId
            return r0
    }

    public java.lang.String getContainerCloudAlbumId() {
            r0 = this;
            java.lang.String r0 = r0.containerCloudAlbumId
            return r0
    }

    public int getContainerType() {
            r0 = this;
            int r0 = r0.containerType
            return r0
    }

    public java.lang.String getDebugInformation() {
            r0 = this;
            java.lang.String r0 = r0.debugInformation
            return r0
    }

    public boolean getDisplayTranslation() {
            r0 = this;
            boolean r0 = r0.displayTranslation
            return r0
    }

    public boolean getDisplayTransliteration() {
            r0 = this;
            boolean r0 = r0.displayTransliteration
            return r0
    }

    public long getDisplayType() {
            r2 = this;
            long r0 = r2.displayType
            return r0
    }

    public int getEventEndReasonType() {
            r0 = this;
            int r0 = r0.eventEndReasonType
            return r0
    }

    public int getEventReasonHintType() {
            r0 = this;
            int r0 = r0.eventReasonHintType
            return r0
    }

    public int getEventType() {
            r0 = this;
            int r0 = r0.eventType
            return r0
    }

    public java.lang.String getFeatureName() {
            r0 = this;
            java.lang.String r0 = r0.featureName
            return r0
    }

    public long getItemCloudId() {
            r2 = this;
            long r0 = r2.itemCloudId
            return r0
    }

    public long getItemDuration() {
            r2 = this;
            long r0 = r2.itemDuration
            return r0
    }

    public long getItemEndPosition() {
            r2 = this;
            long r0 = r2.itemEndPosition
            return r0
    }

    public java.lang.String getItemLyricsId() {
            r0 = this;
            java.lang.String r0 = r0.itemLyricsId
            return r0
    }

    public int getItemMediaType() {
            r0 = this;
            int r0 = r0.itemMediaType
            return r0
    }

    public long getItemPurchaseId() {
            r2 = this;
            long r0 = r2.itemPurchaseId
            return r0
    }

    public long getItemStartPosition() {
            r2 = this;
            long r0 = r2.itemStartPosition
            return r0
    }

    public long getItemSubscriptionId() {
            r2 = this;
            long r0 = r2.itemSubscriptionId
            return r0
    }

    public int getItemType() {
            r0 = this;
            int r0 = r0.itemType
            return r0
    }

    public java.lang.String getLyricsLanguage() {
            r0 = this;
            java.lang.String r0 = r0.lyricsLanguage
            return r0
    }

    public long getPersistentId() {
            r2 = this;
            long r0 = r2.persistentId
            return r0
    }

    public java.util.Map<java.lang.String, java.lang.Integer> getPlayMode() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.playMode
            return r0
    }

    public long getPlaylistCloudId() {
            r2 = this;
            long r0 = r2.playlistCloudId
            return r0
    }

    public java.lang.String getPlaylistCloudLibraryUniversalId() {
            r0 = this;
            java.lang.String r0 = r0.playlistCloudLibraryUniversalId
            return r0
    }

    public java.lang.String getPlaylistGlobalId() {
            r0 = this;
            java.lang.String r0 = r0.playlistGlobalId
            return r0
    }

    public java.lang.String getPlaylistVersionHash() {
            r0 = this;
            java.lang.String r0 = r0.playlistVersionHash
            return r0
    }

    public java.lang.String getRecommendationId() {
            r0 = this;
            java.lang.String r0 = r0.recommendationId
            return r0
    }

    public long getReportingAdamId() {
            r2 = this;
            long r0 = r2.reportingAdamId
            return r0
    }

    public java.lang.String getStationHash() {
            r0 = this;
            java.lang.String r0 = r0.stationHash
            return r0
    }

    public java.lang.String getStationId() {
            r0 = this;
            java.lang.String r0 = r0.stationId
            return r0
    }

    public java.lang.String getStoreFrontId() {
            r0 = this;
            java.lang.String r0 = r0.storeFrontId
            return r0
    }

    public int getTimeZoneOffset() {
            r0 = this;
            int r0 = r0.timeZoneOffset
            return r0
    }

    public byte[] getTimedMetadata() {
            r0 = this;
            byte[] r0 = r0.timedMetadata
            return r0
    }

    public long getTimestamp() {
            r2 = this;
            long r0 = r2.timestamp
            return r0
    }

    public java.util.Map<?, ?> getTrackInfo() {
            r0 = this;
            java.util.Map<?, ?> r0 = r0.trackInfo
            return r0
    }

    public java.util.UUID getUniversalId() {
            r0 = this;
            java.util.UUID r0 = r0.universalId
            return r0
    }

    public int getUserPreferenceLyricsSyllable() {
            r0 = this;
            int r0 = r0.userPreferenceLyricsSyllable
            return r0
    }

    public int getVocalAttenuationDurationMs() {
            r0 = this;
            int r0 = r0.vocalAttenuationDurationMs
            return r0
    }

    public int hashCode() {
            r4 = this;
            long r0 = r4.persistentId
            r4 = 32
            long r2 = r0 >>> r4
            long r0 = r0 ^ r2
            int r4 = (int) r0
            return r4
    }

    public boolean isCollaborative() {
            r0 = this;
            boolean r0 = r0.isCollaborative
            return r0
    }

    public boolean isOffline() {
            r0 = this;
            boolean r0 = r0.offline
            return r0
    }

    public boolean isPrivateEnabled() {
            r0 = this;
            boolean r0 = r0.privateEnabled
            return r0
    }

    public boolean isSubscriptionEnabled() {
            r0 = this;
            boolean r0 = r0.subscriptionEnabled
            return r0
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlayActivityEvent{"
            r0.<init>(r1)
            int r1 = r7.containerType
            java.lang.String r2 = ", "
            if (r1 == 0) goto L1a
            java.lang.String r1 = "containerType="
            r0.append(r1)
            int r1 = r7.containerType
            r0.append(r1)
            r0.append(r2)
        L1a:
            long r3 = r7.containerAdamId
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L2f
            java.lang.String r1 = "containerAdamId="
            r0.append(r1)
            long r3 = r7.containerAdamId
            r0.append(r3)
            r0.append(r2)
        L2f:
            java.lang.String r1 = r7.containerCloudAlbumId
            if (r1 == 0) goto L40
            java.lang.String r1 = "containerCloudAlbumId="
            r0.append(r1)
            java.lang.String r1 = r7.containerCloudAlbumId
            r0.append(r1)
            r0.append(r2)
        L40:
            long r3 = r7.playlistCloudId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L53
            java.lang.String r1 = "playlistCloudId="
            r0.append(r1)
            long r3 = r7.playlistCloudId
            r0.append(r3)
            r0.append(r2)
        L53:
            java.lang.String r1 = r7.playlistCloudLibraryUniversalId
            if (r1 == 0) goto L64
            java.lang.String r1 = "playlistCloudLibraryUniversalId="
            r0.append(r1)
            java.lang.String r1 = r7.playlistCloudLibraryUniversalId
            r0.append(r1)
            r0.append(r2)
        L64:
            java.lang.String r1 = r7.playlistGlobalId
            if (r1 == 0) goto L75
            java.lang.String r1 = "playlistGlobalId="
            r0.append(r1)
            java.lang.String r1 = r7.playlistGlobalId
            r0.append(r1)
            r0.append(r2)
        L75:
            java.lang.String r1 = r7.playlistVersionHash
            if (r1 == 0) goto L86
            java.lang.String r1 = "playlistVersionHash="
            r0.append(r1)
            java.lang.String r1 = r7.playlistVersionHash
            r0.append(r1)
            r0.append(r2)
        L86:
            java.lang.String r1 = r7.stationId
            if (r1 == 0) goto L97
            java.lang.String r1 = "stationId="
            r0.append(r1)
            java.lang.String r1 = r7.stationId
            r0.append(r1)
            r0.append(r2)
        L97:
            java.lang.String r1 = r7.stationHash
            if (r1 == 0) goto La8
            java.lang.String r1 = "stationHash="
            r0.append(r1)
            java.lang.String r1 = r7.stationHash
            r0.append(r1)
            r0.append(r2)
        La8:
            int r1 = r7.itemType
            if (r1 == 0) goto Lb9
            java.lang.String r1 = "itemType="
            r0.append(r1)
            int r1 = r7.itemType
            r0.append(r1)
            r0.append(r2)
        Lb9:
            java.lang.String r1 = "itemMediaType="
            r0.append(r1)
            int r1 = r7.itemMediaType
            r0.append(r1)
            r0.append(r2)
            long r3 = r7.itemCloudId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto Ld9
            java.lang.String r1 = "itemCloudId="
            r0.append(r1)
            long r3 = r7.itemCloudId
            r0.append(r3)
            r0.append(r2)
        Ld9:
            long r3 = r7.itemPurchaseId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto Lec
            java.lang.String r1 = "itemPurchaseId="
            r0.append(r1)
            long r3 = r7.itemPurchaseId
            r0.append(r3)
            r0.append(r2)
        Lec:
            long r3 = r7.itemSubscriptionId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto Lff
            java.lang.String r1 = "itemSubscriptionId="
            r0.append(r1)
            long r3 = r7.itemSubscriptionId
            r0.append(r3)
            r0.append(r2)
        Lff:
            java.lang.String r1 = r7.itemLyricsId
            if (r1 == 0) goto L110
            java.lang.String r1 = "itemLyricsId="
            r0.append(r1)
            java.lang.String r1 = r7.itemLyricsId
            r0.append(r1)
            r0.append(r2)
        L110:
            java.lang.String r1 = "itemDuration="
            r0.append(r1)
            long r3 = r7.itemDuration
            r0.append(r3)
            java.lang.String r1 = ", itemStartPosition="
            r0.append(r1)
            long r3 = r7.itemStartPosition
            r0.append(r3)
            java.lang.String r1 = ", itemEndPosition="
            r0.append(r1)
            long r3 = r7.itemEndPosition
            r0.append(r3)
            java.lang.String r1 = ", offline="
            r0.append(r1)
            boolean r1 = r7.offline
            r0.append(r1)
            java.lang.String r1 = ", subscriptionEnabled="
            r0.append(r1)
            boolean r1 = r7.subscriptionEnabled
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = r7.featureName
            if (r1 == 0) goto L156
            java.lang.String r1 = "featureName="
            r0.append(r1)
            java.lang.String r1 = r7.featureName
            r0.append(r1)
            r0.append(r2)
        L156:
            java.lang.String r1 = r7.storeFrontId
            if (r1 == 0) goto L167
            java.lang.String r1 = "storeFrontId="
            r0.append(r1)
            java.lang.String r1 = r7.storeFrontId
            r0.append(r1)
            r0.append(r2)
        L167:
            java.lang.String r1 = "persistentId="
            r0.append(r1)
            long r3 = r7.persistentId
            r0.append(r3)
            java.lang.String r1 = ", timestamp="
            r0.append(r1)
            long r3 = r7.timestamp
            r0.append(r3)
            java.lang.String r1 = ", timeZoneOffset="
            r0.append(r1)
            int r1 = r7.timeZoneOffset
            r0.append(r1)
            java.lang.String r1 = ", displayType="
            r0.append(r1)
            long r3 = r7.displayType
            r0.append(r3)
            java.lang.String r1 = ", lyricsLanguage="
            r0.append(r1)
            java.lang.String r1 = r7.lyricsLanguage
            r0.append(r1)
            java.lang.String r1 = ", userPreferenceLyricsSyllable="
            r0.append(r1)
            int r1 = r7.userPreferenceLyricsSyllable
            r0.append(r1)
            java.lang.String r1 = ", display-transliteration="
            r0.append(r1)
            boolean r1 = r7.displayTransliteration
            r0.append(r1)
            java.lang.String r1 = ", display-translation="
            r0.append(r1)
            boolean r1 = r7.displayTranslation
            r0.append(r1)
            java.lang.String r1 = ", attenuation-available="
            r0.append(r1)
            int r1 = r7.attenuationAvailable
            r0.append(r1)
            java.lang.String r1 = ", vocal-attenuation-duration-in-milliseconds="
            r0.append(r1)
            int r1 = r7.vocalAttenuationDurationMs
            r0.append(r1)
            java.lang.String r1 = ", audioVariantIndex="
            r0.append(r1)
            int r1 = r7.audioVariantIndex
            r0.append(r1)
            r0.append(r2)
            long r3 = r7.reportingAdamId
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L1eb
            java.lang.String r1 = "reportingAdamId="
            r0.append(r1)
            long r3 = r7.reportingAdamId
            r0.append(r3)
            r0.append(r2)
        L1eb:
            java.lang.String r1 = "debug="
            r0.append(r1)
            java.lang.String r1 = r7.debugInformation
            r0.append(r1)
            java.lang.String r1 = ", play-mode={"
            r0.append(r1)
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r7.playMode
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L204:
            boolean r2 = r1.hasNext()
            java.lang.String r3 = "="
            if (r2 == 0) goto L224
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            r0.append(r4)
            r0.append(r3)
            java.lang.Object r2 = r2.getValue()
            r0.append(r2)
            goto L204
        L224:
            java.lang.String r1 = "}audio-quality-provided={"
            r0.append(r1)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r7.audioQualityProvided
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L233:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L251
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            r0.append(r4)
            r0.append(r3)
            java.lang.Object r2 = r2.getValue()
            r0.append(r2)
            goto L233
        L251:
            java.lang.String r1 = "}audio-quality-targeted={"
            r0.append(r1)
            java.util.Map<java.lang.String, java.lang.Object> r7 = r7.audioQualityTargeted
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L260:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L27e
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            r0.append(r2)
            r0.append(r3)
            java.lang.Object r1 = r1.getValue()
            r0.append(r1)
            goto L260
        L27e:
            java.lang.String r7 = "}}"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r10, int r11) {
            r9 = this;
            int r11 = r9.containerType
            r10.writeInt(r11)
            long r0 = r9.containerAdamId
            r10.writeLong(r0)
            java.lang.String r11 = r9.containerCloudAlbumId
            r10.writeString(r11)
            long r0 = r9.playlistCloudId
            r10.writeLong(r0)
            java.lang.String r11 = r9.playlistCloudLibraryUniversalId
            r10.writeString(r11)
            java.lang.String r11 = r9.playlistGlobalId
            r10.writeString(r11)
            java.lang.String r11 = r9.playlistVersionHash
            r10.writeString(r11)
            java.lang.String r11 = r9.stationId
            r10.writeString(r11)
            java.lang.String r11 = r9.stationHash
            r10.writeString(r11)
            int r11 = r9.itemType
            r10.writeInt(r11)
            int r11 = r9.itemMediaType
            r10.writeInt(r11)
            long r0 = r9.itemCloudId
            r10.writeLong(r0)
            long r0 = r9.itemPurchaseId
            r10.writeLong(r0)
            long r0 = r9.itemSubscriptionId
            r10.writeLong(r0)
            java.lang.String r11 = r9.itemLyricsId
            r10.writeString(r11)
            long r0 = r9.itemDuration
            r10.writeLong(r0)
            long r0 = r9.itemStartPosition
            r10.writeLong(r0)
            long r0 = r9.itemEndPosition
            r10.writeLong(r0)
            int r11 = r9.eventType
            r10.writeInt(r11)
            int r11 = r9.eventEndReasonType
            r10.writeInt(r11)
            int r11 = r9.eventReasonHintType
            r10.writeInt(r11)
            boolean r11 = r9.offline
            byte r11 = (byte) r11
            r10.writeByte(r11)
            boolean r11 = r9.subscriptionEnabled
            byte r11 = (byte) r11
            r10.writeByte(r11)
            java.lang.String r11 = r9.featureName
            r10.writeString(r11)
            java.lang.String r11 = r9.storeFrontId
            r10.writeString(r11)
            long r0 = r9.persistentId
            r10.writeLong(r0)
            java.util.UUID r11 = r9.universalId
            long r0 = r11.getMostSignificantBits()
            r10.writeLong(r0)
            java.util.UUID r11 = r9.universalId
            long r0 = r11.getLeastSignificantBits()
            r10.writeLong(r0)
            long r0 = r9.timestamp
            r10.writeLong(r0)
            int r11 = r9.timeZoneOffset
            r10.writeInt(r11)
            boolean r11 = r9.privateEnabled
            byte r11 = (byte) r11
            r10.writeByte(r11)
            java.lang.String r11 = r9.recommendationId
            r10.writeString(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "trackInfo entry {"
            r11.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Map<?, ?> r1 = r9.trackInfo
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L110
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r4 = r3
        Lc6:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L111
            java.lang.Object r5 = r1.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.Object r5 = r5.getValue()
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto Le5
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            r0.put(r7, r5)
            goto Le6
        Le5:
            r4 = r2
        Le6:
            java.lang.String r7 = "("
            r11.append(r7)
            r11.append(r6)
            r11.append(r7)
            java.lang.Class r8 = r6.getClass()
            r11.append(r8)
            java.lang.String r8 = ")="
            r11.append(r8)
            r11.append(r5)
            r11.append(r7)
            java.lang.Class r5 = r6.getClass()
            r11.append(r5)
            java.lang.String r5 = "))"
            r11.append(r5)
            goto Lc6
        L110:
            r4 = r3
        L111:
            java.lang.String r1 = "}"
            r11.append(r1)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L123
            r10.writeInt(r2)
            r10.writeMap(r0)
            goto L126
        L123:
            r10.writeInt(r3)
        L126:
            if (r4 == 0) goto L145
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackInfo has invalid data: "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = "; extra info: "
            r0.append(r11)
            java.lang.String r11 = r9.toString()
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            p080dc.c.b(r11)
        L145:
            byte[] r11 = r9.timedMetadata
            if (r11 != 0) goto L14a
            goto L14b
        L14a:
            int r3 = r11.length
        L14b:
            r10.writeInt(r3)
            if (r3 <= 0) goto L155
            byte[] r11 = r9.timedMetadata
            r10.writeByteArray(r11)
        L155:
            java.lang.String r11 = r9.clientAppPackageName
            r10.writeString(r11)
            java.lang.String r11 = r9.clientAppVersion
            r10.writeString(r11)
            long r0 = r9.displayType
            r10.writeLong(r0)
            java.lang.String r11 = r9.lyricsLanguage
            r10.writeString(r11)
            int r11 = r9.audioVariantIndex
            r10.writeInt(r11)
            java.util.Map<java.lang.String, java.lang.Integer> r11 = r9.playMode
            r10.writeMap(r11)
            java.util.Map<java.lang.String, java.lang.Object> r11 = r9.audioQualityProvided
            r10.writeMap(r11)
            java.util.Map<java.lang.String, java.lang.Object> r11 = r9.audioQualityTargeted
            r10.writeMap(r11)
            long r0 = r9.reportingAdamId
            r10.writeLong(r0)
            java.lang.String r11 = r9.debugInformation
            r10.writeString(r11)
            int r11 = r9.userPreferenceLyricsSyllable
            r10.writeInt(r11)
            boolean r11 = r9.displayTransliteration
            byte r11 = (byte) r11
            r10.writeByte(r11)
            boolean r11 = r9.displayTranslation
            byte r11 = (byte) r11
            r10.writeByte(r11)
            int r11 = r9.attenuationAvailable
            r10.writeInt(r11)
            int r11 = r9.vocalAttenuationDurationMs
            r10.writeInt(r11)
            boolean r9 = r9.isCollaborative
            byte r9 = (byte) r9
            r10.writeByte(r9)
            return
    }
}
