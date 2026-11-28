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
import com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import fk.C18558k0;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0017\u0018\u0000 B2\u00020\u0001:\u0002CBB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J'\u0010-\u001a\u00020,2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u00103J#\u00109\u001a\u0004\u0018\u0001082\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u00020\u0019H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0019H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\nH\u0016¢\u0006\u0004\b=\u00103J\u001a\u0010@\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010>H\u0096\u0002¢\u0006\u0004\b@\u0010A¨\u0006D"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Artist;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/ArtistCollectionItem;", "artist", "(Lcom/apple/android/music/model/ArtistCollectionItem;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "createAttributes", "(Lcom/apple/android/music/model/ArtistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "createRelationships", "(Lcom/apple/android/music/model/ArtistCollectionItem;)Ljava/util/Map;", "createLibraryAttributes", "(Lcom/apple/android/music/model/ArtistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Artist;Lek/b;Ldk/e;)V", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "getLibraryItemCount", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "isAvailable", "()Z", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class Artist extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Artist$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Artist;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Artist> serializer() {
            return Artist$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Artist(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    private final Attributes createAttributes(ArtistCollectionItem artist) {
        Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
        attributes.setDescription(new Description(artist.getShortDescription(), null, 2, null));
        attributes.setName(artist.getTitle());
        return attributes;
    }

    private final LibraryAttributes createLibraryAttributes(ArtistCollectionItem artist) {
        return new ArtistLibraryAttributes(artist);
    }

    private final Map<String, Relationship> createRelationships(ArtistCollectionItem artist) {
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(Object other) {
        if ((other instanceof Artist) && super.equals(other)) {
            LibraryAttributes libraryAttributes = getLibraryAttributes();
            ArtistLibraryAttributes artistLibraryAttributes = libraryAttributes instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes : null;
            Integer numValueOf = artistLibraryAttributes != null ? Integer.valueOf(artistLibraryAttributes.getLibraryItemCount()) : null;
            LibraryAttributes libraryAttributes2 = ((Artist) other).getLibraryAttributes();
            ArtistLibraryAttributes artistLibraryAttributes2 = libraryAttributes2 instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes2 : null;
            if (C19981l.m26521c(numValueOf, artistLibraryAttributes2 != null ? Integer.valueOf(artistLibraryAttributes2.getLibraryItemCount()) : null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 6;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final int getLibraryItemCount() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        ArtistLibraryAttributes artistLibraryAttributes = libraryAttributes instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes : null;
        if (artistLibraryAttributes != null) {
            return artistLibraryAttributes.getLibraryItemCount();
        }
        return 0;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
        Integer numValueOf = Integer.valueOf(super.hashCode());
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        ArtistLibraryAttributes artistLibraryAttributes = libraryAttributes instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes : null;
        return Objects.hash(numValueOf, artistLibraryAttributes != null ? Integer.valueOf(artistLibraryAttributes.getLibraryItemCount()) : null);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isAvailable() {
        String id2 = getId();
        return !(id2 == null || id2.length() == 0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        boolean z10;
        Map<ArtworkVariantType, String> allArtworkTokens;
        ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
        artistCollectionItem.setId(getId());
        artistCollectionItem.setArtistId(getId());
        Long persistentId = getPersistentId();
        artistCollectionItem.setPersistentId(persistentId != null ? persistentId.longValue() : 0L);
        Long collectionPersistentId = getCollectionPersistentId();
        artistCollectionItem.setCollectionPersistentId(collectionPersistentId != null ? collectionPersistentId.longValue() : 0L);
        artistCollectionItem.setTitle(getTitle());
        artistCollectionItem.setUrl(getUrl());
        artistCollectionItem.setImageUrl(getImageUrl());
        artistCollectionItem.setRecommendationId(extras != null ? extras.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        artistCollectionItem.setArtworkToken(libraryAttributes != null ? libraryAttributes.getFetchableArtworkToken() : null);
        LibraryAttributes libraryAttributes2 = getLibraryAttributes();
        if (libraryAttributes2 != null && (allArtworkTokens = libraryAttributes2.getAllArtworkTokens()) != null) {
            for (Map.Entry<ArtworkVariantType, String> entry : allArtworkTokens.entrySet()) {
                artistCollectionItem.setArtworkToken(entry.getKey(), entry.getValue());
            }
        }
        LibraryAttributes libraryAttributes3 = getLibraryAttributes();
        if (libraryAttributes3 != null) {
            z10 = libraryAttributes3.getInMyLibrary();
        }
        artistCollectionItem.setStrictLibraryInstance(z10);
        Attributes attributes = getAttributes();
        artistCollectionItem.setClassicalUrl(attributes != null ? attributes.getClassicalUrl() : null);
        LibraryAttributes libraryAttributes4 = getLibraryAttributes();
        artistCollectionItem.setLikeState(libraryAttributes4 != null ? libraryAttributes4.getLikeState() : 0);
        LibraryAttributes libraryAttributes5 = getLibraryAttributes();
        artistCollectionItem.setPinAction(libraryAttributes5 != null ? libraryAttributes5.getPinAction() : 0);
        artistCollectionItem.setCreditSongId(extras != null ? extras.getString("CREDITS_SONG_ID_KEY") : null);
        LibraryAttributes libraryAttributes6 = getLibraryAttributes();
        ArtistLibraryAttributes artistLibraryAttributes = libraryAttributes6 instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes6 : null;
        artistCollectionItem.setItemCount(artistLibraryAttributes != null ? artistLibraryAttributes.getItemCount() : 0);
        LibraryAttributes libraryAttributes7 = getLibraryAttributes();
        ArtistLibraryAttributes artistLibraryAttributes2 = libraryAttributes7 instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes7 : null;
        artistCollectionItem.setItemPlayCount(artistLibraryAttributes2 != null ? artistLibraryAttributes2.getItemPlayCount() : 0L);
        LibraryAttributes libraryAttributes8 = getLibraryAttributes();
        ArtistLibraryAttributes artistLibraryAttributes3 = libraryAttributes8 instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes8 : null;
        artistCollectionItem.setLibraryItemCount(artistLibraryAttributes3 != null ? artistLibraryAttributes3.getLibraryItemCount() : 0);
        LibraryAttributes libraryAttributes9 = getLibraryAttributes();
        ArtistLibraryAttributes artistLibraryAttributes4 = libraryAttributes9 instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes9 : null;
        artistCollectionItem.setInLibrary(artistLibraryAttributes4 != null ? artistLibraryAttributes4.getInMyLibrary() : false);
        LibraryAttributes libraryAttributes10 = getLibraryAttributes();
        ArtistLibraryAttributes artistLibraryAttributes5 = libraryAttributes10 instanceof ArtistLibraryAttributes ? (ArtistLibraryAttributes) libraryAttributes10 : null;
        artistCollectionItem.setCloudId(artistLibraryAttributes5 != null ? artistLibraryAttributes5.getCloudId() : null);
        return artistCollectionItem;
    }

    public Artist() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Artist(ArtistCollectionItem artist) {
        this();
        C19981l.m26525g(artist, "artist");
        setId(artist.getId());
        setType(Type.ARTISTS.getType());
        setAttributes(createAttributes(artist));
        setLibraryAttributes(createLibraryAttributes(artist));
        setRelationships(createRelationships(artist));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Artist(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.ARTISTS.getType());
    }
}
