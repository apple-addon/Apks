package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import bi.C10075n;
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
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.mediaapi.models.internals.Containers;
import com.apple.android.music.mediaapi.models.internals.Contributors;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.HighlightReel;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.MusicVideoLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Results;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Subtitle;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentRating;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import fk.C18558k0;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p053C9.C0583F;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 =2\u00020\u0001:\u0002>=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J'\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0019H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J#\u00107\u001a\u0004\u0018\u0001062\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00105\u001a\u00020\u0019H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b;\u0010<¨\u0006?"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/MusicVideo;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/MusicVideo;", "musicVideo", "(Lcom/apple/android/music/model/MusicVideo;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/MusicVideo;Lek/b;Ldk/e;)V", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "isVideo", "()Z", "", "getImageAspectRatio", "()F", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "createAttributes", "(Lcom/apple/android/music/model/MusicVideo;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "createLibraryAttributes", "(Lcom/apple/android/music/model/MusicVideo;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class MusicVideo extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/MusicVideo$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/MusicVideo;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<MusicVideo> serializer() {
            return MusicVideo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ MusicVideo(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x023e  */
    public final Attributes createAttributes(com.apple.android.music.model.MusicVideo musicVideo) {
        String str;
        ContentRating contentRating;
        Integer value;
        C19981l.m26525g(musicVideo, "musicVideo");
        Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
        attributes.setArtistName(musicVideo.getArtistName());
        com.apple.android.music.model.Artwork artwork = musicVideo.artwork;
        if (artwork != null) {
            attributes.setArtwork(new Artwork(Integer.valueOf(artwork.width), Integer.valueOf(artwork.height), artwork.url, artwork.bgColor, artwork.textColor1, artwork.textColor2, artwork.textColor3, artwork.textColor4, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32512, (C19976g) null));
        }
        attributes.setUrl(musicVideo.getUrl());
        attributes.setName(musicVideo.getTitle());
        attributes.setDiscNumber(Integer.valueOf(musicVideo.discNumber));
        attributes.setDurationInMillis(Long.valueOf(musicVideo.getPlaybackDuration() * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)));
        attributes.setHasLyrics(Boolean.valueOf(musicVideo.hasLyrics()));
        attributes.setDescription(new Description(musicVideo.getDescription(), musicVideo.getShortDescription()));
        if (musicVideo.getCollectionName() != null) {
            attributes.setAlbumName(musicVideo.getCollectionName());
        }
        attributes.setTrackNumber(Integer.valueOf(musicVideo.trackNumber));
        if (!musicVideo.isExplicit() && ((contentRating = musicVideo.getContentRating()) == null || !contentRating.isExplicit())) {
            ContentRating contentRating2 = musicVideo.getContentRating();
            if (contentRating2 != null && (value = contentRating2.getValue()) != null) {
                str = value.intValue() >= 500 ? com.apple.android.music.mediaapi.models.internals.ContentRating.EXPLICIT_VALUE : null;
            }
        }
        attributes.setContentRating(str);
        attributes.setDownloadProgress(Float.valueOf(musicVideo.getProgress()));
        return attributes;
    }

    public final LibraryAttributes createLibraryAttributes(com.apple.android.music.model.MusicVideo musicVideo) {
        C19981l.m26525g(musicVideo, "musicVideo");
        return new MusicVideoLibraryAttributes(musicVideo);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 2;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        Description description;
        Attributes attributes = getAttributes();
        if (attributes == null || (description = attributes.getDescription()) == null) {
            return null;
        }
        return description.getShort();
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public float getImageAspectRatio() {
        return 1.7777778f;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getArtistName();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isVideo() {
        return true;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        String string;
        Integer audioTraits;
        Float downloadProgress;
        Long durationInMillis;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Map<ArtworkVariantType, String> allArtworkTokens;
        com.apple.android.music.model.MusicVideo musicVideo = new com.apple.android.music.model.MusicVideo(getContentType());
        musicVideo.setId(getId());
        Long persistentId = getPersistentId();
        musicVideo.setPersistentId(persistentId != null ? persistentId.longValue() : musicVideo.getPersistentId());
        Long collectionPersistentId = getCollectionPersistentId();
        musicVideo.setCollectionPersistentId(collectionPersistentId != null ? collectionPersistentId.longValue() : musicVideo.getCollectionPersistentId());
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        musicVideo.setArtworkToken(libraryAttributes != null ? libraryAttributes.getFetchableArtworkToken() : null);
        LibraryAttributes libraryAttributes2 = getLibraryAttributes();
        if (libraryAttributes2 != null && (allArtworkTokens = libraryAttributes2.getAllArtworkTokens()) != null) {
            for (Map.Entry<ArtworkVariantType, String> entry : allArtworkTokens.entrySet()) {
                musicVideo.setArtworkToken(entry.getKey(), entry.getValue());
            }
        }
        musicVideo.setTitle(getTitle());
        Attributes attributes = getAttributes();
        musicVideo.setArtistName(attributes != null ? attributes.getArtistName() : null);
        Map<String, Relationship> relationships = getRelationships();
        if (relationships == null || (relationship = relationships.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null || (string = mediaEntity.getId()) == null) {
            string = extras != null ? extras.getString(MediaEntity.KEY_ARTIST_ID) : null;
        }
        musicVideo.setArtistId(string);
        musicVideo.setUrl(getUrl());
        musicVideo.setImageUrl(getImageUrl());
        musicVideo.setArtworkBGColor(getArtworkBGColor());
        musicVideo.setArtworkJoeColors(getArtworkJoeColors());
        musicVideo.setRecommendationId(extras != null ? extras.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
        Attributes attributes2 = getAttributes();
        musicVideo.setPlaybackDuration(((attributes2 == null || (durationInMillis = attributes2.getDurationInMillis()) == null) ? 0L : durationInMillis.longValue()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
        musicVideo.setExplicit(isExplicit());
        ContentRating contentRating = new ContentRating();
        contentRating.setExplicit(isExplicit());
        musicVideo.setContentRating(contentRating);
        musicVideo.setAvailable(isAvailable());
        LibraryAttributes libraryAttributes3 = getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes3 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes3 : null;
        musicVideo.setDownloadLocation(itemLibraryAttributes != null ? itemLibraryAttributes.getDownloadLocation() : null);
        LibraryAttributes libraryAttributes4 = getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes2 = libraryAttributes4 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes4 : null;
        musicVideo.setDownloadParams(itemLibraryAttributes2 != null ? itemLibraryAttributes2.getDownloadParams() : null);
        LibraryAttributes libraryAttributes5 = getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes3 = libraryAttributes5 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes5 : null;
        musicVideo.setPositionInPlaylist(itemLibraryAttributes3 != null ? itemLibraryAttributes3.getPositionInPlaylist() : -1);
        LibraryAttributes libraryAttributes6 = getLibraryAttributes();
        musicVideo.setDownloaded(libraryAttributes6 != null ? libraryAttributes6.getIsDownloaded() : false);
        LibraryAttributes libraryAttributes7 = getLibraryAttributes();
        musicVideo.setInLibrary(libraryAttributes7 != null ? libraryAttributes7.getInMyLibrary() : false);
        Attributes attributes3 = getAttributes();
        musicVideo.setProgress((attributes3 == null || (downloadProgress = attributes3.getDownloadProgress()) == null) ? 0.0f : downloadProgress.floatValue());
        Attributes attributes4 = getAttributes();
        musicVideo.setAudioTraits((attributes4 == null || (audioTraits = attributes4.getAudioTraits()) == null) ? AudioCapability.Undefined.getValue() : audioTraits.intValue());
        LibraryAttributes libraryAttributes8 = getLibraryAttributes();
        musicVideo.setLikeState(libraryAttributes8 != null ? libraryAttributes8.getLikeState() : 0);
        LibraryAttributes libraryAttributes9 = getLibraryAttributes();
        musicVideo.setPinAction(libraryAttributes9 != null ? libraryAttributes9.getPinAction() : 0);
        return musicVideo;
    }

    public MusicVideo() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicVideo(com.apple.android.music.model.MusicVideo musicVideo) {
        this();
        C19981l.m26525g(musicVideo, "musicVideo");
        setId(musicVideo.getId());
        setType(Type.MUSIC_VIDEOS.getType());
        setAttributes(createAttributes(musicVideo));
        setLibraryAttributes(createLibraryAttributes(musicVideo));
        setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, C0583F.m1141a(musicVideo), (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33538047, (C19976g) null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicVideo(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.MUSIC_VIDEOS.getType());
    }
}
