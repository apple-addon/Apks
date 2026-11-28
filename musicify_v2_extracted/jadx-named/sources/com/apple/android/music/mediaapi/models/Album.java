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
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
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
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.ArtworkVariantsInfo;
import com.apple.android.music.model.ArtworkVariantsInfoKt;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Offer;
import fk.C18558k0;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 L2\u00020\u0001:\u0002MLB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J'\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u0006\u0010!\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b$\u0010%J1\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010#2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010'H\u0002¢\u0006\u0004\b)\u0010*J'\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b5\u00104J\u0011\u00106\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b6\u00104J\u000f\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\n¢\u0006\u0004\b9\u00108J\u001b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b=\u0010>J#\u0010=\u001a\u0004\u0018\u00010<2\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010?\u001a\u00020\u0019H\u0016¢\u0006\u0004\b=\u0010@J\u0015\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010#¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0019H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020EH\u0004¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020EH\u0004¢\u0006\u0004\bH\u0010IJ%\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020EH\u0004¢\u0006\u0004\bJ\u0010K¨\u0006N"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Album;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/Album;", Relationship.ALBUM_RELATIONSHIP_KEY, "(Lcom/apple/android/music/model/Album;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", Relationship.WORKS_RELATIONSHIP_KEY, "tracksRelationship", "", "getWorksAndTracks", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "tracksEntities", "", "worksAndTracks", "insertAdditionalTracks", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Album;Lek/b;Ldk/e;)V", "getSubtitle", "()Ljava/lang/String;", "getShortName", "getDescription", "getContentType", "()I", "getLibraryItemCount", "Landroid/os/Bundle;", "extras", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;", "shouldMapRelationship", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getTrackEntities", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "isAvailable", "()Z", "Lcom/apple/android/music/model/AlbumCollectionItem;", "createAttributes", "(Lcom/apple/android/music/model/AlbumCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "createLibraryAttributes", "(Lcom/apple/android/music/model/AlbumCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "createRelationships", "(Lcom/apple/android/music/model/AlbumCollectionItem;)Ljava/util/Map;", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class Album extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Album$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Album;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Album> serializer() {
            return Album$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Album(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    private final MediaEntity[] getWorksAndTracks(Relationship works, Relationship tracksRelationship) {
        int length;
        MediaEntity[] mediaEntityArr;
        int i10;
        MediaEntity[] entities;
        Attributes attributes;
        Relationship relationship;
        MediaEntity[] entities2;
        ArrayList arrayList = new ArrayList();
        int length2 = (tracksRelationship == null || (entities2 = tracksRelationship.getEntities()) == null) ? 0 : entities2.length;
        MediaEntity[] entities3 = works.getEntities();
        if (entities3 != null) {
            int length3 = entities3.length;
            int i11 = 0;
            length = 0;
            while (i11 < length3) {
                MediaEntity mediaEntity = entities3[i11];
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                MediaEntity[] entities4 = (relationships == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities();
                if (entities4 != null) {
                    int length4 = entities4.length;
                    boolean z10 = true;
                    int i12 = 0;
                    while (i12 < length4) {
                        MediaEntity mediaEntity2 = entities4[i12];
                        Song song = mediaEntity2 instanceof Song ? (Song) mediaEntity2 : null;
                        if (song != null) {
                            song.setParentEntity(mediaEntity);
                        }
                        Attributes attributes2 = mediaEntity.getAttributes();
                        if ((attributes2 != null ? attributes2.getComposerName() : null) == null && (attributes = mediaEntity.getAttributes()) != null) {
                            Attributes attributes3 = mediaEntity2.getAttributes();
                            attributes.setComposerName(attributes3 != null ? attributes3.getComposerName() : null);
                        }
                        if (tracksRelationship != null && (entities = tracksRelationship.getEntities()) != null) {
                            int length5 = entities.length;
                            int i13 = 0;
                            while (i13 < length5) {
                                MediaEntity mediaEntity3 = entities[i13];
                                MediaEntity[] mediaEntityArr2 = entities3;
                                int i14 = i13;
                                int i15 = length3;
                                if (C1732w.m2980y(mediaEntity3.getId(), mediaEntity2.getId(), false)) {
                                    if (z10) {
                                        arrayList.add(mediaEntity);
                                        z10 = false;
                                    }
                                    Song song2 = mediaEntity3 instanceof Song ? (Song) mediaEntity3 : null;
                                    if (song2 != null) {
                                        song2.setParentEntity(mediaEntity);
                                    }
                                    arrayList.add(mediaEntity3);
                                }
                                i13 = i14 + 1;
                                entities3 = mediaEntityArr2;
                                length3 = i15;
                            }
                        }
                        i12++;
                        entities3 = entities3;
                        length3 = length3;
                    }
                    mediaEntityArr = entities3;
                    i10 = length3;
                    length += entities4.length;
                } else {
                    mediaEntityArr = entities3;
                    i10 = length3;
                }
                i11++;
                entities3 = mediaEntityArr;
                length3 = i10;
            }
        } else {
            length = 0;
        }
        if (length < length2) {
            if ((tracksRelationship != null ? tracksRelationship.getEntities() : null) != null) {
                MediaEntity[] entities5 = tracksRelationship.getEntities();
                C19981l.m26522d(entities5);
                return insertAdditionalTracks(entities5, arrayList);
            }
        }
        return (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
    }

    private final MediaEntity[] insertAdditionalTracks(MediaEntity[] tracksEntities, List<MediaEntity> worksAndTracks) {
        Integer trackNumber;
        int i10;
        MediaEntity mediaEntity;
        Integer trackNumber2;
        Attributes attributes;
        Integer trackNumber3;
        for (MediaEntity mediaEntity2 : tracksEntities) {
            mediaEntity2.getTitle();
            Attributes attributes2 = mediaEntity2.getAttributes();
            if (attributes2 != null) {
                attributes2.getTrackNumber();
            }
            if (!worksAndTracks.contains(mediaEntity2)) {
                Attributes attributes3 = mediaEntity2.getAttributes();
                if (attributes3 == null || (trackNumber = attributes3.getTrackNumber()) == null) {
                    break;
                }
                int iIntValue = trackNumber.intValue();
                Iterator<T> it = worksAndTracks.iterator();
                int i11 = 0;
                while (true) {
                    i10 = i11;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        i11++;
                        mediaEntity = (MediaEntity) it.next();
                        if (mediaEntity.getContentType() == 35) {
                            if (i11 < worksAndTracks.size() && ((attributes = worksAndTracks.get(i11).getAttributes()) == null || (trackNumber3 = attributes.getTrackNumber()) == null || iIntValue < trackNumber3.intValue())) {
                                break;
                            }
                        }
                    }
                    Attributes attributes4 = mediaEntity.getAttributes();
                    if (attributes4 == null || (trackNumber2 = attributes4.getTrackNumber()) == null || trackNumber2.intValue() + 1 == iIntValue) {
                        i10 = i11;
                        break;
                    }
                }
                if (i10 >= worksAndTracks.size()) {
                    worksAndTracks.add(mediaEntity2);
                } else {
                    worksAndTracks.add(i10, mediaEntity2);
                }
            }
        }
        return (MediaEntity[]) worksAndTracks.toArray(new MediaEntity[0]);
    }

    public final Attributes createAttributes(AlbumCollectionItem album) {
        C19981l.m26525g(album, "album");
        Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
        attributes.setArtistName(album.getArtistName());
        attributes.setUrl(album.getUrl());
        attributes.setReleaseDate(album.getReleaseDate());
        attributes.setName(album.getTitle());
        if (album.getGenreName() != null) {
            attributes.setGenreNames(new String[]{album.getGenreName()});
        }
        attributes.setComplete(Boolean.FALSE);
        attributes.setTrackCount(Integer.valueOf(album.getItemCount()));
        attributes.setCompilation(Boolean.valueOf(album.getContentType() == 5));
        attributes.setAudioTraits(Integer.valueOf(album.getAudioTraits()));
        attributes.setMasteredForItunes(Boolean.valueOf(album.getIsMasteredForItunes()));
        attributes.setPrerelease(Boolean.valueOf(album.isPrerelease()));
        attributes.setReleaseCountdownEnabled(Boolean.valueOf(album.isCountdownEnabled()));
        attributes.setPushNotificationChannelId(album.getChannelId());
        com.apple.android.music.model.Artwork artwork = album.artwork;
        if (artwork != null) {
            attributes.setArtwork(new Artwork(Integer.valueOf(artwork.width), Integer.valueOf(artwork.height), artwork.url, artwork.bgColor, (String) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32512, (C19976g) null));
        }
        return attributes;
    }

    public final LibraryAttributes createLibraryAttributes(AlbumCollectionItem album) {
        C19981l.m26525g(album, "album");
        return new AlbumLibraryAttributes(album);
    }

    public final Map<String, Relationship> createRelationships(AlbumCollectionItem album) {
        C19981l.m26525g(album, "album");
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        Attributes attributes = getAttributes();
        return attributes != null ? C19981l.m26521c(attributes.getIsCompilation(), Boolean.TRUE) : false ? 5 : 3;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final int getLibraryItemCount() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes != null) {
            return albumLibraryAttributes.getLibraryItemCount();
        }
        return 0;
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

    public final MediaEntity[] getTrackEntities() {
        MediaEntity[] entities;
        MediaEntity[] entities2;
        Map<String, Relationship> relationships = getRelationships();
        Relationship relationship = relationships != null ? relationships.get(Relationship.WORKS_RELATIONSHIP_KEY) : null;
        Map<String, Relationship> relationships2 = getRelationships();
        Relationship relationship2 = relationships2 != null ? relationships2.get("tracks") : null;
        if (relationship != null && (entities2 = relationship.getEntities()) != null && entities2.length != 0) {
            Attributes attributes = getAttributes();
            if (attributes != null ? C19981l.m26521c(attributes.getIsClassicalAlbum(), Boolean.TRUE) : false) {
                return getWorksAndTracks(relationship, relationship2);
            }
        }
        if (relationship2 == null || (entities = relationship2.getEntities()) == null) {
            return null;
        }
        for (MediaEntity mediaEntity : entities) {
            Song song = mediaEntity instanceof Song ? (Song) mediaEntity : null;
            if (song != null) {
                song.setParentEntity(this);
            }
        }
        return entities;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isAvailable() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        return super.isAvailable() || (albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0) > 0;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras) {
        return toCollectionItemView(extras, true);
    }

    public Album() {
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        boolean zIsDownloaded;
        ArtworkVariantsInfo artworkVariants;
        Integer audioTraits;
        Map<ArtworkVariantType, String> allArtworkTokens;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Long persistentId;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity mediaEntity2;
        Integer trackCount;
        com.apple.android.music.model.Album album = new com.apple.android.music.model.Album();
        album.setId(getId());
        album.setContentType(getContentType());
        album.setTitle(getTitle());
        album.setArtistName(getSubtitle());
        album.setUrl(getUrl());
        album.setImageUrl(getImageUrl());
        album.setExplicit(isExplicit());
        Attributes attributes = getAttributes();
        album.setArtistName(attributes != null ? attributes.getArtistName() : null);
        Attributes attributes2 = getAttributes();
        String[] genreNames = attributes2 != null ? attributes2.getGenreNames() : null;
        album.setGenreName((genreNames == null || genreNames.length == 0) ? null : genreNames[0]);
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        album.setCloudId(libraryAttributes != null ? libraryAttributes.getCloudId() : null);
        Offer offer = new Offer();
        album.setAvailable(isAvailable());
        album.offer = offer;
        if (extras != null) {
            album.setRecommendationId(extras.getString(MediaEntity.KEY_RECOMMENDATION_ID));
            album.setPersistentId(extras.getLong(MediaEntity.KEY_PERSISTENT_ID));
            album.setId(extras.getString("adamId", getId()));
        }
        if (album.getPersistentId() <= 0) {
            album.getPersistentId();
            LibraryAttributes libraryAttributes2 = getLibraryAttributes();
            if (libraryAttributes2 != null) {
                album.setPersistentId(libraryAttributes2.getPersistentId());
            }
        }
        Attributes attributes3 = getAttributes();
        int iIntValue = (attributes3 == null || (trackCount = attributes3.getTrackCount()) == null) ? 0 : trackCount.intValue();
        album.getId();
        album.getCloudId();
        getId();
        getLibraryAttributes();
        LibraryAttributes libraryAttributes3 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes3 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes3 : null;
        int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
        LibraryAttributes libraryAttributes4 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes4 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes4 : null;
        int downloadedItemCount = albumLibraryAttributes2 != null ? albumLibraryAttributes2.getDownloadedItemCount() : 0;
        LibraryAttributes libraryAttributes5 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes3 = libraryAttributes5 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes5 : null;
        int availableItemCount = albumLibraryAttributes3 != null ? albumLibraryAttributes3.getAvailableItemCount() : 0;
        album.getId();
        int i10 = 1;
        if (!(iIntValue == downloadedItemCount && iIntValue == libraryItemCount && libraryItemCount > 0) && (availableItemCount <= 0 || downloadedItemCount <= 0 || availableItemCount > downloadedItemCount)) {
            LibraryAttributes libraryAttributes6 = getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes4 = libraryAttributes6 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes6 : null;
            zIsDownloaded = albumLibraryAttributes4 != null ? albumLibraryAttributes4.getIsDownloaded() : false;
        } else {
            zIsDownloaded = true;
        }
        album.setDownloaded(zIsDownloaded);
        LibraryAttributes libraryAttributes7 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes5 = libraryAttributes7 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes7 : null;
        album.setInLibrary(albumLibraryAttributes5 != null ? albumLibraryAttributes5.getInMyLibrary() : false);
        LibraryAttributes libraryAttributes8 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes6 = libraryAttributes8 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes8 : null;
        album.setStrictLibraryInstance(albumLibraryAttributes6 != null && albumLibraryAttributes6.getIsStrictLibraryInstance());
        album.getId();
        album.isDownloaded();
        album.isInLibrary();
        album.isStrictLibraryInstance();
        if (album.isInLibrary() && libraryItemCount < iIntValue) {
            i10 = 2;
        } else if (album.isInLibrary() && libraryItemCount == iIntValue) {
            i10 = 3;
        }
        album.setLibraryContainerState(i10);
        Map<String, Relationship> relationships = getRelationships();
        album.setArtistId((relationships == null || (relationship2 = relationships.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) == null || (entities2 = relationship2.getEntities()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities2)) == null) ? null : mediaEntity2.getId());
        LibraryAttributes libraryAttributes9 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes7 = libraryAttributes9 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes9 : null;
        album.setArtistPersistentId(albumLibraryAttributes7 != null ? albumLibraryAttributes7.getArtistsPersistentId() : 0L);
        if (shouldMapRelationship) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            MediaEntity[] trackEntities = getTrackEntities();
            if (trackEntities != null) {
                Bundle bundle = new Bundle();
                bundle.putString(MediaEntity.KEY_COLLECTION_ID, getId());
                bundle.putString(MediaEntity.KEY_ARTIST_ID, album.getArtistId());
                for (MediaEntity mediaEntity3 : trackEntities) {
                    String id2 = mediaEntity3.getId();
                    if (id2 != null) {
                        arrayList.add(id2);
                        CollectionItemView collectionItemView = mediaEntity3.toCollectionItemView(bundle);
                        if (collectionItemView != null) {
                            map.put(id2, collectionItemView);
                        }
                    }
                }
            }
            album.setChildrenIds(arrayList);
            album.setChildren(map);
            album.getChildrenIds().size();
            album.getChildren().size();
            Map<String, Relationship> relationships2 = getRelationships();
            if (relationships2 != null && (relationship = relationships2.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) != null && (entities = relationship.getEntities()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) != null && (persistentId = mediaEntity.getPersistentId()) != null) {
                album.setArtistPersistentId(persistentId.longValue());
            }
        }
        LibraryAttributes libraryAttributes10 = getLibraryAttributes();
        album.setArtworkToken(libraryAttributes10 != null ? libraryAttributes10.getFetchableArtworkToken() : null);
        LibraryAttributes libraryAttributes11 = getLibraryAttributes();
        if (libraryAttributes11 != null && (allArtworkTokens = libraryAttributes11.getAllArtworkTokens()) != null) {
            for (Map.Entry<ArtworkVariantType, String> entry : allArtworkTokens.entrySet()) {
                album.setArtworkToken(entry.getKey(), entry.getValue());
            }
        }
        Attributes attributes4 = getAttributes();
        album.setAudioTraits((attributes4 == null || (audioTraits = attributes4.getAudioTraits()) == null) ? AudioCapability.Undefined.getValue() : audioTraits.intValue());
        Attributes attributes5 = getAttributes();
        if (attributes5 != null) {
            Attributes attributes6 = getAttributes();
            attributes5.setMasteredForItunes(attributes6 != null ? attributes6.getIsMasteredForItunes() : null);
        }
        Attributes attributes7 = getAttributes();
        album.setClassicalUrl(attributes7 != null ? attributes7.getClassicalUrl() : null);
        LibraryAttributes libraryAttributes12 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes8 = libraryAttributes12 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes12 : null;
        album.setLikeState(albumLibraryAttributes8 != null ? albumLibraryAttributes8.getLikedState() : 0);
        LibraryAttributes libraryAttributes13 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes9 = libraryAttributes13 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes13 : null;
        album.setPinAction(albumLibraryAttributes9 != null ? albumLibraryAttributes9.getPinnedAction() : 0);
        Attributes attributes8 = getAttributes();
        album.setHasCleanTracks(attributes8 != null ? C19981l.m26521c(attributes8.getHasCleanTracks(), Boolean.TRUE) : false);
        Attributes attributes9 = getAttributes();
        album.setEditorialVideos(attributes9 != null ? attributes9.getEditorialVideo() : null);
        Attributes attributes10 = getAttributes();
        album.setPrerelease(attributes10 != null ? C19981l.m26521c(attributes10.getIsPrerelease(), Boolean.TRUE) : false);
        Attributes attributes11 = getAttributes();
        album.setCountdownEnabled(attributes11 != null ? C19981l.m26521c(attributes11.getIsReleaseCountdownEnabled(), Boolean.TRUE) : false);
        Attributes attributes12 = getAttributes();
        album.setChannelId(attributes12 != null ? attributes12.getPushNotificationChannelId() : null);
        LibraryAttributes libraryAttributes14 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes10 = libraryAttributes14 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes14 : null;
        if (albumLibraryAttributes10 != null && (artworkVariants = albumLibraryAttributes10.getArtworkVariants()) != null) {
            album.setArtworkVariantsInfo(ArtworkVariantsInfoKt.toJsonString(artworkVariants));
        }
        return album;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Album(com.apple.android.music.model.Album album) {
        this();
        C19981l.m26525g(album, "album");
        setId(album.getId());
        setType(Type.ALBUMS.getType());
        setAttributes(createAttributes(album));
        setLibraryAttributes(createLibraryAttributes(album));
        setRelationships(createRelationships(album));
        Attributes attributes = getAttributes();
        if (attributes != null) {
            attributes.getTrackCount();
        }
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes != null) {
            albumLibraryAttributes.getLibraryItemCount();
        }
        LibraryAttributes libraryAttributes2 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
        if (albumLibraryAttributes2 != null) {
            albumLibraryAttributes2.getDownloadedItemCount();
        }
        getId();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Album(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.ALBUMS.getType());
    }
}
