package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.C4908q;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4889g0;
import com.google.protobuf.InterfaceC4895j0;
import com.google.protobuf.M0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface ContentItemMetadataProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    AudioFormatProtobuf getActiveFormat();

    ContentItemMetadataProtobuf.AudioFormatJustification getActiveFormatJustification();

    AudioFormatProtobufOrBuilder getActiveFormatOrBuilder();

    String getAlbumArtistName();

    AbstractC4890h getAlbumArtistNameBytes();

    String getAlbumName();

    AbstractC4890h getAlbumNameBytes();

    ContentItemMetadataProtobuf.AlbumTrait getAlbumTraits();

    String getAlbumYear();

    AbstractC4890h getAlbumYearBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    AudioFormatProtobuf getAlternativeFormats(int i10);

    int getAlternativeFormatsCount();

    List<AudioFormatProtobuf> getAlternativeFormatsList();

    AudioFormatProtobufOrBuilder getAlternativeFormatsOrBuilder(int i10);

    List<? extends AudioFormatProtobufOrBuilder> getAlternativeFormatsOrBuilderList();

    AbstractC4890h getAppMetricsData();

    boolean getArtworkAvailable();

    int getArtworkDataHeightDeprecated();

    int getArtworkDataWidthDeprecated();

    String getArtworkFileURL();

    AbstractC4890h getArtworkFileURLBytes();

    String getArtworkIdentifier();

    AbstractC4890h getArtworkIdentifierBytes();

    String getArtworkMIMEType();

    AbstractC4890h getArtworkMIMETypeBytes();

    String getArtworkURL();

    AbstractC4890h getArtworkURLBytes();

    AbstractC4890h getArtworkURLTemplatesData();

    String getAssetURLString();

    AbstractC4890h getAssetURLStringBytes();

    AudioRouteProtobuf getAudioRoute();

    AudioRouteProtobufOrBuilder getAudioRouteOrBuilder();

    String getBrandIdentifier();

    AbstractC4890h getBrandIdentifierBytes();

    int getChapterCount();

    String getClassicalWork();

    AbstractC4890h getClassicalWorkBytes();

    String getCollectionIdentifier();

    AbstractC4890h getCollectionIdentifierBytes();

    AbstractC4890h getCollectionInfoData();

    String getComposer();

    AbstractC4890h getComposerBytes();

    String getContentIdentifier();

    AbstractC4890h getContentIdentifierBytes();

    AbstractC4890h getCurrentPlaybackDateData();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    float getDefaultPlaybackRate();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    AbstractC4890h getDeviceSpecificUserInfoData();

    String getDirectorName();

    AbstractC4890h getDirectorNameBytes();

    int getDiscNumber();

    float getDownloadProgress();

    int getDownloadState();

    double getDuration();

    String getDurationStringLocalizationKey();

    AbstractC4890h getDurationStringLocalizationKeyBytes();

    int getEditingStyleFlags();

    double getElapsedTime();

    double getElapsedTimeTimestamp();

    int getEpisodeNumber();

    int getEpisodeType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    ContentItemMetadataProtobuf.AudioFormatTierPreference getFormatTierPreference();

    String getGenre();

    AbstractC4890h getGenreBytes();

    boolean getHasAlternativeFormats();

    long getITunesStoreAlbumArtistIdentifier();

    long getITunesStoreAlbumIdentifier();

    long getITunesStoreArtistIdentifier();

    long getITunesStoreIdentifier();

    long getITunesStoreSubscriptionIdentifier();

    double getInferredTimestamp();

    boolean getInfoAvailable();

    /* synthetic */ String getInitializationErrorString();

    String getInternationalStandardRecordingCode();

    AbstractC4890h getInternationalStandardRecordingCodeBytes();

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

    String getLocalizedContentRating();

    AbstractC4890h getLocalizedContentRatingBytes();

    String getLocalizedDurationString();

    AbstractC4890h getLocalizedDurationStringBytes();

    long getLyricsAdamID();

    boolean getLyricsAvailable();

    String getLyricsURL();

    AbstractC4890h getLyricsURLBytes();

    int getMediaSubType();

    int getMediaType();

    AbstractC4890h getNowPlayingInfoData();

    int getNumberOfSections();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    String getParticipantIdentifier();

    AbstractC4890h getParticipantIdentifierBytes();

    String getParticipantName();

    AbstractC4890h getParticipantNameBytes();

    int getPlayCount();

    float getPlaybackProgress();

    float getPlaybackRate();

    ContentItemMetadataProtobuf.PlaylistTrait getPlaylistTraits();

    int getPlaylistType();

    AudioFormatProtobuf getPreferredFormat();

    AudioFormatProtobufOrBuilder getPreferredFormatOrBuilder();

    String getProfileIdentifier();

    AbstractC4890h getProfileIdentifierBytes();

    AbstractC4890h getPurchaseInfoData();

    long getRadioStationIdentifier();

    String getRadioStationName();

    AbstractC4890h getRadioStationNameBytes();

    String getRadioStationString();

    AbstractC4890h getRadioStationStringBytes();

    int getRadioStationType();

    double getReleaseDate();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    long getReportingAdamID();

    int getSeasonNumber();

    String getSeriesName();

    AbstractC4890h getSeriesNameBytes();

    String getServiceIdentifier();

    AbstractC4890h getServiceIdentifierBytes();

    ContentItemMetadataProtobuf.SongTrait getSongTraits();

    double getStartTime();

    String getSubtitle();

    AbstractC4890h getSubtitleBytes();

    String getTitle();

    AbstractC4890h getTitleBytes();

    int getTotalDiscCount();

    int getTotalTrackCount();

    String getTrackArtistName();

    AbstractC4890h getTrackArtistNameBytes();

    int getTrackNumber();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    AbstractC4890h getUserInfoData();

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
    /* synthetic */ boolean hasField(C4908q.g gVar);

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

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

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
