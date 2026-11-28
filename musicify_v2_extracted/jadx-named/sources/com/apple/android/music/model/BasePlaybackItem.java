package com.apple.android.music.model;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.typeadapter.ContentRatingsTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePlaybackItem extends BaseContentItem implements PlaybackItem {
    private static final float POPULARITY_THRESHOLD = 0.7f;

    @SerializedName("shouldBookmarkPlayPosition")
    private boolean bookmarkPlayPosition;
    protected long cloudId;
    private String cloudLibraryUniversalId;

    @SerializedName("collectionId")
    protected String collectionId;

    @SerializedName("collectionName")
    protected String collectionName;
    private String containerId;

    @SerializedName("contentRatingsBySystem")
    @JsonAdapter(ContentRatingsTypeAdapter.class)
    protected ContentRating contentRating;
    private String customLyrics;

    @SerializedName("discNumber")
    public int discNumber;
    private String downloadLocation;
    private String downloadParams;
    protected boolean explicit;
    private long fileSize;
    private boolean hasCustomLyrics;

    @SerializedName("hasLyrics")
    private boolean hasLyrics;
    private boolean hasTimeSyncedLyrics;
    private long isArtistUploadedContent;
    private boolean isPlaying;
    private boolean isPlaylistEditorialSpatial;
    protected int likeState;
    private long offLineLyricsExpirationDateMillis;
    private String offlineLyricsFilePath;
    protected int pinAction;
    private Map<?, ?> playActivityTrackInfo;
    private int playbackEndPointType;
    private float popularity;
    protected long queueId;
    private int radioLikeState;
    private boolean reportPlayActivity;

    @SerializedName("shortUrl")
    protected String shortUrl;

    @SerializedName("stationProviderName")
    protected String stationProviderName;
    private String subscriptionStoreId;

    @SerializedName("trackNumber")
    public int trackNumber;

    public BasePlaybackItem(int i10) {
        super(i10);
        this.playbackEndPointType = 3;
        this.reportPlayActivity = true;
        this.isPlaying = false;
        this.playActivityTrackInfo = Collections.EMPTY_MAP;
        this.isArtistUploadedContent = 0L;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String customLyrics() {
        return this.customLyrics;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BasePlaybackItem) {
            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) obj;
            String str = this.f46767id;
            if (str != null && str.equals(basePlaybackItem.f46767id)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getAlbumDiscNumber() {
        return this.discNumber;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem
    public String getArtistName() {
        return this.artistName;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getAssetUrl() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getCaption() {
        return null;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getCloudId() {
        return this.cloudId;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getCloudLibraryUniversalId() {
        return this.cloudLibraryUniversalId;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getCollectionId() {
        return this.collectionId;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getCollectionName() {
        return this.collectionName;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getContainerId() {
        return this.containerId;
    }

    public ContentRating getContentRating() {
        return this.contentRating;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getDownloadLocation() {
        return this.downloadLocation;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getDownloadParams() {
        return this.downloadParams;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getFileSize() {
        return this.fileSize;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
        return this.likeState;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getNowPlayingSubtitle() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.artistName;
        if (str != null && !str.isEmpty()) {
            sb2.append(this.artistName);
        }
        return sb2.toString();
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getNowPlayingTitle() {
        return this.name;
    }

    public Offer getOffer() {
        return this.offer;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
        return this.pinAction;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public Map<?, ?> getPlayActivityTrackInfo() {
        return this.playActivityTrackInfo;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getPlaybackDuration() {
        return this.offer.duration;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getPlaybackEndpointType() {
        return this.playbackEndPointType;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getPopularity() {
        return this.popularity;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPosition() {
        return this.trackNumber;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getQueueId() {
        return this.queueId;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getRadioLikeState() {
        return this.radioLikeState;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getShortUrl() {
        return this.shortUrl;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getStationProviderName() {
        return this.stationProviderName;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        return this.collectionName;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String getSubscriptionStoreId() {
        return this.subscriptionStoreId;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getTrackNumber() {
        return this.trackNumber;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasCustomLyrics() {
        return this.hasCustomLyrics;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasLyrics() {
        return this.hasLyrics;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasOfflineLyrics() {
        String str = this.offlineLyricsFilePath;
        return (str == null || str.isEmpty() || !new File(this.offlineLyricsFilePath).exists()) ? false : true;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasTimeSyncedLyrics() {
        return this.hasTimeSyncedLyrics;
    }

    public boolean hasVideo() {
        return false;
    }

    public int hashCode() {
        String str = this.f46767id;
        return str != null ? str.hashCode() : super.hashCode();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isArtistUploadedContent() {
        return this.isArtistUploadedContent > 0;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isAvailable() {
        return isArtistUploadedContent() || this.offer.available;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isContinuousPlayback() {
        return false;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
        ContentRating contentRating = this.contentRating;
        if (contentRating != null && contentRating.isExplicit()) {
            this.explicit |= this.contentRating.isExplicit();
        }
        return this.explicit;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isLiveRadio() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isOfflineLyricsExpired() {
        return offlineLyricsExpirationDateMillis() <= System.currentTimeMillis();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPinned() {
        return getPinAction() != 0;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
        return this.offer.available;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
        return this.isPlaying;
    }

    public boolean isPlaylistEditorialSpatial() {
        return this.isPlaylistEditorialSpatial;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPopular() {
        return this.popularity >= 0.7f;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isVocalAttenuationAllowed() {
        return false;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long offlineLyricsExpirationDateMillis() {
        return this.offLineLyricsExpirationDateMillis;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public String offlineLyricsFilePath() {
        return this.offlineLyricsFilePath;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void overwriteLibraryDataFrom(BaseContentItem baseContentItem) {
        super.overwriteLibraryDataFrom(baseContentItem);
        if (baseContentItem instanceof BasePlaybackItem) {
            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) baseContentItem;
            setLikeState(basePlaybackItem.getLikeState());
            setCloudId(basePlaybackItem.getCloudId());
            setDownloadLocation(basePlaybackItem.getDownloadLocation());
            setDownloadParams(basePlaybackItem.getDownloadParams());
            setPlaybackEndPointType(basePlaybackItem.getPlaybackEndpointType());
        }
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean requiresSubscriptionForPlayback() {
        return true;
    }

    public void setAssetRootDir(String str) {
        this.assetRootDir = str;
    }

    public void setAvailable(boolean z10) {
        this.offer.available = z10;
    }

    public void setBookmarkPlayPosition(boolean z10) {
        this.bookmarkPlayPosition = z10;
    }

    public void setCloudId(long j10) {
        this.cloudId = j10;
    }

    public void setCloudLibraryUniversalId(String str) {
        this.cloudLibraryUniversalId = str;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionId(String str) {
        this.collectionId = str;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionName(String str) {
        this.collectionName = str;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setContainerId(String str) {
        this.containerId = str;
    }

    public void setContentRating(ContentRating contentRating) {
        this.contentRating = contentRating;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCustomLyrics(String str) {
        this.customLyrics = str;
    }

    public void setDownloadLocation(String str) {
        this.downloadLocation = str;
    }

    public void setDownloadParams(String str) {
        this.downloadParams = str;
    }

    public void setExplicit(boolean z10) {
        this.explicit = z10;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setExplicitContent(boolean z10) {
        this.explicit = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFileSize(long j10) {
        this.fileSize = j10;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasCustomLyrics(boolean z10) {
        this.hasCustomLyrics = z10;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasLyrics(boolean z10) {
        this.hasLyrics = z10;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasTimeSyncedLyrics(boolean z10) {
        this.hasTimeSyncedLyrics = z10;
    }

    public void setIsArtistUploadedContent(long j10) {
        this.isArtistUploadedContent = j10;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setLikeState(int i10) {
        this.likeState = i10;
        notifyPropertyChanged(0);
    }

    public void setOffer(Offer offer) {
        this.offer = offer;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsExpirationDateMillis(long j10) {
        this.offLineLyricsExpirationDateMillis = j10;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsFilePath(String str) {
        this.offlineLyricsFilePath = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setPinAction(int i10) {
        this.pinAction = i10;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlayActivityTrackInfo(Map<?, ?> map) {
        this.playActivityTrackInfo = map;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlaybackDuration(long j10) {
        this.offer.duration = j10;
    }

    public void setPlaybackEndPointType(int i10) {
        this.playbackEndPointType = i10;
    }

    public void setPlaybackEndpointType(int i10) {
        this.playbackEndPointType = i10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPlaying(boolean z10) {
        super.setPlaying(z10);
        this.isPlaying = z10;
        notifyPropertyChanged(C13449BR.isPlaying);
    }

    public void setPlaylistEditorialSpatial(boolean z10) {
        this.isPlaylistEditorialSpatial = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPopularity(float f10) {
        this.popularity = f10;
        notifyPropertyChanged(C13449BR.popular);
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setQueueId(long j10) {
        this.queueId = j10;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setRadioLikeState(int i10) {
        this.radioLikeState = i10;
        notifyPropertyChanged(0);
    }

    public void setReportPlayActivity(boolean z10) {
        this.reportPlayActivity = z10;
    }

    public void setShortUrl(String str) {
        this.shortUrl = str;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setStationProviderName(String str) {
        this.stationProviderName = str;
    }

    public void setSubscriptionStoreId(String str) {
        this.subscriptionStoreId = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(String str) {
        this.name = str;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setTrackNumber(int i10) {
        this.trackNumber = i10;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(String str) {
        this.url = str;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldBookmarkPlayPosition() {
        return this.bookmarkPlayPosition;
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldReportPlayActivity() {
        return this.reportPlayActivity;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void uniteDataFrom(BaseContentItem baseContentItem) {
        super.uniteDataFrom(baseContentItem);
        if (baseContentItem instanceof BasePlaybackItem) {
            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) baseContentItem;
            if (basePlaybackItem.getLikeState() != 0) {
                setLikeState(basePlaybackItem.getLikeState());
            }
            if (basePlaybackItem.getCloudId() != 0) {
                setCloudId(basePlaybackItem.getCloudId());
            }
            if (basePlaybackItem.getDownloadLocation() != null) {
                setDownloadLocation(basePlaybackItem.getDownloadLocation());
            }
            if (basePlaybackItem.getDownloadParams() != null) {
                setDownloadParams(basePlaybackItem.getDownloadParams());
            }
            String str = basePlaybackItem.subscriptionStoreId;
            if (str != null) {
                this.subscriptionStoreId = str;
            }
        }
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsContinuousPlayback(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsLiveRadio(boolean z10) {
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsVocalAttenuationAllowed(boolean z10) {
    }
}
