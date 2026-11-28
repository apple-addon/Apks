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
import com.apple.android.music.mediaapi.models.internals.Association;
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
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Results;
import com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Subtitle;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentRating;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18558k0;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p053C9.C0583F;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0017\u0018\u0000 A2\u00020\u0001:\u0002BAB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tB¿\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0002\u0010!J'\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0001H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b.\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u00101J#\u00106\u001a\u0004\u0018\u0001052\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0019H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u00101J\u001a\u0010;\u001a\u00020\u00192\b\u0010:\u001a\u0004\u0018\u000109H\u0096\u0002¢\u0006\u0004\b;\u0010<R$\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010=\u001a\u0004\b>\u0010+\"\u0004\b?\u0010@¨\u0006C"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Song;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/Song;", Relationship.SONG_RELATIONSHIP_KEY, "(Lcom/apple/android/music/model/Song;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "parentEntity", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Song;Lek/b;Ldk/e;)V", "shallowCopy", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSubtitle", "()Ljava/lang/String;", "getShortName", "getDescription", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getParentEntity", "setParentEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class Song extends MediaEntity {
    private MediaEntity parentEntity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, MediaEntity.INSTANCE.serializer()};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Song$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Song;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Song> serializer() {
            return Song$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Song(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, MediaEntity mediaEntity, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
        this.parentEntity = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0 ? null : mediaEntity;
    }

    public static final /* synthetic */ void write$Self(Song self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        MediaEntity.write$Self(self, output, serialDesc);
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (!output.mo24452u0(serialDesc) && self.parentEntity == null) {
            return;
        }
        output.mo3434Z(serialDesc, 13, interfaceC10091cArr[13], self.parentEntity);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(Object other) {
        Long persistentId;
        if (other != null && (other instanceof Song) && super.equals(other)) {
            Song song = (Song) other;
            if (song.getPersistentId() != null && (((persistentId = song.getPersistentId()) == null || persistentId.longValue() != 0) && C19981l.m26521c(song.getPersistentId(), getPersistentId()))) {
                Attributes attributes = song.getAttributes();
                Boolean isPlaying = attributes != null ? attributes.getIsPlaying() : null;
                Attributes attributes2 = getAttributes();
                if (C19981l.m26521c(isPlaying, attributes2 != null ? attributes2.getIsPlaying() : null)) {
                    LibraryAttributes libraryAttributes = song.getLibraryAttributes();
                    Boolean boolValueOf = libraryAttributes != null ? Boolean.valueOf(libraryAttributes.getIsDownloaded()) : null;
                    LibraryAttributes libraryAttributes2 = getLibraryAttributes();
                    if (C19981l.m26521c(boolValueOf, libraryAttributes2 != null ? Boolean.valueOf(libraryAttributes2.getIsDownloaded()) : null)) {
                        LibraryAttributes libraryAttributes3 = song.getLibraryAttributes();
                        Boolean boolValueOf2 = libraryAttributes3 != null ? Boolean.valueOf(libraryAttributes3.getInMyLibrary()) : null;
                        LibraryAttributes libraryAttributes4 = getLibraryAttributes();
                        if (C19981l.m26521c(boolValueOf2, libraryAttributes4 != null ? Boolean.valueOf(libraryAttributes4.getInMyLibrary()) : null)) {
                            Meta meta = song.getMeta();
                            Map<String, Association> associations = meta != null ? meta.getAssociations() : null;
                            Meta meta2 = getMeta();
                            if (C19981l.m26521c(associations, meta2 != null ? meta2.getAssociations() : null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 1;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final MediaEntity getParentEntity() {
        return this.parentEntity;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getShortName() {
        EditorialNotes editorialNotes;
        String str;
        Attributes attributes = getAttributes();
        return (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null || (str = editorialNotes.getShort()) == null) ? super.getShortName() : str;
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
    public int hashCode() {
        Integer numValueOf = Integer.valueOf(super.hashCode());
        Long persistentId = getPersistentId();
        Attributes attributes = getAttributes();
        Boolean isPlaying = attributes != null ? attributes.getIsPlaying() : null;
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        Boolean boolValueOf = libraryAttributes != null ? Boolean.valueOf(libraryAttributes.getIsDownloaded()) : null;
        LibraryAttributes libraryAttributes2 = getLibraryAttributes();
        Boolean boolValueOf2 = libraryAttributes2 != null ? Boolean.valueOf(libraryAttributes2.getInMyLibrary()) : null;
        Meta meta = getMeta();
        return Objects.hash(numValueOf, persistentId, isPlaying, boolValueOf, boolValueOf2, meta != null ? meta.getAssociations() : null);
    }

    public final void setParentEntity(MediaEntity mediaEntity) {
        this.parentEntity = mediaEntity;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public MediaEntity shallowCopy() {
        MediaEntity mediaEntityShallowCopy = super.shallowCopy();
        if (mediaEntityShallowCopy instanceof Song) {
            ((Song) mediaEntityShallowCopy).parentEntity = this.parentEntity;
        }
        return mediaEntityShallowCopy;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        return C0583F.m1142b(this, extras);
    }

    public Song() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Song(com.apple.android.music.model.Song song) {
        ContentRating contentRating;
        ContentRating contentRating2;
        Integer value;
        this();
        C19981l.m26525g(song, "song");
        setId(song.getId());
        String id2 = getId();
        if (id2 == null || id2.length() == 0) {
            song.getTitle();
        }
        setType(Type.SONGS.getType());
        Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
        attributes.setArtistName(song.getArtistName());
        attributes.setUrl(song.getUrl());
        attributes.setName(song.getTitle());
        attributes.setDiscNumber(Integer.valueOf(song.discNumber));
        attributes.setDurationInMillis(Long.valueOf(song.getPlaybackDuration() * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)));
        attributes.setHasLyrics(Boolean.valueOf(song.hasLyrics()));
        attributes.setHasTimeSyncedLyrics(Boolean.valueOf(song.hasTimeSyncedLyrics()));
        String collectionName = song.getCollectionName();
        attributes.setAlbumName(collectionName == null ? "" : collectionName);
        attributes.setTrackNumber(Integer.valueOf(song.trackNumber));
        attributes.setComposerName(song.getComposerName());
        attributes.setVocalAttenuationAllowed(Boolean.valueOf(song.isVocalAttenuationAllowed));
        if (song.artwork != null) {
            Integer numValueOf = Integer.valueOf(song.artwork.width);
            Integer numValueOf2 = Integer.valueOf(song.artwork.height);
            com.apple.android.music.model.Artwork artwork = song.artwork;
            attributes.setArtwork(new Artwork(numValueOf, numValueOf2, artwork.url, artwork.bgColor, artwork.textColor1, artwork.textColor2, artwork.textColor3, artwork.textColor4, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32512, (C19976g) null));
        }
        attributes.setContentRating((song.isExplicit() || ((contentRating = song.getContentRating()) != null && contentRating.isExplicit()) || !((contentRating2 = song.getContentRating()) == null || (value = contentRating2.getValue()) == null || value.intValue() < 500)) ? com.apple.android.music.mediaapi.models.internals.ContentRating.EXPLICIT_VALUE : null);
        attributes.setAudioTraits(Integer.valueOf(song.getAudioTraits()));
        attributes.setPlaylistEditorialSpatial(Boolean.valueOf(song.isPlaylistEditorialSpatial()));
        attributes.setDownloadProgress(Float.valueOf(song.getProgress()));
        attributes.setMovementNumber(Integer.valueOf(song.getMovementNumber()));
        attributes.setMovementName(song.movementName);
        attributes.setMovementCount(Integer.valueOf(song.getMovementCount()));
        attributes.setWorkName(song.workName);
        attributes.setCachedAssetFile(Boolean.valueOf(song.getCachedAudioTraits() != 0));
        setAttributes(attributes);
        setLibraryAttributes(new SongLibraryAttributes(song));
        setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, song.getFormerIds(), (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, C0583F.m1141a(song), (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33537919, (C19976g) null));
        song.getSubscriptionStoreId();
        song.getTitle();
        song.getPlaybackDuration();
        song.getId();
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        if (libraryAttributes != null) {
            libraryAttributes.getIsDownloaded();
        }
        song.getCollectionId();
        song.getContainerId();
        song.getComposerName();
        song.getCloudId();
        song.getArtworkToken();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Song(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.SONGS.getType());
    }
}
