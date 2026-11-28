package com.apple.android.music.playback.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.playback.util.MetadataUtil;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p195J3.C2495e;
import se.InterfaceC23191e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RadioMediaItem implements PlayerRadioMediaItem, Externalizable {
    public static final Parcelable.Creator<RadioMediaItem> CREATOR = new Parcelable.Creator<RadioMediaItem>() { // from class: com.apple.android.music.playback.model.RadioMediaItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioMediaItem createFromParcel(Parcel parcel) {
            return new RadioMediaItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioMediaItem[] newArray(int i10) {
            return new RadioMediaItem[i10];
        }
    };
    private static final String TAG = "PlayerRadioMediaItem";
    private boolean isLiveRadio;
    protected HashMap<String, MediaItemAsset> mFlavorToAssetMap;
    protected boolean mIsExplicit;
    protected boolean mIsMediaKindVideo;
    protected boolean mIsWidevineEncrypted;
    protected String mStationImageUrl;
    protected String mStationProviderName;
    protected String mStationTitle;
    protected String mStationUrl;
    protected StoreMediaItem mStoreItem;
    protected PlayerRadioMediaItem.StreamType mStreamType;
    private String stationId;
    private String streamingRadioSubType;

    /* JADX INFO: renamed from: com.apple.android.music.playback.model.RadioMediaItem$2 */
    /* JADX INFO: compiled from: MusicApp */
    public class C134792 extends HashMap<String, InterfaceC23191e<String>> {
        public C134792() {
            put(MetadataItem.ID_TYPE_ID3_TITLE, new InterfaceC23191e() { // from class: com.apple.android.music.playback.model.a
                @Override // se.InterfaceC23191e
                /* JADX INFO: renamed from: a */
                public final boolean mo17005a(String str) {
                    return this.f46965a.lambda$new$0(str);
                }
            });
            put(MetadataItem.ID_TYPE_ID3_USER_URL, new InterfaceC23191e() { // from class: com.apple.android.music.playback.model.b
                @Override // se.InterfaceC23191e
                /* JADX INFO: renamed from: a */
                public final boolean mo17005a(String str) {
                    return this.f46966a.lambda$new$1(str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$new$0(String str) {
            RadioMediaItem radioMediaItem = RadioMediaItem.this;
            boolean zIsValid = radioMediaItem.isValid(str, radioMediaItem.mStationTitle);
            if (zIsValid) {
                RadioMediaItem.this.mStationTitle = str;
            }
            return zIsValid;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$new$1(String str) {
            RadioMediaItem radioMediaItem = RadioMediaItem.this;
            boolean zIsValid = radioMediaItem.isValid(str, radioMediaItem.mStationImageUrl);
            if (zIsValid) {
                RadioMediaItem.this.mStationImageUrl = str;
            }
            return zIsValid;
        }
    }

    public RadioMediaItem(PlayerRadioStation playerRadioStation) {
        this.mFlavorToAssetMap = new HashMap<>();
        this.mStationTitle = playerRadioStation.getTitle();
        this.mStationUrl = playerRadioStation.getUrl();
        this.mStationImageUrl = playerRadioStation.getImageUrl();
        this.mStationProviderName = playerRadioStation.getStationProviderName();
        this.mIsExplicit = playerRadioStation.isExplicit();
        this.mIsMediaKindVideo = playerRadioStation.isMediaKindVideo();
        this.mIsWidevineEncrypted = playerRadioStation.getHasWidevineEncryption();
        this.isLiveRadio = playerRadioStation.isLiveRadio();
        this.stationId = playerRadioStation.getId();
        this.streamingRadioSubType = playerRadioStation.getStreamingRadioSubType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValid(String str, String str2) {
        return (str == null || str.isEmpty() || !(str2 != null ? str2.equals(str) ^ true : true)) ? false : true;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public void addAssetForFlavor(String str, MediaItemAsset mediaItemAsset) {
        this.mFlavorToAssetMap.put(str, mediaItemAsset);
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String assetsRootDir() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int containerCollaboratorStatus() {
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getAlbumArtistName() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getAlbumArtistName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getAlbumDiscCount() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return 0;
        }
        return storeMediaItem.getAlbumDiscCount();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getAlbumDiscNumber() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return 0;
        }
        return storeMediaItem.getAlbumDiscNumber();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getAlbumSubscriptionStoreId() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getAlbumSubscriptionStoreId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getAlbumTitle() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getAlbumTitle();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getAlbumTrackCount() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return 0;
        }
        return storeMediaItem.getAlbumTrackCount();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getAlbumTrackNumber() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return 0;
        }
        return storeMediaItem.getAlbumTrackNumber();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getArtistName() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getArtistName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getArtistSubscriptionStoreId() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getArtistSubscriptionStoreId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getArtworkBackgroundColor() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return -1;
        }
        return storeMediaItem.getArtworkBackgroundColor();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String[] getArtworkJoeColors() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem != null) {
            return storeMediaItem.artworkJoeColors;
        }
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getArtworkUrl() {
        return getArtworkUrl(512, 512);
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getAssetUrl() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public Pair<String, String> getAssetUrlForPreferredFlavor(String[] strArr) {
        String streamUrl = null;
        String strM3980a = "";
        String strM3980a2 = "";
        for (String str : strArr) {
            for (Map.Entry<String, MediaItemAsset> entry : this.mFlavorToAssetMap.entrySet()) {
                String key = entry.getKey();
                streamUrl = entry.getValue().getStreamUrl();
                if (key.equalsIgnoreCase(str) && streamUrl != null) {
                    return new Pair<>(streamUrl, str);
                }
                strM3980a2 = C2495e.m3980a(strM3980a2, key, " ");
            }
            strM3980a = C2495e.m3980a(strM3980a, str, " ");
        }
        return new Pair<>(streamUrl, strM3980a2);
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getAttribution() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getAttribution();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAudioTraits() {
        return AudioCapability.Undefined.getValue();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getCloudLibraryUniversalId() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getCollectionPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getComposerName() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getComposerName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getCustomLyrics() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getCustomLyrics();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetType() {
        return 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getDownloadMediaAssetUrl() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetVariant() {
        return -1;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getDuration() {
        return -1L;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public Map<String, Object> getEditorialVideos() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getExplicitContentRating() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return 0;
        }
        return storeMediaItem.getExplicitContentRating();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getGenreName() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getGenreName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getLikeState() {
        return 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerRadioMediaItem
    public PlayerMediaItem getMediaItem(String[] strArr) {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaybackEndpointParams() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getPlaybackEndpointType() {
        return 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaybackQueryParams() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaybackSource() {
        PlayerRadioMediaItem.StreamType streamType = this.mStreamType;
        if (streamType == PlayerRadioMediaItem.StreamType.M3U) {
            return PlaybackSource.M3U_STREAMING;
        }
        if (streamType == PlayerRadioMediaItem.StreamType.HLS) {
            return PlaybackSource.HLS_STREAMING;
        }
        if (streamType == PlayerRadioMediaItem.StreamType.PLS) {
            return PlaybackSource.PLS_STREAMING;
        }
        return streamType == PlayerRadioMediaItem.StreamType.Shoutcast ? PlaybackSource.URL_STREAMING : PlaybackSource.UNKNOWN;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getPlaybackStoreId() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return "";
        }
        return storeMediaItem.getPlaybackStoreId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPlaylistItemPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaylistSubscriptionStoreId() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getRadioLikeState() {
        return 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getRadioStationId() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        return storeMediaItem != null ? storeMediaItem.getRadioStationId() : this.stationId;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized Date getReleaseDate() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getReleaseDate();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getReportingAdamId() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public SocialProfile getSocialProfile() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getStationProviderName() {
        return this.mStationProviderName;
    }

    @Override // com.apple.android.music.playback.model.PlayerRadioMediaItem
    public PlayerMediaItem getStoreItem() {
        return this.mStoreItem;
    }

    @Override // com.apple.android.music.playback.model.PlayerRadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public PlayerRadioMediaItem.StreamType getStreamType() {
        return this.mStreamType;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getSubscriptionStoreId() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return null;
        }
        return storeMediaItem.getSubscriptionStoreId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getTitle() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem != null) {
            return storeMediaItem.getTitle();
        }
        return this.mStationTitle;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getType() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return 0;
        }
        return storeMediaItem.getType();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized String getUrl() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem != null) {
            return storeMediaItem.getUrl();
        }
        return this.mStationUrl;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized boolean hasCustomLyrics() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return false;
        }
        return storeMediaItem.hasCustomLyrics();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasDynamicMetadata() {
        return true;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized boolean hasLyricsAvailable() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return false;
        }
        return storeMediaItem.hasLyricsAvailable();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean inLibrary() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isCacheable() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isDownloadedAsset() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized boolean isExplicitContent() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem != null) {
            return storeMediaItem.isExplicitContent();
        }
        return this.mIsExplicit;
    }

    @Override // com.apple.android.music.playback.model.PlayerRadioMediaItem
    public boolean isExplicitStation() {
        return this.mIsExplicit;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromCollaborativeContainer() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromContinuousPlayback() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isLiveRadio() {
        return this.isLiveRadio;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isMediaKindVideo() {
        return this.mIsMediaKindVideo;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isPlayableContent() {
        return true;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isRadioEpisode() {
        if (this.streamingRadioSubType == null) {
            return false;
        }
        return this.streamingRadioSubType.equals(Integer.toString(RadioStation.StreamingRadioSubType.EPISODE.getTypeId()));
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isVocalAttenuationAllowed() {
        return false;
    }

    public boolean isWidevineEncrypted() {
        return this.mIsWidevineEncrypted;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long reactionCount() {
        return 0L;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws ClassNotFoundException, IOException {
        this.mFlavorToAssetMap = (HashMap) objectInput.readObject();
        this.mStationTitle = (String) objectInput.readObject();
        this.mStationUrl = (String) objectInput.readObject();
        this.mStationImageUrl = (String) objectInput.readObject();
        this.mStreamType = (PlayerRadioMediaItem.StreamType) objectInput.readObject();
        this.mIsExplicit = objectInput.readBoolean();
        this.mIsMediaKindVideo = objectInput.readBoolean();
        this.mIsWidevineEncrypted = objectInput.readBoolean();
        this.isLiveRadio = objectInput.readBoolean();
        this.stationId = (String) objectInput.readObject();
        this.streamingRadioSubType = (String) objectInput.readObject();
    }

    public void setStreamType(PlayerRadioMediaItem.StreamType streamType) {
        this.mStreamType = streamType;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized boolean shouldBookmarkPlayPosition() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem == null) {
            return false;
        }
        return storeMediaItem.shouldBookmarkPlayPosition();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean shouldShowComposerAsArtist() {
        return false;
    }

    public boolean updatePlaybackMetadata(List<MetadataItem> list) {
        boolean z10;
        Iterator<MetadataItem> it = list.iterator();
        do {
            z10 = false;
            if (it.hasNext()) {
            }
            return z10;
        } while ("PRIV".equals(it.next().getId()));
        C134792 c134792 = new C134792();
        for (MetadataItem metadataItem : list) {
            String id2 = metadataItem.getId();
            if (c134792.containsKey(id2)) {
                boolean zMo17005a = c134792.get(id2).mo17005a(metadataItem.valueAsString()) | z10;
                c134792.remove(id2);
                z10 = zMo17005a;
            }
        }
        return z10;
    }

    public synchronized void updateStoreMetadata(StoreMediaItem storeMediaItem) {
        this.mStoreItem = storeMediaItem;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.mFlavorToAssetMap);
        objectOutput.writeObject(this.mStationTitle);
        objectOutput.writeObject(this.mStationUrl);
        objectOutput.writeObject(this.mStationImageUrl);
        objectOutput.writeObject(this.mStreamType);
        objectOutput.writeBoolean(this.mIsExplicit);
        objectOutput.writeBoolean(this.mIsMediaKindVideo);
        objectOutput.writeBoolean(this.mIsWidevineEncrypted);
        objectOutput.writeBoolean(this.isLiveRadio);
        objectOutput.writeObject(this.stationId);
        objectOutput.writeObject(this.streamingRadioSubType);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mFlavorToAssetMap.size());
        for (Map.Entry<String, MediaItemAsset> entry : this.mFlavorToAssetMap.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeParcelable(entry.getValue(), i10);
        }
        parcel.writeString(this.mStationTitle);
        parcel.writeString(this.mStationUrl);
        parcel.writeString(this.mStationImageUrl);
        parcel.writeInt(this.mStreamType.ordinal());
        parcel.writeInt(this.mIsExplicit ? 1 : 0);
        parcel.writeInt(this.mIsMediaKindVideo ? 1 : 0);
        parcel.writeInt(this.mIsWidevineEncrypted ? 1 : 0);
        parcel.writeInt(this.isLiveRadio ? 1 : 0);
        parcel.writeString(this.stationId);
        parcel.writeString(this.streamingRadioSubType);
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getArtworkUrl(int i10, int i11) {
        synchronized (this) {
            try {
                StoreMediaItem storeMediaItem = this.mStoreItem;
                if (storeMediaItem != null && this.mStationImageUrl == null) {
                    return storeMediaItem.getArtworkUrl(i10, i11);
                }
                String str = this.mStationImageUrl;
                if (str != null) {
                    return MetadataUtil.replaceArtworkUrlDimensions(str, i10, i11, "cc");
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public RadioMediaItem(Parcel parcel) {
        this.mFlavorToAssetMap = new HashMap<>();
        int i10 = parcel.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            this.mFlavorToAssetMap.put(parcel.readString(), (MediaItemAsset) parcel.readParcelable(MediaItemAsset.class.getClassLoader()));
        }
        this.mStationTitle = parcel.readString();
        this.mStationUrl = parcel.readString();
        this.mStationImageUrl = parcel.readString();
        this.mStreamType = PlayerRadioMediaItem.StreamType.values()[parcel.readInt()];
        this.mIsExplicit = parcel.readInt() == 1;
        this.mIsMediaKindVideo = parcel.readInt() == 1;
        this.mIsWidevineEncrypted = parcel.readInt() == 1;
        this.isLiveRadio = parcel.readInt() == 1;
        this.stationId = parcel.readString();
        this.streamingRadioSubType = parcel.readString();
    }

    public RadioMediaItem() {
        this.mFlavorToAssetMap = null;
        this.mStationTitle = null;
        this.mStationUrl = null;
        this.mStationImageUrl = null;
        this.mIsExplicit = false;
        this.mIsMediaKindVideo = false;
        this.mIsWidevineEncrypted = false;
    }
}
