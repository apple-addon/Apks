package com.apple.android.music.playback.reporting;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.playback.util.IdGenerator;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import p603dc.C18088c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlayActivityEvent implements Parcelable {
    public static final Parcelable.Creator<PlayActivityEvent> CREATOR = new Parcelable.Creator<PlayActivityEvent>() { // from class: com.apple.android.music.playback.reporting.PlayActivityEvent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PlayActivityEvent createFromParcel(Parcel parcel) {
            return new PlayActivityEvent(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PlayActivityEvent[] newArray(int i10) {
            return new PlayActivityEvent[i10];
        }
    };
    private static final String TAG = "PlayActivityEvent";
    private static final IdGenerator idGenerator = new IdGenerator();
    final int attenuationAvailable;
    Map<String, Object> audioQualityProvided;
    Map<String, Object> audioQualityTargeted;
    final int audioVariantIndex;
    final String clientAppPackageName;
    final String clientAppVersion;
    final long containerAdamId;
    final String containerCloudAlbumId;
    final int containerType;
    final String debugInformation;
    boolean displayTranslation;
    boolean displayTransliteration;
    final long displayType;
    final int eventEndReasonType;
    final int eventReasonHintType;
    final int eventType;
    final String featureName;
    boolean isCollaborative;
    final long itemCloudId;
    final long itemDuration;
    final long itemEndPosition;
    final String itemLyricsId;
    final int itemMediaType;
    final long itemPurchaseId;
    final long itemStartPosition;
    final long itemSubscriptionId;
    final int itemType;
    final String lyricsLanguage;
    final boolean offline;
    final long persistentId;
    Map<String, Integer> playMode;
    final long playlistCloudId;
    final String playlistCloudLibraryUniversalId;
    final String playlistGlobalId;
    final String playlistVersionHash;
    final boolean privateEnabled;
    final String recommendationId;
    final long reportingAdamId;
    final String stationHash;
    final String stationId;
    final String storeFrontId;
    final boolean subscriptionEnabled;
    final int timeZoneOffset;
    final byte[] timedMetadata;
    final long timestamp;
    final Map<?, ?> trackInfo;
    final UUID universalId;
    final int userPreferenceLyricsSyllable;
    final int vocalAttenuationDurationMs;

    public /* synthetic */ PlayActivityEvent(Parcel parcel, int i10) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PlayActivityEvent) && this.persistentId == ((PlayActivityEvent) obj).persistentId;
    }

    public int getAttenuationAvailable() {
        return this.attenuationAvailable;
    }

    public int getAudioVariantIndex() {
        return this.audioVariantIndex;
    }

    public String getClientAppPackageName() {
        return this.clientAppPackageName;
    }

    public String getClientAppVersion() {
        return this.clientAppVersion;
    }

    public long getContainerAdamId() {
        return this.containerAdamId;
    }

    public String getContainerCloudAlbumId() {
        return this.containerCloudAlbumId;
    }

    public int getContainerType() {
        return this.containerType;
    }

    public String getDebugInformation() {
        return this.debugInformation;
    }

    public boolean getDisplayTranslation() {
        return this.displayTranslation;
    }

    public boolean getDisplayTransliteration() {
        return this.displayTransliteration;
    }

    public long getDisplayType() {
        return this.displayType;
    }

    public int getEventEndReasonType() {
        return this.eventEndReasonType;
    }

    public int getEventReasonHintType() {
        return this.eventReasonHintType;
    }

    public int getEventType() {
        return this.eventType;
    }

    public String getFeatureName() {
        return this.featureName;
    }

    public long getItemCloudId() {
        return this.itemCloudId;
    }

    public long getItemDuration() {
        return this.itemDuration;
    }

    public long getItemEndPosition() {
        return this.itemEndPosition;
    }

    public String getItemLyricsId() {
        return this.itemLyricsId;
    }

    public int getItemMediaType() {
        return this.itemMediaType;
    }

    public long getItemPurchaseId() {
        return this.itemPurchaseId;
    }

    public long getItemStartPosition() {
        return this.itemStartPosition;
    }

    public long getItemSubscriptionId() {
        return this.itemSubscriptionId;
    }

    public int getItemType() {
        return this.itemType;
    }

    public String getLyricsLanguage() {
        return this.lyricsLanguage;
    }

    public long getPersistentId() {
        return this.persistentId;
    }

    public Map<String, Integer> getPlayMode() {
        return this.playMode;
    }

    public long getPlaylistCloudId() {
        return this.playlistCloudId;
    }

    public String getPlaylistCloudLibraryUniversalId() {
        return this.playlistCloudLibraryUniversalId;
    }

    public String getPlaylistGlobalId() {
        return this.playlistGlobalId;
    }

    public String getPlaylistVersionHash() {
        return this.playlistVersionHash;
    }

    public String getRecommendationId() {
        return this.recommendationId;
    }

    public long getReportingAdamId() {
        return this.reportingAdamId;
    }

    public String getStationHash() {
        return this.stationHash;
    }

    public String getStationId() {
        return this.stationId;
    }

    public String getStoreFrontId() {
        return this.storeFrontId;
    }

    public int getTimeZoneOffset() {
        return this.timeZoneOffset;
    }

    public byte[] getTimedMetadata() {
        return this.timedMetadata;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public Map<?, ?> getTrackInfo() {
        return this.trackInfo;
    }

    public UUID getUniversalId() {
        return this.universalId;
    }

    public int getUserPreferenceLyricsSyllable() {
        return this.userPreferenceLyricsSyllable;
    }

    public int getVocalAttenuationDurationMs() {
        return this.vocalAttenuationDurationMs;
    }

    public int hashCode() {
        long j10 = this.persistentId;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public boolean isCollaborative() {
        return this.isCollaborative;
    }

    public boolean isOffline() {
        return this.offline;
    }

    public boolean isPrivateEnabled() {
        return this.privateEnabled;
    }

    public boolean isSubscriptionEnabled() {
        return this.subscriptionEnabled;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PlayActivityEvent{");
        if (this.containerType != 0) {
            sb2.append("containerType=");
            sb2.append(this.containerType);
            sb2.append(", ");
        }
        if (this.containerAdamId != 0) {
            sb2.append("containerAdamId=");
            sb2.append(this.containerAdamId);
            sb2.append(", ");
        }
        if (this.containerCloudAlbumId != null) {
            sb2.append("containerCloudAlbumId=");
            sb2.append(this.containerCloudAlbumId);
            sb2.append(", ");
        }
        if (this.playlistCloudId != 0) {
            sb2.append("playlistCloudId=");
            sb2.append(this.playlistCloudId);
            sb2.append(", ");
        }
        if (this.playlistCloudLibraryUniversalId != null) {
            sb2.append("playlistCloudLibraryUniversalId=");
            sb2.append(this.playlistCloudLibraryUniversalId);
            sb2.append(", ");
        }
        if (this.playlistGlobalId != null) {
            sb2.append("playlistGlobalId=");
            sb2.append(this.playlistGlobalId);
            sb2.append(", ");
        }
        if (this.playlistVersionHash != null) {
            sb2.append("playlistVersionHash=");
            sb2.append(this.playlistVersionHash);
            sb2.append(", ");
        }
        if (this.stationId != null) {
            sb2.append("stationId=");
            sb2.append(this.stationId);
            sb2.append(", ");
        }
        if (this.stationHash != null) {
            sb2.append("stationHash=");
            sb2.append(this.stationHash);
            sb2.append(", ");
        }
        if (this.itemType != 0) {
            sb2.append("itemType=");
            sb2.append(this.itemType);
            sb2.append(", ");
        }
        sb2.append("itemMediaType=");
        sb2.append(this.itemMediaType);
        sb2.append(", ");
        if (this.itemCloudId != 0) {
            sb2.append("itemCloudId=");
            sb2.append(this.itemCloudId);
            sb2.append(", ");
        }
        if (this.itemPurchaseId != 0) {
            sb2.append("itemPurchaseId=");
            sb2.append(this.itemPurchaseId);
            sb2.append(", ");
        }
        if (this.itemSubscriptionId != 0) {
            sb2.append("itemSubscriptionId=");
            sb2.append(this.itemSubscriptionId);
            sb2.append(", ");
        }
        if (this.itemLyricsId != null) {
            sb2.append("itemLyricsId=");
            sb2.append(this.itemLyricsId);
            sb2.append(", ");
        }
        sb2.append("itemDuration=");
        sb2.append(this.itemDuration);
        sb2.append(", itemStartPosition=");
        sb2.append(this.itemStartPosition);
        sb2.append(", itemEndPosition=");
        sb2.append(this.itemEndPosition);
        sb2.append(", offline=");
        sb2.append(this.offline);
        sb2.append(", subscriptionEnabled=");
        sb2.append(this.subscriptionEnabled);
        sb2.append(", ");
        if (this.featureName != null) {
            sb2.append("featureName=");
            sb2.append(this.featureName);
            sb2.append(", ");
        }
        if (this.storeFrontId != null) {
            sb2.append("storeFrontId=");
            sb2.append(this.storeFrontId);
            sb2.append(", ");
        }
        sb2.append("persistentId=");
        sb2.append(this.persistentId);
        sb2.append(", timestamp=");
        sb2.append(this.timestamp);
        sb2.append(", timeZoneOffset=");
        sb2.append(this.timeZoneOffset);
        sb2.append(", displayType=");
        sb2.append(this.displayType);
        sb2.append(", lyricsLanguage=");
        sb2.append(this.lyricsLanguage);
        sb2.append(", userPreferenceLyricsSyllable=");
        sb2.append(this.userPreferenceLyricsSyllable);
        sb2.append(", display-transliteration=");
        sb2.append(this.displayTransliteration);
        sb2.append(", display-translation=");
        sb2.append(this.displayTranslation);
        sb2.append(", attenuation-available=");
        sb2.append(this.attenuationAvailable);
        sb2.append(", vocal-attenuation-duration-in-milliseconds=");
        sb2.append(this.vocalAttenuationDurationMs);
        sb2.append(", audioVariantIndex=");
        sb2.append(this.audioVariantIndex);
        sb2.append(", ");
        if (this.reportingAdamId != 0) {
            sb2.append("reportingAdamId=");
            sb2.append(this.reportingAdamId);
            sb2.append(", ");
        }
        sb2.append("debug=");
        sb2.append(this.debugInformation);
        sb2.append(", play-mode={");
        for (Map.Entry<String, Integer> entry : this.playMode.entrySet()) {
            sb2.append((Object) entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
        }
        sb2.append("}audio-quality-provided={");
        for (Map.Entry<String, Object> entry2 : this.audioQualityProvided.entrySet()) {
            sb2.append((Object) entry2.getKey());
            sb2.append("=");
            sb2.append(entry2.getValue());
        }
        sb2.append("}audio-quality-targeted={");
        for (Map.Entry<String, Object> entry3 : this.audioQualityTargeted.entrySet()) {
            sb2.append((Object) entry3.getKey());
            sb2.append("=");
            sb2.append(entry3.getValue());
        }
        sb2.append("}}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        boolean z10;
        parcel.writeInt(this.containerType);
        parcel.writeLong(this.containerAdamId);
        parcel.writeString(this.containerCloudAlbumId);
        parcel.writeLong(this.playlistCloudId);
        parcel.writeString(this.playlistCloudLibraryUniversalId);
        parcel.writeString(this.playlistGlobalId);
        parcel.writeString(this.playlistVersionHash);
        parcel.writeString(this.stationId);
        parcel.writeString(this.stationHash);
        parcel.writeInt(this.itemType);
        parcel.writeInt(this.itemMediaType);
        parcel.writeLong(this.itemCloudId);
        parcel.writeLong(this.itemPurchaseId);
        parcel.writeLong(this.itemSubscriptionId);
        parcel.writeString(this.itemLyricsId);
        parcel.writeLong(this.itemDuration);
        parcel.writeLong(this.itemStartPosition);
        parcel.writeLong(this.itemEndPosition);
        parcel.writeInt(this.eventType);
        parcel.writeInt(this.eventEndReasonType);
        parcel.writeInt(this.eventReasonHintType);
        parcel.writeByte(this.offline ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.subscriptionEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.featureName);
        parcel.writeString(this.storeFrontId);
        parcel.writeLong(this.persistentId);
        parcel.writeLong(this.universalId.getMostSignificantBits());
        parcel.writeLong(this.universalId.getLeastSignificantBits());
        parcel.writeLong(this.timestamp);
        parcel.writeInt(this.timeZoneOffset);
        parcel.writeByte(this.privateEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.recommendationId);
        StringBuilder sb2 = new StringBuilder("trackInfo entry {");
        HashMap map = new HashMap();
        Map<?, ?> map2 = this.trackInfo;
        if (map2 != null) {
            z10 = false;
            for (Map.Entry<?, ?> entry : map2.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key instanceof String) {
                    map.put((String) key, value);
                } else {
                    z10 = true;
                }
                sb2.append("(");
                sb2.append(key);
                sb2.append("(");
                sb2.append(key.getClass());
                sb2.append(")=");
                sb2.append(value);
                sb2.append("(");
                sb2.append(key.getClass());
                sb2.append("))");
                z10 = z10;
            }
        } else {
            z10 = false;
        }
        sb2.append("}");
        if (map.isEmpty()) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeMap(map);
        }
        if (z10) {
            C18088c.m24075b("TrackInfo has invalid data: " + ((CharSequence) sb2) + "; extra info: " + toString());
        }
        byte[] bArr = this.timedMetadata;
        int length = bArr != null ? bArr.length : 0;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeByteArray(this.timedMetadata);
        }
        parcel.writeString(this.clientAppPackageName);
        parcel.writeString(this.clientAppVersion);
        parcel.writeLong(this.displayType);
        parcel.writeString(this.lyricsLanguage);
        parcel.writeInt(this.audioVariantIndex);
        parcel.writeMap(this.playMode);
        parcel.writeMap(this.audioQualityProvided);
        parcel.writeMap(this.audioQualityTargeted);
        parcel.writeLong(this.reportingAdamId);
        parcel.writeString(this.debugInformation);
        parcel.writeInt(this.userPreferenceLyricsSyllable);
        parcel.writeByte(this.displayTransliteration ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.displayTranslation ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.attenuationAvailable);
        parcel.writeInt(this.vocalAttenuationDurationMs);
        parcel.writeByte(this.isCollaborative ? (byte) 1 : (byte) 0);
    }

    public PlayActivityEvent(PlayActivityEventBuilder playActivityEventBuilder) {
        this.playMode = new HashMap();
        this.audioQualityProvided = new HashMap();
        this.audioQualityTargeted = new HashMap();
        this.containerType = playActivityEventBuilder.containerType;
        this.containerAdamId = playActivityEventBuilder.containerAdamId;
        this.containerCloudAlbumId = playActivityEventBuilder.containerCloudAlbumId;
        this.playlistCloudId = playActivityEventBuilder.playlistCloudId;
        this.playlistCloudLibraryUniversalId = playActivityEventBuilder.playlistCloudLibraryUniversalId;
        this.playlistGlobalId = playActivityEventBuilder.playlistGlobalId;
        this.playlistVersionHash = playActivityEventBuilder.playlistVersionHash;
        this.stationId = playActivityEventBuilder.stationId;
        this.stationHash = playActivityEventBuilder.stationHash;
        this.itemType = playActivityEventBuilder.itemType;
        this.itemMediaType = playActivityEventBuilder.itemMediaType;
        this.itemCloudId = playActivityEventBuilder.itemCloudId;
        this.itemPurchaseId = playActivityEventBuilder.itemPurchaseId;
        this.itemSubscriptionId = playActivityEventBuilder.itemSubscriptionId;
        this.itemLyricsId = playActivityEventBuilder.itemLyricsId;
        this.itemDuration = playActivityEventBuilder.itemDuration;
        this.itemStartPosition = playActivityEventBuilder.itemStartPosition;
        this.itemEndPosition = playActivityEventBuilder.itemEndPosition;
        this.eventType = playActivityEventBuilder.eventType;
        this.eventEndReasonType = playActivityEventBuilder.eventEndReasonType;
        this.eventReasonHintType = playActivityEventBuilder.eventReasonHintType;
        this.offline = playActivityEventBuilder.offline;
        this.subscriptionEnabled = playActivityEventBuilder.subscriptionEnabled;
        this.featureName = playActivityEventBuilder.featureName;
        this.storeFrontId = playActivityEventBuilder.storeFrontId;
        long j10 = playActivityEventBuilder.persistentId;
        this.persistentId = j10 == 0 ? idGenerator.generateId() : j10;
        UUID uuid = playActivityEventBuilder.universalId;
        this.universalId = uuid == null ? UUID.randomUUID() : uuid;
        long j11 = playActivityEventBuilder.timestamp;
        this.timestamp = j11 == 0 ? System.currentTimeMillis() : j11;
        int i10 = playActivityEventBuilder.timeZoneOffset;
        this.timeZoneOffset = i10 == 0 ? TimeZone.getDefault().getOffset(new Date().getTime()) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE : i10;
        this.privateEnabled = playActivityEventBuilder.privateEnabled;
        this.recommendationId = playActivityEventBuilder.recommendationId;
        this.trackInfo = playActivityEventBuilder.trackInfo;
        this.timedMetadata = playActivityEventBuilder.timedMetadata;
        this.clientAppPackageName = playActivityEventBuilder.clientAppPackageName;
        this.clientAppVersion = playActivityEventBuilder.clientAppVersion;
        this.displayType = playActivityEventBuilder.displayType;
        this.lyricsLanguage = playActivityEventBuilder.lyricsLanguage;
        this.audioVariantIndex = playActivityEventBuilder.audioVariantIndex;
        this.playMode = playActivityEventBuilder.playMode;
        this.audioQualityProvided = playActivityEventBuilder.audioQualityProvided;
        this.audioQualityTargeted = playActivityEventBuilder.audioQualityTargeted;
        this.reportingAdamId = playActivityEventBuilder.reportingAdamId;
        this.debugInformation = playActivityEventBuilder.debugInformation;
        this.userPreferenceLyricsSyllable = playActivityEventBuilder.userPreferenceLyricsSyllable;
        this.displayTransliteration = playActivityEventBuilder.displayTransliteration;
        this.displayTranslation = playActivityEventBuilder.displayTranslation;
        this.attenuationAvailable = playActivityEventBuilder.attenuationAvailable;
        this.vocalAttenuationDurationMs = playActivityEventBuilder.vocalAttenuationDurationMs;
        this.isCollaborative = playActivityEventBuilder.isCollaborative;
    }

    private PlayActivityEvent(Parcel parcel) {
        this.playMode = new HashMap();
        this.audioQualityProvided = new HashMap();
        this.audioQualityTargeted = new HashMap();
        this.containerType = parcel.readInt();
        this.containerAdamId = parcel.readLong();
        this.containerCloudAlbumId = parcel.readString();
        this.playlistCloudId = parcel.readLong();
        this.playlistCloudLibraryUniversalId = parcel.readString();
        this.playlistGlobalId = parcel.readString();
        this.playlistVersionHash = parcel.readString();
        this.stationId = parcel.readString();
        this.stationHash = parcel.readString();
        this.itemType = parcel.readInt();
        this.itemMediaType = parcel.readInt();
        this.itemCloudId = parcel.readLong();
        this.itemPurchaseId = parcel.readLong();
        this.itemSubscriptionId = parcel.readLong();
        this.itemLyricsId = parcel.readString();
        this.itemDuration = parcel.readLong();
        this.itemStartPosition = parcel.readLong();
        this.itemEndPosition = parcel.readLong();
        this.eventType = parcel.readInt();
        this.eventEndReasonType = parcel.readInt();
        this.eventReasonHintType = parcel.readInt();
        this.offline = parcel.readByte() != 0;
        this.subscriptionEnabled = parcel.readByte() != 0;
        this.featureName = parcel.readString();
        this.storeFrontId = parcel.readString();
        this.persistentId = parcel.readLong();
        this.universalId = new UUID(parcel.readLong(), parcel.readLong());
        this.timestamp = parcel.readLong();
        this.timeZoneOffset = parcel.readInt();
        this.privateEnabled = parcel.readByte() != 0;
        this.recommendationId = parcel.readString();
        if (parcel.readInt() == 1) {
            HashMap map = new HashMap();
            parcel.readMap(map, PlayActivityEvent.class.getClassLoader());
            this.trackInfo = map;
        } else {
            this.trackInfo = null;
        }
        int i10 = parcel.readInt();
        if (i10 > 0) {
            byte[] bArr = new byte[i10];
            this.timedMetadata = bArr;
            parcel.readByteArray(bArr);
        } else {
            this.timedMetadata = null;
        }
        this.clientAppPackageName = parcel.readString();
        this.clientAppVersion = parcel.readString();
        this.displayType = parcel.readLong();
        this.lyricsLanguage = parcel.readString();
        this.audioVariantIndex = parcel.readInt();
        HashMap map2 = new HashMap();
        parcel.readMap(map2, PlayActivityEvent.class.getClassLoader());
        this.playMode = map2;
        HashMap map3 = new HashMap();
        parcel.readMap(map3, PlayActivityEvent.class.getClassLoader());
        this.audioQualityProvided = map3;
        HashMap map4 = new HashMap();
        parcel.readMap(map4, PlayActivityEvent.class.getClassLoader());
        this.audioQualityTargeted = map4;
        this.reportingAdamId = parcel.readLong();
        this.debugInformation = parcel.readString();
        this.userPreferenceLyricsSyllable = parcel.readInt();
        this.displayTransliteration = parcel.readByte() == 1;
        this.displayTranslation = parcel.readByte() == 1;
        this.attenuationAvailable = parcel.readInt();
        this.vocalAttenuationDurationMs = parcel.readInt();
        this.isCollaborative = parcel.readByte() != 0;
    }
}
