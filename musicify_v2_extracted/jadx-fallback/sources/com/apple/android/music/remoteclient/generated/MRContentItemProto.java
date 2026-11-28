package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRContentItemProto {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_AudioFormatProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_AudioFormatProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_AudioRouteProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_AudioRouteProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_ContentItemMetadataProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_ContentItemMetadataProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_ContentItemProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_ContentItemProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_LanguageOptionGroupProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_LanguageOptionGroupProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_LanguageOptionProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_LanguageOptionProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_LyricsEventProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_LyricsEventProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_LyricsItemProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_LyricsItemProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_LyricsTokenProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_LyricsTokenProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SendLyricsEventMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SendLyricsEventMessageProtobuf_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n\u0013MRContentItem.proto\u001a\u0016MRNowPlayingInfo.proto\u001a\u000fMRArtwork.proto\"®\u0005\n\u0013ContentItemProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012.\n\bmetadata\u0018\u0002 \u0001(\u000b2\u001c.ContentItemMetadataProtobuf\u0012\u0013\n\u000bartworkData\u0018\u0003 \u0001(\f\u0012\f\n\u0004info\u0018\u0004 \u0001(\t\u0012>\n\u0018availableLanguageOptions\u0018\u0005 \u0003(\u000b2\u001c.LanguageOptionGroupProtobuf\u00127\n\u0016currentLanguageOptions\u0018\u0006 \u0003(\u000b2\u0017.LanguageOptionProtobuf\u0012#\n\u0006lyrics\u0018\u0007 \u0001(\u000b2\u0013.LyricsItemProtobuf\u0012&\n\bsections\u0018\b \u0003(\u000b2\u0014.ContentItemProtobuf\u0012\u0018\n\u0010parentIdentifier\u0018\t \u0001(\t\u0012\u001a\n\u0012ancestorIdentifier\u0018\n \u0001(\t\u0012\u0017\n\u000fqueueIdentifier\u0018\u000b \u0001(\t\u0012\u0019\n\u0011requestIdentifier\u0018\f \u0001(\t\u0012\u0018\n\u0010artworkDataWidth\u0018\r \u0001(\u0005\u0012\u0019\n\u0011artworkDataHeight\u0018\u000e \u0001(\u0005\u0012'\n\u001fassociatedParticipantIdentifier\u0018\u000f \u0001(\t\u0012\u001f\n\u0017availableArtworkFormats\u0018\u0010 \u0003(\t\u0012%\n\u001davailableRemoteArtworkFormats\u0018\u0011 \u0003(\t\u0012*\n\fdataArtworks\u0018\u0012 \u0003(\u000b2\u0014.DataArtworkProtobuf\u0012.\n\u000eremoteArtworks\u0018\u0013 \u0003(\u000b2\u0016.RemoteArtworkProtobuf\"\u0095\u001e\n\u001bContentItemMetadataProtobuf\u0012\r\n\u0005title\u0018\u0001 \u0001(\t\u0012\u0010\n\bsubtitle\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bisContainer\u0018\u0003 \u0001(\b\u0012\u0012\n\nisPlayable\u0018\u0004 \u0001(\b\u0012\u0018\n\u0010playbackProgress\u0018\u0005 \u0001(\u0002\u0012\u0011\n\talbumName\u0018\u0006 \u0001(\t\u0012\u0017\n\u000ftrackArtistName\u0018\u0007 \u0001(\t\u0012\u0017\n\u000falbumArtistName\u0018\b \u0001(\t\u0012\u0014\n\fdirectorName\u0018\t \u0001(\t\u0012\u0014\n\fseasonNumber\u0018\n \u0001(\u0005\u0012\u0015\n\repisodeNumber\u0018\u000b \u0001(\u0005\u0012\u0013\n\u000breleaseDate\u0018\f \u0001(\u0001\u0012\u0011\n\tplayCount\u0018\r \u0001(\u0005\u0012\u0010\n\bduration\u0018\u000e \u0001(\u0001\u0012\u001e\n\u0016localizedContentRating\u0018\u000f \u0001(\t\u0012\u0016\n\u000eisExplicitItem\u0018\u0010 \u0001(\b\u0012\u0014\n\fplaylistType\u0018\u0011 \u0001(\u0005\u0012\u0018\n\u0010radioStationType\u0018\u0012 \u0001(\u0005\u0012\u0018\n\u0010artworkAvailable\u0018\u0013 \u0001(\b\u0012\u0015\n\rinfoAvailable\u0018\u0015 \u0001(\b\u0012 \n\u0018languageOptionsAvailable\u0018\u0016 \u0001(\b\u0012\u0018\n\u0010numberOfSections\u0018\u0017 \u0001(\u0005\u0012\u0017\n\u000flyricsAvailable\u0018\u0018 \u0001(\b\u0012\u0019\n\u0011editingStyleFlags\u0018\u0019 \u0001(\u0005\u0012\u001a\n\u0012isStreamingContent\u0018\u001a \u0001(\b\u0012\u001a\n\u0012isCurrentlyPlaying\u0018\u001b \u0001(\b\u0012\u001c\n\u0014collectionIdentifier\u0018\u001c \u0001(\t\u0012\u0019\n\u0011profileIdentifier\u0018\u001d \u0001(\t\u0012\u0011\n\tstartTime\u0018\u001e \u0001(\u0001\u0012\u0017\n\u000fartworkMIMEType\u0018\u001f \u0001(\t\u0012\u0016\n\u000eassetURLString\u0018  \u0001(\t\u0012\u0010\n\bcomposer\u0018! \u0001(\t\u0012\u0012\n\ndiscNumber\u0018\" \u0001(\u0005\u0012\u0013\n\u000belapsedTime\u0018# \u0001(\u0001\u0012\r\n\u0005genre\u0018$ \u0001(\t\u0012\u0014\n\fisAlwaysLive\u0018% \u0001(\b\u0012\u0014\n\fplaybackRate\u0018' \u0001(\u0002\u0012\u0014\n\fchapterCount\u0018( \u0001(\u0005\u0012\u0016\n\u000etotalDiscCount\u0018) \u0001(\u0005\u0012\u0017\n\u000ftotalTrackCount\u0018* \u0001(\u0005\u0012\u0013\n\u000btrackNumber\u0018+ \u0001(\u0005\u0012\u0019\n\u0011contentIdentifier\u0018, \u0001(\t\u0012\u0012\n\nisSharable\u0018. \u0001(\b\u0012\u000f\n\u0007isLiked\u00180 \u0001(\b\u0012\u0014\n\fisInWishList\u00181 \u0001(\b\u0012\u001e\n\u0016radioStationIdentifier\u00182 \u0001(\u0003\u0012\u0018\n\u0010radioStationName\u00184 \u0001(\t\u0012\u001a\n\u0012radioStationString\u00185 \u0001(\t\u0012\u001d\n\u0015iTunesStoreIdentifier\u00186 \u0001(\u0003\u0012)\n!iTunesStoreSubscriptionIdentifier\u00187 \u0001(\u0003\u0012#\n\u001biTunesStoreArtistIdentifier\u00188 \u0001(\u0003\u0012\"\n\u001aiTunesStoreAlbumIdentifier\u00189 \u0001(\u0003\u0012\u0018\n\u0010purchaseInfoData\u0018: \u0001(\f\u0012\u001b\n\u0013defaultPlaybackRate\u0018; \u0001(\u0002\u0012\u0015\n\rdownloadState\u0018< \u0001(\u0005\u0012\u0018\n\u0010downloadProgress\u0018= \u0001(\u0002\u0012\u0016\n\u000eappMetricsData\u0018> \u0001(\f\u0012\u0012\n\nseriesName\u0018? \u0001(\t\u0012\u0011\n\tmediaType\u0018@ \u0001(\u0005\u0012\u0014\n\fmediaSubType\u0018A \u0001(\u0005\u0012\u001a\n\u0012nowPlayingInfoData\u0018C \u0001(\f\u0012\u0014\n\fuserInfoData\u0018D \u0001(\f\u0012\u0013\n\u000bisSteerable\u0018E \u0001(\b\u0012\u0012\n\nartworkURL\u0018F \u0001(\t\u0012\u0011\n\tlyricsURL\u0018G \u0001(\t\u0012\"\n\u001adeviceSpecificUserInfoData\u0018H \u0001(\f\u0012\u001a\n\u0012collectionInfoData\u0018I \u0001(\f\u0012\u001c\n\u0014elapsedTimeTimestamp\u0018J \u0001(\u0001\u0012\u0019\n\u0011inferredTimestamp\u0018K \u0001(\u0001\u0012\u0019\n\u0011serviceIdentifier\u0018L \u0001(\t\u0012\"\n\u001aartworkDataWidthDeprecated\u0018M \u0001(\u0005\u0012#\n\u001bartworkDataHeightDeprecated\u0018N \u0001(\u0005\u0012\u001f\n\u0017currentPlaybackDateData\u0018O \u0001(\f\u0012\u0019\n\u0011artworkIdentifier\u0018P \u0001(\t\u0012\u0011\n\tisLoading\u0018Q \u0001(\b\u0012\u001f\n\u0017artworkURLTemplatesData\u0018R \u0001(\f\u0012\u001e\n\u0016legacyUniqueIdentifier\u0018S \u0001(\u0003\u0012\u0013\n\u000bepisodeType\u0018T \u0001(\u0005\u0012\u0016\n\u000eartworkFileURL\u0018U \u0001(\t\u0012\u0017\n\u000fbrandIdentifier\u0018V \u0001(\t\u0012\u001f\n\u0017localizedDurationString\u0018W \u0001(\t\u0012\u0011\n\talbumYear\u0018X \u0001(\t\u0012:\n\nsongTraits\u0018Y \u0001(\u000e2&.ContentItemMetadataProtobuf.SongTrait\u0012<\n\u000balbumTraits\u0018Z \u0001(\u000e2'.ContentItemMetadataProtobuf.AlbumTrait\u0012B\n\u000eplaylistTraits\u0018[ \u0001(\u000e2*.ContentItemMetadataProtobuf.PlaylistTrait\u0012-\n\u000fpreferredFormat\u0018\\ \u0001(\u000b2\u0014.AudioFormatProtobuf\u0012*\n\factiveFormat\u0018] \u0001(\u000b2\u0014.AudioFormatProtobuf\u0012X\n\u0019activeFormatJustification\u0018^ \u0001(\u000e25.ContentItemMetadataProtobuf.AudioFormatJustification\u0012T\n\u0014formatTierPreference\u0018_ \u0001(\u000e26.ContentItemMetadataProtobuf.AudioFormatTierPreference\u0012'\n\naudioRoute\u0018` \u0001(\u000b2\u0013.AudioRouteProtobuf\u00120\n\u0012alternativeFormats\u0018a \u0003(\u000b2\u0014.AudioFormatProtobuf\u0012\u0017\n\u000fisAdvertisement\u0018b \u0001(\b\u0012\u001d\n\u0015hasAlternativeFormats\u0018c \u0001(\b\u0012\u0017\n\u000fparticipantName\u0018d \u0001(\t\u0012\u001d\n\u0015participantIdentifier\u0018e \u0001(\t\u0012\u0015\n\rclassicalWork\u0018f \u0001(\t\u0012\u0017\n\u000freportingAdamID\u0018g \u0001(\u0003\u0012\u0014\n\flyricsAdamID\u0018h \u0001(\u0003\u0012(\n iTunesStoreAlbumArtistIdentifier\u0018i \u0001(\u0003\u0012%\n\u001ddurationStringLocalizationKey\u0018j \u0001(\t\u0012\u001f\n\u0017isResolvableParticipant\u0018k \u0001(\b\u0012*\n\"internationalStandardRecordingCode\u0018l \u0001(\t\"Ã\u0001\n\tSongTrait\u0012\u0012\n\u000eSongTrait_None\u0010\u0000\u0012 \n\u001cSongTrait_AppleDigitalMaster\u0010\u0001\u0012\u0016\n\u0012SongTrait_Loseless\u0010\u0002\u0012$\n SongTrait_HighResolutionLossless\u0010\u0004\u0012\u0015\n\u0011SongTrait_Spatial\u0010\b\u0012\u0013\n\u000fSongTrait_Atmos\u0010\u0010\u0012\u0016\n\u0012SongTrait_Surround\u0010 \"Ë\u0001\n\nAlbumTrait\u0012\u0013\n\u000fAlbumTrait_None\u0010\u0000\u0012!\n\u001dAlbumTrait_AppleDigitalMaster\u0010\u0001\u0012\u0017\n\u0013AlbumTrait_Loseless\u0010\u0002\u0012%\n!AlbumTrait_HighResolutionLossless\u0010\u0004\u0012\u0016\n\u0012AlbumTrait_Spatial\u0010\b\u0012\u0014\n\u0010AlbumTrait_Atmos\u0010\u0010\u0012\u0017\n\u0013AlbumTrait_Surround\u0010 \"\u0090\u0001\n\rPlaylistTrait\u0012\u0016\n\u0012PlaylistTrait_None\u0010\u0000\u0012\u0019\n\u0015PlaylistTrait_Spatial\u0010\b\u0012\u0017\n\u0013PlaylistTrait_Atmos\u0010\u0010\u0012\u001a\n\u0016PlaylistTrait_Surround\u0010 \u0012\u0017\n\u0012PlaylistTrait_Sing\u0010\u0080\u0002\"Ë\u0001\n\u0018AudioFormatJustification\u0012$\n AudioFormatJustification_Unknown\u0010\u0000\u0012\u000f\n\u000bUnavailable\u0010\u0001\u0012\u0012\n\u000eUserPreference\u0010d\u0012\u0010\n\fUserDownload\u0010e\u0012\u0016\n\u0011RouteIncompatible\u0010ô\u0003\u0012\u001e\n\u0019RouteUnknownCompatibility\u0010õ\u0003\u0012\u001a\n\u0015BandwidthInsufficient\u0010è\u0007\"\u0081\u0001\n\u0019AudioFormatTierPreference\u0012\u0016\n\u0012LowBandwidthStereo\u0010\u0001\u0012\u0015\n\u0011HighQualityStereo\u0010\u0002\u0012\f\n\bLossless\u0010\u0004\u0012\u001a\n\u0016HighResolutionLossless\u0010\b\u0012\u000b\n\u0007Spatial\u0010\u0010\";\n\u0013LyricsTokenProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\u0010\n\buserData\u0018\u0002 \u0001(\f\"_\n\u0012LyricsItemProtobuf\u0012\u000e\n\u0006lyrics\u0018\u0001 \u0001(\t\u0012\u0014\n\fuserProvided\u0018\u0002 \u0001(\b\u0012#\n\u0005token\u0018\u0003 \u0001(\u000b2\u0014.LyricsTokenProtobuf\"^\n\u0013LyricsEventProtobuf\u0012\u0011\n\tstartTime\u0018\u0001 \u0001(\u0001\u0012\u000f\n\u0007endTime\u0018\u0002 \u0001(\u0001\u0012#\n\u0005token\u0018\u0003 \u0001(\u000b2\u0014.LyricsTokenProtobuf\"E\n\u001eSendLyricsEventMessageProtobuf\u0012#\n\u0005event\u0018\u0001 \u0001(\u000b2\u0014.LyricsEventProtobuf\"}\n\u0016LanguageOptionProtobuf\u0012\f\n\u0004type\u0018\u0001 \u0001(\u0005\u0012\u0013\n\u000blanguageTag\u0018\u0002 \u0001(\t\u0012\u0017\n\u000fcharacteristics\u0018\u0003 \u0003(\t\u0012\u0013\n\u000bdisplayName\u0018\u0004 \u0001(\t\u0012\u0012\n\nidentifier\u0018\u0005 \u0001(\t\"¤\u0001\n\u001bLanguageOptionGroupProtobuf\u0012\u001b\n\u0013allowEmptySelection\u0018\u0001 \u0001(\b\u00126\n\u0015defaultLanguageOption\u0018\u0002 \u0001(\u000b2\u0017.LanguageOptionProtobuf\u00120\n\u000flanguageOptions\u0018\u0003 \u0003(\u000b2\u0017.LanguageOptionProtobuf\"Ú\u0004\n\u0013AudioFormatProtobuf\u00122\n\u0004tier\u0018\u0001 \u0001(\u000e2$.AudioFormatProtobuf.AudioFormatTier\u0012\u000f\n\u0007bitrate\u0018\u0002 \u0001(\u0003\u0012\u0012\n\nsampleRate\u0018\u0003 \u0001(\u0003\u0012\u0010\n\bbitDepth\u0018\u0004 \u0001(\u0003\u0012\r\n\u0005codec\u0018\u0005 \u0001(\r\u0012\u0013\n\u000bspatialized\u0018\u0006 \u0001(\b\u0012\u0014\n\fmultiChannel\u0018\u0007 \u0001(\b\u0012\u0015\n\rchannelLayout\u0018\b \u0001(\r\u0012%\n\u001daudioChannelLayoutDescription\u0018\t \u0001(\t\u0012\u000f\n\u0007groupID\u0018\n \u0001(\t\u0012\u0017\n\u000fstableVariantID\u0018\u000b \u0001(\t\u0012D\n\rrenderingMode\u0018\f \u0001(\u000e2-.AudioFormatProtobuf.AudioFormatRenderingMode\"w\n\u000fAudioFormatTier\u0012\u0016\n\u0012LowBandwidthStereo\u0010\u0000\u0012\u0015\n\u0011HighQualityStereo\u0010\u0001\u0012\f\n\bLossless\u0010\u0002\u0012\u001a\n\u0016HighResolutionLossless\u0010\u0003\u0012\u000b\n\u0007Spatial\u0010\u0004\"w\n\u0018AudioFormatRenderingMode\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u000e\n\nMonoStereo\u0010\u0001\u0012\f\n\bSurround\u0010\u0002\u0012\u0010\n\fSpatialAudio\u0010\u0003\u0012\u000e\n\nDolbyAudio\u0010\u0004\u0012\u000e\n\nDolbyAtmos\u0010\u0005\"Û\u0003\n\u0012AudioRouteProtobuf\u00120\n\u0004type\u0018\u0001 \u0001(\u000e2\".AudioRouteProtobuf.AudioRouteType\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\u001e\n\u0016supportsSpatialization\u0018\u0003 \u0001(\b\u0012\u001d\n\u0015spatializationEnabled\u0018\u0004 \u0001(\b\"Å\u0002\n\u000eAudioRouteType\u0012\u001a\n\u0016AudioRouteType_Unknown\u0010\u0000\u0012 \n\u001cAudioRouteType_DeviceSpeaker\u0010\u0001\u0012\u001a\n\u0016AudioRouteType_LineOut\u0010\u0002\u0012\u001d\n\u0019AudioRouteType_Headphones\u0010\u0003\u0012&\n\"AudioRouteType_BluetoothHeadphones\u0010\u0004\u0012#\n\u001fAudioRouteType_BluetoothSpeaker\u0010\u0005\u0012\u001b\n\u0017AudioRouteType_USBAudio\u0010\u0006\u0012\u001b\n\u0017AudioRouteType_CarAudio\u0010\u0007\u0012\u0017\n\u0013AudioRouteType_HDMI\u0010\b\u0012\u001a\n\u0016AudioRouteType_AirPlay\u0010\tBF\n.com.apple.android.music.remoteclient.generatedB\u0012MRContentItemProtoP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.google.protobuf.q$h r1 = com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.getDescriptor()
            com.google.protobuf.q$h r2 = com.apple.android.music.remoteclient.generated.MRArtworkProto.getDescriptor()
            com.google.protobuf.q$h[] r1 = new com.google.protobuf.C4908q.h[]{r1, r2}
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r1)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r19 = "DataArtworks"
            java.lang.String r20 = "RemoteArtworks"
            java.lang.String r2 = "Identifier"
            java.lang.String r3 = "Metadata"
            java.lang.String r4 = "ArtworkData"
            java.lang.String r5 = "Info"
            java.lang.String r6 = "AvailableLanguageOptions"
            java.lang.String r7 = "CurrentLanguageOptions"
            java.lang.String r8 = "Lyrics"
            java.lang.String r9 = "Sections"
            java.lang.String r10 = "ParentIdentifier"
            java.lang.String r11 = "AncestorIdentifier"
            java.lang.String r12 = "QueueIdentifier"
            java.lang.String r13 = "RequestIdentifier"
            java.lang.String r14 = "ArtworkDataWidth"
            java.lang.String r15 = "ArtworkDataHeight"
            java.lang.String r16 = "AssociatedParticipantIdentifier"
            java.lang.String r17 = "AvailableArtworkFormats"
            java.lang.String r18 = "AvailableRemoteArtworkFormats"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemMetadataProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r102 = "IsResolvableParticipant"
            java.lang.String r103 = "InternationalStandardRecordingCode"
            java.lang.String r2 = "Title"
            java.lang.String r3 = "Subtitle"
            java.lang.String r4 = "IsContainer"
            java.lang.String r5 = "IsPlayable"
            java.lang.String r6 = "PlaybackProgress"
            java.lang.String r7 = "AlbumName"
            java.lang.String r8 = "TrackArtistName"
            java.lang.String r9 = "AlbumArtistName"
            java.lang.String r10 = "DirectorName"
            java.lang.String r11 = "SeasonNumber"
            java.lang.String r12 = "EpisodeNumber"
            java.lang.String r13 = "ReleaseDate"
            java.lang.String r14 = "PlayCount"
            java.lang.String r15 = "Duration"
            java.lang.String r16 = "LocalizedContentRating"
            java.lang.String r17 = "IsExplicitItem"
            java.lang.String r18 = "PlaylistType"
            java.lang.String r19 = "RadioStationType"
            java.lang.String r20 = "ArtworkAvailable"
            java.lang.String r21 = "InfoAvailable"
            java.lang.String r22 = "LanguageOptionsAvailable"
            java.lang.String r23 = "NumberOfSections"
            java.lang.String r24 = "LyricsAvailable"
            java.lang.String r25 = "EditingStyleFlags"
            java.lang.String r26 = "IsStreamingContent"
            java.lang.String r27 = "IsCurrentlyPlaying"
            java.lang.String r28 = "CollectionIdentifier"
            java.lang.String r29 = "ProfileIdentifier"
            java.lang.String r30 = "StartTime"
            java.lang.String r31 = "ArtworkMIMEType"
            java.lang.String r32 = "AssetURLString"
            java.lang.String r33 = "Composer"
            java.lang.String r34 = "DiscNumber"
            java.lang.String r35 = "ElapsedTime"
            java.lang.String r36 = "Genre"
            java.lang.String r37 = "IsAlwaysLive"
            java.lang.String r38 = "PlaybackRate"
            java.lang.String r39 = "ChapterCount"
            java.lang.String r40 = "TotalDiscCount"
            java.lang.String r41 = "TotalTrackCount"
            java.lang.String r42 = "TrackNumber"
            java.lang.String r43 = "ContentIdentifier"
            java.lang.String r44 = "IsSharable"
            java.lang.String r45 = "IsLiked"
            java.lang.String r46 = "IsInWishList"
            java.lang.String r47 = "RadioStationIdentifier"
            java.lang.String r48 = "RadioStationName"
            java.lang.String r49 = "RadioStationString"
            java.lang.String r50 = "ITunesStoreIdentifier"
            java.lang.String r51 = "ITunesStoreSubscriptionIdentifier"
            java.lang.String r52 = "ITunesStoreArtistIdentifier"
            java.lang.String r53 = "ITunesStoreAlbumIdentifier"
            java.lang.String r54 = "PurchaseInfoData"
            java.lang.String r55 = "DefaultPlaybackRate"
            java.lang.String r56 = "DownloadState"
            java.lang.String r57 = "DownloadProgress"
            java.lang.String r58 = "AppMetricsData"
            java.lang.String r59 = "SeriesName"
            java.lang.String r60 = "MediaType"
            java.lang.String r61 = "MediaSubType"
            java.lang.String r62 = "NowPlayingInfoData"
            java.lang.String r63 = "UserInfoData"
            java.lang.String r64 = "IsSteerable"
            java.lang.String r65 = "ArtworkURL"
            java.lang.String r66 = "LyricsURL"
            java.lang.String r67 = "DeviceSpecificUserInfoData"
            java.lang.String r68 = "CollectionInfoData"
            java.lang.String r69 = "ElapsedTimeTimestamp"
            java.lang.String r70 = "InferredTimestamp"
            java.lang.String r71 = "ServiceIdentifier"
            java.lang.String r72 = "ArtworkDataWidthDeprecated"
            java.lang.String r73 = "ArtworkDataHeightDeprecated"
            java.lang.String r74 = "CurrentPlaybackDateData"
            java.lang.String r75 = "ArtworkIdentifier"
            java.lang.String r76 = "IsLoading"
            java.lang.String r77 = "ArtworkURLTemplatesData"
            java.lang.String r78 = "LegacyUniqueIdentifier"
            java.lang.String r79 = "EpisodeType"
            java.lang.String r80 = "ArtworkFileURL"
            java.lang.String r81 = "BrandIdentifier"
            java.lang.String r82 = "LocalizedDurationString"
            java.lang.String r83 = "AlbumYear"
            java.lang.String r84 = "SongTraits"
            java.lang.String r85 = "AlbumTraits"
            java.lang.String r86 = "PlaylistTraits"
            java.lang.String r87 = "PreferredFormat"
            java.lang.String r88 = "ActiveFormat"
            java.lang.String r89 = "ActiveFormatJustification"
            java.lang.String r90 = "FormatTierPreference"
            java.lang.String r91 = "AudioRoute"
            java.lang.String r92 = "AlternativeFormats"
            java.lang.String r93 = "IsAdvertisement"
            java.lang.String r94 = "HasAlternativeFormats"
            java.lang.String r95 = "ParticipantName"
            java.lang.String r96 = "ParticipantIdentifier"
            java.lang.String r97 = "ClassicalWork"
            java.lang.String r98 = "ReportingAdamID"
            java.lang.String r99 = "LyricsAdamID"
            java.lang.String r100 = "ITunesStoreAlbumArtistIdentifier"
            java.lang.String r101 = "DurationStringLocalizationKey"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemMetadataProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 2
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsTokenProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "UserData"
            java.lang.String r3 = "Identifier"
            java.lang.String[] r2 = new java.lang.String[]{r3, r2}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsTokenProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 3
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "Lyrics"
            java.lang.String r4 = "UserProvided"
            java.lang.String r5 = "Token"
            java.lang.String[] r2 = new java.lang.String[]{r2, r4, r5}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsItemProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 4
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsEventProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "StartTime"
            java.lang.String r4 = "EndTime"
            java.lang.String[] r2 = new java.lang.String[]{r2, r4, r5}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsEventProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 5
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_SendLyricsEventMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "Event"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_SendLyricsEventMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 6
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "Characteristics"
            java.lang.String r4 = "DisplayName"
            java.lang.String r5 = "Type"
            java.lang.String r6 = "LanguageTag"
            java.lang.String[] r2 = new java.lang.String[]{r5, r6, r2, r4, r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 7
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "DefaultLanguageOption"
            java.lang.String r3 = "LanguageOptions"
            java.lang.String r4 = "AllowEmptySelection"
            java.lang.String[] r2 = new java.lang.String[]{r4, r2, r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 8
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r16 = "StableVariantID"
            java.lang.String r17 = "RenderingMode"
            java.lang.String r6 = "Tier"
            java.lang.String r7 = "Bitrate"
            java.lang.String r8 = "SampleRate"
            java.lang.String r9 = "BitDepth"
            java.lang.String r10 = "Codec"
            java.lang.String r11 = "Spatialized"
            java.lang.String r12 = "MultiChannel"
            java.lang.String r13 = "ChannelLayout"
            java.lang.String r14 = "AudioChannelLayoutDescription"
            java.lang.String r15 = "GroupID"
            java.lang.String[] r2 = new java.lang.String[]{r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioFormatProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 9
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "SupportsSpatialization"
            java.lang.String r3 = "SpatializationEnabled"
            java.lang.String r4 = "Name"
            java.lang.String[] r2 = new java.lang.String[]{r5, r4, r2, r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioRouteProtobuf_fieldAccessorTable = r1
            com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRArtworkProto.getDescriptor()
            return
    }

    private MRContentItemProto() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.descriptor
            return r0
    }

    public static void registerAllExtensions(com.google.protobuf.C4917v r0) {
            registerAllExtensions(r0)
            return
    }

    public static void registerAllExtensions(com.google.protobuf.C4919x r0) {
            return
    }
}
