package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding;
import com.apple.android.music.mediaapi.models.internals.AiTrait;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Notes;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import fk.C18558k0;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p149Gj.C1708A;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 92\u00020\u0001:\u00049:;<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J'\u0010)\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b/\u0010+J\u000f\u00100\u001a\u00020\u0019H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b2\u0010+J#\u00107\u001a\u0004\u0018\u0001062\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00105\u001a\u00020\u0019H\u0016¢\u0006\u0004\b7\u00108¨\u0006="}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/RadioStation;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/RadioStation;", com.apple.android.music.mediaapi.models.internals.Relationship.STATION_RELATIONSHIP_KEY, "(Lcom/apple/android/music/model/RadioStation;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/RadioStation;Lek/b;Ldk/e;)V", "write$Self", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "getTagline", "isVideo", "()Z", "getStationProviderName", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "Companion", "Relationship", "StreamingRadioSubType", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class RadioStation extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "RadioStation";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/RadioStation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/RadioStation;", "serializer", "()Lbk/c;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<RadioStation> serializer() {
            return RadioStation$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/RadioStation$Relationship;", "", "<init>", "()V", "EVENTS", "", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Relationship {
        public static final String EVENTS = "events";
        public static final Relationship INSTANCE = new Relationship();

        private Relationship() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/RadioStation$StreamingRadioSubType;", "", "typeId", "", "<init>", "(Ljava/lang/String;II)V", "getTypeId", "()I", "EPISODE", "SHOUTCAST", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum StreamingRadioSubType {
        EPISODE(1),
        SHOUTCAST(2);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int typeId;

        StreamingRadioSubType(int i10) {
            this.typeId = i10;
        }

        public static InterfaceC18961a<StreamingRadioSubType> getEntries() {
            return $ENTRIES;
        }

        public final int getTypeId() {
            return this.typeId;
        }
    }

    public /* synthetic */ RadioStation(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 9;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final String getStationProviderName() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getStationProviderName();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        EditorialNotes editorialNotes;
        String standard;
        EditorialNotes editorialNotes2;
        Attributes attributes = getAttributes();
        boolean zEqualsIgnoreCase = "EPISODE".equalsIgnoreCase(attributes != null ? attributes.getStreamingRadioSubType() : null);
        Attributes attributes2 = getAttributes();
        boolean zM26521c = attributes2 != null ? C19981l.m26521c(attributes2.getIsLive(), Boolean.TRUE) : false;
        if (zEqualsIgnoreCase || zM26521c) {
            Attributes attributes3 = getAttributes();
            return (attributes3 == null || (editorialNotes = attributes3.getEditorialNotes()) == null || (standard = editorialNotes.getStandard()) == null) ? getStationProviderName() : standard;
        }
        Attributes attributes4 = getAttributes();
        if (attributes4 == null || (editorialNotes2 = attributes4.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes2.getShort();
    }

    public final String getTagline() {
        EditorialNotes editorialNotes;
        Attributes attributes = getAttributes();
        if (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes.getTagline();
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isVideo() {
        Attributes attributes = getAttributes();
        return C19981l.m26521c(attributes != null ? attributes.getMediaKind() : null, MimeTypes.BASE_TYPE_VIDEO);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        Boolean boolIsLive;
        String kind;
        EditorialNotes editorialNotes;
        EditorialNotes editorialNotes2;
        EditorialNotes editorialNotes3;
        Long durationInMillis;
        AirTime airTime;
        String episodeNumber;
        String[] supportedDrms;
        com.apple.android.music.model.RadioStation radioStation = new com.apple.android.music.model.RadioStation();
        radioStation.setId(getId());
        radioStation.setTitle(getTitle());
        radioStation.setUrl(getUrl());
        radioStation.setImageUrl(getImageUrl());
        String tagline = null;
        radioStation.setRecommendationId(extras != null ? extras.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
        boolean zBooleanValue = false;
        radioStation.setLiveEventNow(extras != null ? extras.getBoolean("KEY_IS_LIVE_NOW") : false);
        String stationProviderName = getStationProviderName();
        if (stationProviderName == null) {
            Attributes attributes = getAttributes();
            stationProviderName = attributes != null ? attributes.getName() : null;
        }
        radioStation.setStationProviderName(stationProviderName);
        Attributes attributes2 = getAttributes();
        radioStation.setIsMediaKindVideo(C19981l.m26521c(attributes2 != null ? attributes2.getMediaKind() : null, MimeTypes.BASE_TYPE_VIDEO));
        Attributes attributes3 = getAttributes();
        radioStation.setSupportedDrms((attributes3 == null || (supportedDrms = attributes3.getSupportedDrms()) == null) ? null : C20236f0.m26722d(supportedDrms));
        Attributes attributes4 = getAttributes();
        radioStation.setStreamingRadioSubType(attributes4 != null ? attributes4.getStreamingRadioSubType() : null);
        Attributes attributes5 = getAttributes();
        radioStation.setEpisodeNumber((attributes5 == null || (episodeNumber = attributes5.getEpisodeNumber()) == null) ? null : C1731v.m2967q(episodeNumber));
        Attributes attributes6 = getAttributes();
        radioStation.setAirTime((attributes6 == null || (airTime = attributes6.getAirTime()) == null) ? null : airTime.toDataModelAirTime());
        Attributes attributes7 = getAttributes();
        radioStation.setPlaybackDuration(((attributes7 == null || (durationInMillis = attributes7.getDurationInMillis()) == null) ? 0L : durationInMillis.longValue()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
        Notes notes = new Notes();
        Attributes attributes8 = getAttributes();
        notes.setStandardNotes((attributes8 == null || (editorialNotes3 = attributes8.getEditorialNotes()) == null) ? null : editorialNotes3.getStandard());
        Attributes attributes9 = getAttributes();
        notes.setShortNotes((attributes9 == null || (editorialNotes2 = attributes9.getEditorialNotes()) == null) ? null : editorialNotes2.getShort());
        Attributes attributes10 = getAttributes();
        if (attributes10 != null && (editorialNotes = attributes10.getEditorialNotes()) != null) {
            tagline = editorialNotes.getTagline();
        }
        notes.setTagline(tagline);
        radioStation.setNotes(notes);
        Attributes attributes11 = getAttributes();
        if (attributes11 != null && (kind = attributes11.getKind()) != null) {
            try {
                com.apple.android.music.model.RadioStation.StationType stationTypeValueOf = com.apple.android.music.model.RadioStation.StationType.valueOf(C1708A.m2880k0(C1732w.m2974s(kind)).toString());
                radioStation.setRadioStationTypeId(stationTypeValueOf.typeId);
                stationTypeValueOf.toString();
            } catch (IllegalArgumentException unused) {
                C1708A.m2880k0(C1732w.m2974s(kind)).toString();
            }
        }
        Attributes attributes12 = getAttributes();
        if (attributes12 != null && (boolIsLive = attributes12.getIsLive()) != null) {
            zBooleanValue = boolIsLive.booleanValue();
        }
        radioStation.setIsLiveRadio(zBooleanValue);
        return radioStation;
    }

    public RadioStation() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadioStation(com.apple.android.music.model.RadioStation station) {
        String str;
        this();
        C19981l.m26525g(station, "station");
        setId(station.getId());
        setType(Type.STATIONS.getType());
        Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
        com.apple.android.music.model.Artwork artwork = station.artwork;
        attributes.setArtwork((artwork == null || (str = artwork.url) == null) ? null : new Artwork((Integer) null, (Integer) null, str, (String) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32763, (C19976g) null));
        setAttributes(attributes);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadioStation(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.STATIONS.getType());
    }
}
