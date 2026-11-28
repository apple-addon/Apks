package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface ContentItemMetadataProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    AudioFormatProtobuf getActiveFormat();

    ContentItemMetadataProtobuf.AudioFormatJustification getActiveFormatJustification();

    AudioFormatProtobufOrBuilder getActiveFormatOrBuilder();

    String getAlbumArtistName();

    AbstractC17989h getAlbumArtistNameBytes();

    String getAlbumName();

    AbstractC17989h getAlbumNameBytes();

    ContentItemMetadataProtobuf.AlbumTrait getAlbumTraits();

    String getAlbumYear();

    AbstractC17989h getAlbumYearBytes();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    AudioFormatProtobuf getAlternativeFormats(int i10);

    int getAlternativeFormatsCount();

    List<AudioFormatProtobuf> getAlternativeFormatsList();

    AudioFormatProtobufOrBuilder getAlternativeFormatsOrBuilder(int i10);

    List<? extends AudioFormatProtobufOrBuilder> getAlternativeFormatsOrBuilderList();

    AbstractC17989h getAppMetricsData();

    boolean getArtworkAvailable();

    int getArtworkDataHeightDeprecated();

    int getArtworkDataWidthDeprecated();

    String getArtworkFileURL();

    AbstractC17989h getArtworkFileURLBytes();

    String getArtworkIdentifier();

    AbstractC17989h getArtworkIdentifierBytes();

    String getArtworkMIMEType();

    AbstractC17989h getArtworkMIMETypeBytes();

    String getArtworkURL();

    AbstractC17989h getArtworkURLBytes();

    AbstractC17989h getArtworkURLTemplatesData();

    String getAssetURLString();

    AbstractC17989h getAssetURLStringBytes();

    AudioRouteProtobuf getAudioRoute();

    AudioRouteProtobufOrBuilder getAudioRouteOrBuilder();

    String getBrandIdentifier();

    AbstractC17989h getBrandIdentifierBytes();

    int getChapterCount();

    String getClassicalWork();

    AbstractC17989h getClassicalWorkBytes();

    String getCollectionIdentifier();

    AbstractC17989h getCollectionIdentifierBytes();

    AbstractC17989h getCollectionInfoData();

    String getComposer();

    AbstractC17989h getComposerBytes();

    String getContentIdentifier();

    AbstractC17989h getContentIdentifierBytes();

    AbstractC17989h getCurrentPlaybackDateData();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    float getDefaultPlaybackRate();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    AbstractC17989h getDeviceSpecificUserInfoData();

    String getDirectorName();

    AbstractC17989h getDirectorNameBytes();

    int getDiscNumber();

    float getDownloadProgress();

    int getDownloadState();

    double getDuration();

    String getDurationStringLocalizationKey();

    AbstractC17989h getDurationStringLocalizationKeyBytes();

    int getEditingStyleFlags();

    double getElapsedTime();

    double getElapsedTimeTimestamp();

    int getEpisodeNumber();

    int getEpisodeType();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    ContentItemMetadataProtobuf.AudioFormatTierPreference getFormatTierPreference();

    String getGenre();

    AbstractC17989h getGenreBytes();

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

    AbstractC17989h getInternationalStandardRecordingCodeBytes();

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

    AbstractC17989h getLocalizedContentRatingBytes();

    String getLocalizedDurationString();

    AbstractC17989h getLocalizedDurationStringBytes();

    long getLyricsAdamID();

    boolean getLyricsAvailable();

    String getLyricsURL();

    AbstractC17989h getLyricsURLBytes();

    int getMediaSubType();

    int getMediaType();

    AbstractC17989h getNowPlayingInfoData();

    int getNumberOfSections();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    String getParticipantIdentifier();

    AbstractC17989h getParticipantIdentifierBytes();

    String getParticipantName();

    AbstractC17989h getParticipantNameBytes();

    int getPlayCount();

    float getPlaybackProgress();

    float getPlaybackRate();

    ContentItemMetadataProtobuf.PlaylistTrait getPlaylistTraits();

    int getPlaylistType();

    AudioFormatProtobuf getPreferredFormat();

    AudioFormatProtobufOrBuilder getPreferredFormatOrBuilder();

    String getProfileIdentifier();

    AbstractC17989h getProfileIdentifierBytes();

    AbstractC17989h getPurchaseInfoData();

    long getRadioStationIdentifier();

    String getRadioStationName();

    AbstractC17989h getRadioStationNameBytes();

    String getRadioStationString();

    AbstractC17989h getRadioStationStringBytes();

    int getRadioStationType();

    double getReleaseDate();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    long getReportingAdamID();

    int getSeasonNumber();

    String getSeriesName();

    AbstractC17989h getSeriesNameBytes();

    String getServiceIdentifier();

    AbstractC17989h getServiceIdentifierBytes();

    ContentItemMetadataProtobuf.SongTrait getSongTraits();

    double getStartTime();

    String getSubtitle();

    AbstractC17989h getSubtitleBytes();

    String getTitle();

    AbstractC17989h getTitleBytes();

    int getTotalDiscCount();

    int getTotalTrackCount();

    String getTrackArtistName();

    AbstractC17989h getTrackArtistNameBytes();

    int getTrackNumber();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    AbstractC17989h getUserInfoData();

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

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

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

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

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

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
