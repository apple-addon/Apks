package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface ContentItemMetadataProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    com.apple.android.music.remoteclient.generated.AudioFormatProtobuf getActiveFormat();

    com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.AudioFormatJustification getActiveFormatJustification();

    com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder getActiveFormatOrBuilder();

    java.lang.String getAlbumArtistName();

    com.google.protobuf.AbstractC4890h getAlbumArtistNameBytes();

    java.lang.String getAlbumName();

    com.google.protobuf.AbstractC4890h getAlbumNameBytes();

    com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.AlbumTrait getAlbumTraits();

    java.lang.String getAlbumYear();

    com.google.protobuf.AbstractC4890h getAlbumYearBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    com.apple.android.music.remoteclient.generated.AudioFormatProtobuf getAlternativeFormats(int r1);

    int getAlternativeFormatsCount();

    java.util.List<com.apple.android.music.remoteclient.generated.AudioFormatProtobuf> getAlternativeFormatsList();

    com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder getAlternativeFormatsOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder> getAlternativeFormatsOrBuilderList();

    com.google.protobuf.AbstractC4890h getAppMetricsData();

    boolean getArtworkAvailable();

    int getArtworkDataHeightDeprecated();

    int getArtworkDataWidthDeprecated();

    java.lang.String getArtworkFileURL();

    com.google.protobuf.AbstractC4890h getArtworkFileURLBytes();

    java.lang.String getArtworkIdentifier();

    com.google.protobuf.AbstractC4890h getArtworkIdentifierBytes();

    java.lang.String getArtworkMIMEType();

    com.google.protobuf.AbstractC4890h getArtworkMIMETypeBytes();

    java.lang.String getArtworkURL();

    com.google.protobuf.AbstractC4890h getArtworkURLBytes();

    com.google.protobuf.AbstractC4890h getArtworkURLTemplatesData();

    java.lang.String getAssetURLString();

    com.google.protobuf.AbstractC4890h getAssetURLStringBytes();

    com.apple.android.music.remoteclient.generated.AudioRouteProtobuf getAudioRoute();

    com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder getAudioRouteOrBuilder();

    java.lang.String getBrandIdentifier();

    com.google.protobuf.AbstractC4890h getBrandIdentifierBytes();

    int getChapterCount();

    java.lang.String getClassicalWork();

    com.google.protobuf.AbstractC4890h getClassicalWorkBytes();

    java.lang.String getCollectionIdentifier();

    com.google.protobuf.AbstractC4890h getCollectionIdentifierBytes();

    com.google.protobuf.AbstractC4890h getCollectionInfoData();

    java.lang.String getComposer();

    com.google.protobuf.AbstractC4890h getComposerBytes();

    java.lang.String getContentIdentifier();

    com.google.protobuf.AbstractC4890h getContentIdentifierBytes();

    com.google.protobuf.AbstractC4890h getCurrentPlaybackDateData();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    float getDefaultPlaybackRate();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    com.google.protobuf.AbstractC4890h getDeviceSpecificUserInfoData();

    java.lang.String getDirectorName();

    com.google.protobuf.AbstractC4890h getDirectorNameBytes();

    int getDiscNumber();

    float getDownloadProgress();

    int getDownloadState();

    double getDuration();

    java.lang.String getDurationStringLocalizationKey();

    com.google.protobuf.AbstractC4890h getDurationStringLocalizationKeyBytes();

    int getEditingStyleFlags();

    double getElapsedTime();

    double getElapsedTimeTimestamp();

    int getEpisodeNumber();

    int getEpisodeType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.AudioFormatTierPreference getFormatTierPreference();

    java.lang.String getGenre();

    com.google.protobuf.AbstractC4890h getGenreBytes();

    boolean getHasAlternativeFormats();

    long getITunesStoreAlbumArtistIdentifier();

    long getITunesStoreAlbumIdentifier();

    long getITunesStoreArtistIdentifier();

    long getITunesStoreIdentifier();

    long getITunesStoreSubscriptionIdentifier();

    double getInferredTimestamp();

    boolean getInfoAvailable();

    /* synthetic */ java.lang.String getInitializationErrorString();

    java.lang.String getInternationalStandardRecordingCode();

    com.google.protobuf.AbstractC4890h getInternationalStandardRecordingCodeBytes();

    boolean getIsAdvertisement();

    boolean getIsAlwaysLive();

    boolean getIsContainer();

    boolean getIsCurrentlyPlaying();

    boolean getIsExplicitItem();

    boolean getIsInWishList();

    boolean getIsLiked();

    boolean getIsLoading();

    boolean getIsPlayable();

    boolean getIsResolvableParticipant();

    boolean getIsSharable();

    boolean getIsSteerable();

    boolean getIsStreamingContent();

    boolean getLanguageOptionsAvailable();

    long getLegacyUniqueIdentifier();

    java.lang.String getLocalizedContentRating();

    com.google.protobuf.AbstractC4890h getLocalizedContentRatingBytes();

    java.lang.String getLocalizedDurationString();

    com.google.protobuf.AbstractC4890h getLocalizedDurationStringBytes();

    long getLyricsAdamID();

    boolean getLyricsAvailable();

    java.lang.String getLyricsURL();

    com.google.protobuf.AbstractC4890h getLyricsURLBytes();

    int getMediaSubType();

    int getMediaType();

    com.google.protobuf.AbstractC4890h getNowPlayingInfoData();

    int getNumberOfSections();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    java.lang.String getParticipantIdentifier();

    com.google.protobuf.AbstractC4890h getParticipantIdentifierBytes();

    java.lang.String getParticipantName();

    com.google.protobuf.AbstractC4890h getParticipantNameBytes();

    int getPlayCount();

    float getPlaybackProgress();

    float getPlaybackRate();

    com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.PlaylistTrait getPlaylistTraits();

    int getPlaylistType();

    com.apple.android.music.remoteclient.generated.AudioFormatProtobuf getPreferredFormat();

    com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder getPreferredFormatOrBuilder();

    java.lang.String getProfileIdentifier();

    com.google.protobuf.AbstractC4890h getProfileIdentifierBytes();

    com.google.protobuf.AbstractC4890h getPurchaseInfoData();

    long getRadioStationIdentifier();

    java.lang.String getRadioStationName();

    com.google.protobuf.AbstractC4890h getRadioStationNameBytes();

    java.lang.String getRadioStationString();

    com.google.protobuf.AbstractC4890h getRadioStationStringBytes();

    int getRadioStationType();

    double getReleaseDate();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    long getReportingAdamID();

    int getSeasonNumber();

    java.lang.String getSeriesName();

    com.google.protobuf.AbstractC4890h getSeriesNameBytes();

    java.lang.String getServiceIdentifier();

    com.google.protobuf.AbstractC4890h getServiceIdentifierBytes();

    com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.SongTrait getSongTraits();

    double getStartTime();

    java.lang.String getSubtitle();

    com.google.protobuf.AbstractC4890h getSubtitleBytes();

    java.lang.String getTitle();

    com.google.protobuf.AbstractC4890h getTitleBytes();

    int getTotalDiscCount();

    int getTotalTrackCount();

    java.lang.String getTrackArtistName();

    com.google.protobuf.AbstractC4890h getTrackArtistNameBytes();

    int getTrackNumber();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    com.google.protobuf.AbstractC4890h getUserInfoData();

    boolean hasActiveFormat();

    boolean hasActiveFormatJustification();

    boolean hasAlbumArtistName();

    boolean hasAlbumName();

    boolean hasAlbumTraits();

    boolean hasAlbumYear();

    boolean hasAppMetricsData();

    boolean hasArtworkAvailable();

    boolean hasArtworkDataHeightDeprecated();

    boolean hasArtworkDataWidthDeprecated();

    boolean hasArtworkFileURL();

    boolean hasArtworkIdentifier();

    boolean hasArtworkMIMEType();

    boolean hasArtworkURL();

    boolean hasArtworkURLTemplatesData();

    boolean hasAssetURLString();

    boolean hasAudioRoute();

    boolean hasBrandIdentifier();

    boolean hasChapterCount();

    boolean hasClassicalWork();

    boolean hasCollectionIdentifier();

    boolean hasCollectionInfoData();

    boolean hasComposer();

    boolean hasContentIdentifier();

    boolean hasCurrentPlaybackDateData();

    boolean hasDefaultPlaybackRate();

    boolean hasDeviceSpecificUserInfoData();

    boolean hasDirectorName();

    boolean hasDiscNumber();

    boolean hasDownloadProgress();

    boolean hasDownloadState();

    boolean hasDuration();

    boolean hasDurationStringLocalizationKey();

    boolean hasEditingStyleFlags();

    boolean hasElapsedTime();

    boolean hasElapsedTimeTimestamp();

    boolean hasEpisodeNumber();

    boolean hasEpisodeType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasFormatTierPreference();

    boolean hasGenre();

    boolean hasHasAlternativeFormats();

    boolean hasITunesStoreAlbumArtistIdentifier();

    boolean hasITunesStoreAlbumIdentifier();

    boolean hasITunesStoreArtistIdentifier();

    boolean hasITunesStoreIdentifier();

    boolean hasITunesStoreSubscriptionIdentifier();

    boolean hasInferredTimestamp();

    boolean hasInfoAvailable();

    boolean hasInternationalStandardRecordingCode();

    boolean hasIsAdvertisement();

    boolean hasIsAlwaysLive();

    boolean hasIsContainer();

    boolean hasIsCurrentlyPlaying();

    boolean hasIsExplicitItem();

    boolean hasIsInWishList();

    boolean hasIsLiked();

    boolean hasIsLoading();

    boolean hasIsPlayable();

    boolean hasIsResolvableParticipant();

    boolean hasIsSharable();

    boolean hasIsSteerable();

    boolean hasIsStreamingContent();

    boolean hasLanguageOptionsAvailable();

    boolean hasLegacyUniqueIdentifier();

    boolean hasLocalizedContentRating();

    boolean hasLocalizedDurationString();

    boolean hasLyricsAdamID();

    boolean hasLyricsAvailable();

    boolean hasLyricsURL();

    boolean hasMediaSubType();

    boolean hasMediaType();

    boolean hasNowPlayingInfoData();

    boolean hasNumberOfSections();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasParticipantIdentifier();

    boolean hasParticipantName();

    boolean hasPlayCount();

    boolean hasPlaybackProgress();

    boolean hasPlaybackRate();

    boolean hasPlaylistTraits();

    boolean hasPlaylistType();

    boolean hasPreferredFormat();

    boolean hasProfileIdentifier();

    boolean hasPurchaseInfoData();

    boolean hasRadioStationIdentifier();

    boolean hasRadioStationName();

    boolean hasRadioStationString();

    boolean hasRadioStationType();

    boolean hasReleaseDate();

    boolean hasReportingAdamID();

    boolean hasSeasonNumber();

    boolean hasSeriesName();

    boolean hasServiceIdentifier();

    boolean hasSongTraits();

    boolean hasStartTime();

    boolean hasSubtitle();

    boolean hasTitle();

    boolean hasTotalDiscCount();

    boolean hasTotalTrackCount();

    boolean hasTrackArtistName();

    boolean hasTrackNumber();

    boolean hasUserInfoData();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
