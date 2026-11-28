package com.apple.android.music.playback.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentRating;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.util.HlsDownloadInfo;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.EnumC15503K;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import java.io.File;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryMediaItem implements PlayerMediaItem, Serializable {
    public static final Parcelable.Creator<LibraryMediaItem> CREATOR = new Parcelable.Creator<LibraryMediaItem>() { // from class: com.apple.android.music.playback.model.LibraryMediaItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LibraryMediaItem createFromParcel(Parcel parcel) {
            return new LibraryMediaItem(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LibraryMediaItem[] newArray(int i10) {
            return new LibraryMediaItem[i10];
        }
    };
    public static final String IMAGE_URI_PREFIX = "library:///";
    private String downloadMediaAssetUrl;
    Map<String, Object> editorialVideos;
    private PlaybackItem playbackItem;

    public /* synthetic */ LibraryMediaItem(Parcel parcel, int i10) {
        this(parcel);
    }

    private int placeholderImageId() {
        int contentType = this.playbackItem.getContentType();
        if (contentType == 2) {
            return R.drawable.placeholder_video;
        }
        if (contentType == 4) {
            if (this.playbackItem.isSmart()) {
                return R.drawable.placeholder_smartplaylist;
            }
            return this.playbackItem.isSmartGenius() ? R.drawable.placeholder_playlist_genius : R.drawable.placeholder_emptyplaylist;
        }
        if (contentType == 6) {
            return R.drawable.placeholder_artist;
        }
        if (contentType == 14) {
            return R.drawable.placeholder_video;
        }
        if (contentType != 30) {
            return (contentType == 33 || contentType == 26 || contentType == 27) ? R.drawable.placeholder_video : R.drawable.placeholder_music_default_artwork;
        }
        return R.drawable.placeholder_movie;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public void addAssetForFlavor(String str, MediaItemAsset mediaItemAsset) {
        throw new RuntimeException("Not implemented");
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String assetsRootDir() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int containerCollaboratorStatus() {
        return this.playbackItem.containerCollaboratorStatus();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getAlbumArtistName() {
        return this.playbackItem.getArtistName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumDiscCount() {
        return 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumDiscNumber() {
        return this.playbackItem.getAlbumDiscNumber();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getAlbumSubscriptionStoreId() {
        return this.playbackItem.getCollectionId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getAlbumTitle() {
        return this.playbackItem.getCollectionName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumTrackCount() {
        return 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumTrackNumber() {
        return this.playbackItem.getTrackNumber();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getArtistName() {
        return this.playbackItem.getArtistName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getArtistSubscriptionStoreId() {
        return ((BasePlaybackItem) this.playbackItem).getArtistId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getArtworkBackgroundColor() {
        return C15493F.m19335o(this.playbackItem.getArtworkBGColor());
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String[] getArtworkJoeColors() {
        return this.playbackItem.getArtworkJoeColors();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getArtworkUrl() {
        return getArtworkUrl(EnumC15503K.SMALLEST_WIDTH_TABLET, EnumC15503K.SMALLEST_WIDTH_TABLET);
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getAssetUrl() {
        return getDownloadMediaAssetUrl();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public Pair<String, String> getAssetUrlForPreferredFlavor(String[] strArr) {
        throw new RuntimeException("Not implemented");
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getAttribution() {
        return getComposerName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAudioTraits() {
        PlaybackItem playbackItem = this.playbackItem;
        if (playbackItem instanceof Song) {
            return ((Song) playbackItem).getAudioTraits();
        }
        return 0;
    }

    public long getCloudId() {
        return this.playbackItem.getCloudId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getCloudLibraryUniversalId() {
        return this.playbackItem.getCloudLibraryUniversalId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getCollectionPersistentId() {
        return this.playbackItem.getCollectionPersistentId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getComposerName() {
        PlaybackItem playbackItem = this.playbackItem;
        if (playbackItem instanceof Song) {
            return ((Song) playbackItem).getComposerName();
        }
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getCustomLyrics() {
        return this.playbackItem.customLyrics();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetType() {
        String downloadLocation = this.playbackItem.getDownloadLocation();
        if (downloadLocation == null) {
            return 0;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        File fileM16286b = C12348a.m16286b(AppleMusicApplication.C10541a.m15193a());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase());
        String str = File.separator;
        sb2.append(str);
        sb2.append(this.playbackItem.getId());
        sb2.append(str);
        sb2.append(downloadLocation);
        if (new File(fileM16286b, sb2.toString()).exists()) {
            return 2;
        }
        return new File(fileM16286b, downloadLocation).exists() ? 1 : 0;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getDownloadMediaAssetUrl() {
        String str = this.downloadMediaAssetUrl;
        if (str != null) {
            return str;
        }
        int downloadMediaAssetType = getDownloadMediaAssetType();
        if (downloadMediaAssetType == 0) {
            return null;
        }
        String downloadLocation = this.playbackItem.getDownloadLocation();
        if (downloadLocation != null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            File fileM16286b = C12348a.m16286b(AppleMusicApplication.C10541a.m15193a());
            if (downloadMediaAssetType == 2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase());
                String str2 = File.separator;
                sb2.append(str2);
                sb2.append(this.playbackItem.getId());
                sb2.append(str2);
                sb2.append(downloadLocation);
                this.downloadMediaAssetUrl = Uri.fromFile(new File(fileM16286b, sb2.toString())).toString();
            } else if (downloadMediaAssetType == 1) {
                this.downloadMediaAssetUrl = Uri.fromFile(new File(fileM16286b, downloadLocation)).toString();
            }
        }
        return this.downloadMediaAssetUrl;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetVariant() {
        if (this.playbackItem.getDownloadLocation() == null) {
            return -1;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        HlsDownloadInfo hlsDownloadInfoDeserializing = HlsDownloadInfo.INSTANCE.deserializing(new File(C12348a.m16286b(AppleMusicApplication.C10541a.m15193a()), MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase() + File.separator + this.playbackItem.getId()));
        if (hlsDownloadInfoDeserializing.isValid()) {
            return hlsDownloadInfoDeserializing.getVariantIndex();
        }
        return -1;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getDuration() {
        long playbackDuration = this.playbackItem.getPlaybackDuration();
        if (playbackDuration > 0) {
            return (this.playbackItem.getContentType() == 27 || this.playbackItem.getContentType() == 30) ? playbackDuration : playbackDuration * 1000;
        }
        return -1L;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public Map<String, Object> getEditorialVideos() {
        return this.editorialVideos;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getExplicitContentRating() {
        ContentRating contentRating = ((BasePlaybackItem) this.playbackItem).getContentRating();
        if (contentRating == null || contentRating.getValue() == null) {
            return 0;
        }
        return contentRating.getValue().intValue();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getGenreName() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getLikeState() {
        return this.playbackItem.getLikeState();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPersistentId() {
        return this.playbackItem.getPersistentId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaybackEndpointParams() {
        return this.playbackItem.getDownloadParams();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getPlaybackEndpointType() {
        int playbackEndpointType = this.playbackItem.getPlaybackEndpointType();
        int i10 = 1;
        if (playbackEndpointType != 1) {
            i10 = 2;
            if (playbackEndpointType != 2) {
                i10 = 3;
                if (playbackEndpointType != 3) {
                    return 0;
                }
            }
        }
        return i10;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaybackQueryParams() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaybackSource() {
        if (isDownloadedAsset()) {
            return PlaybackSource.DOWNLOADED;
        }
        String assetUrl = getAssetUrl();
        if (assetUrl != null && assetUrl.startsWith("file:") && isCacheable()) {
            return PlaybackSource.CACHED;
        }
        return isCacheable() ? PlaybackSource.PROGRESSIVE_DOWNLOAD : PlaybackSource.URL_STREAMING;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaybackStoreId() {
        return this.playbackItem.getId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPlaylistItemPersistentId() {
        return this.playbackItem.getPlaylistItemPersistentId();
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
        return this.playbackItem.getRadioStationId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public Date getReleaseDate() {
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getReportingAdamId() {
        return this.playbackItem.getReportingAdamId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public SocialProfile getSocialProfile() {
        if (this.playbackItem.getSocialProfiles() == null) {
            return null;
        }
        Collection<CollectionItemView> socialProfiles = this.playbackItem.getSocialProfiles();
        if (socialProfiles.isEmpty()) {
            return null;
        }
        return (SocialProfile) socialProfiles.iterator().next();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getStationProviderName() {
        return this.playbackItem.getStationProviderName();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public PlayerRadioMediaItem.StreamType getStreamType() {
        return PlayerRadioMediaItem.StreamType.Other;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getSubscriptionStoreId() {
        return this.playbackItem.getSubscriptionStoreId();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getTitle() {
        return (this.playbackItem.getShowWorkAsDisplayName() != 1 || this.playbackItem.getWorkName() == null || this.playbackItem.getMovementName() == null) ? this.playbackItem.getTitle() : this.playbackItem.getWorkName().concat(": ").concat(this.playbackItem.getMovementName());
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getType() {
        int contentType = this.playbackItem.getContentType();
        if (contentType != 1) {
            if (contentType == 2) {
                return 2;
            }
            if (contentType == 14) {
                return 6;
            }
            if (contentType == 27) {
                return 4;
            }
            if (contentType == 30) {
                return 3;
            }
            if (contentType != 36) {
                return contentType != 42 ? 0 : 5;
            }
        }
        return 1;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getUrl() {
        return this.playbackItem.getUrl();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasCustomLyrics() {
        return this.playbackItem.hasCustomLyrics();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasDynamicMetadata() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasLyricsAvailable() {
        return this.playbackItem.hasLyrics();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasOfflineLyrics() {
        return this.playbackItem.hasOfflineLyrics();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean inLibrary() {
        return this.playbackItem.isInLibrary();
    }

    public boolean isAvailable() {
        return this.playbackItem.isAvailable();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isCacheable() {
        int contentType = this.playbackItem.getContentType();
        return contentType == 1 || contentType == 36;
    }

    public boolean isDownloaded() {
        return this.playbackItem.isDownloaded();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isDownloadedAsset() {
        String downloadLocation = this.playbackItem.getDownloadLocation();
        return (downloadLocation == null || downloadLocation.isEmpty()) ? false : true;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isExplicitContent() {
        return this.playbackItem.isExplicit();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromCollaborativeContainer() {
        return this.playbackItem.isFromCollaborativeContainer();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromContinuousPlayback() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isLiveRadio() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isMediaKindVideo() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isPlayableContent() {
        return this.playbackItem.isAvailable();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isRadioEpisode() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isVocalAttenuationAllowed() {
        return this.playbackItem.isVocalAttenuationAllowed();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String offlineLyricsFilePath() {
        return this.playbackItem.offlineLyricsFilePath();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long reactionCount() {
        return this.playbackItem.reactionCount();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean shouldBookmarkPlayPosition() {
        return this.playbackItem.shouldBookmarkPlayPosition();
    }

    public boolean shouldReportPlayActivity() {
        return this.playbackItem.shouldReportPlayActivity();
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean shouldShowComposerAsArtist() {
        PlaybackItem playbackItem = this.playbackItem;
        if (playbackItem instanceof Song) {
            return ((Song) playbackItem).isShowComposer();
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeSerializable(this.playbackItem);
    }

    public LibraryMediaItem(PlaybackItem playbackItem) {
        this.editorialVideos = new HashMap();
        this.downloadMediaAssetUrl = null;
        this.playbackItem = playbackItem;
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public String getArtworkUrl(int i10, int i11) {
        long persistentId;
        int contentType;
        int contentType2 = this.playbackItem.getContentType();
        if (contentType2 == 2 || contentType2 == 27 || contentType2 == 30) {
            persistentId = this.playbackItem.getPersistentId();
            contentType = this.playbackItem.getContentType();
        } else {
            persistentId = this.playbackItem.getCollectionPersistentId();
            contentType = 3;
        }
        if (persistentId == 0) {
            return null;
        }
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority("com.apple.android.music.provider.ArtworkProvider").appendPath("library").appendPath(String.valueOf(contentType)).appendPath(String.valueOf(persistentId)).appendPath(String.valueOf(placeholderImageId()));
        String str = this.playbackItem.getAllArtworkTokens().get(ArtworkVariantType.DEFAULT);
        if (str != null && !str.isEmpty()) {
            builder.appendQueryParameter(MVPDLinkQueryParameters.TOKEN, str);
        }
        long persistentId2 = this.playbackItem.getPersistentId();
        if (persistentId2 != 0 && persistentId2 != persistentId) {
            builder.appendQueryParameter("trackPid", String.valueOf(persistentId2));
        }
        return builder.build().toString();
    }

    private LibraryMediaItem(Parcel parcel) {
        this.editorialVideos = new HashMap();
        this.downloadMediaAssetUrl = null;
        this.playbackItem = (PlaybackItem) parcel.readSerializable();
    }
}
