package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentItemMetadataProtobuf extends AbstractC17945I implements ContentItemMetadataProtobufOrBuilder {
    public static final int ACTIVEFORMATJUSTIFICATION_FIELD_NUMBER = 94;
    public static final int ACTIVEFORMAT_FIELD_NUMBER = 93;
    public static final int ALBUMARTISTNAME_FIELD_NUMBER = 8;
    public static final int ALBUMNAME_FIELD_NUMBER = 6;
    public static final int ALBUMTRAITS_FIELD_NUMBER = 90;
    public static final int ALBUMYEAR_FIELD_NUMBER = 88;
    public static final int ALTERNATIVEFORMATS_FIELD_NUMBER = 97;
    public static final int APPMETRICSDATA_FIELD_NUMBER = 62;
    public static final int ARTWORKAVAILABLE_FIELD_NUMBER = 19;
    public static final int ARTWORKDATAHEIGHTDEPRECATED_FIELD_NUMBER = 78;
    public static final int ARTWORKDATAWIDTHDEPRECATED_FIELD_NUMBER = 77;
    public static final int ARTWORKFILEURL_FIELD_NUMBER = 85;
    public static final int ARTWORKIDENTIFIER_FIELD_NUMBER = 80;
    public static final int ARTWORKMIMETYPE_FIELD_NUMBER = 31;
    public static final int ARTWORKURLTEMPLATESDATA_FIELD_NUMBER = 82;
    public static final int ARTWORKURL_FIELD_NUMBER = 70;
    public static final int ASSETURLSTRING_FIELD_NUMBER = 32;
    public static final int AUDIOROUTE_FIELD_NUMBER = 96;
    public static final int BRANDIDENTIFIER_FIELD_NUMBER = 86;
    public static final int CHAPTERCOUNT_FIELD_NUMBER = 40;
    public static final int CLASSICALWORK_FIELD_NUMBER = 102;
    public static final int COLLECTIONIDENTIFIER_FIELD_NUMBER = 28;
    public static final int COLLECTIONINFODATA_FIELD_NUMBER = 73;
    public static final int COMPOSER_FIELD_NUMBER = 33;
    public static final int CONTENTIDENTIFIER_FIELD_NUMBER = 44;
    public static final int CURRENTPLAYBACKDATEDATA_FIELD_NUMBER = 79;
    public static final int DEFAULTPLAYBACKRATE_FIELD_NUMBER = 59;
    public static final int DEVICESPECIFICUSERINFODATA_FIELD_NUMBER = 72;
    public static final int DIRECTORNAME_FIELD_NUMBER = 9;
    public static final int DISCNUMBER_FIELD_NUMBER = 34;
    public static final int DOWNLOADPROGRESS_FIELD_NUMBER = 61;
    public static final int DOWNLOADSTATE_FIELD_NUMBER = 60;
    public static final int DURATIONSTRINGLOCALIZATIONKEY_FIELD_NUMBER = 106;
    public static final int DURATION_FIELD_NUMBER = 14;
    public static final int EDITINGSTYLEFLAGS_FIELD_NUMBER = 25;
    public static final int ELAPSEDTIMETIMESTAMP_FIELD_NUMBER = 74;
    public static final int ELAPSEDTIME_FIELD_NUMBER = 35;
    public static final int EPISODENUMBER_FIELD_NUMBER = 11;
    public static final int EPISODETYPE_FIELD_NUMBER = 84;
    public static final int FORMATTIERPREFERENCE_FIELD_NUMBER = 95;
    public static final int GENRE_FIELD_NUMBER = 36;
    public static final int HASALTERNATIVEFORMATS_FIELD_NUMBER = 99;
    public static final int INFERREDTIMESTAMP_FIELD_NUMBER = 75;
    public static final int INFOAVAILABLE_FIELD_NUMBER = 21;
    public static final int INTERNATIONALSTANDARDRECORDINGCODE_FIELD_NUMBER = 108;
    public static final int ISADVERTISEMENT_FIELD_NUMBER = 98;
    public static final int ISALWAYSLIVE_FIELD_NUMBER = 37;
    public static final int ISCONTAINER_FIELD_NUMBER = 3;
    public static final int ISCURRENTLYPLAYING_FIELD_NUMBER = 27;
    public static final int ISEXPLICITITEM_FIELD_NUMBER = 16;
    public static final int ISINWISHLIST_FIELD_NUMBER = 49;
    public static final int ISLIKED_FIELD_NUMBER = 48;
    public static final int ISLOADING_FIELD_NUMBER = 81;
    public static final int ISPLAYABLE_FIELD_NUMBER = 4;
    public static final int ISRESOLVABLEPARTICIPANT_FIELD_NUMBER = 107;
    public static final int ISSHARABLE_FIELD_NUMBER = 46;
    public static final int ISSTEERABLE_FIELD_NUMBER = 69;
    public static final int ISSTREAMINGCONTENT_FIELD_NUMBER = 26;
    public static final int ITUNESSTOREALBUMARTISTIDENTIFIER_FIELD_NUMBER = 105;
    public static final int ITUNESSTOREALBUMIDENTIFIER_FIELD_NUMBER = 57;
    public static final int ITUNESSTOREARTISTIDENTIFIER_FIELD_NUMBER = 56;
    public static final int ITUNESSTOREIDENTIFIER_FIELD_NUMBER = 54;
    public static final int ITUNESSTORESUBSCRIPTIONIDENTIFIER_FIELD_NUMBER = 55;
    public static final int LANGUAGEOPTIONSAVAILABLE_FIELD_NUMBER = 22;
    public static final int LEGACYUNIQUEIDENTIFIER_FIELD_NUMBER = 83;
    public static final int LOCALIZEDCONTENTRATING_FIELD_NUMBER = 15;
    public static final int LOCALIZEDDURATIONSTRING_FIELD_NUMBER = 87;
    public static final int LYRICSADAMID_FIELD_NUMBER = 104;
    public static final int LYRICSAVAILABLE_FIELD_NUMBER = 24;
    public static final int LYRICSURL_FIELD_NUMBER = 71;
    public static final int MEDIASUBTYPE_FIELD_NUMBER = 65;
    public static final int MEDIATYPE_FIELD_NUMBER = 64;
    public static final int NOWPLAYINGINFODATA_FIELD_NUMBER = 67;
    public static final int NUMBEROFSECTIONS_FIELD_NUMBER = 23;
    public static final int PARTICIPANTIDENTIFIER_FIELD_NUMBER = 101;
    public static final int PARTICIPANTNAME_FIELD_NUMBER = 100;
    public static final int PLAYBACKPROGRESS_FIELD_NUMBER = 5;
    public static final int PLAYBACKRATE_FIELD_NUMBER = 39;
    public static final int PLAYCOUNT_FIELD_NUMBER = 13;
    public static final int PLAYLISTTRAITS_FIELD_NUMBER = 91;
    public static final int PLAYLISTTYPE_FIELD_NUMBER = 17;
    public static final int PREFERREDFORMAT_FIELD_NUMBER = 92;
    public static final int PROFILEIDENTIFIER_FIELD_NUMBER = 29;
    public static final int PURCHASEINFODATA_FIELD_NUMBER = 58;
    public static final int RADIOSTATIONIDENTIFIER_FIELD_NUMBER = 50;
    public static final int RADIOSTATIONNAME_FIELD_NUMBER = 52;
    public static final int RADIOSTATIONSTRING_FIELD_NUMBER = 53;
    public static final int RADIOSTATIONTYPE_FIELD_NUMBER = 18;
    public static final int RELEASEDATE_FIELD_NUMBER = 12;
    public static final int REPORTINGADAMID_FIELD_NUMBER = 103;
    public static final int SEASONNUMBER_FIELD_NUMBER = 10;
    public static final int SERIESNAME_FIELD_NUMBER = 63;
    public static final int SERVICEIDENTIFIER_FIELD_NUMBER = 76;
    public static final int SONGTRAITS_FIELD_NUMBER = 89;
    public static final int STARTTIME_FIELD_NUMBER = 30;
    public static final int SUBTITLE_FIELD_NUMBER = 2;
    public static final int TITLE_FIELD_NUMBER = 1;
    public static final int TOTALDISCCOUNT_FIELD_NUMBER = 41;
    public static final int TOTALTRACKCOUNT_FIELD_NUMBER = 42;
    public static final int TRACKARTISTNAME_FIELD_NUMBER = 7;
    public static final int TRACKNUMBER_FIELD_NUMBER = 43;
    public static final int USERINFODATA_FIELD_NUMBER = 68;
    private static final long serialVersionUID = 0;
    private int activeFormatJustification_;
    private AudioFormatProtobuf activeFormat_;
    private volatile Object albumArtistName_;
    private volatile Object albumName_;
    private int albumTraits_;
    private volatile Object albumYear_;
    private List<AudioFormatProtobuf> alternativeFormats_;
    private AbstractC17989h appMetricsData_;
    private boolean artworkAvailable_;
    private int artworkDataHeightDeprecated_;
    private int artworkDataWidthDeprecated_;
    private volatile Object artworkFileURL_;
    private volatile Object artworkIdentifier_;
    private volatile Object artworkMIMEType_;
    private AbstractC17989h artworkURLTemplatesData_;
    private volatile Object artworkURL_;
    private volatile Object assetURLString_;
    private AudioRouteProtobuf audioRoute_;
    private int bitField0_;
    private int bitField1_;
    private int bitField2_;
    private int bitField3_;
    private volatile Object brandIdentifier_;
    private int chapterCount_;
    private volatile Object classicalWork_;
    private volatile Object collectionIdentifier_;
    private AbstractC17989h collectionInfoData_;
    private volatile Object composer_;
    private volatile Object contentIdentifier_;
    private AbstractC17989h currentPlaybackDateData_;
    private float defaultPlaybackRate_;
    private AbstractC17989h deviceSpecificUserInfoData_;
    private volatile Object directorName_;
    private int discNumber_;
    private float downloadProgress_;
    private int downloadState_;
    private volatile Object durationStringLocalizationKey_;
    private double duration_;
    private int editingStyleFlags_;
    private double elapsedTimeTimestamp_;
    private double elapsedTime_;
    private int episodeNumber_;
    private int episodeType_;
    private int formatTierPreference_;
    private volatile Object genre_;
    private boolean hasAlternativeFormats_;
    private long iTunesStoreAlbumArtistIdentifier_;
    private long iTunesStoreAlbumIdentifier_;
    private long iTunesStoreArtistIdentifier_;
    private long iTunesStoreIdentifier_;
    private long iTunesStoreSubscriptionIdentifier_;
    private double inferredTimestamp_;
    private boolean infoAvailable_;
    private volatile Object internationalStandardRecordingCode_;
    private boolean isAdvertisement_;
    private boolean isAlwaysLive_;
    private boolean isContainer_;
    private boolean isCurrentlyPlaying_;
    private boolean isExplicitItem_;
    private boolean isInWishList_;
    private boolean isLiked_;
    private boolean isLoading_;
    private boolean isPlayable_;
    private boolean isResolvableParticipant_;
    private boolean isSharable_;
    private boolean isSteerable_;
    private boolean isStreamingContent_;
    private boolean languageOptionsAvailable_;
    private long legacyUniqueIdentifier_;
    private volatile Object localizedContentRating_;
    private volatile Object localizedDurationString_;
    private long lyricsAdamID_;
    private boolean lyricsAvailable_;
    private volatile Object lyricsURL_;
    private int mediaSubType_;
    private int mediaType_;
    private byte memoizedIsInitialized;
    private AbstractC17989h nowPlayingInfoData_;
    private int numberOfSections_;
    private volatile Object participantIdentifier_;
    private volatile Object participantName_;
    private int playCount_;
    private float playbackProgress_;
    private float playbackRate_;
    private int playlistTraits_;
    private int playlistType_;
    private AudioFormatProtobuf preferredFormat_;
    private volatile Object profileIdentifier_;
    private AbstractC17989h purchaseInfoData_;
    private long radioStationIdentifier_;
    private volatile Object radioStationName_;
    private volatile Object radioStationString_;
    private int radioStationType_;
    private double releaseDate_;
    private long reportingAdamID_;
    private int seasonNumber_;
    private volatile Object seriesName_;
    private volatile Object serviceIdentifier_;
    private int songTraits_;
    private double startTime_;
    private volatile Object subtitle_;
    private volatile Object title_;
    private int totalDiscCount_;
    private int totalTrackCount_;
    private volatile Object trackArtistName_;
    private int trackNumber_;
    private AbstractC17989h userInfoData_;
    private static final ContentItemMetadataProtobuf DEFAULT_INSTANCE = new ContentItemMetadataProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<ContentItemMetadataProtobuf> PARSER = new AbstractC17979c<ContentItemMetadataProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public ContentItemMetadataProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = ContentItemMetadataProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC17991i, c18021x);
                return builderNewBuilder.buildPartial();
            } catch (C17950K0 e10) {
                C17951L c17951lM23282a = e10.m23282a();
                c17951lM23282a.f57255a = builderNewBuilder.buildPartial();
                throw c17951lM23282a;
            } catch (C17951L e11) {
                e11.f57255a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                C17951L c17951l = new C17951L(e12);
                c17951l.f57255a = builderNewBuilder.buildPartial();
                throw c17951l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public enum AlbumTrait implements C17949K.c {
        AlbumTrait_None(0),
        AlbumTrait_AppleDigitalMaster(1),
        AlbumTrait_Loseless(2),
        AlbumTrait_HighResolutionLossless(4),
        AlbumTrait_Spatial(8),
        AlbumTrait_Atmos(16),
        AlbumTrait_Surround(32);

        public static final int AlbumTrait_AppleDigitalMaster_VALUE = 1;
        public static final int AlbumTrait_Atmos_VALUE = 16;
        public static final int AlbumTrait_HighResolutionLossless_VALUE = 4;
        public static final int AlbumTrait_Loseless_VALUE = 2;
        public static final int AlbumTrait_None_VALUE = 0;
        public static final int AlbumTrait_Spatial_VALUE = 8;
        public static final int AlbumTrait_Surround_VALUE = 32;
        private final int value;
        private static final C17949K.d<AlbumTrait> internalValueMap = new C17949K.d<AlbumTrait>() { // from class: com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.AlbumTrait.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AlbumTrait m32357findValueByNumber(int i10) {
                return AlbumTrait.forNumber(i10);
            }
        };
        private static final AlbumTrait[] VALUES = values();

        AlbumTrait(int i10) {
            this.value = i10;
        }

        public static AlbumTrait forNumber(int i10) {
            if (i10 == 0) {
                return AlbumTrait_None;
            }
            if (i10 == 1) {
                return AlbumTrait_AppleDigitalMaster;
            }
            if (i10 == 2) {
                return AlbumTrait_Loseless;
            }
            if (i10 == 4) {
                return AlbumTrait_HighResolutionLossless;
            }
            if (i10 == 8) {
                return AlbumTrait_Spatial;
            }
            if (i10 == 16) {
                return AlbumTrait_Atmos;
            }
            if (i10 != 32) {
                return null;
            }
            return AlbumTrait_Surround;
        }

        public static final C18007q.e getDescriptor() {
            return ContentItemMetadataProtobuf.getDescriptor().m23947r().get(1);
        }

        public static C17949K.d<AlbumTrait> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static AlbumTrait valueOf(int i10) {
            return forNumber(i10);
        }

        public static AlbumTrait valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum AudioFormatJustification implements C17949K.c {
        AudioFormatJustification_Unknown(0),
        Unavailable(1),
        UserPreference(100),
        UserDownload(101),
        RouteIncompatible(500),
        RouteUnknownCompatibility(501),
        BandwidthInsufficient(BandwidthInsufficient_VALUE);

        public static final int AudioFormatJustification_Unknown_VALUE = 0;
        public static final int BandwidthInsufficient_VALUE = 1000;
        public static final int RouteIncompatible_VALUE = 500;
        public static final int RouteUnknownCompatibility_VALUE = 501;
        public static final int Unavailable_VALUE = 1;
        public static final int UserDownload_VALUE = 101;
        public static final int UserPreference_VALUE = 100;
        private final int value;
        private static final C17949K.d<AudioFormatJustification> internalValueMap = new C17949K.d<AudioFormatJustification>() { // from class: com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.AudioFormatJustification.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioFormatJustification m32358findValueByNumber(int i10) {
                return AudioFormatJustification.forNumber(i10);
            }
        };
        private static final AudioFormatJustification[] VALUES = values();

        AudioFormatJustification(int i10) {
            this.value = i10;
        }

        public static AudioFormatJustification forNumber(int i10) {
            if (i10 == 0) {
                return AudioFormatJustification_Unknown;
            }
            if (i10 == 1) {
                return Unavailable;
            }
            if (i10 == 100) {
                return UserPreference;
            }
            if (i10 == 101) {
                return UserDownload;
            }
            if (i10 == 500) {
                return RouteIncompatible;
            }
            if (i10 == 501) {
                return RouteUnknownCompatibility;
            }
            if (i10 != 1000) {
                return null;
            }
            return BandwidthInsufficient;
        }

        public static final C18007q.e getDescriptor() {
            return ContentItemMetadataProtobuf.getDescriptor().m23947r().get(3);
        }

        public static C17949K.d<AudioFormatJustification> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static AudioFormatJustification valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioFormatJustification valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum AudioFormatTierPreference implements C17949K.c {
        LowBandwidthStereo(1),
        HighQualityStereo(2),
        Lossless(4),
        HighResolutionLossless(8),
        Spatial(16);

        public static final int HighQualityStereo_VALUE = 2;
        public static final int HighResolutionLossless_VALUE = 8;
        public static final int Lossless_VALUE = 4;
        public static final int LowBandwidthStereo_VALUE = 1;
        public static final int Spatial_VALUE = 16;
        private final int value;
        private static final C17949K.d<AudioFormatTierPreference> internalValueMap = new C17949K.d<AudioFormatTierPreference>() { // from class: com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.AudioFormatTierPreference.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioFormatTierPreference m32359findValueByNumber(int i10) {
                return AudioFormatTierPreference.forNumber(i10);
            }
        };
        private static final AudioFormatTierPreference[] VALUES = values();

        AudioFormatTierPreference(int i10) {
            this.value = i10;
        }

        public static AudioFormatTierPreference forNumber(int i10) {
            if (i10 == 1) {
                return LowBandwidthStereo;
            }
            if (i10 == 2) {
                return HighQualityStereo;
            }
            if (i10 == 4) {
                return Lossless;
            }
            if (i10 == 8) {
                return HighResolutionLossless;
            }
            if (i10 != 16) {
                return null;
            }
            return Spatial;
        }

        public static final C18007q.e getDescriptor() {
            return ContentItemMetadataProtobuf.getDescriptor().m23947r().get(4);
        }

        public static C17949K.d<AudioFormatTierPreference> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static AudioFormatTierPreference valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioFormatTierPreference valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements ContentItemMetadataProtobufOrBuilder {
        private C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> activeFormatBuilder_;
        private int activeFormatJustification_;
        private AudioFormatProtobuf activeFormat_;
        private Object albumArtistName_;
        private Object albumName_;
        private int albumTraits_;
        private Object albumYear_;
        private C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> alternativeFormatsBuilder_;
        private List<AudioFormatProtobuf> alternativeFormats_;
        private AbstractC17989h appMetricsData_;
        private boolean artworkAvailable_;
        private int artworkDataHeightDeprecated_;
        private int artworkDataWidthDeprecated_;
        private Object artworkFileURL_;
        private Object artworkIdentifier_;
        private Object artworkMIMEType_;
        private AbstractC17989h artworkURLTemplatesData_;
        private Object artworkURL_;
        private Object assetURLString_;
        private C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> audioRouteBuilder_;
        private AudioRouteProtobuf audioRoute_;
        private int bitField0_;
        private int bitField1_;
        private int bitField2_;
        private int bitField3_;
        private Object brandIdentifier_;
        private int chapterCount_;
        private Object classicalWork_;
        private Object collectionIdentifier_;
        private AbstractC17989h collectionInfoData_;
        private Object composer_;
        private Object contentIdentifier_;
        private AbstractC17989h currentPlaybackDateData_;
        private float defaultPlaybackRate_;
        private AbstractC17989h deviceSpecificUserInfoData_;
        private Object directorName_;
        private int discNumber_;
        private float downloadProgress_;
        private int downloadState_;
        private Object durationStringLocalizationKey_;
        private double duration_;
        private int editingStyleFlags_;
        private double elapsedTimeTimestamp_;
        private double elapsedTime_;
        private int episodeNumber_;
        private int episodeType_;
        private int formatTierPreference_;
        private Object genre_;
        private boolean hasAlternativeFormats_;
        private long iTunesStoreAlbumArtistIdentifier_;
        private long iTunesStoreAlbumIdentifier_;
        private long iTunesStoreArtistIdentifier_;
        private long iTunesStoreIdentifier_;
        private long iTunesStoreSubscriptionIdentifier_;
        private double inferredTimestamp_;
        private boolean infoAvailable_;
        private Object internationalStandardRecordingCode_;
        private boolean isAdvertisement_;
        private boolean isAlwaysLive_;
        private boolean isContainer_;
        private boolean isCurrentlyPlaying_;
        private boolean isExplicitItem_;
        private boolean isInWishList_;
        private boolean isLiked_;
        private boolean isLoading_;
        private boolean isPlayable_;
        private boolean isResolvableParticipant_;
        private boolean isSharable_;
        private boolean isSteerable_;
        private boolean isStreamingContent_;
        private boolean languageOptionsAvailable_;
        private long legacyUniqueIdentifier_;
        private Object localizedContentRating_;
        private Object localizedDurationString_;
        private long lyricsAdamID_;
        private boolean lyricsAvailable_;
        private Object lyricsURL_;
        private int mediaSubType_;
        private int mediaType_;
        private AbstractC17989h nowPlayingInfoData_;
        private int numberOfSections_;
        private Object participantIdentifier_;
        private Object participantName_;
        private int playCount_;
        private float playbackProgress_;
        private float playbackRate_;
        private int playlistTraits_;
        private int playlistType_;
        private C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> preferredFormatBuilder_;
        private AudioFormatProtobuf preferredFormat_;
        private Object profileIdentifier_;
        private AbstractC17989h purchaseInfoData_;
        private long radioStationIdentifier_;
        private Object radioStationName_;
        private Object radioStationString_;
        private int radioStationType_;
        private double releaseDate_;
        private long reportingAdamID_;
        private int seasonNumber_;
        private Object seriesName_;
        private Object serviceIdentifier_;
        private int songTraits_;
        private double startTime_;
        private Object subtitle_;
        private Object title_;
        private int totalDiscCount_;
        private int totalTrackCount_;
        private Object trackArtistName_;
        private int trackNumber_;
        private AbstractC17989h userInfoData_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                contentItemMetadataProtobuf.title_ = this.title_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                contentItemMetadataProtobuf.subtitle_ = this.subtitle_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                contentItemMetadataProtobuf.isContainer_ = this.isContainer_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                contentItemMetadataProtobuf.isPlayable_ = this.isPlayable_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                contentItemMetadataProtobuf.playbackProgress_ = this.playbackProgress_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                contentItemMetadataProtobuf.albumName_ = this.albumName_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                contentItemMetadataProtobuf.trackArtistName_ = this.trackArtistName_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                contentItemMetadataProtobuf.albumArtistName_ = this.albumArtistName_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                contentItemMetadataProtobuf.directorName_ = this.directorName_;
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                contentItemMetadataProtobuf.seasonNumber_ = this.seasonNumber_;
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                contentItemMetadataProtobuf.episodeNumber_ = this.episodeNumber_;
                i10 |= 1024;
            }
            if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                contentItemMetadataProtobuf.releaseDate_ = this.releaseDate_;
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & 4096) != 0) {
                contentItemMetadataProtobuf.playCount_ = this.playCount_;
                i10 |= 4096;
            }
            if ((i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                contentItemMetadataProtobuf.duration_ = this.duration_;
                i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                contentItemMetadataProtobuf.localizedContentRating_ = this.localizedContentRating_;
                i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 32768) != 0) {
                contentItemMetadataProtobuf.isExplicitItem_ = this.isExplicitItem_;
                i10 |= 32768;
            }
            if ((i11 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                contentItemMetadataProtobuf.playlistType_ = this.playlistType_;
                i10 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 131072) != 0) {
                contentItemMetadataProtobuf.radioStationType_ = this.radioStationType_;
                i10 |= 131072;
            }
            if ((i11 & 262144) != 0) {
                contentItemMetadataProtobuf.artworkAvailable_ = this.artworkAvailable_;
                i10 |= 262144;
            }
            if ((i11 & 524288) != 0) {
                contentItemMetadataProtobuf.infoAvailable_ = this.infoAvailable_;
                i10 |= 524288;
            }
            if ((i11 & 1048576) != 0) {
                contentItemMetadataProtobuf.languageOptionsAvailable_ = this.languageOptionsAvailable_;
                i10 |= 1048576;
            }
            if ((i11 & 2097152) != 0) {
                contentItemMetadataProtobuf.numberOfSections_ = this.numberOfSections_;
                i10 |= 2097152;
            }
            if ((i11 & 4194304) != 0) {
                contentItemMetadataProtobuf.lyricsAvailable_ = this.lyricsAvailable_;
                i10 |= 4194304;
            }
            if ((i11 & 8388608) != 0) {
                contentItemMetadataProtobuf.editingStyleFlags_ = this.editingStyleFlags_;
                i10 |= 8388608;
            }
            if ((i11 & 16777216) != 0) {
                contentItemMetadataProtobuf.isStreamingContent_ = this.isStreamingContent_;
                i10 |= 16777216;
            }
            if ((i11 & 33554432) != 0) {
                contentItemMetadataProtobuf.isCurrentlyPlaying_ = this.isCurrentlyPlaying_;
                i10 |= 33554432;
            }
            if ((i11 & 67108864) != 0) {
                contentItemMetadataProtobuf.collectionIdentifier_ = this.collectionIdentifier_;
                i10 |= 67108864;
            }
            if ((i11 & 134217728) != 0) {
                contentItemMetadataProtobuf.profileIdentifier_ = this.profileIdentifier_;
                i10 |= 134217728;
            }
            if ((i11 & 268435456) != 0) {
                contentItemMetadataProtobuf.startTime_ = this.startTime_;
                i10 |= 268435456;
            }
            if ((536870912 & i11) != 0) {
                contentItemMetadataProtobuf.artworkMIMEType_ = this.artworkMIMEType_;
                i10 |= 536870912;
            }
            if ((1073741824 & i11) != 0) {
                contentItemMetadataProtobuf.assetURLString_ = this.assetURLString_;
                i10 |= C16311C.BUFFER_FLAG_ENCRYPTED;
            }
            if ((i11 & Integer.MIN_VALUE) != 0) {
                contentItemMetadataProtobuf.composer_ = this.composer_;
                i10 |= Integer.MIN_VALUE;
            }
            contentItemMetadataProtobuf.bitField0_ |= i10;
        }

        private void buildPartial1(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            int i10;
            int i11 = this.bitField1_;
            if ((i11 & 1) != 0) {
                contentItemMetadataProtobuf.discNumber_ = this.discNumber_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                contentItemMetadataProtobuf.elapsedTime_ = this.elapsedTime_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                contentItemMetadataProtobuf.genre_ = this.genre_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                contentItemMetadataProtobuf.isAlwaysLive_ = this.isAlwaysLive_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                contentItemMetadataProtobuf.playbackRate_ = this.playbackRate_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                contentItemMetadataProtobuf.chapterCount_ = this.chapterCount_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                contentItemMetadataProtobuf.totalDiscCount_ = this.totalDiscCount_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                contentItemMetadataProtobuf.totalTrackCount_ = this.totalTrackCount_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                contentItemMetadataProtobuf.trackNumber_ = this.trackNumber_;
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                contentItemMetadataProtobuf.contentIdentifier_ = this.contentIdentifier_;
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                contentItemMetadataProtobuf.isSharable_ = this.isSharable_;
                i10 |= 1024;
            }
            if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                contentItemMetadataProtobuf.isLiked_ = this.isLiked_;
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & 4096) != 0) {
                contentItemMetadataProtobuf.isInWishList_ = this.isInWishList_;
                i10 |= 4096;
            }
            if ((i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                contentItemMetadataProtobuf.radioStationIdentifier_ = this.radioStationIdentifier_;
                i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                contentItemMetadataProtobuf.radioStationName_ = this.radioStationName_;
                i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 32768) != 0) {
                contentItemMetadataProtobuf.radioStationString_ = this.radioStationString_;
                i10 |= 32768;
            }
            if ((i11 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                contentItemMetadataProtobuf.iTunesStoreIdentifier_ = this.iTunesStoreIdentifier_;
                i10 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 131072) != 0) {
                contentItemMetadataProtobuf.iTunesStoreSubscriptionIdentifier_ = this.iTunesStoreSubscriptionIdentifier_;
                i10 |= 131072;
            }
            if ((i11 & 262144) != 0) {
                contentItemMetadataProtobuf.iTunesStoreArtistIdentifier_ = this.iTunesStoreArtistIdentifier_;
                i10 |= 262144;
            }
            if ((i11 & 524288) != 0) {
                contentItemMetadataProtobuf.iTunesStoreAlbumIdentifier_ = this.iTunesStoreAlbumIdentifier_;
                i10 |= 524288;
            }
            if ((i11 & 1048576) != 0) {
                contentItemMetadataProtobuf.purchaseInfoData_ = this.purchaseInfoData_;
                i10 |= 1048576;
            }
            if ((i11 & 2097152) != 0) {
                contentItemMetadataProtobuf.defaultPlaybackRate_ = this.defaultPlaybackRate_;
                i10 |= 2097152;
            }
            if ((i11 & 4194304) != 0) {
                contentItemMetadataProtobuf.downloadState_ = this.downloadState_;
                i10 |= 4194304;
            }
            if ((i11 & 8388608) != 0) {
                contentItemMetadataProtobuf.downloadProgress_ = this.downloadProgress_;
                i10 |= 8388608;
            }
            if ((i11 & 16777216) != 0) {
                contentItemMetadataProtobuf.appMetricsData_ = this.appMetricsData_;
                i10 |= 16777216;
            }
            if ((i11 & 33554432) != 0) {
                contentItemMetadataProtobuf.seriesName_ = this.seriesName_;
                i10 |= 33554432;
            }
            if ((i11 & 67108864) != 0) {
                contentItemMetadataProtobuf.mediaType_ = this.mediaType_;
                i10 |= 67108864;
            }
            if ((i11 & 134217728) != 0) {
                contentItemMetadataProtobuf.mediaSubType_ = this.mediaSubType_;
                i10 |= 134217728;
            }
            if ((i11 & 268435456) != 0) {
                contentItemMetadataProtobuf.nowPlayingInfoData_ = this.nowPlayingInfoData_;
                i10 |= 268435456;
            }
            if ((536870912 & i11) != 0) {
                contentItemMetadataProtobuf.userInfoData_ = this.userInfoData_;
                i10 |= 536870912;
            }
            if ((1073741824 & i11) != 0) {
                contentItemMetadataProtobuf.isSteerable_ = this.isSteerable_;
                i10 |= C16311C.BUFFER_FLAG_ENCRYPTED;
            }
            if ((i11 & Integer.MIN_VALUE) != 0) {
                contentItemMetadataProtobuf.artworkURL_ = this.artworkURL_;
                i10 |= Integer.MIN_VALUE;
            }
            contentItemMetadataProtobuf.bitField1_ |= i10;
        }

        private void buildPartial2(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            int i10;
            int i11 = this.bitField2_;
            if ((i11 & 1) != 0) {
                contentItemMetadataProtobuf.lyricsURL_ = this.lyricsURL_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                contentItemMetadataProtobuf.deviceSpecificUserInfoData_ = this.deviceSpecificUserInfoData_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                contentItemMetadataProtobuf.collectionInfoData_ = this.collectionInfoData_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                contentItemMetadataProtobuf.elapsedTimeTimestamp_ = this.elapsedTimeTimestamp_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                contentItemMetadataProtobuf.inferredTimestamp_ = this.inferredTimestamp_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                contentItemMetadataProtobuf.serviceIdentifier_ = this.serviceIdentifier_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                contentItemMetadataProtobuf.artworkDataWidthDeprecated_ = this.artworkDataWidthDeprecated_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                contentItemMetadataProtobuf.artworkDataHeightDeprecated_ = this.artworkDataHeightDeprecated_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                contentItemMetadataProtobuf.currentPlaybackDateData_ = this.currentPlaybackDateData_;
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                contentItemMetadataProtobuf.artworkIdentifier_ = this.artworkIdentifier_;
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                contentItemMetadataProtobuf.isLoading_ = this.isLoading_;
                i10 |= 1024;
            }
            if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                contentItemMetadataProtobuf.artworkURLTemplatesData_ = this.artworkURLTemplatesData_;
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & 4096) != 0) {
                contentItemMetadataProtobuf.legacyUniqueIdentifier_ = this.legacyUniqueIdentifier_;
                i10 |= 4096;
            }
            if ((i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                contentItemMetadataProtobuf.episodeType_ = this.episodeType_;
                i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                contentItemMetadataProtobuf.artworkFileURL_ = this.artworkFileURL_;
                i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 32768) != 0) {
                contentItemMetadataProtobuf.brandIdentifier_ = this.brandIdentifier_;
                i10 |= 32768;
            }
            if ((i11 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                contentItemMetadataProtobuf.localizedDurationString_ = this.localizedDurationString_;
                i10 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 131072) != 0) {
                contentItemMetadataProtobuf.albumYear_ = this.albumYear_;
                i10 |= 131072;
            }
            if ((i11 & 262144) != 0) {
                contentItemMetadataProtobuf.songTraits_ = this.songTraits_;
                i10 |= 262144;
            }
            if ((i11 & 524288) != 0) {
                contentItemMetadataProtobuf.albumTraits_ = this.albumTraits_;
                i10 |= 524288;
            }
            if ((i11 & 1048576) != 0) {
                contentItemMetadataProtobuf.playlistTraits_ = this.playlistTraits_;
                i10 |= 1048576;
            }
            if ((i11 & 2097152) != 0) {
                C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.preferredFormatBuilder_;
                contentItemMetadataProtobuf.preferredFormat_ = c17934c0 == null ? this.preferredFormat_ : (AudioFormatProtobuf) c17934c0.m23146b();
                i10 |= 2097152;
            }
            if ((i11 & 4194304) != 0) {
                C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c1 = this.activeFormatBuilder_;
                contentItemMetadataProtobuf.activeFormat_ = c17934c1 == null ? this.activeFormat_ : (AudioFormatProtobuf) c17934c1.m23146b();
                i10 |= 4194304;
            }
            if ((i11 & 8388608) != 0) {
                contentItemMetadataProtobuf.activeFormatJustification_ = this.activeFormatJustification_;
                i10 |= 8388608;
            }
            if ((i11 & 16777216) != 0) {
                contentItemMetadataProtobuf.formatTierPreference_ = this.formatTierPreference_;
                i10 |= 16777216;
            }
            if ((i11 & 33554432) != 0) {
                C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> c17934c2 = this.audioRouteBuilder_;
                contentItemMetadataProtobuf.audioRoute_ = c17934c2 == null ? this.audioRoute_ : (AudioRouteProtobuf) c17934c2.m23146b();
                i10 |= 33554432;
            }
            if ((i11 & 134217728) != 0) {
                contentItemMetadataProtobuf.isAdvertisement_ = this.isAdvertisement_;
                i10 |= 67108864;
            }
            if ((i11 & 268435456) != 0) {
                contentItemMetadataProtobuf.hasAlternativeFormats_ = this.hasAlternativeFormats_;
                i10 |= 134217728;
            }
            if ((i11 & 536870912) != 0) {
                contentItemMetadataProtobuf.participantName_ = this.participantName_;
                i10 |= 268435456;
            }
            if ((1073741824 & i11) != 0) {
                contentItemMetadataProtobuf.participantIdentifier_ = this.participantIdentifier_;
                i10 |= 536870912;
            }
            if ((i11 & Integer.MIN_VALUE) != 0) {
                contentItemMetadataProtobuf.classicalWork_ = this.classicalWork_;
                i10 |= C16311C.BUFFER_FLAG_ENCRYPTED;
            }
            contentItemMetadataProtobuf.bitField2_ |= i10;
        }

        private void buildPartial3(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            int i10;
            int i11 = this.bitField3_;
            int i12 = 0;
            if ((i11 & 1) != 0) {
                contentItemMetadataProtobuf.reportingAdamID_ = this.reportingAdamID_;
                i10 = Integer.MIN_VALUE;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                contentItemMetadataProtobuf.lyricsAdamID_ = this.lyricsAdamID_;
                i12 = 1;
            }
            if ((i11 & 4) != 0) {
                contentItemMetadataProtobuf.iTunesStoreAlbumArtistIdentifier_ = this.iTunesStoreAlbumArtistIdentifier_;
                i12 |= 2;
            }
            if ((i11 & 8) != 0) {
                contentItemMetadataProtobuf.durationStringLocalizationKey_ = this.durationStringLocalizationKey_;
                i12 |= 4;
            }
            if ((i11 & 16) != 0) {
                contentItemMetadataProtobuf.isResolvableParticipant_ = this.isResolvableParticipant_;
                i12 |= 8;
            }
            if ((i11 & 32) != 0) {
                contentItemMetadataProtobuf.internationalStandardRecordingCode_ = this.internationalStandardRecordingCode_;
                i12 |= 16;
            }
            contentItemMetadataProtobuf.bitField2_ |= i10;
            contentItemMetadataProtobuf.bitField3_ |= i12;
        }

        private void buildPartialRepeatedFields(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 != null) {
                contentItemMetadataProtobuf.alternativeFormats_ = c18026z0.m23998g();
                return;
            }
            if ((this.bitField2_ & 67108864) != 0) {
                this.alternativeFormats_ = Collections.unmodifiableList(this.alternativeFormats_);
                this.bitField2_ &= -67108865;
            }
            contentItemMetadataProtobuf.alternativeFormats_ = this.alternativeFormats_;
        }

        private void ensureAlternativeFormatsIsMutable() {
            if ((this.bitField2_ & 67108864) == 0) {
                this.alternativeFormats_ = new ArrayList(this.alternativeFormats_);
                this.bitField2_ |= 67108864;
            }
        }

        private C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> getActiveFormatFieldBuilder() {
            if (this.activeFormatBuilder_ == null) {
                this.activeFormatBuilder_ = new C17934C0<>(getActiveFormat(), getParentForChildren(), isClean());
                this.activeFormat_ = null;
            }
            return this.activeFormatBuilder_;
        }

        private C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> getAlternativeFormatsFieldBuilder() {
            if (this.alternativeFormatsBuilder_ == null) {
                this.alternativeFormatsBuilder_ = new C18026z0<>(this.alternativeFormats_, (this.bitField2_ & 67108864) != 0, getParentForChildren(), isClean());
                this.alternativeFormats_ = null;
            }
            return this.alternativeFormatsBuilder_;
        }

        private C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> getAudioRouteFieldBuilder() {
            if (this.audioRouteBuilder_ == null) {
                this.audioRouteBuilder_ = new C17934C0<>(getAudioRoute(), getParentForChildren(), isClean());
                this.audioRoute_ = null;
            }
            return this.audioRouteBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRContentItemProto.internal_static_ContentItemMetadataProtobuf_descriptor;
        }

        private C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> getPreferredFormatFieldBuilder() {
            if (this.preferredFormatBuilder_ == null) {
                this.preferredFormatBuilder_ = new C17934C0<>(getPreferredFormat(), getParentForChildren(), isClean());
                this.preferredFormat_ = null;
            }
            return this.preferredFormatBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getPreferredFormatFieldBuilder();
                getActiveFormatFieldBuilder();
                getAudioRouteFieldBuilder();
                getAlternativeFormatsFieldBuilder();
            }
        }

        public Builder addAllAlternativeFormats(Iterable<? extends AudioFormatProtobuf> iterable) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureAlternativeFormatsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.alternativeFormats_);
            onChanged();
            return this;
        }

        public Builder addAlternativeFormats(AudioFormatProtobuf audioFormatProtobuf) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(audioFormatProtobuf);
                return this;
            }
            audioFormatProtobuf.getClass();
            ensureAlternativeFormatsIsMutable();
            this.alternativeFormats_.add(audioFormatProtobuf);
            onChanged();
            return this;
        }

        public AudioFormatProtobuf.Builder addAlternativeFormatsBuilder() {
            return (AudioFormatProtobuf.Builder) getAlternativeFormatsFieldBuilder().m23995d(AudioFormatProtobuf.getDefaultInstance());
        }

        public Builder clearActiveFormat() {
            this.bitField2_ &= -4194305;
            this.activeFormat_ = null;
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.activeFormatBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.activeFormatBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearActiveFormatJustification() {
            this.bitField2_ &= -8388609;
            this.activeFormatJustification_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAlbumArtistName() {
            this.albumArtistName_ = ContentItemMetadataProtobuf.getDefaultInstance().getAlbumArtistName();
            this.bitField0_ &= -129;
            onChanged();
            return this;
        }

        public Builder clearAlbumName() {
            this.albumName_ = ContentItemMetadataProtobuf.getDefaultInstance().getAlbumName();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearAlbumTraits() {
            this.bitField2_ &= -524289;
            this.albumTraits_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAlbumYear() {
            this.albumYear_ = ContentItemMetadataProtobuf.getDefaultInstance().getAlbumYear();
            this.bitField2_ &= -131073;
            onChanged();
            return this;
        }

        public Builder clearAlternativeFormats() {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.alternativeFormats_ = Collections.EMPTY_LIST;
            this.bitField2_ &= -67108865;
            onChanged();
            return this;
        }

        public Builder clearAppMetricsData() {
            this.bitField1_ &= -16777217;
            this.appMetricsData_ = ContentItemMetadataProtobuf.getDefaultInstance().getAppMetricsData();
            onChanged();
            return this;
        }

        public Builder clearArtworkAvailable() {
            this.bitField0_ &= -262145;
            this.artworkAvailable_ = false;
            onChanged();
            return this;
        }

        public Builder clearArtworkDataHeightDeprecated() {
            this.bitField2_ &= -129;
            this.artworkDataHeightDeprecated_ = 0;
            onChanged();
            return this;
        }

        public Builder clearArtworkDataWidthDeprecated() {
            this.bitField2_ &= -65;
            this.artworkDataWidthDeprecated_ = 0;
            onChanged();
            return this;
        }

        public Builder clearArtworkFileURL() {
            this.artworkFileURL_ = ContentItemMetadataProtobuf.getDefaultInstance().getArtworkFileURL();
            this.bitField2_ &= -16385;
            onChanged();
            return this;
        }

        public Builder clearArtworkIdentifier() {
            this.artworkIdentifier_ = ContentItemMetadataProtobuf.getDefaultInstance().getArtworkIdentifier();
            this.bitField2_ &= -513;
            onChanged();
            return this;
        }

        public Builder clearArtworkMIMEType() {
            this.artworkMIMEType_ = ContentItemMetadataProtobuf.getDefaultInstance().getArtworkMIMEType();
            this.bitField0_ &= -536870913;
            onChanged();
            return this;
        }

        public Builder clearArtworkURL() {
            this.artworkURL_ = ContentItemMetadataProtobuf.getDefaultInstance().getArtworkURL();
            this.bitField1_ &= Log.LOG_LEVEL_OFF;
            onChanged();
            return this;
        }

        public Builder clearArtworkURLTemplatesData() {
            this.bitField2_ &= -2049;
            this.artworkURLTemplatesData_ = ContentItemMetadataProtobuf.getDefaultInstance().getArtworkURLTemplatesData();
            onChanged();
            return this;
        }

        public Builder clearAssetURLString() {
            this.assetURLString_ = ContentItemMetadataProtobuf.getDefaultInstance().getAssetURLString();
            this.bitField0_ &= -1073741825;
            onChanged();
            return this;
        }

        public Builder clearAudioRoute() {
            this.bitField2_ &= -33554433;
            this.audioRoute_ = null;
            C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> c17934c0 = this.audioRouteBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.audioRouteBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearBrandIdentifier() {
            this.brandIdentifier_ = ContentItemMetadataProtobuf.getDefaultInstance().getBrandIdentifier();
            this.bitField2_ &= -32769;
            onChanged();
            return this;
        }

        public Builder clearChapterCount() {
            this.bitField1_ &= -33;
            this.chapterCount_ = 0;
            onChanged();
            return this;
        }

        public Builder clearClassicalWork() {
            this.classicalWork_ = ContentItemMetadataProtobuf.getDefaultInstance().getClassicalWork();
            this.bitField2_ &= Log.LOG_LEVEL_OFF;
            onChanged();
            return this;
        }

        public Builder clearCollectionIdentifier() {
            this.collectionIdentifier_ = ContentItemMetadataProtobuf.getDefaultInstance().getCollectionIdentifier();
            this.bitField0_ &= -67108865;
            onChanged();
            return this;
        }

        public Builder clearCollectionInfoData() {
            this.bitField2_ &= -5;
            this.collectionInfoData_ = ContentItemMetadataProtobuf.getDefaultInstance().getCollectionInfoData();
            onChanged();
            return this;
        }

        public Builder clearComposer() {
            this.composer_ = ContentItemMetadataProtobuf.getDefaultInstance().getComposer();
            this.bitField0_ &= Log.LOG_LEVEL_OFF;
            onChanged();
            return this;
        }

        public Builder clearContentIdentifier() {
            this.contentIdentifier_ = ContentItemMetadataProtobuf.getDefaultInstance().getContentIdentifier();
            this.bitField1_ &= -513;
            onChanged();
            return this;
        }

        public Builder clearCurrentPlaybackDateData() {
            this.bitField2_ &= -257;
            this.currentPlaybackDateData_ = ContentItemMetadataProtobuf.getDefaultInstance().getCurrentPlaybackDateData();
            onChanged();
            return this;
        }

        public Builder clearDefaultPlaybackRate() {
            this.bitField1_ &= -2097153;
            this.defaultPlaybackRate_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearDeviceSpecificUserInfoData() {
            this.bitField2_ &= -3;
            this.deviceSpecificUserInfoData_ = ContentItemMetadataProtobuf.getDefaultInstance().getDeviceSpecificUserInfoData();
            onChanged();
            return this;
        }

        public Builder clearDirectorName() {
            this.directorName_ = ContentItemMetadataProtobuf.getDefaultInstance().getDirectorName();
            this.bitField0_ &= -257;
            onChanged();
            return this;
        }

        public Builder clearDiscNumber() {
            this.bitField1_ &= -2;
            this.discNumber_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDownloadProgress() {
            this.bitField1_ &= -8388609;
            this.downloadProgress_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearDownloadState() {
            this.bitField1_ &= -4194305;
            this.downloadState_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDuration() {
            this.bitField0_ &= -8193;
            this.duration_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearDurationStringLocalizationKey() {
            this.durationStringLocalizationKey_ = ContentItemMetadataProtobuf.getDefaultInstance().getDurationStringLocalizationKey();
            this.bitField3_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearEditingStyleFlags() {
            this.bitField0_ &= -8388609;
            this.editingStyleFlags_ = 0;
            onChanged();
            return this;
        }

        public Builder clearElapsedTime() {
            this.bitField1_ &= -3;
            this.elapsedTime_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearElapsedTimeTimestamp() {
            this.bitField2_ &= -9;
            this.elapsedTimeTimestamp_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearEpisodeNumber() {
            this.bitField0_ &= -1025;
            this.episodeNumber_ = 0;
            onChanged();
            return this;
        }

        public Builder clearEpisodeType() {
            this.bitField2_ &= -8193;
            this.episodeType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearFormatTierPreference() {
            this.bitField2_ &= -16777217;
            this.formatTierPreference_ = 1;
            onChanged();
            return this;
        }

        public Builder clearGenre() {
            this.genre_ = ContentItemMetadataProtobuf.getDefaultInstance().getGenre();
            this.bitField1_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearHasAlternativeFormats() {
            this.bitField2_ &= -268435457;
            this.hasAlternativeFormats_ = false;
            onChanged();
            return this;
        }

        public Builder clearITunesStoreAlbumArtistIdentifier() {
            this.bitField3_ &= -5;
            this.iTunesStoreAlbumArtistIdentifier_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearITunesStoreAlbumIdentifier() {
            this.bitField1_ &= -524289;
            this.iTunesStoreAlbumIdentifier_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearITunesStoreArtistIdentifier() {
            this.bitField1_ &= -262145;
            this.iTunesStoreArtistIdentifier_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearITunesStoreIdentifier() {
            this.bitField1_ &= -65537;
            this.iTunesStoreIdentifier_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearITunesStoreSubscriptionIdentifier() {
            this.bitField1_ &= -131073;
            this.iTunesStoreSubscriptionIdentifier_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearInferredTimestamp() {
            this.bitField2_ &= -17;
            this.inferredTimestamp_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearInfoAvailable() {
            this.bitField0_ &= -524289;
            this.infoAvailable_ = false;
            onChanged();
            return this;
        }

        public Builder clearInternationalStandardRecordingCode() {
            this.internationalStandardRecordingCode_ = ContentItemMetadataProtobuf.getDefaultInstance().getInternationalStandardRecordingCode();
            this.bitField3_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearIsAdvertisement() {
            this.bitField2_ &= -134217729;
            this.isAdvertisement_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsAlwaysLive() {
            this.bitField1_ &= -9;
            this.isAlwaysLive_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsContainer() {
            this.bitField0_ &= -5;
            this.isContainer_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsCurrentlyPlaying() {
            this.bitField0_ &= -33554433;
            this.isCurrentlyPlaying_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsExplicitItem() {
            this.bitField0_ &= -32769;
            this.isExplicitItem_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsInWishList() {
            this.bitField1_ &= -4097;
            this.isInWishList_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsLiked() {
            this.bitField1_ &= -2049;
            this.isLiked_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsLoading() {
            this.bitField2_ &= -1025;
            this.isLoading_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsPlayable() {
            this.bitField0_ &= -9;
            this.isPlayable_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsResolvableParticipant() {
            this.bitField3_ &= -17;
            this.isResolvableParticipant_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsSharable() {
            this.bitField1_ &= -1025;
            this.isSharable_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsSteerable() {
            this.bitField1_ &= -1073741825;
            this.isSteerable_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsStreamingContent() {
            this.bitField0_ &= -16777217;
            this.isStreamingContent_ = false;
            onChanged();
            return this;
        }

        public Builder clearLanguageOptionsAvailable() {
            this.bitField0_ &= -1048577;
            this.languageOptionsAvailable_ = false;
            onChanged();
            return this;
        }

        public Builder clearLegacyUniqueIdentifier() {
            this.bitField2_ &= -4097;
            this.legacyUniqueIdentifier_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearLocalizedContentRating() {
            this.localizedContentRating_ = ContentItemMetadataProtobuf.getDefaultInstance().getLocalizedContentRating();
            this.bitField0_ &= -16385;
            onChanged();
            return this;
        }

        public Builder clearLocalizedDurationString() {
            this.localizedDurationString_ = ContentItemMetadataProtobuf.getDefaultInstance().getLocalizedDurationString();
            this.bitField2_ &= -65537;
            onChanged();
            return this;
        }

        public Builder clearLyricsAdamID() {
            this.bitField3_ &= -3;
            this.lyricsAdamID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearLyricsAvailable() {
            this.bitField0_ &= -4194305;
            this.lyricsAvailable_ = false;
            onChanged();
            return this;
        }

        public Builder clearLyricsURL() {
            this.lyricsURL_ = ContentItemMetadataProtobuf.getDefaultInstance().getLyricsURL();
            this.bitField2_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearMediaSubType() {
            this.bitField1_ &= -134217729;
            this.mediaSubType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearMediaType() {
            this.bitField1_ &= -67108865;
            this.mediaType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearNowPlayingInfoData() {
            this.bitField1_ &= -268435457;
            this.nowPlayingInfoData_ = ContentItemMetadataProtobuf.getDefaultInstance().getNowPlayingInfoData();
            onChanged();
            return this;
        }

        public Builder clearNumberOfSections() {
            this.bitField0_ &= -2097153;
            this.numberOfSections_ = 0;
            onChanged();
            return this;
        }

        public Builder clearParticipantIdentifier() {
            this.participantIdentifier_ = ContentItemMetadataProtobuf.getDefaultInstance().getParticipantIdentifier();
            this.bitField2_ &= -1073741825;
            onChanged();
            return this;
        }

        public Builder clearParticipantName() {
            this.participantName_ = ContentItemMetadataProtobuf.getDefaultInstance().getParticipantName();
            this.bitField2_ &= -536870913;
            onChanged();
            return this;
        }

        public Builder clearPlayCount() {
            this.bitField0_ &= -4097;
            this.playCount_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPlaybackProgress() {
            this.bitField0_ &= -17;
            this.playbackProgress_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearPlaybackRate() {
            this.bitField1_ &= -17;
            this.playbackRate_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearPlaylistTraits() {
            this.bitField2_ &= -1048577;
            this.playlistTraits_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPlaylistType() {
            this.bitField0_ &= -65537;
            this.playlistType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPreferredFormat() {
            this.bitField2_ &= -2097153;
            this.preferredFormat_ = null;
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.preferredFormatBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.preferredFormatBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearProfileIdentifier() {
            this.profileIdentifier_ = ContentItemMetadataProtobuf.getDefaultInstance().getProfileIdentifier();
            this.bitField0_ &= -134217729;
            onChanged();
            return this;
        }

        public Builder clearPurchaseInfoData() {
            this.bitField1_ &= -1048577;
            this.purchaseInfoData_ = ContentItemMetadataProtobuf.getDefaultInstance().getPurchaseInfoData();
            onChanged();
            return this;
        }

        public Builder clearRadioStationIdentifier() {
            this.bitField1_ &= -8193;
            this.radioStationIdentifier_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearRadioStationName() {
            this.radioStationName_ = ContentItemMetadataProtobuf.getDefaultInstance().getRadioStationName();
            this.bitField1_ &= -16385;
            onChanged();
            return this;
        }

        public Builder clearRadioStationString() {
            this.radioStationString_ = ContentItemMetadataProtobuf.getDefaultInstance().getRadioStationString();
            this.bitField1_ &= -32769;
            onChanged();
            return this;
        }

        public Builder clearRadioStationType() {
            this.bitField0_ &= -131073;
            this.radioStationType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearReleaseDate() {
            this.bitField0_ &= -2049;
            this.releaseDate_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearReportingAdamID() {
            this.bitField3_ &= -2;
            this.reportingAdamID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearSeasonNumber() {
            this.bitField0_ &= -513;
            this.seasonNumber_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSeriesName() {
            this.seriesName_ = ContentItemMetadataProtobuf.getDefaultInstance().getSeriesName();
            this.bitField1_ &= -33554433;
            onChanged();
            return this;
        }

        public Builder clearServiceIdentifier() {
            this.serviceIdentifier_ = ContentItemMetadataProtobuf.getDefaultInstance().getServiceIdentifier();
            this.bitField2_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearSongTraits() {
            this.bitField2_ &= -262145;
            this.songTraits_ = 0;
            onChanged();
            return this;
        }

        public Builder clearStartTime() {
            this.bitField0_ &= -268435457;
            this.startTime_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearSubtitle() {
            this.subtitle_ = ContentItemMetadataProtobuf.getDefaultInstance().getSubtitle();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearTitle() {
            this.title_ = ContentItemMetadataProtobuf.getDefaultInstance().getTitle();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearTotalDiscCount() {
            this.bitField1_ &= -65;
            this.totalDiscCount_ = 0;
            onChanged();
            return this;
        }

        public Builder clearTotalTrackCount() {
            this.bitField1_ &= -129;
            this.totalTrackCount_ = 0;
            onChanged();
            return this;
        }

        public Builder clearTrackArtistName() {
            this.trackArtistName_ = ContentItemMetadataProtobuf.getDefaultInstance().getTrackArtistName();
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }

        public Builder clearTrackNumber() {
            this.bitField1_ &= -257;
            this.trackNumber_ = 0;
            onChanged();
            return this;
        }

        public Builder clearUserInfoData() {
            this.bitField1_ &= -536870913;
            this.userInfoData_ = ContentItemMetadataProtobuf.getDefaultInstance().getUserInfoData();
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioFormatProtobuf getActiveFormat() {
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.activeFormatBuilder_;
            if (c17934c0 != null) {
                return (AudioFormatProtobuf) c17934c0.m23149e();
            }
            AudioFormatProtobuf audioFormatProtobuf = this.activeFormat_;
            return audioFormatProtobuf == null ? AudioFormatProtobuf.getDefaultInstance() : audioFormatProtobuf;
        }

        public AudioFormatProtobuf.Builder getActiveFormatBuilder() {
            this.bitField2_ |= 4194304;
            onChanged();
            return (AudioFormatProtobuf.Builder) getActiveFormatFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioFormatJustification getActiveFormatJustification() {
            AudioFormatJustification audioFormatJustificationForNumber = AudioFormatJustification.forNumber(this.activeFormatJustification_);
            return audioFormatJustificationForNumber == null ? AudioFormatJustification.AudioFormatJustification_Unknown : audioFormatJustificationForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioFormatProtobufOrBuilder getActiveFormatOrBuilder() {
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.activeFormatBuilder_;
            if (c17934c0 != null) {
                return (AudioFormatProtobufOrBuilder) c17934c0.m23150f();
            }
            AudioFormatProtobuf audioFormatProtobuf = this.activeFormat_;
            return audioFormatProtobuf == null ? AudioFormatProtobuf.getDefaultInstance() : audioFormatProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getAlbumArtistName() {
            Object obj = this.albumArtistName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.albumArtistName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getAlbumArtistNameBytes() {
            Object obj = this.albumArtistName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.albumArtistName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getAlbumName() {
            Object obj = this.albumName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.albumName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getAlbumNameBytes() {
            Object obj = this.albumName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.albumName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AlbumTrait getAlbumTraits() {
            AlbumTrait albumTraitForNumber = AlbumTrait.forNumber(this.albumTraits_);
            return albumTraitForNumber == null ? AlbumTrait.AlbumTrait_None : albumTraitForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getAlbumYear() {
            Object obj = this.albumYear_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.albumYear_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getAlbumYearBytes() {
            Object obj = this.albumYear_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.albumYear_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioFormatProtobuf getAlternativeFormats(int i10) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            return c18026z0 == null ? this.alternativeFormats_.get(i10) : (AudioFormatProtobuf) c18026z0.m24004m(i10, false);
        }

        public AudioFormatProtobuf.Builder getAlternativeFormatsBuilder(int i10) {
            return (AudioFormatProtobuf.Builder) getAlternativeFormatsFieldBuilder().m24002k(i10);
        }

        public List<AudioFormatProtobuf.Builder> getAlternativeFormatsBuilderList() {
            return getAlternativeFormatsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getAlternativeFormatsCount() {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            return c18026z0 == null ? this.alternativeFormats_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public List<AudioFormatProtobuf> getAlternativeFormatsList() {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.alternativeFormats_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioFormatProtobufOrBuilder getAlternativeFormatsOrBuilder(int i10) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            return c18026z0 == null ? this.alternativeFormats_.get(i10) : (AudioFormatProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public List<? extends AudioFormatProtobufOrBuilder> getAlternativeFormatsOrBuilderList() {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.alternativeFormats_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getAppMetricsData() {
            return this.appMetricsData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getArtworkAvailable() {
            return this.artworkAvailable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getArtworkDataHeightDeprecated() {
            return this.artworkDataHeightDeprecated_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getArtworkDataWidthDeprecated() {
            return this.artworkDataWidthDeprecated_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getArtworkFileURL() {
            Object obj = this.artworkFileURL_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.artworkFileURL_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getArtworkFileURLBytes() {
            Object obj = this.artworkFileURL_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.artworkFileURL_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getArtworkIdentifier() {
            Object obj = this.artworkIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.artworkIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getArtworkIdentifierBytes() {
            Object obj = this.artworkIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.artworkIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getArtworkMIMEType() {
            Object obj = this.artworkMIMEType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.artworkMIMEType_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getArtworkMIMETypeBytes() {
            Object obj = this.artworkMIMEType_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.artworkMIMEType_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getArtworkURL() {
            Object obj = this.artworkURL_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.artworkURL_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getArtworkURLBytes() {
            Object obj = this.artworkURL_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.artworkURL_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getArtworkURLTemplatesData() {
            return this.artworkURLTemplatesData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getAssetURLString() {
            Object obj = this.assetURLString_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.assetURLString_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getAssetURLStringBytes() {
            Object obj = this.assetURLString_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.assetURLString_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioRouteProtobuf getAudioRoute() {
            C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> c17934c0 = this.audioRouteBuilder_;
            if (c17934c0 != null) {
                return (AudioRouteProtobuf) c17934c0.m23149e();
            }
            AudioRouteProtobuf audioRouteProtobuf = this.audioRoute_;
            return audioRouteProtobuf == null ? AudioRouteProtobuf.getDefaultInstance() : audioRouteProtobuf;
        }

        public AudioRouteProtobuf.Builder getAudioRouteBuilder() {
            this.bitField2_ |= 33554432;
            onChanged();
            return (AudioRouteProtobuf.Builder) getAudioRouteFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioRouteProtobufOrBuilder getAudioRouteOrBuilder() {
            C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> c17934c0 = this.audioRouteBuilder_;
            if (c17934c0 != null) {
                return (AudioRouteProtobufOrBuilder) c17934c0.m23150f();
            }
            AudioRouteProtobuf audioRouteProtobuf = this.audioRoute_;
            return audioRouteProtobuf == null ? AudioRouteProtobuf.getDefaultInstance() : audioRouteProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getBrandIdentifier() {
            Object obj = this.brandIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.brandIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getBrandIdentifierBytes() {
            Object obj = this.brandIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.brandIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getChapterCount() {
            return this.chapterCount_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getClassicalWork() {
            Object obj = this.classicalWork_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.classicalWork_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getClassicalWorkBytes() {
            Object obj = this.classicalWork_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.classicalWork_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getCollectionIdentifier() {
            Object obj = this.collectionIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.collectionIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getCollectionIdentifierBytes() {
            Object obj = this.collectionIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.collectionIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getCollectionInfoData() {
            return this.collectionInfoData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getComposer() {
            Object obj = this.composer_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.composer_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getComposerBytes() {
            Object obj = this.composer_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.composer_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getContentIdentifier() {
            Object obj = this.contentIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.contentIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getContentIdentifierBytes() {
            Object obj = this.contentIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.contentIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getCurrentPlaybackDateData() {
            return this.currentPlaybackDateData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public float getDefaultPlaybackRate() {
            return this.defaultPlaybackRate_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_ContentItemMetadataProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getDeviceSpecificUserInfoData() {
            return this.deviceSpecificUserInfoData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getDirectorName() {
            Object obj = this.directorName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.directorName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getDirectorNameBytes() {
            Object obj = this.directorName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.directorName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getDiscNumber() {
            return this.discNumber_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public float getDownloadProgress() {
            return this.downloadProgress_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getDownloadState() {
            return this.downloadState_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public double getDuration() {
            return this.duration_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getDurationStringLocalizationKey() {
            Object obj = this.durationStringLocalizationKey_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.durationStringLocalizationKey_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getDurationStringLocalizationKeyBytes() {
            Object obj = this.durationStringLocalizationKey_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.durationStringLocalizationKey_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getEditingStyleFlags() {
            return this.editingStyleFlags_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public double getElapsedTime() {
            return this.elapsedTime_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public double getElapsedTimeTimestamp() {
            return this.elapsedTimeTimestamp_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getEpisodeNumber() {
            return this.episodeNumber_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getEpisodeType() {
            return this.episodeType_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioFormatTierPreference getFormatTierPreference() {
            AudioFormatTierPreference audioFormatTierPreferenceForNumber = AudioFormatTierPreference.forNumber(this.formatTierPreference_);
            return audioFormatTierPreferenceForNumber == null ? AudioFormatTierPreference.LowBandwidthStereo : audioFormatTierPreferenceForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getGenre() {
            Object obj = this.genre_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.genre_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getGenreBytes() {
            Object obj = this.genre_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.genre_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getHasAlternativeFormats() {
            return this.hasAlternativeFormats_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getITunesStoreAlbumArtistIdentifier() {
            return this.iTunesStoreAlbumArtistIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getITunesStoreAlbumIdentifier() {
            return this.iTunesStoreAlbumIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getITunesStoreArtistIdentifier() {
            return this.iTunesStoreArtistIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getITunesStoreIdentifier() {
            return this.iTunesStoreIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getITunesStoreSubscriptionIdentifier() {
            return this.iTunesStoreSubscriptionIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public double getInferredTimestamp() {
            return this.inferredTimestamp_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getInfoAvailable() {
            return this.infoAvailable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getInternationalStandardRecordingCode() {
            Object obj = this.internationalStandardRecordingCode_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.internationalStandardRecordingCode_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getInternationalStandardRecordingCodeBytes() {
            Object obj = this.internationalStandardRecordingCode_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.internationalStandardRecordingCode_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsAdvertisement() {
            return this.isAdvertisement_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsAlwaysLive() {
            return this.isAlwaysLive_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsContainer() {
            return this.isContainer_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsCurrentlyPlaying() {
            return this.isCurrentlyPlaying_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsExplicitItem() {
            return this.isExplicitItem_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsInWishList() {
            return this.isInWishList_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsLiked() {
            return this.isLiked_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsLoading() {
            return this.isLoading_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsPlayable() {
            return this.isPlayable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsResolvableParticipant() {
            return this.isResolvableParticipant_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsSharable() {
            return this.isSharable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsSteerable() {
            return this.isSteerable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getIsStreamingContent() {
            return this.isStreamingContent_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getLanguageOptionsAvailable() {
            return this.languageOptionsAvailable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getLegacyUniqueIdentifier() {
            return this.legacyUniqueIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getLocalizedContentRating() {
            Object obj = this.localizedContentRating_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.localizedContentRating_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getLocalizedContentRatingBytes() {
            Object obj = this.localizedContentRating_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.localizedContentRating_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getLocalizedDurationString() {
            Object obj = this.localizedDurationString_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.localizedDurationString_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getLocalizedDurationStringBytes() {
            Object obj = this.localizedDurationString_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.localizedDurationString_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getLyricsAdamID() {
            return this.lyricsAdamID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean getLyricsAvailable() {
            return this.lyricsAvailable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getLyricsURL() {
            Object obj = this.lyricsURL_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.lyricsURL_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getLyricsURLBytes() {
            Object obj = this.lyricsURL_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.lyricsURL_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getMediaSubType() {
            return this.mediaSubType_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getMediaType() {
            return this.mediaType_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getNowPlayingInfoData() {
            return this.nowPlayingInfoData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getNumberOfSections() {
            return this.numberOfSections_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getParticipantIdentifier() {
            Object obj = this.participantIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.participantIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getParticipantIdentifierBytes() {
            Object obj = this.participantIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.participantIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getParticipantName() {
            Object obj = this.participantName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.participantName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getParticipantNameBytes() {
            Object obj = this.participantName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.participantName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getPlayCount() {
            return this.playCount_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public float getPlaybackProgress() {
            return this.playbackProgress_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public float getPlaybackRate() {
            return this.playbackRate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public PlaylistTrait getPlaylistTraits() {
            PlaylistTrait playlistTraitForNumber = PlaylistTrait.forNumber(this.playlistTraits_);
            return playlistTraitForNumber == null ? PlaylistTrait.PlaylistTrait_None : playlistTraitForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getPlaylistType() {
            return this.playlistType_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioFormatProtobuf getPreferredFormat() {
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.preferredFormatBuilder_;
            if (c17934c0 != null) {
                return (AudioFormatProtobuf) c17934c0.m23149e();
            }
            AudioFormatProtobuf audioFormatProtobuf = this.preferredFormat_;
            return audioFormatProtobuf == null ? AudioFormatProtobuf.getDefaultInstance() : audioFormatProtobuf;
        }

        public AudioFormatProtobuf.Builder getPreferredFormatBuilder() {
            this.bitField2_ |= 2097152;
            onChanged();
            return (AudioFormatProtobuf.Builder) getPreferredFormatFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AudioFormatProtobufOrBuilder getPreferredFormatOrBuilder() {
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.preferredFormatBuilder_;
            if (c17934c0 != null) {
                return (AudioFormatProtobufOrBuilder) c17934c0.m23150f();
            }
            AudioFormatProtobuf audioFormatProtobuf = this.preferredFormat_;
            return audioFormatProtobuf == null ? AudioFormatProtobuf.getDefaultInstance() : audioFormatProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getProfileIdentifier() {
            Object obj = this.profileIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.profileIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getProfileIdentifierBytes() {
            Object obj = this.profileIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.profileIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getPurchaseInfoData() {
            return this.purchaseInfoData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getRadioStationIdentifier() {
            return this.radioStationIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getRadioStationName() {
            Object obj = this.radioStationName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.radioStationName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getRadioStationNameBytes() {
            Object obj = this.radioStationName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.radioStationName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getRadioStationString() {
            Object obj = this.radioStationString_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.radioStationString_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getRadioStationStringBytes() {
            Object obj = this.radioStationString_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.radioStationString_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getRadioStationType() {
            return this.radioStationType_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public double getReleaseDate() {
            return this.releaseDate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public long getReportingAdamID() {
            return this.reportingAdamID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getSeasonNumber() {
            return this.seasonNumber_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getSeriesName() {
            Object obj = this.seriesName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.seriesName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getSeriesNameBytes() {
            Object obj = this.seriesName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.seriesName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getServiceIdentifier() {
            Object obj = this.serviceIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.serviceIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getServiceIdentifierBytes() {
            Object obj = this.serviceIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.serviceIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public SongTrait getSongTraits() {
            SongTrait songTraitForNumber = SongTrait.forNumber(this.songTraits_);
            return songTraitForNumber == null ? SongTrait.SongTrait_None : songTraitForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public double getStartTime() {
            return this.startTime_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getSubtitle() {
            Object obj = this.subtitle_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.subtitle_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getSubtitleBytes() {
            Object obj = this.subtitle_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.subtitle_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getTitle() {
            Object obj = this.title_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.title_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getTitleBytes() {
            Object obj = this.title_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.title_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getTotalDiscCount() {
            return this.totalDiscCount_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getTotalTrackCount() {
            return this.totalTrackCount_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public String getTrackArtistName() {
            Object obj = this.trackArtistName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.trackArtistName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getTrackArtistNameBytes() {
            Object obj = this.trackArtistName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.trackArtistName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public int getTrackNumber() {
            return this.trackNumber_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public AbstractC17989h getUserInfoData() {
            return this.userInfoData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasActiveFormat() {
            return (this.bitField2_ & 4194304) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasActiveFormatJustification() {
            return (this.bitField2_ & 8388608) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasAlbumArtistName() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasAlbumName() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasAlbumTraits() {
            return (this.bitField2_ & 524288) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasAlbumYear() {
            return (this.bitField2_ & 131072) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasAppMetricsData() {
            return (this.bitField1_ & 16777216) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasArtworkAvailable() {
            return (this.bitField0_ & 262144) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasArtworkDataHeightDeprecated() {
            return (this.bitField2_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasArtworkDataWidthDeprecated() {
            return (this.bitField2_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasArtworkFileURL() {
            return (this.bitField2_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasArtworkIdentifier() {
            return (this.bitField2_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasArtworkMIMEType() {
            return (this.bitField0_ & 536870912) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasArtworkURL() {
            return (this.bitField1_ & Integer.MIN_VALUE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasArtworkURLTemplatesData() {
            return (this.bitField2_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasAssetURLString() {
            return (this.bitField0_ & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasAudioRoute() {
            return (this.bitField2_ & 33554432) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasBrandIdentifier() {
            return (this.bitField2_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasChapterCount() {
            return (this.bitField1_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasClassicalWork() {
            return (this.bitField2_ & Integer.MIN_VALUE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasCollectionIdentifier() {
            return (this.bitField0_ & 67108864) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasCollectionInfoData() {
            return (this.bitField2_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasComposer() {
            return (this.bitField0_ & Integer.MIN_VALUE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasContentIdentifier() {
            return (this.bitField1_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasCurrentPlaybackDateData() {
            return (this.bitField2_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasDefaultPlaybackRate() {
            return (this.bitField1_ & 2097152) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasDeviceSpecificUserInfoData() {
            return (this.bitField2_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasDirectorName() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasDiscNumber() {
            return (this.bitField1_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasDownloadProgress() {
            return (this.bitField1_ & 8388608) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasDownloadState() {
            return (this.bitField1_ & 4194304) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasDuration() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasDurationStringLocalizationKey() {
            return (this.bitField3_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasEditingStyleFlags() {
            return (this.bitField0_ & 8388608) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasElapsedTime() {
            return (this.bitField1_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasElapsedTimeTimestamp() {
            return (this.bitField2_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasEpisodeNumber() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasEpisodeType() {
            return (this.bitField2_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasFormatTierPreference() {
            return (this.bitField2_ & 16777216) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasGenre() {
            return (this.bitField1_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasHasAlternativeFormats() {
            return (this.bitField2_ & 268435456) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasITunesStoreAlbumArtistIdentifier() {
            return (this.bitField3_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasITunesStoreAlbumIdentifier() {
            return (this.bitField1_ & 524288) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasITunesStoreArtistIdentifier() {
            return (this.bitField1_ & 262144) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasITunesStoreIdentifier() {
            return (this.bitField1_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasITunesStoreSubscriptionIdentifier() {
            return (this.bitField1_ & 131072) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasInferredTimestamp() {
            return (this.bitField2_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasInfoAvailable() {
            return (this.bitField0_ & 524288) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasInternationalStandardRecordingCode() {
            return (this.bitField3_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsAdvertisement() {
            return (this.bitField2_ & 134217728) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsAlwaysLive() {
            return (this.bitField1_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsContainer() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsCurrentlyPlaying() {
            return (this.bitField0_ & 33554432) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsExplicitItem() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsInWishList() {
            return (this.bitField1_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsLiked() {
            return (this.bitField1_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsLoading() {
            return (this.bitField2_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsPlayable() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsResolvableParticipant() {
            return (this.bitField3_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsSharable() {
            return (this.bitField1_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsSteerable() {
            return (this.bitField1_ & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasIsStreamingContent() {
            return (this.bitField0_ & 16777216) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasLanguageOptionsAvailable() {
            return (this.bitField0_ & 1048576) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasLegacyUniqueIdentifier() {
            return (this.bitField2_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasLocalizedContentRating() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasLocalizedDurationString() {
            return (this.bitField2_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasLyricsAdamID() {
            return (this.bitField3_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasLyricsAvailable() {
            return (this.bitField0_ & 4194304) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasLyricsURL() {
            return (this.bitField2_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasMediaSubType() {
            return (this.bitField1_ & 134217728) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasMediaType() {
            return (this.bitField1_ & 67108864) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasNowPlayingInfoData() {
            return (this.bitField1_ & 268435456) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasNumberOfSections() {
            return (this.bitField0_ & 2097152) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasParticipantIdentifier() {
            return (this.bitField2_ & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasParticipantName() {
            return (this.bitField2_ & 536870912) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasPlayCount() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasPlaybackProgress() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasPlaybackRate() {
            return (this.bitField1_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasPlaylistTraits() {
            return (this.bitField2_ & 1048576) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasPlaylistType() {
            return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasPreferredFormat() {
            return (this.bitField2_ & 2097152) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasProfileIdentifier() {
            return (this.bitField0_ & 134217728) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasPurchaseInfoData() {
            return (this.bitField1_ & 1048576) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasRadioStationIdentifier() {
            return (this.bitField1_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasRadioStationName() {
            return (this.bitField1_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasRadioStationString() {
            return (this.bitField1_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasRadioStationType() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasReleaseDate() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasReportingAdamID() {
            return (this.bitField3_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasSeasonNumber() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasSeriesName() {
            return (this.bitField1_ & 33554432) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasServiceIdentifier() {
            return (this.bitField2_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasSongTraits() {
            return (this.bitField2_ & 262144) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasStartTime() {
            return (this.bitField0_ & 268435456) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasSubtitle() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasTitle() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasTotalDiscCount() {
            return (this.bitField1_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasTotalTrackCount() {
            return (this.bitField1_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasTrackArtistName() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasTrackNumber() {
            return (this.bitField1_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
        public boolean hasUserInfoData() {
            return (this.bitField1_ & 536870912) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRContentItemProto.internal_static_ContentItemMetadataProtobuf_fieldAccessorTable;
            fVar.m23256c(ContentItemMetadataProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeActiveFormat(AudioFormatProtobuf audioFormatProtobuf) {
            AudioFormatProtobuf audioFormatProtobuf2;
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.activeFormatBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(audioFormatProtobuf);
            } else if ((this.bitField2_ & 4194304) == 0 || (audioFormatProtobuf2 = this.activeFormat_) == null || audioFormatProtobuf2 == AudioFormatProtobuf.getDefaultInstance()) {
                this.activeFormat_ = audioFormatProtobuf;
            } else {
                getActiveFormatBuilder().mergeFrom(audioFormatProtobuf);
            }
            this.bitField2_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder mergeAudioRoute(AudioRouteProtobuf audioRouteProtobuf) {
            AudioRouteProtobuf audioRouteProtobuf2;
            C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> c17934c0 = this.audioRouteBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(audioRouteProtobuf);
            } else if ((this.bitField2_ & 33554432) == 0 || (audioRouteProtobuf2 = this.audioRoute_) == null || audioRouteProtobuf2 == AudioRouteProtobuf.getDefaultInstance()) {
                this.audioRoute_ = audioRouteProtobuf;
            } else {
                getAudioRouteBuilder().mergeFrom(audioRouteProtobuf);
            }
            this.bitField2_ |= 33554432;
            onChanged();
            return this;
        }

        public Builder mergePreferredFormat(AudioFormatProtobuf audioFormatProtobuf) {
            AudioFormatProtobuf audioFormatProtobuf2;
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.preferredFormatBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(audioFormatProtobuf);
            } else if ((this.bitField2_ & 2097152) == 0 || (audioFormatProtobuf2 = this.preferredFormat_) == null || audioFormatProtobuf2 == AudioFormatProtobuf.getDefaultInstance()) {
                this.preferredFormat_ = audioFormatProtobuf;
            } else {
                getPreferredFormatBuilder().mergeFrom(audioFormatProtobuf);
            }
            this.bitField2_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder removeAlternativeFormats(int i10) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureAlternativeFormatsIsMutable();
            this.alternativeFormats_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setActiveFormat(AudioFormatProtobuf audioFormatProtobuf) {
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.activeFormatBuilder_;
            if (c17934c0 == null) {
                audioFormatProtobuf.getClass();
                this.activeFormat_ = audioFormatProtobuf;
            } else {
                c17934c0.m23153i(audioFormatProtobuf);
            }
            this.bitField2_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder setActiveFormatJustification(AudioFormatJustification audioFormatJustification) {
            audioFormatJustification.getClass();
            this.bitField2_ |= 8388608;
            this.activeFormatJustification_ = audioFormatJustification.getNumber();
            onChanged();
            return this;
        }

        public Builder setAlbumArtistName(String str) {
            str.getClass();
            this.albumArtistName_ = str;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setAlbumArtistNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.albumArtistName_ = abstractC17989h;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setAlbumName(String str) {
            str.getClass();
            this.albumName_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setAlbumNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.albumName_ = abstractC17989h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setAlbumTraits(AlbumTrait albumTrait) {
            albumTrait.getClass();
            this.bitField2_ |= 524288;
            this.albumTraits_ = albumTrait.getNumber();
            onChanged();
            return this;
        }

        public Builder setAlbumYear(String str) {
            str.getClass();
            this.albumYear_ = str;
            this.bitField2_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setAlbumYearBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.albumYear_ = abstractC17989h;
            this.bitField2_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setAlternativeFormats(int i10, AudioFormatProtobuf audioFormatProtobuf) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, audioFormatProtobuf);
                return this;
            }
            audioFormatProtobuf.getClass();
            ensureAlternativeFormatsIsMutable();
            this.alternativeFormats_.set(i10, audioFormatProtobuf);
            onChanged();
            return this;
        }

        public Builder setAppMetricsData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.appMetricsData_ = abstractC17989h;
            this.bitField1_ |= 16777216;
            onChanged();
            return this;
        }

        public Builder setArtworkAvailable(boolean z10) {
            this.artworkAvailable_ = z10;
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        public Builder setArtworkDataHeightDeprecated(int i10) {
            this.artworkDataHeightDeprecated_ = i10;
            this.bitField2_ |= 128;
            onChanged();
            return this;
        }

        public Builder setArtworkDataWidthDeprecated(int i10) {
            this.artworkDataWidthDeprecated_ = i10;
            this.bitField2_ |= 64;
            onChanged();
            return this;
        }

        public Builder setArtworkFileURL(String str) {
            str.getClass();
            this.artworkFileURL_ = str;
            this.bitField2_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setArtworkFileURLBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkFileURL_ = abstractC17989h;
            this.bitField2_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setArtworkIdentifier(String str) {
            str.getClass();
            this.artworkIdentifier_ = str;
            this.bitField2_ |= 512;
            onChanged();
            return this;
        }

        public Builder setArtworkIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkIdentifier_ = abstractC17989h;
            this.bitField2_ |= 512;
            onChanged();
            return this;
        }

        public Builder setArtworkMIMEType(String str) {
            str.getClass();
            this.artworkMIMEType_ = str;
            this.bitField0_ |= 536870912;
            onChanged();
            return this;
        }

        public Builder setArtworkMIMETypeBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkMIMEType_ = abstractC17989h;
            this.bitField0_ |= 536870912;
            onChanged();
            return this;
        }

        public Builder setArtworkURL(String str) {
            str.getClass();
            this.artworkURL_ = str;
            this.bitField1_ |= Integer.MIN_VALUE;
            onChanged();
            return this;
        }

        public Builder setArtworkURLBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkURL_ = abstractC17989h;
            this.bitField1_ |= Integer.MIN_VALUE;
            onChanged();
            return this;
        }

        public Builder setArtworkURLTemplatesData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkURLTemplatesData_ = abstractC17989h;
            this.bitField2_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setAssetURLString(String str) {
            str.getClass();
            this.assetURLString_ = str;
            this.bitField0_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
            onChanged();
            return this;
        }

        public Builder setAssetURLStringBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.assetURLString_ = abstractC17989h;
            this.bitField0_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
            onChanged();
            return this;
        }

        public Builder setAudioRoute(AudioRouteProtobuf audioRouteProtobuf) {
            C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> c17934c0 = this.audioRouteBuilder_;
            if (c17934c0 == null) {
                audioRouteProtobuf.getClass();
                this.audioRoute_ = audioRouteProtobuf;
            } else {
                c17934c0.m23153i(audioRouteProtobuf);
            }
            this.bitField2_ |= 33554432;
            onChanged();
            return this;
        }

        public Builder setBrandIdentifier(String str) {
            str.getClass();
            this.brandIdentifier_ = str;
            this.bitField2_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setBrandIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.brandIdentifier_ = abstractC17989h;
            this.bitField2_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setChapterCount(int i10) {
            this.chapterCount_ = i10;
            this.bitField1_ |= 32;
            onChanged();
            return this;
        }

        public Builder setClassicalWork(String str) {
            str.getClass();
            this.classicalWork_ = str;
            this.bitField2_ |= Integer.MIN_VALUE;
            onChanged();
            return this;
        }

        public Builder setClassicalWorkBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.classicalWork_ = abstractC17989h;
            this.bitField2_ |= Integer.MIN_VALUE;
            onChanged();
            return this;
        }

        public Builder setCollectionIdentifier(String str) {
            str.getClass();
            this.collectionIdentifier_ = str;
            this.bitField0_ |= 67108864;
            onChanged();
            return this;
        }

        public Builder setCollectionIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.collectionIdentifier_ = abstractC17989h;
            this.bitField0_ |= 67108864;
            onChanged();
            return this;
        }

        public Builder setCollectionInfoData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.collectionInfoData_ = abstractC17989h;
            this.bitField2_ |= 4;
            onChanged();
            return this;
        }

        public Builder setComposer(String str) {
            str.getClass();
            this.composer_ = str;
            this.bitField0_ |= Integer.MIN_VALUE;
            onChanged();
            return this;
        }

        public Builder setComposerBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.composer_ = abstractC17989h;
            this.bitField0_ |= Integer.MIN_VALUE;
            onChanged();
            return this;
        }

        public Builder setContentIdentifier(String str) {
            str.getClass();
            this.contentIdentifier_ = str;
            this.bitField1_ |= 512;
            onChanged();
            return this;
        }

        public Builder setContentIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.contentIdentifier_ = abstractC17989h;
            this.bitField1_ |= 512;
            onChanged();
            return this;
        }

        public Builder setCurrentPlaybackDateData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.currentPlaybackDateData_ = abstractC17989h;
            this.bitField2_ |= 256;
            onChanged();
            return this;
        }

        public Builder setDefaultPlaybackRate(float f10) {
            this.defaultPlaybackRate_ = f10;
            this.bitField1_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder setDeviceSpecificUserInfoData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.deviceSpecificUserInfoData_ = abstractC17989h;
            this.bitField2_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDirectorName(String str) {
            str.getClass();
            this.directorName_ = str;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setDirectorNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.directorName_ = abstractC17989h;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setDiscNumber(int i10) {
            this.discNumber_ = i10;
            this.bitField1_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDownloadProgress(float f10) {
            this.downloadProgress_ = f10;
            this.bitField1_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setDownloadState(int i10) {
            this.downloadState_ = i10;
            this.bitField1_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder setDuration(double d10) {
            this.duration_ = d10;
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setDurationStringLocalizationKey(String str) {
            str.getClass();
            this.durationStringLocalizationKey_ = str;
            this.bitField3_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDurationStringLocalizationKeyBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.durationStringLocalizationKey_ = abstractC17989h;
            this.bitField3_ |= 8;
            onChanged();
            return this;
        }

        public Builder setEditingStyleFlags(int i10) {
            this.editingStyleFlags_ = i10;
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setElapsedTime(double d10) {
            this.elapsedTime_ = d10;
            this.bitField1_ |= 2;
            onChanged();
            return this;
        }

        public Builder setElapsedTimeTimestamp(double d10) {
            this.elapsedTimeTimestamp_ = d10;
            this.bitField2_ |= 8;
            onChanged();
            return this;
        }

        public Builder setEpisodeNumber(int i10) {
            this.episodeNumber_ = i10;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setEpisodeType(int i10) {
            this.episodeType_ = i10;
            this.bitField2_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setFormatTierPreference(AudioFormatTierPreference audioFormatTierPreference) {
            audioFormatTierPreference.getClass();
            this.bitField2_ |= 16777216;
            this.formatTierPreference_ = audioFormatTierPreference.getNumber();
            onChanged();
            return this;
        }

        public Builder setGenre(String str) {
            str.getClass();
            this.genre_ = str;
            this.bitField1_ |= 4;
            onChanged();
            return this;
        }

        public Builder setGenreBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.genre_ = abstractC17989h;
            this.bitField1_ |= 4;
            onChanged();
            return this;
        }

        public Builder setHasAlternativeFormats(boolean z10) {
            this.hasAlternativeFormats_ = z10;
            this.bitField2_ |= 268435456;
            onChanged();
            return this;
        }

        public Builder setITunesStoreAlbumArtistIdentifier(long j10) {
            this.iTunesStoreAlbumArtistIdentifier_ = j10;
            this.bitField3_ |= 4;
            onChanged();
            return this;
        }

        public Builder setITunesStoreAlbumIdentifier(long j10) {
            this.iTunesStoreAlbumIdentifier_ = j10;
            this.bitField1_ |= 524288;
            onChanged();
            return this;
        }

        public Builder setITunesStoreArtistIdentifier(long j10) {
            this.iTunesStoreArtistIdentifier_ = j10;
            this.bitField1_ |= 262144;
            onChanged();
            return this;
        }

        public Builder setITunesStoreIdentifier(long j10) {
            this.iTunesStoreIdentifier_ = j10;
            this.bitField1_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setITunesStoreSubscriptionIdentifier(long j10) {
            this.iTunesStoreSubscriptionIdentifier_ = j10;
            this.bitField1_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setInferredTimestamp(double d10) {
            this.inferredTimestamp_ = d10;
            this.bitField2_ |= 16;
            onChanged();
            return this;
        }

        public Builder setInfoAvailable(boolean z10) {
            this.infoAvailable_ = z10;
            this.bitField0_ |= 524288;
            onChanged();
            return this;
        }

        public Builder setInternationalStandardRecordingCode(String str) {
            str.getClass();
            this.internationalStandardRecordingCode_ = str;
            this.bitField3_ |= 32;
            onChanged();
            return this;
        }

        public Builder setInternationalStandardRecordingCodeBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.internationalStandardRecordingCode_ = abstractC17989h;
            this.bitField3_ |= 32;
            onChanged();
            return this;
        }

        public Builder setIsAdvertisement(boolean z10) {
            this.isAdvertisement_ = z10;
            this.bitField2_ |= 134217728;
            onChanged();
            return this;
        }

        public Builder setIsAlwaysLive(boolean z10) {
            this.isAlwaysLive_ = z10;
            this.bitField1_ |= 8;
            onChanged();
            return this;
        }

        public Builder setIsContainer(boolean z10) {
            this.isContainer_ = z10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setIsCurrentlyPlaying(boolean z10) {
            this.isCurrentlyPlaying_ = z10;
            this.bitField0_ |= 33554432;
            onChanged();
            return this;
        }

        public Builder setIsExplicitItem(boolean z10) {
            this.isExplicitItem_ = z10;
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setIsInWishList(boolean z10) {
            this.isInWishList_ = z10;
            this.bitField1_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setIsLiked(boolean z10) {
            this.isLiked_ = z10;
            this.bitField1_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setIsLoading(boolean z10) {
            this.isLoading_ = z10;
            this.bitField2_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setIsPlayable(boolean z10) {
            this.isPlayable_ = z10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setIsResolvableParticipant(boolean z10) {
            this.isResolvableParticipant_ = z10;
            this.bitField3_ |= 16;
            onChanged();
            return this;
        }

        public Builder setIsSharable(boolean z10) {
            this.isSharable_ = z10;
            this.bitField1_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setIsSteerable(boolean z10) {
            this.isSteerable_ = z10;
            this.bitField1_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
            onChanged();
            return this;
        }

        public Builder setIsStreamingContent(boolean z10) {
            this.isStreamingContent_ = z10;
            this.bitField0_ |= 16777216;
            onChanged();
            return this;
        }

        public Builder setLanguageOptionsAvailable(boolean z10) {
            this.languageOptionsAvailable_ = z10;
            this.bitField0_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setLegacyUniqueIdentifier(long j10) {
            this.legacyUniqueIdentifier_ = j10;
            this.bitField2_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setLocalizedContentRating(String str) {
            str.getClass();
            this.localizedContentRating_ = str;
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setLocalizedContentRatingBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.localizedContentRating_ = abstractC17989h;
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setLocalizedDurationString(String str) {
            str.getClass();
            this.localizedDurationString_ = str;
            this.bitField2_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setLocalizedDurationStringBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.localizedDurationString_ = abstractC17989h;
            this.bitField2_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setLyricsAdamID(long j10) {
            this.lyricsAdamID_ = j10;
            this.bitField3_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLyricsAvailable(boolean z10) {
            this.lyricsAvailable_ = z10;
            this.bitField0_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder setLyricsURL(String str) {
            str.getClass();
            this.lyricsURL_ = str;
            this.bitField2_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLyricsURLBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.lyricsURL_ = abstractC17989h;
            this.bitField2_ |= 1;
            onChanged();
            return this;
        }

        public Builder setMediaSubType(int i10) {
            this.mediaSubType_ = i10;
            this.bitField1_ |= 134217728;
            onChanged();
            return this;
        }

        public Builder setMediaType(int i10) {
            this.mediaType_ = i10;
            this.bitField1_ |= 67108864;
            onChanged();
            return this;
        }

        public Builder setNowPlayingInfoData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.nowPlayingInfoData_ = abstractC17989h;
            this.bitField1_ |= 268435456;
            onChanged();
            return this;
        }

        public Builder setNumberOfSections(int i10) {
            this.numberOfSections_ = i10;
            this.bitField0_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder setParticipantIdentifier(String str) {
            str.getClass();
            this.participantIdentifier_ = str;
            this.bitField2_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
            onChanged();
            return this;
        }

        public Builder setParticipantIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.participantIdentifier_ = abstractC17989h;
            this.bitField2_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
            onChanged();
            return this;
        }

        public Builder setParticipantName(String str) {
            str.getClass();
            this.participantName_ = str;
            this.bitField2_ |= 536870912;
            onChanged();
            return this;
        }

        public Builder setParticipantNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.participantName_ = abstractC17989h;
            this.bitField2_ |= 536870912;
            onChanged();
            return this;
        }

        public Builder setPlayCount(int i10) {
            this.playCount_ = i10;
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setPlaybackProgress(float f10) {
            this.playbackProgress_ = f10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setPlaybackRate(float f10) {
            this.playbackRate_ = f10;
            this.bitField1_ |= 16;
            onChanged();
            return this;
        }

        public Builder setPlaylistTraits(PlaylistTrait playlistTrait) {
            playlistTrait.getClass();
            this.bitField2_ |= 1048576;
            this.playlistTraits_ = playlistTrait.getNumber();
            onChanged();
            return this;
        }

        public Builder setPlaylistType(int i10) {
            this.playlistType_ = i10;
            this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setPreferredFormat(AudioFormatProtobuf audioFormatProtobuf) {
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.preferredFormatBuilder_;
            if (c17934c0 == null) {
                audioFormatProtobuf.getClass();
                this.preferredFormat_ = audioFormatProtobuf;
            } else {
                c17934c0.m23153i(audioFormatProtobuf);
            }
            this.bitField2_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder setProfileIdentifier(String str) {
            str.getClass();
            this.profileIdentifier_ = str;
            this.bitField0_ |= 134217728;
            onChanged();
            return this;
        }

        public Builder setProfileIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.profileIdentifier_ = abstractC17989h;
            this.bitField0_ |= 134217728;
            onChanged();
            return this;
        }

        public Builder setPurchaseInfoData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.purchaseInfoData_ = abstractC17989h;
            this.bitField1_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setRadioStationIdentifier(long j10) {
            this.radioStationIdentifier_ = j10;
            this.bitField1_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setRadioStationName(String str) {
            str.getClass();
            this.radioStationName_ = str;
            this.bitField1_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setRadioStationNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.radioStationName_ = abstractC17989h;
            this.bitField1_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setRadioStationString(String str) {
            str.getClass();
            this.radioStationString_ = str;
            this.bitField1_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setRadioStationStringBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.radioStationString_ = abstractC17989h;
            this.bitField1_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setRadioStationType(int i10) {
            this.radioStationType_ = i10;
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setReleaseDate(double d10) {
            this.releaseDate_ = d10;
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setReportingAdamID(long j10) {
            this.reportingAdamID_ = j10;
            this.bitField3_ |= 1;
            onChanged();
            return this;
        }

        public Builder setSeasonNumber(int i10) {
            this.seasonNumber_ = i10;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setSeriesName(String str) {
            str.getClass();
            this.seriesName_ = str;
            this.bitField1_ |= 33554432;
            onChanged();
            return this;
        }

        public Builder setSeriesNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.seriesName_ = abstractC17989h;
            this.bitField1_ |= 33554432;
            onChanged();
            return this;
        }

        public Builder setServiceIdentifier(String str) {
            str.getClass();
            this.serviceIdentifier_ = str;
            this.bitField2_ |= 32;
            onChanged();
            return this;
        }

        public Builder setServiceIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.serviceIdentifier_ = abstractC17989h;
            this.bitField2_ |= 32;
            onChanged();
            return this;
        }

        public Builder setSongTraits(SongTrait songTrait) {
            songTrait.getClass();
            this.bitField2_ |= 262144;
            this.songTraits_ = songTrait.getNumber();
            onChanged();
            return this;
        }

        public Builder setStartTime(double d10) {
            this.startTime_ = d10;
            this.bitField0_ |= 268435456;
            onChanged();
            return this;
        }

        public Builder setSubtitle(String str) {
            str.getClass();
            this.subtitle_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSubtitleBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.subtitle_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setTitle(String str) {
            str.getClass();
            this.title_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setTitleBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.title_ = abstractC17989h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setTotalDiscCount(int i10) {
            this.totalDiscCount_ = i10;
            this.bitField1_ |= 64;
            onChanged();
            return this;
        }

        public Builder setTotalTrackCount(int i10) {
            this.totalTrackCount_ = i10;
            this.bitField1_ |= 128;
            onChanged();
            return this;
        }

        public Builder setTrackArtistName(String str) {
            str.getClass();
            this.trackArtistName_ = str;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setTrackArtistNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.trackArtistName_ = abstractC17989h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setTrackNumber(int i10) {
            this.trackNumber_ = i10;
            this.bitField1_ |= 256;
            onChanged();
            return this;
        }

        public Builder setUserInfoData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.userInfoData_ = abstractC17989h;
            this.bitField1_ |= 536870912;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.title_ = "";
            this.subtitle_ = "";
            this.albumName_ = "";
            this.trackArtistName_ = "";
            this.albumArtistName_ = "";
            this.directorName_ = "";
            this.localizedContentRating_ = "";
            this.collectionIdentifier_ = "";
            this.profileIdentifier_ = "";
            this.artworkMIMEType_ = "";
            this.assetURLString_ = "";
            this.composer_ = "";
            this.genre_ = "";
            this.contentIdentifier_ = "";
            this.radioStationName_ = "";
            this.radioStationString_ = "";
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.purchaseInfoData_ = hVar;
            this.appMetricsData_ = hVar;
            this.seriesName_ = "";
            this.nowPlayingInfoData_ = hVar;
            this.userInfoData_ = hVar;
            this.artworkURL_ = "";
            this.lyricsURL_ = "";
            this.deviceSpecificUserInfoData_ = hVar;
            this.collectionInfoData_ = hVar;
            this.serviceIdentifier_ = "";
            this.currentPlaybackDateData_ = hVar;
            this.artworkIdentifier_ = "";
            this.artworkURLTemplatesData_ = hVar;
            this.artworkFileURL_ = "";
            this.brandIdentifier_ = "";
            this.localizedDurationString_ = "";
            this.albumYear_ = "";
            this.songTraits_ = 0;
            this.albumTraits_ = 0;
            this.playlistTraits_ = 0;
            this.activeFormatJustification_ = 0;
            this.formatTierPreference_ = 1;
            this.alternativeFormats_ = Collections.EMPTY_LIST;
            this.participantName_ = "";
            this.participantIdentifier_ = "";
            this.classicalWork_ = "";
            this.durationStringLocalizationKey_ = "";
            this.internationalStandardRecordingCode_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ContentItemMetadataProtobuf build() {
            ContentItemMetadataProtobuf contentItemMetadataProtobufBuildPartial = buildPartial();
            if (contentItemMetadataProtobufBuildPartial.isInitialized()) {
                return contentItemMetadataProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) contentItemMetadataProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ContentItemMetadataProtobuf buildPartial() {
            ContentItemMetadataProtobuf contentItemMetadataProtobuf = new ContentItemMetadataProtobuf(this);
            buildPartialRepeatedFields(contentItemMetadataProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(contentItemMetadataProtobuf);
            }
            if (this.bitField1_ != 0) {
                buildPartial1(contentItemMetadataProtobuf);
            }
            if (this.bitField2_ != 0) {
                buildPartial2(contentItemMetadataProtobuf);
            }
            if (this.bitField3_ != 0) {
                buildPartial3(contentItemMetadataProtobuf);
            }
            onBuilt();
            return contentItemMetadataProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ContentItemMetadataProtobuf getDefaultInstanceForType() {
            return ContentItemMetadataProtobuf.getDefaultInstance();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder setField(C18007q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
            return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public final Builder setUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.setUnknownFields(c17954m0);
        }

        public AudioFormatProtobuf.Builder addAlternativeFormatsBuilder(int i10) {
            return (AudioFormatProtobuf.Builder) getAlternativeFormatsFieldBuilder().m23994c(i10, AudioFormatProtobuf.getDefaultInstance());
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo32333clearOneof(C18007q.k kVar) {
            return (Builder) super.mo32333clearOneof(kVar);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.mo32335mergeUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.bitField1_ = 0;
            this.bitField2_ = 0;
            this.bitField3_ = 0;
            this.title_ = "";
            this.subtitle_ = "";
            this.isContainer_ = false;
            this.isPlayable_ = false;
            this.playbackProgress_ = 0.0f;
            this.albumName_ = "";
            this.trackArtistName_ = "";
            this.albumArtistName_ = "";
            this.directorName_ = "";
            this.seasonNumber_ = 0;
            this.episodeNumber_ = 0;
            this.releaseDate_ = 0.0d;
            this.playCount_ = 0;
            this.duration_ = 0.0d;
            this.localizedContentRating_ = "";
            this.isExplicitItem_ = false;
            this.playlistType_ = 0;
            this.radioStationType_ = 0;
            this.artworkAvailable_ = false;
            this.infoAvailable_ = false;
            this.languageOptionsAvailable_ = false;
            this.numberOfSections_ = 0;
            this.lyricsAvailable_ = false;
            this.editingStyleFlags_ = 0;
            this.isStreamingContent_ = false;
            this.isCurrentlyPlaying_ = false;
            this.collectionIdentifier_ = "";
            this.profileIdentifier_ = "";
            this.startTime_ = 0.0d;
            this.artworkMIMEType_ = "";
            this.assetURLString_ = "";
            this.composer_ = "";
            this.discNumber_ = 0;
            this.elapsedTime_ = 0.0d;
            this.genre_ = "";
            this.isAlwaysLive_ = false;
            this.playbackRate_ = 0.0f;
            this.chapterCount_ = 0;
            this.totalDiscCount_ = 0;
            this.totalTrackCount_ = 0;
            this.trackNumber_ = 0;
            this.contentIdentifier_ = "";
            this.isSharable_ = false;
            this.isLiked_ = false;
            this.isInWishList_ = false;
            this.radioStationIdentifier_ = 0L;
            this.radioStationName_ = "";
            this.radioStationString_ = "";
            this.iTunesStoreIdentifier_ = 0L;
            this.iTunesStoreSubscriptionIdentifier_ = 0L;
            this.iTunesStoreArtistIdentifier_ = 0L;
            this.iTunesStoreAlbumIdentifier_ = 0L;
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.purchaseInfoData_ = hVar;
            this.defaultPlaybackRate_ = 0.0f;
            this.downloadState_ = 0;
            this.downloadProgress_ = 0.0f;
            this.appMetricsData_ = hVar;
            this.seriesName_ = "";
            this.mediaType_ = 0;
            this.mediaSubType_ = 0;
            this.nowPlayingInfoData_ = hVar;
            this.userInfoData_ = hVar;
            this.isSteerable_ = false;
            this.artworkURL_ = "";
            this.lyricsURL_ = "";
            this.deviceSpecificUserInfoData_ = hVar;
            this.collectionInfoData_ = hVar;
            this.elapsedTimeTimestamp_ = 0.0d;
            this.inferredTimestamp_ = 0.0d;
            this.serviceIdentifier_ = "";
            this.artworkDataWidthDeprecated_ = 0;
            this.artworkDataHeightDeprecated_ = 0;
            this.currentPlaybackDateData_ = hVar;
            this.artworkIdentifier_ = "";
            this.isLoading_ = false;
            this.artworkURLTemplatesData_ = hVar;
            this.legacyUniqueIdentifier_ = 0L;
            this.episodeType_ = 0;
            this.artworkFileURL_ = "";
            this.brandIdentifier_ = "";
            this.localizedDurationString_ = "";
            this.albumYear_ = "";
            this.songTraits_ = 0;
            this.albumTraits_ = 0;
            this.playlistTraits_ = 0;
            this.preferredFormat_ = null;
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.preferredFormatBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.preferredFormatBuilder_ = null;
            }
            this.activeFormat_ = null;
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c1 = this.activeFormatBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.activeFormatBuilder_ = null;
            }
            this.activeFormatJustification_ = 0;
            this.formatTierPreference_ = 1;
            this.audioRoute_ = null;
            C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> c17934c2 = this.audioRouteBuilder_;
            if (c17934c2 != null) {
                c17934c2.f57109a = null;
                this.audioRouteBuilder_ = null;
            }
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 == null) {
                this.alternativeFormats_ = Collections.EMPTY_LIST;
            } else {
                this.alternativeFormats_ = null;
                c18026z0.m23999h();
            }
            this.bitField2_ &= -67108865;
            this.isAdvertisement_ = false;
            this.hasAlternativeFormats_ = false;
            this.participantName_ = "";
            this.participantIdentifier_ = "";
            this.classicalWork_ = "";
            this.reportingAdamID_ = 0L;
            this.lyricsAdamID_ = 0L;
            this.iTunesStoreAlbumArtistIdentifier_ = 0L;
            this.durationStringLocalizationKey_ = "";
            this.isResolvableParticipant_ = false;
            this.internationalStandardRecordingCode_ = "";
            return this;
        }

        public Builder addAlternativeFormats(int i10, AudioFormatProtobuf audioFormatProtobuf) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 == null) {
                audioFormatProtobuf.getClass();
                ensureAlternativeFormatsIsMutable();
                this.alternativeFormats_.add(i10, audioFormatProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, audioFormatProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof ContentItemMetadataProtobuf) {
                return mergeFrom((ContentItemMetadataProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setActiveFormat(AudioFormatProtobuf.Builder builder) {
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.activeFormatBuilder_;
            if (c17934c0 == null) {
                this.activeFormat_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField2_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder setAlternativeFormats(int i10, AudioFormatProtobuf.Builder builder) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 == null) {
                ensureAlternativeFormatsIsMutable();
                this.alternativeFormats_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setAudioRoute(AudioRouteProtobuf.Builder builder) {
            C17934C0<AudioRouteProtobuf, AudioRouteProtobuf.Builder, AudioRouteProtobufOrBuilder> c17934c0 = this.audioRouteBuilder_;
            if (c17934c0 == null) {
                this.audioRoute_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField2_ |= 33554432;
            onChanged();
            return this;
        }

        public Builder setPreferredFormat(AudioFormatProtobuf.Builder builder) {
            C17934C0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c17934c0 = this.preferredFormatBuilder_;
            if (c17934c0 == null) {
                this.preferredFormat_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField2_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder mergeFrom(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            if (contentItemMetadataProtobuf == ContentItemMetadataProtobuf.getDefaultInstance()) {
                return this;
            }
            if (contentItemMetadataProtobuf.hasTitle()) {
                this.title_ = contentItemMetadataProtobuf.title_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasSubtitle()) {
                this.subtitle_ = contentItemMetadataProtobuf.subtitle_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasIsContainer()) {
                setIsContainer(contentItemMetadataProtobuf.getIsContainer());
            }
            if (contentItemMetadataProtobuf.hasIsPlayable()) {
                setIsPlayable(contentItemMetadataProtobuf.getIsPlayable());
            }
            if (contentItemMetadataProtobuf.hasPlaybackProgress()) {
                setPlaybackProgress(contentItemMetadataProtobuf.getPlaybackProgress());
            }
            if (contentItemMetadataProtobuf.hasAlbumName()) {
                this.albumName_ = contentItemMetadataProtobuf.albumName_;
                this.bitField0_ |= 32;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasTrackArtistName()) {
                this.trackArtistName_ = contentItemMetadataProtobuf.trackArtistName_;
                this.bitField0_ |= 64;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasAlbumArtistName()) {
                this.albumArtistName_ = contentItemMetadataProtobuf.albumArtistName_;
                this.bitField0_ |= 128;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasDirectorName()) {
                this.directorName_ = contentItemMetadataProtobuf.directorName_;
                this.bitField0_ |= 256;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasSeasonNumber()) {
                setSeasonNumber(contentItemMetadataProtobuf.getSeasonNumber());
            }
            if (contentItemMetadataProtobuf.hasEpisodeNumber()) {
                setEpisodeNumber(contentItemMetadataProtobuf.getEpisodeNumber());
            }
            if (contentItemMetadataProtobuf.hasReleaseDate()) {
                setReleaseDate(contentItemMetadataProtobuf.getReleaseDate());
            }
            if (contentItemMetadataProtobuf.hasPlayCount()) {
                setPlayCount(contentItemMetadataProtobuf.getPlayCount());
            }
            if (contentItemMetadataProtobuf.hasDuration()) {
                setDuration(contentItemMetadataProtobuf.getDuration());
            }
            if (contentItemMetadataProtobuf.hasLocalizedContentRating()) {
                this.localizedContentRating_ = contentItemMetadataProtobuf.localizedContentRating_;
                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasIsExplicitItem()) {
                setIsExplicitItem(contentItemMetadataProtobuf.getIsExplicitItem());
            }
            if (contentItemMetadataProtobuf.hasPlaylistType()) {
                setPlaylistType(contentItemMetadataProtobuf.getPlaylistType());
            }
            if (contentItemMetadataProtobuf.hasRadioStationType()) {
                setRadioStationType(contentItemMetadataProtobuf.getRadioStationType());
            }
            if (contentItemMetadataProtobuf.hasArtworkAvailable()) {
                setArtworkAvailable(contentItemMetadataProtobuf.getArtworkAvailable());
            }
            if (contentItemMetadataProtobuf.hasInfoAvailable()) {
                setInfoAvailable(contentItemMetadataProtobuf.getInfoAvailable());
            }
            if (contentItemMetadataProtobuf.hasLanguageOptionsAvailable()) {
                setLanguageOptionsAvailable(contentItemMetadataProtobuf.getLanguageOptionsAvailable());
            }
            if (contentItemMetadataProtobuf.hasNumberOfSections()) {
                setNumberOfSections(contentItemMetadataProtobuf.getNumberOfSections());
            }
            if (contentItemMetadataProtobuf.hasLyricsAvailable()) {
                setLyricsAvailable(contentItemMetadataProtobuf.getLyricsAvailable());
            }
            if (contentItemMetadataProtobuf.hasEditingStyleFlags()) {
                setEditingStyleFlags(contentItemMetadataProtobuf.getEditingStyleFlags());
            }
            if (contentItemMetadataProtobuf.hasIsStreamingContent()) {
                setIsStreamingContent(contentItemMetadataProtobuf.getIsStreamingContent());
            }
            if (contentItemMetadataProtobuf.hasIsCurrentlyPlaying()) {
                setIsCurrentlyPlaying(contentItemMetadataProtobuf.getIsCurrentlyPlaying());
            }
            if (contentItemMetadataProtobuf.hasCollectionIdentifier()) {
                this.collectionIdentifier_ = contentItemMetadataProtobuf.collectionIdentifier_;
                this.bitField0_ |= 67108864;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasProfileIdentifier()) {
                this.profileIdentifier_ = contentItemMetadataProtobuf.profileIdentifier_;
                this.bitField0_ |= 134217728;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasStartTime()) {
                setStartTime(contentItemMetadataProtobuf.getStartTime());
            }
            if (contentItemMetadataProtobuf.hasArtworkMIMEType()) {
                this.artworkMIMEType_ = contentItemMetadataProtobuf.artworkMIMEType_;
                this.bitField0_ |= 536870912;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasAssetURLString()) {
                this.assetURLString_ = contentItemMetadataProtobuf.assetURLString_;
                this.bitField0_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasComposer()) {
                this.composer_ = contentItemMetadataProtobuf.composer_;
                this.bitField0_ |= Integer.MIN_VALUE;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasDiscNumber()) {
                setDiscNumber(contentItemMetadataProtobuf.getDiscNumber());
            }
            if (contentItemMetadataProtobuf.hasElapsedTime()) {
                setElapsedTime(contentItemMetadataProtobuf.getElapsedTime());
            }
            if (contentItemMetadataProtobuf.hasGenre()) {
                this.genre_ = contentItemMetadataProtobuf.genre_;
                this.bitField1_ |= 4;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasIsAlwaysLive()) {
                setIsAlwaysLive(contentItemMetadataProtobuf.getIsAlwaysLive());
            }
            if (contentItemMetadataProtobuf.hasPlaybackRate()) {
                setPlaybackRate(contentItemMetadataProtobuf.getPlaybackRate());
            }
            if (contentItemMetadataProtobuf.hasChapterCount()) {
                setChapterCount(contentItemMetadataProtobuf.getChapterCount());
            }
            if (contentItemMetadataProtobuf.hasTotalDiscCount()) {
                setTotalDiscCount(contentItemMetadataProtobuf.getTotalDiscCount());
            }
            if (contentItemMetadataProtobuf.hasTotalTrackCount()) {
                setTotalTrackCount(contentItemMetadataProtobuf.getTotalTrackCount());
            }
            if (contentItemMetadataProtobuf.hasTrackNumber()) {
                setTrackNumber(contentItemMetadataProtobuf.getTrackNumber());
            }
            if (contentItemMetadataProtobuf.hasContentIdentifier()) {
                this.contentIdentifier_ = contentItemMetadataProtobuf.contentIdentifier_;
                this.bitField1_ |= 512;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasIsSharable()) {
                setIsSharable(contentItemMetadataProtobuf.getIsSharable());
            }
            if (contentItemMetadataProtobuf.hasIsLiked()) {
                setIsLiked(contentItemMetadataProtobuf.getIsLiked());
            }
            if (contentItemMetadataProtobuf.hasIsInWishList()) {
                setIsInWishList(contentItemMetadataProtobuf.getIsInWishList());
            }
            if (contentItemMetadataProtobuf.hasRadioStationIdentifier()) {
                setRadioStationIdentifier(contentItemMetadataProtobuf.getRadioStationIdentifier());
            }
            if (contentItemMetadataProtobuf.hasRadioStationName()) {
                this.radioStationName_ = contentItemMetadataProtobuf.radioStationName_;
                this.bitField1_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasRadioStationString()) {
                this.radioStationString_ = contentItemMetadataProtobuf.radioStationString_;
                this.bitField1_ |= 32768;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasITunesStoreIdentifier()) {
                setITunesStoreIdentifier(contentItemMetadataProtobuf.getITunesStoreIdentifier());
            }
            if (contentItemMetadataProtobuf.hasITunesStoreSubscriptionIdentifier()) {
                setITunesStoreSubscriptionIdentifier(contentItemMetadataProtobuf.getITunesStoreSubscriptionIdentifier());
            }
            if (contentItemMetadataProtobuf.hasITunesStoreArtistIdentifier()) {
                setITunesStoreArtistIdentifier(contentItemMetadataProtobuf.getITunesStoreArtistIdentifier());
            }
            if (contentItemMetadataProtobuf.hasITunesStoreAlbumIdentifier()) {
                setITunesStoreAlbumIdentifier(contentItemMetadataProtobuf.getITunesStoreAlbumIdentifier());
            }
            if (contentItemMetadataProtobuf.hasPurchaseInfoData()) {
                setPurchaseInfoData(contentItemMetadataProtobuf.getPurchaseInfoData());
            }
            if (contentItemMetadataProtobuf.hasDefaultPlaybackRate()) {
                setDefaultPlaybackRate(contentItemMetadataProtobuf.getDefaultPlaybackRate());
            }
            if (contentItemMetadataProtobuf.hasDownloadState()) {
                setDownloadState(contentItemMetadataProtobuf.getDownloadState());
            }
            if (contentItemMetadataProtobuf.hasDownloadProgress()) {
                setDownloadProgress(contentItemMetadataProtobuf.getDownloadProgress());
            }
            if (contentItemMetadataProtobuf.hasAppMetricsData()) {
                setAppMetricsData(contentItemMetadataProtobuf.getAppMetricsData());
            }
            if (contentItemMetadataProtobuf.hasSeriesName()) {
                this.seriesName_ = contentItemMetadataProtobuf.seriesName_;
                this.bitField1_ |= 33554432;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasMediaType()) {
                setMediaType(contentItemMetadataProtobuf.getMediaType());
            }
            if (contentItemMetadataProtobuf.hasMediaSubType()) {
                setMediaSubType(contentItemMetadataProtobuf.getMediaSubType());
            }
            if (contentItemMetadataProtobuf.hasNowPlayingInfoData()) {
                setNowPlayingInfoData(contentItemMetadataProtobuf.getNowPlayingInfoData());
            }
            if (contentItemMetadataProtobuf.hasUserInfoData()) {
                setUserInfoData(contentItemMetadataProtobuf.getUserInfoData());
            }
            if (contentItemMetadataProtobuf.hasIsSteerable()) {
                setIsSteerable(contentItemMetadataProtobuf.getIsSteerable());
            }
            if (contentItemMetadataProtobuf.hasArtworkURL()) {
                this.artworkURL_ = contentItemMetadataProtobuf.artworkURL_;
                this.bitField1_ |= Integer.MIN_VALUE;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasLyricsURL()) {
                this.lyricsURL_ = contentItemMetadataProtobuf.lyricsURL_;
                this.bitField2_ |= 1;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasDeviceSpecificUserInfoData()) {
                setDeviceSpecificUserInfoData(contentItemMetadataProtobuf.getDeviceSpecificUserInfoData());
            }
            if (contentItemMetadataProtobuf.hasCollectionInfoData()) {
                setCollectionInfoData(contentItemMetadataProtobuf.getCollectionInfoData());
            }
            if (contentItemMetadataProtobuf.hasElapsedTimeTimestamp()) {
                setElapsedTimeTimestamp(contentItemMetadataProtobuf.getElapsedTimeTimestamp());
            }
            if (contentItemMetadataProtobuf.hasInferredTimestamp()) {
                setInferredTimestamp(contentItemMetadataProtobuf.getInferredTimestamp());
            }
            if (contentItemMetadataProtobuf.hasServiceIdentifier()) {
                this.serviceIdentifier_ = contentItemMetadataProtobuf.serviceIdentifier_;
                this.bitField2_ |= 32;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasArtworkDataWidthDeprecated()) {
                setArtworkDataWidthDeprecated(contentItemMetadataProtobuf.getArtworkDataWidthDeprecated());
            }
            if (contentItemMetadataProtobuf.hasArtworkDataHeightDeprecated()) {
                setArtworkDataHeightDeprecated(contentItemMetadataProtobuf.getArtworkDataHeightDeprecated());
            }
            if (contentItemMetadataProtobuf.hasCurrentPlaybackDateData()) {
                setCurrentPlaybackDateData(contentItemMetadataProtobuf.getCurrentPlaybackDateData());
            }
            if (contentItemMetadataProtobuf.hasArtworkIdentifier()) {
                this.artworkIdentifier_ = contentItemMetadataProtobuf.artworkIdentifier_;
                this.bitField2_ |= 512;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasIsLoading()) {
                setIsLoading(contentItemMetadataProtobuf.getIsLoading());
            }
            if (contentItemMetadataProtobuf.hasArtworkURLTemplatesData()) {
                setArtworkURLTemplatesData(contentItemMetadataProtobuf.getArtworkURLTemplatesData());
            }
            if (contentItemMetadataProtobuf.hasLegacyUniqueIdentifier()) {
                setLegacyUniqueIdentifier(contentItemMetadataProtobuf.getLegacyUniqueIdentifier());
            }
            if (contentItemMetadataProtobuf.hasEpisodeType()) {
                setEpisodeType(contentItemMetadataProtobuf.getEpisodeType());
            }
            if (contentItemMetadataProtobuf.hasArtworkFileURL()) {
                this.artworkFileURL_ = contentItemMetadataProtobuf.artworkFileURL_;
                this.bitField2_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasBrandIdentifier()) {
                this.brandIdentifier_ = contentItemMetadataProtobuf.brandIdentifier_;
                this.bitField2_ |= 32768;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasLocalizedDurationString()) {
                this.localizedDurationString_ = contentItemMetadataProtobuf.localizedDurationString_;
                this.bitField2_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasAlbumYear()) {
                this.albumYear_ = contentItemMetadataProtobuf.albumYear_;
                this.bitField2_ |= 131072;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasSongTraits()) {
                setSongTraits(contentItemMetadataProtobuf.getSongTraits());
            }
            if (contentItemMetadataProtobuf.hasAlbumTraits()) {
                setAlbumTraits(contentItemMetadataProtobuf.getAlbumTraits());
            }
            if (contentItemMetadataProtobuf.hasPlaylistTraits()) {
                setPlaylistTraits(contentItemMetadataProtobuf.getPlaylistTraits());
            }
            if (contentItemMetadataProtobuf.hasPreferredFormat()) {
                mergePreferredFormat(contentItemMetadataProtobuf.getPreferredFormat());
            }
            if (contentItemMetadataProtobuf.hasActiveFormat()) {
                mergeActiveFormat(contentItemMetadataProtobuf.getActiveFormat());
            }
            if (contentItemMetadataProtobuf.hasActiveFormatJustification()) {
                setActiveFormatJustification(contentItemMetadataProtobuf.getActiveFormatJustification());
            }
            if (contentItemMetadataProtobuf.hasFormatTierPreference()) {
                setFormatTierPreference(contentItemMetadataProtobuf.getFormatTierPreference());
            }
            if (contentItemMetadataProtobuf.hasAudioRoute()) {
                mergeAudioRoute(contentItemMetadataProtobuf.getAudioRoute());
            }
            if (this.alternativeFormatsBuilder_ == null) {
                if (!contentItemMetadataProtobuf.alternativeFormats_.isEmpty()) {
                    if (this.alternativeFormats_.isEmpty()) {
                        this.alternativeFormats_ = contentItemMetadataProtobuf.alternativeFormats_;
                        this.bitField2_ &= -67108865;
                    } else {
                        ensureAlternativeFormatsIsMutable();
                        this.alternativeFormats_.addAll(contentItemMetadataProtobuf.alternativeFormats_);
                    }
                    onChanged();
                }
            } else if (!contentItemMetadataProtobuf.alternativeFormats_.isEmpty()) {
                if (!this.alternativeFormatsBuilder_.f57985b.isEmpty()) {
                    this.alternativeFormatsBuilder_.m23993b(contentItemMetadataProtobuf.alternativeFormats_);
                } else {
                    this.alternativeFormatsBuilder_.f57984a = null;
                    this.alternativeFormatsBuilder_ = null;
                    this.alternativeFormats_ = contentItemMetadataProtobuf.alternativeFormats_;
                    this.bitField2_ &= -67108865;
                    this.alternativeFormatsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getAlternativeFormatsFieldBuilder() : null;
                }
            }
            if (contentItemMetadataProtobuf.hasIsAdvertisement()) {
                setIsAdvertisement(contentItemMetadataProtobuf.getIsAdvertisement());
            }
            if (contentItemMetadataProtobuf.hasHasAlternativeFormats()) {
                setHasAlternativeFormats(contentItemMetadataProtobuf.getHasAlternativeFormats());
            }
            if (contentItemMetadataProtobuf.hasParticipantName()) {
                this.participantName_ = contentItemMetadataProtobuf.participantName_;
                this.bitField2_ |= 536870912;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasParticipantIdentifier()) {
                this.participantIdentifier_ = contentItemMetadataProtobuf.participantIdentifier_;
                this.bitField2_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasClassicalWork()) {
                this.classicalWork_ = contentItemMetadataProtobuf.classicalWork_;
                this.bitField2_ |= Integer.MIN_VALUE;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasReportingAdamID()) {
                setReportingAdamID(contentItemMetadataProtobuf.getReportingAdamID());
            }
            if (contentItemMetadataProtobuf.hasLyricsAdamID()) {
                setLyricsAdamID(contentItemMetadataProtobuf.getLyricsAdamID());
            }
            if (contentItemMetadataProtobuf.hasITunesStoreAlbumArtistIdentifier()) {
                setITunesStoreAlbumArtistIdentifier(contentItemMetadataProtobuf.getITunesStoreAlbumArtistIdentifier());
            }
            if (contentItemMetadataProtobuf.hasDurationStringLocalizationKey()) {
                this.durationStringLocalizationKey_ = contentItemMetadataProtobuf.durationStringLocalizationKey_;
                this.bitField3_ |= 8;
                onChanged();
            }
            if (contentItemMetadataProtobuf.hasIsResolvableParticipant()) {
                setIsResolvableParticipant(contentItemMetadataProtobuf.getIsResolvableParticipant());
            }
            if (contentItemMetadataProtobuf.hasInternationalStandardRecordingCode()) {
                this.internationalStandardRecordingCode_ = contentItemMetadataProtobuf.internationalStandardRecordingCode_;
                this.bitField3_ |= 32;
                onChanged();
            }
            mo32335mergeUnknownFields(contentItemMetadataProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addAlternativeFormats(AudioFormatProtobuf.Builder builder) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 == null) {
                ensureAlternativeFormatsIsMutable();
                this.alternativeFormats_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addAlternativeFormats(int i10, AudioFormatProtobuf.Builder builder) {
            C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
            if (c18026z0 == null) {
                ensureAlternativeFormatsIsMutable();
                this.alternativeFormats_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.title_ = "";
            this.subtitle_ = "";
            this.albumName_ = "";
            this.trackArtistName_ = "";
            this.albumArtistName_ = "";
            this.directorName_ = "";
            this.localizedContentRating_ = "";
            this.collectionIdentifier_ = "";
            this.profileIdentifier_ = "";
            this.artworkMIMEType_ = "";
            this.assetURLString_ = "";
            this.composer_ = "";
            this.genre_ = "";
            this.contentIdentifier_ = "";
            this.radioStationName_ = "";
            this.radioStationString_ = "";
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.purchaseInfoData_ = hVar;
            this.appMetricsData_ = hVar;
            this.seriesName_ = "";
            this.nowPlayingInfoData_ = hVar;
            this.userInfoData_ = hVar;
            this.artworkURL_ = "";
            this.lyricsURL_ = "";
            this.deviceSpecificUserInfoData_ = hVar;
            this.collectionInfoData_ = hVar;
            this.serviceIdentifier_ = "";
            this.currentPlaybackDateData_ = hVar;
            this.artworkIdentifier_ = "";
            this.artworkURLTemplatesData_ = hVar;
            this.artworkFileURL_ = "";
            this.brandIdentifier_ = "";
            this.localizedDurationString_ = "";
            this.albumYear_ = "";
            this.songTraits_ = 0;
            this.albumTraits_ = 0;
            this.playlistTraits_ = 0;
            this.activeFormatJustification_ = 0;
            this.formatTierPreference_ = 1;
            this.alternativeFormats_ = Collections.EMPTY_LIST;
            this.participantName_ = "";
            this.participantIdentifier_ = "";
            this.classicalWork_ = "";
            this.durationStringLocalizationKey_ = "";
            this.internationalStandardRecordingCode_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            c18021x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        switch (iMo23461F) {
                            case 0:
                                break;
                            case 10:
                                this.title_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                this.subtitle_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                                continue;
                            case 24:
                                this.isContainer_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4;
                                continue;
                            case 32:
                                this.isPlayable_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 8;
                                continue;
                            case 45:
                                this.playbackProgress_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 16;
                                continue;
                            case 50:
                                this.albumName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32;
                                continue;
                            case 58:
                                this.trackArtistName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 64;
                                continue;
                            case 66:
                                this.albumArtistName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 128;
                                continue;
                            case 74:
                                this.directorName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 256;
                                continue;
                            case 80:
                                this.seasonNumber_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 512;
                                continue;
                            case 88:
                                this.episodeNumber_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 1024;
                                continue;
                            case 97:
                                this.releaseDate_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 104:
                                this.playCount_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 4096;
                                continue;
                            case 113:
                                this.duration_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 122:
                                this.localizedContentRating_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 128:
                                this.isExplicitItem_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 32768;
                                continue;
                            case C13449BR.explanation /* 136 */:
                                this.playlistType_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case 144:
                                this.radioStationType_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 131072;
                                continue;
                            case C13449BR.genre /* 152 */:
                                this.artworkAvailable_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 262144;
                                continue;
                            case C13449BR.hideDescription /* 168 */:
                                this.infoAvailable_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 524288;
                                continue;
                            case C13449BR.hideTitle /* 176 */:
                                this.languageOptionsAvailable_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 1048576;
                                continue;
                            case C13449BR.icon /* 184 */:
                                this.numberOfSections_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 2097152;
                                continue;
                            case 192:
                                this.lyricsAvailable_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4194304;
                                continue;
                            case 200:
                                this.editingStyleFlags_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 8388608;
                                continue;
                            case C13449BR.isButtonEnabled /* 208 */:
                                this.isStreamingContent_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 16777216;
                                continue;
                            case C13449BR.isDigitalMaster /* 216 */:
                                this.isCurrentlyPlaying_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 33554432;
                                continue;
                            case C13449BR.isFloatingSearchBarHidden /* 226 */:
                                this.collectionIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 67108864;
                                continue;
                            case C13449BR.isLast /* 234 */:
                                this.profileIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 134217728;
                                continue;
                            case C13449BR.isPageHeader /* 241 */:
                                this.startTime_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 268435456;
                                continue;
                            case C13449BR.isSeeAllInvisible /* 250 */:
                                this.artworkMIMEType_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 536870912;
                                continue;
                            case C13449BR.isTableTopPosture /* 258 */:
                                this.assetURLString_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
                                continue;
                            case C13449BR.label /* 266 */:
                                this.composer_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= Integer.MIN_VALUE;
                                continue;
                            case C13449BR.lineSpacing /* 272 */:
                                this.discNumber_ = abstractC17991i.mo23480t();
                                this.bitField1_ |= 1;
                                continue;
                            case C13449BR.marginTop /* 281 */:
                                this.elapsedTime_ = abstractC17991i.mo23474n();
                                this.bitField1_ |= 2;
                                continue;
                            case C13449BR.menuItem /* 290 */:
                                this.genre_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 4;
                                continue;
                            case C13449BR.monthTextColor /* 296 */:
                                this.isAlwaysLive_ = abstractC17991i.mo23472l();
                                this.bitField1_ |= 8;
                                continue;
                            case 317:
                                this.playbackRate_ = abstractC17991i.mo23478r();
                                this.bitField1_ |= 16;
                                continue;
                            case 320:
                                this.chapterCount_ = abstractC17991i.mo23480t();
                                this.bitField1_ |= 32;
                                continue;
                            case 328:
                                this.totalDiscCount_ = abstractC17991i.mo23480t();
                                this.bitField1_ |= 64;
                                continue;
                            case 336:
                                this.totalTrackCount_ = abstractC17991i.mo23480t();
                                this.bitField1_ |= 128;
                                continue;
                            case C13449BR.progressContentItem /* 344 */:
                                this.trackNumber_ = abstractC17991i.mo23480t();
                                this.bitField1_ |= 256;
                                continue;
                            case 354:
                                this.contentIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 512;
                                continue;
                            case 368:
                                this.isSharable_ = abstractC17991i.mo23472l();
                                this.bitField1_ |= 1024;
                                continue;
                            case C13449BR.showDescription /* 384 */:
                                this.isLiked_ = abstractC17991i.mo23472l();
                                this.bitField1_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case C13449BR.showProviderVisibility /* 392 */:
                                this.isInWishList_ = abstractC17991i.mo23472l();
                                this.bitField1_ |= 4096;
                                continue;
                            case C13449BR.sidePadding /* 400 */:
                                this.radioStationIdentifier_ = abstractC17991i.mo23481u();
                                this.bitField1_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case C13449BR.statusBarHeight /* 418 */:
                                this.radioStationName_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case C13449BR.subtitleResId /* 426 */:
                                this.radioStationString_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 32768;
                                continue;
                            case C13449BR.textColorOverride /* 432 */:
                                this.iTunesStoreIdentifier_ = abstractC17991i.mo23481u();
                                this.bitField1_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case C13449BR.timeCaption /* 440 */:
                                this.iTunesStoreSubscriptionIdentifier_ = abstractC17991i.mo23481u();
                                this.bitField1_ |= 131072;
                                continue;
                            case C13449BR.totalTime /* 448 */:
                                this.iTunesStoreArtistIdentifier_ = abstractC17991i.mo23481u();
                                this.bitField1_ |= 262144;
                                continue;
                            case C13449BR.useBigFont /* 456 */:
                                this.iTunesStoreAlbumIdentifier_ = abstractC17991i.mo23481u();
                                this.bitField1_ |= 524288;
                                continue;
                            case 466:
                                this.purchaseInfoData_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 1048576;
                                continue;
                            case 477:
                                this.defaultPlaybackRate_ = abstractC17991i.mo23478r();
                                this.bitField1_ |= 2097152;
                                continue;
                            case 480:
                                this.downloadState_ = abstractC17991i.mo23480t();
                                this.bitField1_ |= 4194304;
                                continue;
                            case 493:
                                this.downloadProgress_ = abstractC17991i.mo23478r();
                                this.bitField1_ |= 8388608;
                                continue;
                            case 498:
                                this.appMetricsData_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 16777216;
                                continue;
                            case 506:
                                this.seriesName_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 33554432;
                                continue;
                            case 512:
                                this.mediaType_ = abstractC17991i.mo23480t();
                                this.bitField1_ |= 67108864;
                                continue;
                            case 520:
                                this.mediaSubType_ = abstractC17991i.mo23480t();
                                this.bitField1_ |= 134217728;
                                continue;
                            case 538:
                                this.nowPlayingInfoData_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 268435456;
                                continue;
                            case 546:
                                this.userInfoData_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= 536870912;
                                continue;
                            case 552:
                                this.isSteerable_ = abstractC17991i.mo23472l();
                                this.bitField1_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
                                continue;
                            case 562:
                                this.artworkURL_ = abstractC17991i.mo23473m();
                                this.bitField1_ |= Integer.MIN_VALUE;
                                continue;
                            case 570:
                                this.lyricsURL_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 1;
                                continue;
                            case 578:
                                this.deviceSpecificUserInfoData_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 2;
                                continue;
                            case 586:
                                this.collectionInfoData_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 4;
                                continue;
                            case 593:
                                this.elapsedTimeTimestamp_ = abstractC17991i.mo23474n();
                                this.bitField2_ |= 8;
                                continue;
                            case 601:
                                this.inferredTimestamp_ = abstractC17991i.mo23474n();
                                this.bitField2_ |= 16;
                                continue;
                            case 610:
                                this.serviceIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 32;
                                continue;
                            case 616:
                                this.artworkDataWidthDeprecated_ = abstractC17991i.mo23480t();
                                this.bitField2_ |= 64;
                                continue;
                            case 624:
                                this.artworkDataHeightDeprecated_ = abstractC17991i.mo23480t();
                                this.bitField2_ |= 128;
                                continue;
                            case 634:
                                this.currentPlaybackDateData_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 256;
                                continue;
                            case 642:
                                this.artworkIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 512;
                                continue;
                            case 648:
                                this.isLoading_ = abstractC17991i.mo23472l();
                                this.bitField2_ |= 1024;
                                continue;
                            case 658:
                                this.artworkURLTemplatesData_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 664:
                                this.legacyUniqueIdentifier_ = abstractC17991i.mo23481u();
                                this.bitField2_ |= 4096;
                                continue;
                            case 672:
                                this.episodeType_ = abstractC17991i.mo23480t();
                                this.bitField2_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 682:
                                this.artworkFileURL_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 690:
                                this.brandIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 32768;
                                continue;
                            case 698:
                                this.localizedDurationString_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case 706:
                                this.albumYear_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 131072;
                                continue;
                            case 712:
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (SongTrait.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(89, iMo23475o);
                                } else {
                                    this.songTraits_ = iMo23475o;
                                    this.bitField2_ |= 262144;
                                    continue;
                                }
                                break;
                            case 720:
                                int iMo23475o2 = abstractC17991i.mo23475o();
                                if (AlbumTrait.forNumber(iMo23475o2) == null) {
                                    mergeUnknownVarintField(90, iMo23475o2);
                                } else {
                                    this.albumTraits_ = iMo23475o2;
                                    this.bitField2_ |= 524288;
                                    continue;
                                }
                                break;
                            case 728:
                                int iMo23475o3 = abstractC17991i.mo23475o();
                                if (PlaylistTrait.forNumber(iMo23475o3) == null) {
                                    mergeUnknownVarintField(91, iMo23475o3);
                                } else {
                                    this.playlistTraits_ = iMo23475o3;
                                    this.bitField2_ |= 1048576;
                                    continue;
                                }
                                break;
                            case 738:
                                abstractC17991i.mo23483w(getPreferredFormatFieldBuilder().m23148d(), c18021x);
                                this.bitField2_ |= 2097152;
                                continue;
                            case 746:
                                abstractC17991i.mo23483w(getActiveFormatFieldBuilder().m23148d(), c18021x);
                                this.bitField2_ |= 4194304;
                                continue;
                            case 752:
                                int iMo23475o4 = abstractC17991i.mo23475o();
                                if (AudioFormatJustification.forNumber(iMo23475o4) == null) {
                                    mergeUnknownVarintField(94, iMo23475o4);
                                } else {
                                    this.activeFormatJustification_ = iMo23475o4;
                                    this.bitField2_ |= 8388608;
                                    continue;
                                }
                                break;
                            case 760:
                                int iMo23475o5 = abstractC17991i.mo23475o();
                                if (AudioFormatTierPreference.forNumber(iMo23475o5) == null) {
                                    mergeUnknownVarintField(95, iMo23475o5);
                                } else {
                                    this.formatTierPreference_ = iMo23475o5;
                                    this.bitField2_ |= 16777216;
                                    continue;
                                }
                                break;
                            case 770:
                                abstractC17991i.mo23483w(getAudioRouteFieldBuilder().m23148d(), c18021x);
                                this.bitField2_ |= 33554432;
                                continue;
                            case 778:
                                AudioFormatProtobuf audioFormatProtobuf = (AudioFormatProtobuf) abstractC17991i.mo23482v(AudioFormatProtobuf.PARSER, c18021x);
                                C18026z0<AudioFormatProtobuf, AudioFormatProtobuf.Builder, AudioFormatProtobufOrBuilder> c18026z0 = this.alternativeFormatsBuilder_;
                                if (c18026z0 == null) {
                                    ensureAlternativeFormatsIsMutable();
                                    this.alternativeFormats_.add(audioFormatProtobuf);
                                } else {
                                    c18026z0.m23997f(audioFormatProtobuf);
                                    continue;
                                }
                                break;
                            case 784:
                                this.isAdvertisement_ = abstractC17991i.mo23472l();
                                this.bitField2_ |= 134217728;
                                continue;
                            case 792:
                                this.hasAlternativeFormats_ = abstractC17991i.mo23472l();
                                this.bitField2_ |= 268435456;
                                continue;
                            case 802:
                                this.participantName_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= 536870912;
                                continue;
                            case 810:
                                this.participantIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= C16311C.BUFFER_FLAG_ENCRYPTED;
                                continue;
                            case 818:
                                this.classicalWork_ = abstractC17991i.mo23473m();
                                this.bitField2_ |= Integer.MIN_VALUE;
                                continue;
                            case 824:
                                this.reportingAdamID_ = abstractC17991i.mo23481u();
                                this.bitField3_ |= 1;
                                continue;
                            case 832:
                                this.lyricsAdamID_ = abstractC17991i.mo23481u();
                                this.bitField3_ |= 2;
                                continue;
                            case 840:
                                this.iTunesStoreAlbumArtistIdentifier_ = abstractC17991i.mo23481u();
                                this.bitField3_ |= 4;
                                continue;
                            case 850:
                                this.durationStringLocalizationKey_ = abstractC17991i.mo23473m();
                                this.bitField3_ |= 8;
                                continue;
                            case 856:
                                this.isResolvableParticipant_ = abstractC17991i.mo23472l();
                                this.bitField3_ |= 16;
                                continue;
                            case 866:
                                this.internationalStandardRecordingCode_ = abstractC17991i.mo23473m();
                                this.bitField3_ |= 32;
                                continue;
                            default:
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        throw e10.m23291i();
                    }
                } catch (Throwable th2) {
                    onChanged();
                    throw th2;
                }
            }
            onChanged();
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum PlaylistTrait implements C17949K.c {
        PlaylistTrait_None(0),
        PlaylistTrait_Spatial(8),
        PlaylistTrait_Atmos(16),
        PlaylistTrait_Surround(32),
        PlaylistTrait_Sing(256);

        public static final int PlaylistTrait_Atmos_VALUE = 16;
        public static final int PlaylistTrait_None_VALUE = 0;
        public static final int PlaylistTrait_Sing_VALUE = 256;
        public static final int PlaylistTrait_Spatial_VALUE = 8;
        public static final int PlaylistTrait_Surround_VALUE = 32;
        private final int value;
        private static final C17949K.d<PlaylistTrait> internalValueMap = new C17949K.d<PlaylistTrait>() { // from class: com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.PlaylistTrait.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public PlaylistTrait m32360findValueByNumber(int i10) {
                return PlaylistTrait.forNumber(i10);
            }
        };
        private static final PlaylistTrait[] VALUES = values();

        PlaylistTrait(int i10) {
            this.value = i10;
        }

        public static PlaylistTrait forNumber(int i10) {
            if (i10 == 0) {
                return PlaylistTrait_None;
            }
            if (i10 == 8) {
                return PlaylistTrait_Spatial;
            }
            if (i10 == 16) {
                return PlaylistTrait_Atmos;
            }
            if (i10 == 32) {
                return PlaylistTrait_Surround;
            }
            if (i10 != 256) {
                return null;
            }
            return PlaylistTrait_Sing;
        }

        public static final C18007q.e getDescriptor() {
            return ContentItemMetadataProtobuf.getDescriptor().m23947r().get(2);
        }

        public static C17949K.d<PlaylistTrait> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static PlaylistTrait valueOf(int i10) {
            return forNumber(i10);
        }

        public static PlaylistTrait valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum SongTrait implements C17949K.c {
        SongTrait_None(0),
        SongTrait_AppleDigitalMaster(1),
        SongTrait_Loseless(2),
        SongTrait_HighResolutionLossless(4),
        SongTrait_Spatial(8),
        SongTrait_Atmos(16),
        SongTrait_Surround(32);

        public static final int SongTrait_AppleDigitalMaster_VALUE = 1;
        public static final int SongTrait_Atmos_VALUE = 16;
        public static final int SongTrait_HighResolutionLossless_VALUE = 4;
        public static final int SongTrait_Loseless_VALUE = 2;
        public static final int SongTrait_None_VALUE = 0;
        public static final int SongTrait_Spatial_VALUE = 8;
        public static final int SongTrait_Surround_VALUE = 32;
        private final int value;
        private static final C17949K.d<SongTrait> internalValueMap = new C17949K.d<SongTrait>() { // from class: com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.SongTrait.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SongTrait m32361findValueByNumber(int i10) {
                return SongTrait.forNumber(i10);
            }
        };
        private static final SongTrait[] VALUES = values();

        SongTrait(int i10) {
            this.value = i10;
        }

        public static SongTrait forNumber(int i10) {
            if (i10 == 0) {
                return SongTrait_None;
            }
            if (i10 == 1) {
                return SongTrait_AppleDigitalMaster;
            }
            if (i10 == 2) {
                return SongTrait_Loseless;
            }
            if (i10 == 4) {
                return SongTrait_HighResolutionLossless;
            }
            if (i10 == 8) {
                return SongTrait_Spatial;
            }
            if (i10 == 16) {
                return SongTrait_Atmos;
            }
            if (i10 != 32) {
                return null;
            }
            return SongTrait_Surround;
        }

        public static final C18007q.e getDescriptor() {
            return ContentItemMetadataProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<SongTrait> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static SongTrait valueOf(int i10) {
            return forNumber(i10);
        }

        public static SongTrait valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ ContentItemMetadataProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static ContentItemMetadataProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRContentItemProto.internal_static_ContentItemMetadataProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ContentItemMetadataProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ContentItemMetadataProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ContentItemMetadataProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<ContentItemMetadataProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentItemMetadataProtobuf)) {
            return super.equals(obj);
        }
        ContentItemMetadataProtobuf contentItemMetadataProtobuf = (ContentItemMetadataProtobuf) obj;
        if (hasTitle() != contentItemMetadataProtobuf.hasTitle()) {
            return false;
        }
        if ((hasTitle() && !getTitle().equals(contentItemMetadataProtobuf.getTitle())) || hasSubtitle() != contentItemMetadataProtobuf.hasSubtitle()) {
            return false;
        }
        if ((hasSubtitle() && !getSubtitle().equals(contentItemMetadataProtobuf.getSubtitle())) || hasIsContainer() != contentItemMetadataProtobuf.hasIsContainer()) {
            return false;
        }
        if ((hasIsContainer() && getIsContainer() != contentItemMetadataProtobuf.getIsContainer()) || hasIsPlayable() != contentItemMetadataProtobuf.hasIsPlayable()) {
            return false;
        }
        if ((hasIsPlayable() && getIsPlayable() != contentItemMetadataProtobuf.getIsPlayable()) || hasPlaybackProgress() != contentItemMetadataProtobuf.hasPlaybackProgress()) {
            return false;
        }
        if ((hasPlaybackProgress() && Float.floatToIntBits(getPlaybackProgress()) != Float.floatToIntBits(contentItemMetadataProtobuf.getPlaybackProgress())) || hasAlbumName() != contentItemMetadataProtobuf.hasAlbumName()) {
            return false;
        }
        if ((hasAlbumName() && !getAlbumName().equals(contentItemMetadataProtobuf.getAlbumName())) || hasTrackArtistName() != contentItemMetadataProtobuf.hasTrackArtistName()) {
            return false;
        }
        if ((hasTrackArtistName() && !getTrackArtistName().equals(contentItemMetadataProtobuf.getTrackArtistName())) || hasAlbumArtistName() != contentItemMetadataProtobuf.hasAlbumArtistName()) {
            return false;
        }
        if ((hasAlbumArtistName() && !getAlbumArtistName().equals(contentItemMetadataProtobuf.getAlbumArtistName())) || hasDirectorName() != contentItemMetadataProtobuf.hasDirectorName()) {
            return false;
        }
        if ((hasDirectorName() && !getDirectorName().equals(contentItemMetadataProtobuf.getDirectorName())) || hasSeasonNumber() != contentItemMetadataProtobuf.hasSeasonNumber()) {
            return false;
        }
        if ((hasSeasonNumber() && getSeasonNumber() != contentItemMetadataProtobuf.getSeasonNumber()) || hasEpisodeNumber() != contentItemMetadataProtobuf.hasEpisodeNumber()) {
            return false;
        }
        if ((hasEpisodeNumber() && getEpisodeNumber() != contentItemMetadataProtobuf.getEpisodeNumber()) || hasReleaseDate() != contentItemMetadataProtobuf.hasReleaseDate()) {
            return false;
        }
        if ((hasReleaseDate() && Double.doubleToLongBits(getReleaseDate()) != Double.doubleToLongBits(contentItemMetadataProtobuf.getReleaseDate())) || hasPlayCount() != contentItemMetadataProtobuf.hasPlayCount()) {
            return false;
        }
        if ((hasPlayCount() && getPlayCount() != contentItemMetadataProtobuf.getPlayCount()) || hasDuration() != contentItemMetadataProtobuf.hasDuration()) {
            return false;
        }
        if ((hasDuration() && Double.doubleToLongBits(getDuration()) != Double.doubleToLongBits(contentItemMetadataProtobuf.getDuration())) || hasLocalizedContentRating() != contentItemMetadataProtobuf.hasLocalizedContentRating()) {
            return false;
        }
        if ((hasLocalizedContentRating() && !getLocalizedContentRating().equals(contentItemMetadataProtobuf.getLocalizedContentRating())) || hasIsExplicitItem() != contentItemMetadataProtobuf.hasIsExplicitItem()) {
            return false;
        }
        if ((hasIsExplicitItem() && getIsExplicitItem() != contentItemMetadataProtobuf.getIsExplicitItem()) || hasPlaylistType() != contentItemMetadataProtobuf.hasPlaylistType()) {
            return false;
        }
        if ((hasPlaylistType() && getPlaylistType() != contentItemMetadataProtobuf.getPlaylistType()) || hasRadioStationType() != contentItemMetadataProtobuf.hasRadioStationType()) {
            return false;
        }
        if ((hasRadioStationType() && getRadioStationType() != contentItemMetadataProtobuf.getRadioStationType()) || hasArtworkAvailable() != contentItemMetadataProtobuf.hasArtworkAvailable()) {
            return false;
        }
        if ((hasArtworkAvailable() && getArtworkAvailable() != contentItemMetadataProtobuf.getArtworkAvailable()) || hasInfoAvailable() != contentItemMetadataProtobuf.hasInfoAvailable()) {
            return false;
        }
        if ((hasInfoAvailable() && getInfoAvailable() != contentItemMetadataProtobuf.getInfoAvailable()) || hasLanguageOptionsAvailable() != contentItemMetadataProtobuf.hasLanguageOptionsAvailable()) {
            return false;
        }
        if ((hasLanguageOptionsAvailable() && getLanguageOptionsAvailable() != contentItemMetadataProtobuf.getLanguageOptionsAvailable()) || hasNumberOfSections() != contentItemMetadataProtobuf.hasNumberOfSections()) {
            return false;
        }
        if ((hasNumberOfSections() && getNumberOfSections() != contentItemMetadataProtobuf.getNumberOfSections()) || hasLyricsAvailable() != contentItemMetadataProtobuf.hasLyricsAvailable()) {
            return false;
        }
        if ((hasLyricsAvailable() && getLyricsAvailable() != contentItemMetadataProtobuf.getLyricsAvailable()) || hasEditingStyleFlags() != contentItemMetadataProtobuf.hasEditingStyleFlags()) {
            return false;
        }
        if ((hasEditingStyleFlags() && getEditingStyleFlags() != contentItemMetadataProtobuf.getEditingStyleFlags()) || hasIsStreamingContent() != contentItemMetadataProtobuf.hasIsStreamingContent()) {
            return false;
        }
        if ((hasIsStreamingContent() && getIsStreamingContent() != contentItemMetadataProtobuf.getIsStreamingContent()) || hasIsCurrentlyPlaying() != contentItemMetadataProtobuf.hasIsCurrentlyPlaying()) {
            return false;
        }
        if ((hasIsCurrentlyPlaying() && getIsCurrentlyPlaying() != contentItemMetadataProtobuf.getIsCurrentlyPlaying()) || hasCollectionIdentifier() != contentItemMetadataProtobuf.hasCollectionIdentifier()) {
            return false;
        }
        if ((hasCollectionIdentifier() && !getCollectionIdentifier().equals(contentItemMetadataProtobuf.getCollectionIdentifier())) || hasProfileIdentifier() != contentItemMetadataProtobuf.hasProfileIdentifier()) {
            return false;
        }
        if ((hasProfileIdentifier() && !getProfileIdentifier().equals(contentItemMetadataProtobuf.getProfileIdentifier())) || hasStartTime() != contentItemMetadataProtobuf.hasStartTime()) {
            return false;
        }
        if ((hasStartTime() && Double.doubleToLongBits(getStartTime()) != Double.doubleToLongBits(contentItemMetadataProtobuf.getStartTime())) || hasArtworkMIMEType() != contentItemMetadataProtobuf.hasArtworkMIMEType()) {
            return false;
        }
        if ((hasArtworkMIMEType() && !getArtworkMIMEType().equals(contentItemMetadataProtobuf.getArtworkMIMEType())) || hasAssetURLString() != contentItemMetadataProtobuf.hasAssetURLString()) {
            return false;
        }
        if ((hasAssetURLString() && !getAssetURLString().equals(contentItemMetadataProtobuf.getAssetURLString())) || hasComposer() != contentItemMetadataProtobuf.hasComposer()) {
            return false;
        }
        if ((hasComposer() && !getComposer().equals(contentItemMetadataProtobuf.getComposer())) || hasDiscNumber() != contentItemMetadataProtobuf.hasDiscNumber()) {
            return false;
        }
        if ((hasDiscNumber() && getDiscNumber() != contentItemMetadataProtobuf.getDiscNumber()) || hasElapsedTime() != contentItemMetadataProtobuf.hasElapsedTime()) {
            return false;
        }
        if ((hasElapsedTime() && Double.doubleToLongBits(getElapsedTime()) != Double.doubleToLongBits(contentItemMetadataProtobuf.getElapsedTime())) || hasGenre() != contentItemMetadataProtobuf.hasGenre()) {
            return false;
        }
        if ((hasGenre() && !getGenre().equals(contentItemMetadataProtobuf.getGenre())) || hasIsAlwaysLive() != contentItemMetadataProtobuf.hasIsAlwaysLive()) {
            return false;
        }
        if ((hasIsAlwaysLive() && getIsAlwaysLive() != contentItemMetadataProtobuf.getIsAlwaysLive()) || hasPlaybackRate() != contentItemMetadataProtobuf.hasPlaybackRate()) {
            return false;
        }
        if ((hasPlaybackRate() && Float.floatToIntBits(getPlaybackRate()) != Float.floatToIntBits(contentItemMetadataProtobuf.getPlaybackRate())) || hasChapterCount() != contentItemMetadataProtobuf.hasChapterCount()) {
            return false;
        }
        if ((hasChapterCount() && getChapterCount() != contentItemMetadataProtobuf.getChapterCount()) || hasTotalDiscCount() != contentItemMetadataProtobuf.hasTotalDiscCount()) {
            return false;
        }
        if ((hasTotalDiscCount() && getTotalDiscCount() != contentItemMetadataProtobuf.getTotalDiscCount()) || hasTotalTrackCount() != contentItemMetadataProtobuf.hasTotalTrackCount()) {
            return false;
        }
        if ((hasTotalTrackCount() && getTotalTrackCount() != contentItemMetadataProtobuf.getTotalTrackCount()) || hasTrackNumber() != contentItemMetadataProtobuf.hasTrackNumber()) {
            return false;
        }
        if ((hasTrackNumber() && getTrackNumber() != contentItemMetadataProtobuf.getTrackNumber()) || hasContentIdentifier() != contentItemMetadataProtobuf.hasContentIdentifier()) {
            return false;
        }
        if ((hasContentIdentifier() && !getContentIdentifier().equals(contentItemMetadataProtobuf.getContentIdentifier())) || hasIsSharable() != contentItemMetadataProtobuf.hasIsSharable()) {
            return false;
        }
        if ((hasIsSharable() && getIsSharable() != contentItemMetadataProtobuf.getIsSharable()) || hasIsLiked() != contentItemMetadataProtobuf.hasIsLiked()) {
            return false;
        }
        if ((hasIsLiked() && getIsLiked() != contentItemMetadataProtobuf.getIsLiked()) || hasIsInWishList() != contentItemMetadataProtobuf.hasIsInWishList()) {
            return false;
        }
        if ((hasIsInWishList() && getIsInWishList() != contentItemMetadataProtobuf.getIsInWishList()) || hasRadioStationIdentifier() != contentItemMetadataProtobuf.hasRadioStationIdentifier()) {
            return false;
        }
        if ((hasRadioStationIdentifier() && getRadioStationIdentifier() != contentItemMetadataProtobuf.getRadioStationIdentifier()) || hasRadioStationName() != contentItemMetadataProtobuf.hasRadioStationName()) {
            return false;
        }
        if ((hasRadioStationName() && !getRadioStationName().equals(contentItemMetadataProtobuf.getRadioStationName())) || hasRadioStationString() != contentItemMetadataProtobuf.hasRadioStationString()) {
            return false;
        }
        if ((hasRadioStationString() && !getRadioStationString().equals(contentItemMetadataProtobuf.getRadioStationString())) || hasITunesStoreIdentifier() != contentItemMetadataProtobuf.hasITunesStoreIdentifier()) {
            return false;
        }
        if ((hasITunesStoreIdentifier() && getITunesStoreIdentifier() != contentItemMetadataProtobuf.getITunesStoreIdentifier()) || hasITunesStoreSubscriptionIdentifier() != contentItemMetadataProtobuf.hasITunesStoreSubscriptionIdentifier()) {
            return false;
        }
        if ((hasITunesStoreSubscriptionIdentifier() && getITunesStoreSubscriptionIdentifier() != contentItemMetadataProtobuf.getITunesStoreSubscriptionIdentifier()) || hasITunesStoreArtistIdentifier() != contentItemMetadataProtobuf.hasITunesStoreArtistIdentifier()) {
            return false;
        }
        if ((hasITunesStoreArtistIdentifier() && getITunesStoreArtistIdentifier() != contentItemMetadataProtobuf.getITunesStoreArtistIdentifier()) || hasITunesStoreAlbumIdentifier() != contentItemMetadataProtobuf.hasITunesStoreAlbumIdentifier()) {
            return false;
        }
        if ((hasITunesStoreAlbumIdentifier() && getITunesStoreAlbumIdentifier() != contentItemMetadataProtobuf.getITunesStoreAlbumIdentifier()) || hasPurchaseInfoData() != contentItemMetadataProtobuf.hasPurchaseInfoData()) {
            return false;
        }
        if ((hasPurchaseInfoData() && !getPurchaseInfoData().equals(contentItemMetadataProtobuf.getPurchaseInfoData())) || hasDefaultPlaybackRate() != contentItemMetadataProtobuf.hasDefaultPlaybackRate()) {
            return false;
        }
        if ((hasDefaultPlaybackRate() && Float.floatToIntBits(getDefaultPlaybackRate()) != Float.floatToIntBits(contentItemMetadataProtobuf.getDefaultPlaybackRate())) || hasDownloadState() != contentItemMetadataProtobuf.hasDownloadState()) {
            return false;
        }
        if ((hasDownloadState() && getDownloadState() != contentItemMetadataProtobuf.getDownloadState()) || hasDownloadProgress() != contentItemMetadataProtobuf.hasDownloadProgress()) {
            return false;
        }
        if ((hasDownloadProgress() && Float.floatToIntBits(getDownloadProgress()) != Float.floatToIntBits(contentItemMetadataProtobuf.getDownloadProgress())) || hasAppMetricsData() != contentItemMetadataProtobuf.hasAppMetricsData()) {
            return false;
        }
        if ((hasAppMetricsData() && !getAppMetricsData().equals(contentItemMetadataProtobuf.getAppMetricsData())) || hasSeriesName() != contentItemMetadataProtobuf.hasSeriesName()) {
            return false;
        }
        if ((hasSeriesName() && !getSeriesName().equals(contentItemMetadataProtobuf.getSeriesName())) || hasMediaType() != contentItemMetadataProtobuf.hasMediaType()) {
            return false;
        }
        if ((hasMediaType() && getMediaType() != contentItemMetadataProtobuf.getMediaType()) || hasMediaSubType() != contentItemMetadataProtobuf.hasMediaSubType()) {
            return false;
        }
        if ((hasMediaSubType() && getMediaSubType() != contentItemMetadataProtobuf.getMediaSubType()) || hasNowPlayingInfoData() != contentItemMetadataProtobuf.hasNowPlayingInfoData()) {
            return false;
        }
        if ((hasNowPlayingInfoData() && !getNowPlayingInfoData().equals(contentItemMetadataProtobuf.getNowPlayingInfoData())) || hasUserInfoData() != contentItemMetadataProtobuf.hasUserInfoData()) {
            return false;
        }
        if ((hasUserInfoData() && !getUserInfoData().equals(contentItemMetadataProtobuf.getUserInfoData())) || hasIsSteerable() != contentItemMetadataProtobuf.hasIsSteerable()) {
            return false;
        }
        if ((hasIsSteerable() && getIsSteerable() != contentItemMetadataProtobuf.getIsSteerable()) || hasArtworkURL() != contentItemMetadataProtobuf.hasArtworkURL()) {
            return false;
        }
        if ((hasArtworkURL() && !getArtworkURL().equals(contentItemMetadataProtobuf.getArtworkURL())) || hasLyricsURL() != contentItemMetadataProtobuf.hasLyricsURL()) {
            return false;
        }
        if ((hasLyricsURL() && !getLyricsURL().equals(contentItemMetadataProtobuf.getLyricsURL())) || hasDeviceSpecificUserInfoData() != contentItemMetadataProtobuf.hasDeviceSpecificUserInfoData()) {
            return false;
        }
        if ((hasDeviceSpecificUserInfoData() && !getDeviceSpecificUserInfoData().equals(contentItemMetadataProtobuf.getDeviceSpecificUserInfoData())) || hasCollectionInfoData() != contentItemMetadataProtobuf.hasCollectionInfoData()) {
            return false;
        }
        if ((hasCollectionInfoData() && !getCollectionInfoData().equals(contentItemMetadataProtobuf.getCollectionInfoData())) || hasElapsedTimeTimestamp() != contentItemMetadataProtobuf.hasElapsedTimeTimestamp()) {
            return false;
        }
        if ((hasElapsedTimeTimestamp() && Double.doubleToLongBits(getElapsedTimeTimestamp()) != Double.doubleToLongBits(contentItemMetadataProtobuf.getElapsedTimeTimestamp())) || hasInferredTimestamp() != contentItemMetadataProtobuf.hasInferredTimestamp()) {
            return false;
        }
        if ((hasInferredTimestamp() && Double.doubleToLongBits(getInferredTimestamp()) != Double.doubleToLongBits(contentItemMetadataProtobuf.getInferredTimestamp())) || hasServiceIdentifier() != contentItemMetadataProtobuf.hasServiceIdentifier()) {
            return false;
        }
        if ((hasServiceIdentifier() && !getServiceIdentifier().equals(contentItemMetadataProtobuf.getServiceIdentifier())) || hasArtworkDataWidthDeprecated() != contentItemMetadataProtobuf.hasArtworkDataWidthDeprecated()) {
            return false;
        }
        if ((hasArtworkDataWidthDeprecated() && getArtworkDataWidthDeprecated() != contentItemMetadataProtobuf.getArtworkDataWidthDeprecated()) || hasArtworkDataHeightDeprecated() != contentItemMetadataProtobuf.hasArtworkDataHeightDeprecated()) {
            return false;
        }
        if ((hasArtworkDataHeightDeprecated() && getArtworkDataHeightDeprecated() != contentItemMetadataProtobuf.getArtworkDataHeightDeprecated()) || hasCurrentPlaybackDateData() != contentItemMetadataProtobuf.hasCurrentPlaybackDateData()) {
            return false;
        }
        if ((hasCurrentPlaybackDateData() && !getCurrentPlaybackDateData().equals(contentItemMetadataProtobuf.getCurrentPlaybackDateData())) || hasArtworkIdentifier() != contentItemMetadataProtobuf.hasArtworkIdentifier()) {
            return false;
        }
        if ((hasArtworkIdentifier() && !getArtworkIdentifier().equals(contentItemMetadataProtobuf.getArtworkIdentifier())) || hasIsLoading() != contentItemMetadataProtobuf.hasIsLoading()) {
            return false;
        }
        if ((hasIsLoading() && getIsLoading() != contentItemMetadataProtobuf.getIsLoading()) || hasArtworkURLTemplatesData() != contentItemMetadataProtobuf.hasArtworkURLTemplatesData()) {
            return false;
        }
        if ((hasArtworkURLTemplatesData() && !getArtworkURLTemplatesData().equals(contentItemMetadataProtobuf.getArtworkURLTemplatesData())) || hasLegacyUniqueIdentifier() != contentItemMetadataProtobuf.hasLegacyUniqueIdentifier()) {
            return false;
        }
        if ((hasLegacyUniqueIdentifier() && getLegacyUniqueIdentifier() != contentItemMetadataProtobuf.getLegacyUniqueIdentifier()) || hasEpisodeType() != contentItemMetadataProtobuf.hasEpisodeType()) {
            return false;
        }
        if ((hasEpisodeType() && getEpisodeType() != contentItemMetadataProtobuf.getEpisodeType()) || hasArtworkFileURL() != contentItemMetadataProtobuf.hasArtworkFileURL()) {
            return false;
        }
        if ((hasArtworkFileURL() && !getArtworkFileURL().equals(contentItemMetadataProtobuf.getArtworkFileURL())) || hasBrandIdentifier() != contentItemMetadataProtobuf.hasBrandIdentifier()) {
            return false;
        }
        if ((hasBrandIdentifier() && !getBrandIdentifier().equals(contentItemMetadataProtobuf.getBrandIdentifier())) || hasLocalizedDurationString() != contentItemMetadataProtobuf.hasLocalizedDurationString()) {
            return false;
        }
        if ((hasLocalizedDurationString() && !getLocalizedDurationString().equals(contentItemMetadataProtobuf.getLocalizedDurationString())) || hasAlbumYear() != contentItemMetadataProtobuf.hasAlbumYear()) {
            return false;
        }
        if ((hasAlbumYear() && !getAlbumYear().equals(contentItemMetadataProtobuf.getAlbumYear())) || hasSongTraits() != contentItemMetadataProtobuf.hasSongTraits()) {
            return false;
        }
        if ((hasSongTraits() && this.songTraits_ != contentItemMetadataProtobuf.songTraits_) || hasAlbumTraits() != contentItemMetadataProtobuf.hasAlbumTraits()) {
            return false;
        }
        if ((hasAlbumTraits() && this.albumTraits_ != contentItemMetadataProtobuf.albumTraits_) || hasPlaylistTraits() != contentItemMetadataProtobuf.hasPlaylistTraits()) {
            return false;
        }
        if ((hasPlaylistTraits() && this.playlistTraits_ != contentItemMetadataProtobuf.playlistTraits_) || hasPreferredFormat() != contentItemMetadataProtobuf.hasPreferredFormat()) {
            return false;
        }
        if ((hasPreferredFormat() && !getPreferredFormat().equals(contentItemMetadataProtobuf.getPreferredFormat())) || hasActiveFormat() != contentItemMetadataProtobuf.hasActiveFormat()) {
            return false;
        }
        if ((hasActiveFormat() && !getActiveFormat().equals(contentItemMetadataProtobuf.getActiveFormat())) || hasActiveFormatJustification() != contentItemMetadataProtobuf.hasActiveFormatJustification()) {
            return false;
        }
        if ((hasActiveFormatJustification() && this.activeFormatJustification_ != contentItemMetadataProtobuf.activeFormatJustification_) || hasFormatTierPreference() != contentItemMetadataProtobuf.hasFormatTierPreference()) {
            return false;
        }
        if ((hasFormatTierPreference() && this.formatTierPreference_ != contentItemMetadataProtobuf.formatTierPreference_) || hasAudioRoute() != contentItemMetadataProtobuf.hasAudioRoute()) {
            return false;
        }
        if ((hasAudioRoute() && !getAudioRoute().equals(contentItemMetadataProtobuf.getAudioRoute())) || !getAlternativeFormatsList().equals(contentItemMetadataProtobuf.getAlternativeFormatsList()) || hasIsAdvertisement() != contentItemMetadataProtobuf.hasIsAdvertisement()) {
            return false;
        }
        if ((hasIsAdvertisement() && getIsAdvertisement() != contentItemMetadataProtobuf.getIsAdvertisement()) || hasHasAlternativeFormats() != contentItemMetadataProtobuf.hasHasAlternativeFormats()) {
            return false;
        }
        if ((hasHasAlternativeFormats() && getHasAlternativeFormats() != contentItemMetadataProtobuf.getHasAlternativeFormats()) || hasParticipantName() != contentItemMetadataProtobuf.hasParticipantName()) {
            return false;
        }
        if ((hasParticipantName() && !getParticipantName().equals(contentItemMetadataProtobuf.getParticipantName())) || hasParticipantIdentifier() != contentItemMetadataProtobuf.hasParticipantIdentifier()) {
            return false;
        }
        if ((hasParticipantIdentifier() && !getParticipantIdentifier().equals(contentItemMetadataProtobuf.getParticipantIdentifier())) || hasClassicalWork() != contentItemMetadataProtobuf.hasClassicalWork()) {
            return false;
        }
        if ((hasClassicalWork() && !getClassicalWork().equals(contentItemMetadataProtobuf.getClassicalWork())) || hasReportingAdamID() != contentItemMetadataProtobuf.hasReportingAdamID()) {
            return false;
        }
        if ((hasReportingAdamID() && getReportingAdamID() != contentItemMetadataProtobuf.getReportingAdamID()) || hasLyricsAdamID() != contentItemMetadataProtobuf.hasLyricsAdamID()) {
            return false;
        }
        if ((hasLyricsAdamID() && getLyricsAdamID() != contentItemMetadataProtobuf.getLyricsAdamID()) || hasITunesStoreAlbumArtistIdentifier() != contentItemMetadataProtobuf.hasITunesStoreAlbumArtistIdentifier()) {
            return false;
        }
        if ((hasITunesStoreAlbumArtistIdentifier() && getITunesStoreAlbumArtistIdentifier() != contentItemMetadataProtobuf.getITunesStoreAlbumArtistIdentifier()) || hasDurationStringLocalizationKey() != contentItemMetadataProtobuf.hasDurationStringLocalizationKey()) {
            return false;
        }
        if ((hasDurationStringLocalizationKey() && !getDurationStringLocalizationKey().equals(contentItemMetadataProtobuf.getDurationStringLocalizationKey())) || hasIsResolvableParticipant() != contentItemMetadataProtobuf.hasIsResolvableParticipant()) {
            return false;
        }
        if ((!hasIsResolvableParticipant() || getIsResolvableParticipant() == contentItemMetadataProtobuf.getIsResolvableParticipant()) && hasInternationalStandardRecordingCode() == contentItemMetadataProtobuf.hasInternationalStandardRecordingCode()) {
            return (!hasInternationalStandardRecordingCode() || getInternationalStandardRecordingCode().equals(contentItemMetadataProtobuf.getInternationalStandardRecordingCode())) && getUnknownFields().equals(contentItemMetadataProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioFormatProtobuf getActiveFormat() {
        AudioFormatProtobuf audioFormatProtobuf = this.activeFormat_;
        return audioFormatProtobuf == null ? AudioFormatProtobuf.getDefaultInstance() : audioFormatProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioFormatJustification getActiveFormatJustification() {
        AudioFormatJustification audioFormatJustificationForNumber = AudioFormatJustification.forNumber(this.activeFormatJustification_);
        return audioFormatJustificationForNumber == null ? AudioFormatJustification.AudioFormatJustification_Unknown : audioFormatJustificationForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioFormatProtobufOrBuilder getActiveFormatOrBuilder() {
        AudioFormatProtobuf audioFormatProtobuf = this.activeFormat_;
        return audioFormatProtobuf == null ? AudioFormatProtobuf.getDefaultInstance() : audioFormatProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getAlbumArtistName() {
        Object obj = this.albumArtistName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.albumArtistName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getAlbumArtistNameBytes() {
        Object obj = this.albumArtistName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.albumArtistName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getAlbumName() {
        Object obj = this.albumName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.albumName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getAlbumNameBytes() {
        Object obj = this.albumName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.albumName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AlbumTrait getAlbumTraits() {
        AlbumTrait albumTraitForNumber = AlbumTrait.forNumber(this.albumTraits_);
        return albumTraitForNumber == null ? AlbumTrait.AlbumTrait_None : albumTraitForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getAlbumYear() {
        Object obj = this.albumYear_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.albumYear_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getAlbumYearBytes() {
        Object obj = this.albumYear_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.albumYear_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioFormatProtobuf getAlternativeFormats(int i10) {
        return this.alternativeFormats_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getAlternativeFormatsCount() {
        return this.alternativeFormats_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public List<AudioFormatProtobuf> getAlternativeFormatsList() {
        return this.alternativeFormats_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioFormatProtobufOrBuilder getAlternativeFormatsOrBuilder(int i10) {
        return this.alternativeFormats_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public List<? extends AudioFormatProtobufOrBuilder> getAlternativeFormatsOrBuilderList() {
        return this.alternativeFormats_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getAppMetricsData() {
        return this.appMetricsData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getArtworkAvailable() {
        return this.artworkAvailable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getArtworkDataHeightDeprecated() {
        return this.artworkDataHeightDeprecated_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getArtworkDataWidthDeprecated() {
        return this.artworkDataWidthDeprecated_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getArtworkFileURL() {
        Object obj = this.artworkFileURL_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.artworkFileURL_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getArtworkFileURLBytes() {
        Object obj = this.artworkFileURL_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.artworkFileURL_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getArtworkIdentifier() {
        Object obj = this.artworkIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.artworkIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getArtworkIdentifierBytes() {
        Object obj = this.artworkIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.artworkIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getArtworkMIMEType() {
        Object obj = this.artworkMIMEType_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.artworkMIMEType_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getArtworkMIMETypeBytes() {
        Object obj = this.artworkMIMEType_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.artworkMIMEType_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getArtworkURL() {
        Object obj = this.artworkURL_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.artworkURL_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getArtworkURLBytes() {
        Object obj = this.artworkURL_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.artworkURL_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getArtworkURLTemplatesData() {
        return this.artworkURLTemplatesData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getAssetURLString() {
        Object obj = this.assetURLString_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.assetURLString_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getAssetURLStringBytes() {
        Object obj = this.assetURLString_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.assetURLString_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioRouteProtobuf getAudioRoute() {
        AudioRouteProtobuf audioRouteProtobuf = this.audioRoute_;
        return audioRouteProtobuf == null ? AudioRouteProtobuf.getDefaultInstance() : audioRouteProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioRouteProtobufOrBuilder getAudioRouteOrBuilder() {
        AudioRouteProtobuf audioRouteProtobuf = this.audioRoute_;
        return audioRouteProtobuf == null ? AudioRouteProtobuf.getDefaultInstance() : audioRouteProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getBrandIdentifier() {
        Object obj = this.brandIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.brandIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getBrandIdentifierBytes() {
        Object obj = this.brandIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.brandIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getChapterCount() {
        return this.chapterCount_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getClassicalWork() {
        Object obj = this.classicalWork_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.classicalWork_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getClassicalWorkBytes() {
        Object obj = this.classicalWork_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.classicalWork_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getCollectionIdentifier() {
        Object obj = this.collectionIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.collectionIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getCollectionIdentifierBytes() {
        Object obj = this.collectionIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.collectionIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getCollectionInfoData() {
        return this.collectionInfoData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getComposer() {
        Object obj = this.composer_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.composer_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getComposerBytes() {
        Object obj = this.composer_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.composer_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getContentIdentifier() {
        Object obj = this.contentIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.contentIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getContentIdentifierBytes() {
        Object obj = this.contentIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.contentIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getCurrentPlaybackDateData() {
        return this.currentPlaybackDateData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public float getDefaultPlaybackRate() {
        return this.defaultPlaybackRate_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getDeviceSpecificUserInfoData() {
        return this.deviceSpecificUserInfoData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getDirectorName() {
        Object obj = this.directorName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.directorName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getDirectorNameBytes() {
        Object obj = this.directorName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.directorName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getDiscNumber() {
        return this.discNumber_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public float getDownloadProgress() {
        return this.downloadProgress_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getDownloadState() {
        return this.downloadState_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public double getDuration() {
        return this.duration_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getDurationStringLocalizationKey() {
        Object obj = this.durationStringLocalizationKey_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.durationStringLocalizationKey_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getDurationStringLocalizationKeyBytes() {
        Object obj = this.durationStringLocalizationKey_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.durationStringLocalizationKey_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getEditingStyleFlags() {
        return this.editingStyleFlags_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public double getElapsedTime() {
        return this.elapsedTime_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public double getElapsedTimeTimestamp() {
        return this.elapsedTimeTimestamp_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getEpisodeNumber() {
        return this.episodeNumber_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getEpisodeType() {
        return this.episodeType_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioFormatTierPreference getFormatTierPreference() {
        AudioFormatTierPreference audioFormatTierPreferenceForNumber = AudioFormatTierPreference.forNumber(this.formatTierPreference_);
        return audioFormatTierPreferenceForNumber == null ? AudioFormatTierPreference.LowBandwidthStereo : audioFormatTierPreferenceForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getGenre() {
        Object obj = this.genre_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.genre_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getGenreBytes() {
        Object obj = this.genre_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.genre_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getHasAlternativeFormats() {
        return this.hasAlternativeFormats_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getITunesStoreAlbumArtistIdentifier() {
        return this.iTunesStoreAlbumArtistIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getITunesStoreAlbumIdentifier() {
        return this.iTunesStoreAlbumIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getITunesStoreArtistIdentifier() {
        return this.iTunesStoreArtistIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getITunesStoreIdentifier() {
        return this.iTunesStoreIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getITunesStoreSubscriptionIdentifier() {
        return this.iTunesStoreSubscriptionIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public double getInferredTimestamp() {
        return this.inferredTimestamp_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getInfoAvailable() {
        return this.infoAvailable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getInternationalStandardRecordingCode() {
        Object obj = this.internationalStandardRecordingCode_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.internationalStandardRecordingCode_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getInternationalStandardRecordingCodeBytes() {
        Object obj = this.internationalStandardRecordingCode_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.internationalStandardRecordingCode_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsAdvertisement() {
        return this.isAdvertisement_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsAlwaysLive() {
        return this.isAlwaysLive_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsContainer() {
        return this.isContainer_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsCurrentlyPlaying() {
        return this.isCurrentlyPlaying_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsExplicitItem() {
        return this.isExplicitItem_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsInWishList() {
        return this.isInWishList_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsLiked() {
        return this.isLiked_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsLoading() {
        return this.isLoading_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsPlayable() {
        return this.isPlayable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsResolvableParticipant() {
        return this.isResolvableParticipant_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsSharable() {
        return this.isSharable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsSteerable() {
        return this.isSteerable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getIsStreamingContent() {
        return this.isStreamingContent_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getLanguageOptionsAvailable() {
        return this.languageOptionsAvailable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getLegacyUniqueIdentifier() {
        return this.legacyUniqueIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getLocalizedContentRating() {
        Object obj = this.localizedContentRating_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.localizedContentRating_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getLocalizedContentRatingBytes() {
        Object obj = this.localizedContentRating_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.localizedContentRating_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getLocalizedDurationString() {
        Object obj = this.localizedDurationString_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.localizedDurationString_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getLocalizedDurationStringBytes() {
        Object obj = this.localizedDurationString_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.localizedDurationString_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getLyricsAdamID() {
        return this.lyricsAdamID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean getLyricsAvailable() {
        return this.lyricsAvailable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getLyricsURL() {
        Object obj = this.lyricsURL_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.lyricsURL_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getLyricsURLBytes() {
        Object obj = this.lyricsURL_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.lyricsURL_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getMediaSubType() {
        return this.mediaSubType_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getMediaType() {
        return this.mediaType_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getNowPlayingInfoData() {
        return this.nowPlayingInfoData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getNumberOfSections() {
        return this.numberOfSections_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<ContentItemMetadataProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getParticipantIdentifier() {
        Object obj = this.participantIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.participantIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getParticipantIdentifierBytes() {
        Object obj = this.participantIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.participantIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getParticipantName() {
        Object obj = this.participantName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.participantName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getParticipantNameBytes() {
        Object obj = this.participantName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.participantName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getPlayCount() {
        return this.playCount_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public float getPlaybackProgress() {
        return this.playbackProgress_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public float getPlaybackRate() {
        return this.playbackRate_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public PlaylistTrait getPlaylistTraits() {
        PlaylistTrait playlistTraitForNumber = PlaylistTrait.forNumber(this.playlistTraits_);
        return playlistTraitForNumber == null ? PlaylistTrait.PlaylistTrait_None : playlistTraitForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getPlaylistType() {
        return this.playlistType_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioFormatProtobuf getPreferredFormat() {
        AudioFormatProtobuf audioFormatProtobuf = this.preferredFormat_;
        return audioFormatProtobuf == null ? AudioFormatProtobuf.getDefaultInstance() : audioFormatProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AudioFormatProtobufOrBuilder getPreferredFormatOrBuilder() {
        AudioFormatProtobuf audioFormatProtobuf = this.preferredFormat_;
        return audioFormatProtobuf == null ? AudioFormatProtobuf.getDefaultInstance() : audioFormatProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getProfileIdentifier() {
        Object obj = this.profileIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.profileIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getProfileIdentifierBytes() {
        Object obj = this.profileIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.profileIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getPurchaseInfoData() {
        return this.purchaseInfoData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getRadioStationIdentifier() {
        return this.radioStationIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getRadioStationName() {
        Object obj = this.radioStationName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.radioStationName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getRadioStationNameBytes() {
        Object obj = this.radioStationName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.radioStationName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getRadioStationString() {
        Object obj = this.radioStationString_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.radioStationString_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getRadioStationStringBytes() {
        Object obj = this.radioStationString_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.radioStationString_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getRadioStationType() {
        return this.radioStationType_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public double getReleaseDate() {
        return this.releaseDate_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public long getReportingAdamID() {
        return this.reportingAdamID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getSeasonNumber() {
        return this.seasonNumber_;
    }

    /* JADX WARN: Failed to calculate best type for var: r2v66 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v66 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v66 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v66 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v70 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v70 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v76 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v76 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v78 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v78 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v82 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v82 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v88 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v88 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v66 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        /*
            Method dump skipped, instruction units count: 1530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.getSerializedSize():int");
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getSeriesName() {
        Object obj = this.seriesName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.seriesName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getSeriesNameBytes() {
        Object obj = this.seriesName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.seriesName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getServiceIdentifier() {
        Object obj = this.serviceIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.serviceIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getServiceIdentifierBytes() {
        Object obj = this.serviceIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.serviceIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public SongTrait getSongTraits() {
        SongTrait songTraitForNumber = SongTrait.forNumber(this.songTraits_);
        return songTraitForNumber == null ? SongTrait.SongTrait_None : songTraitForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public double getStartTime() {
        return this.startTime_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getSubtitle() {
        Object obj = this.subtitle_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.subtitle_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getSubtitleBytes() {
        Object obj = this.subtitle_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.subtitle_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getTitle() {
        Object obj = this.title_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.title_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getTitleBytes() {
        Object obj = this.title_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.title_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getTotalDiscCount() {
        return this.totalDiscCount_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getTotalTrackCount() {
        return this.totalTrackCount_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public String getTrackArtistName() {
        Object obj = this.trackArtistName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.trackArtistName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getTrackArtistNameBytes() {
        Object obj = this.trackArtistName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.trackArtistName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public int getTrackNumber() {
        return this.trackNumber_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public AbstractC17989h getUserInfoData() {
        return this.userInfoData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasActiveFormat() {
        return (this.bitField2_ & 4194304) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasActiveFormatJustification() {
        return (this.bitField2_ & 8388608) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasAlbumArtistName() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasAlbumName() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasAlbumTraits() {
        return (this.bitField2_ & 524288) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasAlbumYear() {
        return (this.bitField2_ & 131072) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasAppMetricsData() {
        return (this.bitField1_ & 16777216) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasArtworkAvailable() {
        return (this.bitField0_ & 262144) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasArtworkDataHeightDeprecated() {
        return (this.bitField2_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasArtworkDataWidthDeprecated() {
        return (this.bitField2_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasArtworkFileURL() {
        return (this.bitField2_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasArtworkIdentifier() {
        return (this.bitField2_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasArtworkMIMEType() {
        return (this.bitField0_ & 536870912) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasArtworkURL() {
        return (this.bitField1_ & Integer.MIN_VALUE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasArtworkURLTemplatesData() {
        return (this.bitField2_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasAssetURLString() {
        return (this.bitField0_ & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasAudioRoute() {
        return (this.bitField2_ & 33554432) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasBrandIdentifier() {
        return (this.bitField2_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasChapterCount() {
        return (this.bitField1_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasClassicalWork() {
        return (this.bitField2_ & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasCollectionIdentifier() {
        return (this.bitField0_ & 67108864) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasCollectionInfoData() {
        return (this.bitField2_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasComposer() {
        return (this.bitField0_ & Integer.MIN_VALUE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasContentIdentifier() {
        return (this.bitField1_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasCurrentPlaybackDateData() {
        return (this.bitField2_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasDefaultPlaybackRate() {
        return (this.bitField1_ & 2097152) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasDeviceSpecificUserInfoData() {
        return (this.bitField2_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasDirectorName() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasDiscNumber() {
        return (this.bitField1_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasDownloadProgress() {
        return (this.bitField1_ & 8388608) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasDownloadState() {
        return (this.bitField1_ & 4194304) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasDuration() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasDurationStringLocalizationKey() {
        return (this.bitField3_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasEditingStyleFlags() {
        return (this.bitField0_ & 8388608) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasElapsedTime() {
        return (this.bitField1_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasElapsedTimeTimestamp() {
        return (this.bitField2_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasEpisodeNumber() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasEpisodeType() {
        return (this.bitField2_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasFormatTierPreference() {
        return (this.bitField2_ & 16777216) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasGenre() {
        return (this.bitField1_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasHasAlternativeFormats() {
        return (this.bitField2_ & 134217728) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasITunesStoreAlbumArtistIdentifier() {
        return (this.bitField3_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasITunesStoreAlbumIdentifier() {
        return (this.bitField1_ & 524288) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasITunesStoreArtistIdentifier() {
        return (this.bitField1_ & 262144) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasITunesStoreIdentifier() {
        return (this.bitField1_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasITunesStoreSubscriptionIdentifier() {
        return (this.bitField1_ & 131072) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasInferredTimestamp() {
        return (this.bitField2_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasInfoAvailable() {
        return (this.bitField0_ & 524288) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasInternationalStandardRecordingCode() {
        return (this.bitField3_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsAdvertisement() {
        return (this.bitField2_ & 67108864) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsAlwaysLive() {
        return (this.bitField1_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsContainer() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsCurrentlyPlaying() {
        return (this.bitField0_ & 33554432) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsExplicitItem() {
        return (this.bitField0_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsInWishList() {
        return (this.bitField1_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsLiked() {
        return (this.bitField1_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsLoading() {
        return (this.bitField2_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsPlayable() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsResolvableParticipant() {
        return (this.bitField3_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsSharable() {
        return (this.bitField1_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsSteerable() {
        return (this.bitField1_ & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasIsStreamingContent() {
        return (this.bitField0_ & 16777216) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasLanguageOptionsAvailable() {
        return (this.bitField0_ & 1048576) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasLegacyUniqueIdentifier() {
        return (this.bitField2_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasLocalizedContentRating() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasLocalizedDurationString() {
        return (this.bitField2_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasLyricsAdamID() {
        return (this.bitField3_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasLyricsAvailable() {
        return (this.bitField0_ & 4194304) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasLyricsURL() {
        return (this.bitField2_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasMediaSubType() {
        return (this.bitField1_ & 134217728) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasMediaType() {
        return (this.bitField1_ & 67108864) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasNowPlayingInfoData() {
        return (this.bitField1_ & 268435456) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasNumberOfSections() {
        return (this.bitField0_ & 2097152) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasParticipantIdentifier() {
        return (this.bitField2_ & 536870912) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasParticipantName() {
        return (this.bitField2_ & 268435456) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasPlayCount() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasPlaybackProgress() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasPlaybackRate() {
        return (this.bitField1_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasPlaylistTraits() {
        return (this.bitField2_ & 1048576) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasPlaylistType() {
        return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasPreferredFormat() {
        return (this.bitField2_ & 2097152) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasProfileIdentifier() {
        return (this.bitField0_ & 134217728) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasPurchaseInfoData() {
        return (this.bitField1_ & 1048576) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasRadioStationIdentifier() {
        return (this.bitField1_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasRadioStationName() {
        return (this.bitField1_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasRadioStationString() {
        return (this.bitField1_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasRadioStationType() {
        return (this.bitField0_ & 131072) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasReleaseDate() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasReportingAdamID() {
        return (this.bitField2_ & Integer.MIN_VALUE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasSeasonNumber() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasSeriesName() {
        return (this.bitField1_ & 33554432) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasServiceIdentifier() {
        return (this.bitField2_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasSongTraits() {
        return (this.bitField2_ & 262144) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasStartTime() {
        return (this.bitField0_ & 268435456) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasSubtitle() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasTitle() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasTotalDiscCount() {
        return (this.bitField1_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasTotalTrackCount() {
        return (this.bitField1_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasTrackArtistName() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasTrackNumber() {
        return (this.bitField1_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder
    public boolean hasUserInfoData() {
        return (this.bitField1_ & 536870912) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasTitle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getTitle().hashCode();
        }
        if (hasSubtitle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getSubtitle().hashCode();
        }
        if (hasIsContainer()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getIsContainer());
        }
        if (hasIsPlayable()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23277b(getIsPlayable());
        }
        if (hasPlaybackProgress()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + Float.floatToIntBits(getPlaybackProgress());
        }
        if (hasAlbumName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getAlbumName().hashCode();
        }
        if (hasTrackArtistName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getTrackArtistName().hashCode();
        }
        if (hasAlbumArtistName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getAlbumArtistName().hashCode();
        }
        if (hasDirectorName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getDirectorName().hashCode();
        }
        if (hasSeasonNumber()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + getSeasonNumber();
        }
        if (hasEpisodeNumber()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 11, 53) + getEpisodeNumber();
        }
        if (hasReleaseDate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 12, 53) + C17949K.m23278c(Double.doubleToLongBits(getReleaseDate()));
        }
        if (hasPlayCount()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 13, 53) + getPlayCount();
        }
        if (hasDuration()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 14, 53) + C17949K.m23278c(Double.doubleToLongBits(getDuration()));
        }
        if (hasLocalizedContentRating()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 15, 53) + getLocalizedContentRating().hashCode();
        }
        if (hasIsExplicitItem()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 16, 53) + C17949K.m23277b(getIsExplicitItem());
        }
        if (hasPlaylistType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 17, 53) + getPlaylistType();
        }
        if (hasRadioStationType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 18, 53) + getRadioStationType();
        }
        if (hasArtworkAvailable()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 19, 53) + C17949K.m23277b(getArtworkAvailable());
        }
        if (hasInfoAvailable()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 21, 53) + C17949K.m23277b(getInfoAvailable());
        }
        if (hasLanguageOptionsAvailable()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 22, 53) + C17949K.m23277b(getLanguageOptionsAvailable());
        }
        if (hasNumberOfSections()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 23, 53) + getNumberOfSections();
        }
        if (hasLyricsAvailable()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 24, 53) + C17949K.m23277b(getLyricsAvailable());
        }
        if (hasEditingStyleFlags()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 25, 53) + getEditingStyleFlags();
        }
        if (hasIsStreamingContent()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 26, 53) + C17949K.m23277b(getIsStreamingContent());
        }
        if (hasIsCurrentlyPlaying()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 27, 53) + C17949K.m23277b(getIsCurrentlyPlaying());
        }
        if (hasCollectionIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 28, 53) + getCollectionIdentifier().hashCode();
        }
        if (hasProfileIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 29, 53) + getProfileIdentifier().hashCode();
        }
        if (hasStartTime()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 30, 53) + C17949K.m23278c(Double.doubleToLongBits(getStartTime()));
        }
        if (hasArtworkMIMEType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 31, 53) + getArtworkMIMEType().hashCode();
        }
        if (hasAssetURLString()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 32, 53) + getAssetURLString().hashCode();
        }
        if (hasComposer()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 33, 53) + getComposer().hashCode();
        }
        if (hasDiscNumber()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 34, 53) + getDiscNumber();
        }
        if (hasElapsedTime()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 35, 53) + C17949K.m23278c(Double.doubleToLongBits(getElapsedTime()));
        }
        if (hasGenre()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 36, 53) + getGenre().hashCode();
        }
        if (hasIsAlwaysLive()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 37, 53) + C17949K.m23277b(getIsAlwaysLive());
        }
        if (hasPlaybackRate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 39, 53) + Float.floatToIntBits(getPlaybackRate());
        }
        if (hasChapterCount()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 40, 53) + getChapterCount();
        }
        if (hasTotalDiscCount()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 41, 53) + getTotalDiscCount();
        }
        if (hasTotalTrackCount()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 42, 53) + getTotalTrackCount();
        }
        if (hasTrackNumber()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 43, 53) + getTrackNumber();
        }
        if (hasContentIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 44, 53) + getContentIdentifier().hashCode();
        }
        if (hasIsSharable()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 46, 53) + C17949K.m23277b(getIsSharable());
        }
        if (hasIsLiked()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 48, 53) + C17949K.m23277b(getIsLiked());
        }
        if (hasIsInWishList()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 49, 53) + C17949K.m23277b(getIsInWishList());
        }
        if (hasRadioStationIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 50, 53) + C17949K.m23278c(getRadioStationIdentifier());
        }
        if (hasRadioStationName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 52, 53) + getRadioStationName().hashCode();
        }
        if (hasRadioStationString()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 53, 53) + getRadioStationString().hashCode();
        }
        if (hasITunesStoreIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 54, 53) + C17949K.m23278c(getITunesStoreIdentifier());
        }
        if (hasITunesStoreSubscriptionIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 55, 53) + C17949K.m23278c(getITunesStoreSubscriptionIdentifier());
        }
        if (hasITunesStoreArtistIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 56, 53) + C17949K.m23278c(getITunesStoreArtistIdentifier());
        }
        if (hasITunesStoreAlbumIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 57, 53) + C17949K.m23278c(getITunesStoreAlbumIdentifier());
        }
        if (hasPurchaseInfoData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 58, 53) + getPurchaseInfoData().hashCode();
        }
        if (hasDefaultPlaybackRate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 59, 53) + Float.floatToIntBits(getDefaultPlaybackRate());
        }
        if (hasDownloadState()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 60, 53) + getDownloadState();
        }
        if (hasDownloadProgress()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 61, 53) + Float.floatToIntBits(getDownloadProgress());
        }
        if (hasAppMetricsData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 62, 53) + getAppMetricsData().hashCode();
        }
        if (hasSeriesName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 63, 53) + getSeriesName().hashCode();
        }
        if (hasMediaType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 64, 53) + getMediaType();
        }
        if (hasMediaSubType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 65, 53) + getMediaSubType();
        }
        if (hasNowPlayingInfoData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 67, 53) + getNowPlayingInfoData().hashCode();
        }
        if (hasUserInfoData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 68, 53) + getUserInfoData().hashCode();
        }
        if (hasIsSteerable()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 69, 53) + C17949K.m23277b(getIsSteerable());
        }
        if (hasArtworkURL()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 70, 53) + getArtworkURL().hashCode();
        }
        if (hasLyricsURL()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 71, 53) + getLyricsURL().hashCode();
        }
        if (hasDeviceSpecificUserInfoData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 72, 53) + getDeviceSpecificUserInfoData().hashCode();
        }
        if (hasCollectionInfoData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 73, 53) + getCollectionInfoData().hashCode();
        }
        if (hasElapsedTimeTimestamp()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 74, 53) + C17949K.m23278c(Double.doubleToLongBits(getElapsedTimeTimestamp()));
        }
        if (hasInferredTimestamp()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 75, 53) + C17949K.m23278c(Double.doubleToLongBits(getInferredTimestamp()));
        }
        if (hasServiceIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 76, 53) + getServiceIdentifier().hashCode();
        }
        if (hasArtworkDataWidthDeprecated()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 77, 53) + getArtworkDataWidthDeprecated();
        }
        if (hasArtworkDataHeightDeprecated()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 78, 53) + getArtworkDataHeightDeprecated();
        }
        if (hasCurrentPlaybackDateData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 79, 53) + getCurrentPlaybackDateData().hashCode();
        }
        if (hasArtworkIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 80, 53) + getArtworkIdentifier().hashCode();
        }
        if (hasIsLoading()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 81, 53) + C17949K.m23277b(getIsLoading());
        }
        if (hasArtworkURLTemplatesData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 82, 53) + getArtworkURLTemplatesData().hashCode();
        }
        if (hasLegacyUniqueIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 83, 53) + C17949K.m23278c(getLegacyUniqueIdentifier());
        }
        if (hasEpisodeType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 84, 53) + getEpisodeType();
        }
        if (hasArtworkFileURL()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 85, 53) + getArtworkFileURL().hashCode();
        }
        if (hasBrandIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 86, 53) + getBrandIdentifier().hashCode();
        }
        if (hasLocalizedDurationString()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 87, 53) + getLocalizedDurationString().hashCode();
        }
        if (hasAlbumYear()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 88, 53) + getAlbumYear().hashCode();
        }
        if (hasSongTraits()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 89, 53) + this.songTraits_;
        }
        if (hasAlbumTraits()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 90, 53) + this.albumTraits_;
        }
        if (hasPlaylistTraits()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 91, 53) + this.playlistTraits_;
        }
        if (hasPreferredFormat()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 92, 53) + getPreferredFormat().hashCode();
        }
        if (hasActiveFormat()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 93, 53) + getActiveFormat().hashCode();
        }
        if (hasActiveFormatJustification()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 94, 53) + this.activeFormatJustification_;
        }
        if (hasFormatTierPreference()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 95, 53) + this.formatTierPreference_;
        }
        if (hasAudioRoute()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 96, 53) + getAudioRoute().hashCode();
        }
        if (getAlternativeFormatsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 97, 53) + getAlternativeFormatsList().hashCode();
        }
        if (hasIsAdvertisement()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 98, 53) + C17949K.m23277b(getIsAdvertisement());
        }
        if (hasHasAlternativeFormats()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 99, 53) + C17949K.m23277b(getHasAlternativeFormats());
        }
        if (hasParticipantName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 100, 53) + getParticipantName().hashCode();
        }
        if (hasParticipantIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 101, 53) + getParticipantIdentifier().hashCode();
        }
        if (hasClassicalWork()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 102, 53) + getClassicalWork().hashCode();
        }
        if (hasReportingAdamID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 103, 53) + C17949K.m23278c(getReportingAdamID());
        }
        if (hasLyricsAdamID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 104, 53) + C17949K.m23278c(getLyricsAdamID());
        }
        if (hasITunesStoreAlbumArtistIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 105, 53) + C17949K.m23278c(getITunesStoreAlbumArtistIdentifier());
        }
        if (hasDurationStringLocalizationKey()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 106, 53) + getDurationStringLocalizationKey().hashCode();
        }
        if (hasIsResolvableParticipant()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 107, 53) + C17949K.m23277b(getIsResolvableParticipant());
        }
        if (hasInternationalStandardRecordingCode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 108, 53) + getInternationalStandardRecordingCode().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRContentItemProto.internal_static_ContentItemMetadataProtobuf_fieldAccessorTable;
        fVar.m23256c(ContentItemMetadataProtobuf.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new ContentItemMetadataProtobuf();
    }

    /* JADX WARN: Failed to calculate best type for var: r2v106 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v106 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v108 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v108 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v110 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v110 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v112 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v112 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v114 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v114 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v116 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v116 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v118 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v118 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v120 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v120 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v122 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v122 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v124 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v124 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v132 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v132 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v68 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v68 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v68 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(com.google.protobuf.AbstractC17995k r30) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.writeTo(com.google.protobuf.k):void");
    }

    private ContentItemMetadataProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.title_ = "";
        this.subtitle_ = "";
        this.isContainer_ = false;
        this.isPlayable_ = false;
        this.playbackProgress_ = 0.0f;
        this.albumName_ = "";
        this.trackArtistName_ = "";
        this.albumArtistName_ = "";
        this.directorName_ = "";
        this.seasonNumber_ = 0;
        this.episodeNumber_ = 0;
        this.releaseDate_ = 0.0d;
        this.playCount_ = 0;
        this.duration_ = 0.0d;
        this.localizedContentRating_ = "";
        this.isExplicitItem_ = false;
        this.playlistType_ = 0;
        this.radioStationType_ = 0;
        this.artworkAvailable_ = false;
        this.infoAvailable_ = false;
        this.languageOptionsAvailable_ = false;
        this.numberOfSections_ = 0;
        this.lyricsAvailable_ = false;
        this.editingStyleFlags_ = 0;
        this.isStreamingContent_ = false;
        this.isCurrentlyPlaying_ = false;
        this.collectionIdentifier_ = "";
        this.profileIdentifier_ = "";
        this.startTime_ = 0.0d;
        this.artworkMIMEType_ = "";
        this.assetURLString_ = "";
        this.composer_ = "";
        this.discNumber_ = 0;
        this.elapsedTime_ = 0.0d;
        this.genre_ = "";
        this.isAlwaysLive_ = false;
        this.playbackRate_ = 0.0f;
        this.chapterCount_ = 0;
        this.totalDiscCount_ = 0;
        this.totalTrackCount_ = 0;
        this.trackNumber_ = 0;
        this.contentIdentifier_ = "";
        this.isSharable_ = false;
        this.isLiked_ = false;
        this.isInWishList_ = false;
        this.radioStationIdentifier_ = 0L;
        this.radioStationName_ = "";
        this.radioStationString_ = "";
        this.iTunesStoreIdentifier_ = 0L;
        this.iTunesStoreSubscriptionIdentifier_ = 0L;
        this.iTunesStoreArtistIdentifier_ = 0L;
        this.iTunesStoreAlbumIdentifier_ = 0L;
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        this.purchaseInfoData_ = hVar;
        this.defaultPlaybackRate_ = 0.0f;
        this.downloadState_ = 0;
        this.downloadProgress_ = 0.0f;
        this.appMetricsData_ = hVar;
        this.seriesName_ = "";
        this.mediaType_ = 0;
        this.mediaSubType_ = 0;
        this.nowPlayingInfoData_ = hVar;
        this.userInfoData_ = hVar;
        this.isSteerable_ = false;
        this.artworkURL_ = "";
        this.lyricsURL_ = "";
        this.deviceSpecificUserInfoData_ = hVar;
        this.collectionInfoData_ = hVar;
        this.elapsedTimeTimestamp_ = 0.0d;
        this.inferredTimestamp_ = 0.0d;
        this.serviceIdentifier_ = "";
        this.artworkDataWidthDeprecated_ = 0;
        this.artworkDataHeightDeprecated_ = 0;
        this.currentPlaybackDateData_ = hVar;
        this.artworkIdentifier_ = "";
        this.isLoading_ = false;
        this.artworkURLTemplatesData_ = hVar;
        this.legacyUniqueIdentifier_ = 0L;
        this.episodeType_ = 0;
        this.artworkFileURL_ = "";
        this.brandIdentifier_ = "";
        this.localizedDurationString_ = "";
        this.albumYear_ = "";
        this.songTraits_ = 0;
        this.albumTraits_ = 0;
        this.playlistTraits_ = 0;
        this.activeFormatJustification_ = 0;
        this.formatTierPreference_ = 1;
        this.isAdvertisement_ = false;
        this.hasAlternativeFormats_ = false;
        this.participantName_ = "";
        this.participantIdentifier_ = "";
        this.classicalWork_ = "";
        this.reportingAdamID_ = 0L;
        this.lyricsAdamID_ = 0L;
        this.iTunesStoreAlbumArtistIdentifier_ = 0L;
        this.durationStringLocalizationKey_ = "";
        this.isResolvableParticipant_ = false;
        this.internationalStandardRecordingCode_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(contentItemMetadataProtobuf);
    }

    public static ContentItemMetadataProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static ContentItemMetadataProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ContentItemMetadataProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static ContentItemMetadataProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ContentItemMetadataProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ContentItemMetadataProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ContentItemMetadataProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ContentItemMetadataProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static ContentItemMetadataProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ContentItemMetadataProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static ContentItemMetadataProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ContentItemMetadataProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static ContentItemMetadataProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (ContentItemMetadataProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static ContentItemMetadataProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (ContentItemMetadataProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }

    private ContentItemMetadataProtobuf() {
        this.title_ = "";
        this.subtitle_ = "";
        this.isContainer_ = false;
        this.isPlayable_ = false;
        this.playbackProgress_ = 0.0f;
        this.albumName_ = "";
        this.trackArtistName_ = "";
        this.albumArtistName_ = "";
        this.directorName_ = "";
        this.seasonNumber_ = 0;
        this.episodeNumber_ = 0;
        this.releaseDate_ = 0.0d;
        this.playCount_ = 0;
        this.duration_ = 0.0d;
        this.localizedContentRating_ = "";
        this.isExplicitItem_ = false;
        this.playlistType_ = 0;
        this.radioStationType_ = 0;
        this.artworkAvailable_ = false;
        this.infoAvailable_ = false;
        this.languageOptionsAvailable_ = false;
        this.numberOfSections_ = 0;
        this.lyricsAvailable_ = false;
        this.editingStyleFlags_ = 0;
        this.isStreamingContent_ = false;
        this.isCurrentlyPlaying_ = false;
        this.collectionIdentifier_ = "";
        this.profileIdentifier_ = "";
        this.startTime_ = 0.0d;
        this.artworkMIMEType_ = "";
        this.assetURLString_ = "";
        this.composer_ = "";
        this.discNumber_ = 0;
        this.elapsedTime_ = 0.0d;
        this.genre_ = "";
        this.isAlwaysLive_ = false;
        this.playbackRate_ = 0.0f;
        this.chapterCount_ = 0;
        this.totalDiscCount_ = 0;
        this.totalTrackCount_ = 0;
        this.trackNumber_ = 0;
        this.contentIdentifier_ = "";
        this.isSharable_ = false;
        this.isLiked_ = false;
        this.isInWishList_ = false;
        this.radioStationIdentifier_ = 0L;
        this.radioStationName_ = "";
        this.radioStationString_ = "";
        this.iTunesStoreIdentifier_ = 0L;
        this.iTunesStoreSubscriptionIdentifier_ = 0L;
        this.iTunesStoreArtistIdentifier_ = 0L;
        this.iTunesStoreAlbumIdentifier_ = 0L;
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        this.purchaseInfoData_ = hVar;
        this.defaultPlaybackRate_ = 0.0f;
        this.downloadState_ = 0;
        this.downloadProgress_ = 0.0f;
        this.appMetricsData_ = hVar;
        this.seriesName_ = "";
        this.mediaType_ = 0;
        this.mediaSubType_ = 0;
        this.nowPlayingInfoData_ = hVar;
        this.userInfoData_ = hVar;
        this.isSteerable_ = false;
        this.artworkURL_ = "";
        this.lyricsURL_ = "";
        this.deviceSpecificUserInfoData_ = hVar;
        this.collectionInfoData_ = hVar;
        this.elapsedTimeTimestamp_ = 0.0d;
        this.inferredTimestamp_ = 0.0d;
        this.serviceIdentifier_ = "";
        this.artworkDataWidthDeprecated_ = 0;
        this.artworkDataHeightDeprecated_ = 0;
        this.currentPlaybackDateData_ = hVar;
        this.artworkIdentifier_ = "";
        this.isLoading_ = false;
        this.artworkURLTemplatesData_ = hVar;
        this.legacyUniqueIdentifier_ = 0L;
        this.episodeType_ = 0;
        this.artworkFileURL_ = "";
        this.brandIdentifier_ = "";
        this.localizedDurationString_ = "";
        this.albumYear_ = "";
        this.songTraits_ = 0;
        this.albumTraits_ = 0;
        this.playlistTraits_ = 0;
        this.activeFormatJustification_ = 0;
        this.formatTierPreference_ = 1;
        this.isAdvertisement_ = false;
        this.hasAlternativeFormats_ = false;
        this.participantName_ = "";
        this.participantIdentifier_ = "";
        this.classicalWork_ = "";
        this.reportingAdamID_ = 0L;
        this.lyricsAdamID_ = 0L;
        this.iTunesStoreAlbumArtistIdentifier_ = 0L;
        this.durationStringLocalizationKey_ = "";
        this.isResolvableParticipant_ = false;
        this.internationalStandardRecordingCode_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.title_ = "";
        this.subtitle_ = "";
        this.albumName_ = "";
        this.trackArtistName_ = "";
        this.albumArtistName_ = "";
        this.directorName_ = "";
        this.localizedContentRating_ = "";
        this.collectionIdentifier_ = "";
        this.profileIdentifier_ = "";
        this.artworkMIMEType_ = "";
        this.assetURLString_ = "";
        this.composer_ = "";
        this.genre_ = "";
        this.contentIdentifier_ = "";
        this.radioStationName_ = "";
        this.radioStationString_ = "";
        this.purchaseInfoData_ = hVar;
        this.appMetricsData_ = hVar;
        this.seriesName_ = "";
        this.nowPlayingInfoData_ = hVar;
        this.userInfoData_ = hVar;
        this.artworkURL_ = "";
        this.lyricsURL_ = "";
        this.deviceSpecificUserInfoData_ = hVar;
        this.collectionInfoData_ = hVar;
        this.serviceIdentifier_ = "";
        this.currentPlaybackDateData_ = hVar;
        this.artworkIdentifier_ = "";
        this.artworkURLTemplatesData_ = hVar;
        this.artworkFileURL_ = "";
        this.brandIdentifier_ = "";
        this.localizedDurationString_ = "";
        this.albumYear_ = "";
        this.songTraits_ = 0;
        this.albumTraits_ = 0;
        this.playlistTraits_ = 0;
        this.activeFormatJustification_ = 0;
        this.formatTierPreference_ = 1;
        this.alternativeFormats_ = Collections.EMPTY_LIST;
        this.participantName_ = "";
        this.participantIdentifier_ = "";
        this.classicalWork_ = "";
        this.durationStringLocalizationKey_ = "";
        this.internationalStandardRecordingCode_ = "";
    }
}
