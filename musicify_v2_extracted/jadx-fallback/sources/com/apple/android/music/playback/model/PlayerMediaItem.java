package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlayerMediaItem extends android.os.Parcelable {
    void addAssetForFlavor(java.lang.String r1, com.apple.android.music.playback.model.MediaItemAsset r2);

    java.lang.String assetsRootDir();

    int containerCollaboratorStatus();

    java.lang.String getAlbumArtistName();

    int getAlbumDiscCount();

    int getAlbumDiscNumber();

    java.lang.String getAlbumSubscriptionStoreId();

    java.lang.String getAlbumTitle();

    int getAlbumTrackCount();

    int getAlbumTrackNumber();

    java.lang.String getArtistName();

    java.lang.String getArtistSubscriptionStoreId();

    int getArtworkBackgroundColor();

    java.lang.String[] getArtworkJoeColors();

    java.lang.String getArtworkUrl();

    java.lang.String getArtworkUrl(int r1, int r2);

    java.lang.String getAssetUrl();

    android.util.Pair<java.lang.String, java.lang.String> getAssetUrlForPreferredFlavor(java.lang.String[] r1);

    java.lang.String getAttribution();

    int getAudioTraits();

    java.lang.String getCloudLibraryUniversalId();

    long getCollectionPersistentId();

    java.lang.String getComposerName();

    java.lang.String getCustomLyrics();

    int getDownloadMediaAssetType();

    java.lang.String getDownloadMediaAssetUrl();

    int getDownloadMediaAssetVariant();

    long getDuration();

    java.util.Map<java.lang.String, java.lang.Object> getEditorialVideos();

    int getExplicitContentRating();

    java.lang.String getGenreName();

    int getLikeState();

    long getPersistentId();

    java.lang.String getPlaybackEndpointParams();

    int getPlaybackEndpointType();

    java.lang.String getPlaybackQueryParams();

    java.lang.String getPlaybackSource();

    java.lang.String getPlaybackStoreId();

    long getPlaylistItemPersistentId();

    java.lang.String getPlaylistSubscriptionStoreId();

    int getRadioLikeState();

    java.lang.String getRadioStationId();

    java.util.Date getReleaseDate();

    long getReportingAdamId();

    com.apple.android.music.model.SocialProfile getSocialProfile();

    java.lang.String getStationProviderName();

    com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType getStreamType();

    java.lang.String getSubscriptionStoreId();

    java.lang.String getTitle();

    int getType();

    java.lang.String getUrl();

    boolean hasCustomLyrics();

    boolean hasDynamicMetadata();

    boolean hasLyricsAvailable();

    default boolean hasOfflineLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    boolean inLibrary();

    boolean isCacheable();

    boolean isDownloadedAsset();

    boolean isExplicitContent();

    boolean isFromCollaborativeContainer();

    boolean isFromContinuousPlayback();

    boolean isLiveRadio();

    boolean isMediaKindVideo();

    boolean isPlayableContent();

    boolean isRadioEpisode();

    boolean isVocalAttenuationAllowed();

    default java.lang.String offlineLyricsFilePath() {
            r0 = this;
            r0 = 0
            return r0
    }

    long reactionCount();

    boolean shouldBookmarkPlayPosition();

    boolean shouldShowComposerAsArtist();
}
