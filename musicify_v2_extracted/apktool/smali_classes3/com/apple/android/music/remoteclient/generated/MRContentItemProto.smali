.class public final Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_AudioFormatProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_AudioFormatProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_AudioRouteProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_AudioRouteProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_ContentItemMetadataProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_ContentItemMetadataProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_ContentItemProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_ContentItemProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_LanguageOptionGroupProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_LanguageOptionGroupProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_LanguageOptionProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_LanguageOptionProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_LyricsEventProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_LyricsEventProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_LyricsItemProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_LyricsItemProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_LyricsTokenProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_LyricsTokenProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_SendLyricsEventMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_SendLyricsEventMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 104

    .line 1
    const-string v0, "\n\u0013MRContentItem.proto\u001a\u0016MRNowPlayingInfo.proto\u001a\u000fMRArtwork.proto\"\u00ae\u0005\n\u0013ContentItemProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012.\n\u0008metadata\u0018\u0002 \u0001(\u000b2\u001c.ContentItemMetadataProtobuf\u0012\u0013\n\u000bartworkData\u0018\u0003 \u0001(\u000c\u0012\u000c\n\u0004info\u0018\u0004 \u0001(\t\u0012>\n\u0018availableLanguageOptions\u0018\u0005 \u0003(\u000b2\u001c.LanguageOptionGroupProtobuf\u00127\n\u0016currentLanguageOptions\u0018\u0006 \u0003(\u000b2\u0017.LanguageOptionProtobuf\u0012#\n\u0006lyrics\u0018\u0007 \u0001(\u000b2\u0013.LyricsItemProtobuf\u0012&\n\u0008sections\u0018\u0008 \u0003(\u000b2\u0014.ContentItemProtobuf\u0012\u0018\n\u0010parentIdentifier\u0018\t \u0001(\t\u0012\u001a\n\u0012ancestorIdentifier\u0018\n \u0001(\t\u0012\u0017\n\u000fqueueIdentifier\u0018\u000b \u0001(\t\u0012\u0019\n\u0011requestIdentifier\u0018\u000c \u0001(\t\u0012\u0018\n\u0010artworkDataWidth\u0018\r \u0001(\u0005\u0012\u0019\n\u0011artworkDataHeight\u0018\u000e \u0001(\u0005\u0012\'\n\u001fassociatedParticipantIdentifier\u0018\u000f \u0001(\t\u0012\u001f\n\u0017availableArtworkFormats\u0018\u0010 \u0003(\t\u0012%\n\u001davailableRemoteArtworkFormats\u0018\u0011 \u0003(\t\u0012*\n\u000cdataArtworks\u0018\u0012 \u0003(\u000b2\u0014.DataArtworkProtobuf\u0012.\n\u000eremoteArtworks\u0018\u0013 \u0003(\u000b2\u0016.RemoteArtworkProtobuf\"\u0095\u001e\n\u001bContentItemMetadataProtobuf\u0012\r\n\u0005title\u0018\u0001 \u0001(\t\u0012\u0010\n\u0008subtitle\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bisContainer\u0018\u0003 \u0001(\u0008\u0012\u0012\n\nisPlayable\u0018\u0004 \u0001(\u0008\u0012\u0018\n\u0010playbackProgress\u0018\u0005 \u0001(\u0002\u0012\u0011\n\talbumName\u0018\u0006 \u0001(\t\u0012\u0017\n\u000ftrackArtistName\u0018\u0007 \u0001(\t\u0012\u0017\n\u000falbumArtistName\u0018\u0008 \u0001(\t\u0012\u0014\n\u000cdirectorName\u0018\t \u0001(\t\u0012\u0014\n\u000cseasonNumber\u0018\n \u0001(\u0005\u0012\u0015\n\repisodeNumber\u0018\u000b \u0001(\u0005\u0012\u0013\n\u000breleaseDate\u0018\u000c \u0001(\u0001\u0012\u0011\n\tplayCount\u0018\r \u0001(\u0005\u0012\u0010\n\u0008duration\u0018\u000e \u0001(\u0001\u0012\u001e\n\u0016localizedContentRating\u0018\u000f \u0001(\t\u0012\u0016\n\u000eisExplicitItem\u0018\u0010 \u0001(\u0008\u0012\u0014\n\u000cplaylistType\u0018\u0011 \u0001(\u0005\u0012\u0018\n\u0010radioStationType\u0018\u0012 \u0001(\u0005\u0012\u0018\n\u0010artworkAvailable\u0018\u0013 \u0001(\u0008\u0012\u0015\n\rinfoAvailable\u0018\u0015 \u0001(\u0008\u0012 \n\u0018languageOptionsAvailable\u0018\u0016 \u0001(\u0008\u0012\u0018\n\u0010numberOfSections\u0018\u0017 \u0001(\u0005\u0012\u0017\n\u000flyricsAvailable\u0018\u0018 \u0001(\u0008\u0012\u0019\n\u0011editingStyleFlags\u0018\u0019 \u0001(\u0005\u0012\u001a\n\u0012isStreamingContent\u0018\u001a \u0001(\u0008\u0012\u001a\n\u0012isCurrentlyPlaying\u0018\u001b \u0001(\u0008\u0012\u001c\n\u0014collectionIdentifier\u0018\u001c \u0001(\t\u0012\u0019\n\u0011profileIdentifier\u0018\u001d \u0001(\t\u0012\u0011\n\tstartTime\u0018\u001e \u0001(\u0001\u0012\u0017\n\u000fartworkMIMEType\u0018\u001f \u0001(\t\u0012\u0016\n\u000eassetURLString\u0018  \u0001(\t\u0012\u0010\n\u0008composer\u0018! \u0001(\t\u0012\u0012\n\ndiscNumber\u0018\" \u0001(\u0005\u0012\u0013\n\u000belapsedTime\u0018# \u0001(\u0001\u0012\r\n\u0005genre\u0018$ \u0001(\t\u0012\u0014\n\u000cisAlwaysLive\u0018% \u0001(\u0008\u0012\u0014\n\u000cplaybackRate\u0018\' \u0001(\u0002\u0012\u0014\n\u000cchapterCount\u0018( \u0001(\u0005\u0012\u0016\n\u000etotalDiscCount\u0018) \u0001(\u0005\u0012\u0017\n\u000ftotalTrackCount\u0018* \u0001(\u0005\u0012\u0013\n\u000btrackNumber\u0018+ \u0001(\u0005\u0012\u0019\n\u0011contentIdentifier\u0018, \u0001(\t\u0012\u0012\n\nisSharable\u0018. \u0001(\u0008\u0012\u000f\n\u0007isLiked\u00180 \u0001(\u0008\u0012\u0014\n\u000cisInWishList\u00181 \u0001(\u0008\u0012\u001e\n\u0016radioStationIdentifier\u00182 \u0001(\u0003\u0012\u0018\n\u0010radioStationName\u00184 \u0001(\t\u0012\u001a\n\u0012radioStationString\u00185 \u0001(\t\u0012\u001d\n\u0015iTunesStoreIdentifier\u00186 \u0001(\u0003\u0012)\n!iTunesStoreSubscriptionIdentifier\u00187 \u0001(\u0003\u0012#\n\u001biTunesStoreArtistIdentifier\u00188 \u0001(\u0003\u0012\"\n\u001aiTunesStoreAlbumIdentifier\u00189 \u0001(\u0003\u0012\u0018\n\u0010purchaseInfoData\u0018: \u0001(\u000c\u0012\u001b\n\u0013defaultPlaybackRate\u0018; \u0001(\u0002\u0012\u0015\n\rdownloadState\u0018< \u0001(\u0005\u0012\u0018\n\u0010downloadProgress\u0018= \u0001(\u0002\u0012\u0016\n\u000eappMetricsData\u0018> \u0001(\u000c\u0012\u0012\n\nseriesName\u0018? \u0001(\t\u0012\u0011\n\tmediaType\u0018@ \u0001(\u0005\u0012\u0014\n\u000cmediaSubType\u0018A \u0001(\u0005\u0012\u001a\n\u0012nowPlayingInfoData\u0018C \u0001(\u000c\u0012\u0014\n\u000cuserInfoData\u0018D \u0001(\u000c\u0012\u0013\n\u000bisSteerable\u0018E \u0001(\u0008\u0012\u0012\n\nartworkURL\u0018F \u0001(\t\u0012\u0011\n\tlyricsURL\u0018G \u0001(\t\u0012\"\n\u001adeviceSpecificUserInfoData\u0018H \u0001(\u000c\u0012\u001a\n\u0012collectionInfoData\u0018I \u0001(\u000c\u0012\u001c\n\u0014elapsedTimeTimestamp\u0018J \u0001(\u0001\u0012\u0019\n\u0011inferredTimestamp\u0018K \u0001(\u0001\u0012\u0019\n\u0011serviceIdentifier\u0018L \u0001(\t\u0012\"\n\u001aartworkDataWidthDeprecated\u0018M \u0001(\u0005\u0012#\n\u001bartworkDataHeightDeprecated\u0018N \u0001(\u0005\u0012\u001f\n\u0017currentPlaybackDateData\u0018O \u0001(\u000c\u0012\u0019\n\u0011artworkIdentifier\u0018P \u0001(\t\u0012\u0011\n\tisLoading\u0018Q \u0001(\u0008\u0012\u001f\n\u0017artworkURLTemplatesData\u0018R \u0001(\u000c\u0012\u001e\n\u0016legacyUniqueIdentifier\u0018S \u0001(\u0003\u0012\u0013\n\u000bepisodeType\u0018T \u0001(\u0005\u0012\u0016\n\u000eartworkFileURL\u0018U \u0001(\t\u0012\u0017\n\u000fbrandIdentifier\u0018V \u0001(\t\u0012\u001f\n\u0017localizedDurationString\u0018W \u0001(\t\u0012\u0011\n\talbumYear\u0018X \u0001(\t\u0012:\n\nsongTraits\u0018Y \u0001(\u000e2&.ContentItemMetadataProtobuf.SongTrait\u0012<\n\u000balbumTraits\u0018Z \u0001(\u000e2\'.ContentItemMetadataProtobuf.AlbumTrait\u0012B\n\u000eplaylistTraits\u0018[ \u0001(\u000e2*.ContentItemMetadataProtobuf.PlaylistTrait\u0012-\n\u000fpreferredFormat\u0018\\ \u0001(\u000b2\u0014.AudioFormatProtobuf\u0012*\n\u000cactiveFormat\u0018] \u0001(\u000b2\u0014.AudioFormatProtobuf\u0012X\n\u0019activeFormatJustification\u0018^ \u0001(\u000e25.ContentItemMetadataProtobuf.AudioFormatJustification\u0012T\n\u0014formatTierPreference\u0018_ \u0001(\u000e26.ContentItemMetadataProtobuf.AudioFormatTierPreference\u0012\'\n\naudioRoute\u0018` \u0001(\u000b2\u0013.AudioRouteProtobuf\u00120\n\u0012alternativeFormats\u0018a \u0003(\u000b2\u0014.AudioFormatProtobuf\u0012\u0017\n\u000fisAdvertisement\u0018b \u0001(\u0008\u0012\u001d\n\u0015hasAlternativeFormats\u0018c \u0001(\u0008\u0012\u0017\n\u000fparticipantName\u0018d \u0001(\t\u0012\u001d\n\u0015participantIdentifier\u0018e \u0001(\t\u0012\u0015\n\rclassicalWork\u0018f \u0001(\t\u0012\u0017\n\u000freportingAdamID\u0018g \u0001(\u0003\u0012\u0014\n\u000clyricsAdamID\u0018h \u0001(\u0003\u0012(\n iTunesStoreAlbumArtistIdentifier\u0018i \u0001(\u0003\u0012%\n\u001ddurationStringLocalizationKey\u0018j \u0001(\t\u0012\u001f\n\u0017isResolvableParticipant\u0018k \u0001(\u0008\u0012*\n\"internationalStandardRecordingCode\u0018l \u0001(\t\"\u00c3\u0001\n\tSongTrait\u0012\u0012\n\u000eSongTrait_None\u0010\u0000\u0012 \n\u001cSongTrait_AppleDigitalMaster\u0010\u0001\u0012\u0016\n\u0012SongTrait_Loseless\u0010\u0002\u0012$\n SongTrait_HighResolutionLossless\u0010\u0004\u0012\u0015\n\u0011SongTrait_Spatial\u0010\u0008\u0012\u0013\n\u000fSongTrait_Atmos\u0010\u0010\u0012\u0016\n\u0012SongTrait_Surround\u0010 \"\u00cb\u0001\n\nAlbumTrait\u0012\u0013\n\u000fAlbumTrait_None\u0010\u0000\u0012!\n\u001dAlbumTrait_AppleDigitalMaster\u0010\u0001\u0012\u0017\n\u0013AlbumTrait_Loseless\u0010\u0002\u0012%\n!AlbumTrait_HighResolutionLossless\u0010\u0004\u0012\u0016\n\u0012AlbumTrait_Spatial\u0010\u0008\u0012\u0014\n\u0010AlbumTrait_Atmos\u0010\u0010\u0012\u0017\n\u0013AlbumTrait_Surround\u0010 \"\u0090\u0001\n\rPlaylistTrait\u0012\u0016\n\u0012PlaylistTrait_None\u0010\u0000\u0012\u0019\n\u0015PlaylistTrait_Spatial\u0010\u0008\u0012\u0017\n\u0013PlaylistTrait_Atmos\u0010\u0010\u0012\u001a\n\u0016PlaylistTrait_Surround\u0010 \u0012\u0017\n\u0012PlaylistTrait_Sing\u0010\u0080\u0002\"\u00cb\u0001\n\u0018AudioFormatJustification\u0012$\n AudioFormatJustification_Unknown\u0010\u0000\u0012\u000f\n\u000bUnavailable\u0010\u0001\u0012\u0012\n\u000eUserPreference\u0010d\u0012\u0010\n\u000cUserDownload\u0010e\u0012\u0016\n\u0011RouteIncompatible\u0010\u00f4\u0003\u0012\u001e\n\u0019RouteUnknownCompatibility\u0010\u00f5\u0003\u0012\u001a\n\u0015BandwidthInsufficient\u0010\u00e8\u0007\"\u0081\u0001\n\u0019AudioFormatTierPreference\u0012\u0016\n\u0012LowBandwidthStereo\u0010\u0001\u0012\u0015\n\u0011HighQualityStereo\u0010\u0002\u0012\u000c\n\u0008Lossless\u0010\u0004\u0012\u001a\n\u0016HighResolutionLossless\u0010\u0008\u0012\u000b\n\u0007Spatial\u0010\u0010\";\n\u0013LyricsTokenProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\u0010\n\u0008userData\u0018\u0002 \u0001(\u000c\"_\n\u0012LyricsItemProtobuf\u0012\u000e\n\u0006lyrics\u0018\u0001 \u0001(\t\u0012\u0014\n\u000cuserProvided\u0018\u0002 \u0001(\u0008\u0012#\n\u0005token\u0018\u0003 \u0001(\u000b2\u0014.LyricsTokenProtobuf\"^\n\u0013LyricsEventProtobuf\u0012\u0011\n\tstartTime\u0018\u0001 \u0001(\u0001\u0012\u000f\n\u0007endTime\u0018\u0002 \u0001(\u0001\u0012#\n\u0005token\u0018\u0003 \u0001(\u000b2\u0014.LyricsTokenProtobuf\"E\n\u001eSendLyricsEventMessageProtobuf\u0012#\n\u0005event\u0018\u0001 \u0001(\u000b2\u0014.LyricsEventProtobuf\"}\n\u0016LanguageOptionProtobuf\u0012\u000c\n\u0004type\u0018\u0001 \u0001(\u0005\u0012\u0013\n\u000blanguageTag\u0018\u0002 \u0001(\t\u0012\u0017\n\u000fcharacteristics\u0018\u0003 \u0003(\t\u0012\u0013\n\u000bdisplayName\u0018\u0004 \u0001(\t\u0012\u0012\n\nidentifier\u0018\u0005 \u0001(\t\"\u00a4\u0001\n\u001bLanguageOptionGroupProtobuf\u0012\u001b\n\u0013allowEmptySelection\u0018\u0001 \u0001(\u0008\u00126\n\u0015defaultLanguageOption\u0018\u0002 \u0001(\u000b2\u0017.LanguageOptionProtobuf\u00120\n\u000flanguageOptions\u0018\u0003 \u0003(\u000b2\u0017.LanguageOptionProtobuf\"\u00da\u0004\n\u0013AudioFormatProtobuf\u00122\n\u0004tier\u0018\u0001 \u0001(\u000e2$.AudioFormatProtobuf.AudioFormatTier\u0012\u000f\n\u0007bitrate\u0018\u0002 \u0001(\u0003\u0012\u0012\n\nsampleRate\u0018\u0003 \u0001(\u0003\u0012\u0010\n\u0008bitDepth\u0018\u0004 \u0001(\u0003\u0012\r\n\u0005codec\u0018\u0005 \u0001(\r\u0012\u0013\n\u000bspatialized\u0018\u0006 \u0001(\u0008\u0012\u0014\n\u000cmultiChannel\u0018\u0007 \u0001(\u0008\u0012\u0015\n\rchannelLayout\u0018\u0008 \u0001(\r\u0012%\n\u001daudioChannelLayoutDescription\u0018\t \u0001(\t\u0012\u000f\n\u0007groupID\u0018\n \u0001(\t\u0012\u0017\n\u000fstableVariantID\u0018\u000b \u0001(\t\u0012D\n\rrenderingMode\u0018\u000c \u0001(\u000e2-.AudioFormatProtobuf.AudioFormatRenderingMode\"w\n\u000fAudioFormatTier\u0012\u0016\n\u0012LowBandwidthStereo\u0010\u0000\u0012\u0015\n\u0011HighQualityStereo\u0010\u0001\u0012\u000c\n\u0008Lossless\u0010\u0002\u0012\u001a\n\u0016HighResolutionLossless\u0010\u0003\u0012\u000b\n\u0007Spatial\u0010\u0004\"w\n\u0018AudioFormatRenderingMode\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u000e\n\nMonoStereo\u0010\u0001\u0012\u000c\n\u0008Surround\u0010\u0002\u0012\u0010\n\u000cSpatialAudio\u0010\u0003\u0012\u000e\n\nDolbyAudio\u0010\u0004\u0012\u000e\n\nDolbyAtmos\u0010\u0005\"\u00db\u0003\n\u0012AudioRouteProtobuf\u00120\n\u0004type\u0018\u0001 \u0001(\u000e2\".AudioRouteProtobuf.AudioRouteType\u0012\u000c\n\u0004name\u0018\u0002 \u0001(\t\u0012\u001e\n\u0016supportsSpatialization\u0018\u0003 \u0001(\u0008\u0012\u001d\n\u0015spatializationEnabled\u0018\u0004 \u0001(\u0008\"\u00c5\u0002\n\u000eAudioRouteType\u0012\u001a\n\u0016AudioRouteType_Unknown\u0010\u0000\u0012 \n\u001cAudioRouteType_DeviceSpeaker\u0010\u0001\u0012\u001a\n\u0016AudioRouteType_LineOut\u0010\u0002\u0012\u001d\n\u0019AudioRouteType_Headphones\u0010\u0003\u0012&\n\"AudioRouteType_BluetoothHeadphones\u0010\u0004\u0012#\n\u001fAudioRouteType_BluetoothSpeaker\u0010\u0005\u0012\u001b\n\u0017AudioRouteType_USBAudio\u0010\u0006\u0012\u001b\n\u0017AudioRouteType_CarAudio\u0010\u0007\u0012\u0017\n\u0013AudioRouteType_HDMI\u0010\u0008\u0012\u001a\n\u0016AudioRouteType_AirPlay\u0010\tBF\n.com.apple.android.music.remoteclient.generatedB\u0012MRContentItemProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    filled-new-array {v1, v2}, [Lcom/google/protobuf/q$h;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 41
    .line 42
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 43
    .line 44
    const-string v19, "DataArtworks"

    .line 45
    .line 46
    const-string v20, "RemoteArtworks"

    .line 47
    .line 48
    const-string v2, "Identifier"

    .line 49
    .line 50
    const-string v3, "Metadata"

    .line 51
    .line 52
    const-string v4, "ArtworkData"

    .line 53
    .line 54
    const-string v5, "Info"

    .line 55
    .line 56
    const-string v6, "AvailableLanguageOptions"

    .line 57
    .line 58
    const-string v7, "CurrentLanguageOptions"

    .line 59
    .line 60
    const-string v8, "Lyrics"

    .line 61
    .line 62
    const-string v9, "Sections"

    .line 63
    .line 64
    const-string v10, "ParentIdentifier"

    .line 65
    .line 66
    const-string v11, "AncestorIdentifier"

    .line 67
    .line 68
    const-string v12, "QueueIdentifier"

    .line 69
    .line 70
    const-string v13, "RequestIdentifier"

    .line 71
    .line 72
    const-string v14, "ArtworkDataWidth"

    .line 73
    .line 74
    const-string v15, "ArtworkDataHeight"

    .line 75
    .line 76
    const-string v16, "AssociatedParticipantIdentifier"

    .line 77
    .line 78
    const-string v17, "AvailableArtworkFormats"

    .line 79
    .line 80
    const-string v18, "AvailableRemoteArtworkFormats"

    .line 81
    .line 82
    filled-new-array/range {v2 .. v20}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 90
    .line 91
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const/4 v1, 0x1

    .line 100
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 105
    .line 106
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemMetadataProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 107
    .line 108
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 109
    .line 110
    const-string v102, "IsResolvableParticipant"

    .line 111
    .line 112
    const-string v103, "InternationalStandardRecordingCode"

    .line 113
    .line 114
    const-string v2, "Title"

    .line 115
    .line 116
    const-string v3, "Subtitle"

    .line 117
    .line 118
    const-string v4, "IsContainer"

    .line 119
    .line 120
    const-string v5, "IsPlayable"

    .line 121
    .line 122
    const-string v6, "PlaybackProgress"

    .line 123
    .line 124
    const-string v7, "AlbumName"

    .line 125
    .line 126
    const-string v8, "TrackArtistName"

    .line 127
    .line 128
    const-string v9, "AlbumArtistName"

    .line 129
    .line 130
    const-string v10, "DirectorName"

    .line 131
    .line 132
    const-string v11, "SeasonNumber"

    .line 133
    .line 134
    const-string v12, "EpisodeNumber"

    .line 135
    .line 136
    const-string v13, "ReleaseDate"

    .line 137
    .line 138
    const-string v14, "PlayCount"

    .line 139
    .line 140
    const-string v15, "Duration"

    .line 141
    .line 142
    const-string v16, "LocalizedContentRating"

    .line 143
    .line 144
    const-string v17, "IsExplicitItem"

    .line 145
    .line 146
    const-string v18, "PlaylistType"

    .line 147
    .line 148
    const-string v19, "RadioStationType"

    .line 149
    .line 150
    const-string v20, "ArtworkAvailable"

    .line 151
    .line 152
    const-string v21, "InfoAvailable"

    .line 153
    .line 154
    const-string v22, "LanguageOptionsAvailable"

    .line 155
    .line 156
    const-string v23, "NumberOfSections"

    .line 157
    .line 158
    const-string v24, "LyricsAvailable"

    .line 159
    .line 160
    const-string v25, "EditingStyleFlags"

    .line 161
    .line 162
    const-string v26, "IsStreamingContent"

    .line 163
    .line 164
    const-string v27, "IsCurrentlyPlaying"

    .line 165
    .line 166
    const-string v28, "CollectionIdentifier"

    .line 167
    .line 168
    const-string v29, "ProfileIdentifier"

    .line 169
    .line 170
    const-string v30, "StartTime"

    .line 171
    .line 172
    const-string v31, "ArtworkMIMEType"

    .line 173
    .line 174
    const-string v32, "AssetURLString"

    .line 175
    .line 176
    const-string v33, "Composer"

    .line 177
    .line 178
    const-string v34, "DiscNumber"

    .line 179
    .line 180
    const-string v35, "ElapsedTime"

    .line 181
    .line 182
    const-string v36, "Genre"

    .line 183
    .line 184
    const-string v37, "IsAlwaysLive"

    .line 185
    .line 186
    const-string v38, "PlaybackRate"

    .line 187
    .line 188
    const-string v39, "ChapterCount"

    .line 189
    .line 190
    const-string v40, "TotalDiscCount"

    .line 191
    .line 192
    const-string v41, "TotalTrackCount"

    .line 193
    .line 194
    const-string v42, "TrackNumber"

    .line 195
    .line 196
    const-string v43, "ContentIdentifier"

    .line 197
    .line 198
    const-string v44, "IsSharable"

    .line 199
    .line 200
    const-string v45, "IsLiked"

    .line 201
    .line 202
    const-string v46, "IsInWishList"

    .line 203
    .line 204
    const-string v47, "RadioStationIdentifier"

    .line 205
    .line 206
    const-string v48, "RadioStationName"

    .line 207
    .line 208
    const-string v49, "RadioStationString"

    .line 209
    .line 210
    const-string v50, "ITunesStoreIdentifier"

    .line 211
    .line 212
    const-string v51, "ITunesStoreSubscriptionIdentifier"

    .line 213
    .line 214
    const-string v52, "ITunesStoreArtistIdentifier"

    .line 215
    .line 216
    const-string v53, "ITunesStoreAlbumIdentifier"

    .line 217
    .line 218
    const-string v54, "PurchaseInfoData"

    .line 219
    .line 220
    const-string v55, "DefaultPlaybackRate"

    .line 221
    .line 222
    const-string v56, "DownloadState"

    .line 223
    .line 224
    const-string v57, "DownloadProgress"

    .line 225
    .line 226
    const-string v58, "AppMetricsData"

    .line 227
    .line 228
    const-string v59, "SeriesName"

    .line 229
    .line 230
    const-string v60, "MediaType"

    .line 231
    .line 232
    const-string v61, "MediaSubType"

    .line 233
    .line 234
    const-string v62, "NowPlayingInfoData"

    .line 235
    .line 236
    const-string v63, "UserInfoData"

    .line 237
    .line 238
    const-string v64, "IsSteerable"

    .line 239
    .line 240
    const-string v65, "ArtworkURL"

    .line 241
    .line 242
    const-string v66, "LyricsURL"

    .line 243
    .line 244
    const-string v67, "DeviceSpecificUserInfoData"

    .line 245
    .line 246
    const-string v68, "CollectionInfoData"

    .line 247
    .line 248
    const-string v69, "ElapsedTimeTimestamp"

    .line 249
    .line 250
    const-string v70, "InferredTimestamp"

    .line 251
    .line 252
    const-string v71, "ServiceIdentifier"

    .line 253
    .line 254
    const-string v72, "ArtworkDataWidthDeprecated"

    .line 255
    .line 256
    const-string v73, "ArtworkDataHeightDeprecated"

    .line 257
    .line 258
    const-string v74, "CurrentPlaybackDateData"

    .line 259
    .line 260
    const-string v75, "ArtworkIdentifier"

    .line 261
    .line 262
    const-string v76, "IsLoading"

    .line 263
    .line 264
    const-string v77, "ArtworkURLTemplatesData"

    .line 265
    .line 266
    const-string v78, "LegacyUniqueIdentifier"

    .line 267
    .line 268
    const-string v79, "EpisodeType"

    .line 269
    .line 270
    const-string v80, "ArtworkFileURL"

    .line 271
    .line 272
    const-string v81, "BrandIdentifier"

    .line 273
    .line 274
    const-string v82, "LocalizedDurationString"

    .line 275
    .line 276
    const-string v83, "AlbumYear"

    .line 277
    .line 278
    const-string v84, "SongTraits"

    .line 279
    .line 280
    const-string v85, "AlbumTraits"

    .line 281
    .line 282
    const-string v86, "PlaylistTraits"

    .line 283
    .line 284
    const-string v87, "PreferredFormat"

    .line 285
    .line 286
    const-string v88, "ActiveFormat"

    .line 287
    .line 288
    const-string v89, "ActiveFormatJustification"

    .line 289
    .line 290
    const-string v90, "FormatTierPreference"

    .line 291
    .line 292
    const-string v91, "AudioRoute"

    .line 293
    .line 294
    const-string v92, "AlternativeFormats"

    .line 295
    .line 296
    const-string v93, "IsAdvertisement"

    .line 297
    .line 298
    const-string v94, "HasAlternativeFormats"

    .line 299
    .line 300
    const-string v95, "ParticipantName"

    .line 301
    .line 302
    const-string v96, "ParticipantIdentifier"

    .line 303
    .line 304
    const-string v97, "ClassicalWork"

    .line 305
    .line 306
    const-string v98, "ReportingAdamID"

    .line 307
    .line 308
    const-string v99, "LyricsAdamID"

    .line 309
    .line 310
    const-string v100, "ITunesStoreAlbumArtistIdentifier"

    .line 311
    .line 312
    const-string v101, "DurationStringLocalizationKey"

    .line 313
    .line 314
    filled-new-array/range {v2 .. v103}, [Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemMetadataProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 322
    .line 323
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    const/4 v1, 0x2

    .line 332
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 337
    .line 338
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LyricsTokenProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 339
    .line 340
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 341
    .line 342
    const-string v2, "UserData"

    .line 343
    .line 344
    const-string v3, "Identifier"

    .line 345
    .line 346
    filled-new-array {v3, v2}, [Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LyricsTokenProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 354
    .line 355
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    const/4 v1, 0x3

    .line 364
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 369
    .line 370
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LyricsItemProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 371
    .line 372
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 373
    .line 374
    const-string v2, "Lyrics"

    .line 375
    .line 376
    const-string v4, "UserProvided"

    .line 377
    .line 378
    const-string v5, "Token"

    .line 379
    .line 380
    filled-new-array {v2, v4, v5}, [Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LyricsItemProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 388
    .line 389
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    const/4 v1, 0x4

    .line 398
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 403
    .line 404
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LyricsEventProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 405
    .line 406
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 407
    .line 408
    const-string v2, "StartTime"

    .line 409
    .line 410
    const-string v4, "EndTime"

    .line 411
    .line 412
    filled-new-array {v2, v4, v5}, [Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LyricsEventProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 420
    .line 421
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    const/4 v1, 0x5

    .line 430
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 435
    .line 436
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_SendLyricsEventMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 437
    .line 438
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 439
    .line 440
    const-string v2, "Event"

    .line 441
    .line 442
    filled-new-array {v2}, [Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_SendLyricsEventMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 450
    .line 451
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    const/4 v1, 0x6

    .line 460
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 465
    .line 466
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LanguageOptionProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 467
    .line 468
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 469
    .line 470
    const-string v2, "Characteristics"

    .line 471
    .line 472
    const-string v4, "DisplayName"

    .line 473
    .line 474
    const-string v5, "Type"

    .line 475
    .line 476
    const-string v6, "LanguageTag"

    .line 477
    .line 478
    filled-new-array {v5, v6, v2, v4, v3}, [Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v2

    .line 482
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LanguageOptionProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 486
    .line 487
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    const/4 v1, 0x7

    .line 496
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 501
    .line 502
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LanguageOptionGroupProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 503
    .line 504
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 505
    .line 506
    const-string v2, "DefaultLanguageOption"

    .line 507
    .line 508
    const-string v3, "LanguageOptions"

    .line 509
    .line 510
    const-string v4, "AllowEmptySelection"

    .line 511
    .line 512
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LanguageOptionGroupProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 520
    .line 521
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    const/16 v1, 0x8

    .line 530
    .line 531
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 536
    .line 537
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioFormatProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 538
    .line 539
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 540
    .line 541
    const-string v16, "StableVariantID"

    .line 542
    .line 543
    const-string v17, "RenderingMode"

    .line 544
    .line 545
    const-string v6, "Tier"

    .line 546
    .line 547
    const-string v7, "Bitrate"

    .line 548
    .line 549
    const-string v8, "SampleRate"

    .line 550
    .line 551
    const-string v9, "BitDepth"

    .line 552
    .line 553
    const-string v10, "Codec"

    .line 554
    .line 555
    const-string v11, "Spatialized"

    .line 556
    .line 557
    const-string v12, "MultiChannel"

    .line 558
    .line 559
    const-string v13, "ChannelLayout"

    .line 560
    .line 561
    const-string v14, "AudioChannelLayoutDescription"

    .line 562
    .line 563
    const-string v15, "GroupID"

    .line 564
    .line 565
    filled-new-array/range {v6 .. v17}, [Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioFormatProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 573
    .line 574
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 575
    .line 576
    .line 577
    move-result-object v0

    .line 578
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    const/16 v1, 0x9

    .line 583
    .line 584
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 589
    .line 590
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioRouteProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 591
    .line 592
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 593
    .line 594
    const-string v2, "SupportsSpatialization"

    .line 595
    .line 596
    const-string v3, "SpatializationEnabled"

    .line 597
    .line 598
    const-string v4, "Name"

    .line 599
    .line 600
    filled-new-array {v5, v4, v2, v3}, [Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v2

    .line 604
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 605
    .line 606
    .line 607
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioRouteProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 608
    .line 609
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 610
    .line 611
    .line 612
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MRArtworkProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 613
    .line 614
    .line 615
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getDescriptor()Lcom/google/protobuf/q$h;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
